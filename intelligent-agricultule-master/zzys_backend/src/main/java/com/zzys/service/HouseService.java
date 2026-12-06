package com.zzys.service;

import com.zzys.entity.House;

import java.util.List;
import java.util.Map;

public interface HouseService {
    Map<String, Object> getHousePage(int page, int pageSize, Map<String, Object> params);

    House getById(Long id);

    boolean create(House house);

    boolean update(House house);

    boolean delete(Long id);

    boolean batchDelete(List<Long> ids);

    Map<String, Object> statistics(Long villageId);
}


