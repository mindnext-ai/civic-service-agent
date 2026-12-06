<template>
  <div class="party-government-page">
    <!-- 主页面 -->
    <div v-if="currentView === 'main'">
      <!-- 页面标题 -->
      <div class="page-header">
        <div class="header-content">
          <h2 class="page-title">党政办</h2>
          <p class="page-subtitle">党政办公室职能清单</p>
        </div>
        <div class="header-actions">
          <button class="btn-intro">部门介绍</button>
        </div>
      </div>

      <!-- 功能模块网格 -->
      <div class="functions-grid">
        <!-- 人民武装 -->
        <div class="function-card" @click="navigateToWork('armed-forces')">
          <div class="function-header">
            <div class="function-icon">
              <Shield class="icon" />
            </div>
            <div class="function-title">人民武装</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责征兵工作、武装走访等人民武装工作
          </div>
        </div>

        <!-- 人大政协 -->
        <div class="function-card" @click="navigateToWork('congress-cppcc')">
          <div class="function-header">
            <div class="function-icon">
              <Users class="icon" />
            </div>
            <div class="function-title">人大政协</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责人大工作、政协工作等民主政治建设
          </div>
        </div>

        <!-- 综合保障 -->
        <div class="function-card" @click="navigateToWork('comprehensive-support')">
          <div class="function-header">
            <div class="function-icon">
              <Settings class="icon" />
            </div>
            <div class="function-title">综合保障</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责文书资料、公车使用、会务管理等综合保障工作
          </div>
        </div>

        <!-- 档案管理 -->
        <div class="function-card" @click="navigateToWork('archive-management')">
          <div class="function-header">
            <div class="function-icon">
              <FolderOpen class="icon" />
            </div>
            <div class="function-title">档案管理</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责档案管理制度、档案目录、查阅等档案管理工作
          </div>
        </div>

        <!-- 内部财务 -->
        <div class="function-card" @click="navigateToWork('internal-finance')">
          <div class="function-header">
            <div class="function-icon">
              <Calculator class="icon" />
            </div>
            <div class="function-title">内部财务</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责预算编制、资产管理、财务报告等内部财务工作
          </div>
        </div>

        <!-- 后勤保障 -->
        <div class="function-card" @click="navigateToWork('logistics-support')">
          <div class="function-header">
            <div class="function-icon">
              <Truck class="icon" />
            </div>
            <div class="function-title">后勤保障</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责管理制度、资产管理明细等后勤保障工作
          </div>
        </div>
      </div>

      <!-- 常用功能 -->
      <div class="common-functions">
        <div class="section-header">
          <h3 class="section-title">常用功能</h3>
        </div>
        <div class="common-functions-grid">
          <div class="common-function-item" @click="quickAccess('armed-forces', 'conscription')">
            <div class="common-function-icon">
              <UserPlus class="icon" />
            </div>
            <div class="common-function-text">征兵工作</div>
          </div>
          <div class="common-function-item" @click="quickAccess('congress-cppcc', 'congress-meeting')">
            <div class="common-function-icon">
              <Users class="icon" />
            </div>
            <div class="common-function-text">人代会</div>
          </div>
          <div class="common-function-item" @click="quickAccess('comprehensive-support', 'document-management')">
            <div class="common-function-icon">
              <FileText class="icon" />
            </div>
            <div class="common-function-text">文书资料</div>
          </div>
          <div class="common-function-item" @click="quickAccess('archive-management', 'archive-system')">
            <div class="common-function-icon">
              <Archive class="icon" />
            </div>
            <div class="common-function-text">档案制度</div>
          </div>
          <div class="common-function-item" @click="quickAccess('internal-finance', 'budget')">
            <div class="common-function-icon">
              <DollarSign class="icon" />
            </div>
            <div class="common-function-text">预算编制</div>
          </div>
          <div class="common-function-item" @click="quickAccess('logistics-support', 'asset-management')">
            <div class="common-function-icon">
              <Package class="icon" />
            </div>
            <div class="common-function-text">资产管理</div>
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
  Shield, Users, Settings, FolderOpen, Calculator, Truck,
  UserPlus, FileText, Archive, DollarSign, Package, ChevronRight
} from 'lucide-vue-next'

// 导入子组件
import ArmedForcesWork from './components/ArmedForcesWork.vue'
import CongressCppccWork from './components/CongressCppccWork.vue'
import ComprehensiveSupportWork from './components/ComprehensiveSupportWork.vue'
import ArchiveManagementWork from './components/ArchiveManagementWork.vue'
import InternalFinanceWork from './components/InternalFinanceWork.vue'
import LogisticsSupportWork from './components/LogisticsSupportWork.vue'

const emit = defineEmits(['update-breadcrumb'])

// 当前视图状态
const currentView = ref('main')
const targetFunction = ref(null)

// 工作模块标题映射
const workTitles = {
  'armed-forces': '人民武装',
  'congress-cppcc': '人大政协',
  'comprehensive-support': '综合保障',
  'archive-management': '档案管理',
  'internal-finance': '内部财务',
  'logistics-support': '后勤保障'
}

// 导航到工作模块
const navigateToWork = (workType) => {
  currentView.value = workType
  targetFunction.value = null
  // 更新面包屑
  emit('update-breadcrumb', [workTitles[workType]])
}

// 快速访问功能
const quickAccess = (workType, functionType) => {
  currentView.value = workType
  targetFunction.value = functionType
  // 更新面包屑
  emit('update-breadcrumb', [workTitles[workType]])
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
    'armed-forces': ArmedForcesWork,
    'congress-cppcc': CongressCppccWork,
    'comprehensive-support': ComprehensiveSupportWork,
    'archive-management': ArchiveManagementWork,
    'internal-finance': InternalFinanceWork,
    'logistics-support': LogisticsSupportWork
  }
  return components[currentView.value]
}

// 监听视图变化，更新面包屑
watch(currentView, (newView) => {
  if (newView === 'main') {
    emit('update-breadcrumb', null)
  } else {
    emit('update-breadcrumb', [workTitles[newView]])
  }
}, { immediate: true })
</script>

<style scoped>
.party-government-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 0;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #28a745 0%, #1e7e34 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  box-shadow: 0 2px 10px rgba(40, 167, 69, 0.15);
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
  background: #28a745;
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
  background-color: #28a745;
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
  background: #28a745;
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
  .party-government-page {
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
