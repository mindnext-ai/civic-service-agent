<template>
  <div class="employment-page">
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
      <!-- 就业指导 -->
      <div v-if="activeFunction === 'guidance'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">就业指导</h3>
          <div class="section-actions">
            <button class="btn-primary">预约咨询</button>
            <button class="btn-secondary">岗位查询</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">指导内容</h4>
            <div class="card-content">
              <div class="guidance-types">
                <div class="guidance-item">
                  <div class="guidance-title">职业规划</div>
                  <div class="guidance-desc">个人职业发展方向指导</div>
                </div>
                <div class="guidance-item">
                  <div class="guidance-title">求职技巧</div>
                  <div class="guidance-desc">简历制作、面试技巧等</div>
                </div>
                <div class="guidance-item">
                  <div class="guidance-title">政策咨询</div>
                  <div class="guidance-desc">就业创业政策解读</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">服务方式</h4>
            <div class="card-content">
              <ul class="service-list">
                <li>一对一咨询</li>
                <li>小组辅导</li>
                <li>专题讲座</li>
                <li>网上咨询</li>
                <li>电话咨询</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 职业培训 -->
      <div v-if="activeFunction === 'training'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">职业培训</h3>
          <div class="section-actions">
            <button class="btn-primary">培训报名</button>
            <button class="btn-secondary">补贴申请</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">培训项目</h4>
            <div class="card-content">
              <div class="training-types">
                <div class="training-item">
                  <div class="training-title">技能培训</div>
                  <div class="training-desc">职业技能提升培训</div>
                </div>
                <div class="training-item">
                  <div class="training-title">创业培训</div>
                  <div class="training-desc">创业知识和实务培训</div>
                </div>
                <div class="training-item">
                  <div class="training-title">岗前培训</div>
                  <div class="training-desc">企业岗位适应性培训</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">培训政策</h4>
            <div class="card-content">
              <ul class="policy-list">
                <li>培训补贴</li>
                <li>生活补贴</li>
                <li>交通补贴</li>
                <li>鉴定补贴</li>
                <li>创业补贴</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 就业市场 -->
      <div v-if="activeFunction === 'market'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">就业市场</h3>
          <div class="section-actions">
            <button class="btn-primary">招聘信息</button>
            <button class="btn-secondary">企业信息</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">市场服务</h4>
            <div class="card-content">
              <div class="market-types">
                <div class="market-item">
                  <div class="market-title">招聘会</div>
                  <div class="market-desc">定期举办各类招聘会</div>
                </div>
                <div class="market-item">
                  <div class="market-title">岗位推荐</div>
                  <div class="market-desc">精准推荐合适岗位</div>
                </div>
                <div class="market-item">
                  <div class="market-title">用工对接</div>
                  <div class="market-desc">企业用工需求对接</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">服务对象</h4>
            <div class="card-content">
              <ul class="target-list">
                <li>高校毕业生</li>
                <li>农村劳动力</li>
                <li>就业困难人员</li>
                <li>退役军人</li>
                <li>失业人员</li>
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
  Compass, GraduationCap, Briefcase
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('guidance')

// 功能项列表
const functionItems = ref([
  { key: 'guidance', title: '就业指导', icon: Compass },
  { key: 'training', title: '职业培训', icon: GraduationCap },
  { key: 'market', title: '就业市场', icon: Briefcase }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'guidance': '就业指导',
    'training': '职业培训',
    'market': '就业市场'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '就业指导')
})
</script>

<style scoped>
.employment-page {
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
.service-list,
.policy-list,
.target-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.service-list li,
.policy-list li,
.target-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  position: relative;
  padding-left: 20px;
}

.service-list li:last-child,
.policy-list li:last-child,
.target-list li:last-child {
  border-bottom: none;
}

.service-list li::before,
.policy-list li::before,
.target-list li::before {
  content: "•";
  color: #3eaf7c;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 各类型项目样式 */
.guidance-types,
.training-types,
.market-types {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.guidance-item,
.training-item,
.market-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.guidance-title,
.training-title,
.market-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.guidance-desc,
.training-desc,
.market-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .employment-page {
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