<template>
  <div class="farmer-life-services-page">
    <!-- 页面头部 -->
    <div class="page-header">
      <h2>农民生活服务</h2>
      <p>医保社保一站式办理、普惠金融服务、教育培训平台</p>
    </div>

    <!-- 服务概览卡片 -->
    <div class="service-overview">
      <el-row :gutter="20">
        <el-col :span="6">
          <div class="service-card medical-insurance">
            <div class="card-icon">
              <el-icon size="40"><Medicine /></el-icon>
            </div>
            <div class="card-content">
              <h3>医保服务</h3>
              <p>参保登记、缴费、报销一站式办理</p>
              <el-button type="primary" @click="activeTab = 'medical-insurance'">立即办理</el-button>
            </div>
          </div>
        </el-col>
        <el-col :span="6">
          <div class="service-card social-security">
            <div class="card-icon">
              <el-icon size="40"><User /></el-icon>
            </div>
            <div class="card-content">
              <h3>社保服务</h3>
              <p>养老保险、失业保险等社保服务</p>
              <el-button type="primary" @click="activeTab = 'social-security'">立即办理</el-button>
            </div>
          </div>
        </el-col>
        <el-col :span="6">
          <div class="service-card inclusive-finance">
            <div class="card-icon">
              <el-icon size="40"><Money /></el-icon>
            </div>
            <div class="card-content">
              <h3>普惠金融</h3>
              <p>小额贷款、农业保险、创业扶持</p>
              <el-button type="primary" @click="activeTab = 'inclusive-finance'">立即申请</el-button>
            </div>
          </div>
        </el-col>
        <el-col :span="6">
          <div class="service-card education-training">
            <div class="card-icon">
              <el-icon size="40"><Reading /></el-icon>
            </div>
            <div class="card-content">
              <h3>教育培训</h3>
              <p>农业技术、职业技能、创业培训</p>
              <el-button type="primary" @click="activeTab = 'education-training'">立即报名</el-button>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>

    <!-- 功能导航 -->
    <div class="function-nav">
      <el-tabs v-model="activeTab" @tab-click="handleTabClick">
        <el-tab-pane label="医保服务" name="medical-insurance">
          <MedicalInsuranceServices />
        </el-tab-pane>
        <el-tab-pane label="社保服务" name="social-security">
          <SocialSecurityServices />
        </el-tab-pane>
        <el-tab-pane label="普惠金融" name="inclusive-finance">
          <InclusiveFinanceServices />
        </el-tab-pane>
        <el-tab-pane label="教育培训" name="education-training">
          <EducationTrainingServices />
        </el-tab-pane>
        <el-tab-pane label="我的申请" name="my-applications">
          <MyApplications />
        </el-tab-pane>
      </el-tabs>
    </div>
  </div>
</template>

<script>
import { ref } from 'vue'
import { Medicine, User, Money, Reading } from '@element-plus/icons-vue'
import MedicalInsuranceServices from './components/MedicalInsuranceServices.vue'
import SocialSecurityServices from './components/SocialSecurityServices.vue'
import InclusiveFinanceServices from './components/InclusiveFinanceServices.vue'
import EducationTrainingServices from './components/EducationTrainingServices.vue'
import MyApplications from './components/MyApplications.vue'

export default {
  name: 'FarmerLifeServicesPage',
  components: {
    Medicine,
    User,
    Money,
    Reading,
    MedicalInsuranceServices,
    SocialSecurityServices,
    InclusiveFinanceServices,
    EducationTrainingServices,
    MyApplications
  },
  setup() {
    const activeTab = ref('medical-insurance')

    const handleTabClick = (tab) => {
      console.log('切换到标签页:', tab.props.name)
    }

    return {
      activeTab,
      handleTabClick
    }
  }
}
</script>

<style scoped>
.farmer-life-services-page {
  padding: 20px;
  background-color: #f5f5f5;
  min-height: 100vh;
}

.page-header {
  background: linear-gradient(135deg, #4CAF50 0%, #45a049 100%);
  color: white;
  padding: 30px;
  border-radius: 10px;
  margin-bottom: 20px;
  text-align: center;
}

.page-header h2 {
  margin: 0 0 10px 0;
  font-size: 28px;
  font-weight: 600;
}

.page-header p {
  margin: 0;
  font-size: 16px;
  opacity: 0.9;
}

.service-overview {
  margin-bottom: 20px;
}

.service-card {
  background: white;
  border-radius: 10px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s ease, box-shadow 0.3s ease;
  height: 200px;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
}

.service-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.15);
}

.card-icon {
  text-align: center;
  margin-bottom: 15px;
}

.medical-insurance .card-icon {
  color: #2196F3;
}

.social-security .card-icon {
  color: #FF9800;
}

.inclusive-finance .card-icon {
  color: #4CAF50;
}

.education-training .card-icon {
  color: #9C27B0;
}

.card-content h3 {
  margin: 0 0 10px 0;
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

.card-content p {
  margin: 0 0 15px 0;
  font-size: 14px;
  color: #666;
  line-height: 1.4;
}

.function-nav {
  background: white;
  border-radius: 10px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

:deep(.el-tabs__header) {
  margin: 0;
  background-color: #f8f9fa;
  border-bottom: 1px solid #e9ecef;
}

:deep(.el-tabs__nav-wrap) {
  padding: 0 20px;
}

:deep(.el-tabs__item) {
  font-size: 16px;
  font-weight: 500;
  padding: 0 20px;
  height: 50px;
  line-height: 50px;
}

:deep(.el-tabs__item.is-active) {
  color: #4CAF50;
  font-weight: 600;
}

:deep(.el-tabs__content) {
  padding: 20px;
}
</style>
