<template>
  <div class="management-container">
    <div class="page-header">
      <h2 class="page-title">企业登记</h2>
      <div class="header-actions">
        <button @click="openAddDialog" class="btn-primary">
          <Building :size="16" />
          新增企业
        </button>
      </div>
    </div>

    <div class="stats-grid">
      <div class="stat-card">
        <div class="stat-icon" style="background: #e3f2fd;">
          <Building :size="24" style="color: #2c5282;" />
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ statistics.totalEnterprises }}</div>
          <div class="stat-label">企业总数</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #f3e5f5;">
          <Users :size="24" style="color: #7b1fa2;" />
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ statistics.totalEmployees }}</div>
          <div class="stat-label">员工总数</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #e8f5e9;">
          <TrendingUp :size="24" style="color: #388e3c;" />
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ statistics.totalRevenue.toLocaleString() }}</div>
          <div class="stat-label">年营收总额(万元)</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon" style="background: #fff3e0;">
          <Award :size="24" style="color: #f57c00;" />
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ statistics.highTechCount }}</div>
          <div class="stat-label">高新技术企业</div>
        </div>
      </div>
    </div>

    <!-- 搜索栏 -->
    <div class="search-bar">
      <div class="search-item">
        <label>企业名称：</label>
        <input v-model="searchForm.name" placeholder="请输入企业名称" />
      </div>
      <div class="search-item">
        <label>法人代表：</label>
        <input v-model="searchForm.legalPerson" placeholder="请输入法人代表" />
      </div>
      <div class="search-item">
        <label>行业类型：</label>
        <select v-model="searchForm.industry">
          <option value="">全部</option>
          <option value="制造业">制造业</option>
          <option value="服务业">服务业</option>
          <option value="农业">农业</option>
          <option value="建筑业">建筑业</option>
          <option value="信息技术">信息技术</option>
          <option value="批发零售">批发零售</option>
          <option value="其他">其他</option>
        </select>
      </div>
      <div class="search-item">
        <label>经营状态：</label>
        <select v-model="searchForm.status">
          <option value="">全部</option>
          <option value="正常经营">正常经营</option>
          <option value="暂停营业">暂停营业</option>
          <option value="注销">注销</option>
          <option value="吊销">吊销</option>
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
            <th>企业名称</th>
            <th>法人代表</th>
            <th>行业类型</th>
            <th>注册资本(万元)</th>
            <th>员工人数</th>
            <th>经营状态</th>
            <th>注册日期</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="item in tableData" :key="item.id">
            <td>{{ item.id }}</td>
            <td>{{ item.name }}</td>
            <td>{{ item.legalPerson }}</td>
            <td>{{ item.industry }}</td>
            <td>{{ item.registeredCapital }}</td>
            <td>{{ item.employeeCount }}</td>
            <td>
              <span :class="getStatusClass(item.status)">{{ item.status }}</span>
            </td>
            <td>{{ item.registerDate }}</td>
            <td class="action-cell">
              <button @click="editEnterprise(item)" class="btn-link">编辑</button>
              <button @click="viewEnterpriseDetail(item)" class="btn-link">查看</button>
              <button @click="confirmDeleteEnterprise(item)" class="btn-link danger">删除</button>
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

    <!-- 企业详情模态框 -->
    <div class="modal" v-if="showDetailModal">
      <div class="modal-content detail-modal">
        <div class="modal-header">
          <h3>企业详情</h3>
          <button class="close-btn" @click="showDetailModal = false">×</button>
        </div>
        <div class="modal-body">
          <div class="enterprise-detail" v-if="selectedEnterprise">
            <div class="detail-header">
              <h2 class="detail-title">{{ selectedEnterprise.name }}</h2>
              <div class="detail-status" :class="getStatusClass(selectedEnterprise.status)">
                {{ selectedEnterprise.status }}
              </div>
            </div>
            
            <div class="detail-info">
              <div class="detail-section">
                <h4>基本信息</h4>
                <div class="info-grid">
                  <div class="info-item">
                    <div class="info-label">企业名称</div>
                    <div class="info-value">{{ selectedEnterprise.name }}</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">法人代表</div>
                    <div class="info-value">{{ selectedEnterprise.legalPerson }}</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">联系电话</div>
                    <div class="info-value">{{ selectedEnterprise.phone }}</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">行业类型</div>
                    <div class="info-value">{{ selectedEnterprise.industry }}</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">注册资本</div>
                    <div class="info-value">{{ selectedEnterprise.registeredCapital }}万元</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">员工人数</div>
                    <div class="info-value">{{ selectedEnterprise.employeeCount }}人</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">注册地址</div>
                    <div class="info-value">{{ selectedEnterprise.address }}</div>
                  </div>
                  <div class="info-item">
                    <div class="info-label">注册日期</div>
                    <div class="info-value">{{ selectedEnterprise.registerDate }}</div>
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

    <!-- 新增/编辑企业模态框 -->
    <div class="modal" v-if="showAddEnterpriseModal || showEditModal">
      <div class="modal-content edit-modal">
        <div class="modal-header">
          <h3>{{ showAddEnterpriseModal ? '新增企业' : '编辑企业' }}</h3>
          <button class="close-btn" @click="closeEditModal">×</button>
        </div>
        <div class="modal-body">
          <form @submit.prevent="saveEnterprise">
            <div class="form-row">
              <div class="form-item">
                <label>企业名称 <span class="required">*</span></label>
                <input v-model="enterpriseForm.name" required />
              </div>
              <div class="form-item">
                <label>法人代表 <span class="required">*</span></label>
                <input v-model="enterpriseForm.legalPerson" required />
              </div>
            </div>
            <div class="form-row">
              <div class="form-item">
                <label>联系电话 <span class="required">*</span></label>
                <input v-model="enterpriseForm.phone" required />
              </div>
              <div class="form-item">
                <label>行业类型 <span class="required">*</span></label>
                <select v-model="enterpriseForm.industry" required>
                  <option value="">请选择</option>
                  <option value="制造业">制造业</option>
                  <option value="服务业">服务业</option>
                  <option value="农业">农业</option>
                  <option value="建筑业">建筑业</option>
                  <option value="信息技术">信息技术</option>
                  <option value="批发零售">批发零售</option>
                  <option value="其他">其他</option>
                </select>
              </div>
            </div>
            <div class="form-row">
              <div class="form-item">
                <label>注册资本(万元) <span class="required">*</span></label>
                <input v-model="enterpriseForm.registeredCapital" type="number" step="0.01" required />
              </div>
              <div class="form-item">
                <label>员工人数 <span class="required">*</span></label>
                <input v-model="enterpriseForm.employeeCount" type="number" required />
              </div>
            </div>
            <div class="form-row">
              <div class="form-item">
                <label>注册地址 <span class="required">*</span></label>
                <input v-model="enterpriseForm.address" required />
              </div>
              <div class="form-item">
                <label>注册日期 <span class="required">*</span></label>
                <input v-model="enterpriseForm.registerDate" type="date" required />
              </div>
            </div>
            <div class="form-row">
              <div class="form-item">
                <label>经营状态 <span class="required">*</span></label>
                <select v-model="enterpriseForm.status" required>
                  <option value="">请选择</option>
                  <option value="正常经营">正常经营</option>
                  <option value="暂停营业">暂停营业</option>
                  <option value="注销">注销</option>
                  <option value="吊销">吊销</option>
                </select>
              </div>
              <div class="form-item">
                <label>年营收(万元)</label>
                <input v-model="enterpriseForm.annualRevenue" type="number" step="0.01" />
              </div>
            </div>
            <div class="form-row">
              <div class="form-item full">
                <label>备注</label>
                <textarea v-model="enterpriseForm.remarks" rows="3"></textarea>
              </div>
            </div>
          </form>
        </div>
        <div class="modal-footer">
          <button type="button" class="btn-cancel" @click="closeEditModal">取消</button>
          <button type="button" class="btn-primary" @click="saveEnterprise">保存</button>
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
          <p>确定要删除企业"{{ selectedEnterprise?.name }}"吗？此操作不可撤销。</p>
        </div>
        <div class="modal-footer">
          <button class="btn-cancel" @click="showDeleteModal = false">取消</button>
          <button class="btn-primary" @click="deleteEnterprise">确认删除</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { Building, Users, TrendingUp, Award } from 'lucide-vue-next';
import enterpriseAPI from '@/api/village-management/enterprise';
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
  legalPerson: '',
  industry: '',
  status: ''
});

// 计算总页数
const totalPages = computed(() => Math.ceil(total.value / pageSize.value));

// 企业统计数据
const statistics = ref({
  totalEnterprises: 0,
  totalEmployees: 0,
  totalRevenue: 0,
  highTechCount: 0
});

// 模态框状态
const showDetailModal = ref(false);
const showAddEnterpriseModal = ref(false);
const showEditModal = ref(false);
const showDeleteModal = ref(false);

// 选中的企业
const selectedEnterprise = ref(null);

// 企业表单
const enterpriseForm = ref({
  name: '',
  legalPerson: '',
  phone: '',
  industry: '',
  registeredCapital: 0,
  employeeCount: 0,
  address: '',
  registerDate: '',
  status: '正常经营',
  annualRevenue: 0,
  remarks: ''
});

// 搜索处理
const handleSearch = () => {
  currentPage.value = 1;
  loadEnterprises();
};

// 重置搜索
const handleReset = () => {
  searchForm.value = {
    name: '',
    legalPerson: '',
    industry: '',
    status: ''
  };
  currentPage.value = 1;
  loadEnterprises();
};

// 分页处理
const prevPage = () => {
  if (currentPage.value > 1) {
    currentPage.value--;
    loadEnterprises();
  }
};

const nextPage = () => {
  if (currentPage.value < totalPages.value) {
    currentPage.value++;
    loadEnterprises();
  }
};

// 加载企业数据
const loadEnterprises = async () => {
  try {
    loading.value = true;
    const params = {
      page: currentPage.value,
      pageSize: pageSize.value,
      ...searchForm.value,
      villageId: userStore.user?.villageId // 添加 villageId 参数
    };
    const res = await enterpriseAPI.getEnterprises(params);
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
    console.error('加载企业失败', e);
    tableData.value = [];
    total.value = 0;
  } finally {
    loading.value = false;
  }
};

// 更新统计数据
const updateStats = async () => {
  try {
    const res = await enterpriseAPI.getEnterpriseStatistics({
      villageId: userStore.user?.villageId
    });
    const data = res.data?.data || res.data || res;
    if (data) {
      statistics.value = {
        totalEnterprises: data.totalCount ?? 0,
        totalEmployees: data.totalEmployees ?? 0,
        totalRevenue: data.totalRevenue ?? 0,
        highTechCount: data.highTechCount ?? 0
      };
    } else {
      // 如果响应数据为空，重置为0
      statistics.value = {
        totalEnterprises: 0,
        totalEmployees: 0,
        totalRevenue: 0,
        highTechCount: 0
      };
    }
  } catch (e) {
    console.error('统计加载失败', e);
    // 发生错误时重置为0
    statistics.value = {
      totalEnterprises: 0,
      totalEmployees: 0,
      totalRevenue: 0,
      highTechCount: 0
    };
  }
};

// 查看企业详情
const viewEnterpriseDetail = (enterprise) => {
  selectedEnterprise.value = enterprise;
  showDetailModal.value = true;
};

// 编辑企业
const editEnterprise = (enterprise) => {
  selectedEnterprise.value = enterprise;
  enterpriseForm.value = { ...enterprise };
  showEditModal.value = true;
};

// 确认删除企业
const confirmDeleteEnterprise = (enterprise) => {
  selectedEnterprise.value = enterprise;
  showDeleteModal.value = true;
};

// 删除企业
const deleteEnterprise = async () => {
  try {
    await enterpriseAPI.deleteEnterprise(selectedEnterprise.value.id);
    showDeleteModal.value = false;
    selectedEnterprise.value = null;
    await loadEnterprises();
    alert('删除成功');
  } catch (e) {
    console.error('删除失败', e);
    alert('删除失败');
  }
};

// 保存企业
const saveEnterprise = async () => {
  try {
    // 表单验证
    if (!enterpriseForm.value.name || !enterpriseForm.value.name.trim()) {
      alert('企业名称不能为空');
      return;
    }
    if (!enterpriseForm.value.legalPerson || !enterpriseForm.value.legalPerson.trim()) {
      alert('法人代表不能为空');
      return;
    }
    if (!enterpriseForm.value.phone || !enterpriseForm.value.phone.trim()) {
      alert('联系电话不能为空');
      return;
    }
    if (!enterpriseForm.value.registeredCapital || enterpriseForm.value.registeredCapital <= 0) {
      alert('注册资本必须大于0');
      return;
    }
    if (!enterpriseForm.value.employeeCount || enterpriseForm.value.employeeCount <= 0) {
      alert('员工人数必须大于0');
      return;
    }
    
    // 新增时自动设置 villageId
    if (showAddEnterpriseModal.value) {
      enterpriseForm.value.villageId = userStore.user?.villageId;
      await enterpriseAPI.createEnterprise(enterpriseForm.value);
      alert('新增成功');
    } else {
      await enterpriseAPI.updateEnterprise(selectedEnterprise.value.id, enterpriseForm.value);
      alert('更新成功');
    }
    closeEditModal();
    await loadEnterprises();
  } catch (e) {
    console.error('保存失败', e);
    alert('保存失败');
  }
};

// 打开新增对话框
const openAddDialog = () => {
  showAddEnterpriseModal.value = true;
};

// 关闭编辑模态框
const closeEditModal = () => {
  showAddEnterpriseModal.value = false;
  showEditModal.value = false;
  selectedEnterprise.value = null;
  enterpriseForm.value = {
    name: '',
    legalPerson: '',
    phone: '',
    industry: '',
    registeredCapital: 0,
    employeeCount: 0,
    address: '',
    registerDate: '',
    status: '正常经营',
    annualRevenue: 0,
    remarks: ''
  };
};

// 获取状态样式类
const getStatusClass = (status) => {
  const map = {
    '正常经营': 'status-active',
    '暂停营业': 'status-away',
    '注销': 'status-inactive',
    '吊销': 'status-inactive'
  };
  return map[status] || 'status-active';
};

onMounted(() => {
  loadEnterprises();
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
