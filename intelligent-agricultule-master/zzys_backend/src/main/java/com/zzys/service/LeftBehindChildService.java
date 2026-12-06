package com.zzys.service;

import com.zzys.entity.LeftBehindChild;
import java.util.List;
import java.util.Map;

/**
 * 留守儿童信息管理服务接口
 */
public interface LeftBehindChildService {

    /**
     * 分页查询留守儿童列表
     */
    Map<String, Object> getLeftBehindChildPage(int page, int pageSize, Map<String, Object> params);

    /**
     * 根据ID获取留守儿童详情
     */
    LeftBehindChild getLeftBehindChildById(Long id);

    /**
     * 创建留守儿童
     */
    boolean createLeftBehindChild(LeftBehindChild leftBehindChild);

    /**
     * 更新留守儿童信息
     */
    boolean updateLeftBehindChild(LeftBehindChild leftBehindChild);

    /**
     * 删除留守儿童
     */
    boolean deleteLeftBehindChild(Long id);

    /**
     * 批量删除留守儿童
     */
    boolean batchDeleteLeftBehindChild(List<Long> ids);

    /**
     * 获取留守儿童统计信息
     */
    Map<String, Object> getLeftBehindChildStatistics(Long villageId);

    /**
     * 获取年龄分布统计
     */
    List<Map<String, Object>> getAgeDistribution(Long villageId);

    /**
     * 获取年级分布统计
     */
    List<Map<String, Object>> getGradeDistribution(Long villageId);
}
