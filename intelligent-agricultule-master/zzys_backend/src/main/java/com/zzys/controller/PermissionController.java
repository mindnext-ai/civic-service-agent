package com.zzys.controller;

import com.zzys.common.dto.ApiResponse;
import com.zzys.dto.PermissionRequest;
import com.zzys.dto.PermissionResponse;
import com.zzys.entity.SysUserPermission;
import com.zzys.service.PermissionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 权限管理控制器
 */
@RestController
@RequestMapping("/api/permissions")
@CrossOrigin(origins = "*")
public class PermissionController {

    @Autowired
    private PermissionService permissionService;

    /**
     * 授予权限
     */
    @PostMapping("/grant")
    public ApiResponse<PermissionResponse> grantPermission(@Valid @RequestBody PermissionRequest request) {
        try {
            PermissionResponse response = permissionService.grantPermission(request);
            return ApiResponse.success(response, "权限授予成功");
        } catch (Exception e) {
            return ApiResponse.error("权限授予失败: " + e.getMessage());
        }
    }

    /**
     * 撤销权限
     */
    @DeleteMapping("/{permissionId}")
    public ApiResponse<Void> revokePermission(@PathVariable Long permissionId) {
        try {
            permissionService.revokePermission(permissionId);
            return ApiResponse.success(null, "权限撤销成功");
        } catch (Exception e) {
            return ApiResponse.error("权限撤销失败: " + e.getMessage());
        }
    }

    /**
     * 更新权限状态
     */
    @PutMapping("/{permissionId}/status")
    public ApiResponse<PermissionResponse> updatePermissionStatus(
            @PathVariable Long permissionId,
            @RequestParam SysUserPermission.PermissionStatus status) {
        try {
            PermissionResponse response = permissionService.updatePermissionStatus(permissionId, status);
            return ApiResponse.success(response, "权限状态更新成功");
        } catch (Exception e) {
            return ApiResponse.error("权限状态更新失败: " + e.getMessage());
        }
    }

    /**
     * 根据ID获取权限详情
     */
    @GetMapping("/{permissionId}")
    public ApiResponse<PermissionResponse> getPermissionById(@PathVariable Long permissionId) {
        try {
            PermissionResponse response = permissionService.getPermissionById(permissionId);
            return ApiResponse.success(response);
        } catch (Exception e) {
            return ApiResponse.error("获取权限详情失败: " + e.getMessage());
        }
    }

    /**
     * 获取用户权限列表
     */
    @GetMapping("/user/{userId}")
    public ApiResponse<List<PermissionResponse>> getUserPermissions(@PathVariable Long userId) {
        try {
            List<PermissionResponse> permissions = permissionService.getUserPermissions(userId);
            return ApiResponse.success(permissions);
        } catch (Exception e) {
            return ApiResponse.error("获取用户权限失败: " + e.getMessage());
        }
    }

    /**
     * 分页查询权限列表
     */
    @GetMapping
    public ApiResponse<Page<PermissionResponse>> getPermissions(Pageable pageable) {
        try {
            Page<PermissionResponse> permissions = permissionService.getPermissions(pageable);
            return ApiResponse.success(permissions);
        } catch (Exception e) {
            return ApiResponse.error("查询权限列表失败: " + e.getMessage());
        }
    }

    /**
     * 检查用户是否有部门权限
     */
    @GetMapping("/check/department")
    public ApiResponse<Boolean> checkDepartmentPermission(
            @RequestParam Long userId,
            @RequestParam Long departmentId) {
        try {
            boolean hasPermission = permissionService.hasDepartmentPermission(userId, departmentId);
            return ApiResponse.success(hasPermission);
        } catch (Exception e) {
            return ApiResponse.error("检查部门权限失败: " + e.getMessage());
        }
    }

    /**
     * 检查用户是否有村庄权限
     */
    @GetMapping("/check/village")
    public ApiResponse<Boolean> checkVillagePermission(
            @RequestParam Long userId,
            @RequestParam Long villageId) {
        try {
            boolean hasPermission = permissionService.hasVillagePermission(userId, villageId);
            return ApiResponse.success(hasPermission);
        } catch (Exception e) {
            return ApiResponse.error("检查村庄权限失败: " + e.getMessage());
        }
    }

    /**
     * 检查用户是否有文件查看权限
     */
    @GetMapping("/check/file-view")
    public ApiResponse<Boolean> checkFileViewPermission(@RequestParam Long userId) {
        try {
            boolean hasPermission = permissionService.hasFileViewPermission(userId);
            return ApiResponse.success(hasPermission);
        } catch (Exception e) {
            return ApiResponse.error("检查文件查看权限失败: " + e.getMessage());
        }
    }

    /**
     * 检查用户是否有用户信息修改权限
     */
    @GetMapping("/check/user-edit")
    public ApiResponse<Boolean> checkUserEditPermission(@RequestParam Long userId) {
        try {
            boolean hasPermission = permissionService.hasUserEditPermission(userId);
            return ApiResponse.success(hasPermission);
        } catch (Exception e) {
            return ApiResponse.error("检查用户信息修改权限失败: " + e.getMessage());
        }
    }
}
