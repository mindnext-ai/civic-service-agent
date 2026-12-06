"""Legacy smart-search 2.0 endpoints used by ModelSearch.vue (/search).

Frontend calls (public page, fetch without token):
  POST /api/select/person  body: {xingMing, xingBie, shenFenZheng, ...}
  POST /api/select/horse    body: {address, area, owner, buildYear}
  POST /api/select/car      body: {brand, model, plateNumber, owner}
  POST /api/select/land     body: {location, area, type, owner}
  POST /api/select/all      body: {keyword, category, fields}

It expects {code: 1, data: [...]} (note code==1, not 200). Response rows use the
pinyin field names the page renders.
"""
from fastapi import APIRouter, Body, Depends
from sqlalchemy import or_
from sqlalchemy.orm import Session

from ..db import get_db
from ..envelope import json_response
from ..mask import _mask_id
from ..models_gen import Farmer, Field, House, HouseholdRegistration, Vehicle

router = APIRouter(prefix="/select", tags=["select"])


def _date(v):
    try:
        return v.strftime("%Y-%m-%d") if v else None
    except Exception:
        return v


def _f(v):
    try:
        return float(v) if v is not None else None
    except Exception:
        return v


def _person(r):
    return {
        "id": r.id, "huHao": r.family_id, "xingMing": r.name,
        "yuHuZhuGuanXi": r.relationship_with_householder, "xingBie": r.gender,
        "chuShengDi": r.birth_place or r.native_place, "minZu": r.nationality,
        "jiGuan": r.native_place,
        "shenFenZheng": _mask_id(r.id_card) if r.id_card else None,
        "wenHuaChengDu": r.education, "hunYinType": r.marital_status,
        "zhiYe": r.occupation, "zhuZhi": r.address,
        "shengDay": _date(r.birth_date), "geRenId": r.id,
    }


def _house(r):
    return {"id": r.id, "address": r.address, "area": _f(r.area),
            "owner": r.owner, "buildYear": r.build_year}


def _car(r):
    return {"id": r.id, "brand": r.brand, "model": r.model,
            "plateNumber": r.plate_number, "owner": r.owner}


def _land(r, owner_name=None):
    return {"id": r.id, "location": r.field_name, "area": _f(r.field_area),
            "type": r.land_type, "owner": owner_name}


PEOPLE_Q = {"xingMing": "name", "xingBie": "gender", "shenFenZheng": "id_card",
           "zhuZhi": "address", "wenHuaChengDu": "education", "zhiYe": "occupation",
           "minZu": "nationality", "hunYinType": "marital_status",
           "chuShengDi": "birth_place", "jiGuan": "native_place", "huHao": "family_id"}
HOUSE_Q = {"address": "address", "owner": "owner", "buildYear": "build_year", "area": "area"}
CAR_Q = {"brand": "brand", "model": "model", "plateNumber": "plate_number", "owner": "owner"}
LAND_Q = {"location": "field_name", "type": "land_type", "area": "field_area"}


def _apply(q, model, body, mapping):
    for k, v in (body or {}).items():
        if v in (None, ""):
            continue
        col = mapping.get(k)
        if col and hasattr(model, col):
            q = q.filter(getattr(model, col) == v)
    return q


def _ok(rows):
    return json_response({"code": 1, "message": "success", "data": rows})


@router.post("/person")
def select_person(body: dict = Body(...), db: Session = Depends(get_db)):
    q = db.query(HouseholdRegistration).filter(
        HouseholdRegistration.is_deleted == False)  # noqa: E712
    q = _apply(q, HouseholdRegistration, body, PEOPLE_Q)
    return _ok([_person(r) for r in q.order_by(HouseholdRegistration.id).limit(500).all()])


@router.post("/horse")
def select_horse(body: dict = Body(...), db: Session = Depends(get_db)):
    q = db.query(House).filter(House.is_deleted == False)  # noqa: E712
    q = _apply(q, House, body, HOUSE_Q)
    return _ok([_house(r) for r in q.order_by(House.id).limit(500).all()])


@router.post("/car")
def select_car(body: dict = Body(...), db: Session = Depends(get_db)):
    q = db.query(Vehicle).filter(Vehicle.is_deleted == False)  # noqa: E712
    q = _apply(q, Vehicle, body, CAR_Q)
    return _ok([_car(r) for r in q.order_by(Vehicle.id).limit(500).all()])


@router.post("/land")
def select_land(body: dict = Body(...), db: Session = Depends(get_db)):
    q = db.query(Field).filter(Field.is_deleted == False)  # noqa: E712
    q = _apply(q, Field, body, LAND_Q)
    owners = {f.id: f.farmer_name for f in db.query(Farmer).all()}
    return _ok([_land(r, owners.get(r.farmer_id)) for r in q.order_by(Field.id).limit(500).all()])


@router.post("/all")
def select_all(body: dict = Body(...), db: Session = Depends(get_db)):
    keyword = (body or {}).get("keyword") or ""
    category = (body or {}).get("category") or "people"
    fields = (body or {}).get("fields")

    if category == "houses":
        model, mapping, conv, textcols = House, HOUSE_Q, _house, ["address", "owner"]
        base = db.query(House).filter(House.is_deleted == False)  # noqa: E712
    elif category == "cars":
        model, mapping, conv, textcols = Vehicle, CAR_Q, _car, ["brand", "model", "plate_number", "owner"]
        base = db.query(Vehicle).filter(Vehicle.is_deleted == False)  # noqa: E712
    elif category == "land":
        model, mapping, conv, textcols = Field, LAND_Q, None, ["field_name", "land_type", "location_code"]
        base = db.query(Field).filter(Field.is_deleted == False)  # noqa: E712
    else:
        model, mapping, conv, textcols = (HouseholdRegistration, PEOPLE_Q, _person,
                                          ["name", "id_card", "phone", "address", "education", "occupation"])
        base = db.query(HouseholdRegistration).filter(
            HouseholdRegistration.is_deleted == False)  # noqa: E712

    if keyword:
        if fields:
            cols = [mapping.get(f) for f in fields if mapping.get(f)]
            cols = [c for c in cols if c and hasattr(model, c)]
        else:
            cols = [c for c in textcols if hasattr(model, c)]
        if cols:
            base = base.filter(or_(*[getattr(model, c).like(f"%{keyword}%") for c in cols]))

    rows = base.order_by(model.id).limit(500).all()
    if category == "land":
        owners = {f.id: f.farmer_name for f in db.query(Farmer).all()}
        return _ok([_land(r, owners.get(r.farmer_id)) for r in rows])
    return _ok([conv(r) for r in rows])
