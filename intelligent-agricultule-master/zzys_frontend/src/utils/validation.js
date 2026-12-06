/**
 * 验证工具类
 * 提供常用的数据验证方法
 */

import { REGEX } from '@/config/constants'

/**
 * 验证工具类
 */
export class ValidationUtils {
  /**
   * 验证字符串是否为空
   */
  static isBlank(str) {
    return !str || str.trim().length === 0
  }

  /**
   * 验证字符串是否不为空
   */
  static isNotBlank(str) {
    return !this.isBlank(str)
  }

  /**
   * 验证字符串长度
   */
  static checkLength(str, min, max) {
    if (this.isBlank(str)) {
      return { valid: false, message: '不能为空' }
    }
    if (str.length < min) {
      return { valid: false, message: `长度不能少于${min}个字符` }
    }
    if (str.length > max) {
      return { valid: false, message: `长度不能超过${max}个字符` }
    }
    return { valid: true }
  }

  /**
   * 验证手机号
   */
  static validatePhone(phone) {
    if (this.isBlank(phone)) {
      return { valid: false, message: '手机号不能为空' }
    }
    if (!REGEX.PHONE.test(phone)) {
      return { valid: false, message: '手机号格式不正确' }
    }
    return { valid: true }
  }

  /**
   * 验证邮箱
   */
  static validateEmail(email) {
    if (this.isBlank(email)) {
      return { valid: false, message: '邮箱不能为空' }
    }
    if (!REGEX.EMAIL.test(email)) {
      return { valid: false, message: '邮箱格式不正确' }
    }
    return { valid: true }
  }

  /**
   * 验证身份证号
   */
  static validateIdCard(idCard) {
    if (this.isBlank(idCard)) {
      return { valid: false, message: '身份证号不能为空' }
    }
    if (!REGEX.ID_CARD.test(idCard)) {
      return { valid: false, message: '身份证号格式不正确' }
    }
    return { valid: true }
  }

  /**
   * 验证邮政编码
   */
  static validatePostalCode(postalCode) {
    if (this.isBlank(postalCode)) {
      return { valid: false, message: '邮政编码不能为空' }
    }
    if (!REGEX.POSTAL_CODE.test(postalCode)) {
      return { valid: false, message: '邮政编码格式不正确' }
    }
    return { valid: true }
  }

  /**
   * 验证用户名
   */
  static validateUsername(username) {
    if (this.isBlank(username)) {
      return { valid: false, message: '用户名不能为空' }
    }
    if (!REGEX.USERNAME.test(username)) {
      return { valid: false, message: '用户名只能包含字母、数字和下划线，长度3-20位' }
    }
    return { valid: true }
  }

  /**
   * 验证密码
   */
  static validatePassword(password) {
    if (this.isBlank(password)) {
      return { valid: false, message: '密码不能为空' }
    }
    if (password.length < 6) {
      return { valid: false, message: '密码长度不能少于6位' }
    }
    if (password.length > 20) {
      return { valid: false, message: '密码长度不能超过20位' }
    }
    return { valid: true }
  }

  /**
   * 验证确认密码
   */
  static validateConfirmPassword(password, confirmPassword) {
    if (this.isBlank(confirmPassword)) {
      return { valid: false, message: '确认密码不能为空' }
    }
    if (password !== confirmPassword) {
      return { valid: false, message: '两次输入的密码不一致' }
    }
    return { valid: true }
  }

  /**
   * 验证数值范围
   */
  static validateRange(value, min, max) {
    if (value === null || value === undefined) {
      return { valid: false, message: '数值不能为空' }
    }
    if (value < min) {
      return { valid: false, message: `数值不能小于${min}` }
    }
    if (value > max) {
      return { valid: false, message: `数值不能大于${max}` }
    }
    return { valid: true }
  }

  /**
   * 验证数组是否为空
   */
  static validateArray(array, message = '数组不能为空') {
    if (!Array.isArray(array) || array.length === 0) {
      return { valid: false, message }
    }
    return { valid: true }
  }

  /**
   * 验证对象是否为空
   */
  static validateObject(obj, message = '对象不能为空') {
    if (!obj || Object.keys(obj).length === 0) {
      return { valid: false, message }
    }
    return { valid: true }
  }

  /**
   * 验证文件类型
   */
  static validateFileType(file, allowedTypes) {
    if (!file) {
      return { valid: false, message: '文件不能为空' }
    }
    if (!allowedTypes.includes(file.type)) {
      return { valid: false, message: '文件类型不支持' }
    }
    return { valid: true }
  }

  /**
   * 验证文件大小
   */
  static validateFileSize(file, maxSize) {
    if (!file) {
      return { valid: false, message: '文件不能为空' }
    }
    if (file.size > maxSize) {
      return { valid: false, message: `文件大小不能超过${this.formatFileSize(maxSize)}` }
    }
    return { valid: true }
  }

  /**
   * 格式化文件大小
   */
  static formatFileSize(bytes) {
    if (bytes === 0) return '0 B'
    const k = 1024
    const sizes = ['B', 'KB', 'MB', 'GB']
    const i = Math.floor(Math.log(bytes) / Math.log(k))
    return parseFloat((bytes / Math.pow(k, i)).toFixed(2)) + ' ' + sizes[i]
  }

  /**
   * 批量验证
   */
  static validateAll(validators) {
    for (const validator of validators) {
      const result = validator()
      if (!result.valid) {
        return result
      }
    }
    return { valid: true }
  }
}

export default ValidationUtils










