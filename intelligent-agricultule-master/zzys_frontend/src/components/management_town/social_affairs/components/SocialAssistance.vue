<template>
  <div class="social-assistance p-6">
    <div class="flex justify-between items-center mb-6">
      <h2 class="text-2xl font-bold">社会救助服务</h2>
      <button class="btn-primary" @click="showNewApplicationModal = true">
        新建救助申请
      </button>
    </div>

    <!-- 救助类型选择 -->
    <div class="flex space-x-4 mb-6">
      <button 
        v-for="type in assistanceTypes" 
        :key="type.id"
        :class="['assistance-type-btn', { active: currentType === type.id }]"
        @click="currentType = type.id"
      >
        {{ type.name }}
      </button>
    </div>

    <!-- 申请列表 -->
    <div class="bg-white rounded-lg shadow-md p-6">
      <div class="overflow-x-auto">
        <table class="min-w-full">
          <thead>
            <tr class="border-b">
              <th class="text-left py-3">申请编号</th>
              <th class="text-left py-3">申请人</th>
              <th class="text-left py-3">救助类型</th>
              <th class="text-left py-3">申请时间</th>
              <th class="text-left py-3">状态</th>
              <th class="text-left py-3">操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="application in filteredApplications" :key="application.id" class="border-b">
              <td class="py-3">{{ application.id }}</td>
              <td class="py-3">{{ application.applicant }}</td>
              <td class="py-3">{{ getTypeName(application.type) }}</td>
              <td class="py-3">{{ formatDate(application.applyDate) }}</td>
              <td class="py-3">
                <span :class="getStatusClass(application.status)">
                  {{ getStatusText(application.status) }}
                </span>
              </td>
              <td class="py-3">
                <button class="text-blue-600 hover:text-blue-800 mr-2" @click="viewDetails(application)">
                  查看
                </button>
                <button 
                  v-if="application.status === 'pending'"
                  class="text-green-600 hover:text-green-800"
                  @click="processApplication(application)"
                >
                  处理
                </button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>

    <!-- 新建申请模态框 -->
    <div v-if="showNewApplicationModal" class="modal-overlay">
      <div class="modal-content">
        <h3 class="text-xl font-bold mb-4">新建救助申请</h3>
        <form @submit.prevent="submitApplication">
          <div class="mb-4">
            <label class="block mb-2">申请人姓名</label>
            <input v-model="newApplication.applicant" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">救助类型</label>
            <select v-model="newApplication.type" class="form-select" required>
              <option v-for="type in assistanceTypes" :key="type.id" :value="type.id">
                {{ type.name }}
              </option>
            </select>
          </div>
          <div class="mb-4">
            <label class="block mb-2">申请原因</label>
            <textarea v-model="newApplication.reason" class="form-textarea" rows="3" required></textarea>
          </div>
          <div class="flex justify-end space-x-4">
            <button type="button" class="btn-secondary" @click="showNewApplicationModal = false">
              取消
            </button>
            <button type="submit" class="btn-primary">
              提交申请
            </button>
          </div>
        </form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

const currentType = ref('all')
const showNewApplicationModal = ref(false)

const assistanceTypes = [
  { id: 'all', name: '全部' },
  { id: 'dibao', name: '低保救助' },
  { id: 'temporary', name: '临时救助' },
  { id: 'medical', name: '医疗救助' },
  { id: 'education', name: '教育救助' },
  { id: 'housing', name: '住房救助' }
]

const applications = ref([
  {
    id: 'A2024001',
    applicant: '张三',
    type: 'dibao',
    applyDate: '2024-03-15',
    status: 'pending'
  },
  {
    id: 'A2024002',
    applicant: '李四',
    type: 'medical',
    applyDate: '2024-03-14',
    status: 'approved'
  }
])

const newApplication = ref({
  applicant: '',
  type: '',
  reason: ''
})

const filteredApplications = computed(() => {
  if (currentType.value === 'all') {
    return applications.value
  }
  return applications.value.filter(app => app.type === currentType.value)
})

const getTypeName = (typeId) => {
  const type = assistanceTypes.find(t => t.id === typeId)
  return type ? type.name : typeId
}

const getStatusClass = (status) => {
  const classes = {
    pending: 'text-yellow-600',
    approved: 'text-green-600',
    rejected: 'text-red-600'
  }
  return classes[status] || ''
}

const getStatusText = (status) => {
  const texts = {
    pending: '待审核',
    approved: '已通过',
    rejected: '已拒绝'
  }
  return texts[status] || status
}

const formatDate = (date) => {
  return new Date(date).toLocaleDateString('zh-CN')
}

const submitApplication = () => {
  // 这里添加提交申请的逻辑
  applications.value.push({
    id: `A${Date.now()}`,
    ...newApplication.value,
    applyDate: new Date().toISOString().split('T')[0],
    status: 'pending'
  })
  showNewApplicationModal.value = false
  newApplication.value = { applicant: '', type: '', reason: '' }
}

const viewDetails = (application) => {
  // 实现查看详情的逻辑
  console.log('查看申请详情:', application)
}

const processApplication = (application) => {
  // 实现处理申请的逻辑
  console.log('处理申请:', application)
}
</script>

<style scoped>
.assistance-type-btn {
  @apply px-4 py-2 rounded-lg border;
}

.assistance-type-btn.active {
  @apply bg-blue-600 text-white border-blue-600;
}

.btn-primary {
  @apply bg-blue-600 text-white px-4 py-2 rounded-lg hover:bg-blue-700;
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