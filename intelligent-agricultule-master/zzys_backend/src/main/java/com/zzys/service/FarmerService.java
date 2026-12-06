package com.zzys.service;

import com.zzys.entity.Farmer;
import java.util.List;
import java.util.Map;

/**
 * 农民信息管理服务接口
 */
public interface FarmerService {

    /**
     * 分页查询农民列表
     */
    Map<String, Object> getFarmerPage(int page, int pageSize, Map<String, Object> params);

    /**
     * 根据ID获取农民详情
     */
    Farmer getFarmerById(Long id);

    /**
     * 搜索农民
     */
    List<Farmer> searchFarmers(String keyword, Integer status);

    /**
     * 创建农民
     */
    boolean createFarmer(Farmer farmer);

    /**
     * 更新农民信息
     */
    boolean updateFarmer(Farmer farmer);

    /**
     * 删除农民
     */
    boolean deleteFarmer(Long id);

    /**
     * 批量删除农民
     */
    boolean batchDeleteFarmers(List<Long> ids);

    /**
     * 更新农民状态
     */
    boolean updateFarmerStatus(Long id, Integer status);

    /**
     * 获取农民统计信息
     */
    Map<String, Object> getFarmerStatistics(Long villageId);

    /**
     * 获取农民总览统计
     */
    Map<String, Object> getFarmerOverview(Long villageId);

    /**
     * 获取农民家庭信息
     */
    Map<String, Object> getFarmerFamily(Long farmerId);

    /**
     * 获取农民农田信息
     */
    List<Map<String, Object>> getFarmerFields(Long farmerId);

    /**
     * 获取农民合作社信息
     */
    Map<String, Object> getFarmerCooperative(Long farmerId);
}