package com.zzys.service;

import java.util.Map;

/**
 * 取暖费缴费管理服务接口
 */
public interface HeatingFeeBillService {

    /**
     * 分页查询取暖费缴费列表
     */
    Map<String, Object> getHeatingFeeBillPage(int page, int pageSize, Map<String, Object> params);

    /**
     * 根据ID获取取暖费缴费详情
     */
    Map<String, Object> getHeatingFeeBillById(Long id);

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
    boolean deleteHeatingFeeBill(Long id);

    /**
     * 获取缴费统计信息
     */
    Map<String, Object> getPaymentStatistics(Integer billYear);
}

