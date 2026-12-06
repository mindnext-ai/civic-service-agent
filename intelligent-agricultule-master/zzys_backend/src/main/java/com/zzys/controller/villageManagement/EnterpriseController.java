package com.zzys.controller.villageManagement;

import com.zzys.common.dto.ApiResponse;
import com.zzys.entity.Enterprise;
import com.zzys.service.EnterpriseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/enterprises")
@CrossOrigin(origins = "*")
public class EnterpriseController {

    @Autowired
    private EnterpriseService enterpriseService;

    @GetMapping
    public ApiResponse<Map<String, Object>> getEnterprises(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String legalPerson,
            @RequestParam(required = false) String industry,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("name", name);
            params.put("legalPerson", legalPerson);
            params.put("industry", industry);
            params.put("status", status);
            params.put("villageId", villageId);
            Map<String, Object> result = enterpriseService.getEnterprisePage(page, pageSize, params);
            return ApiResponse.success("查询成功", result);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ApiResponse<Enterprise> getById(@PathVariable Long id) {
        try {
            Enterprise enterprise = enterpriseService.getById(id);
            if (enterprise == null) return ApiResponse.notFound("企业不存在");
            return ApiResponse.success("查询成功", enterprise);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    @PostMapping
    public ApiResponse<Boolean> create(@RequestBody Enterprise enterprise) {
        try {
            if (enterprise.getName() == null || enterprise.getName().trim().isEmpty()) {
                return ApiResponse.badRequest("企业名称不能为空");
            }
            if (enterprise.getLegalPerson() == null || enterprise.getLegalPerson().trim().isEmpty()) {
                return ApiResponse.badRequest("法人代表不能为空");
            }
            if (enterprise.getPhone() == null || enterprise.getPhone().trim().isEmpty()) {
                return ApiResponse.badRequest("联系电话不能为空");
            }
            if (enterprise.getRegisteredCapital() == null || enterprise.getRegisteredCapital().compareTo(java.math.BigDecimal.ZERO) <= 0) {
                return ApiResponse.badRequest("注册资本必须大于0");
            }
            if (enterprise.getEmployeeCount() == null || enterprise.getEmployeeCount() <= 0) {
                return ApiResponse.badRequest("员工人数必须大于0");
            }
            boolean ok = enterpriseService.create(enterprise);
            return ok ? ApiResponse.success("创建成功", true) : ApiResponse.error("创建失败");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("创建失败：" + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ApiResponse<Boolean> update(@PathVariable Long id, @RequestBody Enterprise enterprise) {
        try {
            enterprise.setId(id);
            boolean ok = enterpriseService.update(enterprise);
            return ok ? ApiResponse.success("更新成功", true) : ApiResponse.error("更新失败");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("更新失败：" + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Boolean> delete(@PathVariable Long id) {
        try {
            boolean ok = enterpriseService.delete(id);
            return ok ? ApiResponse.success("删除成功", true) : ApiResponse.error("删除失败");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("删除失败：" + e.getMessage());
        }
    }

    @PostMapping("/batch-delete")
    public ApiResponse<Boolean> batchDelete(@RequestBody Map<String, List<Long>> payload) {
        try {
            List<Long> ids = payload.get("ids");
            if (ids == null || ids.isEmpty()) return ApiResponse.badRequest("请选择要删除的记录");
            boolean ok = enterpriseService.batchDelete(ids);
            return ok ? ApiResponse.success("批量删除成功", true) : ApiResponse.error("批量删除失败");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("批量删除失败：" + e.getMessage());
        }
    }

    @GetMapping("/statistics")
    public ApiResponse<Map<String, Object>> statistics(@RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> stats = enterpriseService.statistics(villageId);
            return ApiResponse.success("统计成功", stats);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("统计失败：" + e.getMessage());
        }
    }
}
