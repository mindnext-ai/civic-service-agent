import request from '@/utils/request'

/**
 * 农田管理API接口
 * 按照项目统一风格设计
 */
export const fieldAPI = {
  // ========== 基础功能 ==========
  
  // 获取农田列表
  getFields(params) {
    return request({
      url: '/fields',
      method: 'get',
      params
    })
  },

  // 获取农田详情
  getFieldById(id) {
    return request({
      url: `/fields/${id}`,
      method: 'get'
    })
  },

  // 搜索农田
  searchFields(keyword, landType) {
    return request({
      url: '/fields/search',
      method: 'get',
      params: {
        keyword,
        landType
      }
    })
  },

  // 根据农民ID查询农田
  getFieldsByFarmerId(farmerId) {
    return request({
      url: `/fields/farmer/${farmerId}`,
      method: 'get'
    })
  },

  // 根据村庄ID查询农田
  getFieldsByVillageId(villageId) {
    return request({
      url: `/fields/village/${villageId}`,
      method: 'get'
    })
  },

  // 根据地理编码查询农田
  getFieldByLocationCode(locationCode) {
    return request({
      url: `/fields/location/${locationCode}`,
      method: 'get'
    })
  },

  // 根据作物类型查询农田
  getFieldsByCrop(crop) {
    return request({
      url: `/fields/crop/${crop}`,
      method: 'get'
    })
  },

  // ========== 管理功能 ==========

  // 创建农田
  createField(data) {
    return request({
      url: '/fields',
      method: 'post',
      data
    })
  },

  // 更新农田信息
  updateField(id, data) {
    return request({
      url: `/fields/${id}`,
      method: 'put',
      data
    })
  },

  // 删除农田
  deleteField(id) {
    return request({
      url: `/fields/${id}`,
      method: 'delete'
    })
  },

  // 批量删除农田
  batchDeleteFields(ids) {
    return request({
      url: '/fields/batch-delete',
      method: 'post',
      data: { ids }
    })
  },

  // 更新农田补贴状态
  updateFieldSubsidyStatus(id, subsidyStatus) {
    return request({
      url: `/fields/${id}/subsidy-status`,
      method: 'put',
      data: { subsidyStatus }
    })
  },

  // 更新农田土壤墒情
  updateFieldSoilMoisture(id, soilMoisture) {
    return request({
      url: `/fields/${id}/soil-moisture`,
      method: 'put',
      data: { soilMoisture }
    })
  },

  // 更新农田巡查记录
  updateFieldInspection(id, inspectionData) {
    return request({
      url: `/fields/${id}/inspection`,
      method: 'put',
      data: inspectionData
    })
  },

  // ========== 统计功能 ==========

  // 获取农田统计信息
  getFieldStatistics() {
    return request({
      url: '/fields/statistics',
      method: 'get'
    })
  },

  // 获取农田总览统计
  getFieldOverview() {
    return request({
      url: '/fields/overview',
      method: 'get'
    })
  },

  // 获取土地类型统计
  getLandTypeStatistics() {
    return request({
      url: '/fields/land-type-statistics',
      method: 'get'
    })
  },

  // 获取作物种植统计
  getCropStatistics() {
    return request({
      url: '/fields/crop-statistics',
      method: 'get'
    })
  },

  // 获取补贴状态统计
  getSubsidyStatistics() {
    return request({
      url: '/fields/subsidy-statistics',
      method: 'get'
    })
  },

  // 获取村庄农田分布统计
  getVillageFieldDistribution() {
    return request({
      url: '/fields/village-distribution',
      method: 'get'
    })
  },

  // 获取农田面积统计
  getFieldAreaStatistics() {
    return request({
      url: '/fields/area-statistics',
      method: 'get'
    })
  },

  // ========== 数据导入导出 ==========

  // 批量导入农田数据
  importFields(data) {
    return request({
      url: '/fields/import',
      method: 'post',
      data,
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    })
  },

  // 导出农田数据
  exportFields(params) {
    return request({
      url: '/fields/export',
      method: 'get',
      params,
      responseType: 'blob'
    })
  },

  // 导出补贴农田数据
  exportSubsidyFields(params) {
    return request({
      url: '/fields/export-subsidy',
      method: 'get',
      params,
      responseType: 'blob'
    })
  },

  // ========== 关联数据 ==========

  // 获取农田责任农民信息
  getFieldFarmer(fieldId) {
    return request({
      url: `/fields/${fieldId}/farmer`,
      method: 'get'
    })
  },

  // 获取农田所属村庄信息
  getFieldVillage(fieldId) {
    return request({
      url: `/fields/${fieldId}/village`,
      method: 'get'
    })
  },

  // 获取农田监测设备信息
  getFieldMonitorDevice(fieldId) {
    return request({
      url: `/fields/${fieldId}/monitor-device`,
      method: 'get'
    })
  },

  // 获取农田种植历史
  getFieldPlantingHistory(fieldId) {
    return request({
      url: `/fields/${fieldId}/planting-history`,
      method: 'get'
    })
  },

  // 获取农田施肥记录
  getFieldFertilizerRecords(fieldId) {
    return request({
      url: `/fields/${fieldId}/fertilizer-records`,
      method: 'get'
    })
  },

  // 获取农田灾害记录
  getFieldDisasterRecords(fieldId) {
    return request({
      url: `/fields/${fieldId}/disaster-records`,
      method: 'get'
    })
  },

  // ========== 特殊功能 ==========

  // 农田土壤质量评估
  assessFieldSoilQuality(fieldId) {
    return request({
      url: `/fields/${fieldId}/assess-soil-quality`,
      method: 'post'
    })
  },

  // 农田产量预测
  predictFieldYield(fieldId, predictionData) {
    return request({
      url: `/fields/${fieldId}/predict-yield`,
      method: 'post',
      data: predictionData
    })
  },

  // 农田种植建议
  getFieldPlantingSuggestions(fieldId) {
    return request({
      url: `/fields/${fieldId}/planting-suggestions`,
      method: 'get'
    })
  },

  // 农田灌溉建议
  getFieldIrrigationSuggestions(fieldId) {
    return request({
      url: `/fields/${fieldId}/irrigation-suggestions`,
      method: 'get'
    })
  },

  // 农田施肥建议
  getFieldFertilizerSuggestions(fieldId) {
    return request({
      url: `/fields/${fieldId}/fertilizer-suggestions`,
      method: 'get'
    })
  },

  // 农田病虫害预警
  getFieldPestWarning(fieldId) {
    return request({
      url: `/fields/${fieldId}/pest-warning`,
      method: 'get'
    })
  },

  // 农田环境监测数据
  getFieldEnvironmentalData(fieldId) {
    return request({
      url: `/fields/${fieldId}/environmental-data`,
      method: 'get'
    })
  },

  // 农田补贴申请
  applyFieldSubsidy(fieldId, subsidyData) {
    return request({
      url: `/fields/${fieldId}/apply-subsidy`,
      method: 'post',
      data: subsidyData
    })
  },

  // 农田流转申请
  applyFieldTransfer(fieldId, transferData) {
    return request({
      url: `/fields/${fieldId}/apply-transfer`,
      method: 'post',
      data: transferData
    })
  }
}

export default fieldAPI
