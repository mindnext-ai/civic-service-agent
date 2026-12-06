#!/usr/bin/env python3
"""Convert mysqldump data-only INSERTs to openGauss-compatible SQL.

- String literals: MySQL escapes are unescaped to real characters, then
  re-escaped the PostgreSQL way (single quotes doubled, backslashes literal).
- _binary '...' introducers are treated as plain strings (target cols are text).
- bit(1) -> boolean columns: MySQL dumps false as a NUL byte and true as \\x01;
  values are mapped to false/true positionally using the converted schema.
- NUL bytes are dropped: PostgreSQL text cannot store them, and a literal NUL
  in the SQL file silently truncates gsql's parsing.
- 0x hex literals become '\\x..' bytea strings.
- Afterwards, sequences are setval'ed to max(id).
"""
import re
import sys

MYSQL_ESCAPES = {"0": "", "'": "'", '"': '"', "b": "\b", "n": "\n",
                 "r": "\r", "t": "\t", "Z": "\x1a", "\\": "\\"}

# boolean columns per table, from the converted openGauss schema
bool_cols = {}
schema = open("gauss-schema.sql", encoding="utf-8").read()
for m in re.finditer(r"CREATE TABLE (\w+) \((.*?)\);", schema, re.S):
    cols = set()
    for line in m.group(2).splitlines():
        line = line.strip().rstrip(",")
        bm = re.match(r"(\w+) boolean\b", line)
        if bm:
            cols.add(bm.group(1))
    if cols:
        bool_cols[m.group(1)] = cols

def unescape_mysql(body: str) -> str:
    out, i = [], 0
    while i < len(body):
        ch = body[i]
        if ch == "\\" and i + 1 < len(body):
            out.append(MYSQL_ESCAPES.get(body[i + 1], body[i + 1]))
            i += 2
        else:
            out.append(ch)
            i += 1
    return "".join(out)

def read_literal(s, i):
    """s[i] is the opening quote; return (raw_body, next_index)."""
    body, j = [], i + 1
    while j < len(s):
        if s[j] == "\\":
            body.append(s[j:j + 2]); j += 2
        elif s[j] == "'":
            return "".join(body), j + 1
        else:
            body.append(s[j]); j += 1
    return "".join(body), j

def split_items(vals: str):
    """Split a VALUES tuple body into top-level comma-separated items."""
    items, i, start, depth = [], 0, 0, 0
    while i < len(vals):
        ch = vals[i]
        if ch == "'":
            _, i = read_literal(vals, i)
            continue
        if ch == "(":
            depth += 1
        elif ch == ")":
            depth -= 1
        elif ch == "," and depth == 0:
            items.append(vals[start:i]); start = i + 1
        i += 1
    items.append(vals[start:])
    return [it.strip() for it in items]

def convert_item(item: str, is_bool: bool) -> str:
    if item.startswith("_binary "):
        item = item[len("_binary "):]
    if is_bool:
        if item.startswith("'"):
            body, _ = read_literal(item, 0)
            raw = unescape_mysql(body)
            return "true" if raw in ("\x01", "1") else "false"
        return "true" if item == "1" else "false"
    if item.startswith("'"):
        body, _ = read_literal(item, 0)
        return "'" + unescape_mysql(body).replace("'", "''") + "'"
    if item.startswith(("0x", "0X")):
        return "'\\x" + item[2:] + "'"
    return item

src = open(sys.argv[1], encoding="utf-8").read()
lines, tables_with_id = [], set()
for line in src.splitlines():
    m = re.match(r"INSERT INTO `([^`]+)` \(([^)]*)\) VALUES \((.*)\);$", line.strip())
    if not m:
        continue
    table = m.group(1)
    colnames = [c.strip() for c in m.group(2).replace("`", "").split(",")]
    items = split_items(m.group(3))
    if len(items) != len(colnames):
        print(f"WARN {table}: {len(items)} values vs {len(colnames)} cols", file=sys.stderr)
    bcols = bool_cols.get(table, set())
    converted = [convert_item(it, colnames[k] in bcols) for k, it in enumerate(items)]
    if "id" in colnames:
        tables_with_id.add(table)
    lines.append(f"INSERT INTO {table} ({', '.join(colnames)}) VALUES ({', '.join(converted)});")

lines.append("")
for t in sorted(tables_with_id):
    lines.append(f"SELECT setval('{t}_id_seq', COALESCE((SELECT MAX(id) FROM {t}), 1));")
open(sys.argv[2], "w", encoding="utf-8").write("\n".join(lines) + "\n")
print(f"inserts={len([l for l in lines if l.startswith('INSERT')])} seq_tables={len(tables_with_id)} bool_tables={list(bool_cols)}")
