-- openGauss schema converted from MySQL zzys_db mysqldump
-- tables: 38, indexes: 147, fks: 9

CREATE SEQUENCE disabled_person_id_seq;
CREATE SEQUENCE elderly_id_seq;
CREATE SEQUENCE enterprise_id_seq;
CREATE SEQUENCE family_id_seq;
CREATE SEQUENCE farm_id_seq;
CREATE SEQUENCE farmer_id_seq;
CREATE SEQUENCE field_id_seq;
CREATE SEQUENCE heating_fee_bill_id_seq;
CREATE SEQUENCE house_id_seq;
CREATE SEQUENCE household_registration_id_seq;
CREATE SEQUENCE job_application_id_seq;
CREATE SEQUENCE job_post_id_seq;
CREATE SEQUENCE land_contract_fee_bill_id_seq;
CREATE SEQUENCE land_irrigation_fee_bill_id_seq;
CREATE SEQUENCE left_behind_child_id_seq;
CREATE SEQUENCE login_logs_id_seq;
CREATE SEQUENCE medical_fee_bill_id_seq;
CREATE SEQUENCE party_activity_id_seq;
CREATE SEQUENCE party_activity_attendance_id_seq;
CREATE SEQUENCE party_dues_payment_id_seq;
CREATE SEQUENCE party_member_id_seq;
CREATE SEQUENCE resident_info_id_seq;
CREATE SEQUENCE residents_id_seq;
CREATE SEQUENCE sanitary_fee_bill_id_seq;
CREATE SEQUENCE statistics_id_seq;
CREATE SEQUENCE statistics_data_id_seq;
CREATE SEQUENCE sys_carousel_id_seq;
CREATE SEQUENCE sys_departments_id_seq;
CREATE SEQUENCE sys_news_id_seq;
CREATE SEQUENCE sys_notifications_id_seq;
CREATE SEQUENCE sys_tasks_id_seq;
CREATE SEQUENCE sys_user_permissions_id_seq;
CREATE SEQUENCE sys_users_id_seq;
CREATE SEQUENCE upload_file_id_seq;
CREATE SEQUENCE vehicle_id_seq;
CREATE SEQUENCE veteran_id_seq;
CREATE SEQUENCE village_info_id_seq;
CREATE SEQUENCE water_fee_bill_id_seq;
CREATE SEQUENCE file_versions_id_seq;

CREATE TABLE disabled_person (
  id bigint DEFAULT nextval('disabled_person_id_seq') NOT NULL,
  name varchar(50) NOT NULL,
  gender varchar(10) NOT NULL,
  age integer NOT NULL,
  birthdate varchar(20) DEFAULT NULL,
  id_number varchar(20) DEFAULT NULL,
  registered_address varchar(200) DEFAULT NULL,
  address varchar(200) DEFAULT NULL,
  phone varchar(20) DEFAULT NULL,
  photo varchar(500) DEFAULT NULL,
  disability_type varchar(50) DEFAULT NULL,
  disability_level varchar(10) DEFAULT NULL,
  disability_card_number varchar(50) DEFAULT NULL,
  disability_cause varchar(100) DEFAULT NULL,
  disability_description varchar(200) DEFAULT NULL,
  medical_needs varchar(200) DEFAULT NULL,
  assistive_devices varchar(200) DEFAULT NULL,
  self_care varchar(20) DEFAULT NULL,
  employment_status varchar(20) DEFAULT NULL,
  employer varchar(100) DEFAULT NULL,
  job_position varchar(100) DEFAULT NULL,
  monthly_income decimal(10,2) DEFAULT NULL,
  subsidy_type varchar(50) DEFAULT NULL,
  subsidy_amount decimal(10,2) DEFAULT NULL,
  attention_level varchar(10) DEFAULT NULL,
  attention_reason varchar(500) DEFAULT NULL,
  support_person varchar(100) DEFAULT NULL,
  support_person_phone varchar(20) DEFAULT NULL,
  emergency_contact varchar(100) DEFAULT NULL,
  emergency_phone varchar(20) DEFAULT NULL,
  remarks text,
  create_time timestamp DEFAULT CURRENT_TIMESTAMP,
  update_time timestamp DEFAULT CURRENT_TIMESTAMP,
  create_by varchar(50) DEFAULT NULL,
  update_by varchar(50) DEFAULT NULL,
  deleted smallint DEFAULT '0',
  PRIMARY KEY (id)
);
CREATE TABLE elderly (
  id bigint DEFAULT nextval('elderly_id_seq') NOT NULL,
  name varchar(50) NOT NULL,
  gender varchar(10) NOT NULL,
  age integer NOT NULL,
  birthdate varchar(20) DEFAULT NULL,
  id_number varchar(20) DEFAULT NULL,
  registered_address varchar(200) DEFAULT NULL,
  address varchar(200) DEFAULT NULL,
  phone varchar(20) DEFAULT NULL,
  photo varchar(500) DEFAULT NULL,
  self_care varchar(20) DEFAULT NULL,
  health_status varchar(20) DEFAULT NULL,
  chronic_diseases varchar(500) DEFAULT NULL,
  medications varchar(500) DEFAULT NULL,
  medical_insurance varchar(50) DEFAULT NULL,
  medical_insurance_number varchar(50) DEFAULT NULL,
  emergency_contact varchar(100) DEFAULT NULL,
  emergency_phone varchar(20) DEFAULT NULL,
  attention_level varchar(10) DEFAULT NULL,
  attention_reason varchar(500) DEFAULT NULL,
  support_person varchar(100) DEFAULT NULL,
  support_person_phone varchar(20) DEFAULT NULL,
  subsidy_type varchar(50) DEFAULT NULL,
  subsidy_amount decimal(10,2) DEFAULT NULL,
  remarks text,
  create_time timestamp DEFAULT CURRENT_TIMESTAMP,
  update_time timestamp DEFAULT CURRENT_TIMESTAMP,
  create_by varchar(50) DEFAULT NULL,
  update_by varchar(50) DEFAULT NULL,
  deleted smallint DEFAULT '0',
  PRIMARY KEY (id)
);
CREATE TABLE enterprise (
  id bigint DEFAULT nextval('enterprise_id_seq') NOT NULL,
  enterprise_code varchar(50) DEFAULT NULL,
  name varchar(255) NOT NULL,
  legal_person varchar(100) NOT NULL,
  phone varchar(20) NOT NULL,
  industry varchar(32) NOT NULL,
  registered_capital decimal(12,2) NOT NULL DEFAULT '0.00',
  employee_count integer NOT NULL DEFAULT '0',
  address varchar(255) NOT NULL,
  register_date date NOT NULL,
  status varchar(32) NOT NULL DEFAULT 'æ­£å¸¸ç»è¥',
  annual_revenue decimal(12,2) DEFAULT NULL,
  business_license varchar(100) DEFAULT NULL,
  tax_number varchar(100) DEFAULT NULL,
  organization_code varchar(100) DEFAULT NULL,
  credit_code varchar(100) DEFAULT NULL,
  business_scope text,
  is_high_tech smallint DEFAULT '0',
  image_url varchar(255) DEFAULT NULL,
  remarks text,
  village_id bigint DEFAULT NULL,
  created_by varchar(64) DEFAULT NULL,
  created_time timestamp DEFAULT CURRENT_TIMESTAMP,
  updated_by varchar(64) DEFAULT NULL,
  updated_time timestamp DEFAULT CURRENT_TIMESTAMP,
  is_deleted smallint NOT NULL DEFAULT '0',
  version integer NOT NULL DEFAULT '0',
  PRIMARY KEY (id)
);
CREATE TABLE family (
  id bigint DEFAULT nextval('family_id_seq') NOT NULL,
  family_name varchar(255) DEFAULT NULL,
  householder_id_card varchar(255) DEFAULT NULL,
  family_address varchar(255) DEFAULT NULL,
  household_type varchar(255) DEFAULT NULL,
  family_population integer DEFAULT NULL,
  farming_population integer DEFAULT NULL,
  labor_force_count integer DEFAULT NULL,
  family_phone varchar(255) DEFAULT NULL,
  emergency_contact varchar(255) DEFAULT NULL,
  annual_income decimal(14,2) DEFAULT NULL,
  income_source varchar(255) DEFAULT NULL,
  land_total_area decimal(14,2) DEFAULT NULL,
  land_type varchar(255) DEFAULT NULL,
  poverty_status varchar(255) DEFAULT NULL,
  cooperative_id bigint DEFAULT NULL,
  village varchar(255) DEFAULT NULL,
  village_id bigint DEFAULT NULL,
  remark varchar(255) DEFAULT NULL,
  created_by varchar(255) DEFAULT NULL,
  created_time timestamp DEFAULT NULL,
  updated_by varchar(255) DEFAULT NULL,
  updated_time timestamp DEFAULT NULL,
  is_deleted integer DEFAULT NULL,
  version bigint DEFAULT NULL,
  PRIMARY KEY (id)
);
CREATE TABLE farm (
  id bigint DEFAULT nextval('farm_id_seq') NOT NULL,
  farm_code varchar(50) DEFAULT NULL,
  name varchar(255) NOT NULL,
  farmer varchar(100) NOT NULL,
  phone varchar(20) NOT NULL,
  type varchar(32) NOT NULL,
  animal_count integer NOT NULL DEFAULT '0',
  farm_area decimal(10,2) NOT NULL DEFAULT '0.00',
  address varchar(255) NOT NULL,
  register_date date NOT NULL,
  status varchar(32) NOT NULL DEFAULT 'æ­£å¸¸ç»è¥',
  annual_output decimal(12,2) DEFAULT NULL,
  is_standard smallint DEFAULT '0',
  environmental_facility varchar(32) DEFAULT NULL,
  business_license varchar(100) DEFAULT NULL,
  health_certificate varchar(100) DEFAULT NULL,
  breeding_permit varchar(100) DEFAULT NULL,
  feed_type varchar(100) DEFAULT NULL,
  vaccination_status varchar(100) DEFAULT NULL,
  disease_prevention varchar(255) DEFAULT NULL,
  image_url varchar(255) DEFAULT NULL,
  remarks text,
  village_id bigint DEFAULT NULL,
  created_by varchar(64) DEFAULT NULL,
  created_time timestamp DEFAULT CURRENT_TIMESTAMP,
  updated_by varchar(64) DEFAULT NULL,
  updated_time timestamp DEFAULT CURRENT_TIMESTAMP,
  is_deleted smallint NOT NULL DEFAULT '0',
  version integer NOT NULL DEFAULT '0',
  PRIMARY KEY (id)
);
CREATE TABLE farmer (
  id bigint DEFAULT nextval('farmer_id_seq') NOT NULL,
  family_id bigint DEFAULT NULL,
  farmer_name varchar(255) DEFAULT NULL,
  id_card varchar(255) DEFAULT NULL,
  gender varchar(255) DEFAULT NULL,
  birth_date timestamp DEFAULT NULL,
  education varchar(255) DEFAULT NULL,
  health_status varchar(255) DEFAULT NULL,
  marital_status varchar(255) DEFAULT NULL,
  phone varchar(255) DEFAULT NULL,
  professional_title varchar(255) DEFAULT NULL,
  special_skill varchar(255) DEFAULT NULL,
  job_role varchar(255) DEFAULT NULL,
  join_coop_time timestamp DEFAULT NULL,
  share_amount decimal(14,2) DEFAULT NULL,
  service_record varchar(255) DEFAULT NULL,
  contribution_grade varchar(255) DEFAULT NULL,
  status integer DEFAULT NULL,
  village_id bigint DEFAULT NULL,
  remark varchar(255) DEFAULT NULL,
  created_by varchar(255) DEFAULT NULL,
  created_time timestamp DEFAULT NULL,
  updated_by varchar(255) DEFAULT NULL,
  updated_time timestamp DEFAULT NULL,
  is_deleted integer DEFAULT NULL,
  version integer DEFAULT NULL,
  PRIMARY KEY (id)
);
CREATE TABLE field (
  id bigint DEFAULT nextval('field_id_seq') NOT NULL,
  field_name varchar(255) DEFAULT NULL,
  farmer_id bigint DEFAULT NULL,
  location_code varchar(255) DEFAULT NULL,
  land_type varchar(255) DEFAULT NULL,
  soil_type varchar(255) DEFAULT NULL,
  field_area decimal(14,2) DEFAULT NULL,
  right_type varchar(255) DEFAULT NULL,
  right_term varchar(255) DEFAULT NULL,
  main_crop varchar(255) DEFAULT NULL,
  planting_cycle varchar(255) DEFAULT NULL,
  soil_moisture decimal(14,2) DEFAULT NULL,
  irrigation_type varchar(255) DEFAULT NULL,
  subsidy_status varchar(255) DEFAULT NULL,
  monitor_device_id varchar(255) DEFAULT NULL,
  last_inspect_time timestamp DEFAULT NULL,
  fertilizer_record varchar(255) DEFAULT NULL,
  disaster_record varchar(255) DEFAULT NULL,
  village_id bigint DEFAULT NULL,
  remark varchar(255) DEFAULT NULL,
  created_by varchar(255) DEFAULT NULL,
  created_time timestamp DEFAULT NULL,
  updated_by varchar(255) DEFAULT NULL,
  updated_time timestamp DEFAULT NULL,
  is_deleted integer DEFAULT NULL,
  version bigint DEFAULT NULL,
  PRIMARY KEY (id)
);
CREATE TABLE heating_fee_bill (
  id bigint DEFAULT nextval('heating_fee_bill_id_seq') NOT NULL,
  family_id bigint NOT NULL,
  bill_year integer NOT NULL,
  payment_status varchar(20) NOT NULL DEFAULT 'æœªç¼´è´¹',
  payment_date date DEFAULT NULL,
  remarks text,
  create_by varchar(50) DEFAULT NULL,
  create_time timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  update_by varchar(50) DEFAULT NULL,
  update_time timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  is_deleted smallint NOT NULL DEFAULT '0',
  PRIMARY KEY (id)
);
CREATE TABLE house (
  id bigint DEFAULT nextval('house_id_seq') NOT NULL,
  house_code varchar(50) DEFAULT NULL,
  address varchar(255) NOT NULL,
  owner varchar(100) NOT NULL,
  phone varchar(20) NOT NULL,
  type varchar(32) NOT NULL,
  structure varchar(32) NOT NULL,
  area decimal(10,2) NOT NULL DEFAULT '0.00',
  floors integer NOT NULL DEFAULT '1',
  build_year integer NOT NULL,
  value decimal(12,2) NOT NULL DEFAULT '0.00',
  image_url varchar(255) DEFAULT NULL,
  certificate_no varchar(100) DEFAULT NULL,
  certificate_date date DEFAULT NULL,
  property_type varchar(32) DEFAULT NULL,
  property_owner varchar(100) DEFAULT NULL,
  status varchar(32) NOT NULL DEFAULT 'æ­£å¸¸ä½¿ç”¨',
  safety_level varchar(8) DEFAULT NULL,
  is_dangerous smallint DEFAULT '0',
  last_inspection date DEFAULT NULL,
  register_date date DEFAULT NULL,
  remarks text,
  village_id bigint DEFAULT NULL,
  family_id bigint DEFAULT NULL,
  created_by varchar(64) DEFAULT NULL,
  created_time timestamp DEFAULT CURRENT_TIMESTAMP,
  updated_by varchar(64) DEFAULT NULL,
  updated_time timestamp DEFAULT CURRENT_TIMESTAMP,
  is_deleted smallint NOT NULL DEFAULT '0',
  version integer NOT NULL DEFAULT '0',
  PRIMARY KEY (id)
);
CREATE TABLE household_registration (
  id bigint DEFAULT nextval('household_registration_id_seq') NOT NULL,
  id_card varchar(255) DEFAULT NULL,
  name varchar(255) DEFAULT NULL,
  gender varchar(255) DEFAULT NULL,
  birth_date date DEFAULT NULL,
  age integer DEFAULT NULL,
  nationality varchar(255) DEFAULT NULL,
  native_place varchar(255) DEFAULT NULL,
  birth_place varchar(255) DEFAULT NULL,
  education varchar(255) DEFAULT NULL,
  marital_status varchar(255) DEFAULT NULL,
  political_status varchar(255) DEFAULT NULL,
  phone varchar(255) DEFAULT NULL,
  address varchar(255) DEFAULT NULL,
  household_address varchar(255) DEFAULT NULL,
  household_type varchar(255) DEFAULT NULL,
  id_card_address varchar(255) DEFAULT NULL,
  health_status varchar(255) DEFAULT NULL,
  occupation varchar(255) DEFAULT NULL,
  work_unit varchar(255) DEFAULT NULL,
  income_level varchar(255) DEFAULT NULL,
  is_resident integer DEFAULT NULL,
  is_migrant integer DEFAULT NULL,
  migration_reason varchar(255) DEFAULT NULL,
  emergency_contact varchar(255) DEFAULT NULL,
  emergency_phone varchar(255) DEFAULT NULL,
  relationship_with_householder varchar(255) DEFAULT NULL,
  is_householder integer DEFAULT NULL,
  family_id bigint DEFAULT NULL,
  village_id bigint DEFAULT NULL,
  remark varchar(255) DEFAULT NULL,
  created_by varchar(255) DEFAULT NULL,
  created_time timestamp DEFAULT NULL,
  updated_by varchar(255) DEFAULT NULL,
  updated_time timestamp DEFAULT NULL,
  is_deleted integer DEFAULT NULL,
  version integer DEFAULT NULL,
  PRIMARY KEY (id)
);
CREATE TABLE job_application (
  id bigint DEFAULT nextval('job_application_id_seq') NOT NULL,
  job_post_id bigint NOT NULL,
  veteran_id bigint DEFAULT NULL,
  applicant_name varchar(50) NOT NULL,
  applicant_phone varchar(20) NOT NULL,
  applicant_email varchar(100) DEFAULT NULL,
  applicant_age integer DEFAULT NULL,
  education varchar(50) DEFAULT NULL,
  work_experience text,
  skills text,
  self_introduction text,
  expected_salary varchar(50) DEFAULT NULL,
  entry_time varchar(50) DEFAULT NULL,
  application_reason text,
  service_type varchar(50) DEFAULT NULL,
  service_years integer DEFAULT NULL,
  military_skills text,
  resume_url varchar(255) DEFAULT NULL,
  status varchar(20) DEFAULT 'pending',
  review_comment text,
  create_time timestamp DEFAULT CURRENT_TIMESTAMP,
  update_time timestamp DEFAULT CURRENT_TIMESTAMP,
  create_by varchar(100) DEFAULT NULL,
  update_by varchar(100) DEFAULT NULL,
  deleted smallint DEFAULT '0',
  PRIMARY KEY (id)
);
CREATE TABLE job_post (
  id bigint DEFAULT nextval('job_post_id_seq') NOT NULL,
  title varchar(100) NOT NULL,
  salary varchar(50) NOT NULL,
  job_type varchar(20) NOT NULL,
  experience varchar(50) DEFAULT NULL,
  education varchar(50) DEFAULT NULL,
  company varchar(200) NOT NULL,
  company_logo varchar(255) DEFAULT NULL,
  industry varchar(50) NOT NULL,
  company_size varchar(50) DEFAULT NULL,
  location varchar(200) NOT NULL,
  description text,
  responsibilities text,
  requirements text,
  benefits text,
  contact_person varchar(50) NOT NULL,
  contact_phone varchar(20) NOT NULL,
  contact_email varchar(100) DEFAULT NULL,
  remarks text,
  publish_date date DEFAULT NULL,
  status varchar(20) DEFAULT 'active',
  create_time timestamp DEFAULT CURRENT_TIMESTAMP,
  update_time timestamp DEFAULT CURRENT_TIMESTAMP,
  create_by varchar(100) DEFAULT NULL,
  update_by varchar(100) DEFAULT NULL,
  deleted smallint DEFAULT '0',
  PRIMARY KEY (id)
);
CREATE TABLE land_contract_fee_bill (
  id bigint DEFAULT nextval('land_contract_fee_bill_id_seq') NOT NULL,
  family_id bigint NOT NULL,
  bill_year integer NOT NULL,
  payment_status varchar(20) NOT NULL DEFAULT 'æœªç¼´è´¹',
  payment_date date DEFAULT NULL,
  remarks text,
  create_by varchar(50) DEFAULT NULL,
  create_time timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  update_by varchar(50) DEFAULT NULL,
  update_time timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  is_deleted smallint NOT NULL DEFAULT '0',
  PRIMARY KEY (id)
);
CREATE TABLE land_irrigation_fee_bill (
  id bigint DEFAULT nextval('land_irrigation_fee_bill_id_seq') NOT NULL,
  family_id bigint NOT NULL,
  bill_year integer NOT NULL,
  payment_status varchar(20) NOT NULL DEFAULT 'æœªç¼´è´¹',
  payment_date date DEFAULT NULL,
  remarks text,
  create_by varchar(50) DEFAULT NULL,
  create_time timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  update_by varchar(50) DEFAULT NULL,
  update_time timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  is_deleted smallint NOT NULL DEFAULT '0',
  PRIMARY KEY (id)
);
CREATE TABLE left_behind_child (
  id bigint DEFAULT nextval('left_behind_child_id_seq') NOT NULL,
  name varchar(50) NOT NULL,
  gender varchar(10) NOT NULL,
  age integer NOT NULL,
  birthdate varchar(20) DEFAULT NULL,
  id_number varchar(20) DEFAULT NULL,
  registered_address varchar(200) DEFAULT NULL,
  address varchar(200) DEFAULT NULL,
  phone varchar(20) DEFAULT NULL,
  photo varchar(500) DEFAULT NULL,
  school_name varchar(100) DEFAULT NULL,
  grade varchar(20) DEFAULT NULL,
  class_name varchar(50) DEFAULT NULL,
  guardian_name varchar(50) DEFAULT NULL,
  guardian_relation varchar(20) DEFAULT NULL,
  guardian_phone varchar(20) DEFAULT NULL,
  father_name varchar(50) DEFAULT NULL,
  father_phone varchar(20) DEFAULT NULL,
  father_location varchar(200) DEFAULT NULL,
  mother_name varchar(50) DEFAULT NULL,
  mother_phone varchar(20) DEFAULT NULL,
  mother_location varchar(200) DEFAULT NULL,
  attention_level varchar(10) DEFAULT NULL,
  attention_reason varchar(500) DEFAULT NULL,
  support_person varchar(100) DEFAULT NULL,
  support_person_phone varchar(20) DEFAULT NULL,
  remarks text,
  create_time timestamp DEFAULT CURRENT_TIMESTAMP,
  update_time timestamp DEFAULT CURRENT_TIMESTAMP,
  create_by varchar(50) DEFAULT NULL,
  update_by varchar(50) DEFAULT NULL,
  deleted smallint DEFAULT '0',
  PRIMARY KEY (id)
);
CREATE TABLE login_logs (
  id bigint DEFAULT nextval('login_logs_id_seq') NOT NULL,
  created_by varchar(50) DEFAULT NULL,
  created_time timestamp(6) NOT NULL,
  is_deleted boolean NOT NULL,
  updated_by varchar(50) DEFAULT NULL,
  updated_time timestamp(6) NOT NULL,
  version bigint DEFAULT NULL,
  failure_reason varchar(200) DEFAULT NULL,
  ip_address varchar(45) DEFAULT NULL,
  login_location varchar(200) DEFAULT NULL,
  login_status varchar(64) DEFAULT NULL,
  login_time timestamp(6) DEFAULT NULL,
  logout_time timestamp(6) DEFAULT NULL,
  session_id varchar(100) DEFAULT NULL,
  user_agent varchar(500) DEFAULT NULL,
  user_id bigint DEFAULT NULL,
  username varchar(50) DEFAULT NULL,
  PRIMARY KEY (id),
  CHECK (login_status IN ('DISABLED','FAILED','LOCKED','SUCCESS'))
);
CREATE TABLE medical_fee_bill (
  id bigint DEFAULT nextval('medical_fee_bill_id_seq') NOT NULL,
  family_id bigint NOT NULL,
  bill_year integer NOT NULL,
  payment_status varchar(20) NOT NULL DEFAULT 'æœªç¼´è´¹',
  payment_date date DEFAULT NULL,
  remarks text,
  create_by varchar(50) DEFAULT NULL,
  create_time timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  update_by varchar(50) DEFAULT NULL,
  update_time timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  is_deleted smallint NOT NULL DEFAULT '0',
  PRIMARY KEY (id)
);
CREATE TABLE party_activity (
  id bigint DEFAULT nextval('party_activity_id_seq') NOT NULL,
  title varchar(200) NOT NULL,
  category varchar(50) NOT NULL,
  description text,
  start_date date NOT NULL,
  start_time varchar(10) DEFAULT NULL,
  end_time varchar(10) DEFAULT NULL,
  location varchar(200) DEFAULT NULL,
  organizer varchar(50) DEFAULT NULL,
  organizer_phone varchar(20) DEFAULT NULL,
  total_members integer DEFAULT '0',
  status varchar(20) DEFAULT 'upcoming',
  publish_date date DEFAULT NULL,
  complete_date date DEFAULT NULL,
  cancel_date date DEFAULT NULL,
  cancel_reason text,
  attendees integer DEFAULT '0',
  attendance_rate decimal(5,2) DEFAULT '0.00',
  summary text,
  photos text,
  remarks text,
  create_time timestamp DEFAULT CURRENT_TIMESTAMP,
  update_time timestamp DEFAULT CURRENT_TIMESTAMP,
  create_by varchar(100) DEFAULT NULL,
  update_by varchar(100) DEFAULT NULL,
  deleted smallint DEFAULT '0',
  PRIMARY KEY (id)
);
CREATE TABLE party_activity_attendance (
  id bigint DEFAULT nextval('party_activity_attendance_id_seq') NOT NULL,
  activity_id bigint NOT NULL,
  member_id bigint DEFAULT NULL,
  member_name varchar(50) NOT NULL,
  member_branch varchar(100) DEFAULT NULL,
  attendance_status varchar(20) DEFAULT 'present',
  attendance_time timestamp DEFAULT NULL,
  leave_reason text,
  remarks text,
  create_time timestamp DEFAULT CURRENT_TIMESTAMP,
  update_time timestamp DEFAULT CURRENT_TIMESTAMP,
  create_by varchar(100) DEFAULT NULL,
  update_by varchar(100) DEFAULT NULL,
  deleted smallint DEFAULT '0',
  PRIMARY KEY (id)
);
CREATE TABLE party_dues_payment (
  id bigint DEFAULT nextval('party_dues_payment_id_seq') NOT NULL,
  member_id bigint NOT NULL,
  member_name varchar(50) NOT NULL,
  member_type varchar(50) DEFAULT NULL,
  id_card varchar(18) DEFAULT NULL,
  branch varchar(100) DEFAULT NULL,
  payment_date date NOT NULL,
  amount decimal(10,2) NOT NULL,
  payment_method varchar(50) DEFAULT 'çŽ°é‡‘',
  start_period varchar(7) NOT NULL,
  end_period varchar(7) NOT NULL,
  period varchar(100) DEFAULT NULL,
  collector varchar(50) DEFAULT NULL,
  receipt_no varchar(50) DEFAULT NULL,
  remarks text,
  create_time timestamp DEFAULT CURRENT_TIMESTAMP,
  update_time timestamp DEFAULT CURRENT_TIMESTAMP,
  create_by varchar(100) DEFAULT NULL,
  update_by varchar(100) DEFAULT NULL,
  deleted smallint DEFAULT '0',
  PRIMARY KEY (id)
);
CREATE TABLE party_member (
  id bigint DEFAULT nextval('party_member_id_seq') NOT NULL,
  name varchar(50) NOT NULL,
  gender varchar(10) DEFAULT 'ç”·',
  birth_date date DEFAULT NULL,
  age integer DEFAULT NULL,
  id_card varchar(18) DEFAULT NULL,
  ethnicity varchar(50) DEFAULT 'æ±‰æ—',
  education varchar(50) DEFAULT NULL,
  political_status varchar(50) DEFAULT 'ä¸­å…±å…šå‘˜',
  join_date date DEFAULT NULL,
  party_age integer DEFAULT NULL,
  formal_date date DEFAULT NULL,
  join_type varchar(50) DEFAULT NULL,
  branch varchar(100) DEFAULT NULL,
  position varchar(50) DEFAULT NULL,
  party_group varchar(100) DEFAULT NULL,
  phone varchar(20) DEFAULT NULL,
  address varchar(200) DEFAULT NULL,
  registered_address varchar(200) DEFAULT NULL,
  emergency_contact varchar(50) DEFAULT NULL,
  emergency_phone varchar(20) DEFAULT NULL,
  work_unit varchar(200) DEFAULT NULL,
  work_position varchar(100) DEFAULT NULL,
  work_status varchar(50) DEFAULT NULL,
  status varchar(20) DEFAULT 'active',
  transfer_date date DEFAULT NULL,
  transfer_reason text,
  remarks text,
  create_time timestamp DEFAULT CURRENT_TIMESTAMP,
  update_time timestamp DEFAULT CURRENT_TIMESTAMP,
  create_by varchar(100) DEFAULT NULL,
  update_by varchar(100) DEFAULT NULL,
  deleted smallint DEFAULT '0',
  PRIMARY KEY (id)
);
CREATE TABLE resident_info (
  id bigint DEFAULT nextval('resident_info_id_seq') NOT NULL,
  created_by varchar(50) DEFAULT NULL,
  created_time timestamp(6) NOT NULL,
  is_deleted boolean NOT NULL,
  updated_by varchar(50) DEFAULT NULL,
  updated_time timestamp(6) NOT NULL,
  version bigint DEFAULT NULL,
  address varchar(200) DEFAULT NULL,
  birth_date date DEFAULT NULL,
  education varchar(64) DEFAULT NULL,
  gender varchar(64) NOT NULL,
  id_card varchar(18) NOT NULL,
  marital_status varchar(64) DEFAULT NULL,
  name varchar(50) NOT NULL,
  occupation varchar(64) DEFAULT NULL,
  phone varchar(20) DEFAULT NULL,
  village_id bigint DEFAULT NULL,
  PRIMARY KEY (id),
  CHECK (education IN ('BACHELOR','COLLEGE','DOCTOR','ILLITERATE','JUNIOR','MASTER','PRIMARY','SENIOR')),
  CHECK (gender IN ('FEMALE','MALE','UNKNOWN')),
  CHECK (marital_status IN ('DIVORCED','MARRIED','SINGLE','WIDOWED')),
  CHECK (occupation IN ('BUSINESS','DOCTOR','FARMER','OTHER','RETIRED','STUDENT','TEACHER','UNEMPLOYED','WORKER'))
);
CREATE TABLE residents (
  id bigint DEFAULT nextval('residents_id_seq') NOT NULL,
  created_by varchar(50) DEFAULT NULL,
  created_time timestamp(6) NOT NULL,
  is_deleted boolean NOT NULL,
  updated_by varchar(50) DEFAULT NULL,
  updated_time timestamp(6) NOT NULL,
  version bigint DEFAULT NULL,
  address varchar(200) DEFAULT NULL,
  birth_date timestamp(6) DEFAULT NULL,
  education varchar(64) DEFAULT NULL,
  gender varchar(64) NOT NULL,
  id_card varchar(18) NOT NULL,
  marital_status varchar(64) DEFAULT NULL,
  name varchar(50) NOT NULL,
  occupation varchar(64) DEFAULT NULL,
  phone varchar(20) DEFAULT NULL,
  remark varchar(500) DEFAULT NULL,
  village varchar(50) DEFAULT NULL,
  PRIMARY KEY (id),
  CHECK (education IN ('BACHELOR','COLLEGE','DOCTOR','JUNIOR','MASTER','OTHER','PRIMARY','SENIOR')),
  CHECK (gender IN ('FEMALE','MALE','UNKNOWN')),
  CHECK (marital_status IN ('DIVORCED','MARRIED','OTHER','SINGLE','WIDOWED')),
  CHECK (occupation IN ('BUSINESS','DOCTOR','ENGINEER','FARMER','OTHER','RETIRED','STUDENT','TEACHER','UNEMPLOYED','WORKER'))
);
CREATE TABLE sanitary_fee_bill (
  id bigint DEFAULT nextval('sanitary_fee_bill_id_seq') NOT NULL,
  family_id bigint NOT NULL,
  bill_year integer NOT NULL,
  payment_status varchar(20) NOT NULL DEFAULT 'æœªç¼´è´¹',
  payment_date date DEFAULT NULL,
  remarks text,
  create_by varchar(50) DEFAULT NULL,
  create_time timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  update_by varchar(50) DEFAULT NULL,
  update_time timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  is_deleted smallint NOT NULL DEFAULT '0',
  PRIMARY KEY (id)
);
CREATE TABLE statistics (
  id bigint DEFAULT nextval('statistics_id_seq') NOT NULL,
  created_by varchar(50) DEFAULT NULL,
  created_time timestamp(6) NOT NULL,
  is_deleted boolean NOT NULL,
  updated_by varchar(50) DEFAULT NULL,
  updated_time timestamp(6) NOT NULL,
  version bigint DEFAULT NULL,
  is_public boolean DEFAULT NULL,
  stat_category varchar(50) DEFAULT NULL,
  stat_date timestamp(6) DEFAULT NULL,
  stat_description varchar(500) DEFAULT NULL,
  stat_name varchar(100) NOT NULL,
  stat_period varchar(20) DEFAULT NULL,
  stat_type varchar(50) NOT NULL,
  stat_unit varchar(20) DEFAULT NULL,
  stat_value decimal(15,2) DEFAULT NULL,
  PRIMARY KEY (id)
);
CREATE TABLE statistics_data (
  id bigint DEFAULT nextval('statistics_data_id_seq') NOT NULL,
  created_by varchar(50) DEFAULT NULL,
  created_time timestamp(6) NOT NULL,
  is_deleted boolean NOT NULL,
  updated_by varchar(50) DEFAULT NULL,
  updated_time timestamp(6) NOT NULL,
  version bigint DEFAULT NULL,
  is_public boolean DEFAULT NULL,
  stat_category varchar(50) DEFAULT NULL,
  stat_date timestamp(6) DEFAULT NULL,
  stat_description varchar(500) DEFAULT NULL,
  stat_name varchar(100) NOT NULL,
  stat_period varchar(20) DEFAULT NULL,
  stat_type varchar(50) NOT NULL,
  stat_unit varchar(20) DEFAULT NULL,
  stat_value decimal(15,2) DEFAULT NULL,
  PRIMARY KEY (id)
);
CREATE TABLE sys_carousel (
  id bigint DEFAULT nextval('sys_carousel_id_seq') NOT NULL,
  title varchar(255) DEFAULT NULL,
  src varchar(255) DEFAULT NULL,
  alt varchar(255) DEFAULT NULL,
  sort_order integer DEFAULT NULL,
  status integer DEFAULT NULL,
  create_time timestamp DEFAULT NULL,
  update_time timestamp DEFAULT NULL,
  create_by bigint DEFAULT NULL,
  update_by bigint DEFAULT NULL,
  deleted integer DEFAULT NULL,
  PRIMARY KEY (id)
);
CREATE TABLE sys_departments (
  id bigint DEFAULT nextval('sys_departments_id_seq') NOT NULL,
  created_by varchar(50) DEFAULT NULL,
  created_time timestamp(6) NOT NULL,
  is_deleted boolean NOT NULL,
  updated_by varchar(50) DEFAULT NULL,
  updated_time timestamp(6) NOT NULL,
  version bigint DEFAULT NULL,
  address varchar(200) DEFAULT NULL,
  contact_phone varchar(20) DEFAULT NULL,
  department_code varchar(20) DEFAULT NULL,
  department_leader varchar(50) DEFAULT NULL,
  department_level integer DEFAULT NULL,
  department_name varchar(100) NOT NULL,
  department_type varchar(64) NOT NULL,
  description text,
  parent_id bigint DEFAULT NULL,
  sort_order integer DEFAULT NULL,
  status varchar(64) NOT NULL,
  PRIMARY KEY (id),
  CHECK (department_type IN ('ADMINISTRATIVE','SERVICE','SUPPORT')),
  CHECK (status IN ('ACTIVE','DISABLED','INACTIVE'))
);
CREATE TABLE sys_news (
  id bigint DEFAULT nextval('sys_news_id_seq') NOT NULL,
  title varchar(255) DEFAULT NULL,
  date varchar(255) DEFAULT NULL,
  category varchar(255) DEFAULT NULL,
  content varchar(255) DEFAULT NULL,
  summary varchar(255) DEFAULT NULL,
  cover_image varchar(255) DEFAULT NULL,
  view_count integer DEFAULT NULL,
  is_top integer DEFAULT NULL,
  status integer DEFAULT NULL,
  sort_weight integer DEFAULT NULL,
  create_time timestamp DEFAULT NULL,
  update_time timestamp DEFAULT NULL,
  create_by bigint DEFAULT NULL,
  update_by bigint DEFAULT NULL,
  deleted integer DEFAULT NULL,
  PRIMARY KEY (id)
);
CREATE TABLE sys_notifications (
  id bigint DEFAULT nextval('sys_notifications_id_seq') NOT NULL,
  created_by varchar(50) DEFAULT NULL,
  created_time timestamp(6) NOT NULL,
  is_deleted boolean NOT NULL,
  updated_by varchar(50) DEFAULT NULL,
  updated_time timestamp(6) NOT NULL,
  version bigint DEFAULT NULL,
  is_read boolean NOT NULL,
  message text,
  read_time timestamp(6) DEFAULT NULL,
  related_id bigint DEFAULT NULL,
  title varchar(200) NOT NULL,
  type varchar(50) DEFAULT NULL,
  user_id bigint NOT NULL,
  PRIMARY KEY (id)
);
CREATE TABLE sys_tasks (
  id bigint DEFAULT nextval('sys_tasks_id_seq') NOT NULL,
  created_by varchar(50) DEFAULT NULL,
  created_time timestamp(6) NOT NULL,
  is_deleted boolean NOT NULL,
  updated_by varchar(50) DEFAULT NULL,
  updated_time timestamp(6) NOT NULL,
  version bigint DEFAULT NULL,
  assignee_id bigint NOT NULL,
  attachments text,
  completed_time timestamp(6) DEFAULT NULL,
  completion_notes text,
  creator_id bigint NOT NULL,
  deadline timestamp(6) DEFAULT NULL,
  description text,
  priority varchar(20) DEFAULT NULL,
  requirements text,
  source varchar(100) DEFAULT NULL,
  status varchar(20) DEFAULT NULL,
  title varchar(200) NOT NULL,
  type varchar(50) DEFAULT NULL,
  PRIMARY KEY (id)
);
CREATE TABLE sys_user_permissions (
  id bigint DEFAULT nextval('sys_user_permissions_id_seq') NOT NULL,
  created_by varchar(50) DEFAULT NULL,
  created_time timestamp(6) NOT NULL,
  is_deleted boolean NOT NULL,
  updated_by varchar(50) DEFAULT NULL,
  updated_time timestamp(6) NOT NULL,
  version bigint DEFAULT NULL,
  department_id bigint DEFAULT NULL,
  expire_time timestamp(6) DEFAULT NULL,
  granted_by varchar(50) DEFAULT NULL,
  granted_time timestamp(6) DEFAULT NULL,
  permission_status varchar(64) NOT NULL,
  permission_type varchar(64) NOT NULL,
  remark varchar(500) DEFAULT NULL,
  user_id bigint NOT NULL,
  village_id bigint DEFAULT NULL,
  PRIMARY KEY (id),
  CHECK (permission_status IN ('ACTIVE','EXPIRED','INACTIVE')),
  CHECK (permission_type IN ('FILE_VIEW','TOWN_DEPARTMENT','USER_EDIT','VILLAGE'))
);
CREATE TABLE sys_users (
  id bigint DEFAULT nextval('sys_users_id_seq') NOT NULL,
  created_by varchar(50) DEFAULT NULL,
  created_time timestamp(6) NOT NULL,
  is_deleted boolean NOT NULL,
  updated_by varchar(50) DEFAULT NULL,
  updated_time timestamp(6) NOT NULL,
  version bigint DEFAULT NULL,
  account_locked_until timestamp(6) DEFAULT NULL,
  address varchar(200) DEFAULT NULL,
  authoritys varchar(500) DEFAULT NULL,
  avatar varchar(500) DEFAULT NULL,
  birth_date date DEFAULT NULL,
  department_id bigint DEFAULT NULL,
  email varchar(100) DEFAULT NULL,
  failed_login_count integer DEFAULT NULL,
  gender varchar(64) DEFAULT NULL,
  last_failed_login_time timestamp(6) DEFAULT NULL,
  last_login_time timestamp(6) DEFAULT NULL,
  login_count integer DEFAULT NULL,
  password varchar(100) NOT NULL,
  phone varchar(20) DEFAULT NULL,
  real_name varchar(50) NOT NULL,
  role varchar(64) NOT NULL,
  status varchar(64) NOT NULL,
  username varchar(50) NOT NULL,
  village_id bigint DEFAULT NULL,
  PRIMARY KEY (id),
  CHECK (gender IN ('FEMALE','MALE','UNKNOWN')),
  CHECK (role IN ('ADMIN','DEPARTMENT_MEMBER','SUPER_ADMIN','TOWN_ADMIN','VILLAGE_ADMIN')),
  CHECK (status IN ('ACTIVE','DISABLED','INACTIVE','LOCKED'))
);
CREATE TABLE upload_file (
  id bigint DEFAULT nextval('upload_file_id_seq') NOT NULL,
  name varchar(255) DEFAULT NULL,
  user_name varchar(255) DEFAULT NULL,
  create_time timestamp DEFAULT NULL,
  address varchar(255) DEFAULT NULL,
  authority varchar(255) DEFAULT NULL,
  category varchar(50) DEFAULT NULL,
  version integer DEFAULT 1,
  PRIMARY KEY (id)
);
CREATE TABLE file_versions (
  id bigint DEFAULT nextval('file_versions_id_seq') NOT NULL,
  file_id bigint NOT NULL,
  version integer NOT NULL,
  name varchar(255) DEFAULT NULL,
  address varchar(255) DEFAULT NULL,
  user_name varchar(255) DEFAULT NULL,
  category varchar(50) DEFAULT NULL,
  create_time timestamp DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id)
);
CREATE TABLE vehicle (
  id bigint DEFAULT nextval('vehicle_id_seq') NOT NULL,
  plate_number varchar(20) DEFAULT NULL,
  brand varchar(100) NOT NULL,
  model varchar(100) NOT NULL,
  type varchar(32) NOT NULL,
  owner varchar(100) NOT NULL,
  phone varchar(20) NOT NULL,
  ownership varchar(16) NOT NULL,
  purchase_date date NOT NULL,
  value decimal(12,2) NOT NULL DEFAULT '0.00',
  status varchar(16) NOT NULL DEFAULT 'æ­£å¸¸ä½¿ç”¨',
  image_url varchar(255) DEFAULT NULL,
  vin varchar(64) DEFAULT NULL,
  engine_number varchar(64) DEFAULT NULL,
  color varchar(32) DEFAULT NULL,
  fuel_type varchar(16) DEFAULT NULL,
  displacement decimal(5,2) DEFAULT NULL,
  load_capacity integer DEFAULT NULL,
  seats integer DEFAULT NULL,
  mileage integer DEFAULT NULL,
  license_number varchar(64) DEFAULT NULL,
  license_date date DEFAULT NULL,
  inspection_date date DEFAULT NULL,
  insurance_date date DEFAULT NULL,
  register_date date DEFAULT NULL,
  remarks text,
  village_id bigint DEFAULT NULL,
  created_by varchar(64) DEFAULT NULL,
  created_time timestamp DEFAULT CURRENT_TIMESTAMP,
  updated_by varchar(64) DEFAULT NULL,
  updated_time timestamp DEFAULT CURRENT_TIMESTAMP,
  is_deleted smallint NOT NULL DEFAULT '0',
  version integer NOT NULL DEFAULT '0',
  PRIMARY KEY (id)
);
CREATE TABLE veteran (
  id bigint DEFAULT nextval('veteran_id_seq') NOT NULL,
  name varchar(50) NOT NULL,
  gender varchar(10) DEFAULT 'ç”·',
  birth_date date DEFAULT NULL,
  age integer DEFAULT NULL,
  id_card varchar(18) DEFAULT NULL,
  ethnicity varchar(50) DEFAULT 'æ±‰æ—',
  political_status varchar(50) DEFAULT NULL,
  marital_status varchar(20) DEFAULT NULL,
  education varchar(50) DEFAULT NULL,
  health_status varchar(50) DEFAULT 'è‰¯å¥½',
  enlistment_date date DEFAULT NULL,
  retirement_date date DEFAULT NULL,
  service_years integer DEFAULT NULL,
  service_type varchar(50) DEFAULT NULL,
  military_branch varchar(50) DEFAULT NULL,
  military_type varchar(50) DEFAULT NULL,
  rank varchar(50) DEFAULT NULL,
  rank_level smallint DEFAULT '1',
  service_unit varchar(200) DEFAULT NULL,
  settlement_type varchar(50) DEFAULT NULL,
  has_merit smallint DEFAULT '0',
  merit_detail text,
  phone varchar(20) DEFAULT NULL,
  address varchar(200) DEFAULT NULL,
  emergency_contact varchar(50) DEFAULT NULL,
  emergency_phone varchar(20) DEFAULT NULL,
  emergency_relation varchar(50) DEFAULT NULL,
  employment_status varchar(50) DEFAULT NULL,
  employer varchar(200) DEFAULT NULL,
  position varchar(100) DEFAULT NULL,
  income decimal(10,2) DEFAULT '0.00',
  avatar varchar(500) DEFAULT NULL,
  status varchar(20) DEFAULT 'normal',
  remarks text,
  create_time timestamp DEFAULT CURRENT_TIMESTAMP,
  update_time timestamp DEFAULT CURRENT_TIMESTAMP,
  create_by varchar(50) DEFAULT NULL,
  update_by varchar(50) DEFAULT NULL,
  deleted smallint DEFAULT '0',
  PRIMARY KEY (id)
);
CREATE TABLE village_info (
  id bigint DEFAULT nextval('village_info_id_seq') NOT NULL,
  created_by varchar(50) DEFAULT NULL,
  created_time timestamp(6) NOT NULL,
  is_deleted boolean NOT NULL,
  updated_by varchar(50) DEFAULT NULL,
  updated_time timestamp(6) NOT NULL,
  version bigint DEFAULT NULL,
  annual_income decimal(15,2) DEFAULT NULL,
  arable_land decimal(10,2) DEFAULT NULL,
  area decimal(10,2) DEFAULT NULL,
  description varchar(500) DEFAULT NULL,
  forest_land decimal(10,2) DEFAULT NULL,
  household_count integer DEFAULT NULL,
  latitude decimal(10,6) DEFAULT NULL,
  leader_phone varchar(20) DEFAULT NULL,
  location varchar(200) DEFAULT NULL,
  longitude decimal(10,6) DEFAULT NULL,
  main_industry varchar(200) DEFAULT NULL,
  party_secretary varchar(50) DEFAULT NULL,
  per_capita_income decimal(10,2) DEFAULT NULL,
  population integer DEFAULT NULL,
  postal_code varchar(100) DEFAULT NULL,
  remark varchar(500) DEFAULT NULL,
  specialty_products varchar(200) DEFAULT NULL,
  town_id bigint DEFAULT NULL,
  village_code varchar(20) DEFAULT NULL,
  village_leader varchar(50) DEFAULT NULL,
  village_name varchar(100) NOT NULL,
  village_type varchar(64) NOT NULL,
  water_area decimal(10,2) DEFAULT NULL,
  PRIMARY KEY (id),
  CHECK (village_type IN ('ADMINISTRATIVE','NATURAL'))
);
CREATE TABLE water_fee_bill (
  id bigint DEFAULT nextval('water_fee_bill_id_seq') NOT NULL,
  family_id bigint NOT NULL,
  bill_year integer NOT NULL,
  bill_month integer NOT NULL,
  payment_status varchar(20) NOT NULL DEFAULT 'æœªç¼´è´¹',
  payment_date date DEFAULT NULL,
  remarks text,
  create_by varchar(50) DEFAULT NULL,
  create_time timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  update_by varchar(50) DEFAULT NULL,
  update_time timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  is_deleted smallint NOT NULL DEFAULT '0',
  PRIMARY KEY (id)
);

CREATE INDEX disabled_person_idx_name ON disabled_person (name);
CREATE INDEX disabled_person_idx_age ON disabled_person (age);
CREATE INDEX disabled_person_idx_disability_type ON disabled_person (disability_type);
CREATE INDEX disabled_person_idx_disability_level ON disabled_person (disability_level);
CREATE INDEX disabled_person_idx_attention_level ON disabled_person (attention_level);
CREATE INDEX disabled_person_idx_employment_status ON disabled_person (employment_status);
CREATE INDEX disabled_person_idx_deleted ON disabled_person (deleted);
CREATE INDEX elderly_idx_name ON elderly (name);
CREATE INDEX elderly_idx_age ON elderly (age);
CREATE INDEX elderly_idx_attention_level ON elderly (attention_level);
CREATE INDEX elderly_idx_self_care ON elderly (self_care);
CREATE INDEX elderly_idx_deleted ON elderly (deleted);
CREATE UNIQUE INDEX enterprise_enterprise_code ON enterprise (enterprise_code);
CREATE UNIQUE INDEX farm_farm_code ON farm (farm_code);
CREATE UNIQUE INDEX heating_fee_bill_uk_family_year ON heating_fee_bill (family_id,bill_year,is_deleted);
CREATE INDEX heating_fee_bill_idx_family_id ON heating_fee_bill (family_id);
CREATE INDEX heating_fee_bill_idx_bill_year ON heating_fee_bill (bill_year);
CREATE INDEX heating_fee_bill_idx_payment_status ON heating_fee_bill (payment_status);
CREATE INDEX heating_fee_bill_idx_payment_date ON heating_fee_bill (payment_date);
CREATE INDEX heating_fee_bill_idx_create_time ON heating_fee_bill (create_time);
CREATE UNIQUE INDEX house_house_code ON house (house_code);
CREATE INDEX job_application_idx_job_post_id ON job_application (job_post_id);
CREATE INDEX job_application_idx_veteran_id ON job_application (veteran_id);
CREATE INDEX job_application_idx_applicant_phone ON job_application (applicant_phone);
CREATE INDEX job_application_idx_status ON job_application (status);
CREATE INDEX job_application_idx_deleted ON job_application (deleted);
CREATE INDEX job_application_idx_create_time ON job_application (create_time);
CREATE INDEX job_post_idx_title ON job_post (title);
CREATE INDEX job_post_idx_company ON job_post (company);
CREATE INDEX job_post_idx_industry ON job_post (industry);
CREATE INDEX job_post_idx_job_type ON job_post (job_type);
CREATE INDEX job_post_idx_status ON job_post (status);
CREATE INDEX job_post_idx_publish_date ON job_post (publish_date);
CREATE INDEX job_post_idx_deleted ON job_post (deleted);
CREATE INDEX job_post_idx_create_time ON job_post (create_time);
CREATE UNIQUE INDEX land_contract_fee_bill_uk_family_year ON land_contract_fee_bill (family_id,bill_year,is_deleted);
CREATE INDEX land_contract_fee_bill_idx_family_id ON land_contract_fee_bill (family_id);
CREATE INDEX land_contract_fee_bill_idx_bill_year ON land_contract_fee_bill (bill_year);
CREATE INDEX land_contract_fee_bill_idx_payment_status ON land_contract_fee_bill (payment_status);
CREATE INDEX land_contract_fee_bill_idx_payment_date ON land_contract_fee_bill (payment_date);
CREATE INDEX land_contract_fee_bill_idx_create_time ON land_contract_fee_bill (create_time);
CREATE UNIQUE INDEX land_irrigation_fee_bill_uk_family_year ON land_irrigation_fee_bill (family_id,bill_year,is_deleted);
CREATE INDEX land_irrigation_fee_bill_idx_family_id ON land_irrigation_fee_bill (family_id);
CREATE INDEX land_irrigation_fee_bill_idx_bill_year ON land_irrigation_fee_bill (bill_year);
CREATE INDEX land_irrigation_fee_bill_idx_payment_status ON land_irrigation_fee_bill (payment_status);
CREATE INDEX land_irrigation_fee_bill_idx_payment_date ON land_irrigation_fee_bill (payment_date);
CREATE INDEX land_irrigation_fee_bill_idx_create_time ON land_irrigation_fee_bill (create_time);
CREATE INDEX left_behind_child_idx_name ON left_behind_child (name);
CREATE INDEX left_behind_child_idx_age ON left_behind_child (age);
CREATE INDEX left_behind_child_idx_school_name ON left_behind_child (school_name);
CREATE INDEX left_behind_child_idx_grade ON left_behind_child (grade);
CREATE INDEX left_behind_child_idx_guardian_name ON left_behind_child (guardian_name);
CREATE INDEX left_behind_child_idx_attention_level ON left_behind_child (attention_level);
CREATE INDEX left_behind_child_idx_deleted ON left_behind_child (deleted);
CREATE INDEX login_logs_idx_user_id ON login_logs (user_id);
CREATE INDEX login_logs_idx_login_time ON login_logs (login_time);
CREATE INDEX login_logs_idx_ip_address ON login_logs (ip_address);
CREATE UNIQUE INDEX medical_fee_bill_uk_family_year ON medical_fee_bill (family_id,bill_year,is_deleted);
CREATE INDEX medical_fee_bill_idx_family_id ON medical_fee_bill (family_id);
CREATE INDEX medical_fee_bill_idx_bill_year ON medical_fee_bill (bill_year);
CREATE INDEX medical_fee_bill_idx_payment_status ON medical_fee_bill (payment_status);
CREATE INDEX medical_fee_bill_idx_payment_date ON medical_fee_bill (payment_date);
CREATE INDEX medical_fee_bill_idx_create_time ON medical_fee_bill (create_time);
CREATE INDEX party_activity_idx_title ON party_activity (title);
CREATE INDEX party_activity_idx_category ON party_activity (category);
CREATE INDEX party_activity_idx_status ON party_activity (status);
CREATE INDEX party_activity_idx_start_date ON party_activity (start_date);
CREATE INDEX party_activity_idx_organizer ON party_activity (organizer);
CREATE INDEX party_activity_idx_deleted ON party_activity (deleted);
CREATE INDEX party_activity_idx_create_time ON party_activity (create_time);
CREATE UNIQUE INDEX party_activity_attendance_uk_activity_member ON party_activity_attendance (activity_id,member_id,deleted);
CREATE INDEX party_activity_attendance_idx_activity_id ON party_activity_attendance (activity_id);
CREATE INDEX party_activity_attendance_idx_member_id ON party_activity_attendance (member_id);
CREATE INDEX party_activity_attendance_idx_attendance_status ON party_activity_attendance (attendance_status);
CREATE INDEX party_activity_attendance_idx_deleted ON party_activity_attendance (deleted);
CREATE INDEX party_dues_payment_idx_member_id ON party_dues_payment (member_id);
CREATE INDEX party_dues_payment_idx_member_name ON party_dues_payment (member_name);
CREATE INDEX party_dues_payment_idx_payment_date ON party_dues_payment (payment_date);
CREATE INDEX party_dues_payment_idx_start_period ON party_dues_payment (start_period);
CREATE INDEX party_dues_payment_idx_end_period ON party_dues_payment (end_period);
CREATE INDEX party_dues_payment_idx_payment_method ON party_dues_payment (payment_method);
CREATE INDEX party_dues_payment_idx_deleted ON party_dues_payment (deleted);
CREATE INDEX party_dues_payment_idx_create_time ON party_dues_payment (create_time);
CREATE INDEX party_member_idx_name ON party_member (name);
CREATE INDEX party_member_idx_id_card ON party_member (id_card);
CREATE INDEX party_member_idx_branch ON party_member (branch);
CREATE INDEX party_member_idx_position ON party_member (position);
CREATE INDEX party_member_idx_status ON party_member (status);
CREATE INDEX party_member_idx_join_date ON party_member (join_date);
CREATE INDEX party_member_idx_deleted ON party_member (deleted);
CREATE INDEX party_member_idx_create_time ON party_member (create_time);
CREATE UNIQUE INDEX resident_info_UKqqljpkal74pfd2xoiy8yhbs5m ON resident_info (id_card);
CREATE INDEX resident_info_idx_name ON resident_info (name);
CREATE INDEX resident_info_idx_phone ON resident_info (phone);
CREATE INDEX resident_info_idx_village_id ON resident_info (village_id);
CREATE UNIQUE INDEX residents_UKmtb3j6470d6s4md78lj7oylcj ON residents (id_card);
CREATE INDEX residents_idx_name ON residents (name);
CREATE INDEX residents_idx_id_card ON residents (id_card);
CREATE INDEX residents_idx_phone ON residents (phone);
CREATE INDEX residents_idx_village ON residents (village);
CREATE UNIQUE INDEX sanitary_fee_bill_uk_family_year ON sanitary_fee_bill (family_id,bill_year,is_deleted);
CREATE INDEX sanitary_fee_bill_idx_family_id ON sanitary_fee_bill (family_id);
CREATE INDEX sanitary_fee_bill_idx_bill_year ON sanitary_fee_bill (bill_year);
CREATE INDEX sanitary_fee_bill_idx_payment_status ON sanitary_fee_bill (payment_status);
CREATE INDEX sanitary_fee_bill_idx_payment_date ON sanitary_fee_bill (payment_date);
CREATE INDEX sanitary_fee_bill_idx_create_time ON sanitary_fee_bill (create_time);
CREATE INDEX statistics_idx_stat_type ON statistics (stat_type);
CREATE INDEX statistics_idx_stat_date ON statistics (stat_date);
CREATE INDEX statistics_data_idx_stat_type ON statistics_data (stat_type);
CREATE INDEX statistics_data_idx_stat_date ON statistics_data (stat_date);
CREATE UNIQUE INDEX sys_departments_UK9tfakyha59hi5k91x6u1oc9tr ON sys_departments (department_name);
CREATE INDEX sys_departments_idx_department_code ON sys_departments (department_code);
CREATE INDEX sys_departments_idx_parent_id ON sys_departments (parent_id);
CREATE INDEX sys_departments_idx_department_level ON sys_departments (department_level);
CREATE INDEX sys_notifications_idx_user_id ON sys_notifications (user_id);
CREATE INDEX sys_notifications_idx_read_status ON sys_notifications (is_read);
CREATE INDEX sys_notifications_idx_created_time ON sys_notifications (created_time);
CREATE INDEX sys_tasks_idx_assignee_id ON sys_tasks (assignee_id);
CREATE INDEX sys_tasks_idx_creator_id ON sys_tasks (creator_id);
CREATE INDEX sys_tasks_idx_status ON sys_tasks (status);
CREATE INDEX sys_tasks_idx_type ON sys_tasks (type);
CREATE INDEX sys_tasks_idx_deadline ON sys_tasks (deadline);
CREATE UNIQUE INDEX sys_users_UKlgllb14jd9kcm09b9enkkbh0q ON sys_users (username);
CREATE INDEX sys_users_idx_username ON sys_users (username);
CREATE INDEX sys_users_idx_email ON sys_users (email);
CREATE INDEX sys_users_idx_phone ON sys_users (phone);
CREATE INDEX sys_users_idx_department_id ON sys_users (department_id);
CREATE INDEX sys_users_idx_village_id ON sys_users (village_id);
CREATE INDEX vehicle_idx_vehicle_type ON vehicle (type);
CREATE INDEX vehicle_idx_vehicle_owner ON vehicle (owner);
CREATE INDEX veteran_idx_name ON veteran (name);
CREATE INDEX veteran_idx_id_card ON veteran (id_card);
CREATE INDEX veteran_idx_service_type ON veteran (service_type);
CREATE INDEX veteran_idx_retirement_date ON veteran (retirement_date);
CREATE INDEX veteran_idx_settlement_type ON veteran (settlement_type);
CREATE INDEX veteran_idx_status ON veteran (status);
CREATE INDEX veteran_idx_deleted ON veteran (deleted);
CREATE INDEX veteran_idx_create_time ON veteran (create_time);
CREATE INDEX village_info_idx_village_name ON village_info (village_name);
CREATE INDEX village_info_idx_village_code ON village_info (village_code);
CREATE INDEX village_info_idx_town_id ON village_info (town_id);
CREATE UNIQUE INDEX water_fee_bill_uk_family_period ON water_fee_bill (family_id,bill_year,bill_month,is_deleted);
CREATE INDEX water_fee_bill_idx_family_id ON water_fee_bill (family_id);
CREATE INDEX water_fee_bill_idx_bill_year_month ON water_fee_bill (bill_year,bill_month);
CREATE INDEX water_fee_bill_idx_payment_status ON water_fee_bill (payment_status);
CREATE INDEX water_fee_bill_idx_payment_date ON water_fee_bill (payment_date);
CREATE INDEX water_fee_bill_idx_create_time ON water_fee_bill (create_time);

ALTER TABLE heating_fee_bill ADD CONSTRAINT heating_fee_bill_ibfk_1 FOREIGN KEY (family_id) REFERENCES family (id) ON DELETE RESTRICT;
ALTER TABLE job_application ADD CONSTRAINT fk_application_job_post FOREIGN KEY (job_post_id) REFERENCES job_post (id) ON DELETE RESTRICT ON UPDATE CASCADE;
ALTER TABLE land_contract_fee_bill ADD CONSTRAINT land_contract_fee_bill_ibfk_1 FOREIGN KEY (family_id) REFERENCES family (id) ON DELETE RESTRICT;
ALTER TABLE land_irrigation_fee_bill ADD CONSTRAINT land_irrigation_fee_bill_ibfk_1 FOREIGN KEY (family_id) REFERENCES family (id) ON DELETE RESTRICT;
ALTER TABLE medical_fee_bill ADD CONSTRAINT medical_fee_bill_ibfk_1 FOREIGN KEY (family_id) REFERENCES family (id) ON DELETE RESTRICT;
ALTER TABLE party_activity_attendance ADD CONSTRAINT party_activity_attendance_ibfk_1 FOREIGN KEY (activity_id) REFERENCES party_activity (id) ON DELETE CASCADE;
ALTER TABLE party_dues_payment ADD CONSTRAINT party_dues_payment_ibfk_1 FOREIGN KEY (member_id) REFERENCES party_member (id) ON DELETE CASCADE;
ALTER TABLE sanitary_fee_bill ADD CONSTRAINT sanitary_fee_bill_ibfk_1 FOREIGN KEY (family_id) REFERENCES family (id) ON DELETE RESTRICT;
ALTER TABLE water_fee_bill ADD CONSTRAINT water_fee_bill_ibfk_1 FOREIGN KEY (family_id) REFERENCES family (id) ON DELETE RESTRICT;
