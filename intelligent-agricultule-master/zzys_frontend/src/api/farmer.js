import request from '@/utils/request'

// ==================== 农民管理API ====================

/**
 * 获取农民列表
 * @param {Object} params - 查询参数
 * @param {number} params.page - 页码
 * @param {number} params.pageSize - 每页数量
 * @param {string} params.farmerName - 农民姓名
 * @param {string} params.idCard - 身份证号
 * @param {string} params.phone - 联系电话
 * @param {number} params.status - 在籍状态
 * @returns {Promise} API响应
 */
export function getFarmers(params) {
  return request({
    url: '/api/village/farmers',
    method: 'get',
    params
  })
}

/**
 * 获取农民详情
 * @param {number} id - 农民ID
 * @returns {Promise} API响应
 */
export function getFarmerById(id) {
  return request({
    url: `/api/village/farmers/${id}`,
    method: 'get'
  })
}

/**
 * 创建农民
 * @param {Object} data - 农民数据
 * @returns {Promise} API响应
 */
export function createFarmer(data) {
  return request({
    url: '/api/village/farmers',
    method: 'post',
    data
  })
}

/**
 * 更新农民信息
 * @param {number} id - 农民ID
 * @param {Object} data - 更新的农民数据
 * @returns {Promise} API响应
 */
export function updateFarmer(id, data) {
  return request({
    url: `/api/village/farmers/${id}`,
    method: 'put',
    data
  })
}

/**
 * 删除农民
 * @param {number} id - 农民ID
 * @returns {Promise} API响应
 */
export function deleteFarmer(id) {
  return request({
    url: `/api/village/farmers/${id}`,
    method: 'delete'
  })
}

/**
 * 获取农民统计信息
 * @returns {Promise} API响应
 */
export function getFarmerStatistics() {
  return request({
    url: '/api/village/farmers/statistics',
    method: 'get'
  })
}

/**
 * 批量导入农民数据
 * @param {FormData} data - 包含Excel文件的FormData
 * @returns {Promise} API响应
 */
export function importFarmers(data) {
  return request({
    url: '/api/village/farmers/import',
    method: 'post',
    data,
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

/**
 * 导出农民数据
 * @param {Object} params - 导出参数
 * @returns {Promise} API响应 (blob)
 */
export function exportFarmers(params) {
  return request({
    url: '/api/village/farmers/export',
    method: 'get',
    params,
    responseType: 'blob'
  })
}

/**
 * 批量删除农民
 * @param {Array} ids - 农民ID数组
 * @returns {Promise} API响应
 */
export function batchDeleteFarmers(ids) {
  return request({
    url: '/api/village/farmers/batch-delete',
    method: 'post',
    data: { ids }
  })
}

/**
 * 更新农民状态
 * @param {number} id - 农民ID
 * @param {number} status - 新状态
 * @returns {Promise} API响应
 */
export function updateFarmerStatus(id, status) {
  return request({
    url: `/api/village/farmers/${id}/status`,
    method: 'put',
    data: { status }
  })
}

/**
 * 获取农民家庭信息
 * @param {number} farmerId - 农民ID
 * @returns {Promise} API响应
 */
export function getFarmerFamily(farmerId) {
  return request({
    url: `/api/village/farmers/${farmerId}/family`,
    method: 'get'
  })
}

/**
 * 获取农民农田信息
 * @param {number} farmerId - 农民ID
 * @returns {Promise} API响应
 */
export function getFarmerFields(farmerId) {
  return request({
    url: `/api/village/farmers/${farmerId}/fields`,
    method: 'get'
  })
}
