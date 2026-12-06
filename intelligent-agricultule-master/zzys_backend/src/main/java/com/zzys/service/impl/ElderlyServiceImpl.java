package com.zzys.service.impl;

import com.zzys.entity.Elderly;
import com.zzys.entity.HouseholdRegistration;
import com.zzys.repository.ElderlyMapper;
import com.zzys.repository.HouseholdRegistrationMapper;
import com.zzys.service.ElderlyService;
import com.zzys.utils.GetCurrentUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class ElderlyServiceImpl implements ElderlyService {

    @Autowired
    private ElderlyMapper elderlyMapper;
    
    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;
    
    @Autowired
    private HouseholdRegistrationMapper householdRegistrationMapper;

    @Override
    public Map<String, Object> getElderlyPage(int page, int pageSize, Map<String, Object> params) {
        System.out.println("=== 开始查询孤寡老人数据 ===");
        System.out.println("分页参数: page=" + page + ", pageSize=" + pageSize);
        System.out.println("查询参数: " + params);

        // 计算偏移量
        int offset = (page - 1) * pageSize;

        // 查询数据
        List<Elderly> records = elderlyMapper.selectElderlyList(params, offset, pageSize);
        int total = elderlyMapper.countElderly(params);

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
    public Elderly getElderlyById(Long id) {
        System.out.println("=== 查询孤寡老人详情 ===");
        System.out.println("老人ID: " + id);
        
        Elderly elderly = elderlyMapper.selectElderlyById(id);
        System.out.println("查询结果: " + elderly);
        
        return elderly;
    }

    @Override
    public boolean createElderly(Elderly elderly) {
        System.out.println("=== 创建孤寡老人 ===");
        System.out.println("老人信息: " + elderly);

        try {
            // 验证身份证号是否在户籍管理表中存在
            if (elderly.getIdNumber() != null && !elderly.getIdNumber().trim().isEmpty()) {
                HouseholdRegistration household = householdRegistrationMapper.selectByIdCard(elderly.getIdNumber());
                if (household == null) {
                    throw new IllegalArgumentException("身份证号不存在于人口管理中，请先录入人口信息。");
                }
            }
            
            // 设置创建信息
            elderly.setCreateTime(LocalDateTime.now());
            elderly.setUpdateTime(LocalDateTime.now());
            elderly.setCreateBy(getCurrentUserUtils.getCurrentUser().getUsername());
            elderly.setUpdateBy(getCurrentUserUtils.getCurrentUser().getUsername());
            elderly.setDeleted(0);

            int result = elderlyMapper.insertElderly(elderly);
            System.out.println("创建结果: " + (result > 0 ? "成功" : "失败"));
            
            return result > 0;
        } catch (Exception e) {
            System.err.println("创建孤寡老人失败: " + e.getMessage());
            e.printStackTrace();
            throw e; // 重新抛出异常以便Controller层处理
        }
    }

    @Override
    public boolean updateElderly(Elderly elderly) {
        System.out.println("=== 更新孤寡老人 ===");
        System.out.println("老人信息: " + elderly);

        try {
            // 设置更新信息
            elderly.setUpdateTime(LocalDateTime.now());
            elderly.setUpdateBy(getCurrentUserUtils.getCurrentUser().getUsername());

            int result = elderlyMapper.updateElderly(elderly);
            System.out.println("更新结果: " + (result > 0 ? "成功" : "失败"));
            
            return result > 0;
        } catch (Exception e) {
            System.err.println("更新孤寡老人失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteElderly(Long id) {
        System.out.println("=== 删除孤寡老人 ===");
        System.out.println("老人ID: " + id);

        try {
            int result = elderlyMapper.deleteElderly(id);
            System.out.println("删除结果: " + (result > 0 ? "成功" : "失败"));
            
            return result > 0;
        } catch (Exception e) {
            System.err.println("删除孤寡老人失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean batchDeleteElderly(List<Long> ids) {
        System.out.println("=== 批量删除孤寡老人 ===");
        System.out.println("老人ID列表: " + ids);

        try {
            int result = elderlyMapper.batchDeleteElderly(ids);
            System.out.println("批量删除结果: " + (result > 0 ? "成功" : "失败"));
            
            return result > 0;
        } catch (Exception e) {
            System.err.println("批量删除孤寡老人失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Map<String, Object> getElderlyStatistics(Long villageId) {
        System.out.println("=== 获取孤寡老人统计信息 ===");
        
        try {
            Map<String, Object> statistics = elderlyMapper.getElderlyStatistics(villageId);
            System.out.println("统计结果: " + statistics);
            
            return statistics;
        } catch (Exception e) {
            System.err.println("获取统计信息失败: " + e.getMessage());
            e.printStackTrace();
            return new HashMap<>();
        }
    }

    @Override
    public List<Map<String, Object>> getAgeDistribution(Long villageId) {
        System.out.println("=== 获取年龄分布统计 ===");
        
        try {
            List<Map<String, Object>> distribution = elderlyMapper.getAgeDistribution(villageId);
            System.out.println("年龄分布结果: " + distribution);
            
            return distribution;
        } catch (Exception e) {
            System.err.println("获取年龄分布失败: " + e.getMessage());
            e.printStackTrace();
            return List.of();
        }
    }

    @Override
    public List<Map<String, Object>> getSelfCareDistribution(Long villageId) {
        System.out.println("=== 获取自理能力分布统计 ===");
        
        try {
            List<Map<String, Object>> distribution = elderlyMapper.getSelfCareDistribution(villageId);
            System.out.println("自理能力分布结果: " + distribution);
            
            return distribution;
        } catch (Exception e) {
            System.err.println("获取自理能力分布失败: " + e.getMessage());
            e.printStackTrace();
            return List.of();
        }
    }
}
