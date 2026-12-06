package com.zzys.repository;

import com.zzys.entity.Statistics;
import org.apache.ibatis.annotations.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 统计数据访问接口
 */
@Mapper
public interface StatisticsMapper {

    /**
     * 插入统计数据
     */
    @Insert("INSERT INTO statistics (stat_type, stat_name, stat_value, stat_unit, stat_date, stat_period, stat_category, stat_description, is_public, created_time, updated_time, created_by, updated_by, is_deleted, version) " +
            "VALUES (#{statType}, #{statName}, #{statValue}, #{statUnit}, #{statDate}, #{statPeriod}, #{statCategory}, #{statDescription}, #{isPublic}, #{createdTime}, #{updatedTime}, #{createdBy}, #{updatedBy}, #{isDeleted}, #{version})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Statistics statistics);

    /**
     * 根据ID更新统计数据
     */
    @Update("UPDATE statistics SET stat_type=#{statType}, stat_name=#{statName}, stat_value=#{statValue}, stat_unit=#{statUnit}, stat_date=#{statDate}, stat_period=#{statPeriod}, stat_category=#{statCategory}, stat_description=#{statDescription}, is_public=#{isPublic}, updated_time=#{updatedTime}, updated_by=#{updatedBy}, version=#{version} WHERE id=#{id}")
    int updateById(Statistics statistics);

    /**
     * 根据ID删除统计数据
     */
    @Delete("DELETE FROM statistics WHERE id=#{id}")
    int deleteById(Long id);

    /**
     * 根据ID列表批量删除统计数据
     */
    @Delete("<script>" +
            "DELETE FROM statistics WHERE id IN " +
            "<foreach collection='list' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    int deleteBatchIds(@Param("list") List<Long> ids);

    /**
     * 删除所有统计数据
     */
    @Delete("DELETE FROM statistics")
    int delete(Object wrapper);

    /**
     * 根据ID查询统计数据
     */
    @Select("SELECT * FROM statistics WHERE id=#{id} AND is_deleted=0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "statType", column = "stat_type"),
        @Result(property = "statName", column = "stat_name"),
        @Result(property = "statValue", column = "stat_value"),
        @Result(property = "statUnit", column = "stat_unit"),
        @Result(property = "statDate", column = "stat_date"),
        @Result(property = "statPeriod", column = "stat_period"),
        @Result(property = "statCategory", column = "stat_category"),
        @Result(property = "statDescription", column = "stat_description"),
        @Result(property = "isPublic", column = "is_public"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    Statistics selectById(Long id);

    /**
     * 查询所有统计数据
     */
    @Select("SELECT * FROM statistics WHERE is_deleted=0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "statType", column = "stat_type"),
        @Result(property = "statName", column = "stat_name"),
        @Result(property = "statValue", column = "stat_value"),
        @Result(property = "statUnit", column = "stat_unit"),
        @Result(property = "statDate", column = "stat_date"),
        @Result(property = "statPeriod", column = "stat_period"),
        @Result(property = "statCategory", column = "stat_category"),
        @Result(property = "statDescription", column = "stat_description"),
        @Result(property = "isPublic", column = "is_public"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    List<Statistics> selectList(Object wrapper);

    /**
     * 根据ID列表查询统计数据
     */
    @Select("<script>" +
            "SELECT * FROM statistics WHERE id IN " +
            "<foreach collection='list' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            " AND is_deleted=0" +
            "</script>")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "statType", column = "stat_type"),
        @Result(property = "statName", column = "stat_name"),
        @Result(property = "statValue", column = "stat_value"),
        @Result(property = "statUnit", column = "stat_unit"),
        @Result(property = "statDate", column = "stat_date"),
        @Result(property = "statPeriod", column = "stat_period"),
        @Result(property = "statCategory", column = "stat_category"),
        @Result(property = "statDescription", column = "stat_description"),
        @Result(property = "isPublic", column = "is_public"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    List<Statistics> selectBatchIds(@Param("list") List<Long> ids);

    /**
     * 统计数量
     */
    @Select("SELECT COUNT(*) FROM statistics WHERE is_deleted=0")
    long selectCount(Object wrapper);

    /**
     * 根据统计类型查询统计数据
     */
    @Select("SELECT * FROM statistics WHERE stat_type=#{statType} AND is_deleted=0 ORDER BY stat_date DESC")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "statType", column = "stat_type"),
        @Result(property = "statName", column = "stat_name"),
        @Result(property = "statValue", column = "stat_value"),
        @Result(property = "statUnit", column = "stat_unit"),
        @Result(property = "statDate", column = "stat_date"),
        @Result(property = "statPeriod", column = "stat_period"),
        @Result(property = "statCategory", column = "stat_category"),
        @Result(property = "statDescription", column = "stat_description"),
        @Result(property = "isPublic", column = "is_public"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    List<Statistics> selectByStatType(String statType);

    /**
     * 根据统计分类查询统计数据
     */
    @Select("SELECT * FROM statistics WHERE stat_category=#{statCategory} AND is_deleted=0 ORDER BY stat_date DESC")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "statType", column = "stat_type"),
        @Result(property = "statName", column = "stat_name"),
        @Result(property = "statValue", column = "stat_value"),
        @Result(property = "statUnit", column = "stat_unit"),
        @Result(property = "statDate", column = "stat_date"),
        @Result(property = "statPeriod", column = "stat_period"),
        @Result(property = "statCategory", column = "stat_category"),
        @Result(property = "statDescription", column = "stat_description"),
        @Result(property = "isPublic", column = "is_public"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    List<Statistics> selectByStatCategory(String statCategory);

    /**
     * 根据日期范围查询统计数据
     */
    @Select("SELECT * FROM statistics WHERE stat_date BETWEEN #{startDate} AND #{endDate} AND is_deleted=0 ORDER BY stat_date DESC")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "statType", column = "stat_type"),
        @Result(property = "statName", column = "stat_name"),
        @Result(property = "statValue", column = "stat_value"),
        @Result(property = "statUnit", column = "stat_unit"),
        @Result(property = "statDate", column = "stat_date"),
        @Result(property = "statPeriod", column = "stat_period"),
        @Result(property = "statCategory", column = "stat_category"),
        @Result(property = "statDescription", column = "stat_description"),
        @Result(property = "isPublic", column = "is_public"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    List<Statistics> selectByStatDateRange(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * 根据统计周期查询统计数据
     */
    @Select("SELECT * FROM statistics WHERE stat_period=#{statPeriod} AND is_deleted=0 ORDER BY stat_date DESC")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "statType", column = "stat_type"),
        @Result(property = "statName", column = "stat_name"),
        @Result(property = "statValue", column = "stat_value"),
        @Result(property = "statUnit", column = "stat_unit"),
        @Result(property = "statDate", column = "stat_date"),
        @Result(property = "statPeriod", column = "stat_period"),
        @Result(property = "statCategory", column = "stat_category"),
        @Result(property = "statDescription", column = "stat_description"),
        @Result(property = "isPublic", column = "is_public"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    List<Statistics> selectByStatPeriod(String statPeriod);

    /**
     * 查询公开的统计数据
     */
    @Select("SELECT * FROM statistics WHERE is_public=1 AND is_deleted=0 ORDER BY stat_date DESC")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "statType", column = "stat_type"),
        @Result(property = "statName", column = "stat_name"),
        @Result(property = "statValue", column = "stat_value"),
        @Result(property = "statUnit", column = "stat_unit"),
        @Result(property = "statDate", column = "stat_date"),
        @Result(property = "statPeriod", column = "stat_period"),
        @Result(property = "statCategory", column = "stat_category"),
        @Result(property = "statDescription", column = "stat_description"),
        @Result(property = "isPublic", column = "is_public"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    List<Statistics> selectPublicStatistics();

    /**
     * 根据统计类型获取最新数据
     */
    @Select("SELECT * FROM statistics WHERE stat_type=#{statType} AND is_deleted=0 ORDER BY stat_date DESC LIMIT 1")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "statType", column = "stat_type"),
        @Result(property = "statName", column = "stat_name"),
        @Result(property = "statValue", column = "stat_value"),
        @Result(property = "statUnit", column = "stat_unit"),
        @Result(property = "statDate", column = "stat_date"),
        @Result(property = "statPeriod", column = "stat_period"),
        @Result(property = "statCategory", column = "stat_category"),
        @Result(property = "statDescription", column = "stat_description"),
        @Result(property = "isPublic", column = "is_public"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    Statistics selectLatestByStatType(String statType);

    /**
     * 获取统计数据趋势
     */
    @Select("SELECT * FROM statistics WHERE stat_type=#{statType} AND stat_date BETWEEN #{startDate} AND #{endDate} AND is_deleted=0 ORDER BY stat_date ASC")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "statType", column = "stat_type"),
        @Result(property = "statName", column = "stat_name"),
        @Result(property = "statValue", column = "stat_value"),
        @Result(property = "statUnit", column = "stat_unit"),
        @Result(property = "statDate", column = "stat_date"),
        @Result(property = "statPeriod", column = "stat_period"),
        @Result(property = "statCategory", column = "stat_category"),
        @Result(property = "statDescription", column = "stat_description"),
        @Result(property = "isPublic", column = "is_public"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time"),
        @Result(property = "createdBy", column = "created_by"),
        @Result(property = "updatedBy", column = "updated_by"),
        @Result(property = "isDeleted", column = "is_deleted"),
        @Result(property = "version", column = "version")
    })
    List<Statistics> selectStatisticTrend(String statType, LocalDateTime startDate, LocalDateTime endDate);

    /**
     * 获取统计数据汇总
     */
    @Select("SELECT " +
            "COUNT(*) as total_count, " +
            "AVG(stat_value) as avg_value, " +
            "MAX(stat_value) as max_value, " +
            "MIN(stat_value) as min_value, " +
            "SUM(stat_value) as sum_value " +
            "FROM statistics WHERE stat_type=#{statType} AND is_deleted=0")
    Map<String, Object> selectStatisticSummary(String statType);

    /**
     * 获取统计数据图表数据
     */
    @Select("SELECT stat_date as date, stat_value as value FROM statistics WHERE stat_type=#{statType} AND is_deleted=0 ORDER BY stat_date ASC")
    List<Map<String, Object>> selectStatisticChartData(String statType, String chartType);

    /**
     * 批量保存统计数据
     */
    @Insert("<script>" +
            "INSERT INTO statistics (stat_type, stat_name, stat_value, stat_unit, stat_date, stat_period, stat_category, stat_description, is_public, created_time, updated_time, created_by, updated_by, is_deleted, version) VALUES " +
            "<foreach collection='list' item='item' separator=','>" +
            "(#{item.statType}, #{item.statName}, #{item.statValue}, #{item.statUnit}, #{item.statDate}, #{item.statPeriod}, #{item.statCategory}, #{item.statDescription}, #{item.isPublic}, #{item.createdTime}, #{item.updatedTime}, #{item.createdBy}, #{item.updatedBy}, #{item.isDeleted}, #{item.version})" +
            "</foreach>" +
            "</script>")
    int batchInsertStatistics(@Param("list") List<Statistics> statistics);

    /**
     * 更新统计数据值
     */
    @Update("UPDATE statistics SET stat_value=#{statValue}, updated_time=#{updatedTime} WHERE id=#{id}")
    int updateStatisticValue(Long id, BigDecimal statValue, LocalDateTime updatedTime);

    /**
     * 根据统计类型删除统计数据
     */
    @Delete("DELETE FROM statistics WHERE stat_type=#{statType}")
    int deleteByStatType(String statType);

    /**
     * 获取统计数据统计信息
     */
    @Select("SELECT " +
            "COUNT(*) as total_count, " +
            "COUNT(DISTINCT stat_type) as type_count, " +
            "COUNT(DISTINCT stat_category) as category_count, " +
            "AVG(stat_value) as avg_value " +
            "FROM statistics WHERE is_deleted=0")
    Map<String, Object> selectStatisticsInfo();
}
