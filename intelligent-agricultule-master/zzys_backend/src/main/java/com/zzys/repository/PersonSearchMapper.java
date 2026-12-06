package com.zzys.repository;

import com.zzys.dto.request.PersonSearchRequest;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
 * 人员信息检索Mapper
 * 以户籍管理表为主表，通过身份证号关联查询其他模块数据
 */
@Mapper
public interface PersonSearchMapper {

    /**
     * 分页查询人员信息（以户籍管理表为主表）
     * 支持多条件筛选和数据隔离
     */
    @Select("<script>" +
            "SELECT hr.id, hr.id_card, hr.name, hr.gender, hr.birth_date, hr.age, " +
            "hr.nationality, hr.education, hr.marital_status, hr.political_status, " +
            "hr.phone, hr.address, hr.household_address, hr.household_type, " +
            "hr.health_status, hr.occupation, hr.work_unit, hr.income_level, " +
            "hr.is_resident, hr.is_migrant, hr.village_id, hr.family_id " +
            "FROM household_registration hr " +
            "WHERE hr.is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND hr.village_id = #{villageId} " +
            "</if>" +
            "<if test='name != null and name != \"\"'>" +
            "AND hr.name LIKE CONCAT('%', #{name}, '%') " +
            "</if>" +
            "<if test='idCard != null and idCard != \"\"'>" +
            "AND hr.id_card LIKE CONCAT('%', #{idCard}, '%') " +
            "</if>" +
            "<if test='phone != null and phone != \"\"'>" +
            "AND hr.phone LIKE CONCAT('%', #{phone}, '%') " +
            "</if>" +
            "<if test='gender != null and gender != \"\"'>" +
            "AND hr.gender = #{gender} " +
            "</if>" +
            "<if test='minAge != null'>" +
            "AND hr.age &gt;= #{minAge} " +
            "</if>" +
            "<if test='maxAge != null'>" +
            "AND hr.age &lt;= #{maxAge} " +
            "</if>" +
            "<if test='education != null and education != \"\"'>" +
            "AND hr.education = #{education} " +
            "</if>" +
            "<if test='maritalStatus != null and maritalStatus != \"\"'>" +
            "AND hr.marital_status = #{maritalStatus} " +
            "</if>" +
            "<if test='occupation != null and occupation != \"\"'>" +
            "AND hr.occupation LIKE CONCAT('%', #{occupation}, '%') " +
            "</if>" +
            "<if test='politicalStatus != null and politicalStatus != \"\"'>" +
            "AND hr.political_status = #{politicalStatus} " +
            "</if>" +
            "<if test='healthStatus != null and healthStatus != \"\"'>" +
            "AND hr.health_status = #{healthStatus} " +
            "</if>" +
            "<if test='isResident != null'>" +
            "AND hr.is_resident = #{isResident} " +
            "</if>" +
            "<if test='isMigrant != null'>" +
            "AND hr.is_migrant = #{isMigrant} " +
            "</if>" +
            "<if test='address != null and address != \"\"'>" +
            "AND (hr.address LIKE CONCAT('%', #{address}, '%') " +
            "OR hr.household_address LIKE CONCAT('%', #{address}, '%')) " +
            "</if>" +
            "ORDER BY hr.created_time DESC " +
            "LIMIT #{offset}, #{limit}" +
            "</script>")
    List<Map<String, Object>> searchHouseholdRegistration(@Param("villageId") Long villageId,
                                                          @Param("name") String name,
                                                          @Param("idCard") String idCard,
                                                          @Param("phone") String phone,
                                                          @Param("gender") String gender,
                                                          @Param("minAge") Integer minAge,
                                                          @Param("maxAge") Integer maxAge,
                                                          @Param("education") String education,
                                                          @Param("maritalStatus") String maritalStatus,
                                                          @Param("occupation") String occupation,
                                                          @Param("politicalStatus") String politicalStatus,
                                                          @Param("healthStatus") String healthStatus,
                                                          @Param("isResident") Integer isResident,
                                                          @Param("isMigrant") Integer isMigrant,
                                                          @Param("address") String address,
                                                          @Param("offset") int offset,
                                                          @Param("limit") int limit);

    /**
     * 统计查询结果总数
     */
    @Select("<script>" +
            "SELECT COUNT(*) " +
            "FROM household_registration hr " +
            "WHERE hr.is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND hr.village_id = #{villageId} " +
            "</if>" +
            "<if test='name != null and name != \"\"'>" +
            "AND hr.name LIKE CONCAT('%', #{name}, '%') " +
            "</if>" +
            "<if test='idCard != null and idCard != \"\"'>" +
            "AND hr.id_card LIKE CONCAT('%', #{idCard}, '%') " +
            "</if>" +
            "<if test='phone != null and phone != \"\"'>" +
            "AND hr.phone LIKE CONCAT('%', #{phone}, '%') " +
            "</if>" +
            "<if test='gender != null and gender != \"\"'>" +
            "AND hr.gender = #{gender} " +
            "</if>" +
            "<if test='minAge != null'>" +
            "AND hr.age &gt;= #{minAge} " +
            "</if>" +
            "<if test='maxAge != null'>" +
            "AND hr.age &lt;= #{maxAge} " +
            "</if>" +
            "<if test='education != null and education != \"\"'>" +
            "AND hr.education = #{education} " +
            "</if>" +
            "<if test='maritalStatus != null and maritalStatus != \"\"'>" +
            "AND hr.marital_status = #{maritalStatus} " +
            "</if>" +
            "<if test='occupation != null and occupation != \"\"'>" +
            "AND hr.occupation LIKE CONCAT('%', #{occupation}, '%') " +
            "</if>" +
            "<if test='politicalStatus != null and politicalStatus != \"\"'>" +
            "AND hr.political_status = #{politicalStatus} " +
            "</if>" +
            "<if test='healthStatus != null and healthStatus != \"\"'>" +
            "AND hr.health_status = #{healthStatus} " +
            "</if>" +
            "<if test='isResident != null'>" +
            "AND hr.is_resident = #{isResident} " +
            "</if>" +
            "<if test='isMigrant != null'>" +
            "AND hr.is_migrant = #{isMigrant} " +
            "</if>" +
            "<if test='address != null and address != \"\"'>" +
            "AND (hr.address LIKE CONCAT('%', #{address}, '%') " +
            "OR hr.household_address LIKE CONCAT('%', #{address}, '%')) " +
            "</if>" +
            "</script>")
    int countHouseholdRegistration(@Param("villageId") Long villageId,
                                   @Param("name") String name,
                                   @Param("idCard") String idCard,
                                   @Param("phone") String phone,
                                   @Param("gender") String gender,
                                   @Param("minAge") Integer minAge,
                                   @Param("maxAge") Integer maxAge,
                                   @Param("education") String education,
                                   @Param("maritalStatus") String maritalStatus,
                                   @Param("occupation") String occupation,
                                   @Param("politicalStatus") String politicalStatus,
                                   @Param("healthStatus") String healthStatus,
                                   @Param("isResident") Integer isResident,
                                   @Param("isMigrant") Integer isMigrant,
                                   @Param("address") String address);

    /**
     * 根据身份证号查询农民信息
     */
    @Select("<script>" +
            "SELECT * FROM farmer WHERE id_card = #{idCard} AND is_deleted = 0 " +
            "<if test='villageId != null'> AND village_id = #{villageId} </if>" +
            "</script>")
    Map<String, Object> getFarmerByIdCard(@Param("idCard") String idCard, @Param("villageId") Long villageId);

    /**
     * 根据身份证号查询党员信息
     */
    @Select("<script>" +
            "SELECT * FROM party_member WHERE id_card = #{idCard} AND deleted = 0 " +
            "<if test='villageId != null'> AND village_id = #{villageId} </if>" +
            "</script>")
    Map<String, Object> getPartyMemberByIdCard(@Param("idCard") String idCard, @Param("villageId") Long villageId);

    /**
     * 根据身份证号查询退役军人信息
     */
    @Select("<script>" +
            "SELECT * FROM veteran WHERE id_card = #{idCard} AND deleted = 0 " +
            "<if test='villageId != null'> AND village_id = #{villageId} </if>" +
            "</script>")
    Map<String, Object> getVeteranByIdCard(@Param("idCard") String idCard, @Param("villageId") Long villageId);

    /**
     * 根据身份证号查询残疾人士信息
     */
    @Select("<script>" +
            "SELECT * FROM disabled_person WHERE id_number = #{idCard} AND deleted = 0 " +
            "<if test='villageId != null'> AND village_id = #{villageId} </if>" +
            "</script>")
    Map<String, Object> getDisabledPersonByIdCard(@Param("idCard") String idCard, @Param("villageId") Long villageId);

    /**
     * 根据身份证号查询孤寡老人信息
     */
    @Select("<script>" +
            "SELECT * FROM elderly WHERE id_number = #{idCard} AND deleted = 0 " +
            "<if test='villageId != null'> AND village_id = #{villageId} </if>" +
            "</script>")
    Map<String, Object> getElderlyByIdCard(@Param("idCard") String idCard, @Param("villageId") Long villageId);

    /**
     * 根据身份证号查询留守儿童信息
     */
    @Select("<script>" +
            "SELECT * FROM left_behind_child WHERE id_number = #{idCard} AND deleted = 0 " +
            "<if test='villageId != null'> AND village_id = #{villageId} </if>" +
            "</script>")
    Map<String, Object> getLeftBehindChildByIdCard(@Param("idCard") String idCard, @Param("villageId") Long villageId);

    /**
     * 根据身份证号查询家庭信息（作为户主）
     */
    @Select("<script>" +
            "SELECT * FROM family WHERE householder_id_card = #{idCard} AND is_deleted = 0 " +
            "<if test='villageId != null'> AND village_id = #{villageId} </if>" +
            "</script>")
    Map<String, Object> getFamilyByIdCard(@Param("idCard") String idCard, @Param("villageId") Long villageId);

    /**
     * 动态查询人员信息（支持所有附表的筛选条件）
     * 使用LEFT JOIN关联所有附表，支持任意组合的筛选条件
     */
    List<Map<String, Object>> searchPersonsDynamic(@Param("request") PersonSearchRequest request,
                                                  @Param("offset") Integer offset,
                                                  @Param("limit") Integer limit);

    /**
     * 统计查询结果总数（支持所有附表的筛选条件）
     */
    int countPersonsDynamic(@Param("request") PersonSearchRequest request);
}

