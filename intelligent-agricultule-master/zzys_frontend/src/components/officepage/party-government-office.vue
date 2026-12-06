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

    <!-- 面包屑导航 -->
    <div class="breadcrumb-container">
      <div class="container">
        <div class="breadcrumb">
          <span>首页</span>
          <span class="separator">></span>
          <span>综合管理</span>
          <span class="separator">></span>
          <span>党政办公室</span>
        </div>
        <div class="page-actions">
          <button class="action-btn help-btn">
            <i class="icon-help"></i>
            帮助
          </button>
          <button class="action-btn settings-btn">
            <i class="icon-settings"></i>
            设置
          </button>
        </div>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <div class="office-dashboard">
          <!-- 快捷功能区 -->
          <div class="quick-actions">
            <h2 class="section-title">快捷功能</h2>
            <div class="action-grid">
              <div class="action-card" v-for="action in quickActions" :key="action.id" @click="navigateTo(action.route)">
                <div class="action-icon" :class="action.iconClass">
                  <i :class="action.icon"></i>
                </div>
                <div class="action-name">{{ action.name }}</div>
              </div>
            </div>
          </div>

          <!-- 待办事项 -->
          <div class="todo-section">
            <div class="section-header">
              <h2 class="section-title">待办事项</h2>
              <div class="section-actions">
                <button class="btn-text" @click="showAllTasks">查看全部</button>
              </div>
            </div>
            <div class="todo-list">
              <div v-if="todoItems.length === 0" class="empty-state">
                <p>暂无待办事项</p>
              </div>
              <div v-else class="todo-item" v-for="item in todoItems" :key="item.id" :class="{ urgent: item.priority === 'high' }">
                <div class="todo-content">
                  <div class="todo-title">{{ item.title }}</div>
                  <div class="todo-meta">
                    <span class="todo-time">{{ item.deadline }}</span>
                    <span class="todo-priority" :class="'priority-' + item.priority">{{ getPriorityLabel(item.priority) }}</span>
                  </div>
                </div>
                <div class="todo-actions">
                  <button class="btn-icon" @click="handleTask(item.id)">
                    <i class="icon-check"></i>
                  </button>
                </div>
              </div>
            </div>
          </div>

          <!-- 文件管理 -->
          <div class="document-section">
            <div class="section-header">
              <h2 class="section-title">文件管理</h2>
              <div class="section-actions">
                <button class="btn-primary" @click="showUploadModal">
                  <i class="icon-upload"></i> 上传文件
                </button>
              </div>
            </div>
            <div class="document-tabs">
              <div class="tab-header">
                <div 
                  v-for="tab in documentTabs" 
                  :key="tab.id" 
                  class="tab" 
                  :class="{ active: currentDocTab === tab.id }"
                  @click="currentDocTab = tab.id"
                >
                  {{ tab.name }}
                </div>
              </div>
              <div class="tab-content">
                <div class="document-list">
                  <div class="document-item" v-for="doc in filteredDocuments" :key="doc.id">
                    <div class="doc-icon">
                      <i :class="getDocumentIcon(doc.type)"></i>
                    </div>
                    <div class="doc-info">
                      <div class="doc-name">{{ doc.name }}</div>
                      <div class="doc-meta">
                        <span class="doc-type">{{ doc.type }}</span>
                        <span class="doc-date">{{ doc.date }}</span>
                      </div>
                    </div>
                    <div class="doc-actions">
                      <button class="btn-icon" @click="previewDocument(doc.id)">
                        <i class="icon-eye"></i>
                      </button>
                      <button class="btn-icon" @click="downloadDocument(doc.id)">
                        <i class="icon-download"></i>
                      </button>
                    </div>
                  </div>
                  <div v-if="filteredDocuments.length === 0" class="empty-state">
                    <p>暂无文件</p>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- 会议安排 -->
          <div class="meeting-section">
            <div class="section-header">
              <h2 class="section-title">会议安排</h2>
              <div class="section-actions">
                <button class="btn-primary" @click="showNewMeetingModal">
                  <i class="icon-plus"></i> 新建会议
                </button>
              </div>
            </div>
            <div class="meeting-calendar">
              <div class="calendar-header">
                <button class="btn-icon" @click="prevMonth">
                  <i class="icon-chevron-left"></i>
                </button>
                <div class="current-month">{{ currentMonth }}</div>
                <button class="btn-icon" @click="nextMonth">
                  <i class="icon-chevron-right"></i>
                </button>
              </div>
              <div class="calendar-grid">
                <div class="calendar-weekdays">
                  <div class="weekday" v-for="day in weekdays" :key="day">{{ day }}</div>
                </div>
                <div class="calendar-days">
                  <div 
                    v-for="day in calendarDays" 
                    :key="day.date" 
                    class="calendar-day" 
                    :class="{ 
                      'other-month': !day.currentMonth, 
                      'today': day.isToday,
                      'has-meetings': day.meetings.length > 0
                    }"
                    @click="selectDay(day)"
                  >
                    <div class="day-number">{{ day.day }}</div>
                    <div class="day-indicator" v-if="day.meetings.length > 0"></div>
                  </div>
                </div>
              </div>
              <div class="day-meetings" v-if="selectedDay && selectedDay.meetings.length > 0">
                <h3 class="day-title">{{ formatSelectedDay }}</h3>
                <div class="meeting-list">
                  <div class="meeting-item" v-for="meeting in selectedDay.meetings" :key="meeting.id">
                    <div class="meeting-time">{{ meeting.time }}</div>
                    <div class="meeting-info">
                      <div class="meeting-title">{{ meeting.title }}</div>
                      <div class="meeting-location">{{ meeting.location }}</div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </main>

    <!-- 上传文件模态框 -->
    <div class="modal-overlay" v-if="showUploadDialog" @click="closeUploadModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3>上传文件</h3>
          <button class="close-btn" @click="closeUploadModal">×</button>
        </div>
        <div class="modal-body">
          <div class="form-group">
            <label>文件名称</label>
            <input type="text" v-model="newDocument.name" class="form-control" placeholder="请输入文件名称">
          </div>
          <div class="form-group">
            <label>文件类型</label>
            <select v-model="newDocument.type" class="form-control">
              <option value="">请选择文件类型</option>
              <option value="文件">文件</option>
              <option value="通知">通知</option>
              <option value="报告">报告</option>
              <option value="会议纪要">会议纪要</option>
            </select>
          </div>
          <div class="form-group">
            <label>上传文件</label>
            <div class="file-upload">
              <input type="file" id="file-upload" class="file-input" @change="handleFileChange">
              <label for="file-upload" class="file-label">
                <i class="icon-upload"></i>
                <span>{{ uploadFileName || '选择文件' }}</span>
              </label>
            </div>
          </div>
        </div>
        <div class="modal-footer">
          <button class="cancel-btn" @click="closeUploadModal">取消</button>
          <button class="confirm-btn" @click="uploadDocument" :disabled="!canUpload">上传</button>
        </div>
      </div>
    </div>

    <!-- 新建会议模态框 -->
    <div class="modal-overlay" v-if="showNewMeetingDialog" @click="closeNewMeetingModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3>新建会议</h3>
          <button class="close-btn" @click="closeNewMeetingModal">×</button>
        </div>
        <div class="modal-body">
          <div class="form-group">
            <label>会议主题</label>
            <input type="text" v-model="newMeeting.title" class="form-control" placeholder="请输入会议主题">
          </div>
          <div class="form-group">
            <label>会议日期</label>
            <input type="date" v-model="newMeeting.date" class="form-control">
          </div>
          <div class="form-group">
            <label>会议时间</label>
            <input type="time" v-model="newMeeting.time" class="form-control">
          </div>
          <div class="form-group">
            <label>会议地点</label>
            <input type="text" v-model="newMeeting.location" class="form-control" placeholder="请输入会议地点">
          </div>
          <div class="form-group">
            <label>参会人员</label>
            <textarea v-model="newMeeting.attendees" class="form-control" placeholder="请输入参会人员，用逗号分隔"></textarea>
          </div>
        </div>
        <div class="modal-footer">
          <button class="cancel-btn" @click="closeNewMeetingModal">取消</button>
          <button class="confirm-btn" @click="createMeeting" :disabled="!canCreateMeeting">创建</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';

// 快捷功能
const quickActions = ref([
  { id: 1, name: '公文管理', icon: 'icon-document', iconClass: 'bg-blue', route: '/document-management' },
  { id: 2, name: '会议管理', icon: 'icon-meeting', iconClass: 'bg-green', route: '/meeting-management' },
  { id: 3, name: '任务分配', icon: 'icon-task', iconClass: 'bg-orange', route: '/task-assignment' },
  { id: 4, name: '通知发布', icon: 'icon-notification', iconClass: 'bg-purple', route: '/notification' },
  { id: 5, name: '考勤管理', icon: 'icon-attendance', iconClass: 'bg-red', route: '/attendance' },
  { id: 6, name: '数据统计', icon: 'icon-statistics', iconClass: 'bg-teal', route: '/statistics' }
]);

// 待办事项
const todoItems = ref([
  { id: 1, title: '审核2023年第三季度工作总结报告', deadline: '今天 14:00', priority: 'high' },
  { id: 2, title: '准备下周镇政府工作例会材料', deadline: '明天 10:00', priority: 'medium' },
  { id: 3, title: '完成年度财政预算报表', deadline: '2023-10-25', priority: 'medium' },
  { id: 4, title: '组织党员干部学习会', deadline: '2023-10-26', priority: 'low' }
]);

// 文件管理
const documentTabs = ref([
  { id: 'all', name: '全部' },
  { id: 'document', name: '文件' },
  { id: 'notice', name: '通知' },
  { id: 'report', name: '报告' },
  { id: 'minutes', name: '会议纪要' }
]);

const currentDocTab = ref('all');

const documents = ref([
  { id: 1, name: '关于加强基层治理的实施方案.docx', type: '文件', date: '2023-10-20', category: 'document' },
  { id: 2, name: '2023年第三季度工作总结报告.pdf', type: '报告', date: '2023-10-18', category: 'report' },
  { id: 3, name: '关于召开年度工作总结大会的通知.docx', type: '通知', date: '2023-10-15', category: 'notice' },
  { id: 4, name: '镇政府第15次常务会议纪要.pdf', type: '会议纪要', date: '2023-10-12', category: 'minutes' },
  { id: 5, name: '2024年度财政预算编制指南.xlsx', type: '文件', date: '2023-10-10', category: 'document' }
]);

// 会议安排
const weekdays = ref(['日', '一', '二', '三', '四', '五', '六']);
const currentDate = ref(new Date());
const selectedDay = ref(null);

// 模态框状态
const showUploadDialog = ref(false);
const showNewMeetingDialog = ref(false);

// 新文件上传
const newDocument = ref({
  name: '',
  type: '',
  file: null
});
const uploadFileName = ref('');

// 新会议
const newMeeting = ref({
  title: '',
  date: '',
  time: '',
  location: '',
  attendees: ''
});

// 会议数据
const meetings = ref([
  { id: 1, date: '2023-10-23', time: '09:00-11:00', title: '镇政府工作例会', location: '镇政府会议室' },
  { id: 2, date: '2023-10-25', time: '14:30-16:00', title: '党建工作推进会', location: '党群服务中心' },
  { id: 3, date: '2023-10-27', time: '10:00-11:30', title: '安全生产专题会', location: '镇政府大会议室' },
  { id: 4, date: '2023-10-30', time: '15:00-17:00', title: '年度考核工作部署会', location: '镇政府会议室' }
]);

// 计算属性
const filteredDocuments = computed(() => {
  if (currentDocTab.value === 'all') {
    return documents.value;
  }
  
  const categoryMap = {
    'document': '文件',
    'notice': '通知',
    'report': '报告',
    'minutes': '会议纪要'
  };
  
  return documents.value.filter(doc => doc.type === categoryMap[currentDocTab.value]);
});

const currentMonth = computed(() => {
  const year = currentDate.value.getFullYear();
  const month = currentDate.value.getMonth() + 1;
  return `${year}年${month}月`;
});

const calendarDays = computed(() => {
  const year = currentDate.value.getFullYear();
  const month = currentDate.value.getMonth();
  
  // 获取当月第一天
  const firstDay = new Date(year, month, 1);
  // 获取当月最后一天
  const lastDay = new Date(year, month + 1, 0);
  
  // 当月第一天是星期几
  const firstDayOfWeek = firstDay.getDay();
  // 当月天数
  const daysInMonth = lastDay.getDate();
  
  // 上个月的最后几天
  const prevMonthLastDay = new Date(year, month, 0).getDate();
  
  const days = [];
  
  // 添加上个月的日期
  for (let i = 0; i < firstDayOfWeek; i++) {
    const day = prevMonthLastDay - firstDayOfWeek + i + 1;
    days.push({
      day,
      date: `${year}-${month === 0 ? 12 : month}-${day}`,
      currentMonth: false,
      isToday: false,
      meetings: []
    });
  }
  
  // 添加当月的日期
  const today = new Date();
  for (let i = 1; i <= daysInMonth; i++) {
    const date = `${year}-${month + 1}-${i}`;
    const isToday = today.getFullYear() === year && today.getMonth() === month && today.getDate() === i;
    
    // 查找当天的会议
    const dayMeetings = meetings.value.filter(meeting => meeting.date === formatDate(new Date(year, month, i)));
    
    days.push({
      day: i,
      date,
      currentMonth: true,
      isToday,
      meetings: dayMeetings
    });
  }
  
  // 添加下个月的日期
  const remainingDays = 42 - days.length; // 6行7列的日历
  for (let i = 1; i <= remainingDays; i++) {
    days.push({
      day: i,
      date: `${year}-${month + 2}-${i}`,
      currentMonth: false,
      isToday: false,
      meetings: []
    });
  }
  
  return days;
});

const formatSelectedDay = computed(() => {
  if (!selectedDay.value) return '';
  
  const date = new Date(selectedDay.value.date.replace(/-/g, '/'));
  return `${date.getFullYear()}年${date.getMonth() + 1}月${date.getDate()}日`;
});

const canUpload = computed(() => {
  return newDocument.value.name && newDocument.value.type && newDocument.value.file;
});

const canCreateMeeting = computed(() => {
  return newMeeting.value.title && newMeeting.value.date && newMeeting.value.time && newMeeting.value.location;
});

// 方法
const navigateTo = (route) => {
  console.log('导航到:', route);
  // 实际项目中应该使用路由导航
  // router.push(route);
};

const showAllTasks = () => {
  console.log('查看所有待办事项');
  // 实际项目中应该导航到待办事项页面
};

const getPriorityLabel = (priority) => {
  const labels = {
    'high': '紧急',
    'medium': '普通',
    'low': '低优先级'
  };
  return labels[priority] || '普通';
};

const handleTask = (taskId) => {
  console.log('处理任务:', taskId);
  // 实际项目中应该打开任务详情或标记为已完成
  todoItems.value = todoItems.value.filter(item => item.id !== taskId);
};

const getDocumentIcon = (type) => {
  const icons = {
    '文件': 'icon-file',
    '通知': 'icon-notification',
    '报告': 'icon-report',
    '会议纪要': 'icon-minutes'
  };
  return icons[type] || 'icon-file';
};

const previewDocument = (docId) => {
  console.log('预览文件:', docId);
  // 实际项目中应该打开文件预览
};

const downloadDocument = (docId) => {
  console.log('下载文件:', docId);
  // 实际项目中应该触发文件下载
};

const prevMonth = () => {
  const date = new Date(currentDate.value);
  date.setMonth(date.getMonth() - 1);
  currentDate.value = date;
};

const nextMonth = () => {
  const date = new Date(currentDate.value);
  date.setMonth(date.getMonth() + 1);
  currentDate.value = date;
};

const selectDay = (day) => {
  selectedDay.value = day;
};

const formatDate = (date) => {
  const year = date.getFullYear();
  const month = String(date.getMonth() + 1).padStart(2, '0');
  const day = String(date.getDate()).padStart(2, '0');
  return `${year}-${month}-${day}`;
};

const showUploadModal = () => {
  showUploadDialog.value = true;
  newDocument.value = {
    name: '',
    type: '',
    file: null
  };
  uploadFileName.value = '';
};

const closeUploadModal = () => {
  showUploadDialog.value = false;
};

const handleFileChange = (event) => {
  const file = event.target.files[0];
  if (file) {
    newDocument.value.file = file;
    uploadFileName.value = file.name;
  }
};

const uploadDocument = () => {
  console.log('上传文件:', newDocument.value);
  // 实际项目中应该调用API上传文件
  
  // 模拟添加文件到列表
  const newDoc = {
    id: documents.value.length + 1,
    name: newDocument.value.name,
    type: newDocument.value.type,
    date: formatDate(new Date()),
    category: getCategoryFromType(newDocument.value.type)
  };
  
  documents.value.unshift(newDoc);
  closeUploadModal();
};

const getCategoryFromType = (type) => {
  const categoryMap = {
    '文件': 'document',
    '通知': 'notice',
    '报告': 'report',
    '会议纪要': 'minutes'
  };
  return categoryMap[type] || 'document';
};

const showNewMeetingModal = () => {
  showNewMeetingDialog.value = true;
  newMeeting.value = {
    title: '',
    date: formatDate(new Date()),
    time: '',
    location: '',
    attendees: ''
  };
};

const closeNewMeetingModal = () => {
  showNewMeetingDialog.value = false;
};

const createMeeting = () => {
  console.log('创建会议:', newMeeting.value);
  // 实际项目中应该调用API创建会议
  
  // 模拟添加会议到列表
  const newMeetingObj = {
    id: meetings.value.length + 1,
    date: newMeeting.value.date,
    time: newMeeting.value.time,
    title: newMeeting.value.title,
    location: newMeeting.value.location
  };
  
  meetings.value.push(newMeetingObj);
  closeNewMeetingModal();
};

// 生命周期钩子
onMounted(() => {
  // 初始化选中今天
  //const today = new Date();
  //const formattedToday = formatDate(today);
  //const todayMeetings = meetings.value.filter(meeting => meeting.date === formattedToday);
  
  if (calendarDays.value.length > 0) {
    const todayInCalendar = calendarDays.value.find(day => day.isToday);
    if (todayInCalendar) {
      selectedDay.value = todayInCalendar;
    }
  }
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

/* 面包屑导航 */
.breadcrumb-container {
  background-color: #fff;
  padding: 10px 0;
  border-bottom: 1px solid #e0e0e0;
}

.breadcrumb-container .container {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.breadcrumb {
  font-size: 14px;
  color: #666;
}

.breadcrumb .separator {
  margin: 0 5px;
}

.page-actions {
  display: flex;
  gap: 10px;
}

.action-btn {
  background: none;
  border: none;
  color: #666;
  cursor: pointer;
  display: flex;
  align-items: center;
  font-size: 14px;
}

.action-btn i {
  margin-right: 5px;
}

/* 图标样式 */
.icon-help::before {
  content: "?";
  display: inline-block;
  width: 16px;
  height: 16px;
  line-height: 16px;
  text-align: center;
  border-radius: 50%;
  background-color: #ccc;
  color: #fff;
  margin-right: 5px;
}

.icon-settings::before {
  content: "⚙";
  margin-right: 5px;
}

.icon-document::before {
  content: "📄";
}

.icon-meeting::before {
  content: "👥";
}

.icon-task::before {
  content: "✓";
}

.icon-notification::before {
  content: "🔔";
}

.icon-attendance::before {
  content: "📋";
}

.icon-statistics::before {
  content: "📊";
}

.icon-check::before {
  content: "✓";
}

.icon-file::before {
  content: "📄";
}

.icon-report::before {
  content: "📑";
}

.icon-minutes::before {
  content: "📝";
}

.icon-eye::before {
  content: "👁";
}

.icon-download::before {
  content: "⬇";
}

.icon-upload::before {
  content: "⬆";
}

.icon-plus::before {
  content: "+";
}

.icon-chevron-left::before {
  content: "<";
}

.icon-chevron-right::before {
  content: ">";
}

/* 主要内容区域样式 */
.main-content {
  padding: 20px 0;
}

.office-dashboard {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
}

/* 快捷功能区 */
.quick-actions {
  grid-column: 1 / -1;
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
}

.section-title {
  font-size: 18px;
  margin: 0 0 15px 0;
  color: #333;
  font-weight: bold;
}

.action-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(150px, 1fr));
  gap: 15px;
}

.action-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.3s;
}

.action-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
}

.action-icon {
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

.bg-blue {
  background-color: #1890ff;
}

.bg-green {
  background-color: #52c41a;
}

.bg-orange {
  background-color: #fa8c16;
}

.bg-purple {
  background-color: #722ed1;
}

.bg-red {
  background-color: #f5222d;
}

.bg-teal {
  background-color: #13c2c2;
}

.action-name {
  font-size: 14px;
  text-align: center;
}

/* 待办事项 */
.todo-section {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.section-actions {
  display: flex;
  gap: 10px;
}

.btn-text {
  background: none;
  border: none;
  color: #1890ff;
  cursor: pointer;
  font-size: 14px;
}

.todo-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.todo-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 15px;
  background-color: #f9f9f9;
  border-radius: 4px;
  border-left: 3px solid #d9d9d9;
}

.todo-item.urgent {
  border-left-color: #f5222d;
}

.todo-content {
  flex: 1;
}

.todo-title {
  font-size: 14px;
  margin-bottom: 5px;
}

.todo-meta {
  display: flex;
  gap: 10px;
  font-size: 12px;
  color: #999;
}

.todo-priority {
  padding: 2px 6px;
  border-radius: 10px;
  font-size: 12px;
}

.priority-high {
  background-color: #fff1f0;
  color: #f5222d;
}

.priority-medium {
  background-color: #e6f7ff;
  color: #1890ff;
}

.priority-low {
  background-color: #f9f9f9;
  color: #999;
}

.todo-actions {
  display: flex;
  gap: 5px;
}

.btn-icon {
  width: 28px;
  height: 28px;
  border-radius: 4px;
  background-color: #fff;
  border: 1px solid #d9d9d9;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  font-size: 14px;
  color: #666;
}

.btn-icon:hover {
  color: #1890ff;
  border-color: #1890ff;
}

/* 文件管理 */
.document-section {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
}

.btn-primary {
  height: 32px;
  border-radius: 4px;
  padding: 0 15px;
  background-color: #1890ff;
  border: none;
  color: #fff;
  cursor: pointer;
  display: flex;
  align-items: center;
  font-size: 14px;
}

.btn-primary i {
  margin-right: 5px;
}

.document-tabs {
  margin-top: 15px;
}

.tab-header {
  display: flex;
  border-bottom: 1px solid #e8e8e8;
  margin-bottom: 15px;
}

.tab {
  padding: 8px 16px;
  cursor: pointer;
  font-size: 14px;
  border-bottom: 2px solid transparent;
  transition: all 0.3s;
}

.tab.active {
  color: #1890ff;
  border-bottom-color: #1890ff;
}

.document-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.document-item {
  display: flex;
  align-items: center;
  padding: 12px 15px;
  background-color: #f9f9f9;
  border-radius: 4px;
}

.doc-icon {
  margin-right: 15px;
  font-size: 20px;
  color: #1890ff;
}

.doc-info {
  flex: 1;
}

.doc-name {
  font-size: 14px;
  margin-bottom: 5px;
}

.doc-meta {
  display: flex;
  gap: 15px;
  font-size: 12px;
  color: #999;
}

.doc-actions {
  display: flex;
  gap: 5px;
}

/* 会议安排 */
.meeting-section {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
}

.calendar-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.current-month {
  font-size: 16px;
  font-weight: bold;
}

.calendar-grid {
  margin-bottom: 20px;
}

.calendar-weekdays {
  display: grid;
  grid-template-columns: repeat(7, 1fr);
  text-align: center;
  font-weight: bold;
  margin-bottom: 10px;
}

.weekday {
  padding: 5px;
}

.calendar-days {
  display: grid;
  grid-template-columns: repeat(7, 1fr);
  gap: 5px;
}

.calendar-day {
  height: 40px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  border-radius: 4px;
  cursor: pointer;
  position: relative;
}

.calendar-day:hover {
  background-color: #f0f0f0;
}

.calendar-day.other-month {
  color: #ccc;
}

.calendar-day.today {
  background-color: #e6f7ff;
  font-weight: bold;
}

.calendar-day.has-meetings .day-number {
  font-weight: bold;
}

.day-number {
  font-size: 14px;
}

.day-indicator {
  width: 6px;
  height: 6px;
  border-radius: 50%;
  background-color: #1890ff;
  position: absolute;
  bottom: 5px;
}

.day-title {
  font-size: 16px;
  margin: 0 0 15px 0;
  color: #333;
}

.meeting-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.meeting-item {
  display: flex;
  padding: 10px;
  background-color: #f9f9f9;
  border-radius: 4px;
  border-left: 3px solid #1890ff;
}

.meeting-time {
  width: 100px;
  font-weight: bold;
  font-size: 14px;
}

.meeting-info {
  flex: 1;
}

.meeting-title {
  font-size: 14px;
  margin-bottom: 5px;
}

.meeting-location {
  font-size: 12px;
  color: #999;
}

/* 模态框样式 */
.modal-overlay {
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

.modal-container {
  background-color: #fff;
  border-radius: 4px;
  width: 500px;
  max-width: 90%;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 20px;
  border-bottom: 1px solid #eee;
}

.modal-header h3 {
  margin: 0;
  font-size: 18px;
  color: #333;
}

.close-btn {
  background: none;
  border: none;
  font-size: 20px;
  cursor: pointer;
  color: #999;
}

.modal-body {
  padding: 20px;
}

.form-group {
  margin-bottom: 15px;
}

.form-group label {
  display: block;
  margin-bottom: 5px;
  font-size: 14px;
  color: #666;
}

.form-control {
  width: 100%;
  height: 36px;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 0 10px;
  font-size: 14px;
}

textarea.form-control {
  height: 80px;
  padding: 10px;
  resize: vertical;
}

.file-upload {
  position: relative;
}

.file-input {
  position: absolute;
  width: 0.1px;
  height: 0.1px;
  opacity: 0;
  overflow: hidden;
  z-index: -1;
}

.file-label {
  display: flex;
  align-items: center;
  padding: 8px 16px;
  background-color: #f5f5f5;
  border: 1px dashed #d9d9d9;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
  color: #666;
}

.file-label:hover {
  border-color: #1890ff;
  color: #1890ff;
}

.file-label i {
  margin-right: 5px;
}

.modal-footer {
  padding: 15px 20px;
  border-top: 1px solid #eee;
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

.cancel-btn,
.confirm-btn {
  height: 36px;
  border-radius: 4px;
  padding: 0 15px;
  font-size: 14px;
  cursor: pointer;
}

.cancel-btn {
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  color: #666;
}

.confirm-btn {
  background-color: #1890ff;
  border: none;
  color: #fff;
}

.confirm-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.empty-state {
  padding: 20px;
  text-align: center;
  color: #999;
  font-size: 14px;
}

/* 响应式设计 */
@media (max-width: 992px) {
  .office-dashboard {
    grid-template-columns: 1fr;
  }
  
  .action-grid {
    grid-template-columns: repeat(auto-fill, minmax(120px, 1fr));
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
  
  .breadcrumb-container .container {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .page-actions {
    margin-top: 10px;
  }
  
  .action-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .calendar-day {
    height: 35px;
  }
  
  .meeting-item {
    flex-direction: column;
  }
  
  .meeting-time {
    width: auto;
    margin-bottom: 5px;
  }
}
</style>