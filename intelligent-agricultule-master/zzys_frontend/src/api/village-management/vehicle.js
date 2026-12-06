import request from '@/utils/request'

export const vehicleAPI = {
  getVehicles(params) {
    return request({ url: '/vehicles', method: 'get', params })
  },
  getVehicleById(id) {
    return request({ url: `/vehicles/${id}`, method: 'get' })
  },
  createVehicle(data) {
    return request({ url: '/vehicles', method: 'post', data })
  },
  updateVehicle(id, data) {
    return request({ url: `/vehicles/${id}`, method: 'put', data })
  },
  deleteVehicle(id) {
    return request({ url: `/vehicles/${id}`, method: 'delete' })
  },
  batchDeleteVehicles(ids) {
    return request({ url: '/vehicles/batch-delete', method: 'post', data: { ids } })
  },
  getVehicleStatistics(params) {
    return request({ url: '/vehicles/statistics', method: 'get', params })
  }
}

export default vehicleAPI


