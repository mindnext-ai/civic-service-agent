<template>
  <div class="four-major-bodies-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h2 class="page-title">四大班子及职责</h2>
        <p class="page-subtitle">下曲镇党委、政府、人大、政协组织架构与职能职责</p>
      </div>
    </div>



    <!-- 详细组织架构 -->
    <div class="detailed-structure">
      <!-- 党委班子 -->
      <div class="structure-section">
        <div class="section-header">
          <h3 class="section-title">
            <Users class="section-icon" />
            中共下曲镇委员会
          </h3>
          <div class="section-description">负责全镇党的建设和重大决策</div>
        </div>
        <div class="section-content">
          <div class="leadership-structure">
            <div class="leadership-grid">
              <div v-for="(member, index) in partyLeadership" :key="index" class="leadership-card">
                <div class="member-avatar">
                  <User class="avatar-icon" />
                </div>
                <div class="member-info">
                  <div class="member-name">{{ member.name }}</div>
                  <div class="member-position">{{ member.position }}</div>
                  <div class="member-responsibilities">
                    <div v-for="(resp, respIndex) in member.responsibilities" :key="respIndex" class="responsibility-item">
                      {{ resp }}
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
          <div class="departments-structure">
            <h4 class="subsection-title">党委工作部门</h4>
            <div class="departments-grid">
              <div v-for="(dept, index) in partyDepartmentsList" :key="index" class="department-card">
                <div class="dept-header">
                  <component :is="dept.icon" class="dept-icon" />
                  <div class="dept-name">{{ dept.name }}</div>
                </div>
                <div class="dept-functions">
                  <div v-for="(func, funcIndex) in dept.functions" :key="funcIndex" class="function-item">
                    <Dot class="function-dot" />
                    <span>{{ func }}</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 政府班子 -->
      <div class="structure-section">
        <div class="section-header">
          <h3 class="section-title">
            <Building class="section-icon" />
            下曲镇人民政府
          </h3>
          <div class="section-description">负责全镇行政管理和公共服务</div>
        </div>
        <div class="section-content">
          <div class="leadership-structure">
            <div class="leadership-grid">
              <div v-for="(member, index) in governmentLeadership" :key="index" class="leadership-card">
                <div class="member-avatar">
                  <User class="avatar-icon" />
                </div>
                <div class="member-info">
                  <div class="member-name">{{ member.name }}</div>
                  <div class="member-position">{{ member.position }}</div>
                  <div class="member-responsibilities">
                    <div v-for="(resp, respIndex) in member.responsibilities" :key="respIndex" class="responsibility-item">
                      {{ resp }}
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
          <div class="departments-structure">
            <h4 class="subsection-title">政府工作部门</h4>
            <div class="departments-grid">
              <div v-for="(dept, index) in governmentDepartments" :key="index" class="department-card">
                <div class="dept-header">
                  <component :is="dept.icon" class="dept-icon" />
                  <div class="dept-name">{{ dept.name }}</div>
                </div>
                <div class="dept-functions">
                  <div v-for="(func, funcIndex) in dept.functions" :key="funcIndex" class="function-item">
                    <Dot class="function-dot" />
                    <span>{{ func }}</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 人大主席团 -->
      <div class="structure-section">
        <div class="section-header">
          <h3 class="section-title">
            <Scale class="section-icon" />
            下曲镇人大主席团
          </h3>
          <div class="section-description">负责人大代表大会闭会期间的工作</div>
        </div>
        <div class="section-content">
          <div class="leadership-structure">
            <div class="leadership-grid">
              <div v-for="(member, index) in congressLeadership" :key="index" class="leadership-card">
                <div class="member-avatar">
                  <User class="avatar-icon" />
                </div>
                <div class="member-info">
                  <div class="member-name">{{ member.name }}</div>
                  <div class="member-position">{{ member.position }}</div>
                  <div class="member-responsibilities">
                    <div v-for="(resp, respIndex) in member.responsibilities" :key="respIndex" class="responsibility-item">
                      {{ resp }}
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
          <div class="congress-functions">
            <h4 class="subsection-title">主要职能</h4>
            <div class="functions-list">
              <div v-for="(func, index) in congressFunctions" :key="index" class="function-card">
                <div class="function-icon">
                  <component :is="func.icon" class="icon" />
                </div>
                <div class="function-content">
                  <div class="function-title">{{ func.title }}</div>
                  <div class="function-description">{{ func.description }}</div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 政协委员会 -->
      <div class="structure-section">
        <div class="section-header">
          <h3 class="section-title">
            <MessageSquare class="section-icon" />
            下曲镇政协委员会
          </h3>
          <div class="section-description">负责政治协商、民主监督、参政议政</div>
        </div>
        <div class="section-content">
          <div class="leadership-structure">
            <div class="leadership-grid">
              <div v-for="(member, index) in cppccLeadership" :key="index" class="leadership-card">
                <div class="member-avatar">
                  <User class="avatar-icon" />
                </div>
                <div class="member-info">
                  <div class="member-name">{{ member.name }}</div>
                  <div class="member-position">{{ member.position }}</div>
                  <div class="member-responsibilities">
                    <div v-for="(resp, respIndex) in member.responsibilities" :key="respIndex" class="responsibility-item">
                      {{ resp }}
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
          <div class="cppcc-groups">
            <h4 class="subsection-title">界别组成</h4>
            <div class="groups-grid">
              <div v-for="(group, index) in cppccGroupsList" :key="index" class="group-card">
                <div class="group-header">
                  <component :is="group.icon" class="group-icon" />
                  <div class="group-name">{{ group.name }}</div>
                </div>
                <div class="group-members">
                  <div class="members-count">{{ group.memberCount }}人</div>
                  <div class="members-description">{{ group.description }}</div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 工作机制 -->
    <div class="work-mechanism">
      <div class="mechanism-header">
        <h3 class="mechanism-title">工作运行机制</h3>
        <p class="mechanism-subtitle">四大班子协调配合，形成工作合力</p>
      </div>
      <div class="mechanism-content">
        <div class="mechanism-flow">
          <div v-for="(step, index) in workMechanism" :key="index" class="flow-step">
            <div class="step-number">{{ index + 1 }}</div>
            <div class="step-content">
              <div class="step-title">{{ step.title }}</div>
              <div class="step-description">{{ step.description }}</div>
            </div>
            <div v-if="index < workMechanism.length - 1" class="step-arrow">
              <ArrowRight class="arrow-icon" />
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
  Users, Building, Scale, MessageSquare, User, Dot, ArrowRight,
  FileText, Shield, Heart, Briefcase, GraduationCap, Factory,
  Eye, Vote, UserCheck, Globe
} from 'lucide-vue-next'



// 党委领导班子
const partyLeadership = ref([
  {
    name: '张建国',
    position: '党委书记',
    responsibilities: ['全面主持党委工作', '重大决策统筹', '党建工作指导']
  },
  {
    name: '李明华',
    position: '党委副书记、镇长',
    responsibilities: ['政府全面工作', '经济发展规划', '民生事业推进']
  },
  {
    name: '王志强',
    position: '党委副书记',
    responsibilities: ['组织人事工作', '宣传思想工作', '统战群团工作']
  },
  {
    name: '陈丽娟',
    position: '党委委员、副镇长',
    responsibilities: ['社会事务管理', '教育文化工作', '妇女儿童工作']
  }
])

// 党委工作部门
const partyDepartmentsList = ref([
  {
    name: '党政办公室',
    icon: FileText,
    functions: ['综合协调', '文件处理', '会议组织', '信息报送']
  },
  {
    name: '组织人事办',
    icon: Users,
    functions: ['干部管理', '党员发展', '人才工作', '考核评价']
  },
  {
    name: '宣传统战办',
    icon: MessageSquare,
    functions: ['宣传教育', '统战工作', '精神文明', '新闻舆论']
  },
  {
    name: '纪检监察办',
    icon: Shield,
    functions: ['纪律检查', '监察工作', '作风建设', '反腐倡廉']
  }
])

// 政府领导班子
const governmentLeadership = ref([
  {
    name: '李明华',
    position: '镇长',
    responsibilities: ['政府全面工作', '经济社会发展', '公共服务提供']
  },
  {
    name: '陈丽娟',
    position: '副镇长',
    responsibilities: ['教育文化', '卫生健康', '社会事务']
  },
  {
    name: '刘德华',
    position: '副镇长',
    responsibilities: ['经济发展', '招商引资', '项目建设']
  },
  {
    name: '赵美玲',
    position: '副镇长',
    responsibilities: ['农业农村', '环境保护', '安全生产']
  }
])

// 政府工作部门
const governmentDepartments = ref([
  {
    name: '经济发展办',
    icon: Factory,
    functions: ['经济规划', '项目管理', '招商引资', '统计分析']
  },
  {
    name: '社会事务办',
    icon: Heart,
    functions: ['民政事务', '社会保障', '公共服务', '应急管理']
  },
  {
    name: '农业农村办',
    icon: Briefcase,
    functions: ['农业发展', '乡村振兴', '土地管理', '环境保护']
  },
  {
    name: '综合执法办',
    icon: Shield,
    functions: ['行政执法', '市场监管', '安全监督', '违法查处']
  }
])

// 人大主席团
const congressLeadership = ref([
  {
    name: '孙建军',
    position: '人大主席',
    responsibilities: ['主持人大工作', '代表联络', '监督检查']
  },
  {
    name: '马丽萍',
    position: '人大副主席',
    responsibilities: ['代表活动', '议案建议', '法律监督']
  }
])

// 人大主要职能
const congressFunctions = ref([
  {
    title: '决定权',
    description: '决定本行政区域内重大事项',
    icon: Vote
  },
  {
    title: '监督权',
    description: '监督政府、法院、检察院工作',
    icon: Eye
  },
  {
    title: '任免权',
    description: '任免国家机关工作人员',
    icon: UserCheck
  },
  {
    title: '代表权',
    description: '组织代表活动，反映民意',
    icon: Users
  }
])

// 政协领导班子
const cppccLeadership = ref([
  {
    name: '周文斌',
    position: '政协主席',
    responsibilities: ['政协全面工作', '政治协商', '民主监督']
  },
  {
    name: '胡晓燕',
    position: '政协副主席',
    responsibilities: ['参政议政', '委员联络', '界别工作']
  }
])

// 政协界别组成
const cppccGroupsList = ref([
  {
    name: '经济界',
    memberCount: 8,
    description: '企业家、经济专家等',
    icon: Factory
  },
  {
    name: '教育界',
    memberCount: 6,
    description: '教育工作者、文化人士',
    icon: GraduationCap
  },
  {
    name: '医卫界',
    memberCount: 5,
    description: '医务工作者、卫生专家',
    icon: Heart
  },
  {
    name: '农业界',
    memberCount: 6,
    description: '农业专家、合作社负责人',
    icon: Briefcase
  },
  {
    name: '社会界',
    memberCount: 3,
    description: '社会组织、群团代表',
    icon: Globe
  }
])

// 工作运行机制
const workMechanism = ref([
  {
    title: '党委决策',
    description: '党委统一领导，把方向、管大局、作决策'
  },
  {
    title: '政府执行',
    description: '政府贯彻落实，抓执行、促发展、惠民生'
  },
  {
    title: '人大监督',
    description: '人大依法监督，保民主、促法治、强监督'
  },
  {
    title: '政协协商',
    description: '政协民主协商，聚共识、汇智慧、添力量'
  }
])
</script>

<style scoped>
.four-major-bodies-page {
  width: 100%;
  background-color: #fafbfc;
  min-height: 100vh;
  padding: 20px;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #64748b 0%, #475569 100%);
  color: white;
  padding: 30px;
  border-radius: 8px;
  margin-bottom: 30px;
  box-shadow: 0 2px 12px rgba(100, 116, 139, 0.15);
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

/* 组织架构概览 */
.organization-overview {
  margin-bottom: 40px;
}

.overview-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 20px;
}

.overview-card {
  background: white;
  border-radius: 8px;
  padding: 24px;
  box-shadow: 0 1px 6px rgba(0, 0, 0, 0.05);
  border: 1px solid #e2e8f0;
  transition: all 0.2s ease;
}

.overview-card:hover {
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  transform: translateY(-2px);
}

.card-header {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
}

.card-icon {
  width: 48px;
  height: 48px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 16px;
}

.overview-card.party .card-icon {
  background: #fef2f2;
  color: #dc2626;
}

.overview-card.government .card-icon {
  background: #eff6ff;
  color: #2563eb;
}

.overview-card.congress .card-icon {
  background: #f0fdf4;
  color: #16a34a;
}

.overview-card.cppcc .card-icon {
  background: #fefce8;
  color: #ca8a04;
}

.card-icon .icon {
  width: 24px;
  height: 24px;
}

.card-title {
  font-size: 18px;
  font-weight: 600;
  color: #1e293b;
}

.card-stats {
  display: flex;
  gap: 24px;
}

.stat-item {
  display: flex;
  flex-direction: column;
  align-items: center;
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

/* 详细结构 */
.detailed-structure {
  display: flex;
  flex-direction: column;
  gap: 40px;
  margin-bottom: 40px;
}

.structure-section {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 6px rgba(0, 0, 0, 0.05);
  border: 1px solid #e2e8f0;
  overflow: hidden;
}

.section-header {
  background: #f8fafc;
  padding: 24px;
  border-bottom: 1px solid #e2e8f0;
}

.section-title {
  display: flex;
  align-items: center;
  font-size: 20px;
  font-weight: 600;
  color: #1e293b;
  margin-bottom: 8px;
}

.section-icon {
  width: 20px;
  height: 20px;
  margin-right: 12px;
  color: #64748b;
}

.section-description {
  font-size: 14px;
  color: #64748b;
}

.section-content {
  padding: 24px;
}

.subsection-title {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
  margin-bottom: 20px;
  padding-bottom: 8px;
  border-bottom: 2px solid #e2e8f0;
}

/* 领导班子 */
.leadership-structure {
  margin-bottom: 32px;
}

.leadership-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.leadership-card {
  background: #f8fafc;
  border-radius: 8px;
  padding: 20px;
  border: 1px solid #e2e8f0;
  display: flex;
  gap: 16px;
}

.member-avatar {
  width: 60px;
  height: 60px;
  border-radius: 50%;
  background: #e2e8f0;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.avatar-icon {
  width: 28px;
  height: 28px;
  color: #64748b;
}

.member-info {
  flex: 1;
}

.member-name {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
  margin-bottom: 4px;
}

.member-position {
  font-size: 14px;
  color: #64748b;
  margin-bottom: 12px;
}

.member-responsibilities {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.responsibility-item {
  font-size: 13px;
  color: #475569;
  padding: 2px 8px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e2e8f0;
}

/* 部门结构 */
.departments-structure,
.congress-functions,
.cppcc-groups {
  margin-top: 32px;
}

.departments-grid,
.groups-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 16px;
}

.department-card,
.group-card {
  background: #f8fafc;
  border-radius: 8px;
  padding: 20px;
  border: 1px solid #e2e8f0;
}

.dept-header,
.group-header {
  display: flex;
  align-items: center;
  margin-bottom: 16px;
}

.dept-icon,
.group-icon {
  width: 20px;
  height: 20px;
  color: #64748b;
  margin-right: 12px;
}

.dept-name,
.group-name {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
}

.dept-functions {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.function-item {
  display: flex;
  align-items: center;
  font-size: 14px;
  color: #475569;
}

.function-dot {
  width: 12px;
  height: 12px;
  color: #94a3b8;
  margin-right: 8px;
}

.group-members {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.members-count {
  font-size: 18px;
  font-weight: 600;
  color: #1e293b;
}

.members-description {
  font-size: 14px;
  color: #64748b;
}

/* 人大职能 */
.functions-list {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 16px;
}

.function-card {
  background: #f8fafc;
  border-radius: 8px;
  padding: 20px;
  border: 1px solid #e2e8f0;
  display: flex;
  gap: 16px;
}

.function-icon {
  width: 40px;
  height: 40px;
  border-radius: 8px;
  background: #e2e8f0;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.function-icon .icon {
  width: 20px;
  height: 20px;
  color: #64748b;
}

.function-content {
  flex: 1;
}

.function-title {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
  margin-bottom: 4px;
}

.function-description {
  font-size: 14px;
  color: #64748b;
}

/* 工作机制 */
.work-mechanism {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 6px rgba(0, 0, 0, 0.05);
  border: 1px solid #e2e8f0;
  padding: 32px;
}

.mechanism-header {
  text-align: center;
  margin-bottom: 32px;
}

.mechanism-title {
  font-size: 24px;
  font-weight: 600;
  color: #1e293b;
  margin-bottom: 8px;
}

.mechanism-subtitle {
  font-size: 16px;
  color: #64748b;
}

.mechanism-flow {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 24px;
  flex-wrap: wrap;
}

.flow-step {
  display: flex;
  align-items: center;
  gap: 16px;
}

.step-number {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  background: #64748b;
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 16px;
  font-weight: 600;
  flex-shrink: 0;
}

.step-content {
  text-align: center;
  min-width: 120px;
}

.step-title {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
  margin-bottom: 4px;
}

.step-description {
  font-size: 14px;
  color: #64748b;
  line-height: 1.4;
}

.step-arrow {
  color: #94a3b8;
}

.arrow-icon {
  width: 20px;
  height: 20px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .four-major-bodies-page {
    padding: 15px;
  }
  
  .overview-grid {
    grid-template-columns: 1fr;
  }
  
  .leadership-grid {
    grid-template-columns: 1fr;
  }
  
  .departments-grid,
  .groups-grid,
  .functions-list {
    grid-template-columns: 1fr;
  }
  
  .mechanism-flow {
    flex-direction: column;
    gap: 16px;
  }
  
  .flow-step {
    flex-direction: column;
    text-align: center;
  }
  
  .step-arrow {
    transform: rotate(90deg);
  }
  
  .leadership-card,
  .function-card {
    flex-direction: column;
    text-align: center;
  }
  
  .page-title {
    font-size: 24px;
  }
}
</style>