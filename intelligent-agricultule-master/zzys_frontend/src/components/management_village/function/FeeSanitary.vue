<template>
  <div class="sanitary-fee-management">
    <div class="page-header">
      <h1 class="page-title">
        <i class="i-lucide-sparkles text-primary text-2xl mr-2"></i>
        卫生费缴费管理系统
      </h1>
    </div>

    <!-- 统计卡片 -->
    <div class="statistics-cards">
      <div class="stat-card">
        <div class="card-icon household-icon">
          <i class="i-lucide-users text-blue-600 text-xl"></i>
        </div>
        <div class="card-content">
          <div class="card-value">{{ statistics.totalHouseholds > 0 ? statistics.totalHouseholds : '-' }}</div>
          <div class="card-label">总户数</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="card-icon paid-icon">
          <i class="i-lucide-check-circle text-green-600 text-xl"></i>
        </div>
        <div class="card-content">
          <div class="card-value">{{ statistics.totalHouseholds > 0 ? statistics.paidHouseholds : '-' }}</div>
          <div class="card-label">已缴费户数</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="card-icon unpaid-icon">
          <i class="i-lucide-clock text-orange-600 text-xl"></i>
        </div>
        <div class="card-content">
          <div class="card-value">{{ statistics.totalHouseholds > 0 ? (statistics.totalHouseholds - statistics.paidHouseholds) : '-' }}</div>
          <div class="card-label">未缴费户数</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="card-icon rate-icon">
          <i class="i-lucide-percent text-purple-600 text-xl"></i>
        </div>
        <div class="card-content">
          <div class="card-value">{{ statistics.totalHouseholds > 0 ? `${paymentRate}%` : '-' }}</div>
          <div class="card-label">缴费率</div>
        </div>
      </div>
    </div>

    <!-- 缴费进度 -->
    <div class="payment-progress-section">
      <div class="section-header">
        <h2 class="section-title">缴费进度</h2>
        <div class="progress-percentage">{{ statistics.totalHouseholds > 0 ? `${paymentRate}%` : '-' }}</div>
      </div>
      <div class="progress-bar-container">
        <div class="progress-bar" :style="{ width: statistics.totalHouseholds > 0 ? (paymentRate + '%') : '0%' }"></div>
      </div>
      <div class="progress-stats">
        <div class="stat-item">
          <div class="stat-label">已缴费户数</div>
          <div class="stat-value">{{ statistics.totalHouseholds > 0 ? paidCount : '-' }}</div>
        </div>
        <div class="stat-item">
          <div class="stat-label">未缴费户数</div>
          <div class="stat-value">{{ statistics.totalHouseholds > 0 ? unpaidCount : '-' }}</div>
        </div>
        <div class="stat-item">
          <div class="stat-label">总户数</div>
          <div class="stat-value">{{ statistics.totalHouseholds > 0 ? statistics.totalHouseholds : '-' }}</div>
        </div>
        <div class="stat-item">
          <div class="stat-label">缴费率</div>
          <div class="stat-value">{{ statistics.totalHouseholds > 0 ? `${paymentRate}%` : '-' }}</div>
        </div>
      </div>
    </div>

    <!-- 操作按钮区域 -->
    <div class="action-buttons-section">
      <div class="action-buttons-container">
        <button
          @click="openGenerateBillsModal"
          class="action-button primary"
          style="display: inline-flex !important; align-items: center; padding: 0.5rem 1rem; border-radius: 4px; font-size: 0.875rem; font-weight: 500; cursor: pointer; border: none; background-color: #1976d2; color: white; min-width: 100px;"
        >
          <i class="i-lucide-file-plus mr-1"></i>征缴费用
        </button>
        <button
          @click="exportRecords"
          class="action-button info"
          style="display: inline-flex !important; align-items: center; padding: 0.5rem 1rem; border-radius: 4px; font-size: 0.875rem; font-weight: 500; cursor: pointer; border: none; background-color: #17a2b8; color: white; min-width: 100px;"
        >
          <i class="i-lucide-download mr-1"></i>导出
        </button>
      </div>
    </div>

    <!-- 搜索筛选区域 -->
    <div class="search-filter-section">
      <div class="search-filter-container">
        <div class="search-filter-row">
          <div class="search-item">
            <input
              v-model="searchQuery"
              placeholder="搜索户主姓名或户号"
              class="search-input"
            />
            <i class="i-lucide-search search-icon"></i>
          </div>
          <div class="filter-item">
            <select
              v-model="searchParams.year"
              class="filter-select"
            >
              <option v-for="year in availableYears" :key="year" :value="year">{{ year }}年</option>
            </select>
          </div>
          <div class="filter-item">
            <select
              v-model="paymentFilter"
              class="filter-select"
            >
              <option value="all">全部</option>
              <option value="paid">已缴费</option>
              <option value="unpaid">未缴费</option>
            </select>
          </div>
          <div class="search-buttons">
            <button
              @click="searchRecords"
              class="action-button primary"
            >
              <i class="i-lucide-search mr-1"></i>查询
            </button>
            <button
              @click="resetSearch"
              class="action-button default ml-2"
            >
              <i class="i-lucide-refresh-cw mr-1"></i>重置
            </button>
          </div>
        </div>
      </div>
    </div>

    <!-- 数据表格 -->
    <div class="sanitary-fee-table">
      <table>
        <thead>
          <tr>
            <th>序号</th>
            <th>户主姓名</th>
            <th>地址</th>
            <th>联系电话</th>
            <th>缴费年度</th>
            <th>缴费状态</th>
            <th>缴费日期</th>
            <th>备注</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="(bill, index) in paginatedHouseholds" :key="`bill-${bill.id}-${bill.paymentStatus}-${bill.paymentDate || 'null'}`">
            <td>{{ (currentPage - 1) * pageSize + index + 1 }}</td>
            <td>{{ bill.familyName || '-' }}</td>
            <td>{{ bill.familyAddress || '-' }}</td>
            <td>{{ bill.familyPhone || '-' }}</td>
            <td>{{ bill.billYear }}年</td>
            <td>
              <span class="status-badge" :class="bill.paymentStatus === '已缴费' ? 'status-paid' : 'status-unpaid'">
                {{ bill.paymentStatus || '未缴费' }}
              </span>
            </td>
            <td>{{ bill.paymentDate || '-' }}</td>
            <td>{{ bill.remarks || '-' }}</td>
            <td>
              <div class="table-actions">
                <button 
                  v-if="bill.paymentStatus !== '已缴费'" 
                  class="table-action-btn record-btn" 
                  @click="editPaymentStatus(bill)"
                  style="background-color: #e8f5e9 !important; border: 1px solid #4caf50 !important; color: #4caf50 !important; font-size: 0.875rem !important; font-weight: 500 !important; cursor: pointer !important; padding: 0.375rem 0.75rem !important; border-radius: 4px !important; display: inline-flex !important; align-items: center !important;"
                >
                  <i class="i-lucide-edit mr-1"></i>编辑
                </button>
                <button 
                  v-if="bill.paymentStatus === '已缴费'" 
                  class="table-action-btn" 
                  @click="editPaymentStatus(bill)"
                  style="background-color: #f5f7fa !important; border: 1px solid #e0e0e0 !important; color: #333333 !important; font-size: 0.875rem !important; font-weight: 500 !important; cursor: pointer !important; padding: 0.375rem 0.75rem !important; border-radius: 4px !important; display: inline-flex !important; align-items: center !important;"
                >
                  <i class="i-lucide-edit mr-1"></i>编辑
                </button>
              </div>
            </td>
          </tr>
          <tr v-if="paginatedHouseholds.length === 0 && !loading">
            <td colspan="9" class="empty-data">
              <div class="empty-content">
                <i class="i-lucide-file-x text-4xl text-gray-300"></i>
                <p>暂无数据</p>
                <p class="text-sm text-gray-400 mt-2">请调整筛选条件或生成缴费账单</p>
              </div>
            </td>
          </tr>
          <tr v-if="loading">
            <td colspan="9" class="empty-data">
              <div class="empty-content">
                <i class="i-lucide-loader-2 text-4xl text-gray-300 animate-spin"></i>
                <p>加载中...</p>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- 分页 -->
    <div class="pagination">
      <button 
        class="page-btn prev" 
        :disabled="currentPage === 1"
        @click="currentPage--"
      >
        上一页
      </button>
      <div class="page-numbers">
        <button 
          v-for="page in displayedPages" 
          :key="page" 
          class="page-number" 
          :class="{ active: page === currentPage }"
          @click="currentPage = page"
        >
          {{ page }}
        </button>
      </div>
      <button 
        class="page-btn next" 
        :disabled="currentPage === totalPages"
        @click="currentPage++"
      >
        下一页
      </button>
      <span class="page-info">共 {{ totalHouseholds }} 条记录</span>
    </div>

    <!-- 编辑缴费状态弹窗 -->
    <div v-if="showEditPaymentModal" class="modal-overlay" @click="closeEditPaymentModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3 class="modal-title">编辑缴费状态</h3>
          <button class="modal-close" @click="closeEditPaymentModal">&times;</button>
        </div>
        <div class="modal-body">
          <!-- 信息展示区域 -->
          <div class="payment-info">
            <div class="info-item">
              <span class="info-label">
                <i class="i-lucide-user mr-1"></i>户主姓名
              </span>
              <span class="info-value">{{ selectedBill.familyName || '-' }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">
                <i class="i-lucide-map-pin mr-1"></i>地址
              </span>
              <span class="info-value">{{ selectedBill.familyAddress || '-' }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">
                <i class="i-lucide-calendar mr-1"></i>缴费年度
              </span>
              <span class="info-value">{{ selectedBill.billYear }}年</span>
            </div>
          </div>

          <!-- 表单区域 -->
          <div class="form-section">
            <div class="form-item">
              <label class="form-label">
                缴费状态 
                <span class="text-red-500">*</span>
              </label>
              <select
                v-model="editPaymentForm.paymentStatus"
                class="form-select"
                @change="handlePaymentStatusChange"
              >
                <option value="未缴费">未缴费</option>
                <option value="已缴费">已缴费</option>
              </select>
            </div>

            <div class="form-item" v-if="editPaymentForm.paymentStatus === '已缴费'">
              <label class="form-label">
                缴费日期 
                <span class="text-red-500">*</span>
              </label>
              <input
                v-model="editPaymentForm.paymentDate"
                type="date"
                class="form-input"
                :max="today"
              />
            </div>

            <div class="form-item">
              <label class="form-label">备注</label>
              <textarea
                v-model="editPaymentForm.remarks"
                placeholder="请输入备注信息"
                rows="3"
                class="form-textarea"
              ></textarea>
            </div>
          </div>
        </div>
        <div class="modal-footer">
          <button
            @click="closeEditPaymentModal"
            class="btn-cancel-modal"
          >
            取消
          </button>
          <button
            @click="submitPaymentStatusUpdate"
            class="btn-primary-modal"
          >
            保存
          </button>
        </div>
      </div>
    </div>

    <!-- 生成缴费账单弹窗 -->
    <div v-if="showGenerateBillsModal" class="modal-overlay" @click="closeGenerateBillsModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3 class="modal-title">批量生成缴费账单</h3>
          <button class="modal-close" @click="closeGenerateBillsModal">&times;</button>
        </div>
        <div class="modal-body">
          <div class="form-item">
            <label class="block text-sm font-medium text-gray-700 mb-1">选择年度 <span class="text-red-500">*</span></label>
            <select
              v-model="generateBillsForm.year"
              class="input-field"
            >
              <option v-for="year in availableYears" :key="year" :value="year">{{ year }}年</option>
            </select>
          </div>
          <div class="form-item mt-4">
            <p class="text-sm text-gray-600">
              将为所有活跃家庭生成 <strong>{{ generateBillsForm.year }}年</strong> 的缴费账单，初始状态为"未缴费"。
            </p>
          </div>
        </div>
        <div class="modal-footer">
          <button
            @click="closeGenerateBillsModal"
            class="btn-cancel"
            style="background-color: white !important; color: #333333 !important; border: 1px solid #e0e0e0 !important; padding: 0.5rem 1rem !important; border-radius: 4px !important; font-size: 0.875rem !important; font-weight: 500 !important; cursor: pointer !important; display: inline-flex !important; align-items: center !important; justify-content: center !important; min-width: 80px !important;"
          >
            取消
          </button>
          <button
            @click="confirmGenerateBills"
            class="btn-primary"
            style="background-color: #1976d2 !important; color: white !important; border: none !important; padding: 0.5rem 1rem !important; border-radius: 4px !important; font-size: 0.875rem !important; font-weight: 500 !important; cursor: pointer !important; display: inline-flex !important; align-items: center !important; justify-content: center !important; min-width: 80px !important;"
          >
            确认生成
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import sanitaryFeeBillAPI from '@/api/village-management/sanitaryFeeBill.js'
import { useUserStore } from '@/store/user'

export default {
  name: 'SanitaryFeeManagement',
  data() {
    return {
      // 当前日期
      today: new Date().toISOString().split('T')[0],
      
      // 搜索筛选相关
      searchParams: {
        year: new Date().getFullYear()
      },
      searchQuery: '',
      paymentFilter: 'all',
      
      // 表格数据
      householdData: [],
      currentPage: 1,
      pageSize: 10,
      total: 0,
      loading: false,
      
      // 年份选项
      availableYears: (() => {
        const currentYear = new Date().getFullYear();
        const years = [];
        // 生成当前年份及前后各5年
        for (let i = -5; i <= 5; i++) {
          years.push(currentYear + i);
        }
        return years.reverse(); // 从大到小排序
      })(),
      
      // 统计数据
      statistics: {
        paidHouseholds: 0,
        totalHouseholds: 0
      },
      paymentRate: 0,
      paidCount: 0,
      unpaidCount: 0,
      
      // 弹窗控制
      showEditPaymentModal: false,
      showGenerateBillsModal: false,
      
      // 选中的记录
      selectedBill: {},
      editPaymentForm: {
        id: null,
        paymentStatus: '未缴费',
        paymentDate: '',
        remarks: ''
      },
      generateBillsForm: {
        year: new Date().getFullYear()
      }
    }
  },
  computed: {
    // 分页后的缴费账单数据（直接从API获取，无需前端过滤）
    paginatedHouseholds() {
      return this.householdData || [];
    },
    
    // 总户数（从API返回的total获取）
    totalHouseholds() {
      return this.total || 0;
    },
    
    // 总页数
    totalPages() {
      return Math.max(1, Math.ceil(this.totalHouseholds / this.pageSize));
    },
    
    // 显示的页码
    displayedPages() {
      const pages = [];
      const maxPages = 5;
      
      if (this.totalPages <= maxPages) {
        for (let i = 1; i <= this.totalPages; i++) {
          pages.push(i);
        }
      } else {
        let startPage = Math.max(1, this.currentPage - 2);
        let endPage = Math.min(this.totalPages, startPage + maxPages - 1);
        
        if (endPage - startPage < maxPages - 1) {
          startPage = Math.max(1, endPage - maxPages + 1);
        }
        
        for (let i = startPage; i <= endPage; i++) {
          pages.push(i);
        }
      }
      
      return pages;
    }
  },
  watch: {
    // 监听页码变化，自动重新加载数据
    currentPage(newPage, oldPage) {
      if (newPage !== oldPage && oldPage !== undefined) {
        this.loadBills();
      }
    }
  },
  mounted() {
    // 加载数据
    this.loadBills();
  },
  methods: {
    // 加载缴费账单数据
    async loadBills() {
      try {
        this.loading = true;
        
        // 构建查询参数
        // 获取用户store
        const userStore = useUserStore();
        
        const params = {
          page: this.currentPage,
          pageSize: this.pageSize,
          billYear: this.searchParams.year,
          paymentStatus: this.paymentFilter !== 'all' ? (this.paymentFilter === 'paid' ? '已缴费' : '未缴费') : undefined,
          keyword: this.searchQuery || undefined,
          villageId: userStore.user?.villageId // 添加 villageId 参数
        };
        
        const response = await sanitaryFeeBillAPI.getSanitaryFeeBillList(params);
        
        if (response && response.code === 200 && response.data) {
          const dataList = response.data.list || response.data.records || [];
          
          // 处理字段名映射：后端返回下划线格式，前端使用驼峰格式
          const mappedData = dataList.map(bill => {
            let paymentDate = bill.payment_date || bill.paymentDate || null;
            if (paymentDate && typeof paymentDate === 'string') {
              paymentDate = paymentDate.split('T')[0];
            }
            
            const paymentStatus = bill.payment_status || bill.paymentStatus || '未缴费';
            
            return {
              id: bill.id,
              familyId: bill.family_id || bill.familyId,
              billYear: bill.bill_year || bill.billYear,
              paymentStatus: paymentStatus,
              paymentDate: paymentDate,
              remarks: bill.remarks || '',
              familyName: bill.familyName || bill.family_name,
              familyAddress: bill.familyAddress || bill.family_address,
              familyPhone: bill.familyPhone || bill.family_phone,
              village: bill.village,
              createTime: bill.create_time || bill.createTime,
              updateTime: bill.update_time || bill.updateTime
            };
          });
          
          this.householdData = mappedData;
          this.total = response.data.total || 0;
          
          await this.updateStatistics();
          
          this.$nextTick(() => {
            this.$forceUpdate();
          });
        }
      } catch (error) {
        console.error('加载缴费账单失败:', error);
        alert('加载数据失败');
      } finally {
        this.loading = false;
      }
    },
    
    // 更新统计数据
    async updateStatistics() {
      try {
        const billYear = this.searchParams.year;
        
        if (this.paymentFilter !== 'all' || this.searchQuery) {
          this.statistics.totalHouseholds = this.total || 0;
          if (this.paymentFilter === 'paid') {
            this.statistics.paidHouseholds = this.total || 0;
            this.paidCount = this.total || 0;
            this.unpaidCount = 0;
          } else if (this.paymentFilter === 'unpaid') {
            this.statistics.paidHouseholds = 0;
            this.paidCount = 0;
            this.unpaidCount = this.total || 0;
          } else {
            const paidBills = this.householdData.filter(bill => bill.paymentStatus === '已缴费');
            this.statistics.paidHouseholds = paidBills.length;
            this.paidCount = paidBills.length;
            this.unpaidCount = this.total - paidBills.length;
          }
        } else {
          const statsResponse = await sanitaryFeeBillAPI.getPaymentStatistics({
            billYear: billYear
          });
          if (statsResponse && statsResponse.code === 200 && statsResponse.data) {
            const stats = statsResponse.data;
            this.statistics.paidHouseholds = stats.paidHouseholds || 0;
            this.statistics.totalHouseholds = stats.totalHouseholds || 0;
            this.paidCount = stats.paidHouseholds || 0;
            this.unpaidCount = (stats.totalHouseholds || 0) - (stats.paidHouseholds || 0);
          } else {
            const paidBills = this.householdData.filter(bill => bill.paymentStatus === '已缴费');
            this.statistics.totalHouseholds = this.total || 0;
            this.statistics.paidHouseholds = paidBills.length;
            this.paidCount = paidBills.length;
            this.unpaidCount = this.statistics.totalHouseholds - paidBills.length;
          }
        }
        
        this.paymentRate = this.statistics.totalHouseholds > 0 
          ? Math.round((this.statistics.paidHouseholds / this.statistics.totalHouseholds) * 100) 
          : 0;
      } catch (error) {
        console.error('更新统计数据失败:', error);
        const paidBills = this.householdData.filter(bill => bill.paymentStatus === '已缴费');
        this.statistics.totalHouseholds = this.total || 0;
        this.statistics.paidHouseholds = paidBills.length;
        this.paidCount = paidBills.length;
        this.unpaidCount = this.statistics.totalHouseholds - paidBills.length;
        this.paymentRate = this.statistics.totalHouseholds > 0 
          ? Math.round((this.statistics.paidHouseholds / this.statistics.totalHouseholds) * 100) 
          : 0;
      }
    },
    
    // 查询记录
    async searchRecords() {
      this.currentPage = 1;
      await this.loadBills();
    },
    
    // 重置搜索
    async resetSearch() {
      this.searchQuery = '';
      this.paymentFilter = 'all';
      this.searchParams = {
        year: new Date().getFullYear()
      };
      this.currentPage = 1;
      await this.loadBills();
    },
    
    // 打开生成缴费账单弹窗
    openGenerateBillsModal() {
      this.generateBillsForm = {
        year: new Date().getFullYear()
      };
      this.showGenerateBillsModal = true;
    },
    
    // 关闭生成缴费账单弹窗
    closeGenerateBillsModal() {
      this.showGenerateBillsModal = false;
    },
    
    // 确认生成缴费账单
    async confirmGenerateBills() {
      if (!this.generateBillsForm.year) {
        alert('请选择年份');
        return;
      }
      
      try {
        const userStore = useUserStore();
        const response = await sanitaryFeeBillAPI.generateBills({
          billYear: this.generateBillsForm.year,
          villageId: userStore.user?.villageId // 添加 villageId 参数
        });
        
        if (response && response.code === 200) {
          alert(`批量生成${this.generateBillsForm.year}年缴费账单成功！`);
          this.closeGenerateBillsModal();
          this.searchParams.year = this.generateBillsForm.year;
          await this.loadBills();
        } else {
          alert('生成失败: ' + (response.message || '未知错误'));
        }
      } catch (error) {
        console.error('批量生成缴费账单失败:', error);
        alert('生成失败: ' + (error.message || '未知错误'));
      }
    },
    
    // 编辑缴费状态
    editPaymentStatus(bill) {
      this.selectedBill = { ...bill };
      
      const paymentStatus = bill.payment_status || bill.paymentStatus || '未缴费';
      let paymentDate = bill.payment_date || bill.paymentDate || '';
      if (paymentDate) {
        paymentDate = paymentDate.split('T')[0];
      } else if (paymentStatus === '已缴费') {
        paymentDate = this.today;
      }
      
      this.editPaymentForm = {
        id: bill.id,
        paymentStatus: paymentStatus,
        paymentDate: paymentDate,
        remarks: bill.remarks || ''
      };
      
      this.showEditPaymentModal = true;
    },
    
    // 处理缴费状态变化
    handlePaymentStatusChange() {
      if (this.editPaymentForm.paymentStatus === '已缴费' && !this.editPaymentForm.paymentDate) {
        this.editPaymentForm.paymentDate = this.today;
      } else if (this.editPaymentForm.paymentStatus === '未缴费') {
        this.editPaymentForm.paymentDate = '';
      }
    },
    
    // 关闭编辑缴费状态弹窗
    closeEditPaymentModal() {
      this.showEditPaymentModal = false;
      this.selectedBill = {};
      this.editPaymentForm = {
        id: null,
        paymentStatus: '未缴费',
        paymentDate: '',
        remarks: ''
      };
    },
    
    // 提交缴费状态更新
    async submitPaymentStatusUpdate() {
      if (this.editPaymentForm.paymentStatus === '已缴费' && !this.editPaymentForm.paymentDate) {
        alert('请选择缴费日期');
        return;
      }
      
      try {
        this.loading = true;
        const response = await sanitaryFeeBillAPI.updatePaymentStatus(this.editPaymentForm.id, {
          paymentStatus: this.editPaymentForm.paymentStatus,
          paymentDate: this.editPaymentForm.paymentStatus === '已缴费' ? this.editPaymentForm.paymentDate : null,
          remarks: this.editPaymentForm.remarks
        });
        
        if (response && response.code === 200) {
          alert('更新成功');
          this.closeEditPaymentModal();
          await this.loadBills();
          this.$forceUpdate();
        } else {
          alert('更新失败: ' + (response.message || '未知错误'));
        }
      } catch (error) {
        console.error('更新缴费状态失败:', error);
        alert('更新失败: ' + (error.message || '未知错误'));
      } finally {
        this.loading = false;
      }
    },
    
    // 导出记录（根据当前筛选条件导出）
    async exportRecords() {
      try {
        // 获取所有符合当前筛选条件的数据（不分页）
        const params = {
          page: 1,
          pageSize: 10000, // 设置一个很大的值来获取所有数据
          billYear: this.searchParams.year,
          paymentStatus: this.paymentFilter !== 'all' ? (this.paymentFilter === 'paid' ? '已缴费' : '未缴费') : undefined,
          keyword: this.searchQuery || undefined
        };
        
        const response = await sanitaryFeeBillAPI.getSanitaryFeeBillList(params);
        const exportData = response && response.data ? (response.data.list || response.data.records || []) : [];
        
        if (exportData.length === 0) {
          alert('当前筛选条件下没有可导出的数据');
          return;
        }
        
        // 处理数据映射
        const mappedData = exportData.map(bill => {
          let paymentDate = bill.payment_date || bill.paymentDate || null;
          if (paymentDate && typeof paymentDate === 'string') {
            paymentDate = paymentDate.split('T')[0];
          }
          
          return {
            id: bill.id,
            familyName: bill.familyName || bill.family_name || '-',
            familyAddress: bill.familyAddress || bill.family_address || '-',
            familyPhone: bill.familyPhone || bill.family_phone || '-',
            billYear: bill.bill_year || bill.billYear || '-',
            paymentStatus: bill.payment_status || bill.paymentStatus || '未缴费',
            paymentDate: paymentDate || '-',
            remarks: bill.remarks || ''
          };
        });
        
        this.downloadExcel(mappedData, '卫生费缴费记录');
      } catch (error) {
        console.error('导出数据失败:', error);
        alert('导出失败: ' + (error.message || '未知错误'));
      }
    },
    
    // 下载Excel文件（使用HTML格式，Excel可以打开）
    downloadExcel(data, type) {
      try {
        // 定义表头
        const headers = [
          '序号',
          '户主姓名',
          '家庭地址',
          '联系电话',
          '缴费年度',
          '缴费状态',
          '缴费日期',
          '备注'
        ];
        
        // 转换数据为Excel兼容的HTML格式
        let htmlContent = '<html xmlns:o="urn:schemas-microsoft-com:office:office" xmlns:x="urn:schemas-microsoft-com:office:excel" xmlns="http://www.w3.org/TR/REC-html40">';
        htmlContent += '<head><meta charset="UTF-8"><!--[if gte mso 9]><xml><x:ExcelWorkbook><x:ExcelWorksheets><x:ExcelWorksheet><x:Name>Sheet1</x:Name><x:WorksheetOptions><x:DisplayGridlines/></x:WorksheetOptions></x:ExcelWorksheet></x:ExcelWorksheets></x:ExcelWorkbook></xml><![endif]--></head>';
        htmlContent += '<body><table border="1">';
        
        // 添加表头
        htmlContent += '<tr style="background-color: #4472C4; color: white; font-weight: bold;">';
        headers.forEach(header => {
          htmlContent += `<th style="padding: 8px; text-align: center;">${header}</th>`;
        });
        htmlContent += '</tr>';
        
        // 添加数据行
        data.forEach((bill, index) => {
          htmlContent += '<tr>';
          htmlContent += `<td style="text-align: center;">${index + 1}</td>`;
          htmlContent += `<td style="text-align: left; padding: 4px;">${this.escapeHtml(bill.familyName)}</td>`;
          htmlContent += `<td style="text-align: left; padding: 4px;">${this.escapeHtml(bill.familyAddress)}</td>`;
          htmlContent += `<td style="text-align: left; padding: 4px;">${this.escapeHtml(bill.familyPhone)}</td>`;
          htmlContent += `<td style="text-align: center;">${bill.billYear}</td>`;
          htmlContent += `<td style="text-align: center;">${this.escapeHtml(bill.paymentStatus)}</td>`;
          htmlContent += `<td style="text-align: center;">${bill.paymentDate}</td>`;
          htmlContent += `<td style="text-align: left; padding: 4px;">${this.escapeHtml(bill.remarks)}</td>`;
          htmlContent += '</tr>';
        });
        
        htmlContent += '</table></body></html>';
        
        // 创建Blob对象
        const blob = new Blob(['\ufeff' + htmlContent], { 
          type: 'application/vnd.ms-excel;charset=utf-8' 
        });
        
        // 创建下载链接
        const url = window.URL.createObjectURL(blob);
        const link = document.createElement('a');
        link.href = url;
        
        // 生成文件名
        const dateStr = new Date().toISOString().split('T')[0].replace(/-/g, '');
        const year = this.searchParams?.year || new Date().getFullYear();
        const yearStr = year ? `_${year}年` : '';
        link.download = `${type}${yearStr}_${dateStr}.xls`;
        
        document.body.appendChild(link);
        link.click();
        document.body.removeChild(link);
        window.URL.revokeObjectURL(url);
        
        alert(`成功导出 ${data.length} 条记录`);
      } catch (error) {
        console.error('导出Excel失败:', error);
        alert('导出失败: ' + (error.message || '未知错误'));
      }
    },
    
    // HTML转义函数
    escapeHtml(text) {
      if (!text) return '';
      const div = document.createElement('div');
      div.textContent = text;
      return div.innerHTML;
    }
  }
}
</script>

<style scoped>
/* 全局样式 */
.sanitary-fee-management {
  font-family: 'Segoe UI', 'PingFang SC', 'Microsoft YaHei', sans-serif;
  color: #333;
  background-color: #f5f7fb;
  min-height: 100vh;
  padding: 1.5rem;
}

/* 页面标题 */
.page-header {
  margin-bottom: 1.5rem;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.page-title {
  font-size: 1.5rem;
  font-weight: 600;
  color: #1976d2;
  margin: 0;
  display: flex;
  align-items: center;
}

.header-actions {
  display: flex;
  align-items: center;
  gap: 1rem;
}

.year-selector {
  display: flex;
  align-items: center;
  gap: 0.5rem;
}

.year-label {
  font-size: 0.875rem;
  color: #666;
}

.year-select {
  padding: 0.25rem 0.5rem;
  border: 1px solid #e0e0e0;
  border-radius: 4px;
  font-size: 0.875rem;
  background-color: white;
}

.refresh-btn {
  background-color: #e3f2fd;
  color: #1976d2;
  border: none;
  padding: 0.375rem 0.75rem;
  border-radius: 4px;
  font-size: 0.875rem;
  cursor: pointer;
  display: flex;
  align-items: center;
}

/* 统计卡片 */
.statistics-cards {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(240px, 1fr));
  gap: 1rem;
  margin-bottom: 1.5rem;
}

.stat-card {
  background-color: white;
  border-radius: 8px;
  padding: 1.25rem;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  display: flex;
  align-items: center;
}

.card-icon {
  width: 48px;
  height: 48px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 1rem;
}

.paid-icon {
  background-color: #e8f5e9;
}

.household-icon {
  background-color: #e3f2fd;
}

.unpaid-icon {
  background-color: #fff3e0;
}

.rate-icon {
  background-color: #f3e5f5;
}

.card-content {
  flex: 1;
}

.card-value {
  font-size: 1.5rem;
  font-weight: 600;
  color: #333;
  line-height: 1.2;
}

.card-label {
  font-size: 0.875rem;
  color: #666;
  margin-top: 0.25rem;
}

/* 缴费进度部分 */
.payment-progress-section {
  background-color: white;
  border-radius: 8px;
  padding: 1.25rem;
  margin-bottom: 1.5rem;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 1rem;
}

.section-title {
  font-size: 1.125rem;
  font-weight: 600;
  color: #333;
  margin: 0;
}

.progress-percentage {
  font-size: 1.125rem;
  font-weight: 600;
  color: #1976d2;
}

.progress-bar-container {
  height: 8px;
  background-color: #e0e0e0;
  border-radius: 4px;
  overflow: hidden;
  margin-bottom: 1rem;
}

.progress-bar {
  height: 100%;
  background-color: #1976d2;
  border-radius: 4px;
  transition: width 0.5s ease;
}

.progress-stats {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(150px, 1fr));
  gap: 1rem;
}

.stat-item {
  text-align: center;
}

.stat-label {
  font-size: 0.875rem;
  color: #666;
  margin-bottom: 0.25rem;
}

.stat-value {
  font-size: 1.125rem;
  font-weight: 500;
  color: #333;
}

/* 操作按钮区域 */
.action-buttons-section {
  background-color: white;
  border-radius: 8px;
  padding: 1.25rem;
  margin-bottom: 1.5rem;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
}

.action-buttons-container {
  display: flex;
  flex-wrap: wrap;
  gap: 0.75rem;
  align-items: center;
}

.action-button {
  display: inline-flex;
  align-items: center;
  padding: 0.5rem 1rem;
  border-radius: 4px;
  font-size: 0.875rem;
  font-weight: 500;
  cursor: pointer;
  border: none;
  transition: all 0.2s ease;
}

.action-button.primary {
  background-color: #1976d2;
  color: white;
}

.action-button.primary:hover {
  background-color: #1565c0;
}

.action-button.success {
  background-color: #4caf50;
  color: white;
}

.action-button.success:hover {
  background-color: #388e3c;
}

.action-button.info {
  background-color: #2196f3;
  color: white;
}

.action-button.info:hover {
  background-color: #1976d2;
}

.action-button.default {
  background-color: #f5f5f5;
  color: #333;
}

.action-button.default:hover {
  background-color: #e0e0e0;
}

.dropdown-menu {
  position: absolute;
  top: 100%;
  left: 0;
  z-index: 100;
  width: 180px;
  background-color: white;
  border-radius: 4px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  margin-top: 0.5rem;
}

.dropdown-item {
  display: flex;
  align-items: center;
  padding: 0.5rem 1rem;
  font-size: 0.875rem;
  color: #333;
  text-decoration: none;
  transition: all 0.2s ease;
}

.dropdown-item:hover {
  background-color: #f5f5f5;
}

/* 搜索筛选区域 */
.search-filter-section {
  background-color: white;
  border-radius: 8px;
  padding: 1.25rem;
  margin-bottom: 1.5rem;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
}

.search-filter-container {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.search-filter-row {
  display: flex;
  flex-wrap: wrap;
  gap: 1rem;
  align-items: center;
}

.search-item {
  position: relative;
  flex: 1;
  min-width: 200px;
}

.filter-item {
  position: relative;
  flex: 1;
  min-width: 150px;
}

.search-buttons {
  display: flex;
  align-items: center;
  margin-left: auto;
}

.search-input, .filter-select, .sort-select {
  width: 100%;
  padding: 0.5rem 1rem;
  border: 1px solid #e0e0e0;
  border-radius: 4px;
  font-size: 0.875rem;
  transition: all 0.2s ease;
}

.search-input:focus, .filter-select:focus, .sort-select:focus {
  border-color: #1976d2;
  outline: none;
  box-shadow: 0 0 0 2px rgba(25, 118, 210, 0.1);
}

.search-icon {
  position: absolute;
  right: 0.75rem;
  top: 50%;
  transform: translateY(-50%);
  color: #9e9e9e;
  pointer-events: none;
}

/* 数据表格 */
.sanitary-fee-table {
  background-color: white;
  border-radius: 8px;
  overflow: hidden;
  margin-bottom: 1.5rem;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
}

.sanitary-fee-table table {
  width: 100%;
  border-collapse: collapse;
}

.sanitary-fee-table th {
  background-color: #f5f7fa;
  padding: 0.75rem 1rem;
  font-size: 0.75rem;
  font-weight: 600;
  color: #666;
  text-transform: uppercase;
  text-align: left;
  border-bottom: 1px solid #e0e0e0;
}

.sanitary-fee-table td {
  padding: 0.75rem 1rem;
  font-size: 0.875rem;
  color: #333;
  border-bottom: 1px solid #e0e0e0;
  vertical-align: middle;
}

.sanitary-fee-table tr:last-child td {
  border-bottom: none;
}

.sanitary-fee-table tr:nth-child(even) {
  background-color: #f9fafc;
}

.status-badge {
  display: inline-block;
  padding: 0.25rem 0.5rem;
  border-radius: 12px;
  font-size: 0.75rem;
  font-weight: 500;
}

.status-paid {
  background-color: #e8f5e9;
  color: #4caf50;
}

.status-unpaid {
  background-color: #ffebee;
  color: #f44336;
}

.status-pending {
  background-color: #fff8e1;
  color: #ffa000;
}

.status-village {
  background-color: #e3f2fd;
  color: #1976d2;
}

.status-town {
  background-color: #e8f5e9;
  color: #4caf50;
}

.status-rejected {
  background-color: #ffebee;
  color: #f44336;
}

.table-actions {
  display: flex;
  gap: 0.5rem;
}

.table-action-btn {
  background-color: #f5f7fa;
  border: 1px solid #e0e0e0;
  color: #333;
  font-size: 0.875rem;
  font-weight: 500;
  cursor: pointer;
  padding: 0.375rem 0.75rem;
  border-radius: 4px;
  display: flex;
  align-items: center;
  transition: all 0.2s ease;
  box-shadow: 0 1px 2px rgba(0, 0, 0, 0.05);
}

.table-action-btn:hover {
  background-color: white;
  border-color: #1976d2;
  color: #1976d2;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  transform: translateY(-1px);
}

.record-btn {
  background-color: #e8f5e9;
  border-color: #4caf50;
  color: #4caf50;
}

.record-btn:hover {
  background-color: #4caf50;
  color: white;
}

.edit-btn {
  background-color: #e3f2fd;
  border-color: #1976d2;
  color: #1976d2;
}

.edit-btn:hover {
  background-color: #1976d2;
  color: white;
}

.receipt-btn {
  background-color: #e3f2fd;
  border-color: #2196f3;
  color: #2196f3;
}

.receipt-btn:hover {
  background-color: #2196f3;
  color: white;
}

.empty-data {
  text-align: center;
  padding: 3rem 0;
}

.empty-content {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 1rem;
  color: #9e9e9e;
}

/* 分页 */
.pagination {
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 1.5rem;
}

.page-btn {
  background-color: white;
  border: 1px solid #e0e0e0;
  padding: 0.375rem 0.75rem;
  font-size: 0.875rem;
  color: #333;
  cursor: pointer;
  transition: all 0.2s ease;
}

.page-btn.prev {
  border-radius: 4px 0 0 4px;
}

.page-btn.next {
  border-radius: 0 4px 4px 0;
}

.page-btn:disabled {
  background-color: #f5f5f5;
  color: #9e9e9e;
  cursor: not-allowed;
}

.page-numbers {
  display: flex;
}

.page-number {
  background-color: white;
  border: 1px solid #e0e0e0;
  border-left: none;
  padding: 0.375rem 0.75rem;
  font-size: 0.875rem;
  color: #333;
  cursor: pointer;
  transition: all 0.2s ease;
}

.page-number.active {
  background-color: #1976d2;
  color: white;
  border-color: #1976d2;
}

.page-info {
  margin-left: 1rem;
  font-size: 0.875rem;
  color: #666;
}

/* 弹窗样式 */
.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
}

.modal-container {
  background-color: white;
  border-radius: 8px;
  width: 95%;
  max-width: 600px;
  max-height: 90vh;
  overflow-y: auto;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.15);
}

.detail-modal {
  max-width: 800px;
}

.modal-header {
  padding: 1.25rem 1.5rem;
  border-bottom: 1px solid #e5e7eb;
  display: flex;
  justify-content: space-between;
  align-items: center;
  position: sticky;
  top: 0;
  background: linear-gradient(to bottom, #ffffff 0%, #fafafa 100%);
  z-index: 10;
}

.modal-title {
  font-size: 1.25rem;
  font-weight: 600;
  color: #1f2937;
  margin: 0;
  display: flex;
  align-items: center;
  gap: 0.5rem;
}

.modal-title::before {
  content: '';
  width: 4px;
  height: 20px;
  background: linear-gradient(to bottom, #1976d2, #1565c0);
  border-radius: 2px;
}

.modal-close {
  background: #f3f4f6;
  border: none;
  font-size: 1.25rem;
  color: #6b7280;
  cursor: pointer;
  width: 32px;
  height: 32px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.2s ease;
}

.modal-close:hover {
  background: #e5e7eb;
  color: #374151;
  transform: rotate(90deg);
}

.modal-body {
  padding: 1.5rem;
  background-color: #ffffff;
}

.modal-footer {
  padding: 1.25rem 1.5rem;
  border-top: 1px solid #e5e7eb;
  display: flex;
  justify-content: flex-end;
  gap: 0.75rem;
  position: sticky;
  bottom: 0;
  background: linear-gradient(to top, #ffffff 0%, #fafafa 100%);
  z-index: 10;
}

.btn-primary {
  background-color: #1976d2;
  color: white;
  border: none;
  padding: 0.5rem 1rem;
  border-radius: 4px;
  font-size: 0.875rem;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease;
}

.btn-primary:hover {
  background-color: #1565c0;
}

.btn-success {
  background-color: #4caf50;
  color: white;
  border: none;
  padding: 0.5rem 1rem;
  border-radius: 4px;
  font-size: 0.875rem;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease;
}

.btn-success:hover {
  background-color: #388e3c;
}

.btn-danger {
  background-color: #f44336;
  color: white;
  border: none;
  padding: 0.5rem 1rem;
  border-radius: 4px;
  font-size: 0.875rem;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease;
}

.btn-danger:hover {
  background-color: #d32f2f;
}

.btn-disabled {
  background-color: #9e9e9e;
  cursor: not-allowed;
}

.btn-disabled:hover {
  background-color: #9e9e9e;
}

.btn-cancel {
  background-color: white;
  color: #333;
  border: 1px solid #e0e0e0;
  padding: 0.5rem 1rem;
  border-radius: 4px;
  font-size: 0.875rem;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease;
}

.btn-cancel:hover {
  background-color: #f5f5f5;
}

.btn-link {
  background: none;
  border: none;
  color: #1976d2;
  cursor: pointer;
  padding: 0;
  text-decoration: none;
}

.btn-link:hover {
  text-decoration: underline;
}

.btn-select {
  background-color: #1976d2;
  color: white;
  border: none;
  padding: 0.5rem 1rem;
  border-radius: 0 4px 4px 0;
  font-size: 0.875rem;
  cursor: pointer;
  transition: all 0.2s ease;
}

.btn-select:hover {
  background-color: #1565c0;
}

.input-field {
  width: 100%;
  padding: 0.5rem 0.75rem;
  border: 1px solid #e0e0e0;
  border-radius: 4px;
  font-size: 0.875rem;
  transition: all 0.2s ease;
}

.input-field:focus {
  border-color: #1976d2;
  outline: none;
  box-shadow: 0 0 0 2px rgba(25, 118, 210, 0.1);
}

.input-field:disabled {
  background-color: #f5f5f5;
  cursor: not-allowed;
}

.upload-area {
  border: 2px dashed #e0e0e0;
  border-radius: 8px;
  padding: 2rem;
  text-align: center;
  transition: all 0.2s ease;
}

.upload-active {
  border-color: #1976d2;
  background-color: #e3f2fd;
}

/* 缴费弹窗 */
.payment-info {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 1.25rem;
  margin-bottom: 1.75rem;
  padding: 1.25rem;
  background: linear-gradient(135deg, #f8f9fa 0%, #e9ecef 100%);
  border-radius: 8px;
  border: 1px solid #e0e7ff;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
}

.info-item {
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
}

.info-label {
  font-size: 0.75rem;
  color: #6b7280;
  font-weight: 500;
  text-transform: uppercase;
  letter-spacing: 0.5px;
  display: flex;
  align-items: center;
}

.info-label i {
  font-size: 0.875rem;
  color: #1976d2;
}

.info-value {
  font-size: 0.9375rem;
  font-weight: 600;
  color: #1f2937;
  word-break: break-all;
}

.info-value.highlight {
  color: #1976d2;
  font-size: 1.125rem;
}

.form-section {
  padding-top: 1rem;
  border-top: 1px solid #e5e7eb;
}

.form-item {
  margin-bottom: 1.25rem;
}

.form-item:last-child {
  margin-bottom: 0;
}

.form-label {
  display: block;
  font-size: 0.875rem;
  font-weight: 600;
  color: #374151;
  margin-bottom: 0.5rem;
}

.form-select,
.form-input,
.form-textarea {
  width: 100%;
  padding: 0.625rem 0.875rem;
  border: 1px solid #d1d5db;
  border-radius: 6px;
  font-size: 0.875rem;
  color: #1f2937;
  background-color: #ffffff;
  transition: all 0.2s ease;
}

.form-select:focus,
.form-input:focus,
.form-textarea:focus {
  outline: none;
  border-color: #1976d2;
  box-shadow: 0 0 0 3px rgba(25, 118, 210, 0.1);
}

.form-select:hover,
.form-input:hover,
.form-textarea:hover {
  border-color: #9ca3af;
}

.form-textarea {
  resize: vertical;
  min-height: 80px;
  font-family: inherit;
  line-height: 1.5;
}

.btn-cancel-modal {
  background-color: #ffffff;
  color: #374151;
  border: 1px solid #d1d5db;
  padding: 0.625rem 1.5rem;
  border-radius: 6px;
  font-size: 0.875rem;
  font-weight: 500;
  cursor: pointer;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  min-width: 90px;
  transition: all 0.2s ease;
}

.btn-cancel-modal:hover {
  background-color: #f9fafb;
  border-color: #9ca3af;
  color: #1f2937;
}

.btn-primary-modal {
  background-color: #1976d2;
  color: #ffffff;
  border: none;
  padding: 0.625rem 1.5rem;
  border-radius: 6px;
  font-size: 0.875rem;
  font-weight: 500;
  cursor: pointer;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  min-width: 90px;
  transition: all 0.2s ease;
}

.btn-primary-modal:hover {
  background-color: #1565c0;
  box-shadow: 0 2px 4px rgba(25, 118, 210, 0.2);
}

.payment-method {
  margin-bottom: 1.5rem;
}

.method-title, .date-title, .remark-title {
  font-size: 0.875rem;
  font-weight: 500;
  color: #333;
  margin-bottom: 0.75rem;
}

.method-options {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(120px, 1fr));
  gap: 0.75rem;
}

.method-option {
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  padding: 0.75rem;
  text-align: center;
  cursor: pointer;
  transition: all 0.2s ease;
}

.method-option:hover {
  border-color: #1976d2;
  background-color: #e3f2fd;
}

.method-option.active {
  border-color: #1976d2;
  background-color: #e3f2fd;
}

.method-icon {
  font-size: 1.25rem;
  margin-bottom: 0.5rem;
}

.method-name {
  font-size: 0.875rem;
  color: #333;
}

.payment-date, .payment-remark {
  margin-bottom: 1.5rem;
}

/* 详情弹窗 */
.detail-section {
  margin-bottom: 1.5rem;
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  overflow: hidden;
}

.detail-section-title {
  font-size: 1rem;
  font-weight: 500;
  color: #333;
  margin: 0;
  padding: 0.75rem 1rem;
  background-color: #f5f7fa;
  border-bottom: 1px solid #e0e0e0;
}

.detail-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 1rem;
  padding: 1rem;
}

.detail-item {
  display: flex;
  flex-direction: column;
}

.detail-item.full-width {
  grid-column: span 2;
}

.detail-label {
  font-size: 0.75rem;
  color: #666;
  margin-bottom: 0.25rem;
}

.detail-value {
  font-size: 0.875rem;
  font-weight: 500;
  color: #333;
}

.audit-logs {
  padding: 1rem;
}

.audit-log-item {
  border-left: 2px solid #e0e0e0;
  padding-left: 1rem;
  margin-bottom: 1rem;
  position: relative;
}

.audit-log-item:last-child {
  margin-bottom: 0;
}

.audit-log-item::before {
  content: '';
  position: absolute;
  left: -5px;
  top: 0;
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background-color: #e0e0e0;
}

.audit-log-header {
  display: flex;
  justify-content: space-between;
  margin-bottom: 0.5rem;
}

.audit-log-time {
  font-size: 0.75rem;
  color: #666;
}

.audit-log-status {
  font-size: 0.75rem;
  font-weight: 500;
}

.audit-log-content {
  font-size: 0.875rem;
}

.audit-log-auditor {
  font-weight: 500;
  margin-bottom: 0.25rem;
}

.audit-log-comments {
  color: #666;
}

/* 响应式调整 */
@media (max-width: 768px) {
  .statistics-cards {
    grid-template-columns: 1fr;
  }
  
  .progress-stats {
    grid-template-columns: 1fr 1fr;
  }
  
  .payment-info {
    grid-template-columns: 1fr;
  }
  
  .method-options {
    grid-template-columns: 1fr 1fr;
  }
  
  .modal-container {
    width: 95%;
    max-height: 85vh;
  }
  
  .search-filter-row {
    flex-direction: column;
    align-items: stretch;
  }
  
  .search-buttons {
    margin-left: 0;
    justify-content: flex-end;
  }
  
  .detail-grid {
    grid-template-columns: 1fr;
  }
  
  .detail-item.full-width {
    grid-column: span 1;
  }
}

@media (max-width: 480px) {
  .progress-stats {
    grid-template-columns: 1fr;
  }
  
  .action-buttons-container {
    flex-direction: column;
    align-items: stretch;
  }
}
</style>

