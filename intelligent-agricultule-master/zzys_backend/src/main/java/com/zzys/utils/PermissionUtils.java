package com.zzys.utils;

import com.zzys.entity.SysUserPermission;
import com.zzys.entity.User;
import com.zzys.service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 权限验证工具类
 * 提供各种权限检查的便捷方法
 */
@Component
public class PermissionUtils {

    @Autowired
    private PermissionService permissionService;

    /**
     * 检查用户是否为超级管理员
     */
    public boolean isSuperAdmin(User user) {
        return user != null && user.getRole() == User.UserRole.SUPER_ADMIN;
    }

    /**
     * 检查用户是否为管理员
     */
    public boolean isAdmin(User user) {
        return user != null && (user.getRole() == User.UserRole.ADMIN || user.getRole() == User.UserRole.SUPER_ADMIN);
    }

    /**
     * 检查用户是否为镇级部门管理员
     */
    public boolean isTownAdmin(User user) {
        return user != null && user.getRole() == User.UserRole.TOWN_ADMIN;
    }

    /**
     * 检查用户是否为部门成员
     */
    public boolean isDepartmentMember(User user) {
        return user != null && user.getRole() == User.UserRole.DEPARTMENT_MEMBER;
    }

    /**
     * 检查用户是否为村级管理员
     */
    public boolean isVillageAdmin(User user) {
        return user != null && user.getRole() == User.UserRole.VILLAGE_ADMIN;
    }

    /**
     * 检查用户是否可以管理用户信息
     * 超级管理员可以管理所有用户，管理员可以管理普通用户
     */
    public boolean canManageUser(User currentUser, User targetUser) {
        if (currentUser == null || targetUser == null) {
            return false;
        }

        // 不能管理自己（通过其他方式管理）
        if (currentUser.getId().equals(targetUser.getId())) {
            return false;
        }

        // 超级管理员可以管理所有用户
        if (isSuperAdmin(currentUser)) {
            return true;
        }

        // 管理员（ADMIN）不能管理其他管理员（ADMIN）和超级管理员（SUPER_ADMIN）
        if (currentUser.getRole() == User.UserRole.ADMIN) {
            // 管理员只能管理部门成员和镇级部门管理员
            if (targetUser.getRole() == User.UserRole.DEPARTMENT_MEMBER 
                || targetUser.getRole() == User.UserRole.TOWN_ADMIN
                || targetUser.getRole() == User.UserRole.VILLAGE_ADMIN) {
                return true;
            }
            // 明确禁止管理其他管理员和超级管理员
            return false;
        }

        // 镇级部门管理员可以管理本镇的部门成员
        if (isTownAdmin(currentUser) && targetUser.getDepartmentId() != null
            && targetUser.getDepartmentId().equals(currentUser.getDepartmentId())
            && targetUser.getRole() == User.UserRole.DEPARTMENT_MEMBER) {
            return true;
        }

        // 部门成员可以管理本部门的用户（如果有权限）
        if (isDepartmentMember(currentUser) && targetUser.getDepartmentId() != null 
            && targetUser.getDepartmentId().equals(currentUser.getDepartmentId())) {
            return true;
        }

        // 村级管理员可以管理本村的用户
        if (isVillageAdmin(currentUser) && targetUser.getVillageId() != null 
            && targetUser.getVillageId().equals(currentUser.getVillageId())) {
            return true;
        }

        return false;
    }

    /**
     * 检查用户是否可以查看系统数据文件
     * 根据用户的权限类型和具体权限进行判断
     */
    public boolean canViewSystemFiles(User user) {
        if (user == null) {
            return false;
        }

        // 超级管理员和管理员可以查看所有文件
        if (isAdmin(user)) {
            return true;
        }

        // 检查用户是否有任何有效权限
        return permissionService.hasFileViewPermission(user.getId()) || 
               permissionService.hasUserEditPermission(user.getId());
    }

    /**
     * 检查用户是否可以查看指定部门的文件
     */
    public boolean canViewDepartmentFiles(User user, Long departmentId) {
        if (user == null || departmentId == null) {
            return false;
        }

        // 超级管理员可以查看所有文件
        if (isSuperAdmin(user)) {
            return true;
        }

        // 管理员可以查看所有文件
        if (isAdmin(user)) {
            return true;
        }

        // 检查用户是否有该部门的权限
        return permissionService.hasDepartmentPermission(user.getId(), departmentId);
    }

    /**
     * 检查用户是否可以查看指定村庄的文件
     */
    public boolean canViewVillageFiles(User user, Long villageId) {
        if (user == null || villageId == null) {
            return false;
        }

        // 超级管理员可以查看所有文件
        if (isSuperAdmin(user)) {
            return true;
        }

        // 管理员可以查看所有文件
        if (isAdmin(user)) {
            return true;
        }

        // 检查用户是否有该村庄的权限
        return permissionService.hasVillagePermission(user.getId(), villageId);
    }

    /**
     * 检查用户是否可以使用指定部门的功能
     */
    public boolean canUseDepartmentFunction(User user, Long departmentId) {
        if (user == null || departmentId == null) {
            return false;
        }

        // 超级管理员可以使用所有功能
        if (isSuperAdmin(user)) {
            return true;
        }

        // 管理员可以使用所有功能
        if (isAdmin(user)) {
            return true;
        }

        // 镇级部门管理员可以使用所有镇级功能
        if (isTownAdmin(user)) {
            return true;
        }

        // 检查用户是否有该部门的权限
        return permissionService.hasDepartmentPermission(user.getId(), departmentId);
    }

    /**
     * 检查用户是否可以使用村级管理功能
     */
    public boolean canUseVillageManagement(User user, Long villageId) {
        if (user == null || villageId == null) {
            return false;
        }

        // 超级管理员可以使用所有功能
        if (isSuperAdmin(user)) {
            return true;
        }

        // 管理员可以使用所有功能
        if (isAdmin(user)) {
            return true;
        }

        // 检查用户是否有该村庄的权限
        return permissionService.hasVillagePermission(user.getId(), villageId);
    }

    /**
     * 检查用户是否可以管理权限
     */
    public boolean canManagePermissions(User user) {
        if (user == null) {
            return false;
        }

        // 只有超级管理员和管理员可以管理权限
        return isAdmin(user);
    }

    /**
     * 检查用户是否可以授予权限
     */
    public boolean canGrantPermission(User currentUser, Long targetUserId, SysUserPermission.PermissionType permissionType) {
        if (currentUser == null || targetUserId == null || permissionType == null) {
            return false;
        }

        // 超级管理员可以授予所有权限
        if (isSuperAdmin(currentUser)) {
            return true;
        }

        // 管理员可以授予权限，但有限制
        if (isAdmin(currentUser)) {
            // 管理员不能授予超级管理员权限
            // 这里可以根据具体业务需求添加更多限制
            return true;
        }

        return false;
    }

    /**
     * 检查用户是否可以撤销权限
     */
    public boolean canRevokePermission(User currentUser, Long targetUserId) {
        if (currentUser == null || targetUserId == null) {
            return false;
        }

        // 超级管理员可以撤销所有权限
        if (isSuperAdmin(currentUser)) {
            return true;
        }

        // 管理员可以撤销权限
        if (isAdmin(currentUser)) {
            return true;
        }

        return false;
    }

    /**
     * 获取用户可访问的部门列表
     */
    public List<Long> getUserAccessibleDepartments(User user) {
        if (user == null) {
            return List.of();
        }

        // 超级管理员可以访问所有部门
        if (isSuperAdmin(user)) {
            // 这里应该返回所有部门ID，需要注入部门服务
            return List.of();
        }

        // 管理员可以访问所有部门
        if (isAdmin(user)) {
            // 这里应该返回所有部门ID，需要注入部门服务
            return List.of();
        }

        // 普通用户只能访问有权限的部门
        return List.of(); // 简化处理
    }

    /**
     * 获取用户可访问的村庄列表
     */
    public List<Long> getUserAccessibleVillages(User user) {
        if (user == null) {
            return List.of();
        }

        // 超级管理员可以访问所有村庄
        if (isSuperAdmin(user)) {
            // 这里应该返回所有村庄ID，需要注入村庄服务
            return List.of();
        }

        // 管理员可以访问所有村庄
        if (isAdmin(user)) {
            // 这里应该返回所有村庄ID，需要注入村庄服务
            return List.of();
        }

        // 普通用户只能访问有权限的村庄
        return List.of(); // 简化处理
    }

    /**
     * 检查用户是否有任何管理权限
     */
    public boolean hasAnyManagementPermission(User user) {
        if (user == null) {
            return false;
        }

        // 超级管理员和管理员有所有管理权限
        if (isAdmin(user)) {
            return true;
        }

        // 检查是否有部门管理权限
        if (permissionService.hasDepartmentPermission(user.getId(), 1L)) { // 简化处理
            return true;
        }

        // 检查是否有村级管理权限
        if (permissionService.hasVillagePermission(user.getId(), 1L)) { // 简化处理
            return true;
        }

        return false;
    }

    /**
     * 检查用户是否可以编辑用户信息
     */
    public boolean canEditUserInfo(User currentUser, User targetUser) {
        if (currentUser == null || targetUser == null) {
            return false;
        }

        // 用户可以编辑自己的信息
        if (currentUser.getId().equals(targetUser.getId())) {
            return true;
        }

        // 检查是否有管理权限
        return canManageUser(currentUser, targetUser);
    }

    /**
     * 检查用户是否可以查看用户信息
     */
    public boolean canViewUserInfo(User currentUser, User targetUser) {
        if (currentUser == null || targetUser == null) {
            return false;
        }

        // 用户可以查看自己的信息
        if (currentUser.getId().equals(targetUser.getId())) {
            return true;
        }

        // 超级管理员和管理员可以查看所有用户信息
        if (isAdmin(currentUser)) {
            return true;
        }

        // 镇级部门管理员可以查看本镇用户信息
        if (isTownAdmin(currentUser)) {
            return true;
        }

        // 部门成员可以查看本部门用户信息
        if (isDepartmentMember(currentUser) && targetUser.getDepartmentId() != null 
            && targetUser.getDepartmentId().equals(currentUser.getDepartmentId())) {
            return true;
        }

        // 村级管理员可以查看本村用户信息
        if (isVillageAdmin(currentUser) && targetUser.getVillageId() != null 
            && targetUser.getVillageId().equals(currentUser.getVillageId())) {
            return true;
        }

        return false;
    }

    /**
     * 检查用户是否拥有指定部门的权限
     */
    public boolean hasDepartmentPermission(Long userId, Long departmentId) {
        if (userId == null || departmentId == null) {
            return false;
        }
        return permissionService.hasDepartmentPermission(userId, departmentId);
    }

    /**
     * 检查用户是否拥有指定村庄的权限
     */
    public boolean hasVillagePermission(Long userId, Long villageId) {
        if (userId == null || villageId == null) {
            return false;
        }
        return permissionService.hasVillagePermission(userId, villageId);
    }

    /**
     * 检查用户是否拥有文件查看权限
     */
    public boolean hasFileViewPermission(Long userId) {
        if (userId == null) {
            return false;
        }
        return permissionService.hasFileViewPermission(userId);
    }

    /**
     * 检查用户是否拥有用户信息修改权限
     */
    public boolean hasUserEditPermission(Long userId) {
        if (userId == null) {
            return false;
        }
        return permissionService.hasUserEditPermission(userId);
    }

    /**
     * 检查用户是否拥有指定类型的全局权限
     */
    public boolean hasGlobalPermission(Long userId, SysUserPermission.PermissionType permissionType) {
        if (userId == null || permissionType == null) {
            return false;
        }
        if (permissionType == SysUserPermission.PermissionType.FILE_VIEW) {
            return permissionService.hasFileViewPermission(userId);
        } else if (permissionType == SysUserPermission.PermissionType.USER_EDIT) {
            return permissionService.hasUserEditPermission(userId);
        }
        return false;
    }

    /**
     * 获取用户可访问的部门列表（通过用户ID）
     */
    public List<Long> getUserAccessibleDepartments(Long userId) {
        if (userId == null) {
            return List.of();
        }
        return List.of(); // 简化处理
    }

    /**
     * 获取用户可访问的村庄列表（通过用户ID）
     */
    public List<Long> getUserAccessibleVillages(Long userId) {
        if (userId == null) {
            return List.of();
        }
        return List.of(); // 简化处理
    }
}
