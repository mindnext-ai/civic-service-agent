<template>
  <div class="government-portal">
    <!-- 头部区域 -->
    <header class="header">
      <div class="container header-container">
        <div class="logo-area">
          <img src="/image/government-emblem.png" alt="政府徽标" class="emblem" />
          <h1 class="site-title">下曲镇人民政府</h1>
        </div>
        <div class="top-nav">
          <ul class="external-links">
            <li><a href="#">中国政府网</a></li>
            <li><a href="#">省政府网</a></li>
            <li><a href="#">市政府网</a></li>
            <li><a href="#">登录</a></li>
          </ul>
        </div>
      </div>
    </header>

    <!-- 主导航栏 -->
    <nav class="main-nav">
      <div class="container">
        <ul class="nav-links">
          <li><a href="#">首页</a></li>
          <li><a href="#">政务公开</a></li>
          <li><a href="#">镇村情况</a></li>
          <li><a href="#">工农服务</a></li>
          <li><a href="#" class="active">综合管理</a></li>
          <li><a href="#">乡村振兴</a></li>
        </ul>
      </div>
    </nav>

    <!-- 系统标题栏 -->
    <div class="system-header">
      <div class="container system-header-container">
        <div class="system-title">职责管理系统</div>
        <div class="office-title">行政执法办</div>
        <div class="search-user">
          <div class="search-box">
            <input type="text" placeholder="搜索功能..." class="search-input" />
            <button class="search-btn">
              <i class="icon-search"></i>
            </button>
          </div>
          <div class="user-info">
            <i class="icon-user"></i>
            <span class="username">张经理</span>
          </div>
        </div>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <!-- 功能模块区域 - 第一行 -->
        <div class="module-row">
          <!-- 执法数据管理模块 -->
          <div class="module-card blue-module">
            <div class="module-header">
              <i class="module-icon icon-data"></i>
              <h2 class="module-title">执法数据管理</h2>
            </div>
            <div class="module-content">
              <ul class="feature-list">
                <li class="feature-item">
                  <i class="icon-check"></i>
                  <span>执法案件数据录入与管理</span>
                </li>
                <li class="feature-item">
                  <i class="icon-check"></i>
                  <span>执法数据统计分析报表</span>
                </li>
                <li class="feature-item">
                  <i class="icon-check"></i>
                  <span>执法记录归档与查询</span>
                </li>
              </ul>
              <router-link to="/admin-law-enforcement/data-management" class="module-btn blue-btn">
                进入管理
              </router-link>
            </div>
          </div>

          <!-- 联合执法调度模块 -->
          <div class="module-card purple-module">
            <div class="module-header">
              <i class="module-icon icon-coordination"></i>
              <h2 class="module-title">联合执法调度</h2>
            </div>
            <div class="module-content">
              <ul class="feature-list">
                <li class="feature-item">
                  <i class="icon-check"></i>
                  <span>跨部门执法任务协调</span>
                </li>
                <li class="feature-item">
                  <i class="icon-check"></i>
                  <span>执法人员调度与管理</span>
                </li>
                <li class="feature-item">
                  <i class="icon-check"></i>
                  <span>联合执法行动计划</span>
                </li>
              </ul>
              <router-link to="/admin-law-enforcement/joint-coordination" class="module-btn purple-btn">
                进入管理
              </router-link>
            </div>
          </div>

          <!-- 行政检查模块 -->
          <div class="module-card green-module">
            <div class="module-header">
              <i class="module-icon icon-inspection"></i>
              <h2 class="module-title">行政检查</h2>
            </div>
            <div class="module-content">
              <ul class="feature-list">
                <li class="feature-item">
                  <i class="icon-check"></i>
                  <span>检查计划制定与实施</span>
                </li>
                <li class="feature-item">
                  <i class="icon-check"></i>
                  <span>检查记录管理与统计</span>
                </li>
                <li class="feature-item">
                  <i class="icon-check"></i>
                  <span>检查结果跟踪与整改</span>
                </li>
              </ul>
              <router-link to="/admin-law-enforcement/inspection" class="module-btn green-btn">
                进入管理
              </router-link>
            </div>
          </div>
        </div>

        <!-- 功能模块区域 - 第二行 -->
        <div class="module-row">
          <!-- 执法培训模块 -->
          <div class="module-card orange-module">
            <div class="module-header">
              <i class="module-icon icon-training"></i>
              <h2 class="module-title">执法培训</h2>
            </div>
            <div class="module-content">
              <ul class="feature-list">
                <li class="feature-item">
                  <i class="icon-check"></i>
                  <span>执法人员培训计划</span>
                </li>
                <li class="feature-item">
                  <i class="icon-check"></i>
                  <span>法律法规学习资料</span>
                </li>
                <li class="feature-item">
                  <i class="icon-check"></i>
                  <span>培训考核与证书管理</span>
                </li>
              </ul>
              <router-link to="/admin-law-enforcement/training" class="module-btn orange-btn">
                进入管理
              </router-link>
            </div>
          </div>

          <!-- 执法监督模块 -->
          <div class="module-card red-module">
            <div class="module-header">
              <i class="module-icon icon-supervision"></i>
              <h2 class="module-title">执法监督</h2>
            </div>
            <div class="module-content">
              <ul class="feature-list">
                <li class="feature-item">
                  <i class="icon-check"></i>
                  <span>执法程序合规性审查</span>
                </li>
                <li class="feature-item">
                  <i class="icon-check"></i>
                  <span>执法投诉与举报处理</span>
                </li>
                <li class="feature-item">
                  <i class="icon-check"></i>
                  <span>执法质量评估与反馈</span>
                </li>
              </ul>
              <router-link to="/admin-law-enforcement/supervision" class="module-btn red-btn">
                进入管理
              </router-link>
            </div>
          </div>

          <!-- 资源信息模块 -->
          <div class="module-card teal-module">
            <div class="module-header">
              <i class="module-icon icon-resources"></i>
              <h2 class="module-title">资源信息</h2>
            </div>
            <div class="module-content">
              <ul class="feature-list">
                <li class="feature-item">
                  <i class="icon-check"></i>
                  <span>执法文书模板库</span>
                </li>
                <li class="feature-item">
                  <i class="icon-check"></i>
                  <span>法律法规数据库</span>
                </li>
                <li class="feature-item">
                  <i class="icon-check"></i>
                  <span>执法装备管理</span>
                </li>
              </ul>
              <router-link to="/admin-law-enforcement/resources" class="module-btn teal-btn">
                进入管理
              </router-link>
            </div>
          </div>
        </div>

        <!-- 最近活动区域 -->
        <div class="recent-activities">
          <h2 class="section-title">最近活动</h2>
          <div class="activity-list">
            <!-- 活动项1 -->
            <div class="activity-item">
              <div class="activity-icon blue-bg">
                <i class="icon-document"></i>
              </div>
              <div class="activity-content">
                <h3 class="activity-title">联合执法行动计划已更新</h3>
                <p class="activity-meta">执法协调科 更新于 2025-05-14 14:30</p>
              </div>
              <button class="detail-btn">查看详情</button>
            </div>

            <!-- 活动项2 -->
            <div class="activity-item">
              <div class="activity-icon green-bg">
                <i class="icon-list"></i>
              </div>
              <div class="activity-content">
                <h3 class="activity-title">5月份行政检查任务已分配</h3>
                <p class="activity-meta">检查管理科 更新于 2025-05-14 10:45</p>
              </div>
              <button class="detail-btn">查看详情</button>
            </div>

            <!-- 活动项3 -->
            <div class="activity-item">
              <div class="activity-icon purple-bg">
                <i class="icon-chart"></i>
              </div>
              <div class="activity-content">
                <h3 class="activity-title">第一季度执法数据统计报告生成</h3>
                <p class="activity-meta">数据分析组 更新于 2025-05-13 09:15</p>
              </div>
              <button class="detail-btn">查看详情</button>
            </div>
          </div>
        </div>

        <!-- 执法数据概览 -->
        <div class="data-overview">
          <h2 class="section-title">执法数据概览</h2>
          <div class="overview-cards">
            <div class="overview-card">
              <div class="overview-icon blue-bg">
                <i class="icon-case"></i>
              </div>
              <div class="overview-data">
                <span class="data-value">156</span>
                <span class="data-label">本月执法案件</span>
              </div>
            </div>
            <div class="overview-card">
              <div class="overview-icon green-bg">
                <i class="icon-check-circle"></i>
              </div>
              <div class="overview-data">
                <span class="data-value">132</span>
                <span class="data-label">已办结案件</span>
              </div>
            </div>
            <div class="overview-card">
              <div class="overview-icon orange-bg">
                <i class="icon-clock"></i>
              </div>
              <div class="overview-data">
                <span class="data-value">24</span>
                <span class="data-label">处理中案件</span>
              </div>
            </div>
            <div class="overview-card">
              <div class="overview-icon red-bg">
                <i class="icon-warning"></i>
              </div>
              <div class="overview-data">
                <span class="data-value">18</span>
                <span class="data-label">重大违法案件</span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </main>

    <!-- 页脚 -->
    <footer class="footer">
      <div class="container">
        <div class="footer-content">
          <p>版权所有 © 2025 下曲镇人民政府 行政执法办公室</p>
          <p>联系电话：0123-4567890 | 地址：XX省XX市XX县下曲镇政府大楼</p>
        </div>
      </div>
    </footer>
  </div>
</template>

<script setup>
import {  onMounted } from 'vue';

// 组件挂载后执行
onMounted(() => {
  console.log('行政执法办公室首页组件已挂载');
  // 这里可以添加数据获取、初始化等逻辑
});

// // 方法：查看活动详情
// const viewActivityDetail = (activityId) => {
//   console.log('查看活动详情:', activityId);
//   // 实际项目中可以导航到详情页或打开详情模态框
// };
</script>

<style scoped>
/* 全局样式 */
.government-portal {
  font-family: "Microsoft YaHei", "SimSun", sans-serif;
  color: #333;
  line-height: 1.5;
  background-color: #f5f5f5;
}

.container {
  width: 100%;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 15px;
}

/* 头部样式 */
.header {
  background-color: #fff;
  padding: 15px 0;
}

.header-container {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.logo-area {
  display: flex;
  align-items: center;
}

.emblem {
  width: 60px;
  height: 60px;
  margin-right: 15px;
}

.site-title {
  color: #d9251c;
  font-size: 28px;
  font-weight: bold;
  margin: 0;
}

.top-nav {
  display: flex;
  align-items: center;
}

.external-links {
  display: flex;
  list-style: none;
  padding: 0;
  margin: 0;
}

.external-links li {
  margin-left: 15px;
}

.external-links a {
  color: #666;
  text-decoration: none;
  font-size: 14px;
}

.external-links a:hover {
  color: #d9251c;
}

/* 主导航栏样式 */
.main-nav {
  background-color: #0e5bae;
  padding: 0;
}

.nav-links {
  display: flex;
  list-style: none;
  padding: 0;
  margin: 0;
}

.nav-links li {
  flex: 1;
  text-align: center;
}

.nav-links a {
  display: block;
  color: #fff;
  text-decoration: none;
  padding: 15px 0;
  font-size: 18px;
  font-weight: bold;
}

.nav-links a:hover, .nav-links a.active {
  background-color: #0a4a8e;
}

/* 系统标题栏样式 */
.system-header {
  background-color: #fff;
  padding: 10px 0;
  border-bottom: 1px solid #e0e0e0;
}

.system-header-container {
  display: flex;
  align-items: center;
}

.system-title {
  font-size: 18px;
  font-weight: bold;
  color: #333;
  padding-right: 20px;
  border-right: 1px solid #e0e0e0;
}

.office-title {
  font-size: 20px;
  font-weight: bold;
  color: #d9251c;
  margin-left: 20px;
  flex-grow: 1;
}

.search-user {
  display: flex;
  align-items: center;
}

.search-box {
  position: relative;
  margin-right: 20px;
}

.search-input {
  width: 200px;
  height: 32px;
  border: 1px solid #ddd;
  border-radius: 16px;
  padding: 0 35px 0 15px;
  font-size: 14px;
}

.search-btn {
  position: absolute;
  right: 5px;
  top: 50%;
  transform: translateY(-50%);
  background: none;
  border: none;
  cursor: pointer;
  color: #999;
}

.user-info {
  display: flex;
  align-items: center;
  color: #666;
  font-size: 14px;
}

.icon-user {
  margin-right: 5px;
}

/* 主要内容区域样式 */
.main-content {
  padding: 20px 0;
}

/* 功能模块样式 */
.module-row {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
  margin-bottom: 20px;
}

.module-card {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.module-header {
  display: flex;
  align-items: center;
  padding: 15px;
  border-bottom: 1px solid #f0f0f0;
}

.module-icon {
  width: 24px;
  height: 24px;
  margin-right: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 4px;
  color: #fff;
}

.module-title {
  margin: 0;
  font-size: 18px;
  font-weight: bold;
}

.module-content {
  padding: 15px;
}

.feature-list {
  list-style: none;
  padding: 0;
  margin: 0 0 20px 0;
}

.feature-item {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
  font-size: 14px;
}

.icon-check {
  color: #52c41a;
  margin-right: 8px;
}

.module-btn {
  display: block;
  width: 100%;
  padding: 10px 0;
  text-align: center;
  border-radius: 4px;
  color: #fff;
  text-decoration: none;
  font-size: 16px;
  font-weight: bold;
  transition: background-color 0.3s;
}

/* 模块颜色样式 */
.blue-module .module-icon {
  background-color: #1890ff;
}

.blue-btn {
  background-color: #1890ff;
}

.blue-btn:hover {
  background-color: #096dd9;
}

.purple-module .module-icon {
  background-color: #722ed1;
}

.purple-btn {
  background-color: #722ed1;
}

.purple-btn:hover {
  background-color: #5b21b6;
}

.green-module .module-icon {
  background-color: #52c41a;
}

.green-btn {
  background-color: #52c41a;
}

.green-btn:hover {
  background-color: #389e0d;
}

.orange-module .module-icon {
  background-color: #fa8c16;
}

.orange-btn {
  background-color: #fa8c16;
}

.orange-btn:hover {
  background-color: #d46b08;
}

.red-module .module-icon {
  background-color: #f5222d;
}

.red-btn {
  background-color: #f5222d;
}

.red-btn:hover {
  background-color: #cf1322;
}

.teal-module .module-icon {
  background-color: #13c2c2;
}

.teal-btn {
  background-color: #13c2c2;
}

.teal-btn:hover {
  background-color: #08979c;
}

/* 最近活动样式 */
.recent-activities {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
  margin-bottom: 20px;
}

.section-title {
  font-size: 18px;
  margin: 0 0 15px 0;
  color: #333;
  font-weight: bold;
}

.activity-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.activity-item {
  display: flex;
  align-items: center;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 4px;
}

.activity-icon {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
  color: #fff;
}

.blue-bg {
  background-color: #1890ff;
}

.green-bg {
  background-color: #52c41a;
}

.purple-bg {
  background-color: #722ed1;
}

.orange-bg {
  background-color: #fa8c16;
}

.red-bg {
  background-color: #f5222d;
}

.activity-content {
  flex-grow: 1;
}

.activity-title {
  margin: 0 0 5px 0;
  font-size: 16px;
  font-weight: bold;
}

.activity-meta {
  margin: 0;
  font-size: 12px;
  color: #999;
}

.detail-btn {
  padding: 5px 10px;
  background-color: #fff;
  border: 1px solid #d9d9d9;
  border-radius: 4px;
  color: #666;
  cursor: pointer;
  font-size: 14px;
}

.detail-btn:hover {
  color: #1890ff;
  border-color: #1890ff;
}

/* 执法数据概览样式 */
.data-overview {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
  margin-bottom: 20px;
}

.overview-cards {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 15px;
}

.overview-card {
  display: flex;
  align-items: center;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 4px;
}

.overview-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
  color: #fff;
  font-size: 24px;
}

.overview-data {
  display: flex;
  flex-direction: column;
}

.data-value {
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 5px;
}

.data-label {
  font-size: 14px;
  color: #666;
}

/* 页脚样式 */
.footer {
  background-color: #333;
  color: #fff;
  padding: 20px 0;
  margin-top: 20px;
}

.footer-content {
  text-align: center;
}

.footer-content p {
  margin: 5px 0;
  font-size: 14px;
}

/* 图标样式 */
.icon-search::before {
  content: "🔍";
}

.icon-user::before {
  content: "👤";
}

.icon-data::before {
  content: "📊";
}

.icon-coordination::before {
  content: "🤝";
}

.icon-inspection::before {
  content: "🔎";
}

.icon-training::before {
  content: "📚";
}

.icon-supervision::before {
  content: "⚖️";
}

.icon-resources::before {
  content: "📁";
}

.icon-check::before {
  content: "✓";
}

.icon-document::before {
  content: "📄";
}

.icon-list::before {
  content: "📋";
}

.icon-chart::before {
  content: "📈";
}

.icon-case::before {
  content: "📁";
}

.icon-check-circle::before {
  content: "✅";
}

.icon-clock::before {
  content: "⏱";
}

.icon-warning::before {
  content: "⚠️";
}

/* 响应式设计 */
@media (max-width: 992px) {
  .module-row {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .overview-cards {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .header-container {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .top-nav {
    margin-top: 10px;
    width: 100%;
  }
  
  .external-links {
    width: 100%;
    justify-content: space-between;
  }
  
  .nav-links {
    flex-wrap: wrap;
  }
  
  .nav-links li {
    flex: 0 0 50%;
  }
  
  .system-header-container {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .system-title {
    border-right: none;
    padding-right: 0;
    margin-bottom: 10px;
  }
  
  .office-title {
    margin-left: 0;
    margin-bottom: 10px;
  }
  
  .search-user {
    width: 100%;
    justify-content: space-between;
  }
  
  .search-box {
    margin-right: 0;
  }
  
  .search-input {
    width: 150px;
  }
}

@media (max-width: 576px) {
  .module-row {
    grid-template-columns: 1fr;
  }
  
  .overview-cards {
    grid-template-columns: 1fr;
  }
  
  .activity-item {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .activity-icon {
    margin-bottom: 10px;
  }
  
  .detail-btn {
    margin-top: 10px;
    align-self: flex-end;
  }
}
</style>