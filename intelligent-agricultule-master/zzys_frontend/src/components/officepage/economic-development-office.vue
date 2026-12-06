<template>
  <div class="government-portal">
    <!-- 头部区域 -->
    <header class="header">
      <div class="container header-container">
        <div class="logo-area">
          <img src="/image/government-emblem.png" alt="政府徽标" class="emblem" />
          <h1 class="site-title">下曲镇人民政府</h1>
        </div>
        <div class="top-nav">
          <ul class="external-links">
            <li><a href="#">中国政府网</a></li>
            <li><a href="#">省政府网</a></li>
            <li><a href="#">市政府网</a></li>
            <li><a href="#">登录</a></li>
          </ul>
        </div>
      </div>
    </header>

    <!-- 主导航栏 -->
    <nav class="main-nav">
      <div class="container">
        <ul class="nav-links">
          <li><a href="#">首页</a></li>
          <li><a href="#">政务公开</a></li>
          <li><a href="#">镇村情况</a></li>
          <li><a href="#">工农服务</a></li>
          <li><a href="#" class="active">综合管理</a></li>
          <li><a href="#">乡村振兴</a></li>
        </ul>
      </div>
    </nav>

    <!-- 面包屑导航 -->
    <div class="breadcrumb-container">
      <div class="container">
        <div class="breadcrumb">
          <span>首页</span>
          <span class="separator">></span>
          <span>综合管理</span>
          <span class="separator">></span>
          <span>经济发展办公室</span>
        </div>
        <div class="page-actions">
          <button class="action-btn help-btn">
            <i class="icon-help"></i>
            帮助
          </button>
          <button class="action-btn settings-btn">
            <i class="icon-settings"></i>
            设置
          </button>
        </div>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <div class="office-dashboard">
          <!-- 经济数据概览 -->
          <div class="data-overview">
            <h2 class="section-title">经济数据概览</h2>
            <div class="stats-grid">
              <div class="stat-card" v-for="stat in economicStats" :key="stat.id">
                <div class="stat-icon" :class="stat.iconClass">
                  <i :class="stat.icon"></i>
                </div>
                <div class="stat-content">
                  <div class="stat-value">{{ stat.value }}</div>
                  <div class="stat-label">{{ stat.label }}</div>
                  <div class="stat-trend" :class="stat.trend > 0 ? 'trend-up' : 'trend-down'">
                    <i :class="stat.trend > 0 ? 'icon-trend-up' : 'icon-trend-down'"></i>
                    {{ Math.abs(stat.trend) }}%
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- 项目管理 -->
          <div class="project-section">
            <div class="section-header">
              <h2 class="section-title">重点项目管理</h2>
              <div class="section-actions">
                <button class="btn-primary" @click="showNewProjectModal">
                  <i class="icon-plus"></i> 新增项目
                </button>
              </div>
            </div>
            <div class="project-tabs">
              <div class="tab-header">
                <div 
                  v-for="tab in projectTabs" 
                  :key="tab.id" 
                  class="tab" 
                  :class="{ active: currentProjectTab === tab.id }"
                  @click="currentProjectTab = tab.id"
                >
                  {{ tab.name }}
                </div>
              </div>
              <div class="tab-content">
                <div class="project-list">
                  <div class="project-item" v-for="project in filteredProjects" :key="project.id">
                    <div class="project-status" :class="'status-' + project.status"></div>
                    <div class="project-info">
                      <div class="project-name">{{ project.name }}</div>
                      <div class="project-meta">
                        <span class="project-type">{{ project.type }}</span>
                        <span class="project-investment">投资: {{ project.investment }}万元</span>
                      </div>
                      <div class="project-progress">
                        <div class="progress-bar">
                          <div class="progress-fill" :style="{ width: project.progress + '%' }"></div>
                        </div>
                        <div class="progress-text">{{ project.progress }}%</div>
                      </div>
                    </div>
                    <div class="project-actions">
                      <button class="btn-icon" @click="viewProjectDetails(project.id)">
                        <i class="icon-eye"></i>
                      </button>
                      <button class="btn-icon" @click="editProject(project.id)">
                        <i class="icon-edit"></i>
                      </button>
                    </div>
                  </div>
                  <div v-if="filteredProjects.length === 0" class="empty-state">
                    <p>暂无项目</p>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- 企业服务 -->
          <div class="enterprise-section">
            <div class="section-header">
              <h2 class="section-title">企业服务</h2>
              <div class="section-actions">
                <button class="btn-primary" @click="showNewEnterpriseModal">
                  <i class="icon-plus"></i> 新增企业
                </button>
              </div>
            </div>
            <div class="enterprise-search">
              <div class="search-input">
                <input 
                  type="text" 
                  v-model="enterpriseSearch" 
                  placeholder="搜索企业名称、行业或联系人" 
                  class="form-control"
                  @input="searchEnterprises"
                />
                <i class="icon-search"></i>
              </div>
              <div class="filter-dropdown">
                <select v-model="enterpriseFilter" class="form-control" @change="filterEnterprises">
                  <option value="">全部行业</option>
                  <option value="制造业">制造业</option>
                  <option value="农业">农业</option>
                  <option value="服务业">服务业</option>
                  <option value="建筑业">建筑业</option>
                </select>
              </div>
            </div>
            <div class="enterprise-list">
              <div class="enterprise-item" v-for="enterprise in filteredEnterprises" :key="enterprise.id">
                <div class="enterprise-logo" :style="{ backgroundColor: getRandomColor(enterprise.id) }">
                  {{ enterprise.name.substring(0, 2) }}
                </div>
                <div class="enterprise-info">
                  <div class="enterprise-name">{{ enterprise.name }}</div>
                  <div class="enterprise-meta">
                    <span class="enterprise-industry">{{ enterprise.industry }}</span>
                    <span class="enterprise-size">{{ enterprise.size }}</span>
                  </div>
                  <div class="enterprise-contact">
                    <span class="contact-person">联系人: {{ enterprise.contact }}</span>
                    <span class="contact-phone">电话: {{ enterprise.phone }}</span>
                  </div>
                </div>
                <div class="enterprise-actions">
                  <button class="btn-icon" @click="viewEnterpriseDetails(enterprise.id)">
                    <i class="icon-eye"></i>
                  </button>
                  <button class="btn-icon" @click="editEnterprise(enterprise.id)">
                    <i class="icon-edit"></i>
                  </button>
                </div>
              </div>
              <div v-if="filteredEnterprises.length === 0" class="empty-state">
                <p>暂无企业数据</p>
              </div>
            </div>
          </div>

          <!-- 经济数据分析 -->
          <div class="data-analysis">
            <div class="section-header">
              <h2 class="section-title">经济数据分析</h2>
              <div class="section-actions">
                <div class="time-filter">
                  <button 
                    v-for="period in timePeriods" 
                    :key="period.value" 
                    class="btn-filter" 
                    :class="{ active: currentTimePeriod === period.value }"
                    @click="currentTimePeriod = period.value"
                  >
                    {{ period.label }}
                  </button>
                </div>
              </div>
            </div>
            <div class="chart-container">
              <div class="chart-tabs">
                <div 
                  v-for="tab in chartTabs" 
                  :key="tab.id" 
                  class="tab" 
                  :class="{ active: currentChartTab === tab.id }"
                  @click="currentChartTab = tab.id"
                >
                  {{ tab.name }}
                </div>
              </div>
              <div class="chart-area">
                <div class="chart-placeholder">
                  <div class="chart-title">{{ getCurrentChartTitle() }}</div>
                  <div class="chart-image">
                    <!-- 实际项目中这里应该是真实的图表组件 -->
                    <div class="chart-mock" :class="'chart-' + currentChartTab">
                      <div class="chart-bars">
                        <div class="chart-bar" v-for="(value, index) in getChartData()" :key="index" :style="{ height: value + '%' }"></div>
                      </div>
                      <div class="chart-labels">
                        <div class="chart-label" v-for="(label, index) in getChartLabels()" :key="index">{{ label }}</div>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </main>

    <!-- 新增项目模态框 -->
    <div class="modal-overlay" v-if="showNewProjectDialog" @click="closeNewProjectModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3>新增项目</h3>
          <button class="close-btn" @click="closeNewProjectModal">×</button>
        </div>
        <div class="modal-body">
          <div class="form-group">
            <label>项目名称</label>
            <input type="text" v-model="newProject.name" class="form-control" placeholder="请输入项目名称">
          </div>
          <div class="form-group">
            <label>项目类型</label>
            <select v-model="newProject.type" class="form-control">
              <option value="">请选择项目类型</option>
              <option value="基础设施">基础设施</option>
              <option value="产业发展">产业发展</option>
              <option value="民生工程">民生工程</option>
              <option value="环境保护">环境保护</option>
            </select>
          </div>
          <div class="form-group">
            <label>投资金额（万元）</label>
            <input type="number" v-model="newProject.investment" class="form-control" placeholder="请输入投资金额">
          </div>
          <div class="form-group">
            <label>项目进度（%）</label>
            <input type="number" v-model="newProject.progress" class="form-control" min="0" max="100" placeholder="请输入项目进度">
          </div>
          <div class="form-group">
            <label>项目状态</label>
            <select v-model="newProject.status" class="form-control">
              <option value="planning">规划中</option>
              <option value="ongoing">进行中</option>
              <option value="completed">已完成</option>
              <option value="paused">已暂停</option>
            </select>
          </div>
          <div class="form-group">
            <label>项目描述</label>
            <textarea v-model="newProject.description" class="form-control" placeholder="请输入项目描述"></textarea>
          </div>
        </div>
        <div class="modal-footer">
          <button class="cancel-btn" @click="closeNewProjectModal">取消</button>
          <button class="confirm-btn" @click="createProject" :disabled="!canCreateProject">创建</button>
        </div>
      </div>
    </div>

    <!-- 新增企业模态框 -->
    <div class="modal-overlay" v-if="showNewEnterpriseDialog" @click="closeNewEnterpriseModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3>新增企业</h3>
          <button class="close-btn" @click="closeNewEnterpriseModal">×</button>
        </div>
        <div class="modal-body">
          <div class="form-group">
            <label>企业名称</label>
            <input type="text" v-model="newEnterprise.name" class="form-control" placeholder="请输入企业名称">
          </div>
          <div class="form-group">
            <label>行业类型</label>
            <select v-model="newEnterprise.industry" class="form-control">
              <option value="">请选择行业类型</option>
              <option value="制造业">制造业</option>
              <option value="农业">农业</option>
              <option value="服务业">服务业</option>
              <option value="建筑业">建筑业</option>
            </select>
          </div>
          <div class="form-group">
            <label>企业规模</label>
            <select v-model="newEnterprise.size" class="form-control">
              <option value="">请选择企业规模</option>
              <option value="大型企业">大型企业</option>
              <option value="中型企业">中型企业</option>
              <option value="小型企业">小型企业</option>
              <option value="微型企业">微型企业</option>
            </select>
          </div>
          <div class="form-group">
            <label>联系人</label>
            <input type="text" v-model="newEnterprise.contact" class="form-control" placeholder="请输入联系人姓名">
          </div>
          <div class="form-group">
            <label>联系电话</label>
            <input type="text" v-model="newEnterprise.phone" class="form-control" placeholder="请输入联系电话">
          </div>
          <div class="form-group">
            <label>企业地址</label>
            <input type="text" v-model="newEnterprise.address" class="form-control" placeholder="请输入企业地址">
          </div>
        </div>
        <div class="modal-footer">
          <button class="cancel-btn" @click="closeNewEnterpriseModal">取消</button>
          <button class="confirm-btn" @click="createEnterprise" :disabled="!canCreateEnterprise">创建</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';

// 经济数据统计
const economicStats = ref([
  { id: 1, label: '财政收入', value: '3,245万元', trend: 5.2, icon: 'icon-finance', iconClass: 'bg-blue' },
  { id: 2, label: '工业产值', value: '2.8亿元', trend: 7.5, icon: 'icon-industry', iconClass: 'bg-green' },
  { id: 3, label: '农业产值', value: '1.5亿元', trend: 3.8, icon: 'icon-agriculture', iconClass: 'bg-orange' },
  { id: 4, label: '固定资产投资', value: '4.2亿元', trend: -2.1, icon: 'icon-investment', iconClass: 'bg-purple' }
]);

// 项目管理
const projectTabs = ref([
  { id: 'all', name: '全部' },
  { id: 'planning', name: '规划中' },
  { id: 'ongoing', name: '进行中' },
  { id: 'completed', name: '已完成' },
  { id: 'paused', name: '已暂停' }
]);

const currentProjectTab = ref('all');

const projects = ref([
  { 
    id: 1, 
    name: '下曲镇工业园区基础设施提升工程', 
    type: '基础设施', 
    investment: 5000, 
    progress: 65, 
    status: 'ongoing',
    description: '提升工业园区道路、供水、供电等基础设施，改善投资环境。'
  },
  { 
    id: 2, 
    name: '农产品加工产业园建设项目', 
    type: '产业发展', 
    investment: 8000, 
    progress: 30, 
    status: 'ongoing',
    description: '建设现代化农产品加工产业园，促进农业产业化发展。'
  },
  { 
    id: 3, 
    name: '下曲镇污水处理厂扩建工程', 
    type: '环境保护', 
    investment: 3500, 
    progress: 100, 
    status: 'completed',
    description: '扩建污水处理厂，提高污水处理能力，改善环境质量。'
  },
  { 
    id: 4, 
    name: '乡村旅游示范点建设项目', 
    type: '产业发展', 
    investment: 2000, 
    progress: 0, 
    status: 'planning',
    description: '打造乡村旅游示范点，发展乡村旅游产业，增加农民收入。'
  },
  { 
    id: 5, 
    name: '下曲镇中心卫生院改扩建工程', 
    type: '民生工程', 
    investment: 1500, 
    progress: 45, 
    status: 'paused',
    description: '改扩建中心卫生院，提升医疗服务能力，改善群众就医条件。'
  }
]);

// 企业服务
const enterprises = ref([
  { 
    id: 1, 
    name: '下曲农产品加工有限公司', 
    industry: '制造业', 
    size: '中型企业',
    contact: '张明',
    phone: '13812345678',
    address: '下曲镇工业园区A区12号'
  },
  { 
    id: 2, 
    name: '绿源农业科技有限公司', 
    industry: '农业', 
    size: '小型企业',
    contact: '李华',
    phone: '13987654321',
    address: '下曲镇南胡村工业区3号'
  },
  { 
    id: 3, 
    name: '下曲建筑工程有限公司', 
    industry: '建筑业', 
    size: '中型企业',
    contact: '王强',
    phone: '13765432198',
    address: '下曲镇中心街45号'
  },
  { 
    id: 4, 
    name: '康泰医疗器械有限公司', 
    industry: '制造业', 
    size: '小型企业',
    contact: '赵敏',
    phone: '13609876543',
    address: '下曲镇工业园区B区5号'
  },
  { 
    id: 5, 
    name: '下曲镇农村电商服务中心', 
    industry: '服务业', 
    size: '微型企业',
    contact: '刘伟',
    phone: '13512345678',
    address: '下曲镇中心街23号'
  }
]);

// 经济数据分析
const chartTabs = ref([
  { id: 'gdp', name: 'GDP增长' },
  { id: 'industry', name: '产业结构' },
  { id: 'investment', name: '投资分布' },
  { id: 'tax', name: '税收分析' }
]);

const currentChartTab = ref('gdp');

const timePeriods = ref([
  { value: 'month', label: '月度' },
  { value: 'quarter', label: '季度' },
  { value: 'year', label: '年度' }
]);

const currentTimePeriod = ref('quarter');

// 模态框状态
const showNewProjectDialog = ref(false);
const showNewEnterpriseDialog = ref(false);

// 企业搜索和筛选
const enterpriseSearch = ref('');
const enterpriseFilter = ref('');

// 新项目
const newProject = ref({
  name: '',
  type: '',
  investment: '',
  progress: 0,
  status: 'planning',
  description: ''
});

// 新企业
const newEnterprise = ref({
  name: '',
  industry: '',
  size: '',
  contact: '',
  phone: '',
  address: ''
});

// 计算属性
const filteredProjects = computed(() => {
  if (currentProjectTab.value === 'all') {
    return projects.value;
  }
  return projects.value.filter(project => project.status === currentProjectTab.value);
});

const filteredEnterprises = computed(() => {
  let result = enterprises.value;
  
  // 应用行业筛选
  if (enterpriseFilter.value) {
    result = result.filter(enterprise => enterprise.industry === enterpriseFilter.value);
  }
  
  // 应用搜索
  if (enterpriseSearch.value) {
    const searchTerm = enterpriseSearch.value.toLowerCase();
    result = result.filter(enterprise => 
      enterprise.name.toLowerCase().includes(searchTerm) ||
      enterprise.industry.toLowerCase().includes(searchTerm) ||
      enterprise.contact.toLowerCase().includes(searchTerm)
    );
  }
  
  return result;
});

const canCreateProject = computed(() => {
  return newProject.value.name && 
         newProject.value.type && 
         newProject.value.investment && 
         newProject.value.status;
});

const canCreateEnterprise = computed(() => {
  return newEnterprise.value.name && 
         newEnterprise.value.industry && 
         newEnterprise.value.size && 
         newEnterprise.value.contact && 
         newEnterprise.value.phone;
});

// 方法
const viewProjectDetails = (projectId) => {
  console.log('查看项目详情:', projectId);
  // 实际项目中应该导航到项目详情页或打开详情模态框
};

const editProject = (projectId) => {
  console.log('编辑项目:', projectId);
  // 实际项目中应该导航到项目编辑页或打开编辑模态框
};

const viewEnterpriseDetails = (enterpriseId) => {
  console.log('查看企业详情:', enterpriseId);
  // 实际项目中应该导航到企业详情页或打开详情模态框
};

const editEnterprise = (enterpriseId) => {
  console.log('编辑企业:', enterpriseId);
  // 实际项目中应该导航到企业编辑页或打开编辑模态框
};

const searchEnterprises = () => {
  // 实时搜索，不需要额外操作，由计算属性处理
};

const filterEnterprises = () => {
  // 实时筛选，不需要额外操作，由计算属性处理
};

const getRandomColor = (id) => {
  const colors = ['#1890ff', '#52c41a', '#fa8c16', '#722ed1', '#f5222d', '#13c2c2'];
  return colors[id % colors.length];
};

const getCurrentChartTitle = () => {
  const titles = {
    'gdp': 'GDP季度增长趋势',
    'industry': '产业结构占比分析',
    'investment': '投资方向分布',
    'tax': '税收来源分析'
  };
  
  return titles[currentChartTab.value] || '';
};

const getChartData = () => {
  // 模拟图表数据
  const data = {
    'gdp': [30, 45, 60, 75, 65, 80],
    'industry': [40, 25, 20, 15],
    'investment': [35, 25, 20, 15, 5],
    'tax': [45, 30, 15, 10]
  };
  
  return data[currentChartTab.value] || [];
};

const getChartLabels = () => {
  // 模拟图表标签
  const labels = {
    'gdp': ['Q1', 'Q2', 'Q3', 'Q4', 'Q1', 'Q2'],
    'industry': ['第一产业', '第二产业', '第三产业', '其他'],
    'investment': ['基础设施', '产业发展', '民生工程', '环保工程', '其他'],
    'tax': ['增值税', '企业所得税', '个人所得税', '其他']
  };
  
  return labels[currentChartTab.value] || [];
};

const showNewProjectModal = () => {
  showNewProjectDialog.value = true;
  newProject.value = {
    name: '',
    type: '',
    investment: '',
    progress: 0,
    status: 'planning',
    description: ''
  };
};

const closeNewProjectModal = () => {
  showNewProjectDialog.value = false;
};

const createProject = () => {
  console.log('创建项目:', newProject.value);
  // 实际项目中应该调用API创建项目
  
  // 模拟添加项目到列表
  const newProjectObj = {
    id: projects.value.length + 1,
    name: newProject.value.name,
    type: newProject.value.type,
    investment: parseFloat(newProject.value.investment),
    progress: parseFloat(newProject.value.progress),
    status: newProject.value.status,
    description: newProject.value.description
  };
  
  projects.value.push(newProjectObj);
  closeNewProjectModal();
};

const showNewEnterpriseModal = () => {
  showNewEnterpriseDialog.value = true;
  newEnterprise.value = {
    name: '',
    industry: '',
    size: '',
    contact: '',
    phone: '',
    address: ''
  };
};

const closeNewEnterpriseModal = () => {
  showNewEnterpriseDialog.value = false;
};

const createEnterprise = () => {
  console.log('创建企业:', newEnterprise.value);
  // 实际项目中应该调用API创建企业
  
  // 模拟添加企业到列表
  const newEnterpriseObj = {
    id: enterprises.value.length + 1,
    name: newEnterprise.value.name,
    industry: newEnterprise.value.industry,
    size: newEnterprise.value.size,
    contact: newEnterprise.value.contact,
    phone: newEnterprise.value.phone,
    address: newEnterprise.value.address
  };
  
  enterprises.value.push(newEnterpriseObj);
  closeNewEnterpriseModal();
};

// 生命周期钩子
onMounted(() => {
  // 初始化操作
});
</script>

<style scoped>
/* 全局样式 */
.government-portal {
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

/* 头部样式 */
.header {
  background-color: #fff;
  padding: 15px 0;
}

.header-container {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.logo-area {
  display: flex;
  align-items: center;
}

.emblem {
  width: 60px;
  height: 60px;
  margin-right: 15px;
}

.site-title {
  color: #d9251c;
  font-size: 28px;
  font-weight: bold;
  margin: 0;
}

.top-nav {
  display: flex;
  align-items: center;
}

.external-links {
  display: flex;
  list-style: none;
  padding: 0;
  margin: 0;
}

.external-links li {
  margin-left: 15px;
}

.external-links a {
  color: #666;
  text-decoration: none;
  font-size: 14px;
}

.external-links a:hover {
  color: #d9251c;
}

/* 主导航栏样式 */
.main-nav {
  background-color: #0e5bae;
  padding: 0;
}

.nav-links {
  display: flex;
  list-style: none;
  padding: 0;
  margin: 0;
}

.nav-links li {
  flex: 1;
  text-align: center;
}

.nav-links a {
  display: block;
  color: #fff;
  text-decoration: none;
  padding: 15px 0;
  font-size: 18px;
  font-weight: bold;
}

.nav-links a:hover, .nav-links a.active {
  background-color: #0a4a8e;
}

/* 面包屑导航 */
.breadcrumb-container {
  background-color: #fff;
  padding: 10px 0;
  border-bottom: 1px solid #e0e0e0;
}

.breadcrumb-container .container {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.breadcrumb {
  font-size: 14px;
  color: #666;
}

.breadcrumb .separator {
  margin: 0 5px;
}

.page-actions {
  display: flex;
  gap: 10px;
}

.action-btn {
  background: none;
  border: none;
  color: #666;
  cursor: pointer;
  display: flex;
  align-items: center;
  font-size: 14px;
}

.action-btn i {
  margin-right: 5px;
}

/* 图标样式 */
.icon-help::before {
  content: "?";
  display: inline-block;
  width: 16px;
  height: 16px;
  line-height: 16px;
  text-align: center;
  border-radius: 50%;
  background-color: #ccc;
  color: #fff;
  margin-right: 5px;
}

.icon-settings::before {
  content: "⚙";
  margin-right: 5px;
}

.icon-finance::before {
  content: "💰";
}

.icon-industry::before {
  content: "🏭";
}

.icon-agriculture::before {
  content: "🌾";
}

.icon-investment::before {
  content: "📈";
}

.icon-trend-up::before {
  content: "↑";
  color: #52c41a;
}

.icon-trend-down::before {
  content: "↓";
  color: #f5222d;
}

.icon-eye::before {
  content: "👁";
}

.icon-edit::before {
  content: "✏";
}

.icon-plus::before {
  content: "+";
}

.icon-search::before {
  content: "🔍";
}

/* 主要内容区域样式 */
.main-content {
  padding: 20px 0;
}

.office-dashboard {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
}

/* 经济数据概览 */
.data-overview {
  grid-column: 1 / -1;
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
}

.section-title {
  font-size: 18px;
  margin: 0 0 15px 0;
  color: #333;
  font-weight: bold;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 15px;
}

.stat-card {
  display: flex;
  align-items: center;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 4px;
}

.stat-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
  font-size: 24px;
  color: #fff;
}

.bg-blue {
  background-color: #1890ff;
}

.bg-green {
  background-color: #52c41a;
}

.bg-orange {
  background-color: #fa8c16;
}

.bg-purple {
  background-color: #722ed1;
}

.stat-content {
  flex: 1;
}

.stat-value {
  font-size: 20px;
  font-weight: bold;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 14px;
  color: #666;
  margin-bottom: 5px;
}

.stat-trend {
  font-size: 12px;
  display: flex;
  align-items: center;
}

.trend-up {
  color: #52c41a;
}

.trend-down {
  color: #f5222d;
}

/* 项目管理 */
.project-section {
  grid-column: 1 / -1;
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.section-actions {
  display: flex;
  gap: 10px;
}

.btn-primary {
  height: 32px;
  border-radius: 4px;
  padding: 0 15px;
  background-color: #1890ff;
  border: none;
  color: #fff;
  cursor: pointer;
  display: flex;
  align-items: center;
  font-size: 14px;
}

.btn-primary i {
  margin-right: 5px;
}

.project-tabs {
  margin-top: 15px;
}

.tab-header {
  display: flex;
  border-bottom: 1px solid #e8e8e8;
  margin-bottom: 15px;
  overflow-x: auto;
}

.tab {
  padding: 8px 16px;
  cursor: pointer;
  font-size: 14px;
  border-bottom: 2px solid transparent;
  transition: all 0.3s;
  white-space: nowrap;
}

.tab.active {
  color: #1890ff;
  border-bottom-color: #1890ff;
}

.project-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.project-item {
  display: flex;
  align-items: center;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 4px;
}

.project-status {
  width: 4px;
  height: 40px;
  border-radius: 2px;
  margin-right: 15px;
}

.status-planning {
  background-color: #faad14;
}

.status-ongoing {
  background-color: #1890ff;
}

.status-completed {
  background-color: #52c41a;
}

.status-paused {
  background-color: #f5222d;
}

.project-info {
  flex: 1;
}

.project-name {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 5px;
}

.project-meta {
  display: flex;
  gap: 15px;
  font-size: 14px;
  color: #666;
  margin-bottom: 10px;
}

.project-progress {
  display: flex;
  align-items: center;
  gap: 10px;
}

.progress-bar {
  flex: 1;
  height: 6px;
  background-color: #f0f0f0;
  border-radius: 3px;
  overflow: hidden;
}

.progress-fill {
  height: 100%;
  background-color: #1890ff;
}

.progress-text {
  font-size: 12px;
  color: #666;
  width: 40px;
  text-align: right;
}

.project-actions {
  display: flex;
  gap: 5px;
}

.btn-icon {
  width: 28px;
  height: 28px;
  border-radius: 4px;
  background-color: #fff;
  border: 1px solid #d9d9d9;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  font-size: 14px;
  color: #666;
}

.btn-icon:hover {
  color: #1890ff;
  border-color: #1890ff;
}

/* 企业服务 */
.enterprise-section {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
}

.enterprise-search {
  display: flex;
  gap: 10px;
  margin-bottom: 15px;
}

.search-input {
  flex: 1;
  position: relative;
}

.search-input input {
  padding-right: 30px;
}

.search-input i {
  position: absolute;
  right: 10px;
  top: 50%;
  transform: translateY(-50%);
  color: #999;
}

.filter-dropdown {
  width: 150px;
}

.enterprise-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.enterprise-item {
  display: flex;
  align-items: center;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 4px;
}

.enterprise-logo {
  width: 50px;
  height: 50px;
  border-radius: 4px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
  font-size: 18px;
  color: #fff;
  font-weight: bold;
}

.enterprise-info {
  flex: 1;
}

.enterprise-name {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 5px;
}

.enterprise-meta {
  display: flex;
  gap: 15px;
  font-size: 14px;
  color: #666;
  margin-bottom: 5px;
}

.enterprise-contact {
  display: flex;
  gap: 15px;
  font-size: 14px;
  color: #666;
}

.enterprise-actions {
  display: flex;
  gap: 5px;
}

/* 经济数据分析 */
.data-analysis {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
}

.time-filter {
  display: flex;
  gap: 5px;
}

.btn-filter {
  height: 28px;
  border-radius: 4px;
  padding: 0 10px;
  background-color: #f5f5f5;
  border: 1px solid #d9d9d9;
  cursor: pointer;
  font-size: 14px;
  color: #666;
}

.btn-filter.active {
  background-color: #e6f7ff;
  border-color: #1890ff;
  color: #1890ff;
}

.chart-container {
  margin-top: 15px;
}

.chart-tabs {
  display: flex;
  border-bottom: 1px solid #e8e8e8;
  margin-bottom: 15px;
  overflow-x: auto;
}

.chart-area {
  height: 300px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.chart-placeholder {
  width: 100%;
  height: 100%;
}

.chart-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 15px;
  text-align: center;
}

.chart-image {
  width: 100%;
  height: calc(100% - 30px);
  display: flex;
  align-items: center;
  justify-content: center;
}

/* 模拟图表样式 */
.chart-mock {
  width: 100%;
  height: 100%;
  display: flex;
  flex-direction: column;
  justify-content: flex-end;
}

.chart-bars {
  display: flex;
  justify-content: space-around;
  align-items: flex-end;
  height: 80%;
  padding: 0 20px;
}

.chart-bar {
  width: 40px;
  background-color: #1890ff;
  border-radius: 4px 4px 0 0;
  transition: height 0.3s;
}

.chart-labels {
  display: flex;
  justify-content: space-around;
  padding: 10px 20px 0;
}

.chart-label {
  width: 40px;
  text-align: center;
  font-size: 12px;
  color: #666;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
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
}

.modal-container {
  background-color: #fff;
  border-radius: 4px;
  width: 500px;
  max-width: 90%;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 20px;
  border-bottom: 1px solid #eee;
}

.modal-header h3 {
  margin: 0;
  font-size: 18px;
  color: #333;
}

.close-btn {
  background: none;
  border: none;
  font-size: 20px;
  cursor: pointer;
  color: #999;
}

.modal-body {
  padding: 20px;
  max-height: 60vh;
  overflow-y: auto;
}

.form-group {
  margin-bottom: 15px;
}

.form-group label {
  display: block;
  margin-bottom: 5px;
  font-size: 14px;
  color: #666;
}

.form-control {
  width: 100%;
  height: 36px;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 0 10px;
  font-size: 14px;
}

textarea.form-control {
  height: 80px;
  padding: 10px;
  resize: vertical;
}

.modal-footer {
  padding: 15px 20px;
  border-top: 1px solid #eee;
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

.cancel-btn,
.confirm-btn {
  height: 36px;
  border-radius: 4px;
  padding: 0 15px;
  font-size: 14px;
  cursor: pointer;
}

.cancel-btn {
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  color: #666;
}

.confirm-btn {
  background-color: #1890ff;
  border: none;
  color: #fff;
}

.confirm-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.empty-state {
  padding: 20px;
  text-align: center;
  color: #999;
  font-size: 14px;
}

/* 响应式设计 */
@media (max-width: 992px) {
  .office-dashboard {
    grid-template-columns: 1fr;
  }
  
  .stats-grid {
    grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  }
}

@media (max-width: 768px) {
  .header-container {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .top-nav {
    margin-top: 10px;
    width: 100%;
  }
  
  .external-links {
    width: 100%;
    justify-content: space-between;
  }
  
  .nav-links {
    flex-wrap: wrap;
  }
  
  .nav-links li {
    flex: 0 0 50%;
  }
  
  .breadcrumb-container .container {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .page-actions {
    margin-top: 10px;
  }
  
  .stats-grid {
    grid-template-columns: 1fr;
  }
  
  .enterprise-search {
    flex-direction: column;
  }
  
  .filter-dropdown {
    width: 100%;
  }
  
  .project-meta, .enterprise-meta, .enterprise-contact {
    flex-direction: column;
    gap: 5px;
  }
}
</style>