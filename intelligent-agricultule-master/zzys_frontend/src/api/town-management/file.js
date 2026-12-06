/**
 * 文件管理API
 * 提供文件上传、下载、预览、删除等功能
 */

import request from '@/utils/request'
import { API_ENDPOINTS } from '@/config/api'

// 文件上传
export const uploadFile = (file, authority, onProgress) => {
  const formData = new FormData()
  formData.append('file', file)
  formData.append('authority', authority)
  
  return request({
    url: API_ENDPOINTS.FILE.UPLOAD,
    method: 'post',
    data: formData,
    headers: {
      'Content-Type': 'multipart/form-data'
    },
    onUploadProgress: onProgress
  })
}

// 获取文件列表
export const getFileList = (params = {}) => {
  return request({
    url: API_ENDPOINTS.FILE.LIST,
    method: 'get',
    params: {
      authority: params.authority || 'all',
      search: params.search || '',
      page: params.page || 1,
      size: params.size || 10
    }
  })
}

// 删除文件
export const deleteFile = (fileId, authority) => {
  return request({
    url: API_ENDPOINTS.FILE.DELETE.replace(':id', fileId),
    method: 'delete',
    params: {
      authority: authority
    }
  })
}

// 根据ID获取文件详情
export const getFileById = (fileId, authority) => {
  return request({
    url: API_ENDPOINTS.FILE.DETAIL.replace(':id', fileId),
    method: 'get',
    params: {
      authority: authority
    }
  })
}

// 获取文件预览HTML
export const getFilePreviewHtml = (fileId) => {
  return request({
    url: API_ENDPOINTS.FILE.ONLINE_PREVIEW.replace(':id', fileId),
    method: 'get',
    responseType: 'text' // 重要：指定响应类型为文本
  })
}

// 下载文件
export const downloadFile = (fileId, fileName) => {
  return request({
    url: API_ENDPOINTS.FILE.DOWNLOAD.replace(':id', fileId),
    method: 'get',
    responseType: 'blob'
  }).then(response => {
    // 创建下载链接
    const url = window.URL.createObjectURL(new Blob([response]))
    const link = document.createElement('a')
    link.href = url
    link.setAttribute('download', fileName)
    document.body.appendChild(link)
    link.click()
    link.remove()
    window.URL.revokeObjectURL(url)
    return response
  })
}

// 批量上传文件
export const uploadMultipleFiles = (files, authority, onProgress) => {
  const uploadPromises = files.map((file, index) => {
    return uploadFile(file, authority, (progressEvent) => {
      if (onProgress) {
        onProgress(index, progressEvent)
      }
    })
  })
  
  return Promise.all(uploadPromises)
}

// 搜索文件
export const searchFiles = (keyword, authority = 'all') => {
  return getFileList({
    search: keyword,
    authority: authority
  })
}

// 获取文件详情
export const getFileDetail = (fileId) => {
  return request({
    url: `/api/files/detail/${fileId}`,
    method: 'get'
  })
}

// 更新文件权限
export const updateFileAuthority = (fileId, authority) => {
  return request({
    url: `/api/files/${fileId}/authority`,
    method: 'put',
    data: { authority }
  })
}

// 获取文件统计信息
export const getFileStatistics = (authority = 'all') => {
  return request({
    url: `/api/files/statistics`,
    method: 'get',
    params: { authority }
  })
}

// 文件类型验证
export const validateFileType = (file) => {
  const allowedTypes = [
    'application/vnd.ms-powerpoint',
    'application/vnd.openxmlformats-officedocument.presentationml.presentation',
    'application/msword',
    'application/vnd.openxmlformats-officedocument.wordprocessingml.document',
    'application/pdf'
  ]
  
  return allowedTypes.includes(file.type)
}

// 文件大小验证
export const validateFileSize = (file, maxSizeMB = 50) => {
  return file.size / 1024 / 1024 <= maxSizeMB
}

// 获取文件图标
export const getFileIcon = (fileName) => {
  const ext = fileName.split('.').pop()?.toLowerCase()
  const iconMap = {
    'ppt': 'Presentation',
    'pptx': 'Presentation',
    'doc': 'FileText',
    'docx': 'FileText',
    'pdf': 'FileText',
    'txt': 'FileText',
    'xls': 'FileSpreadsheet',
    'xlsx': 'FileSpreadsheet'
  }
  return iconMap[ext] || 'File'
}

// 格式化文件大小
export const formatFileSize = (bytes) => {
  if (bytes === 0) return '0 Bytes'
  
  const k = 1024
  const sizes = ['Bytes', 'KB', 'MB', 'GB']
  const i = Math.floor(Math.log(bytes) / Math.log(k))
  
  return parseFloat((bytes / Math.pow(k, i)).toFixed(2)) + ' ' + sizes[i]
}

// 权限映射
export const AUTHORITY_MAP = {
  'all': '全部',
  'party_build': '党建办',
  'economic_development': '经济发展办',
  'law_enforcement': '行政执法办',
  'convenience_service': '便民服务中心',
  'social_affairs': '社会事务办',
  'veteran_service': '退役军人服务站',
  'party_service': '党群服务中心',
  'party_politics': '党政办'
}

// 获取权限文本
export const getAuthorityText = (authority) => {
  return AUTHORITY_MAP[authority] || authority
}

// 获取权限类型（用于标签颜色）
export const getAuthorityType = (authority) => {
  if (authority === 'all') return 'success'
  return 'info'
}

// 检查文件是否可预览
export const canPreview = (fileName) => {
  const ext = fileName.split('.').pop()?.toLowerCase()
  // 支持预览的文件类型：PDF、Office文档、图片
  return ['pdf', 'doc', 'docx', 'ppt', 'pptx', 'xls', 'xlsx', 'jpg', 'jpeg', 'png', 'gif', 'bmp', 'webp'].includes(ext)
}

// 默认导出所有API方法
export default {
  uploadFile,
  uploadMultipleFiles,
  getFileList,
  deleteFile,
  getFileById,
  getFilePreviewHtml,
  downloadFile,
  searchFiles,
  getFileDetail,
  updateFileAuthority,
  getFileStatistics,
  validateFileType,
  validateFileSize,
  getFileIcon,
  formatFileSize,
  getAuthorityText,
  getAuthorityType,
  canPreview,
  AUTHORITY_MAP
}
