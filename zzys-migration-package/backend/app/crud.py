"""Generic CRUD router factory reproducing the archive controllers'
conventions: ApiResponse envelope, {list,total,current,size,pages} paging,
创建成功/更新成功/删除成功 messages, soft-delete where the table has one."""
from datetime import datetime

from fastapi import APIRouter, Body, Depends, Request
from sqlalchemy import or_
from sqlalchemy.orm import Session

from .db import get_db
from .deps import get_current_user, require_roles
from .envelope import err, ok
from .generic import apply_body, generic_dict
from .mask import mask_dict
from .models_gen import Base
from .scope import apply_village_scope, is_admin

GEN_A = ("created_by", "created_time", "updated_by", "updated_time")
GEN_B = ("create_by", "create_time", "update_by", "update_time")


def _cols(model):
    return [c.key for c in model.__table__.columns]


def _by_value(obj, field, username, user_id):
    """Audit 'by' fields are usernames (varchar) in most tables, but
    sys_news/sys_carousel store the numeric user id (bigint)."""
    from sqlalchemy import BigInteger, Integer
    col = obj.__table__.columns.get(field)
    if col is None:
        return
    if isinstance(col.type, (BigInteger, Integer)):
        if user_id is not None:
            setattr(obj, field, user_id)
    else:
        setattr(obj, field, username)


def _who(user):
    return getattr(user, "username", user), getattr(user, "id", None)


def stamp_new(obj, user):
    username, user_id = _who(user)
    cols = _cols(type(obj))
    now = datetime.now()
    for f in ("created_by", "create_by", "updated_by", "update_by"):
        if f in cols:
            _by_value(obj, f, username, user_id)
    for f in ("created_time", "create_time", "updated_time", "update_time"):
        if f in cols:
            setattr(obj, f, now)
    if "is_deleted" in cols:
        obj.is_deleted = False
    if "deleted" in cols:
        obj.deleted = False
    if "version" in cols:
        obj.version = 0


def stamp_update(obj, user):
    username, user_id = _who(user)
    cols = _cols(type(obj))
    now = datetime.now()
    for f in ("updated_by", "update_by"):
        if f in cols:
            _by_value(obj, f, username, user_id)
    for f in ("updated_time", "update_time"):
        if f in cols:
            setattr(obj, f, now)
    if "version" in cols and obj.version is not None:
        obj.version = obj.version + 1


def _ser(r, mask=False):
    d = generic_dict(r)
    return mask_dict(d) if mask else d


def page_map(rows, total, page, size, style="list", mask=False):
    if style == "mp":  # MyBatis-Plus Page serialization
        return {"records": [_ser(r, mask) for r in rows], "total": total,
                "size": size, "current": page,
                "pages": (total + size - 1) // size if size else 0}
    if style == "map_pagesize":
        return {"records": [_ser(r, mask) for r in rows], "total": total,
                "current": page, "pageSize": size}
    return {"list": [_ser(r, mask) for r in rows], "total": total,
            "current": page, "size": size,
            "pages": (total + size - 1) // size if size else 0}


def make_crud_router(*, model, path, filters=None, keyword_fields=None,
                     soft_col="__auto__", write_roles=None,
                     update_style="string", batch_route="batch-delete",
                     not_found_msg="未找到记录", order_desc=True,
                     create_msg="创建成功", page_style="list",
                     list_path="", include_all=False):
    """filters: {query_param: (column, 'eq'|'like')}"""
    cols = _cols(model)
    if soft_col == "__auto__":
        soft_col = "is_deleted" if "is_deleted" in cols else \
            ("deleted" if "deleted" in cols else None)
    filters = filters or {}
    router = APIRouter(prefix=path, tags=[path.strip("/")])
    write_dep = Depends(require_roles(*write_roles)) if write_roles \
        else Depends(get_current_user)
    read_dep = Depends(get_current_user)

    def alive(q):
        if soft_col:
            return q.filter(getattr(model, soft_col) == False)  # noqa: E712
        return q

    @router.post("")
    def create(body: dict = Body(...), db: Session = Depends(get_db),
               current=write_dep):
        obj = model()
        apply_body(obj, body)
        stamp_new(obj, current)
        db.add(obj)
        db.commit()
        db.refresh(obj)
        return ok(generic_dict(obj), create_msg)

    @router.get(list_path)
    def list_items(request: Request, db: Session = Depends(get_db),
                   _=read_dep):
        qp = request.query_params
        page = int(qp.get("page") or qp.get("pageNum") or qp.get("current") or 1)
        size = int(qp.get("size") or qp.get("pageSize") or 10)
        q = apply_village_scope(alive(db.query(model)), model, _)
        for param, (col, mode) in filters.items():
            v = qp.get(param)
            if v is not None and v != "" and hasattr(model, col):
                if mode == "like":
                    q = q.filter(getattr(model, col).like(f"%{v}%"))
                else:
                    q = q.filter(getattr(model, col) == v)
        kw = qp.get("keyword")
        if kw and keyword_fields:
            q = q.filter(or_(*[getattr(model, f).like(f"%{kw}%")
                               for f in keyword_fields if hasattr(model, f)]))
        total = q.count()
        order_col = model.id.desc() if order_desc else model.id.asc()
        rows = q.order_by(order_col).offset((page - 1) * size).limit(size).all()
        return ok(page_map(rows, total, page, size, page_style,
                           mask=not is_admin(_)))

    @router.get("/all")
    def all_items(db: Session = Depends(get_db), _=read_dep):
        rows = apply_village_scope(alive(db.query(model)), model, _) \
            .order_by(model.id).limit(1000).all()
        return ok([_ser(r, not is_admin(_)) for r in rows])

    @router.get("/{item_id}")
    def get_one(item_id: int, db: Session = Depends(get_db), _=read_dep):
        obj = apply_village_scope(alive(db.query(model)), model, _) \
            .filter(model.id == item_id).first()
        if obj is None:
            return err(not_found_msg)
        return ok(_ser(obj, not is_admin(_)))

    @router.put("/{item_id}")
    def update(item_id: int, body: dict = Body(...),
               db: Session = Depends(get_db), current=write_dep):
        obj = apply_village_scope(db.query(model), model, current) \
            .filter(model.id == item_id).first()
        if obj is None:
            return err("记录不存在")
        apply_body(obj, body)
        stamp_update(obj, current)
        db.commit()
        if update_style == "entity":
            db.refresh(obj)
            return ok(generic_dict(obj), "更新成功")
        return ok("更新成功")

    @router.delete("/{item_id}")
    def delete(item_id: int, db: Session = Depends(get_db), _=write_dep):
        obj = apply_village_scope(db.query(model), model, _) \
            .filter(model.id == item_id).first()
        if obj is None:
            return err("记录不存在")
        if soft_col:
            setattr(obj, soft_col, True)
            stamp_update(obj, _)
            db.commit()
        else:
            db.delete(obj)
            db.commit()
        return ok("删除成功")

    if batch_route:
        @router.post(f"/{batch_route}")
        def batch_delete(body=Body(...),
                         db: Session = Depends(get_db), current=write_dep):
            ids = body.get("ids") if isinstance(body, dict) else body
            if not ids:
                return err("请选择要删除的记录")
            rows = db.query(model).filter(model.id.in_(ids)).all()
            for obj in rows:
                if soft_col:
                    setattr(obj, soft_col, True)
                    stamp_update(obj, current)
                else:
                    db.delete(obj)
            db.commit()
            return ok("批量删除成功")

    return router
