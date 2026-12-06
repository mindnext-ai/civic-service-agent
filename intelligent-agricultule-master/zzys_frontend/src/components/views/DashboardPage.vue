<template>
  <div class="dashboard-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h1 class="page-title">下曲镇信息概览</h1>
        <p class="page-subtitle">全面掌握镇域发展态势，实时监控各项关键指标</p>
        <div class="update-time">
          <Clock class="clock-icon" />
          <span>最后更新：{{ lastUpdateTime }}</span>
        </div>
      </div>
    </div>

    <!-- 核心指标卡片 -->
    <div class="key-metrics">
      <div class="metrics-grid">
        <div class="metric-card population">
          <div class="metric-header">
            <div class="metric-icon">
              <Users class="icon" />
            </div>
            <div class="metric-info">
              <div class="metric-title">人口总数</div>
              <div class="metric-value">{{ totalPopulation.toLocaleString() }}</div>
              <div class="metric-change positive">
                <TrendingUp class="trend-icon" />
                <span>较去年增长 {{ populationGrowth }}%</span>
              </div>
            </div>
          </div>
          <div class="metric-chart">
            <div class="mini-chart">
              <div v-for="(value, index) in populationTrend" :key="index" 
                   class="chart-bar" 
                   :style="{ height: (value / Math.max(...populationTrend)) * 100 + '%' }">
              </div>
            </div>
          </div>
        </div>

        <div class="metric-card economy">
          <div class="metric-header">
            <div class="metric-icon">
              <DollarSign class="icon" />
            </div>
            <div class="metric-info">
              <div class="metric-title">GDP总值</div>
              <div class="metric-value">{{ gdpTotal.toLocaleString() }}万元</div>
              <div class="metric-change positive">
                <TrendingUp class="trend-icon" />
                <span>较去年增长 {{ gdpGrowth }}%</span>
              </div>
            </div>
          </div>
          <div class="metric-chart">
            <div class="mini-chart">
              <div v-for="(value, index) in gdpTrend" :key="index" 
                   class="chart-bar" 
                   :style="{ height: (value / Math.max(...gdpTrend)) * 100 + '%' }">
              </div>
            </div>
          </div>
        </div>

        <div class="metric-card land">
          <div class="metric-header">
            <div class="metric-icon">
              <MapPin class="icon" />
            </div>
            <div class="metric-info">
              <div class="metric-title">土地面积</div>
              <div class="metric-value">{{ totalArea }}km²</div>
              <div class="metric-change">
                <Leaf class="trend-icon" />
                <span>森林覆盖率 {{ forestCoverage }}%</span>
              </div>
            </div>
          </div>
          <div class="metric-chart">
            <div class="land-usage-chart">
              <div class="usage-item" v-for="(usage, index) in landUsage" :key="index"
                   :style="{ width: usage.percentage + '%', backgroundColor: usage.color }">
              </div>
            </div>
          </div>
        </div>

        <div class="metric-card honors">
          <div class="metric-header">
            <div class="metric-icon">
              <Trophy class="icon" />
            </div>
            <div class="metric-info">
              <div class="metric-title">获得荣誉</div>
              <div class="metric-value">{{ totalHonors }}</div>
              <div class="metric-change positive">
                <Award class="trend-icon" />
                <span>国家级荣誉 {{ nationalHonors }} 项</span>
              </div>
            </div>
          </div>
          <div class="metric-chart">
            <div class="honors-distribution">
              <div v-for="(level, index) in honorLevels" :key="index" class="honor-level"
                   :style="{ height: (level.count / totalHonors) * 100 + '%', backgroundColor: level.color }">
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 详细统计面板 -->
    <div class="statistics-panels">
      <!-- 人口统计面板 -->
      <div class="panel population-panel">
        <div class="panel-header">
          <h3 class="panel-title">
            <Users class="panel-icon" />
            人口统计概览
          </h3>
          <button class="view-more-btn" @click="navigateTo('population')">
            查看详情 <ArrowRight class="arrow-icon" />
          </button>
        </div>
        <div class="panel-content">
          <div class="population-stats">
            <div class="stat-grid">
              <div class="stat-item">
                <div class="stat-value">{{ malePopulation.toLocaleString() }}</div>
                <div class="stat-label">男性人口</div>
                <div class="stat-percentage">{{ ((malePopulation / totalPopulation) * 100).toFixed(1) }}%</div>
              </div>
              <div class="stat-item">
                <div class="stat-value">{{ femalePopulation.toLocaleString() }}</div>
                <div class="stat-label">女性人口</div>
                <div class="stat-percentage">{{ ((femalePopulation / totalPopulation) * 100).toFixed(1) }}%</div>
              </div>
              <div class="stat-item">
                <div class="stat-value">{{ averageAge }}</div>
                <div class="stat-label">平均年龄</div>
                <div class="stat-percentage">岁</div>
              </div>
              <div class="stat-item">
                <div class="stat-value">{{ households.toLocaleString() }}</div>
                <div class="stat-label">户数</div>
                <div class="stat-percentage">{{ (totalPopulation / households).toFixed(1) }}人/户</div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 经济发展面板 -->
      <div class="panel economy-panel">
        <div class="panel-header">
          <h3 class="panel-title">
            <BarChart class="panel-icon" />
            经济发展态势
          </h3>
          <button class="view-more-btn" @click="navigateTo('economy')">
            查看详情 <ArrowRight class="arrow-icon" />
          </button>
        </div>
        <div class="panel-content">
          <div class="economy-overview">
            <div class="industry-breakdown">
              <div class="breakdown-chart">
                <div v-for="(industry, index) in industryBreakdown" :key="index" 
                     class="industry-segment"
                     :style="{ 
                       width: industry.percentage + '%', 
                       backgroundColor: industry.color 
                     }">
                </div>
              </div>
              <div class="breakdown-legend">
                <div v-for="(industry, index) in industryBreakdown" :key="index" class="legend-item">
                  <div class="legend-color" :style="{ backgroundColor: industry.color }"></div>
                  <span class="legend-label">{{ industry.name }}</span>
                  <span class="legend-value">{{ industry.percentage }}%</span>
                </div>
              </div>
            </div>
            <div class="economic-indicators">
              <div class="indicator-item">
                <div class="indicator-icon">
                  <Factory class="icon" />
                </div>
                <div class="indicator-content">
                  <div class="indicator-value">{{ enterprises }}</div>
                  <div class="indicator-label">规模企业</div>
                </div>
              </div>
              <div class="indicator-item">
                <div class="indicator-icon">
                  <Briefcase class="icon" />
                </div>
                <div class="indicator-content">
                  <div class="indicator-value">{{ employmentRate }}%</div>
                  <div class="indicator-label">就业率</div>
                </div>
              </div>
              <div class="indicator-item">
                <div class="indicator-icon">
                  <TrendingUp class="icon" />
                </div>
                <div class="indicator-content">
                  <div class="indicator-value">{{ incomeGrowth }}%</div>
                  <div class="indicator-label">收入增长</div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 土地资源面板 -->
      <div class="panel land-panel">
        <div class="panel-header">
          <h3 class="panel-title">
            <Map class="panel-icon" />
            土地资源状况
          </h3>
          <button class="view-more-btn" @click="navigateTo('land')">
            查看详情 <ArrowRight class="arrow-icon" />
          </button>
        </div>
        <div class="panel-content">
          <div class="land-overview">
            <div class="land-distribution">
              <div class="distribution-chart">
                <div v-for="(type, index) in landTypes" :key="index" class="land-type">
                  <div class="type-icon">
                    <component :is="type.icon" class="icon" />
                  </div>
                  <div class="type-info">
                    <div class="type-name">{{ type.name }}</div>
                    <div class="type-area">{{ type.area }}km²</div>
                    <div class="type-percentage">{{ type.percentage }}%</div>
                  </div>
                  <div class="type-bar">
                    <div class="type-fill" :style="{ width: type.percentage + '%', backgroundColor: type.color }"></div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 特色产业面板 -->
      <div class="panel features-panel">
        <div class="panel-header">
          <h3 class="panel-title">
            <Star class="panel-icon" />
            特色产业发展
          </h3>
          <button class="view-more-btn" @click="navigateTo('features')">
            查看详情 <ArrowRight class="arrow-icon" />
          </button>
        </div>
        <div class="panel-content">
          <div class="features-overview">
            <div class="feature-industries">
              <div v-for="(industry, index) in featureIndustries" :key="index" class="feature-item">
                <div class="feature-header">
                  <component :is="industry.icon" class="feature-icon" />
                  <div class="feature-name">{{ industry.name }}</div>
                  <div class="feature-status" :class="industry.status">{{ getStatusText(industry.status) }}</div>
                </div>
                <div class="feature-metrics">
                  <div class="metric">
                    <span class="metric-label">产值：</span>
                    <span class="metric-value">{{ industry.output.toLocaleString() }}万元</span>
                  </div>
                  <div class="metric">
                    <span class="metric-label">增长：</span>
                    <span class="metric-value">{{ industry.growth }}%</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 快速导航 -->
    <div class="quick-navigation">
      <div class="nav-header">
        <h3 class="nav-title">快速导航</h3>
        <p class="nav-subtitle">点击进入各功能模块详细页面</p>
      </div>
      <div class="nav-grid">
        <div v-for="(nav, index) in navigationItems" :key="index" 
             class="nav-item" 
             @click="navigateTo(nav.route)">
          <div class="nav-icon">
            <component :is="nav.icon" class="icon" />
          </div>
          <div class="nav-content">
            <div class="nav-name">{{ nav.name }}</div>
            <div class="nav-description">{{ nav.description }}</div>
          </div>
          <div class="nav-arrow">
            <ArrowRight class="arrow-icon" />
          </div>
        </div>
      </div>
    </div>

    <!-- 工作动态 -->
    <div class="work-updates">
      <div class="updates-header">
        <h3 class="updates-title">
          <Activity class="updates-icon" />
          工作动态
        </h3>
        <div class="updates-time">
          <RefreshCw class="refresh-icon" />
          <span>实时更新</span>
        </div>
      </div>
      <div class="updates-content">
        <div class="updates-list">
          <div v-for="(update, index) in workUpdates" :key="index" class="update-item">
            <div class="update-time">{{ update.time }}</div>
            <div class="update-content">
              <div class="update-title">{{ update.title }}</div>
              <div class="update-description">{{ update.description }}</div>
            </div>
            <div class="update-type" :class="update.type">{{ getUpdateTypeText(update.type) }}</div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { 
  Users, DollarSign, MapPin, Trophy, Award, TrendingUp, ArrowRight, Clock,
  BarChart, Map, Star, Activity, RefreshCw, Leaf, TreePine, Droplets,
  Wheat, Factory, Briefcase, Building, Heart
} from 'lucide-vue-next'

// 基础数据 - 基于下曲镇实际情况
const lastUpdateTime = ref('2024年1月15日 14:30')
const totalPopulation = ref(47979) // 下曲镇户籍人口
const populationGrowth = ref(1.8)
const gdpTotal = ref(19000) // 农业年产值1.9亿元
const gdpGrowth = ref(6.2)
const totalArea = ref(83.2)
const forestCoverage = ref(34.2)
const totalHonors = ref(12) // 简化荣誉数量
const nationalHonors = ref(2)

// 人口相关数据
const malePopulation = ref(24500)
const femalePopulation = ref(23479)
const averageAge = ref(42.5)
const households = ref(15680)

// 经济相关数据
const enterprises = ref(45) // 规模企业数量
const employmentRate = ref(92.5)
const incomeGrowth = ref(8.3)

// 趋势数据
const populationTrend = ref([46000, 46500, 47200, 47600, 47979])
const gdpTrend = ref([15000, 16000, 17000, 18000, 19000])

// 土地使用分布
const landUsage = ref([
  { name: '农用地', percentage: 65, color: '#4CAF50' },
  { name: '建设用地', percentage: 15, color: '#FF9800' },
  { name: '生态用地', percentage: 20, color: '#2196F3' }
])

// 荣誉级别分布
const honorLevels = ref([
  { name: '国家级', count: 2, color: '#D32F2F' },
  { name: '省级', count: 4, color: '#1976D2' },
  { name: '市级', count: 6, color: '#388E3C' }
])

// 年龄分组（暂时注释，后续如需要可启用）
// const ageGroups = ref([
//   { label: '0-14', count: 8500 },
//   { label: '15-29', count: 12800 },
//   { label: '30-44', count: 15200 },
//   { label: '45-59', count: 9180 },
//   { label: '60+', count: 2299 }
// ])

// 产业结构
const industryBreakdown = ref([
  { name: '第一产业', percentage: 45, color: '#4CAF50' },
  { name: '第二产业', percentage: 30, color: '#2196F3' },
  { name: '第三产业', percentage: 25, color: '#FF9800' }
])

// 土地类型
const landTypes = ref([
  { name: '耕地', area: 45.8, percentage: 55, color: '#4CAF50', icon: Wheat },
  { name: '林地', area: 28.5, percentage: 34, color: '#2E7D32', icon: TreePine },
  { name: '水域', area: 5.2, percentage: 6, color: '#1976D2', icon: Droplets },
  { name: '建设用地', area: 3.7, percentage: 5, color: '#FF8F00', icon: Building }
])

// 主要村庄（暂时注释，后续如需要可启用）
// const majorVillages = ref([
//   { name: '东村', position: { x: 70, y: 20 }, connectionStyle: { transform: 'rotate(25deg)', width: '60px' } },
//   { name: '西村', position: { x: 15, y: 30 }, connectionStyle: { transform: 'rotate(-25deg)', width: '50px' } },
//   { name: '南村', position: { x: 45, y: 75 }, connectionStyle: { transform: 'rotate(90deg)', width: '45px' } },
//   { name: '北村', position: { x: 55, y: 10 }, connectionStyle: { transform: 'rotate(15deg)', width: '40px' } }
// ])

// 特色产业
const featureIndustries = ref([
  {
    name: '现代农业',
    icon: Wheat,
    output: 19000,
    growth: 6.2,
    development: 85,
    status: 'leading'
  },
  {
    name: '农产品加工',
    icon: Factory,
    output: 2600,
    growth: 8.5,
    development: 72,
    status: 'growing'
  },
  {
    name: '商贸服务',
    icon: Heart,
    output: 16500,
    growth: 5.8,
    development: 68,
    status: 'stable'
  }
])

// 快速导航
const navigationItems = ref([
  {
    name: '镇情概况',
    description: '查看镇域基本情况',
    icon: Building,
    route: 'overview'
  },
  {
    name: '人口统计',
    description: '详细人口数据分析',
    icon: Users,
    route: 'population'
  },
  {
    name: '经济发展',
    description: '经济指标和发展态势',
    icon: BarChart,
    route: 'economy'
  },
  {
    name: '土地资源',
    description: '土地利用与规划',
    icon: Map,
    route: 'land'
  },
  {
    name: '特色产业',
    description: '特色产业发展情况',
    icon: Star,
    route: 'features'
  },
  {
    name: '获得荣誉',
    description: '荣誉成就展示',
    icon: Trophy,
    route: 'honors'
  }
])

// 工作动态
const workUpdates = ref([
  {
    time: '14:25',
    title: '农业合作社签约仪式',
    description: '与省级农业龙头企业签署战略合作协议',
    type: 'important'
  },
  {
    time: '13:50',
    title: '道路建设项目进展',
    description: '东西主干道改造工程完成80%',
    type: 'progress'
  },
  {
    time: '12:30',
    title: '环保检查通过',
    description: '省环保督察组检查结果优秀',
    type: 'achievement'
  },
  {
    time: '11:15',
    title: '招商引资新突破',
    description: '成功引进高新技术企业2家',
    type: 'important'
  },
  {
    time: '10:40',
    title: '民生工程启动',
    description: '新建社区卫生服务中心开工',
    type: 'progress'
  }
])

// 方法
const navigateTo = (route) => {
  console.log(`导航到: ${route}`)
  // 这里可以实现实际的路由跳转逻辑
}

const getStatusText = (status) => {
  const statusMap = {
    'leading': '主导产业',
    'growing': '成长产业',
    'stable': '稳定发展'
  }
  return statusMap[status] || '未知'
}

// const getLevelText = (level) => {
//   const levelMap = {
//     'national': '国家级',
//     'provincial': '省级',
//     'municipal': '市级',
//     'county': '县级'
//   }
//   return levelMap[level] || '未知'
// }

const getUpdateTypeText = (type) => {
  const typeMap = {
    'important': '重要',
    'progress': '进展',
    'achievement': '成就',
    'notice': '通知'
  }
  return typeMap[type] || '动态'
}

// 数据加载方法
const loadData = async () => {
  try {
    // 暂时使用模拟数据，避免API调用错误
    console.log('使用模拟数据加载仪表板')
    
    // 模拟数据已经在组件初始化时设置好了
    // 这里可以添加一些动态数据更新逻辑
    
    // 更新最后更新时间
    lastUpdateTime.value = new Date().toLocaleString('zh-CN', {
      year: 'numeric',
      month: '2-digit',
      day: '2-digit',
      hour: '2-digit',
      minute: '2-digit'
    })
    
    console.log('仪表板数据加载完成')
    
  } catch (error) {
    console.error('加载数据失败:', error)
    // 即使出错也显示模拟数据
  }
}

// 生命周期
onMounted(() => {
  loadData()
  console.log('仪表板页面已加载')
})
</script>

<style scoped>
.dashboard-page {
  width: 100%;
  background-color: #f5f7fa;
  min-height: 100vh;
  padding: 20px;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #0e5bae 0%, #0a4a8a 100%);
  color: white;
  padding: 30px;
  border-radius: 8px;
  margin-bottom: 30px;
  box-shadow: 0 2px 10px rgba(14, 91, 174, 0.2);
  position: relative;
  overflow: hidden;
}

.header-content {
  position: relative;
  z-index: 1;
}

.page-title {
  font-size: 28px;
  font-weight: 600;
  margin-bottom: 8px;
  color: white;
}

.page-subtitle {
  font-size: 16px;
  opacity: 0.9;
  margin-bottom: 15px;
  color: white;
}

.update-time {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
  opacity: 0.8;
  color: white;
}

.clock-icon {
  width: 16px;
  height: 16px;
}

/* 核心指标卡片 */
.key-metrics {
  margin-bottom: 30px;
}

.metrics-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.metric-card {
  background: white;
  border-radius: 12px;
  padding: 25px;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.08);
  transition: all 0.3s ease;
  border-left: 4px solid #e0e0e0;
  position: relative;
  overflow: hidden;
}

.metric-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 30px rgba(0, 0, 0, 0.15);
}

.metric-card.population {
  border-left-color: #4CAF50;
}

.metric-card.economy {
  border-left-color: #FF9800;
}

.metric-card.land {
  border-left-color: #2196F3;
}

.metric-card.honors {
  border-left-color: #9C27B0;
}

.metric-header {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
}

.metric-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 20px;
}

.metric-card.population .metric-icon {
  background: linear-gradient(135deg, #4CAF50, #2E7D32);
}

.metric-card.economy .metric-icon {
  background: linear-gradient(135deg, #FF9800, #F57C00);
}

.metric-card.land .metric-icon {
  background: linear-gradient(135deg, #2196F3, #1976D2);
}

.metric-card.honors .metric-icon {
  background: linear-gradient(135deg, #9C27B0, #7B1FA2);
}

.metric-icon .icon {
  width: 28px;
  height: 28px;
  color: white;
}

.metric-info {
  flex: 1;
}

.metric-title {
  font-size: 14px;
  color: #666;
  margin-bottom: 5px;
}

.metric-value {
  font-size: 28px;
  font-weight: 700;
  color: #333;
  margin-bottom: 8px;
}

.metric-change {
  display: flex;
  align-items: center;
  gap: 5px;
  font-size: 12px;
  color: #666;
}

.metric-change.positive {
  color: #2E7D32;
}

.trend-icon {
  width: 14px;
  height: 14px;
}

.metric-chart {
  height: 40px;
  margin-top: 15px;
}

.mini-chart {
  display: flex;
  align-items: end;
  height: 100%;
  gap: 3px;
}

.chart-bar {
  flex: 1;
  background: linear-gradient(to top, #e0e0e0, #bdbdbd);
  border-radius: 2px;
  min-height: 10px;
  transition: all 0.3s ease;
}

.metric-card.population .chart-bar {
  background: linear-gradient(to top, #4CAF50, #2E7D32);
}

.metric-card.economy .chart-bar {
  background: linear-gradient(to top, #FF9800, #F57C00);
}

.land-usage-chart {
  display: flex;
  height: 8px;
  border-radius: 4px;
  overflow: hidden;
}

.usage-item {
  height: 100%;
  transition: all 0.3s ease;
}

.honors-distribution {
  display: flex;
  height: 40px;
  gap: 2px;
}

.honor-level {
  flex: 1;
  border-radius: 2px;
  transition: all 0.3s ease;
}

/* 统计面板 */
.statistics-panels {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(400px, 1fr));
  gap: 20px;
  margin-bottom: 30px;
}

.panel {
  background: white;
  border-radius: 12px;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.08);
  overflow: hidden;
  transition: all 0.3s ease;
}

.panel:hover {
  transform: translateY(-3px);
  box-shadow: 0 8px 25px rgba(0, 0, 0, 0.12);
}

.panel-header {
  background: linear-gradient(135deg, #f8f9fa 0%, #e9ecef 100%);
  padding: 20px;
  border-bottom: 1px solid #e0e0e0;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.panel-title {
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

.panel-icon {
  width: 20px;
  height: 20px;
  color: #1976D2;
}

.view-more-btn {
  display: flex;
  align-items: center;
  gap: 5px;
  padding: 8px 15px;
  background: #1976D2;
  color: white;
  border: none;
  border-radius: 20px;
  font-size: 12px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.view-more-btn:hover {
  background: #0D47A1;
  transform: translateX(3px);
}

.arrow-icon {
  width: 14px;
  height: 14px;
}

.panel-content {
  padding: 20px;
}

/* 人口统计面板 */
.population-stats {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.stat-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 15px;
}

.stat-item {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 15px;
  text-align: center;
}

.stat-value {
  font-size: 20px;
  font-weight: 700;
  color: #4CAF50;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 14px;
  color: #666;
  margin-bottom: 3px;
}

.stat-percentage {
  font-size: 12px;
  color: #999;
}

.age-distribution {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 15px;
}

.age-chart {
  display: flex;
  align-items: end;
  height: 80px;
  gap: 8px;
}

.age-bar {
  flex: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 5px;
}

.age-fill {
  width: 100%;
  background: linear-gradient(to top, #4CAF50, #2E7D32);
  border-radius: 2px;
  min-height: 10px;
  transition: all 0.3s ease;
}

.age-label {
  font-size: 12px;
  color: #666;
}

/* 经济发展面板 */
.economy-overview {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.industry-breakdown {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 15px;
}

.breakdown-chart {
  display: flex;
  height: 12px;
  border-radius: 6px;
  overflow: hidden;
  margin-bottom: 15px;
}

.industry-segment {
  height: 100%;
  transition: all 0.3s ease;
}

.breakdown-legend {
  display: flex;
  flex-wrap: wrap;
  gap: 15px;
}

.legend-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 12px;
}

.legend-color {
  width: 12px;
  height: 12px;
  border-radius: 2px;
}

.legend-label {
  color: #666;
}

.legend-value {
  color: #333;
  font-weight: 500;
}

.economic-indicators {
  display: flex;
  gap: 15px;
}

.indicator-item {
  flex: 1;
  background: #f8f9fa;
  border-radius: 8px;
  padding: 15px;
  display: flex;
  align-items: center;
  gap: 12px;
}

.indicator-icon {
  width: 40px;
  height: 40px;
  border-radius: 8px;
  background: #FF9800;
  display: flex;
  align-items: center;
  justify-content: center;
}

.indicator-icon .icon {
  width: 20px;
  height: 20px;
  color: white;
}

.indicator-content {
  text-align: center;
}

.indicator-value {
  font-size: 18px;
  font-weight: 700;
  color: #FF9800;
  margin-bottom: 3px;
}

.indicator-label {
  font-size: 12px;
  color: #666;
}

/* 土地资源面板 */
.land-overview {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.land-distribution {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 15px;
}

.distribution-chart {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.land-type {
  display: flex;
  align-items: center;
  gap: 12px;
}

.type-icon {
  width: 30px;
  height: 30px;
  border-radius: 6px;
  background: #2196F3;
  display: flex;
  align-items: center;
  justify-content: center;
}

.type-icon .icon {
  width: 16px;
  height: 16px;
  color: white;
}

.type-info {
  min-width: 80px;
}

.type-name {
  font-size: 14px;
  color: #333;
  margin-bottom: 2px;
}

.type-area {
  font-size: 12px;
  color: #666;
}

.type-percentage {
  font-size: 12px;
  color: #999;
}

.type-bar {
  flex: 1;
  height: 8px;
  background: #e0e0e0;
  border-radius: 4px;
  overflow: hidden;
}

.type-fill {
  height: 100%;
  border-radius: 4px;
  transition: width 0.3s ease;
}

.land-quality {
  display: flex;
  gap: 15px;
}

.quality-metrics {
  display: flex;
  gap: 15px;
  flex: 1;
}

.quality-item {
  flex: 1;
  background: #f8f9fa;
  border-radius: 8px;
  padding: 15px;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8px;
}

.quality-icon {
  width: 40px;
  height: 40px;
  border-radius: 8px;
  background: #2196F3;
  display: flex;
  align-items: center;
  justify-content: center;
}

.quality-icon .icon {
  width: 20px;
  height: 20px;
  color: white;
}

.quality-content {
  text-align: center;
}

.quality-value {
  font-size: 18px;
  font-weight: 700;
  color: #2196F3;
  margin-bottom: 3px;
}

.quality-label {
  font-size: 12px;
  color: #666;
}

/* 交通运输面板 */
.transport-overview {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.transport-stats {
  display: flex;
  gap: 15px;
}

.transport-item {
  flex: 1;
  background: #f8f9fa;
  border-radius: 8px;
  padding: 15px;
  display: flex;
  align-items: center;
  gap: 12px;
}

.transport-icon {
  width: 40px;
  height: 40px;
  border-radius: 8px;
  background: #607D8B;
  display: flex;
  align-items: center;
  justify-content: center;
}

.transport-icon .icon {
  width: 20px;
  height: 20px;
  color: white;
}

.transport-info {
  text-align: center;
}

.transport-value {
  font-size: 18px;
  font-weight: 700;
  color: #607D8B;
  margin-bottom: 3px;
}

.transport-label {
  font-size: 12px;
  color: #666;
  margin-bottom: 2px;
}

.transport-detail {
  font-size: 11px;
  color: #999;
}

.transport-network {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  height: 200px;
  position: relative;
}

.network-visualization {
  width: 100%;
  height: 100%;
  position: relative;
}

.network-node {
  position: absolute;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 5px;
}

.network-node.central {
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
}

.network-node.village {
  position: absolute;
}

.node-icon {
  width: 30px;
  height: 30px;
  border-radius: 50%;
  background: #607D8B;
  display: flex;
  align-items: center;
  justify-content: center;
}

.network-node.central .node-icon {
  background: #1976D2;
  width: 40px;
  height: 40px;
}

.node-icon .icon {
  width: 16px;
  height: 16px;
  color: white;
}

.node-label {
  font-size: 10px;
  color: #666;
  text-align: center;
}

.connection-line {
  position: absolute;
  top: 15px;
  left: 15px;
  height: 2px;
  background: #bdbdbd;
  transform-origin: left center;
}

/* 特色产业面板 */
.features-overview {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.feature-industries {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.feature-item {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 15px;
}

.feature-header {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 10px;
}

.feature-icon {
  width: 30px;
  height: 30px;
  color: #9C27B0;
}

.feature-name {
  flex: 1;
  font-size: 16px;
  font-weight: 600;
  color: #333;
}

.feature-status {
  padding: 4px 8px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.feature-status.leading {
  background: #E8F5E8;
  color: #2E7D32;
}

.feature-status.growing {
  background: #E3F2FD;
  color: #1976D2;
}

.feature-status.stable {
  background: #FFF3E0;
  color: #F57C00;
}

.feature-metrics {
  display: flex;
  gap: 20px;
  margin-bottom: 10px;
}

.metric {
  font-size: 14px;
}

.metric-label {
  color: #666;
}

.metric-value {
  color: #333;
  font-weight: 500;
}

.feature-progress {
  display: flex;
  align-items: center;
  gap: 10px;
}

.progress-bar {
  flex: 1;
  height: 6px;
  background: #e0e0e0;
  border-radius: 3px;
  overflow: hidden;
}

.progress-fill {
  height: 100%;
  background: linear-gradient(90deg, #9C27B0, #7B1FA2);
  border-radius: 3px;
  transition: width 0.3s ease;
}

.progress-text {
  font-size: 12px;
  color: #666;
}

/* 荣誉成就面板 */
.honors-overview {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.recent-honors {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.honor-item {
  display: flex;
  align-items: center;
  gap: 15px;
  background: #f8f9fa;
  border-radius: 8px;
  padding: 12px;
}

.honor-year {
  background: #9C27B0;
  color: white;
  padding: 6px 10px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 600;
  min-width: 50px;
  text-align: center;
}

.honor-content {
  flex: 1;
}

.honor-title {
  font-size: 14px;
  font-weight: 600;
  color: #333;
  margin-bottom: 3px;
}

.honor-level {
  padding: 2px 6px;
  border-radius: 8px;
  font-size: 11px;
  font-weight: 500;
}

.honor-level.national {
  background: #FFEBEE;
  color: #D32F2F;
}

.honor-level.provincial {
  background: #E3F2FD;
  color: #1976D2;
}

.honor-icon {
  width: 30px;
  height: 30px;
  border-radius: 6px;
  background: #9C27B0;
  display: flex;
  align-items: center;
  justify-content: center;
}

.honor-icon .icon {
  width: 16px;
  height: 16px;
  color: white;
}

.honors-summary {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 15px;
}

.summary-stats {
  display: flex;
  justify-content: space-around;
}

.summary-item {
  text-align: center;
}

.summary-number {
  font-size: 20px;
  font-weight: 700;
  color: #9C27B0;
  margin-bottom: 3px;
}

.summary-label {
  font-size: 12px;
  color: #666;
}

/* 快速导航 */
.quick-navigation {
  background: white;
  border-radius: 12px;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.08);
  padding: 25px;
  margin-bottom: 30px;
}

.nav-header {
  text-align: center;
  margin-bottom: 25px;
}

.nav-title {
  font-size: 20px;
  font-weight: 600;
  color: #333;
  margin-bottom: 8px;
}

.nav-subtitle {
  font-size: 14px;
  color: #666;
}

.nav-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 15px;
}

.nav-item {
  display: flex;
  align-items: center;
  gap: 15px;
  background: #f8f9fa;
  border-radius: 8px;
  padding: 15px;
  cursor: pointer;
  transition: all 0.3s ease;
  border: 2px solid transparent;
}

.nav-item:hover {
  background: white;
  border-color: #1976D2;
  transform: translateY(-2px);
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);
}

.nav-icon {
  width: 40px;
  height: 40px;
  border-radius: 8px;
  background: #1976D2;
  display: flex;
  align-items: center;
  justify-content: center;
}

.nav-icon .icon {
  width: 20px;
  height: 20px;
  color: white;
}

.nav-content {
  flex: 1;
}

.nav-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 3px;
}

.nav-description {
  font-size: 14px;
  color: #666;
}

.nav-arrow {
  width: 20px;
  height: 20px;
  color: #bdbdbd;
  transition: all 0.3s ease;
}

.nav-item:hover .nav-arrow {
  color: #1976D2;
  transform: translateX(3px);
}

/* 工作动态 */
.work-updates {
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
  overflow: hidden;
}

.updates-header {
  background: linear-gradient(135deg, #f8f9fa 0%, #e9ecef 100%);
  padding: 20px;
  border-bottom: 1px solid #e0e0e0;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.updates-title {
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

.updates-icon {
  width: 20px;
  height: 20px;
  color: #4CAF50;
}

.updates-time {
  display: flex;
  align-items: center;
  gap: 5px;
  font-size: 12px;
  color: #666;
}

.refresh-icon {
  width: 14px;
  height: 14px;
  animation: spin 2s linear infinite;
}

@keyframes spin {
  from { transform: rotate(0deg); }
  to { transform: rotate(360deg); }
}

.updates-content {
  padding: 20px;
}

.updates-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.update-item {
  display: flex;
  align-items: center;
  gap: 15px;
  padding: 15px;
  background: #f8f9fa;
  border-radius: 8px;
  transition: all 0.3s ease;
}

.update-item:hover {
  background: white;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.update-time {
  background: #1976D2;
  color: white;
  padding: 6px 10px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 600;
  min-width: 50px;
  text-align: center;
}

.update-content {
  flex: 1;
}

.update-title {
  font-size: 14px;
  font-weight: 600;
  color: #333;
  margin-bottom: 3px;
}

.update-description {
  font-size: 13px;
  color: #666;
}

.update-type {
  padding: 4px 8px;
  border-radius: 12px;
  font-size: 11px;
  font-weight: 500;
}

.update-type.important {
  background: #FFEBEE;
  color: #D32F2F;
}

.update-type.progress {
  background: #E3F2FD;
  color: #1976D2;
}

.update-type.achievement {
  background: #E8F5E8;
  color: #2E7D32;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .statistics-panels {
    grid-template-columns: repeat(auto-fit, minmax(350px, 1fr));
  }
}

@media (max-width: 768px) {
  .dashboard-page {
    padding: 15px;
  }
  
  .metrics-grid {
    grid-template-columns: 1fr;
  }
  
  .statistics-panels {
    grid-template-columns: 1fr;
  }
  
  .stat-grid {
    grid-template-columns: 1fr;
  }
  
  .economic-indicators {
    flex-direction: column;
  }
  
  .transport-stats {
    flex-direction: column;
  }
  
  .quality-metrics {
    flex-direction: column;
  }
  
  .nav-grid {
    grid-template-columns: 1fr;
  }
  
  .page-title {
    font-size: 24px;
  }
  
  .panel-header {
    flex-direction: column;
    gap: 10px;
    align-items: flex-start;
  }
}

@media (max-width: 480px) {
  .metric-header {
    flex-direction: column;
    text-align: center;
    gap: 10px;
  }
  
  .metric-icon {
    margin-right: 0;
  }
  
  .breakdown-legend {
    flex-direction: column;
    gap: 8px;
  }
  
  .feature-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 8px;
  }
  
  .feature-metrics {
    flex-direction: column;
    gap: 8px;
  }
}
</style>