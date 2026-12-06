package com.zzys.service;

import com.zzys.entity.PartyActivity;
import java.util.Map;

/**
 * 党员组织活动管理服务接口
 */
public interface PartyActivityService {

    /**
     * 分页查询活动列表
     */
    Map<String, Object> getPartyActivityPage(int page, int pageSize, Map<String, Object> params);

    /**
     * 根据ID获取活动详情
     */
    PartyActivity getPartyActivityById(Long id);

    /**
     * 创建活动
     */
    boolean createPartyActivity(PartyActivity activity);

    /**
     * 更新活动信息
     */
    boolean updatePartyActivity(PartyActivity activity);

    /**
     * 删除活动
     */
    boolean deletePartyActivity(Long id);

    /**
     * 获取活动统计信息
     */
    Map<String, Object> getPartyActivityStatistics();
}

