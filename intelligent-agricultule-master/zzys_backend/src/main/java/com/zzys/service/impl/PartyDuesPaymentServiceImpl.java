package com.zzys.service.impl;

import com.zzys.entity.PartyDuesPayment;
import com.zzys.entity.HouseholdRegistration;
import com.zzys.repository.PartyDuesPaymentMapper;
import com.zzys.repository.HouseholdRegistrationMapper;
import com.zzys.service.PartyDuesPaymentService;
import com.zzys.utils.GetCurrentUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class PartyDuesPaymentServiceImpl implements PartyDuesPaymentService {

    @Autowired
    private PartyDuesPaymentMapper duesPaymentMapper;

    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;
    
    @Autowired
    private HouseholdRegistrationMapper householdRegistrationMapper;

    @Override
    public Map<String, Object> getDuesPaymentPage(int page, int pageSize, Map<String, Object> params) {
        int offset = (page - 1) * pageSize;
        List<PartyDuesPayment> records = duesPaymentMapper.selectDuesPaymentList(params, offset, pageSize);
        int total = duesPaymentMapper.countDuesPayments(params);

        Map<String, Object> result = new HashMap<>();
        result.put("list", records);
        result.put("total", total);
        result.put("current", page);
        result.put("size", pageSize);
        result.put("pages", (total + pageSize - 1) / pageSize);

        return result;
    }

    @Override
    public PartyDuesPayment getDuesPaymentById(Long id) {
        return duesPaymentMapper.selectDuesPaymentById(id);
    }

    @Override
    public List<PartyDuesPayment> getDuesPaymentsByMemberId(Long memberId) {
        return duesPaymentMapper.selectDuesPaymentsByMemberId(memberId);
    }

    @Override
    public boolean createDuesPayment(PartyDuesPayment payment) {
        try {
            // 验证身份证号是否在户籍管理表中存在
            if (payment.getIdCard() != null && !payment.getIdCard().trim().isEmpty()) {
                HouseholdRegistration household = householdRegistrationMapper.selectByIdCard(payment.getIdCard());
                if (household == null) {
                    throw new IllegalArgumentException("身份证号不存在于人口管理中，请先录入人口信息。");
                }
            }
            
            payment.setCreateTime(LocalDateTime.now());
            payment.setUpdateTime(LocalDateTime.now());
            payment.setCreateBy(getCurrentUserUtils.getCurrentUser().getUsername());
            payment.setUpdateBy(getCurrentUserUtils.getCurrentUser().getUsername());
            payment.setDeleted(0);

            // 如果没有设置缴费期间文本，自动生成
            if (payment.getPeriod() == null || payment.getPeriod().isEmpty()) {
                payment.setPeriod(generatePeriodText(payment.getStartPeriod(), payment.getEndPeriod()));
            }

            int result = duesPaymentMapper.insertDuesPayment(payment);
            return result > 0;
        } catch (Exception e) {
            System.err.println("创建缴费记录失败: " + e.getMessage());
            e.printStackTrace();
            throw e; // 重新抛出异常以便Controller层处理
        }
    }

    @Override
    public boolean updateDuesPayment(PartyDuesPayment payment) {
        try {
            payment.setUpdateTime(LocalDateTime.now());
            payment.setUpdateBy(getCurrentUserUtils.getCurrentUser().getUsername());

            // 如果没有设置缴费期间文本，自动生成
            if (payment.getPeriod() == null || payment.getPeriod().isEmpty()) {
                payment.setPeriod(generatePeriodText(payment.getStartPeriod(), payment.getEndPeriod()));
            }

            int result = duesPaymentMapper.updateDuesPayment(payment);
            return result > 0;
        } catch (Exception e) {
            System.err.println("更新缴费记录失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteDuesPayment(Long id) {
        try {
            int result = duesPaymentMapper.deleteDuesPayment(id);
            return result > 0;
        } catch (Exception e) {
            System.err.println("删除缴费记录失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Map<String, Object> getDuesPaymentStatistics() {
        try {
            Map<String, Object> stats = duesPaymentMapper.getDuesPaymentStatistics();
            
            // 获取党员缴费状态统计
            Map<String, Object> statusStats = duesPaymentMapper.getMemberDuesStatusStatistics();
            
            // 合并统计结果
            if (statusStats != null) {
                stats.putAll(statusStats);
            }
            
            // 计算缴纳率
            long allPartyMembers = stats.get("allPartyMembers") != null ? 
                ((Number) stats.get("allPartyMembers")).longValue() : 0;
            long paidMembers = statusStats != null && statusStats.get("paidMembers") != null ? 
                ((Number) statusStats.get("paidMembers")).longValue() : 0;
            
            if (allPartyMembers > 0) {
                double paymentRate = Math.round((paidMembers * 100.0 / allPartyMembers) * 10) / 10.0;
                stats.put("paymentRate", paymentRate);
            } else {
                stats.put("paymentRate", 0.0);
            }
            
            // 确保有默认值
            if (!stats.containsKey("paidMembers")) {
                stats.put("paidMembers", 0);
            }
            if (!stats.containsKey("unpaidMembers")) {
                stats.put("unpaidMembers", 0);
            }
            if (!stats.containsKey("overdueMembers")) {
                stats.put("overdueMembers", 0);
            }
            
            return stats;
        } catch (Exception e) {
            System.err.println("获取统计信息失败: " + e.getMessage());
            e.printStackTrace();
            return new HashMap<>();
        }
    }
    
    @Override
    public Map<String, Object> getMemberDuesStatusStatistics() {
        try {
            return duesPaymentMapper.getMemberDuesStatusStatistics();
        } catch (Exception e) {
            System.err.println("获取党员缴费状态统计失败: " + e.getMessage());
            e.printStackTrace();
            return new HashMap<>();
        }
    }

    @Override
    public List<Map<String, Object>> getMonthlyPaymentTrend(int year) {
        try {
            return duesPaymentMapper.getMonthlyPaymentTrend(year);
        } catch (Exception e) {
            System.err.println("获取月度趋势失败: " + e.getMessage());
            e.printStackTrace();
            return java.util.Collections.emptyList();
        }
    }

    /**
     * 生成缴费期间文本
     */
    private String generatePeriodText(String startPeriod, String endPeriod) {
        try {
            // startPeriod格式：YYYY-MM
            String[] startParts = startPeriod.split("-");
            int startYear = Integer.parseInt(startParts[0]);
            int startMonth = Integer.parseInt(startParts[1]);
            LocalDate startDate = LocalDate.of(startYear, startMonth, 1);

            // endPeriod格式：YYYY-MM
            String[] endParts = endPeriod.split("-");
            int endYear = Integer.parseInt(endParts[0]);
            int endMonth = Integer.parseInt(endParts[1]);
            LocalDate endDate = LocalDate.of(endYear, endMonth, 1).withDayOfMonth(
                    LocalDate.of(endYear, endMonth, 1).lengthOfMonth()
            );

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            return startDate.format(formatter) + " 至 " + endDate.format(formatter);
        } catch (Exception e) {
            return startPeriod + " 至 " + endPeriod;
        }
    }
}

