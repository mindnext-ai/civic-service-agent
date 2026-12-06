<template>
  <div class="party-list-page">
    <div class="page-header">
      <h2 class="page-title">党员名册</h2>
      <div class="header-actions">
        <div class="search-box">
          <input 
            type="text" 
            v-model="searchQuery" 
            placeholder="搜索党员姓名/编号" 
            @input="handleSearch"
          />
          <button class="search-btn">
            <i class="search-icon">🔍</i>
          </button>
        </div>
        <div class="filter-box">
          <select v-model="filterStatus" @change="applyFilters">
            <option value="all">全部状态</option>
            <option value="active">正常</option>
            <option value="transfer">转入/转出</option>
            <option value="retired">退休</option>
          </select>
        </div>
        <button class="add-btn" @click="openAddDialog">
          <i class="add-icon">➕</i> 新增党员
        </button>
        <button class="export-btn" @click="exportData">
          <i class="export-icon">📊</i> 导出数据
        </button>
      </div>
    </div>

    <!-- 统计卡片 -->
    <div class="stats-cards">
      <div class="stats-card">
        <div class="stats-icon" style="background: #e3f2fd;">
          <span style="font-size: 24px; color: #1976d2;">👥</span>
        </div>
        <div class="stats-content">
          <div class="stats-value">{{ stats.totalMembers }}</div>
          <div class="stats-label">党员总数</div>
        </div>
      </div>
      
      <div class="stats-card">
        <div class="stats-icon" style="background: #f3e5f5;">
          <span style="font-size: 24px; color: #7b1fa2;">👨‍💼</span>
        </div>
        <div class="stats-content">
          <div class="stats-value">{{ stats.maleCount }}</div>
          <div class="stats-label">男性党员</div>
        </div>
        <div class="stats-percentage">{{ stats.malePercentage }}%</div>
      </div>
      
      <div class="stats-card">
        <div class="stats-icon" style="background: #e8f5e9;">
          <span style="font-size: 24px; color: #388e3c;">👩‍💼</span>
        </div>
        <div class="stats-content">
          <div class="stats-value">{{ stats.femaleCount }}</div>
          <div class="stats-label">女性党员</div>
        </div>
        <div class="stats-percentage">{{ stats.femalePercentage }}%</div>
      </div>
      
      <div class="stats-card">
        <div class="stats-icon" style="background: #fff3e0;">
          <span style="font-size: 24px; color: #f57c00;">🎓</span>
        </div>
        <div class="stats-content">
          <div class="stats-value">{{ stats.collegeCount }}</div>
          <div class="stats-label">大专及以上</div>
        </div>
        <div class="stats-percentage">{{ stats.collegePercentage }}%</div>
      </div>
    </div>

    <!-- 切换视图按钮 -->
    <div class="view-toggle">
      <button 
        class="toggle-btn" 
        :class="{ active: viewMode === 'table' }" 
        @click="viewMode = 'table'"
      >
        <i class="table-icon">📋</i> 表格视图
      </button>
      <button 
        class="toggle-btn" 
        :class="{ active: viewMode === 'card' }" 
        @click="viewMode = 'card'"
      >
        <i class="card-icon">📇</i> 卡片视图
      </button>
    </div>

    <!-- 表格视图 -->
    <div v-if="viewMode === 'table'" class="table-view">
      <div v-if="loading" class="no-data">加载中...</div>
      <div v-else-if="filteredMembers.length === 0" class="no-data">没有找到符合条件的党员</div>
      <table v-else class="party-table">
        <thead>
          <tr>
            <th>序号</th>
            <th>姓名</th>
            <th>性别</th>
            <th>年龄</th>
            <th>入党时间</th>
            <th>党龄</th>
            <th>党内职务</th>
            <th>学历</th>
            <th>联系电话</th>
            <th>所属支部</th>
            <th>状态</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="(member, index) in filteredMembers" :key="member.id">
            <td>{{ (currentPage - 1) * pageSize + index + 1 }}</td>
            <td>{{ member.name }}</td>
            <td>{{ member.gender }}</td>
            <td>{{ member.age }}</td>
            <td>{{ member.joinDate }}</td>
            <td>{{ member.partyAge || calculatePartyAge(member.joinDate) }}年</td>
            <td>{{ member.position }}</td>
            <td>{{ member.education }}</td>
            <td>{{ member.phone }}</td>
            <td>{{ member.branch }}</td>
            <td>
              <span class="status-badge" :class="member.status">
                {{ getStatusText(member.status) }}
              </span>
            </td>
            <td class="action-cell">
              <button @click="viewMember(member)" class="btn-link">查看</button>
              <button @click="editMember(member)" class="btn-link">编辑</button>
              <button @click="confirmDelete(member)" class="btn-link danger">删除</button>
            </td>
          </tr>
        </tbody>
      </table>

      <!-- 分页控件 -->
      <div class="pagination" v-if="totalPages > 1">
        <span>共 {{ total }} 条记录</span>
        <div class="pagination-controls">
          <button 
            :disabled="currentPage === 1" 
            @click="currentPage--; loadPartyMembers()"
          >
            上一页
          </button>
          <span>第 {{ currentPage }} / {{ totalPages }} 页</span>
          <button 
            :disabled="currentPage === totalPages" 
            @click="currentPage++; loadPartyMembers()"
          >
            下一页
          </button>
        </div>
        <button 
          class="page-btn next" 
          :disabled="currentPage === totalPages" 
          @click="currentPage++"
        >
          下一页
        </button>
      </div>
    </div>

    <!-- 卡片视图 -->
    <div v-else class="card-view">
      <div v-if="loading" class="no-data">加载中...</div>
      <div v-else-if="filteredMembers.length === 0" class="no-data">没有找到符合条件的党员</div>
      <div v-else class="member-cards">
        <div v-for="member in filteredMembers" :key="member.id" class="member-card">
          <div class="card-header">
            <div class="member-info">
              <div class="member-name">{{ member.name }}</div>
              <div class="member-meta">{{ member.gender }} · {{ member.age }}岁</div>
            </div>
            <div class="member-status" :class="member.status">
              {{ getStatusText(member.status) }}
            </div>
          </div>
          <div class="card-body">
            <div class="info-row">
              <div class="info-label">入党时间</div>
              <div class="info-value">{{ member.joinDate }}</div>
            </div>
            <div class="info-row">
              <div class="info-label">党内职务</div>
              <div class="info-value">{{ member.position }}</div>
            </div>
            <div class="info-row">
              <div class="info-label">联系电话</div>
              <div class="info-value">{{ member.phone }}</div>
            </div>
            <div class="info-row">
              <div class="info-label">所属支部</div>
              <div class="info-value">{{ member.branch }}</div>
            </div>
          </div>
          <div class="card-footer">
            <button class="card-btn view-btn" @click="viewMember(member)">
              <i class="view-icon">👁️</i> 查看
            </button>
            <button class="card-btn edit-btn" @click="editMember(member)">
              <i class="edit-icon">✏️</i> 编辑
            </button>
            <button class="card-btn delete-btn" @click="confirmDelete(member)">
              <i class="delete-icon">🗑️</i> 删除
            </button>
          </div>
        </div>
      </div>

      <!-- 卡片视图分页 -->
      <div class="pagination" v-if="totalPages > 1">
        <span>共 {{ total }} 条记录</span>
        <div class="pagination-controls">
          <button 
            :disabled="currentPage === 1" 
            @click="currentPage--; loadPartyMembers()"
          >
            上一页
          </button>
          <span>第 {{ currentPage }} / {{ totalPages }} 页</span>
          <button 
            :disabled="currentPage === totalPages" 
            @click="currentPage++; loadPartyMembers()"
          >
            下一页
          </button>
        </div>
      </div>
    </div>

    <!-- 新增党员模态框 -->
    <div v-if="showAddMemberModal" class="modal-overlay">
      <div class="modal-container">
        <div class="modal-header">
          <h3>新增党员</h3>
          <button class="close-btn" @click="showAddMemberModal = false">×</button>
        </div>
        <div class="modal-body">
          <div class="form-group">
            <label>姓名</label>
            <input type="text" v-model="newMember.name" placeholder="请输入姓名" />
          </div>
          <div class="form-group">
            <label>身份证号</label>
            <input type="text" v-model="newMember.idCard" placeholder="请输入18位身份证号" maxlength="18" />
          </div>
          <div class="form-row">
            <div class="form-group half">
              <label>性别</label>
              <select v-model="newMember.gender">
                <option value="男">男</option>
                <option value="女">女</option>
              </select>
            </div>
            <div class="form-group half">
              <label>出生日期</label>
              <input type="date" v-model="newMember.birthDate" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-group half">
              <label>年龄</label>
              <input type="number" v-model="newMember.age" placeholder="自动计算或手动输入" />
            </div>
            <div class="form-group half">
              <label>民族</label>
              <input type="text" v-model="newMember.ethnicity" placeholder="请输入民族" />
            </div>
          </div>
          <div class="form-group">
            <label>入党时间</label>
            <input type="date" v-model="newMember.joinDate" />
          </div>
          <div class="form-group">
            <label>党内职务</label>
            <select v-model="newMember.position">
              <option value="普通党员">普通党员</option>
              <option value="支部书记">支部书记</option>
              <option value="组织委员">组织委员</option>
              <option value="宣传委员">宣传委员</option>
              <option value="纪检委员">纪检委员</option>
            </select>
          </div>
          <div class="form-group">
            <label>学历</label>
            <select v-model="newMember.education">
              <option value="初中及以下">初中及以下</option>
              <option value="高中/中专">高中/中专</option>
              <option value="大专">大专</option>
              <option value="本科">本科</option>
              <option value="研究生及以上">研究生及以上</option>
            </select>
          </div>
          <div class="form-group">
            <label>联系电话</label>
            <input type="tel" v-model="newMember.phone" placeholder="请输入联系电话" />
          </div>
          <div class="form-group">
            <label>所属支部</label>
            <input type="text" v-model="newMember.branch" placeholder="请输入所属支部" />
          </div>
          <div class="form-group">
            <label>状态</label>
            <select v-model="newMember.status">
              <option value="active">正常</option>
              <option value="transfer">转入/转出</option>
              <option value="retired">退休</option>
            </select>
          </div>
        </div>
        <div class="modal-footer">
          <button class="cancel-btn" @click="showAddMemberModal = false">取消</button>
          <button class="submit-btn" @click="addMember">确认添加</button>
        </div>
      </div>
    </div>

    <!-- 查看党员详情模态框 -->
    <div v-if="showViewMemberModal" class="modal-overlay">
      <div class="modal-container">
        <div class="modal-header">
          <h3>党员详情</h3>
          <button class="close-btn" @click="showViewMemberModal = false">×</button>
        </div>
        <div class="modal-body">
          <div class="member-detail">
            <div class="detail-header">
              <div class="detail-basic">
                <div class="detail-name">{{ selectedMember.name }}</div>
                <div class="detail-meta">
                  {{ selectedMember.gender }} · {{ selectedMember.age }}岁 · {{ getStatusText(selectedMember.status) }}
                </div>
                <div class="detail-branch">{{ selectedMember.branch }}</div>
              </div>
            </div>
            <div class="detail-content">
              <div class="detail-section">
                <h4 class="section-title">基本信息</h4>
                <div class="detail-grid">
                  <div class="detail-item">
                    <div class="detail-label">入党时间</div>
                    <div class="detail-value">{{ selectedMember.joinDate }}</div>
                  </div>
                  <div class="detail-item">
                    <div class="detail-label">党龄</div>
                    <div class="detail-value">{{ calculatePartyAge(selectedMember.joinDate) }}年</div>
                  </div>
                  <div class="detail-item">
                    <div class="detail-label">党内职务</div>
                    <div class="detail-value">{{ selectedMember.position }}</div>
                  </div>
                  <div class="detail-item">
                    <div class="detail-label">学历</div>
                    <div class="detail-value">{{ selectedMember.education }}</div>
                  </div>
                  <div class="detail-item">
                    <div class="detail-label">联系电话</div>
                    <div class="detail-value">{{ selectedMember.phone }}</div>
                  </div>
                  <div class="detail-item">
                    <div class="detail-label">身份证号</div>
                    <div class="detail-value">{{ maskIdCard(selectedMember.idCard) || '未填写' }}</div>
                  </div>
                </div>
              </div>
              <div class="detail-section">
                <h4 class="section-title">党费缴纳记录</h4>
                <div class="dues-records">
                  <div v-if="selectedMember.duesRecords && selectedMember.duesRecords.length > 0">
                    <div v-for="(record, index) in selectedMember.duesRecords" :key="index" class="dues-record">
                      <div class="record-date">{{ record.date }}</div>
                      <div class="record-amount">{{ record.amount }}元</div>
                      <div class="record-status" :class="record.status">{{ record.status === 'paid' ? '已缴纳' : '未缴纳' }}</div>
                    </div>
                  </div>
                  <div v-else class="empty-records">暂无党费缴纳记录</div>
                </div>
              </div>
              <div class="detail-section">
                <h4 class="section-title">活动参与记录</h4>
                <div class="activity-records">
                  <div v-if="selectedMember.activityRecords && selectedMember.activityRecords.length > 0">
                    <div v-for="(record, index) in selectedMember.activityRecords" :key="index" class="activity-record">
                      <div class="activity-name">{{ record.name }}</div>
                      <div class="activity-date">{{ record.date }}</div>
                      <div class="activity-status" :class="record.status">{{ record.status === 'attended' ? '已参加' : '未参加' }}</div>
                    </div>
                  </div>
                  <div v-else class="empty-records">暂无活动参与记录</div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <div class="modal-footer">
          <button class="edit-btn" @click="editMember(selectedMember); showViewMemberModal = false;">编辑</button>
          <button class="close-btn" @click="showViewMemberModal = false">关闭</button>
        </div>
      </div>
    </div>

    <!-- 编辑党员模态框 -->
    <div v-if="showEditMemberModal" class="modal-overlay">
      <div class="modal-container">
        <div class="modal-header">
          <h3>编辑党员</h3>
          <button class="close-btn" @click="showEditMemberModal = false">×</button>
        </div>
        <div class="modal-body">
          <div class="form-group">
            <label>姓名</label>
            <input type="text" v-model="editingMember.name" placeholder="请输入姓名" />
          </div>
          <div class="form-row">
            <div class="form-group half">
              <label>性别</label>
              <select v-model="editingMember.gender">
                <option value="男">男</option>
                <option value="女">女</option>
              </select>
            </div>
            <div class="form-group half">
              <label>年龄</label>
              <input type="number" v-model="editingMember.age" placeholder="请输入年龄" />
            </div>
          </div>
          <div class="form-group">
            <label>入党时间</label>
            <input type="date" v-model="editingMember.joinDate" />
          </div>
          <div class="form-group">
            <label>党内职务</label>
            <select v-model="editingMember.position">
              <option value="普通党员">普通党员</option>
              <option value="支部书记">支部书记</option>
              <option value="组织委员">组织委员</option>
              <option value="宣传委员">宣传委员</option>
              <option value="纪检委员">纪检委员</option>
            </select>
          </div>
          <div class="form-group">
            <label>学历</label>
            <select v-model="editingMember.education">
              <option value="初中及以下">初中及以下</option>
              <option value="高中/中专">高中/中专</option>
              <option value="大专">大专</option>
              <option value="本科">本科</option>
              <option value="研究生及以上">研究生及以上</option>
            </select>
          </div>
          <div class="form-group">
            <label>联系电话</label>
            <input type="tel" v-model="editingMember.phone" placeholder="请输入联系电话" />
          </div>
          <div class="form-group">
            <label>所属支部</label>
            <input type="text" v-model="editingMember.branch" placeholder="请输入所属支部" />
          </div>
          <div class="form-group">
            <label>状态</label>
            <select v-model="editingMember.status">
              <option value="active">正常</option>
              <option value="transfer">转入/转出</option>
              <option value="retired">退休</option>
            </select>
          </div>
        </div>
        <div class="modal-footer">
          <button class="cancel-btn" @click="showEditMemberModal = false">取消</button>
          <button class="submit-btn" @click="updateMember">保存修改</button>
        </div>
      </div>
    </div>

    <!-- 删除确认模态框 -->
    <div v-if="showDeleteConfirmModal" class="modal-overlay">
      <div class="modal-container confirm-modal">
        <div class="modal-header">
          <h3>确认删除</h3>
          <button class="close-btn" @click="showDeleteConfirmModal = false">×</button>
        </div>
        <div class="modal-body">
          <p class="confirm-message">
            确定要删除党员 <span class="highlight">{{ selectedMember.name }}</span> 的信息吗？此操作不可恢复。
          </p>
        </div>
        <div class="modal-footer">
          <button class="cancel-btn" @click="showDeleteConfirmModal = false">取消</button>
          <button class="delete-btn" @click="deleteMember">确认删除</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { partyMemberAPI } from '@/api/village-management/partyMember';
import { useUserStore } from '@/store/user';

const userStore = useUserStore();

// 视图模式：表格/卡片
const viewMode = ref('table');

// 搜索和筛选
const searchQuery = ref('');
const filterStatus = ref('all');
const currentPage = ref(1);
const pageSize = ref(10);
const loading = ref(false);
const total = ref(0);

// 模态框状态
const showAddMemberModal = ref(false);
const showViewMemberModal = ref(false);
const showEditMemberModal = ref(false);
const showDeleteConfirmModal = ref(false);

// 新增党员表单
const newMember = ref({
  name: '',
  gender: '男',
  age: 30,
  joinDate: '',
  position: '普通党员',
  education: '大专',
    phone: '',
    branch: '',
    status: 'active'
});

// 当前选中的党员
const selectedMember = ref({});

// 编辑中的党员
const editingMember = ref({});

// 党员数据
const partyMembers = ref([]);

// 统计数据
const stats = ref({
  totalMembers: 0,
  maleCount: 0,
  femaleCount: 0,
  malePercentage: 0,
  femalePercentage: 0,
  collegeCount: 0,
  collegePercentage: 0
});

// 过滤后的党员列表（直接使用从后端获取的数据）
const filteredMembers = computed(() => partyMembers.value);

// 总页数
const totalPages = computed(() => {
  return Math.ceil(total.value / pageSize.value) || 1;
});

// 获取状态文本
const getStatusText = (status) => {
  const statusMap = {
    'active': '正常',
    'transfer': '转入/转出',
    'retired': '退休'
  };
  return statusMap[status] || status;
};

// 计算党龄
const calculatePartyAge = (joinDate) => {
  if (!joinDate) return 0;
  
  const joinYear = new Date(joinDate).getFullYear();
  const currentYear = new Date().getFullYear();
  return currentYear - joinYear;
};

// 加载党员列表
const loadPartyMembers = async () => {
  try {
    loading.value = true;
    const params = {
      page: currentPage.value,
      pageSize: pageSize.value,
      keyword: searchQuery.value || undefined,
      status: filterStatus.value !== 'all' ? filterStatus.value : undefined,
      villageId: userStore.user?.villageId // 添加 villageId 参数
    };
    
    const response = await partyMemberAPI.getPartyMemberList(params);
    if (response && response.data) {
      partyMembers.value = response.data.list || [];
      total.value = response.data.total || 0;
    } else {
      partyMembers.value = [];
      total.value = 0;
    }
  } catch (error) {
    console.error('加载党员列表失败:', error);
    partyMembers.value = [];
    total.value = 0;
  } finally {
    loading.value = false;
  }
};

// 加载统计数据
const loadStatistics = async () => {
  try {
    const response = await partyMemberAPI.getPartyMemberStatistics({
      villageId: userStore.user?.villageId
    });
    if (response && response.data) {
      const totalMembers = response.data.totalMembers ?? 0;
      const maleCount = response.data.maleCount ?? 0;
      const femaleCount = response.data.femaleCount ?? 0;
      const collegeCount = response.data.collegeCount ?? 0;
      
      stats.value = {
        totalMembers: totalMembers,
        maleCount: maleCount,
        femaleCount: femaleCount,
        malePercentage: totalMembers > 0 ? Math.round((maleCount * 100.0 / totalMembers) * 10) / 10.0 : 0,
        femalePercentage: totalMembers > 0 ? Math.round((femaleCount * 100.0 / totalMembers) * 10) / 10.0 : 0,
        collegeCount: collegeCount,
        collegePercentage: totalMembers > 0 ? Math.round((collegeCount * 100.0 / totalMembers) * 10) / 10.0 : 0
      };
    } else {
      // 如果响应数据为空，重置为0
      stats.value = {
        totalMembers: 0,
        maleCount: 0,
        femaleCount: 0,
        malePercentage: 0,
        femalePercentage: 0,
        collegeCount: 0,
        collegePercentage: 0
      };
    }
  } catch (error) {
    console.error('加载统计数据失败:', error);
    // 发生错误时重置为0
    stats.value = {
      totalMembers: 0,
      maleCount: 0,
      femaleCount: 0,
      malePercentage: 0,
      femalePercentage: 0,
      collegeCount: 0,
      collegePercentage: 0
    };
  }
};

// 搜索处理
const handleSearch = () => {
  currentPage.value = 1;
  loadPartyMembers();
};

// 应用筛选
const applyFilters = () => {
  currentPage.value = 1;
  loadPartyMembers();
};

// 查看党员详情
const viewMember = async (member) => {
  try {
    const response = await partyMemberAPI.getPartyMemberById(member.id);
    if (response && response.data) {
      selectedMember.value = response.data;
      showViewMemberModal.value = true;
    }
  } catch (error) {
    console.error('获取党员详情失败:', error);
    alert('获取党员详情失败');
  }
};

// 编辑党员
const editMember = async (member) => {
  try {
    const response = await partyMemberAPI.getPartyMemberById(member.id);
    if (response && response.data) {
      editingMember.value = { ...response.data };
      showEditMemberModal.value = true;
    }
  } catch (error) {
    console.error('获取党员详情失败:', error);
    alert('获取党员详情失败');
  }
};

// 确认删除
const confirmDelete = (member) => {
  selectedMember.value = member;
  showDeleteConfirmModal.value = true;
};

// 打开新增对话框
const openAddDialog = () => {
  newMember.value = {
    name: '',
    gender: '男',
    age: null,
    birthDate: '',
    joinDate: '',
    position: '普通党员',
    education: '大专',
    phone: '',
    branch: '',
    status: 'active',
    idCard: '',
    ethnicity: '汉族',
    politicalStatus: '中共党员'
  };
  showAddMemberModal.value = true;
};

// 添加党员
const addMember = async () => {
  try {
    // 新增时自动设置 villageId
    newMember.value.villageId = userStore.user?.villageId;
    const response = await partyMemberAPI.createPartyMember(newMember.value);
    if (response && response.code === 200) {
      alert('党员添加成功！');
      showAddMemberModal.value = false;
      loadPartyMembers();
      loadStatistics();
    } else {
      alert('党员添加失败：' + (response.msg || '未知错误'));
    }
  } catch (error) {
    console.error('添加党员失败:', error);
    alert('添加党员失败：' + error.message);
  }
};

// 更新党员
const updateMember = async () => {
  try {
    const response = await partyMemberAPI.updatePartyMember(editingMember.value.id, editingMember.value);
    if (response && response.code === 200) {
      alert('党员信息更新成功！');
      showEditMemberModal.value = false;
      loadPartyMembers();
      loadStatistics();
    } else {
      alert('更新失败：' + (response.msg || '未知错误'));
    }
  } catch (error) {
    console.error('更新党员失败:', error);
    alert('更新党员失败：' + error.message);
  }
};

// 删除党员
const deleteMember = async () => {
  try {
    const response = await partyMemberAPI.deletePartyMember(selectedMember.value.id);
    if (response && response.code === 200) {
      alert('党员删除成功！');
      showDeleteConfirmModal.value = false;
      loadPartyMembers();
      loadStatistics();
    } else {
      alert('删除失败：' + (response.msg || '未知错误'));
    }
  } catch (error) {
    console.error('删除党员失败:', error);
    alert('删除党员失败：' + error.message);
  }
};

// 导出数据
const exportData = () => {
  alert('数据导出功能将在实际应用中实现');
};

// 身份证号脱敏
const maskIdCard = (idCard) => {
  if (!idCard || idCard.length < 8) return idCard;
  return idCard.substring(0, 4) + '********' + idCard.substring(idCard.length - 4);
};

// 生命周期钩子
onMounted(() => {
  loadStatistics();
  loadPartyMembers();
});
</script>

<style scoped>
/* 页面样式 */
.party-list-page {
  padding: 20px;
  background-color: #f5f5f5;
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

.search-box {
  position: relative;
  width: 250px;
}

.search-box input {
  width: 100%;
  padding: 8px 12px;
  padding-right: 40px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.search-btn {
  position: absolute;
  right: 0;
  top: 0;
  height: 100%;
  width: 40px;
  background: none;
  border: none;
  cursor: pointer;
  color: #666;
}

.filter-box select {
  padding: 8px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
  background-color: white;
}

.add-btn, .export-btn {
  display: flex;
  align-items: center;
  gap: 5px;
  padding: 8px 15px;
  border-radius: 4px;
  font-size: 14px;
  cursor: pointer;
}

.add-btn {
  background-color: #1976d2;
  color: white;
  border: none;
  transition: background-color 0.3s;
}

.add-btn:hover {
  background-color: #1565c0;
}

.export-btn {
  background-color: white;
  color: #333;
  border: 1px solid #ddd;
}

/* 统计卡片 */
.stats-cards {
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

.stats-percentage {
  font-size: 14px;
  font-weight: 500;
  color: #3498db;
}

/* 视图切换 */
.view-toggle {
  display: flex;
  gap: 10px;
  margin-bottom: 20px;
}

.toggle-btn {
  display: flex;
  align-items: center;
  gap: 5px;
  padding: 8px 15px;
  border: 1px solid #ddd;
  border-radius: 4px;
  background-color: white;
  color: #666;
  font-size: 14px;
  cursor: pointer;
}

.toggle-btn.active {
  background-color: #f0f0f0;
  color: #333;
  font-weight: 500;
}

/* 表格视图 */
.table-view {
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
  overflow: hidden;
}

.party-table {
  width: 100%;
  border-collapse: collapse;
}

.party-table th, .party-table td {
  padding: 12px 15px;
  text-align: left;
  border-bottom: 1px solid #eee;
}

.party-table th {
  background-color: #f8f9fa;
  font-weight: 500;
  color: #333;
}

.party-table tr:hover {
  background-color: #f5f5f5;
}

.status-badge {
  display: inline-block;
  padding: 3px 8px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.status-badge.active {
  background-color: #e3f2fd;
  color: #2196f3;
}

.status-badge.transfer {
  background-color: #fff8e1;
  color: #ffc107;
}

.status-badge.retired {
  background-color: #f5f5f5;
  color: #9e9e9e;
}

.action-cell {
  white-space: nowrap;
}

.btn-link {
  background: none;
  border: none;
  color: #1976d2;
  cursor: pointer;
  padding: 4px 8px;
  margin-right: 8px;
  font-size: 12px;
}

.btn-link:hover {
  text-decoration: underline;
}

.btn-link.danger {
  color: #f44336;
}

/* 卡片视图 */
.member-cards {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
  margin-bottom: 20px;
}

.member-card {
  background-color: white;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
}

.card-header {
  display: flex;
  align-items: center;
  padding: 15px;
  border-bottom: 1px solid #eee;
  position: relative;
}

.member-avatar {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  overflow: hidden;
  margin-right: 15px;
}

.member-avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.member-info {
  flex: 1;
}

.member-name {
  font-size: 16px;
  font-weight: 500;
  margin-bottom: 5px;
}

.member-meta {
  font-size: 14px;
  color: #666;
}

.member-status {
  position: absolute;
  top: 15px;
  right: 15px;
  padding: 3px 8px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.member-status.active {
  background-color: #e3f2fd;
  color: #2196f3;
}

.member-status.transfer {
  background-color: #fff8e1;
  color: #ffc107;
}

.member-status.retired {
  background-color: #f5f5f5;
  color: #9e9e9e;
}

.card-body {
  padding: 15px;
}

.info-row {
  display: flex;
  margin-bottom: 10px;
}

.info-label {
  width: 80px;
  font-size: 14px;
  color: #666;
}

.info-value {
  flex: 1;
  font-size: 14px;
}

.card-footer {
  display: flex;
  border-top: 1px solid #eee;
}

.card-btn {
  flex: 1;
  padding: 10px;
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 5px;
  border: none;
  background: none;
  cursor: pointer;
  font-size: 14px;
}

.card-btn:not(:last-child) {
  border-right: 1px solid #eee;
}

.card-btn.view-btn {
  color: #2196f3;
}

.card-btn.edit-btn {
  color: #4caf50;
}

.card-btn.delete-btn {
  color: #f44336;
}

/* 分页 */
.pagination {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: white;
  padding: 15px 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

.pagination-controls {
  display: flex;
  align-items: center;
  gap: 10px;
}

.pagination-controls button {
  background: #f5f5f5;
  border: 1px solid #ddd;
  padding: 6px 12px;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.pagination-controls button:hover:not(:disabled) {
  background: #e0e0e0;
}

.pagination-controls button:disabled {
  opacity: 0.5;
  cursor: not-allowed;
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
  background-color: white;
  border-radius: 8px;
  width: 600px;
  max-width: 90%;
  max-height: 90vh;
  overflow-y: auto;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.15);
}

.confirm-modal {
  width: 400px;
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

.modal-footer {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  padding: 15px 20px;
  border-top: 1px solid #eee;
}

.cancel-btn, .submit-btn, .delete-btn {
  padding: 8px 15px;
  border-radius: 4px;
  font-size: 14px;
  cursor: pointer;
}

.cancel-btn {
  background-color: white;
  color: #333;
  border: 1px solid #ddd;
}

.submit-btn {
  background-color: #e74c3c;
  color: white;
  border: none;
}

.delete-btn {
  background-color: #f44336;
  color: white;
  border: none;
}

/* 表单样式 */
.form-group {
  margin-bottom: 15px;
}

.form-row {
  display: flex;
  gap: 15px;
  margin-bottom: 15px;
}

.form-group.half {
  flex: 1;
}

.form-group label {
  display: block;
  margin-bottom: 5px;
  font-size: 14px;
  color: #666;
}

.form-group input, .form-group select {
  width: 100%;
  padding: 8px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

/* 确认删除消息 */
.confirm-message {
  text-align: center;
  font-size: 16px;
  margin: 20px 0;
}

.highlight {
  font-weight: 600;
  color: #e74c3c;
}

/* 党员详情样式 */
.member-detail {
  display: flex;
  flex-direction: column;
}

.detail-header {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
}

.detail-avatar {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  overflow: hidden;
  margin-right: 20px;
}

.detail-avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.detail-basic {
  flex: 1;
}

.detail-name {
  font-size: 20px;
  font-weight: 600;
  margin-bottom: 5px;
}

.detail-meta {
  font-size: 14px;
  color: #666;
  margin-bottom: 5px;
}

.detail-branch {
  font-size: 14px;
  color: #e74c3c;
  font-weight: 500;
}

.detail-content {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.detail-section {
  border: 1px solid #eee;
  border-radius: 8px;
  overflow: hidden;
}

.section-title {
  margin: 0;
  padding: 12px 15px;
  background-color: #f8f9fa;
  font-size: 16px;
  font-weight: 500;
  border-bottom: 1px solid #eee;
}

.detail-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 15px;
  padding: 15px;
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
  font-size: 16px;
  font-weight: 500;
}

.dues-records, .activity-records {
  padding: 15px;
}

.dues-record, .activity-record {
  display: flex;
  justify-content: space-between;
  padding: 10px;
  border-bottom: 1px solid #eee;
}

.record-date, .activity-name {
  font-weight: 500;
}

.record-amount, .activity-date {
  color: #666;
}

.record-status, .activity-status {
  font-size: 12px;
  padding: 2px 6px;
  border-radius: 12px;
}

.record-status.paid, .activity-status.attended {
  background-color: #e8f5e9;
  color: #4caf50;
}

.record-status.unpaid, .activity-status.absent {
  background-color: #ffebee;
  color: #f44336;
}

.empty-records {
  text-align: center;
  padding: 20px;
  color: #999;
}

/* 响应式样式 */
@media (max-width: 1200px) {
  .stats-cards {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .header-actions {
    flex-direction: column;
    gap: 10px;
  }
  
  .search-box {
    width: 100%;
  }
  
  .stats-cards {
    grid-template-columns: 1fr;
  }
  
  .detail-grid {
    grid-template-columns: 1fr;
  }
  
  .form-row {
    flex-direction: column;
    gap: 15px;
  }
}
</style>