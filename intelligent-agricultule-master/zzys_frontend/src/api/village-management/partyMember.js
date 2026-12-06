import request from '@/utils/request'

/**
 * 党员管理API接口
 * 按照项目统一风格设计
 */
export const partyMemberAPI = {
  // ========== 基础功能 ==========
  
  // 获取党员列表
  getPartyMemberList(params) {
    return request({
      url: '/village/party-members',
      method: 'get',
      params
    })
  },

  // 获取党员详情
  getPartyMemberById(id) {
    return request({
      url: `/village/party-members/${id}`,
      method: 'get'
    })
  },

  // 创建党员
  createPartyMember(data) {
    return request({
      url: '/village/party-members',
      method: 'post',
      data
    })
  },

  // 更新党员信息
  updatePartyMember(id, data) {
    return request({
      url: `/village/party-members/${id}`,
      method: 'put',
      data
    })
  },

  // 删除党员
  deletePartyMember(id) {
    return request({
      url: `/village/party-members/${id}`,
      method: 'delete'
    })
  },

  // ========== 统计功能 ==========

  // 获取党员统计信息
  getPartyMemberStatistics(params = {}) {
    return request({
      url: '/village/party-members/statistics',
      method: 'get',
      params
    })
  }
}

export default partyMemberAPI

