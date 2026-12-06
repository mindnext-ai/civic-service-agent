package com.zzys.service;

import com.zzys.dto.request.PersonSearchRequest;
import com.zzys.dto.response.PersonSearchResult;

import java.util.Map;

/**
 * 人员信息检索服务接口
 * 以户籍管理表为主表，通过身份证号关联查询其他模块数据
 */
public interface PersonSearchService {
    
    /**
     * 分页检索人员信息
     * @param request 检索请求参数
     * @return 分页结果，包含主表信息和关联模块数据
     */
    Map<String, Object> searchPersons(PersonSearchRequest request);
    
    /**
     * 根据身份证号获取完整的人员信息（包含所有关联模块）
     * @param idCard 身份证号
     * @param villageId 村庄ID（用于数据隔离）
     * @return 完整的人员信息
     */
    PersonSearchResult getPersonByIdCard(String idCard, Long villageId);
    
    /**
     * 导出Excel
     * @param request 检索请求参数
     * @return Excel文件的字节数组
     */
    byte[] exportToExcel(PersonSearchRequest request) throws Exception;
}

