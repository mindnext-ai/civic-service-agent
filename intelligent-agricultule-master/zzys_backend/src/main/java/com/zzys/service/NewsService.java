package com.zzys.service;
import com.zzys.entity.News;
import com.zzys.common.dto.PageResult;
import java.util.List;
import java.util.Map;

/**
 * 新闻服务接口
 *
 * @author zzys
 * @since 2025-01-XX
 */
public interface NewsService {

    Map<String, List<News>> getAllNewsGroupByCategory();

    List<News> getNewsByCategory(String category);

    News getNewsById(Long id);

    List<News> searchNews(String keyword, String category);

    PageResult<News> getNewsList(Integer page, Integer size, String category, String keyword);

    News createNews(News news);

    News updateNews(News news);

    void deleteNews(Long id);

    void publishNews(Long id);

    void incrementViewCount(Long id);

    Map<String, Object> getNewsOverview();
}