<template>
  <div class="propaganda p-6">
    <div class="flex justify-between items-center mb-6">
      <h2 class="text-2xl font-bold">宣传教育</h2>
      <div class="flex space-x-4">
        <button class="btn-primary" @click="showNewArticleModal = true">
          发布文章
        </button>
        <button class="btn-secondary" @click="showNewCourseModal = true">
          创建课程
        </button>
      </div>
    </div>

    <!-- 宣传类型选择 -->
    <div class="flex space-x-4 mb-6">
      <button 
        v-for="type in propagandaTypes" 
        :key="type.id"
        :class="['propaganda-type-btn', { active: currentType === type.id }]"
        @click="currentType = type.id"
      >
        {{ type.name }}
      </button>
    </div>

    <!-- 理论学习 -->
    <div v-if="currentType === 'theory'" class="bg-white rounded-lg shadow-md p-6 mb-6">
      <div class="flex justify-between items-center mb-4">
        <h3 class="text-lg font-semibold">理论学习</h3>
        <div class="flex space-x-4">
          <input 
            v-model="searchTheory" 
            class="form-input w-64" 
            placeholder="搜索学习内容"
          />
          <select v-model="filterCategory" class="form-select w-32">
            <option value="all">全部类型</option>
            <option value="document">文件</option>
            <option value="video">视频</option>
            <option value="course">课程</option>
          </select>
        </div>
      </div>
      <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        <div v-for="item in filteredTheoryItems" :key="item.id" class="theory-card">
          <div class="theory-tag" :class="getTheoryTagClass(item.category)">
            {{ getTheoryTagText(item.category) }}
          </div>
          <h4 class="text-lg font-semibold mb-2">{{ item.title }}</h4>
          <p class="text-gray-600 mb-4 line-clamp-2">{{ item.description }}</p>
          <div class="flex items-center justify-between text-sm text-gray-500">
            <div class="flex items-center">
              <Clock class="w-4 h-4 mr-1" />
              <span>{{ formatDate(item.date) }}</span>
            </div>
            <div class="flex items-center">
              <Eye class="w-4 h-4 mr-1" />
              <span>{{ item.views }}次学习</span>
            </div>
          </div>
          <div class="mt-4">
            <button class="text-blue-600 hover:text-blue-800" @click="startLearning(item)">
              开始学习
            </button>
          </div>
        </div>
      </div>
    </div>

    <!-- 政策宣传 -->
    <div v-if="currentType === 'policy'" class="bg-white rounded-lg shadow-md p-6 mb-6">
      <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        <div v-for="policy in policies" :key="policy.id" class="policy-card">
          <img :src="policy.image" :alt="policy.title" class="w-full h-48 object-cover rounded-t-lg" />
          <div class="p-4">
            <h4 class="text-lg font-semibold mb-2">{{ policy.title }}</h4>
            <p class="text-gray-600 mb-4">{{ policy.description }}</p>
            <div class="flex items-center text-sm text-gray-500 mb-2">
              <Calendar class="w-4 h-4 mr-1" />
              <span>{{ formatDate(policy.date) }}</span>
            </div>
            <div class="flex justify-between items-center">
              <button class="text-blue-600 hover:text-blue-800" @click="viewPolicyDetails(policy)">
                查看详情
              </button>
              <button class="text-green-600 hover:text-green-800" @click="sharePolicyContent(policy)">
                分享
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 思想引导 -->
    <div v-if="currentType === 'thought'" class="bg-white rounded-lg shadow-md p-6">
      <div class="mb-6">
        <h3 class="text-lg font-semibold mb-4">主题教育</h3>
        <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-4">
          <div v-for="stat in educationStats" :key="stat.id" class="stat-card">
            <div class="text-2xl font-bold text-blue-600">{{ stat.value }}</div>
            <div class="text-gray-600">{{ stat.label }}</div>
          </div>
        </div>
      </div>
      <div class="overflow-x-auto">
        <table class="min-w-full">
          <thead>
            <tr class="border-b">
              <th class="text-left py-3">主题</th>
              <th class="text-left py-3">开展时间</th>
              <th class="text-left py-3">参与人数</th>
              <th class="text-left py-3">状态</th>
              <th class="text-left py-3">操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="education in educations" :key="education.id" class="border-b">
              <td class="py-3">{{ education.title }}</td>
              <td class="py-3">{{ formatDate(education.date) }}</td>
              <td class="py-3">{{ education.participants }}</td>
              <td class="py-3">
                <span :class="getEducationStatusClass(education.status)">
                  {{ getEducationStatusText(education.status) }}
                </span>
              </td>
              <td class="py-3">
                <button class="text-blue-600 hover:text-blue-800 mr-2" @click="viewEducationDetails(education)">
                  查看
                </button>
                <button 
                  v-if="education.status === 'ongoing'"
                  class="text-green-600 hover:text-green-800"
                  @click="manageEducation(education)"
                >
                  管理
                </button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>

    <!-- 发布文章模态框 -->
    <div v-if="showNewArticleModal" class="modal-overlay">
      <div class="modal-content">
        <h3 class="text-xl font-bold mb-4">发布文章</h3>
        <form @submit.prevent="submitNewArticle">
          <div class="mb-4">
            <label class="block mb-2">标题</label>
            <input v-model="newArticle.title" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">类型</label>
            <select v-model="newArticle.category" class="form-select" required>
              <option value="document">文件</option>
              <option value="video">视频</option>
              <option value="course">课程</option>
            </select>
          </div>
          <div class="mb-4">
            <label class="block mb-2">内容</label>
            <textarea v-model="newArticle.content" class="form-textarea" rows="6" required></textarea>
          </div>
          <div class="flex justify-end space-x-4">
            <button type="button" class="btn-secondary" @click="showNewArticleModal = false">
              取消
            </button>
            <button type="submit" class="btn-primary">
              发布
            </button>
          </div>
        </form>
      </div>
    </div>

    <!-- 创建课程模态框 -->
    <div v-if="showNewCourseModal" class="modal-overlay">
      <div class="modal-content">
        <h3 class="text-xl font-bold mb-4">创建课程</h3>
        <form @submit.prevent="submitNewCourse">
          <div class="mb-4">
            <label class="block mb-2">课程名称</label>
            <input v-model="newCourse.title" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">课程简介</label>
            <textarea v-model="newCourse.description" class="form-textarea" rows="3" required></textarea>
          </div>
          <div class="mb-4">
            <label class="block mb-2">课程时长（分钟）</label>
            <input type="number" v-model="newCourse.duration" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">开课时间</label>
            <input type="datetime-local" v-model="newCourse.startTime" class="form-input" required />
          </div>
          <div class="flex justify-end space-x-4">
            <button type="button" class="btn-secondary" @click="showNewCourseModal = false">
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

<script>
export default {
  name: 'PropagandaEducation'
}
</script>

<script setup>
import { ref, computed } from 'vue'
import { Clock, Eye, Calendar } from 'lucide-vue-next'

const currentType = ref('theory')
const showNewArticleModal = ref(false)
const showNewCourseModal = ref(false)
const searchTheory = ref('')
const filterCategory = ref('all')

const propagandaTypes = [
  { id: 'theory', name: '理论学习' },
  { id: 'policy', name: '政策宣传' },
  { id: 'thought', name: '思想引导' },
  { id: 'education', name: '主题教育' }
]

// 理论学习数据
const theoryItems = ref([
  {
    id: 1,
    title: '习近平新时代中国特色社会主义思想学习纲要',
    description: '深入学习贯彻习近平新时代中国特色社会主义思想的重要读本',
    category: 'document',
    date: '2024-03-01',
    views: 156
  },
  {
    id: 2,
    title: '党的二十大精神解读',
    description: '全面解读党的二十大报告，深入理解新时代新征程的使命任务',
    category: 'video',
    date: '2024-03-05',
    views: 89
  }
])

// 政策宣传数据
const policies = ref([
  {
    id: 1,
    title: '乡村振兴战略实施方案',
    description: '全面推进乡村振兴战略，加快农业农村现代化',
    date: '2024-03-10',
    image: '/images/rural-development.jpg'
  },
  {
    id: 2,
    title: '基层治理创新举措',
    description: '创新基层治理方式，提升治理能力和水平',
    date: '2024-03-12',
    image: '/images/governance.jpg'
  }
])

// 主题教育数据
const educations = ref([
  {
    id: 1,
    title: '"不忘初心、牢记使命"主题教育',
    date: '2024-03-15',
    participants: 50,
    status: 'ongoing'
  },
  {
    id: 2,
    title: '"学党史、强信念、跟党走"主题教育',
    date: '2024-03-20',
    participants: 45,
    status: 'upcoming'
  }
])

// 教育统计数据
const educationStats = ref([
  { id: 1, label: '在学党员', value: 156 },
  { id: 2, label: '学习课程', value: 25 },
  { id: 3, label: '学习时长', value: '1280h' },
  { id: 4, label: '合格率', value: '98%' }
])

const newArticle = ref({
  title: '',
  category: '',
  content: ''
})

const newCourse = ref({
  title: '',
  description: '',
  duration: '',
  startTime: ''
})

const filteredTheoryItems = computed(() => {
  return theoryItems.value.filter(item => {
    const matchesSearch = item.title.toLowerCase().includes(searchTheory.value.toLowerCase())
    const matchesCategory = filterCategory.value === 'all' || item.category === filterCategory.value
    return matchesSearch && matchesCategory
  })
})

const getTheoryTagClass = (category) => {
  const classes = {
    document: 'bg-blue-100 text-blue-600',
    video: 'bg-green-100 text-green-600',
    course: 'bg-purple-100 text-purple-600'
  }
  return classes[category] || ''
}

const getTheoryTagText = (category) => {
  const texts = {
    document: '文件',
    video: '视频',
    course: '课程'
  }
  return texts[category] || category
}

const getEducationStatusClass = (status) => {
  const classes = {
    ongoing: 'text-green-600',
    upcoming: 'text-blue-600',
    completed: 'text-gray-600'
  }
  return classes[status] || ''
}

const getEducationStatusText = (status) => {
  const texts = {
    ongoing: '进行中',
    upcoming: '即将开始',
    completed: '已结束'
  }
  return texts[status] || status
}

const formatDate = (date) => {
  return new Date(date).toLocaleDateString('zh-CN')
}

const submitNewArticle = () => {
  theoryItems.value.push({
    id: theoryItems.value.length + 1,
    ...newArticle.value,
    date: new Date().toISOString().split('T')[0],
    views: 0
  })
  showNewArticleModal.value = false
  newArticle.value = { title: '', category: '', content: '' }
}

const submitNewCourse = () => {
  theoryItems.value.push({
    id: theoryItems.value.length + 1,
    title: newCourse.value.title,
    description: newCourse.value.description,
    category: 'course',
    date: new Date(newCourse.value.startTime).toISOString().split('T')[0],
    views: 0
  })
  showNewCourseModal.value = false
  newCourse.value = { title: '', description: '', duration: '', startTime: '' }
}

const startLearning = (item) => {
  console.log('开始学习:', item)
}

const viewPolicyDetails = (policy) => {
  console.log('查看政策详情:', policy)
}

const sharePolicyContent = (policy) => {
  console.log('分享政策内容:', policy)
}

const viewEducationDetails = (education) => {
  console.log('查看教育详情:', education)
}

const manageEducation = (education) => {
  console.log('管理教育活动:', education)
}
</script>

<style scoped>
.propaganda-type-btn {
  @apply px-4 py-2 rounded-lg border;
}

.propaganda-type-btn.active {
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

.theory-card {
  @apply bg-white rounded-lg p-6 shadow-md relative;
}

.theory-tag {
  @apply absolute top-4 right-4 px-3 py-1 rounded-full text-sm font-medium;
}

.policy-card {
  @apply bg-white rounded-lg shadow-md overflow-hidden;
}

.stat-card {
  @apply bg-white rounded-lg p-6 shadow-md text-center;
}
</style> 