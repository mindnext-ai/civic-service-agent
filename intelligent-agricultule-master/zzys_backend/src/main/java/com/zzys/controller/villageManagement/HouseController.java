package com.zzys.controller.villageManagement;

import com.zzys.common.dto.ApiResponse;
import com.zzys.entity.House;
import com.zzys.service.HouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/houses")
@CrossOrigin(origins = "*")
public class HouseController {

    @Autowired
    private HouseService houseService;

    @GetMapping
    public ApiResponse<Map<String, Object>> getHouses(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String address,
            @RequestParam(required = false) String owner,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String structure,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("address", address);
            params.put("owner", owner);
            params.put("type", type);
            params.put("structure", structure);
            params.put("status", status);
            params.put("villageId", villageId);
            Map<String, Object> result = houseService.getHousePage(page, pageSize, params);
            return ApiResponse.success("查询成功", result);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ApiResponse<House> getById(@PathVariable Long id) {
        try {
            House house = houseService.getById(id);
            if (house == null) return ApiResponse.notFound("房屋不存在");
            return ApiResponse.success("查询成功", house);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败：" + e.getMessage());
        }
    }

    @PostMapping
    public ApiResponse<Boolean> create(@RequestBody House house) {
        try {
            if (house.getAddress() == null || house.getAddress().trim().isEmpty()) {
                return ApiResponse.badRequest("房屋地址不能为空");
            }
            if (house.getOwner() == null || house.getOwner().trim().isEmpty()) {
                return ApiResponse.badRequest("户主不能为空");
            }
            if (house.getPhone() == null || house.getPhone().trim().isEmpty()) {
                return ApiResponse.badRequest("联系电话不能为空");
            }
            boolean ok = houseService.create(house);
            return ok ? ApiResponse.success("创建成功", true) : ApiResponse.error("创建失败");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("创建失败：" + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ApiResponse<Boolean> update(@PathVariable Long id, @RequestBody House house) {
        try {
            house.setId(id);
            boolean ok = houseService.update(house);
            return ok ? ApiResponse.success("更新成功", true) : ApiResponse.error("更新失败");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("更新失败：" + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Boolean> delete(@PathVariable Long id) {
        try {
            boolean ok = houseService.delete(id);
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
            boolean ok = houseService.batchDelete(ids);
            return ok ? ApiResponse.success("批量删除成功", true) : ApiResponse.error("批量删除失败");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("批量删除失败：" + e.getMessage());
        }
    }

    @GetMapping("/statistics")
    public ApiResponse<Map<String, Object>> statistics(@RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> stats = houseService.statistics(villageId);
            return ApiResponse.success("统计成功", stats);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("统计失败：" + e.getMessage());
        }
    }
}


