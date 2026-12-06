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
          <a href="#" class="breadcrumb-link">行政执法办</a>
          <span class="separator">&gt;</span>
          <span class="current-page">执法案件查询</span>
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
        </div>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <!-- 标题 -->
        <h1 class="page-title">执法案件查询</h1>

        <!-- 搜索和筛选 -->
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
                  <label>案件编号</label>
                  <input 
                    type="text" 
                    v-model="caseFilters.caseNumber" 
                    placeholder="请输入案件编号" 
                    class="form-control"
                  />
                </div>
                <div class="filter-item">
                  <label>当事人</label>
                  <input 
                    type="text" 
                    v-model="caseFilters.party" 
                    placeholder="请输入当事人姓名或单位名称" 
                    class="form-control"
                  />
                </div>
                <div class="filter-item">
                  <label>案件类型</label>
                  <select v-model="caseFilters.type" class="form-control">
                    <option value="">全部类型</option>
                    <option value="environmental">环境污染</option>
                    <option value="construction">违章建筑</option>
                    <option value="business">无证经营</option>
                    <option value="sanitation">环境卫生</option>
                    <option value="traffic">交通违规</option>
                    <option value="other">其他违规</option>
                  </select>
                </div>
                <div class="filter-item">
                  <label>处理状态</label>
                  <select v-model="caseFilters.status" class="form-control">
                    <option value="">全部状态</option>
                    <option value="pending">待处理</option>
                    <option value="processing">处理中</option>
                    <option value="completed">已办结</option>
                    <option value="appealed">申诉中</option>
                  </select>
                </div>
              </div>
              <div class="filter-group">
                <div class="filter-item date-filter">
                  <label>执法日期</label>
                  <div class="date-range">
                    <input 
                      type="date" 
                      v-model="caseFilters.dateFrom" 
                      class="form-control date-input"
                    />
                    <span class="date-separator">至</span>
                    <input 
                      type="date" 
                      v-model="caseFilters.dateTo" 
                      class="form-control date-input"
                    />
                  </div>
                </div>
                <div class="filter-item">
                  <label>执法地点</label>
                  <input 
                    type="text" 
                    v-model="caseFilters.location" 
                    placeholder="请输入执法地点" 
                    class="form-control"
                  />
                </div>
                <div class="filter-item">
                  <label>执法人员</label>
                  <input 
                    type="text" 
                    v-model="caseFilters.officer" 
                    placeholder="请输入执法人员姓名" 
                    class="form-control"
                  />
                </div>
              </div>
              <div class="filter-actions">
                <button class="btn-primary" @click="searchCases">
                  <i class="icon-search"></i> 查询
                </button>
                <button class="btn-reset" @click="resetCaseFilters">
                  <i class="icon-reset"></i> 重置
                </button>
              </div>
            </div>
          </div>
        </div>

        <!-- 案件列表 -->
        <div class="result-panel">
          <div class="panel-header">
            <h2 class="panel-title">查询结果</h2>
            <div class="panel-actions">
              <span class="result-count">共 {{ filteredCases.length }} 条记录</span>
              <button class="btn-export" @click="exportCases">
                <i class="icon-export"></i> 导出
              </button>
            </div>
          </div>
          <div class="panel-body">
            <div class="data-table-container">
              <table class="data-table">
                <thead>
                  <tr>
                    <th class="col-id" @click="sortCases('caseNumber')">
                      案件编号
                      <i :class="getSortIcon('caseNumber')"></i>
                    </th>
                    <th class="col-type">案件类型</th>
                    <th class="col-party">当事人</th>
                    <th class="col-date" @click="sortCases('enforcementDate')">
                      执法日期
                      <i :class="getSortIcon('enforcementDate')"></i>
                    </th>
                    <th class="col-location">执法地点</th>
                    <th class="col-officer">执法人员</th>
                    <th class="col-status">处理状态</th>
                    <th class="col-actions">操作</th>
                  </tr>
                </thead>
                <tbody>
                  <tr v-for="caseItem in paginatedCases" :key="caseItem.id">
                    <td class="col-id">{{ caseItem.caseNumber }}</td>
                    <td class="col-type">
                      <span class="badge" :class="'badge-' + caseItem.type">{{ getCaseTypeLabel(caseItem.type) }}</span>
                    </td>
                    <td class="col-party">{{ caseItem.party }}</td>
                    <td class="col-date">{{ formatDate(caseItem.enforcementDate) }}</td>
                    <td class="col-location">{{ caseItem.location }}</td>
                    <td class="col-officer">{{ caseItem.enforcementOfficerName }}</td>
                    <td class="col-status">
                      <span class="status-indicator" :class="'status-' + caseItem.status"></span>
                      {{ getCaseStatusLabel(caseItem.status) }}
                    </td>
                    <td class="col-actions">
                      <button class="btn-icon" @click="viewCaseDetails(caseItem.id)" title="查看详情">
                        <i class="icon-eye"></i>
                      </button>
                      <button class="btn-icon" @click="printCaseDetails(caseItem.id)" title="打印">
                        <i class="icon-print"></i>
                      </button>
                    </td>
                  </tr>
                  <tr v-if="paginatedCases.length === 0">
                    <td colspan="8" class="no-data">
                      <p>没有找到符合条件的案件记录</p>
                    </td>
                  </tr>
                </tbody>
              </table>
            </div>

            <!-- 分页 -->
            <div class="pagination">
              <div class="page-size">
                每页显示：
                <select v-model="casePagination.pageSize" @change="handleCasePageSizeChange">
                  <option value="10">10</option>
                  <option value="20">20</option>
                  <option value="50">50</option>
                  <option value="100">100</option>
                </select>
                条
              </div>
              <div class="page-controls">
                <button class="page-btn prev" :disabled="casePagination.currentPage === 1" @click="goToCasePage(casePagination.currentPage - 1)">
                  <i class="icon-chevron-left"></i>
                </button>
                <button 
                  v-for="page in displayedCasePages" 
                  :key="page" 
                  class="page-btn" 
                  :class="{ active: casePagination.currentPage === page }"
                  @click="goToCasePage(page)"
                >
                  {{ page }}
                </button>
                <button class="page-btn next" :disabled="casePagination.currentPage === casePagination.totalPages" @click="goToCasePage(casePagination.currentPage + 1)">
                  <i class="icon-chevron-right"></i>
                </button>
              </div>
            </div>
          </div>
        </div>
      </div>
    </main>

    <!-- 案件详情模态框 -->
    <div class="modal-overlay" v-if="showCaseDetailsDialog" @click="closeCaseDetailsModal">
      <div class="modal-container modal-large" @click.stop>
        <div class="modal-header">
          <h3>案件详情</h3>
          <button class="close-btn" @click="closeCaseDetailsModal">×</button>
        </div>
        <div class="modal-body">
          <div class="case-details" v-if="currentCase">
            <div class="detail-header">
              <div class="detail-id">案件编号：{{ currentCase.caseNumber }}</div>
              <div class="detail-status">
                <span class="status-indicator" :class="'status-' + currentCase.status"></span>
                {{ getCaseStatusLabel(currentCase.status) }}
              </div>
            </div>
            
            <div class="detail-section">
              <h4 class="detail-section-title">基本信息</h4>
              <div class="detail-grid">
                <div class="detail-item">
                  <div class="detail-label">案件类型</div>
                  <div class="detail-value">
                    <span class="badge" :class="'badge-' + currentCase.type">{{ getCaseTypeLabel(currentCase.type) }}</span>
                  </div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">当事人</div>
                  <div class="detail-value">{{ currentCase.party }}</div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">联系方式</div>
                  <div class="detail-value">{{ currentCase.contact || '无' }}</div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">执法日期</div>
                  <div class="detail-value">{{ formatDate(currentCase.enforcementDate) }}</div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">执法地点</div>
                  <div class="detail-value">{{ currentCase.location }}</div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">执法人员</div>
                  <div class="detail-value">{{ currentCase.enforcementOfficerName || '未分配' }}</div>
                </div>
              </div>
            </div>
            
            <div class="detail-section">
              <h4 class="detail-section-title">案件描述</h4>
              <div class="detail-content">{{ currentCase.description }}</div>
            </div>
            
            <div class="detail-section" v-if="currentCase.status === 'completed' || currentCase.status === 'appealed'">
              <h4 class="detail-section-title">处理结果</h4>
              <div class="detail-content">{{ currentCase.result || '无' }}</div>
            </div>
            
            <div class="detail-section">
              <h4 class="detail-section-title">案件进展</h4>
              <div class="timeline">
                <div class="timeline-item" v-for="(event, index) in currentCase.timeline" :key="index">
                  <div class="timeline-point"></div>
                  <div class="timeline-content">
                    <div class="timeline-date">{{ formatDateTime(event.date) }}</div>
                    <div class="timeline-title">{{ event.title }}</div>
                    <div class="timeline-description">{{ event.description }}</div>
                  </div>
                </div>
              </div>
            </div>
            
            <div class="detail-section">
              <h4 class="detail-section-title">其他信息</h4>
              <div class="detail-grid">
                <div class="detail-item full-width">
                  <div class="detail-label">备注</div>
                  <div class="detail-value">{{ currentCase.remarks || '无' }}</div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">创建时间</div>
                  <div class="detail-value">{{ formatDateTime(currentCase.createdAt) }}</div>
                </div>
                <div class="detail-item">
                  <div class="detail-label">最后更新</div>
                  <div class="detail-value">{{ formatDateTime(currentCase.updatedAt) }}</div>
                </div>
              </div>
            </div>

            <div class="detail-section" v-if="currentCase.attachments && currentCase.attachments.length > 0">
              <h4 class="detail-section-title">附件文件</h4>
              <div class="attachment-list">
                <div class="attachment-item" v-for="(attachment, index) in currentCase.attachments" :key="index">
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
          <button class="btn-secondary" @click="printCurrentCaseDetails">
            <i class="icon-print"></i> 打印
          </button>
          <button class="btn-secondary" @click="exportCaseDetails">
            <i class="icon-export"></i> 导出
          </button>
          <button class="cancel-btn" @click="closeCaseDetailsModal">关闭</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue';

// 搜索面板折叠状态
const isSearchPanelCollapsed = ref(false);

// 案件数据
const cases = ref([
  {
    id: 1,
    caseNumber: 'XC-2025-0156',
    type: 'environmental',
    party: '绿源农业科技有限公司',
    contact: '13812345678',
    enforcementDate: '2025-05-10',
    location: '下曲镇工业园区东路23号',
    description: '接到群众举报，该公司存在废水直排现象，污染周边水域。经现场检查，发现该公司污水处理设施未正常运行，部分废水未经处理直接排入附近水沟。现场取样检测显示，废水中COD、氨氮等指标超标。',
    status: 'completed',
    result: '经查证属实，依据《环境保护法》第六十三条规定，处以罚款5万元，责令立即整改，限期15日内完成污水处理设施的修复和调试，确保废水达标排放。',
    enforcementOfficer: 2,
    enforcementOfficerName: '李华',
    remarks: '已完成整改，复查合格。',
    createdAt: '2025-05-08T09:30:00',
    updatedAt: '2025-05-12T16:45:00',
    timeline: [
      {
        date: '2025-05-08T09:30:00',
        title: '案件登记',
        description: '接到群众举报，登记立案。'
      },
      {
        date: '2025-05-10T10:15:00',
        title: '现场检查',
        description: '执法人员李华前往现场检查，发现废水直排问题，取样送检。'
      },
      {
        date: '2025-05-11T14:30:00',
        title: '下达处罚决定',
        description: '依据检测结果和现场证据，下达行政处罚决定书。'
      },
      {
        date: '2025-05-12T16:45:00',
        title: '整改完成',
        description: '企业完成整改，复查合格。'
      }
    ],
    attachments: [
      {
        name: '现场检查照片.zip',
        type: 'zip',
        size: '15.2MB',
        uploadDate: '2025-05-10'
      },
      {
        name: '水质检测报告.pdf',
        type: 'pdf',
        size: '2.8MB',
        uploadDate: '2025-05-11'
      },
      {
        name: '行政处罚决定书.pdf',
        type: 'pdf',
        size: '1.5MB',
        uploadDate: '2025-05-11'
      }
    ]
  },
  {
    id: 2,
    caseNumber: 'XC-2025-0155',
    type: 'construction',
    party: '张明',
    contact: '13987654321',
    enforcementDate: '2025-05-09',
    location: '下曲镇河西村南路12号',
    description: '未经审批在自家宅基地外违法搭建彩钢房约30平方米，用于经营小卖部。经查，该建筑位于村规划道路红线范围内，影响村庄整体规划实施。',
    status: 'processing',
    result: '',
    enforcementOfficer: 1,
    enforcementOfficerName: '王强',
    remarks: '已下达责令整改通知书，限期15日内拆除。',
    createdAt: '2025-05-07T10:15:00',
    updatedAt: '2025-05-09T15:20:00',
    timeline: [
      {
        date: '2025-05-07T10:15:00',
        title: '案件登记',
        description: '巡查发现违建，登记立案。'
      },
      {
        date: '2025-05-09T11:30:00',
        title: '现场勘验',
        description: '执法人员王强前往现场勘验，确认违建事实。'
      },
      {
        date: '2025-05-09T15:20:00',
        title: '下达整改通知',
        description: '向当事人送达责令整改通知书，要求15日内自行拆除。'
      }
    ],
    attachments: [
      {
        name: '违建现场照片.jpg',
        type: 'image',
        size: '3.5MB',
        uploadDate: '2025-05-09'
      },
      {
        name: '责令整改通知书.pdf',
        type: 'pdf',
        size: '1.2MB',
        uploadDate: '2025-05-09'
      }
    ]
  },
  {
    id: 3,
    caseNumber: 'XC-2025-0154',
    type: 'business',
    party: '康泰医疗器械商店',
    contact: '13765432198',
    enforcementDate: '2025-05-08',
    location: '下曲镇中心街45号',
    description: '涉嫌无证经营医疗器械，且部分产品无合格证明。经检查，该商店未取得《医疗器械经营许可证》，店内销售的部分二类医疗器械无法提供合格证明和进货渠道证明。',
    status: 'completed',
    result: '依据《医疗器械监督管理条例》，没收违法经营的医疗器械，处以罚款2万元。',
    enforcementOfficer: 3,
    enforcementOfficerName: '赵敏',
    remarks: '',
    createdAt: '2025-05-07T14:20:00',
    updatedAt: '2025-05-11T17:30:00',
    timeline: [
      {
        date: '2025-05-07T14:20:00',
        title: '案件登记',
        description: '接到举报，登记立案。'
      },
      {
        date: '2025-05-08T10:00:00',
        title: '现场检查',
        description: '执法人员赵敏前往现场检查，发现无证经营情况。'
      },
      {
        date: '2025-05-10T09:15:00',
        title: '证据整理',
        description: '整理检查笔录、照片等证据材料。'
      },
      {
        date: '2025-05-11T17:30:00',
        title: '下达处罚决定',
        description: '依法作出行政处罚决定。'
      }
    ],
    attachments: [
      {
        name: '现场检查记录.pdf',
        type: 'pdf',
        size: '1.8MB',
        uploadDate: '2025-05-08'
      },
      {
        name: '行政处罚决定书.pdf',
        type: 'pdf',
        size: '1.6MB',
        uploadDate: '2025-05-11'
      }
    ]
  },
  {
    id: 4,
    caseNumber: 'XC-2025-0153',
    type: 'sanitation',
    party: '下曲镇夜市摊位',
    contact: '',
    enforcementDate: '2025-05-07',
    location: '下曲镇文化广场周边',
    description: '夜市摊贩占道经营，乱扔垃圾，影响市容环境。经检查，发现约15家摊位存在占道经营、油烟扰民、垃圾随意丢弃等问题。',
    status: 'completed',
    result: '对10家摊位进行教育并处以警告，责令立即整改；对5家屡教不改的摊位依据《城市市容和环境卫生管理条例》处以罚款。',
    enforcementOfficer: 4,
    enforcementOfficerName: '刘伟',
    remarks: '已组织摊贩集中培训，规范经营。',
    createdAt: '2025-05-05T11:00:00',
    updatedAt: '2025-05-07T14:15:00',
    timeline: [
      {
        date: '2025-05-05T11:00:00',
        title: '案件登记',
        description: '巡查发现问题，登记立案。'
      },
      {
        date: '2025-05-07T09:30:00',
        title: '现场检查',
        description: '执法人员刘伟前往现场检查，记录违规情况。'
      },
      {
        date: '2025-05-07T14:15:00',
        title: '处理完成',
        description: '对违规摊贩进行处理，并组织培训。'
      }
    ],
    attachments: [
      {
        name: '现场照片.zip',
        type: 'zip',
        size: '8.5MB',
        uploadDate: '2025-05-07'
      }
    ]
  },
  {
    id: 5,
    caseNumber: 'XC-2025-0152',
    type: 'traffic',
    party: '下曲镇物流配送中心',
    contact: '0351-7654321',
    enforcementDate: '2025-05-06',
    location: '下曲镇工业园区西路15号',
    description: '货车长期占用公共道路停放，影响交通。经查，该物流中心有10余辆货车常年占用周边公共道路停放，造成道路拥堵，存在安全隐患。',
    status: 'completed',
    result: '依据《道路交通安全法》处以罚款5000元，要求规范停放。',
    enforcementOfficer: 5,
    enforcementOfficerName: '张明',
    remarks: '',
    createdAt: '2025-05-04T09:45:00',
    updatedAt: '2025-05-06T15:30:00',
    timeline: [
      {
        date: '2025-05-04T09:45:00',
        title: '案件登记',
        description: '接到群众投诉，登记立案。'
      },
      {
        date: '2025-05-06T10:30:00',
        title: '现场检查',
        description: '执法人员张明前往现场检查，确认违规停车情况。'
      },
      {
        date: '2025-05-06T15:30:00',
        title: '处罚决定',
        description: '下达行政处罚决定书，并要求限期整改。'
      }
    ],
    attachments: [
      {
        name: '违规停车照片.jpg',
        type: 'image',
        size: '4.2MB',
        uploadDate: '2025-05-06'
      },
      {
        name: '行政处罚决定书.pdf',
        type: 'pdf',
        size: '1.3MB',
        uploadDate: '2025-05-06'
      }
    ]
  },
  {
    id: 6,
    caseNumber: 'XC-2025-0151',
    type: 'environmental',
    party: '兴达建材厂',
    contact: '13598765432',
    enforcementDate: '2025-05-05',
    location: '下曲镇工业园区北路8号',
    description: '生产过程中粉尘污染严重，防尘设施不完善。经检查，该厂在生产过程中产生大量粉尘，厂区内外积尘严重，防尘网破损，喷淋系统未正常使用。',
    status: 'pending',
    result: '',
    enforcementOfficer: null,
    enforcementOfficerName: '',
    remarks: '已安排执法人员前往检查。',
    createdAt: '2025-05-03T10:30:00',
    updatedAt: '2025-05-03T10:30:00',
    timeline: [
      {
        date: '2025-05-03T10:30:00',
        title: '案件登记',
        description: '接到群众举报，登记立案。'
      }
    ],
    attachments: []
  },
  {
    id: 7,
    caseNumber: 'XC-2025-0150',
    type: 'other',
    party: '下曲镇农村电商服务中心',
    contact: '0351-7612345',
    enforcementDate: '2025-05-04',
    location: '下曲镇中心街78号',
    description: '消防设施不完善，存在安全隐患。经检查，发现该中心灭火器过期未更换，消防通道堆放杂物，部分消防指示标志损坏。',
    status: 'completed',
    result: '依据《消防法》责令限期整改，并处以警告。',
    enforcementOfficer: 2,
    enforcementOfficerName: '李华',
    remarks: '已完成整改，复查合格。',
    createdAt: '2025-05-02T14:00:00',
    updatedAt: '2025-05-09T16:20:00',
    timeline: [
      {
        date: '2025-05-02T14:00:00',
        title: '案件登记',
        description: '日常检查发现问题，登记立案。'
      },
      {
        date: '2025-05-04T11:00:00',
        title: '现场检查',
        description: '执法人员李华前往现场检查，记录消防隐患情况。'
      },
      {
        date: '2025-05-04T16:30:00',
        title: '下达整改通知',
        description: '下达责令整改通知书，要求7日内完成整改。'
      },
      {
        date: '2025-05-09T16:20:00',
        title: '复查合格',
        description: '复查发现已完成整改，消防设施符合要求。'
      }
    ],
    attachments: [
      {
        name: '消防隐患照片.jpg',
        type: 'image',
        size: '3.8MB',
        uploadDate: '2025-05-04'
      },
      {
        name: '整改通知书.pdf',
        type: 'pdf',
        size: '1.1MB',
        uploadDate: '2025-05-04'
      },
      {
        name: '复查记录.pdf',
        type: 'pdf',
        size: '1.3MB',
        uploadDate: '2025-05-09'
      }
    ]
  },
  {
    id: 8,
    caseNumber: 'XC-2025-0149',
    type: 'business',
    party: '诚信食品店',
    contact: '13687654321',
    enforcementDate: '2025-05-03',
    location: '下曲镇东街34号',
    description: '涉嫌销售过期食品，存在食品安全隐患。经检查，发现该店销售的部分食品已过保质期，且存在食品标签不规范等问题。',
    status: 'appealed',
    result: '依据《食品安全法》，没收违法所得，处以罚款1万元。',
    enforcementOfficer: 3,
    enforcementOfficerName: '赵敏',
    remarks: '当事人已提出申诉，正在复核中。',
    createdAt: '2025-05-02T16:30:00',
    updatedAt: '2025-05-10T11:15:00',
    timeline: [
      {
        date: '2025-05-02T16:30:00',
        title: '案件登记',
        description: '接到举报，登记立案。'
      },
      {
        date: '2025-05-03T09:45:00',
        title: '现场检查',
        description: '执法人员赵敏前往现场检查，发现过期食品。'
      },
      {
        date: '2025-05-05T14:20:00',
        title: '下达处罚决定',
        description: '依法作出行政处罚决定。'
      },
      {
        date: '2025-05-10T11:15:00',
        title: '申诉受理',
        description: '当事人提出申诉，已受理并开始复核。'
      }
    ],
    attachments: [
      {
        name: '过期食品照片.jpg',
        type: 'image',
        size: '2.5MB',
        uploadDate: '2025-05-03'
      },
      {
        name: '行政处罚决定书.pdf',
        type: 'pdf',
        size: '1.4MB',
        uploadDate: '2025-05-05'
      },
      {
        name: '申诉材料.pdf',
        type: 'pdf',
        size: '3.2MB',
        uploadDate: '2025-05-10'
      }
    ]
  }
]);

// 案件筛选和分页
const caseFilters = reactive({
  caseNumber: '',
  party: '',
  type: '',
  status: '',
  dateFrom: '',
  dateTo: '',
  location: '',
  officer: ''
});

const caseSortConfig = reactive({
  field: 'enforcementDate',
  direction: 'desc' // 'asc' 或 'desc'
});

const casePagination = reactive({
  currentPage: 1,
  pageSize: 10,
  totalItems: 0,
  totalPages: 0
});

// 模态框状态
const showCaseDetailsDialog = ref(false);
const currentCase = ref(null);

// ==================== 计算属性 ====================
// 案件管理计算属性
const filteredCases = computed(() => {
  let result = [...cases.value];
  
  // 应用案件编号筛选
  if (caseFilters.caseNumber) {
    result = result.filter(caseItem => 
      caseItem.caseNumber.toLowerCase().includes(caseFilters.caseNumber.toLowerCase())
    );
  }
  
  // 应用当事人筛选
  if (caseFilters.party) {
    result = result.filter(caseItem => 
      caseItem.party.toLowerCase().includes(caseFilters.party.toLowerCase())
    );
  }
  
  // 应用类型筛选
  if (caseFilters.type) {
    result = result.filter(caseItem => caseItem.type === caseFilters.type);
  }
  
  // 应用状态筛选
  if (caseFilters.status) {
    result = result.filter(caseItem => caseItem.status === caseFilters.status);
  }
  
  // 应用日期筛选
  if (caseFilters.dateFrom) {
    result = result.filter(caseItem => caseItem.enforcementDate >= caseFilters.dateFrom);
  }
  
  if (caseFilters.dateTo) {
    result = result.filter(caseItem => caseItem.enforcementDate <= caseFilters.dateTo);
  }
  
  // 应用地点筛选
  if (caseFilters.location) {
    result = result.filter(caseItem => 
      caseItem.location.toLowerCase().includes(caseFilters.location.toLowerCase())
    );
  }
  
  // 应用执法人员筛选
  if (caseFilters.officer) {
    result = result.filter(caseItem => 
      caseItem.enforcementOfficerName && 
      caseItem.enforcementOfficerName.toLowerCase().includes(caseFilters.officer.toLowerCase())
    );
  }
  
  // 应用排序
  result.sort((a, b) => {
    let comparison = 0;
    if (caseSortConfig.field === 'caseNumber') {
      comparison = a.caseNumber.localeCompare(b.caseNumber);
    } else if (caseSortConfig.field === 'enforcementDate') {
      comparison = new Date(a.enforcementDate) - new Date(b.enforcementDate);
    }
    
    return caseSortConfig.direction === 'asc' ? comparison : -comparison;
  });
  
  return result;
});

const paginatedCases = computed(() => {
  const startIndex = (casePagination.currentPage - 1) * casePagination.pageSize;
  const endIndex = startIndex + casePagination.pageSize;
  return filteredCases.value.slice(startIndex, endIndex);
});

const displayedCasePages = computed(() => {
  const pages = [];
//   casePagination.totalItems = filteredCases.value.length;
//   casePagination.totalPages = Math.ceil(casePagination.totalItems / casePagination.pageSize);
  
  // 显示当前页附近的页码
  let startPage = Math.max(1, casePagination.currentPage - 1);
  let endPage = Math.min(casePagination.totalPages, casePagination.currentPage + 1);
  
  // 确保显示至少3个页码（如果有足够的页）
  if (endPage - startPage + 1 < 3) {
    if (startPage === 1) {
      endPage = Math.min(3, casePagination.totalPages);
    } else if (endPage === casePagination.totalPages) {
      startPage = Math.max(1, casePagination.totalPages - 2);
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

const printPage = () => {
  window.print();
};

// 搜索面板方法
const toggleSearchPanel = () => {
  isSearchPanelCollapsed.value = !isSearchPanelCollapsed.value;
};

// 案件管理方法
const getCaseTypeLabel = (type) => {
  const types = {
    'environmental': '环境污染',
    'construction': '违章建筑',
    'business': '无证经营',
    'sanitation': '环境卫生',
    'traffic': '交通违规',
    'other': '其他违规'
  };
  return types[type] || type;
};

const getCaseStatusLabel = (status) => {
  const statuses = {
    'pending': '待处理',
    'processing': '处理中',
    'completed': '已办结',
    'appealed': '申诉中'
  };
  return statuses[status] || status;
};

const searchCases = () => {
  casePagination.currentPage = 1; // 重置到第一页
};

const resetCaseFilters = () => {
  Object.keys(caseFilters).forEach(key => {
    caseFilters[key] = '';
  });
  casePagination.currentPage = 1;
};

const sortCases = (field) => {
  if (caseSortConfig.field === field) {
    // 如果已经按此字段排序，则切换排序方向
    caseSortConfig.direction = caseSortConfig.direction === 'asc' ? 'desc' : 'asc';
  } else {
    // 否则，设置新的排序字段，默认降序
    caseSortConfig.field = field;
    caseSortConfig.direction = 'desc';
  }
};

const getSortIcon = (field) => {
  if (caseSortConfig.field !== field) return '';
  return caseSortConfig.direction === 'asc' ? 'icon-sort-asc' : 'icon-sort-desc';
};

const goToCasePage = (page) => {
  casePagination.currentPage = page;
};

const handleCasePageSizeChange = () => {
  casePagination.currentPage = 1; // 重置到第一页
};

const viewCaseDetails = (caseId) => {
  const caseItem = cases.value.find(item => item.id === caseId);
  if (caseItem) {
    currentCase.value = { ...caseItem };
    showCaseDetailsDialog.value = true;
  }
};

const closeCaseDetailsModal = () => {
  showCaseDetailsDialog.value = false;
  currentCase.value = null;
};

const printCaseDetails = (caseId) => {
  const caseItem = cases.value.find(item => item.id === caseId);
  if (caseItem) {
    // 在实际应用中，这里应该调用打印功能
    console.log('打印案件详情:', caseItem.caseNumber);
    alert(`正在打印案件 ${caseItem.caseNumber} 的详细信息`);
  }
};

const printCurrentCaseDetails = () => {
  if (currentCase.value) {
    // 在实际应用中，这里应该调用打印功能
    console.log('打印当前查看的案件详情:', currentCase.value.caseNumber);
    alert(`正在打印案件 ${currentCase.value.caseNumber} 的详细信息`);
  }
};

const exportCases = () => {
  // 在实际应用中，这里应该调用导出API
  console.log('导出案件记录');
  alert('正在导出案件记录，请稍候...');
};

const exportCaseDetails = () => {
  if (currentCase.value) {
    // 在实际应用中，这里应该调用导出API
    console.log('导出案件详情:', currentCase.value.caseNumber);
    alert(`正在导出案件 ${currentCase.value.caseNumber} 的详细信息`);
  }
};

const getAttachmentIconClass = (type) => {
  const iconClasses = {
    'pdf': 'icon-pdf',
    'image': 'icon-image',
    'zip': 'icon-zip',
    'doc': 'icon-doc',
    'xls': 'icon-xls'
  };
  return iconClasses[type] || 'icon-file';
};

const downloadAttachment = (attachment) => {
  // 在实际应用中，这里应该调用下载API
  console.log('下载附件:', attachment.name);
  alert(`正在下载附件: ${attachment.name}`);
};

// 生命周期钩子
onMounted(() => {
  // 初始化操作
  console.log('案件查询组件已挂载');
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

.icon-print::before {
  content: "🖨";
  margin-right: 5px;
}

.icon-search::before {
  content: "🔍";
  margin-right: 5px;
}

.icon-reset::before {
  content: "↺";
  margin-right: 5px;
}

.icon-eye::before {
  content: "👁";
}

.icon-export::before {
  content: "↓";
  margin-right: 5px;
}

.icon-download::before {
  content: "⬇";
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

.icon-image::before {
  content: "IMG";
  font-size: 12px;
  background-color: #67c23a;
  color: white;
  padding: 2px 4px;
  border-radius: 2px;
}

.icon-zip::before {
  content: "ZIP";
  font-size: 12px;
  background-color: #409eff;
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

.icon-file::before {
  content: "FILE";
  font-size: 12px;
  background-color: #909399;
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

.filter-actions {
  display: flex;
  justify-content: center;
  gap: 15px;
  margin-top: 20px;
}

.btn-primary {
  height: 36px;
  border-radius: 4px;
  padding: 0 20px;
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
  padding: 0 20px;
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  color: #666;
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

.col-id {
  width: 120px;
}

.col-type, .col-status {
  width: 100px;
}

.col-date, .col-officer {
  width: 100px;
}

.col-actions {
  width: 80px;
  text-align: center;
}

.badge {
  display: inline-block;
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
  color: #fff;
}

.badge-environmental {
  background-color: #1890ff;
}

.badge-construction {
  background-color: #52c41a;
}

.badge-business {
  background-color: #fa8c16;
}

.badge-sanitation {
  background-color: #722ed1;
}

.badge-traffic {
  background-color: #f5222d;
}

.badge-other {
  background-color: #13c2c2;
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

.status-processing {
  background-color: #1890ff;
}

.status-completed {
  background-color: #52c41a;
}

.status-appealed {
  background-color: #f5222d;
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

/* 案件详情样式 */
.case-details {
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

/* 时间线样式 */
.timeline {
  position: relative;
  padding-left: 20px;
  margin-left: 10px;
}

.timeline::before {
  content: '';
  position: absolute;
  top: 0;
  bottom: 0;
  left: 0;
  width: 2px;
  background-color: #e8e8e8;
}

.timeline-item {
  position: relative;
  padding-bottom: 20px;
}

.timeline-item:last-child {
  padding-bottom: 0;
}

.timeline-point {
  position: absolute;
  left: -26px;
  width: 12px;
  height: 12px;
  border-radius: 50%;
  background-color: #1890ff;
  border: 2px solid #fff;
  z-index: 1;
}

.timeline-content {
  padding-left: 15px;
}

.timeline-date {
  font-size: 12px;
  color: #999;
  margin-bottom: 5px;
}

.timeline-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 5px;
}

.timeline-description {
  font-size: 14px;
  color: #666;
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

  .pagination {
    flex-direction: column;
    align-items: flex-start;
  }

  .page-controls {
    margin-top: 10px;
  }
}

@media (max-width: 576px) {
  .panel-header {
    flex-direction: column;
    align-items: flex-start;
  }

  .panel-actions {
    margin-top: 10px;
  }

  .filter-actions {
    flex-direction: column;
    gap: 10px;
  }

  .btn-primary, .btn-reset {
    width: 100%;
  }
}

/* 打印样式 */
@media print {
  .header, .main-nav, .breadcrumb-container, .page-actions, 
  .search-panel, .pagination, .modal-overlay {
    display: none !important;
  }

  .main-content {
    padding: 0;
  }

  .container {
    max-width: 100%;
    padding: 0;
  }

  .data-table th, .data-table td {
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