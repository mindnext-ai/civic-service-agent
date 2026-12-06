package com.zzys.controller.villageManagement;

import com.zzys.entity.PartyMember;
import com.zzys.service.PartyMemberService;
import com.zzys.common.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 党员信息管理控制器
 */
@RestController
@RequestMapping("/village/party-members")
@CrossOrigin(origins = "*")
public class PartyMemberController {

    @Autowired
    private PartyMemberService partyMemberService;

    /**
     * 分页查询党员列表
     */
    @GetMapping
    public ApiResponse<Map<String, Object>> getPartyMemberList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String branch,
            @RequestParam(required = false) String position,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Long villageId) {

        try {
            Map<String, Object> params = new HashMap<>();
            params.put("keyword", keyword);
            params.put("branch", branch);
            params.put("position", position);
            params.put("status", status);
            params.put("villageId", villageId);

            Map<String, Object> result = partyMemberService.getPartyMemberPage(page, pageSize, params);
            return ApiResponse.success(result);
        } catch (Exception e) {
            System.err.println("查询党员列表失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 根据ID获取党员详情
     */
    @GetMapping("/{id}")
    public ApiResponse<PartyMember> getPartyMemberById(@PathVariable Long id) {
        try {
            PartyMember member = partyMemberService.getPartyMemberById(id);
            if (member != null) {
                return ApiResponse.success(member);
            } else {
                return ApiResponse.error("未找到该党员信息");
            }
        } catch (Exception e) {
            System.err.println("查询党员详情失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 创建党员
     */
    @PostMapping
    public ApiResponse<String> createPartyMember(@RequestBody PartyMember partyMember) {
        try {
            boolean result = partyMemberService.createPartyMember(partyMember);
            if (result) {
                return ApiResponse.success("创建成功");
            } else {
                return ApiResponse.error("创建失败");
            }
        } catch (Exception e) {
            System.err.println("创建党员失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("创建失败: " + e.getMessage());
        }
    }

    /**
     * 更新党员信息
     */
    @PutMapping("/{id}")
    public ApiResponse<String> updatePartyMember(@PathVariable Long id, @RequestBody PartyMember partyMember) {
        try {
            partyMember.setId(id);
            boolean result = partyMemberService.updatePartyMember(partyMember);
            if (result) {
                return ApiResponse.success("更新成功");
            } else {
                return ApiResponse.error("更新失败");
            }
        } catch (Exception e) {
            System.err.println("更新党员失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("更新失败: " + e.getMessage());
        }
    }

    /**
     * 删除党员
     */
    @DeleteMapping("/{id}")
    public ApiResponse<String> deletePartyMember(@PathVariable Long id) {
        try {
            boolean result = partyMemberService.deletePartyMember(id);
            if (result) {
                return ApiResponse.success("删除成功");
            } else {
                return ApiResponse.error("删除失败");
            }
        } catch (Exception e) {
            System.err.println("删除党员失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("删除失败: " + e.getMessage());
        }
    }

    /**
     * 获取党员统计信息
     */
    @GetMapping("/statistics")
    public ApiResponse<Map<String, Object>> getStatistics(@RequestParam(required = false) Long villageId) {
        try {
            Map<String, Object> statistics = partyMemberService.getPartyMemberStatistics(villageId);
            return ApiResponse.success(statistics);
        } catch (Exception e) {
            System.err.println("获取统计信息失败: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("获取统计信息失败: " + e.getMessage());
        }
    }
}

