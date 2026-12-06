<template>
<div class="management-container">
  <div class="page-header">
    <h2 class="page-title">残疾人管理</h2>
    <div class="header-actions">
      <button @click="openAddDialog" class="btn-primary">
        <UserPlus :size="16" />
        新增残疾人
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
        <div class="stat-label">残疾人总数</div>
      </div>
    </div>
    <div class="stat-card">
      <div class="stat-icon" style="background: #f3e5f5;">
        <AlertTriangle :size="24" style="color: #7b1fa2;" />
      </div>
      <div class="stat-content">
        <div class="stat-value">{{ stats.criticalCount }}</div>
        <div class="stat-label">重点关注</div>
    </div>
      </div>
    <div class="stat-card">
      <div class="stat-icon" style="background: #e8f5e9;">
        <Heart :size="24" style="color: #388e3c;" />
    </div>
      <div class="stat-content">
        <div class="stat-value">{{ stats.subsidyCount }}</div>
        <div class="stat-label">享受补贴</div>
      </div>
    </div>
    <div class="stat-card">
      <div class="stat-icon" style="background: #fff3e0;">
        <Handshake :size="24" style="color: #f57c00;" />
  </div>
      <div class="stat-content">
        <div class="stat-value">{{ stats.employedCount }}</div>
        <div class="stat-label">已就业人数</div>
    </div>
            </div>
          </div>

  <!-- 图表区域 -->
  <div class="charts-grid">
    <div class="chart-card">
      <h3 class="chart-title">残疾类别分布</h3>
      <div class="pie-chart-container">
        <svg viewBox="0 0 200 200" class="pie-chart">
          <g v-for="(slice, index) in disabilityTypePieSlices" :key="index">
            <path
              :d="slice.path"
              :fill="slice.color"
              :class="{ 'pie-slice': true, 'pie-slice-hover': hoveredTypeSlice === index }"
              @mouseenter="hoveredTypeSlice = index"
              @mouseleave="hoveredTypeSlice = null"
            />
          </g>
        </svg>
        <div class="pie-legend">
          <div v-for="(item, index) in disabilityTypeDistribution" :key="index" class="legend-item">
            <span class="legend-color" :style="{ background: item.color }"></span>
            <span class="legend-label">{{ item.label }}</span>
            <span class="legend-value">{{ item.value }} ({{ item.percentage }}%)</span>
            </div>
          </div>
        </div>
      </div>
      
    <div class="chart-card">
      <h3 class="chart-title">残疾等级分布</h3>
      <div class="bar-chart-container">
        <svg viewBox="0 0 400 250" class="bar-chart">
          <g v-for="(bar, index) in disabilityLevelBars" :key="index">
            <rect
              :x="bar.x"
              :y="bar.y"
              :width="bar.width"
              :height="bar.height"
              :fill="bar.color"
              :class="{ 'bar': true, 'bar-hover': hoveredLevelBar === index }"
              @mouseenter="hoveredLevelBar = index"
              @mouseleave="hoveredLevelBar = null"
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
      <label>残疾类别：</label>
      <select v-model="searchForm.disabilityType">
        <option value="">全部</option>
        <option value="视力残疾">视力残疾</option>
        <option value="听力残疾">听力残疾</option>
        <option value="言语残疾">言语残疾</option>
        <option value="肢体残疾">肢体残疾</option>
        <option value="智力残疾">智力残疾</option>
        <option value="精神残疾">精神残疾</option>
        <option value="多重残疾">多重残疾</option>
      </select>
    </div>
    <div class="search-item">
      <label>残疾等级：</label>
      <select v-model="searchForm.disabilityLevel">
        <option value="">全部</option>
        <option value="一级">一级</option>
        <option value="二级">二级</option>
        <option value="三级">三级</option>
        <option value="四级">四级</option>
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
          <th>残疾类别</th>
          <th>残疾等级</th>
          <th>残疾证号</th>
          <th>联系电话</th>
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
          <td>{{ item.disabilityType }}</td>
          <td>{{ item.disabilityLevel }}</td>
          <td>{{ item.disabilityCardNumber || '无' }}</td>
          <td>{{ item.phone || '无' }}</td>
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
            <label><span class="required">*</span>残疾类别：</label>
            <select v-model="formData.disabilityType">
                  <option value="视力残疾">视力残疾</option>
                  <option value="听力残疾">听力残疾</option>
                  <option value="言语残疾">言语残疾</option>
                  <option value="肢体残疾">肢体残疾</option>
                  <option value="智力残疾">智力残疾</option>
                  <option value="精神残疾">精神残疾</option>
                  <option value="多重残疾">多重残疾</option>
                </select>
              </div>
        </div>
        <div class="form-row">
          <div class="form-item">
            <label><span class="required">*</span>残疾等级：</label>
            <select v-model="formData.disabilityLevel">
                  <option value="一级">一级</option>
                  <option value="二级">二级</option>
                  <option value="三级">三级</option>
                  <option value="四级">四级</option>
                </select>
              </div>
          <div class="form-item">
            <label>残疾证号：</label>
            <input v-model="formData.disabilityCardNumber" placeholder="请输入残疾证号" />
            </div>
            </div>
        <div class="form-row">
          <div class="form-item">
            <label><span class="required">*</span>自理能力：</label>
            <select v-model="formData.selfCare">
                <option value="完全自理">完全自理</option>
                <option value="部分自理">部分自理</option>
                <option value="完全不能自理">完全不能自理</option>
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
            <label>帮扶责任人：</label>
            <input v-model="formData.supportPerson" placeholder="请输入帮扶责任人" />
              </div>
          <div class="form-item">
            <label>责任人电话：</label>
            <input v-model="formData.supportPersonPhone" placeholder="请输入责任人电话" />
              </div>
            </div>
        <div class="form-item">
          <label>备注：</label>
          <textarea v-model="formData.remarks" placeholder="请输入备注信息" rows="3"></textarea>
              </div>
              </div>
      <div class="dialog-footer">
        <button @click="closeDialog" class="btn-secondary">取消</button>
        <button @click="handleSubmit" class="btn-primary">保存</button>
            </div>
    </div>
  </div>
</div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { Users, UserPlus, AlertTriangle, Heart, Handshake, X } from 'lucide-vue-next';
import disabledPersonAPI from '@/api/village-management/disabledPerson.js';
import { useUserStore } from '@/store/user';

const userStore = useUserStore();

// 统计数据
const stats = ref({
  totalCount: 0,
  countTrend: 0,
  criticalCount: 0,
  subsidyCount: 0,
  subsidyRate: 0,
  employedCount: 0,
  employedRate: 0
});

// 残疾类别分布数据（从API加载）
const disabilityTypeDistribution = ref([])

// 残疾类别颜色映射
const disabilityTypeColors = {
  '视力残疾': '#3498db',
  '听力残疾': '#2ecc71',
  '言语残疾': '#9b59b6',
  '肢体残疾': '#f39c12',
  '智力残疾': '#e74c3c',
  '精神残疾': '#1abc9c',
  '多重残疾': '#34495e'
}

const disabilityTypePieSlices = computed(() => {
  const total = stats.value.totalCount || 1
  let currentAngle = -90
  return disabilityTypeDistribution.value.map(item => {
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
    return { path, color: item.color || disabilityTypeColors[item.label] || '#999999' }
  })
})

const hoveredTypeSlice = ref(null)

// 残疾等级分布数据（从API加载）
const disabilityLevelDistribution = ref([])

// 残疾等级颜色映射
const disabilityLevelColors = {
  '一级': '#e74c3c',
  '二级': '#f39c12',
  '三级': '#3498db',
  '四级': '#2ecc71'
}

const disabilityLevelBars = computed(() => {
  const data = disabilityLevelDistribution.value
  if (data.length === 0) return []
  const maxValue = Math.max(...data.map(d => d.value), 1)
  
  // 图表区域设置
  const chartWidth = 340  // SVG宽度400，左右各留30px边距
  const chartHeight = 150
  const chartStartX = 30
  const chartStartY = 50
  
  // 计算柱子宽度和间距，使四个柱子均匀分布
  const barCount = data.length
  const totalSpacing = 60  // 增加总间距，从20增加到60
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
      height: Math.max(height, 2), // 最小高度2px，确保可见
      value: item.value,
      label: item.label,
      color: item.color || disabilityLevelColors[item.label] || '#999999'
    }
  })
})

const hoveredLevelBar = ref(null)

// 搜索表单
const searchForm = ref({
  name: '',
  address: '',
  disabilityType: '',
  disabilityLevel: '',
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
  loadPersons()
}

// 重置搜索
const handleReset = () => {
  searchForm.value = {
    name: '',
    address: '',
    disabilityType: '',
    disabilityLevel: '',
    attentionLevel: ''
  }
  currentPage.value = 1
  loadPersons()
}

// 加载残疾人数据
const loadPersons = async () => {
  try {
    loading.value = true
    console.log('加载残疾人数据', searchForm.value)
    
    const params = {
      page: currentPage.value,
      pageSize: pageSize.value,
      name: searchForm.value.name || undefined,
      address: searchForm.value.address || undefined,
      disabilityType: searchForm.value.disabilityType || undefined,
      disabilityLevel: searchForm.value.disabilityLevel || undefined,
      attentionLevel: searchForm.value.attentionLevel || undefined,
      villageId: userStore.user?.villageId // 添加 villageId 参数
    }
    
    console.log('API请求参数:', params)
    const response = await disabledPersonAPI.getDisabledPersonList(params)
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
    console.error('加载残疾人数据失败:', error)
    // 使用模拟数据作为降级方案
    const mockPersons = [
      { id: 1, name: '张大明', gender: '男', age: 45, disabilityType: '肢体残疾', disabilityLevel: '二级', disabilityCardNumber: 'CJ330102123456', phone: '13812345678', attentionLevel: '中' },
      { id: 2, name: '李小红', gender: '女', age: 38, disabilityType: '视力残疾', disabilityLevel: '一级', disabilityCardNumber: 'CJ330102234567', phone: '13723456789', attentionLevel: '高' }
    ]
    tableData.value = mockPersons
    total.value = mockPersons.length
  } finally {
    loading.value = false
  }
}

// 分页相关
const totalPages = computed(() => Math.ceil(total.value / pageSize.value))

// 分页操作
const prevPage = () => {
  if (currentPage.value > 1) {
    currentPage.value--
    loadPersons()
  }
}

const nextPage = () => {
  if (currentPage.value < totalPages.value) {
    currentPage.value++
    loadPersons()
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

// 表格操作
const handleEdit = async (item) => {
  console.log('编辑残疾人', item)
  try {
    const response = await disabledPersonAPI.getDisabledPersonById(item.id)
    if (response && response.data) {
      dialogMode.value = 'edit'
      formData.value = { ...response.data }
      dialogVisible.value = true
    } else {
      alert('获取详情失败')
    }
  } catch (error) {
    console.error('获取残疾人详情失败:', error)
    alert('获取详情失败')
  }
}

const handleView = async (item) => {
  console.log('查看残疾人', item)
  try {
    const response = await disabledPersonAPI.getDisabledPersonById(item.id)
    if (response && response.data) {
      dialogMode.value = 'view'
      formData.value = { ...response.data }
      dialogVisible.value = true
    } else {
      alert('获取详情失败')
    }
  } catch (error) {
    console.error('获取残疾人详情失败:', error)
    alert('获取详情失败')
  }
}

const handleDelete = async (item) => {
  console.log('删除残疾人', item)
  if (!confirm(`确定要删除残疾人 ${item.name} 吗？`)) {
    return
  }
  
  try {
    const response = await disabledPersonAPI.deleteDisabledPerson(item.id)
    if (response && response.code === 200) {
      alert('删除成功')
      loadPersons()
      loadStatistics()
      loadDisabilityTypeDistribution()
      loadDisabilityLevelDistribution()
    } else {
      alert('删除失败: ' + (response.message || '未知错误'))
    }
  } catch (error) {
    console.error('删除残疾人失败:', error)
    alert('删除失败')
  }
}

// 模态框相关
const dialogVisible = ref(false)
const dialogMode = ref('add')
const dialogTitle = computed(() => dialogMode.value === 'add' ? '新增残疾人' : (dialogMode.value === 'edit' ? '编辑残疾人' : '查看残疾人'))

const formData = ref({
  id: null,
  name: '',
  gender: '男',
  birthdate: '',
  idNumber: '',
  registeredAddress: '',
  address: '',
  phone: '',
  disabilityType: '肢体残疾',
  disabilityLevel: '二级',
  disabilityCardNumber: '',
  selfCare: '完全自理',
  attentionLevel: '低',
  supportPerson: '',
  supportPersonPhone: '',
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
    disabilityType: '肢体残疾',
    disabilityLevel: '二级',
    disabilityCardNumber: '',
    selfCare: '完全自理',
    attentionLevel: '低',
    supportPerson: '',
    supportPersonPhone: '',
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
      response = await disabledPersonAPI.createDisabledPerson(formData.value)
    } else {
      // 更新
      response = await disabledPersonAPI.updateDisabledPerson(formData.value.id, formData.value)
    }
    
    if (response && response.code === 200) {
      alert(dialogMode.value === 'add' ? '创建成功' : '更新成功')
      closeDialog()
      loadPersons()
      loadStatistics()
      loadDisabilityTypeDistribution()
      loadDisabilityLevelDistribution()
    } else {
      alert((dialogMode.value === 'add' ? '创建' : '更新') + '失败: ' + (response.message || '未知错误'))
    }
  } catch (error) {
    console.error('保存残疾人数据失败:', error)
    alert('保存失败')
  }
}

// 获取关注等级文本
const getAttentionLevelText = (level) => {
  switch (level) {
    case '高': return '高关注';
    case '中': return '中关注';
    case '低': return '低关注';
    default: return '未知';
  }
};


// 加载统计信息
const loadStatistics = async () => {
  try {
    const response = await disabledPersonAPI.getDisabledPersonStatistics({
      villageId: userStore.user?.villageId
    })
    console.log('统计信息响应:', response)
    
    if (response && response.data) {
      stats.value.totalCount = response.data.totalCount ?? 0
      stats.value.criticalCount = response.data.criticalCount ?? 0
      stats.value.subsidyCount = response.data.subsidyCount ?? 0
      stats.value.employedCount = response.data.employedCount ?? 0
    } else {
      // 如果响应数据为空，重置为0
      stats.value.totalCount = 0
      stats.value.criticalCount = 0
      stats.value.subsidyCount = 0
      stats.value.employedCount = 0
    }
  } catch (error) {
    console.error('加载统计信息失败:', error)
    // 发生错误时重置为0
    stats.value.totalCount = 0
    stats.value.criticalCount = 0
    stats.value.subsidyCount = 0
    stats.value.employedCount = 0
  }
}

// 加载残疾类别分布数据
const loadDisabilityTypeDistribution = async () => {
  try {
    const response = await disabledPersonAPI.getDisabilityTypeDistribution({
      villageId: userStore.user?.villageId
    })
    console.log('残疾类别分布响应:', response)
    
    if (response && response.data) {
      const total = stats.value.totalCount || 1
      // 为每个数据项添加颜色和确保百分比存在
      disabilityTypeDistribution.value = response.data.map(item => ({
        ...item,
        color: disabilityTypeColors[item.label] || '#999999',
        percentage: item.percentage !== undefined ? item.percentage : ((item.value || 0) / total * 100).toFixed(1)
      }))
    }
  } catch (error) {
    console.error('加载残疾类别分布失败:', error)
    disabilityTypeDistribution.value = []
  }
}

// 加载残疾等级分布数据
const loadDisabilityLevelDistribution = async () => {
  try {
    const response = await disabledPersonAPI.getDisabilityLevelDistribution({
      villageId: userStore.user?.villageId
    })
    console.log('残疾等级分布响应:', response)
    
    if (response && response.data) {
      const total = stats.value.totalCount || 1
      // 为每个数据项添加颜色和确保百分比存在
      disabilityLevelDistribution.value = response.data.map(item => ({
        ...item,
        color: disabilityLevelColors[item.label] || '#999999',
        percentage: item.percentage !== undefined ? item.percentage : ((item.value || 0) / total * 100).toFixed(1)
      }))
    }
  } catch (error) {
    console.error('加载残疾等级分布失败:', error)
    disabilityLevelDistribution.value = []
  }
}


onMounted(async () => {
  // 先加载统计信息（用于分布数据的百分比计算）
  await loadStatistics()

  // 加载分布数据
  await Promise.all([
    loadDisabilityTypeDistribution(),
    loadDisabilityLevelDistribution()
  ])

  // 加载残疾人数据
  loadPersons();

  console.log('残疾人管理页面加载完成');
});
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
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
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
  background: #3182ce;
  color: white;
  border: none;
  border-radius: 6px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s;
}

.btn-primary:hover {
  background: #2c5aa0;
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
  padding: 20px;
  border-radius: 8px;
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
}

.stat-content {
  flex: 1;
}

.stat-value {
  font-size: 24px;
  font-weight: 700;
  color: #1a202c;
  margin-bottom: 4px;
}

.stat-label {
  font-size: 14px;
  color: #718096;
}

/* 图表网格 */
.charts-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(400px, 1fr));
  gap: 20px;
  margin-bottom: 24px;
}

.chart-card {
  background: white;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.chart-title {
  font-size: 16px;
  font-weight: 600;
  color: #1a202c;
  margin-bottom: 16px;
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
}

.pie-slice {
  cursor: pointer;
  transition: opacity 0.2s;
}

.pie-slice:hover,
.pie-slice-hover {
  opacity: 0.8;
}

.pie-legend {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.legend-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
}

.legend-color {
  width: 12px;
  height: 12px;
  border-radius: 2px;
}

.legend-label {
  flex: 1;
  color: #4a5568;
}

.legend-value {
  color: #718096;
  font-weight: 500;
}

/* 柱状图容器 */
.bar-chart-container {
  display: flex;
  justify-content: center;
  align-items: center;
}

.bar-chart {
  width: 400px;
  height: 250px;
}

.bar {
  cursor: pointer;
  transition: opacity 0.2s;
}

.bar:hover,
.bar-hover {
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
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  margin-bottom: 20px;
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
  white-space: nowrap;
}

.search-item input,
.search-item select {
  padding: 8px 12px;
  border: 1px solid #e2e8f0;
  border-radius: 6px;
  font-size: 14px;
  min-width: 120px;
}

.search-item input:focus,
.search-item select:focus {
  outline: none;
  border-color: #3182ce;
  box-shadow: 0 0 0 3px rgba(49, 130, 206, 0.1);
}

.btn-search,
.btn-reset {
  padding: 8px 16px;
  border: none;
  border-radius: 6px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s;
}

.btn-search {
  background: #3182ce;
  color: white;
}

.btn-search:hover {
  background: #2c5aa0;
}

.btn-reset {
  background: #e2e8f0;
  color: #4a5568;
}

.btn-reset:hover {
  background: #cbd5e0;
}

/* 表格容器 */
.table-container {
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  overflow: hidden;
  margin-bottom: 20px;
}

.data-table {
  width: 100%;
  border-collapse: collapse;
}

.data-table th,
.data-table td {
  padding: 12px 16px;
  text-align: left;
  border-bottom: 1px solid #e2e8f0;
}

.data-table th {
  background: #f7fafc;
  font-weight: 600;
  color: #2d3748;
  font-size: 14px;
}

.data-table td {
  font-size: 14px;
  color: #4a5568;
}

.data-table tr:hover {
  background: #f7fafc;
}

.action-cell {
  display: flex;
  gap: 8px;
}

.btn-link {
  padding: 4px 8px;
  border: none;
  background: none;
  color: #3182ce;
  font-size: 12px;
  cursor: pointer;
  border-radius: 4px;
  transition: all 0.2s;
}

.btn-link:hover {
  background: #ebf8ff;
}

.btn-link.danger {
  color: #e53e3e;
}

.btn-link.danger:hover {
  background: #fed7d7;
}

/* 状态标签 */
.status-high {
  background: #fed7d7;
  color: #c53030;
  padding: 2px 8px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
}

.status-medium {
  background: #fef5e7;
  color: #dd6b20;
  padding: 2px 8px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
}

.status-low {
  background: #c6f6d5;
  color: #38a169;
  padding: 2px 8px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
}

.status-unknown {
  background: #e2e8f0;
  color: #718096;
  padding: 2px 8px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
}

/* 加载和空状态 */
.loading-cell,
.empty-cell {
  text-align: center;
  padding: 40px;
}

.loading-spinner {
  color: #718096;
  font-size: 14px;
}

.empty-state {
  color: #718096;
}

.empty-state p {
  margin: 4px 0;
}

/* 分页 */
.pagination {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: white;
  padding: 16px 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.pagination-controls {
  display: flex;
  align-items: center;
  gap: 12px;
}

.pagination-controls button {
  padding: 6px 12px;
  border: 1px solid #e2e8f0;
  background: white;
  color: #4a5568;
  border-radius: 6px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s;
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
}

.dialog-content {
  background: white;
  border-radius: 8px;
  width: 90%;
  max-width: 600px;
  max-height: 90vh;
  overflow-y: auto;
  box-shadow: 0 10px 25px rgba(0, 0, 0, 0.2);
}

.dialog-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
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
  transition: all 0.2s;
}

.btn-close:hover {
  background: #f7fafc;
  color: #4a5568;
}

.dialog-body {
  padding: 20px;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
  padding: 20px;
  border-top: 1px solid #e2e8f0;
}

.btn-secondary {
  padding: 8px 16px;
  border: 1px solid #e2e8f0;
  background: white;
  color: #4a5568;
  border-radius: 6px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s;
}

.btn-secondary:hover {
  background: #f7fafc;
  border-color: #cbd5e0;
}

/* 表单 */
.form-row {
  display: flex;
  gap: 16px;
  margin-bottom: 16px;
}

.form-item {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.form-item label {
  font-size: 14px;
  font-weight: 500;
  color: #4a5568;
}

.required {
  color: #e53e3e;
}

.form-item input,
.form-item select,
.form-item textarea {
  padding: 8px 12px;
  border: 1px solid #e2e8f0;
  border-radius: 6px;
  font-size: 14px;
  transition: all 0.2s;
}

.form-item input:focus,
.form-item select:focus,
.form-item textarea:focus {
  outline: none;
  border-color: #3182ce;
  box-shadow: 0 0 0 3px rgba(49, 130, 206, 0.1);
}

.form-item textarea {
  resize: vertical;
  min-height: 80px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .management-container {
    padding: 12px;
  }

  .page-header {
    flex-direction: column;
    gap: 16px;
    align-items: stretch;
  }

  .stats-grid {
    grid-template-columns: 1fr;
    gap: 16px;
  }

  .charts-grid {
    grid-template-columns: 1fr;
    gap: 16px;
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
    min-width: auto;
  }

  .form-row {
    flex-direction: column;
    gap: 12px;
  }

  .pagination {
    flex-direction: column;
    gap: 12px;
  }

  .pagination-controls {
    justify-content: center;
  }

  .dialog-content {
    width: 95%;
    margin: 20px;
  }
}

@media (max-width: 480px) {
  .stat-card {
    flex-direction: column;
    text-align: center;
  }

  .pie-chart-container {
    flex-direction: column;
    text-align: center;
  }

  .data-table {
    font-size: 12px;
  }

  .data-table th,
  .data-table td {
    padding: 8px 12px;
  }
}
</style>


