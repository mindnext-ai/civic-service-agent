package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 党员组织活动实体类
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("party_activity")
public class PartyActivity {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    // ========== 基本信息 ==========
    @TableField("title")
    private String title;

    @TableField("category")
    private String category;

    @TableField("description")
    private String description;

    // ========== 时间地点 ==========
    @TableField("start_date")
    private String startDate;

    @TableField("start_time")
    private String startTime;

    @TableField("end_time")
    private String endTime;

    @TableField("location")
    private String location;

    // ========== 组织信息 ==========
    @TableField("organizer")
    private String organizer;

    @TableField("organizer_phone")
    private String organizerPhone;

    @TableField("total_members")
    private Integer totalMembers;

    // ========== 活动状态 ==========
    @TableField("status")
    private String status;

    @TableField("publish_date")
    private String publishDate;

    @TableField("complete_date")
    private String completeDate;

    @TableField("cancel_date")
    private String cancelDate;

    @TableField("cancel_reason")
    private String cancelReason;

    // ========== 活动结果 ==========
    @TableField("attendees")
    private Integer attendees;

    @TableField("attendance_rate")
    private BigDecimal attendanceRate;

    @TableField("summary")
    private String summary;

    @TableField("photos")
    private String photos;

    // ========== 其他信息 ==========
    @TableField("remarks")
    private String remarks;

    // ========== 系统字段 ==========
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField(value = "create_by", fill = FieldFill.INSERT)
    private String createBy;

    @TableField(value = "update_by", fill = FieldFill.INSERT_UPDATE)
    private String updateBy;

    @TableField("deleted")
    @TableLogic
    private Integer deleted;
}

