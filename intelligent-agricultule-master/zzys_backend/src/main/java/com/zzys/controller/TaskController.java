package com.zzys.controller;

import com.zzys.common.dto.ApiResponse;
import com.zzys.entity.Task;
import com.zzys.service.TaskService;
import com.zzys.utils.GetCurrentUserUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 待办事项控制器
 */
@RestController
@RequestMapping("/api/tasks")
@Tag(name = "待办事项管理", description = "待办事项的增删改查、任务分配等操作")
public class TaskController {

    @Autowired
    private TaskService taskService;
    
    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;

    /**
     * 创建任务
     */
    @PostMapping
    @Operation(summary = "创建任务", description = "创建新的待办任务")
    public ApiResponse<Task> createTask(@Valid @RequestBody Task task) {
        try {
            Task createdTask = taskService.createTask(task);
            return ApiResponse.success(createdTask, "创建任务成功");
        } catch (Exception e) {
            return ApiResponse.error("创建任务失败: " + e.getMessage());
        }
    }

    /**
     * 根据ID获取任务详情
     */
    @GetMapping("/{id}")
    @Operation(summary = "获取任务详情", description = "根据ID获取任务详细信息")
    public ApiResponse<Task> getTaskById(
            @Parameter(description = "任务ID") @PathVariable Long id) {
        try {
            Task task = taskService.getTaskById(id);
            return ApiResponse.success(task, "获取任务详情成功");
        } catch (Exception e) {
            return ApiResponse.error("获取任务详情失败: " + e.getMessage());
        }
    }

    /**
     * 更新任务
     */
    @PutMapping("/{id}")
    @Operation(summary = "更新任务", description = "更新指定ID的任务信息")
    public ApiResponse<Task> updateTask(
            @Parameter(description = "任务ID") @PathVariable Long id,
            @Valid @RequestBody Task task) {
        try {
            Task updatedTask = taskService.updateTask(id, task);
            return ApiResponse.success(updatedTask, "更新任务成功");
        } catch (Exception e) {
            return ApiResponse.error("更新任务失败: " + e.getMessage());
        }
    }

    /**
     * 删除任务
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除任务", description = "删除指定ID的任务（逻辑删除）")
    public ApiResponse<Void> deleteTask(
            @Parameter(description = "任务ID") @PathVariable Long id) {
        try {
            taskService.deleteTask(id);
            return ApiResponse.success(null, "删除任务成功");
        } catch (Exception e) {
            return ApiResponse.error("删除任务失败: " + e.getMessage());
        }
    }

    /**
     * 获取当前用户的任务列表
     */
    @GetMapping("/my-tasks")
    @Operation(summary = "获取我的任务", description = "获取当前登录用户接收的所有任务")
    public ApiResponse<List<Task>> getMyTasks(
            @Parameter(description = "任务状态") @RequestParam(required = false) String status,
            @Parameter(description = "任务类型") @RequestParam(required = false) String type,
            @Parameter(description = "搜索关键词") @RequestParam(required = false) String keyword) {
        try {
            Long currentUserId = getCurrentUserUtils.getCurrentUser().getId();
            if (currentUserId == null) {
                return ApiResponse.error("无法获取当前用户信息");
            }
            
            List<Task> tasks;
            
            if (status != null && !status.isEmpty()) {
                tasks = taskService.getTasksByAssigneeIdAndStatus(currentUserId, status);
            } else {
                // 默认只获取未完成和处理中的任务（不包括completed和cancelled）
                List<Task> allTasks = taskService.getTasksByAssigneeId(currentUserId);
                tasks = allTasks.stream()
                        .filter(task -> !"completed".equals(task.getStatus()) && 
                                       !"cancelled".equals(task.getStatus()))
                        .toList();
            }
            
            // 确保返回列表不为null
            if (tasks == null) {
                tasks = new java.util.ArrayList<>();
            }
            
            // 按类型筛选
            if (type != null && !type.isEmpty() && !"all".equals(type)) {
                tasks = tasks.stream()
                        .filter(task -> type.equals(task.getType()))
                        .toList();
            }
            
            // 按关键词搜索
            if (keyword != null && !keyword.isEmpty()) {
                List<Task> searchedTasks = taskService.searchTasks(keyword, currentUserId);
                // 如果之前已经按类型筛选，需要再次筛选
                if (type != null && !type.isEmpty() && !"all".equals(type)) {
                    tasks = searchedTasks.stream()
                            .filter(task -> type.equals(task.getType()))
                            .toList();
                } else {
                    tasks = searchedTasks;
                }
            }
            
            // 确保最终返回的列表不为null
            if (tasks == null) {
                tasks = new java.util.ArrayList<>();
            }
            
            return ApiResponse.success(tasks, "获取任务列表成功");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("获取任务列表失败: " + e.getMessage());
        }
    }

    /**
     * 分页获取当前用户的任务列表
     */
    @GetMapping("/my-tasks/page")
    @Operation(summary = "分页获取我的任务", description = "分页获取当前登录用户接收的任务")
    public ApiResponse<Page<Task>> getMyTasksPage(
            @Parameter(description = "页码，从0开始") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "每页大小") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "排序字段") @RequestParam(defaultValue = "deadline") String sortBy,
            @Parameter(description = "排序方向") @RequestParam(defaultValue = "ASC") String sortDir,
            @Parameter(description = "任务状态") @RequestParam(required = false) String status,
            @Parameter(description = "任务类型") @RequestParam(required = false) String type,
            @Parameter(description = "搜索关键词") @RequestParam(required = false) String keyword) {
        try {
            Long currentUserId = getCurrentUserUtils.getCurrentUser().getId();
            Sort sort = sortDir.equalsIgnoreCase("DESC") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
            Pageable pageable = PageRequest.of(page, size, sort);
            
            Page<Task> tasks;
            if (status != null && !status.isEmpty()) {
                List<Task> taskList = taskService.getTasksByAssigneeIdAndStatus(currentUserId, status);
                // 手动实现分页
                int start = (int) pageable.getOffset();
                int end = Math.min((start + pageable.getPageSize()), taskList.size());
                List<Task> pagedTasks = start < taskList.size() 
                    ? taskList.subList(start, Math.min(end, taskList.size()))
                    : java.util.Collections.emptyList();
                tasks = new PageImpl<>(pagedTasks, pageable, taskList.size());
            } else {
                tasks = taskService.getTasksByAssigneeId(currentUserId, pageable);
            }
            
            return ApiResponse.success(tasks, "获取任务列表成功");
        } catch (Exception e) {
            return ApiResponse.error("获取任务列表失败: " + e.getMessage());
        }
    }

    /**
     * 获取任务统计信息
     */
    @GetMapping("/my-tasks/statistics")
    @Operation(summary = "获取任务统计", description = "获取当前用户的任务统计信息")
    public ApiResponse<TaskService.TaskStatistics> getTaskStatistics() {
        try {
            Long currentUserId = getCurrentUserUtils.getCurrentUser().getId();
            TaskService.TaskStatistics statistics = taskService.getTaskStatistics(currentUserId);
            return ApiResponse.success(statistics, "获取统计信息成功");
        } catch (Exception e) {
            return ApiResponse.error("获取统计信息失败: " + e.getMessage());
        }
    }

    /**
     * 发布任务给指定用户
     */
    @PostMapping("/{taskId}/assign/{userId}")
    @Operation(summary = "分配任务", description = "将任务分配给指定用户")
    public ApiResponse<Task> assignTaskToUser(
            @Parameter(description = "任务ID") @PathVariable Long taskId,
            @Parameter(description = "用户ID") @PathVariable Long userId) {
        try {
            Task task = taskService.assignTaskToUser(taskId, userId);
            return ApiResponse.success(task, "分配任务成功");
        } catch (Exception e) {
            return ApiResponse.error("分配任务失败: " + e.getMessage());
        }
    }

    /**
     * 完成任务
     */
    @PostMapping("/{id}/complete")
    @Operation(summary = "完成任务", description = "标记任务为已完成")
    public ApiResponse<Task> completeTask(
            @Parameter(description = "任务ID") @PathVariable Long id,
            @RequestBody(required = false) TaskCompletionRequest request) {
        try {
            String completionNotes = request != null ? request.getCompletionNotes() : null;
            Task task = taskService.completeTask(id, completionNotes);
            return ApiResponse.success(task, "完成任务成功");
        } catch (Exception e) {
            return ApiResponse.error("完成任务失败: " + e.getMessage());
        }
    }

    /**
     * 取消任务
     */
    @PostMapping("/{id}/cancel")
    @Operation(summary = "取消任务", description = "取消任务")
    public ApiResponse<Task> cancelTask(
            @Parameter(description = "任务ID") @PathVariable Long id) {
        try {
            Task task = taskService.cancelTask(id);
            return ApiResponse.success(task, "取消任务成功");
        } catch (Exception e) {
            return ApiResponse.error("取消任务失败: " + e.getMessage());
        }
    }

    /**
     * 获取逾期任务
     */
    @GetMapping("/my-tasks/overdue")
    @Operation(summary = "获取逾期任务", description = "获取当前用户的逾期任务列表")
    public ApiResponse<List<Task>> getOverdueTasks() {
        try {
            Long currentUserId = getCurrentUserUtils.getCurrentUser().getId();
            List<Task> tasks = taskService.getOverdueTasks(currentUserId);
            return ApiResponse.success(tasks, "获取逾期任务成功");
        } catch (Exception e) {
            return ApiResponse.error("获取逾期任务失败: " + e.getMessage());
        }
    }

    /**
     * 获取今日到期任务
     */
    @GetMapping("/my-tasks/today")
    @Operation(summary = "获取今日到期任务", description = "获取当前用户今日到期的任务列表")
    public ApiResponse<List<Task>> getTodayTasks() {
        try {
            Long currentUserId = getCurrentUserUtils.getCurrentUser().getId();
            List<Task> tasks = taskService.getTodayTasks(currentUserId);
            return ApiResponse.success(tasks, "获取今日到期任务成功");
        } catch (Exception e) {
            return ApiResponse.error("获取今日到期任务失败: " + e.getMessage());
        }
    }

    /**
     * 获取紧急任务
     */
    @GetMapping("/my-tasks/urgent")
    @Operation(summary = "获取紧急任务", description = "获取当前用户的紧急任务列表")
    public ApiResponse<List<Task>> getUrgentTasks() {
        try {
            Long currentUserId = getCurrentUserUtils.getCurrentUser().getId();
            List<Task> tasks = taskService.getUrgentTasks(currentUserId);
            return ApiResponse.success(tasks, "获取紧急任务成功");
        } catch (Exception e) {
            return ApiResponse.error("获取紧急任务失败: " + e.getMessage());
        }
    }

    /**
     * 搜索任务
     */
    @GetMapping("/my-tasks/search")
    @Operation(summary = "搜索任务", description = "根据关键词搜索当前用户的任务")
    public ApiResponse<List<Task>> searchTasks(
            @Parameter(description = "搜索关键词") @RequestParam String keyword) {
        try {
            Long currentUserId = getCurrentUserUtils.getCurrentUser().getId();
            List<Task> tasks = taskService.searchTasks(keyword, currentUserId);
            return ApiResponse.success(tasks, "搜索任务成功");
        } catch (Exception e) {
            return ApiResponse.error("搜索任务失败: " + e.getMessage());
        }
    }

    /**
     * 获取我创建的任务
     */
    @GetMapping("/created-by-me")
    @Operation(summary = "获取我创建的任务", description = "获取当前用户创建的所有任务")
    public ApiResponse<List<Task>> getTasksCreatedByMe() {
        try {
            Long currentUserId = getCurrentUserUtils.getCurrentUser().getId();
            List<Task> tasks = taskService.getTasksByCreatorId(currentUserId);
            return ApiResponse.success(tasks, "获取创建的任务列表成功");
        } catch (Exception e) {
            return ApiResponse.error("获取创建的任务列表失败: " + e.getMessage());
        }
    }

    /**
     * 完成任务请求DTO
     */
    public static class TaskCompletionRequest {
        private String completionNotes;

        public String getCompletionNotes() {
            return completionNotes;
        }

        public void setCompletionNotes(String completionNotes) {
            this.completionNotes = completionNotes;
        }
    }
}

