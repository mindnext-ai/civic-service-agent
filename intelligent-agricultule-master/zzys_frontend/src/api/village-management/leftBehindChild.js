import request from '@/utils/request'

/**
 * 留守儿童管理API接口
 * 按照项目统一风格设计
 */
export const leftBehindChildAPI = {
  // ========== 基础功能 ==========
  
  // 获取留守儿童列表
  getLeftBehindChildList(params) {
    return request({
      url: '/left-behind-child',
      method: 'get',
      params
    })
  },

  // 获取留守儿童详情
  getLeftBehindChildById(id) {
    return request({
      url: `/left-behind-child/${id}`,
      method: 'get'
    })
  },

  // 创建留守儿童
  createLeftBehindChild(data) {
    return request({
      url: '/left-behind-child',
      method: 'post',
      data
    })
  },

  // 更新留守儿童信息
  updateLeftBehindChild(id, data) {
    return request({
      url: `/left-behind-child/${id}`,
      method: 'put',
      data
    })
  },

  // 删除留守儿童
  deleteLeftBehindChild(id) {
    return request({
      url: `/left-behind-child/${id}`,
      method: 'delete'
    })
  },

  // ========== 统计功能 ==========

  // 获取留守儿童统计信息
  getLeftBehindChildStatistics(params = {}) {
    return request({
      url: '/left-behind-child/statistics',
      method: 'get',
      params
    })
  },

  // 获取年龄分布统计
  getAgeDistribution(params = {}) {
    return request({
      url: '/left-behind-child/age-distribution',
      method: 'get',
      params
    })
  },

  // 获取年级分布统计
  getGradeDistribution(params = {}) {
    return request({
      url: '/left-behind-child/grade-distribution',
      method: 'get',
      params
    })
  },

  // ========== 管理功能 ==========

  // 批量删除留守儿童
  batchDeleteLeftBehindChild(ids) {
    return request({
      url: '/left-behind-child/batch-delete',
      method: 'post',
      data: { ids }
    })
  },

  // 更新关注等级
  updateAttentionLevel(id, level, reason) {
    return request({
      url: `/left-behind-child/${id}/attention-level`,
      method: 'put',
      data: { level, reason }
    })
  },

  // ========== 帮扶管理 ==========

  // 获取帮扶责任人列表
  getSupportPersons() {
    return request({
      url: '/left-behind-child/support-persons',
      method: 'get'
    })
  },

  // 分配帮扶责任人
  assignSupportPerson(id, supportPersonId) {
    return request({
      url: `/left-behind-child/${id}/support-person`,
      method: 'put',
      data: { supportPersonId }
    })
  },

  // 获取帮扶记录
  getSupportRecords(id) {
    return request({
      url: `/left-behind-child/${id}/support-records`,
      method: 'get'
    })
  },

  // 创建帮扶记录
  createSupportRecord(id, data) {
    return request({
      url: `/left-behind-child/${id}/support-records`,
      method: 'post',
      data
    })
  },

  // ========== 数据导入导出 ==========

  // 批量导入留守儿童数据
  importLeftBehindChildData(data) {
    return request({
      url: '/left-behind-child/import',
      method: 'post',
      data,
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    })
  },

  // 导出留守儿童数据
  exportLeftBehindChildData(params) {
    return request({
      url: '/left-behind-child/export',
      method: 'get',
      params,
      responseType: 'blob'
    })
  }
}

export default leftBehindChildAPI
