package com.zzys.controller.villageManagement;

import com.zzys.service.WaterFeeBillService;
import com.zzys.common.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 水费缴费管理控制器
 */
@RestController
@RequestMapping("/water-fee-bill")
@CrossOrigin(origins = "*")
public class WaterFeeBillController {

    @Autowired
    private WaterFeeBillService waterFeeBillService;

    /**
     * 分页查询水费缴费列表
     */
    @GetMapping
    public ApiResponse<Map<String, Object>> getWaterFeeBillList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Integer billYear,
            @RequestParam(required = false) Integer billMonth,
            @RequestParam(required = false) String paymentStatus,
            @RequestParam(required = false) String keyword) {

        try {
            // 构建查询参数
            Map<String, Object> params = new HashMap<>();
            params.put("billYear", billYear);
            params.put("billMonth", billMonth);
            params.put("paymentStatus", paymentStatus);
            params.put("keyword", keyword);

            Map<String, Object> result = waterFeeBillService.getWaterFeeBillPage(page, pageSize, params);
            return ApiResponse.success(result);
        } catch (Exception e) {
            System.err.println("查询水费缴费列表失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 根据ID获取水费缴费详情
     */
    @GetMapping("/{id}")
    public ApiResponse<Map<String, Object>> getWaterFeeBillById(@PathVariable Long id) {
        try {
            Map<String, Object> bill = waterFeeBillService.getWaterFeeBillById(id);
            if (bill != null && !bill.isEmpty()) {
                return ApiResponse.success(bill);
            } else {
                return ApiResponse.error("未找到该缴费记录");
            }
        } catch (Exception e) {
            System.err.println("查询水费缴费详情失败: " + e.getMessage());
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
            Integer billMonth = (Integer) requestBody.get("billMonth");
            Long villageId = requestBody.get("villageId") != null ? 
                ((Number) requestBody.get("villageId")).longValue() : null;

            if (billYear == null || billMonth == null) {
                return ApiResponse.error("账单年份和月份不能为空");
            }

            boolean success = waterFeeBillService.generateBills(billYear, billMonth, villageId);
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

            boolean success = waterFeeBillService.updatePaymentStatus(id, paymentStatus, paymentDate, remarks);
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
    public ApiResponse<String> deleteWaterFeeBill(@PathVariable Long id) {
        try {
            boolean success = waterFeeBillService.deleteWaterFeeBill(id);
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
            @RequestParam Integer billYear,
            @RequestParam Integer billMonth) {
        try {
            Map<String, Object> statistics = waterFeeBillService.getPaymentStatistics(billYear, billMonth);
            return ApiResponse.success(statistics);
        } catch (Exception e) {
            System.err.println("获取统计信息失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("获取统计信息失败: " + e.getMessage());
        }
    }
}

