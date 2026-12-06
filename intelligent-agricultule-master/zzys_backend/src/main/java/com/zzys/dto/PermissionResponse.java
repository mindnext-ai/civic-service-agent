package com.zzys.dto;

import com.zzys.entity.SysUserPermission;

import java.time.LocalDateTime;

/**
 * 权限响应DTO
 */
public class PermissionResponse {
    private Long id;
    private Long userId;
    private String username;
    private SysUserPermission.PermissionType permissionType;
    private Long departmentId;
    private String departmentName;
    private Long villageId;
    private String villageName;
    private SysUserPermission.PermissionStatus permissionStatus;
    private String grantedBy;
    private LocalDateTime grantedTime;
    private LocalDateTime expireTime;
    private String remark;
    private LocalDateTime createdTime;
    private LocalDateTime updatedTime;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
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

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public Long getVillageId() {
        return villageId;
    }

    public void setVillageId(Long villageId) {
        this.villageId = villageId;
    }

    public String getVillageName() {
        return villageName;
    }

    public void setVillageName(String villageName) {
        this.villageName = villageName;
    }

    public SysUserPermission.PermissionStatus getPermissionStatus() {
        return permissionStatus;
    }

    public void setPermissionStatus(SysUserPermission.PermissionStatus permissionStatus) {
        this.permissionStatus = permissionStatus;
    }

    public String getGrantedBy() {
        return grantedBy;
    }

    public void setGrantedBy(String grantedBy) {
        this.grantedBy = grantedBy;
    }

    public LocalDateTime getGrantedTime() {
        return grantedTime;
    }

    public void setGrantedTime(LocalDateTime grantedTime) {
        this.grantedTime = grantedTime;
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

    public LocalDateTime getCreatedTime() {
        return createdTime;
    }

    public void setCreatedTime(LocalDateTime createdTime) {
        this.createdTime = createdTime;
    }

    public LocalDateTime getUpdatedTime() {
        return updatedTime;
    }

    public void setUpdatedTime(LocalDateTime updatedTime) {
        this.updatedTime = updatedTime;
    }
}
