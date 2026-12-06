import request from '@/utils/request'

/**
 * 农民管理API接口
 * 按照项目统一风格设计
 */
export const farmerAPI = {
  // ========== 基础功能 ==========
  
  // 获取农民列表
  getFarmers(params) {
    return request({
      url: '/farmers',
      method: 'get',
      params
    })
  },

  // 获取农民详情
  getFarmerById(id) {
    return request({
      url: `/farmers/${id}`,
      method: 'get'
    })
  },

  // 搜索农民
  searchFarmers(keyword, status) {
    return request({
      url: '/farmers/search',
      method: 'get',
      params: {
        keyword,
        status
      }
    })
  },

  // ========== 管理功能 ==========

  // 创建农民
  createFarmer(data) {
    return request({
      url: '/farmers',
      method: 'post',
      data
    })
  },

  // 更新农民信息
  updateFarmer(id, data) {
    return request({
      url: `/farmers/${id}`,
      method: 'put',
      data
    })
  },

  // 删除农民
  deleteFarmer(id) {
    return request({
      url: `/farmers/${id}`,
      method: 'delete'
    })
  },

  // 批量删除农民
  batchDeleteFarmers(ids) {
    return request({
      url: '/farmers/batch-delete',
      method: 'post',
      data: { ids }
    })
  },

  // 更新农民状态
  updateFarmerStatus(id, status) {
    return request({
      url: `/farmers/${id}/status`,
      method: 'put',
      data: { status }
    })
  },

  // ========== 统计功能 ==========

  // 获取农民统计信息
  getFarmerStatistics() {
    return request({
      url: '/farmers/statistics',
      method: 'get'
    })
  },

  // 获取农民总览统计
  getFarmerOverview() {
    return request({
      url: '/farmers/overview',
      method: 'get'
    })
  },

  // ========== 数据导入导出 ==========

  // 批量导入农民数据
  importFarmers(data) {
    return request({
      url: '/farmers/import',
      method: 'post',
      data,
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    })
  },

  // 导出农民数据
  exportFarmers(params) {
    return request({
      url: '/farmers/export',
      method: 'get',
      params,
      responseType: 'blob'
    })
  },

  // ========== 关联数据 ==========

  // 获取农民家庭信息
  getFarmerFamily(farmerId) {
    return request({
      url: `/farmers/${farmerId}/family`,
      method: 'get'
    })
  },

  // 获取农民农田信息
  getFarmerFields(farmerId) {
    return request({
      url: `/farmers/${farmerId}/fields`,
      method: 'get'
    })
  },

  // 获取农民合作社信息
  getFarmerCooperative(farmerId) {
    return request({
      url: `/farmers/${farmerId}/cooperative`,
      method: 'get'
    })
  }
}

export default farmerAPI
