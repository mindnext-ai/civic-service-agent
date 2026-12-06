package com.zzys.service.impl;

import com.zzys.entity.HouseholdRegistration;
import com.zzys.repository.HouseholdRegistrationMapper;
import com.zzys.service.HouseholdRegistrationService;
import com.zzys.utils.GetCurrentUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class HouseholdRegistrationServiceImpl implements HouseholdRegistrationService {

    @Autowired
    private HouseholdRegistrationMapper householdRegistrationMapper;

    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;

    /**
     * 计算年龄
     */
    private Integer calculateAge(LocalDate birthDate) {
        if (birthDate == null) {
            return null;
        }
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    @Override
    public Map<String, Object> getPage(int page, int pageSize, Map<String, Object> params) {
        int offset = (page - 1) * pageSize;
        List<HouseholdRegistration> records = householdRegistrationMapper.selectPage(offset, pageSize, params);
        long total = householdRegistrationMapper.count(params);

        Map<String, Object> result = new HashMap<>();
        result.put("records", records);
        result.put("total", total);
        result.put("current", page);
        result.put("size", pageSize);
        result.put("pages", (total + pageSize - 1) / pageSize);

        return result;
    }

    @Override
    public HouseholdRegistration getById(Long id) {
        return householdRegistrationMapper.selectById(id);
    }

    @Override
    public HouseholdRegistration getByIdCard(String idCard) {
        return householdRegistrationMapper.selectByIdCard(idCard);
    }

    @Override
    public List<HouseholdRegistration> search(String keyword) {
        return householdRegistrationMapper.search(keyword);
    }

    @Override
    public boolean create(HouseholdRegistration householdRegistration) {
        // 计算年龄
        if (householdRegistration.getBirthDate() != null) {
            householdRegistration.setAge(calculateAge(householdRegistration.getBirthDate()));
        }

        householdRegistration.setCreatedTime(LocalDateTime.now());
        householdRegistration.setUpdatedTime(LocalDateTime.now());
        householdRegistration.setCreatedBy(getCurrentUserUtils.getCurrentUser().getRealName());
        householdRegistration.setUpdatedBy(getCurrentUserUtils.getCurrentUser().getRealName());
        householdRegistration.setIsDeleted(0);
        householdRegistration.setVersion(1);

        // 设置默认值
        if (householdRegistration.getIsResident() == null) {
            householdRegistration.setIsResident(1);
        }
        // 根据是否常住人口自动设置是否流动人口（非常住=流动）
        if (householdRegistration.getIsResident() == 0) {
            householdRegistration.setIsMigrant(1);
        } else {
            householdRegistration.setIsMigrant(0);
        }
        if (householdRegistration.getIsHouseholder() == null) {
            householdRegistration.setIsHouseholder(0);
        }
        if (householdRegistration.getNationality() == null || householdRegistration.getNationality().isEmpty()) {
            householdRegistration.setNationality("中国");
        }

        return householdRegistrationMapper.insert(householdRegistration) > 0;
    }

    @Override
    public boolean update(HouseholdRegistration householdRegistration) {
        // 重新计算年龄
        if (householdRegistration.getBirthDate() != null) {
            householdRegistration.setAge(calculateAge(householdRegistration.getBirthDate()));
        }

        // 根据是否常住人口自动设置是否流动人口（非常住=流动）
        if (householdRegistration.getIsResident() != null) {
            if (householdRegistration.getIsResident() == 0) {
                householdRegistration.setIsMigrant(1);
            } else {
                householdRegistration.setIsMigrant(0);
            }
        }

        householdRegistration.setUpdatedTime(LocalDateTime.now());
        householdRegistration.setUpdatedBy(getCurrentUserUtils.getCurrentUser().getRealName());

        return householdRegistrationMapper.updateById(householdRegistration) > 0;
    }

    @Override
    public boolean delete(Long id) {
        return householdRegistrationMapper.deleteById(id) > 0;
    }

    @Override
    public boolean batchDelete(List<Long> ids) {
        return householdRegistrationMapper.batchDeleteByIds(ids) > 0;
    }

    @Override
    public Map<String, Object> getStatistics(Long villageId) {
        Map<String, Object> params = new HashMap<>();
        if (villageId != null) {
            params.put("villageId", villageId);
        }

        long total = householdRegistrationMapper.count(params);

        // 查询性别统计
        params.put("gender", "男");
        long maleCount = householdRegistrationMapper.count(params);
        params.put("gender", "女");
        long femaleCount = householdRegistrationMapper.count(params);

        // 查询常住人口统计
        params.remove("gender");
        params.put("isResident", 1);
        long residentCount = householdRegistrationMapper.count(params);

        // 查询流动人口统计
        params.remove("isResident");
        params.put("isMigrant", 1);
        long migrantCount = householdRegistrationMapper.count(params);

        Map<String, Object> statistics = new HashMap<>();
        statistics.put("totalCount", total);
        statistics.put("maleCount", maleCount);
        statistics.put("femaleCount", femaleCount);
        statistics.put("residentCount", residentCount);
        statistics.put("migrantCount", migrantCount);

        return statistics;
    }
}

