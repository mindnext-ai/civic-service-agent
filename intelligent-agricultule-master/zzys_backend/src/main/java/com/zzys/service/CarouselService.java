package com.zzys.service;

import com.zzys.entity.Carousel;
import java.util.List;

/**
 * 轮播图服务接口
 *
 * @author zzys
 * @since 2025-01-XX
 */
public interface CarouselService {

    /**
     * 获取所有轮播图
     */
    List<Carousel> getAllCarousels();

    /**
     * 获取启用的轮播图
     */
    List<Carousel> getEnabledCarousels();

    /**
     * 根据ID获取轮播图
     */
    Carousel getCarouselById(String id);

    /**
     * 创建轮播图
     */
    Carousel createCarousel(Carousel carousel);

    /**
     * 更新轮播图
     */
    Carousel updateCarousel(Carousel carousel);

    /**
     * 删除轮播图
     */
    void deleteCarousel(String id);

    /**
     * 启用/禁用轮播图
     */
    void toggleCarouselStatus(String id);

    /**
     * 更新排序权重
     */
    void updateSortOrder(String id, Integer sortOrder);
}