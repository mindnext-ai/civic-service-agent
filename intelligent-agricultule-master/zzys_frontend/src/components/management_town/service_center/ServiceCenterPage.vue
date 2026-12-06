<template>
  <div class="service-center-page">
    <!-- 主页面 -->
    <div v-if="currentView === 'main'">
      <!-- 页面标题 -->
      <div class="page-header">
        <div class="header-content">
          <h2 class="page-title">便民服务中心</h2>
          <p class="page-subtitle">为群众提供便捷高效的一站式服务</p>
        </div>
        <div class="header-actions">
          <button class="btn-intro">中心介绍</button>
        </div>
      </div>

      <!-- 功能模块网格 -->
      <div class="functions-grid">
        <!-- 低保服务 -->
        <div class="function-card" @click="navigateToWork('subsistence')">
          <div class="function-header">
            <div class="function-icon">
              <Heart class="icon" />
            </div>
            <h3 class="function-title">低保服务</h3>
          </div>
          <div class="function-content">
            <div class="function-item">
              <CircleDot class="item-icon" />
              <span>低保申请</span>
            </div>
            <div class="function-item">
              <CircleDot class="item-icon" />
              <span>政策咨询</span>
            </div>
          </div>
        </div>

        <!-- 特殊关怀 -->
        <div class="function-card" @click="navigateToWork('special-care')">
          <div class="function-header">
            <div class="function-icon">
              <Users class="icon" />
            </div>
            <h3 class="function-title">特殊关怀</h3>
          </div>
          <div class="function-content">
            <div class="function-item">
              <CircleDot class="item-icon" />
              <span>优抚对象</span>
            </div>
            <div class="function-item">
              <CircleDot class="item-icon" />
              <span>残疾人服务</span>
            </div>
          </div>
        </div>

        <!-- 老年服务 -->
        <div class="function-card" @click="navigateToWork('elderly')">
          <div class="function-header">
            <div class="function-icon">
              <UserPlus class="icon" />
            </div>
            <h3 class="function-title">老年服务</h3>
          </div>
          <div class="function-content">
            <div class="function-item">
              <CircleDot class="item-icon" />
              <span>养老补贴</span>
            </div>
            <div class="function-item">
              <CircleDot class="item-icon" />
              <span>居家养老</span>
            </div>
          </div>
        </div>

        <!-- 医疗保障 -->
        <div class="function-card" @click="navigateToWork('medical')">
          <div class="function-header">
            <div class="function-icon">
              <Stethoscope class="icon" />
            </div>
            <h3 class="function-title">医疗保障</h3>
          </div>
          <div class="function-content">
            <div class="function-item">
              <CircleDot class="item-icon" />
              <span>医保服务</span>
            </div>
            <div class="function-item">
              <CircleDot class="item-icon" />
              <span>大病救助</span>
            </div>
          </div>
        </div>

        <!-- 就业服务 -->
        <div class="function-card" @click="navigateToWork('employment')">
          <div class="function-header">
            <div class="function-icon">
              <Briefcase class="icon" />
            </div>
            <h3 class="function-title">就业服务</h3>
          </div>
          <div class="function-content">
            <div class="function-item">
              <CircleDot class="item-icon" />
              <span>就业指导</span>
            </div>
            <div class="function-item">
              <CircleDot class="item-icon" />
              <span>职业培训</span>
            </div>
          </div>
        </div>

        <!-- 住房保障 -->
        <div class="function-card" @click="navigateToWork('housing')">
          <div class="function-header">
            <div class="function-icon">
              <Home class="icon" />
            </div>
            <h3 class="function-title">住房保障</h3>
          </div>
          <div class="function-content">
            <div class="function-item">
              <CircleDot class="item-icon" />
              <span>公租房申请</span>
            </div>
            <div class="function-item">
              <CircleDot class="item-icon" />
              <span>危房改造</span>
            </div>
          </div>
        </div>

        <!-- 教育服务 -->
        <div class="function-card" @click="navigateToWork('education')">
          <div class="function-header">
            <div class="function-icon">
              <GraduationCap class="icon" />
            </div>
            <h3 class="function-title">教育服务</h3>
          </div>
          <div class="function-content">
            <div class="function-item">
              <CircleDot class="item-icon" />
              <span>助学补贴</span>
            </div>
            <div class="function-item">
              <CircleDot class="item-icon" />
              <span>教育资助</span>
            </div>
          </div>
        </div>

        <!-- 便民代办 -->
        <div class="function-card" @click="navigateToWork('agency')">
          <div class="function-header">
            <div class="function-icon">
              <FileText class="icon" />
            </div>
            <h3 class="function-title">便民代办</h3>
          </div>
          <div class="function-content">
            <div class="function-item">
              <CircleDot class="item-icon" />
              <span>证照办理</span>
            </div>
            <div class="function-item">
              <CircleDot class="item-icon" />
              <span>事项代办</span>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 子页面 -->
    <div v-else>
      <!-- 面包屑导航 -->
      <div class="breadcrumb">
        <div class="breadcrumb-item" @click="navigateToMain">便民服务中心</div>
        <ChevronRight class="breadcrumb-icon" />
        <div class="breadcrumb-item">{{ currentWorkTitle }}</div>
        <ChevronRight class="breadcrumb-icon" v-if="currentSubTitle" />
        <div class="breadcrumb-item" v-if="currentSubTitle">{{ currentSubTitle }}</div>
      </div>

      <!-- 组件视图 -->
      <SubsistenceAllowance 
        v-if="currentView === 'subsistence'"
        @update-breadcrumb="updateSubTitle"
      />
      <SpecialCare 
        v-if="currentView === 'special-care'"
        @update-breadcrumb="updateSubTitle"
      />
      <ElderlyService 
        v-if="currentView === 'elderly'"
        @update-breadcrumb="updateSubTitle"
      />
      <MedicalService 
        v-if="currentView === 'medical'"
        @update-breadcrumb="updateSubTitle"
      />
      <EmploymentService 
        v-if="currentView === 'employment'"
        @update-breadcrumb="updateSubTitle"
      />
      <HousingService 
        v-if="currentView === 'housing'"
        @update-breadcrumb="updateSubTitle"
      />
      <EducationService 
        v-if="currentView === 'education'"
        @update-breadcrumb="updateSubTitle"
      />
      <AgencyService 
        v-if="currentView === 'agency'"
        @update-breadcrumb="updateSubTitle"
      />
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { 
  Heart, Users, UserPlus, Stethoscope, Briefcase,
  Home, GraduationCap, FileText, CircleDot, ChevronRight
} from 'lucide-vue-next'

// 导入子组件
import SubsistenceAllowance from './components/SubsistenceAllowance.vue'
import SpecialCare from './components/SpecialCare.vue'
import ElderlyService from './components/ElderlyService.vue'
import MedicalService from './components/MedicalService.vue'
import EmploymentService from './components/EmploymentService.vue'
import HousingService from './components/HousingService.vue'
import EducationService from './components/EducationService.vue'
import AgencyService from './components/AgencyService.vue'

// 当前视图状态
const currentView = ref('main')
const currentWorkTitle = ref('')
const currentSubTitle = ref('')

// 工作标题映射
const workTitles = {
  'subsistence': '低保服务',
  'special-care': '特殊关怀',
  'elderly': '老年服务',
  'medical': '医疗保障',
  'employment': '就业服务',
  'housing': '住房保障',
  'education': '教育服务',
  'agency': '便民代办'
}

// 导航到具体工作页面
const navigateToWork = (work) => {
  currentView.value = work
  currentWorkTitle.value = workTitles[work]
  currentSubTitle.value = ''
}

// 返回主页面
const navigateToMain = () => {
  currentView.value = 'main'
  currentWorkTitle.value = ''
  currentSubTitle.value = ''
}

// 更新子标题
const updateSubTitle = (title) => {
  currentSubTitle.value = title
}
</script>

<style scoped>
.service-center-page {
  width: 100%;
  min-height: 100vh;
  padding: 20px;
  background-color: #f8f9fa;
}

/* 页面标题 */
.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: linear-gradient(135deg, #a8e6cf 0%, #3eaf7c 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(62, 175, 124, 0.15);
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

.btn-intro {
  background: rgba(255, 255, 255, 0.2);
  color: white;
  border: 1px solid rgba(255, 255, 255, 0.4);
  padding: 8px 16px;
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-intro:hover {
  background: rgba(255, 255, 255, 0.3);
}

/* 功能网格 */
.functions-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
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
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.function-header {
  display: flex;
  align-items: center;
  padding: 16px;
  border-bottom: 1px solid #e9ecef;
  background: #f8f9fa;
}

.function-icon {
  width: 40px;
  height: 40px;
  border-radius: 8px;
  background: #a8e6cf;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 12px;
}

.icon {
  width: 24px;
  height: 24px;
  color: white;
}

.function-title {
  font-size: 18px;
  font-weight: 600;
  color: #343a40;
  margin: 0;
}

.function-content {
  padding: 16px;
}

.function-item {
  display: flex;
  align-items: center;
  padding: 8px 0;
  color: #495057;
}

.item-icon {
  width: 16px;
  height: 16px;
  color: #a8e6cf;
  margin-right: 8px;
}

/* 面包屑导航 */
.breadcrumb {
  display: flex;
  align-items: center;
  padding: 12px 16px;
  background: white;
  border-radius: 8px;
  margin-bottom: 20px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  border: 1px solid #e9ecef;
}

.breadcrumb-item {
  color: #495057;
  cursor: pointer;
  transition: color 0.3s ease;
}

.breadcrumb-item:first-child {
  color: #3eaf7c;
}

.breadcrumb-item:hover {
  color: #3eaf7c;
}

.breadcrumb-icon {
  width: 16px;
  height: 16px;
  color: #adb5bd;
  margin: 0 8px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .service-center-page {
    padding: 15px;
  }

  .page-header {
    flex-direction: column;
    text-align: center;
  }

  .header-actions {
    margin-top: 16px;
  }

  .functions-grid {
    grid-template-columns: 1fr;
  }
}
</style> 