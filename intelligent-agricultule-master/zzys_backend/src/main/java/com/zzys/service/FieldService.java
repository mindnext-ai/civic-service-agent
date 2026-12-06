package com.zzys.service;

import com.zzys.entity.Field;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

/**
 * 农田信息管理服务接口
 */
public interface FieldService {

    /**
     * 分页查询农田列表
     */
    Map<String, Object> getFieldPage(int page, int pageSize, Map<String, Object> params);

    /**
     * 根据ID获取农田详情
     */
    Field getFieldById(Long id);

    /**
     * 搜索农田
     */
    List<Field> searchFields(String keyword, String landType);

    /**
     * 根据农民ID查询农田
     */
    List<Field> getFieldsByFarmerId(Long farmerId);

    /**
     * 根据村庄ID查询农田
     */
    List<Field> getFieldsByVillageId(Long villageId);

    /**
     * 根据地理编码查询农田
     */
    Field getFieldByLocationCode(String locationCode);

    /**
     * 根据作物类型查询农田
     */
    List<Field> getFieldsByCrop(String crop);

    /**
     * 创建农田
     */
    boolean createField(Field field);

    /**
     * 更新农田信息
     */
    boolean updateField(Field field);

    /**
     * 删除农田
     */
    boolean deleteField(Long id);

    /**
     * 批量删除农田
     */
    boolean batchDeleteFields(List<Long> ids);

    /**
     * 更新农田补贴状态
     */
    boolean updateFieldSubsidyStatus(Long id, String subsidyStatus);

    /**
     * 更新农田土壤墒情
     */
    boolean updateFieldSoilMoisture(Long id, Object soilMoisture);

    /**
     * 更新农田巡查记录
     */
    boolean updateFieldInspection(Long id, Map<String, Object> inspectionData);

    /**
     * 获取农田统计信息
     */
    Map<String, Object> getFieldStatistics(Long villageId);

    /**
     * 获取农田总览统计
     */
    Map<String, Object> getFieldOverview(Long villageId);

    /**
     * 获取土地类型统计
     */
    Map<String, Object> getLandTypeStatistics();

    /**
     * 获取作物种植统计
     */
    Map<String, Object> getCropStatistics();

    /**
     * 获取补贴状态统计
     */
    Map<String, Object> getSubsidyStatistics();

    /**
     * 获取村庄农田分布统计
     */
    Map<String, Object> getVillageFieldDistribution();

    /**
     * 获取农田面积统计
     */
    Map<String, Object> getFieldAreaStatistics();

    /**
     * 批量导入农田数据
     */
    Map<String, Object> importFields(MultipartFile file);

    /**
     * 导出农田数据
     */
    byte[] exportFields(Map<String, Object> params);

    /**
     * 导出补贴农田数据
     */
    byte[] exportSubsidyFields(Map<String, Object> params);

    /**
     * 获取农田责任农民信息
     */
    Map<String, Object> getFieldFarmer(Long fieldId);

    /**
     * 获取农田所属村庄信息
     */
    Map<String, Object> getFieldVillage(Long fieldId);

    /**
     * 获取农田监测设备信息
     */
    Map<String, Object> getFieldMonitorDevice(Long fieldId);

    /**
     * 获取农田种植历史
     */
    List<Map<String, Object>> getFieldPlantingHistory(Long fieldId);

    /**
     * 获取农田施肥记录
     */
    List<Map<String, Object>> getFieldFertilizerRecords(Long fieldId);

    /**
     * 获取农田灾害记录
     */
    List<Map<String, Object>> getFieldDisasterRecords(Long fieldId);

    /**
     * 农田土壤质量评估
     */
    Map<String, Object> assessFieldSoilQuality(Long fieldId);

    /**
     * 农田产量预测
     */
    Map<String, Object> predictFieldYield(Long fieldId, Map<String, Object> predictionData);

    /**
     * 获取农田种植建议
     */
    List<Map<String, Object>> getFieldPlantingSuggestions(Long fieldId);

    /**
     * 获取农田灌溉建议
     */
    List<Map<String, Object>> getFieldIrrigationSuggestions(Long fieldId);

    /**
     * 获取农田施肥建议
     */
    List<Map<String, Object>> getFieldFertilizerSuggestions(Long fieldId);

    /**
     * 农田病虫害预警
     */
    Map<String, Object> getFieldPestWarning(Long fieldId);

    /**
     * 农田环境监测数据
     */
    Map<String, Object> getFieldEnvironmentalData(Long fieldId);

    /**
     * 农田补贴申请
     */
    boolean applyFieldSubsidy(Long fieldId, Map<String, Object> subsidyData);

    /**
     * 农田流转申请
     */
    boolean applyFieldTransfer(Long fieldId, Map<String, Object> transferData);
}
