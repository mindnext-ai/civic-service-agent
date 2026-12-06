package com.zzys.service;

import com.zzys.entity.JobPost;
import java.util.List;
import java.util.Map;

public interface JobPostService {
    Map<String, Object> getJobPostPage(int page, int pageSize, Map<String, Object> params);
    JobPost getJobPostById(Long id);
    boolean createJobPost(JobPost jobPost);
    boolean updateJobPost(JobPost jobPost);
    boolean deleteJobPost(Long id);
    boolean batchDeleteJobPosts(List<Long> ids);
    Map<String, Object> getJobPostStatistics();
    List<Map<String, Object>> getIndustryDistribution();
    List<Map<String, Object>> getSalaryDistribution();
}

