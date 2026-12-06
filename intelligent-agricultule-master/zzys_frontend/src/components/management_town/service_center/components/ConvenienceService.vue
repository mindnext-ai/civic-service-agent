<template>
  <div class="convenience-page">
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
      <!-- 证照办理 -->
      <div v-if="activeFunction === 'certificate'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">证照办理</h3>
          <div class="section-actions">
            <button class="btn-primary">在线预约</button>
            <button class="btn-secondary">进度查询</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">证照类型</h4>
            <div class="card-content">
              <div class="certificate-types">
                <div class="certificate-item">
                  <div class="certificate-title">身份证件</div>
                  <div class="certificate-desc">身份证办理和更换</div>
                </div>
                <div class="certificate-item">
                  <div class="certificate-title">户籍证明</div>
                  <div class="certificate-desc">户口本和户籍证明</div>
                </div>
                <div class="certificate-item">
                  <div class="certificate-title">其他证照</div>
                  <div class="certificate-desc">结婚证、出生证等</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">办理材料</h4>
            <div class="card-content">
              <ul class="material-list">
                <li>申请表</li>
                <li>身份证明</li>
                <li>照片</li>
                <li>相关证明</li>
                <li>委托书</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 事项代办 -->
      <div v-if="activeFunction === 'agency'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">事项代办</h3>
          <div class="section-actions">
            <button class="btn-primary">代办申请</button>
            <button class="btn-secondary">咨询服务</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">代办事项</h4>
            <div class="card-content">
              <div class="agency-types">
                <div class="agency-item">
                  <div class="agency-title">政务代办</div>
                  <div class="agency-desc">行政审批和政务服务</div>
                </div>
                <div class="agency-item">
                  <div class="agency-title">社保代办</div>
                  <div class="agency-desc">社保关系转移和缴费</div>
                </div>
                <div class="agency-item">
                  <div class="agency-title">公共事务</div>
                  <div class="agency-desc">水电气等公共事务</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">办理流程</h4>
            <div class="card-content">
              <ul class="process-list">
                <li>提交申请</li>
                <li>资料审核</li>
                <li>代办受理</li>
                <li>办理进度</li>
                <li>结果反馈</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 便民服务 -->
      <div v-if="activeFunction === 'service'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">便民服务</h3>
          <div class="section-actions">
            <button class="btn-primary">服务预约</button>
            <button class="btn-secondary">信息查询</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">服务内容</h4>
            <div class="card-content">
              <div class="service-types">
                <div class="service-item">
                  <div class="service-title">咨询服务</div>
                  <div class="service-desc">政策咨询和信息查询</div>
                </div>
                <div class="service-item">
                  <div class="service-title">帮办服务</div>
                  <div class="service-desc">特殊群体上门服务</div>
                </div>
                <div class="service-item">
                  <div class="service-title">便民服务</div>
                  <div class="service-desc">便民利民服务事项</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">服务对象</h4>
            <div class="card-content">
              <ul class="target-list">
                <li>老年人</li>
                <li>残疾人</li>
                <li>孕妇</li>
                <li>特殊群体</li>
                <li>一般群众</li>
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
  FileText, Briefcase, UserCheck
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('certificate')

// 功能项列表
const functionItems = ref([
  { key: 'certificate', title: '证照办理', icon: FileText },
  { key: 'agency', title: '事项代办', icon: Briefcase },
  { key: 'service', title: '便民服务', icon: UserCheck }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'certificate': '证照办理',
    'agency': '事项代办',
    'service': '便民服务'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '证照办理')
})
</script>

<style scoped>
.convenience-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 20px;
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
  border-bottom-color: #a8e6cf;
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
  background: #a8e6cf;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.btn-primary:hover {
  background: #3eaf7c;
}

.btn-secondary {
  background: white;
  color: #3eaf7c;
  border: 1px solid #a8e6cf;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-secondary:hover {
  background: #a8e6cf;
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
.material-list,
.process-list,
.target-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.material-list li,
.process-list li,
.target-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  position: relative;
  padding-left: 20px;
}

.material-list li:last-child,
.process-list li:last-child,
.target-list li:last-child {
  border-bottom: none;
}

.material-list li::before,
.process-list li::before,
.target-list li::before {
  content: "•";
  color: #3eaf7c;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 各类型项目样式 */
.certificate-types,
.agency-types,
.service-types {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.certificate-item,
.agency-item,
.service-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.certificate-title,
.agency-title,
.service-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.certificate-desc,
.agency-desc,
.service-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .convenience-page {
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