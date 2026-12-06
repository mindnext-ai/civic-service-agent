<template>
<div class="management-container">
  <div class="page-header">
    <h2 class="page-title">留守儿童管理</h2>
    <div class="header-actions">
      <button @click="openAddDialog" class="btn-primary">
        <UserPlus :size="16" />
        新增儿童
      </button>
    </div>
  </div>

  <div class="stats-grid">
    <div class="stat-card">
      <div class="stat-icon" style="background: #e3f2fd;">
        <Users :size="24" style="color: #2c5282;" />
      </div>
      <div class="stat-content">
        <div class="stat-value">{{ stats.totalCount }}</div>
        <div class="stat-label">留守儿童总数</div>
      </div>
    </div>
    <div class="stat-card">
      <div class="stat-icon" style="background: #f3e5f5;">
        <School :size="24" style="color: #7b1fa2;" />
      </div>
      <div class="stat-content">
        <div class="stat-value">{{ stats.schoolCount }}</div>
        <div class="stat-label">在校人数</div>
    </div>
      </div>
    <div class="stat-card">
      <div class="stat-icon" style="background: #ffebee;">
        <AlertTriangle :size="24" style="color: #c62828;" />
    </div>
      <div class="stat-content">
        <div class="stat-value">{{ stats.riskCount }}</div>
        <div class="stat-label">重点关注</div>
      </div>
    </div>
    <div class="stat-card">
      <div class="stat-icon" style="background: #e8f5e9;">
        <Heart :size="24" style="color: #388e3c;" />
  </div>
      <div class="stat-content">
        <div class="stat-value">{{ stats.guardianCount }}</div>
        <div class="stat-label">监护人数量</div>
    </div>
            </div>
          </div>

  <!-- 图表区域 -->
  <div class="charts-grid">
    <div class="chart-card">
      <h3 class="chart-title">年龄分布</h3>
      <div class="pie-chart-container">
        <svg viewBox="0 0 200 200" class="pie-chart">
          <g v-for="(slice, index) in ageDistributionPieSlices" :key="index">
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
      <h3 class="chart-title">年级分布</h3>
      <div class="bar-chart-container">
        <svg viewBox="0 0 400 250" class="bar-chart">
          <g v-for="(bar, index) in gradeDistributionBars" :key="index">
            <rect
              :x="bar.x"
              :y="bar.y"
              :width="bar.width"
              :height="bar.height"
              :fill="bar.color"
              :class="{ 'bar': true, 'bar-hover': hoveredGradeBar === index }"
              @mouseenter="hoveredGradeBar = index"
              @mouseleave="hoveredGradeBar = null"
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

  <!-- 搜索和筛选 -->
  <div class="search-bar">
    <div class="search-item">
      <label>姓名：</label>
      <input v-model="searchForm.name" placeholder="请输入姓名" />
    </div>
    <div class="search-item">
      <label>地址：</label>
      <input v-model="searchForm.address" placeholder="请输入地址" />
    </div>
    <div class="search-item">
      <label>年级：</label>
      <select v-model="searchForm.grade">
        <option value="">全部</option>
        <option value="一年级">一年级</option>
        <option value="二年级">二年级</option>
        <option value="三年级">三年级</option>
        <option value="四年级">四年级</option>
        <option value="五年级">五年级</option>
        <option value="六年级">六年级</option>
        <option value="七年级">七年级</option>
        <option value="八年级">八年级</option>
        <option value="九年级">九年级</option>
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

  <!-- 数据表格 -->
  <div class="table-container">
    <table class="data-table">
      <thead>
        <tr>
          <th>序号</th>
          <th>姓名</th>
          <th>年龄</th>
          <th>性别</th>
          <th>学校</th>
          <th>年级</th>
          <th>监护人</th>
          <th>监护人电话</th>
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
          <td>{{ item.schoolName || '无' }}</td>
          <td>{{ item.grade || '无' }}</td>
          <td>{{ item.guardianName || '无' }}</td>
          <td>{{ item.guardianPhone || '无' }}</td>
          <td>
            <span :class="getAttentionLevelClass(item.attentionLevel)">
              {{ getAttentionLevelText(item.attentionLevel) }}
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

  <!-- 模态框 -->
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
            <input v-model="formData.name" placeholder="请输入姓名" :disabled="dialogMode === 'view'" />
              </div>
          <div class="form-item">
            <label><span class="required">*</span>性别：</label>
            <select v-model="formData.gender" :disabled="dialogMode === 'view'">
                  <option value="男">男</option>
                  <option value="女">女</option>
                </select>
              </div>
            </div>
            <div class="form-row">
          <div class="form-item">
            <label><span class="required">*</span>出生日期：</label>
            <input v-model="formData.birthdate" type="date" :disabled="dialogMode === 'view'" />
              </div>
          <div class="form-item">
            <label>身份证号：</label>
            <input v-model="formData.idNumber" placeholder="请输入身份证号" :disabled="dialogMode === 'view'" />
              </div>
            </div>
        <div class="form-row">
          <div class="form-item">
            <label><span class="required">*</span>户籍地址：</label>
            <input v-model="formData.registeredAddress" placeholder="请输入户籍地址" :disabled="dialogMode === 'view'" />
            </div>
          <div class="form-item">
            <label><span class="required">*</span>现居地址：</label>
            <input v-model="formData.address" placeholder="请输入现居地址" :disabled="dialogMode === 'view'" />
            </div>
            </div>
        <div class="form-row">
          <div class="form-item">
            <label>联系电话：</label>
            <input v-model="formData.phone" placeholder="请输入联系电话" :disabled="dialogMode === 'view'" />
              </div>
          <div class="form-item">
            <label><span class="required">*</span>学校名称：</label>
            <input v-model="formData.schoolName" placeholder="请输入学校名称" :disabled="dialogMode === 'view'" />
            </div>
          </div>
            <div class="form-row">
          <div class="form-item">
            <label><span class="required">*</span>年级：</label>
            <select v-model="formData.grade" :disabled="dialogMode === 'view'">
              <option value="一年级">一年级</option>
              <option value="二年级">二年级</option>
              <option value="三年级">三年级</option>
              <option value="四年级">四年级</option>
              <option value="五年级">五年级</option>
              <option value="六年级">六年级</option>
              <option value="七年级">七年级</option>
              <option value="八年级">八年级</option>
              <option value="九年级">九年级</option>
                </select>
              </div>
          <div class="form-item">
            <label>班级：</label>
            <input v-model="formData.className" placeholder="请输入班级" :disabled="dialogMode === 'view'" />
            </div>
        </div>
            <div class="form-row">
          <div class="form-item">
            <label><span class="required">*</span>监护人姓名：</label>
            <input v-model="formData.guardianName" placeholder="请输入监护人姓名" :disabled="dialogMode === 'view'" />
              </div>
          <div class="form-item">
            <label><span class="required">*</span>监护人关系：</label>
            <select v-model="formData.guardianRelation" :disabled="dialogMode === 'view'">
              <option value="爷爷">爷爷</option>
              <option value="奶奶">奶奶</option>
              <option value="外公">外公</option>
              <option value="外婆">外婆</option>
              <option value="其他">其他</option>
            </select>
              </div>
            </div>
            <div class="form-row">
          <div class="form-item">
            <label><span class="required">*</span>监护人电话：</label>
            <input v-model="formData.guardianPhone" placeholder="请输入监护人电话" :disabled="dialogMode === 'view'" />
              </div>
          <div class="form-item">
            <label>父亲姓名：</label>
            <input v-model="formData.fatherName" placeholder="请输入父亲姓名" :disabled="dialogMode === 'view'" />
              </div>
            </div>
            <div class="form-row">
          <div class="form-item">
            <label>父亲电话：</label>
            <input v-model="formData.fatherPhone" placeholder="请输入父亲电话" :disabled="dialogMode === 'view'" />
              </div>
          <div class="form-item">
            <label>父亲外出地点：</label>
            <input v-model="formData.fatherLocation" placeholder="请输入父亲外出地点" :disabled="dialogMode === 'view'" />
              </div>
            </div>
        <div class="form-row">
          <div class="form-item">
            <label>母亲姓名：</label>
            <input v-model="formData.motherName" placeholder="请输入母亲姓名" :disabled="dialogMode === 'view'" />
            </div>
          <div class="form-item">
            <label>母亲电话：</label>
            <input v-model="formData.motherPhone" placeholder="请输入母亲电话" :disabled="dialogMode === 'view'" />
            </div>
          </div>
            <div class="form-row">
          <div class="form-item">
            <label>母亲外出地点：</label>
            <input v-model="formData.motherLocation" placeholder="请输入母亲外出地点" :disabled="dialogMode === 'view'" />
              </div>
          <div class="form-item">
            <label><span class="required">*</span>关注等级：</label>
            <select v-model="formData.attentionLevel" :disabled="dialogMode === 'view'">
              <option value="高">高关注</option>
              <option value="中">中关注</option>
              <option value="低">低关注</option>
              </select>
            </div>
              </div>
        <div class="form-item">
          <label>备注：</label>
          <textarea v-model="formData.remarks" placeholder="请输入备注信息" rows="3" :disabled="dialogMode === 'view'"></textarea>
              </div>
            </div>
      <div class="dialog-footer">
        <button @click="closeDialog" class="btn-secondary">取消</button>
        <button v-if="dialogMode !== 'view'" @click="handleSubmit" class="btn-primary">保存</button>
          </div>
              </div>
              </div>
            </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { Users, UserPlus, AlertTriangle, Heart, School, X } from 'lucide-vue-next';
import leftBehindChildAPI from '@/api/village-management/leftBehindChild.js';
import { useUserStore } from '@/store/user';

const userStore = useUserStore();

// 统计数据
const stats = ref({
  totalCount: 0,
  schoolCount: 0,
  riskCount: 0,
  guardianCount: 0
});

// 年龄分布数据（从API加载）
const ageDistribution = ref([])

// 年龄分布颜色映射
const ageColors = {
  '6岁以下': '#3498db',
  '6-8岁': '#2ecc71',
  '9-11岁': '#9b59b6',
  '12-14岁': '#f39c12',
  '15岁以上': '#e74c3c'
}

const ageDistributionPieSlices = computed(() => {
  const total = stats.value.totalCount || 1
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
    return { path, color: item.color || ageColors[item.label] || '#999999' }
  })
})

const hoveredAgeSlice = ref(null)

// 年级分布数据（从API加载）
const gradeDistribution = ref([])

// 年级分布颜色映射
const gradeColors = {
  '一年级': '#e74c3c',
  '二年级': '#f39c12',
  '三年级': '#3498db',
  '四年级': '#2ecc71',
  '五年级': '#9b59b6',
  '六年级': '#1abc9c',
  '七年级': '#34495e',
  '八年级': '#e67e22',
  '九年级': '#95a5a6'
}

const gradeDistributionBars = computed(() => {
  const data = gradeDistribution.value
  if (data.length === 0) return []
  const maxValue = Math.max(...data.map(d => d.value), 1)
  
  // 图表区域设置
  const chartWidth = 340
  const chartHeight = 150
  const chartStartX = 30
  const chartStartY = 50
  
  // 计算柱子宽度和间距
  const barCount = data.length
  const totalSpacing = 60
  const availableWidth = chartWidth - totalSpacing
  const barWidth = Math.floor(availableWidth / barCount)
  const spacing = Math.floor(totalSpacing / (barCount + 1))
  
  return data.map((item, index) => {
    const height = (item.value / maxValue) * chartHeight
    const x = chartStartX + spacing + index * (barWidth + spacing)
    const y = chartStartY + chartHeight - height
    
    return {
      x,
      y,
      width: barWidth,
      height: Math.max(height, 2),
      value: item.value,
      label: item.label,
      color: item.color || gradeColors[item.label] || '#999999'
    }
  })
})

const hoveredGradeBar = ref(null)

// 搜索表单
const searchForm = ref({
  name: '',
  address: '',
  grade: '',
  attentionLevel: ''
})

// 表格数据
const loading = ref(false)
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(10)
const tableData = ref([])

// 搜索处理
const handleSearch = () => {
  currentPage.value = 1
  loadChildren()
}

// 重置搜索
const handleReset = () => {
  searchForm.value = {
    name: '',
    address: '',
    grade: '',
    attentionLevel: ''
  }
  currentPage.value = 1
  loadChildren()
}

// 加载儿童数据
const loadChildren = async () => {
  try {
    loading.value = true
    console.log('加载留守儿童数据', searchForm.value)
    
    const params = {
      page: currentPage.value,
      pageSize: pageSize.value,
      name: searchForm.value.name || undefined,
      address: searchForm.value.address || undefined,
      grade: searchForm.value.grade || undefined,
      attentionLevel: searchForm.value.attentionLevel || undefined,
      villageId: userStore.user?.villageId // 添加 villageId 参数
    }
    
    console.log('API请求参数:', params)
    const response = await leftBehindChildAPI.getLeftBehindChildList(params)
    console.log('API响应:', response)
    
    if (response && response.data) {
      tableData.value = response.data.list || []
      total.value = response.data.total || 0
      console.log('加载成功，共', total.value, '条记录')
    } else {
      console.warn('API响应数据格式异常:', response)
      tableData.value = []
      total.value = 0
    }
  } catch (error) {
    console.error('加载留守儿童数据失败:', error)
    // 使用模拟数据作为降级方案
    const mockChildren = [
      {
        id: 1,
        name: '小明',
        age: 10,
    gender: '男',
        schoolName: '幸福小学',
        grade: '四年级',
        guardianName: '张爷爷',
        guardianPhone: '13812345678',
        attentionLevel: '中'
      }
    ]
    tableData.value = mockChildren
    total.value = mockChildren.length
  } finally {
    loading.value = false
  }
}

// 分页相关
const totalPages = computed(() => Math.ceil(total.value / pageSize.value) || 1)

// 分页操作
const prevPage = () => {
  if (currentPage.value > 1) {
    currentPage.value--
    loadChildren()
  }
}

const nextPage = () => {
  if (currentPage.value < totalPages.value) {
    currentPage.value++
    loadChildren()
  }
}

// 获取关注等级样式类
const getAttentionLevelClass = (level) => {
  switch (level) {
    case '高': return 'status-high'
    case '中': return 'status-medium'
    case '低': return 'status-low'
    default: return 'status-unknown'
  }
}

// 获取关注等级文本
const getAttentionLevelText = (level) => {
  switch (level) {
    case '高': return '高关注'
    case '中': return '中关注'
    case '低': return '低关注'
    default: return '未知'
  }
}

// 表格操作
const handleEdit = async (item) => {
  console.log('编辑儿童', item)
  try {
    const response = await leftBehindChildAPI.getLeftBehindChildById(item.id)
    if (response && response.data) {
      dialogMode.value = 'edit'
      formData.value = { ...response.data }
      dialogVisible.value = true
    } else {
      alert('获取详情失败')
    }
  } catch (error) {
    console.error('获取留守儿童详情失败:', error)
    alert('获取详情失败')
  }
}

const handleView = async (item) => {
  console.log('查看儿童', item)
  try {
    const response = await leftBehindChildAPI.getLeftBehindChildById(item.id)
    if (response && response.data) {
      dialogMode.value = 'view'
      formData.value = { ...response.data }
      dialogVisible.value = true
    } else {
      alert('获取详情失败')
    }
  } catch (error) {
    console.error('获取留守儿童详情失败:', error)
    alert('获取详情失败')
  }
}

const handleDelete = async (item) => {
  console.log('删除儿童', item)
  if (!confirm(`确定要删除儿童 ${item.name} 吗？`)) {
    return
  }
  
  try {
    const response = await leftBehindChildAPI.deleteLeftBehindChild(item.id)
    if (response && response.code === 200) {
      alert('删除成功')
      loadChildren()
      loadStatistics()
      loadAgeDistribution()
      loadGradeDistribution()
    } else {
      alert('删除失败: ' + (response.message || '未知错误'))
    }
  } catch (error) {
    console.error('删除留守儿童失败:', error)
    alert('删除失败')
  }
}

// 模态框相关
const dialogVisible = ref(false)
const dialogMode = ref('add')
const dialogTitle = computed(() => dialogMode.value === 'add' ? '新增留守儿童' : (dialogMode.value === 'edit' ? '编辑留守儿童' : '查看留守儿童'))

const formData = ref({
  id: null,
  name: '',
  gender: '男',
  birthdate: '',
  idNumber: '',
  registeredAddress: '',
  address: '',
  phone: '',
  schoolName: '',
  grade: '一年级',
  className: '',
  guardianName: '',
  guardianRelation: '爷爷',
  guardianPhone: '',
  fatherName: '',
  fatherPhone: '',
  fatherLocation: '',
  motherName: '',
  motherPhone: '',
  motherLocation: '',
  attentionLevel: '低',
  remarks: ''
})

// 模态框操作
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
    schoolName: '',
    grade: '一年级',
    className: '',
    guardianName: '',
    guardianRelation: '爷爷',
  guardianPhone: '',
  fatherName: '',
  fatherPhone: '',
    fatherLocation: '',
  motherName: '',
  motherPhone: '',
    motherLocation: '',
    attentionLevel: '低',
  remarks: ''
  }
  dialogVisible.value = true
}

const closeDialog = () => {
  dialogVisible.value = false
}

const handleSubmit = async () => {
  console.log('提交表单', formData.value)
  
  try {
    // 新增时自动设置 villageId
    if (dialogMode.value === 'add') {
      formData.value.villageId = userStore.user?.villageId;
    }
    
    let response
    if (dialogMode.value === 'add') {
      // 创建
      response = await leftBehindChildAPI.createLeftBehindChild(formData.value)
  } else {
      // 更新
      response = await leftBehindChildAPI.updateLeftBehindChild(formData.value.id, formData.value)
    }
    
    if (response && response.code === 200) {
      alert(dialogMode.value === 'add' ? '创建成功' : '更新成功')
      closeDialog()
      loadChildren()
      loadStatistics()
      loadAgeDistribution()
      loadGradeDistribution()
    } else {
      alert((dialogMode.value === 'add' ? '创建' : '更新') + '失败: ' + (response.message || '未知错误'))
    }
  } catch (error) {
    console.error('保存留守儿童数据失败:', error)
    alert('保存失败')
  }
}

// 加载统计信息
const loadStatistics = async () => {
  try {
    const response = await leftBehindChildAPI.getLeftBehindChildStatistics({
      villageId: userStore.user?.villageId
    })
    console.log('统计信息响应:', response)
    
    if (response && response.data) {
      stats.value.totalCount = response.data.totalCount ?? 0
      stats.value.schoolCount = response.data.schoolCount ?? 0
      stats.value.riskCount = response.data.riskCount ?? 0
      stats.value.guardianCount = response.data.guardianCount ?? 0
    } else {
      // 如果响应数据为空，重置为0
      stats.value.totalCount = 0
      stats.value.schoolCount = 0
      stats.value.riskCount = 0
      stats.value.guardianCount = 0
    }
  } catch (error) {
    console.error('加载统计信息失败:', error)
    // 发生错误时重置为0
    stats.value.totalCount = 0
    stats.value.schoolCount = 0
    stats.value.riskCount = 0
    stats.value.guardianCount = 0
  }
}

// 加载年龄分布数据
const loadAgeDistribution = async () => {
  try {
    const response = await leftBehindChildAPI.getAgeDistribution({
      villageId: userStore.user?.villageId
    })
    console.log('年龄分布响应:', response)
    
    if (response && response.data) {
      const total = stats.value.totalCount || 1
      // 为每个数据项添加颜色和确保百分比存在
      ageDistribution.value = response.data.map(item => ({
        ...item,
        color: item.color || ageColors[item.label] || '#999999',
        percentage: item.percentage !== undefined ? item.percentage : ((item.value || 0) / total * 100).toFixed(1)
      }))
    }
  } catch (error) {
    console.error('加载年龄分布失败:', error)
    ageDistribution.value = []
  }
}

// 加载年级分布数据
const loadGradeDistribution = async () => {
  try {
    const response = await leftBehindChildAPI.getGradeDistribution({
      villageId: userStore.user?.villageId
    })
    console.log('年级分布响应:', response)
    
    if (response && response.data) {
      const total = stats.value.totalCount || 1
      // 为每个数据项添加颜色和确保百分比存在
      gradeDistribution.value = response.data.map(item => ({
        ...item,
        color: item.color || gradeColors[item.label] || '#999999',
        percentage: item.percentage !== undefined ? item.percentage : ((item.value || 0) / total * 100).toFixed(1)
      }))
    }
  } catch (error) {
    console.error('加载年级分布失败:', error)
    gradeDistribution.value = []
  }
}

onMounted(async () => {
  // 先加载统计信息
  await loadStatistics()

  // 加载分布数据
  await Promise.all([
    loadAgeDistribution(),
    loadGradeDistribution()
  ])

  // 加载儿童数据
  loadChildren()

  console.log('留守儿童管理页面加载完成')
})
</script>

<style scoped>
/* 管理容器 */
.management-container {
  padding: 20px;
  background: #f5f5f5;
  min-height: 100vh;
}

/* 页面头部 */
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

.header-actions {
  display: flex;
  gap: 10px;
}

/* 统计卡片网格 */
.stats-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
  margin-bottom: 20px;
}

.stat-card {
  background: white;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  align-items: center;
  gap: 15px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  transition: transform 0.2s;
}

.stat-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.15);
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
  font-size: 28px;
  font-weight: bold;
  color: #333;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 14px;
  color: #666;
}

/* 图表网格 */
.charts-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
  margin-bottom: 20px;
}

.chart-card {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.chart-title {
  font-size: 16px;
  font-weight: bold;
  color: #333;
  margin-bottom: 15px;
  text-align: center;
}

.pie-chart-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 20px;
}

.pie-chart {
  width: 200px;
  height: 200px;
}

.pie-slice {
  cursor: pointer;
  transition: opacity 0.3s;
}

.pie-slice-hover {
  opacity: 0.8;
}

.pie-legend {
  display: flex;
  flex-direction: column;
  gap: 10px;
  width: 100%;
}

.legend-item {
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 14px;
}

.legend-color {
  width: 12px;
  height: 12px;
  border-radius: 2px;
}

.legend-label {
  flex: 1;
  color: #333;
}

.legend-value {
  color: #666;
  font-weight: bold;
}

.bar-chart-container {
  display: flex;
  justify-content: center;
  align-items: center;
}

.bar-chart {
  width: 100%;
  height: 250px;
}

.bar {
  cursor: pointer;
  transition: opacity 0.3s;
}

.bar-hover {
  opacity: 0.8;
}

.bar-value {
  font-size: 12px;
  font-weight: bold;
  fill: #333;
}

.bar-label {
  font-size: 12px;
  fill: #666;
}

/* 搜索栏 */
.search-bar {
  background: white;
  border-radius: 8px;
  padding: 20px;
  margin-bottom: 20px;
  display: flex;
  flex-wrap: wrap;
  gap: 15px;
  align-items: center;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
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
  padding: 8px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
  min-width: 150px;
}

.search-item input:focus,
.search-item select:focus {
  outline: none;
  border-color: #4a90e2;
}

.btn-search,
.btn-reset {
  padding: 8px 20px;
  border: none;
  border-radius: 4px;
  font-size: 14px;
  cursor: pointer;
  transition: background 0.3s;
}

.btn-search {
  background: #4a90e2;
  color: white;
}

.btn-search:hover {
  background: #357abd;
}

.btn-reset {
  background: #f5f5f5;
  color: #333;
}

.btn-reset:hover {
  background: #e0e0e0;
}

/* 表格容器 */
.table-container {
  background: white;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  margin-bottom: 20px;
}

.data-table {
  width: 100%;
  border-collapse: collapse;
}

.data-table thead {
  background: #f8f9fa;
}

.data-table th {
  padding: 12px;
  text-align: left;
  font-weight: bold;
  color: #333;
  border-bottom: 2px solid #dee2e6;
}

.data-table td {
  padding: 12px;
  border-bottom: 1px solid #dee2e6;
  color: #666;
}

.data-table tbody tr:hover {
  background: #f8f9fa;
}

.loading-cell,
.empty-cell {
  text-align: center;
  padding: 40px;
}

.loading-spinner {
  color: #4a90e2;
}

.empty-state p {
  color: #999;
  margin: 5px 0;
}

.action-cell {
  display: flex;
  gap: 10px;
}

.btn-link {
  background: none;
  border: none;
  color: #4a90e2;
  cursor: pointer;
  font-size: 14px;
  padding: 4px 8px;
  border-radius: 4px;
  transition: background 0.3s;
}

.btn-link:hover {
  background: #e3f2fd;
}

.btn-link.danger {
  color: #e74c3c;
}

.btn-link.danger:hover {
  background: #ffebee;
}

.status-high {
  padding: 4px 8px;
  border-radius: 4px;
  background: #ffebee;
  color: #c62828;
  font-size: 12px;
}

.status-medium {
  padding: 4px 8px;
  border-radius: 4px;
  background: #fff3e0;
  color: #f57c00;
  font-size: 12px;
}

.status-low {
  padding: 4px 8px;
  border-radius: 4px;
  background: #e8f5e9;
  color: #388e3c;
  font-size: 12px;
}

.status-unknown {
  padding: 4px 8px;
  border-radius: 4px;
  background: #f5f5f5;
  color: #999;
  font-size: 12px;
}

/* 分页 */
.pagination {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: white;
  padding: 15px 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.pagination-controls {
  display: flex;
  gap: 15px;
  align-items: center;
}

.pagination-controls button {
  padding: 6px 15px;
  border: 1px solid #ddd;
  border-radius: 4px;
  background: white;
  cursor: pointer;
  transition: all 0.3s;
}

.pagination-controls button:hover:not(:disabled) {
  background: #4a90e2;
  color: white;
  border-color: #4a90e2;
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
}

.dialog-content {
  background: white;
  border-radius: 8px;
  width: 90%;
  max-width: 800px;
  max-height: 90vh;
  overflow-y: auto;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.3);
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
  color: #666;
  padding: 5px;
  border-radius: 4px;
  transition: background 0.3s;
}

.btn-close:hover {
  background: #f5f5f5;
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

.form-item {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.form-item label {
  font-size: 14px;
  color: #333;
  font-weight: 500;
}

.required {
  color: #e74c3c;
}

.form-item input,
.form-item select,
.form-item textarea {
  padding: 8px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
  transition: border-color 0.3s;
}

.form-item input:focus,
.form-item select:focus,
.form-item textarea:focus {
  outline: none;
  border-color: #4a90e2;
}

.form-item input:disabled,
.form-item select:disabled,
.form-item textarea:disabled {
  background: #f5f5f5;
  cursor: not-allowed;
}

.form-item textarea {
  resize: vertical;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  padding: 20px;
  border-top: 1px solid #dee2e6;
}

.btn-primary,
.btn-secondary {
  padding: 10px 20px;
  border: none;
  border-radius: 4px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s;
}

.btn-primary {
  background: #4a90e2;
  color: white;
}

.btn-primary:hover {
  background: #357abd;
}

.btn-secondary {
  background: #f5f5f5;
  color: #333;
}

.btn-secondary:hover {
  background: #e0e0e0;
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
  .stats-grid {
    grid-template-columns: 1fr;
}

  .search-bar {
    flex-direction: column;
    align-items: stretch;
  }

  .search-item {
    width: 100%;
  }
  
  .search-item input,
  .search-item select {
    width: 100%;
  }

  .form-row {
    grid-template-columns: 1fr;
  }

  .pagination {
    flex-direction: column;
    gap: 10px;
  }
  
  .action-cell {
    flex-direction: column;
  }
}
</style>