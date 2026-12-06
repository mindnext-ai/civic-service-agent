<template>
<div class="veteran-list-page">
  <!-- 页面标题和操作按钮 -->
  <div class="page-header">
    <h2 class="page-title">退役军人名册</h2>
    <div class="header-actions">
      <button class="add-btn" @click="openAddDialog">
        <i class="add-icon">➕</i> 新增人员
      </button>
      <button class="export-btn" @click="exportVeteranData">
        <i class="export-icon">📊</i> 导出数据
      </button>
      <button class="print-btn" @click="printVeteranList">
        <i class="print-icon">🖨️</i> 打印名册
      </button>
    </div>
  </div>

  <!-- 统计信息卡片 -->
  <div class="stats-overview">
    <div class="stats-card">
      <div class="stats-icon" style="background: #e3f2fd;">
        <span style="font-size: 24px; color: #1976d2;">👤</span>
      </div>
      <div class="stats-content">
        <div class="stats-value">{{ veteranStats.totalCount }}</div>
        <div class="stats-label">退役军人总数</div>
      </div>
      <div class="stats-trend" :class="veteranStats.countTrend > 0 ? 'up' : 'down'">
        {{ veteranStats.countTrend > 0 ? '↑' : '↓' }} {{ Math.abs(veteranStats.countTrend) }}%
      </div>
    </div>
    
    <div class="stats-card">
      <div class="stats-icon" style="background: #f3e5f5;">
        <span style="font-size: 24px; color: #7b1fa2;">🎖️</span>
      </div>
      <div class="stats-content">
        <div class="stats-value">{{ veteranStats.officerCount }}</div>
        <div class="stats-label">退役军官</div>
      </div>
      <div class="stats-detail">占比 {{ veteranStats.officerRate }}%</div>
    </div>
    
    <div class="stats-card">
      <div class="stats-icon" style="background: #e8f5e9;">
        <span style="font-size: 24px; color: #388e3c;">🏅</span>
      </div>
      <div class="stats-content">
        <div class="stats-value">{{ veteranStats.soldierCount }}</div>
        <div class="stats-label">退役士兵</div>
      </div>
      <div class="stats-detail">占比 {{ veteranStats.soldierRate }}%</div>
    </div>
    
    <div class="stats-card">
      <div class="stats-icon" style="background: #fff3e0;">
        <span style="font-size: 24px; color: #f57c00;">🏆</span>
      </div>
      <div class="stats-content">
        <div class="stats-value">{{ veteranStats.meritCount }}</div>
        <div class="stats-label">立功人员</div>
      </div>
      <div class="stats-detail">占比 {{ veteranStats.meritRate }}%</div>
    </div>
  </div>

  <!-- 分类统计图表 -->
  <div class="category-stats">
    <div class="section-header">
      <h3 class="section-title">退役军人分类统计</h3>
    </div>
    <div class="stats-grid">
      <div class="stats-column">
        <h4 class="stats-subtitle">服役类型分布</h4>
        <div class="pie-chart">
          <div class="pie-segments">
            <div v-for="(segment, index) in serviceTypeData" :key="'service-' + index"
                class="pie-segment"
                :style="{
                  '--segment-start': segment.startAngle + 'deg',
                  '--segment-end': segment.endAngle + 'deg',
                  '--segment-color': segment.color
                }"
                @mouseover="activeSegment = segment"
                @mouseleave="activeSegment = null">
            </div>
          </div>
          <div class="pie-center">
            <div v-if="activeSegment">
              <div class="pie-center-value">{{ activeSegment.value }}</div>
              <div class="pie-center-label">{{ activeSegment.name }}</div>
            </div>
            <div v-else>
              <div class="pie-center-value">{{ veteranStats.totalCount }}</div>
              <div class="pie-center-label">总人数</div>
            </div>
          </div>
        </div>
        <div class="pie-legend">
          <div v-for="(segment, index) in serviceTypeData" :key="'legend-' + index" class="legend-item">
            <div class="legend-color" :style="{ backgroundColor: segment.color }"></div>
            <div class="legend-label">{{ segment.name }}</div>
            <div class="legend-value">{{ segment.value }}人</div>
            <div class="legend-percentage">{{ segment.percentage }}%</div>
          </div>
        </div>
      </div>
      
      <div class="stats-column">
        <h4 class="stats-subtitle">年龄分布</h4>
        <div class="bar-chart">
          <div v-for="(bar, index) in ageDistributionData" :key="'age-' + index" class="bar-item">
            <div class="bar-label">{{ bar.range }}</div>
            <div class="bar-container">
              <div class="bar" :style="{ width: bar.percentage + '%', backgroundColor: bar.color }"></div>
            </div>
            <div class="bar-value">{{ bar.count }}人</div>
            <div class="bar-percentage">{{ bar.percentage }}%</div>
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
        placeholder="搜索姓名、身份证号或服役部队" 
        class="search-input"
        @input="currentPage = 1"
        @keyup.enter="loadVeterans"
      />
      <button class="search-btn" @click="loadVeterans">
        <i class="search-icon">🔍</i>
      </button>
    </div>
    <div class="filter-group">
      <label>服役类型:</label>
      <select v-model="filters.serviceType" @change="currentPage = 1; loadVeterans()">
        <option value="all">全部</option>
        <option value="义务兵">义务兵</option>
        <option value="士官">士官</option>
        <option value="军官">军官</option>
        <option value="文职干部">文职干部</option>
      </select>
    </div>
    <div class="filter-group">
      <label>退役年份:</label>
      <select v-model="filters.retirementYear" @change="currentPage = 1; loadVeterans()">
        <option value="all">全部</option>
        <option v-for="year in retirementYears" :key="year" :value="year">{{ year }}年</option>
      </select>
    </div>
    <div class="filter-group">
      <label>安置方式:</label>
      <select v-model="filters.settlementType" @change="currentPage = 1; loadVeterans()">
        <option value="all">全部</option>
        <option value="自主就业">自主就业</option>
        <option value="安排工作">安排工作</option>
        <option value="退休">退休</option>
        <option value="供养">供养</option>
      </select>
    </div>
    <button class="reset-btn" @click="resetFilters">重置筛选</button>
  </div>

  <!-- 退役军人列表 -->
  <div class="table-container">
    <div v-if="loading" class="no-data">
      加载中...
    </div>
    <div v-else-if="displayedVeterans.length === 0" class="no-data">
      没有找到符合条件的退役军人
    </div>
    
    <table v-else class="data-table">
      <thead>
        <tr>
          <th>姓名</th>
          <th>性别</th>
          <th>年龄</th>
          <th>身份证号</th>
          <th>服役类型</th>
          <th>军衔/级别</th>
          <th>入伍时间</th>
          <th>退役时间</th>
          <th>服役年限</th>
          <th>安置方式</th>
          <th>联系电话</th>
          <th>状态</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="(veteran, index) in displayedVeterans" :key="index">
          <td>
            <div>
              <div style="font-weight: 500;">{{ veteran.name }}</div>
              <div v-if="veteran.hasMerit" style="font-size: 11px; color: #f39c12;">立功</div>
            </div>
          </td>
          <td>{{ veteran.gender }}</td>
          <td>{{ veteran.age }}岁</td>
          <td>{{ maskIdCard(veteran.idCard) }}</td>
          <td>{{ veteran.serviceType }}</td>
          <td>{{ veteran.rank }}</td>
          <td>{{ veteran.enlistmentDate }}</td>
          <td>{{ veteran.retirementDate }}</td>
          <td>{{ veteran.serviceYears }}年</td>
          <td>{{ veteran.settlementType }}</td>
          <td>{{ veteran.phone }}</td>
          <td>
            <span :class="getStatusClass(veteran)" style="padding: 3px 8px; border-radius: 12px; font-size: 12px; font-weight: 500;">
              {{ getStatusText(veteran) }}
            </span>
          </td>
          <td class="action-cell">
            <button @click="viewVeteranDetail(veteran)" class="btn-link">查看</button>
            <button @click="editVeteran(veteran)" class="btn-link">编辑</button>
            <button @click="confirmDeleteVeteran(veteran)" class="btn-link danger">删除</button>
          </td>
        </tr>
      </tbody>
    </table>
  </div>

  <!-- 分页控件 -->
  <div class="pagination" v-if="totalPages > 1">
    <button 
      class="pagination-btn" 
      :disabled="currentPage === 1" 
      @click="currentPage--; loadVeterans()"
    >上一页</button>
    <div class="page-numbers">
      <button 
        v-for="page in totalPages" 
        :key="page" 
        class="page-number" 
        :class="{ active: currentPage === page }"
        @click="currentPage = page; loadVeterans()"
      >{{ page }}</button>
    </div>
    <button 
      class="pagination-btn" 
      :disabled="currentPage === totalPages" 
      @click="currentPage++; loadVeterans()"
    >下一页</button>
    <span class="pagination-info">共 {{ total }} 条记录，每页 {{ pageSize }} 条</span>
  </div>

  <!-- 退役军人详情模态框 -->
  <div class="modal" v-if="showDetailModal">
    <div class="modal-content detail-modal">
      <div class="modal-header">
        <h3>退役军人详情</h3>
        <button class="close-btn" @click="showDetailModal = false">×</button>
      </div>
      <div class="modal-body">
        <div class="veteran-detail" v-if="selectedVeteran">
          <div class="detail-header">
            <div class="detail-avatar">
              <img :src="selectedVeteran.avatar || '/default-avatar.png'" alt="退役军人头像">
            </div>
            <div class="detail-basic">
              <div class="detail-name">{{ selectedVeteran.name }}</div>
              <div class="detail-tags">
                <span class="veteran-tag service-type">{{ selectedVeteran.serviceType }}</span>
                <span class="veteran-tag" :class="'rank-' + selectedVeteran.rankLevel">{{ selectedVeteran.rank }}</span>
                <span class="veteran-tag merit" v-if="selectedVeteran.hasMerit">立功</span>
              </div>
              <div class="detail-id">{{ maskIdCard(selectedVeteran.idCard) }}</div>
            </div>
            <div class="detail-status" :class="getStatusClass(selectedVeteran)">
              {{ getStatusText(selectedVeteran) }}
            </div>
          </div>
          
          <div class="detail-section">
            <h4>基本信息</h4>
            <div class="detail-info-grid">
              <div class="detail-info-item">
                <div class="info-label">性别</div>
                <div class="info-value">{{ selectedVeteran.gender }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">出生日期</div>
                <div class="info-value">{{ selectedVeteran.birthDate }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">年龄</div>
                <div class="info-value">{{ selectedVeteran.age }}岁</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">民族</div>
                <div class="info-value">{{ selectedVeteran.ethnicity }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">政治面貌</div>
                <div class="info-value">{{ selectedVeteran.politicalStatus }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">婚姻状况</div>
                <div class="info-value">{{ selectedVeteran.maritalStatus }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">文化程度</div>
                <div class="info-value">{{ selectedVeteran.education }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">健康状况</div>
                <div class="info-value">{{ selectedVeteran.healthStatus }}</div>
              </div>
            </div>
          </div>
          
          <div class="detail-section">
            <h4>服役信息</h4>
            <div class="detail-info-grid">
              <div class="detail-info-item">
                <div class="info-label">入伍时间</div>
                <div class="info-value">{{ selectedVeteran.enlistmentDate }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">退役时间</div>
                <div class="info-value">{{ selectedVeteran.retirementDate }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">服役年限</div>
                <div class="info-value">{{ selectedVeteran.serviceYears }}年</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">服役类型</div>
                <div class="info-value">{{ selectedVeteran.serviceType }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">军种</div>
                <div class="info-value">{{ selectedVeteran.militaryBranch }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">兵种</div>
                <div class="info-value">{{ selectedVeteran.militaryType }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">退役军衔</div>
                <div class="info-value">{{ selectedVeteran.rank }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">安置方式</div>
                <div class="info-value">{{ selectedVeteran.settlementType }}</div>
              </div>
            </div>
            
            <div class="detail-full-width">
              <div class="info-label">服役部队</div>
              <div class="info-value">{{ selectedVeteran.serviceUnit }}</div>
            </div>
            
            <div class="detail-full-width">
              <div class="info-label">立功受奖情况</div>
              <div class="info-value">{{ selectedVeteran.meritDetail || '无' }}</div>
            </div>
          </div>
          
          <div class="detail-section">
            <h4>联系方式</h4>
            <div class="detail-info-grid">
              <div class="detail-info-item">
                <div class="info-label">联系电话</div>
                <div class="info-value">{{ selectedVeteran.phone }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">紧急联系人</div>
                <div class="info-value">{{ selectedVeteran.emergencyContact }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">紧急联系电话</div>
                <div class="info-value">{{ selectedVeteran.emergencyPhone }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">与本人关系</div>
                <div class="info-value">{{ selectedVeteran.emergencyRelation }}</div>
              </div>
            </div>
            
            <div class="detail-full-width">
              <div class="info-label">现居住地址</div>
              <div class="info-value">{{ selectedVeteran.address }}</div>
            </div>
          </div>
          
          <div class="detail-section">
            <h4>就业情况</h4>
            <div class="detail-info-grid">
              <div class="detail-info-item">
                <div class="info-label">就业状态</div>
                <div class="info-value">{{ selectedVeteran.employmentStatus }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">工作单位</div>
                <div class="info-value">{{ selectedVeteran.employer || '无' }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">职位</div>
                <div class="info-value">{{ selectedVeteran.position || '无' }}</div>
              </div>
              <div class="detail-info-item">
                <div class="info-label">月收入</div>
                <div class="info-value">{{ selectedVeteran.income ? selectedVeteran.income + '元' : '无' }}</div>
              </div>
            </div>
          </div>
          
          <div class="detail-section">
            <h4>备注信息</h4>
            <div class="detail-remarks">
              {{ selectedVeteran.remarks || '无备注信息' }}
            </div>
          </div>
        </div>
      </div>
      <div class="modal-footer">
        <button class="edit-btn wide-btn" @click="editVeteran(selectedVeteran)">
          编辑信息
        </button>
        <button class="print-btn" @click="printVeteranDetail(selectedVeteran)">
          打印信息
        </button>
        <button class="cancel-btn" @click="showDetailModal = false">关闭</button>
      </div>
    </div>
  </div>

  <!-- 新增/编辑退役军人模态框 -->
  <div class="modal" v-if="showAddVeteranModal || showEditModal">
    <div class="modal-content edit-modal">
      <div class="modal-header">
        <h3>{{ showEditModal ? '编辑退役军人信息' : '新增退役军人' }}</h3>
        <button class="close-btn" @click="closeEditModal">×</button>
      </div>
      <div class="modal-body">
        <form class="veteran-form" @submit.prevent="saveVeteran">
          <div class="form-section">
            <h4>基本信息</h4>
            <div class="form-row">
              <div class="form-group">
                <label for="name">姓名 <span class="required">*</span></label>
                <input type="text" id="name" v-model="veteranForm.name" required>
              </div>
              
              <div class="form-group">
                <label for="idCard">身份证号 <span class="required">*</span></label>
                <input type="text" id="idCard" v-model="veteranForm.idCard" required>
              </div>
            </div>
            
            <div class="form-row">
              <div class="form-group">
                <label for="gender">性别 <span class="required">*</span></label>
                <select id="gender" v-model="veteranForm.gender" required>
                  <option value="男">男</option>
                  <option value="女">女</option>
                </select>
              </div>
              
              <div class="form-group">
                <label for="birthDate">出生日期 <span class="required">*</span></label>
                <input type="date" id="birthDate" v-model="veteranForm.birthDate" required>
              </div>
              
              <div class="form-group">
                <label for="ethnicity">民族</label>
                <select id="ethnicity" v-model="veteranForm.ethnicity">
                  <option value="汉族">汉族</option>
                  <option value="蒙古族">蒙古族</option>
                  <option value="回族">回族</option>
                  <option value="藏族">藏族</option>
                  <option value="维吾尔族">维吾尔族</option>
                  <option value="苗族">苗族</option>
                  <option value="彝族">彝族</option>
                  <option value="壮族">壮族</option>
                  <option value="其他">其他</option>
                </select>
              </div>
            </div>
            
            <div class="form-row">
              <div class="form-group">
                <label for="politicalStatus">政治面貌</label>
                <select id="politicalStatus" v-model="veteranForm.politicalStatus">
                  <option value="中共党员">中共党员</option>
                  <option value="中共预备党员">中共预备党员</option>
                  <option value="共青团员">共青团员</option>
                  <option value="民主党派">民主党派</option>
                  <option value="群众">群众</option>
                </select>
              </div>
              
              <div class="form-group">
                <label for="maritalStatus">婚姻状况</label>
                <select id="maritalStatus" v-model="veteranForm.maritalStatus">
                  <option value="未婚">未婚</option>
                  <option value="已婚">已婚</option>
                  <option value="离异">离异</option>
                  <option value="丧偶">丧偶</option>
                </select>
              </div>
              
              <div class="form-group">
                <label for="education">文化程度</label>
                <select id="education" v-model="veteranForm.education">
                  <option value="小学">小学</option>
                  <option value="初中">初中</option>
                  <option value="高中">高中</option>
                  <option value="中专">中专</option>
                  <option value="大专">大专</option>
                  <option value="本科">本科</option>
                  <option value="研究生">研究生</option>
                  <option value="博士">博士</option>
                </select>
              </div>
            </div>
          </div>
          
          <div class="form-section">
            <h4>服役信息</h4>
            <div class="form-row">
              <div class="form-group">
                <label for="enlistmentDate">入伍时间 <span class="required">*</span></label>
                <input type="date" id="enlistmentDate" v-model="veteranForm.enlistmentDate" required>
              </div>
              
              <div class="form-group">
                <label for="retirementDate">退役时间 <span class="required">*</span></label>
                <input type="date" id="retirementDate" v-model="veteranForm.retirementDate" required>
              </div>
            </div>
            
            <div class="form-row">
              <div class="form-group">
                <label for="serviceType">服役类型 <span class="required">*</span></label>
                <select id="serviceType" v-model="veteranForm.serviceType" required>
                  <option value="义务兵">义务兵</option>
                  <option value="士官">士官</option>
                  <option value="军官">军官</option>
                  <option value="文职干部">文职干部</option>
                </select>
              </div>
              
              <div class="form-group">
                <label for="militaryBranch">军种</label>
                <select id="militaryBranch" v-model="veteranForm.militaryBranch">
                  <option value="陆军">陆军</option>
                  <option value="海军">海军</option>
                  <option value="空军">空军</option>
                  <option value="火箭军">火箭军</option>
                  <option value="战略支援部队">战略支援部队</option>
                  <option value="联勤保障部队">联勤保障部队</option>
                  <option value="武警部队">武警部队</option>
                </select>
              </div>
              
              <div class="form-group">
                <label for="rank">退役军衔</label>
                <select id="rank" v-model="veteranForm.rank" @change="updateRankLevel">
                  <option value="列兵">列兵</option>
                  <option value="上等兵">上等兵</option>
                  <option value="下士">下士</option>
                  <option value="中士">中士</option>
                  <option value="上士">上士</option>
                  <option value="少尉">少尉</option>
                  <option value="中尉">中尉</option>
                  <option value="上尉">上尉</option>
                  <option value="少校">少校</option>
                  <option value="中校">中校</option>
                  <option value="上校">上校</option>
                  <option value="大校">大校</option>
                </select>
              </div>
            </div>
            
            <div class="form-row">
              <div class="form-group">
                <label for="serviceUnit">服役部队 <span class="required">*</span></label>
                <input type="text" id="serviceUnit" v-model="veteranForm.serviceUnit" required>
              </div>
            </div>
            
            <div class="form-row">
              <div class="form-group">
                <label for="settlementType">安置方式</label>
                <select id="settlementType" v-model="veteranForm.settlementType">
                  <option value="自主就业">自主就业</option>
                  <option value="安排工作">安排工作</option>
                  <option value="退休">退休</option>
                  <option value="供养">供养</option>
                </select>
              </div>
              
              <div class="form-group">
                <label for="hasMerit">是否立功</label>
                <select id="hasMerit" v-model="veteranForm.hasMerit">
                  <option :value="true">是</option>
                  <option :value="false">否</option>
                </select>
              </div>
            </div>
            
            <div class="form-row" v-if="veteranForm.hasMerit">
              <div class="form-group full-width">
                <label for="meritDetail">立功受奖情况</label>
                <textarea id="meritDetail" v-model="veteranForm.meritDetail" rows="2"></textarea>
              </div>
            </div>
          </div>
          
          <div class="form-section">
            <h4>联系方式</h4>
            <div class="form-row">
              <div class="form-group">
                <label for="phone">联系电话 <span class="required">*</span></label>
                <input type="text" id="phone" v-model="veteranForm.phone" required>
              </div>
              
              <div class="form-group">
                <label for="address">现居住地址 <span class="required">*</span></label>
                <input type="text" id="address" v-model="veteranForm.address" required>
              </div>
            </div>
            
            <div class="form-row">
              <div class="form-group">
                <label for="emergencyContact">紧急联系人</label>
                <input type="text" id="emergencyContact" v-model="veteranForm.emergencyContact">
              </div>
              
              <div class="form-group">
                <label for="emergencyPhone">紧急联系电话</label>
                <input type="text" id="emergencyPhone" v-model="veteranForm.emergencyPhone">
              </div>
              
              <div class="form-group">
                <label for="emergencyRelation">与本人关系</label>
                <input type="text" id="emergencyRelation" v-model="veteranForm.emergencyRelation">
              </div>
            </div>
          </div>
          
          <div class="form-section">
            <h4>就业情况</h4>
            <div class="form-row">
              <div class="form-group">
                <label for="employmentStatus">就业状态</label>
                <select id="employmentStatus" v-model="veteranForm.employmentStatus">
                  <option value="已就业">已就业</option>
                  <option value="待业">待业</option>
                  <option value="退休">退休</option>
                  <option value="创业">创业</option>
                </select>
              </div>
              
              <div class="form-group">
                <label for="employer">工作单位</label>
                <input type="text" id="employer" v-model="veteranForm.employer">
              </div>
            </div>
            
            <div class="form-row">
              <div class="form-group">
                <label for="position">职位</label>
                <input type="text" id="position" v-model="veteranForm.position">
              </div>
              
              <div class="form-group">
                <label for="income">月收入（元）</label>
                <input type="number" id="income" v-model="veteranForm.income">
              </div>
            </div>
          </div>
          
          <div class="form-section">
            <h4>备注信息</h4>
            <div class="form-group full-width">
              <label for="remarks">备注</label>
              <textarea id="remarks" v-model="veteranForm.remarks" rows="3"></textarea>
            </div>
          </div>
          
          <div class="form-actions">
            <button type="submit" class="submit-btn">{{ showEditModal ? '保存修改' : '添加退役军人' }}</button>
            <button type="button" class="cancel-btn" @click="closeEditModal">取消</button>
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
          确定要删除 <span class="delete-name">{{ selectedVeteran ? selectedVeteran.name : '' }}</span> 的信息吗？此操作不可撤销。
        </p>
      </div>
      <div class="modal-footer">
        <button class="delete-confirm-btn" @click="deleteVeteran">确定删除</button>
        <button class="cancel-btn" @click="showDeleteModal = false">取消</button>
      </div>
    </div>
  </div>
</div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import veteranAPI from '@/api/village-management/veteran.js';
import { useUserStore } from '@/store/user';

const userStore = useUserStore();

// 退役军人统计数据
const veteranStats = ref({
  totalCount: 0,
  countTrend: 0,
  officerCount: 0,
  officerRate: 0,
  soldierCount: 0,
  soldierRate: 0,
  meritCount: 0,
  meritRate: 0
});

// 服役类型数据
const serviceTypeData = ref([]);

// 服役类型颜色映射
const serviceTypeColors = {
  '义务兵': '#3498db',
  '士官': '#e74c3c',
  '军官': '#2ecc71',
  '文职干部': '#f39c12'
};

// 年龄分布数据
const ageDistributionData = ref([]);

// 年龄分布颜色映射
const ageDistributionColors = {
  '18-30岁': '#3498db',
  '31-40岁': '#2ecc71',
  '41-50岁': '#f39c12',
  '51-60岁': '#e74c3c',
  '60岁以上': '#9b59b6'
};

// 饼图交互状态
const activeSegment = ref(null);

// 表格数据
const loading = ref(false);
const tableData = ref([]);
const total = ref(0);
const currentPage = ref(1);
const pageSize = ref(10);

// 搜索和筛选
const searchKeyword = ref('');
const filters = ref({
  serviceType: 'all',
  retirementYear: 'all',
  settlementType: 'all'
});

// 获取退役年份列表
const retirementYears = computed(() => {
  const years = new Set();
  tableData.value.forEach(veteran => {
    if (veteran.retirementDate) {
      const year = veteran.retirementDate.split('-')[0];
      years.add(year);
    }
  });
  return Array.from(years).sort((a, b) => b - a); // 降序排列
});

// 加载退役军人数据
const loadVeterans = async () => {
  try {
    loading.value = true;
    console.log('加载退役军人数据', filters.value);
    
    const params = {
      page: currentPage.value,
      pageSize: pageSize.value,
      name: searchKeyword.value || undefined,
      serviceType: filters.value.serviceType !== 'all' ? filters.value.serviceType : undefined,
      retirementYear: filters.value.retirementYear !== 'all' ? filters.value.retirementYear : undefined,
      settlementType: filters.value.settlementType !== 'all' ? filters.value.settlementType : undefined,
      villageId: userStore.user?.villageId // 添加 villageId 参数
    };
    
    console.log('API请求参数:', params);
    const response = await veteranAPI.getVeteranList(params);
    console.log('API响应:', response);
    
    if (response && response.data) {
      tableData.value = response.data.list || [];
      total.value = response.data.total || 0;
      console.log('加载成功，共', total.value, '条记录');
    } else {
      console.warn('API响应数据格式异常:', response);
      tableData.value = [];
      total.value = 0;
    }
  } catch (error) {
    console.error('加载退役军人数据失败:', error);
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
    serviceType: 'all',
    retirementYear: 'all',
    settlementType: 'all'
  };
  currentPage.value = 1;
  loadVeterans();
};

// 分页显示的退役军人
const displayedVeterans = computed(() => {
  // 后端已经做了分页，直接返回tableData
  return tableData.value;
});

// 总页数
const totalPages = computed(() => {
  return Math.ceil(total.value / pageSize.value);
});

// 模态框状态
const showDetailModal = ref(false);
const showAddVeteranModal = ref(false);
const showEditModal = ref(false);
const showDeleteModal = ref(false);
const selectedVeteran = ref(null);
const veteranForm = ref({
  name: '',
  gender: '男',
  birthDate: '',
  idCard: '',
  ethnicity: '汉族',
  politicalStatus: '中共党员',
  maritalStatus: '未婚',
  education: '高中',
  healthStatus: '良好',
  enlistmentDate: '',
  retirementDate: '',
  serviceType: '义务兵',
  militaryBranch: '陆军',
  militaryType: '步兵',
  rank: '列兵',
  rankLevel: 1,
  serviceUnit: '',
  settlementType: '自主就业',
  hasMerit: false,
  meritDetail: '',
  phone: '',
  address: '',
  emergencyContact: '',
  emergencyPhone: '',
  emergencyRelation: '',
  employmentStatus: '已就业',
  employer: '',
  position: '',
  income: 0,
  remarks: '',
  status: 'normal'
});

// 获取退役军人状态文本
const getStatusText = (veteran) => {
  if (veteran.status === 'normal') {
    return '正常';
  } else if (veteran.status === 'attention') {
    return '关注';
  } else if (veteran.status === 'difficulty') {
    return '困难';
  }
  return '未知状态';
};

// 获取退役军人状态样式类
const getStatusClass = (veteran) => {
  if (veteran.status === 'normal') {
    return 'status-normal';
  } else if (veteran.status === 'attention') {
    return 'status-attention';
  } else if (veteran.status === 'difficulty') {
    return 'status-difficulty';
  }
  return '';
};

// 身份证号脱敏
const maskIdCard = (idCard) => {
  if (!idCard) return '';
  return idCard.replace(/^(.{6})(.*)(.{4})$/, '$1********$3');
};

// 查看退役军人详情
const viewVeteranDetail = async (veteran) => {
  try {
    const response = await veteranAPI.getVeteranById(veteran.id);
    if (response && response.data) {
      selectedVeteran.value = response.data;
      showDetailModal.value = true;
    } else {
      alert('获取详情失败');
    }
  } catch (error) {
    console.error('获取退役军人详情失败:', error);
    alert('获取详情失败');
  }
};

// 编辑退役军人
const editVeteran = async (veteran) => {
  try {
    const response = await veteranAPI.getVeteranById(veteran.id);
    if (response && response.data) {
      selectedVeteran.value = response.data;
      veteranForm.value = { ...response.data };
      showDetailModal.value = false;
      showEditModal.value = true;
    } else {
      alert('获取详情失败');
    }
  } catch (error) {
    console.error('获取退役军人详情失败:', error);
    alert('获取详情失败');
  }
};

// 确认删除退役军人
const confirmDeleteVeteran = (veteran) => {
  selectedVeteran.value = veteran;
  showDeleteModal.value = true;
};

// 删除退役军人
const deleteVeteran = async () => {
  if (!selectedVeteran.value) return;
  
  try {
    const response = await veteranAPI.deleteVeteran(selectedVeteran.value.id);
    if (response && response.code === 200) {
      alert('删除成功');
      showDeleteModal.value = false;
      loadVeterans();
      loadStatistics();
      loadServiceTypeDistribution();
      loadAgeDistribution();
    } else {
      alert('删除失败: ' + (response.message || '未知错误'));
    }
  } catch (error) {
    console.error('删除退役军人失败:', error);
    alert('删除失败');
  }
};

// 打开新增对话框
const openAddDialog = () => {
  // 重置表单为初始值
  veteranForm.value = {
    name: '',
    gender: '男',
    birthDate: '',
    idCard: '',
    ethnicity: '汉族',
    politicalStatus: '中共党员',
    maritalStatus: '未婚',
    education: '高中',
    healthStatus: '良好',
    enlistmentDate: '',
    retirementDate: '',
    serviceType: '义务兵',
    militaryBranch: '陆军',
    militaryType: '步兵',
    rank: '列兵',
    rankLevel: 1,
    serviceUnit: '',
    settlementType: '自主就业',
    hasMerit: false,
    meritDetail: '',
    phone: '',
    address: '',
    emergencyContact: '',
    emergencyPhone: '',
    emergencyRelation: '',
    employmentStatus: '已就业',
    employer: '',
    position: '',
    income: 0,
    remarks: '',
    status: 'normal'
  };
  showEditModal.value = false;
  showAddVeteranModal.value = true;
};

// 关闭编辑模态框
const closeEditModal = () => {
  showAddVeteranModal.value = false;
  showEditModal.value = false;
};

// 更新军衔等级
const updateRankLevel = () => {
  const rank = veteranForm.value.rank;
  if (['列兵', '上等兵', '下士', '中士', '上士'].includes(rank)) {
    veteranForm.value.rankLevel = 1;
  } else if (['少尉', '中尉', '上尉'].includes(rank)) {
    veteranForm.value.rankLevel = 2;
  } else {
    veteranForm.value.rankLevel = 3;
  }
};

// 保存退役军人信息
const saveVeteran = async () => {
  try {
    // 计算年龄
    if (veteranForm.value.birthDate) {
      const birthYear = new Date(veteranForm.value.birthDate).getFullYear();
      const currentYear = new Date().getFullYear();
      veteranForm.value.age = currentYear - birthYear;
    }
    
    // 计算服役年限
    if (veteranForm.value.enlistmentDate && veteranForm.value.retirementDate) {
      const enlistmentYear = new Date(veteranForm.value.enlistmentDate).getFullYear();
      const retirementYear = new Date(veteranForm.value.retirementDate).getFullYear();
      veteranForm.value.serviceYears = retirementYear - enlistmentYear;
    }
    
    let response;
    if (showEditModal.value) {
      // 编辑现有退役军人
      response = await veteranAPI.updateVeteran(veteranForm.value.id, veteranForm.value);
    } else {
      // 添加新退役军人，自动设置 villageId
      veteranForm.value.villageId = userStore.user?.villageId;
      response = await veteranAPI.createVeteran(veteranForm.value);
    }
    
    if (response && response.code === 200) {
      alert(showEditModal.value ? '更新成功' : '创建成功');
      closeEditModal();
      loadVeterans();
      loadStatistics();
      loadServiceTypeDistribution();
      loadAgeDistribution();
    } else {
      alert((showEditModal.value ? '更新' : '创建') + '失败: ' + (response.message || '未知错误'));
    }
  } catch (error) {
    console.error('保存退役军人数据失败:', error);
    alert('保存失败');
  }
};

// 加载统计信息
const loadStatistics = async () => {
  try {
    const response = await veteranAPI.getVeteranStatistics({
      villageId: userStore.user?.villageId
    });
    console.log('统计信息响应:', response);
    
    if (response && response.data) {
      veteranStats.value = {
        totalCount: response.data.totalCount ?? 0,
        countTrend: 0, // 趋势需要计算，暂时设为0
        officerCount: response.data.officerCount ?? 0,
        officerRate: response.data.officerRate ?? 0,
        soldierCount: response.data.soldierCount ?? 0,
        soldierRate: response.data.soldierRate ?? 0,
        meritCount: response.data.meritCount ?? 0,
        meritRate: response.data.meritRate ?? 0
      };
    } else {
      // 如果响应数据为空，重置为0
      veteranStats.value = {
        totalCount: 0,
        countTrend: 0,
        officerCount: 0,
        officerRate: 0,
        soldierCount: 0,
        soldierRate: 0,
        meritCount: 0,
        meritRate: 0
      };
    }
  } catch (error) {
    console.error('加载统计信息失败:', error);
    // 发生错误时重置为0
    veteranStats.value = {
      totalCount: 0,
      countTrend: 0,
      officerCount: 0,
      officerRate: 0,
      soldierCount: 0,
      soldierRate: 0,
      meritCount: 0,
      meritRate: 0
    };
  }
};

// 加载服役类型分布数据
const loadServiceTypeDistribution = async () => {
  try {
    const response = await veteranAPI.getServiceTypeDistribution({
      villageId: userStore.user?.villageId
    });
    console.log('服役类型分布响应:', response);
    
    if (response && response.data) {
      const total = veteranStats.value.totalCount || 1;
      let startAngle = 0;
      serviceTypeData.value = response.data.map(item => {
        const percentage = item.percentage !== undefined ? item.percentage : ((item.value || 0) / total * 100);
        const angle = (percentage / 100 * 360);
        const segment = {
          name: item.label,
          value: item.value,
          percentage: percentage,
          color: serviceTypeColors[item.label] || '#999999',
          startAngle: startAngle,
          endAngle: startAngle + angle
        };
        startAngle += angle;
        return segment;
      });
    }
  } catch (error) {
    console.error('加载服役类型分布失败:', error);
    serviceTypeData.value = [];
  }
};

// 加载年龄分布数据
const loadAgeDistribution = async () => {
  try {
    const response = await veteranAPI.getAgeDistribution({
      villageId: userStore.user?.villageId
    });
    console.log('年龄分布响应:', response);
    
    if (response && response.data) {
      ageDistributionData.value = response.data.map(item => ({
        range: item.label,
        count: item.value,
        percentage: item.percentage || 0,
        color: ageDistributionColors[item.label] || '#999999'
      }));
    }
  } catch (error) {
    console.error('加载年龄分布失败:', error);
    ageDistributionData.value = [];
  }
};

// 导出退役军人数据（导出当前筛选结果）
const exportVeteranData = async () => {
  try {
    // 先获取所有符合筛选条件的数据（不分页）
    const params = {
      page: 1,
      pageSize: 10000, // 设置一个很大的值来获取所有数据
      name: searchKeyword.value || undefined,
      serviceType: filters.value.serviceType !== 'all' ? filters.value.serviceType : undefined,
      retirementYear: filters.value.retirementYear !== 'all' ? filters.value.retirementYear : undefined,
      settlementType: filters.value.settlementType !== 'all' ? filters.value.settlementType : undefined
    };
    
    const response = await veteranAPI.getVeteranList(params);
    const exportData = response && response.data ? response.data.list : [];
    
    if (exportData.length === 0) {
      alert('没有可导出的数据');
      return;
    }
    
    // 定义表头
    const headers = [
      '序号', '姓名', '性别', '出生日期', '年龄', '身份证号', '民族', '政治面貌', 
      '婚姻状况', '文化程度', '健康状况', '入伍时间', '退役时间', '服役年限',
      '服役类型', '军种', '兵种', '退役军衔', '军衔等级', '服役部队', '安置方式',
      '是否立功', '立功受奖情况', '联系电话', '现居住地址', '紧急联系人', 
      '紧急联系电话', '与本人关系', '就业状态', '工作单位', '职位', '月收入', '状态', '备注'
    ];
    
    // 转换数据为CSV格式
    const csvRows = [
      headers.join(','),
      ...exportData.map((veteran, index) => [
        index + 1,
        veteran.name || '',
        veteran.gender || '',
        veteran.birthDate || '',
        veteran.age || '',
        veteran.idCard || '',
        veteran.ethnicity || '',
        veteran.politicalStatus || '',
        veteran.maritalStatus || '',
        veteran.education || '',
        veteran.healthStatus || '',
        veteran.enlistmentDate || '',
        veteran.retirementDate || '',
        veteran.serviceYears || '',
        veteran.serviceType || '',
        veteran.militaryBranch || '',
        veteran.militaryType || '',
        veteran.rank || '',
        veteran.rankLevel || '',
        veteran.serviceUnit || '',
        veteran.settlementType || '',
        veteran.hasMerit ? '是' : '否',
        veteran.meritDetail || '',
        veteran.phone || '',
        veteran.address || '',
        veteran.emergencyContact || '',
        veteran.emergencyPhone || '',
        veteran.emergencyRelation || '',
        veteran.employmentStatus || '',
        veteran.employer || '',
        veteran.position || '',
        veteran.income || 0,
        getStatusText(veteran),
        (veteran.remarks || '').replace(/,/g, '，').replace(/\n/g, ' ') // 替换逗号和换行符
      ].map(field => {
        // 处理包含逗号、引号或换行符的字段
        const fieldStr = String(field);
        if (fieldStr.includes(',') || fieldStr.includes('"') || fieldStr.includes('\n')) {
          return `"${fieldStr.replace(/"/g, '""')}"`;
        }
        return fieldStr;
      }).join(','))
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
    link.download = `退役军人名册_${dateStr}.csv`;
    
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
    window.URL.revokeObjectURL(url);
    
    alert(`成功导出 ${exportData.length} 条记录`);
  } catch (error) {
    console.error('导出退役军人数据失败:', error);
    alert('导出失败: ' + (error.message || '未知错误'));
  }
};

// 打印退役军人名册
const printVeteranList = async () => {
  try {
    // 获取当前显示的数据
    const printData = displayedVeterans.value;
    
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
          <title>退役军人名册</title>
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
            .header .info {
              font-size: 14px;
              color: #666;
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
            @media print {
              .no-print {
                display: none;
              }
            }
          </style>
        </head>
        <body>
          <div class="header">
            <h1>退役军人名册</h1>
            <div class="info">
              打印时间：${new Date().toLocaleString('zh-CN')} | 
              共 ${printData.length} 条记录
            </div>
          </div>
          <table>
            <thead>
              <tr>
                <th style="width: 40px;">序号</th>
                <th style="width: 60px;">姓名</th>
                <th style="width: 40px;">性别</th>
                <th style="width: 80px;">出生日期</th>
                <th style="width: 40px;">年龄</th>
                <th style="width: 120px;">身份证号</th>
                <th style="width: 60px;">服役类型</th>
                <th style="width: 60px;">军种</th>
                <th style="width: 60px;">退役军衔</th>
                <th style="width: 150px;">服役部队</th>
                <th style="width: 80px;">退役时间</th>
                <th style="width: 80px;">安置方式</th>
                <th style="width: 80px;">联系电话</th>
                <th style="width: 150px;">现居住地址</th>
                <th style="width: 80px;">就业状态</th>
                <th style="width: 60px;">状态</th>
              </tr>
            </thead>
            <tbody>
              ${printData.map((veteran, index) => `
                <tr>
                  <td>${index + 1}</td>
                  <td>${veteran.name || ''}</td>
                  <td>${veteran.gender || ''}</td>
                  <td>${veteran.birthDate || ''}</td>
                  <td>${veteran.age || ''}</td>
                  <td>${maskIdCard(veteran.idCard || '')}</td>
                  <td>${veteran.serviceType || ''}</td>
                  <td>${veteran.militaryBranch || ''}</td>
                  <td>${veteran.rank || ''}</td>
                  <td>${veteran.serviceUnit || ''}</td>
                  <td>${veteran.retirementDate || ''}</td>
                  <td>${veteran.settlementType || ''}</td>
                  <td>${veteran.phone || ''}</td>
                  <td>${veteran.address || ''}</td>
                  <td>${veteran.employmentStatus || ''}</td>
                  <td>${getStatusText(veteran)}</td>
                </tr>
              `).join('')}
            </tbody>
          </table>
          <div class="footer">
            第 1 页，共 1 页
          </div>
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
    
    // 等待内容加载完成后打印
    printWindow.onload = () => {
      setTimeout(() => {
        printWindow.print();
      }, 250);
    };
  } catch (error) {
    console.error('打印退役军人名册失败:', error);
    alert('打印失败: ' + (error.message || '未知错误'));
  }
};

// 打印退役军人详情
const printVeteranDetail = (veteran) => {
  if (!veteran) {
    alert('没有可打印的详情数据');
    return;
  }
  
  try {
    // 创建打印内容HTML
    const printContent = `
      <!DOCTYPE html>
      <html>
        <head>
          <meta charset="UTF-8">
          <title>退役军人详细信息</title>
          <style>
            @page {
              size: A4;
              margin: 20mm;
            }
            body {
              font-family: 'Microsoft YaHei', Arial, sans-serif;
              font-size: 14px;
              margin: 0;
              padding: 0;
            }
            .header {
              text-align: center;
              margin-bottom: 30px;
              border-bottom: 2px solid #333;
              padding-bottom: 15px;
            }
            .header h1 {
              margin: 0 0 10px 0;
              font-size: 24px;
              font-weight: bold;
            }
            .info-section {
              margin-bottom: 25px;
            }
            .info-section h2 {
              font-size: 18px;
              margin-bottom: 15px;
              padding-bottom: 8px;
              border-bottom: 1px solid #ccc;
            }
            .info-grid {
              display: grid;
              grid-template-columns: repeat(2, 1fr);
              gap: 15px;
            }
            .info-item {
              margin-bottom: 10px;
            }
            .info-label {
              font-weight: bold;
              color: #333;
              margin-right: 8px;
            }
            .info-value {
              color: #666;
            }
            .full-width {
              grid-column: 1 / -1;
            }
            .footer {
              margin-top: 30px;
              text-align: right;
              font-size: 12px;
              color: #666;
              border-top: 1px solid #ccc;
              padding-top: 10px;
            }
          </style>
        </head>
        <body>
          <div class="header">
            <h1>退役军人详细信息</h1>
            <div>打印时间：${new Date().toLocaleString('zh-CN')}</div>
          </div>
          
          <div class="info-section">
            <h2>基本信息</h2>
            <div class="info-grid">
              <div class="info-item">
                <span class="info-label">姓名：</span>
                <span class="info-value">${veteran.name || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">性别：</span>
                <span class="info-value">${veteran.gender || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">出生日期：</span>
                <span class="info-value">${veteran.birthDate || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">年龄：</span>
                <span class="info-value">${veteran.age || ''}岁</span>
              </div>
              <div class="info-item full-width">
                <span class="info-label">身份证号：</span>
                <span class="info-value">${maskIdCard(veteran.idCard || '')}</span>
              </div>
              <div class="info-item">
                <span class="info-label">民族：</span>
                <span class="info-value">${veteran.ethnicity || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">政治面貌：</span>
                <span class="info-value">${veteran.politicalStatus || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">婚姻状况：</span>
                <span class="info-value">${veteran.maritalStatus || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">文化程度：</span>
                <span class="info-value">${veteran.education || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">健康状况：</span>
                <span class="info-value">${veteran.healthStatus || ''}</span>
              </div>
            </div>
          </div>
          
          <div class="info-section">
            <h2>服役信息</h2>
            <div class="info-grid">
              <div class="info-item">
                <span class="info-label">入伍时间：</span>
                <span class="info-value">${veteran.enlistmentDate || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">退役时间：</span>
                <span class="info-value">${veteran.retirementDate || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">服役年限：</span>
                <span class="info-value">${veteran.serviceYears || ''}年</span>
              </div>
              <div class="info-item">
                <span class="info-label">服役类型：</span>
                <span class="info-value">${veteran.serviceType || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">军种：</span>
                <span class="info-value">${veteran.militaryBranch || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">兵种：</span>
                <span class="info-value">${veteran.militaryType || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">退役军衔：</span>
                <span class="info-value">${veteran.rank || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">军衔等级：</span>
                <span class="info-value">${veteran.rankLevel || ''}</span>
              </div>
              <div class="info-item full-width">
                <span class="info-label">服役部队：</span>
                <span class="info-value">${veteran.serviceUnit || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">安置方式：</span>
                <span class="info-value">${veteran.settlementType || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">是否立功：</span>
                <span class="info-value">${veteran.hasMerit ? '是' : '否'}</span>
              </div>
              ${veteran.hasMerit ? `
              <div class="info-item full-width">
                <span class="info-label">立功受奖情况：</span>
                <span class="info-value">${veteran.meritDetail || ''}</span>
              </div>
              ` : ''}
            </div>
          </div>
          
          <div class="info-section">
            <h2>联系方式</h2>
            <div class="info-grid">
              <div class="info-item">
                <span class="info-label">联系电话：</span>
                <span class="info-value">${veteran.phone || ''}</span>
              </div>
              <div class="info-item full-width">
                <span class="info-label">现居住地址：</span>
                <span class="info-value">${veteran.address || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">紧急联系人：</span>
                <span class="info-value">${veteran.emergencyContact || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">紧急联系电话：</span>
                <span class="info-value">${veteran.emergencyPhone || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">与本人关系：</span>
                <span class="info-value">${veteran.emergencyRelation || ''}</span>
              </div>
            </div>
          </div>
          
          <div class="info-section">
            <h2>就业信息</h2>
            <div class="info-grid">
              <div class="info-item">
                <span class="info-label">就业状态：</span>
                <span class="info-value">${veteran.employmentStatus || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">工作单位：</span>
                <span class="info-value">${veteran.employer || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">职位：</span>
                <span class="info-value">${veteran.position || ''}</span>
              </div>
              <div class="info-item">
                <span class="info-label">月收入：</span>
                <span class="info-value">${veteran.income || 0}元</span>
              </div>
              <div class="info-item">
                <span class="info-label">状态：</span>
                <span class="info-value">${getStatusText(veteran)}</span>
              </div>
            </div>
          </div>
          
          ${veteran.remarks ? `
          <div class="info-section">
            <h2>备注信息</h2>
            <div class="info-item">
              <span class="info-value">${veteran.remarks}</span>
            </div>
          </div>
          ` : ''}
          
          <div class="footer">
            ${new Date().toLocaleString('zh-CN')}
          </div>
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
    
    // 等待内容加载完成后打印
    printWindow.onload = () => {
      setTimeout(() => {
        printWindow.print();
      }, 250);
    };
  } catch (error) {
    console.error('打印退役军人详情失败:', error);
    alert('打印失败: ' + (error.message || '未知错误'));
  }
};

onMounted(async () => {
  // 先加载统计信息
  await loadStatistics();
  
  // 加载分布数据
  await Promise.all([
    loadServiceTypeDistribution(),
    loadAgeDistribution()
  ]);
  
  // 加载退役军人数据
  loadVeterans();
  
  console.log('退役军人名册页面加载完成');
});
</script>

<style scoped>
/* 页面样式 */
.veteran-list-page {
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

/* 分类统计图表 */
.category-stats {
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

.stats-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 30px;
}

.stats-column {
  display: flex;
  flex-direction: column;
}

.stats-subtitle {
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

.pie-legend {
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
.bar-chart {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.bar-item {
  display: flex;
  align-items: center;
  gap: 10px;
}

.bar-label {
  width: 70px;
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

/* 退役军人列表 */
.veteran-list {
  margin-bottom: 20px;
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

.status-attention {
  background-color: #fff8e1;
  color: #ffc107;
}

.status-difficulty {
  background-color: #ffebee;
  color: #f44336;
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

.pagination-info {
  font-size: 14px;
  color: #666;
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

.modal-content.delete-modal {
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

/* 详情样式 */
.detail-header {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
  position: relative;
}

.detail-avatar {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  overflow: hidden;
  margin-right: 20px;
}

.detail-avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.detail-basic {
  flex: 1;
}

.detail-name {
  font-size: 20px;
  font-weight: 600;
  margin-bottom: 5px;
}

.detail-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 5px;
  margin-bottom: 5px;
}

.detail-id {
  font-size: 14px;
  color: #666;
}

.detail-status {
  position: absolute;
  top: 0;
  right: 0;
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 14px;
  font-weight: 500;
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

.detail-info-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 15px;
}

.detail-info-item {
  display: flex;
  flex-direction: column;
}

.detail-full-width {
  margin-top: 15px;
}

.detail-remarks {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
}

.wide-btn {
  min-width: 120px;
}

.print-btn {
  padding: 8px 16px;
  background-color: #3498db;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

/* 表单样式 */
.veteran-form {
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

.delete-message {
  font-size: 16px;
  margin: 20px 0;
  line-height: 1.6;
}

.delete-name {
  font-weight: 600;
  color: #e74c3c;
}

/* 响应式样式 */
@media (max-width: 1200px) {
  .stats-overview {
    grid-template-columns: repeat(2, 1fr);
    gap: 15px;
  }

  .stats-grid {
    grid-template-columns: 1fr;
    gap: 30px;
  }

  .veteran-info-grid {
    grid-template-columns: repeat(2, 1fr);
  }

  .detail-info-grid {
    grid-template-columns: repeat(2, 1fr);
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

  .veteran-cards {
    grid-template-columns: 1fr;
  }

  .form-row {
    flex-direction: column;
  }
}

/* 打印样式 */
@media print {
  .header-actions, .filter-container, .veteran-actions, .pagination {
    display: none;
  }

  .stats-overview {
    page-break-after: always;
  }

  .veteran-card {
    break-inside: avoid;
    box-shadow: none;
    border: 1px solid #ddd;
  }

  .veteran-cards {
    display: block;
  }
}
</style>