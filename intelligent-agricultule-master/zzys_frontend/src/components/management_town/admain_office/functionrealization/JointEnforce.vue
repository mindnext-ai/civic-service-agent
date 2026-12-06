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
          <span class="location-icon">
            <i class="location-dot"></i>
          </span>
          <span class="location-text">当前位置：</span>
          <a href="#" class="breadcrumb-link">首页</a>
          <span class="separator">&gt;</span>
          <a href="#" class="breadcrumb-link">行政执法办</a>
          <span class="separator">&gt;</span>
          <span class="current-page">联合执法调度</span>
        </div>
        <div class="page-actions">
          <button class="action-btn help-btn">
            <i class="icon-help"></i>
            帮助
          </button>
        </div>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <!-- 标题 -->
        <h1 class="page-title">联合执法调度</h1>

        <!-- 任务概览 -->
        <div class="task-overview">
          <div class="overview-card">
            <div class="overview-icon bg-blue">
              <i class="icon-total"></i>
            </div>
            <div class="overview-content">
              <div class="overview-value">{{ taskStats.total }}</div>
              <div class="overview-label">总任务数</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="overview-icon bg-green">
              <i class="icon-completed"></i>
            </div>
            <div class="overview-content">
              <div class="overview-value">{{ taskStats.completed }}</div>
              <div class="overview-label">已完成</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="overview-icon bg-orange">
              <i class="icon-progress"></i>
            </div>
            <div class="overview-content">
              <div class="overview-value">{{ taskStats.inProgress }}</div>
              <div class="overview-label">进行中</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="overview-icon bg-red">
              <i class="icon-pending"></i>
            </div>
            <div class="overview-content">
              <div class="overview-value">{{ taskStats.pending }}</div>
              <div class="overview-label">待响应</div>
            </div>
          </div>
        </div>

        <!-- 选项卡 -->
        <div class="tabs-container">
          <div class="tabs-header">
            <div 
              v-for="tab in tabs" 
              :key="tab.id" 
              class="tab" 
              :class="{ 'active': activeTab === tab.id }"
              @click="activeTab = tab.id"
            >
              <i :class="tab.icon"></i>
              {{ tab.name }}
            </div>
          </div>

          <!-- 任务列表选项卡内容 -->
          <div v-if="activeTab === 'taskList'" class="tab-content">
            <div class="action-bar">
              <div class="search-box">
                <input 
                  type="text" 
                  v-model="searchKeyword" 
                  placeholder="搜索任务标题或编号" 
                  class="search-input"
                  @input="filterTasks"
                />
                <i class="icon-search"></i>
              </div>
              <div class="filter-group">
                <select v-model="statusFilter" class="filter-select" @change="filterTasks">
                  <option value="">全部状态</option>
                  <option value="draft">草稿</option>
                  <option value="published">已发布</option>
                  <option value="in-progress">进行中</option>
                  <option value="completed">已完成</option>
                  <option value="cancelled">已取消</option>
                </select>
                <select v-model="departmentFilter" class="filter-select" @change="filterTasks">
                  <option value="">全部部门</option>
                  <option value="urban">城市管理</option>
                  <option value="environment">环境保护</option>
                  <option value="market">市场监管</option>
                  <option value="transportation">交通运输</option>
                  <option value="agriculture">农业农村</option>
                </select>
                <div class="date-filter">
                  <input 
                    type="date" 
                    v-model="dateFilter" 
                    class="filter-date"
                    @change="filterTasks"
                  />
                </div>
              </div>
              <button class="btn-primary" @click="showCreateTaskModal">
                <i class="icon-plus"></i> 新建任务
              </button>
            </div>

            <div class="task-list">
              <div 
                v-for="task in filteredTasks" 
                :key="task.id" 
                class="task-card"
                :class="{ 'highlight-card': task.isNew }"
                @click="viewTaskDetails(task.id)"
              >
                <div class="task-header">
                  <div class="task-title">{{ task.title }}</div>
                  <div class="task-status" :class="'status-' + task.status">
                    {{ getStatusLabel(task.status) }}
                  </div>
                </div>
                <div class="task-info">
                  <div class="task-id">任务编号：{{ task.taskNumber }}</div>
                  <div class="task-date">执法日期：{{ formatDate(task.enforcementDate) }}</div>
                </div>
                <div class="task-description">{{ truncateText(task.description, 100) }}</div>
                <div class="task-footer">
                  <div class="task-departments">
                    <span class="department-label">参与部门：</span>
                    <div class="department-tags">
                      <span 
                        v-for="(dept, index) in task.departments" 
                        :key="index" 
                        class="department-tag"
                      >
                        {{ getDepartmentLabel(dept) }}
                      </span>
                    </div>
                  </div>
                  <div class="task-meta">
                    <span class="task-creator">{{ task.creator }}</span>
                    <span class="task-time">{{ formatDateTime(task.createdAt) }}</span>
                  </div>
                </div>
                <div class="task-actions">
                  <button class="btn-icon" @click.stop="viewTaskDetails(task.id)" title="查看详情">
                    <i class="icon-eye"></i>
                  </button>
                  <button 
                    v-if="task.status === 'draft'" 
                    class="btn-icon" 
                    @click.stop="editTask(task.id)" 
                    title="编辑"
                  >
                    <i class="icon-edit"></i>
                  </button>
                  <button 
                    v-if="task.status === 'draft'" 
                    class="btn-icon" 
                    @click.stop="publishTask(task.id)" 
                    title="发布"
                  >
                    <i class="icon-publish"></i>
                  </button>
                  <button 
                    v-if="['published', 'in-progress'].includes(task.status)" 
                    class="btn-icon" 
                    @click.stop="coordinateTask(task.id)" 
                    title="调度"
                  >
                    <i class="icon-coordinate"></i>
                  </button>
                  <button 
                    v-if="task.status !== 'completed' && task.status !== 'cancelled'" 
                    class="btn-icon" 
                    @click.stop="cancelTask(task.id)" 
                    title="取消"
                  >
                    <i class="icon-cancel"></i>
                  </button>
                </div>
              </div>
              <div v-if="filteredTasks.length === 0" class="no-data">
                <p>没有找到符合条件的任务</p>
              </div>
            </div>

            <!-- 分页 -->
            <div class="pagination">
              <div class="page-info">
                共 {{ filteredTasks.length }} 条记录
              </div>
              <div class="page-controls">
                <button class="page-btn prev" :disabled="currentPage === 1" @click="goToPage(currentPage - 1)">
                  <i class="icon-chevron-left"></i>
                </button>
                <button 
                  v-for="page in displayedPages" 
                  :key="page" 
                  class="page-btn" 
                  :class="{ active: currentPage === page }"
                  @click="goToPage(page)"
                >
                  {{ page }}
                </button>
                <button class="page-btn next" :disabled="currentPage === totalPages" @click="goToPage(currentPage + 1)">
                  <i class="icon-chevron-right"></i>
                </button>
              </div>
            </div>
          </div>

          <!-- 任务日历选项卡内容 -->
          <div v-if="activeTab === 'calendar'" class="tab-content">
            <div class="calendar-header">
              <button class="btn-nav" @click="navigateMonth(-1)">
                <i class="icon-chevron-left"></i>
              </button>
              <h3 class="calendar-title">{{ currentMonthYear }}</h3>
              <button class="btn-nav" @click="navigateMonth(1)">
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
                    'other-month': !day.isCurrentMonth,
                    'today': day.isToday,
                    'has-tasks': day.tasks.length > 0
                  }"
                >
                  <div class="day-number">{{ day.dayNumber }}</div>
                  <div class="day-tasks">
                    <div 
                      v-for="(task, index) in day.tasks.slice(0, 2)" 
                      :key="index"
                      class="day-task"
                      :class="'task-' + task.status"
                      @click="viewTaskDetails(task.id)"
                    >
                      {{ truncateText(task.title, 15) }}
                    </div>
                    <div v-if="day.tasks.length > 2" class="more-tasks" @click="showDayTasks(day)">
                      +{{ day.tasks.length - 2 }} 更多
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- 部门响应选项卡内容 -->
          <div v-if="activeTab === 'responses'" class="tab-content">
            <div class="response-filters">
              <div class="filter-group">
                <select v-model="responseTaskFilter" class="filter-select" @change="filterResponses">
                  <option value="">全部任务</option>
                  <option v-for="task in publishedTasks" :key="task.id" :value="task.id">
                    {{ task.title }}
                  </option>
                </select>
                <select v-model="responseDeptFilter" class="filter-select" @change="filterResponses">
                  <option value="">全部部门</option>
                  <option value="urban">城市管理</option>
                  <option value="environment">环境保护</option>
                  <option value="market">市场监管</option>
                  <option value="transportation">交通运输</option>
                  <option value="agriculture">农业农村</option>
                </select>
                <select v-model="responseStatusFilter" class="filter-select" @change="filterResponses">
                  <option value="">全部状态</option>
                  <option value="pending">未响应</option>
                  <option value="accepted">已接受</option>
                  <option value="rejected">已拒绝</option>
                  <option value="completed">已完成</option>
                </select>
              </div>
            </div>

            <div class="response-list">
              <table class="response-table">
                <thead>
                  <tr>
                    <th>任务</th>
                    <th>部门</th>
                    <th>响应状态</th>
                    <th>响应时间</th>
                    <th>人员安排</th>
                    <th>备注</th>
                    <th>操作</th>
                  </tr>
                </thead>
                <tbody>
                  <tr v-for="response in filteredResponses" :key="response.id">
                    <td>{{ getTaskTitle(response.taskId) }}</td>
                    <td>{{ getDepartmentLabel(response.department) }}</td>
                    <td>
                      <span class="response-status" :class="'response-' + response.status">
                        {{ getResponseStatusLabel(response.status) }}
                      </span>
                    </td>
                    <td>{{ response.responseTime ? formatDateTime(response.responseTime) : '未响应' }}</td>
                    <td>{{ response.assignedPersonnel ? response.assignedPersonnel.join(', ') : '未分配' }}</td>
                    <td>{{ truncateText(response.notes || '无', 30) }}</td>
                    <td>
                      <button class="btn-icon" @click="viewResponseDetails(response.id)" title="查看详情">
                        <i class="icon-eye"></i>
                      </button>
                      <button 
                        v-if="response.status === 'accepted'" 
                        class="btn-icon" 
                        @click="sendMessage(response.id)" 
                        title="发送消息"
                      >
                        <i class="icon-message"></i>
                      </button>
                    </td>
                  </tr>
                  <tr v-if="filteredResponses.length === 0">
                    <td colspan="7" class="no-data">
                      <p>没有找到符合条件的部门响应</p>
                    </td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>
        </div>
      </div>
    </main>

    <!-- 新建任务模态框 -->
    <div class="modal-overlay" v-if="showCreateModal" @click="closeCreateModal">
      <div class="modal-container modal-large" @click.stop>
        <div class="modal-header">
          <h3>新建联合执法任务</h3>
          <button class="close-btn" @click="closeCreateModal">×</button>
        </div>
        <div class="modal-body">
          <form class="task-form" @submit.prevent="createTask">
            <div class="form-group">
              <label>任务标题 <span class="required">*</span></label>
              <input 
                type="text" 
                v-model="newTask.title" 
                class="form-control" 
                placeholder="请输入任务标题" 
                required
              />
            </div>
            
            <div class="form-row">
              <div class="form-group">
                <label>执法日期 <span class="required">*</span></label>
                <input 
                  type="date" 
                  v-model="newTask.enforcementDate" 
                  class="form-control" 
                  required
                />
              </div>
              <div class="form-group">
                <label>执法时间 <span class="required">*</span></label>
                <input 
                  type="time" 
                  v-model="newTask.enforcementTime" 
                  class="form-control" 
                  required
                />
              </div>
            </div>
            
            <div class="form-group">
              <label>执法地点 <span class="required">*</span></label>
              <input 
                type="text" 
                v-model="newTask.location" 
                class="form-control" 
                placeholder="请输入执法地点" 
                required
              />
            </div>
            
            <div class="form-group">
              <label>任务描述 <span class="required">*</span></label>
              <textarea 
                v-model="newTask.description" 
                class="form-control" 
                placeholder="请详细描述任务内容、目标和要求" 
                rows="4" 
                required
              ></textarea>
            </div>
            
            <div class="form-group">
              <label>参与部门 <span class="required">*</span></label>
              <div class="checkbox-group">
                <div 
                  v-for="dept in availableDepartments" 
                  :key="dept.value" 
                  class="checkbox-item"
                >
                  <input 
                    type="checkbox" 
                    :id="'dept-' + dept.value" 
                    :value="dept.value" 
                    v-model="newTask.departments"
                  />
                  <label :for="'dept-' + dept.value">{{ dept.label }}</label>
                </div>
              </div>
              <div class="form-error" v-if="formErrors.departments">
                {{ formErrors.departments }}
              </div>
            </div>
            
            <div class="form-group">
              <label>法律依据</label>
              <textarea 
                v-model="newTask.legalBasis" 
                class="form-control" 
                placeholder="请输入相关法律法规依据" 
                rows="2"
              ></textarea>
            </div>
            
            <div class="form-group">
              <label>所需装备</label>
              <textarea 
                v-model="newTask.requiredEquipment" 
                class="form-control" 
                placeholder="请列出执法所需装备" 
                rows="2"
              ></textarea>
            </div>
            
            <div class="form-group">
              <label>注意事项</label>
              <textarea 
                v-model="newTask.notes" 
                class="form-control" 
                placeholder="请输入执法过程中的注意事项" 
                rows="2"
              ></textarea>
            </div>
            
            <div class="form-group">
              <label>附件</label>
              <div class="file-upload">
                <input type="file" id="task-attachments" multiple class="file-input" />
                <label for="task-attachments" class="file-label">
                  <i class="icon-upload"></i> 选择文件
                </label>
                <span class="file-info">支持上传PDF、Word、Excel、JPG等格式文件</span>
              </div>
            </div>
          </form>
        </div>
        <div class="modal-footer">
          <button class="btn-secondary" @click="saveAsDraft">保存为草稿</button>
          <button class="btn-primary" @click="createAndPublish" :disabled="!canCreateTask">创建并发布</button>
          <button class="cancel-btn" @click="closeCreateModal">取消</button>
        </div>
      </div>
    </div>

    <!-- 任务详情模态框 -->
    <div class="modal-overlay" v-if="showTaskDetailsModal" @click="closeTaskDetailsModal">
      <div class="modal-container modal-large" @click.stop>
        <div class="modal-header">
          <h3>任务详情</h3>
          <button class="close-btn" @click="closeTaskDetailsModal">×</button>
        </div>
        <div class="modal-body">
          <div class="task-details" v-if="currentTask">
            <div class="detail-header">
              <div class="detail-title">{{ currentTask.title }}</div>
              <div class="detail-status" :class="'status-' + currentTask.status">
                {{ getStatusLabel(currentTask.status) }}
              </div>
            </div>
            
            <div class="detail-section">
              <h4 class="detail-section-title">基本信息</h4>
              <div class="detail-grid">
                <div class="detail-item">
                  <div class="detail-label">任务编号</div>
                  <div class="detail-value">{{ currentTask.taskNumber }}</div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">执法日期</div>
                  <div class="detail-value">{{ formatDate(currentTask.enforcementDate) }}</div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">执法时间</div>
                  <div class="detail-value">{{ currentTask.enforcementTime }}</div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">执法地点</div>
                  <div class="detail-value">{{ currentTask.location }}</div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">创建人</div>
                  <div class="detail-value">{{ currentTask.creator }}</div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">创建时间</div>
                  <div class="detail-value">{{ formatDateTime(currentTask.createdAt) }}</div>
                </div>
              </div>
            </div>
            
            <div class="detail-section">
              <h4 class="detail-section-title">任务描述</h4>
              <div class="detail-content">{{ currentTask.description }}</div>
            </div>
            
            <div class="detail-section">
              <h4 class="detail-section-title">参与部门</h4>
              <div class="department-list">
                <div 
                  v-for="(dept, index) in currentTask.departments" 
                  :key="index" 
                  class="department-item"
                >
                  <div class="department-name">{{ getDepartmentLabel(dept) }}</div>
                  <div class="department-status" :class="'response-' + getDepartmentResponse(dept).status">
                    {{ getResponseStatusLabel(getDepartmentResponse(dept).status) }}
                  </div>
                </div>
              </div>
            </div>
            
            <div class="detail-section" v-if="currentTask.legalBasis">
              <h4 class="detail-section-title">法律依据</h4>
              <div class="detail-content">{{ currentTask.legalBasis }}</div>
            </div>
            
            <div class="detail-section" v-if="currentTask.requiredEquipment">
              <h4 class="detail-section-title">所需装备</h4>
              <div class="detail-content">{{ currentTask.requiredEquipment }}</div>
            </div>
            
            <div class="detail-section" v-if="currentTask.notes">
              <h4 class="detail-section-title">注意事项</h4>
              <div class="detail-content">{{ currentTask.notes }}</div>
            </div>
            
            <div class="detail-section" v-if="currentTask.attachments && currentTask.attachments.length > 0">
              <h4 class="detail-section-title">附件</h4>
              <div class="attachment-list">
                <div 
                  v-for="(attachment, index) in currentTask.attachments" 
                  :key="index"
                  class="attachment-item"
                >
                  <div class="attachment-icon" :class="getAttachmentIconClass(attachment.type)"></div>
                  <div class="attachment-info">
                    <div class="attachment-name">{{ attachment.name }}</div>
                    <div class="attachment-meta">{{ attachment.size }} | {{ attachment.uploadDate }}</div>
                  </div>
                  <button class="attachment-download" @click="downloadAttachment(attachment)">
                    <i class="icon-download"></i>
                  </button>
                </div>
              </div>
            </div>
            
            <div class="detail-section">
              <h4 class="detail-section-title">任务进展</h4>
              <div class="timeline">
                <div 
                  v-for="(event, index) in currentTask.timeline" 
                  :key="index"
                  class="timeline-item"
                >
                  <div class="timeline-point"></div>
                  <div class="timeline-content">
                    <div class="timeline-date">{{ formatDateTime(event.time) }}</div>
                    <div class="timeline-title">{{ event.title }}</div>
                    <div class="timeline-description">{{ event.description }}</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <div class="modal-footer">
          <button 
            v-if="currentTask && currentTask.status === 'draft'" 
            class="btn-primary" 
            @click="publishTask(currentTask.id)"
          >
            <i class="icon-publish"></i> 发布任务
          </button>
          <button 
            v-if="currentTask && ['published', 'in-progress'].includes(currentTask.status)" 
            class="btn-secondary" 
            @click="coordinateTask(currentTask.id)"
          >
            <i class="icon-coordinate"></i> 任务调度
          </button>
          <button 
            v-if="currentTask && currentTask.status === 'in-progress'" 
            class="btn-secondary" 
            @click="completeTask(currentTask.id)"
          >
            <i class="icon-complete"></i> 标记完成
          </button>
          <button class="cancel-btn" @click="closeTaskDetailsModal">关闭</button>
        </div>
      </div>
    </div>

    <!-- 日历日期任务列表模态框 -->
    <div class="modal-overlay" v-if="showDayTasksModal" @click="closeDayTasksModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3>{{ selectedDay ? formatDate(selectedDay.date) : '' }} 任务列表</h3>
          <button class="close-btn" @click="closeDayTasksModal">×</button>
        </div>
        <div class="modal-body">
          <div class="day-tasks-list" v-if="selectedDay">
            <div 
              v-for="task in selectedDay.tasks" 
              :key="task.id"
              class="day-task-item"
              @click="viewTaskDetails(task.id); closeDayTasksModal();"
            >
              <div class="day-task-status" :class="'task-' + task.status"></div>
              <div class="day-task-content">
                <div class="day-task-title">{{ task.title }}</div>
                <div class="day-task-info">
                  <span class="day-task-time">{{ task.enforcementTime }}</span>
                  <span class="day-task-location">{{ task.location }}</span>
                </div>
              </div>
            </div>
            <div v-if="selectedDay.tasks.length === 0" class="no-data">
              <p>当天没有任务</p>
            </div>
          </div>
        </div>
        <div class="modal-footer">
          <button class="cancel-btn" @click="closeDayTasksModal">关闭</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue';

// 任务统计数据
const taskStats = reactive({
  total: 12,
  completed: 5,
  inProgress: 4,
  pending: 3
});

// 选项卡配置
const tabs = [
  { id: 'taskList', name: '任务列表', icon: 'icon-list' },
  { id: 'calendar', name: '任务日历', icon: 'icon-calendar' },
  { id: 'responses', name: '部门响应', icon: 'icon-response' }
];
const activeTab = ref('taskList');

// 任务数据
const tasks = ref([
  {
    id: 1,
    taskNumber: 'LZ-2025-0012',
    title: '夜市摊贩联合整治行动',
    description: '针对下曲镇文化广场周边夜市摊贩占道经营、油烟扰民、噪音污染等问题，开展联合执法整治行动。重点检查无证经营、食品安全、环境卫生、噪音管控等方面问题，规范夜市经营秩序，改善周边环境。',
    enforcementDate: '2025-05-20',
    enforcementTime: '19:00',
    location: '下曲镇文化广场周边',
    departments: ['urban', 'market', 'environment'],
    status: 'published',
    creator: '张经理',
    createdAt: '2025-05-14T10:30:00',
    updatedAt: '2025-05-14T14:15:00',
    legalBasis: '《城市市容和环境卫生管理条例》、《食品安全法》、《环境噪声污染防治法》',
    requiredEquipment: '执法记录仪、噪音检测仪、照相机',
    notes: '执法过程中注意与摊主沟通，做好宣传教育工作，避免冲突。',
    attachments: [
      {
        name: '夜市摊贩整治方案.docx',
        type: 'doc',
        size: '1.2MB',
        uploadDate: '2025-05-14'
      },
      {
        name: '区域分布图.jpg',
        type: 'image',
        size: '3.5MB',
        uploadDate: '2025-05-14'
      }
    ],
    timeline: [
      {
        time: '2025-05-14T10:30:00',
        title: '任务创建',
        description: '张经理创建了任务'
      },
      {
        time: '2025-05-14T14:15:00',
        title: '任务发布',
        description: '任务已发布至相关部门'
      }
    ]
  },
  {
    id: 2,
    taskNumber: 'LZ-2025-0011',
    title: '工业园区环保专项检查',
    description: '对下曲镇工业园区内企业进行环保专项联合检查，重点检查污水处理、废气排放、固废处理等环节，确保企业环保设施正常运行，污染物达标排放。',
    enforcementDate: '2025-05-18',
    enforcementTime: '09:30',
    location: '下曲镇工业园区',
    departments: ['environment', 'urban'],
    status: 'in-progress',
    creator: '李主任',
    createdAt: '2025-05-12T09:15:00',
    updatedAt: '2025-05-15T11:20:00',
    legalBasis: '《环境保护法》、《水污染防治法》、《大气污染防治法》、《固体废物污染环境防治法》',
    requiredEquipment: '执法记录仪、水质检测设备、气体检测仪、照相机',
    notes: '检查前提前通知企业准备相关资料，检查过程中注意安全。',
    attachments: [
      {
        name: '工业园区企业名单.xlsx',
        type: 'xls',
        size: '0.8MB',
        uploadDate: '2025-05-12'
      }
    ],
    timeline: [
      {
        time: '2025-05-12T09:15:00',
        title: '任务创建',
        description: '李主任创建了任务'
      },
      {
        time: '2025-05-12T15:30:00',
        title: '任务发布',
        description: '任务已发布至相关部门'
      },
      {
        time: '2025-05-15T11:20:00',
        title: '任务开始',
        description: '环保部门和城管部门已开始执行任务'
      }
    ]
  },
  {
    id: 3,
    taskNumber: 'LZ-2025-0010',
    title: '农贸市场食品安全检查',
    description: '对下曲镇各农贸市场开展食品安全联合检查，重点检查肉类、水产品、蔬菜水果等食品安全状况，查处销售过期、变质、伪劣食品等违法行为。',
    enforcementDate: '2025-05-15',
    enforcementTime: '08:00',
    location: '下曲镇中心农贸市场、东区农贸市场',
    departments: ['market', 'agriculture'],
    status: 'completed',
    creator: '王科长',
    createdAt: '2025-05-10T14:20:00',
    updatedAt: '2025-05-15T16:45:00',
    legalBasis: '《食品安全法》、《农产品质量安全法》',
    requiredEquipment: '执法记录仪、快速检测设备、照相机',
    notes: '检查时注意保留证据，对违法行为及时取证。',
    attachments: [
      {
        name: '农贸市场检查表.docx',
        type: 'doc',
        size: '0.9MB',
        uploadDate: '2025-05-10'
      }
    ],
    timeline: [
      {
        time: '2025-05-10T14:20:00',
        title: '任务创建',
        description: '王科长创建了任务'
      },
      {
        time: '2025-05-10T16:00:00',
        title: '任务发布',
        description: '任务已发布至相关部门'
      },
      {
        time: '2025-05-15T08:15:00',
        title: '任务开始',
        description: '市场监管部门和农业农村部门已开始执行任务'
      },
      {
        time: '2025-05-15T16:45:00',
        title: '任务完成',
        description: '检查工作已完成，共检查摊位85个，发现问题12起，当场整改10起'
      }
    ]
  },
  {
    id: 4,
    taskNumber: 'LZ-2025-0009',
    title: '校园周边环境整治',
    description: '针对下曲镇各学校周边环境开展联合整治，重点整治无证摊贩、交通秩序混乱、噪音扰民等问题，为学生创造良好的学习环境。',
    enforcementDate: '2025-05-25',
    enforcementTime: '14:00',
    location: '下曲镇中心小学、下曲中学周边',
    departments: ['urban', 'market', 'transportation'],
    status: 'draft',
    creator: '张经理',
    createdAt: '2025-05-14T16:10:00',
    updatedAt: '2025-05-14T16:10:00',
    legalBasis: '《城市市容和环境卫生管理条例》、《道路交通安全法》',
    requiredEquipment: '执法记录仪、照相机',
    notes: '整治过程中注意避开学生上下学高峰期，避免造成交通拥堵。',
    attachments: [],
    timeline: [
      {
        time: '2025-05-14T16:10:00',
        title: '任务创建',
        description: '张经理创建了任务草稿'
      }
    ]
  },
  {
    id: 5,
    taskNumber: 'LZ-2025-0008',
    title: '河道水环境保护专项行动',
    description: '对下曲镇境内主要河流开展水环境保护专项行动，重点检查河道周边企业排污情况、农业面源污染、生活垃圾倾倒等问题，保护水环境。',
    enforcementDate: '2025-05-22',
    enforcementTime: '09:00',
    location: '下曲镇东河、西河流域',
    departments: ['environment', 'agriculture', 'urban'],
    status: 'published',
    creator: '李主任',
    createdAt: '2025-05-13T10:45:00',
    updatedAt: '2025-05-13T15:30:00',
    legalBasis: '《水污染防治法》、《环境保护法》',
    requiredEquipment: '执法记录仪、水质检测设备、无人机、照相机',
    notes: '检查时注意安全，河道边检查需穿戴救生设备。',
    attachments: [
      {
        name: '河道检查路线图.pdf',
        type: 'pdf',
        size: '2.3MB',
        uploadDate: '2025-05-13'
      }
    ],
    timeline: [
      {
        time: '2025-05-13T10:45:00',
        title: '任务创建',
        description: '李主任创建了任务'
      },
      {
        time: '2025-05-13T15:30:00',
        title: '任务发布',
        description: '任务已发布至相关部门'
      }
    ]
  }
]);

// 部门响应数据
const departmentResponses = ref([
  {
    id: 1,
    taskId: 1,
    department: 'urban',
    status: 'accepted',
    responseTime: '2025-05-14T15:20:00',
    assignedPersonnel: ['王强', '刘伟', '张明'],
    notes: '已安排3名执法人员参与，将携带执法记录仪和照相机。'
  },
  {
    id: 2,
    taskId: 1,
    department: 'market',
    status: 'accepted',
    responseTime: '2025-05-14T16:05:00',
    assignedPersonnel: ['赵敏', '李华'],
    notes: '已安排2名执法人员参与，将重点检查食品安全问题。'
  },
  {
    id: 3,
    taskId: 1,
    department: 'environment',
    status: 'pending',
    responseTime: null,
    assignedPersonnel: [],
    notes: ''
  },
  {
    id: 4,
    taskId: 2,
    department: 'environment',
    status: 'accepted',
    responseTime: '2025-05-12T16:30:00',
    assignedPersonnel: ['李华', '陈静', '杨光'],
    notes: '已安排3名执法人员参与，将携带水质和气体检测设备。'
  },
  {
    id: 5,
    taskId: 2,
    department: 'urban',
    status: 'accepted',
    responseTime: '2025-05-13T09:15:00',
    assignedPersonnel: ['王强', '刘伟'],
    notes: '已安排2名执法人员参与。'
  },
  {
    id: 6,
    taskId: 3,
    department: 'market',
    status: 'completed',
    responseTime: '2025-05-10T16:45:00',
    assignedPersonnel: ['赵敏', '周红'],
    notes: '检查完成，发现8起问题，已当场处理。'
  },
  {
    id: 7,
    taskId: 3,
    department: 'agriculture',
    status: 'completed',
    responseTime: '2025-05-11T09:20:00',
    assignedPersonnel: ['杨光'],
    notes: '检查完成，发现4起问题，已当场处理。'
  },
  {
    id: 8,
    taskId: 5,
    department: 'environment',
    status: 'accepted',
    responseTime: '2025-05-13T16:40:00',
    assignedPersonnel: ['李华', '陈静'],
    notes: '已安排2名执法人员参与，将携带水质检测设备。'
  },
  {
    id: 9,
    taskId: 5,
    department: 'agriculture',
    status: 'rejected',
    responseTime: '2025-05-14T09:10:00',
    assignedPersonnel: [],
    notes: '当日有其他紧急任务，无法参与。'
  },
  {
    id: 10,
    taskId: 5,
    department: 'urban',
    status: 'pending',
    responseTime: null,
    assignedPersonnel: [],
    notes: ''
  }
]);

// 搜索和筛选
const searchKeyword = ref('');
const statusFilter = ref('');
const departmentFilter = ref('');
const dateFilter = ref('');

// 部门响应筛选
const responseTaskFilter = ref('');
const responseDeptFilter = ref('');
const responseStatusFilter = ref('');

// 分页
const currentPage = ref(1);
const pageSize = ref(10);

// 模态框状态
const showCreateModal = ref(false);
const showTaskDetailsModal = ref(false);
const showDayTasksModal = ref(false);
const currentTask = ref(null);
const selectedDay = ref(null);

// 新任务表单
const newTask = reactive({
  title: '',
  description: '',
  enforcementDate: '',
  enforcementTime: '',
  location: '',
  departments: [],
  legalBasis: '',
  requiredEquipment: '',
  notes: ''
});

// 表单错误
const formErrors = reactive({
  departments: ''
});

// 可用部门
const availableDepartments = [
  { value: 'urban', label: '城市管理' },
  { value: 'environment', label: '环境保护' },
  { value: 'market', label: '市场监管' },
  { value: 'transportation', label: '交通运输' },
  { value: 'agriculture', label: '农业农村' }
];

// 日历数据
const currentDate = ref(new Date());
const weekdays = ['日', '一', '二', '三', '四', '五', '六'];

// ==================== 计算属性 ====================
// 任务列表计算属性
const filteredTasks = computed(() => {
  let result = [...tasks.value];
  
  // 应用搜索
  if (searchKeyword.value) {
    const keyword = searchKeyword.value.toLowerCase();
    result = result.filter(task => 
      task.title.toLowerCase().includes(keyword) ||
      task.taskNumber.toLowerCase().includes(keyword)
    );
  }
  
  // 应用状态筛选
  if (statusFilter.value) {
    result = result.filter(task => task.status === statusFilter.value);
  }
  
  // 应用部门筛选
  if (departmentFilter.value) {
    result = result.filter(task => task.departments.includes(departmentFilter.value));
  }
  
  // 应用日期筛选
  if (dateFilter.value) {
    result = result.filter(task => task.enforcementDate === dateFilter.value);
  }
  
  return result;
});

// const paginatedTasks = computed(() => {
//   const startIndex = (currentPage.value - 1) * pageSize.value;
//   const endIndex = startIndex + pageSize.value;
//   return filteredTasks.value.slice(startIndex, endIndex);
// });

const totalPages = computed(() => {
  return Math.ceil(filteredTasks.value.length / pageSize.value);
});

const displayedPages = computed(() => {
  const pages = [];
  
  // 显示当前页附近的页码
  let startPage = Math.max(1, currentPage.value - 1);
  let endPage = Math.min(totalPages.value, currentPage.value + 1);
  
  // 确保显示至少3个页码（如果有足够的页）
  if (endPage - startPage + 1 < 3) {
    if (startPage === 1) {
      endPage = Math.min(3, totalPages.value);
    } else if (endPage === totalPages.value) {
      startPage = Math.max(1, totalPages.value - 2);
    }
  }
  
  for (let i = startPage; i <= endPage; i++) {
    pages.push(i);
  }
  
  return pages;
});

// 部门响应计算属性
const filteredResponses = computed(() => {
  let result = [...departmentResponses.value];
  
  // 应用任务筛选
  if (responseTaskFilter.value) {
    result = result.filter(response => response.taskId === parseInt(responseTaskFilter.value));
  }
  
  // 应用部门筛选
  if (responseDeptFilter.value) {
    result = result.filter(response => response.department === responseDeptFilter.value);
  }
  
  // 应用状态筛选
  if (responseStatusFilter.value) {
    result = result.filter(response => response.status === responseStatusFilter.value);
  }
  
  return result;
});

// 已发布的任务（用于响应筛选）
const publishedTasks = computed(() => {
  return tasks.value.filter(task => 
    task.status === 'published' || task.status === 'in-progress'
  );
});

// 日历计算属性
const currentMonthYear = computed(() => {
  const year = currentDate.value.getFullYear();
  const month = currentDate.value.getMonth();
  const monthNames = ['一月', '二月', '三月', '四月', '五月', '六月', '七月', '八月', '九月', '十月', '十一月', '十二月'];
  return `${year}年 ${monthNames[month]}`;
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
  
  // 上个月最后几天
  const prevMonthLastDay = new Date(year, month, 0).getDate();
  
  const days = [];
  const today = new Date();
  const todayDate = today.getFullYear() + '-' + 
                   String(today.getMonth() + 1).padStart(2, '0') + '-' + 
                   String(today.getDate()).padStart(2, '0');
  
  // 添加上个月的日期
  for (let i = firstDayOfWeek - 1; i >= 0; i--) {
    const day = prevMonthLastDay - i;
    const date = new Date(year, month - 1, day);
    const dateString = formatDate(date);
    
    days.push({
      date: dateString,
      dayNumber: day,
      isCurrentMonth: false,
      isToday: dateString === todayDate,
      tasks: getTasksForDate(dateString)
    });
  }
  
  // 添加当月的日期
  for (let i = 1; i <= daysInMonth; i++) {
    const date = new Date(year, month, i);
    const dateString = formatDate(date);
    
    days.push({
      date: dateString,
      dayNumber: i,
      isCurrentMonth: true,
      isToday: dateString === todayDate,
      tasks: getTasksForDate(dateString)
    });
  }
  
  // 添加下个月的日期
  const remainingDays = 42 - days.length; // 6行7列 = 42
  for (let i = 1; i <= remainingDays; i++) {
    const date = new Date(year, month + 1, i);
    const dateString = formatDate(date);
    
    days.push({
      date: dateString,
      dayNumber: i,
      isCurrentMonth: false,
      isToday: dateString === todayDate,
      tasks: getTasksForDate(dateString)
    });
  }
  
  return days;
});

// 表单验证
const canCreateTask = computed(() => {
  // 重置错误
  
  // 检查必填字段
  if (!newTask.title || !newTask.description || !newTask.enforcementDate || 
      !newTask.enforcementTime || !newTask.location) {
    return false;
  }
  
  // 检查部门选择
  if (newTask.departments.length === 0) {
    return false;
  }
  
  return true;
});

// ==================== 方法 ====================
// 通用方法
const formatDate = (dateString) => {
  if (!dateString) return '';
  
  let date;
  if (dateString instanceof Date) {
    date = dateString;
  } else {
    date = new Date(dateString);
  }
  
  return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')}`;
};

const formatDateTime = (dateTimeString) => {
  if (!dateTimeString) return '';
  const date = new Date(dateTimeString);
  return `${formatDate(date)} ${String(date.getHours()).padStart(2, '0')}:${String(date.getMinutes()).padStart(2, '0')}`;
};

const truncateText = (text, maxLength) => {
  if (!text) return '';
  return text.length > maxLength ? text.substring(0, maxLength) + '...' : text;
};

const getDepartmentLabel = (departmentCode) => {
  const department = availableDepartments.find(dept => dept.value === departmentCode);
  return department ? department.label : departmentCode;
};

const getStatusLabel = (status) => {
  const statuses = {
    'draft': '草稿',
    'published': '已发布',
    'in-progress': '进行中',
    'completed': '已完成',
    'cancelled': '已取消'
  };
  return statuses[status] || status;
};

const getResponseStatusLabel = (status) => {
  const statuses = {
    'pending': '未响应',
    'accepted': '已接受',
    'rejected': '已拒绝',
    'completed': '已完成'
  };
  return statuses[status] || status;
};

const getAttachmentIconClass = (type) => {
  const iconClasses = {
    'pdf': 'icon-pdf',
    'doc': 'icon-doc',
    'xls': 'icon-xls',
    'image': 'icon-image',
    'zip': 'icon-zip'
  };
  return iconClasses[type] || 'icon-file';
};

// 任务列表方法
const filterTasks = () => {
  currentPage.value = 1; // 重置到第一页
};

const goToPage = (page) => {
  currentPage.value = page;
};

const viewTaskDetails = (taskId) => {
  const task = tasks.value.find(t => t.id === taskId);
  if (task) {
    currentTask.value = { ...task };
    showTaskDetailsModal.value = true;
  }
};

const closeTaskDetailsModal = () => {
  showTaskDetailsModal.value = false;
  currentTask.value = null;
};

const showCreateTaskModal = () => {
  // 重置表单
  Object.keys(newTask).forEach(key => {
    if (Array.isArray(newTask[key])) {
      newTask[key] = [];
    } else {
      newTask[key] = '';
    }
  });
  
  // 设置默认日期为今天
  const today = new Date();
  newTask.enforcementDate = formatDate(today);
  
  showCreateModal.value = true;
};

const closeCreateModal = () => {
  showCreateModal.value = false;
};

const saveAsDraft = () => {
  if (!newTask.title) {
    alert('请至少填写任务标题');
    return;
  }
  
  createTaskRecord('draft');
  closeCreateModal();
};

const createAndPublish = () => {
  if (!canCreateTask.value) {
    alert('请填写所有必填字段');
    return;
  }
  
  createTaskRecord('published');
  closeCreateModal();
};

const createTaskRecord = (status) => {
  // 生成任务编号
  const now = new Date();
  const taskNumber = `LZ-${now.getFullYear()}-${String(tasks.value.length + 1).padStart(4, '0')}`;
  
  // 创建新任务记录
  const newTaskRecord = {
    id: tasks.value.length + 1,
    taskNumber,
    title: newTask.title,
    description: newTask.description,
    enforcementDate: newTask.enforcementDate,
    enforcementTime: newTask.enforcementTime,
    location: newTask.location,
    departments: [...newTask.departments],
    status,
    creator: '张经理', // 实际应用中应该是当前登录用户
    createdAt: new Date().toISOString(),
    updatedAt: new Date().toISOString(),
    legalBasis: newTask.legalBasis,
    requiredEquipment: newTask.requiredEquipment,
    notes: newTask.notes,
    attachments: [], // 实际应用中应该处理上传的附件
    timeline: [
      {
        time: new Date().toISOString(),
        title: '任务创建',
        description: status === 'draft' ? '张经理创建了任务草稿' : '张经理创建了任务'
      }
    ],
    isNew: true // 用于高亮显示
  };
  
  // 如果是发布状态，添加发布记录
  if (status === 'published') {
    newTaskRecord.timeline.push({
      time: new Date().toISOString(),
      title: '任务发布',
      description: '任务已发布至相关部门'
    });
    
    // 创建部门响应记录
    newTask.departments.forEach(dept => {
      departmentResponses.value.push({
        id: departmentResponses.value.length + 1,
        taskId: newTaskRecord.id,
        department: dept,
        status: 'pending',
        responseTime: null,
        assignedPersonnel: [],
        notes: ''
      });
    });
    
    // 更新统计数据
    taskStats.total++;
    taskStats.pending++;
  } else {
    // 更新统计数据
    taskStats.total++;
  }
  
  // 添加到任务列表
  tasks.value.unshift(newTaskRecord);
  
  // 5秒后移除高亮
  setTimeout(() => {
    const index = tasks.value.findIndex(t => t.id === newTaskRecord.id);
    if (index !== -1) {
      tasks.value[index].isNew = false;
    }
  }, 5000);
};

const editTask = (taskId) => {
  alert(`编辑任务 ${taskId}`);
  // 实际应用中应该打开编辑模态框
};

const publishTask = (taskId) => {
  const task = tasks.value.find(t => t.id === taskId);
  if (task && task.status === 'draft') {
    // 更新任务状态
    task.status = 'published';
    task.updatedAt = new Date().toISOString();
    
    // 添加时间线记录
    task.timeline.push({
      time: new Date().toISOString(),
      title: '任务发布',
      description: '任务已发布至相关部门'
    });
    
    // 创建部门响应记录
    task.departments.forEach(dept => {
      departmentResponses.value.push({
        id: departmentResponses.value.length + 1,
        taskId: task.id,
        department: dept,
        status: 'pending',
        responseTime: null,
        assignedPersonnel: [],
        notes: ''
      });
    });
    
    // 更新统计数据
    taskStats.pending++;
    
    // 如果当前正在查看该任务，更新当前任务
    if (currentTask.value && currentTask.value.id === taskId) {
      currentTask.value = { ...task };
    }
    
    alert(`任务 ${task.taskNumber} 已成功发布`);
  }
};

const coordinateTask = (taskId) => {
  alert(`正在打开任务 ${taskId} 的调度界面`);
  // 实际应用中应该打开调度界面或导航到调度页面
};

const cancelTask = (taskId) => {
  if (confirm(`确定要取消任务 ${taskId} 吗？`)) {
    const task = tasks.value.find(t => t.id === taskId);
    if (task) {
      // 更新任务状态
      const oldStatus = task.status;
      task.status = 'cancelled';
      task.updatedAt = new Date().toISOString();
      
      // 添加时间线记录
      task.timeline.push({
        time: new Date().toISOString(),
        title: '任务取消',
        description: '任务已被取消'
      });
      
      // 更新统计数据
      if (oldStatus === 'published' || oldStatus === 'in-progress') {
        if (oldStatus === 'published') {
          taskStats.pending--;
        } else {
          taskStats.inProgress--;
        }
      }
      
      // 如果当前正在查看该任务，更新当前任务
      if (currentTask.value && currentTask.value.id === taskId) {
        currentTask.value = { ...task };
      }
      
      alert(`任务 ${task.taskNumber} 已取消`);
    }
  }
};

const completeTask = (taskId) => {
  const task = tasks.value.find(t => t.id === taskId);
  if (task && task.status === 'in-progress') {
    // 更新任务状态
    task.status = 'completed';
    task.updatedAt = new Date().toISOString();
    
    // 添加时间线记录
    task.timeline.push({
      time: new Date().toISOString(),
      title: '任务完成',
      description: '任务已标记为完成'
    });
    
    // 更新统计数据
    taskStats.inProgress--;
    taskStats.completed++;
    
    // 如果当前正在查看该任务，更新当前任务
    if (currentTask.value && currentTask.value.id === taskId) {
      currentTask.value = { ...task };
    }
    
    alert(`任务 ${task.taskNumber} 已标记为完成`);
  }
};

// 部门响应方法
const filterResponses = () => {
  // 应用筛选
};

const viewResponseDetails = (responseId) => {
  alert(`查看响应详情 ${responseId}`);
  // 实际应用中应该打开响应详情模态框
};

const sendMessage = (responseId) => {
  alert(`向响应 ${responseId} 发送消息`);
  // 实际应用中应该打开消息发送界面
};

const getTaskTitle = (taskId) => {
  const task = tasks.value.find(t => t.id === taskId);
  return task ? task.title : '';
};

const getDepartmentResponse = (department) => {
  if (!currentTask.value) return { status: 'pending' };
  
  const response = departmentResponses.value.find(r => 
    r.taskId === currentTask.value.id && r.department === department
  );
  
  return response || { status: 'pending' };
};

// 日历方法
const navigateMonth = (direction) => {
  const newDate = new Date(currentDate.value);
  newDate.setMonth(newDate.getMonth() + direction);
  currentDate.value = newDate;
};

const getTasksForDate = (dateString) => {
  return tasks.value.filter(task => task.enforcementDate === dateString);
};

const showDayTasks = (day) => {
  selectedDay.value = day;
  showDayTasksModal.value = true;
};

const closeDayTasksModal = () => {
  showDayTasksModal.value = false;
  selectedDay.value = null;
};

const downloadAttachment = (attachment) => {
  alert(`下载附件: ${attachment.name}`);
  // 实际应用中应该调用下载API
};

// 生命周期钩子
onMounted(() => {
  console.log('联合执法调度组件已挂载');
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
  display: flex;
  align-items: center;
}

.location-icon {
  display: inline-block;
  width: 20px;
  height: 20px;
  background-color: #0066cc;
  border-radius: 50%;
  position: relative;
  vertical-align: middle;
  margin-right: 5px;
}

.location-dot {
  display: block;
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  width: 8px;
  height: 8px;
  background-color: white;
  border-radius: 50%;
}

.location-text {
  color: #666;
  margin-right: 5px;
}

.breadcrumb-link {
  color: #0066cc;
  text-decoration: none;
}

.breadcrumb-link:hover {
  text-decoration: underline;
}

.separator {
  margin: 0 5px;
  color: #666;
}

.current-page {
  color: #333;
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

.icon-total::before {
  content: "📊";
}

.icon-completed::before {
  content: "✓";
}

.icon-progress::before {
  content: "🔄";
}

.icon-pending::before {
  content: "⏳";
}

.icon-list::before {
  content: "📋";
}

.icon-calendar::before {
  content: "📅";
}

.icon-response::before {
  content: "📢";
}

.icon-search::before {
  content: "🔍";
}

.icon-plus::before {
  content: "+";
  margin-right: 5px;
}

.icon-eye::before {
  content: "👁";
}

.icon-edit::before {
  content: "✏";
}

.icon-publish::before {
  content: "📤";
}

.icon-coordinate::before {
  content: "🔄";
}

.icon-cancel::before {
  content: "❌";
}

.icon-message::before {
  content: "💬";
}

.icon-complete::before {
  content: "✓";
  margin-right: 5px;
}

.icon-chevron-left::before {
  content: "<";
}

.icon-chevron-right::before {
  content: ">";
}

.icon-download::before {
  content: "⬇";
}

.icon-upload::before {
  content: "⬆";
  margin-right: 5px;
}

.icon-pdf::before {
  content: "PDF";
  font-size: 12px;
  background-color: #f56c6c;
  color: white;
  padding: 2px 4px;
  border-radius: 2px;
}

.icon-doc::before {
  content: "DOC";
  font-size: 12px;
  background-color: #409eff;
  color: white;
  padding: 2px 4px;
  border-radius: 2px;
}

.icon-xls::before {
  content: "XLS";
  font-size: 12px;
  background-color: #67c23a;
  color: white;
  padding: 2px 4px;
  border-radius: 2px;
}

.icon-image::before {
  content: "IMG";
  font-size: 12px;
  background-color: #67c23a;
  color: white;
  padding: 2px 4px;
  border-radius: 2px;
}

.icon-zip::before {
  content: "ZIP";
  font-size: 12px;
  background-color: #e6a23c;
  color: white;
  padding: 2px 4px;
  border-radius: 2px;
}

.icon-file::before {
  content: "FILE";
  font-size: 12px;
  background-color: #909399;
  color: white;
  padding: 2px 4px;
  border-radius: 2px;
}

/* 主要内容区域样式 */
.main-content {
  padding: 20px 0;
}

.page-title {
  font-size: 24px;
  color: #333;
  margin: 20px 0;
  text-align: center;
  font-weight: normal;
}

/* 任务概览样式 */
.task-overview {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 15px;
  margin-bottom: 20px;
}

.overview-card {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 15px;
  display: flex;
  align-items: center;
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

.bg-blue {
  background-color: #1890ff;
}

.bg-green {
  background-color: #52c41a;
}

.bg-orange {
  background-color: #fa8c16;
}

.bg-red {
  background-color: #f5222d;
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

/* 选项卡样式 */
.tabs-container {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  margin-bottom: 20px;
}

.tabs-header {
  display: flex;
  border-bottom: 1px solid #f0f0f0;
}

.tab {
  padding: 15px 20px;
  font-size: 16px;
  cursor: pointer;
  display: flex;
  align-items: center;
  border-bottom: 2px solid transparent;
}

.tab i {
  margin-right: 8px;
}

.tab:hover {
  color: #1890ff;
}

.tab.active {
  color: #1890ff;
  border-bottom-color: #1890ff;
}

.tab-content {
  padding: 20px;
}

/* 任务列表样式 */
.action-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  flex-wrap: wrap;
  gap: 15px;
}

.search-box {
  position: relative;
  width: 250px;
}

.search-input {
  width: 100%;
  height: 36px;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 0 35px 0 10px;
  font-size: 14px;
}

.search-box i {
  position: absolute;
  right: 10px;
  top: 50%;
  transform: translateY(-50%);
  color: #999;
}

.filter-group {
  display: flex;
  gap: 10px;
}

.filter-select {
  height: 36px;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 0 10px;
  font-size: 14px;
  min-width: 120px;
}

.filter-date {
  height: 36px;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 0 10px;
  font-size: 14px;
}

.btn-primary {
  height: 36px;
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

.task-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 20px;
  margin-bottom: 20px;
}

.task-card {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 15px;
  position: relative;
  cursor: pointer;
  transition: transform 0.2s, box-shadow 0.2s;
}

.task-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

.highlight-card {
  border-left: 3px solid #1890ff;
  animation: highlight 5s ease-out;
}

@keyframes highlight {
  0% { background-color: #e6f7ff; }
  100% { background-color: #fff; }
}

.task-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 10px;
}

.task-title {
  font-size: 16px;
  font-weight: bold;
  color: #333;
  flex: 1;
  margin-right: 10px;
}

.task-status {
  font-size: 12px;
  padding: 2px 8px;
  border-radius: 10px;
  color: #fff;
  white-space: nowrap;
}

.status-draft {
  background-color: #909399;
}

.status-published {
  background-color: #1890ff;
}

.status-in-progress {
  background-color: #fa8c16;
}

.status-completed {
  background-color: #52c41a;
}

.status-cancelled {
  background-color: #f5222d;
}

.task-info {
  display: flex;
  justify-content: space-between;
  font-size: 12px;
  color: #666;
  margin-bottom: 10px;
}

.task-description {
  font-size: 14px;
  color: #666;
  margin-bottom: 15px;
  line-height: 1.5;
}

.task-footer {
  display: flex;
  justify-content: space-between;
  align-items: flex-end;
  font-size: 12px;
  color: #999;
}

.task-departments {
  display: flex;
  flex-direction: column;
}

.department-label {
  margin-bottom: 5px;
}

.department-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 5px;
}

.department-tag {
  background-color: #f0f0f0;
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
  color: #666;
}

.task-meta {
  display: flex;
  flex-direction: column;
  align-items: flex-end;
}

.task-creator {
  font-weight: bold;
  margin-bottom: 3px;
}

.task-actions {
  position: absolute;
  top: 10px;
  right: 10px;
  display: flex;
  gap: 5px;
  opacity: 0;
  transition: opacity 0.2s;
}

.task-card:hover .task-actions {
  opacity: 1;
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

.no-data {
  text-align: center;
  padding: 30px;
  color: #999;
  grid-column: 1 / -1;
}

/* 分页样式 */
.pagination {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.page-info {
  font-size: 14px;
  color: #666;
}

.page-controls {
  display: flex;
  gap: 5px;
}

.page-btn {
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

.page-btn.active {
  background-color: #1890ff;
  color: #fff;
  border-color: #1890ff;
}

.page-btn:disabled {
  cursor: not-allowed;
  opacity: 0.5;
}

/* 日历样式 */
.calendar-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.calendar-title {
  font-size: 18px;
  margin: 0;
}

.btn-nav {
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

.calendar-grid {
  border: 1px solid #eee;
  border-radius: 4px;
}

.calendar-weekdays {
  display: grid;
  grid-template-columns: repeat(7, 1fr);
  background-color: #f9f9f9;
  border-bottom: 1px solid #eee;
}

.weekday {
  padding: 10px;
  text-align: center;
  font-weight: bold;
}

.calendar-days {
  display: grid;
  grid-template-columns: repeat(7, 1fr);
  grid-template-rows: repeat(6, 1fr);
}

.calendar-day {
  min-height: 100px;
  border-right: 1px solid #eee;
  border-bottom: 1px solid #eee;
  padding: 5px;
  position: relative;
}

.calendar-day:nth-child(7n) {
  border-right: none;
}

.calendar-day:nth-last-child(-n+7) {
  border-bottom: none;
}

.other-month {
  background-color: #f9f9f9;
  color: #ccc;
}

.today {
  background-color: #e6f7ff;
}

.has-tasks .day-number {
  font-weight: bold;
  color: #1890ff;
}

.day-number {
  font-size: 14px;
  margin-bottom: 5px;
}

.day-tasks {
  display: flex;
  flex-direction: column;
  gap: 3px;
}

.day-task {
  font-size: 12px;
  padding: 2px 5px;
  border-radius: 2px;
  cursor: pointer;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.task-draft {
  background-color: #f0f0f0;
  color: #666;
}

.task-published {
  background-color: #e6f7ff;
  color: #1890ff;
}

.task-in-progress {
  background-color: #fff7e6;
  color: #fa8c16;
}

.task-completed {
  background-color: #f6ffed;
  color: #52c41a;
}

.task-cancelled {
  background-color: #fff1f0;
  color: #f5222d;
}

.more-tasks {
  font-size: 12px;
  color: #1890ff;
  cursor: pointer;
  text-align: center;
}

/* 部门响应样式 */
.response-filters {
  margin-bottom: 20px;
}

.response-table {
  width: 100%;
  border-collapse: collapse;
}

.response-table th, .response-table td {
  padding: 12px 15px;
  text-align: left;
  border-bottom: 1px solid #eee;
}

.response-table th {
  background-color: #fafafa;
  font-weight: bold;
  color: #666;
}

.response-status {
  display: inline-block;
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
  color: #fff;
}

.response-pending {
  background-color: #faad14;
}

.response-accepted {
  background-color: #52c41a;
}

.response-rejected {
  background-color: #f5222d;
}

.response-completed {
  background-color: #1890ff;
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
  max-height: 90vh;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
  display: flex;
  flex-direction: column;
}

.modal-large {
  width: 700px;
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
  overflow-y: auto;
  flex: 1;
}

.modal-footer {
  padding: 15px 20px;
  border-top: 1px solid #eee;
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

.btn-secondary {
  height: 36px;
  border-radius: 4px;
  padding: 0 15px;
  background-color: #fff;
  border: 1px solid #1890ff;
  color: #1890ff;
  cursor: pointer;
  display: flex;
  align-items: center;
  font-size: 14px;
}

.cancel-btn {
  height: 36px;
  border-radius: 4px;
  padding: 0 15px;
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  color: #666;
  cursor: pointer;
  font-size: 14px;
}

/* 表单样式 */
.task-form {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.form-group {
  display: flex;
  flex-direction: column;
}

.form-row {
  display: flex;
  gap: 15px;
}

.form-row .form-group {
  flex: 1;
}

.form-group label {
  margin-bottom: 5px;
  font-size: 14px;
  color: #666;
}

.required {
  color: #f5222d;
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

.checkbox-group {
  display: flex;
  flex-wrap: wrap;
  gap: 15px;
}

.checkbox-item {
  display: flex;
  align-items: center;
}

.checkbox-item input {
  margin-right: 5px;
}

.form-error {
  color: #f5222d;
  font-size: 12px;
  margin-top: 5px;
}

.file-upload {
  display: flex;
  align-items: center;
  gap: 10px;
}

.file-input {
  display: none;
}

.file-label {
  height: 36px;
  border-radius: 4px;
  padding: 0 15px;
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  color: #666;
  cursor: pointer;
  display: flex;
  align-items: center;
  font-size: 14px;
}

.file-info {
  font-size: 12px;
  color: #999;
}

/* 任务详情样式 */
.task-details {
  color: #333;
}

.detail-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  padding-bottom: 10px;
  border-bottom: 1px solid #eee;
}

.detail-title {
  font-size: 18px;
  font-weight: bold;
}

.detail-status {
  padding: 2px 10px;
  border-radius: 10px;
  font-size: 12px;
  color: #fff;
}

.detail-section {
  margin-bottom: 20px;
}

.detail-section-title {
  font-size: 16px;
  margin: 0 0 10px 0;
  padding-bottom: 5px;
  border-bottom: 1px solid #eee;
}

.detail-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 15px;
}

.detail-item {
  display: flex;
  flex-direction: column;
}

.detail-label {
  font-size: 14px;
  color: #666;
  margin-bottom: 5px;
}

.detail-value {
  font-size: 14px;
}

.detail-content {
  font-size: 14px;
  line-height: 1.6;
  white-space: pre-line;
}

.department-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.department-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px;
  background-color: #f9f9f9;
  border-radius: 4px;
}

.department-name {
  font-weight: bold;
}

.department-status {
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
  color: #fff;
}

/* 时间线样式 */
.timeline {
  position: relative;
  padding-left: 20px;
  margin-left: 10px;
}

.timeline::before {
  content: '';
  position: absolute;
  top: 0;
  bottom: 0;
  left: 0;
  width: 2px;
  background-color: #e8e8e8;
}

.timeline-item {
  position: relative;
  padding-bottom: 20px;
}

.timeline-item:last-child {
  padding-bottom: 0;
}

.timeline-point {
  position: absolute;
  left: -26px;
  width: 12px;
  height: 12px;
  border-radius: 50%;
  background-color: #1890ff;
  border: 2px solid #fff;
  z-index: 1;
}

.timeline-content {
  padding-left: 15px;
}

.timeline-date {
  font-size: 12px;
  color: #999;
  margin-bottom: 5px;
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

/* 附件列表样式 */
.attachment-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.attachment-item {
  display: flex;
  align-items: center;
  padding: 10px;
  background-color: #f9f9f9;
  border-radius: 4px;
}

.attachment-icon {
  margin-right: 10px;
}

.attachment-info {
  flex: 1;
}

.attachment-name {
  font-size: 14px;
  font-weight: bold;
  margin-bottom: 5px;
}

.attachment-meta {
  font-size: 12px;
  color: #999;
}

.attachment-download {
  background: none;
  border: none;
  color: #1890ff;
  cursor: pointer;
  font-size: 16px;
}

/* 日历日期任务列表样式 */
.day-tasks-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.day-task-item {
  display: flex;
  padding: 10px;
  background-color: #f9f9f9;
  border-radius: 4px;
  cursor: pointer;
}

.day-task-item:hover {
  background-color: #f0f0f0;
}

.day-task-status {
  width: 4px;
  margin-right: 10px;
  border-radius: 2px;
}

.day-task-content {
  flex: 1;
}

.day-task-title {
  font-size: 14px;
  font-weight: bold;
  margin-bottom: 5px;
}

.day-task-info {
  font-size: 12px;
  color: #666;
  display: flex;
  gap: 15px;
}

/* 响应式设计 */
@media (max-width: 992px) {
  .task-overview {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .detail-grid {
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

  .breadcrumb-container .container {
    flex-direction: column;
    align-items: flex-start;
  }

  .page-actions {
    margin-top: 10px;
  }
  
  .action-bar {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .search-box {
    width: 100%;
  }
  
  .filter-group {
    width: 100%;
    flex-wrap: wrap;
  }
  
  .task-list {
    grid-template-columns: 1fr;
  }
  
  .calendar-day {
    min-height: 80px;
  }
}

@media (max-width: 576px) {
  .task-overview {
    grid-template-columns: 1fr;
  }
  
  .tabs-header {
    flex-wrap: wrap;
  }
  
  .tab {
    flex: 1;
    padding: 10px;
    justify-content: center;
  }
  
  .tab i {
    margin-right: 0;
  }
  
  .form-row {
    flex-direction: column;
  }
}
</style>