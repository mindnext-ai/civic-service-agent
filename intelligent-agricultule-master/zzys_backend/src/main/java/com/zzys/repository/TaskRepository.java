package com.zzys.repository;

import com.zzys.entity.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 待办事项数据访问层
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
    /**
     * 根据分配给的用户ID查询待办事项
     */
    List<Task> findByAssigneeIdAndIsDeletedFalse(Long assigneeId);
    
    /**
     * 根据分配给的用户ID和状态查询
     */
    List<Task> findByAssigneeIdAndStatusAndIsDeletedFalse(Long assigneeId, String status);
    
    /**
     * 根据创建人ID查询
     */
    List<Task> findByCreatorIdAndIsDeletedFalse(Long creatorId);
    
    /**
     * 根据分配给的用户ID分页查询
     */
    Page<Task> findByAssigneeIdAndIsDeletedFalse(Long assigneeId, Pageable pageable);
    
    /**
     * 根据分配给的用户ID和状态分页查询
     */
    Page<Task> findByAssigneeIdAndStatusAndIsDeletedFalse(Long assigneeId, String status, Pageable pageable);
    
    /**
     * 根据类型查询
     */
    List<Task> findByTypeAndIsDeletedFalse(String type);
    
    /**
     * 根据优先级查询
     */
    List<Task> findByPriorityAndIsDeletedFalse(String priority);
    
    /**
     * 根据截止时间查询（逾期任务）
     */
    @Query("SELECT t FROM Task t WHERE t.deadline < :now AND t.status != 'completed' AND t.status != 'cancelled' AND t.isDeleted = false")
    List<Task> findOverdueTasks(@Param("now") LocalDateTime now);
    
    /**
     * 根据分配给的用户ID查询逾期任务
     */
    @Query("SELECT t FROM Task t WHERE t.assigneeId = :assigneeId AND t.deadline < :now AND t.status != 'completed' AND t.status != 'cancelled' AND t.isDeleted = false")
    List<Task> findOverdueTasksByAssignee(@Param("assigneeId") Long assigneeId, @Param("now") LocalDateTime now);
    
    /**
     * 根据分配给的用户ID查询今日到期任务
     */
    @Query("SELECT t FROM Task t WHERE t.assigneeId = :assigneeId AND DATE(t.deadline) = DATE(:today) AND t.status != 'completed' AND t.status != 'cancelled' AND t.isDeleted = false")
    List<Task> findTodayTasksByAssignee(@Param("assigneeId") Long assigneeId, @Param("today") LocalDateTime today);
    
    /**
     * 根据分配给的用户ID查询紧急任务（高优先级）
     */
    @Query("SELECT t FROM Task t WHERE t.assigneeId = :assigneeId AND t.priority = 'high' AND t.status != 'completed' AND t.status != 'cancelled' AND t.isDeleted = false")
    List<Task> findUrgentTasksByAssignee(@Param("assigneeId") Long assigneeId);
    
    /**
     * 根据标题或描述模糊查询
     */
    @Query("SELECT t FROM Task t WHERE (t.title LIKE %:keyword% OR t.description LIKE %:keyword%) AND t.isDeleted = false")
    List<Task> findByKeyword(@Param("keyword") String keyword);
    
    /**
     * 根据分配给的用户ID和关键词查询
     */
    @Query("SELECT t FROM Task t WHERE t.assigneeId = :assigneeId AND (t.title LIKE %:keyword% OR t.description LIKE %:keyword%) AND t.isDeleted = false")
    List<Task> findByAssigneeIdAndKeyword(@Param("assigneeId") Long assigneeId, @Param("keyword") String keyword);
    
    /**
     * 统计分配给用户的待办事项数量
     */
    long countByAssigneeIdAndIsDeletedFalse(Long assigneeId);
    
    /**
     * 统计分配给用户的状态为待处理的任务数量
     */
    long countByAssigneeIdAndStatusAndIsDeletedFalse(Long assigneeId, String status);
}



