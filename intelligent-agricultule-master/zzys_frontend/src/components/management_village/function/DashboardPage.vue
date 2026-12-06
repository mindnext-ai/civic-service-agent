<template>
  <div class="village-dashboard-page">
    <!-- 面包屑导航 -->
    <div class="breadcrumb-container">
      <div class="container">
        <div class="breadcrumb">
          <a href="#" @click.prevent="goToHome">首页</a>
          <span class="separator">></span>
          <a href="#" @click.prevent="goToVillageManagement">村级管理</a>
          <span class="separator">></span>
          <span class="current">数据看板</span>
        </div>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <div class="content-wrapper">
          <!-- 标题区域 -->
          <div class="page-header">
            <h1 class="page-title">数据看板</h1>
            <div class="header-actions">
              <div class="refresh-button" @click="refreshData" :class="{ 'loading': loading }">
                <i class="refresh-icon"></i>
                <span>{{ loading ? '加载中...' : '刷新数据' }}</span>
              </div>
            </div>
          </div>

          <!-- 基础统计卡片 -->
          <div class="stats-grid">
            <div class="stat-card">
              <div class="stat-icon population">
                <i class="icon">👥</i>
              </div>
              <div class="stat-content">
                <div class="stat-label">农户人数</div>
                <div class="stat-value">{{ overviewData.population || 0 }}</div>
              </div>
            </div>
            
            <div class="stat-card">
              <div class="stat-icon family">
                <i class="icon">🏠</i>
              </div>
              <div class="stat-content">
                <div class="stat-label">家庭总数</div>
                <div class="stat-value">{{ overviewData.families || 0 }}</div>
              </div>
            </div>
            
            <div class="stat-card">
              <div class="stat-icon field">
                <i class="icon">🌾</i>
              </div>
              <div class="stat-content">
                <div class="stat-label">农田总数</div>
                <div class="stat-value">{{ overviewData.fields || 0 }}</div>
              </div>
            </div>
            
          </div>

          <!-- 详细统计区域 -->
          <div class="detail-stats">
            <!-- 人口统计 -->
            <div class="stat-section" v-if="farmerStats && Object.keys(farmerStats).length > 0">
              <div class="section-header">
                <h3 class="section-title">农户人口</h3>
              </div>
              <div class="section-content">
                <div class="stat-item">
                  <span class="stat-item-label">总人口数：</span>
                  <span class="stat-item-value">{{ farmerStats.totalCount || 0 }}人</span>
                </div>
                <div class="stat-item" v-if="farmerStats.maleCount !== undefined">
                  <span class="stat-item-label">男性：</span>
                  <span class="stat-item-value">{{ farmerStats.maleCount }}人</span>
                </div>
                <div class="stat-item" v-if="farmerStats.femaleCount !== undefined">
                  <span class="stat-item-label">女性：</span>
                  <span class="stat-item-value">{{ farmerStats.femaleCount }}人</span>
                </div>
                <div class="stat-item" v-if="farmerStats.averageAge !== undefined">
                  <span class="stat-item-label">平均年龄：</span>
                  <span class="stat-item-value">{{ farmerStats.averageAge }}岁</span>
                </div>
                <div class="stat-item" v-if="farmerStats.activeCount !== undefined">
                  <span class="stat-item-label">在业人数：</span>
                  <span class="stat-item-value">{{ farmerStats.activeCount }}人</span>
                </div>
                <div class="stat-item" v-if="farmerStats.jobRoleCount && Object.keys(farmerStats.jobRoleCount).length > 0">
                  <span class="stat-item-label">职业分布：</span>
                  <div class="stat-item-value-list">
                    <span v-for="(count, role) in farmerStats.jobRoleCount" :key="role" class="tag-item">
                      {{ role }}: {{ count }}人
                    </span>
                  </div>
                </div>
              </div>
            </div>

            <!-- 家庭统计 -->
            <div class="stat-section" v-if="familyStats && Object.keys(familyStats).length > 0">
              <div class="section-header">
                <h3 class="section-title">家庭统计</h3>
              </div>
              <div class="section-content">
                <div class="stat-item">
                  <span class="stat-item-label">总家庭数：</span>
                  <span class="stat-item-value">{{ familyStats.totalFamilies || 0 }}户</span>
                </div>
                <div class="stat-item" v-if="familyStats.totalPopulation">
                  <span class="stat-item-label">总人口数：</span>
                  <span class="stat-item-value">{{ familyStats.totalPopulation }}人</span>
                </div>
                <div class="stat-item" v-if="familyStats.totalFarmers">
                  <span class="stat-item-label">总务农人数：</span>
                  <span class="stat-item-value">{{ familyStats.totalFarmers }}人</span>
                </div>
                <div class="stat-item" v-if="familyStats.totalLandArea">
                  <span class="stat-item-label">总土地面积：</span>
                  <span class="stat-item-value">{{ familyStats.totalLandArea }}亩</span>
                </div>
              </div>
            </div>

            <!-- 农田统计 -->
            <div class="stat-section" v-if="fieldStats && Object.keys(fieldStats).length > 0">
              <div class="section-header">
                <h3 class="section-title">农田统计</h3>
              </div>
              <div class="section-content">
                <div class="stat-item">
                  <span class="stat-item-label">农田总数：</span>
                  <span class="stat-item-value">{{ fieldStats.totalFields || 0 }}块</span>
                </div>
                <div class="stat-item" v-if="fieldStats.totalArea">
                  <span class="stat-item-label">总面积：</span>
                  <span class="stat-item-value">{{ fieldStats.totalArea }}亩</span>
                </div>
                <div class="stat-item" v-if="fieldStats.averageArea !== undefined">
                  <span class="stat-item-label">平均面积：</span>
                  <span class="stat-item-value">{{ formatDecimal(fieldStats.averageArea) }}亩</span>
                </div>
                <div class="stat-item" v-if="fieldStats.subsidyCount !== undefined">
                  <span class="stat-item-label">补贴农田数：</span>
                  <span class="stat-item-value">{{ fieldStats.subsidyCount }}块</span>
                </div>
              </div>
            </div>

            <!-- 党员统计 -->
            <div class="stat-section" v-if="partyMemberStats && Object.keys(partyMemberStats).length > 0">
              <div class="section-header">
                <h3 class="section-title">党员统计</h3>
              </div>
              <div class="section-content">
                <div class="stat-item">
                  <span class="stat-item-label">党员总数：</span>
                  <span class="stat-item-value">{{ partyMemberStats.totalMembers || 0 }}人</span>
                </div>
                <div class="stat-item" v-if="partyMemberStats.maleCount">
                  <span class="stat-item-label">男性党员：</span>
                  <span class="stat-item-value">{{ partyMemberStats.maleCount }}人</span>
                </div>
                <div class="stat-item" v-if="partyMemberStats.femaleCount">
                  <span class="stat-item-label">女性党员：</span>
                  <span class="stat-item-value">{{ partyMemberStats.femaleCount }}人</span>
                </div>
                <div class="stat-item" v-if="partyMemberStats.collegeCount">
                  <span class="stat-item-label">大专及以上：</span>
                  <span class="stat-item-value">{{ partyMemberStats.collegeCount }}人</span>
                </div>
              </div>
            </div>

            <!-- 退役军人统计 -->
            <div class="stat-section" v-if="veteranStats && Object.keys(veteranStats).length > 0">
              <div class="section-header">
                <h3 class="section-title">退役军人统计</h3>
              </div>
              <div class="section-content">
                <div class="stat-item">
                  <span class="stat-item-label">退役军人总数：</span>
                  <span class="stat-item-value">{{ veteranStats.totalCount || 0 }}人</span>
                </div>
                <div class="stat-item" v-if="veteranStats.officerCount">
                  <span class="stat-item-label">军官：</span>
                  <span class="stat-item-value">{{ veteranStats.officerCount }}人</span>
                </div>
                <div class="stat-item" v-if="veteranStats.soldierCount">
                  <span class="stat-item-label">士兵：</span>
                  <span class="stat-item-value">{{ veteranStats.soldierCount }}人</span>
                </div>
                <div class="stat-item" v-if="veteranStats.meritCount">
                  <span class="stat-item-label">立功人员：</span>
                  <span class="stat-item-value">{{ veteranStats.meritCount }}人</span>
                </div>
              </div>
            </div>

            <!-- 房屋统计 -->
            <div class="stat-section" v-if="houseStats && Object.keys(houseStats).length > 0">
              <div class="section-header">
                <h3 class="section-title">房屋统计</h3>
              </div>
              <div class="section-content">
                <div class="stat-item">
                  <span class="stat-item-label">房屋总数：</span>
                  <span class="stat-item-value">{{ houseStats.totalCount || 0 }}栋</span>
                </div>
                <div class="stat-item" v-if="houseStats.totalValue !== undefined">
                  <span class="stat-item-label">总价值：</span>
                  <span class="stat-item-value">{{ formatNumber(houseStats.totalValue) }}万元</span>
                </div>
                <div class="stat-item" v-if="houseStats.averageArea !== undefined">
                  <span class="stat-item-label">平均面积：</span>
                  <span class="stat-item-value">{{ formatDecimal(houseStats.averageArea) }}平方米</span>
                </div>
                <div class="stat-item" v-if="houseStats.dangerousCount !== undefined">
                  <span class="stat-item-label">危房数量：</span>
                  <span class="stat-item-value">{{ houseStats.dangerousCount }}栋</span>
                </div>
                <div class="stat-item" v-if="houseStats.structureCount && Object.keys(houseStats.structureCount).length > 0">
                  <span class="stat-item-label">结构分布：</span>
                  <div class="stat-item-value-list">
                    <span v-for="(count, type) in houseStats.structureCount" :key="type" class="tag-item">
                      {{ type }}: {{ count }}栋
                    </span>
                  </div>
                </div>
                <div class="stat-item" v-if="houseStats.typeCount && Object.keys(houseStats.typeCount).length > 0">
                  <span class="stat-item-label">类型分布：</span>
                  <div class="stat-item-value-list">
                    <span v-for="(count, type) in houseStats.typeCount" :key="type" class="tag-item">
                      {{ type }}: {{ count }}栋
                    </span>
                  </div>
                </div>
              </div>
            </div>

            <!-- 企业统计 -->
            <div class="stat-section" v-if="enterpriseStats && Object.keys(enterpriseStats).length > 0">
              <div class="section-header">
                <h3 class="section-title">企业统计</h3>
              </div>
              <div class="section-content">
                <div class="stat-item">
                  <span class="stat-item-label">企业总数：</span>
                  <span class="stat-item-value">{{ enterpriseStats.totalCount || 0 }}家</span>
                </div>
                <div class="stat-item" v-if="enterpriseStats.totalEmployees !== undefined">
                  <span class="stat-item-label">员工总数：</span>
                  <span class="stat-item-value">{{ enterpriseStats.totalEmployees }}人</span>
                </div>
                <div class="stat-item" v-if="enterpriseStats.totalRevenue !== undefined">
                  <span class="stat-item-label">年营收总额：</span>
                  <span class="stat-item-value">{{ formatNumber(enterpriseStats.totalRevenue) }}万元</span>
                </div>
                <div class="stat-item" v-if="enterpriseStats.highTechCount !== undefined">
                  <span class="stat-item-label">高新技术企业：</span>
                  <span class="stat-item-value">{{ enterpriseStats.highTechCount }}家</span>
                </div>
                <div class="stat-item" v-if="enterpriseStats.statusCount && Object.keys(enterpriseStats.statusCount).length > 0">
                  <span class="stat-item-label">经营状态：</span>
                  <div class="stat-item-value-list">
                    <span v-for="(count, status) in enterpriseStats.statusCount" :key="status" class="tag-item">
                      {{ status }}: {{ count }}家
                    </span>
                  </div>
                </div>
                <div class="stat-item" v-if="enterpriseStats.industryCount && Object.keys(enterpriseStats.industryCount).length > 0">
                  <span class="stat-item-label">行业分布：</span>
                  <div class="stat-item-value-list">
                    <span v-for="(count, industry) in enterpriseStats.industryCount" :key="industry" class="tag-item">
                      {{ industry }}: {{ count }}家
                    </span>
                  </div>
                </div>
              </div>
            </div>

            <!-- 车辆统计 -->
            <div class="stat-section" v-if="vehicleStats && Object.keys(vehicleStats).length > 0">
              <div class="section-header">
                <h3 class="section-title">车辆统计</h3>
              </div>
              <div class="section-content">
                <div class="stat-item">
                  <span class="stat-item-label">车辆总数：</span>
                  <span class="stat-item-value">{{ vehicleStats.totalCount || 0 }}辆</span>
                </div>
                <div class="stat-item" v-if="vehicleStats.totalValue !== undefined">
                  <span class="stat-item-label">总价值：</span>
                  <span class="stat-item-value">{{ formatNumber(vehicleStats.totalValue) }}万元</span>
                </div>
                <div class="stat-item" v-if="vehicleStats.averageValue !== undefined">
                  <span class="stat-item-label">平均价值：</span>
                  <span class="stat-item-value">{{ formatDecimal(vehicleStats.averageValue) }}万元</span>
                </div>
                <div class="stat-item" v-if="vehicleStats.agriculturalCount !== undefined">
                  <span class="stat-item-label">农用车辆：</span>
                  <span class="stat-item-value">{{ vehicleStats.agriculturalCount }}辆</span>
                </div>
              </div>
            </div>

            <!-- 农场统计 -->
            <div class="stat-section" v-if="farmStats && Object.keys(farmStats).length > 0">
              <div class="section-header">
                <h3 class="section-title">农场统计</h3>
              </div>
              <div class="section-content">
                <div class="stat-item">
                  <span class="stat-item-label">农场总数：</span>
                  <span class="stat-item-value">{{ farmStats.totalCount || 0 }}个</span>
                </div>
                <div class="stat-item" v-if="farmStats.totalAnimals !== undefined">
                  <span class="stat-item-label">畜禽总数：</span>
                  <span class="stat-item-value">{{ Math.round(farmStats.totalAnimals || 0) }}头/只</span>
                </div>
                <div class="stat-item" v-if="farmStats.totalValue !== undefined">
                  <span class="stat-item-label">年产值：</span>
                  <span class="stat-item-value">{{ formatNumber(farmStats.totalValue) }}万元</span>
                </div>
                <div class="stat-item" v-if="farmStats.standardFarms !== undefined">
                  <span class="stat-item-label">标准化农场：</span>
                  <span class="stat-item-value">{{ farmStats.standardFarms }}个</span>
                </div>
                <div class="stat-item" v-if="farmStats.statusCount && Object.keys(farmStats.statusCount).length > 0">
                  <span class="stat-item-label">经营状态：</span>
                  <div class="stat-item-value-list">
                    <span v-for="(count, status) in farmStats.statusCount" :key="status" class="tag-item">
                      {{ status }}: {{ count }}个
                    </span>
                  </div>
                </div>
                <div class="stat-item" v-if="farmStats.typeCount && Object.keys(farmStats.typeCount).length > 0">
                  <span class="stat-item-label">类型分布：</span>
                  <div class="stat-item-value-list">
                    <span v-for="(count, type) in farmStats.typeCount" :key="type" class="tag-item">
                      {{ type }}: {{ count }}个
                    </span>
                  </div>
                </div>
              </div>
            </div>

            <!-- 残疾人统计 -->
            <div class="stat-section" v-if="disabledPersonStats && Object.keys(disabledPersonStats).length > 0">
              <div class="section-header">
                <h3 class="section-title">残疾人统计</h3>
              </div>
              <div class="section-content">
                <div class="stat-item">
                  <span class="stat-item-label">残疾人总数：</span>
                  <span class="stat-item-value">{{ disabledPersonStats.totalCount || 0 }}人</span>
                </div>
                <div class="stat-item" v-if="disabledPersonStats.criticalCount !== undefined">
                  <span class="stat-item-label">重点关注：</span>
                  <span class="stat-item-value">{{ disabledPersonStats.criticalCount }}人</span>
                </div>
                <div class="stat-item" v-if="disabledPersonStats.subsidyCount !== undefined">
                  <span class="stat-item-label">享受补贴：</span>
                  <span class="stat-item-value">{{ disabledPersonStats.subsidyCount }}人</span>
                </div>
                <div class="stat-item" v-if="disabledPersonStats.employedCount !== undefined">
                  <span class="stat-item-label">已就业：</span>
                  <span class="stat-item-value">{{ disabledPersonStats.employedCount }}人</span>
                </div>
              </div>
            </div>

            <!-- 孤寡老人统计 -->
            <div class="stat-section" v-if="elderlyStats && Object.keys(elderlyStats).length > 0">
              <div class="section-header">
                <h3 class="section-title">孤寡老人统计</h3>
              </div>
              <div class="section-content">
                <div class="stat-item">
                  <span class="stat-item-label">孤寡老人总数：</span>
                  <span class="stat-item-value">{{ elderlyStats.totalCount || 0 }}人</span>
                </div>
                <div class="stat-item" v-if="elderlyStats.criticalCount !== undefined">
                  <span class="stat-item-label">重点关注：</span>
                  <span class="stat-item-value">{{ elderlyStats.criticalCount }}人</span>
                </div>
                <div class="stat-item" v-if="elderlyStats.subsidyCount !== undefined">
                  <span class="stat-item-label">享受补贴：</span>
                  <span class="stat-item-value">{{ elderlyStats.subsidyCount }}人</span>
                </div>
                <div class="stat-item" v-if="elderlyStats.careCount !== undefined">
                  <span class="stat-item-label">接受照料：</span>
                  <span class="stat-item-value">{{ elderlyStats.careCount }}人</span>
                </div>
              </div>
            </div>

            <!-- 留守儿童统计 -->
            <div class="stat-section" v-if="leftBehindChildStats && Object.keys(leftBehindChildStats).length > 0">
              <div class="section-header">
                <h3 class="section-title">留守儿童统计</h3>
              </div>
              <div class="section-content">
                <div class="stat-item">
                  <span class="stat-item-label">留守儿童总数：</span>
                  <span class="stat-item-value">{{ leftBehindChildStats.totalCount || 0 }}人</span>
                </div>
                <div class="stat-item" v-if="leftBehindChildStats.criticalCount !== undefined">
                  <span class="stat-item-label">重点关注：</span>
                  <span class="stat-item-value">{{ leftBehindChildStats.criticalCount }}人</span>
                </div>
                <div class="stat-item" v-if="leftBehindChildStats.subsidyCount !== undefined">
                  <span class="stat-item-label">享受补贴：</span>
                  <span class="stat-item-value">{{ leftBehindChildStats.subsidyCount }}人</span>
                </div>
                <div class="stat-item" v-if="leftBehindChildStats.studyCount !== undefined">
                  <span class="stat-item-label">在校就读：</span>
                  <span class="stat-item-value">{{ leftBehindChildStats.studyCount }}人</span>
                </div>
              </div>
            </div>

            <!-- 资费管理统计 -->
            <template v-if="feeStats && Object.keys(feeStats).length > 0">
              <!-- 水费统计 -->
              <div class="stat-section" v-if="feeStats.waterFee && Object.keys(feeStats.waterFee).length > 0">
                <div class="section-header">
                  <h3 class="section-title">水费缴纳统计</h3>
                </div>
                <div class="section-content">
                  <div class="stat-item">
                    <span class="stat-item-label">账单总数：</span>
                    <span class="stat-item-value">{{ feeStats.waterFee.totalCount || 0 }}个</span>
                  </div>
                  <div class="stat-item" v-if="feeStats.waterFee.paidCount !== undefined">
                    <span class="stat-item-label">已缴费：</span>
                    <span class="stat-item-value">{{ feeStats.waterFee.paidCount }}个</span>
                  </div>
                  <div class="stat-item" v-if="feeStats.waterFee.unpaidCount !== undefined">
                    <span class="stat-item-label">未缴费：</span>
                    <span class="stat-item-value">{{ feeStats.waterFee.unpaidCount }}个</span>
                  </div>
                  <div class="stat-item" v-if="feeStats.waterFee.paymentRate !== undefined">
                    <span class="stat-item-label">缴费率：</span>
                    <span class="stat-item-value">{{ formatDecimal(feeStats.waterFee.paymentRate) }}%</span>
                  </div>
                </div>
              </div>

              <!-- 承包土地缴费统计 -->
              <div class="stat-section" v-if="feeStats.landContractFee && Object.keys(feeStats.landContractFee).length > 0">
                <div class="section-header">
                  <h3 class="section-title">承包土地缴费统计</h3>
                </div>
                <div class="section-content">
                  <div class="stat-item" v-if="feeStats.landContractFee.totalCount !== undefined">
                    <span class="stat-item-label">账单总数：</span>
                    <span class="stat-item-value">{{ feeStats.landContractFee.totalCount }}个</span>
                  </div>
                  <div class="stat-item" v-if="feeStats.landContractFee.paidCount !== undefined">
                    <span class="stat-item-label">已缴费：</span>
                    <span class="stat-item-value">{{ feeStats.landContractFee.paidCount }}个</span>
                  </div>
                  <div class="stat-item" v-if="feeStats.landContractFee.unpaidCount !== undefined">
                    <span class="stat-item-label">未缴费：</span>
                    <span class="stat-item-value">{{ feeStats.landContractFee.unpaidCount }}个</span>
                  </div>
                  <div class="stat-item" v-if="feeStats.landContractFee.paymentRate !== undefined">
                    <span class="stat-item-label">缴费率：</span>
                    <span class="stat-item-value">{{ formatDecimal(feeStats.landContractFee.paymentRate) }}%</span>
                  </div>
                </div>
              </div>

              <!-- 灌溉土地缴费统计 -->
              <div class="stat-section" v-if="feeStats.landIrrigationFee && Object.keys(feeStats.landIrrigationFee).length > 0">
                <div class="section-header">
                  <h3 class="section-title">灌溉土地缴费统计</h3>
                </div>
                <div class="section-content">
                  <div class="stat-item" v-if="feeStats.landIrrigationFee.totalHouseholds !== undefined">
                    <span class="stat-item-label">总户数：</span>
                    <span class="stat-item-value">{{ feeStats.landIrrigationFee.totalHouseholds }}户</span>
                  </div>
                  <div class="stat-item" v-if="feeStats.landIrrigationFee.paidHouseholds !== undefined">
                    <span class="stat-item-label">已缴费户数：</span>
                    <span class="stat-item-value">{{ feeStats.landIrrigationFee.paidHouseholds }}户</span>
                  </div>
                  <div class="stat-item" v-if="feeStats.landIrrigationFee.unpaidHouseholds !== undefined">
                    <span class="stat-item-label">未缴费户数：</span>
                    <span class="stat-item-value">{{ feeStats.landIrrigationFee.unpaidHouseholds }}户</span>
                  </div>
                  <div class="stat-item" v-if="feeStats.landIrrigationFee.paymentRate !== undefined">
                    <span class="stat-item-label">缴费率：</span>
                    <span class="stat-item-value">{{ formatDecimal(feeStats.landIrrigationFee.paymentRate) }}%</span>
                  </div>
                </div>
              </div>

              <!-- 卫生费缴费统计 -->
              <div class="stat-section" v-if="feeStats.sanitaryFee && Object.keys(feeStats.sanitaryFee).length > 0">
                <div class="section-header">
                  <h3 class="section-title">卫生费缴费统计</h3>
                </div>
                <div class="section-content">
                  <div class="stat-item" v-if="feeStats.sanitaryFee.totalHouseholds !== undefined">
                    <span class="stat-item-label">总户数：</span>
                    <span class="stat-item-value">{{ feeStats.sanitaryFee.totalHouseholds }}户</span>
                  </div>
                  <div class="stat-item" v-if="feeStats.sanitaryFee.paidHouseholds !== undefined">
                    <span class="stat-item-label">已缴费户数：</span>
                    <span class="stat-item-value">{{ feeStats.sanitaryFee.paidHouseholds }}户</span>
                  </div>
                  <div class="stat-item" v-if="feeStats.sanitaryFee.unpaidHouseholds !== undefined">
                    <span class="stat-item-label">未缴费户数：</span>
                    <span class="stat-item-value">{{ feeStats.sanitaryFee.unpaidHouseholds }}户</span>
                  </div>
                  <div class="stat-item" v-if="feeStats.sanitaryFee.paymentRate !== undefined">
                    <span class="stat-item-label">缴费率：</span>
                    <span class="stat-item-value">{{ formatDecimal(feeStats.sanitaryFee.paymentRate) }}%</span>
                  </div>
                </div>
              </div>

              <!-- 取暖费缴费统计 -->
              <div class="stat-section" v-if="feeStats.heatingFee && Object.keys(feeStats.heatingFee).length > 0">
                <div class="section-header">
                  <h3 class="section-title">取暖费缴费统计</h3>
                </div>
                <div class="section-content">
                  <div class="stat-item" v-if="feeStats.heatingFee.totalHouseholds !== undefined">
                    <span class="stat-item-label">总户数：</span>
                    <span class="stat-item-value">{{ feeStats.heatingFee.totalHouseholds }}户</span>
                  </div>
                  <div class="stat-item" v-if="feeStats.heatingFee.paidHouseholds !== undefined">
                    <span class="stat-item-label">已缴费户数：</span>
                    <span class="stat-item-value">{{ feeStats.heatingFee.paidHouseholds }}户</span>
                  </div>
                  <div class="stat-item" v-if="feeStats.heatingFee.unpaidHouseholds !== undefined">
                    <span class="stat-item-label">未缴费户数：</span>
                    <span class="stat-item-value">{{ feeStats.heatingFee.unpaidHouseholds }}户</span>
                  </div>
                  <div class="stat-item" v-if="feeStats.heatingFee.paymentRate !== undefined">
                    <span class="stat-item-label">缴费率：</span>
                    <span class="stat-item-value">{{ formatDecimal(feeStats.heatingFee.paymentRate) }}%</span>
                  </div>
                </div>
              </div>

              <!-- 医保缴费统计 -->
              <div class="stat-section" v-if="feeStats.medicalFee && Object.keys(feeStats.medicalFee).length > 0">
                <div class="section-header">
                  <h3 class="section-title">医保缴费统计</h3>
                </div>
                <div class="section-content">
                  <div class="stat-item" v-if="feeStats.medicalFee.totalHouseholds !== undefined">
                    <span class="stat-item-label">总户数：</span>
                    <span class="stat-item-value">{{ feeStats.medicalFee.totalHouseholds }}户</span>
                  </div>
                  <div class="stat-item" v-if="feeStats.medicalFee.paidHouseholds !== undefined">
                    <span class="stat-item-label">已缴费户数：</span>
                    <span class="stat-item-value">{{ feeStats.medicalFee.paidHouseholds }}户</span>
                  </div>
                  <div class="stat-item" v-if="feeStats.medicalFee.unpaidHouseholds !== undefined">
                    <span class="stat-item-label">未缴费户数：</span>
                    <span class="stat-item-value">{{ feeStats.medicalFee.unpaidHouseholds }}户</span>
                  </div>
                  <div class="stat-item" v-if="feeStats.medicalFee.paymentRate !== undefined">
                    <span class="stat-item-label">缴费率：</span>
                    <span class="stat-item-value">{{ formatDecimal(feeStats.medicalFee.paymentRate) }}%</span>
                  </div>
                </div>
              </div>
            </template>
          </div>
        </div>
      </div>
    </main>

    <!-- 页脚 -->
    <footer class="footer">
      <div class="container">
        <div class="footer-content">
          <p>版权所有 © 2025 下曲镇人民政府 | 地址：山西省文水县下曲镇 | 联系电话：0358-1234567</p>
        </div>
      </div>
    </footer>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { villageAPI } from '@/api';

// 加载状态
const loading = ref(false);

// 概览数据
const overviewData = ref({
  population: 0,
  families: 0,
  fields: 0
});

// 详细统计数据
const farmerStats = ref({});
const familyStats = ref({});
const fieldStats = ref({});
const partyMemberStats = ref({});
const veteranStats = ref({});
const houseStats = ref({});
const enterpriseStats = ref({});
const vehicleStats = ref({});
const farmStats = ref({});
const disabledPersonStats = ref({});
const elderlyStats = ref({});
const leftBehindChildStats = ref({});
const feeStats = ref({});

// 从后端加载数据
const loadDashboardData = async () => {
  loading.value = true;
  try {
    const response = await villageAPI.dashboard.getVillageDashboard();
    
    if (response && response.code === 200 && response.data) {
      const data = response.data;
      
      // 更新概览数据
      if (data.overview) {
        overviewData.value = {
          population: data.overview.population || 0,
          families: data.overview.families || 0,
          fields: data.overview.fields || 0
        };
      }
      
      // 更新详细统计
      farmerStats.value = data.farmerStats || {};
      familyStats.value = data.familyStats || {};
      fieldStats.value = data.fieldStats || {};
      partyMemberStats.value = data.partyMemberStats || {};
      veteranStats.value = data.veteranStats || {};
      houseStats.value = data.houseStats || {};
      enterpriseStats.value = data.enterpriseStats || {};
      vehicleStats.value = data.vehicleStats || {};
      farmStats.value = data.farmStats || {};
      disabledPersonStats.value = data.disabledPersonStats || {};
      elderlyStats.value = data.elderlyStats || {};
      leftBehindChildStats.value = data.leftBehindChildStats || {};
      feeStats.value = data.feeStats || {};
    } else {
      console.error('获取数据看板失败:', response?.message || '未知错误');
    }
  } catch (error) {
    console.error('加载数据看板失败:', error);
  } finally {
    loading.value = false;
  }
};

// 刷新数据
const refreshData = () => {
  loadDashboardData();
};

// 格式化数字（万元）
const formatNumber = (num) => {
  if (num === null || num === undefined) return '0';
  const n = typeof num === 'number' ? num : parseFloat(num);
  return n.toLocaleString('zh-CN', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
};

// 格式化小数（保留2位）
const formatDecimal = (num) => {
  if (num === null || num === undefined) return '0.00';
  const n = typeof num === 'number' ? num : parseFloat(num);
  return n.toFixed(2);
};

// 生命周期钩子
onMounted(() => {
  loadDashboardData();
});
</script>

<style scoped>
.village-dashboard-page {
  min-height: 100vh;
  background-color: #f5f7fa;
}

/* 面包屑导航 */
.breadcrumb-container {
  background-color: #fff;
  padding: 10px 0;
  border-bottom: 1px solid #e0e0e0;
  margin-bottom: 20px;
}

.breadcrumb {
  font-size: 14px;
  color: #666;
}

.breadcrumb a {
  color: #666;
  text-decoration: none;
}

.breadcrumb a:hover {
  color: #0e5bae;
}

.breadcrumb .separator {
  margin: 0 5px;
}

.breadcrumb .current {
  color: #0e5bae;
}

/* 主要内容区域 */
.main-content {
  padding: 20px 0 40px;
}

.container {
  width: 100%;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 15px;
}

.content-wrapper {
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  padding: 30px;
}

/* 页面标题 */
.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
  padding-bottom: 20px;
  border-bottom: 2px solid #f0f0f0;
}

.page-title {
  font-size: 28px;
  font-weight: 600;
  color: #333;
  margin: 0;
}

.header-actions {
  display: flex;
  align-items: center;
  gap: 15px;
}

.refresh-button {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 10px 20px;
  background-color: #0e5bae;
  color: #fff;
  border: none;
  border-radius: 6px;
  cursor: pointer;
  font-size: 14px;
  transition: background-color 0.3s;
}

.refresh-button:hover {
  background-color: #0a4a8a;
}

.refresh-button.loading {
  background-color: #999;
  cursor: not-allowed;
  transform: none !important;
}

.refresh-icon {
  display: inline-block;
  width: 16px;
  height: 16px;
}

.refresh-icon::before {
  content: "↻";
  font-size: 16px;
  display: inline-block;
  line-height: 1;
  transform-origin: center;
}

.refresh-button.loading .refresh-icon {
  animation: rotate-icon 1s linear infinite;
}

.refresh-button.loading .refresh-icon::before {
  display: inline-block;
}

@keyframes rotate-icon {
  from {
    transform: rotate(0deg);
  }
  to {
    transform: rotate(360deg);
  }
}

/* 统计卡片网格 */
.stats-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 20px;
  margin-bottom: 40px;
}

.stat-card {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 12px;
  padding: 24px;
  display: flex;
  align-items: center;
  gap: 16px;
  color: #fff;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
  transition: transform 0.3s, box-shadow 0.3s;
}

.stat-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.2);
}

.stat-card .stat-icon.population {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.stat-card .stat-icon.family {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
}

.stat-card .stat-icon.field {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
}

.stat-card .stat-icon.project {
  background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
}

.stat-card .stat-icon.task {
  background: linear-gradient(135deg, #fa709a 0%, #fee140 100%);
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.stat-icon .icon {
  font-size: 32px;
}

.stat-content {
  flex: 1;
}

.stat-label {
  font-size: 14px;
  opacity: 0.9;
  margin-bottom: 8px;
}

.stat-value {
  font-size: 32px;
  font-weight: bold;
  line-height: 1;
}

/* 详细统计区域 */
.detail-stats {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 24px;
}

.stat-section {
  background-color: #fafafa;
  border-radius: 8px;
  padding: 20px;
  border: 1px solid #e8e8e8;
}

.section-header {
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 2px solid #0e5bae;
}

.section-title {
  font-size: 18px;
  font-weight: 600;
  color: #333;
  margin: 0;
}

.section-content {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.stat-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 8px 0;
  border-bottom: 1px solid #f0f0f0;
}

.stat-item:last-child {
  border-bottom: none;
}

.stat-item-label {
  font-size: 14px;
  color: #666;
}

.stat-item-value {
  font-size: 16px;
  font-weight: 600;
  color: #333;
}

.stat-item-value-list {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-top: 4px;
}

.tag-item {
  display: inline-block;
  padding: 4px 12px;
  background-color: #f0f0f0;
  border-radius: 4px;
  font-size: 13px;
  color: #666;
}

.stat-item:has(.stat-item-value-list) {
  flex-direction: column;
  align-items: flex-start;
}

/* 页脚 */
.footer {
  background-color: #333;
  color: #fff;
  padding: 20px 0;
  text-align: center;
  font-size: 14px;
  margin-top: 40px;
}

.footer-content p {
  margin: 0;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .stats-grid {
    grid-template-columns: 1fr;
  }
  
  .detail-stats {
    grid-template-columns: 1fr;
  }
  
  .page-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 15px;
  }
  
  .header-actions {
    width: 100%;
  }
  
  .refresh-button {
    width: 100%;
    justify-content: center;
  }
}
</style>
