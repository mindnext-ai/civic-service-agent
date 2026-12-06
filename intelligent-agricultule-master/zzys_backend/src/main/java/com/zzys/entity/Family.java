package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 农户家庭信息实体类
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("family")
public class Family {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 家庭户主姓名
     */
    @TableField("family_name")
    private String familyName;

    /**
     * 户主身份证号
     */
    @TableField("householder_id_card")
    private String householderIdCard;

    /**
     * 详细住址
     */
    @TableField("family_address")
    private String familyAddress;

    /**
     * 户籍性质
     */
    @TableField("household_type")
    private String householdType;

    /**
     * 家庭常住人口数
     */
    @TableField("family_population")
    private Integer familyPopulation;

    /**
     * 从事农业生产的人数
     */
    @TableField("farming_population")
    private Integer farmingPopulation;

    /**
     * 劳动力数量
     */
    @TableField("labor_force_count")
    private Integer laborForceCount;

    /**
     * 户主联系电话
     */
    @TableField("family_phone")
    private String familyPhone;

    /**
     * 紧急联系人及电话
     */
    @TableField("emergency_contact")
    private String emergencyContact;

    /**
     * 年收入
     */
    @TableField("annual_income")
    private BigDecimal annualIncome;

    /**
     * 主要收入来源
     */
    @TableField("income_source")
    private String incomeSource;

    /**
     * 家庭经营总土地面积（亩）
     */
    @TableField("land_total_area")
    private BigDecimal landTotalArea;

    /**
     * 土地类型
     */
    @TableField("land_type")
    private String landType;

    /**
     * 贫困状况
     */
    @TableField("poverty_status")
    private String povertyStatus;

    /**
     * 所属农民专业合作社ID
     */
    @TableField("cooperative_id")
    private Long cooperativeId;

    /**
     * 所属村庄
     */
    @TableField("village")
    private String village;

    /**
     * 村庄ID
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
