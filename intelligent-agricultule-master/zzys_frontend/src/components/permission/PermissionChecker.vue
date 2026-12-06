<template>
  <div class="permission-checker">
    <div class="page-header">
      <h2>权限检查</h2>
      <p>检查用户是否拥有特定权限</p>
    </div>

    <!-- 权限检查表单 -->
    <el-card class="check-form-card" shadow="never">
      <template #header>
        <div class="card-header">
          <span>权限检查</span>
        </div>
      </template>
      
      <el-form :model="checkForm" :rules="checkRules" ref="checkFormRef" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="用户" prop="userId">
              <el-select v-model="checkForm.userId" placeholder="请选择用户" filterable>
                <el-option
                  v-for="user in users"
                  :key="user.id"
                  :label="`${user.realName} (${user.username})`"
                  :value="user.id">
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="检查类型" prop="checkType">
              <el-select v-model="checkForm.checkType" placeholder="请选择检查类型" @change="onCheckTypeChange">
                <el-option label="部门权限" value="department"></el-option>
                <el-option label="村庄权限" value="village"></el-option>
                <el-option label="权限类型" value="permissionType"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20" v-if="checkForm.checkType === 'department'">
          <el-col :span="12">
            <el-form-item label="部门" prop="departmentId">
              <el-select v-model="checkForm.departmentId" placeholder="请选择部门" filterable>
                <el-option
                  v-for="dept in departments"
                  :key="dept.id"
                  :label="dept.departmentName"
                  :value="dept.id">
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20" v-if="checkForm.checkType === 'village'">
          <el-col :span="12">
            <el-form-item label="村庄" prop="villageId">
              <el-select v-model="checkForm.villageId" placeholder="请选择村庄" filterable>
                <el-option
                  v-for="village in villages"
                  :key="village.id"
                  :label="village.villageName"
                  :value="village.id">
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20" v-if="checkForm.checkType === 'permissionType'">
          <el-col :span="12">
            <el-form-item label="权限类型" prop="permissionType">
              <el-select v-model="checkForm.permissionType" placeholder="请选择权限类型">
                <el-option label="镇级部门权限" value="TOWN_DEPARTMENT"></el-option>
                <el-option label="村级管理权限" value="VILLAGE"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item>
          <el-button type="primary" @click="checkPermission" :loading="checking">
            <el-icon><Search /></el-icon>
            检查权限
          </el-button>
          <el-button @click="resetCheckForm">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 检查结果 -->
    <el-card class="check-result-card" shadow="never" v-if="checkResult !== null">
      <template #header>
        <div class="card-header">
          <span>检查结果</span>
        </div>
      </template>
      
      <div class="result-content">
        <div class="result-status">
          <el-icon :class="checkResult ? 'success-icon' : 'error-icon'" size="48">
            <component :is="checkResult ? 'CircleCheck' : 'CircleClose'" />
          </el-icon>
          <div class="result-text">
            <h3 :class="checkResult ? 'success-text' : 'error-text'">
              {{ checkResult ? '拥有权限' : '没有权限' }}
            </h3>
            <p class="result-description">{{ getResultDescription() }}</p>
          </div>
        </div>

        <div class="result-details" v-if="checkDetails">
          <el-descriptions :column="2" border>
            <el-descriptions-item label="用户">{{ checkDetails.userName }}</el-descriptions-item>
            <el-descriptions-item label="检查类型">{{ getCheckTypeName() }}</el-descriptions-item>
            <el-descriptions-item label="检查对象" v-if="checkDetails.targetName">{{ checkDetails.targetName }}</el-descriptions-item>
            <el-descriptions-item label="检查时间">{{ formatDateTime(new Date()) }}</el-descriptions-item>
          </el-descriptions>
        </div>
      </div>
    </el-card>

    <!-- 批量权限检查 -->
    <el-card class="batch-check-card" shadow="never">
      <template #header>
        <div class="card-header">
          <span>批量权限检查</span>
        </div>
      </template>
      
      <el-form :model="batchCheckForm" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="用户">
              <el-select v-model="batchCheckForm.userId" placeholder="请选择用户" filterable>
                <el-option
                  v-for="user in users"
                  :key="user.id"
                  :label="`${user.realName} (${user.username})`"
                  :value="user.id">
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item>
              <el-button type="primary" @click="batchCheckPermissions" :loading="batchChecking">
                <el-icon><Search /></el-icon>
                检查所有权限
              </el-button>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>

      <!-- 批量检查结果 -->
      <div v-if="batchCheckResults.length > 0" class="batch-results">
        <h4>批量检查结果</h4>
        <el-table :data="batchCheckResults" stripe>
          <el-table-column prop="type" label="权限类型" width="120"></el-table-column>
          <el-table-column prop="targetName" label="对象名称" width="200"></el-table-column>
          <el-table-column prop="hasPermission" label="是否拥有权限" width="120">
            <template #default="{ row }">
              <el-tag :type="row.hasPermission ? 'success' : 'danger'">
                {{ row.hasPermission ? '是' : '否' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="description" label="说明"></el-table-column>
        </el-table>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { Search, CircleCheck, CircleClose } from '@element-plus/icons-vue'
import { permissionApi } from '@/api/permission'
import { userApi } from '@/api/user'
import { departmentApi } from '@/api/department'
import { villageApi } from '@/api/village-management/village'

// 响应式数据
const checking = ref(false)
const batchChecking = ref(false)
const users = ref([])
const departments = ref([])
const villages = ref([])
const checkResult = ref(null)
const checkDetails = ref(null)
const batchCheckResults = ref([])

// 权限检查表单
const checkForm = reactive({
  userId: null,
  checkType: null,
  departmentId: null,
  villageId: null,
  permissionType: null
})

// 批量检查表单
const batchCheckForm = reactive({
  userId: null
})

// 表单验证规则
const checkRules = {
  userId: [{ required: true, message: '请选择用户', trigger: 'change' }],
  checkType: [{ required: true, message: '请选择检查类型', trigger: 'change' }],
  departmentId: [{ required: true, message: '请选择部门', trigger: 'change' }],
  villageId: [{ required: true, message: '请选择村庄', trigger: 'change' }],
  permissionType: [{ required: true, message: '请选择权限类型', trigger: 'change' }]
}

const checkFormRef = ref()

// 方法
const onCheckTypeChange = () => {
  checkForm.departmentId = null
  checkForm.villageId = null
  checkForm.permissionType = null
  checkResult.value = null
  checkDetails.value = null
}

const checkPermission = async () => {
  if (!checkFormRef.value) return
  
  try {
    await checkFormRef.value.validate()
    checking.value = true
    
    let response
    const userName = users.value.find(u => u.id === checkForm.userId)?.realName || '未知用户'
    
    if (checkForm.checkType === 'department') {
      response = await permissionApi.checkDepartmentPermission(checkForm.userId, checkForm.departmentId)
      const departmentName = departments.value.find(d => d.id === checkForm.departmentId)?.departmentName || '未知部门'
      checkDetails.value = {
        userName,
        targetName: departmentName,
        checkType: 'department'
      }
    } else if (checkForm.checkType === 'village') {
      response = await permissionApi.checkVillagePermission(checkForm.userId, checkForm.villageId)
      const villageName = villages.value.find(v => v.id === checkForm.villageId)?.villageName || '未知村庄'
      checkDetails.value = {
        userName,
        targetName: villageName,
        checkType: 'village'
      }
    } else if (checkForm.checkType === 'permissionType') {
      response = await permissionApi.checkPermissionType(checkForm.userId, checkForm.permissionType)
      checkDetails.value = {
        userName,
        targetName: getPermissionTypeName(checkForm.permissionType),
        checkType: 'permissionType'
      }
    }
    
    if (response && response.success) {
      checkResult.value = response.data
    } else {
      ElMessage.error(response?.message || '权限检查失败')
      checkResult.value = false
    }
  } catch (error) {
    ElMessage.error('权限检查失败: ' + error.message)
    checkResult.value = false
  } finally {
    checking.value = false
  }
}

const batchCheckPermissions = async () => {
  if (!batchCheckForm.userId) {
    ElMessage.warning('请先选择用户')
    return
  }

  try {
    batchChecking.value = true
    batchCheckResults.value = []
    
    const userName = users.value.find(u => u.id === batchCheckForm.userId)?.realName || '未知用户'
    
    // 检查所有部门权限
    for (const dept of departments.value) {
      try {
        const response = await permissionApi.checkDepartmentPermission(batchCheckForm.userId, dept.id)
        batchCheckResults.value.push({
          type: '部门权限',
          targetName: dept.departmentName,
          hasPermission: response.success ? response.data : false,
          description: response.success && response.data ? '拥有该部门权限' : '没有该部门权限'
        })
      } catch (error) {
        batchCheckResults.value.push({
          type: '部门权限',
          targetName: dept.departmentName,
          hasPermission: false,
          description: '检查失败'
        })
      }
    }
    
    // 检查所有村庄权限
    for (const village of villages.value) {
      try {
        const response = await permissionApi.checkVillagePermission(batchCheckForm.userId, village.id)
        batchCheckResults.value.push({
          type: '村庄权限',
          targetName: village.villageName,
          hasPermission: response.success ? response.data : false,
          description: response.success && response.data ? '拥有该村庄权限' : '没有该村庄权限'
        })
      } catch (error) {
        batchCheckResults.value.push({
          type: '村庄权限',
          targetName: village.villageName,
          hasPermission: false,
          description: '检查失败'
        })
      }
    }
    
    // 检查权限类型
    try {
      const townResponse = await permissionApi.checkPermissionType(batchCheckForm.userId, 'TOWN_DEPARTMENT')
      batchCheckResults.value.push({
        type: '权限类型',
        targetName: '镇级部门权限',
        hasPermission: townResponse.success ? townResponse.data : false,
        description: townResponse.success && townResponse.data ? '拥有镇级部门权限' : '没有镇级部门权限'
      })
    } catch (error) {
      batchCheckResults.value.push({
        type: '权限类型',
        targetName: '镇级部门权限',
        hasPermission: false,
        description: '检查失败'
      })
    }
    
    try {
      const villageResponse = await permissionApi.checkPermissionType(batchCheckForm.userId, 'VILLAGE')
      batchCheckResults.value.push({
        type: '权限类型',
        targetName: '村级管理权限',
        hasPermission: villageResponse.success ? villageResponse.data : false,
        description: villageResponse.success && villageResponse.data ? '拥有村级管理权限' : '没有村级管理权限'
      })
    } catch (error) {
      batchCheckResults.value.push({
        type: '权限类型',
        targetName: '村级管理权限',
        hasPermission: false,
        description: '检查失败'
      })
    }
    
    ElMessage.success('批量权限检查完成')
  } catch (error) {
    ElMessage.error('批量权限检查失败: ' + error.message)
  } finally {
    batchChecking.value = false
  }
}

const resetCheckForm = () => {
  checkFormRef.value?.resetFields()
  checkForm.userId = null
  checkForm.checkType = null
  checkForm.departmentId = null
  checkForm.villageId = null
  checkForm.permissionType = null
  checkResult.value = null
  checkDetails.value = null
}

// 工具方法
const getResultDescription = () => {
  if (!checkDetails.value) return ''
  
  const { userName, targetName, checkType } = checkDetails.value
  const hasPermission = checkResult.value
  
  if (checkType === 'department') {
    return hasPermission 
      ? `${userName} 拥有 ${targetName} 的部门权限`
      : `${userName} 没有 ${targetName} 的部门权限`
  } else if (checkType === 'village') {
    return hasPermission 
      ? `${userName} 拥有 ${targetName} 的村庄管理权限`
      : `${userName} 没有 ${targetName} 的村庄管理权限`
  } else if (checkType === 'permissionType') {
    return hasPermission 
      ? `${userName} 拥有 ${targetName}`
      : `${userName} 没有 ${targetName}`
  }
  
  return ''
}

const getCheckTypeName = () => {
  if (!checkDetails.value) return ''
  
  switch (checkDetails.value.checkType) {
    case 'department': return '部门权限检查'
    case 'village': return '村庄权限检查'
    case 'permissionType': return '权限类型检查'
    default: return '未知检查类型'
  }
}

const getPermissionTypeName = (type) => {
  switch (type) {
    case 'TOWN_DEPARTMENT': return '镇级部门权限'
    case 'VILLAGE': return '村级管理权限'
    default: return type
  }
}

const formatDateTime = (date) => {
  return new Date(date).toLocaleString('zh-CN')
}

// 加载基础数据
const loadBasicData = async () => {
  try {
    // 加载用户列表
    const usersResponse = await userApi.getUsers()
    if (usersResponse.success) {
      users.value = usersResponse.data || []
    }
    
    // 加载部门列表
    const departmentsResponse = await departmentApi.getDepartments()
    if (departmentsResponse.success) {
      departments.value = departmentsResponse.data || []
    }
    
    // 加载村庄列表
    const villagesResponse = await villageApi.getVillages()
    if (villagesResponse.success) {
      villages.value = villagesResponse.data || []
    }
  } catch (error) {
    ElMessage.error('加载基础数据失败: ' + error.message)
  }
}

// 组件挂载时加载数据
onMounted(() => {
  loadBasicData()
})
</script>

<style scoped>
.permission-checker {
  padding: 20px;
}

.page-header {
  margin-bottom: 20px;
}

.page-header h2 {
  margin: 0 0 8px 0;
  color: #303133;
}

.page-header p {
  margin: 0;
  color: #606266;
  font-size: 14px;
}

.check-form-card,
.check-result-card,
.batch-check-card {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.result-content {
  text-align: center;
}

.result-status {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 20px;
  margin-bottom: 20px;
}

.success-icon {
  color: #67c23a;
}

.error-icon {
  color: #f56c6c;
}

.result-text h3 {
  margin: 0 0 8px 0;
  font-size: 24px;
}

.success-text {
  color: #67c23a;
}

.error-text {
  color: #f56c6c;
}

.result-description {
  margin: 0;
  color: #606266;
  font-size: 14px;
}

.result-details {
  margin-top: 20px;
}

.batch-results {
  margin-top: 20px;
}

.batch-results h4 {
  margin: 0 0 16px 0;
  color: #303133;
}

.el-form--inline .el-form-item {
  margin-right: 20px;
}

.el-table {
  margin-top: 20px;
}

.el-descriptions {
  margin-top: 20px;
}
</style>
