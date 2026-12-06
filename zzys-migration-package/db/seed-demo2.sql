-- Demo data for previously empty tables: house / statistics_data / sys_user_permissions / upload_file
BEGIN;

INSERT INTO house (id, house_code, address, owner, phone, type, structure, area, floors, build_year, value, status, safety_level, is_dangerous, village_id, created_by, created_time, updated_by, updated_time, is_deleted, version)
SELECT 1,'FW-2024-0001','幸福村东区1号','张自强','13812345678','砖混结构','楼房',120.00,2,2010,25.00,'正常使用','A',0,1001,'system',CURRENT_TIMESTAMP,'system',CURRENT_TIMESTAMP,0,0
WHERE NOT EXISTS (SELECT 1 FROM house WHERE id=1);
INSERT INTO house (id, house_code, address, owner, phone, type, structure, area, floors, build_year, value, status, safety_level, is_dangerous, village_id, created_by, created_time, updated_by, updated_time, is_deleted, version)
SELECT 2,'FW-2024-0002','幸福村西区8号','李小红','13800000002','砖木结构','平房',80.00,1,2005,12.50,'正常使用','B',0,1001,'system',CURRENT_TIMESTAMP,'system',CURRENT_TIMESTAMP,0,0
WHERE NOT EXISTS (SELECT 1 FROM house WHERE id=2);

INSERT INTO statistics_data (id, stat_type, stat_category, stat_name, stat_value, stat_unit, stat_period, is_public, stat_date, created_time, updated_time, is_deleted, version)
SELECT 1,'service','便民服务','本月便民服务办理件数',156,'件','2026-11',true,CURRENT_TIMESTAMP,CURRENT_TIMESTAMP,CURRENT_TIMESTAMP,false,0
WHERE NOT EXISTS (SELECT 1 FROM statistics_data WHERE id=1);
INSERT INTO statistics_data (id, stat_type, stat_category, stat_name, stat_value, stat_unit, stat_period, is_public, stat_date, created_time, updated_time, is_deleted, version)
SELECT 2,'service','民政服务','低保办理件数',45,'件','2026-11',true,CURRENT_TIMESTAMP,CURRENT_TIMESTAMP,CURRENT_TIMESTAMP,false,0
WHERE NOT EXISTS (SELECT 1 FROM statistics_data WHERE id=2);
INSERT INTO statistics_data (id, stat_type, stat_category, stat_name, stat_value, stat_unit, stat_period, is_public, stat_date, created_time, updated_time, is_deleted, version)
SELECT 3,'economy','经济发展','农业产值',1200,'万元','2026',true,CURRENT_TIMESTAMP,CURRENT_TIMESTAMP,CURRENT_TIMESTAMP,false,0
WHERE NOT EXISTS (SELECT 1 FROM statistics_data WHERE id=3);

INSERT INTO sys_user_permissions (id, created_by, created_time, is_deleted, updated_by, updated_time, version, department_id, expire_time, granted_by, granted_time, permission_status, permission_type, remark, user_id, village_id)
SELECT 1,'system',CURRENT_TIMESTAMP,false,'system',CURRENT_TIMESTAMP,0,1,NULL,'system',CURRENT_TIMESTAMP,'ACTIVE','FILE_VIEW','演示：文件查看权限',1,NULL
WHERE NOT EXISTS (SELECT 1 FROM sys_user_permissions WHERE id=1);

INSERT INTO upload_file (id, name, user_name, create_time, address, authority)
SELECT 1,'演示文档.txt','admin',CURRENT_TIMESTAMP,'demo_upload.txt','public'
WHERE NOT EXISTS (SELECT 1 FROM upload_file WHERE id=1);

SELECT setval('house_id_seq', GREATEST((SELECT COALESCE(MAX(id),1) FROM house),1));
SELECT setval('statistics_data_id_seq', GREATEST((SELECT COALESCE(MAX(id),1) FROM statistics_data),1));
SELECT setval('sys_user_permissions_id_seq', GREATEST((SELECT COALESCE(MAX(id),1) FROM sys_user_permissions),1));
SELECT setval('upload_file_id_seq', GREATEST((SELECT COALESCE(MAX(id),1) FROM upload_file),1));

COMMIT;
