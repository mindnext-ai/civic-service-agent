import request from '@/utils/request'

/**
 * 权限管理API
 */
export const permissionApi = {
  /**
   * 授予权限
   */
  grantPermission(data) {
    return request({
      url: '/api/permissions/grant',
      method: 'post',
      data
    })
  },

  /**
   * 批量授予权限
   */
  grantPermissions(data) {
    return request({
      url: '/api/permissions/grant/batch',
      method: 'post',
      data
    })
  },

  /**
   * 撤销权限
   */
  revokePermission(permissionId) {
    return request({
      url: `/api/permissions/${permissionId}`,
      method: 'delete'
    })
  },

  /**
   * 撤销用户的所有权限
   */
  revokeAllUserPermissions(userId) {
    return request({
      url: `/api/permissions/user/${userId}/all`,
      method: 'delete'
    })
  },

  /**
   * 撤销用户的指定类型权限
   */
  revokeUserPermissionsByType(userId, permissionType) {
    return request({
      url: `/api/permissions/user/${userId}/type/${permissionType}`,
      method: 'delete'
    })
  },

  /**
   * 撤销用户的部门权限
   */
  revokeDepartmentPermission(userId, departmentId) {
    return request({
      url: `/api/permissions/user/${userId}/department/${departmentId}`,
      method: 'delete'
    })
  },

  /**
   * 撤销用户的村庄权限
   */
  revokeVillagePermission(userId, villageId) {
    return request({
      url: `/api/permissions/user/${userId}/village/${villageId}`,
      method: 'delete'
    })
  },

  /**
   * 更新权限状态
   */
  updatePermissionStatus(permissionId, status) {
    return request({
      url: `/api/permissions/${permissionId}/status`,
      method: 'put',
      params: { status }
    })
  },

  /**
   * 更新权限过期时间
   */
  updatePermissionExpireTime(permissionId, expireTime) {
    return request({
      url: `/api/permissions/${permissionId}/expire-time`,
      method: 'put',
      params: { expireTime }
    })
  },

  /**
   * 根据ID获取权限详情
   */
  getPermissionById(permissionId) {
    return request({
      url: `/api/permissions/${permissionId}`,
      method: 'get'
    })
  },

  /**
   * 获取用户的所有权限
   */
  getUserPermissions(userId) {
    return request({
      url: `/api/permissions/user/${userId}`,
      method: 'get'
    })
  },

  /**
   * 获取用户的有效权限
   */
  getUserValidPermissions(userId) {
    return request({
      url: `/api/permissions/user/${userId}/valid`,
      method: 'get'
    })
  },

  /**
   * 获取用户权限汇总信息
   */
  getUserPermissionSummary(userId) {
    return request({
      url: `/api/permissions/user/${userId}/summary`,
      method: 'get'
    })
  },

  /**
   * 分页查询权限
   */
  queryPermissions(params) {
    return request({
      url: '/api/permissions/query',
      method: 'get',
      params
    })
  },

  /**
   * 检查用户是否拥有指定部门的权限
   */
  checkDepartmentPermission(userId, departmentId) {
    return request({
      url: '/api/permissions/check/department',
      method: 'get',
      params: { userId, departmentId }
    })
  },

  /**
   * 检查用户是否拥有指定村庄的权限
   */
  checkVillagePermission(userId, villageId) {
    return request({
      url: '/api/permissions/check/village',
      method: 'get',
      params: { userId, villageId }
    })
  },

  /**
   * 检查用户是否拥有指定权限类型
   */
  checkPermissionType(userId, permissionType) {
    return request({
      url: '/api/permissions/check/type',
      method: 'get',
      params: { userId, permissionType }
    })
  },

  /**
   * 获取用户可访问的部门列表
   */
  getUserAccessibleDepartments(userId) {
    return request({
      url: `/api/permissions/user/${userId}/departments`,
      method: 'get'
    })
  },

  /**
   * 获取用户可访问的村庄列表
   */
  getUserAccessibleVillages(userId) {
    return request({
      url: `/api/permissions/user/${userId}/villages`,
      method: 'get'
    })
  },

  /**
   * 获取部门的所有权限
   */
  getDepartmentPermissions(departmentId) {
    return request({
      url: `/api/permissions/department/${departmentId}`,
      method: 'get'
    })
  },

  /**
   * 获取村庄的所有权限
   */
  getVillagePermissions(villageId) {
    return request({
      url: `/api/permissions/village/${villageId}`,
      method: 'get'
    })
  },

  /**
   * 处理过期权限
   */
  processExpiredPermissions() {
    return request({
      url: '/api/permissions/process-expired',
      method: 'post'
    })
  },

  /**
   * 统计用户的有效权限数量
   */
  countUserValidPermissions(userId) {
    return request({
      url: `/api/permissions/user/${userId}/count`,
      method: 'get'
    })
  },

  /**
   * 统计部门权限数量
   */
  countDepartmentPermissions(departmentId) {
    return request({
      url: `/api/permissions/department/${departmentId}/count`,
      method: 'get'
    })
  },

  /**
   * 统计村庄权限数量
   */
  countVillagePermissions(villageId) {
    return request({
      url: `/api/permissions/village/${villageId}/count`,
      method: 'get'
    })
  }
}
