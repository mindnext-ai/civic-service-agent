<template>
  <div class="public-service-center">
    <!-- 页面标题区域 -->
    <div class="page-header">
      <div class="header-content">
        <h1>公共服务中心</h1>
        <p>提供各类便民服务，包括低保、残疾人服务、养老服务等</p>
      </div>
    </div>

    <!-- 服务网格 -->
    <div class="service-grid">
      <div class="service-card">
        <div class="service-icon">
          <Users class="icon" />
        </div>
        <h3>低保服务</h3>
        <p>提供低保申请、审核、发放等服务</p>
        <router-link to="/public-service/low-income" class="service-btn">
          进入服务
        </router-link>
      </div>

      <div class="service-card">
        <div class="service-icon">
          <Heart class="icon" />
        </div>
        <h3>残疾人服务</h3>
        <p>为残疾人提供各类帮扶和服务</p>
        <router-link to="/public-service/disability" class="service-btn">
          进入服务
        </router-link>
      </div>

      <div class="service-card">
        <div class="service-icon">
          <Home class="icon" />
        </div>
        <h3>养老服务</h3>
        <p>为老年人提供生活照料、医疗保健等服务</p>
        <router-link to="/public-service/elderly" class="service-btn">
          进入服务
        </router-link>
      </div>

      <div class="service-card">
        <div class="service-icon">
          <Baby class="icon" />
        </div>
        <h3>儿童服务</h3>
        <p>为儿童提供教育、医疗、保护等服务</p>
        <router-link to="/public-service/children" class="service-btn">
          进入服务
        </router-link>
      </div>

      <div class="service-card">
        <div class="service-icon">
          <FileText class="icon" />
        </div>
        <h3>证件办理</h3>
        <p>提供各类证件申请和办理服务</p>
        <router-link to="/public-service/certificates" class="service-btn">
          进入服务
        </router-link>
      </div>

      <div class="service-card">
        <div class="service-icon">
          <Phone class="icon" />
        </div>
        <h3>咨询服务</h3>
        <p>提供政策咨询、业务指导等服务</p>
        <router-link to="/public-service/consultation" class="service-btn">
          进入服务
        </router-link>
      </div>
    </div>
  </div>
</template>

<script setup>
import { Users, Heart, Home, Baby, FileText, Phone } from 'lucide-vue-next'
</script>

<style scoped>
.public-service-center {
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
}

.header-content {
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
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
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
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 12px 30px;
  border-radius: 25px;
  text-decoration: none;
  font-weight: 500;
  transition: all 0.3s ease;
}

.service-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 5px 15px rgba(102, 126, 234, 0.4);
}
</style>
