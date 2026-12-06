<template>
  <div class="department-overview">
    <div class="page-header">
      <h1>部门总览</h1>
      <p>镇级管理部门信息概览</p>
    </div>

    <div class="departments-grid">
      <!-- 便民服务中心 -->
      <div class="department-card">
        <div class="card-header" style="background: #0984e3">
          <Building2 class="header-icon" />
          <h2>便民服务中心</h2>
        </div>
        <div class="card-content">
          <p>提供各类便民服务，包括低保、残疾人服务、养老服务等</p>
          <div class="card-actions">
            <router-link to="/public-service" class="btn-primary">进入部门</router-link>
            <router-link to="/department-intro/public-service" class="btn-secondary">部门介绍</router-link>
          </div>
        </div>
      </div>

      <!-- 党群服务中心 -->
      <div class="department-card">
        <div class="card-header" style="background: #e74c3c">
          <Users class="header-icon" />
          <h2>党群服务中心</h2>
        </div>
        <div class="card-content">
          <p>负责党建工作、党员教育和志愿服务等工作</p>
          <div class="card-actions">
            <router-link to="/party-service" class="btn-primary">进入部门</router-link>
            <router-link to="/department-intro/party-service" class="btn-secondary">部门介绍</router-link>
          </div>
        </div>
      </div>

      <!-- 退役军人服务站 -->
      <div class="department-card">
        <div class="card-header" style="background: #27ae60">
          <Shield class="header-icon" />
          <h2>退役军人服务站</h2>
        </div>
        <div class="card-content">
          <p>为退役军人提供各类服务和保障</p>
          <div class="card-actions">
            <router-link to="/veteran-service" class="btn-primary">进入部门</router-link>
            <router-link to="/department-intro/veteran-service" class="btn-secondary">部门介绍</router-link>
          </div>
        </div>
      </div>

      <!-- 社会事务办公室 -->
      <div class="department-card">
        <div class="card-header" style="background: #f39c12">
          <Building class="header-icon" />
          <h2>社会事务办公室</h2>
        </div>
        <div class="card-content">
          <p>负责社会综合治理、应急管理、文化旅游等工作</p>
          <div class="card-actions">
            <router-link to="/social-affairs" class="btn-primary">进入部门</router-link>
            <router-link to="/department-intro/social-affairs" class="btn-secondary">部门介绍</router-link>
          </div>
        </div>
      </div>

      <!-- 行政执法办公室 -->
      <div class="department-card">
        <div class="card-header" style="background: #8e44ad">
          <Scale class="header-icon" />
          <h2>行政执法办公室</h2>
        </div>
        <div class="card-content">
          <p>负责行政执法、法律审查、行政检查等工作</p>
          <div class="card-actions">
            <router-link to="/law-enforcement" class="btn-primary">进入部门</router-link>
            <router-link to="/department-intro/law-enforcement" class="btn-secondary">部门介绍</router-link>
          </div>
        </div>
      </div>

      <!-- 经济发展办公室 -->
      <div class="department-card">
        <div class="card-header" style="background: #2980b9">
          <TrendingUp class="header-icon" />
          <h2>经济发展办公室</h2>
        </div>
        <div class="card-content">
          <p>负责经济发展规划、项目管理、招商引资等工作</p>
          <div class="card-actions">
            <router-link to="/economic-development" class="btn-primary">进入部门</router-link>
            <router-link to="/department-intro/economic-development" class="btn-secondary">部门介绍</router-link>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { Building2, Users, Shield, Building, Scale, TrendingUp } from 'lucide-vue-next'
</script>

<style scoped>
.department-overview {
  /* 适配NavigationBar的content-area布局 */
  width: 100%;
  min-height: calc(100vh - 60px); /* 减去顶部导航栏高度 */
}

.page-header {
  background: linear-gradient(135deg, #1565C0 0%, #0D47A1 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(21, 101, 192, 0.15);
  text-align: center;
}

.page-header h1 {
  font-size: 28px;
  font-weight: 600;
  margin: 0 0 8px 0;
  color: white;
}

.page-header p {
  color: rgba(255, 255, 255, 0.9);
  font-size: 16px;
  margin: 0;
  line-height: 1.5;
}

.departments-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 24px;
  padding: 0;
}

.department-card {
  background: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s ease;
}

.department-card:hover {
  transform: translateY(-4px);
}

.card-header {
  padding: 20px;
  color: white;
  display: flex;
  align-items: center;
  gap: 12px;
}

.header-icon {
  width: 24px;
  height: 24px;
}

.card-header h2 {
  margin: 0;
  font-size: 20px;
}

.card-content {
  padding: 20px;
}

.card-content p {
  color: #636e72;
  margin: 0 0 20px 0;
  line-height: 1.5;
}

.card-actions {
  display: flex;
  gap: 12px;
}

.btn-primary,
.btn-secondary {
  padding: 8px 16px;
  border-radius: 6px;
  text-decoration: none;
  font-weight: 500;
  transition: all 0.3s ease;
}

.btn-primary {
  background: #0984e3;
  color: white;
}

.btn-primary:hover {
  background: #0878d3;
}

.btn-secondary {
  background: white;
  color: #0984e3;
  border: 1px solid #0984e3;
}

.btn-secondary:hover {
  background: #f0f7ff;
}
</style> 