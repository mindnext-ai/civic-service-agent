<template>
  <div class="elderly-page">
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
            <h4 class="card-title">补贴标准</h4>
            <div class="card-content">
              <ul class="standard-list">
                <li>
                  <span class="standard-title">80-89岁</span>
                  <span class="standard-value">每月100元</span>
                </li>
                <li>
                  <span class="standard-title">90-99岁</span>
                  <span class="standard-value">每月200元</span>
                </li>
                <li>
                  <span class="standard-title">100岁以上</span>
                  <span class="standard-value">每月500元</span>
                </li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">办理流程</h4>
            <div class="card-content">
              <ol class="process-list">
                <li>年龄达到标准时自动纳入</li>
                <li>村（居）委会信息采集</li>
                <li>镇街道审核</li>
                <li>民政部门审批</li>
                <li>发放补贴</li>
              </ol>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">所需材料</h4>
            <div class="card-content">
              <ul class="document-list">
                <li>
                  <FileText class="list-icon" />
                  <span>身份证复印件</span>
                </li>
                <li>
                  <FileText class="list-icon" />
                  <span>户口本复印件</span>
                </li>
                <li>
                  <FileText class="list-icon" />
                  <span>银行账户信息</span>
                </li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 老人名册 -->
      <div v-if="activeFunction === 'registry'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">老人名册</h3>
          <div class="section-actions">
            <button class="btn-primary">新增记录</button>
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
                    <th>年龄</th>
                    <th>补贴标准</th>
                    <th>开始时间</th>
                    <th>发放状态</th>
                    <th>操作</th>
                  </tr>
                </thead>
                <tbody>
                  <tr>
                    <td>示例</td>
                    <td>******************</td>
                    <td>85</td>
                    <td>¥100/月</td>
                    <td>2024-01-01</td>
                    <td>正常发放</td>
                    <td>
                      <button class="btn-text">查看</button>
                    </td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>
        </div>
      </div>

      <!-- 统计分析 -->
      <div v-if="activeFunction === 'statistics'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">统计分析</h3>
          <div class="section-actions">
            <button class="btn-primary">导出报表</button>
            <button class="btn-secondary">打印统计</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">年龄分布</h4>
            <div class="card-content">
              <ul class="stats-list">
                <li>
                  <span class="stats-title">80-89岁</span>
                  <span class="stats-value">150人</span>
                </li>
                <li>
                  <span class="stats-title">90-99岁</span>
                  <span class="stats-value">45人</span>
                </li>
                <li>
                  <span class="stats-title">100岁以上</span>
                  <span class="stats-value">5人</span>
                </li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">补贴发放</h4>
            <div class="card-content">
              <ul class="stats-list">
                <li>
                  <span class="stats-title">本月发放人数</span>
                  <span class="stats-value">200人</span>
                </li>
                <li>
                  <span class="stats-title">本月发放金额</span>
                  <span class="stats-value">¥25,000</span>
                </li>
                <li>
                  <span class="stats-title">年度累计金额</span>
                  <span class="stats-value">¥300,000</span>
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
  ClipboardList, Users, BarChart2,
  FileText
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('requirements')

// 功能项列表
const functionItems = ref([
  { key: 'requirements', title: '工作要求及程序', icon: ClipboardList },
  { key: 'registry', title: '老人名册', icon: Users },
  { key: 'statistics', title: '统计分析', icon: BarChart2 }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'requirements': '工作要求及程序',
    'registry': '老人名册',
    'statistics': '统计分析'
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
.elderly-page {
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
.standard-list,
.process-list,
.document-list,
.stats-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.standard-list li,
.document-list li,
.stats-list li {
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

.list-icon {
  width: 16px;
  height: 16px;
  margin-right: 8px;
  color: #0984e3;
}

.standard-list li,
.stats-list li {
  justify-content: space-between;
}

.standard-title,
.stats-title {
  font-weight: 500;
}

.standard-value,
.stats-value {
  color: #0984e3;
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