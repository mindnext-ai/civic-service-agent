<template>
<div class="veteran-employment-page">
  <!-- 页面标题和操作按钮 -->
  <div class="page-header">
    <h2 class="page-title">就业服务</h2>
    <div class="header-actions">
      <button class="add-btn" @click="openAddDialog">
        <i class="add-icon">➕</i> 新增岗位
      </button>
      <button class="export-btn" @click="exportJobData">
        <i class="export-icon">📊</i> 导出数据
      </button>
      <button class="print-btn" @click="printJobList">
        <i class="print-icon">🖨️</i> 打印岗位
      </button>
    </div>
  </div>

  <!-- 就业统计信息 -->
  <div class="stats-overview">
    <div class="stats-card">
      <div class="stats-icon" style="background: #e3f2fd;">
        <span style="font-size: 24px; color: #1976d2;">👔</span>
      </div>
      <div class="stats-content">
        <div class="stats-value">{{ employmentStats.totalJobs }}</div>
        <div class="stats-label">岗位总数</div>
      </div>
      <div class="stats-trend" :class="employmentStats.jobsTrend > 0 ? 'up' : 'down'">
        {{ employmentStats.jobsTrend > 0 ? '↑' : '↓' }} {{ Math.abs(employmentStats.jobsTrend) }}%
      </div>
    </div>
    
    <div class="stats-card">
      <div class="stats-icon" style="background: #f3e5f5;">
        <span style="font-size: 24px; color: #7b1fa2;">👥</span>
      </div>
      <div class="stats-content">
        <div class="stats-value">{{ employmentStats.employedCount }}</div>
        <div class="stats-label">已就业人数</div>
      </div>
      <div class="stats-detail">占比 {{ employmentStats.employedRate }}%</div>
    </div>
    
    <div class="stats-card">
      <div class="stats-icon" style="background: #e8f5e9;">
        <span style="font-size: 24px; color: #388e3c;">🔍</span>
      </div>
      <div class="stats-content">
        <div class="stats-value">{{ employmentStats.seekingCount }}</div>
        <div class="stats-label">求职人数</div>
      </div>
      <div class="stats-detail">占比 {{ employmentStats.seekingRate }}%</div>
    </div>
    
    <div class="stats-card">
      <div class="stats-icon" style="background: #fff3e0;">
        <span style="font-size: 24px; color: #f57c00;">🏭</span>
      </div>
      <div class="stats-content">
        <div class="stats-value">{{ employmentStats.companyCount }}</div>
        <div class="stats-label">合作企业</div>
      </div>
      <div class="stats-detail">本月新增 {{ employmentStats.newCompanies }}</div>
    </div>
  </div>

  <!-- 就业类型统计 -->
  <div class="employment-distribution">
    <div class="section-header">
      <h3 class="section-title">就业分布情况</h3>
    </div>
    <div class="distribution-grid">
      <div class="distribution-chart">
        <h4 class="chart-title">岗位行业分布</h4>
        <div class="pie-chart">
          <div class="pie-segments">
            <div v-for="(segment, index) in industryData" :key="'industry-' + index"
                class="pie-segment"
                :style="{
                  '--segment-start': segment.startAngle + 'deg',
                  '--segment-end': segment.endAngle + 'deg',
                  '--segment-color': segment.color
                }"
                @mouseover="activeIndustry = segment"
                @mouseleave="activeIndustry = null">
            </div>
          </div>
          <div class="pie-center">
            <div v-if="activeIndustry">
              <div class="pie-center-value">{{ activeIndustry.count }}</div>
              <div class="pie-center-label">{{ activeIndustry.name }}</div>
            </div>
            <div v-else>
              <div class="pie-center-value">{{ employmentStats.totalJobs }}</div>
              <div class="pie-center-label">总岗位</div>
            </div>
          </div>
        </div>
        <div class="chart-legend">
          <div v-for="(segment, index) in industryData" :key="'legend-' + index" class="legend-item">
            <div class="legend-color" :style="{ backgroundColor: segment.color }"></div>
            <div class="legend-label">{{ segment.name }}</div>
            <div class="legend-value">{{ segment.count }}个</div>
            <div class="legend-percentage">{{ segment.percentage }}%</div>
          </div>
        </div>
      </div>
      
      <div class="distribution-bars">
        <h4 class="chart-title">岗位薪资分布</h4>
        <div v-if="salaryRanges.length === 0" class="no-data-chart">
          <div class="no-data-text">暂无薪资分布数据</div>
        </div>
        <div v-else class="salary-bars">
          <div v-for="(range, index) in salaryRanges" :key="index" class="salary-bar-item">
            <div class="bar-label">{{ range.label }}</div>
            <div class="bar-container">
              <div class="bar" :style="{ width: range.percentage + '%', backgroundColor: range.color }"></div>
            </div>
            <div class="bar-value">{{ range.count }}个</div>
            <div class="bar-percentage">{{ range.percentage }}%</div>
          </div>
        </div>
      </div>
    </div>
  </div>

  <!-- 搜索和筛选 -->
  <div class="filter-container">
    <div class="search-container">
      <input 
        type="text" 
        v-model="searchKeyword" 
        placeholder="搜索职位名称或公司" 
        class="search-input"
        @input="currentPage = 1"
        @keyup.enter="loadJobs"
      />
      <button class="search-btn" @click="loadJobs">
        <i class="search-icon">🔍</i>
      </button>
    </div>
    <div class="filter-group">
      <label>行业类型:</label>
      <select v-model="filters.industry" @change="currentPage = 1; loadJobs()">
        <option value="all">全部</option>
        <option value="制造业">制造业</option>
        <option value="服务业">服务业</option>
        <option value="建筑业">建筑业</option>
        <option value="IT互联网">IT互联网</option>
        <option value="教育培训">教育培训</option>
        <option value="医疗卫生">医疗卫生</option>
        <option value="金融业">金融业</option>
        <option value="政府机构">政府机构</option>
      </select>
    </div>
    <div class="filter-group">
      <label>薪资范围:</label>
      <select v-model="filters.salaryRange" @change="currentPage = 1; loadJobs()">
        <option value="all">全部</option>
        <option value="3000以下">3000元以下</option>
        <option value="3000-5000">3000-5000元</option>
        <option value="5000-8000">5000-8000元</option>
        <option value="8000-12000">8000-12000元</option>
        <option value="12000以上">12000元以上</option>
      </select>
    </div>
    <div class="filter-group">
      <label>工作类型:</label>
      <select v-model="filters.jobType" @change="currentPage = 1; loadJobs()">
        <option value="all">全部</option>
        <option value="全职">全职</option>
        <option value="兼职">兼职</option>
        <option value="灵活就业">灵活就业</option>
      </select>
    </div>
    <div class="filter-group">
      <label>岗位状态:</label>
      <select v-model="filters.status" @change="currentPage = 1; loadJobs()">
        <option value="all">全部</option>
        <option value="active">招聘中</option>
        <option value="closed">已下架</option>
      </select>
    </div>
    <button class="reset-btn" @click="resetFilters">重置筛选</button>
  </div>

  <!-- 岗位列表 -->
  <div class="table-container">
    <div v-if="loading" class="no-data">
      加载中...
    </div>
    <div v-else-if="displayedJobs.length === 0" class="no-data">
      没有找到符合条件的岗位
    </div>
    
    <table v-else class="data-table">
      <thead>
        <tr>
          <th>职位名称</th>
          <th>薪资待遇</th>
          <th>工作类型</th>
          <th>公司名称</th>
          <th>所属行业</th>
          <th>工作地点</th>
          <th>工作经验</th>
          <th>学历要求</th>
          <th>发布时间</th>
          <th>状态</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="(job, index) in displayedJobs" :key="index">
          <td>
            <div style="font-weight: 500;">{{ job.title }}</div>
          </td>
          <td>{{ job.salary }}</td>
          <td>{{ job.jobType }}</td>
          <td>{{ job.company }}</td>
          <td>{{ job.industry }}</td>
          <td>{{ job.location }}</td>
          <td>{{ job.experience }}</td>
          <td>{{ job.education }}</td>
          <td>{{ job.publishDate }}</td>
          <td>
            <span :class="job.status === 'active' ? 'status-normal' : 'status-warning'" style="padding: 3px 8px; border-radius: 12px; font-size: 12px; font-weight: 500;">
              {{ job.status === 'active' ? '招聘中' : '已下架' }}
            </span>
          </td>
          <td class="action-cell">
            <button @click="viewJobDetail(job)" class="btn-link">查看</button>
            <button @click="applyJob(job)" class="btn-link">申请</button>
            <button @click="editJob(job)" class="btn-link">编辑</button>
            <button @click="confirmDeleteJob(job)" class="btn-link danger">删除</button>
          </td>
        </tr>
      </tbody>
    </table>
  </div>

  <!-- 分页控件 -->
  <div class="pagination" v-if="totalPages > 1">
    <span>共 {{ total }} 条记录</span>
    <div class="pagination-controls">
      <button 
        :disabled="currentPage === 1" 
        @click="currentPage--; loadJobs()"
      >上一页</button>
      <span>第 {{ currentPage }} / {{ totalPages }} 页</span>
      <button 
        :disabled="currentPage === totalPages" 
        @click="currentPage++; loadJobs()"
      >下一页</button>
    </div>
  </div>

  <!-- 岗位详情模态框 -->
  <div class="modal" v-if="showDetailModal">
    <div class="modal-content detail-modal">
      <div class="modal-header">
        <h3>岗位详情</h3>
        <button class="close-btn" @click="showDetailModal = false">×</button>
      </div>
      <div class="modal-body">
        <div class="job-detail" v-if="selectedJob">
          <div class="detail-header">
            <div class="detail-title">{{ selectedJob.title }}</div>
            <div class="detail-salary">{{ selectedJob.salary }}</div>
          </div>
          
          <div class="detail-company">
            <div class="company-info">
              <div class="company-name">{{ selectedJob.company }}</div>
              <div class="company-meta">
                <span class="company-industry">{{ selectedJob.industry }}</span>
                <span class="company-size">{{ selectedJob.companySize }}</span>
              </div>
              <div class="company-address">
                <i class="address-icon">📍</i>
                <span>{{ selectedJob.location }}</span>
              </div>
            </div>
          </div>
          
          <div class="detail-tags">
            <div class="detail-tag job-type">{{ selectedJob.jobType }}</div>
            <div class="detail-tag job-experience">{{ selectedJob.experience }}</div>
            <div class="detail-tag job-education">{{ selectedJob.education }}</div>
            <div class="detail-tag job-date">发布时间: {{ selectedJob.publishDate }}</div>
          </div>
          
          <div class="detail-section">
            <h4>职位描述</h4>
            <div class="detail-description">{{ selectedJob.description }}</div>
          </div>
          
          <div class="detail-section">
            <h4>工作职责</h4>
            <div class="detail-responsibilities">
              <div v-for="(responsibility, index) in selectedJob.responsibilities" :key="index" class="detail-item">
                <div class="item-number">{{ index + 1 }}</div>
                <div class="item-content">{{ responsibility }}</div>
              </div>
            </div>
          </div>
          
          <div class="detail-section">
            <h4>任职要求</h4>
            <div class="detail-requirements">
              <div v-for="(requirement, index) in selectedJob.requirements" :key="index" class="detail-item">
                <div class="item-number">{{ index + 1 }}</div>
                <div class="item-content">{{ requirement }}</div>
              </div>
            </div>
          </div>
          
          <div class="detail-section">
            <h4>福利待遇</h4>
            <div class="detail-benefits">
              <div v-for="(benefit, index) in selectedJob.benefits" :key="index" class="benefit-tag">
                {{ benefit }}
              </div>
            </div>
          </div>
          
          <div class="detail-section">
            <h4>联系方式</h4>
            <div class="detail-contact">
              <div class="contact-item">
                <div class="contact-label">联系人:</div>
                <div class="contact-value">{{ selectedJob.contactPerson }}</div>
              </div>
              <div class="contact-item">
                <div class="contact-label">联系电话:</div>
                <div class="contact-value">{{ selectedJob.contactPhone }}</div>
              </div>
              <div class="contact-item">
                <div class="contact-label">电子邮箱:</div>
                <div class="contact-value">{{ selectedJob.contactEmail }}</div>
              </div>
            </div>
          </div>
          
          <div class="detail-section">
            <h4>其他说明</h4>
            <div class="detail-remarks">{{ selectedJob.remarks || '无' }}</div>
          </div>
        </div>
      </div>
      <div class="modal-footer">
        <button class="apply-btn wide-btn" @click="applyJob(selectedJob)">
          申请岗位
        </button>
        <button class="edit-btn" @click="editJob(selectedJob)">
          编辑岗位
        </button>
        <button class="cancel-btn" @click="showDetailModal = false">关闭</button>
      </div>
    </div>
  </div>

  <!-- 新增/编辑岗位模态框 -->
  <div class="modal" v-if="showAddJobModal || showEditModal">
    <div class="modal-content edit-modal">
      <div class="modal-header">
        <h3>{{ showEditModal ? '编辑岗位信息' : '新增岗位' }}</h3>
        <button class="close-btn" @click="closeEditModal">×</button>
      </div>
      <div class="modal-body">
        <form class="job-form" @submit.prevent="saveJob">
          <div class="form-section">
            <h4>基本信息</h4>
            <div class="form-group">
              <label for="title">职位名称 <span class="required">*</span></label>
              <input type="text" id="title" v-model="jobForm.title" required>
            </div>
            
            <div class="form-row">
              <div class="form-group">
                <label for="salary">薪资待遇 <span class="required">*</span></label>
                <input type="text" id="salary" v-model="jobForm.salary" required placeholder="如：5000-8000元/月">
              </div>
              
              <div class="form-group">
                <label for="jobType">工作类型 <span class="required">*</span></label>
                <select id="jobType" v-model="jobForm.jobType" required>
                  <option value="全职">全职</option>
                  <option value="兼职">兼职</option>
                  <option value="灵活就业">灵活就业</option>
                </select>
              </div>
            </div>
            
            <div class="form-row">
              <div class="form-group">
                <label for="experience">工作经验 <span class="required">*</span></label>
                <select id="experience" v-model="jobForm.experience" required>
                  <option value="经验不限">经验不限</option>
                  <option value="应届毕业生">应届毕业生</option>
                  <option value="1-3年">1-3年</option>
                  <option value="3-5年">3-5年</option>
                  <option value="5-10年">5-10年</option>
                  <option value="10年以上">10年以上</option>
                </select>
              </div>
              
              <div class="form-group">
                <label for="education">学历要求 <span class="required">*</span></label>
                <select id="education" v-model="jobForm.education" required>
                  <option value="学历不限">学历不限</option>
                  <option value="初中">初中</option>
                  <option value="高中">高中</option>
                  <option value="中专">中专</option>
                  <option value="大专">大专</option>
                  <option value="本科">本科</option>
                  <option value="硕士">硕士</option>
                  <option value="博士">博士</option>
                </select>
              </div>
            </div>
          </div>
          
          <div class="form-section">
            <h4>公司信息</h4>
            <div class="form-row">
              <div class="form-group">
                <label for="company">公司名称 <span class="required">*</span></label>
                <input type="text" id="company" v-model="jobForm.company" required>
              </div>
              
              <div class="form-group">
                <label for="industry">所属行业 <span class="required">*</span></label>
                <select id="industry" v-model="jobForm.industry" required>
                  <option value="制造业">制造业</option>
                  <option value="服务业">服务业</option>
                  <option value="建筑业">建筑业</option>
                  <option value="IT互联网">IT互联网</option>
                  <option value="教育培训">教育培训</option>
                  <option value="医疗卫生">医疗卫生</option>
                  <option value="金融业">金融业</option>
                  <option value="政府机构">政府机构</option>
                </select>
              </div>
            </div>
            
            <div class="form-row">
              <div class="form-group">
                <label for="companySize">公司规模 <span class="required">*</span></label>
                <select id="companySize" v-model="jobForm.companySize" required>
                  <option value="少于50人">少于50人</option>
                  <option value="50-200人">50-200人</option>
                  <option value="200-500人">200-500人</option>
                  <option value="500-1000人">500-1000人</option>
                  <option value="1000人以上">1000人以上</option>
                </select>
              </div>
              
              <div class="form-group">
                <label for="location">工作地点 <span class="required">*</span></label>
                <input type="text" id="location" v-model="jobForm.location" required>
              </div>
            </div>
          </div>
          
          <div class="form-section">
            <h4>职位详情</h4>
            <div class="form-group">
              <label for="description">职位描述 <span class="required">*</span></label>
              <textarea id="description" v-model="jobForm.description" rows="3" required></textarea>
            </div>
            
            <div class="form-group">
              <label>工作职责 <span class="required">*</span></label>
              <div class="dynamic-list">
                <div v-for="(responsibility, index) in jobForm.responsibilities" :key="'resp-' + index" class="dynamic-item">
                  <div class="item-number">{{ index + 1 }}</div>
                  <input type="text" v-model="jobForm.responsibilities[index]" placeholder="请输入工作职责">
                  <button type="button" class="remove-btn" @click="removeResponsibility(index)">×</button>
                </div>
                <button type="button" class="add-item-btn" @click="addResponsibility">
                  <i class="add-icon">+</i> 添加工作职责
                </button>
              </div>
            </div>
            
            <div class="form-group">
              <label>任职要求 <span class="required">*</span></label>
              <div class="dynamic-list">
                <div v-for="(requirement, index) in jobForm.requirements" :key="'req-' + index" class="dynamic-item">
                  <div class="item-number">{{ index + 1 }}</div>
                  <input type="text" v-model="jobForm.requirements[index]" placeholder="请输入任职要求">
                  <button type="button" class="remove-btn" @click="removeRequirement(index)">×</button>
                </div>
                <button type="button" class="add-item-btn" @click="addRequirement">
                  <i class="add-icon">+</i> 添加任职要求
                </button>
              </div>
            </div>
            
            <div class="form-group">
              <label>福利待遇</label>
              <div class="dynamic-list">
                <div v-for="(benefit, index) in jobForm.benefits" :key="'ben-' + index" class="dynamic-item">
                  <input type="text" v-model="jobForm.benefits[index]" placeholder="请输入福利待遇">
                  <button type="button" class="remove-btn" @click="removeBenefit(index)">×</button>
                </div>
                <button type="button" class="add-item-btn" @click="addBenefit">
                  <i class="add-icon">+</i> 添加福利待遇
                </button>
              </div>
            </div>
          </div>
          
          <div class="form-section">
            <h4>联系方式</h4>
            <div class="form-row">
              <div class="form-group">
                <label for="contactPerson">联系人 <span class="required">*</span></label>
                <input type="text" id="contactPerson" v-model="jobForm.contactPerson" required>
              </div>
              
              <div class="form-group">
                <label for="contactPhone">联系电话 <span class="required">*</span></label>
                <input type="text" id="contactPhone" v-model="jobForm.contactPhone" required>
              </div>
            </div>
            
            <div class="form-group">
              <label for="contactEmail">电子邮箱</label>
              <input type="email" id="contactEmail" v-model="jobForm.contactEmail">
            </div>
          </div>
          
          <div class="form-section">
            <h4>其他信息</h4>
            <div class="form-group">
              <label for="status">岗位状态 <span class="required">*</span></label>
              <select id="status" v-model="jobForm.status" required>
                <option value="active">招聘中</option>
                <option value="closed">已下架</option>
              </select>
            </div>
            <div class="form-group">
              <label for="remarks">备注说明</label>
              <textarea id="remarks" v-model="jobForm.remarks" rows="3"></textarea>
            </div>
          </div>
          
          <div class="form-actions">
            <button type="submit" class="submit-btn">{{ showEditModal ? '保存修改' : '添加岗位' }}</button>
            <button type="button" class="cancel-btn" @click="closeEditModal">取消</button>
          </div>
        </form>
      </div>
    </div>
  </div>

  <!-- 申请岗位模态框 -->
  <div class="modal" v-if="showApplyModal">
    <div class="modal-content apply-modal">
      <div class="modal-header">
        <h3>申请岗位</h3>
        <button class="close-btn" @click="showApplyModal = false">×</button>
      </div>
      <div class="modal-body">
        <div class="apply-job-title" v-if="selectedJob">
          申请职位：<span>{{ selectedJob.title }}</span> - <span>{{ selectedJob.company }}</span>
        </div>
        
        <form class="apply-form" @submit.prevent="submitApplication">
          <div class="form-section">
            <h4>求职者信息</h4>
            <div class="form-row">
              <div class="form-group">
                <label for="applicantName">姓名 <span class="required">*</span></label>
                <input type="text" id="applicantName" v-model="applicationForm.name" required>
              </div>
              
              <div class="form-group">
                <label for="applicantPhone">联系电话 <span class="required">*</span></label>
                <input type="text" id="applicantPhone" v-model="applicationForm.phone" required>
              </div>
            </div>
            
            <div class="form-row">
              <div class="form-group">
                <label for="applicantEmail">电子邮箱</label>
                <input type="email" id="applicantEmail" v-model="applicationForm.email">
              </div>
              
              <div class="form-group">
                <label for="applicantAge">年龄</label>
                <input type="number" id="applicantAge" v-model="applicationForm.age">
              </div>
            </div>
          </div>
          
          <div class="form-section">
            <h4>个人简历</h4>
            <div class="form-group">
              <label for="education">最高学历 <span class="required">*</span></label>
              <select id="education" v-model="applicationForm.education" required>
                <option value="初中">初中</option>
                <option value="高中">高中</option>
                <option value="中专">中专</option>
                <option value="大专">大专</option>
                <option value="本科">本科</option>
                <option value="硕士">硕士</option>
                <option value="博士">博士</option>
              </select>
            </div>
            
            <div class="form-group">
              <label for="workExperience">工作经验 <span class="required">*</span></label>
              <textarea id="workExperience" v-model="applicationForm.workExperience" rows="3" required placeholder="请简要描述您的工作经历，包括时间、公司、职位等信息"></textarea>
            </div>
            
            <div class="form-group">
              <label for="skills">专业技能</label>
              <textarea id="skills" v-model="applicationForm.skills" rows="2" placeholder="请列出您掌握的专业技能或获得的资格证书"></textarea>
            </div>
            
            <div class="form-group">
              <label for="selfIntroduction">自我介绍</label>
              <textarea id="selfIntroduction" v-model="applicationForm.selfIntroduction" rows="3" placeholder="请简要介绍自己的优势和求职意向"></textarea>
            </div>
          </div>
          
          <div class="form-section">
            <h4>申请说明</h4>
            <div class="form-group">
              <label for="expectedSalary">期望薪资 <span class="required">*</span></label>
              <input type="text" id="expectedSalary" v-model="applicationForm.expectedSalary" required placeholder="如：6000元/月">
            </div>
            
            <div class="form-group">
              <label for="entryTime">到岗时间 <span class="required">*</span></label>
              <select id="entryTime" v-model="applicationForm.entryTime" required>
                <option value="随时到岗">随时到岗</option>
                <option value="一周内">一周内</option>
                <option value="两周内">两周内</option>
                <option value="一个月内">一个月内</option>
                <option value="需协商">需协商</option>
              </select>
            </div>
            
            <div class="form-group">
              <label for="applicationReason">申请理由</label>
              <textarea id="applicationReason" v-model="applicationForm.applicationReason" rows="2" placeholder="请简要说明为什么申请这个职位，您认为自己适合的原因"></textarea>
            </div>
          </div>
          
          <div class="form-section">
            <h4>退役军人信息</h4>
            <div class="form-row">
              <div class="form-group">
                <label for="serviceType">服役类型</label>
                <select id="serviceType" v-model="applicationForm.serviceType">
                  <option value="义务兵">义务兵</option>
                  <option value="士官">士官</option>
                  <option value="军官">军官</option>
                  <option value="文职干部">文职干部</option>
                </select>
              </div>
              
              <div class="form-group">
                <label for="serviceYears">服役年限</label>
                <input type="number" id="serviceYears" v-model="applicationForm.serviceYears">
              </div>
            </div>
            
            <div class="form-group">
              <label for="militarySkills">军事技能特长</label>
              <textarea id="militarySkills" v-model="applicationForm.militarySkills" rows="2" placeholder="请简要描述您在军队中获得的技能特长或荣誉"></textarea>
            </div>
          </div>
          
          <div class="form-group resume-upload">
            <label>简历上传</label>
            <div class="upload-container">
              <button type="button" class="upload-btn">
                <i class="upload-icon">📎</i> 上传简历
              </button>
              <span class="upload-tip">支持PDF、Word格式，大小不超过10MB</span>
            </div>
          </div>
          
          <div class="form-actions">
            <button type="submit" class="submit-btn">提交申请</button>
            <button type="button" class="cancel-btn" @click="showApplyModal = false">取消</button>
          </div>
        </form>
      </div>
    </div>
  </div>

  <!-- 删除确认模态框 -->
  <div class="modal" v-if="showDeleteModal">
    <div class="modal-content delete-modal">
      <div class="modal-header">
        <h3>删除确认</h3>
        <button class="close-btn" @click="showDeleteModal = false">×</button>
      </div>
      <div class="modal-body">
        <p class="delete-message">
          确定要删除 <span class="delete-name">{{ selectedJob ? selectedJob.title : '' }}</span> 岗位吗？此操作不可撤销。
        </p>
      </div>
      <div class="modal-footer">
        <button class="delete-confirm-btn" @click="deleteJob">确定删除</button>
        <button class="cancel-btn" @click="showDeleteModal = false">取消</button>
      </div>
    </div>
  </div>
  
  <!-- 申请成功提示模态框 -->
  <div class="modal" v-if="showSuccessModal">
    <div class="modal-content success-modal">
      <div class="modal-header">
        <h3>申请成功</h3>
        <button class="close-btn" @click="showSuccessModal = false">×</button>
      </div>
      <div class="modal-body">
        <div class="success-icon">✅</div>
        <p class="success-message">
          您的岗位申请已成功提交！
        </p>
        <p class="success-detail">
          我们会尽快处理您的申请，并通过电话联系您安排面试。
        </p>
      </div>
      <div class="modal-footer">
        <button class="confirm-btn" @click="showSuccessModal = false">确定</button>
      </div>
    </div>
  </div>
</div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import jobPostAPI from '@/api/village-management/jobPost.js';
import jobApplicationAPI from '@/api/village-management/jobApplication.js';

// 就业统计数据
const employmentStats = ref({
  totalJobs: 0,
  jobsTrend: 0,
  employedCount: 0,
  employedRate: 0,
  seekingCount: 0,
  seekingRate: 0,
  companyCount: 0,
  newCompanies: 0
});

// 行业分布数据
const industryData = ref([]);

// 行业颜色映射
const industryColors = {
  '制造业': '#3498db',
  '服务业': '#e74c3c',
  '建筑业': '#2ecc71',
  'IT互联网': '#f39c12',
  '教育培训': '#9b59b6',
  '医疗卫生': '#1abc9c',
  '金融业': '#34495e',
  '政府机构': '#d35400'
};

// 饼图交互状态
const activeIndustry = ref(null);

// 薪资范围数据
const salaryRanges = ref([]);

// 薪资范围颜色映射
const salaryColors = {
  '3000以下': '#3498db',
  '3000-5000': '#2ecc71',
  '5000-8000': '#f39c12',
  '8000-12000': '#e74c3c',
  '12000以上': '#9b59b6'
};

// 表格数据
const loading = ref(false);
const tableData = ref([]);
const total = ref(0);
const currentPage = ref(1);
const pageSize = ref(8);

// 搜索和筛选
const searchKeyword = ref('');
const filters = ref({
  industry: 'all',
  salaryRange: 'all',
  jobType: 'all',
  status: 'all'
});

// 加载岗位数据
const loadJobs = async () => {
  try {
    loading.value = true;
    console.log('加载岗位数据', filters.value);
    
    const params = {
      page: currentPage.value,
      pageSize: pageSize.value,
      keyword: searchKeyword.value || undefined,
      industry: filters.value.industry !== 'all' ? filters.value.industry : undefined,
      salaryRange: filters.value.salaryRange !== 'all' ? filters.value.salaryRange : undefined,
      jobType: filters.value.jobType !== 'all' ? filters.value.jobType : undefined,
      status: filters.value.status !== 'all' ? filters.value.status : undefined
    };
    
    console.log('API请求参数:', params);
    const response = await jobPostAPI.getJobPostList(params);
    console.log('API响应:', response);
    
    if (response && response.data) {
      // 处理JSON格式的数组字段
      const processedList = (response.data.list || []).map(job => {
        // 解析JSON字符串字段
        if (job.responsibilities && typeof job.responsibilities === 'string') {
          try {
            job.responsibilities = JSON.parse(job.responsibilities);
          } catch (e) {
            job.responsibilities = [];
          }
        }
        if (job.requirements && typeof job.requirements === 'string') {
          try {
            job.requirements = JSON.parse(job.requirements);
          } catch (e) {
            job.requirements = [];
          }
        }
        if (job.benefits && typeof job.benefits === 'string') {
          try {
            job.benefits = JSON.parse(job.benefits);
          } catch (e) {
            job.benefits = [];
          }
        }
        return job;
      });
      
      tableData.value = processedList;
      total.value = response.data.total || 0;
      console.log('加载成功，共', total.value, '条记录');
    } else {
      console.warn('API响应数据格式异常:', response);
      tableData.value = [];
      total.value = 0;
    }
  } catch (error) {
    console.error('加载岗位数据失败:', error);
    tableData.value = [];
    total.value = 0;
  } finally {
    loading.value = false;
  }
};

// 重置过滤器
const resetFilters = () => {
  searchKeyword.value = '';
  filters.value = {
    industry: 'all',
    salaryRange: 'all',
    jobType: 'all',
    status: 'all'
  };
  currentPage.value = 1;
  loadJobs();
};

// 分页显示的岗位数据（后端已分页）
const displayedJobs = computed(() => tableData.value);

// 总页数
const totalPages = computed(() => {
  return Math.ceil(total.value / pageSize.value);
});

// 模态框状态
const showDetailModal = ref(false);
const showAddJobModal = ref(false);
const showEditModal = ref(false);
const showDeleteModal = ref(false);
const showApplyModal = ref(false);
const showSuccessModal = ref(false);
const selectedJob = ref(null);

// 申请表单
const applicationForm = ref({
  name: '',
  phone: '',
  email: '',
  age: '',
  education: '大专',
  workExperience: '',
  skills: '',
  selfIntroduction: '',
  expectedSalary: '',
  entryTime: '随时到岗',
  applicationReason: '',
  serviceType: '义务兵',
  serviceYears: '',
  militarySkills: ''
});

// 岗位表单
const jobForm = ref({
  title: '',
  salary: '',
  jobType: '全职',
  experience: '经验不限',
  education: '学历不限',
  company: '',
  industry: '制造业',
  companySize: '50-200人',
  location: '',
  description: '',
  responsibilities: [''],
  requirements: [''],
  benefits: ['五险一金', '带薪年假'],
  contactPerson: '',
  contactPhone: '',
  contactEmail: '',
  remarks: '',
  status: 'active'
});

// 查看岗位详情
const viewJobDetail = async (job) => {
  try {
    const response = await jobPostAPI.getJobPostById(job.id);
    if (response && response.data) {
      // 处理JSON字段
      const jobData = response.data;
      if (jobData.responsibilities && typeof jobData.responsibilities === 'string') {
        try {
          jobData.responsibilities = JSON.parse(jobData.responsibilities);
        } catch (e) {
          jobData.responsibilities = [];
        }
      }
      if (jobData.requirements && typeof jobData.requirements === 'string') {
        try {
          jobData.requirements = JSON.parse(jobData.requirements);
        } catch (e) {
          jobData.requirements = [];
        }
      }
      if (jobData.benefits && typeof jobData.benefits === 'string') {
        try {
          jobData.benefits = JSON.parse(jobData.benefits);
        } catch (e) {
          jobData.benefits = [];
        }
      }
      selectedJob.value = jobData;
      showDetailModal.value = true;
    } else {
      alert('获取详情失败');
    }
  } catch (error) {
    console.error('获取岗位详情失败:', error);
    alert('获取详情失败');
  }
};

// 申请岗位
const applyJob = (job) => {
  selectedJob.value = job;
  showDetailModal.value = false;
  showApplyModal.value = true;
};

// 提交申请
const submitApplication = async () => {
  try {
    const applicationData = {
      jobPostId: selectedJob.value.id,
      applicantName: applicationForm.value.name,
      applicantPhone: applicationForm.value.phone,
      applicantEmail: applicationForm.value.email,
      applicantAge: applicationForm.value.age ? parseInt(applicationForm.value.age) : null,
      education: applicationForm.value.education,
      workExperience: applicationForm.value.workExperience,
      skills: applicationForm.value.skills,
      selfIntroduction: applicationForm.value.selfIntroduction,
      expectedSalary: applicationForm.value.expectedSalary,
      entryTime: applicationForm.value.entryTime,
      applicationReason: applicationForm.value.applicationReason,
      serviceType: applicationForm.value.serviceType,
      serviceYears: applicationForm.value.serviceYears ? parseInt(applicationForm.value.serviceYears) : null,
      militarySkills: applicationForm.value.militarySkills,
      status: 'pending'
    };
    
    const response = await jobApplicationAPI.createJobApplication(applicationData);
    if (response && response.code === 200) {
      showApplyModal.value = false;
      showSuccessModal.value = true;
      
      // 重置申请表单
      applicationForm.value = {
        name: '',
        phone: '',
        email: '',
        age: '',
        education: '大专',
        workExperience: '',
        skills: '',
        selfIntroduction: '',
        expectedSalary: '',
        entryTime: '随时到岗',
        applicationReason: '',
        serviceType: '义务兵',
        serviceYears: '',
        militarySkills: ''
      };
    } else {
      alert('提交申请失败: ' + (response.message || '未知错误'));
    }
  } catch (error) {
    console.error('提交申请失败:', error);
    alert('提交申请失败');
  }
};

// 编辑岗位
const editJob = async (job) => {
  try {
    const response = await jobPostAPI.getJobPostById(job.id);
    if (response && response.data) {
      const jobData = response.data;
      // 处理JSON字段
      if (jobData.responsibilities && typeof jobData.responsibilities === 'string') {
        try {
          jobData.responsibilities = JSON.parse(jobData.responsibilities);
        } catch (e) {
          jobData.responsibilities = [];
        }
      }
      if (jobData.requirements && typeof jobData.requirements === 'string') {
        try {
          jobData.requirements = JSON.parse(jobData.requirements);
        } catch (e) {
          jobData.requirements = [];
        }
      }
      if (jobData.benefits && typeof jobData.benefits === 'string') {
        try {
          jobData.benefits = JSON.parse(jobData.benefits);
        } catch (e) {
          jobData.benefits = [];
        }
      }
      selectedJob.value = jobData;
      jobForm.value = { ...jobData };
      showDetailModal.value = false;
      showEditModal.value = true;
    } else {
      alert('获取详情失败');
    }
  } catch (error) {
    console.error('获取岗位详情失败:', error);
    alert('获取详情失败');
  }
};

// 确认删除岗位
const confirmDeleteJob = (job) => {
  selectedJob.value = job;
  showDeleteModal.value = true;
};

// 删除岗位
const deleteJob = async () => {
  if (!selectedJob.value) return;
  
  try {
    const response = await jobPostAPI.deleteJobPost(selectedJob.value.id);
    if (response && response.code === 200) {
      alert('删除成功');
      showDeleteModal.value = false;
      loadJobs();
      loadStatistics();
      loadIndustryDistribution();
      loadSalaryDistribution();
    } else {
      alert('删除失败: ' + (response.message || '未知错误'));
    }
  } catch (error) {
    console.error('删除岗位失败:', error);
    alert('删除失败');
  }
};

// 关闭编辑模态框
const closeEditModal = () => {
  showAddJobModal.value = false;
  showEditModal.value = false;
};

// 添加工作职责
const addResponsibility = () => {
  jobForm.value.responsibilities.push('');
};

// 移除工作职责
const removeResponsibility = (index) => {
  jobForm.value.responsibilities.splice(index, 1);
  if (jobForm.value.responsibilities.length === 0) {
    jobForm.value.responsibilities.push('');
  }
};

// 添加任职要求
const addRequirement = () => {
  jobForm.value.requirements.push('');
};

// 移除任职要求
const removeRequirement = (index) => {
  jobForm.value.requirements.splice(index, 1);
  if (jobForm.value.requirements.length === 0) {
    jobForm.value.requirements.push('');
  }
};

// 添加福利待遇
const addBenefit = () => {
  jobForm.value.benefits.push('');
};

// 移除福利待遇
const removeBenefit = (index) => {
  jobForm.value.benefits.splice(index, 1);
};

// 打开新增对话框
const openAddDialog = () => {
  jobForm.value = {
    title: '',
    salary: '',
    jobType: '全职',
    experience: '经验不限',
    education: '学历不限',
    company: '',
    industry: '制造业',
    companySize: '50-200人',
    location: '',
    description: '',
    responsibilities: [''],
    requirements: [''],
    benefits: ['五险一金', '带薪年假'],
    contactPerson: '',
    contactPhone: '',
    contactEmail: '',
    remarks: '',
    status: 'active'
  };
  showEditModal.value = false;
  showAddJobModal.value = true;
};

// 保存岗位信息
const saveJob = async () => {
  try {
    // 过滤空值
    jobForm.value.responsibilities = jobForm.value.responsibilities.filter(item => item.trim() !== '');
    jobForm.value.requirements = jobForm.value.requirements.filter(item => item.trim() !== '');
    jobForm.value.benefits = jobForm.value.benefits.filter(item => item.trim() !== '');
    
    // 转换为JSON字符串
    const jobData = {
      ...jobForm.value,
      responsibilities: JSON.stringify(jobForm.value.responsibilities),
      requirements: JSON.stringify(jobForm.value.requirements),
      benefits: JSON.stringify(jobForm.value.benefits)
    };
    
    // 添加发布日期
    if (!jobData.publishDate) {
      const today = new Date();
      jobData.publishDate = today.toISOString().split('T')[0];
    }
    
    let response;
    if (showEditModal.value) {
      // 编辑现有岗位
      response = await jobPostAPI.updateJobPost(jobData.id, jobData);
    } else {
      // 添加新岗位
      response = await jobPostAPI.createJobPost(jobData);
    }
    
    if (response && response.code === 200) {
      alert(showEditModal.value ? '更新成功' : '创建成功');
      closeEditModal();
      loadJobs();
      loadStatistics();
      loadIndustryDistribution();
      loadSalaryDistribution();
    } else {
      alert((showEditModal.value ? '更新' : '创建') + '失败: ' + (response.message || '未知错误'));
    }
  } catch (error) {
    console.error('保存岗位数据失败:', error);
    alert('保存失败');
  }
};

// 加载统计信息
const loadStatistics = async () => {
  try {
    const response = await jobPostAPI.getJobPostStatistics();
    console.log('统计信息响应:', response);
    
    if (response && response.data) {
      employmentStats.value = {
        totalJobs: response.data.totalJobs || 0,
        jobsTrend: 0, // 趋势需要计算，暂时设为0
        employedCount: 0, // 需要从veteran表获取
        employedRate: 0,
        seekingCount: 0,
        seekingRate: 0,
        companyCount: response.data.companyCount || 0,
        newCompanies: 0 // 需要计算本月新增
      };
    }
  } catch (error) {
    console.error('加载统计信息失败:', error);
  }
};

// 加载行业分布数据
const loadIndustryDistribution = async () => {
  try {
    const response = await jobPostAPI.getIndustryDistribution();
    console.log('行业分布响应:', response);
    
    if (response && response.data) {
      const total = employmentStats.value.totalJobs || 1;
      let startAngle = 0;
      industryData.value = response.data.map(item => {
        const percentage = item.percentage !== undefined ? item.percentage : ((item.value || 0) / total * 100);
        const angle = (percentage / 100 * 360);
        const segment = {
          name: item.name,
          count: item.value,
          percentage: percentage,
          color: industryColors[item.name] || '#999999',
          startAngle: startAngle,
          endAngle: startAngle + angle
        };
        startAngle += angle;
        return segment;
      });
    }
  } catch (error) {
    console.error('加载行业分布失败:', error);
    industryData.value = [];
  }
};

// 加载薪资分布数据
const loadSalaryDistribution = async () => {
  try {
    const response = await jobPostAPI.getSalaryDistribution();
    console.log('薪资分布响应:', response);
    
    if (response && response.data) {
      salaryRanges.value = response.data.map(item => ({
        label: item.label,
        count: item.value,
        percentage: item.percentage || 0,
        color: salaryColors[item.label] || '#999999'
      }));
    }
  } catch (error) {
    console.error('加载薪资分布失败:', error);
    salaryRanges.value = [];
  }
};

// 导出岗位数据
const exportJobData = async () => {
  try {
    // 先获取所有符合筛选条件的数据
    const params = {
      page: 1,
      pageSize: 10000,
      keyword: searchKeyword.value || undefined,
      industry: filters.value.industry !== 'all' ? filters.value.industry : undefined,
      salaryRange: filters.value.salaryRange !== 'all' ? filters.value.salaryRange : undefined,
      jobType: filters.value.jobType !== 'all' ? filters.value.jobType : undefined,
      status: 'active'
    };
    
    const response = await jobPostAPI.getJobPostList(params);
    const exportData = response && response.data ? response.data.list : [];
    
    if (exportData.length === 0) {
      alert('没有可导出的数据');
      return;
    }
    
    // 定义表头
    const headers = [
      '序号', '职位名称', '薪资待遇', '工作类型', '工作经验', '学历要求', 
      '公司名称', '所属行业', '公司规模', '工作地点', '职位描述', 
      '工作职责', '任职要求', '福利待遇', '联系人', '联系电话', '电子邮箱', '备注', '发布日期'
    ];
    
    // 转换数据为CSV格式
    const csvRows = [
      headers.join(','),
      ...exportData.map((job, index) => {
        // 解析JSON字段
        let responsibilities = '';
        let requirements = '';
        let benefits = '';
        
        try {
          if (job.responsibilities) {
            const resp = typeof job.responsibilities === 'string' ? JSON.parse(job.responsibilities) : job.responsibilities;
            responsibilities = Array.isArray(resp) ? resp.join('；') : '';
          }
          if (job.requirements) {
            const req = typeof job.requirements === 'string' ? JSON.parse(job.requirements) : job.requirements;
            requirements = Array.isArray(req) ? req.join('；') : '';
          }
          if (job.benefits) {
            const ben = typeof job.benefits === 'string' ? JSON.parse(job.benefits) : job.benefits;
            benefits = Array.isArray(ben) ? ben.join('；') : '';
          }
        } catch (e) {
          // 解析失败时使用空字符串
        }
        
        return [
          index + 1,
          job.title || '',
          job.salary || '',
          job.jobType || '',
          job.experience || '',
          job.education || '',
          job.company || '',
          job.industry || '',
          job.companySize || '',
          job.location || '',
          (job.description || '').replace(/,/g, '，').replace(/\n/g, ' '),
          responsibilities.replace(/,/g, '，').replace(/\n/g, ' '),
          requirements.replace(/,/g, '，').replace(/\n/g, ' '),
          benefits.replace(/,/g, '，').replace(/\n/g, ' '),
          job.contactPerson || '',
          job.contactPhone || '',
          job.contactEmail || '',
          (job.remarks || '').replace(/,/g, '，').replace(/\n/g, ' '),
          job.publishDate || ''
        ].map(field => {
          const fieldStr = String(field);
          if (fieldStr.includes(',') || fieldStr.includes('"') || fieldStr.includes('\n')) {
            return `"${fieldStr.replace(/"/g, '""')}"`;
          }
          return fieldStr;
        }).join(',');
      })
    ];
    
    // 创建CSV内容（添加BOM以支持中文）
    const csvContent = '\ufeff' + csvRows.join('\n');
    
    // 创建下载链接
    const blob = new Blob([csvContent], { type: 'text/csv;charset=utf-8;' });
    const url = window.URL.createObjectURL(blob);
    const link = document.createElement('a');
    link.href = url;
    
    // 生成文件名
    const dateStr = new Date().toISOString().split('T')[0].replace(/-/g, '');
    link.download = `岗位信息_${dateStr}.csv`;
    
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
    window.URL.revokeObjectURL(url);
    
    alert(`成功导出 ${exportData.length} 条记录`);
  } catch (error) {
    console.error('导出岗位数据失败:', error);
    alert('导出失败: ' + (error.message || '未知错误'));
  }
};

// 打印岗位列表
const printJobList = async () => {
  try {
    const printData = displayedJobs.value;
    
    if (printData.length === 0) {
      alert('没有可打印的数据');
      return;
    }
    
    // 创建打印内容HTML
    const printContent = `
      <!DOCTYPE html>
      <html>
        <head>
          <meta charset="UTF-8">
          <title>岗位信息表</title>
          <style>
            @page {
              size: A4 landscape;
              margin: 15mm;
            }
            body {
              font-family: 'Microsoft YaHei', Arial, sans-serif;
              font-size: 12px;
              margin: 0;
              padding: 0;
            }
            .header {
              text-align: center;
              margin-bottom: 20px;
              border-bottom: 2px solid #333;
              padding-bottom: 10px;
            }
            .header h1 {
              margin: 0 0 10px 0;
              font-size: 24px;
              font-weight: bold;
            }
            table {
              width: 100%;
              border-collapse: collapse;
              margin-top: 10px;
            }
            th, td {
              border: 1px solid #333;
              padding: 6px;
              text-align: center;
              word-wrap: break-word;
            }
            th {
              background-color: #f0f0f0;
              font-weight: bold;
              font-size: 11px;
            }
            td {
              font-size: 10px;
            }
            .footer {
              margin-top: 20px;
              text-align: right;
              font-size: 11px;
              color: #666;
            }
          </style>
        </head>
        <body>
          <div class="header">
            <h1>岗位信息表</h1>
            <div>打印时间：${new Date().toLocaleString('zh-CN')} | 共 ${printData.length} 条记录</div>
          </div>
          <table>
            <thead>
              <tr>
                <th style="width: 40px;">序号</th>
                <th style="width: 100px;">职位名称</th>
                <th style="width: 100px;">薪资待遇</th>
                <th style="width: 60px;">工作类型</th>
                <th style="width: 80px;">公司名称</th>
                <th style="width: 80px;">所属行业</th>
                <th style="width: 120px;">工作地点</th>
                <th style="width: 80px;">联系人</th>
                <th style="width: 100px;">联系电话</th>
                <th style="width: 80px;">发布日期</th>
              </tr>
            </thead>
            <tbody>
              ${printData.map((job, index) => `
                <tr>
                  <td>${index + 1}</td>
                  <td>${job.title || ''}</td>
                  <td>${job.salary || ''}</td>
                  <td>${job.jobType || ''}</td>
                  <td>${job.company || ''}</td>
                  <td>${job.industry || ''}</td>
                  <td>${job.location || ''}</td>
                  <td>${job.contactPerson || ''}</td>
                  <td>${job.contactPhone || ''}</td>
                  <td>${job.publishDate || ''}</td>
                </tr>
              `).join('')}
            </tbody>
          </table>
          <div class="footer">第 1 页，共 1 页</div>
        </body>
      </html>
    `;
    
    // 打开新窗口进行打印
    const printWindow = window.open('', '_blank');
    if (!printWindow) {
      alert('无法打开打印窗口，请检查浏览器弹窗设置');
      return;
    }
    
    printWindow.document.write(printContent);
    printWindow.document.close();
    
    printWindow.onload = () => {
      setTimeout(() => {
        printWindow.print();
      }, 250);
    };
  } catch (error) {
    console.error('打印岗位列表失败:', error);
    alert('打印失败: ' + (error.message || '未知错误'));
  }
};

onMounted(async () => {
  // 先加载统计信息
  await loadStatistics();
  
  // 加载分布数据
  await Promise.all([
    loadIndustryDistribution(),
    loadSalaryDistribution()
  ]);
  
  // 加载岗位数据
  loadJobs();
  
  console.log('就业服务页面加载完成');
});
</script>

<style scoped>
/* 页面样式 */
.veteran-employment-page {
  width: 100%;
}

/* 页面标题 */
.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.page-title {
  font-size: 24px;
  font-weight: 600;
  color: #333;
}

.header-actions {
  display: flex;
  gap: 10px;
}

.add-btn {
  display: flex;
  align-items: center;
  gap: 5px;
  padding: 8px 12px;
  background-color: #1976d2;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
  transition: background-color 0.3s;
}

.add-btn:hover {
  background-color: #1565c0;
}

.export-btn, .print-btn {
  display: flex;
  align-items: center;
  gap: 5px;
  padding: 8px 12px;
  background: none;
  border: 1px solid #ddd;
  color: #666;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.export-btn:hover, .print-btn:hover {
  background-color: #f5f5f5;
}

/* 统计信息卡片 */
.stats-overview {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
  margin-bottom: 20px;
}

.stats-card {
  background-color: white;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  align-items: center;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
}

.stats-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  margin-right: 15px;
  color: white;
  font-size: 24px;
}

.stats-content {
  flex: 1;
}

.stats-value {
  font-size: 24px;
  font-weight: 600;
  margin-bottom: 5px;
}

.stats-label {
  font-size: 14px;
  color: #666;
}

.stats-trend, .stats-detail {
  font-size: 14px;
  font-weight: 500;
}

.stats-trend.up {
  color: #2ecc71;
}

.stats-trend.down {
  color: #e74c3c;
}

.stats-detail {
  color: #3498db;
}

/* 就业分布情况 */
.employment-distribution {
  background-color: white;
  border-radius: 8px;
  padding: 20px;
  margin-bottom: 20px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.section-title {
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

.distribution-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 30px;
}

.chart-title {
  font-size: 16px;
  font-weight: 500;
  margin-bottom: 15px;
  color: #333;
  text-align: center;
}

/* 饼图样式 */
.pie-chart {
  position: relative;
  width: 200px;
  height: 200px;
  margin: 0 auto 20px;
}

.pie-segments {
  position: absolute;
  width: 100%;
  height: 100%;
  border-radius: 50%;
  overflow: hidden;
}

.pie-segment {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  transform-origin: 50% 50%;
  background: conic-gradient(var(--segment-color) var(--segment-start), var(--segment-color) var(--segment-end), transparent var(--segment-end));
  cursor: pointer;
  transition: opacity 0.2s;
}

.pie-segment:hover {
  opacity: 0.8;
}

.pie-center {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  width: 120px;
  height: 120px;
  background-color: white;
  border-radius: 50%;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
}

.pie-center-value {
  font-size: 24px;
  font-weight: 600;
  color: #333;
}

.pie-center-label {
  font-size: 14px;
  color: #666;
}

.chart-legend {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.legend-item {
  display: flex;
  align-items: center;
  gap: 10px;
}

.legend-color {
  width: 12px;
  height: 12px;
  border-radius: 2px;
}

.legend-label {
  flex: 1;
  font-size: 14px;
  color: #333;
}

.legend-value, .legend-percentage {
  font-size: 14px;
  color: #666;
}

/* 柱状图样式 */
.salary-bars {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.salary-bar-item {
  display: flex;
  align-items: center;
  gap: 10px;
}

.bar-label {
  width: 80px;
  font-size: 14px;
  color: #333;
}

.bar-container {
  flex: 1;
  height: 20px;
  background-color: #f5f5f5;
  border-radius: 10px;
  overflow: hidden;
}

.bar {
  height: 100%;
  border-radius: 10px;
}

.bar-value, .bar-percentage {
  font-size: 14px;
  color: #666;
  width: 50px;
  text-align: right;
}

.no-data-chart {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 200px;
  color: #999;
  font-size: 14px;
}

/* 过滤器 */
.filter-container {
  background-color: white;
  border-radius: 8px;
  padding: 15px;
  margin-bottom: 20px;
  display: flex;
  flex-wrap: wrap;
  gap: 15px;
  align-items: center;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
}

.search-container {
  display: flex;
  align-items: center;
}

.search-input {
  padding: 8px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  width: 250px;
  font-size: 14px;
}

.search-btn {
  border: none;
  background: none;
  cursor: pointer;
  padding: 8px;
  color: #666;
}

.filter-group {
  display: flex;
  align-items: center;
  gap: 5px;
}

.filter-group label {
  font-size: 14px;
  color: #666;
}

.filter-group select {
  padding: 6px 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.reset-btn {
  padding: 6px 12px;
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
  margin-left: auto;
}

.reset-btn:hover {
  background-color: #e0e0e0;
}

/* 表格容器 */
.table-container {
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
  overflow: hidden;
  margin-bottom: 20px;
}

/* 数据表格 */
.data-table {
  width: 100%;
  border-collapse: collapse;
}

.data-table th {
  background: #f8f9fa;
  padding: 12px 8px;
  text-align: left;
  font-weight: 600;
  color: #333;
  border-bottom: 1px solid #dee2e6;
  font-size: 12px;
}

.data-table td {
  padding: 12px 8px;
  border-bottom: 1px solid #dee2e6;
  font-size: 12px;
}

.data-table tr:hover {
  background-color: #f5f5f5;
}

.text-left {
  text-align: left;
}

.action-cell {
  white-space: nowrap;
}

.btn-link {
  background: none;
  border: none;
  color: #1976d2;
  cursor: pointer;
  padding: 4px 8px;
  margin-right: 8px;
  font-size: 12px;
}

.btn-link:hover {
  text-decoration: underline;
}

.btn-link.danger {
  color: #f44336;
}

.status-normal {
  background-color: #e3f2fd;
  color: #2196f3;
}

.status-warning {
  background-color: #fff8e1;
  color: #ffc107;
}

.no-data {
  text-align: center;
  padding: 50px 0;
  color: #999;
  font-size: 16px;
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
}

/* 分页 */
.pagination {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: white;
  padding: 15px 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

.pagination-controls {
  display: flex;
  align-items: center;
  gap: 10px;
}

.pagination-controls button {
  background: #f5f5f5;
  border: 1px solid #ddd;
  padding: 6px 12px;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.pagination-controls button:hover:not(:disabled) {
  background: #e0e0e0;
}

.pagination-controls button:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

/* 模态框 */
.modal {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 1000;
}

.modal-content {
  background-color: white;
  border-radius: 8px;
  width: 90%;
  max-width: 800px;
  max-height: 90vh;
  overflow-y: auto;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.2);
}

.modal-content.detail-modal {
  max-width: 800px;
}

.modal-content.edit-modal {
  max-width: 900px;
}

.modal-content.apply-modal {
  max-width: 700px;
}

.modal-content.delete-modal, .modal-content.success-modal {
  max-width: 500px;
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 20px;
  border-bottom: 1px solid #eee;
}

.modal-header h3 {
  margin: 0;
  font-size: 18px;
  color: #333;
}

.close-btn {
  background: none;
  border: none;
  font-size: 24px;
  cursor: pointer;
  color: #999;
}

.modal-body {
  padding: 20px;
}

.modal-footer {
  padding: 15px 20px;
  border-top: 1px solid #eee;
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

/* 岗位详情样式 */
.detail-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.detail-title {
  font-size: 22px;
  font-weight: 600;
  color: #333;
}

.detail-salary {
  font-size: 18px;
  font-weight: 500;
  color: #e74c3c;
}

.detail-company {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid #eee;
}

.detail-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  margin-bottom: 20px;
}

.detail-tag {
  display: inline-block;
  padding: 4px 10px;
  border-radius: 4px;
  font-size: 13px;
  background-color: #f5f5f5;
  color: #666;
}

.detail-section {
  margin-bottom: 20px;
}

.detail-section h4 {
  font-size: 16px;
  margin-bottom: 10px;
  padding-bottom: 5px;
  border-bottom: 1px solid #eee;
  color: #333;
}

.detail-description {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
  margin-bottom: 15px;
}

.detail-item {
  display: flex;
  gap: 10px;
  margin-bottom: 10px;
}

.item-number {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 24px;
  height: 24px;
  background-color: #e74c3c;
  color: white;
  border-radius: 50%;
  font-size: 12px;
  font-weight: 600;
}

.item-content {
  flex: 1;
  font-size: 14px;
  color: #333;
  line-height: 1.6;
}

.detail-benefits {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.benefit-tag {
  display: inline-block;
  padding: 4px 10px;
  border-radius: 4px;
  font-size: 13px;
  background-color: #f8f9fa;
  color: #666;
  border: 1px solid #e9ecef;
}

.detail-contact {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.contact-item {
  display: flex;
  gap: 10px;
}

.contact-label {
  font-size: 14px;
  color: #666;
  width: 80px;
}

.contact-value {
  font-size: 14px;
  color: #333;
}

.detail-remarks {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
}

.wide-btn {
  min-width: 120px;
}

/* 表单样式 */
.job-form, .apply-form {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.form-section {
  margin-bottom: 10px;
}

.form-section h4 {
  font-size: 16px;
  margin-bottom: 15px;
  padding-bottom: 5px;
  border-bottom: 1px solid #eee;
}

.form-row {
  display: flex;
  gap: 15px;
  margin-bottom: 15px;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 5px;
  flex: 1;
}

.form-group.full-width {
  grid-column: 1 / -1;
}

.form-group label {
  font-size: 14px;
}

.required {
  color: #e74c3c;
}

.form-group input, .form-group select, .form-group textarea {
  padding: 8px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.form-group textarea {
  resize: vertical;
  min-height: 80px;
}

.dynamic-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.dynamic-item {
  display: flex;
  gap: 10px;
  align-items: center;
}

.dynamic-item input {
  flex: 1;
}

.procedure-number {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 24px;
  height: 24px;
  background-color: #3498db;
  color: white;
  border-radius: 50%;
  font-size: 12px;
  font-weight: 600;
}

.remove-btn {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 24px;
  height: 24px;
  background-color: #f8f9fa;
  border: 1px solid #ddd;
  border-radius: 50%;
  font-size: 16px;
  color: #666;
  cursor: pointer;
}

.add-item-btn {
  display: flex;
  align-items: center;
  gap: 5px;
  padding: 8px;
  background: none;
  border: 1px dashed #ddd;
  border-radius: 4px;
  color: #3498db;
  cursor: pointer;
  font-size: 14px;
  width: fit-content;
}

.contact-inputs {
  display: flex;
  flex: 1;
  gap: 10px;
}

.contact-inputs input {
  flex: 1;
}

.upload-container {
  display: flex;
  align-items: center;
  gap: 10px;
}

.upload-btn {
  display: flex;
  align-items: center;
  gap: 5px;
  padding: 8px 12px;
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.upload-tip {
  font-size: 12px;
  color: #999;
}

.form-actions {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  margin-top: 20px;
}

.submit-btn {
  padding: 8px 16px;
  background-color: #e74c3c;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.cancel-btn {
  padding: 8px 16px;
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.delete-confirm-btn {
  padding: 8px 16px;
  background-color: #e74c3c;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.confirm-btn {
  padding: 8px 16px;
  background-color: #2ecc71;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.delete-message, .success-message {
  font-size: 16px;
  margin: 20px 0;
  line-height: 1.6;
  text-align: center;
}

.delete-name {
  font-weight: 600;
  color: #e74c3c;
}

.success-icon {
  font-size: 48px;
  text-align: center;
  margin-bottom: 20px;
}

.success-detail {
  font-size: 14px;
  color: #666;
  text-align: center;
  margin-bottom: 20px;
}

.apply-job-title {
  font-size: 16px;
  font-weight: 500;
  margin-bottom: 20px;
  padding-bottom: 10px;
  border-bottom: 1px solid #eee;
}

.resume-upload {
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px dashed #ddd;
}

/* 响应式样式 */
@media (max-width: 1200px) {
  .stats-overview {
    grid-template-columns: repeat(2, 1fr);
    gap: 15px;
  }

  .distribution-grid, .matching-grid {
    grid-template-columns: 1fr;
    gap: 30px;
  }
}

@media (max-width: 768px) {
  .page-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 15px;
  }

  .header-actions {
    width: 100%;
    flex-wrap: wrap;
  }

  .stats-overview {
    grid-template-columns: 1fr;
  }

  .filter-container {
    flex-direction: column;
    align-items: flex-start;
  }

  .filter-group {
    width: 100%;
  }

  .form-row {
    flex-direction: column;
  }

  .contact-inputs {
    flex-direction: column;
  }
}

/* 打印样式 */
@media print {
  .header-actions, .filter-container, .action-cell, .pagination {
    display: none;
  }

  .stats-overview, .employment-distribution {
    break-inside: avoid;
  }

  .data-table {
    break-inside: avoid;
    box-shadow: none;
    border: 1px solid #ddd;
  }
}
</style>

