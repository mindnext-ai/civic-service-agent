package com.zzys.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.Comment;

/**
 * 系统部门实体类
 */
@Entity
@Table(name = "sys_departments", indexes = {
    @Index(name = "idx_department_code", columnList = "department_code"),
    @Index(name = "idx_parent_id", columnList = "parent_id"),
    @Index(name = "idx_department_level", columnList = "department_level")
})
@Comment("系统部门表")
public class SysDepartment extends BaseEntity {

    @NotBlank(message = "部门名称不能为空")
    @Size(max = 100, message = "部门名称长度不能超过100个字符")
    @Column(name = "department_name", unique = true, nullable = false, length = 100)
    @Comment("部门名称")
    private String departmentName;

    @Size(max = 20, message = "部门编码长度不能超过20个字符")
    @Column(name = "department_code", length = 20)
    @Comment("部门编码")
    private String departmentCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "department_type", nullable = false, length = 20)
    @Comment("部门类型")
    private DepartmentType departmentType = DepartmentType.ADMINISTRATIVE;

    @Column(name = "parent_id")
    @Comment("上级部门ID")
    private Long parentId;

    @Column(name = "department_level")
    @Comment("部门层级")
    private Integer departmentLevel = 1;

    @Size(max = 50, message = "部门负责人长度不能超过50个字符")
    @Column(name = "department_leader", length = 50)
    @Comment("部门负责人")
    private String departmentLeader;

    @Size(max = 20, message = "联系电话长度不能超过20个字符")
    @Column(name = "contact_phone", length = 20)
    @Comment("联系电话")
    private String contactPhone;

    @Size(max = 200, message = "部门地址长度不能超过200个字符")
    @Column(name = "address", length = 200)
    @Comment("部门地址")
    private String address;

    @Column(name = "description", columnDefinition = "TEXT")
    @Comment("部门描述")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @Comment("部门状态")
    private DepartmentStatus status = DepartmentStatus.ACTIVE;

    @Column(name = "sort_order")
    @Comment("排序顺序")
    private Integer sortOrder = 0;

    // 部门类型枚举
    public enum DepartmentType {
        ADMINISTRATIVE("行政"),
        SERVICE("服务"),
        SUPPORT("支持");

        private final String description;

        DepartmentType(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    // 部门状态枚举
    public enum DepartmentStatus {
        ACTIVE("激活"),
        INACTIVE("未激活"),
        DISABLED("禁用");

        private final String description;

        DepartmentStatus(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    // Getters and Setters
    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }

    public DepartmentType getDepartmentType() {
        return departmentType;
    }

    public void setDepartmentType(DepartmentType departmentType) {
        this.departmentType = departmentType;
    }

    public Long getParentId() {
        return parentId;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }

    public Integer getDepartmentLevel() {
        return departmentLevel;
    }

    public void setDepartmentLevel(Integer departmentLevel) {
        this.departmentLevel = departmentLevel;
    }

    public String getDepartmentLeader() {
        return departmentLeader;
    }

    public void setDepartmentLeader(String departmentLeader) {
        this.departmentLeader = departmentLeader;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public DepartmentStatus getStatus() {
        return status;
    }

    public void setStatus(DepartmentStatus status) {
        this.status = status;
    }

    public Integer getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(Integer sortOrder) {
        this.sortOrder = sortOrder;
    }
    
    // 手动添加getId方法以确保编译通过
    public Long getId() {
        return super.getId();
    }
    
    public void setId(Long id) {
        super.setId(id);
    }
}
