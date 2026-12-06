import request from '@/utils/request'

/**
 * 新闻API接口 - 简化版
 * 只保留实际需要的功能
 */
export const newsAPI = {
  // ========== 基础功能 ==========
  
  // 获取所有新闻 (按分类分组) - 首页使用
  getAllNewsGroupByCategory() {
    return request({
      url: '/news/all',
      method: 'get'
    })
  },

  // 根据分类获取新闻列表
  getNewsByCategory(category) {
    return request({
      url: `/news/category/${category}`,
      method: 'get'
    })
  },

  // 获取新闻详情
  getNewsById(id) {
    return request({
      url: `/news/${id}`,
      method: 'get'
    })
  },

  // 搜索新闻 - 首页搜索使用
  searchNews(keyword, category) {
    return request({
      url: '/news/search',
      method: 'get',
      params: {
        keyword,
        category
      }
    })
  },

  // ========== 管理功能 ==========

  // 分页获取新闻列表
  getNewsList(params) {
    return request({
      url: '/news/list',
      method: 'get',
      params
    })
  },

  // 创建新闻
  createNews(data) {
    return request({
      url: '/news',
      method: 'post',
      data
    })
  },

  // 更新新闻
  updateNews(id, data) {
    return request({
      url: `/news/${id}`,
      method: 'put',
      data
    })
  },

  // 删除新闻
  deleteNews(id) {
    return request({
      url: `/news/${id}`,
      method: 'delete'
    })
  },

  // 发布新闻
  publishNews(id) {
    return request({
      url: `/news/${id}/publish`,
      method: 'post'
    })
  },

  // ========== 统计功能 ==========

  // 增加阅读次数
  incrementViewCount(id) {
    return request({
      url: `/news/${id}/view`,
      method: 'post'
    })
  },

  // 获取新闻总览统计
  getNewsOverview() {
    return request({
      url: '/news/overview',
      method: 'get'
    })
  },

  // ========== 轮播图管理 ==========
  getCarouselImages() {
    return request({
      url: '/carousel/images',
      method: 'get'
    })
  },
  
  addCarouselImage(data) {
    return request({
      url: '/carousel/images',
      method: 'post',
      data
    })
  },
  
  updateCarouselImage(id, data) {
    return request({
      url: `/carousel/images/${id}`,
      method: 'put',
      data
    })
  },
  
  deleteCarouselImage(id) {
    return request({
      url: `/carousel/images/${id}`,
      method: 'delete'
    })
  }
}

export default newsAPI