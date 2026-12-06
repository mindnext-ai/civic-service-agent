<template>
  <div class="population-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <h2 class="page-title">下曲镇人口概况</h2>
      <p class="page-subtitle">全镇人口统计与分析数据</p>
    </div>

    <!-- 核心数据卡片 -->
    <div class="stats-grid">
      <div class="stat-card primary">
        <div class="stat-icon">
          <Users class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ totalPopulation.toLocaleString() }}</div>
          <div class="stat-label">总人口</div>
          <div class="stat-change positive">
            <TrendingUp class="trend-icon" />
            较去年增长 {{ populationGrowth }}%
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">
          <Home class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ households.toLocaleString() }}</div>
          <div class="stat-label">户数</div>
          <div class="stat-change">
            平均每户 {{ (totalPopulation / households).toFixed(1) }} 人
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">
          <MapPin class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ villages }}</div>
          <div class="stat-label">行政村</div>
          <div class="stat-change">
            平均每村 {{ Math.round(totalPopulation / villages) }} 人
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">
          <Activity class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ populationDensity }}</div>
          <div class="stat-label">人口密度 (人/km²)</div>
          <div class="stat-change">
            相对适中密度
          </div>
        </div>
      </div>
    </div>

    <!-- 详细统计 -->
    <div class="detail-sections">
      <!-- 人口结构 -->
      <div class="detail-section">
        <div class="section-header">
          <h3 class="section-title">
            <PieChart class="section-icon" />
            人口结构分析
          </h3>
        </div>
        <div class="section-content">
          <div class="structure-grid">
            <!-- 性别结构 -->
            <div class="structure-item">
              <h4 class="structure-title">性别构成</h4>
              <div class="gender-stats">
                <div class="gender-item male">
                  <div class="gender-icon">♂</div>
                  <div class="gender-info">
                    <div class="gender-count">{{ malePopulation.toLocaleString() }}</div>
                    <div class="gender-label">男性</div>
                    <div class="gender-percent">{{ ((malePopulation / totalPopulation) * 100).toFixed(1) }}%</div>
                  </div>
                </div>
                <div class="gender-item female">
                  <div class="gender-icon">♀</div>
                  <div class="gender-info">
                    <div class="gender-count">{{ femalePopulation.toLocaleString() }}</div>
                    <div class="gender-label">女性</div>
                    <div class="gender-percent">{{ ((femalePopulation / totalPopulation) * 100).toFixed(1) }}%</div>
                  </div>
                </div>
              </div>
              <div class="gender-ratio">
                性别比例：{{ Math.round((malePopulation / femalePopulation) * 100) }}:100
              </div>
            </div>

            <!-- 年龄结构 -->
            <div class="structure-item">
              <h4 class="structure-title">年龄构成</h4>
              <div class="age-groups">
                <div v-for="(group, index) in ageGroups" :key="index" class="age-group">
                  <div class="age-label">{{ group.label }}</div>
                  <div class="age-bar">
                    <div class="age-fill" :style="{ width: group.percentage + '%' }"></div>
                  </div>
                  <div class="age-stats">
                    <span class="age-count">{{ group.count.toLocaleString() }}</span>
                    <span class="age-percent">{{ group.percentage }}%</span>
                  </div>
                </div>
              </div>
            </div>

            <!-- 文化程度 -->
            <div class="structure-item">
              <h4 class="structure-title">文化程度</h4>
              <div class="education-stats">
                <div v-for="(edu, index) in educationLevels" :key="index" class="education-item">
                  <div class="education-label">{{ edu.label }}</div>
                  <div class="education-data">
                    <div class="education-count">{{ edu.count.toLocaleString() }}</div>
                    <div class="education-percent">{{ edu.percentage }}%</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 人口分布 -->
      <div class="detail-section">
        <div class="section-header">
          <h3 class="section-title">
            <Map class="section-icon" />
            人口分布情况
          </h3>
        </div>
        <div class="section-content">
          <div class="distribution-grid">
            <div v-for="(village, index) in villagePopulation" :key="index" class="village-card">
              <div class="village-header">
                <div class="village-name">{{ village.name }}</div>
                <div class="village-population">{{ village.population.toLocaleString() }}人</div>
              </div>
              <div class="village-details">
                <div class="village-detail">
                  <span class="detail-label">户数：</span>
                  <span class="detail-value">{{ village.households }}户</span>
                </div>
                <div class="village-detail">
                  <span class="detail-label">面积：</span>
                  <span class="detail-value">{{ village.area }}km²</span>
                </div>
                <div class="village-detail">
                  <span class="detail-label">密度：</span>
                  <span class="detail-value">{{ Math.round(village.population / village.area) }}人/km²</span>
                </div>
              </div>
              <div class="village-bar">
                <div class="village-fill" :style="{ width: (village.population / maxVillagePopulation) * 100 + '%' }"></div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 人口变化趋势 -->
      <div class="detail-section">
        <div class="section-header">
          <h3 class="section-title">
            <TrendingUp class="section-icon" />
            人口变化趋势
          </h3>
        </div>
        <div class="section-content">
          <div class="trend-container">
            <div class="trend-chart">
              <div class="chart-header">
                <h4>近十年人口变化</h4>
                <div class="chart-legend">
                  <div class="legend-item">
                    <div class="legend-color total"></div>
                    <span>总人口</span>
                  </div>
                  <div class="legend-item">
                    <div class="legend-color birth"></div>
                    <span>出生率</span>
                  </div>
                </div>
              </div>
              <div class="chart-area">
                <div class="chart-grid">
                  <div v-for="(year, index) in populationTrend" :key="index" class="chart-bar">
                    <div class="bar-container">
                      <div class="population-bar" :style="{ height: (year.population / maxPopulation) * 100 + '%' }">
                        <div class="bar-tooltip">{{ year.population.toLocaleString() }}人</div>
                      </div>
                    </div>
                    <div class="bar-label">{{ year.year }}</div>
                  </div>
                </div>
              </div>
            </div>
            
            <div class="trend-analysis">
              <h4>趋势分析</h4>
              <div class="analysis-points">
                <div class="analysis-point">
                  <CheckCircle class="point-icon positive" />
                  <span>人口总量保持稳定增长态势</span>
                </div>
                <div class="analysis-point">
                  <CheckCircle class="point-icon positive" />
                  <span>年龄结构相对合理，劳动力充足</span>
                </div>
                <div class="analysis-point">
                  <AlertCircle class="point-icon warning" />
                  <span>老龄化趋势需要关注</span>
                </div>
                <div class="analysis-point">
                  <CheckCircle class="point-icon positive" />
                  <span>教育水平逐年提升</span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { 
  Users, Home, MapPin, Activity, PieChart, Map, TrendingUp, 
  CheckCircle, AlertCircle
} from 'lucide-vue-next'

// 基础人口数据
const totalPopulation = ref(28456)
const households = ref(9823)
const villages = ref(15)
const populationDensity = ref(342)
const populationGrowth = ref(1.2)

// 性别数据
const malePopulation = ref(14789)
const femalePopulation = computed(() => totalPopulation.value - malePopulation.value)

// 年龄结构数据
const ageGroups = ref([
  { label: '0-14岁', count: 4268, percentage: 15.0 },
  { label: '15-59岁', count: 19119, percentage: 67.2 },
  { label: '60岁以上', count: 5069, percentage: 17.8 }
])

// 教育程度数据
const educationLevels = ref([
  { label: '大学及以上', count: 3407, percentage: 12.0 },
  { label: '高中/中专', count: 8537, percentage: 30.0 },
  { label: '初中', count: 11382, percentage: 40.0 },
  { label: '小学及以下', count: 5130, percentage: 18.0 }
])

// 村庄人口分布
const villagePopulation = ref([
  { name: '下曲村', population: 3245, households: 1123, area: 8.5 },
  { name: '上曲村', population: 2876, households: 987, area: 7.2 },
  { name: '东河村', population: 2654, households: 891, area: 6.8 },
  { name: '西河村', population: 2432, households: 834, area: 6.1 },
  { name: '南山村', population: 2198, households: 756, area: 9.3 },
  { name: '北岭村', population: 2087, households: 723, area: 8.7 },
  { name: '中心村', population: 1987, households: 689, area: 5.4 },
  { name: '新建村', population: 1876, households: 645, area: 7.9 },
  { name: '团结村', population: 1765, households: 612, area: 6.6 },
  { name: '和谐村', population: 1654, households: 578, area: 5.8 },
  { name: '富民村', population: 1543, households: 534, area: 7.1 },
  { name: '兴旺村', population: 1432, households: 498, area: 6.3 },
  { name: '发展村', population: 1321, households: 456, area: 5.9 },
  { name: '进步村', population: 1210, households: 423, area: 6.4 },
  { name: '幸福村', population: 1176, households: 408, area: 5.7 }
])

// 计算最大村庄人口（用于图表比例）
const maxVillagePopulation = computed(() => {
  return Math.max(...villagePopulation.value.map(v => v.population))
})

// 人口变化趋势数据
const populationTrend = ref([
  { year: '2014', population: 26234 },
  { year: '2015', population: 26456 },
  { year: '2016', population: 26789 },
  { year: '2017', population: 27012 },
  { year: '2018', population: 27345 },
  { year: '2019', population: 27678 },
  { year: '2020', population: 27891 },
  { year: '2021', population: 28123 },
  { year: '2022', population: 28234 },
  { year: '2023', population: 28456 }
])

// 计算最大人口（用于图表比例）
const maxPopulation = computed(() => {
  return Math.max(...populationTrend.value.map(t => t.population))
})
</script>

<style scoped>
.population-page {
  width: 100%;
  background-color: #f5f7fa;
  min-height: 100%;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #1565C0 0%, #0D47A1 100%);
  color: white;
  padding: 30px;
  border-radius: 8px;
  margin-bottom: 30px;
  box-shadow: 0 4px 20px rgba(21, 101, 192, 0.3);
}

.page-title {
  font-size: 28px;
  font-weight: 600;
  margin-bottom: 8px;
}

.page-subtitle {
  font-size: 16px;
  opacity: 0.9;
}

/* 统计卡片网格 */
.stats-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 20px;
  margin-bottom: 30px;
}

.stat-card {
  background: white;
  border-radius: 12px;
  padding: 25px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
  display: flex;
  align-items: center;
  transition: all 0.3s ease;
  border-left: 4px solid #e0e0e0;
}

.stat-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 25px rgba(0, 0, 0, 0.15);
}

.stat-card.primary {
  border-left-color: #1565C0;
  background: linear-gradient(135deg, #E3F2FD 0%, #BBDEFB 100%);
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  background: linear-gradient(135deg, #1565C0 0%, #0D47A1 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 20px;
}

.stat-card.primary .stat-icon {
  background: linear-gradient(135deg, #0D47A1 0%, #1565C0 100%);
}

.icon {
  width: 28px;
  height: 28px;
  color: white;
}

.stat-content {
  flex: 1;
}

.stat-number {
  font-size: 32px;
  font-weight: 700;
  color: #1565C0;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 16px;
  color: #666;
  margin-bottom: 8px;
}

.stat-change {
  display: flex;
  align-items: center;
  font-size: 14px;
  color: #666;
}

.stat-change.positive {
  color: #2e7d32;
}

.trend-icon {
  width: 16px;
  height: 16px;
  margin-right: 5px;
}

/* 详细部分 */
.detail-sections {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.detail-section {
  background: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
}

.section-header {
  background: linear-gradient(135deg, #1565C0 0%, #0D47A1 100%);
  color: white;
  padding: 20px 30px;
}

.section-title {
  display: flex;
  align-items: center;
  font-size: 20px;
  font-weight: 600;
}

.section-icon {
  width: 24px;
  height: 24px;
  margin-right: 12px;
}

.section-content {
  padding: 30px;
}

/* 人口结构 */
.structure-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 30px;
}

.structure-item {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
}

.structure-title {
  font-size: 18px;
  font-weight: 600;
  color: #1565C0;
  margin-bottom: 20px;
  text-align: center;
}

/* 性别统计 */
.gender-stats {
  display: flex;
  gap: 20px;
  margin-bottom: 15px;
}

.gender-item {
  flex: 1;
  background: white;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  align-items: center;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.gender-item.male {
  border-left: 4px solid #2196F3;
}

.gender-item.female {
  border-left: 4px solid #E91E63;
}

.gender-icon {
  font-size: 32px;
  font-weight: bold;
  margin-right: 15px;
  width: 50px;
  height: 50px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
}

.gender-item.male .gender-icon {
  background: #2196F3;
}

.gender-item.female .gender-icon {
  background: #E91E63;
}

.gender-info {
  flex: 1;
}

.gender-count {
  font-size: 24px;
  font-weight: 700;
  color: #333;
}

.gender-label {
  font-size: 14px;
  color: #666;
  margin: 5px 0;
}

.gender-percent {
  font-size: 16px;
  font-weight: 600;
  color: #1565C0;
}

.gender-ratio {
  text-align: center;
  font-size: 14px;
  color: #666;
  background: white;
  padding: 10px;
  border-radius: 6px;
}

/* 年龄组 */
.age-groups {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.age-group {
  background: white;
  border-radius: 8px;
  padding: 15px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.age-label {
  font-size: 14px;
  font-weight: 600;
  color: #333;
  margin-bottom: 8px;
}

.age-bar {
  height: 8px;
  background: #e0e0e0;
  border-radius: 4px;
  overflow: hidden;
  margin-bottom: 8px;
}

.age-fill {
  height: 100%;
  background: linear-gradient(90deg, #1565C0, #2196F3);
  border-radius: 4px;
  transition: width 0.3s ease;
}

.age-stats {
  display: flex;
  justify-content: space-between;
  font-size: 14px;
}

.age-count {
  font-weight: 600;
  color: #333;
}

.age-percent {
  color: #1565C0;
  font-weight: 600;
}

/* 教育程度 */
.education-stats {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.education-item {
  background: white;
  border-radius: 8px;
  padding: 15px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.education-label {
  font-size: 14px;
  color: #333;
  font-weight: 500;
}

.education-data {
  display: flex;
  align-items: center;
  gap: 15px;
}

.education-count {
  font-size: 16px;
  font-weight: 600;
  color: #1565C0;
}

.education-percent {
  font-size: 14px;
  color: #666;
}

/* 人口分布 */
.distribution-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 20px;
}

.village-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  transition: all 0.3s ease;
  border-left: 4px solid #1565C0;
}

.village-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.village-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.village-name {
  font-size: 16px;
  font-weight: 600;
  color: #1565C0;
}

.village-population {
  font-size: 18px;
  font-weight: 700;
  color: #333;
}

.village-details {
  display: flex;
  flex-direction: column;
  gap: 8px;
  margin-bottom: 15px;
}

.village-detail {
  display: flex;
  justify-content: space-between;
  font-size: 14px;
}

.detail-label {
  color: #666;
}

.detail-value {
  color: #333;
  font-weight: 500;
}

.village-bar {
  height: 6px;
  background: #e0e0e0;
  border-radius: 3px;
  overflow: hidden;
}

.village-fill {
  height: 100%;
  background: linear-gradient(90deg, #1565C0, #2196F3);
  border-radius: 3px;
  transition: width 0.3s ease;
}

/* 趋势分析 */
.trend-container {
  display: grid;
  grid-template-columns: 2fr 1fr;
  gap: 30px;
}

.trend-chart {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
}

.chart-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.chart-header h4 {
  font-size: 16px;
  font-weight: 600;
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

.legend-color.total {
  background: #1565C0;
}

.legend-color.birth {
  background: #2e7d32;
}

.chart-area {
  height: 200px;
  position: relative;
}

.chart-grid {
  display: flex;
  align-items: end;
  height: 100%;
  gap: 8px;
  padding: 0 10px;
}

.chart-bar {
  flex: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  height: 100%;
}

.bar-container {
  flex: 1;
  width: 100%;
  display: flex;
  align-items: end;
  position: relative;
}

.population-bar {
  width: 100%;
  background: linear-gradient(180deg, #1565C0 0%, #2196F3 100%);
  border-radius: 4px 4px 0 0;
  min-height: 20px;
  position: relative;
  transition: all 0.3s ease;
}

.population-bar:hover {
  background: linear-gradient(180deg, #0D47A1 0%, #1565C0 100%);
}

.bar-tooltip {
  position: absolute;
  top: -30px;
  left: 50%;
  transform: translateX(-50%);
  background: #333;
  color: white;
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 12px;
  white-space: nowrap;
  opacity: 0;
  transition: opacity 0.3s ease;
}

.population-bar:hover .bar-tooltip {
  opacity: 1;
}

.bar-label {
  margin-top: 8px;
  font-size: 12px;
  color: #666;
  text-align: center;
}

.trend-analysis {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
}

.trend-analysis h4 {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 20px;
}

.analysis-points {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.analysis-point {
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 14px;
  color: #333;
}

.point-icon {
  width: 20px;
  height: 20px;
  flex-shrink: 0;
}

.point-icon.positive {
  color: #2e7d32;
}

.point-icon.warning {
  color: #ff8f00;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .stats-grid {
    grid-template-columns: 1fr;
  }
  
  .structure-grid {
    grid-template-columns: 1fr;
  }
  
  .gender-stats {
    flex-direction: column;
  }
  
  .trend-container {
    grid-template-columns: 1fr;
  }
  
  .distribution-grid {
    grid-template-columns: 1fr;
  }
  
  .page-header {
    padding: 20px;
  }
  
  .section-content {
    padding: 20px;
  }
}
</style>