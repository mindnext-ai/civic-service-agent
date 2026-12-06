import { MEMBER_STATUS_TEXT, ACTIVITY_TYPE_TEXT, APPROVAL_STATUS_TEXT } from './constants'

/**
 * 格式化日期
 * @param {string|Date} date - 日期字符串或Date对象
 * @param {string} format - 格式化模式，默认 'YYYY-MM-DD'
 * @returns {string} 格式化后的日期字符串
 */
export const formatDate = (date, format = 'YYYY-MM-DD') => {
  const d = new Date(date)
  const year = d.getFullYear()
  const month = String(d.getMonth() + 1).padStart(2, '0')
  const day = String(d.getDate()).padStart(2, '0')
  const hours = String(d.getHours()).padStart(2, '0')
  const minutes = String(d.getMinutes()).padStart(2, '0')
  
  return format
    .replace('YYYY', year)
    .replace('MM', month)
    .replace('DD', day)
    .replace('HH', hours)
    .replace('mm', minutes)
}

/**
 * 计算党龄
 * @param {string} joinDate - 入党日期
 * @returns {number} 党龄（年）
 */
export const calculatePartyAge = (joinDate) => {
  const join = new Date(joinDate)
  const now = new Date()
  return Math.floor((now - join) / (365 * 24 * 60 * 60 * 1000))
}

/**
 * 获取党员状态文本
 * @param {string} status - 状态代码
 * @returns {string} 状态文本
 */
export const getMemberStatusText = (status) => {
  return MEMBER_STATUS_TEXT[status] || '未知状态'
}

/**
 * 获取活动类型文本
 * @param {string} type - 活动类型代码
 * @returns {string} 活动类型文本
 */
export const getActivityTypeText = (type) => {
  return ACTIVITY_TYPE_TEXT[type] || '未知类型'
}

/**
 * 获取审批状态文本
 * @param {string} status - 审批状态代码
 * @returns {string} 审批状态文本
 */
export const getApprovalStatusText = (status) => {
  return APPROVAL_STATUS_TEXT[status] || '未知状态'
}

/**
 * 生成唯一ID
 * @returns {string} 唯一ID
 */
export const generateUniqueId = () => {
  return Date.now().toString(36) + Math.random().toString(36).substr(2)
}

/**
 * 格式化金额
 * @param {number} amount - 金额
 * @param {number} decimals - 小数位数，默认2位
 * @returns {string} 格式化后的金额字符串
 */
export const formatAmount = (amount, decimals = 2) => {
  return Number(amount).toFixed(decimals)
}

/**
 * 验证身份证号
 * @param {string} idNumber - 身份证号
 * @returns {boolean} 是否有效
 */
export const validateIdNumber = (idNumber) => {
  const reg = /(^\d{15}$)|(^\d{18}$)|(^\d{17}(\d|X|x)$)/
  return reg.test(idNumber)
}

/**
 * 验证手机号
 * @param {string} phone - 手机号
 * @returns {boolean} 是否有效
 */
export const validatePhone = (phone) => {
  const reg = /^1[3-9]\d{9}$/
  return reg.test(phone)
}

/**
 * 深拷贝对象
 * @param {Object} obj - 要拷贝的对象
 * @returns {Object} 拷贝后的新对象
 */
export const deepClone = (obj) => {
  if (obj === null || typeof obj !== 'object') return obj
  const copy = Array.isArray(obj) ? [] : {}
  Object.keys(obj).forEach(key => {
    copy[key] = deepClone(obj[key])
  })
  return copy
}

/**
 * 防抖函数
 * @param {Function} fn - 要执行的函数
 * @param {number} delay - 延迟时间（毫秒）
 * @returns {Function} 防抖后的函数
 */
export const debounce = (fn, delay) => {
  let timer = null
  return function (...args) {
    if (timer) clearTimeout(timer)
    timer = setTimeout(() => {
      fn.apply(this, args)
    }, delay)
  }
}

/**
 * 节流函数
 * @param {Function} fn - 要执行的函数
 * @param {number} limit - 时间限制（毫秒）
 * @returns {Function} 节流后的函数
 */
export const throttle = (fn, limit) => {
  let inThrottle
  return function (...args) {
    if (!inThrottle) {
      fn.apply(this, args)
      inThrottle = true
      setTimeout(() => inThrottle = false, limit)
    }
  }
}

/**
 * 获取文件扩展名
 * @param {string} filename - 文件名
 * @returns {string} 文件扩展名
 */
export const getFileExtension = (filename) => {
  return filename.slice((filename.lastIndexOf('.') - 1 >>> 0) + 2)
}

/**
 * 格式化文件大小
 * @param {number} bytes - 文件大小（字节）
 * @returns {string} 格式化后的文件大小
 */
export const formatFileSize = (bytes) => {
  if (bytes === 0) return '0 B'
  const k = 1024
  const sizes = ['B', 'KB', 'MB', 'GB', 'TB']
  const i = Math.floor(Math.log(bytes) / Math.log(k))
  return parseFloat((bytes / Math.pow(k, i)).toFixed(2)) + ' ' + sizes[i]
} 