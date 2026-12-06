<template>
  <div class="culture-tourism-page">
    <div class="page-header">
      <h2>文旅工作</h2>
      <p>旅游资料管理、红色文化传承、卫生健康工作</p>
    </div>

    <div class="content-grid">
      <!-- 旅游资料 -->
      <div class="content-card">
        <div class="card-header">
          <MapPin class="header-icon" />
          <h3>旅游资料</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <FileImage />
              景点资料
            </button>
            <button class="action-button">
              <Camera />
              宣传素材
            </button>
            <button class="action-button">
              <Map />
              旅游地图
            </button>
            <button class="action-button">
              <Star />
              评级管理
            </button>
            <button class="action-button">
              <Calendar />
              活动策划
            </button>
            <button class="action-button">
              <BarChart2 />
              统计分析
            </button>
          </div>
        </div>
      </div>

      <!-- 红色文化 -->
      <div class="content-card">
        <div class="card-header">
          <Flag class="header-icon" />
          <h3>红色文化</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <Landmark />
              革命遗址
            </button>
            <button class="action-button">
              <BookOpen />
              历史资料
            </button>
            <button class="action-button">
              <Users />
              教育活动
            </button>
            <button class="action-button">
              <Shield />
              文物保护
            </button>
            <button class="action-button">
              <Megaphone />
              宣传推广
            </button>
            <button class="action-button">
              <Archive />
              档案管理
            </button>
          </div>
        </div>
      </div>

      <!-- 卫生健康 -->
      <div class="content-card">
        <div class="card-header">
          <Stethoscope class="header-icon" />
          <h3>卫生健康</h3>
        </div>
        <div class="card-body">
          <div class="action-buttons">
            <button class="action-button">
              <Heart />
              健康教育
            </button>
            <button class="action-button">
              <Syringe />
              疫苗接种
            </button>
            <button class="action-button">
              <ClipboardList />
              健康档案
            </button>
            <button class="action-button">
              <AlertTriangle />
              疫情防控
            </button>
            <button class="action-button">
              <Trash2 />
              环境卫生
            </button>
            <button class="action-button">
              <Activity />
              健康监测
            </button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import {
  MapPin, Flag, Stethoscope, FileImage, Camera, Map, Star,
  Calendar, BarChart2, Landmark, BookOpen, Users, Shield,
  Megaphone, Archive, Heart, Syringe, ClipboardList,
  AlertTriangle, Trash2, Activity
} from 'lucide-vue-next'
</script>

<style scoped>
.culture-tourism-page {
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
  color: #9b59b6;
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
  color: #9b59b6;
}
</style>
