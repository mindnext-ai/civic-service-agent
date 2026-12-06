package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("upload_file") // 对应数据库表名
public class UploadFile {

    @TableId(value = "id", type = IdType.AUTO) // 主键注解，自动递增
    private Integer id; // 主键id

    @TableField("name") // 字段映射
    private String name; // 文件名

    @TableField("user_name") // 字段映射
    private String userName; // 上传人

    @TableField("create_time") // 字段映射
    private LocalDateTime createTime; // 上传时间

    @TableField("address") // 字段映射
    private String address; // 文件存储路径

    @TableField("authority") // 字段映射
    private String authority; // 查看所需权限 （all||具体六个部门....）
}
