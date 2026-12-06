<template>
  <div class="service-center-page">
    <!-- Header -->
    <header class="header">
      <div class="logo-container">
        <img src="https://hebbkx1anhila5yf.public.blob.vercel-storage.com/%E5%BE%AE%E4%BF%A1%E5%9B%BE%E7%89%87_20250514000811%281%29.jpg-AWn5RpYeLSp7a1SMHHxnbQoRE5sAiy.jpeg" alt="Logo" class="logo" />
        <h1 class="site-title">党群服务中心</h1>
      </div>
      <div class="nav-container">
        <nav class="main-nav">
        
        </nav>
      </div>
      <div class="user-search">
      
        </div>
        <div class="user-info">
          <i class="user-icon">👤</i>
          <span>张经理</span>
        </div>
    </header>

    <!-- Breadcrumb -->
    <div class="breadcrumb">
      <i class="location-icon">📍</i>
      <span>当前位置：</span>
      <a href="#">首页</a>
      <span>></span>
      <a href="#">情报管理</a>
      <span>></span>
      <span class="current">党群服务中心</span>
    </div>

    <!-- Main Title -->
    <div class="main-title">
      <h2>党群服务中心</h2>
    </div>

    <!-- Functional Modules -->
    <div class="modules-container">
      <!-- 组织建设 Module -->
      <div class="module-card red" @click="showModuleDetails('organization')">
        <div class="module-header">
          <i class="module-icon">🏢</i>
          <h3>组织建设</h3>
        </div>
        <div class="module-content">
          <div class="task-item" @click.stop="showTaskDetails('organization', 'building')">
            <i class="check-icon">✓</i>
            <span>党组织建设与管理</span>
          </div>
          <div class="task-item" @click.stop="showTaskDetails('organization', 'development')">
            <i class="check-icon">✓</i>
            <span>党员发展与教育培训</span>
          </div>
          <div class="task-item" @click.stop="showTaskDetails('organization', 'transfer')">
            <i class="check-icon">✓</i>
            <span>组织关系转接管理</span>
          </div>
          <button class="enter-btn" @click.stop="viewOrganizationDetails">查看详情</button>
        </div>
      </div>

      <!-- 宣传工作 Module -->
      <div class="module-card purple" @click="showModuleDetails('propaganda')">
        <div class="module-header">
          <i class="module-icon">📢</i>
          <h3>宣传工作</h3>
        </div>
        <div class="module-content">
          <div class="task-item" @click.stop="showTaskDetails('propaganda', 'theory')">
            <i class="check-icon">✓</i>
            <span>理论宣传与研究</span>
          </div>
          <div class="task-item" @click.stop="showTaskDetails('propaganda', 'civilization')">
            <i class="check-icon">✓</i>
            <span>文明建设工作</span>
          </div>
          <div class="task-item" @click.stop="showTaskDetails('propaganda', 'publication')">
            <i class="check-icon">✓</i>
            <span>文艺出版工作</span>
          </div>
          <button class="enter-btn" @click.stop="viewPropagandaDetails">查看详情</button>
        </div>
      </div>

      <!-- 社会工作 Module -->
      <div class="module-card blue" @click="showModuleDetails('social')">
        <div class="module-header">
          <i class="module-icon">👥</i>
          <h3>社会工作</h3>
        </div>
        <div class="module-content">
          <div class="task-item" @click.stop="showTaskDetails('social', 'project')">
            <i class="check-icon">✓</i>
            <span>社会工作项目管理</span>
          </div>
          <div class="task-item" @click.stop="showTaskDetails('social', 'volunteer')">
            <i class="check-icon">✓</i>
            <span>志愿服务活动组织</span>
          </div>
          <div class="task-item" @click.stop="showTaskDetails('social', 'community')">
            <i class="check-icon">✓</i>
            <span>社区服务与支持</span>
          </div>
          <button class="enter-btn" @click.stop="viewSocialWorkDetails">查看详情</button>
        </div>
      </div>

      <!-- 文化服务 Module -->
      <div class="module-card green" @click="showModuleDetails('culture')">
        <div class="module-header">
          <i class="module-icon">🎭</i>
          <h3>文化服务</h3>
        </div>
        <div class="module-content">
          <div class="task-item" @click.stop="showTaskDetails('culture', 'public')">
            <i class="check-icon">✓</i>
            <span>公共文化服务管理</span>
          </div>
          <div class="task-item" @click.stop="showTaskDetails('culture', 'activity')">
            <i class="check-icon">✓</i>
            <span>文化活动组织策划</span>
          </div>
          <div class="task-item" @click.stop="showTaskDetails('culture', 'facility')">
            <i class="check-icon">✓</i>
            <span>文化设施维护管理</span>
          </div>
          <button class="enter-btn" @click.stop="viewCultureServiceDetails">查看详情</button>
        </div>
      </div>

      <!-- 体育服务 Module -->
      <div class="module-card orange" @click="showModuleDetails('sports')">
        <div class="module-header">
          <i class="module-icon">🏆</i>
          <h3>体育服务</h3>
        </div>
        <div class="module-content">
          <div class="task-item" @click.stop="showTaskDetails('sports', 'activity')">
            <i class="check-icon">✓</i>
            <span>体育活动组织</span>
          </div>
          <div class="task-item" @click.stop="showTaskDetails('sports', 'facility')">
            <i class="check-icon">✓</i>
            <span>体育设施管理</span>
          </div>
          <div class="task-item" @click.stop="showTaskDetails('sports', 'training')">
            <i class="check-icon">✓</i>
            <span>体育培训服务</span>
          </div>
          <button class="enter-btn" @click.stop="viewSportsServiceDetails">查看详情</button>
        </div>
      </div>

      <!-- 网格化服务 Module -->
      <div class="module-card teal" @click="showModuleDetails('grid')">
        <div class="module-header">
          <i class="module-icon">🌐</i>
          <h3>网格化服务</h3>
        </div>
        <div class="module-content">
          <div class="task-item" @click.stop="showTaskDetails('grid', 'service')">
            <i class="check-icon">✓</i>
            <span>网格化服务管理</span>
          </div>
          <div class="task-item" @click.stop="showTaskDetails('grid', 'platform')">
            <i class="check-icon">✓</i>
            <span>网格员管理与培训</span>
          </div>
          <div class="task-item" @click.stop="showTaskDetails('grid', 'digital')">
            <i class="check-icon">✓</i>
            <span>网格化工作评估</span>
          </div>
          <button class="enter-btn" @click.stop="viewGridServiceDetails">查看详情</button>
        </div>
      </div>
    </div>

    <!-- Recent Activities -->
    <div class="recent-activities">
      <h3 class="section-title">最近活动</h3>
      
      <div v-if="loading" class="loading-state">
        <div class="loading-spinner"></div>
        <p>正在加载活动数据...</p>
      </div>
      
      <div v-else-if="error" class="error-state">
        <p>{{ error }}</p>
        <button @click="fetchActivities" class="retry-btn">重试</button>
      </div>
      
      <div v-else-if="activities.length === 0" class="empty-state">
        <p>暂无活动数据</p>
      </div>
      
      <div v-else>
        <div v-for="activity in activities" :key="activity.id" class="activity-item">
          <div :class="['activity-icon', activity.iconColor || 'blue']">{{ activity.icon || '📄' }}</div>
          <div class="activity-content" @click="viewActivityDetail(activity.id)">
            <h4>{{ activity.title }}</h4>
            <p class="activity-meta">{{ activity.author }} 更新于 {{ activity.date }}</p>
          </div>
          <button class="detail-btn" @click="viewActivityDetail(activity.id)">查看详情</button>
        </div>
      </div>
      
      <div class="activity-pagination" v-if="activities.length > 0">
        <button 
          class="pagination-btn" 
          :disabled="currentPage <= 1" 
          @click="changePage(currentPage - 1)"
        >
          上一页
        </button>
        <span class="page-info">{{ currentPage }} / {{ totalPages }}</span>
        <button 
          class="pagination-btn" 
          :disabled="currentPage >= totalPages" 
          @click="changePage(currentPage + 1)"
        >
          下一页
        </button>
      </div>
    </div>

    <!-- Resource Information -->
    <div class="resource-info">
      <h3 class="section-title">资源信息</h3>
      <div class="resource-cards">
        <div class="resource-card" @click="openResource('templates')">
          <div class="resource-icon">📋</div>
          <h4>各类表格文件模板</h4>
          <a href="#" class="resource-link" @click.stop="openResource('templates')">点击查看 →</a>
        </div>
        
        <div class="resource-card" @click="openResource('mobile-party')">
          <div class="resource-icon">🔄</div>
          <h4>流动党员</h4>
          <a href="#" class="resource-link" @click.stop="openResource('mobile-party')">点击查看 →</a>
        </div>
        
        <div class="resource-card" @click="openResource('education')">
          <div class="resource-icon">📚</div>
          <h4>宣传教育</h4>
          <a href="#" class="resource-link" @click.stop="openResource('education')">点击查看 →</a>
        </div>
        
        <div class="resource-card" @click="openResource('volunteer')">
          <div class="resource-icon">🤝</div>
          <h4>志愿服务</h4>
          <a href="#" class="resource-link" @click.stop="openResource('volunteer')">点击查看 →</a>
        </div>
      </div>
      <div class="more-link" @click="viewMoreResources">更多 »</div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'PartyMassServiceCenter',
  data() {
    return {
      // 活动数据相关
      activities: [],
      loading: false,
      error: null,
      currentPage: 1,
      pageSize: 3,
      totalItems: 0,
      totalPages: 1,
      
      // 模拟后端数据
      mockActivities: [
        { 
          id: 1, 
          title: '党组织建设工作会议通知', 
          author: '李主任', 
          date: '2024-05-14 14:30', 
          content: '关于召开2024年第二季度党组织建设工作会议的通知，请各支部书记准时参加。会议将讨论组织发展、党员教育和组织生活等重要议题。',
          icon: '📄',
          iconColor: 'blue'
        },
        { 
          id: 2, 
          title: '文化活动月度计划发布', 
          author: '王文化', 
          date: '2024-05-13 16:45', 
          content: '2024年6月文化活动月度计划已发布，请各单位查看并做好相关准备工作。本月将举办书法比赛、红色电影放映和党史知识竞赛等活动。',
          icon: '📋',
          iconColor: 'green'
        },
        { 
          id: 3, 
          title: '社会工作服务统计报告', 
          author: '张分析员', 
          date: '2024-05-12 09:15', 
          content: '2024年第一季度社会工作服务统计报告已完成，报告显示我们的志愿服务时长同比增长15%，服务覆盖面进一步扩大。',
          icon: '📊',
          iconColor: 'purple'
        },
        { 
          id: 4, 
          title: '党员发展工作推进会', 
          author: '赵书记', 
          date: '2024-05-10 10:00', 
          content: '关于召开党员发展工作推进会的通知，会议将总结上半年党员发展情况，并部署下半年工作重点。',
          icon: '👥',
          iconColor: 'blue'
        },
        { 
          id: 5, 
          title: '志愿服务活动招募', 
          author: '志愿服务中心', 
          date: '2024-05-09 15:30', 
          content: '关于开展"情暖夕阳"老年人关爱志愿服务活动的招募通知，欢迎广大党员积极报名参与。',
          icon: '❤️',
          iconColor: 'red'
        },
        { 
          id: 6, 
          title: '党建工作示范点评选结果', 
          author: '组织部', 
          date: '2024-05-08 11:20', 
          content: '2024年度党建工作示范点评选结果公示，共有10个基层党组织获评示范点称号。',
          icon: '🏆',
          iconColor: 'orange'
        },
        { 
          id: 7, 
          title: '党史学习教育专题讲座', 
          author: '宣传部', 
          date: '2024-05-07 14:00', 
          content: '关于举办党史学习教育专题讲座的通知，本次讲座邀请了著名党史专家进行授课。',
          icon: '📚',
          iconColor: 'purple'
        }
      ]
    }
  },
  computed: {
    // 计算当前页的活动数据
    paginatedActivities() {
      const start = (this.currentPage - 1) * this.pageSize;
      const end = start + this.pageSize;
      return this.activities.slice(start, end);
    }
  },
  created() {
    // 组件创建时获取活动数据
    this.fetchActivities();
  },
  methods: {
    // 模块相关方法
    showModuleDetails(moduleType) {
      console.log('显示模块详情:', moduleType);
      alert(`显示${moduleType}模块详情`);
    },
    
    showTaskDetails(moduleType, taskType) {
      console.log('显示任务详情:', moduleType, taskType);
      alert(`显示${moduleType}模块的${taskType}任务详情`);
    },
    
    // 查看详情方法（原进入管理方法）
    viewOrganizationDetails() {
      console.log('查看组织建设详情');
      // this.$router.push('/organization-details');
      alert('正在查看组织建设详情');
    },
    
    viewPropagandaDetails() {
      console.log('查看宣传工作详情');
      // this.$router.push('/propaganda-details');
      alert('正在查看宣传工作详情');
    },
    
    viewSocialWorkDetails() {
      console.log('查看社会工作详情');
      // this.$router.push('/social-work-details');
      alert('正在查看社会工作详情');
    },
    
    viewCultureServiceDetails() {
      console.log('查看文化服务详情');
      // this.$router.push('/culture-service-details');
      alert('正在查看文化服务详情');
    },
    
    viewSportsServiceDetails() {
      console.log('查看体育服务详情');
      // this.$router.push('/sports-service-details');
      alert('正在查看体育服务详情');
    },
    
    viewGridServiceDetails() {
      console.log('查看网格化服务详情');
      // this.$router.push('/grid-service-details');
      alert('正在查看网格化服务详情');
    },
    
    // 活动相关方法
    async fetchActivities() {
      this.loading = true;
      this.error = null;
      
      try {
        // 模拟API请求延迟
        await new Promise(resolve => setTimeout(resolve, 1000));
        
        // 实际项目中，这里应该是真实的API调用
        // const response = await fetch('/api/activities?page=' + this.currentPage + '&pageSize=' + this.pageSize);
        // if (!response.ok) throw new Error('获取活动数据失败');
        // const data = await response.json();
        // this.activities = data.items;
        // this.totalItems = data.total;
        // this.totalPages = data.totalPages;
        
        // 使用模拟数据
        const start = (this.currentPage - 1) * this.pageSize;
        const end = start + this.pageSize;
        this.activities = this.mockActivities.slice(start, end);
        this.totalItems = this.mockActivities.length;
        this.totalPages = Math.ceil(this.totalItems / this.pageSize);
        
        this.loading = false;
      } catch (err) {
        console.error('获取活动数据出错:', err);
        this.error = '获取活动数据失败，请稍后重试';
        this.loading = false;
      }
    },
    
    viewActivityDetail(activityId) {
      const activity = this.activities.find(a => a.id === activityId) || 
                      this.mockActivities.find(a => a.id === activityId);
      
      if (activity) {
        console.log('查看活动详情:', activity.title);
        alert(`查看活动详情: ${activity.title}\n\n${activity.content}`);
        
        // 实际项目中，这里可能是导航到详情页
        // this.$router.push(`/activities/${activityId}`);
      }
    },
    
    // 分页方法
    async changePage(page) {
      if (page < 1 || page > this.totalPages) return;
      
      this.currentPage = page;
      await this.fetchActivities();
      
      // 滚动到活动列表顶部
      const activitiesSection = document.querySelector('.recent-activities');
      if (activitiesSection) {
        activitiesSection.scrollIntoView({ behavior: 'smooth' });
      }
    },
    
    // 资源相关方法
    openResource(resourceType) {
      console.log('打开资源:', resourceType);
      alert(`正在打开资源: ${resourceType}`);
    },
    
    viewMoreResources() {
      console.log('查看更多资源');
      alert('正在加载更多资源...');
    }
  }
}
</script>

<style scoped>
/* 全局样式 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

.service-center-page {
  font-family: 'Microsoft YaHei', 'Helvetica Neue', Helvetica, Arial, sans-serif;
  color: #333;
  background-color: #f5f5f5;
  max-width: 1200px;
  margin: 0 auto;
  padding-bottom: 30px;
}

/* 头部样式 */
.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 20px;
  background-color: #fff;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.logo-container {
  display: flex;
  align-items: center;
}

.logo {
  width: 50px;
  height: 50px;
  margin-right: 10px;
}

.site-title {
  color: #1e88e5;
  font-size: 24px;
  font-weight: bold;
}

.main-nav {
  display: flex;
  gap: 20px;
}

.nav-item {
  text-decoration: none;
  color: #333;
  font-size: 16px;
  padding: 5px 10px;
}

.nav-item.active {
  color: #1e88e5;
  font-weight: bold;
  border-bottom: 2px solid #1e88e5;
}

.user-search {
  display: flex;
  align-items: center;
  gap: 15px;
}

.search-box {
  display: flex;
  align-items: center;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 5px 10px;
}

.search-box input {
  border: none;
  outline: none;
  width: 150px;
}

.search-box button {
  background: none;
  border: none;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 5px;
}

/* 面包屑导航 */
.breadcrumb {
  display: flex;
  align-items: center;
  padding: 10px 20px;
  background-color: #fff;
  margin-top: 10px;
  font-size: 14px;
}

.breadcrumb a {
  color: #0066cc;
  text-decoration: none;
  margin: 0 5px;
}

.breadcrumb .current {
  color: #666;
  margin-left: 5px;
}

/* 主标题 */
.main-title {
  background-color: #fff;
  padding: 15px 20px;
  margin-top: 10px;
  border-bottom: 2px solid #1e88e5;
}

.main-title h2 {
  color: #1e88e5;
  font-size: 22px;
  font-weight: bold;
}

/* 功能模块 */
.modules-container {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 20px;
  padding: 20px;
}

.module-card {
  background-color: #fff;
  border-radius: 5px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  cursor: pointer;
  transition: transform 0.2s, box-shadow 0.2s;
}

.module-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.15);
}

.module-header {
  display: flex;
  align-items: center;
  padding: 15px;
  gap: 10px;
}

.module-icon {
  font-size: 24px;
}

.module-header h3 {
  font-size: 18px;
  font-weight: bold;
}

.module-content {
  padding: 0 15px 15px;
}

.task-item {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
  gap: 8px;
  cursor: pointer;
  padding: 5px;
  border-radius: 4px;
  transition: background-color 0.2s;
}

.task-item:hover {
  background-color: #f5f5f5;
}

.check-icon {
  color: inherit;
}

.enter-btn {
  width: 100%;
  padding: 10px;
  border: none;
  border-radius: 4px;
  color: #fff;
  font-weight: bold;
  cursor: pointer;
  margin-top: 10px;
  transition: background-color 0.2s;
}

.enter-btn:hover {
  opacity: 0.9;
}

/* 模块颜色 */
.red {
  border-top: 3px solid #1e88e5;
}
.red .module-icon, .red .check-icon {
  color: #1e88e5;
}
.red .enter-btn {
  background-color: #1e88e5;
}

.blue {
  border-top: 3px solid #42a5f5;
}
.blue .module-icon, .blue .check-icon {
  color: #42a5f5;
}
.blue .enter-btn {
  background-color: #42a5f5;
}

.purple {
  border-top: 3px solid #5c6bc0;
}
.purple .module-icon, .purple .check-icon {
  color: #5c6bc0;
}
.purple .enter-btn {
  background-color: #5c6bc0;
}

.green {
  border-top: 3px solid #0288d1;
}
.green .module-icon, .green .check-icon {
  color: #0288d1;
}
.green .enter-btn {
  background-color: #0288d1;
}

.orange {
  border-top: 3px solid #039be5;
}
.orange .module-icon, .orange .check-icon {
  color: #039be5;
}
.orange .enter-btn {
  background-color: #039be5;
}

.teal {
  border-top: 3px solid #0097a7;
}
.teal .module-icon, .teal .check-icon {
  color: #0097a7;
}
.teal .enter-btn {
  background-color: #0097a7;
}

/* 最近活动 */
.recent-activities {
  background-color: #fff;
  margin: 0 20px 20px;
  padding: 20px;
  border-radius: 5px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  min-height: 300px;
}

.section-title {
  font-size: 18px;
  font-weight: bold;
  margin-bottom: 15px;
  padding-bottom: 10px;
  border-bottom: 1px solid #eee;
}

.activity-item {
  display: flex;
  align-items: center;
  padding: 15px 0;
  border-bottom: 1px solid #eee;
}

.activity-icon {
  width: 40px;
  height: 40px;
  border-radius: 5px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
  color: #fff;
  font-size: 20px;
}

.activity-icon.blue {
  background-color: #1e88e5;
}

.activity-icon.green {
  background-color: #0288d1;
}

.activity-icon.purple {
  background-color: #5c6bc0;
}

.activity-icon.red {
  background-color: #e53935;
}

.activity-icon.orange {
  background-color: #f57c00;
}

.activity-content {
  flex: 1;
  cursor: pointer;
}

.activity-content:hover h4 {
  color: #1e88e5;
}

.activity-content h4 {
  font-size: 16px;
  margin-bottom: 5px;
  transition: color 0.2s;
}

.activity-meta {
  font-size: 12px;
  color: #888;
}

.detail-btn {
  padding: 5px 10px;
  border: 1px solid #bbdefb;
  border-radius: 4px;
  background-color: #fff;
  color: #1e88e5;
  cursor: pointer;
  transition: background-color 0.2s;
}

.detail-btn:hover {
  background-color: #e3f2fd;
}

/* 加载状态 */
.loading-state {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 40px 0;
}

.loading-spinner {
  width: 40px;
  height: 40px;
  border: 4px solid #f3f3f3;
  border-top: 4px solid #1e88e5;
  border-radius: 50%;
  animation: spin 1s linear infinite;
  margin-bottom: 15px;
}

@keyframes spin {
  0% { transform: rotate(0deg); }
  100% { transform: rotate(360deg); }
}

/* 错误状态 */
.error-state {
  text-align: center;
  padding: 30px 0;
  color: #e53935;
}

.retry-btn {
  margin-top: 15px;
  padding: 8px 16px;
  background-color: #1e88e5;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

/* 空状态 */
.empty-state {
  text-align: center;
  padding: 40px 0;
  color: #757575;
}

/* 分页 */
.activity-pagination {
  display: flex;
  justify-content: center;
  align-items: center;
  margin-top: 20px;
  gap: 15px;
}

.pagination-btn {
  padding: 6px 12px;
  border: 1px solid #ddd;
  background-color: #fff;
  border-radius: 4px;
  cursor: pointer;
  color: #1e88e5;
  transition: all 0.2s;
}

.pagination-btn:hover:not(:disabled) {
  background-color: #e3f2fd;
  border-color: #bbdefb;
}

.pagination-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.page-info {
  font-size: 14px;
  color: #666;
}

/* 资源信息 */
.resource-info {
  background-color: #fff;
  margin: 0 20px;
  padding: 20px;
  border-radius: 5px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  position: relative;
}

.resource-cards {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 15px;
}

.resource-card {
  background-color: #e3f2fd;
  padding: 20px;
  border-radius: 5px;
  display: flex;
  flex-direction: column;
  align-items: center;
  text-align: center;
  cursor: pointer;
  transition: transform 0.2s, box-shadow 0.2s;
}

.resource-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.resource-icon {
  font-size: 30px;
  margin-bottom: 10px;
  color: #1e88e5;
}

.resource-card h4 {
  font-size: 16px;
  margin-bottom: 10px;
}

.resource-link {
  color: #1e88e5;
  text-decoration: none;
  font-size: 14px;
  transition: color 0.2s;
}

.resource-link:hover {
  color: #0d47a1;
  text-decoration: underline;
}

.more-link {
  text-align: right;
  margin-top: 10px;
  color: #888;
  cursor: pointer;
  transition: color 0.2s;
}

.more-link:hover {
  color: #1e88e5;
}

/* 响应式设计 */
@media (max-width: 1024px) {
  .modules-container {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .resource-cards {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .header {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .main-nav {
    margin: 15px 0;
    flex-wrap: wrap;
  }
  
  .user-search {
    width: 100%;
    justify-content: space-between;
  }
  
  .modules-container {
    grid-template-columns: 1fr;
  }
  
  .resource-cards {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 480px) {
  .activity-item {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .activity-icon {
    margin-bottom: 10px;
  }
  
  .detail-btn {
    margin-top: 10px;
  }
  
  .activity-pagination {
    flex-direction: column;
    gap: 10px;
  }
}
</style>
