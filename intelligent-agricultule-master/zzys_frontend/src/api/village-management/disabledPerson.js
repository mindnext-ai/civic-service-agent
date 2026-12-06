import request from '@/utils/request'

/**
 * 残疾人士管理API接口
 * 按照项目统一风格设计
 */
export const disabledPersonAPI = {
  // ========== 基础功能 ==========
  
  // 获取残疾人士列表
  getDisabledPersonList(params) {
    return request({
      url: '/disabled-person',
      method: 'get',
      params
    })
  },

  // 获取残疾人士详情
  getDisabledPersonById(id) {
    return request({
      url: `/disabled-person/${id}`,
      method: 'get'
    })
  },

  // 创建残疾人士
  createDisabledPerson(data) {
    return request({
      url: '/disabled-person',
      method: 'post',
      data
    })
  },

  // 更新残疾人士信息
  updateDisabledPerson(id, data) {
    return request({
      url: `/disabled-person/${id}`,
      method: 'put',
      data
    })
  },

  // 删除残疾人士
  deleteDisabledPerson(id) {
    return request({
      url: `/disabled-person/${id}`,
      method: 'delete'
    })
  },

  // ========== 统计功能 ==========

  // 获取残疾人士统计信息
  getDisabledPersonStatistics(params = {}) {
    return request({
      url: '/disabled-person/statistics',
      method: 'get',
      params
    })
  },

  // 获取残疾类别分布统计
  getDisabilityTypeDistribution(params = {}) {
    return request({
      url: '/disabled-person/disability-type-distribution',
      method: 'get',
      params
    })
  },

  // 获取残疾等级分布统计
  getDisabilityLevelDistribution(params = {}) {
    return request({
      url: '/disabled-person/disability-level-distribution',
      method: 'get',
      params
    })
  },

  // ========== 管理功能 ==========

  // 批量删除残疾人士
  batchDeleteDisabledPerson(ids) {
    return request({
      url: '/disabled-person/batch-delete',
      method: 'post',
      data: { ids }
    })
  },

  // 更新关注等级
  updateAttentionLevel(id, level, reason) {
    return request({
      url: `/disabled-person/${id}/attention-level`,
      method: 'put',
      data: { level, reason }
    })
  },

  // ========== 就业管理 ==========

  // 获取就业信息
  getEmploymentInfo(id) {
    return request({
      url: `/disabled-person/${id}/employment`,
      method: 'get'
    })
  },

  // 更新就业信息
  updateEmploymentInfo(id, data) {
    return request({
      url: `/disabled-person/${id}/employment`,
      method: 'put',
      data
    })
  },

  // 获取就业岗位列表
  getJobPositions() {
    return request({
      url: '/disabled-person/job-positions',
      method: 'get'
    })
  },

  // ========== 补贴管理 ==========

  // 获取补贴类型列表
  getSubsidyTypes() {
    return request({
      url: '/disabled-person/subsidy-types',
      method: 'get'
    })
  },

  // 更新补贴信息
  updateSubsidyInfo(id, data) {
    return request({
      url: `/disabled-person/${id}/subsidy`,
      method: 'put',
      data
    })
  },

  // 获取补贴发放记录
  getSubsidyRecords(id) {
    return request({
      url: `/disabled-person/${id}/subsidy-records`,
      method: 'get'
    })
  },

  // 创建补贴发放记录
  createSubsidyRecord(id, data) {
    return request({
      url: `/disabled-person/${id}/subsidy-records`,
      method: 'post',
      data
    })
  },

  // ========== 帮扶管理 ==========

  // 获取帮扶责任人列表
  getSupportPersons() {
    return request({
      url: '/disabled-person/support-persons',
      method: 'get'
    })
  },

  // 分配帮扶责任人
  assignSupportPerson(id, supportPersonId) {
    return request({
      url: `/disabled-person/${id}/support-person`,
      method: 'put',
      data: { supportPersonId }
    })
  },

  // 获取帮扶记录
  getSupportRecords(id) {
    return request({
      url: `/disabled-person/${id}/support-records`,
      method: 'get'
    })
  },

  // 创建帮扶记录
  createSupportRecord(id, data) {
    return request({
      url: `/disabled-person/${id}/support-records`,
      method: 'post',
      data
    })
  },

  // ========== 数据导入导出 ==========

  // 批量导入残疾人士数据
  importDisabledPersonData(data) {
    return request({
      url: '/disabled-person/import',
      method: 'post',
      data,
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    })
  },

  // 导出残疾人士数据
  exportDisabledPersonData(params) {
    return request({
      url: '/disabled-person/export',
      method: 'get',
      params,
      responseType: 'blob'
    })
  }
}

export default disabledPersonAPI
