package com.zzys.controller.villageManagement;

import com.zzys.common.dto.ApiResponse;
import com.zzys.entity.Farm;
import com.zzys.service.FarmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/farms")
@CrossOrigin(origins = "*")
public class FarmController {

    @Autowired
    private FarmService farmService;

    @GetMapping
    public ApiResponse<Map<String, Object>> getFarms(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String farmer,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("name", name);
            params.put("farmer", farmer);
            params.put("type", type);
            params.put("status", status);
            params.put("villageId", villageId);
            Map<String, Object> result = farmService.getFarmPage(page, pageSize, params);
            return ApiResponse.success("查询成功", result);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ApiResponse<Farm> getById(@PathVariable Long id) {
        try {
            Farm farm = farmService.getById(id);
            if (farm == null) return ApiResponse.notFound("养殖场不存在");
            return ApiResponse.success("查询成功", farm);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    @PostMapping
    public ApiResponse<Boolean> create(@RequestBody Farm farm) {
        try {
            if (farm.getName() == null || farm.getName().trim().isEmpty()) {
                return ApiResponse.badRequest("养殖场名称不能为空");
            }
            if (farm.getFarmer() == null || farm.getFarmer().trim().isEmpty()) {
                return ApiResponse.badRequest("养殖户不能为空");
            }
            if (farm.getPhone() == null || farm.getPhone().trim().isEmpty()) {
                return ApiResponse.badRequest("联系电话不能为空");
            }
            if (farm.getAnimalCount() == null || farm.getAnimalCount() <= 0) {
                return ApiResponse.badRequest("存栏数量必须大于0");
            }
            if (farm.getFarmArea() == null || farm.getFarmArea().compareTo(java.math.BigDecimal.ZERO) <= 0) {
                return ApiResponse.badRequest("养殖面积必须大于0");
            }
            boolean ok = farmService.create(farm);
            return ok ? ApiResponse.success("创建成功", true) : ApiResponse.error("创建失败");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("创建失败：" + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ApiResponse<Boolean> update(@PathVariable Long id, @RequestBody Farm farm) {
        try {
            farm.setId(id);
            boolean ok = farmService.update(farm);
            return ok ? ApiResponse.success("更新成功", true) : ApiResponse.error("更新失败");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("更新失败：" + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Boolean> delete(@PathVariable Long id) {
        try {
            boolean ok = farmService.delete(id);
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
            boolean ok = farmService.batchDelete(ids);
            return ok ? ApiResponse.success("批量删除成功", true) : ApiResponse.error("批量删除失败");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("批量删除失败：" + e.getMessage());
        }
    }

    @GetMapping("/statistics")
    public ApiResponse<Map<String, Object>> statistics(@RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> stats = farmService.statistics(villageId);
            return ApiResponse.success("统计成功", stats);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("统计失败：" + e.getMessage());
        }
    }
}
