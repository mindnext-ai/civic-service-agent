<template>
  <div class="veteran-service-center">
    <div class="page-header">
      <h1>退役军人服务站</h1>
      <p>为退役军人提供各类服务和保障</p>
    </div>

    <div class="service-grid">
      <div class="service-card">
        <div class="service-icon">
          <Shield class="icon" />
        </div>
        <h3>优抚服务</h3>
        <p>提供优抚金申请、发放等服务</p>
        <router-link to="/veteran-service/preferential" class="service-btn">
          进入服务
        </router-link>
      </div>

      <div class="service-card">
        <div class="service-icon">
          <Briefcase class="icon" />
        </div>
        <h3>就业创业</h3>
        <p>提供就业信息、创业指导等服务</p>
        <router-link to="/veteran-service/employment" class="service-btn">
          进入服务
        </router-link>
      </div>

      <div class="service-card">
        <div class="service-icon">
          <GraduationCap class="icon" />
        </div>
        <h3>教育培训</h3>
        <p>提供技能培训、学历提升等服务</p>
        <router-link to="/veteran-service/education" class="service-btn">
          进入服务
        </router-link>
      </div>

      <div class="service-card">
        <div class="service-icon">
          <Heart class="icon" />
        </div>
        <h3>医疗保健</h3>
        <p>提供医疗救助、健康体检等服务</p>
        <router-link to="/veteran-service/healthcare" class="service-btn">
          进入服务
        </router-link>
      </div>

      <div class="service-card">
        <div class="service-icon">
          <Home class="icon" />
        </div>
        <h3>住房保障</h3>
        <p>提供住房补贴、安置等服务</p>
        <router-link to="/veteran-service/housing" class="service-btn">
          进入服务
        </router-link>
      </div>

      <div class="service-card">
        <div class="service-icon">
          <Users class="icon" />
        </div>
        <h3>社会融入</h3>
        <p>提供心理疏导、社会活动等服务</p>
        <router-link to="/veteran-service/integration" class="service-btn">
          进入服务
        </router-link>
      </div>
    </div>
  </div>
</template>

<script setup>
import { Shield, Briefcase, GraduationCap, Heart, Home, Users } from 'lucide-vue-next'
</script>

<style scoped>
.veteran-service-center {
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
  background: linear-gradient(135deg, #e74c3c 0%, #c0392b 100%);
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
  background: linear-gradient(135deg, #e74c3c 0%, #c0392b 100%);
  color: white;
  padding: 12px 30px;
  border-radius: 25px;
  text-decoration: none;
  font-weight: 500;
  transition: all 0.3s ease;
}

.service-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 5px 15px rgba(231, 76, 60, 0.4);
}
</style>
