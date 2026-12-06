<template>
  <div class="economic-development-page">
    <!-- 主页面 -->
    <div v-if="currentView === 'main'">
      <!-- 页面标题 -->
      <div class="page-header">
        <div class="header-content">
          <h2 class="page-title">经济发展办</h2>
          <p class="page-subtitle">经济发展办公室职能清单</p>
        </div>
        <div class="header-actions">
          <button class="btn-intro">部门介绍</button>
        </div>
      </div>

      <!-- 功能模块网格 -->
      <div class="functions-grid">
        <!-- 农业（一产） -->
        <div class="function-card" @click="navigateToWork('agriculture')">
          <div class="function-header">
            <div class="function-icon">
              <Sprout class="icon" />
            </div>
            <div class="function-title">农业（一产）</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责种植业、畜牧业、林业果木、水利渠系等工作
          </div>
        </div>

        <!-- 工业（二产） -->
        <div class="function-card" @click="navigateToWork('industry')">
          <div class="function-header">
            <div class="function-icon">
              <Factory class="icon" />
            </div>
            <div class="function-title">工业（二产）</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责小微企业服务等工作
          </div>
        </div>

        <!-- 服务业（三产） -->
        <div class="function-card" @click="navigateToWork('service')">
          <div class="function-header">
            <div class="function-icon">
              <Store class="icon" />
            </div>
            <div class="function-title">服务业（三产）</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责经营场所台账等工作
          </div>
        </div>

        <!-- 耕地保护 -->
        <div class="function-card" @click="navigateToWork('farmland-protection')">
          <div class="function-header">
            <div class="function-icon">
              <Map class="icon" />
            </div>
            <div class="function-title">耕地保护</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责土地经营权证办理、耕地流出图斑信息等工作
          </div>
        </div>

        <!-- 一事一议 -->
        <div class="function-card" @click="navigateToWork('one-matter')">
          <div class="function-header">
            <div class="function-icon">
              <FileText class="icon" />
            </div>
            <div class="function-title">一事一议</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责村级一事一议资料、档案资料目录等工作
          </div>
        </div>

        <!-- 生态环保 -->
        <div class="function-card" @click="navigateToWork('eco-protection')">
          <div class="function-header">
            <div class="function-icon">
              <Leaf class="icon" />
            </div>
            <div class="function-title">生态环保</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责黑臭水体、秸秆禁烧、散乱污排查等工作
          </div>
        </div>

        <!-- 乡村振兴 -->
        <div class="function-card" @click="navigateToWork('rural-revitalization')">
          <div class="function-header">
            <div class="function-icon">
              <Home class="icon" />
            </div>
            <div class="function-title">乡村振兴</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责防返贫监测、驻村帮扶、人居环境整治等工作
          </div>
        </div>

        <!-- 合同清理 -->
        <div class="function-card" @click="navigateToWork('contract-management')">
          <div class="function-header">
            <div class="function-icon">
              <FileCheck class="icon" />
            </div>
            <div class="function-title">合同清理</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责合同清理工作要求及流程、资料等工作
          </div>
        </div>

        <!-- 农业托管 -->
        <div class="function-card" @click="navigateToWork('agriculture-trust')">
          <div class="function-header">
            <div class="function-icon">
              <Tractor class="icon" />
            </div>
            <div class="function-title">农业托管</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责农业托管文件、合同、申请等工作
          </div>
        </div>
      </div>

      <!-- 常用功能 -->
      <div class="common-functions">
        <div class="section-header">
          <h3 class="section-title">常用功能</h3>
        </div>
        <div class="common-functions-grid">
          <div class="common-function-item" @click="quickAccess('agriculture', 'planting')">
            <div class="common-function-icon">
              <Sprout class="icon" />
            </div>
            <div class="common-function-text">种植业</div>
          </div>
          <div class="common-function-item" @click="quickAccess('rural-revitalization', 'poverty-prevention')">
            <div class="common-function-icon">
              <AlertTriangle class="icon" />
            </div>
            <div class="common-function-text">防返贫监测</div>
          </div>
          <div class="common-function-item" @click="quickAccess('eco-protection', 'water-management')">
            <div class="common-function-icon">
              <Droplets class="icon" />
            </div>
            <div class="common-function-text">黑臭水体</div>
          </div>
          <div class="common-function-item" @click="quickAccess('farmland-protection', 'land-rights')">
            <div class="common-function-icon">
              <FileSpreadsheet class="icon" />
            </div>
            <div class="common-function-text">土地经营权证</div>
          </div>
          <div class="common-function-item" @click="quickAccess('agriculture-trust', 'trust-application')">
            <div class="common-function-icon">
              <ClipboardCheck class="icon" />
            </div>
            <div class="common-function-text">托管申请</div>
          </div>
          <div class="common-function-item" @click="quickAccess('rural-revitalization', 'environment')">
            <div class="common-function-icon">
              <TreePine class="icon" />
            </div>
            <div class="common-function-text">人居环境</div>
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
  Sprout, Factory, Store, Map, FileText, Leaf, Home, FileCheck, Tractor,
  ChevronRight, AlertTriangle, Droplets, FileSpreadsheet, ClipboardCheck, TreePine
} from 'lucide-vue-next'

// 导入子组件
import AgricultureWork from './components/AgricultureWork.vue'
import IndustryWork from './components/IndustryWork.vue'
import ServiceIndustryWork from './components/ServiceIndustryWork.vue'
import LandProtectionWork from './components/LandProtectionWork.vue'
import OneThingOneDiscussionWork from './components/OneThingOneDiscussionWork.vue'
import EcoProtectionWork from './components/EcoProtectionWork.vue'
import RuralRevitalizationWork from './components/RuralRevitalizationWork.vue'
import ContractManagementWork from './components/ContractManagementWork.vue'
import AgricultureTrustWork from './components/AgricultureTrustWork.vue'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前视图状态
const currentView = ref('main')
const targetFunction = ref(null)

// 工作模块标题映射
const workTitles = {
  'agriculture': '农业（一产）',
  'industry': '工业（二产）',
  'service': '服务业（三产）',
  'farmland-protection': '耕地保护',
  'one-matter': '一事一议',
  'eco-protection': '生态环保',
  'rural-revitalization': '乡村振兴',
  'contract-management': '合同清理',
  'agriculture-trust': '农业托管'
}

// 导航到工作模块
const navigateToWork = (workType) => {
  currentView.value = workType
  targetFunction.value = null
  // 更新面包屑
  emit('update-breadcrumb', workTitles[workType])
}

// 快速访问功能
const quickAccess = (workType, functionType) => {
  currentView.value = workType
  targetFunction.value = functionType
  // 更新面包屑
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
    'agriculture': AgricultureWork,
    'industry': IndustryWork,
    'service': ServiceIndustryWork,
    'farmland-protection': LandProtectionWork,
    'one-matter': OneThingOneDiscussionWork,
    'eco-protection': EcoProtectionWork,
    'rural-revitalization': RuralRevitalizationWork,
    'contract-management': ContractManagementWork,
    'agriculture-trust': AgricultureTrustWork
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
.economic-development-page {
  /* 适配NavigationBar的content-area布局 */
  width: 100%;
  min-height: calc(100vh - 60px); /* 减去顶部导航栏高度 */
  padding: 0;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #2ecc71 0%, #27ae60 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  box-shadow: 0 2px 10px rgba(46, 204, 113, 0.15);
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
  background: #2ecc71;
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
  background-color: #2ecc71;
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
  background: #2ecc71;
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
  .economic-development-page {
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