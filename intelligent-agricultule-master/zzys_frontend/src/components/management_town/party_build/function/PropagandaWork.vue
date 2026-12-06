<template>
  <div class="propaganda-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h2 class="page-title">宣传工作</h2>
        <p class="page-subtitle">负责理论学习、意识形态、环境卫生、精神文明建设等工作</p>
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
      <!-- 理论学习 -->
      <div v-if="activeFunction === 'theory-study'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">理论学习</h3>
          <div class="section-actions">
            <button class="btn-primary">新建学习计划</button>
            <button class="btn-secondary">学习记录</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">学习职责</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>组织党委理论学习中心组学习</li>
                <li>制定年度理论学习计划</li>
                <li>开展党员干部理论培训</li>
                <li>推进学习型党组织建设</li>
                <li>督促检查学习情况</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">学习形式</h4>
            <div class="card-content">
              <div class="study-methods">
                <div class="method-item">
                  <div class="method-title">集中学习</div>
                  <div class="method-desc">定期组织集体学习研讨</div>
                </div>
                <div class="method-item">
                  <div class="method-title">专题讲座</div>
                  <div class="method-desc">邀请专家开展专题辅导</div>
                </div>
                <div class="method-item">
                  <div class="method-title">自主学习</div>
                  <div class="method-desc">个人自学和网络学习</div>
                </div>
                <div class="method-item">
                  <div class="method-title">实践学习</div>
                  <div class="method-desc">结合实际工作学以致用</div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 意识形态工作 -->
      <div v-if="activeFunction === 'ideology'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">意识形态工作</h3>
          <div class="section-actions">
            <button class="btn-primary">风险排查</button>
            <button class="btn-secondary">工作报告</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">工作职责</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>落实意识形态工作责任制</li>
                <li>开展意识形态风险排查</li>
                <li>加强网络舆情监测</li>
                <li>做好重大活动宣传</li>
                <li>维护网络意识形态安全</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">工作要点</h4>
            <div class="card-content">
              <div class="notice-list">
                <div class="notice-item">
                  <AlertCircle class="notice-icon warning" />
                  <div class="notice-content">
                    <div class="notice-title">阵地管理</div>
                    <div class="notice-desc">严格管理各类宣传阵地，确保正确导向</div>
                  </div>
                </div>
                <div class="notice-item">
                  <AlertCircle class="notice-icon info" />
                  <div class="notice-content">
                    <div class="notice-title">舆情应对</div>
                    <div class="notice-desc">及时发现和处置负面舆情，维护形象</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 环境卫生 -->
      <div v-if="activeFunction === 'environment'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">环境卫生</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">环境卫生工作功能内容</div>
        </div>
      </div>

      <!-- 精神文明建设 -->
      <div v-if="activeFunction === 'civilization'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">精神文明建设</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">精神文明建设功能内容</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { 
  BookOpen, Megaphone, Leaf, Heart, AlertCircle
} from 'lucide-vue-next'

// 当前激活的功能
const activeFunction = ref('theory-study')

// 功能项列表
const functionItems = ref([
  { key: 'theory-study', title: '理论学习', icon: BookOpen },
  { key: 'ideology', title: '意识形态工作', icon: Megaphone },
  { key: 'environment', title: '环境卫生', icon: Leaf },
  { key: 'civilization', title: '精神文明建设', icon: Heart }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
}
</script>

<style scoped>
.propaganda-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 20px;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #28a745 0%, #1e7e34 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(40, 167, 69, 0.15);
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
  border-bottom-color: #28a745;
  background-color: #f8f9fa;
}

.nav-icon {
  width: 18px;
  height: 18px;
  margin-right: 8px;
  color: #6c757d;
}

.nav-item.active .nav-icon {
  color: #28a745;
}

.nav-text {
  font-size: 14px;
  color: #495057;
}

.nav-item.active .nav-text {
  color: #28a745;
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
  background: #28a745;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.btn-primary:hover {
  background: #1e7e34;
}

.btn-secondary {
  background: white;
  color: #28a745;
  border: 1px solid #28a745;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-secondary:hover {
  background: #28a745;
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
  color: #28a745;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 学习方式 */
.study-methods {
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
  .propaganda-page {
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
    border-left-color: #28a745;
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