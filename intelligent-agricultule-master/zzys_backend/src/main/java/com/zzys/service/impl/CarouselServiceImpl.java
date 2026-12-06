package com.zzys.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.zzys.entity.Carousel;
import com.zzys.repository.CarouselMapper;
import com.zzys.service.CarouselService;
import com.zzys.utils.GetCurrentUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 轮播图服务实现类
 *
 * @author zzys
 * @since 2025-01-XX
 */
@Service
@Transactional
public class CarouselServiceImpl implements CarouselService {

    @Autowired
    private CarouselMapper carouselMapper;
    @Autowired
    private GetCurrentUserUtils getCurrentUser;

    @Override
    public List<Carousel> getAllCarousels() {
        return carouselMapper.selectAllCarousels();
    }

    @Override
    public List<Carousel> getEnabledCarousels() {
        return carouselMapper.selectEnabledCarousels();
    }

    @Override
    public Carousel getCarouselById(String id) {
        return carouselMapper.selectById(id);
    }

    @Override
    public Carousel createCarousel(Carousel carousel) {
        // 设置默认排序权重
        if (carousel.getSortOrder() == null) {
            carousel.setSortOrder(0);
        }

        // 设置默认状态
        if (carousel.getStatus() == null) {
            carousel.setStatus(1);
        }
        carousel.setCreateTime(LocalDateTime.now());
        carousel.setUpdateTime(LocalDateTime.now());
        carousel.setUpdateBy(getCurrentUser.getCurrentUser().getId());
        carousel.setCreateBy(getCurrentUser.getCurrentUser().getId());
        carouselMapper.insert(carousel);
        return carousel;
    }

    @Override
    public Carousel updateCarousel(Carousel carousel) {
        carousel.setUpdateTime(LocalDateTime.now());
        carousel.setUpdateBy(getCurrentUser.getCurrentUser().getId());
        carouselMapper.updateById(carousel);
        return carousel;
    }

    @Override
    public void deleteCarousel(String id) {
        carouselMapper.deleteById(id,false);
    }

    @Override
    public void toggleCarouselStatus(String id) {
        Carousel carousel = carouselMapper.selectById(id);
        if (carousel != null) {
            Integer newStatus = carousel.getStatus() == 1 ? 0 : 1;
            LambdaUpdateWrapper<Carousel> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(Carousel::getId, id)
                    .set(Carousel::getStatus, newStatus);
            carouselMapper.update(null, updateWrapper);
        }
    }

    @Override
    public void updateSortOrder(String id, Integer sortOrder) {
        LambdaUpdateWrapper<Carousel> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(Carousel::getId, id)
                .set(Carousel::getSortOrder, sortOrder);
        carouselMapper.update(null, updateWrapper);
    }
}