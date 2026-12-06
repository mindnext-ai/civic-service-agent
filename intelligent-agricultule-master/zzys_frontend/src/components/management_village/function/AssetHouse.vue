<template>
  <div class="management-container">
  <div class="page-header">
    <h2 class="page-title">房屋登记</h2>
    <div class="header-actions">
        <button @click="openAddDialog" class="btn-primary">
          <HomePlus :size="16" />
          新增房屋
      </button>
    </div>
  </div>

    <div class="stats-grid">
      <div class="stat-card">
        <div class="stat-icon" style="background: #e3f2fd;">
          <Home :size="24" style="color: #2c5282;" />
      </div>
        <div class="stat-content">
          <div class="stat-value">{{ statistics.totalHouses }}</div>
          <div class="stat-label">房屋总数</div>
      </div>
    </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #f3e5f5;">
          <Ruler :size="24" style="color: #7b1fa2;" />
      </div>
        <div class="stat-content">
          <div class="stat-value">{{ statistics.averageArea }}</div>
          <div class="stat-label">平均建筑面积(㎡)</div>
    </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #e8f5e9;">
          <ShieldAlert :size="24" style="color: #388e3c;" />
    </div>
        <div class="stat-content">
          <div class="stat-value">{{ statistics.dangerousCount }}</div>
          <div class="stat-label">危房数量</div>
      </div>
    </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #fff3e0;">
          <Coins :size="24" style="color: #f57c00;" />
  </div>
        <div class="stat-content">
          <div class="stat-value">{{ statistics.totalValue.toLocaleString() }}</div>
          <div class="stat-label">估值总额(万元)</div>
          </div>
        </div>
      </div>
      
    <div class="charts-grid">
      <div class="chart-card">
        <h3 class="chart-title">用途分布</h3>
        <div class="pie-chart-container">
          <svg viewBox="0 0 200 200" class="pie-chart">
            <g v-for="(slice, index) in typePieSlices" :key="index">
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
            <div v-for="(item, index) in typeDistribution" :key="index" class="legend-item">
              <span class="legend-color" :style="{ background: item.color }"></span>
              <span class="legend-label">{{ item.label }}</span>
              <span class="legend-value">{{ item.value }} ({{ item.percentage }}%)</span>
        </div>
      </div>
    </div>
  </div>

      <div class="chart-card">
        <h3 class="chart-title">结构分布</h3>
        <div class="bar-chart-container">
          <svg viewBox="0 0 400 250" class="bar-chart">
            <g v-for="(bar, index) in structureBars" :key="index">
              <rect
                :x="bar.x"
                :y="bar.y"
                :width="bar.width"
                :height="bar.height"
                :fill="bar.color"
                :class="{ 'bar': true, 'bar-hover': hoveredStructureBar === index }"
                @mouseenter="hoveredStructureBar = index"
                @mouseleave="hoveredStructureBar = null"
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

    <div class="search-bar">
      <div class="search-item">
        <label>房屋地址：</label>
        <input v-model="searchForm.address" placeholder="请输入房屋地址" />
    </div>
      <div class="search-item">
        <label>户主姓名：</label>
        <input v-model="searchForm.owner" placeholder="请输入户主姓名" />
        </div>
      <div class="search-item">
        <label>用途：</label>
        <select v-model="searchForm.type">
          <option value="">全部</option>
          <option v-for="opt in houseTypes" :key="opt" :value="opt">{{ opt }}</option>
        </select>
        </div>
      <button @click="handleSearch" class="btn-search">查询</button>
      <button @click="handleReset" class="btn-reset">重置</button>
        </div>
        
    <div class="table-container">
      <table class="data-table">
      <thead>
        <tr>
            <th>房屋ID</th>
          <th>房屋地址</th>
          <th>户主</th>
          <th>用途</th>
          <th>建筑面积(㎡)</th>
            <th>结构</th>
          <th>建成年份</th>
          <th>层数</th>
            <th>估值(万元)</th>
            <th>状态</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
          <tr v-if="loading">
            <td colspan="11" class="loading-cell">
              <div class="loading-spinner">加载中...</div>
            </td>
          </tr>
          <tr v-else-if="tableData.length === 0">
            <td colspan="11" class="empty-cell">
              <div class="empty-state">
                <p>没有找到相关数据</p>
                <p v-if="!loading">请尝试调整搜索条件或联系管理员</p>
              </div>
            </td>
          </tr>
          <tr v-else v-for="item in tableData" :key="item.id">
            <td>{{ item.id }}</td>
            <td>{{ item.address }}</td>
            <td>{{ item.owner }}</td>
            <td>{{ item.type }}</td>
            <td>{{ item.area }}</td>
            <td>{{ item.structure }}</td>
            <td>{{ item.buildYear }}</td>
            <td>{{ item.floors }}</td>
            <td>{{ item.value }}</td>
            <td>
              <span :class="getStatusClass(item.status)">
                {{ item.status }}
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
              <label><span class="required">*</span>房屋地址：</label>
              <input v-model="formData.address" placeholder="请输入房屋地址" />
    </div>
            <div class="form-item">
              <label><span class="required">*</span>户主：</label>
              <input v-model="formData.owner" placeholder="请输入户主姓名" />
  </div>
      </div>
            <div class="form-row">
            <div class="form-item">
              <label><span class="required">*</span>联系电话：</label>
              <input v-model="formData.phone" placeholder="请输入联系电话" />
              </div>
            <div class="form-item">
              <label><span class="required">*</span>用途：</label>
              <select v-model="formData.type">
                <option value="">请选择</option>
                <option v-for="opt in houseTypes" :key="opt" :value="opt">{{ opt }}</option>
              </select>
              </div>
            </div>
            <div class="form-row">
            <div class="form-item">
              <label><span class="required">*</span>建筑面积(㎡)：</label>
              <input v-model.number="formData.area" type="number" min="0" step="0.1" />
              </div>
            <div class="form-item">
              <label><span class="required">*</span>结构：</label>
              <select v-model="formData.structure">
                <option value="">请选择</option>
                <option v-for="opt in houseStructures" :key="opt" :value="opt">{{ opt }}</option>
                </select>
              </div>
            </div>
            <div class="form-row">
            <div class="form-item">
              <label><span class="required">*</span>建成年份：</label>
              <input v-model.number="formData.buildYear" type="number" min="1900" max="2100" />
              </div>
            <div class="form-item">
              <label><span class="required">*</span>层数：</label>
              <input v-model.number="formData.floors" type="number" min="1" />
              </div>
            </div>
            <div class="form-row">
            <div class="form-item">
              <label><span class="required">*</span>估值(万元)：</label>
              <input v-model.number="formData.value" type="number" min="0" step="0.1" />
              </div>
            <div class="form-item">
              <label><span class="required">*</span>状态：</label>
              <select v-model="formData.status">
                <option v-for="opt in houseStatuses" :key="opt" :value="opt">{{ opt }}</option>
              </select>
              </div>
            </div>
            <div class="form-row">
            <div class="form-item">
              <label>产权证号：</label>
              <input v-model="formData.certificateNo" placeholder="请输入产权证号" />
              </div>
            <div class="form-item">
              <label>发证日期：</label>
              <input v-model="formData.certificateDate" type="date" />
              </div>
            </div>
            <div class="form-row">
            <div class="form-item">
              <label>产权性质：</label>
              <select v-model="formData.propertyType">
                <option value="">请选择</option>
                  <option value="个人所有">个人所有</option>
                  <option value="集体所有">集体所有</option>
                  <option value="国家所有">国家所有</option>
                  <option value="其他">其他</option>
                </select>
              </div>
            <div class="form-item">
              <label>产权人：</label>
              <input v-model="formData.propertyOwner" placeholder="请输入产权人" />
              </div>
            </div>
            <div class="form-row">
            <div class="form-item">
              <label>最近检查日期：</label>
              <input v-model="formData.lastInspection" type="date" />
              </div>
            <div class="form-item">
              <label>安全等级：</label>
              <select v-model="formData.safetyLevel">
                <option value="">请选择</option>
                <option value="A级">A级</option>
                <option value="B级">B级</option>
                <option value="C级">C级</option>
                <option value="D级">D级</option>
                </select>
              </div>
            </div>
            <div class="form-row">
            <div class="form-item full">
              <label>备注：</label>
              <textarea v-model="formData.remarks" rows="3" placeholder="请输入备注"></textarea>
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
import { Home, HomePlus, Ruler, ShieldAlert, Coins, X } from 'lucide-vue-next'
import houseAPI from '@/api/village-management/house'
import { useUserStore } from '@/store/user'

const userStore = useUserStore()

const houseTypes = ['住宅', '商业', '办公', '工业', '仓储', '公共设施']
const houseStructures = ['砖混', '钢筋混凝土', '砖木', '钢结构', '土木']
const houseStatuses = ['正常使用', '闲置', '出租', '维修中', '废弃']

const searchForm = ref({
  address: '',
  owner: '',
  type: ''
})

const loading = ref(false)
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(10)
const isLoadingData = ref(false)

const tableData = ref([])

const statisticsData = ref({
  totalHouses: 0,
  averageArea: 0,
  dangerousCount: 0,
  totalValue: 0,
  typeCount: {},
  structureCount: {}
})

const statistics = computed(() => ({
  totalHouses: statisticsData.value.totalHouses,
  averageArea: statisticsData.value.averageArea,
  dangerousCount: statisticsData.value.dangerousCount,
  totalValue: statisticsData.value.totalValue
}))

const typeDistribution = computed(() => {
  const count = statisticsData.value.typeCount || {}
  const entries = Object.entries(count)
  const total = entries.reduce((s, [, v]) => s + v, 0)
  const palette = ['#4caf50', '#ff9800', '#2196f3', '#9c27b0', '#00bcd4', '#795548']
  return entries.map(([label, value], idx) => ({
    label,
    value,
    percentage: total > 0 ? ((value / total) * 100).toFixed(1) : 0,
    color: palette[idx % palette.length]
  }))
})

const typePieSlices = computed(() => {
  const total = statisticsData.value.totalHouses || 1
  let currentAngle = -90
  return typeDistribution.value.map(item => {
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

const hoveredTypeSlice = ref(null)
const hoveredStructureBar = ref(null)

const structureDistribution = computed(() => {
  const count = statisticsData.value.structureCount || {}
  const order = houseStructures
  return order.map(label => ({ label, value: count[label] || 0 }))
})

const structureBars = computed(() => {
  const data = structureDistribution.value
  if (data.length === 0) return []
  const maxValue = Math.max(...data.map(d => d.value), 1)
  const barWidth = 40
  const spacing = 10
  const startX = 40
  const maxHeight = 150
  const colors = ['#2196f3', '#4caf50', '#ff9800', '#f44336', '#9c27b0']
  return data.map((item, index) => {
    const height = (item.value / maxValue) * maxHeight
    const x = startX + index * (barWidth + spacing)
    const y = 200 - height
    return {
      x,
      y,
      width: barWidth,
      height: Math.max(height, 0),
      value: item.value,
      label: item.label,
      color: colors[index % colors.length]
    }
  })
})

const loadHouses = async () => {
  if (isLoadingData.value) return
  try {
    isLoadingData.value = true
    loading.value = true
    const params = {
      page: currentPage.value,
      pageSize: pageSize.value,
      ...searchForm.value,
      villageId: userStore.user?.villageId // 添加 villageId 参数
    }
    const res = await houseAPI.getHouses(params)
    let data = res.data?.data || res.data || res
    if (data && Array.isArray(data.records)) {
      tableData.value = data.records
      total.value = data.total || 0
      currentPage.value = data.current || currentPage.value
    } else {
      tableData.value = []
      total.value = 0
    }
    await loadStatistics()
  } catch (e) {
    console.error('加载房屋失败', e)
    tableData.value = []
    total.value = 0
  } finally {
    loading.value = false
    isLoadingData.value = false
  }
}

const loadStatistics = async () => {
  try {
    const res = await houseAPI.getHouseStatistics({
      villageId: userStore.user?.villageId
    })
    const stats = res.data?.data || res.data || res
    if (stats) {
      statisticsData.value = {
        totalHouses: stats.totalCount ?? 0,
        averageArea: stats.averageArea ?? 0,
        dangerousCount: stats.dangerousCount ?? 0,
        totalValue: stats.totalValue ?? 0,
        typeCount: stats.typeCount || {},
        structureCount: stats.structureCount || {}
      }
    } else {
      // 如果响应数据为空，重置为0
      statisticsData.value = {
        totalHouses: 0,
        averageArea: 0,
        dangerousCount: 0,
        totalValue: 0,
        typeCount: {},
        structureCount: {}
      }
    }
  } catch (e) {
    console.error('加载房屋统计失败', e)
    // 发生错误时重置为0
    statisticsData.value = {
      totalHouses: 0,
      averageArea: 0,
      dangerousCount: 0,
      totalValue: 0,
      typeCount: {},
      structureCount: {}
    }
  }
}

const totalPages = computed(() => Math.ceil(total.value / pageSize.value) || 1)

const dialogVisible = ref(false)
const dialogMode = ref('add')
const dialogTitle = computed(() => dialogMode.value === 'add' ? '新增房屋' : (dialogMode.value === 'edit' ? '编辑房屋' : '查看房屋'))

const formData = ref({
  id: null,
  address: '',
  owner: '',
  phone: '',
  type: '',
  area: 0,
  structure: '',
  buildYear: new Date().getFullYear(),
  floors: 1,
  value: 0,
  status: '正常使用',
  certificateNo: '',
  certificateDate: '',
  propertyType: '',
  propertyOwner: '',
  lastInspection: '',
  safetyLevel: '',
  remarks: ''
})

const handleSearch = () => {
  currentPage.value = 1
  loadHouses()
}

const handleReset = () => {
  searchForm.value = { address: '', owner: '', type: '' }
  currentPage.value = 1
  loadHouses()
}

const openAddDialog = () => {
  dialogMode.value = 'add'
  formData.value = {
    id: null,
    address: '',
    owner: '',
    phone: '',
    type: '',
    area: 0,
    structure: '',
    buildYear: new Date().getFullYear(),
    floors: 1,
    value: 0,
    status: '正常使用',
    certificateNo: '',
    certificateDate: '',
    propertyType: '',
    propertyOwner: '',
    lastInspection: '',
    safetyLevel: '',
    remarks: ''
  }
  dialogVisible.value = true
}

const handleEdit = (item) => {
  dialogMode.value = 'edit'
  formData.value = { ...item }
  dialogVisible.value = true
}

const handleView = (item) => {
  dialogMode.value = 'view'
  formData.value = { ...item }
  dialogVisible.value = true
}

const handleDelete = async (item) => {
  if (confirm(`确定要删除房屋"${item.address}"的信息吗?`)) {
    try {
      await houseAPI.deleteHouse(item.id)
      alert('删除成功')
      loadHouses()
    } catch (e) {
      console.error('删除失败', e)
      alert('删除失败')
    }
  }
}

const closeDialog = () => {
  dialogVisible.value = false
}

const handleSubmit = async () => {
  if (!formData.value.address || !formData.value.owner || !formData.value.phone) {
    alert('地址、户主、联系电话为必填')
    return
  }
  try {
    // 新增时自动设置 villageId
    if (dialogMode.value === 'add') {
      formData.value.villageId = userStore.user?.villageId
    }
    
    if (dialogMode.value === 'add') {
      await houseAPI.createHouse(formData.value)
      alert('添加成功')
    } else if (dialogMode.value === 'edit') {
      await houseAPI.updateHouse(formData.value.id, formData.value)
      alert('更新成功')
    }
    dialogVisible.value = false
    loadHouses()
  } catch (e) {
    console.error('提交失败', e)
    alert('操作失败')
  }
}

const prevPage = () => {
  if (currentPage.value > 1) {
    currentPage.value--
    loadHouses()
  }
}

const nextPage = () => {
  if (currentPage.value < totalPages.value) {
    currentPage.value++
    loadHouses()
  }
}

const getStatusClass = (status) => {
  const map = {
    '正常使用': 'status-active',
    '闲置': 'status-away',
    '出租': 'status-active',
    '维修中': 'status-away',
    '废弃': 'status-inactive'
  }
  return map[status] || 'status-active'
}

// 本页面已切换为真实接口，不再使用本地seed数据

onMounted(() => {
  loadHouses()
})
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

.stat-content { flex: 1; }
.stat-value {
  font-size: 28px;
  font-weight: 700;
  color: #1a3a5c;
  line-height: 1.2;
}
.stat-label { font-size: 14px; color: #666; margin-top: 4px; }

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

.chart-title { font-size: 16px; font-weight: 600; color: #1a3a5c; margin: 0 0 20px 0; }

.pie-chart-container { display: flex; align-items: center; gap: 40px; justify-content: center; }
.pie-chart { width: 200px; height: 200px; }
.pie-slice { transition: opacity 0.2s; cursor: pointer; }
.pie-slice-hover { opacity: 0.8; }
.pie-legend { display: flex; flex-direction: column; gap: 12px; }
.legend-item { display: flex; align-items: center; gap: 8px; font-size: 14px; }
.legend-color { width: 16px; height: 16px; border-radius: 3px; }
.legend-label { color: #333; min-width: 80px; }
.legend-value { color: #666; font-weight: 500; }

.bar-chart-container { display: flex; justify-content: center; }
.bar-chart { width: 100%; max-width: 500px; height: 250px; }
.bar { transition: opacity 0.2s; cursor: pointer; }
.bar-hover { opacity: 0.8; }
.bar-value { font-size: 12px; fill: #333; font-weight: 600; }
.bar-label { font-size: 11px; fill: #666; }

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
.search-item { display: flex; align-items: center; gap: 8px; }
.search-item label { font-size: 14px; color: #333; white-space: nowrap; }
.search-item input, .search-item select { padding: 6px 12px; border: 1px solid #dcdfe6; border-radius: 4px; font-size: 14px; width: 180px; }

.table-container { background: white; border-radius: 4px; overflow-x: auto; box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08); }
.data-table { width: 100%; border-collapse: collapse; min-width: 1200px; }
.data-table thead { background: #2c5282; color: white; }
.data-table th { padding: 14px 12px; text-align: center; font-weight: 500; font-size: 14px; }
.data-table td { padding: 12px; text-align: center; border-bottom: 1px solid #ebeef5; font-size: 14px; color: #333; }
.data-table tbody tr:hover { background: #f5f7fa; }

.action-cell { display: flex; gap: 8px; justify-content: center; }
.status-active { color: #67c23a; background: #f0f9ff; padding: 2px 8px; border-radius: 3px; font-size: 12px; }
.status-away { color: #e6a23c; background: #fdf6ec; padding: 2px 8px; border-radius: 3px; font-size: 12px; }
.status-inactive { color: #909399; background: #f4f4f5; padding: 2px 8px; border-radius: 3px; font-size: 12px; }

.pagination { display: flex; justify-content: space-between; align-items: center; padding: 16px 20px; background: white; margin-top: 20px; border-radius: 4px; box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08); }
.pagination-controls { display: flex; gap: 12px; align-items: center; }

.btn-primary { display: flex; align-items: center; gap: 6px; padding: 8px 16px; background: #2c5282; color: white; border: none; border-radius: 4px; cursor: pointer; font-size: 14px; transition: background 0.3s; }
.btn-primary:hover { background: #1e3a5f; }
.btn-search { padding: 6px 20px; background: #2c5282; color: white; border: none; border-radius: 4px; cursor: pointer; font-size: 14px; }
.btn-search:hover { background: #1e3a5f; }
.btn-reset { padding: 6px 20px; background: white; color: #333; border: 1px solid #dcdfe6; border-radius: 4px; cursor: pointer; font-size: 14px; }
.btn-reset:hover { background: #f5f7fa; }
.btn-link { background: none; border: none; color: #2c5282; cursor: pointer; font-size: 14px; text-decoration: underline; }
.btn-link:hover { color: #1e3a5f; }
.btn-link.danger { color: #f56c6c; }
.btn-link.danger:hover { color: #d9534f; }

.dialog-overlay { position: fixed; top: 0; left: 0; right: 0; bottom: 0; background: rgba(0,0,0,0.5); display: flex; align-items: center; justify-content: center; z-index: 1000; }
.dialog-content { background: white; border-radius: 8px; width: 90%; max-width: 800px; max-height: 90vh; overflow: auto; box-shadow: 0 4px 12px rgba(0,0,0,0.15); }
.dialog-header { display: flex; justify-content: space-between; align-items: center; padding: 20px 24px; border-bottom: 1px solid #ebeef5; }
.dialog-header h3 { margin: 0; font-size: 18px; color: #1a3a5c; }
.btn-close { background: none; border: none; cursor: pointer; color: #909399; padding: 4px; display: flex; align-items: center; }
.btn-close:hover { color: #333; }
.dialog-body { padding: 24px; }
.form-row { display: flex; gap: 20px; margin-bottom: 20px; }
.form-item { flex: 1; display: flex; flex-direction: column; gap: 8px; }
.form-item.full { flex: 1 1 100%; }
.form-item label { font-size: 14px; color: #333; font-weight: 500; }
.required { color: #f56c6c; margin-right: 4px; }
.form-item input, .form-item select, .form-item textarea { padding: 8px 12px; border: 1px solid #dcdfe6; border-radius: 4px; font-size: 14px; font-family: inherit; }
.form-item input:focus, .form-item select:focus, .form-item textarea:focus { outline: none; border-color: #2c5282; }
.dialog-footer { display: flex; justify-content: flex-end; gap: 12px; padding: 16px 24px; border-top: 1px solid #ebeef5; }
.btn-cancel { padding: 8px 20px; background: white; color: #333; border: 1px solid #dcdfe6; border-radius: 4px; cursor: pointer; font-size: 14px; }
.btn-cancel:hover { background: #f5f7fa; }

@media (max-width: 768px) {
  .form-row { flex-direction: column; }
}
</style>