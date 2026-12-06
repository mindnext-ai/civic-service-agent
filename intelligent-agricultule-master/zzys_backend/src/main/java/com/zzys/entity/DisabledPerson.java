package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 残疾人士信息实体类
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("disabled_person")
public class DisabledPerson {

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

    @TableField("disability_type")
    private String disabilityType;

    @TableField("disability_level")
    private String disabilityLevel;

    @TableField("disability_card_number")
    private String disabilityCardNumber;

    @TableField("disability_cause")
    private String disabilityCause;

    @TableField("disability_description")
    private String disabilityDescription;

    @TableField("medical_needs")
    private String medicalNeeds;

    @TableField("assistive_devices")
    private String assistiveDevices;

    @TableField("self_care")
    private String selfCare;

    @TableField("employment_status")
    private String employmentStatus;

    @TableField("employer")
    private String employer;

    @TableField("job_position")
    private String jobPosition;

    @TableField("monthly_income")
    private BigDecimal monthlyIncome;

    @TableField("subsidy_type")
    private String subsidyType;

    @TableField("subsidy_amount")
    private BigDecimal subsidyAmount;

    @TableField("attention_level")
    private String attentionLevel;

    @TableField("attention_reason")
    private String attentionReason;

    @TableField("support_person")
    private String supportPerson;

    @TableField("support_person_phone")
    private String supportPersonPhone;

    @TableField("emergency_contact")
    private String emergencyContact;

    @TableField("emergency_phone")
    private String emergencyPhone;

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
