<template>
  <div class="admin-service-system">
    <!-- 头部导航 -->
    <header class="header">
      <div class="header-left">
        <img src="https://hebbkx1anhila5yf.public.blob.vercel-storage.com/f085e1486d96e40536ca3293790e3dd-eciTiFp8NTtNjlVkfZHKHhgtDaswgS.png" alt="政府徽标" class="logo" style="width: 50px; height: 50px;">
        <h1 class="title">下曲镇人民政府</h1>
      </div>
      <div class="header-right">
        <span>中国政府网</span> | <span>省政府网</span> | <span>市政府网</span>
      </div>
    </header>

    <!-- 主导航 -->
    <!-- <nav class="main-nav">
      <div class="nav-items">
        <a href="#" class="nav-item">首页</a>
        <a href="#" class="nav-item">政务公开</a>
        <a href="#" class="nav-item">镇村情况</a>
        <a href="#" class="nav-item">工农服务</a>
        <a href="#" class="nav-item">综合管理</a>
        <a href="#" class="nav-item">乡村振兴</a>
      </div>
      <div class="search-box">
        <input type="text" v-model="searchKeyword" placeholder="搜索功能..." class="search-input">
        <button @click="searchAll" class="search-btn">
          <i class="search-icon">🔍</i>
        </button>
      </div>
      <div class="user-info">
        <span class="user-name">{{ userName }}</span>
      </div>
    </nav> -->

    <!-- 系统标题 -->
    <div class="system-title">
      <h2 class="left-title">主管管理系统</h2>
      <h2 class="right-title">便民服务中心</h2>
    </div>

    <!-- 主要内容区域 -->
    <div class="main-content">
      <!-- 标签页切换 -->
      <div class="tabs">
        <div 
          v-for="(tab, index) in tabs" 
          :key="index" 
          :class="['tab', { active: activeTab === index }]"
          @click="activeTab = index"
        >
          {{ tab }}
        </div>
      </div>

      <!-- 标签页内容 -->
      <div class="tab-content">
        <!-- 审批请求 -->
        <div v-if="activeTab === 0" class="approval-requests">
          <div class="search-section">
            <input 
              type="text" 
              v-model="approvalSearchKeyword" 
              placeholder="请输入申请人姓名或申请事项..." 
              class="search-input"
            >
            <button @click="searchApprovalRequests" class="search-btn">搜索</button>
            <div class="filter-options">
              <select v-model="statusFilter" class="filter-select">
                <option value="all">所有状态</option>
                <option value="pending">待审批</option>
                <option value="approved">已批准</option>
                <option value="rejected">已拒绝</option>
              </select>
            </div>
          </div>

          <div class="table-container">
            <table class="approval-table">
              <thead>
                <tr>
                  <th>申请编号</th>
                  <th>申请人</th>
                  <th>申请事项</th>
                  <th>申请日期</th>
                  <th>状态</th>
                  <th>操作</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="(request, index) in filteredApprovalRequests" :key="index">
                  <td>{{ request.id }}</td>
                  <td>{{ request.applicant }}</td>
                  <td>{{ request.title }}</td>
                  <td>{{ request.date }}</td>
                  <td>
                    <span :class="['status', getStatusClass(request.status)]">
                      {{ getStatusText(request.status) }}
                    </span>
                  </td>
                  <td>
                    <button @click="viewRequestDetail(request)" class="view-btn">查看</button>
                    <button 
                      v-if="request.status === 'pending'" 
                      @click="approveRequest(request)" 
                      class="approve-btn"
                    >
                      批准
                    </button>
                    <button 
                      v-if="request.status === 'pending'" 
                      @click="rejectRequest(request)" 
                      class="reject-btn"
                    >
                      拒绝
                    </button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>

          <!-- 申请详情弹窗 -->
          <div v-if="showRequestDetail" class="detail-modal">
            <div class="modal-content">
              <div class="modal-header">
                <h3>申请详情</h3>
                <button @click="showRequestDetail = false" class="close-btn">×</button>
              </div>
              <div class="modal-body">
                <div class="detail-item">
                  <h4>申请编号</h4>
                  <p>{{ currentRequest.id }}</p>
                </div>
                <div class="detail-item">
                  <h4>申请人</h4>
                  <p>{{ currentRequest.applicant }}</p>
                </div>
                <div class="detail-item">
                  <h4>联系方式</h4>
                  <p>{{ currentRequest.contact }}</p>
                </div>
                <div class="detail-item">
                  <h4>申请事项</h4>
                  <p>{{ currentRequest.title }}</p>
                </div>
                <div class="detail-item">
                  <h4>申请内容</h4>
                  <p>{{ currentRequest.content }}</p>
                </div>
                <div class="detail-item">
                  <h4>申请日期</h4>
                  <p>{{ currentRequest.date }}</p>
                </div>
                <div class="detail-item">
                  <h4>状态</h4>
                  <p :class="['status', getStatusClass(currentRequest.status)]">
                    {{ getStatusText(currentRequest.status) }}
                  </p>
                </div>
                <div v-if="currentRequest.status !== 'pending'" class="detail-item">
                  <h4>处理结果</h4>
                  <p>{{ currentRequest.result || '暂无' }}</p>
                </div>
                <div v-if="currentRequest.status !== 'pending'" class="detail-item">
                  <h4>处理时间</h4>
                  <p>{{ currentRequest.processDate || '暂无' }}</p>
                </div>
                <div v-if="currentRequest.status === 'pending'" class="action-buttons">
                  <button @click="approveRequest(currentRequest)" class="approve-btn">批准申请</button>
                  <button @click="rejectRequest(currentRequest)" class="reject-btn">拒绝申请</button>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 发布工作和任务 -->
        <div v-if="activeTab === 1" class="publish-tasks">
          <div class="task-form">
            <h3>发布新任务</h3>
            <div class="form-group">
              <label>任务标题</label>
              <input type="text" v-model="newTask.title" placeholder="请输入任务标题" class="form-input">
            </div>
            <div class="form-group">
              <label>任务类型</label>
              <select v-model="newTask.type" class="form-select">
                <option value="daily">日常工作</option>
                <option value="project">项目任务</option>
                <option value="emergency">紧急任务</option>
                <option value="meeting">会议通知</option>
              </select>
            </div>
            <div class="form-group">
              <label>任务内容</label>
              <textarea v-model="newTask.content" placeholder="请输入任务详细内容" class="form-textarea"></textarea>
            </div>
            <div class="form-group">
              <label>负责部门</label>
              <select v-model="newTask.department" class="form-select">
                <option value="all">全体部门</option>
                <option value="admin">行政部</option>
                <option value="service">服务部</option>
                <option value="finance">财务部</option>
                <option value="tech">技术部</option>
              </select>
            </div>
            <div class="form-group">
              <label>截止日期</label>
              <input type="date" v-model="newTask.deadline" class="form-input">
            </div>
            <div class="form-group">
              <label>优先级</label>
              <div class="priority-options">
                <label class="priority-option">
                  <input type="radio" v-model="newTask.priority" value="low">
                  <span class="priority-label low">低</span>
                </label>
                <label class="priority-option">
                  <input type="radio" v-model="newTask.priority" value="medium">
                  <span class="priority-label medium">中</span>
                </label>
                <label class="priority-option">
                  <input type="radio" v-model="newTask.priority" value="high">
                  <span class="priority-label high">高</span>
                </label>
              </div>
            </div>
            <div class="form-actions">
              <button @click="publishTask" class="publish-btn">发布任务</button>
              <button @click="resetTaskForm" class="reset-btn">重置</button>
            </div>
          </div>

          <div class="published-tasks">
            <h3>已发布的任务</h3>
            <div class="search-section">
              <input 
                type="text" 
                v-model="taskSearchKeyword" 
                placeholder="搜索任务..." 
                class="search-input"
              >
              <select v-model="taskTypeFilter" class="filter-select">
                <option value="all">所有类型</option>
                <option value="daily">日常工作</option>
                <option value="project">项目任务</option>
                <option value="emergency">紧急任务</option>
                <option value="meeting">会议通知</option>
              </select>
            </div>
            <div class="tasks-list">
              <div v-for="(task, index) in filteredTasks" :key="index" class="task-card">
                <div class="task-header">
                  <h4>{{ task.title }}</h4>
                  <span :class="['priority-badge', task.priority]">{{ getPriorityText(task.priority) }}</span>
                </div>
                <div class="task-info">
                  <p class="task-type">{{ getTaskTypeText(task.type) }}</p>
                  <p class="task-department">负责部门: {{ getDepartmentText(task.department) }}</p>
                  <p class="task-date">发布日期: {{ task.publishDate }}</p>
                  <p class="task-deadline">截止日期: {{ task.deadline }}</p>
                </div>
                <div class="task-content">{{ task.content }}</div>
                <div class="task-actions">
                  <button @click="editTask(task)" class="edit-btn">编辑</button>
                  <button @click="deleteTask(index)" class="delete-btn">删除</button>
                </div>
              </div>
            </div>
          </div>

          <!-- 编辑任务弹窗 -->
          <div v-if="showTaskEdit" class="detail-modal">
            <div class="modal-content">
              <div class="modal-header">
                <h3>编辑任务</h3>
                <button @click="showTaskEdit = false" class="close-btn">×</button>
              </div>
              <div class="modal-body">
                <div class="form-group">
                  <label>任务标题</label>
                  <input type="text" v-model="editingTask.title" class="form-input">
                </div>
                <div class="form-group">
                  <label>任务类型</label>
                  <select v-model="editingTask.type" class="form-select">
                    <option value="daily">日常工作</option>
                    <option value="project">项目任务</option>
                    <option value="emergency">紧急任务</option>
                    <option value="meeting">会议通知</option>
                  </select>
                </div>
                <div class="form-group">
                  <label>任务内容</label>
                  <textarea v-model="editingTask.content" class="form-textarea"></textarea>
                </div>
                <div class="form-group">
                  <label>负责部门</label>
                  <select v-model="editingTask.department" class="form-select">
                    <option value="all">全体部门</option>
                    <option value="admin">行政部</option>
                    <option value="service">服务部</option>
                    <option value="finance">财务部</option>
                    <option value="tech">技术部</option>
                  </select>
                </div>
                <div class="form-group">
                  <label>截止日期</label>
                  <input type="date" v-model="editingTask.deadline" class="form-input">
                </div>
                <div class="form-group">
                  <label>优先级</label>
                  <div class="priority-options">
                    <label class="priority-option">
                      <input type="radio" v-model="editingTask.priority" value="low">
                      <span class="priority-label low">低</span>
                    </label>
                    <label class="priority-option">
                      <input type="radio" v-model="editingTask.priority" value="medium">
                      <span class="priority-label medium">中</span>
                    </label>
                    <label class="priority-option">
                      <input type="radio" v-model="editingTask.priority" value="high">
                      <span class="priority-label high">高</span>
                    </label>
                  </div>
                </div>
                <div class="form-actions">
                  <button @click="updateTask" class="save-btn">保存修改</button>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 查看相关记录 -->
        <div v-if="activeTab === 2" class="view-records">
          <div class="record-tabs">
            <div 
              v-for="(recordTab, index) in recordTabs" 
              :key="index" 
              :class="['record-tab', { active: activeRecordTab === index }]"
              @click="activeRecordTab = index"
            >
              {{ recordTab }}
            </div>
          </div>

          <!-- 审批记录 -->
          <div v-if="activeRecordTab === 0" class="approval-records">
            <div class="search-section">
              <input 
                type="text" 
                v-model="approvalRecordSearchKeyword" 
                placeholder="搜索审批记录..." 
                class="search-input"
              >
              <div class="date-filter">
                <span>日期范围:</span>
                <input type="date" v-model="approvalDateRange.start" class="date-input">
                <span>至</span>
                <input type="date" v-model="approvalDateRange.end" class="date-input">
                <button @click="filterApprovalRecords" class="filter-btn">筛选</button>
              </div>
            </div>

            <div class="table-container">
              <table class="records-table">
                <thead>
                  <tr>
                    <th>申请编号</th>
                    <th>申请人</th>
                    <th>申请事项</th>
                    <th>申请日期</th>
                    <th>处理日期</th>
                    <th>处理结果</th>
                    <th>处理人</th>
                    <th>操作</th>
                  </tr>
                </thead>
                <tbody>
                  <tr v-for="(record, index) in filteredApprovalRecords" :key="index">
                    <td>{{ record.id }}</td>
                    <td>{{ record.applicant }}</td>
                    <td>{{ record.title }}</td>
                    <td>{{ record.date }}</td>
                    <td>{{ record.processDate }}</td>
                    <td>
                      <span :class="['status', getStatusClass(record.status)]">
                        {{ getStatusText(record.status) }}
                      </span>
                    </td>
                    <td>{{ record.processor }}</td>
                    <td>
                      <button @click="viewRecordDetail(record)" class="view-btn">详情</button>
                    </td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>

          <!-- 任务完成记录 -->
          <div v-if="activeRecordTab === 1" class="task-records">
            <div class="search-section">
              <input 
                type="text" 
                v-model="taskRecordSearchKeyword" 
                placeholder="搜索任务记录..." 
                class="search-input"
              >
              <select v-model="taskStatusFilter" class="filter-select">
                <option value="all">所有状态</option>
                <option value="completed">已完成</option>
                <option value="inProgress">进行中</option>
                <option value="overdue">已逾期</option>
              </select>
            </div>

            <div class="table-container">
              <table class="records-table">
                <thead>
                  <tr>
                    <th>任务编号</th>
                    <th>任务标题</th>
                    <th>负责部门</th>
                    <th>发布日期</th>
                    <th>截止日期</th>
                    <th>完成日期</th>
                    <th>状态</th>
                    <th>操作</th>
                  </tr>
                </thead>
                <tbody>
                  <tr v-for="(record, index) in filteredTaskRecords" :key="index">
                    <td>{{ record.id }}</td>
                    <td>{{ record.title }}</td>
                    <td>{{ getDepartmentText(record.department) }}</td>
                    <td>{{ record.publishDate }}</td>
                    <td>{{ record.deadline }}</td>
                    <td>{{ record.completionDate || '-' }}</td>
                    <td>
                      <span :class="['status', getTaskStatusClass(record.status)]">
                        {{ getTaskStatusText(record.status) }}
                      </span>
                    </td>
                    <td>
                      <button @click="viewTaskRecordDetail(record)" class="view-btn">详情</button>
                    </td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>

          <!-- 工作统计 -->
          <div v-if="activeRecordTab === 2" class="work-statistics">
            <div class="statistics-cards">
              <div class="stat-card">
                <div class="stat-icon approval-icon">📝</div>
                <div class="stat-info">
                  <div class="stat-title">审批总数</div>
                  <div class="stat-value">{{ statistics.totalApprovals }}</div>
                </div>
              </div>
              <div class="stat-card">
                <div class="stat-icon task-icon">📋</div>
                <div class="stat-info">
                  <div class="stat-title">任务总数</div>
                  <div class="stat-value">{{ statistics.totalTasks }}</div>
                </div>
              </div>
              <div class="stat-card">
                <div class="stat-icon completed-icon">✅</div>
                <div class="stat-info">
                  <div class="stat-title">已完成任务</div>
                  <div class="stat-value">{{ statistics.completedTasks }}</div>
                </div>
              </div>
              <div class="stat-card">
                <div class="stat-icon pending-icon">⏳</div>
                <div class="stat-info">
                  <div class="stat-title">待处理审批</div>
                  <div class="stat-value">{{ statistics.pendingApprovals }}</div>
                </div>
              </div>
            </div>

            <div class="statistics-charts">
              <div class="chart-container">
                <h3>审批处理情况</h3>
                <div class="pie-chart">
                  <div class="pie-segment approved" :style="{ '--percentage': statistics.approvalPercentages.approved + '%' }">
                    <span class="segment-label">已批准 {{ statistics.approvalPercentages.approved }}%</span>
                  </div>
                  <div class="pie-segment rejected" :style="{ '--percentage': statistics.approvalPercentages.rejected + '%' }">
                    <span class="segment-label">已拒绝 {{ statistics.approvalPercentages.rejected }}%</span>
                  </div>
                  <div class="pie-segment pending" :style="{ '--percentage': statistics.approvalPercentages.pending + '%' }">
                    <span class="segment-label">待处理 {{ statistics.approvalPercentages.pending }}%</span>
                  </div>
                </div>
              </div>
              
              <div class="chart-container">
                <h3>任务完成情况</h3>
                <div class="bar-chart">
                  <div class="bar-item">
                    <div class="bar-label">已完成</div>
                    <div class="bar-container">
                      <div class="bar completed" :style="{ width: (statistics.taskPercentages.completed) + '%' }"></div>
                    </div>
                    <div class="bar-value">{{ statistics.taskPercentages.completed }}%</div>
                  </div>
                  <div class="bar-item">
                    <div class="bar-label">进行中</div>
                    <div class="bar-container">
                      <div class="bar in-progress" :style="{ width: (statistics.taskPercentages.inProgress) + '%' }"></div>
                    </div>
                    <div class="bar-value">{{ statistics.taskPercentages.inProgress }}%</div>
                  </div>
                  <div class="bar-item">
                    <div class="bar-label">已逾期</div>
                    <div class="bar-container">
                      <div class="bar overdue" :style="{ width: (statistics.taskPercentages.overdue) + '%' }"></div>
                    </div>
                    <div class="bar-value">{{ statistics.taskPercentages.overdue }}%</div>
                  </div>
                </div>
              </div>
            </div>

            <div class="monthly-report">
              <h3>月度工作报告</h3>
              <div class="month-selector">
                <button @click="prevMonth" class="month-btn">◀</button>
                <span class="current-month">{{ currentMonthYear }}</span>
                <button @click="nextMonth" class="month-btn">▶</button>
              </div>
              <div class="monthly-stats">
                <div class="monthly-stat-item">
                  <div class="stat-label">审批总数</div>
                  <div class="stat-value">{{ monthlyStats.approvals }}</div>
                </div>
                <div class="monthly-stat-item">
                  <div class="stat-label">任务发布数</div>
                  <div class="stat-value">{{ monthlyStats.tasksPublished }}</div>
                </div>
                <div class="monthly-stat-item">
                  <div class="stat-label">任务完成数</div>
                  <div class="stat-value">{{ monthlyStats.tasksCompleted }}</div>
                </div>
                <div class="monthly-stat-item">
                  <div class="stat-label">平均处理时间</div>
                  <div class="stat-value">{{ monthlyStats.avgProcessTime }} 天</div>
                </div>
              </div>
            </div>
          </div>

          <!-- 记录详情弹窗 -->
          <div v-if="showRecordDetail" class="detail-modal">
            <div class="modal-content">
              <div class="modal-header">
                <h3>记录详情</h3>
                <button @click="showRecordDetail = false" class="close-btn">×</button>
              </div>
              <div class="modal-body">
                <div v-if="recordType === 'approval'" class="approval-record-detail">
                  <div class="detail-item">
                    <h4>申请编号</h4>
                    <p>{{ currentRecord.id }}</p>
                  </div>
                  <div class="detail-item">
                    <h4>申请人</h4>
                    <p>{{ currentRecord.applicant }}</p>
                  </div>
                  <div class="detail-item">
                    <h4>联系方式</h4>
                    <p>{{ currentRecord.contact }}</p>
                  </div>
                  <div class="detail-item">
                    <h4>申请事项</h4>
                    <p>{{ currentRecord.title }}</p>
                  </div>
                  <div class="detail-item">
                    <h4>申请内容</h4>
                    <p>{{ currentRecord.content }}</p>
                  </div>
                  <div class="detail-item">
                    <h4>申请日期</h4>
                    <p>{{ currentRecord.date }}</p>
                  </div>
                  <div class="detail-item">
                    <h4>处理结果</h4>
                    <p :class="['status', getStatusClass(currentRecord.status)]">
                      {{ getStatusText(currentRecord.status) }}
                    </p>
                  </div>
                  <div class="detail-item">
                    <h4>处理时间</h4>
                    <p>{{ currentRecord.processDate }}</p>
                  </div>
                  <div class="detail-item">
                    <h4>处理人</h4>
                    <p>{{ currentRecord.processor }}</p>
                  </div>
                  <div class="detail-item">
                    <h4>处理意见</h4>
                    <p>{{ currentRecord.comment || '无' }}</p>
                  </div>
                </div>
                <div v-else-if="recordType === 'task'" class="task-record-detail">
                  <div class="detail-item">
                    <h4>任务编号</h4>
                    <p>{{ currentRecord.id }}</p>
                  </div>
                  <div class="detail-item">
                    <h4>任务标题</h4>
                    <p>{{ currentRecord.title }}</p>
                  </div>
                  <div class="detail-item">
                    <h4>任务类型</h4>
                    <p>{{ getTaskTypeText(currentRecord.type) }}</p>
                  </div>
                  <div class="detail-item">
                    <h4>任务内容</h4>
                    <p>{{ currentRecord.content }}</p>
                  </div>
                  <div class="detail-item">
                    <h4>负责部门</h4>
                    <p>{{ getDepartmentText(currentRecord.department) }}</p>
                  </div>
                  <div class="detail-item">
                    <h4>发布日期</h4>
                    <p>{{ currentRecord.publishDate }}</p>
                  </div>
                  <div class="detail-item">
                    <h4>截止日期</h4>
                    <p>{{ currentRecord.deadline }}</p>
                  </div>
                  <div class="detail-item">
                    <h4>完成日期</h4>
                    <p>{{ currentRecord.completionDate || '-' }}</p>
                  </div>
                  <div class="detail-item">
                    <h4>状态</h4>
                    <p :class="['status', getTaskStatusClass(currentRecord.status)]">
                      {{ getTaskStatusText(currentRecord.status) }}
                    </p>
                  </div>
                  <div class="detail-item">
                    <h4>完成情况</h4>
                    <p>{{ currentRecord.completionNote || '无' }}</p>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'AdminManagementSystem',
  data() {
    return {
      userName: '张经理',
      searchKeyword: '',
      activeTab: 0,
      tabs: ['审批请求', '发布工作和任务', '查看相关记录'],
      
      // 审批请求数据
      approvalSearchKeyword: '',
      statusFilter: 'all',
      approvalRequests: [
        {
          id: 'REQ001',
          applicant: '李明',
          contact: '13812345678',
          title: '社会救助申请',
          content: '因家庭经济困难，申请低保救助',
          date: '2024-05-10',
          status: 'pending',
          result: '',
          processDate: '',
          processor: ''
        },
        {
          id: 'REQ002',
          applicant: '王芳',
          contact: '13987654321',
          title: '就业援助申请',
          content: '申请就业技能培训和就业岗位推荐',
          date: '2024-05-08',
          status: 'approved',
          result: '批准参加下一期就业技能培训',
          processDate: '2024-05-12',
          processor: '张经理',
          comment: '符合条件，予以批准'
        },
        {
          id: 'REQ003',
          applicant: '刘伟',
          contact: '13765432198',
          title: '不动产登记申请',
          content: '申请农村宅基地不动产权证办理',
          date: '2024-05-05',
          status: 'rejected',
          result: '材料不齐全，需补充提交',
          processDate: '2024-05-09',
          processor: '张经理',
          comment: '缺少土地权属证明材料，请补充后重新提交'
        },
        {
          id: 'REQ004',
          applicant: '赵红',
          contact: '13609876543',
          title: '农业技术指导申请',
          content: '申请水稻种植技术指导和病虫害防治',
          date: '2024-05-12',
          status: 'pending',
          result: '',
          processDate: '',
          processor: ''
        },
        {
          id: 'REQ005',
          applicant: '张强',
          contact: '13512345678',
          title: '医疗保障申请',
          content: '申请农村医疗保险报销手续办理',
          date: '2024-05-11',
          status: 'pending',
          result: '',
          processDate: '',
          processor: ''
        }
      ],
      showRequestDetail: false,
      currentRequest: {},
      
      // 发布工作和任务数据
      newTask: {
        title: '',
        type: 'daily',
        content: '',
        department: 'all',
        deadline: '',
        priority: 'medium'
      },
      taskSearchKeyword: '',
      taskTypeFilter: 'all',
      tasks: [
        {
          id: 'TASK001',
          title: '村级便民服务站点检查',
          type: 'daily',
          content: '对各村级便民服务站点进行季度检查，评估服务质量和设施状况',
          department: 'service',
          publishDate: '2024-05-01',
          deadline: '2024-05-20',
          priority: 'medium'
        },
        {
          id: 'TASK002',
          title: '防汛应急预案演练',
          type: 'emergency',
          content: '组织各村开展防汛应急预案演练，检验应急响应能力',
          department: 'all',
          publishDate: '2024-05-05',
          deadline: '2024-05-15',
          priority: 'high'
        },
        {
          id: 'TASK003',
          title: '农业技术培训会议',
          type: 'meeting',
          content: '组织农技人员和村民代表参加水稻种植技术培训会议',
          department: 'tech',
          publishDate: '2024-05-08',
          deadline: '2024-05-25',
          priority: 'medium'
        },
        {
          id: 'TASK004',
          title: '乡村振兴项目规划',
          type: 'project',
          content: '编制下半年乡村振兴项目规划，明确重点项目和资金安排',
          department: 'admin',
          publishDate: '2024-05-10',
          deadline: '2024-06-10',
          priority: 'high'
        }
      ],
      showTaskEdit: false,
      editingTask: {},
      editingTaskIndex: -1,
      
      // 查看相关记录数据
      activeRecordTab: 0,
      recordTabs: ['审批记录', '任务完成记录', '工作统计'],
      approvalRecordSearchKeyword: '',
      approvalDateRange: {
        start: '',
        end: ''
      },
      approvalRecords: [
        {
          id: 'REQ002',
          applicant: '王芳',
          contact: '13987654321',
          title: '就业援助申请',
          content: '申请就业技能培训和就业岗位推荐',
          date: '2024-05-08',
          status: 'approved',
          result: '批准参加下一期就业技能培训',
          processDate: '2024-05-12',
          processor: '张经理',
          comment: '符合条件，予以批准'
        },
        {
          id: 'REQ003',
          applicant: '刘伟',
          contact: '13765432198',
          title: '不动产登记申请',
          content: '申请农村宅基地不动产权证办理',
          date: '2024-05-05',
          status: 'rejected',
          result: '材料不齐全，需补充提交',
          processDate: '2024-05-09',
          processor: '张经理',
          comment: '缺少土地权属证明材料，请补充后重新提交'
        },
        {
          id: 'REQ006',
          applicant: '陈明',
          contact: '13898765432',
          title: '计划生育服务申请',
          content: '申请计划生育家庭奖励扶助',
          date: '2024-04-25',
          status: 'approved',
          result: '符合条件，予以批准',
          processDate: '2024-04-30',
          processor: '张经理',
          comment: '材料齐全，符合政策规定'
        },
        {
          id: 'REQ007',
          applicant: '周丽',
          contact: '13712345678',
          title: '法律咨询服务',
          content: '申请土地承包纠纷法律咨询',
          date: '2024-04-28',
          status: 'approved',
          result: '安排法律顾问提供咨询服务',
          processDate: '2024-05-02',
          processor: '张经理',
          comment: '情况属实，安排专业人员对接'
        }
      ],
      taskRecordSearchKeyword: '',
      taskStatusFilter: 'all',
      taskRecords: [
        {
          id: 'TASK001',
          title: '村级便民服务站点检查',
          type: 'daily',
          content: '对各村级便民服务站点进行季度检查，评估服务质量和设施状况',
          department: 'service',
          publishDate: '2024-05-01',
          deadline: '2024-05-20',
          completionDate: '',
          status: 'inProgress',
          completionNote: ''
        },
        {
          id: 'TASK002',
          title: '防汛应急预案演练',
          type: 'emergency',
          content: '组织各村开展防汛应急预案演练，检验应急响应能力',
          department: 'all',
          publishDate: '2024-05-05',
          deadline: '2024-05-15',
          completionDate: '2024-05-14',
          status: 'completed',
          completionNote: '各村按计划完成演练，发现问题已整改'
        },
        {
          id: 'TASK005',
          title: '一季度财务报表审核',
          type: 'daily',
          content: '审核各部门一季度财务报表，确保数据准确',
          department: 'finance',
          publishDate: '2024-04-01',
          deadline: '2024-04-15',
          completionDate: '2024-04-20',
          status: 'overdue',
          completionNote: '因部分数据核实延迟，导致逾期完成'
        },
        {
          id: 'TASK006',
          title: '便民服务中心设备更新',
          type: 'project',
          content: '更新便民服务中心电脑设备和网络设施',
          department: 'admin',
          publishDate: '2024-04-10',
          deadline: '2024-04-30',
          completionDate: '2024-04-28',
          status: 'completed',
          completionNote: '按计划完成设备更新，系统运行正常'
        }
      ],
      showRecordDetail: false,
      currentRecord: {},
      recordType: '',
      
      // 统计数据
      statistics: {
        totalApprovals: 6,
        totalTasks: 8,
        completedTasks: 3,
        pendingApprovals: 3,
        approvalPercentages: {
          approved: 50,
          rejected: 17,
          pending: 33
        },
        taskPercentages: {
          completed: 38,
          inProgress: 50,
          overdue: 12
        }
      },
      
      // 月度报告数据
      currentMonth: 4, // 5月
      currentYear: 2024,
      monthlyStats: {
        approvals: 8,
        tasksPublished: 6,
        tasksCompleted: 4,
        avgProcessTime: 3.5
      }
    };
  },
  computed: {
    // 审批请求过滤
    filteredApprovalRequests() {
      let filtered = this.approvalRequests;
      
      if (this.approvalSearchKeyword) {
        const keyword = this.approvalSearchKeyword.toLowerCase();
        filtered = filtered.filter(request => 
          request.applicant.toLowerCase().includes(keyword) || 
          request.title.toLowerCase().includes(keyword)
        );
      }
      
      if (this.statusFilter !== 'all') {
        filtered = filtered.filter(request => request.status === this.statusFilter);
      }
      
      return filtered;
    },
    
    // 任务过滤
    filteredTasks() {
      let filtered = this.tasks;
      
      if (this.taskSearchKeyword) {
        const keyword = this.taskSearchKeyword.toLowerCase();
        filtered = filtered.filter(task => 
          task.title.toLowerCase().includes(keyword) || 
          task.content.toLowerCase().includes(keyword)
        );
      }
      
      if (this.taskTypeFilter !== 'all') {
        filtered = filtered.filter(task => task.type === this.taskTypeFilter);
      }
      
      return filtered;
    },
    
    // 审批记录过滤
    filteredApprovalRecords() {
      let filtered = this.approvalRecords;
      
      if (this.approvalRecordSearchKeyword) {
        const keyword = this.approvalRecordSearchKeyword.toLowerCase();
        filtered = filtered.filter(record => 
          record.applicant.toLowerCase().includes(keyword) || 
          record.title.toLowerCase().includes(keyword)
        );
      }
      
      if (this.approvalDateRange.start && this.approvalDateRange.end) {
        filtered = filtered.filter(record => {
          const recordDate = new Date(record.processDate);
          const startDate = new Date(this.approvalDateRange.start);
          const endDate = new Date(this.approvalDateRange.end);
          return recordDate >= startDate && recordDate <= endDate;
        });
      }
      
      return filtered;
    },
    
    // 任务记录过滤
    filteredTaskRecords() {
      let filtered = this.taskRecords;
      
      if (this.taskRecordSearchKeyword) {
        const keyword = this.taskRecordSearchKeyword.toLowerCase();
        filtered = filtered.filter(record => 
          record.title.toLowerCase().includes(keyword)
        );
      }
      
      if (this.taskStatusFilter !== 'all') {
        filtered = filtered.filter(record => record.status === this.taskStatusFilter);
      }
      
      return filtered;
    },
    
    // 当前月份年份显示
    currentMonthYear() {
      const months = ['一月', '二月', '三月', '四月', '五月', '六月', '七月', '八月', '九月', '十月', '十一月', '十二月'];
      return `${this.currentYear}年 ${months[this.currentMonth]}`;
    }
  },
  methods: {
    // 全局搜索
    searchAll() {
      if (this.searchKeyword) {
        const keyword = this.searchKeyword.toLowerCase();
        
        // 在审批请求中搜索
        const approvalResults = this.approvalRequests.filter(request => 
          request.applicant.toLowerCase().includes(keyword) || 
          request.title.toLowerCase().includes(keyword)
        );
        
        // 在任务中搜索
        const taskResults = this.tasks.filter(task => 
          task.title.toLowerCase().includes(keyword)
        );
        
        // 在记录中搜索
        const recordResults = this.approvalRecords.filter(record => 
          record.applicant.toLowerCase().includes(keyword) || 
          record.title.toLowerCase().includes(keyword)
        );
        
        // 根据搜索结果切换到相应的标签页
        if (approvalResults.length > 0) {
          this.activeTab = 0;
          this.approvalSearchKeyword = this.searchKeyword;
        } else if (taskResults.length > 0) {
          this.activeTab = 1;
          this.taskSearchKeyword = this.searchKeyword;
        } else if (recordResults.length > 0) {
          this.activeTab = 2;
          this.activeRecordTab = 0;
          this.approvalRecordSearchKeyword = this.searchKeyword;
        }
      }
    },
    
    // 审批请求搜索
    searchApprovalRequests() {
      // 已通过计算属性实现
    },
    
    // 获取状态样式类
    getStatusClass(status) {
      switch (status) {
        case 'approved': return 'approved';
        case 'rejected': return 'rejected';
        case 'pending': return 'pending';
        default: return '';
      }
    },
    
    // 获取状态文本
    getStatusText(status) {
      switch (status) {
        case 'approved': return '已批准';
        case 'rejected': return '已拒绝';
        case 'pending': return '待处理';
        default: return '';
      }
    },
    
    // 查看申请详情
    viewRequestDetail(request) {
      this.currentRequest = { ...request };
      this.showRequestDetail = true;
    },
    
    // 批准申请
    approveRequest(request) {
      const index = this.approvalRequests.findIndex(item => item.id === request.id);
      if (index !== -1) {
        this.approvalRequests[index].status = 'approved';
        this.approvalRequests[index].result = '申请已批准';
        this.approvalRequests[index].processDate = new Date().toISOString().split('T')[0];
        this.approvalRequests[index].processor = this.userName;
        
        // 添加到审批记录
        this.approvalRecords.unshift({ ...this.approvalRequests[index] });
        
        // 更新统计数据
        this.updateStatistics();
        
        // 如果是在详情弹窗中操作，更新当前请求
        if (this.showRequestDetail && this.currentRequest.id === request.id) {
          this.currentRequest = { ...this.approvalRequests[index] };
        }
        
        alert('申请已批准');
      }
    },
    
    // 拒绝申请
    rejectRequest(request) {
      const index = this.approvalRequests.findIndex(item => item.id === request.id);
      if (index !== -1) {
        this.approvalRequests[index].status = 'rejected';
        this.approvalRequests[index].result = '申请已拒绝';
        this.approvalRequests[index].processDate = new Date().toISOString().split('T')[0];
        this.approvalRequests[index].processor = this.userName;
        
        // 添加到审批记录
        this.approvalRecords.unshift({ ...this.approvalRequests[index] });
        
        // 更新统计数据
        this.updateStatistics();
        
        // 如果是在详情弹窗中操作，更新当前请求
        if (this.showRequestDetail && this.currentRequest.id === request.id) {
          this.currentRequest = { ...this.approvalRequests[index] };
        }
        
        alert('申请已拒绝');
      }
    },
    
    // 发布任务
    publishTask() {
      if (!this.newTask.title || !this.newTask.content || !this.newTask.deadline) {
        alert('请填写完整的任务信息');
        return;
      }
      
      const taskId = 'TASK' + (this.tasks.length + 7).toString().padStart(3, '0');
      const task = {
        id: taskId,
        title: this.newTask.title,
        type: this.newTask.type,
        content: this.newTask.content,
        department: this.newTask.department,
        publishDate: new Date().toISOString().split('T')[0],
        deadline: this.newTask.deadline,
        priority: this.newTask.priority
      };
      
      // 添加到任务列表
      this.tasks.unshift(task);
      
      // 添加到任务记录
      this.taskRecords.unshift({
        ...task,
        completionDate: '',
        status: 'inProgress',
        completionNote: ''
      });
      
      // 更新统计数据
      this.updateStatistics();
      
      // 重置表单
      this.resetTaskForm();
      
      alert('任务发布成功');
    },
    
    // 重置任务表单
    resetTaskForm() {
      this.newTask = {
        title: '',
        type: 'daily',
        content: '',
        department: 'all',
        deadline: '',
        priority: 'medium'
      };
    },
    
    // 编辑任务
    editTask(task) {
      this.editingTaskIndex = this.tasks.findIndex(item => item.id === task.id);
      this.editingTask = { ...task };
      this.showTaskEdit = true;
    },
    
    // 更新任务
    updateTask() {
      if (this.editingTaskIndex !== -1) {
        this.tasks[this.editingTaskIndex] = { ...this.editingTask };
        
        // 更新任务记录
        const recordIndex = this.taskRecords.findIndex(record => record.id === this.editingTask.id);
        if (recordIndex !== -1) {
          this.taskRecords[recordIndex] = {
            ...this.taskRecords[recordIndex],
            title: this.editingTask.title,
            type: this.editingTask.type,
            content: this.editingTask.content,
            department: this.editingTask.department,
            deadline: this.editingTask.deadline
          };
        }
        
        this.showTaskEdit = false;
        alert('任务更新成功');
      }
    },
    
    // 删除任务
    deleteTask(index) {
      if (confirm('确定要删除此任务吗？')) {
        const taskId = this.tasks[index].id;
        this.tasks.splice(index, 1);
        
        // 删除对应的任务记录
        const recordIndex = this.taskRecords.findIndex(record => record.id === taskId);
        if (recordIndex !== -1) {
          this.taskRecords.splice(recordIndex, 1);
        }
        
        // 更新统计数据
        this.updateStatistics();
      }
    },
    
    // 获取优先级文本
    getPriorityText(priority) {
      switch (priority) {
        case 'low': return '低';
        case 'medium': return '中';
        case 'high': return '高';
        default: return '';
      }
    },
    
    // 获取任务类型文本
    getTaskTypeText(type) {
      switch (type) {
        case 'daily': return '日常工作';
        case 'project': return '项目任务';
        case 'emergency': return '紧急任务';
        case 'meeting': return '会议通知';
        default: return '';
      }
    },
    
    // 获取部门文本
    getDepartmentText(department) {
      switch (department) {
        case 'all': return '全体部门';
        case 'admin': return '行政部';
        case 'service': return '服务部';
        case 'finance': return '财务部';
        case 'tech': return '技术部';
        default: return '';
      }
    },
    
    // 筛选审批记录
    filterApprovalRecords() {
      // 已通过计算属性实现
    },
    
    // 获取任务状态样式类
    getTaskStatusClass(status) {
      switch (status) {
        case 'completed': return 'approved';
        case 'inProgress': return 'pending';
        case 'overdue': return 'rejected';
        default: return '';
      }
    },
    
    // 获取任务状态文本
    getTaskStatusText(status) {
      switch (status) {
        case 'completed': return '已完成';
        case 'inProgress': return '进行中';
        case 'overdue': return '已逾期';
        default: return '';
      }
    },
    
    // 查看记录详情
    viewRecordDetail(record) {
      this.currentRecord = { ...record };
      this.recordType = 'approval';
      this.showRecordDetail = true;
    },
    
    // 查看任务记录详情
    viewTaskRecordDetail(record) {
      this.currentRecord = { ...record };
      this.recordType = 'task';
      this.showRecordDetail = true;
    },
    
    // 更新统计数据
    updateStatistics() {
      // 计算审批统计
      const totalApprovals = this.approvalRequests.length;
      const approvedCount = this.approvalRequests.filter(req => req.status === 'approved').length;
      const rejectedCount = this.approvalRequests.filter(req => req.status === 'rejected').length;
      const pendingCount = this.approvalRequests.filter(req => req.status === 'pending').length;
      
      // 计算任务统计
      const totalTasks = this.taskRecords.length;
      const completedCount = this.taskRecords.filter(task => task.status === 'completed').length;
      const inProgressCount = this.taskRecords.filter(task => task.status === 'inProgress').length;
      const overdueCount = this.taskRecords.filter(task => task.status === 'overdue').length;
      
      this.statistics = {
        totalApprovals,
        totalTasks,
        completedTasks: completedCount,
        pendingApprovals: pendingCount,
        approvalPercentages: {
          approved: Math.round((approvedCount / totalApprovals) * 100),
          rejected: Math.round((rejectedCount / totalApprovals) * 100),
          pending: Math.round((pendingCount / totalApprovals) * 100)
        },
        taskPercentages: {
          completed: Math.round((completedCount / totalTasks) * 100),
          inProgress: Math.round((inProgressCount / totalTasks) * 100),
          overdue: Math.round((overdueCount / totalTasks) * 100)
        }
      };
    },
    
    // 上一个月
    prevMonth() {
      if (this.currentMonth === 0) {
        this.currentMonth = 11;
        this.currentYear--;
      } else {
        this.currentMonth--;
      }
      this.updateMonthlyStats();
    },
    
    // 下一个月
    nextMonth() {
      if (this.currentMonth === 11) {
        this.currentMonth = 0;
        this.currentYear++;
      } else {
        this.currentMonth++;
      }
      this.updateMonthlyStats();
    },
    
    // 更新月度统计
    updateMonthlyStats() {
      // 模拟不同月份的数据
      const monthData = {
        0: { approvals: 5, tasksPublished: 4, tasksCompleted: 3, avgProcessTime: 2.8 }, // 一月
        1: { approvals: 6, tasksPublished: 5, tasksCompleted: 4, avgProcessTime: 3.0 }, // 二月
        2: { approvals: 7, tasksPublished: 6, tasksCompleted: 5, avgProcessTime: 2.5 }, // 三月
        3: { approvals: 8, tasksPublished: 7, tasksCompleted: 6, avgProcessTime: 2.2 }, // 四月
        4: { approvals: 8, tasksPublished: 6, tasksCompleted: 4, avgProcessTime: 3.5 }, // 五月
        5: { approvals: 0, tasksPublished: 0, tasksCompleted: 0, avgProcessTime: 0 },   // 六月 (未来)
        6: { approvals: 0, tasksPublished: 0, tasksCompleted: 0, avgProcessTime: 0 },   // 七月 (未来)
        7: { approvals: 0, tasksPublished: 0, tasksCompleted: 0, avgProcessTime: 0 },   // 八月 (未来)
        8: { approvals: 0, tasksPublished: 0, tasksCompleted: 0, avgProcessTime: 0 },   // 九月 (未来)
        9: { approvals: 0, tasksPublished: 0, tasksCompleted: 0, avgProcessTime: 0 },   // 十月 (未来)
        10: { approvals: 0, tasksPublished: 0, tasksCompleted: 0, avgProcessTime: 0 },  // 十一月 (未来)
        11: { approvals: 0, tasksPublished: 0, tasksCompleted: 0, avgProcessTime: 0 }   // 十二月 (未来)
      };
      
      // 如果是未来月份，显示预计数据
      if (this.currentYear > 2024 || (this.currentYear === 2024 && this.currentMonth > 4)) {
        this.monthlyStats = {
          approvals: '预计 ' + (6 + Math.floor(Math.random() * 5)),
          tasksPublished: '预计 ' + (5 + Math.floor(Math.random() * 4)),
          tasksCompleted: '预计 ' + (4 + Math.floor(Math.random() * 3)),
          avgProcessTime: '预计 ' + (2 + Math.random() * 2).toFixed(1)
        };
      } else {
        this.monthlyStats = monthData[this.currentMonth];
      }
    }
  },
  mounted() {
    // 初始化月度统计
    this.updateMonthlyStats();
  }
};
</script>

<style>
/* 全局样式 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
  font-family: "Microsoft YaHei", "PingFang SC", sans-serif;
}

.admin-service-system {
  width: 100%;
  min-height: 100vh;
  background-color: #f5f5f5;
}

/* 头部样式 */
.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px 20px;
  background-color: #fff;
}

.header-left {
  display: flex;
  align-items: center;
}

.logo {
  width: 50px;
  height: 50px;
  margin-right: 10px;
}

.title {
  font-size: 24px;
  color: #e60012;
  font-weight: bold;
}

.header-right {
  font-size: 14px;
  color: #666;
}

/* 主导航样式 */
.main-nav {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
  height: 50px;
  background-color: #2c64ae;
  color: #fff;
}

.nav-items {
  display: flex;
}

.nav-item {
  padding: 0 15px;
  line-height: 50px;
  color: #fff;
  text-decoration: none;
  font-size: 16px;
}

.nav-item:hover {
  background-color: #1e4c8a;
}

.search-box {
  display: flex;
  align-items: center;
}

.search-input {
  width: 200px;
  height: 30px;
  padding: 0 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  outline: none;
}

.search-btn {
  width: 30px;
  height: 30px;
  margin-left: 5px;
  background-color: #fff;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
}

.user-info {
  display: flex;
  align-items: center;
}

.user-name {
  margin-left: 10px;
  font-size: 14px;
}

/* 系统标题样式 */
.system-title {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px 20px;
  background-color: #fff;
  border-bottom: 1px solid #ddd;
}

.left-title {
  font-size: 18px;
  color: #333;
}

.right-title {
  font-size: 18px;
  color: #e60012;
  font-weight: bold;
}

/* 主要内容区域样式 */
.main-content {
  padding: 20px;
}

/* 标签页样式 */
.tabs {
  display: flex;
  margin-bottom: 20px;
  background-color: #fff;
  border-radius: 4px;
  overflow: hidden;
}

.tab {
  padding: 12px 20px;
  cursor: pointer;
  font-size: 16px;
  color: #666;
  border-bottom: 2px solid transparent;
}

.tab.active {
  color: #2c64ae;
  border-bottom: 2px solid #2c64ae;
  font-weight: bold;
}

/* 标签页内容样式 */
.tab-content {
  background-color: #fff;
  border-radius: 4px;
  padding: 20px;
  min-height: 500px;
}

/* 搜索区域样式 */
.search-section {
  display: flex;
  margin-bottom: 20px;
  align-items: center;
  flex-wrap: wrap;
  gap: 10px;
}

.search-section .search-input {
  flex: 1;
  min-width: 200px;
  height: 36px;
  padding: 0 15px;
  border: 1px solid #ddd;
  border-radius: 4px;
  outline: none;
}

.search-section .search-btn {
  width: 80px;
  height: 36px;
  background-color: #2c64ae;
  color: #fff;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.filter-options {
  display: flex;
  align-items: center;
}

.filter-select {
  height: 36px;
  padding: 0 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  outline: none;
  background-color: #fff;
}

/* 表格样式 */
.table-container {
  overflow-x: auto;
  margin-bottom: 20px;
}

.approval-table,
.records-table {
  width: 100%;
  border-collapse: collapse;
}

.approval-table th,
.approval-table td,
.records-table th,
.records-table td {
  padding: 12px 15px;
  text-align: left;
  border-bottom: 1px solid #ddd;
}

.approval-table th,
.records-table th {
  background-color: #f5f5f5;
  font-weight: bold;
  color: #333;
}

.approval-table tr:hover,
.records-table tr:hover {
  background-color: #f9f9f9;
}

/* 状态样式 */
.status {
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
  color: #fff;
  display: inline-block;
}

.status.approved {
  background-color: #4caf50;
}

.status.rejected {
  background-color: #f44336;
}

.status.pending {
  background-color: #ff9800;
}

/* 按钮样式 */
.view-btn,
.approve-btn,
.reject-btn,
.edit-btn,
.delete-btn,
.filter-btn {
  padding: 4px 8px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 12px;
  margin-right: 5px;
}

.view-btn {
  background-color: #2c64ae;
  color: #fff;
}

.approve-btn {
  background-color: #4caf50;
  color: #fff;
}

.reject-btn {
  background-color: #f44336;
  color: #fff;
}

.edit-btn {
  background-color: #ff9800;
  color: #fff;
}

.delete-btn {
  background-color: #9e9e9e;
  color: #fff;
}

.filter-btn {
  background-color: #2c64ae;
  color: #fff;
}

/* 弹窗样式 */
.detail-modal {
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
  width: 80%;
  max-width: 800px;
  max-height: 80vh;
  background-color: #fff;
  border-radius: 4px;
  overflow: auto;
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 20px;
  border-bottom: 1px solid #ddd;
}

.modal-header h3 {
  font-size: 18px;
  color: #333;
}

.close-btn {
  width: 30px;
  height: 30px;
  background-color: transparent;
  border: none;
  font-size: 20px;
  cursor: pointer;
  color: #999;
}

.modal-body {
  padding: 20px;
}

.detail-item {
  margin-bottom: 20px;
}

.detail-item h4 {
  font-size: 16px;
  color: #333;
  margin-bottom: 10px;
}

.action-buttons {
  display: flex;
  justify-content: center;
  gap: 20px;
  margin-top: 20px;
}

/* 任务发布表单样式 */
.task-form {
  background-color: #f9f9f9;
  padding: 20px;
  border-radius: 4px;
  margin-bottom: 30px;
}

.task-form h3 {
  font-size: 18px;
  color: #333;
  margin-bottom: 20px;
}

.form-group {
  margin-bottom: 15px;
}

.form-group label {
  display: block;
  font-size: 14px;
  color: #666;
  margin-bottom: 5px;
}

.form-input,
.form-select,
.form-textarea {
  width: 100%;
  padding: 8px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  outline: none;
  font-size: 14px;
}

.form-textarea {
  min-height: 100px;
  resize: vertical;
}

.priority-options {
  display: flex;
  gap: 20px;
}

.priority-option {
  display: flex;
  align-items: center;
  cursor: pointer;
}

.priority-label {
  margin-left: 5px;
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
  color: #fff;
}

.priority-label.low {
  background-color: #8bc34a;
}

.priority-label.medium {
  background-color: #ff9800;
}

.priority-label.high {
  background-color: #f44336;
}

.form-actions {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  margin-top: 20px;
}

.publish-btn,
.reset-btn,
.save-btn {
  padding: 8px 16px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.publish-btn,
.save-btn {
  background-color: #2c64ae;
  color: #fff;
}

.reset-btn {
  background-color: #f5f5f5;
  color: #333;
  border: 1px solid #ddd;
}

/* 已发布任务列表样式 */
.published-tasks h3 {
  font-size: 18px;
  color: #333;
  margin-bottom: 20px;
}

.tasks-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
}

.task-card {
  padding: 15px;
  border: 1px solid #ddd;
  border-radius: 4px;
  background-color: #fff;
}

.task-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}

.task-header h4 {
  font-size: 16px;
  color: #333;
}

.priority-badge {
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
  color: #fff;
}

.priority-badge.low {
  background-color: #8bc34a;
}

.priority-badge.medium {
  background-color: #ff9800;
}

.priority-badge.high {
  background-color: #f44336;
}

.task-info {
  font-size: 14px;
  color: #666;
  margin-bottom: 10px;
}

.task-info p {
  margin-bottom: 5px;
}

.task-content {
  font-size: 14px;
  color: #333;
  margin-bottom: 15px;
  line-height: 1.5;
}

.task-actions {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

/* 记录标签页样式 */
.record-tabs {
  display: flex;
  margin-bottom: 20px;
  background-color: #f5f5f5;
  border-radius: 4px;
  overflow: hidden;
}

.record-tab {
  padding: 10px 15px;
  cursor: pointer;
  font-size: 14px;
  color: #666;
  border-bottom: 2px solid transparent;
}

.record-tab.active {
  color: #2c64ae;
  border-bottom: 2px solid #2c64ae;
  font-weight: bold;
}

/* 日期筛选样式 */
.date-filter {
  display: flex;
  align-items: center;
  gap: 10px;
  flex-wrap: wrap;
}

.date-input {
  height: 36px;
  padding: 0 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  outline: none;
}

/* 统计卡片样式 */
.statistics-cards {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 20px;
  margin-bottom: 30px;
}

.stat-card {
  display: flex;
  align-items: center;
  padding: 20px;
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
}

.stat-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  font-size: 24px;
  margin-right: 15px;
}

.approval-icon {
  background-color: #e3f2fd;
  color: #2196f3;
}

.task-icon {
  background-color: #e8f5e9;
  color: #4caf50;
}

.completed-icon {
  background-color: #f1f8e9;
  color: #8bc34a;
}

.pending-icon {
  background-color: #fff3e0;
  color: #ff9800;
}

.stat-info {
  flex: 1;
}

.stat-title {
  font-size: 14px;
  color: #666;
  margin-bottom: 5px;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  color: #333;
}

/* 统计图表样式 */
.statistics-charts {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(400px, 1fr));
  gap: 30px;
  margin-bottom: 30px;
}

.chart-container {
  background-color: #fff;
  padding: 20px;
  border-radius: 4px;
  box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
}

.chart-container h3 {
  font-size: 16px;
  color: #333;
  margin-bottom: 20px;
  text-align: center;
}

/* 饼图样式 */
.pie-chart {
  position: relative;
  width: 200px;
  height: 200px;
  border-radius: 50%;
  background: conic-gradient(
    #4caf50 0% var(--approved-percentage, 0%),
    #f44336 var(--approved-percentage, 0%) calc(var(--approved-percentage, 0%) + var(--rejected-percentage, 0%)),
    #ff9800 calc(var(--approved-percentage, 0%) + var(--rejected-percentage, 0%)) 100%
  );
  margin: 0 auto;
}

.pie-segment {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  display: flex;
  justify-content: center;
  align-items: center;
}

.segment-label {
  background-color: rgba(255, 255, 255, 0.8);
  padding: 2px 5px;
  border-radius: 3px;
  font-size: 12px;
  white-space: nowrap;
}

/* 柱状图样式 */
.bar-chart {
  padding: 20px 0;
}

.bar-item {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}

.bar-label {
  width: 60px;
  font-size: 14px;
  color: #666;
}

.bar-container {
  flex: 1;
  height: 20px;
  background-color: #f5f5f5;
  border-radius: 10px;
  overflow: hidden;
  margin: 0 15px;
}

.bar {
  height: 100%;
  border-radius: 10px;
}

.bar.completed {
  background-color: #4caf50;
}

.bar.in-progress {
  background-color: #ff9800;
}

.bar.overdue {
  background-color: #f44336;
}

.bar-value {
  width: 40px;
  font-size: 14px;
  color: #333;
  text-align: right;
}

/* 月度报告样式 */
.monthly-report {
  background-color: #fff;
  padding: 20px;
  border-radius: 4px;
  box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
}

.monthly-report h3 {
  font-size: 16px;
  color: #333;
  margin-bottom: 20px;
  text-align: center;
}

.month-selector {
  display: flex;
  justify-content: center;
  align-items: center;
  margin-bottom: 20px;
}

.month-btn {
  width: 30px;
  height: 30px;
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  cursor: pointer;
}

.current-month {
  margin: 0 15px;
  font-size: 16px;
  font-weight: bold;
  color: #333;
}

.monthly-stats {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 20px;
}

.monthly-stat-item {
  text-align: center;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 4px;
}

.stat-label {
  font-size: 14px;
  color: #666;
  margin-bottom: 10px;
}

/* 响应式适配 */
@media screen and (max-width: 768px) {
  .header-left .title {
    font-size: 18px;
  }
  
  .header-right {
    display: none;
  }
  
  .main-nav {
    flex-direction: column;
    height: auto;
    padding: 10px;
  }
  
  .nav-items {
    width: 100%;
    overflow-x: auto;
    white-space: nowrap;
    margin-bottom: 10px;
  }
  
  .nav-item {
    padding: 0 10px;
    line-height: 40px;
    font-size: 14px;
  }
  
  .search-box {
    width: 100%;
    margin-bottom: 10px;
  }
  
  .search-input {
    width: 100%;
  }
  
  .system-title {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .left-title, .right-title {
    font-size: 16px;
    margin-bottom: 5px;
  }
  
  .tabs {
    flex-wrap: wrap;
  }
  
  .tab {
    padding: 10px 15px;
    font-size: 14px;
    flex: 1;
    text-align: center;
  }
  
  .search-section {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .search-section .search-input {
    width: 100%;
  }
  
  .filter-options {
    width: 100%;
    margin-top: 10px;
  }
  
  .date-filter {
    width: 100%;
    margin-top: 10px;
  }
  
  .tasks-list {
    grid-template-columns: 1fr;
  }
  
  .statistics-charts {
    grid-template-columns: 1fr;
  }
  
  .modal-content {
    width: 95%;
  }
}
</style>