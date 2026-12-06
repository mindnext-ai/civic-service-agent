import request from '@/utils/request'

/**
 * 取暖费缴费管理API接口
 */
export const heatingFeeBillAPI = {
  // ========== 基础功能 ==========
  
  // 获取缴费列表（关联family信息）
  getHeatingFeeBillList(params) {
    return request({
      url: '/heating-fee-bill',
      method: 'get',
      params
    })
  },

  // 获取缴费详情
  getHeatingFeeBillById(id) {
    return request({
      url: `/heating-fee-bill/${id}`,
      method: 'get'
    })
  },

  // 批量生成缴费账单（征缴费用）
  generateBills(data) {
    return request({
      url: '/heating-fee-bill/generate',
      method: 'post',
      data
    })
  },

  // 更新缴费状态
  updatePaymentStatus(id, data) {
    return request({
      url: `/heating-fee-bill/${id}/payment-status`,
      method: 'put',
      data
    })
  },

  // ========== 统计功能 ==========

  // 获取缴费统计信息
  getPaymentStatistics(params) {
    return request({
      url: '/heating-fee-bill/statistics',
      method: 'get',
      params
    })
  },

  // ========== 管理功能 ==========

  // 删除缴费记录
  deleteHeatingFeeBill(id) {
    return request({
      url: `/heating-fee-bill/${id}`,
      method: 'delete'
    })
  }
}

export default heatingFeeBillAPI

