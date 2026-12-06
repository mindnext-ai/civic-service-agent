"""Party building + employment modules on the generic factory."""
from ..crud import make_crud_router
from ..models_gen import (JobApplication, JobPost, PartyActivity,
                          PartyDuesPayment, PartyMember)

ROUTERS = [
    make_crud_router(
        model=PartyMember, path="/village/party-members",
        filters={"branch": ("branch", "eq"), "position": ("position", "eq"),
                 "status": ("status", "eq"), "villageId": ("village_id", "eq")},
        keyword_fields=["name", "id_card", "phone"]),
    make_crud_router(
        model=PartyActivity, path="/village/party-activities",
        filters={"category": ("category", "eq"), "status": ("status", "eq"),
                 "location": ("location", "like")},
        keyword_fields=["title", "location"]),
    make_crud_router(
        model=PartyDuesPayment, path="/village/dues-payments",
        filters={"memberId": ("member_id", "eq"),
                 "paymentMethod": ("payment_method", "eq")},
        keyword_fields=["member_name"]),
    make_crud_router(
        model=JobPost, path="/village/job-posts",
        filters={"industry": ("industry", "eq"), "jobType": ("job_type", "eq"),
                 "status": ("status", "eq"),
                 "salaryRange": ("salary", "like")},
        keyword_fields=["title", "company", "location"]),
    make_crud_router(
        model=JobApplication, path="/village/job-applications",
        create_msg="申请提交成功",
        filters={"jobPostId": ("job_post_id", "eq"),
                 "status": ("status", "eq"),
                 "veteranId": ("veteran_id", "eq")},
        keyword_fields=["applicant_name", "applicant_phone"]),
]
