package com.zzys.service.impl;

import com.zzys.entity.WaterFeeBill;
import com.zzys.repository.WaterFeeBillMapper;
import com.zzys.service.WaterFeeBillService;
import com.zzys.utils.GetCurrentUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class WaterFeeBillServiceImpl implements WaterFeeBillService {

    @Autowired
    private WaterFeeBillMapper waterFeeBillMapper;
    
    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;

    @Override
    public Map<String, Object> getWaterFeeBillPage(int page, int pageSize, Map<String, Object> params) {
        System.out.println("=== 开始查询水费缴费数据 ===");
        System.out.println("分页参数: page=" + page + ", pageSize=" + pageSize);
        System.out.println("查询参数: " + params);

        // 计算偏移量
        int offset = (page - 1) * pageSize;

        // 查询数据
        List<Map<String, Object>> records = waterFeeBillMapper.selectWaterFeeBillList(params, offset, pageSize);
        int total = waterFeeBillMapper.countWaterFeeBill(params);

        System.out.println("=== 查询结果 ===");
        System.out.println("总记录数: " + total);
        System.out.println("当前页记录数: " + records.size());

        // 构建分页结果
        Map<String, Object> result = new HashMap<>();
        result.put("list", records);
        result.put("total", total);
        result.put("current", page);
        result.put("size", pageSize);
        result.put("pages", (total + pageSize - 1) / pageSize);

        return result;
    }

    @Override
    public Map<String, Object> getWaterFeeBillById(Long id) {
        System.out.println("=== 查询水费缴费详情 ===");
        System.out.println("账单ID: " + id);
        
        Map<String, Object> bill = waterFeeBillMapper.selectWaterFeeBillById(id);
        System.out.println("查询结果: " + bill);
        
        return bill;
    }

    @Override
    public boolean generateBills(Integer billYear, Integer billMonth, Long villageId) {
        System.out.println("=== 批量生成缴费账单 ===");
        System.out.println("账单年份: " + billYear + ", 账单月份: " + billMonth + ", 村庄ID: " + villageId);

        try {
            // 获取指定村庄的活跃家庭
            List<Map<String, Object>> activeFamilies = waterFeeBillMapper.selectActiveFamilies(villageId);
            System.out.println("活跃家庭数量: " + activeFamilies.size());

            if (activeFamilies.isEmpty()) {
                System.out.println("没有活跃家庭，无需生成账单");
                return false;
            }

            String currentUser = "system";
            try {
                currentUser = getCurrentUserUtils.getCurrentUser().getUsername();
            } catch (Exception e) {
                System.out.println("获取当前用户失败，使用默认用户: system");
            }
            
            List<WaterFeeBill> billsToInsert = new java.util.ArrayList<>();

            // 为每个家庭生成账单
            for (Map<String, Object> family : activeFamilies) {
                Long familyId = ((Number) family.get("id")).longValue();
                
                // 检查是否已存在该家庭该月份的账单
                int existingCount = waterFeeBillMapper.countByFamilyAndPeriod(familyId, billYear, billMonth);
                
                if (existingCount == 0) {
                    // 创建新账单
                    WaterFeeBill bill = new WaterFeeBill();
                    bill.setFamilyId(familyId);
                    bill.setBillYear(billYear);
                    bill.setBillMonth(billMonth);
                    bill.setPaymentStatus("未缴费");
                    bill.setCreateBy(currentUser);
                    bill.setVillageId(villageId); // 设置村庄ID
                    
                    billsToInsert.add(bill);
                }
            }

            if (billsToInsert.isEmpty()) {
                System.out.println("所有家庭都已存在该月份的账单");
                return true;
            }

            // 批量插入账单
            int result = waterFeeBillMapper.batchInsertWaterFeeBill(billsToInsert);
            System.out.println("批量生成结果: 成功生成 " + result + " 条账单");
            
            return result > 0;
        } catch (Exception e) {
            System.err.println("批量生成缴费账单失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updatePaymentStatus(Long id, String paymentStatus, String paymentDate, String remarks) {
        System.out.println("=== 更新缴费状态 ===");
        System.out.println("账单ID: " + id);
        System.out.println("缴费状态: " + paymentStatus);
        System.out.println("缴费日期: " + paymentDate);

        try {
            String currentUser = "system";
            try {
                currentUser = getCurrentUserUtils.getCurrentUser().getUsername();
            } catch (Exception e) {
                System.out.println("获取当前用户失败，使用默认用户: system");
            }
            
            // 转换日期字符串为LocalDate
            LocalDate paymentDateObj = null;
            if (paymentDate != null && !paymentDate.isEmpty()) {
                paymentDateObj = LocalDate.parse(paymentDate);
            }

            int result = waterFeeBillMapper.updateWaterFeeBill(
                id, 
                paymentStatus, 
                paymentDateObj, 
                remarks, 
                currentUser
            );
            
            System.out.println("更新结果: " + (result > 0 ? "成功" : "失败"));
            return result > 0;
        } catch (Exception e) {
            System.err.println("更新缴费状态失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteWaterFeeBill(Long id) {
        System.out.println("=== 删除缴费记录 ===");
        System.out.println("账单ID: " + id);

        try {
            int result = waterFeeBillMapper.deleteWaterFeeBill(id);
            System.out.println("删除结果: " + (result > 0 ? "成功" : "失败"));
            return result > 0;
        } catch (Exception e) {
            System.err.println("删除缴费记录失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Map<String, Object> getPaymentStatistics(Integer billYear, Integer billMonth) {
        System.out.println("=== 获取缴费统计信息 ===");
        System.out.println("账单年份: " + billYear + ", 账单月份: " + billMonth);

        try {
            Map<String, Object> params = new HashMap<>();
            params.put("billYear", billYear);
            params.put("billMonth", billMonth);
            
            int total = waterFeeBillMapper.countWaterFeeBill(params);
            
            params.put("paymentStatus", "已缴费");
            int paidCount = waterFeeBillMapper.countWaterFeeBill(params);
            
            Map<String, Object> statistics = new HashMap<>();
            statistics.put("totalCount", total);
            statistics.put("paidCount", paidCount);
            statistics.put("unpaidCount", total - paidCount);
            statistics.put("paymentRate", total > 0 ? Math.round((paidCount * 100.0 / total) * 100) / 100.0 : 0);
            
            System.out.println("统计结果: " + statistics);
            return statistics;
        } catch (Exception e) {
            System.err.println("获取统计信息失败: " + e.getMessage());
            e.printStackTrace();
            return new HashMap<>();
        }
    }
}

