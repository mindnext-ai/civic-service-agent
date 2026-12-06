import request from '@/utils/request'

/**
 * 房屋管理API接口
 * 按照项目统一风格设计
 */
export const houseAPI = {
  // ========== 基础功能 ==========
  
  // 获取房屋列表
  getHouses(params) {
    return request({
      url: '/houses',
      method: 'get',
      params
    })
  },

  // 获取房屋详情
  getHouseById(id) {
    return request({
      url: `/houses/${id}`,
      method: 'get'
    })
  },

  // 创建房屋
  createHouse(data) {
    return request({
      url: '/houses',
      method: 'post',
      data
    })
  },

  // 更新房屋
  updateHouse(id, data) {
    return request({
      url: `/houses/${id}`,
      method: 'put',
      data
    })
  },

  // 删除房屋
  deleteHouse(id) {
    return request({
      url: `/houses/${id}`,
      method: 'delete'
    })
  },

  // 批量删除房屋
  batchDeleteHouses(ids) {
    return request({
      url: '/houses/batch-delete',
      method: 'post',
      data: { ids }
    })
  },

  // ========== 统计功能 ==========
  
  // 获取房屋统计信息
  getHouseStatistics(params) {
    return request({
      url: '/houses/statistics',
      method: 'get',
      params
    })
  },

  // ========== 搜索功能 ==========
  
  // 根据地址搜索房屋
  searchHousesByAddress(address) {
    return request({
      url: '/houses/search/address',
      method: 'get',
      params: { address }
    })
  },

  // 根据户主搜索房屋
  searchHousesByOwner(owner) {
    return request({
      url: '/houses/search/owner',
      method: 'get',
      params: { owner }
    })
  },

  // 根据用途搜索房屋
  searchHousesByType(type) {
    return request({
      url: '/houses/search/type',
      method: 'get',
      params: { type }
    })
  }
}

export default houseAPI