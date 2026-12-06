
-- 删除已存在的表
DROP TABLE IF EXISTS `job_application`;
DROP TABLE IF EXISTS `job_post`;

-- 创建岗位信息表
CREATE TABLE `job_post` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  
  -- ========== 岗位基本信息 ==========
  `title` VARCHAR(100) NOT NULL COMMENT '职位名称',
  `salary` VARCHAR(50) NOT NULL COMMENT '薪资待遇',
  `job_type` VARCHAR(20) NOT NULL COMMENT '工作类型：全职、兼职、灵活就业',
  `experience` VARCHAR(50) DEFAULT NULL COMMENT '工作经验要求',
  `education` VARCHAR(50) DEFAULT NULL COMMENT '学历要求',
  
  -- ========== 公司信息 ==========
  `company` VARCHAR(200) NOT NULL COMMENT '公司名称',
  `company_logo` VARCHAR(255) DEFAULT NULL COMMENT '公司Logo URL',
  `industry` VARCHAR(50) NOT NULL COMMENT '所属行业',
  `company_size` VARCHAR(50) DEFAULT NULL COMMENT '公司规模',
  `location` VARCHAR(200) NOT NULL COMMENT '工作地点',
  
  -- ========== 职位详情 ==========
  `description` TEXT COMMENT '职位描述',
  `responsibilities` TEXT COMMENT '工作职责（JSON格式）',
  `requirements` TEXT COMMENT '任职要求（JSON格式）',
  `benefits` TEXT COMMENT '福利待遇（JSON格式）',
  
  -- ========== 联系方式 ==========
  `contact_person` VARCHAR(50) NOT NULL COMMENT '联系人',
  `contact_phone` VARCHAR(20) NOT NULL COMMENT '联系电话',
  `contact_email` VARCHAR(100) DEFAULT NULL COMMENT '电子邮箱',
  
  -- ========== 其他信息 ==========
  `remarks` TEXT COMMENT '备注说明',
  `publish_date` DATE DEFAULT NULL COMMENT '发布日期',
  `status` VARCHAR(20) DEFAULT 'active' COMMENT '状态：active-招聘中、closed-已关闭、expired-已过期',
  
  -- ========== 系统字段 ==========
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` VARCHAR(100) DEFAULT NULL COMMENT '创建人',
  `update_by` VARCHAR(100) DEFAULT NULL COMMENT '更新人',
  `deleted` TINYINT(1) DEFAULT '0' COMMENT '逻辑删除：0-未删除，1-已删除',
  
  PRIMARY KEY (`id`),
  KEY `idx_title` (`title`),
  KEY `idx_company` (`company`),
  KEY `idx_industry` (`industry`),
  KEY `idx_job_type` (`job_type`),
  KEY `idx_status` (`status`),
  KEY `idx_publish_date` (`publish_date`),
  KEY `idx_deleted` (`deleted`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='岗位信息表';

-- 创建岗位申请表
CREATE TABLE `job_application` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  
  -- ========== 关联信息 ==========
  `job_post_id` BIGINT(20) NOT NULL COMMENT '岗位ID',
  `veteran_id` BIGINT(20) DEFAULT NULL COMMENT '退役军人ID（关联veteran表）',
  
  -- ========== 求职者基本信息 ==========
  `applicant_name` VARCHAR(50) NOT NULL COMMENT '姓名',
  `applicant_phone` VARCHAR(20) NOT NULL COMMENT '联系电话',
  `applicant_email` VARCHAR(100) DEFAULT NULL COMMENT '电子邮箱',
  `applicant_age` INT(11) DEFAULT NULL COMMENT '年龄',
  
  -- ========== 个人简历 ==========
  `education` VARCHAR(50) DEFAULT NULL COMMENT '最高学历',
  `work_experience` TEXT COMMENT '工作经验',
  `skills` TEXT COMMENT '专业技能',
  `self_introduction` TEXT COMMENT '自我介绍',
  
  -- ========== 申请说明 ==========
  `expected_salary` VARCHAR(50) DEFAULT NULL COMMENT '期望薪资',
  `entry_time` VARCHAR(50) DEFAULT NULL COMMENT '到岗时间',
  `application_reason` TEXT COMMENT '申请理由',
  
  -- ========== 退役军人信息 ==========
  `service_type` VARCHAR(50) DEFAULT NULL COMMENT '服役类型',
  `service_years` INT(11) DEFAULT NULL COMMENT '服役年限',
  `military_skills` TEXT COMMENT '军事技能特长',
  `resume_url` VARCHAR(255) DEFAULT NULL COMMENT '简历文件URL',
  
  -- ========== 申请状态 ==========
  `status` VARCHAR(20) DEFAULT 'pending' COMMENT '申请状态：pending-待处理、reviewing-审核中、interviewed-已面试、accepted-已录用、rejected-已拒绝',
  `review_comment` TEXT COMMENT '审核意见',
  
  -- ========== 系统字段 ==========
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` VARCHAR(100) DEFAULT NULL COMMENT '创建人',
  `update_by` VARCHAR(100) DEFAULT NULL COMMENT '更新人',
  `deleted` TINYINT(1) DEFAULT '0' COMMENT '逻辑删除：0-未删除，1-已删除',
  
  PRIMARY KEY (`id`),
  KEY `idx_job_post_id` (`job_post_id`),
  KEY `idx_veteran_id` (`veteran_id`),
  KEY `idx_applicant_phone` (`applicant_phone`),
  KEY `idx_status` (`status`),
  KEY `idx_deleted` (`deleted`),
  KEY `idx_create_time` (`create_time`),
  CONSTRAINT `fk_application_job_post` FOREIGN KEY (`job_post_id`) REFERENCES `job_post` (`id`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='岗位申请表';

-- ========================================
-- 插入测试数据
-- ========================================

-- 插入岗位信息数据
INSERT INTO `job_post` (`title`, `salary`, `job_type`, `experience`, `education`, `company`, `company_logo`, `industry`, `company_size`, `location`, `description`, `responsibilities`, `requirements`, `benefits`, `contact_person`, `contact_phone`, `contact_email`, `remarks`, `publish_date`, `status`, `create_by`) VALUES
('仓库管理员', '4500-5500元/月', '全职', '1-3年', '高中', '顺丰速运有限公司', NULL, '服务业', '500-1000人', '北京市朝阳区', '负责仓库日常管理工作，包括货物入库、出库、盘点等工作。', '["负责仓库货物的接收、验收、入库、码放、保管、盘点、对账等工作", "负责仓库区域规划，合理安排货物的存放位置", "负责仓库的安全管理，确保货物安全", "完成上级交办的其他工作"]', '["高中及以上学历，1年以上仓库管理工作经验", "熟悉仓库管理流程，具备基本的仓库管理知识", "工作认真负责，具备良好的沟通协调能力", "能适应轮班工作制"]', '["五险一金", "带薪年假", "节日福利", "员工培训", "定期体检"]', '张经理', '13800138001', 'zhang@shunfeng.com', '退役军人优先考虑', '2024-01-15', 'active', 'admin'),

('销售代表', '6000-8000元/月+提成', '全职', '经验不限', '大专', '北京科技有限公司', NULL, 'IT互联网', '50-200人', '北京市海淀区', '负责公司产品的销售和客户维护工作，完成销售指标。', '["负责公司产品的市场推广和销售", "开发新客户，维护老客户关系", "完成公司分配的销售任务", "参与销售团队的活动和会议"]', '["大专及以上学历，专业不限", "具有良好的沟通能力和团队协作精神", "有销售经验者优先，退役军人优先", "能承受一定的工作压力"]', '["五险一金", "绩效奖金", "带薪年假", "交通补贴", "通讯补贴"]', '李经理', '13800138002', 'li@tech.com', '公司重视团队协作，欢迎退役军人加入', '2024-01-20', 'active', 'admin'),

('安保人员', '4000-5000元/月', '全职', '经验不限', '初中', '北京安保服务有限公司', NULL, '服务业', '200-500人', '北京市丰台区', '负责指定区域的安保工作，维护场所秩序和安全。', '["负责指定区域的巡逻和安全检查", "维护场所秩序，处理突发事件", "协助配合相关部门工作", "完成领导交办的其他任务"]', '["初中及以上学历", "身体健康，年龄18-45岁", "具有良好的服务意识和责任心", "退役军人优先，有相关工作经验者优先"]', '["五险一金", "节日福利", "年终奖金", "提供住宿", "工作餐"]', '王队长', '13800138003', 'wang@security.com', '工作稳定，适合退役军人', '2024-01-18', 'active', 'admin'),

('IT技术支持', '8000-12000元/月', '全职', '3-5年', '本科', '软件开发有限公司', NULL, 'IT互联网', '200-500人', '北京市西城区', '负责公司软件产品的技术支持工作，解决客户技术问题。', '["为客户提供技术支持和咨询服务", "解决客户在使用产品过程中遇到的技术问题", "编写技术文档和培训材料", "参与产品测试和优化工作"]', '["本科及以上学历，计算机相关专业", "3年以上技术支持或相关工作经验", "熟悉常见的操作系统和软件应用", "具有良好的沟通能力和解决问题的能力"]', '["五险一金", "带薪年假", "培训机会", "年终奖金", "弹性工作"]', '陈主管', '13800138004', 'chen@software.com', NULL, '2024-02-01', 'active', 'admin'),

('机械维修工', '5000-7000元/月', '全职', '3-5年', '中专', '制造有限公司', NULL, '制造业', '500-1000人', '北京市通州区', '负责生产设备的维护保养和故障维修工作。', '["负责生产设备的日常维护保养", "及时处理设备故障，确保生产正常进行", "参与设备的安装调试工作", "记录设备维修保养情况"]', '["中专及以上学历，机械相关专业", "3年以上机械设备维修经验", "熟悉常用机械设备的工作原理", "持有相关技能证书者优先"]', '["五险一金", "带薪年假", "技能培训", "岗位津贴", "节日福利"]', '赵师傅', '13800138005', 'zhao@manufacture.com', '工作环境良好，发展空间大', '2024-02-05', 'active', 'admin'),

('后勤管理员', '3500-4500元/月', '全职', '1-3年', '高中', '物业管理有限公司', NULL, '服务业', '100-200人', '北京市昌平区', '负责公司后勤管理工作，包括物资采购、资产管理等。', '["负责公司后勤物资的采购和管理", "负责公司固定资产的管理和维护", "负责办公环境的维护和改善", "完成上级交办的其他后勤工作"]', '["高中及以上学历", "1年以上后勤管理工作经验", "具有一定的采购和资产管理知识", "工作细致认真，责任心强"]', '["五险一金", "带薪年假", "节日福利", "工作餐"]', '刘主管', '13800138006', 'liu@property.com', NULL, '2024-02-10', 'active', 'admin'),

('教育培训讲师', '6000-10000元/月', '全职', '5-10年', '本科', '教育培训机构', NULL, '教育培训', '50-200人', '北京市东城区', '负责职业培训课程的教学工作，帮助学员提升职业技能。', '["负责职业培训课程的教学工作", "根据学员需求制定教学计划", "参与课程研发和教材编写", "跟踪学员学习效果，提供学习指导"]', '["本科及以上学历，相关专业背景", "5年以上教学或培训经验", "具有良好的表达能力和教学能力", "有相关职业资格证书者优先"]', '["五险一金", "带薪年假", "培训机会", "绩效奖金", "节日福利"]', '孙老师', '13800138007', 'sun@education.com', '欢迎有经验的退役军人加入', '2024-02-12', 'active', 'admin'),

('建筑工人', '4500-6500元/月', '全职', '经验不限', '学历不限', '建筑工程有限公司', NULL, '建筑业', '1000人以上', '北京市大兴区', '负责建筑施工现场的各项工作，包括砌筑、钢筋绑扎等。', '["负责建筑施工现场的具体施工工作", "按照施工图纸和规范要求进行作业", "配合其他工种完成施工任务", "确保施工质量和安全"]', '["身体健康，能适应户外作业", "工作踏实认真，能吃苦耐劳", "有相关工作经验者优先", "退役军人优先"]', '["五险一金", "意外保险", "提供住宿", "节日福利", "高温补贴"]', '周工长', '13800138008', 'zhou@construction.com', '提供住宿，工作稳定', '2024-02-15', 'active', 'admin'),

('行政助理', '4000-6000元/月', '全职', '1-3年', '大专', '贸易有限公司', NULL, '金融业', '50-200人', '北京市朝阳区', '负责公司日常行政事务处理，协助领导完成各项工作。', '["负责公司日常行政事务处理", "协助组织公司会议和活动", "负责文件资料的整理和归档", "完成领导交办的其他工作"]', '["大专及以上学历，专业不限", "1年以上行政工作经验", "熟练使用办公软件", "具有良好的沟通协调能力和服务意识"]', '["五险一金", "带薪年假", "节日福利", "培训机会"]', '吴助理', '13800138009', 'wu@trade.com', NULL, '2024-02-18', 'active', 'admin'),

('司机', '5000-7000元/月', '全职', '3-5年', '高中', '物流运输有限公司', NULL, '服务业', '200-500人', '北京市房山区', '负责公司货物的运输工作，确保货物安全及时送达。', '["负责公司货物的运输工作", "确保车辆的安全行驶和日常维护", "按时完成运输任务", "与客户保持良好的沟通"]', '["高中及以上学历", "持有B2或以上驾驶证，3年以上驾驶经验", "无重大交通事故记录", "身体健康，能适应长途驾驶", "退役军人优先"]', '["五险一金", "带薪年假", "意外保险", "通讯补贴", "节日福利"]', '郑主管', '13800138010', 'zheng@logistics.com', '工作稳定，待遇优厚', '2024-02-20', 'active', 'admin'),

('医疗护理员', '4000-5500元/月', '全职', '1-3年', '中专', '医疗护理中心', NULL, '医疗卫生', '100-200人', '北京市石景山区', '负责医疗机构的护理辅助工作，协助医护人员完成各项工作。', '["协助医护人员完成病人的护理工作", "负责病人的生活照料和日常护理", "维护医疗环境的整洁", "完成领导交办的其他工作"]', '["中专及以上学历，护理相关专业", "1年以上护理工作经验", "具有良好的服务意识和责任心", "持有护理资格证书者优先"]', '["五险一金", "带薪年假", "节日福利", "定期体检", "培训机会"]', '钱护士长', '13800138011', 'qian@healthcare.com', NULL, '2024-02-22', 'active', 'admin'),

('政府机构文员', '3500-5000元/月', '全职', '经验不限', '大专', '街道办事处', NULL, '政府机构', '50-200人', '北京市西城区', '负责街道办事处的日常文秘工作，处理相关文件和事务。', '["负责日常文件的收发、整理和归档", "协助处理各类政务事务", "接待来访群众，提供咨询服务", "完成领导交办的其他工作"]', '["大专及以上学历", "具有良好的文字表达能力和沟通能力", "熟练使用办公软件", "工作认真负责，服务意识强", "退役军人优先"]', '["五险一金", "带薪年假", "节日福利", "稳定工作环境"]', '周主任', '13800138012', 'zhou@gov.com', '工作稳定，适合长期发展', '2024-02-25', 'active', 'admin'),

('兼职配送员', '3000-5000元/月', '兼职', '经验不限', '学历不限', '外卖配送平台', NULL, '服务业', '1000人以上', '北京市各区', '负责外卖订单的配送工作，灵活安排工作时间。', '["负责外卖订单的及时配送", "确保配送过程中的食品安全", "与客户保持良好的沟通", "完成配送任务"]', '["身体健康，能适应户外工作", "熟悉所在区域道路情况", "持有电动车驾驶证", "能适应灵活的工作时间安排"]', '["意外保险", "绩效奖金", "交通补贴", "灵活工作时间"]', '配送站长', '13800138013', 'delivery@platform.com', '工作时间灵活，适合兼职', '2024-03-01', 'active', 'admin'),

('灵活就业-网约车司机', '5000-10000元/月', '灵活就业', '经验不限', '高中', '网约车平台', NULL, '服务业', '1000人以上', '北京市各区', '通过平台接单，提供网约车服务，工作时间自由灵活。', '["通过平台接单，完成乘客运输服务", "确保车辆整洁和行车安全", "提供优质的服务体验", "遵守平台相关规定"]', '["高中及以上学历", "持有C1或以上驾驶证，3年以上驾驶经验", "无重大交通事故记录", "车辆符合平台要求", "工作时间自由灵活"]', '["平台保障", "灵活工作时间", "多劳多得", "意外保险"]', '平台客服', '400-123-4567', 'service@ride.com', '工作时间完全自由，适合灵活就业', '2024-03-05', 'active', 'admin');

-- 插入岗位申请数据（部分岗位有申请记录）
INSERT INTO `job_application` (`job_post_id`, `veteran_id`, `applicant_name`, `applicant_phone`, `applicant_email`, `applicant_age`, `education`, `work_experience`, `skills`, `self_introduction`, `expected_salary`, `entry_time`, `application_reason`, `service_type`, `service_years`, `military_skills`, `status`, `create_by`) VALUES
(1, NULL, '张建军', '13900139001', 'zhangjianjun@example.com', 32, '高中', '曾在部队服役期间负责仓库管理工作，熟悉仓储流程和安全管理', '仓储管理、货物盘点、安全管理', '本人曾在部队服役5年，期间主要负责仓库管理工作，积累了丰富的仓储管理经验。退伍后希望继续从事相关工作，能够发挥自己的专业优势。', '4500-5500元', '随时到岗', '本人有仓库管理工作经验，能够快速适应工作环境', '义务兵', 5, '仓储管理、安全管理', 'pending', 'system'),

(2, NULL, '李强', '13900139002', 'liqiang@example.com', 28, '大专', '退伍后在销售行业工作2年，有一定的销售经验', '销售技巧、客户沟通、团队协作', '本人性格开朗，善于与人沟通，退伍后在销售行业积累了2年的工作经验。希望能够加入贵公司，在销售岗位上继续发展。', '6000-8000元', '随时到岗', '对销售工作感兴趣，有信心完成销售任务', '义务兵', 3, NULL, 'reviewing', 'system'),

(3, NULL, '王保国', '13900139003', 'wangbaoguo@example.com', 35, '初中', '曾在部队担任安保工作，退伍后从事安保工作3年', '安保技能、突发事件处理、团队管理', '本人曾在部队服役8年，期间主要从事安全保卫工作，具有丰富的安保经验。退伍后一直从事安保工作，希望能够继续发挥自己的专业优势。', '4000-5000元', '随时到岗', '有丰富的安保工作经验，能够胜任安保工作', '士官', 8, '安全保卫、突发事件处理', 'accepted', 'system'),

(4, NULL, '陈明', '13900139004', 'chenming@example.com', 30, '本科', '计算机专业毕业，有3年技术支持经验', '计算机应用、网络技术、问题解决', '本人计算机专业毕业，有3年的技术支持工作经验，熟悉常见的技术问题处理。希望能够加入贵公司，在技术支持岗位上继续发展。', '8000-12000元', '一周内到岗', '有相关工作经验，能够快速上手工作', NULL, NULL, NULL, 'pending', 'system'),

(5, NULL, '赵机械', '13900139005', 'zhaojixie@example.com', 40, '中专', '从事机械维修工作15年，经验丰富', '机械维修、设备调试、故障诊断', '本人从事机械维修工作15年，对各种机械设备都有深入的了解，能够快速诊断和处理各类设备故障。希望能够加入贵公司，在机械维修岗位上继续发挥自己的技能。', '5000-7000元', '随时到岗', '有丰富的机械维修经验，能够胜任工作', '义务兵', 2, '机械维修', 'interviewed', 'system'),

(6, NULL, '刘后勤', '13900139006', 'liuhouqin@example.com', 38, '高中', '从事后勤管理工作10年，熟悉后勤各项事务', '后勤管理、物资采购、资产管理', '本人从事后勤管理工作10年，对后勤管理的各个方面都非常熟悉，包括物资采购、资产管理、办公环境维护等。希望能够继续在后勤管理岗位上工作。', '3500-4500元', '随时到岗', '有丰富的后勤管理经验，能够胜任工作', '义务兵', 4, NULL, 'pending', 'system'),

(10, NULL, '郑司机', '13900139010', 'zhengsiji@example.com', 33, '高中', '持有A1驾驶证，有8年大车驾驶经验', '大型车辆驾驶、长途运输、车辆维护', '本人持有A1驾驶证，有8年的大车驾驶经验，熟悉各种路况和交通规则。曾在部队服役期间担任驾驶员，退伍后一直从事运输工作。希望能够加入贵公司，在运输岗位上继续工作。', '5000-7000元', '随时到岗', '有丰富的驾驶经验，能够胜任运输工作', '义务兵', 5, '车辆驾驶、车辆维护', 'reviewing', 'system');
