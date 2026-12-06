<template>
  <div class="special-care-page">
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
      <!-- 优抚对象 -->
      <div v-if="activeFunction === 'veterans'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">优抚对象</h3>
          <div class="section-actions">
            <button class="btn-primary">待遇申请</button>
            <button class="btn-secondary">信息查询</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">优抚对象类别</h4>
            <div class="card-content">
              <div class="category-types">
                <div class="category-item">
                  <div class="category-title">革命伤残军人</div>
                  <div class="category-desc">伤残等级认定、抚恤待遇等</div>
                </div>
                <div class="category-item">
                  <div class="category-title">烈士遗属</div>
                  <div class="category-desc">定期抚恤金、医疗保障等</div>
                </div>
                <div class="category-item">
                  <div class="category-title">退役军人</div>
                  <div class="category-desc">安置补助、就业培训等</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">优待政策</h4>
            <div class="card-content">
              <ul class="policy-list">
                <li>抚恤补助</li>
                <li>医疗优待</li>
                <li>住房保障</li>
                <li>教育优待</li>
                <li>就业扶持</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 残疾人服务 -->
      <div v-if="activeFunction === 'disability'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">残疾人服务</h3>
          <div class="section-actions">
            <button class="btn-primary">证件办理</button>
            <button class="btn-secondary">补贴申请</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">服务内容</h4>
            <div class="card-content">
              <div class="service-types">
                <div class="service-item">
                  <div class="service-title">残疾证办理</div>
                  <div class="service-desc">残疾评定、证件办理等</div>
                </div>
                <div class="service-item">
                  <div class="service-title">康复服务</div>
                  <div class="service-desc">康复训练、辅具适配等</div>
                </div>
                <div class="service-item">
                  <div class="service-title">托养照护</div>
                  <div class="service-desc">生活照料、护理服务等</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">补贴项目</h4>
            <div class="card-content">
              <ul class="subsidy-list">
                <li>生活补贴</li>
                <li>护理补贴</li>
                <li>康复补贴</li>
                <li>教育补助</li>
                <li>就业补贴</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 帮扶记录 -->
      <div v-if="activeFunction === 'assistance'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">帮扶记录</h3>
          <div class="section-actions">
            <button class="btn-primary">记录登记</button>
            <button class="btn-secondary">统计分析</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">帮扶内容</h4>
            <div class="card-content">
              <div class="help-types">
                <div class="help-item">
                  <div class="help-title">走访慰问</div>
                  <div class="help-desc">定期走访、节日慰问等</div>
                </div>
                <div class="help-item">
                  <div class="help-title">生活救助</div>
                  <div class="help-desc">临时救助、节日补助等</div>
                </div>
                <div class="help-item">
                  <div class="help-title">就业帮扶</div>
                  <div class="help-desc">职业介绍、创业扶持等</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">工作要求</h4>
            <div class="card-content">
              <ul class="requirement-list">
                <li>及时登记</li>
                <li>跟踪回访</li>
                <li>建档立卡</li>
                <li>定期汇总</li>
                <li>效果评估</li>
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
  Medal, ClipboardList
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('veterans')

// 功能项列表
const functionItems = ref([
  { key: 'veterans', title: '优抚对象', icon: Medal },
  { key: 'disability', title: '残疾人服务', icon: Medal },
  { key: 'assistance', title: '帮扶记录', icon: ClipboardList }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'veterans': '优抚对象',
    'disability': '残疾人服务',
    'assistance': '帮扶记录'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '优抚对象')
})
</script>

<style scoped>
.special-care-page {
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
.policy-list,
.subsidy-list,
.requirement-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.policy-list li,
.subsidy-list li,
.requirement-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  position: relative;
  padding-left: 20px;
}

.policy-list li:last-child,
.subsidy-list li:last-child,
.requirement-list li:last-child {
  border-bottom: none;
}

.policy-list li::before,
.subsidy-list li::before,
.requirement-list li::before {
  content: "•";
  color: #3eaf7c;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 各类型项目样式 */
.category-types,
.service-types,
.help-types {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.category-item,
.service-item,
.help-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.category-title,
.service-title,
.help-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.category-desc,
.service-desc,
.help-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .special-care-page {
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