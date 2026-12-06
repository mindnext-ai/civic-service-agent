package com.zzys.service.impl;

import com.zzys.entity.Family;
import com.zzys.entity.HouseholdRegistration;
import com.zzys.repository.FamilyMapper;
import com.zzys.repository.HouseholdRegistrationMapper;
import com.zzys.service.FamilyService;
import com.zzys.utils.GetCurrentUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class FamilyServiceImpl implements FamilyService {

    @Autowired
    private FamilyMapper familyMapper;
    
    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;
    
    @Autowired
    private HouseholdRegistrationMapper householdRegistrationMapper;

    @Override
    public Map<String, Object> getFamilyPage(int page, int pageSize, Map<String, Object> params) {
        System.out.println("=== 开始查询家庭数据 ===");
        System.out.println("分页参数: page=" + page + ", pageSize=" + pageSize);
        System.out.println("查询参数: " + params);

        // 计算偏移量
        int offset = (page - 1) * pageSize;

        // 查询数据
        List<Family> records = familyMapper.selectFamilyPage(offset, pageSize, params);
        long total = familyMapper.countFamilies(params);

        System.out.println("=== 查询结果 ===");
        System.out.println("总记录数: " + total);
        System.out.println("当前页记录数: " + records.size());

        // 构建分页结果
        Map<String, Object> result = new HashMap<>();
        result.put("records", records);
        result.put("total", total);
        result.put("current", page);
        result.put("size", pageSize);
        result.put("pages", (total + pageSize - 1) / pageSize);

        return result;
    }

    @Override
    public Family getFamilyById(Long id) {
        return familyMapper.selectById(id);
    }

    @Override
    public List<Family> searchFamilies(String keyword, String povertyStatus) {
        return familyMapper.searchFamilies(keyword, povertyStatus);
    }

    @Override
    public List<Family> getFamiliesByHouseholderName(String name) {
        return familyMapper.getFamiliesByHouseholderName(name);
    }

    @Override
    public Family getFamilyByIdCard(String idCard) {
        return familyMapper.getFamilyByIdCard(idCard);
    }

    @Override
    public List<Family> getFamiliesByVillage(String village) {
        return familyMapper.getFamiliesByVillage(village);
    }

    @Override
    public boolean createFamily(Family family) {
        // 验证户主身份证号是否在户籍管理表中存在
        if (family.getHouseholderIdCard() != null && !family.getHouseholderIdCard().trim().isEmpty()) {
            HouseholdRegistration household = householdRegistrationMapper.selectByIdCard(family.getHouseholderIdCard());
            if (household == null) {
                throw new IllegalArgumentException("户主身份证号不存在于人口管理中，请先录入人口信息。");
            }
        }
        
        family.setCreatedTime(LocalDateTime.now());
        family.setUpdatedTime(LocalDateTime.now());
        family.setCreatedBy(getCurrentUserUtils.getCurrentUser().getRealName());
        family.setUpdatedBy(getCurrentUserUtils.getCurrentUser().getRealName());
        family.setIsDeleted(0);
        family.setVersion(1L);
        return familyMapper.insert(family) > 0;
    }

    @Override
    public boolean updateFamily(Family family) {
        family.setUpdatedTime(LocalDateTime.now());
        family.setUpdatedBy(getCurrentUserUtils.getCurrentUser().getRealName());
        return familyMapper.updateById(family) > 0;
    }

    @Override
    public boolean deleteFamily(Long id) {
        return familyMapper.deleteById(id) > 0;
    }

    @Override
    public boolean batchDeleteFamilies(List<Long> ids) {
        return familyMapper.batchDeleteByIds(ids) > 0;
    }

    @Override
    public boolean updateFamilyPovertyStatus(Long id, String povertyStatus) {
        return familyMapper.updateFamilyPovertyStatus(id, povertyStatus) > 0;
    }

    @Override
    public boolean updateFamilyIncome(Long id, Map<String, Object> incomeData) {
        return familyMapper.updateFamilyIncome(id, incomeData) > 0;
    }

    @Override
    public Map<String, Object> getFamilyStatistics(Long villageId) {
        Map<String, Object> statistics = new HashMap<>();
        
        // 总家庭数
        Map<String, Object> params = new HashMap<>();
        params.put("villageId", villageId);
        long totalFamilies = familyMapper.countFamilies(params);
        statistics.put("totalFamilies", totalFamilies);
        
        // 总人口数
        Long totalPopulation = familyMapper.getTotalPopulation(villageId);
        statistics.put("totalPopulation", totalPopulation != null ? totalPopulation : 0);
        
        // 总务农人数
        Long totalFarmers = familyMapper.getTotalFarmers(villageId);
        statistics.put("totalFarmers", totalFarmers != null ? totalFarmers : 0);
        
        // 总土地面积
        Double totalLandArea = familyMapper.getTotalLandArea(villageId);
        statistics.put("totalLandArea", totalLandArea != null ? totalLandArea : 0.0);
        
        return statistics;
    }

    @Override
    public Map<String, Object> getFamilyOverview(Long villageId) {
        Map<String, Object> overview = new HashMap<>();
        
        // 基础统计信息
        Map<String, Object> statistics = getFamilyStatistics(villageId);
        overview.putAll(statistics);
        
        // 贫困状况分布
        List<Map<String, Object>> povertyDistribution = familyMapper.getPovertyDistribution(villageId);
        overview.put("povertyDistribution", povertyDistribution);
        
        // 收入来源分布
        List<Map<String, Object>> incomeSourceDistribution = familyMapper.getIncomeSourceDistribution(villageId);
        overview.put("incomeSourceDistribution", incomeSourceDistribution);
        
        // 村庄分布
        List<Map<String, Object>> villageDistribution = familyMapper.getVillageDistribution(villageId);
        overview.put("villageDistribution", villageDistribution);
        
        return overview;
    }

    @Override
    public Map<String, Object> getPovertyStatistics(Long villageId) {
        return familyMapper.getPovertyStatistics(villageId);
    }

    @Override
    public Map<String, Object> getIncomeSourceStatistics(Long villageId) {
        return familyMapper.getIncomeSourceStatistics(villageId);
    }

    @Override
    public Map<String, Object> getVillageFamilyDistribution(Long villageId) {
        return familyMapper.getVillageFamilyDistribution(villageId);
    }

    @Override
    public Map<String, Object> importFamilies(MultipartFile file) {
        // TODO: 实现Excel导入逻辑
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("message", "导入功能待实现");
        return result;
    }

    @Override
    public byte[] exportFamilies(Map<String, Object> params) {
        // TODO: 实现Excel导出逻辑
        return new byte[0];
    }

    @Override
    public byte[] exportPovertyFamilies(Map<String, Object> params) {
        // TODO: 实现贫困家庭Excel导出逻辑
        return new byte[0];
    }

    @Override
    public List<Map<String, Object>> getFamilyMembers(Long familyId) {
        return familyMapper.getFamilyMembers(familyId);
    }

    @Override
    public List<Map<String, Object>> getFamilyFields(Long familyId) {
        return familyMapper.getFamilyFields(familyId);
    }

    @Override
    public Map<String, Object> getFamilyCooperative(Long familyId) {
        return familyMapper.getFamilyCooperative(familyId);
    }

    @Override
    public List<Map<String, Object>> getFamilyIncomeHistory(Long familyId) {
        return familyMapper.getFamilyIncomeHistory(familyId);
    }

    @Override
    public Map<String, Object> assessFamilyPoverty(Long familyId) {
        // TODO: 实现贫困状况评估逻辑
        Map<String, Object> assessment = new HashMap<>();
        assessment.put("familyId", familyId);
        assessment.put("assessment", "评估功能待实现");
        return assessment;
    }

    @Override
    public List<Map<String, Object>> getFamilySupportSuggestions(Long familyId) {
        // TODO: 实现帮扶建议逻辑
        return familyMapper.getFamilySupportSuggestions(familyId);
    }

    @Override
    public boolean updateFamilySupportRecord(Long familyId, Map<String, Object> supportData) {
        // TODO: 实现帮扶记录更新逻辑
        return familyMapper.updateFamilySupportRecord(familyId, supportData) > 0;
    }
}
