package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 孤寡老人信息实体类
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("elderly")
public class Elderly {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("name")
    private String name;

    @TableField("gender")
    private String gender;

    @TableField("age")
    private Integer age;

    @TableField("birthdate")
    private String birthdate;

    @TableField("id_number")
    private String idNumber;

    @TableField("registered_address")
    private String registeredAddress;

    @TableField("address")
    private String address;

    @TableField("phone")
    private String phone;

    @TableField("photo")
    private String photo;

    @TableField("self_care")
    private String selfCare;

    @TableField("health_status")
    private String healthStatus;

    @TableField("chronic_diseases")
    private String chronicDiseases;

    @TableField("medications")
    private String medications;

    @TableField("medical_insurance")
    private String medicalInsurance;

    @TableField("medical_insurance_number")
    private String medicalInsuranceNumber;

    @TableField("emergency_contact")
    private String emergencyContact;

    @TableField("emergency_phone")
    private String emergencyPhone;

    @TableField("attention_level")
    private String attentionLevel;

    @TableField("attention_reason")
    private String attentionReason;

    @TableField("support_person")
    private String supportPerson;

    @TableField("support_person_phone")
    private String supportPersonPhone;

    @TableField("subsidy_type")
    private String subsidyType;

    @TableField("subsidy_amount")
    private BigDecimal subsidyAmount;

    @TableField("remarks")
    private String remarks;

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
