<template>
  <div class="management-container">
    <div class="page-header">
      <h2 class="page-title">人口管理</h2>
      <div class="header-actions">
        <button @click="openAddDialog" class="btn-primary">
          <UserPlus :size="16" />
          新增人口
        </button>
      </div>
    </div>

    <!-- 统计卡片 -->
    <div class="stats-grid">
      <div class="stat-card">
        <div class="stat-icon" style="background: #e3f2fd;">
          <Users :size="24" style="color: #2c5282;" />
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ statistics.totalCount || 0 }}</div>
          <div class="stat-label">人口总数</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #f3e5f5;">
          <User :size="24" style="color: #7b1fa2;" />
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ statistics.maleCount || 0 }}</div>
          <div class="stat-label">男性</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #e8f5e9;">
          <User :size="24" style="color: #388e3c;" />
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ statistics.femaleCount || 0 }}</div>
          <div class="stat-label">女性</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #fff3e0;">
          <Home :size="24" style="color: #f57c00;" />
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ statistics.residentCount || 0 }}</div>
          <div class="stat-label">常住人口</div>
        </div>
      </div>
    </div>

    <!-- 搜索栏 -->
    <div class="search-bar">
      <div class="search-item">
        <label>姓名：</label>
        <input v-model="searchForm.name" placeholder="请输入姓名" />
      </div>
      <div class="search-item">
        <label>身份证号：</label>
        <input v-model="searchForm.idCard" placeholder="请输入身份证号" />
      </div>
      <div class="search-item">
        <label>联系电话：</label>
        <input v-model="searchForm.phone" placeholder="请输入联系电话" />
      </div>
      <div class="search-item">
        <label>性别：</label>
        <select v-model="searchForm.gender">
          <option value="">全部</option>
          <option value="男">男</option>
          <option value="女">女</option>
        </select>
      </div>
      <button @click="handleSearch" class="btn-search">查询</button>
      <button @click="handleReset" class="btn-reset">重置</button>
    </div>

    <!-- 数据表格 -->
    <div class="table-container">
      <table class="data-table">
        <thead>
          <tr>
            <th>ID</th>
            <th>姓名</th>
            <th>性别</th>
            <th>身份证号</th>
            <th>出生日期</th>
            <th>年龄</th>
            <th>民族</th>
            <th>联系电话</th>
            <th>户籍地址</th>
            <th>是否常住</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="loading">
            <td colspan="12" style="text-align: center; padding: 20px;">
              加载中...
            </td>
          </tr>
          <tr v-else-if="tableData.length === 0">
            <td colspan="12" style="text-align: center; padding: 20px; color: #999;">
              暂无数据
            </td>
          </tr>
          <tr v-else v-for="item in tableData" :key="item.id">
            <td>{{ item.id }}</td>
            <td>{{ item.name }}</td>
            <td>{{ item.gender }}</td>
            <td>{{ maskIdCard(item.idCard) }}</td>
            <td>{{ formatDate(item.birthDate) }}</td>
            <td>{{ item.age || '-' }}</td>
            <td>{{ item.nationality || '-' }}</td>
            <td>{{ item.phone || '-' }}</td>
            <td>{{ item.householdAddress || '-' }}</td>
            <td>{{ item.isResident === 1 ? '是' : '否' }}</td>
            <td class="action-cell">
              <button @click="handleEdit(item)" class="btn-link">编辑</button>
              <button @click="handleView(item)" class="btn-link">查看</button>
              <button @click="handleDelete(item)" class="btn-link danger">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- 分页 -->
    <div class="pagination">
      <span>共 {{ total }} 条记录</span>
      <div class="pagination-controls">
        <button @click="prevPage" :disabled="currentPage === 1">上一页</button>
        <span>第 {{ currentPage }} / {{ totalPages }} 页</span>
        <button @click="nextPage" :disabled="currentPage === totalPages">下一页</button>
      </div>
    </div>

    <!-- 新增/编辑对话框 -->
    <div v-if="dialogVisible" class="dialog-overlay" @click="closeDialog">
      <div class="dialog-content" @click.stop>
        <div class="dialog-header">
          <h3>{{ dialogTitle }}</h3>
          <button @click="closeDialog" class="dialog-close">
            <X :size="20" />
          </button>
        </div>
        <div class="dialog-body">
          <div class="form-row">
            <div class="form-item">
              <label>姓名 <span class="required">*</span>：</label>
              <input v-model="formData.name" :disabled="dialogMode === 'view'" placeholder="请输入姓名" />
            </div>
            <div class="form-item">
              <label>身份证号 <span class="required">*</span>：</label>
              <input v-model="formData.idCard" :disabled="dialogMode === 'view' || dialogMode === 'edit'" placeholder="请输入身份证号" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label>性别 <span class="required">*</span>：</label>
              <select v-model="formData.gender" :disabled="dialogMode === 'view'">
                <option value="">请选择</option>
                <option value="男">男</option>
                <option value="女">女</option>
              </select>
            </div>
            <div class="form-item">
              <label>出生日期 <span class="required">*</span>：</label>
              <input type="date" v-model="formData.birthDate" :disabled="dialogMode === 'view'" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label>民族：</label>
              <input v-model="formData.nationality" :disabled="dialogMode === 'view'" placeholder="请输入民族" />
            </div>
            <div class="form-item">
              <label>籍贯：</label>
              <input v-model="formData.nativePlace" :disabled="dialogMode === 'view'" placeholder="请输入籍贯" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label>学历：</label>
              <select v-model="formData.education" :disabled="dialogMode === 'view'">
                <option value="">请选择</option>
                <option value="小学">小学</option>
                <option value="初中">初中</option>
                <option value="高中">高中</option>
                <option value="中专">中专</option>
                <option value="大专">大专</option>
                <option value="本科">本科</option>
                <option value="研究生及以上">研究生及以上</option>
              </select>
            </div>
            <div class="form-item">
              <label>婚姻状况：</label>
              <select v-model="formData.maritalStatus" :disabled="dialogMode === 'view'">
                <option value="">请选择</option>
                <option value="未婚">未婚</option>
                <option value="已婚">已婚</option>
                <option value="离异">离异</option>
                <option value="丧偶">丧偶</option>
              </select>
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label>政治面貌：</label>
              <select v-model="formData.politicalStatus" :disabled="dialogMode === 'view'">
                <option value="">请选择</option>
                <option value="群众">群众</option>
                <option value="团员">团员</option>
                <option value="党员">党员</option>
                <option value="民主党派">民主党派</option>
              </select>
            </div>
            <div class="form-item">
              <label>联系电话：</label>
              <input v-model="formData.phone" :disabled="dialogMode === 'view'" placeholder="请输入联系电话" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item full">
              <label>现居住地址：</label>
              <input v-model="formData.address" :disabled="dialogMode === 'view'" placeholder="请输入现居住地址" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item full">
              <label>户籍地址：</label>
              <input v-model="formData.householdAddress" :disabled="dialogMode === 'view'" placeholder="请输入户籍地址" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label>户籍性质：</label>
              <select v-model="formData.householdType" :disabled="dialogMode === 'view'">
                <option value="">请选择</option>
                <option value="农业户口">农业户口</option>
                <option value="非农业户口">非农业户口</option>
                <option value="居民户口">居民户口</option>
              </select>
            </div>
            <div class="form-item">
              <label>健康状况：</label>
              <select v-model="formData.healthStatus" :disabled="dialogMode === 'view'">
                <option value="">请选择</option>
                <option value="健康">健康</option>
                <option value="良好">良好</option>
                <option value="一般">一般</option>
                <option value="较差">较差</option>
                <option value="残疾">残疾</option>
              </select>
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label>职业：</label>
              <input v-model="formData.occupation" :disabled="dialogMode === 'view'" placeholder="请输入职业" />
            </div>
            <div class="form-item">
              <label>工作单位：</label>
              <input v-model="formData.workUnit" :disabled="dialogMode === 'view'" placeholder="请输入工作单位" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label>是否常住人口：</label>
              <select v-model="formData.isResident" :disabled="dialogMode === 'view'">
                <option :value="1">是</option>
                <option :value="0">否</option>
              </select>
            </div>
            <div class="form-item" v-if="formData.isResident === 0">
              <label>流动原因：</label>
              <input v-model="formData.migrationReason" :disabled="dialogMode === 'view'" placeholder="请输入流动原因" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label>是否户主：</label>
              <select v-model="formData.isHouseholder" :disabled="dialogMode === 'view'">
                <option :value="0">否</option>
                <option :value="1">是</option>
              </select>
            </div>
            <div class="form-item">
              <label>与户主关系：</label>
              <select v-model="formData.relationshipWithHouseholder" :disabled="dialogMode === 'view'">
                <option value="">请选择</option>
                <option value="本人">本人</option>
                <option value="配偶">配偶</option>
                <option value="子女">子女</option>
                <option value="父母">父母</option>
                <option value="其他">其他</option>
              </select>
            </div>
          </div>
          <div class="form-row">
            <div class="form-item full">
              <label>备注：</label>
              <textarea v-model="formData.remark" :disabled="dialogMode === 'view'" rows="3" placeholder="请输入备注"></textarea>
            </div>
          </div>
        </div>
        <div class="dialog-footer">
          <button @click="closeDialog" class="btn-cancel">取消</button>
          <button v-if="dialogMode !== 'view'" @click="handleSubmit" class="btn-primary">确定</button>
          <button v-if="dialogMode === 'view'" @click="closeDialog" class="btn-primary">关闭</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { villageAPI } from '@/api'
import { useUserStore } from '@/store/user'
import { UserPlus, X, Users, User, Home } from 'lucide-vue-next'
import { ElMessage, ElMessageBox } from 'element-plus'

const userStore = useUserStore()

// 搜索表单
const searchForm = ref({
  name: '',
  idCard: '',
  phone: '',
  gender: ''
})

// 数据状态
const loading = ref(false)
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(10)
const tableData = ref([])
const statistics = ref({
  totalCount: 0,
  maleCount: 0,
  femaleCount: 0,
  residentCount: 0,
  migrantCount: 0
})

// 加载统计数据
const loadStatistics = async () => {
  try {
    const response = await villageAPI.householdRegistration.getStatistics({
      villageId: userStore.user?.villageId
    })
    if (response && response.code === 200 && response.data) {
      statistics.value = response.data
    }
  } catch (error) {
    console.error('加载统计数据失败:', error)
  }
}

// 加载数据
const loadData = async () => {
  loading.value = true
  try {
    const params = {
      page: currentPage.value,
      pageSize: pageSize.value,
      ...searchForm.value,
      villageId: userStore.user?.villageId // 添加 villageId 参数
    }
    // 移除空值
    Object.keys(params).forEach(key => {
      if (params[key] === '' || params[key] === null || params[key] === undefined) {
        delete params[key]
      }
    })

    const response = await villageAPI.householdRegistration.getList(params)
    if (response && response.code === 200 && response.data) {
      tableData.value = response.data.records || []
      total.value = response.data.total || 0
    } else {
      ElMessage.error(response?.message || '加载数据失败')
      tableData.value = []
      total.value = 0
    }
  } catch (error) {
    console.error('加载数据失败:', error)
    ElMessage.error('加载数据失败')
    tableData.value = []
    total.value = 0
  } finally {
    loading.value = false
  }
}

// 搜索
const handleSearch = () => {
  currentPage.value = 1
  loadData()
}

// 重置
const handleReset = () => {
  searchForm.value = {
    name: '',
    idCard: '',
    phone: '',
    gender: ''
  }
  currentPage.value = 1
  loadData()
}

// 分页
const totalPages = computed(() => Math.ceil(total.value / pageSize.value))
const prevPage = () => {
  if (currentPage.value > 1) {
    currentPage.value--
    loadData()
  }
}
const nextPage = () => {
  if (currentPage.value < totalPages.value) {
    currentPage.value++
    loadData()
  }
}

// 对话框
const dialogVisible = ref(false)
const dialogMode = ref('add')
const dialogTitle = computed(() => {
  if (dialogMode.value === 'add') return '新增人口信息'
  if (dialogMode.value === 'edit') return '编辑人口信息'
  return '查看人口信息'
})

// 表单数据
const formData = ref({
  id: null,
  idCard: '',
  name: '',
  gender: '',
  birthDate: '',
  age: null,
  nationality: '中国',
  nativePlace: '',
  birthPlace: '',
  education: '',
  maritalStatus: '',
  politicalStatus: '',
  phone: '',
  address: '',
  householdAddress: '',
  householdType: '',
  idCardAddress: '',
  healthStatus: '',
  occupation: '',
  workUnit: '',
  incomeLevel: '',
  isResident: 1,
  isMigrant: 0,
  migrationReason: '',
  emergencyContact: '',
  emergencyPhone: '',
  relationshipWithHouseholder: '',
  isHouseholder: 0,
  familyId: null,
  villageId: null,
  remark: ''
})

// 打开新增对话框
const openAddDialog = () => {
  dialogMode.value = 'add'
  formData.value = {
    id: null,
    idCard: '',
    name: '',
    gender: '',
    birthDate: '',
    age: null,
    nationality: '中国',
    nativePlace: '',
    birthPlace: '',
    education: '',
    maritalStatus: '',
    politicalStatus: '',
    phone: '',
    address: '',
    householdAddress: '',
    householdType: '',
    idCardAddress: '',
    healthStatus: '',
    occupation: '',
    workUnit: '',
    incomeLevel: '',
    isResident: 1,
    isMigrant: 0,
    migrationReason: '',
    emergencyContact: '',
    emergencyPhone: '',
    relationshipWithHouseholder: '',
    isHouseholder: 0,
    familyId: null,
    villageId: null,
    remark: ''
  }
  dialogVisible.value = true
}

// 编辑
const handleEdit = (item) => {
  dialogMode.value = 'edit'
  formData.value = { ...item }
  // 转换日期格式
  if (formData.value.birthDate) {
    formData.value.birthDate = formData.value.birthDate.split('T')[0]
  }
  dialogVisible.value = true
}

// 查看
const handleView = (item) => {
  dialogMode.value = 'view'
  formData.value = { ...item }
  // 转换日期格式
  if (formData.value.birthDate) {
    formData.value.birthDate = formData.value.birthDate.split('T')[0]
  }
  dialogVisible.value = true
}

// 删除
const handleDelete = async (item) => {
  try {
    await ElMessageBox.confirm('确定要删除这条人口信息吗？', '提示', {
      type: 'warning'
    })
    const response = await villageAPI.householdRegistration.delete(item.id)
    if (response && response.code === 200) {
      ElMessage.success('删除成功')
      loadData()
      loadStatistics()
    } else {
      ElMessage.error(response?.message || '删除失败')
    }
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
      ElMessage.error('删除失败')
    }
  }
}

// 提交
const handleSubmit = async () => {
  // 验证必填项
  if (!formData.value.name || !formData.value.name.trim()) {
    ElMessage.warning('请输入姓名')
    return
  }
  if (!formData.value.idCard || !formData.value.idCard.trim()) {
    ElMessage.warning('请输入身份证号')
    return
  }
  if (!formData.value.gender || !formData.value.gender.trim()) {
    ElMessage.warning('请选择性别')
    return
  }
  if (!formData.value.birthDate) {
    ElMessage.warning('请选择出生日期')
    return
  }

  // 根据是否常住人口自动设置是否流动人口（非常住=流动）
  if (formData.value.isResident === 0) {
    formData.value.isMigrant = 1
  } else {
    formData.value.isMigrant = 0
  }

  try {
    // 新增时自动设置 villageId
    if (dialogMode.value === 'add') {
      formData.value.villageId = userStore.user?.villageId
    }
    
    let response
    if (dialogMode.value === 'add') {
      response = await villageAPI.householdRegistration.create(formData.value)
    } else {
      response = await villageAPI.householdRegistration.update(formData.value.id, formData.value)
    }

    if (response && response.code === 200) {
      ElMessage.success(dialogMode.value === 'add' ? '新增成功' : '更新成功')
      closeDialog()
      loadData()
      loadStatistics()
    } else {
      ElMessage.error(response?.message || (dialogMode.value === 'add' ? '新增失败' : '更新失败'))
    }
  } catch (error) {
    console.error('提交失败:', error)
    ElMessage.error(dialogMode.value === 'add' ? '新增失败' : '更新失败')
  }
}

// 关闭对话框
const closeDialog = () => {
  dialogVisible.value = false
  formData.value = {
    id: null,
    idCard: '',
    name: '',
    gender: '',
    birthDate: '',
    age: null,
    nationality: '中国',
    nativePlace: '',
    birthPlace: '',
    education: '',
    maritalStatus: '',
    politicalStatus: '',
    phone: '',
    address: '',
    householdAddress: '',
    householdType: '',
    idCardAddress: '',
    healthStatus: '',
    occupation: '',
    workUnit: '',
    incomeLevel: '',
    isResident: 1,
    isMigrant: 0,
    migrationReason: '',
    emergencyContact: '',
    emergencyPhone: '',
    relationshipWithHouseholder: '',
    isHouseholder: 0,
    familyId: null,
    villageId: null,
    remark: ''
  }
}

// 工具函数
const maskIdCard = (idCard) => {
  if (!idCard || idCard.length < 8) return idCard
  return idCard.substring(0, 4) + '****' + idCard.substring(idCard.length - 4)
}

const formatDate = (date) => {
  if (!date) return '-'
  if (typeof date === 'string') {
    return date.split('T')[0]
  }
  return date
}

// 组件挂载时加载数据
onMounted(() => {
  loadData()
  loadStatistics()
})
</script>

<style scoped>
.management-container {
  padding: 20px;
  background: #f5f5f5;
  min-height: 100vh;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.page-title {
  font-size: 24px;
  font-weight: 600;
  color: #333;
  margin: 0;
}

.header-actions {
  display: flex;
  gap: 10px;
}

.btn-primary {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 8px 16px;
  background: #0e5bae;
  color: #fff;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.btn-primary:hover {
  background: #0a4a8a;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
  margin-bottom: 20px;
}

.stat-card {
  background: #fff;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  align-items: center;
  gap: 15px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

.stat-icon {
  width: 50px;
  height: 50px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.stat-content {
  flex: 1;
}

.stat-value {
  font-size: 24px;
  font-weight: 600;
  color: #333;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 14px;
  color: #666;
}

.search-bar {
  background: #fff;
  padding: 20px;
  border-radius: 8px;
  margin-bottom: 20px;
  display: flex;
  gap: 15px;
  flex-wrap: wrap;
  align-items: flex-end;
}

.search-item {
  display: flex;
  flex-direction: column;
  gap: 5px;
}

.search-item label {
  font-size: 14px;
  color: #666;
}

.search-item input,
.search-item select {
  padding: 8px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
  min-width: 150px;
}

.btn-search,
.btn-reset {
  padding: 8px 16px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.btn-search {
  background: #0e5bae;
  color: #fff;
}

.btn-reset {
  background: #f5f5f5;
  color: #666;
}

.table-container {
  background: #fff;
  border-radius: 8px;
  overflow: hidden;
  margin-bottom: 20px;
}

.data-table {
  width: 100%;
  border-collapse: collapse;
}

.data-table th,
.data-table td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #eee;
}

.data-table th {
  background: #f8f9fa;
  font-weight: 600;
  color: #333;
}

.action-cell {
  display: flex;
  gap: 10px;
}

.btn-link {
  background: none;
  border: none;
  color: #0e5bae;
  cursor: pointer;
  font-size: 14px;
  padding: 0;
}

.btn-link:hover {
  text-decoration: underline;
}

.btn-link.danger {
  color: #f56c6c;
}

.pagination {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
  background: #fff;
  border-radius: 8px;
}

.pagination-controls {
  display: flex;
  gap: 10px;
  align-items: center;
}

.pagination-controls button {
  padding: 6px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  background: #fff;
  cursor: pointer;
}

.pagination-controls button:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.dialog-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0,0,0,0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
}

.dialog-content {
  background: #fff;
  border-radius: 8px;
  width: 90%;
  max-width: 800px;
  max-height: 90vh;
  overflow-y: auto;
  display: flex;
  flex-direction: column;
}

.dialog-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
  border-bottom: 1px solid #eee;
}

.dialog-header h3 {
  margin: 0;
  font-size: 18px;
  font-weight: 600;
}

.dialog-close {
  background: none;
  border: none;
  cursor: pointer;
  padding: 0;
}

.dialog-body {
  padding: 20px;
  flex: 1;
  overflow-y: auto;
}

.form-row {
  display: flex;
  gap: 20px;
  margin-bottom: 15px;
}

.form-item {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 5px;
}

.form-item.full {
  flex: 1 1 100%;
}

.form-item label {
  font-size: 14px;
  color: #666;
}

.form-item .required {
  color: #f56c6c;
}

.form-item input,
.form-item select,
.form-item textarea {
  padding: 8px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.form-item input:disabled,
.form-item select:disabled,
.form-item textarea:disabled {
  background: #f5f5f5;
  cursor: not-allowed;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  padding: 20px;
  border-top: 1px solid #eee;
}

.btn-cancel {
  padding: 8px 16px;
  border: 1px solid #ddd;
  border-radius: 4px;
  background: #fff;
  cursor: pointer;
  font-size: 14px;
}

.btn-cancel:hover {
  background: #f5f5f5;
}
</style>

