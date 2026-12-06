package com.zzys.repository;

import com.zzys.entity.Elderly;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

/**
 * 孤寡老人信息Mapper接口
 */
@Mapper
public interface ElderlyMapper {

    /**
     * 分页查询孤寡老人列表
     */
    @Select("<script>" +
            "SELECT id, name, gender, age, birthdate, id_number, registered_address, " +
            "address, phone, photo, self_care, health_status, chronic_diseases, " +
            "medications, medical_insurance, medical_insurance_number, emergency_contact, " +
            "emergency_phone, attention_level, attention_reason, support_person, " +
            "support_person_phone, subsidy_type, subsidy_amount, remarks, " +
            "create_time, update_time, create_by, update_by, deleted, village_id " +
            "FROM elderly " +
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
            "<if test='params.ageGroup != null and params.ageGroup != \"\"'>" +
            "AND " +
            "<choose>" +
            "<when test='params.ageGroup == \"60-70\"'>age BETWEEN 60 AND 70</when>" +
            "<when test='params.ageGroup == \"71-80\"'>age BETWEEN 71 AND 80</when>" +
            "<when test='params.ageGroup == \"81-90\"'>age BETWEEN 81 AND 90</when>" +
            "<when test='params.ageGroup == \"90以上\"'>age > 90</when>" +
            "</choose>" +
            "</if>" +
            "<if test='params.selfCare != null and params.selfCare != \"\"'>" +
            "AND self_care = #{params.selfCare} " +
            "</if>" +
            "<if test='params.attentionLevel != null and params.attentionLevel != \"\"'>" +
            "AND attention_level = #{params.attentionLevel} " +
            "</if>" +
            "ORDER BY create_time DESC " +
            "LIMIT #{offset}, #{limit}" +
            "</script>")
    List<Elderly> selectElderlyList(@Param("params") Map<String, Object> params, 
                                   @Param("offset") int offset, 
                                   @Param("limit") int limit);

    /**
     * 查询孤寡老人总数
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM elderly " +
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
            "<if test='params.ageGroup != null and params.ageGroup != \"\"'>" +
            "AND " +
            "<choose>" +
            "<when test='params.ageGroup == \"60-70\"'>age BETWEEN 60 AND 70</when>" +
            "<when test='params.ageGroup == \"71-80\"'>age BETWEEN 71 AND 80</when>" +
            "<when test='params.ageGroup == \"81-90\"'>age BETWEEN 81 AND 90</when>" +
            "<when test='params.ageGroup == \"90以上\"'>age > 90</when>" +
            "</choose>" +
            "</if>" +
            "<if test='params.selfCare != null and params.selfCare != \"\"'>" +
            "AND self_care = #{params.selfCare} " +
            "</if>" +
            "<if test='params.attentionLevel != null and params.attentionLevel != \"\"'>" +
            "AND attention_level = #{params.attentionLevel} " +
            "</if>" +
            "</script>")
    int countElderly(@Param("params") Map<String, Object> params);

    /**
     * 根据ID查询孤寡老人详情
     */
    @Select("SELECT id, name, gender, age, birthdate, id_number, registered_address, " +
            "address, phone, photo, self_care, health_status, chronic_diseases, " +
            "medications, medical_insurance, medical_insurance_number, emergency_contact, " +
            "emergency_phone, attention_level, attention_reason, support_person, " +
            "support_person_phone, subsidy_type, subsidy_amount, remarks, " +
            "create_time, update_time, create_by, update_by, deleted, village_id " +
            "FROM elderly WHERE id = #{id} AND deleted = 0")
    Elderly selectElderlyById(@Param("id") Long id);

    /**
     * 插入孤寡老人信息
     */
    @Insert("INSERT INTO elderly (name, gender, age, birthdate, id_number, registered_address, " +
            "address, phone, photo, self_care, health_status, chronic_diseases, " +
            "medications, medical_insurance, medical_insurance_number, emergency_contact, " +
            "emergency_phone, attention_level, attention_reason, support_person, " +
            "support_person_phone, subsidy_type, subsidy_amount, remarks, " +
            "create_time, update_time, create_by, update_by, deleted, village_id) " +
            "VALUES (#{name}, #{gender}, #{age}, #{birthdate}, #{idNumber}, #{registeredAddress}, " +
            "#{address}, #{phone}, #{photo}, #{selfCare}, #{healthStatus}, #{chronicDiseases}, " +
            "#{medications}, #{medicalInsurance}, #{medicalInsuranceNumber}, #{emergencyContact}, " +
            "#{emergencyPhone}, #{attentionLevel}, #{attentionReason}, #{supportPerson}, " +
            "#{supportPersonPhone}, #{subsidyType}, #{subsidyAmount}, #{remarks}, " +
            "#{createTime}, #{updateTime}, #{createBy}, #{updateBy}, 0, #{villageId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertElderly(Elderly elderly);

    /**
     * 更新孤寡老人信息
     */
    @Update("UPDATE elderly SET " +
            "name = #{name}, gender = #{gender}, age = #{age}, birthdate = #{birthdate}, " +
            "id_number = #{idNumber}, registered_address = #{registeredAddress}, " +
            "address = #{address}, phone = #{phone}, photo = #{photo}, " +
            "self_care = #{selfCare}, health_status = #{healthStatus}, " +
            "chronic_diseases = #{chronicDiseases}, medications = #{medications}, " +
            "medical_insurance = #{medicalInsurance}, medical_insurance_number = #{medicalInsuranceNumber}, " +
            "emergency_contact = #{emergencyContact}, emergency_phone = #{emergencyPhone}, " +
            "attention_level = #{attentionLevel}, attention_reason = #{attentionReason}, " +
            "support_person = #{supportPerson}, support_person_phone = #{supportPersonPhone}, " +
            "subsidy_type = #{subsidyType}, subsidy_amount = #{subsidyAmount}, " +
            "remarks = #{remarks}, village_id = #{villageId}, update_time = #{updateTime}, update_by = #{updateBy} " +
            "WHERE id = #{id} AND deleted = 0")
    int updateElderly(Elderly elderly);

    /**
     * 删除孤寡老人（逻辑删除）
     */
    @Update("UPDATE elderly SET deleted = 1, update_time = NOW() WHERE id = #{id}")
    int deleteElderly(@Param("id") Long id);

    /**
     * 批量删除孤寡老人（逻辑删除）
     */
    @Update("<script>" +
            "UPDATE elderly SET deleted = 1, update_time = NOW() " +
            "WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    int batchDeleteElderly(@Param("ids") List<Long> ids);

    /**
     * 获取孤寡老人统计信息
     */
    @Select("<script>" +
            "SELECT " +
            "COUNT(*) as totalCount, " +
            "SUM(CASE WHEN attention_level IN ('高', '中') THEN 1 ELSE 0 END) as criticalCount, " +
            "SUM(CASE WHEN chronic_diseases IS NOT NULL AND chronic_diseases != '' THEN 1 ELSE 0 END) as medicalCount, " +
            "SUM(CASE WHEN support_person IS NOT NULL AND support_person != '' THEN 1 ELSE 0 END) as supportCount " +
            "FROM elderly WHERE deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "</script>")
    Map<String, Object> getElderlyStatistics(@Param("villageId") Long villageId);

    /**
     * 获取年龄分布统计
     */
    @Select("<script>" +
            "SELECT " +
            "CASE " +
            "WHEN age BETWEEN 60 AND 70 THEN '60-70岁' " +
            "WHEN age BETWEEN 71 AND 80 THEN '71-80岁' " +
            "WHEN age BETWEEN 81 AND 90 THEN '81-90岁' " +
            "WHEN age &gt; 90 THEN '90岁以上' " +
            "END as label, " +
            "COUNT(*) as value, " +
            "ROUND(COUNT(*) * 100.0 / SUM(COUNT(*)) OVER(), 1) as percentage " +
            "FROM elderly " +
            "WHERE deleted = 0 " +
            "<if test='villageId != null'> AND village_id = #{villageId} </if>" +
            "GROUP BY " +
            "CASE " +
            "WHEN age BETWEEN 60 AND 70 THEN '60-70岁' " +
            "WHEN age BETWEEN 71 AND 80 THEN '71-80岁' " +
            "WHEN age BETWEEN 81 AND 90 THEN '81-90岁' " +
            "WHEN age &gt; 90 THEN '90岁以上' " +
            "END " +
            "ORDER BY MIN(age)" +
            "</script>")
    List<Map<String, Object>> getAgeDistribution(@Param("villageId") Long villageId);

    /**
     * 获取自理能力分布统计
     */
    @Select("<script>" +
            "SELECT " +
            "self_care as label, " +
            "COUNT(*) as value, " +
            "ROUND(COUNT(*) * 100.0 / SUM(COUNT(*)) OVER(), 1) as percentage " +
            "FROM elderly " +
            "WHERE deleted = 0 AND self_care IS NOT NULL " +
            "<if test='villageId != null'> AND village_id = #{villageId} </if>" +
            "GROUP BY self_care " +
            "ORDER BY " +
            "CASE self_care " +
            "WHEN '完全自理' THEN 1 " +
            "WHEN '部分自理' THEN 2 " +
            "WHEN '完全不能自理' THEN 3 " +
            "END" +
            "</script>")
    List<Map<String, Object>> getSelfCareDistribution(@Param("villageId") Long villageId);
}
