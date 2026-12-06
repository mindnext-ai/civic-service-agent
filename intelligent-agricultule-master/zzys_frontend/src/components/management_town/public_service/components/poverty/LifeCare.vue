<template>
  <div class="life-care">
    <!-- 功能导航 -->
    <div class="function-nav">
      <div 
        v-for="tab in tabs" 
        :key="tab.key"
        :class="['nav-item', { active: currentTab === tab.key }]"
        @click="currentTab = tab.key"
      >
        <component :is="tab.icon" class="nav-icon" />
        <span>{{ tab.label }}</span>
      </div>
    </div>

    <!-- 照料需求 -->
    <div v-if="currentTab === 'needs'" class="content-section">
      <div class="section-header">
        <h3>照料需求</h3>
        <div class="header-actions">
          <button class="btn-primary" @click="addNeeds">
            <Plus class="btn-icon" />
            新增需求
          </button>
        </div>
      </div>

      <div class="table-container">
        <table class="data-table">
          <thead>
            <tr>
              <th>姓名</th>
              <th>身份证号</th>
              <th>照料等级</th>
              <th>照料项目</th>
              <th>照料频次</th>
              <th>特殊要求</th>
              <th>状态</th>
              <th>操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in needsList" :key="item.id">
              <td>{{ item.name }}</td>
              <td>{{ item.idCard }}</td>
              <td>{{ item.level }}</td>
              <td>{{ item.items.join('、') }}</td>
              <td>{{ item.frequency }}</td>
              <td>{{ item.requirements }}</td>
              <td>
                <span :class="['status-tag', item.status]">
                  {{ statusMap[item.status] }}
                </span>
              </td>
              <td>
                <button class="btn-text" @click="viewNeeds(item)">查看</button>
                <button class="btn-text" @click="editNeeds(item)">编辑</button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>

      <!-- 分页 -->
      <div class="pagination">
        <button 
          class="btn-page" 
          :disabled="currentPage === 1"
          @click="currentPage--"
        >
          <ChevronLeft />
        </button>
        <span class="page-info">第 {{ currentPage }} 页</span>
        <button 
          class="btn-page"
          :disabled="currentPage === totalPages"
          @click="currentPage++"
        >
          <ChevronRight />
        </button>
      </div>
    </div>

    <!-- 照料人员 -->
    <div v-if="currentTab === 'staff'" class="content-section">
      <div class="section-header">
        <h3>照料人员</h3>
        <div class="header-actions">
          <div class="search-box">
            <input 
              type="text" 
              v-model="staffForm.keyword"
              placeholder="输入姓名/联系电话"
            >
            <Search class="search-icon" />
          </div>
          <button class="btn-primary" @click="addStaff">
            <UserPlus class="btn-icon" />
            新增人员
          </button>
        </div>
      </div>

      <div class="filter-bar">
        <div class="filter-group">
          <label>人员类型：</label>
          <select v-model="staffForm.type">
            <option value="">全部</option>
            <option value="full-time">专职照料</option>
            <option value="part-time">兼职照料</option>
            <option value="volunteer">志愿者</option>
          </select>
        </div>
        <div class="filter-group">
          <label>工作状态：</label>
          <select v-model="staffForm.status">
            <option value="">全部</option>
            <option value="active">在岗</option>
            <option value="leave">请假</option>
            <option value="resigned">离职</option>
          </select>
        </div>
        <button class="btn-primary" @click="searchStaff">
          <Search class="btn-icon" />
          查询
        </button>
        <button class="btn-secondary" @click="resetStaff">
          <RefreshCw class="btn-icon" />
          重置
        </button>
      </div>

      <div class="table-container">
        <table class="data-table">
          <thead>
            <tr>
              <th>姓名</th>
              <th>联系电话</th>
              <th>人员类型</th>
              <th>服务区域</th>
              <th>服务对象</th>
              <th>工作状态</th>
              <th>入职时间</th>
              <th>操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in staffList" :key="item.id">
              <td>{{ item.name }}</td>
              <td>{{ item.phone }}</td>
              <td>{{ item.type }}</td>
              <td>{{ item.area }}</td>
              <td>{{ item.serviceCount }}人</td>
              <td>
                <span :class="['status-tag', item.status]">
                  {{ statusMap[item.status] }}
                </span>
              </td>
              <td>{{ item.joinDate }}</td>
              <td>
                <button class="btn-text" @click="viewStaff(item)">详情</button>
                <button class="btn-text" @click="editStaff(item)">编辑</button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>

      <!-- 分页 -->
      <div class="pagination">
        <button 
          class="btn-page" 
          :disabled="staffPage === 1"
          @click="staffPage--"
        >
          <ChevronLeft />
        </button>
        <span class="page-info">第 {{ staffPage }} 页</span>
        <button 
          class="btn-page"
          :disabled="staffPage === staffTotalPages"
          @click="staffPage++"
        >
          <ChevronRight />
        </button>
      </div>
    </div>

    <!-- 照料记录 -->
    <div v-if="currentTab === 'record'" class="content-section">
      <div class="section-header">
        <h3>照料记录</h3>
        <div class="header-actions">
          <div class="search-box">
            <input 
              type="text" 
              v-model="recordForm.keyword"
              placeholder="输入服务对象/照料人员"
            >
            <Search class="search-icon" />
          </div>
          <button class="btn-secondary" @click="exportRecord">
            <FileDown class="btn-icon" />
            导出记录
          </button>
        </div>
      </div>

      <div class="filter-bar">
        <div class="filter-group">
          <label>照料项目：</label>
          <select v-model="recordForm.item">
            <option value="">全部</option>
            <option value="daily">日常生活照料</option>
            <option value="medical">医疗护理</option>
            <option value="mental">精神慰藉</option>
          </select>
        </div>
        <div class="filter-group">
          <label>时间范围：</label>
          <input 
            type="date" 
            v-model="recordForm.startDate"
            placeholder="开始日期"
          >
          <span class="date-separator">至</span>
          <input 
            type="date" 
            v-model="recordForm.endDate"
            placeholder="结束日期"
          >
        </div>
        <button class="btn-primary" @click="searchRecords">
          <Search class="btn-icon" />
          查询
        </button>
        <button class="btn-secondary" @click="resetRecord">
          <RefreshCw class="btn-icon" />
          重置
        </button>
      </div>

      <div class="table-container">
        <table class="data-table">
          <thead>
            <tr>
              <th>服务对象</th>
              <th>照料人员</th>
              <th>照料项目</th>
              <th>照料时间</th>
              <th>照料时长</th>
              <th>照料评价</th>
              <th>操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in recordList" :key="item.id">
              <td>{{ item.recipient }}</td>
              <td>{{ item.caregiver }}</td>
              <td>{{ item.item }}</td>
              <td>{{ item.serviceTime }}</td>
              <td>{{ item.duration }}小时</td>
              <td>
                <span :class="['status-tag', item.rating]">
                  {{ ratingMap[item.rating] }}
                </span>
              </td>
              <td>
                <button class="btn-text" @click="viewRecord(item)">
                  详情
                </button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>

      <!-- 分页 -->
      <div class="pagination">
        <button 
          class="btn-page" 
          :disabled="recordPage === 1"
          @click="recordPage--"
        >
          <ChevronLeft />
        </button>
        <span class="page-info">第 {{ recordPage }} 页</span>
        <button 
          class="btn-page"
          :disabled="recordPage === recordTotalPages"
          @click="recordPage++"
        >
          <ChevronRight />
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import {
  UserCog,
  Users,
  CalendarCheck,
  Plus,
  UserPlus,
  Search,
  RefreshCw,
  FileDown,
  ChevronLeft,
  ChevronRight
} from 'lucide-vue-next'

// 标签页配置
const tabs = [
  { key: 'needs', label: '照料需求', icon: UserCog },
  { key: 'staff', label: '照料人员', icon: Users },
  { key: 'record', label: '照料记录', icon: CalendarCheck }
]

const currentTab = ref('needs')

// 状态映射
const statusMap = {
  active: '在岗',
  leave: '请假',
  resigned: '离职',
  pending: '待分配',
  assigned: '已分配',
  completed: '已完成'
}

const ratingMap = {
  excellent: '非常满意',
  good: '满意',
  fair: '一般',
  poor: '不满意'
}

// 照料需求数据
const currentPage = ref(1)
const totalPages = ref(10)
const needsList = ref([
  {
    id: 1,
    name: '张三',
    idCard: '330102199001011234',
    level: '重度照料',
    items: ['日常生活照料', '医疗护理'],
    frequency: '每日两次',
    requirements: '需要专业护理人员',
    status: 'pending'
  },
  // 更多测试数据...
])

// 照料人员数据
const staffForm = reactive({
  keyword: '',
  type: '',
  status: ''
})

const staffPage = ref(1)
const staffTotalPages = ref(10)
const staffList = ref([
  {
    id: 1,
    name: '李四',
    phone: '13800138000',
    type: '专职照料',
    area: '西湖区',
    serviceCount: 5,
    status: 'active',
    joinDate: '2024-01-01'
  },
  // 更多测试数据...
])

// 照料记录数据
const recordForm = reactive({
  keyword: '',
  item: '',
  startDate: '',
  endDate: ''
})

const recordPage = ref(1)
const recordTotalPages = ref(10)
const recordList = ref([
  {
    id: 1,
    recipient: '张三',
    caregiver: '李四',
    item: '日常生活照料',
    serviceTime: '2024-03-15 09:00:00',
    duration: 2,
    rating: 'excellent'
  },
  // 更多测试数据...
])

// 照料需求方法
const addNeeds = () => {
  console.log('新增照料需求')
}

const viewNeeds = (item) => {
  console.log('查看照料需求', item)
}

const editNeeds = (item) => {
  console.log('编辑照料需求', item)
}

// 照料人员方法
const addStaff = () => {
  console.log('新增照料人员')
}

const searchStaff = () => {
  console.log('搜索照料人员', staffForm)
}

const resetStaff = () => {
  Object.keys(staffForm).forEach(key => {
    staffForm[key] = ''
  })
}

const viewStaff = (item) => {
  console.log('查看照料人员', item)
}

const editStaff = (item) => {
  console.log('编辑照料人员', item)
}

// 照料记录方法
const exportRecord = () => {
  console.log('导出照料记录')
}

const searchRecords = () => {
  console.log('搜索照料记录', recordForm)
}

const resetRecord = () => {
  Object.keys(recordForm).forEach(key => {
    recordForm[key] = ''
  })
}

const viewRecord = (item) => {
  console.log('查看照料记录', item)
}
</script>

<style scoped>
.life-care {
  padding: 20px;
}

/* 功能导航样式 */
.function-nav {
  display: flex;
  background: white;
  border-radius: 8px;
  margin-bottom: 20px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}

.nav-item {
  padding: 12px 24px;
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  border-right: 1px solid #e9ecef;
}

.nav-item:last-child {
  border-right: none;
}

.nav-item.active {
  background: #e3f2fd;
  color: #27ae60;
}

.nav-icon {
  width: 18px;
  height: 18px;
}

/* 内容区域样式 */
.content-section {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.section-header h3 {
  margin: 0;
  font-size: 18px;
  color: #2c3e50;
}

.header-actions {
  display: flex;
  gap: 12px;
}

/* 按钮样式 */
.btn-primary,
.btn-secondary,
.btn-text,
.btn-page {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 8px 16px;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
  border: none;
  transition: all 0.3s;
}

.btn-primary {
  background: #27ae60;
  color: white;
}

.btn-primary:hover {
  background: #219a52;
}

.btn-secondary {
  background: white;
  border: 1px solid #27ae60;
  color: #27ae60;
}

.btn-secondary:hover {
  background: #f0fff4;
}

.btn-text {
  background: none;
  color: #27ae60;
  padding: 4px 8px;
}

.btn-text:hover {
  background: #f0fff4;
}

.btn-page {
  background: white;
  border: 1px solid #e2e8f0;
  padding: 6px 10px;
}

.btn-page:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.btn-icon {
  width: 16px;
  height: 16px;
}

/* 搜索框样式 */
.search-box {
  position: relative;
  width: 300px;
}

.search-box input {
  width: 100%;
  padding: 8px 12px;
  padding-right: 36px;
  border: 1px solid #e2e8f0;
  border-radius: 4px;
  font-size: 14px;
}

.search-icon {
  position: absolute;
  right: 12px;
  top: 50%;
  transform: translateY(-50%);
  width: 16px;
  height: 16px;
  color: #a0aec0;
}

/* 表格样式 */
.table-container {
  overflow-x: auto;
  margin-bottom: 20px;
}

.data-table {
  width: 100%;
  border-collapse: collapse;
}

.data-table th,
.data-table td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #e2e8f0;
}

.data-table th {
  background: #f8f9fa;
  font-weight: 600;
  color: #2c3e50;
}

.data-table tr:hover {
  background: #f8f9fa;
}

/* 状态标签样式 */
.status-tag {
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 12px;
}

.status-tag.active {
  background: #d4edda;
  color: #155724;
}

.status-tag.leave {
  background: #fff3cd;
  color: #856404;
}

.status-tag.resigned {
  background: #f8d7da;
  color: #721c24;
}

.status-tag.pending {
  background: #fff3cd;
  color: #856404;
}

.status-tag.assigned {
  background: #cce5ff;
  color: #004085;
}

.status-tag.completed {
  background: #d4edda;
  color: #155724;
}

.status-tag.excellent {
  background: #d4edda;
  color: #155724;
}

.status-tag.good {
  background: #cce5ff;
  color: #004085;
}

.status-tag.fair {
  background: #fff3cd;
  color: #856404;
}

.status-tag.poor {
  background: #f8d7da;
  color: #721c24;
}

/* 分页样式 */
.pagination {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 12px;
}

.page-info {
  color: #4a5568;
  font-size: 14px;
}

/* 筛选栏样式 */
.filter-bar {
  display: flex;
  flex-wrap: wrap;
  gap: 16px;
  margin-bottom: 20px;
  padding: 16px;
  background: #f8f9fa;
  border-radius: 8px;
}

.filter-group {
  display: flex;
  align-items: center;
  gap: 8px;
}

.filter-group label {
  color: #4a5568;
  white-space: nowrap;
}

.filter-group select,
.filter-group input {
  padding: 6px 10px;
  border: 1px solid #e2e8f0;
  border-radius: 4px;
  font-size: 14px;
}

.date-separator {
  color: #4a5568;
}
</style> 