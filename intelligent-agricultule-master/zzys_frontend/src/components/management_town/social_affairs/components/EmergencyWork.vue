<template>
  <div class="emergency-work-page">
    <div class="page-header">
      <h2>应急工作</h2>
      <p>安全生产、防汛抗旱、危房改造等应急管理工作</p>
    </div>

    <div class="content-grid">
      <!-- 安全生产 -->
      <div class="content-card">
        <div class="card-header">
          <HardHat class="header-icon" />
          <h3>安全生产</h3>
        </div>
        <div class="card-body">
          <div class="sub-sections">
            <div class="sub-section">
              <h4>工作内容及程序</h4>
              <div class="action-buttons">
                <button class="action-button">
                  <FileText />
                  检查程序
                </button>
                <button class="action-button">
                  <ClipboardCheck />
                  检查清单
                </button>
                <button class="action-button">
                  <AlertTriangle />
                  隐患排查
                </button>
              </div>
            </div>
            <div class="sub-section">
              <h4>文书资料</h4>
              <div class="action-buttons">
                <button class="action-button">
                  <FileSpreadsheet />
                  检查记录
                </button>
                <button class="action-button">
                  <FilePlus />
                  整改通知
                </button>
                <button class="action-button">
                  <Archive />
                  档案管理
                </button>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 防汛抗旱 -->
      <div class="content-card">
        <div class="card-header">
          <CloudRain class="header-icon" />
          <h3>防汛抗旱</h3>
        </div>
        <div class="card-body">
          <div class="sub-sections">
            <div class="sub-section">
              <h4>应急预案</h4>
              <div class="action-buttons">
                <button class="action-button">
                  <FileText />
                  预案制定
                </button>
                <button class="action-button">
                  <Users />
                  应急队伍
                </button>
                <button class="action-button">
                  <Package />
                  物资储备
                </button>
              </div>
            </div>
            <div class="sub-section">
              <h4>河道内种植</h4>
              <div class="action-buttons">
                <button class="action-button">
                  <Search />
                  排查登记
                </button>
                <button class="action-button">
                  <Trash2 />
                  清理整治
                </button>
                <button class="action-button">
                  <Camera />
                  影像记录
                </button>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 危房改造 -->
      <div class="content-card">
        <div class="card-header">
          <Home class="header-icon" />
          <h3>危房改造</h3>
        </div>
        <div class="card-body">
          <div class="sub-sections">
            <div class="sub-section">
              <h4>农村危房改造一户一档资料册</h4>
              <div class="action-buttons">
                <button class="action-button">
                  <FileCheck />
                  申请审核
                </button>
                <button class="action-button">
                  <Eye />
                  现场勘查
                </button>
                <button class="action-button">
                  <Hammer />
                  改造监督
                </button>
                <button class="action-button">
                  <CheckSquare />
                  验收备案
                </button>
                <button class="action-button">
                  <FolderOpen />
                  档案管理
                </button>
                <button class="action-button">
                  <Banknote />
                  资金发放
                </button>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import {
  HardHat, CloudRain, Home, FileText, ClipboardCheck, AlertTriangle,
  FileSpreadsheet, FilePlus, Archive, Users, Package, Search,
  Trash2, Camera, FileCheck, Eye, Hammer, CheckSquare,
  FolderOpen, Banknote
} from 'lucide-vue-next'
</script>

<style scoped>
.emergency-work-page {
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
  grid-template-columns: repeat(auto-fit, minmax(400px, 1fr));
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
  color: #e74c3c;
}

.card-header h3 {
  margin: 0;
  color: #2c3e50;
  font-size: 18px;
}

.card-body {
  padding: 16px;
}

.sub-sections {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.sub-section h4 {
  margin: 0 0 12px 0;
  color: #34495e;
  font-size: 16px;
  padding-bottom: 8px;
  border-bottom: 2px solid #ecf0f1;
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
  color: #e74c3c;
}
</style>
