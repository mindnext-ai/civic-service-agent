package com.zzys.service;

import com.zzys.entity.PartyMember;
import java.util.Map;

/**
 * 党员信息管理服务接口
 */
public interface PartyMemberService {

    /**
     * 分页查询党员列表
     */
    Map<String, Object> getPartyMemberPage(int page, int pageSize, Map<String, Object> params);

    /**
     * 根据ID获取党员详情
     */
    PartyMember getPartyMemberById(Long id);

    /**
     * 创建党员
     */
    boolean createPartyMember(PartyMember partyMember);

    /**
     * 更新党员信息
     */
    boolean updatePartyMember(PartyMember partyMember);

    /**
     * 删除党员
     */
    boolean deletePartyMember(Long id);

    /**
     * 获取党员统计信息
     */
    Map<String, Object> getPartyMemberStatistics(Long villageId);
}

