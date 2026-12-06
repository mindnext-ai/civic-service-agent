package com.zzys.controller.villageManagement;

import com.zzys.common.dto.ApiResponse;
import com.zzys.dto.request.PersonSearchRequest;
import com.zzys.dto.response.PersonSearchResult;
import com.zzys.service.PersonSearchService;
import com.zzys.utils.GetCurrentUserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/**
 * 人员信息检索控制器
 * 以户籍管理表为主表，通过身份证号关联查询其他模块数据
 */
@RestController
@RequestMapping("/api/village/person-search")
@CrossOrigin(origins = "*")
public class PersonSearchController {
    
    @Autowired
    private PersonSearchService personSearchService;
    
    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;
    
    /**
     * 分页检索人员信息
     */
    @PostMapping("/search")
    public ApiResponse<Map<String, Object>> searchPersons(@RequestBody PersonSearchRequest request) {
        try {
            // 从当前用户获取 villageId（数据隔离）
            if (request.getVillageId() == null) {
                try {
                    com.zzys.entity.User currentUser = getCurrentUserUtils.getCurrentUser();
                    if (currentUser != null) {
                        request.setVillageId(currentUser.getVillageId());
                        System.out.println("从当前用户获取 villageId: " + currentUser.getVillageId());
                    } else {
                        System.out.println("当前用户为空，villageId 为 null");
                    }
                } catch (Exception e) {
                    System.err.println("获取当前用户 villageId 失败: " + e.getMessage());
                    e.printStackTrace();
                }
            } else {
                System.out.println("请求中已包含 villageId: " + request.getVillageId());
            }
            
            Map<String, Object> result = personSearchService.searchPersons(request);
            return ApiResponse.success("检索成功", result);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("检索失败: " + e.getMessage());
        }
    }
    
    /**
     * 根据身份证号获取完整的人员信息
     */
    @GetMapping("/id-card/{idCard}")
    public ApiResponse<PersonSearchResult> getPersonByIdCard(@PathVariable String idCard) {
        try {
            // 从当前用户获取 villageId（数据隔离）
            Long villageId = null;
            try {
                com.zzys.entity.User currentUser = getCurrentUserUtils.getCurrentUser();
                if (currentUser != null) {
                    villageId = currentUser.getVillageId();
                }
            } catch (Exception e) {
                System.err.println("获取当前用户 villageId 失败: " + e.getMessage());
            }
            
            PersonSearchResult result = personSearchService.getPersonByIdCard(idCard, villageId);
            if (result.getHouseholdInfo() == null) {
                return ApiResponse.error("未找到该身份证号对应的户籍信息");
            }
            return ApiResponse.success("查询成功", result);
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 导出Excel
     */
    @PostMapping("/export")
    public ResponseEntity<byte[]> exportToExcel(@RequestBody PersonSearchRequest request) {
        try {
            // 从当前用户获取 villageId（数据隔离）
            if (request.getVillageId() == null) {
                try {
                    com.zzys.entity.User currentUser = getCurrentUserUtils.getCurrentUser();
                    if (currentUser != null) {
                        request.setVillageId(currentUser.getVillageId());
                    }
                } catch (Exception e) {
                    System.err.println("获取当前用户 villageId 失败: " + e.getMessage());
                }
            }
            
            // 导出Excel
            byte[] excelData = personSearchService.exportToExcel(request);
            
            // 设置响应头
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            String fileName = URLEncoder.encode("人员信息检索结果.xlsx", StandardCharsets.UTF_8.toString());
            headers.setContentDispositionFormData("attachment", fileName);
            
            return new ResponseEntity<>(excelData, headers, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}

