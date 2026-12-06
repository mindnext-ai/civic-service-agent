<template>
<div class="party-activity-page">
  <!-- 页面标题和操作按钮 -->
  <div class="page-header">
    <h2 class="page-title">组织活动</h2>
    <div class="header-actions">
      <button class="add-btn" @click="openAddDialog">
        <i class="add-icon">➕</i> 新增活动
      </button>
      <button class="export-btn" @click="exportActivityData">
        <i class="export-icon">📊</i> 导出数据
      </button>
      <button class="print-btn" @click="printActivityList">
        <i class="print-icon">🖨️</i> 打印记录
      </button>
    </div>
  </div>

  <!-- 活动统计信息 -->
  <div class="stats-overview">
    <div class="stats-card">
      <div class="stats-icon" style="background: #e3f2fd;">
        <span style="font-size: 24px; color: #1976d2;">📅</span>
      </div>
      <div class="stats-content">
        <div class="stats-value">{{ activityStats.thisYear }}</div>
        <div class="stats-label">本年度活动数</div>
      </div>
      <div class="stats-trend" :class="activityStats.yearTrend > 0 ? 'up' : 'down'">
        {{ activityStats.yearTrend > 0 ? '↑' : '↓' }} {{ Math.abs(activityStats.yearTrend) }}%
      </div>
    </div>
    
    <div class="stats-card">
      <div class="stats-icon" style="background: #f3e5f5;">
        <span style="font-size: 24px; color: #7b1fa2;">🔍</span>
      </div>
      <div class="stats-content">
        <div class="stats-value">{{ activityStats.nextActivity }}</div>
        <div class="stats-label">近期活动</div>
      </div>
      <div class="stats-date">{{ activityStats.nextActivityDate }}</div>
    </div>
    
    <div class="stats-card">
      <div class="stats-icon" style="background: #e8f5e9;">
        <span style="font-size: 24px; color: #388e3c;">✅</span>
      </div>
      <div class="stats-content">
        <div class="stats-value">{{ activityStats.completionRate }}%</div>
        <div class="stats-label">计划完成率</div>
      </div>
      <div class="stats-detail">已完成 {{ activityStats.completed }}/{{ activityStats.planned }}</div>
    </div>
  </div>

  <!-- 活动分类统计 -->
  <div class="category-stats">
    <div class="section-header">
      <h3 class="section-title">活动分类统计</h3>
      <div class="year-selector">
        <select v-model="selectedYear" @change="updateCategoryStats">
          <option value="2025">2025年</option>
          <option value="2024">2024年</option>
          <option value="2023">2023年</option>
        </select>
      </div>
    </div>
    <div class="category-chart">
      <div v-for="(category, index) in activityCategories" :key="index" class="category-bar">
        <div class="category-name">{{ category.name }}</div>
        <div class="category-bar-wrapper">
          <div class="category-progress" :style="{ width: `${category.percentage}%`, backgroundColor: category.color }"></div>
        </div>
        <div class="category-count">{{ category.count }}次</div>
        <div class="category-percentage">{{ category.percentage }}%</div>
      </div>
    </div>
  </div>

  <!-- 活动列表筛选器 -->
  <div class="filter-container">
    <div class="filter-group">
      <label>活动状态:</label>
      <select v-model="filters.status" @change="loadActivities">
        <option value="all">全部</option>
        <option value="upcoming">即将开展</option>
        <option value="ongoing">进行中</option>
        <option value="completed">已完成</option>
        <option value="canceled">已取消</option>
      </select>
    </div>
    <div class="filter-group">
      <label>活动类型:</label>
      <select v-model="filters.category" @change="loadActivities">
        <option value="all">全部</option>
        <option value="思想教育">思想教育</option>
        <option value="组织生活">组织生活</option>
        <option value="党课学习">党课学习</option>
        <option value="志愿服务">志愿服务</option>
        <option value="主题党日">主题党日</option>
        <option value="民主评议">民主评议</option>
      </select>
    </div>
    <div class="filter-group">
      <label>活动地点:</label>
      <select v-model="filters.location" @change="loadActivities">
        <option value="all">全部</option>
        <option value="村委会">村委会</option>
        <option value="党员活动室">党员活动室</option>
        <option value="村文化广场">村文化广场</option>
        <option value="其他">其他</option>
      </select>
    </div>
    <div class="filter-group">
      <label>时间范围:</label>
      <input 
        type="date" 
        v-model="filters.startDate" 
        :max="filters.endDate" 
        class="date-input"
        @change="loadActivities"
      />
      <span>至</span>
      <input 
        type="date" 
        v-model="filters.endDate" 
        :min="filters.startDate" 
        class="date-input"
        @change="loadActivities"
      />
    </div>
    <button class="reset-btn" @click="resetFilters">重置筛选</button>
  </div>

  <!-- 活动列表 -->
  <div class="table-container">
    <div v-if="loading" class="no-data">
      加载中...
    </div>
    <div v-else-if="displayedActivities.length === 0" class="no-data">
      没有找到符合条件的活动
    </div>
    
    <table v-else class="data-table">
      <thead>
        <tr>
          <th>活动标题</th>
          <th>活动分类</th>
          <th>开始时间</th>
          <th>活动地点</th>
          <th>负责人</th>
          <th>状态</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="(activity, index) in displayedActivities" :key="activity.id || index">
          <td>
            <div class="title-cell">{{ activity.title }}</div>
          </td>
          <td>
            <span class="category-badge" :style="{ backgroundColor: getCategoryColor(activity.category) }">
              {{ activity.category }}
            </span>
          </td>
          <td>
            <div class="time-cell">
              <div>{{ activity.startDate }}</div>
              <div class="time-small">{{ activity.startTime }} - {{ activity.endTime }}</div>
            </div>
          </td>
          <td>{{ activity.location }}</td>
          <td>{{ activity.organizer }}</td>
          <td>
            <span class="status-badge" :class="activity.status">
              {{ getStatusText(activity.status) }}
            </span>
          </td>
          <td>
            <div class="action-buttons">
              <button class="btn-link" @click="viewActivityDetail(activity)">详情</button>
              <button class="btn-link" @click="editActivity(activity)" v-if="activity.status !== 'completed' && activity.status !== 'canceled'">编辑</button>
              <button class="btn-link" @click="confirmCancelActivity(activity)" v-if="activity.status === 'upcoming' || activity.status === 'ongoing'">取消</button>
              <button class="btn-link" @click="completeActivity(activity)" v-if="activity.status === 'ongoing'">完成</button>
            </div>
          </td>
        </tr>
      </tbody>
    </table>
  </div>

  <!-- 分页控件 -->
  <div class="pagination" v-if="total > pageSize">
    <button 
      class="pagination-btn" 
      :disabled="currentPage === 1" 
      @click="changePage(currentPage - 1)"
    >上一页</button>
    <div class="page-numbers">
      <button 
        v-for="page in totalPages" 
        :key="page" 
        class="page-number" 
        :class="{ active: currentPage === page }"
        @click="changePage(page)"
      >{{ page }}</button>
    </div>
    <button 
      class="pagination-btn" 
      :disabled="currentPage === totalPages" 
      @click="changePage(currentPage + 1)"
    >下一页</button>
    <span class="pagination-info">共 {{ total }} 条记录，每页 {{ pageSize }} 条</span>
  </div>

  <!-- 活动详情模态框 -->
  <div class="modal" v-if="showDetailModal">
    <div class="modal-content detail-modal">
      <div class="modal-header">
        <h3>活动详情</h3>
        <button class="close-btn" @click="showDetailModal = false">×</button>
      </div>
      <div class="modal-body">
        <div class="activity-detail" v-if="selectedActivity">
          <div class="detail-header">
            <div class="detail-title-section">
              <div class="detail-status" :class="selectedActivity.status">
                {{ getStatusText(selectedActivity.status) }}
              </div>
              <h3 class="detail-title">{{ selectedActivity.title }}</h3>
              <div class="detail-category" :style="{ backgroundColor: getCategoryColor(selectedActivity.category) }">
                {{ selectedActivity.category }}
              </div>
            </div>
            <div class="detail-organizer">
              主办方: {{ selectedActivity.organizer }}
            </div>
          </div>
          
          <div class="detail-info-grid">
            <div class="detail-info-item">
              <div class="info-icon">🕒</div>
              <div class="info-content">
                <div class="info-label">活动时间</div>
                <div class="info-value">
                  {{ selectedActivity.startDate }} {{ selectedActivity.startTime }} - {{ selectedActivity.endTime }}
                </div>
              </div>
            </div>
            
            <div class="detail-info-item">
              <div class="info-icon">📍</div>
              <div class="info-content">
                <div class="info-label">活动地点</div>
                <div class="info-value">{{ selectedActivity.location }}</div>
              </div>
            </div>
            
            <div class="detail-info-item">
              <div class="info-icon">📝</div>
              <div class="info-content">
                <div class="info-label">发布日期</div>
                <div class="info-value">{{ selectedActivity.publishDate }}</div>
              </div>
            </div>
          </div>
          
          <div class="detail-section">
            <h4>活动描述</h4>
            <div class="detail-description">
              {{ selectedActivity.description }}
            </div>
          </div>
          
          <div class="detail-section" v-if="selectedActivity.status === 'completed'">
            <h4>活动小结</h4>
            <div class="detail-summary">
              {{ selectedActivity.summary || '暂无活动小结' }}
            </div>
          </div>
          
          <div class="detail-section" v-if="selectedActivity.photos && selectedActivity.photos.length > 0">
            <h4>活动照片</h4>
            <div class="activity-photos">
              <div v-for="(photo, index) in selectedActivity.photos" :key="index" class="photo-item">
                <img :src="photo" alt="活动照片">
              </div>
            </div>
          </div>
        </div>
      </div>
      <div class="modal-footer">
        <button class="edit-btn wide-btn" @click="editActivity(selectedActivity)" v-if="selectedActivity && selectedActivity.status !== 'completed' && selectedActivity.status !== 'canceled'">
          编辑活动
        </button>
        <button class="cancel-btn" @click="showDetailModal = false">关闭</button>
      </div>
    </div>
  </div>

  <!-- 新增/编辑活动模态框 -->
  <div class="modal" v-if="showAddActivityModal || showEditModal">
    <div class="modal-content edit-modal">
      <div class="modal-header">
        <h3>{{ showEditModal ? '编辑活动信息' : '新增活动' }}</h3>
        <button class="close-btn" @click="closeEditModal">×</button>
      </div>
      <div class="modal-body">
        <form class="activity-form" @submit.prevent="saveActivity">
          <div class="form-group">
            <label for="title">活动标题 <span class="required">*</span></label>
            <input type="text" id="title" v-model="activityForm.title" required>
          </div>
          
          <div class="form-row">
            <div class="form-group">
              <label for="category">活动类型 <span class="required">*</span></label>
              <select id="category" v-model="activityForm.category" required>
                <option value="思想教育">思想教育</option>
                <option value="组织生活">组织生活</option>
                <option value="党课学习">党课学习</option>
                <option value="志愿服务">志愿服务</option>
                <option value="主题党日">主题党日</option>
                <option value="民主评议">民主评议</option>
              </select>
            </div>
            
            <div class="form-group">
              <label for="location">活动地点 <span class="required">*</span></label>
              <select id="location" v-model="activityForm.location" required>
                <option value="村委会">村委会</option>
                <option value="党员活动室">党员活动室</option>
                <option value="村文化广场">村文化广场</option>
                <option value="其他">其他</option>
              </select>
            </div>
          </div>
          
          <div class="form-row">
            <div class="form-group">
              <label for="startDate">活动日期 <span class="required">*</span></label>
              <input type="date" id="startDate" v-model="activityForm.startDate" required>
            </div>
            
            <div class="form-group">
              <label for="startTime">开始时间 <span class="required">*</span></label>
              <input type="time" id="startTime" v-model="activityForm.startTime" required>
            </div>
            
            <div class="form-group">
              <label for="endTime">结束时间 <span class="required">*</span></label>
              <input type="time" id="endTime" v-model="activityForm.endTime" required>
            </div>
          </div>
          
          <div class="form-row">
            <div class="form-group">
              <label for="organizer">负责人 <span class="required">*</span></label>
              <input type="text" id="organizer" v-model="activityForm.organizer" required>
            </div>
            
            <div class="form-group" v-if="showEditModal">
              <label for="status">活动状态 <span class="required">*</span></label>
              <select id="status" v-model="activityForm.status" required>
                <option value="upcoming">即将开展</option>
                <option value="ongoing">进行中</option>
                <option value="completed">已完成</option>
                <option value="canceled">已取消</option>
              </select>
            </div>
          </div>
          
          <div class="form-group">
            <label for="description">活动描述 <span class="required">*</span></label>
            <textarea id="description" v-model="activityForm.description" rows="4" required></textarea>
          </div>
          
          <div class="form-actions">
            <button type="submit" class="submit-btn">{{ showEditModal ? '保存修改' : '添加活动' }}</button>
            <button type="button" class="cancel-btn" @click="closeEditModal">取消</button>
          </div>
        </form>
      </div>
    </div>
  </div>

  <!-- 取消活动确认模态框 -->
  <div class="modal" v-if="showCancelModal">
    <div class="modal-content cancel-modal">
      <div class="modal-header">
        <h3>取消活动</h3>
        <button class="close-btn" @click="showCancelModal = false">×</button>
      </div>
      <div class="modal-body">
        <p class="cancel-message">
          确定要取消活动 <span class="cancel-title">{{ selectedActivity ? selectedActivity.title : '' }}</span> 吗？
          取消后可以在已取消列表中查看，但不能恢复。
        </p>
        <div class="form-group">
          <label for="cancelReason">取消原因:</label>
          <textarea id="cancelReason" v-model="cancelReason" rows="3" placeholder="请输入取消原因..."></textarea>
        </div>
      </div>
      <div class="modal-footer">
        <button class="delete-confirm-btn" @click="cancelActivity">确定取消</button>
        <button class="cancel-btn" @click="showCancelModal = false">关闭</button>
      </div>
    </div>
  </div>

  <!-- 活动完成模态框 -->
  <div class="modal" v-if="showCompleteModal">
    <div class="modal-content complete-modal">
      <div class="modal-header">
        <h3>完成活动</h3>
        <button class="close-btn" @click="showCompleteModal = false">×</button>
      </div>
      <div class="modal-body">
        <p class="complete-message">
          确认活动 <span class="complete-title">{{ selectedActivity ? selectedActivity.title : '' }}</span> 已完成?
        </p>
        <div class="form-group">
          <label for="activitySummary">活动小结:</label>
          <textarea id="activitySummary" v-model="activitySummary" rows="5" placeholder="请输入活动小结..."></textarea>
        </div>
      </div>
      <div class="modal-footer">
        <button class="complete-confirm-btn" @click="finishActivity">确认完成并进入考勤</button>
        <button class="cancel-btn" @click="showCompleteModal = false">关闭</button>
      </div>
    </div>
  </div>
</div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { partyActivityAPI } from '@/api';

// 活动统计数据
const activityStats = ref({
  thisYear: 0,
  yearTrend: 0,
  avgAttendance: 0,
  attendanceTrend: 0,
  nextActivity: '',
  nextActivityDate: '',
  completionRate: 0,
  completed: 0,
  planned: 0
});

// 活动分类统计
const selectedYear = ref('2025');
const activityCategories = ref([
  { name: '思想教育', count: 0, percentage: 0, color: '#e74c3c' },
  { name: '组织生活', count: 0, percentage: 0, color: '#3498db' },
  { name: '党课学习', count: 0, percentage: 0, color: '#f39c12' },
  { name: '志愿服务', count: 0, percentage: 0, color: '#2ecc71' },
  { name: '主题党日', count: 0, percentage: 0, color: '#9b59b6' },
  { name: '民主评议', count: 0, percentage: 0, color: '#34495e' }
]);

// 更新分类统计
const updateCategoryStats = async () => {
  await loadActivities();
};

// 活动数据
const partyActivities = ref([]);
const tableData = ref([]);
const loading = ref(false);
const total = ref(0);

// 加载活动列表
const loadActivities = async () => {
  try {
    loading.value = true;
    const params = {
      page: currentPage.value,
      pageSize: pageSize.value,
      keyword: filters.value.keyword || undefined,
      category: filters.value.category !== 'all' ? filters.value.category : undefined,
      status: filters.value.status !== 'all' ? filters.value.status : undefined,
      location: filters.value.location !== 'all' ? filters.value.location : undefined,
      startDate: filters.value.startDate || undefined,
      endDate: filters.value.endDate || undefined
    };

    const response = await partyActivityAPI.getPartyActivityList(params);
    if (response.code === 200) {
      const data = response.data;
      tableData.value = (data.list || []).map(item => ({
        id: item.id,
        title: item.title,
        category: item.category,
        description: item.description,
        startDate: item.startDate,
        startTime: item.startTime,
        endTime: item.endTime,
        location: item.location,
        organizer: item.organizer,
        organizerPhone: item.organizerPhone,
        totalMembers: item.totalMembers || 0,
        status: item.status,
        publishDate: item.publishDate,
        completeDate: item.completeDate,
        cancelDate: item.cancelDate,
        cancelReason: item.cancelReason,
        attendees: item.attendees || 0,
        attendanceRate: item.attendanceRate ? parseFloat(item.attendanceRate) : 0,
        summary: item.summary,
        photos: item.photos ? (typeof item.photos === 'string' ? JSON.parse(item.photos) : item.photos) : [],
        attendanceList: []
      }));
      partyActivities.value = tableData.value;
      total.value = data.total || 0;
      
      // 更新分类统计
      updateCategoryCounts();
    }
  } catch (error) {
    console.error('加载活动列表失败:', error);
    alert('加载活动列表失败，请稍后重试');
  } finally {
    loading.value = false;
  }
};

// 更新分类统计计数
const updateCategoryCounts = () => {
  const categoryMap = {};
  activityCategories.value.forEach(cat => {
    categoryMap[cat.name] = { count: 0, ...cat };
  });
  
  partyActivities.value.forEach(activity => {
    if (categoryMap[activity.category]) {
      categoryMap[activity.category].count++;
    }
  });
  
  const totalCount = partyActivities.value.length;
  activityCategories.value = Object.values(categoryMap).map(cat => ({
    ...cat,
    percentage: totalCount > 0 ? Math.round((cat.count / totalCount) * 100 * 10) / 10 : 0
  }));
};


// 切换分页
const changePage = (page) => {
  currentPage.value = page;
  loadActivities();
};

// 获取活动状态文本
const getStatusText = (status) => {
  switch(status) {
    case 'upcoming': return '即将开展';
    case 'ongoing': return '进行中';
    case 'completed': return '已完成';
    case 'canceled': return '已取消';
    default: return '未知状态';
  }
};


// 获取活动分类颜色
const getCategoryColor = (category) => {
  const categoryItem = activityCategories.value.find(item => item.name === category);
  return categoryItem ? categoryItem.color : '#666';
};

// 分页和过滤相关
const currentPage = ref(1);
const pageSize = ref(6);
const filters = ref({
  keyword: '',
  status: 'all',
  category: 'all',
  location: 'all',
  startDate: '',
  endDate: ''
});

// 重置过滤器
const resetFilters = () => {
  filters.value = {
    keyword: '',
    status: 'all',
    category: 'all',
    location: 'all',
    startDate: '',
    endDate: ''
  };
  currentPage.value = 1;
  loadActivities();
};

// 分页显示的活动（直接使用tableData，分页由后端处理）
const displayedActivities = computed(() => tableData.value);

// 总页数（由后端返回）
const totalPages = computed(() => Math.ceil(total.value / pageSize.value));

// 模态框状态
const showDetailModal = ref(false);
const showAddActivityModal = ref(false);
const showEditModal = ref(false);
const showCancelModal = ref(false);
const showCompleteModal = ref(false);
const selectedActivity = ref(null);
const activityForm = ref({
  title: '',
  category: '思想教育',
  startDate: '',
  startTime: '09:00',
  endTime: '11:00',
  location: '党员活动室',
  organizer: '',
  organizerPhone: '',
  totalMembers: 68,
  status: 'upcoming',
  description: ''
});
const cancelReason = ref('');
const activitySummary = ref('');

// 关闭编辑模态框
const closeEditModal = () => {
  showAddActivityModal.value = false;
  showEditModal.value = false;
};

// 确认取消活动
const confirmCancelActivity = (activity) => {
  selectedActivity.value = activity;
  cancelReason.value = '';
  showCancelModal.value = true;
};

// 取消活动
const cancelActivity = async () => {
  if (selectedActivity.value && cancelReason.value) {
    try {
      const formData = {
        ...selectedActivity.value,
        status: 'canceled',
        cancelReason: cancelReason.value
      };
      const response = await partyActivityAPI.updatePartyActivity(selectedActivity.value.id, formData);
      if (response.code === 200) {
        alert('活动已取消');
        showCancelModal.value = false;
        await loadActivities();
      } else {
        alert(response.message || '取消失败');
      }
    } catch (error) {
      console.error('取消活动失败:', error);
      alert('取消失败，请稍后重试');
    }
  } else {
    alert('请输入取消原因');
  }
};

// 完成活动
const completeActivity = (activity) => {
  selectedActivity.value = activity;
  activitySummary.value = '';
  showCompleteModal.value = true;
};

// 完成活动
const finishActivity = async () => {
  if (selectedActivity.value) {
    try {
      const formData = {
        ...selectedActivity.value,
        status: 'completed',
        summary: activitySummary.value
      };
      const response = await partyActivityAPI.updatePartyActivity(selectedActivity.value.id, formData);
      if (response.code === 200) {
        alert('活动已完成');
        showCompleteModal.value = false;
        await loadActivities();
      } else {
        alert(response.message || '完成失败');
      }
    } catch (error) {
      console.error('完成活动失败:', error);
      alert('完成失败，请稍后重试');
    }
  }
};

// 保存活动信息
const saveActivity = async () => {
  try {
    const now = new Date();
    const formattedDate = `${now.getFullYear()}-${String(now.getMonth() + 1).padStart(2, '0')}-${String(now.getDate()).padStart(2, '0')}`;
    
    const formData = {
      title: activityForm.value.title,
      category: activityForm.value.category,
      description: activityForm.value.description,
      startDate: activityForm.value.startDate,
      startTime: activityForm.value.startTime,
      endTime: activityForm.value.endTime,
      location: activityForm.value.location,
      organizer: activityForm.value.organizer,
      organizerPhone: activityForm.value.organizerPhone,
      totalMembers: activityForm.value.totalMembers || 68,
      status: activityForm.value.status || 'upcoming',
      publishDate: showEditModal.value ? selectedActivity.value.publishDate : formattedDate,
      photos: JSON.stringify(activityForm.value.photos || [])
    };
    
    let response;
    if (showEditModal.value) {
      // 更新现有活动
      response = await partyActivityAPI.updatePartyActivity(selectedActivity.value.id, formData);
    } else {
      // 创建新活动
      response = await partyActivityAPI.createPartyActivity(formData);
    }
    
    if (response.code === 200) {
      alert(showEditModal.value ? '更新成功' : '创建成功');
      closeEditModal();
      await loadActivities();
      await loadStatistics();
    } else {
      alert(response.message || '操作失败');
    }
  } catch (error) {
    console.error('保存活动失败:', error);
    alert('保存失败，请稍后重试');
  }
};

// 导出活动数据
const exportActivityData = () => {
  console.log('导出活动数据');
  alert('导出功能将在实际应用中实现');
};

// 打印活动列表
const printActivityList = () => {
  console.log('打印活动列表');
  window.print();
};

// 加载统计信息
const loadStatistics = async () => {
  try {
    const response = await partyActivityAPI.getPartyActivityStatistics();
    if (response.code === 200) {
      const stats = response.data;
      activityStats.value = {
        thisYear: stats.thisYearActivities || 0,
        yearTrend: 0,
        avgAttendance: stats.avgAttendanceRate ? parseFloat(stats.avgAttendanceRate) : 0,
        attendanceTrend: 0,
        nextActivity: '',
        nextActivityDate: '',
        completionRate: stats.completionRate ? parseFloat(stats.completionRate) : 0,
        completed: stats.completedActivities || 0,
        planned: (stats.upcomingActivities || 0) + (stats.completedActivities || 0)
      };
    }
  } catch (error) {
    console.error('加载统计信息失败:', error);
  }
};

// 打开新增对话框
const openAddDialog = () => {
  activityForm.value = {
    title: '',
    category: '思想教育',
    startDate: '',
    startTime: '09:00',
    endTime: '11:00',
    location: '党员活动室',
    organizer: '',
    organizerPhone: '',
    totalMembers: 68,
    status: 'upcoming',
    description: '',
    photos: []
  };
  showAddActivityModal.value = true;
};

// 查看活动详情
const viewActivityDetail = async (activity) => {
  try {
    const response = await partyActivityAPI.getPartyActivityById(activity.id);
    if (response.code === 200) {
      selectedActivity.value = {
        ...response.data,
        photos: response.data.photos ? (typeof response.data.photos === 'string' ? JSON.parse(response.data.photos) : response.data.photos) : [],
        attendanceRate: response.data.attendanceRate ? parseFloat(response.data.attendanceRate) : 0
      };
      showDetailModal.value = true;
    }
  } catch (error) {
    console.error('加载活动详情失败:', error);
    selectedActivity.value = activity;
    showDetailModal.value = true;
  }
};

// 编辑活动
const editActivity = async (activity) => {
  try {
    const response = await partyActivityAPI.getPartyActivityById(activity.id);
    if (response.code === 200) {
      const data = response.data;
      activityForm.value = {
        title: data.title,
        category: data.category,
        description: data.description,
        startDate: data.startDate,
        startTime: data.startTime,
        endTime: data.endTime,
        location: data.location,
        organizer: data.organizer,
        organizerPhone: data.organizerPhone,
        totalMembers: data.totalMembers || 68,
        status: data.status || 'upcoming',
        photos: data.photos ? (typeof data.photos === 'string' ? JSON.parse(data.photos) : data.photos) : []
      };
      selectedActivity.value = activity;
      showDetailModal.value = false;
      showEditModal.value = true;
    }
  } catch (error) {
    console.error('加载活动详情失败:', error);
    activityForm.value = { ...activity };
    selectedActivity.value = activity;
    showEditModal.value = true;
  }
};

onMounted(async () => {
  await loadStatistics();
  await loadActivities();
  console.log('组织活动页面加载完成');
});
</script>

<style scoped>
/* 页面样式 */
.party-activity-page {
  width: 100%;
}

/* 页面标题 */
.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.page-title {
  font-size: 24px;
  font-weight: 600;
  color: #333;
}

.header-actions {
  display: flex;
  gap: 10px;
}

.add-btn {
  display: flex;
  align-items: center;
  gap: 5px;
  padding: 8px 12px;
  background-color: #1976d2;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
  transition: background-color 0.3s;
}

.add-btn:hover {
  background-color: #1565c0;
}

.export-btn, .print-btn {
  display: flex;
  align-items: center;
  gap: 5px;
  padding: 8px 12px;
  background: none;
  border: 1px solid #ddd;
  color: #666;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.export-btn:hover, .print-btn:hover {
  background-color: #f5f5f5;
}

/* 统计信息卡片 */
.stats-overview {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
  margin-bottom: 20px;
}

.stats-card {
  background-color: white;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  align-items: center;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
}

.stats-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  margin-right: 15px;
  color: white;
  font-size: 24px;
}

.stats-content {
  flex: 1;
}

.stats-value {
  font-size: 24px;
  font-weight: 600;
  margin-bottom: 5px;
}

.stats-label {
  font-size: 14px;
  color: #666;
}

.stats-trend, .stats-date, .stats-detail {
  font-size: 14px;
  font-weight: 500;
}

.stats-trend.up {
  color: #2ecc71;
}

.stats-trend.down {
  color: #e74c3c;
}

.stats-date, .stats-detail {
  color: #3498db;
}

/* 活动分类统计 */
.category-stats {
  background-color: white;
  border-radius: 8px;
  padding: 20px;
  margin-bottom: 20px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.section-title {
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

.year-selector select {
  padding: 6px 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.category-chart {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.category-bar {
  display: flex;
  align-items: center;
  gap: 15px;
}

.category-name {
  width: 80px;
  font-size: 14px;
  color: #666;
}

.category-bar-wrapper {
  flex: 1;
  height: 20px;
  background-color: #f5f5f5;
  border-radius: 10px;
  overflow: hidden;
}

.category-progress {
  height: 100%;
  border-radius: 10px;
}

.category-count, .category-percentage {
  font-size: 14px;
  font-weight: 500;
  width: 60px;
  text-align: right;
}

/* 活动标签切换 */
.activity-tabs {
  display: flex;
  gap: 15px;
  margin-bottom: 20px;
  overflow-x: auto;
}

.tab {
  background-color: white;
  border-radius: 8px;
  padding: 15px;
  display: flex;
  align-items: center;
  gap: 10px;
  min-width: 150px;
  cursor: pointer;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
  border-bottom: 3px solid transparent;
  transition: all 0.3s ease;
}

.tab.active {
  border-bottom: 3px solid #e74c3c;
}

.tab-icon {
  font-size: 20px;
}

.tab-info {
  flex: 1;
}

.tab-title {
  font-size: 14px;
  font-weight: 500;
  color: #333;
}

.tab-count {
  font-size: 18px;
  font-weight: 600;
  color: #e74c3c;
}

/* 过滤器 */
.filter-container {
  background-color: white;
  border-radius: 8px;
  padding: 15px;
  margin-bottom: 20px;
  display: flex;
  flex-wrap: wrap;
  gap: 15px;
  align-items: center;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
}

.filter-group {
  display: flex;
  align-items: center;
  gap: 5px;
}

.filter-group label {
  font-size: 14px;
  color: #666;
}

.filter-group select {
  padding: 6px 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.date-input {
  padding: 6px 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.reset-btn {
  padding: 6px 12px;
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
  margin-left: auto;
}

.reset-btn:hover {
  background-color: #e0e0e0;
}

/* 表格容器 */
.table-container {
  background-color: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
  margin-bottom: 20px;
  overflow-x: auto;
}

.no-data {
  text-align: center;
  padding: 50px 0;
  color: #999;
  font-size: 16px;
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
}

.data-table {
  width: 100%;
  border-collapse: collapse;
}

.data-table th {
  background-color: #f8f9fa;
  padding: 12px 8px;
  text-align: left;
  font-weight: 600;
  color: #333;
  border-bottom: 1px solid #dee2e6;
  font-size: 12px;
}

.data-table td {
  padding: 12px 8px;
  border-bottom: 1px solid #dee2e6;
  font-size: 12px;
}

.data-table tr:hover {
  background-color: #f5f5f5;
}

.title-cell {
  font-weight: 500;
  color: #333;
}

.category-badge {
  display: inline-block;
  padding: 4px 10px;
  border-radius: 12px;
  color: white;
  font-size: 12px;
  font-weight: 500;
}

.time-cell {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.time-small {
  font-size: 11px;
  color: #666;
}

.attendance-cell {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.attendance-text {
  font-size: 13px;
  color: #333;
}

.attendance-rate {
  font-size: 11px;
  color: #666;
}

.status-badge {
  display: inline-block;
  padding: 4px 10px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.status-badge.upcoming {
  background-color: #3498db;
  color: white;
}

.status-badge.ongoing {
  background-color: #f39c12;
  color: white;
}

.status-badge.completed {
  background-color: #2ecc71;
  color: white;
}

.status-badge.canceled {
  background-color: #95a5a6;
  color: white;
}

.action-buttons {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
}

.btn-link {
  background: none;
  border: none;
  color: #1976d2;
  cursor: pointer;
  padding: 4px 8px;
  margin-right: 4px;
  font-size: 12px;
}

.btn-link:hover {
  text-decoration: underline;
}

.btn-link.danger {
  color: #f44336;
}

.btn-link.danger:hover {
  color: #d32f2f;
}

/* 旧的卡片样式（保留用于向后兼容，但已不使用） */
.activity-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 20px;
}

.activity-card {
  background-color: white;
  border-radius: 8px;
  padding: 20px;
  position: relative;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
  overflow: hidden;
}

.activity-status {
  position: absolute;
  top: 0;
  right: 0;
  padding: 5px 10px;
  font-size: 12px;
  font-weight: 500;
  color: white;
  border-bottom-left-radius: 8px;
}

.activity-status.upcoming {
  background-color: #3498db;
}

.activity-status.ongoing {
  background-color: #f39c12;
}

.activity-status.completed {
  background-color: #2ecc71;
}

.activity-status.canceled {
  background-color: #e74c3c;
}

.activity-header {
  margin-bottom: 15px;
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
}

.activity-title {
  font-size: 18px;
  font-weight: 600;
  color: #333;
  margin: 0;
  flex: 1;
  margin-right: 10px;
}

.activity-category {
  display: inline-block;
  padding: 3px 6px;
  border-radius: 4px;
  font-size: 12px;
  color: white;
  white-space: nowrap;
}

.activity-time, .activity-location {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
  gap: 10px;
}

.time-icon, .location-icon {
  font-size: 16px;
  color: #666;
}

.time-info, .location-info {
  font-size: 14px;
  color: #333;
}

.date {
  font-weight: 500;
}

.activity-attendance {
  background-color: #f9f9f9;
  border-radius: 4px;
  padding: 10px;
  margin-bottom: 10px;
}

.attendance-label {
  font-size: 14px;
  color: #666;
  margin-bottom: 5px;
}

.attendance-info {
  display: flex;
  align-items: center;
  gap: 10px;
}

.attendance-progress {
  flex: 1;
  height: 8px;
  background-color: #eee;
  border-radius: 4px;
  overflow: hidden;
}

.attendance-bar {
  height: 100%;
  background-color: #2ecc71;
  border-radius: 4px;
}

.attendance-text {
  font-size: 14px;
  font-weight: 500;
  color: #333;
  width: 40px;
  text-align: right;
}

.attendance-count {
  font-size: 12px;
  color: #666;
  margin-top: 5px;
  text-align: right;
}

.activity-organizer {
  margin-bottom: 10px;
  font-size: 14px;
  color: #333;
}

.label {
  color: #666;
}

.activity-description {
  font-size: 14px;
  color: #666;
  margin-bottom: 15px;
  line-height: 1.5;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-box-orient: vertical;
}

.activity-actions {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.action-btn {
  padding: 6px 12px;
  border-radius: 4px;
  font-size: 13px;
  display: flex;
  align-items: center;
  gap: 5px;
  cursor: pointer;
}

.view-btn {
  background-color: #f8f9fa;
  border: 1px solid #ddd;
  color: #666;
}

.edit-btn {
  background-color: #f39c12;
  border: none;
  color: white;
}

.attendance-btn {
  background-color: #3498db;
  border: none;
  color: white;
}

.cancel-btn {
  background-color: #e74c3c;
  border: none;
  color: white;
}

.complete-btn {
  background-color: #2ecc71;
  border: none;
  color: white;
}

/* 分页 */
.pagination {
  display: flex;
  justify-content: center;
  align-items: center;
  margin-top: 20px;
  gap: 10px;
}

.pagination-btn {
  padding: 6px 12px;
  border: 1px solid #ddd;
  background-color: white;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.pagination-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.page-numbers {
  display: flex;
  gap: 5px;
}

.page-number {
  width: 32px;
  height: 32px;
  display: flex;
  justify-content: center;
  align-items: center;
  border: 1px solid #ddd;
  background-color: white;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.page-number.active {
  background-color: #e74c3c;
  color: white;
  border-color: #e74c3c;
}

.pagination-info {
  margin-left: 15px;
  font-size: 14px;
  color: #666;
}

/* 模态框 */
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
  background-color: white;
  border-radius: 8px;
  width: 90%;
  max-width: 800px;
  max-height: 90vh;
  overflow-y: auto;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.2);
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
  font-size: 24px;
  cursor: pointer;
  color: #999;
}

.modal-body {
  padding: 20px;
}

.modal-footer {
  padding: 15px 20px;
  border-top: 1px solid #eee;
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

/* 活动详情样式 */
.detail-header {
  margin-bottom: 20px;
}

.detail-title-section {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 10px;
  flex-wrap: wrap;
}

.detail-status {
  padding: 3px 6px;
  border-radius: 4px;
  font-size: 12px;
  color: white;
}

.detail-title {
  font-size: 20px;
  font-weight: 600;
  margin: 0;
}

.detail-category {
  padding: 3px 6px;
  border-radius: 4px;
  font-size: 12px;
  color: white;
}

.detail-organizer {
  font-size: 14px;
  color: #666;
}

.detail-info-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 15px;
  margin-bottom: 20px;
  background-color: #f9f9f9;
  border-radius: 8px;
  padding: 15px;
}

.detail-info-item {
  display: flex;
  align-items: center;
  gap: 10px;
}

.info-icon {
  font-size: 20px;
  color: #666;
}

.info-content {
  flex: 1;
}

.info-label {
  font-size: 12px;
  color: #666;
}

.info-value {
  font-size: 14px;
  font-weight: 500;
  color: #333;
}

.detail-section {
  margin-bottom: 20px;
}

.detail-section h4 {
  font-size: 16px;
  margin-bottom: 10px;
  padding-bottom: 5px;
  border-bottom: 1px solid #eee;
  color: #333;
}

.detail-description, .detail-summary {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
}

.attendance-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(180px, 1fr));
  gap: 15px;
}

.attendance-member {
  display: flex;
  align-items: center;
  gap: 10px;
  background-color: #f9f9f9;
  padding: 10px;
  border-radius: 8px;
}

.member-avatar {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  overflow: hidden;
}

.member-avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.member-name {
  flex: 1;
  font-size: 14px;
  font-weight: 500;
}

.attendance-status {
  font-size: 12px;
  padding: 2px 5px;
  border-radius: 4px;
  white-space: nowrap;
}

.attendance-status.present {
  background-color: #2ecc71;
  color: white;
}

.attendance-status.absent {
  background-color: #e74c3c;
  color: white;
}

.attendance-status.leave {
  background-color: #f39c12;
  color: white;
}

.activity-photos {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(150px, 1fr));
  gap: 10px;
}

.photo-item {
  height: 150px;
  border-radius: 8px;
  overflow: hidden;
}

.photo-item img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

/* 表单样式 */
.activity-form {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.form-row {
  display: flex;
  gap: 15px;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 5px;
  flex: 1;
}

.form-group label {
  font-size: 14px;
}

.required {
  color: #e74c3c;
}

.form-group input, .form-group select, .form-group textarea {
  padding: 8px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.form-group textarea {
  resize: vertical;
  min-height: 80px;
}

.form-actions {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  margin-top: 20px;
}

.submit-btn {
  padding: 8px 16px;
  background-color: #e74c3c;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.wide-btn {
  min-width: 120px;
}

.delete-confirm-btn, .complete-confirm-btn {
  padding: 8px 16px;
  background-color: #e74c3c;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.complete-confirm-btn {
  background-color: #2ecc71;
}

.cancel-message, .complete-message {
  font-size: 16px;
  margin: 20px 0;
  line-height: 1.6;
}

.cancel-title, .complete-title {
  font-weight: 600;
  color: #e74c3c;
}

.complete-title {
  color: #2ecc71;
}

/* 考勤管理样式 */
.attendance-modal {
  max-width: 800px;
}

.attendance-header {
  margin-bottom: 20px;
  text-align: center;
}

.attendance-activity-title {
  font-size: 18px;
  font-weight: 600;
  margin-bottom: 5px;
}

.attendance-activity-date {
  font-size: 14px;
  color: #666;
}

.attendance-stats {
  display: flex;
  justify-content: space-between;
  background-color: #f9f9f9;
  border-radius: 8px;
  padding: 15px;
  margin-bottom: 20px;
}

.attendance-stat-item {
  text-align: center;
}

.stat-value {
  font-size: 24px;
  font-weight: 600;
  color: #333;
}

.stat-label {
  font-size: 12px;
  color: #666;
}

.attendance-filters {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.filter-pills {
  display: flex;
  gap: 10px;
}

.filter-pill {
  padding: 5px 10px;
  border-radius: 20px;
  background-color: #f5f5f5;
  font-size: 13px;
  cursor: pointer;
}

.filter-pill.active {
  background-color: #e74c3c;
  color: white;
}

.search-box {
  position: relative;
}

.search-input {
  padding: 6px 10px;
  padding-left: 30px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
  width: 200px;
}

.attendance-manage-list {
  max-height: 400px;
  overflow-y: auto;
}

.attendance-manage-item {
  display: flex;
  align-items: center;
  padding: 10px;
  border-bottom: 1px solid #eee;
  gap: 15px;
}

.attendance-manage-item:last-child {
  border-bottom: none;
}

.member-info {
  display: flex;
  align-items: center;
  gap: 10px;
  flex: 1;
}

.member-details {
  flex: 1;
}

.member-role {
  font-size: 12px;
  color: #666;
}

.attendance-status-selector {
  display: flex;
  gap: 10px;
}

.status-radio {
  display: flex;
  align-items: center;
  gap: 5px;
  cursor: pointer;
}

.status-text {
  font-size: 13px;
  padding: 2px 5px;
  border-radius: 4px;
}

.status-text.present {
  background-color: #2ecc71;
  color: white;
}

.status-text.absent {
  background-color: #e74c3c;
  color: white;
}

.status-text.leave {
  background-color: #f39c12;
  color: white;
}

.member-note {
  flex: 1;
}

.note-input {
  width: 100%;
  padding: 6px 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 13px;
}

/* 响应式样式 */
@media (max-width: 1200px) {
  .stats-overview {
    grid-template-columns: repeat(2, 1fr);
    gap: 15px;
  }

  .activity-list {
    grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  }

  .detail-info-grid {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .page-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 15px;
  }

  .header-actions {
    width: 100%;
    flex-wrap: wrap;
  }

  .stats-overview {
    grid-template-columns: 1fr;
  }

  .activity-tabs {
    flex-wrap: wrap;
  }

  .tab {
    min-width: calc(50% - 10px);
  }

  .filter-container {
    flex-direction: column;
    align-items: flex-start;
  }

  .filter-group {
    width: 100%;
  }

  .activity-list {
    grid-template-columns: 1fr;
  }

  .form-row {
    flex-direction: column;
  }

  .attendance-stats {
    flex-wrap: wrap;
    gap: 15px;
  }

  .attendance-stat-item {
    width: 45%;
  }

  .attendance-filters {
    flex-direction: column;
    gap: 15px;
  }

  .search-box {
    width: 100%;
  }

  .search-input {
    width: 100%;
  }

  .attendance-status-selector {
    flex-direction: column;
    gap: 5px;
  }

  .attendance-manage-item {
    flex-wrap: wrap;
  }

  .member-info {
    width: 100%;
  }
}

/* 打印样式 */
@media print {
  .header-actions, .activity-tabs, .filter-container, .activity-actions, .pagination {
    display: none;
  }

  .stats-overview {
    page-break-after: always;
  }

  .activity-card {
    break-inside: avoid;
    box-shadow: none;
    border: 1px solid #ddd;
  }

  .activity-list {
    display: block;
  }
}
</style>