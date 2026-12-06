package com.zzys.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import org.hibernate.annotations.Comment;

import java.time.LocalDateTime;

/**
 * 通知实体类
 */
@Entity
@Table(name = "sys_notifications", indexes = {
    @Index(name = "idx_user_id", columnList = "user_id"),
    @Index(name = "idx_read_status", columnList = "is_read"),
    @Index(name = "idx_created_time", columnList = "created_time")
})
@Comment("系统通知表")
public class Notification extends BaseEntity {

    @Column(name = "user_id", nullable = false)
    @Comment("接收通知的用户ID")
    private Long userId;

    @Column(name = "title", nullable = false, length = 200)
    @Comment("通知标题")
    private String title;

    @Column(name = "message", columnDefinition = "TEXT")
    @Comment("通知内容")
    private String message;

    @Column(name = "type", length = 50)
    @Comment("通知类型：task(任务)、system(系统)、approval(审批)、reminder(提醒)")
    private String type;

    @Column(name = "related_id")
    @Comment("关联的业务ID（如任务ID、审批ID等）")
    private Long relatedId;

    @Column(name = "is_read", nullable = false)
    @Comment("是否已读")
    private Boolean isRead = false;

    @Column(name = "read_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Comment("阅读时间")
    private LocalDateTime readTime;

    // Getters and Setters
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getRelatedId() {
        return relatedId;
    }

    public void setRelatedId(Long relatedId) {
        this.relatedId = relatedId;
    }

    public Boolean getIsRead() {
        return isRead;
    }

    public void setIsRead(Boolean isRead) {
        this.isRead = isRead;
    }

    public LocalDateTime getReadTime() {
        return readTime;
    }

    public void setReadTime(LocalDateTime readTime) {
        this.readTime = readTime;
    }
}
