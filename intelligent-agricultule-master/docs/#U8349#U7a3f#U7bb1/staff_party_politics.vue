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

    <!-- 服务中心标题栏 -->
    <div class="service-center-banner">
      <div class="container">
        <div class="service-title">党政综合办公室</div>
        <div class="user-profile">
          <img src="/image/user-avatar.png" alt="用户头像" class="user-avatar" />
          <span class="user-name">{{ userName }}</span>
        </div>
      </div>
    </div>

    <!-- 导航栏 -->
    <div class="sub-nav">
      <div class="container">
        <ul class="sub-nav-links">
          <li><a href="#" class="active">职工工作台</a></li>
          <li><a href="#">个人事务</a></li>
          <li><a href="#">工作日志</a></li>
          <li><a href="#">资料中心</a></li>
          <li><a href="#">通知公告</a></li>
        </ul>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <!-- 系统标题和搜索 -->
        <div class="system-header">
          <div class="system-title">
            <h2>职工工作台</h2>
            <div class="system-subtitle">{{ userDepartment }}</div>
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
              <span>{{ userName }}</span>
            </div>
          </div>
        </div>

        <!-- 工作概览 -->
        <div class="work-overview">
          <div class="overview-card">
            <div class="overview-icon pending-icon">📋</div>
            <div class="overview-content">
              <div class="overview-value">{{ workStats.pendingTasks }}</div>
              <div class="overview-label">待办任务</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="overview-icon progress-icon">🔄</div>
            <div class="overview-content">
              <div class="overview-value">{{ workStats.inProgressTasks }}</div>
              <div class="overview-label">进行中任务</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="overview-icon completed-icon">✅</div>
            <div class="overview-content">
              <div class="overview-value">{{ workStats.completedTasks }}</div>
              <div class="overview-label">已完成任务</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="overview-icon approval-icon">⏳</div>
            <div class="overview-content">
              <div class="overview-value">{{ workStats.pendingApprovals }}</div>
              <div class="overview-label">待审批申请</div>
            </div>
          </div>
        </div>

        <!-- 待办任务和通知 -->
        <div class="dashboard-grid">
          <!-- 待办任务 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">待办任务</h3>
              <div class="panel-actions">
                <button class="view-all-btn" @click="navigateToTaskList">查看全部</button>
              </div>
            </div>
            <div class="panel-body">
              <div v-if="pendingTasks.length > 0" class="task-list">
                <div v-for="(task, index) in pendingTasks" :key="index" class="task-item">
                  <div class="task-priority" :class="'priority-' + task.priority"></div>
                  <div class="task-content">
                    <div class="task-title">{{ task.title }}</div>
                    <div class="task-meta">
                      <span class="task-deadline">截止日期: {{ task.deadline }}</span>
                      <span class="task-from">来自: {{ task.from }}</span>
                    </div>
                  </div>
                  <div class="task-actions">
                    <button class="btn-start" @click="startTask(task.id)">开始处理</button>
                  </div>
                </div>
              </div>
              <div v-else class="empty-state">
                <div class="empty-icon">🎉</div>
                <div class="empty-text">暂无待办任务</div>
              </div>
            </div>
          </div>

          <!-- 通知公告 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">通知公告</h3>
              <div class="panel-actions">
                <button class="view-all-btn" @click="navigateToNotices">查看全部</button>
              </div>
            </div>
            <div class="panel-body">
              <div v-if="notices.length > 0" class="notice-list">
                <div v-for="(notice, index) in notices" :key="index" class="notice-item">
                  <div class="notice-badge" :class="'notice-' + notice.type">{{ getNoticeTypeText(notice.type) }}</div>
                  <div class="notice-content">
                    <div class="notice-title">{{ notice.title }}</div>
                    <div class="notice-meta">
                      <span class="notice-time">{{ notice.time }}</span>
                      <span class="notice-from">{{ notice.from }}</span>
                    </div>
                  </div>
                  <div class="notice-actions">
                    <button class="btn-view" @click="viewNotice(notice.id)">查看</button>
                  </div>
                </div>
              </div>
              <div v-else class="empty-state">
                <div class="empty-icon">📭</div>
                <div class="empty-text">暂无通知公告</div>
              </div>
            </div>
          </div>
        </div>

        <!-- 快捷功能 -->
        <div class="quick-actions">
          <div class="section-header">
            <h3>快捷功能</h3>
          </div>
          <div class="quick-actions-grid">
            <div class="quick-action-card" @click="navigateToNewApplication">
              <div class="quick-action-icon application-icon">📝</div>
              <div class="quick-action-text">提交申请</div>
            </div>
            <div class="quick-action-card" @click="navigateToDataSubmission">
              <div class="quick-action-icon data-icon">📊</div>
              <div class="quick-action-text">数据提交</div>
            </div>
            <div class="quick-action-card" @click="navigateToMeetingReservation">
              <div class="quick-action-icon meeting-icon">🗓️</div>
              <div class="quick-action-text">会议预约</div>
            </div>
            <div class="quick-action-card" @click="navigateToFileManagement">
              <div class="quick-action-icon file-icon">📁</div>
              <div class="quick-action-text">文件管理</div>
            </div>
            <div class="quick-action-card" @click="navigateToAttendance">
              <div class="quick-action-icon attendance-icon">⏱️</div>
              <div class="quick-action-text">考勤打卡</div>
            </div>
            <div class="quick-action-card" @click="navigateToWorkLog">
              <div class="quick-action-icon log-icon">📔</div>
              <div class="quick-action-text">工作日志</div>
            </div>
          </div>
        </div>

        <!-- 最近活动 -->
        <div class="recent-activities">
          <div class="section-header">
            <h3>最近活动</h3>
          </div>
          <div class="activity-list">
            <div v-for="(activity, index) in recentActivities" :key="index" class="activity-item">
              <div class="activity-time">{{ activity.time }}</div>
              <div class="activity-content">
                <div class="activity-icon" :class="'activity-' + activity.type">{{ getActivityIcon(activity.type) }}</div>
                <div class="activity-details">
                  <div class="activity-title">{{ activity.title }}</div>
                  <div class="activity-description">{{ activity.description }}</div>
                </div>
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
import { ref, reactive, onMounted } from 'vue';

// 用户信息
const userName = ref('张经理');
const userDepartment = ref('社会事务办');

// 工作统计
const workStats = reactive({
  pendingTasks: 5,
  inProgressTasks: 3,
  completedTasks: 12,
  pendingApprovals: 2
});

// 待办任务
const pendingTasks = ref([
  {
    id: 1,
    title: '第一季度社会事务数据汇总',
    deadline: '2024-05-20',
    from: '李主任',
    priority: 'high'
  },
  {
    id: 2,
    title: '镇政府工作例会会议纪要整理',
    deadline: '2024-05-18',
    from: '王秘书',
    priority: 'medium'
  },
  {
    id: 3,
    title: '东村民生问题调研报告',
    deadline: '2024-05-25',
    from: '陈主任',
    priority: 'medium'
  }
]);

// 通知公告
const notices = ref([
  {
    id: 1,
    title: '关于开展2024年第二季度工作计划制定的通知',
    time: '2024-05-15 09:30',
    from: '党政办公室',
    type: 'notice'
  },
  {
    id: 2,
    title: '关于加强信息安全管理的紧急通知',
    time: '2024-05-14 16:45',
    from: '综合执法办',
    type: 'urgent'
  },
  {
    id: 3,
    title: '2024年端午节放假安排',
    time: '2024-05-13 11:20',
    from: '人事科',
    type: 'announcement'
  }
]);

// 最近活动
const recentActivities = ref([
  {
    time: '今天 14:30',
    title: '提交了申请',
    description: '您提交的"外出调研申请"已送交李主任审批',
    type: 'application'
  },
  {
    time: '今天 10:15',
    title: '完成了任务',
    description: '您已完成"西村民生问题调研报告"任务',
    type: 'task'
  },
  {
    time: '昨天 16:40',
    title: '收到了通知',
    description: '您收到了"关于加强信息安全管理的紧急通知"',
    type: 'notice'
  },
  {
    time: '昨天 09:05',
    title: '参加了会议',
    description: '您参加了"社会事务办工作例会"',
    type: 'meeting'
  }
]);

// 获取通知类型文本
const getNoticeTypeText = (type) => {
  const types = {
    'notice': '通知',
    'urgent': '紧急',
    'announcement': '公告'
  };
  return types[type] || '通知';
};

// 获取活动图标
const getActivityIcon = (type) => {
  const icons = {
    'application': '📝',
    'task': '✅',
    'notice': '📢',
    'meeting': '👥',
    'data': '📊',
    'file': '📁'
  };
  return icons[type] || '📌';
};

// 导航方法
const navigateToTaskList = () => {
  console.log('导航到任务列表页面');
  window.location.href = '/task-list';
};

const navigateToNotices = () => {
  console.log('导航到通知公告页面');
  window.location.href = '/notices';
};

const navigateToNewApplication = () => {
  console.log('导航到提交申请页面');
  window.location.href = '/new-application';
};

const navigateToDataSubmission = () => {
  console.log('导航到数据提交页面');
  window.location.href = '/data-submission';
};

const navigateToMeetingReservation = () => {
  console.log('导航到会议预约页面');
  window.location.href = '/meeting-reservation';
};

const navigateToFileManagement = () => {
  console.log('导航到文件管理页面');
  window.location.href = '/file-management';
};

const navigateToAttendance = () => {
  console.log('导航到考勤打卡页面');
  window.location.href = '/attendance';
};

const navigateToWorkLog = () => {
  console.log('导航到工作日志页面');
  window.location.href = '/work-log';
};

// 任务操作
const startTask = (taskId) => {
  console.log('开始处理任务:', taskId);
  // 实际应用中应该更新任务状态并跳转到任务详情页
};

// 查看通知
const viewNotice = (noticeId) => {
  console.log('查看通知:', noticeId);
  // 实际应用中应该跳转到通知详情页
};

// 生命周期钩子
onMounted(() => {
  console.log('职工工作台组件已挂载');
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
  padding: 10px 0;
  border-bottom: 1px solid #e0e0e0;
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
  width: 40px;
  height: 40px;
  margin-right: 10px;
}

.site-title {
  color: #d9251c;
  font-size: 24px;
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

/* 服务中心标题栏 */
.service-center-banner {
  background: linear-gradient(to right, #0e5bae, #1e88e5);
  color: #fff;
  padding: 15px 0;
}

.service-center-banner .container {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.service-title {
  font-size: 20px;
  font-weight: bold;
}

.user-profile {
  display: flex;
  align-items: center;
}

.user-avatar {
  width: 24px;
  height: 24px;
  border-radius: 50%;
  margin-right: 8px;
  background-color: #fff;
}

.user-name {
  font-size: 14px;
}

/* 主导航栏样式 */
.main-nav {
  background-color: #f0f2f5;
  border-bottom: 1px solid #e0e0e0;
}

.nav-links {
  display: flex;
  list-style: none;
  padding: 0;
  margin: 0;
}

.nav-links li {
  margin-right: 5px;
}

.nav-links a {
  display: block;
  color: #333;
  text-decoration: none;
  padding: 12px 20px;
  font-size: 16px;
  border-bottom: 3px solid transparent;
}

.nav-links a:hover {
  color: #0e5bae;
}

.nav-links a.active {
  color: #0e5bae;
  border-bottom: 3px solid #0e5bae;
  font-weight: bold;
}

/* 二级导航栏样式 */
.sub-nav {
  background-color: #fff;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  margin-bottom: 20px;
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
  border-bottom: 2px solid transparent;
}

.sub-nav-links a:hover {
  color: #0e5bae;
}

.sub-nav-links a.active {
  color: #0e5bae;
  border-bottom: 2px solid #0e5bae;
  font-weight: bold;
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
  background-color: #fff;
  padding: 15px 20px;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}

.system-title {
  display: flex;
  align-items: baseline;
}

.system-title h2 {
  font-size: 22px;
  color: #333;
  margin: 0;
  margin-right: 15px;
}

.system-subtitle {
  color: #d9251c;
  font-size: 16px;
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
  background-color: #f9f9f9;
  padding: 5px 10px;
  border-radius: 4px;
}

.user-icon {
  margin-right: 5px;
}

/* 工作概览样式 */
.work-overview {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
  margin-bottom: 20px;
}

.overview-card {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 15px;
  display: flex;
  align-items: center;
  transition: transform 0.3s ease;
}

.overview-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
}

.overview-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
  font-size: 24px;
  color: #fff;
}

.pending-icon {
  background-color: #faad14;
}

.progress-icon {
  background-color: #1890ff;
}

.completed-icon {
  background-color: #52c41a;
}

.approval-icon {
  background-color: #722ed1;
}

.overview-content {
  flex: 1;
}

.overview-value {
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 5px;
}

.overview-label {
  font-size: 14px;
  color: #666;
}

/* 仪表盘网格 */
.dashboard-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
  margin-bottom: 20px;
}

.dashboard-panel {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.panel-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 20px;
  border-bottom: 1px solid #f0f0f0;
  background-color: #fafafa;
}

.panel-title {
  font-size: 18px;
  margin: 0;
  color: #333;
  position: relative;
  padding-left: 12px;
}

.panel-title::before {
  content: "";
  position: absolute;
  left: 0;
  top: 50%;
  transform: translateY(-50%);
  width: 4px;
  height: 16px;
  background-color: #1890ff;
  border-radius: 2px;
}

.panel-actions {
  display: flex;
  align-items: center;
}

.view-all-btn {
  background: none;
  border: none;
  color: #1890ff;
  cursor: pointer;
  font-size: 14px;
}

.view-all-btn:hover {
  text-decoration: underline;
}

.panel-body {
  padding: 0;
  height: 300px;
  overflow-y: auto;
}

/* 待办任务列表 */
.task-list {
  display: flex;
  flex-direction: column;
}

.task-item {
  display: flex;
  border-bottom: 1px solid #f0f0f0;
  padding: 15px 20px;
  transition: background-color 0.3s ease;
}

.task-item:hover {
  background-color: #f9f9f9;
}

.task-priority {
  width: 4px;
  margin-right: 15px;
  border-radius: 2px;
}

.priority-high {
  background-color: #f5222d;
}

.priority-medium {
  background-color: #faad14;
}

.priority-low {
  background-color: #52c41a;
}

.task-content {
  flex: 1;
}

.task-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 5px;
}

.task-meta {
  font-size: 12px;
  color: #999;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.task-actions {
  display: flex;
  align-items: center;
}

.btn-start {
  height: 32px;
  padding: 0 15px;
  border: none;
  border-radius: 4px;
  background-color: #1890ff;
  color: #fff;
  cursor: pointer;
  font-size: 14px;
  transition: background-color 0.3s ease;
}

.btn-start:hover {
  background-color: #40a9ff;
}

/* 通知公告列表 */
.notice-list {
  display: flex;
  flex-direction: column;
}

.notice-item {
  display: flex;
  border-bottom: 1px solid #f0f0f0;
  padding: 15px 20px;
  transition: background-color 0.3s ease;
}

.notice-item:hover {
  background-color: #f9f9f9;
}

.notice-badge {
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
  color: #fff;
  height: fit-content;
  margin-right: 15px;
}

.notice-notice {
  background-color: #1890ff;
}

.notice-urgent {
  background-color: #f5222d;
}

.notice-announcement {
  background-color: #52c41a;
}

.notice-content {
  flex: 1;
}

.notice-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 5px;
}

.notice-meta {
  font-size: 12px;
  color: #999;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.notice-actions {
  display: flex;
  align-items: center;
}

.btn-view {
  height: 32px;
  padding: 0 15px;
  border: 1px solid #1890ff;
  border-radius: 4px;
  background-color: #fff;
  color: #1890ff;
  cursor: pointer;
  font-size: 14px;
  transition: all 0.3s ease;
}

.btn-view:hover {
  background-color: #1890ff;
  color: #fff;
}

/* 空状态 */
.empty-state {
  height: 100%;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

.empty-icon {
  font-size: 48px;
  margin-bottom: 10px;
}

.empty-text {
  font-size: 16px;
  color: #999;
}

/* 快捷功能 */
.section-header {
  margin-bottom: 15px;
  border-bottom: 1px solid #f0f0f0;
  padding-bottom: 10px;
}

.section-header h3 {
  font-size: 18px;
  margin: 0;
  color: #333;
  position: relative;
  padding-left: 12px;
}

.section-header h3::before {
  content: "";
  position: absolute;
  left: 0;
  top: 50%;
  transform: translateY(-50%);
  width: 4px;
  height: 16px;
  background-color: #1890ff;
  border-radius: 2px;
}

.quick-actions {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
  margin-bottom: 20px;
}

.quick-actions-grid {
  display: grid;
  grid-template-columns: repeat(6, 1fr);
  gap: 15px;
}

.quick-action-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 15px;
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.quick-action-card:hover {
  background-color: #f0f2f5;
  transform: translateY(-5px);
}

.quick-action-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 10px;
  font-size: 24px;
  color: #fff;
  transition: transform 0.3s ease;
}

.quick-action-card:hover .quick-action-icon {
  transform: scale(1.1);
}

.application-icon {
  background-color: #1890ff;
}

.data-icon {
  background-color: #52c41a;
}

.meeting-icon {
  background-color: #fa8c16;
}

.file-icon {
  background-color: #722ed1;
}

.attendance-icon {
  background-color: #eb2f96;
}

.log-icon {
  background-color: #13c2c2;
}

.quick-action-text {
  font-size: 14px;
  color: #333;
  text-align: center;
}

/* 最近活动 */
.recent-activities {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
  margin-bottom: 20px;
}

.activity-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.activity-item {
  display: flex;
  align-items: flex-start;
  padding-bottom: 15px;
  border-bottom: 1px dashed #eee;
}

.activity-item:last-child {
  border-bottom: none;
  padding-bottom: 0;
}

.activity-time {
  width: 100px;
  font-size: 14px;
  color: #999;
  padding-top: 2px;
}

.activity-content {
  flex: 1;
  display: flex;
  align-items: flex-start;
}

.activity-icon {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
  font-size: 18px;
  color: #fff;
}

.activity-application {
  background-color: #1890ff;
}

.activity-task {
  background-color: #52c41a;
}

.activity-notice {
  background-color: #fa8c16;
}

.activity-meeting {
  background-color: #722ed1;
}

.activity-data {
  background-color: #eb2f96;
}

.activity-file {
  background-color: #13c2c2;
}

.activity-details {
  flex: 1;
}

.activity-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 5px;
}

.activity-description {
  font-size: 14px;
  color: #666;
}

/* 页脚样式 */
.footer {
  background-color: #001529;
  color: #fff;
  padding: 20px 0;
  margin-top: 20px;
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
  .work-overview {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .dashboard-grid {
    grid-template-columns: 1fr;
  }
  
  .quick-actions-grid {
    grid-template-columns: repeat(3, 1fr);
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

  .service-center-banner .container {
    flex-direction: column;
    align-items: flex-start;
  }

  .user-profile {
    margin-top: 10px;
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
  
  .quick-actions-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .activity-item {
    flex-direction: column;
  }
  
  .activity-time {
    width: 100%;
    margin-bottom: 5px;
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
  .work-overview {
    grid-template-columns: 1fr;
  }
  
  .quick-actions-grid {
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