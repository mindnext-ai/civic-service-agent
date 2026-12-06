package com.zzys.service;

import com.zzys.entity.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 待办事项服务接口
 */
public interface TaskService {
    
    /**
     * 创建任务
     */
    Task createTask(Task task);
    
    /**
     * 根据ID获取任务
     */
    Task getTaskById(Long id);
    
    /**
     * 更新任务
     */
    Task updateTask(Long id, Task task);
    
    /**
     * 删除任务
     */
    void deleteTask(Long id);
    
    /**
     * 获取分配给指定用户的所有任务
     */
    List<Task> getTasksByAssigneeId(Long assigneeId);
    
    /**
     * 分页获取分配给指定用户的任务
     */
    Page<Task> getTasksByAssigneeId(Long assigneeId, Pageable pageable);
    
    /**
     * 获取分配给指定用户的状态为指定值的任务
     */
    List<Task> getTasksByAssigneeIdAndStatus(Long assigneeId, String status);
    
    /**
     * 获取创建的所有任务
     */
    List<Task> getTasksByCreatorId(Long creatorId);
    
    /**
     * 发布任务给指定用户
     */
    Task assignTaskToUser(Long taskId, Long userId);
    
    /**
     * 完成任务
     */
    Task completeTask(Long id, String completionNotes);
    
    /**
     * 取消任务
     */
    Task cancelTask(Long id);
    
    /**
     * 获取逾期任务
     */
    List<Task> getOverdueTasks(Long assigneeId);
    
    /**
     * 获取今日到期任务
     */
    List<Task> getTodayTasks(Long assigneeId);
    
    /**
     * 获取紧急任务（高优先级）
     */
    List<Task> getUrgentTasks(Long assigneeId);
    
    /**
     * 搜索任务（按关键词）
     */
    List<Task> searchTasks(String keyword, Long assigneeId);
    
    /**
     * 获取任务统计信息
     */
    TaskStatistics getTaskStatistics(Long assigneeId);
    
    /**
     * 任务统计信息内部类
     */
    class TaskStatistics {
        private long total;
        private long urgent;
        private long today;
        private long overdue;
        private long pending;
        private long processing;
        private long completed;
        
        public TaskStatistics() {}
        
        public TaskStatistics(long total, long urgent, long today, long overdue, long pending, long processing, long completed) {
            this.total = total;
            this.urgent = urgent;
            this.today = today;
            this.overdue = overdue;
            this.pending = pending;
            this.processing = processing;
            this.completed = completed;
        }
        
        // Getters and Setters
        public long getTotal() {
            return total;
        }
        
        public void setTotal(long total) {
            this.total = total;
        }
        
        public long getUrgent() {
            return urgent;
        }
        
        public void setUrgent(long urgent) {
            this.urgent = urgent;
        }
        
        public long getToday() {
            return today;
        }
        
        public void setToday(long today) {
            this.today = today;
        }
        
        public long getOverdue() {
            return overdue;
        }
        
        public void setOverdue(long overdue) {
            this.overdue = overdue;
        }
        
        public long getPending() {
            return pending;
        }
        
        public void setPending(long pending) {
            this.pending = pending;
        }
        
        public long getProcessing() {
            return processing;
        }
        
        public void setProcessing(long processing) {
            this.processing = processing;
        }
        
        public long getCompleted() {
            return completed;
        }
        
        public void setCompleted(long completed) {
            this.completed = completed;
        }
    }
}

