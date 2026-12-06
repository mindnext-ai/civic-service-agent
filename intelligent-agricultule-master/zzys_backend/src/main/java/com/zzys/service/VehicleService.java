package com.zzys.service;

import com.zzys.entity.Vehicle;

import java.util.List;
import java.util.Map;

public interface VehicleService {
    Map<String, Object> getVehiclePage(int page, int pageSize, Map<String, Object> params);
    Vehicle getById(Long id);
    boolean create(Vehicle vehicle);
    boolean update(Vehicle vehicle);
    boolean delete(Long id);
    boolean batchDelete(List<Long> ids);
    Map<String, Object> statistics(Long villageId);
}


