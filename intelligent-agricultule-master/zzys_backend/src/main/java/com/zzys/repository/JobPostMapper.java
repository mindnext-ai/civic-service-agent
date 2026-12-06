package com.zzys.repository;

import com.zzys.entity.JobPost;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface JobPostMapper {

    @Select("<script>" +
            "SELECT id, title, salary, job_type, experience, education, company, company_logo, industry, " +
            "company_size, location, description, responsibilities, requirements, benefits, " +
            "contact_person, contact_phone, contact_email, remarks, publish_date, status, " +
            "create_time, update_time, create_by, update_by, deleted " +
            "FROM job_post " +
            "WHERE deleted = 0 " +
            "<if test='params.keyword != null and params.keyword != \"\"'>" +
            "AND (title LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR company LIKE CONCAT('%', #{params.keyword}, '%')) " +
            "</if>" +
            "<if test='params.industry != null and params.industry != \"\" and params.industry != \"all\"'>" +
            "AND industry = #{params.industry} " +
            "</if>" +
            "<if test='params.jobType != null and params.jobType != \"\" and params.jobType != \"all\"'>" +
            "AND job_type = #{params.jobType} " +
            "</if>" +
            "<if test='params.salaryRange != null and params.salaryRange != \"\" and params.salaryRange != \"all\"'>" +
            "AND (salary LIKE CONCAT('%', #{params.salaryRange}, '%') " +
            "OR (SUBSTRING_INDEX(SUBSTRING_INDEX(salary, '-', 1), '元', 1) * 1 >= " +
            "CASE #{params.salaryRange} " +
            "WHEN '3000以下' THEN 0 " +
            "WHEN '3000-5000' THEN 3000 " +
            "WHEN '5000-8000' THEN 5000 " +
            "WHEN '8000-12000' THEN 8000 " +
            "WHEN '12000以上' THEN 12000 " +
            "ELSE 0 END " +
            "AND SUBSTRING_INDEX(SUBSTRING_INDEX(salary, '-', 1), '元', 1) * 1 &lt; " +
            "CASE #{params.salaryRange} " +
            "WHEN '3000以下' THEN 3000 " +
            "WHEN '3000-5000' THEN 5000 " +
            "WHEN '5000-8000' THEN 8000 " +
            "WHEN '8000-12000' THEN 12000 " +
            "WHEN '12000以上' THEN 999999 " +
            "ELSE 0 END)) " +
            "</if>" +
            "<if test='params.status != null and params.status != \"\" and params.status != \"all\"'>" +
            "AND status = #{params.status} " +
            "</if>" +
            "ORDER BY publish_date DESC, create_time DESC " +
            "LIMIT #{offset}, #{limit}" +
            "</script>")
    List<JobPost> selectJobPostList(@Param("params") Map<String, Object> params,
                                    @Param("offset") int offset,
                                    @Param("limit") int limit);

    @Select("<script>" +
            "SELECT COUNT(*) FROM job_post " +
            "WHERE deleted = 0 " +
            "<if test='params.keyword != null and params.keyword != \"\"'>" +
            "AND (title LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR company LIKE CONCAT('%', #{params.keyword}, '%')) " +
            "</if>" +
            "<if test='params.industry != null and params.industry != \"\" and params.industry != \"all\"'>" +
            "AND industry = #{params.industry} " +
            "</if>" +
            "<if test='params.jobType != null and params.jobType != \"\" and params.jobType != \"all\"'>" +
            "AND job_type = #{params.jobType} " +
            "</if>" +
            "<if test='params.salaryRange != null and params.salaryRange != \"\" and params.salaryRange != \"all\"'>" +
            "AND (salary LIKE CONCAT('%', #{params.salaryRange}, '%')) " +
            "</if>" +
            "<if test='params.status != null and params.status != \"\" and params.status != \"all\"'>" +
            "AND status = #{params.status} " +
            "</if>" +
            "</script>")
    int countJobPosts(@Param("params") Map<String, Object> params);

    @Select("SELECT id, title, salary, job_type, experience, education, company, company_logo, industry, " +
            "company_size, location, description, responsibilities, requirements, benefits, " +
            "contact_person, contact_phone, contact_email, remarks, publish_date, status, " +
            "create_time, update_time, create_by, update_by, deleted " +
            "FROM job_post WHERE id = #{id} AND deleted = 0")
    JobPost selectJobPostById(@Param("id") Long id);

    @Insert("INSERT INTO job_post (title, salary, job_type, experience, education, company, company_logo, industry, " +
            "company_size, location, description, responsibilities, requirements, benefits, " +
            "contact_person, contact_phone, contact_email, remarks, publish_date, status, " +
            "create_time, update_time, create_by, update_by, deleted) " +
            "VALUES (#{title}, #{salary}, #{jobType}, #{experience}, #{education}, #{company}, #{companyLogo}, #{industry}, " +
            "#{companySize}, #{location}, #{description}, #{responsibilities}, #{requirements}, #{benefits}, " +
            "#{contactPerson}, #{contactPhone}, #{contactEmail}, #{remarks}, #{publishDate}, #{status}, " +
            "#{createTime}, #{updateTime}, #{createBy}, #{updateBy}, 0)")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertJobPost(JobPost jobPost);

    @Update("UPDATE job_post SET " +
            "title = #{title}, salary = #{salary}, job_type = #{jobType}, experience = #{experience}, " +
            "education = #{education}, company = #{company}, company_logo = #{companyLogo}, industry = #{industry}, " +
            "company_size = #{companySize}, location = #{location}, description = #{description}, " +
            "responsibilities = #{responsibilities}, requirements = #{requirements}, benefits = #{benefits}, " +
            "contact_person = #{contactPerson}, contact_phone = #{contactPhone}, contact_email = #{contactEmail}, " +
            "remarks = #{remarks}, publish_date = #{publishDate}, status = #{status}, " +
            "update_time = #{updateTime}, update_by = #{updateBy} " +
            "WHERE id = #{id} AND deleted = 0")
    int updateJobPost(JobPost jobPost);

    @Update("UPDATE job_post SET deleted = 1, update_time = NOW() WHERE id = #{id}")
    int deleteJobPost(@Param("id") Long id);

    @Update("<script>" +
            "UPDATE job_post SET deleted = 1, update_time = NOW() " +
            "WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    int batchDeleteJobPosts(@Param("ids") List<Long> ids);

    @Select("SELECT " +
            "COUNT(*) as totalJobs, " +
            "SUM(CASE WHEN status = 'active' THEN 1 ELSE 0 END) as activeJobs, " +
            "COUNT(DISTINCT company) as companyCount " +
            "FROM job_post WHERE deleted = 0")
    Map<String, Object> getJobPostStatistics();

    @Select("SELECT " +
            "industry as name, " +
            "COUNT(*) as value, " +
            "ROUND(COUNT(*) * 100.0 / (SELECT COUNT(*) FROM job_post WHERE deleted = 0), 1) as percentage " +
            "FROM job_post " +
            "WHERE deleted = 0 AND industry IS NOT NULL " +
            "GROUP BY industry " +
            "ORDER BY COUNT(*) DESC")
    List<Map<String, Object>> getIndustryDistribution();

    @Select("SELECT " +
            "CASE " +
            "WHEN CAST(REPLACE(REPLACE(REPLACE(SUBSTRING_INDEX(salary, '-', 1), '元', ''), ',', ''), ' ', '') AS UNSIGNED) < 3000 THEN '3000以下' " +
            "WHEN CAST(REPLACE(REPLACE(REPLACE(SUBSTRING_INDEX(salary, '-', 1), '元', ''), ',', ''), ' ', '') AS UNSIGNED) BETWEEN 3000 AND 4999 THEN '3000-5000' " +
            "WHEN CAST(REPLACE(REPLACE(REPLACE(SUBSTRING_INDEX(salary, '-', 1), '元', ''), ',', ''), ' ', '') AS UNSIGNED) BETWEEN 5000 AND 7999 THEN '5000-8000' " +
            "WHEN CAST(REPLACE(REPLACE(REPLACE(SUBSTRING_INDEX(salary, '-', 1), '元', ''), ',', ''), ' ', '') AS UNSIGNED) BETWEEN 8000 AND 11999 THEN '8000-12000' " +
            "WHEN CAST(REPLACE(REPLACE(REPLACE(SUBSTRING_INDEX(salary, '-', 1), '元', ''), ',', ''), ' ', '') AS UNSIGNED) >= 12000 THEN '12000以上' " +
            "ELSE NULL " +
            "END as label, " +
            "COUNT(*) as value, " +
            "ROUND(COUNT(*) * 100.0 / NULLIF((SELECT COUNT(*) FROM job_post WHERE deleted = 0 AND salary IS NOT NULL AND salary != '' AND CAST(REPLACE(REPLACE(REPLACE(SUBSTRING_INDEX(salary, '-', 1), '元', ''), ',', ''), ' ', '') AS UNSIGNED) > 0), 0), 1) as percentage " +
            "FROM job_post " +
            "WHERE deleted = 0 AND salary IS NOT NULL AND salary != '' " +
            "AND CAST(REPLACE(REPLACE(REPLACE(SUBSTRING_INDEX(salary, '-', 1), '元', ''), ',', ''), ' ', '') AS UNSIGNED) > 0 " +
            "GROUP BY label " +
            "HAVING label IS NOT NULL " +
            "ORDER BY CASE label " +
            "WHEN '3000以下' THEN 1 " +
            "WHEN '3000-5000' THEN 2 " +
            "WHEN '5000-8000' THEN 3 " +
            "WHEN '8000-12000' THEN 4 " +
            "WHEN '12000以上' THEN 5 " +
            "END")
    List<Map<String, Object>> getSalaryDistribution();
}

