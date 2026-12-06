"""Response envelope + JSON rendering that mirror the Java backend:
ApiResponse {code, message, data, timestamp} with NON_NULL on the envelope,
LocalDateTime serialized as 'yyyy-MM-dd HH:mm:ss', LocalDate as 'yyyy-MM-dd'.
Entity dicts keep their null fields (Jackson default on entities/DTOs)."""
import time
from datetime import date, datetime
from decimal import Decimal

from fastapi.responses import JSONResponse


def fmt_dt(v):
    if v is None:
        return None
    if isinstance(v, datetime):
        return v.strftime("%Y-%m-%d %H:%M:%S")
    if isinstance(v, date):
        return v.strftime("%Y-%m-%d")
    return v


def _clean(obj):
    if isinstance(obj, dict):
        return {k: _clean(v) for k, v in obj.items()}
    if isinstance(obj, (list, tuple)):
        return [_clean(v) for v in obj]
    if isinstance(obj, datetime):
        return obj.strftime("%Y-%m-%d %H:%M:%S")
    if isinstance(obj, date):
        return obj.strftime("%Y-%m-%d")
    if isinstance(obj, Decimal):
        return float(obj)
    return obj


def json_response(obj, status=200):
    return JSONResponse(content=_clean(obj), status_code=status)


def envelope(code, message, data=None, status=200):
    body = {"code": code, "message": message}
    if data is not None:
        body["data"] = data
    body["timestamp"] = int(time.time() * 1000)
    return json_response(body, status=status)


def ok(data=None, message="操作成功"):
    return envelope(200, message, data)


def err(message, code=500, status=200):
    return envelope(code, message, None, status=status)


def page_result(records, total, page, size):
    pages = (total + size - 1) // size if size else 0
    return {"records": records, "total": total, "page": page, "size": size,
            "pages": pages}


def spring_page(content, total, page0, size):
    """Spring Data Page JSON shape, as produced by the JPA controllers."""
    total_pages = (total + size - 1) // size if size else 0
    return {
        "content": content,
        "pageable": {"pageNumber": page0, "pageSize": size,
                     "sort": {"empty": True, "sorted": False, "unsorted": True},
                     "offset": page0 * size, "paged": True, "unpaged": False},
        "last": page0 + 1 >= total_pages,
        "totalElements": total,
        "totalPages": total_pages,
        "size": size,
        "number": page0,
        "sort": {"empty": True, "sorted": False, "unsorted": True},
        "first": page0 == 0,
        "numberOfElements": len(content),
        "empty": len(content) == 0,
    }
