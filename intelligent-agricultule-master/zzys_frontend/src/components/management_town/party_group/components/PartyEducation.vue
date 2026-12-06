<template>
  <div class="party-education-page">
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
            <h4 class="card-title">教育内容</h4>
            <div class="card-content">
              <ul class="education-list">
                <li>
                  <Book class="list-icon" />
                  <span>党的理论教育</span>
                </li>
                <li>
                  <Flag class="list-icon" />
                  <span>党性教育</span>
                </li>
                <li>
                  <History class="list-icon" />
                  <span>党史教育</span>
                </li>
                <li>
                  <Target class="list-icon" />
                  <span>专题教育</span>
                </li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">教育形式</h4>
            <div class="card-content">
              <ul class="form-list">
                <li>
                  <Users class="list-icon" />
                  <span>集中培训</span>
                </li>
                <li>
                  <Monitor class="list-icon" />
                  <span>在线学习</span>
                </li>
                <li>
                  <MessageSquare class="list-icon" />
                  <span>专题讨论</span>
                </li>
                <li>
                  <FileText class="list-icon" />
                  <span>自学考核</span>
                </li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">工作流程</h4>
            <div class="card-content">
              <ol class="process-list">
                <li>制定教育计划</li>
                <li>组织学习培训</li>
                <li>考核评估</li>
                <li>建档管理</li>
                <li>总结反馈</li>
              </ol>
            </div>
          </div>
        </div>
      </div>

      <!-- 教育资料 -->
      <div v-if="activeFunction === 'materials'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">教育资料</h3>
          <div class="section-actions">
            <button class="btn-primary">上传资料</button>
            <button class="btn-secondary">资料管理</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">学习材料</h4>
            <div class="card-content">
              <ul class="document-list">
                <li>
                  <FileText class="list-icon" />
                  <span>党章学习资料</span>
                  <button class="btn-text">下载</button>
                </li>
                <li>
                  <FileText class="list-icon" />
                  <span>理论学习文件</span>
                  <button class="btn-text">下载</button>
                </li>
                <li>
                  <FileText class="list-icon" />
                  <span>专题教育材料</span>
                  <button class="btn-text">下载</button>
                </li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">表格资料</h4>
            <div class="card-content">
              <ul class="document-list">
                <li>
                  <FileText class="list-icon" />
                  <span>学习记录表</span>
                  <button class="btn-text">下载</button>
                </li>
                <li>
                  <FileText class="list-icon" />
                  <span>考核评估表</span>
                  <button class="btn-text">下载</button>
                </li>
                <li>
                  <FileText class="list-icon" />
                  <span>总结报告模板</span>
                  <button class="btn-text">下载</button>
                </li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 学习记录 -->
      <div v-if="activeFunction === 'records'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">学习记录</h3>
          <div class="section-actions">
            <button class="btn-primary">新增记录</button>
            <button class="btn-secondary">导出记录</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card full-width">
            <div class="table-container">
              <table class="data-table">
                <thead>
                  <tr>
                    <th>姓名</th>
                    <th>党支部</th>
                    <th>学习内容</th>
                    <th>学习形式</th>
                    <th>学习时间</th>
                    <th>考核结果</th>
                    <th>操作</th>
                  </tr>
                </thead>
                <tbody>
                  <tr>
                    <td>示例</td>
                    <td>第一党支部</td>
                    <td>党的理论教育</td>
                    <td>集中培训</td>
                    <td>2024-01-01</td>
                    <td>合格</td>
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
  ClipboardList, FileText, History,
  Book, Flag, Target, Users,
  Monitor, MessageSquare
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('requirements')

// 功能项列表
const functionItems = ref([
  { key: 'requirements', title: '工作要求及程序', icon: ClipboardList },
  { key: 'materials', title: '教育资料', icon: FileText },
  { key: 'records', title: '学习记录', icon: History }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'requirements': '工作要求及程序',
    'materials': '教育资料',
    'records': '学习记录'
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
.party-education-page {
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
.education-list,
.form-list,
.process-list,
.document-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.education-list li,
.form-list li,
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