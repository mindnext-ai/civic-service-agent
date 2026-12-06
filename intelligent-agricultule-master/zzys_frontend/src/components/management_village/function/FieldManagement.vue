<template>
  <div class="management-container">
    <div class="page-header">
      <h2 class="page-title">农田信息管理</h2>
      <button @click="openAddDialog" class="btn-primary">
        <MapPin :size="16" />
        新增农田
      </button>
    </div>

    <!-- 统计卡片 -->
    <div class="stats-grid">
      <div class="stat-card">
        <div class="stat-icon" style="background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);">
          <MapPin :size="24" />
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ totalFields }}</div>
          <div class="stat-label">农田总数</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);">
          <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><rect x="3" y="3" width="18" height="18" rx="2"/><path d="M3 9h18"/><path d="M9 21V9"/></svg>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ totalArea.toFixed(2) }}</div>
          <div class="stat-label">总面积(亩)</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);">
          <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><line x1="12" y1="2" x2="12" y2="22"/><path d="M17 5H9.5a3.5 3.5 0 0 0 0 7h5a3.5 3.5 0 0 1 0 7H6"/></svg>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ subsidyCount }}</div>
          <div class="stat-label">补贴农田数</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);">
          <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="12" r="10"/><path d="M8 12h8"/><path d="M12 8v8"/></svg>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ averageArea.toFixed(2) }}</div>
          <div class="stat-label">平均面积(亩)</div>
        </div>
      </div>
    </div>

    <!-- 图表区域 -->
    <div class="charts-grid">
      <div class="chart-card">
        <div class="chart-header">
          <h3>土地类型分布</h3>
          <div class="chart-subtitle">按土地类型统计农田数量</div>
        </div>
        <div class="chart-content">
          <div class="pie-chart-container">
            <svg :width="pieChartWidth" :height="pieChartHeight" class="pie-chart">
              <defs>
                <filter id="shadow" x="-50%" y="-50%" width="200%" height="200%">
                  <feDropShadow dx="2" dy="2" stdDeviation="3" flood-opacity="0.3"/>
                </filter>
              </defs>
              <g :transform="`translate(${pieChartWidth/2}, ${pieChartHeight/2})`">
                <path
                  v-for="(slice, index) in landTypeDistribution"
                  :key="index"
                  :d="slice.path"
                  :fill="slice.color"
                  :stroke="hoveredSlice === index ? '#fff' : 'none'"
                  :stroke-width="hoveredSlice === index ? 3 : 0"
                  :filter="hoveredSlice === index ? 'url(#shadow)' : 'none'"
                  :transform="hoveredSlice === index ? 'scale(1.05)' : 'scale(1)'"
                  @mouseenter="hoveredSlice = index"
                  @mouseleave="hoveredSlice = null"
                  class="pie-slice"
                  style="transition: all 0.3s ease;"
                />
                <text v-if="hoveredSlice !== null" text-anchor="middle" dy=".3em" class="pie-text">
                  {{ landTypeDistribution[hoveredSlice]?.label }}: {{ landTypeDistribution[hoveredSlice]?.value }}块
                </text>
                <text v-else text-anchor="middle" dy=".3em" class="pie-center-text">
                  总计 {{ landTypeDistribution.reduce((sum, item) => sum + item.value, 0) }} 块
                </text>
              </g>
            </svg>
            <div class="pie-legend">
              <div 
                v-for="(slice, index) in landTypeDistribution" 
                :key="index"
                class="legend-item"
                :class="{ active: hoveredSlice === index }"
                @mouseenter="hoveredSlice = index"
                @mouseleave="hoveredSlice = null"
              >
                <div class="legend-color" :style="{ backgroundColor: slice.color }"></div>
                <span class="legend-label">{{ slice.label }}</span>
                <span class="legend-value">{{ slice.value }}</span>
              </div>
            </div>
          </div>
        </div>
      </div>

      <div class="chart-card">
        <div class="chart-header">
          <h3>补贴状态分布</h3>
          <div class="chart-subtitle">按补贴类型统计农田数量</div>
        </div>
        <div class="chart-content">
          <div class="bar-chart-container">
            <svg :width="barChartWidth" :height="barChartHeight" class="bar-chart">
              <defs>
                <linearGradient v-for="(bar, index) in subsidyDistribution" :key="`gradient-${index}`" :id="`gradient-${index}`" x1="0%" y1="0%" x2="0%" y2="100%">
                  <stop offset="0%" :style="`stop-color:${bar.color};stop-opacity:1`" />
                  <stop offset="100%" :style="`stop-color:${bar.color};stop-opacity:0.7`" />
                </linearGradient>
                <filter id="bar-shadow" x="-50%" y="-50%" width="200%" height="200%">
                  <feDropShadow dx="1" dy="2" stdDeviation="2" flood-opacity="0.2"/>
                </filter>
              </defs>
              <g v-for="(bar, index) in subsidyDistribution" :key="index">
                <rect
                  :x="bar.x"
                  :y="bar.y"
                  :width="bar.width"
                  :height="bar.height"
                  :fill="hoveredBar === index ? `url(#gradient-${index})` : bar.color"
                  :filter="hoveredBar === index ? 'url(#bar-shadow)' : 'none'"
                  :transform="hoveredBar === index ? 'translateY(-2px)' : 'translateY(0px)'"
                  @mouseenter="hoveredBar = index"
                  @mouseleave="hoveredBar = null"
                  class="bar"
                  style="transition: all 0.3s ease;"
                />
                <text
                  :x="bar.x + bar.width/2"
                  :y="barChartHeight - 10"
                  text-anchor="middle"
                  class="bar-label"
                >
                  {{ bar.label }}
                </text>
                <text
                  v-if="hoveredBar === index"
                  :x="bar.x + bar.width/2"
                  :y="bar.y - 8"
                  text-anchor="middle"
                  class="bar-value"
                >
                  {{ bar.value }}块
                </text>
              </g>
            </svg>
            <div class="bar-summary">
              <div class="summary-item">
                <span class="summary-label">总农田数：</span>
                <span class="summary-value">{{ subsidyDistribution.reduce((sum, item) => sum + item.value, 0) }}块</span>
              </div>
              <div class="summary-item">
                <span class="summary-label">种粮补贴：</span>
                <span class="summary-value">{{ subsidyDistribution.filter(item => item.label === '种粮补贴').reduce((sum, item) => sum + item.value, 0) }}块</span>
              </div>
              <div class="summary-item">
                <span class="summary-label">高标准补贴：</span>
                <span class="summary-value">{{ subsidyDistribution.filter(item => item.label === '高标准补贴').reduce((sum, item) => sum + item.value, 0) }}块</span>
              </div>
              <div class="summary-item">
                <span class="summary-label">其他补贴：</span>
                <span class="summary-value">{{ subsidyDistribution.filter(item => item.label === '其他补贴').reduce((sum, item) => sum + item.value, 0) }}块</span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 搜索筛选 -->
    <div class="search-section">
      <div class="search-row">
      <div class="search-item">
        <label>农田名称：</label>
        <input v-model="searchForm.fieldName" placeholder="请输入农田名称" />
      </div>
      <div class="search-item">
        <label>土地类型：</label>
        <select v-model="searchForm.landType">
          <option value="">全部</option>
            <option value="CROPLAND">耕地</option>
            <option value="FOREST_LAND">林地</option>
            <option value="GRASSLAND">草地</option>
            <option value="WATERS">水域</option>
            <option value="CONSTRUCTION_LAND">建设用地</option>
            <option value="UNUSED_LAND">未利用地</option>
        </select>
      </div>
      <div class="search-item">
        <label>主要作物：</label>
        <input v-model="searchForm.mainCrop" placeholder="请输入主要作物" />
      </div>
      <div class="search-item">
        <label>补贴状态：</label>
        <select v-model="searchForm.subsidyStatus">
          <option value="">全部</option>
            <option value="NO_SUBSIDY">无补贴</option>
            <option value="GRAIN_SUBSIDY">种粮补贴</option>
            <option value="HIGH_STANDARD_SUBSIDY">高标准农田补贴</option>
            <option value="OTHER_SUBSIDY">其他补贴</option>
        </select>
      </div>
      </div>
      <div class="search-actions">
        <button @click="handleSearch(true)" class="btn-primary">搜索</button>
      <button @click="handleReset" class="btn-reset">重置</button>
      </div>
    </div>

    <!-- 数据表格 -->
    <div class="table-container">
      <table class="data-table">
        <thead>
          <tr>
            <th>农田ID</th>
            <th>农田名称</th>
            <th>责任农民ID</th>
            <th>地理编码</th>
            <th>土地类型</th>
            <th>土壤类型</th>
            <th>面积(亩)</th>
            <th>权利类型</th>
            <th>承包期限</th>
            <th>主要作物</th>
            <th>种植周期</th>
            <th>土壤墒情(%)</th>
            <th>灌溉方式</th>
            <th>补贴状态</th>
            <th>监测设备</th>
            <th>上次巡查</th>
            <th>所属村庄ID</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="item in tableData" :key="item.id">
            <td>{{ item.id }}</td>
            <td>{{ item.fieldName }}</td>
            <td>{{ item.farmerId }}</td>
            <td>{{ item.locationCode }}</td>
            <td>{{ getLandTypeText(item.landType) }}</td>
            <td>{{ item.soilType }}</td>
            <td>{{ item.fieldArea }}</td>
            <td>{{ item.rightType }}</td>
            <td>{{ item.rightTerm || '-' }}</td>
            <td>{{ item.mainCrop }}</td>
            <td>{{ item.plantingCycle }}</td>
            <td>{{ item.soilMoisture || '-' }}</td>
            <td>{{ item.irrigationType || '-' }}</td>
            <td>
              <span :class="getSubsidyClass(item.subsidyStatus)">
                {{ getSubsidyText(item.subsidyStatus) }}
              </span>
            </td>
            <td>{{ item.monitorDeviceId || '-' }}</td>
            <td>{{ formatDateTime(item.lastInspectTime) }}</td>
            <td>{{ item.villageId || '-' }}</td>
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
    <div v-if="dialogVisible" class="dialog-overlay" @click.self="closeDialog">
      <div class="dialog-content">
        <div class="dialog-header">
          <h3>{{ dialogTitle }}</h3>
          <button @click="closeDialog" class="btn-close">
            <X :size="20" />
          </button>
        </div>
        <div class="dialog-body">
          <div class="form-row">
            <div class="form-item">
              <label><span class="required">*</span>农田名称：</label>
              <input v-model="formData.fieldName" placeholder="请输入农田名称" />
            </div>
            <div class="form-item">
              <label><span class="required">*</span>责任农民ID：</label>
              <input v-model.number="formData.farmerId" type="number" placeholder="请输入责任农民ID" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label><span class="required">*</span>地理编码：</label>
              <input v-model="formData.locationCode" placeholder="GIS坐标+地块编码" />
            </div>
            <div class="form-item">
              <label>所属村庄ID：</label>
              <input v-model.number="formData.villageId" type="number" placeholder="请输入村庄ID" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label><span class="required">*</span>土地类型：</label>
              <select v-model="formData.landType">
                <option value="">请选择</option>
                <option value="CROPLAND">耕地</option>
                <option value="FOREST_LAND">林地</option>
                <option value="GRASSLAND">草地</option>
                <option value="WATERS">水域</option>
                <option value="CONSTRUCTION_LAND">建设用地</option>
                <option value="UNUSED_LAND">未利用地</option>
              </select>
            </div>
            <div class="form-item">
              <label><span class="required">*</span>土壤类型：</label>
              <select v-model="formData.soilType">
                <option value="">请选择</option>
                <option value="黏土">黏土</option>
                <option value="壤土">壤土</option>
                <option value="沙土">沙土</option>
                <option value="砂壤土">砂壤土</option>
              </select>
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label><span class="required">*</span>实际面积(亩)：</label>
              <input v-model.number="formData.fieldArea" type="number" step="0.01" placeholder="请输入面积" />
            </div>
            <div class="form-item">
              <label><span class="required">*</span>权利类型：</label>
              <select v-model="formData.rightType">
                <option value="">请选择</option>
                <option value="承包经营">承包经营</option>
                <option value="流转经营">流转经营</option>
                <option value="自有土地">自有土地</option>
              </select>
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label>承包/流转期限：</label>
              <input v-model="formData.rightTerm" placeholder="如：2020-2050" />
            </div>
            <div class="form-item">
              <label><span class="required">*</span>主要作物：</label>
              <input v-model="formData.mainCrop" placeholder="请输入主要作物" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label><span class="required">*</span>种植周期：</label>
              <select v-model="formData.plantingCycle">
                <option value="">请选择</option>
                <option value="一年一季">一年一季</option>
                <option value="一年两季">一年两季</option>
                <option value="一年三季">一年三季</option>
                <option value="多年生">多年生</option>
              </select>
            </div>
            <div class="form-item">
              <label>灌溉方式：</label>
              <select v-model="formData.irrigationType">
                <option value="">请选择</option>
                <option value="滴灌">滴灌</option>
                <option value="喷灌">喷灌</option>
                <option value="漫灌">漫灌</option>
                <option value="自然降雨">自然降雨</option>
              </select>
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label>土壤墒情(%)：</label>
              <input v-model.number="formData.soilMoisture" type="number" step="0.01" placeholder="请输入土壤墒情" />
            </div>
            <div class="form-item">
              <label><span class="required">*</span>补贴状态：</label>
              <select v-model="formData.subsidyStatus">
                <option value="">请选择</option>
                <option value="NO_SUBSIDY">无补贴</option>
                <option value="GRAIN_SUBSIDY">种粮补贴</option>
                <option value="HIGH_STANDARD_SUBSIDY">高标准农田补贴</option>
                <option value="OTHER_SUBSIDY">其他补贴</option>
              </select>
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label>监测设备ID：</label>
              <input v-model="formData.monitorDeviceId" placeholder="请输入物联网设备ID" />
            </div>
            <div class="form-item">
              <label>上次巡查时间：</label>
              <input v-model="formData.lastInspectTime" type="datetime-local" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item full">
              <label>施肥用药记录：</label>
              <textarea v-model="formData.fertilizerRecord" rows="2" placeholder="请输入施肥用药记录"></textarea>
            </div>
          </div>
          <div class="form-row">
            <div class="form-item full">
              <label>灾害记录：</label>
              <textarea v-model="formData.disasterRecord" rows="2" placeholder="请输入灾害记录"></textarea>
            </div>
          </div>
          <div class="form-row">
            <div class="form-item full">
              <label>备注信息：</label>
              <textarea v-model="formData.remark" rows="2" placeholder="请输入备注信息"></textarea>
            </div>
          </div>
        </div>
        <div class="dialog-footer">
          <button @click="closeDialog" class="btn-cancel">取消</button>
          <button @click="handleSubmit" class="btn-primary">确定</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { MapPin, X } from 'lucide-vue-next'
import { fieldAPI } from '@/api/village-management/field'
import { useUserStore } from '@/store/user'

const userStore = useUserStore()

// 搜索表单
const searchForm = ref({
  fieldName: '',
  landType: '',
  mainCrop: '',
  subsidyStatus: ''
})

// 表格数据
const tableData = ref([])

// 分页
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(4)
const totalPages = computed(() => Math.ceil(total.value / pageSize.value))

// 对话框
const dialogVisible = ref(false)
const dialogMode = ref('add')
const dialogTitle = computed(() => dialogMode.value === 'add' ? '新增农田信息' : '编辑农田信息')

// 表单数据
const formData = ref({
  id: null,
  fieldName: '',
  farmerId: null,
  locationCode: '',
  landType: '',
  soilType: '',
  fieldArea: null,
  rightType: '',
  rightTerm: '',
  mainCrop: '',
  plantingCycle: '',
  soilMoisture: null,
  irrigationType: '',
  subsidyStatus: '',
  monitorDeviceId: '',
  lastInspectTime: '',
  fertilizerRecord: '',
  disasterRecord: '',
  villageId: null,
  remark: ''
})

// 图表相关
const pieChartWidth = 300
const pieChartHeight = 200
const barChartWidth = 400
const barChartHeight = 200
const hoveredSlice = ref(null)
const hoveredBar = ref(null)

// 图表数据
const landTypeDistributionData = ref([])
const subsidyDistributionData = ref([])
const villageDistributionData = ref([])

// 加载图表数据
const loadChartData = async () => {
  try {
    const response = await fieldAPI.getFieldOverview()
    if (response && response.code === 200) {
      landTypeDistributionData.value = response.data.landTypeDistribution || []
      subsidyDistributionData.value = response.data.subsidyDistribution || []
      villageDistributionData.value = response.data.villageDistribution || []
    } else {
      console.error('获取图表数据失败:', response?.message)
      setDefaultChartData()
    }
  } catch (error) {
    console.error('获取图表数据失败:', error)
    setDefaultChartData()
  }
}

// 设置默认图表数据
const setDefaultChartData = () => {
  landTypeDistributionData.value = []
  subsidyDistributionData.value = []
  villageDistributionData.value = []
}

// 统计数据
const statistics = ref({
  totalFields: 0,
  totalArea: 0,
  averageArea: 0,
  subsidyCount: 0
})

// 加载统计数据
const loadStatistics = async () => {
  try {
    const response = await fieldAPI.getFieldStatistics()
    if (response && response.code === 200) {
      statistics.value = {
        totalFields: response.data.totalFields || 0,
        totalArea: response.data.totalArea || 0,
        averageArea: response.data.averageArea || 0,
        subsidyCount: response.data.subsidyCount || 0
      }
    } else {
      console.error('获取统计信息失败:', response?.message)
      setDefaultStatistics()
    }
  } catch (error) {
    console.error('获取统计信息失败:', error)
    setDefaultStatistics()
  }
}

// 设置默认统计值
const setDefaultStatistics = () => {
  statistics.value = {
    totalFields: 0,
    totalArea: 0,
    averageArea: 0,
    subsidyCount: 0
  }
}

// 计算属性（用于模板显示）
const totalFields = computed(() => statistics.value.totalFields)
const totalArea = computed(() => statistics.value.totalArea)
const averageArea = computed(() => statistics.value.averageArea)
const subsidyCount = computed(() => statistics.value.subsidyCount)

// 土地类型分布数据
const landTypeDistribution = computed(() => {
  // 土地类型映射（后端已统一返回中文值）
  const typeMap = {
    '耕地': { label: '耕地', color: '#4caf50' },
    '林地': { label: '林地', color: '#8bc34a' },
    '草地': { label: '草地', color: '#cddc39' },
    '水域': { label: '水域', color: '#2196f3' },
    '建设用地': { label: '建设用地', color: '#ff9800' },
    '未利用地': { label: '未利用地', color: '#9e9e9e' },
    '加工厂': { label: '加工厂', color: '#795548' },
    '果园': { label: '果园', color: '#8bc34a' },
    '菜地': { label: '菜地', color: '#4caf50' },
    '茶园': { label: '茶园', color: '#4caf50' }
  }
  
  // 使用后端数据
  const data = landTypeDistributionData.value.map(item => {
    const type = typeMap[item.land_type] || { label: item.land_type, color: '#666' }
    return {
      label: type.label,
      value: item.count || 0,
      color: type.color
    }
  })
  
  // 如果没有数据，返回空数组
  if (data.length === 0) {
    return []
  }
  
  const total = data.reduce((sum, item) => sum + item.value, 0)
  let currentAngle = 0

  return data.map(item => {
    const percentage = total > 0 ? item.value / total : 0
    const angle = percentage * 2 * Math.PI
    const startAngle = currentAngle
    const endAngle = currentAngle + angle

    const x1 = Math.cos(startAngle) * 60
    const y1 = Math.sin(startAngle) * 60
    const x2 = Math.cos(endAngle) * 60
    const y2 = Math.sin(endAngle) * 60
    
    const largeArcFlag = angle > Math.PI ? 1 : 0
    
    const path = `M 0 0 L ${x1} ${y1} A 60 60 0 ${largeArcFlag} 1 ${x2} ${y2} Z`
    
    currentAngle += angle
    
    return { ...item, path }
  })
})

// 补贴状态分布数据
const subsidyDistribution = computed(() => {
  // 补贴状态映射（与前端四种选项保持一致）
  const statusMap = {
    '无补贴': { label: '无补贴', color: '#9e9e9e' },
    '种粮补贴': { label: '种粮补贴', color: '#4caf50' },
    '高标准补贴': { label: '高标准补贴', color: '#2196f3' },
    '其他补贴': { label: '其他补贴', color: '#ff9800' }
  }
  
  // 使用后端数据
  const data = subsidyDistributionData.value.map(item => {
    const status = statusMap[item.subsidy_status] || { label: item.subsidy_status, color: '#666' }
    return {
      label: status.label,
      value: item.count || 0,
      color: status.color
    }
  })
  
  // 如果没有数据，返回空数组
  if (data.length === 0) {
    return []
  }
  
  const maxValue = Math.max(...data.map(item => item.value), 1)
  const barWidth = barChartWidth / data.length - 10
  
  return data.map((item, index) => ({
    ...item,
    x: index * (barWidth + 10) + 5,
    y: barChartHeight - 40 - (item.value / maxValue) * (barChartHeight - 60),
    width: barWidth,
    height: (item.value / maxValue) * (barChartHeight - 60)
  }))
})

// 工具方法
const getLandTypeText = (type) => {
  const map = {
    'CROPLAND': '耕地',
    'FOREST_LAND': '林地',
    'GRASSLAND': '草地',
    'WATERS': '水域',
    'CONSTRUCTION_LAND': '建设用地',
    'UNUSED_LAND': '未利用地'
  }
  return map[type] || '-'
}

const getSubsidyText = (status) => {
  const map = {
    'NO_SUBSIDY': '无补贴',
    'GRAIN_SUBSIDY': '种粮补贴',
    'HIGH_STANDARD_SUBSIDY': '高标准补贴',
    'OTHER_SUBSIDY': '其他补贴'
  }
  return map[status] || '-'
}

const getSubsidyClass = (status) => {
  const map = {
    'NO_SUBSIDY': 'status-normal',
    'GRAIN_SUBSIDY': 'status-success',
    'HIGH_STANDARD_SUBSIDY': 'status-info',
    'OTHER_SUBSIDY': 'status-warning'
  }
  return map[status] || 'status-normal'
}

const formatDateTime = (dateTime) => {
  if (!dateTime) return '-'
  return new Date(dateTime).toLocaleString()
}

// 方法
const handleSearch = async (resetPage = false) => {
  try {
    loading.value = true
    // 如果是搜索操作，重置到第一页
    if (resetPage) {
      currentPage.value = 1
    }
    const params = {
      page: currentPage.value,
      pageSize: pageSize.value,
      fieldName: searchForm.value.fieldName,
      landType: searchForm.value.landType,
      mainCrop: searchForm.value.mainCrop,
      subsidyStatus: searchForm.value.subsidyStatus,
      villageId: userStore.user?.villageId // 添加 villageId 参数
    }
    const response = await fieldAPI.getFields(params)
    if (response.code === 200) {
      tableData.value = response.data.records || response.data
      total.value = response.data.total || response.data.length
      // 重新加载统计数据和图表数据
      await loadStatistics()
      await loadChartData()
    } else {
      console.error('搜索失败:', response.message)
    }
  } catch (error) {
    console.error('搜索失败:', error)
  } finally {
    loading.value = false
  }
}

const handleReset = async () => {
  searchForm.value = {
    fieldName: '',
    landType: '',
    mainCrop: '',
    subsidyStatus: ''
  }
  currentPage.value = 1 // 重置页码
  await handleSearch(false) // 重新加载数据，不重置页码
}

const openAddDialog = () => {
  dialogMode.value = 'add'
  formData.value = {
    id: null,
    fieldName: '',
    farmerId: null,
    locationCode: '',
    landType: '',
    soilType: '',
    fieldArea: null,
    rightType: '',
    rightTerm: '',
    mainCrop: '',
    plantingCycle: '',
    soilMoisture: null,
    irrigationType: '',
    subsidyStatus: '',
    monitorDeviceId: '',
    lastInspectTime: '',
    fertilizerRecord: '',
    disasterRecord: '',
    villageId: null,
    remark: ''
  }
  dialogVisible.value = true
}

const handleEdit = (item) => {
  dialogMode.value = 'edit'
  formData.value = { ...item }
  dialogVisible.value = true
}

const handleView = (item) => {
  console.log('查看', item)
  // TODO: 实现查看详情逻辑
}

const handleDelete = async (item) => {
  if (confirm(`确定要删除农田"${item.fieldName}"的信息吗？`)) {
    try {
      loading.value = true
      const response = await fieldAPI.deleteField(item.id)
      if (response.code === 200) {
        alert('删除成功')
        await handleSearch(false) // 重新加载数据，不重置页码
      } else {
        alert(response.message || '删除失败')
      }
    } catch (error) {
      console.error('删除失败:', error)
      alert('删除失败，请重试')
    } finally {
      loading.value = false
    }
  }
}

const handleSubmit = async () => {
  // 表单验证
  if (!formData.value.fieldName) {
    alert('请输入农田名称')
    return
  }
  if (!formData.value.farmerId) {
    alert('请输入责任农民ID')
    return
  }
  if (!formData.value.locationCode) {
    alert('请输入地理编码')
    return
  }
  if (!formData.value.landType) {
    alert('请选择土地类型')
    return
  }
  if (!formData.value.soilType) {
    alert('请选择土壤类型')
    return
  }
  if (!formData.value.fieldArea || formData.value.fieldArea <= 0) {
    alert('请输入有效的农田面积')
    return
  }
  if (!formData.value.rightType) {
    alert('请选择权利类型')
    return
  }
  if (!formData.value.mainCrop) {
    alert('请输入主要作物')
    return
  }
  if (!formData.value.plantingCycle) {
    alert('请选择种植周期')
    return
  }
  if (!formData.value.subsidyStatus) {
    alert('请选择补贴状态')
    return
  }

  try {
    loading.value = true
    
    // 新增时自动设置 villageId
    if (dialogMode.value === 'add') {
      formData.value.villageId = userStore.user?.villageId
    }
    
    let response
    if (dialogMode.value === 'add') {
      // 新增
      response = await fieldAPI.createField(formData.value)
    } else {
      // 编辑
      response = await fieldAPI.updateField(formData.value.id, formData.value)
    }
    
    if (response.code === 200) {
      alert(dialogMode.value === 'add' ? '新增成功' : '更新成功')
      await handleSearch(false) // 重新加载数据，不重置页码
      closeDialog()
    } else {
      alert(response.message || '操作失败')
    }
  } catch (error) {
    console.error('操作失败:', error)
    alert('操作失败，请重试')
  } finally {
    loading.value = false
  }
}

const closeDialog = () => {
  dialogVisible.value = false
}

const prevPage = async () => {
  if (currentPage.value > 1) {
    currentPage.value--
    await handleSearch(false) // 重新加载数据，不重置页码
  }
}

const nextPage = async () => {
  if (currentPage.value < totalPages.value) {
    currentPage.value++
    await handleSearch(false) // 重新加载数据，不重置页码
  }
}

// 初始化
const loading = ref(false)

onMounted(async () => {
  await loadStatistics() // 先加载统计数据
  await loadChartData() // 加载图表数据
  await handleSearch(false) // 再加载表格数据，不重置页码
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
  font-weight: bold;
  color: #333;
  margin: 0;
}

.btn-primary {
  background: #1976d2;
  color: white;
  border: none;
  padding: 10px 20px;
  border-radius: 4px;
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
}

.btn-primary:hover {
  background: #1565c0;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
  margin-bottom: 30px;
}

.stat-card {
  background: white;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
  display: flex;
  align-items: center;
  gap: 15px;
}

.stat-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
}

.stat-content {
  flex: 1;
}

.stat-label {
  font-size: 14px;
  color: #666;
  margin-bottom: 5px;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  color: #333;
}

.charts-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
  margin-bottom: 30px;
}

.chart-card {
  background: white;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

.chart-header {
  margin-bottom: 20px;
  text-align: center;
}

.chart-header h3 {
  margin: 0 0 8px 0;
  font-size: 18px;
  font-weight: 600;
  color: #2c3e50;
}

.chart-subtitle {
  font-size: 12px;
  color: #7f8c8d;
  margin: 0;
}

.chart-content {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 300px;
}

.pie-chart-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 20px;
}

.pie-chart {
  border-radius: 8px;
  background: linear-gradient(135deg, #f8f9fa 0%, #e9ecef 100%);
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
}

.pie-slice {
  cursor: pointer;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}

.pie-slice:hover {
  filter: brightness(1.1);
}

.pie-text {
  font-size: 14px;
  font-weight: 600;
  fill: #2c3e50;
  text-shadow: 0 1px 2px rgba(255,255,255,0.8);
}

.pie-center-text {
  font-size: 12px;
  font-weight: 500;
  fill: #7f8c8d;
}

.pie-legend {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  justify-content: center;
  max-width: 300px;
}

.legend-item {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 6px 12px;
  border-radius: 20px;
  background: rgba(255,255,255,0.8);
  border: 1px solid rgba(0,0,0,0.1);
  cursor: pointer;
  transition: all 0.3s ease;
}

.legend-item:hover,
.legend-item.active {
  background: rgba(255,255,255,1);
  box-shadow: 0 2px 8px rgba(0,0,0,0.15);
  transform: translateY(-1px);
}

.legend-color {
  width: 12px;
  height: 12px;
  border-radius: 50%;
  box-shadow: 0 1px 3px rgba(0,0,0,0.2);
}

.legend-label {
  font-size: 12px;
  color: #2c3e50;
  font-weight: 500;
}

.legend-value {
  font-size: 12px;
  color: #7f8c8d;
  font-weight: 600;
}

.bar-chart-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 20px;
}

.bar-chart {
  border-radius: 8px;
  background: linear-gradient(135deg, #f8f9fa 0%, #e9ecef 100%);
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
}

.bar {
  cursor: pointer;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  border-radius: 4px 4px 0 0;
}

.bar:hover {
  filter: brightness(1.1);
}

.bar-label {
  font-size: 11px;
  fill: #7f8c8d;
  font-weight: 500;
}

.bar-value {
  font-size: 13px;
  font-weight: 600;
  fill: #2c3e50;
  text-shadow: 0 1px 2px rgba(255,255,255,0.8);
}

.bar-summary {
  display: flex;
  gap: 16px;
  padding: 12px;
  background: linear-gradient(135deg, #f8f9fa 0%, #e9ecef 100%);
  border-radius: 8px;
  border: 1px solid rgba(0,0,0,0.1);
  justify-content: space-around;
}

.summary-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 2px;
  min-width: 80px;
}

.summary-label {
  font-size: 11px;
  color: #7f8c8d;
  font-weight: 500;
}

.summary-value {
  font-size: 14px;
  color: #2c3e50;
  font-weight: 600;
}

.search-section {
  background: white;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
  margin-bottom: 20px;
}

.search-row {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 15px;
  margin-bottom: 15px;
}

.search-item {
  display: flex;
  flex-direction: column;
  gap: 5px;
}

.search-item label {
  font-size: 14px;
  color: #333;
  font-weight: 500;
}

.search-item input,
.search-item select {
  padding: 8px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.search-actions {
  display: flex;
  gap: 10px;
}

.btn-reset {
  background: #f5f5f5;
  color: #333;
  border: 1px solid #ddd;
  padding: 8px 16px;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.btn-reset:hover {
  background: #e0e0e0;
}

.table-container {
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
  overflow: hidden;
  margin-bottom: 20px;
}

.data-table {
  width: 100%;
  border-collapse: collapse;
}

.data-table th {
  background: #f8f9fa;
  padding: 12px 6px;
  text-align: left;
  font-weight: 600;
  color: #333;
  border-bottom: 1px solid #dee2e6;
  font-size: 11px;
}

.data-table td {
  padding: 12px 6px;
  border-bottom: 1px solid #dee2e6;
  font-size: 11px;
}

.action-cell {
  white-space: nowrap;
}

.btn-link {
  background: none;
  border: none;
  color: #1976d2;
  cursor: pointer;
  padding: 4px 6px;
  margin-right: 6px;
  font-size: 11px;
}

.btn-link:hover {
  text-decoration: underline;
}

.btn-link.danger {
  color: #f44336;
}

.status-normal {
  color: #9e9e9e;
  font-weight: 500;
}

.status-success {
  color: #4caf50;
  font-weight: 500;
}

.status-info {
  color: #2196f3;
  font-weight: 500;
}

.status-warning {
  color: #ff9800;
  font-weight: 500;
}

.pagination {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: white;
  padding: 15px 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

.pagination-controls {
  display: flex;
  align-items: center;
  gap: 10px;
}

.pagination-controls button {
  background: #f5f5f5;
  border: 1px solid #ddd;
  padding: 6px 12px;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.pagination-controls button:hover:not(:disabled) {
  background: #e0e0e0;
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
  background: white;
  border-radius: 8px;
  width: 90%;
  max-width: 900px;
  max-height: 90vh;
  overflow-y: auto;
}

.dialog-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
  border-bottom: 1px solid #dee2e6;
}

.dialog-header h3 {
  margin: 0;
  font-size: 18px;
  color: #333;
}

.btn-close {
  background: none;
  border: none;
  cursor: pointer;
  padding: 4px;
  color: #666;
}

.btn-close:hover {
  color: #333;
}

.dialog-body {
  padding: 20px;
}

.form-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
  margin-bottom: 20px;
}

.form-row .form-item.full {
  grid-column: 1 / -1;
}

.form-item {
  display: flex;
  flex-direction: column;
  gap: 5px;
}

.form-item label {
  font-size: 14px;
  color: #333;
  font-weight: 500;
}

.required {
  color: #f44336;
}

.form-item input,
.form-item select,
.form-item textarea {
  padding: 10px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.form-item textarea {
  resize: vertical;
  min-height: 80px;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  padding: 20px;
  border-top: 1px solid #dee2e6;
}

.btn-cancel {
  background: #f5f5f5;
  color: #333;
  border: 1px solid #ddd;
  padding: 10px 20px;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.btn-cancel:hover {
  background: #e0e0e0;
}

@media (max-width: 768px) {
  .stats-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .charts-grid {
    grid-template-columns: 1fr;
  }
  
  .search-row {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .form-row {
    grid-template-columns: 1fr;
  }
  
  .data-table {
    font-size: 9px;
  }
  
  .data-table th,
  .data-table td {
    padding: 6px 3px;
  }
}
</style>