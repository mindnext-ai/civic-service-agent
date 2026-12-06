/**
 * API服务基类
 * 提供统一的API调用方法
 */

import axios from 'axios'
import { ElMessage, ElLoading } from 'element-plus'
import { API_CONFIG, HTTP_STATUS, ERROR_CODES } from '@/config/api'
import { CACHE_KEYS } from '@/config/constants'

/**
 * API服务基类
 */
export class ApiService {
  constructor() {
    this.instance = axios.create({
      baseURL: API_CONFIG.BASE_URL,
      timeout: API_CONFIG.TIMEOUT,
      headers: {
        'Content-Type': 'application/json'
      }
    })

    this.setupInterceptors()
  }

  /**
   * 设置请求和响应拦截器
   */
  setupInterceptors() {
    // 请求拦截器
    this.instance.interceptors.request.use(
      (config) => {
        // 添加认证token
        const token = this.getToken()
        if (token) {
          config.headers.Authorization = `Bearer ${token}`
        }

        // 添加请求ID用于追踪
        config.headers['X-Request-ID'] = this.generateRequestId()

        return config
      },
      (error) => {
        return Promise.reject(error)
      }
    )

    // 响应拦截器
    this.instance.interceptors.response.use(
      (response) => {
        const { data } = response

        // 检查业务状态码
        if (data.code && data.code !== HTTP_STATUS.OK) {
          this.handleBusinessError(data)
          return Promise.reject(new Error(data.message || '请求失败'))
        }

        return data
      },
      (error) => {
        this.handleHttpError(error)
        return Promise.reject(error)
      }
    )
  }

  /**
   * 获取认证token
   */
  getToken() {
    return localStorage.getItem(CACHE_KEYS.TOKEN)
  }

  /**
   * 生成请求ID
   */
  generateRequestId() {
    return Date.now().toString(36) + Math.random().toString(36).substr(2)
  }

  /**
   * 处理业务错误
   */
  handleBusinessError(data) {
    const { code, message } = data

    switch (code) {
      case ERROR_CODES.UNAUTHORIZED:
        this.handleUnauthorized()
        break
      case ERROR_CODES.FORBIDDEN:
        ElMessage.error('权限不足')
        break
      case ERROR_CODES.NOT_FOUND:
        ElMessage.error('资源不存在')
        break
      case ERROR_CODES.PARAM_ERROR:
        ElMessage.error(message || '参数错误')
        break
      default:
        ElMessage.error(message || '请求失败')
    }
  }

  /**
   * 处理HTTP错误
   */
  handleHttpError(error) {
    const { response } = error

    if (response) {
      const { status, data } = response

      switch (status) {
        case HTTP_STATUS.UNAUTHORIZED:
          this.handleUnauthorized()
          break
        case HTTP_STATUS.FORBIDDEN:
          ElMessage.error('权限不足')
          break
        case HTTP_STATUS.NOT_FOUND:
          ElMessage.error('资源不存在')
          break
        case HTTP_STATUS.INTERNAL_SERVER_ERROR:
          ElMessage.error('服务器内部错误')
          break
        default:
          ElMessage.error(data?.message || '请求失败')
      }
    } else {
      ElMessage.error('网络错误，请检查网络连接')
    }
  }

  /**
   * 处理未授权错误
   */
  handleUnauthorized() {
    // 清除本地存储的认证信息
    localStorage.removeItem(CACHE_KEYS.TOKEN)
    localStorage.removeItem(CACHE_KEYS.USER_INFO)

    // 跳转到登录页；已在登录页时不再跳转，避免 401 触发整页刷新死循环（闪屏）
    if (window.location.pathname !== '/login') {
      window.location.href = '/login'
    }
  }

  /**
   * GET请求
   */
  async get(url, params = {}, config = {}) {
    return this.instance.get(url, { params, ...config })
  }

  /**
   * POST请求
   */
  async post(url, data = {}, config = {}) {
    return this.instance.post(url, data, config)
  }

  /**
   * PUT请求
   */
  async put(url, data = {}, config = {}) {
    return this.instance.put(url, data, config)
  }

  /**
   * DELETE请求
   */
  async delete(url, config = {}) {
    return this.instance.delete(url, config)
  }

  /**
   * PATCH请求
   */
  async patch(url, data = {}, config = {}) {
    return this.instance.patch(url, data, config)
  }

  /**
   * 文件上传
   */
  async upload(url, file, onProgress = null) {
    const formData = new FormData()
    formData.append('file', file)

    return this.instance.post(url, formData, {
      headers: {
        'Content-Type': 'multipart/form-data'
      },
      onUploadProgress: (progressEvent) => {
        if (onProgress) {
          const percentCompleted = Math.round(
            (progressEvent.loaded * 100) / progressEvent.total
          )
          onProgress(percentCompleted)
        }
      }
    })
  }

  /**
   * 文件下载
   */
  async download(url, filename = null) {
    const response = await this.instance.get(url, {
      responseType: 'blob'
    })

    const blob = new Blob([response.data])
    const downloadUrl = window.URL.createObjectURL(blob)
    const link = document.createElement('a')
    link.href = downloadUrl
    link.download = filename || 'download'
    document.body.appendChild(link)
    link.click()
    document.body.removeChild(link)
    window.URL.revokeObjectURL(downloadUrl)
  }

  /**
   * 批量请求
   */
  async batch(requests) {
    return Promise.all(requests)
  }

  /**
   * 重试请求
   */
  async retry(requestFn, retryCount = API_CONFIG.RETRY_COUNT) {
    let lastError

    for (let i = 0; i < retryCount; i++) {
      try {
        return await requestFn()
      } catch (error) {
        lastError = error
        if (i < retryCount - 1) {
          await this.delay(API_CONFIG.RETRY_DELAY)
        }
      }
    }

    throw lastError
  }

  /**
   * 延迟函数
   */
  delay(ms) {
    return new Promise(resolve => setTimeout(resolve, ms))
  }

  /**
   * 取消请求
   */
  cancelRequest(requestId) {
    // 这里可以实现请求取消逻辑
  }
}

// 创建默认实例
const apiService = new ApiService()

export default apiService










