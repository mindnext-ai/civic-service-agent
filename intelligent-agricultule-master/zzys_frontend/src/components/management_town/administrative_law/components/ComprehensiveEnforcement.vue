<template>
  <div class="enforcement-page">
    <div class="page-header">
      <h2>综合执法工作</h2>
      <p>日常巡查、案件处理、执法监督</p>
    </div>

    <div class="content-grid">
      <!-- 日常巡查 -->
      <div class="content-card">
        <div class="card-header">
          <Search class="header-icon" />
          <h3>日常巡查</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <ClipboardList />
              巡查记录
            </button>
            <button class="action-button">
              <FileInput />
              新增巡查
            </button>
            <button class="action-button">
              <Map />
              巡查地图
            </button>
          </div>
        </div>
      </div>

      <!-- 案件处理 -->
      <div class="content-card">
        <div class="card-header">
          <FileText class="header-icon" />
          <h3>案件处理</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <FolderOpen />
              案件列表
            </button>
            <button class="action-button">
              <FilePlus />
              立案登记
            </button>
            <button class="action-button">
              <FileSearch />
              案件查询
            </button>
          </div>
        </div>
      </div>

      <!-- 执法监督 -->
      <div class="content-card">
        <div class="card-header">
          <Shield class="header-icon" />
          <h3>执法监督</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <CheckSquare />
              执法考核
            </button>
            <button class="action-button">
              <AlertTriangle />
              投诉举报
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
  Search,
  FileText,
  Shield,
  ClipboardList,
  FileInput,
  Map,
  FolderOpen,
  FilePlus,
  FileSearch,
  CheckSquare,
  AlertTriangle,
  BarChart2
} from 'lucide-vue-next'
</script>

<style scoped>
.enforcement-page {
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