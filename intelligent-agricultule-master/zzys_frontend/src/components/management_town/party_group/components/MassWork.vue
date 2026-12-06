<template>
  <div class="mass-work p-6">
    <div class="flex justify-between items-center mb-6">
      <h2 class="text-2xl font-bold">群众工作</h2>
      <div class="flex space-x-4">
        <button class="btn-primary" @click="showNewActivityModal = true">
          创建活动
        </button>
        <button class="btn-secondary" @click="showNewFeedbackModal = true">
          收集意见
        </button>
      </div>
    </div>

    <!-- 工作类型选择 -->
    <div class="flex space-x-4 mb-6">
      <button 
        v-for="type in workTypes" 
        :key="type.id"
        :class="['work-type-btn', { active: currentType === type.id }]"
        @click="currentType = type.id"
      >
        {{ type.name }}
      </button>
    </div>

    <!-- 活动管理 -->
    <div v-if="currentType === 'activity'" class="bg-white rounded-lg shadow-md p-6 mb-6">
      <div class="flex justify-between items-center mb-4">
        <h3 class="text-lg font-semibold">群众活动</h3>
        <div class="flex space-x-4">
          <input 
            v-model="searchActivity" 
            class="form-input w-64" 
            placeholder="搜索活动名称"
          />
          <select v-model="filterStatus" class="form-select w-32">
            <option value="all">全部状态</option>
            <option value="upcoming">即将开始</option>
            <option value="ongoing">进行中</option>
            <option value="completed">已结束</option>
          </select>
        </div>
      </div>
      <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        <div v-for="activity in filteredActivities" :key="activity.id" class="activity-card">
          <img :src="activity.image" :alt="activity.title" class="w-full h-48 object-cover rounded-t-lg" />
          <div class="p-4">
            <div class="activity-status" :class="getActivityStatusClass(activity.status)">
              {{ getActivityStatusText(activity.status) }}
            </div>
            <h4 class="text-lg font-semibold mb-2">{{ activity.title }}</h4>
            <p class="text-gray-600 mb-4">{{ activity.description }}</p>
            <div class="flex items-center text-sm text-gray-500 mb-2">
              <Calendar class="w-4 h-4 mr-1" />
              <span>{{ formatDate(activity.date) }}</span>
            </div>
            <div class="flex items-center text-sm text-gray-500 mb-4">
              <Users class="w-4 h-4 mr-1" />
              <span>{{ activity.participants }}人参与</span>
            </div>
            <div class="flex justify-between items-center">
              <button class="text-blue-600 hover:text-blue-800" @click="viewActivityDetails(activity)">
                查看详情
              </button>
              <button 
                v-if="activity.status !== 'completed'"
                class="text-green-600 hover:text-green-800" 
                @click="manageActivity(activity)"
              >
                管理
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 意见反馈 -->
    <div v-if="currentType === 'feedback'" class="bg-white rounded-lg shadow-md p-6 mb-6">
      <div class="flex justify-between items-center mb-4">
        <h3 class="text-lg font-semibold">意见反馈</h3>
        <div class="flex space-x-4">
          <select v-model="filterType" class="form-select w-32">
            <option value="all">全部类型</option>
            <option value="suggestion">建议</option>
            <option value="complaint">投诉</option>
            <option value="report">举报</option>
          </select>
        </div>
      </div>
      <div class="overflow-x-auto">
        <table class="min-w-full">
          <thead>
            <tr class="border-b">
              <th class="text-left py-3">反馈内容</th>
              <th class="text-left py-3">类型</th>
              <th class="text-left py-3">提交时间</th>
              <th class="text-left py-3">状态</th>
              <th class="text-left py-3">操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="feedback in filteredFeedbacks" :key="feedback.id" class="border-b">
              <td class="py-3">{{ feedback.content }}</td>
              <td class="py-3">{{ getFeedbackTypeText(feedback.type) }}</td>
              <td class="py-3">{{ formatDate(feedback.date) }}</td>
              <td class="py-3">
                <span :class="getFeedbackStatusClass(feedback.status)">
                  {{ getFeedbackStatusText(feedback.status) }}
                </span>
              </td>
              <td class="py-3">
                <button class="text-blue-600 hover:text-blue-800 mr-2" @click="viewFeedbackDetails(feedback)">
                  查看
                </button>
                <button 
                  v-if="feedback.status === 'pending'"
                  class="text-green-600 hover:text-green-800" 
                  @click="processFeedback(feedback)"
                >
                  处理
                </button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>

    <!-- 服务指南 -->
    <div v-if="currentType === 'guide'" class="bg-white rounded-lg shadow-md p-6">
      <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        <div v-for="guide in guides" :key="guide.id" class="guide-card">
          <div class="p-4">
            <h4 class="text-lg font-semibold mb-2">{{ guide.title }}</h4>
            <p class="text-gray-600 mb-4">{{ guide.description }}</p>
            <div class="space-y-2">
              <div v-for="(step, index) in guide.steps" :key="index" class="flex items-start">
                <div class="flex-shrink-0 w-6 h-6 rounded-full bg-blue-100 text-blue-600 flex items-center justify-center mr-2">
                  {{ index + 1 }}
                </div>
                <span class="text-gray-700">{{ step }}</span>
              </div>
            </div>
            <div class="mt-4">
              <button class="text-blue-600 hover:text-blue-800" @click="viewGuideDetails(guide)">
                查看详情
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 创建活动模态框 -->
    <div v-if="showNewActivityModal" class="modal-overlay">
      <div class="modal-content">
        <h3 class="text-xl font-bold mb-4">创建群众活动</h3>
        <form @submit.prevent="submitNewActivity">
          <div class="mb-4">
            <label class="block mb-2">活动名称</label>
            <input v-model="newActivity.title" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">活动简介</label>
            <textarea v-model="newActivity.description" class="form-textarea" rows="3" required></textarea>
          </div>
          <div class="mb-4">
            <label class="block mb-2">活动时间</label>
            <input type="datetime-local" v-model="newActivity.date" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">活动地点</label>
            <input v-model="newActivity.location" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">参与人数上限</label>
            <input type="number" v-model="newActivity.maxParticipants" class="form-input" required />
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

    <!-- 收集意见模态框 -->
    <div v-if="showNewFeedbackModal" class="modal-overlay">
      <div class="modal-content">
        <h3 class="text-xl font-bold mb-4">收集群众意见</h3>
        <form @submit.prevent="submitNewFeedback">
          <div class="mb-4">
            <label class="block mb-2">反馈类型</label>
            <select v-model="newFeedback.type" class="form-select" required>
              <option value="suggestion">建议</option>
              <option value="complaint">投诉</option>
              <option value="report">举报</option>
            </select>
          </div>
          <div class="mb-4">
            <label class="block mb-2">反馈内容</label>
            <textarea v-model="newFeedback.content" class="form-textarea" rows="6" required></textarea>
          </div>
          <div class="mb-4">
            <label class="block mb-2">联系方式</label>
            <input v-model="newFeedback.contact" class="form-input" placeholder="请留下您的联系方式" />
          </div>
          <div class="flex justify-end space-x-4">
            <button type="button" class="btn-secondary" @click="showNewFeedbackModal = false">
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
import { Calendar, Users } from 'lucide-vue-next'

const currentType = ref('activity')
const showNewActivityModal = ref(false)
const showNewFeedbackModal = ref(false)
const searchActivity = ref('')
const filterStatus = ref('all')
const filterType = ref('all')

const workTypes = [
  { id: 'activity', name: '活动管理' },
  { id: 'feedback', name: '意见反馈' },
  { id: 'guide', name: '服务指南' },
  { id: 'statistics', name: '工作统计' }
]

// 活动数据
const activities = ref([
  {
    id: 1,
    title: '文化下乡活动',
    description: '组织文艺演出、图书阅读等文化活动，丰富群众文化生活',
    date: '2024-03-20',
    location: '文化广场',
    participants: 120,
    status: 'upcoming',
    image: '/images/cultural-activity.jpg'
  },
  {
    id: 2,
    title: '健康义诊活动',
    description: '组织医疗专家开展义诊活动，为群众提供健康咨询服务',
    date: '2024-03-25',
    location: '社区服务中心',
    participants: 80,
    status: 'ongoing',
    image: '/images/medical-service.jpg'
  }
])

// 反馈数据
const feedbacks = ref([
  {
    id: 1,
    content: '建议增加社区体育设施',
    type: 'suggestion',
    date: '2024-03-15',
    status: 'pending'
  },
  {
    id: 2,
    content: '反映部分路段路灯不亮',
    type: 'complaint',
    date: '2024-03-16',
    status: 'processing'
  }
])

// 服务指南数据
const guides = ref([
  {
    id: 1,
    title: '便民服务指南',
    description: '办理各类证件和材料的流程说明',
    steps: [
      '准备身份证原件及复印件',
      '填写申请表',
      '提交材料并等待审核',
      '领取办理结果'
    ]
  },
  {
    id: 2,
    title: '政策咨询指南',
    description: '了解各项惠民政策的咨询方式',
    steps: [
      '查看政策公告',
      '电话预约咨询时间',
      '携带相关材料前往咨询',
      '获取政策解答'
    ]
  }
])

const newActivity = ref({
  title: '',
  description: '',
  date: '',
  location: '',
  maxParticipants: ''
})

const newFeedback = ref({
  type: '',
  content: '',
  contact: ''
})

const filteredActivities = computed(() => {
  return activities.value.filter(activity => {
    const matchesSearch = activity.title.toLowerCase().includes(searchActivity.value.toLowerCase())
    const matchesStatus = filterStatus.value === 'all' || activity.status === filterStatus.value
    return matchesSearch && matchesStatus
  })
})

const filteredFeedbacks = computed(() => {
  return feedbacks.value.filter(feedback => {
    return filterType.value === 'all' || feedback.type === filterType.value
  })
})

const getActivityStatusClass = (status) => {
  const classes = {
    upcoming: 'bg-blue-100 text-blue-600',
    ongoing: 'bg-green-100 text-green-600',
    completed: 'bg-gray-100 text-gray-600'
  }
  return classes[status] || ''
}

const getActivityStatusText = (status) => {
  const texts = {
    upcoming: '即将开始',
    ongoing: '进行中',
    completed: '已结束'
  }
  return texts[status] || status
}

const getFeedbackTypeText = (type) => {
  const texts = {
    suggestion: '建议',
    complaint: '投诉',
    report: '举报'
  }
  return texts[type] || type
}

const getFeedbackStatusClass = (status) => {
  const classes = {
    pending: 'text-yellow-600',
    processing: 'text-blue-600',
    completed: 'text-green-600',
    rejected: 'text-red-600'
  }
  return classes[status] || ''
}

const getFeedbackStatusText = (status) => {
  const texts = {
    pending: '待处理',
    processing: '处理中',
    completed: '已完成',
    rejected: '已驳回'
  }
  return texts[status] || status
}

const formatDate = (date) => {
  return new Date(date).toLocaleDateString('zh-CN')
}

const submitNewActivity = () => {
  activities.value.push({
    id: activities.value.length + 1,
    ...newActivity.value,
    participants: 0,
    status: 'upcoming',
    image: '/images/default-activity.jpg'
  })
  showNewActivityModal.value = false
  newActivity.value = { title: '', description: '', date: '', location: '', maxParticipants: '' }
}

const submitNewFeedback = () => {
  feedbacks.value.push({
    id: feedbacks.value.length + 1,
    ...newFeedback.value,
    date: new Date().toISOString().split('T')[0],
    status: 'pending'
  })
  showNewFeedbackModal.value = false
  newFeedback.value = { type: '', content: '', contact: '' }
}

const viewActivityDetails = (activity) => {
  console.log('查看活动详情:', activity)
}

const manageActivity = (activity) => {
  console.log('管理活动:', activity)
}

const viewFeedbackDetails = (feedback) => {
  console.log('查看反馈详情:', feedback)
}

const processFeedback = (feedback) => {
  console.log('处理反馈:', feedback)
}

const viewGuideDetails = (guide) => {
  console.log('查看指南详情:', guide)
}
</script>

<style scoped>
.work-type-btn {
  @apply px-4 py-2 rounded-lg border;
}

.work-type-btn.active {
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

.activity-card {
  @apply bg-white rounded-lg shadow-md overflow-hidden;
}

.activity-status {
  @apply absolute top-4 right-4 px-3 py-1 rounded-full text-sm font-medium;
}

.guide-card {
  @apply bg-white rounded-lg shadow-md;
}
</style> 