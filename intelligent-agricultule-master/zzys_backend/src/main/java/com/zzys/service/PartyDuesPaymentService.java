package com.zzys.service;

import com.zzys.entity.PartyDuesPayment;
import java.util.Map;

/**
 * 党费缴纳管理服务接口
 */
public interface PartyDuesPaymentService {

    /**
     * 分页查询缴费记录列表
     */
    Map<String, Object> getDuesPaymentPage(int page, int pageSize, Map<String, Object> params);

    /**
     * 根据ID获取缴费记录详情
     */
    PartyDuesPayment getDuesPaymentById(Long id);

    /**
     * 根据党员ID获取缴费记录列表
     */
    java.util.List<PartyDuesPayment> getDuesPaymentsByMemberId(Long memberId);

    /**
     * 创建缴费记录
     */
    boolean createDuesPayment(PartyDuesPayment payment);

    /**
     * 更新缴费记录
     */
    boolean updateDuesPayment(PartyDuesPayment payment);

    /**
     * 删除缴费记录
     */
    boolean deleteDuesPayment(Long id);

    /**
     * 获取统计信息
     */
    Map<String, Object> getDuesPaymentStatistics();
    
    /**
     * 获取党员缴费状态统计
     */
    Map<String, Object> getMemberDuesStatusStatistics();

    /**
     * 获取月度缴费趋势
     */
    java.util.List<Map<String, Object>> getMonthlyPaymentTrend(int year);
}

