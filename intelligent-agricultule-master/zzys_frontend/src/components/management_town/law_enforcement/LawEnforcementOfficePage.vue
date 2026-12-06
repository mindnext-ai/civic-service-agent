<template>
  <div class="law-enforcement-page">
    <div class="page-header">
      <h2>行政执法办</h2>
      <p>负责镇行政执法、法制审核等工作</p>
    </div>

    <div class="section-grid">
      <!-- 行政执法 -->
      <div class="section-card" @click="navigateToWork('enforcement')">
        <div class="card-header">
          <Scale class="card-icon" />
          <h3>行政执法</h3>
        </div>
        <div class="card-content">
          <ul>
            <li>工作要求及程序</li>
            <li>执法文书文本资料</li>
            <li>执法数据管理</li>
            <li>联合执法调度</li>
          </ul>
        </div>
      </div>

      <!-- 法制审核 -->
      <div class="section-card" @click="navigateToWork('legal-review')">
        <div class="card-header">
          <FileCheck class="card-icon" />
          <h3>法制审核</h3>
        </div>
        <div class="card-content">
          <ul>
            <li>审核流程</li>
            <li>审核标准</li>
            <li>文书管理</li>
          </ul>
        </div>
      </div>

      <!-- 行政检查 -->
      <div class="section-card" @click="navigateToWork('inspection')">
        <div class="card-header">
          <ClipboardCheck class="card-icon" />
          <h3>行政检查</h3>
        </div>
        <div class="card-content">
          <ul>
            <li>检查计划制定</li>
            <li>检查记录管理</li>
            <li>检查结果跟踪</li>
          </ul>
        </div>
      </div>

      <!-- 执法培训 -->
      <div class="section-card" @click="navigateToWork('training')">
        <div class="card-header">
          <GraduationCap class="card-icon" />
          <h3>执法培训</h3>
        </div>
        <div class="card-content">
          <ul>
            <li>培训计划</li>
            <li>法规学习</li>
            <li>考核管理</li>
          </ul>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { Scale, FileCheck, ClipboardCheck, GraduationCap } from 'lucide-vue-next'
import { useRouter } from 'vue-router'
import { defineEmits } from 'vue'

const router = useRouter()
const emit = defineEmits(['update-breadcrumb'])

const navigateToWork = (type) => {
  const routes = {
    'enforcement': '/law-enforcement/enforcement',
    'legal-review': '/law-enforcement/legal-review',
    'inspection': '/law-enforcement/inspection',
    'training': '/law-enforcement/training'
  }
  
  const titles = {
    'enforcement': '行政执法',
    'legal-review': '法制审核',
    'inspection': '行政检查',
    'training': '执法培训'
  }

  emit('update-breadcrumb', titles[type])
  router.push(routes[type])
}
</script>

<style scoped>
.law-enforcement-page {
  padding: 20px;
}

.page-header {
  background: linear-gradient(135deg, #74b9ff 0%, #0984e3 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(9, 132, 227, 0.15);
}

.page-header h2 {
  margin: 0;
  font-size: 24px;
  font-weight: 600;
}

.page-header p {
  margin: 8px 0 0;
  opacity: 0.8;
  font-size: 14px;
}

.section-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 20px;
}

.section-card {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  transition: transform 0.2s, box-shadow 0.2s;
  cursor: pointer;
}

.section-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.card-header {
  display: flex;
  align-items: center;
  margin-bottom: 16px;
}

.card-icon {
  width: 24px;
  height: 24px;
  margin-right: 12px;
  color: #0984e3;
}

.card-header h3 {
  margin: 0;
  font-size: 18px;
  color: #0984e3;
}

.card-content ul {
  list-style: none;
  padding: 0;
  margin: 0;
}

.card-content li {
  padding: 8px 0;
  color: #64748B;
  font-size: 14px;
  border-bottom: 1px solid #E2E8F0;
}

.card-content li:last-child {
  border-bottom: none;
}

.card-content li:hover {
  color: #0984e3;
}
</style> 