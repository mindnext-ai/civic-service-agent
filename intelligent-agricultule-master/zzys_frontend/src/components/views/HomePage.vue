<template>
  <div>
    <!-- 公告区域 -->
    <section class="announcement">
      <div class="container">
        <h2 class="announcement-title">省委巡视公告</h2>
        <p class="announcement-content">
          根据省委统一部署，省委第二巡视组自2025年4月14日至2025年7月15日，对文水县开展常规巡视。根据巡视工作条例规定，省委...
        </p>
      </div>
    </section>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <!-- 主要内容布局容器 -->
        <div class="main-layout">
          <!-- 大图区域 - 轮播图 -->
          <div class="feature-image">
            <!-- 有轮播图时显示轮播组件 -->
            <div v-if="carouselImages.length > 0" class="carousel-container">
              <div class="carousel-wrapper" :style="{ transform: `translateX(-${currentImageIndex * 100}%)` }">
                <div 
                  v-for="(image, index) in carouselImages" 
                  :key="index" 
                  class="carousel-slide"
                >
                  <img :src="image.src" :alt="image.alt" class="meeting-image" />
                  <div class="image-overlay" v-if="image.title">
                    <h3 class="image-title">{{ image.title }}</h3>
                  </div>
                </div>
              </div>
              
              <!-- 轮播指示器 -->
              <div class="carousel-indicators">
                <span 
                  v-for="(image, index) in carouselImages" 
                  :key="index"
                  class="indicator"
                  :class="{ active: currentImageIndex === index }"
                  @click="currentImageIndex = index"
                ></span>
              </div>
              
              <!-- 左右切换按钮 -->
              <button class="carousel-btn prev-btn" @click="prevImage" :disabled="isTransitioning">
                ‹
              </button>
              <button class="carousel-btn next-btn" @click="nextImage" :disabled="isTransitioning">
                ›
              </button>
            </div>
            
            <!-- 无轮播图时显示占位内容 -->
            <div v-else class="carousel-placeholder">
              <div class="placeholder-content">
                <div class="placeholder-icon">🖼️</div>
                <h3>暂无轮播图</h3>
                <p>请联系管理员添加轮播图</p>
              </div>
            </div>
          </div>

          <!-- 新闻和公告区域 -->
          <div class="news-section">
          <div class="tabs-container">
            <div class="tabs">
              <!-- 使用v-for循环渲染标签，并添加点击事件切换当前活动标签 -->
              <a 
                v-for="(tab, index) in newsTabs" 
                :key="index" 
                href="#" 
                class="tab" 
                :class="{ active: activeTabIndex === index }"
                @click.prevent="activeTabIndex = index"
              >
                {{ tab.name }}
              </a>
            </div>
          </div>

          <div class="news-list">
            <!-- 使用v-for循环渲染当前活动标签对应的新闻列表 -->
            <div 
              v-for="(item, index) in displayedNews" 
              :key="index" 
              class="news-item"
            >
              <a href="#" class="news-title">{{ item.title }}</a>
              <span class="news-date">{{ item.date }}</span>
            </div>
            
            <!-- 加载状态显示 -->
            <div v-if="isLoading" class="loading-state">
              正在加载数据...
            </div>
            
            <!-- 无结果显示 -->
            <div v-if="!isLoading && displayedNews.length === 0" class="no-results">
              没有找到相关新闻
            </div>
          </div>
        </div>
        </div>

        <!-- 底部横幅 -->
        <div class="banner">
          <img src="/image/firstpage_image/基层政务横条.png" alt="基层政务公开标准化规范化工作" class="banner-image" />
        </div>

        <!-- 管理功能区 -->
        <div class="management-section">
          <div class="management-grid">
            <div class="management-item">
              <div class="management-box" @click="navigateToManagement('login-choose-town')">
                <h3>镇级管理</h3>
              </div>
            </div>
            <div class="management-item">
              <div class="management-box" @click="navigateToManagement('login-choose-village')">
                <h3>村级管理</h3>
              </div>
            </div>
            <div class="management-item">
              <div class="management-box">
                <h3>文件下载</h3>
              </div>
            </div>
            <div class="management-item">
              <div class="management-box">
                <h3>问题反馈</h3>
              </div>
            </div>
          </div>
        </div>
      </div>
    </main>
  </div>
</template>

<script setup>
import { ref, computed, watch, onMounted, onUnmounted } from 'vue';
import { defineProps, defineEmits } from 'vue';
import { newsAPI } from '@/api/town-management/news';

console.log('导入的newsAPI:', newsAPI)

const props = defineProps({
  searchKeyword: {
    type: String,
    default: ''
  }
});

const emit = defineEmits(['search', 'navigate']);

// 加载状态
const isLoading = ref(false);
const searchResults = ref([]);
const newsTabs = ref([]);

// 默认选中"公示公告"标签（索引为4）
const activeTabIndex = ref(4);

// 轮播图相关
const currentImageIndex = ref(0);
const isTransitioning = ref(false);
const autoPlayTimer = ref(null);

// 轮播图片数据
const carouselImages = ref([])

// 加载轮播图数据
const loadCarouselImages = async () => {
  try {
    const response = await newsAPI.getCarouselImages()
    if (response.data) {
      carouselImages.value = response.data
    }
  } catch (error) {
    console.error('加载轮播图失败:', error)
    // API失败时显示空数组
    carouselImages.value = []
  }
};

// 计算属性：根据搜索关键词和当前标签显示新闻列表
const displayedNews = computed(() => {
  if (props.searchKeyword.trim() === '') {
    // 如果没有搜索关键词，显示当前标签的所有新闻
    return newsTabs.value[activeTabIndex.value]?.news || [];
  } else {
    // 如果有搜索关键词，显示搜索结果
    return searchResults.value;
  }
});

// 监听标签切换，清空搜索关键词
watch(activeTabIndex, () => {
  emit('search', '');
  searchResults.value = [];
});

// 监听搜索关键词变化
watch(() => props.searchKeyword, (newKeyword) => {
  if (newKeyword.trim() !== '') {
    fetchSearchResults();
  } else {
    searchResults.value = [];
  }
}, { immediate: true });

// 从API获取所有新闻数据
const loadNewsData = async () => {
  try {
    console.log('开始加载新闻数据...')
    isLoading.value = true
    
    // 临时：如果后端未启动，使用模拟数据
    if (!window.location.hostname.includes('localhost') || window.location.port !== '3000') {
      console.log('使用模拟数据进行测试...')
      newsTabs.value = [
        {
          name: '国务院',
          news: [
            { title: '国务院关于加强乡村振兴战略实施的意见', date: '2025-04-20' },
            { title: '国务院办公厅关于促进乡村产业振兴的指导意见', date: '2025-04-18' }
          ]
        },
        {
          name: '省政府',
          news: [
            { title: '省政府关于加强农村人居环境整治的实施意见', date: '2025-04-22' },
            { title: '省政府办公厅关于推进农村一二三产业融合发展的实施方案', date: '2025-04-19' }
          ]
        }
      ]
      return
    }
    
    const response = await newsAPI.getAllNewsGroupByCategory()
    console.log('API响应:', response)
    
    if (response.data) {
      // 将API返回的数据转换为前端需要的格式
      newsTabs.value = Object.keys(response.data).map(category => ({
        name: category,
        news: response.data[category].map(item => ({
          title: item.title,
          date: item.date
        }))
      }))
      console.log('转换后的数据:', newsTabs.value)
    }
  } catch (error) {
    console.error('加载新闻数据失败:', error)
    // API失败时显示空数据
    newsTabs.value = []
  } finally {
    isLoading.value = false
  }
}

// 从API获取搜索结果
const fetchSearchResults = async () => {
  if (props.searchKeyword.trim() === '') return;
  
  isLoading.value = true;
  
  try {
    // 调用搜索API
    const response = await newsAPI.searchNews(props.searchKeyword, newsTabs.value[activeTabIndex.value]?.name)
    
    if (response.data) {
      searchResults.value = response.data.map(item => ({
        title: item.title,
        date: item.date
      }))
    } else {
      searchResults.value = []
    }
  } catch (error) {
    console.error('搜索失败:', error)
    // API失败时显示空结果
    searchResults.value = []
  } finally {
    isLoading.value = false;
  }
};

const navigateToManagement = (page) => {
  emit('navigate', page);
};

// 轮播图方法
const nextImage = () => {
  if (isTransitioning.value) return;
  
  isTransitioning.value = true;
  currentImageIndex.value = (currentImageIndex.value + 1) % carouselImages.value.length;
  
  setTimeout(() => {
    isTransitioning.value = false;
  }, 300);
};

const prevImage = () => {
  if (isTransitioning.value) return;
  
  isTransitioning.value = true;
  currentImageIndex.value = currentImageIndex.value === 0 
    ? carouselImages.value.length - 1 
    : currentImageIndex.value - 1;
  
  setTimeout(() => {
    isTransitioning.value = false;
  }, 300);
};

const startAutoPlay = () => {
  // 只有在有轮播图时才启动自动播放
  if (carouselImages.value.length > 1) {
    autoPlayTimer.value = setInterval(() => {
      nextImage();
    }, 5000); // 5秒自动切换
  }
};

const stopAutoPlay = () => {
  if (autoPlayTimer.value) {
    clearInterval(autoPlayTimer.value);
    autoPlayTimer.value = null;
  }
};

// 组件挂载时加载数据
onMounted(async () => {
  console.log('HomePage组件已挂载，开始加载数据...')
  console.log('newsAPI对象:', newsAPI)
  loadNewsData()
  await loadCarouselImages() // 等待轮播图数据加载完成
  startAutoPlay() // 启动自动轮播
})

// 组件卸载时清理定时器
onUnmounted(() => {
  stopAutoPlay()
})
</script>

<style scoped>
/* 公告区域样式 */
.announcement {
  background-color: #ffefef;
  padding: 15px 0;
  margin: 15px 0;
}

.announcement-title {
  color: #d9251c;
  font-size: 24px;
  text-align: center;
  margin: 0 0 10px 0;
}

.announcement-content {
  color: #666;
  text-align: center;
  margin: 0;
  font-size: 14px;
}

/* 主要内容区域样式 */
.main-content {
  padding: 20px 0;
}

/* 主要内容布局容器 */
.main-layout {
  display: flex;
  align-items: flex-start;
  gap: 20px;
}

.feature-image {
  height: 23rem;
  width: 35rem;
  flex-shrink: 0;
}

/* 轮播图样式 */
.carousel-container {
  position: relative;
  height: 23rem;
  width: 35rem;
  overflow: hidden;
  border-radius: 4px;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
}

.carousel-wrapper {
  display: flex;
  height: 100%;
  transition: transform 0.3s ease-in-out;
}

.carousel-slide {
  min-width: 100%;
  height: 100%;
  position: relative;
}

.meeting-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  border-radius: 4px;
}

.image-overlay {
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  background: linear-gradient(transparent, rgba(0, 0, 0, 0.7));
  padding: 20px;
  color: white;
}

.image-title {
  margin: 0;
  font-size: 18px;
  font-weight: bold;
  text-shadow: 0 1px 3px rgba(0, 0, 0, 0.5);
}

.carousel-indicators {
  position: absolute;
  bottom: 15px;
  left: 50%;
  transform: translateX(-50%);
  display: flex;
  gap: 8px;
}

.indicator {
  width: 10px;
  height: 10px;
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.5);
  cursor: pointer;
  transition: background 0.3s;
}

.indicator.active {
  background: white;
}

.carousel-btn {
  position: absolute;
  top: 50%;
  transform: translateY(-50%);
  background: rgba(0, 0, 0, 0.5);
  color: white;
  border: none;
  width: 40px;
  height: 40px;
  border-radius: 50%;
  font-size: 20px;
  cursor: pointer;
  transition: background 0.3s;
  display: flex;
  align-items: center;
  justify-content: center;
}

.carousel-btn:hover {
  background: rgba(0, 0, 0, 0.7);
}

.carousel-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.prev-btn {
  left: 15px;
}

.next-btn {
  right: 15px;
}

/* 轮播图占位样式 */
.carousel-placeholder {
  height: 23rem;
  width: 35rem;
  background: #f8f9fa;
  border: 2px dashed #dee2e6;
  border-radius: 4px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.placeholder-content {
  text-align: center;
  color: #6c757d;
}

.placeholder-icon {
  font-size: 48px;
  margin-bottom: 16px;
}

.placeholder-content h3 {
  margin: 0 0 8px 0;
  font-size: 18px;
  color: #495057;
}

.placeholder-content p {
  margin: 0;
  font-size: 14px;
  color: #6c757d;
}

/* 新闻区域样式 */
.tabs-container {
  border-bottom: 2px solid #0e5bae;
  margin-bottom: 15px;
}

.tabs {
  display: flex;
}

.news-section {
  flex: 1;
  height: 23rem;
  width: 35rem;
  display: flex;
  flex-direction: column;
}

.tab {
  padding: 10px 20px;
  color: #333;
  text-decoration: none;
  font-size: 16px;
  cursor: pointer;
  transition: background-color 0.3s, color 0.3s;
}

.tab:hover {
  background-color: #e6f0fa;
}

.tab.active {
  background-color: #0e5bae;
  color: #fff;
}

.news-list {
  flex: 1;
  background: white;
  border-radius: 4px;
  padding: 0 20px;
  overflow-y: auto;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.news-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 0;
  border-bottom: 1px dashed #eaeaea;
  min-height: 40px;
}

.news-item:last-child {
  border-bottom: none;
}

.news-title {
  color: #333;
  text-decoration: none;
  font-size: 16px;
  flex: 1;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
  padding-left: 20px;
  position: relative;
}

.news-title::before {
  content: "•";
  position: absolute;
  left: 5px;
  color: #0e5bae;
}

.news-title:hover {
  color: #d9251c;
}

.news-date {
  color: #999;
  font-size: 14px;
}

/* 加载状态和无结果提示样式 */
.loading-state,
.no-results {
  padding: 20px;
  text-align: center;
  color: #666;
  display: flex;
  align-items: center;
  justify-content: center;
  flex: 1;
  background: white;
  border-radius: 4px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  font-size: 16px;
}

/* 横幅样式 */
.banner {
  margin: 20px 0;
  clear: both;
}

.banner-image {
  width: 100%;
  height: auto;
}

/* 管理功能区样式 */
.management-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
  margin-bottom: 30px;
}

.management-box {
  background: linear-gradient(to bottom, #4a7eb8, #0e5bae);
  height: 120px;
  border-radius: 4px;
  display: flex;
  justify-content: center;
  align-items: center;
  color: #fff;
  cursor: pointer;
  transition: transform 0.3s;
}

.management-box:hover {
  transform: translateY(-5px);
}

.management-box h3 {
  font-size: 20px;
  margin: 0;
}

@media (max-width: 992px) {
  .feature-image, .news-section {
    width: 100%;
    float: none;
    margin-right: 0;
    height: auto;
  }
  
  .management-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .management-grid {
    grid-template-columns: 1fr;
  }
}
</style>