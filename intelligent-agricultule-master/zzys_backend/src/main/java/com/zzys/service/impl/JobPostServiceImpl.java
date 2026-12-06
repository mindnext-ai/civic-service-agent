package com.zzys.service.impl;

import com.zzys.entity.JobPost;
import com.zzys.repository.JobPostMapper;
import com.zzys.service.JobPostService;
import com.zzys.utils.GetCurrentUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class JobPostServiceImpl implements JobPostService {

    @Autowired
    private JobPostMapper jobPostMapper;

    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;

    @Override
    public Map<String, Object> getJobPostPage(int page, int pageSize, Map<String, Object> params) {
        int offset = (page - 1) * pageSize;
        List<JobPost> records = jobPostMapper.selectJobPostList(params, offset, pageSize);
        int total = jobPostMapper.countJobPosts(params);

        Map<String, Object> result = new HashMap<>();
        result.put("list", records);
        result.put("total", total);
        result.put("current", page);
        result.put("size", pageSize);
        result.put("pages", (total + pageSize - 1) / pageSize);
        return result;
    }

    @Override
    public JobPost getJobPostById(Long id) {
        return jobPostMapper.selectJobPostById(id);
    }

    @Override
    public boolean createJobPost(JobPost jobPost) {
        jobPost.setCreateTime(LocalDateTime.now());
        jobPost.setUpdateTime(LocalDateTime.now());
        
        try {
            String username = getCurrentUserUtils.getCurrentUser().getUsername();
            jobPost.setCreateBy(username);
            jobPost.setUpdateBy(username);
        } catch (Exception e) {
            jobPost.setCreateBy("system");
            jobPost.setUpdateBy("system");
        }
        
        jobPost.setDeleted(0);
        
        if (jobPost.getStatus() == null || jobPost.getStatus().isEmpty()) {
            jobPost.setStatus("active");
        }
        
        if (jobPost.getPublishDate() == null || jobPost.getPublishDate().isEmpty()) {
            jobPost.setPublishDate(LocalDateTime.now().toString().split("T")[0]);
        }
        
        return jobPostMapper.insertJobPost(jobPost) > 0;
    }

    @Override
    public boolean updateJobPost(JobPost jobPost) {
        jobPost.setUpdateTime(LocalDateTime.now());
        
        try {
            String username = getCurrentUserUtils.getCurrentUser().getUsername();
            jobPost.setUpdateBy(username);
        } catch (Exception e) {
            jobPost.setUpdateBy("system");
        }
        
        return jobPostMapper.updateJobPost(jobPost) > 0;
    }

    @Override
    public boolean deleteJobPost(Long id) {
        return jobPostMapper.deleteJobPost(id) > 0;
    }

    @Override
    public boolean batchDeleteJobPosts(List<Long> ids) {
        return jobPostMapper.batchDeleteJobPosts(ids) > 0;
    }

    @Override
    public Map<String, Object> getJobPostStatistics() {
        return jobPostMapper.getJobPostStatistics();
    }

    @Override
    public List<Map<String, Object>> getIndustryDistribution() {
        return jobPostMapper.getIndustryDistribution();
    }

    @Override
    public List<Map<String, Object>> getSalaryDistribution() {
        return jobPostMapper.getSalaryDistribution();
    }
}

