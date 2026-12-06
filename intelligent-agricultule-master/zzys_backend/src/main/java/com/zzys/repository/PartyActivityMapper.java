package com.zzys.repository;

import com.zzys.entity.PartyActivity;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface PartyActivityMapper {

    @Select("<script>" +
            "SELECT id, title, category, description, start_date, start_time, end_time, location, " +
            "organizer, organizer_phone, total_members, status, publish_date, complete_date, " +
            "cancel_date, cancel_reason, attendees, attendance_rate, summary, photos, remarks, " +
            "create_time, update_time, create_by, update_by, deleted " +
            "FROM party_activity " +
            "WHERE deleted = 0 " +
            "<if test='params.keyword != null and params.keyword != \"\"'>" +
            "AND (title LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR description LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR organizer LIKE CONCAT('%', #{params.keyword}, '%')) " +
            "</if>" +
            "<if test='params.category != null and params.category != \"\" and params.category != \"all\"'>" +
            "AND category = #{params.category} " +
            "</if>" +
            "<if test='params.status != null and params.status != \"\" and params.status != \"all\"'>" +
            "AND status = #{params.status} " +
            "</if>" +
            "<if test='params.location != null and params.location != \"\" and params.location != \"all\"'>" +
            "AND location = #{params.location} " +
            "</if>" +
            "<if test='params.startDate != null and params.startDate != \"\"'>" +
            "AND start_date >= #{params.startDate} " +
            "</if>" +
            "<if test='params.endDate != null and params.endDate != \"\"'>" +
            "AND start_date &lt;= #{params.endDate} " +
            "</if>" +
            "ORDER BY start_date DESC, create_time DESC " +
            "LIMIT #{offset}, #{limit}" +
            "</script>")
    List<PartyActivity> selectPartyActivityList(@Param("params") Map<String, Object> params,
                                                @Param("offset") int offset,
                                                @Param("limit") int limit);

    @Select("<script>" +
            "SELECT COUNT(*) FROM party_activity " +
            "WHERE deleted = 0 " +
            "<if test='params.keyword != null and params.keyword != \"\"'>" +
            "AND (title LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR description LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR organizer LIKE CONCAT('%', #{params.keyword}, '%')) " +
            "</if>" +
            "<if test='params.category != null and params.category != \"\" and params.category != \"all\"'>" +
            "AND category = #{params.category} " +
            "</if>" +
            "<if test='params.status != null and params.status != \"\" and params.status != \"all\"'>" +
            "AND status = #{params.status} " +
            "</if>" +
            "<if test='params.location != null and params.location != \"\" and params.location != \"all\"'>" +
            "AND location = #{params.location} " +
            "</if>" +
            "<if test='params.startDate != null and params.startDate != \"\"'>" +
            "AND start_date >= #{params.startDate} " +
            "</if>" +
            "<if test='params.endDate != null and params.endDate != \"\"'>" +
            "AND start_date &lt;= #{params.endDate} " +
            "</if>" +
            "</script>")
    int countPartyActivities(@Param("params") Map<String, Object> params);

    @Select("SELECT id, title, category, description, start_date, start_time, end_time, location, " +
            "organizer, organizer_phone, total_members, status, publish_date, complete_date, " +
            "cancel_date, cancel_reason, attendees, attendance_rate, summary, photos, remarks, " +
            "create_time, update_time, create_by, update_by, deleted " +
            "FROM party_activity WHERE id = #{id} AND deleted = 0")
    PartyActivity selectPartyActivityById(@Param("id") Long id);

    @Insert("INSERT INTO party_activity (title, category, description, start_date, start_time, end_time, " +
            "location, organizer, organizer_phone, total_members, status, publish_date, " +
            "attendees, attendance_rate, summary, photos, remarks, " +
            "create_time, update_time, create_by, update_by, deleted) " +
            "VALUES (#{title}, #{category}, #{description}, #{startDate}, #{startTime}, #{endTime}, " +
            "#{location}, #{organizer}, #{organizerPhone}, #{totalMembers}, #{status}, #{publishDate}, " +
            "#{attendees}, #{attendanceRate}, #{summary}, #{photos}, #{remarks}, " +
            "#{createTime}, #{updateTime}, #{createBy}, #{updateBy}, 0)")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertPartyActivity(PartyActivity activity);

    @Update("UPDATE party_activity SET " +
            "title = #{title}, category = #{category}, description = #{description}, " +
            "start_date = #{startDate}, start_time = #{startTime}, end_time = #{endTime}, " +
            "location = #{location}, organizer = #{organizer}, organizer_phone = #{organizerPhone}, " +
            "total_members = #{totalMembers}, status = #{status}, " +
            "complete_date = #{completeDate}, cancel_date = #{cancelDate}, cancel_reason = #{cancelReason}, " +
            "attendees = #{attendees}, attendance_rate = #{attendanceRate}, summary = #{summary}, " +
            "photos = #{photos}, remarks = #{remarks}, " +
            "update_time = #{updateTime}, update_by = #{updateBy} " +
            "WHERE id = #{id} AND deleted = 0")
    int updatePartyActivity(PartyActivity activity);

    @Update("UPDATE party_activity SET deleted = 1, update_time = NOW() WHERE id = #{id}")
    int deletePartyActivity(@Param("id") Long id);

    @Select("SELECT " +
            "COUNT(*) as totalActivities, " +
            "SUM(CASE WHEN status = 'completed' THEN 1 ELSE 0 END) as completedActivities, " +
            "SUM(CASE WHEN status = 'upcoming' THEN 1 ELSE 0 END) as upcomingActivities, " +
            "SUM(CASE WHEN status = 'ongoing' THEN 1 ELSE 0 END) as ongoingActivities, " +
            "SUM(CASE WHEN status = 'canceled' THEN 1 ELSE 0 END) as canceledActivities, " +
            "AVG(CASE WHEN status = 'completed' AND attendance_rate IS NOT NULL THEN attendance_rate ELSE NULL END) as avgAttendanceRate, " +
            "SUM(CASE WHEN YEAR(start_date) = YEAR(CURDATE()) THEN 1 ELSE 0 END) as thisYearActivities " +
            "FROM party_activity WHERE deleted = 0")
    Map<String, Object> getPartyActivityStatistics();
}

