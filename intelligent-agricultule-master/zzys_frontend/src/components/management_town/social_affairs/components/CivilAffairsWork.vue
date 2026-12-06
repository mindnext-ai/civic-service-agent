<template>
  <div class="civil-affairs-page">
    <div class="page-header">
      <h2>民政工作</h2>
      <p>冬春救助、低保、五保、残疾救助、鳏寡孤独等民政服务工作</p>
    </div>

    <div class="content-grid">
      <!-- 冬春救助 -->
      <div class="content-card">
        <div class="card-header">
          <Snowflake class="header-icon" />
          <h3>冬春救助</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <FileText />
              申请登记
            </button>
            <button class="action-button">
              <Eye />
              入户调查
            </button>
            <button class="action-button">
              <CheckSquare />
              审核审批
            </button>
            <button class="action-button">
              <Package />
              物资发放
            </button>
            <button class="action-button">
              <BarChart2 />
              统计报告
            </button>
            <button class="action-button">
              <FolderOpen />
              档案管理
            </button>
          </div>
        </div>
      </div>

      <!-- 低保 -->
      <div class="content-card">
        <div class="card-header">
          <Banknote class="header-icon" />
          <h3>低保</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <UserPlus />
              申请受理
            </button>
            <button class="action-button">
              <Search />
              家庭调查
            </button>
            <button class="action-button">
              <Users />
              民主评议
            </button>
            <button class="action-button">
              <FileCheck />
              审核确认
            </button>
            <button class="action-button">
              <CreditCard />
              资金发放
            </button>
            <button class="action-button">
              <RefreshCw />
              动态管理
            </button>
          </div>
        </div>
      </div>

      <!-- 五保 -->
      <div class="content-card">
        <div class="card-header">
          <Shield class="header-icon" />
          <h3>五保</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <FileText />
              申请审批
            </button>
            <button class="action-button">
              <Home />
              供养管理
            </button>
            <button class="action-button">
              <Heart />
              照料服务
            </button>
            <button class="action-button">
              <Stethoscope />
              医疗保障
            </button>
            <button class="action-button">
              <Calendar />
              定期走访
            </button>
            <button class="action-button">
              <Database />
              信息维护
            </button>
          </div>
        </div>
      </div>

      <!-- 残疾救助 -->
      <div class="content-card">
        <div class="card-header">
          <Accessibility class="header-icon" />
          <h3>残疾救助</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <IdCard />
              证件办理
            </button>
            <button class="action-button">
              <Banknote />
              补贴申请
            </button>
            <button class="action-button">
              <Wrench />
              辅具配发
            </button>
            <button class="action-button">
              <GraduationCap />
              康复训练
            </button>
            <button class="action-button">
              <Briefcase />
              就业帮扶
            </button>
            <button class="action-button">
              <Activity />
              评估鉴定
            </button>
          </div>
        </div>
      </div>

      <!-- 鳏寡孤独 -->
      <div class="content-card">
        <div class="card-header">
          <UserX class="header-icon" />
          <h3>鳏寡孤独</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <ClipboardList />
              人员登记
            </button>
            <button class="action-button">
              <Heart />
              关爱服务
            </button>
            <button class="action-button">
              <Phone />
              定期联系
            </button>
            <button class="action-button">
              <Package />
              生活帮扶
            </button>
            <button class="action-button">
              <Stethoscope />
              健康关怀
            </button>
            <button class="action-button">
              <Users />
              社会联系
            </button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import {
  Snowflake, Banknote, Shield, Accessibility, UserX,
  FileText, Eye, CheckSquare, Package, BarChart2, FolderOpen,
  UserPlus, Search, Users, FileCheck, CreditCard, RefreshCw,
  Home, Heart, Stethoscope, Calendar, Database, IdCard,
  Wrench, GraduationCap, Briefcase, Activity, ClipboardList,
  Phone
} from 'lucide-vue-next'
</script>

<style scoped>
.civil-affairs-page {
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
  color: #f39c12;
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
  color: #f39c12;
}
</style>
