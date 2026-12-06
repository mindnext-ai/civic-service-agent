package com.zzys.controller;

import com.zzys.entity.SysDepartment;
import com.zzys.service.SysDepartmentService;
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
import java.util.Optional;

/**
 * 系统部门控制器
 */
@RestController
@RequestMapping("/departments")
@Tag(name = "系统部门管理", description = "系统部门的增删改查操作")
public class SysDepartmentController {

    @Autowired
    private SysDepartmentService sysDepartmentService;

    @PostMapping
    @Operation(summary = "创建部门", description = "创建新的系统部门")
    public ResponseEntity<SysDepartment> createDepartment(@Valid @RequestBody SysDepartment department) {
        try {
            SysDepartment createdDepartment = sysDepartmentService.createDepartment(department);
            return ResponseEntity.ok(createdDepartment);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新部门", description = "更新指定ID的系统部门")
    public ResponseEntity<SysDepartment> updateDepartment(
            @Parameter(description = "部门ID") @PathVariable Long id,
            @Valid @RequestBody SysDepartment department) {
        try {
            department.setId(id);
            SysDepartment updatedDepartment = sysDepartmentService.updateDepartment(id, department);
            return ResponseEntity.ok(updatedDepartment);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/{id}")
    @Operation(summary = "获取部门详情", description = "根据ID获取部门详细信息")
    public ResponseEntity<SysDepartment> getDepartmentById(
            @Parameter(description = "部门ID") @PathVariable Long id) {
        SysDepartment department = sysDepartmentService.findById(id);
        return department != null ? ResponseEntity.ok(department) : ResponseEntity.notFound().build();
    }

    @GetMapping("/name/{departmentName}")
    @Operation(summary = "根据部门名称获取部门", description = "根据部门名称获取部门信息")
    public ResponseEntity<SysDepartment> getDepartmentByName(
            @Parameter(description = "部门名称") @PathVariable String departmentName) {
        SysDepartment department = sysDepartmentService.findByDepartmentName(departmentName);
        return department != null ? ResponseEntity.ok(department) : ResponseEntity.notFound().build();
    }

    @GetMapping("/code/{departmentCode}")
    @Operation(summary = "根据部门编码获取部门", description = "根据部门编码获取部门信息")
    public ResponseEntity<SysDepartment> getDepartmentByCode(
            @Parameter(description = "部门编码") @PathVariable String departmentCode) {
        SysDepartment department = sysDepartmentService.findByDepartmentCode(departmentCode);
        return department != null ? ResponseEntity.ok(department) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除部门", description = "删除指定ID的部门（逻辑删除）")
    public ResponseEntity<Void> deleteDepartment(
            @Parameter(description = "部门ID") @PathVariable Long id) {
        try {
            sysDepartmentService.deleteDepartment(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/batch")
    @Operation(summary = "批量删除部门", description = "批量删除多个部门")
    public ResponseEntity<Void> deleteDepartments(@RequestBody List<Long> ids) {
        try {
            sysDepartmentService.deleteDepartments(ids);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    @Operation(summary = "获取部门列表", description = "分页获取部门列表")
    public ResponseEntity<Page<SysDepartment>> getDepartments(Pageable pageable) {
        Page<SysDepartment> departments = sysDepartmentService.getDepartments(pageable);
        return ResponseEntity.ok(departments);
    }

    @GetMapping("/all")
    @Operation(summary = "获取所有部门", description = "获取所有部门列表")
    public ResponseEntity<List<SysDepartment>> getAllDepartments() {
        List<SysDepartment> departments = sysDepartmentService.getAllDepartments();
        return ResponseEntity.ok(departments);
    }

    @GetMapping("/type/{departmentType}")
    @Operation(summary = "根据部门类型获取部门", description = "根据部门类型获取部门列表")
    public ResponseEntity<List<SysDepartment>> getDepartmentsByType(
            @Parameter(description = "部门类型") @PathVariable SysDepartment.DepartmentType departmentType) {
        List<SysDepartment> departments = sysDepartmentService.getDepartmentsByType(departmentType);
        return ResponseEntity.ok(departments);
    }

    @GetMapping("/parent/{parentId}")
    @Operation(summary = "根据上级部门获取部门", description = "根据上级部门ID获取子部门列表")
    public ResponseEntity<List<SysDepartment>> getDepartmentsByParent(
            @Parameter(description = "上级部门ID") @PathVariable Long parentId) {
        List<SysDepartment> departments = sysDepartmentService.getDepartmentsByParent(parentId);
        return ResponseEntity.ok(departments);
    }

    @GetMapping("/level/{level}")
    @Operation(summary = "根据部门层级获取部门", description = "根据部门层级获取部门列表")
    public ResponseEntity<List<SysDepartment>> getDepartmentsByLevel(
            @Parameter(description = "部门层级") @PathVariable Integer level) {
        List<SysDepartment> departments = sysDepartmentService.getDepartmentsByLevel(level);
        return ResponseEntity.ok(departments);
    }

    @GetMapping("/search")
    @Operation(summary = "搜索部门", description = "根据部门名称模糊搜索部门")
    public ResponseEntity<List<SysDepartment>> searchDepartments(
            @Parameter(description = "部门名称") @RequestParam String departmentName) {
        List<SysDepartment> departments = sysDepartmentService.searchDepartmentsByName(departmentName);
        return ResponseEntity.ok(departments);
    }

    @GetMapping("/search/leader")
    @Operation(summary = "根据部门负责人搜索部门", description = "根据部门负责人姓名搜索部门")
    public ResponseEntity<List<SysDepartment>> searchDepartmentsByLeader(
            @Parameter(description = "部门负责人") @RequestParam String leader) {
        List<SysDepartment> departments = sysDepartmentService.searchDepartmentsByLeader(leader);
        return ResponseEntity.ok(departments);
    }

    @GetMapping("/tree")
    @Operation(summary = "获取部门树", description = "获取部门树形结构")
    public ResponseEntity<List<SysDepartment>> getDepartmentTree() {
        List<SysDepartment> departments = sysDepartmentService.getDepartmentTree();
        return ResponseEntity.ok(departments);
    }

    @GetMapping("/count")
    @Operation(summary = "统计部门数量", description = "获取部门总数")
    public ResponseEntity<Long> countDepartments() {
        long count = sysDepartmentService.countDepartments();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/type/{departmentType}")
    @Operation(summary = "根据部门类型统计数量", description = "根据部门类型统计部门数量")
    public ResponseEntity<Long> countDepartmentsByType(
            @Parameter(description = "部门类型") @PathVariable SysDepartment.DepartmentType departmentType) {
        long count = sysDepartmentService.countDepartmentsByType(departmentType);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/level/{level}")
    @Operation(summary = "根据部门层级统计数量", description = "根据部门层级统计部门数量")
    public ResponseEntity<Long> countDepartmentsByLevel(
            @Parameter(description = "部门层级") @PathVariable Integer level) {
        long count = sysDepartmentService.countDepartmentsByLevel(level);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/statistics/overview")
    @Operation(summary = "获取部门统计概览", description = "获取部门统计概览信息")
    public ResponseEntity<Object> getDepartmentStatisticsOverview() {
        // TODO: 实现部门统计概览功能
        return ResponseEntity.ok("部门统计概览功能待实现");
    }
}
