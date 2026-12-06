<template>
  <div class="land-protection-page">
    <div class="page-header">
      <h2>耕地保护工作</h2>
    </div>
    <div class="content-section">
      <div class="section-grid">
        <!-- 土地经营权证办理 -->
        <div class="section-card">
          <h3>土地经营权证办理</h3>
          <div class="card-content">
            <ul>
              <li>申请材料受理</li>
              <li>权属审核</li>
              <li>证书发放</li>
            </ul>
          </div>
        </div>
        
        <!-- 耕地流转管理 -->
        <div class="section-card">
          <h3>耕地流转管理</h3>
          <div class="card-content">
            <ul>
              <li>流转信息登记</li>
              <li>合同备案</li>
              <li>流转监管</li>
            </ul>
          </div>
        </div>
        
        <!-- 耕地保护监测 -->
        <div class="section-card">
          <h3>耕地保护监测</h3>
          <div class="card-content">
            <ul>
              <li>图斑信息采集</li>
              <li>保护措施落实</li>
              <li>违法行为查处</li>
            </ul>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
// 组件逻辑
</script>

<style scoped>
.land-protection-page {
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