<template>
  <div class="supervisor-layout">
    <!-- Header -->
    <header class="header">
      <div class="logo-container">
        <img src="@/assets/logo.jpg" alt="Logo" class="logo" />
        <h1 class="site-title">党群服务中心</h1>
      </div>
      <div class="header-right">
        <div class="notification">
          <i class="notification-icon">🔔</i>
          <span class="notification-badge" v-if="unreadCount">{{ unreadCount }}</span>
        </div>
        <div class="user-info">
          <i class="user-icon">👤</i>
          <span>{{ userName }}</span>
          <div class="user-role">主管</div>
        </div>
      </div>
    </header>

    <!-- Breadcrumb -->
    <div class="breadcrumb">
      <i class="location-icon">📍</i>
      <span>当前位置：</span>
      <router-link to="/">首页</router-link>
      <span>></span>
      <router-link to="/party-service">党群服务中心</router-link>
      <template v-if="currentModule">
        <span>></span>
        <span class="current">{{ currentModule }}</span>
      </template>
    </div>

    <!-- Quick Stats -->
    <div class="quick-stats">
      <div class="stat-card">
        <h3>待审批</h3>
        <div class="stat-value">{{ stats.pendingApprovals }}</div>
      </div>
      <div class="stat-card">
        <h3>本月活动</h3>
        <div class="stat-value">{{ stats.monthlyActivities }}</div>
      </div>
      <div class="stat-card">
        <h3>党员总数</h3>
        <div class="stat-value">{{ stats.totalMembers }}</div>
      </div>
      <div class="stat-card">
        <h3>本月支出</h3>
        <div class="stat-value">¥{{ stats.monthlyExpense }}</div>
      </div>
    </div>

    <!-- Main Content -->
    <div class="main-content">
      <slot></slot>
    </div>

    <!-- Footer -->
    <footer class="footer">
      <p>© 2024 党群服务中心. All rights reserved.</p>
    </footer>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRoute } from 'vue-router'
import { MODULE_TYPES } from '../utils/constants'

// 用户名（实际应用中应从用户状态或API获取）
const userName = ref('李主任')

// 未读消息数量
const unreadCount = ref(5)

// 统计数据（实际应用中应从API获取）
const stats = ref({
  pendingApprovals: 12,
  monthlyActivities: 8,
  totalMembers: 156,
  monthlyExpense: '12,580'
})

// 获取当前模块名称
const route = useRoute()
const currentModule = computed(() => {
  const moduleMap = {
    [MODULE_TYPES.PARTY_MEMBER]: '党员管理',
    [MODULE_TYPES.ORGANIZATION]: '组织建设',
    [MODULE_TYPES.PROPAGANDA]: '宣传教育',
    [MODULE_TYPES.MASS_WORK]: '群众工作'
  }
  return moduleMap[route.name] || ''
})
</script>

<style scoped>
.supervisor-layout {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  background-color: #f5f5f5;
}

.header {
  background-color: #fff;
  padding: 1rem;
  display: flex;
  justify-content: space-between;
  align-items: center;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.logo-container {
  display: flex;
  align-items: center;
  gap: 1rem;
}

.logo {
  width: 40px;
  height: 40px;
  border-radius: 50%;
}

.site-title {
  font-size: 1.5rem;
  font-weight: bold;
  color: #1e40af;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 1.5rem;
}

.notification {
  position: relative;
  cursor: pointer;
}

.notification-badge {
  position: absolute;
  top: -8px;
  right: -8px;
  background-color: #ef4444;
  color: white;
  font-size: 0.75rem;
  padding: 0.125rem 0.375rem;
  border-radius: 9999px;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 0.5rem;
  font-size: 0.875rem;
  color: #4b5563;
}

.user-role {
  background-color: #1e40af;
  color: white;
  padding: 0.25rem 0.5rem;
  border-radius: 9999px;
  font-size: 0.75rem;
}

.breadcrumb {
  padding: 0.75rem 1rem;
  background-color: #fff;
  margin: 1rem;
  border-radius: 0.375rem;
  display: flex;
  align-items: center;
  gap: 0.5rem;
  font-size: 0.875rem;
  color: #4b5563;
}

.breadcrumb a {
  color: #2563eb;
  text-decoration: none;
}

.breadcrumb a:hover {
  text-decoration: underline;
}

.breadcrumb .current {
  color: #4b5563;
  font-weight: 500;
}

.quick-stats {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 1rem;
  margin: 1rem;
}

.stat-card {
  background-color: #fff;
  padding: 1rem;
  border-radius: 0.375rem;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}

.stat-card h3 {
  font-size: 0.875rem;
  color: #6b7280;
  margin-bottom: 0.5rem;
}

.stat-value {
  font-size: 1.5rem;
  font-weight: bold;
  color: #1e40af;
}

.main-content {
  flex: 1;
  padding: 1rem;
  margin: 0 1rem;
  background-color: #fff;
  border-radius: 0.375rem;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}

.footer {
  text-align: center;
  padding: 1rem;
  background-color: #fff;
  color: #6b7280;
  font-size: 0.875rem;
  margin-top: 2rem;
}
</style> 