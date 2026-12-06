<template>
  <div class="party-volunteer-page">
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
      <!-- 工作要求及程序 -->
      <div v-if="activeFunction === 'requirements'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">工作要求及程序</h3>
          <div class="section-actions">
            <button class="btn-primary">查看指南</button>
            <button class="btn-secondary">流程图</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">服务内容</h4>
            <div class="card-content">
              <ul class="content-list">
                <li>志愿者招募</li>
                <li>活动组织</li>
                <li>服务记录</li>
                <li>评优表彰</li>
                <li>培训管理</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">工作流程</h4>
            <div class="card-content">
              <ol class="process-list">
                <li>制定活动计划</li>
                <li>招募志愿者</li>
                <li>组织活动</li>
                <li>记录总结</li>
              </ol>
            </div>
          </div>
        </div>
      </div>

      <!-- 活动管理 -->
      <div v-if="activeFunction === 'activities'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">活动管理</h3>
          <div class="section-actions">
            <button class="btn-primary">发布活动</button>
            <button class="btn-secondary">活动统计</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card full-width">
            <div class="table-container">
              <table class="data-table">
                <thead>
                  <tr>
                    <th>活动名称</th>
                    <th>活动时间</th>
                    <th>活动地点</th>
                    <th>参与人数</th>
                    <th>活动状态</th>
                    <th>操作</th>
                  </tr>
                </thead>
                <tbody>
                  <tr>
                    <td>关爱老人志愿服务</td>
                    <td>2024-01-01</td>
                    <td>敬老院</td>
                    <td>20</td>
                    <td>已完成</td>
                    <td>
                      <button class="btn-text">查看</button>
                      <button class="btn-text">编辑</button>
                    </td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>
        </div>
      </div>

      <!-- 志愿者管理 -->
      <div v-if="activeFunction === 'volunteers'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">志愿者管理</h3>
          <div class="section-actions">
            <button class="btn-primary">新增志愿者</button>
            <button class="btn-secondary">导出信息</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card full-width">
            <div class="table-container">
              <table class="data-table">
                <thead>
                  <tr>
                    <th>姓名</th>
                    <th>联系方式</th>
                    <th>服务时长</th>
                    <th>参与活动</th>
                    <th>状态</th>
                    <th>操作</th>
                  </tr>
                </thead>
                <tbody>
                  <tr>
                    <td>示例</td>
                    <td>13800138000</td>
                    <td>20小时</td>
                    <td>5次</td>
                    <td>活跃</td>
                    <td>
                      <button class="btn-text">查看</button>
                      <button class="btn-text">编辑</button>
                    </td>
                  </tr>
                </tbody>
              </table>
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
  ClipboardList, Calendar, Users
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('requirements')

// 功能项列表
const functionItems = ref([
  { key: 'requirements', title: '工作要求及程序', icon: ClipboardList },
  { key: 'activities', title: '活动管理', icon: Calendar },
  { key: 'volunteers', title: '志愿者管理', icon: Users }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'requirements': '工作要求及程序',
    'activities': '活动管理',
    'volunteers': '志愿者管理'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '工作要求及程序')
})
</script>

<style scoped>
.party-volunteer-page {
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

.btn-text {
  background: none;
  border: none;
  color: #0984e3;
  cursor: pointer;
  padding: 4px 8px;
  font-size: 14px;
}

.btn-text:hover {
  text-decoration: underline;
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

.content-card.full-width {
  grid-column: 1 / -1;
}

.card-title {
  font-size: 16px;
  font-weight: 600;
  color: #343a40;
  margin: 0 0 16px 0;
}

/* 列表样式 */
.content-list,
.process-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.content-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  color: #495057;
  display: flex;
  align-items: center;
}

.process-list li {
  padding: 12px 0;
  border-bottom: 1px solid #e9ecef;
  color: #495057;
}

/* 表格样式 */
.table-container {
  overflow-x: auto;
}

.data-table {
  width: 100%;
  border-collapse: collapse;
}

.data-table th,
.data-table td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #e9ecef;
}

.data-table th {
  background: #f8f9fa;
  font-weight: 600;
  color: #343a40;
}

.data-table td {
  color: #495057;
}

.data-table tr:hover {
  background: #f8f9fa;
}
</style> 