package com.zzys.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.Comment;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 系统用户实体类
 */
@Entity
@Table(name = "sys_users", indexes = {
    @Index(name = "idx_username", columnList = "username"),
    @Index(name = "idx_email", columnList = "email"),
    @Index(name = "idx_phone", columnList = "phone"),
    @Index(name = "idx_department_id", columnList = "department_id"),
    @Index(name = "idx_village_id", columnList = "village_id")
})
@Comment("系统用户表")
public class User extends BaseEntity {

    // Getters and Setters
    @NotBlank(message = "用户名不能为空")
    @Size(min = 3, max = 50, message = "用户名长度必须在3-50个字符之间")
    @Column(name = "username", unique = true, nullable = false, length = 50)
    @Comment("用户名")
    private String username;

    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 100, message = "密码长度必须在6-100个字符之间")
    @JsonIgnore
    @Column(name = "password", nullable = false, length = 100)
    @Comment("密码")
    private String password;

    @NotBlank(message = "真实姓名不能为空")
    @Size(max = 50, message = "真实姓名长度不能超过50个字符")
    @Column(name = "real_name", nullable = false, length = 50)
    @Comment("真实姓名")
    private String realName;

    @Email(message = "邮箱格式不正确")
    @Size(max = 100, message = "邮箱长度不能超过100个字符")
    @Column(name = "email", length = 100)
    @Comment("邮箱")
    private String email;

    @Size(max = 20, message = "手机号长度不能超过20个字符")
    @Column(name = "phone", length = 20)
    @Comment("手机号")
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", length = 20)
    @Comment("性别")
    private Gender gender = Gender.UNKNOWN;

    @Column(name = "birth_date")
    @Comment("出生日期")
    private LocalDate birthDate;

    @Column(name = "avatar", length = 500)
    @Comment("头像URL")
    private String avatar;

    @Size(max = 200, message = "地址长度不能超过200个字符")
    @Column(name = "address", length = 200)
    @Comment("地址")
    private String address;

    @Column(name = "department_id")
    @Comment("所属部门ID")
    private Long departmentId;

    @Column(name = "village_id")
    @Comment("所属村庄ID（村级管理员使用）")
    private Long villageId;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false, length = 30)
    @Comment("用户角色")
    private UserRole role = UserRole.DEPARTMENT_MEMBER;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @Comment("用户状态")
    private UserStatus status = UserStatus.ACTIVE;

    @Column(name = "last_login_time")
    @Comment("最后登录时间")
    private LocalDateTime lastLoginTime;

    @Column(name = "login_count")
    @Comment("登录次数")
    private Integer loginCount = 0;

    @Column(name = "failed_login_count")
    @Comment("连续登录失败次数")
    private Integer failedLoginCount = 0;

    @Column(name = "last_failed_login_time")
    @Comment("最后登录失败时间")
    private LocalDateTime lastFailedLoginTime;

    @Column(name = "account_locked_until")
    @Comment("账户锁定到期时间")
    private LocalDateTime accountLockedUntil;



    @Column(name = "authoritys", length = 500)
    @Comment("用户查看文件权限")
    private String authoritys;//文件权限,用逗号分隔

    // 性别枚举
    public enum Gender {
        MALE("男"),
        FEMALE("女"),
        UNKNOWN("未知");

        private final String description;

        Gender(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    // 用户角色枚举
    public enum UserRole {
        SUPER_ADMIN("超级管理员"),
        ADMIN("管理员"),
        TOWN_ADMIN("镇级部门管理员"),
        DEPARTMENT_MEMBER("部门成员"),
        VILLAGE_ADMIN("村级管理员");

        private final String description;

        UserRole(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    // 用户状态枚举
    public enum UserStatus {
        ACTIVE("激活"),
        INACTIVE("未激活"),
        DISABLED("禁用"),
        LOCKED("锁定");

        private final String description;

        UserStatus(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }


    // Constructors
    public User() {
    }

    public User(String username, String password, String realName) {
        this.username = username;
        this.password = password;
        this.realName = realName;
    }

    // Getters and Setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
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

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public UserStatus getStatus() {
        return status;
    }

    public void setStatus(UserStatus status) {
        this.status = status;
    }

    public LocalDateTime getLastLoginTime() {
        return lastLoginTime;
    }

    public void setLastLoginTime(LocalDateTime lastLoginTime) {
        this.lastLoginTime = lastLoginTime;
    }

    public Integer getLoginCount() {
        return loginCount;
    }

    public void setLoginCount(Integer loginCount) {
        this.loginCount = loginCount;
    }

    public Integer getFailedLoginCount() {
        return failedLoginCount;
    }

    public void setFailedLoginCount(Integer failedLoginCount) {
        this.failedLoginCount = failedLoginCount;
    }

    public LocalDateTime getLastFailedLoginTime() {
        return lastFailedLoginTime;
    }

    public void setLastFailedLoginTime(LocalDateTime lastFailedLoginTime) {
        this.lastFailedLoginTime = lastFailedLoginTime;
    }
    public String getAuthoritys() {
        return authoritys;
    }

    public void setAuthoritys(String authoritys) {
        this.authoritys = authoritys;
    }

    public LocalDateTime getAccountLockedUntil() {
        return accountLockedUntil;
    }

    public void setAccountLockedUntil(LocalDateTime accountLockedUntil) {
        this.accountLockedUntil = accountLockedUntil;
    }

    // 手动添加getId方法以确保编译通过
    public Long getId() {
        return super.getId();
    }
    
    // 手动添加BaseEntity的getter和setter方法以确保MyBatis能正确访问
    public LocalDateTime getUpdatedTime() {
        return super.getUpdatedTime();
    }
    
    public void setUpdatedTime(LocalDateTime updatedTime) {
        super.setUpdatedTime(updatedTime);
    }
    
    public LocalDateTime getCreatedTime() {
        return super.getCreatedTime();
    }
    
    public void setCreatedTime(LocalDateTime createdTime) {
        super.setCreatedTime(createdTime);
    }
    
    public Boolean getIsDeleted() {
        return super.getIsDeleted();
    }
    
    public void setIsDeleted(Boolean isDeleted) {
        super.setIsDeleted(isDeleted);
    }
    
    @Override
    public String toString() {
        return "User{" +
                "id=" + getId() +
                ", username='" + username + '\'' +
                ", realName='" + realName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", status=" + status + '\'' +
                ", authoritys=" + authoritys +'\'' +
                ", createdTime=" + getCreatedTime() +
                '}';
    }
}