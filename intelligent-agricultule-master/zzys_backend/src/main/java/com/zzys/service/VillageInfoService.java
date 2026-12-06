package com.zzys.service;

import com.zzys.entity.VillageInfo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * 村庄信息服务接口
 */
public interface VillageInfoService {

    /**
     * 创建村庄信息
     */
    VillageInfo createVillageInfo(VillageInfo villageInfo);

    /**
     * 更新村庄信息
     */
    VillageInfo updateVillageInfo(VillageInfo villageInfo);

    /**
     * 根据ID获取村庄信息
     */
    Optional<VillageInfo> getVillageInfoById(Long id);

    /**
     * 根据村庄名称获取村庄信息
     */
    Optional<VillageInfo> getVillageInfoByName(String villageName);

    /**
     * 根据村庄编码获取村庄信息
     */
    Optional<VillageInfo> getVillageInfoByCode(String villageCode);

    /**
     * 根据乡镇ID获取村庄信息列表
     */
    List<VillageInfo> getVillageInfosByTownId(Long townId);

    /**
     * 根据村庄类型获取村庄信息列表
     */
    List<VillageInfo> getVillageInfosByType(VillageInfo.VillageType villageType);

    /**
     * 分页获取村庄信息列表
     */
    Page<VillageInfo> getVillageInfos(Pageable pageable);

    /**
     * 获取所有村庄信息
     */
    List<VillageInfo> getAllVillageInfos();

    /**
     * 删除村庄信息
     */
    void deleteVillageInfo(Long id);

    /**
     * 批量删除村庄信息
     */
    void deleteVillageInfos(List<Long> ids);

    /**
     * 统计村庄数量
     */
    long countVillageInfos();

    /**
     * 根据乡镇ID统计村庄数量
     */
    long countVillageInfosByTownId(Long townId);

    /**
     * 根据村庄类型统计村庄数量
     */
    long countVillageInfosByType(VillageInfo.VillageType villageType);

    /**
     * 搜索村庄信息
     */
    List<VillageInfo> searchVillageInfos(String keyword);

    /**
     * 根据多个条件查询村庄信息
     */
    List<VillageInfo> getVillageInfosByConditions(String villageName, 
                                                 VillageInfo.VillageType villageType, 
                                                 Long townId);

    /**
     * 获取村庄统计概览
     */
    VillageStatisticsOverview getVillageStatisticsOverview();
}
