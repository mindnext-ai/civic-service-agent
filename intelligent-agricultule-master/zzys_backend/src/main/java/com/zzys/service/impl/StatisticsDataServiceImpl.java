package com.zzys.service.impl;

import com.zzys.entity.StatisticsData;
import com.zzys.repository.StatisticsDataRepository;
import com.zzys.service.StatisticsDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * 统计数据服务实现类
 */
@Service
@Transactional
public class StatisticsDataServiceImpl implements StatisticsDataService {
    
    @Autowired
    private StatisticsDataRepository statisticsDataRepository;
    
    @Override
    public StatisticsData createStatisticsData(StatisticsData statisticsData) {
        return statisticsDataRepository.save(statisticsData);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<StatisticsData> getStatisticsDataById(Long id) {
        return statisticsDataRepository.findById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<StatisticsData> getAllStatisticsData() {
        return statisticsDataRepository.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<StatisticsData> getStatisticsData(Pageable pageable) {
        return statisticsDataRepository.findAll(pageable);
    }
    
    @Override
    public StatisticsData updateStatisticsData(Long id, StatisticsData statisticsData) {
        if (!statisticsDataRepository.existsById(id)) {
            throw new RuntimeException("统计数据不存在");
        }
        statisticsData.setId(id);
        return statisticsDataRepository.save(statisticsData);
    }
    
    @Override
    public void deleteStatisticsData(Long id) {
        if (!statisticsDataRepository.existsById(id)) {
            throw new RuntimeException("统计数据不存在");
        }
        statisticsDataRepository.deleteById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<StatisticsData> getStatisticsDataByType(String type) {
        return statisticsDataRepository.findByStatType(type);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<StatisticsData> getStatisticsDataByYear(Integer year) {
        return statisticsDataRepository.findByYear(year);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<StatisticsData> getStatisticsDataByMonth(Integer year, Integer month) {
        return statisticsDataRepository.findByYearAndMonth(year, month);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<StatisticsData> getStatisticsDataByTypeAndYear(String type, Integer year) {
        return statisticsDataRepository.findByStatisticsTypeAndYear(type, year);
    }
    
    @Override
    @Transactional(readOnly = true)
    public long countStatisticsData() {
        return statisticsDataRepository.count();
    }
    
    @Override
    @Transactional(readOnly = true)
    public long countStatisticsDataByType(String type) {
        return statisticsDataRepository.countByStatType(type);
    }
    
    @Override
    public void deleteStatisticsData(List<Long> ids) {
        for (Long id : ids) {
            deleteStatisticsData(id);
        }
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<StatisticsData> getLatestStatisticsData(String type, int limit) {
        return statisticsDataRepository.findByStatTypeOrderByCreatedTimeDesc(type, 
            PageRequest.of(0, limit, Sort.by(Sort.Direction.DESC, "createdTime"))).getContent();
    }
    
    @Override
    @Transactional(readOnly = true)
    public BigDecimal getTotalStatisticsValue() {
        return statisticsDataRepository.findAll().stream()
                .map(data -> data.getValue() != null ? data.getValue() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Object getStatisticsDataOverview() {
        // TODO: 实现统计数据统计概览功能
        return "统计数据统计概览功能待实现";
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<StatisticsData> findById(Long id) {
        return getStatisticsDataById(id);
    }
    
    @Override
    public void deleteStatisticsDataList(List<Long> ids) {
        deleteStatisticsData(ids);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<StatisticsData> getStatisticsDataList(Pageable pageable) {
        return getStatisticsData(pageable);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<StatisticsData> getStatisticsDataByCategory(String category) {
        return statisticsDataRepository.findByStatCategory(category);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<StatisticsData> getPublicStatisticsData() {
        return statisticsDataRepository.findByIsPublicTrue();
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<StatisticsData> searchStatisticsDataByName(String name) {
        return statisticsDataRepository.findByStatNameContaining(name);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<StatisticsData> searchStatisticsDataByDescription(String description) {
        return statisticsDataRepository.findByStatDescriptionContaining(description);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<StatisticsData> getStatisticsDataByDateRange(java.time.LocalDateTime startDate, java.time.LocalDateTime endDate) {
        return statisticsDataRepository.findByCreatedTimeBetween(startDate, endDate);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<StatisticsData> getStatisticsDataByPeriod(String period) {
        return statisticsDataRepository.findByStatPeriod(period);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<StatisticsData> getStatisticsDataByValueRange(BigDecimal minValue, BigDecimal maxValue) {
        return statisticsDataRepository.findByStatValueBetween(minValue, maxValue);
    }
    
    @Override
    @Transactional(readOnly = true)
    public long countStatisticsDataByCategory(String category) {
        return statisticsDataRepository.countByStatCategory(category);
    }
    
    @Override
    @Transactional(readOnly = true)
    public long countPublicStatisticsData() {
        return statisticsDataRepository.countByIsPublicTrue();
    }
}
