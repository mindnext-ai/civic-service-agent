<template>
  <div class="org-structure-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h2 class="page-title">编制工作</h2>
        <p class="page-subtitle">负责机构编制和权责清单管理工作</p>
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
      <!-- 机构编制 -->
      <div v-if="activeFunction === 'organization'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">机构编制</h3>
          <div class="section-actions">
            <button class="btn-primary">编制调整</button>
            <button class="btn-secondary">编制统计</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">管理职责</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>机构设置和调整</li>
                <li>编制总量控制</li>
                <li>职能配置优化</li>
                <li>编制使用监督</li>
                <li>编制统计分析</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">编制类型</h4>
            <div class="card-content">
              <div class="structure-types">
                <div class="type-item">
                  <div class="type-title">行政编制</div>
                  <div class="type-desc">行政机关工作人员编制</div>
                </div>
                <div class="type-item">
                  <div class="type-title">事业编制</div>
                  <div class="type-desc">事业单位工作人员编制</div>
                </div>
                <div class="type-item">
                  <div class="type-title">工勤编制</div>
                  <div class="type-desc">工勤技能岗位编制</div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 权责清单 -->
      <div v-if="activeFunction === 'responsibility'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">权责清单</h3>
          <div class="section-actions">
            <button class="btn-primary">更新清单</button>
            <button class="btn-secondary">清单查询</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">清单内容</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>行政权力事项</li>
                <li>公共服务事项</li>
                <li>责任事项清单</li>
                <li>权力运行流程</li>
                <li>监督方式途径</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">管理流程</h4>
            <div class="card-content">
              <div class="process-steps">
                <div class="step">
                  <div class="step-number">1</div>
                  <div class="step-content">
                    <div class="step-title">梳理权责</div>
                    <div class="step-desc">全面梳理部门权责</div>
                  </div>
                </div>
                <div class="step">
                  <div class="step-number">2</div>
                  <div class="step-content">
                    <div class="step-title">编制清单</div>
                    <div class="step-desc">编制权责清单</div>
                  </div>
                </div>
                <div class="step">
                  <div class="step-number">3</div>
                  <div class="step-content">
                    <div class="step-title">审核发布</div>
                    <div class="step-desc">审核并公开发布</div>
                  </div>
                </div>
                <div class="step">
                  <div class="step-number">4</div>
                  <div class="step-content">
                    <div class="step-title">动态调整</div>
                    <div class="step-desc">根据需要动态调整</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 职能配置 -->
      <div v-if="activeFunction === 'function-config'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">职能配置</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">职能配置管理功能内容</div>
        </div>
      </div>

      <!-- 监督检查 -->
      <div v-if="activeFunction === 'supervision'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">监督检查</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">编制监督检查功能内容</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { 
  Building, FileText, Settings, Eye
} from 'lucide-vue-next'

// 当前激活的功能
const activeFunction = ref('organization')

// 功能项列表
const functionItems = ref([
  { key: 'organization', title: '机构编制', icon: Building },
  { key: 'responsibility', title: '权责清单', icon: FileText },
  { key: 'function-config', title: '职能配置', icon: Settings },
  { key: 'supervision', title: '监督检查', icon: Eye }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
}
</script>

<style scoped>
.org-structure-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 20px;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #6c757d 0%, #495057 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(108, 117, 125, 0.15);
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
  border-bottom-color: #6c757d;
  background-color: #f8f9fa;
}

.nav-icon {
  width: 18px;
  height: 18px;
  margin-right: 8px;
  color: #6c757d;
}

.nav-item.active .nav-icon {
  color: #6c757d;
}

.nav-text {
  font-size: 14px;
  color: #495057;
}

.nav-item.active .nav-text {
  color: #6c757d;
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
  background: #6c757d;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.btn-primary:hover {
  background: #495057;
}

.btn-secondary {
  background: white;
  color: #6c757d;
  border: 1px solid #6c757d;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-secondary:hover {
  background: #6c757d;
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
  color: #6c757d;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 编制类型 */
.structure-types {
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
  background: #6c757d;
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
  .org-structure-page {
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
    border-left-color: #6c757d;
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