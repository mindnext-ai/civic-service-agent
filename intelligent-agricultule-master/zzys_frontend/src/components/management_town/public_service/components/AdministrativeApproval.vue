<template>
  <div class="administrative-approval-page">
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
      <!-- 审批事项 -->
      <div v-if="activeFunction === 'items'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">审批事项</h3>
          <div class="section-actions">
            <button class="btn-primary">事项指南</button>
            <button class="btn-secondary">办事指南</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">民政类</h4>
            <div class="card-content">
              <ul class="approval-list">
                <li>
                  <span class="approval-name">社会团体成立登记</span>
                  <button class="btn-text">办理</button>
                </li>
                <li>
                  <span class="approval-name">养老机构设立许可</span>
                  <button class="btn-text">办理</button>
                </li>
                <li>
                  <span class="approval-name">慈善组织认定</span>
                  <button class="btn-text">办理</button>
                </li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">卫生类</h4>
            <div class="card-content">
              <ul class="approval-list">
                <li>
                  <span class="approval-name">医疗机构执业登记</span>
                  <button class="btn-text">办理</button>
                </li>
                <li>
                  <span class="approval-name">公共场所卫生许可</span>
                  <button class="btn-text">办理</button>
                </li>
                <li>
                  <span class="approval-name">食品经营许可</span>
                  <button class="btn-text">办理</button>
                </li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">教育类</h4>
            <div class="card-content">
              <ul class="approval-list">
                <li>
                  <span class="approval-name">民办教育机构设立</span>
                  <button class="btn-text">办理</button>
                </li>
                <li>
                  <span class="approval-name">校外培训机构备案</span>
                  <button class="btn-text">办理</button>
                </li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 办理进度 -->
      <div v-if="activeFunction === 'progress'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">办理进度</h3>
          <div class="section-actions">
            <button class="btn-primary">查询进度</button>
            <button class="btn-secondary">导出记录</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card full-width">
            <div class="table-container">
              <table class="data-table">
                <thead>
                  <tr>
                    <th>申请编号</th>
                    <th>事项名称</th>
                    <th>申请人</th>
                    <th>申请时间</th>
                    <th>当前环节</th>
                    <th>办理状态</th>
                    <th>操作</th>
                  </tr>
                </thead>
                <tbody>
                  <tr>
                    <td>AP2024001</td>
                    <td>社会团体成立登记</td>
                    <td>张三</td>
                    <td>2024-01-01</td>
                    <td>材料审核</td>
                    <td>审核中</td>
                    <td>
                      <button class="btn-text">查看</button>
                      <button class="btn-text">补充材料</button>
                    </td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>
        </div>
      </div>

      <!-- 办事指南 -->
      <div v-if="activeFunction === 'guide'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">办事指南</h3>
          <div class="section-actions">
            <button class="btn-primary">下载指南</button>
            <button class="btn-secondary">常见问题</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">办理流程</h4>
            <div class="card-content">
              <ol class="process-list">
                <li>网上提交申请</li>
                <li>材料预审</li>
                <li>受理</li>
                <li>审查</li>
                <li>决定</li>
                <li>办结</li>
              </ol>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">所需材料</h4>
            <div class="card-content">
              <ul class="document-list">
                <li>
                  <FileText class="list-icon" />
                  <span>申请表</span>
                  <button class="btn-text">下载</button>
                </li>
                <li>
                  <FileText class="list-icon" />
                  <span>身份证明</span>
                  <button class="btn-text">示例</button>
                </li>
                <li>
                  <FileText class="list-icon" />
                  <span>资格证明</span>
                  <button class="btn-text">示例</button>
                </li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">注意事项</h4>
            <div class="card-content">
              <ul class="notice-list">
                <li>材料必须真实有效</li>
                <li>按要求填写完整</li>
                <li>及时补充材料</li>
                <li>遵守办理时限</li>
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
  ListChecks, Clock, Book,
  FileText
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('items')

// 功能项列表
const functionItems = ref([
  { key: 'items', title: '审批事项', icon: ListChecks },
  { key: 'progress', title: '办理进度', icon: Clock },
  { key: 'guide', title: '办事指南', icon: Book }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'items': '审批事项',
    'progress': '办理进度',
    'guide': '办事指南'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '审批事项')
})
</script>

<style scoped>
.administrative-approval-page {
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
.approval-list,
.process-list,
.document-list,
.notice-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.approval-list li,
.document-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  color: #495057;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.process-list li {
  padding: 12px 0;
  border-bottom: 1px solid #e9ecef;
  color: #495057;
}

.notice-list li {
  padding: 8px 0;
  color: #495057;
  display: flex;
  align-items: center;
  position: relative;
  padding-left: 20px;
}

.notice-list li::before {
  content: "";
  position: absolute;
  left: 0;
  top: 50%;
  transform: translateY(-50%);
  width: 6px;
  height: 6px;
  border-radius: 50%;
  background: #0984e3;
}

.list-icon {
  width: 16px;
  height: 16px;
  margin-right: 8px;
  color: #0984e3;
}

.approval-name {
  flex: 1;
  margin-right: 12px;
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