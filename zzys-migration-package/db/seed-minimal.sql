-- ---------------------------------------------------------------------------
-- 最小主数据种子（补齐 gauss-data.sql 中缺失的基础表，便于演示/联调）
-- 依赖：先执行 gauss-schema.sql -> gauss-data.sql -> gauss-view.sql
-- 说明：gauss-data.sql 中企业/农场/车辆/退役军人的 village_id 为 1001，
--       故这里用 id=1001 建村，保持关联一致；并把 admin 的 village_id 对齐。
-- 全部文本为正确 UTF-8；若先加载了乱码版 gauss-data.sql，请在加载完后再跑
-- tools/fix_encoding.py（只修乱码，不动本文件）。
-- ---------------------------------------------------------------------------
BEGIN;

-- 部门（id=1 与种子 sys_users.department_id=1 对齐）
INSERT INTO sys_departments
 (id, created_by, created_time, is_deleted, updated_by, updated_time, version,
  address, contact_phone, department_code, department_leader, department_level,
  department_name, department_type, description, parent_id, sort_order, status)
VALUES
 (1,'system',CURRENT_TIMESTAMP,false,'system',CURRENT_TIMESTAMP,0,
  '下曲镇便民服务中心','0357-1234567','BM001','王主任',1,
  '便民服务中心','SERVICE','面向群众的便民服务窗口',NULL,1,'ACTIVE'),
 (2,'system',CURRENT_TIMESTAMP,false,'system',CURRENT_TIMESTAMP,0,
  '下曲镇党群服务中心','0357-1234568','BM002','李主任',1,
  '党群服务中心','SERVICE','党员管理与党群服务',NULL,2,'ACTIVE'),
 (3,'system',CURRENT_TIMESTAMP,false,'system',CURRENT_TIMESTAMP,0,
  '下曲镇退役军人服务站','0357-1234569','BM003','张站长',1,
  '退役军人服务站','SERVICE','退役军人服务与优抚',NULL,3,'ACTIVE'),
 (4,'system',CURRENT_TIMESTAMP,false,'system',CURRENT_TIMESTAMP,0,
  '下曲镇社会事务办公室','0357-1234570','BM004','赵主任',1,
  '社会事务办公室','ADMINISTRATIVE','综合治理、应急、民政',NULL,4,'ACTIVE'),
 (5,'system',CURRENT_TIMESTAMP,false,'system',CURRENT_TIMESTAMP,0,
  '下曲镇行政执法办公室','0357-1234571','BM005','钱队长',1,
  '行政执法办公室','ADMINISTRATIVE','行政执法与检查',NULL,5,'ACTIVE'),
 (6,'system',CURRENT_TIMESTAMP,false,'system',CURRENT_TIMESTAMP,0,
  '下曲镇经济发展办公室','0357-1234572','BM006','孙主任',1,
  '经济发展办公室','ADMINISTRATIVE','经济规划与招商引资',NULL,6,'ACTIVE');

-- 村（id=1001，匹配 gauss-data 中企业的 village_id）
INSERT INTO village_info
 (id, created_by, created_time, is_deleted, updated_by, updated_time, version,
  annual_income, arable_land, area, description, forest_land, household_count,
  latitude, leader_phone, location, longitude, main_industry, party_secretary,
  per_capita_income, population, postal_code, remark, specialty_products,
  town_id, village_code, village_leader, village_name, village_type, water_area)
VALUES
 (1001,'system',CURRENT_TIMESTAMP,false,'system',CURRENT_TIMESTAMP,0,
  3200.00,2100.00,3.20,'下曲镇幸福村',120.00,120,
  35.123456,'13800000001','下曲镇幸福村',111.123456,'种植业','张书记',
  1.80,480,'041000',NULL,'苹果、玉米',
  1,'C001','李村长','幸福村','ADMINISTRATIVE',15.00);

-- 让管理员归属到该村（部门 id=1 已建）
UPDATE sys_users SET village_id = 1001 WHERE username IN ('admin','admin2');

-- 家庭
INSERT INTO family
 (id, family_name, householder_id_card, family_address, household_type,
  family_population, farming_population, labor_force_count, family_phone,
  emergency_contact, annual_income, income_source, land_total_area, land_type,
  poverty_status, cooperative_id, village, village_id, remark,
  created_by, created_time, updated_by, updated_time, is_deleted, version)
VALUES
 (1,'张自强家庭','330102198005150012','幸福村东区12号','农业家庭户',4,3,2,
  '13812345678','张丽',60000.00,'种植+务工',12.50,'耕地','非贫困',NULL,'幸福村',1001,NULL,
  'system',CURRENT_TIMESTAMP,'system',CURRENT_TIMESTAMP,0,0),
 (2,'张三家庭','110101197601011234','幸福村中心区8号','农业家庭户',3,2,2,
  '13800138001','李小红',48000.00,'种植',9.80,'耕地','非贫困',NULL,'幸福村',1001,NULL,
  'system',CURRENT_TIMESTAMP,'system',CURRENT_TIMESTAMP,0,0),
 (3,'王大爷家庭','330102194605100012','幸福村东区5号','农业家庭户',2,1,1,
  '13698765432','王小明',26000.00,'养老金+种植',5.60,'耕地','非贫困',NULL,'幸福村',1001,NULL,
  'system',CURRENT_TIMESTAMP,'system',CURRENT_TIMESTAMP,0,0);

-- 农户
INSERT INTO farmer
 (id, family_id, farmer_name, id_card, gender, birth_date, education,
  health_status, marital_status, phone, professional_title, special_skill,
  job_role, status, village_id, remark,
  created_by, created_time, updated_by, updated_time, is_deleted, version)
VALUES
 (1,1,'张自强','330102198005150012','男','1980-05-15 00:00:00','大专','良好','已婚',
  '13812345678','高级农艺师','农机操作','种植大户',1,1001,NULL,
  'system',CURRENT_TIMESTAMP,'system',CURRENT_TIMESTAMP,0,0),
 (2,2,'张三','110101197601011234','男','1976-01-01 00:00:00','本科','良好','已婚',
  '13800138001','农艺师','果树管理','合作社成员',1,1001,NULL,
  'system',CURRENT_TIMESTAMP,'system',CURRENT_TIMESTAMP,0,0),
 (3,3,'王大爷','330102194605100012','男','1946-05-10 00:00:00','小学','一般','丧偶',
  '13698765432',NULL,NULL,'普通农户',1,1001,NULL,
  'system',CURRENT_TIMESTAMP,'system',CURRENT_TIMESTAMP,0,0);

-- 农田
INSERT INTO field
 (id, field_name, farmer_id, location_code, land_type, soil_type, field_area,
  right_type, right_term, main_crop, planting_cycle, soil_moisture, irrigation_type,
  subsidy_status, village_id, remark,
  created_by, created_time, updated_by, updated_time, is_deleted, version)
VALUES
 (1,'幸福村东片田',1,'DY-001','耕地','壤土',5.20,'承包','30年','玉米','一年两熟',18.50,'滴灌','已申请',1001,NULL,
  'system',CURRENT_TIMESTAMP,'system',CURRENT_TIMESTAMP,0,0),
 (2,'幸福村西片田',2,'DY-002','耕地','壤土',4.80,'承包','30年','小麦','一年两熟',17.20,'漫灌','已申请',1001,NULL,
  'system',CURRENT_TIMESTAMP,'system',CURRENT_TIMESTAMP,0,0),
 (3,'幸福村南片田',3,'DY-003','园地','沙壤土',3.10,'承包','30年','苹果','一年一熟',16.00,'滴灌','未申请',1001,NULL,
  'system',CURRENT_TIMESTAMP,'system',CURRENT_TIMESTAMP,0,0);

-- 户籍（id_card 与既有党员/退役军人/残疾/老人/留守儿童种子对齐，保证 v_person_search 能联出数据）
INSERT INTO household_registration
 (id, id_card, name, gender, birth_date, age, nationality, education,
  marital_status, political_status, phone, address, household_address,
  household_type, health_status, occupation, work_unit, income_level,
  is_resident, is_migrant, relationship_with_householder, is_householder,
  family_id, village_id, remark,
  created_by, created_time, updated_by, updated_time, is_deleted, version)
VALUES
 (1,'330102198005150012','张自强','男','1980-05-15',45,'汉族','大专',
  '已婚','中共党员','13812345678','幸福村东区12号','幸福村东区12号',
  '农业家庭户','良好','农民','幸福村农业合作社','中等',
  1,0,'户主',1,1,1001,NULL,'system',CURRENT_TIMESTAMP,'system',CURRENT_TIMESTAMP,0,0),
 (2,'110101197601011234','张三','男','1976-01-01',49,'汉族','本科',
  '已婚','中共党员','13800138001','幸福村中心区8号','幸福村中心区8号',
  '农业家庭户','良好','农民','幸福村农业合作社','中等',
  1,0,'户主',1,2,1001,NULL,'system',CURRENT_TIMESTAMP,'system',CURRENT_TIMESTAMP,0,0),
 (3,'330102194605100012','王大爷','男','1946-05-10',78,'汉族','小学',
  '丧偶','群众','13698765432','幸福村东区5号','幸福村东区5号',
  '农业家庭户','一般','农民',NULL,'偏低',
  1,0,'户主',1,3,1001,NULL,'system',CURRENT_TIMESTAMP,'system',CURRENT_TIMESTAMP,0,0),
 (4,'330102197903150012','张大明','男','1979-03-15',45,'汉族','初中',
  '已婚','群众','13812345678','幸福村东区12号','幸福村东区12号',
  '农业家庭户','残疾','农民',NULL,'偏低',
  1,0,'配偶',0,1,1001,NULL,'system',CURRENT_TIMESTAMP,'system',CURRENT_TIMESTAMP,0,0),
 (5,'330102201405150012','小明','男','2014-05-15',10,'汉族','小学',
  '未婚','群众','13812345678','幸福村东区12号','幸福村东区12号',
  '农业家庭户','良好','学生','幸福村小学',NULL,
  1,0,'子女',0,1,1001,NULL,'system',CURRENT_TIMESTAMP,'system',CURRENT_TIMESTAMP,0,0),
 (6,'330102199001010011','李小红','女','1990-01-01',34,'汉族','本科',
  '已婚','群众','13800000002','幸福村中心区8号','幸福村中心区8号',
  '农业家庭户','良好','农民',NULL,'中等',
  1,0,'配偶',0,2,1001,NULL,'system',CURRENT_TIMESTAMP,'system',CURRENT_TIMESTAMP,0,0),
 (7,'330102198506151234','赵六','女','1985-06-15',39,'汉族','本科',
  '已婚','中共党员','13600136001','幸福村东区5号','幸福村东区5号',
  '农业家庭户','良好','教师','幸福村小学','中等',
  1,0,'子女',0,3,1001,NULL,'system',CURRENT_TIMESTAMP,'system',CURRENT_TIMESTAMP,0,0),
 (8,'330102199208201234','钱七','女','1992-08-20',32,'汉族','研究生',
  '未婚','中共党员','13500135001','幸福村东区5号','幸福村东区5号',
  '农业家庭户','良好','医生','下曲镇卫生院','较高',
  1,0,'亲属',0,3,1001,NULL,'system',CURRENT_TIMESTAMP,'system',CURRENT_TIMESTAMP,0,0);

-- 重置刚插入表的序列
SELECT setval('sys_departments_id_seq', (SELECT MAX(id) FROM sys_departments));
SELECT setval('village_info_id_seq', (SELECT MAX(id) FROM village_info));
SELECT setval('family_id_seq', (SELECT MAX(id) FROM family));
SELECT setval('farmer_id_seq', (SELECT MAX(id) FROM farmer));
SELECT setval('field_id_seq', (SELECT MAX(id) FROM field));
SELECT setval('household_registration_id_seq', (SELECT MAX(id) FROM household_registration));

COMMIT;
