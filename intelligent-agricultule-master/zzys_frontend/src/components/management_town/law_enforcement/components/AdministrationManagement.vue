<template>
  <div class="dministrationmanagement">
    <div class="page-header">
      <h1>行政管理</h1>
      <p>行政执法、法律审查</p>
    </div>

    <div class="service-content">
      <div class="service-card">
        <h3>主要功能</h3>
        <p>提供相关业务的主要功能和服务</p>
        <button class="btn-primary">进入功能</button>
      </div>

      <div class="service-card">
        <h3>业务办理</h3>
        <p>提供相关业务的办理和查询服务</p>
        <button class="btn-secondary">业务办理</button>
      </div>

      <div class="service-card">
        <h3>政策查询</h3>
        <p>提供相关政策法规的查询服务</p>
        <button class="btn-secondary">政策查询</button>
      </div>
    </div>
  </div>
</template>

<script setup>
// 行政管理组件
</script>

<style scoped>
.dministrationmanagement {
  padding: 24px;
  background: #f8f9fa;
  min-height: 100vh;
}

.page-header {
  text-align: center;
  margin-bottom: 32px;
}

.page-header h1 {
  font-size: 32px;
  color: #2d3436;
  margin: 0 0 8px 0;
}

.page-header p {
  color: #636e72;
  font-size: 16px;
  margin: 0;
}

.service-content {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 24px;
  padding: 16px;
}

.service-card {
  background: white;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s ease;
}

.service-card:hover {
  transform: translateY(-4px);
}

.service-card h3 {
  font-size: 20px;
  color: #2d3436;
  margin: 0 0 12px 0;
}

.service-card p {
  color: #636e72;
  margin: 0 0 20px 0;
  line-height: 1.5;
}

.btn-primary,
.btn-secondary {
  padding: 10px 20px;
  border-radius: 6px;
  border: none;
  font-weight: 500;
  cursor: pointer;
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