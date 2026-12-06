"""Fee bills (water/heating/medical/sanitary/land-contract/land-irrigation):
list/detail return entity fields joined with family display fields,
page map is {list,total,current,size,pages}; /generate creates one bill
per active family for a year/month; /statistics returns
{totalCount,paidCount,unpaidCount,paymentRate}."""
from datetime import datetime

from fastapi import APIRouter, Body, Depends, Request
from sqlalchemy.orm import Session

from ..crud import page_map, stamp_new, stamp_update
from ..db import get_db
from ..deps import get_current_user
from ..envelope import err, ok
from ..generic import generic_dict
from ..mask import mask_dict
from ..scope import is_admin, scoped_village
from ..models_gen import (Family, HeatingFeeBill, LandContractFeeBill,
                          LandIrrigationFeeBill, MedicalFeeBill,
                          SanitaryFeeBill, WaterFeeBill)

BILLS = [
    (WaterFeeBill, "/water-fee-bill", True),
    (HeatingFeeBill, "/heating-fee-bill", False),
    (MedicalFeeBill, "/medical-fee-bill", False),
    (SanitaryFeeBill, "/sanitary-fee-bill", False),
    (LandContractFeeBill, "/land-contract-fee-bill", False),
    (LandIrrigationFeeBill, "/land-irrigation-fee-bill", False),
]


def _with_family(db, bill):
    d = generic_dict(bill)
    fam = db.query(Family).filter(Family.id == bill.family_id).first() \
        if getattr(bill, "family_id", None) else None
    d["familyName"] = fam.family_name if fam else None
    d["familyAddress"] = getattr(fam, "family_address", None) if fam else None
    d["familyPhone"] = getattr(fam, "family_phone", None) if fam else None
    d["village"] = getattr(fam, "village", None) if fam else None
    return d


def make_bill_router(model, path, has_month):
    router = APIRouter(prefix=path, tags=[path.strip("/")])
    auth = Depends(get_current_user)

    @router.get("")
    def list_bills(request: Request, db: Session = Depends(get_db), current=auth):
        qp = request.query_params
        page = int(qp.get("page") or 1)
        size = int(qp.get("pageSize") or qp.get("size") or 10)
        q = db.query(model).filter(model.is_deleted == False)  # noqa: E712
        if not is_admin(current):
            v = scoped_village(current)
            if v is None:
                q = q.filter(model.id == -1)
            else:
                q = q.join(Family, model.family_id == Family.id).filter(
                    Family.village_id == v)
        if qp.get("billYear"):
            q = q.filter(model.bill_year == int(qp["billYear"]))
        if has_month and qp.get("billMonth"):
            q = q.filter(model.bill_month == int(qp["billMonth"]))
        if qp.get("paymentStatus"):
            q = q.filter(model.payment_status == qp["paymentStatus"])
        total = q.count()
        rows = q.order_by(model.id.desc()).offset((page - 1) * size) \
            .limit(size).all()
        records = []
        for r in rows:
            d = _with_family(db, r)
            if not is_admin(current):
                d = mask_dict(d)
            records.append(d)
        if qp.get("keyword"):
            kw = qp["keyword"]
            records = [d for d in records
                       if kw in str(d.get("familyName") or "")
                       or kw in str(d.get("familyPhone") or "")
                       or kw in str(d.get("familyAddress") or "")]
            total = len(records)
        return ok({"list": records, "total": total, "current": page,
                   "size": size,
                   "pages": (total + size - 1) // size if size else 0})

    @router.get("/statistics")
    def statistics(request: Request, db: Session = Depends(get_db), current=auth):
        qp = request.query_params
        q = db.query(model).filter(model.is_deleted == False)  # noqa: E712
        if not is_admin(current):
            v = scoped_village(current)
            if v is None:
                q = q.filter(model.id == -1)
            else:
                q = q.join(Family, model.family_id == Family.id).filter(
                    Family.village_id == v)
        if qp.get("billYear") or qp.get("year"):
            q = q.filter(model.bill_year ==
                         int(qp.get("billYear") or qp.get("year")))
        if has_month and qp.get("billMonth"):
            q = q.filter(model.bill_month == int(qp["billMonth"]))
        total = q.count()
        paid = q.filter(model.payment_status == "已缴费").count()
        return ok({"totalCount": total, "paidCount": paid,
                   "unpaidCount": total - paid,
                   "paymentRate": round(paid * 100.0 / total, 2)
                   if total else 0})

    @router.get("/{bill_id}")
    def get_bill(bill_id: int, db: Session = Depends(get_db), current=auth):
        bill = db.query(model).filter(
            model.id == bill_id, model.is_deleted == False).first()  # noqa: E712
        if bill is None:
            return err("未找到该缴费记录")
        if not is_admin(current):
            fam = db.query(Family).filter(Family.id == bill.family_id).first()
            v = scoped_village(current)
            if v is None or fam is None or fam.village_id != v:
                return err("未找到该缴费记录")
            return ok(mask_dict(_with_family(db, bill)))
        return ok(_with_family(db, bill))

    @router.post("/generate")
    def generate(body: dict = Body(...), db: Session = Depends(get_db),
                 current=auth):
        year = body.get("billYear")
        month = body.get("billMonth")
        village_id = body.get("villageId")
        if year is None or (has_month and month is None):
            return err("账单年份和月份不能为空")
        fq = db.query(Family).filter(Family.is_deleted == False)  # noqa: E712
        if village_id:
            fq = fq.filter(Family.village_id == village_id)
        families = fq.all()
        if not families:
            return err("批量生成缴费账单失败")
        created = 0
        for fam in families:
            exists = db.query(model).filter(
                model.family_id == fam.id, model.bill_year == year,
                *([model.bill_month == month] if has_month else []),
                model.is_deleted == False).first()  # noqa: E712
            if exists:
                continue
            bill = model()
            bill.family_id = fam.id
            bill.bill_year = year
            if has_month:
                bill.bill_month = month
            if hasattr(model, "village_id"):
                bill.village_id = village_id
            bill.payment_status = "未缴费"
            stamp_new(bill, current)
            db.add(bill)
            created += 1
        db.commit()
        return ok("批量生成缴费账单成功")

    @router.put("/{bill_id}/payment-status")
    def payment_status(bill_id: int, body: dict = Body(...),
                       db: Session = Depends(get_db), current=auth):
        status = body.get("paymentStatus")
        pay_date = body.get("paymentDate")
        if not status:
            return err("缴费状态不能为空")
        if status == "已缴费" and not pay_date:
            return err("已缴费时，缴费日期不能为空")
        bill = db.query(model).filter(model.id == bill_id).first()
        if bill is None:
            return err("未找到该缴费记录")
        bill.payment_status = status
        if pay_date:
            bill.payment_date = pay_date
        if body.get("remarks") is not None:
            bill.remarks = body["remarks"]
        stamp_update(bill, current)
        db.commit()
        return ok("更新缴费状态成功")

    @router.delete("/{bill_id}")
    def delete_bill(bill_id: int, db: Session = Depends(get_db),
                    current=auth):
        bill = db.query(model).filter(model.id == bill_id).first()
        if bill is None:
            return err("未找到该缴费记录")
        bill.is_deleted = True
        stamp_update(bill, current)
        db.commit()
        return ok("删除成功")

    return router


ROUTERS = [make_bill_router(m, p, hm) for m, p, hm in BILLS]
