
-- 删除已存在的表
DROP TABLE IF EXISTS `party_activity_attendance`;
DROP TABLE IF EXISTS `party_activity`;

-- 创建党员组织活动表
CREATE TABLE `party_activity` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  
  -- ========== 基本信息 ==========
  `title` VARCHAR(200) NOT NULL COMMENT '活动标题',
  `category` VARCHAR(50) NOT NULL COMMENT '活动分类：思想教育、组织生活、党课学习、志愿服务、主题党日、民主评议',
  `description` TEXT COMMENT '活动描述',
  
  -- ========== 时间地点 ==========
  `start_date` DATE NOT NULL COMMENT '开始日期',
  `start_time` VARCHAR(10) DEFAULT NULL COMMENT '开始时间（HH:mm格式）',
  `end_time` VARCHAR(10) DEFAULT NULL COMMENT '结束时间（HH:mm格式）',
  `location` VARCHAR(200) DEFAULT NULL COMMENT '活动地点',
  
  -- ========== 组织信息 ==========
  `organizer` VARCHAR(50) DEFAULT NULL COMMENT '负责人/组织者',
  `organizer_phone` VARCHAR(20) DEFAULT NULL COMMENT '负责人电话',
  `total_members` INT(11) DEFAULT 0 COMMENT '应参加党员总数',
  
  -- ========== 活动状态 ==========
  `status` VARCHAR(20) DEFAULT 'upcoming' COMMENT '活动状态：upcoming-即将开展、ongoing-进行中、completed-已完成、canceled-已取消',
  `publish_date` DATE DEFAULT NULL COMMENT '发布日期',
  `complete_date` DATE DEFAULT NULL COMMENT '完成日期',
  `cancel_date` DATE DEFAULT NULL COMMENT '取消日期',
  `cancel_reason` TEXT COMMENT '取消原因',
  
  -- ========== 活动结果 ==========
  `attendees` INT(11) DEFAULT 0 COMMENT '实际出席人数',
  `attendance_rate` DECIMAL(5,2) DEFAULT 0.00 COMMENT '出席率（百分比）',
  `summary` TEXT COMMENT '活动总结',
  `photos` TEXT COMMENT '活动照片URL（JSON数组格式）',
  
  -- ========== 其他信息 ==========
  `remarks` TEXT COMMENT '备注信息',
  
  -- ========== 系统字段 ==========
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` VARCHAR(100) DEFAULT NULL COMMENT '创建人',
  `update_by` VARCHAR(100) DEFAULT NULL COMMENT '更新人',
  `deleted` TINYINT(1) DEFAULT '0' COMMENT '逻辑删除：0-未删除，1-已删除',
  
  PRIMARY KEY (`id`),
  KEY `idx_title` (`title`),
  KEY `idx_category` (`category`),
  KEY `idx_status` (`status`),
  KEY `idx_start_date` (`start_date`),
  KEY `idx_organizer` (`organizer`),
  KEY `idx_deleted` (`deleted`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='党员组织活动表';

-- 创建活动考勤表
CREATE TABLE `party_activity_attendance` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  
  -- ========== 关联信息 ==========
  `activity_id` BIGINT(20) NOT NULL COMMENT '活动ID',
  `member_id` BIGINT(20) DEFAULT NULL COMMENT '党员ID（关联party_member表）',
  
  -- ========== 考勤信息 ==========
  `member_name` VARCHAR(50) NOT NULL COMMENT '党员姓名',
  `member_branch` VARCHAR(100) DEFAULT NULL COMMENT '所属党支部',
  `attendance_status` VARCHAR(20) DEFAULT 'present' COMMENT '考勤状态：present-已出席、absent-未出席、leave-已请假',
  `attendance_time` DATETIME DEFAULT NULL COMMENT '签到时间',
  `leave_reason` TEXT COMMENT '请假原因',
  `remarks` TEXT COMMENT '备注信息',
  
  -- ========== 系统字段 ==========
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` VARCHAR(100) DEFAULT NULL COMMENT '创建人',
  `update_by` VARCHAR(100) DEFAULT NULL COMMENT '更新人',
  `deleted` TINYINT(1) DEFAULT '0' COMMENT '逻辑删除：0-未删除，1-已删除',
  
  PRIMARY KEY (`id`),
  KEY `idx_activity_id` (`activity_id`),
  KEY `idx_member_id` (`member_id`),
  KEY `idx_attendance_status` (`attendance_status`),
  KEY `idx_deleted` (`deleted`),
  UNIQUE KEY `uk_activity_member` (`activity_id`, `member_id`, `deleted`),
  FOREIGN KEY (`activity_id`) REFERENCES `party_activity`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='活动考勤表';

-- ========================================
-- 插入测试数据
-- ========================================

INSERT INTO `party_activity` (`title`, `category`, `description`, `start_date`, `start_time`, `end_time`, `location`, `organizer`, `organizer_phone`, `total_members`, `status`, `publish_date`, `attendees`, `attendance_rate`, `summary`, `create_by`) VALUES
('党的二十大精神学习', '思想教育', '深入学习贯彻党的二十大精神，全面把握报告的核心要义和精神实质，切实把思想和行动统一到党的二十大精神上来。', '2025-01-15', '09:00', '11:30', '党员活动室', '张志强', '13800138001', 68, 'completed', '2025-01-10', 62, 91.18, '活动顺利完成，党员参与度高，学习效果显著，反响良好。', 'admin'),
('新党员培训', '党课学习', '组织开展新党员培训，学习党章党规，了解党的基本知识，掌握党员基本要求，提高党性修养。', '2025-02-20', '09:00', '16:00', '村委会', '李红梅', '13900139001', 68, 'completed', '2025-02-15', 58, 85.29, '新党员积极参与培训，认真学习，达到了预期培训效果。', 'admin'),
('乡村振兴政策解读', '思想教育', '学习解读乡村振兴战略的政策内涵和具体实施方案，探讨推进乡村振兴的有效途径和具体措施。', '2025-03-05', '14:00', '16:30', '党员活动室', '吴强', '13700137001', 68, 'completed', '2025-03-01', 60, 88.24, '通过政策解读，党员对乡村振兴有了更深入的理解。', 'admin'),
('党支部换届选举大会', '组织生活', '按照党章规定和上级党组织要求，开展支部换届选举工作，选举产生新一届支部委员会。', '2025-03-25', '09:00', '12:00', '村委会', '赵小兰', '13600136001', 68, 'completed', '2025-03-20', 65, 95.59, '选举过程规范，民主选举产生新一届支委，圆满完成换届工作。', 'admin'),
('廉政文化建设专题讲座', '思想教育', '邀请区纪委专家讲解廉政文化建设的重要性，通过案例警示教育，筑牢党员干部拒腐防变的思想防线。', '2025-04-08', '14:00', '17:00', '党员活动室', '张志强', '13800138001', 68, 'completed', '2025-04-05', 59, 86.76, '讲座内容丰富，警示教育效果明显，增强了党员廉洁自律意识。', 'admin'),
('党员先锋岗评选活动', '组织生活', '评选表彰党员先锋岗，激励党员在各自岗位上发挥先锋模范作用，为村集体发展贡献力量。', '2025-04-20', '09:00', '11:00', '村委会', '李红梅', '13900139001', 68, 'completed', '2025-04-15', 61, 89.71, '评选出10名党员先锋岗，激励了全体党员的积极性。', 'admin'),
('老党员慰问活动', '志愿服务', '走访慰问老党员，了解生活情况，送去党组织的关怀，倾听意见建议，激发老党员的荣誉感和归属感。', '2025-05-01', '09:00', '17:00', '村内各区域', '吴强', '13700137001', 68, 'completed', '2025-04-28', 55, 80.88, '走访慰问了15位老党员，送去了组织的温暖和关怀。', 'admin'),
('学习强国知识竞赛', '主题党日', '组织开展学习强国知识竞赛，检验学习成果，激发学习热情，营造比学赶超的良好氛围。', '2025-05-15', '14:00', '16:30', '村文化广场', '赵小兰', '13600136001', 68, 'completed', '2025-05-10', 63, 92.65, '竞赛活动气氛热烈，党员参与积极，取得了良好的学习效果。', 'admin'),
('党建引领基层治理研讨会', '思想教育', '研讨党建引领基层治理的有效途径，分享成功经验，探索创新模式，推动基层治理现代化。', '2025-06-01', '09:00', '12:00', '党员活动室', '张志强', '13800138001', 68, 'completed', '2025-05-28', 60, 88.24, '研讨会深入交流，形成了一批有价值的建议和措施。', 'admin'),
('党员政治生日活动', '主题党日', '为党员过政治生日，重温入党誓词，回顾入党历程，强化党员意识，提升党性修养。', '2025-06-10', '14:00', '16:00', '党员活动室', '李红梅', '13900139001', 68, 'upcoming', '2025-06-05', 0, 0.00, NULL, 'admin'),
('党史学习交流会', '党课学习', '组织党员交流党史学习心得体会，分享学习收获，引导党员学史明理、学史增信、学史崇德、学史力行。', '2025-06-20', '09:00', '11:30', '党员活动室', '吴强', '13700137001', 68, 'upcoming', '2025-06-15', 0, 0.00, NULL, 'admin'),
('观看红色电影活动', '思想教育', '组织党员观看红色电影，缅怀革命先烈，传承红色基因，激发爱党爱国热情。', '2025-07-01', '19:00', '21:30', '村文化广场', '赵小兰', '13600136001', 68, 'upcoming', '2025-06-25', 0, 0.00, NULL, 'admin'),
('脱贫攻坚经验分享会', '思想教育', '总结脱贫攻坚经验，分享先进典型事迹，巩固拓展脱贫攻坚成果，有效衔接乡村振兴。', '2025-07-10', '14:00', '16:30', '党员活动室', '张志强', '13800138001', 68, 'upcoming', '2025-07-05', 0, 0.00, NULL, 'admin'),
('基层党建工作推进会', '组织生活', '总结前期党建工作成效，分析存在问题，研究工作措施，部署下阶段党建工作任务。', '2025-07-20', '09:00', '12:00', '村委会', '李红梅', '13900139001', 68, 'upcoming', '2025-07-15', 0, 0.00, NULL, 'admin'),
('新时代文明实践活动', '志愿服务', '开展新时代文明实践活动，弘扬社会主义核心价值观，提升村民文明素质和乡村文明程度。', '2025-08-01', '09:00', '17:00', '村内各区域', '吴强', '13700137001', 68, 'upcoming', '2025-07-28', 0, 0.00, NULL, 'admin'),
('优秀党员事迹报告会', '组织生活', '邀请优秀党员代表作事迹报告，宣传先进典型，弘扬正能量，激励党员学先进、争先进。', '2025-08-10', '14:00', '16:00', '党员活动室', '赵小兰', '13600136001', 68, 'upcoming', '2025-08-05', 0, 0.00, NULL, 'admin');

