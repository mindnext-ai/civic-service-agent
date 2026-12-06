import request from '@/utils/request'

/**
 * 企业管理API接口
 * 按照项目统一风格设计
 */
export const enterpriseAPI = {
  // ========== 基础功能 ==========
  
  // 获取企业列表
  getEnterprises(params) {
    return request({
      url: '/enterprises',
      method: 'get',
      params
    })
  },

  // 获取企业详情
  getEnterpriseById(id) {
    return request({
      url: `/enterprises/${id}`,
      method: 'get'
    })
  },

  // 创建企业
  createEnterprise(data) {
    return request({
      url: '/enterprises',
      method: 'post',
      data
    })
  },

  // 更新企业
  updateEnterprise(id, data) {
    return request({
      url: `/enterprises/${id}`,
      method: 'put',
      data
    })
  },

  // 删除企业
  deleteEnterprise(id) {
    return request({
      url: `/enterprises/${id}`,
      method: 'delete'
    })
  },

  // 批量删除企业
  batchDeleteEnterprises(ids) {
    return request({
      url: '/enterprises/batch-delete',
      method: 'post',
      data: { ids }
    })
  },

  // ========== 统计功能 ==========
  
  // 获取企业统计信息
  getEnterpriseStatistics(params) {
    return request({
      url: '/enterprises/statistics',
      method: 'get',
      params
    })
  },

  // ========== 搜索功能 ==========
  
  // 根据企业名称搜索
  searchEnterprisesByName(name) {
    return request({
      url: '/enterprises/search/name',
      method: 'get',
      params: { name }
    })
  },

  // 根据法人代表搜索
  searchEnterprisesByLegalPerson(legalPerson) {
    return request({
      url: '/enterprises/search/legal-person',
      method: 'get',
      params: { legalPerson }
    })
  },

  // 根据行业类型搜索
  searchEnterprisesByIndustry(industry) {
    return request({
      url: '/enterprises/search/industry',
      method: 'get',
      params: { industry }
    })
  },

  // 根据经营状态搜索
  searchEnterprisesByStatus(status) {
    return request({
      url: '/enterprises/search/status',
      method: 'get',
      params: { status }
    })
  }
}

export default enterpriseAPI
