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
          <li><a href="#">窗口人员绩效管理</a></li>
          <li><a href="#">村（社区）便民服务站点指导</a></li>
          <li><a href="#">系统设置</a></li>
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
            <div class="overview-icon case-icon">📁</div>
            <div class="overview-content">
              <div class="overview-value">{{ departmentStats.totalCases }}</div>
              <div class="overview-label">本月案件</div>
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
            <div class="overview-icon rate-icon">📊</div>
            <div class="overview-content">
              <div class="overview-value">{{ departmentStats.completionRate }}%</div>
              <div class="overview-label">任务完成率</div>
            </div>
          </div>
        </div>

        <!-- 快捷操作区域 -->
        <div class="quick-actions-section">
          <h3 class="section-title">快捷操作</h3>
          <div class="quick-actions-grid">
            <div class="quick-action-card" v-for="(action, index) in quickActions" :key="index" @click="performQuickAction(action.id)">
              <div class="quick-action-icon" :class="action.iconClass">
                <i>{{ action.icon }}</i>
              </div>
              <div class="quick-action-text">{{ action.title }}</div>
            </div>
          </div>
        </div>

        <!-- 待审批事项和部门人员 -->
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
                      <span class="approval-type">{{ getApprovalTypeText(approval.type) }}</span>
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

          <!-- 部门人员 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">部门人员</h3>
              <div class="panel-actions">
                <button class="btn-add" @click="showAddStaffModal">
                  <i class="add-icon">+</i> 添加人员
                </button>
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
        </div>

        <!-- 任务分配 -->
        <div class="dashboard-panel">
          <div class="panel-header">
            <h3 class="panel-title">任务分配</h3>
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
                  <button class="btn-edit" @click="editTask(task.id)">编辑</button>
                </div>
              </div>
            </div>
            <div v-else class="empty-state">
              <div class="empty-icon">📋</div>
              <div class="empty-text">暂无任务</div>
            </div>
          </div>
        </div>

        <!-- 案件管理 -->
        <div class="cases-section">
          <div class="section-header">
            <h3>案件管理</h3>
            <div class="section-actions">
              <button class="btn-add" @click="showAddCaseModal">
                <i class="add-icon">+</i> 新建案件
              </button>
              <button class="view-all-btn" @click="navigateToCases">查看全部</button>
            </div>
          </div>
          <div class="cases-grid">
            <div v-for="(caseItem, index) in cases" :key="index" class="case-card">
              <div class="case-header" :class="getCaseHeaderClass(caseItem.type)">
                <div class="case-type">{{ getCaseTypeText(caseItem.type) }}</div>
                <div class="case-status" :class="'status-' + caseItem.status">{{ getCaseStatusText(caseItem.status) }}</div>
              </div>
              <div class="case-body">
                <h4 class="case-title">{{ caseItem.title }}</h4>
                <div class="case-info">
                  <div class="info-item">
                    <div class="info-label">负责人</div>
                    <div class="info-value">{{ caseItem.handler }}</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">立案日期</div>
                    <div class="info-value">{{ caseItem.startDate }}</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">截止日期</div>
                    <div class="info-value">{{ caseItem.endDate }}</div>
                  </div>
                </div>
                <div class="case-progress">
                  <div class="progress-label">处理进度: {{ caseItem.progress }}%</div>
                  <div class="progress-bar">
                    <div class="progress-fill" :style="{ width: caseItem.progress + '%' }"></div>
                  </div>
                </div>
              </div>
              <div class="case-footer">
                <button class="btn-detail" @click="viewCaseDetail(caseItem.id)">查看详情</button>
                <button class="btn-edit" @click="editCase(caseItem.id)">编辑</button>
              </div>
            </div>
          </div>
        </div>

        <!-- 执法数据统计和上级通知 -->
        <div class="dashboard-grid">
          <!-- 执法数据统计 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h3 class="panel-title">执法数据统计</h3>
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
                  <div class="stats-title">案件处理率</div>
                  <div class="stats-value">{{ enforcementStats.caseCompletionRate }}%</div>
                  <div class="stats-chart">
                    <div class="progress-bar">
                      <div class="progress-fill" :style="{ width: enforcementStats.caseCompletionRate + '%' }"></div>
                    </div>
                  </div>
                </div>
                <div class="stats-card">
                  <div class="stats-title">任务完成率</div>
                  <div class="stats-value">{{ enforcementStats.taskCompletionRate }}%</div>
                  <div class="stats-chart">
                    <div class="progress-bar">
                      <div class="progress-fill" :style="{ width: enforcementStats.taskCompletionRate + '%' }"></div>
                    </div>
                  </div>
                </div>
                <div class="stats-card">
                  <div class="stats-title">巡检覆盖率</div>
                  <div class="stats-value">{{ enforcementStats.inspectionCoverageRate }}%</div>
                  <div class="stats-chart">
                    <div class="progress-bar">
                      <div class="progress-fill" :style="{ width: enforcementStats.inspectionCoverageRate + '%' }"></div>
                    </div>
                  </div>
                </div>
                <div class="stats-card">
                  <div class="stats-title">投诉解决率</div>
                  <div class="stats-value">{{ enforcementStats.complaintResolutionRate }}%</div>
                  <div class="stats-chart">
                    <div class="progress-bar">
                      <div class="progress-fill" :style="{ width: enforcementStats.complaintResolutionRate + '%' }"></div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>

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
                <div class="empty-icon">📢</div>
                <div class="empty-text">暂无上级通知</div>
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

    <!-- 模态框 -->
    <div class="modal" v-if="showModal">
      <div class="modal-content">
        <div class="modal-header" :class="modalData.headerClass">
          <h3 class="modal-title">{{ modalData.title }}</h3>
          <button class="close-btn" @click="closeModal">×</button>
        </div>
        <div class="modal-body">
          <!-- 添加人员表单 -->
          <div v-if="modalData.type === 'addStaff'" class="form-container">
            <div class="form-group">
              <label for="staffName">姓名</label>
              <input type="text" id="staffName" v-model="modalData.formData.name" class="form-control" />
            </div>
            <div class="form-group">
              <label for="staffPosition">职位</label>
              <input type="text" id="staffPosition" v-model="modalData.formData.position" class="form-control" />
            </div>
            <div class="form-group">
              <label for="staffPhone">联系电话</label>
              <input type="text" id="staffPhone" v-model="modalData.formData.phone" class="form-control" />
            </div>
            <div class="form-group">
              <label for="staffEmail">电子邮箱</label>
              <input type="email" id="staffEmail" v-model="modalData.formData.email" class="form-control" />
            </div>
          </div>

          <!-- 添加任务表单 -->
          <div v-if="modalData.type === 'addTask'" class="form-container">
            <div class="form-group">
              <label for="taskTitle">任务标题</label>
              <input type="text" id="taskTitle" v-model="modalData.formData.title" class="form-control" />
            </div>
            <div class="form-group">
              <label for="taskAssignee">负责人</label>
              <select id="taskAssignee" v-model="modalData.formData.assignee" class="form-control">
                <option v-for="staff in departmentStaff" :key="staff.id" :value="staff.name">{{ staff.name }}</option>
              </select>
            </div>
            <div class="form-group">
              <label for="taskDeadline">截止日期</label>
              <input type="date" id="taskDeadline" v-model="modalData.formData.deadline" class="form-control" />
            </div>
            <div class="form-group">
              <label for="taskPriority">优先级</label>
              <select id="taskPriority" v-model="modalData.formData.priority" class="form-control">
                <option value="high">高</option>
                <option value="medium">中</option>
                <option value="low">低</option>
              </select>
            </div>
            <div class="form-group">
              <label for="taskDescription">任务描述</label>
              <textarea id="taskDescription" v-model="modalData.formData.description" class="form-control" rows="3"></textarea>
            </div>
          </div>

          <!-- 添加案件表单 -->
          <div v-if="modalData.type === 'addCase'" class="form-container">
            <div class="form-group">
              <label for="caseTitle">案件标题</label>
              <input type="text" id="caseTitle" v-model="modalData.formData.title" class="form-control" />
            </div>
            <div class="form-group">
              <label for="caseType">案件类型</label>
              <select id="caseType" v-model="modalData.formData.type" class="form-control">
                <option value="complaint">投诉处理</option>
                <option value="inspection">执法检查</option>
                <option value="investigation">调查取证</option>
                <option value="penalty">行政处罚</option>
              </select>
            </div>
            <div class="form-group">
              <label for="caseHandler">负责人</label>
              <select id="caseHandler" v-model="modalData.formData.handler" class="form-control">
                <option v-for="staff in departmentStaff" :key="staff.id" :value="staff.name">{{ staff.name }}</option>
              </select>
            </div>
            <div class="form-group">
              <label for="caseStartDate">立案日期</label>
              <input type="date" id="caseStartDate" v-model="modalData.formData.startDate" class="form-control" />
            </div>
            <div class="form-group">
              <label for="caseEndDate">截止日期</label>
              <input type="date" id="caseEndDate" v-model="modalData.formData.endDate" class="form-control" />
            </div>
            <div class="form-group">
              <label for="caseDescription">案件描述</label>
              <textarea id="caseDescription" v-model="modalData.formData.description" class="form-control" rows="3"></textarea>
            </div>
          </div>

          <!-- 日历事件详情 -->
          <div v-if="modalData.type === 'dayEvents'" class="day-events-container">
            <h4>{{ modalData.date }} 事件</h4>
            <div v-if="modalData.events.length > 0" class="events-list">
              <div v-for="(event, index) in modalData.events" :key="index" class="event-item">
                <div class="event-indicator" :class="'event-' + event.type"></div>
                <div class="event-content">
                  <div class="event-title">{{ event.title }}</div>
                  <div class="event-time">{{ event.time || '全天' }}</div>
                </div>
              </div>
            </div>
            <div v-else class="empty-events">
              <p>当日无事件</p>
            </div>
          </div>
        </div>
        <div class="modal-footer">
          <button class="btn cancel-btn" @click="closeModal">取消</button>
          <button v-if="['addStaff', 'addTask', 'addCase'].includes(modalData.type)" class="btn confirm-btn" @click="saveModalData">保存</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue';

// 用户信息
const userName = ref('李主任');
const userRole = ref('主管');
const searchQuery = ref('');

// 部门统计
const departmentStats = reactive({
  staffCount: 8,
  totalCases: 24,
  pendingApprovals: 12,
  completionRate: 82
});

// 快捷操作
const quickActions = [
  { id: 'addCase', title: '新建案件', icon: '📁', iconClass: 'blue-bg' },
  { id: 'addTask', title: '分配任务', icon: '📝', iconClass: 'red-bg' },
  { id: 'addStaff', title: '添加人员', icon: '👥', iconClass: 'green-bg' },
  { id: 'viewStats', title: '查看统计', icon: '📊', iconClass: 'purple-bg' },
  { id: 'approveItems', title: '批量审批', icon: '✅', iconClass: 'orange-bg' },
  { id: 'exportData', title: '导出数据', icon: '📤', iconClass: 'teal-bg' }
];

// 待审批事项
const pendingApprovals = ref([
  {
    id: 1,
    title: '城南区域占道经营整治行动申请',
    type: 'action',
    applicant: '张执法',
    submitTime: '2024-05-15 09:30',
    priority: 'high'
  },
  {
    id: 2,
    title: '农贸市场卫生执法检查报告审批',
    type: 'report',
    applicant: '王执法',
    submitTime: '2024-05-14 16:45',
    priority: 'medium'
  },
  {
    id: 3,
    title: '东湖公园噪音扰民处罚决定书审批',
    type: 'penalty',
    applicant: '刘执法',
    submitTime: '2024-05-13 11:20',
    priority: 'high'
  },
  {
    id: 4,
    title: '执法人员培训计划审批',
    type: 'training',
    applicant: '赵执法',
    submitTime: '2024-05-12 14:30',
    priority: 'medium'
  }
]);

// 部门人员
const departmentStaff = ref([
  {
    id: 1,
    name: '张执法',
    position: '执法人员',
    currentTasks: 3,
    status: 'online',
    avatar: '/image/avatar-1.png'
  },
  {
    id: 2,
    name: '王执法',
    position: '执法人员',
    currentTasks: 2,
    status: 'online',
    avatar: '/image/avatar-2.png'
  },
  {
    id: 3,
    name: '刘执法',
    position: '执法人员',
    currentTasks: 2,
    status: 'offline',
    avatar: '/image/avatar-3.png'
  },
  {
    id: 4,
    name: '赵执法',
    position: '执法人员',
    currentTasks: 1,
    status: 'online',
    avatar: '/image/avatar-4.png'
  },
  {
    id: 5,
    name: '陈执法',
    position: '执法人员',
    currentTasks: 2,
    status: 'offline',
    avatar: '/image/avatar-5.png'
  }
]);

// 部门任务
const departmentTasks = ref([
  {
    id: 1,
    title: '集中开展餐饮单位食品安全检查',
    assignee: '张执法',
    deadline: '2024-05-20',
    status: 'in-progress',
    priority: 'high'
  },
  {
    id: 2,
    title: '整理4月份执法数据统计',
    assignee: '王执法',
    deadline: '2024-05-18',
    status: 'in-progress',
    priority: 'medium'
  },
  {
    id: 3,
    title: '城南区域占道经营整治行动',
    assignee: '刘执法',
    deadline: '2024-05-22',
    status: 'pending',
    priority: 'high'
  },
  {
    id: 4,
    title: '建筑工地安全生产检查',
    assignee: '赵执法',
    deadline: '2024-05-25',
    status: 'pending',
    priority: 'medium'
  }
]);

// 案件列表
const cases = ref([
  {
    id: 1,
    title: '城南区域占道经营投诉处理',
    type: 'complaint',
    handler: '张执法',
    startDate: '2024-05-12',
    endDate: '2024-05-26',
    progress: 45,
    status: 'in-progress'
  },
  {
    id: 2,
    title: '农贸市场卫生执法检查',
    type: 'inspection',
    handler: '王执法',
    startDate: '2024-05-14',
    endDate: '2024-05-28',
    progress: 30,
    status: 'in-progress'
  },
  {
    id: 3,
    title: '东湖公园噪音扰民调查',
    type: 'investigation',
    handler: '刘执法',
    startDate: '2024-05-15',
    endDate: '2024-05-29',
    progress: 20,
    status: 'in-progress'
  },
  {
    id: 4,
    title: '无证摊贩行政处罚',
    type: 'penalty',
    handler: '赵执法',
    startDate: '2024-05-10',
    endDate: '2024-05-24',
    progress: 75,
    status: 'in-progress'
  }
]);

// 执法数据统计
const statsTimeRange = ref('month');
const enforcementStats = reactive({
  caseCompletionRate: 68,
  taskCompletionRate: 82,
  inspectionCoverageRate: 75,
  complaintResolutionRate: 90
});

// 上级通知
const superiorNotices = ref([
  {
    id: 1,
    title: '关于开展2024年度行政执法案卷评查工作的通知',
    time: '2024-05-15 09:30',
    from: '县政府办公室',
    type: 'notice'
  },
  {
    id: 2,
    title: '关于加强夏季食品安全监管工作的紧急通知',
    time: '2024-05-14 16:45',
    from: '县市场监管局',
    type: 'urgent'
  },
  {
    id: 3,
    title: '2024年度行政执法工作目标任务分解',
    time: '2024-05-13 11:20',
    from: '县政府办公室',
    type: 'announcement'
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
  { day: 16, currentMonth: true, isToday: false, events: [{ type: 'task', title: '提交执法报告', time: '14:00' }] },
  { day: 17, currentMonth: true, isToday: true, events: [{ type: 'meeting', title: '部门例会', time: '09:30' }] },
  { day: 18, currentMonth: true, isToday: false, events: [{ type: 'action', title: '联合执法行动', time: '10:00' }] },
  { day: 19, currentMonth: true, isToday: false, events: [] },
  { day: 20, currentMonth: true, isToday: false, events: [{ type: 'deadline', title: '执法检查报告截止' }] },
  { day: 21, currentMonth: true, isToday: false, events: [] },
  { day: 22, currentMonth: true, isToday: false, events: [] },
  { day: 23, currentMonth: true, isToday: false, events: [] },
  { day: 24, currentMonth: true, isToday: false, events: [] },
  { day: 25, currentMonth: true, isToday: false, events: [{ type: 'meeting', title: '执法工作推进会', time: '14:30' }] },
  { day: 26, currentMonth: true, isToday: false, events: [] },
  { day: 27, currentMonth: true, isToday: false, events: [] },
  { day: 28, currentMonth: true, isToday: false, events: [{ type: 'meeting', title: '县执法工作会议', time: '09:00' }] },
  { day: 29, currentMonth: true, isToday: false, events: [] },
  { day: 30, currentMonth: true, isToday: false, events: [{ type: 'deadline', title: '月度工作总结截止' }] },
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

// 模态框状态
const showModal = ref(false);
const modalData = reactive({
  type: '',
  title: '',
  headerClass: '',
  formData: {},
  date: '',
  events: []
});

// 获取审批类型文本
const getApprovalTypeText = (type) => {
  const types = {
    'action': '执法行动',
    'report': '执法报告',
    'penalty': '处罚决定',
    'training': '培训计划'
  };
  return types[type] || '其他申请';
};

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

// 获取案件类型文本
const getCaseTypeText = (type) => {
  const types = {
    'complaint': '投诉处理',
    'inspection': '执法检查',
    'investigation': '调查取证',
    'penalty': '行政处罚'
  };
  return types[type] || '其他案件';
};

// 获取案件状态文本
const getCaseStatusText = (status) => {
  const statuses = {
    'pending': '未开始',
    'in-progress': '进行中',
    'completed': '已完成',
    'suspended': '已暂停'
  };
  return statuses[status] || status;
};

// 获取案件头部类名
const getCaseHeaderClass = (type) => {
  const classes = {
    'complaint': 'orange-bg',
    'inspection': 'blue-bg',
    'investigation': 'purple-bg',
    'penalty': 'red-bg'
  };
  return classes[type] || 'blue-bg';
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

// 搜索方法
const performSearch = () => {
  if (!searchQuery.value) return;
  console.log(`正在搜索: ${searchQuery.value}`);
  // 实际应用中这里应该进行搜索逻辑处理
  searchQuery.value = '';
};

// 快捷操作方法
const performQuickAction = (actionId) => {
  switch (actionId) {
    case 'addCase':
      showAddCaseModal();
      break;
    case 'addTask':
      showAddTaskModal();
      break;
    case 'addStaff':
      showAddStaffModal();
      break;
    case 'viewStats':
      alert('查看统计功能正在开发中');
      break;
    case 'approveItems':
      alert('批量审批功能正在开发中');
      break;
    case 'exportData':
      alert('导出数据功能正在开发中');
      break;
    default:
      break;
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

const editTask = (taskId) => {
  console.log('编辑任务:', taskId);
  // 实际应用中应该跳转到任务编辑页面或显示编辑弹窗
};

// 案件操作
const viewCaseDetail = (caseId) => {
  console.log('查看案件详情:', caseId);
  // 实际应用中应该跳转到案件详情页
};

const editCase = (caseId) => {
  console.log('编辑案件:', caseId);
  // 实际应用中应该跳转到案件编辑页面或显示编辑弹窗
};

// 通知操作
const viewNotice = (noticeId) => {
  console.log('查看通知:', noticeId);
  // 实际应用中应该跳转到通知详情页
};

// 更新统计数据
const updateStatsData = () => {
  // 模拟不同时间范围的数据
  if (statsTimeRange.value === 'month') {
    enforcementStats.caseCompletionRate = 68;
    enforcementStats.taskCompletionRate = 82;
    enforcementStats.inspectionCoverageRate = 75;
    enforcementStats.complaintResolutionRate = 90;
  } else if (statsTimeRange.value === 'quarter') {
    enforcementStats.caseCompletionRate = 72;
    enforcementStats.taskCompletionRate = 85;
    enforcementStats.inspectionCoverageRate = 80;
    enforcementStats.complaintResolutionRate = 92;
  } else if (statsTimeRange.value === 'year') {
    enforcementStats.caseCompletionRate = 75;
    enforcementStats.taskCompletionRate = 88;
    enforcementStats.inspectionCoverageRate = 85;
    enforcementStats.complaintResolutionRate = 95;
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
  if (day.currentMonth) {
    modalData.type = 'dayEvents';
    modalData.title = '日程详情';
    modalData.headerClass = 'blue';
    modalData.date = `2024年5月${day.day}日`;
    modalData.events = day.events;
    showModal.value = true;
  }
};

// 模态框操作
const showAddStaffModal = () => {
  modalData.type = 'addStaff';
  modalData.title = '添加人员';
  modalData.headerClass = 'green';
  modalData.formData = {
    name: '',
    position: '',
    phone: '',
    email: ''
  };
  showModal.value = true;
};

const showAddTaskModal = () => {
  modalData.type = 'addTask';
  modalData.title = '新建任务';
  modalData.headerClass = 'red';
  modalData.formData = {
    title: '',
    assignee: '',
    deadline: '',
    priority: 'medium',
    description: ''
  };
  showModal.value = true;
};

const showAddCaseModal = () => {
  modalData.type = 'addCase';
  modalData.title = '新建案件';
  modalData.headerClass = 'blue';
  modalData.formData = {
    title: '',
    type: 'complaint',
    handler: '',
    startDate: '',
    endDate: '',
    description: ''
  };
  showModal.value = true;
};

const closeModal = () => {
  showModal.value = false;
};

const saveModalData = () => {
  // 根据模态框类型处理不同的保存逻辑
  switch (modalData.type) {
    case 'addStaff':
      alert(`已添加人员: ${modalData.formData.name}`);
      break;
    case 'addTask':
      alert(`已创建任务: ${modalData.formData.title}`);
      break;
    case 'addCase':
      alert(`已创建案件: ${modalData.formData.title}`);
      break;
    default:
      break;
  }
  closeModal();
};

// 导航方法
const navigateToApprovals = () => {
  console.log('导航到审批列表页面');
  // window.location.href = '/approvals';
};

const navigateToStaff = () => {
  console.log('导航到人员管理页面');
  // window.location.href = '/staff';
};

const navigateToTasks = () => {
  console.log('导航到任务管理页面');
  // window.location.href = '/tasks';
};

const navigateToCases = () => {
  console.log('导航到案件管理页面');
  // window.location.href = '/cases';
};

const navigateToNotices = () => {
  console.log('导航到通知公告页面');
  // window.location.href = '/notices';
};

// 生命周期钩子
onMounted(() => {
  console.log('行政执法办公室主管工作台组件已挂载');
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
  background-color: #4285f4;
}

.case-icon {
  background-color: #f5222d;
}

.approval-icon {
  background-color: #fa8c16;
}

.rate-icon {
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

/* 快捷操作区域 */
.quick-actions-section {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
  margin-bottom: 20px;
}

.section-title {
  font-size: 18px;
  margin: 0 0 15px;
  padding-bottom: 10px;
  border-bottom: 1px solid #eee;
  color: #333;
  position: relative;
  padding-left: 12px;
}

.section-title::before {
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
  background-color: #f9f9f9;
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

.teal-bg {
  background-color: #13c2c2;
}

.quick-action-text {
  font-size: 14px;
  text-align: center;
  margin-top: 5px;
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
  margin-bottom: 20px;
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
  gap: 10px;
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

.btn-add {
  display: flex;
  align-items: center;
  height: 32px;
  padding: 0 15px;
  border: none;
  border-radius: 4px;
  background-color: #0e5bae;
  color: #fff;
  cursor: pointer;
  font-size: 14px;
  transition: background-color 0.3s ease;
}

.btn-add:hover {
  background-color: #0c4d94;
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

/* 审批列表样式 */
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
  background-color: #fa8c16;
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
  background-color: #389e0d;
}

/* 部门人员列表样式 */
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
  background-color: #fa8c16;
}

.status-busy {
  background-color: #f5222d;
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

.task-status {
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
  color: #fff;
}

.status-pending {
  background-color: #fa8c16;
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
  gap: 8px;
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

/* 案件管理样式 */
.cases-section {
  margin-bottom: 20px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
  background-color: #fff;
  padding: 15px 20px;
  border-radius: 4px 4px 0 0;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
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
  background-color: #0e5bae;
  border-radius: 2px;
}

.section-actions {
  display: flex;
  align-items: center;
  gap: 10px;
}

.cases-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
}

.case-card {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  overflow: hidden;
  transition: transform 0.3s ease;
}

.case-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
}

.case-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px 15px;
  color: #fff;
}

.case-type {
  font-size: 14px;
  font-weight: bold;
}

.case-status {
  font-size: 12px;
  padding: 2px 8px;
  border-radius: 10px;
  background-color: rgba(255, 255, 255, 0.2);
}

.case-body {
  padding: 15px;
}

.case-title {
  font-size: 16px;
  margin: 0 0 10px;
}

.case-info {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 10px;
  margin-bottom: 15px;
}

.info-item {
  display: flex;
  flex-direction: column;
}

.info-label {
  font-size: 12px;
  color: #999;
  margin-bottom: 3px;
}

.info-value {
  font-size: 14px;
  font-weight: 500;
}

.case-progress {
  margin-top: 10px;
}

.progress-label {
  font-size: 12px;
  color: #666;
  margin-bottom: 5px;
}

.progress-bar {
  height: 6px;
  background-color: #f0f0f0;
  border-radius: 3px;
  overflow: hidden;
}

.progress-fill {
  height: 100%;
  background-color: #1890ff;
  border-radius: 3px;
}

.case-footer {
  display: flex;
  justify-content: space-between;
  padding: 10px 15px;
  border-top: 1px solid #f0f0f0;
}

.btn-detail, .btn-edit {
  padding: 5px 10px;
  border-radius: 4px;
  font-size: 12px;
  cursor: pointer;
}

.btn-detail {
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  color: #333;
}

/* 数据统计样式 */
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
  color: #0e5bae;
}

.time-selector select {
  height: 32px;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 0 10px;
  font-size: 14px;
}

/* 通知列表样式 */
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

/* 日历面板样式 */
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
  background-color: #fa8c16;
}

.event-deadline {
  background-color: #f5222d;
}

.event-action {
  background-color: #52c41a;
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

/* 模态框样式 */
.modal {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 1000;
}

.modal-content {
  background-color: #fff;
  border-radius: 8px;
  width: 90%;
  max-width: 600px;
  max-height: 90vh;
  overflow: hidden;
  display: flex;
  flex-direction: column;
}

.modal-header {
  padding: 15px 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  color: #fff;
}

.blue {
  background-color: #1890ff;
}

.green {
  background-color: #52c41a;
}

.red {
  background-color: #f5222d;
}

.modal-title {
  margin: 0;
  font-size: 18px;
}

.close-btn {
  background: none;
  border: none;
  color: #fff;
  font-size: 24px;
  cursor: pointer;
}

.modal-body {
  padding: 20px;
  overflow-y: auto;
  flex: 1;
}

.modal-footer {
  padding: 15px 20px;
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  border-top: 1px solid #eee;
}

.btn {
  padding: 8px 16px;
  border-radius: 4px;
  font-size: 14px;
  cursor: pointer;
}

.cancel-btn {
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  color: #333;
}

.confirm-btn {
  background-color: #1890ff;
  border: none;
  color: #fff;
}

/* 表单样式 */
.form-container {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 5px;
}

.form-group label {
  font-size: 14px;
  font-weight: 500;
}

.form-control {
  height: 36px;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 0 10px;
  font-size: 14px;
}

textarea.form-control {
  height: auto;
  padding: 10px;
}

/* 日历事件详情 */
.day-events-container {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.day-events-container h4 {
  font-size: 18px;
  margin: 0;
  padding-bottom: 10px;
  border-bottom: 1px solid #eee;
}

.events-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.event-item {
  display: flex;
  align-items: center;
  padding: 10px;
  background-color: #f9f9f9;
  border-radius: 4px;
}

.event-content {
  margin-left: 10px;
}

.event-title {
  font-size: 14px;
  font-weight: 500;
}

.event-time {
  font-size: 12px;
  color: #666;
}

.empty-events {
  text-align: center;
  padding: 20px;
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
  
  .quick-actions-grid {
    grid-template-columns: repeat(3, 1fr);
  }
  
  .dashboard-grid {
    grid-template-columns: 1fr;
  }
  
  .cases-grid {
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
  
  .quick-actions-grid {
    grid-template-columns: repeat(2, 1fr);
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
  
  .approval-item, .staff-item, .task-item, .notice-item {
    flex-direction: column;
  }
  
  .approval-priority, .staff-avatar, .task-priority, .notice-badge {
    margin-bottom: 10px;
    margin-right: 0;
  }
  
  .approval-actions, .staff-status, .task-actions, .notice-actions {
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
  
  .quick-actions-grid {
    grid-template-columns: 1fr;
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