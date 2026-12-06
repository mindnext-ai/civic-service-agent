import request from '@/utils/request'

/**
 * 养殖管理API接口
 * 按照项目统一风格设计
 */
export const farmAPI = {
  // ========== 基础功能 ==========
  
  // 获取养殖场列表
  getFarms(params) {
    return request({
      url: '/farms',
      method: 'get',
      params
    })
  },

  // 获取养殖场详情
  getFarmById(id) {
    return request({
      url: `/farms/${id}`,
      method: 'get'
    })
  },

  // 创建养殖场
  createFarm(data) {
    return request({
      url: '/farms',
      method: 'post',
      data
    })
  },

  // 更新养殖场
  updateFarm(id, data) {
    return request({
      url: `/farms/${id}`,
      method: 'put',
      data
    })
  },

  // 删除养殖场
  deleteFarm(id) {
    return request({
      url: `/farms/${id}`,
      method: 'delete'
    })
  },

  // 批量删除养殖场
  batchDeleteFarms(ids) {
    return request({
      url: '/farms/batch-delete',
      method: 'post',
      data: { ids }
    })
  },

  // ========== 统计功能 ==========
  
  // 获取养殖场统计信息
  getFarmStatistics(params) {
    return request({
      url: '/farms/statistics',
      method: 'get',
      params
    })
  },

  // ========== 搜索功能 ==========
  
  // 根据养殖场名称搜索
  searchFarmsByName(name) {
    return request({
      url: '/farms/search/name',
      method: 'get',
      params: { name }
    })
  },

  // 根据养殖户搜索
  searchFarmsByFarmer(farmer) {
    return request({
      url: '/farms/search/farmer',
      method: 'get',
      params: { farmer }
    })
  },

  // 根据养殖类型搜索
  searchFarmsByType(type) {
    return request({
      url: '/farms/search/type',
      method: 'get',
      params: { type }
    })
  },

  // 根据经营状态搜索
  searchFarmsByStatus(status) {
    return request({
      url: '/farms/search/status',
      method: 'get',
      params: { status }
    })
  }
}

export default farmAPI
