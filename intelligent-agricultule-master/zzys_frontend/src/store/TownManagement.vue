<template>
  <div class="town-management-page">
    <!-- 面包屑导航 -->
    <div class="breadcrumb-container">
      <div class="container">
        <div class="breadcrumb">
          <a href="#" @click.prevent="goToHome">首页</a>
          <span class="separator">></span>
          <span class="current">五办一站两中心</span>
        </div>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <div class="content-wrapper">
          <!-- 标题区域 -->
          <div class="page-header">
            <h1 class="page-title">五办一站两中心</h1>
            <div class="search-box">
              <input 
                type="text" 
                placeholder="搜索部门信息" 
                v-model="searchKeyword"
                @input="emitSearch"
              />
              <button class="search-btn">
                <i class="search-icon"></i>
              </button>
            </div>
          </div>

          <!-- 部门介绍文字 -->
          <div class="department-intro">
            <p>下曲镇设有"五办一站两中心"，包括党政综合办公室、经济发展办公室、社会事务办公室、行政执法办公室、党建办公室、便民服务站、综治中心和应急管理中心，全面负责镇域各项事务管理。</p>
          </div>

          <!-- 部门功能网格 -->
          <div class="management-grid">
            <div v-for="(item, index) in filteredDepartmentItems" :key="index" class="management-item">
              <a href="#" class="management-card" @click.prevent="navigateToFunction(item)">
                <div class="icon-container" :class="item.iconClass">
                  <i class="management-icon"></i>
                </div>
                <h3 class="management-title">{{ item.title }}</h3>
                <p class="management-desc">{{ item.shortDesc }}</p>
              </a>
            </div>
          </div>

          <!-- 无搜索结果提示 -->
          <div v-if="searchKeyword && filteredDepartmentItems.length === 0" class="no-results">
            <p>未找到与"{{ searchKeyword }}"相关的部门信息</p>
          </div>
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
  </div>
</template>

<script setup>
import { ref, computed, defineProps, defineEmits, watch } from 'vue';

const props = defineProps({
  searchKeyword: {
    type: String,
    default: ''
  }
});

const emit = defineEmits(['search', 'navigate']);

const searchKeyword = ref(props.searchKeyword);

// 监听props变化更新本地搜索关键词
watch(() => props.searchKeyword, (newValue) => {
  searchKeyword.value = newValue;
});

// 部门数据
const departmentItems = ref([
  { 
    id: 1, 
    title: '党政综合办公室', 
    iconClass: 'party-gov-icon',
    link: 'party-government-office',
    shortDesc: '负责党务、政务综合协调工作',
    description: '负责党委、政府日常事务，文件处理，会议组织，信息报送，督查督办，接待服务等工作。'
  },
  { 
    id: 2, 
    title: '经济发展办公室', 
    iconClass: 'economic-icon',
    link: 'economic-development-office',
    shortDesc: '负责经济发展和产业规划',
    description: '负责镇域经济发展规划，产业项目引进，农业产业化推进，招商引资，财政管理等工作。'
  },
  { 
    id: 3, 
    title: '社会事务办公室', 
    iconClass: 'social-icon',
    link: 'social-affairs-office',
    shortDesc: '负责社会事务和民生工作',
    description: '负责教育、卫生、文化、体育、民政、社保、扶贫、就业等社会事务和民生工作。'
  },
  { 
    id: 4, 
    title: '行政执法办公室', 
    iconClass: 'law-icon',
    link: 'administrative-law-office',
    shortDesc: '负责行政执法和监督管理',
    description: '负责镇域内行政执法、城乡规划管理、环境保护、安全生产监督等工作。'
  },
  { 
    id: 5, 
    title: '党建办公室', 
    iconClass: 'party-build-icon',
    link: 'party-building-office',
    shortDesc: '负责基层党建和组织工作',
    description: '负责基层党组织建设、党员教育管理、干部队伍建设、意识形态工作等党建工作。'
  },
  { 
    id: 6, 
    title: '便民服务站', 
    iconClass: 'service-icon',
    link: 'service-station',
    shortDesc: '提供一站式便民服务',
    description: '提供行政审批、证明开具、政策咨询、便民服务等一站式服务，实现"一窗受理、集成服务"。'
  },
  { 
    id: 7, 
    title: '综治中心', 
    iconClass: 'governance-icon',
    link: 'comprehensive-governance-center',
    shortDesc: '负责社会治安综合治理',
    description: '负责社会治安综合治理、矛盾纠纷调处、法制宣传教育、信访维稳等工作。'
  },
  { 
    id: 8, 
    title: '应急管理中心', 
    iconClass: 'emergency-icon',
    link: 'emergency-management-center',
    shortDesc: '负责应急管理和防灾减灾',
    description: '负责自然灾害防范、应急预案制定、应急救援协调、灾后重建等应急管理工作。'
  }
]);

// 根据搜索关键词过滤部门项
const filteredDepartmentItems = computed(() => {
  if (!searchKeyword.value) {
    return departmentItems.value;
  }
  
  return departmentItems.value.filter(item => 
    item.title.includes(searchKeyword.value) || 
    item.shortDesc.includes(searchKeyword.value) ||
    item.description.includes(searchKeyword.value)
  );
});

// 导航到具体部门页面
const navigateToFunction = (item) => {
  console.log(`导航到: ${item.title}`, item.link);
  emit('navigate', item.link);
};

// 返回首页
const goToHome = () => {
  emit('navigate', 'home');
};

// 向父组件发送搜索关键词
const emitSearch = () => {
  emit('search', searchKeyword.value);
};
</script>

<style scoped>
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

.container {
  width: 100%;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 15px;
}

.content-wrapper {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
}

/* 页面标题和搜索框 */
.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid #eaeaea;
}

.page-title {
  font-size: 24px;
  color: #333;
  margin: 0;
  position: relative;
  padding-left: 15px;
}

.page-title::before {
  content: "";
  position: absolute;
  left: 0;
  top: 50%;
  transform: translateY(-50%);
  width: 5px;
  height: 20px;
  background-color: #0e5bae;
  border-radius: 2px;
}

.search-box {
  display: flex;
  align-items: center;
}

.search-box input {
  width: 250px;
  height: 36px;
  border: 1px solid #4a7eb8;
  border-right: none;
  padding: 0 10px;
  border-radius: 4px 0 0 4px;
}

.search-btn {
  width: 40px;
  height: 36px;
  background-color: #4a7eb8;
  border: none;
  border-radius: 0 4px 4px 0;
  cursor: pointer;
  display: flex;
  justify-content: center;
  align-items: center;
}

.search-icon {
  display: inline-block;
  width: 16px;
  height: 16px;
  background-color: transparent;
  border: 2px solid #fff;
  border-radius: 50%;
  position: relative;
}

.search-icon::after {
  content: "";
  position: absolute;
  width: 2px;
  height: 8px;
  background-color: #fff;
  bottom: -6px;
  right: -2px;
  transform: rotate(45deg);
}

/* 部门介绍文字 */
.department-intro {
  margin-bottom: 30px;
  padding: 15px;
  background-color: #f5f9ff;
  border-left: 4px solid #0e5bae;
  border-radius: 0 4px 4px 0;
}

.department-intro p {
  margin: 0;
  line-height: 1.6;
  color: #333;
}

/* 部门功能网格 */
.management-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
  margin-bottom: 30px;
}

.management-card {
  background-color: #f9f9f9;
  border-radius: 4px;
  padding: 20px;
  text-align: center;
  text-decoration: none;
  color: #333;
  transition: transform 0.3s, box-shadow 0.3s;
  display: block;
  height: 100%;
  border: 1px solid #eaeaea;
}

.management-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
  border-color: #4a7eb8;
}

.icon-container {
  width: 70px;
  height: 70px;
  margin: 0 auto 15px;
  background-color: #e6f0fa;
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  position: relative;
  transition: background-color 0.3s;
}

.management-card:hover .icon-container {
  background-color: #d0e3f7;
}

.management-title {
  font-size: 18px;
  margin: 0 0 10px;
  color: #0e5bae;
}

.management-desc {
  font-size: 14px;
  color: #666;
  margin: 0;
  line-height: 1.4;
}

/* 各种图标样式 */
.party-gov-icon::before {
  content: "📋";
  font-size: 28px;
}

.economic-icon::before {
  content: "💰";
  font-size: 28px;
}

.social-icon::before {
  content: "👪";
  font-size: 28px;
}

.law-icon::before {
  content: "⚖️";
  font-size: 28px;
}

.party-build-icon::before {
  content: "🏢";
  font-size: 28px;
}

.service-icon::before {
  content: "🛎️";
  font-size: 28px;
}

.governance-icon::before {
  content: "🔒";
  font-size: 28px;
}

.emergency-icon::before {
  content: "🚨";
  font-size: 28px;
}

/* 无搜索结果提示 */
.no-results {
  text-align: center;
  padding: 30px;
  color: #666;
  background-color: #f9f9f9;
  border-radius: 4px;
}

/* 页脚 */
.footer {
  background-color: #333;
  color: #fff;
  padding: 20px 0;
  text-align: center;
  font-size: 14px;
  margin-top: 40px;
}

.footer-content p {
  margin: 0;
}

/* 响应式设计 */
@media (max-width: 992px) {
  .management-grid {
    grid-template-columns: repeat(3, 1fr);
  }

  .page-header {
    flex-direction: column;
    align-items: flex-start;
  }

  .search-box {
    margin-top: 15px;
    width: 100%;
  }

  .search-box input {
    width: 100%;
  }
}

@media (max-width: 768px) {
  .management-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 576px) {
  .management-grid {
    grid-template-columns: 1fr;
  }
  
  .management-card {
    text-align: left;
    display: flex;
    align-items: center;
    padding: 15px;
  }
  
  .icon-container {
    width: 50px;
    height: 50px;
    margin: 0 15px 0 0;
  }
  
  .management-title {
    margin-bottom: 5px;
  }
}
</style>