<template>
<div class="management-container">
  <div class="page-header">
    <h2 class="page-title">孤寡老人管理</h2>
    <div class="header-actions">
      <button @click="openAddDialog" class="btn-primary">
        <UserPlus :size="16" />
        新增老人
      </button>
    </div>
  </div>

  <div class="stats-grid">
    <div class="stat-card">
      <div class="stat-icon" style="background: #e3f2fd;">
        <Users :size="24" style="color: #2c5282;" />
      </div>
      <div class="stat-content">
        <div class="stat-value">{{ statistics.totalCount ?? 0 }}</div>
        <div class="stat-label">孤寡老人总数</div>
      </div>
    </div>
    <div class="stat-card">
      <div class="stat-icon" style="background: #f3e5f5;">
        <AlertTriangle :size="24" style="color: #7b1fa2;" />
      </div>
      <div class="stat-content">
        <div class="stat-value">{{ statistics.criticalCount ?? 0 }}</div>
        <div class="stat-label">重点关注</div>
      </div>
    </div>
    <div class="stat-card">
      <div class="stat-icon" style="background: #e8f5e9;">
        <Heart :size="24" style="color: #388e3c;" />
      </div>
      <div class="stat-content">
        <div class="stat-value">{{ statistics.medicalCount ?? 0 }}</div>
        <div class="stat-label">慢性病人数</div>
      </div>
    </div>
    <div class="stat-card">
      <div class="stat-icon" style="background: #fff3e0;">
        <Handshake :size="24" style="color: #f57c00;" />
      </div>
      <div class="stat-content">
        <div class="stat-value">{{ statistics.supportCount ?? 0 }}</div>
        <div class="stat-label">结对帮扶</div>
      </div>
    </div>
  </div>

  <div class="charts-grid">
    <div class="chart-card">
      <h3 class="chart-title">年龄分布</h3>
      <div class="pie-chart-container">
        <svg viewBox="0 0 200 200" class="pie-chart">
          <g v-for="(slice, index) in agePieSlices" :key="index">
            <path
              :d="slice.path"
              :fill="slice.color"
              :class="{ 'pie-slice': true, 'pie-slice-hover': hoveredAgeSlice === index }"
              @mouseenter="hoveredAgeSlice = index"
              @mouseleave="hoveredAgeSlice = null"
            />
          </g>
        </svg>
        <div class="pie-legend">
          <div v-for="(item, index) in ageDistribution" :key="index" class="legend-item">
            <span class="legend-color" :style="{ background: item.color }"></span>
            <span class="legend-label">{{ item.label }}</span>
            <span class="legend-value">{{ item.value }} ({{ item.percentage }}%)</span>
          </div>
        </div>
      </div>
    </div>

    <div class="chart-card">
      <h3 class="chart-title">生活自理能力分布</h3>
      <div class="bar-chart-container">
        <svg viewBox="0 0 400 250" class="bar-chart">
          <g v-for="(bar, index) in selfCareBars" :key="index">
            <rect
              :x="bar.x"
              :y="bar.y"
              :width="bar.width"
              :height="bar.height"
              :fill="bar.color"
              :class="{ 'bar': true, 'bar-hover': hoveredSelfCareBar === index }"
              @mouseenter="hoveredSelfCareBar = index"
              @mouseleave="hoveredSelfCareBar = null"
            />
            <text :x="bar.x + bar.width / 2" :y="bar.y - 5" text-anchor="middle" class="bar-value">
              {{ bar.value }}
            </text>
            <text :x="bar.x + bar.width / 2" :y="220" text-anchor="middle" class="bar-label">
              {{ bar.label }}
            </text>
          </g>
          <line x1="30" y1="200" x2="370" y2="200" stroke="#e0e0e0" stroke-width="1" />
        </svg>
      </div>
    </div>
  </div>

  <div class="search-bar">
    <div class="search-item">
      <label>姓名：</label>
      <input v-model="searchForm.name" placeholder="请输入姓名" />
    </div>
    <div class="search-item">
      <label>住址：</label>
      <input v-model="searchForm.address" placeholder="请输入住址" />
    </div>
    <div class="search-item">
      <label>年龄段：</label>
      <select v-model="searchForm.ageGroup">
        <option value="">全部</option>
        <option value="60-70">60-70岁</option>
        <option value="71-80">71-80岁</option>
        <option value="81-90">81-90岁</option>
        <option value="90以上">90岁以上</option>
      </select>
    </div>
    <div class="search-item">
      <label>自理能力：</label>
      <select v-model="searchForm.selfCare">
        <option value="">全部</option>
        <option value="完全自理">完全自理</option>
        <option value="部分自理">部分自理</option>
        <option value="完全不能自理">完全不能自理</option>
      </select>
    </div>
    <div class="search-item">
      <label>关注等级：</label>
      <select v-model="searchForm.attentionLevel">
        <option value="">全部</option>
        <option value="高">高关注</option>
        <option value="中">中关注</option>
        <option value="低">低关注</option>
      </select>
    </div>
    <button @click="handleSearch" class="btn-search">查询</button>
    <button @click="handleReset" class="btn-reset">重置</button>
  </div>

  <div class="table-container">
    <table class="data-table">
      <thead>
        <tr>
          <th>序号</th>
          <th>姓名</th>
          <th>年龄</th>
          <th>性别</th>
          <th>住址</th>
          <th>联系电话</th>
          <th>自理能力</th>
          <th>健康状况</th>
          <th>关注等级</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-if="loading">
          <td colspan="10" class="loading-cell">
            <div class="loading-spinner">加载中...</div>
          </td>
        </tr>
        <tr v-else-if="tableData.length === 0">
          <td colspan="10" class="empty-cell">
            <div class="empty-state">
              <p>没有找到相关数据</p>
              <p v-if="!loading">请尝试调整搜索条件或联系管理员</p>
            </div>
          </td>
        </tr>
        <tr v-else v-for="(item, index) in tableData" :key="item.id">
          <td>{{ (currentPage - 1) * pageSize + index + 1 }}</td>
          <td>{{ item.name }}</td>
          <td>{{ item.age }}</td>
          <td>{{ item.gender }}</td>
          <td>{{ item.address }}</td>
          <td>{{ item.phone || '无' }}</td>
          <td>{{ item.selfCare }}</td>
          <td>{{ item.healthStatus }}</td>
          <td>
            <span :class="getAttentionLevelClass(item.attentionLevel)">
              {{ getAttentionLevelText(item.attentionLevel) }}
            </span>
          </td>
          <td class="action-cell">
            <button @click="handleView(item)" class="btn-link">查看</button>
            <button @click="handleEdit(item)" class="btn-link">编辑</button>
            <button @click="handleDelete(item)" class="btn-link danger">删除</button>
          </td>
        </tr>
      </tbody>
    </table>
  </div>

  <div class="pagination">
    <span>共 {{ total }} 条记录</span>
    <div class="pagination-controls">
      <button @click="prevPage" :disabled="currentPage === 1">上一页</button>
      <span>第 {{ currentPage }} / {{ totalPages }} 页</span>
      <button @click="nextPage" :disabled="currentPage === totalPages">下一页</button>
    </div>
  </div>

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
            <label><span class="required">*</span>姓名：</label>
            <input v-model="formData.name" placeholder="请输入姓名" />
          </div>
          <div class="form-item">
            <label><span class="required">*</span>性别：</label>
            <select v-model="formData.gender">
              <option value="男">男</option>
              <option value="女">女</option>
            </select>
          </div>
        </div>
        <div class="form-row">
          <div class="form-item">
            <label><span class="required">*</span>出生日期：</label>
            <input v-model="formData.birthdate" type="date" />
          </div>
          <div class="form-item">
            <label>身份证号：</label>
            <input v-model="formData.idNumber" placeholder="请输入身份证号" />
          </div>
        </div>
        <div class="form-row">
          <div class="form-item">
            <label><span class="required">*</span>户籍地址：</label>
            <input v-model="formData.registeredAddress" placeholder="请输入户籍地址" />
          </div>
          <div class="form-item">
            <label><span class="required">*</span>现居地址：</label>
            <input v-model="formData.address" placeholder="请输入现居地址" />
          </div>
        </div>
        <div class="form-row">
          <div class="form-item">
            <label>联系电话：</label>
            <input v-model="formData.phone" placeholder="请输入联系电话" />
          </div>
          <div class="form-item">
            <label><span class="required">*</span>自理能力：</label>
            <select v-model="formData.selfCare">
              <option value="完全自理">完全自理</option>
              <option value="部分自理">部分自理</option>
              <option value="完全不能自理">完全不能自理</option>
            </select>
          </div>
        </div>
        <div class="form-row">
          <div class="form-item">
            <label><span class="required">*</span>健康状况：</label>
            <select v-model="formData.healthStatus">
              <option value="良好">良好</option>
              <option value="一般">一般</option>
              <option value="较差">较差</option>
              <option value="重病">重病</option>
            </select>
          </div>
          <div class="form-item">
            <label><span class="required">*</span>关注等级：</label>
            <select v-model="formData.attentionLevel">
              <option value="高">高关注</option>
              <option value="中">中关注</option>
              <option value="低">低关注</option>
            </select>
          </div>
        </div>
        <div class="form-row">
          <div class="form-item">
            <label>慢性病情况：</label>
            <input v-model="formData.chronicDiseases" placeholder="请输入慢性病情况" />
          </div>
          <div class="form-item">
            <label>药物服用情况：</label>
            <input v-model="formData.medications" placeholder="请输入药物服用情况" />
          </div>
        </div>
        <div class="form-row">
          <div class="form-item">
            <label>医保类型：</label>
            <select v-model="formData.medicalInsurance">
              <option value="城镇职工医保">城镇职工医保</option>
              <option value="城镇居民医保">城镇居民医保</option>
              <option value="新农合">新农合</option>
              <option value="无">无</option>
            </select>
          </div>
          <div class="form-item">
            <label>医保卡号：</label>
            <input v-model="formData.medicalInsuranceNumber" placeholder="请输入医保卡号" />
          </div>
        </div>
        <div class="form-row">
          <div class="form-item">
            <label>紧急联系人：</label>
            <input v-model="formData.emergencyContact" placeholder="请输入紧急联系人" />
          </div>
          <div class="form-item">
            <label>紧急联系电话：</label>
            <input v-model="formData.emergencyPhone" placeholder="请输入紧急联系电话" />
          </div>
        </div>
        <div class="form-row">
          <div class="form-item">
            <label>关注原因：</label>
            <input v-model="formData.attentionReason" placeholder="请输入关注原因" />
          </div>
          <div class="form-item">
            <label>帮扶责任人：</label>
            <input v-model="formData.supportPerson" placeholder="请输入帮扶责任人" />
          </div>
        </div>
        <div class="form-row">
          <div class="form-item">
            <label>责任人电话：</label>
            <input v-model="formData.supportPersonPhone" placeholder="请输入责任人电话" />
          </div>
          <div class="form-item">
            <label>补贴类型：</label>
            <select v-model="formData.subsidyType">
              <option value="">无</option>
              <option value="低保">低保</option>
              <option value="五保">五保</option>
              <option value="养老金">养老金</option>
              <option value="高龄补贴">高龄补贴</option>
              <option value="其他">其他</option>
            </select>
          </div>
        </div>
        <div class="form-row">
          <div class="form-item">
            <label>补贴金额（元/月）：</label>
            <input v-model.number="formData.subsidyAmount" type="number" min="0" />
          </div>
          <div class="form-item">
            <label>备注说明：</label>
            <textarea v-model="formData.remarks" rows="3" placeholder="请输入备注说明"></textarea>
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
import { Users, UserPlus, AlertTriangle, Heart, Handshake, X } from 'lucide-vue-next'
import { specialOldAPI } from '@/api/village-management/specialOld'
import { useUserStore } from '@/store/user'

const userStore = useUserStore()

// 统计数据
const statistics = ref({
  totalCount: 0,
  criticalCount: 0,
  medicalCount: 0,
  supportCount: 0
})

// 年龄分布数据
const ageDistribution = ref([
  { label: '60-70岁', value: 0, percentage: 0, color: '#3498db' },
  { label: '71-80岁', value: 0, percentage: 0, color: '#2ecc71' },
  { label: '81-90岁', value: 0, percentage: 0, color: '#f39c12' },
  { label: '90岁以上', value: 0, percentage: 0, color: '#e74c3c' }
])

const agePieSlices = computed(() => {
  const total = statistics.value.totalCount || 1
  let currentAngle = -90
  return ageDistribution.value.map(item => {
    const percentage = (item.value || 0) / total
    const angle = percentage * 360
    const startAngle = currentAngle
    const endAngle = currentAngle + angle
    const startRad = (startAngle * Math.PI) / 180
    const endRad = (endAngle * Math.PI) / 180
    const x1 = 100 + 80 * Math.cos(startRad)
    const y1 = 100 + 80 * Math.sin(startRad)
    const x2 = 100 + 80 * Math.cos(endRad)
    const y2 = 100 + 80 * Math.sin(endRad)
    const largeArc = angle > 180 ? 1 : 0
    const path = `M 100 100 L ${x1} ${y1} A 80 80 0 ${largeArc} 1 ${x2} ${y2} Z`
    currentAngle = endAngle
    return { path, color: item.color }
  })
})

const hoveredAgeSlice = ref(null)

// 自理能力分布数据
const selfCareDistribution = ref([
  { label: '完全自理', value: 0, color: '#2ecc71' },
  { label: '部分自理', value: 0, color: '#f39c12' },
  { label: '完全不能自理', value: 0, color: '#e74c3c' }
])

const selfCareBars = computed(() => {
  const data = selfCareDistribution.value
  if (data.length === 0) return []
  const maxValue = Math.max(...data.map(d => d.value), 1)
  
  // 图表区域设置
  const chartWidth = 340  // SVG宽度400，左右各留30px边距
  const chartHeight = 150
  const chartStartX = 30
  const chartStartY = 50
  
  // 计算柱子宽度和间距，使三个柱子均匀分布
  const barCount = data.length
  const totalSpacing = 100  // 总间距
  const availableWidth = chartWidth - totalSpacing
  const barWidth = Math.floor(availableWidth / barCount)
  const spacing = Math.floor(totalSpacing / (barCount + 1))
  
  const colors = ['#2ecc71', '#f39c12', '#e74c3c']
  
  return data.map((item, index) => {
    const height = (item.value / maxValue) * chartHeight
    const x = chartStartX + spacing + index * (barWidth + spacing)
    const y = chartStartY + chartHeight - height
    
    return {
      x,
      y,
      width: barWidth,
      height: Math.max(height, 2), // 最小高度2px，确保可见
      value: item.value,
      label: item.label,
      color: colors[index % colors.length]
    }
  })
})

const hoveredSelfCareBar = ref(null)

// 搜索表单
const searchForm = ref({
  name: '',
  address: '',
  ageGroup: '',
  selfCare: '',
  attentionLevel: ''
})

// 表格数据
const loading = ref(false)
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(10)
const tableData = ref([])

// 模态框相关
const dialogVisible = ref(false)
const dialogMode = ref('add')
const dialogTitle = computed(() => dialogMode.value === 'add' ? '新增老人' : (dialogMode.value === 'edit' ? '编辑老人' : '查看老人'))

const formData = ref({
  id: null,
  name: '',
  gender: '男',
  birthdate: '',
  idNumber: '',
  registeredAddress: '',
  address: '',
  phone: '',
  selfCare: '完全自理',
  healthStatus: '良好',
  chronicDiseases: '',
  medications: '',
  medicalInsurance: '新农合',
  medicalInsuranceNumber: '',
  emergencyContact: '',
  emergencyPhone: '',
  attentionLevel: '低',
  attentionReason: '',
  supportPerson: '',
  supportPersonPhone: '',
  subsidyType: '',
  subsidyAmount: 0,
  remarks: ''
})

// 计算属性
const totalPages = computed(() => Math.ceil(total.value / pageSize.value) || 1)

// 方法
const handleSearch = () => {
  currentPage.value = 1
  loadElderly()
}

const handleReset = () => {
  searchForm.value = { name: '', address: '', ageGroup: '', selfCare: '', attentionLevel: '' }
  currentPage.value = 1
  loadElderly()
}

const openAddDialog = () => {
  dialogMode.value = 'add'
  formData.value = {
    id: null,
    name: '',
    gender: '男',
    birthdate: '',
    idNumber: '',
    registeredAddress: '',
    address: '',
    phone: '',
    selfCare: '完全自理',
    healthStatus: '良好',
    chronicDiseases: '',
    medications: '',
    medicalInsurance: '新农合',
    medicalInsuranceNumber: '',
    emergencyContact: '',
    emergencyPhone: '',
    attentionLevel: '低',
    attentionReason: '',
    supportPerson: '',
    supportPersonPhone: '',
    subsidyType: '',
    subsidyAmount: 0,
    remarks: ''
  }
  dialogVisible.value = true
}

const handleView = (item) => {
  dialogMode.value = 'view'
  formData.value = { ...item }
  dialogVisible.value = true
}

const closeDialog = () => {
  dialogVisible.value = false
}

const prevPage = () => {
  if (currentPage.value > 1) {
    currentPage.value--
    loadElderly()
  }
}

const nextPage = () => {
  if (currentPage.value < totalPages.value) {
    currentPage.value++
    loadElderly()
  }
}

const getAttentionLevelText = (level) => {
  switch (level) {
    case '高': return '高关注'
    case '中': return '中关注'
    case '低': return '低关注'
    default: return '未知'
  }
}

const getAttentionLevelClass = (level) => {
  const map = {
    '高': 'status-inactive',
    '中': 'status-away',
    '低': 'status-active'
  }
  return map[level] || 'status-active'
}

// 加载统计数据
const loadStatistics = async () => {
  try {
    const response = await specialOldAPI.getElderlyStatistics({
      villageId: userStore.user?.villageId
    })
    if (response.code === 200) {
      statistics.value = {
        totalCount: response.data?.totalCount ?? 0,
        criticalCount: response.data?.criticalCount ?? 0,
        medicalCount: response.data?.medicalCount ?? 0,
        supportCount: response.data?.supportCount ?? 0
      }
    }
  } catch (error) {
    console.error('加载统计数据失败:', error)
    // 发生错误时重置为0
    statistics.value = {
      totalCount: 0,
      criticalCount: 0,
      medicalCount: 0,
      supportCount: 0
    }
  }
}

// 加载年龄分布数据
const loadAgeDistribution = async () => {
  try {
    const response = await specialOldAPI.getAgeDistribution({
      villageId: userStore.user?.villageId
    })
    if (response.code === 200) {
      // 将API返回的数据映射到前端数据结构
      const apiData = response.data
      const mappedData = ageDistribution.value.map(item => {
        const apiItem = apiData.find(d => d.label === item.label)
        if (apiItem) {
          return {
            ...item,
            value: apiItem.value || 0,
            percentage: apiItem.percentage || 0
          }
        }
        return item
      })
      ageDistribution.value = mappedData
    }
  } catch (error) {
    console.error('加载年龄分布数据失败:', error)
  }
}

// 加载自理能力分布数据
const loadSelfCareDistribution = async () => {
  try {
    const response = await specialOldAPI.getSelfCareDistribution({
      villageId: userStore.user?.villageId
    })
    if (response.code === 200) {
      // 将API返回的数据映射到前端数据结构
      const apiData = response.data
      const mappedData = selfCareDistribution.value.map(item => {
        const apiItem = apiData.find(d => d.label === item.label)
        if (apiItem) {
          return {
            ...item,
            value: apiItem.value || 0
          }
        }
        return item
      })
      selfCareDistribution.value = mappedData
    }
  } catch (error) {
    console.error('加载自理能力分布数据失败:', error)
  }
}

// 编辑老人
const handleEdit = async (item) => {
  dialogMode.value = 'edit'
  formData.value = { ...item }
  dialogVisible.value = true
}

// 删除老人
const handleDelete = async (item) => {
  if (confirm('确定要删除这位老人吗？')) {
    try {
      const response = await specialOldAPI.deleteElderly(item.id)
      if (response.code === 200) {
        loadElderly()
        loadStatistics()
        alert('删除成功')
      } else {
        alert('删除失败: ' + response.message)
      }
    } catch (error) {
      console.error('删除老人失败:', error)
      alert('删除失败')
    }
  }
}

// 提交表单
const handleSubmit = async () => {
  if (!formData.value.name || !formData.value.gender || !formData.value.birthdate) {
    alert('姓名、性别、出生日期为必填')
    return
  }
  
  try {
    // 新增时自动设置 villageId
    if (dialogMode.value === 'add') {
      formData.value.villageId = userStore.user?.villageId;
    }
    
    if (dialogMode.value === 'add') {
      const response = await specialOldAPI.createElderly(formData.value)
      if (response.code === 200) {
        closeDialog()
        loadElderly()
        loadStatistics()
        alert('新增成功')
      } else {
        alert('新增失败: ' + response.message)
      }
    } else if (dialogMode.value === 'edit') {
      const response = await specialOldAPI.updateElderly(formData.value.id, formData.value)
      if (response.code === 200) {
        closeDialog()
        loadElderly()
        loadStatistics()
        alert('编辑成功')
      } else {
        alert('编辑失败: ' + response.message)
      }
    }
  } catch (error) {
    console.error('操作失败:', error)
    alert('操作失败')
  }
}

const loadElderly = async () => {
  try {
    loading.value = true
    
    // 构建查询参数
    const params = {
      page: currentPage.value,
      pageSize: pageSize.value,
      ...searchForm.value,
      villageId: userStore.user?.villageId // 添加 villageId 参数
    }
    
    // 调用API获取老人列表
    const response = await specialOldAPI.getElderlyList(params)
    
    if (response.code === 200) {
      tableData.value = response.data.list || []
      total.value = response.data.total || 0
    } else {
      console.error('获取老人列表失败:', response.message)
      // 使用模拟数据作为fallback
      const mockData = [
        {
          id: 1,
          name: '王大爷',
          gender: '男',
          age: 78,
          address: '幸福村东区5号',
          phone: '13812345678',
          selfCare: '完全自理',
          healthStatus: '良好',
          attentionLevel: '低'
        },
        {
          id: 2,
          name: '张奶奶',
          gender: '女',
          age: 85,
          address: '幸福村西区8号',
          phone: '13723456789',
          selfCare: '部分自理',
          healthStatus: '一般',
          attentionLevel: '中'
        },
        {
          id: 3,
          name: '李大爷',
          gender: '男',
          age: 92,
          address: '幸福村南区3号',
          phone: '',
          selfCare: '完全不能自理',
          healthStatus: '较差',
          attentionLevel: '高'
        }
      ]
      
      // 应用搜索过滤
      let filteredData = mockData
      if (searchForm.value.name) {
        filteredData = filteredData.filter(item => item.name.includes(searchForm.value.name))
      }
      if (searchForm.value.address) {
        filteredData = filteredData.filter(item => item.address.includes(searchForm.value.address))
      }
      if (searchForm.value.attentionLevel) {
        filteredData = filteredData.filter(item => item.attentionLevel === searchForm.value.attentionLevel)
      }
      
      tableData.value = filteredData
      total.value = filteredData.length
    }
  } catch (error) {
    console.error('加载老人数据失败:', error)
    // 使用模拟数据作为fallback
    const mockData = [
      {
        id: 1,
        name: '王大爷',
        gender: '男',
        age: 78,
        address: '幸福村东区5号',
        phone: '13812345678',
        selfCare: '完全自理',
        healthStatus: '良好',
        attentionLevel: '低'
      },
      {
        id: 2,
        name: '张奶奶',
        gender: '女',
        age: 85,
        address: '幸福村西区8号',
        phone: '13723456789',
        selfCare: '部分自理',
        healthStatus: '一般',
        attentionLevel: '中'
      },
      {
        id: 3,
        name: '李大爷',
        gender: '男',
        age: 92,
        address: '幸福村南区3号',
        phone: '',
        selfCare: '完全不能自理',
        healthStatus: '较差',
        attentionLevel: '高'
      }
    ]
    
    // 应用搜索过滤
    let filteredData = mockData
    if (searchForm.value.name) {
      filteredData = filteredData.filter(item => item.name.includes(searchForm.value.name))
    }
    if (searchForm.value.address) {
      filteredData = filteredData.filter(item => item.address.includes(searchForm.value.address))
    }
    if (searchForm.value.attentionLevel) {
      filteredData = filteredData.filter(item => item.attentionLevel === searchForm.value.attentionLevel)
    }
    
    tableData.value = filteredData
    total.value = filteredData.length
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadElderly()
  loadStatistics()
  loadAgeDistribution()
  loadSelfCareDistribution()
})
</script>

<style scoped>
/* 管理容器 */
.management-container {
  padding: 20px;
  background-color: #f5f7fa;
  min-height: 100vh;
}

/* 页面头部 */
.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
  background: white;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.page-title {
  font-size: 24px;
  font-weight: 600;
  color: #1a202c;
  margin: 0;
}

.header-actions {
  display: flex;
  gap: 12px;
}

.btn-primary {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 10px 16px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  border: none;
  border-radius: 6px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease;
}

.btn-primary:hover {
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(102, 126, 234, 0.4);
}

/* 统计网格 */
.stats-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 20px;
  margin-bottom: 24px;
}

.stat-card {
  background: white;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.05);
  border: 1px solid #e2e8f0;
  transition: all 0.2s ease;
}

.stat-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 25px rgba(0, 0, 0, 0.1);
}

.stat-icon {
  width: 48px;
  height: 48px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 16px;
}

.stat-content {
  display: flex;
  flex-direction: column;
}

.stat-value {
  font-size: 32px;
  font-weight: 700;
  color: #1a202c;
  line-height: 1;
  margin-bottom: 4px;
}

.stat-label {
  font-size: 14px;
  color: #718096;
  font-weight: 500;
}

/* 图表网格 */
.charts-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(400px, 1fr));
  gap: 24px;
  margin-bottom: 24px;
}

.chart-card {
  background: white;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.05);
  border: 1px solid #e2e8f0;
}

.chart-title {
  font-size: 18px;
  font-weight: 600;
  color: #1a202c;
  margin: 0 0 20px 0;
  text-align: center;
}

/* 饼图容器 */
.pie-chart-container {
  display: flex;
  align-items: center;
  gap: 20px;
}

.pie-chart {
  width: 200px;
  height: 200px;
  flex-shrink: 0;
}

.pie-slice {
  cursor: pointer;
  transition: all 0.2s ease;
}

.pie-slice:hover {
  opacity: 0.8;
  transform: scale(1.02);
}

.pie-legend {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.legend-item {
  display: flex;
  align-items: center;
  gap: 12px;
}

.legend-color {
  width: 16px;
  height: 16px;
  border-radius: 4px;
  flex-shrink: 0;
}

.legend-label {
  flex: 1;
  font-size: 14px;
  color: #4a5568;
  font-weight: 500;
}

.legend-value {
  font-size: 14px;
  color: #718096;
  font-weight: 600;
}

/* 柱状图容器 */
.bar-chart-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 250px;
}

.bar-chart {
  width: 100%;
  height: 100%;
}

.bar {
  cursor: pointer;
  transition: all 0.2s ease;
}

.bar:hover {
  opacity: 0.8;
}

.bar-value {
  font-size: 12px;
  font-weight: 600;
  fill: #4a5568;
}

.bar-label {
  font-size: 12px;
  fill: #718096;
}

/* 搜索栏 */
.search-bar {
  background: white;
  border-radius: 12px;
  padding: 20px;
  margin-bottom: 24px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.05);
  border: 1px solid #e2e8f0;
  display: flex;
  flex-wrap: wrap;
  gap: 16px;
  align-items: center;
}

.search-item {
  display: flex;
  align-items: center;
  gap: 8px;
}

.search-item label {
  font-size: 14px;
  color: #4a5568;
  font-weight: 500;
  white-space: nowrap;
}

.search-item input,
.search-item select {
  padding: 8px 12px;
  border: 1px solid #e2e8f0;
  border-radius: 6px;
  font-size: 14px;
  color: #4a5568;
  background: white;
  transition: all 0.2s ease;
}

.search-item input:focus,
.search-item select:focus {
  outline: none;
  border-color: #667eea;
  box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
}

.btn-search {
  padding: 8px 16px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  border: none;
  border-radius: 6px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease;
}

.btn-search:hover {
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(102, 126, 234, 0.4);
}

.btn-reset {
  padding: 8px 16px;
  background: white;
  color: #718096;
  border: 1px solid #e2e8f0;
  border-radius: 6px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease;
}

.btn-reset:hover {
  background: #f7fafc;
  border-color: #cbd5e0;
}

/* 表格容器 */
.table-container {
  background: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.05);
  border: 1px solid #e2e8f0;
  margin-bottom: 24px;
}

.data-table {
  width: 100%;
  border-collapse: collapse;
}

.data-table th {
  background: #f7fafc;
  padding: 16px 20px;
  text-align: left;
  font-size: 14px;
  font-weight: 600;
  color: #4a5568;
  border-bottom: 1px solid #e2e8f0;
}

.data-table td {
  padding: 16px 20px;
  font-size: 14px;
  color: #4a5568;
  border-bottom: 1px solid #f1f5f9;
}

.data-table tr:hover {
  background: #f7fafc;
}

.loading-cell,
.empty-cell {
  text-align: center;
  padding: 40px 20px;
}

.loading-spinner {
  color: #718096;
  font-size: 16px;
}

.empty-state {
  color: #718096;
}

.empty-state p {
  margin: 8px 0;
}

.action-cell {
  display: flex;
  gap: 8px;
}

.btn-link {
  padding: 6px 12px;
  background: none;
  border: none;
  color: #667eea;
  font-size: 14px;
  cursor: pointer;
  border-radius: 4px;
  transition: all 0.2s ease;
}

.btn-link:hover {
  background: #f7fafc;
  color: #5a67d8;
}

.btn-link.danger {
  color: #e53e3e;
}

.btn-link.danger:hover {
  background: #fed7d7;
  color: #c53030;
}

/* 分页 */
.pagination {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: white;
  padding: 16px 20px;
  border-radius: 12px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.05);
  border: 1px solid #e2e8f0;
}

.pagination span {
  font-size: 14px;
  color: #718096;
}

.pagination-controls {
  display: flex;
  align-items: center;
  gap: 12px;
}

.pagination-controls button {
  padding: 8px 16px;
  background: white;
  border: 1px solid #e2e8f0;
  border-radius: 6px;
  color: #4a5568;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s ease;
}

.pagination-controls button:hover:not(:disabled) {
  background: #f7fafc;
  border-color: #cbd5e0;
}

.pagination-controls button:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

/* 模态框 */
.dialog-overlay {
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
  padding: 20px;
}

.dialog-content {
  background: white;
  border-radius: 12px;
  width: 100%;
  max-width: 600px;
  max-height: 90vh;
  overflow-y: auto;
  box-shadow: 0 20px 25px rgba(0, 0, 0, 0.1);
}

.dialog-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px 24px;
  border-bottom: 1px solid #e2e8f0;
}

.dialog-header h3 {
  margin: 0;
  font-size: 18px;
  font-weight: 600;
  color: #1a202c;
}

.btn-close {
  background: none;
  border: none;
  color: #718096;
  cursor: pointer;
  padding: 4px;
  border-radius: 4px;
  transition: all 0.2s ease;
}

.btn-close:hover {
  background: #f7fafc;
  color: #4a5568;
}

.dialog-body {
  padding: 24px;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
  padding: 20px 24px;
  border-top: 1px solid #e2e8f0;
}

.btn-cancel {
  padding: 10px 20px;
  background: white;
  color: #718096;
  border: 1px solid #e2e8f0;
  border-radius: 6px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease;
}

.btn-cancel:hover {
  background: #f7fafc;
  border-color: #cbd5e0;
}

/* 表单样式 */
.form-row {
  display: flex;
  gap: 16px;
  margin-bottom: 20px;
}

.form-item {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.form-item label {
  font-size: 14px;
  color: #4a5568;
  font-weight: 500;
}

.required {
  color: #e53e3e;
}

.form-item input,
.form-item select,
.form-item textarea {
  padding: 10px 12px;
  border: 1px solid #e2e8f0;
  border-radius: 6px;
  font-size: 14px;
  color: #4a5568;
  background: white;
  transition: all 0.2s ease;
}

.form-item input:focus,
.form-item select:focus,
.form-item textarea:focus {
  outline: none;
  border-color: #667eea;
  box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
}

.form-item textarea {
  resize: vertical;
  min-height: 80px;
}

/* 关注等级样式 */
.attention-high {
  background: #fed7d7;
  color: #c53030;
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
}

.attention-medium {
  background: #fef5e7;
  color: #d69e2e;
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
}

.attention-low {
  background: #c6f6d5;
  color: #38a169;
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .stats-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .charts-grid {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .management-container {
    padding: 16px;
  }
  
  .page-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 16px;
  }
  
  .header-actions {
    width: 100%;
    flex-wrap: wrap;
  }
  
  .stats-grid {
    grid-template-columns: 1fr;
  }
  
  .search-bar {
    flex-direction: column;
    align-items: stretch;
  }
  
  .search-item {
    flex-direction: column;
    align-items: stretch;
  }
  
  .search-item input,
  .search-item select {
    width: 100%;
  }
  
  .form-row {
    flex-direction: column;
  }
  
  .pie-chart-container {
    flex-direction: column;
    align-items: center;
  }
  
  .pie-legend {
    width: 100%;
  }
  
  .pagination {
    flex-direction: column;
    gap: 16px;
  }
  
  .pagination-controls {
    width: 100%;
    justify-content: center;
  }
}

@media (max-width: 480px) {
  .management-container {
    padding: 12px;
  }
  
  .page-title {
    font-size: 20px;
  }
  
  .stat-card {
    padding: 16px;
  }
  
  .stat-value {
    font-size: 24px;
  }
  
  .chart-card {
    padding: 16px;
  }
  
  .dialog-content {
    margin: 10px;
    max-height: calc(100vh - 20px);
  }
  
  .dialog-header,
  .dialog-body,
  .dialog-footer {
    padding: 16px;
  }
}
</style>

