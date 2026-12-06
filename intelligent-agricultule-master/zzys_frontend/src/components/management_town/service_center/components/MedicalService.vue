<template>
  <div class="medical-page">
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
      <!-- 医保服务 -->
      <div v-if="activeFunction === 'insurance'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">医保服务</h3>
          <div class="section-actions">
            <button class="btn-primary">参保登记</button>
            <button class="btn-secondary">待遇查询</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">参保类型</h4>
            <div class="card-content">
              <div class="insurance-types">
                <div class="insurance-item">
                  <div class="insurance-title">城乡居民医保</div>
                  <div class="insurance-desc">适用于城乡居民的基本医疗保险</div>
                </div>
                <div class="insurance-item">
                  <div class="insurance-title">职工医保</div>
                  <div class="insurance-desc">适用于用人单位职工的医疗保险</div>
                </div>
                <div class="insurance-item">
                  <div class="insurance-title">补充医保</div>
                  <div class="insurance-desc">基本医保的补充保障</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">办理材料</h4>
            <div class="card-content">
              <ul class="material-list">
                <li>身份证明</li>
                <li>户口本</li>
                <li>居住证明</li>
                <li>工作证明</li>
                <li>照片材料</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 大病救助 -->
      <div v-if="activeFunction === 'serious-illness'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">大病救助</h3>
          <div class="section-actions">
            <button class="btn-primary">救助申请</button>
            <button class="btn-secondary">进度查询</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">救助范围</h4>
            <div class="card-content">
              <div class="assistance-types">
                <div class="assistance-item">
                  <div class="assistance-title">重特大疾病</div>
                  <div class="assistance-desc">符合目录的重特大疾病医疗费用</div>
                </div>
                <div class="assistance-item">
                  <div class="assistance-title">慢性病</div>
                  <div class="assistance-desc">符合条件的慢性病医疗费用</div>
                </div>
                <div class="assistance-item">
                  <div class="assistance-title">特殊人群</div>
                  <div class="assistance-desc">低保、特困等困难群众</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">申请流程</h4>
            <div class="card-content">
              <ul class="process-list">
                <li>提交申请</li>
                <li>资格审核</li>
                <li>费用核定</li>
                <li>公示审批</li>
                <li>资金发放</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 定点医疗 -->
      <div v-if="activeFunction === 'designated'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">定点医疗</h3>
          <div class="section-actions">
            <button class="btn-primary">医院查询</button>
            <button class="btn-secondary">药店查询</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">定点类型</h4>
            <div class="card-content">
              <div class="hospital-types">
                <div class="hospital-item">
                  <div class="hospital-title">定点医院</div>
                  <div class="hospital-desc">医保定点医疗机构</div>
                </div>
                <div class="hospital-item">
                  <div class="hospital-title">定点药店</div>
                  <div class="hospital-desc">医保定点零售药店</div>
                </div>
                <div class="hospital-item">
                  <div class="hospital-title">社区卫生</div>
                  <div class="hospital-desc">社区卫生服务中心</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">结算方式</h4>
            <div class="card-content">
              <ul class="settlement-list">
                <li>刷卡结算</li>
                <li>手机支付</li>
                <li>异地结算</li>
                <li>零星报销</li>
                <li>转诊结算</li>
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
  Heart, Activity, Hospital
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('insurance')

// 功能项列表
const functionItems = ref([
  { key: 'insurance', title: '医保服务', icon: Heart },
  { key: 'serious-illness', title: '大病救助', icon: Activity },
  { key: 'designated', title: '定点医疗', icon: Hospital }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'insurance': '医保服务',
    'serious-illness': '大病救助',
    'designated': '定点医疗'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '医保服务')
})
</script>

<style scoped>
.medical-page {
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
.settlement-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.material-list li,
.process-list li,
.settlement-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  position: relative;
  padding-left: 20px;
}

.material-list li:last-child,
.process-list li:last-child,
.settlement-list li:last-child {
  border-bottom: none;
}

.material-list li::before,
.process-list li::before,
.settlement-list li::before {
  content: "•";
  color: #3eaf7c;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 各类型项目样式 */
.insurance-types,
.assistance-types,
.hospital-types {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.insurance-item,
.assistance-item,
.hospital-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.insurance-title,
.assistance-title,
.hospital-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.insurance-desc,
.assistance-desc,
.hospital-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .medical-page {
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