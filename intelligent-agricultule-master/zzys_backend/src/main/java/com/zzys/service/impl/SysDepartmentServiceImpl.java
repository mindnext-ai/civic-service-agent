package com.zzys.service.impl;

import com.zzys.entity.SysDepartment;
import com.zzys.repository.SysDepartmentRepository;
import com.zzys.service.SysDepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 系统部门服务实现类
 */
@Service
@Transactional
public class SysDepartmentServiceImpl implements SysDepartmentService {
    
    @Autowired
    private SysDepartmentRepository sysDepartmentRepository;
    
    @Override
    public SysDepartment createDepartment(SysDepartment department) {
        return sysDepartmentRepository.save(department);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<SysDepartment> getDepartmentById(Long id) {
        return sysDepartmentRepository.findById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<SysDepartment> getAllDepartments() {
        return sysDepartmentRepository.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<SysDepartment> getDepartments(Pageable pageable) {
        return sysDepartmentRepository.findAll(pageable);
    }
    
    @Override
    public SysDepartment updateDepartment(Long id, SysDepartment department) {
        if (!sysDepartmentRepository.existsById(id)) {
            throw new RuntimeException("部门不存在");
        }
        department.setId(id);
        return sysDepartmentRepository.save(department);
    }
    
    @Override
    public void deleteDepartment(Long id) {
        if (!sysDepartmentRepository.existsById(id)) {
            throw new RuntimeException("部门不存在");
        }
        sysDepartmentRepository.deleteById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<SysDepartment> searchDepartmentsByName(String name) {
        return sysDepartmentRepository.findByDepartmentNameContaining(name);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<SysDepartment> getDepartmentsByParentId(Long parentId) {
        return sysDepartmentRepository.findByParentId(parentId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<SysDepartment> getTopLevelDepartments() {
        return sysDepartmentRepository.findByParentIdIsNull();
    }
    
    @Override
    @Transactional(readOnly = true)
    public long countDepartments() {
        return sysDepartmentRepository.count();
    }
    
    @Override
    @Transactional(readOnly = true)
    public long countDepartmentsByStatus(String status) {
        return sysDepartmentRepository.countByStatus(status);
    }
    
    @Override
    public void deleteDepartments(List<Long> ids) {
        for (Long id : ids) {
            deleteDepartment(id);
        }
    }
    
    @Override
    @Transactional(readOnly = true)
    public long countDepartmentsByLevel(Integer level) {
        return sysDepartmentRepository.countByDepartmentLevel(level);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Object getDepartmentStatisticsOverview() {
        // TODO: 实现部门统计概览功能
        return "部门统计概览功能待实现";
    }
    
    @Override
    @Transactional(readOnly = true)
    public SysDepartment findById(Long id) {
        return sysDepartmentRepository.findById(id).orElse(null);
    }
    
    @Override
    @Transactional(readOnly = true)
    public SysDepartment findByDepartmentName(String departmentName) {
        return sysDepartmentRepository.findByDepartmentName(departmentName).orElse(null);
    }
    
    @Override
    @Transactional(readOnly = true)
    public SysDepartment findByDepartmentCode(String departmentCode) {
        return sysDepartmentRepository.findByDepartmentCode(departmentCode).orElse(null);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<SysDepartment> getDepartmentsByType(SysDepartment.DepartmentType type) {
        return sysDepartmentRepository.findByDepartmentType(type);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<SysDepartment> getDepartmentsByParent(Long parentId) {
        return sysDepartmentRepository.findByParentId(parentId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<SysDepartment> getDepartmentsByLevel(Integer level) {
        return sysDepartmentRepository.findByDepartmentLevel(level);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<SysDepartment> searchDepartmentsByLeader(String leader) {
        return sysDepartmentRepository.findByDepartmentLeaderContaining(leader);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<SysDepartment> getDepartmentTree() {
        // 获取所有顶级部门
        List<SysDepartment> topLevelDepartments = getTopLevelDepartments();
        // TODO: 实现递归构建部门树结构
        return topLevelDepartments;
    }
    
    @Override
    @Transactional(readOnly = true)
    public long countDepartmentsByType(SysDepartment.DepartmentType type) {
        return sysDepartmentRepository.countByDepartmentType(type);
    }
}
