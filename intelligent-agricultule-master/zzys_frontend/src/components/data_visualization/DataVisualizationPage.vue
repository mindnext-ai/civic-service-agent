<template>
  <div class="data-visualization-page">
    <!-- 页面头部 -->
    <div class="page-header">
      <h2>数据可视化</h2>
      <p>实时数据更新、交互式图表、自定义报表</p>
    </div>

    <!-- 数据概览卡片 -->
    <div class="overview-cards">
      <div class="cards-row">
        <div class="overview-card">
          <div class="card-icon population">
            <User class="icon" />
          </div>
          <div class="card-content">
            <h3>人口统计</h3>
            <p class="value">{{ populationData.total }}</p>
            <p class="label">总人口数</p>
          </div>
        </div>
        
        <div class="overview-card">
          <div class="card-icon economy">
            <TrendingUp class="icon" />
          </div>
          <div class="card-content">
            <h3>经济指标</h3>
            <p class="value">¥{{ economyData.gdp }}</p>
            <p class="label">GDP总量</p>
          </div>
        </div>
        
        <div class="overview-card">
          <div class="card-icon agriculture">
            <Crop class="icon" />
          </div>
          <div class="card-content">
            <h3>农业生产</h3>
            <p class="value">{{ agricultureData.farmlandArea }}</p>
            <p class="label">农田面积(亩)</p>
          </div>
        </div>
        
        <div class="overview-card">
          <div class="card-icon services">
            <Settings class="icon" />
          </div>
          <div class="card-content">
            <h3>服务统计</h3>
            <p class="value">{{ servicesData.totalServices }}</p>
            <p class="label">服务办理数</p>
          </div>
        </div>
      </div>
    </div>

    <!-- 图表区域 -->
    <div class="charts-section">
      <div class="charts-row">
        <!-- 人口统计图表 -->
        <div class="chart-container">
          <div class="chart-header">
            <h3>人口年龄分布</h3>
            <select v-model="populationChartType" @change="updatePopulationChart" class="chart-select">
              <option value="bar">柱状图</option>
              <option value="pie">饼图</option>
              <option value="line">折线图</option>
            </select>
          </div>
          <div ref="populationChart" class="chart-content">
            <div v-if="populationChartType === 'bar'" class="bar-chart">
              <div v-for="(item, index) in populationData.byAge" :key="index" class="bar-item">
                <div class="bar-label">{{ item.name }}</div>
                <div class="bar-wrapper">
                  <div class="bar" :style="{ width: (item.value / maxPopulation) * 100 + '%' }"></div>
                  <span class="bar-value">{{ item.value }}</span>
                </div>
              </div>
            </div>
            <div v-else-if="populationChartType === 'pie'" class="pie-chart">
              <div class="pie-container">
                <div v-for="(item, index) in populationData.byAge" :key="index" class="pie-item">
                  <div class="pie-color" :style="{ backgroundColor: pieColors[index] }"></div>
                  <span class="pie-label">{{ item.name }}: {{ item.value }}</span>
                </div>
              </div>
            </div>
            <div v-else-if="populationChartType === 'line'" class="line-chart">
              <div class="line-container">
                <svg viewBox="0 0 400 200" class="line-svg">
                  <polyline
                    :points="getLinePoints(populationData.byAge)"
                    fill="none"
                    stroke="#67C23A"
                    stroke-width="2"
                  />
                  <circle
                    v-for="(item, index) in populationData.byAge"
                    :key="index"
                    :cx="(index * 80) + 40"
                    :cy="200 - (item.value / maxPopulation) * 150"
                    r="4"
                    fill="#67C23A"
                  />
                </svg>
                <div class="line-labels">
                  <span v-for="item in populationData.byAge" :key="item.name" class="line-label">
                    {{ item.name }}
                  </span>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 经济指标图表 -->
        <div class="chart-container">
          <div class="chart-header">
            <h3>经济指标趋势</h3>
            <div class="date-range">
              <input type="date" v-model="startDate" @change="updateEconomyChart" class="date-input" />
              <span>至</span>
              <input type="date" v-model="endDate" @change="updateEconomyChart" class="date-input" />
            </div>
          </div>
          <div ref="economyChart" class="chart-content">
            <div class="line-chart">
              <div class="line-container">
                <svg viewBox="0 0 400 200" class="line-svg">
                  <polyline
                    :points="getLinePoints(economyData.trend, 'month')"
                    fill="none"
                    stroke="#E6A23C"
                    stroke-width="2"
                  />
                  <polyline
                    :points="getAreaPoints(economyData.trend, 'month')"
                    fill="rgba(230, 162, 60, 0.2)"
                  />
                  <circle
                    v-for="(item, index) in economyData.trend"
                    :key="index"
                    :cx="(index * 60) + 30"
                    :cy="200 - (item.value / maxEconomy) * 150"
                    r="4"
                    fill="#E6A23C"
                  />
                </svg>
                <div class="line-labels">
                  <span v-for="item in economyData.trend" :key="item.month" class="line-label">
                    {{ item.month }}
                  </span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <div class="charts-row">
        <!-- 农业生产图表 -->
        <div class="chart-container">
          <div class="chart-header">
            <h3>农业生产统计</h3>
            <select v-model="agricultureChartType" @change="updateAgricultureChart" class="chart-select">
              <option value="crop_area">作物种植面积</option>
              <option value="machinery">农机设备数量</option>
              <option value="production">农产品产量</option>
            </select>
          </div>
          <div ref="agricultureChart" class="chart-content">
            <div v-if="agricultureChartType === 'crop_area'" class="pie-chart">
              <div class="pie-container">
                <div v-for="(item, index) in agricultureData.cropArea" :key="index" class="pie-item">
                  <div class="pie-color" :style="{ backgroundColor: pieColors[index] }"></div>
                  <span class="pie-label">{{ item.name }}: {{ item.value }}亩</span>
                </div>
              </div>
            </div>
            <div v-else-if="agricultureChartType === 'machinery'" class="bar-chart">
              <div v-for="(item, index) in machineryData" :key="index" class="bar-item">
                <div class="bar-label">{{ item.name }}</div>
                <div class="bar-wrapper">
                  <div class="bar" :style="{ width: (item.value / maxMachinery) * 100 + '%' }"></div>
                  <span class="bar-value">{{ item.value }}</span>
                </div>
              </div>
            </div>
            <div v-else-if="agricultureChartType === 'production'" class="bar-chart">
              <div v-for="(item, index) in productionData" :key="index" class="bar-item">
                <div class="bar-label">{{ item.name }}</div>
                <div class="bar-wrapper">
                  <div class="bar" :style="{ width: (item.value / maxProduction) * 100 + '%' }"></div>
                  <span class="bar-value">{{ item.value }}吨</span>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 服务办理统计 -->
        <div class="chart-container">
          <div class="chart-header">
            <h3>服务办理统计</h3>
            <select v-model="servicesChartType" @change="updateServicesChart" class="chart-select">
              <option value="by_type">按类型统计</option>
              <option value="by_time">按时间统计</option>
              <option value="by_department">按部门统计</option>
            </select>
          </div>
          <div ref="servicesChart" class="chart-content">
            <div v-if="servicesChartType === 'by_type'" class="pie-chart">
              <div class="pie-container">
                <div v-for="(item, index) in servicesData.byType" :key="index" class="pie-item">
                  <div class="pie-color" :style="{ backgroundColor: pieColors[index] }"></div>
                  <span class="pie-label">{{ item.name }}: {{ item.value }}</span>
                </div>
              </div>
            </div>
            <div v-else-if="servicesChartType === 'by_time'" class="line-chart">
              <div class="line-container">
                <svg viewBox="0 0 400 200" class="line-svg">
                  <polyline
                    :points="getLinePoints(timeData)"
                    fill="none"
                    stroke="#409EFF"
                    stroke-width="2"
                  />
                  <circle
                    v-for="(item, index) in timeData"
                    :key="index"
                    :cx="(index * 60) + 30"
                    :cy="200 - (item.value / maxTime) * 150"
                    r="4"
                    fill="#409EFF"
                  />
                </svg>
                <div class="line-labels">
                  <span v-for="item in timeData" :key="item.month" class="line-label">
                    {{ item.month }}
                  </span>
                </div>
              </div>
            </div>
            <div v-else-if="servicesChartType === 'by_department'" class="bar-chart">
              <div v-for="(item, index) in departmentData" :key="index" class="bar-item">
                <div class="bar-label">{{ item.name }}</div>
                <div class="bar-wrapper">
                  <div class="bar" :style="{ width: (item.value / maxDepartment) * 100 + '%' }"></div>
                  <span class="bar-value">{{ item.value }}</span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 自定义报表 -->
    <div class="custom-reports">
      <div class="section-header">
        <h3>自定义报表</h3>
        <button class="create-btn" @click="showCreateReportDialog = true">
          <Plus class="btn-icon" />
          创建报表
        </button>
      </div>
      
      <div class="reports-grid">
        <div
          v-for="report in customReports"
          :key="report.id"
          class="report-card"
          @click="viewReport(report)"
        >
          <div class="report-header">
            <h4>{{ report.name }}</h4>
            <div class="report-actions">
              <button @click.stop="handleReportAction('view', report)" class="action-btn">查看</button>
              <button @click.stop="handleReportAction('edit', report)" class="action-btn">编辑</button>
              <button @click.stop="handleReportAction('export', report)" class="action-btn">导出</button>
              <button @click.stop="handleReportAction('delete', report)" class="action-btn delete">删除</button>
            </div>
          </div>
          <p class="report-description">{{ report.description }}</p>
          <div class="report-meta">
            <span class="report-type">{{ report.type }}</span>
            <span class="report-updated">{{ formatDate(report.updatedAt) }}</span>
          </div>
        </div>
      </div>
    </div>

    <!-- 创建报表对话框 -->
    <div v-if="showCreateReportDialog" class="modal-overlay" @click="showCreateReportDialog = false">
      <div class="modal-content" @click.stop>
        <div class="modal-header">
          <h3>创建自定义报表</h3>
          <button @click="showCreateReportDialog = false" class="close-btn">&times;</button>
        </div>
        <form @submit.prevent="createReport" class="modal-body">
          <div class="form-group">
            <label>报表名称</label>
            <input v-model="reportForm.name" type="text" placeholder="请输入报表名称" required />
          </div>
          <div class="form-group">
            <label>报表描述</label>
            <textarea v-model="reportForm.description" placeholder="请输入报表描述" rows="3"></textarea>
          </div>
          <div class="form-group">
            <label>数据类型</label>
            <select v-model="reportForm.dataType" required>
              <option value="">请选择数据类型</option>
              <option value="population">人口统计</option>
              <option value="economy">经济指标</option>
              <option value="agriculture">农业生产</option>
              <option value="services">服务统计</option>
            </select>
          </div>
          <div class="form-group">
            <label>图表类型</label>
            <select v-model="reportForm.chartType" required>
              <option value="">请选择图表类型</option>
              <option value="bar">柱状图</option>
              <option value="line">折线图</option>
              <option value="pie">饼图</option>
              <option value="scatter">散点图</option>
            </select>
          </div>
          <div class="form-group">
            <label>时间范围</label>
            <div class="date-range">
              <input v-model="reportForm.startDate" type="date" />
              <span>至</span>
              <input v-model="reportForm.endDate" type="date" />
            </div>
          </div>
        </form>
        <div class="modal-footer">
          <button @click="showCreateReportDialog = false" class="cancel-btn">取消</button>
          <button @click="createReport" class="submit-btn">创建</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { ref, reactive, onMounted, computed } from 'vue'
import { User, TrendingUp, Crop, Settings, Plus } from 'lucide-vue-next'

export default {
  name: 'DataVisualizationPage',
  components: {
    User,
    TrendingUp,
    Crop,
    Settings,
    Plus
  },
  setup() {
    // 响应式数据
    const populationChart = ref()
    const economyChart = ref()
    const agricultureChart = ref()
    const servicesChart = ref()
    
    const populationChartType = ref('bar')
    const startDate = ref('2024-01-01')
    const endDate = ref('2024-12-31')
    const agricultureChartType = ref('crop_area')
    const servicesChartType = ref('by_type')
    
    const showCreateReportDialog = ref(false)
    
    // 数据
    const populationData = reactive({
      total: 12580,
      byAge: [
        { name: '0-18岁', value: 2100 },
        { name: '19-35岁', value: 3200 },
        { name: '36-50岁', value: 3800 },
        { name: '51-65岁', value: 2500 },
        { name: '65岁以上', value: 980 }
      ]
    })
    
    const economyData = reactive({
      gdp: '2.5亿',
      trend: [
        { month: '1月', value: 2000 },
        { month: '2月', value: 2200 },
        { month: '3月', value: 2100 },
        { month: '4月', value: 2400 },
        { month: '5月', value: 2300 },
        { month: '6月', value: 2500 }
      ]
    })
    
    const agricultureData = reactive({
      farmlandArea: 12500,
      cropArea: [
        { name: '玉米', value: 5000 },
        { name: '小麦', value: 3500 },
        { name: '大豆', value: 2000 },
        { name: '其他', value: 2000 }
      ]
    })
    
    const servicesData = reactive({
      totalServices: 1580,
      byType: [
        { name: '医保服务', value: 450 },
        { name: '社保服务', value: 380 },
        { name: '普惠金融', value: 320 },
        { name: '教育培训', value: 280 },
        { name: '其他', value: 150 }
      ]
    })
    
    const customReports = ref([
      {
        id: 1,
        name: '月度人口统计报表',
        description: '统计每月人口变化情况',
        type: '人口统计',
        updatedAt: new Date('2024-01-15')
      },
      {
        id: 2,
        name: '农业生产季度报告',
        description: '分析农业生产季度数据',
        type: '农业生产',
        updatedAt: new Date('2024-01-10')
      }
    ])
    
    // 表单
    const reportForm = reactive({
      name: '',
      description: '',
      dataType: '',
      chartType: '',
      startDate: '',
      endDate: ''
    })
    
    // 计算属性
    const maxPopulation = computed(() => Math.max(...populationData.byAge.map(item => item.value)))
    const maxEconomy = computed(() => Math.max(...economyData.trend.map(item => item.value)))
    
    // 其他数据
    const machineryData = [
      { name: '拖拉机', value: 25 },
      { name: '收割机', value: 18 },
      { name: '播种机', value: 12 },
      { name: '喷雾机', value: 8 }
    ]
    
    const productionData = [
      { name: '玉米', value: 12500 },
      { name: '小麦', value: 8900 },
      { name: '大豆', value: 5600 },
      { name: '其他', value: 3200 }
    ]
    
    const timeData = [
      { month: '1月', value: 120 },
      { month: '2月', value: 150 },
      { month: '3月', value: 180 },
      { month: '4月', value: 200 },
      { month: '5月', value: 220 },
      { month: '6月', value: 250 }
    ]
    
    const departmentData = [
      { name: '便民中心', value: 300 },
      { name: '党群中心', value: 250 },
      { name: '退役军人站', value: 200 },
      { name: '社会事务办', value: 180 },
      { name: '执法办', value: 150 },
      { name: '经发办', value: 120 }
    ]
    
    const maxMachinery = computed(() => Math.max(...machineryData.map(item => item.value)))
    const maxProduction = computed(() => Math.max(...productionData.map(item => item.value)))
    const maxTime = computed(() => Math.max(...timeData.map(item => item.value)))
    const maxDepartment = computed(() => Math.max(...departmentData.map(item => item.value)))
    
    // 颜色配置
    const pieColors = ['#409EFF', '#67C23A', '#E6A23C', '#F56C6C', '#909399']
    
    // 工具函数
    const getLinePoints = (data, key = 'value') => {
      const maxValue = Math.max(...data.map(item => item[key]))
      return data.map((item, index) => {
        const x = (index * 80) + 40
        const y = 200 - (item[key] / maxValue) * 150
        return `${x},${y}`
      }).join(' ')
    }
    
    const getAreaPoints = (data, key = 'value') => {
      const maxValue = Math.max(...data.map(item => item[key]))
      const points = data.map((item, index) => {
        const x = (index * 80) + 40
        const y = 200 - (item[key] / maxValue) * 150
        return `${x},${y}`
      }).join(' ')
      const lastX = ((data.length - 1) * 80) + 40
      const firstX = 40
      return `${firstX},200 ${points} ${lastX},200`
    }
    
    // 更新图表
    const updatePopulationChart = () => {
      // 图表更新逻辑已在模板中处理
    }
    
    const updateEconomyChart = () => {
      // 图表更新逻辑已在模板中处理
    }
    
    const updateAgricultureChart = () => {
      // 图表更新逻辑已在模板中处理
    }
    
    const updateServicesChart = () => {
      // 图表更新逻辑已在模板中处理
    }
    
    // 查看报表
    const viewReport = (report) => {
      alert(`查看报表：${report.name}`)
    }
    
    // 处理报表操作
    const handleReportAction = (action, report) => {
      switch (action) {
        case 'view':
          viewReport(report)
          break
        case 'edit':
          alert(`编辑报表：${report.name}`)
          break
        case 'export':
          alert(`导出报表：${report.name}`)
          break
        case 'delete':
          if (confirm(`确定要删除报表：${report.name}？`)) {
            const index = customReports.value.findIndex(r => r.id === report.id)
            if (index > -1) {
              customReports.value.splice(index, 1)
            }
          }
          break
      }
    }
    
    // 创建报表
    const createReport = () => {
      if (!reportForm.name || !reportForm.dataType || !reportForm.chartType) {
        alert('请填写必填字段')
        return
      }
      
      const newReport = {
        id: customReports.value.length + 1,
        name: reportForm.name,
        description: reportForm.description,
        type: reportForm.dataType,
        updatedAt: new Date()
      }
      
      customReports.value.push(newReport)
      showCreateReportDialog.value = false
      
      // 重置表单
      Object.assign(reportForm, {
        name: '',
        description: '',
        dataType: '',
        chartType: '',
        startDate: '',
        endDate: ''
      })
      
      alert('报表创建成功')
    }
    
    // 格式化日期
    const formatDate = (date) => {
      return new Date(date).toLocaleDateString()
    }
    
    onMounted(() => {
      // 初始化逻辑
    })
    
    return {
      populationChart,
      economyChart,
      agricultureChart,
      servicesChart,
      populationChartType,
      startDate,
      endDate,
      agricultureChartType,
      servicesChartType,
      showCreateReportDialog,
      populationData,
      economyData,
      agricultureData,
      servicesData,
      customReports,
      reportForm,
      maxPopulation,
      maxEconomy,
      machineryData,
      productionData,
      timeData,
      departmentData,
      maxMachinery,
      maxProduction,
      maxTime,
      maxDepartment,
      pieColors,
      getLinePoints,
      getAreaPoints,
      updatePopulationChart,
      updateEconomyChart,
      updateAgricultureChart,
      updateServicesChart,
      viewReport,
      handleReportAction,
      createReport,
      formatDate
    }
  }
}
</script>

<style scoped>
.data-visualization-page {
  padding: 20px;
  background-color: #f5f5f5;
  min-height: 100vh;
}

.page-header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 30px;
  border-radius: 10px;
  margin-bottom: 20px;
  text-align: center;
}

.page-header h2 {
  margin: 0 0 10px 0;
  font-size: 28px;
  font-weight: 600;
}

.page-header p {
  margin: 0;
  font-size: 16px;
  opacity: 0.9;
}

.overview-cards {
  margin-bottom: 20px;
}

.cards-row {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 20px;
}

.overview-card {
  background: white;
  border-radius: 10px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  display: flex;
  align-items: center;
  gap: 15px;
}

.card-icon {
  width: 60px;
  height: 60px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
}

.card-icon .icon {
  width: 30px;
  height: 30px;
}

.card-icon.population { background: #409EFF; }
.card-icon.economy { background: #67C23A; }
.card-icon.agriculture { background: #E6A23C; }
.card-icon.services { background: #F56C6C; }

.card-content h3 {
  margin: 0 0 5px 0;
  font-size: 16px;
  color: #333;
}

.card-content .value {
  margin: 0 0 5px 0;
  font-size: 24px;
  font-weight: 600;
  color: #333;
}

.card-content .label {
  margin: 0;
  font-size: 14px;
  color: #666;
}

.charts-section {
  margin-bottom: 30px;
}

.charts-row {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(400px, 1fr));
  gap: 20px;
  margin-bottom: 20px;
}

.chart-container {
  background: white;
  border-radius: 10px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.chart-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.chart-header h3 {
  margin: 0;
  font-size: 18px;
  color: #333;
}

.chart-select {
  padding: 8px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  background: white;
}

.date-range {
  display: flex;
  align-items: center;
  gap: 10px;
}

.date-input {
  padding: 8px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
}

.chart-content {
  height: 300px;
  overflow: hidden;
}

.bar-chart {
  height: 100%;
  display: flex;
  flex-direction: column;
  justify-content: space-around;
}

.bar-item {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 10px;
}

.bar-label {
  min-width: 80px;
  font-size: 14px;
  color: #666;
}

.bar-wrapper {
  flex: 1;
  display: flex;
  align-items: center;
  gap: 10px;
}

.bar {
  height: 20px;
  background: linear-gradient(90deg, #409EFF, #67C23A);
  border-radius: 10px;
  transition: width 0.3s ease;
}

.bar-value {
  font-size: 14px;
  font-weight: 600;
  color: #333;
  min-width: 40px;
  text-align: right;
}

.pie-chart {
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
}

.pie-container {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 15px;
  width: 100%;
}

.pie-item {
  display: flex;
  align-items: center;
  gap: 8px;
}

.pie-color {
  width: 16px;
  height: 16px;
  border-radius: 50%;
}

.pie-label {
  font-size: 14px;
  color: #666;
}

.line-chart {
  height: 100%;
  display: flex;
  flex-direction: column;
}

.line-container {
  flex: 1;
  position: relative;
}

.line-svg {
  width: 100%;
  height: 100%;
}

.line-labels {
  display: flex;
  justify-content: space-between;
  margin-top: 10px;
}

.line-label {
  font-size: 12px;
  color: #666;
  text-align: center;
}

.custom-reports {
  background: white;
  border-radius: 10px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.section-header h3 {
  margin: 0;
  font-size: 18px;
  color: #333;
}

.create-btn {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 10px 20px;
  background: #409EFF;
  color: white;
  border: none;
  border-radius: 6px;
  cursor: pointer;
  font-size: 14px;
  transition: background 0.3s;
}

.create-btn:hover {
  background: #337ecc;
}

.btn-icon {
  width: 16px;
  height: 16px;
}

.reports-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
}

.report-card {
  border: 1px solid #e4e7ed;
  border-radius: 8px;
  padding: 20px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.report-card:hover {
  border-color: #409EFF;
  box-shadow: 0 2px 8px rgba(64, 158, 255, 0.2);
}

.report-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}

.report-header h4 {
  margin: 0;
  font-size: 16px;
  color: #333;
}

.report-actions {
  display: flex;
  gap: 5px;
}

.action-btn {
  padding: 4px 8px;
  border: 1px solid #ddd;
  background: white;
  border-radius: 4px;
  cursor: pointer;
  font-size: 12px;
  transition: all 0.2s;
}

.action-btn:hover {
  background: #f5f5f5;
}

.action-btn.delete {
  color: #f56c6c;
  border-color: #f56c6c;
}

.action-btn.delete:hover {
  background: #fef0f0;
}

.report-description {
  margin: 0 0 15px 0;
  font-size: 14px;
  color: #666;
  line-height: 1.4;
}

.report-meta {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 12px;
  color: #999;
}

.report-type {
  background: #f0f9ff;
  color: #409EFF;
  padding: 2px 8px;
  border-radius: 4px;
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
  border-radius: 8px;
  width: 90%;
  max-width: 600px;
  max-height: 80vh;
  overflow-y: auto;
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
  border-bottom: 1px solid #eee;
}

.modal-header h3 {
  margin: 0;
  font-size: 18px;
  color: #333;
}

.close-btn {
  background: none;
  border: none;
  font-size: 24px;
  cursor: pointer;
  color: #999;
}

.close-btn:hover {
  color: #333;
}

.modal-body {
  padding: 20px;
}

.form-group {
  margin-bottom: 20px;
}

.form-group label {
  display: block;
  margin-bottom: 8px;
  font-weight: 500;
  color: #333;
}

.form-group input,
.form-group select,
.form-group textarea {
  width: 100%;
  padding: 10px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.form-group textarea {
  resize: vertical;
  min-height: 80px;
}

.modal-footer {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  padding: 20px;
  border-top: 1px solid #eee;
}

.cancel-btn {
  padding: 10px 20px;
  border: 1px solid #ddd;
  background: white;
  border-radius: 4px;
  cursor: pointer;
}

.submit-btn {
  padding: 10px 20px;
  background: #409EFF;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.submit-btn:hover {
  background: #337ecc;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .cards-row {
    grid-template-columns: 1fr;
  }
  
  .charts-row {
    grid-template-columns: 1fr;
  }
  
  .reports-grid {
    grid-template-columns: 1fr;
  }
  
  .modal-content {
    width: 95%;
    margin: 20px;
  }
}
</style>