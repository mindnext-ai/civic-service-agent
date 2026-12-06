"""Generic entity serializer: JSON field names are the camelCase of the
column names, with audit fields first (matching the Java entities'
BaseEntity-first field order)."""
import re

AUDIT_ORDER = ["id", "created_by", "create_by", "created_time", "create_time",
               "updated_by", "update_by", "updated_time", "update_time",
               "is_deleted", "deleted", "version"]


def camel(name: str) -> str:
    parts = name.split("_")
    return parts[0] + "".join(p.capitalize() for p in parts[1:])


def generic_dict(obj) -> dict:
    cols = [c.key for c in obj.__table__.columns]
    ordered = [c for c in AUDIT_ORDER if c in cols] + \
              [c for c in cols if c not in AUDIT_ORDER]
    out = {}
    for c in ordered:
        v = getattr(obj, c)
        # several tables store booleans as smallint 0/1; the Java
        # entities expose them as JSON booleans
        if isinstance(v, int) and not isinstance(v, bool) and (
                c in ("is_deleted", "deleted") or c.startswith("is_")
                or c.startswith("has_")):
            v = bool(v)
        out[camel(c)] = v
    return out


def apply_body(obj, body: dict, skip=("id",)):
    """Copy JSON body fields (camelCase) onto the model by column name."""
    if not isinstance(body, dict):
        return
    colnames = {c.key for c in obj.__table__.columns}
    for key, value in body.items():
        col = re.sub(r"(?<!^)(?=[A-Z])", "_", key).lower()
        if col in colnames and col not in skip:
            setattr(obj, col, value)
