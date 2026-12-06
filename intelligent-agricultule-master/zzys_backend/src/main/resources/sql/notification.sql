-- 系统通知表
CREATE TABLE IF NOT EXISTS `sys_notifications` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` BIGINT NOT NULL COMMENT '接收通知的用户ID',
  `title` VARCHAR(200) NOT NULL COMMENT '通知标题',
  `message` TEXT COMMENT '通知内容',
  `type` VARCHAR(50) COMMENT '通知类型：task(任务)、system(系统)、approval(审批)、reminder(提醒)',
  `related_id` BIGINT COMMENT '关联的业务ID（如任务ID、审批ID等）',
  `is_read` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否已读',
  `read_time` DATETIME COMMENT '阅读时间',
  `created_by` VARCHAR(50) COMMENT '创建人',
  `created_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_by` VARCHAR(50) COMMENT '更新人',
  `updated_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否删除',
  `version` BIGINT DEFAULT 1 COMMENT '版本号',
  PRIMARY KEY (`id`),
  INDEX `idx_user_id` (`user_id`),
  INDEX `idx_read_status` (`is_read`),
  INDEX `idx_created_time` (`created_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统通知表';
