-- 企业表结构 (MySQL)
CREATE TABLE IF NOT EXISTS `enterprise` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `enterprise_code` VARCHAR(50) UNIQUE COMMENT '企业编号',
  `name` VARCHAR(255) NOT NULL COMMENT '企业名称',
  `legal_person` VARCHAR(100) NOT NULL COMMENT '法人代表',
  `phone` VARCHAR(20) NOT NULL COMMENT '联系电话',
  `industry` VARCHAR(32) NOT NULL COMMENT '行业类型: 制造业/服务业/农业/建筑业/信息技术/批发零售/其他',
  `registered_capital` DECIMAL(12,2) NOT NULL DEFAULT 0 COMMENT '注册资本(万元)',
  `employee_count` INT NOT NULL DEFAULT 0 COMMENT '员工人数',
  `address` VARCHAR(255) NOT NULL COMMENT '注册地址',
  `register_date` DATE NOT NULL COMMENT '注册日期',
  `status` VARCHAR(32) NOT NULL DEFAULT '正常经营' COMMENT '经营状态: 正常经营/暂停营业/注销/吊销',
  `annual_revenue` DECIMAL(12,2) DEFAULT NULL COMMENT '年营收(万元)',
  `business_license` VARCHAR(100) DEFAULT NULL COMMENT '营业执照号',
  `tax_number` VARCHAR(100) DEFAULT NULL COMMENT '税务登记号',
  `organization_code` VARCHAR(100) DEFAULT NULL COMMENT '组织机构代码',
  `credit_code` VARCHAR(100) DEFAULT NULL COMMENT '统一社会信用代码',
  `business_scope` TEXT COMMENT '经营范围',
  `is_high_tech` TINYINT(1) DEFAULT 0 COMMENT '是否高新技术企业(0/1)',
  `image_url` VARCHAR(255) DEFAULT NULL COMMENT '企业图片',
  `remarks` TEXT COMMENT '备注',
  `village_id` BIGINT DEFAULT NULL COMMENT '所属村ID',
  `created_by` VARCHAR(64) DEFAULT NULL,
  `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `updated_by` VARCHAR(64) DEFAULT NULL,
  `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_deleted` TINYINT(1) NOT NULL DEFAULT 0,
  `version` INT NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='村级企业管理表';

-- 初始化示例数据
INSERT INTO `enterprise` (enterprise_code, name, legal_person, phone, industry, registered_capital, employee_count, address, register_date, status, annual_revenue, business_license, tax_number, organization_code, credit_code, business_scope, is_high_tech, image_url, remarks, village_id)
VALUES
  ('ENT-2024-0001', '幸福村农业合作社', '张三', '13812345678', '农业', 50.00, 15, '幸福村1组', '2020-03-15', '正常经营', 120.50, '91110000123456789X', '91110000123456789X', '12345678-9', '91110000123456789X', '农作物种植、农产品销售', 0, NULL, '主要种植水稻和蔬菜', 1001),
  ('ENT-2024-0002', '下曲镇机械制造有限公司', '李四', '13987654321', '制造业', 200.00, 45, '下曲镇工业区1号', '2018-08-20', '正常经营', 580.30, '91110000987654321X', '91110000987654321X', '87654321-0', '91110000987654321X', '机械设备制造、销售', 1, NULL, '高新技术企业，主要生产农机设备', 1001),
  ('ENT-2024-0003', '文水县物流服务有限公司', '王五', '13765432109', '服务业', 100.00, 25, '文水县物流园区', '2019-05-10', '正常经营', 320.80, '91110000567890123X', '91110000567890123X', '56789012-3', '91110000567890123X', '货物运输、仓储服务', 0, NULL, '主要服务周边村镇的物流需求', 1001),
  ('ENT-2024-0004', '下曲镇建筑工程队', '赵六', '13612345678', '建筑业', 80.00, 30, '下曲镇2组', '2017-12-05', '正常经营', 450.60, '91110000456789012X', '91110000456789012X', '45678901-2', '91110000456789012X', '房屋建筑、道路施工', 0, NULL, '承接村镇基础设施建设', 1001),
  ('ENT-2024-0005', '文水县信息技术有限公司', '陈华', '13800000001', '信息技术', 150.00, 20, '文水县科技园区', '2021-01-20', '正常经营', 280.40, '91110000345678901X', '91110000345678901X', '34567890-1', '91110000345678901X', '软件开发、系统集成', 1, NULL, '高新技术企业，专注农业信息化', 1001),
  ('ENT-2024-0006', '下曲镇商贸有限公司', '刘强', '13800000002', '批发零售', 60.00, 12, '下曲镇商业街15号', '2019-09-15', '正常经营', 180.20, '91110000234567890X', '91110000234567890X', '23456789-0', '91110000234567890X', '日用百货、农资销售', 0, NULL, '服务当地居民日常生活需求', 1001),
  ('ENT-2024-0007', '文水县食品加工厂', '孙敏', '13800000003', '制造业', 120.00, 35, '文水县食品工业园', '2018-11-08', '正常经营', 380.90, '91110000123456789X', '91110000123456789X', '12345678-9', '91110000123456789X', '农产品加工、食品生产', 0, NULL, '主要加工当地特色农产品', 1001),
  ('ENT-2024-0008', '下曲镇旅游服务有限公司', '周波', '13800000004', '服务业', 90.00, 18, '下曲镇旅游服务中心', '2020-06-12', '暂停营业', 0.00, '91110000876543210X', '91110000876543210X', '87654321-0', '91110000876543210X', '乡村旅游、民宿服务', 0, NULL, '受疫情影响暂停营业', 1001),
  ('ENT-2024-0009', '文水县环保科技有限公司', '吴雪', '13800000005', '信息技术', 180.00, 22, '文水县环保科技园', '2022-03-25', '正常经营', 220.70, '91110000765432109X', '91110000765432109X', '76543210-9', '91110000765432109X', '环保技术开发、环境监测', 1, NULL, '高新技术企业，专注农村环保', 1001),
  ('ENT-2024-0010', '下曲镇农机维修服务部', '郑伟', '13800000006', '服务业', 30.00, 8, '下曲镇农机市场', '2016-07-18', '正常经营', 95.30, '91110000654321098X', '91110000654321098X', '65432109-8', '91110000654321098X', '农机维修、配件销售', 0, NULL, '专业农机维修服务', 1001);
