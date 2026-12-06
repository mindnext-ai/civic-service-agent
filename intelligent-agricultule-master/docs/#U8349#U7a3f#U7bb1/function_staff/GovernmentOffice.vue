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
          <li><a href="#" class="active">首页</a></li>
          <li><a href="#">政务公开</a></li>
          <li><a href="#">镇村情况</a></li>
          <li><a href="#">工农服务</a></li>
          <li><a href="#">综合管理</a></li>
          <li><a href="#">乡村振兴</a></li>
        </ul>
      </div>
    </nav>

    <!-- 二级导航栏 -->
    <div class="sub-nav">
      <div class="container">
        <ul class="sub-nav-links">
          <li><a href="#" class="active">党政综合办公室</a></li>
          <li><a href="#">财政所</a></li>
          <li><a href="#">农业农村办</a></li>
          <li><a href="#">社会事务办</a></li>
          <li><a href="#">经济发展办</a></li>
          <li><a href="#">综合执法办</a></li>
          <li><a href="#">便民服务中心</a></li>
        </ul>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <!-- 系统标题和搜索 -->
        <div class="system-header">
          <div class="system-title">
            <h2>党政综合办公系统</h2>
            <div class="system-subtitle"></div>
          </div>
          <div class="search-area">
            <div class="search-box">
              <input type="text" placeholder="搜索功能..." class="search-input" />
              <button class="search-btn">
                <i class="search-icon">🔍</i>
              </button>
            </div>
            <div class="user-info">
              <i class="user-icon">👤</i>
              <span>李小明</span>
            </div>
          </div>
        </div>

        <!-- 功能模块区域 -->
        <div class="function-grid">
          <!-- 数据汇总与分发 -->
          <div class="function-card">
            <div class="function-header">
              <div class="function-icon data-icon">📊</div>
              <h3 class="function-title">数据汇总与分发</h3>
            </div>
            <ul class="function-list">
              <li><i class="check-icon">✓</i> 部门数据查询与汇总</li>
              <li><i class="check-icon">✓</i> 数据审核与分发</li>
              <li><i class="check-icon">✓</i> 数据统计与可视化</li>
            </ul>
            <button class="detail-btn data-btn" @click="navigateToDataAggregation">查看详情</button>
          </div>

          <!-- 文件管理 -->
          <div class="function-card">
            <div class="function-header">
              <div class="function-icon file-icon">📁</div>
              <h3 class="function-title">文件管理</h3>
            </div>
            <ul class="function-list">
              <li><i class="check-icon">✓</i> 公文收发与流转</li>
              <li><i class="check-icon">✓</i> 文件归档与检索</li>
              <li><i class="check-icon">✓</i> 重要文件跟踪</li>
            </ul>
            <button class="detail-btn file-btn">查看详情</button>
          </div>

          <!-- 会议管理 -->
          <div class="function-card">
            <div class="function-header">
              <div class="function-icon meeting-icon">🗓️</div>
              <h3 class="function-title">会议管理</h3>
            </div>
            <ul class="function-list">
              <li><i class="check-icon">✓</i> 会议室预约</li>
              <li><i class="check-icon">✓</i> 会议通知与记录</li>
              <li><i class="check-icon">✓</i> 会议决议跟踪</li>
            </ul>
            <button class="detail-btn meeting-btn">查看详情</button>
          </div>

          <!-- 任务工单管理 -->
          <div class="function-card">
            <div class="function-header">
              <div class="function-icon task-icon">📋</div>
              <h3 class="function-title">任务工单管理</h3>
            </div>
            <ul class="function-list">
              <li><i class="check-icon">✓</i> 任务分配与跟踪</li>
              <li><i class="check-icon">✓</i> 工作进度监控</li>
              <li><i class="check-icon">✓</i> 工作绩效评估</li>
            </ul>
            <button class="detail-btn task-btn">查看详情</button>
          </div>

          <!-- 人事管理 -->
          <div class="function-card">
            <div class="function-header">
              <div class="function-icon hr-icon">👥</div>
              <h3 class="function-title">人事管理</h3>
            </div>
            <ul class="function-list">
              <li><i class="check-icon">✓</i> 人员信息管理</li>
              <li><i class="check-icon">✓</i> 考勤与请假管理</li>
              <li><i class="check-icon">✓</i> 绩效考核</li>
            </ul>
            <button class="detail-btn hr-btn">查看详情</button>
          </div>

          <!-- 督查督办 -->
          <div class="function-card">
            <div class="function-header">
              <div class="function-icon supervision-icon">🔍</div>
              <h3 class="function-title">督查督办</h3>
            </div>
            <ul class="function-list">
              <li><i class="check-icon">✓</i> 重点工作督查</li>
              <li><i class="check-icon">✓</i> 问题跟踪与整改</li>
              <li><i class="check-icon">✓</i> 督办结果反馈</li>
            </ul>
            <button class="detail-btn supervision-btn">查看详情</button>
          </div>
        </div>

        <!-- 最近活动 -->
        <div class="recent-activities">
          <div class="section-header">
            <h3>最近活动</h3>
          </div>
          <div class="activity-list">
            <div class="activity-item">
              <div class="activity-icon data-icon">📊</div>
              <div class="activity-content">
                <div class="activity-title">第一季度经济数据汇总已完成</div>
                <div class="activity-meta">
                  <span class="activity-user">张主任</span>
                  <span class="activity-time">更新于: 2024-05-15 14:30</span>
                </div>
              </div>
              <button class="view-btn">查看详情</button>
            </div>

            <div class="activity-item">
              <div class="activity-icon task-icon">📋</div>
              <div class="activity-content">
                <div class="activity-title">乡村振兴项目进度更新</div>
                <div class="activity-meta">
                  <span class="activity-user">李科长</span>
                  <span class="activity-time">更新于: 2024-05-14 16:45</span>
                </div>
              </div>
              <button class="view-btn">查看详情</button>
            </div>

            <div class="activity-item">
              <div class="activity-icon meeting-icon">🗓️</div>
              <div class="activity-content">
                <div class="activity-title">镇政府工作例会通知</div>
                <div class="activity-meta">
                  <span class="activity-user">王秘书</span>
                  <span class="activity-time">更新于: 2024-05-13 09:15</span>
                </div>
              </div>
              <button class="view-btn">查看详情</button>
            </div>
          </div>
        </div>

        <!-- 工作统计 -->
        <div class="work-statistics">
          <div class="section-header">
            <h3>工作统计</h3>
          </div>
          <div class="statistics-grid">
            <div class="statistic-card">
              <div class="statistic-value">156</div>
              <div class="statistic-label">本月收文数量</div>
              <div class="statistic-trend up">
                <span class="trend-icon">↑</span>
                <span class="trend-value">12%</span>
              </div>
            </div>

            <div class="statistic-card">
              <div class="statistic-value">98</div>
              <div class="statistic-label">本月发文数量</div>
              <div class="statistic-trend up">
                <span class="trend-icon">↑</span>
                <span class="trend-value">5%</span>
              </div>
            </div>

            <div class="statistic-card">
              <div class="statistic-value">45</div>
              <div class="statistic-label">待办任务</div>
              <div class="statistic-trend down">
                <span class="trend-icon">↓</span>
                <span class="trend-value">8%</span>
              </div>
            </div>

            <div class="statistic-card">
              <div class="statistic-value">23</div>
              <div class="statistic-label">本周会议</div>
              <div class="statistic-trend up">
                <span class="trend-icon">↑</span>
                <span class="trend-value">15%</span>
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
          <div class="footer-info">
            <p>下曲镇人民政府 © 2024 版权所有</p>
            <p>地址：XX省XX市XX县下曲镇政府大楼 | 联系电话：0123-4567890</p>
          </div>
          <div class="footer-links">
            <a href="#">网站地图</a>
            <a href="#">使用帮助</a>
            <a href="#">联系我们</a>
          </div>
        </div>
      </div>
    </footer>
  </div>
</template>

<script setup>
import {  onMounted } from 'vue';

// 导航到数据汇总与分发页面
const navigateToDataAggregation = () => {
  // 实际应用中应该使用路由导航
  console.log('导航到数据汇总与分发页面');
  window.location.href = '/data-aggregation';
};

// 生命周期钩子
onMounted(() => {
  console.log('党政综合办公室首页组件已挂载');
});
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

/* 二级导航栏样式 */
.sub-nav {
  background-color: #f0f2f5;
  border-bottom: 1px solid #e0e0e0;
}

.sub-nav-links {
  display: flex;
  list-style: none;
  padding: 0;
  margin: 0;
  overflow-x: auto;
}

.sub-nav-links li {
  flex: 0 0 auto;
}

.sub-nav-links a {
  display: block;
  color: #333;
  text-decoration: none;
  padding: 12px 20px;
  font-size: 16px;
  white-space: nowrap;
}

.sub-nav-links a:hover, .sub-nav-links a.active {
  color: #0e5bae;
  border-bottom: 2px solid #0e5bae;
}

/* 主要内容区域样式 */
.main-content {
  padding: 20px 0;
}

/* 系统标题和搜索区域 */
.system-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.system-title {
  display: flex;
  align-items: baseline;
}

.system-title h2 {
  font-size: 24px;
  color: #333;
  margin: 0;
  margin-right: 15px;
}

.system-subtitle {
  color: #d9251c;
  font-size: 18px;
  font-weight: bold;
}

.search-area {
  display: flex;
  align-items: center;
}

.search-box {
  display: flex;
  margin-right: 20px;
}

.search-input {
  width: 200px;
  height: 36px;
  border: 1px solid #ddd;
  border-radius: 4px 0 0 4px;
  padding: 0 10px;
  font-size: 14px;
}

.search-btn {
  height: 36px;
  width: 36px;
  border: none;
  border-radius: 0 4px 4px 0;
  background-color: #1890ff;
  color: #fff;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
}

.user-info {
  display: flex;
  align-items: center;
  font-size: 14px;
}

.user-icon {
  margin-right: 5px;
}

/* 功能模块网格 */
.function-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
  margin-bottom: 30px;
}

.function-card {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
  display: flex;
  flex-direction: column;
}

.function-header {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}

.function-icon {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 10px;
  font-size: 20px;
}

.data-icon {
  background-color: #e6f7ff;
  color: #1890ff;
}

.file-icon {
  background-color: #f6ffed;
  color: #52c41a;
}

.meeting-icon {
  background-color: #fff7e6;
  color: #fa8c16;
}

.task-icon {
  background-color: #f9f0ff;
  color: #722ed1;
}

.hr-icon {
  background-color: #fcf4f6;
  color: #eb2f96;
}

.supervision-icon {
  background-color: #f4f4f4;
  color: #595959;
}

.function-title {
  font-size: 18px;
  margin: 0;
  color: #333;
}

.function-list {
  list-style: none;
  padding: 0;
  margin: 0 0 20px 0;
  flex: 1;
}

.function-list li {
  margin-bottom: 10px;
  display: flex;
  align-items: center;
  font-size: 14px;
}

.check-icon {
  color: #52c41a;
  margin-right: 8px;
}

.detail-btn {
  height: 36px;
  border: none;
  border-radius: 4px;
  color: #fff;
  cursor: pointer;
  font-size: 14px;
  font-weight: bold;
}

.data-btn {
  background-color: #1890ff;
}

.file-btn {
  background-color: #52c41a;
}

.meeting-btn {
  background-color: #fa8c16;
}

.task-btn {
  background-color: #722ed1;
}

.hr-btn {
  background-color: #eb2f96;
}

.supervision-btn {
  background-color: #595959;
}

/* 最近活动样式 */
.recent-activities {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
  margin-bottom: 30px;
}

.section-header {
  margin-bottom: 20px;
  border-bottom: 1px solid #f0f0f0;
  padding-bottom: 10px;
}

.section-header h3 {
  font-size: 18px;
  margin: 0;
  color: #333;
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
  border: 1px solid #f0f0f0;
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
  font-size: 20px;
}

.activity-content {
  flex: 1;
}

.activity-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 5px;
}

.activity-meta {
  font-size: 12px;
  color: #999;
}

.activity-user {
  font-weight: bold;
  margin-right: 10px;
}

.view-btn {
  height: 32px;
  padding: 0 15px;
  border: 1px solid #ddd;
  border-radius: 4px;
  background-color: #fff;
  color: #666;
  cursor: pointer;
  font-size: 14px;
}

.view-btn:hover {
  color: #1890ff;
  border-color: #1890ff;
}

/* 工作统计样式 */
.work-statistics {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
  margin-bottom: 30px;
}

.statistics-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.statistic-card {
  text-align: center;
  padding: 15px;
  border: 1px solid #f0f0f0;
  border-radius: 4px;
}

.statistic-value {
  font-size: 28px;
  font-weight: bold;
  color: #333;
  margin-bottom: 5px;
}

.statistic-label {
  font-size: 14px;
  color: #666;
  margin-bottom: 10px;
}

.statistic-trend {
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
}

.trend-icon {
  margin-right: 5px;
}

.up {
  color: #52c41a;
}

.down {
  color: #f5222d;
}

/* 页脚样式 */
.footer {
  background-color: #001529;
  color: #fff;
  padding: 20px 0;
}

.footer-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.footer-info p {
  margin: 5px 0;
  font-size: 14px;
  color: rgba(255, 255, 255, 0.65);
}

.footer-links {
  display: flex;
  gap: 20px;
}

.footer-links a {
  color: rgba(255, 255, 255, 0.65);
  text-decoration: none;
  font-size: 14px;
}

.footer-links a:hover {
  color: #fff;
}

/* 响应式设计 */
@media (max-width: 992px) {
  .function-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .statistics-grid {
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

  .system-header {
    flex-direction: column;
    align-items: flex-start;
  }

  .search-area {
    margin-top: 15px;
    width: 100%;
  }

  .search-box {
    flex: 1;
  }

  .search-input {
    width: 100%;
  }

  .activity-item {
    flex-direction: column;
    align-items: flex-start;
  }

  .activity-icon {
    margin-bottom: 10px;
  }

  .activity-content {
    margin-bottom: 10px;
    width: 100%;
  }

  .view-btn {
    width: 100%;
  }

  .footer-content {
    flex-direction: column;
    text-align: center;
  }

  .footer-links {
    margin-top: 15px;
  }
}

@media (max-width: 576px) {
  .function-grid {
    grid-template-columns: 1fr;
  }

  .statistics-grid {
    grid-template-columns: 1fr;
  }

  .nav-links {
    flex-wrap: wrap;
  }

  .nav-links li {
    flex: 0 0 50%;
  }
}
</style>