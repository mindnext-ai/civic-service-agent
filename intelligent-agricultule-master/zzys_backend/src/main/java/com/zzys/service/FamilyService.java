package com.zzys.service;

import com.zzys.entity.Family;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

/**
 * 家庭信息管理服务接口
 */
public interface FamilyService {

    /**
     * 分页查询家庭列表
     */
    Map<String, Object> getFamilyPage(int page, int pageSize, Map<String, Object> params);

    /**
     * 根据ID获取家庭详情
     */
    Family getFamilyById(Long id);

    /**
     * 搜索家庭
     */
    List<Family> searchFamilies(String keyword, String povertyStatus);

    /**
     * 根据户主姓名查询家庭
     */
    List<Family> getFamiliesByHouseholderName(String name);

    /**
     * 根据身份证号查询家庭
     */
    Family getFamilyByIdCard(String idCard);

    /**
     * 根据村庄查询家庭列表
     */
    List<Family> getFamiliesByVillage(String village);

    /**
     * 创建家庭
     */
    boolean createFamily(Family family);

    /**
     * 更新家庭信息
     */
    boolean updateFamily(Family family);

    /**
     * 删除家庭
     */
    boolean deleteFamily(Long id);

    /**
     * 批量删除家庭
     */
    boolean batchDeleteFamilies(List<Long> ids);

    /**
     * 更新家庭贫困状态
     */
    boolean updateFamilyPovertyStatus(Long id, String povertyStatus);

    /**
     * 更新家庭收入信息
     */
    boolean updateFamilyIncome(Long id, Map<String, Object> incomeData);

    /**
     * 获取家庭统计信息
     */
    Map<String, Object> getFamilyStatistics(Long villageId);

    /**
     * 获取家庭总览统计
     */
    Map<String, Object> getFamilyOverview(Long villageId);

    /**
     * 获取贫困状况统计
     */
    Map<String, Object> getPovertyStatistics(Long villageId);

    /**
     * 获取收入来源统计
     */
    Map<String, Object> getIncomeSourceStatistics(Long villageId);

    /**
     * 获取村庄家庭分布统计
     */
    Map<String, Object> getVillageFamilyDistribution(Long villageId);

    /**
     * 批量导入家庭数据
     */
    Map<String, Object> importFamilies(MultipartFile file);

    /**
     * 导出家庭数据
     */
    byte[] exportFamilies(Map<String, Object> params);

    /**
     * 导出贫困家庭数据
     */
    byte[] exportPovertyFamilies(Map<String, Object> params);

    /**
     * 获取家庭成员信息
     */
    List<Map<String, Object>> getFamilyMembers(Long familyId);

    /**
     * 获取家庭农田信息
     */
    List<Map<String, Object>> getFamilyFields(Long familyId);

    /**
     * 获取家庭合作社信息
     */
    Map<String, Object> getFamilyCooperative(Long familyId);

    /**
     * 获取家庭收入历史
     */
    List<Map<String, Object>> getFamilyIncomeHistory(Long familyId);

    /**
     * 家庭贫困状况评估
     */
    Map<String, Object> assessFamilyPoverty(Long familyId);

    /**
     * 获取家庭帮扶建议
     */
    List<Map<String, Object>> getFamilySupportSuggestions(Long familyId);

    /**
     * 更新家庭帮扶记录
     */
    boolean updateFamilySupportRecord(Long familyId, Map<String, Object> supportData);
}
