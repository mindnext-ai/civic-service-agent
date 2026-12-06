package com.zzys.entity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 农民信息实体类
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("farmer")
public class Farmer {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("family_id")
    private Long familyId;

    @TableField("farmer_name")
    private String farmerName;

    @TableField("id_card")
    private String idCard;

    @TableField("gender")
    private String gender;

    @TableField("birth_date")
    private LocalDateTime birthDate;

    @TableField("education")
    private String education;

    @TableField("health_status")
    private String healthStatus;

    @TableField("marital_status")
    private String maritalStatus;

    @TableField("phone")
    private String phone;

    @TableField("professional_title")
    private String professionalTitle;

    @TableField("special_skill")
    private String specialSkill;

    @TableField("job_role")
    private String jobRole;

    @TableField("join_coop_time")
    private LocalDateTime joinCoopTime;

    @TableField("share_amount")
    private BigDecimal shareAmount;

    @TableField("service_record")
    private String serviceRecord;

    @TableField("contribution_grade")
    private String contributionGrade;

    @TableField("status")
    private Integer status;

    @TableField("village_id")
    private Long villageId;

    @TableField("remark")
    private String remark;

    @TableField(value = "created_by", fill = FieldFill.INSERT)
    private String createdBy;

    @TableField(value = "created_time", fill = FieldFill.INSERT)
    private LocalDateTime createdTime;

    @TableField(value = "updated_by", fill = FieldFill.INSERT_UPDATE)
    private String updatedBy;

    @TableField(value = "updated_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedTime;

    @TableLogic
    @TableField("is_deleted")
    private Integer isDeleted;

    @Version
    @TableField("version")
    private Integer version;
}