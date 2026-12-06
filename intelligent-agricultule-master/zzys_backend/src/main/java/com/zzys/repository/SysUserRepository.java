package com.zzys.repository;

import com.zzys.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 系统用户数据访问层
 */
@Repository
public interface SysUserRepository extends JpaRepository<User, Long> {

    /**
     * 根据用户名查找用户
     */
    Optional<User> findByUsernameAndIsDeletedFalse(String username);

    /**
     * 根据邮箱查找用户
     */
    Optional<User> findByEmailAndIsDeletedFalse(String email);

    /**
     * 根据手机号查找用户
     */
    Optional<User> findByPhoneAndIsDeletedFalse(String phone);

    /**
     * 根据角色查找用户列表
     */
    List<User> findByRoleAndIsDeletedFalse(User.UserRole role);

    /**
     * 根据部门ID查找用户列表
     */
    List<User> findByDepartmentIdAndIsDeletedFalse(Long departmentId);
    
    /**
     * 根据部门ID分页查找用户列表
     */
    Page<User> findByDepartmentIdAndIsDeletedFalse(Long departmentId, Pageable pageable);

    /**
     * 根据村庄ID查找用户列表
     */
    List<User> findByVillageIdAndIsDeletedFalse(Long villageId);

    /**
     * 根据状态查找用户列表
     */
    List<User> findByStatusAndIsDeletedFalse(User.UserStatus status);

    /**
     * 检查用户名是否存在
     */
    boolean existsByUsernameAndIsDeletedFalse(String username);

    /**
     * 检查邮箱是否存在
     */
    boolean existsByEmailAndIsDeletedFalse(String email);

    /**
     * 检查手机号是否存在
     */
    boolean existsByPhoneAndIsDeletedFalse(String phone);

    /**
     * 根据真实姓名模糊查询
     */
    @Query("SELECT u FROM User u WHERE u.realName LIKE %:realName% AND u.isDeleted = false")
    List<User> findByRealNameContaining(@Param("realName") String realName);

    /**
     * 根据部门ID和角色查找用户
     */
    @Query("SELECT u FROM User u WHERE u.departmentId = :departmentId AND u.role = :role AND u.isDeleted = false")
    List<User> findByDepartmentIdAndRole(@Param("departmentId") Long departmentId, @Param("role") User.UserRole role);

    /**
     * 根据村庄ID和角色查找用户
     */
    @Query("SELECT u FROM User u WHERE u.villageId = :villageId AND u.role = :role AND u.isDeleted = false")
    List<User> findByVillageIdAndRole(@Param("villageId") Long villageId, @Param("role") User.UserRole role);

    /**
     * 统计用户数量
     */
    @Query("SELECT COUNT(u) FROM User u WHERE u.isDeleted = false")
    long countActiveUsers();

    /**
     * 根据角色统计用户数量
     */
    @Query("SELECT COUNT(u) FROM User u WHERE u.role = :role AND u.isDeleted = false")
    long countByRole(@Param("role") User.UserRole role);

    /**
     * 根据部门统计用户数量
     */
    @Query("SELECT COUNT(u) FROM User u WHERE u.departmentId = :departmentId AND u.isDeleted = false")
    long countByDepartmentId(@Param("departmentId") Long departmentId);

    /**
     * 根据村庄统计用户数量
     */
    @Query("SELECT COUNT(u) FROM User u WHERE u.villageId = :villageId AND u.isDeleted = false")
    long countByVillageId(@Param("villageId") Long villageId);

    /**
     * 搜索用户（支持用户名、姓名、邮箱、电话）
     */
    @Query("SELECT u FROM User u WHERE u.isDeleted = false AND " +
           "(u.username LIKE %:keyword% OR u.realName LIKE %:keyword% OR " +
           "u.email LIKE %:keyword% OR u.phone LIKE %:keyword%)")
    Page<User> searchUsers(@Param("keyword") String keyword, Pageable pageable);
}
