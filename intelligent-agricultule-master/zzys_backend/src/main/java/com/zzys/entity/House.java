package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
@TableName("house")
public class House {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("house_code")
    private String houseCode;

    @TableField("address")
    private String address;

    @TableField("owner")
    private String owner;

    @TableField("phone")
    private String phone;

    @TableField("type")
    private String type;

    @TableField("structure")
    private String structure;

    @TableField("area")
    private BigDecimal area;

    @TableField("floors")
    private Integer floors;

    @TableField("build_year")
    private Integer buildYear;

    @TableField("value")
    private BigDecimal value;

    @TableField("image_url")
    private String imageUrl;

    @TableField("certificate_no")
    private String certificateNo;

    @TableField("certificate_date")
    private LocalDate certificateDate;

    @TableField("property_type")
    private String propertyType;

    @TableField("property_owner")
    private String propertyOwner;

    @TableField("status")
    private String status;

    @TableField("safety_level")
    private String safetyLevel;

    @TableField("is_dangerous")
    private Integer isDangerous;

    @TableField("last_inspection")
    private LocalDate lastInspection;

    @TableField("register_date")
    private LocalDate registerDate;

    @TableField("remarks")
    private String remarks;

    @TableField("village_id")
    private Long villageId;

    @TableField("family_id")
    private Long familyId;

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


