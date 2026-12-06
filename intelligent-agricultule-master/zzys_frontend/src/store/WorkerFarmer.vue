<template>
<div>
  <!-- 面包屑导航 -->
  <div class="breadcrumb-container">
    <div class="container">
      <div class="breadcrumb">
        <span>首页</span>
        <span class="separator">></span>
        <span>工农服务</span>
      </div>
    </div>
  </div>

  <!-- 主要内容区域 -->
  <main class="main-content">
    <div class="container">
      <div class="page-header">
        <h1 class="page-title">工农服务</h1>
        <div class="page-desc">为工人和农民提供便捷高效的政务服务</div>
      </div>

      <!-- 服务分类 -->
      <div class="service-categories">
        <div 
          v-for="(category, index) in categories" 
          :key="index" 
          class="category-item"
          :class="{ active: activeCategory === index }"
          @click="activeCategory = index"
        >
          <div class="category-icon">
            <i :class="category.icon"></i>
          </div>
          <div class="category-name">{{ category.name }}</div>
        </div>
      </div>

      <!-- 服务列表 -->
      <div class="service-list">
        <div 
          v-for="(service, index) in filteredServices" 
          :key="index" 
          class="service-card"
        >
          <div class="service-icon">
            <i :class="service.icon"></i>
          </div>
          <div class="service-content">
            <h3 class="service-title">{{ service.title }}</h3>
            <p class="service-desc">{{ service.description }}</p>
            <div class="service-meta">
              <span class="service-department">{{ service.department }}</span>
              <span class="service-time">办理时限: {{ service.time }}</span>
            </div>
            <div class="service-actions">
              <a href="#" class="service-guide">办事指南</a>
              <a href="#" class="service-online">在线办理</a>
            </div>
          </div>
        </div>
      </div>

      <!-- 服务指南 -->
      <div class="guide-section">
        <h2 class="section-title">办事指南</h2>
        <div class="guide-steps">
          <div class="step-item">
            <div class="step-number">1</div>
            <div class="step-content">
              <h3 class="step-title">准备材料</h3>
              <p class="step-desc">根据办事指南准备相关证件和材料</p>
            </div>
          </div>
          <div class="step-item">
            <div class="step-number">2</div>
            <div class="step-content">
              <h3 class="step-title">在线预约</h3>
              <p class="step-desc">通过网站或微信公众号进行预约</p>
            </div>
          </div>
          <div class="step-item">
            <div class="step-number">3</div>
            <div class="step-content">
              <h3 class="step-title">窗口办理</h3>
              <p class="step-desc">按预约时间到窗口办理或直接在线提交</p>
            </div>
          </div>
          <div class="step-item">
            <div class="step-number">4</div>
            <div class="step-content">
              <h3 class="step-title">结果领取</h3>
              <p class="step-desc">现场领取或邮寄送达办理结果</p>
            </div>
          </div>
        </div>
      </div>

      <!-- 服务网点 -->
      <div class="service-locations">
        <h2 class="section-title">服务网点</h2>
        <div class="location-list">
          <div class="location-item" v-for="(location, index) in locations" :key="index">
            <div class="location-icon">
              <i class="icon-location"></i>
            </div>
            <div class="location-content">
              <h3 class="location-name">{{ location.name }}</h3>
              <p class="location-address">地址：{{ location.address }}</p>
              <p class="location-phone">电话：{{ location.phone }}</p>
              <p class="location-time">工作时间：{{ location.workTime }}</p>
            </div>
          </div>
        </div>
      </div>

      <!-- 常见问题 -->
      <div class="faq-section">
        <h2 class="section-title">常见问题</h2>
        <div class="faq-list">
          <div 
            v-for="(faq, index) in faqs" 
            :key="index" 
            class="faq-item"
            :class="{ active: activeFaq === index }"
          >
            <div class="faq-question" @click="toggleFaq(index)">
              <span class="question-text">{{ faq.question }}</span>
              <i class="icon-arrow" :class="{ 'icon-arrow-down': activeFaq !== index }"></i>
            </div>
            <div class="faq-answer" v-show="activeFaq === index">
              {{ faq.answer }}
            </div>
          </div>
        </div>
      </div>
    </div>
  </main>
</div>
</template>

<script setup>
import { ref, computed } from 'vue';

// 当前选中的服务分类
const activeCategory = ref(0);

// 当前展开的FAQ
const activeFaq = ref(null);

// 服务分类
const categories = ref([
{ name: '全部服务', icon: 'icon-all' },
{ name: '农业服务', icon: 'icon-agriculture' },
{ name: '社会保障', icon: 'icon-security' },
{ name: '就业创业', icon: 'icon-job' },
{ name: '证件办理', icon: 'icon-certificate' },
{ name: '医疗卫生', icon: 'icon-medical' }
]);

// 服务列表
const services = ref([
{
  title: '农业补贴申请',
  description: '为符合条件的农户提供各类农业补贴申请服务',
  department: '农业农村局',
  time: '5个工作日',
  category: 1,
  icon: 'icon-subsidy'
},
{
  title: '农村宅基地审批',
  description: '办理农村宅基地使用权申请、审批和变更',
  department: '自然资源局',
  time: '15个工作日',
  category: 1,
  icon: 'icon-land'
},
{
  title: '农业技术咨询',
  description: '提供农业生产技术咨询和指导服务',
  department: '农业农村局',
  time: '即时',
  category: 1,
  icon: 'icon-tech'
},
{
  title: '社会保险参保登记',
  description: '办理城乡居民社会保险参保登记手续',
  department: '人社局',
  time: '1个工作日',
  category: 2,
  icon: 'icon-insurance'
},
{
  title: '养老保险待遇领取',
  description: '办理城乡居民养老保险待遇申领手续',
  department: '人社局',
  time: '5个工作日',
  category: 2,
  icon: 'icon-pension'
},
{
  title: '就业创业培训',
  description: '提供就业技能培训和创业指导服务',
  department: '人社局',
  time: '根据培训安排',
  category: 3,
  icon: 'icon-training'
},
{
  title: '创业贷款申请',
  description: '为符合条件的创业人员提供贷款申请服务',
  department: '人社局',
  time: '10个工作日',
  category: 3,
  icon: 'icon-loan'
},
{
  title: '身份证办理',
  description: '办理居民身份证申领、换领、补领手续',
  department: '公安局',
  time: '15个工作日',
  category: 4,
  icon: 'icon-id'
},
{
  title: '户口簿办理',
  description: '办理户口簿申领、变更、注销等手续',
  department: '公安局',
  time: '3个工作日',
  category: 4,
  icon: 'icon-household'
},
{
  title: '医疗保险报销',
  description: '办理城乡居民医疗保险报销手续',
  department: '医保局',
  time: '7个工作日',
  category: 5,
  icon: 'icon-medical-insurance'
},
{
  title: '计划免疫接种',
  description: '提供儿童计划免疫接种服务',
  department: '卫健局',
  time: '即时',
  category: 5,
  icon: 'icon-vaccine'
}
]);

// 根据选中的分类过滤服务
const filteredServices = computed(() => {
if (activeCategory.value === 0) {
  return services.value;
} else {
  return services.value.filter(service => service.category === activeCategory.value);
}
});

// 服务网点
const locations = ref([
{
  name: '下曲镇政务服务中心',
  address: '下曲镇政府大楼一楼',
  phone: '0358-1234567',
  workTime: '周一至周五 9:00-17:00'
},
{
  name: '刘胡兰村便民服务站',
  address: '刘胡兰村委会办公楼',
  phone: '0358-1234568',
  workTime: '周一至周五 9:00-16:00'
},
{
  name: '保贤村便民服务站',
  address: '保贤村委会办公楼',
  phone: '0358-1234569',
  workTime: '周一至周五 9:00-16:00'
}
]);

// 常见问题
const faqs = ref([
{
  question: '如何申请农业补贴？',
  answer: '申请农业补贴需准备身份证、户口本、土地承包合同等材料，到镇政务服务中心或村便民服务站提交申请。具体补贴项目和标准可咨询农业农村局。'
},
{
  question: '社会保险缴费标准是多少？',
  answer: '城乡居民社会保险缴费标准分为多个档次，最低档次为每年200元，最高档次为每年2000元。参保人可根据自身经济条件选择缴费档次，缴费档次越高，将来领取的养老金也越多。'
},
{
  question: '如何办理创业贷款？',
  answer: '申请创业贷款需提供身份证、户口本、营业执照、创业计划书等材料，到镇政务服务中心人社窗口提交申请。贷款额度最高可达10万元，贷款期限最长3年，符合条件的可享受贴息政策。'
},
{
  question: '医疗保险报销比例是多少？',
  answer: '城乡居民医疗保险报销比例根据医疗机构级别和医疗费用金额有所不同。一般来说，在镇卫生院就医报销比例为70%，在县医院就医报销比例为60%，在市级以上医院就医报销比例为50%。具体报销政策可咨询医保局。'
}
]);

// 切换FAQ展开状态
const toggleFaq = (index) => {
if (activeFaq.value === index) {
  activeFaq.value = null;
} else {
  activeFaq.value = index;
}
};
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

/* 服务分类 */
.service-categories {
display: flex;
justify-content: space-between;
margin-bottom: 30px;
background-color: #fff;
border-radius: 8px;
box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
padding: 15px;
}

.category-item {
text-align: center;
cursor: pointer;
padding: 15px 10px;
border-radius: 4px;
transition: background-color 0.3s;
}

.category-item:hover {
background-color: #f5f5f5;
}

.category-item.active {
background-color: #0e5bae;
color: #fff;
}

.category-icon {
font-size: 24px;
margin-bottom: 10px;
}

.category-name {
font-size: 16px;
}

/* 图标样式 */
.icon-all::before {
content: "🔍";
}

.icon-agriculture::before {
content: "🌾";
}

.icon-security::before {
content: "🛡️";
}

.icon-job::before {
content: "💼";
}

.icon-certificate::before {
content: "📄";
}

.icon-medical::before {
content: "🏥";
}

.icon-subsidy::before {
content: "💰";
}

.icon-land::before {
content: "🏡";
}

.icon-tech::before {
content: "🔧";
}

.icon-insurance::before {
content: "📊";
}

.icon-pension::before {
content: "👵";
}

.icon-training::before {
content: "📚";
}

.icon-loan::before {
content: "💳";
}

.icon-id::before {
content: "🪪";
}

.icon-household::before {
content: "📑";
}

.icon-medical-insurance::before {
content: "💉";
}

.icon-vaccine::before {
content: "💊";
}

.icon-location::before {
content: "📍";
}

.icon-arrow::before {
content: "▲";
}

.icon-arrow-down::before {
content: "▼";
}

/* 服务列表 */
.service-list {
margin-bottom: 40px;
}

.service-card {
display: flex;
background-color: #fff;
border-radius: 8px;
box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
padding: 20px;
margin-bottom: 20px;
transition: transform 0.3s, box-shadow 0.3s;
}

.service-card:hover {
transform: translateY(-5px);
box-shadow: 0 5px 15px rgba(0, 0, 0, 0.15);
}

.service-icon {
font-size: 36px;
color: #0e5bae;
margin-right: 20px;
display: flex;
align-items: center;
}

.service-content {
flex: 1;
}

.service-title {
font-size: 18px;
color: #333;
margin: 0 0 10px 0;
}

.service-desc {
font-size: 14px;
color: #666;
margin: 0 0 15px 0;
}

.service-meta {
display: flex;
justify-content: space-between;
margin-bottom: 15px;
font-size: 14px;
color: #999;
}

.service-actions {
display: flex;
gap: 15px;
}

.service-guide, .service-online {
display: inline-block;
padding: 8px 15px;
border-radius: 4px;
text-decoration: none;
font-size: 14px;
transition: background-color 0.3s;
}

.service-guide {
background-color: #f5f5f5;
color: #666;
border: 1px solid #ddd;
}

.service-guide:hover {
background-color: #e5e5e5;
}

.service-online {
background-color: #0e5bae;
color: #fff;
}

.service-online:hover {
background-color: #0a4a8e;
}

/* 服务指南 */
.guide-section {
margin-bottom: 40px;
}

.section-title {
font-size: 22px;
color: #0e5bae;
margin: 0 0 20px 0;
padding-bottom: 10px;
border-bottom: 2px solid #0e5bae;
}

.guide-steps {
display: flex;
justify-content: space-between;
}

.step-item {
flex: 1;
text-align: center;
position: relative;
}

.step-item:not(:last-child)::after {
content: "";
position: absolute;
top: 30px;
right: -30px;
width: 60px;
height: 2px;
background-color: #ddd;
}

.step-number {
width: 60px;
height: 60px;
border-radius: 50%;
background-color: #0e5bae;
color: #fff;
font-size: 24px;
font-weight: bold;
display: flex;
justify-content: center;
align-items: center;
margin: 0 auto 15px;
}

.step-title {
font-size: 18px;
color: #333;
margin: 0 0 10px 0;
}

.step-desc {
font-size: 14px;
color: #666;
margin: 0;
}

/* 服务网点 */
.service-locations {
margin-bottom: 40px;
}

.location-list {
display: grid;
grid-template-columns: repeat(3, 1fr);
gap: 20px;
}

.location-item {
background-color: #fff;
border-radius: 8px;
box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
padding: 20px;
transition: transform 0.3s, box-shadow 0.3s;
}

.location-item:hover {
transform: translateY(-5px);
box-shadow: 0 5px 15px rgba(0, 0, 0, 0.15);
}

.location-icon {
font-size: 24px;
color: #0e5bae;
margin-bottom: 15px;
}

.location-name {
font-size: 18px;
color: #333;
margin: 0 0 10px 0;
}

.location-address, .location-phone, .location-time {
font-size: 14px;
color: #666;
margin: 0 0 5px 0;
}

/* 常见问题 */
.faq-section {
margin-bottom: 40px;
}

.faq-list {
background-color: #fff;
border-radius: 8px;
box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
overflow: hidden;
}

.faq-item {
border-bottom: 1px solid #eee;
}

.faq-item:last-child {
border-bottom: none;
}

.faq-question {
padding: 15px 20px;
display: flex;
justify-content: space-between;
align-items: center;
cursor: pointer;
transition: background-color 0.3s;
}

.faq-question:hover {
background-color: #f5f5f5;
}

.question-text {
font-size: 16px;
color: #333;
font-weight: bold;
}

.faq-answer {
padding: 0 20px 15px;
font-size: 14px;
color: #666;
line-height: 1.6;
}

/* 响应式设计 */
@media (max-width: 992px) {
.service-categories {
  flex-wrap: wrap;
}

.category-item {
  width: 33.33%;
}

.guide-steps {
  flex-direction: column;
  gap: 30px;
}

.step-item:not(:last-child)::after {
  display: none;
}

.location-list {
  grid-template-columns: repeat(2, 1fr);
}
}

@media (max-width: 768px) {
.category-item {
  width: 50%;
}

.service-card {
  flex-direction: column;
}

.service-icon {
  margin-right: 0;
  margin-bottom: 15px;
}

.service-meta {
  flex-direction: column;
  gap: 5px;
}

.location-list {
  grid-template-columns: 1fr;
}
}
</style>