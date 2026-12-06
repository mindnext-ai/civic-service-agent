<template>
  <div class="training-page">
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
      <!-- 培训计划 -->
      <div v-if="activeFunction === 'plan'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">培训计划</h3>
          <div class="section-actions">
            <button class="btn-primary">新增计划</button>
            <button class="btn-secondary">计划管理</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">培训类型</h4>
            <div class="card-content">
              <div class="training-types">
                <div class="training-item">
                  <div class="training-title">入职培训</div>
                  <div class="training-desc">新入职执法人员培训</div>
                </div>
                <div class="training-item">
                  <div class="training-title">定期培训</div>
                  <div class="training-desc">执法人员定期业务培训</div>
                </div>
                <div class="training-item">
                  <div class="training-title">专项培训</div>
                  <div class="training-desc">特定领域执法专项培训</div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 法规学习 -->
      <div v-if="activeFunction === 'study'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">法规学习</h3>
          <div class="section-actions">
            <button class="btn-primary">上传资料</button>
            <button class="btn-secondary">资料管理</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">学习资料</h4>
            <div class="card-content">
              <ul class="study-list">
                <li>法律法规汇编</li>
                <li>执法案例分析</li>
                <li>执法程序指南</li>
                <li>执法文书范本</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 考核管理 -->
      <div v-if="activeFunction === 'assessment'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">考核管理</h3>
          <div class="section-actions">
            <button class="btn-primary">发布考核</button>
            <button class="btn-secondary">成绩管理</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">考核内容</h4>
            <div class="card-content">
              <ul class="assessment-list">
                <li>法律知识考试</li>
                <li>执法技能考核</li>
                <li>案例分析测评</li>
                <li>实操演练评估</li>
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
  GraduationCap, BookOpen, ClipboardCheck
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('plan')

// 功能项列表
const functionItems = ref([
  { key: 'plan', title: '培训计划', icon: GraduationCap },
  { key: 'study', title: '法规学习', icon: BookOpen },
  { key: 'assessment', title: '考核管理', icon: ClipboardCheck }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'plan': '培训计划',
    'study': '法规学习',
    'assessment': '考核管理'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '培训计划')
})
</script>

<style scoped>
.training-page {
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

/* 培训类型 */
.training-types {
  display: grid;
  gap: 16px;
}

.training-item {
  padding: 12px;
  border-radius: 4px;
  background: #f8f9fa;
  border: 1px solid #e9ecef;
}

.training-title {
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.training-desc {
  font-size: 14px;
  color: #6c757d;
}

/* 列表样式 */
.study-list,
.assessment-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.study-list li,
.assessment-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  color: #495057;
}

.study-list li:last-child,
.assessment-list li:last-child {
  border-bottom: none;
}
</style> 