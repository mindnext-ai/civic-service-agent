package com.zzys.repository;

import com.zzys.entity.Enterprise;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface EnterpriseMapper {

    @Select({
            "<script>",
            "SELECT id, enterprise_code, name, legal_person, phone, industry, registered_capital, employee_count, address, register_date, status, annual_revenue, business_license, tax_number, organization_code, credit_code, business_scope, is_high_tech, image_url, remarks, village_id, created_by, created_time, updated_by, updated_time, is_deleted, version ",
            "FROM enterprise WHERE is_deleted = 0 ",
            "<if test='params.villageId != null'> AND village_id = #{params.villageId} </if>",
            "<if test='params.name != null and params.name != \"\"'> AND name LIKE CONCAT('%', #{params.name}, '%') </if>",
            "<if test='params.legalPerson != null and params.legalPerson != \"\"'> AND legal_person LIKE CONCAT('%', #{params.legalPerson}, '%') </if>",
            "<if test='params.industry != null and params.industry != \"\"'> AND industry = #{params.industry} </if>",
            "<if test='params.status != null and params.status != \"\"'> AND status = #{params.status} </if>",
            "ORDER BY created_time DESC ",
            "LIMIT #{offset}, #{limit}",
            "</script>"
    })
    List<Enterprise> selectPage(@Param("offset") int offset, @Param("limit") int limit, @Param("params") Map<String, Object> params);

    @Select({
            "<script>SELECT COUNT(1) FROM enterprise WHERE is_deleted = 0 ",
            "<if test='params.villageId != null'> AND village_id = #{params.villageId} </if>",
            "<if test='params.name != null and params.name != \"\"'> AND name LIKE CONCAT('%', #{params.name}, '%') </if>",
            "<if test='params.legalPerson != null and params.legalPerson != \"\"'> AND legal_person LIKE CONCAT('%', #{params.legalPerson}, '%') </if>",
            "<if test='params.industry != null and params.industry != \"\"'> AND industry = #{params.industry} </if>",
            "<if test='params.status != null and params.status != \"\"'> AND status = #{params.status} </if>",
            "</script>"
    })
    int count(@Param("params") Map<String, Object> params);

    @Select("SELECT * FROM enterprise WHERE id = #{id} AND is_deleted = 0")
    Enterprise selectById(@Param("id") Long id);

    @Insert("INSERT INTO enterprise (enterprise_code, name, legal_person, phone, industry, registered_capital, employee_count, address, register_date, status, annual_revenue, business_license, tax_number, organization_code, credit_code, business_scope, is_high_tech, image_url, remarks, village_id, created_by, created_time, updated_by, updated_time, is_deleted, version) " +
            "VALUES (#{enterpriseCode}, #{name}, #{legalPerson}, #{phone}, #{industry}, #{registeredCapital}, #{employeeCount}, #{address}, #{registerDate}, #{status}, #{annualRevenue}, #{businessLicense}, #{taxNumber}, #{organizationCode}, #{creditCode}, #{businessScope}, #{isHighTech}, #{imageUrl}, #{remarks}, #{villageId}, #{createdBy}, NOW(), #{updatedBy}, NOW(), 0, 0)")
    int insert(Enterprise enterprise);

    @Update("UPDATE enterprise SET enterprise_code=#{enterpriseCode}, name=#{name}, legal_person=#{legalPerson}, phone=#{phone}, industry=#{industry}, registered_capital=#{registeredCapital}, employee_count=#{employeeCount}, address=#{address}, register_date=#{registerDate}, status=#{status}, annual_revenue=#{annualRevenue}, business_license=#{businessLicense}, tax_number=#{taxNumber}, organization_code=#{organizationCode}, credit_code=#{creditCode}, business_scope=#{businessScope}, is_high_tech=#{isHighTech}, image_url=#{imageUrl}, remarks=#{remarks}, village_id=#{villageId}, updated_by=#{updatedBy}, updated_time=NOW() WHERE id=#{id} AND is_deleted = 0")
    int update(Enterprise enterprise);

    @Update("UPDATE enterprise SET is_deleted = 1, updated_time = NOW() WHERE id = #{id}")
    int logicalDelete(@Param("id") Long id);

    @Update({
            "<script>",
            "UPDATE enterprise SET is_deleted = 1, updated_time = NOW() WHERE id IN",
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach>",
            "</script>"
    })
    int batchLogicalDelete(@Param("ids") List<Long> ids);

    @Select("<script>" +
            "SELECT COUNT(1) totalCount, IFNULL(SUM(employee_count),0) totalEmployees, " +
            "IFNULL(SUM(annual_revenue),0) totalRevenue, " +
            "SUM(CASE WHEN is_high_tech = 1 THEN 1 ELSE 0 END) highTechCount " +
            "FROM enterprise WHERE is_deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "</script>")
    Map<String, Object> baseStats(@Param("villageId") Long villageId);

    @Select("<script>" +
            "SELECT industry as k, COUNT(1) as v FROM enterprise WHERE is_deleted=0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "GROUP BY industry" +
            "</script>")
    List<Map<String, Object>> industryStats(@Param("villageId") Long villageId);

    @Select("<script>" +
            "SELECT status as k, COUNT(1) as v FROM enterprise WHERE is_deleted=0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "GROUP BY status" +
            "</script>")
    List<Map<String, Object>> statusStats(@Param("villageId") Long villageId);
}
