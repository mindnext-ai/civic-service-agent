<template>
  <div class="organization-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h2 class="page-title">党建组织工作</h2>
        <p class="page-subtitle">负责党员发展、教育管理、组织建设等党的组织工作</p>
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
      <!-- 党员发展 -->
      <div v-if="activeFunction === 'member-development'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">党员发展</h3>
          <div class="section-actions">
            <button class="btn-primary">新增申请人</button>
            <button class="btn-secondary">发展统计</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">发展流程</h4>
            <div class="card-content">
              <div class="process-steps">
                <div class="step">
                  <div class="step-number">1</div>
                  <div class="step-content">
                    <div class="step-title">申请入党</div>
                    <div class="step-desc">递交入党申请书</div>
                  </div>
                </div>
                <div class="step">
                  <div class="step-number">2</div>
                  <div class="step-content">
                    <div class="step-title">确定积极分子</div>
                    <div class="step-desc">经过一年以上培养考察</div>
                  </div>
                </div>
                <div class="step">
                  <div class="step-number">3</div>
                  <div class="step-content">
                    <div class="step-title">确定发展对象</div>
                    <div class="step-desc">经过一年以上培养教育</div>
                  </div>
                </div>
                <div class="step">
                  <div class="step-number">4</div>
                  <div class="step-content">
                    <div class="step-title">预备党员</div>
                    <div class="step-desc">支部大会讨论通过</div>
                  </div>
                </div>
                <div class="step">
                  <div class="step-number">5</div>
                  <div class="step-content">
                    <div class="step-title">正式党员</div>
                    <div class="step-desc">预备期满转为正式党员</div>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">发展标准</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>政治觉悟高，思想品德好</li>
                <li>工作积极主动，业绩突出</li>
                <li>群众基础好，威信较高</li>
                <li>遵纪守法，品行端正</li>
                <li>具备党员基本条件</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">注意事项</h4>
            <div class="card-content">
              <div class="notice-list">
                <div class="notice-item">
                  <AlertCircle class="notice-icon warning" />
                  <div class="notice-content">
                    <div class="notice-title">程序严格</div>
                    <div class="notice-desc">严格按照发展程序，不得简化或跳跃</div>
                  </div>
                </div>
                <div class="notice-item">
                  <AlertCircle class="notice-icon info" />
                  <div class="notice-content">
                    <div class="notice-title">材料齐全</div>
                    <div class="notice-desc">确保各阶段材料完整、规范</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 党员教育管理 -->
      <div v-if="activeFunction === 'member-education'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">党员教育管理</h3>
          <div class="section-actions">
            <button class="btn-primary">组织学习</button>
            <button class="btn-secondary">教育记录</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">教育内容</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>马克思主义理论教育</li>
                <li>党的路线方针政策教育</li>
                <li>党章党规党纪教育</li>
                <li>党的优良传统教育</li>
                <li>形势政策教育</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">教育方式</h4>
            <div class="card-content">
              <div class="education-methods">
                <div class="method-item">
                  <div class="method-title">集中学习</div>
                  <div class="method-desc">组织集体学习讨论</div>
                </div>
                <div class="method-item">
                  <div class="method-title">专题培训</div>
                  <div class="method-desc">开展专题培训班</div>
                </div>
                <div class="method-item">
                  <div class="method-title">实践教育</div>
                  <div class="method-desc">结合实践开展教育</div>
                </div>
                <div class="method-item">
                  <div class="method-title">网络教育</div>
                  <div class="method-desc">利用网络平台学习</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">管理制度</h4>
            <div class="card-content">
              <div class="management-system">
                <div class="system-item">
                  <Calendar class="system-icon" />
                  <div class="system-content">
                    <div class="system-title">三会一课</div>
                    <div class="system-desc">定期召开支部大会、支委会、党小组会，上好党课</div>
                  </div>
                </div>
                <div class="system-item">
                  <Users class="system-icon" />
                  <div class="system-content">
                    <div class="system-title">组织生活会</div>
                    <div class="system-desc">定期召开专题组织生活会</div>
                  </div>
                </div>
                <div class="system-item">
                  <Star class="system-icon" />
                  <div class="system-content">
                    <div class="system-title">民主评议</div>
                    <div class="system-desc">每年开展民主评议党员</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 组织建设 -->
      <div v-if="activeFunction === 'organization-building'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">组织建设</h3>
          <div class="section-actions">
            <button class="btn-primary">组织调整</button>
            <button class="btn-secondary">建设规划</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">建设目标</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>健全组织体系</li>
                <li>优化组织设置</li>
                <li>加强班子建设</li>
                <li>提升组织功能</li>
                <li>增强组织活力</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">组织架构</h4>
            <div class="card-content">
              <div class="org-structure">
                <div class="org-level">
                  <div class="level-title">党委</div>
                  <div class="level-desc">镇党委</div>
                </div>
                <div class="org-arrow">↓</div>
                <div class="org-level">
                  <div class="level-title">党总支</div>
                  <div class="level-desc">各部门党总支</div>
                </div>
                <div class="org-arrow">↓</div>
                <div class="org-level">
                  <div class="level-title">党支部</div>
                  <div class="level-desc">基层党支部</div>
                </div>
                <div class="org-arrow">↓</div>
                <div class="org-level">
                  <div class="level-title">党小组</div>
                  <div class="level-desc">党员小组</div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 党员档案管理 -->
      <div v-if="activeFunction === 'member-archives'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">党员档案管理</h3>
          <div class="section-actions">
            <button class="btn-primary">新建档案</button>
            <button class="btn-secondary">档案查询</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">档案内容</h4>
            <div class="card-content">
              <ul class="responsibility-list">
                <li>入党申请书</li>
                <li>入党志愿书</li>
                <li>思想汇报</li>
                <li>培养考察记录</li>
                <li>转正申请书</li>
                <li>奖惩材料</li>
                <li>组织关系转接材料</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">管理要求</h4>
            <div class="card-content">
              <div class="archive-requirements">
                <div class="requirement-item">
                  <FileText class="requirement-icon" />
                  <div class="requirement-content">
                    <div class="requirement-title">材料完整</div>
                    <div class="requirement-desc">确保档案材料齐全完整</div>
                  </div>
                </div>
                <div class="requirement-item">
                  <Lock class="requirement-icon" />
                  <div class="requirement-content">
                    <div class="requirement-title">保密安全</div>
                    <div class="requirement-desc">严格保密，安全存放</div>
                  </div>
                </div>
                <div class="requirement-item">
                  <RefreshCw class="requirement-icon" />
                  <div class="requirement-content">
                    <div class="requirement-title">及时更新</div>
                    <div class="requirement-desc">及时补充更新档案材料</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 组织关系转接 -->
      <div v-if="activeFunction === 'relationship-transfer'" class="content-section">
        <div class="section-header">
          <h3 class="section-title">组织关系转接</h3>
          <div class="section-actions">
            <button class="btn-primary">转出申请</button>
            <button class="btn-secondary">转入登记</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">转接流程</h4>
            <div class="card-content">
              <div class="transfer-process">
                <div class="transfer-step">
                  <div class="transfer-number">1</div>
                  <div class="transfer-content">
                    <div class="transfer-title">提出申请</div>
                    <div class="transfer-desc">党员提出转移申请</div>
                  </div>
                </div>
                <div class="transfer-step">
                  <div class="transfer-number">2</div>
                  <div class="transfer-content">
                    <div class="transfer-title">审核材料</div>
                    <div class="transfer-desc">核实党员身份和材料</div>
                  </div>
                </div>
                <div class="transfer-step">
                  <div class="transfer-number">3</div>
                  <div class="transfer-content">
                    <div class="transfer-title">开具介绍信</div>
                    <div class="transfer-desc">开具组织关系介绍信</div>
                  </div>
                </div>
                <div class="transfer-step">
                  <div class="transfer-number">4</div>
                  <div class="transfer-content">
                    <div class="transfer-title">接收确认</div>
                    <div class="transfer-desc">接收单位确认接收</div>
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
                    <div class="notice-title">时限要求</div>
                    <div class="notice-desc">组织关系介绍信有效期为3个月</div>
                  </div>
                </div>
                <div class="notice-item">
                  <AlertCircle class="notice-icon info" />
                  <div class="notice-content">
                    <div class="notice-title">材料齐全</div>
                    <div class="notice-desc">确保党员档案材料完整转移</div>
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
import { ref } from 'vue'
import { 
  UserPlus, GraduationCap, Building2, FolderOpen, 
  ArrowRightLeft, AlertCircle, Calendar, Users, 
  Star, FileText, Lock, RefreshCw
} from 'lucide-vue-next'

// 当前激活的功能
const activeFunction = ref('member-development')

// 功能项列表
const functionItems = ref([
  { key: 'member-development', title: '党员发展', icon: UserPlus },
  { key: 'member-education', title: '党员教育管理', icon: GraduationCap },
  { key: 'organization-building', title: '组织建设', icon: Building2 },
  { key: 'member-archives', title: '党员档案管理', icon: FolderOpen },
  { key: 'relationship-transfer', title: '组织关系转接', icon: ArrowRightLeft }
])

// 设置激活功能
const setActiveFunction = (key) => {
  activeFunction.value = key
}
</script>

<style scoped>
.organization-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 20px;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #3b5998 0%, #2d4373 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(59, 89, 152, 0.15);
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
  border-bottom-color: #3b5998;
  background-color: #f8f9fa;
}

.nav-icon {
  width: 18px;
  height: 18px;
  margin-right: 8px;
  color: #6c757d;
}

.nav-item.active .nav-icon {
  color: #3b5998;
}

.nav-text {
  font-size: 14px;
  color: #495057;
}

.nav-item.active .nav-text {
  color: #3b5998;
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
  background: #3b5998;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.btn-primary:hover {
  background: #2d4373;
}

.btn-secondary {
  background: white;
  color: #3b5998;
  border: 1px solid #3b5998;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-secondary:hover {
  background: #3b5998;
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
  color: #3b5998;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 流程步骤 */
.process-steps {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.step {
  display: flex;
  align-items: flex-start;
}

.step-number {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  background: #3b5998;
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 14px;
  font-weight: 600;
  margin-right: 12px;
  flex-shrink: 0;
}

.step-content {
  flex: 1;
}

.step-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.step-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 教育方式 */
.education-methods {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.method-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.method-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.method-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 管理制度 */
.management-system {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.system-item {
  display: flex;
  align-items: flex-start;
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.system-icon {
  width: 20px;
  height: 20px;
  color: #3b5998;
  margin-right: 12px;
  flex-shrink: 0;
  margin-top: 2px;
}

.system-content {
  flex: 1;
}

.system-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.system-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 组织架构 */
.org-structure {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8px;
}

.org-level {
  background: white;
  border: 2px solid #3b5998;
  border-radius: 8px;
  padding: 12px 20px;
  text-align: center;
  min-width: 120px;
}

.level-title {
  font-size: 14px;
  font-weight: 600;
  color: #3b5998;
  margin-bottom: 4px;
}

.level-desc {
  font-size: 12px;
  color: #6c757d;
}

.org-arrow {
  font-size: 20px;
  color: #3b5998;
  font-weight: bold;
}

/* 档案要求 */
.archive-requirements {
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
  color: #3b5998;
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

/* 转接流程 */
.transfer-process {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.transfer-step {
  display: flex;
  align-items: flex-start;
}

.transfer-number {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  background: #3b5998;
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 14px;
  font-weight: 600;
  margin-right: 12px;
  flex-shrink: 0;
}

.transfer-content {
  flex: 1;
}

.transfer-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.transfer-desc {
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
  .organization-page {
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
    border-left-color: #3b5998;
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
  
  .org-structure {
    align-items: stretch;
  }
  
  .org-level {
    min-width: auto;
  }
}
</style>