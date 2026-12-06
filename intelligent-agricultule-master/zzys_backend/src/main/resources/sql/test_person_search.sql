-- 测试查询：检查视图中的village_id值分布
SELECT 
    village_id,
    COUNT(*) as count
FROM v_person_search
GROUP BY village_id
ORDER BY village_id;

-- 测试查询：不带villageId条件
SELECT COUNT(*) as total_count
FROM v_person_search
WHERE name LIKE '%张%';

-- 测试查询：带villageId=1条件
SELECT COUNT(*) as filtered_count
FROM v_person_search
WHERE village_id = 1
  AND name LIKE '%张%';

-- 测试查询：查看前10条数据的village_id
SELECT id, name, village_id
FROM v_person_search
LIMIT 10;

