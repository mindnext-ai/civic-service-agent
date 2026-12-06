<template>
  <div class="education-page">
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
      <!-- 助学补贴 -->
      <div v-if="activeFunction === 'subsidy'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">助学补贴</h3>
          <div class="section-actions">
            <button class="btn-primary">补贴申请</button>
            <button class="btn-secondary">进度查询</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">补贴类型</h4>
            <div class="card-content">
              <div class="subsidy-types">
                <div class="subsidy-item">
                  <div class="subsidy-title">生活补贴</div>
                  <div class="subsidy-desc">困难学生生活费补助</div>
                </div>
                <div class="subsidy-item">
                  <div class="subsidy-title">学费补贴</div>
                  <div class="subsidy-desc">学费减免和补助</div>
                </div>
                <div class="subsidy-item">
                  <div class="subsidy-title">交通补贴</div>
                  <div class="subsidy-desc">上学交通费补助</div>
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
                <li>学籍证明</li>
                <li>困难证明</li>
                <li>成绩证明</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 教育资助 -->
      <div v-if="activeFunction === 'assistance'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">教育资助</h3>
          <div class="section-actions">
            <button class="btn-primary">资助申请</button>
            <button class="btn-secondary">政策咨询</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">资助项目</h4>
            <div class="card-content">
              <div class="assistance-types">
                <div class="assistance-item">
                  <div class="assistance-title">奖学金</div>
                  <div class="assistance-desc">优秀学生奖励资助</div>
                </div>
                <div class="assistance-item">
                  <div class="assistance-title">助学金</div>
                  <div class="assistance-desc">家庭经济困难学生资助</div>
                </div>
                <div class="assistance-item">
                  <div class="assistance-title">特殊资助</div>
                  <div class="assistance-desc">特殊群体教育资助</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">资助标准</h4>
            <div class="card-content">
              <ul class="standard-list">
                <li>资助对象</li>
                <li>资助金额</li>
                <li>发放方式</li>
                <li>评定条件</li>
                <li>管理规定</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 教育服务 -->
      <div v-if="activeFunction === 'service'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">教育服务</h3>
          <div class="section-actions">
            <button class="btn-primary">服务咨询</button>
            <button class="btn-secondary">信息查询</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">服务内容</h4>
            <div class="card-content">
              <div class="service-types">
                <div class="service-item">
                  <div class="service-title">入学服务</div>
                  <div class="service-desc">入学政策咨询和办理</div>
                </div>
                <div class="service-item">
                  <div class="service-title">学籍管理</div>
                  <div class="service-desc">学籍信息管理和变更</div>
                </div>
                <div class="service-item">
                  <div class="service-title">教育咨询</div>
                  <div class="service-desc">教育政策和信息咨询</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">服务对象</h4>
            <div class="card-content">
              <ul class="target-list">
                <li>适龄儿童</li>
                <li>在校学生</li>
                <li>困难家庭</li>
                <li>特殊群体</li>
                <li>外来务工子女</li>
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
  Wallet, GraduationCap, BookOpen
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('subsidy')

// 功能项列表
const functionItems = ref([
  { key: 'subsidy', title: '助学补贴', icon: Wallet },
  { key: 'assistance', title: '教育资助', icon: GraduationCap },
  { key: 'service', title: '教育服务', icon: BookOpen }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'subsidy': '助学补贴',
    'assistance': '教育资助',
    'service': '教育服务'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '助学补贴')
})
</script>

<style scoped>
.education-page {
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
.target-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.material-list li,
.standard-list li,
.target-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  position: relative;
  padding-left: 20px;
}

.material-list li:last-child,
.standard-list li:last-child,
.target-list li:last-child {
  border-bottom: none;
}

.material-list li::before,
.standard-list li::before,
.target-list li::before {
  content: "•";
  color: #3eaf7c;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 各类型项目样式 */
.subsidy-types,
.assistance-types,
.service-types {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.subsidy-item,
.assistance-item,
.service-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.subsidy-title,
.assistance-title,
.service-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.subsidy-desc,
.assistance-desc,
.service-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .education-page {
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