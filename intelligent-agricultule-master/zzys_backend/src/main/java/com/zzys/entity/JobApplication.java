package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
@TableName("job_application")
public class JobApplication {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    // ========== 关联信息 ==========
    private Long jobPostId;
    private Long veteranId;
    
    // ========== 求职者基本信息 ==========
    private String applicantName;
    private String applicantPhone;
    private String applicantEmail;
    private Integer applicantAge;
    
    // ========== 个人简历 ==========
    private String education;
    private String workExperience;
    private String skills;
    private String selfIntroduction;
    
    // ========== 申请说明 ==========
    private String expectedSalary;
    private String entryTime;
    private String applicationReason;
    
    // ========== 退役军人信息 ==========
    private String serviceType;
    private Integer serviceYears;
    private String militarySkills;
    private String resumeUrl;
    
    // ========== 申请状态 ==========
    private String status;
    private String reviewComment;
    
    // ========== 系统字段 ==========
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
    @TableField("create_by")
    private String createBy;
    @TableField("update_by")
    private String updateBy;
    @TableLogic
    @TableField("deleted")
    private Integer deleted;
}

