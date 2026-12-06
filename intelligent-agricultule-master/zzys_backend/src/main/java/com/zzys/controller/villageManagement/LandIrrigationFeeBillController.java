package com.zzys.controller.villageManagement;

import com.zzys.service.LandIrrigationFeeBillService;
import com.zzys.common.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 灌溉土地缴费管理控制器
 */
@RestController
@RequestMapping("/land-irrigation-fee-bill")
@CrossOrigin(origins = "*")
public class LandIrrigationFeeBillController {

    @Autowired
    private LandIrrigationFeeBillService landIrrigationFeeBillService;

    /**
     * 分页查询灌溉土地缴费列表
     */
    @GetMapping
    public ApiResponse<Map<String, Object>> getLandIrrigationFeeBillList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Integer billYear,
            @RequestParam(required = false) String paymentStatus,
            @RequestParam(required = false) String keyword) {

        try {
            // 构建查询参数
            Map<String, Object> params = new HashMap<>();
            params.put("billYear", billYear);
            params.put("paymentStatus", paymentStatus);
            params.put("keyword", keyword);

            Map<String, Object> result = landIrrigationFeeBillService.getLandIrrigationFeeBillPage(page, pageSize, params);
            return ApiResponse.success(result);
        } catch (Exception e) {
            System.err.println("查询灌溉土地缴费列表失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 根据ID获取灌溉土地缴费详情
     */
    @GetMapping("/{id}")
    public ApiResponse<Map<String, Object>> getLandIrrigationFeeBillById(@PathVariable Long id) {
        try {
            Map<String, Object> bill = landIrrigationFeeBillService.getLandIrrigationFeeBillById(id);
            if (bill != null && !bill.isEmpty()) {
                return ApiResponse.success(bill);
            } else {
                return ApiResponse.error("未找到该缴费记录");
            }
        } catch (Exception e) {
            System.err.println("查询灌溉土地缴费详情失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 批量生成缴费账单（征缴费用）
     */
    @PostMapping("/generate")
    public ApiResponse<String> generateBills(@RequestBody Map<String, Object> requestBody) {
        try {
            Integer billYear = (Integer) requestBody.get("billYear");
            Long villageId = requestBody.get("villageId") != null ? 
                ((Number) requestBody.get("villageId")).longValue() : null;

            if (billYear == null) {
                return ApiResponse.error("账单年份不能为空");
            }

            boolean success = landIrrigationFeeBillService.generateBills(billYear, villageId);
            if (success) {
                return ApiResponse.success("批量生成缴费账单成功");
            } else {
                return ApiResponse.error("批量生成缴费账单失败");
            }
        } catch (Exception e) {
            System.err.println("批量生成缴费账单失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("生成失败: " + e.getMessage());
        }
    }

    /**
     * 更新缴费状态
     */
    @PutMapping("/{id}/payment-status")
    public ApiResponse<String> updatePaymentStatus(
            @PathVariable Long id,
            @RequestBody Map<String, Object> requestBody) {
        try {
            String paymentStatus = (String) requestBody.get("paymentStatus");
            String paymentDate = (String) requestBody.get("paymentDate");
            String remarks = (String) requestBody.get("remarks");

            if (paymentStatus == null || paymentStatus.isEmpty()) {
                return ApiResponse.error("缴费状态不能为空");
            }

            // 如果状态为已缴费，缴费日期必填
            if ("已缴费".equals(paymentStatus) && (paymentDate == null || paymentDate.isEmpty())) {
                return ApiResponse.error("已缴费时，缴费日期不能为空");
            }

            boolean success = landIrrigationFeeBillService.updatePaymentStatus(id, paymentStatus, paymentDate, remarks);
            if (success) {
                return ApiResponse.success("更新缴费状态成功");
            } else {
                return ApiResponse.error("更新缴费状态失败");
            }
        } catch (Exception e) {
            System.err.println("更新缴费状态失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("更新失败: " + e.getMessage());
        }
    }

    /**
     * 删除缴费记录
     */
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteLandIrrigationFeeBill(@PathVariable Long id) {
        try {
            boolean success = landIrrigationFeeBillService.deleteLandIrrigationFeeBill(id);
            if (success) {
                return ApiResponse.success("删除成功");
            } else {
                return ApiResponse.error("删除失败");
            }
        } catch (Exception e) {
            System.err.println("删除缴费记录失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("删除失败: " + e.getMessage());
        }
    }

    /**
     * 获取缴费统计信息
     */
    @GetMapping("/statistics")
    public ApiResponse<Map<String, Object>> getPaymentStatistics(
            @RequestParam Integer billYear) {
        try {
            Map<String, Object> statistics = landIrrigationFeeBillService.getPaymentStatistics(billYear);
            return ApiResponse.success(statistics);
        } catch (Exception e) {
            System.err.println("获取统计信息失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("获取统计信息失败: " + e.getMessage());
        }
    }
}

