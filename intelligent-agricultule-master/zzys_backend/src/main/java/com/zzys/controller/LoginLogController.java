package com.zzys.controller;

import com.zzys.common.dto.ApiResponse;
import com.zzys.entity.LoginLog;
import com.zzys.service.LoginLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 登录日志管理控制器
 */
@RestController
@RequestMapping("/login-logs")
@Tag(name = "登录日志管理", description = "登录日志相关接口")
public class LoginLogController {

    private static final Logger log = LoggerFactory.getLogger(LoginLogController.class);

    @Autowired
    private LoginLogService loginLogService;

    /**
     * 获取用户登录日志
     */
    @GetMapping("/user/{userId}")
    @Operation(summary = "获取用户登录日志", description = "根据用户ID获取登录日志")
    public ApiResponse<List<LoginLog>> getUserLoginLogs(@PathVariable Long userId) {
        try {
            List<LoginLog> logs = loginLogService.getLoginLogsByUserId(userId);
            return ApiResponse.success(logs, "获取用户登录日志成功");
        } catch (Exception e) {
            log.error("获取用户登录日志失败: {}", e.getMessage(), e);
            return ApiResponse.error("获取用户登录日志失败: " + e.getMessage());
        }
    }

    /**
     * 分页获取用户登录日志
     */
    @GetMapping("/user/{userId}/page")
    @Operation(summary = "分页获取用户登录日志", description = "分页获取指定用户的登录日志")
    public ApiResponse<Page<LoginLog>> getUserLoginLogsPage(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "loginTime") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
        try {
            Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
            Pageable pageable = PageRequest.of(page, size, sort);
            
            Page<LoginLog> logs = loginLogService.getLoginLogsByUserId(userId, pageable);
            return ApiResponse.success(logs, "获取用户登录日志成功");
        } catch (Exception e) {
            log.error("分页获取用户登录日志失败: {}", e.getMessage(), e);
            return ApiResponse.error("获取用户登录日志失败: " + e.getMessage());
        }
    }

    /**
     * 分页获取所有登录日志
     */
    @GetMapping("/page")
    @Operation(summary = "分页获取所有登录日志", description = "分页获取系统所有登录日志")
    public ApiResponse<Page<LoginLog>> getAllLoginLogsPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "loginTime") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
        try {
            Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
            Pageable pageable = PageRequest.of(page, size, sort);
            
            Page<LoginLog> logs = loginLogService.getAllLoginLogs(pageable);
            return ApiResponse.success(logs, "获取登录日志成功");
        } catch (Exception e) {
            log.error("分页获取登录日志失败: {}", e.getMessage(), e);
            return ApiResponse.error("获取登录日志失败: " + e.getMessage());
        }
    }

    /**
     * 根据时间范围获取登录日志
     */
    @GetMapping("/time-range")
    @Operation(summary = "根据时间范围获取登录日志", description = "获取指定时间范围内的登录日志")
    public ApiResponse<List<LoginLog>> getLoginLogsByTimeRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime) {
        try {
            List<LoginLog> logs = loginLogService.getLoginLogsByTimeRange(startTime, endTime);
            return ApiResponse.success(logs, "获取时间范围内登录日志成功");
        } catch (Exception e) {
            log.error("根据时间范围获取登录日志失败: {}", e.getMessage(), e);
            return ApiResponse.error("获取登录日志失败: " + e.getMessage());
        }
    }

    /**
     * 获取用户登录统计
     */
    @GetMapping("/user/{userId}/statistics")
    @Operation(summary = "获取用户登录统计", description = "获取指定用户的登录统计信息")
    public ApiResponse<Object> getUserLoginStatistics(@PathVariable Long userId) {
        try {
            long successCount = loginLogService.countSuccessfulLoginsByUserId(userId);
            long failedCount = loginLogService.countFailedLoginsByUserId(userId);
            LoginLog latestLogin = loginLogService.getLatestLoginByUserId(userId);
            
            return ApiResponse.success(new Object() {
                public final long successfulLogins = successCount;
                public final long failedLogins = failedCount;
                public final LoginLog latestLoginRecord = latestLogin;
            }, "获取用户登录统计成功");
        } catch (Exception e) {
            log.error("获取用户登录统计失败: {}", e.getMessage(), e);
            return ApiResponse.error("获取用户登录统计失败: " + e.getMessage());
        }
    }

    /**
     * 获取系统登录统计
     */
    @GetMapping("/statistics")
    @Operation(summary = "获取系统登录统计", description = "获取系统整体登录统计信息")
    public ApiResponse<Object> getSystemLoginStatistics() {
        try {
            Object statistics = loginLogService.getLoginStatistics();
            return ApiResponse.success(statistics, "获取系统登录统计成功");
        } catch (Exception e) {
            log.error("获取系统登录统计失败: {}", e.getMessage(), e);
            return ApiResponse.error("获取系统登录统计失败: " + e.getMessage());
        }
    }

    /**
     * 检测异常登录
     */
    @GetMapping("/suspicious")
    @Operation(summary = "检测异常登录", description = "检测指定IP的异常登录行为")
    public ApiResponse<List<LoginLog>> detectSuspiciousLogins(
            @RequestParam String ipAddress,
            @RequestParam(defaultValue = "24") int hours) {
        try {
            List<LoginLog> suspiciousLogs = loginLogService.detectSuspiciousLogins(ipAddress, hours);
            return ApiResponse.success(suspiciousLogs, "检测异常登录成功");
        } catch (Exception e) {
            log.error("检测异常登录失败: {}", e.getMessage(), e);
            return ApiResponse.error("检测异常登录失败: " + e.getMessage());
        }
    }

    /**
     * 清理过期日志
     */
    @DeleteMapping("/cleanup")
    @Operation(summary = "清理过期日志", description = "清理指定天数之前的登录日志")
    public ApiResponse<String> cleanExpiredLogs(@RequestParam(defaultValue = "90") int daysToKeep) {
        try {
            loginLogService.cleanExpiredLogs(daysToKeep);
            return ApiResponse.success("清理过期日志成功", "已清理" + daysToKeep + "天前的登录日志");
        } catch (Exception e) {
            log.error("清理过期日志失败: {}", e.getMessage(), e);
            return ApiResponse.error("清理过期日志失败: " + e.getMessage());
        }
    }
}
