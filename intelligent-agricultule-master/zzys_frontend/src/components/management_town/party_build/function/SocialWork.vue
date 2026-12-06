<template>
  <div class="social-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h2 class="page-title">社会工作</h2>
        <p class="page-subtitle">负责两新组织、村务公开、社会治理等社会工作</p>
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
      <!-- 两新组织 -->
      <div v-if="activeFunction === 'new-organizations'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">两新组织</h3>
          <div class="section-actions">
            <button class="btn-primary">新建组织</button>
            <button class="btn-secondary">组织统计</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">工作职责</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>新经济组织党建工作指导</li>
                <li>新社会组织党建工作管理</li>
                <li>两新组织党组织建设</li>
                <li>党员发展和教育管理</li>
                <li>党建工作考核评估</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">组织类型</h4>
            <div class="card-content">
              <div class="organization-types">
                <div class="type-item">
                  <div class="type-title">新经济组织</div>
                  <div class="type-desc">民营企业、外资企业等</div>
                </div>
                <div class="type-item">
                  <div class="type-title">新社会组织</div>
                  <div class="type-desc">社会团体、民办非企业等</div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 村务公开 -->
      <div v-if="activeFunction === 'village-affairs'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">村务公开</h3>
          <div class="section-actions">
            <button class="btn-primary">发布公告</button>
            <button class="btn-secondary">公开记录</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">公开内容</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>村级财务收支情况</li>
                <li>重大事项决策过程</li>
                <li>惠民政策落实情况</li>
                <li>土地征收补偿安置</li>
                <li>集体资产处置情况</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">公开流程</h4>
            <div class="card-content">
              <div class="process-steps">
                <div class="step">
                  <div class="step-number">1</div>
                  <div class="step-content">
                    <div class="step-title">信息收集</div>
                    <div class="step-desc">收集整理公开信息</div>
                  </div>
                </div>
                <div class="step">
                  <div class="step-number">2</div>
                  <div class="step-content">
                    <div class="step-title">审核把关</div>
                    <div class="step-desc">对信息进行审核</div>
                  </div>
                </div>
                <div class="step">
                  <div class="step-number">3</div>
                  <div class="step-content">
                    <div class="step-title">公开发布</div>
                    <div class="step-desc">通过多种渠道公开</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 社会治理 -->
      <div v-if="activeFunction === 'governance'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">社会治理</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">社会治理功能内容</div>
        </div>
      </div>

      <!-- 民生服务 -->
      <div v-if="activeFunction === 'livelihood'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">民生服务</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">民生服务功能内容</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { 
  Building2, FileText, Users, Heart
} from 'lucide-vue-next'

// 当前激活的功能
const activeFunction = ref('new-organizations')

// 功能项列表
const functionItems = ref([
  { key: 'new-organizations', title: '两新组织', icon: Building2 },
  { key: 'village-affairs', title: '村务公开', icon: FileText },
  { key: 'governance', title: '社会治理', icon: Users },
  { key: 'livelihood', title: '民生服务', icon: Heart }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
}
</script>

<style scoped>
.social-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 20px;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #17a2b8 0%, #117a8b 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(23, 162, 184, 0.15);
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
  border-bottom-color: #17a2b8;
  background-color: #f8f9fa;
}

.nav-icon {
  width: 18px;
  height: 18px;
  margin-right: 8px;
  color: #6c757d;
}

.nav-item.active .nav-icon {
  color: #17a2b8;
}

.nav-text {
  font-size: 14px;
  color: #495057;
}

.nav-item.active .nav-text {
  color: #17a2b8;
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
  background: #17a2b8;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.btn-primary:hover {
  background: #117a8b;
}

.btn-secondary {
  background: white;
  color: #17a2b8;
  border: 1px solid #17a2b8;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-secondary:hover {
  background: #17a2b8;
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

/* 职责列表 */
.responsibility-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.responsibility-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  position: relative;
  padding-left: 20px;
}

.responsibility-list li:last-child {
  border-bottom: none;
}

.responsibility-list li::before {
  content: "•";
  color: #17a2b8;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 组织类型 */
.organization-types {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.type-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.type-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.type-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 流程步骤 */
.process-steps {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.step {
  display: flex;
  align-items: flex-start;
}

.step-number {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  background: #17a2b8;
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 14px;
  font-weight: 600;
  margin-right: 12px;
  flex-shrink: 0;
}

.step-content {
  flex: 1;
}

.step-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.step-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 占位内容 */
.placeholder-content {
  display: flex;
  align-items: center;
  justify-content: center;
  height: 200px;
  background: #f8f9fa;
  border-radius: 8px;
  border: 2px dashed #e9ecef;
}

.placeholder-text {
  font-size: 16px;
  color: #6c757d;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .social-page {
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
    border-left-color: #17a2b8;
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