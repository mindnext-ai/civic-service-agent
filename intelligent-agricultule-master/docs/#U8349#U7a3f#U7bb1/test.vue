<template>
  <div class="navigation-container">
    <!-- 顶部标题栏 -->
    <div class="nav-header">
      <div class="logo-container" @click="goToHomepage">
        <div class="logo-placeholder"></div>
        <h1 class="platform-title">下曲镇机关平台</h1>
      </div>
      <div class="header-controls">
        <div class="search-box">
          <input type="text" placeholder="搜索..." class="search-input">
          <div class="icon-placeholder search-icon-placeholder"></div>
        </div>
        <div class="user-controls">
          <div class="icon-placeholder notification-icon-placeholder"></div>
          <div class="user-avatar">
            <div class="icon-placeholder user-icon-placeholder"></div>
          </div>
          <span class="username">管理员</span>
          <div class="icon-placeholder dropdown-icon-placeholder"></div>
        </div>
      </div>
    </div>

    <!-- 主导航区域 -->
    <div class="nav-main">
      <!-- 侧边导航栏 -->
      <div class="sidebar" :class="{ 'sidebar-collapsed': isCollapsed }">
        <div class="sidebar-toggle" @click="toggleSidebar">
          <div class="icon-placeholder toggle-icon-placeholder"></div>
        </div>

        <!-- 首页导航项 -->
        <div class="nav-section">
          <div class="nav-item" :class="{ active: activeMainSection === '首页' }" @click="goToHomepage">
            <div class="icon-placeholder nav-icon-placeholder"></div>
            <span class="nav-text" v-show="!isCollapsed">首页</span>
          </div>
        </div>

        <div class="nav-section">
          <div class="nav-item" :class="{ active: activeMainSection === '镇情概况' }" @click="setActiveMainSection('镇情概况')">
            <div class="icon-placeholder nav-icon-placeholder"></div>
            <span class="nav-text" v-show="!isCollapsed">镇情概况</span>
            <div v-if="activeMainSection === '镇情概况' && !isCollapsed" class="icon-placeholder arrow-icon-placeholder"></div>
          </div>
          <div class="sub-menu" v-if="activeMainSection === '镇情概况' && !isCollapsed">
            <div class="sub-item" v-for="(item, index) in townOverview" :key="index" @click="setActiveSubSection(item)">
              <span class="sub-text">{{ item }}</span>
            </div>
          </div>
        </div>

        <div class="nav-section">
          <div class="nav-item" :class="{ active: activeMainSection === '机构设置' }" @click="setActiveMainSection('机构设置')">
            <div class="icon-placeholder nav-icon-placeholder"></div>
            <span class="nav-text" v-show="!isCollapsed">机构设置</span>
            <div v-if="activeMainSection === '机构设置' && !isCollapsed" class="icon-placeholder arrow-icon-placeholder"></div>
          </div>
          <div class="sub-menu" v-if="activeMainSection === '机构设置' && !isCollapsed">
            <div class="sub-item" v-for="(item, index) in organizationStructure" :key="index" @click="setActiveSubSection(item)">
              <span class="sub-text">{{ item }}</span>
            </div>
          </div>
        </div>

        <div class="nav-section">
          <div class="nav-item" :class="{ active: activeMainSection === '五办一站两中心' || departmentSections.includes(activeMainSection) }" @click="setActiveMainSection('五办一站两中心')">
            <div class="icon-placeholder nav-icon-placeholder"></div>
            <span class="nav-text" v-show="!isCollapsed">五办一站两中心</span>
            <div v-if="(activeMainSection === '五办一站两中心' || departmentSections.includes(activeMainSection)) && !isCollapsed" class="icon-placeholder arrow-icon-placeholder"></div>
          </div>
          <div class="sub-menu" v-if="(activeMainSection === '五办一站两中心' || departmentSections.includes(activeMainSection)) && !isCollapsed">
            <div 
              v-for="(dept, index) in departments" 
              :key="index" 
              class="sub-item" 
              :class="{ active: activeMainSection === dept.name }"
              @click="setActiveMainSection(dept.name)"
            >
              <div class="icon-placeholder sub-icon-placeholder"></div>
              <span class="sub-text">{{ dept.name }}</span>
            </div>
          </div>
        </div>
      </div>

      <!-- 内容区域 -->
      <div class="content-area">
        <!-- 面包屑导航 -->
        <div class="breadcrumb">
          <div class="icon-placeholder home-icon-placeholder" @click="goToHomepage"></div>
          <span class="breadcrumb-separator">/</span>
          <span class="breadcrumb-item">{{ activeMainSection }}</span>
          <template v-if="activeSubSection">
            <span class="breadcrumb-separator">/</span>
            <span class="breadcrumb-item">{{ activeSubSection }}</span>
          </template>
          <template v-if="activeThirdSection">
            <span class="breadcrumb-separator">/</span>
            <span class="breadcrumb-item">{{ activeThirdSection }}</span>
          </template>
        </div>

        <!-- 首页内容 -->
        <div v-if="activeMainSection === '首页'" class="homepage-content">
          <div class="welcome-section">
            <div class="welcome-header">
              <h2 class="welcome-title">欢迎访问下曲镇机关平台</h2>
              <p class="welcome-subtitle">为您提供全面的政务信息和便民服务</p>
            </div>
            <div class="welcome-banner">
              <div class="banner-placeholder"></div>
            </div>
          </div>

          <div class="quick-access-section">
            <h3 class="section-title">快速通道</h3>
            <div class="quick-access-grid">
              <div v-for="(item, index) in quickAccessItems" :key="index" class="quick-access-item">
                <div class="quick-icon-placeholder"></div>
                <span class="quick-text">{{ item }}</span>
              </div>
            </div>
          </div>

          <div class="homepage-two-column">
            <div class="news-section">
              <h3 class="section-title">通知公告</h3>
              <div class="news-list">
                <div v-for="(item, index) in newsItems" :key="index" class="news-item">
                  <div class="news-dot"></div>
                  <span class="news-title">{{ item.title }}</span>
                  <span class="news-date">{{ item.date }}</span>
                </div>
              </div>
            </div>

            <div class="stats-section">
              <h3 class="section-title">工作统计</h3>
              <div class="stats-grid">
                <div v-for="(stat, index) in statsItems" :key="index" class="stat-item">
                  <div class="stat-value">{{ stat.value }}</div>
                  <div class="stat-label">{{ stat.label }}</div>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 五办一站两中心分级页面 -->
        <div v-else-if="activeMainSection === '五办一站两中心'" class="departments-grid">
          <div class="departments-header">
            <h2 class="departments-title">五办一站两中心</h2>
            <p class="departments-subtitle">下曲镇政府机构设置</p>
          </div>
          <div class="departments-list">
            <div 
              v-for="(dept, index) in departments" 
              :key="index" 
              class="department-card"
              @click="setActiveDepartment(dept.name)"
            >
              <div class="dept-icon-placeholder"></div>
              <h3 class="dept-card-title">{{ dept.name }}</h3>
              <p class="dept-card-desc">{{ getDepartmentShortDesc(dept.name) }}</p>
              <div class="dept-card-action">查看详情</div>
            </div>
          </div>
        </div>

        <!-- 部门详细导航 -->
        <div v-else-if="departmentSections.includes(activeMainSection)" class="department-nav">
          <div class="department-header">
            <div class="icon-placeholder department-icon-placeholder"></div>
            <h2 class="department-title">{{ activeMainSection }}</h2>
            <button v-if="activeSubSection !== '部门介绍'" class="dept-intro-btn" @click="viewDepartmentIntro">部门介绍</button>
            <button v-else class="dept-back-btn" @click="clearSubSection">返回</button>
          </div>

          <!-- 部门介绍内容 -->
          <div v-if="activeSubSection === '部门介绍'" class="department-intro-content">
            <div class="dept-sections">
              <div class="dept-section">
                <h3 class="dept-section-title">部门职责</h3>
                <div class="dept-description">
                  <p>{{ getDepartmentDescription(activeMainSection) }}</p>
                </div>
              </div>

              <div class="dept-section">
                <h3 class="dept-section-title">主要职权</h3>
                <div class="dept-responsibilities">
                  <div v-for="(item, index) in getDepartmentResponsibilities(activeMainSection)" :key="index" class="responsibility-item">
                    <div class="responsibility-number">{{ index + 1 }}</div>
                    <div class="responsibility-text">{{ item }}</div>
                  </div>
                </div>
              </div>

              <div class="dept-section">
                <h3 class="dept-section-title">部门人员</h3>
                <div class="dept-staff">
                  <div v-for="(person, index) in getDepartmentStaff(activeMainSection)" :key="index" class="staff-card">
                    <div class="staff-photo-placeholder"></div>
                    <div class="staff-info">
                      <div class="staff-name">{{ person.name }}</div>
                      <div class="staff-position">{{ person.position }}</div>
                    </div>
                  </div>
                </div>
              </div>

              <div class="dept-section">
                <h3 class="dept-section-title">联系方式</h3>
                <div class="dept-contact">
                  <div class="contact-item">
                    <div class="contact-label">办公地点：</div>
                    <div class="contact-value">下曲镇政府大楼{{ getDepartmentLocation(activeMainSection) }}</div>
                  </div>
                  <div class="contact-item">
                    <div class="contact-label">联系电话：</div>
                    <div class="contact-value">{{ getDepartmentPhone(activeMainSection) }}</div>
                  </div>
                  <div class="contact-item">
                    <div class="contact-label">办公时间：</div>
                    <div class="contact-value">周一至周五 8:30-12:00, 14:30-17:30</div>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- 部门功能导航 -->
          <div v-else-if="!activeSubSection" class="department-functions">
            <div 
              v-for="(section, index) in getDepartmentSections(activeMainSection)" 
              :key="index"
              class="function-card"
              @click="setActiveSubSection(section.name)"
            >
              <div class="function-icon-placeholder"></div>
              <h3 class="function-title">{{ section.name }}</h3>
              <p class="function-desc">{{ getFunctionDescription(section.name) }}</p>
            </div>
          </div>

          <!-- 部门功能详情 -->
          <div v-else class="department-content">
            <div class="department-menu">
              <div class="menu-header">
                <h3 class="menu-title">{{ activeSubSection }}</h3>
                <button class="menu-back-btn" @click="clearSubSection">返回</button>
              </div>
              <div class="menu-items">
                <div 
                  v-for="(item, itemIndex) in getSubSectionItems(activeMainSection, activeSubSection)" 
                  :key="itemIndex"
                  class="menu-item"
                  :class="{ active: activeThirdSection === item }"
                  @click="setActiveThirdSection(item)"
                >
                  <div class="icon-placeholder circle-icon-placeholder"></div>
                  <span class="item-text">{{ item }}</span>
                </div>
              </div>
            </div>

            <div class="department-detail">
              <div class="detail-header">
                <h3 class="detail-title">{{ activeThirdSection || activeSubSection }}</h3>
              </div>
              <div class="detail-content">
                <div class="placeholder-content">
                  <div class="icon-placeholder file-icon-placeholder"></div>
                  <p class="placeholder-text">请选择具体内容查看详情</p>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 其他内容区域 -->
        <div class="general-content" v-else-if="activeMainSection !== '首页'">
          <div class="content-header">
            <h2 class="content-title">{{ activeSubSection || activeMainSection }}</h2>
          </div>
          <div class="content-body">
            <div class="placeholder-content">
              <div class="icon-placeholder file-icon-placeholder"></div>
              <p class="placeholder-text">请选择具体内容查看详情</p>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

// 侧边栏折叠状态
const isCollapsed = ref(false)
const toggleSidebar = () => {
  isCollapsed.value = !isCollapsed.value
}

// 活动导航项
const activeMainSection = ref('首页')
const activeSubSection = ref('')
const activeThirdSection = ref('')

// 首页跳转
const goToHomepage = () => {
  activeMainSection.value = '首页'
  activeSubSection.value = ''
  activeThirdSection.value = ''
}

// 设置活动主部分
const setActiveMainSection = (section) => {
  if (activeMainSection.value === section) {
    return
  }
  activeMainSection.value = section
  activeSubSection.value = ''
  activeThirdSection.value = ''
}

// 设置活动部门（显示部门介绍）
const setActiveDepartment = (department) => {
  activeMainSection.value = department
  activeSubSection.value = ''
  activeThirdSection.value = ''
}

// 查看部门介绍
const viewDepartmentIntro = () => {
  activeSubSection.value = '部门介绍'
  activeThirdSection.value = ''
}

// 清除子部分选择
const clearSubSection = () => {
  activeSubSection.value = ''
  activeThirdSection.value = ''
}

// 设置活动子部分
const setActiveSubSection = (section) => {
  if (activeSubSection.value === section) {
    activeSubSection.value = ''
    activeThirdSection.value = ''
    return
  }
  activeSubSection.value = section
  activeThirdSection.value = ''
  // 阻止事件冒泡
  event.stopPropagation()
}

// 设置活动三级部分
const setActiveThirdSection = (section) => {
  activeThirdSection.value = section
  // 阻止事件冒泡
  event.stopPropagation()
}

// 首页快速通道
const quickAccessItems = [
  '便民服务',
  '党建工作',
  '乡村振兴',
  '政策法规',
  '办事指南',
  '下载中心',
  '意见反馈',
  '联系我们'
]

// 首页新闻通知
const newsItems = [
  { title: '关于开展2025年度基层党建工作考核的通知', date: '2025-05-15' },
  { title: '下曲镇2025年乡村振兴工作实施方案', date: '2025-05-10' },
  { title: '关于加强农村人居环境整治的实施意见', date: '2025-05-05' },
  { title: '下曲镇2025年度民生工程项目公示', date: '2025-04-28' },
  { title: '关于开展安全生产大检查的通知', date: '2025-04-20' }
]

// 首页统计数据
const statsItems = [
  { value: '1,286', label: '党员总数' },
  { value: '42', label: '党组织数量' },
  { value: '24', label: '本月活动数' },
  { value: '156', label: '学习材料' }
]

// 镇情概况
const townOverview = [
  '人口',
  '土地',
  '交通',
  '自然人文资源',
  '特色',
  '获得荣誉'
]

// 机构设置
const organizationStructure = [
  '四大班子及职责',
  '五办一站两中心人员'
]

// 部门列表
const departments = [
  { name: '党建办' },
  { name: '党政办' },
  { name: '经济发展办' },
  { name: '社会事务办' },
  { name: '行政执法办' },
  { name: '便民服务中心' },
  { name: '党群服务中心' },
  { name: '退役军人事务站' }
]

// 部门部分
const departmentSections = computed(() => {
  return departments.map(dept => dept.name)
})

// 获取部门简短描述
const getDepartmentShortDesc = (departmentName) => {
  const shortDescs = {
    '党建办': '负责党的建设、组织工作、纪检监察、宣传思想等工作',
    '党政办': '负责综合协调、参谋助手、督查督办、服务保障等工作',
    '经济发展办': '负责经济发展和产业规划，推进乡村振兴',
    '社会事务办': '负责社会管理和公共服务，提升群众生活质量',
    '行政执法办': '负责行政执法和法制工作，确保依法行政',
    '便民服务中心': '为群众提供一站式服务，方便群众办事',
    '党群服务中心': '党员学习交流、群众参与活动的重要场所',
    '退役军人事务站': '负责退役军人服务和管理，维护退役军人权益'
  }
  return shortDescs[departmentName] || '暂无描述'
}

// 获取功能描述
const getFunctionDescription = (functionName) => {
  const descriptions = {
    '组织工作': '负责党员发展、党费收缴、党员培训等工作',
    '纪检工作': '负责监督执纪问责，维护党的纪律',
    '宣传工作': '负责理论学习、意识形态、环境卫生等工作',
    '社会工作': '负责两新组织党建、村务公开等工作',
    '统战工作': '负责团结党外人士和民营企业家',
    '群团工作': '负责指导工会、团委、妇联等群团组织工作',
    '编制工作': '负责管理机构编制和权责清单',
    '人民武装': '负责征兵和武装走访工作',
    '人大政协': '负责协助做好人大代表和政协委员联络工作',
    '综合保障': '负责文书、会务、值班等日常工作',
    '档案管理': '负责规范档案收集、整理、保管和利用',
    '内部财务': '负责预算编制、资产管理、结账报表等工作',
    '后勤保障': '负责办公场所和设备的管理维护',
    '农业（一产）': '负责促进种植业、畜牧业、林业等发展',
    '工业（二产）': '负责服务小微企业发展',
    '服务业（三产）': '负责管理经营场所',
    '耕地保护': '负责办理土地经营权证',
    '一事一议': '负责规范村级公益事业建设',
    '生态环保': '负责治理黑臭水体、禁烧秸秆等',
    '乡村振兴': '负责推进防返贫监测、人居环境整治等',
    '合同清理': '负责合同清理工作',
    '农业托管': '负责农业托管服务',
    '综治工作': '负责矛盾调解、禁毒铲毒、网格管理等工作',
    '应急工作': '负责安全生产、防汛抗旱、危房改造等工作',
    '文旅工作': '负责发展旅游资源、传承红色文化、促进卫生健康',
    '民政工作': '负责冬春救助、低保、五保、残疾救助等工作',
    '行政执法': '负责规范执法程序，制作执法文书',
    '法制审核': '负责审核行政决定和规范性文件',
    '低保': '负责审核低保申请，发放低保金',
    '特困供养': '负责做好特困人员救助供养',
    '临时救助': '负责为遭遇突发困难的家庭提供帮助',
    '高龄老人': '负责落实高龄补贴政策',
    '残疾人': '负责办理残疾证，落实补贴政策',
    '护理补贴': '负责为符合条件的对象发放补贴',
    '行政审批': '负责优化审批流程，提高办事效率',
    '计生服务': '负责提供计划生育咨询和服务',
    '党员教育管理': '负责组织党员学习培训',
    '党群志愿者': '负责开展志愿服务活动',
    '工作内容及程序': '负责退役军人服务和管理',
    '文书资料': '负责退役军人档案管理'
  }
  return descriptions[functionName] || '暂无描述'
}

// 获取部门描述
const getDepartmentDescription = (departmentName) => {
  const descriptions = {
    '党建办': '党建办是下曲镇党委的重要工作部门，主要负责党的建设、组织工作、纪检监察、宣传思想、统战工作、群团工作等方面的事务，是镇党委贯彻落实上级党委决策部署的重要执行机构。',
    '党政办': '党政办是下曲镇党委、政府的综合办事机构，承担着综合协调、参谋助手、督查督办、服务保障等职能，是镇党委、政府联系各部门、各村的重要枢纽。',
    '经济发展办': '经济发展办是下曲镇负责经济发展和产业规划的专门机构，主要负责农业、工业、服务业等产业的发展规划和管理，以及乡村振兴、土地管理等工作。',
    '社会事务办': '社会事务办是下曲镇负责社会管理和公共服务的职能部门，主要负责综治维稳、应急管理、文化旅游、民政事务等工作，致力于提升群众生活质量和社会治理水平。',
    '行政执法办': '行政执法办是下曲镇负责行政执法和法制工作的专门机构，主要负责行政执法、法制审核等工作，确保镇政府依法行政，维护法律法规的严肃性。',
    '便民服务中心': '便民服务中心是下曲镇为群众提供一站式服务的窗口单位，主要负责低保、特困供养、临时救助、高龄老人、残疾人服务、行政审批等工作，方便群众办事。',
    '党群服务中心': '党群服务中心是下曲镇党委联系服务群众的重要平台，主要负责党员教育管理、党群志愿服务等工作，是党员学习交流、群众参与活动的重要场所。',
    '退役军人事务站': '退役军人事务站是下曲镇负责退役军人服务和管理的专门机构，主要负责退役军人政策落实、服务保障、权益维护等工作，让退役军人感受到党和政府的关怀。'
  }
  return descriptions[departmentName] || '暂无部门描述'
}

// 获取部门职责
const getDepartmentResponsibilities = (departmentName) => {
  const responsibilities = {
    '党建办': [
      '负责党的建设和组织工作，抓好基层党组织建设和党员队伍管理',
      '负责纪检监察工作，维护党的纪律，监督执纪问责',
      '负责宣传思想工作，抓好理论学习和意识形态工作',
      '负责社会工作，加强两新组织党建和村务公开',
      '负责统战工作，团结党外人士和民营企业家',
      '负责群团工作，指导工会、团委、妇联等群团组织工作',
      '负责编制工作，管理机构编制和权责清单'
    ],
    '党政办': [
      '负责人民武装工作，做好征兵和武装走访工作',
      '负责人大政协工作，协助做好人大代表和政协委员联络工作',
      '负责综合保障工作，做好文书、会务、值班等日常工作',
      '负责档案管理工作，规范档案收集、整理、保管和利用',
      '负责内部财务工作，做好预算编制、资产管理、结账报表等工作',
      '负责后勤保障工作，做好办公场所和设备的管理维护'
    ],
    '经济发展办': [
      '负责农业发展工作，促进种植业、畜牧业、林业等发展',
      '负责工业发展工作，服务小微企业发展',
      '负责服务业发展工作，管理经营场所',
      '负责耕地保护工作，办理土地经营权证',
      '负责一事一议工作，规范村级公益事业建设',
      '负责生态环保工作，治理黑臭水体、禁烧秸秆等',
      '负责乡村振兴工作，推进防返贫监测、人居环境整治等',
      '负责合同清理和农业托管工作'
    ],
    '社会事务办': [
      '负责综治工作，做好矛盾调解、禁毒铲毒、网格管理等工作',
      '负责应急工作，抓好安全生产、防汛抗旱、危房改造等工作',
      '负责文旅工作，发展旅游资源、传承红色文化、促进卫生健康',
      '负责民政工作，做好冬春救助、低保、五保、残疾救助等工作'
    ],
    '行政执法办': [
      '负责行政执法工作，规范执法程序，制作执法文书',
      '负责法制审核工作，审核行政决定和规范性文件',
      '负责执法监督工作，受理执法投诉和举报',
      '负责法治宣传工作，提高群众法律意识'
    ],
    '便民服务中心': [
      '负责低保工作，审核低保申请，发放低保金',
      '负责特困供养工作，做好特困人员救助供养',
      '负责临时救助工作，为遭遇突发困难的家庭提供帮助',
      '负责高龄老人工作，落实高龄补贴政策',
      '负责残疾人工作，办理残疾证，落实补贴政策',
      '负责护理补贴工作，为符合条件的对象发放补贴',
      '负责行政审批工作，优化审批流程，提高办事效率',
      '负责计生服务工作，提供计划生育咨询和服务'
    ],
    '党群服务中心': [
      '负责党员教育管理工作，组织党员学习培训',
      '负责党群志愿服务工作，开展志愿服务活动',
      '负责党建阵地建设，打造党员活动场所',
      '负责党建文化建设，营造良好党建氛围'
    ],
    '退役军人事务站': [
      '负责退役军人服务工作，提供政策咨询和帮扶',
      '负责退役军人优抚工作，落实优抚政策',
      '负责退役军人就业创业工作，提供就业指导和培训',
      '负责烈士褒扬和纪念工作，维护烈士纪念设施'
    ]
  }
  return responsibilities[departmentName] || []
}

// 获取部门人员
const getDepartmentStaff = (departmentName) => {
  const staffs = {
    '党建办': [
      { name: '张明', position: '主任' },
      { name: '李华', position: '副主任' },
      { name: '王芳', position: '组织干事' },
      { name: '赵强', position: '宣传干事' },
      { name: '刘洋', position: '纪检干事' }
    ],
    '党政办': [
      { name: '陈刚', position: '主任' },
      { name: '杨丽', position: '副主任' },
      { name: '周健', position: '文书' },
      { name: '郑伟', position: '档案管理员' },
      { name: '孙萍', position: '财务' }
    ],
    '经济发展办': [
      { name: '吴强', position: '主任' },
      { name: '林海', position: '副主任' },
      { name: '张燕', position: '农业技术员' },
      { name: '王勇', position: '乡村振兴专干' },
      { name: '李明', position: '土地管理员' }
    ],
    '社会事务办': [
      { name: '黄伟', position: '主任' },
      { name: '赵丽', position: '副主任' },
      { name: '钱军', position: '综治专干' },
      { name: '孙芳', position: '民政专干' },
      { name: '周强', position: '文旅专干' }
    ],
    '行政执法办': [
      { name: '吴刚', position: '主任' },
      { name: '郑红', position: '副主任' },
      { name: '张勇', position: '执法员' },
      { name: '王丽', position: '执法员' }
    ],
    '便民服务中心': [
      { name: '刘强', position: '主任' },
      { name: '张丽', position: '副主任' },
      { name: '王芳', position: '低保专干' },
      { name: '李明', position: '残疾人专干' },
      { name: '赵华', position: '计生专干' }
    ],
    '党群服务中心': [
      { name: '陈明', position: '主任' },
      { name: '李红', position: '副主任' },
      { name: '王刚', position: '党建专干' },
      { name: '张丽', position: '志愿服务专干' }
    ],
    '退役军人事务站': [
      { name: '赵军', position: '站长' },
      { name: '王伟', position: '副站长' },
      { name: '李强', position: '退役军人服务专干' }
    ]
  }
  return staffs[departmentName] || []
}

// 获取部门位置
const getDepartmentLocation = (departmentName) => {
  const locations = {
    '党建办': '2楼201室',
    '党政办': '1楼101室',
    '经济发展办': '2楼202室',
    '社会事务办': '2楼203室',
    '行政执法办': '1楼102室',
    '便民服务中心': '1楼大厅',
    '党群服务中心': '3楼301室',
    '退役军人事务站': '1楼103室'
  }
  return locations[departmentName] || ''
}

// 获取部门电话
const getDepartmentPhone = (departmentName) => {
  const phones = {
    '党建办': '0123-12345678',
    '党政办': '0123-12345679',
    '经济发展办': '0123-12345680',
    '社会事务办': '0123-12345681',
    '行政执法办': '0123-12345682',
    '便民服务中心': '0123-12345683',
    '党群服务中心': '0123-12345684',
    '退役军人事务站': '0123-12345685'
  }
  return phones[departmentName] || ''
}

// 获取部门下的部分
const getDepartmentSections = (departmentName) => {
  switch (departmentName) {
    case '党建办':
      return [
        { 
          name: '组织工作',
          items: ['党员发展', '党费收缴', '软弱涣散整顿', '后备力量', '责任制考核', '党员培训', '党建汇报']
        },
        { 
          name: '纪检工作',
          items: ['日常监督检查', '案件办理', '党风廉政教育', '配合上级工作']
        },
        { 
          name: '宣传工作',
          items: ['理论中心组', '意识形态', '土地管理', '环境卫生', '移风易俗', '综合治理']
        },
        { 
          name: '社会工作',
          items: ['两新组织简介', '走访摸排台账', '工作制度', '年度工作计划', '小马拉大车', '村务公开']
        },
        { 
          name: '统战工作',
          items: ['党外人士', '民营企业家', '宗教事务']
        },
        { 
          name: '群团工作',
          items: ['工会工作', '团委工作', '妇联工作']
        },
        { 
          name: '编制工作',
          items: ['机构编制', '权责清单']
        }
      ]
    case '党政办':
      return [
        { 
          name: '人民武装',
          items: ['征兵工作', '武装走访']
        },
        { 
          name: '人大政协',
          items: ['人大工作', '政协工作']
        },
        { 
          name: '综合保障',
          items: ['文书资料', '公车使用', '会务管理', '盖章登记', '值班值守', '办公用品', '来电记录', '请假审批']
        },
        { 
          name: '档案管理',
          items: ['档案管理制度', '档案管理目录', '查阅档案相关资料']
        },
        { 
          name: '内部财务',
          items: ['预算编制与批复', '资产管理', '结账与报表', '年终清理结算', '年度财务报告', '财务审计与监督']
        },
        { 
          name: '后勤保障',
          items: ['管理制度', '资产管理明细']
        }
      ]
    case '经济发展办':
      return [
        { 
          name: '农业（一产）',
          items: ['种植业', '畜牧业', '林业果木', '水利渠系']
        },
        { 
          name: '工业（二产）',
          items: ['小微企业服务']
        },
        { 
          name: '服务业（三产）',
          items: ['经营场所台账']
        },
        { 
          name: '耕地保护',
          items: ['土地经营权证办理、变更等', '下曲镇各村卫片及耕地流出图斑信息']
        },
        { 
          name: '一事一议',
          items: ['村级一事一议资料', '一事一议档案资料目录', '建设单位资料']
        },
        { 
          name: '生态环保',
          items: ['黑臭水体', '秸秆禁烧', '散乱污排查', '农业面源污染']
        },
        { 
          name: '乡村振兴',
          items: ['防返贫监测排查', '驻村帮扶力量', '特殊人员管理', '帮扶政策落实', '问题整改', '乡村振兴项目', '家庭农场项目', '人居环境整治']
        },
        { 
          name: '合同清理',
          items: ['合同清理工作要求及流程', '合同清理资料']
        },
        { 
          name: '农业托管',
          items: ['农业托管文件、农业生产托管报名表', '农户托管服务合同', '农业生产托管申请', '农机合作服务协议', '作业清单']
        }
      ]
    case '社会事务办':
      return [
        { 
          name: '综治工作',
          items: ['矛调信访', '禁毒铲毒', '重点、特殊人群', '国家安全', '网格管理']
        },
        { 
          name: '应急工作',
          items: ['安全生产', '防汛抗旱', '危房改造']
        },
        { 
          name: '文旅工作',
          items: ['旅游资料', '红色文化', '卫生健康']
        },
        { 
          name: '民政工作',
          items: ['冬春救助', '低保', '五保', '残疾救助', '鳏寡孤独']
        }
      ]
    case '行政执法办':
      return [
        { 
          name: '行政执法',
          items: ['行政执法工作要求及程序', '执法文书文本资料']
        },
        { 
          name: '法制审核',
          items: []
        }
      ]
    case '便民服务中心':
      return [
        { 
          name: '低保',
          items: ['工作要求及程序', '低保名册、表格等资料']
        },
        { 
          name: '特困供养',
          items: ['工作要求及程序', '名册、表格等资料']
        },
        { 
          name: '临时救助',
          items: ['工作要求及程序']
        },
        { 
          name: '高龄老人',
          items: ['工作要求及程序']
        },
        { 
          name: '残疾人',
          items: ['残疾证办理流程', '残疾证办理表格等资料']
        },
        { 
          name: '护理补贴',
          items: ['工作要求及程序', '护理、生活补贴明细、表格等资料']
        },
        { 
          name: '行政审批',
          items: []
        },
        { 
          name: '计生服务',
          items: ['工作要求及程序', '表格等资料']
        }
      ]
    case '党群服务中心':
      return [
        { 
          name: '党员教育管理',
          items: ['工作要求及程序', '资料']
        },
        { 
          name: '党群志愿者',
          items: ['工作要求及程序', '资料']
        }
      ]
    case '退役军人事务站':
      return [
        { 
          name: '工作内容及程序',
          items: []
        },
        { 
          name: '文书资料',
          items: ['档案查阅介绍信', '生活补助审批表']
        }
      ]
    default:
      return []
  }
}

// 获取子部分项目
const getSubSectionItems = (departmentName, subSectionName) => {
  const sections = getDepartmentSections(departmentName)
  const section = sections.find(s => s.name === subSectionName)
  return section ? section.items : []
}
</script>

<style scoped>
/* 基础样式 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

.navigation-container {
  display: flex;
  flex-direction: column;
  width: 100%;
  height: 100vh;
  font-family: 'PingFang SC', 'Microsoft YaHei', sans-serif;
  color: #333;
  background-color: #f5f7fa;
}

/* 顶部标题栏 */
.nav-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
  height: 60px;
  background-color: #1565C0;
  color: white;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  z-index: 10;
}

.logo-container {
  display: flex;
  align-items: center;
  cursor: pointer;
}

.logo-placeholder {
  width: 40px;
  height: 40px;
  margin-right: 10px;
  background-color: rgba(255, 255, 255, 0.2);
  border-radius: 4px;
}

.platform-title {
  font-size: 20px;
  font-weight: bold;
}

.header-controls {
  display: flex;
  align-items: center;
}

.search-box {
  position: relative;
  margin-right: 20px;
}

.search-input {
  padding: 8px 12px 8px 35px;
  border-radius: 20px;
  border: none;
  background-color: rgba(255, 255, 255, 0.2);
  color: white;
  width: 200px;
  font-size: 14px;
  transition: all 0.3s;
}

.search-input::placeholder {
  color: rgba(255, 255, 255, 0.7);
}

.search-input:focus {
  outline: none;
  background-color: rgba(255, 255, 255, 0.3);
  width: 250px;
}

.search-icon-placeholder {
  position: absolute;
  left: 10px;
  top: 50%;
  transform: translateY(-50%);
  width: 18px;
  height: 18px;
  background-color: rgba(255, 255, 255, 0.7);
  border-radius: 50%;
}

.user-controls {
  display: flex;
  align-items: center;
}

.notification-icon-placeholder {
  width: 20px;
  height: 20px;
  margin-right: 20px;
  background-color: rgba(255, 255, 255, 0.7);
  border-radius: 50%;
  cursor: pointer;
}

.user-avatar {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  background-color: rgba(255, 255, 255, 0.2);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 10px;
}

.user-icon-placeholder {
  width: 18px;
  height: 18px;
  background-color: rgba(255, 255, 255, 0.7);
  border-radius: 50%;
}

.username {
  font-size: 14px;
  margin-right: 5px;
}

.dropdown-icon-placeholder {
  width: 16px;
  height: 16px;
  background-color: rgba(255, 255, 255, 0.7);
  border-radius: 2px;
  cursor: pointer;
}

/* 主导航区域 */
.nav-main {
  display: flex;
  flex: 1;
  overflow: hidden;
}

/* 侧边导航栏 */
.sidebar {
  width: 240px;
  background-color: #0D47A1;
  color: #E3F2FD;
  transition: width 0.3s;
  position: relative;
  overflow-y: auto;
  overflow-x: hidden;
}

.sidebar-collapsed {
  width: 60px;
}

.sidebar-toggle {
  position: absolute;
  top: 10px;
  right: 10px;
  width: 24px;
  height: 24px;
  border-radius: 50%;
  background-color: rgba(255, 255, 255, 0.1);
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  z-index: 2;
}

.toggle-icon-placeholder {
  width: 16px;
  height: 16px;
  background-color: rgba(255, 255, 255, 0.7);
  border-radius: 2px;
}

.nav-section {
  margin-top: 20px;
}

.nav-item {
  display: flex;
  align-items: center;
  padding: 12px 20px;
  cursor: pointer;
  transition: all 0.2s;
  position: relative;
}

.nav-item:hover {
  background-color: rgba(255, 255, 255, 0.05);
  color: white;
}

.nav-item.active {
  background-color: rgba(33, 150, 243, 0.3);
  color: white;
  border-left: 3px solid #2196F3;
}

.nav-icon-placeholder {
  width: 20px;
  height: 20px;
  margin-right: 15px;
  background-color: rgba(255, 255, 255, 0.7);
  border-radius: 4px;
}

.nav-text {
  flex: 1;
  font-size: 14px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.arrow-icon-placeholder {
  width: 16px;
  height: 16px;
  background-color: rgba(255, 255, 255, 0.7);
  border-radius: 2px;
}

.sub-menu {
  background-color: rgba(0, 0, 0, 0.2);
  overflow: hidden;
}

.sub-item {
  display: flex;
  align-items: center;
  padding: 10px 20px 10px 55px;
  cursor: pointer;
  transition: all 0.2s;
  font-size: 13px;
}

.sub-item:hover {
  background-color: rgba(255, 255, 255, 0.05);
  color: white;
}

.sub-item.active {
  background-color: rgba(33, 150, 243, 0.2);
  color: white;
}

.sub-icon-placeholder {
  width: 16px;
  height: 16px;
  margin-right: 10px;
  background-color: rgba(255, 255, 255, 0.7);
  border-radius: 4px;
}

.sub-text {
  flex: 1;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.right-arrow-placeholder,
.down-arrow-placeholder {
  width: 14px;
  height: 14px;
  background-color: rgba(255, 255, 255, 0.7);
  border-radius: 2px;
}

/* 内容区域 */
.content-area {
  flex: 1;
  padding: 20px;
  overflow-y: auto;
}

/* 面包屑导航 */
.breadcrumb {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
  padding: 10px;
  background-color: white;
  border-radius: 4px;
  box-shadow: 0 1px 2px rgba(0, 0, 0, 0.05);
}

.home-icon-placeholder {
  width: 16px;
  height: 16px;
  background-color: #1565C0;
  border-radius: 4px;
  cursor: pointer;
}

.breadcrumb-separator {
  margin: 0 8px;
  color: #ccc;
}

.breadcrumb-item {
  font-size: 14px;
  color: #666;
}

.breadcrumb-item:last-child {
  color: #1565C0;
  font-weight: 500;
}

/* 首页内容 */
.homepage-content {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.welcome-section {
  background-color: white;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.welcome-header {
  padding: 20px;
  background-color: #1565C0;
  color: white;
}

.welcome-title {
  font-size: 24px;
  font-weight: 500;
  margin-bottom: 5px;
}

.welcome-subtitle {
  font-size: 14px;
  opacity: 0.8;
}

.welcome-banner {
  height: 200px;
  overflow: hidden;
}

.banner-placeholder {
  width: 100%;
  height: 100%;
  background-color: #E3F2FD;
  background-image: linear-gradient(45deg, #1565C0 25%, transparent 25%, transparent 50%, #1565C0 50%, #1565C0 75%, transparent 75%, transparent);
  background-size: 20px 20px;
  opacity: 0.2;
}

.quick-access-section {
  background-color: white;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
}

.section-title {
  font-size: 18px;
  font-weight: 500;
  color: #1565C0;
  margin-bottom: 15px;
  padding-bottom: 10px;
  border-bottom: 1px solid #eee;
}

.quick-access-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(150px, 1fr));
  gap: 15px;
}

.quick-access-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 15px;
  background-color: #f5f7fa;
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.2s;
}

.quick-access-item:hover {
  background-color: #E3F2FD;
  transform: translateY(-3px);
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.1);
}

.quick-icon-placeholder {
  width: 40px;
  height: 40px;
  background-color: #1565C0;
  border-radius: 50%;
  margin-bottom: 10px;
}

.quick-text {
  font-size: 14px;
  text-align: center;
}

.homepage-two-column {
  display: grid;
  grid-template-columns: 2fr 1fr;
  gap: 20px;
}

.news-section, .stats-section {
  background-color: white;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
}

.news-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.news-item {
  display: flex;
  align-items: center;
  padding: 10px;
  border-bottom: 1px solid #eee;
  cursor: pointer;
  transition: all 0.2s;
}

.news-item:hover {
  background-color: #f5f7fa;
}

.news-dot {
  width: 8px;
  height: 8px;
  background-color: #1565C0;
  border-radius: 50%;
  margin-right: 10px;
}

.news-title {
  flex: 1;
  font-size: 14px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.news-date {
  font-size: 12px;
  color: #999;
  margin-left: 10px;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 15px;
}

.stat-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 15px;
  background-color: #f5f7fa;
  border-radius: 4px;
}

.stat-value {
  font-size: 24px;
  font-weight: 500;
  color: #1565C0;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 12px;
  color: #666;
}

/* 五办一站两中心分级页面 */
.departments-grid {
  background-color: white;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.departments-header {
  padding: 20px;
  background-color: #1565C0;
  color: white;
  text-align: center;
}

.departments-title {
  font-size: 24px;
  font-weight: 500;
  margin-bottom: 5px;
}

.departments-subtitle {
  font-size: 14px;
  opacity: 0.8;
}

.departments-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 20px;
  padding: 20px;
}

.department-card {
  background-color: #f5f7fa;
  border-radius: 4px;
  padding: 20px;
  display: flex;
  flex-direction: column;
  align-items: center;
  cursor: pointer;
  transition: all 0.3s;
}

.department-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
  background-color: #E3F2FD;
}

.dept-icon-placeholder {
  width: 60px;
  height: 60px;
  background-color: #1565C0;
  border-radius: 50%;
  margin-bottom: 15px;
}

.dept-card-title {
  font-size: 18px;
  font-weight: 500;
  color: #1565C0;
  margin-bottom: 10px;
  text-align: center;
}

.dept-card-desc {
  font-size: 14px;
  color: #666;
  text-align: center;
  margin-bottom: 15px;
  line-height: 1.5;
}

.dept-card-action {
  padding: 8px 15px;
  background-color: #1565C0;
  color: white;
  border-radius: 20px;
  font-size: 13px;
  transition: all 0.2s;
}

.department-card:hover .dept-card-action {
  background-color: #0D47A1;
}

/* 部门详细导航 */
.department-nav {
  background-color: white;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.department-header {
  display: flex;
  align-items: center;
  padding: 15px 20px;
  border-bottom: 1px solid #eee;
  background-color: #f9f9f9;
}

.department-icon-placeholder {
  width: 24px;
  height: 24px;
  margin-right: 10px;
  background-color: #1565C0;
  border-radius: 4px;
}

.department-title {
  font-size: 18px;
  font-weight: 500;
  color: #333;
  flex: 1;
}

.dept-intro-btn, .dept-back-btn {
  padding: 6px 12px;
  background-color: #1565C0;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 13px;
  cursor: pointer;
  transition: all 0.2s;
}

.dept-intro-btn:hover, .dept-back-btn:hover {
  background-color: #0D47A1;
}

/* 部门介绍内容 */
.department-intro-content {
  padding: 20px;
}

.dept-sections {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.dept-section {
  margin-bottom: 10px;
}

.dept-section-title {
  font-size: 16px;
  font-weight: 500;
  color: #1565C0;
  margin-bottom: 15px;
  padding-bottom: 10px;
  border-bottom: 1px solid #eee;
}

.dept-description {
  line-height: 1.6;
  color: #333;
}

.dept-responsibilities {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.responsibility-item {
  display: flex;
  align-items: flex-start;
  padding: 10px;
  background-color: #f5f7fa;
  border-radius: 4px;
}

.responsibility-number {
  width: 24px;
  height: 24px;
  background-color: #1565C0;
  color: white;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  margin-right: 10px;
  flex-shrink: 0;
}

.responsibility-text {
  flex: 1;
  line-height: 1.5;
}

.dept-staff {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 15px;
}

.staff-card {
  display: flex;
  align-items: center;
  padding: 15px;
  background-color: #f5f7fa;
  border-radius: 4px;
  transition: all 0.2s;
}

.staff-card:hover {
  background-color: #E3F2FD;
  transform: translateY(-3px);
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.1);
}

.staff-photo-placeholder {
  width: 50px;
  height: 50px;
  background-color: #1565C0;
  border-radius: 50%;
  margin-right: 10px;
}

.staff-info {
  flex: 1;
}

.staff-name {
  font-size: 14px;
  font-weight: 500;
  margin-bottom: 5px;
}

.staff-position {
  font-size: 12px;
  color: #666;
}

.dept-contact {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.contact-item {
  display: flex;
  padding: 10px;
  background-color: #f5f7fa;
  border-radius: 4px;
}

.contact-label {
  width: 100px;
  font-weight: 500;
  color: #1565C0;
}

.contact-value {
  flex: 1;
}

/* 部门功能导航 */
.department-functions {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 20px;
  padding: 20px;
}

.function-card {
  background-color: #f5f7fa;
  border-radius: 4px;
  padding: 20px;
  display: flex;
  flex-direction: column;
  align-items: center;
  cursor: pointer;
  transition: all 0.3s;
}

.function-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
  background-color: #E3F2FD;
}

.function-icon-placeholder {
  width: 50px;
  height: 50px;
  background-color: #1565C0;
  border-radius: 50%;
  margin-bottom: 15px;
}

.function-title {
  font-size: 16px;
  font-weight: 500;
  color: #1565C0;
  margin-bottom: 10px;
  text-align: center;
}

.function-desc {
  font-size: 13px;
  color: #666;
  text-align: center;
  line-height: 1.5;
}

/* 部门内容 */
.department-content {
  display: flex;
  min-height: 600px;
}

.department-menu {
  width: 280px;
  border-right: 1px solid #eee;
  overflow-y: auto;
}

.menu-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 15px;
  border-bottom: 1px solid #eee;
  background-color: #f9f9f9;
}

.menu-title {
  font-size: 16px;
  font-weight: 500;
  color: #1565C0;
}

.menu-back-btn {
  padding: 4px 8px;
  background-color: #1565C0;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 12px;
  cursor: pointer;
  transition: all 0.2s;
}

.menu-back-btn:hover {
  background-color: #0D47A1;
}

.menu-items {
  padding: 10px 0;
}

.menu-item {
  display: flex;
  align-items: center;
  padding: 10px 15px;
  cursor: pointer;
  transition: all 0.2s;
  font-size: 14px;
}

.menu-item:hover {
  background-color: #f5f5f5;
}

.menu-item.active {
  background-color: #E3F2FD;
  color: #1565C0;
}

.circle-icon-placeholder {
  width: 8px;
  height: 8px;
  margin-right: 10px;
  background-color: #999;
  border-radius: 50%;
}

.menu-item.active .circle-icon-placeholder {
  background-color: #1565C0;
}

.item-text {
  flex: 1;
}

.department-detail {
  flex: 1;
  padding: 20px;
}

.detail-header {
  margin-bottom: 20px;
  padding-bottom: 10px;
  border-bottom: 1px solid #eee;
}

.detail-title {
  font-size: 16px;
  font-weight: 500;
  color: #333;
}

.detail-content {
  min-height: 400px;
}

/* 一般内容区域 */
.general-content {
  background-color: white;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.content-header {
  padding: 15px 20px;
  border-bottom: 1px solid #eee;
  background-color: #f9f9f9;
}

.content-title {
  font-size: 18px;
  font-weight: 500;
  color: #333;
}

.content-body {
  padding: 20px;
  min-height: 500px;
}

/* 占位内容 */
.placeholder-content {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 300px;
  color: #ccc;
}

.file-icon-placeholder {
  width: 48px;
  height: 48px;
  margin-bottom: 15px;
  background-color: #ccc;
  border-radius: 4px;
}

.placeholder-text {
  font-size: 14px;
}

/* 图标占位符通用样式 */
.icon-placeholder {
  display: inline-block;
  background-color: currentColor;
  opacity: 0.7;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .department-content {
    flex-direction: column;
  }

  .department-menu {
    width: 100%;
    border-right: none;
    border-bottom: 1px solid #eee;
  }
  
  .homepage-two-column {
    grid-template-columns: 1fr;
  }
  
  .dept-staff {
    grid-template-columns: repeat(auto-fill, minmax(150px, 1fr));
  }
  
  .departments-list {
    grid-template-columns: repeat(auto-fill, minmax(220px, 1fr));
  }
  
  .department-functions {
    grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  }
}

@media (max-width: 768px) {
  .nav-header {
    padding: 0 10px;
  }

  .platform-title {
    font-size: 16px;
  }

  .search-box {
    display: none;
  }

  .sidebar {
    width: 200px;
  }

  .content-area {
    padding: 10px;
  }
  
  .welcome-title {
    font-size: 20px;
  }
  
  .quick-access-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .stats-grid {
    grid-template-columns: 1fr;
  }
  
  .departments-list {
    grid-template-columns: 1fr;
  }
  
  .department-functions {
    grid-template-columns: 1fr;
  }
}
</style>