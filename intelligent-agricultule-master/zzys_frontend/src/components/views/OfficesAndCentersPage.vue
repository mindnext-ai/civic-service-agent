<template>
  <div class="offices-centers-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h2 class="page-title">五办一站两中心人员</h2>
        <p class="page-subtitle">下曲镇政府各办公室、服务站、中心人员配置与职责分工</p>
      </div>
    </div>

    <!-- 机构概览 -->
    <div class="institutions-overview">
      <div class="overview-stats">
        <div class="stat-card">
          <div class="stat-icon">
            <Building class="icon" />
          </div>
          <div class="stat-content">
            <div class="stat-number">{{ totalInstitutions }}</div>
            <div class="stat-label">机构总数</div>
          </div>
        </div>
        <div class="stat-card">
          <div class="stat-icon">
            <Users class="icon" />
          </div>
          <div class="stat-content">
            <div class="stat-number">{{ totalStaff }}</div>
            <div class="stat-label">工作人员</div>
          </div>
        </div>
        <div class="stat-card">
          <div class="stat-icon">
            <UserCheck class="icon" />
          </div>
          <div class="stat-content">
            <div class="stat-number">{{ totalServices }}</div>
            <div class="stat-label">服务事项</div>
          </div>
        </div>
      </div>
    </div>

    <!-- 机构详情 -->
    <div class="institutions-detail">
      <!-- 五个办公室 -->
      <div class="institution-category">
        <div class="category-header">
          <h3 class="category-title">
            <Briefcase class="category-icon" />
            五个办公室
          </h3>
          <div class="category-description">负责政府日常运行和专项工作</div>
        </div>
        <div class="institutions-grid">
          <div v-for="(office, index) in offices" :key="index" class="institution-card">
            <div class="card-header">
              <div class="institution-icon">
                <component :is="office.icon" class="icon" />
              </div>
              <div class="institution-info">
                <div class="institution-name">{{ office.name }}</div>
                <div class="institution-type">办公室</div>
              </div>
              <div class="staff-count">{{ office.staff.length }}人</div>
            </div>
            <div class="card-content">
              <div class="institution-description">{{ office.description }}</div>
              <div class="main-functions">
                <div class="functions-title">主要职能：</div>
                <div class="functions-list">
                  <div v-for="(func, funcIndex) in office.functions" :key="funcIndex" class="function-tag">
                    {{ func }}
                  </div>
                </div>
              </div>
              <div class="staff-section">
                <div class="staff-title">人员配置：</div>
                <div class="staff-list">
                  <div v-for="(member, memberIndex) in office.staff" :key="memberIndex" class="staff-member">
                    <div class="member-avatar">
                      <User class="avatar-icon" />
                    </div>
                    <div class="member-info">
                      <div class="member-name">{{ member.name }}</div>
                      <div class="member-position">{{ member.position }}</div>
                      <div class="member-responsibilities">
                        <span v-for="(resp, respIndex) in member.responsibilities" :key="respIndex" class="responsibility-chip">
                          {{ resp }}
                        </span>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 一个服务站 -->
      <div class="institution-category">
        <div class="category-header">
          <h3 class="category-title">
            <MapPin class="category-icon" />
            便民服务站
          </h3>
          <div class="category-description">提供一站式便民服务</div>
        </div>
        <div class="institutions-grid">
          <div class="institution-card service-station">
            <div class="card-header">
              <div class="institution-icon">
                <component :is="serviceStation.icon" class="icon" />
              </div>
              <div class="institution-info">
                <div class="institution-name">{{ serviceStation.name }}</div>
                <div class="institution-type">服务站</div>
              </div>
              <div class="staff-count">{{ serviceStation.staff.length }}人</div>
            </div>
            <div class="card-content">
              <div class="institution-description">{{ serviceStation.description }}</div>
              <div class="service-hours">
                <div class="hours-title">服务时间：</div>
                <div class="hours-content">{{ serviceStation.serviceHours }}</div>
              </div>
              <div class="service-items">
                <div class="items-title">服务事项：</div>
                <div class="items-grid">
                  <div v-for="(item, itemIndex) in serviceStation.serviceItems" :key="itemIndex" class="service-item">
                    <component :is="item.icon" class="item-icon" />
                    <div class="item-content">
                      <div class="item-name">{{ item.name }}</div>
                      <div class="item-description">{{ item.description }}</div>
                    </div>
                  </div>
                </div>
              </div>
              <div class="staff-section">
                <div class="staff-title">人员配置：</div>
                <div class="staff-list">
                  <div v-for="(member, memberIndex) in serviceStation.staff" :key="memberIndex" class="staff-member">
                    <div class="member-avatar">
                      <User class="avatar-icon" />
                    </div>
                    <div class="member-info">
                      <div class="member-name">{{ member.name }}</div>
                      <div class="member-position">{{ member.position }}</div>
                      <div class="member-responsibilities">
                        <span v-for="(resp, respIndex) in member.responsibilities" :key="respIndex" class="responsibility-chip">
                          {{ resp }}
                        </span>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 两个中心 -->
      <div class="institution-category">
        <div class="category-header">
          <h3 class="category-title">
            <Target class="category-icon" />
            两个中心
          </h3>
          <div class="category-description">专业化服务和管理中心</div>
        </div>
        <div class="institutions-grid">
          <div v-for="(center, index) in centers" :key="index" class="institution-card">
            <div class="card-header">
              <div class="institution-icon">
                <component :is="center.icon" class="icon" />
              </div>
              <div class="institution-info">
                <div class="institution-name">{{ center.name }}</div>
                <div class="institution-type">中心</div>
              </div>
              <div class="staff-count">{{ center.staff.length }}人</div>
            </div>
            <div class="card-content">
              <div class="institution-description">{{ center.description }}</div>
              <div class="main-functions">
                <div class="functions-title">主要职能：</div>
                <div class="functions-list">
                  <div v-for="(func, funcIndex) in center.functions" :key="funcIndex" class="function-tag">
                    {{ func }}
                  </div>
                </div>
              </div>
              <div class="center-facilities" v-if="center.facilities">
                <div class="facilities-title">设施配置：</div>
                <div class="facilities-list">
                  <div v-for="(facility, facilityIndex) in center.facilities" :key="facilityIndex" class="facility-item">
                    <CheckCircle class="facility-icon" />
                    <span>{{ facility }}</span>
                  </div>
                </div>
              </div>
              <div class="staff-section">
                <div class="staff-title">人员配置：</div>
                <div class="staff-list">
                  <div v-for="(member, memberIndex) in center.staff" :key="memberIndex" class="staff-member">
                    <div class="member-avatar">
                      <User class="avatar-icon" />
                    </div>
                    <div class="member-info">
                      <div class="member-name">{{ member.name }}</div>
                      <div class="member-position">{{ member.position }}</div>
                      <div class="member-responsibilities">
                        <span v-for="(resp, respIndex) in member.responsibilities" :key="respIndex" class="responsibility-chip">
                          {{ resp }}
                        </span>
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

    <!-- 联系方式 -->
    <div class="contact-information">
      <div class="contact-header">
        <h3 class="contact-title">联系方式</h3>
        <p class="contact-subtitle">各机构联系电话和办公地址</p>
      </div>
      <div class="contact-grid">
        <div v-for="(contact, index) in contactInfo" :key="index" class="contact-card">
          <div class="contact-icon">
            <component :is="contact.icon" class="icon" />
          </div>
          <div class="contact-content">
            <div class="contact-name">{{ contact.name }}</div>
            <div class="contact-details">
              <div class="contact-item">
                <Phone class="detail-icon" />
                <span>{{ contact.phone }}</span>
              </div>
              <div class="contact-item">
                <MapPin class="detail-icon" />
                <span>{{ contact.address }}</span>
              </div>
              <div class="contact-item">
                <Clock class="detail-icon" />
                <span>{{ contact.workTime }}</span>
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
  Building, Users, UserCheck, Briefcase, MapPin, Target, User, CheckCircle,
  Phone, Clock, FileText, DollarSign, Shield, Heart, GraduationCap,
  Headphones, CreditCard, FileCheck, Home, Stethoscope 
} from 'lucide-vue-next'

// 基础统计
const totalInstitutions = ref(8)
const totalStaff = ref(45)
const totalServices = ref(128)

// 五个办公室
const offices = ref([
  {
    name: '党政综合办公室',
    icon: FileText,
    description: '负责党委政府日常事务协调、文件处理、会议组织等综合性工作',
    functions: ['综合协调', '文件管理', '会议组织', '信息报送', '档案管理'],
    staff: [
      {
        name: '张秘书',
        position: '办公室主任',
        responsibilities: ['综合协调', '文件审核', '会议筹备']
      },
      {
        name: '李文员',
        position: '文秘',
        responsibilities: ['文件起草', '档案整理', '信息统计']
      },
      {
        name: '王助理',
        position: '办事员',
        responsibilities: ['会议服务', '来访接待', '后勤保障']
      }
    ]
  },
  {
    name: '经济发展办公室',
    icon: DollarSign,
    description: '负责全镇经济发展规划、项目管理、招商引资等经济工作',
    functions: ['经济规划', '项目管理', '招商引资', '统计分析', '政策研究'],
    staff: [
      {
        name: '刘主任',
        position: '办公室主任',
        responsibilities: ['经济规划', '项目统筹', '招商协调']
      },
      {
        name: '陈专员',
        position: '项目专员',
        responsibilities: ['项目跟踪', '数据分析', '政策解读']
      },
      {
        name: '赵助理',
        position: '统计员',
        responsibilities: ['数据收集', '报表编制', '信息维护']
      }
    ]
  },
  {
    name: '社会事务办公室',
    icon: Heart,
    description: '负责民政、社保、教育、卫生等社会事务管理工作',
    functions: ['民政事务', '社会保障', '教育管理', '卫生健康', '应急管理'],
    staff: [
      {
        name: '孙主任',
        position: '办公室主任',
        responsibilities: ['社会事务统筹', '政策执行', '服务协调']
      },
      {
        name: '马专员',
        position: '民政专员',
        responsibilities: ['民政业务', '社会救助', '优抚安置']
      },
      {
        name: '周助理',
        position: '社保专员',
        responsibilities: ['社保业务', '医保管理', '就业服务']
      }
    ]
  },
  {
    name: '综合执法办公室',
    icon: Shield,
    description: '负责行政执法、市场监管、安全监督等执法监管工作',
    functions: ['行政执法', '市场监管', '安全监督', '环境保护', '违法查处'],
    staff: [
      {
        name: '胡主任',
        position: '办公室主任',
        responsibilities: ['执法统筹', '案件审核', '队伍管理']
      },
      {
        name: '吴执法员',
        position: '执法员',
        responsibilities: ['现场执法', '案件调查', '违法处理']
      },
      {
        name: '郑监督员',
        position: '监督员',
        responsibilities: ['安全检查', '环境监测', '市场巡查']
      }
    ]
  },
  {
    name: '农业农村办公室',
    icon: GraduationCap,
    description: '负责农业发展、乡村振兴、土地管理等农村工作',
    functions: ['农业发展', '乡村振兴', '土地管理', '环境保护', '产业扶持'],
    staff: [
      {
        name: '田主任',
        position: '办公室主任',
        responsibilities: ['农村工作统筹', '政策落实', '项目推进']
      },
      {
        name: '农技员',
        position: '农技推广员',
        responsibilities: ['技术指导', '培训服务', '示范推广']
      },
      {
        name: '土管员',
        position: '土地管理员',
        responsibilities: ['土地确权', '流转服务', '纠纷调解']
      }
    ]
  }
])

// 便民服务站
const serviceStation = ref({
  name: '下曲镇便民服务站',
  icon: Headphones,
  description: '为群众提供一站式便民服务，实现"最多跑一次"目标',
  serviceHours: '周一至周五 8:30-17:30，周六 9:00-16:00',
  serviceItems: [
    {
      name: '证照办理',
      description: '身份证、户口本、营业执照等',
      icon: CreditCard
    },
    {
      name: '社保服务',
      description: '养老保险、医疗保险、失业保险',
      icon: Shield
    },
    {
      name: '民政服务',
      description: '低保申请、残疾证办理、婚姻登记',
      icon: Heart
    },
    {
      name: '审批服务',
      description: '建设许可、经营许可、其他审批',
      icon: FileCheck
    }
  ],
  staff: [
    {
      name: '服务站长',
      position: '站长',
      responsibilities: ['服务统筹', '质量监督', '投诉处理']
    },
    {
      name: '窗口专员A',
      position: '服务专员',
      responsibilities: ['证照办理', '咨询服务', '材料审核']
    },
    {
      name: '窗口专员B',
      position: '服务专员',
      responsibilities: ['社保业务', '民政服务', '政策解答']
    },
    {
      name: '技术支持',
      position: '技术员',
      responsibilities: ['系统维护', '设备管理', '技术支持']
    }
  ]
})

// 两个中心
const centers = ref([
  {
    name: '社区卫生服务中心',
    icon: Stethoscope,
    description: '为居民提供基本医疗服务、公共卫生服务和健康管理',
    functions: ['基本医疗', '预防保健', '健康教育', '康复服务', '计划生育'],
    facilities: ['全科诊室', '中医科', '妇幼保健室', '预防接种室', '健康体检室', '药房'],
    staff: [
      {
        name: '李院长',
        position: '中心主任',
        responsibilities: ['中心管理', '医疗质量', '公卫协调']
      },
      {
        name: '王医生',
        position: '全科医生',
        responsibilities: ['门诊诊疗', '健康咨询', '慢病管理']
      },
      {
        name: '护士长',
        position: '护士长',
        responsibilities: ['护理管理', '预防接种', '健康宣教']
      },
      {
        name: '公卫医师',
        position: '公卫医师',
        responsibilities: ['公共卫生', '疫情防控', '健康监测']
      }
    ]
  },
  {
    name: '综合文化服务中心',
    icon: Home,
    description: '提供文化娱乐、教育培训、信息服务等综合性文化服务',
    functions: ['文化活动', '教育培训', '图书阅览', '信息服务', '体育健身'],
    facilities: ['多功能厅', '图书阅览室', '电子阅览室', '培训教室', '健身房', '文化广场'],
    staff: [
      {
        name: '文化站长',
        position: '中心主任',
        responsibilities: ['中心管理', '活动组织', '设施维护']
      },
      {
        name: '图书管理员',
        position: '管理员',
        responsibilities: ['图书管理', '阅览服务', '信息咨询']
      },
      {
        name: '活动组织员',
        position: '文化专员',
        responsibilities: ['活动策划', '培训组织', '文艺指导']
      },
      {
        name: '体育指导员',
        position: '体育专员',
        responsibilities: ['健身指导', '器材维护', '赛事组织']
      }
    ]
  }
])

// 联系方式
const contactInfo = ref([
  {
    name: '党政综合办公室',
    icon: FileText,
    phone: '0571-12345678',
    address: '下曲镇政府大楼2楼201室',
    workTime: '周一至周五 8:30-17:30'
  },
  {
    name: '经济发展办公室',
    icon: DollarSign,
    phone: '0571-12345679',
    address: '下曲镇政府大楼2楼202室',
    workTime: '周一至周五 8:30-17:30'
  },
  {
    name: '社会事务办公室',
    icon: Heart,
    phone: '0571-12345680',
    address: '下曲镇政府大楼3楼301室',
    workTime: '周一至周五 8:30-17:30'
  },
  {
    name: '便民服务站',
    icon: Headphones,
    phone: '0571-12345681',
    address: '下曲镇政府大楼1楼大厅',
    workTime: '周一至周六 8:30-17:30'
  }
])
</script>

<style scoped>
.offices-centers-page {
  width: 100%;
  background-color: #fafbfc;
  min-height: 100vh;
  padding: 20px;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #6366f1 0%, #4f46e5 100%);
  color: white;
  padding: 30px;
  border-radius: 8px;
  margin-bottom: 30px;
  box-shadow: 0 2px 12px rgba(99, 102, 241, 0.15);
}

.header-content {
  max-width: 1200px;
  margin: 0 auto;
}

.page-title {
  font-size: 28px;
  font-weight: 600;
  margin-bottom: 8px;
}

.page-subtitle {
  font-size: 16px;
  opacity: 0.9;
  font-weight: 400;
}

/* 机构概览 */
.institutions-overview {
  margin-bottom: 40px;
}

.overview-stats {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 20px;
}

.stat-card {
  background: white;
  border-radius: 8px;
  padding: 24px;
  box-shadow: 0 1px 6px rgba(0, 0, 0, 0.05);
  border: 1px solid #e2e8f0;
  display: flex;
  align-items: center;
  gap: 16px;
}

.stat-icon {
  width: 48px;
  height: 48px;
  border-radius: 8px;
  background: #f1f5f9;
  color: #6366f1;
  display: flex;
  align-items: center;
  justify-content: center;
}

.stat-icon .icon {
  width: 24px;
  height: 24px;
}

.stat-content {
  flex: 1;
}

.stat-number {
  font-size: 24px;
  font-weight: 700;
  color: #1e293b;
  margin-bottom: 4px;
}

.stat-label {
  font-size: 14px;
  color: #64748b;
}

/* 机构详情 */
.institutions-detail {
  display: flex;
  flex-direction: column;
  gap: 40px;
  margin-bottom: 40px;
}

.institution-category {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 6px rgba(0, 0, 0, 0.05);
  border: 1px solid #e2e8f0;
  overflow: hidden;
}

.category-header {
  background: #f8fafc;
  padding: 24px;
  border-bottom: 1px solid #e2e8f0;
}

.category-title {
  display: flex;
  align-items: center;
  font-size: 20px;
  font-weight: 600;
  color: #1e293b;
  margin-bottom: 8px;
}

.category-icon {
  width: 20px;
  height: 20px;
  margin-right: 12px;
  color: #6366f1;
}

.category-description {
  font-size: 14px;
  color: #64748b;
}

.institutions-grid {
  padding: 24px;
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(400px, 1fr));
  gap: 24px;
}

.institution-card {
  background: #f8fafc;
  border-radius: 8px;
  border: 1px solid #e2e8f0;
  overflow: hidden;
  transition: all 0.2s ease;
}

.institution-card:hover {
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  transform: translateY(-2px);
}

.institution-card.service-station {
  grid-column: 1 / -1;
}

.card-header {
  background: white;
  padding: 20px;
  border-bottom: 1px solid #e2e8f0;
  display: flex;
  align-items: center;
  gap: 16px;
}

.institution-icon {
  width: 48px;
  height: 48px;
  border-radius: 8px;
  background: #f1f5f9;
  color: #6366f1;
  display: flex;
  align-items: center;
  justify-content: center;
}

.institution-icon .icon {
  width: 24px;
  height: 24px;
}

.institution-info {
  flex: 1;
}

.institution-name {
  font-size: 18px;
  font-weight: 600;
  color: #1e293b;
  margin-bottom: 4px;
}

.institution-type {
  font-size: 14px;
  color: #6366f1;
  font-weight: 500;
}

.staff-count {
  background: #6366f1;
  color: white;
  padding: 6px 12px;
  border-radius: 16px;
  font-size: 14px;
  font-weight: 600;
}

.card-content {
  padding: 20px;
}

.institution-description {
  font-size: 14px;
  color: #475569;
  line-height: 1.6;
  margin-bottom: 20px;
}

.main-functions,
.service-hours,
.service-items,
.center-facilities {
  margin-bottom: 20px;
}

.functions-title,
.hours-title,
.items-title,
.facilities-title,
.staff-title {
  font-size: 14px;
  font-weight: 600;
  color: #1e293b;
  margin-bottom: 12px;
}

.functions-list {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.function-tag {
  background: white;
  color: #6366f1;
  padding: 6px 12px;
  border-radius: 16px;
  font-size: 12px;
  font-weight: 500;
  border: 1px solid #e2e8f0;
}

.hours-content {
  font-size: 14px;
  color: #475569;
  background: white;
  padding: 12px 16px;
  border-radius: 6px;
  border: 1px solid #e2e8f0;
}

.items-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 12px;
}

.service-item {
  background: white;
  border-radius: 6px;
  padding: 16px;
  border: 1px solid #e2e8f0;
  display: flex;
  gap: 12px;
}

.item-icon {
  width: 20px;
  height: 20px;
  color: #6366f1;
  flex-shrink: 0;
  margin-top: 2px;
}

.item-content {
  flex: 1;
}

.item-name {
  font-size: 14px;
  font-weight: 600;
  color: #1e293b;
  margin-bottom: 4px;
}

.item-description {
  font-size: 12px;
  color: #64748b;
  line-height: 1.4;
}

.facilities-list {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(150px, 1fr));
  gap: 8px;
}

.facility-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
  color: #475569;
  background: white;
  padding: 8px 12px;
  border-radius: 6px;
  border: 1px solid #e2e8f0;
}

.facility-icon {
  width: 16px;
  height: 16px;
  color: #10b981;
}

.staff-section {
  background: white;
  border-radius: 6px;
  padding: 16px;
  border: 1px solid #e2e8f0;
}

.staff-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.staff-member {
  display: flex;
  gap: 12px;
  padding: 12px;
  background: #f8fafc;
  border-radius: 6px;
  border: 1px solid #e2e8f0;
}

.member-avatar {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  background: #e2e8f0;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.avatar-icon {
  width: 20px;
  height: 20px;
  color: #64748b;
}

.member-info {
  flex: 1;
}

.member-name {
  font-size: 14px;
  font-weight: 600;
  color: #1e293b;
  margin-bottom: 2px;
}

.member-position {
  font-size: 12px;
  color: #6366f1;
  margin-bottom: 8px;
}

.member-responsibilities {
  display: flex;
  flex-wrap: wrap;
  gap: 4px;
}

.responsibility-chip {
  background: white;
  color: #64748b;
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 11px;
  border: 1px solid #e2e8f0;
}

/* 联系方式 */
.contact-information {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 6px rgba(0, 0, 0, 0.05);
  border: 1px solid #e2e8f0;
  padding: 32px;
}

.contact-header {
  text-align: center;
  margin-bottom: 32px;
}

.contact-title {
  font-size: 24px;
  font-weight: 600;
  color: #1e293b;
  margin-bottom: 8px;
}

.contact-subtitle {
  font-size: 16px;
  color: #64748b;
}

.contact-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.contact-card {
  background: #f8fafc;
  border-radius: 8px;
  padding: 20px;
  border: 1px solid #e2e8f0;
  display: flex;
  gap: 16px;
}

.contact-icon {
  width: 48px;
  height: 48px;
  border-radius: 8px;
  background: #f1f5f9;
  color: #6366f1;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.contact-icon .icon {
  width: 24px;
  height: 24px;
}

.contact-content {
  flex: 1;
}

.contact-name {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
  margin-bottom: 12px;
}

.contact-details {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.contact-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
  color: #475569;
}

.detail-icon {
  width: 16px;
  height: 16px;
  color: #64748b;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .offices-centers-page {
    padding: 15px;
  }
  
  .overview-stats {
    grid-template-columns: 1fr;
  }
  
  .institutions-grid {
    grid-template-columns: 1fr;
    padding: 16px;
  }
  
  .items-grid {
    grid-template-columns: 1fr;
  }
  
  .facilities-list {
    grid-template-columns: 1fr;
  }
  
  .contact-grid {
    grid-template-columns: 1fr;
  }
  
  .staff-member {
    flex-direction: column;
    text-align: center;
  }
  
  .page-title {
    font-size: 24px;
  }
  
  .card-header {
    flex-direction: column;
    text-align: center;
    gap: 12px;
  }
}

@media (max-width: 480px) {
  .service-item,
  .contact-card {
    flex-direction: column;
    text-align: center;
  }
  
  .functions-list {
    flex-direction: column;
  }
  
  .member-responsibilities {
    justify-content: center;
  }
}
</style>