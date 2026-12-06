package com.zzys.service.impl;

import com.zzys.dto.request.PersonSearchRequest;
import com.zzys.dto.response.PersonSearchResult;
import com.zzys.repository.PersonSearchMapper;
import com.zzys.service.PersonSearchService;
import com.zzys.utils.ExcelExportUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 人员信息检索服务实现类
 */
@Service
@Transactional
public class PersonSearchServiceImpl implements PersonSearchService {
    
    @Autowired
    private PersonSearchMapper personSearchMapper;
    
    @Override
    public Map<String, Object> searchPersons(PersonSearchRequest request) {
        // 打印调试信息
        System.out.println("=== 搜索参数 ===");
        System.out.println("villageId: " + request.getVillageId());
        System.out.println("name: " + request.getName());
        System.out.println("page: " + request.getPage());
        System.out.println("pageSize: " + request.getPageSize());
        System.out.println("includeModules: " + request.getIncludeModules());
        
        // 如果是导出Excel，不分页，查询所有数据
        if (Boolean.TRUE.equals(request.getExportExcel())) {
            List<Map<String, Object>> allData = personSearchMapper.searchPersonsDynamic(
                request, null, null
            );
            
            System.out.println("导出查询结果数量: " + (allData != null ? allData.size() : 0));
            
            // 根据选择的字段过滤数据
            List<Map<String, Object>> filteredData = filterFields(allData, request.getExportFields());
            
            Map<String, Object> result = new HashMap<>();
            result.put("list", filteredData);
            result.put("total", filteredData.size());
            result.put("exportData", filteredData);
            return result;
        }
        
        // 分页查询
        int offset = (request.getPage() - 1) * request.getPageSize();
        List<Map<String, Object>> dataList = personSearchMapper.searchPersonsDynamic(
            request, offset, request.getPageSize()
        );
        
        System.out.println("查询结果数量: " + (dataList != null ? dataList.size() : 0));
        if (dataList != null && !dataList.isEmpty()) {
            System.out.println("第一条数据示例: " + dataList.get(0));
        }
        
        // 统计总数
        int total = personSearchMapper.countPersonsDynamic(request);
        System.out.println("总数: " + total);
        
        // 根据选择的字段过滤数据
        List<Map<String, Object>> filteredData = filterFields(dataList, request.getExportFields());
        
        // 构建分页结果
        Map<String, Object> pageResult = new HashMap<>();
        pageResult.put("list", filteredData);
        pageResult.put("total", total);
        pageResult.put("current", request.getPage());
        pageResult.put("size", request.getPageSize());
        pageResult.put("pages", (total + request.getPageSize() - 1) / request.getPageSize());
        
        return pageResult;
    }
    
    /**
     * 根据选择的字段过滤数据
     */
    private List<Map<String, Object>> filterFields(List<Map<String, Object>> dataList, List<String> selectedFields) {
        if (selectedFields == null || selectedFields.isEmpty()) {
            return dataList;
        }
        
        return dataList.stream().map(data -> {
            Map<String, Object> filtered = new HashMap<>();
            for (String field : selectedFields) {
                if (data.containsKey(field)) {
                    filtered.put(field, data.get(field));
                }
            }
            return filtered;
        }).collect(Collectors.toList());
    }
    
    /**
     * 导出Excel
     */
    @Override
    public byte[] exportToExcel(PersonSearchRequest request) throws Exception {
        // 查询所有数据（不分页）
        List<Map<String, Object>> allData = personSearchMapper.searchPersonsDynamic(
            request, null, null
        );
        
        // 根据选择的字段过滤数据
        List<Map<String, Object>> filteredData = filterFields(allData, request.getExportFields());
        
        // 获取字段名称映射
        Map<String, String> fieldNames = ExcelExportUtil.getDefaultFieldNames();
        
        // 确定要导出的字段
        List<String> fieldsToExport;
        if (request.getExportFields() != null && !request.getExportFields().isEmpty()) {
            fieldsToExport = request.getExportFields();
        } else {
            // 如果没有指定字段，导出所有字段
            if (!filteredData.isEmpty()) {
                fieldsToExport = new ArrayList<>(filteredData.get(0).keySet());
                Collections.sort(fieldsToExport);
            } else {
                fieldsToExport = new ArrayList<>();
            }
        }
        
        // 导出Excel
        return ExcelExportUtil.exportToExcel(filteredData, fieldNames, fieldsToExport, "人员信息检索结果");
    }
    
    @Override
    public PersonSearchResult getPersonByIdCard(String idCard, Long villageId) {
        PersonSearchResult result = new PersonSearchResult();
        List<String> availableModules = new ArrayList<>();
        
        // 查询主表信息（户籍管理）
        List<Map<String, Object>> householdList = personSearchMapper.searchHouseholdRegistration(
            villageId, null, idCard, null, null, null, null, null, null, null, null, null, null, null, null, 0, 1
        );
        if (!householdList.isEmpty()) {
            result.setHouseholdInfo(householdList.get(0));
        }
        
        // 查询农民信息
        Map<String, Object> farmerInfo = personSearchMapper.getFarmerByIdCard(idCard, villageId);
        if (farmerInfo != null && !farmerInfo.isEmpty()) {
            result.setFarmerInfo(farmerInfo);
            availableModules.add("farmer");
        }
        
        // 查询党员信息
        Map<String, Object> partyMemberInfo = personSearchMapper.getPartyMemberByIdCard(idCard, villageId);
        if (partyMemberInfo != null && !partyMemberInfo.isEmpty()) {
            result.setPartyMemberInfo(partyMemberInfo);
            availableModules.add("partyMember");
        }
        
        // 查询退役军人信息
        Map<String, Object> veteranInfo = personSearchMapper.getVeteranByIdCard(idCard, villageId);
        if (veteranInfo != null && !veteranInfo.isEmpty()) {
            result.setVeteranInfo(veteranInfo);
            availableModules.add("veteran");
        }
        
        // 查询残疾人士信息
        Map<String, Object> disabledPersonInfo = personSearchMapper.getDisabledPersonByIdCard(idCard, villageId);
        if (disabledPersonInfo != null && !disabledPersonInfo.isEmpty()) {
            result.setDisabledPersonInfo(disabledPersonInfo);
            availableModules.add("disabledPerson");
        }
        
        // 查询孤寡老人信息
        Map<String, Object> elderlyInfo = personSearchMapper.getElderlyByIdCard(idCard, villageId);
        if (elderlyInfo != null && !elderlyInfo.isEmpty()) {
            result.setElderlyInfo(elderlyInfo);
            availableModules.add("elderly");
        }
        
        // 查询留守儿童信息
        Map<String, Object> leftBehindChildInfo = personSearchMapper.getLeftBehindChildByIdCard(idCard, villageId);
        if (leftBehindChildInfo != null && !leftBehindChildInfo.isEmpty()) {
            result.setLeftBehindChildInfo(leftBehindChildInfo);
            availableModules.add("leftBehindChild");
        }
        
        // 查询家庭信息（作为户主）
        Map<String, Object> familyInfo = personSearchMapper.getFamilyByIdCard(idCard, villageId);
        if (familyInfo != null && !familyInfo.isEmpty()) {
            result.setFamilyInfo(familyInfo);
            availableModules.add("family");
        }
        
        result.setAvailableModules(availableModules);
        return result;
    }
}

