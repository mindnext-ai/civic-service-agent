<template>
  <div class="village-todo-page">
    <!-- 面包屑导航 -->
    <div class="breadcrumb-container">
      <div class="container">
        <div class="breadcrumb">
          <a href="#" @click.prevent="goToHome">首页</a>
          <span class="separator">></span>
          <a href="#" @click.prevent="goToVillageManagement">村级管理</a>
          <span class="separator">></span>
          <span class="current">待办事项</span>
        </div>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <div class="content-wrapper">
          <!-- 标题区域 -->
          <div class="page-header">
            <h1 class="page-title">待办事项</h1>
            <div class="header-actions">
              <button class="btn-publish" @click="showCreateTaskModal">发布任务</button>
              <div class="filter-dropdown">
                <select v-model="selectedType" @change="filterTodos">
                  <option value="all">全部类型</option>
                  <option value="approval">审批事项</option>
                  <option value="meeting">会议安排</option>
                  <option value="visit">走访任务</option>
                  <option value="report">报表填报</option>
                  <option value="other">其他事项</option>
                </select>
              </div>
              <div class="search-box">
                <input 
                  type="text" 
                  placeholder="搜索待办事项" 
                  v-model="searchKeyword"
                  @input="filterTodos"
                />
                <button class="search-btn">
                  <i class="search-icon"></i>
                </button>
              </div>
            </div>
          </div>

          <!-- 待办事项统计 -->
          <div class="todo-stats">
            <div class="stat-card pending" :class="{ 'active': selectedStatus === 'pending' }" @click="filterByStatus('pending')">
              <div class="stat-value">{{ todoStats.pending }}</div>
              <div class="stat-label">未完成</div>
            </div>
            <div class="stat-card processing" :class="{ 'active': selectedStatus === 'processing' }" @click="filterByStatus('processing')">
              <div class="stat-value">{{ todoStats.processing }}</div>
              <div class="stat-label">处理中</div>
            </div>
            <div class="stat-card completed" :class="{ 'active': selectedStatus === 'completed' }" @click="filterByStatus('completed')">
              <div class="stat-value">{{ todoStats.completed }}</div>
              <div class="stat-label">已完成</div>
            </div>
          </div>

          <!-- 待办事项列表 -->
          <div class="todo-list-container">
            <div v-if="filteredTodos.length > 0" class="todo-list">
              <div v-for="(todo, index) in filteredTodos" :key="index" class="todo-item" :class="getTodoClass(todo)">
                <div class="todo-priority" :class="'priority-' + todo.priority"></div>
                <div class="todo-content">
                  <div class="todo-title">{{ todo.title }}</div>
                  <div class="todo-meta">
                    <span class="todo-type" :class="'type-' + todo.type">{{ getTypeText(todo.type) }}</span>
                    <span class="todo-source">来源: {{ todo.source }}</span>
                    <span class="todo-deadline">截止时间: {{ todo.deadline }}</span>
                  </div>
                  <div class="todo-description">{{ todo.description }}</div>
                </div>
                <div class="todo-actions">
                  <button class="btn-view" @click="viewTodoDetail(todo.id)">查看</button>
                  <button v-if="todo.status === 'pending'" class="btn-handle" @click="handleTodoDirectly(todo.id)">办理</button>
                  <button v-if="todo.status === 'processing'" class="btn-complete" @click="completeTodo(todo.id)">完成</button>
                  <button v-if="todo.status === 'completed'" class="btn-delete" @click="deleteTodo(todo.id)">删除</button>
                  <span v-if="todo.status === 'completed'" class="status-completed">已完成</span>
                  <span v-if="todo.status === 'processing'" class="status-processing">处理中</span>
                </div>
              </div>
            </div>
            <div v-else class="empty-state">
              <div class="empty-icon">📋</div>
              <div class="empty-text">暂无待办事项</div>
              <div v-if="searchKeyword || selectedType !== 'all'" class="empty-hint">
                尝试更改筛选条件或清除搜索关键词
              </div>
            </div>
          </div>

          <!-- 分页 -->
          <div v-if="filteredTodos.length > 0" class="pagination">
            <button class="page-btn" :disabled="currentPage === 1" @click="changePage(currentPage - 1)">上一页</button>
            <div class="page-numbers">
              <button 
                v-for="page in totalPages" 
                :key="page" 
                class="page-number" 
                :class="{ active: page === currentPage }"
                @click="changePage(page)"
              >
                {{ page }}
              </button>
            </div>
            <button class="page-btn" :disabled="currentPage === totalPages" @click="changePage(currentPage + 1)">下一页</button>
          </div>
        </div>
      </div>
    </main>

    <!-- 页脚 -->
    <footer class="footer">
      <div class="container">
        <div class="footer-content">
          <p>版权所有 © 2025 下曲镇人民政府 | 地址：山西省文水县下曲镇 | 联系电话：0358-1234567</p>
        </div>
      </div>
    </footer>

    <!-- 待办详情模态框 -->
    <div v-if="showModal" class="modal-overlay" @click="closeModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3 class="modal-title">待办事项详情</h3>
          <button class="modal-close" @click="closeModal">×</button>
        </div>
        <div class="modal-body">
          <div v-if="selectedTodo" class="todo-detail">
            <div class="detail-header">
              <div class="detail-title">{{ selectedTodo.title }}</div>
              <div class="detail-type" :class="'type-' + selectedTodo.type">{{ getTypeText(selectedTodo.type) }}</div>
            </div>
            
            <div class="detail-info">
              <div class="info-item">
                <div class="info-label">优先级</div>
                <div class="info-value priority-tag" :class="'priority-' + selectedTodo.priority">
                  {{ getPriorityText(selectedTodo.priority) }}
                </div>
              </div>
              <div class="info-item">
                <div class="info-label">来源</div>
                <div class="info-value">{{ selectedTodo.source }}</div>
              </div>
              <div class="info-item">
                <div class="info-label">创建时间</div>
                <div class="info-value">{{ selectedTodo.createTime }}</div>
              </div>
              <div class="info-item">
                <div class="info-label">截止时间</div>
                <div class="info-value" :class="{ 'overdue-text': isOverdue(selectedTodo) }">
                  {{ selectedTodo.deadline }}
                </div>
              </div>
            </div>
            
            <div class="detail-section">
              <div class="section-title">事项描述</div>
              <div class="section-content">{{ selectedTodo.description }}</div>
            </div>
            
            <div class="detail-section">
              <div class="section-title">办理要求</div>
              <div class="section-content">{{ selectedTodo.requirements }}</div>
            </div>
            
            <div class="detail-section">
              <div class="section-title">相关附件</div>
              <div class="section-content">
                <div v-if="selectedTodo.attachments && selectedTodo.attachments.length > 0" class="attachment-list">
                  <div v-for="(attachment, index) in selectedTodo.attachments" :key="index" class="attachment-item">
                    <i class="attachment-icon"></i>
                    <span class="attachment-name">{{ attachment.name }}</span>
                    <button class="attachment-download" @click="downloadAttachment(attachment)">下载</button>
                  </div>
                </div>
                <div v-else class="no-attachments">暂无附件</div>
              </div>
            </div>
          </div>
        </div>
        <div class="modal-footer">
          <button class="btn-cancel" @click="closeModal">关闭</button>
          <button v-if="selectedTodo && selectedTodo.status === 'pending'" class="btn-primary" @click="handleSelectedTodo">办理事项</button>
          <button v-if="selectedTodo && selectedTodo.status === 'processing'" class="btn-complete-modal" @click="showCompleteDialog">标记为已完成</button>
          <button v-if="selectedTodo && selectedTodo.status === 'completed'" class="btn-delete" @click="deleteSelectedTodo">删除任务</button>
          <span v-if="selectedTodo && selectedTodo.status === 'completed'" class="status-completed-text">✓ 已完成</span>
          <span v-if="selectedTodo && selectedTodo.status === 'processing'" class="status-processing-text">处理中</span>
        </div>
      </div>
    </div>

    <!-- 完成任务对话框 -->
    <div v-if="showCompleteModal" class="modal-overlay" @click="closeCompleteModal">
      <div class="modal-container complete-modal" @click.stop>
        <div class="modal-header">
          <h3 class="modal-title">标记为已完成</h3>
          <button class="modal-close" @click="closeCompleteModal">×</button>
        </div>
        <div class="modal-body">
          <div v-if="todoToComplete" class="complete-form">
            <div class="form-item">
              <label>任务标题：</label>
              <div class="task-title-display">{{ todoToComplete.title }}</div>
            </div>
            <div class="form-item">
              <label>完成说明（选填）：</label>
              <textarea 
                v-model="completionNotes" 
                class="completion-notes-input"
                placeholder="请输入任务完成情况说明..."
                rows="4"
              ></textarea>
            </div>
          </div>
        </div>
        <div class="modal-footer">
          <button class="btn-cancel" @click="closeCompleteModal">取消</button>
          <button class="btn-complete-confirm" @click="confirmComplete">确认完成</button>
        </div>
      </div>
    </div>

    <!-- 发布任务对话框 -->
    <div v-if="showCreateModal" class="modal-overlay" @click="closeCreateTaskModal">
      <div class="modal-container create-task-modal" @click.stop>
        <div class="modal-header">
          <h3 class="modal-title">发布任务</h3>
          <button class="modal-close" @click="closeCreateTaskModal">×</button>
        </div>
        <div class="modal-body">
          <div class="create-task-form">
            <div class="form-item">
              <label class="required">任务标题</label>
              <input 
                type="text" 
                v-model="newTask.title" 
                placeholder="请输入任务标题"
                class="form-input"
              />
            </div>
            <div class="form-item">
              <label>任务描述</label>
              <textarea 
                v-model="newTask.description" 
                placeholder="请输入任务描述"
                class="form-textarea"
                rows="4"
              ></textarea>
            </div>
            <div class="form-row">
              <div class="form-item">
                <label class="required">任务类型</label>
                <select v-model="newTask.type" class="form-select">
                  <option value="">请选择</option>
                  <option value="approval">审批事项</option>
                  <option value="meeting">会议安排</option>
                  <option value="visit">走访任务</option>
                  <option value="report">报表填报</option>
                  <option value="other">其他事项</option>
                </select>
              </div>
              <div class="form-item">
                <label>优先级</label>
                <select v-model="newTask.priority" class="form-select">
                  <option value="low">低</option>
                  <option value="medium">中</option>
                  <option value="high">高</option>
                </select>
              </div>
            </div>
            <div class="form-item">
              <label class="required">分配给</label>
              <select v-model="newTask.assigneeId" class="form-select">
                <option value="">请选择用户</option>
                <option v-for="user in userList" :key="user.id" :value="user.id">
                  {{ user.realName || user.username }}
                </option>
              </select>
            </div>
            <div class="form-item">
              <label>任务来源</label>
              <input 
                type="text" 
                v-model="newTask.source" 
                placeholder="请输入任务来源"
                class="form-input"
              />
            </div>
            <div class="form-item">
              <label class="required">截止时间</label>
              <input 
                type="datetime-local" 
                v-model="newTask.deadline" 
                class="form-input"
              />
            </div>
            <div class="form-item">
              <label>办理要求</label>
              <textarea 
                v-model="newTask.requirements" 
                placeholder="请输入办理要求"
                class="form-textarea"
                rows="3"
              ></textarea>
            </div>
            <div class="form-item">
              <label>附件</label>
              <div class="upload-section">
                <div class="upload-area" @click="triggerFileInput">
                  <input 
                    ref="fileInputRef"
                    type="file" 
                    multiple 
                    style="display: none"
                    @change="handleFileSelect"
                  />
                  <div class="upload-content">
                    <span class="upload-icon">📎</span>
                    <span class="upload-text">点击选择文件或拖拽文件到此处</span>
                  </div>
                  <div class="upload-tip">支持上传各种格式文件，单个文件不超过 50MB</div>
                </div>
                <div v-if="selectedFiles.length > 0" class="file-list">
                  <div v-for="(file, index) in selectedFiles" :key="index" class="file-item">
                    <span class="file-name">{{ file.name }}</span>
                    <span class="file-size">({{ formatFileSize(file.size) }})</span>
                    <button class="file-remove" @click="removeFile(index)">×</button>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <div class="modal-footer">
          <button class="btn-cancel" @click="closeCreateTaskModal">取消</button>
          <button class="btn-primary" @click="createTask" :disabled="uploading">
            {{ uploading ? '上传中...' : '发布任务' }}
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { taskAPI, userAPI } from '@/api';
import request from '@/utils/request';
import { useNotificationStore } from '@/store/notification';

// 使用通知 store
const notificationStore = useNotificationStore();

// 筛选和搜索
const selectedType = ref('all');
const searchKeyword = ref('');
const selectedStatus = ref(null); // 选中的状态筛选：'pending'、'processing'、'completed' 或 null（显示全部未完成的）

// 分页
const currentPage = ref(1);
const pageSize = 10;
const totalPages = ref(1);

// 模态框
const showModal = ref(false);
const selectedTodo = ref(null);

// 完成任务相关
const showCompleteModal = ref(false);
const todoToComplete = ref(null);
const completionNotes = ref('');

// 发布任务相关
const showCreateModal = ref(false);
const userList = ref([]);
const newTask = ref({
  title: '',
  description: '',
  type: '',
  priority: 'medium',
  assigneeId: '',
  source: '',
  deadline: '',
  requirements: ''
});
const selectedFiles = ref([]);
const uploading = ref(false);
const fileInputRef = ref(null);

// 待办事项统计（三个状态）
const todoStats = ref({
  pending: 0,
  processing: 0,
  completed: 0
});

// 待办事项数据
const todos = ref([]);
const filteredTodos = ref([]);

// 加载状态
const loading = ref(false);

// 获取待办事项数据（使用后端分页）
const fetchTodos = async () => {
  loading.value = true;
  try {
    // 构建分页查询参数（后端页码从0开始，前端从1开始）
    const params = {
      page: currentPage.value - 1,
      size: pageSize,
      sortBy: 'deadline',
      sortDir: 'ASC'
    };
    
    // 添加筛选参数
    if (selectedStatus.value) {
      params.status = selectedStatus.value;
    }
    
    if (selectedType.value !== 'all') {
      params.type = selectedType.value;
    }
    
    if (searchKeyword.value) {
      params.keyword = searchKeyword.value;
    }
    
    // 使用分页查询接口
    const response = await taskAPI.getMyTasksPage(params);
    console.log('获取任务列表响应（分页）:', response);
    
    if (response && response.code === 200 && response.data) {
      const pageData = response.data;
      
      // 处理分页数据
      if (pageData.content && Array.isArray(pageData.content)) {
        todos.value = formatTasks(pageData.content);
      } else if (Array.isArray(pageData)) {
        // 兼容不同的返回格式
        todos.value = formatTasks(pageData);
      } else {
        todos.value = [];
      }
      
      // 更新分页信息
      if (pageData.totalElements !== undefined) {
        totalPages.value = Math.ceil(pageData.totalElements / pageSize);
      } else if (pageData.totalPages !== undefined) {
        totalPages.value = pageData.totalPages;
      } else {
        // 如果没有分页信息，使用前端计算
        totalPages.value = Math.ceil(todos.value.length / pageSize);
      }
      
      // 将当前页数据直接赋值给 filteredTodos（因为后端已经分页）
      filteredTodos.value = todos.value;
    } else {
      todos.value = [];
      filteredTodos.value = [];
      totalPages.value = 1;
    }

    // 获取统计信息
    const statsResponse = await taskAPI.getTaskStatistics();
    console.log('获取统计信息响应:', statsResponse);
    if (statsResponse && statsResponse.code === 200 && statsResponse.data) {
      todoStats.value = {
        pending: statsResponse.data.pending || 0,
        processing: statsResponse.data.processing || 0,
        completed: statsResponse.data.completed || 0
      };
    } else {
      // 如果统计接口失败，手动计算（需要单独查询所有数据）
      console.log('统计接口失败，尝试手动计算统计数据');
      // 注意：手动计算统计需要查询所有数据，可能会影响性能
      // 建议确保统计接口正常工作
      todoStats.value = {
        pending: 0,
        processing: 0,
        completed: 0
      };
    }
  } catch (error) {
    console.error('获取待办事项失败:', error);
    alert('获取待办事项失败，请稍后重试');
    // 使用空数组作为后备
    todos.value = [];
    filteredTodos.value = [];
    totalPages.value = 1;
  } finally {
    loading.value = false;
  }
};

// 格式化任务数据
const formatTasks = (taskList) => {
  return taskList.map(task => ({
    id: task.id,
    title: task.title,
    type: task.type,
    priority: task.priority,
    source: task.source || '系统',
    createTime: task.createdTime || '',
    deadline: task.deadline || '',
    description: task.description || '',
    requirements: task.requirements || '',
    attachments: task.attachments ? (typeof task.attachments === 'string' ? JSON.parse(task.attachments) : task.attachments) : [],
    status: task.status || 'pending'
  }));
};


// 筛选待办事项（重新获取数据，因为筛选在后端进行）
const filterTodos = async () => {
  // 重置到第一页
  currentPage.value = 1;
  // 重新获取数据（筛选参数会在 fetchTodos 中使用）
  await fetchTodos();
};

// 按状态筛选（点击统计卡片）
const filterByStatus = async (status) => {
  // 如果点击的是当前已选中的状态，则取消筛选（显示全部）
  if (selectedStatus.value === status) {
    selectedStatus.value = null;
  } else {
    selectedStatus.value = status;
  }
  
  // 重置页码
  currentPage.value = 1;
  
  // 重新获取数据
  await fetchTodos();
};

// 显示发布任务模态框
const showCreateTaskModal = async () => {
  // 重置表单
  newTask.value = {
    title: '',
    description: '',
    type: '',
        priority: 'medium',
    assigneeId: '',
    source: '',
    deadline: '',
    requirements: ''
  };
  selectedFiles.value = [];
  
  // 获取用户列表
  try {
    const response = await userAPI.getUsers({ size: 1000 });
    if (response && response.code === 200 && Array.isArray(response.data)) {
      userList.value = response.data;
    } else if (response && Array.isArray(response)) {
      userList.value = response;
    } else {
      userList.value = [];
    }
  } catch (error) {
    console.error('获取用户列表失败:', error);
    userList.value = [];
  }
  
  showCreateModal.value = true;
};

// 关闭发布任务模态框
const closeCreateTaskModal = () => {
  showCreateModal.value = false;
};

// 触发文件选择
const triggerFileInput = () => {
  if (fileInputRef.value) {
    fileInputRef.value.click();
  }
};

// 处理文件选择
const handleFileSelect = (event) => {
  const files = Array.from(event.target.files || []);
  // 验证文件大小（50MB）
  const maxSize = 50 * 1024 * 1024;
  const validFiles = files.filter(file => {
    if (file.size > maxSize) {
      alert(`文件 ${file.name} 超过 50MB 限制，已跳过`);
      return false;
    }
    return true;
  });
  
  selectedFiles.value = [...selectedFiles.value, ...validFiles];
  
  // 清空input，允许选择相同文件
  if (fileInputRef.value) {
    fileInputRef.value.value = '';
  }
};

// 移除文件
const removeFile = (index) => {
  selectedFiles.value.splice(index, 1);
};

// 格式化文件大小
const formatFileSize = (bytes) => {
  if (bytes === 0) return '0 Bytes';
  const k = 1024;
  const sizes = ['Bytes', 'KB', 'MB', 'GB'];
  const i = Math.floor(Math.log(bytes) / Math.log(k));
  return Math.round(bytes / Math.pow(k, i) * 100) / 100 + ' ' + sizes[i];
};

// 上传文件
const uploadFiles = async () => {
  if (selectedFiles.value.length === 0) {
    return [];
  }
  
  uploading.value = true;
  const uploadedAttachments = [];
  
  try {
    for (const file of selectedFiles.value) {
      const formData = new FormData();
      formData.append('file', file);
      formData.append('authority', 'all'); // 使用'all'作为权限，可以根据需要调整
      
      const response = await request({
        url: '/uploadFile/upload',
        method: 'post',
        data: formData,
        headers: {
          'Content-Type': 'multipart/form-data'
        }
      });
      
      if (response && response.code === 200) {
        // 后端返回UploadFile对象，包含id、name、address等信息
        const fileData = response.data;
        if (fileData && fileData.id) {
          // 构建附件信息，使用文件ID构建下载/预览URL
          uploadedAttachments.push({
            id: fileData.id,
            name: fileData.name || file.name,
            url: `/uploadFile/${fileData.id}/download`, // 下载链接
            previewUrl: `/uploadFile/${fileData.id}/preview`, // 预览链接
            address: fileData.address, // 文件路径
            size: file.size
          });
        } else {
          // 兼容旧版本，如果返回的不是文件对象
          uploadedAttachments.push({
            name: file.name,
            url: '#',
            size: file.size
          });
        }
      } else {
        console.warn(`文件 ${file.name} 上传失败`);
      }
    }
  } catch (error) {
    console.error('上传文件失败:', error);
    throw error;
  } finally {
    uploading.value = false;
  }
  
  return uploadedAttachments;
};

// 创建任务
const createTask = async () => {
  // 验证必填字段
  if (!newTask.value.title || !newTask.value.type || !newTask.value.assigneeId || !newTask.value.deadline) {
    alert('请填写所有必填字段');
    return;
  }
  
  try {
    // 先上传附件
    let attachments = [];
    if (selectedFiles.value.length > 0) {
      try {
        attachments = await uploadFiles();
      } catch (error) {
        alert('附件上传失败，是否继续创建任务？');
        if (!confirm('附件上传失败，是否继续创建任务（不包含附件）？')) {
          return;
        }
      }
    }
    
    // 格式化截止时间
    const deadlineStr = newTask.value.deadline;
    const deadline = deadlineStr.includes('T') ? deadlineStr.replace('T', ' ') : deadlineStr;
    
    const taskData = {
      title: newTask.value.title,
      description: newTask.value.description || null,
      type: newTask.value.type,
      priority: newTask.value.priority,
      assigneeId: parseInt(newTask.value.assigneeId),
      source: newTask.value.source || null,
      deadline: deadline + ':00',
      requirements: newTask.value.requirements || null,
      status: 'pending',
      attachments: attachments.length > 0 ? JSON.stringify(attachments) : null
    };
    
    const response = await taskAPI.createTask(taskData);
    if (response && response.code === 200) {
      // 通知已由后端自动创建，前端不需要手动添加
      // 只需要刷新通知列表即可
      await notificationStore.loadNotifications();
      await notificationStore.loadUnreadCount();
      
      alert('任务发布成功');
      closeCreateTaskModal();
      // 刷新任务列表
      await fetchTodos();
    } else {
      alert(response?.message || '任务发布失败，请稍后重试');
    }
  } catch (error) {
    console.error('发布任务失败:', error);
    alert('任务发布失败，请稍后重试');
  }
};

// 切换页码
const changePage = async (page) => {
  currentPage.value = page;
  // 重新获取对应页的数据
  await fetchTodos();
};

// 获取待办事项类型文本
const getTypeText = (type) => {
  const typeMap = {
    'approval': '审批事项',
    'meeting': '会议安排',
    'visit': '走访任务',
    'report': '报表填报',
    'other': '其他事项'
  };
  return typeMap[type] || '其他事项';
};

// 获取优先级文本
const getPriorityText = (priority) => {
  const priorityMap = {
    'high': '高',
    'medium': '中',
    'low': '低'
  };
  return priorityMap[priority] || '中';
};

// 获取待办事项样式类
const getTodoClass = (todo) => {
  const classes = [];
  
  // 判断是否逾期
  if (isOverdue(todo)) {
    classes.push('overdue');
  }
  
  // 判断是否今日到期
  const today = new Date();
  today.setHours(0, 0, 0, 0);
  const tomorrow = new Date(today);
  tomorrow.setDate(tomorrow.getDate() + 1);
  
  const deadlineDate = new Date(todo.deadline);
  if (deadlineDate >= today && deadlineDate < tomorrow) {
    classes.push('today');
  }
  
  return classes;
};

// 判断是否逾期
const isOverdue = (todo) => {
  const now = new Date();
  const deadlineDate = new Date(todo.deadline);
  return deadlineDate < now;
};

// 查看待办事项详情
const viewTodoDetail = (todoId) => {
  const todo = todos.value.find(item => item.id === todoId);
  if (todo) {
    selectedTodo.value = todo;
    showModal.value = true;
  }
};

// 办理待办事项（更新状态为处理中）
const handleSelectedTodo = async () => {
  if (selectedTodo.value) {
    try {
      // 将任务状态更新为处理中
      await taskAPI.updateTask(selectedTodo.value.id, {
        status: 'processing'
      });
      alert(`任务状态已更新为处理中: ${selectedTodo.value.title}`);
    closeModal();
      // 刷新列表
      fetchTodos();
    } catch (error) {
      console.error('办理任务失败:', error);
      alert('办理任务失败，请稍后重试');
    }
  }
};

// 办理任务（列表中的办理按钮）
const handleTodoDirectly = async (todoId) => {
  const todo = todos.value.find(item => item.id === todoId);
  if (todo) {
    try {
      // 将任务状态更新为处理中
      await taskAPI.updateTask(todoId, {
        status: 'processing'
      });
      alert(`任务状态已更新为处理中: ${todo.title}`);
      // 刷新列表
      fetchTodos();
    } catch (error) {
      console.error('办理任务失败:', error);
      alert('办理任务失败，请稍后重试');
    }
  }
};

// 下载附件
const downloadAttachment = (attachment) => {
  console.log('下载附件:', attachment.name);
  // 实际应用中这里应该处理附件下载逻辑
  alert(`开始下载: ${attachment.name}`);
};

// 关闭模态框
const closeModal = () => {
  showModal.value = false;
  selectedTodo.value = null;
};

// 完成待办事项（列表中的快速完成）
const completeTodo = async (todoId) => {
  const todo = todos.value.find(item => item.id === todoId);
  if (todo) {
    todoToComplete.value = todo;
    completionNotes.value = '';
    showCompleteModal.value = true;
  }
};

// 显示完成对话框（详情模态框中的完成按钮）
const showCompleteDialog = () => {
  if (selectedTodo.value) {
    todoToComplete.value = selectedTodo.value;
    completionNotes.value = '';
    showCompleteModal.value = true;
  }
};

// 确认完成任务
const confirmComplete = async () => {
  if (!todoToComplete.value) return;
  
  try {
    await taskAPI.completeTask(todoToComplete.value.id, completionNotes.value || null);
    alert('任务已标记为已完成');
    closeCompleteModal();
    closeModal(); // 如果详情模态框是打开的，也关闭它
    // 刷新列表
    fetchTodos();
  } catch (error) {
    console.error('完成任务失败:', error);
    alert('完成任务失败，请稍后重试');
  }
};

// 删除任务（从列表）
const deleteTodo = async (todoId) => {
  const todo = todos.value.find(item => item.id === todoId);
  if (!todo) return;
  
  // 确认删除
  if (!confirm(`确定要删除任务"${todo.title}"吗？删除后无法恢复。`)) {
    return;
  }
  
  try {
    const response = await taskAPI.deleteTask(todoId);
    if (response && response.code === 200) {
      alert('任务删除成功');
      // 刷新列表
      await fetchTodos();
    } else {
      alert(response?.message || '删除任务失败，请稍后重试');
    }
  } catch (error) {
    console.error('删除任务失败:', error);
    alert('删除任务失败，请稍后重试');
  }
};

// 删除任务（从详情模态框）
const deleteSelectedTodo = async () => {
  if (!selectedTodo.value) return;
  
  // 确认删除
  if (!confirm(`确定要删除任务"${selectedTodo.value.title}"吗？删除后无法恢复。`)) {
    return;
  }
  
  try {
    const response = await taskAPI.deleteTask(selectedTodo.value.id);
    if (response && response.code === 200) {
      alert('任务删除成功');
      closeModal();
      // 刷新列表
      await fetchTodos();
    } else {
      alert(response?.message || '删除任务失败，请稍后重试');
    }
  } catch (error) {
    console.error('删除任务失败:', error);
    alert('删除任务失败，请稍后重试');
  }
};

// 关闭完成对话框
const closeCompleteModal = () => {
  showCompleteModal.value = false;
  todoToComplete.value = null;
  completionNotes.value = '';
};

// 生命周期钩子
onMounted(() => {
  fetchTodos();
});
</script>

<style scoped>
/* 面包屑导航 */
.breadcrumb-container {
  background-color: #fff;
  padding: 10px 0;
  border-bottom: 1px solid #e0e0e0;
  margin-bottom: 20px;
}

.breadcrumb {
  font-size: 14px;
  color: #666;
}

.breadcrumb a {
  color: #666;
  text-decoration: none;
}

.breadcrumb a:hover {
  color: #0e5bae;
}

.breadcrumb .separator {
  margin: 0 5px;
}

.breadcrumb .current {
  color: #0e5bae;
}

/* 主要内容区域 */
.main-content {
  padding: 20px 0 40px;
}

.container {
  width: 100%;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 15px;
}

.content-wrapper {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
}

/* 页面标题和操作区域 */
.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid #eaeaea;
}

.page-title {
  font-size: 24px;
  color: #333;
  margin: 0;
  position: relative;
  padding-left: 15px;
}

.page-title::before {
  content: "";
  position: absolute;
  left: 0;
  top: 50%;
  transform: translateY(-50%);
  width: 5px;
  height: 20px;
  background-color: #0e5bae;
  border-radius: 2px;
}

.header-actions {
  display: flex;
  align-items: center;
  gap: 15px;
}

.filter-dropdown select {
  height: 36px;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 0 10px;
  font-size: 14px;
  min-width: 120px;
}

.search-box {
  display: flex;
  align-items: center;
}

.search-box input {
  width: 200px;
  height: 36px;
  border: 1px solid #ddd;
  border-right: none;
  padding: 0 10px;
  border-radius: 4px 0 0 4px;
  font-size: 14px;
}

.search-btn {
  width: 36px;
  height: 36px;
  background-color: #0e5bae;
  border: none;
  border-radius: 0 4px 4px 0;
  cursor: pointer;
  display: flex;
  justify-content: center;
  align-items: center;
}

.search-icon {
  display: inline-block;
  width: 16px;
  height: 16px;
  background-color: transparent;
  border: 2px solid #fff;
  border-radius: 50%;
  position: relative;
}

.search-icon::after {
  content: "";
  position: absolute;
  width: 2px;
  height: 8px;
  background-color: #fff;
  bottom: -6px;
  right: -2px;
  transform: rotate(45deg);
}

/* 待办事项统计 */
.todo-stats {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
  margin-bottom: 20px;
}

.stat-card {
  background-color: #f9f9f9;
  border-radius: 4px;
  padding: 15px;
  text-align: center;
  border-top: 3px solid #0e5bae;
  cursor: pointer;
  transition: all 0.3s;
  user-select: none;
}

.stat-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  background-color: #fff;
}

.stat-card.active {
  background-color: #fff;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
  border-top-width: 4px;
  font-weight: bold;
}

.stat-card.pending {
  border-top-color: #1890ff;
}

.stat-card.processing {
  border-top-color: #fa8c16;
}

.stat-card.completed {
  border-top-color: #52c41a;
}

.stat-value {
  font-size: 28px;
  font-weight: bold;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 14px;
  color: #666;
}

/* 待办事项列表 */
.todo-list-container {
  margin-bottom: 20px;
  min-height: 400px;
}

.todo-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.todo-item {
  display: flex;
  background-color: #f9f9f9;
  border-radius: 4px;
  overflow: hidden;
  transition: transform 0.3s, box-shadow 0.3s;
}

.todo-item:hover {
  transform: translateY(-3px);
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.1);
}

.todo-item.overdue {
  border: 1px solid #ffccc7;
  background-color: #fff1f0;
}

.todo-item.today {
  border: 1px solid #ffe7ba;
  background-color: #fff7e6;
}

.todo-priority {
  width: 4px;
  flex-shrink: 0;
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

.todo-content {
  flex: 1;
  padding: 15px;
}

.todo-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 10px;
}

.todo-meta {
  display: flex;
  flex-wrap: wrap;
  gap: 15px;
  margin-bottom: 10px;
  font-size: 12px;
  color: #666;
}

.todo-type {
  padding: 2px 8px;
  border-radius: 10px;
  background-color: #e6f7ff;
  color: #1890ff;
}

.type-approval {
  background-color: #e6f7ff;
  color: #1890ff;
}

.type-meeting {
  background-color: #f6ffed;
  color: #52c41a;
}

.type-visit {
  background-color: #fff7e6;
  color: #fa8c16;
}

.type-report {
  background-color: #f9f0ff;
  color: #722ed1;
}

.type-other {
  background-color: #f5f5f5;
  color: #666;
}

.todo-description {
  font-size: 14px;
  color: #333;
  line-height: 1.5;
}

.todo-actions {
  display: flex;
  flex-direction: column;
  justify-content: center;
  gap: 10px;
  padding: 15px;
  background-color: #f0f0f0;
}

.btn-view, .btn-handle {
  padding: 8px 15px;
  border-radius: 4px;
  font-size: 14px;
  cursor: pointer;
  text-align: center;
  min-width: 80px;
}

.btn-view {
  background-color: transparent;
  border: 1px solid #0e5bae;
  color: #0e5bae;
}

.btn-handle {
  background-color: #0e5bae;
  border: none;
  color: #fff;
}

.btn-complete {
  padding: 8px 15px;
  border-radius: 4px;
  font-size: 14px;
  cursor: pointer;
  text-align: center;
  min-width: 80px;
  background-color: #52c41a;
  border: none;
  color: #fff;
}

.btn-complete:hover {
  background-color: #73d13d;
}

.status-completed {
  padding: 8px 15px;
  border-radius: 4px;
  font-size: 14px;
  color: #52c41a;
  background-color: #f6ffed;
  border: 1px solid #b7eb8f;
}

.btn-complete-modal {
  padding: 8px 15px;
  background-color: #52c41a;
  border: none;
  color: #fff;
  border-radius: 4px;
  cursor: pointer;
  margin-left: 10px;
}

.btn-complete-modal:hover {
  background-color: #73d13d;
}

.status-completed-text {
  padding: 8px 15px;
  color: #52c41a;
  font-weight: bold;
}

.status-processing {
  padding: 8px 15px;
  border-radius: 4px;
  font-size: 14px;
  color: #fa8c16;
  background-color: #fff7e6;
  border: 1px solid #ffd591;
}

.status-processing-text {
  padding: 8px 15px;
  color: #fa8c16;
  font-weight: bold;
}

.complete-modal {
  max-width: 500px;
}

.complete-form {
  padding: 10px 0;
}

.form-item {
  margin-bottom: 20px;
}

.form-item label {
  display: block;
  font-size: 14px;
  color: #666;
  margin-bottom: 8px;
  font-weight: 500;
}

.task-title-display {
  padding: 10px;
  background-color: #f5f5f5;
  border-radius: 4px;
  font-size: 16px;
  color: #333;
}

.completion-notes-input {
  width: 100%;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
  font-family: inherit;
  resize: vertical;
  box-sizing: border-box;
}

.completion-notes-input:focus {
  outline: none;
  border-color: #0e5bae;
  box-shadow: 0 0 0 2px rgba(14, 91, 174, 0.1);
}

.btn-complete-confirm {
  padding: 8px 15px;
  background-color: #52c41a;
  border: none;
  color: #fff;
  border-radius: 4px;
  cursor: pointer;
}

.btn-complete-confirm:hover {
  background-color: #73d13d;
}

.btn-delete {
  padding: 8px 15px;
  border-radius: 4px;
  font-size: 14px;
  cursor: pointer;
  text-align: center;
  min-width: 80px;
  background-color: #ff4d4f;
  border: none;
  color: #fff;
}

.btn-delete:hover {
  background-color: #ff7875;
}

.btn-publish {
  padding: 8px 20px;
  background-color: #1890ff;
  border: none;
  color: #fff;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
  margin-right: 10px;
}

.btn-publish:hover {
  background-color: #40a9ff;
}

.create-task-modal {
  max-width: 600px;
  max-height: 90vh;
  overflow-y: auto;
}

.create-task-form {
  padding: 10px 0;
}

.form-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 15px;
}

.form-item {
  margin-bottom: 15px;
}

.form-item label {
  display: block;
  margin-bottom: 5px;
  font-weight: 500;
  color: #333;
}

.form-item label.required::after {
  content: '*';
  color: #f5222d;
  margin-left: 4px;
}

.form-input,
.form-select,
.form-textarea {
  width: 100%;
  padding: 8px 12px;
  border: 1px solid #d9d9d9;
  border-radius: 4px;
  font-size: 14px;
  transition: border-color 0.3s;
  box-sizing: border-box;
}

.form-input:focus,
.form-select:focus,
.form-textarea:focus {
  outline: none;
  border-color: #40a9ff;
}

.form-textarea {
  resize: vertical;
  min-height: 80px;
}

.upload-section {
  width: 100%;
}

.upload-area {
  border: 2px dashed #d9d9d9;
  border-radius: 4px;
  padding: 20px;
  text-align: center;
  cursor: pointer;
  transition: all 0.3s;
  background-color: #fafafa;
}

.upload-area:hover {
  border-color: #40a9ff;
  background-color: #f0f9ff;
}

.upload-content {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8px;
}

.upload-icon {
  font-size: 24px;
}

.upload-text {
  color: #666;
  font-size: 14px;
}

.upload-tip {
  margin-top: 8px;
  font-size: 12px;
  color: #999;
}

.file-list {
  margin-top: 15px;
  padding: 10px;
  background-color: #f5f5f5;
  border-radius: 4px;
  max-height: 200px;
  overflow-y: auto;
}

.file-item {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 8px;
  background-color: #fff;
  border-radius: 4px;
  margin-bottom: 8px;
}

.file-item:last-child {
  margin-bottom: 0;
}

.file-name {
  flex: 1;
  font-size: 14px;
  color: #333;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.file-size {
  font-size: 12px;
  color: #999;
}

.file-remove {
  width: 20px;
  height: 20px;
  border: none;
  background-color: #ff4d4f;
  color: #fff;
  border-radius: 50%;
  cursor: pointer;
  font-size: 16px;
  line-height: 1;
  padding: 0;
  display: flex;
  align-items: center;
  justify-content: center;
}

.file-remove:hover {
  background-color: #ff7875;
}

/* 空状态 */
.empty-state {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 50px 20px;
  text-align: center;
}

.empty-icon {
  font-size: 48px;
  margin-bottom: 15px;
  color: #ccc;
}

.empty-text {
  font-size: 18px;
  color: #666;
  margin-bottom: 10px;
}

.empty-hint {
  font-size: 14px;
  color: #999;
}

/* 分页 */
.pagination {
  display: flex;
  justify-content: center;
  align-items: center;
  margin-top: 30px;
}

.page-btn {
  padding: 8px 15px;
  border: 1px solid #ddd;
  background-color: #fff;
  color: #333;
  cursor: pointer;
  border-radius: 4px;
}

.page-btn:disabled {
  color: #ccc;
  cursor: not-allowed;
}

.page-numbers {
  display: flex;
  margin: 0 10px;
}

.page-number {
  width: 36px;
  height: 36px;
  display: flex;
  justify-content: center;
  align-items: center;
  border: 1px solid #ddd;
  background-color: #fff;
  margin: 0 5px;
  cursor: pointer;
  border-radius: 4px;
}

.page-number.active {
  background-color: #0e5bae;
  color: #fff;
  border-color: #0e5bae;
}

/* 模态框 */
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
  width: 90%;
  max-width: 700px;
  max-height: 90vh;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 20px;
  background-color: #0e5bae;
  color: #fff;
}

.modal-title {
  font-size: 18px;
  margin: 0;
}

.modal-close {
  background: none;
  border: none;
  color: #fff;
  font-size: 24px;
  cursor: pointer;
}

.modal-body {
  padding: 20px;
  overflow-y: auto;
  max-height: calc(90vh - 130px);
}

.modal-footer {
  padding: 15px 20px;
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  border-top: 1px solid #eee;
}

.btn-cancel {
  padding: 8px 15px;
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  color: #333;
  border-radius: 4px;
  cursor: pointer;
}

.btn-primary {
  padding: 8px 15px;
  background-color: #0e5bae;
  border: none;
  color: #fff;
  border-radius: 4px;
  cursor: pointer;
}

/* 待办详情样式 */
.todo-detail {
  color: #333;
}

.detail-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid #eee;
}

.detail-title {
  font-size: 20px;
  font-weight: bold;
}

.detail-info {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 15px;
  margin-bottom: 20px;
}

.info-item {
  display: flex;
  flex-direction: column;
}

.info-label {
  font-size: 14px;
  color: #666;
  margin-bottom: 5px;
}

.info-value {
  font-size: 16px;
}

.priority-tag {
  display: inline-block;
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 14px;
  color: #fff;
  text-align: center;
  width: fit-content;
}

.overdue-text {
  color: #f5222d;
}

.detail-section {
  margin-bottom: 20px;
}

.section-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 10px;
  padding-left: 10px;
  border-left: 3px solid #0e5bae;
}

.section-content {
  line-height: 1.6;
}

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

.attachment-icon::before {
  content: "📎";
  margin-right: 10px;
}

.attachment-name {
  flex: 1;
}

.attachment-download {
  padding: 5px 10px;
  background-color: transparent;
  border: 1px solid #0e5bae;
  color: #0e5bae;
  border-radius: 4px;
  cursor: pointer;
}

.no-attachments {
  color: #999;
  font-style: italic;
}

/* 页脚 */
.footer {
  background-color: #333;
  color: #fff;
  padding: 20px 0;
  text-align: center;
  font-size: 14px;
  margin-top: 40px;
}

.footer-content p {
  margin: 0;
}

/* 响应式设计 */
@media (max-width: 992px) {
  .todo-stats {
    grid-template-columns: repeat(2, 1fr);
    gap: 15px;
  }
  
  .detail-info {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .page-header {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .header-actions {
    margin-top: 15px;
    width: 100%;
  }
  
  .filter-dropdown, .search-box {
    width: 100%;
  }
  
  .search-box input {
    width: 100%;
  }
  
  .todo-item {
    flex-direction: column;
  }
  
  .todo-priority {
    width: 100%;
    height: 4px;
  }
  
  .todo-actions {
    flex-direction: row;
    justify-content: flex-end;
  }
}

@media (max-width: 576px) {
  .todo-stats {
    grid-template-columns: 1fr;
  }
  
  .header-actions {
    flex-direction: column;
    gap: 10px;
  }
  
  .page-numbers {
    display: none;
  }
}
</style>