<template>
  <div class="agriculture-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h2 class="page-title">农业（一产）</h2>
        <p class="page-subtitle">负责种植业、畜牧业、林业果木、水利渠系等工作</p>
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
      <!-- 种植业 -->
      <div v-if="activeFunction === 'planting'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">种植业</h3>
          <div class="section-actions">
            <button class="btn-primary">数据统计</button>
            <button class="btn-secondary">种植记录</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">种植作物</h4>
            <div class="card-content">
              <div class="crop-types">
                <div class="crop-item">
                  <div class="crop-title">粮食作物</div>
                  <div class="crop-desc">水稻、小麦、玉米等</div>
                </div>
                <div class="crop-item">
                  <div class="crop-title">经济作物</div>
                  <div class="crop-desc">棉花、油菜、花生等</div>
                </div>
                <div class="crop-item">
                  <div class="crop-title">蔬菜瓜果</div>
                  <div class="crop-desc">各类蔬菜和瓜果</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">种植管理</h4>
            <div class="card-content">
              <ul class="management-list">
                <li>土地整备</li>
                <li>播种育苗</li>
                <li>田间管理</li>
                <li>病虫防治</li>
                <li>收获储存</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 畜牧业 -->
      <div v-if="activeFunction === 'livestock'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">畜牧业</h3>
          <div class="section-actions">
            <button class="btn-primary">养殖统计</button>
            <button class="btn-secondary">防疫记录</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">养殖品种</h4>
            <div class="card-content">
              <div class="livestock-types">
                <div class="livestock-item">
                  <div class="livestock-title">家禽养殖</div>
                  <div class="livestock-desc">鸡、鸭、鹅等</div>
                </div>
                <div class="livestock-item">
                  <div class="livestock-title">畜牧养殖</div>
                  <div class="livestock-desc">猪、牛、羊等</div>
                </div>
                <div class="livestock-item">
                  <div class="livestock-title">特种养殖</div>
                  <div class="livestock-desc">兔、鹿等特种动物</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">养殖管理</h4>
            <div class="card-content">
              <ul class="management-list">
                <li>饲养管理</li>
                <li>疫病防控</li>
                <li>环境控制</li>
                <li>繁育管理</li>
                <li>产品加工</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 林业果木 -->
      <div v-if="activeFunction === 'forestry'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">林业果木</h3>
          <div class="section-actions">
            <button class="btn-primary">林木统计</button>
            <button class="btn-secondary">果园管理</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">林木种类</h4>
            <div class="card-content">
              <div class="forestry-types">
                <div class="forestry-item">
                  <div class="forestry-title">经济林木</div>
                  <div class="forestry-desc">果树、茶树等</div>
                </div>
                <div class="forestry-item">
                  <div class="forestry-title">用材林木</div>
                  <div class="forestry-desc">杉木、松树等</div>
                </div>
                <div class="forestry-item">
                  <div class="forestry-title">防护林木</div>
                  <div class="forestry-desc">水土保持林等</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">林业管理</h4>
            <div class="card-content">
              <ul class="management-list">
                <li>造林育林</li>
                <li>林木保护</li>
                <li>病虫害防治</li>
                <li>采伐管理</li>
                <li>林产品开发</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 水利渠系 -->
      <div v-if="activeFunction === 'irrigation'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">水利渠系</h3>
          <div class="section-actions">
            <button class="btn-primary">设施统计</button>
            <button class="btn-secondary">维护记录</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">水利设施</h4>
            <div class="card-content">
              <div class="irrigation-types">
                <div class="irrigation-item">
                  <div class="irrigation-title">灌溉渠道</div>
                  <div class="irrigation-desc">干渠、支渠等</div>
                </div>
                <div class="irrigation-item">
                  <div class="irrigation-title">水利工程</div>
                  <div class="irrigation-desc">水库、泵站等</div>
                </div>
                <div class="irrigation-item">
                  <div class="irrigation-title">节水设施</div>
                  <div class="irrigation-desc">滴灌、喷灌等</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">设施管理</h4>
            <div class="card-content">
              <ul class="management-list">
                <li>日常维护</li>
                <li>设施检修</li>
                <li>水资源调配</li>
                <li>防汛抗旱</li>
                <li>工程改造</li>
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
  Sprout, Bird, TreePine, Droplets
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('planting')

// 功能项列表
const functionItems = ref([
  { key: 'planting', title: '种植业', icon: Sprout },
  { key: 'livestock', title: '畜牧业', icon: Bird },
  { key: 'forestry', title: '林业果木', icon: TreePine },
  { key: 'irrigation', title: '水利渠系', icon: Droplets }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'planting': '种植业',
    'livestock': '畜牧业',
    'forestry': '林业果木',
    'irrigation': '水利渠系'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '种植业')
})
</script>

<style scoped>
.agriculture-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 20px;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #00b894 0%, #00896c 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(0, 184, 148, 0.15);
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
  border-bottom-color: #00b894;
  background-color: #f8f9fa;
}

.nav-icon {
  width: 18px;
  height: 18px;
  margin-right: 8px;
  color: #6c757d;
}

.nav-item.active .nav-icon {
  color: #00b894;
}

.nav-text {
  font-size: 14px;
  color: #495057;
}

.nav-item.active .nav-text {
  color: #00b894;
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
  background: #00b894;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.btn-primary:hover {
  background: #00896c;
}

.btn-secondary {
  background: white;
  color: #00b894;
  border: 1px solid #00b894;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-secondary:hover {
  background: #00b894;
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

/* 管理列表 */
.management-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.management-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  position: relative;
  padding-left: 20px;
}

.management-list li:last-child {
  border-bottom: none;
}

.management-list li::before {
  content: "•";
  color: #00b894;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 种植类型 */
.crop-types,
.livestock-types,
.forestry-types,
.irrigation-types {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.crop-item,
.livestock-item,
.forestry-item,
.irrigation-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.crop-title,
.livestock-title,
.forestry-title,
.irrigation-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.crop-desc,
.livestock-desc,
.forestry-desc,
.irrigation-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .agriculture-page {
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
    border-left-color: #00b894;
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