<template>
  <div class="management-container">
    <div class="page-header">
      <h2 class="page-title">养殖登记</h2>
      <div class="header-actions">
        <button @click="openAddDialog" class="btn-primary">
          <Farm :size="16" />
          新增养殖
        </button>
      </div>
    </div>

    <div class="stats-grid">
      <div class="stat-card">
        <div class="stat-icon" style="background: #e3f2fd;">
          <Farm :size="24" style="color: #2c5282;" />
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ statistics.totalFarms }}</div>
          <div class="stat-label">养殖场总数</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #f3e5f5;">
          <Users :size="24" style="color: #7b1fa2;" />
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ statistics.totalAnimals }}</div>
          <div class="stat-label">存栏总数</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #e8f5e9;">
          <TrendingUp :size="24" style="color: #388e3c;" />
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ statistics.totalValue.toLocaleString() }}</div>
          <div class="stat-label">总资产价值(万元)</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #fff3e0;">
          <Award :size="24" style="color: #f57c00;" />
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ statistics.standardFarms }}</div>
          <div class="stat-label">标准化养殖场</div>
        </div>
      </div>
    </div>

    <!-- 搜索栏 -->
    <div class="search-bar">
      <div class="search-item">
        <label>养殖场名称：</label>
        <input v-model="searchForm.name" placeholder="请输入养殖场名称" />
      </div>
      <div class="search-item">
        <label>养殖户：</label>
        <input v-model="searchForm.farmer" placeholder="请输入养殖户姓名" />
      </div>
      <div class="search-item">
        <label>养殖类型：</label>
        <select v-model="searchForm.type">
          <option value="">全部</option>
          <option value="生猪">生猪</option>
          <option value="肉牛">肉牛</option>
          <option value="奶牛">奶牛</option>
          <option value="肉羊">肉羊</option>
          <option value="家禽">家禽</option>
          <option value="水产">水产</option>
          <option value="其他">其他</option>
        </select>
      </div>
      <div class="search-item">
        <label>经营状态：</label>
        <select v-model="searchForm.status">
          <option value="">全部</option>
          <option value="正常经营">正常经营</option>
          <option value="暂停经营">暂停经营</option>
          <option value="停业">停业</option>
          <option value="转型">转型</option>
        </select>
      </div>
      <button @click="handleSearch" class="btn-search">查询</button>
      <button @click="handleReset" class="btn-reset">重置</button>
    </div>

    <!-- 数据表格 -->
    <div class="table-container">
      <table class="data-table">
        <thead>
          <tr>
            <th>ID</th>
            <th>养殖场名称</th>
            <th>养殖户</th>
            <th>养殖类型</th>
            <th>存栏数量</th>
            <th>养殖面积(亩)</th>
            <th>经营状态</th>
            <th>注册日期</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="item in tableData" :key="item.id">
            <td>{{ item.id }}</td>
            <td>{{ item.name }}</td>
            <td>{{ item.farmer }}</td>
            <td>{{ item.type }}</td>
            <td>{{ item.animalCount }}</td>
            <td>{{ item.farmArea }}</td>
            <td>
              <span :class="getStatusClass(item.status)">{{ item.status }}</span>
            </td>
            <td>{{ item.registerDate }}</td>
            <td class="action-cell">
              <button @click="editFarm(item)" class="btn-link">编辑</button>
              <button @click="viewFarmDetail(item)" class="btn-link">查看</button>
              <button @click="confirmDeleteFarm(item)" class="btn-link danger">删除</button>
            </td>
          </tr>
          <tr v-if="!loading && tableData.length === 0">
            <td colspan="9" class="empty-cell">暂无数据</td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- 分页 -->
    <div class="pagination">
      <span>共 {{ total }} 条记录</span>
      <div class="pagination-controls">
        <button @click="prevPage" :disabled="currentPage === 1">上一页</button>
        <span>第 {{ currentPage }} / {{ totalPages }} 页</span>
        <button @click="nextPage" :disabled="currentPage === totalPages">下一页</button>
      </div>
    </div>

    <!-- 养殖场详情模态框 -->
    <div class="modal" v-if="showDetailModal">
      <div class="modal-content detail-modal">
        <div class="modal-header">
          <h3>养殖场详情</h3>
          <button class="close-btn" @click="showDetailModal = false">×</button>
        </div>
        <div class="modal-body">
          <div class="farm-detail" v-if="selectedFarm">
            <div class="detail-header">
              <h2 class="detail-title">{{ selectedFarm.name }}</h2>
              <div class="detail-status" :class="getStatusClass(selectedFarm.status)">
                {{ selectedFarm.status }}
              </div>
            </div>
            
            <div class="detail-info">
              <div class="detail-section">
                <h4>基本信息</h4>
                <div class="info-grid">
                  <div class="info-item">
                    <div class="info-label">养殖场名称</div>
                    <div class="info-value">{{ selectedFarm.name }}</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">养殖户</div>
                    <div class="info-value">{{ selectedFarm.farmer }}</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">联系电话</div>
                    <div class="info-value">{{ selectedFarm.phone }}</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">养殖类型</div>
                    <div class="info-value">{{ selectedFarm.type }}</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">存栏数量</div>
                    <div class="info-value">{{ selectedFarm.animalCount }}头/只</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">养殖面积</div>
                    <div class="info-value">{{ selectedFarm.farmArea }}亩</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">养殖地址</div>
                    <div class="info-value">{{ selectedFarm.address }}</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">注册日期</div>
                    <div class="info-value">{{ selectedFarm.registerDate }}</div>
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

    <!-- 新增/编辑养殖场模态框 -->
    <div class="modal" v-if="showAddFarmModal || showEditModal">
      <div class="modal-content edit-modal">
        <div class="modal-header">
          <h3>{{ showAddFarmModal ? '新增养殖场' : '编辑养殖场' }}</h3>
          <button class="close-btn" @click="closeEditModal">×</button>
        </div>
        <div class="modal-body">
          <form @submit.prevent="saveFarm">
            <div class="form-row">
              <div class="form-item">
                <label>养殖场名称 <span class="required">*</span></label>
                <input v-model="farmForm.name" required />
              </div>
              <div class="form-item">
                <label>养殖户 <span class="required">*</span></label>
                <input v-model="farmForm.farmer" required />
              </div>
            </div>
            <div class="form-row">
              <div class="form-item">
                <label>联系电话 <span class="required">*</span></label>
                <input v-model="farmForm.phone" required />
              </div>
              <div class="form-item">
                <label>养殖类型 <span class="required">*</span></label>
                <select v-model="farmForm.type" required>
                  <option value="">请选择</option>
                  <option value="生猪">生猪</option>
                  <option value="肉牛">肉牛</option>
                  <option value="奶牛">奶牛</option>
                  <option value="肉羊">肉羊</option>
                  <option value="家禽">家禽</option>
                  <option value="水产">水产</option>
                  <option value="其他">其他</option>
                </select>
              </div>
            </div>
            <div class="form-row">
              <div class="form-item">
                <label>存栏数量 <span class="required">*</span></label>
                <input v-model="farmForm.animalCount" type="number" required />
              </div>
              <div class="form-item">
                <label>养殖面积(亩) <span class="required">*</span></label>
                <input v-model="farmForm.farmArea" type="number" step="0.01" required />
              </div>
            </div>
            <div class="form-row">
              <div class="form-item">
                <label>养殖地址 <span class="required">*</span></label>
                <input v-model="farmForm.address" required />
              </div>
              <div class="form-item">
                <label>注册日期 <span class="required">*</span></label>
                <input v-model="farmForm.registerDate" type="date" required />
              </div>
            </div>
            <div class="form-row">
              <div class="form-item">
                <label>经营状态 <span class="required">*</span></label>
                <select v-model="farmForm.status" required>
                  <option value="">请选择</option>
                  <option value="正常经营">正常经营</option>
                  <option value="暂停经营">暂停经营</option>
                  <option value="停业">停业</option>
                  <option value="转型">转型</option>
                </select>
              </div>
              <div class="form-item">
                <label>年产值(万元)</label>
                <input v-model="farmForm.annualOutput" type="number" step="0.01" />
              </div>
            </div>
            <div class="form-row">
              <div class="form-item">
                <label>是否标准化养殖场</label>
                <select v-model="farmForm.isStandard">
                  <option value="0">否</option>
                  <option value="1">是</option>
                </select>
              </div>
              <div class="form-item">
                <label>环保设施</label>
                <select v-model="farmForm.environmentalFacility">
                  <option value="">请选择</option>
                  <option value="完善">完善</option>
                  <option value="一般">一般</option>
                  <option value="简陋">简陋</option>
                  <option value="无">无</option>
                </select>
              </div>
            </div>
            <div class="form-row">
              <div class="form-item full">
                <label>备注</label>
                <textarea v-model="farmForm.remarks" rows="3"></textarea>
              </div>
            </div>
          </form>
        </div>
        <div class="modal-footer">
          <button type="button" class="btn-cancel" @click="closeEditModal">取消</button>
          <button type="button" class="btn-primary" @click="saveFarm">保存</button>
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
          <p>确定要删除养殖场"{{ selectedFarm?.name }}"吗？此操作不可撤销。</p>
        </div>
        <div class="modal-footer">
          <button class="btn-cancel" @click="showDeleteModal = false">取消</button>
          <button class="btn-primary" @click="deleteFarm">确认删除</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { Farm, Users, TrendingUp, Award } from 'lucide-vue-next';
import farmAPI from '@/api/village-management/farm';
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
  name: '',
  farmer: '',
  type: '',
  status: ''
});

// 计算总页数
const totalPages = computed(() => Math.ceil(total.value / pageSize.value));

// 养殖统计数据
const statistics = ref({
  totalFarms: 0,
  totalAnimals: 0,
  totalValue: 0,
  standardFarms: 0
});

// 模态框状态
const showDetailModal = ref(false);
const showAddFarmModal = ref(false);
const showEditModal = ref(false);
const showDeleteModal = ref(false);

// 选中的养殖场
const selectedFarm = ref(null);

// 养殖场表单
const farmForm = ref({
  name: '',
  farmer: '',
  phone: '',
  type: '',
  animalCount: 0,
  farmArea: 0,
  address: '',
  registerDate: '',
  status: '正常经营',
  annualOutput: 0,
  isStandard: '0',
  environmentalFacility: '',
  remarks: ''
});

// 搜索处理
const handleSearch = () => {
  currentPage.value = 1;
  loadFarms();
};

// 重置搜索
const handleReset = () => {
  searchForm.value = {
    name: '',
    farmer: '',
    type: '',
    status: ''
  };
  currentPage.value = 1;
  loadFarms();
};

// 分页处理
const prevPage = () => {
  if (currentPage.value > 1) {
    currentPage.value--;
    loadFarms();
  }
};

const nextPage = () => {
  if (currentPage.value < totalPages.value) {
    currentPage.value++;
    loadFarms();
  }
};

// 加载养殖场数据
const loadFarms = async () => {
  try {
    loading.value = true;
    const params = {
      page: currentPage.value,
      pageSize: pageSize.value,
      ...searchForm.value,
      villageId: userStore.user?.villageId // 添加 villageId 参数
    };
    const res = await farmAPI.getFarms(params);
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
    console.error('加载养殖场失败', e);
    tableData.value = [];
    total.value = 0;
  } finally {
    loading.value = false;
  }
};

// 更新统计数据
const updateStats = async () => {
  try {
    const res = await farmAPI.getFarmStatistics({
      villageId: userStore.user?.villageId
    });
    const data = res.data?.data || res.data || res;
    if (data) {
      statistics.value = {
        totalFarms: data.totalCount ?? 0,
        totalAnimals: data.totalAnimals ?? 0,
        totalValue: data.totalValue ?? 0,
        standardFarms: data.standardFarms ?? 0
      };
    } else {
      // 如果响应数据为空，重置为0
      statistics.value = {
        totalFarms: 0,
        totalAnimals: 0,
        totalValue: 0,
        standardFarms: 0
      };
    }
  } catch (e) {
    console.error('统计加载失败', e);
    // 发生错误时重置为0
    statistics.value = {
      totalFarms: 0,
      totalAnimals: 0,
      totalValue: 0,
      standardFarms: 0
    };
  }
};

// 查看养殖场详情
const viewFarmDetail = (farm) => {
  selectedFarm.value = farm;
  showDetailModal.value = true;
};

// 编辑养殖场
const editFarm = (farm) => {
  selectedFarm.value = farm;
  farmForm.value = { ...farm };
  showEditModal.value = true;
};

// 确认删除养殖场
const confirmDeleteFarm = (farm) => {
  selectedFarm.value = farm;
  showDeleteModal.value = true;
};

// 删除养殖场
const deleteFarm = async () => {
  try {
    await farmAPI.deleteFarm(selectedFarm.value.id);
    showDeleteModal.value = false;
    selectedFarm.value = null;
    await loadFarms();
    alert('删除成功');
  } catch (e) {
    console.error('删除失败', e);
    alert('删除失败');
  }
};

// 保存养殖场
const saveFarm = async () => {
  try {
    // 表单验证
    if (!farmForm.value.name || !farmForm.value.name.trim()) {
      alert('养殖场名称不能为空');
      return;
    }
    if (!farmForm.value.farmer || !farmForm.value.farmer.trim()) {
      alert('养殖户不能为空');
      return;
    }
    if (!farmForm.value.phone || !farmForm.value.phone.trim()) {
      alert('联系电话不能为空');
      return;
    }
    if (!farmForm.value.animalCount || farmForm.value.animalCount <= 0) {
      alert('存栏数量必须大于0');
      return;
    }
    if (!farmForm.value.farmArea || farmForm.value.farmArea <= 0) {
      alert('养殖面积必须大于0');
      return;
    }
    
    // 新增时自动设置 villageId
    if (showAddFarmModal.value) {
      farmForm.value.villageId = userStore.user?.villageId;
      await farmAPI.createFarm(farmForm.value);
      alert('新增成功');
    } else {
      await farmAPI.updateFarm(selectedFarm.value.id, farmForm.value);
      alert('更新成功');
    }
    closeEditModal();
    await loadFarms();
  } catch (e) {
    console.error('保存失败', e);
    alert('保存失败');
  }
};

// 打开新增对话框
const openAddDialog = () => {
  showAddFarmModal.value = true;
};

// 关闭编辑模态框
const closeEditModal = () => {
  showAddFarmModal.value = false;
  showEditModal.value = false;
  selectedFarm.value = null;
  farmForm.value = {
    name: '',
    farmer: '',
    phone: '',
    type: '',
    animalCount: 0,
    farmArea: 0,
    address: '',
    registerDate: '',
    status: '正常经营',
    annualOutput: 0,
    isStandard: '0',
    environmentalFacility: '',
    remarks: ''
  };
};

// 获取状态样式类
const getStatusClass = (status) => {
  const map = {
    '正常经营': 'status-active',
    '暂停经营': 'status-away',
    '停业': 'status-inactive',
    '转型': 'status-inactive'
  };
  return map[status] || 'status-active';
};

onMounted(() => {
  loadFarms();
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
.detail-status { padding: 4px 12px; border-radius: 4px; font-size: 14px; }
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
