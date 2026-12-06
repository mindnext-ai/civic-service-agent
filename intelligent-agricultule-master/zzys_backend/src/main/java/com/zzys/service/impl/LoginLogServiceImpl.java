package com.zzys.service.impl;

import com.zzys.entity.LoginLog;
import com.zzys.repository.LoginLogRepository;
import com.zzys.service.LoginLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 登录日志服务实现类
 */
@Service
@Transactional
public class LoginLogServiceImpl implements LoginLogService {

    @Autowired
    private LoginLogRepository loginLogRepository;

    @Override
    public void recordLoginLog(LoginLog loginLog) {
        try {
            loginLogRepository.save(loginLog);
        } catch (Exception e) {
            System.err.println("记录登录日志失败: " + e.getMessage());
        }
    }

    @Override
    public void recordSuccessfulLogin(Long userId, String username, String ipAddress, String userAgent) {
        try {
            LoginLog loginLog = new LoginLog();
            loginLog.setUserId(userId);
            loginLog.setUsername(username);
            loginLog.setLoginStatus(LoginLog.LoginStatus.SUCCESS);
            loginLog.setIpAddress(ipAddress);
            loginLog.setUserAgent(userAgent);
            loginLog.setLoginTime(LocalDateTime.now());
            
            loginLogRepository.save(loginLog);
        } catch (Exception e) {
            System.err.println("记录成功登录日志失败: " + e.getMessage());
        }
    }

    @Override
    public void recordFailedLogin(String username, String ipAddress, String userAgent, String failureReason) {
        try {
            LoginLog loginLog = new LoginLog();
            loginLog.setUsername(username);
            loginLog.setLoginStatus(LoginLog.LoginStatus.FAILED);
            loginLog.setIpAddress(ipAddress);
            loginLog.setUserAgent(userAgent);
            loginLog.setFailureReason(failureReason);
            loginLog.setLoginTime(LocalDateTime.now());
            
            loginLogRepository.save(loginLog);
        } catch (Exception e) {
            System.err.println("记录失败登录日志失败: " + e.getMessage());
        }
    }

    @Override
    public void recordLogout(Long userId, String sessionId) {
        try {
            // 查找最近的登录记录并更新登出时间
            List<LoginLog> recentLogins = loginLogRepository.findLatestLoginByUserId(userId);
            if (!recentLogins.isEmpty()) {
                LoginLog latestLogin = recentLogins.get(0);
                if (latestLogin.getLogoutTime() == null) {
                    latestLogin.setLogoutTime(LocalDateTime.now());
                    loginLogRepository.save(latestLogin);
                }
            }
        } catch (Exception e) {
            System.err.println("记录登出日志失败: " + e.getMessage());
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<LoginLog> getLoginLogsByUserId(Long userId) {
        return loginLogRepository.findByUserIdOrderByLoginTimeDesc(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<LoginLog> getLoginLogsByUserId(Long userId, Pageable pageable) {
        return loginLogRepository.findByUserIdOrderByLoginTimeDesc(userId, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<LoginLog> getAllLoginLogs(Pageable pageable) {
        return loginLogRepository.findAllByOrderByLoginTimeDesc(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LoginLog> getLoginLogsByTimeRange(LocalDateTime startTime, LocalDateTime endTime) {
        return loginLogRepository.findByLoginTimeBetweenOrderByLoginTimeDesc(startTime, endTime);
    }

    @Override
    @Transactional(readOnly = true)
    public long countSuccessfulLoginsByUserId(Long userId) {
        return loginLogRepository.countSuccessfulLoginsByUserId(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public long countFailedLoginsByUserId(Long userId) {
        return loginLogRepository.countFailedLoginsByUserId(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public LoginLog getLatestLoginByUserId(Long userId) {
        List<LoginLog> recentLogins = loginLogRepository.findLatestLoginByUserId(userId);
        return recentLogins.isEmpty() ? null : recentLogins.get(0);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LoginLog> detectSuspiciousLogins(String ipAddress, int hours) {
        LocalDateTime sinceTime = LocalDateTime.now().minusHours(hours);
        return loginLogRepository.findSuspiciousLogins(ipAddress, sinceTime);
    }

    @Override
    public void cleanExpiredLogs(int daysToKeep) {
        try {
            LocalDateTime cutoffTime = LocalDateTime.now().minusDays(daysToKeep);
            loginLogRepository.deleteByLoginTimeBefore(cutoffTime);
        } catch (Exception e) {
            System.err.println("清理过期日志失败: " + e.getMessage());
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Object getLoginStatistics() {
        try {
            Map<String, Object> statistics = new HashMap<>();
            
            // 今日登录统计
            LocalDateTime todayStart = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0);
            LocalDateTime todayEnd = LocalDateTime.now().withHour(23).withMinute(59).withSecond(59);
            long todayLogins = loginLogRepository.countSuccessfulLoginsByTimeRange(todayStart, todayEnd);
            
            // 本周登录统计
            LocalDateTime weekStart = todayStart.minusDays(7);
            long weekLogins = loginLogRepository.countSuccessfulLoginsByTimeRange(weekStart, todayEnd);
            
            // 本月登录统计
            LocalDateTime monthStart = todayStart.withDayOfMonth(1);
            long monthLogins = loginLogRepository.countSuccessfulLoginsByTimeRange(monthStart, todayEnd);
            
            statistics.put("todayLogins", todayLogins);
            statistics.put("weekLogins", weekLogins);
            statistics.put("monthLogins", monthLogins);
            statistics.put("totalLogins", loginLogRepository.count());
            
            return statistics;
        } catch (Exception e) {
            System.err.println("获取登录统计信息失败: " + e.getMessage());
            return new HashMap<>();
        }
    }
}
