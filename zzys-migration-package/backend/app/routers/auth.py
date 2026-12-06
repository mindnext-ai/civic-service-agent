"""Auth endpoints — mirrors AuthController + SysUserServiceImpl.login:
envelope responses, 5-failure lockout (30 min), login_logs written for
both success and failure, login counters maintained."""
from datetime import datetime, timedelta
import logging

from fastapi import APIRouter, Depends, Request
from pydantic import BaseModel
from sqlalchemy.orm import Session

from ..db import get_db
from ..envelope import err, ok
from ..models import LoginLog, User
from ..security import (create_token, hash_password, token_expiry_dt,
                        verify_password)
from ..serializers import user_dict, user_info_dict
from ..config import JWT_EXPIRATION

router = APIRouter(prefix="/auth", tags=["auth"])
logger = logging.getLogger("zzys.auth")

STATUS_MESSAGES = {"INACTIVE": "未激活", "DISABLED": "禁用", "LOCKED": "锁定"}


class LoginRequest(BaseModel):
    username: str
    password: str


class RegisterRequest(BaseModel):
    username: str
    password: str
    realName: str
    email: str | None = None
    phone: str | None = None
    departmentId: int | None = None
    villageId: int | None = None


def client_ip(request: Request) -> str:
    xff = request.headers.get("X-Forwarded-For")
    if xff:
        return xff.split(",")[0].strip()
    xri = request.headers.get("X-Real-IP")
    if xri:
        return xri
    return request.client.host if request.client else "unknown"


def _log(db, user_id, username, ip, ua, status, reason=None):
    db.add(LoginLog(
        user_id=user_id, username=username, ip_address=ip, user_agent=ua,
        login_status=status, failure_reason=reason, login_time=datetime.now(),
        created_time=datetime.now(), updated_time=datetime.now(),
        is_deleted=False, version=0))
    db.commit()


def _record_failure(db, user):
    if user is None:
        return
    user.failed_login_count = (user.failed_login_count or 0) + 1
    user.last_failed_login_time = datetime.now()
    if user.failed_login_count >= 5:
        user.account_locked_until = datetime.now() + timedelta(minutes=30)
    user.updated_time = datetime.now()
    db.commit()


@router.post("/login")
def login(req: LoginRequest, request: Request, db: Session = Depends(get_db)):
    ip = client_ip(request)
    ua = request.headers.get("User-Agent")
    try:
        user = (db.query(User)
                .filter(User.username == req.username,
                        User.is_deleted == False)  # noqa: E712
                .first())
        if user is None:
            _log(db, None, req.username, ip, ua, "FAILED", "用户名不存在")
            return err("登录失败: 用户名或密码错误")
        if user.account_locked_until and user.account_locked_until > datetime.now():
            _log(db, user.id, user.username, ip, ua, "FAILED", "账户被锁定")
            return err("登录失败: 账户已被锁定，请稍后再试或联系管理员")
        if not verify_password(req.password, user.password):
            _record_failure(db, user)
            _log(db, user.id, user.username, ip, ua, "FAILED", "密码错误")
            return err("登录失败: 用户名或密码错误")
        if user.status != "ACTIVE":
            msg = STATUS_MESSAGES.get(user.status, user.status or "")
            _log(db, user.id, user.username, ip, ua, "FAILED", f"账户状态异常: {msg}")
            return err(f"登录失败: 用户账号{msg}")

        user.failed_login_count = 0
        user.last_login_time = datetime.now()
        user.login_count = (user.login_count or 0) + 1
        user.updated_time = datetime.now()
        db.commit()
        _log(db, user.id, user.username, ip, ua, "SUCCESS")

        token = create_token(user.username, user.id, user.role or "USER")
        data = {
            "token": token,
            "tokenType": "Bearer",
            "expiresIn": 86400,  # hardcoded in the Java LoginResponse flow
            "expiresAt": token_expiry_dt(),
            "userInfo": user_info_dict(user),
            "message": "登录成功",
            "user": user_dict(user),
        }
        return ok(data, "登录成功")
    except Exception as e:  # mirror controller catch-all
        db.rollback()
        logger.exception("login error")
        return err("登录失败，请稍后重试")


@router.post("/register")
def register(req: RegisterRequest, db: Session = Depends(get_db)):
    try:
        exists = (db.query(User)
                  .filter(User.username == req.username,
                          User.is_deleted == False)  # noqa: E712
                  .first())
        if exists:
            return err("注册失败: 用户名已存在")
        user = User(
            username=req.username, password=hash_password(req.password),
            real_name=req.realName, email=req.email, phone=req.phone,
            role="DEPARTMENT_MEMBER", status="ACTIVE",
            department_id=req.departmentId, village_id=req.villageId,
            login_count=0, failed_login_count=0,
            created_time=datetime.now(), updated_time=datetime.now(),
            is_deleted=False, version=0)
        db.add(user)
        db.commit()
        db.refresh(user)
        return ok(user_dict(user), "注册成功")
    except Exception as e:
        db.rollback()
        logger.exception("register error")
        return err("注册失败，请稍后重试")


@router.post("/logout")
def logout():
    return ok(None, "登出成功")


@router.get("/hash")
def hash_password_endpoint(password: str):
    return ok(hash_password(password), "生成成功")


@router.get("/user")
def current_user(request: Request, db: Session = Depends(get_db)):
    auth = request.headers.get("Authorization") or ""
    if not auth.startswith("Bearer "):
        return err("未提供有效的授权信息")
    from ..security import decode_token
    try:
        claims = decode_token(auth[7:])
    except Exception as e:
        return err(f"获取用户信息失败: {e}")
    user = (db.query(User)
            .filter(User.username == claims.get("username"),
                    User.is_deleted == False)  # noqa: E712
            .first())
    if user is None:
        return err("用户不存在")
    data = {
        "id": user.id,
        "username": user.username,
        "realName": user.real_name,
        "role": user.role,
        "departmentId": user.department_id,
        "villageId": user.village_id,
        "authoritys": user.authoritys,
    }
    return ok(data, "获取用户信息成功")
