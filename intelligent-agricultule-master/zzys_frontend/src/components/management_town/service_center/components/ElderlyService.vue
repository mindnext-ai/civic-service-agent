<template>
  <div class="elderly-page">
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
      <!-- 养老补贴 -->
      <div v-if="activeFunction === 'subsidy'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">养老补贴</h3>
          <div class="section-actions">
            <button class="btn-primary">补贴申请</button>
            <button class="btn-secondary">发放查询</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">补贴类型</h4>
            <div class="card-content">
              <div class="subsidy-types">
                <div class="subsidy-item">
                  <div class="subsidy-title">高龄补贴</div>
                  <div class="subsidy-desc">80岁以上老年人补贴</div>
                </div>
                <div class="subsidy-item">
                  <div class="subsidy-title">养老服务补贴</div>
                  <div class="subsidy-desc">特殊困难老年人补贴</div>
                </div>
                <div class="subsidy-item">
                  <div class="subsidy-title">护理补贴</div>
                  <div class="subsidy-desc">失能老年人护理补贴</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">申请材料</h4>
            <div class="card-content">
              <ul class="material-list">
                <li>身份证明</li>
                <li>户口本</li>
                <li>年龄证明</li>
                <li>居住证明</li>
                <li>银行账户</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 居家养老 -->
      <div v-if="activeFunction === 'home-care'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">居家养老</h3>
          <div class="section-actions">
            <button class="btn-primary">服务预约</button>
            <button class="btn-secondary">评估申请</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">服务内容</h4>
            <div class="card-content">
              <div class="service-types">
                <div class="service-item">
                  <div class="service-title">生活照料</div>
                  <div class="service-desc">助餐、助浴、助洁等服务</div>
                </div>
                <div class="service-item">
                  <div class="service-title">医疗保健</div>
                  <div class="service-desc">健康体检、上门诊疗等</div>
                </div>
                <div class="service-item">
                  <div class="service-title">精神慰藉</div>
                  <div class="service-desc">聊天陪伴、文化娱乐等</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">服务标准</h4>
            <div class="card-content">
              <ul class="standard-list">
                <li>需求评估</li>
                <li>制定计划</li>
                <li>人员配置</li>
                <li>服务记录</li>
                <li>质量监督</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 养老机构 -->
      <div v-if="activeFunction === 'institution'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">养老机构</h3>
          <div class="section-actions">
            <button class="btn-primary">入住申请</button>
            <button class="btn-secondary">机构查询</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">机构类型</h4>
            <div class="card-content">
              <div class="institution-types">
                <div class="institution-item">
                  <div class="institution-title">公办养老院</div>
                  <div class="institution-desc">政府举办的养老服务机构</div>
                </div>
                <div class="institution-item">
                  <div class="institution-title">民办养老院</div>
                  <div class="institution-desc">社会力量举办的养老机构</div>
                </div>
                <div class="institution-item">
                  <div class="institution-title">社区养老站</div>
                  <div class="institution-desc">社区嵌入式养老服务设施</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">入住流程</h4>
            <div class="card-content">
              <ul class="process-list">
                <li>预约参观</li>
                <li>评估体检</li>
                <li>签订协议</li>
                <li>缴费办理</li>
                <li>安排入住</li>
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
  Wallet, Home, Building
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('subsidy')

// 功能项列表
const functionItems = ref([
  { key: 'subsidy', title: '养老补贴', icon: Wallet },
  { key: 'home-care', title: '居家养老', icon: Home },
  { key: 'institution', title: '养老机构', icon: Building }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'subsidy': '养老补贴',
    'home-care': '居家养老',
    'institution': '养老机构'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '养老补贴')
})
</script>

<style scoped>
.elderly-page {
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
.standard-list,
.process-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.material-list li,
.standard-list li,
.process-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  position: relative;
  padding-left: 20px;
}

.material-list li:last-child,
.standard-list li:last-child,
.process-list li:last-child {
  border-bottom: none;
}

.material-list li::before,
.standard-list li::before,
.process-list li::before {
  content: "•";
  color: #3eaf7c;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 各类型项目样式 */
.subsidy-types,
.service-types,
.institution-types {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.subsidy-item,
.service-item,
.institution-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.subsidy-title,
.service-title,
.institution-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.subsidy-desc,
.service-desc,
.institution-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .elderly-page {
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