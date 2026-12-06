package com.zzys.service;

import com.zzys.entity.Veteran;
import java.util.List;
import java.util.Map;

/**
 * 退役军人信息管理服务接口
 */
public interface VeteranService {

    /**
     * 分页查询退役军人列表
     */
    Map<String, Object> getVeteranPage(int page, int pageSize, Map<String, Object> params);

    /**
     * 根据ID获取退役军人详情
     */
    Veteran getVeteranById(Long id);

    /**
     * 创建退役军人
     */
    boolean createVeteran(Veteran veteran);

    /**
     * 更新退役军人信息
     */
    boolean updateVeteran(Veteran veteran);

    /**
     * 删除退役军人
     */
    boolean deleteVeteran(Long id);

    /**
     * 批量删除退役军人
     */
    boolean batchDeleteVeteran(List<Long> ids);

    /**
     * 获取退役军人统计信息
     */
    Map<String, Object> getVeteranStatistics(Long villageId);

    /**
     * 获取服役类型分布统计
     */
    List<Map<String, Object>> getServiceTypeDistribution(Long villageId);

    /**
     * 获取年龄分布统计
     */
    List<Map<String, Object>> getAgeDistribution(Long villageId);
}

