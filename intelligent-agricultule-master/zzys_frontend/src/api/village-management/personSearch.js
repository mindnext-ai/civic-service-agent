import request from '@/utils/request'

/**
 * 人员信息检索API
 */
export default {
  /**
   * 分页检索人员信息
   * @param {Object} params 检索参数
   */
  searchPersons(params) {
    return request({
      url: '/api/village/person-search/search',
      method: 'post',
      data: params
    })
  },

  /**
   * 根据身份证号获取完整的人员信息
   * @param {String} idCard 身份证号
   */
  getPersonByIdCard(idCard) {
    return request({
      url: `/api/village/person-search/id-card/${idCard}`,
      method: 'get'
    })
  },

  /**
   * 导出Excel
   * @param {Object} params 检索参数
   */
  exportToExcel(params) {
    return request({
      url: '/api/village/person-search/export',
      method: 'post',
      data: params,
      responseType: 'blob'
    })
  }
}
