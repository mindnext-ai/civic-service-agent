<template>
  <div class="features-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <h2 class="page-title">下曲镇特色亮点</h2>
      <p class="page-subtitle">独特魅力与特色产业展示</p>
    </div>

    <!-- 核心特色卡片 -->
    <div class="stats-grid">
      <div class="stat-card primary">
        <div class="stat-icon">
          <Wheat class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ agriculturalOutput.toLocaleString() }}</div>
          <div class="stat-label">农业总产值 (万元)</div>
          <div class="stat-change positive">
            <TrendingUp class="trend-icon" />
            较去年增长 {{ agriculturalGrowth }}%
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">
          <Factory class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ enterprises }}</div>
          <div class="stat-label">特色企业</div>
          <div class="stat-change">
            其中规模以上 {{ largeEnterprises }} 家
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">
          <Users class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ employmentRate }}%</div>
          <div class="stat-label">就业率</div>
          <div class="stat-change positive">
            新增就业岗位 {{ newJobs }} 个
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">
          <Award class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ brands }}</div>
          <div class="stat-label">知名品牌</div>
          <div class="stat-change">
            获得各级认证
          </div>
        </div>
      </div>
    </div>

    <!-- 详细特色展示 -->
    <div class="detail-sections">
      <!-- 特色农业 -->
      <div class="detail-section">
        <div class="section-header">
          <h3 class="section-title">
            <Sprout class="section-icon" />
            特色农业产业
          </h3>
        </div>
        <div class="section-content">
          <div class="agriculture-container">
            <!-- 主导产业 -->
            <div class="leading-industries">
              <h4 class="subsection-title">主导农业产业</h4>
              <div class="industries-grid">
                <div v-for="(industry, index) in leadingIndustries" :key="index" class="industry-card">
                  <div class="industry-header">
                    <div class="industry-icon-container">
                      <component :is="industry.icon" class="industry-icon" />
                    </div>
                    <div class="industry-info">
                      <div class="industry-name">{{ industry.name }}</div>
                      <div class="industry-scale">种植面积 {{ industry.area }}km²</div>
                    </div>
                    <div class="industry-status" :class="industry.status">
                      {{ getIndustryStatusText(industry.status) }}
                    </div>
                  </div>
                  <div class="industry-description">{{ industry.description }}</div>
                  <div class="industry-stats">
                    <div class="stat-item">
                      <span class="stat-label">年产量：</span>
                      <span class="stat-value">{{ industry.output.toLocaleString() }}吨</span>
                    </div>
                    <div class="stat-item">
                      <span class="stat-label">产值：</span>
                      <span class="stat-value">{{ industry.value.toLocaleString() }}万元</span>
                    </div>
                    <div class="stat-item">
                      <span class="stat-label">带动农户：</span>
                      <span class="stat-value">{{ industry.farmers.toLocaleString() }}户</span>
                    </div>
                  </div>
                  <div class="industry-features">
                    <div v-for="(feature, featureIndex) in industry.features" :key="featureIndex" class="feature-tag">
                      {{ feature }}
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 农产品品牌 -->
            <div class="agricultural-brands">
              <h4 class="subsection-title">农产品品牌</h4>
              <div class="brands-showcase">
                <div v-for="(brand, index) in agriculturalBrands" :key="index" class="brand-card">
                  <div class="brand-logo">
                    <component :is="brand.icon" class="brand-icon" />
                  </div>
                  <div class="brand-content">
                    <div class="brand-name">{{ brand.name }}</div>
                    <div class="brand-category">{{ brand.category }}</div>
                    <div class="brand-description">{{ brand.description }}</div>
                  </div>
                  <div class="brand-achievements">
                    <div v-for="(achievement, achIndex) in brand.achievements" :key="achIndex" class="achievement-item">
                      <Award class="achievement-icon" />
                      <span>{{ achievement }}</span>
                    </div>
                  </div>
                  <div class="brand-metrics">
                    <div class="metric-item">
                      <span class="metric-label">年销售额：</span>
                      <span class="metric-value">{{ brand.sales.toLocaleString() }}万元</span>
                    </div>
                    <div class="metric-item">
                      <span class="metric-label">市场覆盖：</span>
                      <span class="metric-value">{{ brand.coverage }}</span>
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 现代农业技术 -->
            <div class="modern-agriculture">
              <h4 class="subsection-title">现代农业技术应用</h4>
              <div class="technology-grid">
                <div v-for="(tech, index) in modernTechnologies" :key="index" class="tech-item">
                  <div class="tech-icon-container">
                    <component :is="tech.icon" class="tech-icon" />
                  </div>
                  <div class="tech-content">
                    <div class="tech-name">{{ tech.name }}</div>
                    <div class="tech-description">{{ tech.description }}</div>
                    <div class="tech-benefits">
                      <div v-for="(benefit, benefitIndex) in tech.benefits" :key="benefitIndex" class="benefit-item">
                        <CheckCircle class="benefit-icon" />
                        <span>{{ benefit }}</span>
                      </div>
                    </div>
                  </div>
                  <div class="tech-progress">
                    <div class="progress-label">应用覆盖率</div>
                    <div class="progress-bar">
                      <div class="progress-fill" :style="{ width: tech.coverage + '%' }"></div>
                    </div>
                    <div class="progress-text">{{ tech.coverage }}%</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 特色工业 -->
      <div class="detail-section">
        <div class="section-header">
          <h3 class="section-title">
            <Cog class="section-icon" />
            特色工业发展
          </h3>
        </div>
        <div class="section-content">
          <div class="industry-container">
            <!-- 主要工业门类 -->
            <div class="industrial-sectors">
              <h4 class="subsection-title">主要工业门类</h4>
              <div class="sectors-grid">
                <div v-for="(sector, index) in industrialSectors" :key="index" class="sector-card">
                  <div class="sector-header">
                    <component :is="sector.icon" class="sector-icon" />
                    <div class="sector-info">
                      <div class="sector-name">{{ sector.name }}</div>
                      <div class="sector-scale">{{ sector.scale }}</div>
                    </div>
                  </div>
                  <div class="sector-description">{{ sector.description }}</div>
                  <div class="sector-companies">
                    <div class="companies-title">代表企业：</div>
                    <div class="companies-list">
                      <div v-for="(company, companyIndex) in sector.companies" :key="companyIndex" class="company-tag">
                        {{ company }}
                      </div>
                    </div>
                  </div>
                  <div class="sector-stats">
                    <div class="sector-stat">
                      <span class="stat-label">产值：</span>
                      <span class="stat-value">{{ sector.output.toLocaleString() }}万元</span>
                    </div>
                    <div class="sector-stat">
                      <span class="stat-label">就业：</span>
                      <span class="stat-value">{{ sector.employment.toLocaleString() }}人</span>
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 工业园区 -->
            <div class="industrial-parks">
              <h4 class="subsection-title">工业园区建设</h4>
              <div class="parks-container">
                <div v-for="(park, index) in industrialParks" :key="index" class="park-card">
                  <div class="park-header">
                    <div class="park-name">{{ park.name }}</div>
                    <div class="park-level" :class="park.level">{{ getParkLevelText(park.level) }}</div>
                  </div>
                  <div class="park-overview">
                    <div class="overview-item">
                      <MapPin class="overview-icon" />
                      <span>占地面积：{{ park.area }}km²</span>
                    </div>
                    <div class="overview-item">
                      <Building class="overview-icon" />
                      <span>入驻企业：{{ park.companies }}家</span>
                    </div>
                    <div class="overview-item">
                      <Users class="overview-icon" />
                      <span>从业人员：{{ park.employees.toLocaleString() }}人</span>
                    </div>
                  </div>
                  <div class="park-description">{{ park.description }}</div>
                  <div class="park-features">
                    <div class="features-title">园区特色：</div>
                    <div class="features-list">
                      <div v-for="(feature, featureIndex) in park.features" :key="featureIndex" class="park-feature">
                        <Star class="feature-icon" />
                        <span>{{ feature }}</span>
                      </div>
                    </div>
                  </div>
                  <div class="park-development">
                    <div class="development-title">发展规划</div>
                    <div class="development-goals">
                      <div v-for="(goal, goalIndex) in park.goals" :key="goalIndex" class="goal-item">
                        <Target class="goal-icon" />
                        <span>{{ goal }}</span>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 特色服务业 -->
      <div class="detail-section">
        <div class="section-header">
          <h3 class="section-title">
            <Store class="section-icon" />
            特色服务业
          </h3>
        </div>
        <div class="section-content">
          <div class="service-container">
            <!-- 旅游服务 -->
            <div class="tourism-service">
              <h4 class="subsection-title">旅游服务业</h4>
              <div class="tourism-stats">
                <div class="tourism-overview">
                  <div class="overview-card">
                    <div class="overview-icon">
                      <Camera class="icon-large" />
                    </div>
                    <div class="overview-content">
                      <div class="overview-number">{{ annualTourists.toLocaleString() }}</div>
                      <div class="overview-label">年接待游客 (万人次)</div>
                      <div class="overview-growth">
                        <TrendingUp class="growth-icon" />
                        <span>同比增长 {{ touristGrowth }}%</span>
                      </div>
                    </div>
                  </div>
                  <div class="overview-card">
                    <div class="overview-icon">
                      <DollarSign class="icon-large" />
                    </div>
                    <div class="overview-content">
                      <div class="overview-number">{{ tourismRevenue.toLocaleString() }}</div>
                      <div class="overview-label">旅游收入 (万元)</div>
                      <div class="overview-growth">
                        <TrendingUp class="growth-icon" />
                        <span>带动就业 {{ tourismJobs }} 人</span>
                      </div>
                    </div>
                  </div>
                </div>
                <div class="tourism-services">
                  <div v-for="(service, index) in tourismServices" :key="index" class="service-item">
                    <component :is="service.icon" class="service-icon" />
                    <div class="service-info">
                      <div class="service-name">{{ service.name }}</div>
                      <div class="service-count">{{ service.count }}{{ service.unit }}</div>
                      <div class="service-description">{{ service.description }}</div>
                    </div>
                    <div class="service-quality" :class="service.quality">
                      {{ getQualityText(service.quality) }}
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 电商物流 -->
            <div class="ecommerce-logistics">
              <h4 class="subsection-title">电商物流服务</h4>
              <div class="ecommerce-grid">
                <div v-for="(platform, index) in ecommercePlatforms" :key="index" class="platform-card">
                  <div class="platform-header">
                    <component :is="platform.icon" class="platform-icon" />
                    <div class="platform-info">
                      <div class="platform-name">{{ platform.name }}</div>
                      <div class="platform-type">{{ platform.type }}</div>
                    </div>
                    <div class="platform-status" :class="platform.status">
                      {{ getPlatformStatusText(platform.status) }}
                    </div>
                  </div>
                  <div class="platform-metrics">
                    <div class="metric-row">
                      <div class="metric-item">
                        <span class="metric-label">年交易额：</span>
                        <span class="metric-value">{{ platform.volume.toLocaleString() }}万元</span>
                      </div>
                      <div class="metric-item">
                        <span class="metric-label">商户数量：</span>
                        <span class="metric-value">{{ platform.merchants }}家</span>
                      </div>
                    </div>
                    <div class="metric-row">
                      <div class="metric-item">
                        <span class="metric-label">覆盖范围：</span>
                        <span class="metric-value">{{ platform.coverage }}</span>
                      </div>
                      <div class="metric-item">
                        <span class="metric-label">日均订单：</span>
                        <span class="metric-value">{{ platform.orders }}单</span>
                      </div>
                    </div>
                  </div>
                  <div class="platform-features">
                    <div v-for="(feature, featureIndex) in platform.features" :key="featureIndex" class="platform-feature">
                      <CheckCircle class="feature-check" />
                      <span>{{ feature }}</span>
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 金融服务 -->
            <div class="financial-services">
              <h4 class="subsection-title">金融服务体系</h4>
              <div class="financial-institutions">
                <div v-for="(institution, index) in financialInstitutions" :key="index" class="institution-card">
                  <div class="institution-header">
                    <component :is="institution.icon" class="institution-icon" />
                    <div class="institution-name">{{ institution.name }}</div>
                    <div class="institution-type">{{ institution.type }}</div>
                  </div>
                  <div class="institution-services">
                    <div class="services-title">主要服务：</div>
                    <div class="services-list">
                      <div v-for="(service, serviceIndex) in institution.services" :key="serviceIndex" class="service-tag">
                        {{ service }}
                      </div>
                    </div>
                  </div>
                  <div class="institution-stats">
                    <div class="stat-row">
                      <div class="stat-item">
                        <span class="stat-label">服务企业：</span>
                        <span class="stat-value">{{ institution.enterprises }}家</span>
                      </div>
                      <div class="stat-item">
                        <span class="stat-label">贷款余额：</span>
                        <span class="stat-value">{{ institution.loans.toLocaleString() }}万元</span>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 创新创业 -->
      <div class="detail-section">
        <div class="section-header">
          <h3 class="section-title">
            <Lightbulb class="section-icon" />
            创新创业环境
          </h3>
        </div>
        <div class="section-content">
          <div class="innovation-container">
            <!-- 创新平台 -->
            <div class="innovation-platforms">
              <h4 class="subsection-title">创新创业平台</h4>
              <div class="platforms-grid">
                <div v-for="(platform, index) in innovationPlatforms" :key="index" class="innovation-platform">
                  <div class="platform-visual">
                    <component :is="platform.icon" class="platform-visual-icon" />
                    <div class="platform-level" :class="platform.level">{{ platform.levelText }}</div>
                  </div>
                  <div class="platform-content">
                    <div class="platform-name">{{ platform.name }}</div>
                    <div class="platform-description">{{ platform.description }}</div>
                    <div class="platform-achievements">
                      <div class="achievement-stats">
                        <div class="achievement-stat">
                          <span class="stat-number">{{ platform.projects }}</span>
                          <span class="stat-label">在孵项目</span>
                        </div>
                        <div class="achievement-stat">
                          <span class="stat-number">{{ platform.graduates }}</span>
                          <span class="stat-label">毕业企业</span>
                        </div>
                        <div class="achievement-stat">
                          <span class="stat-number">{{ platform.investment.toLocaleString() }}</span>
                          <span class="stat-label">投资额(万元)</span>
                        </div>
                      </div>
                    </div>
                    <div class="platform-services">
                      <div class="services-title">提供服务：</div>
                      <div class="services-tags">
                        <div v-for="(service, serviceIndex) in platform.services" :key="serviceIndex" class="service-tag">
                          {{ service }}
                        </div>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 人才政策 -->
            <div class="talent-policies">
              <h4 class="subsection-title">人才引进政策</h4>
              <div class="policies-container">
                <div v-for="(policy, index) in talentPolicies" :key="index" class="policy-card">
                  <div class="policy-header">
                    <component :is="policy.icon" class="policy-icon" />
                    <div class="policy-title">{{ policy.title }}</div>
                    <div class="policy-category" :class="policy.category">{{ policy.categoryText }}</div>
                  </div>
                  <div class="policy-content">
                    <div class="policy-description">{{ policy.description }}</div>
                    <div class="policy-benefits">
                      <div class="benefits-title">政策优惠：</div>
                      <div class="benefits-list">
                        <div v-for="(benefit, benefitIndex) in policy.benefits" :key="benefitIndex" class="benefit-item">
                          <Gift class="benefit-icon" />
                          <span>{{ benefit }}</span>
                        </div>
                      </div>
                    </div>
                    <div class="policy-conditions">
                      <div class="conditions-title">申请条件：</div>
                      <div class="conditions-list">
                        <div v-for="(condition, conditionIndex) in policy.conditions" :key="conditionIndex" class="condition-item">
                          <CheckCircle class="condition-icon" />
                          <span>{{ condition }}</span>
                        </div>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 成功案例 -->
            <div class="success-cases">
              <h4 class="subsection-title">创业成功案例</h4>
              <div class="cases-timeline">
                <div v-for="(case_item, index) in successCases" :key="index" class="case-item">
                  <div class="case-timeline">
                    <div class="timeline-dot" :style="{ backgroundColor: case_item.color }"></div>
                    <div class="timeline-line" v-if="index < successCases.length - 1"></div>
                  </div>
                  <div class="case-content">
                    <div class="case-header">
                      <div class="case-company">{{ case_item.company }}</div>
                      <div class="case-industry">{{ case_item.industry }}</div>
                      <div class="case-year">{{ case_item.year }}年成立</div>
                    </div>
                    <div class="case-description">{{ case_item.description }}</div>
                    <div class="case-achievements">
                      <div class="achievement-grid">
                        <div class="achievement-item">
                          <span class="achievement-label">年产值：</span>
                          <span class="achievement-value">{{ case_item.revenue.toLocaleString() }}万元</span>
                        </div>
                        <div class="achievement-item">
                          <span class="achievement-label">员工数：</span>
                          <span class="achievement-value">{{ case_item.employees }}人</span>
                        </div>
                        <div class="achievement-item">
                          <span class="achievement-label">专利数：</span>
                          <span class="achievement-value">{{ case_item.patents }}项</span>
                        </div>
                      </div>
                    </div>
                    <div class="case-highlights">
                      <div v-for="(highlight, highlightIndex) in case_item.highlights" :key="highlightIndex" class="highlight-tag">
                        {{ highlight }}
                      </div>
                    </div>
                  </div>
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
import { 
  Wheat, Factory, Users, Award, Sprout, TrendingUp, CheckCircle, Cog,
  Store, Camera, DollarSign, Lightbulb, MapPin, Building, Star, Target,
  Gift, Truck, Smartphone, CreditCard, Zap, GraduationCap, Briefcase,
  TreePine, Fish, Apple,
} from 'lucide-vue-next'

// 基础数据
const agriculturalOutput = ref(28500)
const agriculturalGrowth = ref(12.8)
const enterprises = ref(156)
const largeEnterprises = ref(23)
const employmentRate = ref(96.8)
const newJobs = ref(1280)
const brands = ref(18)

// 旅游数据
const annualTourists = ref(85.6)
const touristGrowth = ref(15.2)
const tourismRevenue = ref(12800)
const tourismJobs = ref(2350)

// 主导农业产业
const leadingIndustries = ref([
  {
    name: '优质水稻',
    area: 25.8,
    output: 15680,
    value: 4520,
    farmers: 1850,
    status: 'leading',
    icon: Wheat,
    description: '采用绿色种植技术，打造优质稻米品牌',
    features: ['有机认证', '绿色无公害', '品质优良', '市场认可度高']
  },
  {
    name: '特色果业',
    area: 12.5,
    output: 8900,
    value: 3200,
    farmers: 980,
    status: 'growing',
    icon: Apple,
    description: '发展柑橘、葡萄等特色水果种植',
    features: ['品种优良', '口感独特', '营养丰富', '销路稳定']
  },
  {
    name: '生态渔业',
    area: 3.8,
    output: 2150,
    value: 1800,
    farmers: 420,
    status: 'emerging',
    icon: Fish,
    description: '发展生态养殖，提供优质水产品',
    features: ['生态养殖', '水质优良', '品质保证', '绿色健康']
  },
  {
    name: '林下经济',
    area: 8.2,
    output: 1200,
    value: 2100,
    farmers: 650,
    status: 'potential',
    icon: TreePine,
    description: '利用林地资源发展林下种植养殖',
    features: ['资源丰富', '生态友好', '综合效益', '可持续发展']
  }
])

// 农产品品牌
const agriculturalBrands = ref([
  {
    name: '下曲优米',
    category: '优质大米',
    description: '采用传统工艺与现代技术相结合，品质上乘',
    sales: 2800,
    coverage: '省内外20多个城市',
    icon: Wheat,
    achievements: ['绿色食品认证', '省级名牌产品', '消费者信赖品牌']
  },
  {
    name: '清水河鱼',
    category: '生态水产',
    description: '清水河优质水源养殖，肉质鲜美营养丰富',
    sales: 1500,
    coverage: '周边地区及大中城市',
    icon: Fish,
    achievements: ['无公害产品认证', '地理标志产品', '优质水产品奖']
  },
  {
    name: '南山蜜桔',
    category: '特色水果',
    description: '南山丘陵地带种植，甜度高品质优',
    sales: 1200,
    coverage: '本省及邻近省份',
    icon: Apple,
    achievements: ['有机产品认证', '农产品地理标志', '优质果品奖']
  }
])

// 现代农业技术
const modernTechnologies = ref([
  {
    name: '智能灌溉系统',
    description: '采用物联网技术，实现精准灌溉和水肥一体化',
    coverage: 75,
    icon: Zap,
    benefits: ['节水30%', '提高产量15%', '降低人工成本', '提升作物品质']
  },
  {
    name: '无人机植保',
    description: '利用无人机进行病虫害防治，提高作业效率',
    coverage: 60,
    icon: Smartphone,
    benefits: ['作业效率高', '药剂使用精准', '减少环境污染', '降低作业风险']
  },
  {
    name: '农产品溯源',
    description: '建立从田间到餐桌的全程质量追溯体系',
    coverage: 85,
    icon: CheckCircle,
    benefits: ['质量可追溯', '消费者信任', '品牌价值提升', '市场竞争力强']
  }
])

// 工业门类
const industrialSectors = ref([
  {
    name: '农产品加工业',
    scale: '规模以上企业12家',
    output: 15600,
    employment: 1850,
    icon: Factory,
    description: '以本地农产品为原料，发展精深加工产业',
    companies: ['绿源食品', '丰收米业', '清水河食品']
  },
  {
    name: '机械制造业',
    scale: '规模以上企业8家',
    output: 12800,
    employment: 1420,
    icon: Cog,
    description: '发展农机制造和通用机械制造',
    companies: ['华强机械', '农友设备', '精工制造']
  },
  {
    name: '新材料产业',
    scale: '规模以上企业5家',
    output: 8900,
    employment: 980,
    icon: Zap,
    description: '发展环保新材料和建筑新材料',
    companies: ['新材科技', '绿色建材', '环保材料']
  }
])

// 工业园区
const industrialParks = ref([
  {
    name: '下曲镇工业园区',
    level: 'municipal',
    area: 5.8,
    companies: 45,
    employees: 3200,
    description: '以农产品加工和机械制造为主导的综合性工业园区',
    features: ['基础设施完善', '政策优惠', '服务配套齐全', '环境优美'],
    goals: ['打造百亿产业园区', '引进高新技术企业', '完善产业链条', '提升创新能力']
  },
  {
    name: '创新创业园',
    level: 'county',
    area: 2.3,
    companies: 28,
    employees: 850,
    description: '专注于科技创新和创业孵化的专业园区',
    features: ['创业孵化', '技术支持', '资金扶持', '人才培养'],
    goals: ['建设创新高地', '培育科技企业', '引进高端人才', '促进产业升级']
  }
])

// 旅游服务
const tourismServices = ref([
  {
    name: '星级酒店',
    count: 3,
    unit: '家',
    description: '提供高品质住宿服务',
    quality: 'excellent',
    icon: Building
  },
  {
    name: '特色民宿',
    count: 15,
    unit: '家',
    description: '体验乡村生活的特色住宿',
    quality: 'good',
    icon: Store
  },
  {
    name: '旅游餐厅',
    count: 28,
    unit: '家',
    description: '品尝地方特色美食',
    quality: 'good',
    icon: Store
  },
  {
    name: '旅游商店',
    count: 42,
    unit: '家',
    description: '购买特色旅游商品',
    quality: 'adequate',
    icon: Store
  }
])

// 电商平台
const ecommercePlatforms = ref([
  {
    name: '下曲优品商城',
    type: '本地电商平台',
    volume: 5600,
    merchants: 180,
    coverage: '全省及周边地区',
    orders: 850,
    status: 'thriving',
    icon: Smartphone,
    features: ['本地特产', '品质保证', '快速配送', '售后服务']
  },
  {
    name: '农产品直销平台',
    type: '农产品电商',
    volume: 3200,
    merchants: 120,
    coverage: '省内主要城市',
    orders: 520,
    status: 'growing',
    icon: Truck,
    features: ['产地直销', '新鲜配送', '价格优惠', '质量追溯']
  }
])

// 金融机构
const financialInstitutions = ref([
  {
    name: '农村商业银行',
    type: '地方银行',
    enterprises: 280,
    loans: 15600,
    icon: CreditCard,
    services: ['企业贷款', '个人信贷', '理财服务', '支付结算']
  },
  {
    name: '村镇银行',
    type: '小微银行',
    enterprises: 150,
    loans: 8900,
    icon: Building,
    services: ['小微企业贷款', '农户贷款', '便民服务', '金融咨询']
  },
  {
    name: '融资担保公司',
    type: '担保机构',
    enterprises: 95,
    loans: 5200,
    icon: Award,
    services: ['贷款担保', '融资咨询', '风险评估', '增信服务']
  }
])

// 创新平台
const innovationPlatforms = ref([
  {
    name: '下曲镇创业孵化基地',
    level: 'municipal',
    levelText: '市级',
    projects: 35,
    graduates: 18,
    investment: 2800,
    icon: Lightbulb,
    description: '为创业者提供全方位的创业孵化服务',
    services: ['场地提供', '政策咨询', '资金对接', '技术支持', '市场推广']
  },
  {
    name: '农业科技创新中心',
    level: 'county',
    levelText: '县级',
    projects: 22,
    graduates: 12,
    investment: 1500,
    icon: Sprout,
    description: '专注于农业科技创新和成果转化',
    services: ['技术研发', '成果转化', '人才培养', '产业对接', '示范推广']
  }
])

// 人才政策
const talentPolicies = ref([
  {
    title: '高层次人才引进计划',
    category: 'high-level',
    categoryText: '高层次人才',
    description: '面向海内外引进高层次创新创业人才',
    icon: GraduationCap,
    benefits: ['安家补贴50-200万元', '科研启动资金', '税收优惠政策', '子女入学保障'],
    conditions: ['博士学位或高级职称', '具有创新创业项目', '年龄不超过45岁', '全职工作3年以上']
  },
  {
    title: '青年人才培养工程',
    category: 'youth',
    categoryText: '青年人才',
    description: '培养和扶持本地青年人才创新创业',
    icon: Users,
    benefits: ['创业资金支持', '免费办公场所', '导师指导服务', '优先项目推荐'],
    conditions: ['年龄不超过35岁', '大学本科以上学历', '有创业意愿和能力', '项目符合产业导向']
  },
  {
    title: '技能人才激励政策',
    category: 'skilled',
    categoryText: '技能人才',
    description: '激励和培养各类技能型人才',
    icon: Briefcase,
    benefits: ['技能提升补贴', '岗位津贴', '技能大师工作室', '职业发展通道'],
    conditions: ['具有专业技能证书', '在本地企业工作', '技能水平突出', '愿意传授技能']
  }
])

// 成功案例
const successCases = ref([
  {
    company: '绿源生态农业',
    industry: '现代农业',
    year: 2018,
    revenue: 3200,
    employees: 85,
    patents: 12,
    color: '#4CAF50',
    description: '专注于有机农产品种植和加工，打造全产业链生态农业',
    highlights: ['有机认证', '品牌知名', '技术领先', '市场广阔']
  },
  {
    company: '智慧农机科技',
    industry: '智能制造',
    year: 2019,
    revenue: 2800,
    employees: 65,
    patents: 18,
    color: '#2196F3',
    description: '研发生产智能农机设备，服务现代农业发展',
    highlights: ['技术创新', '产品先进', '市场需求大', '发展前景好']
  },
  {
    company: '乡村旅游开发',
    industry: '文旅产业',
    year: 2020,
    revenue: 1800,
    employees: 45,
    patents: 5,
    color: '#FF9800',
    description: '开发乡村旅游资源，打造特色旅游品牌',
    highlights: ['资源丰富', '特色鲜明', '体验独特', '口碑良好']
  }
])

// 获取产业状态文本
const getIndustryStatusText = (status) => {
  const statusMap = {
    'leading': '主导产业',
    'growing': '成长产业',
    'emerging': '新兴产业',
    'potential': '潜力产业'
  }
  return statusMap[status] || '未知'
}

// 获取园区级别文本
const getParkLevelText = (level) => {
  const levelMap = {
    'national': '国家级',
    'provincial': '省级',
    'municipal': '市级',
    'county': '县级'
  }
  return levelMap[level] || '未知'
}

// 获取质量文本
const getQualityText = (quality) => {
  const qualityMap = {
    'excellent': '优秀',
    'good': '良好',
    'adequate': '合格',
    'need_improvement': '待改善'
  }
  return qualityMap[quality] || '未知'
}

// 获取平台状态文本
const getPlatformStatusText = (status) => {
  const statusMap = {
    'thriving': '蓬勃发展',
    'growing': '稳步增长',
    'stable': '运营稳定',
    'developing': '发展中'
  }
  return statusMap[status] || '未知'
}
</script>

<style scoped>
.features-page {
  width: 100%;
  background-color: #f5f7fa;
  min-height: 100%;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #FF8F00 0%, #F57C00 100%);
  color: white;
  padding: 30px;
  border-radius: 8px;
  margin-bottom: 30px;
  box-shadow: 0 4px 20px rgba(255, 143, 0, 0.3);
}

.page-title {
  font-size: 28px;
  font-weight: 600;
  margin-bottom: 8px;
}

.page-subtitle {
  font-size: 16px;
  opacity: 0.9;
}

/* 统计卡片网格 */
.stats-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 20px;
  margin-bottom: 30px;
}

.stat-card {
  background: white;
  border-radius: 12px;
  padding: 25px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
  display: flex;
  align-items: center;
  transition: all 0.3s ease;
  border-left: 4px solid #e0e0e0;
}

.stat-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 25px rgba(0, 0, 0, 0.15);
}

.stat-card.primary {
  border-left-color: #FF8F00;
  background: linear-gradient(135deg, #FFF3E0 0%, #FFE0B2 100%);
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  background: linear-gradient(135deg, #FF8F00 0%, #F57C00 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 20px;
}

.stat-card.primary .stat-icon {
  background: linear-gradient(135deg, #F57C00 0%, #FF8F00 100%);
}

.icon {
  width: 28px;
  height: 28px;
  color: white;
}

.stat-content {
  flex: 1;
}

.stat-number {
  font-size: 32px;
  font-weight: 700;
  color: #FF8F00;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 16px;
  color: #666;
  margin-bottom: 8px;
}

.stat-change {
  display: flex;
  align-items: center;
  font-size: 14px;
  color: #666;
}

.stat-change.positive {
  color: #2e7d32;
}

.trend-icon {
  width: 16px;
  height: 16px;
  margin-right: 5px;
}

/* 详细部分 */
.detail-sections {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.detail-section {
  background: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
}

.section-header {
  background: linear-gradient(135deg, #FF8F00 0%, #F57C00 100%);
  color: white;
  padding: 20px 30px;
}

.section-title {
  display: flex;
  align-items: center;
  font-size: 20px;
  font-weight: 600;
}

.section-icon {
  width: 24px;
  height: 24px;
  margin-right: 12px;
}

.section-content {
  padding: 30px;
}

.subsection-title {
  font-size: 18px;
  font-weight: 600;
  color: #FF8F00;
  margin-bottom: 20px;
  text-align: center;
}

/* 特色农业 */
.agriculture-container {
  display: flex;
  flex-direction: column;
  gap: 40px;
}

.industries-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(350px, 1fr));
  gap: 20px;
}

.industry-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  transition: all 0.3s ease;
}

.industry-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.industry-header {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}

.industry-icon-container {
  width: 50px;
  height: 50px;
  border-radius: 8px;
  background: linear-gradient(135deg, #4CAF50, #2E7D32);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
}

.industry-icon {
  width: 24px;
  height: 24px;
  color: white;
}

.industry-info {
  flex: 1;
}

.industry-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 5px;
}

.industry-scale {
  font-size: 14px;
  color: #666;
}

.industry-status {
  padding: 4px 8px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.industry-status.leading {
  background: #E8F5E8;
  color: #2E7D32;
}

.industry-status.growing {
  background: #E3F2FD;
  color: #1976D2;
}

.industry-status.emerging {
  background: #FFF3E0;
  color: #F57C00;
}

.industry-status.potential {
  background: #F3E5F5;
  color: #7B1FA2;
}

.industry-description {
  font-size: 14px;
  color: #666;
  margin-bottom: 15px;
  line-height: 1.5;
}

.industry-stats {
  display: flex;
  flex-direction: column;
  gap: 8px;
  margin-bottom: 15px;
}

.stat-item {
  display: flex;
  justify-content: space-between;
  font-size: 14px;
}

.stat-label {
  color: #666;
}

.stat-value {
  color: #333;
  font-weight: 500;
}

.industry-features {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.feature-tag {
  padding: 4px 8px;
  background: #E8F5E8;
  color: #2E7D32;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

/* 农产品品牌 */
.brands-showcase {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.brand-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  transition: all 0.3s ease;
}

.brand-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.brand-logo {
  width: 60px;
  height: 60px;
  border-radius: 8px;
  background: linear-gradient(135deg, #FF8F00, #F57C00);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 15px;
}

.brand-icon {
  width: 30px;
  height: 30px;
  color: white;
}

.brand-content {
  margin-bottom: 15px;
}

.brand-name {
  font-size: 18px;
  font-weight: 600;
  color: #333;
  margin-bottom: 5px;
}

.brand-category {
  font-size: 14px;
  color: #FF8F00;
  margin-bottom: 8px;
}

.brand-description {
  font-size: 14px;
  color: #666;
  line-height: 1.5;
}

.brand-achievements {
  display: flex;
  flex-direction: column;
  gap: 8px;
  margin-bottom: 15px;
}

.achievement-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 13px;
  color: #333;
}

.achievement-icon {
  width: 14px;
  height: 14px;
  color: #FF8F00;
}

.brand-metrics {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.metric-item {
  display: flex;
  justify-content: space-between;
  font-size: 14px;
}

.metric-label {
  color: #666;
}

.metric-value {
  color: #333;
  font-weight: 500;
}

/* 现代农业技术 */
.technology-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.tech-item {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  transition: all 0.3s ease;
}

.tech-item:hover {
  background: white;
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.1);
}

.tech-icon-container {
  width: 50px;
  height: 50px;
  border-radius: 8px;
  background: linear-gradient(135deg, #2196F3, #1976D2);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 15px;
}

.tech-icon {
  width: 24px;
  height: 24px;
  color: white;
}

.tech-content {
  margin-bottom: 15px;
}

.tech-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 8px;
}

.tech-description {
  font-size: 14px;
  color: #666;
  margin-bottom: 15px;
  line-height: 1.5;
}

.tech-benefits {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.benefit-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 13px;
  color: #333;
}

.benefit-icon {
  width: 14px;
  height: 14px;
  color: #2196F3;
}

.tech-progress {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.progress-label {
  font-size: 14px;
  color: #666;
}

.progress-bar {
  height: 8px;
  background: #e0e0e0;
  border-radius: 4px;
  overflow: hidden;
}

.progress-fill {
  height: 100%;
  background: linear-gradient(90deg, #2196F3, #1976D2);
  border-radius: 4px;
  transition: width 0.3s ease;
}

.progress-text {
  font-size: 12px;
  font-weight: 500;
  color: #2196F3;
  text-align: right;
}

/* 工业发展 */
.industry-container {
  display: flex;
  flex-direction: column;
  gap: 40px;
}

.sectors-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.sector-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  transition: all 0.3s ease;
}

.sector-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.sector-header {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}

.sector-icon {
  width: 40px;
  height: 40px;
  color: white;
  background: #607D8B;
  border-radius: 8px;
  padding: 8px;
  margin-right: 15px;
}

.sector-info {
  flex: 1;
}

.sector-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 5px;
}

.sector-scale {
  font-size: 14px;
  color: #666;
}

.sector-description {
  font-size: 14px;
  color: #666;
  margin-bottom: 15px;
  line-height: 1.5;
}

.sector-companies {
  margin-bottom: 15px;
}

.companies-title {
  font-size: 14px;
  color: #333;
  margin-bottom: 8px;
}

.companies-list {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.company-tag {
  padding: 4px 8px;
  background: #E3F2FD;
  color: #1976D2;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.sector-stats {
  display: flex;
  justify-content: space-between;
}

.sector-stat {
  font-size: 14px;
}

/* 工业园区 */
.parks-container {
  display: flex;
  flex-direction: column;
  gap: 25px;
}

.park-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 25px;
  transition: all 0.3s ease;
}

.park-card:hover {
  background: white;
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.park-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.park-name {
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

.park-level {
  padding: 4px 12px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.park-level.municipal {
  background: #E3F2FD;
  color: #1976D2;
}

.park-level.county {
  background: #E8F5E8;
  color: #2E7D32;
}

.park-overview {
  display: flex;
  gap: 20px;
  margin-bottom: 15px;
  flex-wrap: wrap;
}

.overview-item {
  display: flex;
  align-items: center;
  gap: 5px;
  font-size: 14px;
  color: #666;
}

.overview-icon {
  width: 16px;
  height: 16px;
}

.park-description {
  font-size: 14px;
  color: #666;
  margin-bottom: 15px;
  line-height: 1.5;
}

.park-features,
.park-development {
  margin-bottom: 15px;
}

.features-title,
.development-title {
  font-size: 14px;
  font-weight: 500;
  color: #333;
  margin-bottom: 8px;
}

.features-list,
.development-goals {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.park-feature,
.goal-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 13px;
  color: #333;
}

.feature-icon,
.goal-icon {
  width: 14px;
  height: 14px;
  color: #FF8F00;
}

/* 服务业 */
.service-container {
  display: flex;
  flex-direction: column;
  gap: 40px;
}

.tourism-stats {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.tourism-overview {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.overview-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  align-items: center;
  transition: all 0.3s ease;
}

.overview-card:hover {
  background: white;
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.1);
}

.overview-icon {
  width: 60px;
  height: 60px;
  border-radius: 8px;
  background: linear-gradient(135deg, #FF8F00, #F57C00);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
}

.icon-large {
  width: 28px;
  height: 28px;
  color: white;
}

.overview-content {
  flex: 1;
}

.overview-number {
  font-size: 24px;
  font-weight: 700;
  color: #FF8F00;
  margin-bottom: 5px;
}

.overview-label {
  font-size: 14px;
  color: #666;
  margin-bottom: 8px;
}

.overview-growth {
  display: flex;
  align-items: center;
  gap: 5px;
  font-size: 12px;
  color: #2E7D32;
}

.growth-icon {
  width: 14px;
  height: 14px;
}

.tourism-services {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 15px;
}

.service-item {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 15px;
  display: flex;
  align-items: center;
  transition: all 0.3s ease;
}

.service-item:hover {
  background: white;
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.1);
}

.service-icon {
  width: 40px;
  height: 40px;
  color: white;
  background: #FF8F00;
  border-radius: 8px;
  padding: 8px;
  margin-right: 15px;
}

.service-info {
  flex: 1;
}

.service-name {
  font-size: 14px;
  font-weight: 600;
  color: #333;
  margin-bottom: 5px;
}

.service-count {
  font-size: 16px;
  font-weight: 700;
  color: #FF8F00;
  margin-bottom: 5px;
}

.service-description {
  font-size: 12px;
  color: #666;
}

.service-quality {
  padding: 4px 8px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.service-quality.excellent {
  background: #E8F5E8;
  color: #2E7D32;
}

.service-quality.good {
  background: #E3F2FD;
  color: #1976D2;
}

.service-quality.adequate {
  background: #FFF3E0;
  color: #F57C00;
}

/* 电商物流 */
.ecommerce-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(350px, 1fr));
  gap: 20px;
}

.platform-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  transition: all 0.3s ease;
}

.platform-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.platform-header {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}

.platform-icon {
  width: 40px;
  height: 40px;
  color: white;
  background: #2196F3;
  border-radius: 8px;
  padding: 8px;
  margin-right: 15px;
}

.platform-info {
  flex: 1;
}

.platform-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 5px;
}

.platform-type {
  font-size: 14px;
  color: #666;
}

.platform-status {
  padding: 4px 8px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.platform-status.thriving {
  background: #E8F5E8;
  color: #2E7D32;
}

.platform-status.growing {
  background: #E3F2FD;
  color: #1976D2;
}

.platform-metrics {
  display: flex;
  flex-direction: column;
  gap: 10px;
  margin-bottom: 15px;
}

.metric-row {
  display: flex;
  justify-content: space-between;
  gap: 15px;
}

.metric-item {
  display: flex;
  flex-direction: column;
  gap: 2px;
  font-size: 14px;
}

.metric-label {
  color: #666;
}

.metric-value {
  color: #333;
  font-weight: 500;
}

.platform-features {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.platform-feature {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 13px;
  color: #333;
}

.feature-check {
  width: 14px;
  height: 14px;
  color: #2196F3;
}

/* 金融服务 */
.financial-institutions {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.institution-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  transition: all 0.3s ease;
}

.institution-card:hover {
  background: white;
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.1);
}

.institution-header {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}

.institution-icon {
  width: 40px;
  height: 40px;
  color: white;
  background: #4CAF50;
  border-radius: 8px;
  padding: 8px;
  margin-right: 15px;
}

.institution-name {
  flex: 1;
  font-size: 16px;
  font-weight: 600;
  color: #333;
}

.institution-type {
  font-size: 14px;
  color: #666;
}

.institution-services {
  margin-bottom: 15px;
}

.services-title {
  font-size: 14px;
  color: #333;
  margin-bottom: 8px;
}

.services-list {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.service-tag {
  padding: 4px 8px;
  background: #E8F5E8;
  color: #2E7D32;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.institution-stats {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.stat-row {
  display: flex;
  justify-content: space-between;
}

.stat-item {
  font-size: 14px;
}

/* 创新创业 */
.innovation-container {
  display: flex;
  flex-direction: column;
  gap: 40px;
}

.platforms-grid {
  display: flex;
  flex-direction: column;
  gap: 25px;
}

.innovation-platform {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 25px;
  display: flex;
  gap: 20px;
  transition: all 0.3s ease;
}

.innovation-platform:hover {
  background: white;
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.platform-visual {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 10px;
}

.platform-visual-icon {
  width: 60px;
  height: 60px;
  color: white;
  background: linear-gradient(135deg, #9C27B0, #7B1FA2);
  border-radius: 12px;
  padding: 15px;
}

.platform-level {
  padding: 4px 8px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.platform-level.municipal {
  background: #E3F2FD;
  color: #1976D2;
}

.platform-level.county {
  background: #E8F5E8;
  color: #2E7D32;
}

.platform-content {
  flex: 1;
}

.platform-name {
  font-size: 18px;
  font-weight: 600;
  color: #333;
  margin-bottom: 10px;
}

.platform-description {
  font-size: 14px;
  color: #666;
  margin-bottom: 15px;
  line-height: 1.5;
}

.platform-achievements {
  margin-bottom: 15px;
}

.achievement-stats {
  display: flex;
  gap: 20px;
}

.achievement-stat {
  text-align: center;
}

.stat-number {
  font-size: 20px;
  font-weight: 700;
  color: #9C27B0;
}

.stat-label {
  font-size: 12px;
  color: #666;
}

.platform-services {
  margin-bottom: 15px;
}

.services-title {
  font-size: 14px;
  color: #333;
  margin-bottom: 8px;
}

.services-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.service-tag {
  padding: 4px 8px;
  background: #F3E5F5;
  color: #7B1FA2;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

/* 人才政策 */
.policies-container {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(350px, 1fr));
  gap: 20px;
}

.policy-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  transition: all 0.3s ease;
}

.policy-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.policy-header {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}

.policy-icon {
  width: 40px;
  height: 40px;
  color: white;
  background: #673AB7;
  border-radius: 8px;
  padding: 8px;
  margin-right: 15px;
}

.policy-title {
  flex: 1;
  font-size: 16px;
  font-weight: 600;
  color: #333;
}

.policy-category {
  padding: 4px 8px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.policy-category.high-level {
  background: #E8EAF6;
  color: #3F51B5;
}

.policy-category.youth {
  background: #E8F5E8;
  color: #2E7D32;
}

.policy-category.skilled {
  background: #FFF3E0;
  color: #F57C00;
}

.policy-content {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.policy-description {
  font-size: 14px;
  color: #666;
  line-height: 1.5;
}

.policy-benefits,
.policy-conditions {
  background: white;
  border-radius: 6px;
  padding: 15px;
}

.benefits-title,
.conditions-title {
  font-size: 14px;
  font-weight: 500;
  color: #333;
  margin-bottom: 10px;
}

.benefits-list,
.conditions-list {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.benefit-item,
.condition-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 13px;
  color: #333;
}

.benefit-icon {
  width: 14px;
  height: 14px;
  color: #FF8F00;
}

.condition-icon {
  width: 14px;
  height: 14px;
  color: #2E7D32;
}

/* 成功案例 */
.cases-timeline {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.case-item {
  display: flex;
  align-items: flex-start;
  gap: 20px;
}

.case-timeline {
  display: flex;
  flex-direction: column;
  align-items: center;
  margin-top: 5px;
}

.timeline-dot {
  width: 16px;
  height: 16px;
  border-radius: 50%;
  border: 3px solid #e0e0e0;
}

.timeline-line {
  width: 2px;
  height: 40px;
  background: #e0e0e0;
  margin-top: 10px;
}

.case-content {
  flex: 1;
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
}

.case-header {
  display: flex;
  align-items: center;
  gap: 15px;
  margin-bottom: 15px;
}

.case-company {
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

.case-industry {
  padding: 4px 8px;
  background: #E3F2FD;
  color: #1976D2;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.case-year {
  font-size: 14px;
  color: #666;
}

.case-description {
  font-size: 14px;
  color: #666;
  margin-bottom: 15px;
  line-height: 1.5;
}

.case-achievements {
  margin-bottom: 15px;
}

.achievement-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(120px, 1fr));
  gap: 10px;
}

.achievement-item {
  display: flex;
  flex-direction: column;
  gap: 2px;
  font-size: 14px;
}

.achievement-label {
  color: #666;
}

.achievement-value {
  color: #333;
  font-weight: 600;
}

.case-highlights {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.highlight-tag {
  padding: 4px 8px;
  background: #E8F5E8;
  color: #2E7D32;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .stats-grid {
    grid-template-columns: 1fr;
  }
  
  .industries-grid {
    grid-template-columns: 1fr;
  }
  
  .brands-showcase {
    grid-template-columns: 1fr;
  }
  
  .technology-grid {
    grid-template-columns: 1fr;
  }
  
  .sectors-grid {
    grid-template-columns: 1fr;
  }
  
  .tourism-overview {
    grid-template-columns: 1fr;
  }
  
  .tourism-services {
    grid-template-columns: 1fr;
  }
  
  .ecommerce-grid {
    grid-template-columns: 1fr;
  }
  
  .financial-institutions {
    grid-template-columns: 1fr;
  }
  
  .policies-container {
    grid-template-columns: 1fr;
  }
  
  .innovation-platform {
    flex-direction: column;
    text-align: center;
  }
  
  .achievement-stats {
    justify-content: center;
  }
  
  .case-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 8px;
  }
  
  .page-header {
    padding: 20px;
  }
  
  .section-content {
    padding: 20px;
  }
}
</style>