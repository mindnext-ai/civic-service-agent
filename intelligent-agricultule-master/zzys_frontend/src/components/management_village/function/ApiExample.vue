<template>
  <div class="api-example-page">
    <div class="page-header">
      <h1>API接口对接示例</h1>
      <p>展示如何在村级管理组件中使用API接口</p>
    </div>

    <div class="api-demo-section">
      <h2>党员管理API示例</h2>
      <div class="demo-controls">
        <button @click="loadPartyMembers" :disabled="loading" class="btn btn-primary">
          {{ loading ? '加载中...' : '获取党员列表' }}
        </button>
        <button @click="loadPartyStats" :disabled="loading" class="btn btn-secondary">
          获取统计信息
        </button>
      </div>
      
      <div v-if="partyMembers.length > 0" class="demo-results">
        <h3>党员列表 (共{{ partyMembers.length }}条)</h3>
        <div class="table-container">
          <table class="demo-table">
            <thead>
              <tr>
                <th>ID</th>
                <th>姓名</th>
                <th>性别</th>
                <th>年龄</th>
                <th>入党日期</th>
                <th>职务</th>
                <th>学历</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="member in partyMembers" :key="member.id">
                <td>{{ member.id }}</td>
                <td>{{ member.name }}</td>
                <td>{{ member.gender }}</td>
                <td>{{ member.age }}</td>
                <td>{{ member.joinDate }}</td>
                <td>{{ member.position }}</td>
                <td>{{ member.education }}</td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>

      <div v-if="partyStats" class="demo-results">
        <h3>党员统计信息</h3>
        <div class="stats-grid">
          <div class="stat-card">
            <div class="stat-value">{{ partyStats.totalMembers }}</div>
            <div class="stat-label">党员总数</div>
          </div>
          <div class="stat-card">
            <div class="stat-value">{{ partyStats.maleCount }}</div>
            <div class="stat-label">男性党员</div>
          </div>
          <div class="stat-card">
            <div class="stat-value">{{ partyStats.femaleCount }}</div>
            <div class="stat-label">女性党员</div>
          </div>
          <div class="stat-card">
            <div class="stat-value">{{ partyStats.averageAge }}岁</div>
            <div class="stat-label">平均年龄</div>
          </div>
        </div>
      </div>
    </div>

    <div class="api-demo-section">
      <h2>数据看板API示例</h2>
      <div class="demo-controls">
        <button @click="loadDashboard" :disabled="loading" class="btn btn-primary">
          {{ loading ? '加载中...' : '获取数据看板' }}
        </button>
      </div>
      
      <div v-if="dashboardData" class="demo-results">
        <h3>村级管理数据看板</h3>
        <div class="dashboard-grid">
          <div class="dashboard-card">
            <h4>概览数据</h4>
            <div class="overview-stats">
              <div class="overview-item">
                <span class="label">总人口:</span>
                <span class="value">{{ dashboardData.overview?.population }}</span>
              </div>
              <div class="overview-item">
                <span class="label">总户数:</span>
                <span class="value">{{ dashboardData.overview?.households }}</span>
              </div>
              <div class="overview-item">
                <span class="label">党员数:</span>
                <span class="value">{{ dashboardData.overview?.partyMembers }}</span>
              </div>
              <div class="overview-item">
                <span class="label">退役军人:</span>
                <span class="value">{{ dashboardData.overview?.veterans }}</span>
              </div>
            </div>
          </div>
          
          <div class="dashboard-card">
            <h4>人口结构</h4>
            <div class="population-stats">
              <div class="population-item">
                <span class="label">男性:</span>
                <span class="value">{{ dashboardData.populationStructure?.male }}%</span>
              </div>
              <div class="population-item">
                <span class="label">女性:</span>
                <span class="value">{{ dashboardData.populationStructure?.female }}%</span>
              </div>
              <div class="population-item">
                <span class="label">青年:</span>
                <span class="value">{{ dashboardData.populationStructure?.youth }}%</span>
              </div>
              <div class="population-item">
                <span class="label">成年:</span>
                <span class="value">{{ dashboardData.populationStructure?.adult }}%</span>
              </div>
              <div class="population-item">
                <span class="label">老年:</span>
                <span class="value">{{ dashboardData.populationStructure?.elderly }}%</span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="api-demo-section">
      <h2>错误处理示例</h2>
      <div class="demo-controls">
        <button @click="testErrorHandling" class="btn btn-danger">
          测试错误处理
        </button>
      </div>
      
      <div v-if="errorMessage" class="error-message">
        <h4>错误信息:</h4>
        <p>{{ errorMessage }}</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { villageAPI } from '@/api'

// 响应式数据
const loading = ref(false)
const partyMembers = ref([])
const partyStats = ref(null)
const dashboardData = ref(null)
const errorMessage = ref('')

// 加载党员列表
const loadPartyMembers = async () => {
  try {
    loading.value = true
    errorMessage.value = ''
    
    const response = await villageAPI.partyMembers.getList({
      page: 1,
      size: 10,
      keyword: '',
      status: ''
    })
    
    if (response.data && response.data.list) {
      partyMembers.value = response.data.list
    } else {
      throw new Error('获取党员列表失败')
    }
  } catch (error) {
    console.error('加载党员列表失败:', error)
    errorMessage.value = `加载党员列表失败: ${error.message}`
  } finally {
    loading.value = false
  }
}

// 加载党员统计信息
const loadPartyStats = async () => {
  try {
    loading.value = true
    errorMessage.value = ''
    
    const response = await villageAPI.partyMembers.getStatistics()
    
    if (response.data) {
      partyStats.value = response.data
    } else {
      throw new Error('获取党员统计信息失败')
    }
  } catch (error) {
    console.error('加载党员统计信息失败:', error)
    errorMessage.value = `加载党员统计信息失败: ${error.message}`
  } finally {
    loading.value = false
  }
}

// 加载数据看板
const loadDashboard = async () => {
  try {
    loading.value = true
    errorMessage.value = ''
    
    const response = await villageAPI.dashboard.getVillageDashboard({
      timeRange: 'month'
    })
    
    if (response.data) {
      dashboardData.value = response.data
    } else {
      throw new Error('获取数据看板失败')
    }
  } catch (error) {
    console.error('加载数据看板失败:', error)
    errorMessage.value = `加载数据看板失败: ${error.message}`
  } finally {
    loading.value = false
  }
}

// 测试错误处理
const testErrorHandling = async () => {
  try {
    loading.value = true
    errorMessage.value = ''
    
    // 故意调用一个不存在的API来测试错误处理
    const response = await villageAPI.partyMembers.getById(999999)
    
    if (!response.data) {
      throw new Error('党员不存在')
    }
  } catch (error) {
    console.error('测试错误处理:', error)
    errorMessage.value = `错误处理测试: ${error.message}`
  } finally {
    loading.value = false
  }
}

// 组件挂载时自动加载一些数据
onMounted(() => {
  console.log('API示例组件已挂载')
})
</script>

<style scoped>
.api-example-page {
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.page-header {
  text-align: center;
  margin-bottom: 30px;
}

.page-header h1 {
  color: #2c3e50;
  margin-bottom: 10px;
}

.page-header p {
  color: #7f8c8d;
  font-size: 16px;
}

.api-demo-section {
  background: #fff;
  border-radius: 8px;
  padding: 20px;
  margin-bottom: 20px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

.api-demo-section h2 {
  color: #2c3e50;
  margin-bottom: 15px;
  border-bottom: 2px solid #3498db;
  padding-bottom: 10px;
}

.demo-controls {
  margin-bottom: 20px;
}

.btn {
  padding: 10px 20px;
  margin-right: 10px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
  transition: all 0.3s;
}

.btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.btn-primary {
  background-color: #3498db;
  color: white;
}

.btn-primary:hover:not(:disabled) {
  background-color: #2980b9;
}

.btn-secondary {
  background-color: #95a5a6;
  color: white;
}

.btn-secondary:hover:not(:disabled) {
  background-color: #7f8c8d;
}

.btn-danger {
  background-color: #e74c3c;
  color: white;
}

.btn-danger:hover:not(:disabled) {
  background-color: #c0392b;
}

.demo-results {
  margin-top: 20px;
}

.demo-results h3 {
  color: #2c3e50;
  margin-bottom: 15px;
}

.table-container {
  overflow-x: auto;
}

.demo-table {
  width: 100%;
  border-collapse: collapse;
  margin-bottom: 20px;
}

.demo-table th,
.demo-table td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #ddd;
}

.demo-table th {
  background-color: #f8f9fa;
  font-weight: 600;
  color: #2c3e50;
}

.demo-table tr:hover {
  background-color: #f5f5f5;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 20px;
  margin-bottom: 20px;
}

.stat-card {
  background: #f8f9fa;
  padding: 20px;
  border-radius: 8px;
  text-align: center;
  border: 1px solid #e9ecef;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  color: #2c3e50;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 14px;
  color: #7f8c8d;
}

.dashboard-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.dashboard-card {
  background: #f8f9fa;
  padding: 20px;
  border-radius: 8px;
  border: 1px solid #e9ecef;
}

.dashboard-card h4 {
  color: #2c3e50;
  margin-bottom: 15px;
  border-bottom: 1px solid #dee2e6;
  padding-bottom: 10px;
}

.overview-stats,
.population-stats {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.overview-item,
.population-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
}

.overview-item:last-child,
.population-item:last-child {
  border-bottom: none;
}

.label {
  font-weight: 500;
  color: #495057;
}

.value {
  font-weight: 600;
  color: #2c3e50;
}

.error-message {
  background-color: #f8d7da;
  border: 1px solid #f5c6cb;
  color: #721c24;
  padding: 15px;
  border-radius: 4px;
  margin-top: 15px;
}

.error-message h4 {
  margin: 0 0 10px 0;
  color: #721c24;
}

.error-message p {
  margin: 0;
  font-size: 14px;
}
</style>
