<template>
  <div class="one-thing-discussion-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h2 class="page-title">一事一议</h2>
        <p class="page-subtitle">负责村级一事一议资料、档案资料目录及建设单位资料等工作</p>
      </div>
    </div>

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
      <!-- 村级一事一议资料 -->
      <div v-if="activeFunction === 'villageDiscussion'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">村级一事一议资料</h3>
          <div class="section-actions">
            <button class="btn-primary">资料统计</button>
            <button class="btn-secondary">资料管理</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">议事内容</h4>
            <div class="card-content">
              <div class="discussion-types">
                <div class="discussion-item">
                  <div class="discussion-title">公共事务</div>
                  <div class="discussion-desc">村内公共设施建设、维护等</div>
                </div>
                <div class="discussion-item">
                  <div class="discussion-title">集体事项</div>
                  <div class="discussion-desc">集体资产处置、收益分配等</div>
                </div>
                <div class="discussion-item">
                  <div class="discussion-title">民生工程</div>
                  <div class="discussion-desc">村民福利、公益事业等</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">议事流程</h4>
            <div class="card-content">
              <ul class="process-list">
                <li>提议申请</li>
                <li>村民代表会议</li>
                <li>方案讨论</li>
                <li>表决通过</li>
                <li>实施监督</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 档案资料目录 -->
      <div v-if="activeFunction === 'archives'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">一事一议档案资料目录</h3>
          <div class="section-actions">
            <button class="btn-primary">目录查询</button>
            <button class="btn-secondary">资料归档</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">档案分类</h4>
            <div class="card-content">
              <div class="archive-types">
                <div class="archive-item">
                  <div class="archive-title">会议记录</div>
                  <div class="archive-desc">议事会议记录、表决结果等</div>
                </div>
                <div class="archive-item">
                  <div class="archive-title">项目资料</div>
                  <div class="archive-desc">实施方案、预算决算等</div>
                </div>
                <div class="archive-item">
                  <div class="archive-title">监督资料</div>
                  <div class="archive-desc">监督报告、验收材料等</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">档案管理</h4>
            <div class="card-content">
              <ul class="management-list">
                <li>资料收集</li>
                <li>分类整理</li>
                <li>编号归档</li>
                <li>查询借阅</li>
                <li>保管维护</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 建设单位资料 -->
      <div v-if="activeFunction === 'construction'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">建设单位资料</h3>
          <div class="section-actions">
            <button class="btn-primary">单位查询</button>
            <button class="btn-secondary">资质审核</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">单位信息</h4>
            <div class="card-content">
              <div class="company-types">
                <div class="company-item">
                  <div class="company-title">基本信息</div>
                  <div class="company-desc">单位名称、资质等级等</div>
                </div>
                <div class="company-item">
                  <div class="company-title">业绩信息</div>
                  <div class="company-desc">项目经验、信用评价等</div>
                </div>
                <div class="company-item">
                  <div class="company-title">人员信息</div>
                  <div class="company-desc">项目负责人、技术人员等</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">资料管理</h4>
            <div class="card-content">
              <ul class="document-list">
                <li>资质证书</li>
                <li>业绩证明</li>
                <li>人员证书</li>
                <li>安全记录</li>
                <li>履约评价</li>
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
  FileText, Archive, Building2
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('villageDiscussion')

// 功能项列表
const functionItems = ref([
  { key: 'villageDiscussion', title: '村级一事一议', icon: FileText },
  { key: 'archives', title: '档案资料目录', icon: Archive },
  { key: 'construction', title: '建设单位资料', icon: Building2 }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'villageDiscussion': '村级一事一议',
    'archives': '档案资料目录',
    'construction': '建设单位资料'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '村级一事一议')
})
</script>

<style scoped>
.one-thing-discussion-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 20px;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #a8e6cf 0%, #3eaf7c 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(168, 230, 207, 0.15);
}

.page-title {
  font-size: 24px;
  font-weight: 600;
  margin-bottom: 6px;
}

.page-subtitle {
  font-size: 14px;
  opacity: 0.9;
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
  border-bottom-color: #3eaf7c;
  background-color: #f8f9fa;
}

.nav-icon {
  width: 18px;
  height: 18px;
  margin-right: 8px;
  color: #6c757d;
}

.nav-item.active .nav-icon {
  color: #3eaf7c;
}

.nav-text {
  font-size: 14px;
  color: #495057;
}

.nav-item.active .nav-text {
  color: #3eaf7c;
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
  background: #3eaf7c;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.btn-primary:hover {
  background: #2c855e;
}

.btn-secondary {
  background: white;
  color: #3eaf7c;
  border: 1px solid #3eaf7c;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-secondary:hover {
  background: #3eaf7c;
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
.management-list,
.document-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.process-list li,
.management-list li,
.document-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  position: relative;
  padding-left: 20px;
}

.process-list li:last-child,
.management-list li:last-child,
.document-list li:last-child {
  border-bottom: none;
}

.process-list li::before,
.management-list li::before,
.document-list li::before {
  content: "•";
  color: #3eaf7c;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 讨论、档案和公司类型 */
.discussion-types,
.archive-types,
.company-types {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.discussion-item,
.archive-item,
.company-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.discussion-title,
.archive-title,
.company-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.discussion-desc,
.archive-desc,
.company-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .one-thing-discussion-page {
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
    border-left-color: #3eaf7c;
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