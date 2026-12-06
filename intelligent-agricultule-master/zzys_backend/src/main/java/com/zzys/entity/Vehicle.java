package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
@TableName("vehicle")
public class Vehicle {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("plate_number")
    private String plateNumber;

    @TableField("brand")
    private String brand;

    @TableField("model")
    private String model;

    @TableField("type")
    private String type;

    @TableField("owner")
    private String owner;

    @TableField("phone")
    private String phone;

    @TableField("ownership")
    private String ownership;

    @TableField("purchase_date")
    private LocalDate purchaseDate;

    @TableField("value")
    private BigDecimal value;

    @TableField("status")
    private String status;

    @TableField("image_url")
    private String imageUrl;

    @TableField("vin")
    private String vin;

    @TableField("engine_number")
    private String engineNumber;

    @TableField("color")
    private String color;

    @TableField("fuel_type")
    private String fuelType;

    @TableField("displacement")
    private BigDecimal displacement;

    @TableField("load_capacity")
    private Integer loadCapacity;

    @TableField("seats")
    private Integer seats;

    @TableField("mileage")
    private Integer mileage;

    @TableField("license_number")
    private String licenseNumber;

    @TableField("license_date")
    private LocalDate licenseDate;

    @TableField("inspection_date")
    private LocalDate inspectionDate;

    @TableField("insurance_date")
    private LocalDate insuranceDate;

    @TableField("register_date")
    private LocalDate registerDate;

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


