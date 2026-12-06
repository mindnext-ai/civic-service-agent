
-- 删除已存在的表
DROP TABLE IF EXISTS `party_dues_payment`;

-- 创建党费缴纳记录表
CREATE TABLE `party_dues_payment` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  
  -- ========== 关联信息 ==========
  `member_id` BIGINT(20) NOT NULL COMMENT '党员ID（关联party_member表）',
  
  -- ========== 党员信息（冗余存储，便于查询） ==========
  `member_name` VARCHAR(50) NOT NULL COMMENT '党员姓名',
  `member_type` VARCHAR(50) DEFAULT NULL COMMENT '党员类型：正式党员、预备党员',
  `id_card` VARCHAR(18) DEFAULT NULL COMMENT '身份证号',
  `branch` VARCHAR(100) DEFAULT NULL COMMENT '所属党支部',
  
  -- ========== 缴费信息 ==========
  `payment_date` DATE NOT NULL COMMENT '缴费日期',
  `amount` DECIMAL(10,2) NOT NULL COMMENT '缴费金额',
  `payment_method` VARCHAR(50) DEFAULT '现金' COMMENT '缴费方式：现金、银行转账、微信支付、支付宝、工资代扣',
  
  -- ========== 缴费期间 ==========
  `start_period` VARCHAR(7) NOT NULL COMMENT '缴费开始期间（格式：YYYY-MM）',
  `end_period` VARCHAR(7) NOT NULL COMMENT '缴费结束期间（格式：YYYY-MM）',
  `period` VARCHAR(100) DEFAULT NULL COMMENT '缴费期间文本（如：2025-01-01 至 2025-03-31）',
  
  -- ========== 收款信息 ==========
  `collector` VARCHAR(50) DEFAULT NULL COMMENT '收款人',
  `receipt_no` VARCHAR(50) DEFAULT NULL COMMENT '收据编号',
  
  -- ========== 其他信息 ==========
  `remarks` TEXT COMMENT '备注信息',
  
  -- ========== 系统字段 ==========
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` VARCHAR(100) DEFAULT NULL COMMENT '创建人',
  `update_by` VARCHAR(100) DEFAULT NULL COMMENT '更新人',
  `deleted` TINYINT(1) DEFAULT '0' COMMENT '逻辑删除：0-未删除，1-已删除',
  
  PRIMARY KEY (`id`),
  KEY `idx_member_id` (`member_id`),
  KEY `idx_member_name` (`member_name`),
  KEY `idx_payment_date` (`payment_date`),
  KEY `idx_start_period` (`start_period`),
  KEY `idx_end_period` (`end_period`),
  KEY `idx_payment_method` (`payment_method`),
  KEY `idx_deleted` (`deleted`),
  KEY `idx_create_time` (`create_time`),
  FOREIGN KEY (`member_id`) REFERENCES `party_member`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='党费缴纳记录表';

-- ========================================
-- 插入测试数据
-- ========================================

INSERT INTO `party_dues_payment` (`member_id`, `member_name`, `member_type`, `id_card`, `branch`, `payment_date`, `amount`, `payment_method`, `start_period`, `end_period`, `period`, `collector`, `receipt_no`, `remarks`, `create_by`) VALUES
(1, '张三', '正式党员', '110101197601011234', '第一党支部', '2025-01-05', 90.00, '现金', '2025-01', '2025-03', '2025-01-01 至 2025-03-31', '张志强', 'DS202501050001', NULL, 'admin'),
(2, '李四', '正式党员', '110101198701011234', '第一党支部', '2025-01-08', 90.00, '银行转账', '2025-01', '2025-03', '2025-01-01 至 2025-03-31', '张志强', 'DS202501080002', NULL, 'admin'),
(1, '张三', '正式党员', '110101197601011234', '第一党支部', '2025-03-28', 90.00, '现金', '2025-04', '2025-06', '2025-04-01 至 2025-06-30', '张志强', 'DS202503280003', NULL, 'admin'),
(3, '王五', '正式党员', '110101197301011234', '第二党支部', '2025-02-10', 75.00, '工资代扣', '2025-02', '2025-04', '2025-02-01 至 2025-04-30', '李红梅', 'DS202502100004', NULL, 'admin'),
(4, '赵六', '正式党员', '110101198506151234', '第二党支部', '2025-02-15', 90.00, '微信支付', '2025-02', '2025-04', '2025-02-01 至 2025-04-30', '李红梅', 'DS202502150005', NULL, 'admin'),
(2, '李四', '正式党员', '110101198701011234', '第一党支部', '2025-03-25', 90.00, '银行转账', '2025-04', '2025-06', '2025-04-01 至 2025-06-30', '张志强', 'DS202503250006', NULL, 'admin'),
(5, '钱七', '正式党员', '110101199008201234', '第一党支部', '2025-01-12', 90.00, '支付宝', '2025-01', '2025-03', '2025-01-01 至 2025-03-31', '张志强', 'DS202501120007', NULL, 'admin'),
(7, '周九', '正式党员', '110101198812051234', '第二党支部', '2025-02-20', 90.00, '现金', '2025-02', '2025-04', '2025-02-01 至 2025-04-30', '李红梅', 'DS202502200008', NULL, 'admin'),
(5, '钱七', '正式党员', '110101199008201234', '第一党支部', '2025-03-30', 90.00, '支付宝', '2025-04', '2025-06', '2025-04-01 至 2025-06-30', '张志强', 'DS202503300009', NULL, 'admin'),
(4, '赵六', '正式党员', '110101198506151234', '第二党支部', '2025-04-02', 90.00, '微信支付', '2025-04', '2025-06', '2025-04-01 至 2025-06-30', '李红梅', 'DS202504020010', NULL, 'admin');

