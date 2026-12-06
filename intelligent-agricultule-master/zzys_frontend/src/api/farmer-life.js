import request from '@/utils/request'

/**
 * 农民生活服务相关API接口
 */

// 医保服务
export const medicalInsuranceApi = {
  // 获取医保服务列表
  getMedicalInsuranceServices: () => request({
    url: '/farmer-life/medical-insurance/services',
    method: 'get'
  }),

  // 申请医保服务
  applyMedicalInsuranceService: (data) => request({
    url: '/farmer-life/medical-insurance/apply',
    method: 'post',
    data
  })
}

// 社保服务
export const socialSecurityApi = {
  // 获取社保服务列表
  getSocialSecurityServices: () => request({
    url: '/farmer-life/social-security/services',
    method: 'get'
  }),

  // 申请社保服务
  applySocialSecurityService: (data) => request({
    url: '/farmer-life/social-security/apply',
    method: 'post',
    data
  })
}

// 普惠金融服务
export const inclusiveFinanceApi = {
  // 获取金融产品列表
  getFinanceProducts: (params) => request({
    url: '/farmer-life/inclusive-finance/products',
    method: 'get',
    params
  }),

  // 申请金融产品
  applyFinanceProduct: (data) => request({
    url: '/farmer-life/inclusive-finance/apply',
    method: 'post',
    data
  }),

  // 获取申请记录
  getFinanceApplications: (params) => request({
    url: '/farmer-life/inclusive-finance/applications',
    method: 'get',
    params
  })
}

// 教育培训服务
export const educationTrainingApi = {
  // 获取培训课程列表
  getTrainingCourses: (params) => request({
    url: '/farmer-life/education-training/courses',
    method: 'get',
    params
  }),

  // 报名培训课程
  enrollTrainingCourse: (data) => request({
    url: '/farmer-life/education-training/enroll',
    method: 'post',
    data
  }),

  // 获取报名记录
  getEnrollmentRecords: (params) => request({
    url: '/farmer-life/education-training/enrollments',
    method: 'get',
    params
  }),

  // 获取在线学习记录
  getLearningRecords: (params) => request({
    url: '/farmer-life/education-training/learning-records',
    method: 'get',
    params
  })
}

// 我的申请
export const myApplicationsApi = {
  // 获取我的申请列表
  getMyApplications: (params) => request({
    url: '/farmer-life/my-applications',
    method: 'get',
    params
  }),

  // 获取申请详情
  getApplicationDetail: (id) => request({
    url: `/farmer-life/my-applications/${id}`,
    method: 'get'
  }),

  // 取消申请
  cancelApplication: (id) => request({
    url: `/farmer-life/my-applications/${id}/cancel`,
    method: 'post'
  })
}

// 统一导出
export const farmerLifeApi = {
  // 医保服务
  getMedicalInsuranceServices: medicalInsuranceApi.getMedicalInsuranceServices,
  applyMedicalInsuranceService: medicalInsuranceApi.applyMedicalInsuranceService,

  // 社保服务
  getSocialSecurityServices: socialSecurityApi.getSocialSecurityServices,
  applySocialSecurityService: socialSecurityApi.applySocialSecurityService,

  // 普惠金融服务
  getFinanceProducts: inclusiveFinanceApi.getFinanceProducts,
  applyFinanceProduct: inclusiveFinanceApi.applyFinanceProduct,
  getFinanceApplications: inclusiveFinanceApi.getFinanceApplications,

  // 教育培训服务
  getTrainingCourses: educationTrainingApi.getTrainingCourses,
  enrollTrainingCourse: educationTrainingApi.enrollTrainingCourse,
  getEnrollmentRecords: educationTrainingApi.getEnrollmentRecords,
  getLearningRecords: educationTrainingApi.getLearningRecords,

  // 我的申请
  getMyApplications: myApplicationsApi.getMyApplications,
  getApplicationDetail: myApplicationsApi.getApplicationDetail,
  cancelApplication: myApplicationsApi.cancelApplication,

  // 通用服务申请接口
  submitServiceApplication: (data) => request({
    url: '/farmer-life/service-applications',
    method: 'post',
    data
  })
}
