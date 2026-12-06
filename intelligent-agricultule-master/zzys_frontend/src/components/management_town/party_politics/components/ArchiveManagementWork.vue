<template>
  <div class="archive-management-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h2 class="page-title">档案管理</h2>
        <p class="page-subtitle">负责档案管理制度、档案目录、查阅等档案管理工作</p>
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
      <!-- 档案管理制度 -->
      <div v-if="activeFunction === 'archive-system'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">档案管理制度</h3>
          <div class="section-actions">
            <button class="btn-primary">制度修订</button>
            <button class="btn-secondary">制度查看</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">管理制度</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>档案收集整理制度</li>
                <li>档案保管保护制度</li>
                <li>档案利用服务制度</li>
                <li>档案安全保密制度</li>
                <li>档案鉴定销毁制度</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">管理要求</h4>
            <div class="card-content">
              <div class="management-requirements">
                <div class="requirement-item">
                  <FileText class="requirement-icon" />
                  <div class="requirement-content">
                    <div class="requirement-title">规范管理</div>
                    <div class="requirement-desc">严格按照档案管理规范执行</div>
                  </div>
                </div>
                <div class="requirement-item">
                  <Lock class="requirement-icon" />
                  <div class="requirement-content">
                    <div class="requirement-title">安全保密</div>
                    <div class="requirement-desc">确保档案安全和保密要求</div>
                  </div>
                </div>
                <div class="requirement-item">
                  <Clock class="requirement-icon" />
                  <div class="requirement-content">
                    <div class="requirement-title">及时归档</div>
                    <div class="requirement-desc">按时完成档案收集整理</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 档案管理目录 -->
      <div v-if="activeFunction === 'archive-catalog'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">档案管理目录</h3>
          <div class="section-actions">
            <button class="btn-primary">新建目录</button>
            <button class="btn-secondary">目录管理</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">目录分类</h4>
            <div class="card-content">
              <div class="catalog-types">
                <div class="type-item">
                  <div class="type-title">文书档案</div>
                  <div class="type-desc">公文、会议记录、工作报告等</div>
                </div>
                <div class="type-item">
                  <div class="type-title">人事档案</div>
                  <div class="type-desc">人员档案、任免文件等</div>
                </div>
                <div class="type-item">
                  <div class="type-title">财务档案</div>
                  <div class="type-desc">财务凭证、账簿、报表等</div>
                </div>
                <div class="type-item">
                  <div class="type-title">专门档案</div>
                  <div class="type-desc">照片、录音录像等特殊载体档案</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">编目规则</h4>
            <div class="card-content">
              <div class="cataloging-rules">
                <div class="rule-step">
                  <div class="rule-number">1</div>
                  <div class="rule-content">
                    <div class="rule-title">分类编号</div>
                    <div class="rule-desc">按照档案分类方案编号</div>
                  </div>
                </div>
                <div class="rule-step">
                  <div class="rule-number">2</div>
                  <div class="rule-content">
                    <div class="rule-title">著录信息</div>
                    <div class="rule-desc">填写档案基本信息</div>
                  </div>
                </div>
                <div class="rule-step">
                  <div class="rule-number">3</div>
                  <div class="rule-content">
                    <div class="rule-title">建立索引</div>
                    <div class="rule-desc">建立检索工具</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 查阅档案相关资料 -->
      <div v-if="activeFunction === 'archive-access'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">查阅档案相关资料</h3>
          <div class="section-actions">
            <button class="btn-primary">申请查阅</button>
            <button class="btn-secondary">查阅记录</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">查阅流程</h4>
            <div class="card-content">
              <div class="access-process">
                <div class="access-step">
                  <div class="access-number">1</div>
                  <div class="access-content">
                    <div class="access-title">提出申请</div>
                    <div class="access-desc">填写档案查阅申请表</div>
                  </div>
                </div>
                <div class="access-step">
                  <div class="access-number">2</div>
                  <div class="access-content">
                    <div class="access-title">审核批准</div>
                    <div class="access-desc">档案管理员审核批准</div>
                  </div>
                </div>
                <div class="access-step">
                  <div class="access-number">3</div>
                  <div class="access-content">
                    <div class="access-title">提供利用</div>
                    <div class="access-desc">在指定场所查阅档案</div>
                  </div>
                </div>
                <div class="access-step">
                  <div class="access-number">4</div>
                  <div class="access-content">
                    <div class="access-title">登记归还</div>
                    <div class="access-desc">登记查阅情况并归还</div>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">注意事项</h4>
            <div class="card-content">
              <div class="notice-list">
                <div class="notice-item">
                  <AlertCircle class="notice-icon warning" />
                  <div class="notice-content">
                    <div class="notice-title">保密要求</div>
                    <div class="notice-desc">严格遵守档案保密规定</div>
                  </div>
                </div>
                <div class="notice-item">
                  <AlertCircle class="notice-icon info" />
                  <div class="notice-content">
                    <div class="notice-title">爱护档案</div>
                    <div class="notice-desc">查阅时要爱护档案，不得损坏</div>
                  </div>
                </div>
              </div>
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
  Settings, FolderOpen, Search, FileText, Lock, Clock, AlertCircle
} from 'lucide-vue-next'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前激活的功能
const activeFunction = ref('archive-system')

// 功能项列表
const functionItems = ref([
  { key: 'archive-system', title: '档案管理制度', icon: Settings },
  { key: 'archive-catalog', title: '档案管理目录', icon: FolderOpen },
  { key: 'archive-access', title: '查阅档案相关资料', icon: Search }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
  
  // 发送面包屑信息到父组件
  const functionTitles = {
    'archive-system': '档案管理制度',
    'archive-catalog': '档案管理目录',
    'archive-access': '查阅档案相关资料'
  }
  
  const currentTitle = functionTitles[key]
  if (currentTitle) {
    emit('update-breadcrumb', currentTitle)
  }
}

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '档案管理制度')
})
</script>

<style scoped>
.archive-management-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 20px;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #6f42c1 0%, #5a2d91 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(111, 66, 193, 0.15);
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
  border-bottom-color: #6f42c1;
  background-color: #f8f9fa;
}

.nav-icon {
  width: 18px;
  height: 18px;
  margin-right: 8px;
  color: #6c757d;
}

.nav-item.active .nav-icon {
  color: #6f42c1;
}

.nav-text {
  font-size: 14px;
  color: #495057;
}

.nav-item.active .nav-text {
  color: #6f42c1;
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
  background: #6f42c1;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.btn-primary:hover {
  background: #5a2d91;
}

.btn-secondary {
  background: white;
  color: #6f42c1;
  border: 1px solid #6f42c1;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-secondary:hover {
  background: #6f42c1;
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
  color: #6f42c1;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 管理要求 */
.management-requirements {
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
  color: #6f42c1;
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

/* 目录分类 */
.catalog-types {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.type-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.type-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.type-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 编目规则 */
.cataloging-rules {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.rule-step {
  display: flex;
  align-items: flex-start;
}

.rule-number {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  background: #6f42c1;
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 14px;
  font-weight: 600;
  margin-right: 12px;
  flex-shrink: 0;
}

.rule-content {
  flex: 1;
}

.rule-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.rule-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 查阅流程 */
.access-process {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.access-step {
  display: flex;
  align-items: flex-start;
}

.access-number {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  background: #6f42c1;
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 14px;
  font-weight: 600;
  margin-right: 12px;
  flex-shrink: 0;
}

.access-content {
  flex: 1;
}

.access-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.access-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 注意事项 */
.notice-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.notice-item {
  display: flex;
  align-items: flex-start;
  padding: 12px;
  background: white;
  border-radius: 4px;
  border-left: 4px solid #e9ecef;
}

.notice-icon {
  width: 20px;
  height: 20px;
  margin-right: 12px;
  flex-shrink: 0;
  margin-top: 2px;
}

.notice-icon.warning {
  color: #ffc107;
}

.notice-icon.info {
  color: #17a2b8;
}

.notice-content {
  flex: 1;
}

.notice-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.notice-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .archive-management-page {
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
    border-left-color: #6f42c1;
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
