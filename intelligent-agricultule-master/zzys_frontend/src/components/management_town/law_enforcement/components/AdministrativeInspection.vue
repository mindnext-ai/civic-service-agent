<template>
  <div class="inspection-page">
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
      <!-- 检查计划制定 -->
      <div v-if="activeFunction === 'planning'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">检查计划制定</h3>
          <div class="section-actions">
            <button class="btn-primary">新增计划</button>
            <button class="btn-secondary">计划管理</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">计划类型</h4>
            <div class="card-content">
              <div class="plan-types">
                <div class="plan-item">
                  <div class="plan-title">日常检查</div>
                  <div class="plan-desc">定期巡查、例行检查</div>
                </div>
                <div class="plan-item">
                  <div class="plan-title">专项检查</div>
                  <div class="plan-desc">重点领域、专项整治</div>
                </div>
                <div class="plan-item">
                  <div class="plan-title">联合检查</div>
                  <div class="plan-desc">多部门联合执法检查</div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 检查记录管理 -->
      <div v-if="activeFunction === 'records'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">检查记录管理</h3>
          <div class="section-actions">
            <button class="btn-primary">新增记录</button>
            <button class="btn-secondary">记录查询</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">记录要求</h4>
            <div class="card-content">
              <ul class="record-list">
                <li>现场记录完整</li>
                <li>影像资料齐全</li>
                <li>问题清单明确</li>
                <li>整改要求具体</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 检查结果跟踪 -->
      <div v-if="activeFunction === 'tracking'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">检查结果跟踪</h3>
          <div class="section-actions">
            <button class="btn-primary">整改跟踪</button>
            <button class="btn-secondary">结果统计</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">跟踪内容</h4>
            <div class="card-content">
              <ul class="tracking-list">
                <li>整改通知送达</li>
                <li>整改进度监督</li>
                <li>复查验收确认</li>
                <li>结果归档存档</li>
              </ul>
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
  CalendarCheck, ClipboardList, Target
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('planning')

// 功能项列表
const functionItems = ref([
  { key: 'planning', title: '检查计划制定', icon: CalendarCheck },
  { key: 'records', title: '检查记录管理', icon: ClipboardList },
  { key: 'tracking', title: '检查结果跟踪', icon: Target }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'planning': '检查计划制定',
    'records': '检查记录管理',
    'tracking': '检查结果跟踪'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '检查计划制定')
})
</script>

<style scoped>
.inspection-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 20px;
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
  padding: 16px 24px;
  display: flex;
  align-items: center;
  cursor: pointer;
  transition: all 0.3s ease;
  border-right: 1px solid #e9ecef;
  white-space: nowrap;
}

.nav-item:last-child {
  border-right: none;
}

.nav-item:hover {
  background: #f8f9fa;
}

.nav-item.active {
  background: #e3f2fd;
  color: #0984e3;
}

.nav-icon {
  width: 20px;
  height: 20px;
  margin-right: 8px;
}

/* 内容区域 */
.content-section {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  border: 1px solid #e9ecef;
  padding: 20px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.section-title {
  font-size: 20px;
  font-weight: 600;
  color: #343a40;
  margin: 0;
}

.section-actions {
  display: flex;
  gap: 12px;
}

.btn-primary {
  background: #0984e3;
  color: white;
  border: none;
  padding: 8px 16px;
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-primary:hover {
  background: #0b7ddb;
}

.btn-secondary {
  background: white;
  color: #0984e3;
  border: 1px solid #0984e3;
  padding: 8px 16px;
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-secondary:hover {
  background: #e3f2fd;
}

/* 内容卡片 */
.content-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.content-card {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  border: 1px solid #e9ecef;
  padding: 20px;
}

.card-title {
  font-size: 16px;
  font-weight: 600;
  color: #343a40;
  margin: 0 0 16px 0;
}

/* 计划类型 */
.plan-types {
  display: grid;
  gap: 16px;
}

.plan-item {
  padding: 12px;
  border-radius: 4px;
  background: #f8f9fa;
  border: 1px solid #e9ecef;
}

.plan-title {
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.plan-desc {
  font-size: 14px;
  color: #6c757d;
}

/* 列表样式 */
.record-list,
.tracking-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.record-list li,
.tracking-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  color: #495057;
}

.record-list li:last-child,
.tracking-list li:last-child {
  border-bottom: none;
}
</style> 