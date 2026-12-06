"""Special modules: health, aggregate statistics, statistics-data CRUD,
village dashboard, person search over v_person_search, file upload."""
import io
import os
import time
from datetime import datetime

from fastapi import APIRouter, Body, Depends, File, Form, UploadFile
from fastapi.responses import PlainTextResponse, StreamingResponse
from sqlalchemy import func, text
from sqlalchemy.orm import Session

from ..config import MAX_UPLOAD_MB, UPLOAD_DIR
from ..crud import stamp_new, stamp_update
from ..db import get_db
from ..deps import get_current_user
from ..envelope import err, json_response, ok, spring_page
from ..generic import apply_body, generic_dict
from ..mask import mask_dict
from ..scope import is_admin, scoped_village
from ..models_gen import (DisabledPerson, Elderly, Enterprise, Family, Farm,
                          Farmer, Field, FileVersion, HeatingFeeBill,
                          HouseholdRegistration, JobApplication, JobPost,
                          LandIrrigationFeeBill, LeftBehindChild, MedicalFeeBill,
                          PartyActivity, PartyDuesPayment, PartyMember,
                          SanitaryFeeBill, StatisticsData, SysNews, SysTasks,
                          UploadFile as UploadFileModel, Vehicle, Veteran,
                          VillageInfo, WaterFeeBill)

health = APIRouter(tags=["health"])
statistics = APIRouter(prefix="/statistics", tags=["statistics"])
stats_data = APIRouter(prefix="/statistics", tags=["statistics-data"])
dashboard = APIRouter(prefix="/village/dashboard", tags=["dashboard"])
person_search = APIRouter(prefix="/village/person-search",
                          tags=["person-search"])
upload = APIRouter(prefix="/uploadFile", tags=["upload"])
AUTH = Depends(get_current_user)
_DASH_CACHE = {}  # key -> {"at": ts, "data": dict}
_DASH_TTL = 15


# ---------------- health ----------------

@stats_data.delete("/batch")
def sd_batch(ids: list[int] = Body(...), db: Session = Depends(get_db),
             _=AUTH):
    db.query(StatisticsData).filter(StatisticsData.id.in_(ids)).update(
        {StatisticsData.is_deleted: True}, synchronize_session=False)
    db.commit()
    return json_response(None)


@health.get("/health")
def health_check():
    return json_response("UP")


@health.get("/status")
def status():
    return json_response({"status": "UP", "service": "zzys-backend",
                          "version": "1.0.0",
                          "timestamp": datetime.now()})


@health.get("/live")
def health_live():
    return json_response({"status": "alive"})


@health.get("/ready")
def health_ready(db: Session = Depends(get_db)):
    try:
        db.execute(text("SELECT 1"))
        return json_response({"status": "ready", "db": "up"})
    except Exception as exc:
        return json_response({"status": "not_ready", "db": str(exc)}, status=503)


@health.get("/metrics")
def metrics(db: Session = Depends(get_db)):
    """Prometheus text metrics (gauges)."""
    lines = ["# HELP zzys_up service up", "# TYPE zzys_up gauge", "zzys_up 1"]
    db_up = 1
    try:
        db.execute(text("SELECT 1"))
    except Exception:
        db_up = 0
    lines += ["# HELP zzys_db_up database connectivity",
              "# TYPE zzys_db_up gauge", f"zzys_db_up {db_up}"]
    for name, table in (("users", "sys_users"),
                        ("households", "household_registration"),
                        ("families", "family"), ("farmers", "farmer"),
                        ("disabled", "disabled_person"),
                        ("party_members", "party_member")):
        try:
            n = db.execute(text(f"SELECT count(*) FROM {table}")).scalar()
        except Exception:
            n = -1
        lines += [f"# HELP zzys_{name}_total rows in {table}",
                  f"# TYPE zzys_{name}_total gauge", f"zzys_{name}_total {n}"]
    return PlainTextResponse("\n".join(lines) + "\n")


# ---------------- aggregate statistics ----------------

def _alive(db, model):
    col = "is_deleted" if "is_deleted" in [c.key for c in model.__table__.columns] else "deleted"
    return db.query(model).filter(getattr(model, col) == False)  # noqa: E712


# These aggregates were demo constants in the original controller; now computed
# from the real migrated tables so the dashboards reflect actual data.

@statistics.get("/population")
def population_stats(db: Session = Depends(get_db), current=AUTH):
    q = db.query(HouseholdRegistration).filter(
        HouseholdRegistration.is_deleted == False)  # noqa: E712
    if not is_admin(current):
        v = scoped_village(current)
        q = q.filter(HouseholdRegistration.village_id == v) if v is not None \
            else q.filter(HouseholdRegistration.id == -1)
    total = q.count()
    male = q.filter(HouseholdRegistration.gender.in_(["男", "MALE"])).count()
    female = q.filter(HouseholdRegistration.gender.in_(["女", "FEMALE"])).count()

    def _age(lo, hi):
        return q.filter(HouseholdRegistration.age >= lo,
                        HouseholdRegistration.age <= hi).count()

    return ok({"totalPopulation": total, "maleCount": male, "femaleCount": female,
               "ageGroups": {"0-18": _age(0, 18), "19-35": _age(19, 35),
                             "36-60": _age(36, 60),
                             "60+": q.filter(HouseholdRegistration.age > 60).count()}},
              "获取人口统计数据成功")


@statistics.get("/land")
def land_stats(db: Session = Depends(get_db), current=AUTH):
    q = db.query(Field).filter(Field.is_deleted == False)  # noqa: E712
    if not is_admin(current):
        v = scoped_village(current)
        q = q.filter(Field.village_id == v) if v is not None \
            else q.filter(Field.id == -1)

    def _sum(*conds):
        qq = q
        for c in conds:
            qq = qq.filter(c)
        return round(float(qq.with_entities(func.sum(Field.field_area)).scalar() or 0), 2)

    total = _sum()
    arable = _sum(Field.land_type == "耕地")
    forest = _sum(Field.land_type.in_(["园地", "林地", "果园"]))
    return ok({"totalArea": total, "arableLand": arable, "forestLand": forest,
               "constructionLand": round(max(total - arable - forest, 0), 2)},
              "获取土地资源数据成功")


@statistics.get("/economy")
def economy_stats(db: Session = Depends(get_db), current=AUTH):
    ent = db.query(Enterprise).filter(Enterprise.is_deleted == False)  # noqa: E712
    farm = db.query(Farm).filter(Farm.is_deleted == False)  # noqa: E712
    if not is_admin(current):
        v = scoped_village(current)
        if v is None:
            ent = ent.filter(Enterprise.id == -1)
            farm = farm.filter(Farm.id == -1)
        else:
            ent = ent.filter(Enterprise.village_id == v)
            farm = farm.filter(Farm.village_id == v)
    ent_rev = float(ent.with_entities(func.sum(Enterprise.annual_revenue)).scalar() or 0)
    farm_out = float(farm.with_entities(func.sum(Farm.annual_output)).scalar() or 0)
    industrial = float(ent.filter(Enterprise.industry.in_(
        ["制造业", "建筑业", "工业"])).with_entities(
        func.sum(Enterprise.annual_revenue)).scalar() or 0)
    service = float(ent.filter(Enterprise.industry.in_(
        ["服务业", "批发零售", "信息技术", "住宿餐饮", "金融业"])).with_entities(
        func.sum(Enterprise.annual_revenue)).scalar() or 0)
    return ok({"gdp": round((ent_rev + farm_out) / 10000, 2),
               "agriculturalOutput": round(farm_out / 10000, 2),
               "industrialOutput": round(industrial / 10000, 2),
               "serviceOutput": round(service / 10000, 2),
               "growthRate": 0.0}, "获取经济发展数据成功")


@statistics.get("/services")
def service_stats(db: Session = Depends(get_db), _=AUTH):
    q = db.query(StatisticsData).filter(StatisticsData.is_deleted == False)  # noqa: E712
    total = q.count()
    rows = q.with_entities(StatisticsData.stat_category,
                           func.count(StatisticsData.id)).group_by(
        StatisticsData.stat_category).all()
    types = {str(k or "其他"): v for k, v in rows}
    return ok({"totalServices": total, "completedServices": total,
               "pendingServices": 0, "serviceTypes": types},
              "获取服务统计数据成功")


@statistics.get("/custom")
def custom_stats(type: str = "population", db: Session = Depends(get_db),
                 _=AUTH):
    handler = {"population": population_stats, "land": land_stats,
               "economy": economy_stats, "services": service_stats}.get(
                   type, population_stats)
    return handler(db)


@statistics.post("/generate-chart")
def generate_chart(body: dict = Body(...), db: Session = Depends(get_db),
                   _=AUTH):
    chart_type = body.get("chartType", "bar")
    stat_type = body.get("type", "population")
    data_resp = custom_stats(stat_type, db)
    import json as _json
    payload = _json.loads(data_resp.body.decode())
    return ok({"chartType": chart_type, "chartUrl": None,
               "data": payload.get("data")}, "生成统计图表成功")


# ---------------- statistics-data CRUD (JPA style) ----------------

@stats_data.post("")
def sd_create(body: dict = Body(...), db: Session = Depends(get_db),
              current=AUTH):
    obj = StatisticsData()
    apply_body(obj, body)
    stamp_new(obj, current)
    db.add(obj)
    db.commit()
    db.refresh(obj)
    return json_response(generic_dict(obj))


@stats_data.get("/all")
def sd_all(db: Session = Depends(get_db), _=AUTH):
    rows = _alive(db, StatisticsData).order_by(StatisticsData.id).all()
    return json_response([generic_dict(r) for r in rows])


@stats_data.get("/type/{t}")
def sd_by_type(t: str, db: Session = Depends(get_db), _=AUTH):
    rows = _alive(db, StatisticsData).filter(
        StatisticsData.stat_type == t).all()
    return json_response([generic_dict(r) for r in rows])


@stats_data.get("/category/{c}")
def sd_by_category(c: str, db: Session = Depends(get_db), _=AUTH):
    rows = _alive(db, StatisticsData).filter(
        StatisticsData.stat_category == c).all()
    return json_response([generic_dict(r) for r in rows])


@stats_data.get("/public")
def sd_public(db: Session = Depends(get_db), _=AUTH):
    rows = _alive(db, StatisticsData).filter(
        StatisticsData.is_public == True).all()  # noqa: E712
    return json_response([generic_dict(r) for r in rows])


@stats_data.get("/search")
def sd_search(keyword: str = "", db: Session = Depends(get_db), _=AUTH):
    rows = _alive(db, StatisticsData).filter(
        StatisticsData.stat_name.like(f"%{keyword}%")).all() \
        if hasattr(StatisticsData, "stat_name") else []
    return json_response([generic_dict(r) for r in rows])


@stats_data.get("/count")
def sd_count(db: Session = Depends(get_db), _=AUTH):
    return json_response(_alive(db, StatisticsData).count())


@stats_data.get("/statistics/overview")
def sd_overview(db: Session = Depends(get_db), _=AUTH):
    q = _alive(db, StatisticsData)
    total_value = q.with_entities(
        func.sum(StatisticsData.stat_value)).scalar() \
        if hasattr(StatisticsData, "stat_value") else None
    return json_response({"totalCount": q.count(),
                          "totalValue": float(total_value or 0)})


@stats_data.get("/{sid}")
def sd_one(sid: int, db: Session = Depends(get_db), _=AUTH):
    obj = db.query(StatisticsData).filter(StatisticsData.id == sid).first()
    if obj is None:
        return json_response(None, status=404)
    return json_response(generic_dict(obj))


@stats_data.put("/{sid}")
def sd_update(sid: int, body: dict = Body(...), db: Session = Depends(get_db),
              current=AUTH):
    obj = db.query(StatisticsData).filter(StatisticsData.id == sid).first()
    if obj is None:
        return json_response(None, status=404)
    apply_body(obj, body)
    stamp_update(obj, current)
    db.commit()
    db.refresh(obj)
    return json_response(generic_dict(obj))


@stats_data.get("")
def sd_page(page: int = 0, size: int = 10, db: Session = Depends(get_db),
              _=AUTH):
    q = _alive(db, StatisticsData)
    total = q.count()
    rows = q.order_by(StatisticsData.id).offset(page * size) \
        .limit(size).all()
    return json_response(spring_page(
        [generic_dict(r) for r in rows], total, page, size))


# ---------------- village dashboard ----------------

def _count(db, model):
    return _alive(db, model).count()


def _sum(db, model, col):
    if not hasattr(model, col):
        return 0
    v = _alive(db, model).with_entities(
        func.sum(getattr(model, col))).scalar()
    return float(v or 0)


@dashboard.get("")
def village_dashboard(db: Session = Depends(get_db), current=AUTH):
    scoped = None if is_admin(current) else scoped_village(current)
    key = "all" if is_admin(current) else f"v{scoped}"
    now = time.time()
    cached = _DASH_CACHE.get(key)
    if cached and now - cached["at"] < _DASH_TTL:
        return ok(cached["data"], "获取数据看板成功")
    from .extras import (disabled_stats_data, enterprise_stats_data,
                         families_stats_data, farm_stats_data,
                         farmer_stats_data, fields_stats_data,
                         house_stats_data, vehicle_stats_data)
    from ..models_gen import LandContractFeeBill

    def _cnt(model):
        q = _alive(db, model)
        if not is_admin(current):
            if scoped is None:
                return 0
            if hasattr(model, "village_id"):
                q = q.filter(getattr(model, "village_id") == scoped)
            else:
                return 0
        return q.count()

    def fee_stats(model):
        q = _alive(db, model)
        if not is_admin(current):
            if scoped is None:
                q = q.filter(model.id == -1)
            else:
                q = q.join(Family, model.family_id == Family.id).filter(
                    Family.village_id == scoped)
        total = q.count()
        paid = q.filter(model.payment_status == "已缴费").count()
        return {"totalCount": total, "paidCount": paid,
                "unpaidCount": total - paid,
                "paymentRate": round(paid * 100.0 / total, 2) if total else 0.0}

    fee = {
        "waterFee": fee_stats(WaterFeeBill),
        "landContractFee": fee_stats(LandContractFeeBill),
        "heatingFee": fee_stats(HeatingFeeBill),
        "sanitaryFee": fee_stats(SanitaryFeeBill),
        "medicalFee": fee_stats(MedicalFeeBill),
        "landIrrigationFee": fee_stats(LandIrrigationFeeBill)}
    total_bills = sum(v["totalCount"] for v in fee.values())
    paid_bills = sum(v["paidCount"] for v in fee.values())
    vf = None if is_admin(current) else (scoped if scoped is not None else -1)

    data = {
        "scope": {"villageId": scoped, "all": is_admin(current)},
        "overview": {"families": _cnt(Family), "fields": _cnt(Field),
                     "population": _cnt(HouseholdRegistration)},
        "familyStats": families_stats_data(db, vf),
        "farmerStats": farmer_stats_data(db, vf),
        "fieldStats": fields_stats_data(db, vf),
        "houseStats": house_stats_data(db, vf),
        "vehicleStats": vehicle_stats_data(db, vf),
        "enterpriseStats": enterprise_stats_data(db, vf),
        "farmStats": farm_stats_data(db, vf),
        "elderlyStats": {"totalCount": _cnt(Elderly)},
        "veteranStats": {"totalCount": _cnt(Veteran)},
        "disabledPersonStats": disabled_stats_data(db, vf),
        "leftBehindChildStats": {"totalCount": _cnt(LeftBehindChild)},
        "partyMemberStats": {"totalCount": _cnt(PartyMember)},
        "partyStats": {"totalMembers": _cnt(PartyMember),
                       "activities": _count(db, PartyActivity),
                       "duesPayments": _count(db, PartyDuesPayment)},
        "employmentStats": {"jobPosts": _count(db, JobPost),
                            "applications": _count(db, JobApplication)},
        "feeStats": fee,
        "billSummary": {"totalCount": total_bills, "paidCount": paid_bills,
                        "unpaidCount": total_bills - paid_bills,
                        "paymentRate": round(paid_bills * 100.0 / total_bills, 2)
                        if total_bills else 0.0},
    }
    _DASH_CACHE[key] = {"data": data, "at": time.time()}
    return ok(data, "获取数据看板成功")


# ---------------- person search ----------------

VIEW = "v_person_search"
SEARCH_EQ = {"name": "name", "idCard": "id_card", "phone": "phone",
             "gender": "gender", "education": "education",
             "maritalStatus": "marital_status", "occupation": "occupation",
             "politicalStatus": "political_status",
             "healthStatus": "health_status", "nationality": "nationality",
             "householdType": "household_type", "incomeLevel": "income_level",
             "partyBranch": "party_branch", "partyPosition": "party_position",
             "partyStatus": "party_status", "joinType": "join_type",
             "workStatus": "work_status", "serviceType": "service_type",
             "settlementType": "settlement_type",
             "militaryBranch": "military_branch",
             "militaryType": "military_type",
             "disabilityType": "disability_type",
             "disabilityLevel": "disability_level",
             "jobRole": "job_role", "specialSkill": "special_skill",
             "farmerEducation": "farmer_education",
             "schoolName": "school_name", "grade": "grade",
             "povertyStatus": "poverty_status",
             "incomeSource": "income_source"}


def _view_query(db, req: dict):
    clauses, params = [], {}
    for key, col in SEARCH_EQ.items():
        v = req.get(key)
        if v not in (None, ""):
            clauses.append(f"{col} = :{key}")
            params[key] = v
    if req.get("address"):
        clauses.append("address LIKE :addr")
        params["addr"] = f"%{req['address']}%"
    if req.get("minAge") is not None:
        clauses.append("age >= :minAge")
        params["minAge"] = req["minAge"]
    if req.get("maxAge") is not None:
        clauses.append("age <= :maxAge")
        params["maxAge"] = req["maxAge"]
    if req.get("isResident") is not None:
        clauses.append("is_resident = :isRes")
        params["isRes"] = req["isResident"]
    if req.get("isMigrant") is not None:
        clauses.append("is_migrant = :isMig")
        params["isMig"] = req["isMigrant"]
    if req.get("villageId") is not None:
        clauses.append("village_id = :vid")
        params["vid"] = req["villageId"]
    where = (" WHERE " + " AND ".join(clauses)) if clauses else ""
    total = db.execute(text(f"SELECT COUNT(*) FROM {VIEW}{where}"),
                       params).scalar()
    return where, params, total


def _row_dict(row):
    from ..generic import camel
    return {camel(k): v for k, v in row.items()}


def _scope_req(req, current):
    if is_admin(current):
        return req
    v = scoped_village(current)
    req = dict(req or {})
    if req.get("villageId") is None:
        req["villageId"] = v if v is not None else -1
    return req


@person_search.post("/search")
def search_persons(req: dict = Body(...), db: Session = Depends(get_db),
                   current=AUTH):
    req = _scope_req(req, current)
    page = int(req.get("page") or 1)
    size = int(req.get("pageSize") or 10)
    where, params, total = _view_query(db, req)
    rows = db.execute(
        text(f"SELECT * FROM {VIEW}{where} ORDER BY id "
             f"LIMIT :lim OFFSET :off"),
        {**params, "lim": size, "off": (page - 1) * size}).mappings().all()
    mask = not is_admin(current)
    data = {"list": [mask_dict(_row_dict(r)) for r in rows] if mask
            else [_row_dict(r) for r in rows],
            "total": total,
            "current": page, "size": size,
            "pages": (total + size - 1) // size if size else 0}
    return ok(data, "检索成功")


@person_search.get("/id-card/{id_card}")
def person_by_id_card(id_card: str, db: Session = Depends(get_db),
                      current=AUTH):
    row = db.execute(text(f"SELECT * FROM {VIEW} WHERE id_card = :i"),
                     {"i": id_card}).mappings().first()
    if row is None:
        return err("未找到该人员")
    if not is_admin(current):
        v = scoped_village(current)
        if v is None or row.get("village_id") != v:
            return err("未找到该人员")
        return ok(mask_dict(_row_dict(row)), "查询成功")
    return ok(_row_dict(row), "查询成功")


@person_search.post("/export")
def person_export(req: dict = Body(...), db: Session = Depends(get_db),
                  current=AUTH):
    req = _scope_req(req, current)
    where, params, _ = _view_query(db, req)
    rows = db.execute(text(f"SELECT * FROM {VIEW}{where} ORDER BY id"),
                      params).mappings().all()
    from openpyxl import Workbook
    wb = Workbook()
    ws = wb.active
    cols = ["id", "name", "id_card", "gender", "age", "phone", "address",
            "education", "occupation", "village_id"]
    ws.append(cols)
    for r in rows:
        ws.append([r.get(c) for c in cols])
    buf = io.BytesIO()
    wb.save(buf)
    buf.seek(0)
    return StreamingResponse(
        buf, media_type="application/vnd.openxmlformats-officedocument."
        "spreadsheetml.sheet",
        headers={"Content-Disposition":
                 "attachment; filename=person-search.xlsx"})


# ---------------- file upload ----------------

@upload.post("/upload")
async def upload_file(file: UploadFile = File(...),
                      userName: str = Form(None),
                      authority: str = Form(None),
                      category: str = Form(None),
                      db: Session = Depends(get_db), current=AUTH):
    os.makedirs(UPLOAD_DIR, exist_ok=True)
    safe_name = os.path.basename(file.filename or "file")
    ext = os.path.splitext(safe_name)[1].lower()
    allowed = {".pdf", ".doc", ".docx", ".xls", ".xlsx", ".ppt", ".pptx",
               ".png", ".jpg", ".jpeg", ".gif", ".bmp", ".txt", ".csv",
               ".zip", ".rar", ".7z", ".mp4", ".mp3"}
    if ext not in allowed:
        return err("不支持的文件类型", code=400)
    content = await file.read()
    if len(content) > MAX_UPLOAD_MB * 1024 * 1024:
        return err(f"文件超过 {MAX_UPLOAD_MB}MB 限制", code=400)
    stored = f"{datetime.now().strftime('%Y%m%d%H%M%S')}_{safe_name}"
    dest = os.path.join(UPLOAD_DIR, stored)
    with open(dest, "wb") as f:
        f.write(content)
    row = UploadFileModel()
    row.name = safe_name
    row.user_name = userName or current.username
    row.address = stored
    row.authority = authority
    row.category = category
    row.version = 1
    row.create_time = datetime.now()
    db.add(row)
    db.commit()
    db.refresh(row)
    db.add(FileVersion(file_id=row.id, version=1, name=safe_name,
                       address=stored, user_name=row.user_name,
                       category=category, create_time=datetime.now()))
    db.commit()
    return ok(generic_dict(row), "上传成功")


@upload.get("")
def upload_list(category: str = None, db: Session = Depends(get_db), _=AUTH):
    q = db.query(UploadFileModel)
    if category:
        q = q.filter(UploadFileModel.category == category)
    rows = q.order_by(UploadFileModel.id.desc()).all()
    return ok([generic_dict(r) for r in rows])


@upload.post("/{fid}/new-version")
async def upload_new_version(fid: int, file: UploadFile = File(...),
                             category: str = Form(None),
                             db: Session = Depends(get_db), current=AUTH):
    row = db.query(UploadFileModel).filter(UploadFileModel.id == fid).first()
    if row is None:
        return err("文件不存在")
    os.makedirs(UPLOAD_DIR, exist_ok=True)
    safe_name = os.path.basename(file.filename or "file")
    ext = os.path.splitext(safe_name)[1].lower()
    allowed = {".pdf", ".doc", ".docx", ".xls", ".xlsx", ".ppt", ".pptx",
               ".png", ".jpg", ".jpeg", ".gif", ".bmp", ".txt", ".csv",
               ".zip", ".rar", ".7z", ".mp4", ".mp3"}
    if ext not in allowed:
        return err("不支持的文件类型", code=400)
    content = await file.read()
    if len(content) > MAX_UPLOAD_MB * 1024 * 1024:
        return err(f"文件超过 {MAX_UPLOAD_MB}MB 限制", code=400)
    stored = f"{datetime.now().strftime('%Y%m%d%H%M%S')}_{safe_name}"
    with open(os.path.join(UPLOAD_DIR, stored), "wb") as f:
        f.write(content)
    row.name = safe_name
    row.address = stored
    row.version = (row.version or 1) + 1
    if category:
        row.category = category
    db.add(FileVersion(file_id=fid, version=row.version, name=safe_name,
                       address=stored, user_name=row.user_name,
                       category=row.category, create_time=datetime.now()))
    db.commit()
    db.refresh(row)
    return ok(generic_dict(row), "新版本上传成功")


@upload.get("/{fid}/versions")
def upload_versions(fid: int, db: Session = Depends(get_db), _=AUTH):
    rows = db.query(FileVersion).filter(
        FileVersion.file_id == fid).order_by(FileVersion.version.desc()).all()
    return ok([generic_dict(r) for r in rows])


@upload.get("/versions/{vid}/download")
def version_download(vid: int, db: Session = Depends(get_db), _=AUTH):
    ver = db.query(FileVersion).filter(FileVersion.id == vid).first()
    if ver is None:
        return err("版本不存在")
    path = os.path.join(UPLOAD_DIR, ver.address or "")
    if not ver.address or not os.path.exists(path):
        return err("文件不存在")
    with open(path, "rb") as f:
        content = f.read()
    return StreamingResponse(
        io.BytesIO(content), media_type="application/octet-stream",
        headers={"Content-Disposition": f"attachment; filename={ver.name}"})


@upload.post("/{fid}/restore/{vid}")
def restore_version(fid: int, vid: int, db: Session = Depends(get_db),
                    current=AUTH):
    ver = db.query(FileVersion).filter(
        FileVersion.id == vid, FileVersion.file_id == fid).first()
    if ver is None:
        return err("版本不存在")
    row = db.query(UploadFileModel).filter(UploadFileModel.id == fid).first()
    if row is None:
        return err("文件不存在")
    row.name = ver.name
    row.address = ver.address
    row.version = ver.version
    if ver.category:
        row.category = ver.category
    db.commit()
    db.refresh(row)
    return ok(generic_dict(row), "恢复版本成功")


@upload.get("/{fid}")
def upload_one(fid: int, db: Session = Depends(get_db), _=AUTH):
    row = db.query(UploadFileModel).filter(UploadFileModel.id == fid).first()
    if row is None:
        return err("文件不存在")
    return ok(generic_dict(row))


@upload.get("/{fid}/download")
def upload_download(fid: int, db: Session = Depends(get_db), _=AUTH):
    row = db.query(UploadFileModel).filter(UploadFileModel.id == fid).first()
    if row is None:
        return err("文件不存在")
    path = os.path.join(UPLOAD_DIR, row.address or "")
    if not row.address or not os.path.exists(path):
        return err("文件不存在")
    with open(path, "rb") as f:
        content = f.read()
    return StreamingResponse(
        io.BytesIO(content), media_type="application/octet-stream",
        headers={"Content-Disposition":
                 f"attachment; filename={row.name}"})


@upload.delete("/{fid}")
def upload_delete(fid: int, db: Session = Depends(get_db), _=AUTH):
    row = db.query(UploadFileModel).filter(UploadFileModel.id == fid).first()
    if row is not None:
        path = os.path.join(UPLOAD_DIR, row.address or "")
        if row.address and os.path.exists(path):
            os.remove(path)
        db.delete(row)
        db.commit()
    return ok("删除成功")


ROUTERS = [health, statistics, stats_data, dashboard, person_search, upload]
@stats_data.delete("/{sid}")
def sd_delete(sid: int, db: Session = Depends(get_db), _=AUTH):
    obj = db.query(StatisticsData).filter(StatisticsData.id == sid).first()
    if obj is not None:
        obj.is_deleted = True
        db.commit()
    return json_response(None)


