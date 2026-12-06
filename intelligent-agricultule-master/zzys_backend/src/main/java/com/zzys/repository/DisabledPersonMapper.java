package com.zzys.repository;

import com.zzys.entity.DisabledPerson;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

/**
 * 残疾人士信息Mapper接口
 */
@Mapper
public interface DisabledPersonMapper {

    /**
     * 分页查询残疾人士列表
     */
    @Select("<script>" +
            "SELECT id, name, gender, age, birthdate, id_number, registered_address, " +
            "address, phone, photo, disability_type, disability_level, disability_card_number, " +
            "disability_cause, disability_description, medical_needs, assistive_devices, " +
            "self_care, employment_status, employer, job_position, monthly_income, " +
            "subsidy_type, subsidy_amount, attention_level, attention_reason, " +
            "support_person, support_person_phone, emergency_contact, emergency_phone, " +
            "remarks, create_time, update_time, create_by, update_by, deleted, village_id " +
            "FROM disabled_person " +
            "WHERE deleted = 0 " +
            "<if test='params.villageId != null'>" +
            "AND village_id = #{params.villageId} " +
            "</if>" +
            "<if test='params.name != null and params.name != \"\"'>" +
            "AND name LIKE CONCAT('%', #{params.name}, '%') " +
            "</if>" +
            "<if test='params.address != null and params.address != \"\"'>" +
            "AND address LIKE CONCAT('%', #{params.address}, '%') " +
            "</if>" +
            "<if test='params.disabilityType != null and params.disabilityType != \"\"'>" +
            "AND disability_type = #{params.disabilityType} " +
            "</if>" +
            "<if test='params.disabilityLevel != null and params.disabilityLevel != \"\"'>" +
            "AND disability_level = #{params.disabilityLevel} " +
            "</if>" +
            "<if test='params.attentionLevel != null and params.attentionLevel != \"\"'>" +
            "AND attention_level = #{params.attentionLevel} " +
            "</if>" +
            "ORDER BY create_time DESC " +
            "LIMIT #{offset}, #{limit}" +
            "</script>")
    List<DisabledPerson> selectDisabledPersonList(@Param("params") Map<String, Object> params, 
                                                   @Param("offset") int offset, 
                                                   @Param("limit") int limit);

    /**
     * 查询残疾人士总数
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM disabled_person " +
            "WHERE deleted = 0 " +
            "<if test='params.villageId != null'>" +
            "AND village_id = #{params.villageId} " +
            "</if>" +
            "<if test='params.name != null and params.name != \"\"'>" +
            "AND name LIKE CONCAT('%', #{params.name}, '%') " +
            "</if>" +
            "<if test='params.address != null and params.address != \"\"'>" +
            "AND address LIKE CONCAT('%', #{params.address}, '%') " +
            "</if>" +
            "<if test='params.disabilityType != null and params.disabilityType != \"\"'>" +
            "AND disability_type = #{params.disabilityType} " +
            "</if>" +
            "<if test='params.disabilityLevel != null and params.disabilityLevel != \"\"'>" +
            "AND disability_level = #{params.disabilityLevel} " +
            "</if>" +
            "<if test='params.attentionLevel != null and params.attentionLevel != \"\"'>" +
            "AND attention_level = #{params.attentionLevel} " +
            "</if>" +
            "</script>")
    int countDisabledPerson(@Param("params") Map<String, Object> params);

    /**
     * 根据ID查询残疾人士详情
     */
    @Select("SELECT id, name, gender, age, birthdate, id_number, registered_address, " +
            "address, phone, photo, disability_type, disability_level, disability_card_number, " +
            "disability_cause, disability_description, medical_needs, assistive_devices, " +
            "self_care, employment_status, employer, job_position, monthly_income, " +
            "subsidy_type, subsidy_amount, attention_level, attention_reason, " +
            "support_person, support_person_phone, emergency_contact, emergency_phone, " +
            "remarks, create_time, update_time, create_by, update_by, deleted, village_id " +
            "FROM disabled_person WHERE id = #{id} AND deleted = 0")
    DisabledPerson selectDisabledPersonById(@Param("id") Long id);

    /**
     * 插入残疾人士信息
     */
    @Insert("INSERT INTO disabled_person (name, gender, age, birthdate, id_number, registered_address, " +
            "address, phone, photo, disability_type, disability_level, disability_card_number, " +
            "disability_cause, disability_description, medical_needs, assistive_devices, " +
            "self_care, employment_status, employer, job_position, monthly_income, " +
            "subsidy_type, subsidy_amount, attention_level, attention_reason, " +
            "support_person, support_person_phone, emergency_contact, emergency_phone, " +
            "remarks, create_time, update_time, create_by, update_by, deleted, village_id) " +
            "VALUES (#{name}, #{gender}, #{age}, #{birthdate}, #{idNumber}, #{registeredAddress}, " +
            "#{address}, #{phone}, #{photo}, #{disabilityType}, #{disabilityLevel}, #{disabilityCardNumber}, " +
            "#{disabilityCause}, #{disabilityDescription}, #{medicalNeeds}, #{assistiveDevices}, " +
            "#{selfCare}, #{employmentStatus}, #{employer}, #{jobPosition}, #{monthlyIncome}, " +
            "#{subsidyType}, #{subsidyAmount}, #{attentionLevel}, #{attentionReason}, " +
            "#{supportPerson}, #{supportPersonPhone}, #{emergencyContact}, #{emergencyPhone}, " +
            "#{remarks}, #{createTime}, #{updateTime}, #{createBy}, #{updateBy}, 0, #{villageId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertDisabledPerson(DisabledPerson disabledPerson);

    /**
     * 更新残疾人士信息
     */
    @Update("UPDATE disabled_person SET " +
            "name = #{name}, gender = #{gender}, age = #{age}, birthdate = #{birthdate}, " +
            "id_number = #{idNumber}, registered_address = #{registeredAddress}, " +
            "address = #{address}, phone = #{phone}, photo = #{photo}, " +
            "disability_type = #{disabilityType}, disability_level = #{disabilityLevel}, " +
            "disability_card_number = #{disabilityCardNumber}, disability_cause = #{disabilityCause}, " +
            "disability_description = #{disabilityDescription}, medical_needs = #{medicalNeeds}, " +
            "assistive_devices = #{assistiveDevices}, self_care = #{selfCare}, " +
            "employment_status = #{employmentStatus}, employer = #{employer}, " +
            "job_position = #{jobPosition}, monthly_income = #{monthlyIncome}, " +
            "subsidy_type = #{subsidyType}, subsidy_amount = #{subsidyAmount}, " +
            "attention_level = #{attentionLevel}, attention_reason = #{attentionReason}, " +
            "support_person = #{supportPerson}, support_person_phone = #{supportPersonPhone}, " +
            "emergency_contact = #{emergencyContact}, emergency_phone = #{emergencyPhone}, " +
            "remarks = #{remarks}, village_id = #{villageId}, update_time = #{updateTime}, update_by = #{updateBy} " +
            "WHERE id = #{id} AND deleted = 0")
    int updateDisabledPerson(DisabledPerson disabledPerson);

    /**
     * 删除残疾人士（逻辑删除）
     */
    @Update("UPDATE disabled_person SET deleted = 1, update_time = NOW() WHERE id = #{id}")
    int deleteDisabledPerson(@Param("id") Long id);

    /**
     * 批量删除残疾人士（逻辑删除）
     */
    @Update("<script>" +
            "UPDATE disabled_person SET deleted = 1, update_time = NOW() " +
            "WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    int batchDeleteDisabledPerson(@Param("ids") List<Long> ids);

    /**
     * 获取残疾人士统计信息
     */
    @Select("<script>" +
            "SELECT " +
            "COUNT(*) as totalCount, " +
            "SUM(CASE WHEN attention_level IN ('高', '中') THEN 1 ELSE 0 END) as criticalCount, " +
            "SUM(CASE WHEN subsidy_type IS NOT NULL AND subsidy_type != '' THEN 1 ELSE 0 END) as subsidyCount, " +
            "SUM(CASE WHEN employment_status = '已就业' THEN 1 ELSE 0 END) as employedCount " +
            "FROM disabled_person WHERE deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "</script>")
    Map<String, Object> getDisabledPersonStatistics(@Param("villageId") Long villageId);

    /**
     * 获取残疾类别分布统计
     */
    @Select("<script>" +
            "SELECT " +
            "disability_type as label, " +
            "COUNT(*) as value, " +
            "ROUND(COUNT(*) * 100.0 / SUM(COUNT(*)) OVER(), 1) as percentage " +
            "FROM disabled_person " +
            "WHERE deleted = 0 AND disability_type IS NOT NULL " +
            "<if test='villageId != null'> AND village_id = #{villageId} </if>" +
            "GROUP BY disability_type " +
            "ORDER BY COUNT(*) DESC" +
            "</script>")
    List<Map<String, Object>> getDisabilityTypeDistribution(@Param("villageId") Long villageId);

    /**
     * 获取残疾等级分布统计
     */
    @Select("<script>" +
            "SELECT " +
            "disability_level as label, " +
            "COUNT(*) as value, " +
            "ROUND(COUNT(*) * 100.0 / SUM(COUNT(*)) OVER(), 1) as percentage " +
            "FROM disabled_person " +
            "WHERE deleted = 0 AND disability_level IS NOT NULL " +
            "<if test='villageId != null'> AND village_id = #{villageId} </if>" +
            "GROUP BY disability_level " +
            "ORDER BY " +
            "CASE disability_level " +
            "WHEN '一级' THEN 1 " +
            "WHEN '二级' THEN 2 " +
            "WHEN '三级' THEN 3 " +
            "WHEN '四级' THEN 4 " +
            "END" +
            "</script>")
    List<Map<String, Object>> getDisabilityLevelDistribution(@Param("villageId") Long villageId);
}
