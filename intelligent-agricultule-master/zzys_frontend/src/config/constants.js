/**
 * 系统常量配置
 * 定义前端使用的各种常量
 */

// 系统信息
export const SYSTEM_INFO = {
  NAME: '智政云枢',
  VERSION: '2.0.0',
  DESCRIPTION: '基层智慧政务管理平台'
}

// 用户角色
export const USER_ROLES = {
  SUPER_ADMIN: 'SUPER_ADMIN',
  ADMIN: 'ADMIN',
  TOWN_ADMIN: 'TOWN_ADMIN',
  DEPARTMENT_MEMBER: 'DEPARTMENT_MEMBER',
  VILLAGE_ADMIN: 'VILLAGE_ADMIN'
}

// 权限类型
export const PERMISSION_TYPES = {
  READ: 'READ',
  WRITE: 'WRITE',
  DELETE: 'DELETE',
  EXPORT: 'EXPORT',
  IMPORT: 'IMPORT'
}

// 页面大小选项
export const PAGE_SIZES = [10, 20, 50, 100]

// 默认分页配置
export const PAGINATION_CONFIG = {
  DEFAULT_PAGE: 1,
  DEFAULT_SIZE: 10,
  MAX_SIZE: 100
}

// 文件上传配置
export const FILE_CONFIG = {
  MAX_SIZE: 10 * 1024 * 1024, // 10MB
  ALLOWED_TYPES: [
    'image/jpeg',
    'image/png',
    'image/gif',
    'application/pdf',
    'application/msword',
    'application/vnd.openxmlformats-officedocument.wordprocessingml.document',
    'application/vnd.ms-excel',
    'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet'
  ],
  ALLOWED_EXTENSIONS: ['.jpg', '.jpeg', '.png', '.gif', '.pdf', '.doc', '.docx', '.xls', '.xlsx']
}

// 状态常量
export const STATUS = {
  ENABLED: 1,
  DISABLED: 0,
  DELETED: 1,
  NOT_DELETED: 0
}

// 业务类型
export const BUSINESS_TYPES = {
  DEPARTMENT_TYPE_TOWN: 'TOWN',
  DEPARTMENT_TYPE_VILLAGE: 'VILLAGE',
  PERSONNEL_TYPE_LEADER: 'LEADER',
  PERSONNEL_TYPE_STAFF: 'STAFF',
  RESIDENT_TYPE_PERMANENT: 'PERMANENT',
  RESIDENT_TYPE_TEMPORARY: 'TEMPORARY'
}

// 智能助手相关
export const AGENT_CONFIG = {
  CHAT_TYPE_TEXT: 'TEXT',
  CHAT_TYPE_VOICE: 'VOICE',
  RESPONSE_TYPE_TEXT: 'TEXT',
  RESPONSE_TYPE_DOCUMENT: 'DOCUMENT',
  RESPONSE_TYPE_DATA: 'DATA',
  MAX_CHAT_HISTORY: 50
}

// 数据统计类型
export const STATISTICS_TYPES = {
  POPULATION: 'POPULATION',
  ECONOMY: 'ECONOMY',
  SERVICE: 'SERVICE',
  AGRICULTURE: 'AGRICULTURE'
}

// 统计周期
export const STATISTICS_PERIODS = {
  DAILY: 'DAILY',
  MONTHLY: 'MONTHLY',
  YEARLY: 'YEARLY'
}

// 通知类型
export const NOTIFICATION_TYPES = {
  SYSTEM: 'SYSTEM',
  BUSINESS: 'BUSINESS',
  REMINDER: 'REMINDER'
}

// 通知渠道
export const NOTIFICATION_CHANNELS = {
  EMAIL: 'EMAIL',
  SMS: 'SMS',
  WECHAT: 'WECHAT'
}

// 正则表达式
export const REGEX = {
  PHONE: /^1[3-9]\d{9}$/,
  EMAIL: /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/,
  ID_CARD: /^[1-9]\d{5}(18|19|20)\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\d{3}[0-9Xx]$/,
  POSTAL_CODE: /^[1-9]\d{5}$/,
  USERNAME: /^[a-zA-Z0-9_]{3,20}$/
}

// 日期格式
export const DATE_FORMATS = {
  DATE: 'YYYY-MM-DD',
  DATETIME: 'YYYY-MM-DD HH:mm:ss',
  TIME: 'HH:mm:ss',
  MONTH: 'YYYY-MM',
  YEAR: 'YYYY'
}

// 主题配置
export const THEME_CONFIG = {
  LIGHT: 'light',
  DARK: 'dark',
  AUTO: 'auto'
}

// 语言配置
export const LANGUAGE_CONFIG = {
  ZH_CN: 'zh-CN',
  EN_US: 'en-US'
}

// 缓存键
export const CACHE_KEYS = {
  USER_INFO: 'user_info',
  TOKEN: 'token',
  THEME: 'theme',
  LANGUAGE: 'language',
  SIDEBAR_COLLAPSED: 'sidebar_collapsed'
}

export default {
  SYSTEM_INFO,
  USER_ROLES,
  PERMISSION_TYPES,
  PAGE_SIZES,
  PAGINATION_CONFIG,
  FILE_CONFIG,
  STATUS,
  BUSINESS_TYPES,
  AGENT_CONFIG,
  STATISTICS_TYPES,
  STATISTICS_PERIODS,
  NOTIFICATION_TYPES,
  NOTIFICATION_CHANNELS,
  REGEX,
  DATE_FORMATS,
  THEME_CONFIG,
  LANGUAGE_CONFIG,
  CACHE_KEYS
}










