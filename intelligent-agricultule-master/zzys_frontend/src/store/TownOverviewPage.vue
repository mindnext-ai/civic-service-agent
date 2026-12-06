<template>
  <div class="town-overview-page">
    <!-- 人口情况 -->
    <div v-if="activeSubSection === '人口'" class="section-content">
      <h2 class="section-title">人口概况</h2>
      <div class="section-card">
        <div class="card-content">
          <p class="section-text">下曲镇下辖18个行政村，户籍人口为47979人，在外务工人员数量众多。</p>
          
          <div class="data-overview">
            <div class="data-item">
              <div class="data-value">47,979</div>
              <div class="data-label">户籍人口</div>
            </div>
            <div class="data-item">
              <div class="data-value">18</div>
              <div class="data-label">行政村</div>
            </div>
          </div>

          <h3 class="sub-title">人口分布</h3>
          <div class="chart-placeholder">
            <div class="chart-image"></div>
            <p class="chart-caption">下曲镇人口分布图</p>
          </div>

          <h3 class="sub-title">人口结构</h3>
          <div class="population-structure">
            <div class="structure-item">
              <div class="structure-title">年龄结构</div>
              <div class="structure-content">
                <div class="structure-bar">
                  <div class="bar-segment youth" style="width: 20%">20%</div>
                  <div class="bar-segment adult" style="width: 60%">60%</div>
                  <div class="bar-segment elder" style="width: 20%">20%</div>
                </div>
                <div class="bar-legend">
                  <span><i class="legend-color youth"></i>青少年</span>
                  <span><i class="legend-color adult"></i>成年人</span>
                  <span><i class="legend-color elder"></i>老年人</span>
                </div>
              </div>
            </div>
            <div class="structure-item">
              <div class="structure-title">务工情况</div>
              <div class="structure-content">
                <div class="structure-bar">
                  <div class="bar-segment local" style="width: 40%">40%</div>
                  <div class="bar-segment migrant" style="width: 60%">60%</div>
                </div>
                <div class="bar-legend">
                  <span><i class="legend-color local"></i>本地就业</span>
                  <span><i class="legend-color migrant"></i>外出务工</span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 土地情况 -->
    <div v-if="activeSubSection === '土地'" class="section-content">
      <h2 class="section-title">土地资源</h2>
      <div class="section-card">
        <div class="card-content">
          <p class="section-text">下曲镇土地资源丰富，农业用地面积广阔，为农业生产提供了良好的基础条件。</p>
          
          <div class="land-distribution">
            <h3 class="sub-title">土地利用情况</h3>
            <div class="chart-placeholder">
              <div class="chart-image"></div>
              <p class="chart-caption">下曲镇土地利用分布图</p>
            </div>
            
            <div class="land-types">
              <div class="land-type">
                <div class="type-name">农业用地</div>
                <div class="type-bar">
                  <div class="type-progress" style="width: 65%"></div>
                </div>
                <div class="type-value">65%</div>
              </div>
              <div class="land-type">
                <div class="type-name">建设用地</div>
                <div class="type-bar">
                  <div class="type-progress" style="width: 15%"></div>
                </div>
                <div class="type-value">15%</div>
              </div>
              <div class="land-type">
                <div class="type-name">林地</div>
                <div class="type-bar">
                  <div class="type-progress" style="width: 12%"></div>
                </div>
                <div class="type-value">12%</div>
              </div>
              <div class="land-type">
                <div class="type-name">水域</div>
                <div class="type-bar">
                  <div class="type-progress" style="width: 5%"></div>
                </div>
                <div class="type-value">5%</div>
              </div>
              <div class="land-type">
                <div class="type-name">其他用地</div>
                <div class="type-bar">
                  <div class="type-progress" style="width: 3%"></div>
                </div>
                <div class="type-value">3%</div>
              </div>
            </div>
          </div>

          <h3 class="sub-title">农业生产情况</h3>
          <p class="section-text">下曲镇种、养殖业全面发展，农业年生产总值约1.9亿元。主要农作物包括小麦、玉米、蔬菜等，养殖业以家禽、生猪为主。</p>
          
          <div class="agriculture-stats">
            <div class="stat-card">
              <div class="stat-value">1.9亿元</div>
              <div class="stat-label">农业年产值</div>
            </div>
            <div class="stat-card">
              <div class="stat-value">种植业</div>
              <div class="stat-label">小麦、玉米、蔬菜</div>
            </div>
            <div class="stat-card">
              <div class="stat-value">养殖业</div>
              <div class="stat-label">家禽、生猪</div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 交通情况 -->
    <div v-if="activeSubSection === '交通'" class="section-content">
      <h2 class="section-title">交通概况</h2>
      <div class="section-card">
        <div class="card-content">
          <p class="section-text">下曲镇交通便利，公路网络完善，为经济发展提供了良好的基础设施支持。</p>
          
          <div class="transportation-info">
            <h3 class="sub-title">交通网络</h3>
            <div class="chart-placeholder">
              <div class="chart-image"></div>
              <p class="chart-caption">下曲镇交通路网图</p>
            </div>
            
            <div class="transport-data">
              <div class="transport-item">
                <div class="transport-icon road"></div>
                <div class="transport-details">
                  <div class="transport-title">公路</div>
                  <div class="transport-value">县道2条，乡道5条，村道25条</div>
                </div>
              </div>
              <div class="transport-item">
                <div class="transport-icon bridge"></div>
                <div class="transport-details">
                  <div class="transport-title">桥梁</div>
                  <div class="transport-value">大型桥梁3座，中小型桥梁12座</div>
                </div>
              </div>
              <div class="transport-item">
                <div class="transport-icon bus"></div>
                <div class="transport-details">
                  <div class="transport-title">公共交通</div>
                  <div class="transport-value">公交线路2条，覆盖15个行政村</div>
                </div>
              </div>
            </div>
          </div>

          <h3 class="sub-title">交通发展规划</h3>
          <p class="section-text">未来五年，下曲镇将进一步完善交通基础设施，计划新建乡村公路15公里，改造升级现有道路20公里，提高农村公路等级和通达深度，实现"村村通"向"组组通"转变。</p>
          
          <div class="development-plan">
            <div class="plan-item">
              <div class="plan-icon"></div>
              <div class="plan-content">
                <div class="plan-title">新建公路</div>
                <div class="plan-desc">计划新建乡村公路15公里</div>
              </div>
            </div>
            <div class="plan-item">
              <div class="plan-icon"></div>
              <div class="plan-content">
                <div class="plan-title">道路改造</div>
                <div class="plan-desc">改造升级现有道路20公里</div>
              </div>
            </div>
            <div class="plan-item">
              <div class="plan-icon"></div>
              <div class="plan-content">
                <div class="plan-title">通达提升</div>
                <div class="plan-desc">实现"村村通"向"组组通"转变</div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 自然人文资源 -->
    <div v-if="activeSubSection === '自然人文资源'" class="section-content">
      <h2 class="section-title">自然人文资源</h2>
      <div class="section-card">
        <div class="card-content">
          <h3 class="sub-title">自然资源</h3>
          <p class="section-text">下曲镇自然资源丰富，地形以平原为主，气候温和，适宜农业生产。境内有多条河流，水资源充足，为农业灌溉提供了良好条件。</p>
          
          <div class="resource-gallery">
            <div class="resource-item">
              <div class="resource-image"></div>
              <div class="resource-name">河流水系</div>
            </div>
            <div class="resource-item">
              <div class="resource-image"></div>
              <div class="resource-name">农田景观</div>
            </div>
            <div class="resource-item">
              <div class="resource-image"></div>
              <div class="resource-name">林地资源</div>
            </div>
          </div>

          <h3 class="sub-title">人文资源</h3>
          <p class="section-text">下曲镇注重教育与科技，有幼儿园21所，小学20所，初中2所。有文化站1个，农家书屋21个。各类医疗卫生机构25个。有各类科技人才640人。</p>
          
          <div class="culture-resources">
            <div class="culture-item">
              <div class="culture-icon education"></div>
              <div class="culture-details">
                <div class="culture-title">教育资源</div>
                <div class="culture-value">幼儿园21所，小学20所，初中2所</div>
              </div>
            </div>
            <div class="culture-item">
              <div class="culture-icon library"></div>
              <div class="culture-details">
                <div class="culture-title">文化设施</div>
                <div class="culture-value">文化站1个，农家书屋21个</div>
              </div>
            </div>
            <div class="culture-item">
              <div class="culture-icon medical"></div>
              <div class="culture-details">
                <div class="culture-title">医疗机构</div>
                <div class="culture-value">各类医疗卫生机构25个</div>
              </div>
            </div>
            <div class="culture-item">
              <div class="culture-icon talent"></div>
              <div class="culture-details">
                <div class="culture-title">科技人才</div>
                <div class="culture-value">各类科技人才640人</div>
              </div>
            </div>
          </div>

          <div class="resource-summary">
            <h4 class="summary-title">资源优势</h4>
            <ul class="advantage-list">
              <li>地理位置优越，交通便利</li>
              <li>水资源丰富，适宜农业发展</li>
              <li>教育基础扎实，人才荟萃</li>
              <li>医疗体系完善，保障民生</li>
              <li>文化底蕴深厚，传承有序</li>
            </ul>
          </div>
        </div>
      </div>
    </div>

    <!-- 特色 -->
    <div v-if="activeSubSection === '特色'" class="section-content">
      <h2 class="section-title">镇域特色</h2>
      <div class="section-card">
        <div class="card-content">
          <h3 class="sub-title">产业特色</h3>
          <p class="section-text">下曲镇工业生产较品类较多，年生产总值约2600万元。商贸兴旺，有商业网点680余个，年社会消费品零售总额为1.65亿元，城乡集市贸易成交额1.01亿元。</p>
          
          <div class="industry-data">
            <div class="data-item">
              <div class="data-value">2600万元</div>
              <div class="data-label">工业年产值</div>
            </div>
            <div class="data-item">
              <div class="data-value">1.65亿元</div>
              <div class="data-label">零售总额</div>
            </div>
            <div class="data-item">
              <div class="data-value">1.01亿元</div>
              <div class="data-label">集市贸易额</div>
            </div>
            <div class="data-item">
              <div class="data-value">680+</div>
              <div class="data-label">商业网点</div>
            </div>
          </div>

          <h3 class="sub-title">特色产业</h3>
          <div class="feature-industries">
            <div class="feature-item">
              <div class="feature-icon agriculture"></div>
              <div class="feature-name">特色农业</div>
              <div class="feature-desc">发展优质粮食、蔬菜、水果等特色种植</div>
            </div>
            <div class="feature-item">
              <div class="feature-icon industry"></div>
              <div class="feature-name">乡村工业</div>
              <div class="feature-desc">发展农产品加工、轻工制造等产业</div>
            </div>
            <div class="feature-item">
              <div class="feature-icon commerce"></div>
              <div class="feature-name">商贸服务</div>
              <div class="feature-desc">发展农村电商、物流配送等现代服务业</div>
            </div>
            <div class="feature-item">
              <div class="feature-icon tourism"></div>
              <div class="feature-name">乡村旅游</div>
              <div class="feature-desc">发展农家乐、民宿等乡村旅游业态</div>
            </div>
          </div>

          <h3 class="sub-title">发展优势</h3>
          <div class="advantages">
            <div class="advantage-card">
              <div class="advantage-title">区位优势</div>
              <div class="advantage-content">地处交通要道，连接多个县市，物流便利</div>
            </div>
            <div class="advantage-card">
              <div class="advantage-title">资源优势</div>
              <div class="advantage-content">土地肥沃，水源充足，适宜多种产业发展</div>
            </div>
            <div class="advantage-card">
              <div class="advantage-title">人才优势</div>
              <div class="advantage-content">教育基础好，科技人才多，创新能力强</div>
            </div>
            <div class="advantage-card">
              <div class="advantage-title">政策优势</div>
              <div class="advantage-content">享受乡村振兴政策支持，发展环境优越</div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 获得荣誉 -->
    <div v-if="activeSubSection === '获得荣誉'" class="section-content">
      <h2 class="section-title">镇域荣誉</h2>
      <div class="section-card">
        <div class="card-content">
          <p class="section-text">近年来，下曲镇在经济发展、社会治理、生态建设等方面取得了显著成绩，获得了多项荣誉称号。</p>
          
          <div class="honors-timeline">
            <div class="timeline-item">
              <div class="timeline-year">2025</div>
              <div class="timeline-content">
                <div class="honor-title">全国乡村振兴示范镇</div>
                <div class="honor-desc">因在乡村振兴战略实施中取得显著成效</div>
              </div>
            </div>
            <div class="timeline-item">
              <div class="timeline-year">2024</div>
              <div class="timeline-content">
                <div class="honor-title">省级文明镇</div>
                <div class="honor-desc">因精神文明建设成效显著</div>
              </div>
            </div>
            <div class="timeline-item">
              <div class="timeline-year">2023</div>
              <div class="timeline-content">
                <div class="honor-title">省级美丽乡村建设示范镇</div>
                <div class="honor-desc">因人居环��整治和美丽乡村建设成效显著</div>
              </div>
            </div>
            <div class="timeline-item">
              <div class="timeline-year">2022</div>
              <div class="timeline-content">
                <div class="honor-title">市级平安建设先进镇</div>
                <div class="honor-desc">因社会治安综合治理工作成效显著</div>
              </div>
            </div>
            <div class="timeline-item">
              <div class="timeline-year">2021</div>
              <div class="timeline-content">
                <div class="honor-title">市级农业产业化示范镇</div>
                <div class="honor-desc">因农业产业化发展成效显著</div>
              </div>
            </div>
          </div>

          <div class="honor-categories">
            <h3 class="sub-title">荣誉分类</h3>
            <div class="category-grid">
              <div class="category-item">
                <div class="category-icon economic"></div>
                <div class="category-name">经济发展</div>
                <div class="category-count">3项</div>
              </div>
              <div class="category-item">
                <div class="category-icon social"></div>
                <div class="category-name">社会治理</div>
                <div class="category-count">2项</div>
              </div>
              <div class="category-item">
                <div class="category-icon environment"></div>
                <div class="category-name">生态建设</div>
                <div class="category-count">2项</div>
              </div>
              <div class="category-item">
                <div class="category-icon culture"></div>
                <div class="category-name">文明建设</div>
                <div class="category-count">1项</div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 默认显示（当没有选择子页面时） -->
    <div v-if="!activeSubSection" class="section-content">
      <h2 class="section-title">镇情概况</h2>
      <div class="section-card">
        <div class="card-content">
          <div class="overview-intro">
            <p class="intro-text">下曲镇位于文水县境内，是一个历史悠久、文化底蕴深厚的乡镇。全镇下辖18个行政村，户籍人口47979人，是文水县重要的农业生产基地和经济发展区域。</p>
            
            <div class="quick-stats">
              <div class="quick-stat">
                <div class="stat-number">47,979</div>
                <div class="stat-text">户籍人口</div>
              </div>
              <div class="quick-stat">
                <div class="stat-number">18</div>
                <div class="stat-text">行政村</div>
              </div>
              <div class="quick-stat">
                <div class="stat-number">1.9亿</div>
                <div class="stat-text">农业年产值</div>
              </div>
              <div class="quick-stat">
                <div class="stat-number">640</div>
                <div class="stat-text">科技人才</div>
              </div>
            </div>
          </div>

          <div class="overview-highlights">
            <h3 class="sub-title">发展亮点</h3>
            <div class="highlight-grid">
              <div class="highlight-item">
                <div class="highlight-icon population"></div>
                <div class="highlight-content">
                  <div class="highlight-title">人口结构优化</div>
                  <div class="highlight-desc">户籍人口47979人，外出务工人员众多</div>
                </div>
              </div>
              <div class="highlight-item">
                <div class="highlight-icon agriculture"></div>
                <div class="highlight-content">
                  <div class="highlight-title">农业全面发展</div>
                  <div class="highlight-desc">种养殖业并举，年产值达1.9亿元</div>
                </div>
              </div>
              <div class="highlight-item">
                <div class="highlight-icon industry"></div>
                <div class="highlight-content">
                  <div class="highlight-title">工业稳步增长</div>
                  <div class="highlight-desc">工业品类丰富，年产值2600万元</div>
                </div>
              </div>
              <div class="highlight-item">
                <div class="highlight-icon commerce"></div>
                <div class="highlight-content">
                  <div class="highlight-title">商贸繁荣兴旺</div>
                  <div class="highlight-desc">商业网点680余个，零售额1.65亿元</div>
                </div>
              </div>
              <div class="highlight-item">
                <div class="highlight-icon education"></div>
                <div class="highlight-content">
                  <div class="highlight-title">教育科技并重</div>
                  <div class="highlight-desc">各类学校44所，科技人才640人</div>
                </div>
              </div>
              <div class="highlight-item">
                <div class="highlight-icon medical"></div>
                <div class="highlight-content">
                  <div class="highlight-title">医疗保障完善</div>
                  <div class="highlight-desc">医疗卫生机构25个，保障民生</div>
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
// import { defineProps } from 'vue'

// const props = defineProps({
//   activeSubSection: String
// })
</script>

<style scoped>
.town-overview-page {
  width: 100%;
  padding: 0;
}

.section-content {
  width: 100%;
}

.section-title {
  font-size: 24px;
  color: #0e5bae;
  margin: 0 0 20px;
  padding-bottom: 10px;
  border-bottom: 2px solid #0e5bae;
}

.section-card {
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  overflow: hidden;
  margin-bottom: 20px;
}

.card-content {
  padding: 20px;
}

.section-text {
  font-size: 16px;
  color: #333;
  line-height: 1.6;
  margin-bottom: 20px;
}

.sub-title {
  font-size: 18px;
  color: #0e5bae;
  margin: 25px 0 15px;
}

/* 概览介绍 */
.overview-intro {
  margin-bottom: 30px;
}

.intro-text {
  font-size: 16px;
  color: #333;
  line-height: 1.8;
  margin-bottom: 25px;
}

.quick-stats {
  display: flex;
  justify-content: space-around;
  margin: 20px 0;
}

.quick-stat {
  text-align: center;
}

.stat-number {
  font-size: 24px;
  font-weight: bold;
  color: #0e5bae;
  margin-bottom: 5px;
}

.stat-text {
  font-size: 14px;
  color: #666;
}

/* 发展亮点 */
.highlight-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
  margin: 20px 0;
}

.highlight-item {
  display: flex;
  align-items: center;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 8px;
  transition: transform 0.2s;
}

.highlight-item:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.highlight-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  margin-right: 15px;
  flex-shrink: 0;
}

.highlight-icon.population {
  background-color: #2196f3;
}

.highlight-icon.agriculture {
  background-color: #4caf50;
}

.highlight-icon.industry {
  background-color: #ff9800;
}

.highlight-icon.commerce {
  background-color: #9c27b0;
}

.highlight-icon.education {
  background-color: #e91e63;
}

.highlight-icon.medical {
  background-color: #00bcd4;
}

.highlight-title {
  font-size: 16px;
  font-weight: 500;
  color: #333;
  margin-bottom: 5px;
}

.highlight-desc {
  font-size: 14px;
  color: #666;
  line-height: 1.4;
}

/* 数据概览 */
.data-overview {
  display: flex;
  justify-content: space-around;
  margin: 30px 0;
}

.data-item {
  text-align: center;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 8px;
  min-width: 120px;
}

.data-value {
  font-size: 24px;
  font-weight: bold;
  color: #0e5bae;
  margin-bottom: 5px;
}

.data-label {
  font-size: 14px;
  color: #666;
}

/* 图表占位符 */
.chart-placeholder {
  margin: 20px 0;
  text-align: center;
}

.chart-image {
  width: 100%;
  height: 300px;
  background-color: #f5f5f5;
  border-radius: 8px;
  margin-bottom: 10px;
  background-image: linear-gradient(45deg, #e0e0e0 25%, transparent 25%, transparent 50%, #e0e0e0 50%, #e0e0e0 75%, transparent 75%, transparent);
  background-size: 20px 20px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #999;
  font-size: 18px;
}

.chart-image::before {
  content: '图表区域';
}

.chart-caption {
  font-size: 14px;
  color: #666;
  margin: 0;
}

/* 人口结构 */
.population-structure {
  margin: 20px 0;
}

.structure-item {
  margin-bottom: 20px;
}

.structure-title {
  font-size: 16px;
  font-weight: 500;
  margin-bottom: 10px;
}

.structure-bar {
  display: flex;
  height: 30px;
  border-radius: 4px;
  overflow: hidden;
  margin-bottom: 10px;
}

.bar-segment {
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 14px;
  font-weight: 500;
}

.youth {
  background-color: #4caf50;
}

.adult {
  background-color: #2196f3;
}

.elder {
  background-color: #ff9800;
}

.local {
  background-color: #9c27b0;
}

.migrant {
  background-color: #e91e63;
}

.bar-legend {
  display: flex;
  gap: 15px;
  font-size: 14px;
  color: #666;
}

.bar-legend span {
  display: flex;
  align-items: center;
}

.legend-color {
  display: inline-block;
  width: 12px;
  height: 12px;
  margin-right: 5px;
  border-radius: 2px;
}

.legend-color.youth {
  background-color: #4caf50;
}

.legend-color.adult {
  background-color: #2196f3;
}

.legend-color.elder {
  background-color: #ff9800;
}

.legend-color.local {
  background-color: #9c27b0;
}

.legend-color.migrant {
  background-color: #e91e63;
}

/* 农业统计 */
.agriculture-stats {
  display: flex;
  gap: 20px;
  margin: 20px 0;
}

.stat-card {
  flex: 1;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 8px;
  text-align: center;
}

.stat-card .stat-value {
  font-size: 18px;
  font-weight: 500;
  color: #0e5bae;
  margin-bottom: 5px;
}

.stat-card .stat-label {
  font-size: 14px;
  color: #666;
}

/* 土地类型 */
.land-types {
  margin: 20px 0;
}

.land-type {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}

.type-name {
  width: 100px;
  font-size: 14px;
  color: #333;
}

.type-bar {
  flex: 1;
  height: 20px;
  background-color: #f0f0f0;
  border-radius: 10px;
  overflow: hidden;
  margin: 0 15px;
}

.type-progress {
  height: 100%;
  background-color: #0e5bae;
  border-radius: 10px;
}

.type-value {
  width: 50px;
  font-size: 14px;
  color: #666;
  text-align: right;
}

/* 交通信息 */
.transport-data {
  margin: 20px 0;
}

.transport-item {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 8px;
}

.transport-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  margin-right: 15px;
  background-color: #0e5bae;
}

.transport-icon.road {
  background-color: #2196f3;
}

.transport-icon.bridge {
  background-color: #4caf50;
}

.transport-icon.bus {
  background-color: #ff9800;
}

.transport-title {
  font-size: 16px;
  font-weight: 500;
  color: #333;
  margin-bottom: 5px;
}

.transport-value {
  font-size: 14px;
  color: #666;
}

/* 发展规划 */
.development-plan {
  margin: 20px 0;
}

.plan-item {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 8px;
}

.plan-icon {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  background-color: #0e5bae;
  margin-right: 15px;
}

.plan-title {
  font-size: 16px;
  font-weight: 500;
  color: #333;
  margin-bottom: 5px;
}

.plan-desc {
  font-size: 14px;
  color: #666;
}

/* 资源画廊 */
.resource-gallery {
  display: flex;
  gap: 15px;
  margin: 20px 0;
}

.resource-item {
  flex: 1;
  text-align: center;
}

.resource-image {
  height: 150px;
  background-color: #f5f5f5;
  border-radius: 8px;
  margin-bottom: 10px;
  background-image: linear-gradient(45deg, #e0e0e0 25%, transparent 25%, transparent 50%, #e0e0e0 50%, #e0e0e0 75%, transparent 75%, transparent);
  background-size: 20px 20px;
}

.resource-name {
  font-size: 14px;
  color: #333;
}

/* 文化资源 */
.culture-resources {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 15px;
  margin: 20px 0;
}

.culture-item {
  display: flex;
  align-items: center;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 8px;
}

.culture-icon {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  margin-right: 15px;
}

.culture-icon.education {
  background-color: #2196f3;
}

.culture-icon.library {
  background-color: #4caf50;
}

.culture-icon.medical {
  background-color: #ff9800;
}

.culture-icon.talent {
  background-color: #9c27b0;
}

.culture-title {
  font-size: 16px;
  font-weight: 500;
  color: #333;
  margin-bottom: 5px;
}

.culture-value {
  font-size: 14px;
  color: #666;
}

/* 资源总结 */
.resource-summary {
  margin-top: 30px;
  padding: 20px;
  background-color: #f9f9f9;
  border-radius: 8px;
}

.summary-title {
  font-size: 16px;
  color: #0e5bae;
  margin-bottom: 15px;
}

.advantage-list {
  list-style: none;
  padding: 0;
}

.advantage-list li {
  padding: 8px 0;
  padding-left: 20px;
  position: relative;
  color: #333;
}

.advantage-list li::before {
  content: '✓';
  position: absolute;
  left: 0;
  color: #4caf50;
  font-weight: bold;
}

/* 特色产业 */
.industry-data {
  display: flex;
  flex-wrap: wrap;
  gap: 20px;
  margin: 20px 0;
}

.industry-data .data-item {
  flex: 1;
  min-width: 150px;
}

.feature-industries {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
  margin: 20px 0;
}

.feature-item {
  padding: 20px;
  background-color: #f9f9f9;
  border-radius: 8px;
  text-align: center;
}

.feature-icon {
  width: 60px;
  height: 60px;
  border-radius: 50%;
  margin: 0 auto 15px;
}

.feature-icon.agriculture {
  background-color: #4caf50;
}

.feature-icon.industry {
  background-color: #2196f3;
}

.feature-icon.commerce {
  background-color: #ff9800;
}

.feature-icon.tourism {
  background-color: #9c27b0;
}

.feature-name {
  font-size: 16px;
  font-weight: 500;
  color: #333;
  margin-bottom: 10px;
}

.feature-desc {
  font-size: 14px;
  color: #666;
}

/* 发展优势 */
.advantages {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 15px;
  margin: 20px 0;
}

.advantage-card {
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 8px;
}

.advantage-title {
  font-size: 16px;
  font-weight: 500;
  color: #0e5bae;
  margin-bottom: 8px;
}

.advantage-content {
  font-size: 14px;
  color: #666;
  line-height: 1.4;
}

/* 荣誉时间线 */
.honors-timeline {
  margin: 30px 0;
  position: relative;
}

.honors-timeline::before {
  content: '';
  position: absolute;
  top: 0;
  bottom: 0;
  left: 20px;
  width: 2px;
  background-color: #0e5bae;
}

.timeline-item {
  position: relative;
  padding-left: 60px;
  margin-bottom: 30px;
}

.timeline-year {
  position: absolute;
  left: 0;
  top: 0;
  width: 40px;
  height: 40px;
  background-color: #0e5bae;
  color: white;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: 500;
  z-index: 1;
}

.timeline-content {
  background-color: #f9f9f9;
  border-radius: 8px;
  padding: 15px;
}

.honor-title {
  font-size: 16px;
  font-weight: 500;
  color: #0e5bae;
  margin-bottom: 5px;
}

.honor-desc {
  font-size: 14px;
  color: #666;
}

/* 荣誉分类 */
.category-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 15px;
  margin: 20px 0;
}

.category-item {
  text-align: center;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 8px;
}

.category-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  margin: 0 auto 10px;
}

.category-icon.economic {
  background-color: #4caf50;
}

.category-icon.social {
  background-color: #2196f3;
}

.category-icon.environment {
  background-color: #ff9800;
}

.category-icon.culture {
  background-color: #9c27b0;
}

.category-name {
  font-size: 14px;
  color: #333;
  margin-bottom: 5px;
}

.category-count {
  font-size: 16px;
  font-weight: 500;
  color: #0e5bae;
}

/* 响应式设计 */
@media (max-width: 992px) {
  .highlight-grid {
    grid-template-columns: 1fr;
  }
  
  .culture-resources {
    grid-template-columns: 1fr;
  }
  
  .feature-industries {
    grid-template-columns: 1fr;
  }
  
  .advantages {
    grid-template-columns: 1fr;
  }
  
  .category-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .resource-gallery {
    flex-direction: column;
  }
  
  .industry-data {
    flex-direction: column;
  }
  
  .data-overview {
    flex-direction: column;
    gap: 15px;
  }
  
  .quick-stats {
    flex-direction: column;
    gap: 15px;
  }
  
  .agriculture-stats {
    flex-direction: column;
  }
  
  .category-grid {
    grid-template-columns: 1fr;
  }
}
</style>
