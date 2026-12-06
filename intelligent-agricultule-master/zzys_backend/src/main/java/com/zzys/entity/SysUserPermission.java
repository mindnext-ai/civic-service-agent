package com.zzys.entity;

import com.zzys.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 系统用户权限实体类
 * 用于管理用户对镇级部门功能和村级管理的权限
 */
@Entity
@Table(name = "sys_user_permissions")
@EqualsAndHashCode(callSuper = true)
public class SysUserPermission extends BaseEntity {

    /**
     * 权限ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 用户ID
     */
    @Column(name = "user_id", nullable = false)
    private Long userId;

    /**
     * 权限类型：镇级部门/村级
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "permission_type", nullable = false)
    private PermissionType permissionType;

    /**
     * 部门ID（镇级权限使用）
     */
    @Column(name = "department_id")
    private Long departmentId;

    /**
     * 村庄ID（村级权限使用）
     */
    @Column(name = "village_id")
    private Long villageId;

    /**
     * 权限状态
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "permission_status", nullable = false)
    private PermissionStatus permissionStatus = PermissionStatus.ACTIVE;

    /**
     * 授权人
     */
    @Column(name = "granted_by", length = 50)
    private String grantedBy;

    /**
     * 授权时间
     */
    @Column(name = "granted_time")
    private LocalDateTime grantedTime;

    /**
     * 过期时间
     */
    @Column(name = "expire_time")
    private LocalDateTime expireTime;

    /**
     * 备注
     */
    @Column(name = "remark", length = 500)
    private String remark;

    /**
     * 权限类型枚举
     */
    public enum PermissionType {
        /**
         * 镇级部门权限
         */
        TOWN_DEPARTMENT("镇级部门权限"),
        
        /**
         * 村级管理权限
         */
        VILLAGE("村级管理权限"),
        
        /**
         * 文件查看权限
         */
        FILE_VIEW("文件查看权限"),
        
        /**
         * 用户信息修改权限
         */
        USER_EDIT("用户信息修改权限");

        private final String description;

        PermissionType(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * 权限状态枚举
     */
    public enum PermissionStatus {
        /**
         * 激活
         */
        ACTIVE("激活"),
        
        /**
         * 未激活
         */
        INACTIVE("未激活"),
        
        /**
         * 已过期
         */
        EXPIRED("已过期");

        private final String description;

        PermissionStatus(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * 检查权限是否有效
     */
    public boolean isValid() {
        if (permissionStatus != PermissionStatus.ACTIVE) {
            return false;
        }
        
        // 检查是否过期
        if (expireTime != null && LocalDateTime.now().isAfter(expireTime)) {
            return false;
        }
        
        return true;
    }

    /**
     * 检查是否为镇级部门权限
     */
    public boolean isTownDepartmentPermission() {
        return permissionType == PermissionType.TOWN_DEPARTMENT;
    }

    /**
     * 检查是否为村级管理权限
     */
    public boolean isVillagePermission() {
        return permissionType == PermissionType.VILLAGE;
    }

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

    public PermissionType getPermissionType() {
        return permissionType;
    }

    public void setPermissionType(PermissionType permissionType) {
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

    public PermissionStatus getPermissionStatus() {
        return permissionStatus;
    }

    public void setPermissionStatus(PermissionStatus permissionStatus) {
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
}
