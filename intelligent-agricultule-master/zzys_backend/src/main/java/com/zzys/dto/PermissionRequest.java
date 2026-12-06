package com.zzys.dto;

import com.zzys.entity.SysUserPermission;

import java.time.LocalDateTime;

/**
 * 权限请求DTO
 */
public class PermissionRequest {
    private Long userId;
    private SysUserPermission.PermissionType permissionType;
    private Long departmentId;
    private Long villageId;
    private LocalDateTime expireTime;
    private String remark;

    // Getters and Setters
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public SysUserPermission.PermissionType getPermissionType() {
        return permissionType;
    }

    public void setPermissionType(SysUserPermission.PermissionType permissionType) {
        this.permissionType = permissionType;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public Long getVillageId() {
        return villageId;
    }

    public void setVillageId(Long villageId) {
        this.villageId = villageId;
    }

    public LocalDateTime getExpireTime() {
        return expireTime;
    }

    public void setExpireTime(LocalDateTime expireTime) {
        this.expireTime = expireTime;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
