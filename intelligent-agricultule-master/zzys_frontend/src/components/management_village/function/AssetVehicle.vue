<template>
  <div class="management-container">
    <div class="page-header">
      <h2 class="page-title">车辆登记</h2>
      <div class="header-actions">
        <button class="btn-primary" @click="showAddVehicleModal = true">新增车辆</button>
      </div>
    </div>

    <div class="stats-grid">
      <div class="stat-card">
        <div class="stat-icon" style="background:#e3f2fd;">🚗</div>
        <div class="stat-content">
          <div class="stat-value">{{ vehicleStats.totalCount }}</div>
          <div class="stat-label">车辆总数</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background:#f3e5f5;">🚜</div>
        <div class="stat-content">
          <div class="stat-value">{{ vehicleStats.agriculturalCount }}</div>
          <div class="stat-label">农用车辆</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background:#e8f5e9;">💰</div>
        <div class="stat-content">
          <div class="stat-value">{{ vehicleStats.totalValue }}</div>
          <div class="stat-label">总资产价值(万)</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background:#fff3e0;">📅</div>
        <div class="stat-content">
          <div class="stat-value">{{ vehicleStats.newCount }}</div>
          <div class="stat-label">近一年新增</div>
        </div>
      </div>
    </div>

    <div class="search-bar">
      <div class="search-item">
        <label>车牌号：</label>
        <input v-model="searchForm.plateNumber" placeholder="请输入车牌号" />
      </div>
      <div class="search-item">
        <label>所有人：</label>
        <input v-model="searchForm.owner" placeholder="请输入所有人" />
      </div>
      <div class="search-item">
        <label>类型：</label>
        <select v-model="searchForm.type">
          <option value="">全部</option>
          <option value="小型轿车">小型轿车</option>
          <option value="SUV">SUV</option>
          <option value="面包车">面包车</option>
          <option value="货车">货车</option>
          <option value="拖拉机">拖拉机</option>
          <option value="收割机">收割机</option>
          <option value="其他农机">其他农机</option>
          <option value="其他">其他</option>
        </select>
      </div>
      <div class="search-item">
        <label>所有权：</label>
        <select v-model="searchForm.ownership">
          <option value="">全部</option>
          <option value="个人">个人</option>
          <option value="集体">集体</option>
          <option value="其他">其他</option>
        </select>
      </div>
      <button @click="handleSearch" class="btn-search">查询</button>
      <button @click="handleReset" class="btn-reset">重置</button>
    </div>

    <div class="table-container">
      <table class="data-table">
        <thead>
          <tr>
            <th>ID</th>
            <th>车牌号</th>
            <th>品牌型号</th>
            <th>类型</th>
            <th>所有人</th>
            <th>所有权</th>
            <th>购置日期</th>
            <th>估值(万)</th>
            <th>状态</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="item in tableData" :key="item.id">
            <td>{{ item.id }}</td>
            <td>{{ item.plateNumber || '无牌照' }}</td>
            <td>{{ item.brand }} {{ item.model }}</td>
            <td>{{ item.type }}</td>
            <td>{{ item.owner }}</td>
            <td>{{ item.ownership }}</td>
            <td>{{ item.purchaseDate }}</td>
            <td>{{ item.value }}</td>
            <td>{{ item.status }}</td>
            <td class="action-cell">
              <button @click="editVehicle(item)" class="btn-link">编辑</button>
              <button @click="viewVehicleDetail(item)" class="btn-link">查看</button>
              <button @click="confirmDeleteVehicle(item)" class="btn-link danger">删除</button>
            </td>
          </tr>
          <tr v-if="!loading && tableData.length === 0">
            <td colspan="10" class="empty-cell">暂无数据</td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="pagination">
      <span>共 {{ total }} 条记录</span>
      <div class="pagination-controls">
        <button @click="prevPage" :disabled="currentPage === 1">上一页</button>
        <span>第 {{ currentPage }} / {{ totalPages }} 页</span>
        <button @click="nextPage" :disabled="currentPage === totalPages">下一页</button>
      </div>
    </div>

    <!-- 车辆详情模态框 -->
    <div class="modal" v-if="showDetailModal">
      <div class="modal-content detail-modal">
        <div class="modal-header">
          <h3>车辆详情</h3>
          <button class="close-btn" @click="showDetailModal = false">×</button>
        </div>
        <div class="modal-body">
          <div class="vehicle-detail" v-if="selectedVehicle">
            <div class="detail-header">
              <h2 class="detail-title">{{ selectedVehicle.plateNumber || '无牌照' }}</h2>
              <div class="detail-type">{{ selectedVehicle.type }}</div>
            </div>
            
            <div class="detail-info">
              <div class="detail-section">
                <h4>基本信息</h4>
                <div class="info-grid">
                  <div class="info-item">
                    <div class="info-label">品牌</div>
                    <div class="info-value">{{ selectedVehicle.brand }}</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">型号</div>
                    <div class="info-value">{{ selectedVehicle.model }}</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">所有人</div>
                    <div class="info-value">{{ selectedVehicle.owner }}</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">联系电话</div>
                    <div class="info-value">{{ selectedVehicle.phone }}</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">所有权</div>
                    <div class="info-value">{{ selectedVehicle.ownership }}</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">购置日期</div>
                    <div class="info-value">{{ selectedVehicle.purchaseDate }}</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">评估价值</div>
                    <div class="info-value">{{ selectedVehicle.value }}万元</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">使用状态</div>
                    <div class="info-value">{{ selectedVehicle.status }}</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <div class="modal-footer">
          <button class="btn-cancel" @click="showDetailModal = false">关闭</button>
        </div>
      </div>
    </div>

    <!-- 新增/编辑车辆模态框 -->
    <div class="modal" v-if="showAddVehicleModal || showEditModal">
      <div class="modal-content edit-modal">
        <div class="modal-header">
          <h3>{{ showAddVehicleModal ? '新增车辆' : '编辑车辆' }}</h3>
          <button class="close-btn" @click="closeEditModal">×</button>
        </div>
        <div class="modal-body">
          <form @submit.prevent="saveVehicle">
            <div class="form-row">
              <div class="form-item">
                <label>车牌号 <span class="required">*</span></label>
                <input v-model="vehicleForm.plateNumber" required />
              </div>
              <div class="form-item">
                <label>品牌 <span class="required">*</span></label>
                <input v-model="vehicleForm.brand" required />
              </div>
            </div>
            <div class="form-row">
              <div class="form-item">
                <label>型号 <span class="required">*</span></label>
                <input v-model="vehicleForm.model" required />
              </div>
              <div class="form-item">
                <label>类型 <span class="required">*</span></label>
                <select v-model="vehicleForm.type" required>
                  <option value="">请选择</option>
                  <option value="小型轿车">小型轿车</option>
                  <option value="SUV">SUV</option>
                  <option value="面包车">面包车</option>
                  <option value="货车">货车</option>
                  <option value="拖拉机">拖拉机</option>
                  <option value="收割机">收割机</option>
                  <option value="其他农机">其他农机</option>
                  <option value="其他">其他</option>
                </select>
              </div>
            </div>
            <div class="form-row">
              <div class="form-item">
                <label>所有人 <span class="required">*</span></label>
                <input v-model="vehicleForm.owner" required />
              </div>
              <div class="form-item">
                <label>联系电话</label>
                <input v-model="vehicleForm.phone" />
              </div>
            </div>
            <div class="form-row">
              <div class="form-item">
                <label>所有权 <span class="required">*</span></label>
                <select v-model="vehicleForm.ownership" required>
                  <option value="">请选择</option>
                  <option value="个人">个人</option>
                  <option value="集体">集体</option>
                  <option value="其他">其他</option>
                </select>
              </div>
              <div class="form-item">
                <label>购置日期 <span class="required">*</span></label>
                <input v-model="vehicleForm.purchaseDate" type="date" required />
              </div>
            </div>
            <div class="form-row">
              <div class="form-item">
                <label>评估价值(万元) <span class="required">*</span></label>
                <input v-model="vehicleForm.value" type="number" step="0.01" required />
              </div>
              <div class="form-item">
                <label>使用状态 <span class="required">*</span></label>
                <select v-model="vehicleForm.status" required>
                  <option value="">请选择</option>
                  <option value="正常使用">正常使用</option>
                  <option value="维修中">维修中</option>
                  <option value="停用">停用</option>
                  <option value="报废">报废</option>
                </select>
              </div>
            </div>
            <div class="form-row">
              <div class="form-item full">
                <label>备注</label>
                <textarea v-model="vehicleForm.remarks" rows="3"></textarea>
              </div>
            </div>
          </form>
        </div>
        <div class="modal-footer">
          <button type="button" class="btn-cancel" @click="closeEditModal">取消</button>
          <button type="button" class="btn-primary" @click="saveVehicle">保存</button>
        </div>
      </div>
    </div>

    <!-- 删除确认模态框 -->
    <div class="modal" v-if="showDeleteModal">
      <div class="modal-content delete-modal">
        <div class="modal-header">
          <h3>确认删除</h3>
          <button class="close-btn" @click="showDeleteModal = false">×</button>
        </div>
        <div class="modal-body">
          <p>确定要删除这辆车吗？此操作不可撤销。</p>
        </div>
        <div class="modal-footer">
          <button class="btn-cancel" @click="showDeleteModal = false">取消</button>
          <button class="btn-primary" @click="deleteVehicle">确认删除</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import vehicleAPI from '@/api/village-management/vehicle'
import { useUserStore } from '@/store/user';

const userStore = useUserStore();

// 表格数据
const tableData = ref([]);
const loading = ref(false);
const total = ref(0);
const currentPage = ref(1);
const pageSize = ref(10);

// 搜索表单
const searchForm = ref({
  plateNumber: '',
  owner: '',
  type: '',
  ownership: ''
});

// 计算总页数
const totalPages = computed(() => Math.ceil(total.value / pageSize.value));

// 车辆统计数据
const vehicleStats = ref({
  totalCount: 0,
  countTrend: 0,
  agriculturalCount: 0,
  agriculturalRate: 0,
  totalValue: 0,
  newCount: 0
});

// 模态框状态
const showDetailModal = ref(false);
const showAddVehicleModal = ref(false);
const showEditModal = ref(false);
const showDeleteModal = ref(false);

// 选中的车辆
const selectedVehicle = ref(null);

// 车辆表单
const vehicleForm = ref({
  plateNumber: '',
  brand: '',
  model: '',
  type: '',
  owner: '',
  phone: '',
  ownership: '',
  purchaseDate: '',
  value: 0,
  status: '正常使用',
  remarks: ''
});

// 搜索处理
const handleSearch = () => {
  currentPage.value = 1;
  loadVehicles();
};

// 重置搜索
const handleReset = () => {
  searchForm.value = {
    plateNumber: '',
    owner: '',
    type: '',
    ownership: ''
  };
  currentPage.value = 1;
  loadVehicles();
};

// 分页处理
const prevPage = () => {
  if (currentPage.value > 1) {
    currentPage.value--;
    loadVehicles();
  }
};

const nextPage = () => {
  if (currentPage.value < totalPages.value) {
    currentPage.value++;
    loadVehicles();
  }
};

// 加载车辆数据
const loadVehicles = async () => {
  try {
    loading.value = true;
    const params = {
      page: currentPage.value,
      pageSize: pageSize.value,
      ...searchForm.value,
      villageId: userStore.user?.villageId // 添加 villageId 参数
    };
    const res = await vehicleAPI.getVehicles(params);
    const data = res.data?.data || res.data || res;
    if (data && Array.isArray(data.records)) {
      tableData.value = data.records;
      total.value = data.total || 0;
    } else {
      tableData.value = [];
      total.value = 0;
    }
    await updateStats();
  } catch (e) {
    console.error('加载车辆失败', e);
    tableData.value = [];
    total.value = 0;
  } finally {
    loading.value = false;
  }
};

// 更新统计数据
const updateStats = async () => {
  try {
    const res = await vehicleAPI.getVehicleStatistics({
      villageId: userStore.user?.villageId
    });
    const data = res.data?.data || res.data || res;
    if (data) {
      vehicleStats.value = {
        totalCount: data.totalCount ?? 0,
        countTrend: data.countTrend ?? 0,
        agriculturalCount: data.agriculturalCount ?? 0,
        agriculturalRate: data.agriculturalRate ?? 0,
        totalValue: data.totalValue ?? 0,
        newCount: data.newCount ?? 0
      };
    } else {
      // 如果响应数据为空，重置为0
      vehicleStats.value = {
        totalCount: 0,
        countTrend: 0,
        agriculturalCount: 0,
        agriculturalRate: 0,
        totalValue: 0,
        newCount: 0
      };
    }
  } catch (e) {
    console.error('统计加载失败', e);
    // 发生错误时重置为0
    vehicleStats.value = {
      totalCount: 0,
      countTrend: 0,
      agriculturalCount: 0,
      agriculturalRate: 0,
      totalValue: 0,
      newCount: 0
    };
  }
};

// 查看车辆详情
const viewVehicleDetail = (vehicle) => {
  selectedVehicle.value = vehicle;
  showDetailModal.value = true;
};

// 编辑车辆
const editVehicle = (vehicle) => {
  selectedVehicle.value = vehicle;
  vehicleForm.value = { ...vehicle };
  showEditModal.value = true;
};

// 确认删除车辆
const confirmDeleteVehicle = (vehicle) => {
  selectedVehicle.value = vehicle;
  showDeleteModal.value = true;
};

// 删除车辆
const deleteVehicle = async () => {
  try {
    await vehicleAPI.deleteVehicle(selectedVehicle.value.id);
    showDeleteModal.value = false;
    selectedVehicle.value = null;
    await loadVehicles();
    alert('删除成功');
  } catch (e) {
    console.error('删除失败', e);
    alert('删除失败');
  }
};

// 保存车辆
const saveVehicle = async () => {
  try {
    // 表单验证
    if (!vehicleForm.value.brand || !vehicleForm.value.brand.trim()) {
      alert('品牌不能为空');
      return;
    }
    if (!vehicleForm.value.model || !vehicleForm.value.model.trim()) {
      alert('型号不能为空');
      return;
    }
    if (!vehicleForm.value.owner || !vehicleForm.value.owner.trim()) {
      alert('所有人不能为空');
      return;
    }
    if (!vehicleForm.value.value || vehicleForm.value.value <= 0) {
      alert('评估价值必须大于0');
      return;
    }
    
    // 新增时自动设置 villageId
    if (showAddVehicleModal.value) {
      vehicleForm.value.villageId = userStore.user?.villageId;
      await vehicleAPI.createVehicle(vehicleForm.value);
      alert('新增成功');
    } else {
      // 编辑模式，确保有选中的车辆
      if (!selectedVehicle.value || !selectedVehicle.value.id) {
        alert('编辑失败：未找到要编辑的车辆');
        return;
      }
      await vehicleAPI.updateVehicle(selectedVehicle.value.id, vehicleForm.value);
      alert('更新成功');
    }
    closeEditModal();
    await loadVehicles();
  } catch (e) {
    console.error('保存失败', e);
    alert('保存失败');
  }
};

// 关闭编辑模态框
const closeEditModal = () => {
  showAddVehicleModal.value = false;
  showEditModal.value = false;
  selectedVehicle.value = null;
  vehicleForm.value = {
    plateNumber: '',
    brand: '',
    model: '',
    type: '',
    owner: '',
    phone: '',
    ownership: '',
    purchaseDate: '',
    value: 0,
    status: '正常使用',
    remarks: ''
  };
};

onMounted(() => {
  loadVehicles();
});
</script>

<style scoped>
.management-container { padding: 20px; background: #f5f7fa; min-height: 100vh; }

.page-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
.page-title { font-size: 24px; font-weight: 600; color: #1a3a5c; margin: 0; }
.header-actions { display: flex; gap: 12px; }

.stats-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 20px; margin-bottom: 20px; }
.stat-card { background: white; padding: 20px; border-radius: 8px; box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08); display: flex; align-items: center; gap: 16px; }
.stat-icon { width: 60px; height: 60px; border-radius: 8px; display: flex; align-items: center; justify-content: center; font-size: 24px; }
.stat-content { flex: 1; }
.stat-value { font-size: 28px; font-weight: 600; color: #1a3a5c; margin: 0; }
.stat-label { font-size: 14px; color: #666; margin: 4px 0 0 0; }

.search-bar {
  display: flex;
  flex-wrap: wrap;
  gap: 16px;
  padding: 20px;
  background: white;
  border-radius: 4px;
  margin-bottom: 20px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}
.search-item { display: flex; align-items: center; gap: 8px; }
.search-item label { font-size: 14px; color: #333; white-space: nowrap; }
.search-item input, .search-item select { padding: 6px 12px; border: 1px solid #dcdfe6; border-radius: 4px; font-size: 14px; width: 180px; }

.table-container { background: white; border-radius: 4px; overflow-x: auto; box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08); }
.data-table { width: 100%; border-collapse: collapse; min-width: 1200px; }
.data-table thead { background: #2c5282; color: white; }
.data-table th { padding: 14px 12px; text-align: center; font-weight: 500; font-size: 14px; }
.data-table td { padding: 12px; text-align: center; border-bottom: 1px solid #ebeef5; font-size: 14px; color: #333; }
.data-table tbody tr:hover { background: #f5f7fa; }

.action-cell { display: flex; gap: 8px; justify-content: center; }
.status-active { color: #67c23a; background: #f0f9ff; padding: 2px 8px; border-radius: 3px; font-size: 12px; }
.status-away { color: #e6a23c; background: #fdf6ec; padding: 2px 8px; border-radius: 3px; font-size: 12px; }
.status-inactive { color: #909399; background: #f4f4f5; padding: 2px 8px; border-radius: 3px; font-size: 12px; }

.pagination { display: flex; justify-content: space-between; align-items: center; padding: 16px 20px; background: white; margin-top: 20px; border-radius: 4px; box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08); }
.pagination-controls { display: flex; gap: 12px; align-items: center; }

.btn-primary { display: flex; align-items: center; gap: 6px; padding: 8px 16px; background: #2c5282; color: white; border: none; border-radius: 4px; cursor: pointer; font-size: 14px; transition: background 0.3s; }
.btn-primary:hover { background: #1e3a5f; }
.btn-search { padding: 6px 20px; background: #2c5282; color: white; border: none; border-radius: 4px; cursor: pointer; font-size: 14px; }
.btn-search:hover { background: #1e3a5f; }
.btn-reset { padding: 6px 20px; background: white; color: #333; border: 1px solid #dcdfe6; border-radius: 4px; cursor: pointer; font-size: 14px; }
.btn-reset:hover { background: #f5f7fa; }
.btn-link { background: none; border: none; color: #2c5282; cursor: pointer; font-size: 14px; text-decoration: underline; }
.btn-link:hover { color: #1e3a5f; }
.btn-link.danger { color: #f56c6c; }
.btn-link.danger:hover { color: #d9534f; }

.modal { position: fixed; top: 0; left: 0; right: 0; bottom: 0; background: rgba(0,0,0,0.5); display: flex; align-items: center; justify-content: center; z-index: 1000; }
.modal-content { background: white; border-radius: 8px; width: 90%; max-width: 800px; max-height: 90vh; overflow: auto; box-shadow: 0 4px 12px rgba(0,0,0,0.15); }
.modal-header { display: flex; justify-content: space-between; align-items: center; padding: 20px 24px; border-bottom: 1px solid #ebeef5; }
.modal-header h3 { margin: 0; font-size: 18px; color: #1a3a5c; }
.close-btn { background: none; border: none; cursor: pointer; color: #909399; padding: 4px; display: flex; align-items: center; }
.close-btn:hover { color: #333; }
.modal-body { padding: 24px; }
.form-row { display: flex; gap: 20px; margin-bottom: 20px; }
.form-item { flex: 1; display: flex; flex-direction: column; gap: 8px; }
.form-item.full { flex: 1 1 100%; }
.form-item label { font-size: 14px; color: #333; font-weight: 500; }
.required { color: #f56c6c; margin-right: 4px; }
.form-item input, .form-item select, .form-item textarea { padding: 8px 12px; border: 1px solid #dcdfe6; border-radius: 4px; font-size: 14px; font-family: inherit; }
.form-item input:focus, .form-item select:focus, .form-item textarea:focus { outline: none; border-color: #2c5282; }
.modal-footer { display: flex; justify-content: flex-end; gap: 12px; padding: 16px 24px; border-top: 1px solid #ebeef5; }
.btn-cancel { padding: 8px 20px; background: white; color: #333; border: 1px solid #dcdfe6; border-radius: 4px; cursor: pointer; font-size: 14px; }
.btn-cancel:hover { background: #f5f7fa; }

.detail-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
.detail-title { font-size: 24px; color: #1a3a5c; margin: 0; }
.detail-type { background: #2c5282; color: white; padding: 4px 12px; border-radius: 4px; font-size: 14px; }
.detail-section { margin-bottom: 20px; }
.detail-section h4 { font-size: 16px; color: #1a3a5c; margin: 0 0 12px 0; }
.info-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 16px; }
.info-item { display: flex; flex-direction: column; gap: 4px; }
.info-label { font-size: 14px; color: #666; font-weight: 500; }
.info-value { font-size: 14px; color: #333; }

@media (max-width: 768px) {
  .form-row { flex-direction: column; }
}
</style>