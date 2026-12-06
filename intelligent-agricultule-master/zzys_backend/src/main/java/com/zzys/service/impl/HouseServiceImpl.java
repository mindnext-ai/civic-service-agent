package com.zzys.service.impl;

import com.zzys.entity.House;
import com.zzys.repository.HouseMapper;
import com.zzys.service.HouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class HouseServiceImpl implements HouseService {

    @Autowired
    private HouseMapper houseMapper;

    @Override
    public Map<String, Object> getHousePage(int page, int pageSize, Map<String, Object> params) {
        int offset = (page - 1) * pageSize;
        List<House> records = houseMapper.selectPage(offset, pageSize, params);
        int total = houseMapper.count(params);
        Map<String, Object> result = new HashMap<>();
        result.put("records", records);
        result.put("total", total);
        result.put("current", page);
        result.put("pageSize", pageSize);
        return result;
    }

    @Override
    public House getById(Long id) {
        return houseMapper.selectById(id);
    }

    @Override
    public boolean create(House house) {
        return houseMapper.insert(house) > 0;
    }

    @Override
    public boolean update(House house) {
        return houseMapper.update(house) > 0;
    }

    @Override
    public boolean delete(Long id) {
        return houseMapper.logicalDelete(id) > 0;
    }

    @Override
    public boolean batchDelete(List<Long> ids) {
        return houseMapper.batchLogicalDelete(ids) > 0;
    }

    @Override
    public Map<String, Object> statistics(Long villageId) {
        Map<String, Object> stats = new HashMap<>();
        Map<String, Object> base = houseMapper.baseStats(villageId);
        stats.putAll(base);
        List<Map<String, Object>> typeStats = houseMapper.typeStats(villageId);
        Map<String, Integer> typeMap = new HashMap<>();
        for (Map<String, Object> row : typeStats) {
            typeMap.put(String.valueOf(row.get("k")), ((Number) row.get("v")).intValue());
        }
        stats.put("typeCount", typeMap);
        List<Map<String, Object>> structureStats = houseMapper.structureStats(villageId);
        Map<String, Integer> structureMap = new HashMap<>();
        for (Map<String, Object> row : structureStats) {
            structureMap.put(String.valueOf(row.get("k")), ((Number) row.get("v")).intValue());
        }
        stats.put("structureCount", structureMap);
        return stats;
    }
}


