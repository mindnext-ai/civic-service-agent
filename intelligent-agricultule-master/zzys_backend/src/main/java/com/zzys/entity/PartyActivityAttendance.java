package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 活动考勤实体类
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("party_activity_attendance")
public class PartyActivityAttendance {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    // ========== 关联信息 ==========
    @TableField("activity_id")
    private Long activityId;

    @TableField("member_id")
    private Long memberId;

    // ========== 考勤信息 ==========
    @TableField("member_name")
    private String memberName;

    @TableField("member_branch")
    private String memberBranch;

    @TableField("attendance_status")
    private String attendanceStatus;

    @TableField("attendance_time")
    private LocalDateTime attendanceTime;

    @TableField("leave_reason")
    private String leaveReason;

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

