package com.zzys.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Comment;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 统计数据实体类
 */
@Entity
@Table(name = "statistics", indexes = {
    @Index(name = "idx_stat_type", columnList = "stat_type"),
    @Index(name = "idx_stat_date", columnList = "stat_date")
})
@Comment("统计数据表")
public class Statistics extends BaseEntity {

    @Column(name = "stat_type", nullable = false, length = 50)
    @Comment("统计类型")
    private String statType;

    @Column(name = "stat_name", nullable = false, length = 100)
    @Comment("统计名称")
    private String statName;

    @Column(name = "stat_value", precision = 15, scale = 2)
    @Comment("统计值")
    private BigDecimal statValue;

    @Column(name = "stat_unit", length = 20)
    @Comment("统计单位")
    private String statUnit;

    @Column(name = "stat_date")
    @Comment("统计日期")
    private LocalDateTime statDate;

    @Column(name = "stat_period", length = 20)
    @Comment("统计周期")
    private String statPeriod;

    @Column(name = "stat_category", length = 50)
    @Comment("统计分类")
    private String statCategory;

    @Column(name = "stat_description", length = 500)
    @Comment("统计描述")
    private String statDescription;

    @Column(name = "is_public")
    @Comment("是否公开")
    private Boolean isPublic = true;

    // Constructors
    public Statistics() {
    }

    public Statistics(String statType, String statName, BigDecimal statValue) {
        this.statType = statType;
        this.statName = statName;
        this.statValue = statValue;
    }

    // Getters and Setters
    public String getStatType() {
        return statType;
    }

    public void setStatType(String statType) {
        this.statType = statType;
    }

    public String getStatName() {
        return statName;
    }

    public void setStatName(String statName) {
        this.statName = statName;
    }

    public BigDecimal getStatValue() {
        return statValue;
    }

    public void setStatValue(BigDecimal statValue) {
        this.statValue = statValue;
    }

    public String getStatUnit() {
        return statUnit;
    }

    public void setStatUnit(String statUnit) {
        this.statUnit = statUnit;
    }

    public LocalDateTime getStatDate() {
        return statDate;
    }

    public void setStatDate(LocalDateTime statDate) {
        this.statDate = statDate;
    }

    public String getStatPeriod() {
        return statPeriod;
    }

    public void setStatPeriod(String statPeriod) {
        this.statPeriod = statPeriod;
    }

    public String getStatCategory() {
        return statCategory;
    }

    public void setStatCategory(String statCategory) {
        this.statCategory = statCategory;
    }

    public String getStatDescription() {
        return statDescription;
    }

    public void setStatDescription(String statDescription) {
        this.statDescription = statDescription;
    }

    public Boolean getIsPublic() {
        return isPublic;
    }

    public void setIsPublic(Boolean isPublic) {
        this.isPublic = isPublic;
    }

    @Override
    // 手动添加getId方法以确保编译通过
    public Long getId() {
        return super.getId();
    }
    
    public String toString() {
        return "Statistics{" +
                "id=" + getId() +
                ", statType='" + statType + '\'' +
                ", statName='" + statName + '\'' +
                ", statValue=" + statValue +
                ", statUnit='" + statUnit + '\'' +
                ", statDate=" + statDate +
                ", createdTime=" + getCreatedTime() +
                '}';
    }
}
