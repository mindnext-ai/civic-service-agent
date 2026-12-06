import request from '@/utils/request'

/**
 * 退役军人管理API接口
 * 按照项目统一风格设计
 */
export const veteranAPI = {
  // ========== 基础功能 ==========
  
  // 获取退役军人列表
  getVeteranList(params) {
    return request({
      url: '/village/veterans',
      method: 'get',
      params
    })
  },

  // 获取退役军人详情
  getVeteranById(id) {
    return request({
      url: `/village/veterans/${id}`,
      method: 'get'
    })
  },

  // 创建退役军人
  createVeteran(data) {
    return request({
      url: '/village/veterans',
      method: 'post',
      data
    })
  },

  // 更新退役军人信息
  updateVeteran(id, data) {
    return request({
      url: `/village/veterans/${id}`,
      method: 'put',
      data
    })
  },

  // 删除退役军人
  deleteVeteran(id) {
    return request({
      url: `/village/veterans/${id}`,
      method: 'delete'
    })
  },

  // ========== 统计功能 ==========

  // 获取退役军人统计信息
  getVeteranStatistics(params = {}) {
    return request({
      url: '/village/veterans/statistics',
      method: 'get',
      params
    })
  },

  // 获取服役类型分布统计
  getServiceTypeDistribution(params = {}) {
    return request({
      url: '/village/veterans/service-type-distribution',
      method: 'get',
      params
    })
  },

  // 获取年龄分布统计
  getAgeDistribution(params = {}) {
    return request({
      url: '/village/veterans/age-distribution',
      method: 'get',
      params
    })
  },

  // ========== 管理功能 ==========

  // 批量删除退役军人
  batchDeleteVeteran(ids) {
    return request({
      url: '/village/veterans/batch-delete',
      method: 'post',
      data: { ids }
    })
  }
}

export default veteranAPI

