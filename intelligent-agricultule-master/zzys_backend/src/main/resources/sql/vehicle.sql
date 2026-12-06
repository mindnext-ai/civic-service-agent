-- 车辆表结构
CREATE TABLE IF NOT EXISTS `vehicle` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `plate_number` VARCHAR(20) COMMENT '车牌号，可为空',
  `brand` VARCHAR(100) NOT NULL,
  `model` VARCHAR(100) NOT NULL,
  `type` VARCHAR(32) NOT NULL COMMENT '小型轿车/SUV/面包车/货车/拖拉机/收割机/其他农机/其他',
  `owner` VARCHAR(100) NOT NULL,
  `phone` VARCHAR(20) NOT NULL,
  `ownership` VARCHAR(16) NOT NULL COMMENT '个人/集体/其他',
  `purchase_date` DATE NOT NULL,
  `value` DECIMAL(12,2) NOT NULL DEFAULT 0,
  `status` VARCHAR(16) NOT NULL DEFAULT '正常使用',
  `image_url` VARCHAR(255) DEFAULT NULL,
  `vin` VARCHAR(64) DEFAULT NULL,
  `engine_number` VARCHAR(64) DEFAULT NULL,
  `color` VARCHAR(32) DEFAULT NULL,
  `fuel_type` VARCHAR(16) DEFAULT NULL,
  `displacement` DECIMAL(5,2) DEFAULT NULL,
  `load_capacity` INT DEFAULT NULL,
  `seats` INT DEFAULT NULL,
  `mileage` INT DEFAULT NULL,
  `license_number` VARCHAR(64) DEFAULT NULL,
  `license_date` DATE DEFAULT NULL,
  `inspection_date` DATE DEFAULT NULL,
  `insurance_date` DATE DEFAULT NULL,
  `register_date` DATE DEFAULT NULL,
  `remarks` TEXT,
  `village_id` BIGINT DEFAULT NULL,
  `created_by` VARCHAR(64) DEFAULT NULL,
  `created_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `updated_by` VARCHAR(64) DEFAULT NULL,
  `updated_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_deleted` TINYINT(1) NOT NULL DEFAULT 0,
  `version` INT NOT NULL DEFAULT 0,
  INDEX `idx_vehicle_type`(`type`),
  INDEX `idx_vehicle_owner`(`owner`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='车辆登记表';

-- 初始化示例数据
INSERT INTO `vehicle` (plate_number, brand, model, `type`, owner, phone, ownership, purchase_date, `value`, `status`, image_url, vin, engine_number, color, fuel_type, displacement, load_capacity, seats, mileage, license_number, license_date, inspection_date, insurance_date, register_date, remarks, village_id)
VALUES
('浙A12345','大众','帕萨特','小型轿车','张三','13812345678','个人','2018-05-15',12.50,'正常使用',NULL,'LSVAU033512345678','EA211123456','黑色','汽油',1.80,NULL,5,68000,'123456789012','2018-05-20','2024-05-20','2024-05-15','2018-05-25','村委会主任用车',1001),
('浙A67890','丰田','RAV4','SUV','李四','13987654321','个人','2020-08-10',18.60,'正常使用',NULL,'LSVDE123456789012','2ZR9876543','白色','汽油',2.00,NULL,5,35000,'987654321098','2020-08-15','2024-08-15','2024-08-10','2020-08-20',NULL,1001),
('','东方红','LX1000','拖拉机','赵六','13612345678','个人','2016-04-10',4.50,'正常使用',NULL,'LSVTR567890123456','DFH123456','红色','柴油',3.20,1500,1,3200,NULL,NULL,NULL,NULL,'2016-04-15','用于耕地和短途运输',1001);


