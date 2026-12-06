package com.zzys.repository;

import com.zzys.entity.ResidentInfo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 居民信息数据访问层
 */
@Repository
public interface ResidentInfoRepository extends JpaRepository<ResidentInfo, Long> {
    
    /**
     * 根据姓名模糊查询
     */
    List<ResidentInfo> findByNameContaining(String name);
    
    /**
     * 根据身份证号查询
     */
    Optional<ResidentInfo> findByIdCard(String idCard);
    
    /**
     * 根据村庄ID查询
     */
    List<ResidentInfo> findByVillageId(Long villageId);
    
    /**
     * 根据性别统计数量
     */
    long countByGender(String gender);
    
    /**
     * 根据年龄段统计数量（基于出生日期计算）
     */
    @Query("SELECT COUNT(r) FROM ResidentInfo r WHERE YEAR(CURRENT_DATE) - YEAR(r.birthDate) BETWEEN :minAge AND :maxAge")
    long countByAgeBetween(@Param("minAge") int minAge, @Param("maxAge") int maxAge);
    
    /**
     * 根据村庄ID分页查询
     */
    Page<ResidentInfo> findByVillageId(Long villageId, Pageable pageable);
    
    /**
     * 根据姓名和村庄ID查询
     */
    List<ResidentInfo> findByNameContainingAndVillageId(String name, Long villageId);
    
    /**
     * 根据性别和村庄ID查询
     */
    List<ResidentInfo> findByGenderAndVillageId(String gender, Long villageId);
    
    /**
     * 根据职业统计数量
     */
    long countByOccupation(ResidentInfo.Occupation occupation);
    
    /**
     * 根据性别查询
     */
    List<ResidentInfo> findByGender(String gender);
    
    /**
     * 根据学历查询
     */
    List<ResidentInfo> findByEducation(String education);
    
    /**
     * 根据婚姻状况查询
     */
    List<ResidentInfo> findByMaritalStatus(String maritalStatus);
    
    /**
     * 根据职业查询
     */
    List<ResidentInfo> findByOccupation(String occupation);
    
    /**
     * 根据电话模糊查询
     */
    List<ResidentInfo> findByPhoneContaining(String phone);
    
    /**
     * 根据地址模糊查询
     */
    List<ResidentInfo> findByAddressContaining(String address);
    
    /**
     * 根据村庄ID统计数量
     */
    long countByVillageId(Long villageId);
    
    /**
     * 根据学历统计数量
     */
    long countByEducation(String education);
}