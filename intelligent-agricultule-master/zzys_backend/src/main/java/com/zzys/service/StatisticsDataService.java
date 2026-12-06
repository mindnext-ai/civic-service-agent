package com.zzys.service;

import com.zzys.entity.StatisticsData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * 统计数据服务接口
 */
public interface StatisticsDataService {
    
    /**
     * 创建统计数据
     */
    StatisticsData createStatisticsData(StatisticsData statisticsData);
    
    /**
     * 根据ID获取统计数据
     */
    Optional<StatisticsData> getStatisticsDataById(Long id);
    
    /**
     * 获取所有统计数据
     */
    List<StatisticsData> getAllStatisticsData();
    
    /**
     * 分页获取统计数据
     */
    Page<StatisticsData> getStatisticsData(Pageable pageable);
    
    /**
     * 更新统计数据
     */
    StatisticsData updateStatisticsData(Long id, StatisticsData statisticsData);
    
    /**
     * 删除统计数据
     */
    void deleteStatisticsData(Long id);
    
    /**
     * 根据统计类型获取数据
     */
    List<StatisticsData> getStatisticsDataByType(String type);
    
    /**
     * 根据年份获取数据
     */
    List<StatisticsData> getStatisticsDataByYear(Integer year);
    
    /**
     * 根据月份获取数据
     */
    List<StatisticsData> getStatisticsDataByMonth(Integer year, Integer month);
    
    /**
     * 根据统计类型和年份获取数据
     */
    List<StatisticsData> getStatisticsDataByTypeAndYear(String type, Integer year);
    
    /**
     * 统计总数
     */
    long countStatisticsData();
    
    /**
     * 根据统计类型统计数量
     */
    long countStatisticsDataByType(String type);
    
    /**
     * 批量删除统计数据
     */
    void deleteStatisticsData(List<Long> ids);
    
    /**
     * 获取最新的统计数据
     */
    List<StatisticsData> getLatestStatisticsData(String type, int limit);
    
    /**
     * 获取总统计值
     */
    BigDecimal getTotalStatisticsValue();
    
    /**
     * 获取统计数据统计概览
     */
    Object getStatisticsDataOverview();
    
    /**
     * 根据ID获取统计数据
     */
    Optional<StatisticsData> findById(Long id);
    
    /**
     * 批量删除统计数据
     */
    void deleteStatisticsDataList(List<Long> ids);
    
    /**
     * 分页获取统计数据列表
     */
    Page<StatisticsData> getStatisticsDataList(Pageable pageable);
    
    /**
     * 根据分类获取统计数据
     */
    List<StatisticsData> getStatisticsDataByCategory(String category);
    
    /**
     * 获取公开统计数据
     */
    List<StatisticsData> getPublicStatisticsData();
    
    /**
     * 根据名称搜索统计数据
     */
    List<StatisticsData> searchStatisticsDataByName(String name);
    
    /**
     * 根据描述搜索统计数据
     */
    List<StatisticsData> searchStatisticsDataByDescription(String description);
    
    /**
     * 根据日期范围获取统计数据
     */
    List<StatisticsData> getStatisticsDataByDateRange(java.time.LocalDateTime startDate, java.time.LocalDateTime endDate);
    
    /**
     * 根据周期获取统计数据
     */
    List<StatisticsData> getStatisticsDataByPeriod(String period);
    
    /**
     * 根据值范围获取统计数据
     */
    List<StatisticsData> getStatisticsDataByValueRange(BigDecimal minValue, BigDecimal maxValue);
    
    /**
     * 根据分类统计数量
     */
    long countStatisticsDataByCategory(String category);
    
    /**
     * 统计公开数据数量
     */
    long countPublicStatisticsData();
}
