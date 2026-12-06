<template>
  <div class="member-info">
    <!-- 操作栏 -->
    <div class="action-bar">
      <div class="search-filters">
        <input 
          v-model="searchQuery" 
          type="text" 
          placeholder="搜索党员姓名或身份证号"
          class="search-input"
        />
        <select v-model="filterStatus" class="filter-select">
          <option value="all">全部状态</option>
          <option v-for="(text, value) in MEMBER_STATUS_TEXT" 
                  :key="value" 
                  :value="value">
            {{ text }}
          </option>
        </select>
      </div>
      <button class="btn-primary" @click="showAddMemberModal = true">
        <Plus class="btn-icon" />
        添加党员
      </button>
    </div>

    <!-- 党员列表 -->
    <div class="member-list">
      <table class="member-table">
        <thead>
          <tr>
            <th>姓名</th>
            <th>性别</th>
            <th>年龄</th>
            <th>入党时间</th>
            <th>党内职务</th>
            <th>所属支部</th>
            <th>状态</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="member in filteredMembers" :key="member.id">
            <td>{{ member.name }}</td>
            <td>{{ member.gender }}</td>
            <td>{{ member.age }}</td>
            <td>{{ formatDate(member.joinDate) }}</td>
            <td>{{ member.position }}</td>
            <td>{{ member.branch }}</td>
            <td>
              <span :class="['status-badge', member.status]">
                {{ getMemberStatusText(member.status) }}
              </span>
            </td>
            <td>
              <div class="action-buttons">
                <button class="btn-icon" @click="editMember(member)">
                  <Edit2 class="icon" />
                </button>
                <button class="btn-icon" @click="viewMember(member)">
                  <Eye class="icon" />
                </button>
                <button class="btn-icon" @click="deleteMember(member)">
                  <Trash2 class="icon" />
                </button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- 分页 -->
    <div class="pagination">
      <button 
        :disabled="currentPage === 1"
        @click="currentPage--"
        class="page-btn"
      >
        上一页
      </button>
      <span class="page-info">第 {{ currentPage }} 页，共 {{ totalPages }} 页</span>
      <button 
        :disabled="currentPage === totalPages"
        @click="currentPage++"
        class="page-btn"
      >
        下一页
      </button>
    </div>

    <!-- 添加党员模态框 -->
    <Modal v-if="showAddMemberModal" @close="showAddMemberModal = false">
      <template #title>添加党员</template>
      <template #content>
        <form @submit.prevent="submitMember" class="member-form">
          <div class="form-group">
            <label>姓名</label>
            <input v-model="memberForm.name" type="text" required />
          </div>
          <div class="form-group">
            <label>性别</label>
            <select v-model="memberForm.gender" required>
              <option value="男">男</option>
              <option value="女">女</option>
            </select>
          </div>
          <div class="form-group">
            <label>出生日期</label>
            <input v-model="memberForm.birthDate" type="date" required />
          </div>
          <div class="form-group">
            <label>入党时间</label>
            <input v-model="memberForm.joinDate" type="date" required />
          </div>
          <div class="form-group">
            <label>党内职务</label>
            <select v-model="memberForm.position" required>
              <option v-for="position in PARTY_POSITIONS" 
                      :key="position" 
                      :value="position">
                {{ position }}
              </option>
            </select>
          </div>
          <div class="form-group">
            <label>所属支部</label>
            <input v-model="memberForm.branch" type="text" required />
          </div>
          <div class="form-group">
            <label>联系电话</label>
            <input v-model="memberForm.phone" type="tel" required />
          </div>
          <div class="form-group">
            <label>身份证号</label>
            <input v-model="memberForm.idNumber" type="text" required />
          </div>
        </form>
      </template>
      <template #footer>
        <button class="btn-secondary" @click="showAddMemberModal = false">取消</button>
        <button class="btn-primary" @click="submitMember">确定</button>
      </template>
    </Modal>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { Plus, Edit2, Eye, Trash2 } from 'lucide-vue-next'
import { MEMBER_STATUS_TEXT, PARTY_POSITIONS } from '../../utils/constants'
import { formatDate, getMemberStatusText } from '../../utils/helpers'
import Modal from '../common/Modal.vue'

// 搜索和筛选
const searchQuery = ref('')
const filterStatus = ref('all')

// 分页
const currentPage = ref(1)
const pageSize = ref(10)
const totalPages = ref(1)

// 模态框控制
const showAddMemberModal = ref(false)

// 表单数据
const memberForm = ref({
  name: '',
  gender: '男',
  birthDate: '',
  joinDate: '',
  position: '',
  branch: '',
  phone: '',
  idNumber: ''
})

// 模拟党员数据
const members = ref([
  {
    id: 1,
    name: '张三',
    gender: '男',
    age: 45,
    joinDate: '2000-06-15',
    position: '支部书记',
    branch: '第一党支部',
    status: 'active',
    phone: '13800138000',
    idNumber: '330101197505150011'
  },
  // ... 更多党员数据
])

// 过滤后的党员列表
const filteredMembers = computed(() => {
  let result = members.value

  // 搜索过滤
  if (searchQuery.value) {
    const query = searchQuery.value.toLowerCase()
    result = result.filter(member => 
      member.name.toLowerCase().includes(query) ||
      member.idNumber.includes(query)
    )
  }

  // 状态过滤
  if (filterStatus.value !== 'all') {
    result = result.filter(member => member.status === filterStatus.value)
  }

  return result
})

// 编辑党员信息
const editMember = (member) => {
  // TODO: 实现编辑功能
  console.log('编辑党员:', member)
}

// 查看党员详情
const viewMember = (member) => {
  // TODO: 实现查看详情功能
  console.log('查看党员:', member)
}

// 删除党员
const deleteMember = (member) => {
  if (confirm(`确定要删除党员 ${member.name} 吗？`)) {
    // TODO: 实现删除功能
    console.log('删除党员:', member)
  }
}

// 提交党员表单
const submitMember = () => {
  // TODO: 实现表单提交功能
  console.log('提交党员表单:', memberForm.value)
  showAddMemberModal.value = false
}
</script>

<style scoped>
.member-info {
  display: flex;
  flex-direction: column;
  gap: 1.5rem;
}

.action-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.search-filters {
  display: flex;
  gap: 1rem;
}

.search-input {
  width: 300px;
  padding: 0.5rem;
  border: 1px solid #e5e7eb;
  border-radius: 0.375rem;
}

.filter-select {
  padding: 0.5rem;
  border: 1px solid #e5e7eb;
  border-radius: 0.375rem;
}

.btn-primary {
  display: flex;
  align-items: center;
  gap: 0.5rem;
  padding: 0.5rem 1rem;
  background-color: #1e40af;
  color: white;
  border: none;
  border-radius: 0.375rem;
  cursor: pointer;
  transition: background-color 0.2s;
}

.btn-primary:hover {
  background-color: #1e3a8a;
}

.btn-icon {
  width: 1rem;
  height: 1rem;
}

.member-table {
  width: 100%;
  border-collapse: collapse;
}

.member-table th,
.member-table td {
  padding: 0.75rem;
  text-align: left;
  border-bottom: 1px solid #e5e7eb;
}

.member-table th {
  background-color: #f9fafb;
  font-weight: 500;
}

.status-badge {
  padding: 0.25rem 0.5rem;
  border-radius: 9999px;
  font-size: 0.75rem;
  font-weight: 500;
}

.status-badge.active {
  background-color: #dcfce7;
  color: #15803d;
}

.status-badge.transfer {
  background-color: #fef9c3;
  color: #854d0e;
}

.status-badge.retired {
  background-color: #f3f4f6;
  color: #4b5563;
}

.action-buttons {
  display: flex;
  gap: 0.5rem;
}

.btn-icon {
  padding: 0.25rem;
  border: none;
  background: none;
  cursor: pointer;
  color: #6b7280;
  transition: color 0.2s;
}

.btn-icon:hover {
  color: #1e40af;
}

.icon {
  width: 1rem;
  height: 1rem;
}

.pagination {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 1rem;
  margin-top: 1rem;
}

.page-btn {
  padding: 0.5rem 1rem;
  border: 1px solid #e5e7eb;
  border-radius: 0.375rem;
  background-color: white;
  cursor: pointer;
}

.page-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.page-info {
  color: #6b7280;
}

.member-form {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 1rem;
  padding: 1rem;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
}

.form-group label {
  font-weight: 500;
  color: #374151;
}

.form-group input,
.form-group select {
  padding: 0.5rem;
  border: 1px solid #e5e7eb;
  border-radius: 0.375rem;
}
</style> 