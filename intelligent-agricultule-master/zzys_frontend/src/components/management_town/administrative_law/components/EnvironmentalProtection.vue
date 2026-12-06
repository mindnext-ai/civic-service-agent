<template>
  <div class="protection-page">
    <div class="page-header">
      <h2>环境保护工作</h2>
      <p>环境监测、污染防治、生态保护</p>
    </div>

    <div class="content-grid">
      <!-- 环境监测 -->
      <div class="content-card">
        <div class="card-header">
          <Activity class="header-icon" />
          <h3>环境监测</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <BarChart2 />
              实时数据
            </button>
            <button class="action-button">
              <LineChart />
              趋势分析
            </button>
            <button class="action-button">
              <Bell />
              预警管理
            </button>
          </div>
        </div>
      </div>

      <!-- 污染防治 -->
      <div class="content-card">
        <div class="card-header">
          <Factory class="header-icon" />
          <h3>污染防治</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <FileText />
              污染源档案
            </button>
            <button class="action-button">
              <ClipboardCheck />
              治理记录
            </button>
            <button class="action-button">
              <AlertTriangle />
              问题上报
            </button>
          </div>
        </div>
      </div>

      <!-- 生态保护 -->
      <div class="content-card">
        <div class="card-header">
          <Leaf class="header-icon" />
          <h3>生态保护</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <Map />
              保护区域
            </button>
            <button class="action-button">
              <Camera />
              监控系统
            </button>
            <button class="action-button">
              <FileSpreadsheet />
              保护记录
            </button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import {
  Activity,
  Factory,
  Leaf,
  BarChart2,
  LineChart,
  Bell,
  FileText,
  ClipboardCheck,
  AlertTriangle,
  Map,
  Camera,
  FileSpreadsheet
} from 'lucide-vue-next'
</script>

<style scoped>
.protection-page {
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