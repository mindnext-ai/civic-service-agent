package com.zzys.repository;

import com.zzys.entity.PartyActivityAttendance;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PartyActivityAttendanceMapper {

    @Select("SELECT id, activity_id, member_id, member_name, member_branch, " +
            "attendance_status, attendance_time, leave_reason, remarks, " +
            "create_time, update_time, create_by, update_by, deleted " +
            "FROM party_activity_attendance " +
            "WHERE activity_id = #{activityId} AND deleted = 0 " +
            "ORDER BY attendance_status, member_name")
    List<PartyActivityAttendance> selectAttendanceByActivityId(@Param("activityId") Long activityId);

    @Select("SELECT id, activity_id, member_id, member_name, member_branch, " +
            "attendance_status, attendance_time, leave_reason, remarks, " +
            "create_time, update_time, create_by, update_by, deleted " +
            "FROM party_activity_attendance " +
            "WHERE id = #{id} AND deleted = 0")
    PartyActivityAttendance selectAttendanceById(@Param("id") Long id);

    @Insert("INSERT INTO party_activity_attendance (activity_id, member_id, member_name, member_branch, " +
            "attendance_status, attendance_time, leave_reason, remarks, " +
            "create_time, update_time, create_by, update_by, deleted) " +
            "VALUES (#{activityId}, #{memberId}, #{memberName}, #{memberBranch}, " +
            "#{attendanceStatus}, #{attendanceTime}, #{leaveReason}, #{remarks}, " +
            "#{createTime}, #{updateTime}, #{createBy}, #{updateBy}, 0)")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertAttendance(PartyActivityAttendance attendance);

    @Update("UPDATE party_activity_attendance SET " +
            "attendance_status = #{attendanceStatus}, " +
            "attendance_time = #{attendanceTime}, " +
            "leave_reason = #{leaveReason}, " +
            "remarks = #{remarks}, " +
            "update_time = #{updateTime}, " +
            "update_by = #{updateBy} " +
            "WHERE id = #{id} AND deleted = 0")
    int updateAttendance(PartyActivityAttendance attendance);

    @Update("UPDATE party_activity_attendance SET deleted = 1, update_time = NOW() WHERE id = #{id}")
    int deleteAttendance(@Param("id") Long id);

    @Update("UPDATE party_activity_attendance SET deleted = 1, update_time = NOW() WHERE activity_id = #{activityId}")
    int deleteAttendanceByActivityId(@Param("activityId") Long activityId);

    @Select("SELECT " +
            "SUM(CASE WHEN attendance_status = 'present' THEN 1 ELSE 0 END) as presentCount, " +
            "SUM(CASE WHEN attendance_status = 'absent' THEN 1 ELSE 0 END) as absentCount, " +
            "SUM(CASE WHEN attendance_status = 'leave' THEN 1 ELSE 0 END) as leaveCount, " +
            "COUNT(*) as totalCount " +
            "FROM party_activity_attendance " +
            "WHERE activity_id = #{activityId} AND deleted = 0")
    java.util.Map<String, Object> getAttendanceStatistics(@Param("activityId") Long activityId);
}

