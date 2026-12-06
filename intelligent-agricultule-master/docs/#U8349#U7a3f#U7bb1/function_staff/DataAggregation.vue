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
          <span class="current-page">数据汇总与分发</span>
        </div>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <!-- 标题 -->
        <h1 class="page-title">数据汇总与分发</h1>

        <!-- 数据概览 -->
        <div class="data-overview">
          <div class="overview-card">
            <div class="overview-icon bg-blue">
              <i class="icon-total"></i>
            </div>
            <div class="overview-content">
              <div class="overview-value">{{ dataStats.totalDatasets }}</div>
              <div class="overview-label">总数据集</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="overview-icon bg-green">
              <i class="icon-department"></i>
            </div>
            <div class="overview-content">
              <div class="overview-value">{{ dataStats.departments }}</div>
              <div class="overview-label">部门数量</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="overview-icon bg-orange">
              <i class="icon-recent"></i>
            </div>
            <div class="overview-content">
              <div class="overview-value">{{ dataStats.recentUpdates }}</div>
              <div class="overview-label">近期更新</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="overview-icon bg-red">
              <i class="icon-export"></i>
            </div>
            <div class="overview-content">
              <div class="overview-value">{{ dataStats.exports }}</div>
              <div class="overview-label">导出次数</div>
            </div>
          </div>
        </div>

        <!-- 数据查询面板 -->
        <div class="search-panel">
          <div class="panel-header">
            <h2 class="panel-title">查询条件</h2>
            <div class="panel-actions">
              <button class="btn-collapse" @click="toggleSearchPanel">
                <i :class="isSearchPanelCollapsed ? 'icon-expand' : 'icon-collapse'"></i>
              </button>
            </div>
          </div>
          <div class="panel-body" v-if="!isSearchPanelCollapsed">
            <div class="search-filter-bar">
              <div class="filter-group">
                <div class="filter-item">
                  <label>数据类型</label>
                  <select v-model="dataFilters.type" class="form-control" @change="filterData">
                    <option value="">全部类型</option>
                    <option value="economic">经济普查</option>
                    <option value="population">人口信息</option>
                    <option value="agriculture">农业统计</option>
                    <option value="education">教育数据</option>
                    <option value="health">卫生健康</option>
                    <option value="environment">环境监测</option>
                    <option value="other">其他数据</option>
                  </select>
                </div>
                <div class="filter-item">
                  <label>来源部门</label>
                  <select v-model="dataFilters.department" class="form-control" @change="filterData">
                    <option value="">全部部门</option>
                    <option v-for="dept in departments" :key="dept.id" :value="dept.id">
                      {{ dept.name }}
                    </option>
                  </select>
                </div>
                <div class="filter-item">
                  <label>数据状态</label>
                  <select v-model="dataFilters.status" class="form-control" @change="filterData">
                    <option value="">全部状态</option>
                    <option value="pending">待审核</option>
                    <option value="approved">已审核</option>
                    <option value="distributed">已分发</option>
                    <option value="archived">已归档</option>
                  </select>
                </div>
              </div>
              <div class="filter-group">
                <div class="filter-item date-filter">
                  <label>提交日期</label>
                  <div class="date-range">
                    <input 
                      type="date" 
                      v-model="dataFilters.dateFrom" 
                      class="form-control date-input"
                      @change="filterData"
                    />
                    <span class="date-separator">至</span>
                    <input 
                      type="date" 
                      v-model="dataFilters.dateTo" 
                      class="form-control date-input"
                      @change="filterData"
                    />
                  </div>
                </div>
                <div class="filter-item">
                  <label>关键词</label>
                  <div class="search-input">
                    <input 
                      type="text" 
                      v-model="dataFilters.keyword" 
                      placeholder="搜索数据标题或描述" 
                      class="form-control"
                      @input="filterData"
                    />
                    <i class="icon-search"></i>
                  </div>
                </div>
              </div>
              <div class="filter-actions">
                <button class="btn-primary" @click="searchData">
                  <i class="icon-search"></i> 查询
                </button>
                <button class="btn-reset" @click="resetDataFilters">
                  <i class="icon-reset"></i> 重置
                </button>
              </div>
            </div>
          </div>
        </div>

        <!-- 数据结果面板 -->
        <div class="result-panel">
          <div class="panel-header">
            <h2 class="panel-title">查询结果</h2>
            <div class="panel-actions">
              <span class="result-count">共 {{ filteredDatasets.length }} 条记录</span>
              <button class="btn-export" @click="exportToExcel" :disabled="filteredDatasets.length === 0">
                <i class="icon-excel"></i> 导出Excel
              </button>
            </div>
          </div>
          <div class="panel-body">
            <div class="data-table-container">
              <table class="data-table">
                <thead>
                  <tr>
                    <th class="col-checkbox">
                      <input type="checkbox" v-model="selectAllDatasets" @change="toggleSelectAllDatasets" />
                    </th>
                    <th class="col-id" @click="sortData('id')">
                      编号
                      <i :class="getSortIcon('id')"></i>
                    </th>
                    <th class="col-title">数据标题</th>
                    <th class="col-type">数据类型</th>
                    <th class="col-department">来源部门</th>
                    <th class="col-date" @click="sortData('submittedDate')">
                      提交日期
                      <i :class="getSortIcon('submittedDate')"></i>
                    </th>
                    <th class="col-status">状态</th>
                    <th class="col-actions">操作</th>
                  </tr>
                </thead>
                <tbody>
                  <tr v-for="dataset in paginatedDatasets" :key="dataset.id" :class="{ 'highlight-row': dataset.isNew }">
                    <td class="col-checkbox">
                      <input type="checkbox" v-model="selectedDatasets" :value="dataset.id" />
                    </td>
                    <td class="col-id">{{ dataset.id }}</td>
                    <td class="col-title">{{ dataset.title }}</td>
                    <td class="col-type">
                      <span class="badge" :class="'badge-' + dataset.type">{{ getDataTypeLabel(dataset.type) }}</span>
                    </td>
                    <td class="col-department">{{ getDepartmentName(dataset.departmentId) }}</td>
                    <td class="col-date">{{ formatDate(dataset.submittedDate) }}</td>
                    <td class="col-status">
                      <span class="status-indicator" :class="'status-' + dataset.status"></span>
                      {{ getStatusLabel(dataset.status) }}
                    </td>
                    <td class="col-actions">
                      <button class="btn-icon" @click="viewDataDetails(dataset.id)" title="查看详情">
                        <i class="icon-eye"></i>
                      </button>
                      <button class="btn-icon" @click="exportSingleData(dataset.id)" title="导出">
                        <i class="icon-download"></i>
                      </button>
                    </td>
                  </tr>
                  <tr v-if="paginatedDatasets.length === 0">
                    <td colspan="8" class="no-data">
                      <p>没有找到符合条件的数据</p>
                    </td>
                  </tr>
                </tbody>
              </table>
            </div>

            <!-- 分页 -->
            <div class="pagination">
              <div class="page-size">
                每页显示：
                <select v-model="pagination.pageSize" @change="handlePageSizeChange">
                  <option value="10">10</option>
                  <option value="20">20</option>
                  <option value="50">50</option>
                  <option value="100">100</option>
                </select>
                条
              </div>
              <div class="page-controls">
                <button class="page-btn prev" :disabled="pagination.currentPage === 1" @click="goToPage(pagination.currentPage - 1)">
                  <i class="icon-chevron-left"></i>
                </button>
                <button 
                  v-for="page in displayedPages" 
                  :key="page" 
                  class="page-btn" 
                  :class="{ active: pagination.currentPage === page }"
                  @click="goToPage(page)"
                >
                  {{ page }}
                </button>
                <button class="page-btn next" :disabled="pagination.currentPage === pagination.totalPages" @click="goToPage(pagination.currentPage + 1)">
                  <i class="icon-chevron-right"></i>
                </button>
              </div>
            </div>
          </div>
        </div>
      </div>
    </main>

    <!-- 数据详情模态框 -->
    <div class="modal-overlay" v-if="showDataDetailsModal" @click="closeDataDetailsModal">
      <div class="modal-container modal-large" @click.stop>
        <div class="modal-header">
          <h3>数据详情</h3>
          <button class="close-btn" @click="closeDataDetailsModal">×</button>
        </div>
        <div class="modal-body">
          <div class="data-details" v-if="currentDataset">
            <div class="detail-header">
              <div class="detail-title">{{ currentDataset.title }}</div>
              <div class="detail-status" :class="'status-' + currentDataset.status">
                {{ getStatusLabel(currentDataset.status) }}
              </div>
            </div>
            
            <div class="detail-section">
              <h4 class="detail-section-title">基本信息</h4>
              <div class="detail-grid">
                <div class="detail-item">
                  <div class="detail-label">数据编号</div>
                  <div class="detail-value">{{ currentDataset.id }}</div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">数据类型</div>
                  <div class="detail-value">
                    <span class="badge" :class="'badge-' + currentDataset.type">{{ getDataTypeLabel(currentDataset.type) }}</span>
                  </div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">来源部门</div>
                  <div class="detail-value">{{ getDepartmentName(currentDataset.departmentId) }}</div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">提交人</div>
                  <div class="detail-value">{{ currentDataset.submitter }}</div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">提交日期</div>
                  <div class="detail-value">{{ formatDateTime(currentDataset.submittedDate) }}</div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">数据条数</div>
                  <div class="detail-value">{{ currentDataset.recordCount }}</div>
                </div>
              </div>
            </div>
            
            <div class="detail-section">
              <h4 class="detail-section-title">数据描述</h4>
              <div class="detail-content">{{ currentDataset.description }}</div>
            </div>
            
            <div class="detail-section">
              <h4 class="detail-section-title">数据预览</h4>
              <div class="data-preview-table">
                <table class="preview-table">
                  <thead>
                    <tr>
                      <th v-for="(column, index) in currentDataset.columns" :key="index">{{ column }}</th>
                    </tr>
                  </thead>
                  <tbody>
                    <tr v-for="(row, rowIndex) in currentDataset.previewData" :key="rowIndex">
                      <td v-for="(column, colIndex) in currentDataset.columns" :key="colIndex">
                        {{ row[column] }}
                      </td>
                    </tr>
                  </tbody>
                </table>
              </div>
              <div class="preview-note">
                <i class="icon-info"></i> 仅显示前5条记录，完整数据请下载查看
              </div>
            </div>
            
            <div class="detail-section" v-if="currentDataset.attachments && currentDataset.attachments.length > 0">
              <h4 class="detail-section-title">附件</h4>
              <div class="attachment-list">
                <div 
                  v-for="(attachment, index) in currentDataset.attachments" 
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
          </div>
        </div>
        <div class="modal-footer">
          <button class="btn-secondary" @click="exportSingleData(currentDataset?.id)">
            <i class="icon-excel"></i> 导出Excel
          </button>
          <button class="cancel-btn" @click="closeDataDetailsModal">关闭</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue';

// 数据统计
const dataStats = reactive({
  totalDatasets: 156,
  departments: 7,
  recentUpdates: 23,
  exports: 45
});

// 搜索面板折叠状态
const isSearchPanelCollapsed = ref(false);

// 部门数据
const departments = [
  { id: 1, name: '党政办公室' },
  { id: 2, name: '财政所' },
  { id: 3, name: '农业农村办' },
  { id: 4, name: '社会事务办' },
  { id: 5, name: '经济发展办' },
  { id: 6, name: '综合执法办' },
  { id: 7, name: '便民服务中心' }
];

// 数据集数据
const datasets = ref([
  {
    id: 'DS-2025-0156',
    title: '2025年第一季度经济普查数据',
    type: 'economic',
    departmentId: 5,
    submitter: '张经理',
    submittedDate: '2025-05-10T14:30:00',
    status: 'approved',
    description: '包含下曲镇2025年第一季度各村经济发展情况，包括工业产值、农业产值、服务业收入、固定资产投资等数据。',
    recordCount: 156,
    columns: ['村名', '工业产值(万元)', '农业产值(万元)', '服务业收入(万元)', '固定资产投资(万元)', '财政收入(万元)'],
    previewData: [
      { '村名': '东村', '工业产值(万元)': 1250, '农业产值(万元)': 850, '服务业收入(万元)': 620, '固定资产投资(万元)': 380, '财政收入(万元)': 210 },
      { '村名': '西村', '工业产值(万元)': 980, '农业产值(万元)': 1120, '服务业收入(万元)': 540, '固定资产投资(万元)': 420, '财政收入(万元)': 180 },
      { '村名': '南村', '工业产值(万元)': 1450, '农业产值(万元)': 760, '服务业收入(万元)': 830, '固定资产投资(万元)': 520, '财政收入(万元)': 260 },
      { '村名': '北村', '工业产值(万元)': 1320, '农业产值(万元)': 920, '服务业收入(万元)': 680, '固定资产投资(万元)': 450, '财政收入(万元)': 230 },
      { '村名': '中心村', '工业产值(万元)': 1680, '农业产值(万元)': 580, '服务业收入(万元)': 950, '固定资产投资(万元)': 620, '财政收入(万元)': 320 }
    ],
    attachments: [
      {
        name: '2025年第一季度经济普查原始数据.xlsx',
        type: 'xls',
        size: '2.3MB',
        uploadDate: '2025-05-10'
      }
    ]
  },
  {
    id: 'DS-2025-0155',
    title: '2025年人口信息统计数据',
    type: 'population',
    departmentId: 4,
    submitter: '王科长',
    submittedDate: '2025-05-08T11:20:00',
    status: 'pending',
    description: '包含下曲镇2025年各村人口基本情况，包括总人口、户数、年龄结构、性别比例、流动人口等数据。',
    recordCount: 210,
    columns: ['村名', '总人口(人)', '户数(户)', '男性人口(人)', '女性人口(人)', '60岁以上(人)', '18岁以下(人)', '流动人口(人)'],
    previewData: [
      { '村名': '东村', '总人口(人)': 1850, '户数(户)': 620, '男性人口(人)': 950, '女性人口(人)': 900, '60岁以上(人)': 380, '18岁以下(人)': 320, '流动人口(人)': 150 },
      { '村名': '西村', '总人口(人)': 1620, '户数(户)': 540, '男性人口(人)': 830, '女性人口(人)': 790, '60岁以上(人)': 420, '18岁以下(人)': 280, '流动人口(人)': 120 },
      { '村名': '南村', '总人口(人)': 2150, '户数(户)': 720, '男性人口(人)': 1080, '女性人口(人)': 1070, '60岁以上(人)': 460, '18岁以下(人)': 390, '流动人口(人)': 180 },
      { '村名': '北村', '总人口(人)': 1920, '户数(户)': 640, '男性人口(人)': 980, '女性人口(人)': 940, '60岁以上(人)': 410, '18岁以下(人)': 350, '流动人口(人)': 160 },
      { '村名': '中心村', '总人口(人)': 2380, '户数(户)': 790, '男性人口(人)': 1210, '女性人口(人)': 1170, '60岁以上(人)': 490, '18岁以下(人)': 430, '流动人口(人)': 210 }
    ],
    attachments: [
      {
        name: '2025年人口信息统计数据.xlsx',
        type: 'xls',
        size: '3.1MB',
        uploadDate: '2025-05-08'
      }
    ]
  },
  {
    id: 'DS-2025-0154',
    title: '2025年春季农作物种植情况统计',
    type: 'agriculture',
    departmentId: 3,
    submitter: '李主任',
    submittedDate: '2025-05-05T16:45:00',
    status: 'distributed',
    description: '包含下曲镇2025年春季各村农作物种植情况，包括种植面积、作物类型、预计产量等数据。',
    recordCount: 185,
    columns: ['村名', '水稻面积(亩)', '小麦面积(亩)', '玉米面积(亩)', '蔬菜面积(亩)', '果树面积(亩)', '其他作物面积(亩)'],
    previewData: [
      { '村名': '东村', '水稻面积(亩)': 1200, '小麦面积(亩)': 800, '玉米面积(亩)': 600, '蔬菜面积(亩)': 450, '果树面积(亩)': 350, '其他作物面积(亩)': 200 },
      { '村名': '西村', '水稻面积(亩)': 950, '小麦面积(亩)': 1100, '玉米面积(亩)': 500, '蔬菜面积(亩)': 380, '果树面积(亩)': 420, '其他作物面积(亩)': 180 },
      { '村名': '南村', '水稻面积(亩)': 1400, '小麦面积(亩)': 750, '玉米面积(亩)': 850, '蔬菜面积(亩)': 520, '果树面积(亩)': 280, '其他作物面积(亩)': 230 },
      { '村名': '北村', '水稻面积(亩)': 1300, '小麦面积(亩)': 900, '玉米面积(亩)': 650, '蔬菜面积(亩)': 480, '果树面积(亩)': 320, '其他作物面积(亩)': 210 },
      { '村名': '中心村', '水稻面积(亩)': 850, '小麦面积(亩)': 650, '玉米面积(亩)': 450, '蔬菜面积(亩)': 750, '果树面积(亩)': 550, '其他作物面积(亩)': 180 }
    ],
    attachments: [
      {
        name: '2025年春季农作物种植情况统计.xlsx',
        type: 'xls',
        size: '2.5MB',
        uploadDate: '2025-05-05'
      }
    ]
  },
  {
    id: 'DS-2025-0153',
    title: '2025年学校基本情况统计',
    type: 'education',
    departmentId: 4,
    submitter: '赵科长',
    submittedDate: '2025-05-03T09:30:00',
    status: 'distributed',
    description: '包含下曲镇2025年各学校基本情况，包括学校数量、学生人数、教师人数、教学设施等数据。',
    recordCount: 42,
    columns: ['学校名称', '学校类型', '学生人数(人)', '教师人数(人)', '班级数(个)', '教学面积(平方米)', '图书数量(册)'],
    previewData: [
      { '学校名称': '下曲中学', '学校类型': '初中', '学生人数(人)': 850, '教师人数(人)': 65, '班级数(个)': 18, '教学面积(平方米)': 12500, '图书数量(册)': 25000 },
      { '学校名称': '下曲镇中心小学', '学校类型': '小学', '学生人数(人)': 1200, '教师人数(人)': 78, '班级数(个)': 24, '教学面积(平方米)': 15000, '图书数量(册)': 30000 },
      { '学校名称': '东村小学', '学校类型': '小学', '学生人数(人)': 320, '教师人数(人)': 22, '班级数(个)': 6, '教学面积(平方米)': 4500, '图书数量(册)': 8000 },
      { '学校名称': '西村小学', '学校类型': '小学', '学生人数(人)': 280, '教师人数(人)': 18, '班级数(个)': 6, '教学面积(平方米)': 4200, '图书数量(册)': 7500 },
      { '学校名称': '下曲镇幼儿园', '学校类型': '幼儿园', '学生人数(人)': 180, '教师人数(人)': 15, '班级数(个)': 6, '教学面积(平方米)': 3000, '图书数量(册)': 5000 }
    ],
    attachments: [
      {
        name: '2025年学校基本情况统计.xlsx',
        type: 'xls',
        size: '1.8MB',
        uploadDate: '2025-05-03'
      }
    ]
  },
  {
    id: 'DS-2025-0152',
    title: '2025年第一季度财政收支情况',
    type: 'economic',
    departmentId: 2,
    submitter: '陈所长',
    submittedDate: '2025-04-28T14:15:00',
    status: 'distributed',
    description: '包含下曲镇2025年第一季度财政收支情况，包括财政收入、支出、结余等数据。',
    recordCount: 68,
    columns: ['月份', '财政收入(万元)', '税收收入(万元)', '非税收入(万元)', '财政支出(万元)', '行政支出(万元)', '民生支出(万元)', '结余(万元)'],
    previewData: [
      { '月份': '1月', '财政收入(万元)': 320, '税收收入(万元)': 210, '非税收入(万元)': 110, '财政支出(万元)': 280, '行政支出(万元)': 85, '民生支出(万元)': 195, '结余(万元)': 40 },
      { '月份': '2月', '财政收入(万元)': 280, '税收收入(万元)': 180, '非税收入(万元)': 100, '财政支出(万元)': 260, '行政支出(万元)': 80, '民生支出(万元)': 180, '结余(万元)': 20 },
      { '月份': '3月', '财政收入(万元)': 350, '税收收入(万元)': 230, '非税收入(万元)': 120, '财政支出(万元)': 310, '行政支出(万元)': 95, '民生支出(万元)': 215, '结余(万元)': 40 },
      { '月份': '第一季度合计', '财政收入(万元)': 950, '税收收入(万元)': 620, '非税收入(万元)': 330, '财政支出(万元)': 850, '行政支出(万元)': 260, '民生支出(万元)': 590, '结余(万元)': 100 },
      { '月份': '上年同期', '财政收入(万元)': 880, '税收收入(万元)': 580, '非税收入(万元)': 300, '财政支出(万元)': 820, '行政支出(万元)': 250, '民生支出(万元)': 570, '结余(万元)': 60 }
    ],
    attachments: [
      {
        name: '2025年第一季度财政收支情况.xlsx',
        type: 'xls',
        size: '1.5MB',
        uploadDate: '2025-04-28'
      }
    ]
  },
  {
    id: 'DS-2025-0151',
    title: '2025年环境质量监测数据',
    type: 'environment',
    departmentId: 6,
    submitter: '刘主任',
    submittedDate: '2025-05-12T10:45:00',
    status: 'pending',
    description: '包含下曲镇2025年环境质量监测数据，包括空气质量、水质、噪声等环境指标。',
    recordCount: 124,
    columns: ['监测点位', '监测日期', 'PM2.5(μg/m³)', 'PM10(μg/m³)', 'SO2(μg/m³)', 'NO2(μg/m³)', '噪声(分贝)', '水质类别'],
    previewData: [
      { '监测点位': '镇政府', '监测日期': '2025-05-01', 'PM2.5(μg/m³)': 28, 'PM10(μg/m³)': 45, 'SO2(μg/m³)': 12, 'NO2(μg/m³)': 18, '噪声(分贝)': 52, '水质类别': '-' },
      { '监测点位': '东村', '监测日期': '2025-05-01', 'PM2.5(μg/m³)': 32, 'PM10(μg/m³)': 48, 'SO2(μg/m³)': 15, 'NO2(μg/m³)': 20, '噪声(分贝)': 48, '水质类别': '-' },
      { '监测点位': '西村', '监测日期': '2025-05-01', 'PM2.5(μg/m³)': 30, 'PM10(μg/m³)': 46, 'SO2(μg/m³)': 14, 'NO2(μg/m³)': 19, '噪声(分贝)': 50, '水质类别': '-' },
      { '监测点位': '东河断面', '监测日期': '2025-05-01', 'PM2.5(μg/m³)': '-', 'PM10(μg/m³)': '-', 'SO2(μg/m³)': '-', 'NO2(μg/m³)': '-', '噪声(分贝)': '-', '水质类别': 'III类' },
      { '监测点位': '西河断面', '监测日期': '2025-05-01', 'PM2.5(μg/m³)': '-', 'PM10(μg/m³)': '-', 'SO2(μg/m³)': '-', 'NO2(μg/m³)': '-', '噪声(分贝)': '-', '水质类别': 'II类' }
    ],
    attachments: [
      {
        name: '2025年环境质量监测数据.xlsx',
        type: 'xls',
        size: '2.8MB',
        uploadDate: '2025-05-12'
      }
    ]
  },
  {
    id: 'DS-2025-0150',
    title: '2025年第一季度便民服务情况统计',
    type: 'other',
    departmentId: 7,
    submitter: '吴主任',
    submittedDate: '2025-05-02T15:30:00',
    status: 'approved',
    description: '包含下曲镇2025年第一季度便民服务中心服务情况，包括办件数量、办件类型、办结率等数据。',
    recordCount: 95,
    columns: ['服务类型', '受理数量(件)', '办结数量(件)', '办结率(%)', '平均办理时间(天)', '满意度(%)'],
    previewData: [
      { '服务类型': '户籍办理', '受理数量(件)': 320, '办结数量(件)': 315, '办结率(%)': 98.4, '平均办理时间(天)': 1.5, '满意度(%)': 96.2 },
      { '服务类型': '社保办理', '受理数量(件)': 280, '办结数量(件)': 275, '办结率(%)': 98.2, '平均办理时间(天)': 2.0, '满意度(%)': 95.8 },
      { '服务类型': '医保办理', '受理数量(件)': 210, '办结数量(件)': 208, '办结率(%)': 99.0, '平均办理时间(天)': 1.2, '满意度(%)': 97.5 },
      { '服务类型': '不动产登记', '受理数量(件)': 150, '办结数量(件)': 145, '办结率(%)': 96.7, '平均办理时间(天)': 3.5, '满意度(%)': 94.3 },
      { '服务类型': '其他服务', '受理数量(件)': 180, '办结数量(件)': 175, '办结率(%)': 97.2, '平均办理时间(天)': 1.8, '满意度(%)': 95.6 }
    ],
    attachments: [
      {
        name: '2025年第一季度便民服务情况统计.xlsx',
        type: 'xls',
        size: '1.6MB',
        uploadDate: '2025-05-02'
      }
    ]
  }
]);

// 数据筛选和分页
const dataFilters = reactive({
  type: '',
  department: '',
  status: '',
  dateFrom: '',
  dateTo: '',
  keyword: ''
});

const dataSortConfig = reactive({
  field: 'submittedDate',
  direction: 'desc' // 'asc' 或 'desc'
});

const pagination = reactive({
  currentPage: 1,
  pageSize: 10,
  totalItems: 0,
  totalPages: 0
});

// 选中的数据集
const selectedDatasets = ref([]);
const selectAllDatasets = ref(false);

// 模态框状态
const showDataDetailsModal = ref(false);
const currentDataset = ref(null);

// ==================== 计算属性 ====================
// 数据查询计算属性
const filteredDatasets = computed(() => {
  let result = [...datasets.value];
  
  // 应用数据类型筛选
  if (dataFilters.type) {
    result = result.filter(dataset => dataset.type === dataFilters.type);
  }
  
  // 应用部门筛选
  if (dataFilters.department) {
    result = result.filter(dataset => dataset.departmentId === parseInt(dataFilters.department));
  }
  
  // 应用状态筛选
  if (dataFilters.status) {
    result = result.filter(dataset => dataset.status === dataFilters.status);
  }
  
  // 应用日期筛选
  if (dataFilters.dateFrom) {
    result = result.filter(dataset => {
      const submittedDate = new Date(dataset.submittedDate).toISOString().split('T')[0];
      return submittedDate >= dataFilters.dateFrom;
    });
  }
  
  if (dataFilters.dateTo) {
    result = result.filter(dataset => {
      const submittedDate = new Date(dataset.submittedDate).toISOString().split('T')[0];
      return submittedDate <= dataFilters.dateTo;
    });
  }
  
  // 应用关键词搜索
  if (dataFilters.keyword) {
    const keyword = dataFilters.keyword.toLowerCase();
    result = result.filter(dataset => 
      dataset.title.toLowerCase().includes(keyword) ||
      dataset.description.toLowerCase().includes(keyword)
    );
  }
  
  // 应用排序
  result.sort((a, b) => {
    let comparison = 0;
    if (dataSortConfig.field === 'id') {
      comparison = a.id.localeCompare(b.id);
    } else if (dataSortConfig.field === 'submittedDate') {
      comparison = new Date(a.submittedDate) - new Date(b.submittedDate);
    }
    
    return dataSortConfig.direction === 'asc' ? comparison : -comparison;
  });
  
  return result;
});

const paginatedDatasets = computed(() => {
  const startIndex = (pagination.currentPage - 1) * pagination.pageSize;
  const endIndex = startIndex + pagination.pageSize;
  return filteredDatasets.value.slice(startIndex, endIndex);
});

const displayedPages = computed(() => {
  const pages = [];

  
  // 显示当前页附近的页码
  let startPage = Math.max(1, pagination.currentPage - 1);
  let endPage = Math.min(pagination.totalPages, pagination.currentPage + 1);
  
  // 确保显示至少3个页码（如果有足够的页）
  if (endPage - startPage + 1 < 3) {
    if (startPage === 1) {
      endPage = Math.min(3, pagination.totalPages);
    } else if (endPage === pagination.totalPages) {
      startPage = Math.max(1, pagination.totalPages - 2);
    }
  }
  
  for (let i = startPage; i <= endPage; i++) {
    pages.push(i);
  }
  
  return pages;
});

// ==================== 方法 ====================
// 通用方法
const formatDate = (dateString) => {
  if (!dateString) return '';
  const date = new Date(dateString);
  return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')}`;
};

const formatDateTime = (dateTimeString) => {
  if (!dateTimeString) return '';
  const date = new Date(dateTimeString);
  return `${formatDate(dateTimeString)} ${String(date.getHours()).padStart(2, '0')}:${String(date.getMinutes()).padStart(2, '0')}`;
};

const getDataTypeLabel = (type) => {
  const types = {
    'economic': '经济普查',
    'population': '人口信息',
    'agriculture': '农业统计',
    'education': '教育数据',
    'health': '卫生健康',
    'environment': '环境监测',
    'other': '其他数据'
  };
  return types[type] || type;
};

const getStatusLabel = (status) => {
  const statuses = {
    'pending': '待审核',
    'approved': '已审核',
    'distributed': '已分发',
    'archived': '已归档'
  };
  return statuses[status] || status;
};

const getDepartmentName = (departmentId) => {
  const department = departments.find(dept => dept.id === departmentId);
  return department ? department.name : '';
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

// 数据查询方法
const toggleSearchPanel = () => {
  isSearchPanelCollapsed.value = !isSearchPanelCollapsed.value;
};

const filterData = () => {
  pagination.currentPage = 1; // 重置到第一页
};

const searchData = () => {
  // 应用筛选
  filterData();
};

const resetDataFilters = () => {
  Object.keys(dataFilters).forEach(key => {
    dataFilters[key] = '';
  });
  pagination.currentPage = 1;
};

const sortData = (field) => {
  if (dataSortConfig.field === field) {
    // 如果已经按此字段排序，则切换排序方向
    dataSortConfig.direction = dataSortConfig.direction === 'asc' ? 'desc' : 'asc';
  } else {
    // 否则，设置新的排序字段，默认降序
    dataSortConfig.field = field;
    dataSortConfig.direction = 'desc';
  }
};

const getSortIcon = (field) => {
  if (dataSortConfig.field !== field) return '';
  return dataSortConfig.direction === 'asc' ? 'icon-sort-asc' : 'icon-sort-desc';
};

const toggleSelectAllDatasets = () => {
  if (selectAllDatasets.value) {
    selectedDatasets.value = paginatedDatasets.value.map(item => item.id);
  } else {
    selectedDatasets.value = [];
  }
};

const goToPage = (page) => {
  pagination.currentPage = page;
};

const handlePageSizeChange = () => {
  pagination.currentPage = 1; // 重置到第一页
};

const viewDataDetails = (datasetId) => {
  const dataset = datasets.value.find(item => item.id === datasetId);
  if (dataset) {
    currentDataset.value = { ...dataset };
    showDataDetailsModal.value = true;
  }
};

const closeDataDetailsModal = () => {
  showDataDetailsModal.value = false;
  currentDataset.value = null;
};

const exportSingleData = (datasetId) => {
  const dataset = datasets.value.find(item => item.id === datasetId);
  if (dataset) {
    alert(`正在导出数据集: ${dataset.title}`);
    // 实际应用中应该调用导出API
    
    // 更新导出次数统计
    dataStats.exports++;
  }
};

const exportToExcel = () => {
  if (filteredDatasets.value.length === 0) {
    alert('没有可导出的数据');
    return;
  }
  
  alert(`正在导出 ${filteredDatasets.value.length} 条数据记录`);
  // 实际应用中应该调用导出API
  
  // 更新导出次数统计
  dataStats.exports++;
};

const downloadAttachment = (attachment) => {
  alert(`下载附件: ${attachment.name}`);
  // 实际应用中应该调用下载API
};

// 生命周期钩子
onMounted(() => {
  console.log('数据汇总与分发组件已挂载');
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

/* 图标样式 */
.icon-total::before {
  content: "📊";
}

.icon-department::before {
  content: "🏢";
}

.icon-recent::before {
  content: "🔄";
}

.icon-export::before {
  content: "📤";
}

.icon-search::before {
  content: "🔍";
}

.icon-reset::before {
  content: "↺";
  margin-right: 5px;
}

.icon-excel::before {
  content: "📊";
  margin-right: 5px;
}

.icon-eye::before {
  content: "👁";
}

.icon-download::before {
  content: "⬇";
}

.icon-info::before {
  content: "ℹ";
  margin-right: 5px;
}

.icon-sort-asc::before {
  content: "↑";
  margin-left: 5px;
}

.icon-sort-desc::before {
  content: "↓";
  margin-left: 5px;
}

.icon-chevron-left::before {
  content: "<";
}

.icon-chevron-right::before {
  content: ">";
}

.icon-expand::before {
  content: "▼";
}

.icon-collapse::before {
  content: "▲";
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

/* 数据概览样式 */
.data-overview {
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

/* 面板样式 */
.search-panel, .result-panel {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  margin-bottom: 20px;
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

.panel-actions {
  display: flex;
  align-items: center;
  gap: 15px;
}

.result-count {
  font-size: 14px;
  color: #666;
}

.btn-collapse {
  background: none;
  border: none;
  cursor: pointer;
  color: #666;
  display: flex;
  align-items: center;
  justify-content: center;
  width: 24px;
  height: 24px;
}

.panel-body {
  padding: 20px;
}

/* 搜索和筛选样式 */
.search-filter-bar {
  margin-bottom: 15px;
}

.filter-group {
  display: flex;
  flex-wrap: wrap;
  gap: 15px;
  margin-bottom: 15px;
}

.filter-item {
  flex: 1;
  min-width: 200px;
}

.filter-item label {
  display: block;
  margin-bottom: 5px;
  font-size: 14px;
  color: #666;
}

.date-filter {
  min-width: 300px;
}

.date-range {
  display: flex;
  align-items: center;
  gap: 5px;
}

.date-separator {
  color: #666;
}

.date-input {
  flex: 1;
}

.search-input {
  position: relative;
}

.search-input input {
  width: 100%;
  padding-right: 30px;
}

.search-input i {
  position: absolute;
  right: 10px;
  top: 50%;
  transform: translateY(-50%);
  color: #999;
}

.filter-actions {
  display: flex;
  justify-content: center;
  gap: 15px;
  margin-top: 20px;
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

.btn-reset {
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

.btn-export {
  height: 36px;
  border-radius: 4px;
  padding: 0 15px;
  background-color: #52c41a;
  border: none;
  color: #fff;
  cursor: pointer;
  display: flex;
  align-items: center;
  font-size: 14px;
}

.btn-export:disabled {
  opacity: 0.5;
  cursor: not-allowed;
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

.form-control {
  width: 100%;
  height: 36px;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 0 10px;
  font-size: 14px;
}

/* 数据表格样式 */
.data-table-container {
  margin-bottom: 15px;
  overflow-x: auto;
}

.data-table {
  width: 100%;
  border-collapse: collapse;
}

.data-table th, .data-table td {
  padding: 12px 15px;
  text-align: left;
  border-bottom: 1px solid #eee;
}

.data-table th {
  background-color: #fafafa;
  font-weight: bold;
  color: #666;
  cursor: default;
}

.data-table th.col-id, .data-table th.col-date {
  cursor: pointer;
}

.col-checkbox {
  width: 40px;
  text-align: center;
}

.col-id {
  width: 120px;
}

.col-type, .col-status, .col-department {
  width: 120px;
}

.col-date {
  width: 100px;
}

.col-actions {
  width: 120px;
  text-align: center;
}

.badge {
  display: inline-block;
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
  color: #fff;
}

.badge-economic {
  background-color: #1890ff;
}

.badge-population {
  background-color: #52c41a;
}

.badge-agriculture {
  background-color: #fa8c16;
}

.badge-education {
  background-color: #722ed1;
}

.badge-health {
  background-color: #f5222d;
}

.badge-environment {
  background-color: #13c2c2;
}

.badge-other {
  background-color: #909399;
}

.status-indicator {
  display: inline-block;
  width: 8px;
  height: 8px;
  border-radius: 50%;
  margin-right: 5px;
}

.status-pending {
  background-color: #faad14;
}

.status-approved {
  background-color: #52c41a;
}

.status-distributed {
  background-color: #1890ff;
}

.status-archived {
  background-color: #909399;
}

.btn-icon {
  width: 28px;
  height: 28px;
  border-radius: 4px;
  background-color: #fff;
  border: 1px solid #d9d9d9;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  font-size: 14px;
  color: #666;
  margin: 0 2px;
}

.btn-icon:hover {
  color: #1890ff;
  border-color: #1890ff;
}

.no-data {
  text-align: center;
  padding: 30px;
  color: #999;
}

.highlight-row {
  background-color: #e6f7ff;
  animation: highlight 5s ease-out;
}

@keyframes highlight {
  0% { background-color: #e6f7ff; }
  100% { background-color: transparent; }
}

/* 分页样式 */
.pagination {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 15px;
}

.page-size {
  font-size: 14px;
  color: #666;
  display: flex;
  align-items: center;
}

.page-size select {
  margin: 0 5px;
  height: 30px;
  border: 1px solid #ddd;
  border-radius: 4px;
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

/* 数据详情样式 */
.data-details {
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

/* 数据预览表格 */
.data-preview-table {
  overflow-x: auto;
  margin-bottom: 10px;
}

.preview-table {
  width: 100%;
  border-collapse: collapse;
}

.preview-table th, .preview-table td {
  padding: 8px 12px;
  text-align: left;
  border: 1px solid #eee;
}

.preview-table th {
  background-color: #fafafa;
  font-weight: bold;
}

.preview-note {
  font-size: 12px;
  color: #999;
  margin-top: 10px;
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

/* 响应式设计 */
@media (max-width: 992px) {
  .data-overview {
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

  .filter-item {
    min-width: 100%;
  }

  .pagination {
    flex-direction: column;
    align-items: flex-start;
  }

  .page-controls {
    margin-top: 10px;
  }
}

@media (max-width: 576px) {
  .data-overview {
    grid-template-columns: 1fr;
  }

  .filter-actions {
    flex-direction: column;
    gap: 10px;
  }

  .btn-primary, .btn-reset {
    width: 100%;
  }
}
</style>