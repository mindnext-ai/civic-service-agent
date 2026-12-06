package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
@TableName("farm")
public class Farm {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("farm_code")
    private String farmCode;

    @TableField("name")
    private String name;

    @TableField("farmer")
    private String farmer;

    @TableField("phone")
    private String phone;

    @TableField("type")
    private String type;

    @TableField("animal_count")
    private Integer animalCount;

    @TableField("farm_area")
    private BigDecimal farmArea;

    @TableField("address")
    private String address;

    @TableField("register_date")
    private LocalDate registerDate;

    @TableField("status")
    private String status;

    @TableField("annual_output")
    private BigDecimal annualOutput;

    @TableField("is_standard")
    private Integer isStandard;

    @TableField("environmental_facility")
    private String environmentalFacility;

    @TableField("business_license")
    private String businessLicense;

    @TableField("health_certificate")
    private String healthCertificate;

    @TableField("breeding_permit")
    private String breedingPermit;

    @TableField("feed_type")
    private String feedType;

    @TableField("vaccination_status")
    private String vaccinationStatus;

    @TableField("disease_prevention")
    private String diseasePrevention;

    @TableField("image_url")
    private String imageUrl;

    @TableField("remarks")
    private String remarks;

    @TableField("village_id")
    private Long villageId;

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
