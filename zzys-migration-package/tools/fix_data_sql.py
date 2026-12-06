#!/usr/bin/env python3
"""Produce a UTF-8-correct copy of db/gauss-data.sql.

The original MariaDB/MySQL dump was loaded through a latin1 client, so Chinese
text was stored double-encoded (UTF-8 bytes misread as cp1252/latin-1). The
migration carried those characters verbatim into gauss-data.sql.

This script reverses that per line (same algorithm as tools/fix_encoding.py,
which fixes the live DB). It only rewrites text that round-trips cleanly, so
correct/ASCII SQL is left untouched. Typical use:

    python tools/fix_data_sql.py db/gauss-data.sql db/gauss-data.fixed.sql
    gsql -d zzys_db -f db/gauss-data.fixed.sql

Then db/seed-minimal.sql (already correct UTF-8) can be loaded as-is.
"""
import sys


def fix(s: str) -> str:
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


def main(src_path: str, dst_path: str) -> None:
    with open(src_path, encoding="utf-8") as fh:
        lines = fh.readlines()
    fixed = [fix(line) for line in lines]
    with open(dst_path, "w", encoding="utf-8") as fh:
        fh.writelines(fixed)
    changed = sum(1 for a, b in zip(lines, fixed) if a != b)
    print(f"lines={len(lines)} changed={changed} -> {dst_path}")


if __name__ == "__main__":
    if len(sys.argv) != 3:
        print("usage: python tools/fix_data_sql.py <src.sql> <dst.sql>")
        raise SystemExit(2)
    main(sys.argv[1], sys.argv[2])
