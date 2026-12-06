package com.zzys.service.impl;

import com.zzys.entity.PartyMember;
import com.zzys.entity.HouseholdRegistration;
import com.zzys.repository.PartyMemberMapper;
import com.zzys.repository.HouseholdRegistrationMapper;
import com.zzys.service.PartyMemberService;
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
public class PartyMemberServiceImpl implements PartyMemberService {

    @Autowired
    private PartyMemberMapper partyMemberMapper;

    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;
    
    @Autowired
    private HouseholdRegistrationMapper householdRegistrationMapper;

    @Override
    public Map<String, Object> getPartyMemberPage(int page, int pageSize, Map<String, Object> params) {
        int offset = (page - 1) * pageSize;
        List<PartyMember> records = partyMemberMapper.selectPartyMemberList(params, offset, pageSize);
        int total = partyMemberMapper.countPartyMembers(params);

        Map<String, Object> result = new HashMap<>();
        result.put("list", records);
        result.put("total", total);
        result.put("current", page);
        result.put("size", pageSize);
        result.put("pages", (total + pageSize - 1) / pageSize);

        return result;
    }

    @Override
    public PartyMember getPartyMemberById(Long id) {
        return partyMemberMapper.selectPartyMemberById(id);
    }

    @Override
    public boolean createPartyMember(PartyMember partyMember) {
        try {
            // 验证身份证号是否在户籍管理表中存在
            if (partyMember.getIdCard() != null && !partyMember.getIdCard().trim().isEmpty()) {
                HouseholdRegistration household = householdRegistrationMapper.selectByIdCard(partyMember.getIdCard());
                if (household == null) {
                    throw new RuntimeException("该身份证号在人口管理表中不存在，请先添加人口信息");
                }
            }
            
            partyMember.setCreateTime(LocalDateTime.now());
            partyMember.setUpdateTime(LocalDateTime.now());
            partyMember.setCreateBy(getCurrentUserUtils.getCurrentUser().getUsername());
            partyMember.setUpdateBy(getCurrentUserUtils.getCurrentUser().getUsername());
            partyMember.setDeleted(0);

            // 自动计算年龄和党龄
            if (partyMember.getAge() == null && partyMember.getBirthDate() != null) {
                partyMember.setAge(calculateAge(partyMember.getBirthDate()));
            }

            if (partyMember.getPartyAge() == null && partyMember.getJoinDate() != null) {
                partyMember.setPartyAge(calculatePartyAge(partyMember.getJoinDate()));
            }

            int result = partyMemberMapper.insertPartyMember(partyMember);
            return result > 0;
        } catch (Exception e) {
            System.err.println("创建党员失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updatePartyMember(PartyMember partyMember) {
        try {
            partyMember.setUpdateTime(LocalDateTime.now());
            partyMember.setUpdateBy(getCurrentUserUtils.getCurrentUser().getUsername());

            // 自动计算年龄和党龄
            if (partyMember.getAge() == null && partyMember.getBirthDate() != null) {
                partyMember.setAge(calculateAge(partyMember.getBirthDate()));
            }

            if (partyMember.getPartyAge() == null && partyMember.getJoinDate() != null) {
                partyMember.setPartyAge(calculatePartyAge(partyMember.getJoinDate()));
            }

            int result = partyMemberMapper.updatePartyMember(partyMember);
            return result > 0;
        } catch (Exception e) {
            System.err.println("更新党员失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deletePartyMember(Long id) {
        try {
            int result = partyMemberMapper.deletePartyMember(id);
            return result > 0;
        } catch (Exception e) {
            System.err.println("删除党员失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Map<String, Object> getPartyMemberStatistics(Long villageId) {
        Map<String, Object> stats = partyMemberMapper.getPartyMemberStatistics(villageId);
        
        // 计算百分比
        long total = ((Number) stats.get("totalMembers")).longValue();
        if (total > 0) {
            long maleCount = ((Number) stats.get("maleCount")).longValue();
            long femaleCount = ((Number) stats.get("femaleCount")).longValue();
            long collegeCount = ((Number) stats.get("collegeCount")).longValue();

            stats.put("malePercentage", Math.round((maleCount * 100.0 / total) * 10) / 10.0);
            stats.put("femalePercentage", Math.round((femaleCount * 100.0 / total) * 10) / 10.0);
            stats.put("collegePercentage", Math.round((collegeCount * 100.0 / total) * 10) / 10.0);
        } else {
            stats.put("malePercentage", 0.0);
            stats.put("femalePercentage", 0.0);
            stats.put("collegePercentage", 0.0);
        }

        return stats;
    }

    /**
     * 计算年龄
     */
    private Integer calculateAge(String birthDate) {
        if (birthDate == null || birthDate.isEmpty()) {
            return null;
        }
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate birth = LocalDate.parse(birthDate, formatter);
            return (int) java.time.temporal.ChronoUnit.YEARS.between(birth, LocalDate.now());
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 计算党龄
     */
    private Integer calculatePartyAge(String joinDate) {
        if (joinDate == null || joinDate.isEmpty()) {
            return null;
        }
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate join = LocalDate.parse(joinDate, formatter);
            return (int) java.time.temporal.ChronoUnit.YEARS.between(join, LocalDate.now());
        } catch (Exception e) {
            return null;
        }
    }
}

