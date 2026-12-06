"""User management — mirrors SysUserController's mixed response styles:
Map-shaped bodies for writes, bare entity JSON for single reads,
{... data,total,page,size,totalPages} for the paged list."""
from datetime import datetime

from fastapi import APIRouter, Body, Depends, Query, Request
from pydantic import BaseModel
from sqlalchemy import or_
from sqlalchemy.orm import Session

from ..db import get_db
from ..deps import AuthError, get_current_user, require_roles
from ..envelope import json_response
from ..models import User
from ..security import hash_password, verify_password
from ..serializers import user_dict

router = APIRouter(prefix="/users", tags=["users"])
ADMIN_ROLES = ("ADMIN", "SUPER_ADMIN")
ROLES = ("SUPER_ADMIN", "ADMIN", "TOWN_ADMIN", "DEPARTMENT_MEMBER", "VILLAGE_ADMIN")
STATUSES = ("ACTIVE", "INACTIVE", "DISABLED", "LOCKED")


class UserCreate(BaseModel):
    username: str
    password: str
    email: str | None = None
    realName: str
    phone: str | None = None
    role: str | None = None
    status: str | None = None
    departmentId: int | None = None
    villageId: int | None = None
    authoritys: str | None = None


class UserUpdate(BaseModel):
    username: str | None = None
    password: str | None = None
    email: str | None = None
    realName: str | None = None
    phone: str | None = None
    gender: str | None = None
    birthDate: str | None = None
    address: str | None = None
    avatar: str | None = None
    role: str | None = None
    status: str | None = None
    departmentId: int | None = None
    villageId: int | None = None
    authoritys: str | None = None


def _map(code, message, data=None, status=200):
    body = {"code": code, "message": message}
    if data is not None:
        body["data"] = data
    return json_response(body, status=status)


def _active(db, q):
    return q.filter(User.is_deleted == False)  # noqa: E712


@router.post("")
def create_user(req: UserCreate, db: Session = Depends(get_db),
                current: User = Depends(require_roles(*ADMIN_ROLES))):
    if req.role is not None:
        if req.role not in ROLES:
            return _map(400, f"无效的用户角色: {req.role}", status=400)
        if current.role == "ADMIN" and req.role in ("ADMIN", "SUPER_ADMIN"):
            return _map(403, "您没有权限创建管理员或超级管理员", status=403)
    if _active(db, db.query(User)).filter(User.username == req.username).first():
        return _map(500, "创建用户失败: 用户名已存在", status=500)
    if req.email and _active(db, db.query(User)).filter(User.email == req.email).first():
        return _map(500, "创建用户失败: 邮箱已存在", status=500)
    if req.phone and _active(db, db.query(User)).filter(User.phone == req.phone).first():
        return _map(500, "创建用户失败: 手机号已存在", status=500)
    user = User(
        username=req.username, password=hash_password(req.password),
        real_name=req.realName, email=req.email, phone=req.phone,
        role=req.role or "DEPARTMENT_MEMBER", status=req.status or "ACTIVE",
        department_id=req.departmentId, village_id=req.villageId,
        authoritys=req.authoritys, login_count=0, failed_login_count=0,
        created_by=current.username, updated_by=current.username,
        created_time=datetime.now(), updated_time=datetime.now(),
        is_deleted=False, version=0)
    db.add(user)
    db.commit()
    db.refresh(user)
    return _map(200, "创建用户成功", user_dict(user))


@router.get("/username/{username}")
def get_by_username(username: str, db: Session = Depends(get_db),
                    _: User = Depends(get_current_user)):
    user = db.query(User).filter(User.username == username).first()
    if user is None:
        return json_response(None, status=404)
    return json_response(user_dict(user))


@router.get("/email/{email}")
def get_by_email(email: str, db: Session = Depends(get_db),
                 _: User = Depends(get_current_user)):
    user = db.query(User).filter(User.email == email).first()
    if user is None:
        return json_response(None, status=404)
    return json_response(user_dict(user))


@router.get("/phone/{phone}")
def get_by_phone(phone: str, db: Session = Depends(get_db),
                 _: User = Depends(get_current_user)):
    user = db.query(User).filter(User.phone == phone).first()
    if user is None:
        return json_response(None, status=404)
    return json_response(user_dict(user))


@router.delete("/batch")
def delete_users(ids: list[int] = Body(...), db: Session = Depends(get_db),
                 _: User = Depends(require_roles(*ADMIN_ROLES))):
    users = db.query(User).filter(User.id.in_(ids)).all()
    for u in users:
        u.is_deleted = True
        u.updated_time = datetime.now()
    db.commit()
    return _map(200, "批量删除用户成功")


@router.get("")
def list_users(keyword: str | None = None, page: int = 0, size: int = 10,
               db: Session = Depends(get_db),
               _: User = Depends(get_current_user)):
    q = db.query(User)
    if keyword:
        kw = f"%{keyword}%"
        q = q.filter(or_(User.username.like(kw), User.real_name.like(kw),
                         User.email.like(kw), User.phone.like(kw)))
    total = q.count()
    rows = q.order_by(User.id).offset(page * size).limit(size).all()
    return json_response({
        "code": 200, "message": "获取用户列表成功",
        "data": [user_dict(u) for u in rows],
        "total": total, "page": page + 1, "size": size,
        "totalPages": (total + size - 1) // size if size else 0,
    })


@router.get("/all")
def all_users(db: Session = Depends(get_db),
              _: User = Depends(get_current_user)):
    rows = db.query(User).order_by(User.id).all()
    return json_response([user_dict(u) for u in rows])


@router.get("/role/{role}")
def users_by_role(role: str, db: Session = Depends(get_db),
                  _: User = Depends(get_current_user)):
    rows = _active(db, db.query(User)).filter(User.role == role).all()
    return json_response([user_dict(u) for u in rows])


@router.get("/department/{department_id}")
def users_by_dept(department_id: int, db: Session = Depends(get_db),
                  _: User = Depends(get_current_user)):
    rows = _active(db, db.query(User)).filter(
        User.department_id == department_id).all()
    return json_response([user_dict(u) for u in rows])


@router.get("/village/{village_id}")
def users_by_village(village_id: int, db: Session = Depends(get_db),
                     _: User = Depends(get_current_user)):
    rows = _active(db, db.query(User)).filter(
        User.village_id == village_id).all()
    return json_response([user_dict(u) for u in rows])


@router.get("/status/{status}")
def users_by_status(status: str, db: Session = Depends(get_db),
                    _: User = Depends(get_current_user)):
    rows = _active(db, db.query(User)).filter(User.status == status).all()
    return json_response([user_dict(u) for u in rows])


@router.post("/{user_id}/change-password")
def change_password(user_id: int, body: dict = Body(...),
                    db: Session = Depends(get_db),
                    current: User = Depends(get_current_user)):
    user = db.query(User).filter(User.id == user_id).first()
    if user is None:
        return json_response({"message": "用户不存在"}, status=404)
    old = body.get("oldPassword")
    new = body.get("newPassword")
    if current.id == user.id and old is not None and \
            not verify_password(old, user.password):
        return json_response({"message": "原密码不正确"}, status=400)
    if not new:
        return json_response({"message": "修改密码失败: 新密码不能为空"}, status=500)
    user.password = hash_password(new)
    user.updated_time = datetime.now()
    db.commit()
    return json_response({"message": "密码修改成功"})


def _set_status(user_id: int, status: str, db: Session):
    user = db.query(User).filter(User.id == user_id).first()
    if user is None:
        return json_response(None, status=404)
    user.status = status
    if status == "ACTIVE":
        user.account_locked_until = None
        user.failed_login_count = 0
    user.updated_time = datetime.now()
    db.commit()
    return json_response(None)


@router.post("/{user_id}/lock")
def lock_user(user_id: int, db: Session = Depends(get_db),
              _: User = Depends(require_roles(*ADMIN_ROLES))):
    return _set_status(user_id, "LOCKED", db)


@router.post("/{user_id}/unlock")
def unlock_user(user_id: int, db: Session = Depends(get_db),
                _: User = Depends(require_roles(*ADMIN_ROLES))):
    return _set_status(user_id, "ACTIVE", db)


@router.post("/{user_id}/activate")
def activate_user(user_id: int, db: Session = Depends(get_db),
                  _: User = Depends(require_roles(*ADMIN_ROLES))):
    return _set_status(user_id, "ACTIVE", db)


@router.post("/{user_id}/disable")
def disable_user(user_id: int, db: Session = Depends(get_db),
                 _: User = Depends(require_roles(*ADMIN_ROLES))):
    return _set_status(user_id, "DISABLED", db)


@router.put("/{user_id}/role")
def update_role(user_id: int, body: dict = Body(...),
                db: Session = Depends(get_db),
                current: User = Depends(require_roles(*ADMIN_ROLES))):
    role = body.get("role")
    if role not in ROLES:
        return json_response({"message": f"无效的用户角色: {role}"}, status=400)
    user = db.query(User).filter(User.id == user_id).first()
    if user is None:
        return json_response({"message": "用户不存在"}, status=404)
    user.role = role
    user.updated_by = current.username
    user.updated_time = datetime.now()
    db.commit()
    return json_response({"message": "更新用户角色成功", "data": user_dict(user)})
@router.put("/{user_id}")
def update_user(user_id: int, req: UserUpdate, db: Session = Depends(get_db),
                current: User = Depends(require_roles(*ADMIN_ROLES))):
    user = db.query(User).filter(User.id == user_id).first()
    if user is None:
        return _map(500, "更新用户失败: 用户不存在", status=500)
    if current.role == "ADMIN" and user.role in ("ADMIN", "SUPER_ADMIN") \
            and current.id != user.id:
        return _map(403, "您没有权限管理该用户", status=403)
    if req.role is not None:
        if req.role not in ROLES:
            return _map(400, f"无效的用户角色: {req.role}", status=400)
        if current.role == "ADMIN" and req.role in ("ADMIN", "SUPER_ADMIN"):
            return _map(403, "您没有权限将用户设置为管理员或超级管理员", status=403)
    if req.status is not None and req.status not in STATUSES:
        return _map(400, f"无效的用户状态: {req.status}", status=400)
    if req.username and req.username != user.username and \
            _active(db, db.query(User)).filter(User.username == req.username).first():
        return _map(500, "更新用户失败: 用户名已被其他用户使用", status=500)
    if req.realName is not None:
        user.real_name = req.realName
    if req.email is not None:
        user.email = req.email
    if req.phone is not None:
        user.phone = req.phone
    if req.gender is not None:
        user.gender = req.gender
    if req.birthDate is not None:
        user.birth_date = req.birthDate
    if req.address is not None:
        user.address = req.address
    if req.avatar is not None:
        user.avatar = req.avatar
    if req.authoritys is not None:
        user.authoritys = req.authoritys
    if req.password:
        user.password = hash_password(req.password)
    # Java always overwrites these two (null clears the association)
    user.department_id = req.departmentId
    user.village_id = req.villageId
    if req.status is not None:
        user.status = req.status
    if req.role is not None:
        user.role = req.role
    if req.username:
        user.username = req.username
    user.updated_by = current.username
    user.updated_time = datetime.now()
    user.version = (user.version or 0) + 1
    db.commit()
    db.refresh(user)
    return _map(200, "更新用户成功", user_dict(user))


@router.get("/{user_id}")
def get_user(user_id: int, db: Session = Depends(get_db),
             _: User = Depends(get_current_user)):
    user = db.query(User).filter(User.id == user_id).first()
    if user is None:
        return json_response(None, status=404)
    return json_response(user_dict(user))


@router.delete("/{user_id}")
def delete_user(user_id: int, db: Session = Depends(get_db),
                _: User = Depends(require_roles(*ADMIN_ROLES))):
    user = db.query(User).filter(User.id == user_id).first()
    if user is None:
        return _map(500, "删除用户失败: 用户不存在", status=500)
    user.is_deleted = True
    user.updated_time = datetime.now()
    db.commit()
    return _map(200, "删除用户成功")


