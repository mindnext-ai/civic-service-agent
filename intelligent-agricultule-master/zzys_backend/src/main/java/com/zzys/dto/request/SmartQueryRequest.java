package com.zzys.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 智能查询请求DTO
 */
@Schema(description = "智能查询请求")
public class SmartQueryRequest {

    @NotBlank(message = "查询内容不能为空")
    @Size(max = 500, message = "查询内容长度不能超过500个字符")
    @Schema(description = "查询内容", example = "查询所有男性居民", required = true)
    private String query;

    @Schema(description = "查询类型", example = "RESIDENT", allowableValues = {"RESIDENT", "HOUSEHOLD", "USER", "ALL"})
    private QueryType queryType = QueryType.ALL;

    @Schema(description = "页码", example = "1")
    private Integer page = 1;

    @Schema(description = "每页大小", example = "10")
    private Integer size = 10;

    @Schema(description = "是否启用智能解析", example = "true")
    private Boolean enableSmartParse = true;

    @Schema(description = "查询字段", example = "name,idCard,phone")
    private String fields;

    @Schema(description = "排序字段", example = "createdTime")
    private String sortBy = "createdTime";

    @Schema(description = "排序方向", example = "DESC", allowableValues = {"ASC", "DESC"})
    private String sortDirection = "DESC";

    // 查询类型枚举
    public enum QueryType {
        RESIDENT("居民"),
        HOUSEHOLD("农户"),
        USER("用户"),
        ALL("全部");

        private final String description;

        QueryType(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    // Constructors
    public SmartQueryRequest() {
    }

    public SmartQueryRequest(String query) {
        this.query = query;
    }

    public SmartQueryRequest(String query, QueryType queryType) {
        this.query = query;
        this.queryType = queryType;
    }

    // Getters and Setters
    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    public QueryType getQueryType() {
        return queryType;
    }

    public void setQueryType(QueryType queryType) {
        this.queryType = queryType;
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

    public Boolean getEnableSmartParse() {
        return enableSmartParse;
    }

    public void setEnableSmartParse(Boolean enableSmartParse) {
        this.enableSmartParse = enableSmartParse;
    }

    public String getFields() {
        return fields;
    }

    public void setFields(String fields) {
        this.fields = fields;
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
        return "SmartQueryRequest{" +
                "query='" + query + '\'' +
                ", queryType=" + queryType +
                ", page=" + page +
                ", size=" + size +
                ", enableSmartParse=" + enableSmartParse +
                ", fields='" + fields + '\'' +
                '}';
    }
}
