<template>
  <div class="management-container">
    <div class="page-header">
      <h2 class="page-title">家庭信息管理</h2>
      <button @click="openAddDialog" class="btn-primary">
        <Plus :size="16" />
        新增家庭
      </button>
    </div>

    <!-- 统计卡片 -->
    <div class="stats-grid">
      <div class="stat-card">
        <div class="stat-icon" style="background: #e3f2fd;">
          <Users :size="24" style="color: #1976d2;" />
        </div>
        <div class="stat-content">
          <div class="stat-label">家庭总数</div>
          <div class="stat-value">{{ statistics.totalFamilies }}</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #f3e5f5;">
          <UserCheck :size="24" style="color: #7b1fa2;" />
        </div>
        <div class="stat-content">
          <div class="stat-label">总人口数</div>
          <div class="stat-value">{{ statistics.totalPopulation }}</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #e8f5e9;">
          <Sprout :size="24" style="color: #388e3c;" />
        </div>
        <div class="stat-content">
          <div class="stat-label">务农人数</div>
          <div class="stat-value">{{ statistics.totalFarmers }}</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #fff3e0;">
          <MapPin :size="24" style="color: #f57c00;" />
        </div>
        <div class="stat-content">
          <div class="stat-label">土地总面积</div>
          <div class="stat-value">{{ statistics.totalLandArea }}<span class="unit">亩</span></div>
        </div>
      </div>
    </div>

    <!-- 图表区域 -->
    <div class="charts-grid">
      <div class="chart-card">
        <div class="chart-header">
          <h3>贫困状况分布</h3>
          <div class="chart-legend">
            <span class="legend-item">
              <span class="legend-color" style="background: #4caf50;"></span>
              非贫困户
            </span>
            <span class="legend-item">
              <span class="legend-color" style="background: #ff9800;"></span>
              脱贫户
            </span>
            <span class="legend-item">
              <span class="legend-color" style="background: #f44336;"></span>
              监测户
            </span>
          </div>
        </div>
        <div class="chart-content">
          <svg :width="pieChartWidth" :height="pieChartHeight" class="pie-chart">
            <g :transform="`translate(${pieChartWidth/2}, ${pieChartHeight/2})`">
              <path
                v-for="(slice, index) in povertyDistribution"
                :key="index"
                :d="slice.path"
                :fill="slice.color"
                :stroke="hoveredSlice === index ? '#333' : '#fff'"
                :stroke-width="hoveredSlice === index ? 2 : 1"
                @mouseenter="hoveredSlice = index"
                @mouseleave="hoveredSlice = null"
                class="pie-slice"
              />
              <text v-if="hoveredSlice !== null" text-anchor="middle" dy=".3em" class="pie-text">
                {{ povertyDistribution[hoveredSlice]?.label }}: {{ povertyDistribution[hoveredSlice]?.value }}户
              </text>
            </g>
          </svg>
        </div>
      </div>

      <div class="chart-card">
        <div class="chart-header">
          <h3>收入来源分布</h3>
        </div>
        <div class="chart-content">
          <svg :width="barChartWidth" :height="barChartHeight" class="bar-chart">
            <g v-for="(bar, index) in incomeDistribution" :key="index">
                <rect
                  :x="bar.x"
                  :y="bar.y"
                  :width="bar.width"
                  :height="bar.height"
                  :fill="bar.color"
                :stroke="hoveredBar === index ? '#333' : 'none'"
                :stroke-width="hoveredBar === index ? 2 : 0"
                @mouseenter="hoveredBar = index"
                @mouseleave="hoveredBar = null"
                  class="bar"
                />
                <text
                :x="bar.x + bar.width/2"
                :y="barChartHeight - 5"
                  text-anchor="middle"
                class="bar-label"
                >
                  {{ bar.label }}
                </text>
                <text
                v-if="hoveredBar === index"
                :x="bar.x + bar.width/2"
                  :y="bar.y - 5"
                  text-anchor="middle"
                class="bar-value"
                >
                {{ bar.value }}户
                </text>
            </g>
          </svg>
        </div>
      </div>
    </div>

    <!-- 搜索筛选 -->
    <div class="search-section">
      <div class="search-row">
      <div class="search-item">
        <label>户主姓名：</label>
        <input v-model="searchForm.familyName" placeholder="请输入户主姓名" />
      </div>
      <div class="search-item">
        <label>联系电话：</label>
          <input v-model="searchForm.familyPhone" placeholder="请输入联系电话" />
      </div>
      <div class="search-item">
        <label>贫困状态：</label>
        <select v-model="searchForm.povertyStatus">
          <option value="">全部</option>
            <option value="NON_POOR">非贫困户</option>
            <option value="POVERTY_ALLEVIATION">脱贫户</option>
            <option value="POOR">监测户</option>
            <option value="LOW_INCOME">低收入户</option>
            <option value="RELAPSE">返贫户</option>
        </select>
      </div>
        <div class="search-item">
          <label>所属村庄：</label>
          <input v-model="searchForm.village" placeholder="请输入村庄名称" />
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
            <th>家庭ID</th>
            <th>户主姓名</th>
            <th>身份证号</th>
            <th>详细住址</th>
            <th>户籍性质</th>
            <th>家庭人口</th>
            <th>务农人数</th>
            <th>劳动力</th>
            <th>联系电话</th>
            <th>年收入(元)</th>
            <th>收入来源</th>
            <th>土地面积(亩)</th>
            <th>土地类型</th>
            <th>贫困状态</th>
            <th>所属村庄</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="item in tableData" :key="item.id">
            <td>{{ item.id }}</td>
            <td>{{ item.familyName }}</td>
            <td>{{ maskIdCard(item.householderIdCard) }}</td>
            <td class="text-left">{{ item.familyAddress }}</td>
            <td>{{ getHouseholdTypeText(item.householdType) }}</td>
            <td>{{ item.familyPopulation }}</td>
            <td>{{ item.farmingPopulation }}</td>
            <td>{{ item.laborForceCount || '-' }}</td>
            <td>{{ item.familyPhone }}</td>
            <td>{{ formatMoney(item.annualIncome) }}</td>
            <td>{{ getIncomeSourceText(item.incomeSource) }}</td>
            <td>{{ item.landTotalArea }}</td>
            <td>{{ getLandTypeText(item.landType) }}</td>
            <td>
              <span :class="getPovertyClass(item.povertyStatus)">
                {{ getPovertyText(item.povertyStatus) }}
              </span>
            </td>
            <td>{{ item.village || '-' }}</td>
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
              <label><span class="required">*</span>户主姓名：</label>
              <input v-model="formData.familyName" placeholder="请输入户主姓名" />
            </div>
            <div class="form-item">
              <label><span class="required">*</span>身份证号：</label>
              <input v-model="formData.householderIdCard" placeholder="请输入18位身份证号" maxlength="18" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item full">
              <label><span class="required">*</span>详细住址：</label>
              <input v-model="formData.familyAddress" placeholder="省/市/县/乡/村/组" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label><span class="required">*</span>户籍性质：</label>
              <select v-model="formData.householdType">
                <option value="">请选择</option>
                <option value="AGRICULTURAL">农业户口</option>
                <option value="NON_AGRICULTURAL">非农业户口</option>
              </select>
            </div>
            <div class="form-item">
              <label><span class="required">*</span>家庭人口：</label>
              <input v-model.number="formData.familyPopulation" type="number" min="1" placeholder="请输入人口数" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label><span class="required">*</span>务农人数：</label>
              <input v-model.number="formData.farmingPopulation" type="number" min="0" placeholder="请输入务农人数" />
            </div>
            <div class="form-item">
              <label>劳动力数量：</label>
              <input v-model.number="formData.laborForceCount" type="number" min="0" placeholder="请输入劳动力数量" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label><span class="required">*</span>联系电话：</label>
              <input v-model="formData.familyPhone" placeholder="请输入联系电话" />
            </div>
            <div class="form-item">
              <label>紧急联系人：</label>
              <input v-model="formData.emergencyContact" placeholder="姓名及电话" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label>年收入(元)：</label>
              <input v-model.number="formData.annualIncome" type="number" step="0.01" placeholder="请输入年收入" />
            </div>
            <div class="form-item">
              <label>收入来源：</label>
              <select v-model="formData.incomeSource">
                <option value="">请选择</option>
                <option value="AGRICULTURE">农业</option>
                <option value="ANIMAL_HUSBANDRY">畜牧业</option>
                <option value="BUSINESS">经商</option>
                <option value="WORK">务工</option>
                <option value="GOVERNMENT_SUBSIDY">政府补贴</option>
                <option value="PENSION">养老金</option>
                <option value="OTHER">其他</option>
              </select>
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label>土地面积(亩)：</label>
              <input v-model.number="formData.landTotalArea" type="number" step="0.01" placeholder="请输入土地面积" />
            </div>
            <div class="form-item">
              <label>土地类型：</label>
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
          </div>
          <div class="form-row">
            <div class="form-item">
              <label><span class="required">*</span>贫困状态：</label>
              <select v-model="formData.povertyStatus">
                <option value="">请选择</option>
                <option value="NON_POOR">非贫困户</option>
                <option value="POVERTY_ALLEVIATION">脱贫户</option>
                <option value="POOR">监测户</option>
                <option value="LOW_INCOME">低收入户</option>
                <option value="RELAPSE">返贫户</option>
              </select>
            </div>
            <div class="form-item">
              <label>所属村庄：</label>
              <input v-model="formData.village" placeholder="请输入所属村庄" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label>合作社ID：</label>
              <input v-model.number="formData.cooperativeId" type="number" placeholder="请输入合作社ID" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item full">
              <label>备注信息：</label>
              <textarea v-model="formData.remark" rows="3" placeholder="请输入备注信息"></textarea>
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
import { ref, computed, onMounted, onUnmounted } from 'vue'
import { Plus, X, Users, UserCheck, Sprout, MapPin } from 'lucide-vue-next'
import { familyAPI } from '@/api/village-management/family'
import { useUserStore } from '@/store/user'

const userStore = useUserStore()

// 搜索表单
const searchForm = ref({
  familyName: '',
  familyPhone: '',
  povertyStatus: '',
  village: ''
})

// 统计数据
const statistics = ref({
  totalFamilies: 0,
  totalPopulation: 0,
  totalFarmers: 0,
  totalLandArea: 0
})

// 表格数据
const tableData = ref([])

// 分页
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(3)
const totalPages = computed(() => Math.ceil(total.value / pageSize.value))

// 对话框
const dialogVisible = ref(false)
const dialogMode = ref('add')
const dialogTitle = computed(() => dialogMode.value === 'add' ? '新增家庭信息' : '编辑家庭信息')

// 表单数据
const formData = ref({
  id: null,
  familyName: '',
  householderIdCard: '',
  familyAddress: '',
  householdType: null,
  familyPopulation: 0,
  farmingPopulation: 0,
  laborForceCount: null,
  familyPhone: '',
  emergencyContact: '',
  annualIncome: null,
  incomeSource: null,
  landTotalArea: null,
  landType: null,
  povertyStatus: null,
  cooperativeId: null,
  village: '',
  remark: ''
})

// 图表数据
const povertyDistributionData = ref([])
const incomeDistributionData = ref([])

// 图表相关常量
const pieChartWidth = ref(300)
const pieChartHeight = ref(200)
const barChartWidth = ref(400)
const barChartHeight = ref(200)
const hoveredSlice = ref(null)
const hoveredBar = ref(null)

// 加载完整数据（统计信息 + 图表数据）
const loadCompleteData = async () => {
  try {
    const response = await familyAPI.getFamilyCompleteOverview({
      villageId: userStore.user?.villageId
    })
    if (response && response.code === 200) {
      const data = response.data
      
      // 设置统计信息
      statistics.value = {
        totalFamilies: data.totalFamilies || 0,
        totalPopulation: data.totalPopulation || 0,
        totalFarmers: data.totalFarmers || 0,
        totalLandArea: data.totalLandArea || 0
      }
      
      // 设置图表数据
      povertyDistributionData.value = data.povertyDistribution || []
      incomeDistributionData.value = data.incomeSourceDistribution || []
      
      console.log('完整数据加载成功:', data)
    } else {
      console.error('获取完整数据失败:', response?.message)
      // 设置默认值
      setDefaultValues()
    }
  } catch (error) {
    console.error('获取完整数据失败:', error)
    // 设置默认值
    setDefaultValues()
  }
}

// 设置默认值
const setDefaultValues = () => {
  statistics.value = {
    totalFamilies: 0,
    totalPopulation: 0,
    totalFarmers: 0,
    totalLandArea: 0
  }
  povertyDistributionData.value = []
  incomeDistributionData.value = []
}

// 贫困状况分布数据
const povertyDistribution = computed(() => {
  // 贫困状态映射
  const statusMap = {
    'NON_POOR': { label: '非贫困户', color: '#4caf50' },
    'POVERTY_ALLEVIATION': { label: '脱贫户', color: '#ff9800' },
    'POOR': { label: '监测户', color: '#f44336' },
    'LOW_INCOME': { label: '低收入户', color: '#9c27b0' },
    'RELAPSE': { label: '返贫户', color: '#795548' }
  }
  
  // 使用后端数据
  const data = povertyDistributionData.value.map(item => {
    const status = statusMap[item.poverty_status] || { label: item.poverty_status, color: '#666' }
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

// 收入来源分布数据
const incomeDistribution = computed(() => {
  // 收入来源映射
  const sourceMap = {
    'AGRICULTURE': { label: '农业', color: '#4caf50' },
    'WORK': { label: '务工', color: '#2196f3' },
    'BUSINESS': { label: '经商', color: '#ff9800' },
    'ANIMAL_HUSBANDRY': { label: '畜牧业', color: '#9c27b0' },
    'GOVERNMENT_SUBSIDY': { label: '政府补贴', color: '#607d8b' },
    'PENSION': { label: '养老金', color: '#795548' },
    'OTHER': { label: '其他', color: '#666' }
  }
  
  // 使用后端数据
  const data = incomeDistributionData.value.map(item => {
    const source = sourceMap[item.income_source] || { label: item.income_source, color: '#666' }
    return {
      label: source.label,
      value: item.count || 0,
      color: source.color
    }
  })
  
  // 如果没有数据，返回空数组
  if (data.length === 0) {
    return []
  }
  
  const maxValue = Math.max(...data.map(item => item.value), 1) // 避免除零
  const barWidth = barChartWidth.value / data.length - 10
  
  return data.map((item, index) => ({
    ...item,
    x: index * (barWidth + 10) + 5,
    y: barChartHeight.value - 40 - (item.value / maxValue) * (barChartHeight.value - 60),
    width: barWidth,
    height: (item.value / maxValue) * (barChartHeight.value - 60)
  }))
})

// 工具方法
const maskIdCard = (idCard) => {
  if (!idCard) return '-'
  return idCard.replace(/(\d{6})\d{8}(\d{4})/, '$1********$2')
}

const formatMoney = (amount) => {
  if (!amount) return '-'
  return amount.toLocaleString()
}

const getHouseholdTypeText = (type) => {
  const map = {
    'AGRICULTURAL': '农业户口',
    'NON_AGRICULTURAL': '非农业户口'
  }
  return map[type] || '-'
}

const getIncomeSourceText = (source) => {
  const map = {
    'AGRICULTURE': '农业',
    'ANIMAL_HUSBANDRY': '畜牧业',
    'BUSINESS': '经商',
    'WORK': '务工',
    'GOVERNMENT_SUBSIDY': '政府补贴',
    'PENSION': '养老金',
    'OTHER': '其他'
  }
  return map[source] || '-'
}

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

const getPovertyText = (status) => {
  const map = {
    'NON_POOR': '非贫困户',
    'POVERTY_ALLEVIATION': '脱贫户',
    'POOR': '监测户',
    'LOW_INCOME': '低收入户',
    'RELAPSE': '返贫户'
  }
  return map[status] || '-'
}

const getPovertyClass = (status) => {
  const map = {
    'NON_POOR': 'status-normal',
    'POVERTY_ALLEVIATION': 'status-success',
    'POOR': 'status-warning',
    'LOW_INCOME': 'status-info',
    'RELAPSE': 'status-danger'
  }
  return map[status] || 'status-normal'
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
      familyName: searchForm.value.familyName,
      familyPhone: searchForm.value.familyPhone,
      povertyStatus: searchForm.value.povertyStatus,
      village: searchForm.value.village,
      villageId: userStore.user?.villageId // 添加 villageId 参数
    }
    const response = await familyAPI.getFamilies(params)
    if (response.code === 200) {
      tableData.value = response.data.records || response.data
      total.value = response.data.total || response.data.length
      // 重新加载完整数据
      await loadCompleteData()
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
    familyName: '',
    familyPhone: '',
    povertyStatus: '',
    village: ''
  }
  currentPage.value = 1 // 重置页码
  await handleSearch(false) // 重新加载数据，不重置页码
}

const openAddDialog = () => {
  dialogMode.value = 'add'
  formData.value = {
    id: null,
    familyName: '',
    householderIdCard: '',
    familyAddress: '',
    householdType: null,
    familyPopulation: 0,
    farmingPopulation: 0,
    laborForceCount: null,
    familyPhone: '',
    emergencyContact: '',
    annualIncome: null,
    incomeSource: null,
    landTotalArea: null,
    landType: null,
    povertyStatus: null,
    cooperativeId: null,
    village: '',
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
  if (confirm(`确定要删除家庭"${item.familyName}"的信息吗？`)) {
    try {
      loading.value = true
      const response = await familyAPI.deleteFamily(item.id)
      if (response.code === 200) {
        alert('删除成功')
        await handleSearch(false) // 重新加载数据，不重置页码
        await loadCompleteData() // 重新加载完整数据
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
  if (!formData.value.familyName) {
    alert('请输入户主姓名')
    return
  }
  if (!formData.value.householderIdCard) {
    alert('请输入身份证号')
    return
  }
  if (!formData.value.familyAddress) {
    alert('请输入详细住址')
    return
  }
  if (!formData.value.householdType) {
    alert('请选择户籍性质')
    return
  }
  if (!formData.value.familyPopulation || formData.value.familyPopulation < 1) {
    alert('请输入有效的家庭人口数')
    return
  }
  if (!formData.value.farmingPopulation || formData.value.farmingPopulation < 0) {
    alert('请输入有效的务农人数')
    return
  }
  if (!formData.value.familyPhone) {
    alert('请输入联系电话')
    return
  }
  if (!formData.value.povertyStatus) {
    alert('请选择贫困状态')
    return
  }

  try {
    loading.value = true
    
    // 新增时自动设置 villageId
    if (dialogMode.value === 'add') {
      formData.value.villageId = userStore.user?.villageId
    }
    
    // 处理空字符串，转换为null
    const submitData = { ...formData.value }
    if (submitData.landType === '') {
      submitData.landType = null
    }
    if (submitData.incomeSource === '') {
      submitData.incomeSource = null
    }
    if (submitData.householdType === '') {
      submitData.householdType = null
    }
    if (submitData.povertyStatus === '') {
      submitData.povertyStatus = null
    }
    
    let response
    if (dialogMode.value === 'add') {
      // 新增
      response = await familyAPI.createFamily(submitData)
    } else {
      // 编辑
      response = await familyAPI.updateFamily(submitData.id, submitData)
    }
    
    if (response.code === 200) {
      alert(dialogMode.value === 'add' ? '新增成功' : '更新成功')
      await handleSearch(false) // 重新加载数据，不重置页码
      await loadCompleteData() // 重新加载完整数据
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
    await handleSearch() // 重新加载数据
  }
}

const nextPage = async () => {
  if (currentPage.value < totalPages.value) {
    currentPage.value++
    await handleSearch() // 重新加载数据
  }
}

// 初始化
const loading = ref(false)

// 组件挂载
onMounted(async () => {
  await loadCompleteData() // 加载完整数据
  await handleSearch(false) // 再加载表格数据，不重置页码
})

// 组件卸载时的清理
onUnmounted(() => {
  // 清理响应式数据，避免内存泄漏
  povertyDistributionData.value = []
  incomeDistributionData.value = []
  tableData.value = []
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

.unit {
  font-size: 14px;
  color: #666;
  margin-left: 4px;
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
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.chart-header h3 {
  margin: 0;
  font-size: 16px;
  color: #333;
}

.chart-legend {
  display: flex;
  gap: 15px;
}

.legend-item {
  display: flex;
  align-items: center;
  gap: 5px;
  font-size: 12px;
  color: #666;
}

.legend-color {
  width: 12px;
  height: 12px;
  border-radius: 2px;
}

.chart-content {
  display: flex;
  justify-content: center;
  align-items: center;
}

.pie-chart, .bar-chart {
  border: 1px solid #eee;
}

.pie-slice {
  cursor: pointer;
}

.pie-text {
  font-size: 12px;
  font-weight: bold;
}

.bar {
  cursor: pointer;
}

.bar-label {
  font-size: 10px;
  fill: #666;
}

.bar-value {
  font-size: 12px;
  font-weight: bold;
  fill: #333;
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
  padding: 12px 8px;
  text-align: left;
  font-weight: 600;
  color: #333;
  border-bottom: 1px solid #dee2e6;
  font-size: 12px;
}

.data-table td {
  padding: 12px 8px;
  border-bottom: 1px solid #dee2e6;
  font-size: 12px;
}

.text-left {
  text-align: left;
}

.action-cell {
  white-space: nowrap;
}

.btn-link {
  background: none;
  border: none;
  color: #1976d2;
  cursor: pointer;
  padding: 4px 8px;
  margin-right: 8px;
  font-size: 12px;
}

.btn-link:hover {
  text-decoration: underline;
}

.btn-link.danger {
  color: #f44336;
}

.status-normal {
  color: #4caf50;
  font-weight: 500;
}

.status-success {
  color: #ff9800;
  font-weight: 500;
}

.status-warning {
  color: #f44336;
  font-weight: 500;
}

.status-info {
  color: #9c27b0;
  font-weight: 500;
}

.status-danger {
  color: #795548;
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
  max-width: 800px;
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
    font-size: 10px;
  }
  
  .data-table th,
  .data-table td {
    padding: 8px 4px;
  }
}
</style>