<template>
  <div class="farmland-management">
    <!-- 操作栏 -->
    <div class="action-bar">
      <el-button type="primary" @click="showAddDialog = true">
        <el-icon><Plus /></el-icon>
        添加农田
      </el-button>
      <el-button @click="refreshData">
        <el-icon><Refresh /></el-icon>
        刷新
      </el-button>
      <div class="search-bar">
        <el-input
          v-model="searchForm.ownerName"
          placeholder="请输入农户姓名"
          style="width: 200px; margin-right: 10px;"
        />
        <el-select
          v-model="searchForm.status"
          placeholder="选择状态"
          style="width: 120px; margin-right: 10px;"
          clearable
        >
          <el-option label="全部" value="" />
          <el-option label="活跃" value="active" />
          <el-option label="停用" value="inactive" />
        </el-select>
        <el-button type="primary" @click="searchFarmlands">搜索</el-button>
      </div>
    </div>

    <!-- 农田列表 -->
    <el-table
      :data="farmlandList"
      v-loading="loading"
      stripe
      style="width: 100%"
    >
      <el-table-column prop="farmlandCode" label="农田编码" width="120" />
      <el-table-column prop="ownerName" label="农户姓名" width="100" />
      <el-table-column prop="ownerPhone" label="联系电话" width="120" />
      <el-table-column prop="location" label="农田位置" width="200" />
      <el-table-column prop="area" label="面积(亩)" width="100" align="right" />
      <el-table-column prop="soilType" label="土壤类型" width="100" />
      <el-table-column prop="irrigationType" label="灌溉方式" width="100" />
      <el-table-column prop="status" label="状态" width="80">
        <template #default="scope">
          <el-tag :type="scope.row.status === 'active' ? 'success' : 'info'">
            {{ scope.row.status === 'active' ? '活跃' : '停用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200" fixed="right">
        <template #default="scope">
          <el-button size="small" @click="editFarmland(scope.row)">编辑</el-button>
          <el-button size="small" type="primary" @click="viewDetails(scope.row)">详情</el-button>
          <el-button size="small" type="danger" @click="deleteFarmland(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <div class="pagination">
      <el-pagination
        v-model:current-page="pagination.currentPage"
        v-model:page-size="pagination.pageSize"
        :page-sizes="[10, 20, 50, 100]"
        :total="pagination.total"
        layout="total, sizes, prev, pager, next, jumper"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
      />
    </div>

    <!-- 添加/编辑农田对话框 -->
    <el-dialog
      v-model="showAddDialog"
      :title="isEdit ? '编辑农田' : '添加农田'"
      width="600px"
    >
      <el-form
        ref="farmlandFormRef"
        :model="farmlandForm"
        :rules="farmlandRules"
        label-width="100px"
      >
        <el-form-item label="农田编码" prop="farmlandCode">
          <el-input v-model="farmlandForm.farmlandCode" placeholder="请输入农田编码" />
        </el-form-item>
        <el-form-item label="农户姓名" prop="ownerName">
          <el-input v-model="farmlandForm.ownerName" placeholder="请输入农户姓名" />
        </el-form-item>
        <el-form-item label="联系电话" prop="ownerPhone">
          <el-input v-model="farmlandForm.ownerPhone" placeholder="请输入联系电话" />
        </el-form-item>
        <el-form-item label="农田位置" prop="location">
          <el-input v-model="farmlandForm.location" placeholder="请输入农田位置" />
        </el-form-item>
        <el-form-item label="农田面积" prop="area">
          <el-input-number
            v-model="farmlandForm.area"
            :precision="2"
            :min="0"
            placeholder="请输入农田面积"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="土壤类型" prop="soilType">
          <el-select v-model="farmlandForm.soilType" placeholder="请选择土壤类型" style="width: 100%">
            <el-option label="壤土" value="壤土" />
            <el-option label="沙土" value="沙土" />
            <el-option label="黏土" value="黏土" />
            <el-option label="砂壤土" value="砂壤土" />
          </el-select>
        </el-form-item>
        <el-form-item label="灌溉方式" prop="irrigationType">
          <el-select v-model="farmlandForm.irrigationType" placeholder="请选择灌溉方式" style="width: 100%">
            <el-option label="滴灌" value="滴灌" />
            <el-option label="喷灌" value="喷灌" />
            <el-option label="沟灌" value="沟灌" />
            <el-option label="漫灌" value="漫灌" />
          </el-select>
        </el-form-item>
        <el-form-item label="GPS坐标" prop="coordinates">
          <el-input v-model="farmlandForm.coordinates" placeholder="请输入GPS坐标" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="farmlandForm.status">
            <el-radio label="active">活跃</el-radio>
            <el-radio label="inactive">停用</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showAddDialog = false">取消</el-button>
        <el-button type="primary" @click="saveFarmland">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Refresh } from '@element-plus/icons-vue'
import { agriculturalApi } from '@/api/agricultural'

export default {
  name: 'FarmlandManagement',
  components: {
    Plus,
    Refresh
  },
  setup() {
    const loading = ref(false)
    const farmlandList = ref([])
    const showAddDialog = ref(false)
    const isEdit = ref(false)
    const farmlandFormRef = ref()

    // 搜索表单
    const searchForm = reactive({
      ownerName: '',
      status: ''
    })

    // 分页
    const pagination = reactive({
      currentPage: 1,
      pageSize: 10,
      total: 0
    })

    // 农田表单
    const farmlandForm = reactive({
      id: null,
      farmlandCode: '',
      ownerName: '',
      ownerPhone: '',
      location: '',
      area: null,
      soilType: '',
      irrigationType: '',
      coordinates: '',
      status: 'active'
    })

    // 表单验证规则
    const farmlandRules = {
      farmlandCode: [
        { required: true, message: '请输入农田编码', trigger: 'blur' }
      ],
      ownerName: [
        { required: true, message: '请输入农户姓名', trigger: 'blur' }
      ],
      location: [
        { required: true, message: '请输入农田位置', trigger: 'blur' }
      ],
      area: [
        { required: true, message: '请输入农田面积', trigger: 'blur' }
      ]
    }

    // 获取农田列表
    const getFarmlandList = async () => {
      loading.value = true
      try {
        const params = {
          page: pagination.currentPage,
          size: pagination.pageSize,
          ownerName: searchForm.ownerName,
          status: searchForm.status
        }
        const response = await agriculturalApi.getFarmlands(params)
        if (response.code === 200) {
          farmlandList.value = response.data
          pagination.total = response.total || 0
        } else {
          ElMessage.error(response.message || '获取农田列表失败')
        }
      } catch (error) {
        console.error('获取农田列表失败:', error)
        ElMessage.error('获取农田列表失败')
      } finally {
        loading.value = false
      }
    }

    // 搜索农田
    const searchFarmlands = () => {
      pagination.currentPage = 1
      getFarmlandList()
    }

    // 刷新数据
    const refreshData = () => {
      getFarmlandList()
    }

    // 编辑农田
    const editFarmland = (row) => {
      isEdit.value = true
      Object.assign(farmlandForm, row)
      showAddDialog.value = true
    }

    // 查看详情
    const viewDetails = (row) => {
      ElMessage.info('查看详情功能开发中')
    }

    // 删除农田
    const deleteFarmland = async (row) => {
      try {
        await ElMessageBox.confirm('确定要删除该农田信息吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        
        const response = await agriculturalApi.deleteFarmland(row.id)
        if (response.code === 200) {
          ElMessage.success('删除成功')
          getFarmlandList()
        } else {
          ElMessage.error(response.message || '删除失败')
        }
      } catch (error) {
        if (error !== 'cancel') {
          console.error('删除农田失败:', error)
          ElMessage.error('删除失败')
        }
      }
    }

    // 保存农田
    const saveFarmland = async () => {
      try {
        await farmlandFormRef.value.validate()
        
        const response = isEdit.value 
          ? await agriculturalApi.updateFarmland(farmlandForm)
          : await agriculturalApi.addFarmland(farmlandForm)
        
        if (response.code === 200) {
          ElMessage.success(isEdit.value ? '更新成功' : '添加成功')
          showAddDialog.value = false
          resetForm()
          getFarmlandList()
        } else {
          ElMessage.error(response.message || '保存失败')
        }
      } catch (error) {
        console.error('保存农田失败:', error)
        ElMessage.error('保存失败')
      }
    }

    // 重置表单
    const resetForm = () => {
      Object.assign(farmlandForm, {
        id: null,
        farmlandCode: '',
        ownerName: '',
        ownerPhone: '',
        location: '',
        area: null,
        soilType: '',
        irrigationType: '',
        coordinates: '',
        status: 'active'
      })
      isEdit.value = false
      farmlandFormRef.value?.resetFields()
    }

    // 分页处理
    const handleSizeChange = (val) => {
      pagination.pageSize = val
      getFarmlandList()
    }

    const handleCurrentChange = (val) => {
      pagination.currentPage = val
      getFarmlandList()
    }

    onMounted(() => {
      getFarmlandList()
    })

    return {
      loading,
      farmlandList,
      showAddDialog,
      isEdit,
      farmlandFormRef,
      searchForm,
      pagination,
      farmlandForm,
      farmlandRules,
      getFarmlandList,
      searchFarmlands,
      refreshData,
      editFarmland,
      viewDetails,
      deleteFarmland,
      saveFarmland,
      resetForm,
      handleSizeChange,
      handleCurrentChange
    }
  }
}
</script>

<style scoped>
.farmland-management {
  padding: 20px;
}

.action-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  padding: 15px;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.search-bar {
  display: flex;
  align-items: center;
}

.pagination {
  display: flex;
  justify-content: center;
  margin-top: 20px;
}
</style>
