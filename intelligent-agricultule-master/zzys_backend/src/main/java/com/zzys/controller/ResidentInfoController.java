package com.zzys.controller;

import com.zzys.entity.ResidentInfo;
import com.zzys.service.ResidentInfoService;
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
 * 居民信息控制器
 */
@RestController
@RequestMapping("/resident-info")
@Tag(name = "居民信息管理", description = "居民信息的增删改查操作")
public class ResidentInfoController {

    @Autowired
    private ResidentInfoService residentInfoService;

    @PostMapping
    @Operation(summary = "创建居民", description = "创建新的居民信息")
    public ResponseEntity<ResidentInfo> createResident(@Valid @RequestBody ResidentInfo resident) {
        try {
            ResidentInfo createdResident = residentInfoService.createResident(resident);
            return ResponseEntity.ok(createdResident);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新居民", description = "更新指定ID的居民信息")
    public ResponseEntity<ResidentInfo> updateResident(
            @Parameter(description = "居民ID") @PathVariable Long id,
            @Valid @RequestBody ResidentInfo resident) {
        try {
            resident.setId(id);
            ResidentInfo updatedResident = residentInfoService.updateResident(id, resident);
            return ResponseEntity.ok(updatedResident);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/{id}")
    @Operation(summary = "获取居民详情", description = "根据ID获取居民详细信息")
    public ResponseEntity<ResidentInfo> getResidentById(
            @Parameter(description = "居民ID") @PathVariable Long id) {
        Optional<ResidentInfo> resident = residentInfoService.getResidentById(id);
        return resident.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/id-card/{idCard}")
    @Operation(summary = "根据身份证号获取居民", description = "根据身份证号获取居民信息")
    public ResponseEntity<ResidentInfo> getResidentByIdCard(
            @Parameter(description = "身份证号") @PathVariable String idCard) {
        Optional<ResidentInfo> resident = residentInfoService.getResidentByIdCard(idCard);
        return resident.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除居民", description = "删除指定ID的居民（逻辑删除）")
    public ResponseEntity<Void> deleteResident(
            @Parameter(description = "居民ID") @PathVariable Long id) {
        try {
            residentInfoService.deleteResident(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/batch")
    @Operation(summary = "批量删除居民", description = "批量删除多个居民")
    public ResponseEntity<Void> deleteResidents(@RequestBody List<Long> ids) {
        try {
            residentInfoService.deleteResidents(ids);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    @Operation(summary = "获取居民列表", description = "分页获取居民列表")
    public ResponseEntity<Page<ResidentInfo>> getResidents(Pageable pageable) {
        Page<ResidentInfo> residents = residentInfoService.getResidents(pageable);
        return ResponseEntity.ok(residents);
    }

    @GetMapping("/all")
    @Operation(summary = "获取所有居民", description = "获取所有居民列表")
    public ResponseEntity<List<ResidentInfo>> getAllResidents() {
        List<ResidentInfo> residents = residentInfoService.getAllResidents();
        return ResponseEntity.ok(residents);
    }

    @GetMapping("/village/{villageId}")
    @Operation(summary = "根据村庄获取居民", description = "根据村庄ID获取居民列表")
    public ResponseEntity<List<ResidentInfo>> getResidentsByVillage(
            @Parameter(description = "村庄ID") @PathVariable Long villageId) {
        List<ResidentInfo> residents = residentInfoService.getResidentsByVillage(villageId);
        return ResponseEntity.ok(residents);
    }

    @GetMapping("/gender/{gender}")
    @Operation(summary = "根据性别获取居民", description = "根据性别获取居民列表")
    public ResponseEntity<List<ResidentInfo>> getResidentsByGender(
            @Parameter(description = "性别") @PathVariable ResidentInfo.Gender gender) {
        List<ResidentInfo> residents = residentInfoService.getResidentsByGender(gender);
        return ResponseEntity.ok(residents);
    }

    @GetMapping("/education/{education}")
    @Operation(summary = "根据学历获取居民", description = "根据学历获取居民列表")
    public ResponseEntity<List<ResidentInfo>> getResidentsByEducation(
            @Parameter(description = "学历") @PathVariable ResidentInfo.Education education) {
        List<ResidentInfo> residents = residentInfoService.getResidentsByEducation(education);
        return ResponseEntity.ok(residents);
    }

    @GetMapping("/marital-status/{maritalStatus}")
    @Operation(summary = "根据婚姻状况获取居民", description = "根据婚姻状况获取居民列表")
    public ResponseEntity<List<ResidentInfo>> getResidentsByMaritalStatus(
            @Parameter(description = "婚姻状况") @PathVariable ResidentInfo.MaritalStatus maritalStatus) {
        List<ResidentInfo> residents = residentInfoService.getResidentsByMaritalStatus(maritalStatus);
        return ResponseEntity.ok(residents);
    }

    @GetMapping("/occupation/{occupation}")
    @Operation(summary = "根据职业获取居民", description = "根据职业获取居民列表")
    public ResponseEntity<List<ResidentInfo>> getResidentsByOccupation(
            @Parameter(description = "职业") @PathVariable ResidentInfo.Occupation occupation) {
        List<ResidentInfo> residents = residentInfoService.getResidentsByOccupation(occupation);
        return ResponseEntity.ok(residents);
    }

    @GetMapping("/search")
    @Operation(summary = "搜索居民", description = "根据居民姓名模糊搜索居民")
    public ResponseEntity<List<ResidentInfo>> searchResidents(
            @Parameter(description = "居民姓名") @RequestParam String name) {
        List<ResidentInfo> residents = residentInfoService.searchResidentsByName(name);
        return ResponseEntity.ok(residents);
    }

    @GetMapping("/search/phone")
    @Operation(summary = "根据电话搜索居民", description = "根据手机号搜索居民")
    public ResponseEntity<List<ResidentInfo>> searchResidentsByPhone(
            @Parameter(description = "手机号") @RequestParam String phone) {
        List<ResidentInfo> residents = residentInfoService.searchResidentsByPhone(phone);
        return ResponseEntity.ok(residents);
    }

    @GetMapping("/search/address")
    @Operation(summary = "根据地址搜索居民", description = "根据地址模糊搜索居民")
    public ResponseEntity<List<ResidentInfo>> searchResidentsByAddress(
            @Parameter(description = "地址") @RequestParam String address) {
        List<ResidentInfo> residents = residentInfoService.searchResidentsByAddress(address);
        return ResponseEntity.ok(residents);
    }

    @GetMapping("/count")
    @Operation(summary = "统计居民数量", description = "获取居民总数")
    public ResponseEntity<Long> countResidents() {
        long count = residentInfoService.countResidents();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/village/{villageId}")
    @Operation(summary = "根据村庄统计居民数量", description = "根据村庄ID统计居民数量")
    public ResponseEntity<Long> countResidentsByVillage(
            @Parameter(description = "村庄ID") @PathVariable Long villageId) {
        long count = residentInfoService.countResidentsByVillage(villageId);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/gender/{gender}")
    @Operation(summary = "根据性别统计居民数量", description = "根据性别统计居民数量")
    public ResponseEntity<Long> countResidentsByGender(
            @Parameter(description = "性别") @PathVariable ResidentInfo.Gender gender) {
        long count = residentInfoService.countResidentsByGender(gender.toString());
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/education/{education}")
    @Operation(summary = "根据学历统计居民数量", description = "根据学历统计居民数量")
    public ResponseEntity<Long> countResidentsByEducation(
            @Parameter(description = "学历") @PathVariable ResidentInfo.Education education) {
        long count = residentInfoService.countResidentsByEducation(education);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/occupation/{occupation}")
    @Operation(summary = "根据职业统计居民数量", description = "根据职业统计居民数量")
    public ResponseEntity<Long> countResidentsByOccupation(
            @Parameter(description = "职业") @PathVariable ResidentInfo.Occupation occupation) {
        long count = residentInfoService.countResidentsByOccupation(occupation);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/statistics/overview")
    @Operation(summary = "获取居民统计概览", description = "获取居民统计概览信息")
    public ResponseEntity<Object> getResidentStatisticsOverview() {
        // TODO: 实现居民统计概览功能
        return ResponseEntity.ok("居民统计概览功能待实现");
    }
}
