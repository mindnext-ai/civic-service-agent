package com.zzys.service;

import java.util.Map;

/**
 * 灌溉土地缴费管理服务接口
 */
public interface LandIrrigationFeeBillService {

    /**
     * 分页查询灌溉土地缴费列表
     */
    Map<String, Object> getLandIrrigationFeeBillPage(int page, int pageSize, Map<String, Object> params);

    /**
     * 根据ID获取灌溉土地缴费详情
     */
    Map<String, Object> getLandIrrigationFeeBillById(Long id);

    /**
     * 批量生成缴费账单（征缴费用）
     */
    boolean generateBills(Integer billYear, Long villageId);

    /**
     * 更新缴费状态
     */
    boolean updatePaymentStatus(Long id, String paymentStatus, String paymentDate, String remarks);

    /**
     * 删除缴费记录
     */
    boolean deleteLandIrrigationFeeBill(Long id);

    /**
     * 获取缴费统计信息
     */
    Map<String, Object> getPaymentStatistics(Integer billYear);
}

