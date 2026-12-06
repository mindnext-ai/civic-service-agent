package com.zzys.service;

import com.zzys.entity.PartyActivityAttendance;
import java.util.List;
import java.util.Map;

/**
 * 活动考勤管理服务接口
 */
public interface PartyActivityAttendanceService {

    /**
     * 根据活动ID获取考勤列表
     */
    List<PartyActivityAttendance> getAttendanceListByActivityId(Long activityId);

    /**
     * 创建或更新考勤记录
     */
    boolean saveAttendance(PartyActivityAttendance attendance);

    /**
     * 批量保存考勤记录
     */
    boolean batchSaveAttendance(Long activityId, List<PartyActivityAttendance> attendanceList);

    /**
     * 删除考勤记录
     */
    boolean deleteAttendance(Long id);

    /**
     * 获取考勤统计信息
     */
    Map<String, Object> getAttendanceStatistics(Long activityId);
}

