<template>
  <div class="legal-review-page">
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
      <!-- 审核流程 -->
      <div v-if="activeFunction === 'process'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">审核流程</h3>
          <div class="section-actions">
            <button class="btn-primary">流程配置</button>
            <button class="btn-secondary">流程监控</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">审核步骤</h4>
            <div class="card-content">
              <div class="process-types">
                <div class="process-item">
                  <div class="process-title">材料审查</div>
                  <div class="process-desc">文书完整性、合法性审查</div>
                </div>
                <div class="process-item">
                  <div class="process-title">实体审查</div>
                  <div class="process-desc">事实认定、证据审查</div>
                </div>
                <div class="process-item">
                  <div class="process-title">程序审查</div>
                  <div class="process-desc">执法程序、期限审查</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">流程要求</h4>
            <div class="card-content">
              <ul class="requirement-list">
                <li>依法审查</li>
                <li>全面审查</li>
                <li>及时审查</li>
                <li>独立审查</li>
                <li>记录完整</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 审核标准 -->
      <div v-if="activeFunction === 'standards'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">审核标准</h3>
          <div class="section-actions">
            <button class="btn-primary">标准更新</button>
            <button class="btn-secondary">标准管理</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">审核内容</h4>
            <div class="card-content">
              <div class="standard-types">
                <div class="standard-item">
                  <div class="standard-title">主体资格</div>
                  <div class="standard-desc">执法主体资格、管辖权限</div>
                </div>
                <div class="standard-item">
                  <div class="standard-title">证据要求</div>
                  <div class="standard-desc">证据充分性、合法性</div>
                </div>
                <div class="standard-item">
                  <div class="standard-title">适用法律</div>
                  <div class="standard-desc">法律依据、裁量基准</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">审核规范</h4>
            <div class="card-content">
              <ul class="standard-list">
                <li>程序合法</li>
                <li>事实清楚</li>
                <li>证据确凿</li>
                <li>法律适当</li>
                <li>文书规范</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 文书管理 -->
      <div v-if="activeFunction === 'documents'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">文书管理</h3>
          <div class="section-actions">
            <button class="btn-primary">文书录入</button>
            <button class="btn-secondary">文书查询</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">文书类别</h4>
            <div class="card-content">
              <div class="document-types">
                <div class="document-item">
                  <div class="document-title">审查意见书</div>
                  <div class="document-desc">合法性审查意见、审核建议</div>
                </div>
                <div class="document-item">
                  <div class="document-title">审核报告</div>
                  <div class="document-desc">案件审核报告、评估报告</div>
                </div>
                <div class="document-item">
                  <div class="document-title">审批表单</div>
                  <div class="document-desc">审批表、审核记录表</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">管理要求</h4>
            <div class="card-content">
              <ul class="management-list">
                <li>分类存档</li>
                <li>编号管理</li>
                <li>及时归档</li>
                <li>查询便捷</li>
                <li>保密要求</li>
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
  GitPullRequest, CheckSquare, Files
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('process')

// 功能项列表
const functionItems = ref([
  { key: 'process', title: '审核流程', icon: GitPullRequest },
  { key: 'standards', title: '审核标准', icon: CheckSquare },
  { key: 'documents', title: '文书管理', icon: Files }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'process': '审核流程',
    'standards': '审核标准',
    'documents': '文书管理'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '审核流程')
})
</script>

<style scoped>
.legal-review-page {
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
.requirement-list,
.standard-list,
.management-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.requirement-list li,
.standard-list li,
.management-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  position: relative;
  padding-left: 20px;
}

.requirement-list li:last-child,
.standard-list li:last-child,
.management-list li:last-child {
  border-bottom: none;
}

.requirement-list li::before,
.standard-list li::before,
.management-list li::before {
  content: "•";
  color: #74b9ff;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 各类型项目样式 */
.process-types,
.standard-types,
.document-types {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.process-item,
.standard-item,
.document-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.process-title,
.standard-title,
.document-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.process-desc,
.standard-desc,
.document-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .legal-review-page {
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