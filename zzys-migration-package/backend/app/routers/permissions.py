"""Permissions — mirrors PermissionController (ApiResponse envelope).
All /permissions/** endpoints require ADMIN or SUPER_ADMIN."""
from datetime import datetime

from fastapi import APIRouter, Depends
from pydantic import BaseModel
from sqlalchemy.orm import Session

from ..db import get_db
from ..deps import require_roles
from ..envelope import err, ok, page_result
from ..models import Department, User, UserPermission
from ..serializers import permission_dict

router = APIRouter(prefix="/permissions", tags=["permissions"])
ADMIN = Depends(require_roles("ADMIN", "SUPER_ADMIN"))


class PermissionIn(BaseModel):
    userId: int
    permissionType: str
    departmentId: int | None = None
    villageId: int | None = None
    expireTime: datetime | None = None
    remark: str | None = None


def _enrich(db, p: UserPermission):
    user = db.query(User).filter(User.id == p.user_id).first()
    dept = (db.query(Department).filter(Department.id == p.department_id).first()
            if p.department_id else None)
    village_name = None
    if p.village_id:
        row = db.execute(
            __import__("sqlalchemy").text(
                "SELECT village_name FROM village_info WHERE id = :i"),
            {"i": p.village_id}).first()
        village_name = row[0] if row else None
    return permission_dict(
        p, username=user.username if user else None,
        department_name=dept.department_name if dept else None,
        village_name=village_name)


def _has(db, user_id, ptype, dept_id=None, village_id=None):
    q = db.query(UserPermission).filter(
        UserPermission.user_id == user_id,
        UserPermission.permission_type == ptype,
        UserPermission.permission_status == "ACTIVE",
        UserPermission.is_deleted == False)  # noqa: E712
    if dept_id is not None:
        q = q.filter(UserPermission.department_id == dept_id)
    if village_id is not None:
        q = q.filter(UserPermission.village_id == village_id)
    now = datetime.now()
    return any(p.expire_time is None or p.expire_time > now for p in q.all())


@router.post("/grant")
def grant(req: PermissionIn, db: Session = Depends(get_db), current: User = ADMIN):
    try:
        p = UserPermission(
            user_id=req.userId, permission_type=req.permissionType,
            department_id=req.departmentId, village_id=req.villageId,
            permission_status="ACTIVE", granted_by=current.username,
            granted_time=datetime.now(), expire_time=req.expireTime,
            remark=req.remark, created_by=current.username,
            updated_by=current.username, created_time=datetime.now(),
            updated_time=datetime.now(), is_deleted=False, version=0)
        db.add(p)
        db.commit()
        db.refresh(p)
        return ok(_enrich(db, p), "权限授予成功")
    except Exception as e:
        db.rollback()
        logging.getLogger("zzys.permissions").exception("grant error")
        return err("权限授予失败，请稍后重试")


@router.delete("/{permission_id}")
def revoke(permission_id: int, db: Session = Depends(get_db), _: User = ADMIN):
    p = db.query(UserPermission).filter(
        UserPermission.id == permission_id).first()
    if p is None:
        return err("权限撤销失败: 权限不存在")
    db.delete(p)
    db.commit()
    return ok(None, "权限撤销成功")


@router.put("/{permission_id}/status")
def update_status(permission_id: int, status: str,
                  db: Session = Depends(get_db), current: User = ADMIN):
    p = db.query(UserPermission).filter(
        UserPermission.id == permission_id).first()
    if p is None:
        return err("权限状态更新失败: 权限不存在")
    p.permission_status = status
    p.updated_by = current.username
    p.updated_time = datetime.now()
    db.commit()
    db.refresh(p)
    return ok(_enrich(db, p), "权限状态更新成功")


@router.get("/{permission_id}")
def get_one(permission_id: int, db: Session = Depends(get_db), _: User = ADMIN):
    p = db.query(UserPermission).filter(
        UserPermission.id == permission_id).first()
    if p is None:
        return err("获取权限详情失败: 权限不存在")
    return ok(_enrich(db, p))


@router.get("/user/{user_id}")
def by_user(user_id: int, db: Session = Depends(get_db), _: User = ADMIN):
    rows = (db.query(UserPermission)
            .filter(UserPermission.user_id == user_id,
                    UserPermission.is_deleted == False)  # noqa: E712
            .all())
    return ok([_enrich(db, p) for p in rows])


@router.get("")
def list_permissions(page: int = 0, size: int = 10,
                     db: Session = Depends(get_db), _: User = ADMIN):
    q = db.query(UserPermission).filter(
        UserPermission.is_deleted == False)  # noqa: E712
    total = q.count()
    rows = q.order_by(UserPermission.id).offset(page * size).limit(size).all()
    return ok(page_result([_enrich(db, p) for p in rows], total, page + 1, size))


@router.get("/check/department")
def check_department(userId: int, departmentId: int,
                     db: Session = Depends(get_db), _: User = ADMIN):
    return ok(_has(db, userId, "TOWN_DEPARTMENT", dept_id=departmentId))


@router.get("/check/file-view")
def check_file_view(userId: int, db: Session = Depends(get_db), _: User = ADMIN):
    return ok(_has(db, userId, "FILE_VIEW"))


@router.get("/check/user-edit")
def check_user_edit(userId: int, db: Session = Depends(get_db), _: User = ADMIN):
    return ok(_has(db, userId, "USER_EDIT"))


@router.get("/check/village")
def check_village(userId: int, villageId: int,
                  db: Session = Depends(get_db), _: User = ADMIN):
    return ok(_has(db, userId, "VILLAGE", village_id=villageId))
