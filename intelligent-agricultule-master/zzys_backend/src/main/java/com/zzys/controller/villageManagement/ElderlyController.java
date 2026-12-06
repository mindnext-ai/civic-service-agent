package com.zzys.controller.villageManagement;

import com.zzys.entity.Elderly;
import com.zzys.service.ElderlyService;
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
 * 孤寡老人信息管理控制器
 */
@RestController
@RequestMapping("/elderly")
@CrossOrigin(origins = "*")
public class ElderlyController {

    @Autowired
    private ElderlyService elderlyService;

    /**
     * 分页查询孤寡老人列表
     */
    @GetMapping
    public ApiResponse<Map<String, Object>> getElderlyList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String address,
            @RequestParam(required = false) String ageGroup,
            @RequestParam(required = false) String selfCare,
            @RequestParam(required = false) String attentionLevel,
            @RequestParam(required = false) Long villageId) {

        try {
            // 构建查询参数
            Map<String, Object> params = new HashMap<>();
            params.put("name", name);
            params.put("address", address);
            params.put("ageGroup", ageGroup);
            params.put("selfCare", selfCare);
            params.put("attentionLevel", attentionLevel);
            params.put("villageId", villageId);

            System.out.println("Controller接收到的参数:");
            System.out.println("name: " + name);
            System.out.println("address: " + address);
            System.out.println("ageGroup: " + ageGroup);
            System.out.println("selfCare: " + selfCare);
            System.out.println("attentionLevel: " + attentionLevel);

            Map<String, Object> result = elderlyService.getElderlyPage(page, pageSize, params);
            return ApiResponse.success(result);
        } catch (Exception e) {
            System.err.println("查询孤寡老人列表失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 根据ID获取孤寡老人详情
     */
    @GetMapping("/{id}")
    public ApiResponse<Elderly> getElderlyById(@PathVariable Long id) {
        try {
            Elderly elderly = elderlyService.getElderlyById(id);
            if (elderly != null) {
                return ApiResponse.success(elderly);
            } else {
                return ApiResponse.error("未找到该老人信息");
            }
        } catch (Exception e) {
            System.err.println("查询孤寡老人详情失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 创建孤寡老人
     */
    @PostMapping
    public ApiResponse<String> createElderly(@RequestBody Elderly elderly) {
        try {
            System.out.println("创建孤寡老人请求: " + elderly);
            
            // 如果年龄为空但有出生日期，则计算年龄
            if (elderly.getAge() == null && elderly.getBirthdate() != null && !elderly.getBirthdate().isEmpty()) {
                int age = calculateAge(elderly.getBirthdate());
                elderly.setAge(age);
                System.out.println("根据出生日期计算年龄: " + age);
            }
            
            boolean success = elderlyService.createElderly(elderly);
            if (success) {
                return ApiResponse.success("创建成功");
            } else {
                return ApiResponse.error("创建失败");
            }
        } catch (Exception e) {
            System.err.println("创建孤寡老人失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("创建失败: " + e.getMessage());
        }
    }

    /**
     * 更新孤寡老人信息
     */
    @PutMapping("/{id}")
    public ApiResponse<String> updateElderly(@PathVariable Long id, @RequestBody Elderly elderly) {
        try {
            System.out.println("更新孤寡老人请求: " + elderly);
            
            elderly.setId(id);
            
            // 如果年龄为空但有出生日期，则计算年龄
            if (elderly.getAge() == null && elderly.getBirthdate() != null && !elderly.getBirthdate().isEmpty()) {
                int age = calculateAge(elderly.getBirthdate());
                elderly.setAge(age);
                System.out.println("根据出生日期计算年龄: " + age);
            }
            
            boolean success = elderlyService.updateElderly(elderly);
            if (success) {
                return ApiResponse.success("更新成功");
            } else {
                return ApiResponse.error("更新失败");
            }
        } catch (Exception e) {
            System.err.println("更新孤寡老人失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("更新失败: " + e.getMessage());
        }
    }

    /**
     * 删除孤寡老人
     */
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteElderly(@PathVariable Long id) {
        try {
            System.out.println("删除孤寡老人请求: " + id);
            
            boolean success = elderlyService.deleteElderly(id);
            if (success) {
                return ApiResponse.success("删除成功");
            } else {
                return ApiResponse.error("删除失败");
            }
        } catch (Exception e) {
            System.err.println("删除孤寡老人失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("删除失败: " + e.getMessage());
        }
    }

    /**
     * 批量删除孤寡老人
     */
    @PostMapping("/batch-delete")
    public ApiResponse<String> batchDeleteElderly(@RequestBody Map<String, List<Long>> request) {
        try {
            List<Long> ids = request.get("ids");
            System.out.println("批量删除孤寡老人请求: " + ids);
            
            boolean success = elderlyService.batchDeleteElderly(ids);
            if (success) {
                return ApiResponse.success("批量删除成功");
            } else {
                return ApiResponse.error("批量删除失败");
            }
        } catch (Exception e) {
            System.err.println("批量删除孤寡老人失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("批量删除失败: " + e.getMessage());
        }
    }

    /**
     * 获取孤寡老人统计信息
     */
    @GetMapping("/statistics")
    public ApiResponse<Map<String, Object>> getElderlyStatistics(@RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> statistics = elderlyService.getElderlyStatistics(villageId);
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
            List<Map<String, Object>> distribution = elderlyService.getAgeDistribution(villageId);
            return ApiResponse.success(distribution);
        } catch (Exception e) {
            System.err.println("获取年龄分布失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("获取年龄分布失败: " + e.getMessage());
        }
    }

    /**
     * 获取自理能力分布统计
     */
    @GetMapping("/self-care-distribution")
    public ApiResponse<List<Map<String, Object>>> getSelfCareDistribution(@RequestParam(required = false) Long villageId) {
        try {
            List<Map<String, Object>> distribution = elderlyService.getSelfCareDistribution(villageId);
            return ApiResponse.success(distribution);
        } catch (Exception e) {
            System.err.println("获取自理能力分布失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("获取自理能力分布失败: " + e.getMessage());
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
