<template>
  <div class="object-identification">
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

    <!-- 新增申请表单 -->
    <div v-if="currentTab === 'application'" class="content-section">
      <div class="section-header">
        <h3>新增申请</h3>
        <div class="header-actions">
          <button class="btn-primary" @click="submitApplication">
            <Save class="btn-icon" />
            保存申请
          </button>
        </div>
      </div>

      <div class="form-grid">
        <!-- 基本信息 -->
        <div class="form-section">
          <h4>基本信息</h4>
          <div class="form-group">
            <label>申请人姓名</label>
            <input v-model="form.name" type="text" placeholder="请输入姓名">
          </div>
          <div class="form-group">
            <label>身份证号</label>
            <input v-model="form.idCard" type="text" placeholder="请输入身份证号">
          </div>
          <div class="form-group">
            <label>联系电话</label>
            <input v-model="form.phone" type="text" placeholder="请输入联系电话">
          </div>
          <div class="form-group">
            <label>家庭住址</label>
            <input v-model="form.address" type="text" placeholder="请输入家庭住址">
          </div>
        </div>

        <!-- 申请条件 -->
        <div class="form-section">
          <h4>申请条件</h4>
          <div class="form-group">
            <label>劳动能力</label>
            <select v-model="form.laborAbility">
              <option value="">请选择</option>
              <option value="none">完全丧失</option>
              <option value="partial">部分丧失</option>
            </select>
          </div>
          <div class="form-group">
            <label>收入来源</label>
            <select v-model="form.incomeSource">
              <option value="">请选择</option>
              <option value="none">无收入来源</option>
              <option value="pension">养老金</option>
              <option value="other">其他来源</option>
            </select>
          </div>
          <div class="form-group">
            <label>赡养情况</label>
            <select v-model="form.support">
              <option value="">请选择</option>
              <option value="none">无法定赡养人</option>
              <option value="unable">赡养人无赡养能力</option>
            </select>
          </div>
        </div>

        <!-- 申请材料 -->
        <div class="form-section">
          <h4>申请材料</h4>
          <div class="form-group">
            <label>身份证复印件</label>
            <div class="upload-group">
              <button class="btn-upload">
                <Upload class="btn-icon" />
                上传文件
              </button>
              <span class="upload-tip">支持jpg、png格式，大小不超过2M</span>
            </div>
          </div>
          <div class="form-group">
            <label>劳动能力鉴定证明</label>
            <div class="upload-group">
              <button class="btn-upload">
                <Upload class="btn-icon" />
                上传文件
              </button>
              <span class="upload-tip">支持pdf格式，大小不超过5M</span>
            </div>
          </div>
          <div class="form-group">
            <label>收入证明</label>
            <div class="upload-group">
              <button class="btn-upload">
                <Upload class="btn-icon" />
                上传文件
              </button>
              <span class="upload-tip">支持pdf格式，大小不超过5M</span>
            </div>
          </div>
        </div>

        <!-- 补充说明 -->
        <div class="form-section">
          <h4>补充说明</h4>
          <div class="form-group">
            <label>申请理由</label>
            <textarea 
              v-model="form.reason" 
              placeholder="请详细说明申请特困供养的原因和困难情况"
              rows="4"
            ></textarea>
          </div>
          <div class="form-group">
            <label>备注信息</label>
            <textarea 
              v-model="form.remarks" 
              placeholder="其他需要说明的情况"
              rows="4"
            ></textarea>
          </div>
        </div>
      </div>
    </div>

    <!-- 资格审核列表 -->
    <div v-if="currentTab === 'review'" class="content-section">
      <div class="section-header">
        <h3>资格审核</h3>
        <div class="header-actions">
          <div class="search-box">
            <input type="text" v-model="searchKeyword" placeholder="搜索申请人姓名/身份证号">
            <Search class="search-icon" />
          </div>
          <button class="btn-secondary" @click="exportReviewList">
            <FileDown class="btn-icon" />
            导出列表
          </button>
        </div>
      </div>

      <div class="table-container">
        <table class="data-table">
          <thead>
            <tr>
              <th>申请人</th>
              <th>身份证号</th>
              <th>申请时间</th>
              <th>申请类型</th>
              <th>当前状态</th>
              <th>操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in reviewList" :key="item.id">
              <td>{{ item.name }}</td>
              <td>{{ item.idCard }}</td>
              <td>{{ item.applyDate }}</td>
              <td>{{ item.type }}</td>
              <td>
                <span :class="['status-tag', item.status]">
                  {{ statusMap[item.status] }}
                </span>
              </td>
              <td>
                <button class="btn-text" @click="viewDetails(item)">查看</button>
                <button 
                  v-if="item.status === 'pending'" 
                  class="btn-text"
                  @click="startReview(item)"
                >
                  审核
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

    <!-- 对象查询 -->
    <div v-if="currentTab === 'query'" class="content-section">
      <div class="section-header">
        <h3>对象查询</h3>
        <div class="header-actions">
          <div class="search-box">
            <input 
              type="text" 
              v-model="queryForm.keyword"
              placeholder="输入姓名/身份证号/联系电话"
            >
            <Search class="search-icon" />
          </div>
        </div>
      </div>

      <div class="filter-bar">
        <div class="filter-group">
          <label>供养类型：</label>
          <select v-model="queryForm.type">
            <option value="">全部</option>
            <option value="centralized">集中供养</option>
            <option value="scattered">分散供养</option>
          </select>
        </div>
        <div class="filter-group">
          <label>供养状态：</label>
          <select v-model="queryForm.status">
            <option value="">全部</option>
            <option value="active">正常供养</option>
            <option value="suspended">暂停供养</option>
            <option value="terminated">终止供养</option>
          </select>
        </div>
        <div class="filter-group">
          <label>时间范围：</label>
          <input 
            type="date" 
            v-model="queryForm.startDate"
            placeholder="开始日期"
          >
          <span class="date-separator">至</span>
          <input 
            type="date" 
            v-model="queryForm.endDate"
            placeholder="结束日期"
          >
        </div>
        <button class="btn-primary" @click="searchObjects">
          <Search class="btn-icon" />
          查询
        </button>
        <button class="btn-secondary" @click="resetQuery">
          <RefreshCw class="btn-icon" />
          重置
        </button>
      </div>

      <div class="table-container">
        <table class="data-table">
          <thead>
            <tr>
              <th>姓名</th>
              <th>身份证号</th>
              <th>供养类型</th>
              <th>供养标准</th>
              <th>开始时间</th>
              <th>当前状态</th>
              <th>操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in queryResults" :key="item.id">
              <td>{{ item.name }}</td>
              <td>{{ item.idCard }}</td>
              <td>{{ item.type }}</td>
              <td>¥{{ item.standard }}/月</td>
              <td>{{ item.startDate }}</td>
              <td>
                <span :class="['status-tag', item.status]">
                  {{ statusMap[item.status] }}
                </span>
              </td>
              <td>
                <button class="btn-text" @click="viewObjectDetails(item)">
                  详情
                </button>
                <button class="btn-text" @click="editObject(item)">
                  编辑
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
          :disabled="queryCurrentPage === 1"
          @click="queryCurrentPage--"
        >
          <ChevronLeft />
        </button>
        <span class="page-info">第 {{ queryCurrentPage }} 页</span>
        <button 
          class="btn-page"
          :disabled="queryCurrentPage === queryTotalPages"
          @click="queryCurrentPage++"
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
  FilePlus,
  ClipboardCheck,
  FileSearch,
  Save,
  Upload,
  Search,
  FileDown,
  ChevronLeft,
  ChevronRight,
  RefreshCw
} from 'lucide-vue-next'

// 标签页配置
const tabs = [
  { key: 'application', label: '新增申请', icon: FilePlus },
  { key: 'review', label: '资格审核', icon: ClipboardCheck },
  { key: 'query', label: '对象查询', icon: FileSearch }
]

const currentTab = ref('application')

// 申请表单数据
const form = reactive({
  name: '',
  idCard: '',
  phone: '',
  address: '',
  laborAbility: '',
  incomeSource: '',
  support: '',
  reason: '',
  remarks: ''
})

// 审核列表数据
const searchKeyword = ref('')
const currentPage = ref(1)
const totalPages = ref(10)
const reviewList = ref([
  {
    id: 1,
    name: '张三',
    idCard: '330102199001011234',
    applyDate: '2024-03-15',
    type: '集中供养',
    status: 'pending'
  },
  // 更多测试数据...
])

// 状态映射
const statusMap = {
  pending: '待审核',
  reviewing: '审核中',
  approved: '已通过',
  rejected: '已拒绝',
  active: '正常供养',
  suspended: '暂停供养',
  terminated: '终止供养'
}

// 查询表单数据
const queryForm = reactive({
  keyword: '',
  type: '',
  status: '',
  startDate: '',
  endDate: ''
})

const queryCurrentPage = ref(1)
const queryTotalPages = ref(10)
const queryResults = ref([
  {
    id: 1,
    name: '李四',
    idCard: '330102199001011235',
    type: '分散供养',
    standard: 1200,
    startDate: '2024-01-01',
    status: 'active'
  },
  // 更多测试数据...
])

// 方法定义
const submitApplication = () => {
  // 提交申请表单
  console.log('提交申请', form)
}

const exportReviewList = () => {
  // 导出审核列表
  console.log('导出审核列表')
}

const viewDetails = (item) => {
  // 查看申请详情
  console.log('查看详情', item)
}

const startReview = (item) => {
  // 开始审核
  console.log('开始审核', item)
}

const searchObjects = () => {
  // 搜索对象
  console.log('搜索对象', queryForm)
}

const resetQuery = () => {
  // 重置查询表单
  Object.keys(queryForm).forEach(key => {
    queryForm[key] = ''
  })
}

const viewObjectDetails = (item) => {
  // 查看对象详情
  console.log('查看对象详情', item)
}

const editObject = (item) => {
  // 编辑对象信息
  console.log('编辑对象信息', item)
}
</script>

<style scoped>
.object-identification {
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

/* 表单样式 */
.form-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.form-section {
  background: #f8f9fa;
  padding: 20px;
  border-radius: 8px;
}

.form-section h4 {
  margin: 0 0 16px 0;
  color: #2c3e50;
  font-size: 16px;
}

.form-group {
  margin-bottom: 16px;
}

.form-group label {
  display: block;
  margin-bottom: 8px;
  color: #4a5568;
}

.form-group input,
.form-group select,
.form-group textarea {
  width: 100%;
  padding: 8px 12px;
  border: 1px solid #e2e8f0;
  border-radius: 4px;
  font-size: 14px;
}

.form-group textarea {
  resize: vertical;
}

.upload-group {
  display: flex;
  align-items: center;
  gap: 12px;
}

.upload-tip {
  color: #718096;
  font-size: 12px;
}

/* 按钮样式 */
.btn-primary,
.btn-secondary,
.btn-upload,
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

.btn-upload {
  background: #e2e8f0;
  color: #4a5568;
}

.btn-upload:hover {
  background: #cbd5e0;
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

.status-tag.pending {
  background: #fff3cd;
  color: #856404;
}

.status-tag.reviewing {
  background: #cce5ff;
  color: #004085;
}

.status-tag.approved {
  background: #d4edda;
  color: #155724;
}

.status-tag.rejected {
  background: #f8d7da;
  color: #721c24;
}

.status-tag.active {
  background: #d4edda;
  color: #155724;
}

.status-tag.suspended {
  background: #fff3cd;
  color: #856404;
}

.status-tag.terminated {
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