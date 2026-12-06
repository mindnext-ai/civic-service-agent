package com.zzys.repository;

import com.zzys.entity.LeftBehindChild;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

/**
 * 留守儿童信息Mapper接口
 */
@Mapper
public interface LeftBehindChildMapper {

    /**
     * 分页查询留守儿童列表
     */
    @Select("<script>" +
            "SELECT id, name, gender, age, birthdate, id_number, registered_address, " +
            "address, phone, photo, school_name, grade, class_name, guardian_name, " +
            "guardian_relation, guardian_phone, father_name, father_phone, father_location, " +
            "mother_name, mother_phone, mother_location, attention_level, attention_reason, " +
            "support_person, support_person_phone, remarks, create_time, update_time, " +
            "create_by, update_by, deleted, village_id " +
            "FROM left_behind_child " +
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
            "<if test='params.grade != null and params.grade != \"\"'>" +
            "AND grade = #{params.grade} " +
            "</if>" +
            "<if test='params.attentionLevel != null and params.attentionLevel != \"\"'>" +
            "AND attention_level = #{params.attentionLevel} " +
            "</if>" +
            "ORDER BY create_time DESC " +
            "LIMIT #{offset}, #{limit}" +
            "</script>")
    List<LeftBehindChild> selectLeftBehindChildList(@Param("params") Map<String, Object> params, 
                                                      @Param("offset") int offset, 
                                                      @Param("limit") int limit);

    /**
     * 查询留守儿童总数
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM left_behind_child " +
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
            "<if test='params.grade != null and params.grade != \"\"'>" +
            "AND grade = #{params.grade} " +
            "</if>" +
            "<if test='params.attentionLevel != null and params.attentionLevel != \"\"'>" +
            "AND attention_level = #{params.attentionLevel} " +
            "</if>" +
            "</script>")
    int countLeftBehindChild(@Param("params") Map<String, Object> params);

    /**
     * 根据ID查询留守儿童详情
     */
    @Select("SELECT id, name, gender, age, birthdate, id_number, registered_address, " +
            "address, phone, photo, school_name, grade, class_name, guardian_name, " +
            "guardian_relation, guardian_phone, father_name, father_phone, father_location, " +
            "mother_name, mother_phone, mother_location, attention_level, attention_reason, " +
            "support_person, support_person_phone, remarks, create_time, update_time, " +
            "create_by, update_by, deleted, village_id " +
            "FROM left_behind_child WHERE id = #{id} AND deleted = 0")
    LeftBehindChild selectLeftBehindChildById(@Param("id") Long id);

    /**
     * 插入留守儿童信息
     */
    @Insert("INSERT INTO left_behind_child (name, gender, age, birthdate, id_number, registered_address, " +
            "address, phone, photo, school_name, grade, class_name, guardian_name, " +
            "guardian_relation, guardian_phone, father_name, father_phone, father_location, " +
            "mother_name, mother_phone, mother_location, attention_level, attention_reason, " +
            "support_person, support_person_phone, remarks, create_time, update_time, " +
            "create_by, update_by, deleted, village_id) " +
            "VALUES (#{name}, #{gender}, #{age}, #{birthdate}, #{idNumber}, #{registeredAddress}, " +
            "#{address}, #{phone}, #{photo}, #{schoolName}, #{grade}, #{className}, #{guardianName}, " +
            "#{guardianRelation}, #{guardianPhone}, #{fatherName}, #{fatherPhone}, #{fatherLocation}, " +
            "#{motherName}, #{motherPhone}, #{motherLocation}, #{attentionLevel}, #{attentionReason}, " +
            "#{supportPerson}, #{supportPersonPhone}, #{remarks}, #{createTime}, #{updateTime}, " +
            "#{createBy}, #{updateBy}, 0, #{villageId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertLeftBehindChild(LeftBehindChild leftBehindChild);

    /**
     * 更新留守儿童信息
     */
    @Update("UPDATE left_behind_child SET " +
            "name = #{name}, gender = #{gender}, age = #{age}, birthdate = #{birthdate}, " +
            "id_number = #{idNumber}, registered_address = #{registeredAddress}, " +
            "address = #{address}, phone = #{phone}, photo = #{photo}, " +
            "school_name = #{schoolName}, grade = #{grade}, class_name = #{className}, " +
            "guardian_name = #{guardianName}, guardian_relation = #{guardianRelation}, " +
            "guardian_phone = #{guardianPhone}, father_name = #{fatherName}, " +
            "father_phone = #{fatherPhone}, father_location = #{fatherLocation}, " +
            "mother_name = #{motherName}, mother_phone = #{motherPhone}, " +
            "mother_location = #{motherLocation}, attention_level = #{attentionLevel}, " +
            "attention_reason = #{attentionReason}, support_person = #{supportPerson}, " +
            "support_person_phone = #{supportPersonPhone}, remarks = #{remarks}, " +
            "village_id = #{villageId}, update_time = #{updateTime}, update_by = #{updateBy} " +
            "WHERE id = #{id} AND deleted = 0")
    int updateLeftBehindChild(LeftBehindChild leftBehindChild);

    /**
     * 删除留守儿童（逻辑删除）
     */
    @Update("UPDATE left_behind_child SET deleted = 1, update_time = NOW() WHERE id = #{id}")
    int deleteLeftBehindChild(@Param("id") Long id);

    /**
     * 批量删除留守儿童（逻辑删除）
     */
    @Update("<script>" +
            "UPDATE left_behind_child SET deleted = 1, update_time = NOW() " +
            "WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    int batchDeleteLeftBehindChild(@Param("ids") List<Long> ids);

    /**
     * 获取留守儿童统计信息
     */
    @Select("<script>" +
            "SELECT " +
            "COUNT(*) as totalCount, " +
            "SUM(CASE WHEN school_name IS NOT NULL AND school_name != '' THEN 1 ELSE 0 END) as schoolCount, " +
            "SUM(CASE WHEN attention_level IN ('高', '中') THEN 1 ELSE 0 END) as riskCount, " +
            "COUNT(DISTINCT guardian_name) as guardianCount " +
            "FROM left_behind_child WHERE deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "</script>")
    Map<String, Object> getLeftBehindChildStatistics(@Param("villageId") Long villageId);

    /**
     * 获取年龄分布统计
     */
    @Select("<script>" +
            "SELECT " +
            "CASE " +
            "WHEN age &lt; 6 THEN '6岁以下' " +
            "WHEN age BETWEEN 6 AND 8 THEN '6-8岁' " +
            "WHEN age BETWEEN 9 AND 11 THEN '9-11岁' " +
            "WHEN age BETWEEN 12 AND 14 THEN '12-14岁' " +
            "WHEN age &gt;= 15 THEN '15岁以上' " +
            "END as label, " +
            "COUNT(*) as value, " +
            "ROUND(COUNT(*) * 100.0 / SUM(COUNT(*)) OVER(), 1) as percentage " +
            "FROM left_behind_child " +
            "WHERE deleted = 0 AND age IS NOT NULL " +
            "<if test='villageId != null'> AND village_id = #{villageId} </if>" +
            "GROUP BY " +
            "CASE " +
            "WHEN age &lt; 6 THEN '6岁以下' " +
            "WHEN age BETWEEN 6 AND 8 THEN '6-8岁' " +
            "WHEN age BETWEEN 9 AND 11 THEN '9-11岁' " +
            "WHEN age BETWEEN 12 AND 14 THEN '12-14岁' " +
            "WHEN age &gt;= 15 THEN '15岁以上' " +
            "END " +
            "ORDER BY MIN(age)" +
            "</script>")
    List<Map<String, Object>> getAgeDistribution(@Param("villageId") Long villageId);

    /**
     * 获取年级分布统计
     */
    @Select("<script>" +
            "SELECT " +
            "grade as label, " +
            "COUNT(*) as value, " +
            "ROUND(COUNT(*) * 100.0 / SUM(COUNT(*)) OVER(), 1) as percentage " +
            "FROM left_behind_child " +
            "WHERE deleted = 0 AND grade IS NOT NULL " +
            "<if test='villageId != null'> AND village_id = #{villageId} </if>" +
            "GROUP BY grade " +
            "ORDER BY " +
            "CASE grade " +
            "WHEN '一年级' THEN 1 " +
            "WHEN '二年级' THEN 2 " +
            "WHEN '三年级' THEN 3 " +
            "WHEN '四年级' THEN 4 " +
            "WHEN '五年级' THEN 5 " +
            "WHEN '六年级' THEN 6 " +
            "WHEN '七年级' THEN 7 " +
            "WHEN '八年级' THEN 8 " +
            "WHEN '九年级' THEN 9 " +
            "END" +
            "</script>")
    List<Map<String, Object>> getGradeDistribution(@Param("villageId") Long villageId);
}
