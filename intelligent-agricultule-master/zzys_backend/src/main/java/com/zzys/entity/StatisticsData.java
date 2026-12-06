package com.zzys.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.Comment;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 统计数据实体类
 */
@Entity
@Table(name = "statistics_data", indexes = {
    @Index(name = "idx_stat_type", columnList = "stat_type"),
    @Index(name = "idx_stat_date", columnList = "stat_date")
})
@Comment("统计数据表")
public class StatisticsData extends BaseEntity {

    @NotBlank(message = "统计名称不能为空")
    @Size(max = 100, message = "统计名称长度不能超过100个字符")
    @Column(name = "stat_name", nullable = false, length = 100)
    @Comment("统计名称")
    private String statName;

    @NotBlank(message = "统计类型不能为空")
    @Size(max = 50, message = "统计类型长度不能超过50个字符")
    @Column(name = "stat_type", nullable = false, length = 50)
    @Comment("统计类型")
    private String statType;

    @Size(max = 50, message = "统计分类长度不能超过50个字符")
    @Column(name = "stat_category", length = 50)
    @Comment("统计分类")
    private String statCategory;

    @Column(name = "stat_value", precision = 15, scale = 2)
    @Comment("统计值")
    private BigDecimal statValue;

    @Size(max = 20, message = "统计单位长度不能超过20个字符")
    @Column(name = "stat_unit", length = 20)
    @Comment("统计单位")
    private String statUnit;

    @Column(name = "stat_date")
    @Comment("统计日期")
    private LocalDateTime statDate;

    @Size(max = 20, message = "统计周期长度不能超过20个字符")
    @Column(name = "stat_period", length = 20)
    @Comment("统计周期")
    private String statPeriod;

    @Size(max = 500, message = "统计描述长度不能超过500个字符")
    @Column(name = "stat_description", length = 500)
    @Comment("统计描述")
    private String statDescription;

    @Column(name = "is_public")
    @Comment("是否公开")
    private Boolean isPublic = true;

    // Getters and Setters
    public String getStatName() {
        return statName;
    }

    public void setStatName(String statName) {
        this.statName = statName;
    }

    public String getStatType() {
        return statType;
    }

    public void setStatType(String statType) {
        this.statType = statType;
    }

    public String getStatCategory() {
        return statCategory;
    }

    public void setStatCategory(String statCategory) {
        this.statCategory = statCategory;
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
    
    // 添加缺失的方法
    public BigDecimal getValue() {
        return statValue;
    }
    
    public void setValue(BigDecimal value) {
        this.statValue = value;
    }
    
    public String getName() {
        return statName;
    }
    
    public void setName(String name) {
        this.statName = name;
    }
    
    public String getDescription() {
        return statDescription;
    }
    
    public void setDescription(String description) {
        this.statDescription = description;
    }
    
    public String getCategory() {
        return statCategory;
    }
    
    public void setCategory(String category) {
        this.statCategory = category;
    }
    
    public String getPeriod() {
        return statPeriod;
    }
    
    public void setPeriod(String period) {
        this.statPeriod = period;
    }
    
    public String getStatisticsType() {
        return statType;
    }
    
    public void setStatisticsType(String statisticsType) {
        this.statType = statisticsType;
    }
    
    public Integer getYear() {
        return statDate != null ? statDate.getYear() : null;
    }
    
    public Integer getMonth() {
        return statDate != null ? statDate.getMonthValue() : null;
    }
}
