import request from '@/utils/request'

// 居民管理API
export const getResidentPage = (params) => {
  return request({
    url: '/residents/page',
    method: 'post',
    data: params
  })
}

export const getResidentById = (id) => {
  return request({
    url: `/residents/${id}`,
    method: 'get'
  })
}

export const getResidentByIdCard = (idCardNumber) => {
  return request({
    url: `/residents/id-card/${idCardNumber}`,
    method: 'get'
  })
}

export const getResidentsByHouseholdId = (householdId) => {
  return request({
    url: `/residents/household/${householdId}`,
    method: 'get'
  })
}

export const getResidentsByName = (name) => {
  return request({
    url: `/residents/name/${name}`,
    method: 'get'
  })
}

export const smartQueryResidents = (data) => {
  return request({
    url: '/smart-query/residents',
    method: 'post',
    data
  })
}

export const createResident = (data) => {
  return request({
    url: '/residents',
    method: 'post',
    data
  })
}

export const updateResident = (id, data) => {
  return request({
    url: `/residents/${id}`,
    method: 'put',
    data
  })
}

export const deleteResident = (id) => {
  return request({
    url: `/residents/${id}`,
    method: 'delete'
  })
}

export const batchImportResidents = (data) => {
  return request({
    url: '/residents/batch-import',
    method: 'post',
    data
  })
}

export const exportResidents = (data) => {
  return request({
    url: '/residents/export',
    method: 'post',
    data
  })
}

export const getResidentStatistics = () => {
  return request({
    url: '/residents/statistics',
    method: 'get'
  })
}

export const getGenderStatistics = () => {
  return request({
    url: '/residents/statistics/gender',
    method: 'get'
  })
}

export const getEducationLevelStatistics = () => {
  return request({
    url: '/residents/statistics/education',
    method: 'get'
  })
}

export const getMaritalStatusStatistics = () => {
  return request({
    url: '/residents/statistics/marital',
    method: 'get'
  })
}
