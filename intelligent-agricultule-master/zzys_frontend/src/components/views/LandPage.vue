<template>
  <div class="land-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <h2 class="page-title">下曲镇土地资源概况</h2>
      <p class="page-subtitle">全镇土地利用现状与规划分析</p>
    </div>

    <!-- 核心数据卡片 -->
    <div class="stats-grid">
      <div class="stat-card primary">
        <div class="stat-icon">
          <MapPin class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ totalArea.toFixed(1) }}</div>
          <div class="stat-label">总面积 (km²)</div>
          <div class="stat-change">
            人均土地 {{ (totalArea / (totalPopulation / 1000)).toFixed(2) }} 亩
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">
          <Wheat class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ cultivatedLand.toFixed(1) }}</div>
          <div class="stat-label">耕地面积 (km²)</div>
          <div class="stat-change">
            占总面积 {{ ((cultivatedLand / totalArea) * 100).toFixed(1) }}%
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">
          <Trees class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ forestLand.toFixed(1) }}</div>
          <div class="stat-label">林地面积 (km²)</div>
          <div class="stat-change positive">
            <TrendingUp class="trend-icon" />
            森林覆盖率 {{ ((forestLand / totalArea) * 100).toFixed(1) }}%
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">
          <Home class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ constructionLand.toFixed(1) }}</div>
          <div class="stat-label">建设用地 (km²)</div>
          <div class="stat-change">
            人均建设用地 {{ ((constructionLand * 1000000) / totalPopulation).toFixed(0) }} m²
          </div>
        </div>
      </div>
    </div>

    <!-- 详细统计 -->
    <div class="detail-sections">
      <!-- 土地利用结构 -->
      <div class="detail-section">
        <div class="section-header">
          <h3 class="section-title">
            <PieChart class="section-icon" />
            土地利用结构分析
          </h3>
        </div>
        <div class="section-content">
          <div class="land-use-container">
            <!-- 土地利用饼图 -->
            <div class="pie-chart-container">
              <div class="pie-chart">
                <div class="pie-slice" 
                     v-for="(item, index) in landUseTypes" 
                     :key="index"
                     :style="getPieSliceStyle(item, index)"
                     @mouseenter="hoveredSlice = index"
                     @mouseleave="hoveredSlice = -1">
                </div>
                <div class="pie-center">
                  <div class="center-text">土地利用</div>
                  <div class="center-value">{{ totalArea.toFixed(1) }}km²</div>
                </div>
              </div>
              <div class="pie-legend">
                <div v-for="(item, index) in landUseTypes" 
                     :key="index" 
                     class="legend-item"
                     :class="{ active: hoveredSlice === index }">
                  <div class="legend-color" :style="{ backgroundColor: item.color }"></div>
                  <div class="legend-info">
                    <div class="legend-label">{{ item.name }}</div>
                    <div class="legend-value">{{ item.area.toFixed(1) }}km² ({{ item.percentage.toFixed(1) }}%)</div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 土地质量分析 -->
            <div class="land-quality">
              <h4 class="quality-title">土地质量等级</h4>
              <div class="quality-grid">
                <div v-for="(grade, index) in landGrades" :key="index" class="quality-item">
                  <div class="quality-header">
                    <div class="quality-grade" :class="grade.class">{{ grade.grade }}</div>
                    <div class="quality-name">{{ grade.name }}</div>
                  </div>
                  <div class="quality-bar">
                    <div class="quality-fill" 
                         :style="{ width: grade.percentage + '%', backgroundColor: grade.color }">
                    </div>
                  </div>
                  <div class="quality-stats">
                    <span class="quality-area">{{ grade.area.toFixed(1) }}km²</span>
                    <span class="quality-percent">{{ grade.percentage.toFixed(1) }}%</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 耕地详情 -->
      <div class="detail-section">
        <div class="section-header">
          <h3 class="section-title">
            <Wheat class="section-icon" />
            耕地资源详情
          </h3>
        </div>
        <div class="section-content">
          <div class="farmland-grid">
            <!-- 耕地类型 -->
            <div class="farmland-item">
              <h4 class="farmland-title">耕地类型分布</h4>
              <div class="farmland-types">
                <div v-for="(type, index) in farmlandTypes" :key="index" class="farmland-type">
                  <div class="type-header">
                    <component :is="type.icon" class="type-icon" />
                    <span class="type-name">{{ type.name }}</span>
                  </div>
                  <div class="type-stats">
                    <div class="type-area">{{ type.area.toFixed(1) }}km²</div>
                    <div class="type-percent">{{ ((type.area / cultivatedLand) * 100).toFixed(1) }}%</div>
                  </div>
                  <div class="type-bar">
                    <div class="type-fill" :style="{ width: ((type.area / cultivatedLand) * 100) + '%' }"></div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 农作物产量 -->
            <div class="farmland-item">
              <h4 class="farmland-title">主要农作物产量</h4>
              <div class="crop-production">
                <div v-for="(crop, index) in cropProduction" :key="index" class="crop-item">
                  <div class="crop-info">
                    <div class="crop-name">{{ crop.name }}</div>
                    <div class="crop-area">种植面积: {{ crop.area.toFixed(1) }}km²</div>
                  </div>
                  <div class="crop-yield">
                    <div class="yield-amount">{{ crop.yield.toLocaleString() }}</div>
                    <div class="yield-unit">{{ crop.unit }}</div>
                  </div>
                  <div class="crop-trend" :class="crop.trend">
                    <component :is="crop.trend === 'up' ? TrendingUp : TrendingDown" class="trend-icon" />
                    <span>{{ crop.change }}%</span>
                  </div>
                </div>
              </div>
            </div>

            <!-- 土壤类型 -->
            <div class="farmland-item">
              <h4 class="farmland-title">土壤类型分布</h4>
              <div class="soil-types">
                <div v-for="(soil, index) in soilTypes" :key="index" class="soil-item">
                  <div class="soil-color" :style="{ backgroundColor: soil.color }"></div>
                  <div class="soil-info">
                    <div class="soil-name">{{ soil.name }}</div>
                    <div class="soil-description">{{ soil.description }}</div>
                  </div>
                  <div class="soil-stats">
                    <div class="soil-area">{{ soil.area.toFixed(1) }}km²</div>
                    <div class="soil-percent">{{ soil.percentage.toFixed(1) }}%</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 土地规划与保护 -->
      <div class="detail-section">
        <div class="section-header">
          <h3 class="section-title">
            <Shield class="section-icon" />
            土地规划与保护
          </h3>
        </div>
        <div class="section-content">
          <div class="planning-container">
            <!-- 基本农田保护 -->
            <div class="planning-item">
              <div class="planning-header">
                <Shield class="planning-icon protected" />
                <h4 class="planning-title">基本农田保护</h4>
              </div>
              <div class="planning-content">
                <div class="protection-stats">
                  <div class="protection-item">
                    <span class="protection-label">保护面积：</span>
                    <span class="protection-value">{{ basicFarmlandProtection.toFixed(1) }}km²</span>
                  </div>
                  <div class="protection-item">
                    <span class="protection-label">保护率：</span>
                    <span class="protection-value">{{ ((basicFarmlandProtection / cultivatedLand) * 100).toFixed(1) }}%</span>
                  </div>
                  <div class="protection-item">
                    <span class="protection-label">保护区块：</span>
                    <span class="protection-value">{{ protectionBlocks }}个</span>
                  </div>
                </div>
                <div class="protection-measures">
                  <div class="measure-item">
                    <CheckCircle class="measure-icon" />
                    <span>建立保护标识牌</span>
                  </div>
                  <div class="measure-item">
                    <CheckCircle class="measure-icon" />
                    <span>定期土壤检测</span>
                  </div>
                  <div class="measure-item">
                    <CheckCircle class="measure-icon" />
                    <span>严格用途管制</span>
                  </div>
                </div>
              </div>
            </div>

            <!-- 土地整治项目 -->
            <div class="planning-item">
              <div class="planning-header">
                <Settings class="planning-icon development" />
                <h4 class="planning-title">土地整治项目</h4>
              </div>
              <div class="planning-content">
                <div class="project-list">
                  <div v-for="(project, index) in landProjects" :key="index" class="project-item">
                    <div class="project-info">
                      <div class="project-name">{{ project.name }}</div>
                      <div class="project-area">整治面积: {{ project.area.toFixed(1) }}km²</div>
                    </div>
                    <div class="project-status" :class="project.status">
                      <span class="status-text">{{ getStatusText(project.status) }}</span>
                    </div>
                    <div class="project-progress">
                      <div class="progress-bar">
                        <div class="progress-fill" :style="{ width: project.progress + '%' }"></div>
                      </div>
                      <span class="progress-text">{{ project.progress }}%</span>
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 未来规划 -->
            <div class="planning-item">
              <div class="planning-header">
                <Target class="planning-icon future" />
                <h4 class="planning-title">未来发展规划</h4>
              </div>
              <div class="planning-content">
                <div class="future-goals">
                  <div v-for="(goal, index) in futureGoals" :key="index" class="goal-item">
                    <div class="goal-year">{{ goal.year }}</div>
                    <div class="goal-content">
                      <div class="goal-title">{{ goal.title }}</div>
                      <div class="goal-description">{{ goal.description }}</div>
                      <div class="goal-targets">
                        <div v-for="(target, targetIndex) in goal.targets" :key="targetIndex" class="target-item">
                          <ArrowRight class="target-icon" />
                          <span>{{ target }}</span>
                        </div>
                      </div>
                    </div>
                  </div>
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
import { ref } from 'vue'
import { 
  MapPin, Wheat, Trees, Home, PieChart, Shield, TrendingUp, TrendingDown,
  CheckCircle, Settings, Target, ArrowRight, Droplets, Mountain
} from 'lucide-vue-next'

// 基础数据
const totalArea = ref(83.2)
const cultivatedLand = ref(45.6)
const forestLand = ref(28.4)
const constructionLand = ref(6.8)
const totalPopulation = ref(28456)
const basicFarmlandProtection = ref(38.2)
const protectionBlocks = ref(12)

// 悬停状态
const hoveredSlice = ref(-1)

// 土地利用类型
const landUseTypes = ref([
  { name: '耕地', area: 45.6, color: '#4CAF50', percentage: 0 },
  { name: '林地', area: 28.4, color: '#2E7D32', percentage: 0 },
  { name: '建设用地', area: 6.8, color: '#FF5722', percentage: 0 },
  { name: '水域', area: 1.8, color: '#2196F3', percentage: 0 },
  { name: '其他用地', area: 0.6, color: '#9E9E9E', percentage: 0 }
])

// 计算百分比
landUseTypes.value.forEach(item => {
  item.percentage = (item.area / totalArea.value) * 100
})

// 土地质量等级
const landGrades = ref([
  { grade: 'I', name: '优质耕地', area: 18.2, percentage: 39.9, color: '#4CAF50', class: 'grade-1' },
  { grade: 'II', name: '良好耕地', area: 15.8, percentage: 34.6, color: '#8BC34A', class: 'grade-2' },
  { grade: 'III', name: '中等耕地', area: 8.9, percentage: 19.5, color: '#FFC107', class: 'grade-3' },
  { grade: 'IV', name: '一般耕地', area: 2.7, percentage: 5.9, color: '#FF9800', class: 'grade-4' }
])

// 耕地类型
const farmlandTypes = ref([
  { name: '水田', area: 28.3, icon: Droplets },
  { name: '旱地', area: 12.8, icon: Wheat },
  { name: '梯田', area: 4.5, icon: Mountain }
])

// 农作物产量
const cropProduction = ref([
  { name: '水稻', area: 25.2, yield: 15680, unit: '吨', change: 3.2, trend: 'up' },
  { name: '玉米', area: 8.9, yield: 4250, unit: '吨', change: 1.8, trend: 'up' },
  { name: '小麦', area: 6.4, yield: 2890, unit: '吨', change: -0.5, trend: 'down' },
  { name: '油菜', area: 3.2, yield: 980, unit: '吨', change: 2.1, trend: 'up' },
  { name: '蔬菜', area: 1.9, yield: 3200, unit: '吨', change: 4.5, trend: 'up' }
])

// 土壤类型
const soilTypes = ref([
  { name: '红壤', description: '适宜种植水稻、茶叶', area: 32.1, percentage: 70.4, color: '#8D4004' },
  { name: '黄壤', description: '适宜种植玉米、蔬菜', area: 8.9, percentage: 19.5, color: '#DAA520' },
  { name: '水稻土', description: '专门用于水稻种植', area: 4.6, percentage: 10.1, color: '#654321' }
])

// 土地整治项目
const landProjects = ref([
  { name: '东河村高标准农田建设', area: 3.2, status: 'completed', progress: 100 },
  { name: '南山村土地整理项目', area: 2.8, status: 'ongoing', progress: 75 },
  { name: '西河村农田水利改造', area: 1.9, status: 'ongoing', progress: 45 },
  { name: '北岭村梯田修复工程', area: 1.5, status: 'planning', progress: 15 }
])

// 未来规划目标
const futureGoals = ref([
  {
    year: '2025',
    title: '土地集约利用提升',
    description: '完成全镇土地利用总体规划修编，提高土地集约利用水平',
    targets: [
      '完成5个村土地整治项目',
      '新增高标准农田8km²',
      '提升耕地质量等级15%'
    ]
  },
  {
    year: '2030',
    title: '生态保护与发展并重',
    description: '建立完善的土地保护体系，实现可持续发展',
    targets: [
      '森林覆盖率达到40%',
      '基本农田保护率达到95%',
      '建设用地集约利用率提升20%'
    ]
  }
])

// 获取饼图切片样式
const getPieSliceStyle = (item, index) => {
  let startAngle = 0
  for (let i = 0; i < index; i++) {
    startAngle += (landUseTypes.value[i].percentage / 100) * 360
  }
  // const endAngle = startAngle + (item.percentage / 100) * 360
  
  const isHovered = hoveredSlice.value === index
  const scale = isHovered ? 1.05 : 1
  
  return {
    background: `conic-gradient(from ${startAngle}deg, ${item.color} 0deg, ${item.color} ${item.percentage * 3.6}deg, transparent ${item.percentage * 3.6}deg)`,
    transform: `scale(${scale})`,
    zIndex: isHovered ? 10 : 1
  }
}

// 获取项目状态文本
const getStatusText = (status) => {
  const statusMap = {
    'completed': '已完成',
    'ongoing': '进行中',
    'planning': '规划中'
  }
  return statusMap[status] || '未知'
}
</script>

<style scoped>
.land-page {
  width: 100%;
  background-color: #f5f7fa;
  min-height: 100%;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #4CAF50 0%, #2E7D32 100%);
  color: white;
  padding: 30px;
  border-radius: 8px;
  margin-bottom: 30px;
  box-shadow: 0 4px 20px rgba(76, 175, 80, 0.3);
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
  border-left-color: #4CAF50;
  background: linear-gradient(135deg, #E8F5E8 0%, #C8E6C9 100%);
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  background: linear-gradient(135deg, #4CAF50 0%, #2E7D32 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 20px;
}

.stat-card.primary .stat-icon {
  background: linear-gradient(135deg, #2E7D32 0%, #4CAF50 100%);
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
  color: #2E7D32;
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
  background: linear-gradient(135deg, #4CAF50 0%, #2E7D32 100%);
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

/* 土地利用结构 */
.land-use-container {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 40px;
}

.pie-chart-container {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.pie-chart {
  width: 200px;
  height: 200px;
  border-radius: 50%;
  position: relative;
  margin-bottom: 30px;
}

.pie-slice {
  position: absolute;
  width: 100%;
  height: 100%;
  border-radius: 50%;
  transition: all 0.3s ease;
  cursor: pointer;
}

.pie-center {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  width: 80px;
  height: 80px;
  background: white;
  border-radius: 50%;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
}

.center-text {
  font-size: 12px;
  color: #666;
}

.center-value {
  font-size: 14px;
  font-weight: 600;
  color: #2E7D32;
}

.pie-legend {
  display: flex;
  flex-direction: column;
  gap: 12px;
  width: 100%;
}

.legend-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 8px;
  border-radius: 6px;
  transition: all 0.3s ease;
  cursor: pointer;
}

.legend-item:hover,
.legend-item.active {
  background: #f5f7fa;
  transform: translateX(5px);
}

.legend-color {
  width: 16px;
  height: 16px;
  border-radius: 3px;
}

.legend-info {
  flex: 1;
}

.legend-label {
  font-size: 14px;
  font-weight: 500;
  color: #333;
}

.legend-value {
  font-size: 12px;
  color: #666;
}

/* 土地质量 */
.land-quality {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
}

.quality-title {
  font-size: 18px;
  font-weight: 600;
  color: #2E7D32;
  margin-bottom: 20px;
  text-align: center;
}

.quality-grid {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.quality-item {
  background: white;
  border-radius: 8px;
  padding: 15px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.quality-header {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
}

.quality-grade {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: 700;
  color: white;
  margin-right: 12px;
}

.quality-grade.grade-1 { background: #4CAF50; }
.quality-grade.grade-2 { background: #8BC34A; }
.quality-grade.grade-3 { background: #FFC107; }
.quality-grade.grade-4 { background: #FF9800; }

.quality-name {
  font-size: 14px;
  font-weight: 500;
  color: #333;
}

.quality-bar {
  height: 8px;
  background: #e0e0e0;
  border-radius: 4px;
  overflow: hidden;
  margin-bottom: 8px;
}

.quality-fill {
  height: 100%;
  border-radius: 4px;
  transition: width 0.3s ease;
}

.quality-stats {
  display: flex;
  justify-content: space-between;
  font-size: 14px;
}

.quality-area {
  font-weight: 600;
  color: #333;
}

.quality-percent {
  color: #2E7D32;
  font-weight: 600;
}

/* 耕地详情 */
.farmland-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 30px;
}

.farmland-item {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
}

.farmland-title {
  font-size: 16px;
  font-weight: 600;
  color: #2E7D32;
  margin-bottom: 20px;
  text-align: center;
}

/* 耕地类型 */
.farmland-types {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.farmland-type {
  background: white;
  border-radius: 8px;
  padding: 15px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.type-header {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
}

.type-icon {
  width: 20px;
  height: 20px;
  color: #2E7D32;
  margin-right: 10px;
}

.type-name {
  font-size: 14px;
  font-weight: 500;
  color: #333;
}

.type-stats {
  display: flex;
  justify-content: space-between;
  margin-bottom: 8px;
  font-size: 14px;
}

.type-area {
  font-weight: 600;
  color: #333;
}

.type-percent {
  color: #2E7D32;
  font-weight: 600;
}

.type-bar {
  height: 6px;
  background: #e0e0e0;
  border-radius: 3px;
  overflow: hidden;
}

.type-fill {
  height: 100%;
  background: linear-gradient(90deg, #4CAF50, #2E7D32);
  border-radius: 3px;
  transition: width 0.3s ease;
}

/* 农作物产量 */
.crop-production {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.crop-item {
  background: white;
  border-radius: 8px;
  padding: 15px;
  display: flex;
  align-items: center;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.crop-info {
  flex: 1;
}

.crop-name {
  font-size: 14px;
  font-weight: 500;
  color: #333;
  margin-bottom: 4px;
}

.crop-area {
  font-size: 12px;
  color: #666;
}

.crop-yield {
  text-align: center;
  margin: 0 15px;
}

.yield-amount {
  font-size: 16px;
  font-weight: 600;
  color: #2E7D32;
}

.yield-unit {
  font-size: 12px;
  color: #666;
}

.crop-trend {
  display: flex;
  align-items: center;
  gap: 5px;
  font-size: 12px;
  font-weight: 500;
}

.crop-trend.up {
  color: #2e7d32;
}

.crop-trend.down {
  color: #d32f2f;
}

.trend-icon {
  width: 14px;
  height: 14px;
}

/* 土壤类型 */
.soil-types {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.soil-item {
  background: white;
  border-radius: 8px;
  padding: 15px;
  display: flex;
  align-items: center;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.soil-color {
  width: 20px;
  height: 20px;
  border-radius: 4px;
  margin-right: 15px;
}

.soil-info {
  flex: 1;
}

.soil-name {
  font-size: 14px;
  font-weight: 500;
  color: #333;
  margin-bottom: 4px;
}

.soil-description {
  font-size: 12px;
  color: #666;
}

.soil-stats {
  text-align: right;
}

.soil-area {
  font-size: 14px;
  font-weight: 600;
  color: #333;
}

.soil-percent {
  font-size: 12px;
  color: #2E7D32;
}

/* 规划与保护 */
.planning-container {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.planning-item {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
}

.planning-header {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
}

.planning-icon {
  width: 24px;
  height: 24px;
  margin-right: 12px;
}

.planning-icon.protected {
  color: #2E7D32;
}

.planning-icon.development {
  color: #FF9800;
}

.planning-icon.future {
  color: #2196F3;
}

.planning-title {
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

/* 基本农田保护 */
.protection-stats {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 15px;
  margin-bottom: 20px;
}

.protection-item {
  background: white;
  border-radius: 6px;
  padding: 15px;
  display: flex;
  justify-content: space-between;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.protection-label {
  font-size: 14px;
  color: #666;
}

.protection-value {
  font-size: 14px;
  font-weight: 600;
  color: #2E7D32;
}

.protection-measures {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.measure-item {
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 14px;
  color: #333;
}

.measure-icon {
  width: 16px;
  height: 16px;
  color: #2E7D32;
}

/* 土地整治项目 */
.project-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.project-item {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.project-info {
  margin-bottom: 10px;
}

.project-name {
  font-size: 16px;
  font-weight: 500;
  color: #333;
  margin-bottom: 5px;
}

.project-area {
  font-size: 14px;
  color: #666;
}

.project-status {
  display: inline-block;
  padding: 4px 12px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
  margin-bottom: 10px;
}

.project-status.completed {
  background: #E8F5E8;
  color: #2E7D32;
}

.project-status.ongoing {
  background: #FFF3E0;
  color: #FF8F00;
}

.project-status.planning {
  background: #E3F2FD;
  color: #1976D2;
}

.project-progress {
  display: flex;
  align-items: center;
  gap: 10px;
}

.progress-bar {
  flex: 1;
  height: 8px;
  background: #e0e0e0;
  border-radius: 4px;
  overflow: hidden;
}

.progress-fill {
  height: 100%;
  background: linear-gradient(90deg, #4CAF50, #2E7D32);
  border-radius: 4px;
  transition: width 0.3s ease;
}

.progress-text {
  font-size: 12px;
  font-weight: 500;
  color: #2E7D32;
}

/* 未来规划 */
.future-goals {
  display: flex;
  flex-direction: column;
  gap: 25px;
}

.goal-item {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
  border-left: 4px solid #2196F3;
}

.goal-year {
  display: inline-block;
  background: #2196F3;
  color: white;
  padding: 4px 12px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 600;
  margin-bottom: 10px;
}

.goal-title {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 8px;
}

.goal-description {
  font-size: 14px;
  color: #666;
  margin-bottom: 15px;
  line-height: 1.5;
}

.goal-targets {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.target-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
  color: #333;
}

.target-icon {
  width: 14px;
  height: 14px;
  color: #2196F3;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .stats-grid {
    grid-template-columns: 1fr;
  }
  
  .land-use-container {
    grid-template-columns: 1fr;
  }
  
  .farmland-grid {
    grid-template-columns: 1fr;
  }
  
  .protection-stats {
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