<template>
  <div class="management-container">
    <div class="page-header">
      <h2 class="page-title">农民信息管理</h2>
      <div class="header-actions">
        <button @click="openAddDialog" class="btn-primary">
          <UserPlus :size="16" />
          新增农民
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
          <div class="stat-value">{{ statistics.totalFarmers }}</div>
          <div class="stat-label">农民总数</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #f3e5f5;">
          <TrendingUp :size="24" style="color: #7b1fa2;" />
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ statistics.averageAge }}</div>
          <div class="stat-label">平均年龄</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #e8f5e9;">
          <Award :size="24" style="color: #388e3c;" />
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ statistics.withTitle }}</div>
          <div class="stat-label">持证人数</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #fff3e0;">
          <DollarSign :size="24" style="color: #f57c00;" />
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ statistics.totalShares.toLocaleString() }}</div>
          <div class="stat-label">股权总额(元)</div>
        </div>
      </div>
    </div>

    <!-- 图表区域 -->
    <div class="charts-grid">
      <!-- 在籍状态分布 - 饼状图 -->
      <div class="chart-card">
        <h3 class="chart-title">在籍状态分布</h3>
        <div class="pie-chart-container">
          <svg viewBox="0 0 200 200" class="pie-chart">
            <g v-for="(slice, index) in statusPieSlices" :key="index">
              <path
                :d="slice.path"
                :fill="slice.color"
                :class="{ 'pie-slice': true, 'pie-slice-hover': hoveredSlice === index }"
                @mouseenter="hoveredSlice = index"
                @mouseleave="hoveredSlice = null"
              />
            </g>
          </svg>
          <div class="pie-legend">
            <div v-for="(item, index) in statusDistribution" :key="index" class="legend-item">
              <span class="legend-color" :style="{ background: item.color }"></span>
              <span class="legend-label">{{ item.label }}</span>
              <span class="legend-value">{{ item.value }} ({{ item.percentage }}%)</span>
            </div>
          </div>
        </div>
      </div>

      <!-- 学历分布 - 柱状图 -->
      <div class="chart-card">
        <h3 class="chart-title">学历分布</h3>
        <div class="bar-chart-container">
          <svg viewBox="0 0 400 250" class="bar-chart">
            <g v-for="(bar, index) in educationBars" :key="index">
              <rect
                :x="bar.x"
                :y="bar.y"
                :width="bar.width"
                :height="bar.height"
                :fill="bar.color"
                :class="{ 'bar': true, 'bar-hover': hoveredBar === index }"
                @mouseenter="hoveredBar = index"
                @mouseleave="hoveredBar = null"
              />
              <text :x="bar.x + bar.width / 2" :y="bar.y - 5" text-anchor="middle" class="bar-value">
                {{ bar.value }}
              </text>
              <text :x="bar.x + bar.width / 2" :y="235" text-anchor="middle" class="bar-label">
                {{ bar.label }}
              </text>
            </g>
            <line x1="30" y1="200" x2="370" y2="200" stroke="#e0e0e0" stroke-width="1" />
          </svg>
        </div>
      </div>

      <!-- 性别与年龄分布 - 柱状图 -->
      <div class="chart-card">
        <h3 class="chart-title">性别分布</h3>
        <div class="bar-chart-container">
          <svg viewBox="0 0 300 250" class="bar-chart">
            <g v-for="(bar, index) in genderBars" :key="index">
              <rect
                :x="bar.x"
                :y="bar.y"
                :width="bar.width"
                :height="bar.height"
                :fill="bar.color"
                :class="{ 'bar': true, 'bar-hover': hoveredGenderBar === index }"
                @mouseenter="hoveredGenderBar = index"
                @mouseleave="hoveredGenderBar = null"
              />
              <text :x="bar.x + bar.width / 2" :y="bar.y - 5" text-anchor="middle" class="bar-value">
                {{ bar.value }}
              </text>
              <text :x="bar.x + bar.width / 2" :y="235" text-anchor="middle" class="bar-label">
                {{ bar.label }}
              </text>
            </g>
            <line x1="30" y1="200" x2="270" y2="200" stroke="#e0e0e0" stroke-width="1" />
          </svg>
        </div>
      </div>

      <!-- 职业角色分布 - 柱状图 -->
      <div class="chart-card">
        <h3 class="chart-title">职业角色分布</h3>
        <div class="bar-chart-container">
          <svg viewBox="0 0 400 250" class="bar-chart">
            <g v-for="(bar, index) in jobRoleBars" :key="index">
              <rect
                :x="bar.x"
                :y="bar.y"
                :width="bar.width"
                :height="bar.height"
                :fill="bar.color"
                :class="{ 'bar': true, 'bar-hover': hoveredJobBar === index }"
                @mouseenter="hoveredJobBar = index"
                @mouseleave="hoveredJobBar = null"
              />
              <text :x="bar.x + bar.width / 2" :y="bar.y - 5" text-anchor="middle" class="bar-value">
                {{ bar.value }}
              </text>
              <text :x="bar.x + bar.width / 2" :y="235" text-anchor="middle" class="bar-label">
                {{ bar.label }}
              </text>
            </g>
            <line x1="30" y1="200" x2="370" y2="200" stroke="#e0e0e0" stroke-width="1" />
          </svg>
        </div>
      </div>
    </div>

    <!-- 搜索栏 -->
    <div class="search-bar">
      <div class="search-item">
        <label>农民姓名：</label>
        <input v-model="searchForm.farmerName" placeholder="请输入农民姓名" />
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
        <label>在籍状态：</label>
        <select v-model="searchForm.status">
          <option value="">全部</option>
          <option value="1">在籍</option>
          <option value="2">外出务工</option>
          <option value="3">退出农业生产</option>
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
            <th>农民ID</th>
            <th>姓名</th>
            <th>性别</th>
            <th>身份证号</th>
            <th>出生日期</th>
            <th>学历</th>
            <th>健康状况</th>
            <th>婚姻状况</th>
            <th>联系电话</th>
            <th>技术职称</th>
            <th>职业角色</th>
            <th>贡献评级</th>
            <th>在籍状态</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="loading">
            <td colspan="14" class="loading-cell">
              <div class="loading-spinner">加载中...</div>
            </td>
          </tr>
          <tr v-else-if="tableData.length === 0">
            <td colspan="14" class="empty-cell">
              <div class="empty-state">
                <p>没有找到相关数据</p>
                <p v-if="!loading">请尝试调整搜索条件或联系管理员</p>
              </div>
            </td>
          </tr>
          <tr v-else v-for="item in tableData" :key="item.id">
            <td>{{ item.id }}</td>
            <td>{{ item.farmerName }}</td>
            <td>{{ getGenderText(item.gender) }}</td>
            <td>{{ maskIdCard(item.idCard) }}</td>
            <td>{{ item.birthDate }}</td>
            <td>{{ getEducationText(item.education) }}</td>
            <td>{{ getHealthStatusText(item.healthStatus) }}</td>
            <td>{{ getMaritalStatusText(item.maritalStatus) }}</td>
            <td>{{ item.phone }}</td>
            <td>{{ item.professionalTitle || '-' }}</td>
            <td>{{ item.jobRole }}</td>
            <td>{{ item.contributionGrade || '-' }}</td>
            <td>
              <span :class="getStatusClass(item.status)">
                {{ getStatusText(item.status) }}
              </span>
            </td>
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
              <label><span class="required">*</span>农民姓名：</label>
              <input v-model="formData.farmerName" placeholder="请输入农民姓名" />
            </div>
            <div class="form-item">
              <label><span class="required">*</span>身份证号：</label>
              <input v-model="formData.idCard" placeholder="请输入身份证号" maxlength="18" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label><span class="required">*</span>性别：</label>
              <select v-model="formData.gender">
                <option value="">请选择</option>
                <option value="MALE">男</option>
                <option value="FEMALE">女</option>
              </select>
            </div>
            <div class="form-item">
              <label><span class="required">*</span>出生日期：</label>
              <input v-model="formData.birthDate" type="date" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label><span class="required">*</span>学历：</label>
              <select v-model="formData.education">
                <option value="">请选择</option>
                <option value="ILLITERATE">文盲</option>
                <option value="PRIMARY">小学</option>
                <option value="JUNIOR">初中</option>
                <option value="SENIOR">高中</option>
                <option value="COLLEGE">大专</option>
                <option value="BACHELOR">本科</option>
                <option value="MASTER">硕士</option>
                <option value="DOCTOR">博士</option>
              </select>
            </div>
            <div class="form-item">
              <label><span class="required">*</span>联系电话：</label>
              <input v-model="formData.phone" placeholder="请输入联系电话" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label>健康状况：</label>
              <select v-model="formData.healthStatus">
                <option value="">请选择</option>
                <option value="HEALTHY">健康</option>
                <option value="CHRONIC_DISEASE">慢性病</option>
                <option value="DISABLED">残疾</option>
                <option value="OTHER">其他</option>
              </select>
            </div>
            <div class="form-item">
              <label>婚姻状况：</label>
              <select v-model="formData.maritalStatus">
                <option value="">请选择</option>
                <option value="SINGLE">未婚</option>
                <option value="MARRIED">已婚</option>
                <option value="DIVORCED">离异</option>
                <option value="WIDOWED">丧偶</option>
              </select>
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label><span class="required">*</span>职业角色：</label>
              <input v-model="formData.jobRole" placeholder="如：种植户、养殖户等" />
            </div>
            <div class="form-item">
              <label>技术职称：</label>
              <input v-model="formData.professionalTitle" placeholder="请输入技术职称" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label>特殊技能：</label>
              <input v-model="formData.special_skill" placeholder="请输入特殊技能" />
            </div>
            <div class="form-item">
              <label><span class="required">*</span>在籍状态：</label>
              <select v-model="formData.status">
                <option value="1">在籍</option>
                <option value="2">外出务工</option>
                <option value="3">退出农业生产</option>
              </select>
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label>贡献评级：</label>
              <select v-model="formData.contributionGrade">
                <option value="">请选择</option>
                <option value="A级">A级</option>
                <option value="B级">B级</option>
                <option value="C级">C级</option>
                <option value="D级">D级</option>
              </select>
            </div>
            <div class="form-item">
              <label>备注信息：</label>
              <input v-model="formData.remark" placeholder="请输入备注信息" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-item full">
              <label>享受农业服务记录：</label>
              <textarea v-model="formData.service_record" rows="3" placeholder="请输入服务记录"></textarea>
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
import farmerAPI from '@/api/village-management/farmer'
import { UserPlus, X, Users, TrendingUp, Award, DollarSign } from 'lucide-vue-next'
import { useUserStore } from '@/store/user'

const userStore = useUserStore()

// 搜索表单
const searchForm = ref({
  farmerName: '',
  idCard: '',
  phone: '',
  status: ''
})

// 数据状态
const loading = ref(false)
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(10)
const isLoadingData = ref(false) // 防止重复加载

// 表格数据
const tableData = ref([])

// 统计数据（用于图表，包含全部农民数据）
const statisticsData = ref({
  totalFarmers: 0,
  averageAge: 0,
  withTitle: 0,
  totalShares: 0,
  statusCount: { 1: 0, 2: 0, 3: 0 },
  educationCount: {},
  genderCount: { 'MALE': 0, 'FEMALE': 0 },
  jobRoleCount: {},
  healthCount: { 'HEALTHY': 0, 'CHRONIC': 0, 'DISABLED': 0 }
})

// 加载统计数据
const loadStatistics = async () => {
  try {
    console.log('开始加载统计数据...')
    
    // 调用后端统计接口获取全部农民数据
    const response = await farmerAPI.getFarmerStatistics(null)
    console.log('统计数据响应:', response)
    
    // 处理响应数据
    let stats = null
    if (response.data && response.data.data) {
      stats = response.data.data
    } else if (response.data) {
      stats = response.data
    } else {
      stats = response
    }
    
    if (stats) {
      console.log('原始统计数据:', stats)
      
      // 计算总和验证数据一致性
      const statusSum = (stats.activeCount || 0) + (stats.inactiveCount || 0) + (stats.statusDisabledCount || 0) + (stats.unknownStatusCount || 0)
      const educationSum = (stats.illiterateCount || 0) + (stats.primaryCount || 0) + (stats.middleCount || 0) + (stats.highCount || 0) + (stats.collegeCount || 0) + (stats.unknownEducationCount || 0)
      const genderSum = (stats.maleCount || 0) + (stats.femaleCount || 0)
      
      console.log('状态总数:', statusSum, '总农民数:', stats.totalCount)
      console.log('  - 在籍:', stats.activeCount)
      console.log('  - 外出务工:', stats.inactiveCount)
      console.log('  - 退出:', stats.statusDisabledCount)
      console.log('  - 未知:', stats.unknownStatusCount)
      console.log('学历总数:', educationSum, '总农民数:', stats.totalCount)
      console.log('  - 文盲:', stats.illiterateCount)
      console.log('  - 小学:', stats.primaryCount)
      console.log('  - 初中:', stats.middleCount)
      console.log('  - 高中:', stats.highCount)
      console.log('  - 大专:', stats.collegeCount)
      console.log('  - 未知:', stats.unknownEducationCount)
      
      // 如果学历总数不等于农民总数，说明有数据缺失，自动补齐
      const missingEducationCount = (stats.totalCount || 0) - educationSum
      if (missingEducationCount > 0) {
        console.warn(`学历统计数据不完整，缺少 ${missingEducationCount} 条记录，将自动补齐为"未知"`)
        stats.unknownEducationCount = (stats.unknownEducationCount || 0) + missingEducationCount
      }
      
      console.log('性别总数:', genderSum, '总农民数:', stats.totalCount)
      
      // 构建状态分布（包含未知状态）
      const statusCount = {
        1: stats.activeCount || 0,
        2: stats.inactiveCount || 0,
        3: stats.statusDisabledCount || 0,
        'unknown': stats.unknownStatusCount || 0  // 新增未知状态
      }
      
      // 构建学历分布（包含未知学历）
      const educationCount = {
        'ILLITERATE': stats.illiterateCount || 0,
        'PRIMARY': stats.primaryCount || 0,
        'JUNIOR': stats.middleCount || 0,
        'HIGH': stats.highCount || 0,
        'COLLEGE': stats.collegeCount || 0,
        'UNKNOWN': stats.unknownEducationCount || 0  // 新增未知学历
      }
      
      // 构建性别分布
      const genderCount = {
        'MALE': stats.maleCount || 0,
        'FEMALE': stats.femaleCount || 0
      }
      
      // 构建职业角色分布（需要后端单独返回）
      const jobRoleCount = stats.jobRoleCount || {}
      
      // 构建健康状态分布
      const healthCount = {
        'HEALTHY': stats.healthyCount || 0,
        'CHRONIC': stats.chronicCount || 0,
        'DISABLED': stats.healthDisabledCount || 0
      }
      
      statisticsData.value = {
        totalFarmers: stats.totalCount || 0,
        averageAge: stats.averageAge || 0,
        withTitle: stats.withTitleCount || 0,
        totalShares: stats.totalShares || 0,
        statusCount: statusCount,
        educationCount: educationCount,
        genderCount: genderCount,
        jobRoleCount: jobRoleCount,
        healthCount: healthCount
      }
      console.log('统计数据加载成功:', statisticsData.value)
    }
  } catch (error) {
    console.error('加载统计数据失败:', error)
    // 如果统计接口失败，使用分页数据作为fallback
    console.log('使用分页数据作为统计来源')
  }
}

// 加载农民数据
const loadFarmers = async () => {
  if (isLoadingData.value) {
    console.log('数据正在加载中，跳过重复请求')
    return
  }
  
  try {
    isLoadingData.value = true
    loading.value = true
    console.log('开始加载农民数据...')
    
    const params = {
      page: currentPage.value,
      pageSize: pageSize.value,
      ...searchForm.value,
      villageId: userStore.user?.villageId // 添加 villageId 参数
    }
    
    console.log('请求参数:', params)
    console.log('API URL:', '/api/farmers')
    
    const response = await farmerAPI.getFarmers(params)
    console.log('API响应:', response)
    
    // 处理双重嵌套的data结构
    let actualData = null
    if (response.data && response.data.data) {
      // 双重嵌套情况: response.data.data
      actualData = response.data.data
    } else if (response.data) {
      // 单层嵌套情况: response.data
      actualData = response.data
    } else {
      // 直接数据情况: response
      actualData = response
    }
    
    console.log('实际数据:', actualData)
    
    if (actualData && actualData.records) {
      tableData.value = actualData.records
      total.value = actualData.total
      currentPage.value = actualData.current || 1
      console.log('数据加载成功,共' + total.value + '条记录')
      
      // 同时加载统计数据
      await loadStatistics()
    } else {
      console.warn('响应格式异常:', response)
      tableData.value = []
      total.value = 0
    }
  } catch (error) {
    console.error('加载农民数据失败:', error)
    console.error('错误详情:', error.message)
    console.error('错误堆栈:', error.stack)
    
    // 不使用模拟数据，显示空状态
    console.log('API调用失败，显示空状态')
    tableData.value = []
    total.value = 0
  } finally {
    loading.value = false
    isLoadingData.value = false
  }
}

// 组件挂载时加载数据
onMounted(() => {
  console.log('组件已挂载，开始加载数据...')
  loadFarmers()
})
const totalPages = computed(() => Math.ceil(total.value / pageSize.value))

// 对话框
const dialogVisible = ref(false)
const dialogMode = ref('add')
const dialogTitle = computed(() => dialogMode.value === 'add' ? '新增农民信息' : '编辑农民信息')

// 表单数据
const formData = ref({
  id: null,
  familyId: null,
  farmerName: '',
  idCard: '',
  gender: '',
  birthDate: '',
  education: '',
  healthStatus: '',
  maritalStatus: '',
  phone: '',
  professionalTitle: '',
  specialSkill: '',
  jobRole: '',
  joinCoopTime: '',
  shareAmount: 0,
  serviceRecord: '',
  contributionGrade: '',
  status: 1,
  villageId: 1001,
  remark: '',
  createdBy: 'admin',
  updatedBy: 'admin'
})

// 悬停状态
const hoveredSlice = ref(null)
const hoveredBar = ref(null)
const hoveredGenderBar = ref(null)
const hoveredJobBar = ref(null)

// 统计数据（使用全部农民数据）
const statistics = computed(() => {
  return {
    totalFarmers: statisticsData.value.totalFarmers,
    averageAge: statisticsData.value.averageAge,
    withTitle: statisticsData.value.withTitle,
    totalShares: statisticsData.value.totalShares
  }
})

// 在籍状态分布数据（使用全部农民数据）
const statusDistribution = computed(() => {
  const statusCount = statisticsData.value.statusCount
  const total = Object.values(statusCount).reduce((sum, val) => sum + (val || 0), 0)
  const colors = ['#4caf50', '#ff9800', '#9e9e9e', '#757575']
  const labels = {
    1: '在籍',
    2: '外出务工',
    3: '退出农业生产',
    'unknown': '未知'
  }
  
  return Object.keys(statusCount)
    .filter(key => (statusCount[key] || 0) > 0)  // 只显示有数据的项
    .map(key => {
      const value = statusCount[key] || 0
      return {
        label: labels[key],
        value: value,
        percentage: total > 0 ? ((value / total) * 100).toFixed(1) : 0,
        color: colors[parseInt(key) - 1] || colors[3]  // 如果key是数字，使用对应颜色；否则使用最后一个颜色
      }
    })
})

// 饼图切片计算
const statusPieSlices = computed(() => {
  const total = statisticsData.value.totalFarmers
  let currentAngle = -90
  
  return statusDistribution.value.map(item => {
    const percentage = item.value / total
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
    
    return {
      path,
      color: item.color
    }
  })
})

// 学历分布数据（使用全部农民数据）
const educationDistribution = computed(() => {
  const educationCount = statisticsData.value.educationCount
  const educationLabels = {
    'ILLITERATE': '文盲',
    'PRIMARY': '小学',
    'JUNIOR': '初中',
    'HIGH': '高中',
    'COLLEGE': '大专',
    'UNKNOWN': '未知'
  }
  
  // 定义所有学历分类的显示顺序
  const educationOrder = ['ILLITERATE', 'PRIMARY', 'JUNIOR', 'HIGH', 'COLLEGE', 'UNKNOWN']
  
  return educationOrder.map(label => ({
    label: educationLabels[label] || getEducationText(label),
    value: educationCount[label] || 0
  }))
})

// 学历柱状图
const educationBars = computed(() => {
  // 使用完整的学历分布数据，包括值为0的分类
  const data = educationDistribution.value
  if (data.length === 0) return []
  
  const maxValue = Math.max(...data.map(d => d.value), 1)  // 避免除以0
  const barWidth = 40
  const spacing = 10
  const startX = 40
  const maxHeight = 150
  const colors = ['#2196f3', '#4caf50', '#ff9800', '#f44336', '#9c27b0', '#00bcd4', '#795548']
  
  return data.map((item, index) => {
    const height = (item.value / maxValue) * maxHeight
    const x = startX + index * (barWidth + spacing)
    const y = 200 - height
    
    return {
      x,
      y,
      width: barWidth,
      height: Math.max(height, 0),  // 确保高度不为负数
      value: item.value,
      label: item.label,
      color: colors[index % colors.length]
    }
  })
})

// 性别分布数据（使用全部农民数据）
const genderDistribution = computed(() => {
  const genderCount = statisticsData.value.genderCount
  return [
    { label: '男', value: genderCount['MALE'] || 0 },
    { label: '女', value: genderCount['FEMALE'] || 0 }
  ]
})

// 性别柱状图
const genderBars = computed(() => {
  // 使用完整的性别分布数据，包括值为0的分类
  const data = genderDistribution.value
  if (data.length === 0) return []
  
  const maxValue = Math.max(...data.map(d => d.value), 1)  // 避免除以0
  const barWidth = 60
  const spacing = 20
  const startX = 50
  const maxHeight = 150
  const colors = ['#2196f3', '#e91e63']
  
  return data.map((item, index) => {
    const height = (item.value / maxValue) * maxHeight
    const x = startX + index * (barWidth + spacing)
    const y = 200 - height
    
    return {
      x,
      y,
      width: barWidth,
      height: Math.max(height, 0),  // 确保高度不为负数
      value: item.value,
      label: item.label,
      color: colors[index]
    }
  })
})

// 职业角色分布数据（使用全部农民数据）
const jobRoleDistribution = computed(() => {
  const jobCount = statisticsData.value.jobRoleCount
  const entries = Object.entries(jobCount)
  
  // 如果没有统计数据，使用分页数据作为fallback
  if (entries.length === 0 && tableData.value.length > 0) {
    const jobRoleCount = {}
    tableData.value.forEach(item => {
      if (item.jobRole) {
        jobRoleCount[item.jobRole] = (jobRoleCount[item.jobRole] || 0) + 1
      }
    })
    return Object.entries(jobRoleCount).map(([label, value]) => ({
      label,
      value
    }))
  }
  
  return entries.map(([label, value]) => ({
    label,
    value
  }))
})

// 职业角色柱状图
const jobRoleBars = computed(() => {
  const data = jobRoleDistribution.value
  if (data.length === 0) return []
  
  const maxValue = Math.max(...data.map(d => d.value))
  const barWidth = 50
  const spacing = 15
  const startX = 50
  const maxHeight = 150
  const colors = ['#4caf50', '#ff9800', '#2196f3', '#9c27b0']
  
  return data.map((item, index) => {
    const height = (item.value / maxValue) * maxHeight
    const x = startX + index * (barWidth + spacing)
    const y = 200 - height
    
    return {
      x,
      y,
      width: barWidth,
      height,
      value: item.value,
      label: item.label,
      color: colors[index % colors.length]
    }
  })
})

// 方法
const handleSearch = () => {
  console.log('查询按钮被点击了！')
  console.log('当前搜索表单:', searchForm.value)
  currentPage.value = 1
  loadFarmers()
}

const handleReset = () => {
  console.log('重置按钮被点击了！')
  searchForm.value = {
    farmerName: '',
    idCard: '',
    phone: '',
    status: ''
  }
  currentPage.value = 1
  loadFarmers()
}

const openAddDialog = () => {
  dialogMode.value = 'add'
  formData.value = {
    id: null,
    familyId: null,
    farmerName: '',
    idCard: '',
    gender: '',
    birthDate: '',
    education: '',
    healthStatus: '',
    maritalStatus: '',
    phone: '',
    professionalTitle: '',
    specialSkill: '',
    jobRole: '',
    joinCoopTime: '',
    shareAmount: 0,
    serviceRecord: '',
    contributionGrade: '',
    status: 1,
    villageId: 1001,
    remark: '',
    createdBy: 'admin',
    updatedBy: 'admin'
  }
  dialogVisible.value = true
}

const handleEdit = (item) => {
  dialogMode.value = 'edit'
  console.log('编辑农民，原始数据:', item)
  
  // 处理日期字段，提取日期部分（去掉时间部分）
  let birthDate = item.birthDate
  if (birthDate) {
    // 如果包含T，只取日期部分
    if (birthDate.includes('T')) {
      birthDate = birthDate.split('T')[0]
    }
  }
  
  let joinCoopTime = item.joinCoopTime
  if (joinCoopTime) {
    if (joinCoopTime.includes('T')) {
      joinCoopTime = joinCoopTime.split('T')[0]
    }
  }
  
  formData.value = {
    ...item,
    birthDate: birthDate || '',
    joinCoopTime: joinCoopTime || '',
    shareAmount: item.shareAmount || 0,
    status: item.status || 1,
    villageId: item.villageId || 1001
  }
  
  console.log('编辑农民，处理后的数据:', formData.value)
  dialogVisible.value = true
}

const handleView = (item) => {
  dialogMode.value = 'view'
  console.log('查看农民:', item)
  
  // 处理日期字段
  let birthDate = item.birthDate
  if (birthDate && birthDate.includes('T')) {
    birthDate = birthDate.split('T')[0]
  }
  
  let joinCoopTime = item.joinCoopTime
  if (joinCoopTime && joinCoopTime.includes('T')) {
    joinCoopTime = joinCoopTime.split('T')[0]
  }
  
  formData.value = {
    ...item,
    birthDate: birthDate || '',
    joinCoopTime: joinCoopTime || ''
  }
  
  dialogVisible.value = true
}

const handleDelete = async (item) => {
  if (confirm(`确定要删除农民"${item.farmerName}"的信息吗?`)) {
    try {
      console.log('删除农民 ID:', item.id)
      await farmerAPI.deleteFarmer(item.id)
      console.log('删除成功')
      loadFarmers()
      alert('删除成功')
    } catch (error) {
      console.error('删除失败:', error)
      console.error('删除错误详情:', error.response?.data || error.message)
      alert('删除失败: ' + (error.response?.data?.message || error.message))
    }
  }
}

const closeDialog = () => {
  dialogVisible.value = false
}

const handleSubmit = async () => {
  try {
    // 前端验证
    if (!formData.value.farmerName || formData.value.farmerName.trim() === '') {
      alert('农民姓名不能为空')
      return
    }
    if (!formData.value.idCard || formData.value.idCard.trim() === '') {
      alert('身份证号不能为空')
      return
    }
    if (!formData.value.phone || formData.value.phone.trim() === '') {
      alert('联系电话不能为空')
      return
    }
    
    // 构建提交的数据
    const submitData = {
      ...formData.value,
      id: formData.value.id || null,
      villageId: dialogMode.value === 'add' ? (userStore.user?.villageId || formData.value.villageId) : (formData.value.villageId || userStore.user?.villageId),
      status: formData.value.status || 1,
      shareAmount: formData.value.shareAmount || 0
    }
    
    // 格式化日期字段为ISO格式（避免重复添加T00:00:00）
    if (submitData.birthDate) {
      // 如果已经是完整格式，直接使用；如果是日期格式，添加时间
      if (submitData.birthDate.includes('T00:00:00')) {
        // 已经有T00:00:00了，不处理
      } else if (submitData.birthDate.includes('T')) {
        // 有其他格式的时间，不处理
      } else if (submitData.birthDate.includes('-') && submitData.birthDate.length === 10) {
        // 是YYYY-MM-DD格式，添加时间
        submitData.birthDate = submitData.birthDate + 'T00:00:00'
      }
    }
    
    if (submitData.joinCoopTime) {
      if (submitData.joinCoopTime.includes('T00:00:00')) {
        // 已经有T00:00:00了，不处理
      } else if (submitData.joinCoopTime.includes('T')) {
        // 有其他格式的时间，不处理
      } else if (submitData.joinCoopTime.includes('-') && submitData.joinCoopTime.length === 10) {
        // 是YYYY-MM-DD格式，添加时间
        submitData.joinCoopTime = submitData.joinCoopTime + 'T00:00:00'
      }
    }
    
    // 清除空字段（但保留必填字段）
    const requiredFields = ['farmerName', 'idCard', 'phone'] // 必填字段不删除
    Object.keys(submitData).forEach(key => {
      if (!requiredFields.includes(key) && (submitData[key] === '' || submitData[key] === null || submitData[key] === undefined)) {
        delete submitData[key]
      }
    })
    
    console.log('提交的表单数据:', JSON.stringify(submitData, null, 2))
    
    if (dialogMode.value === 'add') {
      console.log('创建农民，发送数据:', submitData)
      try {
        const response = await farmerAPI.createFarmer(submitData)
        console.log('创建响应:', response)
        alert('添加成功')
      } catch (error) {
        console.error('创建详细错误:', error)
        if (error.response) {
          console.error('响应状态:', error.response.status)
          console.error('响应数据:', error.response.data)
          alert('操作失败: ' + (error.response.data?.message || error.message))
        } else {
          alert('操作失败: ' + error.message)
        }
        throw error
      }
    } else if (dialogMode.value === 'edit') {
      console.log('更新农民，发送数据:', submitData)
      try {
        const response = await farmerAPI.updateFarmer(formData.value.id, submitData)
        console.log('更新响应:', response)
        alert('更新成功')
      } catch (error) {
        console.error('更新详细错误:', error)
        if (error.response) {
          console.error('响应状态:', error.response.status)
          console.error('响应数据:', error.response.data)
          alert('操作失败: ' + (error.response.data?.message || error.message))
        } else {
          alert('操作失败: ' + error.message)
        }
        throw error
      }
    }
    dialogVisible.value = false
    loadFarmers()
  } catch (error) {
    console.error('操作失败:', error)
    console.error('错误详情:', error.response?.data || error.message)
    alert('操作失败: ' + (error.response?.data?.message || error.message))
  }
}

const prevPage = () => {
  if (currentPage.value > 1) {
    currentPage.value--
    loadFarmers()
  }
}

const nextPage = () => {
  if (currentPage.value < totalPages.value) {
    currentPage.value++
    loadFarmers()
  }
}


const getEducationText = (education) => {
  const map = {
    'ILLITERATE': '文盲',
    'PRIMARY': '小学',
    'JUNIOR': '初中',
    'SENIOR': '高中',
    'COLLEGE': '大专',
    'BACHELOR': '本科',
    'MASTER': '硕士',
    'DOCTOR': '博士'
  }
  return map[education] || '未知'
}

const getGenderText = (gender) => {
  const map = { 'MALE': '男', 'FEMALE': '女' }
  return map[gender] || '未知'
}

const getHealthStatusText = (healthStatus) => {
  const map = {
    'HEALTHY': '健康',
    'CHRONIC_DISEASE': '慢性病',
    'DISABLED': '残疾',
    'OTHER': '其他'
  }
  return map[healthStatus] || '未知'
}

const getMaritalStatusText = (maritalStatus) => {
  const map = {
    'SINGLE': '未婚',
    'MARRIED': '已婚',
    'DIVORCED': '离异',
    'WIDOWED': '丧偶'
  }
  return map[maritalStatus] || '未知'
}

const maskIdCard = (idCard) => {
  if (!idCard || idCard.length < 8) return idCard
  return idCard.substring(0, 6) + '********' + idCard.substring(14)
}

const getStatusClass = (status) => {
  const map = { 1: 'status-active', 2: 'status-away', 3: 'status-inactive' }
  return map[status] || 'status-active'
}

const getStatusText = (status) => {
  const map = { 1: '在籍', 2: '外出务工', 3: '退出农业生产' }
  return map[status] || '未知'
}
</script>

<style scoped>
.management-container {
  padding: 24px;
  background: #f5f7fa;
  min-height: 100vh;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  padding: 20px;
  background: white;
  border-radius: 4px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}

.header-actions {
  display: flex;
  gap: 12px;
  align-items: center;
}

.page-title {
  font-size: 20px;
  font-weight: 600;
  color: #1a3a5c;
  margin: 0;
}

/* 统计卡片样式 */
.stats-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(240px, 1fr));
  gap: 20px;
  margin-bottom: 20px;
}

.stat-card {
  background: white;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
  display: flex;
  align-items: center;
  gap: 16px;
  transition: transform 0.2s, box-shadow 0.2s;
}

.stat-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.12);
}

.stat-icon {
  width: 56px;
  height: 56px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.stat-content {
  flex: 1;
}

.stat-value {
  font-size: 28px;
  font-weight: 700;
  color: #1a3a5c;
  line-height: 1.2;
}

.stat-label {
  font-size: 14px;
  color: #666;
  margin-top: 4px;
}

/* 图表网格 */
.charts-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(400px, 1fr));
  gap: 20px;
  margin-bottom: 20px;
}

.chart-card {
  background: white;
  padding: 24px;
  border-radius: 8px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}

.chart-title {
  font-size: 16px;
  font-weight: 600;
  color: #1a3a5c;
  margin: 0 0 20px 0;
}

/* 饼图样式 */
.pie-chart-container {
  display: flex;
  align-items: center;
  gap: 40px;
  justify-content: center;
}

.pie-chart {
  width: 200px;
  height: 200px;
}

.pie-slice {
  transition: opacity 0.2s;
  cursor: pointer;
}

.pie-slice-hover {
  opacity: 0.8;
}

.pie-legend {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.legend-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
}

.legend-color {
  width: 16px;
  height: 16px;
  border-radius: 3px;
}

.legend-label {
  color: #333;
  min-width: 80px;
}

.legend-value {
  color: #666;
  font-weight: 500;
}

/* 柱状图样式 */
.bar-chart-container {
  display: flex;
  justify-content: center;
}

.bar-chart {
  width: 100%;
  max-width: 500px;
  height: 250px;
}

.bar {
  transition: opacity 0.2s;
  cursor: pointer;
}

.bar-hover {
  opacity: 0.8;
}

.bar-value {
  font-size: 12px;
  fill: #333;
  font-weight: 600;
}

.bar-label {
  font-size: 11px;
  fill: #666;
}

.search-bar {
  display: flex;
  flex-wrap: wrap;
  gap: 16px;
  padding: 20px;
  background: white;
  border-radius: 4px;
  margin-bottom: 20px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}

.search-item {
  display: flex;
  align-items: center;
  gap: 8px;
}

.search-item label {
  font-size: 14px;
  color: #333;
  white-space: nowrap;
}

.search-item input,
.search-item select {
  padding: 6px 12px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  font-size: 14px;
  width: 180px;
}

.table-container {
  background: white;
  border-radius: 4px;
  overflow-x: auto;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}

.data-table {
  width: 100%;
  border-collapse: collapse;
  min-width: 1400px;
}

.data-table thead {
  background: #2c5282;
  color: white;
}

.data-table th {
  padding: 14px 12px;
  text-align: center;
  font-weight: 500;
  font-size: 14px;
}

.data-table td {
  padding: 12px;
  text-align: center;
  border-bottom: 1px solid #ebeef5;
  font-size: 14px;
  color: #333;
}

.data-table tbody tr:hover {
  background: #f5f7fa;
}

.action-cell {
  display: flex;
  gap: 8px;
  justify-content: center;
}

.status-active {
  color: #67c23a;
  background: #f0f9ff;
  padding: 2px 8px;
  border-radius: 3px;
  font-size: 12px;
}

.status-away {
  color: #e6a23c;
  background: #fdf6ec;
  padding: 2px 8px;
  border-radius: 3px;
  font-size: 12px;
}

.status-inactive {
  color: #909399;
  background: #f4f4f5;
  padding: 2px 8px;
  border-radius: 3px;
  font-size: 12px;
}

.pagination {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 20px;
  background: white;
  margin-top: 20px;
  border-radius: 4px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}

.pagination-controls {
  display: flex;
  gap: 12px;
  align-items: center;
}

.btn-primary {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 8px 16px;
  background: #2c5282;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
  transition: background 0.3s;
}

.btn-primary:hover {
  background: #1e3a5f;
}

.btn-secondary {
  background: #f5f5f5;
  color: #333;
  border: 1px solid #ddd;
  padding: 8px 16px;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
  transition: all 0.2s;
}

.btn-secondary:hover {
  background: #e8e8e8;
  border-color: #ccc;
}

.loading-cell, .empty-cell {
  text-align: center;
  padding: 40px;
  color: #666;
}

.loading-spinner {
  font-size: 16px;
  color: #2c5282;
}

.empty-state {
  text-align: center;
}

.empty-state p {
  margin: 8px 0;
  font-size: 14px;
}

.empty-state p:first-child {
  font-size: 16px;
  font-weight: 500;
  color: #333;
}

.btn-search {
  padding: 6px 20px;
  background: #2c5282;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.btn-search:hover {
  background: #1e3a5f;
}

.btn-reset {
  padding: 6px 20px;
  background: white;
  color: #333;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.btn-reset:hover {
  background: #f5f7fa;
}

.btn-link {
  background: none;
  border: none;
  color: #2c5282;
  cursor: pointer;
  font-size: 14px;
  text-decoration: underline;
}

.btn-link:hover {
  color: #1e3a5f;
}

.btn-link.danger {
  color: #f56c6c;
}

.btn-link.danger:hover {
  color: #d9534f;
}

.pagination button {
  padding: 6px 12px;
  border: 1px solid #dcdfe6;
  background: white;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.pagination button:disabled {
  cursor: not-allowed;
  opacity: 0.5;
}

.pagination button:not(:disabled):hover {
  background: #f5f7fa;
  border-color: #2c5282;
}

/* 对话框样式 */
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
}

.dialog-content {
  background: white;
  border-radius: 8px;
  width: 90%;
  max-width: 800px;
  max-height: 90vh;
  overflow: auto;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.dialog-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px 24px;
  border-bottom: 1px solid #ebeef5;
}

.dialog-header h3 {
  margin: 0;
  font-size: 18px;
  color: #1a3a5c;
}

.btn-close {
  background: none;
  border: none;
  cursor: pointer;
  color: #909399;
  padding: 4px;
  display: flex;
  align-items: center;
}

.btn-close:hover {
  color: #333;
}

.dialog-body {
  padding: 24px;
}

.form-row {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
}

.form-item {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.form-item.full {
  flex: 1 1 100%;
}

.form-item label {
  font-size: 14px;
  color: #333;
  font-weight: 500;
}

.required {
  color: #f56c6c;
  margin-right: 4px;
}

.form-item input,
.form-item select,
.form-item textarea {
  padding: 8px 12px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  font-size: 14px;
  font-family: inherit;
}

.form-item input:focus,
.form-item select:focus,
.form-item textarea:focus {
  outline: none;
  border-color: #2c5282;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
  padding: 16px 24px;
  border-top: 1px solid #ebeef5;
}

.btn-cancel {
  padding: 8px 20px;
  background: white;
  color: #333;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.btn-cancel:hover {
  background: #f5f7fa;
}
</style>
