package com.zzys.repository;

import com.zzys.entity.Field;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

/**
 * 农田信息Mapper接口
 */
@Mapper
public interface FieldMapper {

    /**
     * 分页查询农田列表
     */
    @Select("<script>" +
            "SELECT id, field_name, farmer_id, location_code, land_type, soil_type, " +
            "field_area, right_type, right_term, main_crop, planting_cycle, soil_moisture, " +
            "irrigation_type, subsidy_status, monitor_device_id, last_inspect_time, " +
            "fertilizer_record, disaster_record, village_id, remark, " +
            "created_by, created_time, updated_by, updated_time, is_deleted, version " +
            "FROM field " +
            "WHERE is_deleted = 0 " +
            "<if test='params.villageId != null'>" +
            "AND village_id = #{params.villageId} " +
            "</if>" +
            "<if test='params.fieldName != null and params.fieldName != \"\"'>" +
            "AND field_name LIKE CONCAT('%', #{params.fieldName}, '%') " +
            "</if>" +
            "<if test='params.landType != null and params.landType != \"\"'>" +
            "AND land_type = #{params.landType} " +
            "</if>" +
            "<if test='params.mainCrop != null and params.mainCrop != \"\"'>" +
            "AND main_crop LIKE CONCAT('%', #{params.mainCrop}, '%') " +
            "</if>" +
            "<if test='params.subsidyStatus != null and params.subsidyStatus != \"\"'>" +
            "AND subsidy_status = #{params.subsidyStatus} " +
            "</if>" +
            "ORDER BY created_time DESC " +
            "LIMIT #{offset}, #{limit}" +
            "</script>")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "fieldName", column = "field_name"),
        @Result(property = "farmerId", column = "farmer_id"),
        @Result(property = "locationCode", column = "location_code"),
        @Result(property = "landType", column = "land_type"),
        @Result(property = "soilType", column = "soil_type"),
        @Result(property = "fieldArea", column = "field_area"),
        @Result(property = "rightType", column = "right_type"),
        @Result(property = "rightTerm", column = "right_term"),
        @Result(property = "mainCrop", column = "main_crop"),
        @Result(property = "plantingCycle", column = "planting_cycle"),
        @Result(property = "soilMoisture", column = "soil_moisture"),
        @Result(property = "irrigationType", column = "irrigation_type"),
        @Result(property = "subsidyStatus", column = "subsidy_status"),
        @Result(property = "monitorDeviceId", column = "monitor_device_id"),
        @Result(property = "lastInspectTime", column = "last_inspect_time"),
        @Result(property = "fertilizerRecord", column = "fertilizer_record"),
        @Result(property = "disasterRecord", column = "disaster_record"),
        @Result(property = "villageId", column = "village_id"),
        @Result(property = "remark", column = "remark"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    List<Field> selectFieldPage(@Param("offset") int offset, @Param("limit") int limit, @Param("params") Map<String, Object> params);

    /**
     * 统计农田总数
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM field WHERE is_deleted = 0 " +
            "<if test='params.villageId != null'>" +
            "AND village_id = #{params.villageId} " +
            "</if>" +
            "<if test='params.fieldName != null and params.fieldName != \"\"'>" +
            "AND field_name LIKE CONCAT('%', #{params.fieldName}, '%') " +
            "</if>" +
            "<if test='params.landType != null and params.landType != \"\"'>" +
            "AND land_type = #{params.landType} " +
            "</if>" +
            "<if test='params.mainCrop != null and params.mainCrop != \"\"'>" +
            "AND main_crop LIKE CONCAT('%', #{params.mainCrop}, '%') " +
            "</if>" +
            "<if test='params.subsidyStatus != null and params.subsidyStatus != \"\"'>" +
            "AND subsidy_status = #{params.subsidyStatus} " +
            "</if>" +
            "</script>")
    long countFields(@Param("params") Map<String, Object> params);

    /**
     * 根据ID查询农田
     */
    @Select("SELECT * FROM field WHERE id = #{id} AND is_deleted = 0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "fieldName", column = "field_name"),
        @Result(property = "farmerId", column = "farmer_id"),
        @Result(property = "locationCode", column = "location_code"),
        @Result(property = "landType", column = "land_type"),
        @Result(property = "soilType", column = "soil_type"),
        @Result(property = "fieldArea", column = "field_area"),
        @Result(property = "rightType", column = "right_type"),
        @Result(property = "rightTerm", column = "right_term"),
        @Result(property = "mainCrop", column = "main_crop"),
        @Result(property = "plantingCycle", column = "planting_cycle"),
        @Result(property = "soilMoisture", column = "soil_moisture"),
        @Result(property = "irrigationType", column = "irrigation_type"),
        @Result(property = "subsidyStatus", column = "subsidy_status"),
        @Result(property = "monitorDeviceId", column = "monitor_device_id"),
        @Result(property = "lastInspectTime", column = "last_inspect_time"),
        @Result(property = "fertilizerRecord", column = "fertilizer_record"),
        @Result(property = "disasterRecord", column = "disaster_record"),
        @Result(property = "villageId", column = "village_id"),
        @Result(property = "remark", column = "remark"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    Field selectById(Long id);

    /**
     * 插入农田
     */
    @Insert("INSERT INTO field (field_name, farmer_id, location_code, land_type, soil_type, " +
            "field_area, right_type, right_term, main_crop, planting_cycle, soil_moisture, " +
            "irrigation_type, subsidy_status, monitor_device_id, last_inspect_time, " +
            "fertilizer_record, disaster_record, village_id, remark, " +
            "created_by, created_time, updated_by, updated_time, is_deleted, version) " +
            "VALUES (#{fieldName}, #{farmerId}, #{locationCode}, #{landType}, #{soilType}, " +
            "#{fieldArea}, #{rightType}, #{rightTerm}, #{mainCrop}, #{plantingCycle}, #{soilMoisture}, " +
            "#{irrigationType}, #{subsidyStatus}, #{monitorDeviceId}, #{lastInspectTime}, " +
            "#{fertilizerRecord}, #{disasterRecord}, #{villageId}, #{remark}, " +
            "#{createdBy}, #{createdTime}, #{updatedBy}, #{updatedTime}, #{isDeleted}, #{version})")
    int insert(Field field);

    /**
     * 更新农田
     */
    @Update("UPDATE field SET field_name = #{fieldName}, farmer_id = #{farmerId}, " +
            "location_code = #{locationCode}, land_type = #{landType}, soil_type = #{soilType}, " +
            "field_area = #{fieldArea}, right_type = #{rightType}, right_term = #{rightTerm}, " +
            "main_crop = #{mainCrop}, planting_cycle = #{plantingCycle}, soil_moisture = #{soilMoisture}, " +
            "irrigation_type = #{irrigationType}, subsidy_status = #{subsidyStatus}, " +
            "monitor_device_id = #{monitorDeviceId}, last_inspect_time = #{lastInspectTime}, " +
            "fertilizer_record = #{fertilizerRecord}, disaster_record = #{disasterRecord}, " +
            "village_id = #{villageId}, remark = #{remark}, updated_by = #{updatedBy}, " +
            "updated_time = #{updatedTime}, version = #{version} + 1 " +
            "WHERE id = #{id} AND is_deleted = 0")
    int updateById(Field field);

    /**
     * 删除农田
     */
    @Update("UPDATE field SET is_deleted = 1, updated_time = NOW() WHERE id = #{id}")
    int deleteById(Long id);

    /**
     * 批量删除农田
     */
    @Update("<script>" +
            "UPDATE field SET is_deleted = 1, updated_time = NOW() WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    int batchDeleteByIds(@Param("ids") List<Long> ids);

    /**
     * 搜索农田
     */
    @Select("<script>" +
            "SELECT * FROM field WHERE is_deleted = 0 " +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (field_name LIKE CONCAT('%', #{keyword}, '%') " +
            "OR location_code LIKE CONCAT('%', #{keyword}, '%') " +
            "OR main_crop LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "<if test='landType != null and landType != \"\"'>" +
            "AND land_type = #{landType} " +
            "</if>" +
            "ORDER BY created_time DESC" +
            "</script>")
    List<Field> searchFields(@Param("keyword") String keyword, @Param("landType") String landType);

    /**
     * 根据农民ID查询农田
     */
    @Select("SELECT * FROM field WHERE farmer_id = #{farmerId} AND is_deleted = 0")
    List<Field> getFieldsByFarmerId(Long farmerId);

    /**
     * 根据村庄ID查询农田
     */
    @Select("SELECT * FROM field WHERE village_id = #{villageId} AND is_deleted = 0")
    List<Field> getFieldsByVillageId(Long villageId);

    /**
     * 根据地理编码查询农田
     */
    @Select("SELECT * FROM field WHERE location_code = #{locationCode} AND is_deleted = 0")
    Field getFieldByLocationCode(String locationCode);

    /**
     * 根据作物类型查询农田
     */
    @Select("SELECT * FROM field WHERE main_crop LIKE CONCAT('%', #{crop}, '%') AND is_deleted = 0")
    List<Field> getFieldsByCrop(String crop);

    /**
     * 更新农田补贴状态
     */
    @Update("UPDATE field SET subsidy_status = #{subsidyStatus}, updated_time = NOW() WHERE id = #{id}")
    int updateFieldSubsidyStatus(@Param("id") Long id, @Param("subsidyStatus") String subsidyStatus);

    /**
     * 更新农田土壤墒情
     */
    @Update("UPDATE field SET soil_moisture = #{soilMoisture}, updated_time = NOW() WHERE id = #{id}")
    int updateFieldSoilMoisture(@Param("id") Long id, @Param("soilMoisture") Object soilMoisture);

    /**
     * 更新农田巡查记录
     */
    @Update("UPDATE field SET last_inspect_time = #{inspectionData.lastInspectTime}, " +
            "fertilizer_record = #{inspectionData.fertilizerRecord}, " +
            "disaster_record = #{inspectionData.disasterRecord}, updated_time = NOW() WHERE id = #{id}")
    int updateFieldInspection(@Param("id") Long id, @Param("inspectionData") Map<String, Object> inspectionData);

    /**
     * 获取总面积
     */
    @Select("<script>" +
            "SELECT SUM(field_area) FROM field WHERE is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "</script>")
    Double getTotalArea(@Param("villageId") Long villageId);

    /**
     * 获取平均面积
     */
    @Select("<script>" +
            "SELECT AVG(field_area) FROM field WHERE is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "</script>")
    Double getAverageArea(@Param("villageId") Long villageId);

    /**
     * 获取补贴农田数
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM field WHERE " +
            "subsidy_status IN ('GRAIN_SUBSIDY', '种粮补贴', 'HIGH_STANDARD_SUBSIDY', '高标准补贴', 'OTHER_SUBSIDY', '其他补贴') " +
            "AND is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "</script>")
    Long getSubsidyCount(@Param("villageId") Long villageId);

    /**
     * 获取土地类型分布
     */
    @Select("<script>" +
            "SELECT " +
            "CASE " +
            "  WHEN land_type = 'CROPLAND' OR land_type = '耕地' THEN '耕地' " +
            "  WHEN land_type = 'FOREST_LAND' OR land_type = '林地' THEN '林地' " +
            "  WHEN land_type = 'GRASSLAND' OR land_type = '草地' THEN '草地' " +
            "  WHEN land_type = 'WATERS' OR land_type = '水域' OR land_type = '鱼塘' THEN '水域' " +
            "  WHEN land_type = 'CONSTRUCTION_LAND' OR land_type = '建设用地' THEN '建设用地' " +
            "  WHEN land_type = 'UNUSED_LAND' OR land_type = '未利用地' THEN '未利用地' " +
            "  WHEN land_type = '加工厂' THEN '加工厂' " +
            "  WHEN land_type = '果园' THEN '果园' " +
            "  WHEN land_type = '菜地' THEN '菜地' " +
            "  WHEN land_type = '茶园' THEN '茶园' " +
            "  ELSE land_type " +
            "END as land_type, " +
            "COUNT(*) as count " +
            "FROM field WHERE is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "GROUP BY " +
            "CASE " +
            "  WHEN land_type = 'CROPLAND' OR land_type = '耕地' THEN '耕地' " +
            "  WHEN land_type = 'FOREST_LAND' OR land_type = '林地' THEN '林地' " +
            "  WHEN land_type = 'GRASSLAND' OR land_type = '草地' THEN '草地' " +
            "  WHEN land_type = 'WATERS' OR land_type = '水域' OR land_type = '鱼塘' THEN '水域' " +
            "  WHEN land_type = 'CONSTRUCTION_LAND' OR land_type = '建设用地' THEN '建设用地' " +
            "  WHEN land_type = 'UNUSED_LAND' OR land_type = '未利用地' THEN '未利用地' " +
            "  WHEN land_type = '加工厂' THEN '加工厂' " +
            "  WHEN land_type = '果园' THEN '果园' " +
            "  WHEN land_type = '菜地' THEN '菜地' " +
            "  WHEN land_type = '茶园' THEN '茶园' " +
            "  ELSE land_type " +
            "END" +
            "</script>")
    List<Map<String, Object>> getLandTypeDistribution(@Param("villageId") Long villageId);

    /**
     * 获取补贴状态分布
     */
    @Select("<script>" +
            "SELECT " +
            "CASE " +
            "  WHEN subsidy_status = 'NO_SUBSIDY' OR subsidy_status = '无补贴' THEN '无补贴' " +
            "  WHEN subsidy_status = 'GRAIN_SUBSIDY' OR subsidy_status = '种粮补贴' THEN '种粮补贴' " +
            "  WHEN subsidy_status = 'HIGH_STANDARD_SUBSIDY' OR subsidy_status = '高标准补贴' THEN '高标准补贴' " +
            "  WHEN subsidy_status = 'OTHER_SUBSIDY' OR subsidy_status = '其他补贴' THEN '其他补贴' " +
            "  ELSE '无补贴' " +
            "END as subsidy_status, " +
            "COUNT(*) as count " +
            "FROM field WHERE is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "GROUP BY " +
            "CASE " +
            "  WHEN subsidy_status = 'NO_SUBSIDY' OR subsidy_status = '无补贴' THEN '无补贴' " +
            "  WHEN subsidy_status = 'GRAIN_SUBSIDY' OR subsidy_status = '种粮补贴' THEN '种粮补贴' " +
            "  WHEN subsidy_status = 'HIGH_STANDARD_SUBSIDY' OR subsidy_status = '高标准补贴' THEN '高标准补贴' " +
            "  WHEN subsidy_status = 'OTHER_SUBSIDY' OR subsidy_status = '其他补贴' THEN '其他补贴' " +
            "  ELSE '无补贴' " +
            "END" +
            "</script>")
    List<Map<String, Object>> getSubsidyDistribution(@Param("villageId") Long villageId);

    /**
     * 获取村庄分布
     */
    @Select("SELECT village_id, COUNT(*) as count FROM field WHERE is_deleted = 0 GROUP BY village_id")
    List<Map<String, Object>> getVillageDistribution();

    /**
     * 获取土地类型统计
     */
    @Select("SELECT land_type, COUNT(*) as count FROM field WHERE is_deleted = 0 GROUP BY land_type")
    Map<String, Object> getLandTypeStatistics();

    /**
     * 获取作物种植统计
     */
    @Select("SELECT main_crop, COUNT(*) as count FROM field WHERE is_deleted = 0 GROUP BY main_crop")
    Map<String, Object> getCropStatistics();

    /**
     * 获取补贴状态统计
     */
    @Select("SELECT subsidy_status, COUNT(*) as count FROM field WHERE is_deleted = 0 GROUP BY subsidy_status")
    Map<String, Object> getSubsidyStatistics();

    /**
     * 获取村庄农田分布统计
     */
    @Select("SELECT village_id, COUNT(*) as count FROM field WHERE is_deleted = 0 GROUP BY village_id")
    Map<String, Object> getVillageFieldDistribution();

    /**
     * 获取农田面积统计
     */
    @Select("SELECT MIN(field_area) as min_area, MAX(field_area) as max_area, " +
            "AVG(field_area) as avg_area, SUM(field_area) as total_area " +
            "FROM field WHERE is_deleted = 0")
    Map<String, Object> getFieldAreaStatistics();

    /**
     * 获取农田责任农民信息
     */
    @Select("SELECT f.*, farmer.farmer_name FROM field f " +
            "LEFT JOIN farmer ON f.farmer_id = farmer.id " +
            "WHERE f.id = #{fieldId} AND f.is_deleted = 0")
    Map<String, Object> getFieldFarmer(Long fieldId);

    /**
     * 获取农田所属村庄信息
     */
    @Select("SELECT f.*, village.village_name FROM field f " +
            "LEFT JOIN village ON f.village_id = village.id " +
            "WHERE f.id = #{fieldId} AND f.is_deleted = 0")
    Map<String, Object> getFieldVillage(Long fieldId);

    /**
     * 获取农田监测设备信息
     */
    @Select("SELECT * FROM monitor_device WHERE device_id = " +
            "(SELECT monitor_device_id FROM field WHERE id = #{fieldId})")
    Map<String, Object> getFieldMonitorDevice(Long fieldId);

    /**
     * 获取农田种植历史
     */
    @Select("SELECT * FROM field_planting_history WHERE field_id = #{fieldId} ORDER BY planting_time DESC")
    List<Map<String, Object>> getFieldPlantingHistory(Long fieldId);

    /**
     * 获取农田施肥记录
     */
    @Select("SELECT * FROM field_fertilizer_record WHERE field_id = #{fieldId} ORDER BY fertilizer_time DESC")
    List<Map<String, Object>> getFieldFertilizerRecords(Long fieldId);

    /**
     * 获取农田灾害记录
     */
    @Select("SELECT * FROM field_disaster_record WHERE field_id = #{fieldId} ORDER BY disaster_time DESC")
    List<Map<String, Object>> getFieldDisasterRecords(Long fieldId);

    /**
     * 获取农田种植建议
     */
    @Select("SELECT * FROM field_planting_suggestion WHERE field_id = #{fieldId}")
    List<Map<String, Object>> getFieldPlantingSuggestions(Long fieldId);

    /**
     * 获取农田灌溉建议
     */
    @Select("SELECT * FROM field_irrigation_suggestion WHERE field_id = #{fieldId}")
    List<Map<String, Object>> getFieldIrrigationSuggestions(Long fieldId);

    /**
     * 获取农田施肥建议
     */
    @Select("SELECT * FROM field_fertilizer_suggestion WHERE field_id = #{fieldId}")
    List<Map<String, Object>> getFieldFertilizerSuggestions(Long fieldId);

    /**
     * 农田病虫害预警
     */
    @Select("SELECT * FROM field_pest_warning WHERE field_id = #{fieldId} AND warning_level > 0")
    Map<String, Object> getFieldPestWarning(Long fieldId);

    /**
     * 农田环境监测数据
     */
    @Select("SELECT * FROM field_environmental_data WHERE field_id = #{fieldId} ORDER BY record_time DESC LIMIT 1")
    Map<String, Object> getFieldEnvironmentalData(Long fieldId);

    /**
     * 农田补贴申请
     */
    @Insert("INSERT INTO field_subsidy_application (field_id, subsidy_type, application_amount, " +
            "application_reason, application_time) VALUES (#{fieldId}, #{subsidyData.subsidyType}, " +
            "#{subsidyData.applicationAmount}, #{subsidyData.applicationReason}, NOW())")
    int applyFieldSubsidy(@Param("fieldId") Long fieldId, @Param("subsidyData") Map<String, Object> subsidyData);

    /**
     * 农田流转申请
     */
    @Insert("INSERT INTO field_transfer_application (field_id, transfer_type, transfer_area, " +
            "transfer_price, application_reason, application_time) VALUES (#{fieldId}, #{transferData.transferType}, " +
            "#{transferData.transferArea}, #{transferData.transferPrice}, #{transferData.applicationReason}, NOW())")
    int applyFieldTransfer(@Param("fieldId") Long fieldId, @Param("transferData") Map<String, Object> transferData);
}
