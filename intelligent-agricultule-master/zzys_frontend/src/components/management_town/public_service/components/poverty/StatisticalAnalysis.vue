<template>
  <div class="statistical-analysis">
    <!-- 功能导航 -->
    <div class="function-nav">
      <div 
        v-for="tab in tabs" 
        :key="tab.key"
        :class="['nav-item', { active: currentTab === tab.key }]"
        @click="currentTab = tab.key"
      >
        <component :is="tab.icon" class="nav-icon" />
        <span>{{ tab.label }}</span>
      </div>
    </div>

    <!-- 数据概览 -->
    <div v-if="currentTab === 'overview'" class="content-section">
      <div class="section-header">
        <h3>数据概览</h3>
        <div class="header-actions">
          <div class="date-picker">
            <select v-model="overviewForm.year">
              <option value="2024">2024年</option>
              <option value="2023">2023年</option>
              <option value="2022">2022年</option>
            </select>
            <select v-model="overviewForm.month">
              <option value="">全年</option>
              <option v-for="n in 12" :key="n" :value="n">{{ n }}月</option>
            </select>
          </div>
          <button class="btn-secondary" @click="exportOverview">
            <FileDown class="btn-icon" />
            导出报告
          </button>
        </div>
      </div>

      <div class="stats-grid">
        <div class="stats-card">
          <div class="stats-icon">
            <Users class="icon green" />
          </div>
          <div class="stats-info">
            <div class="stats-label">特困人员总数</div>
            <div class="stats-value">{{ overview.totalCount }}人</div>
            <div class="stats-trend">
              <TrendingUp class="trend-icon up" />
              <span>较上月增长 {{ overview.countGrowth }}%</span>
            </div>
          </div>
        </div>

        <div class="stats-card">
          <div class="stats-icon">
            <Wallet class="icon blue" />
          </div>
          <div class="stats-info">
            <div class="stats-label">供养金发放总额</div>
            <div class="stats-value">¥{{ overview.totalAmount }}</div>
            <div class="stats-trend">
              <TrendingUp class="trend-icon up" />
              <span>较上月增长 {{ overview.amountGrowth }}%</span>
            </div>
          </div>
        </div>

        <div class="stats-card">
          <div class="stats-icon">
            <Activity class="icon orange" />
          </div>
          <div class="stats-info">
            <div class="stats-label">医疗救助次数</div>
            <div class="stats-value">{{ overview.medicalCount }}次</div>
            <div class="stats-trend">
              <TrendingDown class="trend-icon down" />
              <span>较上月下降 {{ overview.medicalDecrease }}%</span>
            </div>
          </div>
        </div>

        <div class="stats-card">
          <div class="stats-icon">
            <Home class="icon purple" />
          </div>
          <div class="stats-info">
            <div class="stats-label">住房保障覆盖率</div>
            <div class="stats-value">{{ overview.housingRate }}%</div>
            <div class="stats-trend">
              <TrendingUp class="trend-icon up" />
              <span>较上月增长 {{ overview.housingGrowth }}%</span>
            </div>
          </div>
        </div>
      </div>

      <div class="chart-grid">
        <div class="chart-card">
          <h4>年龄分布</h4>
          <div class="chart-container">
            <!-- 这里放置年龄分布图表 -->
          </div>
        </div>

        <div class="chart-card">
          <h4>供养类型分布</h4>
          <div class="chart-container">
            <!-- 这里放置供养类型分布图表 -->
          </div>
        </div>
      </div>
    </div>

    <!-- 趋势分析 -->
    <div v-if="currentTab === 'trend'" class="content-section">
      <div class="section-header">
        <h3>趋势分析</h3>
        <div class="header-actions">
          <div class="filter-group">
            <label>分析维度：</label>
            <select v-model="trendForm.dimension">
              <option value="count">人数变化</option>
              <option value="amount">金额变化</option>
              <option value="medical">医疗救助</option>
              <option value="housing">住房保障</option>
            </select>
          </div>
          <div class="filter-group">
            <label>时间范围：</label>
            <select v-model="trendForm.timeRange">
              <option value="year">年度</option>
              <option value="quarter">季度</option>
              <option value="month">月度</option>
            </select>
          </div>
        </div>
      </div>

      <div class="chart-container trend-chart">
        <!-- 这里放置趋势分析图表 -->
      </div>

      <div class="data-analysis">
        <h4>数据分析</h4>
        <div class="analysis-content">
          <p>{{ trendAnalysis.summary }}</p>
          <ul>
            <li v-for="point in trendAnalysis.points" :key="point">
              {{ point }}
            </li>
          </ul>
        </div>
      </div>
    </div>

    <!-- 分布统计 -->
    <div v-if="currentTab === 'distribution'" class="content-section">
      <div class="section-header">
        <h3>分布统计</h3>
        <div class="header-actions">
          <div class="filter-group">
            <label>统计维度：</label>
            <select v-model="distributionForm.dimension">
              <option value="area">区域分布</option>
              <option value="age">年龄分布</option>
              <option value="type">类型分布</option>
              <option value="status">状态分布</option>
            </select>
          </div>
          <button class="btn-secondary" @click="exportDistribution">
            <FileDown class="btn-icon" />
            导出统计
          </button>
        </div>
      </div>

      <div class="chart-grid">
        <div class="chart-card full-width">
          <h4>{{ distributionTitles[distributionForm.dimension] }}</h4>
          <div class="chart-container">
            <!-- 这里放置分布统计图表 -->
          </div>
        </div>
      </div>

      <div class="table-container">
        <table class="data-table">
          <thead>
            <tr>
              <th>{{ distributionColumns[distributionForm.dimension].name }}</th>
              <th>数量</th>
              <th>占比</th>
              <th>较上期变化</th>
              <th>趋势</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in distributionData" :key="item.key">
              <td>{{ item.name }}</td>
              <td>{{ item.count }}</td>
              <td>{{ item.percentage }}%</td>
              <td>
                <span :class="['change-value', item.change > 0 ? 'up' : 'down']">
                  {{ item.change > 0 ? '+' : '' }}{{ item.change }}%
                </span>
              </td>
              <td>
                <div class="trend-indicator">
                  <component 
                    :is="item.trend === 'up' ? TrendingUp : TrendingDown"
                    class="trend-icon"
                    :class="item.trend"
                  />
                </div>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import {
  BarChart,
  LineChart,
  PieChart,
  Users,
  Wallet,
  Activity,
  Home,
  TrendingUp,
  TrendingDown,
  FileDown
} from 'lucide-vue-next'

// 标签页配置
const tabs = [
  { key: 'overview', label: '数据概览', icon: BarChart },
  { key: 'trend', label: '趋势分析', icon: LineChart },
  { key: 'distribution', label: '分布统计', icon: PieChart }
]

const currentTab = ref('overview')

// 数据概览
const overviewForm = reactive({
  year: '2024',
  month: ''
})

const overview = reactive({
  totalCount: 256,
  countGrowth: 5.2,
  totalAmount: '389,600',
  amountGrowth: 3.8,
  medicalCount: 128,
  medicalDecrease: 2.1,
  housingRate: 95.6,
  housingGrowth: 1.2
})

// 趋势分析
const trendForm = reactive({
  dimension: 'count',
  timeRange: 'year'
})

const trendAnalysis = reactive({
  summary: '根据2024年第一季度数据分析，特困人员总体呈现稳定增长趋势，供养标准持续提升。',
  points: [
    '特困人员数量较去年同期增长5.2%，增速趋于平缓',
    '供养金发放总额增长3.8%，人均供养标准有所提高',
    '医疗救助次数略有下降，反映健康状况整体改善',
    '住房保障覆盖率达到95.6%，基本实现应保尽保'
  ]
})

// 分布统计
const distributionForm = reactive({
  dimension: 'area'
})

const distributionTitles = {
  area: '区域分布统计',
  age: '年龄分布统计',
  type: '类型分布统计',
  status: '状态分布统计'
}

const distributionColumns = {
  area: { name: '区域' },
  age: { name: '年龄段' },
  type: { name: '类型' },
  status: { name: '状态' }
}

const distributionData = ref([
  {
    key: 1,
    name: '西湖区',
    count: 68,
    percentage: 26.5,
    change: 2.1,
    trend: 'up'
  },
  {
    key: 2,
    name: '上城区',
    count: 52,
    percentage: 20.3,
    change: -1.5,
    trend: 'down'
  },
  // 更多测试数据...
])

// 导出方法
const exportOverview = () => {
  console.log('导出概览报告')
}

const exportDistribution = () => {
  console.log('导出分布统计')
}
</script>

<style scoped>
.statistical-analysis {
  padding: 20px;
}

/* 功能导航样式 */
.function-nav {
  display: flex;
  background: white;
  border-radius: 8px;
  margin-bottom: 20px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}

.nav-item {
  padding: 12px 24px;
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  border-right: 1px solid #e9ecef;
}

.nav-item:last-child {
  border-right: none;
}

.nav-item.active {
  background: #e3f2fd;
  color: #27ae60;
}

.nav-icon {
  width: 18px;
  height: 18px;
}

/* 内容区域样式 */
.content-section {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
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
  color: #2c3e50;
}

.header-actions {
  display: flex;
  gap: 12px;
}

/* 统计卡片网格 */
.stats-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 20px;
  margin-bottom: 20px;
}

.stats-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  align-items: center;
  gap: 16px;
}

.stats-icon {
  width: 48px;
  height: 48px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.stats-icon .icon {
  width: 24px;
  height: 24px;
}

.icon.green {
  color: #27ae60;
}

.icon.blue {
  color: #3498db;
}

.icon.orange {
  color: #f39c12;
}

.icon.purple {
  color: #9b59b6;
}

.stats-info {
  flex: 1;
}

.stats-label {
  color: #718096;
  font-size: 14px;
  margin-bottom: 4px;
}

.stats-value {
  font-size: 24px;
  font-weight: 600;
  color: #2c3e50;
  margin-bottom: 4px;
}

.stats-trend {
  display: flex;
  align-items: center;
  gap: 4px;
  font-size: 12px;
}

.trend-icon {
  width: 16px;
  height: 16px;
}

.trend-icon.up {
  color: #27ae60;
}

.trend-icon.down {
  color: #e74c3c;
}

/* 图表网格 */
.chart-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(400px, 1fr));
  gap: 20px;
  margin-bottom: 20px;
}

.chart-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
}

.chart-card.full-width {
  grid-column: 1 / -1;
}

.chart-card h4 {
  margin: 0 0 16px 0;
  color: #2c3e50;
  font-size: 16px;
}

.chart-container {
  height: 300px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #fff;
  border-radius: 4px;
}

.trend-chart {
  height: 400px;
}

/* 数据分析样式 */
.data-analysis {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
}

.data-analysis h4 {
  margin: 0 0 16px 0;
  color: #2c3e50;
  font-size: 16px;
}

.analysis-content p {
  color: #4a5568;
  margin-bottom: 16px;
}

.analysis-content ul {
  list-style: none;
  padding: 0;
  margin: 0;
}

.analysis-content li {
  color: #4a5568;
  margin-bottom: 8px;
  padding-left: 20px;
  position: relative;
}

.analysis-content li::before {
  content: '';
  position: absolute;
  left: 0;
  top: 8px;
  width: 6px;
  height: 6px;
  border-radius: 50%;
  background: #27ae60;
}

/* 表格样式 */
.table-container {
  overflow-x: auto;
  margin-top: 20px;
}

.data-table {
  width: 100%;
  border-collapse: collapse;
}

.data-table th,
.data-table td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #e2e8f0;
}

.data-table th {
  background: #f8f9fa;
  font-weight: 600;
  color: #2c3e50;
}

.data-table tr:hover {
  background: #f8f9fa;
}

.change-value {
  font-weight: 500;
}

.change-value.up {
  color: #27ae60;
}

.change-value.down {
  color: #e74c3c;
}

.trend-indicator {
  display: flex;
  align-items: center;
  justify-content: center;
}

/* 按钮样式 */
.btn-primary,
.btn-secondary {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 8px 16px;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
  border: none;
  transition: all 0.3s;
}

.btn-primary {
  background: #27ae60;
  color: white;
}

.btn-primary:hover {
  background: #219a52;
}

.btn-secondary {
  background: white;
  border: 1px solid #27ae60;
  color: #27ae60;
}

.btn-secondary:hover {
  background: #f0fff4;
}

.btn-icon {
  width: 16px;
  height: 16px;
}

/* 筛选组件样式 */
.filter-group {
  display: flex;
  align-items: center;
  gap: 8px;
}

.filter-group label {
  color: #4a5568;
  white-space: nowrap;
}

.filter-group select {
  padding: 6px 10px;
  border: 1px solid #e2e8f0;
  border-radius: 4px;
  font-size: 14px;
}

/* 日期选择器样式 */
.date-picker {
  display: flex;
  gap: 8px;
}

.date-picker select {
  padding: 6px 10px;
  border: 1px solid #e2e8f0;
  border-radius: 4px;
  font-size: 14px;
}
</style> 