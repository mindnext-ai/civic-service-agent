package com.zzys.service;

import java.util.Map;

/**
 * 智能代理服务接口
 */
public interface IntelligentAgentService {

    /**
     * 处理智能查询
     */
    Map<String, Object> processQuery(String query);

    /**
     * 生成智能报告
     */
    String generateReport(Map<String, Object> data);

    /**
     * 分析数据
     */
    Map<String, Object> analyzeData(Map<String, Object> data);

    /**
     * 提供智能建议
     */
    Map<String, Object> provideSuggestions(String context);

    /**
     * 处理自然语言
     */
    Map<String, Object> processNaturalLanguage(String text);

    /**
     * 获取智能代理状态
     */
    Map<String, Object> getAgentStatus();

    /**
     * 训练智能代理
     */
    boolean trainAgent(Map<String, Object> trainingData);

    /**
     * 获取智能代理统计信息
     */
    Map<String, Object> getAgentStatistics();
}
