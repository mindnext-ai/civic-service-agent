package com.zzys.common.base;

import com.zzys.common.dto.ApiResponse;
import com.zzys.entity.BaseEntity;
import com.zzys.service.BaseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 基础控制器类
 * 提供通用的CRUD操作
 * 
 * @param <S> Service类型
 * @param <T> 实体类型
 */
public abstract class BaseController<S extends BaseService<T>, T extends BaseEntity> {

    protected final S service;

    public BaseController(S service) {
        this.service = service;
    }

    /**
     * 获取实体列表
     */
    @GetMapping
    public ApiResponse<List<T>> getAll() {
        try {
            List<T> entities = service.findAll();
            return ApiResponse.success(entities, "获取列表成功");
        } catch (Exception e) {
            return ApiResponse.error("获取列表失败: " + e.getMessage());
        }
    }

    /**
     * 分页获取实体列表
     */
    @GetMapping("/page")
    public ApiResponse<Page<T>> getPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        try {
            Pageable pageable = PageRequest.of(page, size);
            Page<T> entities = service.findPage(pageable);
            return ApiResponse.success(entities, "获取分页列表成功");
        } catch (Exception e) {
            return ApiResponse.error("获取分页列表失败: " + e.getMessage());
        }
    }

    /**
     * 根据ID获取实体
     */
    @GetMapping("/{id}")
    public ApiResponse<T> getById(@PathVariable Long id) {
        try {
            T entity = service.findById(id);
            if (entity == null) {
                return ApiResponse.error("实体不存在");
            }
            return ApiResponse.success(entity, "获取详情成功");
        } catch (Exception e) {
            return ApiResponse.error("获取详情失败: " + e.getMessage());
        }
    }

    /**
     * 创建实体
     */
    @PostMapping
    public ApiResponse<T> create(@RequestBody T entity) {
        try {
            if (service.save(entity)) {
                return ApiResponse.success(entity, "创建成功");
            } else {
                return ApiResponse.error("创建失败");
            }
        } catch (Exception e) {
            return ApiResponse.error("创建失败: " + e.getMessage());
        }
    }

    /**
     * 更新实体
     */
    @PutMapping("/{id}")
    public ApiResponse<T> update(@PathVariable Long id, @RequestBody T entity) {
        try {
            entity.setId(id);
            if (service.save(entity)) {
                return ApiResponse.success(entity, "更新成功");
            } else {
                return ApiResponse.error("更新失败");
            }

        } catch (Exception e) {
            return ApiResponse.error("更新失败: " + e.getMessage());
        }
    }

    /**
     * 删除实体
     */
    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        try {
            service.deleteById(id);
            return ApiResponse.<Void>success(null, "删除成功");
        } catch (Exception e) {
            return ApiResponse.error("删除失败: " + e.getMessage());
        }
    }

    /**
     * 批量删除实体
     */
    @DeleteMapping("/batch")
    public ApiResponse<Void> batchDelete(@RequestBody List<Long> ids) {
        try {
            service.deleteByIds(ids);
            return ApiResponse.<Void>success(null, "批量删除成功");
        } catch (Exception e) {
            return ApiResponse.error("批量删除失败: " + e.getMessage());
        }
    }
}
