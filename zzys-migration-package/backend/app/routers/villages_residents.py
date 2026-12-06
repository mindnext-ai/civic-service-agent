"""VillageInfo + ResidentInfo — JPA-style controllers (bare entity JSON,
Spring Page lists, bare-number counts, empty-body deletes), mirroring
SysDepartmentController/SysUserController conventions."""
from datetime import datetime

from fastapi import APIRouter, Body, Depends
from sqlalchemy import or_
from sqlalchemy.orm import Session

from ..crud import stamp_new, stamp_update
from ..db import get_db
from ..deps import get_current_user, require_roles
from ..envelope import json_response, spring_page
from ..generic import apply_body, generic_dict
from ..models_gen import ResidentInfo, VillageInfo

villages = APIRouter(prefix="/villages", tags=["villages"])
residents = APIRouter(prefix="/resident-info", tags=["resident-info"])
ADMIN = ("ADMIN", "SUPER_ADMIN")


def _page(model, db, page, size, filters=None):
    q = db.query(model).filter(model.is_deleted == False)  # noqa: E712
    for col, val in (filters or {}).items():
        if val is not None:
            q = q.filter(getattr(model, col) == val)
    total = q.count()
    rows = q.order_by(model.id).offset(page * size).limit(size).all()
    return json_response(spring_page(
        [generic_dict(r) for r in rows], total, page, size))


# ---------------- villages ----------------

@villages.post("")
def create_village(body: dict = Body(...), db: Session = Depends(get_db),
                   current=Depends(require_roles(*ADMIN))):
    v = VillageInfo()
    apply_body(v, body)
    stamp_new(v, current)
    db.add(v)
    db.commit()
    db.refresh(v)
    return json_response(generic_dict(v))


@villages.put("/{vid}")
def update_village(vid: int, body: dict = Body(...),
                   db: Session = Depends(get_db),
                   current=Depends(require_roles(*ADMIN))):
    v = db.query(VillageInfo).filter(VillageInfo.id == vid).first()
    if v is None:
        return json_response(None, status=404)
    apply_body(v, body)
    stamp_update(v, current)
    db.commit()
    db.refresh(v)
    return json_response(generic_dict(v))


@villages.delete("/batch")
def delete_villages(ids: list[int] = Body(...), db: Session = Depends(get_db),
                    _=Depends(require_roles(*ADMIN))):
    db.query(VillageInfo).filter(VillageInfo.id.in_(ids)).update(
        {VillageInfo.is_deleted: True}, synchronize_session=False)
    db.commit()
    return json_response(None)


@villages.get("")
def list_villages(page: int = 0, size: int = 10, db: Session = Depends(get_db),
                  _=Depends(get_current_user)):
    return _page(VillageInfo, db, page, size)


@villages.get("/all")
def all_villages(db: Session = Depends(get_db), _=Depends(get_current_user)):
    rows = db.query(VillageInfo).filter(
        VillageInfo.is_deleted == False).order_by(VillageInfo.id).all()  # noqa: E712
    return json_response([generic_dict(r) for r in rows])


@villages.get("/name/{name}")
def village_by_name(name: str, db: Session = Depends(get_db),
                    _=Depends(get_current_user)):
    v = db.query(VillageInfo).filter(VillageInfo.village_name == name).first()
    if v is None:
        return json_response(None, status=404)
    return json_response(generic_dict(v))


@villages.get("/code/{code}")
def village_by_code(code: str, db: Session = Depends(get_db),
                    _=Depends(get_current_user)):
    v = db.query(VillageInfo).filter(VillageInfo.village_code == code).first()
    if v is None:
        return json_response(None, status=404)
    return json_response(generic_dict(v))


@villages.get("/town/{town_id}")
def villages_by_town(town_id: int, db: Session = Depends(get_db),
                     _=Depends(get_current_user)):
    rows = db.query(VillageInfo).filter(
        VillageInfo.town_id == town_id,
        VillageInfo.is_deleted == False).all()  # noqa: E712
    return json_response([generic_dict(r) for r in rows])


@villages.get("/type/{vtype}")
def villages_by_type(vtype: str, db: Session = Depends(get_db),
                     _=Depends(get_current_user)):
    rows = db.query(VillageInfo).filter(
        VillageInfo.village_type == vtype,
        VillageInfo.is_deleted == False).all()  # noqa: E712
    return json_response([generic_dict(r) for r in rows])


@villages.get("/search")
def search_villages(keyword: str = "", db: Session = Depends(get_db),
                    _=Depends(get_current_user)):
    kw = f"%{keyword}%"
    rows = db.query(VillageInfo).filter(
        VillageInfo.is_deleted == False,  # noqa: E712
        or_(VillageInfo.village_name.like(kw),
            VillageInfo.village_code.like(kw))).all()
    return json_response([generic_dict(r) for r in rows])


@villages.get("/count")
def count_villages(db: Session = Depends(get_db), _=Depends(get_current_user)):
    return json_response(db.query(VillageInfo).filter(
        VillageInfo.is_deleted == False).count())  # noqa: E712


@villages.get("/count/town/{town_id}")
def count_by_town(town_id: int, db: Session = Depends(get_db),
                  _=Depends(get_current_user)):
    return json_response(db.query(VillageInfo).filter(
        VillageInfo.town_id == town_id,
        VillageInfo.is_deleted == False).count())  # noqa: E712


@villages.get("/count/type/{vtype}")
def count_by_type(vtype: str, db: Session = Depends(get_db),
                  _=Depends(get_current_user)):
    return json_response(db.query(VillageInfo).filter(
        VillageInfo.village_type == vtype,
        VillageInfo.is_deleted == False).count())  # noqa: E712


@villages.get("/{vid}")
def get_village(vid: int, db: Session = Depends(get_db),
                _=Depends(get_current_user)):
    v = db.query(VillageInfo).filter(VillageInfo.id == vid).first()
    if v is None:
        return json_response(None, status=404)
    return json_response(generic_dict(v))


@villages.delete("/{vid}")
def delete_village(vid: int, db: Session = Depends(get_db),
                   _=Depends(require_roles(*ADMIN))):
    v = db.query(VillageInfo).filter(VillageInfo.id == vid).first()
    if v is not None:
        v.is_deleted = True
        db.commit()
    return json_response(None)


# ---------------- resident info ----------------

@residents.post("")
def create_resident(body: dict = Body(...), db: Session = Depends(get_db),
                    current=Depends(get_current_user)):
    r = ResidentInfo()
    apply_body(r, body)
    stamp_new(r, current)
    db.add(r)
    db.commit()
    db.refresh(r)
    return json_response(generic_dict(r))


@residents.put("/{rid}")
def update_resident(rid: int, body: dict = Body(...),
                    db: Session = Depends(get_db),
                    current=Depends(get_current_user)):
    r = db.query(ResidentInfo).filter(ResidentInfo.id == rid).first()
    if r is None:
        return json_response(None, status=404)
    apply_body(r, body)
    stamp_update(r, current)
    db.commit()
    db.refresh(r)
    return json_response(generic_dict(r))


@residents.get("/id-card/{id_card}")
def resident_by_id_card(id_card: str, db: Session = Depends(get_db),
                        _=Depends(get_current_user)):
    r = db.query(ResidentInfo).filter(ResidentInfo.id_card == id_card).first()
    if r is None:
        return json_response(None, status=404)
    return json_response(generic_dict(r))


@residents.delete("/batch")
def delete_residents(ids: list[int] = Body(...), db: Session = Depends(get_db),
                     _=Depends(get_current_user)):
    db.query(ResidentInfo).filter(ResidentInfo.id.in_(ids)).update(
        {ResidentInfo.is_deleted: True}, synchronize_session=False)
    db.commit()
    return json_response(None)


@residents.get("")
def list_residents(page: int = 0, size: int = 10,
                   db: Session = Depends(get_db), _=Depends(get_current_user)):
    return _page(ResidentInfo, db, page, size)


@residents.get("/all")
def all_residents(db: Session = Depends(get_db), _=Depends(get_current_user)):
    rows = db.query(ResidentInfo).filter(
        ResidentInfo.is_deleted == False).order_by(ResidentInfo.id).all()  # noqa: E712
    return json_response([generic_dict(r) for r in rows])


def _by(col, val, db):
    rows = db.query(ResidentInfo).filter(
        getattr(ResidentInfo, col) == val,
        ResidentInfo.is_deleted == False).all()  # noqa: E712
    return json_response([generic_dict(r) for r in rows])


@residents.get("/village/{vid}")
def residents_by_village(vid: int, db: Session = Depends(get_db),
                         _=Depends(get_current_user)):
    return _by("village_id", vid, db)


@residents.get("/gender/{gender}")
def residents_by_gender(gender: str, db: Session = Depends(get_db),
                        _=Depends(get_current_user)):
    return _by("gender", gender, db)


@residents.get("/education/{edu}")
def residents_by_education(edu: str, db: Session = Depends(get_db),
                           _=Depends(get_current_user)):
    return _by("education", edu, db)


@residents.get("/marital-status/{status}")
def residents_by_marital(status: str, db: Session = Depends(get_db),
                         _=Depends(get_current_user)):
    return _by("marital_status", status, db)


@residents.get("/occupation/{occ}")
def residents_by_occupation(occ: str, db: Session = Depends(get_db),
                            _=Depends(get_current_user)):
    return _by("occupation", occ, db)


@residents.get("/search")
def search_residents(name: str = "", db: Session = Depends(get_db),
                     _=Depends(get_current_user)):
    rows = db.query(ResidentInfo).filter(
        ResidentInfo.is_deleted == False,  # noqa: E712
        ResidentInfo.name.like(f"%{name}%")).all()
    return json_response([generic_dict(r) for r in rows])


@residents.get("/search/phone")
def search_by_phone(phone: str = "", db: Session = Depends(get_db),
                    _=Depends(get_current_user)):
    rows = db.query(ResidentInfo).filter(
        ResidentInfo.is_deleted == False,  # noqa: E712
        ResidentInfo.phone.like(f"%{phone}%")).all()
    return json_response([generic_dict(r) for r in rows])


@residents.get("/search/address")
def search_by_address(address: str = "", db: Session = Depends(get_db),
                      _=Depends(get_current_user)):
    rows = db.query(ResidentInfo).filter(
        ResidentInfo.is_deleted == False,  # noqa: E712
        ResidentInfo.address.like(f"%{address}%")).all()
    return json_response([generic_dict(r) for r in rows])


@residents.get("/count")
def count_residents(db: Session = Depends(get_db), _=Depends(get_current_user)):
    return json_response(db.query(ResidentInfo).filter(
        ResidentInfo.is_deleted == False).count())  # noqa: E712


@residents.get("/count/village/{vid}")
def count_by_village(vid: int, db: Session = Depends(get_db),
                     _=Depends(get_current_user)):
    return json_response(db.query(ResidentInfo).filter(
        ResidentInfo.village_id == vid,
        ResidentInfo.is_deleted == False).count())  # noqa: E712


@residents.get("/count/gender/{gender}")
def count_by_gender(gender: str, db: Session = Depends(get_db),
                    _=Depends(get_current_user)):
    return json_response(db.query(ResidentInfo).filter(
        ResidentInfo.gender == gender,
        ResidentInfo.is_deleted == False).count())  # noqa: E712


@residents.get("/count/education/{edu}")
def count_by_education(edu: str, db: Session = Depends(get_db),
                       _=Depends(get_current_user)):
    return json_response(db.query(ResidentInfo).filter(
        ResidentInfo.education == edu,
        ResidentInfo.is_deleted == False).count())  # noqa: E712


@residents.get("/count/occupation/{occ}")
def count_by_occupation(occ: str, db: Session = Depends(get_db),
                        _=Depends(get_current_user)):
    return json_response(db.query(ResidentInfo).filter(
        ResidentInfo.occupation == occ,
        ResidentInfo.is_deleted == False).count())  # noqa: E712


@residents.get("/statistics/overview")
def resident_statistics(db: Session = Depends(get_db),
                        _=Depends(get_current_user)):
    q = db.query(ResidentInfo).filter(ResidentInfo.is_deleted == False)  # noqa: E712
    total = q.count()
    male = q.filter(ResidentInfo.gender == "MALE").count()
    female = q.filter(ResidentInfo.gender == "FEMALE").count()
    return json_response({
        "totalCount": total, "maleCount": male, "femaleCount": female,
        "unknownCount": total - male - female})


ROUTERS = [villages, residents]
@residents.get("/{rid}")
def get_resident(rid: int, db: Session = Depends(get_db),
                 _=Depends(get_current_user)):
    r = db.query(ResidentInfo).filter(ResidentInfo.id == rid).first()
    if r is None:
        return json_response(None, status=404)
    return json_response(generic_dict(r))


@residents.delete("/{rid}")
def delete_resident(rid: int, db: Session = Depends(get_db),
                    _=Depends(get_current_user)):
    r = db.query(ResidentInfo).filter(ResidentInfo.id == rid).first()
    if r is not None:
        r.is_deleted = True
        db.commit()
    return json_response(None)


