package com.zzys.controller.villageManagement;

import com.zzys.common.dto.ApiResponse;
import com.zzys.entity.Vehicle;
import com.zzys.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/vehicles")
@CrossOrigin(origins = "*")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @GetMapping
    public ApiResponse<Map<String, Object>> getVehicles(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String plateNumber,
            @RequestParam(required = false) String owner,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String ownership,
            @RequestParam(required = false) Long villageId
    ) {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("plateNumber", plateNumber);
            params.put("owner", owner);
            params.put("type", type);
            params.put("ownership", ownership);
            params.put("villageId", villageId);
            Map<String, Object> result = vehicleService.getVehiclePage(page, pageSize, params);
            return ApiResponse.success("查询成功", result);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ApiResponse<Vehicle> getById(@PathVariable Long id) {
        try {
            Vehicle data = vehicleService.getById(id);
            if (data == null) return ApiResponse.notFound("车辆不存在");
            return ApiResponse.success("查询成功", data);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    @PostMapping
    public ApiResponse<Boolean> create(@RequestBody Vehicle vehicle) {
        try {
            if (vehicle.getBrand() == null || vehicle.getBrand().trim().isEmpty()) return ApiResponse.badRequest("品牌不能为空");
            if (vehicle.getModel() == null || vehicle.getModel().trim().isEmpty()) return ApiResponse.badRequest("型号不能为空");
            if (vehicle.getOwner() == null || vehicle.getOwner().trim().isEmpty()) return ApiResponse.badRequest("所有人不能为空");
            if (vehicle.getValue() == null) return ApiResponse.badRequest("评估价值不能为空");
            if (vehicle.getValue().compareTo(java.math.BigDecimal.ZERO) < 0) return ApiResponse.badRequest("评估价值不能为负数");
            boolean ok = vehicleService.create(vehicle);
            return ok ? ApiResponse.success("创建成功", true) : ApiResponse.error("创建失败");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("创建失败：" + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ApiResponse<Boolean> update(@PathVariable Long id, @RequestBody Vehicle vehicle) {
        try {
            vehicle.setId(id);
            boolean ok = vehicleService.update(vehicle);
            return ok ? ApiResponse.success("更新成功", true) : ApiResponse.error("更新失败");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("更新失败：" + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Boolean> delete(@PathVariable Long id) {
        try {
            boolean ok = vehicleService.delete(id);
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
            boolean ok = vehicleService.batchDelete(ids);
            return ok ? ApiResponse.success("批量删除成功", true) : ApiResponse.error("批量删除失败");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("批量删除失败：" + e.getMessage());
        }
    }

    @GetMapping("/statistics")
    public ApiResponse<Map<String, Object>> statistics(@RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> stats = vehicleService.statistics(villageId);
            return ApiResponse.success("统计成功", stats);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("统计失败：" + e.getMessage());
        }
    }
}


