import request from '@/utils/request'

/**
 * 家庭管理API接口
 * 按照项目统一风格设计
 */
export const familyAPI = {
  // ========== 基础功能 ==========
  
  // 获取家庭列表
  getFamilies(params) {
    return request({
      url: '/families',
      method: 'get',
      params
    })
  },

  // 获取家庭详情
  getFamilyById(id) {
    return request({
      url: `/families/${id}`,
      method: 'get'
    })
  },

  // 搜索家庭
  searchFamilies(keyword, povertyStatus) {
    return request({
      url: '/families/search',
      method: 'get',
      params: {
        keyword,
        povertyStatus
      }
    })
  },

  // 根据户主姓名查询
  getFamiliesByHouseholderName(name) {
    return request({
      url: `/families/householder/${name}`,
      method: 'get'
    })
  },

  // 根据身份证号查询
  getFamilyByIdCard(idCard) {
    return request({
      url: `/families/id-card/${idCard}`,
      method: 'get'
    })
  },

  // 根据村庄查询家庭列表
  getFamiliesByVillage(village) {
    return request({
      url: `/families/village/${village}`,
      method: 'get'
    })
  },

  // ========== 管理功能 ==========

  // 创建家庭
  createFamily(data) {
    return request({
      url: '/families',
      method: 'post',
      data
    })
  },

  // 更新家庭信息
  updateFamily(id, data) {
    return request({
      url: `/families/${id}`,
      method: 'put',
      data
    })
  },

  // 删除家庭
  deleteFamily(id) {
    return request({
      url: `/families/${id}`,
      method: 'delete'
    })
  },

  // 批量删除家庭
  batchDeleteFamilies(ids) {
    return request({
      url: '/families/batch-delete',
      method: 'post',
      data: { ids }
    })
  },

  // 更新家庭贫困状态
  updateFamilyPovertyStatus(id, povertyStatus) {
    return request({
      url: `/families/${id}/poverty-status`,
      method: 'put',
      data: { povertyStatus }
    })
  },

  // 更新家庭收入信息
  updateFamilyIncome(id, incomeData) {
    return request({
      url: `/families/${id}/income`,
      method: 'put',
      data: incomeData
    })
  },

  // ========== 统计功能 ==========

  // 获取家庭统计信息
  getFamilyStatistics(params = {}) {
    return request({
      url: '/families/statistics',
      method: 'get',
      params
    })
  },

  // 获取家庭完整概览数据（包含统计信息和图表数据）
  getFamilyCompleteOverview(params = {}) {
    return request({
      url: '/families/overview',
      method: 'get',
      params
    })
  },

  // 获取贫困状况统计
  getPovertyStatistics(params = {}) {
    return request({
      url: '/families/poverty-statistics',
      method: 'get',
      params
    })
  },

  // 获取收入来源统计
  getIncomeSourceStatistics(params = {}) {
    return request({
      url: '/families/income-source-statistics',
      method: 'get',
      params
    })
  },

  // 获取村庄家庭分布统计
  getVillageFamilyDistribution(params = {}) {
    return request({
      url: '/families/village-distribution',
      method: 'get',
      params
    })
  },

  // ========== 数据导入导出 ==========

  // 批量导入家庭数据
  importFamilies(data) {
    return request({
      url: '/families/import',
      method: 'post',
      data,
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    })
  },

  // 导出家庭数据
  exportFamilies(params) {
    return request({
      url: '/families/export',
      method: 'get',
      params,
      responseType: 'blob'
    })
  },

  // 导出贫困家庭数据
  exportPovertyFamilies(params) {
    return request({
      url: '/families/export-poverty',
      method: 'get',
      params,
      responseType: 'blob'
    })
  },

  // ========== 关联数据 ==========

  // 获取家庭成员信息
  getFamilyMembers(familyId) {
    return request({
      url: `/families/${familyId}/members`,
      method: 'get'
    })
  },

  // 获取家庭农田信息
  getFamilyFields(familyId) {
    return request({
      url: `/families/${familyId}/fields`,
      method: 'get'
    })
  },

  // 获取家庭合作社信息
  getFamilyCooperative(familyId) {
    return request({
      url: `/families/${familyId}/cooperative`,
      method: 'get'
    })
  },

  // 获取家庭收入历史
  getFamilyIncomeHistory(familyId) {
    return request({
      url: `/families/${familyId}/income-history`,
      method: 'get'
    })
  },

  // ========== 特殊功能 ==========

  // 家庭贫困状况评估
  assessFamilyPoverty(familyId) {
    return request({
      url: `/families/${familyId}/assess-poverty`,
      method: 'post'
    })
  },

  // 获取家庭帮扶建议
  getFamilySupportSuggestions(familyId) {
    return request({
      url: `/families/${familyId}/support-suggestions`,
      method: 'get'
    })
  },

  // 更新家庭帮扶记录
  updateFamilySupportRecord(familyId, supportData) {
    return request({
      url: `/families/${familyId}/support-record`,
      method: 'post',
      data: supportData
    })
  }
}

export default familyAPI
