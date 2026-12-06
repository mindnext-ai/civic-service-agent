package com.zzys.service;

import com.zzys.entity.HouseholdRegistration;
import java.util.List;
import java.util.Map;

/**
 * 户籍信息管理服务接口
 */
public interface HouseholdRegistrationService {

    /**
     * 分页查询户籍信息列表
     */
    Map<String, Object> getPage(int page, int pageSize, Map<String, Object> params);

    /**
     * 根据ID获取户籍信息详情
     */
    HouseholdRegistration getById(Long id);

    /**
     * 根据身份证号获取户籍信息
     */
    HouseholdRegistration getByIdCard(String idCard);

    /**
     * 搜索户籍信息
     */
    List<HouseholdRegistration> search(String keyword);

    /**
     * 创建户籍信息
     */
    boolean create(HouseholdRegistration householdRegistration);

    /**
     * 更新户籍信息
     */
    boolean update(HouseholdRegistration householdRegistration);

    /**
     * 删除户籍信息
     */
    boolean delete(Long id);

    /**
     * 批量删除户籍信息
     */
    boolean batchDelete(List<Long> ids);

    /**
     * 获取户籍统计信息
     */
    Map<String, Object> getStatistics(Long villageId);
}

