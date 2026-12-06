package com.zzys.controller.villageManagement;

import com.zzys.entity.LeftBehindChild;
import com.zzys.service.LeftBehindChildService;
import com.zzys.common.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 留守儿童信息管理控制器
 */
@RestController
@RequestMapping("/left-behind-child")
@CrossOrigin(origins = "*")
public class LeftBehindChildController {

    @Autowired
    private LeftBehindChildService leftBehindChildService;

    /**
     * 分页查询留守儿童列表
     */
    @GetMapping
    public ApiResponse<Map<String, Object>> getLeftBehindChildList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String address,
            @RequestParam(required = false) String grade,
            @RequestParam(required = false) String attentionLevel,
            @RequestParam(required = false) Long villageId) {

        try {
            // 构建查询参数
            Map<String, Object> params = new HashMap<>();
            params.put("name", name);
            params.put("address", address);
            params.put("grade", grade);
            params.put("attentionLevel", attentionLevel);
            params.put("villageId", villageId);

            System.out.println("Controller接收到的参数:");
            System.out.println("name: " + name);
            System.out.println("address: " + address);
            System.out.println("grade: " + grade);
            System.out.println("attentionLevel: " + attentionLevel);

            Map<String, Object> result = leftBehindChildService.getLeftBehindChildPage(page, pageSize, params);
            return ApiResponse.success(result);
        } catch (Exception e) {
            System.err.println("查询留守儿童列表失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 根据ID获取留守儿童详情
     */
    @GetMapping("/{id}")
    public ApiResponse<LeftBehindChild> getLeftBehindChildById(@PathVariable Long id) {
        try {
            LeftBehindChild leftBehindChild = leftBehindChildService.getLeftBehindChildById(id);
            if (leftBehindChild != null) {
                return ApiResponse.success(leftBehindChild);
            } else {
                return ApiResponse.error("未找到该留守儿童信息");
            }
        } catch (Exception e) {
            System.err.println("查询留守儿童详情失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 创建留守儿童
     */
    @PostMapping
    public ApiResponse<String> createLeftBehindChild(@RequestBody LeftBehindChild leftBehindChild) {
        try {
            System.out.println("创建留守儿童请求: " + leftBehindChild);
            
            // 如果年龄为空但有出生日期，则计算年龄
            if (leftBehindChild.getAge() == null && leftBehindChild.getBirthdate() != null && !leftBehindChild.getBirthdate().isEmpty()) {
                int age = calculateAge(leftBehindChild.getBirthdate());
                leftBehindChild.setAge(age);
                System.out.println("根据出生日期计算年龄: " + age);
            }
            
            boolean success = leftBehindChildService.createLeftBehindChild(leftBehindChild);
            if (success) {
                return ApiResponse.success("创建成功");
            } else {
                return ApiResponse.error("创建失败");
            }
        } catch (Exception e) {
            System.err.println("创建留守儿童失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("创建失败: " + e.getMessage());
        }
    }

    /**
     * 更新留守儿童信息
     */
    @PutMapping("/{id}")
    public ApiResponse<String> updateLeftBehindChild(@PathVariable Long id, @RequestBody LeftBehindChild leftBehindChild) {
        try {
            System.out.println("更新留守儿童请求: " + leftBehindChild);
            
            leftBehindChild.setId(id);
            
            // 如果年龄为空但有出生日期，则计算年龄
            if (leftBehindChild.getAge() == null && leftBehindChild.getBirthdate() != null && !leftBehindChild.getBirthdate().isEmpty()) {
                int age = calculateAge(leftBehindChild.getBirthdate());
                leftBehindChild.setAge(age);
                System.out.println("根据出生日期计算年龄: " + age);
            }
            
            boolean success = leftBehindChildService.updateLeftBehindChild(leftBehindChild);
            if (success) {
                return ApiResponse.success("更新成功");
            } else {
                return ApiResponse.error("更新失败");
            }
        } catch (Exception e) {
            System.err.println("更新留守儿童失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("更新失败: " + e.getMessage());
        }
    }

    /**
     * 删除留守儿童
     */
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteLeftBehindChild(@PathVariable Long id) {
        try {
            System.out.println("删除留守儿童请求: " + id);
            
            boolean success = leftBehindChildService.deleteLeftBehindChild(id);
            if (success) {
                return ApiResponse.success("删除成功");
            } else {
                return ApiResponse.error("删除失败");
            }
        } catch (Exception e) {
            System.err.println("删除留守儿童失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("删除失败: " + e.getMessage());
        }
    }

    /**
     * 批量删除留守儿童
     */
    @PostMapping("/batch-delete")
    public ApiResponse<String> batchDeleteLeftBehindChild(@RequestBody Map<String, List<Long>> request) {
        try {
            List<Long> ids = request.get("ids");
            System.out.println("批量删除留守儿童请求: " + ids);
            
            boolean success = leftBehindChildService.batchDeleteLeftBehindChild(ids);
            if (success) {
                return ApiResponse.success("批量删除成功");
            } else {
                return ApiResponse.error("批量删除失败");
            }
        } catch (Exception e) {
            System.err.println("批量删除留守儿童失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("批量删除失败: " + e.getMessage());
        }
    }

    /**
     * 获取留守儿童统计信息
     */
    @GetMapping("/statistics")
    public ApiResponse<Map<String, Object>> getLeftBehindChildStatistics(@RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> statistics = leftBehindChildService.getLeftBehindChildStatistics(villageId);
            return ApiResponse.success(statistics);
        } catch (Exception e) {
            System.err.println("获取统计信息失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("获取统计信息失败: " + e.getMessage());
        }
    }

    /**
     * 获取年龄分布统计
     */
    @GetMapping("/age-distribution")
    public ApiResponse<List<Map<String, Object>>> getAgeDistribution(@RequestParam(required = false) Long villageId) {
        try {
            List<Map<String, Object>> distribution = leftBehindChildService.getAgeDistribution(villageId);
            return ApiResponse.success(distribution);
        } catch (Exception e) {
            System.err.println("获取年龄分布失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("获取年龄分布失败: " + e.getMessage());
        }
    }

    /**
     * 获取年级分布统计
     */
    @GetMapping("/grade-distribution")
    public ApiResponse<List<Map<String, Object>>> getGradeDistribution(@RequestParam(required = false) Long villageId) {
        try {
            List<Map<String, Object>> distribution = leftBehindChildService.getGradeDistribution(villageId);
            return ApiResponse.success(distribution);
        } catch (Exception e) {
            System.err.println("获取年级分布失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("获取年级分布失败: " + e.getMessage());
        }
    }

    /**
     * 根据出生日期计算年龄
     */
    private int calculateAge(String birthdate) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate birth = LocalDate.parse(birthdate, formatter);
            LocalDate now = LocalDate.now();
            return (int) ChronoUnit.YEARS.between(birth, now);
        } catch (Exception e) {
            System.err.println("计算年龄失败: " + e.getMessage());
            return 0;
        }
    }
}
