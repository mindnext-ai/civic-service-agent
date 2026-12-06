package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
@TableName("enterprise")
public class Enterprise {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("enterprise_code")
    private String enterpriseCode;

    @TableField("name")
    private String name;

    @TableField("legal_person")
    private String legalPerson;

    @TableField("phone")
    private String phone;

    @TableField("industry")
    private String industry;

    @TableField("registered_capital")
    private BigDecimal registeredCapital;

    @TableField("employee_count")
    private Integer employeeCount;

    @TableField("address")
    private String address;

    @TableField("register_date")
    private LocalDate registerDate;

    @TableField("status")
    private String status;

    @TableField("annual_revenue")
    private BigDecimal annualRevenue;

    @TableField("business_license")
    private String businessLicense;

    @TableField("tax_number")
    private String taxNumber;

    @TableField("organization_code")
    private String organizationCode;

    @TableField("credit_code")
    private String creditCode;

    @TableField("business_scope")
    private String businessScope;

    @TableField("is_high_tech")
    private Integer isHighTech;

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
