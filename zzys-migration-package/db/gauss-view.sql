CREATE VIEW v_person_search AS
SELECT hr.id AS id, hr.id_card AS id_card, hr.name AS name, hr.gender AS gender,
  hr.birth_date AS birth_date, hr.age AS age, hr.nationality AS nationality,
  hr.education AS education, hr.marital_status AS marital_status,
  hr.political_status AS political_status, hr.phone AS phone, hr.address AS address,
  hr.household_address AS household_address, hr.household_type AS household_type,
  hr.health_status AS health_status, hr.occupation AS occupation,
  hr.work_unit AS work_unit, hr.income_level AS income_level,
  hr.is_resident AS is_resident, hr.is_migrant AS is_migrant,
  hr.village_id AS village_id, hr.family_id AS family_id, hr.created_time AS created_time,
  f.farmer_name AS farmer_name, f.status AS farmer_status, f.job_role AS job_role,
  f.professional_title AS professional_title, f.special_skill AS special_skill,
  f.education AS farmer_education,
  pm.name AS party_member_name, pm.branch AS party_branch, pm.position AS party_position,
  pm.party_age AS party_age, pm.join_type AS join_type, pm.work_status AS work_status,
  pm.party_group AS party_group, pm.status AS party_status,
  vet.name AS veteran_name, vet.service_type AS service_type,
  vet.settlement_type AS settlement_type, vet.has_merit AS has_merit,
  vet.military_branch AS military_branch, vet.military_type AS military_type,
  vet.service_years AS service_years, vet.employment_status AS veteran_employment_status,
  dp.name AS disabled_name, dp.disability_type AS disability_type,
  dp.disability_level AS disability_level, dp.attention_level AS disabled_attention_level,
  dp.self_care AS disabled_self_care, dp.employment_status AS disabled_employment_status,
  dp.subsidy_type AS disabled_subsidy_type,
  e.name AS elderly_name, e.self_care AS elderly_self_care,
  e.attention_level AS elderly_attention_level, e.health_status AS elderly_health_status,
  e.medical_insurance AS medical_insurance, e.chronic_diseases AS chronic_diseases,
  lbc.name AS child_name, lbc.school_name AS school_name, lbc.grade AS grade,
  lbc.attention_level AS child_attention_level, lbc.guardian_relation AS guardian_relation,
  lbc.father_name AS father_name, lbc.mother_name AS mother_name,
  fam.family_name AS family_name, fam.household_type AS family_household_type,
  fam.poverty_status AS poverty_status, fam.income_source AS income_source,
  fam.family_population AS family_population, fam.annual_income AS annual_income,
  fam.land_total_area AS land_total_area
FROM household_registration hr
LEFT JOIN farmer f ON hr.id_card = f.id_card AND f.is_deleted = 0
LEFT JOIN party_member pm ON hr.id_card = pm.id_card AND pm.deleted = 0
LEFT JOIN veteran vet ON hr.id_card = vet.id_card AND vet.deleted = 0
LEFT JOIN disabled_person dp ON hr.id_card = dp.id_number AND dp.deleted = 0
LEFT JOIN elderly e ON hr.id_card = e.id_number AND e.deleted = 0
LEFT JOIN left_behind_child lbc ON hr.id_card = lbc.id_number AND lbc.deleted = 0
LEFT JOIN family fam ON hr.id_card = fam.householder_id_card AND fam.is_deleted = 0
WHERE hr.is_deleted = 0;
