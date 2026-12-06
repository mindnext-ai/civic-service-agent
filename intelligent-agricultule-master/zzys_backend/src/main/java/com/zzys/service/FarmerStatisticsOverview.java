package com.zzys.service;

import java.math.BigDecimal;

/**
 * 农户统计概览
 */
public class FarmerStatisticsOverview {

    /**
     * 农户总数
     */
    private Long totalFarmers;

    /**
     * 男性农户数量
     */
    private Long maleFarmers;

    /**
     * 女性农户数量
     */
    private Long femaleFarmers;

    /**
     * 贫困农户数量
     */
    private Long poorFarmers;

    /**
     * 非贫困农户数量
     */
    private Long nonPoorFarmers;

    /**
     * 总人口数
     */
    private Long totalPopulation;

    /**
     * 总劳动力数量
     */
    private Long totalLaborForce;

    /**
     * 总耕地面积（亩）
     */
    private BigDecimal totalLandArea;

    /**
     * 总年收入（元）
     */
    private BigDecimal totalAnnualIncome;

    /**
     * 人均收入（元）
     */
    private BigDecimal averagePerCapitaIncome;

    /**
     * 主要文化程度分布
     */
    private String educationDistribution;

    public FarmerStatisticsOverview() {
        this.totalFarmers = 0L;
        this.maleFarmers = 0L;
        this.femaleFarmers = 0L;
        this.poorFarmers = 0L;
        this.nonPoorFarmers = 0L;
        this.totalPopulation = 0L;
        this.totalLaborForce = 0L;
        this.totalLandArea = BigDecimal.ZERO;
        this.totalAnnualIncome = BigDecimal.ZERO;
        this.averagePerCapitaIncome = BigDecimal.ZERO;
        this.educationDistribution = "";
    }

    // Getters and Setters
    public Long getTotalFarmers() {
        return totalFarmers;
    }

    public void setTotalFarmers(Long totalFarmers) {
        this.totalFarmers = totalFarmers;
    }

    public Long getMaleFarmers() {
        return maleFarmers;
    }

    public void setMaleFarmers(Long maleFarmers) {
        this.maleFarmers = maleFarmers;
    }

    public Long getFemaleFarmers() {
        return femaleFarmers;
    }

    public void setFemaleFarmers(Long femaleFarmers) {
        this.femaleFarmers = femaleFarmers;
    }

    public Long getPoorFarmers() {
        return poorFarmers;
    }

    public void setPoorFarmers(Long poorFarmers) {
        this.poorFarmers = poorFarmers;
    }

    public Long getNonPoorFarmers() {
        return nonPoorFarmers;
    }

    public void setNonPoorFarmers(Long nonPoorFarmers) {
        this.nonPoorFarmers = nonPoorFarmers;
    }

    public Long getTotalPopulation() {
        return totalPopulation;
    }

    public void setTotalPopulation(Long totalPopulation) {
        this.totalPopulation = totalPopulation;
    }

    public Long getTotalLaborForce() {
        return totalLaborForce;
    }

    public void setTotalLaborForce(Long totalLaborForce) {
        this.totalLaborForce = totalLaborForce;
    }

    public BigDecimal getTotalLandArea() {
        return totalLandArea;
    }

    public void setTotalLandArea(BigDecimal totalLandArea) {
        this.totalLandArea = totalLandArea;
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

    public String getEducationDistribution() {
        return educationDistribution;
    }

    public void setEducationDistribution(String educationDistribution) {
        this.educationDistribution = educationDistribution;
    }
}
