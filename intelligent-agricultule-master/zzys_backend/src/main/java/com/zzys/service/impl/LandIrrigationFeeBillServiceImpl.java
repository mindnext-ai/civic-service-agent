package com.zzys.service.impl;

import com.zzys.entity.LandIrrigationFeeBill;
import com.zzys.repository.LandIrrigationFeeBillMapper;
import com.zzys.service.LandIrrigationFeeBillService;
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
public class LandIrrigationFeeBillServiceImpl implements LandIrrigationFeeBillService {

    @Autowired
    private LandIrrigationFeeBillMapper landIrrigationFeeBillMapper;
    
    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;

    @Override
    public Map<String, Object> getLandIrrigationFeeBillPage(int page, int pageSize, Map<String, Object> params) {
        System.out.println("=== 开始查询灌溉土地缴费数据 ===");
        System.out.println("分页参数: page=" + page + ", pageSize=" + pageSize);
        System.out.println("查询参数: " + params);

        // 计算偏移量
        int offset = (page - 1) * pageSize;

        // 查询数据
        List<Map<String, Object>> records = landIrrigationFeeBillMapper.selectLandIrrigationFeeBillList(params, offset, pageSize);
        int total = landIrrigationFeeBillMapper.countLandIrrigationFeeBill(params);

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
    public Map<String, Object> getLandIrrigationFeeBillById(Long id) {
        System.out.println("=== 查询灌溉土地缴费详情 ===");
        System.out.println("账单ID: " + id);
        
        Map<String, Object> bill = landIrrigationFeeBillMapper.selectLandIrrigationFeeBillById(id);
        System.out.println("查询结果: " + bill);
        
        return bill;
    }

    @Override
    public boolean generateBills(Integer billYear, Long villageId) {
        System.out.println("=== 批量生成灌溉土地缴费账单 ===");
        System.out.println("账单年份: " + billYear + ", 村庄ID: " + villageId);

        try {
            // 获取指定村庄的活跃家庭（有灌溉面积的）
            List<Map<String, Object>> activeFamilies = landIrrigationFeeBillMapper.selectActiveFamilies(villageId);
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
            
            List<LandIrrigationFeeBill> billsToInsert = new java.util.ArrayList<>();

            // 为每个家庭生成账单
            for (Map<String, Object> family : activeFamilies) {
                Long familyId = ((Number) family.get("id")).longValue();
                
                // 检查是否已存在该家庭该年份的账单
                int existingCount = landIrrigationFeeBillMapper.countByFamilyAndYear(familyId, billYear);
                
                if (existingCount == 0) {
                    // 创建新账单
                    LandIrrigationFeeBill bill = new LandIrrigationFeeBill();
                    bill.setFamilyId(familyId);
                    bill.setBillYear(billYear);
                    bill.setPaymentStatus("未缴费");
                    bill.setCreateBy(currentUser);
                    bill.setVillageId(villageId); // 设置村庄ID
                    
                    billsToInsert.add(bill);
                }
            }

            if (billsToInsert.isEmpty()) {
                System.out.println("所有家庭都已存在该年份的账单，或没有符合条件的家庭");
                return true;
            }

            // 批量插入账单
            int result = landIrrigationFeeBillMapper.batchInsertLandIrrigationFeeBill(billsToInsert);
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

            int result = landIrrigationFeeBillMapper.updateLandIrrigationFeeBill(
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
    public boolean deleteLandIrrigationFeeBill(Long id) {
        System.out.println("=== 删除缴费记录 ===");
        System.out.println("账单ID: " + id);

        try {
            int result = landIrrigationFeeBillMapper.deleteLandIrrigationFeeBill(id);
            System.out.println("删除结果: " + (result > 0 ? "成功" : "失败"));
            return result > 0;
        } catch (Exception e) {
            System.err.println("删除缴费记录失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Map<String, Object> getPaymentStatistics(Integer billYear) {
        System.out.println("=== 获取缴费统计信息 ===");
        System.out.println("账单年份: " + billYear);

        try {
            Map<String, Object> params = new HashMap<>();
            params.put("billYear", billYear);
            
            // 使用Mapper中的统计查询方法
            Map<String, Object> stats = landIrrigationFeeBillMapper.getPaymentStatistics(params);
            
            if (stats == null || stats.isEmpty()) {
                stats = new HashMap<>();
                stats.put("totalHouseholds", 0);
                stats.put("paidHouseholds", 0);
            }
            
            // 计算缴费率
            int totalHouseholds = ((Number) stats.getOrDefault("totalHouseholds", 0)).intValue();
            int paidHouseholds = ((Number) stats.getOrDefault("paidHouseholds", 0)).intValue();
            double paymentRate = totalHouseholds > 0 ? Math.round((paidHouseholds * 100.0 / totalHouseholds) * 100) / 100.0 : 0;
            
            stats.put("paymentRate", paymentRate);
            stats.put("unpaidHouseholds", totalHouseholds - paidHouseholds);
            
            System.out.println("统计结果: " + stats);
            return stats;
        } catch (Exception e) {
            System.err.println("获取统计信息失败: " + e.getMessage());
            e.printStackTrace();
            return new HashMap<>();
        }
    }
}

