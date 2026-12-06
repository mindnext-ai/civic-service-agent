package com.zzys.controller.villageManagement;

import com.zzys.entity.JobApplication;
import com.zzys.service.JobApplicationService;
import com.zzys.common.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/village/job-applications")
@CrossOrigin(origins = "*")
public class JobApplicationController {

    @Autowired
    private JobApplicationService jobApplicationService;

    @GetMapping
    public ApiResponse<Map<String, Object>> getJobApplicationList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Long jobPostId,
            @RequestParam(required = false) Long veteranId,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String applicantName) {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("jobPostId", jobPostId);
            params.put("veteranId", veteranId);
            params.put("status", status);
            params.put("applicantName", applicantName);

            Map<String, Object> result = jobApplicationService.getJobApplicationPage(page, pageSize, params);
            return ApiResponse.success(result);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询申请列表失败: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ApiResponse<JobApplication> getJobApplicationById(@PathVariable Long id) {
        try {
            JobApplication application = jobApplicationService.getJobApplicationById(id);
            if (application != null) {
                return ApiResponse.success(application);
            } else {
                return ApiResponse.error("未找到该申请信息");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询申请详情失败: " + e.getMessage());
        }
    }

    @PostMapping
    public ApiResponse<String> createJobApplication(@RequestBody JobApplication jobApplication) {
        try {
            boolean success = jobApplicationService.createJobApplication(jobApplication);
            if (success) {
                return ApiResponse.success("申请提交成功");
            } else {
                return ApiResponse.error("申请提交失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("提交申请失败: " + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ApiResponse<String> updateJobApplication(@PathVariable Long id, @RequestBody JobApplication jobApplication) {
        try {
            jobApplication.setId(id);
            boolean success = jobApplicationService.updateJobApplication(jobApplication);
            if (success) {
                return ApiResponse.success("更新成功");
            } else {
                return ApiResponse.error("更新失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("更新申请信息失败: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteJobApplication(@PathVariable Long id) {
        try {
            boolean success = jobApplicationService.deleteJobApplication(id);
            if (success) {
                return ApiResponse.success("删除成功");
            } else {
                return ApiResponse.error("删除失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("删除申请失败: " + e.getMessage());
        }
    }

    @GetMapping("/statistics")
    public ApiResponse<Map<String, Object>> getApplicationStatistics() {
        try {
            Map<String, Object> statistics = jobApplicationService.getApplicationStatistics();
            return ApiResponse.success(statistics);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("获取申请统计信息失败: " + e.getMessage());
        }
    }
}

