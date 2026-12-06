<template>
  <div class="party-service-center p-6">
    <h2 class="text-2xl font-bold mb-6">党群服务中心</h2>
    
    <!-- 服务卡片网格 -->
    <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6 mb-8">
      <!-- 党员管理 -->
      <router-link to="/party-service/party-member" class="service-card">
        <div class="icon-wrapper bg-red-100">
          <Users class="w-8 h-8 text-red-600" />
        </div>
        <h3 class="text-lg font-semibold mt-4">党员管理</h3>
        <p class="text-gray-600 mt-2">党员信息管理、组织关系转接、党费缴纳</p>
      </router-link>

      <!-- 组织建设 -->
      <router-link to="/party-service/organization" class="service-card">
        <div class="icon-wrapper bg-blue-100">
          <Building2 class="w-8 h-8 text-blue-600" />
        </div>
        <h3 class="text-lg font-semibold mt-4">组织建设</h3>
        <p class="text-gray-600 mt-2">基层组织建设、阵地建设、制度建设</p>
      </router-link>

      <!-- 宣传教育 -->
      <router-link to="/party-service/propaganda" class="service-card">
        <div class="icon-wrapper bg-green-100">
          <BookOpen class="w-8 h-8 text-green-600" />
        </div>
        <h3 class="text-lg font-semibold mt-4">宣传教育</h3>
        <p class="text-gray-600 mt-2">理论学习、政策宣传、思想引导</p>
      </router-link>

      <!-- 群众工作 -->
      <router-link to="/party-service/mass-work" class="service-card">
        <div class="icon-wrapper bg-purple-100">
          <Users2 class="w-8 h-8 text-purple-600" />
        </div>
        <h3 class="text-lg font-semibold mt-4">群众工作</h3>
        <p class="text-gray-600 mt-2">活动管理、意见反馈、服务指南</p>
      </router-link>

      <!-- 工作统计 -->
      <div class="service-card" @click="showComingSoon">
        <div class="icon-wrapper bg-yellow-100">
          <BarChart3 class="w-8 h-8 text-yellow-600" />
        </div>
        <h3 class="text-lg font-semibold mt-4">工作统计</h3>
        <p class="text-gray-600 mt-2">数据分析、工作报表、绩效评估</p>
      </div>

      <!-- 系统设置 -->
      <div class="service-card" @click="showComingSoon">
        <div class="icon-wrapper bg-gray-100">
          <Settings class="w-8 h-8 text-gray-600" />
        </div>
        <h3 class="text-lg font-semibold mt-4">系统设置</h3>
        <p class="text-gray-600 mt-2">权限管理、参数配置、系统维护</p>
      </div>
    </div>

    <!-- 工作动态 -->
    <div class="bg-white rounded-lg shadow-md p-6 mb-8">
      <div class="flex justify-between items-center mb-4">
        <h3 class="text-lg font-semibold">工作动态</h3>
        <button class="text-blue-600 hover:text-blue-800" @click="viewAllUpdates">
          查看全部
        </button>
      </div>
      <div class="space-y-4">
        <div v-for="update in recentUpdates" :key="update.id" class="flex items-start space-x-4">
          <div class="flex-shrink-0">
            <div class="w-8 h-8 rounded-full flex items-center justify-center" :class="getUpdateTypeClass(update.type)">
              <component :is="getUpdateTypeIcon(update.type)" class="w-4 h-4" />
            </div>
          </div>
          <div class="flex-grow">
            <h4 class="text-sm font-medium">{{ update.title }}</h4>
            <p class="text-sm text-gray-500">{{ update.description }}</p>
            <span class="text-xs text-gray-400">{{ formatDate(update.date) }}</span>
          </div>
        </div>
      </div>
    </div>

    <!-- 快速入口 -->
    <div class="bg-white rounded-lg shadow-md p-6">
      <h3 class="text-lg font-semibold mb-4">快速入口</h3>
      <div class="grid grid-cols-2 md:grid-cols-4 gap-4">
        <router-link 
          v-for="shortcut in shortcuts" 
          :key="shortcut.id"
          :to="`/party-service/${shortcut.route}`"
          class="shortcut-btn"
        >
          <component :is="shortcut.icon" class="w-6 h-6 mb-2" />
          {{ shortcut.name }}
        </router-link>
      </div>
    </div>

    <!-- 路由出口 -->
    <router-view v-if="$route.path !== '/party-service'" class="mt-8"></router-view>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { 
  Users, 
  Building2, 
  BookOpen, 
  Users2, 
  BarChart3, 
  Settings,
  FileText,
  Calendar,
  MessageSquare,
  Bell
} from 'lucide-vue-next'

const recentUpdates = ref([
  {
    id: 1,
    type: 'activity',
    title: '党员大会召开',
    description: '2024年第一季度党员大会顺利召开，总结工作成果',
    date: '2024-03-15'
  },
  {
    id: 2,
    type: 'notice',
    title: '党费缴纳通知',
    description: '请各支部及时完成3月份党费的收缴工作',
    date: '2024-03-14'
  },
  {
    id: 3,
    type: 'feedback',
    title: '群众意见处理',
    description: '关于社区环境整治的建议已完成处理',
    date: '2024-03-13'
  }
])

const shortcuts = [
  { id: 1, name: '党费缴纳', icon: FileText, route: 'party-member' },
  { id: 2, name: '活动日历', icon: Calendar, route: 'mass-work' },
  { id: 3, name: '建议反馈', icon: MessageSquare, route: 'mass-work' },
  { id: 4, name: '通知公告', icon: Bell, route: 'propaganda' }
]

const getUpdateTypeClass = (type) => {
  const classes = {
    activity: 'bg-green-100 text-green-600',
    notice: 'bg-blue-100 text-blue-600',
    feedback: 'bg-yellow-100 text-yellow-600'
  }
  return classes[type] || 'bg-gray-100 text-gray-600'
}

const getUpdateTypeIcon = (type) => {
  const icons = {
    activity: Calendar,
    notice: Bell,
    feedback: MessageSquare
  }
  return icons[type] || FileText
}

const formatDate = (date) => {
  return new Date(date).toLocaleDateString('zh-CN')
}

const viewAllUpdates = () => {
  console.log('查看所有工作动态')
}

const showComingSoon = () => {
  alert('该功能正在开发中，敬请期待！')
}
</script>

<style scoped>
.service-card {
  @apply bg-white rounded-lg p-6 shadow-md cursor-pointer transition-all hover:shadow-lg;
}

.icon-wrapper {
  @apply w-16 h-16 rounded-full flex items-center justify-center;
}

.shortcut-btn {
  @apply flex flex-col items-center justify-center p-4 rounded-lg border border-gray-200 hover:border-blue-500 hover:text-blue-600 transition-colors;
}
</style> 