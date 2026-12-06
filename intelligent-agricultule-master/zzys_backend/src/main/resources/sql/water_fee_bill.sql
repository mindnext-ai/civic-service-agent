-- 水费缴费表（water_fee_bill）
-- 用于记录每户每月的用水量和缴费情况
DROP TABLE IF EXISTS `water_fee_bill`;

CREATE TABLE `water_fee_bill` (
  -- ========== 基本信息 ==========
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  
  -- ========== 关联信息 ==========
  `family_id` BIGINT NOT NULL COMMENT '关联家庭ID（关联family表）',
  
  -- ========== 缴费周期 ==========
  `bill_year` INT NOT NULL COMMENT '账单年份（如：2024）',
  `bill_month` INT NOT NULL COMMENT '账单月份（1-12）',
  
  -- ========== 缴费状态 ==========
  `payment_status` VARCHAR(20) NOT NULL DEFAULT '未缴费' COMMENT '缴费状态：未缴费/已缴费',
  `payment_date` DATE DEFAULT NULL COMMENT '缴费日期',
  
  -- ========== 备注信息 ==========
  `remarks` TEXT DEFAULT NULL COMMENT '备注信息',
  
  -- ========== 审计字段 ==========
  `create_by` VARCHAR(50) DEFAULT NULL COMMENT '创建人',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` VARCHAR(50) DEFAULT NULL COMMENT '更新人',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否删除：0-未删除 1-已删除',
  
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_family_period` (`family_id`, `bill_year`, `bill_month`, `is_deleted`),
  KEY `idx_family_id` (`family_id`),
  KEY `idx_bill_year_month` (`bill_year`, `bill_month`),
  KEY `idx_payment_status` (`payment_status`),
  KEY `idx_payment_date` (`payment_date`),
  KEY `idx_create_time` (`create_time`),
  FOREIGN KEY (`family_id`) REFERENCES `family`(`id`) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='水费缴费表';

