import request from '@/utils/request'

/**
 * 农业生产相关API接口
 */

// 农田管理
export const farmlandApi = {
  // 获取农田列表
  getFarmlands: (params) => request({
    url: '/agricultural/farmlands',
    method: 'get',
    params
  }),

  // 添加农田
  addFarmland: (data) => request({
    url: '/agricultural/farmlands',
    method: 'post',
    data
  }),

  // 更新农田
  updateFarmland: (data) => request({
    url: `/agricultural/farmlands/${data.id}`,
    method: 'put',
    data
  }),

  // 删除农田
  deleteFarmland: (id) => request({
    url: `/agricultural/farmlands/${id}`,
    method: 'delete'
  }),

  // 获取农田详情
  getFarmlandDetail: (id) => request({
    url: `/agricultural/farmlands/${id}`,
    method: 'get'
  })
}

// 种植计划管理
export const plantingPlanApi = {
  // 获取种植计划列表
  getPlantingPlans: (params) => request({
    url: '/agricultural/planting-plans',
    method: 'get',
    params
  }),

  // 创建种植计划
  createPlantingPlan: (data) => request({
    url: '/agricultural/planting-plans',
    method: 'post',
    data
  }),

  // 更新种植计划
  updatePlantingPlan: (data) => request({
    url: `/agricultural/planting-plans/${data.id}`,
    method: 'put',
    data
  }),

  // 删除种植计划
  deletePlantingPlan: (id) => request({
    url: `/agricultural/planting-plans/${id}`,
    method: 'delete'
  })
}

// 农机设备管理
export const machineryApi = {
  // 获取农机设备列表
  getMachinery: (params) => request({
    url: '/agricultural/machinery',
    method: 'get',
    params
  }),

  // 添加农机设备
  addMachinery: (data) => request({
    url: '/agricultural/machinery',
    method: 'post',
    data
  }),

  // 更新农机设备
  updateMachinery: (data) => request({
    url: `/agricultural/machinery/${data.id}`,
    method: 'put',
    data
  }),

  // 删除农机设备
  deleteMachinery: (id) => request({
    url: `/agricultural/machinery/${id}`,
    method: 'delete'
  }),

  // 农机调度申请
  scheduleMachinery: (data) => request({
    url: '/agricultural/machinery/schedule',
    method: 'post',
    data
  })
}

// 智能监控
export const monitoringApi = {
  // 获取传感器数据
  getSensorData: (params) => request({
    url: '/agricultural/sensor-data',
    method: 'get',
    params
  }),

  // 获取AI种植推荐
  getAIRecommendations: (params) => request({
    url: '/agricultural/ai-recommendations',
    method: 'get',
    params
  })
}

// 产品溯源
export const traceabilityApi = {
  // 获取产品溯源信息
  getProductTraceability: (productCode) => request({
    url: `/agricultural/traceability/${productCode}`,
    method: 'get'
  })
}

// 灾害预警
export const disasterApi = {
  // 获取自然灾害预警
  getDisasterWarnings: (params) => request({
    url: '/agricultural/disaster-warnings',
    method: 'get',
    params
  })
}

// 统计信息
export const statisticsApi = {
  // 获取农业生产统计
  getAgriculturalStatistics: () => request({
    url: '/agricultural/statistics',
    method: 'get'
  })
}

// 统一导出
export const agriculturalApi = {
  ...farmlandApi,
  ...plantingPlanApi,
  ...machineryApi,
  ...monitoringApi,
  ...traceabilityApi,
  ...disasterApi,
  ...statisticsApi
}
