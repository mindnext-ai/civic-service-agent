package com.zzys.service.impl;

import com.zzys.entity.Field;
import com.zzys.repository.FieldMapper;
import com.zzys.service.FieldService;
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
public class FieldServiceImpl implements FieldService {

    @Autowired
    private FieldMapper fieldMapper;
    
    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;

    @Override
    public Map<String, Object> getFieldPage(int page, int pageSize, Map<String, Object> params) {
        System.out.println("=== 开始查询农田数据 ===");
        System.out.println("分页参数: page=" + page + ", pageSize=" + pageSize);
        System.out.println("查询参数: " + params);

        // 计算偏移量
        int offset = (page - 1) * pageSize;

        // 查询数据
        List<Field> records = fieldMapper.selectFieldPage(offset, pageSize, params);
        long total = fieldMapper.countFields(params);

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
    public Field getFieldById(Long id) {
        return fieldMapper.selectById(id);
    }

    @Override
    public List<Field> searchFields(String keyword, String landType) {
        return fieldMapper.searchFields(keyword, landType);
    }

    @Override
    public List<Field> getFieldsByFarmerId(Long farmerId) {
        return fieldMapper.getFieldsByFarmerId(farmerId);
    }

    @Override
    public List<Field> getFieldsByVillageId(Long villageId) {
        return fieldMapper.getFieldsByVillageId(villageId);
    }

    @Override
    public Field getFieldByLocationCode(String locationCode) {
        return fieldMapper.getFieldByLocationCode(locationCode);
    }

    @Override
    public List<Field> getFieldsByCrop(String crop) {
        return fieldMapper.getFieldsByCrop(crop);
    }

    @Override
    public boolean createField(Field field) {
        field.setCreatedTime(LocalDateTime.now());
        field.setUpdatedTime(LocalDateTime.now());
        field.setCreatedBy(getCurrentUserUtils.getCurrentUser().getRealName());
        field.setUpdatedBy(getCurrentUserUtils.getCurrentUser().getRealName());
        field.setIsDeleted(0);
        field.setVersion(1L);
        return fieldMapper.insert(field) > 0;
    }

    @Override
    public boolean updateField(Field field) {
        field.setUpdatedTime(LocalDateTime.now());
        field.setUpdatedBy(getCurrentUserUtils.getCurrentUser().getRealName());
        return fieldMapper.updateById(field) > 0;
    }

    @Override
    public boolean deleteField(Long id) {
        return fieldMapper.deleteById(id) > 0;
    }

    @Override
    public boolean batchDeleteFields(List<Long> ids) {
        return fieldMapper.batchDeleteByIds(ids) > 0;
    }

    @Override
    public boolean updateFieldSubsidyStatus(Long id, String subsidyStatus) {
        return fieldMapper.updateFieldSubsidyStatus(id, subsidyStatus) > 0;
    }

    @Override
    public boolean updateFieldSoilMoisture(Long id, Object soilMoisture) {
        return fieldMapper.updateFieldSoilMoisture(id, soilMoisture) > 0;
    }

    @Override
    public boolean updateFieldInspection(Long id, Map<String, Object> inspectionData) {
        return fieldMapper.updateFieldInspection(id, inspectionData) > 0;
    }

    @Override
    public Map<String, Object> getFieldStatistics(Long villageId) {
        Map<String, Object> statistics = new HashMap<>();
        
        // 总农田数
        Map<String, Object> params = new HashMap<>();
        if (villageId != null) {
            params.put("villageId", villageId);
        }
        long totalFields = fieldMapper.countFields(params);
        statistics.put("totalFields", totalFields);
        
        // 总面积
        Double totalArea = fieldMapper.getTotalArea(villageId);
        statistics.put("totalArea", totalArea != null ? totalArea : 0.0);
        
        // 平均面积
        Double averageArea = fieldMapper.getAverageArea(villageId);
        statistics.put("averageArea", averageArea != null ? averageArea : 0.0);
        
        // 补贴农田数
        Long subsidyCount = fieldMapper.getSubsidyCount(villageId);
        statistics.put("subsidyCount", subsidyCount != null ? subsidyCount : 0);
        
        return statistics;
    }

    @Override
    public Map<String, Object> getFieldOverview(Long villageId) {
        Map<String, Object> overview = new HashMap<>();
        
        // 土地类型分布
        List<Map<String, Object>> landTypeDistribution = fieldMapper.getLandTypeDistribution(villageId);
        overview.put("landTypeDistribution", landTypeDistribution);
        
        // 补贴状态分布
        List<Map<String, Object>> subsidyDistribution = fieldMapper.getSubsidyDistribution(villageId);
        overview.put("subsidyDistribution", subsidyDistribution);
        
        // 村庄分布
        List<Map<String, Object>> villageDistribution = fieldMapper.getVillageDistribution();
        overview.put("villageDistribution", villageDistribution);
        
        return overview;
    }

    @Override
    public Map<String, Object> getLandTypeStatistics() {
        return fieldMapper.getLandTypeStatistics();
    }

    @Override
    public Map<String, Object> getCropStatistics() {
        return fieldMapper.getCropStatistics();
    }

    @Override
    public Map<String, Object> getSubsidyStatistics() {
        return fieldMapper.getSubsidyStatistics();
    }

    @Override
    public Map<String, Object> getVillageFieldDistribution() {
        return fieldMapper.getVillageFieldDistribution();
    }

    @Override
    public Map<String, Object> getFieldAreaStatistics() {
        return fieldMapper.getFieldAreaStatistics();
    }

    @Override
    public Map<String, Object> importFields(MultipartFile file) {
        // TODO: 实现Excel导入逻辑
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("message", "导入功能待实现");
        return result;
    }

    @Override
    public byte[] exportFields(Map<String, Object> params) {
        // TODO: 实现Excel导出逻辑
        return new byte[0];
    }

    @Override
    public byte[] exportSubsidyFields(Map<String, Object> params) {
        // TODO: 实现补贴农田Excel导出逻辑
        return new byte[0];
    }

    @Override
    public Map<String, Object> getFieldFarmer(Long fieldId) {
        return fieldMapper.getFieldFarmer(fieldId);
    }

    @Override
    public Map<String, Object> getFieldVillage(Long fieldId) {
        return fieldMapper.getFieldVillage(fieldId);
    }

    @Override
    public Map<String, Object> getFieldMonitorDevice(Long fieldId) {
        return fieldMapper.getFieldMonitorDevice(fieldId);
    }

    @Override
    public List<Map<String, Object>> getFieldPlantingHistory(Long fieldId) {
        return fieldMapper.getFieldPlantingHistory(fieldId);
    }

    @Override
    public List<Map<String, Object>> getFieldFertilizerRecords(Long fieldId) {
        return fieldMapper.getFieldFertilizerRecords(fieldId);
    }

    @Override
    public List<Map<String, Object>> getFieldDisasterRecords(Long fieldId) {
        return fieldMapper.getFieldDisasterRecords(fieldId);
    }

    @Override
    public Map<String, Object> assessFieldSoilQuality(Long fieldId) {
        // TODO: 实现土壤质量评估逻辑
        Map<String, Object> assessment = new HashMap<>();
        assessment.put("fieldId", fieldId);
        assessment.put("assessment", "评估功能待实现");
        return assessment;
    }

    @Override
    public Map<String, Object> predictFieldYield(Long fieldId, Map<String, Object> predictionData) {
        // TODO: 实现产量预测逻辑
        Map<String, Object> prediction = new HashMap<>();
        prediction.put("fieldId", fieldId);
        prediction.put("prediction", "预测功能待实现");
        return prediction;
    }

    @Override
    public List<Map<String, Object>> getFieldPlantingSuggestions(Long fieldId) {
        return fieldMapper.getFieldPlantingSuggestions(fieldId);
    }

    @Override
    public List<Map<String, Object>> getFieldIrrigationSuggestions(Long fieldId) {
        return fieldMapper.getFieldIrrigationSuggestions(fieldId);
    }

    @Override
    public List<Map<String, Object>> getFieldFertilizerSuggestions(Long fieldId) {
        return fieldMapper.getFieldFertilizerSuggestions(fieldId);
    }

    @Override
    public Map<String, Object> getFieldPestWarning(Long fieldId) {
        return fieldMapper.getFieldPestWarning(fieldId);
    }

    @Override
    public Map<String, Object> getFieldEnvironmentalData(Long fieldId) {
        return fieldMapper.getFieldEnvironmentalData(fieldId);
    }

    @Override
    public boolean applyFieldSubsidy(Long fieldId, Map<String, Object> subsidyData) {
        // TODO: 实现补贴申请逻辑
        return fieldMapper.applyFieldSubsidy(fieldId, subsidyData) > 0;
    }

    @Override
    public boolean applyFieldTransfer(Long fieldId, Map<String, Object> transferData) {
        // TODO: 实现流转申请逻辑
        return fieldMapper.applyFieldTransfer(fieldId, transferData) > 0;
    }
}
