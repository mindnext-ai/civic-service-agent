package com.zzys.controller;

import com.zzys.entity.VillageInfo;
import com.zzys.service.VillageInfoService;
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
 * 村庄信息控制器
 */
@RestController
@RequestMapping("/villages")
@Tag(name = "村庄信息管理", description = "村庄信息的增删改查操作")
@CrossOrigin(origins = "*")
public class VillageInfoController {

    @Autowired
    private VillageInfoService villageInfoService;

    @PostMapping
    @Operation(summary = "创建村庄", description = "创建新的村庄信息")
    public ResponseEntity<VillageInfo> createVillage(@Valid @RequestBody VillageInfo villageInfo) {
        try {
            VillageInfo createdVillage = villageInfoService.createVillageInfo(villageInfo);
            return ResponseEntity.ok(createdVillage);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新村庄", description = "更新指定ID的村庄信息")
    public ResponseEntity<VillageInfo> updateVillage(
            @Parameter(description = "村庄ID") @PathVariable Long id,
            @Valid @RequestBody VillageInfo villageInfo) {
        try {
            villageInfo.setId(id);
            VillageInfo updatedVillage = villageInfoService.updateVillageInfo(villageInfo);
            return ResponseEntity.ok(updatedVillage);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/{id}")
    @Operation(summary = "获取村庄详情", description = "根据ID获取村庄详细信息")
    public ResponseEntity<VillageInfo> getVillageById(
            @Parameter(description = "村庄ID") @PathVariable Long id) {
        Optional<VillageInfo> villageInfo = villageInfoService.getVillageInfoById(id);
        return villageInfo.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除村庄", description = "删除指定ID的村庄（逻辑删除）")
    public ResponseEntity<Void> deleteVillage(
            @Parameter(description = "村庄ID") @PathVariable Long id) {
        try {
            villageInfoService.deleteVillageInfo(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/batch")
    @Operation(summary = "批量删除村庄", description = "批量删除多个村庄")
    public ResponseEntity<Void> deleteVillages(@RequestBody List<Long> ids) {
        try {
            villageInfoService.deleteVillageInfos(ids);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    @Operation(summary = "获取村庄列表", description = "分页获取村庄列表")
    public ResponseEntity<Page<VillageInfo>> getVillages(Pageable pageable) {
        Page<VillageInfo> villages = villageInfoService.getVillageInfos(pageable);
        return ResponseEntity.ok(villages);
    }

    @GetMapping("/all")
    @Operation(summary = "获取所有村庄", description = "获取所有村庄列表")
    public ResponseEntity<List<VillageInfo>> getAllVillages() {
        List<VillageInfo> villages = villageInfoService.getAllVillageInfos();
        return ResponseEntity.ok(villages);
    }

    @GetMapping("/name/{villageName}")
    @Operation(summary = "根据村庄名称获取村庄", description = "根据村庄名称获取村庄信息")
    public ResponseEntity<VillageInfo> getVillageByName(
            @Parameter(description = "村庄名称") @PathVariable String villageName) {
        Optional<VillageInfo> villageInfo = villageInfoService.getVillageInfoByName(villageName);
        return villageInfo.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/code/{villageCode}")
    @Operation(summary = "根据村庄编码获取村庄", description = "根据村庄编码获取村庄信息")
    public ResponseEntity<VillageInfo> getVillageByCode(
            @Parameter(description = "村庄编码") @PathVariable String villageCode) {
        Optional<VillageInfo> villageInfo = villageInfoService.getVillageInfoByCode(villageCode);
        return villageInfo.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/town/{townId}")
    @Operation(summary = "根据乡镇获取村庄", description = "根据乡镇ID获取村庄列表")
    public ResponseEntity<List<VillageInfo>> getVillagesByTown(
            @Parameter(description = "乡镇ID") @PathVariable Long townId) {
        List<VillageInfo> villages = villageInfoService.getVillageInfosByTownId(townId);
        return ResponseEntity.ok(villages);
    }

    @GetMapping("/type/{villageType}")
    @Operation(summary = "根据村庄类型获取村庄", description = "根据村庄类型获取村庄列表")
    public ResponseEntity<List<VillageInfo>> getVillagesByType(
            @Parameter(description = "村庄类型") @PathVariable VillageInfo.VillageType villageType) {
        List<VillageInfo> villages = villageInfoService.getVillageInfosByType(villageType);
        return ResponseEntity.ok(villages);
    }

    @GetMapping("/search")
    @Operation(summary = "搜索村庄", description = "根据关键词搜索村庄")
    public ResponseEntity<List<VillageInfo>> searchVillages(
            @Parameter(description = "搜索关键词") @RequestParam String keyword) {
        List<VillageInfo> villages = villageInfoService.searchVillageInfos(keyword);
        return ResponseEntity.ok(villages);
    }

    @GetMapping("/count")
    @Operation(summary = "统计村庄数量", description = "获取村庄总数")
    public ResponseEntity<Long> countVillages() {
        long count = villageInfoService.countVillageInfos();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/town/{townId}")
    @Operation(summary = "根据乡镇统计村庄数量", description = "根据乡镇ID统计村庄数量")
    public ResponseEntity<Long> countVillagesByTown(
            @Parameter(description = "乡镇ID") @PathVariable Long townId) {
        long count = villageInfoService.countVillageInfosByTownId(townId);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/type/{villageType}")
    @Operation(summary = "根据村庄类型统计村庄数量", description = "根据村庄类型统计村庄数量")
    public ResponseEntity<Long> countVillagesByType(
            @Parameter(description = "村庄类型") @PathVariable VillageInfo.VillageType villageType) {
        long count = villageInfoService.countVillageInfosByType(villageType);
        return ResponseEntity.ok(count);
    }
}

