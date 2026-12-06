package com.zzys.service.impl;

import com.zzys.entity.Farm;
import com.zzys.repository.FarmMapper;
import com.zzys.service.FarmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class FarmServiceImpl implements FarmService {

    @Autowired
    private FarmMapper farmMapper;

    @Override
    public Map<String, Object> getFarmPage(int page, int pageSize, Map<String, Object> params) {
        int offset = (page - 1) * pageSize;
        List<Farm> records = farmMapper.selectPage(offset, pageSize, params);
        int total = farmMapper.count(params);
        Map<String, Object> result = new HashMap<>();
        result.put("records", records);
        result.put("total", total);
        result.put("current", page);
        result.put("pageSize", pageSize);
        return result;
    }

    @Override
    public Farm getById(Long id) {
        return farmMapper.selectById(id);
    }

    @Override
    public boolean create(Farm farm) {
        // 设置默认值
        if (farm.getStatus() == null || farm.getStatus().trim().isEmpty()) {
            farm.setStatus("正常经营");
        }
        if (farm.getIsStandard() == null) {
            farm.setIsStandard(0);
        }
        return farmMapper.insert(farm) > 0;
    }

    @Override
    public boolean update(Farm farm) {
        return farmMapper.update(farm) > 0;
    }

    @Override
    public boolean delete(Long id) {
        return farmMapper.logicalDelete(id) > 0;
    }

    @Override
    public boolean batchDelete(List<Long> ids) {
        return farmMapper.batchLogicalDelete(ids) > 0;
    }

    @Override
    public Map<String, Object> statistics(Long villageId) {
        Map<String, Object> stats = new HashMap<>();
        Map<String, Object> base = farmMapper.baseStats(villageId);
        stats.putAll(base);
        List<Map<String, Object>> typeStats = farmMapper.typeStats(villageId);
        Map<String, Integer> typeMap = new HashMap<>();
        for (Map<String, Object> row : typeStats) {
            typeMap.put(String.valueOf(row.get("k")), ((Number) row.get("v")).intValue());
        }
        stats.put("typeCount", typeMap);
        List<Map<String, Object>> statusStats = farmMapper.statusStats(villageId);
        Map<String, Integer> statusMap = new HashMap<>();
        for (Map<String, Object> row : statusStats) {
            statusMap.put(String.valueOf(row.get("k")), ((Number) row.get("v")).intValue());
        }
        stats.put("statusCount", statusMap);
        return stats;
    }
}
