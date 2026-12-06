package com.zzys.repository;

import com.zzys.entity.LandIrrigationFeeBill;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 灌溉土地缴费Mapper接口
 */
@Mapper
public interface LandIrrigationFeeBillMapper {

    /**
     * 分页查询灌溉土地缴费列表（关联family表）
     */
    @Select("<script>" +
            "SELECT l.id, l.family_id, l.bill_year, " +
            "l.payment_status, l.payment_date, l.remarks, l.create_time, l.update_time, l.create_by, l.update_by, " +
            "f.family_name AS familyName, f.family_address AS familyAddress, f.family_phone AS familyPhone, " +
            "f.village, f.land_total_area AS landTotalArea " +
            "FROM land_irrigation_fee_bill l " +
            "LEFT JOIN family f ON l.family_id = f.id " +
            "WHERE l.is_deleted = 0 " +
            "<if test='params.billYear != null'>" +
            "AND l.bill_year = #{params.billYear} " +
            "</if>" +
            "<if test='params.paymentStatus != null and params.paymentStatus != \"\"'>" +
            "AND l.payment_status = #{params.paymentStatus} " +
            "</if>" +
            "<if test='params.keyword != null and params.keyword != \"\"'>" +
            "AND (f.family_name LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR f.family_address LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR f.family_phone LIKE CONCAT('%', #{params.keyword}, '%')) " +
            "</if>" +
            "ORDER BY f.family_name ASC, l.family_id ASC " +
            "LIMIT #{offset}, #{limit}" +
            "</script>")
    List<Map<String, Object>> selectLandIrrigationFeeBillList(@Param("params") Map<String, Object> params,
                                                               @Param("offset") int offset,
                                                               @Param("limit") int limit);

    /**
     * 查询灌溉土地缴费总数
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM land_irrigation_fee_bill l " +
            "LEFT JOIN family f ON l.family_id = f.id " +
            "WHERE l.is_deleted = 0 " +
            "<if test='params.billYear != null'>" +
            "AND l.bill_year = #{params.billYear} " +
            "</if>" +
            "<if test='params.paymentStatus != null and params.paymentStatus != \"\"'>" +
            "AND l.payment_status = #{params.paymentStatus} " +
            "</if>" +
            "<if test='params.keyword != null and params.keyword != \"\"'>" +
            "AND (f.family_name LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR f.family_address LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR f.family_phone LIKE CONCAT('%', #{params.keyword}, '%')) " +
            "</if>" +
            "</script>")
    int countLandIrrigationFeeBill(@Param("params") Map<String, Object> params);

    /**
     * 根据ID查询灌溉土地缴费详情（关联family表）
     */
    @Select("SELECT l.id, l.family_id, l.bill_year, " +
            "l.payment_status, l.payment_date, l.remarks, l.create_time, l.update_time, l.create_by, l.update_by, " +
            "f.family_name AS familyName, f.family_address AS familyAddress, f.family_phone AS familyPhone, " +
            "f.village, f.land_total_area AS landTotalArea " +
            "FROM land_irrigation_fee_bill l " +
            "LEFT JOIN family f ON l.family_id = f.id " +
            "WHERE l.id = #{id} AND l.is_deleted = 0")
    Map<String, Object> selectLandIrrigationFeeBillById(@Param("id") Long id);

    /**
     * 检查是否已存在该家庭该年份的账单
     */
    @Select("SELECT COUNT(*) FROM land_irrigation_fee_bill " +
            "WHERE family_id = #{familyId} AND bill_year = #{billYear} AND is_deleted = 0")
    int countByFamilyAndYear(@Param("familyId") Long familyId,
                             @Param("billYear") Integer billYear);

    /**
     * 插入灌溉土地缴费记录
     */
    @Insert("INSERT INTO land_irrigation_fee_bill (family_id, bill_year, " +
            "payment_status, payment_date, remarks, create_by) " +
            "VALUES (#{familyId}, #{billYear}, " +
            "#{paymentStatus}, #{paymentDate}, #{remarks}, #{createBy})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertLandIrrigationFeeBill(LandIrrigationFeeBill landIrrigationFeeBill);

    /**
     * 更新灌溉土地缴费记录
     */
    @Update("<script>" +
            "UPDATE land_irrigation_fee_bill SET " +
            "<if test='paymentStatus != null'>payment_status = #{paymentStatus},</if>" +
            "<if test='paymentDate != null'>payment_date = #{paymentDate},</if>" +
            "<if test='remarks != null'>remarks = #{remarks},</if>" +
            "<if test='updateBy != null'>update_by = #{updateBy},</if>" +
            "update_time = NOW() " +
            "WHERE id = #{id} AND is_deleted = 0" +
            "</script>")
    int updateLandIrrigationFeeBill(@Param("id") Long id,
                                    @Param("paymentStatus") String paymentStatus,
                                    @Param("paymentDate") LocalDate paymentDate,
                                    @Param("remarks") String remarks,
                                    @Param("updateBy") String updateBy);

    /**
     * 逻辑删除灌溉土地缴费记录
     */
    @Update("UPDATE land_irrigation_fee_bill SET is_deleted = 1 WHERE id = #{id}")
    int deleteLandIrrigationFeeBill(@Param("id") Long id);

    /**
     * 批量插入灌溉土地缴费记录
     */
    @Insert("<script>" +
            "INSERT INTO land_irrigation_fee_bill (family_id, bill_year, payment_status, create_by, village_id) " +
            "VALUES " +
            "<foreach collection='bills' item='bill' separator=','>" +
            "(#{bill.familyId}, #{bill.billYear}, #{bill.paymentStatus}, #{bill.createBy}, #{bill.villageId})" +
            "</foreach>" +
            "</script>")
    int batchInsertLandIrrigationFeeBill(@Param("bills") List<LandIrrigationFeeBill> bills);

    /**
     * 查询活跃家庭列表（用于批量生成账单）
     */
    @Select("<script>" +
            "SELECT id, family_name, family_address, family_phone, village, village_id " +
            "FROM family " +
            "WHERE is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "ORDER BY id" +
            "</script>")
    List<Map<String, Object>> selectActiveFamilies(@Param("villageId") Long villageId);

    /**
     * 获取缴费统计信息
     */
    @Select("<script>" +
            "SELECT " +
            "COUNT(DISTINCT l.family_id) AS totalHouseholds, " +
            "SUM(CASE WHEN l.payment_status = '已缴费' THEN 1 ELSE 0 END) AS paidHouseholds " +
            "FROM land_irrigation_fee_bill l " +
            "LEFT JOIN family f ON l.family_id = f.id " +
            "WHERE l.is_deleted = 0 " +
            "<if test='params.billYear != null'>" +
            "AND l.bill_year = #{params.billYear} " +
            "</if>" +
            "</script>")
    Map<String, Object> getPaymentStatistics(@Param("params") Map<String, Object> params);
}

