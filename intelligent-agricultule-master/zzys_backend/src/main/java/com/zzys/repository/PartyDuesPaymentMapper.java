package com.zzys.repository;

import com.zzys.entity.PartyDuesPayment;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface PartyDuesPaymentMapper {

    @Select("<script>" +
            "SELECT id, member_id, member_name, member_type, id_card, branch, " +
            "payment_date, amount, payment_method, start_period, end_period, period, " +
            "collector, receipt_no, remarks, " +
            "create_time, update_time, create_by, update_by, deleted " +
            "FROM party_dues_payment " +
            "WHERE deleted = 0 " +
            "<if test='params.keyword != null and params.keyword != \"\"'>" +
            "AND (member_name LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR id_card LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR receipt_no LIKE CONCAT('%', #{params.keyword}, '%')) " +
            "</if>" +
            "<if test='params.memberId != null'>" +
            "AND member_id = #{params.memberId} " +
            "</if>" +
            "<if test='params.startDate != null and params.startDate != \"\"'>" +
            "AND payment_date >= #{params.startDate} " +
            "</if>" +
            "<if test='params.endDate != null and params.endDate != \"\"'>" +
            "AND payment_date &lt;= #{params.endDate} " +
            "</if>" +
            "<if test='params.paymentMethod != null and params.paymentMethod != \"\" and params.paymentMethod != \"all\"'>" +
            "AND payment_method = #{params.paymentMethod} " +
            "</if>" +
            "<if test='params.sortField != null and params.sortField != \"\"'>" +
            "ORDER BY " +
            "<choose>" +
            "<when test='params.sortField == \"memberName\"'>member_name</when>" +
            "<when test='params.sortField == \"paymentDate\"'>payment_date</when>" +
            "<when test='params.sortField == \"amount\"'>amount</when>" +
            "<otherwise>payment_date</otherwise>" +
            "</choose>" +
            "<if test='params.sortOrder != null and params.sortOrder == \"asc\"'> ASC</if>" +
            "<if test='params.sortOrder != null and params.sortOrder == \"desc\"'> DESC</if>" +
            "</if>" +
            "<if test='params.sortField == null or params.sortField == \"\"'>" +
            "ORDER BY payment_date DESC, create_time DESC " +
            "</if>" +
            "LIMIT #{offset}, #{limit}" +
            "</script>")
    List<PartyDuesPayment> selectDuesPaymentList(@Param("params") Map<String, Object> params,
                                                  @Param("offset") int offset,
                                                  @Param("limit") int limit);

    @Select("<script>" +
            "SELECT COUNT(*) FROM party_dues_payment " +
            "WHERE deleted = 0 " +
            "<if test='params.keyword != null and params.keyword != \"\"'>" +
            "AND (member_name LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR id_card LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR receipt_no LIKE CONCAT('%', #{params.keyword}, '%')) " +
            "</if>" +
            "<if test='params.memberId != null'>" +
            "AND member_id = #{params.memberId} " +
            "</if>" +
            "<if test='params.startDate != null and params.startDate != \"\"'>" +
            "AND payment_date >= #{params.startDate} " +
            "</if>" +
            "<if test='params.endDate != null and params.endDate != \"\"'>" +
            "AND payment_date &lt;= #{params.endDate} " +
            "</if>" +
            "<if test='params.paymentMethod != null and params.paymentMethod != \"\" and params.paymentMethod != \"all\"'>" +
            "AND payment_method = #{params.paymentMethod} " +
            "</if>" +
            "</script>")
    int countDuesPayments(@Param("params") Map<String, Object> params);

    @Select("SELECT id, member_id, member_name, member_type, id_card, branch, " +
            "payment_date, amount, payment_method, start_period, end_period, period, " +
            "collector, receipt_no, remarks, " +
            "create_time, update_time, create_by, update_by, deleted " +
            "FROM party_dues_payment WHERE id = #{id} AND deleted = 0")
    PartyDuesPayment selectDuesPaymentById(@Param("id") Long id);

    @Select("SELECT id, member_id, member_name, member_type, id_card, branch, " +
            "payment_date, amount, payment_method, start_period, end_period, period, " +
            "collector, receipt_no, remarks, " +
            "create_time, update_time, create_by, update_by, deleted " +
            "FROM party_dues_payment " +
            "WHERE member_id = #{memberId} AND deleted = 0 " +
            "ORDER BY payment_date DESC, create_time DESC")
    List<PartyDuesPayment> selectDuesPaymentsByMemberId(@Param("memberId") Long memberId);

    @Insert("INSERT INTO party_dues_payment (member_id, member_name, member_type, id_card, branch, " +
            "payment_date, amount, payment_method, start_period, end_period, period, " +
            "collector, receipt_no, remarks, " +
            "create_time, update_time, create_by, update_by, deleted) " +
            "VALUES (#{memberId}, #{memberName}, #{memberType}, #{idCard}, #{branch}, " +
            "#{paymentDate}, #{amount}, #{paymentMethod}, #{startPeriod}, #{endPeriod}, #{period}, " +
            "#{collector}, #{receiptNo}, #{remarks}, " +
            "#{createTime}, #{updateTime}, #{createBy}, #{updateBy}, 0)")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertDuesPayment(PartyDuesPayment payment);

    @Update("UPDATE party_dues_payment SET " +
            "member_id = #{memberId}, member_name = #{memberName}, member_type = #{memberType}, " +
            "id_card = #{idCard}, branch = #{branch}, " +
            "payment_date = #{paymentDate}, amount = #{amount}, payment_method = #{paymentMethod}, " +
            "start_period = #{startPeriod}, end_period = #{endPeriod}, period = #{period}, " +
            "collector = #{collector}, receipt_no = #{receiptNo}, remarks = #{remarks}, " +
            "update_time = #{updateTime}, update_by = #{updateBy} " +
            "WHERE id = #{id} AND deleted = 0")
    int updateDuesPayment(PartyDuesPayment payment);

    @Update("UPDATE party_dues_payment SET deleted = 1, update_time = NOW() WHERE id = #{id}")
    int deleteDuesPayment(@Param("id") Long id);

    @Select("SELECT " +
            "SUM(amount) as totalAmount, " +
            "COUNT(DISTINCT member_id) as totalMembers, " +
            "AVG(amount) as avgAmount, " +
            "SUM(CASE WHEN YEAR(payment_date) = YEAR(CURDATE()) THEN amount ELSE 0 END) as thisYearAmount, " +
            "COUNT(DISTINCT CASE WHEN YEAR(payment_date) = YEAR(CURDATE()) THEN member_id ELSE NULL END) as thisYearMembers, " +
            "(SELECT COUNT(*) FROM party_member WHERE deleted = 0) as allPartyMembers " +
            "FROM party_dues_payment WHERE deleted = 0")
    Map<String, Object> getDuesPaymentStatistics();
    
    /**
     * 获取党员缴费状态统计
     * 返回：已缴费人数、待缴人数、逾期人数
     */
    @Select("<script><![CDATA[" +
            "SELECT " +
            "SUM(CASE " +
            "  WHEN latest.end_period IS NOT NULL " +
            "  AND PERIOD_DIFF(DATE_FORMAT(CURDATE(), '%Y%m'), REPLACE(latest.end_period, '-', '')) <= 0 " +
            "  THEN 1 " +
            "  ELSE 0 " +
            "END) as paidMembers, " +
            "SUM(CASE " +
            "  WHEN latest.end_period IS NOT NULL " +
            "  AND PERIOD_DIFF(DATE_FORMAT(CURDATE(), '%Y%m'), REPLACE(latest.end_period, '-', '')) BETWEEN 1 AND 2 " +
            "  THEN 1 " +
            "  WHEN latest.member_id IS NULL " +
            "  THEN 1 " +
            "  ELSE 0 " +
            "END) as unpaidMembers, " +
            "SUM(CASE " +
            "  WHEN latest.end_period IS NOT NULL " +
            "  AND PERIOD_DIFF(DATE_FORMAT(CURDATE(), '%Y%m'), REPLACE(latest.end_period, '-', '')) > 2 " +
            "  THEN 1 " +
            "  ELSE 0 " +
            "END) as overdueMembers " +
            "FROM party_member pm " +
            "LEFT JOIN ( " +
            "  SELECT p1.member_id, p1.end_period " +
            "  FROM party_dues_payment p1 " +
            "  INNER JOIN ( " +
            "    SELECT member_id, MAX(payment_date) as max_date, MAX(id) as max_id " +
            "    FROM party_dues_payment " +
            "    WHERE deleted = 0 " +
            "    GROUP BY member_id " +
            "  ) latest_idx ON p1.member_id = latest_idx.member_id " +
            "  AND p1.payment_date = latest_idx.max_date " +
            "  AND p1.id = ( " +
            "    SELECT MAX(id) " +
            "    FROM party_dues_payment p2 " +
            "    WHERE p2.member_id = p1.member_id " +
            "    AND p2.payment_date = latest_idx.max_date " +
            "    AND p2.deleted = 0 " +
            "  ) " +
            "  WHERE p1.deleted = 0 " +
            ") latest ON pm.id = latest.member_id " +
            "WHERE pm.deleted = 0" +
            "]]></script>")
    Map<String, Object> getMemberDuesStatusStatistics();

    @Select("SELECT " +
            "DATE_FORMAT(payment_date, '%Y-%m') as month, " +
            "SUM(amount) as amount, " +
            "COUNT(DISTINCT member_id) as count " +
            "FROM party_dues_payment " +
            "WHERE deleted = 0 " +
            "AND YEAR(payment_date) = #{year} " +
            "GROUP BY DATE_FORMAT(payment_date, '%Y-%m') " +
            "ORDER BY month")
    List<Map<String, Object>> getMonthlyPaymentTrend(@Param("year") int year);
}

