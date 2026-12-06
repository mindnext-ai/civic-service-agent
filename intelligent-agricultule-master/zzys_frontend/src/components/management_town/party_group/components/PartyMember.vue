<template>
  <div class="party-member p-6">
    <div class="flex justify-between items-center mb-6">
      <h2 class="text-2xl font-bold">党员管理</h2>
      <div class="flex space-x-4">
        <button class="btn-primary" @click="showNewMemberModal = true">
          新增党员
        </button>
        <button class="btn-secondary" @click="showTransferModal = true">
          组织关系转接
        </button>
      </div>
    </div>

    <!-- 管理类型选择 -->
    <div class="flex space-x-4 mb-6">
      <button 
        v-for="type in managementTypes" 
        :key="type.id"
        :class="['management-type-btn', { active: currentType === type.id }]"
        @click="currentType = type.id"
      >
        {{ type.name }}
      </button>
    </div>

    <!-- 党员信息 -->
    <div v-if="currentType === 'info'" class="bg-white rounded-lg shadow-md p-6 mb-6">
      <div class="flex justify-between items-center mb-4">
        <h3 class="text-lg font-semibold">党员信息</h3>
        <div class="flex space-x-4">
          <input 
            v-model="searchQuery" 
            class="form-input w-64" 
            placeholder="搜索党员姓名或身份证号"
          />
          <select v-model="filterStatus" class="form-select w-32">
            <option value="all">全部状态</option>
            <option value="active">正常</option>
            <option value="transfer">转出</option>
            <option value="retired">退休</option>
          </select>
        </div>
      </div>
      <div class="overflow-x-auto">
        <table class="min-w-full">
          <thead>
            <tr class="border-b">
              <th class="text-left py-3">姓名</th>
              <th class="text-left py-3">性别</th>
              <th class="text-left py-3">年龄</th>
              <th class="text-left py-3">入党时间</th>
              <th class="text-left py-3">党内职务</th>
              <th class="text-left py-3">所属支部</th>
              <th class="text-left py-3">状态</th>
              <th class="text-left py-3">操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="member in filteredMembers" :key="member.id" class="border-b">
              <td class="py-3">{{ member.name }}</td>
              <td class="py-3">{{ member.gender }}</td>
              <td class="py-3">{{ member.age }}</td>
              <td class="py-3">{{ formatDate(member.joinDate) }}</td>
              <td class="py-3">{{ member.position }}</td>
              <td class="py-3">{{ member.branch }}</td>
              <td class="py-3">
                <span :class="getMemberStatusClass(member.status)">
                  {{ getMemberStatusText(member.status) }}
                </span>
              </td>
              <td class="py-3">
                <button class="text-blue-600 hover:text-blue-800 mr-2" @click="viewMemberDetails(member)">
                  查看
                </button>
                <button class="text-green-600 hover:text-green-800" @click="editMember(member)">
                  编辑
                </button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>

    <!-- 党费缴纳 -->
    <div v-if="currentType === 'dues'" class="bg-white rounded-lg shadow-md p-6">
      <div class="flex justify-between items-center mb-4">
        <h3 class="text-lg font-semibold">党费缴纳</h3>
        <div class="flex space-x-4">
          <select v-model="selectedYear" class="form-select w-32">
            <option v-for="year in years" :key="year" :value="year">
              {{ year }}年
            </option>
          </select>
          <select v-model="selectedMonth" class="form-select w-32">
            <option v-for="month in months" :key="month" :value="month">
              {{ month }}月
            </option>
          </select>
        </div>
      </div>
      <div class="overflow-x-auto">
        <table class="min-w-full">
          <thead>
            <tr class="border-b">
              <th class="text-left py-3">姓名</th>
              <th class="text-left py-3">应缴金额</th>
              <th class="text-left py-3">实缴金额</th>
              <th class="text-left py-3">缴纳时间</th>
              <th class="text-left py-3">状态</th>
              <th class="text-left py-3">操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="record in duesRecords" :key="record.id" class="border-b">
              <td class="py-3">{{ record.name }}</td>
              <td class="py-3">¥{{ record.amount }}</td>
              <td class="py-3">¥{{ record.paidAmount || 0 }}</td>
              <td class="py-3">{{ record.paidDate ? formatDate(record.paidDate) : '-' }}</td>
              <td class="py-3">
                <span :class="getDuesStatusClass(record.status)">
                  {{ getDuesStatusText(record.status) }}
                </span>
              </td>
              <td class="py-3">
                <button 
                  v-if="record.status === 'unpaid'"
                  class="text-green-600 hover:text-green-800"
                  @click="recordPayment(record)"
                >
                  登记缴纳
                </button>
                <button 
                  v-else
                  class="text-blue-600 hover:text-blue-800"
                  @click="viewPaymentDetails(record)"
                >
                  查看
                </button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>

    <!-- 新增党员模态框 -->
    <div v-if="showNewMemberModal" class="modal-overlay">
      <div class="modal-content">
        <h3 class="text-xl font-bold mb-4">新增党员</h3>
        <form @submit.prevent="submitNewMember">
          <div class="mb-4">
            <label class="block mb-2">姓名</label>
            <input v-model="newMember.name" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">性别</label>
            <select v-model="newMember.gender" class="form-select" required>
              <option value="男">男</option>
              <option value="女">女</option>
            </select>
          </div>
          <div class="mb-4">
            <label class="block mb-2">出生日期</label>
            <input type="date" v-model="newMember.birthDate" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">入党时间</label>
            <input type="date" v-model="newMember.joinDate" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">身份证号</label>
            <input v-model="newMember.idCard" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">联系电话</label>
            <input v-model="newMember.phone" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">所属支部</label>
            <select v-model="newMember.branch" class="form-select" required>
              <option v-for="branch in branches" :key="branch.id" :value="branch.id">
                {{ branch.name }}
              </option>
            </select>
          </div>
          <div class="mb-4">
            <label class="block mb-2">党内职务</label>
            <select v-model="newMember.position" class="form-select" required>
              <option value="普通党员">普通党员</option>
              <option value="支部书记">支部书记</option>
              <option value="组织委员">组织委员</option>
              <option value="宣传委员">宣传委员</option>
            </select>
          </div>
          <div class="flex justify-end space-x-4">
            <button type="button" class="btn-secondary" @click="showNewMemberModal = false">
              取消
            </button>
            <button type="submit" class="btn-primary">
              提交
            </button>
          </div>
        </form>
      </div>
    </div>

    <!-- 组织关系转接模态框 -->
    <div v-if="showTransferModal" class="modal-overlay">
      <div class="modal-content">
        <h3 class="text-xl font-bold mb-4">组织关系转接</h3>
        <form @submit.prevent="submitTransfer">
          <div class="mb-4">
            <label class="block mb-2">转出党员</label>
            <select v-model="transfer.memberId" class="form-select" required>
              <option v-for="member in activeMembers" :key="member.id" :value="member.id">
                {{ member.name }} - {{ member.branch }}
              </option>
            </select>
          </div>
          <div class="mb-4">
            <label class="block mb-2">转入单位</label>
            <input v-model="transfer.targetOrg" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">转出原因</label>
            <textarea v-model="transfer.reason" class="form-textarea" rows="3" required></textarea>
          </div>
          <div class="mb-4">
            <label class="block mb-2">预计转出时间</label>
            <input type="date" v-model="transfer.date" class="form-input" required />
          </div>
          <div class="flex justify-end space-x-4">
            <button type="button" class="btn-secondary" @click="showTransferModal = false">
              取消
            </button>
            <button type="submit" class="btn-primary">
              提交
            </button>
          </div>
        </form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

const currentType = ref('info')
const showNewMemberModal = ref(false)
const showTransferModal = ref(false)
const searchQuery = ref('')
const filterStatus = ref('all')
const selectedYear = ref(new Date().getFullYear())
const selectedMonth = ref(new Date().getMonth() + 1)

const managementTypes = [
  { id: 'info', name: '党员信息' },
  { id: 'dues', name: '党费缴纳' },
  { id: 'transfer', name: '组织关系' },
  { id: 'statistics', name: '统计分析' }
]

// 党员数据
const members = ref([
  {
    id: 1,
    name: '张三',
    gender: '男',
    age: 45,
    joinDate: '2000-06-15',
    position: '支部书记',
    branch: '机关支部',
    status: 'active'
  },
  {
    id: 2,
    name: '李四',
    gender: '女',
    age: 35,
    joinDate: '2010-03-20',
    position: '组织委员',
    branch: '机关支部',
    status: 'active'
  }
])

// 党费记录
const duesRecords = ref([
  {
    id: 1,
    name: '张三',
    amount: 50,
    paidAmount: 50,
    paidDate: '2024-03-10',
    status: 'paid'
  },
  {
    id: 2,
    name: '李四',
    amount: 30,
    status: 'unpaid'
  }
])

// 党支部数据
const branches = ref([
  { id: 1, name: '机关支部' },
  { id: 2, name: '企业支部' },
  { id: 3, name: '社区支部' }
])

const newMember = ref({
  name: '',
  gender: '',
  birthDate: '',
  joinDate: '',
  idCard: '',
  phone: '',
  branch: '',
  position: ''
})

const transfer = ref({
  memberId: '',
  targetOrg: '',
  reason: '',
  date: ''
})

const years = computed(() => {
  const currentYear = new Date().getFullYear()
  return [currentYear - 1, currentYear, currentYear + 1]
})

const months = computed(() => Array.from({ length: 12 }, (_, i) => i + 1))

const filteredMembers = computed(() => {
  return members.value.filter(member => {
    const matchesSearch = member.name.includes(searchQuery.value) ||
      (member.idCard && member.idCard.includes(searchQuery.value))
    const matchesStatus = filterStatus.value === 'all' || member.status === filterStatus.value
    return matchesSearch && matchesStatus
  })
})

const activeMembers = computed(() => {
  return members.value.filter(member => member.status === 'active')
})

const getMemberStatusClass = (status) => {
  const classes = {
    active: 'text-green-600',
    transfer: 'text-yellow-600',
    retired: 'text-gray-600'
  }
  return classes[status] || ''
}

const getMemberStatusText = (status) => {
  const texts = {
    active: '正常',
    transfer: '转出',
    retired: '退休'
  }
  return texts[status] || status
}

const getDuesStatusClass = (status) => {
  const classes = {
    paid: 'text-green-600',
    unpaid: 'text-red-600',
    partial: 'text-yellow-600'
  }
  return classes[status] || ''
}

const getDuesStatusText = (status) => {
  const texts = {
    paid: '已缴纳',
    unpaid: '未缴纳',
    partial: '部分缴纳'
  }
  return texts[status] || status
}

const formatDate = (date) => {
  return new Date(date).toLocaleDateString('zh-CN')
}

const submitNewMember = () => {
  const birthDate = new Date(newMember.value.birthDate)
  const age = new Date().getFullYear() - birthDate.getFullYear()
  
  members.value.push({
    id: members.value.length + 1,
    ...newMember.value,
    age,
    status: 'active'
  })
  showNewMemberModal.value = false
  newMember.value = { name: '', gender: '', birthDate: '', joinDate: '', idCard: '', phone: '', branch: '', position: '' }
}

const submitTransfer = () => {
  const member = members.value.find(m => m.id === transfer.value.memberId)
  if (member) {
    member.status = 'transfer'
  }
  showTransferModal.value = false
  transfer.value = { memberId: '', targetOrg: '', reason: '', date: '' }
}

const viewMemberDetails = (member) => {
  console.log('查看党员详情:', member)
}

const editMember = (member) => {
  console.log('编辑党员信息:', member)
}

const recordPayment = (record) => {
  record.status = 'paid'
  record.paidAmount = record.amount
  record.paidDate = new Date().toISOString().split('T')[0]
}

const viewPaymentDetails = (record) => {
  console.log('查看缴费详情:', record)
}
</script>

<style scoped>
.management-type-btn {
  @apply px-4 py-2 rounded-lg border;
}

.management-type-btn.active {
  @apply bg-red-600 text-white border-red-600;
}

.btn-primary {
  @apply bg-red-600 text-white px-4 py-2 rounded-lg hover:bg-red-700;
}

.btn-secondary {
  @apply bg-gray-200 text-gray-700 px-4 py-2 rounded-lg hover:bg-gray-300;
}

.modal-overlay {
  @apply fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center;
}

.modal-content {
  @apply bg-white rounded-lg p-6 w-full max-w-lg;
}

.form-input,
.form-select,
.form-textarea {
  @apply w-full border rounded-lg px-3 py-2;
}
</style> 