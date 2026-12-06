<template>
  <div class="enforcement-page">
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
            <button class="btn-primary">新增要求</button>
            <button class="btn-secondary">流程管理</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">执法要求</h4>
            <div class="card-content">
              <div class="requirement-types">
                <div class="requirement-item">
                  <div class="requirement-title">执法主体</div>
                  <div class="requirement-desc">执法资格、执法证件等</div>
                </div>
                <div class="requirement-item">
                  <div class="requirement-title">执法权限</div>
                  <div class="requirement-desc">职权范围、管辖权限等</div>
                </div>
                <div class="requirement-item">
                  <div class="requirement-title">执法规范</div>
                  <div class="requirement-desc">执法程序、执法标准等</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">执法程序</h4>
            <div class="card-content">
              <ul class="process-list">
                <li>立案调查</li>
                <li>证据收集</li>
                <li>案件审核</li>
                <li>处罚决定</li>
                <li>执行送达</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 执法文书文本资料 -->
      <div v-if="activeFunction === 'documents'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">执法文书文本资料</h3>
          <div class="section-actions">
            <button class="btn-primary">新增文书</button>
            <button class="btn-secondary">模板管理</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">文书类型</h4>
            <div class="card-content">
              <div class="document-types">
                <div class="document-item">
                  <div class="document-title">调查文书</div>
                  <div class="document-desc">询问笔录、现场笔录等</div>
                </div>
                <div class="document-item">
                  <div class="document-title">告知文书</div>
                  <div class="document-desc">权利告知书、听证告知书等</div>
                </div>
                <div class="document-item">
                  <div class="document-title">决定文书</div>
                  <div class="document-desc">处罚决定书、强制措施决定书等</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">文书要求</h4>
            <div class="card-content">
              <ul class="document-list">
                <li>规范格式</li>
                <li>要素完整</li>
                <li>文字准确</li>
                <li>签章齐全</li>
                <li>送达规范</li>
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
  FileText, Files,
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('requirements')

// 功能项列表
const functionItems = ref([
  { key: 'requirements', title: '工作要求及程序', icon: FileText },
  { key: 'documents', title: '执法文书文本资料', icon: Files }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'requirements': '工作要求及程序',
    'documents': '执法文书文本资料'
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
.enforcement-page {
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
  border-bottom-color: #74b9ff;
  background-color: #f8f9fa;
}

.nav-icon {
  width: 18px;
  height: 18px;
  margin-right: 8px;
  color: #6c757d;
}

.nav-item.active .nav-icon {
  color: #74b9ff;
}

.nav-text {
  font-size: 14px;
  color: #495057;
}

.nav-item.active .nav-text {
  color: #74b9ff;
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
  border-bottom: 1px solid #e9ecef;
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
  background: #74b9ff;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.btn-primary:hover {
  background: #0984e3;
}

.btn-secondary {
  background: white;
  color: #74b9ff;
  border: 1px solid #74b9ff;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-secondary:hover {
  background: #74b9ff;
  color: white;
}

/* 内容网格 */
.content-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.content-card {
  background: #f8f9fa;
  border-radius: 8px;
  border: 1px solid #e9ecef;
  overflow: hidden;
}

.card-title {
  background: #e9ecef;
  padding: 12px 16px;
  margin: 0;
  font-size: 16px;
  font-weight: 600;
  color: #343a40;
}

.card-content {
  padding: 16px;
}

/* 列表样式 */
.process-list,
.document-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.process-list li,
.document-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  position: relative;
  padding-left: 20px;
}

.process-list li:last-child,
.document-list li:last-child {
  border-bottom: none;
}

.process-list li::before,
.document-list li::before {
  content: "•";
  color: #74b9ff;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 各类型项目样式 */
.requirement-types,
.document-types {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.requirement-item,
.document-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.requirement-title,
.document-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.requirement-desc,
.document-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .enforcement-page {
    padding: 15px;
  }
  
  .function-nav {
    flex-direction: column;
  }
  
  .nav-item {
    border-bottom: 1px solid #e9ecef;
    border-left: 3px solid transparent;
  }
  
  .nav-item.active {
    border-bottom-color: #e9ecef;
    border-left-color: #74b9ff;
  }
  
  .content-grid {
    grid-template-columns: 1fr;
  }
  
  .section-header {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .section-actions {
    margin-top: 12px;
  }
}
</style> 