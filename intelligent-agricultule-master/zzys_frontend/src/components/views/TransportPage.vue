<template>
  <div class="transport-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <h2 class="page-title">下曲镇交通运输概况</h2>
      <p class="page-subtitle">全镇交通基础设施建设与运输服务现状</p>
    </div>

    <!-- 核心数据卡片 -->
    <div class="stats-grid">
      <div class="stat-card primary">
        <div class="stat-icon">
          <Car class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ totalRoadLength.toFixed(1) }}</div>
          <div class="stat-label">公路总里程 (km)</div>
          <div class="stat-change positive">
            <TrendingUp class="trend-icon" />
            较去年新增 {{ newRoadLength }}km
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">
          <Bus class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ busRoutes }}</div>
          <div class="stat-label">公交线路</div>
          <div class="stat-change">
            覆盖 {{ busStops }} 个站点
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">
          <Truck class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ vehicleCount.toLocaleString() }}</div>
          <div class="stat-label">机动车保有量</div>
          <div class="stat-change">
            千人拥有量 {{ Math.round((vehicleCount / totalPopulation) * 1000) }} 辆
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">
          <MapPin class="icon" />
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ roadDensity.toFixed(1) }}</div>
          <div class="stat-label">路网密度 (km/km²)</div>
          <div class="stat-change positive">
            高于全县平均水平
          </div>
        </div>
      </div>
    </div>

    <!-- 详细统计 -->
    <div class="detail-sections">
      <!-- 道路网络结构 -->
      <div class="detail-section">
        <div class="section-header">
          <h3 class="section-title">
            <Network class="section-icon" />
            道路网络结构分析
          </h3>
        </div>
        <div class="section-content">
          <div class="road-network-container">
            <!-- 道路等级分布 -->
            <div class="road-levels">
              <h4 class="subsection-title">道路等级分布</h4>
              <div class="road-level-grid">
                <div v-for="(level, index) in roadLevels" :key="index" class="road-level-item">
                  <div class="level-header">
                    <div class="level-icon" :style="{ backgroundColor: level.color }">
                      <component :is="level.icon" class="icon-small" />
                    </div>
                    <div class="level-info">
                      <div class="level-name">{{ level.name }}</div>
                      <div class="level-description">{{ level.description }}</div>
                    </div>
                  </div>
                  <div class="level-stats">
                    <div class="level-length">{{ level.length.toFixed(1) }}km</div>
                    <div class="level-percent">{{ ((level.length / totalRoadLength) * 100).toFixed(1) }}%</div>
                  </div>
                  <div class="level-bar">
                    <div class="level-fill" 
                         :style="{ 
                           width: ((level.length / totalRoadLength) * 100) + '%',
                           backgroundColor: level.color 
                         }">
                    </div>
                  </div>
                  <div class="level-condition">
                    <span class="condition-label">路况：</span>
                    <span class="condition-value" :class="level.condition">{{ getConditionText(level.condition) }}</span>
                  </div>
                </div>
              </div>
            </div>

            <!-- 交通枢纽 -->
            <div class="transport-hubs">
              <h4 class="subsection-title">主要交通枢纽</h4>
              <div class="hub-grid">
                <div v-for="(hub, index) in transportHubs" :key="index" class="hub-item">
                  <div class="hub-icon">
                    <component :is="hub.icon" class="hub-icon-svg" />
                  </div>
                  <div class="hub-info">
                    <div class="hub-name">{{ hub.name }}</div>
                    <div class="hub-type">{{ hub.type }}</div>
                    <div class="hub-capacity">{{ hub.capacity }}</div>
                  </div>
                  <div class="hub-status" :class="hub.status">
                    <div class="status-dot"></div>
                    <span>{{ getHubStatusText(hub.status) }}</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 公共交通服务 -->
      <div class="detail-section">
        <div class="section-header">
          <h3 class="section-title">
            <Bus class="section-icon" />
            公共交通服务
          </h3>
        </div>
        <div class="section-content">
          <div class="public-transport-container">
            <!-- 公交线路 -->
            <div class="bus-routes-section">
              <h4 class="subsection-title">公交线路详情</h4>
              <div class="bus-routes-grid">
                <div v-for="(route, index) in busRoutesDetail" :key="index" class="bus-route-card">
                  <div class="route-header">
                    <div class="route-number" :style="{ backgroundColor: route.color }">
                      {{ route.number }}
                    </div>
                    <div class="route-info">
                      <div class="route-name">{{ route.name }}</div>
                      <div class="route-distance">全程 {{ route.distance }}km</div>
                    </div>
                    <div class="route-frequency">
                      <Clock class="frequency-icon" />
                      <span>{{ route.frequency }}分钟/班</span>
                    </div>
                  </div>
                  <div class="route-details">
                    <div class="route-detail">
                      <span class="detail-label">运营时间：</span>
                      <span class="detail-value">{{ route.operatingHours }}</span>
                    </div>
                    <div class="route-detail">
                      <span class="detail-label">途经站点：</span>
                      <span class="detail-value">{{ route.stops }}个</span>
                    </div>
                    <div class="route-detail">
                      <span class="detail-label">日客流量：</span>
                      <span class="detail-value">{{ route.dailyPassengers.toLocaleString() }}人次</span>
                    </div>
                  </div>
                  <div class="route-path">
                    <div class="path-points">
                      <div v-for="(stop, stopIndex) in route.majorStops" :key="stopIndex" class="path-point">
                        <div class="point-dot"></div>
                        <span class="point-name">{{ stop }}</span>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 客运服务 -->
            <div class="passenger-service">
              <h4 class="subsection-title">客运服务统计</h4>
              <div class="service-stats">
                <div class="service-item">
                  <div class="service-icon">
                    <Users class="service-icon-svg" />
                  </div>
                  <div class="service-data">
                    <div class="service-number">{{ dailyPassengers.toLocaleString() }}</div>
                    <div class="service-label">日均客流量</div>
                    <div class="service-trend up">
                      <TrendingUp class="trend-icon-small" />
                      <span>较上月增长 {{ passengerGrowth }}%</span>
                    </div>
                  </div>
                </div>
                <div class="service-item">
                  <div class="service-icon">
                    <Clock class="service-icon-svg" />
                  </div>
                  <div class="service-data">
                    <div class="service-number">{{ averageWaitTime }}</div>
                    <div class="service-label">平均候车时间 (分钟)</div>
                    <div class="service-trend down">
                      <TrendingDown class="trend-icon-small" />
                      <span>较上月减少 {{ waitTimeReduction }}%</span>
                    </div>
                  </div>
                </div>
                <div class="service-item">
                  <div class="service-icon">
                    <Target class="service-icon-svg" />
                  </div>
                  <div class="service-data">
                    <div class="service-number">{{ onTimeRate }}%</div>
                    <div class="service-label">准点率</div>
                    <div class="service-trend up">
                      <TrendingUp class="trend-icon-small" />
                      <span>服务质量优良</span>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 交通安全与管理 -->
      <div class="detail-section">
        <div class="section-header">
          <h3 class="section-title">
            <Shield class="section-icon" />
            交通安全与管理
          </h3>
        </div>
        <div class="section-content">
          <div class="safety-management-container">
            <!-- 安全统计 -->
            <div class="safety-stats">
              <h4 class="subsection-title">交通安全统计</h4>
              <div class="safety-grid">
                <div class="safety-card good">
                  <div class="safety-icon">
                    <Shield class="safety-icon-svg" />
                  </div>
                  <div class="safety-content">
                    <div class="safety-number">{{ accidentReduction }}%</div>
                    <div class="safety-label">事故率下降</div>
                    <div class="safety-description">较去年同期相比</div>
                  </div>
                </div>
                <div class="safety-card warning">
                  <div class="safety-icon">
                    <AlertTriangle class="safety-icon-svg" />
                  </div>
                  <div class="safety-content">
                    <div class="safety-number">{{ blackSpots }}</div>
                    <div class="safety-label">事故多发点</div>
                    <div class="safety-description">已设置警示标志</div>
                  </div>
                </div>
                <div class="safety-card info">
                  <div class="safety-icon">
                    <Camera class="safety-icon-svg" />
                  </div>
                  <div class="safety-content">
                    <div class="safety-number">{{ trafficCameras }}</div>
                    <div class="safety-label">监控设备</div>
                    <div class="safety-description">覆盖主要路段</div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 管理措施 */
            <div class="management-measures">
              <h4 class="subsection-title">管理措施</h4>
              <div class="measures-grid">
                <div v-for="(measure, index) in managementMeasures" :key="index" class="measure-item">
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
                </div>
              </div>
            </div> -->

            <!-- 智能交通 -->
            <div class="smart-traffic">
              <h4 class="subsection-title">智能交通系统</h4>
              <div class="smart-features">
                <div v-for="(feature, index) in smartTrafficFeatures" :key="index" class="smart-feature">
                  <div class="feature-icon" :class="feature.status">
                    <component :is="feature.icon" class="feature-icon-svg" />
                  </div>
                  <div class="feature-info">
                    <div class="feature-name">{{ feature.name }}</div>
                    <div class="feature-description">{{ feature.description }}</div>
                    <div class="feature-status" :class="feature.status">
                      {{ getFeatureStatusText(feature.status) }}
                    </div>
                  </div>
                  <div class="feature-progress">
                    <div class="progress-bar">
                      <div class="progress-fill" :style="{ width: feature.progress + '%' }"></div>
                    </div>
                    <span class="progress-text">{{ feature.progress }}%</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 未来发展规划 -->
      <div class="detail-section">
        <div class="section-header">
          <h3 class="section-title">
            <MapPin class="section-icon" />
            交通发展规划
          </h3>
        </div>
        <div class="section-content">
          <div class="development-planning">
            <!-- 在建项目 -->
            <div class="ongoing-projects">
              <h4 class="subsection-title">在建交通项目</h4>
              <div class="projects-timeline">
                <div v-for="(project, index) in ongoingProjects" :key="index" class="project-item">
                  <div class="project-timeline">
                    <div class="timeline-dot" :class="project.status"></div>
                    <div class="timeline-line" v-if="index < ongoingProjects.length - 1"></div>
                  </div>
                  <div class="project-content">
                    <div class="project-header">
                      <div class="project-name">{{ project.name }}</div>
                      <div class="project-investment">投资 {{ project.investment }}万元</div>
                    </div>
                    <div class="project-details">
                      <div class="project-description">{{ project.description }}</div>
                      <div class="project-timeline-info">
                        <span class="timeline-label">建设周期：</span>
                        <span class="timeline-value">{{ project.startDate }} - {{ project.endDate }}</span>
                      </div>
                    </div>
                    <div class="project-progress">
                      <div class="progress-bar">
                        <div class="progress-fill" :style="{ width: project.progress + '%' }"></div>
                      </div>
                      <span class="progress-text">{{ project.progress }}%</span>
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 规划目标 -->
            <div class="planning-goals">
              <h4 class="subsection-title">发展目标</h4>
              <div class="goals-grid">
                <div v-for="(goal, index) in developmentGoals" :key="index" class="goal-card">
                  <div class="goal-year">{{ goal.year }}</div>
                  <div class="goal-content">
                    <h5 class="goal-title">{{ goal.title }}</h5>
                    <p class="goal-description">{{ goal.description }}</p>
                    <div class="goal-targets">
                      <div v-for="(target, targetIndex) in goal.targets" :key="targetIndex" class="target-item">
                        <ArrowRight class="target-icon" />
                        <span>{{ target }}</span>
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
import { ref  } from 'vue'
import { 
  Car, Bus, Truck, MapPin, Network, TrendingUp, TrendingDown, Clock, Users, Target,
  Shield, AlertTriangle, Camera, ArrowRight , Smartphone, 
  Navigation, Zap
} from 'lucide-vue-next'

// 基础数据
const totalRoadLength = ref(156.8)
const newRoadLength = ref(12.3)
const busRoutes = ref(8)
const busStops = ref(45)
const vehicleCount = ref(8945)
const totalPopulation = ref(28456)
const roadDensity = ref(1.88)

// 公共交通数据
const dailyPassengers = ref(3240)
const passengerGrowth = ref(8.5)
const averageWaitTime = ref(12)
const waitTimeReduction = ref(15)
const onTimeRate = ref(94.2)

// 安全数据
const accidentReduction = ref(23.5)
const blackSpots = ref(6)
const trafficCameras = ref(28)

// 道路等级分布
const roadLevels = ref([
  {
    name: '国道',
    description: '连接县城主干道',
    length: 28.5,
    color: '#1976D2',
    icon: Car,
    condition: 'excellent'
  },
  {
    name: '省道',
    description: '连接周边乡镇',
    length: 34.2,
    color: '#388E3C',
    icon: Truck,
    condition: 'good'
  },
  {
    name: '县道',
    description: '镇内主要道路',
    length: 52.6,
    color: '#F57C00',
    icon: Bus,
    condition: 'good'
  },
  {
    name: '乡道',
    description: '连接各村道路',
    length: 41.5,
    color: '#7B1FA2',
    icon: Car,
    condition: 'fair'
  }
])

// 交通枢纽
const transportHubs = ref([
  {
    name: '下曲镇客运站',
    type: '客运枢纽',
    capacity: '日发送旅客1200人次',
    icon: Bus,
    status: 'active'
  },
  {
    name: '货运物流中心',
    type: '货运枢纽',
    capacity: '日处理货物150吨',
    icon: Truck,
    status: 'active'
  },
  {
    name: '农村客运站',
    type: '村镇客运',
    capacity: '覆盖15个行政村',
    icon: Car,
    status: 'active'
  },
  {
    name: '公交调度中心',
    type: '公交枢纽',
    capacity: '调度8条线路',
    icon: MapPin,
    status: 'maintenance'
  }
])

// 公交线路详情
const busRoutesDetail = ref([
  {
    number: '1路',
    name: '镇政府-东河村',
    distance: 8.5,
    frequency: 15,
    color: '#1976D2',
    operatingHours: '06:30-18:30',
    stops: 12,
    dailyPassengers: 450,
    majorStops: ['镇政府', '中心小学', '卫生院', '东河村']
  },
  {
    number: '2路',
    name: '客运站-南山村',
    distance: 12.3,
    frequency: 20,
    color: '#388E3C',
    operatingHours: '06:00-19:00',
    stops: 15,
    dailyPassengers: 380,
    majorStops: ['客运站', '农贸市场', '中学', '南山村']
  },
  {
    number: '3路',
    name: '镇中心-西河村',
    distance: 9.8,
    frequency: 18,
    color: '#F57C00',
    operatingHours: '06:30-18:00',
    stops: 11,
    dailyPassengers: 320,
    majorStops: ['镇中心', '银行', '邮局', '西河村']
  },
  {
    number: '4路',
    name: '环镇线',
    distance: 15.6,
    frequency: 25,
    color: '#7B1FA2',
    operatingHours: '07:00-17:30',
    stops: 18,
    dailyPassengers: 280,
    majorStops: ['镇政府', '工业园', '新区', '镇政府']
  }
])

// 管理措施
// const managementMeasures = ref([
//   {
//     title: '交通秩序整治',
//     description: '加强道路交通秩序管理，规范车辆停放和通行',
//     icon: Shield,
//     actions: [
//       '设置交通标志标线',
//       '增设停车位',
//       '定期交通执法',
//       '开展安全宣传'
//     ]
//   },
//   {
//     title: '道路养护管理',
//     description: '建立完善的道路养护体系，确保道路安全畅通',
//     icon: CheckCircle,
//     actions: [
//       '定期路面检查',
//       '及时修补坑槽',
//       '清理路面杂物',
//       '维护交通设施'
//     ]
//   },
//   {
//     title: '应急保障机制',
//     description: '建立交通应急响应机制，提高突发事件处置能力',
//     icon: AlertTriangle,
//     actions: [
//       '制定应急预案',
//       '配备应急设备',
//       '建立联动机制',
//       '定期演练培训'
//     ]
//   }
// ])

// 智能交通功能
const smartTrafficFeatures = ref([
  {
    name: '智能信号控制',
    description: '根据交通流量自动调节信号灯时长',
    icon: Zap,
    status: 'active',
    progress: 85
  },
  {
    name: '电子监控系统',
    description: '实时监控道路交通状况和违法行为',
    icon: Camera,
    status: 'active',
    progress: 92
  },
  {
    name: '公交实时查询',
    description: '提供公交车辆实时位置和到站信息',
    icon: Smartphone,
    status: 'testing',
    progress: 65
  },
  {
    name: '智能导航服务',
    description: '为驾驶员提供最优路径规划',
    icon: Navigation,
    status: 'planning',
    progress: 30
  }
])

// 在建项目
const ongoingProjects = ref([
  {
    name: '镇区道路改造提升工程',
    description: '对镇区主要道路进行拓宽改造，完善配套设施',
    investment: 1200,
    startDate: '2023年3月',
    endDate: '2024年6月',
    progress: 75,
    status: 'ongoing'
  },
  {
    name: '农村公路硬化项目',
    description: '完成剩余5个村的道路硬化，改善农村出行条件',
    investment: 800,
    startDate: '2023年8月',
    endDate: '2024年12月',
    progress: 45,
    status: 'ongoing'
  },
  {
    name: '公交站台标准化建设',
    description: '新建和改造公交站台，提升候车环境',
    investment: 150,
    startDate: '2024年1月',
    endDate: '2024年8月',
    progress: 25,
    status: 'starting'
  }
])

// 发展目标
const developmentGoals = ref([
  {
    year: '2025',
    title: '基础设施完善',
    description: '完成道路网络优化升级，实现村村通硬化路',
    targets: [
      '公路总里程达到180公里',
      '农村公路硬化率达到100%',
      '新增公交线路2条',
      '建成智能交通管理系统'
    ]
  },
  {
    year: '2030',
    title: '智慧交通建设',
    description: '建成现代化智慧交通体系，提升运输服务水平',
    targets: [
      '实现交通信号智能化控制',
      '公交电动化率达到80%',
      '建成综合交通信息平台',
      '交通事故率下降50%'
    ]
  }
])

// 获取路况文本
const getConditionText = (condition) => {
  const conditionMap = {
    'excellent': '优秀',
    'good': '良好',
    'fair': '一般',
    'poor': '较差'
  }
  return conditionMap[condition] || '未知'
}

// 获取枢纽状态文本
const getHubStatusText = (status) => {
  const statusMap = {
    'active': '正常运营',
    'maintenance': '维护中',
    'construction': '建设中'
  }
  return statusMap[status] || '未知'
}

// 获取功能状态文本
const getFeatureStatusText = (status) => {
  const statusMap = {
    'active': '已投入使用',
    'testing': '测试阶段',
    'planning': '规划阶段'
  }
  return statusMap[status] || '未知'
}
</script>

<style scoped>
.transport-page {
  width: 100%;
  background-color: #f5f7fa;
  min-height: 100%;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #1976D2 0%, #0D47A1 100%);
  color: white;
  padding: 30px;
  border-radius: 8px;
  margin-bottom: 30px;
  box-shadow: 0 4px 20px rgba(25, 118, 210, 0.3);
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
  border-left-color: #1976D2;
  background: linear-gradient(135deg, #E3F2FD 0%, #BBDEFB 100%);
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  background: linear-gradient(135deg, #1976D2 0%, #0D47A1 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 20px;
}

.stat-card.primary .stat-icon {
  background: linear-gradient(135deg, #0D47A1 0%, #1976D2 100%);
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
  color: #1976D2;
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
  background: linear-gradient(135deg, #1976D2 0%, #0D47A1 100%);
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
  color: #1976D2;
  margin-bottom: 20px;
  text-align: center;
}

/* 道路网络结构 */
.road-network-container {
  display: grid;
  grid-template-columns: 2fr 1fr;
  gap: 40px;
}

.road-level-grid {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.road-level-item {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  transition: all 0.3s ease;
}

.road-level-item:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.level-header {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}

.level-icon {
  width: 40px;
  height: 40px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
}

.icon-small {
  width: 20px;
  height: 20px;
  color: white;
}

.level-info {
  flex: 1;
}

.level-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 4px;
}

.level-description {
  font-size: 14px;
  color: #666;
}

.level-stats {
  display: flex;
  justify-content: space-between;
  margin-bottom: 10px;
}

.level-length {
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

.level-percent {
  font-size: 14px;
  color: #1976D2;
  font-weight: 500;
}

.level-bar {
  height: 8px;
  background: #e0e0e0;
  border-radius: 4px;
  overflow: hidden;
  margin-bottom: 10px;
}

.level-fill {
  height: 100%;
  border-radius: 4px;
  transition: width 0.3s ease;
}

.level-condition {
  font-size: 14px;
}

.condition-label {
  color: #666;
}

.condition-value {
  font-weight: 500;
}

.condition-value.excellent {
  color: #2e7d32;
}

.condition-value.good {
  color: #388e3c;
}

.condition-value.fair {
  color: #f57c00;
}

.condition-value.poor {
  color: #d32f2f;
}

/* 交通枢纽 */
.hub-grid {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.hub-item {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  align-items: center;
  transition: all 0.3s ease;
}

.hub-item:hover {
  background: white;
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.1);
}

.hub-icon {
  width: 50px;
  height: 50px;
  border-radius: 8px;
  background: linear-gradient(135deg, #1976D2, #0D47A1);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
}

.hub-icon-svg {
  width: 24px;
  height: 24px;
  color: white;
}

.hub-info {
  flex: 1;
}

.hub-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 4px;
}

.hub-type {
  font-size: 14px;
  color: #666;
  margin-bottom: 4px;
}

.hub-capacity {
  font-size: 13px;
  color: #1976D2;
}

.hub-status {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
  font-weight: 500;
}

.hub-status.active {
  color: #2e7d32;
}

.hub-status.maintenance {
  color: #f57c00;
}

.status-dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background: currentColor;
}

/* 公共交通服务 */
.public-transport-container {
  display: flex;
  flex-direction: column;
  gap: 40px;
}

.bus-routes-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(350px, 1fr));
  gap: 20px;
}

.bus-route-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  transition: all 0.3s ease;
}

.bus-route-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.route-header {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}

.route-number {
  width: 40px;
  height: 40px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-weight: 600;
  margin-right: 15px;
}

.route-info {
  flex: 1;
}

.route-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 4px;
}

.route-distance {
  font-size: 14px;
  color: #666;
}

.route-frequency {
  display: flex;
  align-items: center;
  gap: 5px;
  font-size: 14px;
  color: #1976D2;
}

.frequency-icon {
  width: 16px;
  height: 16px;
}

.route-details {
  display: flex;
  flex-direction: column;
  gap: 8px;
  margin-bottom: 15px;
}

.route-detail {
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

.route-path {
  background: white;
  border-radius: 6px;
  padding: 15px;
}

.path-points {
  display: flex;
  align-items: center;
  gap: 10px;
  flex-wrap: wrap;
}

.path-point {
  display: flex;
  align-items: center;
  gap: 5px;
}

.point-dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background: #1976D2;
}

.point-name {
  font-size: 12px;
  color: #333;
  white-space: nowrap;
}

/* 客运服务统计 */
.service-stats {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 20px;
}

.service-item {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  align-items: center;
  transition: all 0.3s ease;
}

.service-item:hover {
  background: white;
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.1);
}

.service-icon {
  width: 50px;
  height: 50px;
  border-radius: 8px;
  background: linear-gradient(135deg, #1976D2, #0D47A1);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
}

.service-icon-svg {
  width: 24px;
  height: 24px;
  color: white;
}

.service-data {
  flex: 1;
}

.service-number {
  font-size: 24px;
  font-weight: 700;
  color: #1976D2;
  margin-bottom: 5px;
}

.service-label {
  font-size: 14px;
  color: #666;
  margin-bottom: 8px;
}

.service-trend {
  display: flex;
  align-items: center;
  gap: 5px;
  font-size: 12px;
  font-weight: 500;
}

.service-trend.up {
  color: #2e7d32;
}

.service-trend.down {
  color: #d32f2f;
}

.trend-icon-small {
  width: 14px;
  height: 14px;
}

/* 交通安全与管理 */
.safety-management-container {
  display: flex;
  flex-direction: column;
  gap: 40px;
}

.safety-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 20px;
}

.safety-card {
  border-radius: 8px;
  padding: 20px;
  display: flex;
  align-items: center;
  transition: all 0.3s ease;
}

.safety-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.safety-card.good {
  background: linear-gradient(135deg, #E8F5E8, #C8E6C9);
  border-left: 4px solid #2e7d32;
}

.safety-card.warning {
  background: linear-gradient(135deg, #FFF3E0, #FFE0B2);
  border-left: 4px solid #f57c00;
}

.safety-card.info {
  background: linear-gradient(135deg, #E3F2FD, #BBDEFB);
  border-left: 4px solid #1976D2;
}

.safety-icon {
  width: 50px;
  height: 50px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
}

.safety-card.good .safety-icon {
  background: #2e7d32;
}

.safety-card.warning .safety-icon {
  background: #f57c00;
}

.safety-card.info .safety-icon {
  background: #1976D2;
}

.safety-icon-svg {
  width: 24px;
  height: 24px;
  color: white;
}

.safety-content {
  flex: 1;
}

.safety-number {
  font-size: 28px;
  font-weight: 700;
  margin-bottom: 5px;
}

.safety-card.good .safety-number {
  color: #2e7d32;
}

.safety-card.warning .safety-number {
  color: #f57c00;
}

.safety-card.info .safety-number {
  color: #1976D2;
}

.safety-label {
  font-size: 16px;
  color: #333;
  margin-bottom: 5px;
}

.safety-description {
  font-size: 14px;
  color: #666;
}

/* 管理措施 */
.measures-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.measure-item {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  transition: all 0.3s ease;
}

.measure-item:hover {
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
  color: #1976D2;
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
  color: #2e7d32;
}

/* 智能交通 */
.smart-features {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.smart-feature {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  align-items: center;
  transition: all 0.3s ease;
}

.smart-feature:hover {
  background: white;
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.1);
}

.feature-icon {
  width: 50px;
  height: 50px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
}

.feature-icon.active {
  background: #2e7d32;
}

.feature-icon.testing {
  background: #f57c00;
}

.feature-icon.planning {
  background: #666;
}

.feature-icon-svg {
  width: 24px;
  height: 24px;
  color: white;
}

.feature-info {
  flex: 1;
  margin-right: 15px;
}

.feature-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 5px;
}

.feature-description {
  font-size: 14px;
  color: #666;
  margin-bottom: 8px;
}

.feature-status {
  font-size: 12px;
  font-weight: 500;
}

.feature-status.active {
  color: #2e7d32;
}

.feature-status.testing {
  color: #f57c00;
}

.feature-status.planning {
  color: #666;
}

.feature-progress {
  display: flex;
  align-items: center;
  gap: 10px;
  min-width: 120px;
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
  background: linear-gradient(90deg, #1976D2, #0D47A1);
  border-radius: 4px;
  transition: width 0.3s ease;
}

.progress-text {
  font-size: 12px;
  font-weight: 500;
  color: #1976D2;
}

/* 发展规划 */
.development-planning {
  display: flex;
  flex-direction: column;
  gap: 40px;
}

.projects-timeline {
  display: flex;
  flex-direction: column;
  gap: 25px;
}

.project-item {
  display: flex;
  align-items: flex-start;
  gap: 20px;
}

.project-timeline {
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

.timeline-dot.ongoing {
  background: #1976D2;
  border-color: #1976D2;
}

.timeline-dot.starting {
  background: #f57c00;
  border-color: #f57c00;
}

.timeline-line {
  width: 2px;
  height: 40px;
  background: #e0e0e0;
  margin-top: 10px;
}

.project-content {
  flex: 1;
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
}

.project-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.project-name {
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

.project-investment {
  font-size: 14px;
  color: #1976D2;
  font-weight: 500;
}

.project-details {
  margin-bottom: 15px;
}

.project-description {
  font-size: 14px;
  color: #666;
  margin-bottom: 10px;
  line-height: 1.5;
}

.project-timeline-info {
  font-size: 14px;
}

.timeline-label {
  color: #666;
}

.timeline-value {
  color: #333;
  font-weight: 500;
}

.project-progress {
  display: flex;
  align-items: center;
  gap: 10px;
}

/* 规划目标 */
.goals-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(400px, 1fr));
  gap: 30px;
}

.goal-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 25px;
  transition: all 0.3s ease;
}

.goal-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.goal-year {
  display: inline-block;
  background: #1976D2;
  color: white;
  padding: 6px 15px;
  border-radius: 15px;
  font-size: 14px;
  font-weight: 600;
  margin-bottom: 15px;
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
  margin-bottom: 20px;
  line-height: 1.5;
}

.goal-targets {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.target-item {
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 14px;
  color: #333;
}

.target-icon {
  width: 16px;
  height: 16px;
  color: #1976D2;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .stats-grid {
    grid-template-columns: 1fr;
  }
  
  .road-network-container {
    grid-template-columns: 1fr;
  }
  
  .bus-routes-grid {
    grid-template-columns: 1fr;
  }
  
  .service-stats {
    grid-template-columns: 1fr;
  }
  
  .safety-grid {
    grid-template-columns: 1fr;
  }
  
  .measures-grid {
    grid-template-columns: 1fr;
  }
  
  .goals-grid {
    grid-template-columns: 1fr;
  }
  
  .page-header {
    padding: 20px;
  }
  
  .section-content {
    padding: 20px;
  }
}
</style>