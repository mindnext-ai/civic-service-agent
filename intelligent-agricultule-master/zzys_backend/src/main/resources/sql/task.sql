-- 待办事项表
CREATE TABLE IF NOT EXISTS `sys_tasks` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `title` VARCHAR(200) NOT NULL COMMENT '任务标题',
  `description` TEXT COMMENT '任务描述',
  `type` VARCHAR(50) COMMENT '任务类型：approval(审批事项)、meeting(会议安排)、visit(走访任务)、report(报表填报)、other(其他事项)',
  `priority` VARCHAR(20) COMMENT '优先级：high(高)、medium(中)、low(低)',
  `status` VARCHAR(20) DEFAULT 'pending' COMMENT '状态：pending(待处理)、processing(处理中)、completed(已完成)、cancelled(已取消)',
  `creator_id` BIGINT NOT NULL COMMENT '创建人ID',
  `assignee_id` BIGINT NOT NULL COMMENT '分配给的用户ID',
  `source` VARCHAR(100) COMMENT '任务来源',
  `deadline` DATETIME COMMENT '截止时间',
  `requirements` TEXT COMMENT '办理要求',
  `completed_time` DATETIME COMMENT '完成时间',
  `completion_notes` TEXT COMMENT '完成说明',
  `attachments` TEXT COMMENT '附件列表（JSON格式）',
  `created_by` VARCHAR(50) COMMENT '创建人',
  `created_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_by` VARCHAR(50) COMMENT '更新人',
  `updated_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否删除',
  `version` BIGINT DEFAULT 1 COMMENT '版本号',
  PRIMARY KEY (`id`),
  INDEX `idx_assignee_id` (`assignee_id`),
  INDEX `idx_creator_id` (`creator_id`),
  INDEX `idx_status` (`status`),
  INDEX `idx_type` (`type`),
  INDEX `idx_deadline` (`deadline`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='待办事项表';

-- 插入示例数据
-- 注意：creator_id 和 assignee_id 需要根据实际的用户ID进行调整
-- 如果系统中没有ID为1、2、3的用户，请先创建用户或修改这些ID为实际存在的用户ID
INSERT INTO `sys_tasks` (`title`, `description`, `type`, `priority`, `status`, `creator_id`, `assignee_id`, `source`, `deadline`, `requirements`, `attachments`, `created_by`, `is_deleted`, `version`, `completed_time`) VALUES
('村委会换届选举材料审核', '审核村委会换届选举相关材料，包括候选人资格审查表、选民登记表等。', 'approval', 'high', 'pending', 1, 2, '镇党委办公室', DATE_ADD(NOW(), INTERVAL 3 DAY), '请仔细核对所有材料，确保信息准确无误，并在截止日期前提交审核意见。', '[{"name":"村委会换届选举工作指南.pdf","url":"#"},{"name":"候选人资格审查表模板.docx","url":"#"}]', 'admin', 0, 1, NULL),

('第二季度农村人居环境整治工作会议', '参加第二季度农村人居环境整治工作会议，汇报工作进展并制定下阶段计划。', 'meeting', 'medium', 'pending', 1, 2, '镇政府办公室', DATE_ADD(NOW(), INTERVAL 5 DAY), '请准备5分钟工作汇报，包含整治进度、存在问题及解决方案。', '[{"name":"会议议程.pdf","url":"#"}]', 'admin', 0, 1, NULL),

('低收入农户帮扶走访', '走访村内10户低收入农户，了解生活状况，收集帮扶需求。', 'visit', 'medium', 'pending', 1, 2, '镇社会事务办公室', DATE_ADD(NOW(), INTERVAL 10 DAY), '请填写《低收入农户帮扶走访记录表》，拍摄走访照片，并提交帮扶建议。', '[{"name":"低收入农户帮扶走访记录表.docx","url":"#"}]', 'admin', 0, 1, NULL),

('5月份村级财务收支报表填报', '填报5月份村级财务收支情况，包括集体经济收入、公共事业支出等。', 'report', 'high', 'processing', 1, 2, '镇经济发展办公室', DATE_ADD(NOW(), INTERVAL 2 DAY), '请确保数据准确，附上相关票据凭证，并经村委会集体研究通过。', '[{"name":"村级财务收支报表模板.xlsx","url":"#"}]', 'admin', 0, 1, NULL),

('村庄安全隐患排查', '开展村庄安全隐患排查，重点排查消防安全、危房、道路交通等方面隐患。', 'other', 'high', 'pending', 1, 2, '镇应急管理中心', DATE_ADD(NOW(), INTERVAL 1 DAY), '请填写《安全隐患排查表》，拍摄隐患照片，并提出整改建议。', '[{"name":"安全隐患排查表.docx","url":"#"}]', 'admin', 0, 1, NULL),

('村级集体经济项目季度审核', '审核村级集体经济项目运行情况，评估经济效益和社会效益。', 'approval', 'medium', 'pending', 1, 3, '镇经济发展办公室', DATE_ADD(NOW(), INTERVAL 4 DAY), '请提供项目运行数据、收益分配情况，并对存在问题提出解决方案。', '[{"name":"集体经济项目审核表.docx","url":"#"}]', 'admin', 0, 1, NULL),

('农村宅基地审批材料整理', '整理村民宅基地审批申请材料，包括申请表、户籍证明、土地使用现状图等。', 'approval', 'low', 'pending', 1, 3, '镇行政执法办公室', DATE_ADD(NOW(), INTERVAL 15 DAY), '请核对申请材料是否齐全，并提供村委会意见。', '[{"name":"宅基地审批材料清单.pdf","url":"#"}]', 'admin', 0, 1, NULL),

('村级矛盾纠纷排查化解', '排查村内矛盾纠纷，重点关注土地纠纷、邻里纠纷等，并开展调解工作。', 'other', 'high', 'pending', 1, 2, '镇综治中心', DATE_SUB(NOW(), INTERVAL 1 DAY), '请填写《矛盾纠纷排查表》，对重点纠纷制定化解方案。', '[{"name":"矛盾纠纷排查表.docx","url":"#"}]', 'admin', 0, 1, NULL),

('村级党组织党员发展对象材料审核', '审核村级党组织发展对象的相关材料，包括入党申请书、思想汇报等。', 'approval', 'medium', 'pending', 1, 3, '镇党建办公室', DATE_ADD(NOW(), INTERVAL 7 DAY), '请严格按照党员发展工作流程审核材料，确保程序规范、材料完整。', '[{"name":"党员发展工作流程.pdf","url":"#"}]', 'admin', 0, 1, NULL),

('村级公共服务设施维护检查', '检查村级公共服务设施维护情况，包括文化活动室、卫生室、健身广场等。', 'other', 'low', 'completed', 1, 2, '镇社会事务办公室', DATE_SUB(NOW(), INTERVAL 3 DAY), '请填写《公共服务设施检查表》，拍摄设施现状照片，并提出维护建议。', '[{"name":"公共服务设施检查表.docx","url":"#"}]', 'admin', 0, 1, DATE_SUB(NOW(), INTERVAL 1 DAY)),

('村级重点项目进展情况汇报', '汇报村级重点项目进展情况，包括项目实施进度、资金使用情况等。', 'report', 'medium', 'pending', 1, 2, '镇党政综合办公室', DATE_ADD(NOW(), INTERVAL 6 DAY), '请提供详细的项目进展数据，并对存在的问题提出解决方案。', '[{"name":"重点项目进展汇报模板.docx","url":"#"}]', 'admin', 0, 1, NULL),

('村级网格员工作例会', '参加村级网格员工作例会，交流工作经验，部署下阶段工作任务。', 'meeting', 'low', 'pending', 1, 3, '镇综治中心', DATE_ADD(NOW(), INTERVAL 8 DAY), '请准备3分钟工作汇报，包含网格化管理工作亮点和存在问题。', '[{"name":"网格员工作手册.pdf","url":"#"}]', 'admin', 0, 1, NULL),

('春耕备耕工作检查', '检查各村春耕备耕工作进展情况，了解种子、化肥、农机具等准备情况。', 'visit', 'high', 'pending', 1, 2, '镇农业服务中心', CURDATE(), '请实地查看各村春耕备耕情况，填写检查表，发现问题及时反馈。', '[{"name":"春耕备耕检查表.docx","url":"#"}]', 'admin', 0, 1, NULL),

('疫情防控宣传工作', '组织开展疫情防控知识宣传工作，提高村民防控意识。', 'other', 'medium', 'processing', 1, 2, '镇卫生健康办公室', DATE_ADD(NOW(), INTERVAL 3 DAY), '请制定宣传方案，制作宣传材料，组织宣传活动。', '[{"name":"疫情防控宣传方案.docx","url":"#"}]', 'admin', 0, 1, NULL),

('困难群众慰问活动', '组织对村内困难群众进行慰问，了解实际困难，送去温暖关怀。', 'visit', 'medium', 'pending', 1, 3, '镇民政所', DATE_ADD(NOW(), INTERVAL 12 DAY), '请确定慰问名单，准备慰问物资，做好慰问记录。', '[{"name":"困难群众慰问记录表.docx","url":"#"}]', 'admin', 0, 1, NULL);

