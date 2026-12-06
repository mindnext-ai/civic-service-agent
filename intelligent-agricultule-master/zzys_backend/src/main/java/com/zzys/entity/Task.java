package com.zzys.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import org.hibernate.annotations.Comment;

import java.time.LocalDateTime;

/**
 * 待办事项实体类
 */
@Entity
@Table(name = "sys_tasks", indexes = {
    @Index(name = "idx_assignee_id", columnList = "assignee_id"),
    @Index(name = "idx_creator_id", columnList = "creator_id"),
    @Index(name = "idx_status", columnList = "status"),
    @Index(name = "idx_type", columnList = "type"),
    @Index(name = "idx_deadline", columnList = "deadline")
})
@Comment("待办事项表")
public class Task extends BaseEntity {

    @Column(name = "title", nullable = false, length = 200)
    @Comment("任务标题")
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    @Comment("任务描述")
    private String description;

    @Column(name = "type", length = 50)
    @Comment("任务类型：approval(审批事项)、meeting(会议安排)、visit(走访任务)、report(报表填报)、other(其他事项)")
    private String type;

    @Column(name = "priority", length = 20)
    @Comment("优先级：high(高)、medium(中)、low(低)")
    private String priority;

    @Column(name = "status", length = 20)
    @Comment("状态：pending(待处理)、processing(处理中)、completed(已完成)、cancelled(已取消)")
    private String status = "pending";

    @Column(name = "creator_id", nullable = false)
    @Comment("创建人ID")
    private Long creatorId;

    @Column(name = "assignee_id", nullable = false)
    @Comment("分配给的用户ID")
    private Long assigneeId;

    @Column(name = "source", length = 100)
    @Comment("任务来源")
    private String source;

    @Column(name = "deadline")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Comment("截止时间")
    private LocalDateTime deadline;

    @Column(name = "requirements", columnDefinition = "TEXT")
    @Comment("办理要求")
    private String requirements;

    @Column(name = "completed_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Comment("完成时间")
    private LocalDateTime completedTime;

    @Column(name = "completion_notes", columnDefinition = "TEXT")
    @Comment("完成说明")
    private String completionNotes;

    // 附件列表（JSON格式存储）
    @Column(name = "attachments", columnDefinition = "TEXT")
    @Comment("附件列表（JSON格式）")
    private String attachments;

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getCreatorId() {
        return creatorId;
    }

    public void setCreatorId(Long creatorId) {
        this.creatorId = creatorId;
    }

    public Long getAssigneeId() {
        return assigneeId;
    }

    public void setAssigneeId(Long assigneeId) {
        this.assigneeId = assigneeId;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public LocalDateTime getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDateTime deadline) {
        this.deadline = deadline;
    }

    public String getRequirements() {
        return requirements;
    }

    public void setRequirements(String requirements) {
        this.requirements = requirements;
    }

    public LocalDateTime getCompletedTime() {
        return completedTime;
    }

    public void setCompletedTime(LocalDateTime completedTime) {
        this.completedTime = completedTime;
    }

    public String getCompletionNotes() {
        return completionNotes;
    }

    public void setCompletionNotes(String completionNotes) {
        this.completionNotes = completionNotes;
    }

    public String getAttachments() {
        return attachments;
    }

    public void setAttachments(String attachments) {
        this.attachments = attachments;
    }

    // 任务类型枚举
    public enum TaskType {
        APPROVAL("审批事项"),
        MEETING("会议安排"),
        VISIT("走访任务"),
        REPORT("报表填报"),
        OTHER("其他事项");

        private final String description;

        TaskType(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    // 优先级枚举
    public enum Priority {
        HIGH("高"),
        MEDIUM("中"),
        LOW("低");

        private final String description;

        Priority(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    // 任务状态枚举
    public enum TaskStatus {
        PENDING("待处理"),
        PROCESSING("处理中"),
        COMPLETED("已完成"),
        CANCELLED("已取消");

        private final String description;

        TaskStatus(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }
}

