# 人员信息检索视图使用说明

## 视图创建

在使用人员信息检索功能之前，需要先创建视图 `v_person_search`。

### 创建步骤

1. 执行SQL脚本创建视图：
   ```sql
   -- 执行文件：src/main/resources/sql/person_search_view.sql
   ```

2. 或者直接在数据库中执行：
   ```sql
   DROP VIEW IF EXISTS v_person_search;
   
   CREATE VIEW v_person_search AS
   SELECT 
       -- 主表字段（户籍管理）
       hr.id,
       hr.id_card,
       hr.name,
       hr.gender,
       hr.birth_date,
       hr.age,
       hr.nationality,
       hr.education,
       hr.marital_status,
       hr.political_status,
       hr.phone,
       hr.address,
       hr.household_address,
       hr.household_type,
       hr.health_status,
       hr.occupation,
       hr.work_unit,
       hr.income_level,
       hr.is_resident,
       hr.is_migrant,
       hr.village_id,
       hr.family_id,
       hr.created_time,
       
       -- 农民信息字段
       f.farmer_name,
       f.status as farmer_status,
       f.job_role,
       f.professional_title,
       f.special_skill,
       f.education as farmer_education,
       
       -- 党员信息字段
       pm.name as party_member_name,
       pm.branch as party_branch,
       pm.position as party_position,
       pm.party_age,
       pm.join_type,
       pm.work_status,
       pm.party_group,
       pm.status as party_status,
       
       -- 退役军人信息字段
       vet.name as veteran_name,
       vet.service_type,
       vet.settlement_type,
       vet.has_merit,
       vet.military_branch,
       vet.military_type,
       vet.service_years,
       vet.employment_status as veteran_employment_status,
       
       -- 残疾人士信息字段
       dp.name as disabled_name,
       dp.disability_type,
       dp.disability_level,
       dp.attention_level as disabled_attention_level,
       dp.self_care as disabled_self_care,
       dp.employment_status as disabled_employment_status,
       dp.subsidy_type as disabled_subsidy_type,
       
       -- 孤寡老人信息字段
       e.name as elderly_name,
       e.self_care as elderly_self_care,
       e.attention_level as elderly_attention_level,
       e.health_status as elderly_health_status,
       e.medical_insurance,
       e.chronic_diseases,
       
       -- 留守儿童信息字段
       lbc.name as child_name,
       lbc.school_name,
       lbc.grade,
       lbc.attention_level as child_attention_level,
       lbc.guardian_relation,
       lbc.father_name,
       lbc.mother_name,
       
       -- 家庭信息字段
       fam.family_name,
       fam.household_type as family_household_type,
       fam.poverty_status,
       fam.income_source,
       fam.family_population,
       fam.annual_income,
       fam.land_total_area
       
   FROM household_registration hr
   LEFT JOIN farmer f ON hr.id_card = f.id_card AND f.is_deleted = 0
   LEFT JOIN party_member pm ON hr.id_card = pm.id_card AND pm.deleted = 0
   LEFT JOIN veteran vet ON hr.id_card = vet.id_card AND vet.deleted = 0
   LEFT JOIN disabled_person dp ON hr.id_card = dp.id_number AND dp.deleted = 0
   LEFT JOIN elderly e ON hr.id_card = e.id_number AND e.deleted = 0
   LEFT JOIN left_behind_child lbc ON hr.id_card = lbc.id_number AND lbc.deleted = 0
   LEFT JOIN family fam ON hr.id_card = fam.householder_id_card AND fam.is_deleted = 0
   WHERE hr.is_deleted = 0;
   ```

## 视图优势

1. **简化SQL**：不需要在每次查询时都写复杂的JOIN语句
2. **提高性能**：视图可以预编译，查询效率更高
3. **易于维护**：所有关联逻辑集中在一个地方
4. **动态查询**：支持任意字段组合和条件筛选

## 注意事项

1. 视图中的village_id字段来自主表（household_registration），用于数据隔离
2. 视图会自动过滤已删除的记录（is_deleted = 0）
3. 如果附表数据不存在，相关字段会返回NULL
4. 视图不支持直接修改数据，只能用于查询

