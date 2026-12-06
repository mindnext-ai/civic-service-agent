package com.zzys.service;

import com.zzys.entity.Elderly;
import java.util.List;
import java.util.Map;

/**
 * 孤寡老人信息管理服务接口
 */
public interface ElderlyService {

    /**
     * 分页查询孤寡老人列表
     */
    Map<String, Object> getElderlyPage(int page, int pageSize, Map<String, Object> params);

    /**
     * 根据ID获取孤寡老人详情
     */
    Elderly getElderlyById(Long id);

    /**
     * 创建孤寡老人
     */
    boolean createElderly(Elderly elderly);

    /**
     * 更新孤寡老人信息
     */
    boolean updateElderly(Elderly elderly);

    /**
     * 删除孤寡老人
     */
    boolean deleteElderly(Long id);

    /**
     * 批量删除孤寡老人
     */
    boolean batchDeleteElderly(List<Long> ids);

    /**
     * 获取孤寡老人统计信息
     */
    Map<String, Object> getElderlyStatistics(Long villageId);

    /**
     * 获取年龄分布统计
     */
    List<Map<String, Object>> getAgeDistribution(Long villageId);

    /**
     * 获取自理能力分布统计
     */
    List<Map<String, Object>> getSelfCareDistribution(Long villageId);
}
