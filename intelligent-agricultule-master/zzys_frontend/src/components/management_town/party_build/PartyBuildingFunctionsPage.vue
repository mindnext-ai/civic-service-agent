<template>
  <div class="party-building-page">
    <!-- 主页面 -->
    <div v-if="currentView === 'main'">
      <!-- 页面标题 -->
      <div class="page-header">
        <div class="header-content">
          <h2 class="page-title">党建办</h2>
          <p class="page-subtitle">党建工作办公室职能清单</p>
        </div>
        <div class="header-actions">
          <button class="btn-intro">部门介绍</button>
        </div>
      </div>

      <!-- 功能模块网格 -->
      <div class="functions-grid">
        <!-- 组织工作 -->
        <div class="function-card" @click="navigateToWork('organization')">
          <div class="function-header">
            <div class="function-icon">
              <Users class="icon" />
            </div>
            <div class="function-title">组织工作</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责党员发展、党费收缴、党员培训等工作
          </div>
        </div>

        <!-- 纪检工作 -->
        <div class="function-card" @click="navigateToWork('discipline')">
          <div class="function-header">
            <div class="function-icon">
              <Shield class="icon" />
            </div>
            <div class="function-title">纪检工作</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责监督执纪、维护党的纪律等工作
          </div>
        </div>

        <!-- 宣传工作 -->
        <div class="function-card" @click="navigateToWork('propaganda')">
          <div class="function-header">
            <div class="function-icon">
              <MessageSquare class="icon" />
            </div>
            <div class="function-title">宣传工作</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责理论学习、意识形态、环境卫生等工作
          </div>
        </div>

        <!-- 社会工作 -->
        <div class="function-card" @click="navigateToWork('social')">
          <div class="function-header">
            <div class="function-icon">
              <Building class="icon" />
            </div>
            <div class="function-title">社会工作</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责两新组织、村务公开等社会工作
          </div>
        </div>

        <!-- 统战工作 -->
        <div class="function-card" @click="navigateToWork('united-front')">
          <div class="function-header">
            <div class="function-icon">
              <Globe class="icon" />
            </div>
            <div class="function-title">统战工作</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责党外人士、民营企业家、宗教事务等工作
          </div>
        </div>

        <!-- 群团工作 -->
        <div class="function-card" @click="navigateToWork('mass')">
          <div class="function-header">
            <div class="function-icon">
              <Users2 class="icon" />
            </div>
            <div class="function-title">群团工作</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责工会、团委、妇联等群团组织工作
          </div>
        </div>

        <!-- 编制工作 -->
        <div class="function-card" @click="navigateToWork('organization-structure')">
          <div class="function-header">
            <div class="function-icon">
              <FileText class="icon" />
            </div>
            <div class="function-title">编制工作</div>
            <div class="nav-arrow">
              <ChevronRight class="arrow-icon" />
            </div>
          </div>
          <div class="function-description">
            负责机构编制和权责清单管理工作
          </div>
        </div>
      </div>

      <!-- 常用功能 -->
      <div class="common-functions">
        <div class="section-header">
          <h3 class="section-title">常用功能</h3>
        </div>
        <div class="common-functions-grid">
          <div class="common-function-item" @click="quickAccess('organization', 'member-development')">
            <div class="common-function-icon">
              <UserPlus class="icon" />
            </div>
            <div class="common-function-text">党员发展</div>
          </div>
          <div class="common-function-item" @click="quickAccess('organization', 'party-fee')">
            <div class="common-function-icon">
              <Wallet class="icon" />
            </div>
            <div class="common-function-text">党费收缴</div>
          </div>
          <div class="common-function-item" @click="quickAccess('organization', 'training')">
            <div class="common-function-icon">
              <GraduationCap class="icon" />
            </div>
            <div class="common-function-text">党员培训</div>
          </div>
          <div class="common-function-item" @click="quickAccess('discipline', 'supervision')">
            <div class="common-function-icon">
              <Eye class="icon" />
            </div>
            <div class="common-function-text">监督检查</div>
          </div>
          <div class="common-function-item" @click="quickAccess('propaganda', 'theory-group')">
            <div class="common-function-icon">
              <BookOpen class="icon" />
            </div>
            <div class="common-function-text">理论学习</div>
          </div>
          <div class="common-function-item" @click="quickAccess('social', 'village-affairs')">
            <div class="common-function-icon">
              <FileChart class="icon" />
            </div>
            <div class="common-function-text">村务公开</div>
          </div>
        </div>
      </div>
    </div>

    <!-- 子页面内容 -->
    <div v-else class="work-detail-page">
      <component :is="getCurrentWorkComponent()" :initial-function="targetFunction" />
    </div>
  </div>
</template>

<script setup>
import { ref, watch, defineEmits } from 'vue'
import { 
  Users, Shield, MessageSquare, Building, Globe, Users2, FileText,
  UserPlus, Wallet, GraduationCap, Eye, BookOpen, ChevronRight
} from 'lucide-vue-next'

// 导入子组件
import OrganizationWork from '../../../components/management_town/party_build/function/PartyBuildingOrganizationPage.vue'
import DisciplineWork from '../../../components/management_town/party_build/function/PartyBuildingDisciplinePage.vue'
import PropagandaWork from '../../../components/management_town/party_build/function/PropagandaWork.vue'
import SocialWork from '../../../components/management_town/party_build/function/SocialWork.vue'
import UnitedFrontWork from '../../../components/management_town/party_build/function/UnitedFrontWork.vue'
import MassWork from '../../../components/management_town/party_build/function/MassWork.vue'
import OrganizationStructureWork from '../../../components/management_town/party_build/function/OrganizationStructureWork.vue'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 当前视图状态
const currentView = ref('main') // 'main' | 'organization' | 'discipline' | 'propaganda' | 'social' | 'united-front' | 'mass' | 'organization-structure'
const targetFunction = ref(null) // 目标功能，用于快速访问


// 工作模块标题映射
const workTitles = {
  'organization': '组织工作',
  'discipline': '纪检工作', 
  'propaganda': '宣传工作',
  'social': '社会工作',
  'united-front': '统战工作',
  'mass': '群团工作',
  'organization-structure': '编制工作'
}

// 导航到工作模块
const navigateToWork = (workType) => {
  currentView.value = workType
  targetFunction.value = null
  // 更新面包屑
  emit('update-breadcrumb', workTitles[workType])
}

// 快速访问功能
const quickAccess = (workType, functionType) => {
  currentView.value = workType
  targetFunction.value = functionType
  // 更新面包屑
  emit('update-breadcrumb', workTitles[workType])
}

// 获取当前工作组件
const getCurrentWorkComponent = () => {
  const components = {
    'organization': OrganizationWork,
    'discipline': DisciplineWork,
    'propaganda': PropagandaWork,
    'social': SocialWork,
    'united-front': UnitedFrontWork,
    'mass': MassWork,
    'organization-structure': OrganizationStructureWork
  }
  return components[currentView.value]
}


// 监听视图变化，更新面包屑
watch(currentView, (newView) => {
  if (newView === 'main') {
    emit('update-breadcrumb', null)
  } else {
    emit('update-breadcrumb', workTitles[newView])
  }
}, { immediate: true })
</script>

<style scoped>
.party-building-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 0; /* 改为0，因为外层已经有padding了 */
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #3b5998 0%, #2b4170 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  box-shadow: 0 2px 10px rgba(43, 65, 112, 0.15);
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

.header-actions {
  display: flex;
  align-items: center;
}

.btn-intro {
  background: rgba(255, 255, 255, 0.2);
  color: white;
  border: 1px solid rgba(255, 255, 255, 0.3);
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-intro:hover {
  background: rgba(255, 255, 255, 0.3);
}

/* 功能模块网格 */
.functions-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 20px;
  margin-bottom: 30px;
}

.function-card {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  border: 1px solid #e9ecef;
  overflow: hidden;
  cursor: pointer;
  transition: all 0.3s ease;
}

.function-card:hover {
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  transform: translateY(-2px);
}

.function-header {
  display: flex;
  align-items: center;
  padding: 16px 20px;
  border-bottom: 1px solid #e9ecef;
  background-color: #f8f9fa;
}

.function-icon {
  width: 40px;
  height: 40px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 12px;
  background: #3b5998;
  color: white;
}

.function-icon .icon {
  width: 20px;
  height: 20px;
}

.function-title {
  font-size: 18px;
  font-weight: 600;
  color: #343a40;
  flex: 1;
}

.nav-arrow {
  width: 24px;
  height: 24px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #6c757d;
  transition: transform 0.3s ease;
}

.function-card:hover .nav-arrow {
  transform: translateX(4px);
}

.arrow-icon {
  width: 16px;
  height: 16px;
}

.function-description {
  padding: 12px 20px;
  font-size: 14px;
  color: #6c757d;
}

/* 常用功能 */
.common-functions {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  border: 1px solid #e9ecef;
  padding: 20px;
}

.section-header {
  margin-bottom: 20px;
  position: relative;
  padding-left: 12px;
}

.section-header::before {
  content: "";
  position: absolute;
  left: 0;
  top: 50%;
  transform: translateY(-50%);
  width: 4px;
  height: 18px;
  background-color: #3b5998;
  border-radius: 2px;
}

.section-title {
  font-size: 18px;
  font-weight: 600;
  color: #343a40;
  margin: 0;
}

.common-functions-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(150px, 1fr));
  gap: 16px;
}

.common-function-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 16px;
  border-radius: 8px;
  background-color: #f8f9fa;
  cursor: pointer;
  transition: all 0.3s ease;
}

.common-function-item:hover {
  background-color: #e9ecef;
  transform: translateY(-2px);
}

.common-function-icon {
  width: 48px;
  height: 48px;
  border-radius: 50%;
  background: #3b5998;
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 12px;
}

.common-function-icon .icon {
  width: 24px;
  height: 24px;
}

.common-function-text {
  font-size: 14px;
  color: #495057;
  text-align: center;
}

/* 工作详情页面 */
.work-detail-page {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  border: 1px solid #e9ecef;
  overflow: hidden;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .party-building-page {
    padding: 15px;
  }
  
  .page-header {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .header-actions {
    margin-top: 16px;
  }
  
  .functions-grid {
    grid-template-columns: 1fr;
  }
  
  .common-functions-grid {
    grid-template-columns: repeat(3, 1fr);
  }
}

@media (max-width: 576px) {
  .common-functions-grid {
    grid-template-columns: 1fr 1fr;
  }
}

</style>