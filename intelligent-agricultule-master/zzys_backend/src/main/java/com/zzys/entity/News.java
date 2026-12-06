package com.zzys.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

/**
 * 新闻实体类
 *
 * @author zzys
 * @since 2025-01-XX
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("sys_news")
public class News {

    /**
     * 新闻ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 新闻标题
     */
    @NotBlank(message = "新闻标题不能为空")
    @TableField("title")
    private String title;

    /**
     * 新闻日期 (前端显示格式: 2025-04-14)
     */
    @TableField("date")
    private String date;

    /**
     * 新闻分类 (国务院、省政府、市政府、文水要闻、公示公告)
     */
    @NotBlank(message = "新闻分类不能为空")
    @TableField("category")
    private String category;

    /**
     * 新闻内容 (可选，用于详情页)
     */
    @TableField("content")
    private String content;

    /**
     * 新闻摘要 (可选)
     */
    @TableField("summary")
    private String summary;

    /**
     * 封面图片URL (可选)
     */
    @TableField("cover_image")
    private String coverImage;

    /**
     * 阅读次数
     */
    @TableField("view_count")
    private Integer viewCount;

    /**
     * 是否置顶 (0-否, 1-是)
     */
    @TableField("is_top")
    private Integer isTop;

    /**
     * 状态 (0-禁用, 1-启用)
     */
    @TableField("status")
    private Integer status;

    /**
     * 排序权重
     */
    @TableField("sort_weight")
    private Integer sortWeight;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 创建人ID
     */
    @TableField(value = "create_by", fill = FieldFill.INSERT)
    private Long createBy;

    /**
     * 更新人ID
     */
    @TableField(value = "update_by", fill = FieldFill.INSERT_UPDATE)
    private Long updateBy;

    /**
     * 逻辑删除标志 (0-未删除, 1-已删除)
     */
    @TableLogic
    @TableField("deleted")
    private Integer deleted;
}