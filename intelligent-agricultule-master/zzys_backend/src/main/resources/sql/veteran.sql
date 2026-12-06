

DROP TABLE IF EXISTS `veteran`;

CREATE TABLE `veteran` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  
  -- ========== 基本信息 ==========
  `name` VARCHAR(50) NOT NULL COMMENT '姓名',
  `gender` VARCHAR(10) DEFAULT '男' COMMENT '性别：男、女',
  `birth_date` DATE DEFAULT NULL COMMENT '出生日期',
  `age` INT(11) DEFAULT NULL COMMENT '年龄',
  `id_card` VARCHAR(18) DEFAULT NULL COMMENT '身份证号',
  `ethnicity` VARCHAR(50) DEFAULT '汉族' COMMENT '民族',
  `political_status` VARCHAR(50) DEFAULT NULL COMMENT '政治面貌：中共党员、中共预备党员、共青团员、民主党派、群众',
  `marital_status` VARCHAR(20) DEFAULT NULL COMMENT '婚姻状况：未婚、已婚、离异、丧偶',
  `education` VARCHAR(50) DEFAULT NULL COMMENT '文化程度：小学、初中、高中、中专、大专、本科、研究生、博士',
  `health_status` VARCHAR(50) DEFAULT '良好' COMMENT '健康状况：良好、一般、较差',
  
  -- ========== 服役信息 ==========
  `enlistment_date` DATE DEFAULT NULL COMMENT '入伍时间',
  `retirement_date` DATE DEFAULT NULL COMMENT '退役时间',
  `service_years` INT(11) DEFAULT NULL COMMENT '服役年限',
  `service_type` VARCHAR(50) DEFAULT NULL COMMENT '服役类型：义务兵、士官、军官、文职干部',
  `military_branch` VARCHAR(50) DEFAULT NULL COMMENT '军种：陆军、海军、空军、火箭军、战略支援部队、联勤保障部队、武警部队',
  `military_type` VARCHAR(50) DEFAULT NULL COMMENT '兵种：步兵、炮兵、装甲兵、通信、医疗等',
  `rank` VARCHAR(50) DEFAULT NULL COMMENT '退役军衔：列兵、上等兵、下士、中士、上士、少尉、中尉、上尉、少校、中校、上校、大校',
  `rank_level` TINYINT(4) DEFAULT 1 COMMENT '军衔等级：1-士兵、2-尉官、3-校官',
  `service_unit` VARCHAR(200) DEFAULT NULL COMMENT '服役部队',
  `settlement_type` VARCHAR(50) DEFAULT NULL COMMENT '安置方式：自主就业、安排工作、退休、供养',
  `has_merit` TINYINT(1) DEFAULT 0 COMMENT '是否立功：0-否、1-是',
  `merit_detail` TEXT COMMENT '立功受奖情况',
  
  -- ========== 联系方式 ==========
  `phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
  `address` VARCHAR(200) DEFAULT NULL COMMENT '现居住地址',
  `emergency_contact` VARCHAR(50) DEFAULT NULL COMMENT '紧急联系人',
  `emergency_phone` VARCHAR(20) DEFAULT NULL COMMENT '紧急联系电话',
  `emergency_relation` VARCHAR(50) DEFAULT NULL COMMENT '与本人关系',
  
  -- ========== 就业情况 ==========
  `employment_status` VARCHAR(50) DEFAULT NULL COMMENT '就业状态：已就业、待业、退休、创业',
  `employer` VARCHAR(200) DEFAULT NULL COMMENT '工作单位',
  `position` VARCHAR(100) DEFAULT NULL COMMENT '职位',
  `income` DECIMAL(10,2) DEFAULT 0.00 COMMENT '月收入（元）',
  
  -- ========== 其他信息 ==========
  `avatar` VARCHAR(500) DEFAULT NULL COMMENT '头像路径',
  `status` VARCHAR(20) DEFAULT 'normal' COMMENT '状态：normal-正常、attention-关注、difficulty-困难',
  `remarks` TEXT COMMENT '备注信息',
  
  -- ========== 系统字段 ==========
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` VARCHAR(50) DEFAULT NULL COMMENT '创建人',
  `update_by` VARCHAR(50) DEFAULT NULL COMMENT '更新人',
  `deleted` TINYINT(1) DEFAULT 0 COMMENT '逻辑删除：0-未删除、1-已删除',
  
  PRIMARY KEY (`id`),
  KEY `idx_name` (`name`),
  KEY `idx_id_card` (`id_card`),
  KEY `idx_service_type` (`service_type`),
  KEY `idx_retirement_date` (`retirement_date`),
  KEY `idx_settlement_type` (`settlement_type`),
  KEY `idx_status` (`status`),
  KEY `idx_deleted` (`deleted`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='退役军人信息表';

-- =====================================================
-- 初始化测试数据（可选）
-- =====================================================

INSERT INTO `veteran` (
  `name`, `gender`, `birth_date`, `age`, `id_card`, `ethnicity`,
  `political_status`, `marital_status`, `education`, `health_status`,
  `enlistment_date`, `retirement_date`, `service_years`, `service_type`,
  `military_branch`, `military_type`, `rank`, `rank_level`, `service_unit`,
  `settlement_type`, `has_merit`, `merit_detail`, `phone`, `address`,
  `emergency_contact`, `emergency_phone`, `emergency_relation`,
  `employment_status`, `employer`, `position`, `income`, `status`, `remarks`
) VALUES
('张志强', '男', '1980-05-15', 45, '330102198005150012', '汉族',
 '中共党员', '已婚', '大专', '良好',
 '2000-09-01', '2020-09-01', 20, '军官',
 '陆军', '步兵', '少校', 3, '第XX集团军XX师XX团',
 '自主就业', 1, '荣立三等功2次', '13812345678', '浙江省杭州市西湖区XX街道XX社区',
 '张丽', '13987654321', '配偶',
 '已就业', '杭州XX安保公司', '安保主管', 8000.00, 'normal', '退役后参加过多次退役军人活动，积极参与社区服务。');

