package com.zzys.service;

import java.util.Map;

/**
 * 承包土地缴费管理服务接口
 */
public interface LandContractFeeBillService {

    /**
     * 分页查询承包土地缴费列表
     */
    Map<String, Object> getLandContractFeeBillPage(int page, int pageSize, Map<String, Object> params);

    /**
     * 根据ID获取承包土地缴费详情
     */
    Map<String, Object> getLandContractFeeBillById(Long id);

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
    boolean deleteLandContractFeeBill(Long id);

    /**
     * 获取缴费统计信息
     */
    Map<String, Object> getPaymentStatistics(Integer billYear);
}

