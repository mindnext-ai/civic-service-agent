
-- 删除已存在的表
DROP TABLE IF EXISTS `party_member`;

-- 创建党员信息表
CREATE TABLE `party_member` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  
  -- ========== 基本信息 ==========
  `name` VARCHAR(50) NOT NULL COMMENT '姓名',
  `gender` VARCHAR(10) DEFAULT '男' COMMENT '性别：男、女',
  `birth_date` DATE DEFAULT NULL COMMENT '出生日期',
  `age` INT(11) DEFAULT NULL COMMENT '年龄',
  `id_card` VARCHAR(18) DEFAULT NULL COMMENT '身份证号',
  `ethnicity` VARCHAR(50) DEFAULT '汉族' COMMENT '民族',
  `education` VARCHAR(50) DEFAULT NULL COMMENT '学历：小学、初中、高中、中专、大专、本科、研究生、博士',
  `political_status` VARCHAR(50) DEFAULT '中共党员' COMMENT '政治面貌',
  
  -- ========== 入党信息 ==========
  `join_date` DATE DEFAULT NULL COMMENT '入党时间',
  `party_age` INT(11) DEFAULT NULL COMMENT '党龄（年）',
  `formal_date` DATE DEFAULT NULL COMMENT '转正时间',
  `join_type` VARCHAR(50) DEFAULT NULL COMMENT '入党类型：正式党员、预备党员',
  
  -- ========== 组织信息 ==========
  `branch` VARCHAR(100) DEFAULT NULL COMMENT '所属党支部',
  `position` VARCHAR(50) DEFAULT NULL COMMENT '党内职务：普通党员、支部书记、组织委员、宣传委员、纪检委员等',
  `party_group` VARCHAR(100) DEFAULT NULL COMMENT '党小组',
  
  -- ========== 联系方式 ==========
  `phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
  `address` VARCHAR(200) DEFAULT NULL COMMENT '现居住地址',
  `registered_address` VARCHAR(200) DEFAULT NULL COMMENT '户籍地址',
  `emergency_contact` VARCHAR(50) DEFAULT NULL COMMENT '紧急联系人',
  `emergency_phone` VARCHAR(20) DEFAULT NULL COMMENT '紧急联系电话',
  
  -- ========== 工作信息 ==========
  `work_unit` VARCHAR(200) DEFAULT NULL COMMENT '工作单位',
  `work_position` VARCHAR(100) DEFAULT NULL COMMENT '工作岗位',
  `work_status` VARCHAR(50) DEFAULT NULL COMMENT '工作状态：在职、退休、待业',
  
  -- ========== 其他信息 ==========
  `status` VARCHAR(20) DEFAULT 'active' COMMENT '状态：active-正常、transfer-转入/转出、retired-退休',
  `transfer_date` DATE DEFAULT NULL COMMENT '转出/转入时间',
  `transfer_reason` TEXT COMMENT '转出/转入原因',
  `remarks` TEXT COMMENT '备注信息',
  
  -- ========== 系统字段 ==========
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` VARCHAR(100) DEFAULT NULL COMMENT '创建人',
  `update_by` VARCHAR(100) DEFAULT NULL COMMENT '更新人',
  `deleted` TINYINT(1) DEFAULT '0' COMMENT '逻辑删除：0-未删除，1-已删除',
  
  PRIMARY KEY (`id`),
  KEY `idx_name` (`name`),
  KEY `idx_id_card` (`id_card`),
  KEY `idx_branch` (`branch`),
  KEY `idx_position` (`position`),
  KEY `idx_status` (`status`),
  KEY `idx_join_date` (`join_date`),
  KEY `idx_deleted` (`deleted`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='党员信息表';

-- ========================================
-- 插入测试数据
-- ========================================

INSERT INTO `party_member` (`name`, `gender`, `birth_date`, `age`, `id_card`, `ethnicity`, `education`, `join_date`, `party_age`, `branch`, `position`, `phone`, `address`, `work_unit`, `work_position`, `status`, `create_by`) VALUES
('张三', '男', '1976-01-01', 48, '110101197601011234', '汉族', '本科', '2005-07-01', 19, '第一党支部', '支部书记', '13800138001', '北京市朝阳区XX街道XX号', 'XX公司', '部门经理', 'active', 'admin'),
('李四', '男', '1987-01-01', 37, '110101198701011234', '汉族', '大专', '2010-05-15', 14, '第一党支部', '组织委员', '13900139001', '北京市海淀区XX街道XX号', 'XX企业', '技术主管', 'active', 'admin'),
('王五', '男', '1973-01-01', 51, '110101197301011234', '汉族', '高中/中专', '2000-11-20', 24, '第二党支部', '普通党员', '13700137001', '北京市丰台区XX街道XX号', 'XX工厂', '车间主任', 'active', 'admin'),
('赵六', '女', '1985-06-15', 39, '110101198506151234', '汉族', '本科', '2012-03-10', 12, '第二党支部', '宣传委员', '13600136001', '北京市西城区XX街道XX号', 'XX学校', '教师', 'active', 'admin'),
('钱七', '女', '1990-08-20', 34, '110101199008201234', '汉族', '研究生', '2015-09-01', 9, '第一党支部', '普通党员', '13500135001', '北京市东城区XX街道XX号', 'XX医院', '医生', 'active', 'admin'),
('孙八', '男', '1965-03-10', 59, '110101196503101234', '汉族', '大专', '1995-06-01', 29, '第一党支部', '纪检委员', '13400134001', '北京市石景山区XX街道XX号', 'XX机关', '退休', 'retired', 'admin'),
('周九', '女', '1988-12-05', 36, '110101198812051234', '汉族', '本科', '2011-07-20', 13, '第二党支部', '普通党员', '13300133001', '北京市昌平区XX街道XX号', 'XX公司', '财务', 'active', 'admin'),
('吴十', '男', '1982-04-18', 42, '110101198204181234', '汉族', '本科', '2008-04-15', 16, '第一党支部', '普通党员', '13200132001', '北京市大兴区XX街道XX号', 'XX企业', '项目经理', 'transfer', 'admin');

