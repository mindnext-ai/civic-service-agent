package com.zzys.service;

import com.zzys.entity.BaseEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * 基础服务接口
 * 提供通用的CRUD操作
 * 
 * @param <T> 实体类型
 */
public interface BaseService<T extends BaseEntity> {

    /**
     * 保存实体
     */
    boolean save(T entity);

    /**
     * 批量保存实体
     */
    List<T> saveAll(Iterable<T> entities);

    /**
     * 根据ID查找实体
     */
    T findById(Long id);

    /**
     * 根据ID查找实体（Optional）
     */
    Optional<T> findByIdOptional(Long id);

    /**
     * 查找所有实体
     */
    List<T> findAll();

    /**
     * 分页查找实体
     */
    Page<T> findPage(Pageable pageable);

    /**
     * 根据ID列表查找实体
     */
    List<T> findByIds(Iterable<Long> ids);

    /**
     * 检查实体是否存在
     */
    boolean existsById(Long id);

    /**
     * 统计实体数量
     */
    long count();

    /**
     * 根据ID删除实体
     */
    void deleteById(Long id);

    /**
     * 删除实体
     */
    void delete(T entity);

    /**
     * 批量删除实体
     */
    void deleteAll(Iterable<T> entities);

    /**
     * 根据ID列表批量删除实体
     */
    void deleteByIds(Iterable<Long> ids);

    /**
     * 删除所有实体
     */
    void deleteAll();

    /**
     * 软删除实体（设置isDeleted为true）
     */
    void softDeleteById(Long id);

    /**
     * 软删除实体
     */
    void softDelete(T entity);

    /**
     * 批量软删除实体
     */
    void softDeleteByIds(Iterable<Long> ids);

    /**
     * 恢复软删除的实体
     */
    void restoreById(Long id);

    /**
     * 恢复软删除的实体
     */
    void restore(T entity);

    /**
     * 批量恢复软删除的实体
     */
    void restoreByIds(Iterable<Long> ids);
}
