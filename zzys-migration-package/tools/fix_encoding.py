#!/usr/bin/env python3
"""Repair double-encoded (mojibake) text in the migrated openGauss DB.

The seed data was originally loaded into MySQL through a latin1 client,
so UTF-8 Chinese was stored as latin1-re-encoded garbage; the dump and
migration carried it verbatim. Reversal per value is safe: it applies
only when encode('latin-1') -> decode('utf-8') round-trips cleanly and
changes the value, which cannot happen for correct or ASCII text.
Also repairs text column DEFAULTs the same way.
Run inside the fastapi container (has psycopg2 + DATABASE_URL).
"""
import os
import re

import psycopg2

url = os.environ["DATABASE_URL"].replace("opengauss+psycopg2",
                                          "postgresql")
conn = psycopg2.connect(url)
conn.autocommit = False
cur = conn.cursor()


def fix(s):
    """Reverse UTF-8-bytes-misread-as-cp1252 double encoding.

    Bytes 0x80-0x9F became cp1252 punctuation (€, ", ", ...); the rest
    stayed latin-1-range characters. Rebuild the original byte string
    char by char, then decode as UTF-8. Only applies when the whole
    string converts and decodes cleanly, so correct text is untouched.
    """
    if not isinstance(s, str):
        return s
    out = bytearray()
    for ch in s:
        o = ord(ch)
        if o < 0x100:
            out.append(o)
        else:
            try:
                out.extend(ch.encode("cp1252"))
            except (UnicodeEncodeError, UnicodeDecodeError):
                return s
    try:
        t = bytes(out).decode("utf-8")
    except UnicodeDecodeError:
        return s
    return t if t != s else s


cur.execute("""
    SELECT table_name, column_name FROM information_schema.columns
    WHERE table_schema='public' AND data_type IN
    ('character varying','text','character')
""")
cols = cur.fetchall()
tables = {}
for t, c in cols:
    tables.setdefault(t, []).append(c)

total_fixed = 0
for table, columns in sorted(tables.items()):
    cur.execute(f'SELECT id, {", ".join(columns)} FROM "{table}"')
    rows = cur.fetchall()
    for row in rows:
        rid, values = row[0], row[1:]
        updates = {}
        for col, val in zip(columns, values):
            if val:
                fv = fix(val)
                if fv != val:
                    updates[col] = fv
        if updates:
            sets = ", ".join(f'"{c}" = %s' for c in updates)
            cur.execute(f'UPDATE "{table}" SET {sets} WHERE id = %s',
                        (*updates.values(), rid))
            total_fixed += len(updates)
print("cell values fixed:", total_fixed)

# column defaults
cur.execute("""
    SELECT table_name, column_name, column_default
    FROM information_schema.columns
    WHERE table_schema='public' AND column_default LIKE '%::character%'
""")
n_def = 0
for table, col, default in cur.fetchall():
    m = re.match(r"^'((?:[^']|'')*)'::", default or "")
    if not m:
        continue
    lit = m.group(1).replace("''", "'")
    fixed = fix(lit)
    if fixed != lit:
        safe = fixed.replace("'", "''")
        cur.execute(f"ALTER TABLE \"{table}\" ALTER COLUMN \"{col}\" "
                    f"SET DEFAULT '{safe}'")
        n_def += 1
print("column defaults fixed:", n_def)
conn.commit()
print("committed")
