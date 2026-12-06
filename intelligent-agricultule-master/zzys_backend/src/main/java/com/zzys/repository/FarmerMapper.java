package com.zzys.repository;

import com.zzys.entity.Farmer;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

/**
 * 农民信息Mapper接口
 */
@Mapper
public interface FarmerMapper {

    /**
     * 分页查询农民列表
     */
    @Select("<script>" +
            "SELECT id, family_id, farmer_name, id_card, gender, birth_date, " +
            "education, health_status, marital_status, phone, professional_title, " +
            "special_skill, job_role, join_coop_time, share_amount, service_record, " +
            "contribution_grade, status, village_id, remark, " +
            "created_by, created_time, updated_by, updated_time, is_deleted, version " +
            "FROM farmer " +
            "WHERE is_deleted = 0 " +
            "<if test='params.villageId != null'>" +
            "AND village_id = #{params.villageId} " +
            "</if>" +
            "<if test='params.farmerName != null and params.farmerName != \"\"'>" +
            "AND farmer_name LIKE CONCAT('%', #{params.farmerName}, '%') " +
            "</if>" +
            "<if test='params.idCard != null and params.idCard != \"\"'>" +
            "AND id_card LIKE CONCAT('%', #{params.idCard}, '%') " +
            "</if>" +
            "<if test='params.phone != null and params.phone != \"\"'>" +
            "AND phone LIKE CONCAT('%', #{params.phone}, '%') " +
            "</if>" +
            "<if test='params.status != null'>" +
            "AND status = #{params.status} " +
            "</if>" +
            "ORDER BY created_time DESC " +
            "LIMIT #{offset}, #{limit}" +
            "</script>")
    @Results({
            @Result(column = "family_id", property = "familyId"),
            @Result(column = "farmer_name", property = "farmerName"),
            @Result(column = "id_card", property = "idCard"),
            @Result(column = "birth_date", property = "birthDate"),
            @Result(column = "health_status", property = "healthStatus"),
            @Result(column = "marital_status", property = "maritalStatus"),
            @Result(column = "professional_title", property = "professionalTitle"),
            @Result(column = "special_skill", property = "specialSkill"),
            @Result(column = "job_role", property = "jobRole"),
            @Result(column = "join_coop_time", property = "joinCoopTime"),
            @Result(column = "share_amount", property = "shareAmount"),
            @Result(column = "service_record", property = "serviceRecord"),
            @Result(column = "contribution_grade", property = "contributionGrade"),
            @Result(column = "village_id", property = "villageId"),
            @Result(column = "created_by", property = "createdBy"),
            @Result(column = "created_time", property = "createdTime"),
            @Result(column = "updated_by", property = "updatedBy"),
            @Result(column = "updated_time", property = "updatedTime"),
            @Result(column = "is_deleted", property = "isDeleted")
    })
    List<Farmer> selectFarmerPage(@Param("offset") int offset,
                                  @Param("limit") int limit,
                                  @Param("params") Map<String, Object> params);

    /**
     * 查询农民总数
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM farmer " +
            "WHERE is_deleted = 0 " +
            "<if test='params.villageId != null'>" +
            "AND village_id = #{params.villageId} " +
            "</if>" +
            "<if test='params.farmerName != null and params.farmerName != \"\"'>" +
            "AND farmer_name LIKE CONCAT('%', #{params.farmerName}, '%') " +
            "</if>" +
            "<if test='params.idCard != null and params.idCard != \"\"'>" +
            "AND id_card LIKE CONCAT('%', #{params.idCard}, '%') " +
            "</if>" +
            "<if test='params.phone != null and params.phone != \"\"'>" +
            "AND phone LIKE CONCAT('%', #{params.phone}, '%') " +
            "</if>" +
            "<if test='params.status != null'>" +
            "AND status = #{params.status} " +
            "</if>" +
            "</script>")
    long countFarmers(@Param("params") Map<String, Object> params);

    /**
     * 根据ID获取农民详情
     */
    @Select("SELECT id, family_id, farmer_name, id_card, gender, birth_date, " +
            "education, health_status, marital_status, phone, professional_title, " +
            "special_skill, job_role, join_coop_time, share_amount, service_record, " +
            "contribution_grade, status, village_id, remark, " +
            "created_by, created_time, updated_by, updated_time, is_deleted, version " +
            "FROM farmer WHERE id = #{id} AND is_deleted = 0")
    @Results({
            @Result(column = "family_id", property = "familyId"),
            @Result(column = "farmer_name", property = "farmerName"),
            @Result(column = "id_card", property = "idCard"),
            @Result(column = "birth_date", property = "birthDate"),
            @Result(column = "health_status", property = "healthStatus"),
            @Result(column = "marital_status", property = "maritalStatus"),
            @Result(column = "professional_title", property = "professionalTitle"),
            @Result(column = "special_skill", property = "specialSkill"),
            @Result(column = "job_role", property = "jobRole"),
            @Result(column = "join_coop_time", property = "joinCoopTime"),
            @Result(column = "share_amount", property = "shareAmount"),
            @Result(column = "service_record", property = "serviceRecord"),
            @Result(column = "contribution_grade", property = "contributionGrade"),
            @Result(column = "village_id", property = "villageId"),
            @Result(column = "created_by", property = "createdBy"),
            @Result(column = "created_time", property = "createdTime"),
            @Result(column = "updated_by", property = "updatedBy"),
            @Result(column = "updated_time", property = "updatedTime"),
            @Result(column = "is_deleted", property = "isDeleted")
    })
    Farmer selectById(@Param("id") Long id);

    /**
     * 插入农民
     */
    @Insert("INSERT INTO farmer (" +
            "family_id, farmer_name, id_card, gender, birth_date, " +
            "education, health_status, marital_status, phone, professional_title, " +
            "special_skill, job_role, join_coop_time, share_amount, service_record, " +
            "contribution_grade, status, village_id, remark, " +
            "created_by, created_time, updated_by, updated_time, is_deleted, version" +
            ") VALUES (" +
            "#{farmer.familyId}, #{farmer.farmerName}, #{farmer.idCard}, #{farmer.gender}, #{farmer.birthDate}, " +
            "#{farmer.education}, #{farmer.healthStatus}, #{farmer.maritalStatus}, #{farmer.phone}, #{farmer.professionalTitle}, " +
            "#{farmer.specialSkill}, #{farmer.jobRole}, #{farmer.joinCoopTime}, #{farmer.shareAmount}, #{farmer.serviceRecord}, " +
            "#{farmer.contributionGrade}, #{farmer.status}, #{farmer.villageId}, #{farmer.remark}, " +
            "#{farmer.createdBy}, #{farmer.createdTime}, #{farmer.updatedBy}, #{farmer.updatedTime}, #{farmer.isDeleted}, #{farmer.version}" +
            ")")
    @Options(useGeneratedKeys = true, keyProperty = "farmer.id")
    int insert(@Param("farmer") Farmer farmer);

    /**
     * 更新农民信息
     */
    @Update("UPDATE farmer SET " +
            "family_id = #{farmer.familyId}, " +
            "farmer_name = #{farmer.farmerName}, " +
            "id_card = #{farmer.idCard}, " +
            "gender = #{farmer.gender}, " +
            "birth_date = #{farmer.birthDate}, " +
            "education = #{farmer.education}, " +
            "health_status = #{farmer.healthStatus}, " +
            "marital_status = #{farmer.maritalStatus}, " +
            "phone = #{farmer.phone}, " +
            "professional_title = #{farmer.professionalTitle}, " +
            "special_skill = #{farmer.specialSkill}, " +
            "job_role = #{farmer.jobRole}, " +
            "join_coop_time = #{farmer.joinCoopTime}, " +
            "share_amount = #{farmer.shareAmount}, " +
            "service_record = #{farmer.serviceRecord}, " +
            "contribution_grade = #{farmer.contributionGrade}, " +
            "status = #{farmer.status}, " +
            "village_id = #{farmer.villageId}, " +
            "remark = #{farmer.remark}, " +
            "updated_by = #{farmer.updatedBy}, " +
            "updated_time = #{farmer.updatedTime}, " +
            "version = #{farmer.version} " +
            "WHERE id = #{farmer.id} AND is_deleted = 0")
    int updateById(@Param("farmer") Farmer farmer);

    /**
     * 删除农民（逻辑删除）
     */
    @Update("UPDATE farmer SET is_deleted = 1, updated_time = NOW() WHERE id = #{id} AND is_deleted = 0")
    int deleteById(@Param("id") Long id);

    /**
     * 批量删除农民（逻辑删除）
     */
    @Update("<script>" +
            "UPDATE farmer SET is_deleted = 1, updated_time = NOW() " +
            "WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "AND is_deleted = 0" +
            "</script>")
    int batchDeleteByIds(@Param("ids") List<Long> ids);

    /**
     * 更新农民状态
     */
    @Update("UPDATE farmer SET status = #{status}, updated_time = NOW() WHERE id = #{id} AND is_deleted = 0")
    int updateFarmerStatus(@Param("id") Long id, @Param("status") Integer status);

    /**
     * 搜索农民
     */
    @Select("<script>" +
            "SELECT id, family_id, farmer_name, id_card, gender, birth_date, " +
            "education, health_status, marital_status, phone, professional_title, " +
            "special_skill, job_role, join_coop_time, share_amount, service_record, " +
            "contribution_grade, status, village_id, remark, " +
            "created_by, created_time, updated_by, updated_time, is_deleted, version " +
            "FROM farmer " +
            "WHERE is_deleted = 0 " +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (farmer_name LIKE CONCAT('%', #{keyword}, '%') " +
            "OR id_card LIKE CONCAT('%', #{keyword}, '%') " +
            "OR phone LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "<if test='status != null'>" +
            "AND status = #{status} " +
            "</if>" +
            "ORDER BY created_time DESC" +
            "</script>")
    @Results({
            @Result(column = "family_id", property = "familyId"),
            @Result(column = "farmer_name", property = "farmerName"),
            @Result(column = "id_card", property = "idCard"),
            @Result(column = "birth_date", property = "birthDate"),
            @Result(column = "health_status", property = "healthStatus"),
            @Result(column = "marital_status", property = "maritalStatus"),
            @Result(column = "professional_title", property = "professionalTitle"),
            @Result(column = "special_skill", property = "specialSkill"),
            @Result(column = "job_role", property = "jobRole"),
            @Result(column = "join_coop_time", property = "joinCoopTime"),
            @Result(column = "share_amount", property = "shareAmount"),
            @Result(column = "service_record", property = "serviceRecord"),
            @Result(column = "contribution_grade", property = "contributionGrade"),
            @Result(column = "village_id", property = "villageId"),
            @Result(column = "created_by", property = "createdBy"),
            @Result(column = "created_time", property = "createdTime"),
            @Result(column = "updated_by", property = "updatedBy"),
            @Result(column = "updated_time", property = "updatedTime"),
            @Result(column = "is_deleted", property = "isDeleted")
    })
    List<Farmer> searchFarmers(@Param("keyword") String keyword, @Param("status") Integer status);

    /**
     * 获取农民统计信息
     */
    @Select("<script>" +
            "SELECT " +
            "COUNT(*) as totalCount, " +
            "COUNT(CASE WHEN status = 1 THEN 1 END) as activeCount, " +
            "COUNT(CASE WHEN status = 2 THEN 1 END) as inactiveCount, " +
            "COUNT(CASE WHEN status = 3 THEN 1 END) as statusDisabledCount, " +
            "COUNT(CASE WHEN status IS NULL OR status NOT IN (1,2,3) THEN 1 END) as unknownStatusCount, " +
            "COUNT(CASE WHEN gender = 'MALE' THEN 1 END) as maleCount, " +
            "COUNT(CASE WHEN gender = 'FEMALE' THEN 1 END) as femaleCount, " +
            "COUNT(CASE WHEN education = 'ILLITERATE' THEN 1 END) as illiterateCount, " +
            "COUNT(CASE WHEN education = 'PRIMARY' THEN 1 END) as primaryCount, " +
            "COUNT(CASE WHEN education = 'JUNIOR' THEN 1 END) as middleCount, " +
            "COUNT(CASE WHEN education = 'HIGH' THEN 1 END) as highCount, " +
            "COUNT(CASE WHEN education = 'COLLEGE' THEN 1 END) as collegeCount, " +
            "COUNT(CASE WHEN education IS NULL OR education = '' THEN 1 END) as unknownEducationCount, " +
            "COUNT(CASE WHEN health_status = 'HEALTHY' THEN 1 END) as healthyCount, " +
            "COUNT(CASE WHEN health_status = 'CHRONIC' THEN 1 END) as chronicCount, " +
            "COUNT(CASE WHEN health_status = 'DISABLED' THEN 1 END) as healthDisabledCount, " +
            "COUNT(CASE WHEN professional_title IS NOT NULL AND professional_title != '' THEN 1 END) as withTitleCount, " +
            "COALESCE(SUM(share_amount), 0) as totalShares, " +
            "ROUND(AVG(CASE WHEN birth_date IS NOT NULL THEN TIMESTAMPDIFF(YEAR, birth_date, CURDATE()) END), 0) as averageAge " +  // 添加平均年龄计算
            "FROM farmer " +
            "WHERE is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId}" +
            "</if>" +
            "</script>")
    Map<String, Object> getFarmerStatistics(@Param("villageId") Long villageId);
    @Select("SELECT job_role, COUNT(*) as count " +
            "FROM farmer " +
            "WHERE is_deleted = 0 AND job_role IS NOT NULL AND job_role != '' " +
            "AND (#{villageId} IS NULL OR village_id = #{villageId}) " +
            "GROUP BY job_role")
    @Results({
            @Result(column = "job_role", property = "role"),
            @Result(column = "count", property = "count")
    })
    List<Map<String, Object>> getJobRoleStatistics(@Param("villageId") Long villageId);
    /**
     * 获取农民总览统计
     */
    @Select("<script>" +
            "SELECT " +
            "COUNT(*) as totalFarmers, " +
            "COUNT(CASE WHEN job_role = 'LEADER' THEN 1 END) as leaderCount, " +
            "COUNT(CASE WHEN job_role = 'MEMBER' THEN 1 END) as memberCount, " +
            "COUNT(CASE WHEN job_role = 'TECHNICIAN' THEN 1 END) as technicianCount, " +
            "AVG(share_amount) as avgShareAmount, " +
            "COUNT(CASE WHEN join_coop_time IS NOT NULL THEN 1 END) as coopMemberCount " +
            "FROM farmer " +
            "WHERE is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId}" +
            "</if>" +
            "</script>")
    Map<String, Object> getFarmerOverview(@Param("villageId") Long villageId);
}