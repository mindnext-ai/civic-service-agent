package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 灌溉土地缴费实体类
 */
@Data
@TableName("land_irrigation_fee_bill")
public class LandIrrigationFeeBill {

    /**
     * 主键ID
     */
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
    @TableField(value = "create_by", fill = FieldFill.INSERT)
    private String createBy;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新人
     */
    @TableField(value = "update_by", fill = FieldFill.INSERT_UPDATE)
    private String updateBy;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 是否删除：0-未删除 1-已删除
     */
    @TableLogic
    @TableField("is_deleted")
    private Integer isDeleted;
}

