package com.zzys.repository;

import com.zzys.entity.House;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface HouseMapper {

    @Select("<script>"
            + "SELECT id, house_code, address, owner, phone, type, structure, area, floors, build_year, `value`, image_url, "
            + "certificate_no, certificate_date, property_type, property_owner, status, safety_level, is_dangerous, last_inspection, register_date, remarks, village_id, family_id, created_by, created_time, updated_by, updated_time, is_deleted, version "
            + "FROM house WHERE is_deleted = 0 "
            + "<if test='params.villageId != null'> AND village_id = #{params.villageId} </if>"
            + "<if test='params.address != null and params.address != \"\"'> AND address LIKE CONCAT('%', #{params.address}, '%') </if>"
            + "<if test='params.owner != null and params.owner != \"\"'> AND owner LIKE CONCAT('%', #{params.owner}, '%') </if>"
            + "<if test='params.type != null and params.type != \"\"'> AND type = #{params.type} </if>"
            + "<if test='params.structure != null and params.structure != \"\"'> AND structure = #{params.structure} </if>"
            + "<if test='params.status != null and params.status != \"\"'> AND status = #{params.status} </if>"
            + "ORDER BY created_time DESC "
            + "LIMIT #{offset}, #{limit}"
            + "</script>")
    List<House> selectPage(@Param("offset") int offset, @Param("limit") int limit, @Param("params") Map<String, Object> params);

    @Select("<script>SELECT COUNT(1) FROM house WHERE is_deleted = 0 "
            + "<if test='params.villageId != null'> AND village_id = #{params.villageId} </if>"
            + "<if test='params.address != null and params.address != \"\"'> AND address LIKE CONCAT('%', #{params.address}, '%') </if>"
            + "<if test='params.owner != null and params.owner != \"\"'> AND owner LIKE CONCAT('%', #{params.owner}, '%') </if>"
            + "<if test='params.type != null and params.type != \"\"'> AND type = #{params.type} </if>"
            + "<if test='params.structure != null and params.structure != \"\"'> AND structure = #{params.structure} </if>"
            + "<if test='params.status != null and params.status != \"\"'> AND status = #{params.status} </if>"
            + "</script>")
    int count(@Param("params") Map<String, Object> params);

    @Select("SELECT * FROM house WHERE id = #{id} AND is_deleted = 0")
    House selectById(@Param("id") Long id);

    @Insert("INSERT INTO house (house_code, address, owner, phone, type, structure, area, floors, build_year, `value`, image_url, certificate_no, certificate_date, property_type, property_owner, status, safety_level, is_dangerous, last_inspection, register_date, remarks, village_id, family_id, created_by, created_time, updated_by, updated_time, is_deleted, version) "
            + "VALUES (#{houseCode}, #{address}, #{owner}, #{phone}, #{type}, #{structure}, #{area}, #{floors}, #{buildYear}, #{value}, #{imageUrl}, #{certificateNo}, #{certificateDate}, #{propertyType}, #{propertyOwner}, #{status}, #{safetyLevel}, #{isDangerous}, #{lastInspection}, #{registerDate}, #{remarks}, #{villageId}, #{familyId}, #{createdBy}, NOW(), #{updatedBy}, NOW(), 0, 0)")
    int insert(House house);

    @Update("UPDATE house SET house_code=#{houseCode}, address=#{address}, owner=#{owner}, phone=#{phone}, type=#{type}, structure=#{structure}, area=#{area}, floors=#{floors}, build_year=#{buildYear}, `value`=#{value}, image_url=#{imageUrl}, certificate_no=#{certificateNo}, certificate_date=#{certificateDate}, property_type=#{propertyType}, property_owner=#{propertyOwner}, status=#{status}, safety_level=#{safetyLevel}, is_dangerous=#{isDangerous}, last_inspection=#{lastInspection}, register_date=#{registerDate}, remarks=#{remarks}, village_id=#{villageId}, family_id=#{familyId}, updated_by=#{updatedBy}, updated_time=NOW() WHERE id=#{id} AND is_deleted = 0")
    int update(House house);

    @Update("UPDATE house SET is_deleted = 1, updated_time = NOW() WHERE id = #{id}")
    int logicalDelete(@Param("id") Long id);

    @Update({
            "<script>",
            "UPDATE house SET is_deleted = 1, updated_time = NOW() WHERE id IN",
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach>",
            "</script>"
    })
    int batchLogicalDelete(@Param("ids") List<Long> ids);

    @Select("<script>" +
            "SELECT COUNT(1) totalCount, IFNULL(AVG(area),0) averageArea, SUM(`value`) totalValue, " +
            "SUM(CASE WHEN is_dangerous = 1 THEN 1 ELSE 0 END) dangerousCount " +
            "FROM house WHERE is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "</script>")
    Map<String, Object> baseStats(@Param("villageId") Long villageId);

    @Select("<script>" +
            "SELECT type as k, COUNT(1) as v FROM house WHERE is_deleted=0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "GROUP BY type" +
            "</script>")
    List<Map<String, Object>> typeStats(@Param("villageId") Long villageId);

    @Select("<script>" +
            "SELECT structure as k, COUNT(1) as v FROM house WHERE is_deleted=0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "GROUP BY structure" +
            "</script>")
    List<Map<String, Object>> structureStats(@Param("villageId") Long villageId);
}


