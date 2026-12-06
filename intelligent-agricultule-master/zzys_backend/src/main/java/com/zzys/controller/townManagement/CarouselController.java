package com.zzys.controller.townManagement;

import com.zzys.common.dto.ApiResponse;
import com.zzys.entity.Carousel;
import com.zzys.service.CarouselService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

/**
 * 轮播图控制器
 *
 * @author zzys
 * @since 2025-01-XX
 */
@RestController
@RequestMapping("/carousel")
@CrossOrigin(origins = "*")
public class CarouselController {

    @Autowired
    private CarouselService carouselService;

    /**
     * 获取所有轮播图
     */
    @GetMapping("/images")
    public ApiResponse<List<Carousel>> getAllCarousels() {
        try {
            List<Carousel> carousels = carouselService.getAllCarousels();
            return ApiResponse.success(carousels);
        } catch (Exception e) {
            return ApiResponse.error("获取轮播图列表失败: " + e.getMessage());
        }
    }

    /**
     * 获取启用的轮播图（前端首页使用）
     */
    @GetMapping("/images/enabled")
    public ApiResponse<List<Carousel>> getEnabledCarousels() {
        try {
            List<Carousel> carousels = carouselService.getEnabledCarousels();
            return ApiResponse.success(carousels);
        } catch (Exception e) {
            return ApiResponse.error("获取轮播图失败: " + e.getMessage());
        }
    }

    /**
     * 根据ID获取轮播图
     */
    @GetMapping("/images/{id}")
    public ApiResponse<Carousel> getCarouselById(@PathVariable String id) {
        try {
            Carousel carousel = carouselService.getCarouselById(id);
            if (carousel == null) {
                return ApiResponse.notFound("轮播图不存在");
            }
            return ApiResponse.success(carousel);
        } catch (Exception e) {
            return ApiResponse.error("获取轮播图详情失败: " + e.getMessage());
        }
    }

    /**
     * 创建轮播图
     */
    @PostMapping("/images")
    public ApiResponse<Carousel> createCarousel(@Valid @RequestBody Carousel carousel) {
        try {
            Carousel createdCarousel = carouselService.createCarousel(carousel);
            return ApiResponse.success("创建轮播图成功", createdCarousel);
        } catch (Exception e) {
            return ApiResponse.error("创建轮播图失败: " + e.getMessage());
        }
    }

    /**
     * 更新轮播图
     */
    @PutMapping("/images/{id}")
    public ApiResponse<Carousel> updateCarousel(@PathVariable String id, @Valid @RequestBody Carousel carousel) {
        try {
            carousel.setId(id);
            Carousel updatedCarousel = carouselService.updateCarousel(carousel);
            return ApiResponse.success("更新轮播图成功", updatedCarousel);
        } catch (Exception e) {
            return ApiResponse.error("更新轮播图失败: " + e.getMessage());
        }
    }

    /**
     * 删除轮播图
     */
    @DeleteMapping("/images/{id}")
    public ApiResponse<Void> deleteCarousel(@PathVariable String id) {
        try {
            carouselService.deleteCarousel(id);
            return ApiResponse.success("删除轮播图成功", null);
        } catch (Exception e) {
            return ApiResponse.error("删除轮播图失败: " + e.getMessage());
        }
    }

    /**
     * 切换轮播图状态
     */
    @PostMapping("/images/{id}/toggle")
    public ApiResponse<Void> toggleCarouselStatus(@PathVariable String id) {
        try {
            carouselService.toggleCarouselStatus(id);
            return ApiResponse.success("状态切换成功", null);
        } catch (Exception e) {
            return ApiResponse.error("状态切换失败: " + e.getMessage());
        }
    }

    /**
     * 更新排序权重
     */
    @PutMapping("/images/{id}/sort")
    public ApiResponse<Void> updateSortOrder(@PathVariable String id, @RequestParam Integer sortOrder) {
        try {
            carouselService.updateSortOrder(id, sortOrder);
            return ApiResponse.success("排序更新成功", null);
        } catch (Exception e) {
            return ApiResponse.error("排序更新失败: " + e.getMessage());
        }
    }
}