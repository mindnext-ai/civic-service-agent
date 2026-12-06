<template>
  <div>
    <!-- 面包屑导航 -->
    <div class="breadcrumb-container">
      <div class="container">
        <div class="breadcrumb">
          <span>首页</span>
          <span class="separator">></span>
          <span>乡村振兴</span>
        </div>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <div class="page-header">
          <h1 class="page-title">乡村振兴</h1>
          <div class="page-desc">全面推进产业振兴、人才振兴、文化振兴、生态振兴、组织振兴</div>
        </div>

        <!-- 振兴战略 -->
        <div class="strategy-banner">
          <div class="banner-content">
            <h2 class="banner-title">乡村振兴战略</h2>
            <p class="banner-desc">
              乡村振兴战略是党的十九大提出的重大战略，是关系全面建设社会主义现代化国家的全局性、历史性任务，是新时代"三农"工作的总抓手。下曲镇深入贯彻落实乡村振兴战略，坚持农业农村优先发展，按照产业兴旺、生态宜居、乡风文明、治理有效、生活富裕的总要求，全面推进乡村振兴。
            </p>
          </div>
          <div class="banner-image">
            <img src="/image/rural_revitalization/strategy.jpg" alt="乡村振兴战略" />
          </div>
        </div>

        <!-- 五大振兴 -->
        <div class="five-revitalization">
          <h2 class="section-title">五大振兴</h2>
          <div class="revitalization-tabs">
            <div 
              v-for="(tab, index) in revitalizationTabs" 
              :key="index" 
              class="tab-item"
              :class="{ active: activeTabIndex === index }"
              @click="activeTabIndex = index"
            >
              {{ tab.title }}
            </div>
          </div>
          <div class="tab-content">
            <div class="tab-image">
              <img :src="revitalizationTabs[activeTabIndex].image" :alt="revitalizationTabs[activeTabIndex].title" />
            </div>
            <div class="tab-info">
              <h3 class="tab-title">{{ revitalizationTabs[activeTabIndex].title }}</h3>
              <p class="tab-desc">{{ revitalizationTabs[activeTabIndex].description }}</p>
              <div class="tab-measures">
                <h4>主要措施：</h4>
                <ul class="measures-list">
                  <li v-for="(measure, idx) in revitalizationTabs[activeTabIndex].measures" :key="idx">
                    {{ measure }}
                  </li>
                </ul>
              </div>
              <div class="tab-achievements">
                <h4>取得成效：</h4>
                <p>{{ revitalizationTabs[activeTabIndex].achievements }}</p>
              </div>
            </div>
          </div>
        </div>

        <!-- 示范项目 -->
        <div class="projects-section">
          <h2 class="section-title">示范项目</h2>
          <div class="projects-grid">
            <div class="project-card" v-for="(project, index) in projects" :key="index">
              <div class="project-image">
                <img :src="project.image" :alt="project.title" />
              </div>
              <div class="project-content">
                <h3 class="project-title">{{ project.title }}</h3>
                <p class="project-desc">{{ project.description }}</p>
                <div class="project-meta">
                  <span class="project-location">{{ project.location }}</span>
                  <span class="project-investment">投资：{{ project.investment }}</span>
                </div>
                <a href="#" class="project-more">了解更多</a>
              </div>
            </div>
          </div>
        </div>

        <!-- 政策解读 -->
        <div class="policy-section">
          <h2 class="section-title">政策解读</h2>
          <div class="policy-list">
            <div class="policy-item" v-for="(policy, index) in policies" :key="index">
              <div class="policy-icon">
                <i class="icon-policy"></i>
              </div>
              <div class="policy-content">
                <h3 class="policy-title">{{ policy.title }}</h3>
                <p class="policy-desc">{{ policy.description }}</p>
                <div class="policy-meta">
                  <span class="policy-date">发布日期：{{ policy.date }}</span>
                  <a href="#" class="policy-more">查看详情</a>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 振兴故事 -->
        <div class="stories-section">
          <h2 class="section-title">振兴故事</h2>
          <div class="stories-slider">
            <div class="story-card" v-for="(story, index) in stories" :key="index">
              <div class="story-image">
                <img :src="story.image" :alt="story.title" />
              </div>
              <div class="story-content">
                <h3 class="story-title">{{ story.title }}</h3>
                <p class="story-excerpt">{{ story.excerpt }}</p>
                <div class="story-meta">
                  <span class="story-author">{{ story.author }}</span>
                  <span class="story-date">{{ story.date }}</span>
                </div>
                <a href="#" class="story-more">阅读全文</a>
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

// 当前选中的振兴标签
const activeTabIndex = ref(0);

// 五大振兴标签数据
const revitalizationTabs = ref([
  {
    title: '产业振兴',
    description: '产业振兴是乡村振兴的重点。下曲镇立足资源禀赋，大力发展特色农业、乡村旅游、农产品加工等产业，培育新型农业经营主体，延伸产业链，提升价值链，完善利益联结机制，促进农民增收致富。',
    image: '/image/rural_revitalization/industry.jpg',
    measures: [
      '发展特色种植业和养殖业',
      '推进农产品加工转化',
      '发展乡村旅游和休闲农业',
      '培育新型农业经营主体',
      '建设农产品品牌'
    ],
    achievements: '目前，全镇已建成特色农业基地10个，培育农民专业合作社30个，家庭农场50个，农产品加工企业15家，乡村旅游点8个，农民人均可支配收入达到18,560元，同比增长8.5%。'
  },
  {
    title: '人才振兴',
    description: '人才振兴是乡村振兴的关键。下曲镇实施人才振兴战略，加强农村实用人才培养，引导各类人才返乡创业，完善人才激励机制，为乡村振兴提供人才支撑。',
    image: '/image/rural_revitalization/talent.jpg',
    measures: [
      '实施农村实用人才培养工程',
      '引导大学生返乡创业',
      '开展农民职业技能培训',
      '选派科技特派员服务乡村',
      '完善人才激励机制'
    ],
    achievements: '近年来，全镇培养农村实用人才500余人，引进各类人才100余人，返乡创业大学生50余人，开展各类培训120场次，培训农民5000余人次，有效提升了农民素质和技能。'
  },
  {
    title: '文化振兴',
    description: '文化振兴是乡村振兴的灵魂。下曲镇深入挖掘传统文化资源，加强公共文化服务体系建设，开展丰富多彩的文化活动，培育文明乡风、良好家风、淳朴民风，提高农民精神风貌。',
    image: '/image/rural_revitalization/culture.jpg',
    measures: [
      '保护传统村落和文化遗产',
      '建设农村公共文化设施',
      '开展群众性文化活动',
      '培育文明乡风和良好家风',
      '发展乡村特色文化产业'
    ],
    achievements: '全镇已建成村级文化活动中心22个，农家书屋22个，文化广场15个，组建文艺队伍30支，每年开展各类文化活动100余场次，有效丰富了农民精神文化生活。'
  },
  {
    title: '生态振兴',
    description: '生态振兴是乡村振兴的基础。下曲镇坚持绿色发展理念，加强农村环境综合整治，推进农业绿色发展，保护农村生态环境，建设美丽宜居乡村。',
    image: '/image/rural_revitalization/ecology.jpg',
    measures: [
      '实施农村人居环境整治',
      '推进农业绿色发展',
      '加强水源地保护',
      '开展村庄绿化美化',
      '发展生态循环农业'
    ],
    achievements: '全镇已完成22个村庄的环境整治，生活垃圾处理率达95%，生活污水处理率达80%，卫生厕所普及率达90%，村庄绿化覆盖率达35%，农村生态环境明显改善。'
  },
  {
    title: '组织振兴',
    description: '组织振兴是乡村振兴的保障。下曲镇加强农村基层党组织建设，完善村民自治机制，健全乡村治理体系，提高乡村治理能力，为乡村振兴提供坚强组织保障。',
    image: '/image/rural_revitalization/organization.jpg',
    measures: [
      '加强农村基层党组织建设',
      '完善村民自治机制',
      '健全村规民约',
      '培育新型农村社会组织',
      '创新乡村治理模式'
    ],
    achievements: '全镇22个村党组织全部达到标准化要求，村民自治制度健全，村规民约实现全覆盖，农村社会组织蓬勃发展，乡村治理能力明显提升，为乡村振兴提供了坚强组织保障。'
  }
]);

// 示范项目
const projects = ref([
  {
    title: '刘胡兰村红色旅游示范项目',
    description: '依托刘胡兰革命历史资源，打造集红色教育、文化体验、休闲观光于一体的红色旅游示范基地，带动村民增收致富。',
    location: '刘胡兰村',
    investment: '2000万元',
    image: '/image/rural_revitalization/project1.jpg'
  },
  {
    title: '保贤村现代农业产业园',
    description: '建设集高效农业、科技示范、农产品加工于一体的现代农业产业园，推动农业产业化、规模化、品牌化发展。',
    location: '保贤村',
    investment: '1500万元',
    image: '/image/rural_revitalization/project2.jpg'
  },
  {
    title: '贯家堡村传统村落保护与开发',
    description: '对传统村落进行保护性开发，修缮古建筑，发展民宿经济，打造乡村旅游特色村。',
    location: '贯家堡村',
    investment: '1200万元',
    image: '/image/rural_revitalization/project3.jpg'
  },
  {
    title: '邢家堡村智慧农业示范基地',
    description: '引入物联网、大数据等技术，建设智能温室大棚和农业科技示范园区，发展智慧农业。',
    location: '邢家堡村',
    investment: '1800万元',
    image: '/image/rural_revitalization/project4.jpg'
  }
]);

// 政策解读
const policies = ref([
  {
    title: '关于实施乡村振兴战略的意见',
    description: '全面阐述了实施乡村振兴战略的重要意义、总体要求、目标任务和政策措施，为推进乡村振兴提供了行动指南。',
    date: '2025-04-20',
    icon: 'icon-policy'
  },
  {
    title: '关于加强农村基层党组织建设的实施意见',
    description: '提出了加强农村基层党组织建设的具体措施，为乡村振兴提供坚强的组织保障。',
    date: '2025-04-15',
    icon: 'icon-policy'
  },
  {
    title: '关于促进农村一二三产业融合发展的实施方案',
    description: '明确了促进农村一二三产业融合发展的路径和措施，推动农业全产业链发展。',
    date: '2025-04-10',
    icon: 'icon-policy'
  },
  {
    title: '关于加强农村人居环境整治的行动计划',
    description: '部署了农村人居环境整治的重点任务和工作要求，为建设美丽宜居乡村提供了指导。',
    date: '2025-04-05',
    icon: 'icon-policy'
  }
]);

// 振兴故事
const stories = ref([
  {
    title: '返乡创业青年的致富路',
    excerpt: '大学毕业后，李明选择回到家乡刘胡兰村创业，创办了农产品电商平台，帮助村民销售农产品，年销售额突破500万元。',
    author: '记者 张华',
    date: '2025-04-25',
    image: '/image/rural_revitalization/story1.jpg'
  },
  {
    title: '保贤村的产业振兴之路',
    excerpt: '保贤村通过发展特色种植业和乡村旅游，实现了产业振兴，村集体经济收入从几万元增长到200多万元。',
    author: '记者 李强',
    date: '2025-04-20',
    image: '/image/rural_revitalization/story2.jpg'
  },
  {
    title: '贯家堡村的文化振兴实践',
    excerpt: '贯家堡村深入挖掘传统文化资源，保护古建筑，发展特色文化产业，走出了一条文化振兴的特色之路。',
    author: '记者 王芳',
    date: '2025-04-15',
    image: '/image/rural_revitalization/story3.jpg'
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

/* 振兴战略 */
.strategy-banner {
  display: flex;
  gap: 30px;
  margin-bottom: 40px;
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.banner-content {
  flex: 1;
  padding: 30px;
}

.banner-title {
  font-size: 24px;
  color: #0e5bae;
  margin: 0 0 20px 0;
}

.banner-desc {
  font-size: 16px;
  color: #333;
  line-height: 1.6;
  margin: 0;
}

.banner-image {
  flex: 1;
  max-width: 50%;
}

.banner-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

/* 五大振兴 */
.five-revitalization {
  margin-bottom: 40px;
}

.section-title {
  font-size: 22px;
  color: #0e5bae;
  margin: 0 0 20px 0;
  padding-bottom: 10px;
  border-bottom: 2px solid #0e5bae;
}

.revitalization-tabs {
  display: flex;
  margin-bottom: 20px;
  background-color: #f5f5f5;
  border-radius: 4px;
  overflow: hidden;
}

.tab-item {
  flex: 1;
  text-align: center;
  padding: 15px 0;
  font-size: 16px;
  cursor: pointer;
  transition: background-color 0.3s, color 0.3s;
}

.tab-item:hover {
  background-color: #e6f0fa;
}

.tab-item.active {
  background-color: #0e5bae;
  color: #fff;
}

.tab-content {
  display: flex;
  gap: 30px;
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.tab-image {
  flex: 1;
  max-width: 40%;
}

.tab-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.tab-info {
  flex: 1;
  padding: 30px;
}

.tab-title {
  font-size: 20px;
  color: #0e5bae;
  margin: 0 0 15px 0;
}

.tab-desc {
  font-size: 16px;
  color: #333;
  line-height: 1.6;
  margin: 0 0 20px 0;
}

.tab-measures, .tab-achievements {
  margin-bottom: 20px;
}

.tab-measures h4, .tab-achievements h4 {
  font-size: 16px;
  color: #333;
  margin: 0 0 10px 0;
}

.measures-list {
  padding-left: 20px;
  margin: 0;
}

.measures-list li {
  margin-bottom: 5px;
  color: #333;
}

.tab-achievements p {
  font-size: 14px;
  color: #333;
  line-height: 1.6;
  margin: 0;
}

/* 示范项目 */
.projects-section {
  margin-bottom: 40px;
}

.projects-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
}

.project-card {
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  overflow: hidden;
  transition: transform 0.3s, box-shadow 0.3s;
}

.project-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.15);
}

.project-image {
  height: 200px;
}

.project-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.project-content {
  padding: 20px;
}

.project-title {
  font-size: 18px;
  color: #333;
  margin: 0 0 10px 0;
}

.project-desc {
  font-size: 14px;
  color: #666;
  margin: 0 0 15px 0;
  line-height: 1.5;
}

.project-meta {
  display: flex;
  justify-content: space-between;
  font-size: 14px;
  color: #999;
  margin-bottom: 15px;
}

.project-more {
  display: inline-block;
  color: #0e5bae;
  text-decoration: none;
  font-size: 14px;
}

.project-more:hover {
  text-decoration: underline;
}

/* 政策解读 */
.policy-section {
  margin-bottom: 40px;
}

.policy-list {
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.policy-item {
  display: flex;
  padding: 20px;
  border-bottom: 1px solid #eee;
}

.policy-item:last-child {
  border-bottom: none;
}

.policy-icon {
  font-size: 24px;
  color: #0e5bae;
  margin-right: 20px;
}

.icon-policy::before {
  content: "📋";
}

.policy-content {
  flex: 1;
}

.policy-title {
  font-size: 18px;
  color: #333;
  margin: 0 0 10px 0;
}

.policy-desc {
  font-size: 14px;
  color: #666;
  margin: 0 0 10px 0;
  line-height: 1.5;
}

.policy-meta {
  display: flex;
  justify-content: space-between;
  font-size: 14px;
}

.policy-date {
  color: #999;
}

.policy-more {
  color: #0e5bae;
  text-decoration: none;
}

.policy-more:hover {
  text-decoration: underline;
}

/* 振兴故事 */
.stories-section {
  margin-bottom: 40px;
}

.stories-slider {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
}

.story-card {
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  overflow: hidden;
  transition: transform 0.3s, box-shadow 0.3s;
}

.story-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.15);
}

.story-image {
  height: 180px;
}

.story-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.story-content {
  padding: 15px;
}

.story-title {
  font-size: 18px;
  color: #333;
  margin: 0 0 10px 0;
}

.story-excerpt {
  font-size: 14px;
  color: #666;
  margin: 0 0 10px 0;
  line-height: 1.5;
}

.story-meta {
  display: flex;
  justify-content: space-between;
  font-size: 14px;
  color: #999;
  margin-bottom: 10px;
}

.story-more {
  display: inline-block;
  color: #0e5bae;
  text-decoration: none;
  font-size: 14px;
}

.story-more:hover {
  text-decoration: underline;
}

/* 响应式设计 */
@media (max-width: 992px) {
  .strategy-banner, .tab-content {
    flex-direction: column;
  }
  
  .banner-image, .tab-image {
    max-width: 100%;
  }
  
  .projects-grid {
    grid-template-columns: 1fr;
  }
  
  .stories-slider {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .revitalization-tabs {
    flex-wrap: wrap;
  }
  
  .tab-item {
    width: 50%;
  }
  
  .stories-slider {
    grid-template-columns: 1fr;
  }
}
</style>