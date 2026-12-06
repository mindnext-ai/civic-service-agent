package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 党费缴纳记录实体类
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("party_dues_payment")
public class PartyDuesPayment {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    // ========== 关联信息 ==========
    @TableField("member_id")
    private Long memberId;

    // ========== 党员信息（冗余存储） ==========
    @TableField("member_name")
    private String memberName;

    @TableField("member_type")
    private String memberType;

    @TableField("id_card")
    private String idCard;

    @TableField("branch")
    private String branch;

    // ========== 缴费信息 ==========
    @TableField("payment_date")
    private String paymentDate;

    @TableField("amount")
    private BigDecimal amount;

    @TableField("payment_method")
    private String paymentMethod;

    // ========== 缴费期间 ==========
    @TableField("start_period")
    private String startPeriod;

    @TableField("end_period")
    private String endPeriod;

    @TableField("period")
    private String period;

    // ========== 收款信息 ==========
    @TableField("collector")
    private String collector;

    @TableField("receipt_no")
    private String receiptNo;

    // ========== 其他信息 ==========
    @TableField("remarks")
    private String remarks;

    // ========== 系统字段 ==========
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField(value = "create_by", fill = FieldFill.INSERT)
    private String createBy;

    @TableField(value = "update_by", fill = FieldFill.INSERT_UPDATE)
    private String updateBy;

    @TableField("deleted")
    @TableLogic
    private Integer deleted;
}

