import request from '@/utils/request'

// ==================== 农民管理 ====================

/**
 * 获取农民列表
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
 */
export function getFarmerById(id) {
  return request({
    url: `/api/village/farmers/${id}`,
    method: 'get'
  })
}

/**
 * 创建农民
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
 */
export function deleteFarmer(id) {
  return request({
    url: `/api/village/farmers/${id}`,
    method: 'delete'
  })
}

/**
 * 获取农民统计信息
 */
export function getFarmerStatistics() {
  return request({
    url: '/api/village/farmers/statistics',
    method: 'get'
  })
}

/**
 * 批量导入农民数据
 */
export function importFarmers(data) {
  return request({
    url: '/api/village/farmers/import',
    method: 'post',
    data
  })
}

/**
 * 导出农民数据
 */
export function exportFarmers(params) {
  return request({
    url: '/api/village/farmers/export',
    method: 'get',
    params,
    responseType: 'blob'
  })
}

// ==================== 党员管理 ====================

/**
 * 获取党员列表
 */
export function getPartyMembers(params) {
  return request({
    url: '/api/village/party-members',
    method: 'get',
    params
  })
}

/**
 * 获取党员详情
 */
export function getPartyMemberById(id) {
  return request({
    url: `/api/village/party-members/${id}`,
    method: 'get'
  })
}

/**
 * 创建党员
 */
export function createPartyMember(data) {
  return request({
    url: '/api/village/party-members',
    method: 'post',
    data
  })
}

/**
 * 更新党员信息
 */
export function updatePartyMember(id, data) {
  return request({
    url: `/api/village/party-members/${id}`,
    method: 'put',
    data
  })
}

/**
 * 删除党员
 */
export function deletePartyMember(id) {
  return request({
    url: `/api/village/party-members/${id}`,
    method: 'delete'
  })
}

/**
 * 获取党员统计信息
 */
export function getPartyMemberStatistics() {
  return request({
    url: '/api/village/party-members/statistics',
    method: 'get'
  })
}

// ==================== 党费管理 ====================

/**
 * 获取党费记录列表
 */
export function getPartyDues(params) {
  return request({
    url: '/api/village/party-dues',
    method: 'get',
    params
  })
}

/**
 * 记录党费缴费
 */
export function recordPartyDuesPayment(data) {
  return request({
    url: '/api/village/party-dues/payment',
    method: 'post',
    data
  })
}

/**
 * 获取党费统计信息
 */
export function getPartyDuesStatistics(params) {
  return request({
    url: '/api/village/party-dues/statistics',
    method: 'get',
    params
  })
}

// ==================== 退役军人管理 ====================

/**
 * 获取退役军人列表
 */
export function getVeterans(params) {
  return request({
    url: '/village/veterans',
    method: 'get',
    params
  })
}

/**
 * 获取退役军人详情
 */
export function getVeteranById(id) {
  return request({
    url: `/village/veterans/${id}`,
    method: 'get'
  })
}

/**
 * 创建退役军人
 */
export function createVeteran(data) {
  return request({
    url: '/village/veterans',
    method: 'post',
    data
  })
}

/**
 * 更新退役军人信息
 */
export function updateVeteran(id, data) {
  return request({
    url: `/village/veterans/${id}`,
    method: 'put',
    data
  })
}

/**
 * 删除退役军人
 */
export function deleteVeteran(id) {
  return request({
    url: `/village/veterans/${id}`,
    method: 'delete'
  })
}

/**
 * 获取退役军人统计信息
 */
export function getVeteranStatistics() {
  return request({
    url: '/village/veterans/statistics',
    method: 'get'
  })
}

// ==================== 特殊人群管理 ====================

/**
 * 获取留守儿童列表
 */
export function getLeftBehindChildren(params) {
  return request({
    url: '/api/village/special-groups/children',
    method: 'get',
    params
  })
}

/**
 * 获取孤寡老人列表
 */
export function getElderlyAlone(params) {
  return request({
    url: '/api/village/special-groups/elderly',
    method: 'get',
    params
  })
}

/**
 * 获取残疾人士列表
 */
export function getDisabledPersons(params) {
  return request({
    url: '/api/village/special-groups/disabled',
    method: 'get',
    params
  })
}

// ==================== 资产管理 ====================

/**
 * 获取房屋资产列表
 */
export function getHouseAssets(params) {
  return request({
    url: '/api/village/assets/houses',
    method: 'get',
    params
  })
}

/**
 * 获取土地资产列表
 */
export function getLandAssets(params) {
  return request({
    url: '/api/village/assets/lands',
    method: 'get',
    params
  })
}

/**
 * 获取车辆资产列表
 */
export function getVehicleAssets(params) {
  return request({
    url: '/api/village/assets/vehicles',
    method: 'get',
    params
  })
}

// ==================== 资费管理 ====================

/**
 * 获取水费记录列表
 */
export function getWaterFees(params) {
  return request({
    url: '/api/village/fees/water',
    method: 'get',
    params
  })
}

/**
 * 记录水费缴费
 */
export function recordWaterFeePayment(data) {
  return request({
    url: '/api/village/fees/water/payment',
    method: 'post',
    data
  })
}

/**
 * 获取土地承包费记录列表
 */
export function getLandContractFees(params) {
  return request({
    url: '/api/village/fees/land-contract',
    method: 'get',
    params
  })
}

/**
 * 获取灌溉费记录列表
 */
export function getIrrigationFees(params) {
  return request({
    url: '/api/village/fees/irrigation',
    method: 'get',
    params
  })
}

// ==================== 3F管理 ====================

/**
 * 获取家庭信息列表
 */
export function getFamilies(params) {
  return request({
    url: '/api/village/families',
    method: 'get',
    params
  })
}

/**
 * 获取农民信息列表
 */
export function getFarmersInfo(params) {
  return request({
    url: '/api/village/farmers-info',
    method: 'get',
    params
  })
}

/**
 * 获取农田信息列表
 */
export function getFields(params) {
  return request({
    url: '/api/village/fields',
    method: 'get',
    params
  })
}

// ==================== 数据看板 ====================

/**
 * 获取村级管理数据看板
 */
export function getVillageDashboard(params) {
  return request({
    url: '/api/village/dashboard',
    method: 'get',
    params
  })
}

// ==================== 通用功能 ====================

/**
 * 批量导入数据
 */
export function importData(module, data) {
  return request({
    url: `/api/village/import/${module}`,
    method: 'post',
    data
  })
}

/**
 * 导出数据
 */
export function exportData(module, params) {
  return request({
    url: `/api/village/export/${module}`,
    method: 'get',
    params
  })
}
