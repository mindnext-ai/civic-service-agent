<template>
  <div class="congress-cppcc-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h2 class="page-title">人大政协</h2>
        <p class="page-subtitle">负责人大工作、政协工作等民主政治建设</p>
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
      <!-- 人大工作 -->
      <div v-if="activeFunction === 'congress-work'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">人大工作</h3>
          <div class="section-actions">
            <button class="btn-primary">新建会议</button>
            <button class="btn-secondary">工作记录</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">人代会</h4>
            <div class="card-content">
              <div class="congress-meeting">
                <div class="meeting-item">
                  <div class="meeting-title">会议筹备</div>
                  <div class="meeting-desc">制定会议方案，准备相关材料</div>
                </div>
                <div class="meeting-item">
                  <div class="meeting-title">会议召开</div>
                  <div class="meeting-desc">组织召开人民代表大会</div>
                </div>
                <div class="meeting-item">
                  <div class="meeting-title">决议执行</div>
                  <div class="meeting-desc">督促落实会议决议</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">补选代表</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>代表资格审查</li>
                <li>补选程序组织</li>
                <li>候选人推荐</li>
                <li>选举投票组织</li>
                <li>结果确认公布</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">人大代表联络站</h4>
            <div class="card-content">
              <div class="liaison-station">
                <div class="station-function">
                  <div class="function-title">接待选民</div>
                  <div class="function-desc">定期接待选民来访</div>
                </div>
                <div class="station-function">
                  <div class="function-title">收集民意</div>
                  <div class="function-desc">收集群众意见建议</div>
                </div>
                <div class="station-function">
                  <div class="function-title">监督政府</div>
                  <div class="function-desc">监督政府工作执行</div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 政协工作 -->
      <div v-if="activeFunction === 'cppcc-work'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">政协工作</h3>
          <div class="section-actions">
            <button class="btn-primary">新建提案</button>
            <button class="btn-secondary">工作统计</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">政协会客厅</h4>
            <div class="card-content">
              <div class="guest-hall">
                <div class="hall-activity">
                  <div class="activity-title">协商议政</div>
                  <div class="activity-desc">组织政协委员协商议政</div>
                </div>
                <div class="hall-activity">
                  <div class="activity-title">民主监督</div>
                  <div class="activity-desc">开展民主监督活动</div>
                </div>
                <div class="hall-activity">
                  <div class="activity-title">参政议政</div>
                  <div class="activity-desc">参与重大决策讨论</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">社情民意</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>民意信息收集</li>
                <li>社情调研分析</li>
                <li>意见建议整理</li>
                <li>反映渠道畅通</li>
                <li>跟踪办理情况</li>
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
  Users, MessageSquare
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('congress-work')

// 功能项列表
const functionItems = ref([
  { key: 'congress-work', title: '人大工作', icon: Users },
  { key: 'cppcc-work', title: '政协工作', icon: MessageSquare }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'congress-work': '人大工作',
    'cppcc-work': '政协工作'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '人大工作')
})
</script>

<style scoped>
.congress-cppcc-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 20px;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #007bff 0%, #0056b3 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(0, 123, 255, 0.15);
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
  border-bottom-color: #007bff;
  background-color: #f8f9fa;
}

.nav-icon {
  width: 18px;
  height: 18px;
  margin-right: 8px;
  color: #6c757d;
}

.nav-item.active .nav-icon {
  color: #007bff;
}

.nav-text {
  font-size: 14px;
  color: #495057;
}

.nav-item.active .nav-text {
  color: #007bff;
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
  background: #007bff;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.btn-primary:hover {
  background: #0056b3;
}

.btn-secondary {
  background: white;
  color: #007bff;
  border: 1px solid #007bff;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-secondary:hover {
  background: #007bff;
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
  color: #007bff;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 人代会 */
.congress-meeting {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.meeting-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.meeting-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.meeting-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 联络站 */
.liaison-station {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.station-function {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.function-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.function-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 会客厅 */
.guest-hall {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.hall-activity {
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

/* 响应式设计 */
@media (max-width: 768px) {
  .congress-cppcc-page {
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
    border-left-color: #007bff;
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
