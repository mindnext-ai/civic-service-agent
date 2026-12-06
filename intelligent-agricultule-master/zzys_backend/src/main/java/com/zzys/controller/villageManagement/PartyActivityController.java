package com.zzys.controller.villageManagement;

import com.zzys.entity.PartyActivity;
import com.zzys.entity.PartyActivityAttendance;
import com.zzys.service.PartyActivityService;
import com.zzys.service.PartyActivityAttendanceService;
import com.zzys.common.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 党员组织活动管理控制器
 */
@RestController
@RequestMapping("/village/party-activities")
@CrossOrigin(origins = "*")
public class PartyActivityController {

    @Autowired
    private PartyActivityService partyActivityService;

    @Autowired
    private PartyActivityAttendanceService attendanceService;

    /**
     * 分页查询活动列表
     */
    @GetMapping
    public ApiResponse<Map<String, Object>> getPartyActivityList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {

        try {
            Map<String, Object> params = new HashMap<>();
            params.put("keyword", keyword);
            params.put("category", category);
            params.put("status", status);
            params.put("location", location);
            params.put("startDate", startDate);
            params.put("endDate", endDate);

            Map<String, Object> result = partyActivityService.getPartyActivityPage(page, pageSize, params);
            return ApiResponse.success(result);
        } catch (Exception e) {
            System.err.println("查询活动列表失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 根据ID获取活动详情
     */
    @GetMapping("/{id}")
    public ApiResponse<PartyActivity> getPartyActivityById(@PathVariable Long id) {
        try {
            PartyActivity activity = partyActivityService.getPartyActivityById(id);
            if (activity != null) {
                return ApiResponse.success(activity);
            } else {
                return ApiResponse.error("未找到该活动信息");
            }
        } catch (Exception e) {
            System.err.println("查询活动详情失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 创建活动
     */
    @PostMapping
    public ApiResponse<String> createPartyActivity(@RequestBody PartyActivity activity) {
        try {
            boolean result = partyActivityService.createPartyActivity(activity);
            if (result) {
                return ApiResponse.success("创建成功");
            } else {
                return ApiResponse.error("创建失败");
            }
        } catch (Exception e) {
            System.err.println("创建活动失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("创建失败: " + e.getMessage());
        }
    }

    /**
     * 更新活动信息
     */
    @PutMapping("/{id}")
    public ApiResponse<String> updatePartyActivity(@PathVariable Long id, @RequestBody PartyActivity activity) {
        try {
            activity.setId(id);
            boolean result = partyActivityService.updatePartyActivity(activity);
            if (result) {
                return ApiResponse.success("更新成功");
            } else {
                return ApiResponse.error("更新失败");
            }
        } catch (Exception e) {
            System.err.println("更新活动失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("更新失败: " + e.getMessage());
        }
    }

    /**
     * 删除活动
     */
    @DeleteMapping("/{id}")
    public ApiResponse<String> deletePartyActivity(@PathVariable Long id) {
        try {
            boolean result = partyActivityService.deletePartyActivity(id);
            if (result) {
                return ApiResponse.success("删除成功");
            } else {
                return ApiResponse.error("删除失败");
            }
        } catch (Exception e) {
            System.err.println("删除活动失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("删除失败: " + e.getMessage());
        }
    }

    /**
     * 获取活动统计信息
     */
    @GetMapping("/statistics")
    public ApiResponse<Map<String, Object>> getStatistics() {
        try {
            Map<String, Object> statistics = partyActivityService.getPartyActivityStatistics();
            return ApiResponse.success(statistics);
        } catch (Exception e) {
            System.err.println("获取统计信息失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("获取统计信息失败: " + e.getMessage());
        }
    }

    /**
     * 根据活动ID获取考勤列表
     */
    @GetMapping("/{activityId}/attendance")
    public ApiResponse<List<PartyActivityAttendance>> getAttendanceList(@PathVariable Long activityId) {
        try {
            List<PartyActivityAttendance> list = attendanceService.getAttendanceListByActivityId(activityId);
            return ApiResponse.success(list);
        } catch (Exception e) {
            System.err.println("获取考勤列表失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("获取考勤列表失败: " + e.getMessage());
        }
    }

    /**
     * 批量保存考勤记录
     */
    @PostMapping("/{activityId}/attendance")
    public ApiResponse<String> saveAttendance(@PathVariable Long activityId, @RequestBody List<PartyActivityAttendance> attendanceList) {
        try {
            boolean result = attendanceService.batchSaveAttendance(activityId, attendanceList);
            if (result) {
                return ApiResponse.success("保存成功");
            } else {
                return ApiResponse.error("保存失败");
            }
        } catch (Exception e) {
            System.err.println("保存考勤记录失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("保存失败: " + e.getMessage());
        }
    }

    /**
     * 获取考勤统计信息
     */
    @GetMapping("/{activityId}/attendance/statistics")
    public ApiResponse<Map<String, Object>> getAttendanceStatistics(@PathVariable Long activityId) {
        try {
            Map<String, Object> statistics = attendanceService.getAttendanceStatistics(activityId);
            return ApiResponse.success(statistics);
        } catch (Exception e) {
            System.err.println("获取考勤统计失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("获取考勤统计失败: " + e.getMessage());
        }
    }
}

