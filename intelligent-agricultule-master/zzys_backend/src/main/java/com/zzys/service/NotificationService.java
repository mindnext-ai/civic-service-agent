package com.zzys.service;

import com.zzys.entity.Notification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 通知服务接口
 */
public interface NotificationService {
    
    /**
     * 创建通知
     */
    Notification createNotification(Notification notification);
    
    /**
     * 根据用户ID获取通知列表
     */
    List<Notification> getNotificationsByUserId(Long userId);
    
    /**
     * 分页获取用户的通知列表
     */
    Page<Notification> getNotificationsByUserId(Long userId, Pageable pageable);
    
    /**
     * 获取未读通知数量
     */
    Long getUnreadCount(Long userId);
    
    /**
     * 标记通知为已读
     */
    Notification markAsRead(Long notificationId);
    
    /**
     * 标记所有通知为已读
     */
    void markAllAsRead(Long userId);
    
    /**
     * 删除通知
     */
    void deleteNotification(Long notificationId);
    
    /**
     * 创建任务通知
     */
    Notification createTaskNotification(Long userId, Long taskId, String taskTitle);
}
