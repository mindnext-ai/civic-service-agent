package com.zzys.controller.villageManagement;

import com.zzys.entity.JobPost;
import com.zzys.service.JobPostService;
import com.zzys.common.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/village/job-posts")
@CrossOrigin(origins = "*")
public class JobPostController {

    @Autowired
    private JobPostService jobPostService;

    @GetMapping
    public ApiResponse<Map<String, Object>> getJobPostList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String industry,
            @RequestParam(required = false) String jobType,
            @RequestParam(required = false) String salaryRange,
            @RequestParam(required = false) String status) {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("keyword", keyword);
            params.put("industry", industry);
            params.put("jobType", jobType);
            params.put("salaryRange", salaryRange);
            params.put("status", status);

            Map<String, Object> result = jobPostService.getJobPostPage(page, pageSize, params);
            return ApiResponse.success(result);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询岗位列表失败: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ApiResponse<JobPost> getJobPostById(@PathVariable Long id) {
        try {
            JobPost jobPost = jobPostService.getJobPostById(id);
            if (jobPost != null) {
                return ApiResponse.success(jobPost);
            } else {
                return ApiResponse.error("未找到该岗位信息");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询岗位详情失败: " + e.getMessage());
        }
    }

    @PostMapping
    public ApiResponse<String> createJobPost(@RequestBody JobPost jobPost) {
        try {
            boolean success = jobPostService.createJobPost(jobPost);
            if (success) {
                return ApiResponse.success("创建成功");
            } else {
                return ApiResponse.error("创建失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("创建岗位失败: " + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ApiResponse<String> updateJobPost(@PathVariable Long id, @RequestBody JobPost jobPost) {
        try {
            jobPost.setId(id);
            boolean success = jobPostService.updateJobPost(jobPost);
            if (success) {
                return ApiResponse.success("更新成功");
            } else {
                return ApiResponse.error("更新失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("更新岗位信息失败: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteJobPost(@PathVariable Long id) {
        try {
            boolean success = jobPostService.deleteJobPost(id);
            if (success) {
                return ApiResponse.success("删除成功");
            } else {
                return ApiResponse.error("删除失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("删除岗位失败: " + e.getMessage());
        }
    }

    @PostMapping("/batch-delete")
    public ApiResponse<String> batchDeleteJobPosts(@RequestBody Map<String, List<Long>> request) {
        try {
            List<Long> ids = request.get("ids");
            boolean success = jobPostService.batchDeleteJobPosts(ids);
            if (success) {
                return ApiResponse.success("批量删除成功");
            } else {
                return ApiResponse.error("批量删除失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("批量删除岗位失败: " + e.getMessage());
        }
    }

    @GetMapping("/statistics")
    public ApiResponse<Map<String, Object>> getJobPostStatistics() {
        try {
            Map<String, Object> statistics = jobPostService.getJobPostStatistics();
            return ApiResponse.success(statistics);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("获取岗位统计信息失败: " + e.getMessage());
        }
    }

    @GetMapping("/industry-distribution")
    public ApiResponse<List<Map<String, Object>>> getIndustryDistribution() {
        try {
            List<Map<String, Object>> distribution = jobPostService.getIndustryDistribution();
            return ApiResponse.success(distribution);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("获取行业分布失败: " + e.getMessage());
        }
    }

    @GetMapping("/salary-distribution")
    public ApiResponse<List<Map<String, Object>>> getSalaryDistribution() {
        try {
            List<Map<String, Object>> distribution = jobPostService.getSalaryDistribution();
            return ApiResponse.success(distribution);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("获取薪资分布失败: " + e.getMessage());
        }
    }
}

