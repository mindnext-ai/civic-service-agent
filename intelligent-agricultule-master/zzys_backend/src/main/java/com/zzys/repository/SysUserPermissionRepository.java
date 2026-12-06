package com.zzys.repository;

import com.zzys.entity.SysUserPermission;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * 系统用户权限数据访问层
 */
@Repository
public interface SysUserPermissionRepository extends JpaRepository<SysUserPermission, Long> {

    /**
     * 根据用户ID查找所有权限
     */
    List<SysUserPermission> findByUserIdAndIsDeletedFalse(Long userId);

    /**
     * 根据用户ID和权限类型查找权限
     */
    List<SysUserPermission> findByUserIdAndPermissionTypeAndIsDeletedFalse(Long userId, SysUserPermission.PermissionType permissionType);

    /**
     * 根据用户ID和部门ID查找镇级部门权限
     */
    Optional<SysUserPermission> findByUserIdAndPermissionTypeAndDepartmentIdAndIsDeletedFalse(
            Long userId, SysUserPermission.PermissionType permissionType, Long departmentId);

    /**
     * 根据用户ID和村庄ID查找村级权限
     */
    Optional<SysUserPermission> findByUserIdAndPermissionTypeAndVillageIdAndIsDeletedFalse(
            Long userId, SysUserPermission.PermissionType permissionType, Long villageId);

    /**
     * 根据用户ID查找有效的权限
     */
    @Query("SELECT p FROM SysUserPermission p WHERE p.userId = :userId AND p.isDeleted = false " +
           "AND p.permissionStatus = 'ACTIVE' " +
           "AND (p.expireTime IS NULL OR p.expireTime > :now)")
    List<SysUserPermission> findValidPermissionsByUserId(@Param("userId") Long userId, @Param("now") LocalDateTime now);

    /**
     * 根据用户ID和权限类型查找有效权限
     */
    @Query("SELECT p FROM SysUserPermission p WHERE p.userId = :userId AND p.permissionType = :permissionType " +
           "AND p.isDeleted = false AND p.permissionStatus = 'ACTIVE' " +
           "AND (p.expireTime IS NULL OR p.expireTime > :now)")
    List<SysUserPermission> findValidPermissionsByUserIdAndType(
            @Param("userId") Long userId, 
            @Param("permissionType") SysUserPermission.PermissionType permissionType,
            @Param("now") LocalDateTime now);

    /**
     * 根据部门ID查找所有权限
     */
    List<SysUserPermission> findByDepartmentIdAndIsDeletedFalse(Long departmentId);

    /**
     * 根据村庄ID查找所有权限
     */
    List<SysUserPermission> findByVillageIdAndIsDeletedFalse(Long villageId);

    /**
     * 根据权限状态查找权限
     */
    List<SysUserPermission> findByPermissionStatusAndIsDeletedFalse(SysUserPermission.PermissionStatus status);

    /**
     * 根据授权人查找权限
     */
    List<SysUserPermission> findByGrantedByAndIsDeletedFalse(String grantedBy);

    /**
     * 查找过期的权限
     */
    @Query("SELECT p FROM SysUserPermission p WHERE p.isDeleted = false " +
           "AND p.permissionStatus = 'ACTIVE' AND p.expireTime IS NOT NULL AND p.expireTime <= :now")
    List<SysUserPermission> findExpiredPermissions(@Param("now") LocalDateTime now);

    /**
     * 检查用户是否拥有指定部门的权限
     */
    @Query("SELECT COUNT(p) > 0 FROM SysUserPermission p WHERE p.userId = :userId " +
           "AND p.permissionType = 'TOWN_DEPARTMENT' AND p.departmentId = :departmentId " +
           "AND p.isDeleted = false AND p.permissionStatus = 'ACTIVE' " +
           "AND (p.expireTime IS NULL OR p.expireTime > :now)")
    boolean hasDepartmentPermission(@Param("userId") Long userId, @Param("departmentId") Long departmentId, @Param("now") LocalDateTime now);

    /**
     * 检查用户是否拥有指定村庄的权限
     */
    @Query("SELECT COUNT(p) > 0 FROM SysUserPermission p WHERE p.userId = :userId " +
           "AND p.permissionType = 'VILLAGE' AND p.villageId = :villageId " +
           "AND p.isDeleted = false AND p.permissionStatus = 'ACTIVE' " +
           "AND (p.expireTime IS NULL OR p.expireTime > :now)")
    boolean hasVillagePermission(@Param("userId") Long userId, @Param("villageId") Long villageId, @Param("now") LocalDateTime now);

    /**
     * 检查用户是否拥有指定权限类型的权限
     */
    @Query("SELECT COUNT(p) > 0 FROM SysUserPermission p WHERE p.userId = :userId " +
           "AND p.permissionType = :permissionType AND p.isDeleted = false " +
           "AND p.permissionStatus = 'ACTIVE' " +
           "AND (p.expireTime IS NULL OR p.expireTime > :now)")
    boolean hasPermissionType(@Param("userId") Long userId, @Param("permissionType") SysUserPermission.PermissionType permissionType, @Param("now") LocalDateTime now);

    /**
     * 统计用户的有效权限数量
     */
    @Query("SELECT COUNT(p) FROM SysUserPermission p WHERE p.userId = :userId " +
           "AND p.isDeleted = false AND p.permissionStatus = 'ACTIVE' " +
           "AND (p.expireTime IS NULL OR p.expireTime > :now)")
    long countValidPermissionsByUserId(@Param("userId") Long userId, @Param("now") LocalDateTime now);

    /**
     * 统计部门权限数量
     */
    long countByDepartmentIdAndIsDeletedFalse(Long departmentId);

    /**
     * 统计村庄权限数量
     */
    long countByVillageIdAndIsDeletedFalse(Long villageId);

    /**
     * 分页查询用户权限
     */
    Page<SysUserPermission> findByUserIdAndIsDeletedFalse(Long userId, Pageable pageable);

    /**
     * 分页查询部门权限
     */
    Page<SysUserPermission> findByDepartmentIdAndIsDeletedFalse(Long departmentId, Pageable pageable);

    /**
     * 分页查询村庄权限
     */
    Page<SysUserPermission> findByVillageIdAndIsDeletedFalse(Long villageId, Pageable pageable);

    /**
     * 根据权限状态分页查询
     */
    Page<SysUserPermission> findByPermissionStatusAndIsDeletedFalse(SysUserPermission.PermissionStatus status, Pageable pageable);

    /**
     * 检查权限是否存在（用于避免重复授权）
     */
    boolean existsByUserIdAndPermissionTypeAndDepartmentIdAndIsDeletedFalse(
            Long userId, SysUserPermission.PermissionType permissionType, Long departmentId);

    /**
     * 检查村庄权限是否存在
     */
    boolean existsByUserIdAndPermissionTypeAndVillageIdAndIsDeletedFalse(
            Long userId, SysUserPermission.PermissionType permissionType, Long villageId);
}
