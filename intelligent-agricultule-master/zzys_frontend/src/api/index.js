import request from '@/utils/request'
import { farmerAPI } from './village-management/farmer'
import { familyAPI } from './village-management/family'
import { fieldAPI } from './village-management/field'
import { partyMemberAPI } from './village-management/partyMember'
import { partyActivityAPI } from './village-management/partyActivity'
import { partyDuesPaymentAPI } from './village-management/partyDuesPayment'

// 待办事项API
export const taskAPI = {
  // 获取我的任务列表
  getMyTasks(params) {
    return request({
      url: '/api/tasks/my-tasks',
      method: 'get',
      params
    })
  },

  // 分页获取我的任务列表
  getMyTasksPage(params) {
    return request({
      url: '/api/tasks/my-tasks/page',
      method: 'get',
      params
    })
  },

  // 获取任务详情
  getTaskById(id) {
    return request({
      url: `/api/tasks/${id}`,
      method: 'get'
    })
  },

  // 创建任务
  createTask(data) {
    return request({
      url: '/api/tasks',
      method: 'post',
      data
    })
  },

  // 更新任务
  updateTask(id, data) {
    return request({
      url: `/api/tasks/${id}`,
      method: 'put',
      data
    })
  },

  // 删除任务
  deleteTask(id) {
    return request({
      url: `/api/tasks/${id}`,
      method: 'delete'
    })
  },

  // 完成任务
  completeTask(id, completionNotes) {
    return request({
      url: `/api/tasks/${id}/complete`,
      method: 'post',
      data: { completionNotes }
    })
  },

  // 取消任务
  cancelTask(id) {
    return request({
      url: `/api/tasks/${id}/cancel`,
      method: 'post'
    })
  },

  // 分配任务给用户
  assignTaskToUser(taskId, userId) {
    return request({
      url: `/api/tasks/${taskId}/assign/${userId}`,
      method: 'post'
    })
  },

  // 获取任务统计
  getTaskStatistics() {
    return request({
      url: '/api/tasks/my-tasks/statistics',
      method: 'get'
    })
  },

  // 获取逾期任务
  getOverdueTasks() {
    return request({
      url: '/api/tasks/my-tasks/overdue',
      method: 'get'
    })
  },

  // 获取今日到期任务
  getTodayTasks() {
    return request({
      url: '/api/tasks/my-tasks/today',
      method: 'get'
    })
  },

  // 获取紧急任务
  getUrgentTasks() {
    return request({
      url: '/api/tasks/my-tasks/urgent',
      method: 'get'
    })
  },

  // 搜索任务
  searchTasks(keyword) {
    return request({
      url: '/api/tasks/my-tasks/search',
      method: 'get',
      params: { keyword }
    })
  },

  // 获取我创建的任务
  getTasksCreatedByMe() {
    return request({
      url: '/api/tasks/created-by-me',
      method: 'get'
    })
  }
}

// 认证相关API
export const authAPI = {
  // 用户登录
  login(data) {
    return request({
      url: '/auth/login',
      method: 'post',
      data
    })
  },
  
  // 用户登出
  logout() {
    return request({
      url: '/auth/logout',
      method: 'post'
    })
  },
  
  // 获取当前用户信息
  getCurrentUser() {
    return request({
      url: '/auth/user',
      method: 'get'
    })
  }
}

// 用户管理API
export const userAPI = {
  // 分页获取用户列表（带搜索）
  getUsers(params) {
    return request({
      url: '/users',
      method: 'get',
      params
    })
  },

  // 获取用户详情
  getUserById(id) {
    return request({
      url: `/users/${id}`,
      method: 'get'
    })
  },

  // 创建用户
  createUser(data) {
    return request({
      url: '/users',
      method: 'post',
      data
    })
  },

  // 更新用户信息
  updateUser(id, data) {
    return request({
      url: `/users/${id}`,
      method: 'put',
      data
    })
  },

  // 更新用户角色
  updateUserRole(id, role) {
    return request({
      url: `/users/${id}/role`,
      method: 'put',
      data: { role }
    })
  },

  // 删除用户
  deleteUser(id) {
    return request({
      url: `/users/${id}`,
      method: 'delete'
    })
  },

  // 批量删除用户
  batchDelete(ids) {
    return request({
      url: '/users/batch',
      method: 'delete',
      data: ids
    })
  },

  // 修改密码（需要旧密码）
  changePassword(id, oldPassword, newPassword) {
    return request({
      url: `/users/${id}/change-password`,
      method: 'post',
      params: {
        oldPassword: oldPassword,
        newPassword: newPassword
      }
    })
  },

  // 重置密码（管理员操作，不需要旧密码）
  resetPassword(id, newPassword) {
    return request({
      url: `/users/${id}/reset-password`,
      method: 'post',
      params: {
        newPassword
      }
    })
  }
}

// 部门管理API
export const departmentAPI = {
  // 获取部门列表
  getDepartments() {
    return request({
      url: '/departments',
      method: 'get'
    })
  },
  
  // 分页获取部门列表
  getDepartmentsPage(params) {
    return request({
      url: '/departments/page',
      method: 'get',
      params
    })
  },
  
  // 获取部门详情
  getDepartment(id) {
    return request({
      url: `/departments/${id}`,
      method: 'get'
    })
  },
  
  // 创建部门
  createDepartment(data) {
    return request({
      url: '/departments',
      method: 'post',
      data
    })
  },
  
  // 更新部门信息
  updateDepartment(id, data) {
    return request({
      url: `/departments/${id}`,
      method: 'put',
      data
    })
  },
  
  // 删除部门
  deleteDepartment(id) {
    return request({
      url: `/departments/${id}`,
      method: 'delete'
    })
  }
}

// 人员管理API
export const personnelAPI = {
  // 获取人员列表
  getPersonnel() {
    return request({
      url: '/personnel',
      method: 'get'
    })
  },
  
  // 分页获取人员列表
  getPersonnelPage(params) {
    return request({
      url: '/personnel/page',
      method: 'get',
      params
    })
  },
  
  // 获取人员详情
  getPersonnelById(id) {
    return request({
      url: `/personnel/${id}`,
      method: 'get'
    })
  },
  
  // 添加人员
  createPersonnel(data) {
    return request({
      url: '/personnel',
      method: 'post',
      data
    })
  },
  
  // 更新人员信息
  updatePersonnel(id, data) {
    return request({
      url: `/personnel/${id}`,
      method: 'put',
      data
    })
  },
  
  // 删除人员
  deletePersonnel(id) {
    return request({
      url: `/personnel/${id}`,
      method: 'delete'
    })
  },
  
  // 根据部门获取人员
  getPersonnelByDepartment(departmentId) {
    return request({
      url: `/personnel/department/${departmentId}`,
      method: 'get'
    })
  }
}

// 智慧政务助手API
export const assistantAPI = {
  // 智能问答
  chat(data) {
    return request({
      url: '/assistant/chat',
      method: 'post',
      data
    })
  },
  
  // 生成工作报告
  generateReport(data) {
    return request({
      url: '/assistant/generate-report',
      method: 'post',
      data
    })
  },
  
  // 获取建议问题
  getSuggestions() {
    return request({
      url: '/assistant/suggestions',
      method: 'get'
    })
  },
  
  // 下载文档
  downloadDocument(data) {
    return request({
      url: '/assistant/download-document',
      method: 'post',
      data
    })
  }
}

// 数据统计API
export const statisticsAPI = {
  // 获取人口统计数据
  getPopulationStatistics() {
    return request({
      url: '/statistics/population',
      method: 'get'
    })
  },
  
  // 获取经济统计数据
  getEconomyStatistics() {
    return request({
      url: '/statistics/economy',
      method: 'get'
    })
  },
  
  // 获取服务统计数据
  getServiceStatistics() {
    return request({
      url: '/statistics/services',
      method: 'get'
    })
  },
  
  // 获取人员统计
  getPersonnelStatistics() {
    return request({
      url: '/statistics/personnel',
      method: 'get'
    })
  },
  
  // 获取综合统计数据
  getOverviewStatistics() {
    return request({
      url: '/statistics/overview',
      method: 'get'
    })
  }
}

// 居民管理API
export const residentAPI = {
  // 分页查询居民信息
  getResidentPage(params) {
    return request({
      url: '/residents/page',
      method: 'post',
      data: params
    })
  },
  
  // 根据ID查询居民信息
  getResidentById(id) {
    return request({
      url: `/residents/${id}`,
      method: 'get'
    })
  },
  
  // 根据身份证号查询居民
  getResidentByIdCard(idCardNumber) {
    return request({
      url: `/residents/id-card/${idCardNumber}`,
      method: 'get'
    })
  },
  
  // 根据户号查询居民列表
  getResidentsByHouseholdId(householdId) {
    return request({
      url: `/residents/household/${householdId}`,
      method: 'get'
    })
  },
  
  // 根据姓名模糊查询居民列表
  getResidentsByName(name) {
    return request({
      url: `/residents/name/${name}`,
      method: 'get'
    })
  },
  
  // 智能查询居民信息
  smartQueryResidents(data) {
    return request({
      url: '/smart-query/residents',
      method: 'post',
      data
    })
  },
  
  // 添加居民
  createResident(data) {
    return request({
      url: '/residents',
      method: 'post',
      data
    })
  },
  
  // 更新居民信息
  updateResident(id, data) {
    return request({
      url: `/residents/${id}`,
      method: 'put',
      data
    })
  },
  
  // 删除居民
  deleteResident(id) {
    return request({
      url: `/residents/${id}`,
      method: 'delete'
    })
  },
  
  // 批量导入居民信息
  batchImportResidents(data) {
    return request({
      url: '/residents/batch-import',
      method: 'post',
      data
    })
  },
  
  // 导出居民信息
  exportResidents(data) {
    return request({
      url: '/residents/export',
      method: 'post',
      data
    })
  },
  
  // 获取居民统计信息
  getResidentStatistics() {
    return request({
      url: '/residents/statistics',
      method: 'get'
    })
  },
  
  // 获取性别统计
  getGenderStatistics() {
    return request({
      url: '/residents/statistics/gender',
      method: 'get'
    })
  },
  
  // 获取文化程度统计
  getEducationLevelStatistics() {
    return request({
      url: '/residents/statistics/education',
      method: 'get'
    })
  },
  
  // 获取婚姻状况统计
  getMaritalStatusStatistics() {
    return request({
      url: '/residents/statistics/marital',
      method: 'get'
    })
  }
}

// 户主管理API
export const householdAPI = {
  // 根据户号查询户主信息
  getHouseholdByNumber(householdNumber) {
    return request({
      url: `/households/number/${householdNumber}`,
      method: 'get'
    })
  },
  
  // 根据户主姓名查询户主信息
  getHouseholdsByHeadName(headName) {
    return request({
      url: `/households/name/${headName}`,
      method: 'get'
    })
  },
  
  // 根据住址查询户主信息
  getHouseholdsByAddress(address) {
    return request({
      url: `/households/address/${address}`,
      method: 'get'
    })
  },
  
  // 获取户主统计信息
  getHouseholdStatistics() {
    return request({
      url: '/households/statistics',
      method: 'get'
    })
  },
  
  // 添加户主
  createHousehold(data) {
    return request({
      url: '/households',
      method: 'post',
      data
    })
  },
  
  // 更新户主信息
  updateHousehold(id, data) {
    return request({
      url: `/households/${id}`,
      method: 'put',
      data
    })
  },
  
  // 删除户主
  deleteHousehold(id) {
    return request({
      url: `/households/${id}`,
      method: 'delete'
    })
  }
}

// 智能查询API
export const smartQueryAPI = {
  // 智能查询居民信息
  smartQueryResidents(data) {
    return request({
      url: '/smart-query/residents',
      method: 'post',
      data
    })
  },
  
  // 解析自然语言查询
  parseQuery(query) {
    return request({
      url: '/smart-query/parse',
      method: 'post',
      data: { query }
    })
  },
  
  // 获取查询建议
  getQuerySuggestions() {
    return request({
      url: '/smart-query/suggestions',
      method: 'get'
    })
  }
}

// 文件管理API
export const fileAPI = {
  // 获取文件列表
  getFiles() {
    return request({
      url: '/files',
      method: 'get'
    })
  },
  
  // 分页获取文件列表
  getFilesPage(params) {
    return request({
      url: '/files/page',
      method: 'get',
      params
    })
  },
  
  // 上传文件
  uploadFile(data) {
    return request({
      url: '/files/upload',
      method: 'post',
      data,
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    })
  },
  
  // 下载文件
  downloadFile(id) {
    return request({
      url: `/files/${id}/download`,
      method: 'get',
      responseType: 'blob'
    })
  },
  
  // 删除文件
  deleteFile(id) {
    return request({
      url: `/files/${id}`,
      method: 'delete'
    })
  },
  
  // 获取文件详情
  getFile(id) {
    return request({
      url: `/files/${id}`,
      method: 'get'
    })
  }
}

// 通知API
export const notificationAPI = {
  // 获取我的通知列表
  getMyNotifications() {
    return request({
      url: '/notifications/my-notifications',
      method: 'get'
    })
  },
  
  // 分页获取我的通知列表
  getMyNotificationsPage(params) {
    return request({
      url: '/notifications/my-notifications/page',
      method: 'get',
      params
    })
  },
  
  // 获取未读通知数量
  getUnreadCount() {
    return request({
      url: '/notifications/my-notifications/unread-count',
      method: 'get'
    })
  },
  
  // 标记通知为已读
  markAsRead(id) {
    return request({
      url: `/notifications/${id}/read`,
      method: 'put'
    })
  },
  
  // 标记所有通知为已读
  markAllAsRead() {
    return request({
      url: '/notifications/mark-all-read',
      method: 'put'
    })
  },
  
  // 删除通知
  deleteNotification(id) {
    return request({
      url: `/notifications/${id}`,
      method: 'delete'
    })
  }
}

// 村级管理API
export const villageAPI = {
  // 党员管理
  partyMembers: {
    getList: (params) => request({ url: '/api/village/party-members', method: 'get', params }),
    getById: (id) => request({ url: `/api/village/party-members/${id}`, method: 'get' }),
    create: (data) => request({ url: '/api/village/party-members', method: 'post', data }),
    update: (id, data) => request({ url: `/api/village/party-members/${id}`, method: 'put', data }),
    delete: (id) => request({ url: `/api/village/party-members/${id}`, method: 'delete' }),
    getStatistics: () => request({ url: '/api/village/party-members/statistics', method: 'get' })
  },
  
  // 党费管理
  partyDues: {
    getList: (params) => request({ url: '/api/village/party-dues', method: 'get', params }),
    recordPayment: (data) => request({ url: '/api/village/party-dues/payment', method: 'post', data }),
    getStatistics: (params) => request({ url: '/api/village/party-dues/statistics', method: 'get', params })
  },
  
  // 退役军人管理
  veterans: {
    getList: (params) => request({ url: '/village/veterans', method: 'get', params }),
    getById: (id) => request({ url: `/village/veterans/${id}`, method: 'get' }),
    create: (data) => request({ url: '/village/veterans', method: 'post', data }),
    update: (id, data) => request({ url: `/village/veterans/${id}`, method: 'put', data }),
    delete: (id) => request({ url: `/village/veterans/${id}`, method: 'delete' }),
    getStatistics: () => request({ url: '/village/veterans/statistics', method: 'get' })
  },
  
  // 特殊人群管理
  specialGroups: {
    children: {
      getList: (params) => request({ url: '/api/village/special-groups/children', method: 'get', params })
    },
    elderly: {
      getList: (params) => request({ url: '/api/village/special-groups/elderly', method: 'get', params })
    },
    disabled: {
      getList: (params) => request({ url: '/api/village/special-groups/disabled', method: 'get', params })
    }
  },
  
  // 资产管理
  assets: {
    houses: {
      getList: (params) => request({ url: '/api/village/assets/houses', method: 'get', params })
    },
    lands: {
      getList: (params) => request({ url: '/api/village/assets/lands', method: 'get', params })
    },
    vehicles: {
      getList: (params) => request({ url: '/api/village/assets/vehicles', method: 'get', params })
    }
  },
  
  // 资费管理
  fees: {
    water: {
      getList: (params) => request({ url: '/api/village/fees/water', method: 'get', params }),
      recordPayment: (data) => request({ url: '/api/village/fees/water/payment', method: 'post', data })
    },
    landContract: {
      getList: (params) => request({ url: '/api/village/fees/land-contract', method: 'get', params })
    },
    irrigation: {
      getList: (params) => request({ url: '/api/village/fees/irrigation', method: 'get', params })
    }
  },
  
  // 3F管理
  families: {
    getList: (params) => request({ url: '/api/village/families', method: 'get', params })
  },
  farmersInfo: {
    getList: (params) => request({ url: '/api/village/farmers-info', method: 'get', params })
  },
  fields: {
    getList: (params) => request({ url: '/api/village/fields', method: 'get', params })
  },
  
  // 数据看板
  dashboard: {
    getVillageDashboard: (params) => request({ url: '/api/village/dashboard', method: 'get', params })
  },
  
      // 人口管理
      householdRegistration: {
    getList: (params) => request({ url: '/api/village/household-registration', method: 'get', params }),
    getById: (id) => request({ url: `/api/village/household-registration/${id}`, method: 'get' }),
    getByIdCard: (idCard) => request({ url: `/api/village/household-registration/id-card/${idCard}`, method: 'get' }),
    search: (params) => request({ url: '/api/village/household-registration/search', method: 'get', params }),
    create: (data) => request({ url: '/api/village/household-registration', method: 'post', data }),
    update: (id, data) => request({ url: `/api/village/household-registration/${id}`, method: 'put', data }),
    delete: (id) => request({ url: `/api/village/household-registration/${id}`, method: 'delete' }),
    batchDelete: (ids) => request({ url: '/api/village/household-registration/batch-delete', method: 'post', data: ids }),
    getStatistics: (params) => request({ url: '/api/village/household-registration/statistics', method: 'get', params })
  },
  
  // 通用功能
  common: {
    importData: (module, data) => request({ url: `/api/village/import/${module}`, method: 'post', data }),
    exportData: (module, params) => request({ url: `/api/village/export/${module}`, method: 'get', params })
  }
}

// 农民管理API
export { farmerAPI }

// 家庭管理API
export { familyAPI }

// 农田管理API
export { fieldAPI }

// 党员管理API
export { partyMemberAPI }

// 党员组织活动管理API
export { partyActivityAPI }

// 党费缴纳管理API
export { partyDuesPaymentAPI }
