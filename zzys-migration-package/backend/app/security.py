import time
from datetime import datetime, timedelta, timezone

import bcrypt
import jwt

from .config import JWT_ALGORITHM, JWT_EXPIRATION, JWT_SECRET

ALGO = JWT_ALGORITHM


def hash_password(plain: str) -> str:
    return bcrypt.hashpw(plain.encode(), bcrypt.gensalt(rounds=10)).decode()


def verify_password(plain: str, hashed: str) -> bool:
    if not hashed:
        return False
    try:
        return bcrypt.checkpw(plain.encode(), hashed.encode())
    except Exception:
        return False


def create_token(username: str, user_id: int, role: str) -> str:
    now = int(time.time())
    payload = {
        "username": username,
        "userId": user_id,
        "role": role,
        "sub": username,
        "iat": now,
        "exp": now + JWT_EXPIRATION,
    }
    return jwt.encode(payload, JWT_SECRET, algorithm=ALGO)


def decode_token(token: str) -> dict:
    return jwt.decode(token, JWT_SECRET, algorithms=[ALGO])


def token_expiry_dt() -> datetime:
    # LoginResponse.expiresAt in the Java code is now + 24h (plusHours(24)),
    # independent of the actual token lifetime.
    return datetime.now() + timedelta(hours=24)
