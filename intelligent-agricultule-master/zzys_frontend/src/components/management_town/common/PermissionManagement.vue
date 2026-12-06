<template>
  <div class="permission-management">
    <div class="page-header section-card">
      <h2>权限管理</h2>
      <div class="actions">
        <button class="btn" @click="goToUserManagement">用户管理</button>
        <button class="btn" @click="goToRoleManagement">角色管理</button>
        <button class="btn success" @click="openCreateDialog">新增权限</button>
        <button class="btn danger" :disabled="selectedRowKeys.length === 0" @click="confirmBatchDelete">批量删除</button>
      </div>
    </div>

    <div class="section-card">
      <table class="table">
        <thead>
          <tr>
            <th style="width:48px"><input type="checkbox" :checked="isAllSelected" @change="toggleSelectAll($event)" /></th>
            <th style="width:80px">ID</th>
            <th style="width:200px">权限名称</th>
            <th style="width:200px">权限代码</th>
            <th style="width:300px">权限描述</th>
            <th style="width:120px">权限类型</th>
            <th style="width:120px">状态</th>
            <th style="width:200px">操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="row in permissionList" :key="row.id">
            <td><input type="checkbox" :checked="selectedRowKeys.includes(row.id)" @change="toggleRow(row)" /></td>
            <td>{{ row.id }}</td>
            <td>{{ row.name }}</td>
            <td>{{ row.code }}</td>
            <td>{{ row.description }}</td>
            <td><span class="tag">{{ typeLabel(row.type) }}</span></td>
            <td><span class="tag" :class="statusTagType(row.status)">{{ statusLabel(row.status) }}</span></td>
            <td>
              <button class="btn small" @click="openEditDialog(row)">编辑</button>
              <button class="btn small danger" @click="confirmDelete(row)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="pagination">
      <div class="pager">
        <span>共 {{ total }} 条</span>
        <select v-model.number="pageSize" @change="fetchPermissions">
          <option :value="10">10</option>
          <option :value="20">20</option>
          <option :value="50">50</option>
          <option :value="100">100</option>
        </select>
        <button class="btn" :disabled="page<=1" @click="page--; fetchPermissions()">上一页</button>
        <span>第 <input class="page-input" v-model.number="page" @change="fetchPermissions" /> 页</span>
        <button class="btn" @click="page++; fetchPermissions()">下一页</button>
      </div>
    </div>

    <!-- 创建/编辑对话框 -->
    <div v-if="dialogVisible" class="modal-mask" @click.self="dialogVisible=false">
      <div class="modal">
        <div class="modal-header">{{ isEdit ? '编辑权限' : '新增权限' }}</div>
        <div class="modal-body">
          <div class="form-item">
            <label>权限名称</label>
            <input v-model="form.name" />
          </div>
          <div class="form-item">
            <label>权限代码</label>
            <input v-model="form.code" />
          </div>
          <div class="form-item">
            <label>权限描述</label>
            <textarea v-model="form.description" rows="3"></textarea>
          </div>
          <div class="form-item">
            <label>权限类型</label>
            <select v-model="form.type" class="w-300">
              <option v-for="t in types" :key="t.value" :value="t.value">{{ t.label }}</option>
            </select>
          </div>
          <div class="form-item">
            <label>状态</label>
            <select v-model="form.status" class="w-300">
              <option v-for="s in statuses" :key="s.value" :value="s.value">{{ s.label }}</option>
            </select>
          </div>
        </div>
        <div class="modal-footer">
          <button class="btn" @click="dialogVisible=false">取消</button>
          <button class="btn primary" @click="submitForm">保存</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, computed } from 'vue'
import { useRouter } from 'vue-router'


const page = ref(1)
const pageSize = ref(10)
const total = ref(0)
const permissionList = ref([])
const selectedRowKeys = ref([])

const types = [
  { value: 'MENU', label: '菜单权限' },
  { value: 'BUTTON', label: '按钮权限' },
  { value: 'DATA', label: '数据权限' },
  { value: 'API', label: 'API权限' }
]

const statuses = [
  { value: 'ACTIVE', label: '激活' },
  { value: 'INACTIVE', label: '未激活' },
  { value: 'DISABLED', label: '禁用' }
]

const dialogVisible = ref(false)
const isEdit = ref(false)
const form = reactive({
  id: null,
  name: '',
  code: '',
  description: '',
  type: 'MENU',
  status: 'ACTIVE'
})

function validateForm() {
  if (!form.name || form.name.trim().length === 0) {
    alert('请输入权限名称')
    return false
  }
  if (!form.code || form.code.trim().length === 0) {
    alert('请输入权限代码')
    return false
  }
  return true
}

function typeLabel(type) {
  const found = types.find(t => t.value === type)
  return found ? found.label : type
}

function statusLabel(status) {
  const found = statuses.find(s => s.value === status)
  return found ? found.label : status
}

function statusTagType(status) {
  switch (status) {
    case 'ACTIVE': return 'success'
    case 'INACTIVE': return 'warning'
    case 'DISABLED': return 'danger'
    default: return ''
  }
}

const isAllSelected = computed(() => permissionList.value.length > 0 && selectedRowKeys.value.length === permissionList.value.length)

function toggleSelectAll(event) {
  if (event.target.checked) {
    selectedRowKeys.value = permissionList.value.map(r => r.id)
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

async function fetchPermissions() {
  try {
    // 模拟数据，实际应该调用API
    const mockData = {
      code: 200,
      data: [
        {
          id: 1,
          name: '用户管理',
          code: 'user:manage',
          description: '用户信息的增删改查权限',
          type: 'MENU',
          status: 'ACTIVE'
        },
        {
          id: 2,
          name: '用户新增',
          code: 'user:create',
          description: '新增用户权限',
          type: 'BUTTON',
          status: 'ACTIVE'
        },
        {
          id: 3,
          name: '用户编辑',
          code: 'user:edit',
          description: '编辑用户权限',
          type: 'BUTTON',
          status: 'ACTIVE'
        },
        {
          id: 4,
          name: '用户删除',
          code: 'user:delete',
          description: '删除用户权限',
          type: 'BUTTON',
          status: 'ACTIVE'
        },
        {
          id: 5,
          name: '部门管理',
          code: 'dept:manage',
          description: '部门信息的增删改查权限',
          type: 'MENU',
          status: 'ACTIVE'
        }
      ],
      total: 5
    }
    
    if (mockData.code === 200) {
      permissionList.value = mockData.data || []
      total.value = mockData.total || permissionList.value.length
    } else {
      alert('获取权限列表失败')
    }
  } catch (e) {
    alert('获取权限列表失败')
  }
}

function openCreateDialog() {
  isEdit.value = false
  Object.assign(form, { 
    id: null, 
    name: '', 
    code: '', 
    description: '', 
    type: 'MENU', 
    status: 'ACTIVE' 
  })
  dialogVisible.value = true
}

function openEditDialog(row) {
  isEdit.value = true
  Object.assign(form, { ...row })
  dialogVisible.value = true
}

function submitForm() {
  (async () => {
    if (!validateForm()) return
    try {
      if (isEdit.value) {
        // 模拟更新权限
        alert('更新权限成功')
        dialogVisible.value = false
        fetchPermissions()
      } else {
        // 模拟创建权限
        alert('创建权限成功')
        dialogVisible.value = false
        fetchPermissions()
      }
    } catch (e) {
      alert('操作失败')
    }
  })()
}

async function handleDelete() {
  try {
    // 模拟删除权限
    alert('删除权限成功')
    fetchPermissions()
  } catch (e) {
    alert('删除权限失败')
  }
}

async function handleBatchDelete() {
  if (selectedRowKeys.value.length === 0) return
  try {
    // 模拟批量删除权限
    alert('批量删除权限成功')
    selectedRowKeys.value = []
    fetchPermissions()
  } catch (e) {
    alert('批量删除权限失败')
  }
}

function confirmDelete(row) {
  if (confirm('确认删除该权限？')) {
    handleDelete(row)
  }
}

function confirmBatchDelete() {
  if (selectedRowKeys.value.length === 0) return
  if (confirm('确认删除所选权限？')) {
    handleBatchDelete()
  }
}

// 路由实例和导航方法
const router = useRouter()

const goToUserManagement = () => {
  console.log('跳转到用户管理页面')
  router.push('/admin/users')
}

const goToRoleManagement = () => {
  console.log('跳转到角色管理页面')
  router.push('/admin/roles')
}

onMounted(() => {
  fetchPermissions()
})
</script>

<style scoped>
.permission-management .actions {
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
.tag { display:inline-block; padding:2px 6px; border-radius: 4px; background:#eee; font-size: 12px }
.tag.success { background:#e8f5e9; color:#2e7d32 }
.tag.warning { background:#fff8e1; color:#ef6c00 }
.tag.danger { background:#ffebee; color:#c62828 }
.modal-mask { position:fixed; left:0; top:0; right:0; bottom:0; background:rgba(0,0,0,0.35); display:flex; align-items:center; justify-content:center; z-index:1000 }
.modal { width:520px; background:#fff; border-radius:8px; overflow:hidden; }
.modal-header { padding:12px 16px; font-weight:600; border-bottom:1px solid #eee }
.modal-body { padding:16px }
.modal-footer { padding:12px 16px; border-top:1px solid #eee; display:flex; justify-content:flex-end; gap:8px }
.form-item { display:flex; align-items:center; margin-bottom:10px }
.form-item label { width:80px; color:#666 }
.form-item input, .form-item select, .form-item textarea { flex:1; padding:8px; border:1px solid #ddd; border-radius:4px }
.pager { display:flex; align-items:center; gap:8px }
.page-input { width:56px; padding:4px 6px; border:1px solid #ddd; border-radius:4px }
</style>