-- Demo content seeds: carousel / news / tasks / notifications (idempotent-ish: skip if table non-empty)
BEGIN;

INSERT INTO sys_carousel (id, title, src, alt, sort_order, status, create_time, update_time, create_by, update_by, deleted)
SELECT 1,'基层政务公开标准化规范化','/image/firstpage_image/基层政务横条.png','基层政务公开',1,1,CURRENT_TIMESTAMP,CURRENT_TIMESTAMP,1,1,0
WHERE NOT EXISTS (SELECT 1 FROM sys_carousel WHERE id=1);
INSERT INTO sys_carousel (id, title, src, alt, sort_order, status, create_time, update_time, create_by, update_by, deleted)
SELECT 2,'慈善代表大会','/image/firstpage_image/慈善代表大会.png','慈善代表大会',2,1,CURRENT_TIMESTAMP,CURRENT_TIMESTAMP,1,1,0
WHERE NOT EXISTS (SELECT 1 FROM sys_carousel WHERE id=2);

INSERT INTO sys_news (id,title,date,category,content,summary,cover_image,view_count,is_top,status,sort_weight,create_time,update_time,create_by,update_by,deleted)
SELECT 1,'下曲镇召开乡村振兴工作推进会','2026-11-20','政务动态','近日，下曲镇召开乡村振兴工作推进会，部署产业发展、人居环境整治和民生保障等重点工作。','乡村振兴工作推进会',NULL,120,1,1,1,CURRENT_TIMESTAMP,CURRENT_TIMESTAMP,1,1,0
WHERE NOT EXISTS (SELECT 1 FROM sys_news WHERE id=1);
INSERT INTO sys_news (id,title,date,category,content,summary,cover_image,view_count,is_top,status,sort_weight,create_time,update_time,create_by,update_by,deleted)
SELECT 2,'便民服务中心推出多项便民举措','2026-11-18','便民服务','便民服务中心优化办事流程，推行“一窗受理、一次办结”，方便群众办事。','便民服务新举措',NULL,88,0,1,2,CURRENT_TIMESTAMP,CURRENT_TIMESTAMP,1,1,0
WHERE NOT EXISTS (SELECT 1 FROM sys_news WHERE id=2);
INSERT INTO sys_news (id,title,date,category,content,summary,cover_image,view_count,is_top,status,sort_weight,create_time,update_time,create_by,update_by,deleted)
SELECT 3,'幸福村开展党员志愿服务活动','2026-11-15','基层党建','幸福村组织党员开展志愿服务，走访慰问困难群众，帮助解决实际困难。','党员志愿服务',NULL,66,0,1,3,CURRENT_TIMESTAMP,CURRENT_TIMESTAMP,1,1,0
WHERE NOT EXISTS (SELECT 1 FROM sys_news WHERE id=3);

INSERT INTO sys_tasks (id,created_by,created_time,is_deleted,updated_by,updated_time,version,assignee_id,attachments,completed_time,completion_notes,creator_id,deadline,description,priority,requirements,source,status,title,type)
SELECT 1,'system',CURRENT_TIMESTAMP,false,'system',CURRENT_TIMESTAMP,0,1,NULL,NULL,NULL,1,CURRENT_TIMESTAMP + INTERVAL '3 days','整理本月民生数据报表',NULL,NULL,'系统','PENDING','整理本月民生数据报表','统计'
WHERE NOT EXISTS (SELECT 1 FROM sys_tasks WHERE id=1);
INSERT INTO sys_tasks (id,created_by,created_time,is_deleted,updated_by,updated_time,version,assignee_id,attachments,completed_time,completion_notes,creator_id,deadline,description,priority,requirements,source,status,title,type)
SELECT 2,'system',CURRENT_TIMESTAMP,false,'system',CURRENT_TIMESTAMP,0,1,NULL,NULL,NULL,1,CURRENT_TIMESTAMP + INTERVAL '1 day','走访慰问困难群众',NULL,NULL,'系统','IN_PROGRESS','走访慰问困难群众','走访'
WHERE NOT EXISTS (SELECT 1 FROM sys_tasks WHERE id=2);
INSERT INTO sys_tasks (id,created_by,created_time,is_deleted,updated_by,updated_time,version,assignee_id,attachments,completed_time,completion_notes,creator_id,deadline,description,priority,requirements,source,status,title,type)
SELECT 3,'system',CURRENT_TIMESTAMP,false,'system',CURRENT_TIMESTAMP,0,1,NULL,CURRENT_TIMESTAMP,'已完成',1,CURRENT_TIMESTAMP - INTERVAL '1 day','完善党员活动台账',NULL,NULL,'系统','COMPLETED','完善党员活动台账','党建'
WHERE NOT EXISTS (SELECT 1 FROM sys_tasks WHERE id=3);

INSERT INTO sys_notifications (id,created_by,created_time,is_deleted,updated_by,updated_time,version,is_read,message,read_time,related_id,title,type,user_id)
SELECT 1,'system',CURRENT_TIMESTAMP,false,'system',CURRENT_TIMESTAMP,0,false,'您有一条新的待办任务：整理本月民生数据报表',NULL,NULL,'新的待办任务','TASK',1
WHERE NOT EXISTS (SELECT 1 FROM sys_notifications WHERE id=1);
INSERT INTO sys_notifications (id,created_by,created_time,is_deleted,updated_by,updated_time,version,is_read,message,read_time,related_id,title,type,user_id)
SELECT 2,'system',CURRENT_TIMESTAMP,false,'system',CURRENT_TIMESTAMP,0,false,'系统将于本周末进行例行维护，请提前保存工作',NULL,NULL,'系统维护通知','SYSTEM',1
WHERE NOT EXISTS (SELECT 1 FROM sys_notifications WHERE id=2);

SELECT setval('sys_carousel_id_seq', GREATEST((SELECT COALESCE(MAX(id),1) FROM sys_carousel),1));
SELECT setval('sys_news_id_seq', GREATEST((SELECT COALESCE(MAX(id),1) FROM sys_news),1));
SELECT setval('sys_tasks_id_seq', GREATEST((SELECT COALESCE(MAX(id),1) FROM sys_tasks),1));
SELECT setval('sys_notifications_id_seq', GREATEST((SELECT COALESCE(MAX(id),1) FROM sys_notifications),1));

COMMIT;
