-- 修复 village_id 数据不一致问题
-- 问题：sys_users 表中的 village_id 可能是 1，但 household_registration 表中的 village_id 是 1001

-- 方案1：将 household_registration 表中的 village_id 统一为 1（如果用户表的 village_id 是 1）
-- UPDATE household_registration SET village_id = 1 WHERE village_id = 1001 AND is_deleted = 0;

-- 方案2：将 sys_users 表中的 village_id 统一为 1001（如果数据表的 village_id 是 1001）
-- UPDATE sys_users SET village_id = 1001 WHERE village_id = 1 AND is_deleted = 0;

-- 方案3：检查并显示数据不一致的情况
SELECT 
    'sys_users' as table_name,
    village_id,
    COUNT(*) as count,
    GROUP_CONCAT(username) as usernames
FROM sys_users
WHERE is_deleted = 0
GROUP BY village_id
UNION ALL
SELECT 
    'household_registration' as table_name,
    village_id,
    COUNT(*) as count,
    NULL as usernames
FROM household_registration
WHERE is_deleted = 0
GROUP BY village_id
ORDER BY table_name, village_id;

-- 请根据实际情况选择方案1或方案2执行

