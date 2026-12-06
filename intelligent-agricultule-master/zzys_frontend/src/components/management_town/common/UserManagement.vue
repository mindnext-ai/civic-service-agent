<template>
  <div class="user-management" v-if="hasAccess">
    <div class="page-header section-card">
      <h2>用户与权限管理</h2>
      <div class="actions">
        <input v-model="searchKeyword" placeholder="搜索用户名/姓名/邮箱/电话" class="w-300 input" />
        <button class="btn primary" @click="fetchUsers">查询</button>
        <button class="btn" @click="resetSearch">重置</button>
        <button class="btn success" @click="openCreateDialog">新增用户</button>
        <button class="btn danger" :disabled="selectedRowKeys.length === 0" @click="confirmBatchDelete">批量删除</button>
        <button class="btn" @click="goToRoleManagement">角色管理</button>
        <button class="btn" @click="goToPermissionManagement">权限管理</button>
      </div>
    </div>

    <div class="section-card">
    <table class="table">
      <thead>
        <tr>
          <th style="width:48px"><input type="checkbox" :checked="isAllSelected" @change="toggleSelectAll($event)" /></th>
          <th style="width:80px">ID</th>
          <th style="width:160px">用户名</th>
          <th style="width:140px">姓名</th>
          <th style="width:140px">角色</th>
          <th style="width:120px">状态</th>
          <th style="width:160px">部门</th>
          <th style="width:160px">所属村</th>
          <th style="width:200px">邮箱</th>
          <th style="width:160px">电话</th>
          <th style="width:320px">操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="row in userList" :key="row.id">
          <td><input type="checkbox" :checked="selectedRowKeys.includes(row.id)" @change="toggleRow(row)" /></td>
          <td>{{ row.id }}</td>
          <td>{{ row.username }}</td>
          <td>{{ row.realName }}</td>
          <td><span class="tag">{{ roleLabel(row.role) }}</span></td>
          <td><span class="tag" :class="statusTagType(row.status)">{{ statusLabel(row.status) }}</span></td>
          <td>{{ row.department || '未分配' }}</td>
          <td>{{ row.village || '未分配' }}</td>
          <td>{{ row.email }}</td>
          <td>{{ row.phone }}</td>
          <td>
            <button class="btn small" @click="openEditDialog(row)">编辑</button>
            <button class="btn small" @click="openChangePasswordDialog(row)">修改密码</button>
            <div class="dropdown" @click="toggleRoleMenu(row.id)">
              <button class="btn small">分配角色</button>
              <ul v-if="openRoleMenuFor === row.id" class="dropdown-menu">
                <li v-for="r in roles" :key="r.value" @click.stop="assignRole(row, r.value)">{{ r.label }}</li>
              </ul>
            </div>
            <button class="btn small danger" @click="confirmDelete(row)">删除</button>
          </td>
        </tr>
      </tbody>
    </table>
    </div>

    <div class="pagination">
      <div class="pager">
        <span>共 {{ total }} 条</span>
        <select v-model.number="pageSize" @change="fetchUsers">
          <option :value="10">10</option>
          <option :value="20">20</option>
          <option :value="50">50</option>
          <option :value="100">100</option>
        </select>
        <button class="btn" :disabled="page<=1" @click="page--; fetchUsers()">上一页</button>
        <span>第 <input class="page-input" v-model.number="page" @change="fetchUsers" /> 页</span>
        <button class="btn" @click="page++; fetchUsers()">下一页</button>
      </div>
    </div>

    <!-- 创建/编辑对话框 -->
    <div v-if="dialogVisible" class="modal-mask" @click.self="dialogVisible=false">
      <div class="modal">
        <div class="modal-header">{{ isEdit ? '编辑用户' : '新增用户' }}</div>
        <div class="modal-body">
          <div class="form-item">
            <label>用户名</label>
            <input v-model="form.username" :disabled="isEdit" />
          </div>
          <div v-if="!isEdit" class="form-item">
            <label>密码</label>
            <input v-model="form.password" type="password" />
          </div>
          <div class="form-item"><label>姓名</label><input v-model="form.realName" /></div>
          <div class="form-item"><label>邮箱</label><input v-model="form.email" /></div>
          <div class="form-item"><label>电话</label><input v-model="form.phone" /></div>
          <div class="form-item">
            <label>部门</label>
            <select v-model.number="form.departmentId" class="w-300">
              <option :value="null">请选择部门</option>
              <option v-for="dept in departmentList" :key="dept.id" :value="dept.id">
                {{ dept.departmentName }}
              </option>
            </select>
          </div>
          <div class="form-item">
            <label>所属村</label>
            <select v-model.number="form.villageId" class="w-300">
              <option :value="null">请选择村庄</option>
              <option v-for="village in villageList" :key="village.id" :value="village.id">
                {{ village.villageName }}
              </option>
            </select>
          </div>
          <div class="form-item">
            <label>状态</label>
            <select v-model="form.status" class="w-300">
              <option v-for="s in statuses" :key="s.value" :value="s.value">{{ s.label }}</option>
            </select>
          </div>
          <div class="form-item">
            <label>角色</label>
            <select v-model="form.role" class="w-300">
              <option v-for="r in roles" :key="r.value" :value="r.value">{{ r.label }}</option>
            </select>
          </div>
          <div class="form-item">
            <label>文件权限</label>
            <div class="authority-container">
              <div class="authority-tags">
                <span v-for="auth in selectedAuthorities" :key="auth" class="authority-tag">
                  {{ authorityMap[auth] || auth }}
                  <button type="button" @click="removeAuthority(auth)" class="remove-btn">×</button>
                </span>
              </div>
              <div class="authority-input">
                <input 
                  v-model="newAuthority" 
                  placeholder="输入部门权限标识，如：party_build"
                  @keyup.enter="addAuthority"
                  class="w-300"
                />
                <button type="button" @click="addAuthority" class="btn small">添加</button>
              </div>
              <div class="authority-presets">
                <span class="preset-label">部门权限：</span>
                <button 
                  v-for="preset in authorityPresets" 
                  :key="preset"
                  @click="addPresetAuthority(preset)"
                  class="preset-btn"
                  :disabled="selectedAuthorities.includes(preset)"
                >
                  {{ authorityMap[preset] || preset }}
                </button>
              </div>
            </div>
          </div>
        </div>
        <div class="modal-footer">
          <button class="btn" @click="dialogVisible=false">取消</button>
          <button class="btn primary" @click="submitForm">保存</button>
        </div>
      </div>
    </div>

    <!-- 修改密码对话框 -->
    <div v-if="changePasswordDialogVisible" class="modal-mask" @click.self="changePasswordDialogVisible=false">
      <div class="modal">
        <div class="modal-header">修改密码</div>
        <div class="modal-body">
          <div class="form-item">
            <label>用户名</label>
            <input v-model="changePasswordForm.username" disabled />
          </div>
          <div v-if="!isAdmin" class="form-item">
            <label>旧密码</label>
            <input v-model="changePasswordForm.oldPassword" type="password" placeholder="请输入旧密码" />
          </div>
          <div class="form-item">
            <label>新密码</label>
            <input v-model="changePasswordForm.newPassword" type="password" placeholder="请输入新密码（至少6位）" />
          </div>
          <div class="form-item">
            <label>确认新密码</label>
            <input v-model="changePasswordForm.confirmPassword" type="password" placeholder="请再次输入新密码" />
          </div>
          <div v-if="isAdmin" class="form-item" style="color: #666; font-size: 12px; margin-top: -10px;">
            <p>管理员操作：无需输入旧密码</p>
          </div>
        </div>
        <div class="modal-footer">
          <button class="btn" @click="changePasswordDialogVisible=false">取消</button>
          <button class="btn primary" @click="submitChangePassword" :disabled="isChangingPassword">
            {{ isChangingPassword ? '修改中...' : '确认修改' }}
          </button>
        </div>
      </div>
    </div>
  </div>
  </template>

<script setup>
import { ref, reactive, onMounted, computed } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/store/user'
// 轻量提示：使用原生 alert/console 或自定义样式提示
import { userAPI } from '@/api/index'
import { villageInfoAPI, sysDepartmentAPI } from '@/api/new-api'

const userStore = useUserStore()

const searchKeyword = ref('')
const page = ref(1)
const pageSize = ref(10)
const total = ref(0)
const userList = ref([])
const selectedRowKeys = ref([])
const departmentList = ref([])
const villageList = ref([])

const roles = [
  { value: 'SUPER_ADMIN', label: '最高级管理员' },
  { value: 'ADMIN', label: '次级管理员' },
  { value: 'TOWN_ADMIN', label: '镇级部门管理员' },
  { value: 'DEPARTMENT_MEMBER', label: '部门成员' },
  { value: 'VILLAGE_ADMIN', label: '村级管理员' }
]

const statuses = [
  { value: 'ACTIVE', label: '激活' },
  { value: 'INACTIVE', label: '未激活' },
  { value: 'LOCKED', label: '锁定' },
  { value: 'DISABLED', label: '禁用' }
]

const dialogVisible = ref(false)
const isEdit = ref(false)
const openRoleMenuFor = ref(null)
const changePasswordDialogVisible = ref(false)
const isChangingPassword = ref(false)
const form = reactive({
  id: null,
  username: '',
  password: '',
  realName: '',
  email: '',
  phone: '',
  departmentId: null,
  villageId: null,
  status: 'ACTIVE',
  role: 'DEPARTMENT_MEMBER',
  authoritys: ''
})

const changePasswordForm = reactive({
  id: null,
  username: '',
  oldPassword: '',
  newPassword: '',
  confirmPassword: ''
})

// 判断当前用户是否为管理员
const isAdmin = computed(() => {
  const currentUser = userStore.getUserInfo
  if (!currentUser || !currentUser.role) return false
  return currentUser.role === 'ADMIN' || currentUser.role === 'SUPER_ADMIN'
})

// 检查用户是否有权限访问此页面
const hasAccess = computed(() => {
  const currentUser = userStore.getUserInfo
  if (!currentUser || !currentUser.role) return false
  const allowedRoles = ['ADMIN', 'SUPER_ADMIN']
  return allowedRoles.includes(currentUser.role)
})

// 权限管理相关
const selectedAuthorities = ref([])
const newAuthority = ref('')
const authorityPresets = [
  'all', 'party_build', 'economic_development', 'law_enforcement', 
  'convenience_service', 'social_affairs', 'veteran_service', 'party_service', 
  'party_politics'
]

// 权限映射
const authorityMap = {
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

function validateForm(isCreate) {
  if (!form.username || form.username.trim().length === 0) {
    alert('请输入用户名')
    return false
  }
  if (isCreate && (!form.password || form.password.trim().length < 6)) {
    alert('请输入不少于6位的密码')
    return false
  }
  if (!form.realName || form.realName.trim().length === 0) {
    alert('请输入姓名')
    return false
  }
  return true
}

function roleLabel(role) {
  const found = roles.find(r => r.value === role)
  return found ? found.label : role
}

function statusLabel(status) {
  const found = statuses.find(s => s.value === status)
  return found ? found.label : status
}

function statusTagType(status) {
  switch (status) {
    case 'ACTIVE': return 'success'
    case 'LOCKED': return 'warning'
    case 'DISABLED': return 'danger'
    default: return ''
  }
}

const isAllSelected = computed(() => userList.value.length > 0 && selectedRowKeys.value.length === userList.value.length)

function toggleSelectAll(event) {
  if (event.target.checked) {
    selectedRowKeys.value = userList.value.map(r => r.id)
  } else {
    selectedRowKeys.value = []
  }
}

function toggleRow(row) {
  const idx = selectedRowKeys.value.indexOf(row.id)
  if (idx >= 0) {
    selectedRowKeys.value.splice(idx, 1)
  } else {
    selectedRowKeys.value.push(row.id)
  }
}

function resetSearch() {
  searchKeyword.value = ''
  page.value = 1
  fetchUsers()
}

async function fetchUsers() {
  try {
    const res = await userAPI.getUsers({ page: page.value - 1, size: pageSize.value, keyword: searchKeyword.value })
    console.log('用户列表API响应:', res)
    if (res.code === 200) {
      const users = res.data || []
      // 为每个用户添加部门名称和村庄名称
      userList.value = users.map(user => {
        const userWithNames = { ...user }
        // 查找部门名称
        if (user.departmentId) {
          const dept = departmentList.value.find(d => d.id === user.departmentId)
          userWithNames.department = dept ? dept.departmentName : ''
        } else {
          userWithNames.department = ''
        }
        // 查找村庄名称
        if (user.villageId) {
          const village = villageList.value.find(v => v.id === user.villageId)
          userWithNames.village = village ? village.villageName : ''
        } else {
          userWithNames.village = ''
        }
        return userWithNames
      })
      console.log('用户列表数据:', userList.value)
      total.value = res.total || userList.value.length
    } else {
      alert(res.message || '获取用户列表失败')
    }
  } catch (e) {
    console.error('获取用户列表失败:', e)
    alert(e.message || '获取用户列表失败')
  }
}

// 权限管理函数
function addAuthority() {
  const auth = newAuthority.value.trim()
  if (auth && !selectedAuthorities.value.includes(auth)) {
    selectedAuthorities.value.push(auth)
    newAuthority.value = ''
    updateFormAuthorities()
  }
}

function removeAuthority(auth) {
  const index = selectedAuthorities.value.indexOf(auth)
  if (index > -1) {
    selectedAuthorities.value.splice(index, 1)
    updateFormAuthorities()
  }
}

function addPresetAuthority(preset) {
  if (!selectedAuthorities.value.includes(preset)) {
    selectedAuthorities.value.push(preset)
    updateFormAuthorities()
  }
}

function updateFormAuthorities() {
  form.authoritys = selectedAuthorities.value.join(',')
}

function parseAuthorities(authoritys) {
  if (!authoritys) return []
  return authoritys.split(',').filter(auth => auth.trim()).map(auth => auth.trim())
}

function openCreateDialog() {
  isEdit.value = false
  Object.assign(form, { id: null, username: '', password: '', realName: '', email: '', phone: '', departmentId: null, villageId: null, status: 'ACTIVE', role: 'DEPARTMENT_MEMBER', authoritys: '' })
  selectedAuthorities.value = []
  dialogVisible.value = true
}

function openEditDialog(row) {
  console.log('编辑用户数据:', row)
  console.log('departmentId:', row.departmentId)
  console.log('villageId:', row.villageId)
  console.log('authoritys:', row.authoritys)
  
  isEdit.value = true
  // 确保 departmentId 和 villageId 正确赋值（只使用ID，不使用名称）
  Object.assign(form, { 
    ...row, 
    password: '',
    departmentId: row.departmentId || null,  // 只使用ID，不使用部门名称
    villageId: row.villageId || null  // 只使用ID，不使用村庄名称
  })
  // 确保 departmentId 和 villageId 是数字类型或 null
  form.departmentId = form.departmentId ? Number(form.departmentId) : null
  form.villageId = form.villageId ? Number(form.villageId) : null
  console.log('表单数据:', form)
  selectedAuthorities.value = parseAuthorities(row.authoritys || '')
  dialogVisible.value = true
}

function submitForm() {
  (async () => {
    if (!validateForm(!isEdit.value)) return
    try {
      if (isEdit.value) {
        const payload = { ...form }
        delete payload.id
        if (!payload.password) delete payload.password
        // 确保 departmentId 和 villageId 是数字或 null，不是字符串
        payload.departmentId = payload.departmentId ? Number(payload.departmentId) : null
        payload.villageId = payload.villageId ? Number(payload.villageId) : null
        // 移除可能存在的部门名称和村庄名称字段
        delete payload.department
        delete payload.village
        console.log('提交的用户数据:', payload)
        const res = await userAPI.updateUser(form.id, payload)
        console.log('更新用户响应:', res)
        if (res.code === 200) {
          alert('更新成功')
          dialogVisible.value = false
          fetchUsers()
        } else {
          alert(res.message || '更新失败')
        }
      } else {
        const payload = { ...form }
        // 确保 departmentId 和 villageId 是数字或 null，不是字符串
        payload.departmentId = payload.departmentId ? Number(payload.departmentId) : null
        payload.villageId = payload.villageId ? Number(payload.villageId) : null
        // 移除可能存在的部门名称和村庄名称字段
        delete payload.department
        delete payload.village
        console.log('创建用户数据:', payload)
        const res = await userAPI.createUser(payload)
        if (res.code === 200) {
          alert('创建成功')
          dialogVisible.value = false
          fetchUsers()
        } else {
          alert(res.message || '创建失败')
        }
      }
    } catch (e) {
      console.error('提交失败:', e)
      console.error('错误响应:', e.response?.data)
      alert(e.response?.data?.message || e.message || '操作失败')
    }
  })()
}

async function assignRole(row, role) {
  try {
    const res = await userAPI.updateUserRole(row.id, role)
    if (res.code === 200) {
      alert('角色更新成功')
      fetchUsers()
    } else {
      alert(res.message || '角色更新失败')
    }
  } catch (e) {
    alert(e.message || '角色更新失败')
  }
}

async function handleDelete(row) {
  try {
    const res = await userAPI.deleteUser(row.id)
    if (res.code === 200) {
      alert('删除成功')
      fetchUsers()
    } else {
      alert(res.message || '删除失败')
    }
  } catch (e) {
    alert(e.message || '删除失败')
  }
}

async function handleBatchDelete() {
  if (selectedRowKeys.value.length === 0) return
  try {
    const res = await userAPI.batchDelete(selectedRowKeys.value)
    if (res.code === 200) {
      alert('批量删除成功')
      selectedRowKeys.value = []
      fetchUsers()
    } else {
      alert(res.message || '批量删除失败')
    }
  } catch (e) {
    alert(e.message || '批量删除失败')
  }
}

function toggleRoleMenu(id) {
  openRoleMenuFor.value = openRoleMenuFor.value === id ? null : id
}

function confirmDelete(row) {
  if (confirm('确认删除该用户？')) {
    handleDelete(row)
  }
}

function confirmBatchDelete() {
  if (selectedRowKeys.value.length === 0) return
  if (confirm('确认删除所选用户？')) {
    handleBatchDelete()
  }
}

// 路由实例
const router = useRouter()

// 导航方法
const goToRoleManagement = () => {
  console.log('跳转到角色管理页面')
  try {
    router.push('/admin/roles').then(() => {
      console.log('角色管理页面跳转成功')
    }).catch((error) => {
      console.error('角色管理页面跳转失败:', error)
    })
  } catch (error) {
    console.error('路由跳转异常:', error)
  }
}

const goToPermissionManagement = () => {
  console.log('跳转到权限管理页面')
  try {
    router.push('/admin/permissions').then(() => {
      console.log('权限管理页面跳转成功')
    }).catch((error) => {
      console.error('权限管理页面跳转失败:', error)
    })
  } catch (error) {
    console.error('路由跳转异常:', error)
  }
}

// 获取部门列表
async function fetchDepartments() {
  try {
    const res = await sysDepartmentAPI.getAllDepartments()
    if (res && Array.isArray(res)) {
      departmentList.value = res
    } else if (res && res.data && Array.isArray(res.data)) {
      departmentList.value = res.data
    } else if (res && res.code === 200 && Array.isArray(res.data)) {
      departmentList.value = res.data
    } else {
      console.warn('获取部门列表格式异常:', res)
      departmentList.value = []
    }
  } catch (e) {
    console.error('获取部门列表失败:', e)
    departmentList.value = []
  }
}

// 获取村庄列表
async function fetchVillages() {
  try {
    const res = await villageInfoAPI.getAllVillages()
    if (res && Array.isArray(res)) {
      villageList.value = res
    } else if (res && res.data && Array.isArray(res.data)) {
      villageList.value = res.data
    } else if (res && res.code === 200 && Array.isArray(res.data)) {
      villageList.value = res.data
    } else {
      console.warn('获取村庄列表格式异常:', res)
      villageList.value = []
    }
  } catch (e) {
    console.error('获取村庄列表失败:', e)
    villageList.value = []
  }
}

function openChangePasswordDialog(row) {
  changePasswordForm.id = row.id
  changePasswordForm.username = row.username
  changePasswordForm.oldPassword = ''
  changePasswordForm.newPassword = ''
  changePasswordForm.confirmPassword = ''
  changePasswordDialogVisible.value = true
}

async function submitChangePassword() {
  // 如果不是管理员，需要验证旧密码
  if (!isAdmin.value) {
    if (!changePasswordForm.oldPassword) {
      alert('请输入旧密码')
      return
    }
  }
  
  if (!changePasswordForm.newPassword) {
    alert('请输入新密码')
    return
  }
  if (changePasswordForm.newPassword.length < 6) {
    alert('新密码长度至少6位')
    return
  }
  if (changePasswordForm.newPassword !== changePasswordForm.confirmPassword) {
    alert('两次输入的新密码不一致')
    return
  }

  isChangingPassword.value = true
  try {
    if (isAdmin.value) {
      // 管理员使用重置密码接口（不需要旧密码）
      await userAPI.resetPassword(
        changePasswordForm.id,
        changePasswordForm.newPassword
      )
    } else {
      // 普通用户使用修改密码接口（需要旧密码）
      await userAPI.changePassword(
        changePasswordForm.id,
        changePasswordForm.oldPassword,
        changePasswordForm.newPassword
      )
    }
    alert('密码修改成功')
    changePasswordDialogVisible.value = false
    // 清空表单
    changePasswordForm.id = null
    changePasswordForm.username = ''
    changePasswordForm.oldPassword = ''
    changePasswordForm.newPassword = ''
    changePasswordForm.confirmPassword = ''
  } catch (e) {
    console.error('修改密码失败:', e)
    alert(e.response?.data?.message || e.message || '修改密码失败，请检查旧密码是否正确')
  } finally {
    isChangingPassword.value = false
  }
}

onMounted(async () => {
  // 检查用户权限
  const currentUser = userStore.getUserInfo
  if (!currentUser) {
    alert('请先登录')
    router.push('/login')
    return
  }
  
  const userRole = currentUser.role
  const allowedRoles = ['ADMIN', 'SUPER_ADMIN']
  
  if (!allowedRoles.includes(userRole)) {
    alert('您没有权限访问用户管理页面')
    router.push('/')
    return
  }
  
  // 先加载部门列表和村庄列表，再加载用户列表
  await fetchDepartments()
  await fetchVillages()
  await fetchUsers()
})
</script>

<style scoped>
.user-management .actions {
  margin-top: 12px;
  display: flex;
  gap: 8px;
  align-items: center;
}
.w-300 { width: 300px; }
.pagination { margin-top: 12px; display: flex; justify-content: flex-end; }

.input { padding: 8px 10px; border: 1px solid #ddd; border-radius: 4px; }
.btn { padding: 6px 12px; border: 1px solid #d0d7de; background: #fff; border-radius: 6px; cursor: pointer; }
.btn.primary { background:#1565C0; color:#fff; border-color:#1565C0 }
.btn.success { background:#2e7d32; color:#fff; border-color:#2e7d32 }
.btn.danger { background:#c62828; color:#fff; border-color:#c62828 }
.btn.small { padding:4px 8px; font-size: 12px }
.table { width: 100%; border-collapse: collapse; background: #fff; }
.table th, .table td { border: 1px solid #eee; padding: 8px; text-align: left; }

/* 权限管理样式 */
.authority-container {
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 12px;
  background: #f9f9f9;
}

.authority-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 12px;
  min-height: 32px;
}

.authority-tag {
  display: inline-flex;
  align-items: center;
  background: #1565C0;
  color: white;
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 12px;
  gap: 4px;
}

.remove-btn {
  background: none;
  border: none;
  color: white;
  cursor: pointer;
  font-size: 14px;
  padding: 0;
  width: 16px;
  height: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 50%;
}

.remove-btn:hover {
  background: rgba(255, 255, 255, 0.2);
}

.authority-input {
  display: flex;
  gap: 8px;
  margin-bottom: 12px;
}

.authority-presets {
  display: flex;
  flex-wrap: wrap;
  gap: 6px;
  align-items: center;
}

.preset-label {
  font-size: 12px;
  color: #666;
  margin-right: 8px;
}

.preset-btn {
  padding: 2px 8px;
  font-size: 11px;
  background: #e0e0e0;
  border: 1px solid #ccc;
  border-radius: 3px;
  cursor: pointer;
  color: #333;
}

.preset-btn:hover:not(:disabled) {
  background: #d0d0d0;
}

.preset-btn:disabled {
  background: #f0f0f0;
  color: #999;
  cursor: not-allowed;
}
.tag { display:inline-block; padding:2px 6px; border-radius: 4px; background:#eee; font-size: 12px }
.tag.success { background:#e8f5e9; color:#2e7d32 }
.tag.warning { background:#fff8e1; color:#ef6c00 }
.tag.danger { background:#ffebee; color:#c62828 }
.dropdown { position: relative; display:inline-block; }
.dropdown-menu { position:absolute; top:100%; left:0; background:#fff; border:1px solid #eee; border-radius:6px; min-width:120px; z-index:5; }
.dropdown-menu li { list-style:none; padding:8px 12px; cursor:pointer; }
.dropdown-menu li:hover { background:#f5f5f5 }
.modal-mask { position:fixed; left:0; top:0; right:0; bottom:0; background:rgba(0,0,0,0.35); display:flex; align-items:center; justify-content:center; z-index:1000 }
.modal { width:520px; background:#fff; border-radius:8px; overflow:hidden; }
.modal-header { padding:12px 16px; font-weight:600; border-bottom:1px solid #eee }
.modal-body { padding:16px }
.modal-footer { padding:12px 16px; border-top:1px solid #eee; display:flex; justify-content:flex-end; gap:8px }
.form-item { display:flex; align-items:center; margin-bottom:10px }
.form-item label { width:80px; color:#666 }
.form-item input, .form-item select { flex:1; padding:8px; border:1px solid #ddd; border-radius:4px }
.pager { display:flex; align-items:center; gap:8px }
.page-input { width:56px; padding:4px 6px; border:1px solid #ddd; border-radius:4px }
</style>


