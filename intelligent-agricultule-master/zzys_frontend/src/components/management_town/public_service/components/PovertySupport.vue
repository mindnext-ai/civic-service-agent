<template>
  <div class="poverty-support">
    <div class="breadcrumb">
      <router-link to="/management_town/public_service">公共服务</router-link>
      <span class="separator">/</span>
      <span>特困供养</span>
    </div>

    <div class="module-grid">
      <div 
        v-for="module in modules" 
        :key="module.key"
        class="module-card"
        @click="navigateToModule(module.key)"
      >
        <component :is="module.icon" class="module-icon" />
        <div class="module-info">
          <h3>{{ module.label }}</h3>
          <p>{{ module.description }}</p>
        </div>
      </div>
    </div>

    <div class="content-area">
      <component :is="currentComponent" v-if="currentComponent" />
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import {
  UserCheck,
  Wallet,
  FirstAid,
  Home,
  Users,
  BarChart
} from 'lucide-vue-next'

// 导入子组件
import ObjectIdentification from './poverty/ObjectIdentification.vue'
import SupportManagement from './poverty/SupportManagement.vue'
import MedicalAssistance from './poverty/MedicalAssistance.vue'
import HousingSupport from './poverty/HousingSupport.vue'
import LifeCare from './poverty/LifeCare.vue'
import StatisticalAnalysis from './poverty/StatisticalAnalysis.vue'

const route = useRoute()
const router = useRouter()

// 模块配置
const modules = [
  {
    key: 'identification',
    label: '对象认定',
    description: '特困人员认定申请、资格审核、对象查询',
    icon: UserCheck,
    component: ObjectIdentification
  },
  {
    key: 'support',
    label: '供养管理',
    description: '供养标准设置、资金发放、发放记录',
    icon: Wallet,
    component: SupportManagement
  },
  {
    key: 'medical',
    label: '医疗救助',
    description: '医疗救助申请、救助审核、救助记录',
    icon: FirstAid,
    component: MedicalAssistance
  },
  {
    key: 'housing',
    label: '住房保障',
    description: '住房评估、维修申请、住房档案',
    icon: Home,
    component: HousingSupport
  },
  {
    key: 'care',
    label: '生活照料',
    description: '照料需求、照料人员、照料记录',
    icon: Users,
    component: LifeCare
  },
  {
    key: 'statistics',
    label: '统计分析',
    description: '数据概览、趋势分析、分布统计',
    icon: BarChart,
    component: StatisticalAnalysis
  }
]

// 当前显示的组件
const currentComponent = computed(() => {
  const moduleKey = route.query.module
  const module = modules.find(m => m.key === moduleKey)
  return module ? module.component : null
})

// 导航到模块
const navigateToModule = (moduleKey) => {
  router.push({
    query: { module: moduleKey }
  })
}
</script>

<style scoped>
.poverty-support {
  padding: 20px;
}

/* 面包屑导航样式 */
.breadcrumb {
  margin-bottom: 20px;
  font-size: 14px;
  color: #4a5568;
}

.breadcrumb a {
  color: #27ae60;
  text-decoration: none;
}

.breadcrumb a:hover {
  text-decoration: underline;
}

.breadcrumb .separator {
  margin: 0 8px;
  color: #a0aec0;
}

/* 模块网格样式 */
.module-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
  margin-bottom: 30px;
}

.module-card {
  background: white;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  align-items: center;
  gap: 16px;
  cursor: pointer;
  transition: all 0.3s;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}

.module-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

.module-icon {
  width: 40px;
  height: 40px;
  color: #27ae60;
}

.module-info {
  flex: 1;
}

.module-info h3 {
  margin: 0 0 8px 0;
  font-size: 18px;
  color: #2c3e50;
}

.module-info p {
  margin: 0;
  font-size: 14px;
  color: #718096;
}

/* 内容区域样式 */
.content-area {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}
</style> 