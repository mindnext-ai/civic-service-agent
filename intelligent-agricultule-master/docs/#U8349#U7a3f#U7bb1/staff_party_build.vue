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
        <div class="service-title">党建工作办公室</div>
        <div class="user-profile">
          <img src="/image/user-avatar.png" alt="用户头像" class="user-avatar" />
          <span class="user-name">{{ userName }}</span>
        </div>
      </div>
    </div>
    <!-- 二级导航栏 -->
    <div class="sub-nav">
      <div class="container">
        <ul class="sub-nav-links">
          <li><a href="#" class="active">职工工作台</a></li>
          <li><a href="#">党员管理</a></li>
          <li><a href="#">党建活动</a></li>
          <li><a href="#">学习教育</a></li>
          <li><a href="#">组织建设</a></li>
          <li><a href="#">资料中心</a></li>
        </ul>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <!-- 系统标题和搜索 -->
        <div class="system-header">
          <div class="system-title">
            <h2>党建工作办公室</h2>
            <div class="system-subtitle">{{ userPosition }}</div>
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
            <div class="overview-icon activity-icon">🎯</div>
            <div class="overview-content">
              <div class="overview-value">{{ workStats.upcomingActivities }}</div>
              <div class="overview-label">近期活动</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="overview-icon study-icon">📚</div>
            <div class="overview-content">
              <div class="overview-value">{{ workStats.studyMaterials }}</div>
              <div class="overview-label">学习资料</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="overview-icon member-icon">👥</div>
            <div class="overview-content">
              <div class="overview-value">{{ workStats.partyMembers }}</div>
              <div class="overview-label">党员总数</div>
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

        <!-- 近期党建活动和学习资料 -->
        <div class="dashboard-grid">
          <!-- 近期党建活动 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">近期党建活动</h3>
              <div class="panel-actions">
                <button class="view-all-btn" @click="navigateToActivities">查看全部</button>
              </div>
            </div>
            <div class="panel-body">
              <div v-if="partyActivities.length > 0" class="activity-list">
                <div v-for="(activity, index) in partyActivities" :key="index" class="activity-item">
                  <div class="activity-date">
                    <div class="date-day">{{ activity.day }}</div>
                    <div class="date-month">{{ activity.month }}</div>
                  </div>
                  <div class="activity-content">
                    <div class="activity-title">{{ activity.title }}</div>
                    <div class="activity-meta">
                      <span class="activity-time">{{ activity.time }}</span>
                      <span class="activity-location">{{ activity.location }}</span>
                      <span class="activity-type">{{ activity.type }}</span>
                    </div>
                  </div>
                  <div class="activity-actions">
                    <button class="btn-view" @click="viewActivityDetail(activity.id)">详情</button>
                    <button class="btn-register" @click="registerActivity(activity.id)" v-if="!activity.registered">报名</button>
                    <button class="btn-registered" v-if="activity.registered" disabled>已报名</button>
                  </div>
                </div>
              </div>
              <div v-else class="empty-state">
                <div class="empty-icon">🎯</div>
                <div class="empty-text">暂无近期活动</div>
              </div>
            </div>
          </div>

          <!-- 学习资料 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">学习资料</h3>
              <div class="panel-actions">
                <button class="view-all-btn" @click="navigateToStudyMaterials">查看全部</button>
              </div>
            </div>
            <div class="panel-body">
              <div v-if="studyMaterials.length > 0" class="study-list">
                <div v-for="(material, index) in studyMaterials" :key="index" class="study-item">
                  <div class="study-icon" :class="'study-' + material.type">
                    {{ getStudyIcon(material.type) }}
                  </div>
                  <div class="study-content">
                    <div class="study-title">{{ material.title }}</div>
                    <div class="study-meta">
                      <span class="study-time">{{ material.publishTime }}</span>
                      <span class="study-category">{{ material.category }}</span>
                    </div>
                  </div>
                  <div class="study-actions">
                    <button class="btn-view" @click="viewStudyMaterial(material.id)">学习</button>
                  </div>
                </div>
              </div>
              <div v-else class="empty-state">
                <div class="empty-icon">📚</div>
                <div class="empty-text">暂无学习资料</div>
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
            <div class="quick-action-card" @click="navigateToPartyMemberManagement">
              <div class="quick-action-icon member-manage-icon">👥</div>
              <div class="quick-action-text">党员管理</div>
            </div>
            <div class="quick-action-card" @click="navigateToActivityPlan">
              <div class="quick-action-icon activity-plan-icon">📅</div>
              <div class="quick-action-text">活动策划</div>
            </div>
            <div class="quick-action-card" @click="navigateToStudyPlan">
              <div class="quick-action-icon study-plan-icon">📚</div>
              <div class="quick-action-text">学习计划</div>
            </div>
            <div class="quick-action-card" @click="navigateToOrganizationConstruction">
              <div class="quick-action-icon organization-icon">🏢</div>
              <div class="quick-action-text">组织建设</div>
            </div>
            <div class="quick-action-card" @click="navigateToPartyFeeManagement">
              <div class="quick-action-icon fee-icon">💰</div>
              <div class="quick-action-text">党费管理</div>
            </div>
            <div class="quick-action-card" @click="navigateToStatistics">
              <div class="quick-action-icon statistics-icon">📊</div>
              <div class="quick-action-text">数据统计</div>
            </div>
          </div>
        </div>

        <!-- 党员发展情况 -->
        <div class="member-development">
          <div class="section-header">
            <h3>党员发展情况</h3>
          </div>
          <div class="member-stats">
            <div class="member-stat-card">
              <div class="stat-title">正式党员</div>
              <div class="stat-value">{{ memberStats.fullMembers }}</div>
              <div class="stat-chart">
                <div class="progress-bar">
                  <div class="progress-fill" :style="{ width: (memberStats.fullMembers / memberStats.total * 100) + '%' }"></div>
                </div>
              </div>
            </div>
            <div class="member-stat-card">
              <div class="stat-title">预备党员</div>
              <div class="stat-value">{{ memberStats.probationaryMembers }}</div>
              <div class="stat-chart">
                <div class="progress-bar">
                  <div class="progress-fill" :style="{ width: (memberStats.probationaryMembers / memberStats.total * 100) + '%' }"></div>
                </div>
              </div>
            </div>
            <div class="member-stat-card">
              <div class="stat-title">发展对象</div>
              <div class="stat-value">{{ memberStats.developmentTargets }}</div>
              <div class="stat-chart">
                <div class="progress-bar">
                  <div class="progress-fill" :style="{ width: (memberStats.developmentTargets / memberStats.total * 100) + '%' }"></div>
                </div>
              </div>
            </div>
            <div class="member-stat-card">
              <div class="stat-title">入党积极分子</div>
              <div class="stat-value">{{ memberStats.activeApplicants }}</div>
              <div class="stat-chart">
                <div class="progress-bar">
                  <div class="progress-fill" :style="{ width: (memberStats.activeApplicants / memberStats.total * 100) + '%' }"></div>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 最近活动 -->
        <div class="recent-activities">
          <div class="section-header">
            <h3>最近活动</h3>
          </div>
          <div class="activity-timeline">
            <div v-for="(activity, index) in recentActivities" :key="index" class="timeline-item">
              <div class="timeline-time">{{ activity.time }}</div>
              <div class="timeline-content">
                <div class="timeline-icon" :class="'timeline-' + activity.type">{{ getTimelineIcon(activity.type) }}</div>
                <div class="timeline-details">
                  <div class="timeline-title">{{ activity.title }}</div>
                  <div class="timeline-description">{{ activity.description }}</div>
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
const userName = ref('王建国');
const userPosition = ref('党建专员');

// 工作统计
const workStats = reactive({
  pendingTasks: 4,
  upcomingActivities: 3,
  studyMaterials: 8,
  partyMembers: 126
});

// 待办任务
const pendingTasks = ref([
  {
    id: 1,
    title: '2024年第二季度党建工作计划制定',
    deadline: '2024-05-25',
    from: '张书记',
    priority: 'high'
  },
  {
    id: 2,
    title: '党员发展对象材料审核',
    deadline: '2024-05-20',
    from: '组织委员',
    priority: 'medium'
  },
  {
    id: 3,
    title: '"学习强国"平台使用情况统计',
    deadline: '2024-05-22',
    from: '宣传委员',
    priority: 'medium'
  },
  {
    id: 4,
    title: '党费收缴情况汇总',
    deadline: '2024-05-30',
    from: '组织委员',
    priority: 'low'
  }
]);

// 通知公告
const notices = ref([
  {
    id: 1,
    title: '关于开展"学党史、强信念、跟党走"主题教育活动的通知',
    time: '2024-05-15 09:30',
    from: '镇党委办公室',
    type: 'notice'
  },
  {
    id: 2,
    title: '关于召开2024年第二季度党建工作推进会的通知',
    time: '2024-05-14 16:45',
    from: '镇党委办公室',
    type: 'urgent'
  },
  {
    id: 3,
    title: '关于做好党员发展工作的通知',
    time: '2024-05-13 11:20',
    from: '组织委员',
    type: 'announcement'
  }
]);

// 党建活动
const partyActivities = ref([
  {
    id: 1,
    title: '"学党史、强信念、跟党走"主题教育活动',
    day: '20',
    month: '5月',
    time: '09:00-11:30',
    location: '镇政府大会议室',
    type: '主题教育',
    registered: true
  },
  {
    id: 2,
    title: '党员志愿服务活动——"美丽乡村"环境整治',
    day: '25',
    month: '5月',
    time: '08:30-12:00',
    location: '东村村委会集合',
    type: '志愿服务',
    registered: false
  },
  {
    id: 3,
    title: '党的二十大精神学习交流会',
    day: '28',
    month: '5月',
    time: '14:00-16:00',
    location: '镇党委会议室',
    type: '学习交流',
    registered: false
  }
]);

// 学习资料
const studyMaterials = ref([
  {
    id: 1,
    title: '习近平新时代中国特色社会主义思想学习纲要',
    publishTime: '2024-05-15',
    category: '理论学习',
    type: 'document'
  },
  {
    id: 2,
    title: '党的二十大报告解读',
    publishTime: '2024-05-10',
    category: '重要文件',
    type: 'video'
  },
  {
    id: 3,
    title: '乡村振兴战略与基层党建工作',
    publishTime: '2024-05-08',
    category: '专题学习',
    type: 'course'
  },
  {
    id: 4,
    title: '党员干部廉洁自律准则学习材料',
    publishTime: '2024-05-05',
    category: '纪律教育',
    type: 'document'
  }
]);

// 党员发展情况
const memberStats = reactive({
  fullMembers: 98,
  probationaryMembers: 8,
  developmentTargets: 6,
  activeApplicants: 14,
  total: 126
});

// 最近活动
const recentActivities = ref([
  {
    time: '今天 14:30',
    title: '提交了工作报告',
    description: '您提交的"4月份党建工作总结"已送交张书记审阅',
    type: 'report'
  },
  {
    time: '今天 10:15',
    title: '参加了活动',
    description: '您参加了"党员先锋岗"表彰活动',
    type: 'activity'
  },
  {
    time: '昨天 16:40',
    title: '完成了学习',
    description: '您完成了"习近平新时代中国特色社会主义思想"专题学习',
    type: 'study'
  },
  {
    time: '昨天 09:05',
    title: '审核了材料',
    description: '您审核了李明同志的入党申请材料',
    type: 'review'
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

// 获取学习资料图标
const getStudyIcon = (type) => {
  const icons = {
    'document': '📄',
    'video': '🎬',
    'course': '📚',
    'audio': '🎧'
  };
  return icons[type] || '📄';
};

// 获取时间线图标
const getTimelineIcon = (type) => {
  const icons = {
    'report': '📝',
    'activity': '🎯',
    'study': '📚',
    'review': '✅',
    'meeting': '👥'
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

const navigateToActivities = () => {
  console.log('导航到党建活动页面');
  window.location.href = '/party-activities';
};

const navigateToStudyMaterials = () => {
  console.log('导航到学习资料页面');
  window.location.href = '/study-materials';
};

const navigateToPartyMemberManagement = () => {
  console.log('导航到党员管理页面');
  window.location.href = '/party-member-management';
};

const navigateToActivityPlan = () => {
  console.log('导航到活动策划页面');
  window.location.href = '/activity-plan';
};

const navigateToStudyPlan = () => {
  console.log('导航到学习计划页面');
  window.location.href = '/study-plan';
};

const navigateToOrganizationConstruction = () => {
  console.log('导航到组织建设页面');
  window.location.href = '/organization-construction';
};

const navigateToPartyFeeManagement = () => {
  console.log('导航到党费管理页面');
  window.location.href = '/party-fee-management';
};

const navigateToStatistics = () => {
  console.log('导航到数据统计页面');
  window.location.href = '/statistics';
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

// 活动操作
const viewActivityDetail = (activityId) => {
  console.log('查看活动详情:', activityId);
  // 实际应用中应该跳转到活动详情页
};

const registerActivity = (activityId) => {
  console.log('报名活动:', activityId);
  // 实际应用中应该更新活动报名状态
  const activity = partyActivities.value.find(a => a.id === activityId);
  if (activity) {
    activity.registered = true;
  }
};

// 学习资料操作
const viewStudyMaterial = (materialId) => {
  console.log('查看学习资料:', materialId);
  // 实际应用中应该跳转到学习资料详情页
};

// 生命周期钩子
onMounted(() => {
  console.log('党建工作办公室职工工作台组件已挂载');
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
  color: #d9251c;
}

.nav-links a.active {
  color: #d9251c;
  border-bottom: 3px solid #d9251c;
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
  color: #d9251c;
}

.sub-nav-links a.active {
  color: #d9251c;
  border-bottom: 2px solid #d9251c;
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
  background-color: #d9251c;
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

.activity-icon {
  background-color: #d9251c;
}

.study-icon {
  background-color: #1890ff;
}

.member-icon {
  background-color: #52c41a;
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
  background-color: #d9251c;
  border-radius: 2px;
}

.panel-actions {
  display: flex;
  align-items: center;
}

.view-all-btn {
  background: none;
  border: none;
  color: #d9251c;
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
  background-color: #d9251c;
  color: #fff;
  cursor: pointer;
  font-size: 14px;
  transition: background-color 0.3s ease;
}

.btn-start:hover {
  background-color: #c6231a;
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
  border: 1px solid #d9251c;
  border-radius: 4px;
  background-color: #fff;
  color: #d9251c;
  cursor: pointer;
  font-size: 14px;
  transition: all 0.3s ease;
}

.btn-view:hover {
  background-color: #d9251c;
  color: #fff;
}

/* 党建活动列表 */
.activity-list {
  display: flex;
  flex-direction: column;
}

.activity-item {
  display: flex;
  border-bottom: 1px solid #f0f0f0;
  padding: 15px 20px;
  transition: background-color 0.3s ease;
}

.activity-item:hover {
  background-color: #f9f9f9;
}

.activity-date {
  width: 60px;
  height: 60px;
  background-color: #d9251c;
  color: #fff;
  border-radius: 4px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
}

.date-day {
  font-size: 24px;
  font-weight: bold;
}

.date-month {
  font-size: 12px;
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
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.activity-type {
  background-color: #f9f0ff;
  color: #722ed1;
  padding: 2px 8px;
  border-radius: 10px;
}

.activity-actions {
  display: flex;
  align-items: center;
  gap: 10px;
}

.btn-register {
  height: 32px;
  padding: 0 15px;
  border: none;
  border-radius: 4px;
  background-color: #52c41a;
  color: #fff;
  cursor: pointer;
  font-size: 14px;
  transition: background-color 0.3s ease;
}

.btn-register:hover {
  background-color: #73d13d;
}

.btn-registered {
  height: 32px;
  padding: 0 15px;
  border: none;
  border-radius: 4px;
  background-color: #d9d9d9;
  color: #666;
  font-size: 14px;
  cursor: not-allowed;
}

/* 学习资料列表 */
.study-list {
  display: flex;
  flex-direction: column;
}

.study-item {
  display: flex;
  align-items: center;
  border-bottom: 1px solid #f0f0f0;
  padding: 15px 20px;
  transition: background-color 0.3s ease;
}

.study-item:hover {
  background-color: #f9f9f9;
}

.study-icon {
  width: 40px;
  height: 40px;
  border-radius: 4px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
  font-size: 20px;
  color: #fff;
}

.study-document {
  background-color: #1890ff;
}

.study-video {
  background-color: #fa8c16;
}

.study-course {
  background-color: #722ed1;
}

.study-audio {
  background-color: #13c2c2;
}

.study-content {
  flex: 1;
}

.study-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 5px;
}

.study-meta {
  font-size: 12px;
  color: #999;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.study-category {
  background-color: #e6f7ff;
  color: #1890ff;
  padding: 2px 8px;
  border-radius: 10px;
}

.study-actions {
  display: flex;
  align-items: center;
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
  background-color: #d9251c;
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

.member-manage-icon {
  background-color: #1890ff;
}

.activity-plan-icon {
  background-color: #d9251c;
}

.study-plan-icon {
  background-color: #722ed1;
}

.organization-icon {
  background-color: #fa8c16;
}

.fee-icon {
  background-color: #52c41a;
}

.statistics-icon {
  background-color: #13c2c2;
}

.quick-action-text {
  font-size: 14px;
  color: #333;
  text-align: center;
}

/* 党员发展情况 */
.member-development {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
  margin-bottom: 20px;
}

.member-stats {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.member-stat-card {
  padding: 15px;
  border-radius: 4px;
  background-color: #f9f9f9;
  transition: transform 0.3s ease;
}

.member-stat-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
}

.stat-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 10px;
  color: #333;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 10px;
  color: #d9251c;
}

.stat-chart {
  margin-top: 10px;
}

.progress-bar {
  height: 8px;
  background-color: #f0f0f0;
  border-radius: 4px;
  overflow: hidden;
}

.progress-fill {
  height: 100%;
  background-color: #d9251c;
  border-radius: 4px;
}

/* 最近活动 */
.recent-activities {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
  margin-bottom: 20px;
}

.activity-timeline {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.timeline-item {
  display: flex;
  align-items: flex-start;
  padding-bottom: 15px;
  border-bottom: 1px dashed #eee;
}

.timeline-item:last-child {
  border-bottom: none;
  padding-bottom: 0;
}

.timeline-time {
  width: 100px;
  font-size: 14px;
  color: #999;
  padding-top: 2px;
}

.timeline-content {
  flex: 1;
  display: flex;
  align-items: flex-start;
}

.timeline-icon {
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

.timeline-report {
  background-color: #1890ff;
}

.timeline-activity {
  background-color: #d9251c;
}

.timeline-study {
  background-color: #722ed1;
}

.timeline-review {
  background-color: #52c41a;
}

.timeline-meeting {
  background-color: #fa8c16;
}

.timeline-details {
  flex: 1;
}

.timeline-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 5px;
}

.timeline-description {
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

  .member-stats {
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

  .timeline-item {
    flex-direction: column;
  }

  .timeline-time {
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

  .member-stats {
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