<template>
  <div class="party-member">
    <!-- 功能导航 -->
    <div class="function-nav">
      <div v-for="item in functionItems" 
           :key="item.key"
           :class="['nav-item', { active: activeFunction === item.key }]"
           @click="setActiveFunction(item.key)">
        <component :is="item.icon" class="nav-icon" />
        <span class="nav-text">{{ item.title }}</span>
      </div>
    </div>

    <!-- 功能内容 -->
    <div class="function-content">
      <!-- 党员信息管理 -->
      <MemberInfo v-if="activeFunction === 'info'" />

      <!-- 组织关系转接 -->
      <MemberTransfer v-if="activeFunction === 'transfer'" />

      <!-- 党费缴纳 -->
      <MemberDues v-if="activeFunction === 'dues'" />

      <!-- 党员状态跟踪 -->
      <MemberStatus v-if="activeFunction === 'status'" />
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { Users, ArrowLeftRight, Wallet, Activity } from 'lucide-vue-next'
import MemberInfo from './MemberInfo.vue'
import MemberTransfer from './MemberTransfer.vue'
import MemberDues from './MemberDues.vue'
import MemberStatus from './MemberStatus.vue'

// 功能项列表
const functionItems = [
  {
    key: 'info',
    title: '党员信息管理',
    icon: Users
  },
  {
    key: 'transfer',
    title: '组织关系转接',
    icon: ArrowLeftRight
  },
  {
    key: 'dues',
    title: '党费缴纳',
    icon: Wallet
  },
  {
    key: 'status',
    title: '党员状态跟踪',
    icon: Activity
  }
]

// 当前激活的功能
const activeFunction = ref('info')

// 设置当前功能
const setActiveFunction = (key) => {
  activeFunction.value = key
}
</script>

<style scoped>
.party-member {
  display: flex;
  gap: 1.5rem;
  height: 100%;
}

.function-nav {
  width: 200px;
  background-color: #fff;
  border-radius: 0.375rem;
  padding: 1rem;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}

.nav-item {
  display: flex;
  align-items: center;
  gap: 0.75rem;
  padding: 0.75rem;
  border-radius: 0.375rem;
  cursor: pointer;
  transition: all 0.2s;
  color: #4b5563;
}

.nav-item:hover {
  background-color: #f3f4f6;
}

.nav-item.active {
  background-color: #1e40af;
  color: white;
}

.nav-icon {
  width: 1.25rem;
  height: 1.25rem;
}

.nav-text {
  font-size: 0.875rem;
  font-weight: 500;
}

.function-content {
  flex: 1;
  background-color: #fff;
  border-radius: 0.375rem;
  padding: 1.5rem;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}
</style> 