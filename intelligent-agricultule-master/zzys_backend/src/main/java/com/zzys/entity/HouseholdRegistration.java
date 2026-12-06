package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 户籍信息实体类
 * 以身份证号作为唯一标识，关联到其他村级管理表
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("household_registration")
public class HouseholdRegistration {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 身份证号（唯一标识，作为外键关联其他表）
     */
    @TableField("id_card")
    private String idCard;

    /**
     * 姓名
     */
    @TableField("name")
    private String name;

    /**
     * 性别：男/女
     */
    @TableField("gender")
    private String gender;

    /**
     * 出生日期
     */
    @TableField("birth_date")
    private LocalDate birthDate;

    /**
     * 年龄（根据出生日期计算）
     */
    @TableField("age")
    private Integer age;

    /**
     * 民族
     */
    @TableField("nationality")
    private String nationality;

    /**
     * 籍贯
     */
    @TableField("native_place")
    private String nativePlace;

    /**
     * 出生地
     */
    @TableField("birth_place")
    private String birthPlace;

    /**
     * 学历：小学/初中/高中/中专/大专/本科/研究生及以上
     */
    @TableField("education")
    private String education;

    /**
     * 婚姻状况：未婚/已婚/离异/丧偶
     */
    @TableField("marital_status")
    private String maritalStatus;

    /**
     * 政治面貌：群众/团员/党员/民主党派
     */
    @TableField("political_status")
    private String politicalStatus;

    /**
     * 联系电话
     */
    @TableField("phone")
    private String phone;

    /**
     * 现居住地址
     */
    @TableField("address")
    private String address;

    /**
     * 户籍地址
     */
    @TableField("household_address")
    private String householdAddress;

    /**
     * 户籍性质：农业户口/非农业户口/居民户口
     */
    @TableField("household_type")
    private String householdType;

    /**
     * 身份证地址
     */
    @TableField("id_card_address")
    private String idCardAddress;

    /**
     * 健康状况：健康/良好/一般/较差/残疾
     */
    @TableField("health_status")
    private String healthStatus;

    /**
     * 职业
     */
    @TableField("occupation")
    private String occupation;

    /**
     * 工作单位
     */
    @TableField("work_unit")
    private String workUnit;

    /**
     * 收入水平：低收入/中等收入/高收入
     */
    @TableField("income_level")
    private String incomeLevel;

    /**
     * 是否常住人口：0-否，1-是
     */
    @TableField("is_resident")
    private Integer isResident;

    /**
     * 是否流动人口：0-否，1-是
     */
    @TableField("is_migrant")
    private Integer isMigrant;

    /**
     * 流动原因
     */
    @TableField("migration_reason")
    private String migrationReason;

    /**
     * 紧急联系人
     */
    @TableField("emergency_contact")
    private String emergencyContact;

    /**
     * 紧急联系人电话
     */
    @TableField("emergency_phone")
    private String emergencyPhone;

    /**
     * 与户主关系：本人/配偶/子女/父母/其他
     */
    @TableField("relationship_with_householder")
    private String relationshipWithHouseholder;

    /**
     * 是否户主：0-否，1-是
     */
    @TableField("is_householder")
    private Integer isHouseholder;

    /**
     * 所属家庭ID（关联family表）
     */
    @TableField("family_id")
    private Long familyId;

    /**
     * 所属村ID
     */
    @TableField("village_id")
    private Long villageId;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    @TableField(value = "created_by", fill = FieldFill.INSERT)
    private String createdBy;

    @TableField(value = "created_time", fill = FieldFill.INSERT)
    private LocalDateTime createdTime;

    @TableField(value = "updated_by", fill = FieldFill.INSERT_UPDATE)
    private String updatedBy;

    @TableField(value = "updated_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedTime;

    @TableLogic
    @TableField("is_deleted")
    private Integer isDeleted;

    @Version
    @TableField("version")
    private Integer version;
}

