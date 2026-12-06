import request from '@/utils/request'

/**
 * 岗位申请API接口
 */
export const jobApplicationAPI = {
  // ========== 基础功能 ==========
  
  // 获取申请列表
  getJobApplicationList(params) {
    return request({
      url: '/village/job-applications',
      method: 'get',
      params
    })
  },

  // 获取申请详情
  getJobApplicationById(id) {
    return request({
      url: `/village/job-applications/${id}`,
      method: 'get'
    })
  },

  // 提交申请
  createJobApplication(data) {
    return request({
      url: '/village/job-applications',
      method: 'post',
      data
    })
  },

  // 更新申请信息
  updateJobApplication(id, data) {
    return request({
      url: `/village/job-applications/${id}`,
      method: 'put',
      data
    })
  },

  // 删除申请
  deleteJobApplication(id) {
    return request({
      url: `/village/job-applications/${id}`,
      method: 'delete'
    })
  },

  // ========== 统计功能 ==========

  // 获取申请统计信息
  getApplicationStatistics() {
    return request({
      url: '/village/job-applications/statistics',
      method: 'get'
    })
  }
}

export default jobApplicationAPI

