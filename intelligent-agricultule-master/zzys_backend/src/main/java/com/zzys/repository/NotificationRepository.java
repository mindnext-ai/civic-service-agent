package com.zzys.repository;

import com.zzys.entity.Notification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 通知数据访问层
 */
@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    
    /**
     * 根据用户ID查询通知列表
     */
    List<Notification> findByUserIdAndIsDeletedFalseOrderByCreatedTimeDesc(Long userId);
    
    /**
     * 根据用户ID分页查询通知列表
     */
    Page<Notification> findByUserIdAndIsDeletedFalseOrderByCreatedTimeDesc(Long userId, Pageable pageable);
    
    /**
     * 根据用户ID和已读状态查询通知
     */
    List<Notification> findByUserIdAndIsReadAndIsDeletedFalseOrderByCreatedTimeDesc(Long userId, Boolean isRead);
    
    /**
     * 统计用户的未读通知数量
     */
    @Query("SELECT COUNT(n) FROM Notification n WHERE n.userId = :userId AND n.isRead = false AND n.isDeleted = false")
    Long countUnreadByUserId(@Param("userId") Long userId);
    
    /**
     * 标记用户的所有通知为已读
     */
    @Query("UPDATE Notification n SET n.isRead = true, n.readTime = CURRENT_TIMESTAMP WHERE n.userId = :userId AND n.isRead = false AND n.isDeleted = false")
    void markAllAsReadByUserId(@Param("userId") Long userId);
}
