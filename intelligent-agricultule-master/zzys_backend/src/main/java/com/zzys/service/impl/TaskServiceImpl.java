package com.zzys.service.impl;

import com.zzys.entity.Task;
import com.zzys.repository.TaskRepository;
import com.zzys.service.TaskService;
import com.zzys.service.NotificationService;
import com.zzys.utils.GetCurrentUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 待办事项服务实现类
 */
@Service
@Transactional
public class TaskServiceImpl implements TaskService {
    
    @Autowired
    private TaskRepository taskRepository;
    
    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;
    
    @Autowired(required = false)
    private NotificationService notificationService;
    
    @Override
    public Task createTask(Task task) {
        // 设置创建人
        Long currentUserId = getCurrentUserUtils.getCurrentUserId();
        if (currentUserId != null) {
            task.setCreatorId(currentUserId);
            if (task.getCreatedBy() == null) {
                task.setCreatedBy(getCurrentUserUtils.getCurrentUsername());
            }
        }
        
        // 设置默认状态
        if (task.getStatus() == null) {
            task.setStatus("pending");
        }
        
        Task savedTask = taskRepository.save(task);
        
        // 创建任务后，自动发送通知给被分配的用户
        if (notificationService != null && task.getAssigneeId() != null) {
            try {
                notificationService.createTaskNotification(
                    task.getAssigneeId(), 
                    savedTask.getId(), 
                    task.getTitle()
                );
            } catch (Exception e) {
                // 通知创建失败不影响任务创建，只记录日志
                System.err.println("创建任务通知失败: " + e.getMessage());
            }
        }
        
        return savedTask;
    }
    
    @Override
    @Transactional(readOnly = true)
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("任务不存在"));
    }
    
    @Override
    public Task updateTask(Long id, Task task) {
        Task existingTask = getTaskById(id);
        
        // 更新字段
        if (task.getTitle() != null) {
            existingTask.setTitle(task.getTitle());
        }
        if (task.getDescription() != null) {
            existingTask.setDescription(task.getDescription());
        }
        if (task.getType() != null) {
            existingTask.setType(task.getType());
        }
        if (task.getPriority() != null) {
            existingTask.setPriority(task.getPriority());
        }
        if (task.getStatus() != null) {
            existingTask.setStatus(task.getStatus());
        }
        if (task.getSource() != null) {
            existingTask.setSource(task.getSource());
        }
        if (task.getDeadline() != null) {
            existingTask.setDeadline(task.getDeadline());
        }
        if (task.getRequirements() != null) {
            existingTask.setRequirements(task.getRequirements());
        }
        if (task.getAttachments() != null) {
            existingTask.setAttachments(task.getAttachments());
        }
        if (task.getAssigneeId() != null) {
            existingTask.setAssigneeId(task.getAssigneeId());
        }
        
        // 更新时间和更新人
        Long currentUserId = getCurrentUserUtils.getCurrentUserId();
        if (currentUserId != null) {
            existingTask.setUpdatedBy(getCurrentUserUtils.getCurrentUsername());
        }
        
        return taskRepository.save(existingTask);
    }
    
    @Override
    public void deleteTask(Long id) {
        Task task = getTaskById(id);
        task.setIsDeleted(true);
        task.setUpdatedBy(getCurrentUserUtils.getCurrentUsername());
        taskRepository.save(task);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Task> getTasksByAssigneeId(Long assigneeId) {
        List<Task> tasks = taskRepository.findByAssigneeIdAndIsDeletedFalse(assigneeId);
        return tasks != null ? tasks : new java.util.ArrayList<>();
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<Task> getTasksByAssigneeId(Long assigneeId, Pageable pageable) {
        return taskRepository.findByAssigneeIdAndIsDeletedFalse(assigneeId, pageable);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Task> getTasksByAssigneeIdAndStatus(Long assigneeId, String status) {
        List<Task> tasks = taskRepository.findByAssigneeIdAndStatusAndIsDeletedFalse(assigneeId, status);
        return tasks != null ? tasks : new java.util.ArrayList<>();
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Task> getTasksByCreatorId(Long creatorId) {
        return taskRepository.findByCreatorIdAndIsDeletedFalse(creatorId);
    }
    
    @Override
    public Task assignTaskToUser(Long taskId, Long userId) {
        Task task = getTaskById(taskId);
        task.setAssigneeId(userId);
        task.setUpdatedBy(getCurrentUserUtils.getCurrentUsername());
        return taskRepository.save(task);
    }
    
    @Override
    public Task completeTask(Long id, String completionNotes) {
        Task task = getTaskById(id);
        task.setStatus("completed");
        task.setCompletedTime(LocalDateTime.now());
        if (completionNotes != null) {
            task.setCompletionNotes(completionNotes);
        }
        task.setUpdatedBy(getCurrentUserUtils.getCurrentUsername());
        return taskRepository.save(task);
    }
    
    @Override
    public Task cancelTask(Long id) {
        Task task = getTaskById(id);
        task.setStatus("cancelled");
        task.setUpdatedBy(getCurrentUserUtils.getCurrentUsername());
        return taskRepository.save(task);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Task> getOverdueTasks(Long assigneeId) {
        LocalDateTime now = LocalDateTime.now();
        if (assigneeId != null) {
            return taskRepository.findOverdueTasksByAssignee(assigneeId, now);
        }
        return taskRepository.findOverdueTasks(now);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Task> getTodayTasks(Long assigneeId) {
        LocalDateTime today = LocalDateTime.now();
        return taskRepository.findTodayTasksByAssignee(assigneeId, today);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Task> getUrgentTasks(Long assigneeId) {
        return taskRepository.findUrgentTasksByAssignee(assigneeId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Task> searchTasks(String keyword, Long assigneeId) {
        if (assigneeId != null) {
            return taskRepository.findByAssigneeIdAndKeyword(assigneeId, keyword);
        }
        return taskRepository.findByKeyword(keyword);
    }
    
    @Override
    @Transactional(readOnly = true)
    public TaskStatistics getTaskStatistics(Long assigneeId) {
        // 统计三个状态：未完成(pending)、处理中(processing)、已完成(completed)
        long pending = taskRepository.countByAssigneeIdAndStatusAndIsDeletedFalse(assigneeId, "pending");
        long processing = taskRepository.countByAssigneeIdAndStatusAndIsDeletedFalse(assigneeId, "processing");
        long completed = taskRepository.countByAssigneeIdAndStatusAndIsDeletedFalse(assigneeId, "completed");
        
        return new TaskStatistics(0, 0, 0, 0, pending, processing, completed);
    }
}

