package com.zzys.repository;

import com.zzys.entity.JobApplication;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface JobApplicationMapper {

    @Select("<script>" +
            "SELECT id, job_post_id, veteran_id, applicant_name, applicant_phone, applicant_email, applicant_age, " +
            "education, work_experience, skills, self_introduction, expected_salary, entry_time, application_reason, " +
            "service_type, service_years, military_skills, resume_url, status, review_comment, " +
            "create_time, update_time, create_by, update_by, deleted " +
            "FROM job_application " +
            "WHERE deleted = 0 " +
            "<if test='params.jobPostId != null'>" +
            "AND job_post_id = #{params.jobPostId} " +
            "</if>" +
            "<if test='params.veteranId != null'>" +
            "AND veteran_id = #{params.veteranId} " +
            "</if>" +
            "<if test='params.status != null and params.status != \"\" and params.status != \"all\"'>" +
            "AND status = #{params.status} " +
            "</if>" +
            "<if test='params.applicantName != null and params.applicantName != \"\"'>" +
            "AND applicant_name LIKE CONCAT('%', #{params.applicantName}, '%') " +
            "</if>" +
            "ORDER BY create_time DESC " +
            "LIMIT #{offset}, #{limit}" +
            "</script>")
    List<JobApplication> selectJobApplicationList(@Param("params") Map<String, Object> params,
                                                  @Param("offset") int offset,
                                                  @Param("limit") int limit);

    @Select("<script>" +
            "SELECT COUNT(*) FROM job_application " +
            "WHERE deleted = 0 " +
            "<if test='params.jobPostId != null'>" +
            "AND job_post_id = #{params.jobPostId} " +
            "</if>" +
            "<if test='params.veteranId != null'>" +
            "AND veteran_id = #{params.veteranId} " +
            "</if>" +
            "<if test='params.status != null and params.status != \"\" and params.status != \"all\"'>" +
            "AND status = #{params.status} " +
            "</if>" +
            "<if test='params.applicantName != null and params.applicantName != \"\"'>" +
            "AND applicant_name LIKE CONCAT('%', #{params.applicantName}, '%') " +
            "</if>" +
            "</script>")
    int countJobApplications(@Param("params") Map<String, Object> params);

    @Select("SELECT id, job_post_id, veteran_id, applicant_name, applicant_phone, applicant_email, applicant_age, " +
            "education, work_experience, skills, self_introduction, expected_salary, entry_time, application_reason, " +
            "service_type, service_years, military_skills, resume_url, status, review_comment, " +
            "create_time, update_time, create_by, update_by, deleted " +
            "FROM job_application WHERE id = #{id} AND deleted = 0")
    JobApplication selectJobApplicationById(@Param("id") Long id);

    @Insert("INSERT INTO job_application (job_post_id, veteran_id, applicant_name, applicant_phone, applicant_email, applicant_age, " +
            "education, work_experience, skills, self_introduction, expected_salary, entry_time, application_reason, " +
            "service_type, service_years, military_skills, resume_url, status, review_comment, " +
            "create_time, update_time, create_by, update_by, deleted) " +
            "VALUES (#{jobPostId}, #{veteranId}, #{applicantName}, #{applicantPhone}, #{applicantEmail}, #{applicantAge}, " +
            "#{education}, #{workExperience}, #{skills}, #{selfIntroduction}, #{expectedSalary}, #{entryTime}, #{applicationReason}, " +
            "#{serviceType}, #{serviceYears}, #{militarySkills}, #{resumeUrl}, #{status}, #{reviewComment}, " +
            "#{createTime}, #{updateTime}, #{createBy}, #{updateBy}, 0)")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertJobApplication(JobApplication jobApplication);

    @Update("UPDATE job_application SET " +
            "status = #{status}, review_comment = #{reviewComment}, " +
            "update_time = #{updateTime}, update_by = #{updateBy} " +
            "WHERE id = #{id} AND deleted = 0")
    int updateJobApplication(JobApplication jobApplication);

    @Update("UPDATE job_application SET deleted = 1, update_time = NOW() WHERE id = #{id}")
    int deleteJobApplication(@Param("id") Long id);

    @Select("SELECT " +
            "COUNT(*) as totalApplications, " +
            "SUM(CASE WHEN status = 'pending' THEN 1 ELSE 0 END) as pendingCount, " +
            "SUM(CASE WHEN status = 'accepted' THEN 1 ELSE 0 END) as acceptedCount, " +
            "SUM(CASE WHEN status = 'rejected' THEN 1 ELSE 0 END) as rejectedCount " +
            "FROM job_application WHERE deleted = 0")
    Map<String, Object> getApplicationStatistics();
}

