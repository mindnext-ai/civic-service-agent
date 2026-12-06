package com.zzys.service.impl;

import com.zzys.entity.Notification;
import com.zzys.repository.NotificationRepository;
import com.zzys.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 通知服务实现类
 */
@Service
public class NotificationServiceImpl implements NotificationService {
    
    @Autowired
    private NotificationRepository notificationRepository;
    
    @Override
    @Transactional
    public Notification createNotification(Notification notification) {
        if (notification.getCreatedTime() == null) {
            notification.setCreatedTime(LocalDateTime.now());
        }
        if (notification.getIsRead() == null) {
            notification.setIsRead(false);
        }
        return notificationRepository.save(notification);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Notification> getNotificationsByUserId(Long userId) {
        return notificationRepository.findByUserIdAndIsDeletedFalseOrderByCreatedTimeDesc(userId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<Notification> getNotificationsByUserId(Long userId, Pageable pageable) {
        return notificationRepository.findByUserIdAndIsDeletedFalseOrderByCreatedTimeDesc(userId, pageable);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Long getUnreadCount(Long userId) {
        return notificationRepository.countUnreadByUserId(userId);
    }
    
    @Override
    @Transactional
    public Notification markAsRead(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
            .orElseThrow(() -> new RuntimeException("通知不存在"));
        notification.setIsRead(true);
        notification.setReadTime(LocalDateTime.now());
        return notificationRepository.save(notification);
    }
    
    @Override
    @Transactional
    public void markAllAsRead(Long userId) {
        List<Notification> notifications = notificationRepository.findByUserIdAndIsReadAndIsDeletedFalseOrderByCreatedTimeDesc(userId, false);
        LocalDateTime now = LocalDateTime.now();
        for (Notification notification : notifications) {
            notification.setIsRead(true);
            notification.setReadTime(now);
        }
        notificationRepository.saveAll(notifications);
    }
    
    @Override
    @Transactional
    public void deleteNotification(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
            .orElseThrow(() -> new RuntimeException("通知不存在"));
        notification.setIsDeleted(true);
        notificationRepository.save(notification);
    }
    
    @Override
    @Transactional
    public Notification createTaskNotification(Long userId, Long taskId, String taskTitle) {
        Notification notification = new Notification();
        notification.setUserId(userId);
        notification.setTitle("新任务通知");
        notification.setMessage(String.format("您有一个新的待办任务：\"%s\"，请及时处理。", taskTitle));
        notification.setType("task");
        notification.setRelatedId(taskId);
        notification.setIsRead(false);
        return createNotification(notification);
    }
}
