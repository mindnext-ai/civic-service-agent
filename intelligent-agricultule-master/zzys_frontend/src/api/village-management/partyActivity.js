import request from '@/utils/request'

/**
 * 党员组织活动管理API接口
 * 按照项目统一风格设计
 */
export const partyActivityAPI = {
  // ========== 基础功能 ==========
  
  // 获取活动列表
  getPartyActivityList(params) {
    return request({
      url: '/village/party-activities',
      method: 'get',
      params
    })
  },

  // 获取活动详情
  getPartyActivityById(id) {
    return request({
      url: `/village/party-activities/${id}`,
      method: 'get'
    })
  },

  // 创建活动
  createPartyActivity(data) {
    return request({
      url: '/village/party-activities',
      method: 'post',
      data
    })
  },

  // 更新活动信息
  updatePartyActivity(id, data) {
    return request({
      url: `/village/party-activities/${id}`,
      method: 'put',
      data
    })
  },

  // 删除活动
  deletePartyActivity(id) {
    return request({
      url: `/village/party-activities/${id}`,
      method: 'delete'
    })
  },

  // ========== 统计功能 ==========

  // 获取活动统计信息
  getPartyActivityStatistics() {
    return request({
      url: '/village/party-activities/statistics',
      method: 'get'
    })
  },

  // ========== 考勤功能 ==========

  // 获取活动考勤列表
  getAttendanceList(activityId) {
    return request({
      url: `/village/party-activities/${activityId}/attendance`,
      method: 'get'
    })
  },

  // 批量保存考勤记录
  saveAttendance(activityId, data) {
    return request({
      url: `/village/party-activities/${activityId}/attendance`,
      method: 'post',
      data
    })
  },

  // 获取考勤统计信息
  getAttendanceStatistics(activityId) {
    return request({
      url: `/village/party-activities/${activityId}/attendance/statistics`,
      method: 'get'
    })
  }
}

export default partyActivityAPI

