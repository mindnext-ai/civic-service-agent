-- 养殖场表结构 (MySQL)
CREATE TABLE IF NOT EXISTS `farm` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `farm_code` VARCHAR(50) UNIQUE COMMENT '养殖场编号',
  `name` VARCHAR(255) NOT NULL COMMENT '养殖场名称',
  `farmer` VARCHAR(100) NOT NULL COMMENT '养殖户',
  `phone` VARCHAR(20) NOT NULL COMMENT '联系电话',
  `type` VARCHAR(32) NOT NULL COMMENT '养殖类型: 生猪/肉牛/奶牛/肉羊/家禽/水产/其他',
  `animal_count` INT NOT NULL DEFAULT 0 COMMENT '存栏数量',
  `farm_area` DECIMAL(10,2) NOT NULL DEFAULT 0 COMMENT '养殖面积(亩)',
  `address` VARCHAR(255) NOT NULL COMMENT '养殖地址',
  `register_date` DATE NOT NULL COMMENT '注册日期',
  `status` VARCHAR(32) NOT NULL DEFAULT '正常经营' COMMENT '经营状态: 正常经营/暂停经营/停业/转型',
  `annual_output` DECIMAL(12,2) DEFAULT NULL COMMENT '年产值(万元)',
  `is_standard` TINYINT(1) DEFAULT 0 COMMENT '是否标准化养殖场(0/1)',
  `environmental_facility` VARCHAR(32) DEFAULT NULL COMMENT '环保设施: 完善/一般/简陋/无',
  `business_license` VARCHAR(100) DEFAULT NULL COMMENT '营业执照号',
  `health_certificate` VARCHAR(100) DEFAULT NULL COMMENT '动物防疫合格证',
  `breeding_permit` VARCHAR(100) DEFAULT NULL COMMENT '种畜禽生产经营许可证',
  `feed_type` VARCHAR(100) DEFAULT NULL COMMENT '饲料类型',
  `vaccination_status` VARCHAR(100) DEFAULT NULL COMMENT '疫苗接种情况',
  `disease_prevention` VARCHAR(255) DEFAULT NULL COMMENT '疫病防控措施',
  `image_url` VARCHAR(255) DEFAULT NULL COMMENT '养殖场图片',
  `remarks` TEXT COMMENT '备注',
  `village_id` BIGINT DEFAULT NULL COMMENT '所属村ID',
  `created_by` VARCHAR(64) DEFAULT NULL,
  `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `updated_by` VARCHAR(64) DEFAULT NULL,
  `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_deleted` TINYINT(1) NOT NULL DEFAULT 0,
  `version` INT NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='村级养殖场管理表';

-- 初始化示例数据
INSERT INTO `farm` (farm_code, name, farmer, phone, type, animal_count, farm_area, address, register_date, status, annual_output, is_standard, environmental_facility, business_license, health_certificate, breeding_permit, feed_type, vaccination_status, disease_prevention, image_url, remarks, village_id)
VALUES
  ('FARM-2024-0001', '幸福村生猪养殖场', '张明', '13812345678', '生猪', 200, 5.5, '幸福村1组', '2020-03-15', '正常经营', 45.6, 1, '完善', '91110000123456789X', 'A123456789', 'B123456789', '全价配合饲料', '已完成基础免疫', '定期消毒、隔离观察', NULL, '标准化生猪养殖场，年出栏400头', 1001),
  ('FARM-2024-0002', '下曲镇肉牛养殖合作社', '李强', '13987654321', '肉牛', 80, 12.0, '下曲镇2组', '2019-08-20', '正常经营', 68.4, 1, '完善', '91110000987654321X', 'A987654321', 'B987654321', '青贮饲料+精料', '已完成基础免疫', '定期体检、环境消毒', NULL, '肉牛育肥场，年出栏120头', 1001),
  ('FARM-2024-0003', '文水县奶牛养殖场', '王丽', '13765432109', '奶牛', 60, 8.0, '文水县3组', '2018-05-10', '正常经营', 52.8, 1, '完善', '91110000567890123X', 'A567890123', 'B567890123', '优质牧草+精料', '已完成基础免疫', '定期体检、挤奶卫生', NULL, '现代化奶牛场，日产奶量800公斤', 1001),
  ('FARM-2024-0004', '下曲镇肉羊养殖场', '赵军', '13612345678', '肉羊', 150, 6.0, '下曲镇4组', '2021-12-05', '正常经营', 28.5, 0, '一般', '91110000456789012X', 'A456789012', 'B456789012', '青草+精料', '已完成基础免疫', '定期驱虫、环境清洁', NULL, '肉羊育肥场，年出栏300只', 1001),
  ('FARM-2024-0005', '文水县家禽养殖场', '陈华', '13800000001', '家禽', 5000, 3.0, '文水县5组', '2020-01-20', '正常经营', 35.2, 1, '完善', '91110000345678901X', 'A345678901', 'B345678901', '全价配合饲料', '已完成基础免疫', '定期消毒、隔离饲养', NULL, '蛋鸡养殖场，日产蛋量4000枚', 1001),
  ('FARM-2024-0006', '下曲镇水产养殖场', '刘涛', '13800000002', '水产', 10000, 15.0, '下曲镇6组', '2019-09-15', '正常经营', 42.6, 0, '一般', '91110000234567890X', 'A234567890', 'B234567890', '配合饲料', '已完成基础免疫', '水质监测、定期换水', NULL, '淡水鱼养殖场，年产量8000公斤', 1001),
  ('FARM-2024-0007', '文水县特种养殖场', '孙敏', '13800000003', '其他', 200, 4.0, '文水县7组', '2021-11-08', '正常经营', 18.9, 0, '简陋', '91110000123456789X', 'A123456789', 'B123456789', '专用饲料', '已完成基础免疫', '环境控制、定期检查', NULL, '特种动物养殖场，主要养殖兔子', 1001),
  ('FARM-2024-0008', '下曲镇小型养殖场', '周波', '13800000004', '生猪', 50, 2.0, '下曲镇8组', '2022-06-12', '暂停经营', 0.0, 0, '简陋', '91110000876543210X', 'A876543210', 'B876543210', '混合饲料', '已完成基础免疫', '基础防疫措施', NULL, '受疫情影响暂停经营', 1001),
  ('FARM-2024-0009', '文水县生态养殖场', '吴雪', '13800000005', '肉牛', 30, 10.0, '文水县9组', '2020-03-25', '正常经营', 25.4, 1, '完善', '91110000765432109X', 'A765432109', 'B765432109', '有机饲料', '已完成基础免疫', '生态养殖、无抗养殖', NULL, '生态肉牛养殖场，有机认证', 1001),
  ('FARM-2024-0010', '下曲镇家庭养殖场', '郑伟', '13800000006', '家禽', 500, 1.5, '下曲镇10组', '2018-07-18', '正常经营', 8.5, 0, '一般', '91110000654321098X', 'A654321098', 'B654321098', '自配饲料', '已完成基础免疫', '基础防疫措施', NULL, '家庭式家禽养殖场', 1001);
