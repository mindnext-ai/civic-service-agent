<template>
  <div class="party-building p-6">
    <div class="flex justify-between items-center mb-6">
      <h2 class="text-2xl font-bold">党建工作</h2>
      <div class="flex space-x-4">
        <button class="btn-primary" @click="showNewActivityModal = true">
          创建活动
        </button>
        <button class="btn-secondary" @click="showNewMeetingModal = true">
          组织会议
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

    <!-- 组织生活 -->
    <div v-if="currentType === 'meeting'" class="bg-white rounded-lg shadow-md p-6 mb-6">
      <h3 class="text-lg font-semibold mb-4">组织生活会</h3>
      <div class="overflow-x-auto">
        <table class="min-w-full">
          <thead>
            <tr class="border-b">
              <th class="text-left py-3">会议编号</th>
              <th class="text-left py-3">会议主题</th>
              <th class="text-left py-3">会议类型</th>
              <th class="text-left py-3">召开时间</th>
              <th class="text-left py-3">参会人数</th>
              <th class="text-left py-3">状态</th>
              <th class="text-left py-3">操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="meeting in meetings" :key="meeting.id" class="border-b">
              <td class="py-3">{{ meeting.id }}</td>
              <td class="py-3">{{ meeting.title }}</td>
              <td class="py-3">{{ meeting.type }}</td>
              <td class="py-3">{{ formatDate(meeting.date) }}</td>
              <td class="py-3">{{ meeting.attendees }}/{{ meeting.total }}</td>
              <td class="py-3">
                <span :class="getStatusClass(meeting.status)">
                  {{ getStatusText(meeting.status) }}
                </span>
              </td>
              <td class="py-3">
                <button class="text-blue-600 hover:text-blue-800 mr-2" @click="viewMeetingDetails(meeting)">
                  查看
                </button>
                <button 
                  v-if="meeting.status === 'pending'"
                  class="text-green-600 hover:text-green-800"
                  @click="manageMeeting(meeting)"
                >
                  管理
                </button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>

    <!-- 主题活动 -->
    <div v-if="currentType === 'activity'" class="bg-white rounded-lg shadow-md p-6">
      <h3 class="text-lg font-semibold mb-4">主题活动</h3>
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
              参与人数: {{ activity.participants }}/{{ activity.capacity }}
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

    <!-- 创建活动模态框 -->
    <div v-if="showNewActivityModal" class="modal-overlay">
      <div class="modal-content">
        <h3 class="text-xl font-bold mb-4">创建主题活动</h3>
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
            <label class="block mb-2">计划人数</label>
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

    <!-- 组织会议模态框 -->
    <div v-if="showNewMeetingModal" class="modal-overlay">
      <div class="modal-content">
        <h3 class="text-xl font-bold mb-4">组织会议</h3>
        <form @submit.prevent="submitMeeting">
          <div class="mb-4">
            <label class="block mb-2">会议主题</label>
            <input v-model="newMeeting.title" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">会议类型</label>
            <select v-model="newMeeting.type" class="form-select" required>
              <option value="党员大会">党员大会</option>
              <option value="支部委员会">支部委员会</option>
              <option value="党小组会">党小组会</option>
              <option value="主题党日">主题党日</option>
            </select>
          </div>
          <div class="mb-4">
            <label class="block mb-2">会议日期</label>
            <input type="datetime-local" v-model="newMeeting.date" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">会议地点</label>
            <input v-model="newMeeting.location" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">参会人员</label>
            <select v-model="newMeeting.attendees" class="form-select" multiple required>
              <option v-for="member in partyMembers" :key="member.id" :value="member.id">
                {{ member.name }} - {{ member.position }}
              </option>
            </select>
          </div>
          <div class="mb-4">
            <label class="block mb-2">会议内容</label>
            <textarea v-model="newMeeting.content" class="form-textarea" rows="3" required></textarea>
          </div>
          <div class="flex justify-end space-x-4">
            <button type="button" class="btn-secondary" @click="showNewMeetingModal = false">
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
import { ref } from 'vue'
import { Calendar, MapPin } from 'lucide-vue-next'

const currentType = ref('meeting')
const showNewActivityModal = ref(false)
const showNewMeetingModal = ref(false)

const workTypes = [
  { id: 'meeting', name: '组织生活' },
  { id: 'activity', name: '主题活动' },
  { id: 'education', name: '党员教育' },
  { id: 'assessment', name: '党员考核' }
]

// 会议数据
const meetings = ref([
  {
    id: 'M2024001',
    title: '2024年第一季度党员大会',
    type: '党员大会',
    date: '2024-03-15 14:00',
    attendees: 45,
    total: 50,
    status: 'pending',
    location: '党群服务中心会议室'
  },
  {
    id: 'M2024002',
    title: '党史学习教育专题组织生活会',
    type: '主题党日',
    date: '2024-03-20 09:00',
    attendees: 48,
    total: 50,
    status: 'upcoming',
    location: '党群服务中心多功能厅'
  }
])

// 活动数据
const activities = ref([
  {
    id: 'A2024001',
    title: '"学党史、强信念、跟党走"主题教育活动',
    description: '开展党史学习教育，传承红色基因，坚定理想信念',
    date: '2024-04-01',
    location: '党群服务中心',
    capacity: 100,
    participants: 80,
    status: 'upcoming'
  },
  {
    id: 'A2024002',
    title: '"我为群众办实事"实践活动',
    description: '深入基层，走访群众，解决实际问题',
    date: '2024-04-15',
    location: '各社区',
    capacity: 50,
    participants: 45,
    status: 'registration'
  }
])

// 党员数据
const partyMembers = ref([
  { id: 1, name: '张三', position: '支部书记' },
  { id: 2, name: '李四', position: '组织委员' },
  { id: 3, name: '王五', position: '宣传委员' },
  // ... 更多党员数据
])

const newActivity = ref({
  title: '',
  description: '',
  date: '',
  location: '',
  capacity: ''
})

const newMeeting = ref({
  title: '',
  type: '',
  date: '',
  location: '',
  attendees: [],
  content: ''
})

const getStatusClass = (status) => {
  const classes = {
    pending: 'text-yellow-600',
    upcoming: 'text-blue-600',
    completed: 'text-green-600',
    cancelled: 'text-red-600'
  }
  return classes[status] || ''
}

const getStatusText = (status) => {
  const texts = {
    pending: '待召开',
    upcoming: '即将召开',
    completed: '已结束',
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
  return new Date(date).toLocaleString('zh-CN')
}

const submitActivity = () => {
  activities.value.push({
    id: `A${Date.now()}`,
    ...newActivity.value,
    participants: 0,
    status: 'registration'
  })
  showNewActivityModal.value = false
  newActivity.value = { title: '', description: '', date: '', location: '', capacity: '' }
}

const submitMeeting = () => {
  meetings.value.push({
    id: `M${Date.now()}`,
    ...newMeeting.value,
    attendees: newMeeting.value.attendees.length,
    total: partyMembers.value.length,
    status: 'pending'
  })
  showNewMeetingModal.value = false
  newMeeting.value = { title: '', type: '', date: '', location: '', attendees: [], content: '' }
}

const viewMeetingDetails = (meeting) => {
  console.log('查看会议详情:', meeting)
}

const manageMeeting = (meeting) => {
  console.log('管理会议:', meeting)
}

const manageActivity = (activity) => {
  console.log('管理活动:', activity)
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
  @apply bg-white rounded-lg p-6 shadow-md relative;
}

.activity-status {
  @apply absolute top-4 right-4 px-3 py-1 rounded-full text-sm font-medium;
}
</style> 