"""Town-management modules: news, carousel, notifications, tasks,
login logs, household registration."""
from datetime import datetime, timedelta
import asyncio
import json

from fastapi import APIRouter, Body, Depends, Request
from fastapi.responses import StreamingResponse
from sqlalchemy import or_
from sqlalchemy.orm import Session

from ..crud import page_map, stamp_new, stamp_update
from ..db import SessionLocal, get_db
from ..deps import get_current_user
from ..envelope import err, ok, page_result
from ..generic import apply_body, generic_dict
from ..security import decode_token
from ..models_gen import (HouseholdRegistration, LoginLog, SysCarousel,
                          SysNews, SysNotifications, SysTasks, User)

news = APIRouter(prefix="/news", tags=["news"])
carousel = APIRouter(prefix="/carousel", tags=["carousel"])
notifications = APIRouter(prefix="/notifications", tags=["notifications"])
tasks = APIRouter(prefix="/tasks", tags=["tasks"])
login_logs = APIRouter(prefix="/login-logs", tags=["login-logs"])
household = APIRouter(prefix="/village/household-registration",
                      tags=["household-registration"])
AUTH = Depends(get_current_user)


# ---------------- news ----------------

@news.get("/all")
def news_grouped(db: Session = Depends(get_db), _=AUTH):
    rows = db.query(SysNews).filter(SysNews.deleted == False).all()  # noqa: E712
    grouped = {}
    for n in rows:
        grouped.setdefault(n.category or "其他", []).append(generic_dict(n))
    return ok(grouped)


@news.get("/category/{category}")
def news_by_category(category: str, db: Session = Depends(get_db), _=AUTH):
    rows = db.query(SysNews).filter(
        SysNews.category == category, SysNews.deleted == False).all()  # noqa: E712
    return ok([generic_dict(n) for n in rows])


@news.get("/search")
def news_search(keyword: str = "", category: str = None,
                db: Session = Depends(get_db), _=AUTH):
    q = db.query(SysNews).filter(SysNews.deleted == False)  # noqa: E712
    if keyword:
        q = q.filter(or_(SysNews.title.like(f"%{keyword}%"),
                         SysNews.content.like(f"%{keyword}%")))
    if category:
        q = q.filter(SysNews.category == category)
    return ok([generic_dict(n) for n in q.all()])


@news.get("/list")
def news_list(page: int = 1, size: int = 10, category: str = None,
              status: str = None, keyword: str = None,
              db: Session = Depends(get_db), _=AUTH):
    q = db.query(SysNews).filter(SysNews.deleted == False)  # noqa: E712
    if category:
        q = q.filter(SysNews.category == category)
    if status not in (None, ""):
        try:
            q = q.filter(SysNews.status == int(status))
        except (TypeError, ValueError):
            pass
    if keyword:
        q = q.filter(or_(SysNews.title.like(f"%{keyword}%"),
                         SysNews.content.like(f"%{keyword}%")))
    total = q.count()
    rows = q.order_by(SysNews.id.desc()).offset((page - 1) * size) \
        .limit(size).all()
    return ok(page_result([generic_dict(n) for n in rows], total, page, size))


@news.get("/overview")
def news_overview(db: Session = Depends(get_db), _=AUTH):
    q = db.query(SysNews).filter(SysNews.deleted == False)  # noqa: E712
    total = q.count()
    published = q.filter(SysNews.status == 1).count()
    views = sum(n.view_count or 0 for n in q.all())
    return ok({"totalCount": total, "publishedCount": published,
               "draftCount": total - published, "totalViews": views})


@news.post("")
def news_create(body: dict = Body(...), db: Session = Depends(get_db),
                current=AUTH):
    n = SysNews()
    apply_body(n, body)
    if n.view_count is None:
        n.view_count = 0
    stamp_new(n, current)
    db.add(n)
    db.commit()
    db.refresh(n)
    return ok(generic_dict(n), "创建新闻成功")


@news.get("/{nid}")
def news_one(nid: int, db: Session = Depends(get_db), _=AUTH):
    n = db.query(SysNews).filter(SysNews.id == nid).first()
    if n is None:
        return err("新闻不存在")
    return ok(generic_dict(n))


@news.put("/{nid}")
def news_update(nid: int, body: dict = Body(...),
                db: Session = Depends(get_db), current=AUTH):
    n = db.query(SysNews).filter(SysNews.id == nid).first()
    if n is None:
        return err("新闻不存在")
    apply_body(n, body)
    stamp_update(n, current)
    db.commit()
    db.refresh(n)
    return ok(generic_dict(n), "更新新闻成功")


@news.delete("/{nid}")
def news_delete(nid: int, db: Session = Depends(get_db), _=AUTH):
    n = db.query(SysNews).filter(SysNews.id == nid).first()
    if n is not None:
        n.deleted = True
        db.commit()
    return ok(None, "删除新闻成功")


@news.post("/{nid}/publish")
def news_publish(nid: int, db: Session = Depends(get_db), current=AUTH):
    n = db.query(SysNews).filter(SysNews.id == nid).first()
    if n is None:
        return err("新闻不存在")
    n.status = 1
    stamp_update(n, current)
    db.commit()
    return ok(None, "发布新闻成功")


@news.post("/{nid}/view")
def news_view(nid: int, db: Session = Depends(get_db), _=AUTH):
    n = db.query(SysNews).filter(SysNews.id == nid).first()
    if n is None:
        return err("新闻不存在")
    n.view_count = (n.view_count or 0) + 1
    db.commit()
    return ok(None, "更新阅读次数成功")


# ---------------- carousel ----------------

def _carousel_list(db, enabled_only=False):
    q = db.query(SysCarousel).filter(SysCarousel.deleted == False)  # noqa: E712
    if enabled_only:
        q = q.filter(SysCarousel.status == 1)
    return q.order_by(SysCarousel.sort_order, SysCarousel.id).all()


@carousel.get("/images")
def carousel_all(db: Session = Depends(get_db)):
    return ok([generic_dict(c) for c in _carousel_list(db)])


@carousel.get("/images/enabled")
def carousel_enabled(db: Session = Depends(get_db)):
    return ok([generic_dict(c) for c in _carousel_list(db, True)])


@carousel.post("/images")
def carousel_create(body: dict = Body(...), db: Session = Depends(get_db),
                    current=AUTH):
    c = SysCarousel()
    apply_body(c, body)
    stamp_new(c, current)
    db.add(c)
    db.commit()
    db.refresh(c)
    return ok(generic_dict(c), "创建轮播图成功")


@carousel.get("/images/{cid}")
def carousel_one(cid: int, db: Session = Depends(get_db), _=AUTH):
    c = db.query(SysCarousel).filter(SysCarousel.id == cid).first()
    if c is None:
        return err("轮播图不存在")
    return ok(generic_dict(c))


@carousel.put("/images/{cid}")
def carousel_update(cid: int, body: dict = Body(...),
                    db: Session = Depends(get_db), current=AUTH):
    c = db.query(SysCarousel).filter(SysCarousel.id == cid).first()
    if c is None:
        return err("轮播图不存在")
    apply_body(c, body)
    stamp_update(c, current)
    db.commit()
    db.refresh(c)
    return ok(generic_dict(c), "更新轮播图成功")


@carousel.delete("/images/{cid}")
def carousel_delete(cid: int, db: Session = Depends(get_db), _=AUTH):
    c = db.query(SysCarousel).filter(SysCarousel.id == cid).first()
    if c is not None:
        c.deleted = True
        db.commit()
    return ok(None, "删除轮播图成功")


@carousel.post("/images/{cid}/toggle")
def carousel_toggle(cid: int, db: Session = Depends(get_db), _=AUTH):
    c = db.query(SysCarousel).filter(SysCarousel.id == cid).first()
    if c is None:
        return err("轮播图不存在")
    c.status = 0 if c.status == 1 else 1
    db.commit()
    return ok(None, "状态切换成功")


@carousel.put("/images/{cid}/sort")
def carousel_sort(cid: int, sortOrder: int, db: Session = Depends(get_db),
                  _=AUTH):
    c = db.query(SysCarousel).filter(SysCarousel.id == cid).first()
    if c is None:
        return err("轮播图不存在")
    c.sort_order = sortOrder
    db.commit()
    return ok(None, "排序更新成功")


# ---------------- notifications ----------------

@notifications.get("/my-notifications")
def my_notifications(db: Session = Depends(get_db), current=AUTH):
    rows = db.query(SysNotifications).filter(
        SysNotifications.user_id == current.id,
        SysNotifications.is_deleted == False).order_by(  # noqa: E712
        SysNotifications.id.desc()).all()
    return ok([generic_dict(n) for n in rows], "获取通知列表成功")


@notifications.get("/my-notifications/page")
def my_notifications_page(page: int = 0, size: int = 10,
                          db: Session = Depends(get_db), current=AUTH):
    q = db.query(SysNotifications).filter(
        SysNotifications.user_id == current.id,
        SysNotifications.is_deleted == False)  # noqa: E712
    total = q.count()
    rows = q.order_by(SysNotifications.id.desc()) \
        .offset(page * size).limit(size).all()
    from ..envelope import spring_page
    data = spring_page([generic_dict(n) for n in rows], total, page, size)
    return ok(data, "获取通知列表成功")


@notifications.get("/stream")
async def notifications_stream(token: str):
    """SSE: push unread count changes to the browser (token via query)."""
    try:
        claims = decode_token(token)
        username = claims.get("username")
    except Exception:
        return err("未提供有效授权")
    if not username:
        return err("未提供有效授权")

    async def gen():
        last = -1
        for _ in range(120):  # ~10 minutes per connection
            db = SessionLocal()
            try:
                user = db.query(User).filter(
                    User.username == username,
                    User.is_deleted == False).first()  # noqa: E712
                if user is None:
                    break
                unread = db.query(SysNotifications).filter(
                    SysNotifications.user_id == user.id,
                    SysNotifications.is_read == False,  # noqa: E712
                    SysNotifications.is_deleted == False).count()  # noqa: E712
                if unread != last:
                    yield "data: " + json.dumps({"unread": unread},
                                                ensure_ascii=False) + "\n\n"
                    last = unread
                else:
                    yield ": ping\n\n"
            finally:
                db.close()
            await asyncio.sleep(5)

    return StreamingResponse(gen(), media_type="text/event-stream",
                             headers={"Cache-Control": "no-cache",
                                      "X-Accel-Buffering": "no"})


@notifications.get("/my-notifications/unread-count")
def unread_count(db: Session = Depends(get_db), current=AUTH):
    n = db.query(SysNotifications).filter(
        SysNotifications.user_id == current.id,
        SysNotifications.is_read == False,  # noqa: E712
        SysNotifications.is_deleted == False).count()  # noqa: E712
    return ok(n, "获取未读数量成功")


@notifications.put("/{nid}/read")
def mark_read(nid: int, db: Session = Depends(get_db), current=AUTH):
    n = db.query(SysNotifications).filter(
        SysNotifications.id == nid,
        SysNotifications.user_id == current.id).first()
    if n is None:
        return err("通知不存在")
    n.is_read = True
    n.read_time = datetime.now()
    db.commit()
    db.refresh(n)
    return ok(generic_dict(n), "标记已读成功")


@notifications.put("/mark-all-read")
def mark_all_read(db: Session = Depends(get_db), current=AUTH):
    rows = db.query(SysNotifications).filter(
        SysNotifications.user_id == current.id,
        SysNotifications.is_read == False).all()  # noqa: E712
    for n in rows:
        n.is_read = True
        n.read_time = datetime.now()
    db.commit()
    return ok(None, "全部标记已读成功")


@notifications.delete("/{nid}")
def delete_notification(nid: int, db: Session = Depends(get_db),
                        current=AUTH):
    n = db.query(SysNotifications).filter(
        SysNotifications.id == nid,
        SysNotifications.user_id == current.id).first()
    if n is not None:
        n.is_deleted = True
        db.commit()
    return ok(None, "删除通知成功")


# ---------------- tasks ----------------

def _task_stats(db, user_id):
    q = db.query(SysTasks).filter(
        SysTasks.assignee_id == user_id,
        SysTasks.is_deleted == False)  # noqa: E712
    total = q.count()
    done = q.filter(SysTasks.status == "COMPLETED").count()
    pending = q.filter(SysTasks.status == "PENDING").count()
    doing = q.filter(SysTasks.status == "IN_PROGRESS").count()
    return {"totalTasks": total, "completedTasks": done,
            "pendingTasks": pending, "inProgressTasks": doing}


@tasks.get("/my-tasks")
def my_tasks(db: Session = Depends(get_db), current=AUTH):
    rows = db.query(SysTasks).filter(
        SysTasks.assignee_id == current.id,
        SysTasks.is_deleted == False).order_by(SysTasks.id.desc()).all()  # noqa: E712
    return ok([generic_dict(t) for t in rows])


@tasks.get("/my-tasks/page")
def my_tasks_page(page: int = 0, size: int = 10,
                  db: Session = Depends(get_db), current=AUTH):
    q = db.query(SysTasks).filter(
        SysTasks.assignee_id == current.id,
        SysTasks.is_deleted == False)  # noqa: E712
    total = q.count()
    rows = q.order_by(SysTasks.id.desc()).offset(page * size) \
        .limit(size).all()
    from ..envelope import spring_page
    return ok(spring_page([generic_dict(t) for t in rows], total, page, size))


@tasks.get("/my-tasks/statistics")
def my_task_statistics(db: Session = Depends(get_db), current=AUTH):
    return ok(_task_stats(db, current.id))


@tasks.get("/my-tasks/overdue")
def my_overdue(db: Session = Depends(get_db), current=AUTH):
    rows = db.query(SysTasks).filter(
        SysTasks.assignee_id == current.id,
        SysTasks.is_deleted == False,  # noqa: E712
        SysTasks.deadline < datetime.now(),
        SysTasks.status != "COMPLETED").all()
    return ok([generic_dict(t) for t in rows])


@tasks.get("/my-tasks/today")
def my_today(db: Session = Depends(get_db), current=AUTH):
    start = datetime.now().replace(hour=0, minute=0, second=0, microsecond=0)
    end = start + timedelta(days=1)
    rows = db.query(SysTasks).filter(
        SysTasks.assignee_id == current.id,
        SysTasks.is_deleted == False,  # noqa: E712
        SysTasks.deadline >= start, SysTasks.deadline < end).all()
    return ok([generic_dict(t) for t in rows])


@tasks.get("/my-tasks/urgent")
def my_urgent(db: Session = Depends(get_db), current=AUTH):
    rows = db.query(SysTasks).filter(
        SysTasks.assignee_id == current.id,
        SysTasks.is_deleted == False,  # noqa: E712
        SysTasks.priority == "URGENT").all()
    return ok([generic_dict(t) for t in rows])


@tasks.get("/my-tasks/search")
def my_search(keyword: str = "", db: Session = Depends(get_db), current=AUTH):
    rows = db.query(SysTasks).filter(
        SysTasks.assignee_id == current.id,
        SysTasks.is_deleted == False,  # noqa: E712
        SysTasks.title.like(f"%{keyword}%")).all()
    return ok([generic_dict(t) for t in rows], "搜索任务成功")


@tasks.get("/created-by-me")
def created_by_me(db: Session = Depends(get_db), current=AUTH):
    rows = db.query(SysTasks).filter(
        SysTasks.creator_id == current.id,
        SysTasks.is_deleted == False).all()  # noqa: E712
    return ok([generic_dict(t) for t in rows])


@tasks.post("")
def task_create(body: dict = Body(...), db: Session = Depends(get_db),
                current=AUTH):
    t = SysTasks()
    apply_body(t, body)
    if t.creator_id is None:
        t.creator_id = current.id
    if t.status is None:
        t.status = "PENDING"
    stamp_new(t, current)
    db.add(t)
    db.commit()
    db.refresh(t)
    return ok(generic_dict(t), "创建任务成功")


@tasks.get("/{tid}")
def task_one(tid: int, db: Session = Depends(get_db), _=AUTH):
    t = db.query(SysTasks).filter(SysTasks.id == tid).first()
    if t is None:
        return err("任务不存在")
    return ok(generic_dict(t))


@tasks.put("/{tid}")
def task_update(tid: int, body: dict = Body(...),
                db: Session = Depends(get_db), current=AUTH):
    t = db.query(SysTasks).filter(SysTasks.id == tid).first()
    if t is None:
        return err("任务不存在")
    apply_body(t, body)
    stamp_update(t, current)
    db.commit()
    db.refresh(t)
    return ok(generic_dict(t), "更新任务成功")


@tasks.delete("/{tid}")
def task_delete(tid: int, db: Session = Depends(get_db), _=AUTH):
    t = db.query(SysTasks).filter(SysTasks.id == tid).first()
    if t is not None:
        t.is_deleted = True
        db.commit()
    return ok(None, "删除任务成功")


@tasks.post("/{tid}/assign/{uid}")
def task_assign(tid: int, uid: int, db: Session = Depends(get_db),
                current=AUTH):
    t = db.query(SysTasks).filter(SysTasks.id == tid).first()
    if t is None:
        return err("任务不存在")
    t.assignee_id = uid
    stamp_update(t, current)
    db.commit()
    db.refresh(t)
    return ok(generic_dict(t), "分配任务成功")


@tasks.post("/{tid}/complete")
def task_complete(tid: int, body: dict = Body(None),
                  db: Session = Depends(get_db), current=AUTH):
    t = db.query(SysTasks).filter(SysTasks.id == tid).first()
    if t is None:
        return err("任务不存在")
    t.status = "COMPLETED"
    t.completed_time = datetime.now()
    if body and body.get("completionNotes"):
        t.completion_notes = body["completionNotes"]
    stamp_update(t, current)
    db.commit()
    db.refresh(t)
    return ok(generic_dict(t), "完成任务成功")


@tasks.post("/{tid}/cancel")
def task_cancel(tid: int, db: Session = Depends(get_db), current=AUTH):
    t = db.query(SysTasks).filter(SysTasks.id == tid).first()
    if t is None:
        return err("任务不存在")
    t.status = "CANCELLED"
    stamp_update(t, current)
    db.commit()
    db.refresh(t)
    return ok(generic_dict(t), "取消任务成功")


# ---------------- login logs ----------------

def _log_page(db, q, page, size):
    total = q.count()
    rows = q.order_by(LoginLog.id.desc()).offset(page * size) \
        .limit(size).all()
    from ..envelope import spring_page
    return spring_page([generic_dict(r) for r in rows], total, page, size)


@login_logs.get("/page")
def logs_page(page: int = 0, size: int = 10, db: Session = Depends(get_db),
              _=AUTH):
    q = db.query(LoginLog).filter(LoginLog.is_deleted == False)  # noqa: E712
    return ok(_log_page(db, q, page, size), "获取登录日志成功")


@login_logs.get("/user/{uid}")
def logs_by_user(uid: int, db: Session = Depends(get_db), _=AUTH):
    rows = db.query(LoginLog).filter(LoginLog.user_id == uid).order_by(
        LoginLog.id.desc()).all()
    return ok([generic_dict(r) for r in rows], "获取用户登录日志成功")


@login_logs.get("/user/{uid}/page")
def logs_by_user_page(uid: int, page: int = 0, size: int = 10,
                      db: Session = Depends(get_db), _=AUTH):
    q = db.query(LoginLog).filter(LoginLog.user_id == uid)
    return ok(_log_page(db, q, page, size), "获取用户登录日志成功")


@login_logs.get("/time-range")
def logs_by_time(startTime: str, endTime: str,
                 db: Session = Depends(get_db), _=AUTH):
    rows = db.query(LoginLog).filter(
        LoginLog.login_time >= startTime, LoginLog.login_time <= endTime) \
        .order_by(LoginLog.id.desc()).all()
    return ok([generic_dict(r) for r in rows], "获取时间范围内登录日志成功")


@login_logs.get("/user/{uid}/statistics")
def user_log_statistics(uid: int, db: Session = Depends(get_db), _=AUTH):
    q = db.query(LoginLog).filter(LoginLog.user_id == uid)
    total = q.count()
    success = q.filter(LoginLog.login_status == "SUCCESS").count()
    return ok({"totalLogins": total, "successLogins": success,
               "failedLogins": total - success}, "获取用户登录日志成功")


@login_logs.get("/statistics")
def system_log_statistics(db: Session = Depends(get_db), _=AUTH):
    now = datetime.now()
    day_start = now.replace(hour=0, minute=0, second=0, microsecond=0)
    week_start = day_start - timedelta(days=now.weekday())
    month_start = day_start.replace(day=1)
    q = db.query(LoginLog)
    return ok({
        "totalLogins": q.count(),
        "todayLogins": q.filter(LoginLog.login_time >= day_start).count(),
        "weekLogins": q.filter(LoginLog.login_time >= week_start).count(),
        "monthLogins": q.filter(LoginLog.login_time >= month_start).count()},
        "获取系统登录统计成功")


@login_logs.get("/suspicious")
def suspicious(db: Session = Depends(get_db), _=AUTH):
    rows = db.query(LoginLog).filter(
        LoginLog.login_status == "FAILED").order_by(LoginLog.id.desc()) \
        .limit(50).all()
    return ok([generic_dict(r) for r in rows], "检测异常登录成功")


@login_logs.delete("/cleanup")
def cleanup(days: int = 90, db: Session = Depends(get_db), _=AUTH):
    cutoff = datetime.now() - timedelta(days=days)
    n = db.query(LoginLog).filter(LoginLog.login_time < cutoff) \
        .delete(synchronize_session=False)
    db.commit()
    return ok(f"成功清理{n}条过期日志", "清理过期日志成功")


# ---------------- household registration ----------------

@household.get("/search")
def household_search(request: Request, db: Session = Depends(get_db),
                     _=AUTH):
    qp = request.query_params
    q = db.query(HouseholdRegistration).filter(
        HouseholdRegistration.is_deleted == False)  # noqa: E712
    if qp.get("name"):
        q = q.filter(HouseholdRegistration.name.like(f"%{qp['name']}%"))
    if qp.get("idCard"):
        q = q.filter(HouseholdRegistration.id_card == qp["idCard"])
    if qp.get("phone"):
        q = q.filter(HouseholdRegistration.phone.like(f"%{qp['phone']}%"))
    if qp.get("villageId"):
        q = q.filter(HouseholdRegistration.village_id == int(qp["villageId"]))
    if qp.get("gender"):
        q = q.filter(HouseholdRegistration.gender == qp["gender"])
    return ok([generic_dict(r) for r in q.all()], "搜索成功")


@household.get("/statistics")
def household_statistics(db: Session = Depends(get_db), _=AUTH):
    q = db.query(HouseholdRegistration).filter(
        HouseholdRegistration.is_deleted == False)  # noqa: E712
    total = q.count()
    residents = q.filter(HouseholdRegistration.is_resident == True).count()  # noqa: E712
    migrants = q.filter(HouseholdRegistration.is_migrant == True).count()  # noqa: E712
    male = q.filter(HouseholdRegistration.gender.in_(["MALE", "男"])).count()
    female = q.filter(HouseholdRegistration.gender.in_(["FEMALE", "女"])).count()
    return ok({"totalCount": total, "maleCount": male,
               "femaleCount": female, "residentCount": residents,
               "migrantCount": migrants})


@household.post("")
def household_create(body: dict = Body(...), db: Session = Depends(get_db),
                     current=AUTH):
    h = HouseholdRegistration()
    apply_body(h, body)
    stamp_new(h, current)
    db.add(h)
    db.commit()
    db.refresh(h)
    return ok(generic_dict(h), "创建成功")


@household.get("/{hid}")
def household_one(hid: int, db: Session = Depends(get_db), _=AUTH):
    h = db.query(HouseholdRegistration).filter(
        HouseholdRegistration.id == hid).first()
    if h is None:
        return err("记录不存在")
    return ok(generic_dict(h), "查询成功")


@household.get("/id-card/{id_card}")
def household_by_id_card(id_card: str, db: Session = Depends(get_db),
                         _=AUTH):
    h = db.query(HouseholdRegistration).filter(
        HouseholdRegistration.id_card == id_card).first()
    if h is None:
        return err("记录不存在")
    return ok(generic_dict(h), "查询成功")


@household.put("/{hid}")
def household_update(hid: int, body: dict = Body(...),
                     db: Session = Depends(get_db), current=AUTH):
    h = db.query(HouseholdRegistration).filter(
        HouseholdRegistration.id == hid).first()
    if h is None:
        return err("记录不存在")
    apply_body(h, body)
    stamp_update(h, current)
    db.commit()
    return ok(True, "更新成功")


@household.delete("/{hid}")
def household_delete(hid: int, db: Session = Depends(get_db), _=AUTH):
    h = db.query(HouseholdRegistration).filter(
        HouseholdRegistration.id == hid).first()
    if h is None:
        return err("记录不存在")
    h.is_deleted = True
    db.commit()
    return ok(True, "删除成功")


@household.post("/batch-delete")
def household_batch_delete(ids: list[int] = Body(...),
                           db: Session = Depends(get_db), _=AUTH):
    db.query(HouseholdRegistration).filter(
        HouseholdRegistration.id.in_(ids)).update(
        {HouseholdRegistration.is_deleted: True}, synchronize_session=False)
    db.commit()
    return ok(True, "批量删除成功")


@household.get("")
def household_list(request: Request, db: Session = Depends(get_db), _=AUTH):
    qp = request.query_params
    page = int(qp.get("pageNum") or qp.get("page") or 1)
    size = int(qp.get("pageSize") or qp.get("size") or 10)
    q = db.query(HouseholdRegistration).filter(
        HouseholdRegistration.is_deleted == False)  # noqa: E712
    total = q.count()
    rows = q.order_by(HouseholdRegistration.id.desc()) \
        .offset((page - 1) * size).limit(size).all()
    return ok(page_map(rows, total, page, size, "mp"))


ROUTERS = [news, carousel, notifications, tasks, login_logs, household]
