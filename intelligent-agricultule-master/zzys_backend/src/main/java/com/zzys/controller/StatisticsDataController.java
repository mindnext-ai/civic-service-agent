package com.zzys.controller;

import com.zzys.entity.StatisticsData;
import com.zzys.service.StatisticsDataService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * 统计数据控制器
 */
@RestController
@RequestMapping("/statistics")
@Tag(name = "统计数据管理", description = "统计数据的增删改查操作")
public class StatisticsDataController {

    @Autowired
    private StatisticsDataService statisticsDataService;

    @PostMapping
    @Operation(summary = "创建统计数据", description = "创建新的统计数据记录")
    public ResponseEntity<StatisticsData> createStatisticsData(@Valid @RequestBody StatisticsData statisticsData) {
        try {
            StatisticsData createdStatisticsData = statisticsDataService.createStatisticsData(statisticsData);
            return ResponseEntity.ok(createdStatisticsData);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新统计数据", description = "更新指定ID的统计数据")
    public ResponseEntity<StatisticsData> updateStatisticsData(
            @Parameter(description = "统计数据ID") @PathVariable Long id,
            @Valid @RequestBody StatisticsData statisticsData) {
        try {
            statisticsData.setId(id);
            StatisticsData updatedStatisticsData = statisticsDataService.updateStatisticsData(id, statisticsData);
            return ResponseEntity.ok(updatedStatisticsData);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/{id}")
    @Operation(summary = "获取统计数据详情", description = "根据ID获取统计数据详细信息")
    public ResponseEntity<StatisticsData> getStatisticsDataById(
            @Parameter(description = "统计数据ID") @PathVariable Long id) {
        Optional<StatisticsData> statisticsData = statisticsDataService.getStatisticsDataById(id);
        return statisticsData.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除统计数据", description = "删除指定ID的统计数据（逻辑删除）")
    public ResponseEntity<Void> deleteStatisticsData(
            @Parameter(description = "统计数据ID") @PathVariable Long id) {
        try {
            statisticsDataService.deleteStatisticsData(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/batch")
    @Operation(summary = "批量删除统计数据", description = "批量删除多个统计数据")
    public ResponseEntity<Void> deleteStatisticsDataList(@RequestBody List<Long> ids) {
        try {
            statisticsDataService.deleteStatisticsData(ids);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    @Operation(summary = "获取统计数据列表", description = "分页获取统计数据列表")
    public ResponseEntity<Page<StatisticsData>> getStatisticsDataList(Pageable pageable) {
        Page<StatisticsData> statisticsDataList = statisticsDataService.getStatisticsData(pageable);
        return ResponseEntity.ok(statisticsDataList);
    }

    @GetMapping("/all")
    @Operation(summary = "获取所有统计数据", description = "获取所有统计数据列表")
    public ResponseEntity<List<StatisticsData>> getAllStatisticsData() {
        List<StatisticsData> statisticsDataList = statisticsDataService.getAllStatisticsData();
        return ResponseEntity.ok(statisticsDataList);
    }

    @GetMapping("/type/{statType}")
    @Operation(summary = "根据统计类型获取统计数据", description = "根据统计类型获取统计数据列表")
    public ResponseEntity<List<StatisticsData>> getStatisticsDataByType(
            @Parameter(description = "统计类型") @PathVariable String statType) {
        List<StatisticsData> statisticsDataList = statisticsDataService.getStatisticsDataByType(statType);
        return ResponseEntity.ok(statisticsDataList);
    }

    @GetMapping("/category/{statCategory}")
    @Operation(summary = "根据统计分类获取统计数据", description = "根据统计分类获取统计数据列表")
    public ResponseEntity<List<StatisticsData>> getStatisticsDataByCategory(
            @Parameter(description = "统计分类") @PathVariable String statCategory) {
        List<StatisticsData> statisticsDataList = statisticsDataService.getStatisticsDataByType(statCategory);
        return ResponseEntity.ok(statisticsDataList);
    }

    @GetMapping("/public")
    @Operation(summary = "获取公开统计数据", description = "获取所有公开统计数据列表")
    public ResponseEntity<List<StatisticsData>> getPublicStatisticsData() {
        List<StatisticsData> statisticsDataList = statisticsDataService.getPublicStatisticsData();
        return ResponseEntity.ok(statisticsDataList);
    }

    @GetMapping("/search")
    @Operation(summary = "搜索统计数据", description = "根据统计名称模糊搜索统计数据")
    public ResponseEntity<List<StatisticsData>> searchStatisticsData(
            @Parameter(description = "统计名称") @RequestParam String statName) {
        List<StatisticsData> statisticsDataList = statisticsDataService.searchStatisticsDataByName(statName);
        return ResponseEntity.ok(statisticsDataList);
    }

    @GetMapping("/search/description")
    @Operation(summary = "根据描述搜索统计数据", description = "根据统计描述模糊搜索统计数据")
    public ResponseEntity<List<StatisticsData>> searchStatisticsDataByDescription(
            @Parameter(description = "统计描述") @RequestParam String description) {
        List<StatisticsData> statisticsDataList = statisticsDataService.searchStatisticsDataByDescription(description);
        return ResponseEntity.ok(statisticsDataList);
    }

    @GetMapping("/date-range")
    @Operation(summary = "根据日期范围获取统计数据", description = "根据统计日期范围获取统计数据列表")
    public ResponseEntity<List<StatisticsData>> getStatisticsDataByDateRange(
            @Parameter(description = "开始日期") @RequestParam LocalDateTime startDate,
            @Parameter(description = "结束日期") @RequestParam LocalDateTime endDate) {
        List<StatisticsData> statisticsDataList = statisticsDataService.getStatisticsDataByDateRange(startDate, endDate);
        return ResponseEntity.ok(statisticsDataList);
    }

    @GetMapping("/period/{statPeriod}")
    @Operation(summary = "根据统计周期获取统计数据", description = "根据统计周期获取统计数据列表")
    public ResponseEntity<List<StatisticsData>> getStatisticsDataByPeriod(
            @Parameter(description = "统计周期") @PathVariable String statPeriod) {
        List<StatisticsData> statisticsDataList = statisticsDataService.getStatisticsDataByPeriod(statPeriod);
        return ResponseEntity.ok(statisticsDataList);
    }

    @GetMapping("/value-range")
    @Operation(summary = "根据统计值范围获取统计数据", description = "根据统计值范围获取统计数据列表")
    public ResponseEntity<List<StatisticsData>> getStatisticsDataByValueRange(
            @Parameter(description = "最小统计值") @RequestParam BigDecimal minValue,
            @Parameter(description = "最大统计值") @RequestParam BigDecimal maxValue) {
        List<StatisticsData> statisticsDataList = statisticsDataService.getStatisticsDataByValueRange(minValue, maxValue);
        return ResponseEntity.ok(statisticsDataList);
    }

    @GetMapping("/count")
    @Operation(summary = "统计数据数量", description = "获取统计数据总数")
    public ResponseEntity<Long> countStatisticsData() {
        long count = statisticsDataService.countStatisticsData();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/type/{statType}")
    @Operation(summary = "根据统计类型统计数量", description = "根据统计类型统计数据数量")
    public ResponseEntity<Long> countStatisticsDataByType(
            @Parameter(description = "统计类型") @PathVariable String statType) {
        long count = statisticsDataService.countStatisticsDataByType(statType);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/category/{statCategory}")
    @Operation(summary = "根据统计分类统计数量", description = "根据统计分类统计数据数量")
    public ResponseEntity<Long> countStatisticsDataByCategory(
            @Parameter(description = "统计分类") @PathVariable String statCategory) {
        long count = statisticsDataService.countStatisticsDataByType(statCategory);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/public")
    @Operation(summary = "统计公开数据数量", description = "统计公开统计数据数量")
    public ResponseEntity<Long> countPublicStatisticsData() {
        long count = statisticsDataService.countPublicStatisticsData();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/statistics/total-value")
    @Operation(summary = "获取总统计值", description = "获取所有统计数据的总值")
    public ResponseEntity<BigDecimal> getTotalStatisticsValue() {
        BigDecimal totalValue = statisticsDataService.getTotalStatisticsValue();
        return ResponseEntity.ok(totalValue);
    }

    @GetMapping("/statistics/overview")
    @Operation(summary = "获取统计数据统计概览", description = "获取统计数据统计概览信息")
    public ResponseEntity<Object> getStatisticsDataOverview() {
        // TODO: 实现统计数据统计概览功能
        return ResponseEntity.ok("统计数据统计概览功能待实现");
    }
}
