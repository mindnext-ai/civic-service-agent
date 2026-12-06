package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 留守儿童信息实体类
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("left_behind_child")
public class LeftBehindChild {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("name")
    private String name;

    @TableField("gender")
    private String gender;

    @TableField("age")
    private Integer age;

    @TableField("birthdate")
    private String birthdate;

    @TableField("id_number")
    private String idNumber;

    @TableField("registered_address")
    private String registeredAddress;

    @TableField("address")
    private String address;

    @TableField("phone")
    private String phone;

    @TableField("photo")
    private String photo;

    @TableField("school_name")
    private String schoolName;

    @TableField("grade")
    private String grade;

    @TableField("class_name")
    private String className;

    @TableField("guardian_name")
    private String guardianName;

    @TableField("guardian_relation")
    private String guardianRelation;

    @TableField("guardian_phone")
    private String guardianPhone;

    @TableField("father_name")
    private String fatherName;

    @TableField("father_phone")
    private String fatherPhone;

    @TableField("father_location")
    private String fatherLocation;

    @TableField("mother_name")
    private String motherName;

    @TableField("mother_phone")
    private String motherPhone;

    @TableField("mother_location")
    private String motherLocation;

    @TableField("attention_level")
    private String attentionLevel;

    @TableField("attention_reason")
    private String attentionReason;

    @TableField("support_person")
    private String supportPerson;

    @TableField("support_person_phone")
    private String supportPersonPhone;

    @TableField("remarks")
    private String remarks;

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField("create_by")
    private String createBy;

    @TableField("update_by")
    private String updateBy;

    @TableLogic
    @TableField("deleted")
    private Integer deleted;

    /**
     * 村庄ID
     */
    @TableField("village_id")
    private Long villageId;
}
