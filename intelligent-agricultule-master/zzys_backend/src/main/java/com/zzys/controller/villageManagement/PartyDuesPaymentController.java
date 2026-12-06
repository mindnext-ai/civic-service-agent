package com.zzys.controller.villageManagement;

import com.zzys.entity.PartyDuesPayment;
import com.zzys.service.PartyDuesPaymentService;
import com.zzys.common.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 党费缴纳管理控制器
 */
@RestController
@RequestMapping("/village/dues-payments")
@CrossOrigin(origins = "*")
public class PartyDuesPaymentController {

    @Autowired
    private PartyDuesPaymentService duesPaymentService;

    /**
     * 分页查询缴费记录列表
     */
    @GetMapping
    public ApiResponse<Map<String, Object>> getDuesPaymentList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long memberId,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            @RequestParam(required = false) String paymentMethod,
            @RequestParam(required = false) String sortField,
            @RequestParam(required = false) String sortOrder) {

        try {
            Map<String, Object> params = new HashMap<>();
            params.put("keyword", keyword);
            params.put("memberId", memberId);
            params.put("startDate", startDate);
            params.put("endDate", endDate);
            params.put("paymentMethod", paymentMethod);
            params.put("sortField", sortField);
            params.put("sortOrder", sortOrder);

            Map<String, Object> result = duesPaymentService.getDuesPaymentPage(page, pageSize, params);
            return ApiResponse.success(result);
        } catch (Exception e) {
            System.err.println("查询缴费记录列表失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 根据ID获取缴费记录详情
     */
    @GetMapping("/{id}")
    public ApiResponse<PartyDuesPayment> getDuesPaymentById(@PathVariable Long id) {
        try {
            PartyDuesPayment payment = duesPaymentService.getDuesPaymentById(id);
            if (payment != null) {
                return ApiResponse.success(payment);
            } else {
                return ApiResponse.error("未找到该缴费记录");
            }
        } catch (Exception e) {
            System.err.println("查询缴费记录详情失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 根据党员ID获取缴费记录列表
     */
    @GetMapping("/member/{memberId}")
    public ApiResponse<List<PartyDuesPayment>> getDuesPaymentsByMemberId(@PathVariable Long memberId) {
        try {
            List<PartyDuesPayment> payments = duesPaymentService.getDuesPaymentsByMemberId(memberId);
            return ApiResponse.success(payments);
        } catch (Exception e) {
            System.err.println("查询党员缴费记录失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 创建缴费记录
     */
    @PostMapping
    public ApiResponse<String> createDuesPayment(@RequestBody PartyDuesPayment payment) {
        try {
            boolean result = duesPaymentService.createDuesPayment(payment);
            if (result) {
                return ApiResponse.success("创建成功");
            } else {
                return ApiResponse.error("创建失败");
            }
        } catch (Exception e) {
            System.err.println("创建缴费记录失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("创建失败: " + e.getMessage());
        }
    }

    /**
     * 更新缴费记录
     */
    @PutMapping("/{id}")
    public ApiResponse<String> updateDuesPayment(@PathVariable Long id, @RequestBody PartyDuesPayment payment) {
        try {
            payment.setId(id);
            boolean result = duesPaymentService.updateDuesPayment(payment);
            if (result) {
                return ApiResponse.success("更新成功");
            } else {
                return ApiResponse.error("更新失败");
            }
        } catch (Exception e) {
            System.err.println("更新缴费记录失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("更新失败: " + e.getMessage());
        }
    }

    /**
     * 删除缴费记录
     */
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteDuesPayment(@PathVariable Long id) {
        try {
            boolean result = duesPaymentService.deleteDuesPayment(id);
            if (result) {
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
     * 获取统计信息
     */
    @GetMapping("/statistics")
    public ApiResponse<Map<String, Object>> getStatistics() {
        try {
            Map<String, Object> statistics = duesPaymentService.getDuesPaymentStatistics();
            return ApiResponse.success(statistics);
        } catch (Exception e) {
            System.err.println("获取统计信息失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("获取统计信息失败: " + e.getMessage());
        }
    }

    /**
     * 获取月度缴费趋势
     */
    @GetMapping("/trend/{year}")
    public ApiResponse<List<Map<String, Object>>> getMonthlyTrend(@PathVariable Integer year) {
        try {
            List<Map<String, Object>> trend = duesPaymentService.getMonthlyPaymentTrend(year);
            return ApiResponse.success(trend);
        } catch (Exception e) {
            System.err.println("获取月度趋势失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("获取月度趋势失败: " + e.getMessage());
        }
    }
}

