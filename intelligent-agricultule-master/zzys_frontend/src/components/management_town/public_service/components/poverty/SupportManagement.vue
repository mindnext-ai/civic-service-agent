<template>
  <div class="support-management">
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

    <!-- 供养标准 -->
    <div v-if="currentTab === 'standard'" class="content-section">
      <div class="section-header">
        <h3>供养标准</h3>
        <div class="header-actions">
          <button class="btn-primary" @click="addStandard">
            <Plus class="btn-icon" />
            新增标准
          </button>
        </div>
      </div>

      <div class="table-container">
        <table class="data-table">
          <thead>
            <tr>
              <th>供养类型</th>
              <th>标准金额</th>
              <th>生活补助</th>
              <th>照料补助</th>
              <th>执行时间</th>
              <th>状态</th>
              <th>操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in standardList" :key="item.id">
              <td>{{ item.type }}</td>
              <td>¥{{ item.amount }}/月</td>
              <td>¥{{ item.livingAllowance }}/月</td>
              <td>¥{{ item.careAllowance }}/月</td>
              <td>{{ item.startDate }}</td>
              <td>
                <span :class="['status-tag', item.status]">
                  {{ statusMap[item.status] }}
                </span>
              </td>
              <td>
                <button class="btn-text" @click="editStandard(item)">编辑</button>
                <button class="btn-text" @click="viewStandardHistory(item)">历史</button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>

    <!-- 资金发放 -->
    <div v-if="currentTab === 'payment'" class="content-section">
      <div class="section-header">
        <h3>资金发放</h3>
        <div class="header-actions">
          <button class="btn-primary" @click="startPayment">
            <CreditCard class="btn-icon" />
            发起发放
          </button>
          <button class="btn-secondary" @click="batchImport">
            <FileUp class="btn-icon" />
            批量导入
          </button>
        </div>
      </div>

      <div class="filter-bar">
        <div class="filter-group">
          <label>发放月份：</label>
          <input type="month" v-model="paymentForm.month">
        </div>
        <div class="filter-group">
          <label>供养类型：</label>
          <select v-model="paymentForm.type">
            <option value="">全部</option>
            <option value="centralized">集中供养</option>
            <option value="scattered">分散供养</option>
          </select>
        </div>
        <button class="btn-primary" @click="searchPayment">
          <Search class="btn-icon" />
          查询
        </button>
        <button class="btn-secondary" @click="resetPayment">
          <RefreshCw class="btn-icon" />
          重置
        </button>
      </div>

      <div class="table-container">
        <table class="data-table">
          <thead>
            <tr>
              <th>
                <input 
                  type="checkbox" 
                  :checked="selectAll"
                  @change="toggleSelectAll"
                >
              </th>
              <th>姓名</th>
              <th>身份证号</th>
              <th>供养类型</th>
              <th>发放金额</th>
              <th>发放状态</th>
              <th>操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in paymentList" :key="item.id">
              <td>
                <input 
                  type="checkbox"
                  v-model="item.selected"
                  @change="updateSelectAll"
                >
              </td>
              <td>{{ item.name }}</td>
              <td>{{ item.idCard }}</td>
              <td>{{ item.type }}</td>
              <td>¥{{ item.amount }}</td>
              <td>
                <span :class="['status-tag', item.status]">
                  {{ statusMap[item.status] }}
                </span>
              </td>
              <td>
                <button 
                  class="btn-text" 
                  @click="viewPaymentDetail(item)"
                >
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

    <!-- 发放记录 -->
    <div v-if="currentTab === 'record'" class="content-section">
      <div class="section-header">
        <h3>发放记录</h3>
        <div class="header-actions">
          <button class="btn-secondary" @click="exportRecord">
            <FileDown class="btn-icon" />
            导出记录
          </button>
        </div>
      </div>

      <div class="filter-bar">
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
        <div class="filter-group">
          <label>发放状态：</label>
          <select v-model="recordForm.status">
            <option value="">全部</option>
            <option value="success">发放成功</option>
            <option value="failed">发放失败</option>
            <option value="pending">待发放</option>
          </select>
        </div>
        <button class="btn-primary" @click="searchRecord">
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
              <th>批次号</th>
              <th>发放月份</th>
              <th>发放人数</th>
              <th>发放总额</th>
              <th>发放时间</th>
              <th>发放状态</th>
              <th>操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in recordList" :key="item.id">
              <td>{{ item.batchNo }}</td>
              <td>{{ item.month }}</td>
              <td>{{ item.count }}人</td>
              <td>¥{{ item.totalAmount }}</td>
              <td>{{ item.paymentTime }}</td>
              <td>
                <span :class="['status-tag', item.status]">
                  {{ statusMap[item.status] }}
                </span>
              </td>
              <td>
                <button class="btn-text" @click="viewRecordDetail(item)">
                  详情
                </button>
                <button 
                  v-if="item.status === 'failed'"
                  class="btn-text" 
                  @click="retryPayment(item)"
                >
                  重试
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
  Wallet,
  CreditCard,
  History,
  Plus,
  FileUp,
  FileDown,
  Search,
  RefreshCw,
  ChevronLeft,
  ChevronRight
} from 'lucide-vue-next'

// 标签页配置
const tabs = [
  { key: 'standard', label: '供养标准', icon: Wallet },
  { key: 'payment', label: '资金发放', icon: CreditCard },
  { key: 'record', label: '发放记录', icon: History }
]

const currentTab = ref('standard')

// 状态映射
const statusMap = {
  active: '生效中',
  inactive: '已停用',
  pending: '待发放',
  processing: '发放中',
  success: '发放成功',
  failed: '发放失败'
}

// 供养标准数据
const standardList = ref([
  {
    id: 1,
    type: '集中供养',
    amount: 1500,
    livingAllowance: 1000,
    careAllowance: 500,
    startDate: '2024-01-01',
    status: 'active'
  },
  // 更多测试数据...
])

// 资金发放数据
const paymentForm = reactive({
  month: '',
  type: ''
})

const selectAll = ref(false)
const currentPage = ref(1)
const totalPages = ref(10)

const paymentList = ref([
  {
    id: 1,
    name: '张三',
    idCard: '330102199001011234',
    type: '集中供养',
    amount: 1500,
    status: 'pending',
    selected: false
  },
  // 更多测试数据...
])

// 发放记录数据
const recordForm = reactive({
  startDate: '',
  endDate: '',
  status: ''
})

const recordPage = ref(1)
const recordTotalPages = ref(10)

const recordList = ref([
  {
    id: 1,
    batchNo: 'B202403150001',
    month: '2024-03',
    count: 100,
    totalAmount: 150000,
    paymentTime: '2024-03-15 10:00:00',
    status: 'success'
  },
  // 更多测试数据...
])

// 供养标准方法
const addStandard = () => {
  console.log('新增供养标准')
}

const editStandard = (item) => {
  console.log('编辑供养标准', item)
}

const viewStandardHistory = (item) => {
  console.log('查看标准历史', item)
}

// 资金发放方法
const startPayment = () => {
  console.log('发起资金发放')
}

const batchImport = () => {
  console.log('批量导入发放数据')
}

const searchPayment = () => {
  console.log('搜索发放数据', paymentForm)
}

const resetPayment = () => {
  Object.keys(paymentForm).forEach(key => {
    paymentForm[key] = ''
  })
}

const toggleSelectAll = () => {
  selectAll.value = !selectAll.value
  paymentList.value.forEach(item => {
    item.selected = selectAll.value
  })
}

const updateSelectAll = () => {
  selectAll.value = paymentList.value.every(item => item.selected)
}

const viewPaymentDetail = (item) => {
  console.log('查看发放详情', item)
}

// 发放记录方法
const exportRecord = () => {
  console.log('导出发放记录')
}

const searchRecord = () => {
  console.log('搜索发放记录', recordForm)
}

const resetRecord = () => {
  Object.keys(recordForm).forEach(key => {
    recordForm[key] = ''
  })
}

const viewRecordDetail = (item) => {
  console.log('查看记录详情', item)
}

const retryPayment = (item) => {
  console.log('重试发放', item)
}
</script>

<style scoped>
.support-management {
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

.status-tag.inactive {
  background: #f8d7da;
  color: #721c24;
}

.status-tag.pending {
  background: #fff3cd;
  color: #856404;
}

.status-tag.processing {
  background: #cce5ff;
  color: #004085;
}

.status-tag.success {
  background: #d4edda;
  color: #155724;
}

.status-tag.failed {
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

/* 复选框样式 */
input[type="checkbox"] {
  width: 16px;
  height: 16px;
  cursor: pointer;
}
</style> 