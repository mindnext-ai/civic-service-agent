package com.zzys.controller.townManagement;
import com.zzys.common.dto.ApiResponse;
import com.zzys.common.dto.ApiResponse;
import com.zzys.entity.News;
import com.zzys.service.NewsService;
import com.zzys.common.dto.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;

/**
 * 新闻控制器
 *
 * @author zzys
 * @since 2025-01-XX
 */
@RestController
@RequestMapping("/news")
@CrossOrigin(origins = "*")
public class NewsController {

    @Autowired
    private NewsService newsService;

    /**
     * 获取所有新闻 (按分类分组)
     */
    @GetMapping("/all")
    public ApiResponse<Map<String, List<News>>> getAllNewsGroupByCategory() {
        try {
            Map<String, List<News>> result = newsService.getAllNewsGroupByCategory();
            return ApiResponse.success(result);
        } catch (Exception e) {
            return ApiResponse.error("获取新闻数据失败: " + e.getMessage());
        }
    }

    /**
     * 根据分类获取新闻列表
     */
    @GetMapping("/category/{category}")
    public ApiResponse<List<News>> getNewsByCategory(@PathVariable String category) {
        try {
            List<News> news = newsService.getNewsByCategory(category);
            return ApiResponse.success(news);
        } catch (Exception e) {
            return ApiResponse.error("获取分类新闻失败: " + e.getMessage());
        }
    }

    /**
     * 获取新闻详情
     */
    @GetMapping("/{id}")
    public ApiResponse<News> getNewsById(@PathVariable Long id) {
        try {
            News news = newsService.getNewsById(id);
            if (news == null) {
                return ApiResponse.notFound("新闻不存在");
            }
            return ApiResponse.success(news);
        } catch (Exception e) {
            return ApiResponse.error("获取新闻详情失败: " + e.getMessage());
        }
    }

    /**
     * 搜索新闻
     */
    @GetMapping("/search")
    public ApiResponse<List<News>> searchNews(
            @RequestParam String keyword,
            @RequestParam(required = false) String category) {
        try {
            List<News> news = newsService.searchNews(keyword, category);
            return ApiResponse.success(news);
        } catch (Exception e) {
            return ApiResponse.error("搜索新闻失败: " + e.getMessage());
        }
    }

    /**
     * 分页获取新闻列表
     */
    @GetMapping("/list")
    public ApiResponse<PageResult<News>> getNewsList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String keyword) {
        try {
            PageResult<News> result = newsService.getNewsList(page, size, category, keyword);
            return ApiResponse.success(result);
        } catch (Exception e) {
            return ApiResponse.error("获取新闻列表失败: " + e.getMessage());
        }
    }

    /**
     * 创建新闻
     */
    @PostMapping
    public ApiResponse<News> createNews(@Valid @RequestBody News news) {
        try {
            News createdNews = newsService.createNews(news);
            return ApiResponse.success("创建新闻成功", createdNews);
        } catch (Exception e) {
            return ApiResponse.error("创建新闻失败: " + e.getMessage());
        }
    }

    /**
     * 更新新闻
     */
    @PutMapping("/{id}")
    public ApiResponse<News> updateNews(@PathVariable String id, @Valid @RequestBody News news) {
        try {
            news.setId(id);
            News updatedNews = newsService.updateNews(news);
            return ApiResponse.success("更新新闻成功", updatedNews);
        } catch (Exception e) {
            return ApiResponse.error("更新新闻失败: " + e.getMessage());
        }
    }

    /**
     * 删除新闻
     */
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteNews(@PathVariable Long id) {
        try {
            newsService.deleteNews(id);
            return ApiResponse.success( "删除新闻成功", null);
        } catch (Exception e) {
            return ApiResponse.error("删除新闻失败: " + e.getMessage());
        }
    }

    /**
     * 发布新闻
     */
    @PostMapping("/{id}/publish")
    public ApiResponse<Void> publishNews(@PathVariable Long id) {
        try {
            newsService.publishNews(id);
            return ApiResponse.success("发布新闻成功", null);
        } catch (Exception e) {
            return ApiResponse.error("发布新闻失败: " + e.getMessage());
        }
    }

    /**
     * 增加阅读次数
     */
    @PostMapping("/{id}/view")
    public ApiResponse<Void> incrementViewCount(@PathVariable Long id) {
        try {
            newsService.incrementViewCount(id);
            return ApiResponse.success("更新阅读次数成功", null);
        } catch (Exception e) {
            return ApiResponse.error("更新阅读次数失败: " + e.getMessage());
        }
    }

    /**
     * 获取新闻总览统计
     */
    @GetMapping("/overview")
    public ApiResponse<Map<String, Object>> getNewsOverview() {
        try {
            Map<String, Object> overview = newsService.getNewsOverview();
            return ApiResponse.success(overview);
        } catch (Exception e) {
            return ApiResponse.error("获取统计信息失败: " + e.getMessage());
        }
    }
}
