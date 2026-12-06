package com.zzys.service;

import com.zzys.entity.User;
import com.zzys.dto.request.LoginRequest;
import com.zzys.dto.response.LoginResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * 系统用户服务接口
 */
public interface SysUserService {

    /**
     * 创建用户
     */
    User createUser(User user);

    /**
     * 更新用户
     */
    User updateUser(User user);

    /**
     * 根据ID查找用户
     */
    Optional<User> findById(Long id);

    /**
     * 根据用户名查找用户
     */
    Optional<User> findByUsername(String username);

    /**
     * 根据邮箱查找用户
     */
    Optional<User> findByEmail(String email);

    /**
     * 根据手机号查找用户
     */
    Optional<User> findByPhone(String phone);

    /**
     * 根据身份证号查找用户
     */
    Optional<User> findByIdCard(String idCard);

    /**
     * 删除用户（逻辑删除）
     */
    void deleteUser(Long id);

    /**
     * 批量删除用户
     */
    void deleteUsers(List<Long> ids);

    /**
     * 获取所有用户
     */
    List<User> getAllUsers();

    /**
     * 分页获取用户
     */
    Page<User> getUsers(Pageable pageable);

    /**
     * 搜索用户（支持用户名、姓名、邮箱、电话）
     */
    Page<User> searchUsers(String keyword, Pageable pageable);

    /**
     * 根据角色查找用户
     */
    List<User> getUsersByRole(User.UserRole role);

    /**
     * 根据部门ID查找用户
     */
    List<User> getUsersByDepartmentId(Long departmentId);

    /**
     * 根据村庄ID查找用户
     */
    List<User> getUsersByVillageId(Long villageId);

    /**
     * 根据状态查找用户
     */
    List<User> getUsersByStatus(User.UserStatus status);

    /**
     * 根据真实姓名模糊查询用户
     */
    List<User> searchUsersByRealName(String realName);

    /**
     * 检查用户名是否存在
     */
    boolean existsByUsername(String username);

    /**
     * 更新用户角色
     */
    User updateUserRole(Long id, String role);

    /**
     * 检查邮箱是否存在
     */
    boolean existsByEmail(String email);

    /**
     * 检查手机号是否存在
     */
    boolean existsByPhone(String phone);

    /**
     * 检查身份证号是否存在
     */
    boolean existsByIdCard(String idCard);

    /**
     * 统计用户数量
     */
    long countUsers();

    /**
     * 根据角色统计用户数量
     */
    long countUsersByRole(User.UserRole role);

    /**
     * 根据部门统计用户数量
     */
    long countUsersByDepartmentId(Long departmentId);

    /**
     * 根据村庄统计用户数量
     */
    long countUsersByVillageId(Long villageId);

    /**
     * 更新用户最后登录时间
     */
    void updateLastLoginTime(Long userId);

    /**
     * 增加用户登录次数
     */
    void incrementLoginCount(Long userId);

    /**
     * 重置用户密码
     */
    void resetPassword(Long userId, String newPassword);

    /**
     * 修改用户密码
     */
    void changePassword(Long userId, String oldPassword, String newPassword);

    /**
     * 锁定用户
     */
    void lockUser(Long userId);

    /**
     * 解锁用户
     */
    void unlockUser(Long userId);

    /**
     * 激活用户
     */
    void activateUser(Long userId);

    /**
     * 禁用用户
     */
    void disableUser(Long userId);

    /**
     * 验证用户密码
     */
    boolean validatePassword(String rawPassword, String encodedPassword);

    /**
     * 加密密码
     */
    String encodePassword(String rawPassword);

    /**
     * 用户登录
     */
    LoginResponse login(LoginRequest request);
    
    /**
     * 用户登录（带客户端信息）
     */
    LoginResponse login(LoginRequest request, String ipAddress, String userAgent);

    /**
     * 记录登录失败
     */
    void recordLoginFailure(String username);

    /**
     * 重置登录失败次数
     */
    void resetLoginFailureCount(Long userId);

    /**
     * 检查账户是否被锁定
     */
    boolean isAccountLocked(User user);

    /**
     * 解锁账户（管理员操作）
     */
    void unlockAccount(Long userId);
}
