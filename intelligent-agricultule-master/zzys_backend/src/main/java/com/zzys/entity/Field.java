package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 农田信息实体类
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("field")
public class Field {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 农田名称
     */
    @TableField("field_name")
    private String fieldName;

    /**
     * 责任农民ID
     */
    @TableField("farmer_id")
    private Long farmerId;

    /**
     * 地理编码
     */
    @TableField("location_code")
    private String locationCode;

    /**
     * 土地类型
     */
    @TableField("land_type")
    private String landType;

    /**
     * 土壤类型
     */
    @TableField("soil_type")
    private String soilType;

    /**
     * 实际面积（亩）
     */
    @TableField("field_area")
    private BigDecimal fieldArea;

    /**
     * 权利类型
     */
    @TableField("right_type")
    private String rightType;

    /**
     * 承包/流转期限
     */
    @TableField("right_term")
    private String rightTerm;

    /**
     * 主要种植作物
     */
    @TableField("main_crop")
    private String mainCrop;

    /**
     * 种植周期
     */
    @TableField("planting_cycle")
    private String plantingCycle;

    /**
     * 土壤墒情（%）
     */
    @TableField("soil_moisture")
    private BigDecimal soilMoisture;

    /**
     * 灌溉方式
     */
    @TableField("irrigation_type")
    private String irrigationType;

    /**
     * 补贴状态
     */
    @TableField("subsidy_status")
    private String subsidyStatus;

    /**
     * 监测设备ID
     */
    @TableField("monitor_device_id")
    private String monitorDeviceId;

    /**
     * 上次巡查时间
     */
    @TableField("last_inspect_time")
    private LocalDateTime lastInspectTime;

    /**
     * 施肥用药记录
     */
    @TableField("fertilizer_record")
    private String fertilizerRecord;

    /**
     * 灾害记录
     */
    @TableField("disaster_record")
    private String disasterRecord;

    /**
     * 所属村庄ID
     */
    @TableField("village_id")
    private Long villageId;

    /**
     * 备注信息
     */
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
    private Long version;
}
