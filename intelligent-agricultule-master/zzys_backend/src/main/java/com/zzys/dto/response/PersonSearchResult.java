package com.zzys.dto.response;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 人员信息检索结果DTO
 * 包含主表信息和关联模块数据
 */
@Data
public class PersonSearchResult {
    
    /**
     * 主表信息（户籍管理）
     */
    private Map<String, Object> householdInfo;
    
    /**
     * 关联模块数据
     */
    private Map<String, Object> farmerInfo;           // 农民信息
    private Map<String, Object> partyMemberInfo;       // 党员信息
    private Map<String, Object> veteranInfo;          // 退役军人信息
    private Map<String, Object> disabledPersonInfo;   // 残疾人士信息
    private Map<String, Object> elderlyInfo;          // 孤寡老人信息
    private Map<String, Object> leftBehindChildInfo; // 留守儿童信息
    private Map<String, Object> familyInfo;           // 家庭信息（作为户主）
    
    /**
     * 关联模块标识（哪些模块有数据）
     */
    private List<String> availableModules;
}

