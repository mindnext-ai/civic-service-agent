<template>
  <div class="housing-support">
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

    <!-- 住房评估 -->
    <div v-if="currentTab === 'assessment'" class="content-section">
      <div class="section-header">
        <h3>住房评估</h3>
        <div class="header-actions">
          <button class="btn-primary" @click="addAssessment">
            <Plus class="btn-icon" />
            新增评估
          </button>
        </div>
      </div>

      <div class="table-container">
        <table class="data-table">
          <thead>
            <tr>
              <th>评估对象</th>
              <th>身份证号</th>
              <th>住房地址</th>
              <th>房屋面积</th>
              <th>评估结果</th>
              <th>评估时间</th>
              <th>操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in assessmentList" :key="item.id">
              <td>{{ item.name }}</td>
              <td>{{ item.idCard }}</td>
              <td>{{ item.address }}</td>
              <td>{{ item.area }}㎡</td>
              <td>
                <span :class="['status-tag', item.result]">
                  {{ resultMap[item.result] }}
                </span>
              </td>
              <td>{{ item.assessmentDate }}</td>
              <td>
                <button class="btn-text" @click="viewAssessment(item)">查看</button>
                <button class="btn-text" @click="editAssessment(item)">编辑</button>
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

    <!-- 维修申请 -->
    <div v-if="currentTab === 'repair'" class="content-section">
      <div class="section-header">
        <h3>维修申请</h3>
        <div class="header-actions">
          <button class="btn-primary" @click="submitRepair">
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
            <label>住房地址</label>
            <input v-model="form.address" type="text" placeholder="请输入住房地址">
          </div>
        </div>

        <!-- 维修信息 -->
        <div class="form-section">
          <h4>维修信息</h4>
          <div class="form-group">
            <label>维修类型</label>
            <select v-model="form.repairType">
              <option value="">请选择</option>
              <option value="structure">房屋结构</option>
              <option value="water">水电设施</option>
              <option value="security">安全设施</option>
              <option value="other">其他</option>
            </select>
          </div>
          <div class="form-group">
            <label>紧急程度</label>
            <select v-model="form.urgency">
              <option value="">请选择</option>
              <option value="high">紧急</option>
              <option value="medium">一般</option>
              <option value="low">不紧急</option>
            </select>
          </div>
          <div class="form-group">
            <label>预估费用</label>
            <input v-model="form.estimatedCost" type="number" placeholder="请输入预估费用">
          </div>
        </div>

        <!-- 问题描述 -->
        <div class="form-section">
          <h4>问题描述</h4>
          <div class="form-group">
            <label>维修内容</label>
            <textarea 
              v-model="form.description" 
              placeholder="请详细描述需要维修的内容和具体问题"
              rows="4"
            ></textarea>
          </div>
          <div class="form-group">
            <label>现场照片</label>
            <div class="upload-group">
              <button class="btn-upload">
                <Upload class="btn-icon" />
                上传照片
              </button>
              <span class="upload-tip">支持jpg、png格式，大小不超过5M</span>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 住房档案 -->
    <div v-if="currentTab === 'archive'" class="content-section">
      <div class="section-header">
        <h3>住房档案</h3>
        <div class="header-actions">
          <div class="search-box">
            <input 
              type="text" 
              v-model="archiveForm.keyword"
              placeholder="输入姓名/身份证号/地址"
            >
            <Search class="search-icon" />
          </div>
        </div>
      </div>

      <div class="filter-bar">
        <div class="filter-group">
          <label>房屋类型：</label>
          <select v-model="archiveForm.type">
            <option value="">全部</option>
            <option value="owned">自有住房</option>
            <option value="rented">租赁住房</option>
            <option value="temporary">临时安置</option>
          </select>
        </div>
        <div class="filter-group">
          <label>房屋状况：</label>
          <select v-model="archiveForm.condition">
            <option value="">全部</option>
            <option value="good">良好</option>
            <option value="normal">一般</option>
            <option value="poor">较差</option>
          </select>
        </div>
        <button class="btn-primary" @click="searchArchives">
          <Search class="btn-icon" />
          查询
        </button>
        <button class="btn-secondary" @click="resetArchive">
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
              <th>住房地址</th>
              <th>房屋类型</th>
              <th>房屋面积</th>
              <th>房屋状况</th>
              <th>最近评估</th>
              <th>操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in archiveList" :key="item.id">
              <td>{{ item.name }}</td>
              <td>{{ item.idCard }}</td>
              <td>{{ item.address }}</td>
              <td>{{ item.type }}</td>
              <td>{{ item.area }}㎡</td>
              <td>
                <span :class="['status-tag', item.condition]">
                  {{ conditionMap[item.condition] }}
                </span>
              </td>
              <td>{{ item.lastAssessment }}</td>
              <td>
                <button class="btn-text" @click="viewArchive(item)">
                  详情
                </button>
                <button class="btn-text" @click="editArchive(item)">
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
          :disabled="archivePage === 1"
          @click="archivePage--"
        >
          <ChevronLeft />
        </button>
        <span class="page-info">第 {{ archivePage }} 页</span>
        <button 
          class="btn-page"
          :disabled="archivePage === archiveTotalPages"
          @click="archivePage++"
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
  HomeCheck,
  Wrench,
  ClipboardList,
  Plus,
  Save,
  Upload,
  Search,
  RefreshCw,
  ChevronLeft,
  ChevronRight
} from 'lucide-vue-next'

// 标签页配置
const tabs = [
  { key: 'assessment', label: '住房评估', icon: HomeCheck },
  { key: 'repair', label: '维修申请', icon: Wrench },
  { key: 'archive', label: '住房档案', icon: ClipboardList }
]

const currentTab = ref('assessment')

// 评估列表数据
const currentPage = ref(1)
const totalPages = ref(10)
const resultMap = {
  good: '良好',
  normal: '一般',
  poor: '较差',
  danger: '危险'
}

const assessmentList = ref([
  {
    id: 1,
    name: '张三',
    idCard: '330102199001011234',
    address: '杭州市西湖区文三路 100 号',
    area: 60,
    result: 'normal',
    assessmentDate: '2024-03-15'
  },
  // 更多测试数据...
])

// 维修申请表单
const form = reactive({
  name: '',
  idCard: '',
  phone: '',
  address: '',
  repairType: '',
  urgency: '',
  estimatedCost: '',
  description: ''
})

// 档案查询表单
const archiveForm = reactive({
  keyword: '',
  type: '',
  condition: ''
})

const archivePage = ref(1)
const archiveTotalPages = ref(10)
const conditionMap = {
  good: '良好',
  normal: '一般',
  poor: '较差'
}

const archiveList = ref([
  {
    id: 1,
    name: '李四',
    idCard: '330102199001011235',
    address: '杭州市西湖区文三路 200 号',
    type: '自有住房',
    area: 80,
    condition: 'good',
    lastAssessment: '2024-02-01'
  },
  // 更多测试数据...
])

// 评估相关方法
const addAssessment = () => {
  console.log('新增评估')
}

const viewAssessment = (item) => {
  console.log('查看评估', item)
}

const editAssessment = (item) => {
  console.log('编辑评估', item)
}

// 维修相关方法
const submitRepair = () => {
  console.log('提交维修申请', form)
}

// 档案相关方法
const searchArchives = () => {
  console.log('搜索档案', archiveForm)
}

const resetArchive = () => {
  Object.keys(archiveForm).forEach(key => {
    archiveForm[key] = ''
  })
}

const viewArchive = (item) => {
  console.log('查看档案', item)
}

const editArchive = (item) => {
  console.log('编辑档案', item)
}
</script>

<style scoped>
.housing-support {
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

.status-tag.good {
  background: #d4edda;
  color: #155724;
}

.status-tag.normal {
  background: #fff3cd;
  color: #856404;
}

.status-tag.poor {
  background: #f8d7da;
  color: #721c24;
}

.status-tag.danger {
  background: #dc3545;
  color: white;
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