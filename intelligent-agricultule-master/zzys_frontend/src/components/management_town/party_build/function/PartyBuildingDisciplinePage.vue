<template>
  <div class="discipline-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h2 class="page-title">纪检工作</h2>
        <p class="page-subtitle">负责监督执纪、维护党的纪律、党风廉政建设等工作</p>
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
      <!-- 日常监督检查 -->
      <div v-if="activeFunction === 'supervision'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">日常监督检查</h3>
          <div class="section-actions">
            <button class="btn-primary">新建检查</button>
            <button class="btn-secondary">检查报告</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">监督职责</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>监督党员干部遵守党的纪律情况</li>
                <li>检查党风廉政建设责任制落实情况</li>
                <li>监督重大决策执行和重要工作落实</li>
                <li>开展党内监督和群众监督</li>
                <li>受理群众举报和信访件</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">监督方式</h4>
            <div class="card-content">
              <div class="supervision-methods">
                <div class="method-item">
                  <div class="method-title">定期检查</div>
                  <div class="method-desc">按计划开展专项检查</div>
                </div>
                <div class="method-item">
                  <div class="method-title">随机抽查</div>
                  <div class="method-desc">不定期突击检查</div>
                </div>
                <div class="method-item">
                  <div class="method-title">重点监督</div>
                  <div class="method-desc">针对重点人员和事项</div>
                </div>
                <div class="method-item">
                  <div class="method-title">群众监督</div>
                  <div class="method-desc">接受群众举报监督</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">注意事项</h4>
            <div class="card-content">
              <div class="notice-list">
                <div class="notice-item">
                  <AlertCircle class="notice-icon warning" />
                  <div class="notice-content">
                    <div class="notice-title">程序规范</div>
                    <div class="notice-desc">严格按照监督检查程序执行，确保程序合法</div>
                  </div>
                </div>
                <div class="notice-item">
                  <AlertCircle class="notice-icon info" />
                  <div class="notice-content">
                    <div class="notice-title">证据收集</div>
                    <div class="notice-desc">注重证据的真实性、合法性和关联性</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 案件办理 -->
      <div v-if="activeFunction === 'case-handling'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">案件办理</h3>
          <div class="section-actions">
            <button class="btn-primary">立案调查</button>
            <button class="btn-secondary">案件统计</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">办案职责</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>受理违纪违法案件线索</li>
                <li>开展初步核实和立案调查</li>
                <li>收集固定违纪违法证据</li>
                <li>提出处理处分建议</li>
                <li>协助执行纪律处分决定</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">办案流程</h4>
            <div class="card-content">
              <div class="process-steps">
                <div class="step">
                  <div class="step-number">1</div>
                  <div class="step-content">
                    <div class="step-title">线索处置</div>
                    <div class="step-desc">接收、登记、分析线索</div>
                  </div>
                </div>
                <div class="step">
                  <div class="step-number">2</div>
                  <div class="step-content">
                    <div class="step-title">初步核实</div>
                    <div class="step-desc">对线索进行初步核实</div>
                  </div>
                </div>
                <div class="step">
                  <div class="step-number">3</div>
                  <div class="step-content">
                    <div class="step-title">立案调查</div>
                    <div class="step-desc">决定立案并开展调查</div>
                  </div>
                </div>
                <div class="step">
                  <div class="step-number">4</div>
                  <div class="step-content">
                    <div class="step-title">审理审议</div>
                    <div class="step-desc">案件审理和集体审议</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 其他功能占位 -->
      <div v-if="activeFunction === 'education'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">党风廉政教育</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">党风廉政教育功能内容</div>
        </div>
      </div>

      <div v-if="activeFunction === 'cooperation'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">配合上级工作</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">配合上级工作功能内容</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { 
   Eye, FileX, GraduationCap, 
  Users, AlertCircle
} from 'lucide-vue-next'

// 当前激活的功能
const activeFunction = ref('supervision')

// 功能项列表
const functionItems = ref([
  { key: 'supervision', title: '日常监督检查', icon: Eye },
  { key: 'case-handling', title: '案件办理', icon: FileX },
  { key: 'education', title: '党风廉政教育', icon: GraduationCap },
  { key: 'cooperation', title: '配合上级工作', icon: Users }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
}

</script>

<style scoped>
/* 复用组织工作页面的样式 */
.discipline-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 20px;
}

/* 面包屑导航 */
.breadcrumb {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
  font-size: 14px;
}

.breadcrumb-item {
  color: #6c757d;
  cursor: pointer;
  transition: color 0.2s ease;
}

.breadcrumb-item:hover {
  color: #3b5998;
}

.breadcrumb-item.active {
  color: #3b5998;
  font-weight: 500;
}

.breadcrumb-separator {
  width: 16px;
  height: 16px;
  margin: 0 8px;
  color: #adb5bd;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #dc3545 0%, #a71e2a 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(220, 53, 69, 0.15);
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
  border-bottom-color: #dc3545;
  background-color: #f8f9fa;
}

.nav-icon {
  width: 18px;
  height: 18px;
  margin-right: 8px;
  color: #6c757d;
}

.nav-item.active .nav-icon {
  color: #dc3545;
}

.nav-text {
  font-size: 14px;
  color: #495057;
}

.nav-item.active .nav-text {
  color: #dc3545;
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
  background: #dc3545;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.btn-primary:hover {
  background: #a71e2a;
}

.btn-secondary {
  background: white;
  color: #dc3545;
  border: 1px solid #dc3545;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-secondary:hover {
  background: #dc3545;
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
  color: #dc3545;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 监督方式 */
.supervision-methods {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.method-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.method-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.method-desc {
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
  background: #dc3545;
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

/* 注意事项 */
.notice-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.notice-item {
  display: flex;
  align-items: flex-start;
  padding: 12px;
  background: white;
  border-radius: 4px;
  border-left: 4px solid #e9ecef;
}

.notice-icon {
  width: 20px;
  height: 20px;
  margin-right: 12px;
  flex-shrink: 0;
  margin-top: 2px;
}

.notice-icon.warning {
  color: #ffc107;
}

.notice-icon.info {
  color: #17a2b8;
}

.notice-content {
  flex: 1;
}

.notice-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.notice-desc {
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
  .discipline-page {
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
    border-left-color: #dc3545;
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