<template>
  <div class="eco-protection-page">
    <div class="page-header">
      <h2>生态环保工作</h2>
    </div>
    <div class="content-section">
      <div class="section-grid">
        <!-- 黑臭水体治理 -->
        <div class="section-card">
          <h3>黑臭水体治理</h3>
          <div class="card-content">
            <ul>
              <li>水体排查</li>
              <li>整治方案</li>
              <li>监测记录</li>
            </ul>
          </div>
        </div>
        
        <!-- 秸秆禁烧 -->
        <div class="section-card">
          <h3>秸秆禁烧</h3>
          <div class="card-content">
            <ul>
              <li>宣传教育</li>
              <li>监控巡查</li>
              <li>举报处理</li>
            </ul>
          </div>
        </div>
        
        <!-- 散乱污排查 -->
        <div class="section-card">
          <h3>散乱污排查</h3>
          <div class="card-content">
            <ul>
              <li>企业排查</li>
              <li>问题整改</li>
              <li>跟踪复查</li>
            </ul>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
// import { ref, onMounted } from 'vue'

// 组件逻辑
</script>

<style scoped>
.eco-protection-page {
  padding: 20px;
}

.page-header {
  margin-bottom: 20px;
}

.section-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.section-card {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

.card-content ul {
  list-style: none;
  padding: 0;
}

.card-content li {
  padding: 8px 0;
  border-bottom: 1px solid #eee;
}

.card-content li:last-child {
  border-bottom: none;
}
</style> 