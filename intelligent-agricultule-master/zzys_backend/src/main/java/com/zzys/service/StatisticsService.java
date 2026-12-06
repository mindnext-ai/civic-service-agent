package com.zzys.service;

import com.zzys.entity.Statistics;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 统计服务接口
 */
public interface StatisticsService extends BaseService<Statistics> {

    /**
     * 根据统计类型查找统计数据
     */
    List<Statistics> findByStatType(String statType);

    /**
     * 根据统计分类查找统计数据
     */
    List<Statistics> findByStatCategory(String statCategory);

    /**
     * 根据统计日期范围查找统计数据
     */
    List<Statistics> findByStatDateRange(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * 根据统计周期查找统计数据
     */
    List<Statistics> findByStatPeriod(String statPeriod);

    /**
     * 获取公开的统计数据
     */
    List<Statistics> findPublicStatistics();

    /**
     * 根据统计类型和日期获取最新数据
     */
    Statistics findLatestByStatType(String statType);

    /**
     * 获取统计数据的趋势
     */
    List<Statistics> getStatisticTrend(String statType, LocalDateTime startDate, LocalDateTime endDate);

    /**
     * 获取统计数据汇总
     */
    Map<String, Object> getStatisticSummary(String statType);

    /**
     * 获取统计数据图表数据
     */
    Map<String, Object> getStatisticChartData(String statType, String chartType);

    /**
     * 批量保存统计数据
     */
    int batchSaveStatistics(List<Statistics> statistics);

    /**
     * 更新统计数据
     */
    Statistics updateStatistic(Long id, BigDecimal statValue);

    /**
     * 删除指定类型的统计数据
     */
    int deleteByStatType(String statType);

    /**
     * 获取统计数据统计信息
     */
    Map<String, Object> getStatisticsInfo();
}
