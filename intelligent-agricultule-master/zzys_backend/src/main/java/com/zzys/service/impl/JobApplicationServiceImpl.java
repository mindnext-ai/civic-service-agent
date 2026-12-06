package com.zzys.service.impl;

import com.zzys.entity.JobApplication;
import com.zzys.repository.JobApplicationMapper;
import com.zzys.service.JobApplicationService;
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
public class JobApplicationServiceImpl implements JobApplicationService {

    @Autowired
    private JobApplicationMapper jobApplicationMapper;

    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;

    @Override
    public Map<String, Object> getJobApplicationPage(int page, int pageSize, Map<String, Object> params) {
        int offset = (page - 1) * pageSize;
        List<JobApplication> records = jobApplicationMapper.selectJobApplicationList(params, offset, pageSize);
        int total = jobApplicationMapper.countJobApplications(params);

        Map<String, Object> result = new HashMap<>();
        result.put("list", records);
        result.put("total", total);
        result.put("current", page);
        result.put("size", pageSize);
        result.put("pages", (total + pageSize - 1) / pageSize);
        return result;
    }

    @Override
    public JobApplication getJobApplicationById(Long id) {
        return jobApplicationMapper.selectJobApplicationById(id);
    }

    @Override
    public boolean createJobApplication(JobApplication jobApplication) {
        jobApplication.setCreateTime(LocalDateTime.now());
        jobApplication.setUpdateTime(LocalDateTime.now());
        
        try {
            String username = getCurrentUserUtils.getCurrentUser().getUsername();
            jobApplication.setCreateBy(username);
            jobApplication.setUpdateBy(username);
        } catch (Exception e) {
            jobApplication.setCreateBy("system");
            jobApplication.setUpdateBy("system");
        }
        
        jobApplication.setDeleted(0);
        
        if (jobApplication.getStatus() == null || jobApplication.getStatus().isEmpty()) {
            jobApplication.setStatus("pending");
        }
        
        return jobApplicationMapper.insertJobApplication(jobApplication) > 0;
    }

    @Override
    public boolean updateJobApplication(JobApplication jobApplication) {
        jobApplication.setUpdateTime(LocalDateTime.now());
        
        try {
            String username = getCurrentUserUtils.getCurrentUser().getUsername();
            jobApplication.setUpdateBy(username);
        } catch (Exception e) {
            jobApplication.setUpdateBy("system");
        }
        
        return jobApplicationMapper.updateJobApplication(jobApplication) > 0;
    }

    @Override
    public boolean deleteJobApplication(Long id) {
        return jobApplicationMapper.deleteJobApplication(id) > 0;
    }

    @Override
    public Map<String, Object> getApplicationStatistics() {
        return jobApplicationMapper.getApplicationStatistics();
    }
}

