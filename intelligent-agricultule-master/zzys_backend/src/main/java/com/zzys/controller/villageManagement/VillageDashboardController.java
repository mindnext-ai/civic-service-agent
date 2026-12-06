package com.zzys.controller.villageManagement;

import com.zzys.common.dto.ApiResponse;
import com.zzys.service.impl.*;
import com.zzys.utils.GetCurrentUserUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * 村级数据看板控制器
 * 整合所有实际存在的统计数据
 */
@RestController
@RequestMapping("/api/village/dashboard")
@Tag(name = "村级数据看板", description = "提供村级管理数据看板的综合统计数据")
public class VillageDashboardController {
    
    @Autowired
    private FarmerServiceImpl farmerService;
    
    @Autowired
    private FamilyServiceImpl familyService;
    
    @Autowired
    private FieldServiceImpl fieldService;
    
    @Autowired
    private PartyMemberServiceImpl partyMemberService;
    
    @Autowired
    private VeteranServiceImpl veteranService;
    
    @Autowired
    private HouseServiceImpl houseService;
    
    @Autowired
    private EnterpriseServiceImpl enterpriseService;
    
    @Autowired
    private VehicleServiceImpl vehicleService;
    
    @Autowired
    private FarmServiceImpl farmService;
    
    @Autowired
    private DisabledPersonServiceImpl disabledPersonService;
    
    @Autowired
    private ElderlyServiceImpl elderlyService;
    
    @Autowired
    private LeftBehindChildServiceImpl leftBehindChildService;
    
    @Autowired
    private WaterFeeBillServiceImpl waterFeeBillService;
    
    @Autowired
    private LandContractFeeBillServiceImpl landContractFeeBillService;
    
    @Autowired
    private LandIrrigationFeeBillServiceImpl landIrrigationFeeBillService;
    
    @Autowired
    private SanitaryFeeBillServiceImpl sanitaryFeeBillService;
    
    @Autowired
    private HeatingFeeBillServiceImpl heatingFeeBillService;
    
    @Autowired
    private MedicalFeeBillServiceImpl medicalFeeBillService;
    
    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;
    
    /**
     * 获取村级数据看板数据
     * 整合所有实际存在的统计数据
     */
    @GetMapping
    @Operation(summary = "获取数据看板", description = "获取村级管理数据看板的综合统计数据")
    public ApiResponse<Map<String, Object>> getVillageDashboard() {
        try {
            // 获取当前用户的 villageId
            Long villageId = null;
            try {
                com.zzys.entity.User currentUser = getCurrentUserUtils.getCurrentUser();
                if (currentUser != null) {
                    villageId = currentUser.getVillageId();
                }
            } catch (Exception e) {
                // 如果获取用户失败，villageId 保持为 null
                System.err.println("获取当前用户 villageId 失败: " + e.getMessage());
            }
            
            Map<String, Object> dashboardData = new HashMap<>();
            
            // 1. 基础统计概览（人口、家庭、农田）
            Map<String, Object> overview = getOverviewData(villageId);
            dashboardData.put("overview", overview);
            
            // 2. 人口统计（基于农民数据）
            Map<String, Object> farmerStats = getFarmerStatistics(villageId);
            dashboardData.put("farmerStats", farmerStats);
            
            // 3. 家庭统计
            Map<String, Object> familyStats = getFamilyStatistics(villageId);
            dashboardData.put("familyStats", familyStats);
            
            // 4. 农田统计
            Map<String, Object> fieldStats = getFieldStatistics(villageId);
            dashboardData.put("fieldStats", fieldStats);
            
            // 5. 党员统计
            Map<String, Object> partyMemberStats = getPartyMemberStatistics(villageId);
            dashboardData.put("partyMemberStats", partyMemberStats);
            
            // 6. 退役军人统计
            Map<String, Object> veteranStats = getVeteranStatistics(villageId);
            dashboardData.put("veteranStats", veteranStats);
            
            // 7. 房屋统计
            Map<String, Object> houseStats = getHouseStatistics(villageId);
            dashboardData.put("houseStats", houseStats);
            
            // 8. 企业统计
            Map<String, Object> enterpriseStats = getEnterpriseStatistics(villageId);
            dashboardData.put("enterpriseStats", enterpriseStats);
            
            // 9. 车辆统计
            Map<String, Object> vehicleStats = getVehicleStatistics(villageId);
            dashboardData.put("vehicleStats", vehicleStats);
            
            // 10. 农场统计
            Map<String, Object> farmStats = getFarmStatistics(villageId);
            dashboardData.put("farmStats", farmStats);
            
            // 11. 特殊人群统计
            Map<String, Object> disabledPersonStats = getDisabledPersonStatistics(villageId);
            dashboardData.put("disabledPersonStats", disabledPersonStats);
            
            Map<String, Object> elderlyStats = getElderlyStatistics(villageId);
            dashboardData.put("elderlyStats", elderlyStats);
            
            Map<String, Object> leftBehindChildStats = getLeftBehindChildStatistics(villageId);
            dashboardData.put("leftBehindChildStats", leftBehindChildStats);
            
            // 12. 资费管理统计
            Map<String, Object> feeStats = getFeePaymentStatistics();
            dashboardData.put("feeStats", feeStats);
            
            return ApiResponse.success(dashboardData, "获取数据看板成功");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("获取数据看板失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取概览数据
     */
    private Map<String, Object> getOverviewData(Long villageId) {
        Map<String, Object> overview = new HashMap<>();
        
        try {
            // 人口（农民）
            Map<String, Object> farmerStats = farmerService.getFarmerStatistics(villageId);
            // 数据库返回的字段是 totalCount，不是 total
            Long totalPopulation = farmerStats != null && farmerStats.containsKey("totalCount") ? 
                ((Number) farmerStats.get("totalCount")).longValue() : 0L;
            
            // 家庭数
            Map<String, Object> familyStats = familyService.getFamilyStatistics(villageId);
            Long totalFamilies = familyStats != null && familyStats.containsKey("totalFamilies") ? 
                ((Number) familyStats.get("totalFamilies")).longValue() : 0L;
            
            // 农田数
            Map<String, Object> fieldStats = fieldService.getFieldStatistics(villageId);
            Long totalFields = fieldStats != null && fieldStats.containsKey("totalFields") ? 
                ((Number) fieldStats.get("totalFields")).longValue() : 0L;
            
            overview.put("population", totalPopulation);
            overview.put("families", totalFamilies);
            overview.put("fields", totalFields);
            
        } catch (Exception e) {
            e.printStackTrace();
            overview.put("population", 0);
            overview.put("families", 0);
            overview.put("fields", 0);
        }
        
        return overview;
    }
    
    /**
     * 获取农民统计
     */
    private Map<String, Object> getFarmerStatistics(Long villageId) {
        try {
            return farmerService.getFarmerStatistics(villageId);
        } catch (Exception e) {
            e.printStackTrace();
            return new HashMap<>();
        }
    }
    
    /**
     * 获取家庭统计
     */
    private Map<String, Object> getFamilyStatistics(Long villageId) {
        try {
            return familyService.getFamilyStatistics(villageId);
        } catch (Exception e) {
            e.printStackTrace();
            return new HashMap<>();
        }
    }
    
    /**
     * 获取农田统计
     */
    private Map<String, Object> getFieldStatistics(Long villageId) {
        try {
            return fieldService.getFieldStatistics(villageId);
        } catch (Exception e) {
            e.printStackTrace();
            return new HashMap<>();
        }
    }
    
    /**
     * 获取党员统计
     */
    private Map<String, Object> getPartyMemberStatistics(Long villageId) {
        try {
            return partyMemberService.getPartyMemberStatistics(villageId);
        } catch (Exception e) {
            e.printStackTrace();
            return new HashMap<>();
        }
    }
    
    /**
     * 获取退役军人统计
     */
    private Map<String, Object> getVeteranStatistics(Long villageId) {
        try {
            return veteranService.getVeteranStatistics(villageId);
        } catch (Exception e) {
            e.printStackTrace();
            return new HashMap<>();
        }
    }
    
    /**
     * 获取房屋统计
     */
    private Map<String, Object> getHouseStatistics(Long villageId) {
        try {
            return houseService.statistics(villageId);
        } catch (Exception e) {
            e.printStackTrace();
            return new HashMap<>();
        }
    }
    
    /**
     * 获取企业统计
     */
    private Map<String, Object> getEnterpriseStatistics(Long villageId) {
        try {
            return enterpriseService.statistics(villageId);
        } catch (Exception e) {
            e.printStackTrace();
            return new HashMap<>();
        }
    }
    
    /**
     * 获取车辆统计
     */
    private Map<String, Object> getVehicleStatistics(Long villageId) {
        try {
            return vehicleService.statistics(villageId);
        } catch (Exception e) {
            e.printStackTrace();
            return new HashMap<>();
        }
    }
    
    /**
     * 获取农场统计
     */
    private Map<String, Object> getFarmStatistics(Long villageId) {
        try {
            return farmService.statistics(villageId);
        } catch (Exception e) {
            e.printStackTrace();
            return new HashMap<>();
        }
    }
    
    /**
     * 获取残疾人统计
     */
    private Map<String, Object> getDisabledPersonStatistics(Long villageId) {
        try {
            return disabledPersonService.getDisabledPersonStatistics(villageId);
        } catch (Exception e) {
            e.printStackTrace();
            return new HashMap<>();
        }
    }
    
    /**
     * 获取孤寡老人统计
     */
    private Map<String, Object> getElderlyStatistics(Long villageId) {
        try {
            return elderlyService.getElderlyStatistics(villageId);
        } catch (Exception e) {
            e.printStackTrace();
            return new HashMap<>();
        }
    }
    
    /**
     * 获取留守儿童统计
     */
    private Map<String, Object> getLeftBehindChildStatistics(Long villageId) {
        try {
            return leftBehindChildService.getLeftBehindChildStatistics(villageId);
        } catch (Exception e) {
            e.printStackTrace();
            return new HashMap<>();
        }
    }
    
    /**
     * 获取资费管理统计（各种费用）
     */
    private Map<String, Object> getFeePaymentStatistics() {
        Map<String, Object> feeStats = new HashMap<>();
        
        try {
            // 获取当前年份和月份
            int currentYear = java.time.LocalDate.now().getYear();
            int currentMonth = java.time.LocalDate.now().getMonthValue();
            
            // 水费统计（需要年份和月份）
            try {
                Map<String, Object> waterStats = waterFeeBillService.getPaymentStatistics(currentYear, currentMonth);
                feeStats.put("waterFee", waterStats);
            } catch (Exception e) {
                feeStats.put("waterFee", new HashMap<>());
            }
            
            // 承包土地缴费统计（需要年份）
            try {
                Map<String, Object> landContractStats = landContractFeeBillService.getPaymentStatistics(currentYear);
                feeStats.put("landContractFee", landContractStats);
            } catch (Exception e) {
                feeStats.put("landContractFee", new HashMap<>());
            }
            
            // 灌溉土地缴费统计（需要年份）
            try {
                Map<String, Object> landIrrigationStats = landIrrigationFeeBillService.getPaymentStatistics(currentYear);
                feeStats.put("landIrrigationFee", landIrrigationStats);
            } catch (Exception e) {
                feeStats.put("landIrrigationFee", new HashMap<>());
            }
            
            // 卫生费缴费统计（需要年份）
            try {
                Map<String, Object> sanitaryStats = sanitaryFeeBillService.getPaymentStatistics(currentYear);
                feeStats.put("sanitaryFee", sanitaryStats);
            } catch (Exception e) {
                feeStats.put("sanitaryFee", new HashMap<>());
            }
            
            // 取暖费缴费统计（需要年份）
            try {
                Map<String, Object> heatingStats = heatingFeeBillService.getPaymentStatistics(currentYear);
                feeStats.put("heatingFee", heatingStats);
            } catch (Exception e) {
                feeStats.put("heatingFee", new HashMap<>());
            }
            
            // 医保缴费统计（需要年份）
            try {
                Map<String, Object> medicalStats = medicalFeeBillService.getPaymentStatistics(currentYear);
                feeStats.put("medicalFee", medicalStats);
            } catch (Exception e) {
                feeStats.put("medicalFee", new HashMap<>());
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return feeStats;
    }
}
