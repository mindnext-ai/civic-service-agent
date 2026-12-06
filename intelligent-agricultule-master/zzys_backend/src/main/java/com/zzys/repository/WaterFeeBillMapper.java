package com.zzys.repository;

import com.zzys.entity.WaterFeeBill;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 水费缴费Mapper接口
 */
@Mapper
public interface WaterFeeBillMapper {

    /**
     * 分页查询水费缴费列表（关联family表）
     */
    @Select("<script>" +
            "SELECT w.id, w.family_id, w.bill_year, w.bill_month, w.payment_status, " +
            "w.payment_date, w.remarks, w.create_time, w.update_time, w.create_by, w.update_by, " +
            "f.family_name AS familyName, f.family_address AS familyAddress, f.family_phone AS familyPhone, f.village " +
            "FROM water_fee_bill w " +
            "LEFT JOIN family f ON w.family_id = f.id " +
            "WHERE w.is_deleted = 0 " +
            "<if test='params.billYear != null'>" +
            "AND w.bill_year = #{params.billYear} " +
            "</if>" +
            "<if test='params.billMonth != null'>" +
            "AND w.bill_month = #{params.billMonth} " +
            "</if>" +
            "<if test='params.paymentStatus != null and params.paymentStatus != \"\"'>" +
            "AND w.payment_status = #{params.paymentStatus} " +
            "</if>" +
            "<if test='params.keyword != null and params.keyword != \"\"'>" +
            "AND (f.family_name LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR f.family_address LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR f.family_phone LIKE CONCAT('%', #{params.keyword}, '%')) " +
            "</if>" +
            "ORDER BY f.family_name ASC, w.family_id ASC " +
            "LIMIT #{offset}, #{limit}" +
            "</script>")
    List<Map<String, Object>> selectWaterFeeBillList(@Param("params") Map<String, Object> params,
                                                       @Param("offset") int offset,
                                                       @Param("limit") int limit);

    /**
     * 查询水费缴费总数
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM water_fee_bill w " +
            "LEFT JOIN family f ON w.family_id = f.id " +
            "WHERE w.is_deleted = 0 " +
            "<if test='params.billYear != null'>" +
            "AND w.bill_year = #{params.billYear} " +
            "</if>" +
            "<if test='params.billMonth != null'>" +
            "AND w.bill_month = #{params.billMonth} " +
            "</if>" +
            "<if test='params.paymentStatus != null and params.paymentStatus != \"\"'>" +
            "AND w.payment_status = #{params.paymentStatus} " +
            "</if>" +
            "<if test='params.keyword != null and params.keyword != \"\"'>" +
            "AND (f.family_name LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR f.family_address LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR f.family_phone LIKE CONCAT('%', #{params.keyword}, '%')) " +
            "</if>" +
            "</script>")
    int countWaterFeeBill(@Param("params") Map<String, Object> params);

    /**
     * 根据ID查询水费缴费详情（关联family表）
     */
    @Select("SELECT w.id, w.family_id, w.bill_year, w.bill_month, w.payment_status, " +
            "w.payment_date, w.remarks, w.create_time, w.update_time, w.create_by, w.update_by, " +
            "f.family_name AS familyName, f.family_address AS familyAddress, f.family_phone AS familyPhone, f.village " +
            "FROM water_fee_bill w " +
            "LEFT JOIN family f ON w.family_id = f.id " +
            "WHERE w.id = #{id} AND w.is_deleted = 0")
    Map<String, Object> selectWaterFeeBillById(@Param("id") Long id);

    /**
     * 检查是否已存在该家庭该月份的账单
     */
    @Select("SELECT COUNT(*) FROM water_fee_bill " +
            "WHERE family_id = #{familyId} AND bill_year = #{billYear} AND bill_month = #{billMonth} AND is_deleted = 0")
    int countByFamilyAndPeriod(@Param("familyId") Long familyId, 
                                @Param("billYear") Integer billYear, 
                                @Param("billMonth") Integer billMonth);

    /**
     * 插入水费缴费记录
     */
    @Insert("INSERT INTO water_fee_bill (family_id, bill_year, bill_month, payment_status, " +
            "payment_date, remarks, create_by) " +
            "VALUES (#{familyId}, #{billYear}, #{billMonth}, #{paymentStatus}, " +
            "#{paymentDate}, #{remarks}, #{createBy})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertWaterFeeBill(WaterFeeBill waterFeeBill);

    /**
     * 更新水费缴费记录
     */
    @Update("<script>" +
            "UPDATE water_fee_bill SET " +
            "<if test='paymentStatus != null'>payment_status = #{paymentStatus},</if>" +
            "<if test='paymentDate != null'>payment_date = #{paymentDate},</if>" +
            "<if test='remarks != null'>remarks = #{remarks},</if>" +
            "<if test='updateBy != null'>update_by = #{updateBy},</if>" +
            "update_time = NOW() " +
            "WHERE id = #{id} AND is_deleted = 0" +
            "</script>")
    int updateWaterFeeBill(@Param("id") Long id,
                           @Param("paymentStatus") String paymentStatus,
                           @Param("paymentDate") LocalDate paymentDate,
                           @Param("remarks") String remarks,
                           @Param("updateBy") String updateBy);

    /**
     * 逻辑删除水费缴费记录
     */
    @Update("UPDATE water_fee_bill SET is_deleted = 1 WHERE id = #{id}")
    int deleteWaterFeeBill(@Param("id") Long id);

    /**
     * 批量插入水费缴费记录
     */
    @Insert("<script>" +
            "INSERT INTO water_fee_bill (family_id, bill_year, bill_month, payment_status, create_by, village_id) " +
            "VALUES " +
            "<foreach collection='bills' item='bill' separator=','>" +
            "(#{bill.familyId}, #{bill.billYear}, #{bill.billMonth}, #{bill.paymentStatus}, #{bill.createBy}, #{bill.villageId})" +
            "</foreach>" +
            "</script>")
    int batchInsertWaterFeeBill(@Param("bills") List<WaterFeeBill> bills);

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
}

