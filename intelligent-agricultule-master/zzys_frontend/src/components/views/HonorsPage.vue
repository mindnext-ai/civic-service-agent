<template>
  <div class="honors-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <h2 class="page-title">下曲镇获得荣誉</h2>
      <p class="page-subtitle">砥砺前行，荣誉满载，见证发展历程</p>
    </div>

    <!-- 荣誉统计概览 -->
    <div class="stats-grid">
      <div class="stat-card primary">
        <div class="stat-icon">
          <Trophy class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ totalHonors }}</div>
          <div class="stat-label">累计荣誉</div>
          <div class="stat-change positive">
            <TrendingUp class="trend-icon" />
            近三年获得 {{ recentHonors }} 项
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">
          <Award class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ nationalHonors }}</div>
          <div class="stat-label">国家级荣誉</div>
          <div class="stat-change">
            含示范镇、先进单位等
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">
          <Medal class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ provincialHonors }}</div>
          <div class="stat-label">省级荣誉</div>
          <div class="stat-change">
            各领域表彰奖励
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">
          <Star class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ municipalHonors }}</div>
          <div class="stat-label">市县级荣誉</div>
          <div class="stat-change positive">
            连续多年获得表彰
          </div>
        </div>
      </div>
    </div>

    <!-- 荣誉展示区域 -->
    <div class="honors-sections">
      <!-- 重大荣誉 -->
      <div class="honors-section">
        <div class="section-header">
          <h3 class="section-title">
            <Crown class="section-icon" />
            重大荣誉成就
          </h3>
        </div>
        <div class="section-content">
          <div class="major-honors-container">
            <!-- 荣誉时间轴 -->
            <div class="honors-timeline">
              <div v-for="(honor, index) in majorHonors" :key="index" class="timeline-item">
                <div class="timeline-marker">
                  <div class="timeline-year">{{ honor.year }}</div>
                  <div class="timeline-dot" :style="{ backgroundColor: honor.color }"></div>
                  <div class="timeline-line" v-if="index < majorHonors.length - 1"></div>
                </div>
                <div class="timeline-content">
                  <div class="honor-card" :class="honor.level">
                    <div class="honor-header">
                      <div class="honor-level-badge" :class="honor.level">
                        <component :is="honor.icon" class="badge-icon" />
                        <span>{{ getLevelText(honor.level) }}</span>
                      </div>
                      <div class="honor-category">{{ honor.category }}</div>
                    </div>
                    <div class="honor-title">{{ honor.title }}</div>
                    <div class="honor-description">{{ honor.description }}</div>
                    <div class="honor-issuer">
                      <Building class="issuer-icon" />
                      <span>颁发单位：{{ honor.issuer }}</span>
                    </div>
                    <div class="honor-significance">
                      <div class="significance-title">重要意义：</div>
                      <div class="significance-content">{{ honor.significance }}</div>
                    </div>
                    <div class="honor-achievements">
                      <div v-for="(achievement, achIndex) in honor.achievements" :key="achIndex" class="achievement-tag">
                        {{ achievement }}
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 分类荣誉 -->
      <div class="honors-section">
        <div class="section-header">
          <h3 class="section-title">
            <Grid class="section-icon" />
            分类荣誉展示
          </h3>
        </div>
        <div class="section-content">
          <div class="category-honors-container">
            <!-- 荣誉分类导航 -->
            <div class="category-nav">
              <div 
                v-for="(category, index) in honorCategories" 
                :key="index"
                class="category-tab"
                :class="{ active: activeCategory === index }"
                @click="activeCategory = index"
              >
                <component :is="category.icon" class="tab-icon" />
                <span>{{ category.name }}</span>
                <div class="tab-count">{{ category.honors.length }}</div>
              </div>
            </div>

            <!-- 荣誉列表 -->
            <div class="category-honors-list">
              <div class="honors-grid">
                <div 
                  v-for="(honor, index) in honorCategories[activeCategory].honors" 
                  :key="index"
                  class="honor-item"
                >
                  <div class="honor-item-header">
                    <div class="honor-item-level" :class="honor.level">
                      <component :is="getLevelIcon(honor.level)" class="level-icon" />
                      <span>{{ getLevelText(honor.level) }}</span>
                    </div>
                    <div class="honor-item-year">{{ honor.year }}年</div>
                  </div>
                  <div class="honor-item-title">{{ honor.title }}</div>
                  <div class="honor-item-issuer">{{ honor.issuer }}</div>
                  <div class="honor-item-description">{{ honor.description }}</div>
                  <div class="honor-item-impact">
                    <div class="impact-title">产生影响：</div>
                    <div class="impact-content">{{ honor.impact }}</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 荣誉统计分析 -->
      <div class="honors-section">
        <div class="section-header">
          <h3 class="section-title">
            <BarChart class="section-icon" />
            荣誉统计分析
          </h3>
        </div>
        <div class="section-content">
          <div class="statistics-container">
            <!-- 年度获奖统计 -->
            <div class="annual-statistics">
              <h4 class="subsection-title">年度获奖统计</h4>
              <div class="annual-chart">
                <div class="chart-container">
                  <div v-for="(year, index) in annualStats" :key="index" class="year-bar">
                    <div class="bar-container">
                      <div class="bar-fill" :style="{ height: (year.count / maxYearCount) * 100 + '%' }"></div>
                      <div class="bar-value">{{ year.count }}</div>
                    </div>
                    <div class="bar-label">{{ year.year }}</div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 级别分布统计 -->
            <div class="level-distribution">
              <h4 class="subsection-title">荣誉级别分布</h4>
              <div class="distribution-chart">
                <div v-for="(level, index) in levelDistribution" :key="index" class="distribution-item">
                  <div class="distribution-info">
                    <component :is="level.icon" class="distribution-icon" />
                    <div class="distribution-details">
                      <div class="distribution-name">{{ level.name }}</div>
                      <div class="distribution-count">{{ level.count }}项</div>
                    </div>
                  </div>
                  <div class="distribution-bar">
                    <div 
                      class="distribution-fill" 
                      :style="{ 
                        width: (level.count / totalHonors) * 100 + '%',
                        backgroundColor: level.color 
                      }"
                    ></div>
                  </div>
                  <div class="distribution-percentage">
                    {{ ((level.count / totalHonors) * 100).toFixed(1) }}%
                  </div>
                </div>
              </div>
            </div>

            <!-- 领域分布统计 -->
            <div class="field-distribution">
              <h4 class="subsection-title">获奖领域分布</h4>
              <div class="field-stats">
                <div v-for="(field, index) in fieldStats" :key="index" class="field-item">
                  <div class="field-icon-container">
                    <component :is="field.icon" class="field-icon" />
                  </div>
                  <div class="field-content">
                    <div class="field-name">{{ field.name }}</div>
                    <div class="field-count">{{ field.count }}项荣誉</div>
                    <div class="field-percentage">占比 {{ ((field.count / totalHonors) * 100).toFixed(1) }}%</div>
                  </div>
                  <div class="field-progress">
                    <div class="progress-circle" :style="{ '--progress': (field.count / totalHonors) * 100 + '%' }">
                      <div class="progress-text">{{ field.count }}</div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 荣誉影响力 -->
      <div class="honors-section">
        <div class="section-header">
          <h3 class="section-title">
            <Zap class="section-icon" />
            荣誉影响力
          </h3>
        </div>
        <div class="section-content">
          <div class="impact-container">
            <!-- 社会影响 -->
            <div class="social-impact">
              <h4 class="subsection-title">社会影响力</h4>
              <div class="impact-metrics">
                <div v-for="(metric, index) in socialImpactMetrics" :key="index" class="impact-metric">
                  <div class="metric-icon-container">
                    <component :is="metric.icon" class="metric-icon" />
                  </div>
                  <div class="metric-content">
                    <div class="metric-value">{{ metric.value }}</div>
                    <div class="metric-label">{{ metric.label }}</div>
                    <div class="metric-description">{{ metric.description }}</div>
                  </div>
                  <div class="metric-trend" :class="metric.trend">
                    <component :is="metric.trend === 'up' ? TrendingUp : TrendingDown" class="trend-icon" />
                    <span>{{ metric.change }}</span>
                  </div>
                </div>
              </div>
            </div>

            <!-- 发展成果 -->
            <div class="development-achievements">
              <h4 class="subsection-title">发展成果展示</h4>
              <div class="achievements-showcase">
                <div v-for="(achievement, index) in developmentAchievements" :key="index" class="achievement-card">
                  <div class="achievement-header">
                    <component :is="achievement.icon" class="achievement-icon" />
                    <div class="achievement-title">{{ achievement.title }}</div>
                  </div>
                  <div class="achievement-content">
                    <div class="achievement-description">{{ achievement.description }}</div>
                    <div class="achievement-highlights">
                      <div v-for="(highlight, hIndex) in achievement.highlights" :key="hIndex" class="highlight-item">
                        <CheckCircle class="highlight-icon" />
                        <span>{{ highlight }}</span>
                      </div>
                    </div>
                  </div>
                  <div class="achievement-stats">
                    <div v-for="(stat, statIndex) in achievement.stats" :key="statIndex" class="achievement-stat">
                      <div class="stat-number">{{ stat.value }}</div>
                      <div class="stat-label">{{ stat.label }}</div>
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 媒体报道 -->
            <div class="media-coverage">
              <h4 class="subsection-title">媒体关注报道</h4>
              <div class="media-reports">
                <div v-for="(report, index) in mediaReports" :key="index" class="media-report">
                  <div class="report-header">
                    <component :is="report.icon" class="report-icon" />
                    <div class="report-info">
                      <div class="report-title">{{ report.title }}</div>
                      <div class="report-media">{{ report.media }}</div>
                      <div class="report-date">{{ report.date }}</div>
                    </div>
                    <div class="report-type" :class="report.type">{{ getReportTypeText(report.type) }}</div>
                  </div>
                  <div class="report-content">
                    <div class="report-summary">{{ report.summary }}</div>
                    <div class="report-keywords">
                      <div v-for="(keyword, kIndex) in report.keywords" :key="kIndex" class="keyword-tag">
                        {{ keyword }}
                      </div>
                    </div>
                  </div>
                  <div class="report-impact">
                    <div class="impact-metrics">
                      <div class="impact-item">
                        <Eye class="impact-icon" />
                        <span>阅读量：{{ report.views.toLocaleString() }}</span>
                      </div>
                      <div class="impact-item">
                        <Share class="impact-icon" />
                        <span>转发量：{{ report.shares.toLocaleString() }}</span>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 未来展望 -->
      <div class="honors-section">
        <div class="section-header">
          <h3 class="section-title">
            <Target class="section-icon" />
            未来发展展望
          </h3>
        </div>
        <div class="section-content">
          <div class="future-outlook">
            <!-- 发展目标 -->
            <div class="development-goals">
              <h4 class="subsection-title">发展目标</h4>
              <div class="goals-container">
                <div v-for="(goal, index) in futureGoals" :key="index" class="goal-card">
                  <div class="goal-timeline">
                    <div class="goal-year">{{ goal.year }}</div>
                    <div class="goal-period">{{ goal.period }}</div>
                  </div>
                  <div class="goal-content">
                    <div class="goal-title">{{ goal.title }}</div>
                    <div class="goal-description">{{ goal.description }}</div>
                    <div class="goal-targets">
                      <div v-for="(target, tIndex) in goal.targets" :key="tIndex" class="target-item">
                        <ArrowRight class="target-icon" />
                        <span>{{ target }}</span>
                      </div>
                    </div>
                  </div>
                  <div class="goal-progress">
                    <div class="progress-label">目标进度</div>
                    <div class="progress-bar">
                      <div class="progress-fill" :style="{ width: goal.progress + '%' }"></div>
                    </div>
                    <div class="progress-text">{{ goal.progress }}%</div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 努力方向 -->
            <div class="effort-directions">
              <h4 class="subsection-title">努力方向</h4>
              <div class="directions-grid">
                <div v-for="(direction, index) in effortDirections" :key="index" class="direction-item">
                  <div class="direction-icon-container">
                    <component :is="direction.icon" class="direction-icon" />
                  </div>
                  <div class="direction-content">
                    <div class="direction-title">{{ direction.title }}</div>
                    <div class="direction-description">{{ direction.description }}</div>
                    <div class="direction-actions">
                      <div v-for="(action, aIndex) in direction.actions" :key="aIndex" class="action-item">
                        <Dot class="action-icon" />
                        <span>{{ action }}</span>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 期望成果 -->
            <div class="expected-outcomes">
              <h4 class="subsection-title">期望成果</h4>
              <div class="outcomes-showcase">
                <div class="outcomes-summary">
                  <div class="summary-text">
                    通过持续努力和创新发展，下曲镇将在各个领域取得更多突破性成就，
                    为建设现代化美丽乡镇、实现高质量发展贡献更大力量。
                  </div>
                </div>
                <div class="outcomes-highlights">
                  <div v-for="(outcome, index) in expectedOutcomes" :key="index" class="outcome-highlight">
                    <component :is="outcome.icon" class="outcome-icon" />
                    <div class="outcome-text">{{ outcome.text }}</div>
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
import { ref, computed } from 'vue'
import { 
  Trophy, Award, Medal, Star, Crown, Grid, BarChart, Zap, Target,
  TrendingUp, TrendingDown, Building, CheckCircle, Eye, Share, ArrowRight, Dot,
  Leaf, Factory, Users, GraduationCap, Heart, Shield, Lightbulb, Globe,
  Newspaper, Tv, Radio,
} from 'lucide-vue-next'

// 基础统计数据
const totalHonors = ref(156)
const recentHonors = ref(45)
const nationalHonors = ref(8)
const provincialHonors = ref(28)
const municipalHonors = ref(120)

// 当前激活的分类
const activeCategory = ref(0)

// 重大荣誉
const majorHonors = ref([
  {
    year: 2023,
    title: '全国乡村振兴示范镇',
    category: '乡村振兴',
    level: 'national',
    color: '#D32F2F',
    icon: Trophy,
    issuer: '农业农村部',
    description: '在乡村振兴战略实施中表现突出，成为全国示范典型',
    significance: '这是下曲镇在乡村振兴领域获得的最高荣誉，标志着我镇在农业现代化、农村美丽化、农民富裕化方面取得了显著成效',
    achievements: ['产业兴旺', '生态宜居', '乡风文明', '治理有效', '生活富裕']
  },
  {
    year: 2022,
    title: '省级生态文明建设示范镇',
    category: '生态环保',
    level: 'provincial',
    color: '#388E3C',
    icon: Leaf,
    issuer: '省生态环境厅',
    description: '在生态环境保护和生态文明建设方面成效显著',
    significance: '体现了我镇在绿色发展、环境保护、生态建设方面的突出成就，为全省提供了可复制的经验模式',
    achievements: ['森林覆盖率提升', '水质达标率100%', '空气质量优良', '绿色发展']
  },
  {
    year: 2021,
    title: '全国文明镇',
    category: '精神文明',
    level: 'national',
    color: '#1976D2',
    icon: Heart,
    issuer: '中央文明委',
    description: '在精神文明建设方面表现优异，获得国家级表彰',
    significance: '这是精神文明建设领域的最高荣誉，体现了我镇在思想道德建设、文化建设、社会风尚等方面的全面进步',
    achievements: ['道德风尚良好', '文化生活丰富', '社会秩序井然', '环境优美整洁']
  },
  {
    year: 2020,
    title: '省级特色小镇',
    category: '特色发展',
    level: 'provincial',
    color: '#FF8F00',
    icon: Star,
    issuer: '省发展改革委',
    description: '在特色产业发展和小镇建设方面具有典型示范意义',
    significance: '标志着我镇在产业特色化、功能现代化、环境生态化方面达到了省级先进水平',
    achievements: ['产业特色鲜明', '功能配套完善', '环境优美宜居', '发展活力强劲']
  }
])

// 荣誉分类
const honorCategories = ref([
  {
    name: '乡村振兴',
    icon: Leaf,
    honors: [
      {
        title: '全国乡村振兴示范镇',
        level: 'national',
        year: 2023,
        issuer: '农业农村部',
        description: '在乡村振兴战略实施中表现突出',
        impact: '带动周边地区乡村振兴发展，成为全国学习典型'
      },
      {
        title: '省级农业现代化示范镇',
        level: 'provincial',
        year: 2022,
        issuer: '省农业农村厅',
        description: '农业现代化水平显著提升',
        impact: '推动农业产业升级，提高农民收入水平'
      },
      {
        title: '市级美丽乡村建设先进镇',
        level: 'municipal',
        year: 2021,
        issuer: '市政府',
        description: '美丽乡村建设成效显著',
        impact: '改善农村人居环境，提升村民生活品质'
      }
    ]
  },
  {
    name: '经济发展',
    icon: Factory,
    honors: [
      {
        title: '省级经济发展先进镇',
        level: 'provincial',
        year: 2023,
        issuer: '省政府',
        description: '经济发展速度和质量并重',
        impact: '促进区域经济协调发展，增强发展活力'
      },
      {
        title: '市级招商引资先进单位',
        level: 'municipal',
        year: 2022,
        issuer: '市商务局',
        description: '招商引资工作成效突出',
        impact: '吸引优质项目落地，推动产业结构优化'
      },
      {
        title: '县级工业发展突出贡献奖',
        level: 'county',
        year: 2021,
        issuer: '县政府',
        description: '工业发展贡献突出',
        impact: '推动工业转型升级，增强经济发展动力'
      }
    ]
  },
  {
    name: '社会治理',
    icon: Shield,
    honors: [
      {
        title: '全国平安建设先进镇',
        level: 'national',
        year: 2022,
        issuer: '中央政法委',
        description: '平安建设工作成效显著',
        impact: '维护社会稳定，提升群众安全感'
      },
      {
        title: '省级社会治理创新示范镇',
        level: 'provincial',
        year: 2021,
        issuer: '省委政法委',
        description: '社会治理创新成果突出',
        impact: '提升治理效能，促进社会和谐'
      },
      {
        title: '市级信访工作先进单位',
        level: 'municipal',
        year: 2020,
        issuer: '市信访局',
        description: '信访工作规范有效',
        impact: '化解社会矛盾，维护群众权益'
      }
    ]
  },
  {
    name: '教育文化',
    icon: GraduationCap,
    honors: [
      {
        title: '省级教育工作先进镇',
        level: 'provincial',
        year: 2023,
        issuer: '省教育厅',
        description: '教育事业发展成效显著',
        impact: '提升教育质量，促进人才培养'
      },
      {
        title: '市级文化建设示范镇',
        level: 'municipal',
        year: 2022,
        issuer: '市文旅局',
        description: '文化建设工作突出',
        impact: '丰富群众文化生活，传承优秀文化'
      },
      {
        title: '县级体育工作先进单位',
        level: 'county',
        year: 2021,
        issuer: '县体育局',
        description: '体育事业发展良好',
        impact: '提升群众身体素质，促进全民健身'
      }
    ]
  }
])

// 年度统计
const annualStats = ref([
  { year: '2019', count: 18 },
  { year: '2020', count: 22 },
  { year: '2021', count: 28 },
  { year: '2022', count: 35 },
  { year: '2023', count: 42 }
])

const maxYearCount = computed(() => Math.max(...annualStats.value.map(item => item.count)))

// 级别分布
const levelDistribution = ref([
  { name: '国家级', count: 8, color: '#D32F2F', icon: Trophy },
  { name: '省级', count: 28, color: '#1976D2', icon: Award },
  { name: '市级', count: 65, color: '#388E3C', icon: Medal },
  { name: '县级', count: 55, color: '#FF8F00', icon: Star }
])

// 领域统计
const fieldStats = ref([
  { name: '乡村振兴', count: 35, icon: Leaf },
  { name: '经济发展', count: 42, icon: Factory },
  { name: '社会治理', count: 28, icon: Shield },
  { name: '教育文化', count: 25, icon: GraduationCap },
  { name: '生态环保', count: 18, icon: Heart },
  { name: '创新发展', count: 8, icon: Lightbulb }
])

// 社会影响力指标
const socialImpactMetrics = ref([
  {
    label: '知名度提升',
    value: '85%',
    description: '在全省乡镇中的知名度排名',
    trend: 'up',
    change: '较去年提升15%',
    icon: Globe
  },
  {
    label: '投资吸引力',
    value: '92分',
    description: '投资环境综合评价得分',
    trend: 'up',
    change: '较去年提升8分',
    icon: TrendingUp
  },
  {
    label: '人才吸引力',
    value: '78%',
    description: '高层次人才引进成功率',
    trend: 'up',
    change: '较去年提升12%',
    icon: Users
  },
  {
    label: '品牌价值',
    value: '8.5亿',
    description: '区域品牌价值评估',
    trend: 'up',
    change: '较去年增长20%',
    icon: Award
  }
])

// 发展成果
const developmentAchievements = ref([
  {
    title: '产业发展成果',
    description: '形成了以现代农业、特色工业、生态旅游为主导的产业体系',
    icon: Factory,
    highlights: [
      '农业产值年均增长12%',
      '工业产值突破50亿元',
      '旅游收入达到8000万元',
      '三产融合发展态势良好'
    ],
    stats: [
      { value: '50亿', label: '工业产值' },
      { value: '8000万', label: '旅游收入' },
      { value: '12%', label: '农业增长率' }
    ]
  },
  {
    title: '民生改善成果',
    description: '在教育、医疗、养老、住房等民生领域取得显著进步',
    icon: Heart,
    highlights: [
      '教育质量稳步提升',
      '医疗服务不断完善',
      '养老保障全面覆盖',
      '住房条件明显改善'
    ],
    stats: [
      { value: '98%', label: '医保覆盖率' },
      { value: '100%', label: '义务教育普及率' },
      { value: '95%', label: '群众满意度' }
    ]
  },
  {
    title: '生态建设成果',
    description: '生态环境质量持续改善，绿色发展理念深入人心',
    icon: Leaf,
    highlights: [
      '森林覆盖率达到34.2%',
      '水质达标率100%',
      '空气质量优良天数95%',
      '绿色发展水平不断提升'
    ],
    stats: [
      { value: '34.2%', label: '森林覆盖率' },
      { value: '100%', label: '水质达标率' },
      { value: '95%', label: '空气优良率' }
    ]
  }
])

// 媒体报道
const mediaReports = ref([
  {
    title: '下曲镇：乡村振兴的生动实践',
    media: '人民日报',
    date: '2023年8月15日',
    type: 'national',
    icon: Newspaper,
    summary: '深度报道下曲镇在乡村振兴战略实施中的创新做法和显著成效',
    keywords: ['乡村振兴', '产业发展', '生态建设', '民生改善'],
    views: 850000,
    shares: 12500
  },
  {
    title: '绿色发展的下曲样本',
    media: '省电视台',
    date: '2023年6月20日',
    type: 'provincial',
    icon: Tv,
    summary: '专题报道下曲镇在生态文明建设和绿色发展方面的经验做法',
    keywords: ['绿色发展', '生态文明', '环境保护', '可持续发展'],
    views: 320000,
    shares: 5800
  },
  {
    title: '特色产业助力乡村振兴',
    media: '市广播电台',
    date: '2023年4月10日',
    type: 'municipal',
    icon: Radio,
    summary: '介绍下曲镇特色农业产业发展和农民增收致富的成功经验',
    keywords: ['特色农业', '产业发展', '农民增收', '致富经验'],
    views: 180000,
    shares: 3200
  }
])

// 未来目标
const futureGoals = ref([
  {
    year: 2025,
    period: '近期目标',
    title: '建成现代化美丽乡镇',
    description: '全面建成产业兴旺、生态宜居、乡风文明、治理有效、生活富裕的现代化美丽乡镇',
    progress: 75,
    targets: [
      '农民人均收入达到3.5万元',
      '森林覆盖率提升到40%',
      '数字化治理覆盖率100%',
      '获得更多国家级荣誉'
    ]
  },
  {
    year: 2030,
    period: '中期目标',
    title: '打造乡村振兴标杆',
    description: '成为全国乡村振兴的标杆和典型，在各个领域都达到先进水平',
    progress: 45,
    targets: [
      '建成国家级特色小镇',
      '获得联合国人居奖',
      '成为国际交流示范点',
      '实现碳中和目标'
    ]
  }
])

// 努力方向
const effortDirections = ref([
  {
    title: '持续创新发展',
    description: '在各个领域不断创新，保持发展活力',
    icon: Lightbulb,
    actions: [
      '加强科技创新投入',
      '培育创新创业人才',
      '建设创新平台载体',
      '完善创新体制机制'
    ]
  },
  {
    title: '深化改革开放',
    description: '通过改革开放释放发展动力',
    icon: Globe,
    actions: [
      '深化行政体制改革',
      '扩大对外开放合作',
      '优化营商环境',
      '推进制度创新'
    ]
  },
  {
    title: '强化品牌建设',
    description: '打造具有影响力的区域品牌',
    icon: Award,
    actions: [
      '提升品牌知名度',
      '加强品牌保护',
      '扩大品牌影响',
      '创新品牌营销'
    ]
  },
  {
    title: '促进协调发展',
    description: '实现各领域协调均衡发展',
    icon: Target,
    actions: [
      '统筹城乡发展',
      '促进区域协调',
      '推进产业融合',
      '实现共同富裕'
    ]
  }
])

// 期望成果
const expectedOutcomes = ref([
  { icon: Trophy, text: '获得更多国家级荣誉表彰' },
  { icon: Star, text: '成为全国知名的示范典型' },
  { icon: Globe, text: '扩大国际影响力和知名度' },
  { icon: Heart, text: '实现人民群众更加幸福美好的生活' }
])

// 获取级别文本
const getLevelText = (level) => {
  const levelMap = {
    'national': '国家级',
    'provincial': '省级',
    'municipal': '市级',
    'county': '县级'
  }
  return levelMap[level] || '未知'
}

// 获取级别图标
const getLevelIcon = (level) => {
  const iconMap = {
    'national': Trophy,
    'provincial': Award,
    'municipal': Medal,
    'county': Star
  }
  return iconMap[level] || Star
}

// 获取报道类型文本
const getReportTypeText = (type) => {
  const typeMap = {
    'national': '国家级媒体',
    'provincial': '省级媒体',
    'municipal': '市级媒体',
    'county': '县级媒体'
  }
  return typeMap[type] || '未知'
}
</script>

<style scoped>
.honors-page {
  width: 100%;
  background-color: #f5f7fa;
  min-height: 100%;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #7B1FA2 0%, #4A148C 100%);
  color: white;
  padding: 30px;
  border-radius: 8px;
  margin-bottom: 30px;
  box-shadow: 0 4px 20px rgba(123, 31, 162, 0.3);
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
  border-left-color: #7B1FA2;
  background: linear-gradient(135deg, #F3E5F5 0%, #E1BEE7 100%);
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  background: linear-gradient(135deg, #7B1FA2 0%, #4A148C 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 20px;
}

.stat-card.primary .stat-icon {
  background: linear-gradient(135deg, #4A148C 0%, #7B1FA2 100%);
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
  color: #7B1FA2;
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

/* 荣誉部分 */
.honors-sections {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.honors-section {
  background: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
}

.section-header {
  background: linear-gradient(135deg, #7B1FA2 0%, #4A148C 100%);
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
  color: #7B1FA2;
  margin-bottom: 20px;
  text-align: center;
}

/* 重大荣誉时间轴 */
.honors-timeline {
  display: flex;
  flex-direction: column;
  gap: 40px;
}

.timeline-item {
  display: flex;
  align-items: flex-start;
  gap: 30px;
}

.timeline-marker {
  display: flex;
  flex-direction: column;
  align-items: center;
  margin-top: 10px;
}

.timeline-year {
  background: #7B1FA2;
  color: white;
  padding: 8px 15px;
  border-radius: 20px;
  font-size: 14px;
  font-weight: 600;
  margin-bottom: 10px;
}

.timeline-dot {
  width: 20px;
  height: 20px;
  border-radius: 50%;
  border: 4px solid white;
  box-shadow: 0 0 0 2px #e0e0e0;
}

.timeline-line {
  width: 2px;
  height: 60px;
  background: #e0e0e0;
  margin-top: 15px;
}

.timeline-content {
  flex: 1;
}

.honor-card {
  background: #f8f9fa;
  border-radius: 12px;
  padding: 25px;
  transition: all 0.3s ease;
  border-left: 4px solid #e0e0e0;
}

.honor-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 8px 25px rgba(0, 0, 0, 0.15);
}

.honor-card.national {
  border-left-color: #D32F2F;
  background: linear-gradient(135deg, #FFEBEE 0%, #FFCDD2 100%);
}

.honor-card.provincial {
  border-left-color: #1976D2;
  background: linear-gradient(135deg, #E3F2FD 0%, #BBDEFB 100%);
}

.honor-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.honor-level-badge {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 6px 12px;
  border-radius: 20px;
  font-size: 12px;
  font-weight: 600;
}

.honor-level-badge.national {
  background: #D32F2F;
  color: white;
}

.honor-level-badge.provincial {
  background: #1976D2;
  color: white;
}

.badge-icon {
  width: 16px;
  height: 16px;
}

.honor-category {
  padding: 4px 12px;
  background: #7B1FA2;
  color: white;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.honor-title {
  font-size: 20px;
  font-weight: 700;
  color: #333;
  margin-bottom: 10px;
}

.honor-description {
  font-size: 16px;
  color: #666;
  margin-bottom: 15px;
  line-height: 1.5;
}

.honor-issuer {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
  color: #666;
  margin-bottom: 15px;
}

.issuer-icon {
  width: 16px;
  height: 16px;
}

.honor-significance {
  background: white;
  border-radius: 8px;
  padding: 15px;
  margin-bottom: 15px;
}

.significance-title {
  font-size: 14px;
  font-weight: 600;
  color: #333;
  margin-bottom: 8px;
}

.significance-content {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
}

.honor-achievements {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.achievement-tag {
  padding: 6px 12px;
  background: #E8F5E8;
  color: #2E7D32;
  border-radius: 15px;
  font-size: 12px;
  font-weight: 500;
}

/* 分类荣誉 */
.category-honors-container {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.category-nav {
  display: flex;
  gap: 10px;
  flex-wrap: wrap;
  justify-content: center;
}

.category-tab {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 12px 20px;
  background: #f8f9fa;
  border-radius: 25px;
  cursor: pointer;
  transition: all 0.3s ease;
  border: 2px solid transparent;
}

.category-tab:hover {
  background: #e9ecef;
}

.category-tab.active {
  background: #7B1FA2;
  color: white;
  border-color: #7B1FA2;
}

.tab-icon {
  width: 18px;
  height: 18px;
}

.tab-count {
  background: rgba(255, 255, 255, 0.2);
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
  font-weight: 600;
}

.category-tab:not(.active) .tab-count {
  background: #7B1FA2;
  color: white;
}

.honors-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(350px, 1fr));
  gap: 20px;
}

.honor-item {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  transition: all 0.3s ease;
}

.honor-item:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.honor-item-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.honor-item-level {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 4px 10px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.honor-item-level.national {
  background: #FFEBEE;
  color: #D32F2F;
}

.honor-item-level.provincial {
  background: #E3F2FD;
  color: #1976D2;
}

.honor-item-level.municipal {
  background: #E8F5E8;
  color: #2E7D32;
}

.honor-item-level.county {
  background: #FFF3E0;
  color: #F57C00;
}

.level-icon {
  width: 14px;
  height: 14px;
}

.honor-item-year {
  font-size: 14px;
  color: #666;
}

.honor-item-title {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 8px;
}

.honor-item-issuer {
  font-size: 14px;
  color: #7B1FA2;
  margin-bottom: 10px;
}

.honor-item-description {
  font-size: 14px;
  color: #666;
  margin-bottom: 15px;
  line-height: 1.5;
}

.honor-item-impact {
  background: white;
  border-radius: 6px;
  padding: 12px;
}

.impact-title {
  font-size: 13px;
  font-weight: 600;
  color: #333;
  margin-bottom: 6px;
}

.impact-content {
  font-size: 13px;
  color: #666;
  line-height: 1.4;
}

/* 统计分析 */
.statistics-container {
  display: flex;
  flex-direction: column;
  gap: 40px;
}

.annual-chart {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
}

.chart-container {
  display: flex;
  align-items: end;
  justify-content: space-around;
  height: 200px;
  gap: 15px;
}

.year-bar {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 10px;
}

.bar-container {
  position: relative;
  width: 40px;
  height: 150px;
  background: #e0e0e0;
  border-radius: 4px;
  overflow: hidden;
  display: flex;
  align-items: end;
}

.bar-fill {
  width: 100%;
  background: linear-gradient(to top, #7B1FA2, #9C27B0);
  border-radius: 4px;
  transition: height 0.3s ease;
  position: relative;
}

.bar-value {
  position: absolute;
  top: -25px;
  left: 50%;
  transform: translateX(-50%);
  font-size: 12px;
  font-weight: 600;
  color: #333;
}

.bar-label {
  font-size: 14px;
  color: #666;
  font-weight: 500;
}

.distribution-chart {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.distribution-item {
  display: flex;
  align-items: center;
  gap: 15px;
  background: #f8f9fa;
  border-radius: 8px;
  padding: 15px;
}

.distribution-info {
  display: flex;
  align-items: center;
  gap: 12px;
  min-width: 150px;
}

.distribution-icon {
  width: 24px;
  height: 24px;
  color: #7B1FA2;
}

.distribution-details {
  display: flex;
  flex-direction: column;
  gap: 2px;
}

.distribution-name {
  font-size: 14px;
  font-weight: 600;
  color: #333;
}

.distribution-count {
  font-size: 12px;
  color: #666;
}

.distribution-bar {
  flex: 1;
  height: 8px;
  background: #e0e0e0;
  border-radius: 4px;
  overflow: hidden;
}

.distribution-fill {
  height: 100%;
  border-radius: 4px;
  transition: width 0.3s ease;
}

.distribution-percentage {
  font-size: 14px;
  font-weight: 600;
  color: #333;
  min-width: 50px;
  text-align: right;
}

.field-stats {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 20px;
}

.field-item {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  align-items: center;
  gap: 15px;
  transition: all 0.3s ease;
}

.field-item:hover {
  background: white;
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.1);
}

.field-icon-container {
  width: 50px;
  height: 50px;
  border-radius: 8px;
  background: linear-gradient(135deg, #7B1FA2, #4A148C);
  display: flex;
  align-items: center;
  justify-content: center;
}

.field-icon {
  width: 24px;
  height: 24px;
  color: white;
}

.field-content {
  flex: 1;
}

.field-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 5px;
}

.field-count {
  font-size: 14px;
  color: #7B1FA2;
  margin-bottom: 5px;
}

.field-percentage {
  font-size: 12px;
  color: #666;
}

.field-progress {
  position: relative;
}

.progress-circle {
  width: 60px;
  height: 60px;
  border-radius: 50%;
  background: conic-gradient(#7B1FA2 var(--progress), #e0e0e0 var(--progress));
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
}

.progress-circle::before {
  content: '';
  width: 40px;
  height: 40px;
  border-radius: 50%;
  background: #f8f9fa;
  position: absolute;
}

.progress-text {
  font-size: 14px;
  font-weight: 600;
  color: #333;
  position: relative;
  z-index: 1;
}

/* 荣誉影响力 */
.impact-container {
  display: flex;
  flex-direction: column;
  gap: 40px;
}

.impact-metrics {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.impact-metric {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  align-items: center;
  gap: 15px;
  transition: all 0.3s ease;
}

.impact-metric:hover {
  background: white;
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.1);
}

.metric-icon-container {
  width: 50px;
  height: 50px;
  border-radius: 8px;
  background: linear-gradient(135deg, #7B1FA2, #4A148C);
  display: flex;
  align-items: center;
  justify-content: center;
}

.metric-icon {
  width: 24px;
  height: 24px;
  color: white;
}

.metric-content {
  flex: 1;
}

.metric-value {
  font-size: 20px;
  font-weight: 700;
  color: #7B1FA2;
  margin-bottom: 5px;
}

.metric-label {
  font-size: 14px;
  color: #333;
  margin-bottom: 5px;
}

.metric-description {
  font-size: 12px;
  color: #666;
}

.metric-trend {
  display: flex;
  align-items: center;
  gap: 5px;
  font-size: 12px;
  font-weight: 500;
}

.metric-trend.up {
  color: #2E7D32;
}

.achievements-showcase {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(350px, 1fr));
  gap: 20px;
}

.achievement-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  transition: all 0.3s ease;
}

.achievement-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.achievement-header {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 15px;
}

.achievement-icon {
  width: 40px;
  height: 40px;
  color: white;
  background: #7B1FA2;
  border-radius: 8px;
  padding: 8px;
}

.achievement-title {
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

.achievement-content {
  margin-bottom: 15px;
}

.achievement-description {
  font-size: 14px;
  color: #666;
  margin-bottom: 15px;
  line-height: 1.5;
}

.achievement-highlights {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.highlight-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 13px;
  color: #333;
}

.highlight-icon {
  width: 14px;
  height: 14px;
  color: #2E7D32;
}

.achievement-stats {
  display: flex;
  justify-content: space-around;
  background: white;
  border-radius: 6px;
  padding: 15px;
}

.achievement-stat {
  text-align: center;
}

.stat-number {
  font-size: 18px;
  font-weight: 700;
  color: #7B1FA2;
}

.stat-label {
  font-size: 12px;
  color: #666;
}

/* 媒体报道 */
.media-reports {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.media-report {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  transition: all 0.3s ease;
}

.media-report:hover {
  background: white;
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.1);
}

.report-header {
  display: flex;
  align-items: center;
  gap: 15px;
  margin-bottom: 15px;
}

.report-icon {
  width: 40px;
  height: 40px;
  color: white;
  background: #FF8F00;
  border-radius: 8px;
  padding: 8px;
}

.report-info {
  flex: 1;
}

.report-title {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 5px;
}

.report-media {
  font-size: 14px;
  color: #FF8F00;
  margin-bottom: 3px;
}

.report-date {
  font-size: 12px;
  color: #666;
}

.report-type {
  padding: 4px 8px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.report-type.national {
  background: #FFEBEE;
  color: #D32F2F;
}

.report-type.provincial {
  background: #E3F2FD;
  color: #1976D2;
}

.report-type.municipal {
  background: #E8F5E8;
  color: #2E7D32;
}

.report-content {
  margin-bottom: 15px;
}

.report-summary {
  font-size: 14px;
  color: #666;
  margin-bottom: 10px;
  line-height: 1.5;
}

.report-keywords {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.keyword-tag {
  padding: 4px 8px;
  background: #F3E5F5;
  color: #7B1FA2;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.report-impact {
  background: white;
  border-radius: 6px;
  padding: 12px;
}

.impact-metrics {
  display: flex;
  gap: 20px;
}

.impact-item {
  display: flex;
  align-items: center;
  gap: 5px;
  font-size: 12px;
  color: #666;
}

.impact-icon {
  width: 14px;
  height: 14px;
}

/* 未来展望 */
.future-outlook {
  display: flex;
  flex-direction: column;
  gap: 40px;
}

.goals-container {
  display: flex;
  flex-direction: column;
  gap: 25px;
}

.goal-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 25px;
  display: flex;
  gap: 20px;
  transition: all 0.3s ease;
}

.goal-card:hover {
  background: white;
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.goal-timeline {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 5px;
  min-width: 80px;
}

.goal-year {
  background: #7B1FA2;
  color: white;
  padding: 8px 12px;
  border-radius: 15px;
  font-size: 16px;
  font-weight: 600;
}

.goal-period {
  font-size: 12px;
  color: #666;
}

.goal-content {
  flex: 1;
}

.goal-title {
  font-size: 18px;
  font-weight: 600;
  color: #333;
  margin-bottom: 10px;
}

.goal-description {
  font-size: 14px;
  color: #666;
  margin-bottom: 15px;
  line-height: 1.5;
}

.goal-targets {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.target-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
  color: #333;
}

.target-icon {
  width: 16px;
  height: 16px;
  color: #7B1FA2;
}

.goal-progress {
  display: flex;
  flex-direction: column;
  gap: 8px;
  min-width: 120px;
}

.progress-label {
  font-size: 12px;
  color: #666;
  text-align: center;
}

.progress-bar {
  height: 8px;
  background: #e0e0e0;
  border-radius: 4px;
  overflow: hidden;
}

.progress-fill {
  height: 100%;
  background: linear-gradient(90deg, #7B1FA2, #4A148C);
  border-radius: 4px;
  transition: width 0.3s ease;
}

.progress-text {
  font-size: 12px;
  font-weight: 500;
  color: #7B1FA2;
  text-align: center;
}

.directions-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.direction-item {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  transition: all 0.3s ease;
}

.direction-item:hover {
  background: white;
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.1);
}

.direction-icon-container {
  width: 50px;
  height: 50px;
  border-radius: 8px;
  background: linear-gradient(135deg, #7B1FA2, #4A148C);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 15px;
}

.direction-icon {
  width: 24px;
  height: 24px;
  color: white;
}

.direction-content {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.direction-title {
  font-size: 16px;
  font-weight: 600;
  color: #333;
}

.direction-description {
  font-size: 14px;
  color: #666;
  line-height: 1.5;
}

.direction-actions {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.action-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 13px;
  color: #333;
}

.action-icon {
  width: 14px;
  height: 14px;
  color: #7B1FA2;
}

.expected-outcomes {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 25px;
}

.outcomes-showcase {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.outcomes-summary {
  text-align: center;
  margin-bottom: 20px;
}

.summary-text {
  font-size: 16px;
  color: #666;
  line-height: 1.6;
  max-width: 800px;
  margin: 0 auto;
}

.outcomes-highlights {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 15px;
}

.outcome-highlight {
  background: white;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  align-items: center;
  gap: 15px;
  transition: all 0.3s ease;
}

.outcome-highlight:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.outcome-icon {
  width: 40px;
  height: 40px;
  color: white;
  background: #7B1FA2;
  border-radius: 8px;
  padding: 8px;
}

.outcome-text {
  font-size: 14px;
  color: #333;
  font-weight: 500;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .stats-grid {
    grid-template-columns: 1fr;
  }
  
  .timeline-item {
    flex-direction: column;
    gap: 15px;
  }
  
  .timeline-marker {
    flex-direction: row;
    gap: 15px;
  }
  
  .timeline-line {
    width: 40px;
    height: 2px;
    margin-top: 0;
  }
  
  .category-nav {
    flex-direction: column;
  }
  
  .honors-grid {
    grid-template-columns: 1fr;
  }
  
  .chart-container {
    height: 150px;
  }
  
  .field-stats {
    grid-template-columns: 1fr;
  }
  
  .impact-metrics {
    grid-template-columns: 1fr;
  }
  
  .achievements-showcase {
    grid-template-columns: 1fr;
  }
  
  .directions-grid {
    grid-template-columns: 1fr;
  }
  
  .outcomes-highlights {
    grid-template-columns: 1fr;
  }
  
  .goal-card {
    flex-direction: column;
    text-align: center;
  }
  
  .goal-timeline {
    flex-direction: row;
    justify-content: center;
  }
  
  .impact-metrics {
    flex-direction: column;
  }
  
  .page-header {
    padding: 20px;
  }
  
  .section-content {
    padding: 20px;
  }
}
</style>