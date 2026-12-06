package com.zzys.service;

import com.zzys.entity.Farm;

import java.util.List;
import java.util.Map;

public interface FarmService {
    Map<String, Object> getFarmPage(int page, int pageSize, Map<String, Object> params);

    Farm getById(Long id);

    boolean create(Farm farm);

    boolean update(Farm farm);

    boolean delete(Long id);

    boolean batchDelete(List<Long> ids);

    Map<String, Object> statistics(Long villageId);
}
