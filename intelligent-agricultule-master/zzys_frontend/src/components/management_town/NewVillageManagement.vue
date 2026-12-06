<template>
  <div class="village-management">
    <div class="page-header">
      <h1>村庄管理</h1>
      <p>管理下曲镇各村庄的基本信息和统计数据</p>
      <div class="header-actions">
        <button @click="refreshVillages" class="btn-refresh" :disabled="loading">
          <RefreshCw :class="{ 'animate-spin': loading }" class="icon" />
          刷新
        </button>
        <button @click="showCreateModal = true" class="btn-add">
          <Plus class="icon" />
          添加村庄
        </button>
      </div>
    </div>

    <!-- 统计概览 -->
    <div class="statistics-overview" v-if="statisticsOverview">
      <div class="stat-card">
        <div class="stat-icon" style="background: #0984e3">
          <MapPin class="icon" />
        </div>
        <div class="stat-content">
          <h3>村庄总数</h3>
          <p class="stat-number">{{ statisticsOverview.totalVillages }}</p>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #27ae60">
          <Users class="icon" />
        </div>
        <div class="stat-content">
          <h3>总人口数</h3>
          <p class="stat-number">{{ formatNumber(statisticsOverview.totalPopulation) }}</p>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #f39c12">
          <Home class="icon" />
        </div>
        <div class="stat-content">
          <h3>总户数</h3>
          <p class="stat-number">{{ formatNumber(statisticsOverview.totalHouseholds) }}</p>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #e74c3c">
          <TrendingUp class="icon" />
        </div>
        <div class="stat-content">
          <h3>总收入</h3>
          <p class="stat-number">{{ formatCurrency(statisticsOverview.totalAnnualIncome) }}</p>
        </div>
      </div>
    </div>

    <!-- 村庄列表 -->
    <div class="villages-section">
      <div class="section-header">
        <h2>村庄列表</h2>
        <div class="filter-controls">
          <select v-model="selectedType" @change="filterVillages" class="filter-select">
            <option value="">所有类型</option>
            <option value="ADMINISTRATIVE">行政村</option>
            <option value="NATURAL">自然村</option>
          </select>
          <input 
            v-model="searchKeyword" 
            @input="searchVillages" 
            placeholder="搜索村庄名称..." 
            class="search-input"
          />
        </div>
      </div>

      <div class="villages-grid" v-if="!loading">
        <div 
          v-for="village in filteredVillages" 
          :key="village.id" 
          class="village-card"
        >
          <div class="card-header" :style="{ background: getVillageColor(village.villageType) }">
            <MapPin class="header-icon" />
            <div class="header-content">
              <h2>{{ village.villageName }}</h2>
              <span class="village-code">{{ village.villageCode }}</span>
            </div>
            <div class="card-actions">
              <button @click="editVillage(village)" class="btn-edit">
                <Edit class="icon" />
              </button>
              <button @click="deleteVillage(village.id)" class="btn-delete">
                <Trash2 class="icon" />
              </button>
            </div>
          </div>
          <div class="card-content">
            <div class="village-info">
              <div class="info-row">
                <div class="info-item">
                  <span class="label">村庄类型:</span>
                  <span class="value">{{ getVillageTypeName(village.villageType) }}</span>
                </div>
                <div class="info-item">
                  <span class="label">人口数量:</span>
                  <span class="value">{{ formatNumber(village.population) }}人</span>
                </div>
              </div>
              <div class="info-row">
                <div class="info-item">
                  <span class="label">户数:</span>
                  <span class="value">{{ formatNumber(village.householdCount) }}户</span>
                </div>
                <div class="info-item">
                  <span class="label">村域面积:</span>
                  <span class="value">{{ village.area }}km²</span>
                </div>
              </div>
              <div class="info-row">
                <div class="info-item">
                  <span class="label">耕地面积:</span>
                  <span class="value">{{ village.cultivatedLand }}亩</span>
                </div>
                <div class="info-item">
                  <span class="label">人均收入:</span>
                  <span class="value">{{ formatCurrency(village.perCapitaIncome) }}</span>
                </div>
              </div>
            </div>
            
            <div class="leadership-info" v-if="village.villageLeader || village.partySecretary">
              <h4>领导班子</h4>
              <div class="leadership-list">
                <div v-if="village.villageLeader" class="leader-item">
                  <span class="leader-title">村主任:</span>
                  <span class="leader-name">{{ village.villageLeader }}</span>
                </div>
                <div v-if="village.partySecretary" class="leader-item">
                  <span class="leader-title">村支书:</span>
                  <span class="leader-name">{{ village.partySecretary }}</span>
                </div>
              </div>
            </div>

            <div class="industry-info" v-if="village.mainIndustry || village.specialtyProducts">
              <h4>产业特色</h4>
              <div class="industry-list">
                <div v-if="village.mainIndustry" class="industry-item">
                  <span class="industry-label">主要产业:</span>
                  <span class="industry-value">{{ village.mainIndustry }}</span>
                </div>
                <div v-if="village.specialtyProducts" class="industry-item">
                  <span class="industry-label">特色产品:</span>
                  <span class="industry-value">{{ village.specialtyProducts }}</span>
                </div>
              </div>
            </div>

            <div class="card-footer">
              <div class="contact-info" v-if="village.contactPhone">
                <Phone class="contact-icon" />
                <span>{{ village.contactPhone }}</span>
              </div>
              <div class="action-buttons">
                <router-link 
                  :to="`/village-detail/${village.id}`" 
                  class="btn-primary"
                >
                  查看详情
                </router-link>
                <router-link 
                  :to="`/village-statistics/${village.id}`" 
                  class="btn-secondary"
                >
                  统计数据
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
      <div v-if="!loading && filteredVillages.length === 0" class="empty-state">
        <MapPin class="empty-icon" />
        <h3>暂无村庄数据</h3>
        <p>点击"添加村庄"按钮创建第一个村庄</p>
      </div>
    </div>

    <!-- 创建/编辑村庄模态框 -->
    <div v-if="showCreateModal || showEditModal" class="modal-overlay" @click="closeModal">
      <div class="modal-content" @click.stop>
        <div class="modal-header">
          <h3>{{ showCreateModal ? '创建村庄' : '编辑村庄' }}</h3>
          <button @click="closeModal" class="btn-close">
            <X class="icon" />
          </button>
        </div>
        <form @submit.prevent="submitForm" class="modal-body">
          <div class="form-row">
            <div class="form-group">
              <label>村庄名称 *</label>
              <input 
                v-model="formData.villageName" 
                type="text" 
                required 
                placeholder="请输入村庄名称"
              />
            </div>
            <div class="form-group">
              <label>村庄编码</label>
              <input 
                v-model="formData.villageCode" 
                type="text" 
                placeholder="请输入村庄编码"
              />
            </div>
          </div>
          
          <div class="form-row">
            <div class="form-group">
              <label>村庄类型 *</label>
              <select v-model="formData.villageType" required>
                <option value="ADMINISTRATIVE">行政村</option>
                <option value="NATURAL">自然村</option>
              </select>
            </div>
            <div class="form-group">
              <label>人口数量</label>
              <input 
                v-model.number="formData.population" 
                type="number" 
                placeholder="请输入人口数量"
              />
            </div>
          </div>

          <div class="form-row">
            <div class="form-group">
              <label>户数</label>
              <input 
                v-model.number="formData.householdCount" 
                type="number" 
                placeholder="请输入户数"
              />
            </div>
            <div class="form-group">
              <label>村域面积(km²)</label>
              <input 
                v-model.number="formData.area" 
                type="number" 
                step="0.01"
                placeholder="请输入村域面积"
              />
            </div>
          </div>

          <div class="form-row">
            <div class="form-group">
              <label>耕地面积(亩)</label>
              <input 
                v-model.number="formData.cultivatedLand" 
                type="number" 
                step="0.01"
                placeholder="请输入耕地面积"
              />
            </div>
            <div class="form-group">
              <label>年收入(元)</label>
              <input 
                v-model.number="formData.annualIncome" 
                type="number" 
                step="0.01"
                placeholder="请输入年收入"
              />
            </div>
          </div>

          <div class="form-row">
            <div class="form-group">
              <label>人均收入(元)</label>
              <input 
                v-model.number="formData.perCapitaIncome" 
                type="number" 
                step="0.01"
                placeholder="请输入人均收入"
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
          </div>

          <div class="form-group">
            <label>村庄地址</label>
            <input 
              v-model="formData.address" 
              type="text" 
              placeholder="请输入村庄地址"
            />
          </div>

          <div class="form-row">
            <div class="form-group">
              <label>村主任</label>
              <input 
                v-model="formData.villageLeader" 
                type="text" 
                placeholder="请输入村主任姓名"
              />
            </div>
            <div class="form-group">
              <label>村支书</label>
              <input 
                v-model="formData.partySecretary" 
                type="text" 
                placeholder="请输入村支书姓名"
              />
            </div>
          </div>

          <div class="form-group">
            <label>主要产业</label>
            <input 
              v-model="formData.mainIndustry" 
              type="text" 
              placeholder="请输入主要产业"
            />
          </div>

          <div class="form-group">
            <label>特色产品</label>
            <input 
              v-model="formData.specialtyProducts" 
              type="text" 
              placeholder="请输入特色产品"
            />
          </div>

          <div class="form-group">
            <label>村庄描述</label>
            <textarea 
              v-model="formData.description" 
              placeholder="请输入村庄描述"
              rows="3"
            ></textarea>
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
  MapPin, 
  Users, 
  Home, 
  TrendingUp, 
  RefreshCw, 
  Plus, 
  Edit, 
  Trash2, 
  X,
  Phone
} from 'lucide-vue-next'
import { villageInfoAPI } from '@/api'

// 响应式数据
const loading = ref(false)
const submitting = ref(false)
const villages = ref([])
const statisticsOverview = ref(null)
const showCreateModal = ref(false)
const showEditModal = ref(false)
const selectedType = ref('')
const searchKeyword = ref('')
const editingVillage = ref(null)

// 表单数据
const formData = ref({
  villageName: '',
  villageCode: '',
  villageType: 'ADMINISTRATIVE',
  population: null,
  householdCount: null,
  area: null,
  cultivatedLand: null,
  villageLeader: '',
  partySecretary: '',
  contactPhone: '',
  address: '',
  longitude: null,
  latitude: null,
  elevation: null,
  mainIndustry: '',
  specialtyProducts: '',
  annualIncome: null,
  perCapitaIncome: null,
  establishmentDate: null,
  description: ''
})

// 计算属性
const filteredVillages = computed(() => {
  let filtered = villages.value

  // 按类型过滤
  if (selectedType.value) {
    filtered = filtered.filter(village => village.villageType === selectedType.value)
  }

  // 按关键词搜索
  if (searchKeyword.value) {
    const keyword = searchKeyword.value.toLowerCase()
    filtered = filtered.filter(village => 
      village.villageName.toLowerCase().includes(keyword) ||
      (village.villageCode && village.villageCode.toLowerCase().includes(keyword)) ||
      (village.villageLeader && village.villageLeader.toLowerCase().includes(keyword)) ||
      (village.partySecretary && village.partySecretary.toLowerCase().includes(keyword)) ||
      (village.mainIndustry && village.mainIndustry.toLowerCase().includes(keyword))
    )
  }

  return filtered
})

// 方法
const loadVillages = async () => {
  try {
    loading.value = true
    const response = await villageInfoAPI.getAllVillages()
    villages.value = response.data || []
  } catch (error) {
    console.error('加载村庄列表失败:', error)
  } finally {
    loading.value = false
  }
}

const loadStatisticsOverview = async () => {
  try {
    const response = await villageInfoAPI.getVillageStatisticsOverview()
    statisticsOverview.value = response.data
  } catch (error) {
    console.error('加载统计概览失败:', error)
  }
}

const refreshVillages = () => {
  loadVillages()
  loadStatisticsOverview()
}

const filterVillages = () => {
  // 过滤逻辑在计算属性中处理
}

const searchVillages = () => {
  // 搜索逻辑在计算属性中处理
}

const getVillageColor = (type) => {
  const colors = {
    'ADMINISTRATIVE': '#0984e3',
    'NATURAL': '#27ae60'
  }
  return colors[type] || '#636e72'
}

const getVillageTypeName = (type) => {
  const names = {
    'ADMINISTRATIVE': '行政村',
    'NATURAL': '自然村'
  }
  return names[type] || type
}

const formatNumber = (num) => {
  if (!num) return '0'
  return num.toLocaleString()
}

const formatCurrency = (amount) => {
  if (!amount) return '¥0'
  return `¥${amount.toLocaleString()}`
}

const editVillage = (village) => {
  editingVillage.value = village
  formData.value = { ...village }
  showEditModal.value = true
}

const deleteVillage = async (id) => {
  if (confirm('确定要删除这个村庄吗？')) {
    try {
      await villageInfoAPI.deleteVillage(id)
      await loadVillages()
    } catch (error) {
      console.error('删除村庄失败:', error)
    }
  }
}

const closeModal = () => {
  showCreateModal.value = false
  showEditModal.value = false
  editingVillage.value = null
  resetForm()
}

const resetForm = () => {
  formData.value = {
    villageName: '',
    villageCode: '',
    villageType: 'ADMINISTRATIVE',
    population: null,
    householdCount: null,
    area: null,
    cultivatedLand: null,
    villageLeader: '',
    partySecretary: '',
    contactPhone: '',
    address: '',
    longitude: null,
    latitude: null,
    elevation: null,
    mainIndustry: '',
    specialtyProducts: '',
    annualIncome: null,
    perCapitaIncome: null,
    establishmentDate: null,
    description: ''
  }
}

const submitForm = async () => {
  try {
    submitting.value = true
    
    if (showCreateModal.value) {
      await villageInfoAPI.createVillage(formData.value)
    } else {
      await villageInfoAPI.updateVillage(editingVillage.value.id, formData.value)
    }
    
    await loadVillages()
    closeModal()
  } catch (error) {
    console.error('保存村庄失败:', error)
  } finally {
    submitting.value = false
  }
}

// 生命周期
onMounted(() => {
  loadVillages()
  loadStatisticsOverview()
})
</script>

<style scoped>
.village-management {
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

.villages-section {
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

.villages-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(400px, 1fr));
  gap: 24px;
}

.village-card {
  background: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s ease;
  border: 1px solid #e9ecef;
}

.village-card:hover {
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

.village-code {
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

.village-info {
  margin-bottom: 16px;
}

.info-row {
  display: flex;
  gap: 20px;
  margin-bottom: 12px;
}

.info-item {
  flex: 1;
  display: flex;
  justify-content: space-between;
  font-size: 14px;
}

.info-item .label {
  color: #636e72;
  font-weight: 500;
}

.info-item .value {
  color: #2d3436;
  font-weight: 600;
}

.leadership-info, .industry-info {
  margin-bottom: 16px;
  padding: 12px;
  background: #f8f9fa;
  border-radius: 8px;
}

.leadership-info h4, .industry-info h4 {
  margin: 0 0 8px 0;
  font-size: 14px;
  color: #2d3436;
  font-weight: 600;
}

.leadership-list, .industry-list {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.leader-item, .industry-item {
  display: flex;
  justify-content: space-between;
  font-size: 13px;
}

.leader-title, .industry-label {
  color: #636e72;
}

.leader-name, .industry-value {
  color: #2d3436;
  font-weight: 500;
}

.card-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 16px;
  border-top: 1px solid #e9ecef;
}

.contact-info {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 13px;
  color: #636e72;
}

.contact-icon {
  width: 14px;
  height: 14px;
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
  max-width: 800px;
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

.form-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 16px;
  margin-bottom: 16px;
}

.form-group {
  margin-bottom: 16px;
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
  .villages-grid {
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
  
  .form-row {
    grid-template-columns: 1fr;
  }
  
  .info-row {
    flex-direction: column;
    gap: 8px;
  }
  
  .modal-content {
    width: 95%;
    margin: 20px;
  }
}
</style>


