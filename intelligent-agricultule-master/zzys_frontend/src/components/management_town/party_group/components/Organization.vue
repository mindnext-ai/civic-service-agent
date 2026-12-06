<template>
  <div class="organization p-6">
    <div class="flex justify-between items-center mb-6">
      <h2 class="text-2xl font-bold">组织建设</h2>
      <div class="flex space-x-4">
        <button class="btn-primary" @click="showNewBranchModal = true">
          新建支部
        </button>
        <button class="btn-secondary" @click="showNewSystemModal = true">
          制度建设
        </button>
      </div>
    </div>

    <!-- 建设类型选择 -->
    <div class="flex space-x-4 mb-6">
      <button 
        v-for="type in buildingTypes" 
        :key="type.id"
        :class="['building-type-btn', { active: currentType === type.id }]"
        @click="currentType = type.id"
      >
        {{ type.name }}
      </button>
    </div>

    <!-- 基层组织 -->
    <div v-if="currentType === 'branch'" class="bg-white rounded-lg shadow-md p-6 mb-6">
      <h3 class="text-lg font-semibold mb-4">基层党组织</h3>
      <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        <div v-for="branch in branches" :key="branch.id" class="branch-card">
          <div class="branch-status" :class="getBranchStatusClass(branch.status)">
            {{ getBranchStatusText(branch.status) }}
          </div>
          <h4 class="text-lg font-semibold mb-2">{{ branch.name }}</h4>
          <div class="text-gray-600 mb-4">
            <div class="flex items-center mb-2">
              <Users class="w-4 h-4 mr-2" />
              <span>党员人数: {{ branch.memberCount }}人</span>
            </div>
            <div class="flex items-center mb-2">
              <UserCheck class="w-4 h-4 mr-2" />
              <span>书记: {{ branch.secretary }}</span>
            </div>
            <div class="flex items-center">
              <MapPin class="w-4 h-4 mr-2" />
              <span>{{ branch.location }}</span>
            </div>
          </div>
          <div class="flex justify-between items-center mt-4">
            <button class="text-blue-600 hover:text-blue-800" @click="viewBranchDetails(branch)">
              查看详情
            </button>
            <button class="text-green-600 hover:text-green-800" @click="manageBranch(branch)">
              管理
            </button>
          </div>
        </div>
      </div>
    </div>

    <!-- 阵地建设 -->
    <div v-if="currentType === 'position'" class="bg-white rounded-lg shadow-md p-6 mb-6">
      <h3 class="text-lg font-semibold mb-4">党建阵地</h3>
      <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        <div v-for="position in positions" :key="position.id" class="position-card">
          <img :src="position.image" :alt="position.name" class="w-full h-48 object-cover rounded-t-lg" />
          <div class="p-4">
            <h4 class="text-lg font-semibold mb-2">{{ position.name }}</h4>
            <p class="text-gray-600 mb-4">{{ position.description }}</p>
            <div class="flex items-center text-sm text-gray-500 mb-2">
              <MapPin class="w-4 h-4 mr-2" />
              <span>{{ position.location }}</span>
            </div>
            <div class="flex items-center text-sm text-gray-500 mb-4">
              <SquareStack class="w-4 h-4 mr-2" />
              <span>面积: {{ position.area }}㎡</span>
            </div>
            <div class="flex justify-between items-center">
              <button class="text-blue-600 hover:text-blue-800" @click="viewPositionDetails(position)">
                查看详情
              </button>
              <button class="text-green-600 hover:text-green-800" @click="bookPosition(position)">
                预约使用
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 制度建设 -->
    <div v-if="currentType === 'system'" class="bg-white rounded-lg shadow-md p-6">
      <div class="flex justify-between items-center mb-4">
        <h3 class="text-lg font-semibold">规章制度</h3>
        <div class="flex space-x-4">
          <input 
            v-model="searchSystem" 
            class="form-input w-64" 
            placeholder="搜索制度名称"
          />
          <select v-model="filterType" class="form-select w-32">
            <option value="all">全部类型</option>
            <option value="organization">组织建设</option>
            <option value="work">工作制度</option>
            <option value="meeting">会议制度</option>
          </select>
        </div>
      </div>
      <div class="overflow-x-auto">
        <table class="min-w-full">
          <thead>
            <tr class="border-b">
              <th class="text-left py-3">制度名称</th>
              <th class="text-left py-3">类型</th>
              <th class="text-left py-3">发布时间</th>
              <th class="text-left py-3">状态</th>
              <th class="text-left py-3">操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="system in filteredSystems" :key="system.id" class="border-b">
              <td class="py-3">{{ system.name }}</td>
              <td class="py-3">{{ system.type }}</td>
              <td class="py-3">{{ formatDate(system.publishDate) }}</td>
              <td class="py-3">
                <span :class="getSystemStatusClass(system.status)">
                  {{ getSystemStatusText(system.status) }}
                </span>
              </td>
              <td class="py-3">
                <button class="text-blue-600 hover:text-blue-800 mr-2" @click="viewSystem(system)">
                  查看
                </button>
                <button class="text-green-600 hover:text-green-800" @click="editSystem(system)">
                  编辑
                </button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>

    <!-- 新建支部模态框 -->
    <div v-if="showNewBranchModal" class="modal-overlay">
      <div class="modal-content">
        <h3 class="text-xl font-bold mb-4">新建党支部</h3>
        <form @submit.prevent="submitNewBranch">
          <div class="mb-4">
            <label class="block mb-2">支部名称</label>
            <input v-model="newBranch.name" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">支部书记</label>
            <input v-model="newBranch.secretary" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">所在地点</label>
            <input v-model="newBranch.location" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">支部类型</label>
            <select v-model="newBranch.type" class="form-select" required>
              <option value="机关支部">机关支部</option>
              <option value="企业支部">企业支部</option>
              <option value="社区支部">社区支部</option>
            </select>
          </div>
          <div class="mb-4">
            <label class="block mb-2">支部简介</label>
            <textarea v-model="newBranch.description" class="form-textarea" rows="3" required></textarea>
          </div>
          <div class="flex justify-end space-x-4">
            <button type="button" class="btn-secondary" @click="showNewBranchModal = false">
              取消
            </button>
            <button type="submit" class="btn-primary">
              提交
            </button>
          </div>
        </form>
      </div>
    </div>

    <!-- 新建制度模态框 -->
    <div v-if="showNewSystemModal" class="modal-overlay">
      <div class="modal-content">
        <h3 class="text-xl font-bold mb-4">新建规章制度</h3>
        <form @submit.prevent="submitNewSystem">
          <div class="mb-4">
            <label class="block mb-2">制度名称</label>
            <input v-model="newSystem.name" class="form-input" required />
          </div>
          <div class="mb-4">
            <label class="block mb-2">制度类型</label>
            <select v-model="newSystem.type" class="form-select" required>
              <option value="organization">组织建设</option>
              <option value="work">工作制度</option>
              <option value="meeting">会议制度</option>
            </select>
          </div>
          <div class="mb-4">
            <label class="block mb-2">制度内容</label>
            <textarea v-model="newSystem.content" class="form-textarea" rows="6" required></textarea>
          </div>
          <div class="flex justify-end space-x-4">
            <button type="button" class="btn-secondary" @click="showNewSystemModal = false">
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

<script>
export default {
  name: 'OrganizationManagement'
}
</script>

<script setup>
import { ref, computed } from 'vue'
import { Users, UserCheck, MapPin, SquareStack } from 'lucide-vue-next'

const currentType = ref('branch')
const showNewBranchModal = ref(false)
const showNewSystemModal = ref(false)
const searchSystem = ref('')
const filterType = ref('all')

const buildingTypes = [
  { id: 'branch', name: '基层组织' },
  { id: 'position', name: '阵地建设' },
  { id: 'system', name: '制度建设' },
  { id: 'assessment', name: '考核评价' }
]

// 支部数据
const branches = ref([
  {
    id: 1,
    name: '机关党支部',
    secretary: '张三',
    memberCount: 25,
    location: '镇政府办公楼',
    status: 'normal',
    type: '机关支部'
  },
  {
    id: 2,
    name: '企业联合党支部',
    secretary: '李四',
    memberCount: 30,
    location: '工业园区',
    status: 'normal',
    type: '企业支部'
  }
])

// 阵地数据
const positions = ref([
  {
    id: 1,
    name: '党群服务中心',
    description: '集党员教育、群众服务、文化活动于一体的综合性场所',
    location: '镇中心广场',
    area: 500,
    image: '/images/party-service-center.jpg',
    status: 'available'
  },
  {
    id: 2,
    name: '党员活动室',
    description: '用于开展党员活动、组织生活会等的专用场所',
    location: '镇政府大楼',
    area: 100,
    image: '/images/party-activity-room.jpg',
    status: 'available'
  }
])

// 制度数据
const systems = ref([
  {
    id: 1,
    name: '党支部工作规则',
    type: 'organization',
    publishDate: '2024-01-15',
    status: 'active'
  },
  {
    id: 2,
    name: '党员大会议事规则',
    type: 'meeting',
    publishDate: '2024-02-01',
    status: 'active'
  }
])

const newBranch = ref({
  name: '',
  secretary: '',
  location: '',
  type: '',
  description: ''
})

const newSystem = ref({
  name: '',
  type: '',
  content: ''
})

const filteredSystems = computed(() => {
  return systems.value.filter(system => {
    const matchesSearch = system.name.toLowerCase().includes(searchSystem.value.toLowerCase())
    const matchesType = filterType.value === 'all' || system.type === filterType.value
    return matchesSearch && matchesType
  })
})

const getBranchStatusClass = (status) => {
  const classes = {
    normal: 'bg-green-100 text-green-600',
    warning: 'bg-yellow-100 text-yellow-600',
    problem: 'bg-red-100 text-red-600'
  }
  return classes[status] || ''
}

const getBranchStatusText = (status) => {
  const texts = {
    normal: '正常',
    warning: '待整改',
    problem: '问题支部'
  }
  return texts[status] || status
}

const getSystemStatusClass = (status) => {
  const classes = {
    active: 'text-green-600',
    draft: 'text-yellow-600',
    archived: 'text-gray-600'
  }
  return classes[status] || ''
}

const getSystemStatusText = (status) => {
  const texts = {
    active: '生效中',
    draft: '草稿',
    archived: '已归档'
  }
  return texts[status] || status
}

const formatDate = (date) => {
  return new Date(date).toLocaleDateString('zh-CN')
}

const submitNewBranch = () => {
  branches.value.push({
    id: branches.value.length + 1,
    ...newBranch.value,
    memberCount: 0,
    status: 'normal'
  })
  showNewBranchModal.value = false
  newBranch.value = { name: '', secretary: '', location: '', type: '', description: '' }
}

const submitNewSystem = () => {
  systems.value.push({
    id: systems.value.length + 1,
    ...newSystem.value,
    publishDate: new Date().toISOString().split('T')[0],
    status: 'active'
  })
  showNewSystemModal.value = false
  newSystem.value = { name: '', type: '', content: '' }
}

const viewBranchDetails = (branch) => {
  console.log('查看支部详情:', branch)
}

const manageBranch = (branch) => {
  console.log('管理支部:', branch)
}

const viewPositionDetails = (position) => {
  console.log('查看阵地详情:', position)
}

const bookPosition = (position) => {
  console.log('预约阵地:', position)
}

const viewSystem = (system) => {
  console.log('查看制度:', system)
}

const editSystem = (system) => {
  console.log('编辑制度:', system)
}
</script>

<style scoped>
.building-type-btn {
  @apply px-4 py-2 rounded-lg border;
}

.building-type-btn.active {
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

.branch-card {
  @apply bg-white rounded-lg p-6 shadow-md relative;
}

.branch-status {
  @apply absolute top-4 right-4 px-3 py-1 rounded-full text-sm font-medium;
}

.position-card {
  @apply bg-white rounded-lg shadow-md overflow-hidden;
}
</style> 