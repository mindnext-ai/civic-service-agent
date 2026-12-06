<template>
  <div class="mass-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h2 class="page-title">群团工作</h2>
        <p class="page-subtitle">负责工会、团委、妇联等群团组织工作</p>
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
      <!-- 工会工作 -->
      <div v-if="activeFunction === 'union'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">工会工作</h3>
          <div class="section-actions">
            <button class="btn-primary">新建活动</button>
            <button class="btn-secondary">工会档案</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">工作职责</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>维护职工合法权益</li>
                <li>组织职工文体活动</li>
                <li>开展劳动竞赛活动</li>
                <li>职工技能培训</li>
                <li>困难职工帮扶</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">主要活动</h4>
            <div class="card-content">
              <div class="activity-types">
                <div class="activity-item">
                  <div class="activity-title">文体活动</div>
                  <div class="activity-desc">组织各类文体比赛</div>
                </div>
                <div class="activity-item">
                  <div class="activity-title">技能竞赛</div>
                  <div class="activity-desc">开展职业技能比赛</div>
                </div>
                <div class="activity-item">
                  <div class="activity-title">权益维护</div>
                  <div class="activity-desc">维护职工合法权益</div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 团委工作 -->
      <div v-if="activeFunction === 'youth-league'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">团委工作</h3>
          <div class="section-actions">
            <button class="btn-primary">团员发展</button>
            <button class="btn-secondary">活动记录</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">工作职责</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>青年思想政治教育</li>
                <li>团员发展和管理</li>
                <li>青年志愿服务活动</li>
                <li>青年创新创业指导</li>
                <li>青年文化活动组织</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 妇联工作 -->
      <div v-if="activeFunction === 'womens-federation'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">妇联工作</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">妇联工作功能内容</div>
        </div>
      </div>

      <!-- 其他群团 -->
      <div v-if="activeFunction === 'other-groups'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">其他群团</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">其他群团组织功能内容</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { 
  Briefcase, Users, Heart, UserCheck
} from 'lucide-vue-next'

// 当前激活的功能
const activeFunction = ref('union')

// 功能项列表
const functionItems = ref([
  { key: 'union', title: '工会工作', icon: Briefcase },
  { key: 'youth-league', title: '团委工作', icon: Users },
  { key: 'womens-federation', title: '妇联工作', icon: Heart },
  { key: 'other-groups', title: '其他群团', icon: UserCheck }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
}
</script>

<style scoped>
.mass-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 20px;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #fd7e14 0%, #e55a00 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(253, 126, 20, 0.15);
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
  border-bottom-color: #fd7e14;
  background-color: #f8f9fa;
}

.nav-icon {
  width: 18px;
  height: 18px;
  margin-right: 8px;
  color: #6c757d;
}

.nav-item.active .nav-icon {
  color: #fd7e14;
}

.nav-text {
  font-size: 14px;
  color: #495057;
}

.nav-item.active .nav-text {
  color: #fd7e14;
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
  background: #fd7e14;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.btn-primary:hover {
  background: #e55a00;
}

.btn-secondary {
  background: white;
  color: #fd7e14;
  border: 1px solid #fd7e14;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-secondary:hover {
  background: #fd7e14;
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
  color: #fd7e14;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 活动类型 */
.activity-types {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.activity-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.activity-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.activity-desc {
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
  .mass-page {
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
    border-left-color: #fd7e14;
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