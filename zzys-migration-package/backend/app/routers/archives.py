"""Archive modules (villageManagement CRUD family) built on the generic
factory: disabled persons, elderly, left-behind children, veterans,
enterprises, farms, houses, vehicles, families, farmers, fields."""
from ..crud import make_crud_router
from ..models_gen import (DisabledPerson, Elderly, Enterprise, Family, Farm,
                          Farmer, Field, House, LeftBehindChild, Vehicle,
                          Veteran)

ROUTERS = [
    make_crud_router(
        model=DisabledPerson, path="/disabled-person",
        filters={"name": ("name", "like"),
                 "disabilityType": ("disability_type", "eq"),
                 "disabilityLevel": ("disability_level", "eq"),
                 "attentionLevel": ("attention_level", "eq"),
                 "villageId": ("village_id", "eq")},
        keyword_fields=["name", "id_number", "phone"]),
    make_crud_router(
        model=Elderly, path="/elderly",
        filters={"name": ("name", "like"),
                 "attentionLevel": ("attention_level", "eq"),
                 "selfCare": ("self_care", "eq"),
                 "villageId": ("village_id", "eq")},
        keyword_fields=["name", "id_number", "phone"]),
    make_crud_router(
        model=LeftBehindChild, path="/left-behind-child",
        filters={"name": ("name", "like"), "grade": ("grade", "eq"),
                 "attentionLevel": ("attention_level", "eq"),
                 "villageId": ("village_id", "eq")},
        keyword_fields=["name", "id_number"]),
    make_crud_router(
        model=Veteran, path="/village/veterans",
        filters={"name": ("name", "like"),
                 "serviceType": ("service_type", "eq"),
                 "settlementType": ("settlement_type", "eq"),
                 "status": ("status", "eq"),
                 "villageId": ("village_id", "eq")},
        keyword_fields=["name", "id_card", "phone"]),
    make_crud_router(
        model=Enterprise, page_style="map_pagesize", path="/enterprises",
        filters={"name": ("name", "like"), "industry": ("industry", "eq"),
                 "status": ("status", "eq"), "villageId": ("village_id", "eq")},
        keyword_fields=["name", "legal_person"]),
    make_crud_router(
        model=Farm, page_style="map_pagesize", path="/farms",
        filters={"name": ("name", "like"), "type": ("type", "eq"),
                 "status": ("status", "eq"), "villageId": ("village_id", "eq")},
        keyword_fields=["name"]),
    make_crud_router(
        model=House, page_style="map_pagesize", path="/houses",
        filters={"owner": ("owner", "like"), "type": ("type", "eq"),
                 "structure": ("structure", "eq"), "status": ("status", "eq"),
                 "villageId": ("village_id", "eq")},
        keyword_fields=["owner", "address"]),
    make_crud_router(
        model=Vehicle, page_style="map_pagesize", path="/vehicles",
        filters={"plateNumber": ("plate_number", "like"),
                 "owner": ("owner", "like"), "type": ("type", "eq"),
                 "ownership": ("ownership", "eq"),
                 "villageId": ("village_id", "eq")},
        keyword_fields=["plate_number", "owner"]),
    make_crud_router(
        model=Family, page_style="mp", path="/families",
        filters={"familyName": ("family_name", "like"),
                 "povertyStatus": ("poverty_status", "eq"),
                 "villageId": ("village_id", "eq")},
        keyword_fields=["family_name", "householder_id_card"]),
    make_crud_router(
        model=Farmer, page_style="mp", path="/farmers",
        filters={"farmerName": ("farmer_name", "like"),
                 "status": ("status", "eq"), "phone": ("phone", "like"),
                 "villageId": ("village_id", "eq")},
        keyword_fields=["farmer_name", "id_card", "phone"]),
    make_crud_router(
        model=Field, page_style="mp", path="/fields",
        filters={"landType": ("land_type", "eq"),
                 "subsidyStatus": ("subsidy_status", "eq"),
                 "farmerId": ("farmer_id", "eq"),
                 "villageId": ("village_id", "eq")},
        keyword_fields=["field_name", "location_code"]),
]
