package com.zzys.controller;

import com.zzys.common.dto.ApiResponse;
import com.zzys.entity.Notification;
import com.zzys.service.NotificationService;
import com.zzys.utils.GetCurrentUserUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 通知控制器
 */
@RestController
@RequestMapping("/notifications")
@Tag(name = "通知管理", description = "系统通知的查询、标记已读等操作")
public class NotificationController {
    
    @Autowired
    private NotificationService notificationService;
    
    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;
    
    /**
     * 获取当前用户的通知列表
     */
    @GetMapping("/my-notifications")
    @Operation(summary = "获取我的通知", description = "获取当前登录用户的所有通知")
    public ApiResponse<List<Notification>> getMyNotifications() {
        try {
            Long currentUserId = getCurrentUserUtils.getCurrentUser().getId();
            if (currentUserId == null) {
                return ApiResponse.error("无法获取当前用户信息");
            }
            List<Notification> notifications = notificationService.getNotificationsByUserId(currentUserId);
            return ApiResponse.success(notifications, "获取通知列表成功");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("获取通知列表失败: " + e.getMessage());
        }
    }
    
    /**
     * 分页获取当前用户的通知列表
     */
    @GetMapping("/my-notifications/page")
    @Operation(summary = "分页获取我的通知", description = "分页获取当前登录用户的通知")
    public ApiResponse<Page<Notification>> getMyNotificationsPage(
            @Parameter(description = "页码，从0开始") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "每页大小") @RequestParam(defaultValue = "20") int size) {
        try {
            Long currentUserId = getCurrentUserUtils.getCurrentUser().getId();
            if (currentUserId == null) {
                return ApiResponse.error("无法获取当前用户信息");
            }
            Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdTime"));
            Page<Notification> notifications = notificationService.getNotificationsByUserId(currentUserId, pageable);
            return ApiResponse.success(notifications, "获取通知列表成功");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("获取通知列表失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取未读通知数量
     */
    @GetMapping("/my-notifications/unread-count")
    @Operation(summary = "获取未读通知数量", description = "获取当前用户的未读通知数量")
    public ApiResponse<Long> getUnreadCount() {
        try {
            Long currentUserId = getCurrentUserUtils.getCurrentUser().getId();
            if (currentUserId == null) {
                return ApiResponse.error("无法获取当前用户信息");
            }
            Long count = notificationService.getUnreadCount(currentUserId);
            return ApiResponse.success(count, "获取未读数量成功");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("获取未读数量失败: " + e.getMessage());
        }
    }
    
    /**
     * 标记通知为已读
     */
    @PutMapping("/{id}/read")
    @Operation(summary = "标记通知为已读", description = "标记指定ID的通知为已读")
    public ApiResponse<Notification> markAsRead(
            @Parameter(description = "通知ID") @PathVariable Long id) {
        try {
            Notification notification = notificationService.markAsRead(id);
            return ApiResponse.success(notification, "标记已读成功");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("标记已读失败: " + e.getMessage());
        }
    }
    
    /**
     * 标记所有通知为已读
     */
    @PutMapping("/mark-all-read")
    @Operation(summary = "标记所有通知为已读", description = "标记当前用户的所有通知为已读")
    public ApiResponse<Void> markAllAsRead() {
        try {
            Long currentUserId = getCurrentUserUtils.getCurrentUser().getId();
            if (currentUserId == null) {
                return ApiResponse.error("无法获取当前用户信息");
            }
            notificationService.markAllAsRead(currentUserId);
            return ApiResponse.success(null, "全部标记已读成功");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("标记已读失败: " + e.getMessage());
        }
    }
    
    /**
     * 删除通知
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除通知", description = "删除指定ID的通知（逻辑删除）")
    public ApiResponse<Void> deleteNotification(
            @Parameter(description = "通知ID") @PathVariable Long id) {
        try {
            notificationService.deleteNotification(id);
            return ApiResponse.success(null, "删除通知成功");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("删除通知失败: " + e.getMessage());
        }
    }
}
