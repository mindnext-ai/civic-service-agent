/**
 * API配置
 * 统一管理API相关的配置
 */

// API基础配置
export const API_CONFIG = {
  // 基础URL
  BASE_URL: process.env.VUE_APP_API_BASE_URL || 'http://localhost:8080/api',
  
  // Agent服务URL
  AGENT_URL: process.env.VUE_APP_AGENT_URL || 'http://localhost:8000',
  
  // 请求超时时间
  TIMEOUT: 10000,
  
  // 重试次数
  RETRY_COUNT: 3,
  
  // 重试延迟
  RETRY_DELAY: 1000
}

// API端点配置
export const API_ENDPOINTS = {
  // 认证相关
  AUTH: {
    LOGIN: "/auth/login",
    LOGOUT: "/auth/logout",
    REFRESH: "/auth/refresh",
    USER_INFO: "/auth/user",
  },

  // 用户管理
  USER: {
    LIST: "/users",
    DETAIL: "/users/:id",
    CREATE: "/users",
    UPDATE: "/users/:id",
    DELETE: "/users/:id",
  },

  // 部门管理
  DEPARTMENT: {
    LIST: "/departments",
    DETAIL: "/departments/:id",
    CREATE: "/departments",
    UPDATE: "/departments/:id",
    DELETE: "/departments/:id",
  },

  // 人员管理
  PERSONNEL: {
    LIST: "/personnel",
    DETAIL: "/personnel/:id",
    CREATE: "/personnel",
    UPDATE: "/personnel/:id",
    DELETE: "/personnel/:id",
  },

  // 居民管理
  RESIDENT: {
    LIST: "/residents",
    DETAIL: "/residents/:id",
    CREATE: "/residents",
    UPDATE: "/residents/:id",
    DELETE: "/residents/:id",
    SEARCH: "/residents/search",
  },

  // 智能查询
  SMART_QUERY: {
    QUERY: "/smart-query",
    SUGGESTIONS: "/smart-query/suggestions",
  },

  // 智能助手
  ASSISTANT: {
    CHAT: "/assistant/chat",
    GENERATE_REPORT: "/assistant/generate-report",
    DOWNLOAD_DOCUMENT: "/assistant/download-document",
    SUGGESTIONS: "/assistant/suggestions",
  },

  // 文件管理
  FILE: {
    UPLOAD: "/uploadFile/upload",
    DOWNLOAD: "/uploadFile/:id/download",
    DELETE: "/uploadFile/:id",
    LIST: "/uploadFile",
    DETAIL: "/uploadFile/:id",
    PREVIEW: "/uploadFile/:id/preview",
    ONLINE_PREVIEW: "/uploadFile/:id/online-preview",
  },

  // 数据统计
  STATISTICS: {
    POPULATION: "/statistics/population",
    ECONOMY: "/statistics/economy",
    SERVICE: "/statistics/service",
    AGRICULTURE: "/statistics/agriculture",
  },
};

// 响应状态码
export const HTTP_STATUS = {
  OK: 200,
  CREATED: 201,
  NO_CONTENT: 204,
  BAD_REQUEST: 400,
  UNAUTHORIZED: 401,
  FORBIDDEN: 403,
  NOT_FOUND: 404,
  INTERNAL_SERVER_ERROR: 500
}

// 错误码
export const ERROR_CODES = {
  SUCCESS: 200,
  FAILED: 500,
  PARAM_ERROR: 400,
  UNAUTHORIZED: 401,
  FORBIDDEN: 403,
  NOT_FOUND: 404,
  USER_NOT_FOUND: 1001,
  USER_ALREADY_EXISTS: 1002,
  USER_PASSWORD_ERROR: 1003,
  PERMISSION_DENIED: 2001,
  DATA_NOT_FOUND: 3001,
  DATA_ALREADY_EXISTS: 3002,
  FILE_NOT_FOUND: 4001,
  FILE_UPLOAD_FAILED: 4002,
  BUSINESS_ERROR: 5001,
  AGENT_SERVICE_ERROR: 7001
}

export default {
  API_CONFIG,
  API_ENDPOINTS,
  HTTP_STATUS,
  ERROR_CODES
}










