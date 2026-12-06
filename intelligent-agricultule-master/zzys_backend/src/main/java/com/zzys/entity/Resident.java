package com.zzys.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.Comment;

import java.time.LocalDateTime;

/**
 * 居民实体类
 */
@Entity
@Table(name = "residents", indexes = {
    @Index(name = "idx_name", columnList = "name"),
    @Index(name = "idx_id_card", columnList = "id_card"),
    @Index(name = "idx_phone", columnList = "phone"),
    @Index(name = "idx_village", columnList = "village")
})
@Comment("居民表")
public class Resident extends BaseEntity {

    @NotBlank(message = "姓名不能为空")
    @Size(max = 50, message = "姓名长度不能超过50个字符")
    @Column(name = "name", nullable = false, length = 50)
    @Comment("姓名")
    private String name;

    @NotBlank(message = "身份证号不能为空")
    @Size(max = 18, message = "身份证号长度不能超过18个字符")
    @Column(name = "id_card", unique = true, nullable = false, length = 18)
    @Comment("身份证号")
    private String idCard;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", nullable = false, length = 10)
    @Comment("性别")
    private Gender gender;

    @Column(name = "birth_date")
    @Comment("出生日期")
    private LocalDateTime birthDate;

    @Size(max = 20, message = "手机号长度不能超过20个字符")
    @Column(name = "phone", length = 20)
    @Comment("手机号")
    private String phone;

    @Size(max = 200, message = "地址长度不能超过200个字符")
    @Column(name = "address", length = 200)
    @Comment("地址")
    private String address;

    @Size(max = 50, message = "村庄长度不能超过50个字符")
    @Column(name = "village", length = 50)
    @Comment("所属村庄")
    private String village;

    @Enumerated(EnumType.STRING)
    @Column(name = "education", length = 20)
    @Comment("学历")
    private Education education;

    @Enumerated(EnumType.STRING)
    @Column(name = "marital_status", length = 20)
    @Comment("婚姻状况")
    private MaritalStatus maritalStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "occupation", length = 50)
    @Comment("职业")
    private Occupation occupation;

    @Size(max = 500, message = "备注长度不能超过500个字符")
    @Column(name = "remark", length = 500)
    @Comment("备注")
    private String remark;

    // 性别枚举
    public enum Gender {
        MALE("男"),
        FEMALE("女"),
        UNKNOWN("未知");

        private final String description;

        Gender(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    // 学历枚举
    public enum Education {
        PRIMARY("小学"),
        JUNIOR("初中"),
        SENIOR("高中"),
        COLLEGE("大专"),
        BACHELOR("本科"),
        MASTER("硕士"),
        DOCTOR("博士"),
        OTHER("其他");

        private final String description;

        Education(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    // 婚姻状况枚举
    public enum MaritalStatus {
        SINGLE("未婚"),
        MARRIED("已婚"),
        DIVORCED("离异"),
        WIDOWED("丧偶"),
        OTHER("其他");

        private final String description;

        MaritalStatus(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    // 职业枚举
    public enum Occupation {
        FARMER("农民"),
        WORKER("工人"),
        TEACHER("教师"),
        DOCTOR("医生"),
        ENGINEER("工程师"),
        BUSINESS("商人"),
        STUDENT("学生"),
        RETIRED("退休"),
        UNEMPLOYED("失业"),
        OTHER("其他");

        private final String description;

        Occupation(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    // Constructors
    public Resident() {
    }

    public Resident(String name, String idCard, Gender gender) {
        this.name = name;
        this.idCard = idCard;
        this.gender = gender;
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

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public LocalDateTime getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDateTime birthDate) {
        this.birthDate = birthDate;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getVillage() {
        return village;
    }

    public void setVillage(String village) {
        this.village = village;
    }

    public Education getEducation() {
        return education;
    }

    public void setEducation(Education education) {
        this.education = education;
    }

    public MaritalStatus getMaritalStatus() {
        return maritalStatus;
    }

    public void setMaritalStatus(MaritalStatus maritalStatus) {
        this.maritalStatus = maritalStatus;
    }

    public Occupation getOccupation() {
        return occupation;
    }

    public void setOccupation(Occupation occupation) {
        this.occupation = occupation;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    // 手动添加getId方法以确保编译通过
    public Long getId() {
        return super.getId();
    }
    
    @Override
    public String toString() {
        return "Resident{" +
                "id=" + getId() +
                ", name='" + name + '\'' +
                ", idCard='" + idCard + '\'' +
                ", gender=" + gender +
                ", village='" + village + '\'' +
                ", createdTime=" + getCreatedTime() +
                '}';
    }
}
