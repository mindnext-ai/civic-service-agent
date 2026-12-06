<template>
  <div class="admin-service-system">
    <!-- 头部导航 -->
    <header class="header">
      <div class="header-left">
        <img src="https://hebbkx1anhila5yf.public.blob.vercel-storage.com/f085e1486d96e40536ca3293790e3dd-eciTiFp8NTtNjlVkfZHKHhgtDaswgS.png" alt="政府徽标" class="logo" style="width: 50px; height: 50px;">
        <h1 class="title">下曲镇人民政府</h1>
      </div>
      <div class="header-right">
        <!-- <span>中国政府网</span> | <span>省政府网</span> | <span>市政府网</span> -->
      </div>
    </header>

    <!-- 主导航 -->
    <nav class="main-nav">
      <div class="nav-items">
        <h1 class="left-title">便民服务中心</h1>
  
      </div>
      <div class="user-info">
        <img src="https://hebbkx1anhila5yf.public.blob.vercel-storage.com/0c3f2a4b8d6e4f7a9b5c8e0d1f3e4b2-eciTiFp8NTtNjlVkfZHKHhgtDaswgS.png" alt="用户头像" class="user-avatar">
        <span class="user-name">{{ userName }}</span>
      </div>
    </nav>

    <!-- 系统标题 -->
    <div class="system-title">

      <h2 class="right-title"></h2>
    </div>

    <!-- 主要内容区域 -->
    <div class="main-content">
      <!-- 标签页切换 -->
      <div class="tabs">
        <div 
          v-for="(tab, index) in tabs" 
          :key="index" 
          :class="['tab', { active: activeTab === index }]"
          @click="activeTab = index"
        >
          {{ tab }}
        </div>
      </div>

      <!-- 标签页内容 -->
      <div class="tab-content">
        <!-- 行政审批与服务事项管理 -->
        <div v-if="activeTab === 0" class="approval-service">
          <div class="search-section">
            <input 
              type="text" 
              v-model="approvalSearchKeyword" 
              placeholder="请输入事项名称、关键字进行搜索..." 
              class="search-input"
            >
            <button @click="searchApprovalItems" class="search-btn">搜索</button>
          </div>

          <div class="items-list">
            <div v-if="filteredApprovalItems.length === 0" class="no-data">
              暂无符合条件的事项
            </div>
            <div 
              v-for="(item, index) in filteredApprovalItems" 
              :key="index" 
              class="item-card"
              @click="showItemDetail(item)"
            >
              <div class="item-header">
                <h3>{{ item.name }}</h3>
                <span :class="['item-tag', item.type === '行政审批' ? 'approval' : 'service']">{{ item.type }}</span>
              </div>
              <div class="item-info">
                <p><strong>办理时限:</strong> {{ item.timeLimit }}</p>
                <p><strong>收费标准:</strong> {{ item.fee }}</p>
              </div>
            </div>
          </div>

          <!-- 事项详情弹窗 -->
          <div v-if="showDetail" class="detail-modal">
            <div class="modal-content">
              <div class="modal-header">
                <h3>{{ currentItem.name }}</h3>
                <button @click="showDetail = false" class="close-btn">×</button>
              </div>
              <div class="modal-body">
                <div class="detail-item">
                  <h4>事项名称</h4>
                  <p>{{ currentItem.name }}</p>
                </div>
                <div class="detail-item">
                  <h4>事项类型</h4>
                  <p>{{ currentItem.type }}</p>
                </div>
                <div class="detail-item">
                  <h4>办理流程</h4>
                  <div class="process-steps">
                    <div v-for="(step, idx) in currentItem.process" :key="idx" class="process-step">
                      <div class="step-number">{{ idx + 1 }}</div>
                      <div class="step-content">{{ step }}</div>
                    </div>
                  </div>
                </div>
                <div class="detail-item">
                  <h4>所需材料</h4>
                  <ul class="materials-list">
                    <li v-for="(material, idx) in currentItem.materials" :key="idx">
                      {{ material }}
                    </li>
                  </ul>
                </div>
                <div class="detail-item">
                  <h4>办理时限</h4>
                  <p>{{ currentItem.timeLimit }}</p>
                </div>
                <div class="detail-item">
                  <h4>收费标准</h4>
                  <p>{{ currentItem.fee }}</p>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 窗口人员绩效管理 -->
        <div v-if="activeTab === 1" class="performance-management">
          <div class="search-section">
            <input 
              type="text" 
              v-model="staffSearchKeyword" 
              placeholder="请输入工作人员姓名或工号..." 
              class="search-input"
            >
            <button @click="searchStaffPerformance" class="search-btn">搜索</button>
          </div>

          <div class="staff-list">
            <div v-if="filteredStaffList.length === 0" class="no-data">
              暂无符合条件的人员数据
            </div>
            <div class="table-container">
              <table class="staff-table">
                <thead>
                  <tr>
                    <th>工号</th>
                    <th>姓名</th>
                    <th>部门</th>
                    <th>考勤情况</th>
                    <th>业务办理量</th>
                    <th>办件质量</th>
                    <th>操作</th>
                  </tr>
                </thead>
                <tbody>
                  <tr v-for="(staff, index) in filteredStaffList" :key="index">
                    <td>{{ staff.id }}</td>
                    <td>{{ staff.name }}</td>
                    <td>{{ staff.department }}</td>
                    <td>
                      <span :class="['status', getAttendanceClass(staff.attendance)]">
                        {{ staff.attendance }}
                      </span>
                    </td>
                    <td>{{ staff.businessCount }}</td>
                    <td>
                      <div class="quality-bar">
                        <div 
                          class="quality-progress" 
                          :style="{ width: staff.quality + '%', backgroundColor: getQualityColor(staff.quality) }"
                        ></div>
                      </div>
                      <span>{{ staff.quality }}%</span>
                    </td>
                    <td>
                      <button @click="viewStaffDetail(staff)" class="view-btn">查看详情</button>
                    </td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>

          <!-- 人员绩效详情弹窗 -->
          <div v-if="showStaffDetail" class="detail-modal">
            <div class="modal-content">
              <div class="modal-header">
                <h3>{{ currentStaff.name }} - 绩效详情</h3>
                <button @click="showStaffDetail = false" class="close-btn">×</button>
              </div>
              <div class="modal-body">
                <div class="staff-info">
                  <div class="info-item">
                    <span class="label">工号:</span>
                    <span class="value">{{ currentStaff.id }}</span>
                  </div>
                  <div class="info-item">
                    <span class="label">姓名:</span>
                    <span class="value">{{ currentStaff.name }}</span>
                  </div>
                  <div class="info-item">
                    <span class="label">部门:</span>
                    <span class="value">{{ currentStaff.department }}</span>
                  </div>
                </div>

                <div class="performance-details">
                  <h4>考勤情况</h4>
                  <div class="attendance-chart">
                    <div class="chart-item">
                      <div class="chart-label">出勤</div>
                      <div class="chart-value">{{ currentStaff.attendanceDetails.present }} 天</div>
                    </div>
                    <div class="chart-item">
                      <div class="chart-label">请假</div>
                      <div class="chart-value">{{ currentStaff.attendanceDetails.leave }} 天</div>
                    </div>
                    <div class="chart-item">
                      <div class="chart-label">迟到</div>
                      <div class="chart-value">{{ currentStaff.attendanceDetails.late }} 次</div>
                    </div>
                    <div class="chart-item">
                      <div class="chart-label">早退</div>
                      <div class="chart-value">{{ currentStaff.attendanceDetails.early }} 次</div>
                    </div>
                  </div>

                  <h4>业务办理情况</h4>
                  <div class="business-details">
                    <div class="business-item">
                      <div class="business-label">总办理量</div>
                      <div class="business-value">{{ currentStaff.businessCount }} 件</div>
                    </div>
                    <div class="business-item">
                      <div class="business-label">按时办结</div>
                      <div class="business-value">{{ currentStaff.businessDetails.onTime }} 件</div>
                    </div>
                    <div class="business-item">
                      <div class="business-label">延时办结</div>
                      <div class="business-value">{{ currentStaff.businessDetails.delayed }} 件</div>
                    </div>
                  </div>

                  <h4>办件质量</h4>
                  <div class="quality-details">
                    <div class="quality-item">
                      <div class="quality-label">满意度</div>
                      <div class="quality-value">{{ currentStaff.qualityDetails.satisfaction }}%</div>
                    </div>
                    <div class="quality-item">
                      <div class="quality-label">投诉次数</div>
                      <div class="quality-value">{{ currentStaff.qualityDetails.complaints }} 次</div>
                    </div>
                    <div class="quality-item">
                      <div class="quality-label">错误率</div>
                      <div class="quality-value">{{ currentStaff.qualityDetails.errorRate }}%</div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 村（社区）便民服务站点指导 -->
        <div v-if="activeTab === 2" class="community-service">
          <div class="search-section">
            <input 
              type="text" 
              v-model="documentSearchKeyword" 
              placeholder="请输入文件名称、关键字进行搜索..." 
              class="search-input"
            >
            <button @click="searchDocuments" class="search-btn">搜索</button>
          </div>

          <div class="documents-list">
            <div v-if="filteredDocuments.length === 0" class="no-data">
              暂无符合条件的文件资料
            </div>
            <div 
              v-for="(doc, index) in filteredDocuments" 
              :key="index" 
              class="document-card"
            >
              <div class="document-icon" :class="getDocumentIconClass(doc.type)">
                <i class="icon">{{ getDocumentIcon(doc.type) }}</i>
              </div>
              <div class="document-info">
                <h3>{{ doc.title }}</h3>
                <p class="document-desc">{{ doc.description }}</p>
                <div class="document-meta">
                  <span class="document-type">{{ doc.type }}</span>
                  <span class="document-date">发布日期: {{ doc.date }}</span>
                </div>
              </div>
              <div class="document-actions">
                <button @click="previewDocument(doc)" class="preview-btn">预览</button>
                <button @click="downloadDocument(doc)" class="download-btn">下载</button>
              </div>
            </div>
          </div>

          <!-- 文件预览弹窗 -->
          <div v-if="showDocPreview" class="detail-modal">
            <div class="modal-content">
              <div class="modal-header">
                <h3>{{ currentDocument.title }}</h3>
                <button @click="showDocPreview = false" class="close-btn">×</button>
              </div>
              <div class="modal-body">
                <div class="document-preview">
                  <div class="preview-header">
                    <h4>{{ currentDocument.title }}</h4>
                    <p>发布日期: {{ currentDocument.date }}</p>
                    <p>文件类型: {{ currentDocument.type }}</p>
                  </div>
                  <div class="preview-content">
                    <p v-if="currentDocument.type === '工作指导'" v-html="currentDocument.content"></p>
                    <div v-else-if="currentDocument.type === '培训资料'" class="training-preview">
                      <p>{{ currentDocument.description }}</p>
                      <div class="training-sections">
                        <div v-for="(section, idx) in currentDocument.sections" :key="idx" class="training-section">
                          <h5>{{ section.title }}</h5>
                          <p>{{ section.content }}</p>
                        </div>
                      </div>
                    </div>
                    <div v-else class="file-preview">
                      <p>文件预览暂不可用，请下载后查看</p>
                    </div>
                  </div>
                  <div class="preview-footer">
                    <button @click="downloadDocument(currentDocument)" class="download-btn">下载文件</button>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
        <!-- 页脚 -->
    <footer class="footer">
      <div class="container">
        <div class="footer-content">
          <p>版权所有 © 2025 下曲镇人民政府 行政执法办公室</p>
          <p>联系电话：0123-4567890 | 地址：XX省XX市XX县下曲镇政府大楼</p>
        </div>
      </div>
    </footer>
  </div>
</template>

<script>
export default {
  name: 'AdminServiceSystem',
  data() {
    return {
      userName: '张经理',
      searchKeyword: '',
      activeTab: 0,
      tabs: ['行政审批与服务事项', '窗口人员绩效管理', '村（社区）便民服务站点指导'],
      
      // 行政审批与服务事项数据
      approvalSearchKeyword: '',
      approvalItems: [
  {
    id: 'AP001',
    name: '社会救助和养老服务工作',
    type: '行政审批',
    timeLimit: '7个工作日',
    fee: '免费',
    process: [
      '提交申请材料',
      '窗口受理',
      '部门审核',
      '审批',
      '服务提供'
    ],
    materials: [
      '身份证原件及复印件',
      '户口本原件及复印件',
      '申请表',
      '相关证明材料'
    ]
  },
  {
    id: 'AP002',
    name: '就业和社会保障工作',
    type: '行政审批',
    timeLimit: '5个工作日',
    fee: '免费',
    process: [
      '提交申请材料',
      '窗口受理',
      '资格审核',
      '批准',
      '办理相关手续'
    ],
    materials: [
      '身份证原件及复印件',
      '就业/社保申请表',
      '相关资格证明'
    ]
  },
  {
    id: 'AP003',
    name: '乡村建设、不动产登记工作',
    type: '行政审批',
    timeLimit: '10个工作日',
    fee: '按规定收费',
    process: [
      '提交申请材料',
      '窗口受理',
      '现场勘查',
      '部门审核',
      '批准登记'
    ],
    materials: [
      '身份证原件及复印件',
      '土地/房屋权属证明',
      '测绘图纸',
      '申请表'
    ]
  },
  {
    id: 'AP004',
    name: '农业技术推广、农业灾害、植物病虫害监测和预防等工作',
    type: '服务事项',
    timeLimit: '即时办理',
    fee: '免费',
    process: [
      '提出服务需求',
      '技术人员对接',
      '现场指导',
      '跟踪服务'
    ],
    materials: [
      '服务申请表',
      '相关情况说明'
    ]
  },
  {
    id: 'AP005',
    name: '畜牧兽医、动植物疫病防控和检疫等相关工作',
    type: '服务事项',
    timeLimit: '3个工作日',
    fee: '免费',
    process: [
      '提出申请',
      '专业人员上门',
      '检疫/防疫服务',
      '出具相关证明'
    ],
    materials: [
      '申请表',
      '养殖场/动植物情况说明'
    ]
  },
  {
    id: 'AP006',
    name: '农业农村经济与资源服务等工作',
    type: '服务事项',
    timeLimit: '5个工作日',
    fee: '免费',
    process: [
      '提出服务需求',
      '窗口受理',
      '专业人员对接',
      '提供服务'
    ],
    materials: [
      '服务申请表',
      '相关资料'
    ]
  },
  {
    id: 'AP007',
    name: '农机相关工作',
    type: '服务事项',
    timeLimit: '即时办理',
    fee: '免费',
    process: [
      '提出服务需求',
      '技术人员对接',
      '提供技术支持'
    ],
    materials: [
      '服务申请表',
      '农机情况说明'
    ]
  },
  {
    id: 'AP008',
    name: '卫生健康工作',
    type: '服务事项',
    timeLimit: '即时办理',
    fee: '免费',
    process: [
      '提出服务需求',
      '窗口受理',
      '提供健康服务'
    ],
    materials: [
      '身份证原件及复印件',
      '健康服务申请表'
    ]
  },
  {
    id: 'AP009',
    name: '计划生育工作',
    type: '行政审批',
    timeLimit: '5个工作日',
    fee: '免费',
    process: [
      '提交申请材料',
      '窗口受理',
      '审核',
      '办理相关手续'
    ],
    materials: [
      '身份证原件及复印件',
      '户口本原件及复印件',
      '结婚证',
      '申请表'
    ]
  },
  {
    id: 'AP010',
    name: '医疗保障经办工作',
    type: '行政审批',
    timeLimit: '3个工作日',
    fee: '免费',
    process: [
      '提交申请材料',
      '窗口受理',
      '审核',
      '办理医保手续'
    ],
    materials: [
      '身份证原件及复印件',
      '户口本原件及复印件',
      '医保申请表'
    ]
  },
  {
    id: 'AP011',
    name: '法律服务工作，为进入申心的各部门及其工作人员进行日常监督',
    type: '服务事项',
    timeLimit: '7个工作日',
    fee: '免费',
    process: [
      '提出法律咨询',
      '窗口受理',
      '法律专业人员对接',
      '提供法律服务'
    ],
    materials: [
      '咨询/申请表',
      '相关案件材料'
    ]
  },
  {
    id: 'AP012',
    name: '行政审批服务工作，指导村级组织便民服务站点日常工作开展',
    type: '服务事项',
    timeLimit: '长期服务',
    fee: '免费',
    process: [
      '提出指导需求',
      '安排专人对接',
      '提供指导服务',
      '跟踪服务效果'
    ],
    materials: [
      '服务站点基本情况',
      '需求说明'
    ]
  }
],
      showDetail: false,
      currentItem: {},
      
      // 窗口人员绩效管理数据
      staffSearchKeyword: '',
      staffList: [
        {
          id: 'EMP001',
          name: '李明',
          department: '行政审批科',
          attendance: '优',
          businessCount: 156,
          quality: 95,
          attendanceDetails: {
            present: 22,
            leave: 0,
            late: 0,
            early: 0
          },
          businessDetails: {
            onTime: 152,
            delayed: 4
          },
          qualityDetails: {
            satisfaction: 98,
            complaints: 0,
            errorRate: 1.2
          }
        },
        {
          id: 'EMP002',
          name: '王芳',
          department: '行政审批科',
          attendance: '良',
          businessCount: 142,
          quality: 88,
          attendanceDetails: {
            present: 20,
            leave: 2,
            late: 1,
            early: 0
          },
          businessDetails: {
            onTime: 135,
            delayed: 7
          },
          qualityDetails: {
            satisfaction: 92,
            complaints: 1,
            errorRate: 3.5
          }
        },
        {
          id: 'EMP003',
          name: '张伟',
          department: '便民服务科',
          attendance: '优',
          businessCount: 178,
          quality: 92,
          attendanceDetails: {
            present: 22,
            leave: 0,
            late: 0,
            early: 0
          },
          businessDetails: {
            onTime: 170,
            delayed: 8
          },
          qualityDetails: {
            satisfaction: 95,
            complaints: 0,
            errorRate: 2.2
          }
        },
        {
          id: 'EMP004',
          name: '刘洋',
          department: '便民服务科',
          attendance: '中',
          businessCount: 120,
          quality: 75,
          attendanceDetails: {
            present: 18,
            leave: 2,
            late: 3,
            early: 1
          },
          businessDetails: {
            onTime: 105,
            delayed: 15
          },
          qualityDetails: {
            satisfaction: 82,
            complaints: 2,
            errorRate: 6.5
          }
        },
        {
          id: 'EMP005',
          name: '赵红',
          department: '行政审批科',
          attendance: '良',
          businessCount: 135,
          quality: 85,
          attendanceDetails: {
            present: 21,
            leave: 1,
            late: 1,
            early: 0
          },
          businessDetails: {
            onTime: 128,
            delayed: 7
          },
          qualityDetails: {
            satisfaction: 90,
            complaints: 1,
            errorRate: 4.0
          }
        }
      ],
      showStaffDetail: false,
      currentStaff: {},
      
      // 村（社区）便民服务站点指导数据
      documentSearchKeyword: '',
      documents: [
        {
          id: 'DOC001',
          title: '村级便民服务站点标准化建设指南',
          type: '工作指导',
          date: '2024-04-10',
          description: '规范村级便民服务站点的建设标准、功能布局和服务内容',
          content: '<p>为进一步规范村级便民服务站点建设，提升基层公共服务水平，特制定本指南：</p><p><strong>一、建设标准</strong></p><p>1. 服务场所面积不少于60平方米</p><p>2. 统一标识标牌，设置明显的引导标识</p><p>3. 配备必要的办公设备和网络设施</p><p><strong>二、功能布局</strong></p><p>1. 设置综合服务区、等候区、自助服务区</p><p>2. 公示栏应当醒目，内容更新及时</p><p>3. 配备饮水、医药等便民设施</p><p><strong>三、服务内容</strong></p><p>1. 提供政策咨询、表格下载、材料接收等基本服务</p><p>2. 开展计生服务、社保查询等便民服务</p><p>3. 协助开展农村产权交易、农业技术推广等特色服务</p>'
        },
        {
          id: 'DOC002',
          title: '社区便民服务站工作人员培训手册',
          type: '培训资料',
          date: '2024-03-25',
          description: '为社区便民服务站工作人员提供业务知识和服务技能培训',
          sections: [
            {
              title: '服务礼仪与沟通技巧',
              content: '包括服务态度、语言表达、非语言沟通、投诉处理等内容'
            },
            {
              title: '常见业务办理流程',
              content: '详细介绍社保、医保、户籍等常见业务的办理流程和注意事项'
            },
            {
              title: '信息系统操作指南',
              content: '介绍便民服务信息系统的基本操作和常见问题解决方法'
            }
          ]
        },
        {
          id: 'DOC003',
          title: '村（社区）便民服务站点考核评估标准',
          type: '工作指导',
          date: '2024-02-15',
          description: '明确村（社区）便民服务站点的考核指标和评估方法',
          content: '<p>为加强对村（社区）便民服务站点的管理和指导，特制定本考核评估标准：</p><p><strong>一、考核指标</strong></p><p>1. 基础建设（25分）：包括场地设施、标识标牌、设备配置等</p><p>2. 服务质量（35分）：包括服务态度、办事效率、群众满意度等</p><p>3. 业务能力（25分）：包括业务熟悉程度、培训参与情况、创新服务等</p><p>4. 制度建设（15分）：包括工作制度、信息公开、档案管理等</p><p><strong>二、评估方法</strong></p><p>1. 日常检查：每季度不少于1次</p><p>2. 明查暗访：每半年不少于2次</p><p>3. 群众评议：每年组织1次群众满意度调查</p><p><strong>三、评估结果应用</strong></p><p>1. 评估结果分为优秀、良好、合格、不合格四个等级</p><p>2. 对评估优秀的站点给予表彰和奖励</p><p>3. 对评估不合格的站点进行重点帮扶和指导</p>'
        },
        {
          id: 'DOC004',
          title: '便民服务事项办理指南汇编',
          type: '培训资料',
          date: '2024-01-20',
          description: '汇总各类便民服务事项的办理流程、所需材料和注意事项',
          sections: [
            {
              title: '户籍类事项',
              content: '包括户口迁移、户口本补办、身份证办理等事项的详细指南'
            },
            {
              title: '社保类事项',
              content: '包括社保参保、待遇领取、信息变更等事项的详细指南'
            },
            {
              title: '民政类事项',
              content: '包括低保申请、特困救助、优抚安置等事项的详细指南'
            }
          ]
        },
        {
          id: 'DOC005',
          title: '村（社区）便民服务站点信息化建设方案',
          type: '工作指导',
          date: '2023-12-10',
          description: '指导村（社区）便民服务站点开展信息化建设，提升服务效能',
          content: '<p>为推进村（社区）便民服务站点信息化建设，提升基层公共服务智能化水平，特制定本方案：</p><p><strong>一、建设目标</strong></p><p>1. 实现便民服务事项网上可查、网上可办</p><p>2. 建立村（社区）便民服务数据库，实现数据共享</p><p>3. 提升服务效率，改善群众办事体验</p><p><strong>二、建设内容</strong></p><p>1. 硬件设施：配备电脑、打印机、扫描仪、自助终端等设备</p><p>2. 网络建设：接入政务外网，保障网络安全稳定</p><p>3. 系统建设：部署便民服务管理系统，对接上级部门业务系统</p><p><strong>三、实施步骤</strong></p><p>1. 前期调研：了解各站点现状和需求</p><p>2. 分步实施：先试点后推广，分批次建设</p><p>3. 培训指导：对工作人员进行系统操作培训</p><p>4. 评估完善：定期评估系统运行情况，持续优化完善</p>'
        }
      ],
      showDocPreview: false,
      currentDocument: {}
    };
  },
  computed: {
    // 行政审批与服务事项过滤
    filteredApprovalItems() {
      if (!this.approvalSearchKeyword) {
        return this.approvalItems;
      }
      const keyword = this.approvalSearchKeyword.toLowerCase();
      return this.approvalItems.filter(item => 
        item.name.toLowerCase().includes(keyword) || 
        item.type.toLowerCase().includes(keyword)
      );
    },
    
    // 窗口人员绩效管理过滤
    filteredStaffList() {
      if (!this.staffSearchKeyword) {
        return this.staffList;
      }
      const keyword = this.staffSearchKeyword.toLowerCase();
      return this.staffList.filter(staff => 
        staff.name.toLowerCase().includes(keyword) || 
        staff.id.toLowerCase().includes(keyword) ||
        staff.department.toLowerCase().includes(keyword)
      );
    },
    
    // 村（社区）便民服务站点指导文件过滤
    filteredDocuments() {
      if (!this.documentSearchKeyword) {
        return this.documents;
      }
      const keyword = this.documentSearchKeyword.toLowerCase();
      return this.documents.filter(doc => 
        doc.title.toLowerCase().includes(keyword) || 
        doc.type.toLowerCase().includes(keyword) ||
        doc.description.toLowerCase().includes(keyword)
      );
    }
  },
  methods: {
    // 全局搜索
    searchAll() {
      // 根据搜索关键字在所有模块中搜索
      if (this.searchKeyword) {
        // 在行政审批与服务事项中搜索
        const approvalResults = this.approvalItems.filter(item => 
          item.name.toLowerCase().includes(this.searchKeyword.toLowerCase())
        );
        
        // 在窗口人员绩效管理中搜索
        const staffResults = this.staffList.filter(staff => 
          staff.name.toLowerCase().includes(this.searchKeyword.toLowerCase())
        );
        
        // 在村（社区）便民服务站点指导中搜索
        const docResults = this.documents.filter(doc => 
          doc.title.toLowerCase().includes(this.searchKeyword.toLowerCase())
        );
        
        // 根据搜索结果切换到相应的标签页
        if (approvalResults.length > 0) {
          this.activeTab = 0;
          this.approvalSearchKeyword = this.searchKeyword;
        } else if (staffResults.length > 0) {
          this.activeTab = 1;
          this.staffSearchKeyword = this.searchKeyword;
        } else if (docResults.length > 0) {
          this.activeTab = 2;
          this.documentSearchKeyword = this.searchKeyword;
        }
      }
    },
    
    // 行政审批与服务事项搜索
    searchApprovalItems() {
      // 已通过计算属性实现
    },
    
    // 显示事项详情
    showItemDetail(item) {
      this.currentItem = item;
      this.showDetail = true;
    },
    
    // 窗口人员绩效管理搜索
    searchStaffPerformance() {
      // 已通过计算属性实现
    },
    
    // 获取考勤状态样式
    getAttendanceClass(attendance) {
      switch (attendance) {
        case '优': return 'excellent';
        case '良': return 'good';
        case '中': return 'average';
        case '差': return 'poor';
        default: return '';
      }
    },
    
    // 获取质量评分颜色
    getQualityColor(quality) {
      if (quality >= 90) return '#4CAF50';
      if (quality >= 80) return '#8BC34A';
      if (quality >= 70) return '#FFC107';
      if (quality >= 60) return '#FF9800';
      return '#F44336';
    },
    
    // 查看人员详情
    viewStaffDetail(staff) {
      this.currentStaff = staff;
      this.showStaffDetail = true;
    },
    
    // 村（社区）便民服务站点指导文件搜索
    searchDocuments() {
      // 已通过计算属性实现
    },
    
    // 获取文档图标类名
    getDocumentIconClass(type) {
      switch (type) {
        case '工作指导': return 'guide-icon';
        case '培训资料': return 'training-icon';
        default: return 'document-icon';
      }
    },
    
    // 获取文档图标
    getDocumentIcon(type) {
      switch (type) {
        case '工作指导': return '📋';
        case '培训资料': return '📚';
        default: return '📄';
      }
    },
    
    // 预览文档
    previewDocument(doc) {
      this.currentDocument = doc;
      this.showDocPreview = true;
    },
    
    // 下载文档
    downloadDocument(doc) {
      // 实际项目中应该调用下载API
      alert(`正在下载文件：${doc.title}`);
    }
  }
};
</script>

<style>
/* 全局样式 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
  font-family: "Microsoft YaHei", "PingFang SC", sans-serif;
}

.admin-service-system {
  width: 100%;
  min-height: 100vh;
  margin-top: -40px;
  background-color: #f5f5f5;
}

/* 头部样式 */
.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px 20px;
  background-color: #fff;
}

.header-left {
  display: flex;
  align-items: center;
}

.logo {
  width: 50px;
  height: 50px;
  margin-right: 10px;
}

.title {
  font-size: 24px;
  color: #e60012;
  font-weight: bold;
}

.header-right {
  font-size: 14px;
  color: #666;
}

/* 主导航样式 */
.main-nav {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
  height: 50px;
  background-color: #2c64ae;
  color: #fff;
}

.nav-items {
  display: flex;
}

.nav-item {
  padding: 0 15px;
  line-height: 50px;
  color: #fff;
  text-decoration: none;
  font-size: 16px;
}

.nav-item:hover {
  background-color: #1e4c8a;
}

.search-box {
  display: flex;
  align-items: center;
}

.search-input {
  width: 200px;
  height: 30px;
  padding: 0 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  outline: none;
}

.search-btn {
  width: 30px;
  height: 30px;
  margin-left: 5px;
  background-color: #fff;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
}

.user-info {
  display: flex;
  align-items: center;
}

.user-name {
  margin-left: 10px;
  font-size: 14px;
}

/* 系统标题样式 */
.system-title {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px 20px;
  background-color: #fff;
  border-bottom: 1px solid #ddd;
}

.left-title {
  font-size: 18px;
  color: #333;
}

.right-title {
  font-size: 18px;
  color: #e60012;
  font-weight: bold;
}

/* 主要内容区域样式 */
.main-content {
  padding: 20px;
}

/* 标签页样式 */
.tabs {
  display: flex;
  margin-bottom: 20px;
  background-color: #fff;
  border-radius: 4px;
  overflow: hidden;
}

.tab {
  padding: 12px 20px;
  cursor: pointer;
  font-size: 16px;
  color: #666;
  border-bottom: 2px solid transparent;
}

.tab.active {
  color: #2c64ae;
  border-bottom: 2px solid #2c64ae;
  font-weight: bold;
}

/* 标签页内容样式 */
.tab-content {
  background-color: #fff;
  border-radius: 4px;
  padding: 20px;
  min-height: 500px;
}

/* 搜索区域样式 */
.search-section {
  display: flex;
  margin-bottom: 20px;
}

.search-section .search-input {
  flex: 1;
  height: 36px;
  padding: 0 15px;
  border: 1px solid #ddd;
  border-radius: 4px;
  outline: none;
}

.search-section .search-btn {
  width: 80px;
  height: 36px;
  margin-left: 10px;
  background-color: #2c64ae;
  color: #fff;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

/* 行政审批与服务事项样式 */
.items-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
}

.item-card {
  padding: 15px;
  border: 1px solid #ddd;
  border-radius: 4px;
  background-color: #fff;
  cursor: pointer;
  transition: all 0.3s;
}

.item-card:hover {
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  transform: translateY(-2px);
}

.item-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}

.item-header h3 {
  font-size: 16px;
  color: #333;
}

.item-tag {
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
  color: #fff;
}

.item-tag.approval {
  background-color: #2c64ae;
}

.item-tag.service {
  background-color: #4caf50;
}

.item-info {
  font-size: 14px;
  color: #666;
}

.item-info p {
  margin-bottom: 5px;
}

/* 弹窗样式 */
.detail-modal {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 1000;
}

.modal-content {
  width: 80%;
  max-width: 800px;
  max-height: 80vh;
  background-color: #fff;
  border-radius: 4px;
  overflow: auto;
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 20px;
  border-bottom: 1px solid #ddd;
}

.modal-header h3 {
  font-size: 18px;
  color: #333;
}

.close-btn {
  width: 30px;
  height: 30px;
  background-color: transparent;
  border: none;
  font-size: 20px;
  cursor: pointer;
  color: #999;
}

.modal-body {
  padding: 20px;
}

.detail-item {
  margin-bottom: 20px;
}

.detail-item h4 {
  font-size: 16px;
  color: #333;
  margin-bottom: 10px;
}

.process-steps {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.process-step {
  display: flex;
  align-items: flex-start;
}

.step-number {
  width: 24px;
  height: 24px;
  background-color: #2c64ae;
  color: #fff;
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  margin-right: 10px;
  flex-shrink: 0;
}

.step-content {
  flex: 1;
  padding-top: 2px;
}

.materials-list {
  padding-left: 20px;
}

.materials-list li {
  margin-bottom: 5px;
}

/* 窗口人员绩效管理样式 */
.table-container {
  overflow-x: auto;
}

.staff-table {
  width: 100%;
  border-collapse: collapse;
}

.staff-table th,
.staff-table td {
  padding: 12px 15px;
  text-align: left;
  border-bottom: 1px solid #ddd;
}

.staff-table th {
  background-color: #f5f5f5;
  font-weight: bold;
  color: #333;
}

.staff-table tr:hover {
  background-color: #f9f9f9;
}

.status {
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
  color: #fff;
}

.status.excellent {
  background-color: #4caf50;
}

.status.good {
  background-color: #8bc34a;
}

.status.average {
  background-color: #ffc107;
}

.status.poor {
  background-color: #f44336;
}

.quality-bar {
  width: 100px;
  height: 8px;
  background-color: #eee;
  border-radius: 4px;
  overflow: hidden;
  margin-bottom: 5px;
}

.quality-progress {
  height: 100%;
  border-radius: 4px;
}

.view-btn {
  padding: 4px 8px;
  background-color: #2c64ae;
  color: #fff;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 12px;
}

/* 人员绩效详情样式 */
.staff-info {
  display: flex;
  flex-wrap: wrap;
  gap: 20px;
  margin-bottom: 20px;
  padding-bottom: 20px;
  border-bottom: 1px solid #eee;
}

.info-item {
  display: flex;
  align-items: center;
}

.label {
  font-weight: bold;
  margin-right: 5px;
  color: #666;
}

.value {
  color: #333;
}

.performance-details h4 {
  margin: 15px 0 10px;
  color: #333;
}

.attendance-chart,
.business-details,
.quality-details {
  display: flex;
  flex-wrap: wrap;
  gap: 20px;
  margin-bottom: 20px;
}

.chart-item,
.business-item,
.quality-item {
  flex: 1;
  min-width: 120px;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 4px;
  text-align: center;
}

.chart-label,
.business-label,
.quality-label {
  font-size: 14px;
  color: #666;
  margin-bottom: 5px;
}

.chart-value,
.business-value,
.quality-value {
  font-size: 18px;
  font-weight: bold;
  color: #333;
}

/* 村（社区）便民服务站点指导样式 */
.documents-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.document-card {
  display: flex;
  padding: 15px;
  border: 1px solid #ddd;
  border-radius: 4px;
  background-color: #fff;
}

.document-icon {
  width: 50px;
  height: 50px;
  border-radius: 4px;
  display: flex;
  justify-content: center;
  align-items: center;
  margin-right: 15px;
  font-size: 24px;
}

.guide-icon {
  background-color: #2c64ae;
  color: #fff;
}

.training-icon {
  background-color: #4caf50;
  color: #fff;
}

.document-info {
  flex: 1;
}

.document-info h3 {
  font-size: 16px;
  color: #333;
  margin-bottom: 5px;
}

.document-desc {
  font-size: 14px;
  color: #666;
  margin-bottom: 10px;
}

.document-meta {
  display: flex;
  align-items: center;
  font-size: 12px;
  color: #999;
}

.document-type {
  margin-right: 15px;
}

.document-actions {
  display: flex;
  flex-direction: column;
  gap: 10px;
  justify-content: center;
}

.preview-btn,
.download-btn {
  padding: 6px 12px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.preview-btn {
  background-color: #f5f5f5;
  color: #333;
}

.download-btn {
  background-color: #2c64ae;
  color: #fff;
}

/* 文件预览样式 */
.document-preview {
  padding: 20px;
}

.preview-header {
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid #eee;
}

.preview-header h4 {
  font-size: 18px;
  color: #333;
  margin-bottom: 10px;
}

.preview-header p {
  font-size: 14px;
  color: #666;
  margin-bottom: 5px;
}

.preview-content {
  margin-bottom: 20px;
}

.preview-content p {
  margin-bottom: 15px;
  line-height: 1.6;
}

.training-sections {
  margin-top: 20px;
}

.training-section {
  margin-bottom: 15px;
}

.training-section h5 {
  font-size: 16px;
  color: #333;
  margin-bottom: 10px;
}

.preview-footer {
  display: flex;
  justify-content: center;
  margin-top: 20px;
}

.no-data {
  padding: 50px 0;
  text-align: center;
  color: #999;
  font-size: 16px;
}

/* 响应式适配 */
@media screen and (max-width: 768px) {
  .header-left .title {
    font-size: 18px;
  }
  
  .header-right {
    display: none;
  }
  
  .main-nav {
    flex-direction: column;
    height: auto;
    padding: 10px;
  }
  
  .nav-items {
    width: 100%;
    overflow-x: auto;
    white-space: nowrap;
    margin-bottom: 10px;
  }
  
  .nav-item {
    padding: 0 10px;
    line-height: 40px;
    font-size: 14px;
  }
  
  .search-box {
    width: 100%;
    margin-bottom: 10px;
  }
  
  .search-input {
    width: 100%;
  }
  
  .system-title {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .left-title, .right-title {
    font-size: 16px;
    margin-bottom: 5px;
  }
  
  .tabs {
    flex-wrap: wrap;
  }
  
  .tab {
    padding: 10px 15px;
    font-size: 14px;
    flex: 1;
    text-align: center;
  }
  
  .items-list {
    grid-template-columns: 1fr;
  }
  
  .staff-table th, .staff-table td {
    padding: 8px 10px;
    font-size: 14px;
  }
  
  .modal-content {
    width: 95%;
  }
  
  .document-card {
    flex-direction: column;
  }
  
  .document-icon {
    margin-bottom: 10px;
  }
  
  .document-actions {
    flex-direction: row;
    margin-top: 10px;
  }
}

/* 页脚样式 */
.footer {
  background-color: #333;
  color: #fff;
  padding: 20px 0;
  text-align: center;
  position: relative;
  bottom: 0;
  margin-top: 20px;
}

.footer-content {
  text-align: center;
}

.footer-content p {
  margin: 5px 0;
  font-size: 14px;
}

</style>