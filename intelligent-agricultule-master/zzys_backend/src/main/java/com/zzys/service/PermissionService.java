package com.zzys.service;

import com.zzys.dto.PermissionRequest;
import com.zzys.dto.PermissionResponse;
import com.zzys.entity.SysUserPermission;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 权限服务接口
 */
public interface PermissionService {
    
    /**
     * 授予权限
     */
    PermissionResponse grantPermission(PermissionRequest request);
    
    /**
     * 撤销权限
     */
    void revokePermission(Long permissionId);
    
    /**
     * 更新权限状态
     */
    PermissionResponse updatePermissionStatus(Long permissionId, SysUserPermission.PermissionStatus status);
    
    /**
     * 根据ID获取权限
     */
    PermissionResponse getPermissionById(Long id);
    
    /**
     * 获取用户权限列表
     */
    List<PermissionResponse> getUserPermissions(Long userId);
    
    /**
     * 分页查询权限
     */
    Page<PermissionResponse> getPermissions(Pageable pageable);
    
    /**
     * 检查用户是否有部门权限
     */
    boolean hasDepartmentPermission(Long userId, Long departmentId);
    
    /**
     * 检查用户是否有村庄权限
     */
    boolean hasVillagePermission(Long userId, Long villageId);
    
    /**
     * 检查用户是否有文件查看权限
     */
    boolean hasFileViewPermission(Long userId);
    
    /**
     * 检查用户是否有用户信息修改权限
     */
    boolean hasUserEditPermission(Long userId);
}
