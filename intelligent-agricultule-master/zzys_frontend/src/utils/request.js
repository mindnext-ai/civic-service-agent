import axios from 'axios'
import { config } from '@/config'

const service = axios.create({
  baseURL: config.api.baseURL,
  timeout: config.api.timeout,
  headers: {
    'Content-Type': 'application/json',
    'X-Requested-With': 'XMLHttpRequest'
  }
})

// 请求拦截器
service.interceptors.request.use(config => {
  // 添加token到请求头
  const token = localStorage.getItem('token')
  if (token) {
    config.headers.Authorization = `Bearer ${token}`
  }
  return config
}, error => {
  return Promise.reject(error)
})

// 响应拦截器
service.interceptors.response.use(response => {
  // 如果响应类型是text，直接返回response.data（已经是字符串）
  // 如果是JSON，返回response.data（解析后的对象）
  return response.data
}, error => {
  console.error('[API Error]:', error)
  
  // 处理401未授权错误
  if (error.response && error.response.status === 401) {
    localStorage.removeItem('token')
    localStorage.removeItem('user')
    // 已在登录页时不再跳转，避免 401 触发整页刷新死循环（闪屏）
    if (window.location.pathname !== '/login') {
      window.location.href = '/login'
    }
  }
  
  // 处理其他错误
  if (error.response && error.response.data) {
    return Promise.reject(error.response.data)
  }
  
  return Promise.reject(error)
})

export default service