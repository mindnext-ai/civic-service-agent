import request from '@/utils/request'

/**
 * 镇情概况API接口
 */
export const townOverviewApi = {
  // 获取基础信息
  getBasicInfo() {
    return request({
      url: '/api/town-overview/basic-info',
      method: 'get'
    })
  },

  // 获取人口统计数据
  getPopulationData() {
    return request({
      url: '/api/town-overview/population',
      method: 'get'
    })
  },

  // 获取经济发展数据
  getEconomyData() {
    return request({
      url: '/api/town-overview/economy',
      method: 'get'
    })
  },

  // 获取土地资源数据
  getLandData() {
    return request({
      url: '/api/town-overview/land',
      method: 'get'
    })
  },

  // 获取特色产业数据
  getFeaturesData() {
    return request({
      url: '/api/town-overview/features',
      method: 'get'
    })
  },

  // 获取荣誉成就数据
  getHonorsData() {
    return request({
      url: '/api/town-overview/honors',
      method: 'get'
    })
  },

  // 获取工作动态数据
  getWorkUpdates() {
    return request({
      url: '/api/town-overview/work-updates',
      method: 'get'
    })
  }
}
