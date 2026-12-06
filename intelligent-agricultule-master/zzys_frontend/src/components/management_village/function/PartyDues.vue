<template>
<div class="party-dues-page">
  <!-- 页面标题和操作按钮 -->
  <div class="page-header">
    <h2 class="page-title">党费管理</h2>
    <div class="header-actions">
      <button class="add-btn" @click="showAddPaymentModal = true">
        <i class="add-icon">➕</i> 记录缴费
      </button>
    </div>
  </div>

  <!-- 党费统计信息 -->
  <div class="stats-overview">
    <div class="stats-card">
      <div class="stats-icon" style="background: #e3f2fd;">
        <span style="font-size: 24px; color: #1976d2;">💰</span>
      </div>
      <div class="stats-content">
        <div class="stats-value">{{ duesStats.totalAmount.toFixed(2) }}元</div>
        <div class="stats-label">本年度累计</div>
      </div>
      <div class="stats-trend" :class="duesStats.amountTrend > 0 ? 'up' : 'down'">
        {{ duesStats.amountTrend > 0 ? '↑' : '↓' }} {{ Math.abs(duesStats.amountTrend).toFixed(1) }}%
      </div>
    </div>
    
    <div class="stats-card">
      <div class="stats-icon" style="background: #fff3e0;">
        <span style="font-size: 24px; color: #f57c00;">📊</span>
      </div>
      <div class="stats-content">
        <div class="stats-value">{{ duesStats.avgAmount.toFixed(2) }}元</div>
        <div class="stats-label">人均党费</div>
      </div>
      <div class="stats-detail">{{ duesStats.totalMembers }}名党员</div>
    </div>
    
  </div>

  <!-- 党费收缴趋势图 -->
  <div class="dues-trend-chart">
    <div class="section-header">
      <h3 class="section-title">党费收缴趋势</h3>
      <div class="year-selector">
        <select v-model="selectedYear" @change="updateTrendChart">
          <option value="2025">2025年</option>
          <option value="2024">2024年</option>
          <option value="2023">2023年</option>
        </select>
      </div>
    </div>
    <div class="chart-container">
      <div class="chart-legend">
        <div class="legend-item">
          <div class="legend-color" style="background-color: #3498db;"></div>
          <div class="legend-label">缴纳金额</div>
        </div>
        <div class="legend-item">
          <div class="legend-color" style="background-color: #e74c3c;"></div>
          <div class="legend-label">缴纳人数</div>
        </div>
      </div>
      <div class="chart-grid">
        <div class="chart-y-axis">
          <div v-for="(value, index) in yAxisValues" :key="index" class="y-axis-label">{{ value }}元</div>
        </div>
        <div class="chart-content">
          <div v-for="(month, index) in monthlyData" :key="index" class="chart-column">
            <div class="column-bars">
              <div class="amount-bar" :style="{ height: `${getBarHeight(month.amount)}px`, backgroundColor: '#3498db' }"></div>
              <div class="count-bar" :style="{ height: `${getCountBarHeight(month.count)}px`, backgroundColor: '#e74c3c' }"></div>
            </div>
            <div class="column-label">{{ month.month }}月</div>
            <div class="column-values">
              <div class="amount-value">{{ month.amount.toFixed(0) }}元</div>
              <div class="count-value">{{ month.count }}人</div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>

  <!-- 党费记录筛选器 -->
  <div class="filter-container">
    <div class="search-container">
      <input 
        type="text" 
        v-model="searchKeyword" 
        placeholder="搜索党员姓名或身份证号" 
        class="search-input"
        @keyup.enter="handleSearch"
      />
      <button class="search-btn" @click="handleSearch">
        <i class="search-icon">🔍</i>
      </button>
    </div>
    <div class="filter-group">
      <label>缴费时间:</label>
      <input 
        type="date" 
        v-model="filters.startDate" 
        :max="filters.endDate" 
        class="date-input"
        @change="handleFilterChange"
      />
      <span>至</span>
      <input 
        type="date" 
        v-model="filters.endDate" 
        :min="filters.startDate" 
        class="date-input"
        @change="handleFilterChange"
      />
    </div>
    <div class="filter-group">
      <label>缴费方式:</label>
      <select v-model="filters.paymentMethod" @change="handleFilterChange">
        <option value="all">全部</option>
        <option value="现金">现金</option>
        <option value="银行转账">银行转账</option>
        <option value="微信支付">微信支付</option>
        <option value="支付宝">支付宝</option>
        <option value="工资代扣">工资代扣</option>
      </select>
    </div>
    <button class="reset-btn" @click="resetFilters">重置筛选</button>
  </div>

  <!-- 党费记录表格 -->
  <div class="dues-table-container">
    <table class="dues-table">
      <thead>
        <tr>
          <th class="sortable" @click="sortBy('memberName')">
            党员姓名
            <i v-if="sortField === 'memberName'" class="sort-icon">{{ sortOrder === 'asc' ? '↑' : '↓' }}</i>
          </th>
          <th>身份证号</th>
          <th class="sortable" @click="sortBy('paymentDate')">
            缴费日期
            <i v-if="sortField === 'paymentDate'" class="sort-icon">{{ sortOrder === 'asc' ? '↑' : '↓' }}</i>
          </th>
          <th class="sortable" @click="sortBy('amount')">
            缴费金额
            <i v-if="sortField === 'amount'" class="sort-icon">{{ sortOrder === 'asc' ? '↑' : '↓' }}</i>
          </th>
          <th>缴费方式</th>
          <th>缴费期间</th>
          <th>收款人</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="(payment, index) in displayedPayments" :key="index">
          <td>{{ payment.memberName }}</td>
          <td>{{ maskIdCard(payment.idCard) }}</td>
          <td>{{ payment.paymentDate }}</td>
          <td>{{ payment.amount.toFixed(2) }}元</td>
          <td>{{ payment.paymentMethod }}</td>
          <td>{{ payment.period }}</td>
          <td>{{ payment.collector }}</td>
          <td class="actions">
            <button class="action-btn view-btn" @click="viewPaymentDetail(payment)">
              <i class="view-icon">👁️</i>
            </button>
            <button class="action-btn edit-btn" @click="editPayment(payment)">
              <i class="edit-icon">✏️</i>
            </button>
            <button class="action-btn delete-btn" @click="confirmDeletePayment(payment)">
              <i class="delete-icon">🗑️</i>
            </button>
          </td>
        </tr>
        <tr v-if="displayedPayments.length === 0">
          <td colspan="8" class="no-data">没有找到符合条件的党费记录</td>
        </tr>
      </tbody>
    </table>
  </div>

  <!-- 分页控件 -->
  <div class="pagination" v-if="totalPages > 1">
    <button 
      class="pagination-btn" 
      :disabled="currentPage === 1" 
      @click="currentPage--"
    >上一页</button>
    <div class="page-numbers">
      <button 
        v-for="page in totalPages" 
        :key="page" 
        class="page-number" 
        :class="{ active: currentPage === page }"
        @click="currentPage = page"
      >{{ page }}</button>
    </div>
    <button 
      class="pagination-btn" 
      :disabled="currentPage === totalPages" 
      @click="currentPage++"
    >下一页</button>
    <span class="pagination-info">共 {{ totalItems }} 条记录，每页 {{ pageSize }} 条</span>
  </div>

  <!-- 缴费详情模态框 -->
  <div class="modal" v-if="showDetailModal">
    <div class="modal-content detail-modal">
      <div class="modal-header">
        <h3>缴费详情</h3>
        <button class="close-btn" @click="showDetailModal = false">×</button>
      </div>
      <div class="modal-body">
        <div class="payment-detail" v-if="selectedPayment">
          <div class="detail-header">
            <div class="detail-title">{{ selectedPayment.memberName }} 的党费缴纳记录</div>
            <div class="detail-status paid">已缴费</div>
          </div>
          
          <div class="detail-info-grid">
            <div class="detail-info-item">
              <div class="info-label">缴费日期</div>
              <div class="info-value">{{ selectedPayment.paymentDate }}</div>
            </div>
            <div class="detail-info-item">
              <div class="info-label">缴费金额</div>
              <div class="info-value">{{ selectedPayment.amount.toFixed(2) }}元</div>
            </div>
            <div class="detail-info-item">
              <div class="info-label">缴费方式</div>
              <div class="info-value">{{ selectedPayment.paymentMethod }}</div>
            </div>
            <div class="detail-info-item">
              <div class="info-label">缴费期间</div>
              <div class="info-value">{{ selectedPayment.period }}</div>
            </div>
            <div class="detail-info-item">
              <div class="info-label">收款人</div>
              <div class="info-value">{{ selectedPayment.collector }}</div>
            </div>
            <div class="detail-info-item">
              <div class="info-label">收据编号</div>
              <div class="info-value">{{ selectedPayment.receiptNo }}</div>
            </div>
          </div>
          
          <div class="detail-section">
            <h4>党员信息</h4>
            <div class="detail-info-grid">
              <div class="detail-info-item">
                <div class="info-label">党员姓名</div>
                <div class="info-value">{{ selectedPayment.memberName }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">身份证号</div>
                <div class="info-value">{{ maskIdCard(selectedPayment.idCard) }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">党员类型</div>
                <div class="info-value">{{ selectedPayment.memberType }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">所属支部</div>
                <div class="info-value">{{ selectedPayment.branch }}</div>
              </div>
            </div>
          </div>
          
          <div class="detail-section">
            <h4>备注信息</h4>
            <div class="detail-remarks">
              {{ selectedPayment.remarks || '无备注信息' }}
            </div>
          </div>
        </div>
      </div>
      <div class="modal-footer">
        <button class="edit-btn wide-btn" @click="editPayment(selectedPayment)">
          编辑记录
        </button>
        <button class="print-receipt-btn" @click="printReceipt(selectedPayment)">
          打印收据
        </button>
        <button class="cancel-btn" @click="showDetailModal = false">关闭</button>
      </div>
    </div>
  </div>

  <!-- 缴费历史模态框 -->
  <div class="modal" v-if="showHistoryModal">
    <div class="modal-content history-modal">
      <div class="modal-header">
        <h3>缴费历史记录</h3>
        <button class="close-btn" @click="showHistoryModal = false">×</button>
      </div>
      <div class="modal-body">
        <div class="history-header" v-if="selectedMember">
          <div class="member-info">
            <div class="member-avatar">
              <img :src="selectedMember.avatar || '/default-avatar.png'" alt="党员头像">
            </div>
            <div class="member-details">
              <div class="member-name">{{ selectedMember.name }}</div>
              <div class="member-meta">
                <span class="member-type" :class="selectedMember.type === '正式党员' ? 'regular' : 'probationary'">
                  {{ selectedMember.type }}
                </span>
                <span class="member-position">{{ selectedMember.position || '普通党员' }}</span>
              </div>
            </div>
          </div>
          <div class="dues-summary">
            <div class="dues-summary-item">
              <div class="summary-label">应缴金额</div>
              <div class="summary-value">{{ selectedMember.duesAmount.toFixed(2) }}元/月</div>
            </div>
            <div class="dues-summary-item">
              <div class="summary-label">缴费状态</div>
              <div class="summary-value" :class="getDuesStatusClass(selectedMember)">
                {{ getDuesStatusText(selectedMember) }}
              </div>
            </div>
            <div class="dues-summary-item">
              <div class="summary-label">缴费至</div>
              <div class="summary-value">{{ selectedMember.paidUntil || '无记录' }}</div>
            </div>
          </div>
        </div>
        
        <div class="history-list">
          <div v-if="paymentHistory.length === 0" class="no-data">
            暂无缴费记录
          </div>
          <div v-else class="history-timeline">
            <div v-for="(year, yearIndex) in groupedHistory" :key="yearIndex" class="history-year">
              <div class="year-label">{{ year.year }}年</div>
              <div class="year-payments">
                <div v-for="(payment, paymentIndex) in year.payments" :key="paymentIndex" class="history-item">
                  <div class="history-date">
                    <div class="date-dot"></div>
                    <div class="date-text">{{ payment.paymentDate }}</div>
                  </div>
                  <div class="history-card">
                    <div class="history-header">
                      <div class="history-amount">{{ payment.amount.toFixed(2) }}元</div>
                      <div class="history-period">{{ payment.period }}</div>
                    </div>
                    <div class="history-details">
                      <div class="history-detail-item">
                        <span class="detail-label">缴费方式:</span>
                        <span class="detail-value">{{ payment.paymentMethod }}</span>
                      </div>
                      <div class="history-detail-item">
                        <span class="detail-label">收款人:</span>
                        <span class="detail-value">{{ payment.collector }}</span>
                      </div>
                      <div class="history-detail-item">
                        <span class="detail-label">收据编号:</span>
                        <span class="detail-value">{{ payment.receiptNo }}</span>
                      </div>
                    </div>
                    <div class="history-actions">
                      <button class="action-btn view-btn small" @click="viewPaymentDetail(payment)">
                        <i class="view-icon">👁️</i> 详情
                      </button>
                      <button class="action-btn print-btn small" @click="printReceipt(payment)">
                        <i class="print-icon">🖨️</i> 打印收据
                      </button>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
      <div class="modal-footer">
        <button class="add-btn wide-btn" @click="recordPayment(selectedMember)">
          记录新缴费
        </button>
        <button class="cancel-btn" @click="showHistoryModal = false">关闭</button>
      </div>
    </div>
  </div>

  <!-- 新增/编辑缴费模态框 -->
  <div class="modal" v-if="showAddPaymentModal || showEditModal">
    <div class="modal-content edit-modal">
      <div class="modal-header">
        <h3>{{ showEditModal ? '编辑缴费记录' : '记录党费缴纳' }}</h3>
        <button class="close-btn" @click="closeEditModal">×</button>
      </div>
      <div class="modal-body">
        <form class="payment-form" @submit.prevent="savePayment">
          <div class="form-section">
            <h4>基本信息</h4>
            <div class="form-row">
              <div class="form-group" v-if="!selectedMember || showEditModal">
                <label for="memberName">党员姓名 <span class="required">*</span></label>
                <select id="memberName" v-model="paymentForm.memberId" required @change="updateMemberInfo">
                  <option value="">请选择党员</option>
                  <option v-for="member in allMembers" :key="member.id" :value="member.id">
                    {{ member.name }}
                  </option>
                </select>
              </div>
              <div class="form-group" v-else>
                <label>党员姓名</label>
                <div class="form-static-value">{{ selectedMember.name }}</div>
                <input type="hidden" v-model="paymentForm.memberId">
              </div>
              
              <div class="form-group">
                <label for="paymentDate">缴费日期 <span class="required">*</span></label>
                <input type="date" id="paymentDate" v-model="paymentForm.paymentDate" required>
              </div>
            </div>
            
            <div class="form-row">
              <div class="form-group">
                <label for="startPeriod">缴费期间 <span class="required">*</span></label>
                <div class="period-inputs">
                  <input type="month" id="startPeriod" v-model="paymentForm.startPeriod" required>
                  <span>至</span>
                  <input type="month" id="endPeriod" v-model="paymentForm.endPeriod" required :min="paymentForm.startPeriod">
                </div>
              </div>
            </div>
            
            <div class="form-row">
              <div class="form-group">
                <label for="amount">缴费金额 <span class="required">*</span></label>
                <div class="amount-input">
                  <input type="number" id="amount" v-model="paymentForm.amount" step="0.01" min="0" required>
                  <span class="currency">元</span>
                </div>
              </div>
              
              <div class="form-group">
                <label for="paymentMethod">缴费方式 <span class="required">*</span></label>
                <select id="paymentMethod" v-model="paymentForm.paymentMethod" required>
                  <option value="现金">现金</option>
                  <option value="银行转账">银行转账</option>
                  <option value="微信支付">微信支付</option>
                  <option value="支付宝">支付宝</option>
                  <option value="工资代扣">工资代扣</option>
                </select>
              </div>
            </div>
            
            <div class="form-row">
              <div class="form-group">
                <label for="collector">收款人 <span class="required">*</span></label>
                <input type="text" id="collector" v-model="paymentForm.collector" required>
              </div>
              
              <div class="form-group">
                <label for="receiptNo">收据编号</label>
                <input type="text" id="receiptNo" v-model="paymentForm.receiptNo">
              </div>
            </div>
          </div>
          
          <div class="form-section">
            <h4>备注信息</h4>
            <div class="form-group">
              <label for="remarks">备注</label>
              <textarea id="remarks" v-model="paymentForm.remarks" rows="3"></textarea>
            </div>
          </div>
          
          <div class="form-actions">
            <button type="submit" class="submit-btn">{{ showEditModal ? '保存修改' : '保存缴费记录' }}</button>
            <button type="button" class="cancel-btn" @click="closeEditModal">取消</button>
          </div>
        </form>
      </div>
    </div>
  </div>

  <!-- 删除确认模态框 -->
  <div class="modal" v-if="showDeleteModal">
    <div class="modal-content delete-modal">
      <div class="modal-header">
        <h3>删除确认</h3>
        <button class="close-btn" @click="showDeleteModal = false">×</button>
      </div>
      <div class="modal-body">
        <p class="delete-message">
          确定要删除 <span class="delete-name">{{ selectedPayment ? selectedPayment.memberName : '' }}</span> 
          于 <span class="delete-date">{{ selectedPayment ? selectedPayment.paymentDate : '' }}</span> 
          的缴费记录吗？此操作不可撤销。
        </p>
      </div>
      <div class="modal-footer">
        <button class="delete-confirm-btn" @click="deletePayment">确定删除</button>
        <button class="cancel-btn" @click="showDeleteModal = false">取消</button>
      </div>
    </div>
  </div>

  <!-- 提醒确认模态框 -->
  <div class="modal" v-if="showReminderModal">
    <div class="modal-content reminder-modal">
      <div class="modal-header">
        <h3>发送缴费提醒</h3>
        <button class="close-btn" @click="showReminderModal = false">×</button>
      </div>
      <div class="modal-body">
        <div class="reminder-member-info" v-if="selectedMember">
          <div class="member-name">{{ selectedMember.name }}</div>
          <div class="member-phone">{{ selectedMember.phone }}</div>
        </div>
        
        <div class="form-group">
          <label for="reminderMethod">提醒方式</label>
          <select id="reminderMethod" v-model="reminderForm.method">
            <option value="sms">短信提醒</option>
            <option value="call">电话提醒</option>
            <option value="app">APP推送</option>
          </select>
        </div>
        
        <div class="form-group">
          <label for="reminderMessage">提醒内容</label>
          <textarea id="reminderMessage" v-model="reminderForm.message" rows="4"></textarea>
        </div>
      </div>
      <div class="modal-footer">
        <button class="submit-btn" @click="sendReminderMessage">发送提醒</button>
        <button class="cancel-btn" @click="showReminderModal = false">取消</button>
      </div>
    </div>
  </div>
</div>
</template>

<script setup>
import { ref, computed, onMounted, watch } from 'vue';
import { partyDuesPaymentAPI } from '@/api/village-management/partyDuesPayment';
import { partyMemberAPI } from '@/api/village-management/partyMember';

// 党费统计数据
const duesStats = ref({
  totalAmount: 0,
  amountTrend: 0,
  avgAmount: 0,
  totalMembers: 0,
  paidMembers: 0,
  paymentRate: 0,
  unpaidCount: 0,
  overdueCount: 0
});

// 党员数据
const allMembers = ref([]);
const loading = ref(false);
const duesPayments = ref([]); // 当前页的缴费记录（用于表格展示）
const allDuesPayments = ref([]); // 所有缴费记录（用于状态计算）
const total = ref(0);

// 加载党员列表
const loadMembers = async () => {
  try {
    const response = await partyMemberAPI.getPartyMemberList({
      page: 1,
      pageSize: 1000 // 获取所有党员
    });
    if (response && response.code === 200 && response.data) {
      allMembers.value = (response.data.list || []).map(member => ({
        ...member,
        duesAmount: 30.00, // 默认党费金额，实际应该从党员信息中获取
        duesStatus: 'unpaid',
        lastPaymentDate: '',
        paidUntil: '',
        paymentMethod: ''
      }));
      
      // 根据已加载的缴费记录更新党员状态，不需要单独为每个党员请求
      updateAllMembersDuesStatus();
    }
  } catch (error) {
    console.error('加载党员列表失败:', error);
  }
};

// 加载缴费记录
const loadDuesPayments = async () => {
  try {
    loading.value = true;
    const params = {
      page: currentPage.value,
      pageSize: pageSize.value,
      keyword: searchKeyword.value || undefined,
      startDate: filters.value.startDate || undefined,
      endDate: filters.value.endDate || undefined,
      paymentMethod: filters.value.paymentMethod !== 'all' ? filters.value.paymentMethod : undefined,
      sortField: sortField.value,
      sortOrder: sortOrder.value
    };
    
    const response = await partyDuesPaymentAPI.getDuesPaymentList(params);
    if (response && response.code === 200 && response.data) {
      duesPayments.value = response.data.list || [];
      total.value = response.data.total || 0;
      
      // 表格展示的数据已更新，状态更新会在 loadAllDuesPayments 后统一处理
    }
  } catch (error) {
    console.error('加载缴费记录失败:', error);
    duesPayments.value = [];
    total.value = 0;
  } finally {
    loading.value = false;
  }
};

// 加载统计数据（全部由后端计算）
const loadStatistics = async () => {
  try {
    const response = await partyDuesPaymentAPI.getDuesPaymentStatistics();
    if (response && response.code === 200 && response.data) {
      const stats = response.data;
      const totalAmount = stats.totalAmount ? parseFloat(stats.totalAmount) : 0;
      const avgAmount = stats.avgAmount ? parseFloat(stats.avgAmount) : 0;
      const totalMembers = stats.totalMembers ? parseInt(stats.totalMembers) : 0;
      const thisYearAmount = stats.thisYearAmount ? parseFloat(stats.thisYearAmount) : 0;
      const allPartyMembers = stats.allPartyMembers ? parseInt(stats.allPartyMembers) : 0;
      
      // 直接使用后端返回的统计数据
      const paidMembers = stats.paidMembers ? parseInt(stats.paidMembers) : 0;
      const unpaidCount = stats.unpaidMembers ? parseInt(stats.unpaidMembers) : 0;
      const overdueCount = stats.overdueMembers ? parseInt(stats.overdueMembers) : 0;
      const paymentRate = stats.paymentRate ? parseFloat(stats.paymentRate) : 0;
      
      // 优先使用后端返回的本年度金额
      const displayAmount = thisYearAmount > 0 ? thisYearAmount : totalAmount;
      
      duesStats.value = {
        totalAmount: displayAmount,
        amountTrend: 0, // 趋势计算需要对比数据
        avgAmount: avgAmount,
        totalMembers: allPartyMembers > 0 ? allPartyMembers : totalMembers,
        paidMembers: paidMembers,
        paymentRate: paymentRate,
        unpaidCount: unpaidCount,
        overdueCount: overdueCount
      };
    }
  } catch (error) {
    console.error('加载统计数据失败:', error);
  }
};

// 加载月度趋势数据
const loadMonthlyTrend = async () => {
  try {
    const response = await partyDuesPaymentAPI.getMonthlyPaymentTrend(selectedYear.value);
    if (response && response.code === 200 && response.data) {
      const months = ['01', '02', '03', '04', '05', '06', '07', '08', '09', '10', '11', '12'];
      monthlyData.value = months.map(month => {
        const data = response.data.find(item => item.month === `${selectedYear.value}-${month}`);
        return {
          month: parseInt(month),
          amount: data ? parseFloat(data.amount || 0) : 0,
          count: data ? parseInt(data.count || 0) : 0
        };
      });
    }
  } catch (error) {
    console.error('加载月度趋势失败:', error);
  }
};

// 加载所有缴费记录（用于状态计算）
const loadAllDuesPayments = async () => {
  try {
    const params = {
      page: 1,
      pageSize: 10000, // 获取所有记录用于状态计算
      keyword: undefined,
      startDate: undefined,
      endDate: undefined,
      paymentMethod: undefined,
      sortField: 'paymentDate',
      sortOrder: 'desc'
    };
    
    const response = await partyDuesPaymentAPI.getDuesPaymentList(params);
    if (response && response.code === 200 && response.data) {
      allDuesPayments.value = response.data.list || [];
    }
  } catch (error) {
    console.error('加载所有缴费记录失败:', error);
    allDuesPayments.value = [];
  }
};

// 根据已加载的缴费记录更新所有党员状态（批量更新，不需要单独请求）
const updateAllMembersDuesStatus = () => {
  // 按党员ID分组缴费记录（使用所有记录，而不仅仅是当前页）
  const paymentsByMember = {};
  allDuesPayments.value.forEach(payment => {
    if (!paymentsByMember[payment.memberId]) {
      paymentsByMember[payment.memberId] = [];
    }
    paymentsByMember[payment.memberId].push(payment);
  });
  
  // 更新每个党员的状态
  allMembers.value.forEach(member => {
    const payments = paymentsByMember[member.id] || [];
    
    if (payments.length === 0) {
      member.duesStatus = 'unpaid';
      member.lastPaymentDate = '';
      member.paidUntil = '';
      return;
    }
    
    // 按缴费日期排序，获取最新记录
    payments.sort((a, b) => new Date(b.paymentDate) - new Date(a.paymentDate));
    const latestPayment = payments[0];
    
    member.lastPaymentDate = latestPayment.paymentDate;
    
    // 解析缴费期间的结束日期
    const endPeriodParts = latestPayment.endPeriod.split('-');
    const endYear = parseInt(endPeriodParts[0]);
    const endMonth = parseInt(endPeriodParts[1]);
    // 计算该月份的最后一天
    const endDate = new Date(endYear, endMonth, 0); // 0 表示上个月的最后一天，即当前月份的最后一天
    member.paidUntil = formatDate(endDate);
    
    // 判断缴费状态（基于月份比较，而不是具体日期）
    const now = new Date();
    const nowYear = now.getFullYear();
    const nowMonth = now.getMonth() + 1; // getMonth() 返回 0-11，需要加1
    const paidYear = endYear;
    const paidMonth = endMonth;
    
    // 计算月份差值
    const monthsDiff = (nowYear - paidYear) * 12 + (nowMonth - paidMonth);
    
    if (monthsDiff <= 0) {
      // 缴费截止月份还未到，算已缴费
      member.duesStatus = 'paid';
    } else if (monthsDiff > 2) {
      // 超过2个月未缴，算逾期
      member.duesStatus = 'overdue';
    } else {
      // 1-2个月未缴，算待缴
      member.duesStatus = 'unpaid';
    }
    
    member.paymentMethod = latestPayment.paymentMethod || '';
  });
};

// 单个党员状态更新（保留用于实时更新场景）
const updateMemberDuesStatus = async (memberId) => {
  try {
    const response = await partyDuesPaymentAPI.getDuesPaymentsByMemberId(memberId);
    if (response && response.code === 200 && response.data) {
      const payments = response.data || [];
      const member = allMembers.value.find(m => m.id === memberId);
      if (!member) return;
      
      if (payments.length === 0) {
        member.duesStatus = 'unpaid';
        member.lastPaymentDate = '';
        member.paidUntil = '';
        return;
      }
      
      // 按缴费日期排序
      payments.sort((a, b) => new Date(b.paymentDate) - new Date(a.paymentDate));
      const latestPayment = payments[0];
      
      member.lastPaymentDate = latestPayment.paymentDate;
      
      // 解析缴费期间的结束日期
      const endPeriodParts = latestPayment.endPeriod.split('-');
      const endYear = parseInt(endPeriodParts[0]);
      const endMonth = parseInt(endPeriodParts[1]);
      const endDate = new Date(endYear, endMonth, 0);
      member.paidUntil = formatDate(endDate);
      
      // 判断缴费状态
      const now = new Date();
      if (endDate >= now) {
        member.duesStatus = 'paid';
      } else {
        const monthsDiff = (now.getFullYear() - endDate.getFullYear()) * 12 + now.getMonth() - endDate.getMonth();
        if (monthsDiff > 2) {
          member.duesStatus = 'overdue';
        } else {
          member.duesStatus = 'unpaid';
        }
      }
      
      member.paymentMethod = latestPayment.paymentMethod || '';
    }
  } catch (error) {
    console.error('更新党员缴费状态失败:', error);
  }
};

// 生成更多党员数据函数已删除，改为API调用

// 格式化日期
const formatDate = (date) => {
  const year = date.getFullYear();
  const month = String(date.getMonth() + 1).padStart(2, '0');
  const day = String(date.getDate()).padStart(2, '0');
  return `${year}-${month}-${day}`;
};

// 党费缴纳记录（从API加载，不再使用mock数据）

// 党费收缴趋势图数据
const selectedYear = ref(new Date().getFullYear());
const monthlyData = ref([]);

// Y轴刻度
const yAxisValues = ref([15000, 12000, 9000, 6000, 3000, 0]);

// 更新趋势图
const updateTrendChart = async () => {
  await loadMonthlyTrend();
};

// 计算柱状图高度
const getBarHeight = (amount) => {
  const maxAmount = Math.max(...yAxisValues.value);
  const chartHeight = 200; // 图表高度
  return amount / maxAmount * chartHeight;
};

// 计算人数柱状图高度
const getCountBarHeight = (count) => {
  const maxCount = 70; // 最大人数
  const chartHeight = 200; // 图表高度
  return count / maxCount * chartHeight;
};

// 分页和过滤相关
const currentPage = ref(1);
const pageSize = ref(10);
const searchKeyword = ref('');
const sortField = ref('paymentDate');
const sortOrder = ref('desc');
const filters = ref({
  startDate: '',
  endDate: '',
  paymentMethod: 'all'
});

// 处理搜索
const handleSearch = () => {
  currentPage.value = 1;
  loadDuesPayments();
};

// 处理筛选条件变化
const handleFilterChange = () => {
  currentPage.value = 1;
  loadDuesPayments();
};

// 重置过滤器
const resetFilters = () => {
  searchKeyword.value = '';
  filters.value = {
    startDate: '',
    endDate: '',
    paymentMethod: 'all'
  };
  currentPage.value = 1;
  loadDuesPayments();
};

// 排序
const sortBy = (field) => {
  if (sortField.value === field) {
    sortOrder.value = sortOrder.value === 'asc' ? 'desc' : 'asc';
  } else {
    sortField.value = field;
    sortOrder.value = 'asc';
  }
  loadDuesPayments();
};

// 模态框状态
const showDetailModal = ref(false);
const showHistoryModal = ref(false);
const showAddPaymentModal = ref(false);
const showEditModal = ref(false);
const showDeleteModal = ref(false);
const showReminderModal = ref(false);
const selectedPayment = ref(null);
const selectedMember = ref(null);
const paymentHistory = ref([]);
const paymentForm = ref({
  memberId: '',
  paymentDate: '',
  startPeriod: '',
  endPeriod: '',
  amount: 0,
  paymentMethod: '现金',
  collector: '',
  receiptNo: '',
  remarks: ''
});
const reminderForm = ref({
  method: 'sms',
  message: ''
});

// 根据党员状态获取不同列表
// 后端已经处理了搜索、过滤和排序，前端直接使用返回的数据
// allPayments 不再需要，因为分页、搜索、过滤都由后端处理

// 分页显示的缴费记录（后端已分页，直接使用）
const displayedPayments = computed(() => {
  return duesPayments.value; // 后端已分页，直接使用返回的数据
});

// 总页数和总条目数（使用后端返回的total）
const totalPages = computed(() => {
  return Math.ceil(total.value / pageSize.value);
});

const totalItems = computed(() => {
  return total.value;
});

// 获取党员缴费状态文本
const getDuesStatusText = (member) => {
  if (member.duesStatus === 'paid') {
    return '已缴费';
  } else if (member.duesStatus === 'unpaid') {
    return '待缴费';
  } else if (member.duesStatus === 'overdue') {
    return '已逾期';
  }
  return '未知状态';
};

// 获取党员缴费状态样式类
const getDuesStatusClass = (member) => {
  if (member.duesStatus === 'paid') {
    return 'status-paid';
  } else if (member.duesStatus === 'unpaid') {
    return 'status-unpaid';
  } else if (member.duesStatus === 'overdue') {
    return 'status-overdue';
  }
  return '';
};

// 身份证号脱敏
const maskIdCard = (idCard) => {
  if (!idCard) return '';
  return idCard.replace(/^(.{6})(.*)(.{4})$/, '$1********$3');
};

// 查看缴费详情
const viewPaymentDetail = (payment) => {
  selectedPayment.value = payment;
  showDetailModal.value = true;
};

// 按年份分组的缴费历史
const groupedHistory = computed(() => {
  const grouped = {};
  
  paymentHistory.value.forEach(payment => {
    const year = payment.paymentDate.split('-')[0];
    if (!grouped[year]) {
      grouped[year] = {
        year: year,
        payments: []
      };
    }
    grouped[year].payments.push(payment);
  });
  
  // 转换为数组并按年份降序排序
  return Object.values(grouped).sort((a, b) => b.year - a.year);
});

// 编辑缴费记录
const editPayment = (payment) => {
  selectedPayment.value = payment;
  paymentForm.value = {
    memberId: payment.memberId,
    paymentDate: payment.paymentDate,
    startPeriod: payment.startPeriod,
    endPeriod: payment.endPeriod,
    amount: payment.amount,
    paymentMethod: payment.paymentMethod,
    collector: payment.collector,
    receiptNo: payment.receiptNo,
    remarks: payment.remarks
  };
  
  showDetailModal.value = false;
  showHistoryModal.value = false;
  showEditModal.value = true;
};

// 确认删除缴费记录
const confirmDeletePayment = (payment) => {
  selectedPayment.value = payment;
  showDeleteModal.value = true;
};

// 删除缴费记录
const deletePayment = async () => {
  if (!selectedPayment.value) return;
  
  try {
    const response = await partyDuesPaymentAPI.deleteDuesPayment(selectedPayment.value.id);
    if (response && response.code === 200) {
      alert('删除成功');
      showDeleteModal.value = false;
      await loadDuesPayments();
      await updateMemberDuesStatus(selectedPayment.value.memberId);
      await loadStatistics();
    } else {
      alert('删除失败: ' + (response.message || '未知错误'));
    }
  } catch (error) {
    console.error('删除缴费记录失败:', error);
    alert('删除失败');
  }
};

// 记录缴费
const recordPayment = (member) => {
  selectedMember.value = member;
  
  // 获取当前日期
  const now = new Date();
  const currentDate = formatDate(now);
  
  // 获取当前月份和下两个月作为默认缴费期间
  const currentMonth = `${now.getFullYear()}-${String(now.getMonth() + 1).padStart(2, '0')}`;
  const endMonth = new Date(now);
  endMonth.setMonth(now.getMonth() + 2);
  const endMonthStr = `${endMonth.getFullYear()}-${String(endMonth.getMonth() + 1).padStart(2, '0')}`;
  
  // 计算默认缴费金额（3个月）
  const amount = member ? member.duesAmount * 3 : 0;
  
  // 初始化表单
  paymentForm.value = {
    memberId: member ? member.id : '',
    paymentDate: currentDate,
    startPeriod: currentMonth,
    endPeriod: endMonthStr,
    amount: amount,
    paymentMethod: member ? member.paymentMethod || '现金' : '现金',
    collector: '张志强', // 默认收款人
    receiptNo: `DS${now.getFullYear()}${String(now.getMonth() + 1).padStart(2, '0')}${String(now.getDate()).padStart(2, '0')}${String(Math.floor(Math.random() * 1000)).padStart(4, '0')}`,
    remarks: ''
  };
  
  showHistoryModal.value = false;
  showAddPaymentModal.value = true;
};

// 关闭编辑模态框
const closeEditModal = () => {
  showAddPaymentModal.value = false;
  showEditModal.value = false;
};

// 更新党员信息
const updateMemberInfo = () => {
  if (paymentForm.value.memberId) {
    const member = allMembers.value.find(m => m.id === paymentForm.value.memberId);
    if (member) {
      // 计算默认缴费金额（3个月）
      paymentForm.value.amount = member.duesAmount * 3;
    }
  }
};

// 保存缴费记录
const savePayment = async () => {
  const member = allMembers.value.find(m => m.id === paymentForm.value.memberId);
  if (!member) {
    alert('请选择党员');
    return;
  }
  
  // 计算缴费期间文本
  const startDate = new Date(paymentForm.value.startPeriod + '-01');
  const endMonth = new Date(paymentForm.value.endPeriod + '-01');
  const endDate = new Date(endMonth.getFullYear(), endMonth.getMonth() + 1, 0); // 月末
  const periodText = `${formatDate(startDate)} 至 ${formatDate(endDate)}`;
  
  const paymentData = {
    memberId: member.id,
    memberName: member.name,
    memberType: member.joinType || '正式党员',
    idCard: member.idCard,
    branch: member.branch,
    paymentDate: paymentForm.value.paymentDate,
    amount: parseFloat(paymentForm.value.amount),
    paymentMethod: paymentForm.value.paymentMethod,
    period: periodText,
    startPeriod: paymentForm.value.startPeriod,
    endPeriod: paymentForm.value.endPeriod,
    collector: paymentForm.value.collector,
    receiptNo: paymentForm.value.receiptNo,
    remarks: paymentForm.value.remarks || ''
  };
  
  try {
    let response;
    if (showEditModal.value) {
      // 更新现有记录
      response = await partyDuesPaymentAPI.updateDuesPayment(selectedPayment.value.id, paymentData);
    } else {
      // 添加新记录
      response = await partyDuesPaymentAPI.createDuesPayment(paymentData);
    }
    
    if (response && response.code === 200) {
      alert(showEditModal.value ? '更新成功' : '保存成功');
      closeEditModal();
      await loadAllDuesPayments(); // 重新加载所有记录用于状态更新
      await updateAllMembersDuesStatus(); // 更新所有党员状态
      await loadStatistics(); // 先更新统计（需要用到最新的状态）
      await loadDuesPayments(); // 重新加载当前页用于表格展示
    } else {
      alert((showEditModal.value ? '更新' : '保存') + '失败: ' + (response.message || '未知错误'));
    }
  } catch (error) {
    console.error('保存缴费记录失败:', error);
    alert((showEditModal.value ? '更新' : '保存') + '失败');
  }
};

// updateMemberDuesStatus函数已在上面定义，移除这个重复定义

// 发送提醒消息
const sendReminderMessage = () => {
  // 实际应用中这里会调用发送短信或推送的API
  alert(`已向${selectedMember.value.name}发送${reminderForm.value.method === 'sms' ? '短信' : (reminderForm.value.method === 'call' ? '电话' : 'APP推送')}提醒`);
  showReminderModal.value = false;
};

// 打印收据（保留，用于单个缴费记录）
const printReceipt = (payment) => {
  console.log('打印收据', payment);
  alert(`正在打印收据：${payment.receiptNo}`);
};

// 监听分页变化
watch(currentPage, () => {
  loadDuesPayments();
});

onMounted(async () => {
  // 加载数据 - 注意顺序很重要
  await loadAllDuesPayments(); // 先加载所有缴费记录用于状态计算
  await loadMembers(); // 再加载党员列表，此时会调用 updateAllMembersDuesStatus 更新状态
  await loadStatistics(); // 在状态更新后再统计
  await loadDuesPayments(); // 加载当前页的缴费记录用于表格展示
  await loadMonthlyTrend();
  
  console.log('党费管理页面加载完成');
});
</script>

<style scoped>
/* 页面样式 */
.party-dues-page {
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

.stats-trend, .stats-detail {
  font-size: 14px;
  font-weight: 500;
}

.stats-trend.up {
  color: #2ecc71;
}

.stats-trend.down {
  color: #e74c3c;
}

.stats-detail {
  color: #3498db;
}

/* 党费收缴趋势图 */
.dues-trend-chart {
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

.chart-container {
  position: relative;
}

.chart-legend {
  display: flex;
  justify-content: flex-end;
  gap: 20px;
  margin-bottom: 10px;
}

.legend-item {
  display: flex;
  align-items: center;
  gap: 5px;
}

.legend-color {
  width: 12px;
  height: 12px;
  border-radius: 2px;
}

.legend-label {
  font-size: 12px;
  color: #666;
}

.chart-grid {
  display: flex;
  height: 250px;
}

.chart-y-axis {
  display: flex;
  flex-direction: column;
  justify-content: space-between;
  width: 60px;
  padding-right: 10px;
  border-right: 1px solid #eee;
}

.y-axis-label {
  font-size: 12px;
  color: #999;
  text-align: right;
  height: 20px;
  line-height: 20px;
}

.chart-content {
  flex: 1;
  display: flex;
  justify-content: space-between;
  align-items: flex-end;
  padding-top: 20px;
  position: relative;
}

.chart-content::before {
  content: '';
  position: absolute;
  left: 0;
  right: 0;
  bottom: 30px;
  height: 1px;
  background-color: #eee;
}

.chart-column {
  flex: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  height: 100%;
}

.column-bars {
  display: flex;
  align-items: flex-end;
  height: 200px;
  width: 100%;
  position: relative;
}

.amount-bar, .count-bar {
  position: absolute;
  bottom: 0;
  border-radius: 4px 4px 0 0;
}

.amount-bar {
  width: 16px;
  left: calc(50% - 16px);
  z-index: 1;
}

.count-bar {
  width: 16px;
  right: calc(50% - 16px);
  z-index: 2;
}

.column-label {
  font-size: 12px;
  color: #666;
  margin-top: 10px;
}

.column-values {
  display: flex;
  flex-direction: column;
  align-items: center;
  font-size: 10px;
  color: #999;
  margin-top: 5px;
}

/* 党费管理标签切换 */
.dues-tabs {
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

.search-container {
  display: flex;
  align-items: center;
}

.search-input {
  padding: 8px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  width: 200px;
  font-size: 14px;
}

.search-btn {
  border: none;
  background: none;
  cursor: pointer;
  padding: 8px;
  color: #666;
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

/* 党费记录表格 */
.dues-table-container {
  background-color: white;
  border-radius: 8px;
  padding: 15px;
  margin-bottom: 20px;
  overflow-x: auto;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
}

.dues-table {
  width: 100%;
  border-collapse: collapse;
}

.dues-table th {
  background-color: #f8f9fa;
  padding: 12px 15px;
  text-align: left;
  font-weight: 500;
  color: #333;
  border-bottom: 1px solid #eee;
}

.dues-table th.sortable {
  cursor: pointer;
  position: relative;
}

.dues-table th.sortable:hover {
  background-color: #eef1f6;
}

.sort-icon {
  margin-left: 5px;
  font-size: 12px;
}

.dues-table td {
  padding: 12px 15px;
  border-bottom: 1px solid #eee;
}

.dues-table tr:last-child td {
  border-bottom: none;
}

.dues-table tr:hover {
  background-color: #f9f9f9;
}

.actions {
  display: flex;
  gap: 5px;
}

.action-btn {
  background: none;
  border: none;
  cursor: pointer;
  padding: 5px;
  font-size: 16px;
}

.view-btn {
  color: #3498db;
}

.edit-btn {
  color: #f39c12;
}

.delete-btn {
  color: #e74c3c;
}

.no-data {
  text-align: center;
  padding: 20px;
  color: #999;
}

/* 党员缴费状态列表 */
.member-dues-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 20px;
  margin-bottom: 20px;
}

.member-dues-card {
  background-color: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
}

.member-info {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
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

.member-details {
  flex: 1;
}

.member-name {
  font-size: 16px;
  font-weight: 600;
  margin-bottom: 5px;
}

.member-meta {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 5px;
}

.member-type {
  display: inline-block;
  padding: 2px 5px;
  border-radius: 4px;
  font-size: 12px;
}

.member-type.regular {
  background-color: #e74c3c;
  color: white;
}

.member-type.probationary {
  background-color: #f39c12;
  color: white;
}

.member-position {
  font-size: 12px;
  color: #666;
}

.member-id {
  font-size: 12px;
  color: #999;
}

.dues-status {
  position: absolute;
  top: 0;
  right: 0;
  padding: 3px 6px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
}

.dues-status.status-paid {
  background-color: #2ecc71;
  color: white;
}

.dues-status.status-unpaid {
  background-color: #f39c12;
  color: white;
}

.dues-status.status-overdue {
  background-color: #e74c3c;
  color: white;
}

.dues-info {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 10px;
  margin-bottom: 15px;
  background-color: #f9f9f9;
  border-radius: 8px;
  padding: 10px;
}

.dues-item {
  display: flex;
  flex-direction: column;
}

.dues-label {
  font-size: 12px;
  color: #666;
  margin-bottom: 3px;
}

.dues-value {
  font-size: 14px;
  font-weight: 500;
}

.dues-actions {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.history-btn {
  background-color: #3498db;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 6px 12px;
  font-size: 13px;
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 5px;
}

.pay-btn {
  background-color: #2ecc71;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 6px 12px;
  font-size: 13px;
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 5px;
}

.remind-btn {
  background-color: #f39c12;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 6px 12px;
  font-size: 13px;
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 5px;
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

.modal-content.detail-modal {
  max-width: 700px;
}

.modal-content.history-modal {
  max-width: 700px;
}

.modal-content.edit-modal {
  max-width: 800px;
}

.modal-content.delete-modal, .modal-content.reminder-modal {
  max-width: 500px;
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

/* 缴费详情样式 */
.detail-header {
  margin-bottom: 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.detail-title {
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

.detail-status {
  padding: 3px 6px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
}

.detail-status.paid {
  background-color: #2ecc71;
  color: white;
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
  flex-direction: column;
}

.info-label {
  font-size: 12px;
  color: #666;
  margin-bottom: 3px;
}

.info-value {
  font-size: 14px;
  font-weight: 500;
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

.detail-remarks {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
}

.print-receipt-btn {
  padding: 8px 16px;
  background-color: #3498db;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.wide-btn {
  min-width: 120px;
}

/* 缴费历史样式 */
.history-header {
  margin-bottom: 20px;
}

.dues-summary {
  display: flex;
  justify-content: space-between;
  background-color: #f9f9f9;
  border-radius: 8px;
  padding: 15px;
  margin-top: 15px;
}

.dues-summary-item {
  text-align: center;
}

.summary-label {
  font-size: 12px;
  color: #666;
  margin-bottom: 5px;
}

.summary-value {
  font-size: 16px;
  font-weight: 600;
}

.summary-value.status-paid {
  color: #2ecc71;
}

.summary-value.status-unpaid {
  color: #f39c12;
}

.summary-value.status-overdue {
  color: #e74c3c;
}

.history-timeline {
  margin-top: 20px;
}

.history-year {
  margin-bottom: 30px;
}

.year-label {
  font-size: 16px;
  font-weight: 600;
  margin-bottom: 15px;
  color: #333;
  position: relative;
  padding-left: 20px;
}

.year-label::before {
  content: '';
  position: absolute;
  left: 0;
  top: 50%;
  transform: translateY(-50%);
  width: 10px;
  height: 10px;
  border-radius: 50%;
  background-color: #e74c3c;
}

.year-payments {
  margin-left: 5px;
  border-left: 2px solid #eee;
  padding-left: 20px;
}

.history-item {
  margin-bottom: 20px;
  position: relative;
}

.history-date {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
}

.date-dot {
  width: 12px;
  height: 12px;
  border-radius: 50%;
  background-color: #3498db;
  margin-right: 10px;
  position: absolute;
  left: -26px;
  top: 5px;
}

.date-text {
  font-size: 14px;
  font-weight: 500;
  color: #333;
}

.history-card {
  background-color: #f9f9f9;
  border-radius: 8px;
  padding: 15px;
}

.history-header {
  display: flex;
  justify-content: space-between;
  margin-bottom: 10px;
}

.history-amount {
  font-size: 18px;
  font-weight: 600;
  color: #e74c3c;
}

.history-period {
  font-size: 14px;
  color: #666;
}

.history-details {
  margin-bottom: 15px;
}

.history-detail-item {
  display: flex;
  margin-bottom: 5px;
  font-size: 14px;
}

.detail-label {
  color: #666;
  margin-right: 5px;
}

.detail-value {
  font-weight: 500;
  color: #333;
}

.history-actions {
  display: flex;
  gap: 10px;
}

.action-btn.small {
  font-size: 12px;
  padding: 4px 8px;
}

/* 表单样式 */
.payment-form {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.form-section {
  margin-bottom: 10px;
}

.form-section h4 {
  font-size: 16px;
  margin-bottom: 15px;
  padding-bottom: 5px;
  border-bottom: 1px solid #eee;
}

.form-row {
  display: flex;
  gap: 15px;
  margin-bottom: 15px;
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

.form-static-value {
  padding: 8px 12px;
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.period-inputs {
  display: flex;
  align-items: center;
  gap: 10px;
}

.amount-input {
  position: relative;
}

.amount-input input {
  padding-right: 30px;
}

.currency {
  position: absolute;
  right: 10px;
  top: 50%;
  transform: translateY(-50%);
  color: #666;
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

.cancel-btn {
  padding: 8px 16px;
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.delete-confirm-btn {
  padding: 8px 16px;
  background-color: #e74c3c;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.delete-message {
  font-size: 16px;
  margin: 20px 0;
  line-height: 1.6;
}

.delete-name, .delete-date {
  font-weight: 600;
  color: #e74c3c;
}

/* 提醒模态框样式 */
.reminder-member-info {
  margin-bottom: 20px;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 8px;
}

.reminder-member-info .member-name {
  font-size: 16px;
  font-weight: 600;
  margin-bottom: 5px;
}

.reminder-member-info .member-phone {
  font-size: 14px;
  color: #666;
}

/* 响应式样式 */
@media (max-width: 1200px) {
  .stats-overview {
    grid-template-columns: repeat(2, 1fr);
    gap: 15px;
  }

  .member-dues-list {
    grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  }

  .detail-info-grid {
    grid-template-columns: 1fr;
  }

  .form-row {
    flex-direction: column;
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

  .dues-tabs {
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

  .member-dues-list {
    grid-template-columns: 1fr;
  }

  .dues-summary {
    flex-wrap: wrap;
    gap: 10px;
  }

  .dues-summary-item {
    width: 45%;
  }
}

/* 打印样式 */
@media print {
  .header-actions, .dues-tabs, .filter-container, .pagination {
    display: none;
  }

  .stats-overview {
    page-break-after: always;
  }

  .dues-table-container {
    box-shadow: none;
  }

  .dues-table th {
    background-color: #f8f9fa !important;
    color: #000 !important;
    /* -webkit-print-color-adjust: exact; */
  }

  .member-dues-card {
    break-inside: avoid;
    box-shadow: none;
    border: 1px solid #ddd;
  }

  .member-dues-list {
    display: block;
  }
}
</style>