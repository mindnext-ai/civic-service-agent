<template>
  <div class="training-page">
    <div class="page-header">
      <h2>执法培训工作</h2>
      <p>培训计划、在线学习、考核评估</p>
    </div>

    <div class="content-grid">
      <!-- 培训计划 -->
      <div class="content-card">
        <div class="card-header">
          <CalendarCheck class="header-icon" />
          <h3>培训计划</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <Calendar />
              培训日历
            </button>
            <button class="action-button">
              <Users />
              人员管理
            </button>
            <button class="action-button">
              <FileText />
              计划制定
            </button>
          </div>
        </div>
      </div>

      <!-- 在线学习 -->
      <div class="content-card">
        <div class="card-header">
          <GraduationCap class="header-icon" />
          <h3>在线学习</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <BookOpen />
              课程资源
            </button>
            <button class="action-button">
              <Video />
              视频培训
            </button>
            <button class="action-button">
              <MessageSquare />
              在线答疑
            </button>
          </div>
        </div>
      </div>

      <!-- 考核评估 -->
      <div class="content-card">
        <div class="card-header">
          <ClipboardCheck class="header-icon" />
          <h3>考核评估</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <FileSpreadsheet />
              考试管理
            </button>
            <button class="action-button">
              <Award />
              成绩评定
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
  CalendarCheck,
  Calendar,
  Users,
  FileText,
  GraduationCap,
  BookOpen,
  Video,
  MessageSquare,
  ClipboardCheck,
  FileSpreadsheet,
  Award,
  BarChart2
} from 'lucide-vue-next'
</script>

<style scoped>
.training-page {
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