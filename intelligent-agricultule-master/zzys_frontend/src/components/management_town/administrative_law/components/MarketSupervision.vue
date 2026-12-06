<template>
  <div class="supervision-page">
    <div class="page-header">
      <h2>市场监管工作</h2>
      <p>市场主体管理、食品安全监管、商品质量监管</p>
    </div>

    <div class="content-grid">
      <!-- 市场主体管理 -->
      <div class="content-card">
        <div class="card-header">
          <Store class="header-icon" />
          <h3>市场主体管理</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <Building />
              企业档案
            </button>
            <button class="action-button">
              <UserPlus />
              主体登记
            </button>
            <button class="action-button">
              <FileSearch />
              信息查询
            </button>
          </div>
        </div>
      </div>

      <!-- 食品安全监管 -->
      <div class="content-card">
        <div class="card-header">
          <Utensils class="header-icon" />
          <h3>食品安全监管</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <ClipboardCheck />
              日常检查
            </button>
            <button class="action-button">
              <FileWarning />
              投诉举报
            </button>
            <button class="action-button">
              <Award />
              等级评定
            </button>
          </div>
        </div>
      </div>

      <!-- 商品质量监管 -->
      <div class="content-card">
        <div class="card-header">
          <ShoppingBag class="header-icon" />
          <h3>商品质量监管</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <Scan />
              质量抽检
            </button>
            <button class="action-button">
              <AlertTriangle />
              问题商品
            </button>
            <button class="action-button">
              <BarChart2 />
              统计分析
            </button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import {
  Store,
  Utensils,
  ShoppingBag,
  Building,
  UserPlus,
  FileSearch,
  ClipboardCheck,
  FileWarning,
  Award,
  Scan,
  AlertTriangle,
  BarChart2
} from 'lucide-vue-next'
</script>

<style scoped>
.supervision-page {
  padding: 24px;
}

.page-header {
  margin-bottom: 24px;
}

.page-header h2 {
  margin: 0 0 8px 0;
  color: #2c3e50;
  font-size: 24px;
}

.page-header p {
  margin: 0;
  color: #7f8c8d;
}

.content-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 24px;
}

.content-card {
  background: white;
  border-radius: 12px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.card-header {
  background: #f8f9fa;
  padding: 16px;
  display: flex;
  align-items: center;
  gap: 12px;
}

.header-icon {
  width: 24px;
  height: 24px;
  color: #3498db;
}

.card-header h3 {
  margin: 0;
  color: #2c3e50;
  font-size: 18px;
}

.card-body {
  padding: 16px;
}

.action-buttons {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(120px, 1fr));
  gap: 12px;
}

.action-button {
  background: #f8f9fa;
  border: 1px solid #e9ecef;
  border-radius: 8px;
  padding: 12px;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  transition: all 0.3s;
  color: #2c3e50;
}

.action-button:hover {
  background: #e9ecef;
  transform: translateY(-2px);
}

.action-button svg {
  width: 20px;
  height: 20px;
  color: #3498db;
}
</style> 