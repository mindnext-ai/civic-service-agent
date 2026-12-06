package com.zzys.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zzys.entity.Carousel;
import com.zzys.entity.Carousel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
 * 轮播图Mapper接口
 *
 * @author zzys
 * @since 2025-01-XX
 */
@Mapper
public interface CarouselMapper extends BaseMapper<Carousel> {

    /**
     * 获取启用的轮播图列表（按排序权重排序）
     */
    @Select("SELECT * FROM sys_carousel WHERE status = 1 AND deleted = 0 ORDER BY sort_order ASC, create_time DESC")
    List<Carousel> selectEnabledCarousels();

    /**
     * 获取所有轮播图列表（按排序权重排序）
     */
    @Select("SELECT * FROM sys_carousel WHERE deleted = 0 ORDER BY sort_order ASC, create_time DESC")
    List<Carousel> selectAllCarousels();
}