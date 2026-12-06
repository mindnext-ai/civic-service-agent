import request from '@/utils/request'

/**
 * 孤寡老人管理API接口
 * 按照项目统一风格设计
 */
export const specialOldAPI = {
  // ========== 基础功能 ==========
  
  // 获取孤寡老人列表
  getElderlyList(params) {
    return request({
      url: '/elderly',
      method: 'get',
      params
    })
  },

  // 获取孤寡老人详情
  getElderlyById(id) {
    return request({
      url: `/elderly/${id}`,
      method: 'get'
    })
  },

  // 创建孤寡老人
  createElderly(data) {
    return request({
      url: '/elderly',
      method: 'post',
      data
    })
  },

  // 更新孤寡老人信息
  updateElderly(id, data) {
    return request({
      url: `/elderly/${id}`,
      method: 'put',
      data
    })
  },

  // 删除孤寡老人
  deleteElderly(id) {
    return request({
      url: `/elderly/${id}`,
      method: 'delete'
    })
  },

  // ========== 统计功能 ==========

  // 获取孤寡老人统计信息
  getElderlyStatistics(params = {}) {
    return request({
      url: '/elderly/statistics',
      method: 'get',
      params
    })
  },

  // 获取年龄分布统计
  getAgeDistribution(params = {}) {
    return request({
      url: '/elderly/age-distribution',
      method: 'get',
      params
    })
  },

  // 获取自理能力分布统计
  getSelfCareDistribution(params = {}) {
    return request({
      url: '/elderly/self-care-distribution',
      method: 'get',
      params
    })
  },

  // ========== 管理功能 ==========

  // 批量删除孤寡老人
  batchDeleteElderly(ids) {
    return request({
      url: '/elderly/batch-delete',
      method: 'post',
      data: { ids }
    })
  },

  // 更新关注等级
  updateAttentionLevel(id, level, reason) {
    return request({
      url: `/elderly/${id}/attention-level`,
      method: 'put',
      data: { level, reason }
    })
  },

  // ========== 走访记录管理 ==========

  // 获取走访记录列表
  getVisitRecords(elderlyId) {
    return request({
      url: `/elderly/${elderlyId}/visits`,
      method: 'get'
    })
  },

  // 创建走访记录
  createVisitRecord(elderlyId, data) {
    return request({
      url: `/elderly/${elderlyId}/visits`,
      method: 'post',
      data
    })
  },

  // 更新走访记录
  updateVisitRecord(elderlyId, visitId, data) {
    return request({
      url: `/elderly/${elderlyId}/visits/${visitId}`,
      method: 'put',
      data
    })
  },

  // 删除走访记录
  deleteVisitRecord(elderlyId, visitId) {
    return request({
      url: `/elderly/${elderlyId}/visits/${visitId}`,
      method: 'delete'
    })
  },

  // ========== 帮扶管理 ==========

  // 获取帮扶责任人列表
  getSupportPersons() {
    return request({
      url: '/elderly/support-persons',
      method: 'get'
    })
  },

  // 分配帮扶责任人
  assignSupportPerson(elderlyId, supportPersonId) {
    return request({
      url: `/elderly/${elderlyId}/support-person`,
      method: 'put',
      data: { supportPersonId }
    })
  },

  // 获取帮扶记录
  getSupportRecords(elderlyId) {
    return request({
      url: `/elderly/${elderlyId}/support-records`,
      method: 'get'
    })
  },

  // 创建帮扶记录
  createSupportRecord(elderlyId, data) {
    return request({
      url: `/elderly/${elderlyId}/support-records`,
      method: 'post',
      data
    })
  },

  // ========== 补贴管理 ==========

  // 获取补贴类型列表
  getSubsidyTypes() {
    return request({
      url: '/elderly/subsidy-types',
      method: 'get'
    })
  },

  // 更新补贴信息
  updateSubsidyInfo(elderlyId, data) {
    return request({
      url: `/elderly/${elderlyId}/subsidy`,
      method: 'put',
      data
    })
  },

  // 获取补贴发放记录
  getSubsidyRecords(elderlyId) {
    return request({
      url: `/elderly/${elderlyId}/subsidy-records`,
      method: 'get'
    })
  },

  // 创建补贴发放记录
  createSubsidyRecord(elderlyId, data) {
    return request({
      url: `/elderly/${elderlyId}/subsidy-records`,
      method: 'post',
      data
    })
  },

  // ========== 数据导入导出 ==========

  // 批量导入孤寡老人数据
  importElderlyData(data) {
    return request({
      url: '/elderly/import',
      method: 'post',
      data,
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    })
  },

  // 导出孤寡老人数据
  exportElderlyData(params) {
    return request({
      url: '/elderly/export',
      method: 'get',
      params,
      responseType: 'blob'
    })
  }
}

export default specialOldAPI
