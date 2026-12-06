package com.zzys.repository;

import com.zzys.entity.HouseholdRegistration;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

/**
 * 户籍信息Mapper接口
 */
@Mapper
public interface HouseholdRegistrationMapper {

    /**
     * 分页查询户籍信息列表
     */
    @Select("<script>" +
            "SELECT id, id_card, name, gender, birth_date, age, nationality, native_place, birth_place, " +
            "education, marital_status, political_status, phone, address, household_address, " +
            "household_type, id_card_address, health_status, occupation, work_unit, income_level, " +
            "is_resident, is_migrant, migration_reason, emergency_contact, emergency_phone, " +
            "relationship_with_householder, is_householder, family_id, village_id, remark, " +
            "created_by, created_time, updated_by, updated_time, is_deleted, version " +
            "FROM household_registration " +
            "WHERE is_deleted = 0 " +
            "<if test='params.name != null and params.name != \"\"'>" +
            "AND name LIKE CONCAT('%', #{params.name}, '%') " +
            "</if>" +
            "<if test='params.idCard != null and params.idCard != \"\"'>" +
            "AND id_card LIKE CONCAT('%', #{params.idCard}, '%') " +
            "</if>" +
            "<if test='params.phone != null and params.phone != \"\"'>" +
            "AND phone LIKE CONCAT('%', #{params.phone}, '%') " +
            "</if>" +
            "<if test='params.gender != null and params.gender != \"\"'>" +
            "AND gender = #{params.gender} " +
            "</if>" +
            "<if test='params.villageId != null'>" +
            "AND village_id = #{params.villageId} " +
            "</if>" +
            "<if test='params.isResident != null'>" +
            "AND is_resident = #{params.isResident} " +
            "</if>" +
            "<if test='params.isMigrant != null'>" +
            "AND is_migrant = #{params.isMigrant} " +
            "</if>" +
            "ORDER BY created_time DESC " +
            "LIMIT #{offset}, #{limit}" +
            "</script>")
    @Results({
            @Result(column = "id_card", property = "idCard"),
            @Result(column = "birth_date", property = "birthDate"),
            @Result(column = "native_place", property = "nativePlace"),
            @Result(column = "birth_place", property = "birthPlace"),
            @Result(column = "marital_status", property = "maritalStatus"),
            @Result(column = "political_status", property = "politicalStatus"),
            @Result(column = "household_address", property = "householdAddress"),
            @Result(column = "household_type", property = "householdType"),
            @Result(column = "id_card_address", property = "idCardAddress"),
            @Result(column = "health_status", property = "healthStatus"),
            @Result(column = "work_unit", property = "workUnit"),
            @Result(column = "income_level", property = "incomeLevel"),
            @Result(column = "is_resident", property = "isResident"),
            @Result(column = "is_migrant", property = "isMigrant"),
            @Result(column = "migration_reason", property = "migrationReason"),
            @Result(column = "emergency_contact", property = "emergencyContact"),
            @Result(column = "emergency_phone", property = "emergencyPhone"),
            @Result(column = "relationship_with_householder", property = "relationshipWithHouseholder"),
            @Result(column = "is_householder", property = "isHouseholder"),
            @Result(column = "family_id", property = "familyId"),
            @Result(column = "village_id", property = "villageId"),
            @Result(column = "created_by", property = "createdBy"),
            @Result(column = "created_time", property = "createdTime"),
            @Result(column = "updated_by", property = "updatedBy"),
            @Result(column = "updated_time", property = "updatedTime"),
            @Result(column = "is_deleted", property = "isDeleted")
    })
    List<HouseholdRegistration> selectPage(@Param("offset") int offset,
                                           @Param("limit") int limit,
                                           @Param("params") Map<String, Object> params);

    /**
     * 查询户籍信息总数
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM household_registration " +
            "WHERE is_deleted = 0 " +
            "<if test='params.name != null and params.name != \"\"'>" +
            "AND name LIKE CONCAT('%', #{params.name}, '%') " +
            "</if>" +
            "<if test='params.idCard != null and params.idCard != \"\"'>" +
            "AND id_card LIKE CONCAT('%', #{params.idCard}, '%') " +
            "</if>" +
            "<if test='params.phone != null and params.phone != \"\"'>" +
            "AND phone LIKE CONCAT('%', #{params.phone}, '%') " +
            "</if>" +
            "<if test='params.gender != null and params.gender != \"\"'>" +
            "AND gender = #{params.gender} " +
            "</if>" +
            "<if test='params.villageId != null'>" +
            "AND village_id = #{params.villageId} " +
            "</if>" +
            "<if test='params.isResident != null'>" +
            "AND is_resident = #{params.isResident} " +
            "</if>" +
            "<if test='params.isMigrant != null'>" +
            "AND is_migrant = #{params.isMigrant} " +
            "</if>" +
            "</script>")
    long count(@Param("params") Map<String, Object> params);

    /**
     * 根据ID获取户籍信息详情
     */
    @Select("SELECT id, id_card, name, gender, birth_date, age, nationality, native_place, birth_place, " +
            "education, marital_status, political_status, phone, address, household_address, " +
            "household_type, id_card_address, health_status, occupation, work_unit, income_level, " +
            "is_resident, is_migrant, migration_reason, emergency_contact, emergency_phone, " +
            "relationship_with_householder, is_householder, family_id, village_id, remark, " +
            "created_by, created_time, updated_by, updated_time, is_deleted, version " +
            "FROM household_registration WHERE id = #{id} AND is_deleted = 0")
    @Results({
            @Result(column = "id_card", property = "idCard"),
            @Result(column = "birth_date", property = "birthDate"),
            @Result(column = "native_place", property = "nativePlace"),
            @Result(column = "birth_place", property = "birthPlace"),
            @Result(column = "marital_status", property = "maritalStatus"),
            @Result(column = "political_status", property = "politicalStatus"),
            @Result(column = "household_address", property = "householdAddress"),
            @Result(column = "household_type", property = "householdType"),
            @Result(column = "id_card_address", property = "idCardAddress"),
            @Result(column = "health_status", property = "healthStatus"),
            @Result(column = "work_unit", property = "workUnit"),
            @Result(column = "income_level", property = "incomeLevel"),
            @Result(column = "is_resident", property = "isResident"),
            @Result(column = "is_migrant", property = "isMigrant"),
            @Result(column = "migration_reason", property = "migrationReason"),
            @Result(column = "emergency_contact", property = "emergencyContact"),
            @Result(column = "emergency_phone", property = "emergencyPhone"),
            @Result(column = "relationship_with_householder", property = "relationshipWithHouseholder"),
            @Result(column = "is_householder", property = "isHouseholder"),
            @Result(column = "family_id", property = "familyId"),
            @Result(column = "village_id", property = "villageId"),
            @Result(column = "created_by", property = "createdBy"),
            @Result(column = "created_time", property = "createdTime"),
            @Result(column = "updated_by", property = "updatedBy"),
            @Result(column = "updated_time", property = "updatedTime"),
            @Result(column = "is_deleted", property = "isDeleted")
    })
    HouseholdRegistration selectById(@Param("id") Long id);

    /**
     * 根据身份证号获取户籍信息
     */
    @Select("SELECT id, id_card, name, gender, birth_date, age, nationality, native_place, birth_place, " +
            "education, marital_status, political_status, phone, address, household_address, " +
            "household_type, id_card_address, health_status, occupation, work_unit, income_level, " +
            "is_resident, is_migrant, migration_reason, emergency_contact, emergency_phone, " +
            "relationship_with_householder, is_householder, family_id, village_id, remark, " +
            "created_by, created_time, updated_by, updated_time, is_deleted, version " +
            "FROM household_registration WHERE id_card = #{idCard} AND is_deleted = 0")
    @Results({
            @Result(column = "id_card", property = "idCard"),
            @Result(column = "birth_date", property = "birthDate"),
            @Result(column = "native_place", property = "nativePlace"),
            @Result(column = "birth_place", property = "birthPlace"),
            @Result(column = "marital_status", property = "maritalStatus"),
            @Result(column = "political_status", property = "politicalStatus"),
            @Result(column = "household_address", property = "householdAddress"),
            @Result(column = "household_type", property = "householdType"),
            @Result(column = "id_card_address", property = "idCardAddress"),
            @Result(column = "health_status", property = "healthStatus"),
            @Result(column = "work_unit", property = "workUnit"),
            @Result(column = "income_level", property = "incomeLevel"),
            @Result(column = "is_resident", property = "isResident"),
            @Result(column = "is_migrant", property = "isMigrant"),
            @Result(column = "migration_reason", property = "migrationReason"),
            @Result(column = "emergency_contact", property = "emergencyContact"),
            @Result(column = "emergency_phone", property = "emergencyPhone"),
            @Result(column = "relationship_with_householder", property = "relationshipWithHouseholder"),
            @Result(column = "is_householder", property = "isHouseholder"),
            @Result(column = "family_id", property = "familyId"),
            @Result(column = "village_id", property = "villageId"),
            @Result(column = "created_by", property = "createdBy"),
            @Result(column = "created_time", property = "createdTime"),
            @Result(column = "updated_by", property = "updatedBy"),
            @Result(column = "updated_time", property = "updatedTime"),
            @Result(column = "is_deleted", property = "isDeleted")
    })
    HouseholdRegistration selectByIdCard(@Param("idCard") String idCard);

    /**
     * 插入户籍信息
     */
    @Insert("INSERT INTO household_registration (" +
            "id_card, name, gender, birth_date, age, nationality, native_place, birth_place, " +
            "education, marital_status, political_status, phone, address, household_address, " +
            "household_type, id_card_address, health_status, occupation, work_unit, income_level, " +
            "is_resident, is_migrant, migration_reason, emergency_contact, emergency_phone, " +
            "relationship_with_householder, is_householder, family_id, village_id, remark, " +
            "created_by, created_time, updated_by, updated_time, is_deleted, version" +
            ") VALUES (" +
            "#{hr.idCard}, #{hr.name}, #{hr.gender}, #{hr.birthDate}, #{hr.age}, #{hr.nationality}, " +
            "#{hr.nativePlace}, #{hr.birthPlace}, #{hr.education}, #{hr.maritalStatus}, #{hr.politicalStatus}, " +
            "#{hr.phone}, #{hr.address}, #{hr.householdAddress}, #{hr.householdType}, #{hr.idCardAddress}, " +
            "#{hr.healthStatus}, #{hr.occupation}, #{hr.workUnit}, #{hr.incomeLevel}, " +
            "#{hr.isResident}, #{hr.isMigrant}, #{hr.migrationReason}, #{hr.emergencyContact}, #{hr.emergencyPhone}, " +
            "#{hr.relationshipWithHouseholder}, #{hr.isHouseholder}, #{hr.familyId}, #{hr.villageId}, #{hr.remark}, " +
            "#{hr.createdBy}, #{hr.createdTime}, #{hr.updatedBy}, #{hr.updatedTime}, #{hr.isDeleted}, #{hr.version}" +
            ")")
    @Options(useGeneratedKeys = true, keyProperty = "hr.id")
    int insert(@Param("hr") HouseholdRegistration householdRegistration);

    /**
     * 更新户籍信息
     */
    @Update("UPDATE household_registration SET " +
            "name = #{hr.name}, " +
            "gender = #{hr.gender}, " +
            "birth_date = #{hr.birthDate}, " +
            "age = #{hr.age}, " +
            "nationality = #{hr.nationality}, " +
            "native_place = #{hr.nativePlace}, " +
            "birth_place = #{hr.birthPlace}, " +
            "education = #{hr.education}, " +
            "marital_status = #{hr.maritalStatus}, " +
            "political_status = #{hr.politicalStatus}, " +
            "phone = #{hr.phone}, " +
            "address = #{hr.address}, " +
            "household_address = #{hr.householdAddress}, " +
            "household_type = #{hr.householdType}, " +
            "id_card_address = #{hr.idCardAddress}, " +
            "health_status = #{hr.healthStatus}, " +
            "occupation = #{hr.occupation}, " +
            "work_unit = #{hr.workUnit}, " +
            "income_level = #{hr.incomeLevel}, " +
            "is_resident = #{hr.isResident}, " +
            "is_migrant = #{hr.isMigrant}, " +
            "migration_reason = #{hr.migrationReason}, " +
            "emergency_contact = #{hr.emergencyContact}, " +
            "emergency_phone = #{hr.emergencyPhone}, " +
            "relationship_with_householder = #{hr.relationshipWithHouseholder}, " +
            "is_householder = #{hr.isHouseholder}, " +
            "family_id = #{hr.familyId}, " +
            "village_id = #{hr.villageId}, " +
            "remark = #{hr.remark}, " +
            "updated_by = #{hr.updatedBy}, " +
            "updated_time = #{hr.updatedTime}, " +
            "version = #{hr.version} " +
            "WHERE id = #{hr.id} AND is_deleted = 0")
    int updateById(@Param("hr") HouseholdRegistration householdRegistration);

    /**
     * 删除户籍信息（逻辑删除）
     */
    @Update("UPDATE household_registration SET is_deleted = 1, updated_time = NOW() WHERE id = #{id} AND is_deleted = 0")
    int deleteById(@Param("id") Long id);

    /**
     * 批量删除户籍信息（逻辑删除）
     */
    @Update("<script>" +
            "UPDATE household_registration SET is_deleted = 1, updated_time = NOW() " +
            "WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "AND is_deleted = 0" +
            "</script>")
    int batchDeleteByIds(@Param("ids") List<Long> ids);

    /**
     * 搜索户籍信息
     */
    @Select("<script>" +
            "SELECT id, id_card, name, gender, birth_date, age, nationality, native_place, birth_place, " +
            "education, marital_status, political_status, phone, address, household_address, " +
            "household_type, id_card_address, health_status, occupation, work_unit, income_level, " +
            "is_resident, is_migrant, migration_reason, emergency_contact, emergency_phone, " +
            "relationship_with_householder, is_householder, family_id, village_id, remark, " +
            "created_by, created_time, updated_by, updated_time, is_deleted, version " +
            "FROM household_registration " +
            "WHERE is_deleted = 0 " +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (name LIKE CONCAT('%', #{keyword}, '%') " +
            "OR id_card LIKE CONCAT('%', #{keyword}, '%') " +
            "OR phone LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "ORDER BY created_time DESC" +
            "</script>")
    @Results({
            @Result(column = "id_card", property = "idCard"),
            @Result(column = "birth_date", property = "birthDate"),
            @Result(column = "native_place", property = "nativePlace"),
            @Result(column = "birth_place", property = "birthPlace"),
            @Result(column = "marital_status", property = "maritalStatus"),
            @Result(column = "political_status", property = "politicalStatus"),
            @Result(column = "household_address", property = "householdAddress"),
            @Result(column = "household_type", property = "householdType"),
            @Result(column = "id_card_address", property = "idCardAddress"),
            @Result(column = "health_status", property = "healthStatus"),
            @Result(column = "work_unit", property = "workUnit"),
            @Result(column = "income_level", property = "incomeLevel"),
            @Result(column = "is_resident", property = "isResident"),
            @Result(column = "is_migrant", property = "isMigrant"),
            @Result(column = "migration_reason", property = "migrationReason"),
            @Result(column = "emergency_contact", property = "emergencyContact"),
            @Result(column = "emergency_phone", property = "emergencyPhone"),
            @Result(column = "relationship_with_householder", property = "relationshipWithHouseholder"),
            @Result(column = "is_householder", property = "isHouseholder"),
            @Result(column = "family_id", property = "familyId"),
            @Result(column = "village_id", property = "villageId"),
            @Result(column = "created_by", property = "createdBy"),
            @Result(column = "created_time", property = "createdTime"),
            @Result(column = "updated_by", property = "updatedBy"),
            @Result(column = "updated_time", property = "updatedTime"),
            @Result(column = "is_deleted", property = "isDeleted")
    })
    List<HouseholdRegistration> search(@Param("keyword") String keyword);
}

