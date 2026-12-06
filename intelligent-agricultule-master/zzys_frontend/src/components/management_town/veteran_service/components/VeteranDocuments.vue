<template>
  <div class="veteran-documents-page">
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
            <h4 class="card-title">资料要求</h4>
            <div class="card-content">
              <ul class="content-list">
                <li>退役证件</li>
                <li>身份证明</li>
                <li>户籍资料</li>
                <li>优抚证明</li>
                <li>其他证明材料</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">管理流程</h4>
            <div class="card-content">
              <ol class="process-list">
                <li>资料收集</li>
                <li>分类整理</li>
                <li>电子化存档</li>
                <li>信息维护</li>
              </ol>
            </div>
          </div>
        </div>
      </div>

      <!-- 文件管理 -->
      <div v-if="activeFunction === 'documents'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">文件管理</h3>
          <div class="section-actions">
            <button class="btn-primary">上传文件</button>
            <button class="btn-secondary">文件分类</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">政策文件</h4>
            <div class="card-content">
              <ul class="document-list">
                <li>
                  <FileText class="list-icon" />
                  <span>退役军人保障法</span>
                  <button class="btn-text">查看</button>
                </li>
                <li>
                  <FileText class="list-icon" />
                  <span>优抚政策汇编</span>
                  <button class="btn-text">查看</button>
                </li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">表格文件</h4>
            <div class="card-content">
              <ul class="document-list">
                <li>
                  <FileText class="list-icon" />
                  <span>信息登记表</span>
                  <button class="btn-text">下载</button>
                </li>
                <li>
                  <FileText class="list-icon" />
                  <span>待遇申请表</span>
                  <button class="btn-text">下载</button>
                </li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 档案管理 -->
      <div v-if="activeFunction === 'archives'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">档案管理</h3>
          <div class="section-actions">
            <button class="btn-primary">新增档案</button>
            <button class="btn-secondary">档案统计</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card full-width">
            <div class="table-container">
              <table class="data-table">
                <thead>
                  <tr>
                    <th>档案编号</th>
                    <th>姓名</th>
                    <th>档案类型</th>
                    <th>归档时间</th>
                    <th>存放位置</th>
                    <th>状态</th>
                    <th>操作</th>
                  </tr>
                </thead>
                <tbody>
                  <tr>
                    <td>A2024001</td>
                    <td>示例</td>
                    <td>退役档案</td>
                    <td>2024-01-01</td>
                    <td>档案室-A区</td>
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
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, defineEmits } from 'vue'
import { 
  ClipboardList, FileText, Archive
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('requirements')

// 功能项列表
const functionItems = ref([
  { key: 'requirements', title: '工作要求及程序', icon: ClipboardList },
  { key: 'documents', title: '文件管理', icon: FileText },
  { key: 'archives', title: '档案管理', icon: Archive }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'requirements': '工作要求及程序',
    'documents': '文件管理',
    'archives': '档案管理'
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
.veteran-documents-page {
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
.document-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.content-list li,
.document-list li {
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

.document-list li {
  justify-content: space-between;
}

.document-list li span {
  flex: 1;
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