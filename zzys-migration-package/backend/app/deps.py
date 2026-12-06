from fastapi import Depends, Request
from sqlalchemy.orm import Session

from .db import get_db
from .envelope import envelope
from .models import User
from .security import decode_token


class AuthError(Exception):
    def __init__(self, status=401, message="未登录或登录已过期"):
        self.status = status
        self.message = message


def get_current_user(request: Request, db: Session = Depends(get_db)) -> User:
    auth = request.headers.get("Authorization") or ""
    if not auth.startswith("Bearer "):
        raise AuthError(401)
    try:
        claims = decode_token(auth[7:])
    except Exception:
        raise AuthError(401)
    user = (db.query(User)
            .filter(User.username == claims.get("username"),
                    User.is_deleted == False)  # noqa: E712
            .first())
    if user is None:
        raise AuthError(401)
    return user


def require_roles(*roles):
    def dep(user: User = Depends(get_current_user)):
        if user.role not in roles:
            raise AuthError(403, "您没有权限执行此操作")
        return user
    return dep


def unauthorized_response(exc: AuthError):
    return envelope(exc.status, exc.message, None, status=exc.status)
