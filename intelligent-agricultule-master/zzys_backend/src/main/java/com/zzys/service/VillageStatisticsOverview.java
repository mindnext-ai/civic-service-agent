package com.zzys.service;

import java.math.BigDecimal;

/**
 * 村庄统计概览
 */
public class VillageStatisticsOverview {

    /**
     * 村庄总数
     */
    private Long totalVillages;

    /**
     * 行政村数量
     */
    private Long administrativeVillages;

    /**
     * 自然村数量
     */
    private Long naturalVillages;

    /**
     * 总人口数
     */
    private Long totalPopulation;

    /**
     * 总户数
     */
    private Long totalHouseholds;

    /**
     * 总耕地面积（亩）
     */
    private BigDecimal totalArableLand;

    /**
     * 总林地面积（亩）
     */
    private BigDecimal totalForestLand;

    /**
     * 总水域面积（亩）
     */
    private BigDecimal totalWaterArea;

    /**
     * 年总收入（元）
     */
    private BigDecimal totalAnnualIncome;

    /**
     * 人均收入（元）
     */
    private BigDecimal averagePerCapitaIncome;

    /**
     * 主要产业分布
     */
    private String mainIndustries;

    public VillageStatisticsOverview() {
        this.totalVillages = 0L;
        this.administrativeVillages = 0L;
        this.naturalVillages = 0L;
        this.totalPopulation = 0L;
        this.totalHouseholds = 0L;
        this.totalArableLand = BigDecimal.ZERO;
        this.totalForestLand = BigDecimal.ZERO;
        this.totalWaterArea = BigDecimal.ZERO;
        this.totalAnnualIncome = BigDecimal.ZERO;
        this.averagePerCapitaIncome = BigDecimal.ZERO;
        this.mainIndustries = "";
    }

    // Getters and Setters
    public Long getTotalVillages() {
        return totalVillages;
    }

    public void setTotalVillages(Long totalVillages) {
        this.totalVillages = totalVillages;
    }

    public Long getAdministrativeVillages() {
        return administrativeVillages;
    }

    public void setAdministrativeVillages(Long administrativeVillages) {
        this.administrativeVillages = administrativeVillages;
    }

    public Long getNaturalVillages() {
        return naturalVillages;
    }

    public void setNaturalVillages(Long naturalVillages) {
        this.naturalVillages = naturalVillages;
    }

    public Long getTotalPopulation() {
        return totalPopulation;
    }

    public void setTotalPopulation(Long totalPopulation) {
        this.totalPopulation = totalPopulation;
    }

    public Long getTotalHouseholds() {
        return totalHouseholds;
    }

    public void setTotalHouseholds(Long totalHouseholds) {
        this.totalHouseholds = totalHouseholds;
    }

    public BigDecimal getTotalArableLand() {
        return totalArableLand;
    }

    public void setTotalArableLand(BigDecimal totalArableLand) {
        this.totalArableLand = totalArableLand;
    }

    public BigDecimal getTotalForestLand() {
        return totalForestLand;
    }

    public void setTotalForestLand(BigDecimal totalForestLand) {
        this.totalForestLand = totalForestLand;
    }

    public BigDecimal getTotalWaterArea() {
        return totalWaterArea;
    }

    public void setTotalWaterArea(BigDecimal totalWaterArea) {
        this.totalWaterArea = totalWaterArea;
    }

    public BigDecimal getTotalAnnualIncome() {
        return totalAnnualIncome;
    }

    public void setTotalAnnualIncome(BigDecimal totalAnnualIncome) {
        this.totalAnnualIncome = totalAnnualIncome;
    }

    public BigDecimal getAveragePerCapitaIncome() {
        return averagePerCapitaIncome;
    }

    public void setAveragePerCapitaIncome(BigDecimal averagePerCapitaIncome) {
        this.averagePerCapitaIncome = averagePerCapitaIncome;
    }

    public String getMainIndustries() {
        return mainIndustries;
    }

    public void setMainIndustries(String mainIndustries) {
        this.mainIndustries = mainIndustries;
    }
}
