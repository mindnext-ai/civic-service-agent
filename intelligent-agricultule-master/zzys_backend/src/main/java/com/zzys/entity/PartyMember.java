package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 党员信息实体类
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("party_member")
public class PartyMember {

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

    @TableField("education")
    private String education;

    @TableField("political_status")
    private String politicalStatus;

    // ========== 入党信息 ==========
    @TableField("join_date")
    private String joinDate;

    @TableField("party_age")
    private Integer partyAge;

    @TableField("formal_date")
    private String formalDate;

    @TableField("join_type")
    private String joinType;

    // ========== 组织信息 ==========
    @TableField("branch")
    private String branch;

    @TableField("position")
    private String position;

    @TableField("party_group")
    private String partyGroup;

    // ========== 联系方式 ==========
    @TableField("phone")
    private String phone;

    @TableField("address")
    private String address;

    @TableField("registered_address")
    private String registeredAddress;

    @TableField("emergency_contact")
    private String emergencyContact;

    @TableField("emergency_phone")
    private String emergencyPhone;

    // ========== 工作信息 ==========
    @TableField("work_unit")
    private String workUnit;

    @TableField("work_position")
    private String workPosition;

    @TableField("work_status")
    private String workStatus;

    // ========== 其他信息 ==========
    @TableField("status")
    private String status;

    @TableField("transfer_date")
    private String transferDate;

    @TableField("transfer_reason")
    private String transferReason;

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

    /**
     * 村庄ID
     */
    @TableField("village_id")
    private Long villageId;
}

