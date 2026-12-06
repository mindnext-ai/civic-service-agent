package com.zzys.controller.villageManagement;

import com.zzys.entity.Family;
import com.zzys.service.FamilyService;
import com.zzys.common.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 家庭信息管理控制器
 */
@RestController
@RequestMapping("/families")
@CrossOrigin(origins = "*")
public class FamilyController {

    @Autowired
    private FamilyService familyService;

    /**
     * 分页查询家庭列表
     */
    @GetMapping
    public ApiResponse<Map<String, Object>> getFamilies(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String familyName,
            @RequestParam(required = false) String familyPhone,
            @RequestParam(required = false) String povertyStatus,
            @RequestParam(required = false) String village,
            @RequestParam(required = false) Long villageId) {

        try {
            // 构建查询参数
            Map<String, Object> params = new HashMap<>();
            params.put("familyName", familyName);
            params.put("familyPhone", familyPhone);
            params.put("povertyStatus", povertyStatus);
            params.put("village", village);
            params.put("villageId", villageId);

            System.out.println("Controller接收到的参数:");
            System.out.println("familyName: " + familyName + " (null? " + (familyName == null) + ")");
            System.out.println("familyPhone: " + familyPhone + " (null? " + (familyPhone == null) + ")");
            System.out.println("povertyStatus: " + povertyStatus + " (null? " + (povertyStatus == null) + ")");
            System.out.println("village: " + village + " (null? " + (village == null) + ")");

            Map<String, Object> result = familyService.getFamilyPage(page, pageSize, params);
            return ApiResponse.success("查询成功", result);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据ID获取家庭详情
     */
    @GetMapping("/{id}")
    public ApiResponse<Family> getFamilyById(@PathVariable Long id) {
        try {
            Family family = familyService.getFamilyById(id);
            if (family == null) {
                return ApiResponse.notFound("家庭信息不存在");
            }
            return ApiResponse.success("查询成功", family);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 搜索家庭
     */
    @GetMapping("/search")
    public ApiResponse<List<Family>> searchFamilies(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String povertyStatus) {
        try {
            List<Family> families = familyService.searchFamilies(keyword, povertyStatus);
            return ApiResponse.success("搜索成功", families);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("搜索失败：" + e.getMessage());
        }
    }

    /**
     * 根据户主姓名查询家庭
     */
    @GetMapping("/householder/{name}")
    public ApiResponse<List<Family>> getFamiliesByHouseholderName(@PathVariable String name) {
        try {
            List<Family> families = familyService.getFamiliesByHouseholderName(name);
            return ApiResponse.success("查询成功", families);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据身份证号查询家庭
     */
    @GetMapping("/id-card/{idCard}")
    public ApiResponse<Family> getFamilyByIdCard(@PathVariable String idCard) {
        try {
            Family family = familyService.getFamilyByIdCard(idCard);
            if (family == null) {
                return ApiResponse.notFound("家庭信息不存在");
            }
            return ApiResponse.success("查询成功", family);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据村庄查询家庭列表
     */
    @GetMapping("/village/{village}")
    public ApiResponse<List<Family>> getFamiliesByVillage(@PathVariable String village) {
        try {
            List<Family> families = familyService.getFamiliesByVillage(village);
            return ApiResponse.success("查询成功", families);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 创建家庭
     */
    @PostMapping
    public ApiResponse<Boolean> createFamily(@RequestBody Family family) {
        try {
            // 参数验证
            if (family.getFamilyName() == null || family.getFamilyName().trim().isEmpty()) {
                return ApiResponse.badRequest("户主姓名不能为空");
            }
            if (family.getHouseholderIdCard() == null || family.getHouseholderIdCard().trim().isEmpty()) {
                return ApiResponse.badRequest("身份证号不能为空");
            }
            if (family.getFamilyAddress() == null || family.getFamilyAddress().trim().isEmpty()) {
                return ApiResponse.badRequest("详细住址不能为空");
            }
            if (family.getHouseholdType() == null || family.getHouseholdType().trim().isEmpty()) {
                return ApiResponse.badRequest("户籍性质不能为空");
            }
            if (family.getFamilyPopulation() == null || family.getFamilyPopulation() < 1) {
                return ApiResponse.badRequest("家庭人口数必须大于0");
            }
            if (family.getFarmingPopulation() == null || family.getFarmingPopulation() < 0) {
                return ApiResponse.badRequest("务农人数不能为负数");
            }
            if (family.getFamilyPhone() == null || family.getFamilyPhone().trim().isEmpty()) {
                return ApiResponse.badRequest("联系电话不能为空");
            }
            if (family.getPovertyStatus() == null || family.getPovertyStatus().trim().isEmpty()) {
                return ApiResponse.badRequest("贫困状态不能为空");
            }

            boolean result = familyService.createFamily(family);
            if (result) {
                return ApiResponse.success("创建成功", true);
            } else {
                return ApiResponse.error("创建失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("创建失败：" + e.getMessage());
        }
    }

    /**
     * 更新家庭信息
     */
    @PutMapping("/{id}")
    public ApiResponse<Boolean> updateFamily(@PathVariable Long id, @RequestBody Family family) {
        try {
            family.setId(id);
            boolean result = familyService.updateFamily(family);
            if (result) {
                return ApiResponse.success("更新成功", true);
            } else {
                return ApiResponse.error("更新失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("更新失败：" + e.getMessage());
        }
    }

    /**
     * 删除家庭
     */
    @DeleteMapping("/{id}")
    public ApiResponse<Boolean> deleteFamily(@PathVariable Long id) {
        try {
            boolean result = familyService.deleteFamily(id);
            if (result) {
                return ApiResponse.success("删除成功", true);
            } else {
                return ApiResponse.error("删除失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("删除失败：" + e.getMessage());
        }
    }

    /**
     * 批量删除家庭
     */
    @PostMapping("/batch-delete")
    public ApiResponse<Boolean> batchDeleteFamilies(@RequestBody Map<String, List<Long>> request) {
        try {
            List<Long> ids = request.get("ids");
            if (ids == null || ids.isEmpty()) {
                return ApiResponse.badRequest("请选择要删除的家庭");
            }
            boolean result = familyService.batchDeleteFamilies(ids);
            if (result) {
                return ApiResponse.success("批量删除成功", true);
            } else {
                return ApiResponse.error("批量删除失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("批量删除失败：" + e.getMessage());
        }
    }

    /**
     * 更新家庭贫困状态
     */
    @PutMapping("/{id}/poverty-status")
    public ApiResponse<Boolean> updateFamilyPovertyStatus(
            @PathVariable Long id, 
            @RequestBody Map<String, String> request) {
        try {
            String povertyStatus = request.get("povertyStatus");
            if (povertyStatus == null || povertyStatus.trim().isEmpty()) {
                return ApiResponse.badRequest("贫困状态不能为空");
            }
            boolean result = familyService.updateFamilyPovertyStatus(id, povertyStatus);
            if (result) {
                return ApiResponse.success("更新成功", true);
            } else {
                return ApiResponse.error("更新失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("更新失败：" + e.getMessage());
        }
    }

    /**
     * 更新家庭收入信息
     */
    @PutMapping("/{id}/income")
    public ApiResponse<Boolean> updateFamilyIncome(
            @PathVariable Long id, 
            @RequestBody Map<String, Object> incomeData) {
        try {
            boolean result = familyService.updateFamilyIncome(id, incomeData);
            if (result) {
                return ApiResponse.success("更新成功", true);
            } else {
                return ApiResponse.error("更新失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("更新失败：" + e.getMessage());
        }
    }

    /**
     * 获取家庭统计信息
     */
    @GetMapping("/statistics")
    public ApiResponse<Map<String, Object>> getFamilyStatistics(@RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> statistics = familyService.getFamilyStatistics(villageId);
            return ApiResponse.success("查询成功", statistics);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取家庭总览统计
     */
    @GetMapping("/overview")
    public ApiResponse<Map<String, Object>> getFamilyOverview(@RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> overview = familyService.getFamilyOverview(villageId);
            return ApiResponse.success("查询成功", overview);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取贫困状况统计
     */
    @GetMapping("/poverty-statistics")
    public ApiResponse<Map<String, Object>> getPovertyStatistics(@RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> statistics = familyService.getPovertyStatistics(villageId);
            return ApiResponse.success("查询成功", statistics);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取收入来源统计
     */
    @GetMapping("/income-source-statistics")
    public ApiResponse<Map<String, Object>> getIncomeSourceStatistics(@RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> statistics = familyService.getIncomeSourceStatistics(villageId);
            return ApiResponse.success("查询成功", statistics);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取村庄家庭分布统计
     */
    @GetMapping("/village-distribution")
    public ApiResponse<Map<String, Object>> getVillageFamilyDistribution(@RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> distribution = familyService.getVillageFamilyDistribution(villageId);
            return ApiResponse.success("查询成功", distribution);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 批量导入家庭数据
     */
    @PostMapping("/import")
    public ApiResponse<Map<String, Object>> importFamilies(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return ApiResponse.badRequest("请选择要导入的文件");
            }
            Map<String, Object> result = familyService.importFamilies(file);
            return ApiResponse.success("导入成功", result);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("导入失败：" + e.getMessage());
        }
    }

    /**
     * 导出家庭数据
     */
    @GetMapping("/export")
    public ApiResponse<byte[]> exportFamilies(@RequestParam(required = false) Map<String, Object> params) {
        try {
            byte[] data = familyService.exportFamilies(params);
            return ApiResponse.success("导出成功", data);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("导出失败：" + e.getMessage());
        }
    }

    /**
     * 导出贫困家庭数据
     */
    @GetMapping("/export-poverty")
    public ApiResponse<byte[]> exportPovertyFamilies(@RequestParam(required = false) Map<String, Object> params) {
        try {
            byte[] data = familyService.exportPovertyFamilies(params);
            return ApiResponse.success("导出成功", data);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("导出失败：" + e.getMessage());
        }
    }

    /**
     * 获取家庭成员信息
     */
    @GetMapping("/{id}/members")
    public ApiResponse<List<Map<String, Object>>> getFamilyMembers(@PathVariable Long id) {
        try {
            List<Map<String, Object>> members = familyService.getFamilyMembers(id);
            return ApiResponse.success("查询成功", members);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取家庭农田信息
     */
    @GetMapping("/{id}/fields")
    public ApiResponse<List<Map<String, Object>>> getFamilyFields(@PathVariable Long id) {
        try {
            List<Map<String, Object>> fields = familyService.getFamilyFields(id);
            return ApiResponse.success("查询成功", fields);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取家庭合作社信息
     */
    @GetMapping("/{id}/cooperative")
    public ApiResponse<Map<String, Object>> getFamilyCooperative(@PathVariable Long id) {
        try {
            Map<String, Object> cooperative = familyService.getFamilyCooperative(id);
            return ApiResponse.success("查询成功", cooperative);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取家庭收入历史
     */
    @GetMapping("/{id}/income-history")
    public ApiResponse<List<Map<String, Object>>> getFamilyIncomeHistory(@PathVariable Long id) {
        try {
            List<Map<String, Object>> history = familyService.getFamilyIncomeHistory(id);
            return ApiResponse.success("查询成功", history);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 家庭贫困状况评估
     */
    @PostMapping("/{id}/assess-poverty")
    public ApiResponse<Map<String, Object>> assessFamilyPoverty(@PathVariable Long id) {
        try {
            Map<String, Object> assessment = familyService.assessFamilyPoverty(id);
            return ApiResponse.success("评估成功", assessment);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("评估失败：" + e.getMessage());
        }
    }

    /**
     * 获取家庭帮扶建议
     */
    @GetMapping("/{id}/support-suggestions")
    public ApiResponse<List<Map<String, Object>>> getFamilySupportSuggestions(@PathVariable Long id) {
        try {
            List<Map<String, Object>> suggestions = familyService.getFamilySupportSuggestions(id);
            return ApiResponse.success("查询成功", suggestions);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 更新家庭帮扶记录
     */
    @PostMapping("/{id}/support-record")
    public ApiResponse<Boolean> updateFamilySupportRecord(
            @PathVariable Long id, 
            @RequestBody Map<String, Object> supportData) {
        try {
            boolean result = familyService.updateFamilySupportRecord(id, supportData);
            if (result) {
                return ApiResponse.success("更新成功", true);
            } else {
                return ApiResponse.error("更新失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("更新失败：" + e.getMessage());
        }
    }
}
