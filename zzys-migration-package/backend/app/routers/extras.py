"""Bespoke per-module statistics matching the original services' key sets
(enterprise/family/disabled/field/house/vehicle/farm/farmer), generic
statistics for the remaining archive modules, distributions, farmer/field
extras, and Excel exports."""
import io
from datetime import date

from fastapi import APIRouter, Depends, Request
from fastapi.responses import StreamingResponse
from sqlalchemy import func
from sqlalchemy.orm import Session

from ..db import get_db
from ..deps import get_current_user
from ..envelope import ok
from ..generic import generic_dict
from ..models_gen import (DisabledPerson, Elderly, Enterprise, Family, Farm,
                          Farmer, Field, House, LeftBehindChild, Vehicle,
                          Veteran)

AUTH = Depends(get_current_user)


def _soft(model):
    return "is_deleted" if "is_deleted" in [c.key for c in model.__table__.columns] else "deleted"


def _q(db, model, village_id=None):
    col = _soft(model)
    q = db.query(model).filter(getattr(model, col) == False)  # noqa: E712
    if village_id is not None and hasattr(model, "village_id"):
        q = q.filter(getattr(model, "village_id") == village_id)
    return q


def _group(db, model, col, village_id=None):
    q = db.query(getattr(model, col), func.count(model.id)) \
        .filter(getattr(model, _soft(model)) == False)  # noqa: E712
    if village_id is not None and hasattr(model, "village_id"):
        q = q.filter(getattr(model, "village_id") == village_id)
    rows = q.group_by(getattr(model, col)).all()
    return [{"name": k, "value": v, "count": v} for k, v in rows]


def _group_map(db, model, col, village_id=None):
    q = db.query(getattr(model, col), func.count(model.id)) \
        .filter(getattr(model, _soft(model)) == False)  # noqa: E712
    if village_id is not None and hasattr(model, "village_id"):
        q = q.filter(getattr(model, "village_id") == village_id)
    rows = q.group_by(getattr(model, col)).all()
    return {str(k): v for k, v in rows if k is not None}


def _sum(db, model, col, village_id=None):
    return _q(db, model, village_id).with_entities(
        func.sum(getattr(model, col))).scalar()


# ---- stat data builders (shared by /statistics endpoints and dashboard) ----

def enterprise_stats_data(db, village_id=None):
    q = _q(db, Enterprise, village_id)
    return {
        "totalCount": q.count(),
        "totalEmployees": int(_sum(db, Enterprise, "employee_count", village_id) or 0),
        "totalRevenue": float(_sum(db, Enterprise, "annual_revenue", village_id) or 0),
        "highTechCount": q.filter(Enterprise.is_high_tech == True).count(),  # noqa: E712
        "industryCount": _group_map(db, Enterprise, "industry", village_id),
        "statusCount": _group_map(db, Enterprise, "status", village_id),
    }


def families_stats_data(db, village_id=None):
    return {
        "totalFamilies": _q(db, Family, village_id).count(),
        "totalPopulation": int(_sum(db, Family, "family_population", village_id) or 0),
        "totalLandArea": float(_sum(db, Family, "land_total_area", village_id) or 0),
        "totalFarmers": _q(db, Farmer, village_id).count(),
    }


def disabled_stats_data(db, village_id=None):
    q = _q(db, DisabledPerson, village_id)
    return {
        "totalCount": q.count(),
        "criticalCount": q.filter(DisabledPerson.attention_level.in_(
            ["CRITICAL", "HIGH", "高", "重点"])).count(),
        "employedCount": q.filter(DisabledPerson.employment_status.in_(
            ["EMPLOYED", "在业", "就业", "已就业"])).count(),
        "subsidyCount": q.filter(
            DisabledPerson.disability_card_number.isnot(None)).count(),
    }


def fields_stats_data(db, village_id=None):
    q = _q(db, Field, village_id)
    total_area = float(_sum(db, Field, "field_area", village_id) or 0)
    n = q.count()
    return {
        "totalFields": n,
        "totalArea": total_area,
        "averageArea": round(total_area / n, 2) if n else 0.0,
        "subsidyCount": q.filter(
            Field.subsidy_status.isnot(None),
            Field.subsidy_status.notin_(["", "未申请", "无"])).count(),
    }


def house_stats_data(db, village_id=None):
    q = _q(db, House, village_id)
    n = q.count()
    return {
        "totalCount": n,
        "totalValue": float(_sum(db, House, "value", village_id)) if n else None,
        "dangerousCount": q.filter(House.is_dangerous == True).count() if n else None,  # noqa: E712
        "structureCount": _group_map(db, House, "structure", village_id),
        "typeCount": _group_map(db, House, "type", village_id),
        "averageArea": float(q.with_entities(func.avg(House.area)).scalar() or 0),
    }


def vehicle_stats_data(db, village_id=None):
    q = _q(db, Vehicle, village_id)
    n = q.count()
    total_value = _sum(db, Vehicle, "value", village_id)
    return {
        "totalCount": n,
        "totalValue": float(total_value) if n else None,
        "averageValue": round(float(total_value) / n, 2) if n else 0.0,
        "agriculturalCount": q.filter(
            Vehicle.type.like("%农%")).count() if n else None,
    }


def farm_stats_data(db, village_id=None):
    q = _q(db, Farm, village_id)
    n = q.count()
    return {
        "totalCount": n,
        "totalValue": float(_sum(db, Farm, "annual_output", village_id) or 0),
        "standardFarms": q.filter(Farm.is_standard == True).count() if n else None,  # noqa: E712
        "statusCount": _group_map(db, Farm, "status", village_id),
        "totalAnimals": int(_sum(db, Farm, "animal_count", village_id) or 0),
        "typeCount": _group_map(db, Farm, "type", village_id),
    }


def farmer_stats_data(db, village_id=None):
    q = _q(db, Farmer, village_id)
    n = q.count()
    ages = []
    for f in q.all():
        if f.birth_date:
            ages.append(date.today().year - f.birth_date.year)
    edu = [f.education for f in q.all()]

    def edu_count(*keys):
        return sum(1 for e in edu if e and any(k in e for k in keys))

    health = [f.health_status for f in q.all()]

    def health_count(*keys):
        return sum(1 for h in health if h and any(k in h for k in keys))

    return {
        "totalCount": n,
        "maleCount": q.filter(Farmer.gender.in_(["MALE", "男"])).count(),
        "femaleCount": q.filter(Farmer.gender.in_(["FEMALE", "女"])).count(),
        "activeCount": q.filter(Farmer.status == 1).count(),
        "inactiveCount": q.filter(Farmer.status == 0).count(),
        "unknownStatusCount": n - q.filter(Farmer.status.in_(
            [0, 1])).count(),
        "primaryCount": edu_count("小学"),
        "middleCount": edu_count("初中", "中专"),
        "highCount": edu_count("高中"),
        "collegeCount": edu_count("大专", "本科", "大学", "硕士", "博士"),
        "illiterateCount": edu_count("文盲"),
        "unknownEducationCount": n - edu_count(
            "小学", "初中", "中专", "高中", "大专", "本科", "大学", "硕士",
            "博士", "文盲"),
        "healthyCount": health_count("健康"),
        "chronicCount": health_count("慢性"),
        "healthDisabledCount": health_count("残疾"),
        "statusDisabledCount": 0,
        "withTitleCount": q.filter(
            Farmer.professional_title.isnot(None)).count(),
        "totalShares": float(_sum(db, Farmer, "share_amount", village_id) or 0),
        "averageAge": round(sum(ages) / len(ages), 1) if ages else None,
        "jobRoleCount": _group_map(db, Farmer, "job_role", village_id),
    }


def _stats_endpoint(path, builder, message):
    r = APIRouter(prefix=path, tags=[path.strip("/")])

    @r.get("/statistics")
    def statistics(db: Session = Depends(get_db), _=AUTH):
        return ok(builder(db), message)
    return r


def stats_router(model, path, group_cols):
    r = APIRouter(prefix=path, tags=[path.strip("/")])

    @r.get("/statistics")
    def statistics(request: Request, db: Session = Depends(get_db), _=AUTH):
        data = {"total": _q(db, model).count()}
        for gc in group_cols:
            if hasattr(model, gc):
                data[gc + "Distribution"] = _group(db, model, gc)
        return ok(data, "统计成功")
    return r


def distribution_router(model, path, col, route):
    r = APIRouter(prefix=path, tags=[path.strip("/")])

    @r.get(route)
    def dist(db: Session = Depends(get_db), _=AUTH):
        return ok(_group(db, model, col))
    return r


ROUTERS = [
    _stats_endpoint("/enterprises", enterprise_stats_data, "统计成功"),
    _stats_endpoint("/families", families_stats_data, "查询成功"),
    _stats_endpoint("/disabled-person", disabled_stats_data, "操作成功"),
    _stats_endpoint("/fields", fields_stats_data, "查询成功"),
    _stats_endpoint("/houses", house_stats_data, "统计成功"),
    _stats_endpoint("/vehicles", vehicle_stats_data, "统计成功"),
    _stats_endpoint("/farms", farm_stats_data, "统计成功"),
    _stats_endpoint("/farmers", farmer_stats_data, "统计成功"),
    distribution_router(DisabledPerson, "/disabled-person",
                        "disability_type", "/disability-type-distribution"),
    distribution_router(DisabledPerson, "/disabled-person",
                        "disability_level", "/disability-level-distribution"),
    stats_router(Elderly, "/elderly", ["self_care", "attention_level"]),
    stats_router(LeftBehindChild, "/left-behind-child",
                 ["grade", "attention_level"]),
    stats_router(Veteran, "/village/veterans", ["service_type", "status"]),
]

# ---------------- exports ----------------

def _xlsx_response(rows, cols, filename):
    from openpyxl import Workbook
    wb = Workbook()
    ws = wb.active
    ws.append(cols)
    for r in rows:
        ws.append([r.get(c) for c in cols])
    buf = io.BytesIO()
    wb.save(buf)
    buf.seek(0)
    return StreamingResponse(
        buf, media_type="application/vnd.openxmlformats-officedocument."
        "spreadsheetml.sheet",
        headers={"Content-Disposition": f"attachment; filename={filename}"})


exports = APIRouter(tags=["exports"])


@exports.get("/families/export")
def export_families(db: Session = Depends(get_db), _=AUTH):
    rows = [generic_dict(f) for f in _q(db, Family).all()]
    cols = ["id", "familyName", "householderIdCard", "familyPopulation",
            "povertyStatus", "annualIncome", "villageId"]
    return _xlsx_response(rows, cols, "families.xlsx")


@exports.get("/families/export-poverty")
def export_poverty(db: Session = Depends(get_db), _=AUTH):
    rows = [generic_dict(f) for f in _q(db, Family).filter(
        Family.poverty_status != "非贫困").all()]
    cols = ["id", "familyName", "householderIdCard", "familyPopulation",
            "povertyStatus", "annualIncome", "villageId"]
    return _xlsx_response(rows, cols, "poverty-families.xlsx")


@exports.get("/farmers/export")
def export_farmers(db: Session = Depends(get_db), _=AUTH):
    rows = [generic_dict(f) for f in _q(db, Farmer).all()]
    cols = ["id", "farmerName", "idCard", "phone", "status", "villageId"]
    return _xlsx_response(rows, cols, "farmers.xlsx")


@exports.get("/fields/export")
def export_fields(db: Session = Depends(get_db), _=AUTH):
    rows = [generic_dict(f) for f in _q(db, Field).all()]
    from ..generic import camel
    cols = [camel(c.key) for c in Field.__table__.columns]
    return _xlsx_response(rows, cols, "fields.xlsx")


@exports.get("/fields/export-subsidy")
def export_subsidy(db: Session = Depends(get_db), _=AUTH):
    q = _q(db, Field).filter(Field.subsidy_status.isnot(None))
    rows = [generic_dict(f) for f in q.all()]
    from ..generic import camel
    cols = [camel(c.key) for c in Field.__table__.columns]
    return _xlsx_response(rows, cols, "fields-subsidy.xlsx")


ROUTERS.append(exports)

# ---------------- farmer / field extras ----------------

farmer_extra = APIRouter(prefix="/farmers", tags=["farmers-extra"])
field_extra = APIRouter(prefix="/fields", tags=["fields-extra"])


@farmer_extra.get("/{fid}/family")
def farmer_family(fid: int, db: Session = Depends(get_db), _=AUTH):
    f = db.query(Farmer).filter(Farmer.id == fid).first()
    fam = None
    if f is not None and getattr(f, "family_id", None):
        fam = db.query(Family).filter(Family.id == f.family_id).first()
    return ok(generic_dict(fam) if fam else None, "家庭信息获取成功")


@farmer_extra.get("/{fid}/fields")
def farmer_fields(fid: int, db: Session = Depends(get_db), _=AUTH):
    rows = _q(db, Field).filter(Field.farmer_id == fid).all()
    return ok([generic_dict(r) for r in rows], "农田信息获取成功")


@field_extra.get("/search")
def field_search(keyword: str = "", db: Session = Depends(get_db), _=AUTH):
    q = _q(db, Field)
    if keyword:
        q = q.filter(Field.field_name.like(f"%{keyword}%"))
    return ok([generic_dict(r) for r in q.all()], "搜索成功")


@field_extra.get("/farmer/{farmer_id}")
def fields_by_farmer(farmer_id: int, db: Session = Depends(get_db), _=AUTH):
    rows = _q(db, Field).filter(Field.farmer_id == farmer_id).all()
    return ok([generic_dict(r) for r in rows])


@field_extra.get("/village/{village_id}")
def fields_by_village(village_id: int, db: Session = Depends(get_db),
                      _=AUTH):
    rows = _q(db, Field).filter(Field.village_id == village_id).all()
    return ok([generic_dict(r) for r in rows])


@field_extra.get("/location/{code}")
def field_by_location(code: str, db: Session = Depends(get_db), _=AUTH):
    f = _q(db, Field).filter(Field.location_code == code).first()
    return ok(generic_dict(f) if f else None)


@field_extra.get("/crop/{crop}")
def fields_by_crop(crop: str, db: Session = Depends(get_db), _=AUTH):
    rows = _q(db, Field).filter(Field.main_crop == crop).all()
    return ok([generic_dict(r) for r in rows])


@field_extra.get("/overview")
def field_overview(db: Session = Depends(get_db), _=AUTH):
    data = fields_stats_data(db)
    return ok(data)


@field_extra.get("/land-type-statistics")
def land_type_stats(db: Session = Depends(get_db), _=AUTH):
    return ok({"distribution": _group(db, Field, "land_type")})


@field_extra.get("/crop-statistics")
def crop_stats(db: Session = Depends(get_db), _=AUTH):
    return ok({"distribution": _group(db, Field, "main_crop")})


@field_extra.get("/subsidy-statistics")
def subsidy_stats(db: Session = Depends(get_db), _=AUTH):
    return ok({"distribution": _group(db, Field, "subsidy_status")})


@field_extra.get("/village-distribution")
def village_distribution(db: Session = Depends(get_db), _=AUTH):
    return ok(_group(db, Field, "village_id"))


@field_extra.get("/area-statistics")
def area_stats(db: Session = Depends(get_db), _=AUTH):
    data = fields_stats_data(db)
    return ok({"count": data["totalFields"], "totalArea": data["totalArea"],
               "avgArea": data["averageArea"]})


def _field_or_none(db, fid):
    return db.query(Field).filter(Field.id == fid).first()


@field_extra.get("/{fid}/farmer")
def field_farmer(fid: int, db: Session = Depends(get_db), _=AUTH):
    f = _field_or_none(db, fid)
    farmer = None
    if f is not None and getattr(f, "farmer_id", None):
        farmer = db.query(Farmer).filter(Farmer.id == f.farmer_id).first()
    return ok(generic_dict(farmer) if farmer else None)


@field_extra.get("/{fid}/village")
def field_village(fid: int, db: Session = Depends(get_db), _=AUTH):
    from ..models_gen import VillageInfo
    f = _field_or_none(db, fid)
    v = None
    if f is not None and getattr(f, "village_id", None):
        v = db.query(VillageInfo).filter(VillageInfo.id == f.village_id).first()
    return ok(generic_dict(v) if v else None)


@field_extra.get("/{fid}/planting-suggestions")
def planting_suggestions(fid: int, db: Session = Depends(get_db), _=AUTH):
    f = _field_or_none(db, fid)
    if f is None:
        return ok([])
    crop = getattr(f, "main_crop", None) or "玉米"
    return ok([{"fieldId": fid,
                "suggestion": f"当前作物为{crop}，建议按季节计划轮作与施肥",
                "type": "PLANTING"}])


@field_extra.get("/{fid}/irrigation-suggestions")
def irrigation_suggestions(fid: int, db: Session = Depends(get_db), _=AUTH):
    if _field_or_none(db, fid) is None:
        return ok([])
    return ok([{"fieldId": fid, "suggestion": "根据土壤墒情适时灌溉",
                "type": "IRRIGATION"}])


@field_extra.get("/{fid}/fertilizer-suggestions")
def fertilizer_suggestions(fid: int, db: Session = Depends(get_db), _=AUTH):
    if _field_or_none(db, fid) is None:
        return ok([])
    return ok([{"fieldId": fid, "suggestion": "建议测土配方施肥，控制氮肥用量",
                "type": "FERTILIZER"}])


@field_extra.get("/{fid}/pest-warning")
def pest_warning(fid: int, db: Session = Depends(get_db), _=AUTH):
    return ok({"fieldId": fid, "warningLevel": "LOW",
               "message": "暂无重大病虫害预警"})


@field_extra.get("/{fid}/environmental-data")
def environmental_data(fid: int, db: Session = Depends(get_db), _=AUTH):
    f = _field_or_none(db, fid)
    data = {"fieldId": fid}
    if f is not None:
        for col in ("soil_moisture", "soil_type", "irrigation_type"):
            data[col] = getattr(f, col)
    return ok(data)


ROUTERS += [farmer_extra, field_extra]
