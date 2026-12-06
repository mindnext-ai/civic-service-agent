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
          <a href="#" class="breadcrumb-link">镇级管理</a>
          <span class="separator">&gt;</span>
          <a href="#" class="breadcrumb-link">行政执法办</a>
          <span class="separator">&gt;</span>
          <span class="current-page">行政检查</span>
        </div>
        <div class="page-actions">
          <button class="action-btn print-btn" @click="printPage">
            <i class="icon-print"></i>
            打印
          </button>
          <button class="action-btn help-btn">
            <i class="icon-help"></i>
            帮助
          </button>
          <button class="action-btn settings-btn">
            <i class="icon-settings"></i>
            设置
          </button>
        </div>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <!-- 标题 -->
        <h1 class="page-title">行政检查</h1>

        <!-- 检查统计卡片 -->
        <div class="stats-section">
          <div class="stats-grid">
            <div class="stat-card">
              <div class="stat-icon bg-blue">
                <i class="icon-total"></i>
              </div>
              <div class="stat-content">
                <div class="stat-value">{{ inspectionStats.total }}</div>
                <div class="stat-label">检查总数</div>
              </div>
            </div>
            <div class="stat-card">
              <div class="stat-icon bg-green">
                <i class="icon-completed"></i>
              </div>
              <div class="stat-content">
                <div class="stat-value">{{ inspectionStats.completed }}</div>
                <div class="stat-label">已完成</div>
              </div>
            </div>
            <div class="stat-card">
              <div class="stat-icon bg-orange">
                <i class="icon-pending"></i>
              </div>
              <div class="stat-content">
                <div class="stat-value">{{ inspectionStats.pending }}</div>
                <div class="stat-label">待处理</div>
              </div>
            </div>
            <div class="stat-card">
              <div class="stat-icon bg-red">
                <i class="icon-violation"></i>
              </div>
              <div class="stat-content">
                <div class="stat-value">{{ inspectionStats.violations }}</div>
                <div class="stat-label">发现违规</div>
              </div>
            </div>
          </div>
        </div>

        <!-- 检查记录管理 -->
        <div class="inspection-section">
          <div class="section-header">
            <h2 class="section-title">检查记录管理</h2>
            <div class="section-actions">
              <button class="btn-primary" @click="showNewInspectionModal">
                <i class="icon-plus"></i> 新增检查
              </button>
              <button class="btn-export" @click="exportInspections">
                <i class="icon-export"></i> 导出
              </button>
            </div>
          </div>

          <!-- 搜索和筛选 -->
          <div class="search-filter-bar">
            <div class="search-input">
              <input 
                type="text" 
                v-model="searchKeyword" 
                placeholder="搜索检查对象、检查人员或检查内容" 
                class="form-control"
                @input="searchInspections"
              />
              <i class="icon-search"></i>
            </div>
            <div class="filter-group">
              <div class="filter-item">
                <label>检查类型</label>
                <select v-model="filters.type" class="form-control" @change="filterInspections">
                  <option value="">全部类型</option>
                  <option value="routine">常规检查</option>
                  <option value="special">专项检查</option>
                  <option value="complaint">投诉检查</option>
                  <option value="follow-up">复查</option>
                </select>
              </div>
              <div class="filter-item">
                <label>检查状态</label>
                <select v-model="filters.status" class="form-control" @change="filterInspections">
                  <option value="">全部状态</option>
                  <option value="planned">计划中</option>
                  <option value="in-progress">进行中</option>
                  <option value="completed">已完成</option>
                  <option value="cancelled">已取消</option>
                </select>
              </div>
              <div class="filter-item">
                <label>检查结果</label>
                <select v-model="filters.result" class="form-control" @change="filterInspections">
                  <option value="">全部结果</option>
                  <option value="pass">合格</option>
                  <option value="warning">警告</option>
                  <option value="violation">违规</option>
                  <option value="serious-violation">严重违规</option>
                </select>
              </div>
              <div class="filter-item date-filter">
                <label>检查日期</label>
                <div class="date-range">
                  <input 
                    type="date" 
                    v-model="filters.dateFrom" 
                    class="form-control date-input"
                    @change="filterInspections"
                  />
                  <span class="date-separator">至</span>
                  <input 
                    type="date" 
                    v-model="filters.dateTo" 
                    class="form-control date-input"
                    @change="filterInspections"
                  />
                </div>
              </div>
            </div>
            <div class="filter-actions">
              <button class="btn-reset" @click="resetFilters">
                <i class="icon-reset"></i> 重置筛选
              </button>
            </div>
          </div>

          <!-- 检查记录表格 -->
          <div class="inspection-table-container">
            <table class="inspection-table">
              <thead>
                <tr>
                  <th class="col-checkbox">
                    <input type="checkbox" v-model="selectAll" @change="toggleSelectAll" />
                  </th>
                  <th class="col-id" @click="sortBy('id')">
                    检查编号
                    <i :class="getSortIcon('id')"></i>
                  </th>
                  <th class="col-type">检查类型</th>
                  <th class="col-target">检查对象</th>
                  <th class="col-date" @click="sortBy('date')">
                    检查日期
                    <i :class="getSortIcon('date')"></i>
                  </th>
                  <th class="col-inspector">检查人员</th>
                  <th class="col-status">检查状态</th>
                  <th class="col-result">检查结果</th>
                  <th class="col-actions">操作</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="inspection in paginatedInspections" :key="inspection.id" :class="{ 'highlight-row': inspection.isNew }">
                  <td class="col-checkbox">
                    <input type="checkbox" v-model="selectedInspections" :value="inspection.id" />
                  </td>
                  <td class="col-id">{{ inspection.id }}</td>
                  <td class="col-type">
                    <span class="badge" :class="'badge-' + inspection.type">{{ getTypeLabel(inspection.type) }}</span>
                  </td>
                  <td class="col-target">{{ inspection.target }}</td>
                  <td class="col-date">{{ formatDate(inspection.date) }}</td>
                  <td class="col-inspector">{{ inspection.inspector }}</td>
                  <td class="col-status">
                    <span class="status-indicator" :class="'status-' + inspection.status"></span>
                    {{ getStatusLabel(inspection.status) }}
                  </td>
                  <td class="col-result">
                    <span class="result-badge" :class="'result-' + inspection.result">{{ getResultLabel(inspection.result) }}</span>
                  </td>
                  <td class="col-actions">
                    <button class="btn-icon" @click="viewInspectionDetails(inspection.id)" title="查看详情">
                      <i class="icon-eye"></i>
                    </button>
                    <button class="btn-icon" @click="editInspection(inspection.id)" title="编辑">
                      <i class="icon-edit"></i>
                    </button>
                    <button class="btn-icon" @click="deleteInspection(inspection.id)" title="删除">
                      <i class="icon-delete"></i>
                    </button>
                  </td>
                </tr>
                <tr v-if="paginatedInspections.length === 0">
                  <td colspan="9" class="no-data">
                    <p>没有找到符合条件的检查记录</p>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>

          <!-- 批量操作 -->
          <div class="batch-actions" v-if="selectedInspections.length > 0">
            <span class="selected-count">已选择 {{ selectedInspections.length }} 项</span>
            <button class="btn-batch" @click="batchExport">
              <i class="icon-export"></i> 批量导出
            </button>
            <button class="btn-batch" @click="batchDelete">
              <i class="icon-delete"></i> 批量删除
            </button>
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

        <!-- 检查统计分析 -->
        <div class="analysis-section">
          <div class="section-header">
            <h2 class="section-title">检查统计分析</h2>
            <div class="section-actions">
              <div class="time-filter">
                <button 
                  v-for="period in timePeriods" 
                  :key="period.value" 
                  class="btn-filter" 
                  :class="{ active: currentTimePeriod === period.value }"
                  @click="currentTimePeriod = period.value"
                >
                  {{ period.label }}
                </button>
              </div>
            </div>
          </div>
          <div class="analysis-grid">
            <div class="chart-container">
              <h3 class="chart-title">检查类型分布</h3>
              <div class="chart-placeholder">
                <div class="pie-chart">
                  <div class="pie-segment" v-for="(segment, index) in typeDistribution" :key="index"
                    :style="{
                      '--segment-start': segment.start + 'deg',
                      '--segment-end': segment.end + 'deg',
                      '--segment-color': segment.color
                    }"
                  ></div>
                  <div class="pie-center"></div>
                </div>
                <div class="chart-legend">
                  <div class="legend-item" v-for="(item, index) in typeDistributionLegend" :key="index">
                    <span class="legend-color" :style="{ backgroundColor: item.color }"></span>
                    <span class="legend-label">{{ item.label }}</span>
                    <span class="legend-value">{{ item.value }}%</span>
                  </div>
                </div>
              </div>
            </div>
            <div class="chart-container">
              <h3 class="chart-title">检查结果趋势</h3>
              <div class="chart-placeholder">
                <div class="line-chart">
                  <div class="chart-grid">
                    <div class="grid-line" v-for="i in 5" :key="i"></div>
                  </div>
                  <div class="chart-lines">
                    <div class="chart-line" v-for="(line, lineIndex) in resultTrends" :key="lineIndex"
                      :style="{ '--line-color': line.color }"
                    >
                      <svg :viewBox="`0 0 ${resultTrends[0].data.length * 50 - 50} 100`" preserveAspectRatio="none">
                        <polyline :points="getLinePoints(line.data)" />
                      </svg>
                      <div class="data-points">
                        <div class="data-point" v-for="(point, pointIndex) in line.data" :key="pointIndex"
                          :style="{ left: `${pointIndex * 50}px`, bottom: `${point}%` }"
                        ></div>
                      </div>
                    </div>
                  </div>
                  <div class="chart-labels">
                    <div class="chart-label" v-for="(label, index) in resultTrendLabels" :key="index">
                      {{ label }}
                    </div>
                  </div>
                </div>
                <div class="chart-legend">
                  <div class="legend-item" v-for="(item, index) in resultTrendLegend" :key="index">
                    <span class="legend-color" :style="{ backgroundColor: item.color }"></span>
                    <span class="legend-label">{{ item.label }}</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </main>

    <!-- 新增检查模态框 -->
    <div class="modal-overlay" v-if="showNewInspectionDialog" @click="closeNewInspectionModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3>新增检查</h3>
          <button class="close-btn" @click="closeNewInspectionModal">×</button>
        </div>
        <div class="modal-body">
          <div class="form-group">
            <label>检查类型 <span class="required">*</span></label>
            <select v-model="newInspection.type" class="form-control" required>
              <option value="">请选择检查类型</option>
              <option value="routine">常规检查</option>
              <option value="special">专项检查</option>
              <option value="complaint">投诉检查</option>
              <option value="follow-up">复查</option>
            </select>
          </div>
          <div class="form-group">
            <label>检查对象 <span class="required">*</span></label>
            <input type="text" v-model="newInspection.target" class="form-control" placeholder="请输入检查对象名称" required>
          </div>
          <div class="form-group">
            <label>检查日期 <span class="required">*</span></label>
            <input type="date" v-model="newInspection.date" class="form-control" required>
          </div>
          <div class="form-group">
            <label>检查人员 <span class="required">*</span></label>
            <input type="text" v-model="newInspection.inspector" class="form-control" placeholder="请输入检查人员姓名" required>
          </div>
          <div class="form-group">
            <label>检查内容 <span class="required">*</span></label>
            <textarea v-model="newInspection.content" class="form-control" placeholder="请输入检查内容" rows="3" required></textarea>
          </div>
          <div class="form-group">
            <label>检查状态</label>
            <select v-model="newInspection.status" class="form-control">
              <option value="planned">计划中</option>
              <option value="in-progress">进行中</option>
              <option value="completed">已完成</option>
            </select>
          </div>
          <div class="form-group" v-if="newInspection.status === 'completed'">
            <label>检查结果</label>
            <select v-model="newInspection.result" class="form-control">
              <option value="pass">合格</option>
              <option value="warning">警告</option>
              <option value="violation">违规</option>
              <option value="serious-violation">严重违规</option>
            </select>
          </div>
          <div class="form-group" v-if="newInspection.status === 'completed'">
            <label>检查结论</label>
            <textarea v-model="newInspection.conclusion" class="form-control" placeholder="请输入检查结论" rows="3"></textarea>
          </div>
          <div class="form-group">
            <label>备注</label>
            <textarea v-model="newInspection.remarks" class="form-control" placeholder="请输入备注信息" rows="2"></textarea>
          </div>
        </div>
        <div class="modal-footer">
          <button class="cancel-btn" @click="closeNewInspectionModal">取消</button>
          <button class="confirm-btn" @click="createInspection" :disabled="!canCreateInspection">创建</button>
        </div>
      </div>
    </div>

    <!-- 检查详情模态框 -->
    <div class="modal-overlay" v-if="showInspectionDetailsDialog" @click="closeInspectionDetailsModal">
      <div class="modal-container modal-large" @click.stop>
        <div class="modal-header">
          <h3>检查详情</h3>
          <button class="close-btn" @click="closeInspectionDetailsModal">×</button>
        </div>
        <div class="modal-body">
          <div class="inspection-details" v-if="currentInspection">
            <div class="detail-header">
              <div class="detail-id">检查编号：{{ currentInspection.id }}</div>
              <div class="detail-status">
                <span class="status-indicator" :class="'status-' + currentInspection.status"></span>
                {{ getStatusLabel(currentInspection.status) }}
              </div>
            </div>
            
            <div class="detail-section">
              <h4 class="detail-section-title">基本信息</h4>
              <div class="detail-grid">
                <div class="detail-item">
                  <div class="detail-label">检查类型</div>
                  <div class="detail-value">
                    <span class="badge" :class="'badge-' + currentInspection.type">{{ getTypeLabel(currentInspection.type) }}</span>
                  </div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">检查对象</div>
                  <div class="detail-value">{{ currentInspection.target }}</div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">检查日期</div>
                  <div class="detail-value">{{ formatDate(currentInspection.date) }}</div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">检查人员</div>
                  <div class="detail-value">{{ currentInspection.inspector }}</div>
                </div>
              </div>
            </div>
            
            <div class="detail-section">
              <h4 class="detail-section-title">检查内容</h4>
              <div class="detail-content">{{ currentInspection.content }}</div>
            </div>
            
            <div class="detail-section" v-if="currentInspection.status === 'completed'">
              <h4 class="detail-section-title">检查结果</h4>
              <div class="detail-grid">
                <div class="detail-item">
                  <div class="detail-label">结果评定</div>
                  <div class="detail-value">
                    <span class="result-badge" :class="'result-' + currentInspection.result">{{ getResultLabel(currentInspection.result) }}</span>
                  </div>
                </div>
                <div class="detail-item full-width">
                  <div class="detail-label">检查结论</div>
                  <div class="detail-value">{{ currentInspection.conclusion || '无' }}</div>
                </div>
              </div>
            </div>
            
            <div class="detail-section">
              <h4 class="detail-section-title">其他信息</h4>
              <div class="detail-grid">
                <div class="detail-item full-width">
                  <div class="detail-label">备注</div>
                  <div class="detail-value">{{ currentInspection.remarks || '无' }}</div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">创建时间</div>
                  <div class="detail-value">{{ formatDateTime(currentInspection.createdAt) }}</div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">最后更新</div>
                  <div class="detail-value">{{ formatDateTime(currentInspection.updatedAt) }}</div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <div class="modal-footer">
          <button class="btn-secondary" @click="printInspectionDetails">
            <i class="icon-print"></i> 打印
          </button>
          <button class="btn-secondary" @click="exportInspectionDetails">
            <i class="icon-export"></i> 导出
          </button>
          <button class="btn-primary" @click="editInspection(currentInspection.id)">
            <i class="icon-edit"></i> 编辑
          </button>
          <button class="cancel-btn" @click="closeInspectionDetailsModal">关闭</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted, watch } from 'vue';

// 检查统计数据
const inspectionStats = reactive({
  total: 156,
  completed: 132,
  pending: 24,
  violations: 18
});

// 检查记录数据
const inspections = ref([
  {
    id: 'XC-2025-0156',
    type: 'routine',
    target: '下曲镇农贸市场',
    date: '2025-05-10',
    inspector: '张明',
    status: 'completed',
    result: 'pass',
    content: '对农贸市场的食品安全、卫生条件、经营资质等进行例行检查。',
    conclusion: '检查合格，未发现违规情况。',
    remarks: '建议加强市场内卫生管理，增加垃圾清运频次。',
    createdAt: '2025-05-08T09:30:00',
    updatedAt: '2025-05-10T16:45:00'
  },
  {
    id: 'XC-2025-0155',
    type: 'special',
    target: '绿源农业科技有限公司',
    date: '2025-05-09',
    inspector: '李华',
    status: 'completed',
    result: 'warning',
    content: '对企业环保设施运行情况、污染物排放情况进行专项检查。',
    conclusion: '部分环保设施运行不正常，存在轻微超标排放情况。',
    remarks: '已责令企业限期整改，并进行复查。',
    createdAt: '2025-05-07T10:15:00',
    updatedAt: '2025-05-09T15:20:00'
  },
  {
    id: 'XC-2025-0154',
    type: 'complaint',
    target: '下曲建筑工程有限公司施工现场',
    date: '2025-05-08',
    inspector: '王强',
    status: 'completed',
    result: 'violation',
    content: '根据群众投诉，对施工现场噪音扰民、扬尘污染问题进行检查。',
    conclusion: '存在夜间施工和扬尘防控措施不到位等违规行为。',
    remarks: '已下达整改通知书，并处以罚款。',
    createdAt: '2025-05-07T14:20:00',
    updatedAt: '2025-05-08T17:30:00'
  },
  {
    id: 'XC-2025-0153',
    type: 'follow-up',
    target: '康泰医疗器械有限公司',
    date: '2025-05-07',
    inspector: '赵敏',
    status: 'completed',
    result: 'pass',
    content: '对上次检查发现的问题进行复查。',
    conclusion: '企业已按要求完成整改，检查合格。',
    remarks: '',
    createdAt: '2025-05-05T11:00:00',
    updatedAt: '2025-05-07T14:15:00'
  },
  {
    id: 'XC-2025-0152',
    type: 'routine',
    target: '下曲镇中心小学食堂',
    date: '2025-05-06',
    inspector: '张明',
    status: 'completed',
    result: 'pass',
    content: '对学校食堂的食品安全、卫生条件、从业人员健康证明等进行例行检查。',
    conclusion: '检查合格，食品安全管理规范。',
    remarks: '',
    createdAt: '2025-05-04T09:45:00',
    updatedAt: '2025-05-06T15:30:00'
  },
  {
    id: 'XC-2025-0151',
    type: 'special',
    target: '下曲镇饮用水源保护区',
    date: '2025-05-05',
    inspector: '李华',
    status: 'completed',
    result: 'serious-violation',
    content: '对饮用水源保护区内企业排污情况进行专项检查。',
    conclusion: '发现一家企业存在偷排废水行为，严重违反环保法规。',
    remarks: '已立案查处，责令企业停产整顿。',
    createdAt: '2025-05-03T10:30:00',
    updatedAt: '2025-05-05T16:40:00'
  },
  {
    id: 'XC-2025-0150',
    type: 'routine',
    target: '下曲镇农村电商服务中心',
    date: '2025-05-04',
    inspector: '王强',
    status: 'completed',
    result: 'pass',
    content: '对电商服务中心的经营资质、消防安全等进行例行检查。',
    conclusion: '检查合格，未发现违规情况。',
    remarks: '',
    createdAt: '2025-05-02T14:00:00',
    updatedAt: '2025-05-04T16:20:00'
  },
  {
    id: 'XC-2025-0149',
    type: 'complaint',
    target: '下曲镇夜市摊位',
    date: '2025-05-03',
    inspector: '赵敏',
    status: 'completed',
    result: 'warning',
    content: '根据群众投诉，对夜市摊位占道经营、噪音扰民问题进行检查。',
    conclusion: '部分摊位存在占道经营行为，但未发现严重噪音扰民情况。',
    remarks: '已对摊主进行教育，并要求规范经营。',
    createdAt: '2025-05-02T16:30:00',
    updatedAt: '2025-05-03T21:15:00'
  },
  {
    id: 'XC-2025-0148',
    type: 'special',
    target: '下曲镇工业园区',
    date: '2025-05-15',
    inspector: '张明',
    status: 'planned',
    result: '',
    content: '对工业园区企业安全生产情况进行专项检查。',
    conclusion: '',
    remarks: '配合安监部门联合检查。',
    createdAt: '2025-05-02T09:00:00',
    updatedAt: '2025-05-02T09:00:00'
  },
  {
    id: 'XC-2025-0147',
    type: 'routine',
    target: '下曲镇养老院',
    date: '2025-05-12',
    inspector: '李华',
    status: 'planned',
    result: '',
    content: '对养老院的消防安全、卫生条件等进行例行检查。',
    conclusion: '',
    remarks: '',
    createdAt: '2025-05-01T14:30:00',
    updatedAt: '2025-05-01T14:30:00'
  }
]);

// 搜索和筛选
const searchKeyword = ref('');
const filters = reactive({
  type: '',
  status: '',
  result: '',
  dateFrom: '',
  dateTo: ''
});

// 排序
const sortConfig = reactive({
  field: 'date',
  direction: 'desc' // 'asc' 或 'desc'
});

// 分页
const pagination = reactive({
  currentPage: 1,
  pageSize: 10,
  totalItems: 0,
  totalPages: 0
});

// 选择
const selectedInspections = ref([]);
const selectAll = ref(false);

// 模态框状态
const showNewInspectionDialog = ref(false);
const showInspectionDetailsDialog = ref(false);
const currentInspection = ref(null);

// 新检查
const newInspection = reactive({
  type: '',
  target: '',
  date: '',
  inspector: '',
  content: '',
  status: 'planned',
  result: 'pass',
  conclusion: '',
  remarks: ''
});

// 统计分析
const timePeriods = ref([
  { value: 'month', label: '月度' },
  { value: 'quarter', label: '季度' },
  { value: 'year', label: '年度' }
]);
const currentTimePeriod = ref('month');

// 计算属性
const filteredInspections = computed(() => {
  let result = [...inspections.value];
  
  // 应用搜索
  if (searchKeyword.value) {
    const keyword = searchKeyword.value.toLowerCase();
    result = result.filter(inspection => 
      inspection.target.toLowerCase().includes(keyword) ||
      inspection.inspector.toLowerCase().includes(keyword) ||
      inspection.content.toLowerCase().includes(keyword)
    );
  }
  
  // 应用类型筛选
  if (filters.type) {
    result = result.filter(inspection => inspection.type === filters.type);
  }
  
  // 应用状态筛选
  if (filters.status) {
    result = result.filter(inspection => inspection.status === filters.status);
  }
  
  // 应用结果筛选
  if (filters.result) {
    result = result.filter(inspection => inspection.result === filters.result);
  }
  
  // 应用日期筛选
  if (filters.dateFrom) {
    result = result.filter(inspection => inspection.date >= filters.dateFrom);
  }
  
  if (filters.dateTo) {
    result = result.filter(inspection => inspection.date <= filters.dateTo);
  }
  
  // 应用排序
  result.sort((a, b) => {
    let comparison = 0;
    if (sortConfig.field === 'id') {
      comparison = a.id.localeCompare(b.id);
    } else if (sortConfig.field === 'date') {
      comparison = new Date(a.date) - new Date(b.date);
    }
    
    return sortConfig.direction === 'asc' ? comparison : -comparison;
  });
  
  return result;
});

const paginatedInspections = computed(() => {
  const startIndex = (pagination.currentPage - 1) * pagination.pageSize;
  const endIndex = startIndex + pagination.pageSize;
  return filteredInspections.value.slice(startIndex, endIndex);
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

const canCreateInspection = computed(() => {
  return newInspection.type && 
         newInspection.target && 
         newInspection.date && 
         newInspection.inspector &&
         newInspection.content;
});

// 检查类型分布数据
const typeDistribution = computed(() => {
  const types = {
    routine: { count: 0, color: '#1890ff', start: 0, end: 0 },
    special: { count: 0, color: '#52c41a', start: 0, end: 0 },
    complaint: { count: 0, color: '#fa8c16', start: 0, end: 0 },
    'follow-up': { count: 0, color: '#722ed1', start: 0, end: 0 }
  };
  
  // 计算各类型数量
  inspections.value.forEach(inspection => {
    if (types[inspection.type]) {
      types[inspection.type].count++;
    }
  });
  
  // 计算百分比和角度
  const total = inspections.value.length;
  let startAngle = 0;
  
  Object.keys(types).forEach(type => {
    const percentage = (types[type].count / total) * 100;
    const angle = (percentage / 100) * 360;
    
    types[type].start = startAngle;
    types[type].end = startAngle + angle;
    startAngle += angle;
  });
  
  return Object.values(types);
});

const typeDistributionLegend = computed(() => {
  const total = inspections.value.length;
  return [
    { label: '常规检查', color: '#1890ff', value: Math.round((typeDistribution.value[0].count / total) * 100) },
    { label: '专项检查', color: '#52c41a', value: Math.round((typeDistribution.value[1].count / total) * 100) },
    { label: '投诉检查', color: '#fa8c16', value: Math.round((typeDistribution.value[2].count / total) * 100) },
    { label: '复查', color: '#722ed1', value: Math.round((typeDistribution.value[3].count / total) * 100) }
  ];
});

// 检查结果趋势数据
const resultTrends = computed(() => {
  return [
    { 
      label: '合格', 
      color: '#52c41a', 
      data: [60, 65, 70, 68, 75, 80] 
    },
    { 
      label: '警告', 
      color: '#faad14', 
      data: [25, 20, 15, 20, 15, 10] 
    },
    { 
      label: '违规', 
      color: '#f5222d', 
      data: [15, 15, 15, 12, 10, 10] 
    }
  ];
});

const resultTrendLabels = computed(() => {
  if (currentTimePeriod.value === 'month') {
    return ['1月', '2月', '3月', '4月', '5月', '6月'];
  } else if (currentTimePeriod.value === 'quarter') {
    return ['Q1', 'Q2', 'Q3', 'Q4', 'Q1', 'Q2'];
  } else {
    return ['2020', '2021', '2022', '2023', '2024', '2025'];
  }
});

const resultTrendLegend = computed(() => {
  return [
    { label: '合格', color: '#52c41a' },
    { label: '警告', color: '#faad14' },
    { label: '违规', color: '#f5222d' }
  ];
});

// 方法
const searchInspections = () => {
  pagination.currentPage = 1; // 重置到第一页
};

const filterInspections = () => {
  pagination.currentPage = 1; // 重置到第一页
};

const resetFilters = () => {
  searchKeyword.value = '';
  Object.keys(filters).forEach(key => {
    filters[key] = '';
  });
  pagination.currentPage = 1;
};

const sortBy = (field) => {
  if (sortConfig.field === field) {
    // 如果已经按此字段排序，则切换排序方向
    sortConfig.direction = sortConfig.direction === 'asc' ? 'desc' : 'asc';
  } else {
    // 否则，设置新的排序字段，默认降序
    sortConfig.field = field;
    sortConfig.direction = 'desc';
  }
};

const getSortIcon = (field) => {
  if (sortConfig.field !== field) return '';
  return sortConfig.direction === 'asc' ? 'icon-sort-asc' : 'icon-sort-desc';
};

const toggleSelectAll = () => {
  if (selectAll.value) {
    selectedInspections.value = paginatedInspections.value.map(item => item.id);
  } else {
    selectedInspections.value = [];
  }
};

const goToPage = (page) => {
  pagination.currentPage = page;
};

const handlePageSizeChange = () => {
  pagination.currentPage = 1; // 重置到第一页
};

const showNewInspectionModal = () => {
  showNewInspectionDialog.value = true;
  Object.keys(newInspection).forEach(key => {
    if (key === 'status') {
      newInspection[key] = 'planned';
    } else if (key === 'result') {
      newInspection[key] = 'pass';
    } else {
      newInspection[key] = '';
    }
  });
  newInspection.date = new Date().toISOString().split('T')[0]; // 设置为今天
};

const closeNewInspectionModal = () => {
  showNewInspectionDialog.value = false;
};

const createInspection = () => {
  // 创建新检查记录
  const now = new Date();
  const newId = `XC-${now.getFullYear()}-${String(inspectionStats.total + 1).padStart(4, '0')}`;
  
  const newRecord = {
    id: newId,
    type: newInspection.type,
    target: newInspection.target,
    date: newInspection.date,
    inspector: newInspection.inspector,
    status: newInspection.status,
    result: newInspection.status === 'completed' ? newInspection.result : '',
    content: newInspection.content,
    conclusion: newInspection.status === 'completed' ? newInspection.conclusion : '',
    remarks: newInspection.remarks,
    createdAt: now.toISOString(),
    updatedAt: now.toISOString(),
    isNew: true // 用于高亮显示新添加的记录
  };
  
  // 添加到列表开头
  inspections.value.unshift(newRecord);
  
  // 更新统计数据
  inspectionStats.total++;
  if (newRecord.status === 'completed') {
    inspectionStats.completed++;
    if (newRecord.result === 'violation' || newRecord.result === 'serious-violation') {
      inspectionStats.violations++;
    }
  } else {
    inspectionStats.pending++;
  }
  
  closeNewInspectionModal();
  
  // 设置为第一页，确保能看到新添加的记录
  pagination.currentPage = 1;
  
  // 5秒后移除高亮
  setTimeout(() => {
    const index = inspections.value.findIndex(item => item.id === newId);
    if (index !== -1) {
      inspections.value[index].isNew = false;
    }
  }, 5000);
};

const viewInspectionDetails = (inspectionId) => {
  const inspection = inspections.value.find(item => item.id === inspectionId);
  if (inspection) {
    currentInspection.value = { ...inspection };
    showInspectionDetailsDialog.value = true;
  }
};

const closeInspectionDetailsModal = () => {
  showInspectionDetailsDialog.value = false;
  currentInspection.value = null;
};

const editInspection = (inspectionId) => {
  console.log('编辑检查记录:', inspectionId);
  // 实际项目中应该打开编辑模态框或导航到编辑页面
};

const deleteInspection = (inspectionId) => {
  if (confirm('确定要删除此检查记录吗？')) {
    const index = inspections.value.findIndex(item => item.id === inspectionId);
    if (index !== -1) {
      // 更新统计数据
      const inspection = inspections.value[index];
      if (inspection.status === 'completed') {
        inspectionStats.completed--;
        if (inspection.result === 'violation' || inspection.result === 'serious-violation') {
          inspectionStats.violations--;
        }
      } else {
        inspectionStats.pending--;
      }
      inspectionStats.total--;
      
      // 从列表中移除
      inspections.value.splice(index, 1);
      
      // 从选中项中移除
      const selectedIndex = selectedInspections.value.indexOf(inspectionId);
      if (selectedIndex !== -1) {
        selectedInspections.value.splice(selectedIndex, 1);
      }
    }
  }
};

const batchExport = () => {
  console.log('批量导出选中的检查记录:', selectedInspections.value);
  // 实际项目中应该调用导出API
};

const batchDelete = () => {
  if (confirm(`确定要删除选中的 ${selectedInspections.value.length} 条检查记录吗？`)) {
    // 删除选中的记录
    selectedInspections.value.forEach(id => {
      const index = inspections.value.findIndex(item => item.id === id);
      if (index !== -1) {
        // 更新统计数据
        const inspection = inspections.value[index];
        if (inspection.status === 'completed') {
          inspectionStats.completed--;
          if (inspection.result === 'violation' || inspection.result === 'serious-violation') {
            inspectionStats.violations--;
          }
        } else {
          inspectionStats.pending--;
        }
        inspectionStats.total--;
        
        // 从列表中移除
        inspections.value.splice(index, 1);
      }
    });
    
    // 清空选中项
    selectedInspections.value = [];
    selectAll.value = false;
  }
};

const exportInspections = () => {
  console.log('导出所有检查记录');
  // 实际项目中应该调用导出API
};

const printInspectionDetails = () => {
  console.log('打印检查详情:', currentInspection.value.id);
  // 实际项目中应该调用打印功能
};

const exportInspectionDetails = () => {
  console.log('导出检查详情:', currentInspection.value.id);
  // 实际项目中应该调用导出API
};

const printPage = () => {
  window.print();
};

// 辅助方法
const getTypeLabel = (type) => {
  const types = {
    'routine': '常规检查',
    'special': '专项检查',
    'complaint': '投诉检查',
    'follow-up': '复查'
  };
  return types[type] || type;
};

const getStatusLabel = (status) => {
  const statuses = {
    'planned': '计划中',
    'in-progress': '进行中',
    'completed': '已完成',
    'cancelled': '已取消'
  };
  return statuses[status] || status;
};

const getResultLabel = (result) => {
  const results = {
    'pass': '合格',
    'warning': '警告',
    'violation': '违规',
    'serious-violation': '严重违规'
  };
  return results[result] || '未评定';
};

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

const getLinePoints = (data) => {
  return data.map((value, index) => `${index * 50}, ${100 - value}`).join(' ');
};

// 生命周期钩子
onMounted(() => {
  // 初始化操作
  console.log('组件已挂载');
});

// 监听选中项变化
watch(paginatedInspections, () => {
  // 当页面数据变化时，更新全选状态
  if (paginatedInspections.value.length === 0) {
    selectAll.value = false;
  } else {
    const allSelected = paginatedInspections.value.every(item => 
      selectedInspections.value.includes(item.id)
    );
    selectAll.value = allSelected;
  }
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

.icon-settings::before {
  content: "⚙";
  margin-right: 5px;
}

.icon-print::before {
  content: "🖨";
  margin-right: 5px;
}

.icon-total::before {
  content: "📊";
}

.icon-completed::before {
  content: "✓";
}

.icon-pending::before {
  content: "⏱";
}

.icon-violation::before {
  content: "⚠";
}

.icon-plus::before {
  content: "+";
  margin-right: 5px;
}

.icon-export::before {
  content: "↓";
  margin-right: 5px;
}

.icon-search::before {
  content: "🔍";
}

.icon-reset::before {
  content: "↺";
  margin-right: 5px;
}

.icon-eye::before {
  content: "👁";
}

.icon-edit::before {
  content: "✏";
}

.icon-delete::before {
  content: "🗑";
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

/* 统计卡片样式 */
.stats-section {
  margin-bottom: 20px;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 15px;
}

.stat-card {
  display: flex;
  align-items: center;
  padding: 15px;
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}

.stat-icon {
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

.stat-content {
  flex: 1;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 14px;
  color: #666;
}

/* 检查记录管理样式 */
.inspection-section {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
  margin-bottom: 20px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.section-title {
  font-size: 18px;
  margin: 0;
  color: #333;
  font-weight: bold;
}

.section-actions {
  display: flex;
  gap: 10px;
}

.btn-primary {
  height: 32px;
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

.btn-export {
  height: 32px;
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

/* 搜索和筛选样式 */
.search-filter-bar {
  margin-bottom: 15px;
}

.search-input {
  position: relative;
  margin-bottom: 10px;
}

.search-input input {
  width: 100%;
  height: 36px;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 0 35px 0 10px;
  font-size: 14px;
}

.search-input i {
  position: absolute;
  right: 10px;
  top: 50%;
  transform: translateY(-50%);
  color: #999;
}

.filter-group {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  margin-bottom: 10px;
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

.filter-actions {
  display: flex;
  justify-content: flex-end;
  margin-top: 10px;
}

.btn-reset {
  height: 32px;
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

/* 检查记录表格样式 */
.inspection-table-container {
  margin-bottom: 15px;
  overflow-x: auto;
}

.inspection-table {
  width: 100%;
  border-collapse: collapse;
}

.inspection-table th, .inspection-table td {
  padding: 12px 15px;
  text-align: left;
  border-bottom: 1px solid #eee;
}

.inspection-table th {
  background-color: #fafafa;
  font-weight: bold;
  color: #666;
  cursor: default;
}

.inspection-table th.col-id, .inspection-table th.col-date {
  cursor: pointer;
}

.col-checkbox {
  width: 40px;
  text-align: center;
}

.col-id {
  width: 120px;
}

.col-type {
  width: 100px;
}

.col-date {
  width: 100px;
}

.col-status {
  width: 100px;
}

.col-result {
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

.badge-routine {
  background-color: #1890ff;
}

.badge-special {
  background-color: #52c41a;
}

.badge-complaint {
  background-color: #fa8c16;
}

.badge-follow-up {
  background-color: #722ed1;
}

.status-indicator {
  display: inline-block;
  width: 8px;
  height: 8px;
  border-radius: 50%;
  margin-right: 5px;
}

.status-planned {
  background-color: #faad14;
}

.status-in-progress {
  background-color: #1890ff;
}

.status-completed {
  background-color: #52c41a;
}

.status-cancelled {
  background-color: #f5222d;
}

.result-badge {
  display: inline-block;
  padding: 2px 8px;
  border-radius: 2px;
  font-size: 12px;
}

.result-pass {
  background-color: #f6ffed;
  border: 1px solid #b7eb8f;
  color: #52c41a;
}

.result-warning {
  background-color: #fffbe6;
  border: 1px solid #ffe58f;
  color: #faad14;
}

.result-violation {
  background-color: #fff2f0;
  border: 1px solid #ffccc7;
  color: #f5222d;
}

.result-serious-violation {
  background-color: #f5222d;
  border: 1px solid #f5222d;
  color: #fff;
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

/* 批量操作样式 */
.batch-actions {
  display: flex;
  align-items: center;
  padding: 10px 15px;
  background-color: #f0f5ff;
  border-radius: 4px;
  margin-bottom: 15px;
}

.selected-count {
  margin-right: 15px;
  font-size: 14px;
  color: #1890ff;
}

.btn-batch {
  height: 28px;
  border-radius: 4px;
  padding: 0 10px;
  background-color: #fff;
  border: 1px solid #1890ff;
  color: #1890ff;
  cursor: pointer;
  display: flex;
  align-items: center;
  font-size: 14px;
  margin-left: 10px;
}

.btn-batch:hover {
  background-color: #1890ff;
  color: #fff;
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

/* 统计分析样式 */
.analysis-section {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
  margin-bottom: 20px;
}

.time-filter {
  display: flex;
  gap: 5px;
}

.btn-filter {
  height: 28px;
  border-radius: 4px;
  padding: 0 10px;
  background-color: #f5f5f5;
  border: 1px solid #d9d9d9;
  cursor: pointer;
  font-size: 14px;
  color: #666;
}

.btn-filter.active {
  background-color: #e6f7ff;
  border-color: #1890ff;
  color: #1890ff;
}

.analysis-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
  margin-top: 15px;
}

.chart-container {
  padding: 15px;
  border: 1px solid #eee;
  border-radius: 4px;
}

.chart-title {
  font-size: 16px;
  margin: 0 0 15px 0;
  text-align: center;
  color: #333;
}

.chart-placeholder {
  height: 300px;
  display: flex;
  flex-direction: column;
}

/* 饼图样式 */
.pie-chart {
  position: relative;
  width: 200px;
  height: 200px;
  border-radius: 50%;
  margin: 0 auto;
}

.pie-segment {
  position: absolute;
  width: 100%;
  height: 100%;
  border-radius: 50%;
  clip-path: polygon(50% 50%, 50% 0%, 100% 0%, 100% 100%, 0% 100%, 0% 0%, 50% 0%);
  transform: rotate(var(--segment-start));
  background-color: var(--segment-color);
}

.pie-center {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  width: 80px;
  height: 80px;
  border-radius: 50%;
  background-color: #fff;
}

/* 折线图样式 */
.line-chart {
  position: relative;
  height: 200px;
  margin: 0 auto;
  overflow: hidden;
}

.chart-grid {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 20px;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
}

.grid-line {
  width: 100%;
  height: 1px;
  background-color: #f0f0f0;
}

.chart-lines {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 20px;
}

.chart-line {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
}

.chart-line svg {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
}

.chart-line polyline {
  fill: none;
  stroke: var(--line-color);
  stroke-width: 2;
}

.data-points {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
}

.data-point {
  position: absolute;
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background-color: var(--line-color);
  transform: translate(-50%, 50%);
}

.chart-labels {
  display: flex;
  justify-content: space-around;
  margin-top: 5px;
}

.chart-label {
  font-size: 12px;
  color: #666;
  text-align: center;
}

/* 图例样式 */
.chart-legend {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  gap: 15px;
  margin-top: 15px;
}

.legend-item {
  display: flex;
  align-items: center;
  font-size: 12px;
  color: #666;
}

.legend-color {
  width: 12px;
  height: 12px;
  border-radius: 2px;
  margin-right: 5px;
}

.legend-value {
  margin-left: 5px;
  font-weight: bold;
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

.form-group {
  margin-bottom: 15px;
}

.form-group label {
  display: block;
  margin-bottom: 5px;
  font-size: 14px;
  color: #666;
}

.required {
  color: #f5222d;
}

.form-control {
  width: 100%;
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

.cancel-btn,
.confirm-btn {
  height: 36px;
  border-radius: 4px;
  padding: 0 15px;
  font-size: 14px;
  cursor: pointer;
}

.cancel-btn {
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  color: #666;
}

.confirm-btn {
  background-color: #1890ff;
  border: none;
  color: #fff;
}

.confirm-btn:disabled {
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

/* 检查详情样式 */
.inspection-details {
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

.detail-id {
  font-size: 16px;
  font-weight: bold;
}

.detail-status {
  display: flex;
  align-items: center;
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

.detail-item.full-width {
  grid-column: 1 / -1;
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

/* 响应式设计 */
@media (max-width: 992px) {
  .stats-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .analysis-grid {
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
  
  .filter-item {
    min-width: 100%;
  }
  
  .detail-grid {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 576px) {
  .stats-grid {
    grid-template-columns: 1fr;
  }
  
  .section-header {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .section-actions {
    margin-top: 10px;
  }
  
  .pagination {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .page-controls {
    margin-top: 10px;
  }
  
  .batch-actions {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .selected-count {
    margin-bottom: 10px;
  }
  
  .btn-batch {
    margin-left: 0;
    margin-top: 5px;
  }
}

/* 打印样式 */
@media print {
  .header, .main-nav, .breadcrumb-container, .page-actions, 
  .section-actions, .search-filter-bar, .batch-actions, 
  .pagination, .modal-overlay {
    display: none !important;
  }
  
  .main-content {
    padding: 0;
  }
  
  .container {
    max-width: 100%;
    padding: 0;
  }
  
  .inspection-table th, .inspection-table td {
    padding: 8px;
  }
  
  .col-actions {
    display: none;
  }
  
  .page-title {
    margin: 10px 0;
  }
}
</style>