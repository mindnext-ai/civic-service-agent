<template>
  <div class="armed-forces-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h2 class="page-title">人民武装</h2>
        <p class="page-subtitle">负责征兵工作、武装走访等人民武装工作</p>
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
      <!-- 征兵工作 -->
      <div v-if="activeFunction === 'conscription'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">征兵工作</h3>
          <div class="section-actions">
            <button class="btn-primary">新增征兵</button>
            <button class="btn-secondary">征兵统计</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">征兵流程</h4>
            <div class="card-content">
              <div class="process-steps">
                <div class="step">
                  <div class="step-number">1</div>
                  <div class="step-content">
                    <div class="step-title">宣传动员</div>
                    <div class="step-desc">开展征兵宣传动员工作</div>
                  </div>
                </div>
                <div class="step">
                  <div class="step-number">2</div>
                  <div class="step-content">
                    <div class="step-title">报名登记</div>
                    <div class="step-desc">适龄青年报名登记</div>
                  </div>
                </div>
                <div class="step">
                  <div class="step-number">3</div>
                  <div class="step-content">
                    <div class="step-title">体格检查</div>
                    <div class="step-desc">进行体格检查和政治考核</div>
                  </div>
                </div>
                <div class="step">
                  <div class="step-number">4</div>
                  <div class="step-content">
                    <div class="step-title">审批定兵</div>
                    <div class="step-desc">审批确定入伍人员</div>
                  </div>
                </div>
                <div class="step">
                  <div class="step-number">5</div>
                  <div class="step-content">
                    <div class="step-title">交接入伍</div>
                    <div class="step-desc">组织新兵交接入伍</div>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">征兵条件</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>年龄符合征兵要求</li>
                <li>身体健康，体格合格</li>
                <li>政治思想觉悟高</li>
                <li>文化程度符合要求</li>
                <li>无违法犯罪记录</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">注意事项</h4>
            <div class="card-content">
              <div class="notice-list">
                <div class="notice-item">
                  <AlertCircle class="notice-icon warning" />
                  <div class="notice-content">
                    <div class="notice-title">时间节点</div>
                    <div class="notice-desc">严格按照征兵时间节点执行各项工作</div>
                  </div>
                </div>
                <div class="notice-item">
                  <AlertCircle class="notice-icon info" />
                  <div class="notice-content">
                    <div class="notice-title">质量标准</div>
                    <div class="notice-desc">确保征兵质量，择优选拔</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 武装走访 -->
      <div v-if="activeFunction === 'armed-visit'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">武装走访</h3>
          <div class="section-actions">
            <button class="btn-primary">新建走访</button>
            <button class="btn-secondary">走访记录</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">走访对象</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>现役军人家属</li>
                <li>退役军人</li>
                <li>烈士家属</li>
                <li>军属困难户</li>
                <li>重点优抚对象</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">走访内容</h4>
            <div class="card-content">
              <div class="visit-content">
                <div class="content-item">
                  <div class="content-title">政策宣传</div>
                  <div class="content-desc">宣传国防政策和优抚政策</div>
                </div>
                <div class="content-item">
                  <div class="content-title">困难帮扶</div>
                  <div class="content-desc">了解并帮助解决实际困难</div>
                </div>
                <div class="content-item">
                  <div class="content-title">慰问关怀</div>
                  <div class="content-desc">节日慰问和日常关怀</div>
                </div>
                <div class="content-item">
                  <div class="content-title">信息收集</div>
                  <div class="content-desc">收集相关信息和意见建议</div>
                </div>
              </div>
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
  UserPlus, Users, AlertCircle
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('conscription')

// 功能项列表
const functionItems = ref([
  { key: 'conscription', title: '征兵工作', icon: UserPlus },
  { key: 'armed-visit', title: '武装走访', icon: Users }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'conscription': '征兵工作',
    'armed-visit': '武装走访'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '征兵工作')
})
</script>

<style scoped>
.armed-forces-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 20px;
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

/* 走访内容 */
.visit-content {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.content-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.content-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.content-desc {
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

/* 响应式设计 */
@media (max-width: 768px) {
  .armed-forces-page {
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
