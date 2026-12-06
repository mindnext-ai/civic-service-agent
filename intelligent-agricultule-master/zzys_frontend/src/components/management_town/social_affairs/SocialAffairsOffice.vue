<template>
  <div class="social-affairs-page">
    <!-- 主页面 -->
    <div v-if="currentView === 'main'">
      <!-- 页面标题 -->
      <div class="page-header">
        <div class="header-content">
          <h2 class="page-title">社会事务办</h2>
          <p class="page-subtitle">社会事务办公室职能清单</p>
        </div>
        <div class="header-actions">
          <button class="btn-intro">部门介绍</button>
        </div>
      </div>

      <!-- 功能模块网格 -->
      <div class="functions-grid">
        <!-- 综治工作 -->
        <div class="function-card" @click="navigateToWork('comprehensive-governance')">
          <div class="function-header">
            <div class="function-icon">
              <Shield class="icon" />
            </div>
            <div class="function-title">综治工作</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责矛调信访、禁毒铲毒、重点特殊人群、国家安全、网格管理等工作
          </div>
        </div>

        <!-- 应急工作 -->
        <div class="function-card" @click="navigateToWork('emergency-work')">
          <div class="function-header">
            <div class="function-icon">
              <AlertTriangle class="icon" />
            </div>
            <div class="function-title">应急工作</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责安全生产、防汛抗旱、危房改造等工作
          </div>
        </div>

        <!-- 文旅工作 -->
        <div class="function-card" @click="navigateToWork('culture-tourism')">
          <div class="function-header">
            <div class="function-icon">
              <Camera class="icon" />
            </div>
            <div class="function-title">文旅工作</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责旅游资料、红色文化、卫生健康等工作
          </div>
        </div>

        <!-- 民政工作 -->
        <div class="function-card" @click="navigateToWork('civil-affairs')">
          <div class="function-header">
            <div class="function-icon">
              <Heart class="icon" />
            </div>
            <div class="function-title">民政工作</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责冬春救助、低保、五保、残疾救助、鳏寡孤独等工作
          </div>
        </div>
      </div>

      <!-- 常用功能 -->
      <div class="common-functions">
        <div class="section-header">
          <h3 class="section-title">常用功能</h3>
        </div>
        <div class="common-functions-grid">
          <div class="common-function-item" @click="quickAccess('comprehensive-governance', 'mediation')">
            <div class="common-function-icon">
              <Users class="icon" />
            </div>
            <div class="common-function-text">矛调信访</div>
          </div>
          <div class="common-function-item" @click="quickAccess('emergency-work', 'safety-production')">
            <div class="common-function-icon">
              <HardHat class="icon" />
            </div>
            <div class="common-function-text">安全生产</div>
          </div>
          <div class="common-function-item" @click="quickAccess('civil-affairs', 'subsistence-allowance')">
            <div class="common-function-icon">
              <Banknote class="icon" />
            </div>
            <div class="common-function-text">低保管理</div>
          </div>
          <div class="common-function-item" @click="quickAccess('comprehensive-governance', 'grid-management')">
            <div class="common-function-icon">
              <Grid3x3 class="icon" />
            </div>
            <div class="common-function-text">网格管理</div>
          </div>
          <div class="common-function-item" @click="quickAccess('emergency-work', 'flood-control')">
            <div class="common-function-icon">
              <CloudRain class="icon" />
            </div>
            <div class="common-function-text">防汛抗旱</div>
          </div>
          <div class="common-function-item" @click="quickAccess('culture-tourism', 'health')">
            <div class="common-function-icon">
              <Stethoscope class="icon" />
            </div>
            <div class="common-function-text">卫生健康</div>
          </div>
        </div>
      </div>
    </div>

    <!-- 子页面内容 -->
    <div v-else class="work-detail-page">
      <component :is="getCurrentWorkComponent()" :initial-function="targetFunction" @update-breadcrumb="handleSubBreadcrumb" />
    </div>
  </div>
</template>

<script setup>
import { ref, watch, defineEmits } from 'vue'
import { 
  Shield, AlertTriangle, Camera, Heart, ChevronRight, Users, HardHat, 
  Banknote, Grid3x3, CloudRain, Stethoscope
} from 'lucide-vue-next'

// 导入子组件
import ComprehensiveGovernanceWork from './components/ComprehensiveGovernanceWork.vue'
import EmergencyWork from './components/EmergencyWork.vue'
import CultureTourismWork from './components/CultureTourismWork.vue'
import CivilAffairsWork from './components/CivilAffairsWork.vue'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前视图状态
const currentView = ref('main')
const targetFunction = ref(null)

// 工作模块标题映射
const workTitles = {
  'comprehensive-governance': '综治工作',
  'emergency-work': '应急工作',
  'culture-tourism': '文旅工作',
  'civil-affairs': '民政工作'
}

// 导航到工作模块
const navigateToWork = (workType) => {
  currentView.value = workType
  targetFunction.value = null
  emit('update-breadcrumb', workTitles[workType])
}

// 快速访问功能
const quickAccess = (workType, functionType) => {
  currentView.value = workType
  targetFunction.value = functionType
  emit('update-breadcrumb', workTitles[workType])
}

// 处理子组件面包屑更新
const handleSubBreadcrumb = (subBreadcrumb) => {
  const currentWorkTitle = workTitles[currentView.value]
  if (Array.isArray(subBreadcrumb)) {
    emit('update-breadcrumb', [currentWorkTitle, ...subBreadcrumb])
  } else if (subBreadcrumb) {
    emit('update-breadcrumb', [currentWorkTitle, subBreadcrumb])
  } else {
    emit('update-breadcrumb', [currentWorkTitle])
  }
}

// 获取当前工作组件
const getCurrentWorkComponent = () => {
  const components = {
    'comprehensive-governance': ComprehensiveGovernanceWork,
    'emergency-work': EmergencyWork,
    'culture-tourism': CultureTourismWork,
    'civil-affairs': CivilAffairsWork
  }
  return components[currentView.value]
}

// 监听视图变化，更新面包屑
watch(currentView, (newView) => {
  if (newView === 'main') {
    emit('update-breadcrumb', null)
  } else {
    emit('update-breadcrumb', workTitles[newView])
  }
}, { immediate: true })
</script>

<style scoped>
.social-affairs-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 0;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #3498db 0%, #2980b9 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  box-shadow: 0 2px 10px rgba(52, 152, 219, 0.15);
}

.page-title {
  font-size: 24px;
  font-weight: 600;
  margin-bottom: 6px;
}

.page-subtitle {
  font-size: 14px;
  opacity: 0.9;
}

.header-actions {
  display: flex;
  align-items: center;
}

.btn-intro {
  background: rgba(255, 255, 255, 0.2);
  color: white;
  border: 1px solid rgba(255, 255, 255, 0.3);
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-intro:hover {
  background: rgba(255, 255, 255, 0.3);
}

/* 功能模块网格 */
.functions-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 20px;
  margin-bottom: 30px;
}

.function-card {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  border: 1px solid #e9ecef;
  overflow: hidden;
  cursor: pointer;
  transition: all 0.3s ease;
}

.function-card:hover {
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  transform: translateY(-2px);
}

.function-header {
  display: flex;
  align-items: center;
  padding: 16px 20px;
  border-bottom: 1px solid #e9ecef;
  background-color: #f8f9fa;
}

.function-icon {
  width: 40px;
  height: 40px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 12px;
  background: #3498db;
  color: white;
}

.function-icon .icon {
  width: 20px;
  height: 20px;
}

.function-title {
  font-size: 18px;
  font-weight: 600;
  color: #343a40;
  flex: 1;
}

.nav-arrow {
  width: 24px;
  height: 24px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #6c757d;
  transition: transform 0.3s ease;
}

.function-card:hover .nav-arrow {
  transform: translateX(4px);
}

.arrow-icon {
  width: 16px;
  height: 16px;
}

.function-description {
  padding: 12px 20px;
  font-size: 14px;
  color: #6c757d;
}

/* 常用功能 */
.common-functions {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  border: 1px solid #e9ecef;
  padding: 20px;
}

.section-header {
  margin-bottom: 20px;
  position: relative;
  padding-left: 12px;
}

.section-header::before {
  content: "";
  position: absolute;
  left: 0;
  top: 50%;
  transform: translateY(-50%);
  width: 4px;
  height: 18px;
  background-color: #3498db;
  border-radius: 2px;
}

.section-title {
  font-size: 18px;
  font-weight: 600;
  color: #343a40;
  margin: 0;
}

.common-functions-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(150px, 1fr));
  gap: 16px;
}

.common-function-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 16px;
  border-radius: 8px;
  background-color: #f8f9fa;
  cursor: pointer;
  transition: all 0.3s ease;
}

.common-function-item:hover {
  background-color: #e9ecef;
  transform: translateY(-2px);
}

.common-function-icon {
  width: 48px;
  height: 48px;
  border-radius: 50%;
  background: #3498db;
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 12px;
}

.common-function-icon .icon {
  width: 24px;
  height: 24px;
}

.common-function-text {
  font-size: 14px;
  color: #495057;
  text-align: center;
}

/* 工作详情页面 */
.work-detail-page {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  border: 1px solid #e9ecef;
  overflow: hidden;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .social-affairs-page {
    padding: 15px;
  }
  
  .page-header {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .header-actions {
    margin-top: 16px;
  }
  
  .functions-grid {
    grid-template-columns: 1fr;
  }
  
  .common-functions-grid {
    grid-template-columns: repeat(3, 1fr);
  }
}

@media (max-width: 576px) {
  .common-functions-grid {
    grid-template-columns: 1fr 1fr;
  }
}
</style>
