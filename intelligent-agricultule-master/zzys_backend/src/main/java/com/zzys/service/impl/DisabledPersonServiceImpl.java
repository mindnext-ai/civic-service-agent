package com.zzys.service.impl;

import com.zzys.entity.DisabledPerson;
import com.zzys.entity.HouseholdRegistration;
import com.zzys.repository.DisabledPersonMapper;
import com.zzys.repository.HouseholdRegistrationMapper;
import com.zzys.service.DisabledPersonService;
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
public class DisabledPersonServiceImpl implements DisabledPersonService {

    @Autowired
    private DisabledPersonMapper disabledPersonMapper;
    
    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;
    
    @Autowired
    private HouseholdRegistrationMapper householdRegistrationMapper;

    @Override
    public Map<String, Object> getDisabledPersonPage(int page, int pageSize, Map<String, Object> params) {
        System.out.println("=== 开始查询残疾人士数据 ===");
        System.out.println("分页参数: page=" + page + ", pageSize=" + pageSize);
        System.out.println("查询参数: " + params);

        // 计算偏移量
        int offset = (page - 1) * pageSize;

        // 查询数据
        List<DisabledPerson> records = disabledPersonMapper.selectDisabledPersonList(params, offset, pageSize);
        int total = disabledPersonMapper.countDisabledPerson(params);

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
    public DisabledPerson getDisabledPersonById(Long id) {
        System.out.println("=== 查询残疾人士详情 ===");
        System.out.println("残疾人士ID: " + id);
        
        DisabledPerson disabledPerson = disabledPersonMapper.selectDisabledPersonById(id);
        System.out.println("查询结果: " + disabledPerson);
        
        return disabledPerson;
    }

    @Override
    public boolean createDisabledPerson(DisabledPerson disabledPerson) {
        System.out.println("=== 创建残疾人士 ===");
        System.out.println("残疾人士信息: " + disabledPerson);

        try {
            // 验证身份证号是否在户籍管理表中存在
            if (disabledPerson.getIdNumber() != null && !disabledPerson.getIdNumber().trim().isEmpty()) {
                HouseholdRegistration household = householdRegistrationMapper.selectByIdCard(disabledPerson.getIdNumber());
                if (household == null) {
                    throw new IllegalArgumentException("身份证号不存在于人口管理中，请先录入人口信息。");
                }
            }
            
            // 设置创建信息
            disabledPerson.setCreateTime(LocalDateTime.now());
            disabledPerson.setUpdateTime(LocalDateTime.now());
            disabledPerson.setCreateBy(getCurrentUserUtils.getCurrentUser().getUsername());
            disabledPerson.setUpdateBy(getCurrentUserUtils.getCurrentUser().getUsername());
            disabledPerson.setDeleted(0);

            // 自动计算年龄
            if (disabledPerson.getAge() == null && disabledPerson.getBirthdate() != null) {
                disabledPerson.setAge(calculateAge(disabledPerson.getBirthdate()));
            }

            int result = disabledPersonMapper.insertDisabledPerson(disabledPerson);
            System.out.println("创建结果: " + (result > 0 ? "成功" : "失败"));
            
            return result > 0;
        } catch (Exception e) {
            System.err.println("创建残疾人士失败: " + e.getMessage());
            e.printStackTrace();
            throw e; // 重新抛出异常以便Controller层处理
        }
    }

    @Override
    public boolean updateDisabledPerson(DisabledPerson disabledPerson) {
        System.out.println("=== 更新残疾人士 ===");
        System.out.println("残疾人士信息: " + disabledPerson);

        try {
            // 设置更新信息
            disabledPerson.setUpdateTime(LocalDateTime.now());
            disabledPerson.setUpdateBy(getCurrentUserUtils.getCurrentUser().getUsername());

            // 自动计算年龄
            if (disabledPerson.getAge() == null && disabledPerson.getBirthdate() != null) {
                disabledPerson.setAge(calculateAge(disabledPerson.getBirthdate()));
            }

            int result = disabledPersonMapper.updateDisabledPerson(disabledPerson);
            System.out.println("更新结果: " + (result > 0 ? "成功" : "失败"));
            
            return result > 0;
        } catch (Exception e) {
            System.err.println("更新残疾人士失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteDisabledPerson(Long id) {
        System.out.println("=== 删除残疾人士 ===");
        System.out.println("残疾人士ID: " + id);

        try {
            int result = disabledPersonMapper.deleteDisabledPerson(id);
            System.out.println("删除结果: " + (result > 0 ? "成功" : "失败"));
            
            return result > 0;
        } catch (Exception e) {
            System.err.println("删除残疾人士失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean batchDeleteDisabledPerson(List<Long> ids) {
        System.out.println("=== 批量删除残疾人士 ===");
        System.out.println("残疾人士ID列表: " + ids);

        try {
            int result = disabledPersonMapper.batchDeleteDisabledPerson(ids);
            System.out.println("批量删除结果: " + (result > 0 ? "成功" : "失败"));
            
            return result > 0;
        } catch (Exception e) {
            System.err.println("批量删除残疾人士失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Map<String, Object> getDisabledPersonStatistics(Long villageId) {
        System.out.println("=== 获取残疾人士统计信息 ===");
        
        try {
            Map<String, Object> statistics = disabledPersonMapper.getDisabledPersonStatistics(villageId);
            System.out.println("统计结果: " + statistics);
            
            return statistics;
        } catch (Exception e) {
            System.err.println("获取统计信息失败: " + e.getMessage());
            e.printStackTrace();
            return new HashMap<>();
        }
    }

    @Override
    public List<Map<String, Object>> getDisabilityTypeDistribution(Long villageId) {
        System.out.println("=== 获取残疾类别分布统计 ===");
        
        try {
            List<Map<String, Object>> distribution = disabledPersonMapper.getDisabilityTypeDistribution(villageId);
            System.out.println("残疾类别分布结果: " + distribution);
            
            return distribution;
        } catch (Exception e) {
            System.err.println("获取残疾类别分布失败: " + e.getMessage());
            e.printStackTrace();
            return List.of();
        }
    }

    @Override
    public List<Map<String, Object>> getDisabilityLevelDistribution(Long villageId) {
        System.out.println("=== 获取残疾等级分布统计 ===");
        
        try {
            List<Map<String, Object>> distribution = disabledPersonMapper.getDisabilityLevelDistribution(villageId);
            System.out.println("残疾等级分布结果: " + distribution);
            
            return distribution;
        } catch (Exception e) {
            System.err.println("获取残疾等级分布失败: " + e.getMessage());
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
