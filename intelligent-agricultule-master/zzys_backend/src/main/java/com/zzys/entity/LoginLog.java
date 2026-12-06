package com.zzys.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Comment;

import java.time.LocalDateTime;

/**
 * 登录日志实体类
 */
@Entity
@Table(name = "login_logs", indexes = {
    @Index(name = "idx_user_id", columnList = "user_id"),
    @Index(name = "idx_login_time", columnList = "login_time"),
    @Index(name = "idx_ip_address", columnList = "ip_address")
})
@Comment("登录日志表")
public class LoginLog extends BaseEntity {

    @Column(name = "user_id")
    @Comment("用户ID")
    private Long userId;

    @Column(name = "username", length = 50)
    @Comment("用户名")
    private String username;

    @Column(name = "login_time")
    @Comment("登录时间")
    private LocalDateTime loginTime;

    @Column(name = "logout_time")
    @Comment("登出时间")
    private LocalDateTime logoutTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "login_status", length = 20)
    @Comment("登录状态")
    private LoginStatus loginStatus;

    @Column(name = "ip_address", length = 45)
    @Comment("IP地址")
    private String ipAddress;

    @Column(name = "user_agent", length = 500)
    @Comment("用户代理")
    private String userAgent;

    @Column(name = "login_location", length = 200)
    @Comment("登录地点")
    private String loginLocation;

    @Column(name = "failure_reason", length = 200)
    @Comment("失败原因")
    private String failureReason;

    @Column(name = "session_id", length = 100)
    @Comment("会话ID")
    private String sessionId;

    // 登录状态枚举
    public enum LoginStatus {
        SUCCESS("成功"),
        FAILED("失败"),
        LOCKED("账户锁定"),
        DISABLED("账户禁用");

        private final String description;

        LoginStatus(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    // Constructors
    public LoginLog() {}

    public LoginLog(Long userId, String username, LoginStatus loginStatus, String ipAddress) {
        this.userId = userId;
        this.username = username;
        this.loginStatus = loginStatus;
        this.ipAddress = ipAddress;
        this.loginTime = LocalDateTime.now();
    }

    // Getters and Setters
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

    public LocalDateTime getLoginTime() {
        return loginTime;
    }

    public void setLoginTime(LocalDateTime loginTime) {
        this.loginTime = loginTime;
    }

    public LocalDateTime getLogoutTime() {
        return logoutTime;
    }

    public void setLogoutTime(LocalDateTime logoutTime) {
        this.logoutTime = logoutTime;
    }

    public LoginStatus getLoginStatus() {
        return loginStatus;
    }

    public void setLoginStatus(LoginStatus loginStatus) {
        this.loginStatus = loginStatus;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getUserAgent() {
        return userAgent;
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }

    public String getLoginLocation() {
        return loginLocation;
    }

    public void setLoginLocation(String loginLocation) {
        this.loginLocation = loginLocation;
    }

    public String getFailureReason() {
        return failureReason;
    }

    public void setFailureReason(String failureReason) {
        this.failureReason = failureReason;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    @Override
    public String toString() {
        return "LoginLog{" +
                "id=" + getId() +
                ", userId=" + userId +
                ", username='" + username + '\'' +
                ", loginTime=" + loginTime +
                ", loginStatus=" + loginStatus +
                ", ipAddress='" + ipAddress + '\'' +
                '}';
    }
}
