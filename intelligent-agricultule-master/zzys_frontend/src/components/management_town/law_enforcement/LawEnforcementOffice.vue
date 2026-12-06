<template>
  <div class="law-enforcement-office">
    <div class="page-header">
      <h1>综合执法办公室</h1>
      <p>负责行政执法、法律审查、行政检查等工作</p>
    </div>

    <div class="service-grid">
      <div class="service-card">
        <div class="service-icon">
          <Scale class="icon" />
        </div>
        <h3>行政执法</h3>
        <p>负责各类行政执法案件的调查处理</p>
        <router-link to="/law-enforcement/administration" class="service-btn">
          进入管理
        </router-link>
      </div>

      <div class="service-card">
        <div class="service-icon">
          <FileCheck class="icon" />
        </div>
        <h3>法律审查</h3>
        <p>负责规范性文件、重大决策的法律审查</p>
        <router-link to="/law-enforcement/review" class="service-btn">
          进入管理
        </router-link>
      </div>

      <div class="service-card">
        <div class="service-icon">
          <Search class="icon" />
        </div>
        <h3>行政检查</h3>
        <p>负责各类行政检查、监督执法工作</p>
        <router-link to="/law-enforcement/inspection" class="service-btn">
          进入管理
        </router-link>
      </div>

      <div class="service-card">
        <div class="service-icon">
          <Gavel class="icon" />
        </div>
        <h3>案件处理</h3>
        <p>负责违法案件的立案、调查、处罚等工作</p>
        <router-link to="/law-enforcement/cases" class="service-btn">
          进入管理
        </router-link>
      </div>

      <div class="service-card">
        <div class="service-icon">
          <Users class="icon" />
        </div>
        <h3>执法队伍</h3>
        <p>负责执法队伍建设、培训、考核等工作</p>
        <router-link to="/law-enforcement/team" class="service-btn">
          进入管理
        </router-link>
      </div>

      <div class="service-card">
        <div class="service-icon">
          <BookOpen class="icon" />
        </div>
        <h3>普法宣传</h3>
        <p>负责法律法规宣传、普法教育工作</p>
        <router-link to="/law-enforcement/propaganda" class="service-btn">
          进入管理
        </router-link>
      </div>
    </div>
  </div>
</template>

<script setup>
import { Scale, FileCheck, Search, Gavel, Users, BookOpen } from 'lucide-vue-next'
</script>

<style scoped>
.law-enforcement-office {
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

.service-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 24px;
  margin-top: 0;
}

.service-card {
  background: white;
  border-radius: 12px;
  padding: 30px;
  text-align: center;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s ease, box-shadow 0.3s ease;
}

.service-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 25px rgba(0, 0, 0, 0.15);
}

.service-icon {
  width: 80px;
  height: 80px;
  background: linear-gradient(135deg, #8e44ad 0%, #9b59b6 100%);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 20px;
}

.service-icon .icon {
  width: 40px;
  height: 40px;
  color: white;
}

.service-card h3 {
  color: #2c3e50;
  margin-bottom: 15px;
  font-size: 1.3rem;
}

.service-card p {
  color: #7f8c8d;
  margin-bottom: 25px;
  line-height: 1.6;
}

.service-btn {
  display: inline-block;
  background: linear-gradient(135deg, #8e44ad 0%, #9b59b6 100%);
  color: white;
  padding: 12px 30px;
  border-radius: 25px;
  text-decoration: none;
  font-weight: 500;
  transition: all 0.3s ease;
}

.service-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 5px 15px rgba(142, 68, 173, 0.4);
}
</style>
