<template>
  <div class="law-enforcement-office">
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
        <div class="service-title">行政执法办公室</div>
        <div class="user-profile">
          <img src="/image/user-avatar.png" alt="用户头像" class="user-avatar" />
          <span class="user-name">{{ userName }}</span>
        </div>
      </div>
    </div>

    <!-- 主导航栏 -->
    <nav class="main-nav">
      <div class="container">
        <ul class="nav-links">
          <li><a href="#" class="active">行政执法办</a></li>
          <li><a href="#">行政审批与服务事项</a></li>
        </ul>
      </div>
    </nav>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <!-- 系统标题和搜索 -->
        <div class="system-header">
          <div class="system-title">
            <h2>行政执法办公室</h2>
            <div class="system-subtitle">{{ userRole }}</div>
          </div>
          <div class="search-area">
            <div class="search-box">
              <input type="text" placeholder="搜索案件、文件..." class="search-input" v-model="searchQuery" @keyup.enter="performSearch" />
              <button class="search-btn" @click="performSearch">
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
            <div class="overview-icon case-icon">📁</div>
            <div class="overview-content">
              <div class="overview-value">{{ workStats.pendingCases }}</div>
              <div class="overview-label">待处理案件</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="overview-icon task-icon">📋</div>
            <div class="overview-content">
              <div class="overview-value">{{ workStats.tasks }}</div>
              <div class="overview-label">分配任务</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="overview-icon notice-icon">📢</div>
            <div class="overview-content">
              <div class="overview-value">{{ workStats.notices }}</div>
              <div class="overview-label">未读通知</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="overview-icon inspection-icon">🔎</div>
            <div class="overview-content">
              <div class="overview-value">{{ workStats.inspections }}</div>
              <div class="overview-label">待巡检任务</div>
            </div>
          </div>
        </div>

        <!-- 功能模块导航 -->
        <div class="function-modules">
          <div class="module-card" v-for="(module, index) in functionModules" :key="index" @click="navigateToModule(module.id)">
            <div class="module-icon" :class="module.iconClass">
              <i>{{ module.icon }}</i>
            </div>
            <div class="module-name">{{ module.name }}</div>
          </div>
        </div>

        <!-- 待处理案件和任务 -->
        <div class="dashboard-grid">
          <!-- 待处理案件 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">待处理案件</h3>
              <div class="panel-actions">
                <button class="view-all-btn" @click="navigateToCases">查看全部</button>
              </div>
            </div>
            <div class="panel-body">
              <div v-if="pendingCases.length > 0" class="case-list">
                <div v-for="(caseItem, index) in pendingCases" :key="index" class="case-item">
                  <div class="case-priority" :class="'priority-' + caseItem.priority"></div>
                  <div class="case-content">
                    <div class="case-title">{{ caseItem.title }}</div>
                    <div class="case-meta">
                      <span class="case-type">{{ getCaseTypeText(caseItem.type) }}</span>
                      <span class="case-time">立案时间: {{ caseItem.createTime }}</span>
                      <span class="case-deadline">截止时间: {{ caseItem.deadline }}</span>
                    </div>
                  </div>
                  <div class="case-actions">
                    <button class="btn-view" @click="viewCaseDetail(caseItem.id)">查看</button>
                  </div>
                </div>
              </div>
              <div v-else class="empty-state">
                <div class="empty-icon">🎉</div>
                <div class="empty-text">暂无待处理案件</div>
              </div>
            </div>
          </div>

          <!-- 分配任务 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">分配任务</h3>
              <div class="panel-actions">
                <button class="view-all-btn" @click="navigateToTasks">查看全部</button>
              </div>
            </div>
            <div class="panel-body">
              <div v-if="assignedTasks.length > 0" class="task-list">
                <div v-for="(task, index) in assignedTasks" :key="index" class="task-item">
                  <div class="task-priority" :class="'priority-' + task.priority"></div>
                  <div class="task-content">
                    <div class="task-title">{{ task.title }}</div>
                    <div class="task-meta">
                      <span class="task-type">{{ getTaskTypeText(task.type) }}</span>
                      <span class="task-assigner">分配人: {{ task.assigner }}</span>
                      <span class="task-deadline">截止日期: {{ task.deadline }}</span>
                    </div>
                  </div>
                  <div class="task-actions">
                    <button class="btn-view" @click="viewTaskDetail(task.id)">查看</button>
                  </div>
                </div>
              </div>
              <div v-else class="empty-state">
                <div class="empty-icon">📋</div>
                <div class="empty-text">暂无分配任务</div>
              </div>
            </div>
          </div>
        </div>

        <!-- 待办巡检和待提交报告 -->
        <div class="dashboard-grid">
          <!-- 待办巡检 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">待办巡检</h3>
              <div class="panel-actions">
                <button class="view-all-btn" @click="navigateToInspections">查看全部</button>
              </div>
            </div>
            <div class="panel-body">
              <div v-if="pendingInspections.length > 0" class="inspection-list">
                <div v-for="(inspection, index) in pendingInspections" :key="index" class="inspection-item">
                  <div class="inspection-type-icon" :class="getInspectionIconClass(inspection.type)">
                    <i>{{ getInspectionIcon(inspection.type) }}</i>
                  </div>
                  <div class="inspection-content">
                    <div class="inspection-title">{{ inspection.title }}</div>
                    <div class="inspection-meta">
                      <span class="inspection-area">巡检区域: {{ inspection.area }}</span>
                      <span class="inspection-time">计划时间: {{ inspection.scheduledTime }}</span>
                    </div>
                  </div>
                  <div class="inspection-actions">
                    <button class="btn-start" @click="startInspection(inspection.id)">开始巡检</button>
                  </div>
                </div>
              </div>
              <div v-else class="empty-state">
                <div class="empty-icon">🔎</div>
                <div class="empty-text">暂无待办巡检</div>
              </div>
            </div>
          </div>

          <!-- 待提交报告 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">待提交报告</h3>
              <div class="panel-actions">
                <button class="view-all-btn" @click="navigateToReports">查看全部</button>
              </div>
            </div>
            <div class="panel-body">
              <div v-if="pendingReports.length > 0" class="report-list">
                <div v-for="(report, index) in pendingReports" :key="index" class="report-item">
                  <div class="report-icon" :class="getReportIconClass(report.type)">
                    <i>{{ getReportIcon(report.type) }}</i>
                  </div>
                  <div class="report-content">
                    <div class="report-title">{{ report.title }}</div>
                    <div class="report-meta">
                      <span class="report-type">{{ getReportTypeText(report.type) }}</span>
                      <span class="report-deadline">截止日期: {{ report.deadline }}</span>
                    </div>
                  </div>
                  <div class="report-actions">
                    <button class="btn-edit" @click="editReport(report.id)">编写报告</button>
                  </div>
                </div>
              </div>
              <div v-else class="empty-state">
                <div class="empty-icon">📝</div>
                <div class="empty-text">暂无待提交报告</div>
              </div>
            </div>
          </div>
        </div>

        <!-- 近期会议和最近活动 -->
        <div class="dashboard-grid">
          <!-- 近期会议 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">近期会议</h3>
              <div class="panel-actions">
                <button class="view-all-btn" @click="navigateToMeetings">查看全部</button>
              </div>
            </div>
            <div class="panel-body">
              <div v-if="upcomingMeetings.length > 0" class="meeting-list">
                <div v-for="(meeting, index) in upcomingMeetings" :key="index" class="meeting-item">
                  <div class="meeting-time">
                    <div class="meeting-date">{{ meeting.date }}</div>
                    <div class="meeting-hour">{{ meeting.time }}</div>
                  </div>
                  <div class="meeting-content">
                    <div class="meeting-title">{{ meeting.title }}</div>
                    <div class="meeting-meta">
                      <span class="meeting-location">地点: {{ meeting.location }}</span>
                      <span class="meeting-organizer">组织者: {{ meeting.organizer }}</span>
                    </div>
                  </div>
                  <div class="meeting-actions">
                    <button class="btn-view" @click="viewMeetingDetail(meeting.id)">详情</button>
                  </div>
                </div>
              </div>
              <div v-else class="empty-state">
                <div class="empty-icon">📅</div>
                <div class="empty-text">近期无会议安排</div>
              </div>
            </div>
          </div>

          <!-- 最近活动 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">最近活动</h3>
              <div class="panel-actions">
                <button class="view-all-btn" @click="navigateToActivities">查看全部</button>
              </div>
            </div>
            <div class="panel-body">
              <div v-if="recentActivities.length > 0" class="activity-list">
                <div v-for="(activity, index) in recentActivities" :key="index" class="activity-item">
                  <div class="activity-time">{{ activity.time }}</div>
                  <div class="activity-content">
                    <div class="activity-title">{{ activity.title }}</div>
                    <div class="activity-desc">{{ activity.description }}</div>
                  </div>
                </div>
              </div>
              <div v-else class="empty-state">
                <div class="empty-icon">📊</div>
                <div class="empty-text">暂无最近活动</div>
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
const userName = ref('张执法');
const userRole = ref('执法人员');
const searchQuery = ref('');

// 工作统计
const workStats = reactive({
  pendingCases: 5,
  tasks: 8,
  notices: 3,
  inspections: 4
});

// 功能模块
const functionModules = [
  { id: 'case-management', name: '案件管理', icon: '📁', iconClass: 'blue-bg' },
  { id: 'inspection-task', name: '巡检任务', icon: '🔎', iconClass: 'green-bg' },
  { id: 'report-submit', name: '报告提交', icon: '📝', iconClass: 'purple-bg' },
  { id: 'legal-resources', name: '法律资源', icon: '⚖️', iconClass: 'orange-bg' },
  { id: 'training-learning', name: '培训学习', icon: '📚', iconClass: 'red-bg' },
  { id: 'document-templates', name: '文书模板', icon: '📄', iconClass: 'teal-bg' }
];

// 待处理案件
const pendingCases = ref([
  {
    id: 1,
    title: '城南区域占道经营投诉处理',
    type: 'complaint',
    createTime: '2024-05-12',
    deadline: '2024-05-19',
    priority: 'high'
  },
  {
    id: 2,
    title: '农贸市场卫生执法检查',
    type: 'inspection',
    createTime: '2024-05-14',
    deadline: '2024-05-21',
    priority: 'medium'
  },
  {
    id: 3,
    title: '东湖公园噪音扰民调查',
    type: 'investigation',
    createTime: '2024-05-15',
    deadline: '2024-05-22',
    priority: 'medium'
  }
]);

// 分配任务
const assignedTasks = ref([
  {
    id: 1,
    title: '集中开展餐饮单位食品安全检查',
    type: 'inspection',
    assigner: '王主任',
    deadline: '2024-05-20',
    priority: 'high'
  },
  {
    id: 2,
    title: '整理4月份执法数据统计',
    type: 'statistics',
    assigner: '张科长',
    deadline: '2024-05-18',
    priority: 'medium'
  },
  {
    id: 3,
    title: '参加执法培训并提交学习心得',
    type: 'training',
    assigner: '李经理',
    deadline: '2024-05-25',
    priority: 'low'
  }
]);

// 待办巡检
const pendingInspections = ref([
  {
    id: 1,
    title: '建筑工地安全生产检查',
    type: 'safety',
    area: '城东建设路工地',
    scheduledTime: '2024-05-18 09:00'
  },
  {
    id: 2,
    title: '商场消防安全巡检',
    type: 'fire',
    area: '万达广场商业区',
    scheduledTime: '2024-05-19 14:00'
  },
  {
    id: 3,
    title: '餐饮单位卫生检查',
    type: 'health',
    area: '文化路美食街',
    scheduledTime: '2024-05-20 10:30'
  }
]);

// 待提交报告
const pendingReports = ref([
  {
    id: 1,
    title: '4月份执法数据分析报告',
    type: 'analysis',
    deadline: '2024-05-20'
  },
  {
    id: 2,
    title: '城南区域占道经营整治情况报告',
    type: 'enforcement',
    deadline: '2024-05-18'
  },
  {
    id: 3,
    title: '食品安全检查工作总结',
    type: 'summary',
    deadline: '2024-05-25'
  }
]);

// 近期会议
const upcomingMeetings = ref([
  {
    id: 1,
    title: '执法业务工作例会',
    date: '2024-05-18',
    time: '09:30',
    location: '行政执法办公室会议室',
    organizer: '王主任'
  },
  {
    id: 2,
    title: '联合执法行动协调会',
    date: '2024-05-20',
    time: '14:00',
    location: '政府大楼三楼会议室',
    organizer: '李副镇长'
  }
]);

// 最近活动
const recentActivities = ref([
  {
    id: 1,
    title: '您提交的《农贸市场卫生执法报告》已通过审核',
    description: '审核人：王主任',
    time: '2024-05-15 15:30'
  },
  {
    id: 2,
    title: '系统提醒：您有新的巡检任务需要处理',
    description: '请及时查看并安排',
    time: '2024-05-15 10:15'
  },
  {
    id: 3,
    title: '您已完成《执法人员年度培训》课程',
    description: '培训学时：8小时',
    time: '2024-05-14 16:45'
  }
]);

// 获取案件类型文本
const getCaseTypeText = (type) => {
  const types = {
    'complaint': '投诉处理',
    'inspection': '执法检查',
    'investigation': '调查取证'
  };
  return types[type] || '其他案件';
};

// 获取任务类型文本
const getTaskTypeText = (type) => {
  const types = {
    'inspection': '检查任务',
    'statistics': '统计任务',
    'training': '培训任务'
  };
  return types[type] || '其他任务';
};

// 获取巡检图标
const getInspectionIcon = (type) => {
  const icons = {
    'safety': '🚧',
    'fire': '🔥',
    'health': '🍽️'
  };
  return icons[type] || '🔎';
};

// 获取巡检图标样式类
const getInspectionIconClass = (type) => {
  const classes = {
    'safety': 'yellow-bg',
    'fire': 'red-bg',
    'health': 'green-bg'
  };
  return classes[type] || 'blue-bg';
};

// 获取报告图标
const getReportIcon = (type) => {
  const icons = {
    'analysis': '📊',
    'enforcement': '📝',
    'summary': '📑'
  };
  return icons[type] || '📄';
};

// 获取报告图标样式类
const getReportIconClass = (type) => {
  const classes = {
    'analysis': 'blue-bg',
    'enforcement': 'green-bg',
    'summary': 'purple-bg'
  };
  return classes[type] || 'blue-bg';
};

// 获取报告类型文本
const getReportTypeText = (type) => {
  const types = {
    'analysis': '数据分析',
    'enforcement': '执法报告',
    'summary': '工作总结'
  };
  return types[type] || '其他报告';
};

// 搜索方法
const performSearch = () => {
  if (!searchQuery.value) return;
  console.log(`正在搜索: ${searchQuery.value}`);
  // 实际应用中这里应该进行搜索逻辑处理
  searchQuery.value = '';
};

// 导航方法
const navigateToModule = (moduleId) => {
  console.log(`导航到模块: ${moduleId}`);
  // 实际应用中这里应该导航到对应模块页面
};

const navigateToCases = () => {
  console.log('导航到案件管理页面');
};

const viewCaseDetail = (caseId) => {
  console.log(`查看案件详情: ${caseId}`);
};

const navigateToTasks = () => {
  console.log('导航到任务管理页面');
};

const viewTaskDetail = (taskId) => {
  console.log(`查看任务详情: ${taskId}`);
};

const navigateToInspections = () => {
  console.log('导航到巡检管理页面');
};

const startInspection = (inspectionId) => {
  console.log(`开始巡检: ${inspectionId}`);
};

const navigateToReports = () => {
  console.log('导航到报告管理页面');
};

const editReport = (reportId) => {
  console.log(`编辑报告: ${reportId}`);
};

const navigateToMeetings = () => {
  console.log('导航到会议管理页面');
};

const viewMeetingDetail = (meetingId) => {
  console.log(`查看会议详情: ${meetingId}`);
};

const navigateToActivities = () => {
  console.log('导航到活动记录页面');
};

// 生命周期钩子
onMounted(() => {
  console.log('行政执法办公室职工工作台组件已挂载');
});
</script>

<style scoped>
/* 全局样式 */
.law-enforcement-office {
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
  color: #0e5bae;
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
  background-color: #0e5bae;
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

.case-icon {
  background-color: #f5222d;
}

.task-icon {
  background-color: #1890ff;
}

.notice-icon {
  background-color: #fa8c16;
}

.inspection-icon {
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

/* 功能模块样式 */
.function-modules {
  display: grid;
  grid-template-columns: repeat(6, 1fr);
  gap: 15px;
  margin-bottom: 20px;
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
}

.module-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 15px;
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.module-card:hover {
  background-color: #f0f2f5;
  transform: translateY(-5px);
}

.module-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 10px;
  font-size: 24px;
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

.yellow-bg {
  background-color: #faad14;
}

.orange-bg {
  background-color: #fa8c16;
}

.red-bg {
  background-color: #f5222d;
}

.teal-bg {
  background-color: #13c2c2;
}

.module-name {
  font-size: 14px;
  text-align: center;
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
  background-color: #0e5bae;
  border-radius: 2px;
}

.panel-actions {
  display: flex;
  align-items: center;
}

.view-all-btn {
  background: none;
  border: none;
  color: #0e5bae;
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

/* 案件列表样式 */
.case-list {
  display: flex;
  flex-direction: column;
}

.case-item {
  display: flex;
  border-bottom: 1px solid #f0f0f0;
  padding: 15px 20px;
  transition: background-color 0.3s ease;
}

.case-item:hover {
  background-color: #f9f9f9;
}

.case-priority {
  width: 4px;
  margin-right: 15px;
  border-radius: 2px;
}

.priority-high {
  background-color: #f5222d;
}

.priority-medium {
  background-color: #fa8c16;
}

.priority-low {
  background-color: #52c41a;
}

.case-content {
  flex: 1;
}

.case-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 5px;
}

.case-meta {
  font-size: 12px;
  color: #999;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.case-type {
  background-color: #e6f7ff;
  color: #1890ff;
  padding: 2px 8px;
  border-radius: 10px;
}

.case-actions {
  display: flex;
  align-items: center;
}

.btn-view {
  height: 32px;
  padding: 0 15px;
  border: 1px solid #0e5bae;
  border-radius: 4px;
  background-color: transparent;
  color: #0e5bae;
  cursor: pointer;
  font-size: 14px;
  transition: all 0.3s ease;
}

.btn-view:hover {
  background-color: #0e5bae;
  color: #fff;
}

/* 任务列表样式 */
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

.task-type {
  background-color: #f9f0ff;
  color: #722ed1;
  padding: 2px 8px;
  border-radius: 10px;
}

/* 巡检列表样式 */
.inspection-list {
  display: flex;
  flex-direction: column;
}

.inspection-item {
  display: flex;
  align-items: center;
  border-bottom: 1px solid #f0f0f0;
  padding: 15px 20px;
  transition: background-color 0.3s ease;
}

.inspection-item:hover {
  background-color: #f9f9f9;
}

.inspection-type-icon {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
  font-size: 20px;
  color: #fff;
}

.inspection-content {
  flex: 1;
}

.inspection-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 5px;
}

.inspection-meta {
  font-size: 12px;
  color: #999;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.inspection-actions {
  display: flex;
  align-items: center;
}

.btn-start {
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

.btn-start:hover {
  background-color: #389e0d;
}

/* 报告列表样式 */
.report-list {
  display: flex;
  flex-direction: column;
}

.report-item {
  display: flex;
  align-items: center;
  border-bottom: 1px solid #f0f0f0;
  padding: 15px 20px;
  transition: background-color 0.3s ease;
}

.report-item:hover {
  background-color: #f9f9f9;
}

.report-icon {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
  font-size: 20px;
  color: #fff;
}

.report-content {
  flex: 1;
}

.report-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 5px;
}

.report-meta {
  font-size: 12px;
  color: #999;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.report-type {
  background-color: #f6ffed;
  color: #52c41a;
  padding: 2px 8px;
  border-radius: 10px;
}

.btn-edit {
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

.btn-edit:hover {
  background-color: #096dd9;
}

/* 会议列表样式 */
.meeting-list {
  display: flex;
  flex-direction: column;
}

.meeting-item {
  display: flex;
  align-items: center;
  border-bottom: 1px solid #f0f0f0;
  padding: 15px 20px;
  transition: background-color 0.3s ease;
}

.meeting-item:hover {
  background-color: #f9f9f9;
}

.meeting-time {
  display: flex;
  flex-direction: column;
  align-items: center;
  margin-right: 15px;
  min-width: 80px;
}

.meeting-date {
  font-size: 14px;
  font-weight: bold;
  color: #333;
}

.meeting-hour {
  font-size: 12px;
  color: #999;
  margin-top: 3px;
}

.meeting-content {
  flex: 1;
}

.meeting-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 5px;
}

.meeting-meta {
  font-size: 12px;
  color: #999;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

/* 活动列表样式 */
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

.activity-time {
  font-size: 12px;
  color: #999;
  min-width: 120px;
  margin-right: 15px;
}

.activity-content {
  flex: 1;
}

.activity-title {
  font-size: 14px;
  font-weight: bold;
  margin-bottom: 5px;
}

.activity-desc {
  font-size: 12px;
  color: #666;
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
  
  .function-modules {
    grid-template-columns: repeat(3, 1fr);
  }
  
  .dashboard-grid {
    grid-template-columns: 1fr;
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
  
  .function-modules {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .meeting-item,
  .inspection-item,
  .report-item {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .inspection-type-icon,
  .report-icon,
  .meeting-time {
    margin-bottom: 10px;
    margin-right: 0;
  }
  
  .inspection-actions,
  .report-actions,
  .meeting-actions {
    margin-top: 10px;
    align-self: flex-end;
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
  
  .function-modules {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .case-item,
  .task-item,
  .activity-item {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .case-priority,
  .task-priority {
    width: 100%;
    height: 4px;
    margin-right: 0;
    margin-bottom: 10px;
  }
  
  .case-actions,
  .task-actions {
    margin-top: 10px;
    align-self: flex-end;
  }
  
  .activity-time {
    margin-bottom: 5px;
    margin-right: 0;
  }
}
</style>