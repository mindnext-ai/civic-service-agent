package com.zzys.dto.request;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 人员信息检索请求DTO
 * 以户籍管理表为主表，通过身份证号关联查询其他模块数据
 * 支持所有关联表的详细筛选条件
 */
@Data
public class PersonSearchRequest {
    
    /**
     * 分页参数
     */
    private Integer page = 1;
    private Integer pageSize = 10;
    
    /**
     * 是否导出Excel（不分页，导出所有匹配数据）
     */
    private Boolean exportExcel = false;
    
    /**
     * 导出时选择的字段列表（为空则导出所有字段）
     */
    private List<String> exportFields;
    
    /**
     * 基础筛选条件（基于户籍管理表）
     */
    private String name;              // 姓名
    private String idCard;            // 身份证号
    private String phone;             // 联系电话
    private String gender;            // 性别
    private Integer minAge;           // 最小年龄
    private Integer maxAge;           // 最大年龄
    private String education;         // 学历
    private String maritalStatus;     // 婚姻状况
    private String occupation;        // 职业
    private String politicalStatus;   // 政治面貌
    private String healthStatus;      // 健康状况
    private Integer isResident;       // 是否常住人口
    private Integer isMigrant;        // 是否流动人口
    private String address;           // 地址（模糊查询）
    private String nationality;       // 民族
    private String householdType;     // 户籍性质
    private String incomeLevel;       // 收入水平
    
    /**
     * 需要关联查询的模块（多选）
     * 可选值：farmer, partyMember, veteran, disabledPerson, elderly, leftBehindChild, family
     */
    private List<String> includeModules;
    
    /**
     * 农民筛选条件
     */
    private Integer farmerStatus;      // 农民状态：1-在籍 2-外出务工 3-退出农业生产
    private String jobRole;           // 职业角色
    private String professionalTitle; // 农业技术职称
    private String specialSkill;       // 特殊技能
    private String farmerEducation;   // 农民学历
    
    /**
     * 党员筛选条件
     */
    private String partyBranch;       // 所属党支部
    private String partyPosition;     // 党内职务
    private String partyStatus;       // 党员状态
    private String joinType;          // 入党类型
    private Integer minPartyAge;      // 最小党龄
    private Integer maxPartyAge;      // 最大党龄
    private String workStatus;        // 工作状态
    
    /**
     * 退役军人筛选条件
     */
    private String serviceType;       // 服役类型
    private String settlementType;    // 安置方式
    private Boolean hasMerit;          // 是否立功
    private String militaryBranch;    // 军种
    private String militaryType;      // 兵种
    private Integer minServiceYears;  // 最小服役年限
    private Integer maxServiceYears;  // 最大服役年限
    private String veteranEmploymentStatus; // 就业状态
    
    /**
     * 残疾人士筛选条件
     */
    private String disabilityType;    // 残疾类别
    private String disabilityLevel;    // 残疾等级
    private String attentionLevel;     // 关注等级
    private String selfCare;           // 自理能力
    private String disabledEmploymentStatus; // 就业状况
    private Boolean hasSubsidy;        // 是否享受补贴
    
    /**
     * 孤寡老人筛选条件
     */
    private String elderlySelfCare;   // 自理能力
    private String attentionLevelElderly; // 关注等级
    private String healthStatusElderly; // 健康状况
    private String medicalInsurance;  // 医疗保险
    private Boolean hasChronicDiseases; // 是否有慢性病
    
    /**
     * 留守儿童筛选条件
     */
    private String schoolName;         // 学校名称
    private String grade;              // 年级
    private String attentionLevelChild; // 关注等级
    private String guardianRelation;  // 监护人关系
    private Boolean hasFather;         // 是否有父亲信息
    private Boolean hasMother;         // 是否有母亲信息
    
    /**
     * 家庭筛选条件
     */
    private String familyHouseholdType; // 户籍性质
    private String povertyStatus;     // 贫困状况
    private String incomeSource;       // 收入来源
    private Integer minFamilyPopulation; // 最小家庭人口
    private Integer maxFamilyPopulation; // 最大家庭人口
    private BigDecimal minAnnualIncome; // 最小年收入
    private BigDecimal maxAnnualIncome; // 最大年收入
    private BigDecimal minLandArea;    // 最小土地面积
    private BigDecimal maxLandArea;     // 最大土地面积
    
    /**
     * 村庄ID（用于数据隔离，从当前用户获取）
     */
    private Long villageId;
}
