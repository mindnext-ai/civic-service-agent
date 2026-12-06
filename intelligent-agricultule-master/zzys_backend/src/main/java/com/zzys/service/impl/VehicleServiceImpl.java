package com.zzys.service.impl;

import com.zzys.entity.Vehicle;
import com.zzys.repository.VehicleMapper;
import com.zzys.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleMapper vehicleMapper;

    @Override
    public Map<String, Object> getVehiclePage(int page, int pageSize, Map<String, Object> params) {
        int offset = (page - 1) * pageSize;
        List<Vehicle> records = vehicleMapper.selectPage(offset, pageSize, params);
        int total = vehicleMapper.count(params);
        Map<String, Object> result = new HashMap<>();
        result.put("records", records);
        result.put("total", total);
        result.put("current", page);
        result.put("pageSize", pageSize);
        return result;
    }

    @Override
    public Vehicle getById(Long id) {
        return vehicleMapper.selectById(id);
    }

    @Override
    public boolean create(Vehicle vehicle) {
        // 设置默认值
        if (vehicle.getValue() == null) {
            vehicle.setValue(java.math.BigDecimal.ZERO);
        }
        if (vehicle.getStatus() == null || vehicle.getStatus().trim().isEmpty()) {
            vehicle.setStatus("正常使用");
        }
        return vehicleMapper.insert(vehicle) > 0;
    }

    @Override
    public boolean update(Vehicle vehicle) {
        return vehicleMapper.update(vehicle) > 0;
    }

    @Override
    public boolean delete(Long id) {
        return vehicleMapper.logicalDelete(id) > 0;
    }

    @Override
    public boolean batchDelete(List<Long> ids) {
        return vehicleMapper.batchLogicalDelete(ids) > 0;
    }

    @Override
    public Map<String, Object> statistics(Long villageId) {
        return vehicleMapper.baseStats(villageId);
    }
}


