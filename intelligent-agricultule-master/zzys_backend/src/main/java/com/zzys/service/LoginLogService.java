package com.zzys.service;

import com.zzys.entity.LoginLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 登录日志服务接口
 */
public interface LoginLogService {

    /**
     * 记录登录日志
     */
    void recordLoginLog(LoginLog loginLog);

    /**
     * 记录成功登录
     */
    void recordSuccessfulLogin(Long userId, String username, String ipAddress, String userAgent);

    /**
     * 记录失败登录
     */
    void recordFailedLogin(String username, String ipAddress, String userAgent, String failureReason);

    /**
     * 记录登出日志
     */
    void recordLogout(Long userId, String sessionId);

    /**
     * 根据用户ID获取登录日志
     */
    List<LoginLog> getLoginLogsByUserId(Long userId);

    /**
     * 分页获取用户登录日志
     */
    Page<LoginLog> getLoginLogsByUserId(Long userId, Pageable pageable);

    /**
     * 分页获取所有登录日志
     */
    Page<LoginLog> getAllLoginLogs(Pageable pageable);

    /**
     * 根据时间范围获取登录日志
     */
    List<LoginLog> getLoginLogsByTimeRange(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 统计用户登录次数
     */
    long countSuccessfulLoginsByUserId(Long userId);

    /**
     * 统计用户失败登录次数
     */
    long countFailedLoginsByUserId(Long userId);

    /**
     * 获取用户最近一次登录记录
     */
    LoginLog getLatestLoginByUserId(Long userId);

    /**
     * 检测异常登录
     */
    List<LoginLog> detectSuspiciousLogins(String ipAddress, int hours);

    /**
     * 清理过期日志
     */
    void cleanExpiredLogs(int daysToKeep);

    /**
     * 获取登录统计信息
     */
    Object getLoginStatistics();
}
