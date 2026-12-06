package com.zzys.service;

import com.zzys.entity.JobApplication;
import java.util.List;
import java.util.Map;

public interface JobApplicationService {
    Map<String, Object> getJobApplicationPage(int page, int pageSize, Map<String, Object> params);
    JobApplication getJobApplicationById(Long id);
    boolean createJobApplication(JobApplication jobApplication);
    boolean updateJobApplication(JobApplication jobApplication);
    boolean deleteJobApplication(Long id);
    Map<String, Object> getApplicationStatistics();
}

