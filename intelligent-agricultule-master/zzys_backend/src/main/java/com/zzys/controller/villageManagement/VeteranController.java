package com.zzys.controller.villageManagement;

import com.zzys.entity.Veteran;
import com.zzys.service.VeteranService;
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
 * 退役军人信息管理控制器
 */
@RestController
@RequestMapping("/village/veterans")
@CrossOrigin(origins = "*")
public class VeteranController {

    @Autowired
    private VeteranService veteranService;

    /**
     * 分页查询退役军人列表
     */
    @GetMapping
    public ApiResponse<Map<String, Object>> getVeteranList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String serviceType,
            @RequestParam(required = false) String retirementYear,
            @RequestParam(required = false) String settlementType,
            @RequestParam(required = false) Long villageId) {

        try {
            // 构建查询参数
            Map<String, Object> params = new HashMap<>();
            params.put("name", name);
            params.put("serviceType", serviceType);
            params.put("retirementYear", retirementYear);
            params.put("settlementType", settlementType);
            params.put("villageId", villageId);

            System.out.println("Controller接收到的参数:");
            System.out.println("page: " + page);
            System.out.println("pageSize: " + pageSize);
            System.out.println("name: " + name);
            System.out.println("serviceType: " + serviceType);
            System.out.println("retirementYear: " + retirementYear);
            System.out.println("settlementType: " + settlementType);

            Map<String, Object> result = veteranService.getVeteranPage(page, pageSize, params);
            return ApiResponse.success(result);
        } catch (Exception e) {
            System.err.println("查询退役军人列表失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 根据ID获取退役军人详情
     */
    @GetMapping("/{id}")
    public ApiResponse<Veteran> getVeteranById(@PathVariable Long id) {
        try {
            Veteran veteran = veteranService.getVeteranById(id);
            if (veteran != null) {
                return ApiResponse.success(veteran);
            } else {
                return ApiResponse.error("未找到该退役军人信息");
            }
        } catch (Exception e) {
            System.err.println("查询退役军人详情失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 创建退役军人
     */
    @PostMapping
    public ApiResponse<String> createVeteran(@RequestBody Veteran veteran) {
        try {
            System.out.println("创建退役军人请求: " + veteran);
            
            // 如果年龄为空但有出生日期，则计算年龄
            if (veteran.getAge() == null && veteran.getBirthDate() != null && !veteran.getBirthDate().isEmpty()) {
                int age = calculateAge(veteran.getBirthDate());
                veteran.setAge(age);
                System.out.println("根据出生日期计算年龄: " + age);
            }
            
            // 如果服役年限为空但有入伍和退役日期，则计算服役年限
            if (veteran.getServiceYears() == null && veteran.getEnlistmentDate() != null && 
                !veteran.getEnlistmentDate().isEmpty() && veteran.getRetirementDate() != null && 
                !veteran.getRetirementDate().isEmpty()) {
                int serviceYears = calculateServiceYears(veteran.getEnlistmentDate(), veteran.getRetirementDate());
                veteran.setServiceYears(serviceYears);
                System.out.println("根据入伍和退役日期计算服役年限: " + serviceYears);
            }
            
            boolean success = veteranService.createVeteran(veteran);
            if (success) {
                return ApiResponse.success("创建成功");
            } else {
                return ApiResponse.error("创建失败");
            }
        } catch (Exception e) {
            System.err.println("创建退役军人失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("创建失败: " + e.getMessage());
        }
    }

    /**
     * 更新退役军人信息
     */
    @PutMapping("/{id}")
    public ApiResponse<String> updateVeteran(@PathVariable Long id, @RequestBody Veteran veteran) {
        try {
            System.out.println("更新退役军人请求: " + veteran);
            
            veteran.setId(id);
            
            // 如果年龄为空但有出生日期，则计算年龄
            if (veteran.getAge() == null && veteran.getBirthDate() != null && !veteran.getBirthDate().isEmpty()) {
                int age = calculateAge(veteran.getBirthDate());
                veteran.setAge(age);
                System.out.println("根据出生日期计算年龄: " + age);
            }
            
            // 如果服役年限为空但有入伍和退役日期，则计算服役年限
            if (veteran.getServiceYears() == null && veteran.getEnlistmentDate() != null && 
                !veteran.getEnlistmentDate().isEmpty() && veteran.getRetirementDate() != null && 
                !veteran.getRetirementDate().isEmpty()) {
                int serviceYears = calculateServiceYears(veteran.getEnlistmentDate(), veteran.getRetirementDate());
                veteran.setServiceYears(serviceYears);
                System.out.println("根据入伍和退役日期计算服役年限: " + serviceYears);
            }
            
            boolean success = veteranService.updateVeteran(veteran);
            if (success) {
                return ApiResponse.success("更新成功");
            } else {
                return ApiResponse.error("更新失败");
            }
        } catch (Exception e) {
            System.err.println("更新退役军人失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("更新失败: " + e.getMessage());
        }
    }

    /**
     * 删除退役军人
     */
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteVeteran(@PathVariable Long id) {
        try {
            System.out.println("删除退役军人请求: " + id);
            
            boolean success = veteranService.deleteVeteran(id);
            if (success) {
                return ApiResponse.success("删除成功");
            } else {
                return ApiResponse.error("删除失败");
            }
        } catch (Exception e) {
            System.err.println("删除退役军人失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("删除失败: " + e.getMessage());
        }
    }

    /**
     * 批量删除退役军人
     */
    @PostMapping("/batch-delete")
    public ApiResponse<String> batchDeleteVeteran(@RequestBody Map<String, List<Long>> request) {
        try {
            List<Long> ids = request.get("ids");
            System.out.println("批量删除退役军人请求: " + ids);
            
            boolean success = veteranService.batchDeleteVeteran(ids);
            if (success) {
                return ApiResponse.success("批量删除成功");
            } else {
                return ApiResponse.error("批量删除失败");
            }
        } catch (Exception e) {
            System.err.println("批量删除退役军人失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("批量删除失败: " + e.getMessage());
        }
    }

    /**
     * 获取退役军人统计信息
     */
    @GetMapping("/statistics")
    public ApiResponse<Map<String, Object>> getVeteranStatistics(@RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> statistics = veteranService.getVeteranStatistics(villageId);
            return ApiResponse.success(statistics);
        } catch (Exception e) {
            System.err.println("获取统计信息失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("获取统计信息失败: " + e.getMessage());
        }
    }

    /**
     * 获取服役类型分布统计
     */
    @GetMapping("/service-type-distribution")
    public ApiResponse<List<Map<String, Object>>> getServiceTypeDistribution(@RequestParam(required = false) Long villageId) {
        try {
            List<Map<String, Object>> distribution = veteranService.getServiceTypeDistribution(villageId);
            return ApiResponse.success(distribution);
        } catch (Exception e) {
            System.err.println("获取服役类型分布失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("获取服役类型分布失败: " + e.getMessage());
        }
    }

    /**
     * 获取年龄分布统计
     */
    @GetMapping("/age-distribution")
    public ApiResponse<List<Map<String, Object>>> getAgeDistribution(@RequestParam(required = false) Long villageId) {
        try {
            List<Map<String, Object>> distribution = veteranService.getAgeDistribution(villageId);
            return ApiResponse.success(distribution);
        } catch (Exception e) {
            System.err.println("获取年龄分布失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("获取年龄分布失败: " + e.getMessage());
        }
    }

    /**
     * 根据出生日期计算年龄
     */
    private int calculateAge(String birthDate) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate birth = LocalDate.parse(birthDate, formatter);
            LocalDate now = LocalDate.now();
            return (int) ChronoUnit.YEARS.between(birth, now);
        } catch (Exception e) {
            System.err.println("计算年龄失败: " + e.getMessage());
            return 0;
        }
    }

    /**
     * 根据入伍时间和退役时间计算服役年限
     */
    private int calculateServiceYears(String enlistmentDate, String retirementDate) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate enlistment = LocalDate.parse(enlistmentDate, formatter);
            LocalDate retirement = LocalDate.parse(retirementDate, formatter);
            return (int) ChronoUnit.YEARS.between(enlistment, retirement);
        } catch (Exception e) {
            System.err.println("计算服役年限失败: " + e.getMessage());
            return 0;
        }
    }
}

