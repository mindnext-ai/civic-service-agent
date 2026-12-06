// 党员状态
export const MEMBER_STATUS = {
  ACTIVE: 'active',
  TRANSFER: 'transfer',
  RETIRED: 'retired'
}

// 党员状态文本
export const MEMBER_STATUS_TEXT = {
  [MEMBER_STATUS.ACTIVE]: '正常',
  [MEMBER_STATUS.TRANSFER]: '转出',
  [MEMBER_STATUS.RETIRED]: '退休'
}

// 党内职务
export const PARTY_POSITIONS = [
  '支部书记',
  '副书记',
  '组织委员',
  '宣传委员',
  '纪检委员',
  '普通党员'
]

// 活动类型
export const ACTIVITY_TYPES = {
  EDUCATION: 'education',
  ORGANIZATION: 'organization',
  PROPAGANDA: 'propaganda',
  MASS_WORK: 'mass-work'
}

// 活动类型文本
export const ACTIVITY_TYPE_TEXT = {
  [ACTIVITY_TYPES.EDUCATION]: '党员教育',
  [ACTIVITY_TYPES.ORGANIZATION]: '组织建设',
  [ACTIVITY_TYPES.PROPAGANDA]: '宣传工作',
  [ACTIVITY_TYPES.MASS_WORK]: '群众工作'
}

// 审批状态
export const APPROVAL_STATUS = {
  PENDING: 'pending',
  APPROVED: 'approved',
  REJECTED: 'rejected'
}

// 审批状态文本
export const APPROVAL_STATUS_TEXT = {
  [APPROVAL_STATUS.PENDING]: '待审批',
  [APPROVAL_STATUS.APPROVED]: '已通过',
  [APPROVAL_STATUS.REJECTED]: '已拒绝'
}

// 资源类型
export const RESOURCE_TYPES = {
  TEMPLATES: 'templates',
  MOBILE_PARTY: 'mobile-party',
  EDUCATION: 'education',
  VOLUNTEER: 'volunteer'
}

// 资源类型文本
export const RESOURCE_TYPE_TEXT = {
  [RESOURCE_TYPES.TEMPLATES]: '各类表格文件模板',
  [RESOURCE_TYPES.MOBILE_PARTY]: '流动党员',
  [RESOURCE_TYPES.EDUCATION]: '宣传教育',
  [RESOURCE_TYPES.VOLUNTEER]: '志愿服务'
}

// 路由名称
export const ROUTE_NAMES = {
  STAFF: 'town-party-service-staff',
  SUPERVISOR: 'town-party-service-supervisor',
  PARTY_MEMBER: 'party-member',
  ORGANIZATION: 'organization',
  PROPAGANDA: 'propaganda',
  MASS_WORK: 'mass-work'
}

// 权限类型
export const PERMISSION_TYPES = {
  STAFF: 'staff',
  SUPERVISOR: 'supervisor'
}

// 模块类型
export const MODULE_TYPES = {
  PARTY_MEMBER: 'party-member',
  ORGANIZATION: 'organization',
  PROPAGANDA: 'propaganda',
  MASS_WORK: 'mass-work'
} 