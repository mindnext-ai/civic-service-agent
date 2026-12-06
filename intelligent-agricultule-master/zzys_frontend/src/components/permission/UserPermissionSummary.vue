<template>
  <div class="user-permission-summary">
    <div class="page-header">
      <h2>用户权限汇总</h2>
      <p>查看用户的详细权限信息和汇总统计</p>
    </div>

    <!-- 用户选择 -->
    <el-card class="user-select-card" shadow="never">
      <template #header>
        <div class="card-header">
          <span>选择用户</span>
        </div>
      </template>
      
      <el-form inline>
        <el-form-item label="用户">
          <el-select v-model="selectedUserId" placeholder="请选择用户" filterable @change="loadUserPermissionSummary">
            <el-option
              v-for="user in users"
              :key="user.id"
              :label="`${user.realName} (${user.username})`"
              :value="user.id">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="loadUserPermissionSummary" :loading="loading">
            <el-icon><Search /></el-icon>
            查询
          </el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 用户权限汇总信息 -->
    <div v-if="permissionSummary" class="summary-content">
      <!-- 用户基本信息 -->
      <el-card class="user-info-card" shadow="never">
        <template #header>
          <div class="card-header">
            <span>用户基本信息</span>
          </div>
        </template>
        
        <el-descriptions :column="3" border>
          <el-descriptions-item label="用户ID">{{ permissionSummary.userId }}</el-descriptions-item>
          <el-descriptions-item label="用户名">{{ permissionSummary.username }}</el-descriptions-item>
          <el-descriptions-item label="真实姓名">{{ permissionSummary.realName }}</el-descriptions-item>
          <el-descriptions-item label="用户角色">
            <el-tag :type="getRoleTagType(permissionSummary.userRole)">
              {{ getUserRoleName(permissionSummary.userRole) }}
            </el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="权限总数">{{ permissionSummary.totalPermissions }}</el-descriptions-item>
          <el-descriptions-item label="有效权限数">
            <el-tag :type="permissionSummary.validPermissions > 0 ? 'success' : 'danger'">
              {{ permissionSummary.validPermissions }}
            </el-tag>
          </el-descriptions-item>
        </el-descriptions>
      </el-card>

      <!-- 镇级部门权限 -->
      <el-card class="department-permissions-card" shadow="never" v-if="permissionSummary.townDepartmentPermissions?.length > 0">
        <template #header>
          <div class="card-header">
            <span>镇级部门权限</span>
            <el-tag type="info">{{ permissionSummary.townDepartmentPermissions.length }} 个部门</el-tag>
          </div>
        </template>
        
        <el-table :data="permissionSummary.townDepartmentPermissions" stripe>
          <el-table-column prop="departmentId" label="部门ID" width="100"></el-table-column>
          <el-table-column prop="departmentName" label="部门名称" width="200"></el-table-column>
          <el-table-column prop="departmentType" label="部门类型" width="120">
            <template #default="{ row }">
              <el-tag size="small">{{ getDepartmentTypeName(row.departmentType) }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="status" label="权限状态" width="100">
            <template #default="{ row }">
              <el-tag :type="getStatusTagType(row.status)">
                {{ getStatusName(row.status) }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="isValid" label="是否有效" width="100">
            <template #default="{ row }">
              <el-tag :type="row.isValid ? 'success' : 'danger'">
                {{ row.isValid ? '有效' : '无效' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="remark" label="备注" show-overflow-tooltip></el-table-column>
        </el-table>
      </el-card>

      <!-- 村级管理权限 -->
      <el-card class="village-permissions-card" shadow="never" v-if="permissionSummary.villagePermissions?.length > 0">
        <template #header>
          <div class="card-header">
            <span>村级管理权限</span>
            <el-tag type="info">{{ permissionSummary.villagePermissions.length }} 个村庄</el-tag>
          </div>
        </template>
        
        <el-table :data="permissionSummary.villagePermissions" stripe>
          <el-table-column prop="villageId" label="村庄ID" width="100"></el-table-column>
          <el-table-column prop="villageName" label="村庄名称" width="200"></el-table-column>
          <el-table-column prop="villageType" label="村庄类型" width="120">
            <template #default="{ row }">
              <el-tag size="small">{{ getVillageTypeName(row.villageType) }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="status" label="权限状态" width="100">
            <template #default="{ row }">
              <el-tag :type="getStatusTagType(row.status)">
                {{ getStatusName(row.status) }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="isValid" label="是否有效" width="100">
            <template #default="{ row }">
              <el-tag :type="row.isValid ? 'success' : 'danger'">
                {{ row.isValid ? '有效' : '无效' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="remark" label="备注" show-overflow-tooltip></el-table-column>
        </el-table>
      </el-card>

      <!-- 权限统计图表 -->
      <el-card class="permission-chart-card" shadow="never">
        <template #header>
          <div class="card-header">
            <span>权限统计</span>
          </div>
        </template>
        
        <div class="chart-container">
          <div class="chart-item">
            <h4>权限类型分布</h4>
            <div class="chart-placeholder">
              <el-statistic title="镇级部门权限" :value="permissionSummary.townDepartmentPermissions?.length || 0" suffix="个" />
              <el-statistic title="村级管理权限" :value="permissionSummary.villagePermissions?.length || 0" suffix="个" />
            </div>
          </div>
          
          <div class="chart-item">
            <h4>权限状态分布</h4>
            <div class="chart-placeholder">
              <el-statistic title="有效权限" :value="permissionSummary.validPermissions" suffix="个" />
              <el-statistic title="无效权限" :value="permissionSummary.totalPermissions - permissionSummary.validPermissions" suffix="个" />
            </div>
          </div>
        </div>
      </el-card>

      <!-- 操作按钮 -->
      <div class="action-buttons">
        <el-button type="primary" @click="exportPermissionSummary" :loading="exporting">
          <el-icon><Download /></el-icon>
          导出权限汇总
        </el-button>
        <el-button type="warning" @click="manageUserPermissions">
          <el-icon><Setting /></el-icon>
          管理权限
        </el-button>
        <el-button @click="refreshSummary">
          <el-icon><Refresh /></el-icon>
          刷新
        </el-button>
      </div>
    </div>

    <!-- 空状态 -->
    <el-empty v-if="!loading && !permissionSummary" description="请选择用户查看权限汇总" />
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { Search, Download, Setting, Refresh } from '@element-plus/icons-vue'
import { permissionApi } from '@/api/permission'
import { userApi } from '@/api/user'

// 响应式数据
const loading = ref(false)
const exporting = ref(false)
const selectedUserId = ref(null)
const users = ref([])
const permissionSummary = ref(null)

// 方法
const loadUsers = async () => {
  try {
    const response = await userApi.getUsers()
    if (response.success) {
      users.value = response.data || []
    } else {
      ElMessage.error(response.message || '加载用户列表失败')
    }
  } catch (error) {
    ElMessage.error('加载用户列表失败: ' + error.message)
  }
}

const loadUserPermissionSummary = async () => {
  if (!selectedUserId.value) {
    ElMessage.warning('请先选择用户')
    return
  }

  try {
    loading.value = true
    const response = await permissionApi.getUserPermissionSummary(selectedUserId.value)
    if (response.success) {
      permissionSummary.value = response.data
    } else {
      ElMessage.error(response.message || '加载用户权限汇总失败')
      permissionSummary.value = null
    }
  } catch (error) {
    ElMessage.error('加载用户权限汇总失败: ' + error.message)
    permissionSummary.value = null
  } finally {
    loading.value = false
  }
}

const exportPermissionSummary = async () => {
  if (!permissionSummary.value) {
    ElMessage.warning('没有可导出的权限汇总数据')
    return
  }

  try {
    exporting.value = true
    // 这里可以实现导出功能
    ElMessage.success('权限汇总导出功能开发中...')
  } catch (error) {
    ElMessage.error('导出权限汇总失败: ' + error.message)
  } finally {
    exporting.value = false
  }
}

const manageUserPermissions = () => {
  if (!selectedUserId.value) {
    ElMessage.warning('请先选择用户')
    return
  }
  
  // 跳转到权限管理页面，并传递用户ID参数
  // 这里可以使用路由跳转
  ElMessage.info('跳转到权限管理页面功能开发中...')
}

const refreshSummary = () => {
  if (selectedUserId.value) {
    loadUserPermissionSummary()
  }
}

// 工具方法
const getRoleTagType = (role) => {
  switch (role) {
    case 'SUPER_ADMIN': return 'danger'
    case 'ADMIN': return 'warning'
    case 'DEPARTMENT_MEMBER': return 'primary'
    case 'VILLAGE_ADMIN': return 'success'
    case 'USER': return 'info'
    default: return 'info'
  }
}

const getUserRoleName = (role) => {
  switch (role) {
    case 'SUPER_ADMIN': return '超级管理员'
    case 'ADMIN': return '管理员'
    case 'DEPARTMENT_MEMBER': return '部门成员'
    case 'VILLAGE_ADMIN': return '村级管理员'
    case 'USER': return '普通用户'
    default: return '未知角色'
  }
}

const getDepartmentTypeName = (type) => {
  switch (type) {
    case 'ADMINISTRATIVE': return '行政'
    case 'SERVICE': return '服务'
    case 'SUPPORT': return '支持'
    default: return type
  }
}

const getVillageTypeName = (type) => {
  switch (type) {
    case 'ADMINISTRATIVE': return '行政村'
    case 'NATURAL': return '自然村'
    default: return type
  }
}

const getStatusTagType = (status) => {
  switch (status) {
    case 'ACTIVE': return 'success'
    case 'INACTIVE': return 'warning'
    case 'EXPIRED': return 'danger'
    default: return 'info'
  }
}

const getStatusName = (status) => {
  switch (status) {
    case 'ACTIVE': return '激活'
    case 'INACTIVE': return '未激活'
    case 'EXPIRED': return '已过期'
    default: return status
  }
}

// 组件挂载时加载数据
onMounted(() => {
  loadUsers()
})
</script>

<style scoped>
.user-permission-summary {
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

.user-select-card,
.user-info-card,
.department-permissions-card,
.village-permissions-card,
.permission-chart-card {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.chart-container {
  display: flex;
  gap: 40px;
}

.chart-item {
  flex: 1;
}

.chart-item h4 {
  margin: 0 0 20px 0;
  color: #303133;
  text-align: center;
}

.chart-placeholder {
  display: flex;
  justify-content: space-around;
  align-items: center;
  min-height: 100px;
  background-color: #f5f7fa;
  border-radius: 4px;
  padding: 20px;
}

.action-buttons {
  display: flex;
  justify-content: center;
  gap: 16px;
  margin-top: 20px;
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
