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
          <a href="#" class="breadcrumb-link">党政综合办公室</a>
          <span class="separator">&gt;</span>
          <span class="current-page">任务工单管理</span>
        </div>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <!-- 标题 -->
        <h1 class="page-title">任务工单管理</h1>

        <!-- 三栏布局 -->
        <div class="dashboard-layout">
          <!-- 左侧：待审批申请 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h2 class="panel-title">待审批申请</h2>
              <span class="badge">共 {{ pendingApprovals.length }} 条</span>
            </div>
            <div class="panel-body">
              <div class="search-box">
                <input 
                  type="text" 
                  v-model="approvalSearchKeyword" 
                  placeholder="搜索申请" 
                  class="search-input"
                />
                <button class="search-btn">筛选</button>
              </div>
              
              <div class="approval-list">
                <div 
                  v-for="(approval, index) in filteredPendingApprovals" 
                  :key="index"
                  class="approval-item"
                >
                  <div class="approval-header">
                    <div class="user-info">
                      <div class="avatar">{{ approval.applicant.charAt(0) }}</div>
                      <div class="user-details">
                        <div class="user-name">{{ approval.applicant }}</div>
                        <div class="user-department">{{ approval.department }}</div>
                      </div>
                    </div>
                    <div class="approval-status" :class="getStatusClass(approval.status)">
                      {{ getStatusText(approval.status) }}
                    </div>
                  </div>
                  
                  <div class="approval-content">
                    <div class="approval-type">
                      申请类型: {{ approval.type }}
                    </div>
                    <div class="approval-time">
                      申请时间: {{ formatDateTime(approval.applyTime) }}
                    </div>
                  </div>
                  
                  <div class="approval-actions">
                    <button class="btn-approve" @click="approveRequest(approval.id)">同意</button>
                    <button class="btn-reject" @click="rejectRequest(approval.id)">拒绝</button>
                  </div>
                </div>
                
                <div v-if="filteredPendingApprovals.length === 0" class="no-data">
                  暂无待审批申请
                </div>
              </div>
            </div>
          </div>
          
          <!-- 中间：发布任务 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h2 class="panel-title">发布任务</h2>
            </div>
            <div class="panel-body">
              <form class="task-form" @submit.prevent="submitTask">
                <div class="form-group">
                  <label>任务标题</label>
                  <input 
                    type="text" 
                    v-model="newTask.title" 
                    placeholder="请输入任务标题" 
                    class="form-control"
                    required
                  />
                </div>
                
                <div class="form-group">
                  <label>任务描述</label>
                  <textarea 
                    v-model="newTask.description" 
                    placeholder="请输入任务详细描述" 
                    class="form-control"
                    rows="5"
                    required
                  ></textarea>
                </div>
                
                <div class="form-row">
                  <div class="form-group">
                    <label>开始时间</label>
                    <div class="date-input-wrapper">
                      <input 
                        type="text" 
                        v-model="newTask.startTime" 
                        placeholder="年/月/日" 
                        class="form-control"
                        readonly
                        @click="showDatePicker('start')"
                      />
                      <span class="date-icon">📅</span>
                    </div>
                  </div>
                  
                  <div class="form-group">
                    <label>截止时间</label>
                    <div class="date-input-wrapper">
                      <input 
                        type="text" 
                        v-model="newTask.endTime" 
                        placeholder="年/月/日" 
                        class="form-control"
                        readonly
                        @click="showDatePicker('end')"
                      />
                      <span class="date-icon">📅</span>
                    </div>
                  </div>
                </div>
                
                <div class="form-group">
                  <label>优先级</label>
                  <div class="priority-buttons">
                    <button 
                      type="button"
                      class="priority-btn" 
                      :class="{ active: newTask.priority === '高' }"
                      @click="newTask.priority = '高'"
                    >高</button>
                    <button 
                      type="button"
                      class="priority-btn" 
                      :class="{ active: newTask.priority === '中' }"
                      @click="newTask.priority = '中'"
                    >中</button>
                    <button 
                      type="button"
                      class="priority-btn" 
                      :class="{ active: newTask.priority === '低' }"
                      @click="newTask.priority = '低'"
                    >低</button>
                  </div>
                </div>
                
                <div class="form-group">
                  <label>执行人</label>
                  <div class="assignee-container">
                    <div class="assignee-list">
                      <div 
                        v-for="(assignee, index) in newTask.assignees" 
                        :key="index"
                        class="assignee-tag"
                      >
                        {{ assignee }}
                        <span class="remove-assignee" @click="removeAssignee(index)">×</span>
                      </div>
                    </div>
                    <div class="add-assignee">
                      <button type="button" class="btn-add-assignee" @click="showAssigneeSelector">
                        + 添加执行人
                      </button>
                    </div>
                  </div>
                </div>
                
                <div class="form-actions">
                  <button type="button" class="btn-preview" @click="previewTask">预览</button>
                  <button type="submit" class="btn-submit">发布任务</button>
                </div>
              </form>
            </div>
          </div>
          
          <!-- 右侧：操作记录 -->
          <div class="dashboard-panel">
            <div class="panel-header">
              <h2 class="panel-title">操作记录</h2>
            </div>
            <div class="panel-body">
              <div class="search-box">
                <input 
                  type="text" 
                  v-model="logSearchKeyword" 
                  placeholder="搜索记录" 
                  class="search-input"
                />
                <button class="search-btn">筛选</button>
              </div>
              
              <div class="log-list">
                <div 
                  v-for="(log, index) in filteredOperationLogs" 
                  :key="index"
                  class="log-item"
                >
                  <div class="log-header">
                    <div class="user-info">
                      <div class="avatar">{{ log.operator.charAt(0) }}</div>
                      <div class="user-details">
                        <div class="user-name">{{ log.operator }}</div>
                        <div class="log-time">{{ formatDateTime(log.operationTime) }}</div>
                      </div>
                    </div>
                    <div class="log-type" :class="getLogTypeClass(log.type)">
                      {{ log.type }}
                    </div>
                  </div>
                  
                  <div class="log-content">
                    {{ log.content }}
                  </div>
                </div>
                
                <div v-if="filteredOperationLogs.length === 0" class="no-data">
                  暂无操作记录
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </main>

    <!-- 执行人选择器模态框 -->
    <div class="modal-overlay" v-if="showAssigneeModal" @click="closeAssigneeModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3>选择执行人</h3>
          <button class="close-btn" @click="closeAssigneeModal">×</button>
        </div>
        <div class="modal-body">
          <div class="search-box">
            <input 
              type="text" 
              v-model="assigneeSearchKeyword" 
              placeholder="搜索人员" 
              class="search-input"
            />
          </div>
          
          <div class="department-list">
            <div 
              v-for="(dept, index) in filteredDepartments" 
              :key="index"
              class="department-item"
            >
              <div class="department-name" @click="toggleDepartment(dept.id)">
                <span class="expand-icon">{{ expandedDepts.includes(dept.id) ? '▼' : '▶' }}</span>
                {{ dept.name }}
              </div>
              
              <div class="staff-list" v-if="expandedDepts.includes(dept.id)">
                <div 
                  v-for="(staff, staffIndex) in dept.staffs" 
                  :key="staffIndex"
                  class="staff-item"
                  @click="selectAssignee(staff.name)"
                >
                  <div class="avatar">{{ staff.name.charAt(0) }}</div>
                  <div class="staff-name">{{ staff.name }}</div>
                  <div class="staff-role">{{ staff.role }}</div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <div class="modal-footer">
          <button class="btn-cancel" @click="closeAssigneeModal">取消</button>
          <button class="btn-confirm" @click="confirmAssignees">确定</button>
        </div>
      </div>
    </div>

    <!-- 任务预览模态框 -->
    <div class="modal-overlay" v-if="showPreviewModal" @click="closePreviewModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3>任务预览</h3>
          <button class="close-btn" @click="closePreviewModal">×</button>
        </div>
        <div class="modal-body">
          <div class="preview-item">
            <div class="preview-label">任务标题</div>
            <div class="preview-value">{{ newTask.title }}</div>
          </div>
          
          <div class="preview-item">
            <div class="preview-label">任务描述</div>
            <div class="preview-value description">{{ newTask.description }}</div>
          </div>
          
          <div class="preview-row">
            <div class="preview-item">
              <div class="preview-label">开始时间</div>
              <div class="preview-value">{{ newTask.startTime || '未设置' }}</div>
            </div>
            
            <div class="preview-item">
              <div class="preview-label">截止时间</div>
              <div class="preview-value">{{ newTask.endTime || '未设置' }}</div>
            </div>
          </div>
          
          <div class="preview-item">
            <div class="preview-label">优先级</div>
            <div class="preview-value">
              <span class="priority-tag" :class="'priority-' + newTask.priority">{{ newTask.priority }}</span>
            </div>
          </div>
          
          <div class="preview-item">
            <div class="preview-label">执行人</div>
            <div class="preview-value">
              <div class="assignee-list preview">
                <div 
                  v-for="(assignee, index) in newTask.assignees" 
                  :key="index"
                  class="assignee-tag"
                >
                  {{ assignee }}
                </div>
                <div v-if="newTask.assignees.length === 0" class="no-assignee">
                  未指定执行人
                </div>
              </div>
            </div>
          </div>
        </div>
        <div class="modal-footer">
          <button class="btn-cancel" @click="closePreviewModal">返回编辑</button>
          <button class="btn-confirm" @click="publishTask">确认发布</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue';

// 待审批申请数据
const pendingApprovals = ref([
  {
    id: 1,
    applicant: '张雅琪',
    department: '社会事务办',
    type: '加班申请',
    applyTime: '2024-05-15 18:30',
    status: 'pending'
  },
  {
    id: 2,
    applicant: '李俊杰',
    department: '农业农村办',
    type: '请假申请',
    applyTime: '2024-05-15 15:20',
    status: 'pending'
  },
  {
    id: 3,
    applicant: '王明辉',
    department: '财政所',
    type: '报销申请',
    applyTime: '2024-05-15 14:05',
    status: 'approved'
  }
]);

// 操作记录数据
const operationLogs = ref([
  {
    operator: '张雅琪',
    operationTime: '2024-05-15 18:30',
    type: '加班申请',
    content: '提交了加班申请，时间为 2024-05-16 18:00-21:00'
  },
  {
    operator: '李俊杰',
    operationTime: '2024-05-15 15:20',
    type: '请假申请',
    content: '提交了请假申请，时间为 2024-01-17 至 2024-01-18'
  },
  {
    operator: '王明辉',
    operationTime: '2024-05-15 14:05',
    type: '报销申请',
    content: '提交了报销申请，金额为 ¥1,580.00'
  },
  {
    operator: '陈主任',
    operationTime: '2024-05-15 11:30',
    type: '任务发布',
    content: '发布了新任务"Q1 产业规划会议"'
  }
]);

// 部门和人员数据
const departments = ref([
  {
    id: 1,
    name: '党政办公室',
    staffs: [
      { name: '陈主任', role: '主任' },
      { name: '张秘书', role: '秘书' },
      { name: '李文员', role: '文员' }
    ]
  },
  {
    id: 2,
    name: '社会事务办',
    staffs: [
      { name: '张雅琪', role: '主任' },
      { name: '王文明', role: '科员' },
      { name: '刘静', role: '科员' }
    ]
  },
  {
    id: 3,
    name: '农业农村办',
    staffs: [
      { name: '李俊杰', role: '主任' },
      { name: '赵农', role: '科员' },
      { name: '钱田', role: '科员' }
    ]
  },
  {
    id: 4,
    name: '财政所',
    staffs: [
      { name: '王明辉', role: '所长' },
      { name: '孙会计', role: '会计' },
      { name: '周出纳', role: '出纳' }
    ]
  }
]);

// 搜索关键词
const approvalSearchKeyword = ref('');
const logSearchKeyword = ref('');
const assigneeSearchKeyword = ref('');

// 新任务表单
const newTask = reactive({
  title: '',
  description: '',
  startTime: '',
  endTime: '',
  priority: '中',
  assignees: []
});

// 模态框状态
const showAssigneeModal = ref(false);
const showPreviewModal = ref(false);
const expandedDepts = ref([]);

// 计算属性：筛选后的待审批申请
const filteredPendingApprovals = computed(() => {
  if (!approvalSearchKeyword.value) {
    return pendingApprovals.value;
  }
  
  const keyword = approvalSearchKeyword.value.toLowerCase();
  return pendingApprovals.value.filter(approval => 
    approval.applicant.toLowerCase().includes(keyword) ||
    approval.department.toLowerCase().includes(keyword) ||
    approval.type.toLowerCase().includes(keyword)
  );
});

// 计算属性：筛选后的操作记录
const filteredOperationLogs = computed(() => {
  if (!logSearchKeyword.value) {
    return operationLogs.value;
  }
  
  const keyword = logSearchKeyword.value.toLowerCase();
  return operationLogs.value.filter(log => 
    log.operator.toLowerCase().includes(keyword) ||
    log.type.toLowerCase().includes(keyword) ||
    log.content.toLowerCase().includes(keyword)
  );
});

// 计算属性：筛选后的部门和人员
const filteredDepartments = computed(() => {
  if (!assigneeSearchKeyword.value) {
    return departments.value;
  }
  
  const keyword = assigneeSearchKeyword.value.toLowerCase();
  return departments.value.map(dept => {
    const filteredStaffs = dept.staffs.filter(staff => 
      staff.name.toLowerCase().includes(keyword) ||
      staff.role.toLowerCase().includes(keyword)
    );
    
    if (filteredStaffs.length > 0) {
      return {
        ...dept,
        staffs: filteredStaffs
      };
    }
    
    return null;
  }).filter(Boolean);
});

// 方法：格式化日期时间
const formatDateTime = (dateTimeString) => {
  if (!dateTimeString) return '';
  return dateTimeString;
};

// 方法：获取状态样式类
const getStatusClass = (status) => {
  const statusClasses = {
    'pending': 'status-pending',
    'approved': 'status-approved',
    'rejected': 'status-rejected'
  };
  return statusClasses[status] || '';
};

// 方法：获取状态文本
const getStatusText = (status) => {
  const statusTexts = {
    'pending': '待审批',
    'approved': '已同意',
    'rejected': '已拒绝'
  };
  return statusTexts[status] || status;
};

// 方法：获取日志类型样式类
const getLogTypeClass = (type) => {
  const typeClasses = {
    '加班申请': 'log-overtime',
    '请假申请': 'log-leave',
    '报销申请': 'log-expense',
    '任务发布': 'log-task'
  };
  return typeClasses[type] || '';
};

// 方法：审批请求
const approveRequest = (id) => {
  const index = pendingApprovals.value.findIndex(item => item.id === id);
  if (index !== -1) {
    pendingApprovals.value[index].status = 'approved';
    alert(`已同意 ID 为 ${id} 的申请`);
  }
};

// 方法：拒绝请求
const rejectRequest = (id) => {
  const index = pendingApprovals.value.findIndex(item => item.id === id);
  if (index !== -1) {
    pendingApprovals.value[index].status = 'rejected';
    alert(`已拒绝 ID 为 ${id} 的申请`);
  }
};

// 方法：显示日期选择器
const showDatePicker = (type) => {
  // 实际应用中应该显示日期选择器
  // 这里简化为直接设置一个日期
  const today = new Date();
  const formattedDate = `${today.getFullYear()}-${String(today.getMonth() + 1).padStart(2, '0')}-${String(today.getDate()).padStart(2, '0')}`;
  
  if (type === 'start') {
    newTask.startTime = formattedDate;
  } else {
    // 设置截止日期为一周后
    const endDate = new Date();
    endDate.setDate(today.getDate() + 7);
    newTask.endTime = `${endDate.getFullYear()}-${String(endDate.getMonth() + 1).padStart(2, '0')}-${String(endDate.getDate()).padStart(2, '0')}`;
  }
};

// 方法：显示执行人选择器
const showAssigneeSelector = () => {
  showAssigneeModal.value = true;
};

// 方法：关闭执行人选择器
const closeAssigneeModal = () => {
  showAssigneeModal.value = false;
  assigneeSearchKeyword.value = '';
};

// 方法：切换部门展开/折叠
const toggleDepartment = (deptId) => {
  const index = expandedDepts.value.indexOf(deptId);
  if (index === -1) {
    expandedDepts.value.push(deptId);
  } else {
    expandedDepts.value.splice(index, 1);
  }
};

// 方法：选择执行人
const selectAssignee = (name) => {
  if (!newTask.assignees.includes(name)) {
    newTask.assignees.push(name);
  }
};

// 方法：确认执行人选择
const confirmAssignees = () => {
  closeAssigneeModal();
};

// 方法：移除执行人
const removeAssignee = (index) => {
  newTask.assignees.splice(index, 1);
};

// 方法：预览任务
const previewTask = () => {
  if (!newTask.title) {
    alert('请输入任务标题');
    return;
  }
  
  showPreviewModal.value = true;
};

// 方法：关闭预览模态框
const closePreviewModal = () => {
  showPreviewModal.value = false;
};

// 方法：发布任务
const publishTask = () => {
  // 添加到操作记录
  operationLogs.value.unshift({
    operator: '陈主任',
    operationTime: new Date().toLocaleString(),
    type: '任务发布',
    content: `发布了新任务"${newTask.title}"`
  });
  
  alert('任务发布成功！');
  closePreviewModal();
  
  // 重置表单
  Object.assign(newTask, {
    title: '',
    description: '',
    startTime: '',
    endTime: '',
    priority: '中',
    assignees: []
  });
};

// 方法：提交任务表单
const submitTask = () => {
  previewTask();
};

// 生命周期钩子
onMounted(() => {
  console.log('任务工单管理组件已挂载');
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

/* 仪表盘布局 */
.dashboard-layout {
  display: grid;
  grid-template-columns: 1fr 1.5fr 1fr;
  gap: 20px;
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
}

.panel-title {
  font-size: 18px;
  margin: 0;
  color: #333;
  font-weight: bold;
}

.badge {
  background-color: #1890ff;
  color: #fff;
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
}

.panel-body {
  padding: 20px;
  max-height: 600px;
  overflow-y: auto;
}

/* 搜索框样式 */
.search-box {
  display: flex;
  margin-bottom: 15px;
}

.search-input {
  flex: 1;
  height: 36px;
  border: 1px solid #ddd;
  border-radius: 4px 0 0 4px;
  padding: 0 10px;
  font-size: 14px;
}

.search-btn {
  height: 36px;
  border: none;
  border-radius: 0 4px 4px 0;
  background-color: #1890ff;
  color: #fff;
  padding: 0 15px;
  cursor: pointer;
}

/* 待审批申请列表样式 */
.approval-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.approval-item {
  border: 1px solid #eee;
  border-radius: 4px;
  overflow: hidden;
}

.approval-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px 15px;
  background-color: #f9f9f9;
}

.user-info {
  display: flex;
  align-items: center;
}

.avatar {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  background-color: #1890ff;
  color: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: bold;
  margin-right: 10px;
}

.user-details {
  display: flex;
  flex-direction: column;
}

.user-name {
  font-weight: bold;
  margin-bottom: 3px;
}

.user-department, .log-time {
  font-size: 12px;
  color: #999;
}

.approval-status {
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
  color: #fff;
}

.status-pending {
  background-color: #faad14;
}

.status-approved {
  background-color: #52c41a;
}

.status-rejected {
  background-color: #f5222d;
}

.approval-content {
  padding: 10px 15px;
  border-bottom: 1px solid #eee;
}

.approval-type, .approval-time {
  font-size: 14px;
  margin-bottom: 5px;
}

.approval-actions {
  display: flex;
  padding: 10px 15px;
  gap: 10px;
}

.btn-approve, .btn-reject {
  flex: 1;
  height: 32px;
  border-radius: 4px;
  border: none;
  cursor: pointer;
  font-size: 14px;
}

.btn-approve {
  background-color: #52c41a;
  color: #fff;
}

.btn-reject {
  background-color: #f5f5f5;
  border: 1px solid #ddd;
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
  resize: vertical;
}

.date-input-wrapper {
  position: relative;
}

.date-icon {
  position: absolute;
  right: 10px;
  top: 50%;
  transform: translateY(-50%);
  color: #999;
  pointer-events: none;
}

.priority-buttons {
  display: flex;
}

.priority-btn {
  flex: 1;
  height: 36px;
  border: 1px solid #ddd;
  background-color: #fff;
  cursor: pointer;
  font-size: 14px;
}

.priority-btn:first-child {
  border-radius: 4px 0 0 4px;
}

.priority-btn:last-child {
  border-radius: 0 4px 4px 0;
}

.priority-btn.active {
  background-color: #1890ff;
  color: #fff;
  border-color: #1890ff;
}

.assignee-container {
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 10px;
}

.assignee-list {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  margin-bottom: 10px;
}

.assignee-tag {
  background-color: #f0f0f0;
  border-radius: 15px;
  padding: 5px 10px;
  font-size: 14px;
  display: flex;
  align-items: center;
}

.remove-assignee {
  margin-left: 5px;
  cursor: pointer;
  font-weight: bold;
}

.btn-add-assignee {
  background: none;
  border: 1px dashed #ddd;
  border-radius: 4px;
  padding: 5px 10px;
  color: #1890ff;
  cursor: pointer;
  width: 100%;
}

.form-actions {
  display: flex;
  justify-content: flex-end;
  gap: 15px;
  margin-top: 10px;
}

.btn-preview, .btn-submit {
  height: 36px;
  border-radius: 4px;
  padding: 0 20px;
  cursor: pointer;
  font-size: 14px;
}

.btn-preview {
  background-color: #fff;
  border: 1px solid #1890ff;
  color: #1890ff;
}

.btn-submit {
  background-color: #1890ff;
  border: none;
  color: #fff;
}

/* 操作记录列表样式 */
.log-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.log-item {
  border: 1px solid #eee;
  border-radius: 4px;
  overflow: hidden;
}

.log-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px 15px;
  background-color: #f9f9f9;
}

.log-type {
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
  color: #fff;
}

.log-overtime {
  background-color: #1890ff;
}

.log-leave {
  background-color: #52c41a;
}

.log-expense {
  background-color: #fa8c16;
}

.log-task {
  background-color: #722ed1;
}

.log-content {
  padding: 10px 15px;
}

.no-data {
  text-align: center;
  padding: 20px;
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
  max-height: 90vh;
  display: flex;
  flex-direction: column;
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
  max-height: 60vh;
}

.modal-footer {
  padding: 15px 20px;
  border-top: 1px solid #eee;
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

.btn-cancel, .btn-confirm {
  height: 36px;
  border-radius: 4px;
  padding: 0 15px;
  cursor: pointer;
  font-size: 14px;
}

.btn-cancel {
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  color: #666;
}

.btn-confirm {
  background-color: #1890ff;
  border: none;
  color: #fff;
}

/* 部门和人员选择器样式 */
.department-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.department-item {
  border: 1px solid #eee;
  border-radius: 4px;
  overflow: hidden;
}

.department-name {
  padding: 10px 15px;
  background-color: #f9f9f9;
  font-weight: bold;
  cursor: pointer;
  display: flex;
  align-items: center;
}

.expand-icon {
  margin-right: 5px;
}

.staff-list {
  padding: 10px 15px;
}

.staff-item {
  display: flex;
  align-items: center;
  padding: 8px 0;
  cursor: pointer;
  border-bottom: 1px solid #f0f0f0;
}

.staff-item:last-child {
  border-bottom: none;
}

.staff-item:hover {
  background-color: #f5f5f5;
}

.staff-name {
  flex: 1;
  margin-left: 10px;
}

.staff-role {
  color: #999;
  font-size: 12px;
}

/* 任务预览样式 */
.preview-item {
  margin-bottom: 15px;
}

.preview-row {
  display: flex;
  gap: 20px;
}

.preview-row .preview-item {
  flex: 1;
}

.preview-label {
  font-size: 14px;
  color: #666;
  margin-bottom: 5px;
}

.preview-value {
  font-size: 16px;
}

.preview-value.description {
  white-space: pre-line;
  background-color: #f9f9f9;
  padding: 10px;
  border-radius: 4px;
  max-height: 150px;
  overflow-y: auto;
}

.priority-tag {
  display: inline-block;
  padding: 2px 10px;
  border-radius: 10px;
  color: #fff;
}

.priority-高 {
  background-color: #f5222d;
}

.priority-中 {
  background-color: #faad14;
}

.priority-低 {
  background-color: #52c41a;
}

.assignee-list.preview {
  margin-bottom: 0;
}

.no-assignee {
  color: #999;
  font-style: italic;
}

/* 响应式设计 */
@media (max-width: 992px) {
  .dashboard-layout {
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

  .form-row {
    flex-direction: column;
    gap: 15px;
  }

  .preview-row {
    flex-direction: column;
    gap: 15px;
  }
}

@media (max-width: 576px) {
  .approval-header, .log-header {
    flex-direction: column;
    align-items: flex-start;
  }

  .approval-status, .log-type {
    margin-top: 10px;
  }

  .approval-actions {
    flex-direction: column;
  }

  .form-actions {
    flex-direction: column;
  }

  .btn-preview, .btn-submit {
    width: 100%;
  }
}
</style>