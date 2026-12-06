package com.zzys.service.impl;

import com.zzys.entity.Farmer;
import com.zzys.entity.HouseholdRegistration;
import com.zzys.repository.FarmerMapper;
import com.zzys.repository.HouseholdRegistrationMapper;
import com.zzys.service.FarmerService;
import com.zzys.utils.GetCurrentUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class FarmerServiceImpl implements FarmerService {

    @Autowired
    private FarmerMapper farmerMapper;
    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;
    @Autowired
    private HouseholdRegistrationMapper householdRegistrationMapper;

    @Override
    public Map<String, Object> getFarmerPage(int page, int pageSize, Map<String, Object> params) {
        System.out.println("=== 开始查询农民数据 ===");
        System.out.println("分页参数: page=" + page + ", pageSize=" + pageSize);
        System.out.println("查询参数: " + params);

        // 计算偏移量
        int offset = (page - 1) * pageSize;

        // 查询数据
        List<Farmer> records = farmerMapper.selectFarmerPage(offset, pageSize, params);
        long total = farmerMapper.countFarmers(params);

        System.out.println("=== 查询结果 ===");
        System.out.println("总记录数: " + total);
        System.out.println("当前页记录数: " + records.size());

        // 构建分页结果
        Map<String, Object> result = new HashMap<>();
        result.put("records", records);
        result.put("total", total);
        result.put("current", page);
        result.put("size", pageSize);
        result.put("pages", (total + pageSize - 1) / pageSize);

        return result;
    }

    @Override
    public Farmer getFarmerById(Long id) {
        return farmerMapper.selectById(id);
    }

    @Override
    public boolean createFarmer(Farmer farmer) {
        // 验证身份证号是否在户籍管理表中存在
        if (farmer.getIdCard() != null && !farmer.getIdCard().trim().isEmpty()) {
            HouseholdRegistration household = householdRegistrationMapper.selectByIdCard(farmer.getIdCard());
            if (household == null) {
                throw new RuntimeException("该身份证号在人口管理表中不存在，请先添加人口信息");
            }
        }
        
        farmer.setCreatedTime(LocalDateTime.now());
        farmer.setUpdatedTime(LocalDateTime.now());
        farmer.setCreatedBy(getCurrentUserUtils.getCurrentUser().getRealName());
        farmer.setUpdatedBy(getCurrentUserUtils.getCurrentUser().getRealName());
        farmer.setIsDeleted(0);
        farmer.setVersion(1);
        return farmerMapper.insert(farmer) > 0;
    }

    @Override
    public boolean updateFarmer(Farmer farmer) {
        farmer.setUpdatedTime(LocalDateTime.now());
        return farmerMapper.updateById(farmer) > 0;
    }

    @Override
    public boolean deleteFarmer(Long id) {
        return farmerMapper.deleteById(id) > 0;
    }

    @Override
    public boolean batchDeleteFarmers(List<Long> ids) {
        return farmerMapper.batchDeleteByIds(ids) > 0;
    }

    @Override
    public boolean updateFarmerStatus(Long id, Integer status) {
        return farmerMapper.updateFarmerStatus(id, status) > 0;
    }

    @Override
    public List<Farmer> searchFarmers(String keyword, Integer status) {
        return farmerMapper.searchFarmers(keyword, status);
    }

    @Override
    public Map<String, Object> getFarmerStatistics(Long villageId) {
        Map<String, Object> statistics = farmerMapper.getFarmerStatistics(villageId);

        // 处理 averageAge（如果不是整数）
        if (statistics.containsKey("averageAge") && statistics.get("averageAge") != null) {
            Object avgAge = statistics.get("averageAge");
            if (avgAge instanceof Double) {
                statistics.put("averageAge", Math.round((Double) avgAge));
            } else if (avgAge instanceof BigDecimal) {
                statistics.put("averageAge", ((BigDecimal) avgAge).intValue());
            }
        }
        // 获取职业角色分布
        List<Map<String, Object>> jobRoleStats = farmerMapper.getJobRoleStatistics(villageId);
        Map<String, Long> jobRoleCount = new HashMap<>();
        if (jobRoleStats != null) {
            for (Map<String, Object> stat : jobRoleStats) {
                String role = (String) stat.get("role");
                Long count = ((Number) stat.get("count")).longValue();
                jobRoleCount.put(role, count);
            }
        }

        statistics.put("jobRoleCount", jobRoleCount);
        // 如果没有职业角色分布统计，返回空Map
        if (!statistics.containsKey("jobRoleCount")) {
            statistics.put("jobRoleCount", new HashMap<>());
        }

        return statistics;
    }

    @Override
    public Map<String, Object> getFarmerOverview(Long villageId) {
        return farmerMapper.getFarmerOverview(villageId);
    }

    @Override
    public Map<String, Object> getFarmerFamily(Long farmerId) {
        return Map.of();
    }

    @Override
    public List<Map<String, Object>> getFarmerFields(Long farmerId) {
        return List.of();
    }

    @Override
    public Map<String, Object> getFarmerCooperative(Long farmerId) {
        return Map.of();
    }
}