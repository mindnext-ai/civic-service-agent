package com.zzys.controller;

import com.zzys.dto.request.UserCreateRequest;
import com.zzys.dto.request.UserUpdateRequest;
import com.zzys.entity.User;
import com.zzys.service.SysUserService;
import com.zzys.utils.GetCurrentUserUtils;
import com.zzys.utils.PermissionUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * 系统用户控制器
 */
@RestController
@RequestMapping("/users")
@Tag(name = "系统用户管理", description = "系统用户的增删改查操作")
public class SysUserController {

    @Autowired
    private SysUserService sysUserService;
    
    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;
    
    @Autowired
    private PermissionUtils permissionUtils;

    @PostMapping
    @Operation(summary = "创建用户", description = "创建新的系统用户")
    public ResponseEntity<Map<String, Object>> createUser(@Valid @RequestBody UserCreateRequest request) {
        try {
            // 获取当前登录用户
            User currentUser = getCurrentUserUtils.getCurrentUser();
            if (currentUser == null) {
                Map<String, Object> response = Map.of(
                    "code", 401,
                    "message", "未登录或登录已过期"
                );
                return ResponseEntity.status(401).body(response);
            }
            
            // 将UserCreateRequest转换为User对象
            User user = new User();
            user.setUsername(request.getUsername());
            user.setPassword(request.getPassword()); // 创建用户时密码是必填的
            user.setRealName(request.getRealName());
            user.setEmail(request.getEmail());
            user.setPhone(request.getPhone());
            user.setDepartmentId(request.getDepartmentId());
            user.setVillageId(request.getVillageId());
            user.setAuthoritys(request.getAuthoritys());
            
            // 转换角色字符串为枚举
            if (request.getRole() != null && !request.getRole().isEmpty()) {
                try {
                    User.UserRole role = User.UserRole.valueOf(request.getRole());
                    user.setRole(role);
                    
                    // 检查权限：管理员不能创建其他管理员或超级管理员
                    if (currentUser.getRole() == User.UserRole.ADMIN) {
                        if (role == User.UserRole.ADMIN || role == User.UserRole.SUPER_ADMIN) {
                            Map<String, Object> response = Map.of(
                                "code", 403,
                                "message", "您没有权限创建管理员或超级管理员"
                            );
                            return ResponseEntity.status(403).body(response);
                        }
                    }
                } catch (IllegalArgumentException e) {
                    Map<String, Object> response = Map.of(
                        "code", 400,
                        "message", "无效的用户角色: " + request.getRole()
                    );
                    return ResponseEntity.badRequest().body(response);
                }
            }
            
            // 转换状态字符串为枚举
            if (request.getStatus() != null && !request.getStatus().isEmpty()) {
                try {
                    user.setStatus(User.UserStatus.valueOf(request.getStatus()));
                } catch (IllegalArgumentException e) {
                    Map<String, Object> response = Map.of(
                        "code", 400,
                        "message", "无效的用户状态: " + request.getStatus()
                    );
                    return ResponseEntity.badRequest().body(response);
                }
            }
            
            User createdUser = sysUserService.createUser(user);
            Map<String, Object> response = Map.of(
                "code", 200,
                "message", "创建用户成功",
                "data", createdUser
            );
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, Object> response = Map.of(
                "code", 400,
                "message", "创建用户失败: " + e.getMessage()
            );
            return ResponseEntity.badRequest().body(response);
        } catch (Exception e) {
            Map<String, Object> response = Map.of(
                "code", 500,
                "message", "创建用户失败: " + e.getMessage()
            );
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新用户", description = "更新指定ID的用户信息")
    public ResponseEntity<Map<String, Object>> updateUser(
            @Parameter(description = "用户ID") @PathVariable Long id,
            @Valid @RequestBody UserUpdateRequest request) {
        try {
            // 获取当前登录用户
            User currentUser = getCurrentUserUtils.getCurrentUser();
            if (currentUser == null) {
                Map<String, Object> response = Map.of(
                    "code", 401,
                    "message", "未登录或登录已过期"
                );
                return ResponseEntity.status(401).body(response);
            }
            
            // 获取目标用户
            User targetUser = sysUserService.findById(id)
                    .orElseThrow(() -> new RuntimeException("用户不存在"));
            
            // 检查权限：是否可以管理该用户
            if (!permissionUtils.canManageUser(currentUser, targetUser)) {
                Map<String, Object> response = Map.of(
                    "code", 403,
                    "message", "您没有权限管理该用户"
                );
                return ResponseEntity.status(403).body(response);
            }
            
            // 将UserUpdateRequest转换为User对象
            User user = new User();
            user.setId(id);
            user.setUsername(request.getUsername());
            user.setPassword(request.getPassword()); // 可能为null，更新时会处理
            user.setRealName(request.getRealName());
            user.setEmail(request.getEmail());
            user.setPhone(request.getPhone());
            user.setDepartmentId(request.getDepartmentId());
            user.setVillageId(request.getVillageId());
            user.setAuthoritys(request.getAuthoritys());
            
            // 转换角色字符串为枚举
            if (request.getRole() != null && !request.getRole().isEmpty()) {
                try {
                    User.UserRole newRole = User.UserRole.valueOf(request.getRole());
                    
                    // 检查权限：管理员不能将用户角色设置为管理员或超级管理员
                    if (currentUser.getRole() == User.UserRole.ADMIN) {
                        if (newRole == User.UserRole.ADMIN || newRole == User.UserRole.SUPER_ADMIN) {
                            Map<String, Object> response = Map.of(
                                "code", 403,
                                "message", "您没有权限将用户设置为管理员或超级管理员"
                            );
                            return ResponseEntity.status(403).body(response);
                        }
                    }
                    
                    user.setRole(newRole);
                } catch (IllegalArgumentException e) {
                    Map<String, Object> response = Map.of(
                        "code", 400,
                        "message", "无效的用户角色: " + request.getRole()
                    );
                    return ResponseEntity.badRequest().body(response);
                }
            }
            
            // 转换状态字符串为枚举
            if (request.getStatus() != null && !request.getStatus().isEmpty()) {
                try {
                    user.setStatus(User.UserStatus.valueOf(request.getStatus()));
                } catch (IllegalArgumentException e) {
                    Map<String, Object> response = Map.of(
                        "code", 400,
                        "message", "无效的用户状态: " + request.getStatus()
                    );
                    return ResponseEntity.badRequest().body(response);
                }
            }
            
            User updatedUser = sysUserService.updateUser(user);
            Map<String, Object> response = Map.of(
                "code", 200,
                "message", "更新用户成功",
                "data", updatedUser
            );
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, Object> response = Map.of(
                "code", 400,
                "message", "更新用户失败: " + e.getMessage()
            );
            return ResponseEntity.badRequest().body(response);
        } catch (Exception e) {
            Map<String, Object> response = Map.of(
                "code", 500,
                "message", "更新用户信息失败: " + e.getMessage()
            );
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @GetMapping("/{id}")
    @Operation(summary = "获取用户详情", description = "根据ID获取用户详细信息")
    public ResponseEntity<User> getUserById(
            @Parameter(description = "用户ID") @PathVariable Long id) {
        Optional<User> user = sysUserService.findById(id);
        return user.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/username/{username}")
    @Operation(summary = "根据用户名获取用户", description = "根据用户名获取用户信息")
    public ResponseEntity<User> getUserByUsername(
            @Parameter(description = "用户名") @PathVariable String username) {
        Optional<User> user = sysUserService.findByUsername(username);
        return user.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "根据邮箱获取用户", description = "根据邮箱获取用户信息")
    public ResponseEntity<User> getUserByEmail(
            @Parameter(description = "邮箱") @PathVariable String email) {
        Optional<User> user = sysUserService.findByEmail(email);
        return user.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/phone/{phone}")
    @Operation(summary = "根据手机号获取用户", description = "根据手机号获取用户信息")
    public ResponseEntity<User> getUserByPhone(
            @Parameter(description = "手机号") @PathVariable String phone) {
        Optional<User> user = sysUserService.findByPhone(phone);
        return user.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除用户", description = "删除指定ID的用户（逻辑删除）")
    public ResponseEntity<Map<String, Object>> deleteUser(
            @Parameter(description = "用户ID") @PathVariable Long id) {
        try {
            // 获取当前登录用户
            User currentUser = getCurrentUserUtils.getCurrentUser();
            if (currentUser == null) {
                Map<String, Object> response = Map.of(
                    "code", 401,
                    "message", "未登录或登录已过期"
                );
                return ResponseEntity.status(401).body(response);
            }
            
            // 获取目标用户
            User targetUser = sysUserService.findById(id)
                    .orElseThrow(() -> new RuntimeException("用户不存在"));
            
            // 检查权限：是否可以管理该用户
            if (!permissionUtils.canManageUser(currentUser, targetUser)) {
                Map<String, Object> response = Map.of(
                    "code", 403,
                    "message", "您没有权限删除该用户"
                );
                return ResponseEntity.status(403).body(response);
            }
            
            sysUserService.deleteUser(id);
            Map<String, Object> response = Map.of(
                "code", 200,
                "message", "删除用户成功"
            );
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, Object> response = Map.of(
                "code", 400,
                "message", "删除用户失败: " + e.getMessage()
            );
            return ResponseEntity.badRequest().body(response);
        } catch (Exception e) {
            Map<String, Object> response = Map.of(
                "code", 500,
                "message", "删除用户失败: " + e.getMessage()
            );
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @DeleteMapping("/batch")
    @Operation(summary = "批量删除用户", description = "批量删除多个用户")
    public ResponseEntity<Map<String, Object>> deleteUsers(@RequestBody List<Long> ids) {
        try {
            // 获取当前登录用户
            User currentUser = getCurrentUserUtils.getCurrentUser();
            if (currentUser == null) {
                Map<String, Object> response = Map.of(
                    "code", 401,
                    "message", "未登录或登录已过期"
                );
                return ResponseEntity.status(401).body(response);
            }
            
            // 检查每个用户的权限
            for (Long id : ids) {
                User targetUser = sysUserService.findById(id)
                        .orElse(null);
                if (targetUser != null && !permissionUtils.canManageUser(currentUser, targetUser)) {
                    Map<String, Object> response = Map.of(
                        "code", 403,
                        "message", "您没有权限删除用户ID为 " + id + " 的用户"
                    );
                    return ResponseEntity.status(403).body(response);
                }
            }
            
            sysUserService.deleteUsers(ids);
            Map<String, Object> response = Map.of(
                "code", 200,
                "message", "批量删除用户成功"
            );
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, Object> response = Map.of(
                "code", 400,
                "message", "批量删除用户失败: " + e.getMessage()
            );
            return ResponseEntity.badRequest().body(response);
        } catch (Exception e) {
            Map<String, Object> response = Map.of(
                "code", 500,
                "message", "批量删除用户失败: " + e.getMessage()
            );
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @GetMapping
    @Operation(summary = "获取用户列表", description = "分页获取用户列表")
    public ResponseEntity<Map<String, Object>> getUsers(
            @RequestParam(required = false) String keyword,
            Pageable pageable) {
        Page<User> users;
        if (keyword != null && !keyword.trim().isEmpty()) {
            users = sysUserService.searchUsers(keyword, pageable);
        } else {
            users = sysUserService.getUsers(pageable);
        }
        Map<String, Object> response = Map.of(
            "code", 200,
            "message", "获取用户列表成功",
            "data", users.getContent(),
            "total", users.getTotalElements(),
            "page", users.getNumber() + 1,
            "size", users.getSize(),
            "totalPages", users.getTotalPages()
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/all")
    @Operation(summary = "获取所有用户", description = "获取所有用户列表")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = sysUserService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/role/{role}")
    @Operation(summary = "根据角色获取用户", description = "根据用户角色获取用户列表")
    public ResponseEntity<List<User>> getUsersByRole(
            @Parameter(description = "用户角色") @PathVariable User.UserRole role) {
        List<User> users = sysUserService.getUsersByRole(role);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/department/{departmentId}")
    @Operation(summary = "根据部门获取用户", description = "根据部门ID获取用户列表")
    public ResponseEntity<List<User>> getUsersByDepartmentId(
            @Parameter(description = "部门ID") @PathVariable Long departmentId) {
        List<User> users = sysUserService.getUsersByDepartmentId(departmentId);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/village/{villageId}")
    @Operation(summary = "根据村庄获取用户", description = "根据村庄ID获取用户列表")
    public ResponseEntity<List<User>> getUsersByVillageId(
            @Parameter(description = "村庄ID") @PathVariable Long villageId) {
        List<User> users = sysUserService.getUsersByVillageId(villageId);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "根据状态获取用户", description = "根据用户状态获取用户列表")
    public ResponseEntity<List<User>> getUsersByStatus(
            @Parameter(description = "用户状态") @PathVariable User.UserStatus status) {
        List<User> users = sysUserService.getUsersByStatus(status);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/search")
    @Operation(summary = "搜索用户", description = "根据真实姓名模糊搜索用户")
    public ResponseEntity<List<User>> searchUsers(
            @Parameter(description = "真实姓名") @RequestParam String realName) {
        List<User> users = sysUserService.searchUsersByRealName(realName);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/count")
    @Operation(summary = "统计用户数量", description = "获取用户总数")
    public ResponseEntity<Long> countUsers() {
        long count = sysUserService.countUsers();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/role/{role}")
    @Operation(summary = "根据角色统计用户数量", description = "根据用户角色统计用户数量")
    public ResponseEntity<Long> countUsersByRole(
            @Parameter(description = "用户角色") @PathVariable User.UserRole role) {
        long count = sysUserService.countUsersByRole(role);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/department/{departmentId}")
    @Operation(summary = "根据部门统计用户数量", description = "根据部门ID统计用户数量")
    public ResponseEntity<Long> countUsersByDepartmentId(
            @Parameter(description = "部门ID") @PathVariable Long departmentId) {
        long count = sysUserService.countUsersByDepartmentId(departmentId);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/village/{villageId}")
    @Operation(summary = "根据村庄统计用户数量", description = "根据村庄ID统计用户数量")
    public ResponseEntity<Long> countUsersByVillageId(
            @Parameter(description = "村庄ID") @PathVariable Long villageId) {
        long count = sysUserService.countUsersByVillageId(villageId);
        return ResponseEntity.ok(count);
    }

    @PostMapping("/{id}/reset-password")
    @Operation(summary = "重置密码", description = "重置指定用户的密码（管理员操作，不需要旧密码）")
    public ResponseEntity<Map<String, Object>> resetPassword(
            @Parameter(description = "用户ID") @PathVariable Long id,
            @Parameter(description = "新密码") @RequestParam String newPassword) {
        try {
            sysUserService.resetPassword(id, newPassword);
            Map<String, Object> response = Map.of(
                "code", 200,
                "message", "密码重置成功"
            );
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, Object> response = Map.of(
                "code", 400,
                "message", e.getMessage()
            );
            return ResponseEntity.badRequest().body(response);
        } catch (Exception e) {
            Map<String, Object> response = Map.of(
                "code", 500,
                "message", "重置密码失败: " + e.getMessage()
            );
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @PostMapping("/{id}/change-password")
    @Operation(summary = "修改密码", description = "修改指定用户的密码")
    public ResponseEntity<Map<String, Object>> changePassword(
            @Parameter(description = "用户ID") @PathVariable Long id,
            @Parameter(description = "旧密码") @RequestParam String oldPassword,
            @Parameter(description = "新密码") @RequestParam String newPassword) {
        try {
            sysUserService.changePassword(id, oldPassword, newPassword);
            Map<String, Object> response = Map.of(
                "code", 200,
                "message", "密码修改成功"
            );
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, Object> response = Map.of(
                "code", 400,
                "message", e.getMessage()
            );
            return ResponseEntity.badRequest().body(response);
        } catch (Exception e) {
            Map<String, Object> response = Map.of(
                "code", 500,
                "message", "修改密码失败: " + e.getMessage()
            );
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @PostMapping("/{id}/lock")
    @Operation(summary = "锁定用户", description = "锁定指定用户")
    public ResponseEntity<Void> lockUser(
            @Parameter(description = "用户ID") @PathVariable Long id) {
        try {
            sysUserService.lockUser(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/{id}/unlock")
    @Operation(summary = "解锁用户", description = "解锁指定用户")
    public ResponseEntity<Void> unlockUser(
            @Parameter(description = "用户ID") @PathVariable Long id) {
        try {
            sysUserService.unlockUser(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/{id}/activate")
    @Operation(summary = "激活用户", description = "激活指定用户")
    public ResponseEntity<Void> activateUser(
            @Parameter(description = "用户ID") @PathVariable Long id) {
        try {
            sysUserService.activateUser(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/{id}/disable")
    @Operation(summary = "禁用用户", description = "禁用指定用户")
    public ResponseEntity<Void> disableUser(
            @Parameter(description = "用户ID") @PathVariable Long id) {
        try {
            sysUserService.disableUser(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}/role")
    @Operation(summary = "更新用户角色", description = "更新指定用户的角色")
    public ResponseEntity<Map<String, Object>> updateUserRole(
            @Parameter(description = "用户ID") @PathVariable Long id,
            @RequestBody Map<String, String> request) {
        try {
            // 获取当前登录用户
            User currentUser = getCurrentUserUtils.getCurrentUser();
            if (currentUser == null) {
                Map<String, Object> response = Map.of(
                    "code", 401,
                    "message", "未登录或登录已过期"
                );
                return ResponseEntity.status(401).body(response);
            }
            
            // 获取目标用户
            User targetUser = sysUserService.findById(id)
                    .orElseThrow(() -> new RuntimeException("用户不存在"));
            
            // 检查权限：是否可以管理该用户
            if (!permissionUtils.canManageUser(currentUser, targetUser)) {
                Map<String, Object> response = Map.of(
                    "code", 403,
                    "message", "您没有权限修改该用户的角色"
                );
                return ResponseEntity.status(403).body(response);
            }
            
            String role = request.get("role");
            if (role == null || role.trim().isEmpty()) {
                Map<String, Object> response = Map.of(
                    "code", 400,
                    "message", "角色不能为空"
                );
                return ResponseEntity.badRequest().body(response);
            }
            
            // 检查权限：管理员不能将用户角色设置为管理员或超级管理员
            try {
                User.UserRole newRole = User.UserRole.valueOf(role);
                if (currentUser.getRole() == User.UserRole.ADMIN) {
                    if (newRole == User.UserRole.ADMIN || newRole == User.UserRole.SUPER_ADMIN) {
                        Map<String, Object> response = Map.of(
                            "code", 403,
                            "message", "您没有权限将用户设置为管理员或超级管理员"
                        );
                        return ResponseEntity.status(403).body(response);
                    }
                }
            } catch (IllegalArgumentException e) {
                Map<String, Object> response = Map.of(
                    "code", 400,
                    "message", "无效的用户角色: " + role
                );
                return ResponseEntity.badRequest().body(response);
            }
            
            User updatedUser = sysUserService.updateUserRole(id, role);
            Map<String, Object> response = Map.of(
                "code", 200,
                "message", "更新用户角色成功",
                "data", updatedUser
            );
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, Object> response = Map.of(
                "code", 400,
                "message", "更新用户角色失败: " + e.getMessage()
            );
            return ResponseEntity.badRequest().body(response);
        } catch (Exception e) {
            Map<String, Object> response = Map.of(
                "code", 500,
                "message", "更新用户角色失败"
            );
            return ResponseEntity.internalServerError().body(response);
        }
    }
}
