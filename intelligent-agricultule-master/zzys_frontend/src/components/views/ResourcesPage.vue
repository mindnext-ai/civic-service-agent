<template>
  <div class="resources-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <h2 class="page-title">下曲镇自然人文资源</h2>
      <p class="page-subtitle">丰富的自然禀赋与深厚的人文底蕴</p>
    </div>

    <!-- 核心数据卡片 -->
    <div class="stats-grid">
      <div class="stat-card primary">
        <div class="stat-icon">
          <TreePine class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ forestCoverage }}%</div>
          <div class="stat-label">森林覆盖率</div>
          <div class="stat-change positive">
            <TrendingUp class="trend-icon" />
            较十年前提升 {{ forestGrowth }}%
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">
          <Droplets class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ waterResources }}</div>
          <div class="stat-label">水域面积 (km²)</div>
          <div class="stat-change">
            包含 {{ rivers }} 条河流
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">
          <Mountain class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ scenicSpots }}</div>
          <div class="stat-label">自然景点</div>
          <div class="stat-change">
            其中 {{ protectedAreas }} 个保护区
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">
          <Landmark class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ culturalSites }}</div>
          <div class="stat-label">文物古迹</div>
          <div class="stat-change">
            历史悠久文化深厚
          </div>
        </div>
      </div>
    </div>

    <!-- 详细统计 -->
    <div class="detail-sections">
      <!-- 自然资源 -->
      <div class="detail-section">
        <div class="section-header">
          <h3 class="section-title">
            <Leaf class="section-icon" />
            自然资源概况
          </h3>
        </div>
        <div class="section-content">
          <div class="natural-resources-container">
            <!-- 地形地貌 -->
            <div class="terrain-section">
              <h4 class="subsection-title">地形地貌特征</h4>
              <div class="terrain-grid">
                <div v-for="(terrain, index) in terrainTypes" :key="index" class="terrain-item">
                  <div class="terrain-visual">
                    <component :is="terrain.icon" class="terrain-icon" />
                    <div class="terrain-percentage" :style="{ color: terrain.color }">
                      {{ terrain.percentage }}%
                    </div>
                  </div>
                  <div class="terrain-info">
                    <div class="terrain-name">{{ terrain.name }}</div>
                    <div class="terrain-area">{{ terrain.area.toFixed(1) }}km²</div>
                    <div class="terrain-description">{{ terrain.description }}</div>
                  </div>
                  <div class="terrain-bar">
                    <div class="terrain-fill" 
                         :style="{ 
                           width: terrain.percentage + '%',
                           backgroundColor: terrain.color 
                         }">
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 水资源分布 -->
            <div class="water-section">
              <h4 class="subsection-title">水资源分布</h4>
              <div class="water-resources-grid">
                <div v-for="(water, index) in waterResourcesDetail" :key="index" class="water-resource-card">
                  <div class="water-header">
                    <component :is="water.icon" class="water-icon" />
                    <div class="water-name">{{ water.name }}</div>
                    <div class="water-quality" :class="water.quality">{{ getQualityText(water.quality) }}</div>
                  </div>
                  <div class="water-details">
                    <div class="water-detail">
                      <span class="detail-label">长度/面积：</span>
                      <span class="detail-value">{{ water.size }}</span>
                    </div>
                    <div class="water-detail">
                      <span class="detail-label">水质等级：</span>
                      <span class="detail-value">{{ water.grade }}</span>
                    </div>
                    <div class="water-detail">
                      <span class="detail-label">主要功能：</span>
                      <span class="detail-value">{{ water.function }}</span>
                    </div>
                  </div>
                  <div class="water-features">
                    <div v-for="(feature, featureIndex) in water.features" :key="featureIndex" class="feature-tag">
                      {{ feature }}
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 生物多样性 -->
            <div class="biodiversity-section">
              <h4 class="subsection-title">生物多样性</h4>
              <div class="biodiversity-stats">
                <div v-for="(category, index) in biodiversityData" :key="index" class="bio-category">
                  <div class="bio-icon-container">
                    <component :is="category.icon" class="bio-icon" />
                  </div>
                  <div class="bio-content">
                    <div class="bio-name">{{ category.name }}</div>
                    <div class="bio-count">{{ category.count }}种</div>
                    <div class="bio-highlights">
                      <div v-for="(highlight, hIndex) in category.highlights" :key="hIndex" class="bio-highlight">
                        <Star class="highlight-icon" />
                        <span>{{ highlight }}</span>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 人文资源 -->
      <div class="detail-section">
        <div class="section-header">
          <h3 class="section-title">
            <BookOpen class="section-icon" />
            人文资源荟萃
          </h3>
        </div>
        <div class="section-content">
          <div class="cultural-resources-container">
            <!-- 历史文化 -->
            <div class="history-section">
              <h4 class="subsection-title">历史文化底蕴</h4>
              <div class="history-timeline">
                <div v-for="(period, index) in historicalPeriods" :key="index" class="timeline-item">
                  <div class="timeline-marker">
                    <div class="timeline-dot" :style="{ backgroundColor: period.color }"></div>
                    <div class="timeline-line" v-if="index < historicalPeriods.length - 1"></div>
                  </div>
                  <div class="timeline-content">
                    <div class="period-header">
                      <div class="period-name">{{ period.name }}</div>
                      <div class="period-time">{{ period.time }}</div>
                    </div>
                    <div class="period-description">{{ period.description }}</div>
                    <div class="period-relics">
                      <div v-for="(relic, relicIndex) in period.relics" :key="relicIndex" class="relic-tag">
                        {{ relic }}
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 文物古迹 -->
            <div class="heritage-section">
              <h4 class="subsection-title">文物古迹保护</h4>
              <div class="heritage-grid">
                <div v-for="(site, index) in heritageSites" :key="index" class="heritage-card">
                  <div class="heritage-image">
                    <component :is="site.icon" class="heritage-icon" />
                    <div class="heritage-level" :class="site.level">{{ getLevelText(site.level) }}</div>
                  </div>
                  <div class="heritage-info">
                    <div class="heritage-name">{{ site.name }}</div>
                    <div class="heritage-period">{{ site.period }}</div>
                    <div class="heritage-description">{{ site.description }}</div>
                  </div>
                  <div class="heritage-status">
                    <div class="status-item">
                      <Shield class="status-icon" />
                      <span>{{ site.protection }}</span>
                    </div>
                    <div class="status-item">
                      <Eye class="status-icon" />
                      <span>{{ site.visitors }}人次/年</span>
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 民俗文化 -->
            <div class="folklore-section">
              <h4 class="subsection-title">民俗文化传承</h4>
              <div class="folklore-categories">
                <div v-for="(category, index) in folkloreCategories" :key="index" class="folklore-category">
                  <div class="category-header">
                    <component :is="category.icon" class="category-icon" />
                    <span class="category-name">{{ category.name }}</span>
                  </div>
                  <div class="folklore-items">
                    <div v-for="(item, itemIndex) in category.items" :key="itemIndex" class="folklore-item">
                      <div class="folklore-name">{{ item.name }}</div>
                      <div class="folklore-description">{{ item.description }}</div>
                      <div class="folklore-status" :class="item.status">
                        <div class="status-dot"></div>
                        <span>{{ getStatusText(item.status) }}</span>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 旅游资源开发 -->
      <div class="detail-section">
        <div class="section-header">
          <h3 class="section-title">
            <Camera class="section-icon" />
            旅游资源开发
          </h3>
        </div>
        <div class="section-content">
          <div class="tourism-container">
            <!-- 主要景区 -->
            <div class="scenic-areas">
              <h4 class="subsection-title">主要景区景点</h4>
              <div class="scenic-grid">
                <div v-for="(area, index) in scenicAreas" :key="index" class="scenic-card">
                  <div class="scenic-header">
                    <div class="scenic-image">
                      <component :is="area.icon" class="scenic-icon" />
                    </div>
                    <div class="scenic-info">
                      <div class="scenic-name">{{ area.name }}</div>
                      <div class="scenic-type">{{ area.type }}</div>
                      <div class="scenic-rating">
                        <div class="stars">
                          <Star v-for="star in area.rating" :key="star" class="star filled" />
                          <Star v-for="star in (5 - area.rating)" :key="star + area.rating" class="star" />
                        </div>
                        <span class="rating-text">{{ area.rating }}/5</span>
                      </div>
                    </div>
                  </div>
                  <div class="scenic-description">{{ area.description }}</div>
                  <div class="scenic-features">
                    <div v-for="(feature, featureIndex) in area.features" :key="featureIndex" class="feature-item">
                      <CheckCircle class="feature-icon" />
                      <span>{{ feature }}</span>
                    </div>
                  </div>
                  <div class="scenic-stats">
                    <div class="stat-item">
                      <Users class="stat-icon" />
                      <span>年游客{{ area.visitors }}万人次</span>
                    </div>
                    <div class="stat-item">
                      <MapPin class="stat-icon" />
                      <span>距镇中心{{ area.distance }}km</span>
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 旅游路线 -->
            <div class="tourism-routes">
              <h4 class="subsection-title">精品旅游路线</h4>
              <div class="routes-container">
                <div v-for="(route, index) in tourismRoutes" :key="index" class="route-card">
                  <div class="route-header">
                    <div class="route-name">{{ route.name }}</div>
                    <div class="route-duration">{{ route.duration }}</div>
                  </div>
                  <div class="route-description">{{ route.description }}</div>
                  <div class="route-path">
                    <div class="path-steps">
                      <div v-for="(step, stepIndex) in route.steps" :key="stepIndex" class="path-step">
                        <div class="step-number">{{ stepIndex + 1 }}</div>
                        <div class="step-content">
                          <div class="step-name">{{ step.name }}</div>
                          <div class="step-time">{{ step.time }}</div>
                        </div>
                        <ArrowRight v-if="stepIndex < route.steps.length - 1" class="step-arrow" />
                      </div>
                    </div>
                  </div>
                  <div class="route-highlights">
                    <div class="highlight-title">路线亮点：</div>
                    <div class="highlights-list">
                      <div v-for="(highlight, hIndex) in route.highlights" :key="hIndex" class="highlight-tag">
                        {{ highlight }}
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 旅游服务设施 -->
            <div class="tourism-facilities">
              <h4 class="subsection-title">旅游服务设施</h4>
              <div class="facilities-stats">
                <div v-for="(facility, index) in tourismFacilities" :key="index" class="facility-item">
                  <div class="facility-icon-container">
                    <component :is="facility.icon" class="facility-icon" />
                  </div>
                  <div class="facility-content">
                    <div class="facility-name">{{ facility.name }}</div>
                    <div class="facility-count">{{ facility.count }}{{ facility.unit }}</div>
                    <div class="facility-description">{{ facility.description }}</div>
                  </div>
                  <div class="facility-status" :class="facility.status">
                    <div class="status-indicator"></div>
                    <span>{{ getFacilityStatusText(facility.status) }}</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 保护与开发规划 -->
      <div class="detail-section">
        <div class="section-header">
          <h3 class="section-title">
            <Shield class="section-icon" />
            保护与开发规划
          </h3>
        </div>
        <div class="section-content">
          <div class="protection-development">
            <!-- 保护措施 -->
            <div class="protection-measures">
              <h4 class="subsection-title">资源保护措施</h4>
              <div class="measures-grid">
                <div v-for="(measure, index) in protectionMeasures" :key="index" class="measure-card">
                  <div class="measure-header">
                    <component :is="measure.icon" class="measure-icon" />
                    <span class="measure-title">{{ measure.title }}</span>
                  </div>
                  <div class="measure-content">
                    <p class="measure-description">{{ measure.description }}</p>
                    <div class="measure-actions">
                      <div v-for="(action, actionIndex) in measure.actions" :key="actionIndex" class="action-item">
                        <CheckCircle class="action-icon" />
                        <span>{{ action }}</span>
                      </div>
                    </div>
                  </div>
                  <div class="measure-progress">
                    <div class="progress-bar">
                      <div class="progress-fill" :style="{ width: measure.progress + '%' }"></div>
                    </div>
                    <span class="progress-text">{{ measure.progress }}%</span>
                  </div>
                </div>
              </div>
            </div>

            <!-- 开发规划 -->
            <div class="development-plans">
              <h4 class="subsection-title">未来开发规划</h4>
              <div class="plans-timeline">
                <div v-for="(plan, index) in developmentPlans" :key="index" class="plan-item">
                  <div class="plan-year">{{ plan.year }}</div>
                  <div class="plan-content">
                    <div class="plan-title">{{ plan.title }}</div>
                    <div class="plan-description">{{ plan.description }}</div>
                    <div class="plan-goals">
                      <div v-for="(goal, goalIndex) in plan.goals" :key="goalIndex" class="goal-item">
                        <Target class="goal-icon" />
                        <span>{{ goal }}</span>
                      </div>
                    </div>
                    <div class="plan-investment">
                      <span class="investment-label">预计投资：</span>
                      <span class="investment-amount">{{ plan.investment }}万元</span>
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
  TreePine, Droplets, Mountain, Landmark, Leaf, TrendingUp, Star, CheckCircle,
  BookOpen, Shield, Eye, Camera, Users, MapPin, ArrowRight, Target,
  Bird, Fish, Flower, TreeDeciduous, Building, Music, Palette, Crown,
  Hotel, Utensils, Car, Info
} from 'lucide-vue-next'

// 基础数据
const forestCoverage = ref(34.2)
const forestGrowth = ref(8.5)
const waterResources = ref(5.8)
const rivers = ref(7)
const scenicSpots = ref(12)
const protectedAreas = ref(3)
const culturalSites = ref(15)

// 地形地貌类型
const terrainTypes = ref([
  {
    name: '丘陵地带',
    area: 45.2,
    percentage: 54.3,
    color: '#8BC34A',
    icon: Mountain,
    description: '起伏平缓，适宜农业发展'
  },
  {
    name: '平原地区',
    area: 28.6,
    percentage: 34.4,
    color: '#4CAF50',
    icon: Leaf,
    description: '地势平坦，土壤肥沃'
  },
  {
    name: '山地区域',
    area: 9.4,
    percentage: 11.3,
    color: '#2E7D32',
    icon: TreePine,
    description: '森林茂密，生态良好'
  }
])

// 水资源详情
const waterResourcesDetail = ref([
  {
    name: '清水河',
    size: '18.5km',
    grade: 'II类',
    quality: 'excellent',
    function: '饮用水源、农业灌溉',
    icon: Droplets,
    features: ['水质优良', '常年不断流', '景色优美']
  },
  {
    name: '东河水库',
    size: '2.3km²',
    grade: 'II类',
    quality: 'good',
    function: '防洪蓄水、旅游观光',
    icon: Mountain,
    features: ['库容丰富', '周边绿化', '垂钓胜地']
  },
  {
    name: '南山溪',
    size: '12.8km',
    grade: 'I类',
    quality: 'excellent',
    function: '生态保护、景观用水',
    icon: TreeDeciduous,
    features: ['水源清澈', '生态完整', '自然景观']
  },
  {
    name: '西河',
    size: '15.2km',
    grade: 'II类',
    quality: 'good',
    function: '农业灌溉、工业用水',
    icon: Droplets,
    features: ['水量稳定', '灌溉便利', '水质达标']
  }
])

// 生物多样性数据
const biodiversityData = ref([
  {
    name: '鸟类',
    count: 68,
    icon: Bird,
    highlights: ['白鹭', '翠鸟', '画眉']
  },
  {
    name: '鱼类',
    count: 35,
    icon: Fish,
    highlights: ['鲫鱼', '草鱼', '鳜鱼']
  },
  {
    name: '植物',
    count: 280,
    icon: Flower,
    highlights: ['银杏', '桂花', '梅花']
  },
  {
    name: '树木',
    count: 95,
    icon: TreeDeciduous,
    highlights: ['古樟', '古槐', '古枫']
  }
])

// 历史时期
const historicalPeriods = ref([
  {
    name: '古代文明',
    time: '春秋战国至汉代',
    color: '#8D4004',
    description: '早期聚落形成，农业文明兴起，留存众多文化遗迹',
    relics: ['古墓群', '陶器碎片', '青铜器']
  },
  {
    name: '唐宋繁荣',
    time: '唐代至宋代',
    color: '#D32F2F',
    description: '商贸发达，文化繁荣，建造了多处寺庙和古建筑',
    relics: ['古寺庙', '石碑', '古桥']
  },
  {
    name: '明清辉煌',
    time: '明代至清代',
    color: '#1976D2',
    description: '官府重视，教育兴盛，形成了独特的建筑风格',
    relics: ['古宅院', '牌坊', '学堂']
  },
  {
    name: '近现代发展',
    time: '民国至今',
    color: '#388E3C',
    description: '传承历史文化，保护文物古迹，发展旅游产业',
    relics: ['革命遗址', '近代建筑', '纪念碑']
  }
])

// 文物古迹
const heritageSites = ref([
  {
    name: '清代古宅群',
    period: '清代中期',
    level: 'provincial',
    description: '保存完整的清代民居建筑群，展现传统建筑艺术',
    protection: '省级保护',
    visitors: 8500,
    icon: Building
  },
  {
    name: '古驿道遗址',
    period: '明代',
    level: 'county',
    description: '古代交通要道，见证历史变迁',
    protection: '县级保护',
    visitors: 3200,
    icon: MapPin
  },
  {
    name: '龙王庙',
    period: '宋代',
    level: 'provincial',
    description: '千年古庙，香火鼎盛，建筑精美',
    protection: '省级保护',
    visitors: 12000,
    icon: Crown
  },
  {
    name: '石狮古桥',
    period: '元代',
    level: 'municipal',
    description: '古石桥横跨清水河，工艺精湛',
    protection: '市级保护',
    visitors: 5600,
    icon: Building
  }
])

// 民俗文化分类
const folkloreCategories = ref([
  {
    name: '传统节庆',
    icon: Crown,
    items: [
      { name: '龙灯会', description: '春节期间的传统表演', status: 'active' },
      { name: '中秋赏月节', description: '中秋节的民俗活动', status: 'active' },
      { name: '端午龙舟赛', description: '端午节水上竞技', status: 'active' }
    ]
  },
  {
    name: '传统工艺',
    icon: Palette,
    items: [
      { name: '竹编技艺', description: '传统竹制品制作', status: 'heritage' },
      { name: '土陶制作', description: '手工陶器制作技艺', status: 'heritage' },
      { name: '草编工艺', description: '稻草编织技艺', status: 'endangered' }
    ]
  },
  {
    name: '民间音乐',
    icon: Music,
    items: [
      { name: '山歌对唱', description: '田间劳作时的民歌', status: 'active' },
      { name: '锣鼓表演', description: '节庆时的锣鼓乐', status: 'active' },
      { name: '古筝独奏', description: '传统弦乐演奏', status: 'heritage' }
    ]
  }
])

// 主要景区
const scenicAreas = ref([
  {
    name: '清水河风景区',
    type: '自然风光',
    rating: 4,
    description: '河水清澈，两岸风光秀美，是休闲观光的好去处',
    features: ['清澈河水', '绿荫步道', '观景亭台', '垂钓区域'],
    visitors: 15.8,
    distance: 2.5,
    icon: Droplets
  },
  {
    name: '南山森林公园',
    type: '生态旅游',
    rating: 5,
    description: '原始森林保护完好，空气清新，是天然氧吧',
    features: ['原始森林', '登山步道', '观景台', '野生动物'],
    visitors: 12.3,
    distance: 8.0,
    icon: TreePine
  },
  {
    name: '古文化村落',
    type: '人文景观',
    rating: 4,
    description: '保存完整的传统村落，展现古代生活风貌',
    features: ['古建筑群', '文化展馆', '民俗表演', '传统工艺'],
    visitors: 9.6,
    distance: 5.2,
    icon: Building
  },
  {
    name: '东河水库',
    type: '水上休闲',
    rating: 4,
    description: '库区风光优美，水上娱乐项目丰富',
    features: ['水上游船', '湖心小岛', '周边绿化', '休闲垂钓'],
    visitors: 7.8,
    distance: 6.8,
    icon: Mountain
  }
])

// 旅游路线
const tourismRoutes = ref([
  {
    name: '生态文化一日游',
    duration: '1天',
    description: '体验自然风光与历史文化的完美结合',
    steps: [
      { name: '清水河风景区', time: '09:00-11:00' },
      { name: '龙王庙', time: '11:30-12:30' },
      { name: '古文化村落', time: '14:00-16:00' },
      { name: '南山森林公园', time: '16:30-18:00' }
    ],
    highlights: ['自然风光', '历史文化', '生态体验', '摄影采风']
  },
  {
    name: '深度文化探访',
    duration: '2天',
    description: '深入了解当地历史文化和民俗风情',
    steps: [
      { name: '清代古宅群', time: '第一天上午' },
      { name: '文化博物馆', time: '第一天下午' },
      { name: '民俗体验村', time: '第二天上午' },
      { name: '传统工艺坊', time: '第二天下午' }
    ],
    highlights: ['历史建筑', '文物古迹', '民俗体验', '传统工艺']
  }
])

// 旅游服务设施
const tourismFacilities = ref([
  {
    name: '星级酒店',
    count: 3,
    unit: '家',
    description: '提供舒适住宿和餐饮服务',
    status: 'excellent',
    icon: Hotel
  },
  {
    name: '民宿客栈',
    count: 12,
    unit: '家',
    description: '体验当地生活的特色住宿',
    status: 'good',
    icon: Building
  },
  {
    name: '特色餐厅',
    count: 25,
    unit: '家',
    description: '品尝地方美食和特色菜肴',
    status: 'good',
    icon: Utensils
  },
  {
    name: '停车场',
    count: 8,
    unit: '处',
    description: '满足游客停车需求',
    status: 'adequate',
    icon: Car
  },
  {
    name: '游客中心',
    count: 2,
    unit: '个',
    description: '提供旅游咨询和服务',
    status: 'excellent',
    icon: Info
  }
])

// 保护措施
const protectionMeasures = ref([
  {
    title: '生态环境保护',
    description: '建立完善的生态保护体系，维护自然环境平衡',
    icon: Leaf,
    progress: 85,
    actions: [
      '设立自然保护区',
      '开展生态修复工程',
      '严格环境监管',
      '推广生态旅游'
    ]
  },
  {
    title: '文物古迹保护',
    description: '加强文物保护，传承历史文化',
    icon: Shield,
    progress: 78,
    actions: [
      '建立保护档案',
      '定期维护修缮',
      '设置保护标识',
      '开展宣传教育'
    ]
  },
  {
    title: '民俗文化传承',
    description: '保护和传承优秀传统文化',
    icon: BookOpen,
    progress: 72,
    actions: [
      '培养传承人',
      '记录文化遗产',
      '举办文化活动',
      '建设文化场馆'
    ]
  }
])

// 开发规划
const developmentPlans = ref([
  {
    year: '2025',
    title: '基础设施完善',
    description: '完善旅游基础设施建设，提升服务水平',
    investment: 2500,
    goals: [
      '新建游客服务中心2个',
      '改造提升景区道路15公里',
      '建设生态停车场5处',
      '完善标识导览系统'
    ]
  },
  {
    year: '2030',
    title: '品牌化发展',
    description: '打造知名旅游品牌，实现可持续发展',
    investment: 5000,
    goals: [
      '创建国家4A级景区2个',
      '开发特色旅游产品',
      '建设智慧旅游平台',
      '实现年游客100万人次'
    ]
  }
])

// 获取水质文本
const getQualityText = (quality) => {
  const qualityMap = {
    'excellent': '优秀',
    'good': '良好',
    'fair': '一般'
  }
  return qualityMap[quality] || '未知'
}

// 获取保护级别文本
const getLevelText = (level) => {
  const levelMap = {
    'national': '国家级',
    'provincial': '省级',
    'municipal': '市级',
    'county': '县级'
  }
  return levelMap[level] || '未知'
}

// 获取状态文本
const getStatusText = (status) => {
  const statusMap = {
    'active': '活跃传承',
    'heritage': '非遗保护',
    'endangered': '濒危抢救'
  }
  return statusMap[status] || '未知'
}

// 获取设施状态文本
const getFacilityStatusText = (status) => {
  const statusMap = {
    'excellent': '设施完善',
    'good': '条件良好',
    'adequate': '基本满足',
    'need_improvement': '待改善'
  }
  return statusMap[status] || '未知'
}
</script>

<style scoped>
.resources-page {
  width: 100%;
  background-color: #f5f7fa;
  min-height: 100%;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #2E7D32 0%, #1B5E20 100%);
  color: white;
  padding: 30px;
  border-radius: 8px;
  margin-bottom: 30px;
  box-shadow: 0 4px 20px rgba(46, 125, 50, 0.3);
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
  border-left-color: #2E7D32;
  background: linear-gradient(135deg, #E8F5E8 0%, #C8E6C9 100%);
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  background: linear-gradient(135deg, #2E7D32 0%, #1B5E20 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 20px;
}

.stat-card.primary .stat-icon {
  background: linear-gradient(135deg, #1B5E20 0%, #2E7D32 100%);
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
  color: #2E7D32;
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
  background: linear-gradient(135deg, #2E7D32 0%, #1B5E20 100%);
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
  color: #2E7D32;
  margin-bottom: 20px;
  text-align: center;
}

/* 自然资源 */
.natural-resources-container {
  display: flex;
  flex-direction: column;
  gap: 40px;
}

.terrain-grid {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.terrain-item {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  transition: all 0.3s ease;
}

.terrain-item:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.terrain-visual {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}

.terrain-icon {
  width: 40px;
  height: 40px;
  color: white;
  background: #2E7D32;
  border-radius: 8px;
  padding: 8px;
  margin-right: 15px;
}

.terrain-percentage {
  font-size: 24px;
  font-weight: 700;
}

.terrain-info {
  margin-bottom: 15px;
}

.terrain-name {
  font-size: 18px;
  font-weight: 600;
  color: #333;
  margin-bottom: 5px;
}

.terrain-area {
  font-size: 16px;
  color: #2E7D32;
  font-weight: 500;
  margin-bottom: 5px;
}

.terrain-description {
  font-size: 14px;
  color: #666;
}

.terrain-bar {
  height: 8px;
  background: #e0e0e0;
  border-radius: 4px;
  overflow: hidden;
}

.terrain-fill {
  height: 100%;
  border-radius: 4px;
  transition: width 0.3s ease;
}

/* 水资源 */
.water-resources-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.water-resource-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  transition: all 0.3s ease;
}

.water-resource-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.water-header {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}

.water-icon {
  width: 40px;
  height: 40px;
  color: white;
  background: #1976D2;
  border-radius: 8px;
  padding: 8px;
  margin-right: 15px;
}

.water-name {
  flex: 1;
  font-size: 16px;
  font-weight: 600;
  color: #333;
}

.water-quality {
  padding: 4px 8px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.water-quality.excellent {
  background: #E8F5E8;
  color: #2E7D32;
}

.water-quality.good {
  background: #E3F2FD;
  color: #1976D2;
}

.water-details {
  display: flex;
  flex-direction: column;
  gap: 8px;
  margin-bottom: 15px;
}

.water-detail {
  display: flex;
  justify-content: space-between;
  font-size: 14px;
}

.detail-label {
  color: #666;
}

.detail-value {
  color: #333;
  font-weight: 500;
}

.water-features {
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

/* 生物多样性 */
.biodiversity-stats {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 20px;
}

.bio-category {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  align-items: center;
  transition: all 0.3s ease;
}

.bio-category:hover {
  background: white;
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.1);
}

.bio-icon-container {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  background: linear-gradient(135deg, #2E7D32, #1B5E20);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
}

.bio-icon {
  width: 28px;
  height: 28px;
  color: white;
}

.bio-content {
  flex: 1;
}

.bio-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 5px;
}

.bio-count {
  font-size: 20px;
  font-weight: 700;
  color: #2E7D32;
  margin-bottom: 10px;
}

.bio-highlights {
  display: flex;
  flex-direction: column;
  gap: 5px;
}

.bio-highlight {
  display: flex;
  align-items: center;
  gap: 5px;
  font-size: 12px;
  color: #666;
}

.highlight-icon {
  width: 12px;
  height: 12px;
  color: #FF8F00;
}

/* 历史文化 */
.history-timeline {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.timeline-item {
  display: flex;
  align-items: flex-start;
  gap: 20px;
}

.timeline-marker {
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

.timeline-content {
  flex: 1;
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
}

.period-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}

.period-name {
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

.period-time {
  font-size: 14px;
  color: #666;
}

.period-description {
  font-size: 14px;
  color: #666;
  margin-bottom: 15px;
  line-height: 1.5;
}

.period-relics {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.relic-tag {
  padding: 4px 8px;
  background: #E8F5E8;
  color: #2E7D32;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

/* 文物古迹 */
.heritage-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.heritage-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  transition: all 0.3s ease;
}

.heritage-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.heritage-image {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 15px;
}

.heritage-icon {
  width: 50px;
  height: 50px;
  color: white;
  background: #8D4004;
  border-radius: 8px;
  padding: 12px;
}

.heritage-level {
  padding: 4px 8px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.heritage-level.provincial {
  background: #E3F2FD;
  color: #1976D2;
}

.heritage-level.municipal {
  background: #FFF3E0;
  color: #F57C00;
}

.heritage-level.county {
  background: #E8F5E8;
  color: #2E7D32;
}

.heritage-info {
  margin-bottom: 15px;
}

.heritage-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 5px;
}

.heritage-period {
  font-size: 14px;
  color: #8D4004;
  margin-bottom: 8px;
}

.heritage-description {
  font-size: 14px;
  color: #666;
  line-height: 1.5;
}

.heritage-status {
  display: flex;
  justify-content: space-between;
}

.status-item {
  display: flex;
  align-items: center;
  gap: 5px;
  font-size: 12px;
  color: #666;
}

.status-icon {
  width: 14px;
  height: 14px;
}

/* 民俗文化 */
.folklore-categories {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.folklore-category {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
}

.category-header {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
}

.category-icon {
  width: 24px;
  height: 24px;
  color: #2E7D32;
  margin-right: 10px;
}

.category-name {
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

.folklore-items {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 15px;
}

.folklore-item {
  background: white;
  border-radius: 6px;
  padding: 15px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.folklore-name {
  font-size: 14px;
  font-weight: 600;
  color: #333;
  margin-bottom: 8px;
}

.folklore-description {
  font-size: 13px;
  color: #666;
  margin-bottom: 10px;
}

.folklore-status {
  display: flex;
  align-items: center;
  gap: 5px;
  font-size: 12px;
  font-weight: 500;
}

.folklore-status.active {
  color: #2E7D32;
}

.folklore-status.heritage {
  color: #1976D2;
}

.folklore-status.endangered {
  color: #D32F2F;
}

.status-dot {
  width: 6px;
  height: 6px;
  border-radius: 50%;
  background: currentColor;
}

/* 旅游资源 */
.tourism-container {
  display: flex;
  flex-direction: column;
  gap: 40px;
}

.scenic-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(350px, 1fr));
  gap: 20px;
}

.scenic-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  transition: all 0.3s ease;
}

.scenic-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.scenic-header {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}

.scenic-image {
  width: 60px;
  height: 60px;
  border-radius: 8px;
  background: linear-gradient(135deg, #1976D2, #0D47A1);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
}

.scenic-icon {
  width: 30px;
  height: 30px;
  color: white;
}

.scenic-info {
  flex: 1;
}

.scenic-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 5px;
}

.scenic-type {
  font-size: 14px;
  color: #666;
  margin-bottom: 8px;
}

.scenic-rating {
  display: flex;
  align-items: center;
  gap: 8px;
}

.stars {
  display: flex;
  gap: 2px;
}

.star {
  width: 14px;
  height: 14px;
  color: #ddd;
}

.star.filled {
  color: #FF8F00;
}

.rating-text {
  font-size: 12px;
  color: #666;
}

.scenic-description {
  font-size: 14px;
  color: #666;
  margin-bottom: 15px;
  line-height: 1.5;
}

.scenic-features {
  display: flex;
  flex-direction: column;
  gap: 8px;
  margin-bottom: 15px;
}

.feature-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 13px;
  color: #333;
}

.feature-icon {
  width: 14px;
  height: 14px;
  color: #2E7D32;
}

.scenic-stats {
  display: flex;
  justify-content: space-between;
}

.stat-item {
  display: flex;
  align-items: center;
  gap: 5px;
  font-size: 12px;
  color: #666;
}

.stat-icon {
  width: 14px;
  height: 14px;
}

/* 旅游路线 */
.routes-container {
  display: flex;
  flex-direction: column;
  gap: 25px;
}

.route-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 25px;
  transition: all 0.3s ease;
}

.route-card:hover {
  background: white;
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.route-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.route-name {
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

.route-duration {
  padding: 4px 12px;
  background: #2E7D32;
  color: white;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.route-description {
  font-size: 14px;
  color: #666;
  margin-bottom: 20px;
}

.path-steps {
  display: flex;
  align-items: center;
  gap: 15px;
  margin-bottom: 20px;
  flex-wrap: wrap;
}

.path-step {
  display: flex;
  align-items: center;
  gap: 10px;
}

.step-number {
  width: 24px;
  height: 24px;
  border-radius: 50%;
  background: #2E7D32;
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  font-weight: 600;
}

.step-content {
  text-align: center;
}

.step-name {
  font-size: 14px;
  font-weight: 500;
  color: #333;
}

.step-time {
  font-size: 12px;
  color: #666;
}

.step-arrow {
  width: 16px;
  height: 16px;
  color: #ccc;
}

.route-highlights {
  background: white;
  border-radius: 6px;
  padding: 15px;
}

.highlight-title {
  font-size: 14px;
  font-weight: 600;
  color: #333;
  margin-bottom: 10px;
}

.highlights-list {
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

/* 旅游设施 */
.facilities-stats {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 20px;
}

.facility-item {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  align-items: center;
  transition: all 0.3s ease;
}

.facility-item:hover {
  background: white;
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.1);
}

.facility-icon-container {
  width: 50px;
  height: 50px;
  border-radius: 8px;
  background: linear-gradient(135deg, #2E7D32, #1B5E20);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
}

.facility-icon {
  width: 24px;
  height: 24px;
  color: white;
}

.facility-content {
  flex: 1;
  margin-right: 15px;
}

.facility-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 5px;
}

.facility-count {
  font-size: 20px;
  font-weight: 700;
  color: #2E7D32;
  margin-bottom: 5px;
}

.facility-description {
  font-size: 14px;
  color: #666;
}

.facility-status {
  display: flex;
  align-items: center;
  gap: 5px;
  font-size: 12px;
  font-weight: 500;
}

.facility-status.excellent {
  color: #2E7D32;
}

.facility-status.good {
  color: #1976D2;
}

.facility-status.adequate {
  color: #F57C00;
}

.status-indicator {
  width: 6px;
  height: 6px;
  border-radius: 50%;
  background: currentColor;
}

/* 保护与开发 */
.protection-development {
  display: flex;
  flex-direction: column;
  gap: 40px;
}

.measures-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.measure-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  transition: all 0.3s ease;
}

.measure-card:hover {
  background: white;
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.1);
}

.measure-header {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}

.measure-icon {
  width: 24px;
  height: 24px;
  color: #2E7D32;
  margin-right: 10px;
}

.measure-title {
  font-size: 16px;
  font-weight: 600;
  color: #333;
}

.measure-description {
  font-size: 14px;
  color: #666;
  margin-bottom: 15px;
  line-height: 1.5;
}

.measure-actions {
  display: flex;
  flex-direction: column;
  gap: 8px;
  margin-bottom: 15px;
}

.action-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
  color: #333;
}

.action-icon {
  width: 16px;
  height: 16px;
  color: #2E7D32;
}

.measure-progress {
  display: flex;
  align-items: center;
  gap: 10px;
}

.progress-bar {
  flex: 1;
  height: 8px;
  background: #e0e0e0;
  border-radius: 4px;
  overflow: hidden;
}

.progress-fill {
  height: 100%;
  background: linear-gradient(90deg, #2E7D32, #1B5E20);
  border-radius: 4px;
  transition: width 0.3s ease;
}

.progress-text {
  font-size: 12px;
  font-weight: 500;
  color: #2E7D32;
}

/* 开发规划 */
.plans-timeline {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.plan-item {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 25px;
  border-left: 4px solid #2E7D32;
  transition: all 0.3s ease;
}

.plan-item:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.plan-year {
  display: inline-block;
  background: #2E7D32;
  color: white;
  padding: 6px 15px;
  border-radius: 15px;
  font-size: 14px;
  font-weight: 600;
  margin-bottom: 15px;
}

.plan-title {
  font-size: 18px;
  font-weight: 600;
  color: #333;
  margin-bottom: 10px;
}

.plan-description {
  font-size: 14px;
  color: #666;
  margin-bottom: 20px;
  line-height: 1.5;
}

.plan-goals {
  display: flex;
  flex-direction: column;
  gap: 10px;
  margin-bottom: 15px;
}

.goal-item {
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 14px;
  color: #333;
}

.goal-icon {
  width: 16px;
  height: 16px;
  color: #2E7D32;
}

.plan-investment {
  font-size: 14px;
}

.investment-label {
  color: #666;
}

.investment-amount {
  color: #2E7D32;
  font-weight: 600;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .stats-grid {
    grid-template-columns: 1fr;
  }
  
  .terrain-grid {
    grid-template-columns: 1fr;
  }
  
  .water-resources-grid {
    grid-template-columns: 1fr;
  }
  
  .biodiversity-stats {
    grid-template-columns: 1fr;
  }
  
  .heritage-grid {
    grid-template-columns: 1fr;
  }
  
  .folklore-items {
    grid-template-columns: 1fr;
  }
  
  .scenic-grid {
    grid-template-columns: 1fr;
  }
  
  .facilities-stats {
    grid-template-columns: 1fr;
  }
  
  .measures-grid {
    grid-template-columns: 1fr;
  }
  
  .path-steps {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .page-header {
    padding: 20px;
  }
  
  .section-content {
    padding: 20px;
  }
}
</style>