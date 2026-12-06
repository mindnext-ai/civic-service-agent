<template>
  <div class="elderly-care">
    <!-- 功能导航 -->
    <div class="function-nav">
      <div 
        v-for="(item, index) in functionItems" 
        :key="index"
        class="nav-item"
        :class="{ active: activeFunction === item.key }"
        @click="setActiveFunction(item.key)"
      >
        <component :is="item.icon" class="nav-icon" />
        <span class="nav-text">{{ item.title }}</span>
      </div>
    </div>

    <!-- 功能内容区域 -->
    <div class="function-content">
      <!-- 机构管理 -->
      <div v-if="activeFunction === 'institution'" class="content-section">
        <div class="section-header">
          <h3>养老机构管理</h3>
          <div class="header-actions">
            <button class="btn-primary" @click="handleAction('add')">新增机构</button>
            <button class="btn-secondary" @click="handleAction('inspect')">检查评估</button>
          </div>
        </div>
        <div class="section-body">
          <div class="info-card">
            <h4>机构列表</h4>
            <div class="institution-list">
              <div v-for="inst in institutions" :key="inst.id" class="institution-item">
                <div class="institution-info">
                  <h5>{{ inst.name }}</h5>
                  <p>{{ inst.address }}</p>
                  <p>床位数：{{ inst.beds }}</p>
                </div>
                <div class="institution-status" :class="inst.status">
                  {{ inst.status }}
                </div>
              </div>
            </div>
          </div>
          <div class="info-card">
            <h4>管理要求</h4>
            <ul class="requirement-list">
              <li>定期安全检查</li>
              <li>人员资质审核</li>
              <li>服务质量评估</li>
              <li>设施设备维护</li>
            </ul>
          </div>
        </div>
      </div>

      <!-- 居家养老 -->
      <div v-if="activeFunction === 'home'" class="content-section">
        <div class="section-header">
          <h3>居家养老服务</h3>
          <div class="header-actions">
            <button class="btn-primary" @click="handleAction('service')">服务预约</button>
            <button class="btn-secondary" @click="handleAction('volunteer')">志愿者管理</button>
          </div>
        </div>
        <div class="section-body">
          <div class="info-card">
            <h4>服务项目</h4>
            <div class="service-grid">
              <div v-for="service in services" :key="service.id" class="service-item">
                <div class="service-icon">
                  <component :is="service.icon" />
                </div>
                <div class="service-info">
                  <h5>{{ service.name }}</h5>
                  <p>{{ service.description }}</p>
                </div>
              </div>
            </div>
          </div>
          <div class="info-card">
            <h4>服务人员</h4>
            <div class="staff-list">
              <div v-for="staff in staffList" :key="staff.id" class="staff-card">
                <div class="staff-avatar">{{ staff.name.charAt(0) }}</div>
                <div class="staff-details">
                  <h5>{{ staff.name }}</h5>
                  <p>{{ staff.role }}</p>
                  <p>{{ staff.contact }}</p>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 补贴管理 -->
      <div v-if="activeFunction === 'subsidy'" class="content-section">
        <div class="section-header">
          <h3>养老补贴管理</h3>
          <div class="header-actions">
            <button class="btn-primary" @click="handleAction('apply')">补贴申请</button>
            <button class="btn-secondary" @click="handleAction('review')">审核发放</button>
          </div>
        </div>
        <div class="section-body">
          <div class="info-card">
            <h4>补贴标准</h4>
            <div class="subsidy-table">
              <table>
                <thead>
                  <tr>
                    <th>补贴类型</th>
                    <th>标准金额</th>
                    <th>发放周期</th>
                  </tr>
                </thead>
                <tbody>
                  <tr>
                    <td>高龄补贴</td>
                    <td>100元/月</td>
                    <td>按月发放</td>
                  </tr>
                  <tr>
                    <td>护理补贴</td>
                    <td>200元/月</td>
                    <td>按月发放</td>
                  </tr>
                  <tr>
                    <td>居家养老补贴</td>
                    <td>150元/月</td>
                    <td>按月发放</td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>
          <div class="info-card">
            <h4>申请条件</h4>
            <ul class="condition-list">
              <li>年满70周岁以上</li>
              <li>具有本地户籍</li>
              <li>生活不能自理</li>
              <li>经济困难</li>
            </ul>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { Building, Home, Tool } from 'lucide-vue-next'

// 当前激活的功能
const activeFunction = ref('institution')

// 功能项列表
const functionItems = [
  { key: 'institution', title: '机构管理', icon: Building },
  { key: 'home', title: '居家养老', icon: Home },
  { key: 'subsidy', title: '补贴管理', icon: Tool }
]

// 设置当前功能
const setActiveFunction = (key) => {
  activeFunction.value = key
}

// 处理按钮动作
const handleAction = (action) => {
  console.log('Action:', action)
  // 根据不同action执行相应操作
}

// 模拟数据
const institutions = [
  { id: 1, name: '幸福养老院', address: '幸福街道123号', beds: 100, status: '正常' },
  { id: 2, name: '康乐养老中心', address: '康乐路456号', beds: 80, status: '良好' },
  { id: 3, name: '颐养天年院', address: '颐养路789号', beds: 120, status: '优秀' }
]

const services = [
  { id: 1, name: '生活照料', description: '日常起居照料服务', icon: Home },
  { id: 2, name: '医疗护理', description: '基础医疗护理服务', icon: Tool },
  { id: 3, name: '精神慰藉', description: '心理关爱服务', icon: Building }
]

const staffList = [
  { id: 1, name: '张护工', role: '养老护理员', contact: '联系电话：1234567890' },
  { id: 2, name: '李医生', role: '医疗顾问', contact: '联系电话：1234567891' },
  { id: 3, name: '王阿姨', role: '生活照料员', contact: '联系电话：1234567892' }
]
</script>

<style scoped>
.elderly-care {
  padding: 20px;
  background-color: #f8f9fa;
  min-height: 100vh;
}

/* 功能导航 */
.function-nav {
  display: flex;
  background: white;
  border-radius: 8px;
  padding: 10px;
  margin-bottom: 20px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}

.nav-item {
  display: flex;
  align-items: center;
  padding: 10px 20px;
  cursor: pointer;
  border-radius: 6px;
  transition: all 0.3s ease;
}

.nav-item:hover {
  background-color: #e8f5e9;
}

.nav-item.active {
  background-color: #2ecc71;
  color: white;
}

.nav-icon {
  width: 20px;
  height: 20px;
  margin-right: 8px;
}

.nav-text {
  font-size: 14px;
  font-weight: 500;
}

/* 内容区域 */
.function-content {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}

.content-section {
  padding: 20px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid #e9ecef;
}

.section-header h3 {
  font-size: 18px;
  font-weight: 600;
  color: #343a40;
  margin: 0;
}

.header-actions {
  display: flex;
  gap: 10px;
}

.btn-primary {
  background: #2ecc71;
  color: white;
  border: none;
  padding: 8px 16px;
  border-radius: 4px;
  cursor: pointer;
  transition: background-color 0.3s;
}

.btn-primary:hover {
  background: #27ae60;
}

.btn-secondary {
  background: white;
  color: #2ecc71;
  border: 1px solid #2ecc71;
  padding: 8px 16px;
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.3s;
}

.btn-secondary:hover {
  background: #2ecc71;
  color: white;
}

/* 信息卡片 */
.section-body {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.info-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  border: 1px solid #e9ecef;
}

.info-card h4 {
  font-size: 16px;
  font-weight: 600;
  color: #343a40;
  margin: 0 0 15px 0;
}

/* 机构列表 */
.institution-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.institution-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: white;
  padding: 15px;
  border-radius: 6px;
  border: 1px solid #e9ecef;
}

.institution-info h5 {
  margin: 0 0 5px 0;
  font-size: 14px;
  font-weight: 600;
}

.institution-info p {
  margin: 0;
  font-size: 12px;
  color: #6c757d;
  line-height: 1.4;
}

.institution-status {
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
}

.institution-status.正常 {
  background-color: #e8f5e9;
  color: #2ecc71;
}

.institution-status.良好 {
  background-color: #e3f2fd;
  color: #2196f3;
}

.institution-status.优秀 {
  background-color: #f3e5f5;
  color: #9c27b0;
}

/* 服务网格 */
.service-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 15px;
}

.service-item {
  display: flex;
  align-items: center;
  padding: 15px;
  background: white;
  border-radius: 6px;
  border: 1px solid #e9ecef;
}

.service-icon {
  width: 40px;
  height: 40px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #e8f5e9;
  border-radius: 50%;
  margin-right: 15px;
}

.service-info h5 {
  margin: 0 0 5px 0;
  font-size: 14px;
  font-weight: 600;
}

.service-info p {
  margin: 0;
  font-size: 12px;
  color: #6c757d;
}

/* 列表样式 */
.requirement-list,
.condition-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.requirement-list li,
.condition-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  color: #495057;
  font-size: 14px;
  display: flex;
  align-items: center;
}

.requirement-list li:last-child,
.condition-list li:last-child {
  border-bottom: none;
}

.requirement-list li::before,
.condition-list li::before {
  content: "•";
  color: #2ecc71;
  margin-right: 8px;
}

/* 表格样式 */
.subsidy-table {
  overflow-x: auto;
}

table {
  width: 100%;
  border-collapse: collapse;
}

th, td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #e9ecef;
  font-size: 14px;
}

th {
  background-color: #f8f9fa;
  font-weight: 600;
  color: #343a40;
}

/* 工作人员卡片 */
.staff-list {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 15px;
}

.staff-card {
  display: flex;
  align-items: center;
  padding: 15px;
  background: white;
  border-radius: 6px;
  border: 1px solid #e9ecef;
}

.staff-avatar {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  background: #2ecc71;
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 18px;
  margin-right: 15px;
}

.staff-details {
  flex: 1;
}

.staff-details h5 {
  margin: 0 0 5px 0;
  font-size: 14px;
  font-weight: 600;
}

.staff-details p {
  margin: 0;
  font-size: 12px;
  color: #6c757d;
  line-height: 1.4;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .elderly-care {
    padding: 15px;
  }

  .function-nav {
    flex-direction: column;
  }

  .nav-item {
    width: 100%;
    margin-bottom: 5px;
  }

  .section-header {
    flex-direction: column;
    align-items: flex-start;
  }

  .header-actions {
    margin-top: 10px;
  }

  .service-grid,
  .staff-list {
    grid-template-columns: 1fr;
  }
}
</style> 