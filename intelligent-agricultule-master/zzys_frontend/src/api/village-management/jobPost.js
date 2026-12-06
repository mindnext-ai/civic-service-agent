import request from '@/utils/request'

/**
 * 岗位管理API接口
 */
export const jobPostAPI = {
  // ========== 基础功能 ==========
  
  // 获取岗位列表
  getJobPostList(params) {
    return request({
      url: '/village/job-posts',
      method: 'get',
      params
    })
  },

  // 获取岗位详情
  getJobPostById(id) {
    return request({
      url: `/village/job-posts/${id}`,
      method: 'get'
    })
  },

  // 创建岗位
  createJobPost(data) {
    return request({
      url: '/village/job-posts',
      method: 'post',
      data
    })
  },

  // 更新岗位信息
  updateJobPost(id, data) {
    return request({
      url: `/village/job-posts/${id}`,
      method: 'put',
      data
    })
  },

  // 删除岗位
  deleteJobPost(id) {
    return request({
      url: `/village/job-posts/${id}`,
      method: 'delete'
    })
  },

  // 批量删除岗位
  batchDeleteJobPosts(ids) {
    return request({
      url: '/village/job-posts/batch-delete',
      method: 'post',
      data: { ids }
    })
  },

  // ========== 统计功能 ==========

  // 获取岗位统计信息
  getJobPostStatistics() {
    return request({
      url: '/village/job-posts/statistics',
      method: 'get'
    })
  },

  // 获取行业分布统计
  getIndustryDistribution() {
    return request({
      url: '/village/job-posts/industry-distribution',
      method: 'get'
    })
  },

  // 获取薪资分布统计
  getSalaryDistribution() {
    return request({
      url: '/village/job-posts/salary-distribution',
      method: 'get'
    })
  }
}

export default jobPostAPI

