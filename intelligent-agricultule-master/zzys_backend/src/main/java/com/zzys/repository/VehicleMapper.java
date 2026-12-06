package com.zzys.repository;

import com.zzys.entity.Vehicle;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface VehicleMapper {

    @Select({
            "<script>",
            "SELECT * FROM vehicle WHERE is_deleted = 0",
            "<if test='params.villageId != null'> AND village_id = #{params.villageId}</if>",
            "<if test='params.plateNumber != null and params.plateNumber != \"\"'> AND plate_number LIKE CONCAT('%', #{params.plateNumber}, '%')</if>",
            "<if test='params.owner != null and params.owner != \"\"'> AND owner LIKE CONCAT('%', #{params.owner}, '%')</if>",
            "<if test='params.type != null and params.type != \"\"'> AND type = #{params.type}</if>",
            "<if test='params.ownership != null and params.ownership != \"\"'> AND ownership = #{params.ownership}</if>",
            "ORDER BY created_time DESC LIMIT #{offset}, #{limit}",
            "</script>"
    })
    List<Vehicle> selectPage(@Param("offset") int offset, @Param("limit") int limit, @Param("params") Map<String, Object> params);

    @Select({
            "<script>",
            "SELECT COUNT(1) FROM vehicle WHERE is_deleted = 0",
            "<if test='params.villageId != null'> AND village_id = #{params.villageId}</if>",
            "<if test='params.plateNumber != null and params.plateNumber != \"\"'> AND plate_number LIKE CONCAT('%', #{params.plateNumber}, '%')</if>",
            "<if test='params.owner != null and params.owner != \"\"'> AND owner LIKE CONCAT('%', #{params.owner}, '%')</if>",
            "<if test='params.type != null and params.type != \"\"'> AND type = #{params.type}</if>",
            "<if test='params.ownership != null and params.ownership != \"\"'> AND ownership = #{params.ownership}</if>",
            "</script>"
    })
    int count(@Param("params") Map<String, Object> params);

    @Select("SELECT * FROM vehicle WHERE id = #{id} AND is_deleted = 0")
    Vehicle selectById(@Param("id") Long id);

    @Insert("INSERT INTO vehicle (plate_number, brand, model, type, owner, phone, ownership, purchase_date, `value`, status, image_url, vin, engine_number, color, fuel_type, displacement, load_capacity, seats, mileage, license_number, license_date, inspection_date, insurance_date, register_date, remarks, village_id, created_by, created_time, updated_by, updated_time, is_deleted, version) "
            + "VALUES (#{plateNumber}, #{brand}, #{model}, #{type}, #{owner}, #{phone}, #{ownership}, #{purchaseDate}, #{value}, #{status}, #{imageUrl}, #{vin}, #{engineNumber}, #{color}, #{fuelType}, #{displacement}, #{loadCapacity}, #{seats}, #{mileage}, #{licenseNumber}, #{licenseDate}, #{inspectionDate}, #{insuranceDate}, #{registerDate}, #{remarks}, #{villageId}, #{createdBy}, NOW(), #{updatedBy}, NOW(), 0, 0)")
    int insert(Vehicle vehicle);

    @Update("UPDATE vehicle SET plate_number=#{plateNumber}, brand=#{brand}, model=#{model}, type=#{type}, owner=#{owner}, phone=#{phone}, ownership=#{ownership}, purchase_date=#{purchaseDate}, `value`=#{value}, status=#{status}, image_url=#{imageUrl}, vin=#{vin}, engine_number=#{engineNumber}, color=#{color}, fuel_type=#{fuelType}, displacement=#{displacement}, load_capacity=#{loadCapacity}, seats=#{seats}, mileage=#{mileage}, license_number=#{licenseNumber}, license_date=#{licenseDate}, inspection_date=#{inspectionDate}, insurance_date=#{insuranceDate}, register_date=#{registerDate}, remarks=#{remarks}, village_id=#{villageId}, updated_by=#{updatedBy}, updated_time=NOW() WHERE id=#{id} AND is_deleted=0")
    int update(Vehicle vehicle);

    @Update("UPDATE vehicle SET is_deleted = 1, updated_time = NOW() WHERE id = #{id}")
    int logicalDelete(@Param("id") Long id);

    @Update({
            "<script>",
            "UPDATE vehicle SET is_deleted = 1, updated_time = NOW() WHERE id IN",
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach>",
            "</script>"
    })
    int batchLogicalDelete(@Param("ids") List<Long> ids);

    @Select("<script>" +
            "SELECT COUNT(1) totalCount, " +
            "SUM(CASE WHEN type IN ('拖拉机','收割机','其他农机') THEN 1 ELSE 0 END) agriculturalCount, " +
            "IFNULL(AVG(`value`),0) averageValue, SUM(`value`) totalValue FROM vehicle WHERE is_deleted=0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "</script>")
    Map<String, Object> baseStats(@Param("villageId") Long villageId);
}


