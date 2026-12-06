<template>
  <div class="agricultural-management-page">
    <!-- 页面头部 -->
    <div class="page-header">
      <h2>农业生产管理</h2>
      <p>智能种植管理、农产品溯源、农机调度、自然灾害响应</p>
    </div>

    <!-- 功能导航 -->
    <div class="function-nav">
      <el-tabs v-model="activeTab" @tab-click="handleTabClick">
        <el-tab-pane label="农田管理" name="farmland">
          <FarmlandManagement />
        </el-tab-pane>
        <el-tab-pane label="种植计划" name="planting">
          <PlantingPlanManagement />
        </el-tab-pane>
        <el-tab-pane label="农机调度" name="machinery">
          <MachineryManagement />
        </el-tab-pane>
        <el-tab-pane label="智能监控" name="monitoring">
          <SmartMonitoring />
        </el-tab-pane>
        <el-tab-pane label="产品溯源" name="traceability">
          <ProductTraceability />
        </el-tab-pane>
        <el-tab-pane label="灾害预警" name="disaster">
          <DisasterWarning />
        </el-tab-pane>
      </el-tabs>
    </div>
  </div>
</template>

<script>
import { ref } from 'vue'
import FarmlandManagement from './components/FarmlandManagement.vue'
import PlantingPlanManagement from './components/PlantingPlanManagement.vue'
import MachineryManagement from './components/MachineryManagement.vue'
import SmartMonitoring from './components/SmartMonitoring.vue'
import ProductTraceability from './components/ProductTraceability.vue'
import DisasterWarning from './components/DisasterWarning.vue'

export default {
  name: 'AgriculturalManagementPage',
  components: {
    FarmlandManagement,
    PlantingPlanManagement,
    MachineryManagement,
    SmartMonitoring,
    ProductTraceability,
    DisasterWarning
  },
  setup() {
    const activeTab = ref('farmland')

    const handleTabClick = (tab) => {
      console.log('切换到标签页:', tab.props.name)
    }

    return {
      activeTab,
      handleTabClick
    }
  }
}
</script>

<style scoped>
.agricultural-management-page {
  padding: 20px;
  background-color: #f5f5f5;
  min-height: 100vh;
}

.page-header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 30px;
  border-radius: 10px;
  margin-bottom: 20px;
  text-align: center;
}

.page-header h2 {
  margin: 0 0 10px 0;
  font-size: 28px;
  font-weight: 600;
}

.page-header p {
  margin: 0;
  font-size: 16px;
  opacity: 0.9;
}

.function-nav {
  background: white;
  border-radius: 10px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

:deep(.el-tabs__header) {
  margin: 0;
  background-color: #f8f9fa;
  border-bottom: 1px solid #e9ecef;
}

:deep(.el-tabs__nav-wrap) {
  padding: 0 20px;
}

:deep(.el-tabs__item) {
  font-size: 16px;
  font-weight: 500;
  padding: 0 20px;
  height: 50px;
  line-height: 50px;
}

:deep(.el-tabs__item.is-active) {
  color: #667eea;
  font-weight: 600;
}

:deep(.el-tabs__content) {
  padding: 20px;
}
</style>
