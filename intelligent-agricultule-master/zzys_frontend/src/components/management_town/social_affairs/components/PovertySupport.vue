<template>
  <div class="poverty-support">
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
      <!-- 对象认定 -->
      <div v-if="activeFunction === 'identification'" class="content-section">
        <div class="section-header">
          <h3>对象认定</h3>
          <div class="header-actions">
            <button class="btn-primary" @click="handleAction('apply')">申请受理</button>
            <button class="btn-secondary" @click="handleAction('review')">资格审核</button>
          </div>
        </div>
        <div class="section-body">
          <div class="info-card">
            <h4>申请条件</h4>
            <ul class="condition-list">
              <li>年满60周岁以上</li>
              <li>无劳动能力</li>
              <li>无生活来源</li>
              <li>无法定赡养人或抚养人</li>
            </ul>
          </div>
          <div class="info-card">
            <h4>所需材料</h4>
            <ul class="material-list">
              <li>身份证明</li>
              <li>户口本</li>
              <li>收入证明</li>
              <li>医疗诊断证明</li>
            </ul>
          </div>
        </div>
      </div>

      <!-- 供养管理 -->
      <div v-if="activeFunction === 'support'" class="content-section">
        <div class="section-header">
          <h3>供养管理</h3>
          <div class="header-actions">
            <button class="btn-primary" @click="handleAction('standard')">供养标准</button>
            <button class="btn-secondary" @click="handleAction('payment')">资金发放</button>
          </div>
        </div>
        <div class="section-body">
          <div class="info-card">
            <h4>供养内容</h4>
            <ul class="support-list">
              <li>基本生活费</li>
              <li>照料护理费</li>
              <li>医疗补助</li>
              <li>丧葬补助</li>
            </ul>
          </div>
          <div class="info-card">
            <h4>发放标准</h4>
            <div class="standard-table">
              <table>
                <thead>
                  <tr>
                    <th>供养类别</th>
                    <th>标准金额</th>
                    <th>发放周期</th>
                  </tr>
                </thead>
                <tbody>
                  <tr>
                    <td>基本生活费</td>
                    <td>800元/月</td>
                    <td>按月发放</td>
                  </tr>
                  <tr>
                    <td>照料护理费</td>
                    <td>500元/月</td>
                    <td>按月发放</td>
                  </tr>
                  <tr>
                    <td>医疗补助</td>
                    <td>1000元/年</td>
                    <td>按实报销</td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>
        </div>
      </div>

      <!-- 生活照料 -->
      <div v-if="activeFunction === 'care'" class="content-section">
        <div class="section-header">
          <h3>生活照料</h3>
          <div class="header-actions">
            <button class="btn-primary" @click="handleAction('service')">服务预约</button>
            <button class="btn-secondary" @click="handleAction('record')">服务记录</button>
          </div>
        </div>
        <div class="section-body">
          <div class="info-card">
            <h4>服务项目</h4>
            <ul class="service-list">
              <li>日常生活照料</li>
              <li>个人卫生清洁</li>
              <li>膳食服务</li>
              <li>陪同就医</li>
            </ul>
          </div>
          <div class="info-card">
            <h4>服务人员</h4>
            <div class="staff-info">
              <div class="staff-card" v-for="staff in staffList" :key="staff.id">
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
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { UserCheck, Wallet, Heart } from 'lucide-vue-next'

// 当前激活的功能
const activeFunction = ref('identification')

// 功能项列表
const functionItems = [
  { key: 'identification', title: '对象认定', icon: UserCheck },
  { key: 'support', title: '供养管理', icon: Wallet },
  { key: 'care', title: '生活照料', icon: Heart }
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

// 模拟的工作人员数据
const staffList = [
  { id: 1, name: '张护工', role: '生活照料员', contact: '联系电话：1234567890' },
  { id: 2, name: '李护工', role: '护理员', contact: '联系电话：1234567891' },
  { id: 3, name: '王护工', role: '生活照料员', contact: '联系电话：1234567892' }
]
</script>

<style scoped>
.poverty-support {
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

/* 列表样式 */
.condition-list,
.material-list,
.support-list,
.service-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.condition-list li,
.material-list li,
.support-list li,
.service-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  color: #495057;
  font-size: 14px;
  display: flex;
  align-items: center;
}

.condition-list li:last-child,
.material-list li:last-child,
.support-list li:last-child,
.service-list li:last-child {
  border-bottom: none;
}

.condition-list li::before,
.material-list li::before,
.support-list li::before,
.service-list li::before {
  content: "•";
  color: #2ecc71;
  margin-right: 8px;
}

/* 表格样式 */
.standard-table {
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
.staff-info {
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
  .poverty-support {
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

  .staff-info {
    grid-template-columns: 1fr;
  }
}
</style> 