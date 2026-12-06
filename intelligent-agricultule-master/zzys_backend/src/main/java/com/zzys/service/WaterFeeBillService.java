package com.zzys.service;

import java.util.Map;

/**
 * 水费缴费管理服务接口
 */
public interface WaterFeeBillService {

    /**
     * 分页查询水费缴费列表
     */
    Map<String, Object> getWaterFeeBillPage(int page, int pageSize, Map<String, Object> params);

    /**
     * 根据ID获取水费缴费详情
     */
    Map<String, Object> getWaterFeeBillById(Long id);

    /**
     * 批量生成缴费账单（征缴费用）
     */
    boolean generateBills(Integer billYear, Integer billMonth, Long villageId);

    /**
     * 更新缴费状态
     */
    boolean updatePaymentStatus(Long id, String paymentStatus, String paymentDate, String remarks);

    /**
     * 删除缴费记录
     */
    boolean deleteWaterFeeBill(Long id);

    /**
     * 获取缴费统计信息
     */
    Map<String, Object> getPaymentStatistics(Integer billYear, Integer billMonth);
}

