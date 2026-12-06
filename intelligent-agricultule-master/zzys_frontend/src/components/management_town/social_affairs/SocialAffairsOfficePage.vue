<template>
  <div class="social-affairs">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h2 class="page-title">社会事务办</h2>
        <p class="page-subtitle">社会事务办公室职能清单</p>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <div class="content-grid">
      <!-- 特困供养 -->
      <div class="function-card">
        <div class="function-header">
          <Heart class="function-icon" />
          <h3>特困供养</h3>
        </div>
        <div class="function-content">
          <p>特困人员认定和供养管理</p>
          <ul class="function-list">
            <li>特困人员认定</li>
            <li>供养标准管理</li>
            <li>生活照料服务</li>
            <li>医疗康复服务</li>
          </ul>
        </div>
      </div>

      <!-- 养老服务 -->
      <div class="function-card">
        <div class="function-header">
          <Users class="function-icon" />
          <h3>养老服务</h3>
        </div>
        <div class="function-content">
          <p>养老机构管理和居家养老服务</p>
          <ul class="function-list">
            <li>养老机构管理</li>
            <li>居家养老服务</li>
            <li>老年人补贴发放</li>
            <li>养老设施建设</li>
          </ul>
        </div>
      </div>

      <!-- 社会救助 -->
      <div class="function-card">
        <div class="function-header">
          <Helping class="function-icon" />
          <h3>社会救助</h3>
        </div>
        <div class="function-content">
          <p>困难群众基本生活保障</p>
          <ul class="function-list">
            <li>低保救助</li>
            <li>临时救助</li>
            <li>医疗救助</li>
            <li>教育救助</li>
          </ul>
        </div>
      </div>

      <!-- 残疾人服务 -->
      <div class="function-card">
        <div class="function-header">
          <Wheelchair class="function-icon" />
          <h3>残疾人服务</h3>
        </div>
        <div class="function-content">
          <p>残疾人关爱与服务保障</p>
          <ul class="function-list">
            <li>残疾人证办理</li>
            <li>补贴发放</li>
            <li>康复服务</li>
            <li>就业帮扶</li>
          </ul>
        </div>
      </div>

      <!-- 儿童关爱 -->
      <div class="function-card">
        <div class="function-header">
          <Baby class="function-icon" />
          <h3>儿童关爱</h3>
        </div>
        <div class="function-content">
          <p>困境儿童保护与关爱服务</p>
          <ul class="function-list">
            <li>困境儿童认定</li>
            <li>基本生活保障</li>
            <li>教育资助</li>
            <li>关爱服务</li>
          </ul>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { Heart, Users, Helping, Wheelchair, Baby } from 'lucide-vue-next'
</script>

<style scoped>
.social-affairs {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 20px;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #2ecc71 0%, #27ae60 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(46, 204, 113, 0.15);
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

/* 功能卡片网格 */
.content-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.function-card {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  border: 1px solid #e9ecef;
  overflow: hidden;
  transition: all 0.3s ease;
}

.function-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 4px 12px rgba(46, 204, 113, 0.15);
}

.function-header {
  background: linear-gradient(135deg, #2ecc71 0%, #27ae60 100%);
  color: white;
  padding: 20px;
  display: flex;
  align-items: center;
  gap: 12px;
}

.function-icon {
  width: 24px;
  height: 24px;
}

.function-header h3 {
  margin: 0;
  font-size: 18px;
  font-weight: 600;
}

.function-content {
  padding: 16px;
}

.function-content p {
  margin: 0 0 12px 0;
  color: #6c757d;
  font-size: 14px;
}

.function-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.function-list li {
  padding: 8px 0;
  color: #495057;
  font-size: 14px;
  border-bottom: 1px solid #e9ecef;
  display: flex;
  align-items: center;
}

.function-list li:last-child {
  border-bottom: none;
}

.function-list li::before {
  content: "•";
  color: #2ecc71;
  margin-right: 8px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .social-affairs {
    padding: 15px;
  }
  
  .content-grid {
    grid-template-columns: 1fr;
  }
}
</style> 