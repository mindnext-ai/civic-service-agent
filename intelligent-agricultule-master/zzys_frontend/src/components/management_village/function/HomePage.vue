<template>
  <div class="village-management-home">
    <!-- 主要内容区域 -->
    <main class="main-content">
      <!-- 欢迎横幅 -->
      <div class="welcome-banner">
        <div class="banner-content">
          <h1 class="banner-title">欢迎使用村级管理平台</h1>
          <p class="banner-subtitle">{{ currentDate }} {{ weekday }} <span class="weather">{{ weather.text }} {{ weather.temperature }}°C</span></p>
            </div>
      </div>

      <!-- 村庄信息展示区域 -->
      <div class="village-info-section" v-if="hasVillage">
        <div class="village-info-container">
          <!-- 左侧：村庄图片上传区域 -->
          <div class="village-image-section">
            <div class="image-upload-area" @click="triggerImageUpload" :class="{ 'has-image': villageImage }">
              <div v-if="!villageImage" class="upload-placeholder">
                <div class="upload-icon">📷</div>
                <div class="upload-text">点击上传村庄图片</div>
                <div class="upload-hint">支持 JPG、PNG 格式</div>
          </div>
              <div v-else class="image-preview">
                <img :src="villageImage" alt="村庄图片" />
                <div class="image-overlay">
                  <button class="change-image-btn" @click.stop="triggerImageUpload">更换图片</button>
        </div>
            </div>
          </div>
            <input 
              ref="imageInput" 
              type="file" 
              accept="image/*" 
              @change="handleImageUpload" 
              style="display: none"
            />
      </div>

          <!-- 右侧：村庄文字介绍 -->
          <div class="village-description-section">
            <div class="description-header">
              <h2 class="village-name">{{ villageProfile.name }}</h2>
                <p class="village-location">
                <i class="location-icon">📍</i>
                  {{ villageProfile.location }}
                </p>
                <div class="village-tags" v-if="villageProfile.tags && villageProfile.tags.length > 0">
                  <span v-for="(tag, index) in villageProfile.tags" :key="index" class="tag">{{ tag }}</span>
                </div>
              </div>
            <div class="description-content">
              <p>{{ villageProfile.description || '暂无村庄描述信息' }}</p>
            </div>
            <div class="key-stats">
              <div class="stat-item">
                <div class="stat-value">{{ villageProfile.population || 0 }}</div>
                <div class="stat-label">常住人口</div>
              </div>
              <div class="stat-item">
                <div class="stat-value">{{ villageProfile.households || 0 }}</div>
                <div class="stat-label">户数</div>
              </div>
              <div class="stat-item">
                <div class="stat-value">{{ villageProfile.area || 0 }}</div>
                <div class="stat-label">面积(亩)</div>
              </div>
              <div class="stat-item">
                <div class="stat-value">{{ villageProfile.income || 0 }}</div>
                <div class="stat-label">集体收入(万元)</div>
              </div>
            </div>
                  </div>
                </div>
              </div>

      <!-- 未绑定村庄提示 -->
      <div class="no-village-tip" v-else>
        <div class="tip-content">
          <div class="tip-icon">⚠️</div>
          <h2 class="tip-title">未绑定村庄</h2>
          <p class="tip-message">您当前未绑定村庄，无法查看村庄信息。</p>
          <p class="tip-action">请联系系统管理员为您绑定村庄后，即可使用村级管理功能。</p>
          <div class="tip-contact">
            <p>如需帮助，请联系：</p>
            <p class="contact-info">系统管理员</p>
          </div>
        </div>
      </div>
              
      <!-- 功能区域 -->
      <div class="functions-section">
        <div class="section-header">
          <h2 class="section-title">功能导航</h2>
                  </div>
        <div class="functions-grid">
          <div 
            v-for="(func, index) in mainFunctions" 
                         :key="index"
            class="function-item"
            @click="navigateTo(func.route)"
          >
            <div class="function-icon" :class="func.iconClass">
              <i class="icon-inner"></i>
                    </div>
            <div class="function-content">
              <div class="function-name">{{ func.name }}</div>
              <div class="function-desc">{{ func.description }}</div>
                    </div>
            <div v-if="func.badge" class="function-badge">{{ func.badge }}</div>
          </div>
        </div>
      </div>
    </main>
  </div>
</template>

<script setup>
import { ref, onMounted, computed, defineEmits } from 'vue';
import { useUserStore } from '@/store/user';
import { villageInfoAPI } from '@/api/new-api';

const userStore = useUserStore();

// 定义 emit 事件
const emit = defineEmits(['navigate']);

// 当前日期和时间
const currentDate = ref(new Date().toLocaleDateString('zh-CN', { year: 'numeric', month: 'long', day: 'numeric' }));
const weekday = ref(new Date().toLocaleDateString('zh-CN', { weekday: 'long' }));

// 天气信息
const weather = ref({
  text: '晴',
  temperature: 22
});

// 村庄图片上传相关
const villageImage = ref('');
const imageInput = ref(null);

// 检查是否有村庄绑定
const hasVillage = computed(() => {
  return !!(userStore.user?.villageId || userStore.user?.village || userStore.user?.villageCode);
});

// 村庄概况
const villageProfile = ref({
  name: '',
  location: '',
  tags: [],
  description: '',
  population: 0,
  households: 0,
  area: 0,
  income: 0
});

// 加载状态
const loading = ref(false);

// 主要功能列表
const mainFunctions = ref([
  { 
    name: '党员管理', 
    description: '党员名册、组织活动、党费管理',
    iconClass: 'icon-party', 
    route: 'party-list', 
    badge: null 
  },
  { 
    name: '退役军人管理', 
    description: '人员名册、就业帮扶、优抚服务',
    iconClass: 'icon-veteran', 
    route: 'veteran-list', 
    badge: null 
  },
  { 
    name: '特殊人群管理', 
    description: '留守儿童、孤寡老人、残疾人士',
    iconClass: 'icon-special', 
    route: 'special-child', 
    badge: null 
  },
  { 
    name: '资产管理', 
    description: '房屋登记、车辆登记',
    iconClass: 'icon-asset', 
    route: 'asset-house', 
    badge: null
  },
  { 
    name: '资费管理', 
    description: '水费、土地承包费、灌溉费管理',
    iconClass: 'icon-fee', 
    route: 'fee-water', 
    badge: null 
  },
  { 
    name: '待办事项', 
    description: '村级工作待办事项管理',
    iconClass: 'icon-todo', 
    route: 'tasks', 
    badge: '8' 
  },
  { 
    name: '数据看板', 
    description: '村级数据统计和可视化展示',
    iconClass: 'icon-dashboard', 
    route: 'dashboard', 
    badge: null 
  }
]);

// 触发图片上传
const triggerImageUpload = () => {
  imageInput.value?.click();
};

// 处理图片上传
const handleImageUpload = (event) => {
  const file = event.target.files[0];
  if (file) {
    // 验证文件类型
    if (!file.type.startsWith('image/')) {
      alert('请选择图片文件！');
      return;
    }
    
    // 验证文件大小 (限制为5MB)
    if (file.size > 5 * 1024 * 1024) {
      alert('图片大小不能超过5MB！');
      return;
    }
    
    // 创建FileReader读取文件
    const reader = new FileReader();
    reader.onload = (e) => {
      villageImage.value = e.target.result;
      // 这里可以添加保存到后端的逻辑
      console.log('图片上传成功:', file.name);
    };
    reader.readAsDataURL(file);
  }
};

// 导航方法 - 通过 emit 通知父组件切换组件
const navigateTo = (route) => {
  console.log('导航到:', route);
  // 通过 emit 通知父组件切换组件
  emit('navigate', route);
};

// 加载村庄信息
const loadVillageInfo = async () => {
  const villageId = userStore.user?.villageId;
  
  if (!villageId) {
    console.warn('用户未绑定村庄');
    return;
  }
  
  try {
    loading.value = true;
    console.log('开始加载村庄信息, villageId:', villageId);
    
    const response = await villageInfoAPI.getVillageById(villageId);
    console.log('村庄信息API响应:', response);
    console.log('响应类型:', typeof response);
    console.log('响应内容:', JSON.stringify(response, null, 2));
    
    // 处理不同的响应格式
    // 1. 如果响应是 ApiResponse 格式：{ code: 200, data: {...} }
    // 2. 如果响应直接是 VillageInfo 对象（ResponseEntity直接返回）
    let data = null;
    
    if (!response) {
      console.error('响应为空');
      return;
    }
    
    // 检查是否是 ApiResponse 格式
    if (response.code !== undefined) {
      // ApiResponse 格式：{ code: 200, data: {...}, message: '...' }
      if (response.code === 200 && response.data) {
        data = response.data;
        console.log('使用 ApiResponse 格式，提取 data:', data);
      } else {
        console.error('获取村庄信息失败:', response.message || '未知错误', 'code:', response.code);
        return;
      }
    } else if (response.villageName || response.id || response.village_name) {
      // 直接是 VillageInfo 对象（可能是 ResponseEntity 直接返回）
      data = response;
      console.log('使用直接 VillageInfo 对象格式:', data);
    } else {
      console.error('未知的响应格式:', response);
      console.error('响应键:', Object.keys(response));
      return;
    }
    
    if (!data) {
      console.error('无法解析村庄数据，data 为空');
      return;
    }
    
    console.log('解析后的村庄数据:', data);
    
    // 更新村庄信息（根据数据库表结构映射）
    // area 单位：平方公里 -> 亩（1平方公里 = 1500亩）
    // annual_income 单位：元 -> 万元
    const areaInMu = data.area ? parseFloat(data.area) * 1500 : 0; // 平方公里转亩
    const incomeInWan = data.annualIncome ? parseFloat(data.annualIncome) / 10000 : 0; // 元转万元
    
    villageProfile.value = {
      name: data.villageName || '未知村庄',
      location: data.location || '位置信息未填写',
      tags: data.specialtyProducts ? data.specialtyProducts.split(',').filter(t => t.trim()).slice(0, 3) : [], // 最多显示3个标签
      description: data.description || data.remark || '暂无村庄描述信息',
      population: data.population || 0,
      households: data.householdCount || 0,
      area: Math.round(areaInMu), // 面积（亩），四舍五入
      income: parseFloat(incomeInWan.toFixed(1)) // 集体收入（万元），保留1位小数
    };
    
    // 如果有图片URL，加载图片
    if (data.imageUrl) {
      villageImage.value = data.imageUrl;
    }
    
    console.log('村庄信息加载成功:', villageProfile.value);
  } catch (error) {
    console.error('加载村庄信息失败:', error);
    console.error('错误详情:', error.response || error.message);
  } finally {
    loading.value = false;
  }
};

// 加载村庄图片
const loadVillageImage = () => {
  // 如果村庄信息中有图片URL，使用它
  // 否则使用默认图片或保持为空
  if (!villageImage.value) {
    // 可以从后端API加载村庄图片
    // villageImage.value = '/images/village-aerial.jpg';
  }
};

// 生命周期钩子
onMounted(async () => {
  console.log('村级管理首页组件已挂载');
  console.log('用户信息:', userStore.user);
  console.log('村庄ID:', userStore.user?.villageId);
  console.log('是否有村庄绑定:', hasVillage.value);
  
  // 如果有村庄绑定，加载村庄信息
  if (hasVillage.value) {
    console.log('开始加载村庄信息...');
    await loadVillageInfo();
  } else {
    console.warn('用户未绑定村庄，显示提示信息');
    // 即使没有村庄绑定，也尝试从用户信息中获取村庄名称（如果有的话）
    if (userStore.user?.village) {
      villageProfile.value.name = userStore.user.village;
    }
  }
  
  // 加载村庄图片
  loadVillageImage();
});
</script>

<style scoped>
/* 全局样式 */
.village-management-home {
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;
  color: #333;
  background-color: #f5f7fa;
  padding: 20px;
  margin-left: 0;
  min-height: 100vh;
}

.main-content {
  max-width: 1200px;
  margin: 0 auto;
}

/* 欢迎横幅 */
.welcome-banner {
  background: linear-gradient(135deg, #0e5bae 0%, #1976d2 100%);
  border-radius: 12px;
  padding: 30px;
  color: white;
  margin-bottom: 30px;
  box-shadow: 0 4px 20px rgba(14, 91, 174, 0.2);
}

.banner-content {
  text-align: center;
}

.banner-title {
  font-size: 28px;
  font-weight: bold;
  margin: 0 0 10px 0;
}

.banner-subtitle {
  font-size: 16px;
  opacity: 0.9;
  margin: 0;
}

.weather {
  margin-left: 15px;
  padding: 4px 10px;
  background-color: rgba(255, 255, 255, 0.2);
  border-radius: 20px;
}

/* 村庄信息展示区域 */
.village-info-section {
  background-color: white;
  border-radius: 12px;
  padding: 30px;
  margin-bottom: 30px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
}

.village-info-container {
  display: flex;
  gap: 30px;
  align-items: flex-start;
}

/* 左侧：村庄图片上传区域 */
.village-image-section {
  flex: 0 0 300px;
}

.image-upload-area {
  width: 100%;
  height: 200px;
  border: 2px dashed #d9d9d9;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: all 0.3s ease;
  position: relative;
  overflow: hidden;
}

.image-upload-area:hover {
  border-color: #1890ff;
  background-color: #f0f7ff;
}

.image-upload-area.has-image {
  border: 2px solid #1890ff;
  padding: 0;
}

.upload-placeholder {
  text-align: center;
  color: #999;
}

.upload-icon {
  font-size: 48px;
  margin-bottom: 10px;
}

.upload-text {
  font-size: 16px;
  font-weight: 500;
  margin-bottom: 5px;
}

.upload-hint {
  font-size: 12px;
  color: #ccc;
}

.image-preview {
  width: 100%;
  height: 100%;
  position: relative;
}

.image-preview img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  border-radius: 6px;
}

.image-overlay {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  opacity: 0;
  transition: opacity 0.3s ease;
}

.image-upload-area:hover .image-overlay {
  opacity: 1;
}

.change-image-btn {
  padding: 8px 16px;
  background-color: white;
  color: #1890ff;
  border: 1px solid #1890ff;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
  transition: all 0.3s ease;
}

.change-image-btn:hover {
  background-color: #1890ff;
  color: white;
}

/* 右侧：村庄文字介绍 */
.village-description-section {
  flex: 1;
}

.description-header {
  margin-bottom: 20px;
}

.village-name {
  font-size: 24px;
  font-weight: bold;
  margin: 0 0 10px 0;
  color: #333;
}

.village-location {
  display: flex;
  align-items: center;
  font-size: 14px;
  color: #666;
  margin: 0 0 15px 0;
}

.location-icon {
  margin-right: 5px;
}

.village-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.tag {
  padding: 4px 10px;
  background-color: #e6f7ff;
  color: #1890ff;
  border-radius: 4px;
  font-size: 12px;
}

.description-content {
  margin-bottom: 20px;
  line-height: 1.6;
  color: #333;
  font-size: 14px;
}

.key-stats {
  display: flex;
  justify-content: space-between;
  background-color: #f9f9f9;
  border-radius: 8px;
  padding: 20px;
}

.stat-item {
  text-align: center;
  flex: 1;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  color: #0e5bae;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 12px;
  color: #666;
}

/* 功能区域 */
.functions-section {
  background-color: white;
  border-radius: 12px;
  padding: 30px;
  margin-bottom: 30px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
}

.section-header {
  margin-bottom: 30px;
}

.section-title {
  font-size: 20px;
  font-weight: bold;
  color: #333;
  margin: 0;
  position: relative;
  padding-left: 15px;
}

.section-title::before {
  content: "";
  position: absolute;
  left: 0;
  top: 50%;
  transform: translateY(-50%);
  width: 5px;
  height: 20px;
  background-color: #0e5bae;
  border-radius: 2px;
}

.functions-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.function-item {
  display: flex;
  align-items: center;
  padding: 20px;
  background-color: #f9f9f9;
  border-radius: 8px;
  cursor: pointer;
  transition: all 0.3s ease;
  position: relative;
  border: 1px solid #e0e0e0;
}

.function-item:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
  background-color: #f0f7ff;
  border-color: #1890ff;
}

.function-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  background-color: #e6f7ff;
  display: flex;
  justify-content: center;
  align-items: center;
  margin-right: 15px;
  transition: all 0.3s ease;
  flex-shrink: 0;
}

.function-item:hover .function-icon {
  background-color: #1890ff;
  color: white;
}

/* 功能图标样式 */
.icon-farmer .icon-inner::before {
  content: "👨‍🌾";
  font-size: 24px;
}

.icon-party .icon-inner::before {
  content: "🏛️";
  font-size: 24px;
}

.icon-veteran .icon-inner::before {
  content: "🎖️";
  font-size: 24px;
}

.icon-special .icon-inner::before {
  content: "🤝";
  font-size: 24px;
}

.icon-asset .icon-inner::before {
  content: "🏢";
  font-size: 24px;
}

.icon-fee .icon-inner::before {
  content: "💰";
  font-size: 24px;
}

.icon-todo .icon-inner::before {
  content: "📋";
  font-size: 24px;
}

.icon-dashboard .icon-inner::before {
  content: "📊";
  font-size: 24px;
}

.function-content {
  flex: 1;
}

.function-name {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 5px;
  color: #333;
}

.function-desc {
  font-size: 12px;
  color: #666;
  line-height: 1.4;
}

.function-badge {
  position: absolute;
  top: 10px;
  right: 10px;
  background-color: #f5222d;
  color: white;
  font-size: 12px;
  min-width: 18px;
  height: 18px;
  border-radius: 9px;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 0 5px;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .village-info-container {
    flex-direction: column;
  }
  
  .village-image-section {
    flex: none;
    width: 100%;
    max-width: 400px;
    margin: 0 auto;
  }
  
  .functions-grid {
    grid-template-columns: repeat(3, 1fr);
  }
}

@media (max-width: 768px) {
  .functions-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .key-stats {
    flex-direction: column;
    gap: 15px;
  }
  
  .stat-item {
    flex: none;
  }
}

@media (max-width: 480px) {
  .functions-grid {
    grid-template-columns: 1fr;
  }
  
  .village-management-home {
    padding: 10px;
  }
  
  .welcome-banner,
  .village-info-section,
  .functions-section {
    padding: 20px;
  }
}

/* 未绑定村庄提示样式 */
.no-village-tip {
  background-color: white;
  border-radius: 12px;
  padding: 60px 30px;
  margin-bottom: 30px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
  text-align: center;
}

.tip-content {
  max-width: 500px;
  margin: 0 auto;
}

.tip-icon {
  font-size: 64px;
  margin-bottom: 20px;
}

.tip-title {
  font-size: 24px;
  font-weight: bold;
  color: #333;
  margin: 0 0 15px 0;
}

.tip-message {
  font-size: 16px;
  color: #666;
  margin: 0 0 10px 0;
  line-height: 1.6;
}

.tip-action {
  font-size: 14px;
  color: #999;
  margin: 0 0 30px 0;
  line-height: 1.6;
}

.tip-contact {
  margin-top: 30px;
  padding-top: 30px;
  border-top: 1px solid #eee;
}

.tip-contact p {
  margin: 5px 0;
  font-size: 14px;
  color: #666;
}

.contact-info {
  font-size: 16px;
  font-weight: 600;
  color: #1a4f9c !important;
  margin-top: 10px !important;
}
</style>