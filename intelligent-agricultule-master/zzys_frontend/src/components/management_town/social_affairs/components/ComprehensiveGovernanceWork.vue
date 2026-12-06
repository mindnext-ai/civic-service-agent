<template>
  <div class="comprehensive-governance-page">
    <div class="page-header">
      <h2>综治工作</h2>
      <p>矛盾调解、信访处理、禁毒铲毒、重点人群管理、国家安全、网格管理</p>
    </div>

    <div class="content-grid">
      <!-- 矛调信访 -->
      <div class="content-card">
        <div class="card-header">
          <Users class="header-icon" />
          <h3>矛调信访</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <FileText />
              信访登记
            </button>
            <button class="action-button">
              <MessageSquare />
              矛盾调解
            </button>
            <button class="action-button">
              <ClipboardList />
              处理记录
            </button>
          </div>
        </div>
      </div>

      <!-- 禁毒铲毒 -->
      <div class="content-card">
        <div class="card-header">
          <Shield class="header-icon" />
          <h3>禁毒铲毒</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <Search />
              排查登记
            </button>
            <button class="action-button">
              <AlertTriangle />
              铲毒行动
            </button>
            <button class="action-button">
              <BarChart2 />
              统计报告
            </button>
          </div>
        </div>
      </div>

      <!-- 重点、特殊人群 -->
      <div class="content-card">
        <div class="card-header">
          <UserCheck class="header-icon" />
          <h3>重点、特殊人群</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <Database />
              人员档案
            </button>
            <button class="action-button">
              <Eye />
              监管记录
            </button>
            <button class="action-button">
              <Heart />
              帮扶措施
            </button>
          </div>
        </div>
      </div>

      <!-- 国家安全 -->
      <div class="content-card">
        <div class="card-header">
          <Lock class="header-icon" />
          <h3>国家安全</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <FileShield />
              安全教育
            </button>
            <button class="action-button">
              <AlertCircle />
              风险排查
            </button>
            <button class="action-button">
              <Phone />
              举报处理
            </button>
          </div>
        </div>
      </div>

      <!-- 网格管理 -->
      <div class="content-card">
        <div class="card-header">
          <Grid3x3 class="header-icon" />
          <h3>网格管理</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <Map />
              网格划分
            </button>
            <button class="action-button">
              <Users />
              网格员管理
            </button>
            <button class="action-button">
              <Activity />
              巡查记录
            </button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import {
  Users, Shield, UserCheck, Lock, Grid3x3,
  FileText, MessageSquare, ClipboardList, Search, AlertTriangle,
  BarChart2, Database, Eye, Heart, FileShield, AlertCircle,
  Phone, Map, Activity
} from 'lucide-vue-next'
</script>

<style scoped>
.comprehensive-governance-page {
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
