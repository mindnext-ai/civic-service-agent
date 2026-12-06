package com.zzys.repository;

import com.zzys.entity.SanitaryFeeBill;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 卫生费缴费Mapper接口
 */
@Mapper
public interface SanitaryFeeBillMapper {

    /**
     * 分页查询卫生费缴费列表（关联family表）
     */
    @Select("<script>" +
            "SELECT s.id, s.family_id, s.bill_year, " +
            "s.payment_status, s.payment_date, s.remarks, s.create_time, s.update_time, s.create_by, s.update_by, " +
            "f.family_name AS familyName, f.family_address AS familyAddress, f.family_phone AS familyPhone, " +
            "f.village " +
            "FROM sanitary_fee_bill s " +
            "LEFT JOIN family f ON s.family_id = f.id " +
            "WHERE s.is_deleted = 0 " +
            "<if test='params.billYear != null'>" +
            "AND s.bill_year = #{params.billYear} " +
            "</if>" +
            "<if test='params.paymentStatus != null and params.paymentStatus != \"\"'>" +
            "AND s.payment_status = #{params.paymentStatus} " +
            "</if>" +
            "<if test='params.keyword != null and params.keyword != \"\"'>" +
            "AND (f.family_name LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR f.family_address LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR f.family_phone LIKE CONCAT('%', #{params.keyword}, '%')) " +
            "</if>" +
            "ORDER BY f.family_name ASC, s.family_id ASC " +
            "LIMIT #{offset}, #{limit}" +
            "</script>")
    List<Map<String, Object>> selectSanitaryFeeBillList(@Param("params") Map<String, Object> params,
                                                         @Param("offset") int offset,
                                                         @Param("limit") int limit);

    /**
     * 查询卫生费缴费总数
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM sanitary_fee_bill s " +
            "LEFT JOIN family f ON s.family_id = f.id " +
            "WHERE s.is_deleted = 0 " +
            "<if test='params.billYear != null'>" +
            "AND s.bill_year = #{params.billYear} " +
            "</if>" +
            "<if test='params.paymentStatus != null and params.paymentStatus != \"\"'>" +
            "AND s.payment_status = #{params.paymentStatus} " +
            "</if>" +
            "<if test='params.keyword != null and params.keyword != \"\"'>" +
            "AND (f.family_name LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR f.family_address LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR f.family_phone LIKE CONCAT('%', #{params.keyword}, '%')) " +
            "</if>" +
            "</script>")
    int countSanitaryFeeBill(@Param("params") Map<String, Object> params);

    /**
     * 根据ID查询卫生费缴费详情（关联family表）
     */
    @Select("SELECT s.id, s.family_id, s.bill_year, " +
            "s.payment_status, s.payment_date, s.remarks, s.create_time, s.update_time, s.create_by, s.update_by, " +
            "f.family_name AS familyName, f.family_address AS familyAddress, f.family_phone AS familyPhone, " +
            "f.village " +
            "FROM sanitary_fee_bill s " +
            "LEFT JOIN family f ON s.family_id = f.id " +
            "WHERE s.id = #{id} AND s.is_deleted = 0")
    Map<String, Object> selectSanitaryFeeBillById(@Param("id") Long id);

    /**
     * 检查是否已存在该家庭该年份的账单
     */
    @Select("SELECT COUNT(*) FROM sanitary_fee_bill " +
            "WHERE family_id = #{familyId} AND bill_year = #{billYear} AND is_deleted = 0")
    int countByFamilyAndYear(@Param("familyId") Long familyId,
                             @Param("billYear") Integer billYear);

    /**
     * 插入卫生费缴费记录
     */
    @Insert("INSERT INTO sanitary_fee_bill (family_id, bill_year, " +
            "payment_status, payment_date, remarks, create_by) " +
            "VALUES (#{familyId}, #{billYear}, " +
            "#{paymentStatus}, #{paymentDate}, #{remarks}, #{createBy})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertSanitaryFeeBill(SanitaryFeeBill sanitaryFeeBill);

    /**
     * 更新卫生费缴费记录
     */
    @Update("<script>" +
            "UPDATE sanitary_fee_bill SET " +
            "<if test='paymentStatus != null'>payment_status = #{paymentStatus},</if>" +
            "<if test='paymentDate != null'>payment_date = #{paymentDate},</if>" +
            "<if test='remarks != null'>remarks = #{remarks},</if>" +
            "<if test='updateBy != null'>update_by = #{updateBy},</if>" +
            "update_time = NOW() " +
            "WHERE id = #{id} AND is_deleted = 0" +
            "</script>")
    int updateSanitaryFeeBill(@Param("id") Long id,
                              @Param("paymentStatus") String paymentStatus,
                              @Param("paymentDate") LocalDate paymentDate,
                              @Param("remarks") String remarks,
                              @Param("updateBy") String updateBy);

    /**
     * 逻辑删除卫生费缴费记录
     */
    @Update("UPDATE sanitary_fee_bill SET is_deleted = 1 WHERE id = #{id}")
    int deleteSanitaryFeeBill(@Param("id") Long id);

    /**
     * 批量插入卫生费缴费记录
     */
    @Insert("<script>" +
            "INSERT INTO sanitary_fee_bill (family_id, bill_year, payment_status, create_by, village_id) " +
            "VALUES " +
            "<foreach collection='bills' item='bill' separator=','>" +
            "(#{bill.familyId}, #{bill.billYear}, #{bill.paymentStatus}, #{bill.createBy}, #{bill.villageId})" +
            "</foreach>" +
            "</script>")
    int batchInsertSanitaryFeeBill(@Param("bills") List<SanitaryFeeBill> bills);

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
            "COUNT(DISTINCT s.family_id) AS totalHouseholds, " +
            "SUM(CASE WHEN s.payment_status = '已缴费' THEN 1 ELSE 0 END) AS paidHouseholds " +
            "FROM sanitary_fee_bill s " +
            "LEFT JOIN family f ON s.family_id = f.id " +
            "WHERE s.is_deleted = 0 " +
            "<if test='params.billYear != null'>" +
            "AND s.bill_year = #{params.billYear} " +
            "</if>" +
            "</script>")
    Map<String, Object> getPaymentStatistics(@Param("params") Map<String, Object> params);
}

