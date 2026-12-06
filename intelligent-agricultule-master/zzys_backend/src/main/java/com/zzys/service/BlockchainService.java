package com.zzys.service;

import java.util.Map;

/**
 * 区块链服务接口
 */
public interface BlockchainService {

    /**
     * 创建区块链记录
     */
    String createRecord(Map<String, Object> data);

    /**
     * 查询区块链记录
     */
    Map<String, Object> queryRecord(String recordId);

    /**
     * 验证区块链记录
     */
    boolean verifyRecord(String recordId);

    /**
     * 更新区块链记录
     */
    boolean updateRecord(String recordId, Map<String, Object> data);

    /**
     * 删除区块链记录
     */
    boolean deleteRecord(String recordId);

    /**
     * 获取区块链状态
     */
    Map<String, Object> getBlockchainStatus();

    /**
     * 同步区块链数据
     */
    boolean syncBlockchainData();

    /**
     * 获取区块链统计信息
     */
    Map<String, Object> getBlockchainStatistics();
}
