package com.zzys.controller.villageManagement;

import com.zzys.entity.HouseholdRegistration;
import com.zzys.service.HouseholdRegistrationService;
import com.zzys.common.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 户籍信息管理控制器
 */
@RestController
@RequestMapping("/api/village/household-registration")
@CrossOrigin(origins = "*")
public class HouseholdRegistrationController {

    @Autowired
    private HouseholdRegistrationService householdRegistrationService;

    /**
     * 分页查询户籍信息列表
     */
    @GetMapping
    public ApiResponse<Map<String, Object>> getHouseholdRegistrations(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String idCard,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) Long villageId,
            @RequestParam(required = false) Integer isResident,
            @RequestParam(required = false) Integer isMigrant) {

        try {
            // 构建查询参数
            Map<String, Object> params = new HashMap<>();
            params.put("name", name);
            params.put("idCard", idCard);
            params.put("phone", phone);
            params.put("gender", gender);
            params.put("villageId", villageId);
            params.put("isResident", isResident);
            params.put("isMigrant", isMigrant);

            Map<String, Object> result = householdRegistrationService.getPage(page, pageSize, params);
            return ApiResponse.success("查询成功", result);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据ID获取户籍信息详情
     */
    @GetMapping("/{id}")
    public ApiResponse<HouseholdRegistration> getHouseholdRegistrationById(@PathVariable Long id) {
        try {
            HouseholdRegistration householdRegistration = householdRegistrationService.getById(id);
            if (householdRegistration == null) {
                return ApiResponse.notFound("户籍信息不存在");
            }
            return ApiResponse.success("查询成功", householdRegistration);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据身份证号获取户籍信息
     */
    @GetMapping("/id-card/{idCard}")
    public ApiResponse<HouseholdRegistration> getHouseholdRegistrationByIdCard(@PathVariable String idCard) {
        try {
            HouseholdRegistration householdRegistration = householdRegistrationService.getByIdCard(idCard);
            if (householdRegistration == null) {
                return ApiResponse.notFound("户籍信息不存在");
            }
            return ApiResponse.success("查询成功", householdRegistration);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 搜索户籍信息
     */
    @GetMapping("/search")
    public ApiResponse<List<HouseholdRegistration>> searchHouseholdRegistrations(
            @RequestParam(required = false) String keyword) {
        try {
            List<HouseholdRegistration> results = householdRegistrationService.search(keyword);
            return ApiResponse.success("搜索成功", results);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("搜索失败：" + e.getMessage());
        }
    }

    /**
     * 创建户籍信息
     */
    @PostMapping
    public ApiResponse<Boolean> createHouseholdRegistration(@RequestBody HouseholdRegistration householdRegistration) {
        try {
            // 参数验证
            if (householdRegistration.getName() == null || householdRegistration.getName().trim().isEmpty()) {
                return ApiResponse.badRequest("姓名不能为空");
            }
            if (householdRegistration.getIdCard() == null || householdRegistration.getIdCard().trim().isEmpty()) {
                return ApiResponse.badRequest("身份证号不能为空");
            }
            if (householdRegistration.getGender() == null || householdRegistration.getGender().trim().isEmpty()) {
                return ApiResponse.badRequest("性别不能为空");
            }
            if (householdRegistration.getBirthDate() == null) {
                return ApiResponse.badRequest("出生日期不能为空");
            }

            // 检查身份证号是否已存在
            HouseholdRegistration existing = householdRegistrationService.getByIdCard(householdRegistration.getIdCard());
            if (existing != null) {
                return ApiResponse.badRequest("该身份证号已存在");
            }

            boolean success = householdRegistrationService.create(householdRegistration);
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
     * 更新户籍信息
     */
    @PutMapping("/{id}")
    public ApiResponse<Boolean> updateHouseholdRegistration(@PathVariable Long id, @RequestBody HouseholdRegistration householdRegistration) {
        try {
            // 参数验证
            if (householdRegistration.getName() == null || householdRegistration.getName().trim().isEmpty()) {
                return ApiResponse.badRequest("姓名不能为空");
            }
            if (householdRegistration.getIdCard() == null || householdRegistration.getIdCard().trim().isEmpty()) {
                return ApiResponse.badRequest("身份证号不能为空");
            }
            if (householdRegistration.getGender() == null || householdRegistration.getGender().trim().isEmpty()) {
                return ApiResponse.badRequest("性别不能为空");
            }
            if (householdRegistration.getBirthDate() == null) {
                return ApiResponse.badRequest("出生日期不能为空");
            }

            // 检查身份证号是否被其他记录使用
            HouseholdRegistration existing = householdRegistrationService.getByIdCard(householdRegistration.getIdCard());
            if (existing != null && !existing.getId().equals(id)) {
                return ApiResponse.badRequest("该身份证号已被其他记录使用");
            }

            householdRegistration.setId(id);
            boolean success = householdRegistrationService.update(householdRegistration);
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
     * 删除户籍信息
     */
    @DeleteMapping("/{id}")
    public ApiResponse<Boolean> deleteHouseholdRegistration(@PathVariable Long id) {
        try {
            boolean success = householdRegistrationService.delete(id);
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
     * 批量删除户籍信息
     */
    @PostMapping("/batch-delete")
    public ApiResponse<Boolean> batchDeleteHouseholdRegistrations(@RequestBody List<Long> ids) {
        try {
            if (ids == null || ids.isEmpty()) {
                return ApiResponse.badRequest("请选择要删除的户籍信息");
            }

            boolean success = householdRegistrationService.batchDelete(ids);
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
     * 获取户籍统计信息
     */
    @GetMapping("/statistics")
    public ApiResponse<Map<String, Object>> getHouseholdRegistrationStatistics(@RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> statistics = householdRegistrationService.getStatistics(villageId);
            return ApiResponse.success("统计信息获取成功", statistics);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("统计信息获取失败：" + e.getMessage());
        }
    }
}

