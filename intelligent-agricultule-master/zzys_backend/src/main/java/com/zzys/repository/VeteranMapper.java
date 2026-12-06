package com.zzys.repository;

import com.zzys.entity.Veteran;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

/**
 * 退役军人信息Mapper接口
 */
@Mapper
public interface VeteranMapper {

    /**
     * 分页查询退役军人列表
     */
    @Select("<script>" +
            "SELECT id, name, gender, age, birth_date, id_card, ethnicity, " +
            "political_status, marital_status, education, health_status, " +
            "enlistment_date, retirement_date, service_years, service_type, " +
            "military_branch, military_type, `rank`, rank_level, service_unit, " +
            "settlement_type, has_merit, merit_detail, phone, address, " +
            "emergency_contact, emergency_phone, emergency_relation, " +
            "employment_status, employer, position, income, avatar, status, " +
            "remarks, create_time, update_time, create_by, update_by, deleted, village_id " +
            "FROM veteran " +
            "WHERE deleted = 0 " +
            "<if test='params.villageId != null'>" +
            "AND village_id = #{params.villageId} " +
            "</if>" +
            "<if test='params.name != null and params.name != \"\"'>" +
            "AND (name LIKE CONCAT('%', #{params.name}, '%') " +
            "OR id_card LIKE CONCAT('%', #{params.name}, '%') " +
            "OR service_unit LIKE CONCAT('%', #{params.name}, '%')) " +
            "</if>" +
            "<if test='params.serviceType != null and params.serviceType != \"\" and params.serviceType != \"all\"'>" +
            "AND service_type = #{params.serviceType} " +
            "</if>" +
            "<if test='params.retirementYear != null and params.retirementYear != \"\" and params.retirementYear != \"all\"'>" +
            "AND YEAR(retirement_date) = #{params.retirementYear} " +
            "</if>" +
            "<if test='params.settlementType != null and params.settlementType != \"\" and params.settlementType != \"all\"'>" +
            "AND settlement_type = #{params.settlementType} " +
            "</if>" +
            "ORDER BY create_time DESC " +
            "LIMIT #{offset}, #{limit}" +
            "</script>")
    List<Veteran> selectVeteranList(@Param("params") Map<String, Object> params,
                                    @Param("offset") int offset,
                                    @Param("limit") int limit);

    /**
     * 查询退役军人总数
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM veteran " +
            "WHERE deleted = 0 " +
            "<if test='params.villageId != null'>" +
            "AND village_id = #{params.villageId} " +
            "</if>" +
            "<if test='params.name != null and params.name != \"\"'>" +
            "AND (name LIKE CONCAT('%', #{params.name}, '%') " +
            "OR id_card LIKE CONCAT('%', #{params.name}, '%') " +
            "OR service_unit LIKE CONCAT('%', #{params.name}, '%')) " +
            "</if>" +
            "<if test='params.serviceType != null and params.serviceType != \"\" and params.serviceType != \"all\"'>" +
            "AND service_type = #{params.serviceType} " +
            "</if>" +
            "<if test='params.retirementYear != null and params.retirementYear != \"\" and params.retirementYear != \"all\"'>" +
            "AND YEAR(retirement_date) = #{params.retirementYear} " +
            "</if>" +
            "<if test='params.settlementType != null and params.settlementType != \"\" and params.settlementType != \"all\"'>" +
            "AND settlement_type = #{params.settlementType} " +
            "</if>" +
            "</script>")
    int countVeteran(@Param("params") Map<String, Object> params);

    /**
     * 根据ID查询退役军人详情
     */
    @Select("SELECT id, name, gender, age, birth_date, id_card, ethnicity, " +
            "political_status, marital_status, education, health_status, " +
            "enlistment_date, retirement_date, service_years, service_type, " +
            "military_branch, military_type, `rank`, rank_level, service_unit, " +
            "settlement_type, has_merit, merit_detail, phone, address, " +
            "emergency_contact, emergency_phone, emergency_relation, " +
            "employment_status, employer, position, income, avatar, status, " +
            "remarks, create_time, update_time, create_by, update_by, deleted, village_id " +
            "FROM veteran WHERE id = #{id} AND deleted = 0")
    Veteran selectVeteranById(@Param("id") Long id);

    /**
     * 插入退役军人信息
     */
    @Insert("INSERT INTO veteran (name, gender, birth_date, age, id_card, ethnicity, " +
            "political_status, marital_status, education, health_status, " +
            "enlistment_date, retirement_date, service_years, service_type, " +
            "military_branch, military_type, `rank`, rank_level, service_unit, " +
            "settlement_type, has_merit, merit_detail, phone, address, " +
            "emergency_contact, emergency_phone, emergency_relation, " +
            "employment_status, employer, position, income, avatar, status, " +
            "remarks, create_time, update_time, create_by, update_by, deleted, village_id) " +
            "VALUES (#{name}, #{gender}, #{birthDate}, #{age}, #{idCard}, #{ethnicity}, " +
            "#{politicalStatus}, #{maritalStatus}, #{education}, #{healthStatus}, " +
            "#{enlistmentDate}, #{retirementDate}, #{serviceYears}, #{serviceType}, " +
            "#{militaryBranch}, #{militaryType}, #{rank}, #{rankLevel}, #{serviceUnit}, " +
            "#{settlementType}, #{hasMerit}, #{meritDetail}, #{phone}, #{address}, " +
            "#{emergencyContact}, #{emergencyPhone}, #{emergencyRelation}, " +
            "#{employmentStatus}, #{employer}, #{position}, #{income}, #{avatar}, #{status}, " +
            "#{remarks}, #{createTime}, #{updateTime}, #{createBy}, #{updateBy}, 0, #{villageId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertVeteran(Veteran veteran);

    /**
     * 更新退役军人信息
     */
    @Update("UPDATE veteran SET " +
            "name = #{name}, gender = #{gender}, birth_date = #{birthDate}, age = #{age}, " +
            "id_card = #{idCard}, ethnicity = #{ethnicity}, " +
            "political_status = #{politicalStatus}, marital_status = #{maritalStatus}, " +
            "education = #{education}, health_status = #{healthStatus}, " +
            "enlistment_date = #{enlistmentDate}, retirement_date = #{retirementDate}, " +
            "service_years = #{serviceYears}, service_type = #{serviceType}, " +
            "military_branch = #{militaryBranch}, military_type = #{militaryType}, " +
            "`rank` = #{rank}, rank_level = #{rankLevel}, service_unit = #{serviceUnit}, " +
            "settlement_type = #{settlementType}, has_merit = #{hasMerit}, merit_detail = #{meritDetail}, " +
            "phone = #{phone}, address = #{address}, " +
            "emergency_contact = #{emergencyContact}, emergency_phone = #{emergencyPhone}, " +
            "emergency_relation = #{emergencyRelation}, " +
            "employment_status = #{employmentStatus}, employer = #{employer}, " +
            "position = #{position}, income = #{income}, avatar = #{avatar}, status = #{status}, " +
            "remarks = #{remarks}, village_id = #{villageId}, update_time = #{updateTime}, update_by = #{updateBy} " +
            "WHERE id = #{id} AND deleted = 0")
    int updateVeteran(Veteran veteran);

    /**
     * 删除退役军人（逻辑删除）
     */
    @Update("UPDATE veteran SET deleted = 1, update_time = NOW() WHERE id = #{id}")
    int deleteVeteran(@Param("id") Long id);

    /**
     * 批量删除退役军人（逻辑删除）
     */
    @Update("<script>" +
            "UPDATE veteran SET deleted = 1, update_time = NOW() " +
            "WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    int batchDeleteVeteran(@Param("ids") List<Long> ids);

    /**
     * 获取退役军人统计信息
     */
    @Select("<script>" +
            "SELECT " +
            "COUNT(*) as totalCount, " +
            "SUM(CASE WHEN service_type IN ('军官', '文职干部') THEN 1 ELSE 0 END) as officerCount, " +
            "SUM(CASE WHEN service_type IN ('义务兵', '士官') THEN 1 ELSE 0 END) as soldierCount, " +
            "SUM(CASE WHEN has_merit = 1 THEN 1 ELSE 0 END) as meritCount " +
            "FROM veteran WHERE deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "</script>")
    Map<String, Object> getVeteranStatistics(@Param("villageId") Long villageId);

    /**
     * 获取服役类型分布统计
     */
    @Select("<script>" +
            "SELECT " +
            "service_type as label, " +
            "COUNT(*) as value, " +
            "ROUND(COUNT(*) * 100.0 / SUM(COUNT(*)) OVER(), 1) as percentage " +
            "FROM veteran " +
            "WHERE deleted = 0 AND service_type IS NOT NULL " +
            "<if test='villageId != null'> AND village_id = #{villageId} </if>" +
            "GROUP BY service_type " +
            "ORDER BY COUNT(*) DESC" +
            "</script>")
    List<Map<String, Object>> getServiceTypeDistribution(@Param("villageId") Long villageId);

    /**
     * 获取年龄分布统计
     */
    @Select("<script>" +
            "SELECT " +
            "CASE " +
            "WHEN age BETWEEN 18 AND 30 THEN '18-30岁' " +
            "WHEN age BETWEEN 31 AND 40 THEN '31-40岁' " +
            "WHEN age BETWEEN 41 AND 50 THEN '41-50岁' " +
            "WHEN age BETWEEN 51 AND 60 THEN '51-60岁' " +
            "WHEN age &gt; 60 THEN '60岁以上' " +
            "END as label, " +
            "COUNT(*) as value, " +
            "ROUND(COUNT(*) * 100.0 / SUM(COUNT(*)) OVER(), 1) as percentage " +
            "FROM veteran " +
            "WHERE deleted = 0 AND age IS NOT NULL " +
            "<if test='villageId != null'> AND village_id = #{villageId} </if>" +
            "GROUP BY " +
            "CASE " +
            "WHEN age BETWEEN 18 AND 30 THEN '18-30岁' " +
            "WHEN age BETWEEN 31 AND 40 THEN '31-40岁' " +
            "WHEN age BETWEEN 41 AND 50 THEN '41-50岁' " +
            "WHEN age BETWEEN 51 AND 60 THEN '51-60岁' " +
            "WHEN age &gt; 60 THEN '60岁以上' " +
            "END " +
            "ORDER BY MIN(age)" +
            "</script>")
    List<Map<String, Object>> getAgeDistribution(@Param("villageId") Long villageId);
}

