<template>
  <div class="government-portal">
    <!-- 头部区域 -->
    <header class="header">
      <div class="header-content">
        <div class="logo-area">
          <img src="/placeholder.svg?height=60&width=60" alt="政府徽标" class="emblem" />
          <h1 class="site-title">下曲镇人民政府</h1>
        </div>
        <div class="nav-links">
          <a href="#" class="nav-link">中国政府网</a>
          <a href="#" class="nav-link">省政府网</a>
          <a href="#" class="nav-link">市政府网</a>
        </div>
      </div>
      <nav class="main-nav">
        <a href="#" class="nav-item active">首页</a>
        <a href="#" class="nav-item">政务公开</a>
        <a href="#" class="nav-item">镇村情况</a>
        <a href="#" class="nav-item">工农服务</a>
        <a href="#" class="nav-item">综合管理</a>
        <a href="#" class="nav-item">乡村振兴</a>
      </nav>
    </header>

    <!-- 系统标题区域 -->
    <div class="system-header">
      <div class="system-title">职责管理系统</div>
      <div class="department-title">党群服务中心</div>
      <div class="search-user">
        <div class="search-box">
          <input type="text" placeholder="搜索功能..." />
          <button class="search-btn">
            <i class="search-icon">🔍</i>
          </button>
        </div>
        <div class="user-info">
          <i class="user-icon">👤</i>
          <span>张经理</span>
        </div>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <div class="main-content">
      <!-- 待审批申请区域 -->
      <div class="content-section">
        <div class="section-header">
          <h3>待审批申请</h3>
          <span class="badge">共 {{ pendingApplications.length }} 条</span>
        </div>
        <div class="search-filter">
          <input type="text" placeholder="搜索申请" v-model="searchPending" />
          <button class="filter-btn">筛选</button>
        </div>
        <div class="application-list">
          <div v-for="(app, index) in filteredPendingApplications" :key="index" class="application-item">
            <div class="applicant-info">
              <div class="avatar">
                <img :src="`/placeholder.svg?height=50&width=50&text=${app.name.charAt(0)}`" :alt="app.name" />
              </div>
              <div class="info">
                <div class="name">{{ app.name }}</div>
                <div class="department">{{ app.department }}</div>
              </div>
              <div class="status" :class="app.status">{{ app.status }}</div>
            </div>
            <div class="application-details">
              <div class="detail-item">申请类型：{{ app.type }}</div>
              <div class="detail-item">申请时间：{{ app.time }}</div>
            </div>
            <div class="action-buttons">
              <button class="btn approve">同意</button>
              <button class="btn reject">拒绝</button>
            </div>
          </div>
        </div>
      </div>

      <!-- 发布任务区域 -->
      <div class="content-section">
        <div class="section-header">
          <h3>发布任务</h3>
        </div>
        <div class="task-form">
          <div class="form-group">
            <label>任务标题</label>
            <input type="text" placeholder="请输入任务标题" v-model="newTask.title" />
          </div>
          <div class="form-group">
            <label>任务描述</label>
            <textarea placeholder="请输入任务详细描述" v-model="newTask.description"></textarea>
          </div>
          <div class="form-row">
            <div class="form-group half">
              <label>开始时间</label>
              <div class="date-input">
                <input type="text" placeholder="-/-/-" v-model="newTask.startDate" />
                <button class="calendar-btn">📅</button>
              </div>
            </div>
            <div class="form-group half">
              <label>截止时间</label>
              <div class="date-input">
                <input type="text" placeholder="-/-/-" v-model="newTask.endDate" />
                <button class="calendar-btn">📅</button>
              </div>
            </div>
          </div>
          <div class="form-group">
            <label>优先级</label>
            <div class="priority-buttons">
              <button 
                v-for="priority in priorities" 
                :key="priority.value" 
                :class="['priority-btn', { active: newTask.priority === priority.value }]"
                @click="newTask.priority = priority.value"
              >
                {{ priority.label }}
              </button>
            </div>
          </div>
          <div class="form-group">
            <label>执行人</label>
            <div class="executors">
              <div v-for="(person, index) in selectedExecutors" :key="index" class="executor-tag">
                {{ person }}
                <span class="remove-tag" @click="removeExecutor(index)">×</span>
              </div>
              <button class="add-executor" @click="showExecutorSelector = true">
                <span>+</span> 添加执行人
              </button>
            </div>
          </div>
          <div class="form-actions">
            <button class="btn preview">预览</button>
            <button class="btn publish">发布任务</button>
          </div>
        </div>
      </div>

      <!-- 操作记录区域 -->
      <div class="content-section">
        <div class="section-header">
          <h3>操作记录</h3>
        </div>
        <div class="search-filter">
          <input type="text" placeholder="搜索记录" v-model="searchRecords" />
          <button class="filter-btn">筛选</button>
        </div>
        <div class="records-list">
          <div v-for="(record, index) in filteredRecords" :key="index" class="record-item">
            <div class="record-header">
              <div class="avatar">
                <img :src="`/placeholder.svg?height=50&width=50&text=${record.user.charAt(0)}`" :alt="record.user" />
              </div>
              <div class="record-info">
                <div class="name">{{ record.user }}</div>
                <div class="time">{{ record.time }}</div>
              </div>
              <div class="record-type" :class="record.typeClass">{{ record.type }}</div>
            </div>
            <div class="record-content">
              {{ record.content }}
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 部门职责信息弹窗 -->
    <div class="department-info-modal" v-if="showDepartmentInfo">
      <div class="modal-content">
        <div class="modal-header">
          <h3>部门职责信息</h3>
          <button class="close-btn" @click="showDepartmentInfo = false">×</button>
        </div>
        <div class="modal-body">
          <h4>经济发展办</h4>
          <p>负责党的理论及政策、开展党务政策咨询服务；负责城乡区域内党建活动的日常组织、协调、联络和服务工作；为党组织、党员群众提供相关服务和资源保障；负责党群志愿者队伍建设和组织开展志愿服务活动。</p>
          
          <h4>对应县直部门</h4>
          <ul>
            <li>县委组织部 - 组织室</li>
            <li>县委宣传部 - 理论调研股</li>
            <li>县委宣传部 - 文明建设股</li>
            <li>县委社会工作部 - 四室</li>
            <li>县委宣传部 - 文艺出版股</li>
            <li>县委宣传部 - 文明建设股</li>
            <li>县文化和旅游局 - 公共服务股</li>
            <li>县教育体育局 - 体育股</li>
            <li>县委政法委 - 综治中心</li>
          </ul>
          
          <h4>网络化服务</h4>
          <p>负责网络化服务管理工作。</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'EconomicDevelopmentOffice',
  data() {
    return {
      searchPending: '',
      searchRecords: '',
      showDepartmentInfo: false,
      showExecutorSelector: false,
      pendingApplications: [
        { 
          name: '张雅琪', 
          department: '产品设计部', 
          type: '换班申请', 
          time: '2024-05-15 18:30',
          status: '待审批'
        },
        { 
          name: '李俊杰', 
          department: '技术开发部', 
          type: '请假申请', 
          time: '2024-05-15 15:20',
          status: '待审批'
        },
        { 
          name: '王思敏', 
          department: '市场营销部', 
          type: '报销申请', 
          time: '2024-05-15 14:05',
          status: '已同意'
        }
      ],
      operationRecords: [
        {
          user: '张雅琪',
          time: '2024-05-15 18:30',
          type: '换班申请',
          typeClass: 'exchange',
          content: '提交了换班申请，时间为 2024-05-16 18:00-21:00'
        },
        {
          user: '李俊杰',
          time: '2024-05-15 15:20',
          type: '请假申请',
          typeClass: 'leave',
          content: '提交了请假申请，时间为 2024-01-17 至 2024-01-18'
        },
        {
          user: '王思敏',
          time: '2024-05-15 14:05',
          type: '报销申请',
          typeClass: 'expense',
          content: '提交了报销申请，金额为 ¥1,580.00'
        },
        {
          user: '陈经理',
          time: '2024-05-15 11:30',
          type: '任务发布',
          typeClass: 'task',
          content: '发布了新任务"Q1 产品规划会议"'
        }
      ],
      newTask: {
        title: '',
        description: '',
        startDate: '',
        endDate: '',
        priority: 'high',
        executors: []
      },
      priorities: [
        { value: 'high', label: '高' },
        { value: 'medium', label: '中' },
        { value: 'low', label: '低' }
      ],
      selectedExecutors: ['张雅琪', '李俊杰']
    }
  },
  computed: {
    filteredPendingApplications() {
      if (!this.searchPending) return this.pendingApplications;
      return this.pendingApplications.filter(app => 
        app.name.includes(this.searchPending) || 
        app.department.includes(this.searchPending) ||
        app.type.includes(this.searchPending)
      );
    },
    filteredRecords() {
      if (!this.searchRecords) return this.operationRecords;
      return this.operationRecords.filter(record => 
        record.user.includes(this.searchRecords) || 
        record.type.includes(this.searchRecords) ||
        record.content.includes(this.searchRecords)
      );
    }
  },
  methods: {
    removeExecutor(index) {
      this.selectedExecutors.splice(index, 1);
    },
    toggleDepartmentInfo() {
      this.showDepartmentInfo = !this.showDepartmentInfo;
    }
  }
}
</script>

<style scoped>
/* 全局样式 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
  font-family: "PingFang SC", "Microsoft YaHei", sans-serif;
}

.government-portal {
  width: 100%;
  min-height: 100vh;
  background-color: #f5f7fa;
}

/* 头部样式 */
.header {
  background-color: #fff;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.05);
}

.header-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.logo-area {
  display: flex;
  align-items: center;
}

.emblem {
  width: 60px;
  height: 60px;
}

.site-title {
  color: #e60000;
  font-size: 28px;
  font-weight: bold;
  margin-left: 15px;
}

.nav-links {
  display: flex;
  gap: 15px;
}

.nav-link {
  color: #333;
  text-decoration: none;
  font-size: 14px;
}

.main-nav {
  display: flex;
  justify-content: center;
  background-color: #f8f9fa;
  border-top: 1px solid #eee;
  border-bottom: 1px solid #eee;
}

.nav-item {
  padding: 12px 25px;
  color: #333;
  text-decoration: none;
  font-size: 16px;
  position: relative;
}

.nav-item.active {
  color: #2d6ced;
  font-weight: bold;
}

.nav-item.active::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100%;
  height: 3px;
  background-color: #2d6ced;
}

/* 系统标题区域 */
.system-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 20px;
  background-color: #fff;
  border-bottom: 1px solid #eee;
  max-width: 1200px;
  margin: 0 auto;
}

.system-title {
  font-size: 18px;
  font-weight: bold;
  color: #333;
}

.department-title {
  font-size: 24px;
  font-weight: bold;
  color: #e60000;
  flex-grow: 1;
  text-align: center;
}

.search-user {
  display: flex;
  align-items: center;
  gap: 15px;
}

.search-box {
  display: flex;
  align-items: center;
  background-color: #f5f7fa;
  border-radius: 4px;
  padding: 5px 10px;
}

.search-box input {
  border: none;
  background: transparent;
  outline: none;
  width: 150px;
}

.search-btn {
  background: none;
  border: none;
  cursor: pointer;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 5px;
  cursor: pointer;
}

/* 主要内容区域 */
.main-content {
  display: grid;
  grid-template-columns: 1fr 1fr 1fr;
  gap: 20px;
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
}

@media (max-width: 1024px) {
  .main-content {
    grid-template-columns: 1fr 1fr;
  }
}

@media (max-width: 768px) {
  .main-content {
    grid-template-columns: 1fr;
  }
}

.content-section {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 15px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
  padding-bottom: 10px;
  border-bottom: 1px solid #eee;
}

.section-header h3 {
  font-size: 16px;
  font-weight: bold;
  color: #333;
}

.badge {
  background-color: #f0f7ff;
  color: #2d6ced;
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
}

.search-filter {
  display: flex;
  margin-bottom: 15px;
}

.search-filter input {
  flex-grow: 1;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 8px 12px;
  outline: none;
}

.filter-btn {
  background-color: #2d6ced;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 0 15px;
  margin-left: 10px;
  cursor: pointer;
}

/* 申请列表样式 */
.application-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.application-item {
  border: 1px solid #eee;
  border-radius: 4px;
  padding: 12px;
}

.applicant-info {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
}

.avatar {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  overflow: hidden;
  margin-right: 10px;
}

.avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.info {
  flex-grow: 1;
}

.name {
  font-weight: bold;
  color: #333;
}

.department {
  font-size: 12px;
  color: #666;
}

.status {
  font-size: 12px;
  padding: 2px 8px;
  border-radius: 10px;
  background-color: #fff7e6;
  color: #fa8c16;
}

.status.已同意 {
  background-color: #f6ffed;
  color: #52c41a;
}

.application-details {
  margin-bottom: 10px;
}

.detail-item {
  font-size: 13px;
  color: #666;
  margin-bottom: 5px;
}

.action-buttons {
  display: flex;
  gap: 10px;
}

.btn {
  padding: 6px 15px;
  border-radius: 4px;
  border: none;
  cursor: pointer;
  font-size: 14px;
}

.approve {
  background-color: #2d6ced;
  color: white;
}

.reject {
  background-color: #f5f5f5;
  color: #666;
}

/* 任务表单样式 */
.task-form {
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
  color: #333;
}

.form-group input, .form-group textarea {
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 8px 12px;
  outline: none;
}

.form-group textarea {
  min-height: 80px;
  resize: vertical;
}

.form-row {
  display: flex;
  gap: 15px;
}

.half {
  flex: 1;
}

.date-input {
  display: flex;
  align-items: center;
}

.date-input input {
  flex-grow: 1;
}

.calendar-btn {
  background: none;
  border: none;
  cursor: pointer;
  padding: 0 5px;
}

.priority-buttons {
  display: flex;
  gap: 10px;
}

.priority-btn {
  flex: 1;
  padding: 8px 0;
  border: 1px solid #ddd;
  background-color: #f5f5f5;
  border-radius: 4px;
  cursor: pointer;
}

.priority-btn.active {
  background-color: #2d6ced;
  color: white;
  border-color: #2d6ced;
}

.executors {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  align-items: center;
}

.executor-tag {
  display: flex;
  align-items: center;
  background-color: #f0f7ff;
  color: #2d6ced;
  padding: 5px 10px;
  border-radius: 4px;
  font-size: 13px;
}

.remove-tag {
  margin-left: 5px;
  cursor: pointer;
}

.add-executor {
  display: flex;
  align-items: center;
  gap: 5px;
  background: none;
  border: 1px dashed #ddd;
  padding: 5px 10px;
  border-radius: 4px;
  cursor: pointer;
  color: #666;
}

.form-actions {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  margin-top: 10px;
}

.preview {
  background-color: #f5f5f5;
  color: #666;
}

.publish {
  background-color: #2d6ced;
  color: white;
}

/* 操作记录样式 */
.records-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.record-item {
  border: 1px solid #eee;
  border-radius: 4px;
  padding: 12px;
}

.record-header {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
}

.record-info {
  flex-grow: 1;
}

.time {
  font-size: 12px;
  color: #999;
}

.record-type {
  font-size: 12px;
  padding: 2px 8px;
  border-radius: 10px;
}

.record-type.exchange {
  background-color: #e6f7ff;
  color: #1890ff;
}

.record-type.leave {
  background-color: #f6ffed;
  color: #52c41a;
}

.record-type.expense {
  background-color: #fff0f6;
  color: #eb2f96;
}

.record-type.task {
  background-color: #fff7e6;
  color: #fa8c16;
}

.record-content {
  font-size: 13px;
  color: #333;
}

/* 部门职责信息弹窗 */
.department-info-modal {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 1000;
}

.modal-content {
  background-color: white;
  border-radius: 4px;
  width: 90%;
  max-width: 600px;
  max-height: 80vh;
  overflow-y: auto;
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 20px;
  border-bottom: 1px solid #eee;
}

.modal-header h3 {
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

.modal-body h4 {
  font-size: 16px;
  color: #333;
  margin-top: 15px;
  margin-bottom: 10px;
}

.modal-body p {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
  margin-bottom: 15px;
}

.modal-body ul {
  padding-left: 20px;
  margin-bottom: 15px;
}

.modal-body li {
  font-size: 14px;
  color: #666;
  margin-bottom: 5px;
}

/* 响应式调整 */
@media (max-width: 768px) {
  .header-content {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .nav-links {
    margin-top: 10px;
  }
  
  .main-nav {
    overflow-x: auto;
    justify-content: flex-start;
  }
  
  .system-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 10px;
  }
  
  .department-title {
    text-align: left;
  }
  
  .search-user {
    width: 100%;
    justify-content: space-between;
  }
  
  .form-row {
    flex-direction: column;
  }
}
</style>