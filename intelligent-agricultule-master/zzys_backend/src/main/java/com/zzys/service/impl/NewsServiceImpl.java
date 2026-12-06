package com.zzys.service.impl;
import com.zzys.entity.News;
import com.zzys.repository.NewsMapper;
import com.zzys.common.dto.PageResult;
import com.zzys.service.NewsService;
import com.zzys.utils.GetCurrentUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 新闻服务实现类
 *
 * @author zzys
 * @since 2025-01-XX
 */
@Service
@Transactional
public class NewsServiceImpl implements NewsService {

    @Autowired
    private NewsMapper newsMapper;
    @Autowired
    private GetCurrentUserUtils getCurrentUser;

    @Override
    public Map<String, List<News>> getAllNewsGroupByCategory() {
        // 获取所有已发布的新闻
        List<News> allNews = newsMapper.selectPublishedNews();

        // 按分类分组
        Map<String, List<News>> groupedNews = allNews.stream()
                .collect(Collectors.groupingBy(News::getCategory));

        // 按日期倒序排列每个分类的新闻
        groupedNews.forEach((category, newsList) -> {
            newsList.sort((a, b) -> b.getDate().compareTo(a.getDate()));
        });

        return groupedNews;
    }

    @Override
    public List<News> getNewsByCategory(String category) {
        return newsMapper.selectByCategory(category);
    }

    @Override
    public News getNewsById(Long id) {
        return newsMapper.selectById(id);
    }

    @Override
    public List<News> searchNews(String keyword, String category) {
        return newsMapper.searchNews(keyword, category);
    }

    @Override
    public PageResult<News> getNewsList(Integer page, Integer size, String category, String keyword) {
        // 计算偏移量
        int offset = (page - 1) * size;

        // 获取总数
        int total = newsMapper.countNews(category, keyword);

        // 获取分页数据
        List<News> newsList = newsMapper.selectNewsList(offset, size, category, keyword);

        return new PageResult<>(newsList, (long) total, page, size);
    }

    @Override
    public News createNews(News news) {
        // 设置默认值
        news.setViewCount(0);
        news.setStatus(1); // 启用状态
        news.setIsTop(0); // 默认不置顶
        news.setSortWeight(0); // 默认排序权重
        news.setCreateTime(LocalDateTime.now());
        news.setUpdateTime(LocalDateTime.now());

        newsMapper.insert(news);
        return news;
    }

    @Override
    public News updateNews(News news) {
        news.setUpdateTime(LocalDateTime.now());
        news.setUpdateBy(getCurrentUser.getCurrentUser().getId());
        int update = newsMapper.updateNews(news);
        return news;
    }

    @Override
    public void deleteNews(Long id) {
        // 逻辑删除
        LocalDateTime now = LocalDateTime.now();
        //获取当前登录用户
        Long username = getCurrentUser.getCurrentUser().getId();
        newsMapper.deleteNews(id, now,username);
    }

    @Override
    public void publishNews(Long id) {
        News news = newsMapper.selectById(id);
        if (news != null) {
            news.setStatus(1); // 发布状态
            news.setUpdateTime(LocalDateTime.now());
            newsMapper.updateById(news);
        }
    }

    @Override
    public void incrementViewCount(Long id) {
        newsMapper.incrementViewCount(id);
    }

    @Override
    public Map<String, Object> getNewsOverview() {
        Map<String, Object> overview = new HashMap<>();

        // 总新闻数
        int totalNews = newsMapper.countNews(null, null);
        overview.put("totalNews", totalNews);

        // 已发布新闻数
        int publishedNews = newsMapper.countPublishedNews();
        overview.put("publishedNews", publishedNews);

        // 今日新增新闻数
        int todayNews = newsMapper.countTodayNews();
        overview.put("todayNews", todayNews);

        // 总阅读量
        int totalViews = newsMapper.getTotalViews();
        overview.put("totalViews", totalViews);

        // 分类统计
        Map<String, Integer> categoryStats = newsMapper.getCategoryStatistics();
        overview.put("categoryStats", categoryStats);

        return overview;
    }
}
