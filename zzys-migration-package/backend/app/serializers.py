"""Entity -> JSON dict serializers using the Java field names.
Nulls are kept (Jackson serializes entity nulls; only the ApiResponse
envelope itself is NON_NULL)."""

ROLE_DESCRIPTIONS = {
    "SUPER_ADMIN": "超级管理员",
    "ADMIN": "管理员",
    "TOWN_ADMIN": "镇级部门管理员",
    "DEPARTMENT_MEMBER": "部门成员",
    "VILLAGE_ADMIN": "村级管理员",
}
STATUS_DESCRIPTIONS = {
    "ACTIVE": "激活",
    "INACTIVE": "未激活",
    "DISABLED": "禁用",
    "LOCKED": "锁定",
}


def base_dict(obj):
    return {
        "id": obj.id,
        "createdBy": obj.created_by,
        "createdTime": obj.created_time,
        "updatedBy": obj.updated_by,
        "updatedTime": obj.updated_time,
        "isDeleted": obj.is_deleted,
        "version": obj.version,
    }


def user_dict(u):
    d = base_dict(u)
    d.update({
        "username": u.username,
        "realName": u.real_name,
        "email": u.email,
        "phone": u.phone,
        "gender": u.gender,
        "birthDate": u.birth_date,
        "avatar": u.avatar,
        "address": u.address,
        "departmentId": u.department_id,
        "villageId": u.village_id,
        "role": u.role,
        "status": u.status,
        "lastLoginTime": u.last_login_time,
        "loginCount": u.login_count,
        "failedLoginCount": u.failed_login_count,
        "lastFailedLoginTime": u.last_failed_login_time,
        "accountLockedUntil": u.account_locked_until,
        "authoritys": u.authoritys,
    })
    return d


def user_info_dict(u):
    return {
        "id": u.id,
        "username": u.username,
        "realName": u.real_name,
        "email": u.email,
        "phone": u.phone,
        "role": u.role,
        "roleDescription": ROLE_DESCRIPTIONS.get(u.role),
        "departmentId": u.department_id,
        "departmentName": None,
        "villageId": u.village_id,
        "villageName": None,
        "status": u.status,
        "statusDescription": STATUS_DESCRIPTIONS.get(u.status),
        "lastLoginTime": u.last_login_time,
        "loginCount": u.login_count,
    }


def department_dict(d):
    out = base_dict(d)
    out.update({
        "departmentName": d.department_name,
        "departmentCode": d.department_code,
        "departmentType": d.department_type,
        "parentId": d.parent_id,
        "departmentLevel": d.department_level,
        "departmentLeader": d.department_leader,
        "contactPhone": d.contact_phone,
        "address": d.address,
        "description": d.description,
        "status": d.status,
        "sortOrder": d.sort_order,
    })
    return out


def permission_dict(p, username=None, department_name=None, village_name=None):
    return {
        "id": p.id,
        "userId": p.user_id,
        "username": username,
        "permissionType": p.permission_type,
        "departmentId": p.department_id,
        "departmentName": department_name,
        "villageId": p.village_id,
        "villageName": village_name,
        "permissionStatus": p.permission_status,
        "grantedBy": p.granted_by,
        "grantedTime": p.granted_time,
        "expireTime": p.expire_time,
        "remark": p.remark,
        "createdTime": p.created_time,
        "updatedTime": p.updated_time,
    }
