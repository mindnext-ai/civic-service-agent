package com.zzys.service;

import com.zzys.entity.Enterprise;

import java.util.List;
import java.util.Map;

public interface EnterpriseService {
    Map<String, Object> getEnterprisePage(int page, int pageSize, Map<String, Object> params);

    Enterprise getById(Long id);

    boolean create(Enterprise enterprise);

    boolean update(Enterprise enterprise);

    boolean delete(Long id);

    boolean batchDelete(List<Long> ids);

    Map<String, Object> statistics(Long villageId);
}
