package com.zzys.repository;

import com.zzys.entity.SysDepartment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 系统部门数据访问层
 */
@Repository
public interface SysDepartmentRepository extends JpaRepository<SysDepartment, Long> {
    
    /**
     * 根据部门名称模糊查询
     */
    List<SysDepartment> findByDepartmentNameContaining(String name);
    
    /**
     * 根据父部门ID查询
     */
    List<SysDepartment> findByParentId(Long parentId);
    
    /**
     * 查询顶级部门（父部门ID为null）
     */
    List<SysDepartment> findByParentIdIsNull();
    
    /**
     * 根据状态统计数量
     */
    long countByStatus(String status);
    
    /**
     * 根据父部门ID分页查询
     */
    Page<SysDepartment> findByParentId(Long parentId, Pageable pageable);
    
    /**
     * 根据部门名称和状态查询
     */
    List<SysDepartment> findByDepartmentNameContainingAndStatus(String name, String status);
    
    /**
     * 根据部门编码查询
     */
    Optional<SysDepartment> findByDepartmentCode(String departmentCode);
    
    /**
     * 根据部门编码统计数量
     */
    long countByDepartmentCode(String departmentCode);
    
    /**
     * 根据层级统计数量
     */
    long countByDepartmentLevel(Integer level);
    
    /**
     * 根据部门名称查询
     */
    Optional<SysDepartment> findByDepartmentName(String departmentName);
    
    /**
     * 根据部门类型查询
     */
    List<SysDepartment> findByDepartmentType(SysDepartment.DepartmentType type);
    
    /**
     * 根据层级查询
     */
    List<SysDepartment> findByDepartmentLevel(Integer level);
    
    /**
     * 根据负责人模糊查询
     */
    List<SysDepartment> findByDepartmentLeaderContaining(String leader);
    
    /**
     * 根据部门类型统计数量
     */
    long countByDepartmentType(SysDepartment.DepartmentType type);
}