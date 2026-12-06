import request from '@/utils/request'

// 系统用户管理API
export const sysUserAPI = {
  // 分页获取用户列表
  getUsers(params) {
    return request({
      url: '/users',
      method: 'get',
      params
    })
  },

  // 获取所有用户
  getAllUsers() {
    return request({
      url: '/users/all',
      method: 'get'
    })
  },

  // 根据ID获取用户详情
  getUserById(id) {
    return request({
      url: `/users/${id}`,
      method: 'get'
    })
  },

  // 根据用户名获取用户
  getUserByUsername(username) {
    return request({
      url: `/users/username/${username}`,
      method: 'get'
    })
  },

  // 根据邮箱获取用户
  getUserByEmail(email) {
    return request({
      url: `/users/email/${email}`,
      method: 'get'
    })
  },

  // 根据手机号获取用户
  getUserByPhone(phone) {
    return request({
      url: `/users/phone/${phone}`,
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

  // 删除用户
  deleteUser(id) {
    return request({
      url: `/users/${id}`,
      method: 'delete'
    })
  },

  // 批量删除用户
  batchDeleteUsers(ids) {
    return request({
      url: '/users/batch',
      method: 'delete',
      data: ids
    })
  },

  // 根据角色获取用户
  getUsersByRole(role) {
    return request({
      url: `/users/role/${role}`,
      method: 'get'
    })
  },

  // 根据部门获取用户
  getUsersByDepartment(departmentId) {
    return request({
      url: `/users/department/${departmentId}`,
      method: 'get'
    })
  },

  // 根据村庄获取用户
  getUsersByVillage(villageId) {
    return request({
      url: `/users/village/${villageId}`,
      method: 'get'
    })
  },

  // 搜索用户
  searchUsers(username) {
    return request({
      url: '/users/search',
      method: 'get',
      params: { username }
    })
  },

  // 统计用户数量
  countUsers() {
    return request({
      url: '/users/count',
      method: 'get'
    })
  },

  // 根据角色统计用户数量
  countUsersByRole(role) {
    return request({
      url: `/users/count/role/${role}`,
      method: 'get'
    })
  },

  // 获取用户统计概览
  getUserStatisticsOverview() {
    return request({
      url: '/users/statistics/overview',
      method: 'get'
    })
  }
}

// 系统部门管理API
export const sysDepartmentAPI = {
  // 分页获取部门列表
  getDepartments(params) {
    return request({
      url: '/departments',
      method: 'get',
      params
    })
  },

  // 获取所有部门
  getAllDepartments() {
    return request({
      url: '/departments/all',
      method: 'get'
    })
  },

  // 根据ID获取部门详情
  getDepartmentById(id) {
    return request({
      url: `/departments/${id}`,
      method: 'get'
    })
  },

  // 根据部门名称获取部门
  getDepartmentByName(departmentName) {
    return request({
      url: `/departments/name/${departmentName}`,
      method: 'get'
    })
  },

  // 根据部门编码获取部门
  getDepartmentByCode(departmentCode) {
    return request({
      url: `/departments/code/${departmentCode}`,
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
  },

  // 批量删除部门
  batchDeleteDepartments(ids) {
    return request({
      url: '/departments/batch',
      method: 'delete',
      data: ids
    })
  },

  // 根据部门类型获取部门
  getDepartmentsByType(departmentType) {
    return request({
      url: `/departments/type/${departmentType}`,
      method: 'get'
    })
  },

  // 根据上级部门获取部门
  getDepartmentsByParent(parentId) {
    return request({
      url: `/departments/parent/${parentId}`,
      method: 'get'
    })
  },

  // 根据部门层级获取部门
  getDepartmentsByLevel(level) {
    return request({
      url: `/departments/level/${level}`,
      method: 'get'
    })
  },

  // 搜索部门
  searchDepartments(departmentName) {
    return request({
      url: '/departments/search',
      method: 'get',
      params: { departmentName }
    })
  },

  // 根据部门负责人搜索部门
  searchDepartmentsByLeader(leader) {
    return request({
      url: '/departments/search/leader',
      method: 'get',
      params: { leader }
    })
  },

  // 获取部门树
  getDepartmentTree() {
    return request({
      url: '/departments/tree',
      method: 'get'
    })
  },

  // 统计部门数量
  countDepartments() {
    return request({
      url: '/departments/count',
      method: 'get'
    })
  },

  // 根据部门类型统计数量
  countDepartmentsByType(departmentType) {
    return request({
      url: `/departments/count/type/${departmentType}`,
      method: 'get'
    })
  },

  // 根据部门层级统计数量
  countDepartmentsByLevel(level) {
    return request({
      url: `/departments/count/level/${level}`,
      method: 'get'
    })
  },

  // 获取部门统计概览
  getDepartmentStatisticsOverview() {
    return request({
      url: '/departments/statistics/overview',
      method: 'get'
    })
  }
}

// 村庄信息管理API
export const villageInfoAPI = {
  // 分页获取村庄列表
  getVillages(params) {
    return request({
      url: '/villages',
      method: 'get',
      params
    })
  },

  // 获取所有村庄
  getAllVillages() {
    return request({
      url: '/villages/all',
      method: 'get'
    })
  },

  // 根据ID获取村庄详情
  getVillageById(id) {
    return request({
      url: `/villages/${id}`,
      method: 'get'
    })
  },

  // 根据村庄名称获取村庄
  getVillageByName(villageName) {
    return request({
      url: `/villages/name/${villageName}`,
      method: 'get'
    })
  },

  // 根据村庄编码获取村庄
  getVillageByCode(villageCode) {
    return request({
      url: `/villages/code/${villageCode}`,
      method: 'get'
    })
  },

  // 创建村庄
  createVillage(data) {
    return request({
      url: '/villages',
      method: 'post',
      data
    })
  },

  // 更新村庄信息
  updateVillage(id, data) {
    return request({
      url: `/villages/${id}`,
      method: 'put',
      data
    })
  },

  // 删除村庄
  deleteVillage(id) {
    return request({
      url: `/villages/${id}`,
      method: 'delete'
    })
  },

  // 批量删除村庄
  batchDeleteVillages(ids) {
    return request({
      url: '/villages/batch',
      method: 'delete',
      data: ids
    })
  },

  // 根据村庄类型获取村庄
  getVillagesByType(type) {
    return request({
      url: `/villages/type/${type}`,
      method: 'get'
    })
  },

  // 搜索村庄
  searchVillages(villageName) {
    return request({
      url: '/villages/search',
      method: 'get',
      params: { villageName }
    })
  },

  // 根据村主任搜索村庄
  searchVillagesByLeader(leader) {
    return request({
      url: '/villages/search/leader',
      method: 'get',
      params: { leader }
    })
  },

  // 根据村支书搜索村庄
  searchVillagesBySecretary(secretary) {
    return request({
      url: '/villages/search/secretary',
      method: 'get',
      params: { secretary }
    })
  },

  // 根据主要产业搜索村庄
  searchVillagesByIndustry(industry) {
    return request({
      url: '/villages/search/industry',
      method: 'get',
      params: { industry }
    })
  },

  // 根据特色产品搜索村庄
  searchVillagesByProduct(product) {
    return request({
      url: '/villages/search/product',
      method: 'get',
      params: { product }
    })
  },

  // 根据人口数量范围获取村庄
  getVillagesByPopulationRange(minPopulation, maxPopulation) {
    return request({
      url: '/villages/population-range',
      method: 'get',
      params: { minPopulation, maxPopulation }
    })
  },

  // 根据年收入范围获取村庄
  getVillagesByAnnualIncomeRange(minIncome, maxIncome) {
    return request({
      url: '/villages/income-range',
      method: 'get',
      params: { minIncome, maxIncome }
    })
  },

  // 根据人均收入范围获取村庄
  getVillagesByPerCapitaIncomeRange(minIncome, maxIncome) {
    return request({
      url: '/villages/per-capita-income-range',
      method: 'get',
      params: { minIncome, maxIncome }
    })
  },

  // 统计村庄数量
  countVillages() {
    return request({
      url: '/villages/count',
      method: 'get'
    })
  },

  // 根据村庄类型统计数量
  countVillagesByType(type) {
    return request({
      url: `/villages/count/type/${type}`,
      method: 'get'
    })
  },

  // 获取总人口数
  getTotalPopulation() {
    return request({
      url: '/villages/statistics/total-population',
      method: 'get'
    })
  },

  // 获取总户数
  getTotalHouseholdCount() {
    return request({
      url: '/villages/statistics/total-households',
      method: 'get'
    })
  },

  // 获取总面积
  getTotalArea() {
    return request({
      url: '/villages/statistics/total-area',
      method: 'get'
    })
  },

  // 获取总耕地面积
  getTotalCultivatedLand() {
    return request({
      url: '/villages/statistics/total-cultivated-land',
      method: 'get'
    })
  },

  // 获取总收入
  getTotalAnnualIncome() {
    return request({
      url: '/villages/statistics/total-annual-income',
      method: 'get'
    })
  },

  // 获取村庄统计概览
  getVillageStatisticsOverview() {
    return request({
      url: '/villages/statistics/overview',
      method: 'get'
    })
  }
}

// 农户信息管理API
export const farmerInfoAPI = {
  // 分页获取农户列表
  getFarmers(params) {
    return request({
      url: '/farmers',
      method: 'get',
      params
    })
  },

  // 获取所有农户
  getAllFarmers() {
    return request({
      url: '/farmers/all',
      method: 'get'
    })
  },

  // 根据ID获取农户详情
  getFarmerById(id) {
    return request({
      url: `/farmers/${id}`,
      method: 'get'
    })
  },

  // 根据身份证号获取农户
  getFarmerByIdCard(idCard) {
    return request({
      url: `/farmers/id-card/${idCard}`,
      method: 'get'
    })
  },

  // 创建农户
  createFarmer(data) {
    return request({
      url: '/farmers',
      method: 'post',
      data
    })
  },

  // 更新农户信息
  updateFarmer(id, data) {
    return request({
      url: `/farmers/${id}`,
      method: 'put',
      data
    })
  },

  // 删除农户
  deleteFarmer(id) {
    return request({
      url: `/farmers/${id}`,
      method: 'delete'
    })
  },

  // 批量删除农户
  batchDeleteFarmers(ids) {
    return request({
      url: '/farmers/batch',
      method: 'delete',
      data: ids
    })
  },

  // 根据村庄获取农户
  getFarmersByVillage(villageId) {
    return request({
      url: `/farmers/village/${villageId}`,
      method: 'get'
    })
  },

  // 根据户籍性质获取农户
  getFarmersByHouseholdType(householdType) {
    return request({
      url: `/farmers/household-type/${householdType}`,
      method: 'get'
    })
  },

  // 根据贫困状态获取农户
  getFarmersByPovertyStatus(povertyStatus) {
    return request({
      url: `/farmers/poverty-status/${povertyStatus}`,
      method: 'get'
    })
  },

  // 搜索农户
  searchFarmers(farmerName) {
    return request({
      url: '/farmers/search',
      method: 'get',
      params: { farmerName }
    })
  },

  // 根据电话搜索农户
  searchFarmersByPhone(phone) {
    return request({
      url: '/farmers/search/phone',
      method: 'get',
      params: { phone }
    })
  },

  // 根据主要作物搜索农户
  searchFarmersByCrop(crop) {
    return request({
      url: '/farmers/search/crop',
      method: 'get',
      params: { crop }
    })
  },

  // 根据年收入范围获取农户
  getFarmersByAnnualIncomeRange(minIncome, maxIncome) {
    return request({
      url: '/farmers/income-range',
      method: 'get',
      params: { minIncome, maxIncome }
    })
  },

  // 根据土地面积范围获取农户
  getFarmersByLandAreaRange(minArea, maxArea) {
    return request({
      url: '/farmers/land-area-range',
      method: 'get',
      params: { minArea, maxArea }
    })
  },

  // 根据家庭人口数范围获取农户
  getFarmersByFamilySizeRange(minSize, maxSize) {
    return request({
      url: '/farmers/family-size-range',
      method: 'get',
      params: { minSize, maxSize }
    })
  },

  // 根据劳动力数量范围获取农户
  getFarmersByLaborForceRange(minLabor, maxLabor) {
    return request({
      url: '/farmers/labor-force-range',
      method: 'get',
      params: { minLabor, maxLabor }
    })
  },

  // 统计农户数量
  countFarmers() {
    return request({
      url: '/farmers/count',
      method: 'get'
    })
  },

  // 根据村庄统计农户数量
  countFarmersByVillage(villageId) {
    return request({
      url: `/farmers/count/village/${villageId}`,
      method: 'get'
    })
  },

  // 根据贫困状态统计农户数量
  countFarmersByPovertyStatus(povertyStatus) {
    return request({
      url: `/farmers/count/poverty-status/${povertyStatus}`,
      method: 'get'
    })
  },

  // 获取总人口数
  getTotalPopulation() {
    return request({
      url: '/farmers/statistics/total-population',
      method: 'get'
    })
  },

  // 获取总劳动力数
  getTotalLaborForce() {
    return request({
      url: '/farmers/statistics/total-labor-force',
      method: 'get'
    })
  },

  // 获取总土地面积
  getTotalLandArea() {
    return request({
      url: '/farmers/statistics/total-land-area',
      method: 'get'
    })
  },

  // 获取总收入
  getTotalAnnualIncome() {
    return request({
      url: '/farmers/statistics/total-annual-income',
      method: 'get'
    })
  },

  // 获取农户统计概览
  getFarmerStatisticsOverview() {
    return request({
      url: '/farmers/statistics/overview',
      method: 'get'
    })
  }
}

// 居民信息管理API
export const residentInfoAPI = {
  // 分页获取居民列表
  getResidents(params) {
    return request({
      url: '/residents',
      method: 'get',
      params
    })
  },

  // 获取所有居民
  getAllResidents() {
    return request({
      url: '/residents/all',
      method: 'get'
    })
  },

  // 根据ID获取居民详情
  getResidentById(id) {
    return request({
      url: `/residents/${id}`,
      method: 'get'
    })
  },

  // 根据身份证号获取居民
  getResidentByIdCard(idCard) {
    return request({
      url: `/residents/id-card/${idCard}`,
      method: 'get'
    })
  },

  // 创建居民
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

  // 批量删除居民
  batchDeleteResidents(ids) {
    return request({
      url: '/residents/batch',
      method: 'delete',
      data: ids
    })
  },

  // 根据村庄获取居民
  getResidentsByVillage(villageId) {
    return request({
      url: `/residents/village/${villageId}`,
      method: 'get'
    })
  },

  // 根据性别获取居民
  getResidentsByGender(gender) {
    return request({
      url: `/residents/gender/${gender}`,
      method: 'get'
    })
  },

  // 根据学历获取居民
  getResidentsByEducation(education) {
    return request({
      url: `/residents/education/${education}`,
      method: 'get'
    })
  },

  // 根据婚姻状况获取居民
  getResidentsByMaritalStatus(maritalStatus) {
    return request({
      url: `/residents/marital-status/${maritalStatus}`,
      method: 'get'
    })
  },

  // 根据职业获取居民
  getResidentsByOccupation(occupation) {
    return request({
      url: `/residents/occupation/${occupation}`,
      method: 'get'
    })
  },

  // 搜索居民
  searchResidents(name) {
    return request({
      url: '/residents/search',
      method: 'get',
      params: { name }
    })
  },

  // 根据电话搜索居民
  searchResidentsByPhone(phone) {
    return request({
      url: '/residents/search/phone',
      method: 'get',
      params: { phone }
    })
  },

  // 根据地址搜索居民
  searchResidentsByAddress(address) {
    return request({
      url: '/residents/search/address',
      method: 'get',
      params: { address }
    })
  },

  // 统计居民数量
  countResidents() {
    return request({
      url: '/residents/count',
      method: 'get'
    })
  },

  // 根据村庄统计居民数量
  countResidentsByVillage(villageId) {
    return request({
      url: `/residents/count/village/${villageId}`,
      method: 'get'
    })
  },

  // 根据性别统计居民数量
  countResidentsByGender(gender) {
    return request({
      url: `/residents/count/gender/${gender}`,
      method: 'get'
    })
  },

  // 根据学历统计居民数量
  countResidentsByEducation(education) {
    return request({
      url: `/residents/count/education/${education}`,
      method: 'get'
    })
  },

  // 根据职业统计居民数量
  countResidentsByOccupation(occupation) {
    return request({
      url: `/residents/count/occupation/${occupation}`,
      method: 'get'
    })
  },

  // 获取居民统计概览
  getResidentStatisticsOverview() {
    return request({
      url: '/residents/statistics/overview',
      method: 'get'
    })
  }
}

// 文件信息管理API
export const fileInfoAPI = {
  // 上传文件
  uploadFile(file, description, tags, isPublic) {
    const formData = new FormData()
    formData.append('file', file)
    if (description) formData.append('description', description)
    if (tags) formData.append('tags', tags)
    if (isPublic !== undefined) formData.append('isPublic', isPublic)
    
    return request({
      url: '/files/upload',
      method: 'post',
      data: formData,
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    })
  },

  // 分页获取文件列表
  getFileInfos(params) {
    return request({
      url: '/files',
      method: 'get',
      params
    })
  },

  // 获取所有文件
  getAllFileInfos() {
    return request({
      url: '/files/all',
      method: 'get'
    })
  },

  // 根据ID获取文件详情
  getFileInfoById(id) {
    return request({
      url: `/files/${id}`,
      method: 'get'
    })
  },

  // 下载文件
  downloadFile(id) {
    return request({
      url: `/files/download/${id}`,
      method: 'get',
      responseType: 'blob'
    })
  },

  // 创建文件信息
  createFileInfo(data) {
    return request({
      url: '/files',
      method: 'post',
      data
    })
  },

  // 更新文件信息
  updateFileInfo(id, data) {
    return request({
      url: `/files/${id}`,
      method: 'put',
      data
    })
  },

  // 删除文件
  deleteFileInfo(id) {
    return request({
      url: `/files/${id}`,
      method: 'delete'
    })
  },

  // 批量删除文件
  batchDeleteFileInfos(ids) {
    return request({
      url: '/files/batch',
      method: 'delete',
      data: ids
    })
  },

  // 根据文件类型获取文件
  getFileInfosByType(fileType) {
    return request({
      url: `/files/type/${fileType}`,
      method: 'get'
    })
  },

  // 获取公开文件
  getPublicFileInfos() {
    return request({
      url: '/files/public',
      method: 'get'
    })
  },

  // 搜索文件
  searchFileInfos(fileName) {
    return request({
      url: '/files/search',
      method: 'get',
      params: { fileName }
    })
  },

  // 根据标签搜索文件
  searchFileInfosByTags(tags) {
    return request({
      url: '/files/search/tags',
      method: 'get',
      params: { tags }
    })
  },

  // 根据描述搜索文件
  searchFileInfosByDescription(description) {
    return request({
      url: '/files/search/description',
      method: 'get',
      params: { description }
    })
  },

  // 根据文件哈希获取文件
  getFileInfoByHash(fileHash) {
    return request({
      url: `/files/hash/${fileHash}`,
      method: 'get'
    })
  },

  // 统计文件数量
  countFileInfos() {
    return request({
      url: '/files/count',
      method: 'get'
    })
  },

  // 根据文件类型统计数量
  countFileInfosByType(fileType) {
    return request({
      url: `/files/count/type/${fileType}`,
      method: 'get'
    })
  },

  // 统计公开文件数量
  countPublicFileInfos() {
    return request({
      url: '/files/count/public',
      method: 'get'
    })
  },

  // 获取总文件大小
  getTotalFileSize() {
    return request({
      url: '/files/statistics/total-size',
      method: 'get'
    })
  },

  // 获取文件统计概览
  getFileStatisticsOverview() {
    return request({
      url: '/files/statistics/overview',
      method: 'get'
    })
  }
}

// 统计数据管理API
export const statisticsDataAPI = {
  // 分页获取统计数据列表
  getStatisticsDataList(params) {
    return request({
      url: '/statistics',
      method: 'get',
      params
    })
  },

  // 获取所有统计数据
  getAllStatisticsData() {
    return request({
      url: '/statistics/all',
      method: 'get'
    })
  },

  // 根据ID获取统计数据详情
  getStatisticsDataById(id) {
    return request({
      url: `/statistics/${id}`,
      method: 'get'
    })
  },

  // 创建统计数据
  createStatisticsData(data) {
    return request({
      url: '/statistics',
      method: 'post',
      data
    })
  },

  // 更新统计数据
  updateStatisticsData(id, data) {
    return request({
      url: `/statistics/${id}`,
      method: 'put',
      data
    })
  },

  // 删除统计数据
  deleteStatisticsData(id) {
    return request({
      url: `/statistics/${id}`,
      method: 'delete'
    })
  },

  // 批量删除统计数据
  batchDeleteStatisticsData(ids) {
    return request({
      url: '/statistics/batch',
      method: 'delete',
      data: ids
    })
  },

  // 根据统计类型获取统计数据
  getStatisticsDataByType(statType) {
    return request({
      url: `/statistics/type/${statType}`,
      method: 'get'
    })
  },

  // 根据统计分类获取统计数据
  getStatisticsDataByCategory(statCategory) {
    return request({
      url: `/statistics/category/${statCategory}`,
      method: 'get'
    })
  },

  // 获取公开统计数据
  getPublicStatisticsData() {
    return request({
      url: '/statistics/public',
      method: 'get'
    })
  },

  // 搜索统计数据
  searchStatisticsData(statName) {
    return request({
      url: '/statistics/search',
      method: 'get',
      params: { statName }
    })
  },

  // 根据描述搜索统计数据
  searchStatisticsDataByDescription(description) {
    return request({
      url: '/statistics/search/description',
      method: 'get',
      params: { description }
    })
  },

  // 根据日期范围获取统计数据
  getStatisticsDataByDateRange(startDate, endDate) {
    return request({
      url: '/statistics/date-range',
      method: 'get',
      params: { startDate, endDate }
    })
  },

  // 根据统计周期获取统计数据
  getStatisticsDataByPeriod(statPeriod) {
    return request({
      url: `/statistics/period/${statPeriod}`,
      method: 'get'
    })
  },

  // 根据统计值范围获取统计数据
  getStatisticsDataByValueRange(minValue, maxValue) {
    return request({
      url: '/statistics/value-range',
      method: 'get',
      params: { minValue, maxValue }
    })
  },

  // 统计数据数量
  countStatisticsData() {
    return request({
      url: '/statistics/count',
      method: 'get'
    })
  },

  // 根据统计类型统计数量
  countStatisticsDataByType(statType) {
    return request({
      url: `/statistics/count/type/${statType}`,
      method: 'get'
    })
  },

  // 根据统计分类统计数量
  countStatisticsDataByCategory(statCategory) {
    return request({
      url: `/statistics/count/category/${statCategory}`,
      method: 'get'
    })
  },

  // 统计公开数据数量
  countPublicStatisticsData() {
    return request({
      url: '/statistics/count/public',
      method: 'get'
    })
  },

  // 获取总统计值
  getTotalStatisticsValue() {
    return request({
      url: '/statistics/statistics/total-value',
      method: 'get'
    })
  },

  // 获取统计数据统计概览
  getStatisticsDataOverview() {
    return request({
      url: '/statistics/statistics/overview',
      method: 'get'
    })
  }
}

// 认证相关API（保持兼容性）
export const authAPI = {
  // 用户登录
  login(data) {
    return request({
      url: '/auth/login',
      method: 'post',
      data
    })
  },
  
  // 用户注册
  register(data) {
    return request({
      url: '/auth/register',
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

// 智慧政务助手API（保持兼容性）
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

// 导出所有API
export default {
  sysUserAPI,
  sysDepartmentAPI,
  villageInfoAPI,
  farmerInfoAPI,
  residentInfoAPI,
  fileInfoAPI,
  statisticsDataAPI,
  authAPI,
  assistantAPI
}


