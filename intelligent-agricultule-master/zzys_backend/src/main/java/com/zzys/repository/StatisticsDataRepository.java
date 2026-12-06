package com.zzys.repository;

import com.zzys.entity.StatisticsData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 统计数据数据访问层
 */
@Repository
public interface StatisticsDataRepository extends JpaRepository<StatisticsData, Long> {
    
    /**
     * 根据统计类型查询
     */
    List<StatisticsData> findByStatType(String type);
    
    /**
     * 根据年份查询
     */
    @Query("SELECT s FROM StatisticsData s WHERE YEAR(s.statDate) = :year")
    List<StatisticsData> findByYear(@Param("year") Integer year);
    
    /**
     * 根据年份和月份查询
     */
    @Query("SELECT s FROM StatisticsData s WHERE YEAR(s.statDate) = :year AND MONTH(s.statDate) = :month")
    List<StatisticsData> findByYearAndMonth(@Param("year") Integer year, @Param("month") Integer month);
    
    /**
     * 根据统计类型和年份查询
     */
    @Query("SELECT s FROM StatisticsData s WHERE s.statType = :type AND YEAR(s.statDate) = :year")
    List<StatisticsData> findByStatisticsTypeAndYear(@Param("type") String type, @Param("year") Integer year);
    
    /**
     * 根据统计类型统计数量
     */
    long countByStatType(String type);
    
    /**
     * 根据年份统计数量
     */
    @Query("SELECT COUNT(s) FROM StatisticsData s WHERE YEAR(s.statDate) = :year")
    long countByYear(@Param("year") Integer year);
    
    /**
     * 根据统计类型分页查询
     */
    Page<StatisticsData> findByStatType(String type, Pageable pageable);
    
    /**
     * 根据年份分页查询
     */
    @Query("SELECT s FROM StatisticsData s WHERE YEAR(s.statDate) = :year")
    Page<StatisticsData> findByYear(@Param("year") Integer year, Pageable pageable);
    
    /**
     * 根据统计类型排序查询
     */
    Page<StatisticsData> findByStatTypeOrderByCreatedTimeDesc(String type, Pageable pageable);
    
    /**
     * 根据年份范围查询
     */
    @Query("SELECT s FROM StatisticsData s WHERE YEAR(s.statDate) BETWEEN :startYear AND :endYear")
    List<StatisticsData> findByYearBetween(@Param("startYear") Integer startYear, @Param("endYear") Integer endYear);
    
    /**
     * 根据统计类型和年份范围查询
     */
    @Query("SELECT s FROM StatisticsData s WHERE s.statType = :type AND YEAR(s.statDate) BETWEEN :startYear AND :endYear")
    List<StatisticsData> findByStatisticsTypeAndYearBetween(@Param("type") String type, @Param("startYear") Integer startYear, @Param("endYear") Integer endYear);
    
    /**
     * 根据分类查询
     */
    List<StatisticsData> findByStatCategory(String category);
    
    /**
     * 根据是否公开查询
     */
    List<StatisticsData> findByIsPublicTrue();
    
    /**
     * 根据名称模糊查询
     */
    List<StatisticsData> findByStatNameContaining(String name);
    
    /**
     * 根据描述模糊查询
     */
    List<StatisticsData> findByStatDescriptionContaining(String description);
    
    /**
     * 根据创建时间范围查询
     */
    List<StatisticsData> findByCreatedTimeBetween(java.time.LocalDateTime startDate, java.time.LocalDateTime endDate);
    
    /**
     * 根据周期查询
     */
    List<StatisticsData> findByStatPeriod(String period);
    
    /**
     * 根据值范围查询
     */
    List<StatisticsData> findByStatValueBetween(java.math.BigDecimal minValue, java.math.BigDecimal maxValue);
    
    /**
     * 根据分类统计数量
     */
    long countByStatCategory(String category);
    
    /**
     * 根据是否公开统计数量
     */
    long countByIsPublicTrue();
}