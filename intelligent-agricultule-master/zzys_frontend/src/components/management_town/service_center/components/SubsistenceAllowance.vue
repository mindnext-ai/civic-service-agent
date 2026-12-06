<template>
  <div class="subsistence-page">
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
      <!-- 申请流程 -->
      <div v-if="activeFunction === 'application'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">申请流程</h3>
          <div class="section-actions">
            <button class="btn-primary">在线申请</button>
            <button class="btn-secondary">进度查询</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">申请条件</h4>
            <div class="card-content">
              <div class="condition-types">
                <div class="condition-item">
                  <div class="condition-title">收入标准</div>
                  <div class="condition-desc">家庭人均收入低于当地最低生活保障标准</div>
                </div>
                <div class="condition-item">
                  <div class="condition-title">财产状况</div>
                  <div class="condition-desc">家庭财产符合相关规定要求</div>
                </div>
                <div class="condition-item">
                  <div class="condition-title">户籍要求</div>
                  <div class="condition-desc">具有本地户籍且实际居住生活</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">办理流程</h4>
            <div class="card-content">
              <ul class="process-list">
                <li>提交申请材料</li>
                <li>入户调查核实</li>
                <li>民主评议</li>
                <li>公示审核</li>
                <li>审批发证</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 政策咨询 -->
      <div v-if="activeFunction === 'policy'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">政策咨询</h3>
          <div class="section-actions">
            <button class="btn-primary">在线咨询</button>
            <button class="btn-secondary">常见问题</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">政策解读</h4>
            <div class="card-content">
              <div class="policy-types">
                <div class="policy-item">
                  <div class="policy-title">保障标准</div>
                  <div class="policy-desc">最低生活保障金的发放标准和调整机制</div>
                </div>
                <div class="policy-item">
                  <div class="policy-title">保障范围</div>
                  <div class="policy-desc">低保对象的认定标准和保障类别</div>
                </div>
                <div class="policy-item">
                  <div class="policy-title">动态管理</div>
                  <div class="policy-desc">低保家庭的定期核查和动态调整</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">所需材料</h4>
            <div class="card-content">
              <ul class="material-list">
                <li>户口本及身份证</li>
                <li>收入证明材料</li>
                <li>财产状况说明</li>
                <li>家庭成员关系证明</li>
                <li>特殊情况证明</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 在线办理 -->
      <div v-if="activeFunction === 'online'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">在线办理</h3>
          <div class="section-actions">
            <button class="btn-primary">材料上传</button>
            <button class="btn-secondary">进度查询</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">办理指南</h4>
            <div class="card-content">
              <div class="guide-types">
                <div class="guide-item">
                  <div class="guide-title">注册认证</div>
                  <div class="guide-desc">实名注册和身份认证流程</div>
                </div>
                <div class="guide-item">
                  <div class="guide-title">材料提交</div>
                  <div class="guide-desc">申请材料的在线提交要求</div>
                </div>
                <div class="guide-item">
                  <div class="guide-title">进度跟踪</div>
                  <div class="guide-desc">申请进度的查询和反馈</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">注意事项</h4>
            <div class="card-content">
              <ul class="notice-list">
                <li>材料真实完整</li>
                <li>按时补充材料</li>
                <li>保持联系畅通</li>
                <li>及时查看反馈</li>
                <li>遵守相关规定</li>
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
  FileText, Book, Globe
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('application')

// 功能项列表
const functionItems = ref([
  { key: 'application', title: '申请流程', icon: FileText },
  { key: 'policy', title: '政策咨询', icon: Book },
  { key: 'online', title: '在线办理', icon: Globe }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'application': '申请流程',
    'policy': '政策咨询',
    'online': '在线办理'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '申请流程')
})
</script>

<style scoped>
.subsistence-page {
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
.process-list,
.material-list,
.notice-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.process-list li,
.material-list li,
.notice-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  position: relative;
  padding-left: 20px;
}

.process-list li:last-child,
.material-list li:last-child,
.notice-list li:last-child {
  border-bottom: none;
}

.process-list li::before,
.material-list li::before,
.notice-list li::before {
  content: "•";
  color: #3eaf7c;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 各类型项目样式 */
.condition-types,
.policy-types,
.guide-types {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.condition-item,
.policy-item,
.guide-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.condition-title,
.policy-title,
.guide-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.condition-desc,
.policy-desc,
.guide-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .subsistence-page {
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