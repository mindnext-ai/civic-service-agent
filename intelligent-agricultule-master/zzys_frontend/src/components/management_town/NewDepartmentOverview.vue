<template>
  <div class="department-overview">
    <div class="page-header">
      <h1>部门总览</h1>
      <p>镇级管理部门信息概览</p>
      <div class="header-actions">
        <button @click="refreshDepartments" class="btn-refresh" :disabled="loading">
          <RefreshCw :class="{ 'animate-spin': loading }" class="icon" />
          刷新
        </button>
        <button @click="showCreateModal = true" class="btn-add">
          <Plus class="icon" />
          添加部门
        </button>
      </div>
    </div>

    <!-- 统计概览 -->
    <div class="statistics-overview" v-if="statisticsOverview">
      <div class="stat-card">
        <div class="stat-icon" style="background: #0984e3">
          <Building2 class="icon" />
        </div>
        <div class="stat-content">
          <h3>总部门数</h3>
          <p class="stat-number">{{ statisticsOverview.totalDepartments }}</p>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #27ae60">
          <Users class="icon" />
        </div>
        <div class="stat-content">
          <h3>活跃部门</h3>
          <p class="stat-number">{{ statisticsOverview.activeDepartments }}</p>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #f39c12">
          <Layers class="icon" />
        </div>
        <div class="stat-content">
          <h3>部门层级</h3>
          <p class="stat-number">{{ statisticsOverview.maxLevel }}</p>
        </div>
      </div>
    </div>

    <!-- 部门列表 -->
    <div class="departments-section">
      <div class="section-header">
        <h2>部门列表</h2>
        <div class="filter-controls">
          <select v-model="selectedType" @change="filterDepartments" class="filter-select">
            <option value="">所有类型</option>
            <option value="ADMINISTRATIVE">行政类</option>
            <option value="SERVICE">服务类</option>
            <option value="SUPPORT">支撑类</option>
          </select>
          <input 
            v-model="searchKeyword" 
            @input="searchDepartments" 
            placeholder="搜索部门名称..." 
            class="search-input"
          />
        </div>
      </div>

      <div class="departments-grid" v-if="!loading">
        <div 
          v-for="department in filteredDepartments" 
          :key="department.id" 
          class="department-card"
        >
          <div class="card-header" :style="{ background: getDepartmentColor(department.departmentType) }">
            <Building2 class="header-icon" />
            <div class="header-content">
              <h2>{{ department.departmentName }}</h2>
              <span class="department-code">{{ department.departmentCode }}</span>
            </div>
            <div class="card-actions">
              <button @click="editDepartment(department)" class="btn-edit">
                <Edit class="icon" />
              </button>
              <button @click="deleteDepartment(department.id)" class="btn-delete">
                <Trash2 class="icon" />
              </button>
            </div>
          </div>
          <div class="card-content">
            <div class="department-info">
              <div class="info-item">
                <span class="label">部门类型:</span>
                <span class="value">{{ getDepartmentTypeName(department.departmentType) }}</span>
              </div>
              <div class="info-item" v-if="department.departmentLeader">
                <span class="label">负责人:</span>
                <span class="value">{{ department.departmentLeader }}</span>
              </div>
              <div class="info-item" v-if="department.contactPhone">
                <span class="label">联系电话:</span>
                <span class="value">{{ department.contactPhone }}</span>
              </div>
              <div class="info-item" v-if="department.departmentLevel">
                <span class="label">部门层级:</span>
                <span class="value">第{{ department.departmentLevel }}级</span>
              </div>
            </div>
            <p class="description" v-if="department.description">{{ department.description }}</p>
            <div class="card-footer">
              <span class="status" :class="department.status.toLowerCase()">
                {{ getStatusName(department.status) }}
              </span>
              <div class="action-buttons">
                <router-link 
                  :to="`/department-detail/${department.id}`" 
                  class="btn-primary"
                >
                  查看详情
                </router-link>
                <router-link 
                  :to="`/department-intro/${department.id}`" 
                  class="btn-secondary"
                >
                  部门介绍
                </router-link>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 加载状态 -->
      <div v-if="loading" class="loading-container">
        <div class="loading-spinner"></div>
        <p>加载中...</p>
      </div>

      <!-- 空状态 -->
      <div v-if="!loading && filteredDepartments.length === 0" class="empty-state">
        <Building2 class="empty-icon" />
        <h3>暂无部门数据</h3>
        <p>点击"添加部门"按钮创建第一个部门</p>
      </div>
    </div>

    <!-- 创建/编辑部门模态框 -->
    <div v-if="showCreateModal || showEditModal" class="modal-overlay" @click="closeModal">
      <div class="modal-content" @click.stop>
        <div class="modal-header">
          <h3>{{ showCreateModal ? '创建部门' : '编辑部门' }}</h3>
          <button @click="closeModal" class="btn-close">
            <X class="icon" />
          </button>
        </div>
        <form @submit.prevent="submitForm" class="modal-body">
          <div class="form-group">
            <label>部门名称 *</label>
            <input 
              v-model="formData.departmentName" 
              type="text" 
              required 
              placeholder="请输入部门名称"
            />
          </div>
          <div class="form-group">
            <label>部门编码</label>
            <input 
              v-model="formData.departmentCode" 
              type="text" 
              placeholder="请输入部门编码"
            />
          </div>
          <div class="form-group">
            <label>部门类型 *</label>
            <select v-model="formData.departmentType" required>
              <option value="ADMINISTRATIVE">行政类</option>
              <option value="SERVICE">服务类</option>
              <option value="SUPPORT">支撑类</option>
            </select>
          </div>
          <div class="form-group">
            <label>上级部门</label>
            <select v-model="formData.parentId">
              <option value="">无上级部门</option>
              <option 
                v-for="dept in departments" 
                :key="dept.id" 
                :value="dept.id"
              >
                {{ dept.departmentName }}
              </option>
            </select>
          </div>
          <div class="form-group">
            <label>部门负责人</label>
            <input 
              v-model="formData.departmentLeader" 
              type="text" 
              placeholder="请输入部门负责人"
            />
          </div>
          <div class="form-group">
            <label>联系电话</label>
            <input 
              v-model="formData.contactPhone" 
              type="tel" 
              placeholder="请输入联系电话"
            />
          </div>
          <div class="form-group">
            <label>部门地址</label>
            <input 
              v-model="formData.address" 
              type="text" 
              placeholder="请输入部门地址"
            />
          </div>
          <div class="form-group">
            <label>部门描述</label>
            <textarea 
              v-model="formData.description" 
              placeholder="请输入部门描述"
              rows="3"
            ></textarea>
          </div>
          <div class="form-group">
            <label>部门状态</label>
            <select v-model="formData.status">
              <option value="ACTIVE">激活</option>
              <option value="INACTIVE">未激活</option>
              <option value="DISABLED">禁用</option>
            </select>
          </div>
        </form>
        <div class="modal-footer">
          <button type="button" @click="closeModal" class="btn-cancel">取消</button>
          <button type="submit" @click="submitForm" class="btn-submit" :disabled="submitting">
            {{ submitting ? '保存中...' : '保存' }}
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { 
  Building2, 
  Users, 
  Layers, 
  RefreshCw, 
  Plus, 
  Edit, 
  Trash2, 
  X 
} from 'lucide-vue-next'
import { sysDepartmentAPI } from '@/api'

// 响应式数据
const loading = ref(false)
const submitting = ref(false)
const departments = ref([])
const statisticsOverview = ref(null)
const showCreateModal = ref(false)
const showEditModal = ref(false)
const selectedType = ref('')
const searchKeyword = ref('')
const editingDepartment = ref(null)

// 表单数据
const formData = ref({
  departmentName: '',
  departmentCode: '',
  departmentType: 'ADMINISTRATIVE',
  parentId: '',
  departmentLeader: '',
  contactPhone: '',
  address: '',
  description: '',
  status: 'ACTIVE'
})

// 计算属性
const filteredDepartments = computed(() => {
  let filtered = departments.value

  // 按类型过滤
  if (selectedType.value) {
    filtered = filtered.filter(dept => dept.departmentType === selectedType.value)
  }

  // 按关键词搜索
  if (searchKeyword.value) {
    const keyword = searchKeyword.value.toLowerCase()
    filtered = filtered.filter(dept => 
      dept.departmentName.toLowerCase().includes(keyword) ||
      (dept.departmentCode && dept.departmentCode.toLowerCase().includes(keyword)) ||
      (dept.departmentLeader && dept.departmentLeader.toLowerCase().includes(keyword))
    )
  }

  return filtered
})

// 方法
const loadDepartments = async () => {
  try {
    loading.value = true
    const response = await sysDepartmentAPI.getAllDepartments()
    departments.value = response.data || []
  } catch (error) {
    console.error('加载部门列表失败:', error)
    // 这里可以添加错误提示
  } finally {
    loading.value = false
  }
}

const loadStatisticsOverview = async () => {
  try {
    const response = await sysDepartmentAPI.getDepartmentStatisticsOverview()
    statisticsOverview.value = response.data
  } catch (error) {
    console.error('加载统计概览失败:', error)
  }
}

const refreshDepartments = () => {
  loadDepartments()
  loadStatisticsOverview()
}

const filterDepartments = () => {
  // 过滤逻辑在计算属性中处理
}

const searchDepartments = () => {
  // 搜索逻辑在计算属性中处理
}

const getDepartmentColor = (type) => {
  const colors = {
    'ADMINISTRATIVE': '#0984e3',
    'SERVICE': '#27ae60',
    'SUPPORT': '#f39c12'
  }
  return colors[type] || '#636e72'
}

const getDepartmentTypeName = (type) => {
  const names = {
    'ADMINISTRATIVE': '行政类',
    'SERVICE': '服务类',
    'SUPPORT': '支撑类'
  }
  return names[type] || type
}

const getStatusName = (status) => {
  const names = {
    'ACTIVE': '激活',
    'INACTIVE': '未激活',
    'DISABLED': '禁用'
  }
  return names[status] || status
}

const editDepartment = (department) => {
  editingDepartment.value = department
  formData.value = { ...department }
  showEditModal.value = true
}

const deleteDepartment = async (id) => {
  if (confirm('确定要删除这个部门吗？')) {
    try {
      await sysDepartmentAPI.deleteDepartment(id)
      await loadDepartments()
      // 这里可以添加成功提示
    } catch (error) {
      console.error('删除部门失败:', error)
      // 这里可以添加错误提示
    }
  }
}

const closeModal = () => {
  showCreateModal.value = false
  showEditModal.value = false
  editingDepartment.value = null
  resetForm()
}

const resetForm = () => {
  formData.value = {
    departmentName: '',
    departmentCode: '',
    departmentType: 'ADMINISTRATIVE',
    parentId: '',
    departmentLeader: '',
    contactPhone: '',
    address: '',
    description: '',
    status: 'ACTIVE'
  }
}

const submitForm = async () => {
  try {
    submitting.value = true
    
    if (showCreateModal.value) {
      await sysDepartmentAPI.createDepartment(formData.value)
    } else {
      await sysDepartmentAPI.updateDepartment(editingDepartment.value.id, formData.value)
    }
    
    await loadDepartments()
    closeModal()
    // 这里可以添加成功提示
  } catch (error) {
    console.error('保存部门失败:', error)
    // 这里可以添加错误提示
  } finally {
    submitting.value = false
  }
}

// 生命周期
onMounted(() => {
  loadDepartments()
  loadStatisticsOverview()
})
</script>

<style scoped>
.department-overview {
  padding: 24px;
  background: #f8f9fa;
  min-height: 100vh;
}

.page-header {
  text-align: center;
  margin-bottom: 32px;
  position: relative;
}

.page-header h1 {
  font-size: 32px;
  color: #2d3436;
  margin: 0 0 8px 0;
}

.page-header p {
  color: #636e72;
  font-size: 16px;
  margin: 0 0 20px 0;
}

.header-actions {
  display: flex;
  gap: 12px;
  justify-content: center;
}

.btn-refresh, .btn-add {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 10px 20px;
  border: none;
  border-radius: 6px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-refresh {
  background: #6c757d;
  color: white;
}

.btn-refresh:hover:not(:disabled) {
  background: #5a6268;
}

.btn-refresh:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.btn-add {
  background: #28a745;
  color: white;
}

.btn-add:hover {
  background: #218838;
}

.icon {
  width: 16px;
  height: 16px;
}

.animate-spin {
  animation: spin 1s linear infinite;
}

@keyframes spin {
  from { transform: rotate(0deg); }
  to { transform: rotate(360deg); }
}

.statistics-overview {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 20px;
  margin-bottom: 32px;
}

.stat-card {
  background: white;
  padding: 20px;
  border-radius: 12px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  display: flex;
  align-items: center;
  gap: 16px;
}

.stat-icon {
  width: 48px;
  height: 48px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
}

.stat-icon .icon {
  width: 24px;
  height: 24px;
}

.stat-content h3 {
  margin: 0 0 4px 0;
  font-size: 14px;
  color: #636e72;
}

.stat-number {
  margin: 0;
  font-size: 24px;
  font-weight: bold;
  color: #2d3436;
}

.departments-section {
  background: white;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
  flex-wrap: wrap;
  gap: 16px;
}

.section-header h2 {
  margin: 0;
  color: #2d3436;
}

.filter-controls {
  display: flex;
  gap: 12px;
  align-items: center;
}

.filter-select, .search-input {
  padding: 8px 12px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 14px;
}

.search-input {
  min-width: 200px;
}

.departments-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(350px, 1fr));
  gap: 24px;
}

.department-card {
  background: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s ease;
  border: 1px solid #e9ecef;
}

.department-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 15px rgba(0, 0, 0, 0.15);
}

.card-header {
  padding: 20px;
  color: white;
  display: flex;
  align-items: center;
  gap: 12px;
  position: relative;
}

.header-icon {
  width: 24px;
  height: 24px;
  flex-shrink: 0;
}

.header-content {
  flex: 1;
}

.header-content h2 {
  margin: 0 0 4px 0;
  font-size: 18px;
}

.department-code {
  font-size: 12px;
  opacity: 0.8;
}

.card-actions {
  display: flex;
  gap: 8px;
}

.btn-edit, .btn-delete {
  width: 32px;
  height: 32px;
  border: none;
  border-radius: 4px;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-edit {
  background: rgba(255, 255, 255, 0.2);
  color: white;
}

.btn-edit:hover {
  background: rgba(255, 255, 255, 0.3);
}

.btn-delete {
  background: rgba(220, 53, 69, 0.8);
  color: white;
}

.btn-delete:hover {
  background: rgba(220, 53, 69, 1);
}

.card-content {
  padding: 20px;
}

.department-info {
  margin-bottom: 16px;
}

.info-item {
  display: flex;
  justify-content: space-between;
  margin-bottom: 8px;
  font-size: 14px;
}

.info-item .label {
  color: #636e72;
  font-weight: 500;
}

.info-item .value {
  color: #2d3436;
}

.description {
  color: #636e72;
  margin: 0 0 16px 0;
  line-height: 1.5;
  font-size: 14px;
}

.card-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 16px;
  border-top: 1px solid #e9ecef;
}

.status {
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
}

.status.active {
  background: #d4edda;
  color: #155724;
}

.status.inactive {
  background: #fff3cd;
  color: #856404;
}

.status.disabled {
  background: #f8d7da;
  color: #721c24;
}

.action-buttons {
  display: flex;
  gap: 8px;
}

.btn-primary, .btn-secondary {
  padding: 6px 12px;
  border-radius: 4px;
  text-decoration: none;
  font-size: 12px;
  font-weight: 500;
  transition: all 0.3s ease;
}

.btn-primary {
  background: #007bff;
  color: white;
}

.btn-primary:hover {
  background: #0056b3;
}

.btn-secondary {
  background: white;
  color: #007bff;
  border: 1px solid #007bff;
}

.btn-secondary:hover {
  background: #f8f9fa;
}

.loading-container {
  text-align: center;
  padding: 40px;
}

.loading-spinner {
  width: 40px;
  height: 40px;
  border: 4px solid #f3f3f3;
  border-top: 4px solid #007bff;
  border-radius: 50%;
  animation: spin 1s linear infinite;
  margin: 0 auto 16px;
}

.empty-state {
  text-align: center;
  padding: 60px 20px;
  color: #636e72;
}

.empty-icon {
  width: 64px;
  height: 64px;
  margin: 0 auto 16px;
  opacity: 0.5;
}

.empty-state h3 {
  margin: 0 0 8px 0;
  color: #2d3436;
}

.empty-state p {
  margin: 0;
}

/* 模态框样式 */
.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
}

.modal-content {
  background: white;
  border-radius: 12px;
  width: 90%;
  max-width: 600px;
  max-height: 90vh;
  overflow-y: auto;
}

.modal-header {
  padding: 20px 24px;
  border-bottom: 1px solid #e9ecef;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.modal-header h3 {
  margin: 0;
  color: #2d3436;
}

.btn-close {
  width: 32px;
  height: 32px;
  border: none;
  background: none;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 4px;
  transition: background 0.3s ease;
}

.btn-close:hover {
  background: #f8f9fa;
}

.modal-body {
  padding: 24px;
}

.form-group {
  margin-bottom: 20px;
}

.form-group label {
  display: block;
  margin-bottom: 6px;
  font-weight: 500;
  color: #2d3436;
}

.form-group input,
.form-group select,
.form-group textarea {
  width: 100%;
  padding: 10px 12px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 14px;
  transition: border-color 0.3s ease;
}

.form-group input:focus,
.form-group select:focus,
.form-group textarea:focus {
  outline: none;
  border-color: #007bff;
}

.modal-footer {
  padding: 20px 24px;
  border-top: 1px solid #e9ecef;
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}

.btn-cancel, .btn-submit {
  padding: 10px 20px;
  border: none;
  border-radius: 6px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-cancel {
  background: #6c757d;
  color: white;
}

.btn-cancel:hover {
  background: #5a6268;
}

.btn-submit {
  background: #007bff;
  color: white;
}

.btn-submit:hover:not(:disabled) {
  background: #0056b3;
}

.btn-submit:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .departments-grid {
    grid-template-columns: 1fr;
  }
  
  .section-header {
    flex-direction: column;
    align-items: stretch;
  }
  
  .filter-controls {
    flex-direction: column;
  }
  
  .search-input {
    min-width: auto;
  }
  
  .modal-content {
    width: 95%;
    margin: 20px;
  }
}
</style>


