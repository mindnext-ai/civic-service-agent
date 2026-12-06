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

    <!-- 二级导航栏 -->
    <div class="sub-nav">
      <div class="container">
        <ul class="sub-nav-links">
          <li><a href="#" class="active">部门管理</a></li>
          <li><a href="#">人员管理</a></li>
          <li><a href="#">任务分配</a></li>
          <li><a href="#">文件审批</a></li>
          <li><a href="#">会议安排</a></li>
          <li><a href="#">数据统计</a></li>
        </ul>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <!-- 系统标题和搜索 -->
        <div class="system-header">
          <div class="system-title">
            <h2>综合工作台</h2>
          </div>
          <div class="search-area">
            <div class="search-box">
              <input type="text" placeholder="搜索功能..." class="search-input" />
              <button class="search-btn">
                <i class="search-icon">🔍</i>
              </button>
            </div>
            <div class="user-info">
              <!-- <span>{{ userName }}</span> -->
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
            <div class="overview-icon task-icon">📋</div>
            <div class="overview-content">
              <div class="overview-value">{{ departmentStats.pendingTasks }}</div>
              <div class="overview-label">待办任务</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="overview-icon approval-icon">📝</div>
            <div class="overview-content">
              <div class="overview-value">{{ departmentStats.pendingApprovals }}</div>
              <div class="overview-label">待审批事项</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="overview-icon meeting-icon">🗓️</div>
            <div class="overview-content">
              <div class="overview-value">{{ departmentStats.upcomingMeetings }}</div>
              <div class="overview-label">近期会议</div>
            </div>
          </div>
        </div>

        <!-- 待审批事项和部门任务 -->
        <div class="dashboard-grid">
          <!-- 待审批事项 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">待审批事项</h3>
              <div class="panel-actions">
                <button class="view-all-btn" @click="navigateToApprovals">查看全部</button>
              </div>
            </div>
            <div class="panel-body">
              <div v-if="pendingApprovals.length > 0" class="approval-list">
                <div v-for="(approval, index) in pendingApprovals" :key="index" class="approval-item">
                  <div class="approval-priority" :class="'priority-' + approval.priority"></div>
                  <div class="approval-content">
                    <div class="approval-title">{{ approval.title }}</div>
                    <div class="approval-meta">
                      <span class="approval-type">{{ approval.type }}</span>
                      <span class="approval-applicant">申请人: {{ approval.applicant }}</span>
                      <span class="approval-time">提交时间: {{ approval.submitTime }}</span>
                    </div>
                  </div>
                  <div class="approval-actions">
                    <button class="btn-approve" @click="approveItem(approval.id)">审批</button>
                  </div>
                </div>
              </div>
              <div v-else class="empty-state">
                <div class="empty-icon">🎉</div>
                <div class="empty-text">暂无待审批事项</div>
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

        <!-- 部门人员和绩效 -->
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

          <!-- 部门绩效 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">部门绩效</h3>
              <div class="panel-actions">
                <div class="time-selector">
                  <select v-model="performanceTimeRange" @change="updatePerformanceData">
                    <option value="week">本周</option>
                    <option value="month">本月</option>
                    <option value="quarter">本季度</option>
                    <option value="year">本年度</option>
                  </select>
                </div>
              </div>
            </div>
            <div class="panel-body">
              <div class="performance-stats">
                <div class="performance-item">
                  <div class="performance-label">任务完成率</div>
                  <div class="performance-chart">
                    <div class="progress-bar">
                      <div class="progress-fill" :style="{ width: performanceData.taskCompletionRate + '%' }"></div>
                    </div>
                    <div class="progress-text">{{ performanceData.taskCompletionRate }}%</div>
                  </div>
                </div>
                <div class="performance-item">
                  <div class="performance-label">按时完成率</div>
                  <div class="performance-chart">
                    <div class="progress-bar">
                      <div class="progress-fill" :style="{ width: performanceData.onTimeCompletionRate + '%' }"></div>
                    </div>
                    <div class="progress-text">{{ performanceData.onTimeCompletionRate }}%</div>
                  </div>
                </div>
                <div class="performance-item">
                  <div class="performance-label">文件处理效率</div>
                  <div class="performance-chart">
                    <div class="progress-bar">
                      <div class="progress-fill" :style="{ width: performanceData.documentProcessingEfficiency + '%' }"></div>
                    </div>
                    <div class="progress-text">{{ performanceData.documentProcessingEfficiency }}%</div>
                  </div>
                </div>
                <div class="performance-item">
                  <div class="performance-label">服务满意度</div>
                  <div class="performance-chart">
                    <div class="progress-bar">
                      <div class="progress-fill" :style="{ width: performanceData.serviceSatisfaction + '%' }"></div>
                    </div>
                    <div class="progress-text">{{ performanceData.serviceSatisfaction }}%</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 近期会议和文件管理 -->
        <div class="dashboard-grid">
          <!-- 近期会议 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">近期会议</h3>
              <div class="panel-actions">
                <button class="btn-add" @click="showAddMeetingModal">
                  <i class="add-icon">+</i> 安排会议
                </button>
                <button class="view-all-btn" @click="navigateToMeetings">查看全部</button>
              </div>
            </div>
            <div class="panel-body">
              <div v-if="upcomingMeetings.length > 0" class="meeting-list">
                <div v-for="(meeting, index) in upcomingMeetings" :key="index" class="meeting-item">
                  <div class="meeting-date">
                    <div class="date-day">{{ meeting.day }}</div>
                    <div class="date-month">{{ meeting.month }}</div>
                  </div>
                  <div class="meeting-content">
                    <div class="meeting-title">{{ meeting.title }}</div>
                    <div class="meeting-meta">
                      <span class="meeting-time">{{ meeting.time }}</span>
                      <span class="meeting-location">{{ meeting.location }}</span>
                      <span class="meeting-organizer">组织者: {{ meeting.organizer }}</span>
                    </div>
                  </div>
                  <div class="meeting-actions">
                    <button class="btn-view" @click="viewMeetingDetail(meeting.id)">详情</button>
                  </div>
                </div>
              </div>
              <div v-else class="empty-state">
                <div class="empty-icon">🗓️</div>
                <div class="empty-text">暂无近期会议</div>
              </div>
            </div>
          </div>

          <!-- 文件管理 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">文件管理</h3>
              <div class="panel-actions">
                <button class="btn-add" @click="showAddDocumentModal">
                  <i class="add-icon">+</i> 上传文件
                </button>
                <button class="view-all-btn" @click="navigateToDocuments">查看全部</button>
              </div>
            </div>
            <div class="panel-body">
              <div v-if="recentDocuments.length > 0" class="document-list">
                <div v-for="(document, index) in recentDocuments" :key="index" class="document-item">
                  <div class="document-icon" :class="'document-' + document.type">
                    {{ getDocumentIcon(document.type) }}
                  </div>
                  <div class="document-content">
                    <div class="document-title">{{ document.title }}</div>
                    <div class="document-meta">
                      <span class="document-time">{{ document.uploadTime }}</span>
                      <span class="document-uploader">上传者: {{ document.uploader }}</span>
                      <span class="document-size">{{ document.size }}</span>
                    </div>
                  </div>
                  <div class="document-actions">
                    <button class="btn-download" @click="downloadDocument(document.id)">下载</button>
                    <button class="btn-view" @click="viewDocument(document.id)">查看</button>
                  </div>
                </div>
              </div>
              <div v-else class="empty-state">
                <div class="empty-icon">📄</div>
                <div class="empty-text">暂无文件</div>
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
const userName = ref('李主任');
// 部门统计
const departmentStats = reactive({
  staffCount: 12,
  pendingTasks: 8,
  pendingApprovals: 5,
  upcomingMeetings: 3
});

// 待审批事项
const pendingApprovals = ref([
  {
    id: 1,
    title: '关于举办2024年下曲镇乡村振兴培训班的申请',
    type: '活动申请',
    applicant: '张小明',
    submitTime: '2024-05-15 09:30',
    priority: 'high'
  },
  {
    id: 2,
    title: '社会事务办公室办公设备采购申请',
    type: '采购申请',
    applicant: '王芳',
    submitTime: '2024-05-14 16:45',
    priority: 'medium'
  },
  {
    id: 3,
    title: '关于调整东村基础设施建设计划的请示',
    type: '工作请示',
    applicant: '刘洋',
    submitTime: '2024-05-13 11:20',
    priority: 'high'
  },
  {
    id: 4,
    title: '张小明请假申请',
    type: '请假申请',
    applicant: '张小明',
    submitTime: '2024-05-12 14:30',
    priority: 'low'
  }
]);

// 部门任务
const departmentTasks = ref([
  {
    id: 1,
    title: '2024年第二季度工作计划制定',
    assignee: '王芳',
    deadline: '2024-05-25',
    status: 'in-progress',
    priority: 'high'
  },
  {
    id: 2,
    title: '镇政府工作例会会议纪要整理',
    assignee: '张小明',
    deadline: '2024-05-18',
    status: 'in-progress',
    priority: 'medium'
  },
  {
    id: 3,
    title: '东村民生问题调研报告',
    assignee: '刘洋',
    deadline: '2024-05-25',
    status: 'pending',
    priority: 'medium'
  },
  {
    id: 4,
    title: '2024年上半年工作总结报告',
    assignee: '李主任',
    deadline: '2024-06-15',
    status: 'pending',
    priority: 'high'
  }
]);

// 部门人员
const departmentStaff = ref([
  {
    id: 1,
    name: '张小明',
    position: '文秘',
    currentTasks: 3,
    status: 'online',
    avatar: '/image/avatar-1.png'
  },
  {
    id: 2,
    name: '王芳',
    position: '综合文员',
    currentTasks: 2,
    status: 'online',
    avatar: '/image/avatar-2.png'
  },
  {
    id: 3,
    name: '刘洋',
    position: '信息员',
    currentTasks: 1,
    status: 'offline',
    avatar: '/image/avatar-3.png'
  },
  {
    id: 4,
    name: '陈静',
    position: '档案管理员',
    currentTasks: 2,
    status: 'online',
    avatar: '/image/avatar-4.png'
  }
]);

// 部门绩效
const performanceTimeRange = ref('month');
const performanceData = reactive({
  taskCompletionRate: 85,
  onTimeCompletionRate: 92,
  documentProcessingEfficiency: 78,
  serviceSatisfaction: 95
});

// 近期会议
const upcomingMeetings = ref([
  {
    id: 1,
    title: '党政办公室工作例会',
    day: '18',
    month: '5月',
    time: '09:00-10:30',
    location: '镇政府二楼会议室',
    organizer: '李主任'
  },
  {
    id: 2,
    title: '2024年第二季度工作计划讨论会',
    day: '20',
    month: '5月',
    time: '14:00-16:00',
    location: '镇政府一楼大会议室',
    organizer: '镇长办公室'
  },
  {
    id: 3,
    title: '信息化建设工作推进会',
    day: '22',
    month: '5月',
    time: '10:00-11:30',
    location: '镇政府二楼会议室',
    organizer: '李主任'
  }
]);

// 文件管理
const recentDocuments = ref([
  {
    id: 1,
    title: '2024年第一季度工作总结.docx',
    type: 'word',
    uploadTime: '2024-05-15 14:30',
    uploader: '李主任',
    size: '2.5MB'
  },
  {
    id: 2,
    title: '下曲镇2024年财政预算.xlsx',
    type: 'excel',
    uploadTime: '2024-05-14 09:15',
    uploader: '财政所',
    size: '1.8MB'
  },
  {
    id: 3,
    title: '关于加强基层治理的实施方案.pdf',
    type: 'pdf',
    uploadTime: '2024-05-12 16:40',
    uploader: '镇长办公室',
    size: '3.2MB'
  },
  {
    id: 4,
    title: '2024年乡村振兴工作计划.pptx',
    type: 'ppt',
    uploadTime: '2024-05-10 11:20',
    uploader: '农业农村办',
    size: '5.6MB'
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
  { day: 18, currentMonth: true, isToday: false, events: [{ type: 'meeting', title: '党政办公室工作例会' }] },
  { day: 19, currentMonth: true, isToday: false, events: [] },
  { day: 20, currentMonth: true, isToday: false, events: [{ type: 'meeting', title: '2024年第二季度工作计划讨论会' }, { type: 'task', title: '提交工作计划' }] },
  { day: 21, currentMonth: true, isToday: false, events: [] },
  { day: 22, currentMonth: true, isToday: false, events: [{ type: 'meeting', title: '信息化建设工作推进会' }] },
  { day: 23, currentMonth: true, isToday: false, events: [] },
  { day: 24, currentMonth: true, isToday: false, events: [] },
  { day: 25, currentMonth: true, isToday: false, events: [{ type: 'task', title: '东村民生问题调研报告截止' }] },
  { day: 26, currentMonth: true, isToday: false, events: [] },
  { day: 27, currentMonth: true, isToday: false, events: [] },
  { day: 28, currentMonth: true, isToday: false, events: [] },
  { day: 29, currentMonth: true, isToday: false, events: [] },
  { day: 30, currentMonth: true, isToday: false, events: [] },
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

// 获取文档图标
const getDocumentIcon = (type) => {
  const icons = {
    'word': '📝',
    'excel': '📊',
    'pdf': '📄',
    'ppt': '📑',
    'image': '🖼️',
    'other': '📁'
  };
  return icons[type] || '📁';
};

// 更新绩效数据
const updatePerformanceData = () => {
  // 模拟不同时间范围的数据
  if (performanceTimeRange.value === 'week') {
    performanceData.taskCompletionRate = 80;
    performanceData.onTimeCompletionRate = 88;
    performanceData.documentProcessingEfficiency = 75;
    performanceData.serviceSatisfaction = 92;
  } else if (performanceTimeRange.value === 'month') {
    performanceData.taskCompletionRate = 85;
    performanceData.onTimeCompletionRate = 92;
    performanceData.documentProcessingEfficiency = 78;
    performanceData.serviceSatisfaction = 95;
  } else if (performanceTimeRange.value === 'quarter') {
    performanceData.taskCompletionRate = 87;
    performanceData.onTimeCompletionRate = 90;
    performanceData.documentProcessingEfficiency = 82;
    performanceData.serviceSatisfaction = 94;
  } else if (performanceTimeRange.value === 'year') {
    performanceData.taskCompletionRate = 90;
    performanceData.onTimeCompletionRate = 93;
    performanceData.documentProcessingEfficiency = 85;
    performanceData.serviceSatisfaction = 96;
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
const approveItem = (approvalId) => {
  console.log('审批事项:', approvalId);
  // 实际应用中应该跳转到审批详情页或显示审批弹窗
};

// 任务操作
const viewTaskDetail = (taskId) => {
  console.log('查看任务详情:', taskId);
  // 实际应用中应该跳转到任务详情页
};

// 会议操作
const viewMeetingDetail = (meetingId) => {
  console.log('查看会议详情:', meetingId);
  // 实际应用中应该跳转到会议详情页
};

// 文档操作
const downloadDocument = (documentId) => {
  console.log('下载文档:', documentId);
  // 实际应用中应该触发文档下载
};

const viewDocument = (documentId) => {
  console.log('查看文档:', documentId);
  // 实际应用中应该跳转到文档预览页
};

// 模态框操作
const showAddTaskModal = () => {
  console.log('显示新建任务模态框');
  // 实际应用中应该显示新建任务模态框
};

const showAddMeetingModal = () => {
  console.log('显示安排会议模态框');
  // 实际应用中应该显示安排会议模态框
};

const showAddDocumentModal = () => {
  console.log('显示上传文件模态框');
  // 实际应用中应该显示上传文件模态框
};

// 导航方法
const navigateToApprovals = () => {
  console.log('导航到审批管理页面');
  window.location.href = '/approvals';
};

const navigateToTasks = () => {
  console.log('导航到任务管理页面');
  window.location.href = '/tasks';
};

const navigateToStaff = () => {
  console.log('导航到人员管理页面');
  window.location.href = '/staff';
};

const navigateToMeetings = () => {
  console.log('导航到会议管理页面');
  window.location.href = '/meetings';
};

const navigateToDocuments = () => {
  console.log('导航到文件管理页面');
  window.location.href = '/documents';
};

// 生命周期钩子
onMounted(() => {
  console.log('党政综合办公室主管页面已挂载');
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

.task-icon {
  background-color: #faad14;
}

.approval-icon {
  background-color: #722ed1;
}

.meeting-icon {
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
  background-color: #1890ff;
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
  color: #1890ff;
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
  background-color: #1890ff;
  color: #fff;
  cursor: pointer;
  font-size: 14px;
  transition: background-color 0.3s ease;
}

.btn-add:hover {
  background-color: #40a9ff;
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

/* 待审批事项列表 */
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
  background-color: #e6f7ff;
  color: #1890ff;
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

/* 部门绩效 */
.performance-stats {
  padding: 20px;
}

.performance-item {
  margin-bottom: 20px;
}

.performance-label {
  font-size: 14px;
  font-weight: bold;
  margin-bottom: 10px;
}

.performance-chart {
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
  background-color: #1890ff;
  border-radius: 5px;
}

.progress-text {
  width: 40px;
  font-size: 14px;
  color: #1890ff;
  font-weight: bold;
}

.time-selector select {
  height: 32px;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 0 10px;
  font-size: 14px;
}

/* 会议列表 */
.meeting-list {
  display: flex;
  flex-direction: column;
}

.meeting-item {
  display: flex;
  border-bottom: 1px solid #f0f0f0;
  padding: 15px 20px;
  transition: background-color 0.3s ease;
}

.meeting-item:hover {
  background-color: #f9f9f9;
}

.meeting-date {
  width: 60px;
  height: 60px;
  background-color: #1890ff;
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

.meeting-actions {
  display: flex;
  align-items: center;
}

/* 文档列表 */
.document-list {
  display: flex;
  flex-direction: column;
}

.document-item {
  display: flex;
  align-items: center;
  border-bottom: 1px solid #f0f0f0;
  padding: 15px 20px;
  transition: background-color 0.3s ease;
}

.document-item:hover {
  background-color: #f9f9f9;
}

.document-icon {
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

.document-word {
  background-color: #1890ff;
}

.document-excel {
  background-color: #52c41a;
}

.document-pdf {
  background-color: #f5222d;
}

.document-ppt {
  background-color: #fa8c16;
}

.document-image {
  background-color: #722ed1;
}

.document-other {
  background-color: #d9d9d9;
}

.document-content {
  flex: 1;
}

.document-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 5px;
}

.document-meta {
  font-size: 12px;
  color: #999;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.document-actions {
  display: flex;
  align-items: center;
  gap: 10px;
}

.btn-download {
  height: 32px;
  padding: 0 15px;
  border: 1px solid #52c41a;
  border-radius: 4px;
  background-color: #fff;
  color: #52c41a;
  cursor: pointer;
  font-size: 14px;
  transition: all 0.3s ease;
}

.btn-download:hover {
  background-color: #52c41a;
  color: #fff;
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
  background-color: #e6f7ff;
  border-color: #1890ff;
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

.event-deadline {
  background-color: #f5222d;
}

.event-count {
  font-size: 12px;
  color: #999;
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
  
  .meeting-item, .document-item, .approval-item, .task-item, .staff-item {
    flex-direction: column;
  }
  
  .meeting-date, .document-icon, .staff-avatar {
    margin-bottom: 10px;
    margin-right: 0;
  }
  
  .meeting-actions, .document-actions, .approval-actions, .task-actions {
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