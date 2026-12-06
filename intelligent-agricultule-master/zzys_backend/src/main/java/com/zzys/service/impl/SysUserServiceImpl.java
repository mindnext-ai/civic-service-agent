package com.zzys.service.impl;

import com.zzys.entity.User;
import com.zzys.repository.SysUserRepository;
import com.zzys.service.SysUserService;
import com.zzys.service.LoginLogService;
import com.zzys.dto.request.LoginRequest;
import com.zzys.dto.response.LoginResponse;
import com.zzys.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * 系统用户服务实现类
 */
@Service
@Transactional
public class SysUserServiceImpl implements SysUserService {

    @Autowired
    private SysUserRepository sysUserRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private LoginLogService loginLogService;

    @Override
    public User createUser(User user) {
        // 检查用户名是否已存在
        if (existsByUsername(user.getUsername())) {
            throw new RuntimeException("用户名已存在");
        }

        // 检查邮箱是否已存在
        if (user.getEmail() != null && existsByEmail(user.getEmail())) {
            throw new RuntimeException("邮箱已存在");
        }

        // 检查手机号是否已存在
        if (user.getPhone() != null && existsByPhone(user.getPhone())) {
            throw new RuntimeException("手机号已存在");
        }

        // 加密密码
        if (user.getPassword() != null) {
            user.setPassword(encodePassword(user.getPassword()));
        }

        // 设置默认值
        if (user.getStatus() == null) {
            user.setStatus(User.UserStatus.ACTIVE);
        }
        if (user.getRole() == null) {
            user.setRole(User.UserRole.DEPARTMENT_MEMBER);
        }
        if (user.getLoginCount() == null) {
            user.setLoginCount(0);
        }

        return sysUserRepository.save(user);
    }

    @Override
    public User updateUser(User user) {
        // 检查用户是否存在
        User existingUser = sysUserRepository.findById(user.getId())
                .orElseThrow(() -> new RuntimeException("用户不存在"));

        // 检查用户名是否被其他用户使用（如果用户名有变化）
        if (user.getUsername() != null && !user.getUsername().equals(existingUser.getUsername()) && existsByUsername(user.getUsername())) {
            throw new RuntimeException("用户名已被其他用户使用");
        }

        // 检查邮箱是否被其他用户使用（如果邮箱有变化）
        if (user.getEmail() != null && !user.getEmail().equals(existingUser.getEmail()) && existsByEmail(user.getEmail())) {
            throw new RuntimeException("邮箱已被其他用户使用");
        }

        // 检查手机号是否被其他用户使用（如果手机号有变化）
        if (user.getPhone() != null && !user.getPhone().equals(existingUser.getPhone()) && existsByPhone(user.getPhone())) {
            throw new RuntimeException("手机号已被其他用户使用");
        }

        // 只更新允许更新的字段，保持其他字段不变
        if (user.getRealName() != null) {
            existingUser.setRealName(user.getRealName());
        }
        if (user.getEmail() != null) {
            existingUser.setEmail(user.getEmail());
        }
        if (user.getPhone() != null) {
            existingUser.setPhone(user.getPhone());
        }
        if (user.getGender() != null) {
            existingUser.setGender(user.getGender());
        }
        if (user.getBirthDate() != null) {
            existingUser.setBirthDate(user.getBirthDate());
        }
        if (user.getAddress() != null) {
            existingUser.setAddress(user.getAddress());
        }
        if (user.getAvatar() != null) {
            existingUser.setAvatar(user.getAvatar());
        }
        // departmentId 和 villageId 需要特殊处理：允许设置为 null 来清空关联
        // 由于无法区分"未提供"和"提供 null"，我们总是更新这两个字段
        // 如果前端明确要设置为 null，会传递 null 值
        existingUser.setDepartmentId(user.getDepartmentId());
        existingUser.setVillageId(user.getVillageId());
        if (user.getStatus() != null) {
            existingUser.setStatus(user.getStatus());
        }
        if (user.getRole() != null) {
            // 验证角色是否有效（枚举中已移除USER，如果数据库中有旧数据需要迁移）
            User.UserRole newRole = user.getRole();
            // 验证角色是否在有效枚举值中
            boolean isValidRole = newRole == User.UserRole.SUPER_ADMIN ||
                                 newRole == User.UserRole.ADMIN ||
                                 newRole == User.UserRole.TOWN_ADMIN ||
                                 newRole == User.UserRole.DEPARTMENT_MEMBER ||
                                 newRole == User.UserRole.VILLAGE_ADMIN;
            
            if (!isValidRole) {
                throw new RuntimeException("无效的用户角色: " + newRole + "。有效角色为: SUPER_ADMIN, ADMIN, TOWN_ADMIN, DEPARTMENT_MEMBER, VILLAGE_ADMIN");
            }
            existingUser.setRole(newRole);
        }
        if (user.getAuthoritys() != null) {
            existingUser.setAuthoritys(user.getAuthoritys());
        }

        // 如果密码不为空，则加密密码
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            existingUser.setPassword(encodePassword(user.getPassword()));
        }

        // 更新修改时间
        existingUser.setUpdatedTime(java.time.LocalDateTime.now());

        return sysUserRepository.save(existingUser);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> findById(Long id) {
        return sysUserRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> findByUsername(String username) {
        return sysUserRepository.findByUsernameAndIsDeletedFalse(username);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> findByEmail(String email) {
        return sysUserRepository.findByEmailAndIsDeletedFalse(email);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> findByPhone(String phone) {
        return sysUserRepository.findByPhoneAndIsDeletedFalse(phone);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> findByIdCard(String idCard) {
        // 这里需要根据实际需求实现，可能需要添加身份证号字段到用户表
        return Optional.empty();
    }

    @Override
    public void deleteUser(Long id) {
        User user = sysUserRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        user.setIsDeleted(true);
        sysUserRepository.save(user);
    }

    @Override
    public void deleteUsers(List<Long> ids) {
        List<User> users = sysUserRepository.findAllById(ids);
        for (User user : users) {
            user.setIsDeleted(true);
        }
        sysUserRepository.saveAll(users);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return sysUserRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<User> getUsers(Pageable pageable) {
        return sysUserRepository.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<User> searchUsers(String keyword, Pageable pageable) {
        return sysUserRepository.searchUsers(keyword, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> getUsersByRole(User.UserRole role) {
        return sysUserRepository.findByRoleAndIsDeletedFalse(role);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> getUsersByDepartmentId(Long departmentId) {
        return sysUserRepository.findByDepartmentIdAndIsDeletedFalse(departmentId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> getUsersByVillageId(Long villageId) {
        return sysUserRepository.findByVillageIdAndIsDeletedFalse(villageId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> getUsersByStatus(User.UserStatus status) {
        return sysUserRepository.findByStatusAndIsDeletedFalse(status);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> searchUsersByRealName(String realName) {
        return sysUserRepository.findByRealNameContaining(realName);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByUsername(String username) {
        return sysUserRepository.existsByUsernameAndIsDeletedFalse(username);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        return sysUserRepository.existsByEmailAndIsDeletedFalse(email);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByPhone(String phone) {
        return sysUserRepository.existsByPhoneAndIsDeletedFalse(phone);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByIdCard(String idCard) {
        // 这里需要根据实际需求实现
        return false;
    }

    @Override
    @Transactional(readOnly = true)
    public long countUsers() {
        return sysUserRepository.countActiveUsers();
    }

    @Override
    @Transactional(readOnly = true)
    public long countUsersByRole(User.UserRole role) {
        return sysUserRepository.countByRole(role);
    }

    @Override
    @Transactional(readOnly = true)
    public long countUsersByDepartmentId(Long departmentId) {
        return sysUserRepository.countByDepartmentId(departmentId);
    }

    @Override
    @Transactional(readOnly = true)
    public long countUsersByVillageId(Long villageId) {
        return sysUserRepository.countByVillageId(villageId);
    }

    @Override
    public void updateLastLoginTime(Long userId) {
        User user = sysUserRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        user.setLastLoginTime(LocalDateTime.now());
        sysUserRepository.save(user);
    }

    @Override
    public void incrementLoginCount(Long userId) {
        User user = sysUserRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        user.setLoginCount(user.getLoginCount() + 1);
        sysUserRepository.save(user);
    }

    @Override
    public void resetPassword(Long userId, String newPassword) {
        User user = sysUserRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        user.setPassword(encodePassword(newPassword));
        sysUserRepository.save(user);
    }

    @Override
    public void changePassword(Long userId, String oldPassword, String newPassword) {
        User user = sysUserRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        
        // 验证旧密码
        if (!validatePassword(oldPassword, user.getPassword())) {
            throw new RuntimeException("旧密码不正确");
        }
        
        user.setPassword(encodePassword(newPassword));
        sysUserRepository.save(user);
    }

    @Override
    public void lockUser(Long userId) {
        User user = sysUserRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        user.setStatus(User.UserStatus.LOCKED);
        sysUserRepository.save(user);
    }

    @Override
    public void unlockUser(Long userId) {
        User user = sysUserRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        user.setStatus(User.UserStatus.ACTIVE);
        sysUserRepository.save(user);
    }

    @Override
    public void activateUser(Long userId) {
        User user = sysUserRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        user.setStatus(User.UserStatus.ACTIVE);
        sysUserRepository.save(user);
    }

    @Override
    public void disableUser(Long userId) {
        User user = sysUserRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        user.setStatus(User.UserStatus.DISABLED);
        sysUserRepository.save(user);
    }

    @Override
    public boolean validatePassword(String rawPassword, String encodedPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }

    @Override
    public String encodePassword(String rawPassword) {
        return passwordEncoder.encode(rawPassword);
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        return login(request, "unknown", "unknown");
    }
    
    @Override
    public LoginResponse login(LoginRequest request, String ipAddress, String userAgent) {
        
        try {
            // 根据用户名查找用户
            User user = findByUsername(request.getUsername())
                    .orElseThrow(() -> {
                        // 记录登录失败（用户名不存在）
                        recordLoginFailure(request.getUsername());
                        loginLogService.recordFailedLogin(request.getUsername(), ipAddress, userAgent, "用户名不存在");
                        return new RuntimeException("用户名或密码错误");
                    });

            // 检查账户是否被锁定
            if (isAccountLocked(user)) {
                loginLogService.recordFailedLogin(user.getUsername(), ipAddress, userAgent, "账户被锁定");
                throw new RuntimeException("账户已被锁定，请稍后再试或联系管理员");
            }

            // 验证密码
            if (!validatePassword(request.getPassword(), user.getPassword())) {
                // 记录登录失败
                recordLoginFailure(request.getUsername());
                loginLogService.recordFailedLogin(user.getUsername(), ipAddress, userAgent, "密码错误");
                throw new RuntimeException("用户名或密码错误");
            }

            // 检查用户状态
            if (user.getStatus() != User.UserStatus.ACTIVE) {
                String statusMessage = getStatusMessage(user.getStatus());
                loginLogService.recordFailedLogin(user.getUsername(), ipAddress, userAgent, "账户状态异常: " + statusMessage);
                throw new RuntimeException("用户账号" + statusMessage);
            }

            // 登录成功，重置失败次数
            resetLoginFailureCount(user.getId());

            // 更新登录信息
            updateLastLoginTime(user.getId());
            incrementLoginCount(user.getId());

            // 记录成功登录日志
            loginLogService.recordSuccessfulLogin(user.getId(), user.getUsername(), ipAddress, userAgent);

            // 生成JWT token
            String token = jwtUtils.generateToken(
                user.getUsername(), 
                user.getId(), 
                user.getRole() != null ? user.getRole().name() : "USER"
            );

            // 创建登录响应
            LoginResponse response = new LoginResponse();
            response.setToken(token);
            response.setTokenType("Bearer");
            response.setExpiresIn(86400L); // 24小时，与配置文件中的expiration保持一致
            response.setExpiresAt(LocalDateTime.now().plusHours(24));
            response.setUser(user); // 向后兼容
            response.setUserInfo(new LoginResponse.UserInfo(user));
            response.setMessage("登录成功");

            return response;
        } catch (RuntimeException e) {
            // 重新抛出业务异常
            throw e;
        } catch (Exception e) {
            // 记录系统异常
            loginLogService.recordFailedLogin(request.getUsername(), ipAddress, userAgent, "系统错误: " + e.getMessage());
            throw new RuntimeException("登录过程中发生系统错误，请稍后重试");
        }
    }

    /**
     * 获取用户状态描述信息
     */
    private String getStatusMessage(User.UserStatus status) {
        switch (status) {
            case INACTIVE:
                return "未激活，请联系管理员";
            case DISABLED:
                return "已被禁用，请联系管理员";
            case LOCKED:
                return "已被锁定，请联系管理员";
            default:
                return "状态异常";
        }
    }

    @Override
    public void recordLoginFailure(String username) {
        try {
            Optional<User> userOpt = findByUsername(username);
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                int currentFailures = user.getFailedLoginCount() != null ? user.getFailedLoginCount() : 0;
                user.setFailedLoginCount(currentFailures + 1);
                user.setLastFailedLoginTime(LocalDateTime.now());
                
                // 如果连续失败5次，锁定账户30分钟
                if (currentFailures + 1 >= 5) {
                    user.setAccountLockedUntil(LocalDateTime.now().plusMinutes(30));
                }
                
                sysUserRepository.save(user);
            }
        } catch (Exception e) {
            // 记录失败但不影响登录流程
            System.err.println("记录登录失败时发生错误: " + e.getMessage());
        }
    }

    @Override
    public void resetLoginFailureCount(Long userId) {
        try {
            User user = sysUserRepository.findById(userId).orElse(null);
            if (user != null) {
                user.setFailedLoginCount(0);
                user.setLastFailedLoginTime(null);
                user.setAccountLockedUntil(null);
                sysUserRepository.save(user);
            }
        } catch (Exception e) {
            System.err.println("重置登录失败次数时发生错误: " + e.getMessage());
        }
    }

    @Override
    public boolean isAccountLocked(User user) {
        if (user == null) {
            return false;
        }
        
        LocalDateTime lockedUntil = user.getAccountLockedUntil();
        if (lockedUntil == null) {
            return false;
        }
        
        // 如果锁定时间已过，自动解锁
        if (LocalDateTime.now().isAfter(lockedUntil)) {
            user.setAccountLockedUntil(null);
            user.setFailedLoginCount(0);
            sysUserRepository.save(user);
            return false;
        }
        
        return true;
    }

    @Override
    public void unlockAccount(Long userId) {
        try {
            User user = sysUserRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("用户不存在"));
            
            user.setAccountLockedUntil(null);
            user.setFailedLoginCount(0);
            user.setLastFailedLoginTime(null);
            
            sysUserRepository.save(user);
        } catch (Exception e) {
            throw new RuntimeException("解锁账户失败: " + e.getMessage());
        }
    }

    @Override
    public User updateUserRole(Long id, String role) {
        try {
            User user = sysUserRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("用户不存在"));
            
            // 验证角色是否有效
            try {
                User.UserRole userRole = User.UserRole.valueOf(role);
                user.setRole(userRole);
            } catch (IllegalArgumentException e) {
                throw new RuntimeException("无效的角色: " + role);
            }
            
            user.setUpdatedTime(java.time.LocalDateTime.now());
            return sysUserRepository.save(user);
        } catch (Exception e) {
            throw new RuntimeException("更新用户角色失败: " + e.getMessage());
        }
    }

}
