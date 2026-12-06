<template>
  <div class="disability-service p-6">
    <div class="flex justify-between items-center mb-6">
      <h2 class="text-2xl font-bold">残疾人服务</h2>
      <div class="flex space-x-4">
        <button class="btn-primary" @click="showNewCertificateModal = true">
          证件办理
        </button>
        <button class="btn-secondary" @click="showNewSubsidyModal = true">
          补贴申请
        </button>
      </div>
    </div>

    <!-- 服务类型选择 -->
    <div class="flex space-x-4 mb-6">
      <button 
        v-for="type in serviceTypes" 
        :key="type.id"
        :class="['service-type-btn', { active: currentType === type.id }]"
        @click="currentType = type.id"
      >
        {{ type.name }}
      </button>
    </div>

    <!-- 服务列表 -->
    <div class="bg-white rounded-lg shadow-md p-6">
      <div class="overflow-x-auto">
        <table class="min-w-full">
          <thead>
            <tr class="border-b">
              <th class="text-left py-3">服务编号</th>
              <th class="text-left py-3">服务对象</th>
              <th class="text-left py-3">服务类型</th>
              <th class="text-left py-3">申请时间</th>
              <th class="text-left py-3">状态</th>
              <th class="text-left py-3">操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="service in filteredServices" :key="service.id" class="border-b">
              <td class="py-3">{{ service.id }}</td>
              <td class="py-3">{{ service.name }}</td>
              <td class="py-3">{{ getTypeName(service.type) }}</td>
              <td class="py-3">{{ formatDate(service.applyDate) }}</td>
              <td class="py-3">
                <span :class="getStatusClass(service.status)">
                  {{ getStatusText(service.status) }}
                </span>
              </td>
              <td class="py-3">
                <button class="text-blue-600 hover:text-blue-800 mr-2" @click="viewDetails(service)">
                  查看
                </button>
                <button 
                  v-if="service.status === 'pending'"
                  class="text-green-600 hover:text-green-800"
                  @click="processService(service)"
                >
                  处理
                </button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>

    <!-- 证件办理模态框 -->
    <div v-if="showNewCertificateModal" class="modal-overlay">
      <div class="modal-content">
        <h3 class="text-xl font-bold mb-4">残疾证办理</h3>
        <form @submit.prevent="submitCertificate">
          <div class="mb-4">
            <label class="block mb-2">姓名</label>
            <input v-model="newCertificate.name" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">身份证号</label>
            <input v-model="newCertificate.idCard" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">残疾类别</label>
            <select v-model="newCertificate.category" class="form-select" required>
              <option value="visual">视力残疾</option>
              <option value="hearing">听力残疾</option>
              <option value="speech">言语残疾</option>
              <option value="physical">肢体残疾</option>
              <option value="intellectual">智力残疾</option>
              <option value="mental">精神残疾</option>
              <option value="multiple">多重残疾</option>
            </select>
          </div>
          <div class="mb-4">
            <label class="block mb-2">残疾等级</label>
            <select v-model="newCertificate.level" class="form-select" required>
              <option value="1">一级</option>
              <option value="2">二级</option>
              <option value="3">三级</option>
              <option value="4">四级</option>
            </select>
          </div>
          <div class="flex justify-end space-x-4">
            <button type="button" class="btn-secondary" @click="showNewCertificateModal = false">
              取消
            </button>
            <button type="submit" class="btn-primary">
              提交申请
            </button>
          </div>
        </form>
      </div>
    </div>

    <!-- 补贴申请模态框 -->
    <div v-if="showNewSubsidyModal" class="modal-overlay">
      <div class="modal-content">
        <h3 class="text-xl font-bold mb-4">残疾人补贴申请</h3>
        <form @submit.prevent="submitSubsidy">
          <div class="mb-4">
            <label class="block mb-2">姓名</label>
            <input v-model="newSubsidy.name" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">残疾证号</label>
            <input v-model="newSubsidy.certificateNo" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">补贴类型</label>
            <select v-model="newSubsidy.type" class="form-select" required>
              <option value="living">生活补贴</option>
              <option value="nursing">护理补贴</option>
              <option value="education">教育补贴</option>
              <option value="rehabilitation">康复补贴</option>
              <option value="employment">就业补贴</option>
            </select>
          </div>
          <div class="mb-4">
            <label class="block mb-2">申请原因</label>
            <textarea v-model="newSubsidy.reason" class="form-textarea" rows="3" required></textarea>
          </div>
          <div class="flex justify-end space-x-4">
            <button type="button" class="btn-secondary" @click="showNewSubsidyModal = false">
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
const showNewCertificateModal = ref(false)
const showNewSubsidyModal = ref(false)

const serviceTypes = [
  { id: 'all', name: '全部' },
  { id: 'certificate', name: '证件办理' },
  { id: 'subsidy', name: '补贴发放' },
  { id: 'rehabilitation', name: '康复服务' },
  { id: 'employment', name: '就业服务' },
  { id: 'assistance', name: '辅助器具' }
]

const services = ref([
  {
    id: 'D2024001',
    name: '张三',
    type: 'certificate',
    applyDate: '2024-03-15',
    status: 'pending'
  },
  {
    id: 'D2024002',
    name: '李四',
    type: 'subsidy',
    applyDate: '2024-03-14',
    status: 'approved'
  }
])

const newCertificate = ref({
  name: '',
  idCard: '',
  category: '',
  level: ''
})

const newSubsidy = ref({
  name: '',
  certificateNo: '',
  type: '',
  reason: ''
})

const filteredServices = computed(() => {
  if (currentType.value === 'all') {
    return services.value
  }
  return services.value.filter(service => service.type === currentType.value)
})

const getTypeName = (typeId) => {
  const type = serviceTypes.find(t => t.id === typeId)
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

const submitCertificate = () => {
  services.value.push({
    id: `D${Date.now()}`,
    name: newCertificate.value.name,
    type: 'certificate',
    applyDate: new Date().toISOString().split('T')[0],
    status: 'pending'
  })
  showNewCertificateModal.value = false
  newCertificate.value = { name: '', idCard: '', category: '', level: '' }
}

const submitSubsidy = () => {
  services.value.push({
    id: `D${Date.now()}`,
    name: newSubsidy.value.name,
    type: 'subsidy',
    applyDate: new Date().toISOString().split('T')[0],
    status: 'pending'
  })
  showNewSubsidyModal.value = false
  newSubsidy.value = { name: '', certificateNo: '', type: '', reason: '' }
}

const viewDetails = (service) => {
  console.log('查看服务详情:', service)
}

const processService = (service) => {
  console.log('处理服务:', service)
}
</script>

<style scoped>
.service-type-btn {
  @apply px-4 py-2 rounded-lg border;
}

.service-type-btn.active {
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