<template>
  <div class="veteran-work-page">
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
            <h4 class="card-title">工作内容</h4>
            <div class="card-content">
              <ul class="content-list">
                <li>退役军人信息采集</li>
                <li>优抚对象认定</li>
                <li>待遇发放管理</li>
                <li>就业创业服务</li>
                <li>权益维护</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">工作流程</h4>
            <div class="card-content">
              <ol class="process-list">
                <li>信息登记</li>
                <li>资格审核</li>
                <li>待遇认定</li>
                <li>服务提供</li>
                <li>跟踪回访</li>
              </ol>
            </div>
          </div>
        </div>
      </div>

      <!-- 人员名册 -->
      <div v-if="activeFunction === 'registry'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">人员名册</h3>
          <div class="section-actions">
            <button class="btn-primary">新增人员</button>
            <button class="btn-secondary">导出名册</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card full-width">
            <div class="table-container">
              <table class="data-table">
                <thead>
                  <tr>
                    <th>姓名</th>
                    <th>身份证号</th>
                    <th>退役类别</th>
                    <th>服役时间</th>
                    <th>优抚类别</th>
                    <th>状态</th>
                    <th>操作</th>
                  </tr>
                </thead>
                <tbody>
                  <tr>
                    <td>示例</td>
                    <td>******************</td>
                    <td>士官</td>
                    <td>10年</td>
                    <td>重点优抚对象</td>
                    <td>正常</td>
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

      <!-- 服务管理 -->
      <div v-if="activeFunction === 'services'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">服务管理</h3>
          <div class="section-actions">
            <button class="btn-primary">新增服务</button>
            <button class="btn-secondary">服务统计</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">待遇发放</h4>
            <div class="card-content">
              <ul class="service-list">
                <li>
                  <div class="service-info">
                    <span>优抚补助金</span>
                    <span class="service-status">本月已发放</span>
                  </div>
                  <button class="btn-text">查看</button>
                </li>
                <li>
                  <div class="service-info">
                    <span>医疗补助</span>
                    <span class="service-status">进行中</span>
                  </div>
                  <button class="btn-text">查看</button>
                </li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">就业服务</h4>
            <div class="card-content">
              <ul class="service-list">
                <li>
                  <div class="service-info">
                    <span>职业培训</span>
                    <span class="service-status">报名中</span>
                  </div>
                  <button class="btn-text">查看</button>
                </li>
                <li>
                  <div class="service-info">
                    <span>创业指导</span>
                    <span class="service-status">可预约</span>
                  </div>
                  <button class="btn-text">查看</button>
                </li>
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
  ClipboardList, Users, Settings
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('requirements')

// 功能项列表
const functionItems = ref([
  { key: 'requirements', title: '工作要求及程序', icon: ClipboardList },
  { key: 'registry', title: '人员名册', icon: Users },
  { key: 'services', title: '服务管理', icon: Settings }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'requirements': '工作要求及程序',
    'registry': '人员名册',
    'services': '服务管理'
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
.veteran-work-page {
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
.process-list,
.service-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.content-list li,
.service-list li {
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

.service-list li {
  justify-content: space-between;
}

.service-info {
  display: flex;
  align-items: center;
  gap: 12px;
}

.service-status {
  font-size: 12px;
  color: #0984e3;
  background: #e3f2fd;
  padding: 2px 8px;
  border-radius: 4px;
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