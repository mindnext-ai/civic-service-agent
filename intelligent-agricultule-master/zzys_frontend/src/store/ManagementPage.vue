<template>
  <div>
    <!-- 面包屑导航 -->
    <div class="breadcrumb-container">
      <div class="container">
        <div class="breadcrumb">
          <span>首页</span>
          <span class="separator">></span>
          <span>政务公开</span>
        </div>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <div class="page-header">
          <h1 class="page-title">政务公开</h1>
          <div class="page-desc">及时公开政府信息，提高政府工作透明度</div>
        </div>

        <!-- 政务公开分类 -->
        <div class="category-grid">
          <div class="category-card" v-for="(category, index) in categories" :key="index">
            <div class="category-icon">
              <i :class="category.icon"></i>
            </div>
            <h3 class="category-title">{{ category.title }}</h3>
            <p class="category-desc">{{ category.description }}</p>
            <a href="#" class="category-link">查看详情</a>
          </div>
        </div>

        <!-- 政策文件列表 -->
        <div class="document-section">
          <div class="section-header">
            <h2 class="section-title">政策文件</h2>
            <a href="#" class="more-link">更多 ></a>
          </div>
          <div class="document-list">
            <div class="document-item" v-for="(doc, index) in documents" :key="index">
              <div class="document-icon" :class="doc.type">
                <i class="icon-document"></i>
              </div>
              <div class="document-info">
                <h3 class="document-title">{{ doc.title }}</h3>
                <div class="document-meta">
                  <span class="document-date">发布日期：{{ doc.date }}</span>
                  <span class="document-department">发布部门：{{ doc.department }}</span>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 政务动态 -->
        <div class="news-section">
          <div class="section-header">
            <h2 class="section-title">政务动态</h2>
            <a href="#" class="more-link">更多 ></a>
          </div>
          <div class="news-grid">
            <div class="news-card" v-for="(news, index) in newsItems" :key="index">
              <div class="news-image">
                <img :src="news.image" :alt="news.title" />
              </div>
              <div class="news-content">
                <h3 class="news-title">{{ news.title }}</h3>
                <p class="news-excerpt">{{ news.excerpt }}</p>
                <div class="news-meta">
                  <span class="news-date">{{ news.date }}</span>
                  <span class="news-views">{{ news.views }} 浏览</span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </main>
  </div>
</template>

<script setup>
import { ref } from 'vue';

// 政务公开分类
const categories = ref([
  {
    title: '信息公开',
    description: '政府信息公开指南、年报和目录',
    icon: 'icon-info'
  },
  {
    title: '政策解读',
    description: '重要政策文件解读和说明',
    icon: 'icon-policy'
  },
  {
    title: '规划计划',
    description: '政府工作规划和年度计划',
    icon: 'icon-plan'
  },
  {
    title: '财政预决算',
    description: '财政预算、决算和"三公"经费',
    icon: 'icon-finance'
  },
  {
    title: '重点领域',
    description: '教育、医疗、住房等重点领域信息',
    icon: 'icon-focus'
  },
  {
    title: '政府采购',
    description: '政府采购项目和招标信息',
    icon: 'icon-purchase'
  }
]);

// 政策文件
const documents = ref([
  {
    title: '关于加强乡村振兴战略实施的意见',
    date: '2025-04-20',
    department: '镇政府办公室',
    type: 'policy'
  },
  {
    title: '下曲镇2025年度政府工作报告',
    date: '2025-04-15',
    department: '镇政府',
    type: 'report'
  },
  {
    title: '关于加强农村人居环境整治的实施方案',
    date: '2025-04-10',
    department: '镇农业农村局',
    type: 'plan'
  },
  {
    title: '下曲镇2025年第一季度财政预算执行情况',
    date: '2025-04-05',
    department: '镇财政局',
    type: 'finance'
  },
  {
    title: '关于开展农村基础设施建设的通知',
    date: '2025-03-30',
    department: '镇建设局',
    type: 'notice'
  }
]);

// 政务动态新闻
const newsItems = ref([
  {
    title: '下曲镇召开2025年度政府工作会议',
    excerpt: '4月25日，下曲镇召开2025年度政府工作会议，总结一季度工作，部署下一阶段重点任务。',
    date: '2025-04-25',
    views: 1256,
    image: '/image/government_affairs/meeting1.jpg'
  },
  {
    title: '下曲镇开展政务公开工作培训',
    excerpt: '为提高政务公开工作质量，下曲镇组织各村干部开展政务公开专题培训。',
    date: '2025-04-22',
    views: 986,
    image: '/image/government_affairs/training.jpg'
  },
  {
    title: '镇长走访调研农村基础设施建设情况',
    excerpt: '镇长带队深入各村，实地调研农村道路、供水、电网等基础设施建设情况。',
    date: '2025-04-18',
    views: 1102,
    image: '/image/government_affairs/inspection.jpg'
  },
  {
    title: '下曲镇举办"政策宣讲进村入户"活动',
    excerpt: '为让群众更好地了解政府政策，下曲镇组织干部深入村组开展政策宣讲活动。',
    date: '2025-04-15',
    views: 875,
    image: '/image/government_affairs/policy_promotion.jpg'
  }
]);
</script>

<style scoped>
/* 面包屑导航 */
.breadcrumb-container {
  background-color: #f5f5f5;
  padding: 10px 0;
  margin-bottom: 20px;
}

.breadcrumb {
  font-size: 14px;
  color: #666;
}

.breadcrumb .separator {
  margin: 0 5px;
}

/* 页面标题 */
.page-header {
  text-align: center;
  margin-bottom: 30px;
}

.page-title {
  font-size: 28px;
  color: #0e5bae;
  margin-bottom: 10px;
}

.page-desc {
  font-size: 16px;
  color: #666;
}

/* 分类卡片 */
.category-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
  margin-bottom: 40px;
}

.category-card {
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  padding: 20px;
  text-align: center;
  transition: transform 0.3s, box-shadow 0.3s;
}

.category-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.15);
}

.category-icon {
  font-size: 36px;
  color: #0e5bae;
  margin-bottom: 15px;
}

.category-title {
  font-size: 18px;
  color: #333;
  margin-bottom: 10px;
}

.category-desc {
  font-size: 14px;
  color: #666;
  margin-bottom: 15px;
}

.category-link {
  display: inline-block;
  color: #0e5bae;
  text-decoration: none;
  font-size: 14px;
}

.category-link:hover {
  text-decoration: underline;
}

/* 图标样式 */
.icon-info::before {
  content: "ℹ";
}

.icon-policy::before {
  content: "📋";
}

.icon-plan::before {
  content: "📝";
}

.icon-finance::before {
  content: "💰";
}

.icon-focus::before {
  content: "🔍";
}

.icon-purchase::before {
  content: "🛒";
}

.icon-document::before {
  content: "📄";
}

/* 文档列表 */
.document-section {
  margin-bottom: 40px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  border-bottom: 2px solid #0e5bae;
  padding-bottom: 10px;
}

.section-title {
  font-size: 20px;
  color: #0e5bae;
  margin: 0;
}

.more-link {
  color: #666;
  text-decoration: none;
  font-size: 14px;
}

.more-link:hover {
  color: #0e5bae;
}

.document-list {
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.document-item {
  display: flex;
  padding: 15px 20px;
  border-bottom: 1px solid #eee;
}

.document-item:last-child {
  border-bottom: none;
}

.document-icon {
  width: 40px;
  height: 40px;
  border-radius: 4px;
  display: flex;
  justify-content: center;
  align-items: center;
  margin-right: 15px;
  color: #fff;
  font-size: 20px;
}

.document-icon.policy {
  background-color: #1890ff;
}

.document-icon.report {
  background-color: #52c41a;
}

.document-icon.plan {
  background-color: #722ed1;
}

.document-icon.finance {
  background-color: #fa8c16;
}

.document-icon.notice {
  background-color: #f5222d;
}

.document-info {
  flex: 1;
}

.document-title {
  font-size: 16px;
  color: #333;
  margin: 0 0 5px 0;
}

.document-meta {
  font-size: 14px;
  color: #999;
}

.document-date, .document-department {
  margin-right: 15px;
}

/* 新闻网格 */
.news-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
}

.news-card {
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  overflow: hidden;
  transition: transform 0.3s, box-shadow 0.3s;
}

.news-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.15);
}

.news-image img {
  width: 100%;
  height: 200px;
  object-fit: cover;
}

.news-content {
  padding: 15px;
}

.news-title {
  font-size: 18px;
  color: #333;
  margin: 0 0 10px 0;
}

.news-excerpt {
  font-size: 14px;
  color: #666;
  margin: 0 0 10px 0;
  line-height: 1.5;
}

.news-meta {
  display: flex;
  justify-content: space-between;
  font-size: 14px;
  color: #999;
}

/* 响应式设计 */
@media (max-width: 992px) {
  .category-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .news-grid {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .category-grid {
    grid-template-columns: 1fr;
  }
}
</style>