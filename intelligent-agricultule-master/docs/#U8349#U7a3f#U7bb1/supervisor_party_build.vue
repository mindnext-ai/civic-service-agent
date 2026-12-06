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
          <li><a href="#" class="active">部门管理</a></li>
          <li><a href="#">党员管理</a></li>
          <li><a href="#">活动管理</a></li>
          <li><a href="#">学习教育</a></li>
          <li><a href="#">组织建设</a></li>
          <li><a href="#">数据分析</a></li>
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
            <div class="system-subtitle">{{ userRole }}</div>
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

        <!-- 部门概览 -->
        <div class="department-overview">
          <div class="overview-card">
            <div class="overview-icon staff-icon">👥</div>
            <div class="overview-content">
              <div class="overview-value">{{ departmentStats.staffCount }}</div>
              <div class="overview-label">部门人员</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="overview-icon member-icon">🔴</div>
            <div class="overview-content">
              <div class="overview-value">{{ departmentStats.partyMembers }}</div>
              <div class="overview-label">党员总数</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="overview-icon activity-icon">🎯</div>
            <div class="overview-content">
              <div class="overview-value">{{ departmentStats.pendingActivities }}</div>
              <div class="overview-label">待审批活动</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="overview-icon task-icon">📋</div>
            <div class="overview-content">
              <div class="overview-value">{{ departmentStats.pendingTasks }}</div>
              <div class="overview-label">待办任务</div>
            </div>
          </div>
        </div>

        <!-- 待审批活动和部门任务 -->
        <div class="dashboard-grid">
          <!-- 待审批活动 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">待审批活动</h3>
              <div class="panel-actions">
                <button class="view-all-btn" @click="navigateToActivityApprovals">查看全部</button>
              </div>
            </div>
            <div class="panel-body">
              <div v-if="pendingActivities.length > 0" class="approval-list">
                <div v-for="(activity, index) in pendingActivities" :key="index" class="approval-item">
                  <div class="approval-priority" :class="'priority-' + activity.priority"></div>
                  <div class="approval-content">
                    <div class="approval-title">{{ activity.title }}</div>
                    <div class="approval-meta">
                      <span class="approval-type">{{ activity.type }}</span>
                      <span class="approval-applicant">申请人: {{ activity.applicant }}</span>
                      <span class="approval-time">提交时间: {{ activity.submitTime }}</span>
                    </div>
                  </div>
                  <div class="approval-actions">
                    <button class="btn-approve" @click="approveActivity(activity.id)">审批</button>
                  </div>
                </div>
              </div>
              <div v-else class="empty-state">
                <div class="empty-icon">🎉</div>
                <div class="empty-text">暂无待审批活动</div>
              </div>
            </div>
          </div>

          <!-- 部门任务 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">部门任务</h3>
              <div class="panel-actions">
                <button class="btn-add" @click="showAddTaskModal">
                  <i class="add-icon">+</i> 新建任务
                </button>
                <button class="view-all-btn" @click="navigateToTasks">查看全部</button>
              </div>
            </div>
            <div class="panel-body">
              <div v-if="departmentTasks.length > 0" class="task-list">
                <div v-for="(task, index) in departmentTasks" :key="index" class="task-item">
                  <div class="task-priority" :class="'priority-' + task.priority"></div>
                  <div class="task-content">
                    <div class="task-title">{{ task.title }}</div>
                    <div class="task-meta">
                      <span class="task-assignee">负责人: {{ task.assignee }}</span>
                      <span class="task-deadline">截止日期: {{ task.deadline }}</span>
                      <span class="task-status" :class="'status-' + task.status">{{ getStatusText(task.status) }}</span>
                    </div>
                  </div>
                  <div class="task-actions">
                    <button class="btn-view" @click="viewTaskDetail(task.id)">查看</button>
                  </div>
                </div>
              </div>
              <div v-else class="empty-state">
                <div class="empty-icon">📋</div>
                <div class="empty-text">暂无部门任务</div>
              </div>
            </div>
          </div>
        </div>

        <!-- 部门人员和党员发展 -->
        <div class="dashboard-grid">
          <!-- 部门人员 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">部门人员</h3>
              <div class="panel-actions">
                <button class="view-all-btn" @click="navigateToStaff">查看全部</button>
              </div>
            </div>
            <div class="panel-body">
              <div v-if="departmentStaff.length > 0" class="staff-list">
                <div v-for="(staff, index) in departmentStaff" :key="index" class="staff-item">
                  <div class="staff-avatar">
                    <img :src="staff.avatar" :alt="staff.name" />
                  </div>
                  <div class="staff-content">
                    <div class="staff-name">{{ staff.name }}</div>
                    <div class="staff-meta">
                      <span class="staff-position">{{ staff.position }}</span>
                      <span class="staff-tasks">当前任务: {{ staff.currentTasks }}</span>
                    </div>
                  </div>
                  <div class="staff-status" :class="'status-' + staff.status">
                    {{ getStaffStatusText(staff.status) }}
                  </div>
                </div>
              </div>
              <div v-else class="empty-state">
                <div class="empty-icon">👥</div>
                <div class="empty-text">暂无部门人员</div>
              </div>
            </div>
          </div>

          <!-- 党员发展情况 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">党员发展情况</h3>
              <div class="panel-actions">
                <button class="btn-add" @click="navigateToMemberDevelopment">
                  <i class="add-icon">+</i> 发展党员
                </button>
              </div>
            </div>
            <div class="panel-body">
              <div class="member-development-stats">
                <div class="development-item">
                  <div class="development-label">正式党员</div>
                  <div class="development-chart">
                    <div class="progress-bar">
                      <div class="progress-fill" :style="{ width: (memberStats.fullMembers / memberStats.total * 100) + '%' }"></div>
                    </div>
                    <div class="progress-text">{{ memberStats.fullMembers }}</div>
                  </div>
                </div>
                <div class="development-item">
                  <div class="development-label">预备党员</div>
                  <div class="development-chart">
                    <div class="progress-bar">
                      <div class="progress-fill" :style="{ width: (memberStats.probationaryMembers / memberStats.total * 100) + '%' }"></div>
                    </div>
                    <div class="progress-text">{{ memberStats.probationaryMembers }}</div>
                  </div>
                </div>
                <div class="development-item">
                  <div class="development-label">发展对象</div>
                  <div class="development-chart">
                    <div class="progress-bar">
                      <div class="progress-fill" :style="{ width: (memberStats.developmentTargets / memberStats.total * 100) + '%' }"></div>
                    </div>
                    <div class="progress-text">{{ memberStats.developmentTargets }}</div>
                  </div>
                </div>
                <div class="development-item">
                  <div class="development-label">入党积极分子</div>
                  <div class="development-chart">
                    <div class="progress-bar">
                      <div class="progress-fill" :style="{ width: (memberStats.activeApplicants / memberStats.total * 100) + '%' }"></div>
                    </div>
                    <div class="progress-text">{{ memberStats.activeApplicants }}</div>
                  </div>
                </div>
                <div class="development-actions">
                  <button class="btn-view" @click="navigateToMemberStats">查看详细统计</button>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 近期活动和党建工作统计 -->
        <div class="dashboard-grid">
          <!-- 近期活动 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">近期活动</h3>
              <div class="panel-actions">
                <button class="btn-add" @click="showAddActivityModal">
                  <i class="add-icon">+</i> 创建活动
                </button>
                <button class="view-all-btn" @click="navigateToActivities">查看全部</button>
              </div>
            </div>
            <div class="panel-body">
              <div v-if="upcomingActivities.length > 0" class="activity-list">
                <div v-for="(activity, index) in upcomingActivities" :key="index" class="activity-item">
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
                  </div>
                </div>
              </div>
              <div v-else class="empty-state">
                <div class="empty-icon">🎯</div>
                <div class="empty-text">暂无近期活动</div>
              </div>
            </div>
          </div>

          <!-- 党建工作统计 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">党建工作统计</h3>
              <div class="panel-actions">
                <div class="time-selector">
                  <select v-model="statsTimeRange" @change="updateStatsData">
                    <option value="month">本月</option>
                    <option value="quarter">本季度</option>
                    <option value="year">本年度</option>
                  </select>
                </div>
              </div>
            </div>
            <div class="panel-body">
              <div class="stats-grid">
                <div class="stats-card">
                  <div class="stats-title">活动完成率</div>
                  <div class="stats-value">{{ partyStats.activityCompletionRate }}%</div>
                  <div class="stats-chart">
                    <div class="progress-bar">
                      <div class="progress-fill" :style="{ width: partyStats.activityCompletionRate + '%' }"></div>
                    </div>
                  </div>
                </div>
                <div class="stats-card">
                  <div class="stats-title">党员参与率</div>
                  <div class="stats-value">{{ partyStats.memberParticipationRate }}%</div>
                  <div class="stats-chart">
                    <div class="progress-bar">
                      <div class="progress-fill" :style="{ width: partyStats.memberParticipationRate + '%' }"></div>
                    </div>
                  </div>
                </div>
                <div class="stats-card">
                  <div class="stats-title">学习强国活跃度</div>
                  <div class="stats-value">{{ partyStats.studyPlatformActivity }}%</div>
                  <div class="stats-chart">
                    <div class="progress-bar">
                      <div class="progress-fill" :style="{ width: partyStats.studyPlatformActivity + '%' }"></div>
                    </div>
                  </div>
                </div>
                <div class="stats-card">
                  <div class="stats-title">党费收缴率</div>
                  <div class="stats-value">{{ partyStats.duesCollectionRate }}%</div>
                  <div class="stats-chart">
                    <div class="progress-bar">
                      <div class="progress-fill" :style="{ width: partyStats.duesCollectionRate + '%' }"></div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 工作日历 -->
        <div class="calendar-panel">
          <div class="panel-header">
            <h3 class="panel-title">工作日历</h3>
            <div class="panel-actions">
              <div class="calendar-navigation">
                <button class="btn-prev" @click="prevMonth">
                  <i class="prev-icon">◀</i>
                </button>
                <div class="current-month">{{ currentMonth }}</div>
                <button class="btn-next" @click="nextMonth">
                  <i class="next-icon">▶</i>
                </button>
              </div>
            </div>
          </div>
          <div class="panel-body">
            <div class="calendar-grid">
              <div class="calendar-weekdays">
                <div class="weekday">日</div>
                <div class="weekday">一</div>
                <div class="weekday">二</div>
                <div class="weekday">三</div>
                <div class="weekday">四</div>
                <div class="weekday">五</div>
                <div class="weekday">六</div>
              </div>
              <div class="calendar-days">
                <div 
                  v-for="(day, index) in calendarDays" 
                  :key="index" 
                  class="calendar-day" 
                  :class="{ 
                    'current-month': day.currentMonth, 
                    'today': day.isToday,
                    'has-events': day.events.length > 0
                  }"
                  @click="showDayEvents(day)"
                >
                  <div class="day-number">{{ day.day }}</div>
                  <div v-if="day.events.length > 0" class="day-events">
                    <div class="event-indicator" :class="'event-' + day.events[0].type"></div>
                    <div v-if="day.events.length > 1" class="event-count">+{{ day.events.length }}</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 上级通知和工作提醒 -->
        <div class="dashboard-grid">
          <!-- 上级通知 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">上级通知</h3>
              <div class="panel-actions">
                <button class="view-all-btn" @click="navigateToNotices">查看全部</button>
              </div>
            </div>
            <div class="panel-body">
              <div v-if="superiorNotices.length > 0" class="notice-list">
                <div v-for="(notice, index) in superiorNotices" :key="index" class="notice-item">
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
                <div class="empty-text">暂无上级通知</div>
              </div>
            </div>
          </div>

          <!-- 工作提醒 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">工作提醒</h3>
              <div class="panel-actions">
                <button class="view-all-btn" @click="navigateToReminders">查看全部</button>
              </div>
            </div>
            <div class="panel-body">
              <div v-if="workReminders.length > 0" class="reminder-list">
                <div v-for="(reminder, index) in workReminders" :key="index" class="reminder-item">
                  <div class="reminder-priority" :class="'priority-' + reminder.priority"></div>
                  <div class="reminder-content">
                    <div class="reminder-title">{{ reminder.title }}</div>
                    <div class="reminder-meta">
                      <span class="reminder-deadline">截止日期: {{ reminder.deadline }}</span>
                      <span class="reminder-type">{{ reminder.type }}</span>
                    </div>
                  </div>
                  <div class="reminder-actions">
                    <button class="btn-view" @click="viewReminder(reminder.id)">查看</button>
                  </div>
                </div>
              </div>
              <div v-else class="empty-state">
                <div class="empty-icon">⏰</div>
                <div class="empty-text">暂无工作提醒</div>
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
import { ref, reactive,onMounted } from 'vue';

// 用户信息
const userName = ref('张书记');
const userRole = ref('主管');

// 部门统计
const departmentStats = reactive({
  staffCount: 8,
  partyMembers: 126,
  pendingActivities: 5,
  pendingTasks: 7
});

// 党员发展情况
const memberStats = reactive({
  fullMembers: 98,
  probationaryMembers: 8,
  developmentTargets: 6,
  activeApplicants: 14,
  total: 126
});

// 待审批活动
const pendingActivities = ref([
  {
    id: 1,
    title: '党员志愿服务活动——"美丽乡村"环境整治',
    type: '志愿服务',
    applicant: '王建国',
    submitTime: '2024-05-15 09:30',
    priority: 'medium'
  },
  {
    id: 2,
    title: '党的二十大精神学习交流会',
    type: '学习交流',
    applicant: '李明',
    submitTime: '2024-05-14 16:45',
    priority: 'high'
  },
  {
    id: 3,
    title: '党员先锋岗表彰活动',
    type: '表彰活动',
    applicant: '赵红',
    submitTime: '2024-05-13 11:20',
    priority: 'medium'
  },
  {
    id: 4,
    title: '基层党组织建设经验交流会',
    type: '交流会',
    applicant: '刘强',
    submitTime: '2024-05-12 14:30',
    priority: 'high'
  }
]);

// 部门任务
const departmentTasks = ref([
  {
    id: 1,
    title: '2024年第二季度党建工作计划制定',
    assignee: '王建国',
    deadline: '2024-05-25',
    status: 'in-progress',
    priority: 'high'
  },
  {
    id: 2,
    title: '党员发展对象材料审核',
    assignee: '李明',
    deadline: '2024-05-20',
    status: 'pending',
    priority: 'medium'
  },
  {
    id: 3,
    title: '"学习强国"平台使用情况统计',
    assignee: '赵红',
    deadline: '2024-05-22',
    status: 'in-progress',
    priority: 'medium'
  },
  {
    id: 4,
    title: '党费收缴情况汇总',
    assignee: '刘强',
    deadline: '2024-05-30',
    status: 'pending',
    priority: 'low'
  }
]);

// 部门人员
const departmentStaff = ref([
  {
    id: 1,
    name: '王建国',
    position: '党建专员',
    currentTasks: 3,
    status: 'online',
    avatar: '/image/avatar-1.png'
  },
  {
    id: 2,
    name: '李明',
    position: '组织委员',
    currentTasks: 2,
    status: 'online',
    avatar: '/image/avatar-2.png'
  },
  {
    id: 3,
    name: '赵红',
    position: '宣传委员',
    currentTasks: 2,
    status: 'offline',
    avatar: '/image/avatar-3.png'
  },
  {
    id: 4,
    name: '刘强',
    position: '纪检委员',
    currentTasks: 1,
    status: 'online',
    avatar: '/image/avatar-4.png'
  }
]);

// 近期活动
const upcomingActivities = ref([
  {
    id: 1,
    title: '"学党史、强信念、跟党走"主题教育活动',
    day: '20',
    month: '5月',
    time: '09:00-11:30',
    location: '镇政府大会议室',
    type: '主题教育'
  },
  {
    id: 2,
    title: '党员志愿服务活动——"美丽乡村"环境整治',
    day: '25',
    month: '5月',
    time: '08:30-12:00',
    location: '东村村委会集合',
    type: '志愿服务'
  },
  {
    id: 3,
    title: '党的二十大精神学习交流会',
    day: '28',
    month: '5月',
    time: '14:00-16:00',
    location: '镇党委会议室',
    type: '学习交流'
  }
]);

// 党建工作统计
const statsTimeRange = ref('month');
const partyStats = reactive({
  activityCompletionRate: 85,
  memberParticipationRate: 78,
  studyPlatformActivity: 92,
  duesCollectionRate: 95
});

// 上级通知
const superiorNotices = ref([
  {
    id: 1,
    title: '关于开展"学党史、强信念、跟党走"主题教育活动的通知',
    time: '2024-05-15 09:30',
    from: '县委组织部',
    type: 'notice'
  },
  {
    id: 2,
    title: '关于做好2024年党员发展工作的通知',
    time: '2024-05-14 16:45',
    from: '县委组织部',
    type: 'urgent'
  },
  {
    id: 3,
    title: '关于加强基层党组织建设的指导意见',
    time: '2024-05-13 11:20',
    from: '市委组织部',
    type: 'announcement'
  }
]);

// 工作提醒
const workReminders = ref([
  {
    id: 1,
    title: '2024年第二季度党建工作计划提交',
    deadline: '2024-05-25',
    type: '工作计划',
    priority: 'high'
  },
  {
    id: 2,
    title: '党员发展对象材料审核',
    deadline: '2024-05-20',
    type: '材料审核',
    priority: 'medium'
  },
  {
    id: 3,
    title: '党费收缴情况汇总',
    deadline: '2024-05-30',
    type: '党费工作',
    priority: 'medium'
  }
]);

// 日历数据
const currentMonth = ref('2024年5月');
const calendarDays = ref([
  // 这里简化了日历数据，实际应用中应该根据当前月份动态生成
  { day: 28, currentMonth: false, isToday: false, events: [] },
  { day: 29, currentMonth: false, isToday: false, events: [] },
  { day: 30, currentMonth: false, isToday: false, events: [] },
  { day: 1, currentMonth: true, isToday: false, events: [] },
  { day: 2, currentMonth: true, isToday: false, events: [] },
  { day: 3, currentMonth: true, isToday: false, events: [] },
  { day: 4, currentMonth: true, isToday: false, events: [] },
  { day: 5, currentMonth: true, isToday: false, events: [] },
  { day: 6, currentMonth: true, isToday: false, events: [] },
  { day: 7, currentMonth: true, isToday: false, events: [] },
  { day: 8, currentMonth: true, isToday: false, events: [] },
  { day: 9, currentMonth: true, isToday: false, events: [] },
  { day: 10, currentMonth: true, isToday: false, events: [] },
  { day: 11, currentMonth: true, isToday: false, events: [] },
  { day: 12, currentMonth: true, isToday: false, events: [] },
  { day: 13, currentMonth: true, isToday: false, events: [] },
  { day: 14, currentMonth: true, isToday: false, events: [] },
  { day: 15, currentMonth: true, isToday: false, events: [] },
  { day: 16, currentMonth: true, isToday: false, events: [{ type: 'task', title: '提交季度报告' }] },
  { day: 17, currentMonth: true, isToday: true, events: [{ type: 'meeting', title: '部门例会' }] },
  { day: 18, currentMonth: true, isToday: false, events: [{ type: 'meeting', title: '党建工作例会' }] },
  { day: 19, currentMonth: true, isToday: false, events: [] },
  { day: 20, currentMonth: true, isToday: false, events: [{ type: 'activity', title: '"学党史、强信念、跟党走"主题教育活动' }] },
  { day: 21, currentMonth: true, isToday: false, events: [] },
  { day: 22, currentMonth: true, isToday: false, events: [] },
  { day: 23, currentMonth: true, isToday: false, events: [] },
  { day: 24, currentMonth: true, isToday: false, events: [] },
  { day: 25, currentMonth: true, isToday: false, events: [{ type: 'activity', title: '党员志愿服务活动' }] },
  { day: 26, currentMonth: true, isToday: false, events: [] },
  { day: 27, currentMonth: true, isToday: false, events: [] },
  { day: 28, currentMonth: true, isToday: false, events: [{ type: 'activity', title: '党的二十大精神学习交流会' }] },
  { day: 29, currentMonth: true, isToday: false, events: [] },
  { day: 30, currentMonth: true, isToday: false, events: [{ type: 'task', title: '党费收缴情况汇总' }] },
  { day: 31, currentMonth: true, isToday: false, events: [] },
  { day: 1, currentMonth: false, isToday: false, events: [] },
  { day: 2, currentMonth: false, isToday: false, events: [] },
  { day: 3, currentMonth: false, isToday: false, events: [] },
  { day: 4, currentMonth: false, isToday: false, events: [] },
  { day: 5, currentMonth: false, isToday: false, events: [] },
  { day: 6, currentMonth: false, isToday: false, events: [] },
  { day: 7, currentMonth: false, isToday: false, events: [] },
  { day: 8, currentMonth: false, isToday: false, events: [] },
]);

// 获取状态文本
const getStatusText = (status) => {
  const statuses = {
    'pending': '待处理',
    'in-progress': '进行中',
    'completed': '已完成',
    'overdue': '已逾期'
  };
  return statuses[status] || status;
};

// 获取人员状态文本
const getStaffStatusText = (status) => {
  const statuses = {
    'online': '在线',
    'offline': '离线',
    'leave': '请假',
    'busy': '忙碌'
  };
  return statuses[status] || status;
};

// 获取通知类型文本
const getNoticeTypeText = (type) => {
  const types = {
    'notice': '通知',
    'urgent': '紧急',
    'announcement': '公告'
  };
  return types[type] || '通知';
};

// 更新统计数据
const updateStatsData = () => {
  // 模拟不同时间范围的数据
  if (statsTimeRange.value === 'month') {
    partyStats.activityCompletionRate = 85;
    partyStats.memberParticipationRate = 78;
    partyStats.studyPlatformActivity = 92;
    partyStats.duesCollectionRate = 95;
  } else if (statsTimeRange.value === 'quarter') {
    partyStats.activityCompletionRate = 88;
    partyStats.memberParticipationRate = 82;
    partyStats.studyPlatformActivity = 90;
    partyStats.duesCollectionRate = 97;
  } else if (statsTimeRange.value === 'year') {
    partyStats.activityCompletionRate = 90;
    partyStats.memberParticipationRate = 85;
    partyStats.studyPlatformActivity = 88;
    partyStats.duesCollectionRate = 98;
  }
};

// 日历导航
const prevMonth = () => {
  // 简化实现，实际应该更新日历数据
  currentMonth.value = '2024年4月';
};

const nextMonth = () => {
  // 简化实现，实际应该更新日历数据
  currentMonth.value = '2024年6月';
};

// 显示日期事件
const showDayEvents = (day) => {
  if (day.events.length > 0) {
    console.log('日期事件:', day.day, day.events);
    // 实际应用中应该显示事件详情弹窗
  }
};

// 审批操作
const approveActivity = (activityId) => {
  console.log('审批活动:', activityId);
  // 实际应用中应该跳转到审批详情页或显示审批弹窗
};

// 任务操作
const viewTaskDetail = (taskId) => {
  console.log('查看任务详情:', taskId);
  // 实际应用中应该跳转到任务详情页
};

// 活动操作
const viewActivityDetail = (activityId) => {
  console.log('查看活动详情:', activityId);
  // 实际应用中应该跳转到活动详情页
};

// 通知操作
const viewNotice = (noticeId) => {
  console.log('查看通知:', noticeId);
  // 实际应用中应该跳转到通知详情页
};

// 提醒操作
const viewReminder = (reminderId) => {
  console.log('查看提醒:', reminderId);
  // 实际应用中应该跳转到提醒详情页
};

// 模态框操作
const showAddTaskModal = () => {
  console.log('显示新建任务模态框');
  // 实际应用中应该显示新建任务模态框
};

const showAddActivityModal = () => {
  console.log('显示创建活动模态框');
  // 实际应用中应该显示创建活动模态框
};

// 导航方法
const navigateToActivityApprovals = () => {
  console.log('导航到活动审批页面');
  window.location.href = '/activity-approvals';
};

const navigateToTasks = () => {
  console.log('导航到任务管理页面');
  window.location.href = '/tasks';
};

const navigateToStaff = () => {
  console.log('导航到人员管理页面');
  window.location.href = '/staff';
};

const navigateToMemberDevelopment = () => {
  console.log('导航到党员发展页面');
  window.location.href = '/member-development';
};

const navigateToMemberStats = () => {
  console.log('导航到党员统计页面');
  window.location.href = '/member-stats';
};

const navigateToActivities = () => {
  console.log('导航到活动管理页面');
  window.location.href = '/activities';
};

const navigateToNotices = () => {
  console.log('导航到通知公告页面');
  window.location.href = '/notices';
};

const navigateToReminders = () => {
  console.log('导航到工作提醒页面');
  window.location.href = '/reminders';
};

// 生命周期钩子
onMounted(() => {
  console.log('党建工作办公室主管页面已挂载');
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

/* 部门概览样式 */
.department-overview {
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

.staff-icon {
  background-color: #1890ff;
}

.member-icon {
  background-color: #d9251c;
}

.activity-icon {
  background-color: #722ed1;
}

.task-icon {
  background-color: #faad14;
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
  gap: 10px;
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

.btn-add {
  display: flex;
  align-items: center;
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

.btn-add:hover {
  background-color: #c6231a;
}

.add-icon {
  margin-right: 5px;
  font-size: 16px;
}

.panel-body {
  padding: 0;
  height: 300px;
  overflow-y: auto;
}

/* 待审批活动列表 */
.approval-list {
  display: flex;
  flex-direction: column;
}

.approval-item {
  display: flex;
  border-bottom: 1px solid #f0f0f0;
  padding: 15px 20px;
  transition: background-color 0.3s ease;
}

.approval-item:hover {
  background-color: #f9f9f9;
}

.approval-priority {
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

.approval-content {
  flex: 1;
}

.approval-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 5px;
}

.approval-meta {
  font-size: 12px;
  color: #999;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.approval-type {
  background-color: #f9f0ff;
  color: #722ed1;
  padding: 2px 8px;
  border-radius: 10px;
}

.approval-actions {
  display: flex;
  align-items: center;
}

.btn-approve {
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

.btn-approve:hover {
  background-color: #73d13d;
}

/* 任务列表 */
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

.task-status {
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
  color: #fff;
}

.status-pending {
  background-color: #faad14;
}

.status-in-progress {
  background-color: #1890ff;
}

.status-completed {
  background-color: #52c41a;
}

.status-overdue {
  background-color: #f5222d;
}

.task-actions {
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

/* 部门人员列表 */
.staff-list {
  display: flex;
  flex-direction: column;
}

.staff-item {
  display: flex;
  align-items: center;
  border-bottom: 1px solid #f0f0f0;
  padding: 15px 20px;
  transition: background-color 0.3s ease;
}

.staff-item:hover {
  background-color: #f9f9f9;
}

.staff-avatar {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  overflow: hidden;
  margin-right: 15px;
}

.staff-avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.staff-content {
  flex: 1;
}

.staff-name {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 5px;
}

.staff-meta {
  font-size: 12px;
  color: #999;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.staff-position {
  color: #1890ff;
}

.staff-status {
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
  color: #fff;
}

.status-online {
  background-color: #52c41a;
}

.status-offline {
  background-color: #d9d9d9;
}

.status-leave {
  background-color: #faad14;
}

.status-busy {
  background-color: #f5222d;
}

/* 党员发展情况 */
.member-development-stats {
  padding: 20px;
}

.development-item {
  margin-bottom: 20px;
}

.development-label {
  font-size: 14px;
  font-weight: bold;
  margin-bottom: 10px;
}

.development-chart {
  display: flex;
  align-items: center;
}

.progress-bar {
  flex: 1;
  height: 10px;
  background-color: #f0f0f0;
  border-radius: 5px;
  overflow: hidden;
  margin-right: 10px;
}

.progress-fill {
  height: 100%;
  background-color: #d9251c;
  border-radius: 5px;
}

.progress-text {
  width: 40px;
  font-size: 14px;
  color: #d9251c;
  font-weight: bold;
}

.development-actions {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}

/* 活动列表 */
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
}

/* 党建工作统计 */
.stats-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
  padding: 20px;
}

.stats-card {
  padding: 15px;
  border-radius: 4px;
  background-color: #f9f9f9;
  transition: transform 0.3s ease;
}

.stats-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
}

.stats-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 10px;
  color: #333;
}

.stats-value {
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 10px;
  color: #d9251c;
}

.time-selector select {
  height: 32px;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 0 10px;
  font-size: 14px;
}

/* 日历面板 */
.calendar-panel {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  overflow: hidden;
  margin-bottom: 20px;
}

.calendar-navigation {
  display: flex;
  align-items: center;
}

.btn-prev, .btn-next {
  width: 32px;
  height: 32px;
  border: 1px solid #ddd;
  border-radius: 4px;
  background-color: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
}

.current-month {
  margin: 0 15px;
  font-size: 16px;
  font-weight: bold;
}

.calendar-grid {
  padding: 20px;
}

.calendar-weekdays {
  display: grid;
  grid-template-columns: repeat(7, 1fr);
  margin-bottom: 10px;
}

.weekday {
  text-align: center;
  font-weight: bold;
  padding: 10px;
}

.calendar-days {
  display: grid;
  grid-template-columns: repeat(7, 1fr);
  gap: 5px;
}

.calendar-day {
  height: 80px;
  border: 1px solid #f0f0f0;
  border-radius: 4px;
  padding: 5px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.calendar-day:hover {
  background-color: #f9f9f9;
}

.calendar-day:not(.current-month) {
  opacity: 0.5;
}

.calendar-day.today {
  background-color: #f9f0ff;
  border-color: #722ed1;
}

.day-number {
  font-size: 14px;
  font-weight: bold;
  margin-bottom: 5px;
}

.day-events {
  display: flex;
  align-items: center;
  gap: 5px;
}

.event-indicator {
  width: 8px;
  height: 8px;
  border-radius: 50%;
}

.event-meeting {
  background-color: #1890ff;
}

.event-task {
  background-color: #faad14;
}

.event-activity {
  background-color: #d9251c;
}

.event-count {
  font-size: 12px;
  color: #999;
}

/* 通知列表 */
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

/* 工作提醒列表 */
.reminder-list {
  display: flex;
  flex-direction: column;
}

.reminder-item {
  display: flex;
  border-bottom: 1px solid #f0f0f0;
  padding: 15px 20px;
  transition: background-color 0.3s ease;
}

.reminder-item:hover {
  background-color: #f9f9f9;
}

.reminder-priority {
  width: 4px;
  margin-right: 15px;
  border-radius: 2px;
}

.reminder-content {
  flex: 1;
}

.reminder-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 5px;
}

.reminder-meta {
  font-size: 12px;
  color: #999;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.reminder-type {
  background-color: #e6f7ff;
  color: #1890ff;
  padding: 2px 8px;
  border-radius: 10px;
}

.reminder-actions {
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
  .department-overview {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .dashboard-grid {
    grid-template-columns: 1fr;
  }
  
  .stats-grid {
    grid-template-columns: 1fr;
  }
  
  .calendar-day {
    height: 60px;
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
  
  .panel-actions {
    flex-wrap: wrap;
    gap: 5px;
  }
  
  .calendar-days {
    grid-template-columns: repeat(7, 1fr);
  }
  
  .calendar-day {
    height: 50px;
  }
  
  .activity-item, .staff-item, .approval-item, .task-item, .notice-item, .reminder-item {
    flex-direction: column;
  }
  
  .activity-date, .staff-avatar, .approval-priority, .task-priority, .notice-badge, .reminder-priority {
    margin-bottom: 10px;
    margin-right: 0;
  }
  
  .activity-actions, .staff-status, .approval-actions, .task-actions, .notice-actions, .reminder-actions {
    margin-top: 10px;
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
  .department-overview {
    grid-template-columns: 1fr;
  }
  
  .stats-grid {
    grid-template-columns: 1fr;
  }
  
  .nav-links {
    flex-wrap: wrap;
  }
  
  .nav-links li {
    flex: 0 0 50%;
  }
  
  .calendar-weekdays, .calendar-days {
    font-size: 12px;
  }
  
  .calendar-day {
    height: 40px;
  }
  
  .day-events {
    display: none;
  }
}
</style>