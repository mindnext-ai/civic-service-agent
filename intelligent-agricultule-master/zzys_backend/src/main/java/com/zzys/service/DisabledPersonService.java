package com.zzys.service;

import com.zzys.entity.DisabledPerson;
import java.util.List;
import java.util.Map;

/**
 * 残疾人士信息管理服务接口
 */
public interface DisabledPersonService {

    /**
     * 分页查询残疾人士列表
     */
    Map<String, Object> getDisabledPersonPage(int page, int pageSize, Map<String, Object> params);

    /**
     * 根据ID获取残疾人士详情
     */
    DisabledPerson getDisabledPersonById(Long id);

    /**
     * 创建残疾人士
     */
    boolean createDisabledPerson(DisabledPerson disabledPerson);

    /**
     * 更新残疾人士信息
     */
    boolean updateDisabledPerson(DisabledPerson disabledPerson);

    /**
     * 删除残疾人士
     */
    boolean deleteDisabledPerson(Long id);

    /**
     * 批量删除残疾人士
     */
    boolean batchDeleteDisabledPerson(List<Long> ids);

    /**
     * 获取残疾人士统计信息
     */
    Map<String, Object> getDisabledPersonStatistics(Long villageId);

    /**
     * 获取残疾类别分布统计
     */
    List<Map<String, Object>> getDisabilityTypeDistribution(Long villageId);

    /**
     * 获取残疾等级分布统计
     */
    List<Map<String, Object>> getDisabilityLevelDistribution(Long villageId);
}
