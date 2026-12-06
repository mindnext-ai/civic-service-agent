package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 退役军人信息实体类
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("veteran")
public class Veteran {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    // ========== 基本信息 ==========
    @TableField("name")
    private String name;

    @TableField("gender")
    private String gender;

    @TableField("birth_date")
    private String birthDate;

    @TableField("age")
    private Integer age;

    @TableField("id_card")
    private String idCard;

    @TableField("ethnicity")
    private String ethnicity;

    @TableField("political_status")
    private String politicalStatus;

    @TableField("marital_status")
    private String maritalStatus;

    @TableField("education")
    private String education;

    @TableField("health_status")
    private String healthStatus;

    // ========== 服役信息 ==========
    @TableField("enlistment_date")
    private String enlistmentDate;

    @TableField("retirement_date")
    private String retirementDate;

    @TableField("service_years")
    private Integer serviceYears;

    @TableField("service_type")
    private String serviceType;

    @TableField("military_branch")
    private String militaryBranch;

    @TableField("military_type")
    private String militaryType;

    @TableField("rank")
    private String rank;

    @TableField("rank_level")
    private Integer rankLevel;

    @TableField("service_unit")
    private String serviceUnit;

    @TableField("settlement_type")
    private String settlementType;

    @TableField("has_merit")
    private Boolean hasMerit;

    @TableField("merit_detail")
    private String meritDetail;

    // ========== 联系方式 ==========
    @TableField("phone")
    private String phone;

    @TableField("address")
    private String address;

    @TableField("emergency_contact")
    private String emergencyContact;

    @TableField("emergency_phone")
    private String emergencyPhone;

    @TableField("emergency_relation")
    private String emergencyRelation;

    // ========== 就业情况 ==========
    @TableField("employment_status")
    private String employmentStatus;

    @TableField("employer")
    private String employer;

    @TableField("position")
    private String position;

    @TableField("income")
    private BigDecimal income;

    // ========== 其他信息 ==========
    @TableField("avatar")
    private String avatar;

    @TableField("status")
    private String status;

    @TableField("remarks")
    private String remarks;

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

    /**
     * 村庄ID
     */
    @TableField("village_id")
    private Long villageId;
}

