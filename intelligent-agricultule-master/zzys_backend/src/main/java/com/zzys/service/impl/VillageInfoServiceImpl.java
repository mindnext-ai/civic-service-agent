package com.zzys.service.impl;

import com.zzys.entity.VillageInfo;
import com.zzys.repository.VillageInfoRepository;
import com.zzys.service.VillageInfoService;
import com.zzys.service.VillageStatisticsOverview;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * 村庄信息服务实现类
 */
@Service
@Transactional
public class VillageInfoServiceImpl implements VillageInfoService {

    @Autowired
    private VillageInfoRepository villageInfoRepository;

    @Override
    public VillageInfo createVillageInfo(VillageInfo villageInfo) {
        return villageInfoRepository.save(villageInfo);
    }

    @Override
    public VillageInfo updateVillageInfo(VillageInfo villageInfo) {
        return villageInfoRepository.save(villageInfo);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<VillageInfo> getVillageInfoById(Long id) {
        return villageInfoRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<VillageInfo> getVillageInfoByName(String villageName) {
        return villageInfoRepository.findByVillageName(villageName);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<VillageInfo> getVillageInfoByCode(String villageCode) {
        return villageInfoRepository.findByVillageCode(villageCode);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VillageInfo> getVillageInfosByTownId(Long townId) {
        return villageInfoRepository.findByTownId(townId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VillageInfo> getVillageInfosByType(VillageInfo.VillageType villageType) {
        return villageInfoRepository.findByVillageType(villageType);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<VillageInfo> getVillageInfos(Pageable pageable) {
        return villageInfoRepository.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VillageInfo> getAllVillageInfos() {
        return villageInfoRepository.findAll();
    }

    @Override
    public void deleteVillageInfo(Long id) {
        villageInfoRepository.deleteById(id);
    }

    @Override
    public void deleteVillageInfos(List<Long> ids) {
        villageInfoRepository.deleteAllById(ids);
    }

    @Override
    @Transactional(readOnly = true)
    public long countVillageInfos() {
        return villageInfoRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public long countVillageInfosByTownId(Long townId) {
        return villageInfoRepository.countByTownId(townId);
    }

    @Override
    @Transactional(readOnly = true)
    public long countVillageInfosByType(VillageInfo.VillageType villageType) {
        return villageInfoRepository.countByVillageType(villageType);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VillageInfo> searchVillageInfos(String keyword) {
        return villageInfoRepository.findByVillageNameContainingOrVillageCodeContaining(keyword, keyword);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VillageInfo> getVillageInfosByConditions(String villageName, 
                                                        VillageInfo.VillageType villageType, 
                                                        Long townId) {
        // 这里可以根据需要实现复杂的查询逻辑
        return villageInfoRepository.findByVillageNameContainingAndVillageType(villageName, villageType);
    }

    @Override
    @Transactional(readOnly = true)
    public VillageStatisticsOverview getVillageStatisticsOverview() {
        VillageStatisticsOverview overview = new VillageStatisticsOverview();
        
        // 统计村庄总数
        overview.setTotalVillages(villageInfoRepository.count());
        
        // 统计行政村和自然村数量
        overview.setAdministrativeVillages(villageInfoRepository.countByVillageType(VillageInfo.VillageType.ADMINISTRATIVE));
        overview.setNaturalVillages(villageInfoRepository.countByVillageType(VillageInfo.VillageType.NATURAL));
        
        // 统计人口和户数
        List<VillageInfo> villages = villageInfoRepository.findAll();
        long totalPopulation = villages.stream().mapToLong(v -> v.getPopulation() != null ? v.getPopulation() : 0).sum();
        long totalHouseholds = villages.stream().mapToLong(v -> v.getHouseholdCount() != null ? v.getHouseholdCount() : 0).sum();
        overview.setTotalPopulation(totalPopulation);
        overview.setTotalHouseholds(totalHouseholds);
        
        // 统计土地面积
        BigDecimal totalArableLand = villages.stream()
                .map(v -> v.getArableLand() != null ? v.getArableLand() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, (sum, area) -> sum.add(area));
        BigDecimal totalForestLand = villages.stream()
                .map(v -> v.getForestLand() != null ? v.getForestLand() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, (sum, area) -> sum.add(area));
        BigDecimal totalWaterArea = villages.stream()
                .map(v -> v.getWaterArea() != null ? v.getWaterArea() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, (sum, area) -> sum.add(area));
        
        overview.setTotalArableLand(totalArableLand);
        overview.setTotalForestLand(totalForestLand);
        overview.setTotalWaterArea(totalWaterArea);
        
        // 统计收入
        BigDecimal totalAnnualIncome = villages.stream()
                .map(v -> v.getAnnualIncome() != null ? v.getAnnualIncome() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, (sum, income) -> sum.add(income));
        overview.setTotalAnnualIncome(totalAnnualIncome);
        
        // 计算人均收入
        if (totalPopulation > 0) {
            BigDecimal averagePerCapitaIncome = totalAnnualIncome.divide(BigDecimal.valueOf(totalPopulation), 2, java.math.RoundingMode.HALF_UP);
            overview.setAveragePerCapitaIncome(averagePerCapitaIncome);
        }
        
        return overview;
    }
}