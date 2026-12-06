package com.zzys.service.impl;

import com.zzys.entity.PartyActivity;
import com.zzys.repository.PartyActivityMapper;
import com.zzys.service.PartyActivityService;
import com.zzys.utils.GetCurrentUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class PartyActivityServiceImpl implements PartyActivityService {

    @Autowired
    private PartyActivityMapper partyActivityMapper;

    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;

    @Override
    public Map<String, Object> getPartyActivityPage(int page, int pageSize, Map<String, Object> params) {
        int offset = (page - 1) * pageSize;
        List<PartyActivity> records = partyActivityMapper.selectPartyActivityList(params, offset, pageSize);
        int total = partyActivityMapper.countPartyActivities(params);

        Map<String, Object> result = new HashMap<>();
        result.put("list", records);
        result.put("total", total);
        result.put("current", page);
        result.put("size", pageSize);
        result.put("pages", (total + pageSize - 1) / pageSize);

        return result;
    }

    @Override
    public PartyActivity getPartyActivityById(Long id) {
        return partyActivityMapper.selectPartyActivityById(id);
    }

    @Override
    public boolean createPartyActivity(PartyActivity activity) {
        try {
            activity.setCreateTime(LocalDateTime.now());
            activity.setUpdateTime(LocalDateTime.now());
            activity.setCreateBy(getCurrentUserUtils.getCurrentUser().getUsername());
            activity.setUpdateBy(getCurrentUserUtils.getCurrentUser().getUsername());
            activity.setDeleted(0);

            // 设置默认值
            if (activity.getStatus() == null || activity.getStatus().isEmpty()) {
                activity.setStatus("upcoming");
            }
            if (activity.getTotalMembers() == null) {
                activity.setTotalMembers(0);
            }
            if (activity.getAttendees() == null) {
                activity.setAttendees(0);
            }
            if (activity.getAttendanceRate() == null) {
                activity.setAttendanceRate(BigDecimal.ZERO);
            }

            // 设置发布日期
            if (activity.getPublishDate() == null || activity.getPublishDate().isEmpty()) {
                activity.setPublishDate(LocalDate.now().toString());
            }

            int result = partyActivityMapper.insertPartyActivity(activity);
            return result > 0;
        } catch (Exception e) {
            System.err.println("创建活动失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updatePartyActivity(PartyActivity activity) {
        try {
            activity.setUpdateTime(LocalDateTime.now());
            activity.setUpdateBy(getCurrentUserUtils.getCurrentUser().getUsername());

            // 如果状态变为已完成，设置完成日期
            if ("completed".equals(activity.getStatus()) && activity.getCompleteDate() == null) {
                activity.setCompleteDate(LocalDate.now().toString());
            }

            // 如果状态变为已取消，设置取消日期
            if ("canceled".equals(activity.getStatus()) && activity.getCancelDate() == null) {
                activity.setCancelDate(LocalDate.now().toString());
            }

            // 计算出席率
            if (activity.getTotalMembers() != null && activity.getTotalMembers() > 0
                    && activity.getAttendees() != null) {
                BigDecimal rate = new BigDecimal(activity.getAttendees())
                        .divide(new BigDecimal(activity.getTotalMembers()), 4, BigDecimal.ROUND_HALF_UP)
                        .multiply(new BigDecimal(100));
                activity.setAttendanceRate(rate);
            }

            int result = partyActivityMapper.updatePartyActivity(activity);
            return result > 0;
        } catch (Exception e) {
            System.err.println("更新活动失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deletePartyActivity(Long id) {
        try {
            int result = partyActivityMapper.deletePartyActivity(id);
            return result > 0;
        } catch (Exception e) {
            System.err.println("删除活动失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Map<String, Object> getPartyActivityStatistics() {
        try {
            Map<String, Object> stats = partyActivityMapper.getPartyActivityStatistics();
            
            // 计算完成率
            long total = ((Number) stats.get("totalActivities")).longValue();
            long completed = ((Number) stats.get("completedActivities")).longValue();
            long planned = ((Number) stats.get("upcomingActivities")).longValue() + completed;
            
            if (total > 0) {
                BigDecimal completionRate = new BigDecimal(planned > 0 ? completed * 100.0 / planned : 0)
                        .setScale(2, BigDecimal.ROUND_HALF_UP);
                stats.put("completionRate", completionRate);
            } else {
                stats.put("completionRate", BigDecimal.ZERO);
            }
            
            // 平均出席率
            Object avgRate = stats.get("avgAttendanceRate");
            if (avgRate != null) {
                stats.put("avgAttendanceRate", new BigDecimal(avgRate.toString()).setScale(2, BigDecimal.ROUND_HALF_UP));
            } else {
                stats.put("avgAttendanceRate", BigDecimal.ZERO);
            }

            return stats;
        } catch (Exception e) {
            System.err.println("获取统计信息失败: " + e.getMessage());
            e.printStackTrace();
            return new HashMap<>();
        }
    }
}

