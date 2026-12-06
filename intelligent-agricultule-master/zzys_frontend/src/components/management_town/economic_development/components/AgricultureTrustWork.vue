<template>
  <div class="agriculture-trust-page">
    <div class="page-header">
      <h2>农业托管工作</h2>
    </div>
    <div class="content-section">
      <div class="section-grid">
        <!-- 托管文件 -->
        <div class="section-card">
          <h3>托管文件</h3>
          <div class="card-content">
            <ul>
              <li>政策文件</li>
              <li>实施方案</li>
              <li>工作制度</li>
            </ul>
          </div>
        </div>
        
        <!-- 托管合同 -->
        <div class="section-card">
          <h3>托管合同</h3>
          <div class="card-content">
            <ul>
              <li>合同签订</li>
              <li>合同履行</li>
              <li>合同管理</li>
            </ul>
          </div>
        </div>
        
        <!-- 托管申请 -->
        <div class="section-card">
          <h3>托管申请</h3>
          <div class="card-content">
            <ul>
              <li>申请受理</li>
              <li>资格审核</li>
              <li>结果公示</li>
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
.agriculture-trust-page {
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