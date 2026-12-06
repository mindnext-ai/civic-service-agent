package com.zzys.controller.villageManagement;

import com.zzys.entity.DisabledPerson;
import com.zzys.service.DisabledPersonService;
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
 * 残疾人士信息管理控制器
 */
@RestController
@RequestMapping("/disabled-person")
@CrossOrigin(origins = "*")
public class DisabledPersonController {

    @Autowired
    private DisabledPersonService disabledPersonService;

    /**
     * 分页查询残疾人士列表
     */
    @GetMapping
    public ApiResponse<Map<String, Object>> getDisabledPersonList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String address,
            @RequestParam(required = false) String disabilityType,
            @RequestParam(required = false) String disabilityLevel,
            @RequestParam(required = false) String attentionLevel,
            @RequestParam(required = false) Long villageId) {

        try {
            // 构建查询参数
            Map<String, Object> params = new HashMap<>();
            params.put("name", name);
            params.put("address", address);
            params.put("disabilityType", disabilityType);
            params.put("disabilityLevel", disabilityLevel);
            params.put("attentionLevel", attentionLevel);
            params.put("villageId", villageId);

            System.out.println("Controller接收到的参数:");
            System.out.println("name: " + name);
            System.out.println("address: " + address);
            System.out.println("disabilityType: " + disabilityType);
            System.out.println("disabilityLevel: " + disabilityLevel);
            System.out.println("attentionLevel: " + attentionLevel);

            Map<String, Object> result = disabledPersonService.getDisabledPersonPage(page, pageSize, params);
            return ApiResponse.success(result);
        } catch (Exception e) {
            System.err.println("查询残疾人士列表失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 根据ID获取残疾人士详情
     */
    @GetMapping("/{id}")
    public ApiResponse<DisabledPerson> getDisabledPersonById(@PathVariable Long id) {
        try {
            DisabledPerson disabledPerson = disabledPersonService.getDisabledPersonById(id);
            if (disabledPerson != null) {
                return ApiResponse.success(disabledPerson);
            } else {
                return ApiResponse.error("未找到该残疾人士信息");
            }
        } catch (Exception e) {
            System.err.println("查询残疾人士详情失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 创建残疾人士
     */
    @PostMapping
    public ApiResponse<String> createDisabledPerson(@RequestBody DisabledPerson disabledPerson) {
        try {
            System.out.println("创建残疾人士请求: " + disabledPerson);
            
            // 如果年龄为空但有出生日期，则计算年龄
            if (disabledPerson.getAge() == null && disabledPerson.getBirthdate() != null && !disabledPerson.getBirthdate().isEmpty()) {
                int age = calculateAge(disabledPerson.getBirthdate());
                disabledPerson.setAge(age);
                System.out.println("根据出生日期计算年龄: " + age);
            }
            
            boolean success = disabledPersonService.createDisabledPerson(disabledPerson);
            if (success) {
                return ApiResponse.success("创建成功");
            } else {
                return ApiResponse.error("创建失败");
            }
        } catch (Exception e) {
            System.err.println("创建残疾人士失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("创建失败: " + e.getMessage());
        }
    }

    /**
     * 更新残疾人士信息
     */
    @PutMapping("/{id}")
    public ApiResponse<String> updateDisabledPerson(@PathVariable Long id, @RequestBody DisabledPerson disabledPerson) {
        try {
            System.out.println("更新残疾人士请求: " + disabledPerson);
            
            disabledPerson.setId(id);
            
            // 如果年龄为空但有出生日期，则计算年龄
            if (disabledPerson.getAge() == null && disabledPerson.getBirthdate() != null && !disabledPerson.getBirthdate().isEmpty()) {
                int age = calculateAge(disabledPerson.getBirthdate());
                disabledPerson.setAge(age);
                System.out.println("根据出生日期计算年龄: " + age);
            }
            
            boolean success = disabledPersonService.updateDisabledPerson(disabledPerson);
            if (success) {
                return ApiResponse.success("更新成功");
            } else {
                return ApiResponse.error("更新失败");
            }
        } catch (Exception e) {
            System.err.println("更新残疾人士失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("更新失败: " + e.getMessage());
        }
    }

    /**
     * 删除残疾人士
     */
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteDisabledPerson(@PathVariable Long id) {
        try {
            System.out.println("删除残疾人士请求: " + id);
            
            boolean success = disabledPersonService.deleteDisabledPerson(id);
            if (success) {
                return ApiResponse.success("删除成功");
            } else {
                return ApiResponse.error("删除失败");
            }
        } catch (Exception e) {
            System.err.println("删除残疾人士失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("删除失败: " + e.getMessage());
        }
    }

    /**
     * 批量删除残疾人士
     */
    @PostMapping("/batch-delete")
    public ApiResponse<String> batchDeleteDisabledPerson(@RequestBody Map<String, List<Long>> request) {
        try {
            List<Long> ids = request.get("ids");
            System.out.println("批量删除残疾人士请求: " + ids);
            
            boolean success = disabledPersonService.batchDeleteDisabledPerson(ids);
            if (success) {
                return ApiResponse.success("批量删除成功");
            } else {
                return ApiResponse.error("批量删除失败");
            }
        } catch (Exception e) {
            System.err.println("批量删除残疾人士失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("批量删除失败: " + e.getMessage());
        }
    }

    /**
     * 获取残疾人士统计信息
     */
    @GetMapping("/statistics")
    public ApiResponse<Map<String, Object>> getDisabledPersonStatistics(@RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> statistics = disabledPersonService.getDisabledPersonStatistics(villageId);
            return ApiResponse.success(statistics);
        } catch (Exception e) {
            System.err.println("获取统计信息失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("获取统计信息失败: " + e.getMessage());
        }
    }

    /**
     * 获取残疾类别分布统计
     */
    @GetMapping("/disability-type-distribution")
    public ApiResponse<List<Map<String, Object>>> getDisabilityTypeDistribution(@RequestParam(required = false) Long villageId) {
        try {
            List<Map<String, Object>> distribution = disabledPersonService.getDisabilityTypeDistribution(villageId);
            return ApiResponse.success(distribution);
        } catch (Exception e) {
            System.err.println("获取残疾类别分布失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("获取残疾类别分布失败: " + e.getMessage());
        }
    }

    /**
     * 获取残疾等级分布统计
     */
    @GetMapping("/disability-level-distribution")
    public ApiResponse<List<Map<String, Object>>> getDisabilityLevelDistribution(@RequestParam(required = false) Long villageId) {
        try {
            List<Map<String, Object>> distribution = disabledPersonService.getDisabilityLevelDistribution(villageId);
            return ApiResponse.success(distribution);
        } catch (Exception e) {
            System.err.println("获取残疾等级分布失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("获取残疾等级分布失败: " + e.getMessage());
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
