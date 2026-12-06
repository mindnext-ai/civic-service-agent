package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 水费缴费信息实体类
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("water_fee_bill")
public class WaterFeeBill {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 关联家庭ID（关联family表）
     */
    @TableField("family_id")
    private Long familyId;

    /**
     * 村庄ID
     */
    @TableField("village_id")
    private Long villageId;

    /**
     * 账单年份（如：2024）
     */
    @TableField("bill_year")
    private Integer billYear;

    /**
     * 账单月份（1-12）
     */
    @TableField("bill_month")
    private Integer billMonth;

    /**
     * 缴费状态：未缴费/已缴费
     */
    @TableField("payment_status")
    private String paymentStatus;

    /**
     * 缴费日期
     */
    @TableField("payment_date")
    private LocalDate paymentDate;

    /**
     * 备注信息
     */
    @TableField("remarks")
    private String remarks;

    /**
     * 创建人
     */
    @TableField("create_by")
    private String createBy;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新人
     */
    @TableField("update_by")
    private String updateBy;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 逻辑删除：0-未删除 1-已删除
     */
    @TableLogic
    @TableField("is_deleted")
    private Integer deleted;
}

