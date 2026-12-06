<template>
  <div class="party-dashboard">
    <div class="page-header">
      <h1>党建大屏</h1>
      <p>党建工作数据可视化展示</p>
    </div>

    <div class="dashboard-grid">
      <div class="stat-card">
        <div class="stat-header">
          <Users class="stat-icon" />
          <h3>党员统计</h3>
        </div>
        <div class="stat-content">
          <div class="stat-number">268</div>
          <p>在册党员总数</p>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-header">
          <Flag class="stat-icon" />
          <h3>组织建设</h3>
        </div>
        <div class="stat-content">
          <div class="stat-number">12</div>
          <p>基层党组织数量</p>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-header">
          <Calendar class="stat-icon" />
          <h3>活动开展</h3>
        </div>
        <div class="stat-content">
          <div class="stat-number">45</div>
          <p>本年度活动次数</p>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-header">
          <Award class="stat-icon" />
          <h3>先进表彰</h3>
        </div>
        <div class="stat-content">
          <div class="stat-number">15</div>
          <p>获得表彰人数</p>
        </div>
      </div>
    </div>

    <div class="chart-section">
      <div class="chart-card">
        <h3>党员年龄分布</h3>
        <div class="chart-placeholder">
          <BarChart class="chart-icon" />
          <p>年龄段分布图表</p>
        </div>
      </div>

      <div class="chart-card">
        <h3>党建活动分类</h3>
        <div class="chart-placeholder">
          <PieChart class="chart-icon" />
          <p>活动类型占比图表</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { Users, Flag, Calendar, Award, BarChart, PieChart } from 'lucide-vue-next'
</script>

<style scoped>
.party-dashboard {
  padding: 24px;
}

.page-header {
  margin-bottom: 32px;
  text-align: center;
}

.page-header h1 {
  font-size: 28px;
  color: #2c3e50;
  margin-bottom: 8px;
}

.page-header p {
  color: #7f8c8d;
  font-size: 16px;
}

.dashboard-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(240px, 1fr));
  gap: 24px;
  margin-bottom: 32px;
}

.stat-card {
  background: white;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.stat-header {
  display: flex;
  align-items: center;
  margin-bottom: 16px;
}

.stat-icon {
  width: 24px;
  height: 24px;
  margin-right: 12px;
  color: #e74c3c;
}

.stat-header h3 {
  margin: 0;
  color: #2c3e50;
  font-size: 16px;
}

.stat-content {
  text-align: center;
}

.stat-number {
  font-size: 36px;
  font-weight: bold;
  color: #e74c3c;
  margin-bottom: 8px;
}

.stat-content p {
  margin: 0;
  color: #7f8c8d;
  font-size: 14px;
}

.chart-section {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(400px, 1fr));
  gap: 24px;
}

.chart-card {
  background: white;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.chart-card h3 {
  margin: 0 0 16px 0;
  color: #2c3e50;
  font-size: 18px;
}

.chart-placeholder {
  height: 300px;
  background: #f8f9fa;
  border-radius: 8px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #95a5a6;
}

.chart-icon {
  width: 48px;
  height: 48px;
  margin-bottom: 12px;
  color: #e74c3c;
}

.chart-placeholder p {
  margin: 0;
  font-size: 14px;
}
</style> 