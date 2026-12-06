package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
@TableName("job_post")
public class JobPost {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    // ========== 岗位基本信息 ==========
    private String title;
    private String salary;
    private String jobType;
    private String experience;
    private String education;
    
    // ========== 公司信息 ==========
    private String company;
    private String companyLogo;
    private String industry;
    private String companySize;
    private String location;
    
    // ========== 职位详情 ==========
    private String description;
    private String responsibilities; // JSON格式
    private String requirements; // JSON格式
    private String benefits; // JSON格式
    
    // ========== 联系方式 ==========
    private String contactPerson;
    private String contactPhone;
    private String contactEmail;
    
    // ========== 其他信息 ==========
    private String remarks;
    private String publishDate;
    private String status;
    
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

