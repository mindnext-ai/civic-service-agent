-- 诊断 village_id 数据一致性问题

-- 1. 检查用户表中的 villageId 值分布
SELECT 
    village_id,
    COUNT(*) as user_count,
    GROUP_CONCAT(username) as usernames
FROM user
GROUP BY village_id
ORDER BY village_id;

-- 2. 检查户籍表中的 village_id 值分布
SELECT 
    village_id,
    COUNT(*) as household_count
FROM household_registration
WHERE is_deleted = 0
GROUP BY village_id
ORDER BY village_id;

-- 3. 检查视图中的 village_id 值分布
SELECT 
    village_id,
    COUNT(*) as view_count
FROM v_person_search
GROUP BY village_id
ORDER BY village_id;

-- 4. 检查当前登录用户（假设用户名为 admin，请根据实际情况修改）
-- SELECT id, username, village_id FROM user WHERE username = 'admin';

