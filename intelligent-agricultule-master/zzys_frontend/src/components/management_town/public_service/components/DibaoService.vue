<template>
  <div class="dibao-page">
    <div class="page-header">
      <h2>低保服务</h2>
      <p>低收入家庭补助申请与管理</p>
    </div>

    <div class="content-grid">
      <!-- 申请管理 -->
      <div class="content-card">
        <div class="card-header">
          <FileText class="header-icon" />
          <h3>申请管理</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <FilePlus />
              新增申请
            </button>
            <button class="action-button">
              <FileSearch />
              申请查询
            </button>
            <button class="action-button">
              <ClipboardList />
              申请记录
            </button>
          </div>
        </div>
      </div>

      <!-- 审核管理 -->
      <div class="content-card">
        <div class="card-header">
          <CheckSquare class="header-icon" />
          <h3>审核管理</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <ListChecks />
              待审核
            </button>
            <button class="action-button">
              <History />
              审核记录
            </button>
            <button class="action-button">
              <AlertTriangle />
              异常处理
            </button>
          </div>
        </div>
      </div>

      <!-- 补贴发放 -->
      <div class="content-card">
        <div class="card-header">
          <Wallet class="header-icon" />
          <h3>补贴发放</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <CreditCard />
              发放管理
            </button>
            <button class="action-button">
              <FileSpreadsheet />
              发放记录
            </button>
            <button class="action-button">
              <BarChart2 />
              统计分析
            </button>
          </div>
        </div>
      </div>

      <!-- 政策咨询 -->
      <div class="content-card">
        <div class="card-header">
          <HelpCircle class="header-icon" />
          <h3>政策咨询</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <FileText />
              政策文件
            </button>
            <button class="action-button">
              <MessageSquare />
              在线咨询
            </button>
            <button class="action-button">
              <Phone />
              电话咨询
            </button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import {
  FileText,
  FilePlus,
  FileSearch,
  ClipboardList,
  CheckSquare,
  ListChecks,
  History,
  AlertTriangle,
  Wallet,
  CreditCard,
  FileSpreadsheet,
  BarChart2,
  HelpCircle,
  MessageSquare,
  Phone
} from 'lucide-vue-next'
</script>

<style scoped>
.dibao-page {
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
  color: #27ae60;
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
  color: #27ae60;
}
</style> 