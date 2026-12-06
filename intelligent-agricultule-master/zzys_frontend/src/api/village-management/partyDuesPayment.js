import request from '@/utils/request'

/**
 * 党费缴纳管理API接口
 * 按照项目统一风格设计
 */
export const partyDuesPaymentAPI = {
  // ========== 基础功能 ==========
  
  // 获取缴费记录列表
  getDuesPaymentList(params) {
    return request({
      url: '/village/dues-payments',
      method: 'get',
      params
    })
  },

  // 获取缴费记录详情
  getDuesPaymentById(id) {
    return request({
      url: `/village/dues-payments/${id}`,
      method: 'get'
    })
  },

  // 根据党员ID获取缴费记录列表
  getDuesPaymentsByMemberId(memberId) {
    return request({
      url: `/village/dues-payments/member/${memberId}`,
      method: 'get'
    })
  },

  // 创建缴费记录
  createDuesPayment(data) {
    return request({
      url: '/village/dues-payments',
      method: 'post',
      data
    })
  },

  // 更新缴费记录
  updateDuesPayment(id, data) {
    return request({
      url: `/village/dues-payments/${id}`,
      method: 'put',
      data
    })
  },

  // 删除缴费记录
  deleteDuesPayment(id) {
    return request({
      url: `/village/dues-payments/${id}`,
      method: 'delete'
    })
  },

  // ========== 统计功能 ==========

  // 获取统计信息
  getDuesPaymentStatistics() {
    return request({
      url: '/village/dues-payments/statistics',
      method: 'get'
    })
  },

  // 获取月度缴费趋势
  getMonthlyPaymentTrend(year) {
    return request({
      url: `/village/dues-payments/trend/${year}`,
      method: 'get'
    })
  }
}

export default partyDuesPaymentAPI

