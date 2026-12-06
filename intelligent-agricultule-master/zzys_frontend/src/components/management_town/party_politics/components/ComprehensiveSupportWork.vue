<template>
  <div class="comprehensive-support-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h2 class="page-title">综合保障</h2>
        <p class="page-subtitle">负责文书资料、公车使用、会务管理等综合保障工作</p>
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
      <!-- 文书资料 -->
      <div v-if="activeFunction === 'document-management'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">文书资料</h3>
          <div class="section-actions">
            <button class="btn-primary">新建文档</button>
            <button class="btn-secondary">文档管理</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">文书类型</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>公文起草与审核</li>
                <li>会议纪要整理</li>
                <li>工作报告编写</li>
                <li>通知公告发布</li>
                <li>资料归档整理</li>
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
                    <div class="step-title">起草</div>
                    <div class="step-desc">按要求起草文书</div>
                  </div>
                </div>
                <div class="step">
                  <div class="step-number">2</div>
                  <div class="step-content">
                    <div class="step-title">审核</div>
                    <div class="step-desc">逐级审核把关</div>
                  </div>
                </div>
                <div class="step">
                  <div class="step-number">3</div>
                  <div class="step-content">
                    <div class="step-title">发布</div>
                    <div class="step-desc">正式发布执行</div>
                  </div>
                </div>
                <div class="step">
                  <div class="step-number">4</div>
                  <div class="step-content">
                    <div class="step-title">归档</div>
                    <div class="step-desc">整理归档保存</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 公车使用 -->
      <div v-if="activeFunction === 'vehicle-management'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">公车使用</h3>
          <div class="section-actions">
            <button class="btn-primary">申请用车</button>
            <button class="btn-secondary">使用记录</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">使用管理</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>用车申请审批</li>
                <li>车辆调度安排</li>
                <li>使用记录登记</li>
                <li>维修保养管理</li>
                <li>费用统计分析</li>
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
                    <div class="notice-title">规范使用</div>
                    <div class="notice-desc">严格按照公车使用规定执行</div>
                  </div>
                </div>
                <div class="notice-item">
                  <AlertCircle class="notice-icon info" />
                  <div class="notice-content">
                    <div class="notice-title">安全第一</div>
                    <div class="notice-desc">确保行车安全，定期检查维护</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 会务管理 -->
      <div v-if="activeFunction === 'meeting-management'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">会务管理</h3>
          <div class="section-actions">
            <button class="btn-primary">安排会议</button>
            <button class="btn-secondary">会议记录</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">会务服务</h4>
            <div class="card-content">
              <div class="meeting-services">
                <div class="service-item">
                  <div class="service-title">会议筹备</div>
                  <div class="service-desc">制定会议方案，准备相关材料</div>
                </div>
                <div class="service-item">
                  <div class="service-title">场地安排</div>
                  <div class="service-desc">预订会议室，布置会场</div>
                </div>
                <div class="service-item">
                  <div class="service-title">后勤保障</div>
                  <div class="service-desc">提供茶水、用餐等服务</div>
                </div>
                <div class="service-item">
                  <div class="service-title">会议记录</div>
                  <div class="service-desc">记录会议内容，整理纪要</div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 其他功能 -->
      <div v-if="activeFunction === 'seal-management'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">盖章登记</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">盖章登记功能内容</div>
        </div>
      </div>

      <div v-if="activeFunction === 'duty-management'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">值班值守</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">值班值守功能内容</div>
        </div>
      </div>

      <div v-if="activeFunction === 'office-supplies'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">办公用品</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">办公用品管理功能内容</div>
        </div>
      </div>

      <div v-if="activeFunction === 'call-records'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">来电记录</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">来电记录功能内容</div>
        </div>
      </div>

      <div v-if="activeFunction === 'leave-approval'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">请假审批</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">请假审批功能内容</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, defineEmits } from 'vue'
import { 
  FileText, Car, Users, Stamp, Clock, Package, Phone, UserCheck, AlertCircle
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('document-management')

// 功能项列表
const functionItems = ref([
  { key: 'document-management', title: '文书资料', icon: FileText },
  { key: 'vehicle-management', title: '公车使用', icon: Car },
  { key: 'meeting-management', title: '会务管理', icon: Users },
  { key: 'seal-management', title: '盖章登记', icon: Stamp },
  { key: 'duty-management', title: '值班值守', icon: Clock },
  { key: 'office-supplies', title: '办公用品', icon: Package },
  { key: 'call-records', title: '来电记录', icon: Phone },
  { key: 'leave-approval', title: '请假审批', icon: UserCheck }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'document-management': '文书资料',
    'vehicle-management': '公车使用',
    'meeting-management': '会务管理',
    'seal-management': '盖章登记',
    'duty-management': '值班值守',
    'office-supplies': '办公用品',
    'call-records': '来电记录',
    'leave-approval': '请假审批'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '文书资料')
})
</script>

<style scoped>
.comprehensive-support-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 20px;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #ffc107 0%, #e0a800 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(255, 193, 7, 0.15);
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
  border-bottom-color: #ffc107;
  background-color: #f8f9fa;
}

.nav-icon {
  width: 18px;
  height: 18px;
  margin-right: 8px;
  color: #6c757d;
}

.nav-item.active .nav-icon {
  color: #ffc107;
}

.nav-text {
  font-size: 14px;
  color: #495057;
}

.nav-item.active .nav-text {
  color: #ffc107;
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
  background: #ffc107;
  color: #212529;
  border: none;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.btn-primary:hover {
  background: #e0a800;
}

.btn-secondary {
  background: white;
  color: #ffc107;
  border: 1px solid #ffc107;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-secondary:hover {
  background: #ffc107;
  color: #212529;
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
  color: #ffc107;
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
  background: #ffc107;
  color: #212529;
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

/* 会务服务 */
.meeting-services {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.service-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.service-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.service-desc {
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
  .comprehensive-support-page {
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
    border-left-color: #ffc107;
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
