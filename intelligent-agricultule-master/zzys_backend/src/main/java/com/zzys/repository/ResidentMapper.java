package com.zzys.repository;

import com.zzys.dto.request.ResidentQueryRequest;
import com.zzys.dto.request.SmartQueryRequest;
import com.zzys.entity.Resident;
import org.apache.ibatis.annotations.*;
import com.zzys.repository.provider.ResidentSqlProvider;

import java.util.List;

/**
 * 居民数据访问接口
 */
@Mapper
public interface ResidentMapper {

    /**
     * 插入居民
     */
    @Insert("INSERT INTO residents (name, id_card, gender, birth_date, phone, address, village, education, marital_status, occupation, remark, created_time, updated_time, created_by, updated_by, is_deleted, version) " +
            "VALUES (#{name}, #{idCard}, #{gender}, #{birthDate}, #{phone}, #{address}, #{village}, #{education}, #{maritalStatus}, #{occupation}, #{remark}, #{createdTime}, #{updatedTime}, #{createdBy}, #{updatedBy}, #{isDeleted}, #{version})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Resident resident);

    /**
     * 根据ID更新居民
     */
    @Update("UPDATE residents SET name=#{name}, id_card=#{idCard}, gender=#{gender}, birth_date=#{birthDate}, phone=#{phone}, address=#{address}, village=#{village}, education=#{education}, marital_status=#{maritalStatus}, occupation=#{occupation}, remark=#{remark}, updated_time=#{updatedTime}, updated_by=#{updatedBy}, version=#{version} WHERE id=#{id}")
    int updateById(Resident resident);

    /**
     * 根据ID删除居民
     */
    @Delete("DELETE FROM residents WHERE id=#{id}")
    int deleteById(Long id);

    /**
     * 根据ID列表批量删除居民
     */
    @Delete("<script>" +
            "DELETE FROM residents WHERE id IN " +
            "<foreach collection='list' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    int deleteBatchIds(@Param("list") List<Long> ids);

    /**
     * 删除所有居民
     */
    @Delete("DELETE FROM residents")
    int delete(Object wrapper);

    /**
     * 根据ID查询居民
     */
    @Select("SELECT * FROM residents WHERE id=#{id} AND is_deleted=0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "name", column = "name"),
        @Result(property = "idCard", column = "id_card"),
        @Result(property = "gender", column = "gender"),
        @Result(property = "birthDate", column = "birth_date"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "address", column = "address"),
        @Result(property = "village", column = "village"),
        @Result(property = "education", column = "education"),
        @Result(property = "maritalStatus", column = "marital_status"),
        @Result(property = "occupation", column = "occupation"),
        @Result(property = "remark", column = "remark"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    Resident selectById(Long id);

    /**
     * 查询所有居民
     */
    @Select("SELECT * FROM residents WHERE is_deleted=0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "name", column = "name"),
        @Result(property = "idCard", column = "id_card"),
        @Result(property = "gender", column = "gender"),
        @Result(property = "birthDate", column = "birth_date"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "address", column = "address"),
        @Result(property = "village", column = "village"),
        @Result(property = "education", column = "education"),
        @Result(property = "maritalStatus", column = "marital_status"),
        @Result(property = "occupation", column = "occupation"),
        @Result(property = "remark", column = "remark"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    List<Resident> selectList(Object wrapper);

    /**
     * 根据ID列表查询居民
     */
    @Select("<script>" +
            "SELECT * FROM residents WHERE id IN " +
            "<foreach collection='list' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            " AND is_deleted=0" +
            "</script>")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "name", column = "name"),
        @Result(property = "idCard", column = "id_card"),
        @Result(property = "gender", column = "gender"),
        @Result(property = "birthDate", column = "birth_date"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "address", column = "address"),
        @Result(property = "village", column = "village"),
        @Result(property = "education", column = "education"),
        @Result(property = "maritalStatus", column = "marital_status"),
        @Result(property = "occupation", column = "occupation"),
        @Result(property = "remark", column = "remark"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    List<Resident> selectBatchIds(@Param("list") List<Long> ids);

    /**
     * 统计居民数量
     */
    @Select("SELECT COUNT(*) FROM residents WHERE is_deleted=0")
    long selectCount(Object wrapper);

    /**
     * 根据姓名查询居民
     */
    @Select("SELECT * FROM residents WHERE name=#{name} AND is_deleted=0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "name", column = "name"),
        @Result(property = "idCard", column = "id_card"),
        @Result(property = "gender", column = "gender"),
        @Result(property = "birthDate", column = "birth_date"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "address", column = "address"),
        @Result(property = "village", column = "village"),
        @Result(property = "education", column = "education"),
        @Result(property = "maritalStatus", column = "marital_status"),
        @Result(property = "occupation", column = "occupation"),
        @Result(property = "remark", column = "remark"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    Resident selectByName(String name);

    /**
     * 根据身份证号查询居民
     */
    @Select("SELECT * FROM residents WHERE id_card=#{idCard} AND is_deleted=0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "name", column = "name"),
        @Result(property = "idCard", column = "id_card"),
        @Result(property = "gender", column = "gender"),
        @Result(property = "birthDate", column = "birth_date"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "address", column = "address"),
        @Result(property = "village", column = "village"),
        @Result(property = "education", column = "education"),
        @Result(property = "maritalStatus", column = "marital_status"),
        @Result(property = "occupation", column = "occupation"),
        @Result(property = "remark", column = "remark"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    Resident selectByIdCard(String idCard);

    /**
     * 根据手机号查询居民
     */
    @Select("SELECT * FROM residents WHERE phone=#{phone} AND is_deleted=0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "name", column = "name"),
        @Result(property = "idCard", column = "id_card"),
        @Result(property = "gender", column = "gender"),
        @Result(property = "birthDate", column = "birth_date"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "address", column = "address"),
        @Result(property = "village", column = "village"),
        @Result(property = "education", column = "education"),
        @Result(property = "maritalStatus", column = "marital_status"),
        @Result(property = "occupation", column = "occupation"),
        @Result(property = "remark", column = "remark"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    Resident selectByPhone(String phone);

    /**
     * 根据村庄查询居民
     */
    @Select("SELECT * FROM residents WHERE village=#{village} AND is_deleted=0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "name", column = "name"),
        @Result(property = "idCard", column = "id_card"),
        @Result(property = "gender", column = "gender"),
        @Result(property = "birthDate", column = "birth_date"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "address", column = "address"),
        @Result(property = "village", column = "village"),
        @Result(property = "education", column = "education"),
        @Result(property = "maritalStatus", column = "marital_status"),
        @Result(property = "occupation", column = "occupation"),
        @Result(property = "remark", column = "remark"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    List<Resident> selectByVillage(String village);

    /**
     * 根据性别查询居民
     */
    @Select("SELECT * FROM residents WHERE gender=#{gender} AND is_deleted=0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "name", column = "name"),
        @Result(property = "idCard", column = "id_card"),
        @Result(property = "gender", column = "gender"),
        @Result(property = "birthDate", column = "birth_date"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "address", column = "address"),
        @Result(property = "village", column = "village"),
        @Result(property = "education", column = "education"),
        @Result(property = "maritalStatus", column = "marital_status"),
        @Result(property = "occupation", column = "occupation"),
        @Result(property = "remark", column = "remark"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    List<Resident> selectByGender(Resident.Gender gender);

    /**
     * 根据学历查询居民
     */
    @Select("SELECT * FROM residents WHERE education=#{education} AND is_deleted=0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "name", column = "name"),
        @Result(property = "idCard", column = "id_card"),
        @Result(property = "gender", column = "gender"),
        @Result(property = "birthDate", column = "birth_date"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "address", column = "address"),
        @Result(property = "village", column = "village"),
        @Result(property = "education", column = "education"),
        @Result(property = "maritalStatus", column = "marital_status"),
        @Result(property = "occupation", column = "occupation"),
        @Result(property = "remark", column = "remark"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    List<Resident> selectByEducation(Resident.Education education);

    /**
     * 根据职业查询居民
     */
    @Select("SELECT * FROM residents WHERE occupation=#{occupation} AND is_deleted=0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "name", column = "name"),
        @Result(property = "idCard", column = "id_card"),
        @Result(property = "gender", column = "gender"),
        @Result(property = "birthDate", column = "birth_date"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "address", column = "address"),
        @Result(property = "village", column = "village"),
        @Result(property = "education", column = "education"),
        @Result(property = "maritalStatus", column = "marital_status"),
        @Result(property = "occupation", column = "occupation"),
        @Result(property = "remark", column = "remark"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    List<Resident> selectByOccupation(Resident.Occupation occupation);

    /**
     * 搜索居民
     */
    @Select("SELECT * FROM residents WHERE (name LIKE CONCAT('%', #{keyword}, '%') OR id_card LIKE CONCAT('%', #{keyword}, '%') OR phone LIKE CONCAT('%', #{keyword}, '%') OR village LIKE CONCAT('%', #{keyword}, '%')) AND is_deleted=0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "name", column = "name"),
        @Result(property = "idCard", column = "id_card"),
        @Result(property = "gender", column = "gender"),
        @Result(property = "birthDate", column = "birth_date"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "address", column = "address"),
        @Result(property = "village", column = "village"),
        @Result(property = "education", column = "education"),
        @Result(property = "maritalStatus", column = "marital_status"),
        @Result(property = "occupation", column = "occupation"),
        @Result(property = "remark", column = "remark"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    List<Resident> searchResidents(String keyword);

    /**
     * 查询居民（带条件）
     */
    @SelectProvider(type = ResidentSqlProvider.class, method = "queryResidents")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "name", column = "name"),
        @Result(property = "idCard", column = "id_card"),
        @Result(property = "gender", column = "gender"),
        @Result(property = "birthDate", column = "birth_date"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "address", column = "address"),
        @Result(property = "village", column = "village"),
        @Result(property = "education", column = "education"),
        @Result(property = "maritalStatus", column = "marital_status"),
        @Result(property = "occupation", column = "occupation"),
        @Result(property = "remark", column = "remark"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    List<Resident> queryResidents(ResidentQueryRequest request);

    /**
     * 智能查询居民
     */
    @Select("SELECT * FROM residents WHERE (name LIKE CONCAT('%', #{query}, '%') OR id_card LIKE CONCAT('%', #{query}, '%') OR phone LIKE CONCAT('%', #{query}, '%') OR village LIKE CONCAT('%', #{query}, '%')) AND is_deleted=0 LIMIT #{size} OFFSET #{page}")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "name", column = "name"),
        @Result(property = "idCard", column = "id_card"),
        @Result(property = "gender", column = "gender"),
        @Result(property = "birthDate", column = "birth_date"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "address", column = "address"),
        @Result(property = "village", column = "village"),
        @Result(property = "education", column = "education"),
        @Result(property = "maritalStatus", column = "marital_status"),
        @Result(property = "occupation", column = "occupation"),
        @Result(property = "remark", column = "remark"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    List<Resident> smartQueryResidents(SmartQueryRequest request);

    /**
     * 根据年龄范围查询居民
     */
    @Select("SELECT * FROM residents WHERE YEAR(CURDATE()) - YEAR(birth_date) BETWEEN #{minAge} AND #{maxAge} AND is_deleted=0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "name", column = "name"),
        @Result(property = "idCard", column = "id_card"),
        @Result(property = "gender", column = "gender"),
        @Result(property = "birthDate", column = "birth_date"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "address", column = "address"),
        @Result(property = "village", column = "village"),
        @Result(property = "education", column = "education"),
        @Result(property = "maritalStatus", column = "marital_status"),
        @Result(property = "occupation", column = "occupation"),
        @Result(property = "remark", column = "remark"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    List<Resident> selectByAgeRange(Integer minAge, Integer maxAge);

    /**
     * 统计村庄居民数量
     */
    @Select("SELECT COUNT(*) FROM residents WHERE village=#{village} AND is_deleted=0")
    long countByVillage(String village);

    /**
     * 统计性别居民数量
     */
    @Select("SELECT COUNT(*) FROM residents WHERE gender=#{gender} AND is_deleted=0")
    long countByGender(Resident.Gender gender);

    /**
     * 统计学历居民数量
     */
    @Select("SELECT COUNT(*) FROM residents WHERE education=#{education} AND is_deleted=0")
    long countByEducation(Resident.Education education);

    /**
     * 统计职业居民数量
     */
    @Select("SELECT COUNT(*) FROM residents WHERE occupation=#{occupation} AND is_deleted=0")
    long countByOccupation(Resident.Occupation occupation);

    /**
     * 获取居民统计信息
     */
    @Select("SELECT " +
            "COUNT(*) as total_count, " +
            "COUNT(CASE WHEN gender = 'MALE' THEN 1 END) as male_count, " +
            "COUNT(CASE WHEN gender = 'FEMALE' THEN 1 END) as female_count, " +
            "COUNT(CASE WHEN education = 'COLLEGE' OR education = 'BACHELOR' OR education = 'MASTER' OR education = 'DOCTOR' THEN 1 END) as high_education_count " +
            "FROM residents WHERE is_deleted=0")
    Object getResidentStatistics();
}
