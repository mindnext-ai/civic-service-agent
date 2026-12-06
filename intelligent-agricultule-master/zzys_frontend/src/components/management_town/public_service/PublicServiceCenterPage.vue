<template>
  <div class="public-service-center">
    <!-- 页面标题 -->
    <div class="page-header">
      <h2>便民服务中心</h2>
      <p>提供各类民生服务和行政审批服务</p>
    </div>

    <!-- 服务导航 -->
    <div class="service-nav">
      <div class="nav-grid">
        <!-- 低保服务 -->
        <div class="nav-card" @click="navigateToService('dibao')">
          <div class="card-icon">
            <Heart />
          </div>
          <div class="card-content">
            <h3>低保服务</h3>
            <p>低保申请、审核及管理</p>
          </div>
        </div>

        <!-- 特困供养 -->
        <div class="nav-card" @click="navigateToService('poverty')">
          <div class="card-icon">
            <Helping />
          </div>
          <div class="card-content">
            <h3>特困供养</h3>
            <p>特困人员救助供养</p>
          </div>
        </div>

        <!-- 临时救助 -->
        <div class="nav-card" @click="navigateToService('temp-assistance')">
          <div class="card-icon">
            <LifeBuoy />
          </div>
          <div class="card-content">
            <h3>临时救助</h3>
            <p>临时性生活困难救助</p>
          </div>
        </div>

        <!-- 高龄老人 -->
        <div class="nav-card" @click="navigateToService('elderly')">
          <div class="card-icon">
            <Users />
          </div>
          <div class="card-content">
            <h3>高龄老人</h3>
            <p>高龄老人补贴服务</p>
          </div>
        </div>

        <!-- 残疾人服务 -->
        <div class="nav-card" @click="navigateToService('disabled')">
          <div class="card-icon">
            <Wheelchair />
          </div>
          <div class="card-content">
            <h3>残疾人服务</h3>
            <p>残疾证办理及服务</p>
          </div>
        </div>

        <!-- 护理补贴 -->
        <div class="nav-card" @click="navigateToService('care-subsidy')">
          <div class="card-icon">
            <FirstAid />
          </div>
          <div class="card-content">
            <h3>护理补贴</h3>
            <p>护理补贴申请及发放</p>
          </div>
        </div>

        <!-- 行政审批 -->
        <div class="nav-card" @click="navigateToService('administrative')">
          <div class="card-icon">
            <FileCheck />
          </div>
          <div class="card-content">
            <h3>行政审批</h3>
            <p>各类行政审批服务</p>
          </div>
        </div>

        <!-- 计生服务 -->
        <div class="nav-card" @click="navigateToService('family-planning')">
          <div class="card-icon">
            <Baby />
          </div>
          <div class="card-content">
            <h3>计生服务</h3>
            <p>计划生育相关服务</p>
          </div>
        </div>
      </div>
    </div>

    <!-- 服务内容区域 -->
    <div class="service-content" v-if="currentService">
      <!-- 面包屑导航 -->
      <div class="breadcrumb">
        <span @click="clearCurrentService">便民服务中心</span>
        <ChevronRight class="breadcrumb-icon" />
        <span>{{ serviceTitles[currentService] }}</span>
        <template v-if="currentBreadcrumb">
          <ChevronRight class="breadcrumb-icon" />
          <span>{{ currentBreadcrumb }}</span>
        </template>
      </div>

      <!-- 组件内容 -->
      <component 
        :is="currentComponent" 
        @update-breadcrumb="updateBreadcrumb"
        v-if="currentComponent"
      />
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRouter } from 'vue-router'
import {
  Heart, Users, LifeBuoy,
  FileCheck, Baby, ChevronRight,
} from 'lucide-vue-next'

// 导入子组件
import DibaoService from './components/DibaoService.vue'
import PovertySupport from './components/PovertySupport.vue'
import TempAssistance from './components/TempAssistance.vue'
import ElderlyService from './components/ElderlyService.vue'
import DisabledService from './components/DisabledService.vue'
import CareSubsidy from './components/CareSubsidy.vue'
import AdministrativeApproval from './components/AdministrativeApproval.vue'
import FamilyPlanningService from './components/FamilyPlanningService.vue'

const router = useRouter()
const currentService = ref('')
const currentBreadcrumb = ref('')

// 服务标题映射
const serviceTitles = {
  'dibao': '低保服务',
  'poverty': '特困供养',
  'temp-assistance': '临时救助',
  'elderly': '高龄老人',
  'disabled': '残疾人服务',
  'care-subsidy': '护理补贴',
  'administrative': '行政审批',
  'family-planning': '计生服务'
}

// 组件映射
const serviceComponents = {
  'dibao': DibaoService,
  'poverty': PovertySupport,
  'temp-assistance': TempAssistance,
  'elderly': ElderlyService,
  'disabled': DisabledService,
  'care-subsidy': CareSubsidy,
  'administrative': AdministrativeApproval,
  'family-planning': FamilyPlanningService
}

// 当前显示的组件
const currentComponent = computed(() => {
  return currentService.value ? serviceComponents[currentService.value] : null
})

// 导航到服务
const navigateToService = (service) => {
  currentService.value = service
  currentBreadcrumb.value = ''
  router.push({ query: { service } })
}

// 清除当前服务
const clearCurrentService = () => {
  currentService.value = ''
  currentBreadcrumb.value = ''
  router.push({ query: {} })
}

// 更新面包屑
const updateBreadcrumb = (breadcrumb) => {
  currentBreadcrumb.value = breadcrumb
}
</script>

<style scoped>
.public-service-center {
  width: 100%;
  min-height: 100vh;
  background-color: #f8f9fa;
  padding: 20px;
}

.page-header {
  margin-bottom: 24px;
  text-align: center;
}

.page-header h2 {
  font-size: 28px;
  color: #343a40;
  margin: 0 0 8px 0;
}

.page-header p {
  color: #6c757d;
  margin: 0;
}

/* 服务导航 */
.service-nav {
  margin-bottom: 24px;
}

.nav-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 20px;
}

.nav-card {
  background: white;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  align-items: center;
  cursor: pointer;
  transition: all 0.3s ease;
  border: 1px solid #e9ecef;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
}

.nav-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  border-color: #0984e3;
}

.card-icon {
  width: 48px;
  height: 48px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #e3f2fd;
  border-radius: 12px;
  margin-right: 16px;
  color: #0984e3;
}

.card-content {
  flex: 1;
}

.card-content h3 {
  font-size: 18px;
  color: #343a40;
  margin: 0 0 4px 0;
}

.card-content p {
  font-size: 14px;
  color: #6c757d;
  margin: 0;
}

/* 面包屑导航 */
.breadcrumb {
  display: flex;
  align-items: center;
  padding: 12px 0;
  margin-bottom: 20px;
  color: #495057;
  font-size: 14px;
}

.breadcrumb span {
  cursor: pointer;
}

.breadcrumb span:hover {
  color: #0984e3;
}

.breadcrumb-icon {
  width: 16px;
  height: 16px;
  margin: 0 8px;
  color: #adb5bd;
}

/* 服务内容区域 */
.service-content {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  border: 1px solid #e9ecef;
  padding: 20px;
}
</style> 