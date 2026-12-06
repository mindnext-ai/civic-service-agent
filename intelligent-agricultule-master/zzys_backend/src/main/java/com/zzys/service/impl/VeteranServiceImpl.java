package com.zzys.service.impl;

import com.zzys.entity.Veteran;
import com.zzys.entity.HouseholdRegistration;
import com.zzys.repository.VeteranMapper;
import com.zzys.repository.HouseholdRegistrationMapper;
import com.zzys.service.VeteranService;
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
public class VeteranServiceImpl implements VeteranService {

    @Autowired
    private VeteranMapper veteranMapper;
    
    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;
    
    @Autowired
    private HouseholdRegistrationMapper householdRegistrationMapper;

    @Override
    public Map<String, Object> getVeteranPage(int page, int pageSize, Map<String, Object> params) {
        System.out.println("=== 开始查询退役军人数据 ===");
        System.out.println("分页参数: page=" + page + ", pageSize=" + pageSize);
        System.out.println("查询参数: " + params);

        // 计算偏移量
        int offset = (page - 1) * pageSize;

        // 查询数据
        List<Veteran> records = veteranMapper.selectVeteranList(params, offset, pageSize);
        int total = veteranMapper.countVeteran(params);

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
    public Veteran getVeteranById(Long id) {
        System.out.println("=== 查询退役军人详情 ===");
        System.out.println("退役军人ID: " + id);
        
        Veteran veteran = veteranMapper.selectVeteranById(id);
        System.out.println("查询结果: " + veteran);
        
        return veteran;
    }

    @Override
    public boolean createVeteran(Veteran veteran) {
        System.out.println("=== 创建退役军人 ===");
        System.out.println("退役军人信息: " + veteran);

        try {
            // 验证身份证号是否在户籍管理表中存在
            if (veteran.getIdCard() != null && !veteran.getIdCard().trim().isEmpty()) {
                HouseholdRegistration household = householdRegistrationMapper.selectByIdCard(veteran.getIdCard());
                if (household == null) {
                    throw new RuntimeException("该身份证号在人口管理表中不存在，请先添加人口信息");
                }
            }
            
            // 设置创建信息
            veteran.setCreateTime(LocalDateTime.now());
            veteran.setUpdateTime(LocalDateTime.now());
            veteran.setCreateBy(getCurrentUserUtils.getCurrentUser().getUsername());
            veteran.setUpdateBy(getCurrentUserUtils.getCurrentUser().getUsername());
            veteran.setDeleted(0);

            // 自动计算年龄
            if (veteran.getAge() == null && veteran.getBirthDate() != null) {
                veteran.setAge(calculateAge(veteran.getBirthDate()));
            }

            // 自动计算服役年限
            if (veteran.getServiceYears() == null && veteran.getEnlistmentDate() != null && veteran.getRetirementDate() != null) {
                veteran.setServiceYears(calculateServiceYears(veteran.getEnlistmentDate(), veteran.getRetirementDate()));
            }

            int result = veteranMapper.insertVeteran(veteran);
            System.out.println("创建结果: " + (result > 0 ? "成功" : "失败"));
            
            return result > 0;
        } catch (Exception e) {
            System.err.println("创建退役军人失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateVeteran(Veteran veteran) {
        System.out.println("=== 更新退役军人 ===");
        System.out.println("退役军人信息: " + veteran);

        try {
            // 设置更新信息
            veteran.setUpdateTime(LocalDateTime.now());
            veteran.setUpdateBy(getCurrentUserUtils.getCurrentUser().getUsername());

            // 自动计算年龄
            if (veteran.getAge() == null && veteran.getBirthDate() != null) {
                veteran.setAge(calculateAge(veteran.getBirthDate()));
            }

            // 自动计算服役年限
            if (veteran.getServiceYears() == null && veteran.getEnlistmentDate() != null && veteran.getRetirementDate() != null) {
                veteran.setServiceYears(calculateServiceYears(veteran.getEnlistmentDate(), veteran.getRetirementDate()));
            }

            int result = veteranMapper.updateVeteran(veteran);
            System.out.println("更新结果: " + (result > 0 ? "成功" : "失败"));
            
            return result > 0;
        } catch (Exception e) {
            System.err.println("更新退役军人失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteVeteran(Long id) {
        System.out.println("=== 删除退役军人 ===");
        System.out.println("退役军人ID: " + id);

        try {
            int result = veteranMapper.deleteVeteran(id);
            System.out.println("删除结果: " + (result > 0 ? "成功" : "失败"));
            
            return result > 0;
        } catch (Exception e) {
            System.err.println("删除退役军人失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean batchDeleteVeteran(List<Long> ids) {
        System.out.println("=== 批量删除退役军人 ===");
        System.out.println("退役军人ID列表: " + ids);

        try {
            int result = veteranMapper.batchDeleteVeteran(ids);
            System.out.println("批量删除结果: " + (result > 0 ? "成功" : "失败"));
            
            return result > 0;
        } catch (Exception e) {
            System.err.println("批量删除退役军人失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Map<String, Object> getVeteranStatistics(Long villageId) {
        System.out.println("=== 获取退役军人统计信息 ===");
        
        try {
            Map<String, Object> statistics = veteranMapper.getVeteranStatistics(villageId);
            
            // 计算比率
            Long totalCount = ((Number) statistics.getOrDefault("totalCount", 0)).longValue();
            Long officerCount = ((Number) statistics.getOrDefault("officerCount", 0)).longValue();
            Long soldierCount = ((Number) statistics.getOrDefault("soldierCount", 0)).longValue();
            Long meritCount = ((Number) statistics.getOrDefault("meritCount", 0)).longValue();
            
            if (totalCount > 0) {
                statistics.put("officerRate", Math.round((officerCount * 100.0 / totalCount) * 10) / 10.0);
                statistics.put("soldierRate", Math.round((soldierCount * 100.0 / totalCount) * 10) / 10.0);
                statistics.put("meritRate", Math.round((meritCount * 100.0 / totalCount) * 10) / 10.0);
            } else {
                statistics.put("officerRate", 0.0);
                statistics.put("soldierRate", 0.0);
                statistics.put("meritRate", 0.0);
            }
            
            System.out.println("统计结果: " + statistics);
            
            return statistics;
        } catch (Exception e) {
            System.err.println("获取统计信息失败: " + e.getMessage());
            e.printStackTrace();
            return new HashMap<>();
        }
    }

    @Override
    public List<Map<String, Object>> getServiceTypeDistribution(Long villageId) {
        System.out.println("=== 获取服役类型分布统计 ===");
        
        try {
            List<Map<String, Object>> distribution = veteranMapper.getServiceTypeDistribution(villageId);
            System.out.println("服役类型分布结果: " + distribution);
            
            return distribution;
        } catch (Exception e) {
            System.err.println("获取服役类型分布失败: " + e.getMessage());
            e.printStackTrace();
            return List.of();
        }
    }

    @Override
    public List<Map<String, Object>> getAgeDistribution(Long villageId) {
        System.out.println("=== 获取年龄分布统计 ===");
        
        try {
            List<Map<String, Object>> distribution = veteranMapper.getAgeDistribution(villageId);
            System.out.println("年龄分布结果: " + distribution);
            
            return distribution;
        } catch (Exception e) {
            System.err.println("获取年龄分布失败: " + e.getMessage());
            e.printStackTrace();
            return List.of();
        }
    }

    /**
     * 根据出生日期计算年龄
     */
    private int calculateAge(String birthDate) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDateTime birth = LocalDateTime.parse(birthDate + " 00:00:00", 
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

    /**
     * 根据入伍时间和退役时间计算服役年限
     */
    private int calculateServiceYears(String enlistmentDate, String retirementDate) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDateTime enlistment = LocalDateTime.parse(enlistmentDate + " 00:00:00", 
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            LocalDateTime retirement = LocalDateTime.parse(retirementDate + " 00:00:00", 
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            
            int years = retirement.getYear() - enlistment.getYear();
            if (retirement.getMonthValue() < enlistment.getMonthValue() || 
                (retirement.getMonthValue() == enlistment.getMonthValue() && retirement.getDayOfMonth() < enlistment.getDayOfMonth())) {
                years--;
            }
            
            return Math.max(years, 0);
        } catch (Exception e) {
            System.err.println("计算服役年限失败: " + e.getMessage());
            return 0;
        }
    }
}

