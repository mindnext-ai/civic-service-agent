<template>
  <div class="permission-management">
    <div class="page-header">
      <h2>权限管理</h2>
      <p>管理系统用户权限，包括镇级部门权限和村级管理权限</p>
    </div>

    <!-- 权限授予表单 -->
    <el-card class="grant-permission-card" shadow="never">
      <template #header>
        <div class="card-header">
          <span>授予权限</span>
        </div>
      </template>
      
      <el-form :model="grantForm" :rules="grantRules" ref="grantFormRef" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="用户" prop="userId">
              <el-select v-model="grantForm.userId" placeholder="请选择用户" filterable>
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
            <el-form-item label="权限类型" prop="permissionType">
              <el-select v-model="grantForm.permissionType" placeholder="请选择权限类型" @change="onPermissionTypeChange">
                <el-option label="镇级部门权限" value="TOWN_DEPARTMENT"></el-option>
                <el-option label="村级管理权限" value="VILLAGE"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20" v-if="grantForm.permissionType === 'TOWN_DEPARTMENT'">
          <el-col :span="12">
            <el-form-item label="部门" prop="departmentId">
              <el-select v-model="grantForm.departmentId" placeholder="请选择部门" filterable>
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

        <el-row :gutter="20" v-if="grantForm.permissionType === 'VILLAGE'">
          <el-col :span="12">
            <el-form-item label="村庄" prop="villageId">
              <el-select v-model="grantForm.villageId" placeholder="请选择村庄" filterable>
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

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="过期时间">
              <el-date-picker
                v-model="grantForm.expireTime"
                type="datetime"
                placeholder="选择过期时间（可选）"
                format="YYYY-MM-DD HH:mm:ss"
                value-format="YYYY-MM-DDTHH:mm:ss">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="备注">
              <el-input v-model="grantForm.remark" placeholder="请输入备注信息"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item>
          <el-button type="primary" @click="grantPermission" :loading="granting">
            <el-icon><Plus /></el-icon>
            授予权限
          </el-button>
          <el-button @click="resetGrantForm">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 权限查询 -->
    <el-card class="query-permission-card" shadow="never">
      <template #header>
        <div class="card-header">
          <span>权限查询</span>
        </div>
      </template>

      <el-form :model="queryForm" inline>
        <el-form-item label="用户">
          <el-select v-model="queryForm.userId" placeholder="请选择用户" clearable filterable>
            <el-option
              v-for="user in users"
              :key="user.id"
              :label="`${user.realName} (${user.username})`"
              :value="user.id">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="权限类型">
          <el-select v-model="queryForm.permissionType" placeholder="请选择权限类型" clearable>
            <el-option label="镇级部门权限" value="TOWN_DEPARTMENT"></el-option>
            <el-option label="村级管理权限" value="VILLAGE"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="权限状态">
          <el-select v-model="queryForm.permissionStatus" placeholder="请选择权限状态" clearable>
            <el-option label="激活" value="ACTIVE"></el-option>
            <el-option label="未激活" value="INACTIVE"></el-option>
            <el-option label="已过期" value="EXPIRED"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="queryPermissions" :loading="querying">
            <el-icon><Search /></el-icon>
            查询
          </el-button>
          <el-button @click="resetQueryForm">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 权限列表 -->
    <el-card class="permission-list-card" shadow="never">
      <template #header>
        <div class="card-header">
          <span>权限列表</span>
          <el-button type="primary" size="small" @click="queryPermissions">
            <el-icon><Refresh /></el-icon>
            刷新
          </el-button>
        </div>
      </template>

      <el-table :data="permissions" v-loading="loading" stripe>
        <el-table-column prop="id" label="ID" width="80"></el-table-column>
        <el-table-column prop="username" label="用户名" width="120"></el-table-column>
        <el-table-column prop="realName" label="真实姓名" width="120"></el-table-column>
        <el-table-column prop="permissionTypeDescription" label="权限类型" width="120"></el-table-column>
        <el-table-column prop="departmentName" label="部门" width="150" show-overflow-tooltip></el-table-column>
        <el-table-column prop="villageName" label="村庄" width="150" show-overflow-tooltip></el-table-column>
        <el-table-column prop="permissionStatusDescription" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusTagType(row.permissionStatus)">
              {{ row.permissionStatusDescription }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="grantedBy" label="授权人" width="100"></el-table-column>
        <el-table-column prop="grantedTime" label="授权时间" width="160">
          <template #default="{ row }">
            {{ formatDateTime(row.grantedTime) }}
          </template>
        </el-table-column>
        <el-table-column prop="expireTime" label="过期时间" width="160">
          <template #default="{ row }">
            {{ row.expireTime ? formatDateTime(row.expireTime) : '永不过期' }}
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
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="viewPermissionDetail(row)">
              查看
            </el-button>
            <el-button type="warning" size="small" @click="updatePermissionStatus(row)" v-if="row.permissionStatus === 'ACTIVE'">
              停用
            </el-button>
            <el-button type="success" size="small" @click="updatePermissionStatus(row)" v-if="row.permissionStatus === 'INACTIVE'">
              启用
            </el-button>
            <el-button type="danger" size="small" @click="revokePermission(row)">
              撤销
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination-container">
        <el-pagination
          v-model:current-page="pagination.current"
          v-model:page-size="pagination.size"
          :page-sizes="[10, 20, 50, 100]"
          :total="pagination.total"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange">
        </el-pagination>
      </div>
    </el-card>

    <!-- 权限详情对话框 -->
    <el-dialog v-model="detailDialogVisible" title="权限详情" width="600px">
      <div v-if="selectedPermission">
        <el-descriptions :column="2" border>
          <el-descriptions-item label="权限ID">{{ selectedPermission.id }}</el-descriptions-item>
          <el-descriptions-item label="用户名">{{ selectedPermission.username }}</el-descriptions-item>
          <el-descriptions-item label="真实姓名">{{ selectedPermission.realName }}</el-descriptions-item>
          <el-descriptions-item label="权限类型">{{ selectedPermission.permissionTypeDescription }}</el-descriptions-item>
          <el-descriptions-item label="部门" v-if="selectedPermission.departmentName">{{ selectedPermission.departmentName }}</el-descriptions-item>
          <el-descriptions-item label="村庄" v-if="selectedPermission.villageName">{{ selectedPermission.villageName }}</el-descriptions-item>
          <el-descriptions-item label="权限状态">
            <el-tag :type="getStatusTagType(selectedPermission.permissionStatus)">
              {{ selectedPermission.permissionStatusDescription }}
            </el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="是否有效">
            <el-tag :type="selectedPermission.isValid ? 'success' : 'danger'">
              {{ selectedPermission.isValid ? '有效' : '无效' }}
            </el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="授权人">{{ selectedPermission.grantedBy }}</el-descriptions-item>
          <el-descriptions-item label="授权时间">{{ formatDateTime(selectedPermission.grantedTime) }}</el-descriptions-item>
          <el-descriptions-item label="过期时间">{{ selectedPermission.expireTime ? formatDateTime(selectedPermission.expireTime) : '永不过期' }}</el-descriptions-item>
          <el-descriptions-item label="备注" :span="2">{{ selectedPermission.remark || '无' }}</el-descriptions-item>
        </el-descriptions>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Search, Refresh } from '@element-plus/icons-vue'
import { permissionApi } from '@/api/permission'
import { userApi } from '@/api/user'
import { departmentApi } from '@/api/department'
import { villageApi } from '@/api/village-management/village'

// 响应式数据
const loading = ref(false)
const granting = ref(false)
const querying = ref(false)
const detailDialogVisible = ref(false)
const selectedPermission = ref(null)

// 数据列表
const users = ref([])
const departments = ref([])
const villages = ref([])
const permissions = ref([])

// 分页数据
const pagination = reactive({
  current: 1,
  size: 10,
  total: 0
})

// 权限授予表单
const grantForm = reactive({
  userId: null,
  permissionType: null,
  departmentId: null,
  villageId: null,
  expireTime: null,
  remark: ''
})

// 权限查询表单
const queryForm = reactive({
  userId: null,
  permissionType: null,
  permissionStatus: null
})

// 表单验证规则
const grantRules = {
  userId: [{ required: true, message: '请选择用户', trigger: 'change' }],
  permissionType: [{ required: true, message: '请选择权限类型', trigger: 'change' }],
  departmentId: [{ required: true, message: '请选择部门', trigger: 'change' }],
  villageId: [{ required: true, message: '请选择村庄', trigger: 'change' }]
}

const grantFormRef = ref()

// 方法
const onPermissionTypeChange = () => {
  grantForm.departmentId = null
  grantForm.villageId = null
}

const grantPermission = async () => {
  if (!grantFormRef.value) return
  
  try {
    await grantFormRef.value.validate()
    granting.value = true
    
    const response = await permissionApi.grantPermission(grantForm)
    if (response.success) {
      ElMessage.success('权限授予成功')
      resetGrantForm()
      queryPermissions()
    } else {
      ElMessage.error(response.message || '权限授予失败')
    }
  } catch (error) {
    ElMessage.error('权限授予失败: ' + error.message)
  } finally {
    granting.value = false
  }
}

const resetGrantForm = () => {
  grantFormRef.value?.resetFields()
  grantForm.userId = null
  grantForm.permissionType = null
  grantForm.departmentId = null
  grantForm.villageId = null
  grantForm.expireTime = null
  grantForm.remark = ''
}

const queryPermissions = async () => {
  try {
    querying.value = true
    const params = {
      ...queryForm,
      page: pagination.current - 1,
      size: pagination.size
    }
    
    const response = await permissionApi.queryPermissions(params)
    if (response.success) {
      permissions.value = response.data.content || []
      pagination.total = response.data.totalElements || 0
    } else {
      ElMessage.error(response.message || '查询权限失败')
    }
  } catch (error) {
    ElMessage.error('查询权限失败: ' + error.message)
  } finally {
    querying.value = false
  }
}

const resetQueryForm = () => {
  queryForm.userId = null
  queryForm.permissionType = null
  queryForm.permissionStatus = null
  pagination.current = 1
  queryPermissions()
}

const viewPermissionDetail = (permission) => {
  selectedPermission.value = permission
  detailDialogVisible.value = true
}

const updatePermissionStatus = async (permission) => {
  try {
    const newStatus = permission.permissionStatus === 'ACTIVE' ? 'INACTIVE' : 'ACTIVE'
    const action = newStatus === 'ACTIVE' ? '启用' : '停用'
    
    await ElMessageBox.confirm(`确定要${action}该权限吗？`, '确认操作', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    const response = await permissionApi.updatePermissionStatus(permission.id, newStatus)
    if (response.success) {
      ElMessage.success(`权限${action}成功`)
      queryPermissions()
    } else {
      ElMessage.error(response.message || `权限${action}失败`)
    }
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('操作失败: ' + error.message)
    }
  }
}

const revokePermission = async (permission) => {
  try {
    await ElMessageBox.confirm('确定要撤销该权限吗？此操作不可恢复！', '确认撤销', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    const response = await permissionApi.revokePermission(permission.id)
    if (response.success) {
      ElMessage.success('权限撤销成功')
      queryPermissions()
    } else {
      ElMessage.error(response.message || '权限撤销失败')
    }
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('撤销权限失败: ' + error.message)
    }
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

const formatDateTime = (dateTime) => {
  if (!dateTime) return ''
  return new Date(dateTime).toLocaleString('zh-CN')
}

const handleSizeChange = (size) => {
  pagination.size = size
  pagination.current = 1
  queryPermissions()
}

const handleCurrentChange = (current) => {
  pagination.current = current
  queryPermissions()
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
  queryPermissions()
})
</script>

<style scoped>
.permission-management {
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

.grant-permission-card,
.query-permission-card,
.permission-list-card {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: center;
}

.el-form--inline .el-form-item {
  margin-right: 20px;
}

.el-table {
  margin-top: 20px;
}
</style>
