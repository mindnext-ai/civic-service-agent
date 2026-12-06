package com.zzys.service.impl;

import com.zzys.entity.LeftBehindChild;
import com.zzys.entity.HouseholdRegistration;
import com.zzys.repository.LeftBehindChildMapper;
import com.zzys.repository.HouseholdRegistrationMapper;
import com.zzys.service.LeftBehindChildService;
import com.zzys.utils.GetCurrentUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class LeftBehindChildServiceImpl implements LeftBehindChildService {

    @Autowired
    private LeftBehindChildMapper leftBehindChildMapper;
    
    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;
    
    @Autowired
    private HouseholdRegistrationMapper householdRegistrationMapper;

    @Override
    public Map<String, Object> getLeftBehindChildPage(int page, int pageSize, Map<String, Object> params) {
        System.out.println("=== 开始查询留守儿童数据 ===");
        System.out.println("分页参数: page=" + page + ", pageSize=" + pageSize);
        System.out.println("查询参数: " + params);

        // 计算偏移量
        int offset = (page - 1) * pageSize;

        // 查询数据
        List<LeftBehindChild> records = leftBehindChildMapper.selectLeftBehindChildList(params, offset, pageSize);
        int total = leftBehindChildMapper.countLeftBehindChild(params);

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
    public LeftBehindChild getLeftBehindChildById(Long id) {
        System.out.println("=== 查询留守儿童详情 ===");
        System.out.println("留守儿童ID: " + id);
        
        LeftBehindChild leftBehindChild = leftBehindChildMapper.selectLeftBehindChildById(id);
        System.out.println("查询结果: " + leftBehindChild);
        
        return leftBehindChild;
    }

    @Override
    public boolean createLeftBehindChild(LeftBehindChild leftBehindChild) {
        System.out.println("=== 创建留守儿童 ===");
        System.out.println("留守儿童信息: " + leftBehindChild);

        try {
            // 验证身份证号是否在户籍管理表中存在
            if (leftBehindChild.getIdNumber() != null && !leftBehindChild.getIdNumber().trim().isEmpty()) {
                HouseholdRegistration household = householdRegistrationMapper.selectByIdCard(leftBehindChild.getIdNumber());
                if (household == null) {
                    throw new IllegalArgumentException("身份证号不存在于人口管理中，请先录入人口信息。");
                }
            }
            
            // 设置创建信息
            leftBehindChild.setCreateTime(LocalDateTime.now());
            leftBehindChild.setUpdateTime(LocalDateTime.now());
            leftBehindChild.setCreateBy(getCurrentUserUtils.getCurrentUser().getUsername());
            leftBehindChild.setUpdateBy(getCurrentUserUtils.getCurrentUser().getUsername());
            leftBehindChild.setDeleted(0);

            // 自动计算年龄
            if (leftBehindChild.getAge() == null && leftBehindChild.getBirthdate() != null) {
                leftBehindChild.setAge(calculateAge(leftBehindChild.getBirthdate()));
            }

            int result = leftBehindChildMapper.insertLeftBehindChild(leftBehindChild);
            System.out.println("创建结果: " + (result > 0 ? "成功" : "失败"));
            
            return result > 0;
        } catch (Exception e) {
            System.err.println("创建留守儿童失败: " + e.getMessage());
            e.printStackTrace();
            throw e; // 重新抛出异常以便Controller层处理
        }
    }

    @Override
    public boolean updateLeftBehindChild(LeftBehindChild leftBehindChild) {
        System.out.println("=== 更新留守儿童 ===");
        System.out.println("留守儿童信息: " + leftBehindChild);

        try {
            // 设置更新信息
            leftBehindChild.setUpdateTime(LocalDateTime.now());
            leftBehindChild.setUpdateBy(getCurrentUserUtils.getCurrentUser().getUsername());

            // 自动计算年龄
            if (leftBehindChild.getAge() == null && leftBehindChild.getBirthdate() != null) {
                leftBehindChild.setAge(calculateAge(leftBehindChild.getBirthdate()));
            }

            int result = leftBehindChildMapper.updateLeftBehindChild(leftBehindChild);
            System.out.println("更新结果: " + (result > 0 ? "成功" : "失败"));
            
            return result > 0;
        } catch (Exception e) {
            System.err.println("更新留守儿童失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteLeftBehindChild(Long id) {
        System.out.println("=== 删除留守儿童 ===");
        System.out.println("留守儿童ID: " + id);

        try {
            int result = leftBehindChildMapper.deleteLeftBehindChild(id);
            System.out.println("删除结果: " + (result > 0 ? "成功" : "失败"));
            
            return result > 0;
        } catch (Exception e) {
            System.err.println("删除留守儿童失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean batchDeleteLeftBehindChild(List<Long> ids) {
        System.out.println("=== 批量删除留守儿童 ===");
        System.out.println("留守儿童ID列表: " + ids);

        try {
            int result = leftBehindChildMapper.batchDeleteLeftBehindChild(ids);
            System.out.println("批量删除结果: " + (result > 0 ? "成功" : "失败"));
            
            return result > 0;
        } catch (Exception e) {
            System.err.println("批量删除留守儿童失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Map<String, Object> getLeftBehindChildStatistics(Long villageId) {
        System.out.println("=== 获取留守儿童统计信息 ===");
        
        try {
            Map<String, Object> statistics = leftBehindChildMapper.getLeftBehindChildStatistics(villageId);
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
            List<Map<String, Object>> distribution = leftBehindChildMapper.getAgeDistribution(villageId);
            System.out.println("年龄分布结果: " + distribution);
            
            return distribution;
        } catch (Exception e) {
            System.err.println("获取年龄分布失败: " + e.getMessage());
            e.printStackTrace();
            return List.of();
        }
    }

    @Override
    public List<Map<String, Object>> getGradeDistribution(Long villageId) {
        System.out.println("=== 获取年级分布统计 ===");
        
        try {
            List<Map<String, Object>> distribution = leftBehindChildMapper.getGradeDistribution(villageId);
            System.out.println("年级分布结果: " + distribution);
            
            return distribution;
        } catch (Exception e) {
            System.err.println("获取年级分布失败: " + e.getMessage());
            e.printStackTrace();
            return List.of();
        }
    }

    /**
     * 根据出生日期计算年龄
     */
    private int calculateAge(String birthdate) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDateTime birth = LocalDateTime.parse(birthdate + " 00:00:00", 
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            LocalDateTime now = LocalDateTime.now();
            
            int age = now.getYear() - birth.getYear();
            if (now.getMonthValue() < birth.getMonthValue() || 
                (now.getMonthValue() == birth.getMonthValue() && now.getDayOfMonth() < birth.getDayOfMonth())) {
                age--;
            }
            
            return Math.max(age, 0);
        } catch (Exception e) {
            System.err.println("计算年龄失败: " + e.getMessage());
            return 0;
        }
    }
}
