<template>
  <div class="party-office-page">
    <!-- 面包屑导航 -->
    <div class="breadcrumb-container">
      <div class="container">
        <div class="breadcrumb">
          <a href="#" @click.prevent="goToHome">首页</a>
          <span class="separator">></span>
          <a href="#" @click.prevent="goToManagement">镇级管理</a>
          <span class="separator">></span>
          <span class="current">党政综合办</span>
        </div>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <div class="content-wrapper">
          <!-- 组织机构和部门职能并排布局 -->
          <div class="two-column-layout">
            <!-- 左侧：组织机构部分 -->
            <section class="organization-section">
              <div class="section-header">
                <h2 class="section-title">组织机构</h2>
                <a href="#" class="more-link" @click.prevent="showOrgDetails = true">
                  查看详情
                  <i class="icon-arrow-right"></i>
                </a>
              </div>
              <div class="organization-structure">
                <div class="position-card">
                  <div class="position-title">主任</div>
                  <div class="position-name">张明</div>
                </div>
                <div class="position-card">
                  <div class="position-title">副主任</div>
                  <div class="position-name">李华</div>
                </div>
                <div class="position-card">
                  <div class="position-title">副主任</div>
                  <div class="position-name">王芳</div>
                </div>
                <div class="position-card">
                  <div class="position-title">成员</div>
                  <div class="position-name">成员 (0)</div>
                </div>
              </div>
            </section>

            <!-- 右侧：部门职能和主要职责部分 -->
            <div class="function-responsibilities-container">
              <!-- 部门职能部分 -->
              <section class="function-section">
                <h2 class="section-title">部门职能</h2>
                <div class="function-content">
                  <p>
                    党政综合办公室是镇党委、政府的综合办事机构。主要负责党委、政府日常事务的统筹协调，文件、信息、会务等工作，为领导决策提供参考，督促检查党委、政府决定事项的落实。
                  </p>
                </div>
              </section>

              <!-- 主要职责部分 -->
              <section class="responsibilities-section">
                <h2 class="section-title">主要职责</h2>
                <div class="responsibilities-list">
                  <div class="responsibility-item">
                    <i class="icon-check"></i>
                    <span>负责党委、政府重要会议的组织和服务工作</span>
                  </div>
                  <div class="responsibility-item">
                    <i class="icon-check"></i>
                    <span>承担文件起草、政策研究、信息收集等工作</span>
                  </div>
                  <div class="responsibility-item">
                    <i class="icon-check"></i>
                    <span>协调各部门工作，督促重要决策部署的落实</span>
                  </div>
                  <div class="responsibility-item">
                    <i class="icon-check"></i>
                    <span>负责机关后勤保障、安全保卫等工作</span>
                  </div>
                </div>
              </section>
            </div>
          </div>

          <!-- 资源信息部分 -->
          <section class="resources-section">
            <div class="section-header">
              <h2 class="section-title">资源信息</h2>
              <a href="#" class="more-link" @click.prevent="showResourceList = true">
                更多
                <i class="icon-arrow-right"></i>
              </a>
            </div>
            <div class="resources-grid">
              <div class="resource-card">
                <div class="resource-icon document-icon"></div>
                <div class="resource-title">各类表格文件模板</div>
                <a href="#" class="resource-link" @click.prevent="showResourceList = true">点击查看 <i class="icon-arrow-right"></i></a>
              </div>
              <div class="resource-card">
                <div class="resource-icon file-icon"></div>
                <div class="resource-title">文书登记</div>
                <a href="#" class="resource-link" @click.prevent="showResourceList = true">点击查看 <i class="icon-arrow-right"></i></a>
              </div>
              <div class="resource-card">
                <div class="resource-icon meeting-icon"></div>
                <div class="resource-title">会议登记</div>
                <a href="#" class="resource-link" @click.prevent="showResourceList = true">点击查看 <i class="icon-arrow-right"></i></a>
              </div>
              <div class="resource-card">
                <div class="resource-icon device-icon"></div>
                <div class="resource-title">设备登记</div>
                <a href="#" class="resource-link" @click.prevent="showResourceList = true">点击查看 <i class="icon-arrow-right"></i></a>
              </div>
            </div>
          </section>
        </div>
      </div>
    </main>

    <!-- 页脚 -->
    <footer class="footer">
      <div class="container">
        <div class="footer-content">
          <p>版权所有 © 2025 下曲镇人民政府 | 地址：山西省文水县下曲镇 | 联系电话：0358-1234567</p>
        </div>
      </div>
    </footer>

    <!-- 组织机构详情模态框 -->
    <div class="modal-overlay" v-if="showOrgDetails" @click="showOrgDetails = false">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h2 class="modal-title">组织机构详情</h2>
          <button class="close-btn" @click="showOrgDetails = false">×</button>
        </div>
        <div class="modal-body">
          <!-- 返回按钮 -->
          <div class="back-button">
            <a href="#" class="back-link" @click.prevent="showOrgDetails = false">
              <i class="icon-arrow-left"></i> 返回
            </a>
          </div>

          <!-- 组织结构表格 -->
          <div class="organization-table-container">
            <table class="organization-table">
              <thead>
                <tr>
                  <th class="org-column">组织机构</th>
                  <th class="duty-column">岗位职责</th>
                  <th class="dept-column">对应具有部门（单位）</th>
                  <th class="internal-column">对应内设机构</th>
                </tr>
              </thead>
              <tbody>
                <!-- 组织机构照片和所有职责行 -->
                <tr>
                  <td rowspan="15" class="photo-cell">
                    <div class="staff-photos">
                      <div class="staff-row">
                        <div class="staff-position">主任</div>
                        <div class="staff-photo-container">
                          <img src="/image/staff/director.jpg" alt="主任照片" class="staff-photo" />
                        </div>
                      </div>
                      <div class="staff-row deputy-directors">
                        <div class="staff-position">副主任</div>
                        <div class="deputy-photos">
                          <div class="staff-photo-container">
                            <img src="/image/staff/deputy1.jpg" alt="副主任照片" class="staff-photo" />
                          </div>
                          <div class="staff-photo-container">
                            <img src="/image/staff/deputy2.jpg" alt="副主任照片" class="staff-photo" />
                          </div>
                        </div>
                      </div>
                      <div class="staff-row members">
                        <div class="staff-position">成员</div>
                        <div class="members-grid">
                          <div class="staff-photo-container">
                            <img src="/image/staff/member1.jpg" alt="成员照片" class="staff-photo" />
                          </div>
                          <div class="staff-photo-container">
                            <img src="/image/staff/member2.jpg" alt="成员照片" class="staff-photo" />
                          </div>
                          <div class="staff-photo-container">
                            <img src="/image/staff/member3.jpg" alt="成员照片" class="staff-photo" />
                          </div>
                          <div class="staff-photo-container">
                            <img src="/image/staff/member4.jpg" alt="成员照片" class="staff-photo" />
                          </div>
                        </div>
                      </div>
                      <div class="staff-row members">
                        <div class="staff-position">成员</div>
                        <div class="members-grid">
                          <div class="staff-photo-container">
                            <img src="/image/staff/member5.jpg" alt="成员照片" class="staff-photo" />
                          </div>
                          <div class="staff-photo-container empty-photo"></div>
                          <div class="staff-photo-container empty-photo"></div>
                          <div class="staff-photo-container empty-photo"></div>
                        </div>
                      </div>
                    </div>
                  </td>
                  <td>负责人民武装部和国防动员工作具体事务。</td>
                  <td>县人武部</td>
                  <td>军事科</td>
                </tr>
                <tr>
                  <td></td>
                  <td>县发展和改革局</td>
                  <td>国防动员股</td>
                </tr>
                <tr>
                  <td>负责人大、政协具体事务。</td>
                  <td>县人大常委会</td>
                  <td>代表工作委员会</td>
                </tr>
                <tr>
                  <td></td>
                  <td>县政协</td>
                  <td>办公室</td>
                </tr>
                <tr>
                  <td></td>
                  <td>县委办公室</td>
                  <td>文书股（法规股）</td>
                </tr>
                <tr>
                  <td></td>
                  <td>县委办公室</td>
                  <td>信息股</td>
                </tr>
                <tr>
                  <td>负责乡镇委、政府机关公文收发、材料撰写和信息编报等日常工作。</td>
                  <td>县人民政府办公室</td>
                  <td>文书机要股</td>
                </tr>
                <tr>
                  <td></td>
                  <td>县人民政府办公室</td>
                  <td>政研信息股</td>
                </tr>
                <tr>
                  <td>负责保密、档案工作。</td>
                  <td>县委办公室</td>
                  <td>机要保密室</td>
                </tr>
                <tr>
                  <td></td>
                  <td>县档案馆</td>
                  <td>收集征集股</td>
                </tr>
                <tr>
                  <td>负责财务工作。</td>
                  <td>县财政局</td>
                  <td>预算股</td>
                </tr>
                <tr>
                  <td></td>
                  <td>县机关事务服务中心</td>
                  <td>财务股</td>
                </tr>
                <tr>
                  <td>负责固定资产管理和后勤服务。</td>
                  <td>县机关事务服务中心</td>
                  <td>行政股</td>
                </tr>
                <tr>
                  <td></td>
                  <td>县机关事务服务中心</td>
                  <td>办公用房服务股</td>
                </tr>
                <tr>
                  <td></td>
                  <td>县财政局</td>
                  <td>国资股</td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>
    </div>

    <!-- 资源信息列表模态框 -->
    <div class="modal-overlay" v-if="showResourceList" @click="showResourceList = false">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h2 class="modal-title">资源信息</h2>
          <button class="close-btn" @click="showResourceList = false">×</button>
        </div>
        <div class="modal-body">
          <!-- 返回按钮 -->
          <div class="back-button">
            <a href="#" class="back-link" @click.prevent="showResourceList = false">
              <i class="icon-arrow-left"></i> 返回
            </a>
          </div>

          <!-- 资源信息表格 -->
          <div class="resource-list-container">
            <div class="resource-list-header">
              <h3 class="resource-list-title">资源信息</h3>
              <a href="#" class="more-link">
                更多 <i class="icon-arrow-right"></i>
              </a>
            </div>
            
            <!-- 资源文件表格 -->
            <div class="resource-table-container">
              <table class="resource-table">
                <thead>
                  <tr>
                    <th class="serial-column">编号</th>
                    <th class="name-column">文件名称</th>
                    <th class="date-column">上传时间</th>
                    <th class="action-column">操作</th>
                  </tr>
                </thead>
                <tbody>
                  <tr v-for="(file, index) in resourceFiles" :key="index">
                    <td>{{ file.id }}</td>
                    <td>{{ file.name }}</td>
                    <td>{{ file.date }}</td>
                    <td>
                      <a href="#" class="download-link">下载</a>
                    </td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, defineEmits } from 'vue';

const emit = defineEmits(['navigate']);

// 控制组织机构详情模态框的显示
const showOrgDetails = ref(false);

// 控制资源信息列表模态框的显示
const showResourceList = ref(false);

// 资源文件数据
const resourceFiles = ref([
  { id: '001', name: '会议记录表', date: '2025-04-15' },
  { id: '002', name: '工作总结模板', date: '2025-04-14' },
  { id: '003', name: '设备使用登记表', date: '2025-01-13' },
  { id: '004', name: '文件流转单', date: '2025-01-12' },
  { id: '005', name: '工作总结模板', date: '2025-01-11' },
  { id: '006', name: '设备使用登记表', date: '2025-01-10' },
  { id: '007', name: '文件流转单', date: '2025-01-09' }
]);

// 返回首页
const goToHome = () => {
  emit('navigate', 'home');
};

// 返回镇级管理
const goToManagement = () => {
  emit('navigate', 'management');
};
</script>

<style scoped>
/* 全局样式 */
.party-office-page {
  font-family: "Microsoft YaHei", "SimSun", sans-serif;
  color: #333;
  line-height: 1.5;
  background-color: #f5f5f5;
}

.container {
  width: 100%;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 15px;
}

/* 面包屑导航 */
.breadcrumb-container {
  background-color: #fff;
  padding: 10px 0;
  border-bottom: 1px solid #e0e0e0;
  margin-bottom: 20px;
}

.breadcrumb {
  font-size: 14px;
  color: #666;
}

.breadcrumb a {
  color: #666;
  text-decoration: none;
}

.breadcrumb a:hover {
  color: #0e5bae;
}

.breadcrumb .separator {
  margin: 0 5px;
}

.breadcrumb .current {
  color: #0e5bae;
}

/* 主要内容区域 */
.main-content {
  padding: 20px 0 40px;
}

.content-wrapper {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
}

/* 两列布局 */
.two-column-layout {
  display: flex;
  gap: 30px;
  margin-bottom: 30px;
}

.organization-section {
  flex: 1;
  max-width: 40%;
}

.function-responsibilities-container {
  flex: 1;
  max-width: 60%;
  display: flex;
  flex-direction: column;
}

.function-section {
  margin-bottom: 20px;
}

.responsibilities-section {
  margin-top: auto;
}

/* 组织机构部分 */
.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.section-title {
  font-size: 18px;
  color: #333;
  margin: 0;
  padding-left: 10px;
  border-left: 4px solid #0e5bae;
}

.more-link {
  color: #0e5bae;
  text-decoration: none;
  font-size: 14px;
  display: flex;
  align-items: center;
}

.icon-arrow-right::after {
  content: "→";
  margin-left: 5px;
}

.icon-arrow-left::before {
  content: "←";
  margin-right: 5px;
}

.organization-structure {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.position-card {
  background-color: #f9f9f9;
  border-radius: 4px;
  padding: 15px;
  text-align: center;
}

.position-title {
  font-weight: bold;
  margin-bottom: 5px;
}

.position-name {
  color: #666;
  font-size: 14px;
}

/* 部门职能部分 */
.function-content {
  margin-bottom: 20px;
}

.function-content p {
  margin: 15px 0;
  line-height: 1.6;
}

/* 主要职责部分 */
.responsibilities-list {
  margin-top: 15px;
}

.responsibility-item {
  display: flex;
  align-items: flex-start;
  margin-bottom: 10px;
}

.icon-check {
  color: #0e5bae;
  margin-right: 10px;
  flex-shrink: 0;
}

.icon-check::before {
  content: "✓";
}

/* 资源信息部分 */
.resources-section {
  margin-bottom: 30px;
}

.resources-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.resource-card {
  background-color: #f9f9f9;
  border-radius: 4px;
  padding: 20px;
  text-align: center;
  transition: transform 0.3s;
}

.resource-card:hover {
  transform: translateY(-5px);
}

.resource-icon {
  width: 40px;
  height: 40px;
  margin: 0 auto 10px;
  background-color: #e6f0fa;
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  position: relative;
}

.document-icon::before {
  content: "📄";
}

.file-icon::before {
  content: "📝";
}

.meeting-icon::before {
  content: "👥";
}

.device-icon::before {
  content: "💻";
}

.resource-title {
  font-size: 16px;
  margin-bottom: 10px;
}

.resource-link {
  color: #666;
  text-decoration: none;
  font-size: 14px;
  display: inline-flex;
  align-items: center;
}

.resource-link:hover {
  color: #0e5bae;
}

/* 页脚 */
.footer {
  background-color: #333;
  color: #fff;
  padding: 20px 0;
  text-align: center;
  font-size: 14px;
}

.footer-content p {
  margin: 0;
}

/* 模态框样式 */
.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 1000;
  overflow-y: auto;
}

.modal-container {
  background-color: #fff;
  border-radius: 4px;
  width: 90%;
  max-width: 1200px;
  max-height: 90vh;
  overflow-y: auto;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.2);
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 20px;
  background-color: #0e5bae;
  color: #fff;
  position: sticky;
  top: 0;
  z-index: 10;
}

.modal-title {
  margin: 0;
  font-size: 20px;
}

.close-btn {
  background: none;
  border: none;
  color: #fff;
  font-size: 24px;
  cursor: pointer;
}

.modal-body {
  padding: 20px;
}

/* 返回按钮 */
.back-button {
  margin-bottom: 20px;
}

.back-link {
  display: inline-flex;
  align-items: center;
  color: #0e5bae;
  text-decoration: none;
  font-size: 14px;
}

/* 组织结构表格 */
.organization-table-container {
  overflow-x: auto;
}

.organization-table {
  width: 100%;
  border-collapse: collapse;
  border: 1px solid #ddd;
}

.organization-table th,
.organization-table td {
  border: 1px solid #ddd;
  padding: 10px;
  text-align: center;
  vertical-align: middle;
}

.organization-table th {
  background-color: #f5f5f5;
  font-weight: bold;
  color: #0e5bae;
}

.org-column {
  width: 25%;
}

.duty-column {
  width: 30%;
}

.dept-column {
  width: 20%;
}

.internal-column {
  width: 25%;
}

/* 照片单元格 */
.photo-cell {
  padding: 0;
  vertical-align: top;
}

.staff-photos {
  display: flex;
  flex-direction: column;
  height: 100%;
  justify-content: space-between;
}

.staff-row {
  padding: 10px;
  border-bottom: 1px solid #ddd;
}

.staff-row:last-child {
  border-bottom: none;
}

.staff-position {
  font-weight: bold;
  margin-bottom: 10px;
  text-align: center;
}

.staff-photo-container {
  width: 80px;
  height: 100px;
  border: 1px solid #ddd;
  overflow: hidden;
  display: inline-block;
  margin: 5px;
}

.staff-photo {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.deputy-photos {
  display: flex;
  justify-content: center;
  flex-wrap: wrap;
}

.members-grid {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
}

.empty-photo {
  background-color: #f9f9f9;
}

/* 资源信息列表样式 */
.resource-list-container {
  margin-top: 20px;
}

.resource-list-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.resource-list-title {
  font-size: 18px;
  color: #333;
  margin: 0;
  padding-left: 10px;
  border-left: 4px solid #0e5bae;
}

/* 资源文件表格 */
.resource-table-container {
  margin-bottom: 30px;
  overflow-x: auto;
}

.resource-table {
  width: 100%;
  border-collapse: collapse;
  border: 1px solid #ddd;
}

.resource-table th,
.resource-table td {
  border: 1px solid #ddd;
  padding: 10px;
  text-align: center;
}

.resource-table th {
  background-color: #f5f5f5;
  font-weight: bold;
  color: #0e5bae;
}

.serial-column {
  width: 10%;
}

.name-column {
  width: 50%;
  text-align: left;
}

.date-column {
  width: 20%;
}

.action-column {
  width: 20%;
}

.download-link {
  color: #0e5bae;
  text-decoration: none;
}

.download-link:hover {
  text-decoration: underline;
}

/* 响应式设计 */
@media (max-width: 992px) {
  .two-column-layout {
    flex-direction: column;
  }
  
  .organization-section,
  .function-responsibilities-container {
    max-width: 100%;
  }
  
  .resources-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .organization-table th,
  .organization-table td,
  .resource-table th,
  .resource-table td {
    padding: 8px;
    font-size: 14px;
  }
  
  .staff-photo-container {
    width: 70px;
    height: 90px;
  }
}

@media (max-width: 768px) {
  .resources-grid {
    grid-template-columns: 1fr;
    gap: 15px;
  }
  
  .organization-table,
  .resource-table {
    font-size: 12px;
  }
  
  .staff-photo-container {
    width: 60px;
    height: 80px;
  }
  
  .modal-container {
    width: 95%;
    max-height: 95vh;
  }
}
</style>