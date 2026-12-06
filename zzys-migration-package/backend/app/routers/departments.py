"""Departments — mirrors SysDepartmentController: bare entity JSON,
Spring Page JSON for the paged list, Void (empty 200) for deletes.
All /departments/** endpoints require ADMIN or SUPER_ADMIN (SecurityConfig)."""
from datetime import datetime

from fastapi import APIRouter, Body, Depends
from pydantic import BaseModel
from sqlalchemy import or_
from sqlalchemy.orm import Session

from ..db import get_db
from ..deps import require_roles
from ..envelope import json_response, spring_page
from ..models import Department, User
from ..serializers import department_dict

router = APIRouter(prefix="/departments", tags=["departments"])
ADMIN = Depends(require_roles("ADMIN", "SUPER_ADMIN"))
TYPES = ("ADMINISTRATIVE", "SERVICE", "SUPPORT")


class DepartmentIn(BaseModel):
    departmentName: str
    departmentCode: str | None = None
    departmentType: str | None = None
    parentId: int | None = None
    departmentLevel: int | None = None
    departmentLeader: str | None = None
    contactPhone: str | None = None
    address: str | None = None
    description: str | None = None
    status: str | None = None
    sortOrder: int | None = None


def _apply(dept: Department, req: DepartmentIn, partial: bool):
    data = req.model_dump(exclude_unset=partial)
    mapping = {
        "departmentName": "department_name", "departmentCode": "department_code",
        "departmentType": "department_type", "parentId": "parent_id",
        "departmentLevel": "department_level",
        "departmentLeader": "department_leader", "contactPhone": "contact_phone",
        "address": "address", "description": "description",
        "status": "status", "sortOrder": "sort_order",
    }
    for k, v in data.items():
        setattr(dept, mapping[k], v)


@router.post("")
def create_department(req: DepartmentIn, db: Session = Depends(get_db),
                      current: User = ADMIN):
    dept = Department(
        created_by=current.username, updated_by=current.username,
        created_time=datetime.now(), updated_time=datetime.now(),
        is_deleted=False, version=0, department_type="ADMINISTRATIVE",
        department_level=1, status="ACTIVE", sort_order=0)
    _apply(dept, req, partial=False)
    db.add(dept)
    db.commit()
    db.refresh(dept)
    return json_response(department_dict(dept))


@router.get("/name/{name}")
def get_by_name(name: str, db: Session = Depends(get_db), _: User = ADMIN):
    dept = db.query(Department).filter(Department.department_name == name).first()
    if dept is None:
        return json_response(None, status=404)
    return json_response(department_dict(dept))


@router.get("/code/{code}")
def get_by_code(code: str, db: Session = Depends(get_db), _: User = ADMIN):
    dept = db.query(Department).filter(Department.department_code == code).first()
    if dept is None:
        return json_response(None, status=404)
    return json_response(department_dict(dept))


@router.delete("/batch")
def delete_departments(ids: list[int] = Body(...),
                       db: Session = Depends(get_db), _: User = ADMIN):
    db.query(Department).filter(Department.id.in_(ids)).delete(
        synchronize_session=False)
    db.commit()
    return json_response(None)


@router.get("")
def list_departments(page: int = 0, size: int = 10,
                     db: Session = Depends(get_db), _: User = ADMIN):
    q = db.query(Department)
    total = q.count()
    rows = (q.order_by(Department.sort_order, Department.id)
            .offset(page * size).limit(size).all())
    return json_response(spring_page(
        [department_dict(d) for d in rows], total, page, size))


@router.get("/all")
def all_departments(db: Session = Depends(get_db), _: User = ADMIN):
    rows = (db.query(Department)
            .order_by(Department.sort_order, Department.id).all())
    return json_response([department_dict(d) for d in rows])


@router.get("/level/{level}")
def by_level(level: int, db: Session = Depends(get_db), _: User = ADMIN):
    rows = db.query(Department).filter(
        Department.department_level == level).all()
    return json_response([department_dict(d) for d in rows])


@router.get("/search")
def search(keyword: str = "", db: Session = Depends(get_db), _: User = ADMIN):
    kw = f"%{keyword}%"
    rows = db.query(Department).filter(or_(
        Department.department_name.like(kw),
        Department.department_code.like(kw))).all()
    return json_response([department_dict(d) for d in rows])


@router.get("/search/leader")
def search_leader(leader: str = "", db: Session = Depends(get_db),
                  _: User = ADMIN):
    rows = db.query(Department).filter(
        Department.department_leader.like(f"%{leader}%")).all()
    return json_response([department_dict(d) for d in rows])


@router.get("/tree")
def tree(db: Session = Depends(get_db), _: User = ADMIN):
    rows = (db.query(Department)
            .order_by(Department.sort_order, Department.id).all())
    nodes = {d.id: {**department_dict(d), "children": []} for d in rows}
    roots = []
    for d in rows:
        node = nodes[d.id]
        if d.parent_id and d.parent_id in nodes:
            nodes[d.parent_id]["children"].append(node)
        else:
            roots.append(node)
    return json_response(roots)


@router.get("/count")
def count(db: Session = Depends(get_db), _: User = ADMIN):
    return json_response(db.query(Department).count())


@router.get("/count/type/{dept_type}")
def count_type(dept_type: str, db: Session = Depends(get_db), _: User = ADMIN):
    return json_response(db.query(Department).filter(
        Department.department_type == dept_type).count())


@router.get("/count/level/{level}")
def count_level(level: int, db: Session = Depends(get_db), _: User = ADMIN):
    return json_response(db.query(Department).filter(
        Department.department_level == level).count())


@router.get("/statistics/overview")
def statistics(db: Session = Depends(get_db), _: User = ADMIN):
    total = db.query(Department).count()
    by_type = {t: db.query(Department).filter(
        Department.department_type == t).count() for t in TYPES}
    by_status = {s: db.query(Department).filter(
        Department.status == s).count()
        for s in ("ACTIVE", "INACTIVE", "DISABLED")}
    return json_response({
        "totalCount": total, "typeStatistics": by_type,
        "statusStatistics": by_status})
@router.put("/{dept_id}")
def update_department(dept_id: int, req: DepartmentIn,
                      db: Session = Depends(get_db), current: User = ADMIN):
    dept = db.query(Department).filter(Department.id == dept_id).first()
    if dept is None:
        return json_response(None, status=404)
    _apply(dept, req, partial=True)
    dept.updated_by = current.username
    dept.updated_time = datetime.now()
    dept.version = (dept.version or 0) + 1
    db.commit()
    db.refresh(dept)
    return json_response(department_dict(dept))


@router.get("/{dept_id}")
def get_department(dept_id: int, db: Session = Depends(get_db), _: User = ADMIN):
    dept = db.query(Department).filter(Department.id == dept_id).first()
    if dept is None:
        return json_response(None, status=404)
    return json_response(department_dict(dept))


@router.delete("/{dept_id}")
def delete_department(dept_id: int, db: Session = Depends(get_db),
                      _: User = ADMIN):
    dept = db.query(Department).filter(Department.id == dept_id).first()
    if dept is not None:
        db.delete(dept)
        db.commit()
    return json_response(None)


