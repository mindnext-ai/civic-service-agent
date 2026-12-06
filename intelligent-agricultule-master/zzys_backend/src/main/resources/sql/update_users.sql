-- 更新现有用户数据，为它们设置默认的departmentId和villageId
-- 这个脚本用于修复现有用户数据中缺失的departmentId和villageId字段

-- 更新admin用户（超级管理员）
UPDATE sys_users 
SET department_id = 1, village_id = 1, authoritys = ''
WHERE username = 'admin' AND is_deleted = 0;

-- 更新admin2用户（次级管理员）
UPDATE sys_users 
SET department_id = 1, village_id = 1, authoritys = ''
WHERE username = 'admin2' AND is_deleted = 0;

-- 更新其他现有用户，为它们设置默认值
UPDATE sys_users 
SET department_id = 1, village_id = 1, authoritys = ''
WHERE department_id IS NULL AND is_deleted = 0;

-- 确保所有用户都有authoritys字段值（默认为空字符串）
UPDATE sys_users 
SET authoritys = ''
WHERE authoritys IS NULL AND is_deleted = 0;

-- 显示更新结果
SELECT id, username, real_name, department_id, village_id, authoritys, role, status
FROM sys_users 
WHERE is_deleted = 0
ORDER BY id;
