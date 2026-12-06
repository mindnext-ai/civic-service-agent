<template>
  <div class="veteran-service-center">
    <!-- 页面标题 -->
    <div class="page-header">
      <h2>退役军人服务站</h2>
      <p>提供退役军人服务和管理</p>
    </div>

    <!-- 服务导航 -->
    <div class="service-nav">
      <div class="nav-grid">
        <!-- 工作管理 -->
        <div class="nav-card" @click="navigateToService('work')">
          <div class="card-icon">
            <Briefcase />
          </div>
          <div class="card-content">
            <h3>工作管理</h3>
            <p>退役军人工作管理</p>
          </div>
        </div>

        <!-- 资料管理 -->
        <div class="nav-card" @click="navigateToService('documents')">
          <div class="card-icon">
            <Files />
          </div>
          <div class="card-content">
            <h3>资料管理</h3>
            <p>退役军人资料管理</p>
          </div>
        </div>
      </div>
    </div>

    <!-- 服务内容区域 -->
    <div class="service-content" v-if="currentService">
      <!-- 面包屑导航 -->
      <div class="breadcrumb">
        <span @click="clearCurrentService">退役军人服务站</span>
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
  Briefcase, Files, ChevronRight
} from 'lucide-vue-next'

// 导入子组件
import VeteranWork from './components/VeteranWork.vue'
import VeteranDocuments from './components/VeteranDocuments.vue'

const router = useRouter()
const currentService = ref('')
const currentBreadcrumb = ref('')

// 服务标题映射
const serviceTitles = {
  'work': '工作管理',
  'documents': '资料管理'
}

// 组件映射
const serviceComponents = {
  'work': VeteranWork,
  'documents': VeteranDocuments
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
.veteran-service-center {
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