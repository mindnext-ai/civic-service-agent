package com.zzys.dto.response;

import com.zzys.entity.User;
import java.time.LocalDateTime;

/**
 * 登录响应DTO
 */
public class LoginResponse {
    
    private String token;
    private String tokenType = "Bearer";
    private Long expiresIn;
    private LocalDateTime expiresAt;
    private UserInfo userInfo;
    private String message;
    
    // 为了向后兼容，保留user字段
    private User user;
    
    public LoginResponse() {}
    
    public LoginResponse(String token, Long expiresIn, User user) {
        this.token = token;
        this.expiresIn = expiresIn;
        this.user = user;
    }

    // Getters and Setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public Long getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(Long expiresIn) {
        this.expiresIn = expiresIn;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }

    public UserInfo getUserInfo() {
        return userInfo;
    }

    public void setUserInfo(UserInfo userInfo) {
        this.userInfo = userInfo;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * 用户信息内部类
     */
    public static class UserInfo {
        private Long id;
        private String username;
        private String realName;
        private String email;
        private String phone;
        private String role;
        private String roleDescription;
        private Long departmentId;
        private String departmentName;
        private Long villageId;
        private String villageName;
        private String status;
        private String statusDescription;
        private LocalDateTime lastLoginTime;
        private Integer loginCount;
        
        public UserInfo() {}
        
        public UserInfo(Long id, String username, String email, String role, String department) {
            this.id = id;
            this.username = username;
            this.email = email;
            this.role = role;
            this.departmentName = department;
        }
        
        public UserInfo(User user) {
            if (user != null) {
                this.id = user.getId();
                this.username = user.getUsername();
                this.realName = user.getRealName();
                this.email = user.getEmail();
                this.phone = user.getPhone();
                this.role = user.getRole() != null ? user.getRole().name() : null;
                this.roleDescription = user.getRole() != null ? user.getRole().getDescription() : null;
                this.departmentId = user.getDepartmentId();
                this.villageId = user.getVillageId();
                this.status = user.getStatus() != null ? user.getStatus().name() : null;
                this.statusDescription = user.getStatus() != null ? user.getStatus().getDescription() : null;
                this.lastLoginTime = user.getLastLoginTime();
                this.loginCount = user.getLoginCount();
            }
        }

        // Getters and Setters
        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getRole() {
            return role;
        }

        public void setRole(String role) {
            this.role = role;
        }

        public String getRealName() {
            return realName;
        }

        public void setRealName(String realName) {
            this.realName = realName;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getRoleDescription() {
            return roleDescription;
        }

        public void setRoleDescription(String roleDescription) {
            this.roleDescription = roleDescription;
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

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getStatusDescription() {
            return statusDescription;
        }

        public void setStatusDescription(String statusDescription) {
            this.statusDescription = statusDescription;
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
    }
}