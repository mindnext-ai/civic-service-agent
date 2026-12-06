package com.zzys.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.Comment;

import java.math.BigDecimal;

/**
 * 村庄信息实体类
 */
@Entity
@Table(name = "village_info", indexes = {
    @Index(name = "idx_village_name", columnList = "village_name"),
    @Index(name = "idx_village_code", columnList = "village_code"),
    @Index(name = "idx_town_id", columnList = "town_id")
})
@Comment("村庄信息表")
public class VillageInfo extends BaseEntity {

    @NotBlank(message = "村庄名称不能为空")
    @Size(max = 100, message = "村庄名称长度不能超过100个字符")
    @Column(name = "village_name", nullable = false, length = 100)
    @Comment("村庄名称")
    private String villageName;

    @Size(max = 20, message = "村庄编码长度不能超过20个字符")
    @Column(name = "village_code", length = 20)
    @Comment("村庄编码")
    private String villageCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "village_type", nullable = false, length = 20)
    @Comment("村庄类型：行政村/自然村")
    private VillageType villageType;

    @Size(max = 50, message = "村庄负责人长度不能超过50个字符")
    @Column(name = "village_leader", length = 50)
    @Comment("村庄负责人")
    private String villageLeader;

    @Size(max = 20, message = "负责人电话长度不能超过20个字符")
    @Column(name = "leader_phone", length = 20)
    @Comment("负责人电话")
    private String leaderPhone;

    @Column(name = "population")
    @Comment("人口数量")
    private Integer population;

    @Column(name = "household_count")
    @Comment("户数")
    private Integer householdCount;

    @Column(name = "area", precision = 10, scale = 2)
    @Comment("村庄面积（平方公里）")
    private BigDecimal area;

    @Column(name = "arable_land", precision = 10, scale = 2)
    @Comment("耕地面积（亩）")
    private BigDecimal arableLand;

    @Column(name = "forest_land", precision = 10, scale = 2)
    @Comment("林地面积（亩）")
    private BigDecimal forestLand;

    @Column(name = "water_area", precision = 10, scale = 2)
    @Comment("水域面积（亩）")
    private BigDecimal waterArea;

    @Column(name = "annual_income", precision = 15, scale = 2)
    @Comment("年收入（元）")
    private BigDecimal annualIncome;

    @Column(name = "per_capita_income", precision = 10, scale = 2)
    @Comment("人均收入（元）")
    private BigDecimal perCapitaIncome;

    @Size(max = 200, message = "主要产业长度不能超过200个字符")
    @Column(name = "main_industry", length = 200)
    @Comment("主要产业")
    private String mainIndustry;

    @Size(max = 200, message = "特色产品长度不能超过200个字符")
    @Column(name = "specialty_products", length = 200)
    @Comment("特色产品")
    private String specialtyProducts;

    @Size(max = 50, message = "村支书长度不能超过50个字符")
    @Column(name = "party_secretary", length = 50)
    @Comment("村支书")
    private String partySecretary;

    @Size(max = 500, message = "村庄简介长度不能超过500个字符")
    @Column(name = "description", length = 500)
    @Comment("村庄简介")
    private String description;

    @Size(max = 200, message = "地理位置长度不能超过200个字符")
    @Column(name = "location", length = 200)
    @Comment("地理位置")
    private String location;

    @Column(name = "longitude", precision = 10, scale = 6)
    @Comment("经度")
    private BigDecimal longitude;

    @Column(name = "latitude", precision = 10, scale = 6)
    @Comment("纬度")
    private BigDecimal latitude;

    @Column(name = "town_id")
    @Comment("所属乡镇ID")
    private Long townId;

    @Size(max = 100, message = "邮政编码长度不能超过100个字符")
    @Column(name = "postal_code", length = 100)
    @Comment("邮政编码")
    private String postalCode;

    @Size(max = 500, message = "备注长度不能超过500个字符")
    @Column(name = "remark", length = 500)
    @Comment("备注")
    private String remark;

    // 村庄类型枚举
    public enum VillageType {
        ADMINISTRATIVE("行政村"),
        NATURAL("自然村");

        private final String description;

        VillageType(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    // Constructors
    public VillageInfo() {
    }

    public VillageInfo(String villageName, VillageType villageType) {
        this.villageName = villageName;
        this.villageType = villageType;
    }

    // Getters and Setters
    public String getVillageName() {
        return villageName;
    }

    public void setVillageName(String villageName) {
        this.villageName = villageName;
    }

    public String getVillageCode() {
        return villageCode;
    }

    public void setVillageCode(String villageCode) {
        this.villageCode = villageCode;
    }

    public VillageType getVillageType() {
        return villageType;
    }

    public void setVillageType(VillageType villageType) {
        this.villageType = villageType;
    }

    public String getVillageLeader() {
        return villageLeader;
    }

    public void setVillageLeader(String villageLeader) {
        this.villageLeader = villageLeader;
    }

    public String getLeaderPhone() {
        return leaderPhone;
    }

    public void setLeaderPhone(String leaderPhone) {
        this.leaderPhone = leaderPhone;
    }

    public Integer getPopulation() {
        return population;
    }

    public void setPopulation(Integer population) {
        this.population = population;
    }

    public Integer getHouseholdCount() {
        return householdCount;
    }

    public void setHouseholdCount(Integer householdCount) {
        this.householdCount = householdCount;
    }

    public BigDecimal getArableLand() {
        return arableLand;
    }

    public void setArableLand(BigDecimal arableLand) {
        this.arableLand = arableLand;
    }

    public BigDecimal getForestLand() {
        return forestLand;
    }

    public void setForestLand(BigDecimal forestLand) {
        this.forestLand = forestLand;
    }

    public BigDecimal getWaterArea() {
        return waterArea;
    }

    public void setWaterArea(BigDecimal waterArea) {
        this.waterArea = waterArea;
    }

    public BigDecimal getAnnualIncome() {
        return annualIncome;
    }

    public void setAnnualIncome(BigDecimal annualIncome) {
        this.annualIncome = annualIncome;
    }

    public String getMainIndustry() {
        return mainIndustry;
    }

    public void setMainIndustry(String mainIndustry) {
        this.mainIndustry = mainIndustry;
    }

    public String getSpecialtyProducts() {
        return specialtyProducts;
    }

    public void setSpecialtyProducts(String specialtyProducts) {
        this.specialtyProducts = specialtyProducts;
    }

    public String getPartySecretary() {
        return partySecretary;
    }

    public void setPartySecretary(String partySecretary) {
        this.partySecretary = partySecretary;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public BigDecimal getArea() {
        return area;
    }

    public void setArea(BigDecimal area) {
        this.area = area;
    }

    public BigDecimal getPerCapitaIncome() {
        return perCapitaIncome;
    }

    public void setPerCapitaIncome(BigDecimal perCapitaIncome) {
        this.perCapitaIncome = perCapitaIncome;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    public BigDecimal getLatitude() {
        return latitude;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public Long getTownId() {
        return townId;
    }

    public void setTownId(Long townId) {
        this.townId = townId;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    @Override
    public String toString() {
        return "VillageInfo{" +
                "id=" + getId() +
                ", villageName='" + villageName + '\'' +
                ", villageCode='" + villageCode + '\'' +
                ", villageType=" + villageType +
                ", villageLeader='" + villageLeader + '\'' +
                ", population=" + population +
                ", createdTime=" + getCreatedTime() +
                '}';
    }
}