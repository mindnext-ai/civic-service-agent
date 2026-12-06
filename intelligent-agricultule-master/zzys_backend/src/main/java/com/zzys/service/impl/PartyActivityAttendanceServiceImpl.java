package com.zzys.service.impl;

import com.zzys.entity.PartyActivityAttendance;
import com.zzys.repository.PartyActivityAttendanceMapper;
import com.zzys.service.PartyActivityAttendanceService;
import com.zzys.utils.GetCurrentUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class PartyActivityAttendanceServiceImpl implements PartyActivityAttendanceService {

    @Autowired
    private PartyActivityAttendanceMapper attendanceMapper;

    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;

    @Override
    public List<PartyActivityAttendance> getAttendanceListByActivityId(Long activityId) {
        return attendanceMapper.selectAttendanceByActivityId(activityId);
    }

    @Override
    public boolean saveAttendance(PartyActivityAttendance attendance) {
        try {
            attendance.setUpdateTime(LocalDateTime.now());
            attendance.setUpdateBy(getCurrentUserUtils.getCurrentUser().getUsername());

            if (attendance.getId() == null) {
                // 新建
                attendance.setCreateTime(LocalDateTime.now());
                attendance.setCreateBy(getCurrentUserUtils.getCurrentUser().getUsername());
                attendance.setDeleted(0);
                
                // 如果是已出席状态，设置签到时间
                if ("present".equals(attendance.getAttendanceStatus()) && attendance.getAttendanceTime() == null) {
                    attendance.setAttendanceTime(LocalDateTime.now());
                }
                
                int result = attendanceMapper.insertAttendance(attendance);
                return result > 0;
            } else {
                // 更新
                int result = attendanceMapper.updateAttendance(attendance);
                return result > 0;
            }
        } catch (Exception e) {
            System.err.println("保存考勤记录失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean batchSaveAttendance(Long activityId, List<PartyActivityAttendance> attendanceList) {
        try {
            // 先删除该活动的所有考勤记录
            attendanceMapper.deleteAttendanceByActivityId(activityId);

            // 批量插入新记录
            String username = getCurrentUserUtils.getCurrentUser().getUsername();
            LocalDateTime now = LocalDateTime.now();
            
            for (PartyActivityAttendance attendance : attendanceList) {
                attendance.setActivityId(activityId);
                attendance.setCreateTime(now);
                attendance.setUpdateTime(now);
                attendance.setCreateBy(username);
                attendance.setUpdateBy(username);
                attendance.setDeleted(0);
                
                if ("present".equals(attendance.getAttendanceStatus()) && attendance.getAttendanceTime() == null) {
                    attendance.setAttendanceTime(now);
                }
                
                attendanceMapper.insertAttendance(attendance);
            }
            
            return true;
        } catch (Exception e) {
            System.err.println("批量保存考勤记录失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteAttendance(Long id) {
        try {
            int result = attendanceMapper.deleteAttendance(id);
            return result > 0;
        } catch (Exception e) {
            System.err.println("删除考勤记录失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Map<String, Object> getAttendanceStatistics(Long activityId) {
        try {
            Map<String, Object> stats = attendanceMapper.getAttendanceStatistics(activityId);
            
            long total = ((Number) stats.get("totalCount")).longValue();
            long present = ((Number) stats.get("presentCount")).longValue();
            
            if (total > 0) {
                double rate = (present * 100.0 / total);
                stats.put("attendanceRate", Math.round(rate * 100) / 100.0);
            } else {
                stats.put("attendanceRate", 0.0);
            }
            
            return stats;
        } catch (Exception e) {
            System.err.println("获取考勤统计失败: " + e.getMessage());
            e.printStackTrace();
            return new HashMap<>();
        }
    }
}

