<template>
  <div class="logistics-support-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h2 class="page-title">后勤保障</h2>
        <p class="page-subtitle">负责管理制度、资产管理明细等后勤保障工作</p>
      </div>
    </div>

    <!-- 功能导航 -->
    <div class="function-nav">
      <div class="nav-item" 
           v-for="(item, index) in functionItems" 
           :key="index"
           :class="{ active: activeFunction === item.key }"
           @click="setActiveFunction(item.key)">
        <component :is="item.icon" class="nav-icon" />
        <span class="nav-text">{{ item.title }}</span>
      </div>
    </div>

    <!-- 功能内容 -->
    <div class="function-content">
      <!-- 管理制度 -->
      <div v-if="activeFunction === 'management-system'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">管理制度</h3>
          <div class="section-actions">
            <button class="btn-primary">制度修订</button>
            <button class="btn-secondary">制度查看</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">制度体系</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>后勤服务管理制度</li>
                <li>物资采购管理制度</li>
                <li>设备维护保养制度</li>
                <li>安全管理制度</li>
                <li>节能环保制度</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">管理原则</h4>
            <div class="card-content">
              <div class="management-principles">
                <div class="principle-item">
                  <div class="principle-title">统一管理</div>
                  <div class="principle-desc">统一规划、统一标准、统一管理</div>
                </div>
                <div class="principle-item">
                  <div class="principle-title">服务导向</div>
                  <div class="principle-desc">以服务为宗旨，提高保障水平</div>
                </div>
                <div class="principle-item">
                  <div class="principle-title">节约高效</div>
                  <div class="principle-desc">厉行节约，提高使用效率</div>
                </div>
                <div class="principle-item">
                  <div class="principle-title">安全第一</div>
                  <div class="principle-desc">确保安全，防范风险</div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 资产管理明细 -->
      <div v-if="activeFunction === 'asset-details'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">资产管理明细</h3>
          <div class="section-actions">
            <button class="btn-primary">新增资产</button>
            <button class="btn-secondary">资产盘点</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">资产分类明细</h4>
            <div class="card-content">
              <div class="asset-categories">
                <div class="category-item">
                  <div class="category-title">办公设备</div>
                  <div class="category-desc">电脑、打印机、复印机等</div>
                </div>
                <div class="category-item">
                  <div class="category-title">办公家具</div>
                  <div class="category-desc">桌椅、柜子、沙发等</div>
                </div>
                <div class="category-item">
                  <div class="category-title">车辆设备</div>
                  <div class="category-desc">公务用车及相关设备</div>
                </div>
                <div class="category-item">
                  <div class="category-title">其他资产</div>
                  <div class="category-desc">空调、电器等其他设备</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">管理流程</h4>
            <div class="card-content">
              <div class="asset-process">
                <div class="asset-step">
                  <div class="asset-number">1</div>
                  <div class="asset-content">
                    <div class="asset-title">资产登记</div>
                    <div class="asset-desc">建立资产台账，登记基本信息</div>
                  </div>
                </div>
                <div class="asset-step">
                  <div class="asset-number">2</div>
                  <div class="asset-content">
                    <div class="asset-title">使用管理</div>
                    <div class="asset-desc">规范使用，定期维护保养</div>
                  </div>
                </div>
                <div class="asset-step">
                  <div class="asset-number">3</div>
                  <div class="asset-content">
                    <div class="asset-title">定期盘点</div>
                    <div class="asset-desc">定期盘点，确保账实相符</div>
                  </div>
                </div>
                <div class="asset-step">
                  <div class="asset-number">4</div>
                  <div class="asset-content">
                    <div class="asset-title">处置报废</div>
                    <div class="asset-desc">按程序处置报废资产</div>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">注意事项</h4>
            <div class="card-content">
              <div class="notice-list">
                <div class="notice-item">
                  <AlertCircle class="notice-icon warning" />
                  <div class="notice-content">
                    <div class="notice-title">账实相符</div>
                    <div class="notice-desc">确保资产账面与实物相符</div>
                  </div>
                </div>
                <div class="notice-item">
                  <AlertCircle class="notice-icon info" />
                  <div class="notice-content">
                    <div class="notice-title">及时更新</div>
                    <div class="notice-desc">及时更新资产变动信息</div>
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
import { ref, onMounted, defineEmits } from 'vue'
import { 
  Settings, Package, AlertCircle
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('management-system')

// 功能项列表
const functionItems = ref([
  { key: 'management-system', title: '管理制度', icon: Settings },
  { key: 'asset-details', title: '资产管理明细', icon: Package }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'management-system': '管理制度',
    'asset-details': '资产管理明细'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '管理制度')
})
</script>

<style scoped>
.logistics-support-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 20px;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #fd7e14 0%, #e55a00 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(253, 126, 20, 0.15);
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

/* 功能导航 */
.function-nav {
  display: flex;
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  border: 1px solid #e9ecef;
  margin-bottom: 24px;
  overflow-x: auto;
}

.nav-item {
  display: flex;
  align-items: center;
  padding: 16px 20px;
  cursor: pointer;
  border-bottom: 3px solid transparent;
  transition: all 0.3s ease;
  white-space: nowrap;
}

.nav-item:hover {
  background-color: #f8f9fa;
}

.nav-item.active {
  border-bottom-color: #fd7e14;
  background-color: #f8f9fa;
}

.nav-icon {
  width: 18px;
  height: 18px;
  margin-right: 8px;
  color: #6c757d;
}

.nav-item.active .nav-icon {
  color: #fd7e14;
}

.nav-text {
  font-size: 14px;
  color: #495057;
}

.nav-item.active .nav-text {
  color: #fd7e14;
  font-weight: 500;
}

/* 功能内容 */
.function-content {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  border: 1px solid #e9ecef;
  overflow: hidden;
}

.content-section {
  padding: 24px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
  padding-bottom: 16px;
  border-bottom: 1px solid
}

</style>
