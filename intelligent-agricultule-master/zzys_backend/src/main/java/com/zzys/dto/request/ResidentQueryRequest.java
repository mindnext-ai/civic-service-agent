package com.zzys.dto.request;

import com.zzys.entity.Resident;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * 居民查询请求DTO
 */
@Schema(description = "居民查询请求")
public class ResidentQueryRequest {

    @Schema(description = "姓名", example = "张三")
    private String name;

    @Schema(description = "身份证号", example = "110101199001011234")
    private String idCard;

    @Schema(description = "性别", example = "MALE", allowableValues = {"MALE", "FEMALE", "UNKNOWN"})
    private Resident.Gender gender;

    @Schema(description = "手机号", example = "13800138000")
    private String phone;

    @Schema(description = "村庄", example = "下曲村")
    private String village;

    @Schema(description = "学历", example = "COLLEGE", allowableValues = {"PRIMARY", "JUNIOR", "SENIOR", "COLLEGE", "BACHELOR", "MASTER", "DOCTOR", "OTHER"})
    private Resident.Education education;

    @Schema(description = "婚姻状况", example = "MARRIED", allowableValues = {"SINGLE", "MARRIED", "DIVORCED", "WIDOWED", "OTHER"})
    private Resident.MaritalStatus maritalStatus;

    @Schema(description = "职业", example = "FARMER", allowableValues = {"FARMER", "WORKER", "TEACHER", "DOCTOR", "ENGINEER", "BUSINESS", "STUDENT", "RETIRED", "UNEMPLOYED", "OTHER"})
    private Resident.Occupation occupation;

    @Schema(description = "开始出生日期", example = "1990-01-01 00:00:00")
    private LocalDateTime startBirthDate;

    @Schema(description = "结束出生日期", example = "2000-12-31 23:59:59")
    private LocalDateTime endBirthDate;

    @Schema(description = "页码", example = "1")
    private Integer page = 1;

    @Schema(description = "每页大小", example = "10")
    private Integer size = 10;

    @Schema(description = "排序字段", example = "createdTime")
    private String sortBy = "createdTime";

    @Schema(description = "排序方向", example = "DESC", allowableValues = {"ASC", "DESC"})
    private String sortDirection = "DESC";

    // Constructors
    public ResidentQueryRequest() {
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public Resident.Gender getGender() {
        return gender;
    }

    public void setGender(Resident.Gender gender) {
        this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getVillage() {
        return village;
    }

    public void setVillage(String village) {
        this.village = village;
    }

    public Resident.Education getEducation() {
        return education;
    }

    public void setEducation(Resident.Education education) {
        this.education = education;
    }

    public Resident.MaritalStatus getMaritalStatus() {
        return maritalStatus;
    }

    public void setMaritalStatus(Resident.MaritalStatus maritalStatus) {
        this.maritalStatus = maritalStatus;
    }

    public Resident.Occupation getOccupation() {
        return occupation;
    }

    public void setOccupation(Resident.Occupation occupation) {
        this.occupation = occupation;
    }

    public LocalDateTime getStartBirthDate() {
        return startBirthDate;
    }

    public void setStartBirthDate(LocalDateTime startBirthDate) {
        this.startBirthDate = startBirthDate;
    }

    public LocalDateTime getEndBirthDate() {
        return endBirthDate;
    }

    public void setEndBirthDate(LocalDateTime endBirthDate) {
        this.endBirthDate = endBirthDate;
    }

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    public String getSortBy() {
        return sortBy;
    }

    public void setSortBy(String sortBy) {
        this.sortBy = sortBy;
    }

    public String getSortDirection() {
        return sortDirection;
    }

    public void setSortDirection(String sortDirection) {
        this.sortDirection = sortDirection;
    }

    @Override
    public String toString() {
        return "ResidentQueryRequest{" +
                "name='" + name + '\'' +
                ", idCard='" + idCard + '\'' +
                ", gender=" + gender +
                ", phone='" + phone + '\'' +
                ", village='" + village + '\'' +
                ", education=" + education +
                ", maritalStatus=" + maritalStatus +
                ", occupation=" + occupation +
                ", page=" + page +
                ", size=" + size +
                '}';
    }
}
