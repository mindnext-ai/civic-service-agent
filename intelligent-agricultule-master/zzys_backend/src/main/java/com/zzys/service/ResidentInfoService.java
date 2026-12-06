package com.zzys.service;

import com.zzys.entity.ResidentInfo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * 居民信息服务接口
 */
public interface ResidentInfoService {
    
    /**
     * 创建居民信息
     */
    ResidentInfo createResident(ResidentInfo residentInfo);
    
    /**
     * 根据ID获取居民信息
     */
    Optional<ResidentInfo> getResidentById(Long id);
    
    /**
     * 获取所有居民信息
     */
    List<ResidentInfo> getAllResidents();
    
    /**
     * 分页获取居民信息
     */
    Page<ResidentInfo> getResidents(Pageable pageable);
    
    /**
     * 更新居民信息
     */
    ResidentInfo updateResident(Long id, ResidentInfo residentInfo);
    
    /**
     * 删除居民信息
     */
    void deleteResident(Long id);
    
    /**
     * 根据姓名搜索居民
     */
    List<ResidentInfo> searchResidentsByName(String name);
    
    /**
     * 根据身份证号查找居民
     */
    Optional<ResidentInfo> getResidentByIdCard(String idCard);
    
    /**
     * 根据村庄ID获取居民列表
     */
    List<ResidentInfo> getResidentsByVillageId(Long villageId);
    
    /**
     * 统计居民总数
     */
    long countResidents();
    
    /**
     * 根据性别统计居民数量
     */
    long countResidentsByGender(String gender);
    
    /**
     * 根据年龄段统计居民数量
     */
    long countResidentsByAgeRange(int minAge, int maxAge);
    
    /**
     * 根据职业统计居民数量
     */
    long countResidentsByOccupation(ResidentInfo.Occupation occupation);
    
    /**
     * 获取居民统计概览
     */
    Object getResidentStatisticsOverview();
    
    /**
     * 根据村庄获取居民列表
     */
    List<ResidentInfo> getResidentsByVillage(Long villageId);
    
    /**
     * 根据性别获取居民列表
     */
    List<ResidentInfo> getResidentsByGender(ResidentInfo.Gender gender);
    
    /**
     * 根据学历获取居民列表
     */
    List<ResidentInfo> getResidentsByEducation(ResidentInfo.Education education);
    
    /**
     * 根据婚姻状况获取居民列表
     */
    List<ResidentInfo> getResidentsByMaritalStatus(ResidentInfo.MaritalStatus maritalStatus);
    
    /**
     * 根据职业获取居民列表
     */
    List<ResidentInfo> getResidentsByOccupation(ResidentInfo.Occupation occupation);
    
    /**
     * 根据电话搜索居民
     */
    List<ResidentInfo> searchResidentsByPhone(String phone);
    
    /**
     * 根据地址搜索居民
     */
    List<ResidentInfo> searchResidentsByAddress(String address);
    
    /**
     * 根据村庄统计居民数量
     */
    long countResidentsByVillage(Long villageId);
    
    /**
     * 根据学历统计居民数量
     */
    long countResidentsByEducation(ResidentInfo.Education education);
    
    /**
     * 批量删除居民
     */
    void deleteResidents(List<Long> ids);
}
