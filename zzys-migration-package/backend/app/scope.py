"""Role/village data-scope helpers (row-level filtering).

Admins (SUPER_ADMIN/ADMIN/TOWN_ADMIN) see all rows. Other roles are limited to
their bound village when the model has a `village_id` column. A non-admin with
no village binding sees no rows (fail-closed) for village-scoped models.
"""
from sqlalchemy.orm import Query

ADMIN_ROLES = {"SUPER_ADMIN", "ADMIN", "TOWN_ADMIN"}


def is_admin(user) -> bool:
    return getattr(user, "role", None) in ADMIN_ROLES


def scoped_village(user):
    if user is None or is_admin(user):
        return None
    return getattr(user, "village_id", None)


def apply_village_scope(q: Query, model, user) -> Query:
    if user is None or is_admin(user):
        return q
    if not hasattr(model, "village_id"):
        return q
    v = getattr(user, "village_id", None)
    if v is None:
        # fail closed for non-admins without village binding
        return q.filter(model.id == -1)
    return q.filter(getattr(model, "village_id") == v)
