-- 房屋表结构 (MySQL)
CREATE TABLE IF NOT EXISTS `house` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `house_code` VARCHAR(50) UNIQUE COMMENT '业务编号',
  `address` VARCHAR(255) NOT NULL COMMENT '房屋地址',
  `owner` VARCHAR(100) NOT NULL COMMENT '户主姓名',
  `phone` VARCHAR(20) NOT NULL COMMENT '联系电话',
  `type` VARCHAR(32) NOT NULL COMMENT '用途: 住宅/商业/办公/工业/仓储/公共设施',
  `structure` VARCHAR(32) NOT NULL COMMENT '结构: 砖混/钢筋混凝土/砖木/钢结构/土木',
  `area` DECIMAL(10,2) NOT NULL DEFAULT 0 COMMENT '建筑面积(㎡)',
  `floors` INT NOT NULL DEFAULT 1 COMMENT '层数',
  `build_year` INT NOT NULL COMMENT '建成年份',
  `value` DECIMAL(12,2) NOT NULL DEFAULT 0 COMMENT '估值(万元)',
  `image_url` VARCHAR(255) DEFAULT NULL COMMENT '封面图片',
  `certificate_no` VARCHAR(100) DEFAULT NULL COMMENT '产权证号',
  `certificate_date` DATE DEFAULT NULL COMMENT '发证日期',
  `property_type` VARCHAR(32) DEFAULT NULL COMMENT '产权性质',
  `property_owner` VARCHAR(100) DEFAULT NULL COMMENT '产权人',
  `status` VARCHAR(32) NOT NULL DEFAULT '正常使用' COMMENT '房屋状态',
  `safety_level` VARCHAR(8) DEFAULT NULL COMMENT '安全等级: A/B/C/D级',
  `is_dangerous` TINYINT(1) DEFAULT 0 COMMENT '是否危房(0/1)',
  `last_inspection` DATE DEFAULT NULL COMMENT '最近检查日期',
  `register_date` DATE DEFAULT NULL COMMENT '登记日期',
  `remarks` TEXT COMMENT '备注',
  `village_id` BIGINT DEFAULT NULL COMMENT '所属村ID',
  `family_id` BIGINT DEFAULT NULL COMMENT '家庭ID',
  `created_by` VARCHAR(64) DEFAULT NULL,
  `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `updated_by` VARCHAR(64) DEFAULT NULL,
  `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_deleted` TINYINT(1) NOT NULL DEFAULT 0,
  `version` INT NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='村级房屋登记表';

-- 索引
CREATE INDEX IF NOT EXISTS `idx_house_village_type` ON `house` (`village_id`, `type`);
CREATE INDEX IF NOT EXISTS `idx_house_village_structure` ON `house` (`village_id`, `structure`);
CREATE INDEX IF NOT EXISTS `idx_house_village_status` ON `house` (`village_id`, `status`);
CREATE INDEX IF NOT EXISTS `idx_house_owner` ON `house` (`owner`);
-- 如需快速地址检索且MySQL版本支持，可启用全文索引
-- ALTER TABLE `house` ADD FULLTEXT KEY `ft_address` (`address`);

-- 初始化示例数据
INSERT INTO `house` (house_code, address, owner, phone, `type`, `structure`, `area`, `floors`, `build_year`, `value`, image_url, certificate_no, certificate_date, property_type, property_owner, `status`, safety_level, is_dangerous, last_inspection, register_date, remarks, village_id, family_id)
VALUES
  ('FC-2024-0001', '幸福村1组15号', '张三', '13812345678', '住宅', '砖混', 120.50, 2, 2010, 85.50, NULL, 'FCZH20100325001', '2010-03-25', '个人所有', '张三', '正常使用', 'A级', 0, '2023-08-15', '2010-04-10', '2018年外墙翻新', 1001, NULL),
  ('FC-2024-0002', '幸福村2组8号', '李四', '13987654321', '住宅', '砖木', 95.80, 1, 1998, 42.30, NULL, 'FCZH19980512002', '1998-05-12', '个人所有', '李四', '正常使用', 'B级', 0, '2023-06-20', '1998-06-05', '屋顶需维修', 1001, NULL),
  ('FC-2024-0003', '幸福村集市3号', '王五', '13765432109', '商业', '砖混', 68.20, 1, 2005, 58.60, NULL, 'FCZH20050610003', '2005-06-10', '个人所有', '王五', '出租', 'A级', 0, '2023-09-05', '2005-07-15', '出租给杂货店', 1001, NULL),
  ('FC-2024-0004', '幸福村村委会', '幸福村村委会', '0571-88123456', '办公', '钢筋混凝土', 210.50, 2, 2015, 180.20, NULL, 'FCZH20150820004', '2015-08-20', '集体所有', '幸福村村委会', '正常使用', 'A级', 0, '2023-10-10', '2015-09-01', '二楼为会议室', 1001, NULL),
  ('FC-2024-0005', '幸福村3组12号', '赵六', '13612345678', '住宅', '钢筋混凝土', 135.80, 3, 2018, 120.50, NULL, 'FCZH20180515005', '2018-05-15', '个人所有', '赵六', '正常使用', 'A级', 0, '2023-07-25', '2018-06-10', NULL, 1001, NULL),
  ('FC-2024-0006', '和平村1组20号', '陈华', '13800000001', '住宅', '砖混', 88.30, 2, 2012, 65.10, NULL, NULL, NULL, '个人所有', '陈华', '闲置', 'B级', 0, '2023-05-18', '2012-10-02', NULL, 1002, NULL),
  ('FC-2024-0007', '和平村中心区5号', '刘强', '13800000002', '仓储', '钢结构', 160.00, 1, 2019, 110.00, NULL, NULL, NULL, '个人所有', '刘强', '正常使用', 'A级', 0, '2023-11-02', '2019-12-15', '村集体租用仓储', 1002, NULL), 
  ('FC-2024-0008', '团结村2组9号', '孙敏', '13800000003', '住宅', '砖木', 76.40, 1, 1995, 30.80, NULL, NULL, NULL, '个人所有', '孙敏', '维修中', 'C级', 0, '2023-04-09', '1995-06-20', '屋面修缮', 1003, NULL),
  ('FC-2024-0009', '友谊村集市8号', '周波', '13800000004', '商业', '钢筋混凝土', 95.00, 2, 2016, 90.00, NULL, NULL, NULL, '个人所有', '周波', '正常使用', 'A级', 0, '2023-09-28', '2016-08-08', NULL, 1004, NULL),
  ('FC-2024-0010', '友谊村4组1号', '吴雪', '13800000005', '住宅', '土木', 62.00, 1, 1989, 20.00, NULL, NULL, NULL, '个人所有', '吴雪', '废弃', 'D级', 1, '2023-03-12', '1990-01-10', '存在安全隐患', 1004, NULL);


