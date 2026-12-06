package com.zzys.repository;

import com.zzys.entity.Family;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

/**
 * 家庭信息Mapper接口
 */
@Mapper
public interface FamilyMapper {

    /**
     * 分页查询家庭列表
     */
    @Select("<script>" +
            "SELECT id, family_name, householder_id_card, family_address, household_type, " +
            "family_population, farming_population, labor_force_count, family_phone, " +
            "emergency_contact, annual_income, income_source, land_total_area, land_type, " +
            "poverty_status, cooperative_id, village, remark, " +
            "created_by, created_time, updated_by, updated_time, is_deleted, version " +
            "FROM family " +
            "WHERE is_deleted = 0 " +
            "<if test='params.villageId != null'>" +
            "AND village_id = #{params.villageId} " +
            "</if>" +
            "<if test='params.familyName != null and params.familyName != \"\"'>" +
            "AND family_name LIKE CONCAT('%', #{params.familyName}, '%') " +
            "</if>" +
            "<if test='params.familyPhone != null and params.familyPhone != \"\"'>" +
            "AND family_phone LIKE CONCAT('%', #{params.familyPhone}, '%') " +
            "</if>" +
            "<if test='params.povertyStatus != null and params.povertyStatus != \"\"'>" +
            "AND poverty_status = #{params.povertyStatus} " +
            "</if>" +
            "<if test='params.village != null and params.village != \"\"'>" +
            "AND village LIKE CONCAT('%', #{params.village}, '%') " +
            "</if>" +
            "ORDER BY created_time DESC " +
            "LIMIT #{offset}, #{limit}" +
            "</script>")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "familyName", column = "family_name"),
        @Result(property = "householderIdCard", column = "householder_id_card"),
        @Result(property = "familyAddress", column = "family_address"),
        @Result(property = "householdType", column = "household_type"),
        @Result(property = "familyPopulation", column = "family_population"),
        @Result(property = "farmingPopulation", column = "farming_population"),
        @Result(property = "laborForceCount", column = "labor_force_count"),
        @Result(property = "familyPhone", column = "family_phone"),
        @Result(property = "emergencyContact", column = "emergency_contact"),
        @Result(property = "annualIncome", column = "annual_income"),
        @Result(property = "incomeSource", column = "income_source"),
        @Result(property = "landTotalArea", column = "land_total_area"),
        @Result(property = "landType", column = "land_type"),
        @Result(property = "povertyStatus", column = "poverty_status"),
        @Result(property = "cooperativeId", column = "cooperative_id"),
        @Result(property = "village", column = "village"),
        @Result(property = "remark", column = "remark"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    List<Family> selectFamilyPage(@Param("offset") int offset, @Param("limit") int limit, @Param("params") Map<String, Object> params);

    /**
     * 统计家庭总数
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM family WHERE is_deleted = 0 " +
            "<if test='params.villageId != null'>" +
            "AND village_id = #{params.villageId} " +
            "</if>" +
            "<if test='params.familyName != null and params.familyName != \"\"'>" +
            "AND family_name LIKE CONCAT('%', #{params.familyName}, '%') " +
            "</if>" +
            "<if test='params.familyPhone != null and params.familyPhone != \"\"'>" +
            "AND family_phone LIKE CONCAT('%', #{params.familyPhone}, '%') " +
            "</if>" +
            "<if test='params.povertyStatus != null and params.povertyStatus != \"\"'>" +
            "AND poverty_status = #{params.povertyStatus} " +
            "</if>" +
            "<if test='params.village != null and params.village != \"\"'>" +
            "AND village LIKE CONCAT('%', #{params.village}, '%') " +
            "</if>" +
            "</script>")
    long countFamilies(@Param("params") Map<String, Object> params);

    /**
     * 根据ID查询家庭
     */
    @Select("SELECT * FROM family WHERE id = #{id} AND is_deleted = 0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "familyName", column = "family_name"),
        @Result(property = "householderIdCard", column = "householder_id_card"),
        @Result(property = "familyAddress", column = "family_address"),
        @Result(property = "householdType", column = "household_type"),
        @Result(property = "familyPopulation", column = "family_population"),
        @Result(property = "farmingPopulation", column = "farming_population"),
        @Result(property = "laborForceCount", column = "labor_force_count"),
        @Result(property = "familyPhone", column = "family_phone"),
        @Result(property = "emergencyContact", column = "emergency_contact"),
        @Result(property = "annualIncome", column = "annual_income"),
        @Result(property = "incomeSource", column = "income_source"),
        @Result(property = "landTotalArea", column = "land_total_area"),
        @Result(property = "landType", column = "land_type"),
        @Result(property = "povertyStatus", column = "poverty_status"),
        @Result(property = "cooperativeId", column = "cooperative_id"),
        @Result(property = "village", column = "village"),
        @Result(property = "remark", column = "remark"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    Family selectById(Long id);

    /**
     * 插入家庭
     */
    @Insert("INSERT INTO family (family_name, householder_id_card, family_address, household_type, " +
            "family_population, farming_population, labor_force_count, family_phone, emergency_contact, " +
            "annual_income, income_source, land_total_area, land_type, poverty_status, cooperative_id, " +
            "village, remark, created_by, created_time, updated_by, updated_time, is_deleted, version) " +
            "VALUES (#{familyName}, #{householderIdCard}, #{familyAddress}, #{householdType}, " +
            "#{familyPopulation}, #{farmingPopulation}, #{laborForceCount}, #{familyPhone}, #{emergencyContact}, " +
            "#{annualIncome}, #{incomeSource}, #{landTotalArea}, #{landType}, #{povertyStatus}, #{cooperativeId}, " +
            "#{village}, #{remark}, #{createdBy}, #{createdTime}, #{updatedBy}, #{updatedTime}, #{isDeleted}, #{version})")
    int insert(Family family);

    /**
     * 更新家庭
     */
    @Update("UPDATE family SET family_name = #{familyName}, householder_id_card = #{householderIdCard}, " +
            "family_address = #{familyAddress}, household_type = #{householdType}, " +
            "family_population = #{familyPopulation}, farming_population = #{farmingPopulation}, " +
            "labor_force_count = #{laborForceCount}, family_phone = #{familyPhone}, " +
            "emergency_contact = #{emergencyContact}, annual_income = #{annualIncome}, " +
            "income_source = #{incomeSource}, land_total_area = #{landTotalArea}, " +
            "land_type = #{landType}, poverty_status = #{povertyStatus}, cooperative_id = #{cooperativeId}, " +
            "village = #{village}, remark = #{remark}, updated_by = #{updatedBy}, " +
            "updated_time = #{updatedTime}, version = #{version} + 1 " +
            "WHERE id = #{id} AND is_deleted = 0")
    int updateById(Family family);

    /**
     * 删除家庭
     */
    @Update("UPDATE family SET is_deleted = 1, updated_time = NOW() WHERE id = #{id}")
    int deleteById(Long id);

    /**
     * 批量删除家庭
     */
    @Update("<script>" +
            "UPDATE family SET is_deleted = 1, updated_time = NOW() WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    int batchDeleteByIds(@Param("ids") List<Long> ids);

    /**
     * 搜索家庭
     */
    @Select("<script>" +
            "SELECT * FROM family WHERE is_deleted = 0 " +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (family_name LIKE CONCAT('%', #{keyword}, '%') " +
            "OR family_address LIKE CONCAT('%', #{keyword}, '%') " +
            "OR village LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "<if test='povertyStatus != null and povertyStatus != \"\"'>" +
            "AND poverty_status = #{povertyStatus} " +
            "</if>" +
            "ORDER BY created_time DESC" +
            "</script>")
    List<Family> searchFamilies(@Param("keyword") String keyword, @Param("povertyStatus") String povertyStatus);

    /**
     * 根据户主姓名查询家庭
     */
    @Select("SELECT * FROM family WHERE family_name LIKE CONCAT('%', #{name}, '%') AND is_deleted = 0")
    List<Family> getFamiliesByHouseholderName(String name);

    /**
     * 根据身份证号查询家庭
     */
    @Select("SELECT * FROM family WHERE householder_id_card = #{idCard} AND is_deleted = 0")
    Family getFamilyByIdCard(String idCard);

    /**
     * 根据村庄查询家庭列表
     */
    @Select("SELECT * FROM family WHERE village LIKE CONCAT('%', #{village}, '%') AND is_deleted = 0")
    List<Family> getFamiliesByVillage(String village);

    /**
     * 更新家庭贫困状态
     */
    @Update("UPDATE family SET poverty_status = #{povertyStatus}, updated_time = NOW() WHERE id = #{id}")
    int updateFamilyPovertyStatus(@Param("id") Long id, @Param("povertyStatus") String povertyStatus);

    /**
     * 更新家庭收入信息
     */
    @Update("UPDATE family SET annual_income = #{incomeData.annualIncome}, " +
            "income_source = #{incomeData.incomeSource}, updated_time = NOW() WHERE id = #{id}")
    int updateFamilyIncome(@Param("id") Long id, @Param("incomeData") Map<String, Object> incomeData);

    /**
     * 获取总人口数
     */
    @Select("<script>" +
            "SELECT SUM(family_population) FROM family WHERE is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "</script>")
    Long getTotalPopulation(@Param("villageId") Long villageId);

    /**
     * 获取总务农人数
     */
    @Select("<script>" +
            "SELECT SUM(farming_population) FROM family WHERE is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "</script>")
    Long getTotalFarmers(@Param("villageId") Long villageId);

    /**
     * 获取总土地面积
     */
    @Select("<script>" +
            "SELECT SUM(land_total_area) FROM family WHERE is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "</script>")
    Double getTotalLandArea(@Param("villageId") Long villageId);

    /**
     * 获取贫困状况分布
     */
    @Select("<script>" +
            "SELECT poverty_status, COUNT(*) as count FROM family WHERE is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "GROUP BY poverty_status" +
            "</script>")
    List<Map<String, Object>> getPovertyDistribution(@Param("villageId") Long villageId);

    /**
     * 获取收入来源分布
     */
    @Select("<script>" +
            "SELECT income_source, COUNT(*) as count FROM family WHERE is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "GROUP BY income_source" +
            "</script>")
    List<Map<String, Object>> getIncomeSourceDistribution(@Param("villageId") Long villageId);

    /**
     * 获取村庄分布
     */
    @Select("<script>" +
            "SELECT village, COUNT(*) as count FROM family WHERE is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "GROUP BY village" +
            "</script>")
    List<Map<String, Object>> getVillageDistribution(@Param("villageId") Long villageId);

    /**
     * 获取贫困状况统计
     */
    @Select("<script>" +
            "SELECT poverty_status, COUNT(*) as count FROM family WHERE is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "GROUP BY poverty_status" +
            "</script>")
    Map<String, Object> getPovertyStatistics(@Param("villageId") Long villageId);

    /**
     * 获取收入来源统计
     */
    @Select("<script>" +
            "SELECT income_source, COUNT(*) as count FROM family WHERE is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "GROUP BY income_source" +
            "</script>")
    Map<String, Object> getIncomeSourceStatistics(@Param("villageId") Long villageId);

    /**
     * 获取村庄家庭分布统计
     */
    @Select("<script>" +
            "SELECT village, COUNT(*) as count FROM family WHERE is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "GROUP BY village" +
            "</script>")
    Map<String, Object> getVillageFamilyDistribution(@Param("villageId") Long villageId);

    /**
     * 获取家庭成员信息
     */
    @Select("SELECT * FROM farmer WHERE family_id = #{familyId} AND is_deleted = 0")
    List<Map<String, Object>> getFamilyMembers(Long familyId);

    /**
     * 获取家庭农田信息
     */
    @Select("SELECT * FROM field WHERE farmer_id IN (SELECT id FROM farmer WHERE family_id = #{familyId}) AND is_deleted = 0")
    List<Map<String, Object>> getFamilyFields(Long familyId);

    /**
     * 获取家庭合作社信息
     */
    @Select("SELECT * FROM cooperative WHERE id = (SELECT cooperative_id FROM family WHERE id = #{familyId})")
    Map<String, Object> getFamilyCooperative(Long familyId);

    /**
     * 获取家庭收入历史
     */
    @Select("SELECT * FROM family_income_history WHERE family_id = #{familyId} ORDER BY record_time DESC")
    List<Map<String, Object>> getFamilyIncomeHistory(Long familyId);

    /**
     * 获取家庭帮扶建议
     */
    @Select("SELECT * FROM family_support_suggestions WHERE family_id = #{familyId}")
    List<Map<String, Object>> getFamilySupportSuggestions(Long familyId);

    /**
     * 更新家庭帮扶记录
     */
    @Insert("INSERT INTO family_support_record (family_id, support_type, support_content, record_time) " +
            "VALUES (#{familyId}, #{supportData.supportType}, #{supportData.supportContent}, NOW())")
    int updateFamilySupportRecord(@Param("familyId") Long familyId, @Param("supportData") Map<String, Object> supportData);
}
