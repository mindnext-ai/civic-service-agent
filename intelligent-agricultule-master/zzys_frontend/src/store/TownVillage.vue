<template>
    <div>
      <!-- 面包屑导航 -->
      <div class="breadcrumb-container">
        <div class="container">
          <div class="breadcrumb">
            <span>首页</span>
            <span class="separator">></span>
            <span>镇村情况</span>
          </div>
        </div>
      </div>
  
      <!-- 主要内容区域 -->
      <main class="main-content">
        <div class="container">
          <div class="page-header">
            <h1 class="page-title">镇村情况</h1>
            <div class="page-desc">了解下曲镇及各村基本情况、历史文化和发展现状</div>
          </div>
  
          <!-- 镇情概况 -->
          <div class="town-overview">
            <div class="overview-content">
              <h2 class="section-title">下曲镇概况</h2>
              <p class="overview-text">
                下曲镇位于文水县东南部，距县城15公里，东与交城县接壤，南与汾阳市毗邻，西与南武乡相连，北与南安镇交界。全镇总面积156平方公里，辖22个行政村，总人口约3.5万人。
              </p>
              <p class="overview-text">
                下曲镇历史悠久，文化底蕴深厚，是著名的革命老区。这里山清水秀，物产丰富，是文水县重要的农业生产基地和经济发展区域。近年来，下曲镇坚持以习近平新时代中国特色社会主义思想为指导，全面贯彻党的十九大和十九届历次全会精神，深入实施乡村振兴战略，加快推进农业农村现代化，不断提高人民群众生活水平。
              </p>
              <div class="overview-data">
                <div class="data-item">
                  <div class="data-value">156</div>
                  <div class="data-label">平方公里</div>
                </div>
                <div class="data-item">
                  <div class="data-value">22</div>
                  <div class="data-label">行政村</div>
                </div>
                <div class="data-item">
                  <div class="data-value">3.5</div>
                  <div class="data-label">万人口</div>
                </div>
              </div>
            </div>
            <div class="overview-image">
              <img src="/image/town_village/town_overview.jpg" alt="下曲镇全景" />
            </div>
          </div>
  
          <!-- 村庄列表 -->
          <div class="village-section">
            <h2 class="section-title">行政村一览</h2>
            <div class="village-filter">
              <input 
                type="text" 
                v-model="villageFilter" 
                placeholder="输入村名搜索" 
                class="village-search"
              />
            </div>
            <div class="village-grid">
              <div 
                v-for="village in filteredVillages" 
                :key="village.name" 
                class="village-card"
                @click="selectVillage(village)"
              >
                <div class="village-image">
                  <img :src="village.image" :alt="village.name" />
                </div>
                <div class="village-info">
                  <h3 class="village-name">{{ village.name }}</h3>
                  <p class="village-brief">{{ village.brief }}</p>
                </div>
              </div>
            </div>
          </div>
  
          <!-- 村庄详情 -->
          <div class="village-detail" v-if="selectedVillage">
            <div class="detail-header">
              <h2 class="detail-title">{{ selectedVillage.name }}详情</h2>
              <button class="close-btn" @click="selectedVillage = null">×</button>
            </div>
            <div class="detail-content">
              <div class="detail-image">
                <img :src="selectedVillage.detailImage || selectedVillage.image" :alt="selectedVillage.name" />
              </div>
              <div class="detail-info">
                <div class="info-item">
                  <div class="info-label">人口：</div>
                  <div class="info-value">{{ selectedVillage.population }}人</div>
                </div>
                <div class="info-item">
                  <div class="info-label">面积：</div>
                  <div class="info-value">{{ selectedVillage.area }}平方公里</div>
                </div>
                <div class="info-item">
                  <div class="info-label">村书记：</div>
                  <div class="info-value">{{ selectedVillage.secretary }}</div>
                </div>
                <div class="info-item">
                  <div class="info-label">村主任：</div>
                  <div class="info-value">{{ selectedVillage.director }}</div>
                </div>
                <div class="info-item">
                  <div class="info-label">联系电话：</div>
                  <div class="info-value">{{ selectedVillage.phone }}</div>
                </div>
              </div>
              <div class="detail-description">
                <h3>村庄简介</h3>
                <p>{{ selectedVillage.description }}</p>
              </div>
              <div class="detail-features">
                <h3>特色产业</h3>
                <ul class="feature-list">
                  <li v-for="(feature, index) in selectedVillage.features" :key="index">
                    {{ feature }}
                  </li>
                </ul>
              </div>
            </div>
          </div>
  
          <!-- 历史文化 -->
          <div class="culture-section">
            <h2 class="section-title">历史文化</h2>
            <div class="culture-cards">
              <div class="culture-card" v-for="(item, index) in cultureItems" :key="index">
                <div class="culture-image">
                  <img :src="item.image" :alt="item.title" />
                </div>
                <div class="culture-content">
                  <h3 class="culture-title">{{ item.title }}</h3>
                  <p class="culture-desc">{{ item.description }}</p>
                  <a href="#" class="culture-link">了解更多</a>
                </div>
              </div>
            </div>
          </div>
        </div>
      </main>
    </div>
  </template>
  
  <script setup>
  import { ref, computed } from 'vue';
  
  // 村庄搜索过滤
  const villageFilter = ref('');
  
  // 选中的村庄
  const selectedVillage = ref(null);
  
  // 村庄数据
  const villages = ref([
    {
      name: '刘胡兰村',
      brief: '革命英雄刘胡兰的故乡，红色旅游基地',
      population: 1850,
      area: 7.5,
      secretary: '张建国',
      director: '李明',
      phone: '0358-1234567',
      description: '刘胡兰村是革命英雄刘胡兰的故乡，是著名的红色旅游基地。村内有刘胡兰纪念馆、刘胡兰故居等红色旅游景点，每年吸引大量游客前来参观学习。近年来，村里大力发展红色旅游产业，带动了村民增收致富。',
      features: ['红色旅游', '特色农产品', '传统手工艺'],
      image: '/image/town_village/liuhulan.jpg',
      detailImage: '/image/town_village/liuhulan_detail.jpg'
    },
    {
      name: '保贤村',
      brief: '传统农业村，以种植玉米、小麦为主',
      population: 1200,
      area: 5.8,
      secretary: '王志远',
      director: '赵丽',
      phone: '0358-1234568',
      description: '保贤村是一个以传统农业为主的村庄，主要种植玉米、小麦等农作物。近年来，村里积极调整农业产业结构，发展设施农业和特色种植，农民收入稳步增长。',
      features: ['粮食种植', '设施农业', '农产品加工'],
      image: '/image/town_village/baoxian.jpg'
    },
    {
      name: '保贤庄村',
      brief: '特色果蔬种植基地，以苹果种植为主',
      population: 1350,
      area: 6.2,
      secretary: '刘强',
      director: '张红',
      phone: '0358-1234569',
      description: '保贤庄村是下曲镇重要的果蔬种植基地，以苹果种植为主，产品远销国内外。村里建有现代化果品冷库和分拣中心，形成了完整的产业链。',
      features: ['苹果种植', '果品加工', '农业观光'],
      image: '/image/town_village/baoxianzhuang.jpg'
    },
    {
      name: '贯家堡村',
      brief: '传统村落，保存有明清古建筑群',
      population: 980,
      area: 4.5,
      secretary: '李伟',
      director: '王芳',
      phone: '0358-1234570',
      description: '贯家堡村是一个历史悠久的传统村落，村内保存有较为完整的明清古建筑群。近年来，村里依托丰富的历史文化资源，大力发展乡村旅游，取得了良好的经济效益。',
      features: ['古建筑保护', '乡村旅游', '传统文化传承'],
      image: '/image/town_village/guanjiabu.jpg'
    },
    {
      name: '邢家堡村',
      brief: '新型农业示范村，发展现代农业',
      population: 1100,
      area: 5.2,
      secretary: '张军',
      director: '李娜',
      phone: '0358-1234571',
      description: '邢家堡村是下曲镇新型农业示范村，大力发展现代农业，建有智能温室大棚和农业科技示范园区。村里积极引进新技术、新品种，农业生产效益显著提高。',
      features: ['智能农业', '科技示范', '农业培训'],
      image: '/image/town_village/xingjiabu.jpg'
    }
  ]);
  
  // 根据搜索过滤村庄
  const filteredVillages = computed(() => {
    if (!villageFilter.value) return villages.value;
    return villages.value.filter(village => 
      village.name.includes(villageFilter.value)
    );
  });
  
  // 选择村庄查看详情
  const selectVillage = (village) => {
    selectedVillage.value = village;
    // 滚动到详情区域
    setTimeout(() => {
      document.querySelector('.village-detail').scrollIntoView({ behavior: 'smooth' });
    }, 100);
  };
  
  // 历史文化数据
  const cultureItems = ref([
    {
      title: '刘胡兰精神',
      description: '刘胡兰是中国共产党优秀党员，著名的革命烈士。她年仅15岁就参加革命工作，16岁英勇就义，被誉为"中国的圣女贞德"。毛泽东主席亲笔题词"生的伟大，死的光荣"。',
      image: '/image/town_village/liuhulan_spirit.jpg'
    },
    {
      title: '传统民俗文化',
      description: '下曲镇有丰富的民俗文化资源，包括秧歌、剪纸、皮影戏等传统艺术形式。每年春节期间，各村都会举办丰富多彩的民俗文化活动，吸引众多游客前来观赏。',
      image: '/image/town_village/folk_culture.jpg'
    },
    {
      title: '古建筑保护',
      description: '下曲镇境内保存有多处明清时期的古建筑，包括古民居、祠堂、庙宇等。近年来，镇政府高度重视古建筑保护工作，制定了专门的保护计划，并积极申报文物保护单位。',
      image: '/image/town_village/ancient_buildings.jpg'
    }
  ]);
  </script>
  
  <style scoped>
  /* 面包屑导航 */
  .breadcrumb-container {
    background-color: #f5f5f5;
    padding: 10px 0;
    margin-bottom: 20px;
  }
  
  .breadcrumb {
    font-size: 14px;
    color: #666;
  }
  
  .breadcrumb .separator {
    margin: 0 5px;
  }
  
  /* 页面标题 */
  .page-header {
    text-align: center;
    margin-bottom: 30px;
  }
  
  .page-title {
    font-size: 28px;
    color: #0e5bae;
    margin-bottom: 10px;
  }
  
  .page-desc {
    font-size: 16px;
    color: #666;
  }
  
  /* 镇情概况 */
  .town-overview {
    display: flex;
    gap: 30px;
    margin-bottom: 40px;
    background-color: #fff;
    border-radius: 8px;
    box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
    overflow: hidden;
  }
  
  .overview-content {
    flex: 1;
    padding: 30px;
  }
  
  .section-title {
    font-size: 22px;
    color: #0e5bae;
    margin: 0 0 20px 0;
    padding-bottom: 10px;
    border-bottom: 2px solid #0e5bae;
  }
  
  .overview-text {
    font-size: 16px;
    color: #333;
    line-height: 1.6;
    margin-bottom: 15px;
  }
  
  .overview-data {
    display: flex;
    justify-content: space-around;
    margin-top: 30px;
  }
  
  .data-item {
    text-align: center;
  }
  
  .data-value {
    font-size: 36px;
    font-weight: bold;
    color: #0e5bae;
  }
  
  .data-label {
    font-size: 14px;
    color: #666;
    margin-top: 5px;
  }
  
  .overview-image {
    flex: 1;
    max-width: 50%;
  }
  
  .overview-image img {
    width: 100%;
    height: 100%;
    object-fit: cover;
  }
  
  /* 村庄列表 */
  .village-section {
    margin-bottom: 40px;
  }
  
  .village-filter {
    margin-bottom: 20px;
  }
  
  .village-search {
    width: 100%;
    height: 40px;
    border: 1px solid #ddd;
    border-radius: 4px;
    padding: 0 15px;
    font-size: 16px;
  }
  
  .village-grid {
    display: grid;
    grid-template-columns: repeat(3, 1fr);
    gap: 20px;
  }
  
  .village-card {
    background-color: #fff;
    border-radius: 8px;
    box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
    overflow: hidden;
    cursor: pointer;
    transition: transform 0.3s, box-shadow 0.3s;
  }
  
  .village-card:hover {
    transform: translateY(-5px);
    box-shadow: 0 5px 15px rgba(0, 0, 0, 0.15);
  }
  
  .village-image {
    height: 180px;
  }
  
  .village-image img {
    width: 100%;
    height: 100%;
    object-fit: cover;
  }
  
  .village-info {
    padding: 15px;
  }
  
  .village-name {
    font-size: 18px;
    color: #333;
    margin: 0 0 10px 0;
  }
  
  .village-brief {
    font-size: 14px;
    color: #666;
    margin: 0;
  }
  
  /* 村庄详情 */
  .village-detail {
    background-color: #fff;
    border-radius: 8px;
    box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
    margin-bottom: 40px;
    overflow: hidden;
  }
  
  .detail-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 15px 20px;
    background-color: #0e5bae;
    color: #fff;
  }
  
  .detail-title {
    margin: 0;
    font-size: 20px;
  }
  
  .close-btn {
    background: none;
    border: none;
    color: #fff;
    font-size: 24px;
    cursor: pointer;
  }
  
  .detail-content {
    padding: 20px;
  }
  
  .detail-image {
    width: 100%;
    height: 300px;
    margin-bottom: 20px;
  }
  
  .detail-image img {
    width: 100%;
    height: 100%;
    object-fit: cover;
    border-radius: 4px;
  }
  
  .detail-info {
    display: grid;
    grid-template-columns: repeat(2, 1fr);
    gap: 15px;
    margin-bottom: 20px;
  }
  
  .info-item {
    display: flex;
  }
  
  .info-label {
    font-weight: bold;
    color: #666;
    width: 80px;
  }
  
  .info-value {
    color: #333;
  }
  
  .detail-description, .detail-features {
    margin-bottom: 20px;
  }
  
  .detail-description h3, .detail-features h3 {
    font-size: 18px;
    color: #0e5bae;
    margin: 0 0 10px 0;
  }
  
  .detail-description p {
    font-size: 16px;
    color: #333;
    line-height: 1.6;
    margin: 0;
  }
  
  .feature-list {
    padding-left: 20px;
    margin: 0;
  }
  
  .feature-list li {
    margin-bottom: 5px;
    color: #333;
  }
  
  /* 历史文化 */
  .culture-section {
    margin-bottom: 40px;
  }
  
  .culture-cards {
    display: grid;
    grid-template-columns: repeat(3, 1fr);
    gap: 20px;
  }
  
  .culture-card {
    background-color: #fff;
    border-radius: 8px;
    box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
    overflow: hidden;
    transition: transform 0.3s, box-shadow 0.3s;
  }
  
  .culture-card:hover {
    transform: translateY(-5px);
    box-shadow: 0 5px 15px rgba(0, 0, 0, 0.15);
  }
  
  .culture-image {
    height: 200px;
  }
  
  .culture-image img {
    width: 100%;
    height: 100%;
    object-fit: cover;
  }
  
  .culture-content {
    padding: 15px;
  }
  
  .culture-title {
    font-size: 18px;
    color: #333;
    margin: 0 0 10px 0;
  }
  
  .culture-desc {
    font-size: 14px;
    color: #666;
    margin: 0 0 15px 0;
    line-height: 1.5;
  }
  
  .culture-link {
    display: inline-block;
    color: #0e5bae;
    text-decoration: none;
    font-size: 14px;
  }
  
  .culture-link:hover {
    text-decoration: underline;
  }
  
  /* 响应式设计 */
  @media (max-width: 992px) {
    .town-overview {
      flex-direction: column;
    }
    
    .overview-image {
      max-width: 100%;
    }
    
    .village-grid, .culture-cards {
      grid-template-columns: repeat(2, 1fr);
    }
    
    .detail-info {
      grid-template-columns: 1fr;
    }
  }
  
  @media (max-width: 768px) {
    .village-grid, .culture-cards {
      grid-template-columns: 1fr;
    }
  }
  </style>