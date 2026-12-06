package com.zzys.controller.villageManagement;

import com.zzys.entity.Farmer;
import com.zzys.service.FarmerService;
import com.zzys.common.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 农民信息管理控制器
 */
@RestController
@RequestMapping("/farmers")
@CrossOrigin(origins = "*")
public class FarmerController {

    @Autowired
    private FarmerService farmerService;

    /**
     * 分页查询农民列表
     */
    @GetMapping
    public ApiResponse<Map<String, Object>> getFarmers(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String farmerName,
            @RequestParam(required = false) String idCard,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) Integer status) {

        try {
            // 构建查询参数
            Map<String, Object> params = new HashMap<>();
            params.put("farmerName", farmerName);
            params.put("idCard", idCard);
            params.put("phone", phone);
            params.put("status", status);

            System.out.println("Controller接收到的参数:");
            System.out.println("farmerName: " + farmerName + " (null? " + (farmerName == null) + ")");
            System.out.println("idCard: " + idCard + " (null? " + (idCard == null) + ")");
            System.out.println("phone: " + phone + " (null? " + (phone == null) + ")");
            System.out.println("status: " + status + " (null? " + (status == null) + ")");

            Map<String, Object> result = farmerService.getFarmerPage(page, pageSize, params);
            return ApiResponse.success("查询成功", result);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据ID获取农民详情
     */
    @GetMapping("/{id}")
    public ApiResponse<Farmer> getFarmerById(@PathVariable Long id) {
        try {
            Farmer farmer = farmerService.getFarmerById(id);
            if (farmer == null) {
                return ApiResponse.notFound("农民信息不存在");
            }
            return ApiResponse.success("查询成功", farmer);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 搜索农民
     */
    @GetMapping("/search")
    public ApiResponse<List<Farmer>> searchFarmers(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer status) {
        try {
            List<Farmer> farmers = farmerService.searchFarmers(keyword, status);
            return ApiResponse.success("搜索成功", farmers);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("搜索失败：" + e.getMessage());
        }
    }

    /**
     * 创建农民
     */
    @PostMapping
    public ApiResponse<Boolean> createFarmer(@RequestBody Farmer farmer) {
        try {
            // 参数验证
            if (farmer.getFarmerName() == null || farmer.getFarmerName().trim().isEmpty()) {
                return ApiResponse.badRequest("农民姓名不能为空");
            }
            if (farmer.getIdCard() == null || farmer.getIdCard().trim().isEmpty()) {
                return ApiResponse.badRequest("身份证号不能为空");
            }
            if (farmer.getPhone() == null || farmer.getPhone().trim().isEmpty()) {
                return ApiResponse.badRequest("联系电话不能为空");
            }

            boolean success = farmerService.createFarmer(farmer);
            if (success) {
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
     * 更新农民信息
     */
    @PutMapping("/{id}")
    public ApiResponse<Boolean> updateFarmer(@PathVariable Long id, @RequestBody Farmer farmer) {
        try {
            // 参数验证
            if (farmer.getFarmerName() == null || farmer.getFarmerName().trim().isEmpty()) {
                return ApiResponse.badRequest("农民姓名不能为空");
            }
            if (farmer.getIdCard() == null || farmer.getIdCard().trim().isEmpty()) {
                return ApiResponse.badRequest("身份证号不能为空");
            }
            if (farmer.getPhone() == null || farmer.getPhone().trim().isEmpty()) {
                return ApiResponse.badRequest("联系电话不能为空");
            }

            farmer.setId(id);
            boolean success = farmerService.updateFarmer(farmer);
            if (success) {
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
     * 删除农民
     */
    @DeleteMapping("/{id}")
    public ApiResponse<Boolean> deleteFarmer(@PathVariable Long id) {
        try {
            boolean success = farmerService.deleteFarmer(id);
            if (success) {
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
     * 批量删除农民
     */
    @PostMapping("/batch-delete")
    public ApiResponse<Boolean> batchDeleteFarmers(@RequestBody List<Long> ids) {
        try {
            if (ids == null || ids.isEmpty()) {
                return ApiResponse.badRequest("请选择要删除的农民");
            }

            boolean success = farmerService.batchDeleteFarmers(ids);
            if (success) {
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
     * 更新农民状态
     */
    @PutMapping("/{id}/status")
    public ApiResponse<Boolean> updateFarmerStatus(@PathVariable Long id, @RequestBody Map<String, Integer> statusMap) {
        try {
            Integer status = statusMap.get("status");
            if (status == null) {
                return ApiResponse.badRequest("状态参数不能为空");
            }

            boolean success = farmerService.updateFarmerStatus(id, status);
            if (success) {
                return ApiResponse.success("状态更新成功", true);
            } else {
                return ApiResponse.error("状态更新失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("状态更新失败：" + e.getMessage());
        }
    }

    /**
     * 获取农民统计信息
     */
    @GetMapping("/statistics")
    public ApiResponse<Map<String, Object>> getFarmerStatistics(@RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> statistics = farmerService.getFarmerStatistics(villageId);
            return ApiResponse.success("统计信息获取成功", statistics);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("统计信息获取失败：" + e.getMessage());
        }
    }

    /**
     * 获取农民总览统计
     */
    @GetMapping("/overview")
    public ApiResponse<Map<String, Object>> getFarmerOverview(@RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> overview = farmerService.getFarmerOverview(villageId);
            return ApiResponse.success("总览信息获取成功", overview);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("总览信息获取失败：" + e.getMessage());
        }
    }

    /**
     * 获取农民家庭信息
     */
    @GetMapping("/{id}/family")
    public ApiResponse<Map<String, Object>> getFarmerFamily(@PathVariable Long id) {
        try {
            Map<String, Object> family = farmerService.getFarmerFamily(id);
            return ApiResponse.success("家庭信息获取成功", family);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("家庭信息获取失败：" + e.getMessage());
        }
    }

    /**
     * 获取农民农田信息
     */
    @GetMapping("/{id}/fields")
    public ApiResponse<List<Map<String, Object>>> getFarmerFields(@PathVariable Long id) {
        try {
            List<Map<String, Object>> fields = farmerService.getFarmerFields(id);
            return ApiResponse.success("农田信息获取成功", fields);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("农田信息获取失败：" + e.getMessage());
        }
    }

    /**
     * 获取农民合作社信息
     */
    @GetMapping("/{id}/cooperative")
    public ApiResponse<Map<String, Object>> getFarmerCooperative(@PathVariable Long id) {
        try {
            Map<String, Object> cooperative = farmerService.getFarmerCooperative(id);
            return ApiResponse.success("合作社信息获取成功", cooperative);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("合作社信息获取失败：" + e.getMessage());
        }
    }

    /**
     * 批量导入农民数据
     */
    @PostMapping("/import")
    public ApiResponse<String> importFarmers(@RequestParam("file") MultipartFile file) {
        try {
            if (file == null || file.isEmpty()) {
                return ApiResponse.badRequest("请选择要导入的文件");
            }

            // 检查文件类型
            String fileName = file.getOriginalFilename();
            if (fileName == null || (!fileName.endsWith(".xlsx") && !fileName.endsWith(".xls"))) {
                return ApiResponse.badRequest("只支持Excel文件格式(.xlsx, .xls)");
            }

            // 这里需要实现Excel文件解析和批量导入逻辑
            // 暂时返回成功消息
            return ApiResponse.success("导入成功", "成功导入" + fileName);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("导入失败：" + e.getMessage());
        }
    }

    /**
     * 导出农民数据
     */
    @GetMapping("/export")
    public ApiResponse<String> exportFarmers(@RequestParam Map<String, Object> params) {
        try {
            // 这里需要实现Excel导出逻辑
            // 暂时返回文件URL
            String fileUrl = "/downloads/farmers_" + System.currentTimeMillis() + ".xlsx";
            return ApiResponse.success(fileUrl, "导出数据成功");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("导出失败：" + e.getMessage());
        }
    }

    /**
     * 调试接口 - 用于测试查询功能
     */
    @GetMapping("/debug")
    public ApiResponse<Map<String, Object>> debugQuery() {
        try {
            Map<String, Object> result = new HashMap<>();

            // 测试查询参数
            Map<String, Object> testParams = new HashMap<>();
            testParams.put("farmerName", null);
            testParams.put("idCard", null);
            testParams.put("phone", null);
            testParams.put("status", null);

            // 测试分页查询
            Map<String, Object> pageResult = farmerService.getFarmerPage(1, 10, testParams);
            result.put("pageResult", pageResult);

            // 测试统计查询
            Map<String, Object> statistics = farmerService.getFarmerStatistics(null);
            result.put("statistics", statistics);

            return ApiResponse.success("调试信息", result);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("调试失败: " + e.getMessage());
        }
    }
}