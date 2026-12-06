-- 人员信息检索视图
-- 将户籍管理表与所有附表进行LEFT JOIN，方便动态查询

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
LEFT JOIN farmer f ON BINARY hr.id_card = BINARY f.id_card AND f.is_deleted = 0
LEFT JOIN party_member pm ON BINARY hr.id_card = BINARY pm.id_card AND pm.deleted = 0
LEFT JOIN veteran vet ON BINARY hr.id_card = BINARY vet.id_card AND vet.deleted = 0
LEFT JOIN disabled_person dp ON BINARY hr.id_card = BINARY dp.id_number AND dp.deleted = 0
LEFT JOIN elderly e ON BINARY hr.id_card = BINARY e.id_number AND e.deleted = 0
LEFT JOIN left_behind_child lbc ON BINARY hr.id_card = BINARY lbc.id_number AND lbc.deleted = 0
LEFT JOIN family fam ON BINARY hr.id_card = BINARY fam.householder_id_card AND fam.is_deleted = 0
WHERE hr.is_deleted = 0;

