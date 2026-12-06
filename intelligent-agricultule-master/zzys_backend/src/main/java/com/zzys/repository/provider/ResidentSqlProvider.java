package com.zzys.repository.provider;

import com.zzys.dto.request.ResidentQueryRequest;

public class ResidentSqlProvider {
    public String queryResidents(ResidentQueryRequest req) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT * FROM residents WHERE is_deleted=0");

        if (req.getName() != null && !req.getName().isEmpty()) {
            sql.append(" AND name LIKE CONCAT('%', #{name}, '%')");
        }
        if (req.getIdCard() != null && !req.getIdCard().isEmpty()) {
            sql.append(" AND id_card = #{idCard}");
        }
        if (req.getGender() != null) {
            sql.append(" AND gender = #{gender}");
        }
        if (req.getPhone() != null && !req.getPhone().isEmpty()) {
            sql.append(" AND phone LIKE CONCAT('%', #{phone}, '%')");
        }
        if (req.getVillage() != null && !req.getVillage().isEmpty()) {
            sql.append(" AND village LIKE CONCAT('%', #{village}, '%')");
        }
        if (req.getEducation() != null) {
            sql.append(" AND education = #{education}");
        }
        if (req.getMaritalStatus() != null) {
            sql.append(" AND marital_status = #{maritalStatus}");
        }
        if (req.getOccupation() != null) {
            sql.append(" AND occupation = #{occupation}");
        }
        if (req.getStartBirthDate() != null) {
            sql.append(" AND birth_date >= #{startBirthDate}");
        }
        if (req.getEndBirthDate() != null) {
            sql.append(" AND birth_date <= #{endBirthDate}");
        }

        // 防止SQL注入：限定可排序字段
        String sortBy = req.getSortBy();
        if (sortBy == null || sortBy.isEmpty()) {
            sortBy = "id";
        } else {
            switch (sortBy) {
                case "name":
                case "id_card":
                case "village":
                case "created_time":
                case "updated_time":
                case "birth_date":
                    break;
                default:
                    sortBy = "id";
            }
        }
        String sortDirection = (req.getSortDirection() != null && req.getSortDirection().equalsIgnoreCase("desc")) ? "DESC" : "ASC";
        sql.append(" ORDER BY ").append(sortBy).append(' ').append(sortDirection);

        int size = req.getSize() == null ? 10 : Math.max(1, Math.min(200, req.getSize()));
        int page = req.getPage() == null ? 0 : Math.max(0, req.getPage());
        sql.append(" LIMIT ").append(size).append(" OFFSET ").append(page);

        return sql.toString();
    }
}


