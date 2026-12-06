package com.zzys.repository;

import com.zzys.entity.VillageInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * 村庄信息数据访问层
 */
@Repository
public interface VillageInfoRepository extends JpaRepository<VillageInfo, Long> {

    /**
     * 根据村庄名称查找村庄
     */
    Optional<VillageInfo> findByVillageNameAndIsDeletedFalse(String villageName);

    /**
     * 根据村庄编码查找村庄
     */
    Optional<VillageInfo> findByVillageCodeAndIsDeletedFalse(String villageCode);

    /**
     * 根据村庄类型查找村庄列表
     */
    List<VillageInfo> findByVillageTypeAndIsDeletedFalse(VillageInfo.VillageType villageType);

    /**
     * 检查村庄名称是否存在
     */
    boolean existsByVillageNameAndIsDeletedFalse(String villageName);

    /**
     * 检查村庄编码是否存在
     */
    boolean existsByVillageCodeAndIsDeletedFalse(String villageCode);

    /**
     * 根据村庄名称模糊查询
     */
    @Query("SELECT v FROM VillageInfo v WHERE v.villageName LIKE %:villageName% AND v.isDeleted = false")
    List<VillageInfo> findByVillageNameContaining(@Param("villageName") String villageName);

    /**
     * 根据村主任查找村庄
     */
    @Query("SELECT v FROM VillageInfo v WHERE v.villageLeader LIKE %:leader% AND v.isDeleted = false")
    List<VillageInfo> findByVillageLeaderContaining(@Param("leader") String leader);

    /**
     * 根据村支书查找村庄
     */
    @Query("SELECT v FROM VillageInfo v WHERE v.partySecretary LIKE %:secretary% AND v.isDeleted = false")
    List<VillageInfo> findByPartySecretaryContaining(@Param("secretary") String secretary);

    /**
     * 根据主要产业查找村庄
     */
    @Query("SELECT v FROM VillageInfo v WHERE v.mainIndustry LIKE %:industry% AND v.isDeleted = false")
    List<VillageInfo> findByMainIndustryContaining(@Param("industry") String industry);

    /**
     * 根据特色产品查找村庄
     */
    @Query("SELECT v FROM VillageInfo v WHERE v.specialtyProducts LIKE %:product% AND v.isDeleted = false")
    List<VillageInfo> findBySpecialtyProductsContaining(@Param("product") String product);

    /**
     * 根据人口数量范围查找村庄
     */
    @Query("SELECT v FROM VillageInfo v WHERE v.population BETWEEN :minPopulation AND :maxPopulation AND v.isDeleted = false")
    List<VillageInfo> findByPopulationRange(@Param("minPopulation") Integer minPopulation, @Param("maxPopulation") Integer maxPopulation);

    /**
     * 根据年收入范围查找村庄
     */
    @Query("SELECT v FROM VillageInfo v WHERE v.annualIncome BETWEEN :minIncome AND :maxIncome AND v.isDeleted = false")
    List<VillageInfo> findByAnnualIncomeRange(@Param("minIncome") BigDecimal minIncome, @Param("maxIncome") BigDecimal maxIncome);

    /**
     * 根据人均收入范围查找村庄
     */
    @Query("SELECT v FROM VillageInfo v WHERE v.perCapitaIncome BETWEEN :minIncome AND :maxIncome AND v.isDeleted = false")
    List<VillageInfo> findByPerCapitaIncomeRange(@Param("minIncome") BigDecimal minIncome, @Param("maxIncome") BigDecimal maxIncome);

    /**
     * 统计村庄数量
     */
    @Query("SELECT COUNT(v) FROM VillageInfo v WHERE v.isDeleted = false")
    long countActiveVillages();

    /**
     * 根据村庄类型统计数量
     */
    @Query("SELECT COUNT(v) FROM VillageInfo v WHERE v.villageType = :type AND v.isDeleted = false")
    long countByVillageType(@Param("type") VillageInfo.VillageType type);

    /**
     * 统计总人口数
     */
    @Query("SELECT SUM(v.population) FROM VillageInfo v WHERE v.isDeleted = false")
    Long sumPopulation();

    /**
     * 统计总户数
     */
    @Query("SELECT SUM(v.householdCount) FROM VillageInfo v WHERE v.isDeleted = false")
    Long sumHouseholdCount();

    /**
     * 统计总面积
     */
    @Query("SELECT SUM(v.area) FROM VillageInfo v WHERE v.isDeleted = false")
    BigDecimal sumArea();


    /**
     * 统计总收入
     */
    @Query("SELECT SUM(v.annualIncome) FROM VillageInfo v WHERE v.isDeleted = false")
    BigDecimal sumAnnualIncome();

    /**
     * 查找所有村庄（按村庄名称排序）
     */
    @Query("SELECT v FROM VillageInfo v WHERE v.isDeleted = false ORDER BY v.villageName")
    List<VillageInfo> findAllOrderByVillageName();
    
    // 添加缺失的方法
    /**
     * 根据村庄名称查找村庄
     */
    Optional<VillageInfo> findByVillageName(String villageName);
    
    /**
     * 根据村庄编码查找村庄
     */
    Optional<VillageInfo> findByVillageCode(String villageCode);
    
    /**
     * 根据乡镇ID查找村庄列表
     */
    List<VillageInfo> findByTownId(Long townId);
    
    /**
     * 根据村庄类型查找村庄列表
     */
    List<VillageInfo> findByVillageType(VillageInfo.VillageType villageType);
    
    /**
     * 根据乡镇ID统计村庄数量
     */
    long countByTownId(Long townId);
    
    
    /**
     * 根据村庄名称或编码搜索村庄
     */
    List<VillageInfo> findByVillageNameContainingOrVillageCodeContaining(String villageName, String villageCode);
    
    /**
     * 根据村庄名称和类型查找村庄
     */
    List<VillageInfo> findByVillageNameContainingAndVillageType(String villageName, VillageInfo.VillageType villageType);
}


