<template>
  <div class="housing-page">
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
      <!-- 公租房申请 -->
      <div v-if="activeFunction === 'rental'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">公租房申请</h3>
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
                  <div class="condition-title">户籍要求</div>
                  <div class="condition-desc">具有本地户籍或有效居住证</div>
                </div>
                <div class="condition-item">
                  <div class="condition-title">收入标准</div>
                  <div class="condition-desc">家庭人均收入低于规定标准</div>
                </div>
                <div class="condition-item">
                  <div class="condition-title">住房情况</div>
                  <div class="condition-desc">无自有住房或住房面积不足</div>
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
                <li>收入证明</li>
                <li>住房情况说明</li>
                <li>家庭成员关系证明</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 危房改造 -->
      <div v-if="activeFunction === 'renovation'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">危房改造</h3>
          <div class="section-actions">
            <button class="btn-primary">改造申请</button>
            <button class="btn-secondary">补贴查询</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">改造范围</h4>
            <div class="card-content">
              <div class="renovation-types">
                <div class="renovation-item">
                  <div class="renovation-title">结构加固</div>
                  <div class="renovation-desc">房屋主体结构安全加固</div>
                </div>
                <div class="renovation-item">
                  <div class="renovation-title">屋面修缮</div>
                  <div class="renovation-desc">屋顶防水、保温等修缮</div>
                </div>
                <div class="renovation-item">
                  <div class="renovation-title">设施改造</div>
                  <div class="renovation-desc">水电、卫生等设施改造</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">补助标准</h4>
            <div class="card-content">
              <ul class="subsidy-list">
                <li>危房等级鉴定</li>
                <li>改造方案审核</li>
                <li>补助资金标准</li>
                <li>施工质量要求</li>
                <li>验收管理规定</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 住房政策 -->
      <div v-if="activeFunction === 'policy'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">住房政策</h3>
          <div class="section-actions">
            <button class="btn-primary">政策咨询</button>
            <button class="btn-secondary">常见问题</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">保障类型</h4>
            <div class="card-content">
              <div class="policy-types">
                <div class="policy-item">
                  <div class="policy-title">公租房保障</div>
                  <div class="policy-desc">面向中低收入住房困难家庭</div>
                </div>
                <div class="policy-item">
                  <div class="policy-title">危房改造</div>
                  <div class="policy-desc">农村危房改造政策支持</div>
                </div>
                <div class="policy-item">
                  <div class="policy-title">住房补贴</div>
                  <div class="policy-desc">租赁补贴等住房保障</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">服务对象</h4>
            <div class="card-content">
              <ul class="target-list">
                <li>低收入家庭</li>
                <li>新就业职工</li>
                <li>外来务工人员</li>
                <li>特殊困难群体</li>
                <li>其他保障对象</li>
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
  Home, FileText
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('rental')

// 功能项列表
const functionItems = ref([
  { key: 'rental', title: '公租房申请', icon: Home },
  { key: 'renovation', title: '危房改造', icon: Home },
  { key: 'policy', title: '住房政策', icon: FileText }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'rental': '公租房申请',
    'renovation': '危房改造',
    'policy': '住房政策'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '公租房申请')
})
</script>

<style scoped>
.housing-page {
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
.subsidy-list,
.target-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.material-list li,
.subsidy-list li,
.target-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  position: relative;
  padding-left: 20px;
}

.material-list li:last-child,
.subsidy-list li:last-child,
.target-list li:last-child {
  border-bottom: none;
}

.material-list li::before,
.subsidy-list li::before,
.target-list li::before {
  content: "•";
  color: #3eaf7c;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 各类型项目样式 */
.condition-types,
.renovation-types,
.policy-types {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.condition-item,
.renovation-item,
.policy-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.condition-title,
.renovation-title,
.policy-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.condition-desc,
.renovation-desc,
.policy-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .housing-page {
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