#!/usr/bin/env python3
"""Generate SQLAlchemy models for all tables from gauss-schema.sql,
baking live DB literal defaults as Python-side defaults (the runtime's
INSERT rendering sends every column, so defaults must exist client-side
for NOT NULL columns to be omittable)."""
import json
import re
import sys

src = open(sys.argv[1], encoding="utf-8").read()

# live defaults: table|column|default|type  (chr(1) = no default)
DEFAULTS = {}
for line in open(sys.argv[3], encoding="utf-8"):
    parts = line.rstrip("\n").split("|")
    if len(parts) != 4:
        continue
    t, c, d, _ty = parts
    DEFAULTS[(t, c)] = d


def py_default(table, col):
    d = DEFAULTS.get((table, col))
    if d is None or d == "\x01" or d.startswith("nextval("):
        return None
    if d.startswith("NULL::"):
        return None
    if d.upper().startswith("CURRENT_") or d.startswith("now("):
        return None
    m = re.match(r"^'((?:[^']|'')*)'(?:::.*)?$", d)
    if m:
        return repr(m.group(1).replace("''", "'"))
    if re.fullmatch(r"-?\d+", d):
        return d
    if re.fullmatch(r"-?\d+\.\d+", d):
        return d
    if d == "true":
        return "True"
    if d == "false":
        return "False"
    return None

TYPE_MAP = [
    (r"bigint", "BigInteger"),
    (r"integer", "Integer"),
    (r"smallint", "SmallInteger"),
    (r"varchar\((\d+)\)", r"String(\1)"),
    (r"text", "Text"),
    (r"timestamp\(\d+\)|timestamp", "DateTime"),
    (r"date", "Date"),
    (r"decimal\((\d+),(\d+)\)", r"Numeric(\1, \2)"),
    (r"boolean", "Boolean"),
    (r"double precision", "Float"),
    (r"jsonb", "JSON"),
    (r"bytea", "LargeBinary"),
]

def map_type(t):
    t = t.strip()
    for pat, rep in TYPE_MAP:
        if re.fullmatch(pat, t):
            return re.sub(pat, rep, t)
    return "String"

def class_name(table):
    special = {"sys_users": "User", "sys_departments": "Department",
               "sys_user_permissions": "UserPermission",
               "login_logs": "LoginLog"}
    if table in special:
        return special[table]
    return "".join(w.capitalize() for w in table.split("_"))

out = ['"""GENERATED models for all zzys tables (from gauss-schema.sql).',
       'Regenerate with scripts/gen_models.py; do not hand-edit."""',
       "from sqlalchemy import (BigInteger, Boolean, Column, Date, DateTime,",
       "                        Float, Integer, JSON, LargeBinary, Numeric,",
       "                        SmallInteger, String, Text)",
       "from sqlalchemy.orm import declarative_base",
       "", "Base = declarative_base()", ""]

for m in re.finditer(r"CREATE TABLE (\w+) \((.*?)\n\);", src, re.S):
    table, body = m.groups()
    out.append("")
    out.append(f"class {class_name(table)}(Base):")
    out.append(f'    __tablename__ = "{table}"')
    for line in body.splitlines():
        line = line.strip().rstrip(",")
        if not line or line.startswith(("PRIMARY", "CHECK", "CONSTRAINT")):
            continue
        cm = re.match(r"(\w+) (.+)", line)
        col, rest = cm.group(1), cm.group(2)
        tm = re.match(r"(bigint|integer|smallint|varchar\(\d+\)|text|timestamp\(\d+\)|timestamp|date|decimal\(\d+,\d+\)|boolean|double precision|jsonb|bytea)", rest)
        typ = map_type(tm.group(1)) if tm else "String"
        extra = ", primary_key=True" if col == "id" else ""
        dflt = py_default(table, col)
        if dflt is not None and col != "id":
            extra += f", default={dflt}"
        out.append(f"    {col} = Column({typ}{extra})")

open(sys.argv[2], "w", encoding="utf-8").write("\n".join(out) + "\n")
print("models written:", len(re.findall(r"^class ", "\n".join(out), re.M)))
