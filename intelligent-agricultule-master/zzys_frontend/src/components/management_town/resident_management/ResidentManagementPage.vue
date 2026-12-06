<template>
  <div class="resident-management-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <h1>居民信息管理</h1>
      <p>管理下曲镇居民基本信息，支持智能查询和统计分析</p>
    </div>

    <!-- 查询区域 -->
    <div class="search-section">
      <el-card class="search-card">
        <div slot="header" class="card-header">
          <span>查询条件</span>
          <el-button type="text" @click="toggleAdvancedSearch">
            {{ showAdvancedSearch ? '收起' : '高级查询' }}
          </el-button>
        </div>
        
        <!-- 智能查询 -->
        <div class="smart-query">
          <el-input
            v-model="smartQuery"
            placeholder="请输入自然语言查询，如：查询所有男性居民、查询30岁到50岁的本科学历居民"
            @keyup.enter="handleSmartQuery"
            class="smart-input"
          >
            <el-button slot="append" icon="el-icon-search" @click="handleSmartQuery">智能查询</el-button>
          </el-input>
          <div class="query-suggestions" v-if="showSuggestions">
            <el-tag
              v-for="suggestion in querySuggestions"
              :key="suggestion"
              @click="selectSuggestion(suggestion)"
              class="suggestion-tag"
            >
              {{ suggestion }}
            </el-tag>
          </div>
        </div>

        <!-- 基础查询 -->
        <el-form :model="queryForm" :inline="true" class="query-form">
          <el-form-item label="姓名">
            <el-input v-model="queryForm.name" placeholder="请输入姓名" clearable />
          </el-form-item>
          <el-form-item label="身份证号">
            <el-input v-model="queryForm.idCardNumber" placeholder="请输入身份证号" clearable />
          </el-form-item>
          <el-form-item label="性别">
            <el-select v-model="queryForm.gender" placeholder="请选择性别" clearable>
              <el-option label="男" value="男" />
              <el-option label="女" value="女" />
            </el-select>
          </el-form-item>
          <el-form-item label="民族">
            <el-input v-model="queryForm.ethnicity" placeholder="请输入民族" clearable />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" icon="el-icon-search" @click="handleQuery">查询</el-button>
            <el-button icon="el-icon-refresh" @click="handleReset">重置</el-button>
          </el-form-item>
        </el-form>

        <!-- 高级查询 -->
        <el-form v-show="showAdvancedSearch" :model="queryForm" :inline="true" class="advanced-form">
          <el-form-item label="文化程度">
            <el-select v-model="queryForm.educationLevel" placeholder="请选择文化程度" clearable>
              <el-option label="小学" value="小学" />
              <el-option label="初中" value="初中" />
              <el-option label="高中" value="高中" />
              <el-option label="大专" value="大专" />
              <el-option label="本科" value="本科" />
              <el-option label="研究生" value="研究生" />
            </el-select>
          </el-form-item>
          <el-form-item label="婚姻状况">
            <el-select v-model="queryForm.maritalStatus" placeholder="请选择婚姻状况" clearable>
              <el-option label="未婚" value="未婚" />
              <el-option label="已婚" value="已婚" />
              <el-option label="离婚" value="离婚" />
              <el-option label="丧偶" value="丧偶" />
            </el-select>
          </el-form-item>
          <el-form-item label="职业">
            <el-input v-model="queryForm.occupation" placeholder="请输入职业" clearable />
          </el-form-item>
          <el-form-item label="住址">
            <el-input v-model="queryForm.address" placeholder="请输入住址" clearable />
          </el-form-item>
          <el-form-item label="出生日期">
            <el-date-picker
              v-model="dateRange"
              type="daterange"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              format="yyyy-MM-dd"
              value-format="yyyy-MM-dd"
            />
          </el-form-item>
        </el-form>
      </el-card>
    </div>

    <!-- 操作区域 -->
    <div class="action-section">
      <el-card>
        <div class="action-bar">
          <div class="action-left">
            <el-button type="primary" icon="el-icon-plus" @click="handleAdd">添加居民</el-button>
            <el-button type="success" icon="el-icon-upload" @click="handleImport">批量导入</el-button>
            <el-button type="warning" icon="el-icon-download" @click="handleExport">导出数据</el-button>
          </div>
          <div class="action-right">
            <el-button icon="el-icon-refresh" @click="handleRefresh">刷新</el-button>
            <el-button icon="el-icon-pie-chart" @click="showStatistics = true">统计分析</el-button>
          </div>
        </div>
      </el-card>
    </div>

    <!-- 数据表格 -->
    <div class="table-section">
      <el-card>
        <el-table
          :data="tableData"
          v-loading="loading"
          stripe
          border
          style="width: 100%"
          @selection-change="handleSelectionChange"
        >
          <el-table-column type="selection" width="55" />
          <el-table-column prop="name" label="姓名" width="100" />
          <el-table-column prop="gender" label="性别" width="80" />
          <el-table-column prop="age" label="年龄" width="80">
            <template slot-scope="scope">
              {{ calculateAge(scope.row.birthDate) }}
            </template>
          </el-table-column>
          <el-table-column prop="ethnicity" label="民族" width="80" />
          <el-table-column prop="educationLevel" label="文化程度" width="100" />
          <el-table-column prop="maritalStatus" label="婚姻状况" width="100" />
          <el-table-column prop="occupation" label="职业" width="120" />
          <el-table-column prop="address" label="住址" min-width="200" />
          <el-table-column prop="relationshipToHead" label="与户主关系" width="120" />
          <el-table-column label="操作" width="200" fixed="right">
            <template slot-scope="scope">
              <el-button size="mini" @click="handleView(scope.row)">查看</el-button>
              <el-button size="mini" type="primary" @click="handleEdit(scope.row)">编辑</el-button>
              <el-button size="mini" type="danger" @click="handleDelete(scope.row)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>

        <!-- 分页 -->
        <div class="pagination">
          <el-pagination
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
            :current-page="pagination.current"
            :page-sizes="[10, 20, 50, 100]"
            :page-size="pagination.size"
            layout="total, sizes, prev, pager, next, jumper"
            :total="pagination.total"
          />
        </div>
      </el-card>
    </div>

    <!-- 居民详情对话框 -->
    <el-dialog
      :title="dialogTitle"
      :visible.sync="dialogVisible"
      width="800px"
      :close-on-click-modal="false"
    >
      <resident-form
        v-if="dialogVisible"
        :form-data="currentResident"
        :is-edit="isEdit"
        @submit="handleSubmit"
        @cancel="dialogVisible = false"
      />
    </el-dialog>

    <!-- 统计分析对话框 -->
    <el-dialog
      title="居民统计分析"
      :visible.sync="showStatistics"
      width="1000px"
      :close-on-click-modal="false"
    >
      <resident-statistics @close="showStatistics = false" />
    </el-dialog>

    <!-- 批量导入对话框 -->
    <el-dialog
      title="批量导入居民信息"
      :visible.sync="showImportDialog"
      width="600px"
      :close-on-click-modal="false"
    >
      <resident-import @success="handleImportSuccess" @cancel="showImportDialog = false" />
    </el-dialog>
  </div>
</template>

<script>
import ResidentForm from './ResidentForm.vue'
import ResidentStatistics from './ResidentStatistics.vue'
import ResidentImport from './ResidentImport.vue'
import { getResidentPage, deleteResident, smartQueryResidents } from '@/api/resident'

export default {
  name: 'ResidentManagementPage',
  components: {
    ResidentForm,
    ResidentStatistics,
    ResidentImport
  },
  data() {
    return {
      // 查询相关
      smartQuery: '',
      showAdvancedSearch: false,
      showSuggestions: false,
      querySuggestions: [
        '查询所有男性居民',
        '查询所有女性居民',
        '查询30岁到50岁的居民',
        '查询本科学历的居民',
        '查询已婚居民',
        '查询农民职业的居民',
        '查询张庄村的居民',
        '查询汉族居民',
        '查询户主',
        '查询子女'
      ],
      queryForm: {
        name: '',
        idCardNumber: '',
        gender: '',
        ethnicity: '',
        educationLevel: '',
        maritalStatus: '',
        occupation: '',
        address: '',
        birthDateStart: '',
        birthDateEnd: ''
      },
      dateRange: [],
      
      // 表格相关
      tableData: [],
      loading: false,
      selectedRows: [],
      
      // 分页相关
      pagination: {
        current: 1,
        size: 10,
        total: 0
      },
      
      // 对话框相关
      dialogVisible: false,
      dialogTitle: '',
      isEdit: false,
      currentResident: {},
      
      // 其他
      showStatistics: false,
      showImportDialog: false
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    // 加载数据
    async loadData() {
      this.loading = true
      try {
        const params = {
          ...this.queryForm,
          current: this.pagination.current,
          size: this.pagination.size
        }
        
        if (this.dateRange && this.dateRange.length === 2) {
          params.birthDateStart = this.dateRange[0]
          params.birthDateEnd = this.dateRange[1]
        }
        
        const response = await getResidentPage(params)
        if (response.success) {
          this.tableData = response.data.records
          this.pagination.total = response.data.total
        } else {
          this.$message.error(response.message || '加载数据失败')
        }
      } catch (error) {
        console.error('加载数据失败:', error)
        this.$message.error('加载数据失败')
      } finally {
        this.loading = false
      }
    },

    // 智能查询
    async handleSmartQuery() {
      if (!this.smartQuery.trim()) {
        this.$message.warning('请输入查询语句')
        return
      }
      
      this.loading = true
      try {
        const response = await smartQueryResidents({
          query: this.smartQuery,
          current: this.pagination.current,
          size: this.pagination.size
        })
        
        if (response.success) {
          this.tableData = response.data.data || []
          this.pagination.total = response.data.total || 0
          this.$message.success('查询成功')
        } else {
          this.$message.error(response.message || '查询失败')
        }
      } catch (error) {
        console.error('智能查询失败:', error)
        this.$message.error('查询失败')
      } finally {
        this.loading = false
      }
    },

    // 选择查询建议
    selectSuggestion(suggestion) {
      this.smartQuery = suggestion
      this.showSuggestions = false
      this.handleSmartQuery()
    },

    // 普通查询
    handleQuery() {
      this.pagination.current = 1
      this.loadData()
    },

    // 重置查询
    handleReset() {
      this.queryForm = {
        name: '',
        idCardNumber: '',
        gender: '',
        ethnicity: '',
        educationLevel: '',
        maritalStatus: '',
        occupation: '',
        address: '',
        birthDateStart: '',
        birthDateEnd: ''
      }
      this.dateRange = []
      this.smartQuery = ''
      this.pagination.current = 1
      this.loadData()
    },

    // 切换高级查询
    toggleAdvancedSearch() {
      this.showAdvancedSearch = !this.showAdvancedSearch
    },

    // 添加居民
    handleAdd() {
      this.dialogTitle = '添加居民'
      this.isEdit = false
      this.currentResident = {}
      this.dialogVisible = true
    },

    // 编辑居民
    handleEdit(row) {
      this.dialogTitle = '编辑居民'
      this.isEdit = true
      this.currentResident = { ...row }
      this.dialogVisible = true
    },

    // 查看居民
    handleView(row) {
      this.dialogTitle = '查看居民详情'
      this.isEdit = false
      this.currentResident = { ...row }
      this.dialogVisible = true
    },

    // 删除居民
    async handleDelete(row) {
      try {
        await this.$confirm('确定要删除该居民信息吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        
        const response = await deleteResident(row.id)
        if (response.success) {
          this.$message.success('删除成功')
          this.loadData()
        } else {
          this.$message.error(response.message || '删除失败')
        }
      } catch (error) {
        if (error !== 'cancel') {
          console.error('删除失败:', error)
          this.$message.error('删除失败')
        }
      }
    },

    // 提交表单
    handleSubmit(data) {
      this.dialogVisible = false
      this.loadData()
    },

    // 批量导入
    handleImport() {
      this.showImportDialog = true
    },

    // 导入成功
    handleImportSuccess() {
      this.showImportDialog = false
      this.loadData()
    },

    // 导出数据
    handleExport() {
      // TODO: 实现导出功能
      this.$message.info('导出功能开发中...')
    },

    // 刷新数据
    handleRefresh() {
      this.loadData()
    },

    // 表格选择变化
    handleSelectionChange(selection) {
      this.selectedRows = selection
    },

    // 分页大小变化
    handleSizeChange(size) {
      this.pagination.size = size
      this.pagination.current = 1
      this.loadData()
    },

    // 当前页变化
    handleCurrentChange(current) {
      this.pagination.current = current
      this.loadData()
    },

    // 计算年龄
    calculateAge(birthDate) {
      if (!birthDate) return '-'
      const today = new Date()
      const birth = new Date(birthDate)
      let age = today.getFullYear() - birth.getFullYear()
      const monthDiff = today.getMonth() - birth.getMonth()
      if (monthDiff < 0 || (monthDiff === 0 && today.getDate() < birth.getDate())) {
        age--
      }
      return age
    }
  }
}
</script>

<style scoped>
.resident-management-page {
  padding: 20px;
}

.page-header {
  margin-bottom: 20px;
}

.page-header h1 {
  margin: 0 0 10px 0;
  color: #303133;
}

.page-header p {
  margin: 0;
  color: #606266;
  font-size: 14px;
}

.search-section {
  margin-bottom: 20px;
}

.search-card {
  border-radius: 8px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.smart-query {
  margin-bottom: 20px;
}

.smart-input {
  margin-bottom: 10px;
}

.query-suggestions {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.suggestion-tag {
  cursor: pointer;
  margin-right: 8px;
  margin-bottom: 8px;
}

.query-form {
  margin-bottom: 20px;
}

.advanced-form {
  border-top: 1px solid #EBEEF5;
  padding-top: 20px;
}

.action-section {
  margin-bottom: 20px;
}

.action-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.table-section {
  margin-bottom: 20px;
}

.pagination {
  margin-top: 20px;
  text-align: right;
}
</style>
