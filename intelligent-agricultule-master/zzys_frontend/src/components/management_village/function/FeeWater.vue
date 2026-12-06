<template>
  <div class="water-fee-management">
    <!-- 主体内容区域 -->
    <div class="main-content">

      <!-- 主内容区域 -->
      <div class="content-wrapper" :class="{ 'sidebar-expanded': !sidebarCollapsed }">
        <!-- 页面标题 -->
        <div class="page-header">
          <h1 class="page-title">
            <i class="i-lucide-droplets text-primary text-2xl mr-2"></i>
            水费缴纳管理系统
          </h1>
          <div class="header-actions">
            <button class="sidebar-toggle" @click="toggleSidebar">
              <i class="i-lucide-panel-left"></i>
            </button>
          </div>
        </div>

        <!-- 缴费概览卡片 -->
        <div class="overview-cards">
          <div class="overview-card">
            <div class="card-icon household-icon">
              <i class="i-lucide-users text-purple-600 text-xl"></i>
            </div>
            <div class="card-content">
              <div class="card-value">{{ monthlyStats.totalHouseholds > 0 ? `${monthlyStats.paidHouseholds}/${monthlyStats.totalHouseholds}` : '-' }}</div>
              <div class="card-label">缴费户数/总户数</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="card-icon paid-icon">
              <i class="i-lucide-check-circle text-green-600 text-xl"></i>
            </div>
            <div class="card-content">
              <div class="card-value">{{ monthlyStats.totalHouseholds > 0 ? paidCount : '-' }}</div>
              <div class="card-label">已缴费户数</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="card-icon unpaid-icon">
              <i class="i-lucide-x-circle text-red-600 text-xl"></i>
            </div>
            <div class="card-content">
              <div class="card-value">{{ monthlyStats.totalHouseholds > 0 ? unpaidCount : '-' }}</div>
              <div class="card-label">未缴费户数</div>
            </div>
          </div>
          <div class="overview-card">
            <div class="card-icon rate-icon">
              <i class="i-lucide-percent text-blue-600 text-xl"></i>
            </div>
            <div class="card-content">
              <div class="card-value">{{ monthlyStats.totalHouseholds > 0 ? `${paymentRate}%` : '-' }}</div>
              <div class="card-label">缴费率</div>
            </div>
          </div>
        </div>

        <!-- 缴费进度 -->
        <div class="payment-progress-section">
          <div class="section-header">
            <h2 class="section-title">缴费进度</h2>
            <div class="progress-percentage">{{ monthlyStats.totalHouseholds > 0 ? `${paymentRate}%` : '-' }}</div>
          </div>
          <div class="progress-bar-container">
            <div class="progress-bar" :style="{ width: monthlyStats.totalHouseholds > 0 ? (paymentRate + '%') : '0%' }"></div>
          </div>
          <div class="progress-stats">
            <div class="stat-item">
              <div class="stat-label">已缴费户数</div>
              <div class="stat-value">{{ monthlyStats.totalHouseholds > 0 ? paidCount : '-' }}</div>
            </div>
            <div class="stat-item">
              <div class="stat-label">未缴费户数</div>
              <div class="stat-value">{{ monthlyStats.totalHouseholds > 0 ? unpaidCount : '-' }}</div>
            </div>
            <div class="stat-item">
              <div class="stat-label">总户数</div>
              <div class="stat-value">{{ monthlyStats.totalHouseholds > 0 ? monthlyStats.totalHouseholds : '-' }}</div>
            </div>
            <div class="stat-item">
              <div class="stat-label">缴费率</div>
              <div class="stat-value">{{ monthlyStats.totalHouseholds > 0 ? `${paymentRate}%` : '-' }}</div>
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
                <div class="date-range-container">
                  <select
                    v-model="searchParams.monthYear"
                    class="filter-select date-part"
                  >
                    <option v-for="year in availableYears" :key="year" :value="year">{{ year }}年</option>
                  </select>
                  <select
                    v-model="searchParams.month"
                    class="filter-select date-part"
                  >
                    <option v-for="month in 12" :key="month" :value="month">{{ month }}月</option>
                  </select>
                </div>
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
                  style="display: inline-flex !important; align-items: center !important; padding: 0.5rem 1rem !important; border-radius: 4px !important; font-size: 0.875rem !important; font-weight: 500 !important; cursor: pointer !important; border: none !important; background-color: #1976d2 !important; color: white !important;"
                >
                  <i class="i-lucide-search mr-1"></i>查询
                </button>
                <button
                  @click="resetSearch"
                  class="action-button default ml-2"
                  style="display: inline-flex !important; align-items: center !important; padding: 0.5rem 1rem !important; border-radius: 4px !important; font-size: 0.875rem !important; font-weight: 500 !important; cursor: pointer !important; background-color: #f5f5f5 !important; color: #333333 !important; border: 1px solid #e0e0e0 !important;"
                >
                  <i class="i-lucide-refresh-cw mr-1"></i>重置
                </button>
              </div>
            </div>
          </div>
        </div>

        <!-- 数据表格 -->
        <div class="household-table">
          <table>
            <thead>
              <tr>
                <th>序号</th>
                <th>户主姓名</th>
                <th>地址</th>
                <th>联系电话</th>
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
              <tr v-if="paginatedHouseholds.length === 0">
                <td colspan="8" class="empty-data">
                  <div class="empty-content">
                    <i class="i-lucide-file-x text-4xl text-gray-300"></i>
                    <p>暂无数据</p>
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
      </div>
    </div>

    <!-- 新增/编辑弹窗 -->
    <div v-if="showModal" class="modal-overlay" @click="closeModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3 class="modal-title">{{ isEditing ? '编辑水费缴纳记录' : '新增水费缴纳记录' }}</h3>
          <button class="modal-close" @click="closeModal">&times;</button>
        </div>
        <div class="modal-body">
          <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div class="form-item">
              <label class="block text-sm font-medium text-gray-700 mb-1">户号 <span class="text-red-500">*</span></label>
              <div class="flex">
                <input
                  v-model="formData.householdId"
                  placeholder="请输入户号"
                  class="input-field rounded-r-none"
                  :disabled="isEditing"
                />
                <button
                  v-if="!isEditing"
                  @click="openHouseholdSelector"
                  class="btn-select"
                >
                  选择
                </button>
              </div>
            </div>
            <div class="form-item">
              <label class="block text-sm font-medium text-gray-700 mb-1">户主姓名</label>
              <input
                v-model="formData.householderName"
                placeholder="户主姓名"
                class="input-field"
                disabled
              />
            </div>
            <div class="form-item">
              <label class="block text-sm font-medium text-gray-700 mb-1">缴纳类型 <span class="text-red-500">*</span></label>
              <select
                v-model="formData.paymentType"
                class="input-field"
              >
                <option value="monthly">月度缴纳</option>
                <option value="yearly">年度缴纳</option>
              </select>
            </div>
            <div class="form-item" v-if="formData.paymentType === 'yearly'">
              <label class="block text-sm font-medium text-gray-700 mb-1">缴纳年度 <span class="text-red-500">*</span></label>
              <select
                v-model="formData.year"
                class="input-field"
              >
                <option value="">请选择年度</option>
                <option v-for="year in years" :key="year" :value="year">{{ year }}年</option>
              </select>
            </div>
            <div class="grid grid-cols-2 gap-4" v-if="formData.paymentType === 'monthly'">
              <div class="form-item">
                <label class="block text-sm font-medium text-gray-700 mb-1">年份 <span class="text-red-500">*</span></label>
                <select
                  v-model="formData.year"
                  class="input-field"
                >
                  <option value="">请选择年份</option>
                  <option v-for="year in years" :key="year" :value="year">{{ year }}年</option>
                </select>
              </div>
              <div class="form-item">
                <label class="block text-sm font-medium text-gray-700 mb-1">月份 <span class="text-red-500">*</span></label>
                <select
                  v-model="formData.month"
                  class="input-field"
                >
                  <option value="">请选择月份</option>
                  <option v-for="month in 12" :key="month" :value="month">{{ month }}月</option>
                </select>
              </div>
            </div>
            <div class="form-item">
              <label class="block text-sm font-medium text-gray-700 mb-1">缴纳金额 <span class="text-red-500">*</span></label>
              <input
                v-model.number="formData.amount"
                type="number"
                step="0.01"
                placeholder="请输入金额"
                class="input-field"
              />
            </div>
            <div class="form-item">
              <label class="block text-sm font-medium text-gray-700 mb-1">缴纳状态</label>
              <select
                v-model="formData.paymentStatus"
                class="input-field"
              >
                <option :value="true">已缴纳</option>
                <option :value="false">未缴纳</option>
              </select>
            </div>
            <div class="form-item">
              <label class="block text-sm font-medium text-gray-700 mb-1">缴纳日期</label>
              <input
                v-model="formData.paymentDate"
                type="date"
                class="input-field"
              />
            </div>
          </div>
          <div class="form-item mt-4">
            <label class="block text-sm font-medium text-gray-700 mb-1">备注</label>
            <textarea
              v-model="formData.remarks"
              placeholder="请输入备注信息"
              rows="3"
              class="input-field"
            ></textarea>
          </div>
        </div>
        <div class="modal-footer">
          <button
            @click="closeModal"
            class="btn-cancel"
          >
            取消
          </button>
          <button
            @click="submitForm"
            class="btn-primary"
          >
            提交
          </button>
        </div>
      </div>
    </div>

    <!-- 户号选择弹窗 -->
    <div v-if="showHouseholdModal" class="modal-overlay" @click="closeHouseholdModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3 class="modal-title">选择户号</h3>
          <button class="modal-close" @click="closeHouseholdModal">&times;</button>
        </div>
        <div class="modal-body">
          <div class="flex space-x-2 mb-4">
            <input
              v-model="householdSearch"
              placeholder="输入户主姓名或户号搜索"
              class="input-field flex-1"
            />
            <button
              @click="searchHouseholds"
              class="btn-primary"
            >
              搜索
            </button>
          </div>
          <div class="max-h-80 overflow-y-auto">
            <table class="w-full">
              <thead class="bg-gray-50 sticky top-0">
                <tr>
                  <th>户号</th>
                  <th>户主姓名</th>
                  <th>家庭成员数</th>
                  <th>操作</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="household in households" :key="household.id">
                  <td>{{ household.id }}</td>
                  <td>{{ household.name }}</td>
                  <td>{{ household.memberCount }}</td>
                  <td>
                    <button
                      @click="selectHousehold(household)"
                      class="btn-link"
                    >
                      选择
                    </button>
                  </td>
                </tr>
                <tr v-if="households.length === 0">
                  <td colspan="4" class="empty-data">
                    暂无数据
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
        <div class="modal-footer">
          <button
            @click="closeHouseholdModal"
            class="btn-cancel"
          >
            取消
          </button>
        </div>
      </div>
    </div>

    <!-- 导入弹窗 -->
    <div v-if="showImportModal" class="modal-overlay" @click="closeImportModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3 class="modal-title">导入水费缴纳记录</h3>
          <button class="modal-close" @click="closeImportModal">&times;</button>
        </div>
        <div class="modal-body">
          <div class="mb-4">
            <p class="text-sm text-gray-500 mb-2">请选择Excel文件进行导入，文件格式必须符合模板要求</p>
            <a
              href="#"
              @click.prevent="downloadTemplate"
              class="btn-link text-sm inline-flex items-center"
            >
              <i class="i-lucide-download mr-1"></i>下载导入模板
            </a>
          </div>
          <div
            class="upload-area"
            :class="{ 'upload-active': isDragging }"
            @dragover.prevent="isDragging = true"
            @dragleave.prevent="isDragging = false"
            @drop.prevent="onFileDrop"
          >
            <input
              type="file"
              ref="fileInput"
              accept=".xlsx,.xls"
              class="hidden"
              @change="onFileChange"
            />
            <div v-if="!importFile">
              <i class="i-lucide-upload-cloud text-5xl text-gray-300"></i>
              <p class="mt-2 text-sm text-gray-500">
                拖拽文件到此处，或
                <button
                  @click="$refs.fileInput.click()"
                  class="btn-link"
                >
                  点击上传
                </button>
              </p>
              <p class="mt-1 text-xs text-gray-400">支持 .xlsx, .xls 格式</p>
            </div>
            <div v-else class="text-left">
              <div class="flex items-center">
                <i class="i-lucide-file-text text-4xl text-primary"></i>
                <div class="ml-3 flex-1">
                  <p class="text-sm font-medium text-gray-900 truncate">{{ importFile.name }}</p>
                  <p class="text-xs text-gray-500">{{ formatFileSize(importFile.size) }}</p>
                </div>
                <button
                  @click="importFile = null"
                  class="text-gray-400 hover:text-gray-500"
                >
                  <i class="i-lucide-x h-5 w-5"></i>
                </button>
              </div>
            </div>
          </div>
        </div>
        <div class="modal-footer">
          <button
            @click="closeImportModal"
            class="btn-cancel"
          >
            取消
          </button>
          <button
            @click="importRecords"
            :disabled="!importFile"
            :class="[
              'btn-primary',
              {'btn-disabled': !importFile}
            ]"
          >
            导入
          </button>
        </div>
      </div>
    </div>

    <!-- 记录缴费弹窗 -->
    <div v-if="showPaymentModal" class="modal-overlay" @click="closePaymentModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3 class="modal-title">记录水费缴纳</h3>
          <button class="modal-close" @click="closePaymentModal">&times;</button>
        </div>
        <div class="modal-body">
          <div class="payment-info">
            <div class="info-item">
              <span class="info-label">缴费户号</span>
              <span class="info-value">{{ selectedHousehold.id }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">户主姓名</span>
              <span class="info-value">{{ selectedHousehold.name }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">用水地址</span>
              <span class="info-value">{{ selectedHousehold.address || '未知' }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">应缴金额</span>
              <span class="info-value highlight">{{ selectedHousehold.amount?.toFixed(2) || 0 }} 元</span>
            </div>
            <div class="info-item">
              <span class="info-label">用水量</span>
              <span class="info-value">{{ selectedHousehold.currentUsage?.toFixed(1) || 0 }} 吨</span>
            </div>
            <div class="info-item">
              <span class="info-label">计费周期</span>
              <span class="info-value">{{ currentBillingPeriod }}</span>
            </div>
          </div>

          <div class="payment-method">
            <h4 class="method-title">选择支付方式</h4>
            <div class="method-options">
              <div 
                v-for="(method, index) in paymentMethods" 
                :key="index"
                class="method-option"
                :class="{ active: selectedMethod === method.id }"
                @click="selectedMethod = method.id"
              >
                <i :class="['method-icon', method.icon]"></i>
                <span class="method-name">{{ method.name }}</span>
              </div>
            </div>
          </div>

          <div class="payment-date">
            <h4 class="date-title">缴费日期</h4>
            <input type="date" v-model="paymentDate" class="input-field" :max="today">
          </div>

          <div class="payment-remark">
            <h4 class="remark-title">备注</h4>
            <textarea v-model="paymentRemark" class="input-field" placeholder="可选填写备注信息"></textarea>
          </div>
        </div>
        <div class="modal-footer">
          <button class="btn-cancel" @click="closePaymentModal" style="background-color: white !important; color: #333333 !important; border: 1px solid #e0e0e0 !important; padding: 0.5rem 1rem !important; border-radius: 4px !important; font-size: 0.875rem !important; font-weight: 500 !important; cursor: pointer !important; display: inline-flex !important; align-items: center !important; justify-content: center !important; min-width: 80px !important;">取消</button>
          <button 
            class="btn-primary" 
            :disabled="!selectedMethod || !paymentDate"
            :class="{'btn-disabled': !selectedMethod || !paymentDate}"
            @click="submitPayment"
            style="background-color: #1976d2 !important; color: white !important; border: none !important; padding: 0.5rem 1rem !important; border-radius: 4px !important; font-size: 0.875rem !important; font-weight: 500 !important; cursor: pointer !important; display: inline-flex !important; align-items: center !important; justify-content: center !important; min-width: 120px !important;"
          >
            确认记录缴费
          </button>
        </div>
      </div>
    </div>

    <!-- 户主详情弹窗 -->
    <div v-if="showHouseholdDetailModal" class="modal-overlay" @click="closeHouseholdDetailModal">
      <div class="modal-container household-modal" @click.stop>
        <div class="modal-header">
          <h3 class="modal-title">户主用水详情</h3>
          <button class="modal-close" @click="closeHouseholdDetailModal">&times;</button>
        </div>
        <div class="modal-body">
          <div class="household-info">
            <div class="info-row">
              <div class="info-item">
                <span class="info-label">户号</span>
                <span class="info-value">{{ householdDetail.id }}</span>
              </div>
              <div class="info-item">
                <span class="info-label">户主姓名</span>
                <span class="info-value">{{ householdDetail.name }}</span>
              </div>
            </div>
            <div class="info-row">
              <div class="info-item">
                <span class="info-label">联系电话</span>
                <span class="info-value">{{ householdDetail.phone }}</span>
              </div>
              <div class="info-item">
                <span class="info-label">家庭人口</span>
                <span class="info-value">{{ householdDetail.members }}人</span>
              </div>
            </div>
            <div class="info-row">
              <div class="info-item full-width">
                <span class="info-label">住址</span>
                <span class="info-value">{{ householdDetail.address }}</span>
              </div>
            </div>
          </div>

          <div class="usage-history">
            <h4 class="history-title">用水历史记录</h4>
            <div class="history-chart">
              <div 
                v-for="(item, index) in householdDetail.usageHistory" 
                :key="index" 
                class="history-bar"
                :style="{ height: (item.usage / getMaxHistoryUsage() * 100) + '%' }"
                :title="`${item.month}: ${item.usage}吨`"
              >
                <div class="bar-value">{{ item.usage }}</div>
              </div>
            </div>
            <div class="history-labels">
              <div 
                v-for="(item, index) in householdDetail.usageHistory" 
                :key="index" 
                class="label-item"
              >
                {{ item.month }}
              </div>
            </div>
          </div>

          <div class="payment-history">
            <h4 class="history-title">缴费历史记录</h4>
            <div class="history-table">
              <table>
                <thead>
                  <tr>
                    <th>缴费月份</th>
                    <th>用水量(吨)</th>
                    <th>缴费金额(元)</th>
                    <th>缴费日期</th>
                    <th>缴费方式</th>
                    <th>是否逾期</th>
                  </tr>
                </thead>
                <tbody>
                  <tr v-for="(record, index) in householdDetail.paymentHistory" :key="index">
                    <td>{{ record.month }}</td>
                    <td>{{ record.usage.toFixed(1) }}</td>
                    <td>{{ record.amount.toFixed(2) }}</td>
                    <td>{{ record.date || '-' }}</td>
                    <td>{{ record.method || '-' }}</td>
                    <td>
                      <span :class="record.overdue ? 'text-red-500' : 'text-green-500'">
                        {{ record.overdue ? '是' : '否' }}
                      </span>
                    </td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>
        </div>
        <div class="modal-footer">
          <button 
            v-if="!isCurrentHouseholdPaid()" 
            class="btn-primary" 
            @click="recordPaymentFromDetail"
            style="background-color: #1976d2 !important; color: white !important; border: none !important; padding: 0.5rem 1rem !important; border-radius: 4px !important; font-size: 0.875rem !important; font-weight: 500 !important; cursor: pointer !important; display: inline-flex !important; align-items: center !important; justify-content: center !important; min-width: 80px !important;"
          >
            记录缴费
          </button>
          <button class="btn-cancel" @click="closeHouseholdDetailModal" style="background-color: white !important; color: #333333 !important; border: 1px solid #e0e0e0 !important; padding: 0.5rem 1rem !important; border-radius: 4px !important; font-size: 0.875rem !important; font-weight: 500 !important; cursor: pointer !important; display: inline-flex !important; align-items: center !important; justify-content: center !important; min-width: 80px !important;">关闭</button>
        </div>
      </div>
    </div>

    <!-- 编辑缴费状态弹窗 -->
    <div v-if="showEditPaymentModal" class="modal-overlay" @click="closeEditPaymentModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3 class="modal-title">编辑缴费状态</h3>
          <button class="modal-close" @click="closeEditPaymentModal">&times;</button>
        </div>
        <div class="modal-body">
          <div class="payment-info">
            <div class="info-item">
              <span class="info-label">户主姓名</span>
              <span class="info-value">{{ selectedBill.familyName || '-' }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">地址</span>
              <span class="info-value">{{ selectedBill.familyAddress || '-' }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">缴费月份</span>
              <span class="info-value">{{ selectedBill.billYear }}年{{ selectedBill.billMonth }}月</span>
            </div>
          </div>

          <div class="form-item mt-4">
            <label class="block text-sm font-medium text-gray-700 mb-1">缴费状态 <span class="text-red-500">*</span></label>
            <select
              v-model="editPaymentForm.paymentStatus"
              class="input-field"
              @change="handlePaymentStatusChange"
            >
              <option value="未缴费">未缴费</option>
              <option value="已缴费">已缴费</option>
            </select>
          </div>

          <div class="form-item mt-4" v-if="editPaymentForm.paymentStatus === '已缴费'">
            <label class="block text-sm font-medium text-gray-700 mb-1">缴费日期 <span class="text-red-500">*</span></label>
            <input
              v-model="editPaymentForm.paymentDate"
              type="date"
              class="input-field"
              :max="today"
            />
          </div>

          <div class="form-item mt-4">
            <label class="block text-sm font-medium text-gray-700 mb-1">备注</label>
            <textarea
              v-model="editPaymentForm.remarks"
              placeholder="请输入备注信息"
              rows="3"
              class="input-field"
            ></textarea>
          </div>
        </div>
        <div class="modal-footer">
          <button
            @click="closeEditPaymentModal"
            class="btn-cancel"
            style="background-color: white !important; color: #333333 !important; border: 1px solid #e0e0e0 !important; padding: 0.5rem 1rem !important; border-radius: 4px !important; font-size: 0.875rem !important; font-weight: 500 !important; cursor: pointer !important; display: inline-flex !important; align-items: center !important; justify-content: center !important; min-width: 80px !important;"
          >
            取消
          </button>
          <button
            @click="submitPaymentStatusUpdate"
            class="btn-primary"
            style="background-color: #1976d2 !important; color: white !important; border: none !important; padding: 0.5rem 1rem !important; border-radius: 4px !important; font-size: 0.875rem !important; font-weight: 500 !important; cursor: pointer !important; display: inline-flex !important; align-items: center !important; justify-content: center !important; min-width: 80px !important;"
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
            <label class="block text-sm font-medium text-gray-700 mb-1">选择月份 <span class="text-red-500">*</span></label>
            <div class="date-range-container">
              <select
                v-model="generateBillsForm.year"
                class="filter-select date-part"
              >
                <option v-for="year in availableYears" :key="year" :value="year">{{ year }}年</option>
              </select>
              <select
                v-model="generateBillsForm.month"
                class="filter-select date-part"
              >
                <option v-for="month in 12" :key="month" :value="month">{{ month }}月</option>
              </select>
            </div>
          </div>
          <div class="form-item mt-4">
            <p class="text-sm text-gray-600">
              将为所有活跃家庭生成 <strong>{{ generateBillsForm.year }}年{{ generateBillsForm.month }}月</strong> 的缴费账单，初始状态为"未缴费"。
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
import waterFeeBillAPI from '@/api/village-management/waterFeeBill.js'
import { useUserStore } from '@/store/user'

export default {
  name: 'WaterFeeManagement',
  data() {
    return {
      // 侧边栏状态
      sidebarCollapsed: false,

      // 当前日期
      today: new Date().toISOString().split('T')[0],
      
      // 当前月份和可选月份
      currentMonth: (() => {
        const now = new Date();
        const year = now.getFullYear();
        const month = String(now.getMonth() + 1).padStart(2, '0');
        return `${year}-${month}`;
      })(),
      availableMonths: (() => {
        const now = new Date();
        const months = [];
        // 生成最近12个月的可选月份
        for (let i = 0; i < 12; i++) {
          const date = new Date(now.getFullYear(), now.getMonth() - i, 1);
          const year = date.getFullYear();
          const month = String(date.getMonth() + 1).padStart(2, '0');
          const monthLabel = date.getMonth() + 1;
          months.push({
            value: `${year}-${month}`,
            label: `${year}年${monthLabel}月`
          });
        }
        return months;
      })(),
      
      // 搜索筛选相关
      searchParams: {
        monthYear: new Date().getFullYear(),
        month: new Date().getMonth() + 1
      },
      searchQuery: '',
      paymentFilter: 'all',
      
      // 表格数据
      records: [],
      currentPage: 1,
      pageSize: 10,
      total: 0,
      
      // 年份选项
      years: [2020, 2021, 2022, 2023, 2024, 2025],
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
      monthlyStats: {
        paidHouseholds: 0,
        totalHouseholds: 0
      },
      paymentRate: 0,
      paidCount: 0,
      unpaidCount: 0,
      
      // 缴费账单数据
      householdData: [],
      loading: false,
      
      // 支付方式
      paymentMethods: [
        { id: 'cash', name: '现金缴费', icon: 'i-lucide-banknote text-green-500' },
        { id: 'wechat', name: '微信支付', icon: 'i-lucide-message-square text-green-500' },
        { id: 'alipay', name: '支付宝', icon: 'i-lucide-credit-card text-blue-500' },
        { id: 'bank', name: '银行卡支付', icon: 'i-lucide-landmark text-amber-500' }
      ],
      
      // 导入导出下拉菜单
      showImportDropdown: false,
      showExportDropdown: false,
      
      // 弹窗控制
      showModal: false,
      showPaymentModal: false,
      showHouseholdModal: false,
      showHouseholdDetailModal: false,
      showImportModal: false,
      showEditPaymentModal: false,
      showGenerateBillsModal: false,
      isEditing: false,
      
      // 表单数据
      formData: {
        id: null,
        householdId: '',
        householderName: '',
        paymentType: 'monthly',
        year: '',
        month: '',
        amount: '',
        paymentStatus: true,
        paymentDate: new Date().toISOString().split('T')[0],
        remarks: ''
      },
      
      // 选中的记录和户主详情
      selectedHousehold: {},
      selectedBill: {},
      selectedMethod: '',
      paymentDate: '',
      paymentRemark: '',
      editPaymentForm: {
        id: null,
        paymentStatus: '未缴费',
        paymentDate: '',
        remarks: ''
      },
      generateBillsForm: {
        year: new Date().getFullYear(),
        month: new Date().getMonth() + 1
      },
      householdDetail: {
        id: '',
        name: '',
        phone: '',
        members: 0,
        address: '',
        usageHistory: [],
        paymentHistory: []
      },
      
      // 户号选择
      households: [],
      householdSearch: '',
      
      // 导入相关
      importFile: null,
      isDragging: false
    }
  },
  computed: {
    // 当前计费周期
    currentBillingPeriod() {
      const [year, month] = this.currentMonth.split('-');
      return `${year}年${month}月01日 - ${year}年${month}月${new Date(parseInt(year), parseInt(month), 0).getDate()}日`;
    },
    
    // 分页后的缴费账单数据（直接从API获取，无需前端过滤）
    paginatedHouseholds() {
      console.log('paginatedHouseholds计算属性，householdData:', this.householdData);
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
        console.log('页码变化，从', oldPage, '到', newPage);
        this.loadBills();
      }
    }
  },
  mounted() {
    // 添加点击外部关闭下拉菜单的事件监听
    document.addEventListener('click', this.closeDropdowns);
    
    // 初始设置日期
    this.paymentDate = this.today;
    
    // 加载数据
    this.loadBills();
  },
  beforeUnmount() {
    // 移除事件监听
    document.removeEventListener('click', this.closeDropdowns);
  },
  methods: {
    // 切换侧边栏
    toggleSidebar() {
      this.sidebarCollapsed = !this.sidebarCollapsed;
    },
    
    // 导航
    navigateTo(route) {
      console.log('导航到:', route);
    },
    
    
    // 加载缴费账单数据
    async loadBills() {
      try {
        this.loading = true;
        
        // 获取用户store
        const userStore = useUserStore();
        
        // 构建查询参数
        const params = {
          page: this.currentPage,
          pageSize: this.pageSize,
          billYear: this.searchParams.monthYear,
          billMonth: this.searchParams.month,
          paymentStatus: this.paymentFilter !== 'all' ? (this.paymentFilter === 'paid' ? '已缴费' : '未缴费') : undefined,
          keyword: this.searchQuery || undefined,
          villageId: userStore.user?.villageId // 添加 villageId 参数
        };
        
        const response = await waterFeeBillAPI.getWaterFeeBillList(params);
        console.log('加载缴费账单响应:', response);
        console.log('原始数据列表:', response?.data?.list || response?.data?.records);
        
        if (response && response.code === 200 && response.data) {
          const dataList = response.data.list || response.data.records || [];
          
          // 处理字段名映射：后端返回下划线格式，前端使用驼峰格式
          const mappedData = dataList.map(bill => {
            console.log('原始bill数据:', bill);
            
            // 处理日期格式：可能是下划线或驼峰格式
            let paymentDate = bill.payment_date || bill.paymentDate || null;
            if (paymentDate && typeof paymentDate === 'string') {
              paymentDate = paymentDate.split('T')[0]; // 只取日期部分
            }
            
            // 处理缴费状态：可能是下划线或驼峰格式
            const paymentStatus = bill.payment_status || bill.paymentStatus || '未缴费';
            
            const mappedBill = {
              id: bill.id,
              familyId: bill.family_id || bill.familyId,
              billYear: bill.bill_year || bill.billYear,
              billMonth: bill.bill_month || bill.billMonth,
              paymentStatus: paymentStatus,
              paymentDate: paymentDate,
              remarks: bill.remarks || bill.remarks || '',
              familyName: bill.familyName || bill.family_name,
              familyAddress: bill.familyAddress || bill.family_address,
              familyPhone: bill.familyPhone || bill.family_phone,
              village: bill.village,
              createTime: bill.create_time || bill.createTime,
              updateTime: bill.update_time || bill.updateTime,
              createBy: bill.create_by || bill.createBy,
              updateBy: bill.update_by || bill.updateBy
            };
            
            console.log('映射后的bill数据:', mappedBill);
            return mappedBill;
          });
          
          // 直接赋值确保响应式更新（Vue 2 和 Vue 3 都支持）
          this.householdData = mappedData;
          
          this.total = response.data.total || 0;
          
          console.log('转换后的householdData:', this.householdData);
          console.log('第一条记录详情:', this.householdData[0]);
          
          // 更新统计数据（异步调用）
          await this.updateStatistics();
          
          // 强制重新渲染 - 使用多种方式确保更新
          this.$nextTick(() => {
            console.log('强制更新前，householdData:', this.householdData);
            this.$forceUpdate();
            console.log('强制更新后，paginatedHouseholds:', this.paginatedHouseholds);
          });
        }
      } catch (error) {
        console.error('加载缴费账单失败:', error);
        alert('加载数据失败');
      } finally {
        this.loading = false;
      }
    },
    
    // 更新统计数据（基于查询条件）
    async updateStatistics() {
      try {
        const billYear = this.searchParams.monthYear;
        const billMonth = this.searchParams.month;
        
        // 如果有筛选条件，基于返回的数据计算统计
        if (this.paymentFilter !== 'all' || this.searchQuery) {
          // 有筛选条件时，基于当前数据计算
          this.monthlyStats.totalHouseholds = this.total || 0;
          // 如果筛选了缴费状态，需要重新计算
          if (this.paymentFilter === 'paid') {
            this.monthlyStats.paidHouseholds = this.total || 0;
            this.paidCount = this.total || 0;
            this.unpaidCount = 0;
          } else if (this.paymentFilter === 'unpaid') {
            this.monthlyStats.paidHouseholds = 0;
            this.paidCount = 0;
            this.unpaidCount = this.total || 0;
          } else {
            // 没有筛选缴费状态时，基于当前页数据估算
            const paidBills = this.householdData.filter(bill => bill.paymentStatus === '已缴费');
            this.monthlyStats.paidHouseholds = paidBills.length;
            this.paidCount = paidBills.length;
            this.unpaidCount = this.total - paidBills.length;
          }
        } else {
          // 没有筛选条件时，调用统计接口获取准确数据
          const statsResponse = await waterFeeBillAPI.getPaymentStatistics({
            billYear: billYear,
            billMonth: billMonth
          });
          if (statsResponse && statsResponse.code === 200 && statsResponse.data) {
            const stats = statsResponse.data;
            this.monthlyStats.paidHouseholds = stats.paidCount || 0;
            this.monthlyStats.totalHouseholds = stats.totalCount || 0;
            this.paidCount = stats.paidCount || 0;
            this.unpaidCount = stats.unpaidCount || 0;
          } else {
            // 如果统计接口失败，使用返回的数据
            const paidBills = this.householdData.filter(bill => bill.paymentStatus === '已缴费');
            this.monthlyStats.totalHouseholds = this.total || 0;
            this.monthlyStats.paidHouseholds = paidBills.length;
            this.paidCount = paidBills.length;
            this.unpaidCount = this.monthlyStats.totalHouseholds - paidBills.length;
          }
        }
        
        // 计算缴费率
        this.paymentRate = this.monthlyStats.totalHouseholds > 0 
          ? Math.round((this.monthlyStats.paidHouseholds / this.monthlyStats.totalHouseholds) * 100) 
          : 0;
      } catch (error) {
        console.error('更新统计数据失败:', error);
        // 如果统计接口调用失败，使用返回的数据进行估算
        const paidBills = this.householdData.filter(bill => bill.paymentStatus === '已缴费');
        this.monthlyStats.totalHouseholds = this.total || 0;
        this.monthlyStats.paidHouseholds = paidBills.length;
        this.paidCount = paidBills.length;
        this.unpaidCount = this.monthlyStats.totalHouseholds - paidBills.length;
        this.paymentRate = this.monthlyStats.totalHouseholds > 0 
          ? Math.round((this.monthlyStats.paidHouseholds / this.monthlyStats.totalHouseholds) * 100) 
          : 0;
      }
    },
    
    // 打开生成缴费账单弹窗
    openGenerateBillsModal() {
      // 初始化表单为当前月份
      const now = new Date();
      this.generateBillsForm = {
        year: now.getFullYear(),
        month: now.getMonth() + 1
      };
      this.showGenerateBillsModal = true;
    },
    
    // 关闭生成缴费账单弹窗
    closeGenerateBillsModal() {
      this.showGenerateBillsModal = false;
    },
    
    // 确认生成缴费账单
    async confirmGenerateBills() {
      if (!this.generateBillsForm.year || !this.generateBillsForm.month) {
        alert('请选择年份和月份');
        return;
      }
      
      try {
        const userStore = useUserStore();
        const response = await waterFeeBillAPI.generateBills({
          billYear: this.generateBillsForm.year,
          billMonth: this.generateBillsForm.month,
          villageId: userStore.user?.villageId // 添加 villageId 参数
        });
        
        if (response && response.code === 200) {
          alert(`批量生成${this.generateBillsForm.year}年${this.generateBillsForm.month}月缴费账单成功！`);
          this.closeGenerateBillsModal();
          // 切换到生成的月份并刷新数据
          this.currentMonth = `${this.generateBillsForm.year}-${String(this.generateBillsForm.month).padStart(2, '0')}`;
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
      console.log('编辑缴费状态，账单数据:', bill);
      this.selectedBill = { ...bill };
      
      // 处理字段名：可能是下划线或驼峰格式
      const paymentStatus = bill.payment_status || bill.paymentStatus || '未缴费';
      let paymentDate = bill.payment_date || bill.paymentDate || '';
      if (paymentDate) {
        paymentDate = paymentDate.split('T')[0]; // 只取日期部分，用于日期选择器
      } else if (paymentStatus === '已缴费') {
        // 如果状态是已缴费但没有日期，默认使用今天
        paymentDate = this.today;
      }
      
      this.editPaymentForm = {
        id: bill.id,
        paymentStatus: paymentStatus,
        paymentDate: paymentDate,
        remarks: bill.remarks || ''
      };
      
      console.log('编辑表单数据:', this.editPaymentForm);
      this.showEditPaymentModal = true;
    },
    
    // 处理缴费状态变化
    handlePaymentStatusChange() {
      // 当选择"已缴费"且当前没有日期时，自动填充今天日期
      if (this.editPaymentForm.paymentStatus === '已缴费' && !this.editPaymentForm.paymentDate) {
        this.editPaymentForm.paymentDate = this.today;
      } else if (this.editPaymentForm.paymentStatus === '未缴费') {
        // 当选择"未缴费"时，清空日期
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
        const response = await waterFeeBillAPI.updatePaymentStatus(this.editPaymentForm.id, {
          paymentStatus: this.editPaymentForm.paymentStatus,
          paymentDate: this.editPaymentForm.paymentStatus === '已缴费' ? this.editPaymentForm.paymentDate : null,
          remarks: this.editPaymentForm.remarks
        });
        
        console.log('更新缴费状态响应:', response);
        
        if (response && response.code === 200) {
          alert('更新成功');
          this.closeEditPaymentModal();
          
          // 强制刷新数据
          this.loading = true;
          await this.loadBills();
          
          // 强制重新渲染表格
          this.$forceUpdate();
          
          console.log('数据已刷新，当前数据:', this.householdData);
        } else {
          alert('更新失败: ' + (response.message || '未知错误'));
        }
      } catch (error) {
        console.error('更新缴费状态失败:', error);
        alert('更新失败: ' + (error.message || '未知错误'));
      }
    },
    
    // 获取最大历史用水量（用于图表比例计算）
    getMaxHistoryUsage() {
      if (!this.householdDetail.usageHistory || this.householdDetail.usageHistory.length === 0) {
        return 0;
      }
      return Math.max(...this.householdDetail.usageHistory.map(item => item.usage)) * 1.2;
    },
    
    // 获取变化率样式类
    getChangeRateClass(rate) {
      if (rate > 20) return 'rate-high-increase';
      if (rate > 0) return 'rate-increase';
      if (rate < -20) return 'rate-high-decrease';
      if (rate < 0) return 'rate-decrease';
      return 'rate-stable';
    },
    
    // 切换导入下拉菜单
    toggleImportDropdown() {
      this.showImportDropdown = !this.showImportDropdown;
      if (this.showImportDropdown) {
        this.showExportDropdown = false;
      }
    },
    
    // 切换导出下拉菜单
    toggleExportDropdown() {
      this.showExportDropdown = !this.showExportDropdown;
      if (this.showExportDropdown) {
        this.showImportDropdown = false;
      }
    },
    
    // 关闭下拉菜单（点击外部时）
    closeDropdowns(event) {
      if (this.$refs.importDropdown && !this.$refs.importDropdown.contains(event.target)) {
        this.showImportDropdown = false;
      }
      if (this.$refs.exportDropdown && !this.$refs.exportDropdown.contains(event.target)) {
        this.showExportDropdown = false;
      }
    },
    
    // 打开户籍信息导入弹窗
    openHouseholdImportModal() {
      this.showImportDropdown = false;
      alert('打开户籍信息导入弹窗');
    },
    
    // 打开记录缴费弹窗
    recordPayment(household) {
      this.selectedHousehold = {...household};
      this.selectedMethod = '';
      this.paymentDate = this.today;
      this.paymentRemark = '';
      this.showPaymentModal = true;
    },
    
    // 关闭记录缴费弹窗
    closePaymentModal() {
      this.showPaymentModal = false;
    },
    
    // 提交缴费
    submitPayment() {
      if (!this.selectedMethod || !this.paymentDate) {
        return;
      }
      
      // 查找并更新记录
      const index = this.householdData.findIndex(h => h.id === this.selectedHousehold.id);
      if (index !== -1) {
        this.householdData[index].paid = true;
        this.householdData[index].paymentDate = this.paymentDate;
        
        // 更新统计数据
        this.monthlyStats.paidHouseholds++;
        this.paymentRate = Math.round(this.monthlyStats.paidHouseholds / this.monthlyStats.totalHouseholds * 100);
        this.paidCount++;
        this.unpaidCount--;
        this.totalPaidAmount += this.selectedHousehold.amount;
      }
      
      this.closePaymentModal();
      alert('缴费记录成功保存');
    },
    
    // 打印收据
    printReceipt(householdId) {
      alert(`正在打印户号: ${householdId} 的缴费凭证`);
    },
    
    // 查看户主详情
    viewHouseholdDetail(householdId) {
      // 查找户主信息
      const household = this.householdData.find(h => h.id === householdId) || {};
      
      // 生成模拟数据
      const usageHistory = [];
      const paymentHistory = [];
      
      // 生成过去6个月的用水记录
      const currentDate = new Date();
      for (let i = 5; i >= 0; i--) {
        const recordDate = new Date(currentDate);
        recordDate.setMonth(currentDate.getMonth() - i);
        const month = recordDate.getMonth() + 1;
        const year = recordDate.getFullYear();
        
        const baseUsage = Math.random() * 10 + 10; // 10-20吨之间的随机值
        usageHistory.push({
          month: `${year}-${month}月`,
          usage: baseUsage
        });
        
        const amount = baseUsage * 3.25;
        const isPaid = i > 0; // 当前月可能未缴费
        paymentHistory.push({
          month: `${year}-${month}月`,
          usage: baseUsage,
          amount: amount,
          date: isPaid ? this.formatDate(new Date(year, month - 1, Math.floor(Math.random() * 20) + 1)) : null,
          method: isPaid ? this.paymentMethods[Math.floor(Math.random() * this.paymentMethods.length)].name : null,
          overdue: isPaid && Math.random() > 0.8 // 20%的概率逾期
        });
      }
      
      this.householdDetail = {
        id: household.id || '',
        name: household.name || '',
        phone: '13' + Math.floor(Math.random() * 10000000000).toString().padStart(9, '0'),
        members: Math.floor(Math.random() * 5) + 1,
        address: household.address || '',
        usageHistory: usageHistory,
        paymentHistory: paymentHistory
      };
      
      this.showHouseholdDetailModal = true;
    },
    
    // 关闭户主详情弹窗
    closeHouseholdDetailModal() {
      this.showHouseholdDetailModal = false;
    },
    
    // 检查当前户主是否已缴费
    isCurrentHouseholdPaid() {
      const household = this.householdData.find(h => h.id === this.householdDetail.id);
      return household && household.paid;
    },
    
    // 从详情页面记录缴费
    recordPaymentFromDetail() {
      const household = this.householdData.find(h => h.id === this.householdDetail.id);
      if (household) {
        this.recordPayment(household);
      }
      this.closeHouseholdDetailModal();
    },
    
    // 导出记录（根据当前筛选条件导出）
    async exportRecords() {
      try {
        // 获取所有符合当前筛选条件的数据（不分页）
        const params = {
          page: 1,
          pageSize: 10000, // 设置一个很大的值来获取所有数据
          billYear: this.searchParams.monthYear,
          billMonth: this.searchParams.month,
          paymentStatus: this.paymentFilter !== 'all' ? (this.paymentFilter === 'paid' ? '已缴费' : '未缴费') : undefined,
          keyword: this.searchQuery || undefined
        };
        
        const response = await waterFeeBillAPI.getWaterFeeBillList(params);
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
            billMonth: bill.bill_month || bill.billMonth || '-',
            paymentStatus: bill.payment_status || bill.paymentStatus || '未缴费',
            paymentDate: paymentDate || '-',
            remarks: bill.remarks || ''
          };
        });
        
        this.downloadExcel(mappedData, '水费缴费记录');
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
          '缴费年份',
          '缴费月份',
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
          htmlContent += `<td style="text-align: center;">${bill.billMonth}月</td>`;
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
        const year = this.searchParams?.monthYear || new Date().getFullYear();
        const month = this.searchParams?.month || new Date().getMonth() + 1;
        const monthStr = `${year}年${month}月`;
        link.download = `${type}_${monthStr}_${dateStr}.xls`;
        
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
    },
    
    // 格式化日期
    formatDate(date) {
      if (!date) return '';
      const d = new Date(date);
      const year = d.getFullYear();
      const month = String(d.getMonth() + 1).padStart(2, '0');
      const day = String(d.getDate()).padStart(2, '0');
      return `${year}-${month}-${day}`;
    },
    
    // 格式化文件大小
    formatFileSize(size) {
      if (size < 1024) {
        return size + ' B';
      } else if (size < 1024 * 1024) {
        return (size / 1024).toFixed(2) + ' KB';
      } else {
        return (size / (1024 * 1024)).toFixed(2) + ' MB';
      }
    },
    
    // 查询记录
    async searchRecords() {
      console.log('开始查询，搜索参数:', {
        searchQuery: this.searchQuery,
        paymentFilter: this.paymentFilter,
        monthYear: this.searchParams.monthYear,
        month: this.searchParams.month
      });
      
      // 更新当前月份
      const year = this.searchParams.monthYear || new Date().getFullYear();
      const month = this.searchParams.month || (new Date().getMonth() + 1);
      this.currentMonth = `${year}-${String(month).padStart(2, '0')}`;
      
      this.currentPage = 1;
      await this.loadBills();
    },
    
    // 重置搜索
    async resetSearch() {
      this.searchQuery = '';
      this.paymentFilter = 'all';
      this.searchParams = {
        monthYear: new Date().getFullYear(),
        month: new Date().getMonth() + 1
      };
      
      // 重置到当前月份
      const now = new Date();
      this.currentMonth = `${now.getFullYear()}-${String(now.getMonth() + 1).padStart(2, '0')}`;
      
      this.currentPage = 1;
      await this.loadBills();
    },
    
    // 打开新增弹窗
    openAddModal() {
      this.isEditing = false;
      this.formData = {
        id: null,
        householdId: '',
        householderName: '',
        paymentType: 'monthly',
        year: new Date().getFullYear(),
        month: new Date().getMonth() + 1,
        amount: '',
        paymentStatus: true,
        paymentDate: this.formatDate(new Date()),
        remarks: ''
      };
      this.showModal = true;
    },
    
    // 打开编辑弹窗
    editRecord(record) {
      this.isEditing = true;
      this.formData = { ...record };
      this.showModal = true;
    },
    
    // 关闭弹窗
    closeModal() {
      this.showModal = false;
    },
    
    // 提交表单
    submitForm() {
      // 表单验证
      if (!this.formData.householdId) {
        alert('请选择户号');
        return;
      }
      
      if (!this.formData.year) {
        alert('请选择缴纳年度');
        return;
      }
      
      if (!this.formData.amount || this.formData.amount <= 0) {
        alert('请输入有效的缴纳金额');
        return;
      }
      
      // 模拟API请求
      setTimeout(() => {
        if (this.isEditing) {
          alert('编辑成功');
        } else {
          alert('添加成功');
        }
        this.closeModal();
      }, 500);
    },
    
    // 打开户号选择弹窗
    openHouseholdSelector() {
      this.householdSearch = '';
      this.searchHouseholds();
      this.showHouseholdModal = true;
    },
    
    // 关闭户号选择弹窗
    closeHouseholdModal() {
      this.showHouseholdModal = false;
    },
    
    // 搜索户号
    searchHouseholds() {
      // 模拟API请求
      setTimeout(() => {
        // 模拟数据
        const mockHouseholds = [];
        for (let i = 1; i <= 20; i++) {
          mockHouseholds.push({
            id: `HH${String(i).padStart(4, '0')}`,
            name: `村民${i}`,
            memberCount: Math.floor(Math.random() * 5) + 1
          });
        }
        
        // 过滤数据
        if (this.householdSearch) {
          const keyword = this.householdSearch.toLowerCase();
          this.households = mockHouseholds.filter(item => 
            item.id.toLowerCase().includes(keyword) || 
            item.name.toLowerCase().includes(keyword)
          );
        } else {
          this.households = mockHouseholds;
        }
      }, 300);
    },
    
    // 选择户号
    selectHousehold(household) {
      this.formData.householdId = household.id;
      this.formData.householderName = household.name;
      this.closeHouseholdModal();
    },
    
    // 打开导入弹窗
    openImportModal() {
      this.importFile = null;
      this.showImportModal = true;
      this.showImportDropdown = false;
    },
    
    // 关闭导入弹窗
    closeImportModal() {
      this.showImportModal = false;
    },
    
    // 文件拖拽
    onFileDrop(event) {
      this.isDragging = false;
      const files = event.dataTransfer.files;
      if (files.length > 0) {
        this.handleFile(files[0]);
      }
    },
    
    // 文件选择
    onFileChange(event) {
      const files = event.target.files;
      if (files.length > 0) {
        this.handleFile(files[0]);
      }
    },
    
    // 处理文件
    handleFile(file) {
      const validTypes = ['application/vnd.ms-excel', 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet'];
      if (!validTypes.includes(file.type)) {
        alert('请上传Excel文件(.xlsx或.xls格式)');
        return;
      }
      
      this.importFile = file;
    },
    
    // 导入记录
    importRecords() {
      if (!this.importFile) {
        alert('请选择文件');
        return;
      }
      
      // 模拟导入过程
      setTimeout(() => {
        this.closeImportModal();
        alert('导入成功，共导入10条记录');
      }, 1000);
    },
    
    // 下载模板
    downloadTemplate() {
      // 模拟下载模板
      alert('模板下载中...');
    }
  }
}
</script>

<style scoped>
/* 全局样式 */
.water-fee-management {
  font-family: 'Segoe UI', 'PingFang SC', 'Microsoft YaHei', sans-serif;
  color: #333;
  background-color: #f5f7fb;
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

/* 主色调定义 */
:root {
  --color-primary: #1976d2;
  --color-primary-dark: #1565c0;
  --color-primary-light: #bbdefb;
  --color-primary-lighter: #e3f2fd;
  --color-success: #4caf50;
  --color-success-light: #e8f5e9;
  --color-info: #2196f3;
  --color-info-light: #e3f2fd;
  --color-warning: #ff9800;
  --color-warning-light: #fff3e0;
  --color-danger: #f44336;
  --color-danger-light: #ffebee;
  --color-gray: #9e9e9e;
  --color-gray-light: #f5f5f5;
  --color-text: #333333;
  --color-text-secondary: #666666;
  --color-border: #e0e0e0;
  --border-radius: 8px;
}

/* 主内容区域 */
.main-content {
  display: flex;
  flex: 1;
}

/* 内容包装器 */
.content-wrapper {
  flex: 1;
  padding: 1.5rem;
  transition: margin-left 0.3s ease;
}

.sidebar-expanded {
  margin-left: 0;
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
  color: var(--color-text);
  margin: 0;
  display: flex;
  align-items: center;
}

.header-actions {
  display: flex;
  align-items: center;
  gap: 1rem;
}

.sidebar-toggle {
  background: transparent;
  border: none;
  cursor: pointer;
  padding: 0.5rem;
  font-size: 1.25rem;
  color: var(--color-text-secondary);
  display: flex;
  align-items: center;
}

.month-selector {
  display: flex;
  align-items: center;
  gap: 0.5rem;
}

.month-label {
  font-size: 0.875rem;
  color: var(--color-text-secondary);
}

.month-select {
  padding: 0.25rem 0.5rem;
  border: 1px solid var(--color-border);
  border-radius: 4px;
  font-size: 0.875rem;
  background-color: white;
}

.refresh-btn {
  background-color: #e3f2fd !important;
  color: #1976d2 !important;
  border: none !important;
  padding: 0.375rem 0.75rem !important;
  border-radius: 4px !important;
  font-size: 0.875rem !important;
  cursor: pointer !important;
  display: inline-flex !important;
  align-items: center !important;
}

.refresh-btn:hover {
  background-color: #bbdefb !important;
}

/* 概览卡片 */
.overview-cards {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(240px, 1fr));
  gap: 1rem;
  margin-bottom: 1.5rem;
}

.overview-card {
  background-color: white;
  border-radius: var(--border-radius);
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

.collection-icon {
  background-color: var(--color-primary-lighter);
}

.paid-icon {
  background-color: var(--color-success-light);
}

.usage-icon {
  background-color: var(--color-warning-light);
}

.household-icon {
  background-color: #f3e5f5;
}

.unpaid-icon {
  background-color: #ffebee;
}

.rate-icon {
  background-color: #e3f2fd;
}

.card-content {
  flex: 1;
}

.card-value {
  font-size: 1.5rem;
  font-weight: 600;
  color: var(--color-text);
  line-height: 1.2;
}

.card-label {
  font-size: 0.875rem;
  color: var(--color-text-secondary);
  margin-top: 0.25rem;
}

/* 缴费进度部分 */
.payment-progress-section {
  background-color: white;
  border-radius: var(--border-radius);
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
  color: var(--color-text);
  margin: 0;
}

.progress-percentage {
  font-size: 1.125rem;
  font-weight: 600;
  color: #1976d2 !important;
}

.progress-bar-container {
  height: 12px !important;
  background-color: #e0e0e0 !important;
  border-radius: 6px !important;
  overflow: hidden !important;
  margin-bottom: 1rem !important;
  width: 100% !important;
  position: relative !important;
}

.progress-bar {
  height: 100% !important;
  background-color: #1976d2 !important;
  border-radius: 6px !important;
  transition: width 0.5s ease !important;
  min-width: 2px !important;
  display: block !important;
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
  color: var(--color-text-secondary);
  margin-bottom: 0.25rem;
}

.stat-value {
  font-size: 1.125rem;
  font-weight: 500;
  color: var(--color-text);
}

/* 操作按钮区域 */
.action-buttons-section {
  background-color: white;
  border-radius: var(--border-radius);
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
  background-color: #1976d2 !important;
  color: white !important;
}

.action-button.primary:hover {
  background-color: #1565c0 !important;
}

.action-button.success {
  background-color: var(--color-success);
  color: white;
}

.action-button.success:hover {
  background-color: #388e3c;
}

.action-button.info {
  background-color: var(--color-info);
  color: white;
}

.action-button.info:hover {
  background-color: #1976d2;
}

.action-button.default {
  background-color: #f5f5f5 !important;
  color: #333333 !important;
  border: 1px solid #e0e0e0 !important;
}

.action-button.default:hover {
  background-color: #e0e0e0 !important;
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
  color: var(--color-text);
  text-decoration: none;
  transition: all 0.2s ease;
}

.dropdown-item:hover {
  background-color: var(--color-gray-light);
}

/* 搜索筛选区域 */
.search-filter-section {
  background-color: white;
  border-radius: var(--border-radius);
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

.date-range-container {
  display: flex;
  gap: 0.5rem;
}

.date-part {
  flex: 1;
}

.search-input, .filter-select, .sort-select {
  width: 100%;
  padding: 0.5rem 1rem;
  border: 1px solid var(--color-border);
  border-radius: 4px;
  font-size: 0.875rem;
  transition: all 0.2s ease;
}

.search-input:focus, .filter-select:focus, .sort-select:focus {
  border-color: var(--color-primary);
  outline: none;
  box-shadow: 0 0 0 2px rgba(25, 118, 210, 0.1);
}

.search-icon {
  position: absolute;
  right: 0.75rem;
  top: 50%;
  transform: translateY(-50%);
  color: var(--color-gray);
  pointer-events: none;
}

/* 数据表格 */
.household-table {
  background-color: white;
  border-radius: var(--border-radius);
  overflow: hidden;
  margin-bottom: 1.5rem;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
}

.household-table table {
  width: 100%;
  border-collapse: collapse;
}

.household-table th {
  background-color: #f5f7fa;
  padding: 0.75rem 1rem;
  font-size: 0.75rem;
  font-weight: 600;
  color: var(--color-text-secondary);
  text-transform: uppercase;
  text-align: left;
  border-bottom: 1px solid var(--color-border);
}

.household-table td {
  padding: 0.75rem 1rem;
  font-size: 0.875rem;
  color: var(--color-text);
  border-bottom: 1px solid var(--color-border);
  vertical-align: middle;
}

.household-table tr:last-child td {
  border-bottom: none;
}

.household-table tr:nth-child(even) {
  background-color: #f9fafc;
}

.change-rate {
  font-weight: 500;
}

.rate-high-increase {
  color: var(--color-danger);
}

.rate-increase {
  color: #f57c00;
}

.rate-stable {
  color: var(--color-text);
}

.rate-decrease {
  color: #00897b;
}

.rate-high-decrease {
  color: #d32f2f;
}

.status-badge {
  display: inline-block;
  padding: 0.25rem 0.5rem;
  border-radius: 12px;
  font-size: 0.75rem;
  font-weight: 500;
}

.status-paid {
  background-color: var(--color-success-light);
  color: var(--color-success);
}

.status-unpaid {
  background-color: var(--color-danger-light);
  color: var(--color-danger);
}

.table-actions {
  display: flex;
  gap: 0.5rem;
}

.table-action-btn {
  background-color: #f5f7fa !important;
  border: 1px solid #e0e0e0 !important;
  color: #333333 !important;
  font-size: 0.875rem !important;
  font-weight: 500 !important;
  cursor: pointer !important;
  padding: 0.375rem 0.75rem !important;
  border-radius: 4px !important;
  display: inline-flex !important;
  align-items: center !important;
  transition: all 0.2s ease !important;
  box-shadow: 0 1px 2px rgba(0, 0, 0, 0.05) !important;
}

.table-action-btn:hover {
  background-color: white !important;
  border-color: #1976d2 !important;
  color: #1976d2 !important;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1) !important;
  transform: translateY(-1px) !important;
}

.record-btn {
  background-color: #e8f5e9 !important;
  border-color: #4caf50 !important;
  color: #4caf50 !important;
}

.record-btn:hover {
  background-color: #4caf50 !important;
  color: white !important;
}

.receipt-btn {
  background-color: var(--color-info-light);
  border-color: var(--color-info);
  color: var(--color-info);
}

.receipt-btn:hover {
  background-color: var(--color-info);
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
  color: var(--color-gray);
}

/* 分页 */
.pagination {
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 1.5rem;
}

.page-btn {
  background-color: white !important;
  border: 1px solid #e0e0e0 !important;
  padding: 0.375rem 0.75rem !important;
  font-size: 0.875rem !important;
  color: #333333 !important;
  cursor: pointer !important;
  transition: all 0.2s ease !important;
  display: inline-flex !important;
  align-items: center !important;
}

.page-btn.prev {
  border-radius: 4px 0 0 4px;
}

.page-btn.next {
  border-radius: 0 4px 4px 0;
}

.page-btn:disabled {
  background-color: #f5f5f5 !important;
  color: #9e9e9e !important;
  cursor: not-allowed !important;
  opacity: 0.6 !important;
}

.page-numbers {
  display: flex;
}

.page-number {
  background-color: white !important;
  border: 1px solid #e0e0e0 !important;
  border-left: none !important;
  padding: 0.375rem 0.75rem !important;
  font-size: 0.875rem !important;
  color: #333333 !important;
  cursor: pointer !important;
  transition: all 0.2s ease !important;
  display: inline-flex !important;
  align-items: center !important;
  justify-content: center !important;
  min-width: 36px !important;
}

.page-number.active {
  background-color: #1976d2 !important;
  color: white !important;
  border-color: #1976d2 !important;
}

.page-info {
  margin-left: 1rem;
  font-size: 0.875rem;
  color: var(--color-text-secondary);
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
  border-radius: var(--border-radius);
  width: 95%;
  max-width: 600px;
  max-height: 90vh;
  overflow-y: auto;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.15);
}

.household-modal {
  max-width: 800px;
}

.modal-header {
  padding: 1rem 1.5rem;
  border-bottom: 1px solid var(--color-border);
  display: flex;
  justify-content: space-between;
  align-items: center;
  position: sticky;
  top: 0;
  background-color: white;
  z-index: 10;
}

.modal-title {
  font-size: 1.125rem;
  font-weight: 600;
  color: var(--color-text);
  margin: 0;
}

.modal-close {
  background: none;
  border: none;
  font-size: 1.5rem;
  color: var(--color-text-secondary);
  cursor: pointer;
}

.modal-body {
  padding: 1.5rem;
}

.modal-footer {
  padding: 1rem 1.5rem !important;
  border-top: 1px solid #e0e0e0 !important;
  display: flex !important;
  justify-content: flex-end !important;
  gap: 0.75rem !important;
  position: sticky !important;
  bottom: 0 !important;
  background-color: white !important;
  z-index: 10 !important;
}

.btn-primary {
  background-color: #1976d2 !important;
  color: white !important;
  border: none !important;
  padding: 0.5rem 1rem !important;
  border-radius: 4px !important;
  font-size: 0.875rem !important;
  font-weight: 500 !important;
  cursor: pointer !important;
  transition: all 0.2s ease !important;
  display: inline-flex !important;
  align-items: center !important;
  justify-content: center !important;
  min-width: 80px !important;
}

.btn-primary:hover {
  background-color: #1565c0 !important;
}

.btn-disabled {
  background-color: var(--color-gray);
  cursor: not-allowed;
}

.btn-disabled:hover {
  background-color: var(--color-gray);
}

.btn-cancel {
  background-color: white !important;
  color: #333333 !important;
  border: 1px solid #e0e0e0 !important;
  padding: 0.5rem 1rem !important;
  border-radius: 4px !important;
  font-size: 0.875rem !important;
  font-weight: 500 !important;
  cursor: pointer !important;
  transition: all 0.2s ease !important;
  display: inline-flex !important;
  align-items: center !important;
  justify-content: center !important;
  min-width: 80px !important;
}

.btn-cancel:hover {
  background-color: #f5f5f5 !important;
}

.btn-link {
  background: none;
  border: none;
  color: var(--color-primary);
  cursor: pointer;
  padding: 0;
  text-decoration: none;
}

.btn-link:hover {
  text-decoration: underline;
}

.btn-select {
  background-color: var(--color-primary);
  color: white;
  border: none;
  padding: 0.5rem 1rem;
  border-radius: 0 4px 4px 0;
  font-size: 0.875rem;
  cursor: pointer;
  transition: all 0.2s ease;
}

.btn-select:hover {
  background-color: var(--color-primary-dark);
}

.input-field {
  width: 100%;
  padding: 0.5rem 0.75rem;
  border: 1px solid var(--color-border);
  border-radius: 4px;
  font-size: 0.875rem;
  transition: all 0.2s ease;
}

.input-field:focus {
  border-color: var(--color-primary);
  outline: none;
  box-shadow: 0 0 0 2px rgba(25, 118, 210, 0.1);
}

.input-field:disabled {
  background-color: var(--color-gray-light);
  cursor: not-allowed;
}

.upload-area {
  border: 2px dashed var(--color-border);
  border-radius: var(--border-radius);
  padding: 2rem;
  text-align: center;
  transition: all 0.2s ease;
}

.upload-active {
  border-color: var(--color-primary);
  background-color: var(--color-primary-lighter);
}

/* 缴费弹窗 */
.payment-info {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 1rem;
  margin-bottom: 1.5rem;
  padding: 1rem;
  background-color: #f9fafc;
  border-radius: var(--border-radius);
}

.info-item {
  display: flex;
  flex-direction: column;
}

.info-label {
  font-size: 0.75rem;
  color: var(--color-text-secondary);
  margin-bottom: 0.25rem;
}

.info-value {
  font-size: 0.875rem;
  font-weight: 500;
  color: var(--color-text);
}

.info-value.highlight {
  color: var(--color-primary);
  font-size: 1.125rem;
}

.payment-method {
  margin-bottom: 1.5rem;
}

.method-title, .date-title, .remark-title {
  font-size: 0.875rem;
  font-weight: 500;
  color: var(--color-text);
  margin-bottom: 0.75rem;
}

.method-options {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(120px, 1fr));
  gap: 0.75rem;
}

.method-option {
  border: 1px solid var(--color-border);
  border-radius: var(--border-radius);
  padding: 0.75rem;
  text-align: center;
  cursor: pointer;
  transition: all 0.2s ease;
}

.method-option:hover {
  border-color: var(--color-primary);
  background-color: var(--color-primary-lighter);
}

.method-option.active {
  border-color: var(--color-primary);
  background-color: var(--color-primary-lighter);
}

.method-icon {
  font-size: 1.25rem;
  margin-bottom: 0.5rem;
}

.method-name {
  font-size: 0.875rem;
  color: var(--color-text);
}

.payment-date, .payment-remark {
  margin-bottom: 1.5rem;
}

/* 户主详情弹窗 */
.household-info {
  margin-bottom: 1.5rem;
  padding: 1rem;
  background-color: #f9fafc;
  border-radius: var(--border-radius);
}

.info-row {
  display: flex;
  margin-bottom: 0.75rem;
}

.info-row:last-child {
  margin-bottom: 0;
}

.info-row .info-item {
  flex: 1;
}

.info-row .info-item.full-width {
  flex: 2;
}

.usage-history, .payment-history {
  margin-bottom: 1.5rem;
}

.history-title {
  font-size: 1rem;
  font-weight: 500;
  color: var(--color-text);
  margin-bottom: 1rem;
}

.history-chart {
  display: flex;
  align-items: flex-end;
  justify-content: space-between;
  height: 170px;
  padding-bottom: 5px;
}

.history-bar {
  width: 10%;
  background-color: var(--color-primary);
  border-radius: 4px 4px 0 0;
  position: relative;
  min-height: 4px;
  transition: height 0.5s ease;
}

.history-labels {
  display: flex;
  justify-content: space-between;
  margin-top: 0.5rem;
}

.history-table {
  overflow-x: auto;
}

.history-table table {
  width: 100%;
  border-collapse: collapse;
}

.history-table th {
  background-color: #f5f7fa;
  padding: 0.5rem 0.75rem;
  font-size: 0.75rem;
  font-weight: 600;
  color: var(--color-text-secondary);
  text-align: left;
  border-bottom: 1px solid var(--color-border);
}

.history-table td {
  padding: 0.5rem 0.75rem;
  font-size: 0.75rem;
  color: var(--color-text);
  border-bottom: 1px solid var(--color-border);
}

/* 响应式调整 */
@media (max-width: 768px) {
  .overview-cards {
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
