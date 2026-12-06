package com.zzys.repository;

import com.zzys.entity.Farm;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface FarmMapper {

    @Select({
            "<script>",
            "SELECT id, farm_code, name, farmer, phone, type, animal_count, farm_area, address, register_date, status, annual_output, is_standard, environmental_facility, business_license, health_certificate, breeding_permit, feed_type, vaccination_status, disease_prevention, image_url, remarks, village_id, created_by, created_time, updated_by, updated_time, is_deleted, version ",
            "FROM farm WHERE is_deleted = 0 ",
            "<if test='params.villageId != null'> AND village_id = #{params.villageId} </if>",
            "<if test='params.name != null and params.name != \"\"'> AND name LIKE CONCAT('%', #{params.name}, '%') </if>",
            "<if test='params.farmer != null and params.farmer != \"\"'> AND farmer LIKE CONCAT('%', #{params.farmer}, '%') </if>",
            "<if test='params.type != null and params.type != \"\"'> AND type = #{params.type} </if>",
            "<if test='params.status != null and params.status != \"\"'> AND status = #{params.status} </if>",
            "ORDER BY created_time DESC ",
            "LIMIT #{offset}, #{limit}",
            "</script>"
    })
    List<Farm> selectPage(@Param("offset") int offset, @Param("limit") int limit, @Param("params") Map<String, Object> params);

    @Select({
            "<script>SELECT COUNT(1) FROM farm WHERE is_deleted = 0 ",
            "<if test='params.villageId != null'> AND village_id = #{params.villageId} </if>",
            "<if test='params.name != null and params.name != \"\"'> AND name LIKE CONCAT('%', #{params.name}, '%') </if>",
            "<if test='params.farmer != null and params.farmer != \"\"'> AND farmer LIKE CONCAT('%', #{params.farmer}, '%') </if>",
            "<if test='params.type != null and params.type != \"\"'> AND type = #{params.type} </if>",
            "<if test='params.status != null and params.status != \"\"'> AND status = #{params.status} </if>",
            "</script>"
    })
    int count(@Param("params") Map<String, Object> params);

    @Select("SELECT * FROM farm WHERE id = #{id} AND is_deleted = 0")
    Farm selectById(@Param("id") Long id);

    @Insert("INSERT INTO farm (farm_code, name, farmer, phone, type, animal_count, farm_area, address, register_date, status, annual_output, is_standard, environmental_facility, business_license, health_certificate, breeding_permit, feed_type, vaccination_status, disease_prevention, image_url, remarks, village_id, created_by, created_time, updated_by, updated_time, is_deleted, version) " +
            "VALUES (#{farmCode}, #{name}, #{farmer}, #{phone}, #{type}, #{animalCount}, #{farmArea}, #{address}, #{registerDate}, #{status}, #{annualOutput}, #{isStandard}, #{environmentalFacility}, #{businessLicense}, #{healthCertificate}, #{breedingPermit}, #{feedType}, #{vaccinationStatus}, #{diseasePrevention}, #{imageUrl}, #{remarks}, #{villageId}, #{createdBy}, NOW(), #{updatedBy}, NOW(), 0, 0)")
    int insert(Farm farm);

    @Update("UPDATE farm SET farm_code=#{farmCode}, name=#{name}, farmer=#{farmer}, phone=#{phone}, type=#{type}, animal_count=#{animalCount}, farm_area=#{farmArea}, address=#{address}, register_date=#{registerDate}, status=#{status}, annual_output=#{annualOutput}, is_standard=#{isStandard}, environmental_facility=#{environmentalFacility}, business_license=#{businessLicense}, health_certificate=#{healthCertificate}, breeding_permit=#{breedingPermit}, feed_type=#{feedType}, vaccination_status=#{vaccinationStatus}, disease_prevention=#{diseasePrevention}, image_url=#{imageUrl}, remarks=#{remarks}, village_id=#{villageId}, updated_by=#{updatedBy}, updated_time=NOW() WHERE id=#{id} AND is_deleted = 0")
    int update(Farm farm);

    @Update("UPDATE farm SET is_deleted = 1, updated_time = NOW() WHERE id = #{id}")
    int logicalDelete(@Param("id") Long id);

    @Update({
            "<script>",
            "UPDATE farm SET is_deleted = 1, updated_time = NOW() WHERE id IN",
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach>",
            "</script>"
    })
    int batchLogicalDelete(@Param("ids") List<Long> ids);

    @Select("<script>" +
            "SELECT COUNT(1) totalCount, IFNULL(SUM(animal_count),0) totalAnimals, " +
            "IFNULL(SUM(annual_output),0) totalValue, " +
            "SUM(CASE WHEN is_standard = 1 THEN 1 ELSE 0 END) standardFarms " +
            "FROM farm WHERE is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "</script>")
    Map<String, Object> baseStats(@Param("villageId") Long villageId);

    @Select("<script>" +
            "SELECT type as k, COUNT(1) as v FROM farm WHERE is_deleted=0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "GROUP BY type" +
            "</script>")
    List<Map<String, Object>> typeStats(@Param("villageId") Long villageId);

    @Select("<script>" +
            "SELECT status as k, COUNT(1) as v FROM farm WHERE is_deleted=0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "GROUP BY status" +
            "</script>")
    List<Map<String, Object>> statusStats(@Param("villageId") Long villageId);
}
