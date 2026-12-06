package com.zzys.repository;


import com.zzys.entity.News;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 新闻Mapper接口
 *
 * @author zzys
 * @since 2025-01-XX
 */
@Mapper
public interface NewsMapper extends BaseMapper<News> {

    /**
     * 获取所有已发布的新闻
     */
    @Select("SELECT * FROM sys_news WHERE status = 1 AND deleted = 0 ORDER BY create_time DESC")
    List<News> selectPublishedNews();

    /**
     * 根据分类获取新闻
     */
    @Select("SELECT * FROM sys_news WHERE category = #{category} AND status = 1 AND deleted = 0 ORDER BY create_time DESC")
    List<News> selectByCategory(@Param("category") String category);

    /**
     * 搜索新闻
     */
    @Select("<script>" +
            "SELECT * FROM sys_news WHERE status = 1 AND deleted = 0 " +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (title LIKE CONCAT('%', #{keyword}, '%') OR content LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "<if test='category != null and category != \"\"'>" +
            "AND category = #{category} " +
            "</if>" +
            "ORDER BY create_time DESC" +
            "</script>")
    List<News> searchNews(@Param("keyword") String keyword, @Param("category") String category);

    /**
     * 分页获取新闻列表
     */
    @Select("<script>" +
            "SELECT * FROM sys_news WHERE deleted = 0 " +
            "<if test='category != null and category != \"\"'>" +
            "AND category = #{category} " +
            "</if>" +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (title LIKE CONCAT('%', #{keyword}, '%') OR content LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "ORDER BY create_time DESC LIMIT #{offset}, #{size}" +
            "</script>")
    List<News> selectNewsList(@Param("offset") int offset, @Param("size") int size,
                              @Param("category") String category, @Param("keyword") String keyword);

    /**
     * 统计新闻数量
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM sys_news WHERE deleted = 0 " +
            "<if test='category != null and category != \"\"'>" +
            "AND category = #{category} " +
            "</if>" +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (title LIKE CONCAT('%', #{keyword}, '%') OR content LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "</script>")
    int countNews(@Param("category") String category, @Param("keyword") String keyword);

    /**
     * 统计已发布新闻数量
     */
    @Select("SELECT COUNT(*) FROM sys_news WHERE status = 1 AND deleted = 0")
    int countPublishedNews();

    /**
     * 统计今日新增新闻数量
     */
    @Select("SELECT COUNT(*) FROM sys_news WHERE DATE(create_time) = CURDATE() AND deleted = 0")
    int countTodayNews();

    /**
     * 获取总阅读量
     */
    @Select("SELECT COALESCE(SUM(view_count), 0) FROM sys_news WHERE deleted = 0")
    int getTotalViews();

    /**
     * 获取分类统计
     */
    @Select("SELECT category, COUNT(*) as count FROM sys_news WHERE status = 1 AND deleted = 0 GROUP BY category")
    Map<String, Integer> getCategoryStatistics();

    /**
     * 增加阅读次数
     */
    @Update("UPDATE sys_news SET view_count = view_count + 1 WHERE id = #{id}")
    void incrementViewCount(@Param("id") Long id);

    @Update("UPDATE sys_news SET deleted = 1,update_time = #{now},update_by = #{username} WHERE id = #{id}")
    void deleteNews(Long id, LocalDateTime now, Long username);

    @Update("<script>" +
            "UPDATE sys_news SET " +
            "<if test='title != null'>title = #{title},</if>" +
            "<if test='date != null'>date = #{date},</if>" +
            "<if test='category != null'>category = #{category},</if>" +
            "<if test='content != null'>content = #{content},</if>" +
            "<if test='summary != null'>summary = #{summary},</if>" +
            "<if test='coverImage != null'>cover_image = #{coverImage},</if>" +
            "<if test='viewCount != null'>view_count = #{viewCount},</if>" +
            "<if test='isTop != null'>is_top = #{isTop},</if>" +
            "<if test='status != null'>status = #{status},</if>" +
            "<if test='sortWeight != null'>sort_weight = #{sortWeight},</if>" +
            "<if test='updateTime != null'>update_time = #{updateTime},</if>" +
            "<if test='updateBy != null'>update_by = #{updateBy}</if>" +
            "WHERE id = #{id} AND deleted = 0" +
            "</script>")
    int updateNews(News news);

}