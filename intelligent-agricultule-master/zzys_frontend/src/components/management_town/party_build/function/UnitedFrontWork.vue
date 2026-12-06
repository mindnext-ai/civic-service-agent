<template>
  <div class="united-front-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h2 class="page-title">统战工作</h2>
        <p class="page-subtitle">负责党外人士、民营企业家、宗教事务等统一战线工作</p>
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
      <!-- 党外人士 -->
      <div v-if="activeFunction === 'non-party'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">党外人士</h3>
          <div class="section-actions">
            <button class="btn-primary">新增人士</button>
            <button class="btn-secondary">人士档案</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">工作职责</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>党外人士联系服务</li>
                <li>党外代表人士培养</li>
                <li>统战政策宣传贯彻</li>
                <li>党外人士意见建议收集</li>
                <li>统战活动组织开展</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">人士类别</h4>
            <div class="card-content">
              <div class="person-types">
                <div class="type-item">
                  <div class="type-title">知识分子</div>
                  <div class="type-desc">专业技术人员、教师等</div>
                </div>
                <div class="type-item">
                  <div class="type-title">民主党派</div>
                  <div class="type-desc">各民主党派成员</div>
                </div>
                <div class="type-item">
                  <div class="type-title">无党派人士</div>
                  <div class="type-desc">有影响的无党派人士</div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 民营企业 -->
      <div v-if="activeFunction === 'private-enterprise'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">民营企业</h3>
          <div class="section-actions">
            <button class="btn-primary">企业登记</button>
            <button class="btn-secondary">服务记录</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">服务内容</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>政策宣传解读</li>
                <li>企业家培训交流</li>
                <li>困难问题协调解决</li>
                <li>营商环境优化</li>
                <li>企业发展指导服务</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 宗教事务 -->
      <div v-if="activeFunction === 'religious'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">宗教事务</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">宗教事务管理功能内容</div>
        </div>
      </div>

      <!-- 民族工作 -->
      <div v-if="activeFunction === 'ethnic'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">民族工作</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">民族工作功能内容</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { 
  Users, Building, Church, Globe
} from 'lucide-vue-next'

// 当前激活的功能
const activeFunction = ref('non-party')

// 功能项列表
const functionItems = ref([
  { key: 'non-party', title: '党外人士', icon: Users },
  { key: 'private-enterprise', title: '民营企业', icon: Building },
  { key: 'religious', title: '宗教事务', icon: Church },
  { key: 'ethnic', title: '民族工作', icon: Globe }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
}
</script>

<style scoped>
.united-front-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 20px;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #6f42c1 0%, #5a2d91 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(111, 66, 193, 0.15);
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
  border-bottom-color: #6f42c1;
  background-color: #f8f9fa;
}

.nav-icon {
  width: 18px;
  height: 18px;
  margin-right: 8px;
  color: #6c757d;
}

.nav-item.active .nav-icon {
  color: #6f42c1;
}

.nav-text {
  font-size: 14px;
  color: #495057;
}

.nav-item.active .nav-text {
  color: #6f42c1;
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
  background: #6f42c1;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.btn-primary:hover {
  background: #5a2d91;
}

.btn-secondary {
  background: white;
  color: #6f42c1;
  border: 1px solid #6f42c1;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-secondary:hover {
  background: #6f42c1;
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
  color: #6f42c1;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 人士类别 */
.person-types {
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
  .united-front-page {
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
    border-left-color: #6f42c1;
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