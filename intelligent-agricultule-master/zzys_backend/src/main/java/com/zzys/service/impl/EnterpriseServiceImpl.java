package com.zzys.service.impl;

import com.zzys.entity.Enterprise;
import com.zzys.repository.EnterpriseMapper;
import com.zzys.service.EnterpriseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EnterpriseServiceImpl implements EnterpriseService {

    @Autowired
    private EnterpriseMapper enterpriseMapper;

    @Override
    public Map<String, Object> getEnterprisePage(int page, int pageSize, Map<String, Object> params) {
        int offset = (page - 1) * pageSize;
        List<Enterprise> records = enterpriseMapper.selectPage(offset, pageSize, params);
        int total = enterpriseMapper.count(params);
        Map<String, Object> result = new HashMap<>();
        result.put("records", records);
        result.put("total", total);
        result.put("current", page);
        result.put("pageSize", pageSize);
        return result;
    }

    @Override
    public Enterprise getById(Long id) {
        return enterpriseMapper.selectById(id);
    }

    @Override
    public boolean create(Enterprise enterprise) {
        // 设置默认值
        if (enterprise.getStatus() == null || enterprise.getStatus().trim().isEmpty()) {
            enterprise.setStatus("正常经营");
        }
        if (enterprise.getIsHighTech() == null) {
            enterprise.setIsHighTech(0);
        }
        return enterpriseMapper.insert(enterprise) > 0;
    }

    @Override
    public boolean update(Enterprise enterprise) {
        return enterpriseMapper.update(enterprise) > 0;
    }

    @Override
    public boolean delete(Long id) {
        return enterpriseMapper.logicalDelete(id) > 0;
    }

    @Override
    public boolean batchDelete(List<Long> ids) {
        return enterpriseMapper.batchLogicalDelete(ids) > 0;
    }

    @Override
    public Map<String, Object> statistics(Long villageId) {
        Map<String, Object> stats = new HashMap<>();
        Map<String, Object> base = enterpriseMapper.baseStats(villageId);
        stats.putAll(base);
        List<Map<String, Object>> industryStats = enterpriseMapper.industryStats(villageId);
        Map<String, Integer> industryMap = new HashMap<>();
        for (Map<String, Object> row : industryStats) {
            industryMap.put(String.valueOf(row.get("k")), ((Number) row.get("v")).intValue());
        }
        stats.put("industryCount", industryMap);
        List<Map<String, Object>> statusStats = enterpriseMapper.statusStats(villageId);
        Map<String, Integer> statusMap = new HashMap<>();
        for (Map<String, Object> row : statusStats) {
            statusMap.put(String.valueOf(row.get("k")), ((Number) row.get("v")).intValue());
        }
        stats.put("statusCount", statusMap);
        return stats;
    }
}
