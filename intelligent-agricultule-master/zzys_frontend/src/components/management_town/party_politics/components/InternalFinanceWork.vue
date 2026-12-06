<template>
  <div class="internal-finance-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h2 class="page-title">内部财务</h2>
        <p class="page-subtitle">负责预算编制、资产管理、财务报告等内部财务工作</p>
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
      <!-- 预算编制与批复 -->
      <div v-if="activeFunction === 'budget'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">预算编制与批复</h3>
          <div class="section-actions">
            <button class="btn-primary">编制预算</button>
            <button class="btn-secondary">预算查询</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">预算编制流程</h4>
            <div class="card-content">
              <div class="budget-process">
                <div class="budget-step">
                  <div class="budget-number">1</div>
                  <div class="budget-content">
                    <div class="budget-title">需求调研</div>
                    <div class="budget-desc">收集各部门预算需求</div>
                  </div>
                </div>
                <div class="budget-step">
                  <div class="budget-number">2</div>
                  <div class="budget-content">
                    <div class="budget-title">预算编制</div>
                    <div class="budget-desc">编制年度预算草案</div>
                  </div>
                </div>
                <div class="budget-step">
                  <div class="budget-number">3</div>
                  <div class="budget-content">
                    <div class="budget-title">审核论证</div>
                    <div class="budget-desc">审核预算合理性</div>
                  </div>
                </div>
                <div class="budget-step">
                  <div class="budget-number">4</div>
                  <div class="budget-content">
                    <div class="budget-title">批复执行</div>
                    <div class="budget-desc">批复并组织执行</div>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">预算类别</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>人员经费预算</li>
                <li>公用经费预算</li>
                <li>项目支出预算</li>
                <li>资本性支出预算</li>
                <li>专项资金预算</li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 资产管理 -->
      <div v-if="activeFunction === 'asset-management'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">资产管理</h3>
          <div class="section-actions">
            <button class="btn-primary">资产登记</button>
            <button class="btn-secondary">资产盘点</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">资产分类</h4>
            <div class="card-content">
              <div class="asset-types">
                <div class="asset-item">
                  <div class="asset-title">固定资产</div>
                  <div class="asset-desc">房屋建筑物、设备等</div>
                </div>
                <div class="asset-item">
                  <div class="asset-title">流动资产</div>
                  <div class="asset-desc">现金、银行存款等</div>
                </div>
                <div class="asset-item">
                  <div class="asset-title">无形资产</div>
                  <div class="asset-desc">软件、专利等</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">管理要求</h4>
            <div class="card-content">
              <div class="asset-requirements">
                <div class="requirement-item">
                  <Package class="requirement-icon" />
                  <div class="requirement-content">
                    <div class="requirement-title">账实相符</div>
                    <div class="requirement-desc">确保账面与实物相符</div>
                  </div>
                </div>
                <div class="requirement-item">
                  <Shield class="requirement-icon" />
                  <div class="requirement-content">
                    <div class="requirement-title">安全保管</div>
                    <div class="requirement-desc">做好资产安全保管工作</div>
                  </div>
                </div>
                <div class="requirement-item">
                  <TrendingUp class="requirement-icon" />
                  <div class="requirement-content">
                    <div class="requirement-title">有效利用</div>
                    <div class="requirement-desc">提高资产使用效率</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 其他功能占位 -->
      <div v-if="activeFunction === 'accounting'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">结账与报表</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">结账与报表功能内容</div>
        </div>
      </div>

      <div v-if="activeFunction === 'year-end-settlement'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">年终清理结算</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">年终清理结算功能内容</div>
        </div>
      </div>

      <div v-if="activeFunction === 'annual-report'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">年度财务报告</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">年度财务报告功能内容</div>
        </div>
      </div>

      <div v-if="activeFunction === 'audit-supervision'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">财务审计与监督</h3>
        </div>
        <div class="placeholder-content">
          <div class="placeholder-text">财务审计与监督功能内容</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, defineEmits } from 'vue'
import { 
  DollarSign, Package, Calculator, FileText, BarChart3, Eye,
  Shield, TrendingUp
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('budget')

// 功能项列表
const functionItems = ref([
  { key: 'budget', title: '预算编制与批复', icon: DollarSign },
  { key: 'asset-management', title: '资产管理', icon: Package },
  { key: 'accounting', title: '结账与报表', icon: Calculator },
  { key: 'year-end-settlement', title: '年终清理结算', icon: FileText },
  { key: 'annual-report', title: '年度财务报告', icon: BarChart3 },
  { key: 'audit-supervision', title: '财务审计与监督', icon: Eye }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'budget': '预算编制与批复',
    'asset-management': '资产管理',
    'accounting': '结账与报表',
    'year-end-settlement': '年终清理结算',
    'annual-report': '年度财务报告',
    'audit-supervision': '财务审计与监督'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '预算编制与批复')
})
</script>

<style scoped>
.internal-finance-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 20px;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #20c997 0%, #17a085 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(32, 201, 151, 0.15);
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
  border-bottom-color: #20c997;
  background-color: #f8f9fa;
}

.nav-icon {
  width: 18px;
  height: 18px;
  margin-right: 8px;
  color: #6c757d;
}

.nav-item.active .nav-icon {
  color: #20c997;
}

.nav-text {
  font-size: 14px;
  color: #495057;
}

.nav-item.active .nav-text {
  color: #20c997;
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
  background: #20c997;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.btn-primary:hover {
  background: #17a085;
}

.btn-secondary {
  background: white;
  color: #20c997;
  border: 1px solid #20c997;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-secondary:hover {
  background: #20c997;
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
  color: #20c997;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 预算流程 */
.budget-process {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.budget-step {
  display: flex;
  align-items: flex-start;
}

.budget-number {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  background: #20c997;
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 14px;
  font-weight: 600;
  margin-right: 12px;
  flex-shrink: 0;
}

.budget-content {
  flex: 1;
}

.budget-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.budget-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 资产类型 */
.asset-types {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.asset-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.asset-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.asset-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 资产要求 */
.asset-requirements {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.requirement-item {
  display: flex;
  align-items: flex-start;
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.requirement-icon {
  width: 20px;
  height: 20px;
  color: #20c997;
  margin-right: 12px;
  flex-shrink: 0;
  margin-top: 2px;
}

.requirement-content {
  flex: 1;
}

.requirement-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.requirement-desc {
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
  .internal-finance-page {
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
    border-left-color: #20c997;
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
