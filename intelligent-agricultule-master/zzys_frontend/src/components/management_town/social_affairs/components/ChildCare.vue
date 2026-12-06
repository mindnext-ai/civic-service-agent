<template>
  <div class="child-care p-6">
    <div class="flex justify-between items-center mb-6">
      <h2 class="text-2xl font-bold">儿童关爱服务</h2>
      <div class="flex space-x-4">
        <button class="btn-primary" @click="showNewCaseModal = true">
          新增个案
        </button>
        <button class="btn-secondary" @click="showNewActivityModal = true">
          创建活动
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

    <!-- 个案列表 -->
    <div v-if="currentType === 'case'" class="bg-white rounded-lg shadow-md p-6 mb-6">
      <h3 class="text-lg font-semibold mb-4">困境儿童个案</h3>
      <div class="overflow-x-auto">
        <table class="min-w-full">
          <thead>
            <tr class="border-b">
              <th class="text-left py-3">个案编号</th>
              <th class="text-left py-3">儿童姓名</th>
              <th class="text-left py-3">年龄</th>
              <th class="text-left py-3">监护人</th>
              <th class="text-left py-3">困境类型</th>
              <th class="text-left py-3">状态</th>
              <th class="text-left py-3">操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="case_ in filteredCases" :key="case_.id" class="border-b">
              <td class="py-3">{{ case_.id }}</td>
              <td class="py-3">{{ case_.childName }}</td>
              <td class="py-3">{{ case_.age }}</td>
              <td class="py-3">{{ case_.guardian }}</td>
              <td class="py-3">{{ case_.type }}</td>
              <td class="py-3">
                <span :class="getStatusClass(case_.status)">
                  {{ getStatusText(case_.status) }}
                </span>
              </td>
              <td class="py-3">
                <button class="text-blue-600 hover:text-blue-800 mr-2" @click="viewCaseDetails(case_)">
                  查看
                </button>
                <button 
                  v-if="case_.status === 'pending'"
                  class="text-green-600 hover:text-green-800"
                  @click="processCase(case_)"
                >
                  处理
                </button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>

    <!-- 活动列表 -->
    <div v-if="currentType === 'activity'" class="bg-white rounded-lg shadow-md p-6">
      <h3 class="text-lg font-semibold mb-4">关爱活动</h3>
      <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        <div v-for="activity in activities" :key="activity.id" class="activity-card">
          <div class="activity-status" :class="getActivityStatusClass(activity.status)">
            {{ getActivityStatusText(activity.status) }}
          </div>
          <h4 class="text-lg font-semibold mb-2">{{ activity.title }}</h4>
          <p class="text-gray-600 mb-4">{{ activity.description }}</p>
          <div class="flex items-center text-sm text-gray-500 mb-2">
            <Calendar class="w-4 h-4 mr-2" />
            <span>{{ formatDate(activity.date) }}</span>
          </div>
          <div class="flex items-center text-sm text-gray-500 mb-4">
            <MapPin class="w-4 h-4 mr-2" />
            <span>{{ activity.location }}</span>
          </div>
          <div class="flex justify-between items-center">
            <span class="text-sm">
              已报名: {{ activity.registered }}/{{ activity.capacity }}
            </span>
            <button 
              class="btn-primary text-sm"
              :disabled="activity.status === 'completed'"
              @click="manageActivity(activity)"
            >
              管理活动
            </button>
          </div>
        </div>
      </div>
    </div>

    <!-- 新增个案模态框 -->
    <div v-if="showNewCaseModal" class="modal-overlay">
      <div class="modal-content">
        <h3 class="text-xl font-bold mb-4">新增困境儿童个案</h3>
        <form @submit.prevent="submitCase">
          <div class="mb-4">
            <label class="block mb-2">儿童姓名</label>
            <input v-model="newCase.childName" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">年龄</label>
            <input type="number" v-model="newCase.age" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">监护人姓名</label>
            <input v-model="newCase.guardian" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">困境类型</label>
            <select v-model="newCase.type" class="form-select" required>
              <option value="orphan">孤儿</option>
              <option value="disabled">残疾儿童</option>
              <option value="poverty">贫困家庭</option>
              <option value="singleParent">单亲家庭</option>
              <option value="leftBehind">留守儿童</option>
            </select>
          </div>
          <div class="mb-4">
            <label class="block mb-2">具体情况</label>
            <textarea v-model="newCase.description" class="form-textarea" rows="3" required></textarea>
          </div>
          <div class="flex justify-end space-x-4">
            <button type="button" class="btn-secondary" @click="showNewCaseModal = false">
              取消
            </button>
            <button type="submit" class="btn-primary">
              提交
            </button>
          </div>
        </form>
      </div>
    </div>

    <!-- 创建活动模态框 -->
    <div v-if="showNewActivityModal" class="modal-overlay">
      <div class="modal-content">
        <h3 class="text-xl font-bold mb-4">创建关爱活动</h3>
        <form @submit.prevent="submitActivity">
          <div class="mb-4">
            <label class="block mb-2">活动名称</label>
            <input v-model="newActivity.title" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">活动描述</label>
            <textarea v-model="newActivity.description" class="form-textarea" rows="3" required></textarea>
          </div>
          <div class="mb-4">
            <label class="block mb-2">活动日期</label>
            <input type="date" v-model="newActivity.date" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">活动地点</label>
            <input v-model="newActivity.location" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">活动人数</label>
            <input type="number" v-model="newActivity.capacity" class="form-input" required />
          </div>
          <div class="flex justify-end space-x-4">
            <button type="button" class="btn-secondary" @click="showNewActivityModal = false">
              取消
            </button>
            <button type="submit" class="btn-primary">
              创建
            </button>
          </div>
        </form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { Calendar, MapPin } from 'lucide-vue-next'

const currentType = ref('case')
const showNewCaseModal = ref(false)
const showNewActivityModal = ref(false)

const serviceTypes = [
  { id: 'case', name: '个案管理' },
  { id: 'activity', name: '关爱活动' },
  { id: 'volunteer', name: '志愿者' },
  { id: 'donation', name: '爱心捐赠' }
]

// 个案数据
const cases = ref([
  {
    id: 'C2024001',
    childName: '小明',
    age: 10,
    guardian: '张三',
    type: '留守儿童',
    status: 'pending',
    description: '父母在外务工，由祖父母照顾'
  },
  {
    id: 'C2024002',
    childName: '小红',
    age: 8,
    guardian: '李四',
    type: '贫困家庭',
    status: 'processing',
    description: '单亲家庭，经济困难'
  }
])

// 活动数据
const activities = ref([
  {
    id: 'A2024001',
    title: '六一儿童节关爱活动',
    description: '为困境儿童举办游园会，发放节日礼物',
    date: '2024-06-01',
    location: '镇文化中心',
    capacity: 50,
    registered: 30,
    status: 'upcoming'
  },
  {
    id: 'A2024002',
    title: '暑期助学活动',
    description: '为困境儿童提供免费课业辅导',
    date: '2024-07-15',
    location: '镇中心小学',
    capacity: 30,
    registered: 25,
    status: 'registration'
  }
])

const newCase = ref({
  childName: '',
  age: '',
  guardian: '',
  type: '',
  description: ''
})

const newActivity = ref({
  title: '',
  description: '',
  date: '',
  location: '',
  capacity: ''
})

const filteredCases = computed(() => cases.value)

const getStatusClass = (status) => {
  const classes = {
    pending: 'text-yellow-600',
    processing: 'text-blue-600',
    completed: 'text-green-600',
    cancelled: 'text-red-600'
  }
  return classes[status] || ''
}

const getStatusText = (status) => {
  const texts = {
    pending: '待处理',
    processing: '处理中',
    completed: '已完成',
    cancelled: '已取消'
  }
  return texts[status] || status
}

const getActivityStatusClass = (status) => {
  const classes = {
    upcoming: 'bg-blue-100 text-blue-600',
    registration: 'bg-green-100 text-green-600',
    completed: 'bg-gray-100 text-gray-600',
    cancelled: 'bg-red-100 text-red-600'
  }
  return classes[status] || ''
}

const getActivityStatusText = (status) => {
  const texts = {
    upcoming: '即将开始',
    registration: '报名中',
    completed: '已结束',
    cancelled: '已取消'
  }
  return texts[status] || status
}

const formatDate = (date) => {
  return new Date(date).toLocaleDateString('zh-CN')
}

const submitCase = () => {
  cases.value.push({
    id: `C${Date.now()}`,
    ...newCase.value,
    status: 'pending'
  })
  showNewCaseModal.value = false
  newCase.value = { childName: '', age: '', guardian: '', type: '', description: '' }
}

const submitActivity = () => {
  activities.value.push({
    id: `A${Date.now()}`,
    ...newActivity.value,
    registered: 0,
    status: 'registration'
  })
  showNewActivityModal.value = false
  newActivity.value = { title: '', description: '', date: '', location: '', capacity: '' }
}

const viewCaseDetails = (case_) => {
  console.log('查看个案详情:', case_)
}

const processCase = (case_) => {
  console.log('处理个案:', case_)
}

const manageActivity = (activity) => {
  console.log('管理活动:', activity)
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

.activity-card {
  @apply bg-white rounded-lg p-6 shadow-md relative;
}

.activity-status {
  @apply absolute top-4 right-4 px-3 py-1 rounded-full text-sm font-medium;
}
</style> 