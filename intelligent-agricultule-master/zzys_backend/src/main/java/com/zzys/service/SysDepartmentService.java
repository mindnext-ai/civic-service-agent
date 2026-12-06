package com.zzys.service;

import com.zzys.entity.SysDepartment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * 系统部门服务接口
 */
public interface SysDepartmentService {
    
    /**
     * 创建部门
     */
    SysDepartment createDepartment(SysDepartment department);
    
    /**
     * 根据ID获取部门
     */
    Optional<SysDepartment> getDepartmentById(Long id);
    
    /**
     * 获取所有部门
     */
    List<SysDepartment> getAllDepartments();
    
    /**
     * 分页获取部门
     */
    Page<SysDepartment> getDepartments(Pageable pageable);
    
    /**
     * 更新部门
     */
    SysDepartment updateDepartment(Long id, SysDepartment department);
    
    /**
     * 删除部门
     */
    void deleteDepartment(Long id);
    
    /**
     * 根据部门名称搜索
     */
    List<SysDepartment> searchDepartmentsByName(String name);
    
    /**
     * 根据父部门ID获取子部门列表
     */
    List<SysDepartment> getDepartmentsByParentId(Long parentId);
    
    /**
     * 获取顶级部门列表
     */
    List<SysDepartment> getTopLevelDepartments();
    
    /**
     * 统计部门总数
     */
    long countDepartments();
    
    /**
     * 根据状态统计部门数量
     */
    long countDepartmentsByStatus(String status);
    
    /**
     * 批量删除部门
     */
    void deleteDepartments(List<Long> ids);
    
    /**
     * 根据层级统计部门数量
     */
    long countDepartmentsByLevel(Integer level);
    
    /**
     * 获取部门统计概览
     */
    Object getDepartmentStatisticsOverview();
    
    /**
     * 根据ID查找部门
     */
    SysDepartment findById(Long id);
    
    /**
     * 根据部门名称查找部门
     */
    SysDepartment findByDepartmentName(String departmentName);
    
    /**
     * 根据部门编码查找部门
     */
    SysDepartment findByDepartmentCode(String departmentCode);
    
    /**
     * 根据类型获取部门列表
     */
    List<SysDepartment> getDepartmentsByType(SysDepartment.DepartmentType type);
    
    /**
     * 根据父部门获取子部门列表
     */
    List<SysDepartment> getDepartmentsByParent(Long parentId);
    
    /**
     * 根据层级获取部门列表
     */
    List<SysDepartment> getDepartmentsByLevel(Integer level);
    
    /**
     * 根据负责人搜索部门
     */
    List<SysDepartment> searchDepartmentsByLeader(String leader);
    
    /**
     * 获取部门树结构
     */
    List<SysDepartment> getDepartmentTree();
    
    /**
     * 根据类型统计部门数量
     */
    long countDepartmentsByType(SysDepartment.DepartmentType type);
}
