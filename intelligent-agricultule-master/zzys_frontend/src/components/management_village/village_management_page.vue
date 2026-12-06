<template>
  <div class="dashboard-page">
    <!-- 顶部导航栏 -->
    <header class="top-header">
      <div class="logo-container" @click="navigateTo('home')">
        <div class="logo-icon">
          <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg" class="logo-svg">
            <path d="M12 2L2 7L12 12L22 7L12 2Z" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
            <path d="M2 17L12 22L22 17" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
            <path d="M2 12L12 17L22 12" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
          </svg>
        </div>
        <h1 class="system-title">{{ villageName || '村级管理' }}管理平台</h1>
      </div>
      <div class="header-right">
        <div class="notification" @click="showNotifications = !showNotifications">
          <i class="iconfont icon-bell notification-icon"></i>
          <span v-if="unreadNotifications > 0" class="notification-badge">{{ unreadNotifications }}</span>
          
          <!-- 通知下拉面板 -->
          <div v-if="showNotifications" class="notification-panel">
            <div class="notification-header">
              <h3>消息通知</h3>
              <button class="read-all-btn" @click="markAllAsRead">全部已读</button>
            </div>
            <div class="notification-list">
              <div v-for="(notification, index) in notifications" :key="notification.id || index" 
                   class="notification-item" :class="{ 'unread': !notification.read }"
                   @click="handleNotificationClick(notification)">
                <div class="notification-content">
                  <div class="notification-title">{{ notification.title }}</div>
                  <div class="notification-message">{{ notification.message }}</div>
                </div>
                <div class="notification-time">{{ notification.time }}</div>
              </div>
              <div v-if="notifications.length === 0" class="empty-notification">
                暂无通知
              </div>
            </div>
            <div class="notification-footer">
              <button class="view-all-btn" @click="viewAllNotifications">查看全部</button>
            </div>
          </div>
        </div>
        
        <div class="user-profile" @click="showUserMenu = !showUserMenu">
          <div class="avatar">
            <img :src="currentUser.avatar" alt="用户头像" />
          </div>
          <span class="username">{{ currentUser.name }}</span>
          <i class="iconfont icon-down dropdown-icon"></i>
          
          <!-- 用户菜单下拉面板 -->
          <div v-if="showUserMenu" class="user-menu">
            <div class="menu-item" @click="navigateTo('profile')">
              <i class="iconfont icon-user menu-icon"></i>
              <span>个人信息</span>
            </div>
            <div class="menu-item" @click="navigateTo('tasks')">
              <i class="iconfont icon-file-text menu-icon"></i>
              <span>待办事项</span>
            </div>
            <div class="menu-item" @click="navigateTo('settings')">
              <i class="iconfont icon-setting menu-icon"></i>
              <span>系统设置</span>
            </div>
            <div class="menu-item" @click="logout">
              <i class="iconfont icon-export menu-icon"></i>
              <span>退出登录</span>
            </div>
          </div>
        </div>
      </div>
    </header>
    
    <div class="main-container">
      <!-- 侧边导航栏 -->
      <aside class="sidebar" :class="{ 'collapsed': sidebarCollapsed }">
        <div class="sidebar-toggle" @click="toggleSidebar">
          <i class="iconfont toggle-icon" :class="sidebarCollapsed ? 'icon-right' : 'icon-left'"></i>
        </div>
        
        <nav class="nav-menu">
          <div v-for="(item, index) in menuItems" :key="index" 
               class="nav-item" :class="{ 'active': activeMenu === item.key }">
            <div class="nav-link" @click="navigateTo(item.key)">
              <i class="iconfont nav-icon" :class="item.icon"></i>
              <span v-if="!sidebarCollapsed" class="nav-text">{{ item.label }}</span>
            </div>
            
            <div v-if="item.children && !sidebarCollapsed && activeMenu === item.key" class="sub-menu">
              <div v-for="(subItem, subIndex) in item.children" :key="subIndex"
                   class="sub-nav-item" :class="{ 'active': activeSubMenu === subItem.key }"
                   @click.stop="navigateTo(subItem.key)">
                <i class="iconfont sub-nav-icon" :class="subItem.icon"></i>
                <span class="sub-nav-text">{{ subItem.label }}</span>
              </div>
            </div>
          </div>
        </nav>
      </aside>
      
      <!-- 主内容区 -->
      <main class="main-content">
        <!-- 动态组件加载区域 -->
        <!-- 首页内容 -->
        <div v-if="currentComponent === 'HomePage'">
          <component :is="VillageHomePage" :villageName="villageName" :villageInfo="villageInfo" @navigate="handleHomePageNavigate"/>
        </div>
        <!-- 其他组件 -->
        <component :is="currentComponentInstance" v-else-if="currentComponent !== 'HomePage'" />


        <div v-if="currentComponent === 'PartyList'">
          <PartyList :villageName="villageName" :villageInfo="villageInfo"/>
        </div>

        <div v-if="currentComponent === 'PartyActivity'">
          <PartyActivity :villageName="villageName" :villageInfo="villageInfo"/>
        </div>

        <div v-if="currentComponent === 'PartyDues'">
          <PartyDues :villageName="villageName" :villageInfo="villageInfo"/>
        </div>

        <div v-if="currentComponent === 'VeteranList'">
          <VeteranList :villageName="villageName" :villageInfo="villageInfo"/>
        </div>

        <div v-if="currentComponent === 'VeteranEmployment'">
          <VeteranEmployment :villageName="villageName" :villageInfo="villageInfo"/>
        </div>

        <div v-if="currentComponent === 'AssetHouse'">
          <AssetHouse :villageName="villageName" :villageInfo="villageInfo"/>
        </div>

        <div v-if="currentComponent === 'AssetEnterprise'">
          <AssetEnterprise :villageName="villageName" :villageInfo="villageInfo"/>
        </div>

        <div v-if="currentComponent === 'AssetVehicle'">
          <AssetVehicle :villageName="villageName" :villageInfo="villageInfo"/>
        </div>

        <div v-if="currentComponent === 'AssetFarm'">
          <AssetFarm :villageName="villageName" :villageInfo="villageInfo"/>
        </div>

        <div v-if="currentComponent === 'SpecialChild'">
          <SpecialChild :villageName="villageName" :villageInfo="villageInfo"/>
        </div>

        <div v-if="currentComponent === 'SpecialOld'">
          <SpecialOld :villageName="villageName" :villageInfo="villageInfo"/>
        </div>

        <div v-if="currentComponent === 'SpecialDisability'">
          <SpecialDisability :villageName="villageName" :villageInfo="villageInfo"/>
        </div>

        <div v-if="currentComponent === 'Tasks'">
          <Tasks :villageName="villageName" :villageInfo="villageInfo"/>
        </div>

        <div v-if="currentComponent === 'Dashboard'">
          <Dashboard :villageName="villageName" :villageInfo="villageInfo"/>
        </div>

        <div v-if="currentComponent === 'FeeWater'">
          <FeeWater :villageName="villageName" :villageInfo="villageInfo"/>
        </div>

        <div v-if="currentComponent === 'FeeLandContract'">
          <FeeLandContract :villageName="villageName" :villageInfo="villageInfo"/>
        </div>

        <div v-if="currentComponent === 'FeeLandIrrigation'">
          <FeeLandIrrigation :villageName="villageName" :villageInfo="villageInfo"/>
        </div>

        <div v-if="currentComponent === 'FeeSanitary'">
          <FeeSanitary :villageName="villageName" :villageInfo="villageInfo"/>
        </div>

        <div v-if="currentComponent === 'FeeHeating'">
          <FeeHeating :villageName="villageName" :villageInfo="villageInfo"/>
        </div>

        <div v-if="currentComponent === 'FeeMedical'">
          <FeeMedical :villageName="villageName" :villageInfo="villageInfo"/>
        </div>

        <div v-if="currentComponent === 'Family'">
          <FamilyManagement :villageName="villageName" :villageInfo="villageInfo"/>
        </div>
        
        <div v-if="currentComponent === 'Famer'">
          <FarmerManagement :villageName="villageName" :villageInfo="villageInfo"/>
        </div>
        
        <div v-if="currentComponent === 'Field'">
          <FieldManagement :villageName="villageName" :villageInfo="villageInfo"/>
        </div>
        
        <div v-if="currentComponent === 'HouseholdManagement'">
          <component :is="HouseholdManagement" />
        </div>

        <div v-if="currentComponent === 'InformationSearch'">
          <InformationSearch :villageName="villageName" :villageInfo="villageInfo"/>
        </div>
        
      </main>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, markRaw, defineAsyncComponent, onMounted, onUnmounted, shallowRef } from 'vue';
import { useRouter } from 'vue-router';
import FamilyManagement from './function/FamilyManagement.vue';
import FarmerManagement from './function/FarmerManagement.vue';
import FieldManagement from './function/FieldManagement.vue';

const VillageHomePage = markRaw(defineAsyncComponent(() => import('./function/HomePage.vue')));


const PartyList = markRaw(defineAsyncComponent(() => import('./function/PartyList.vue')));
const PartyActivity = markRaw(defineAsyncComponent(() => import('./function/PartyActivity.vue')));
const PartyDues = markRaw(defineAsyncComponent(() => import('./function/PartyDues.vue')));

const VeteranList = markRaw(defineAsyncComponent(() => import('./function/VeteranList.vue')));
const VeteranEmployment = markRaw(defineAsyncComponent(() => import('./function/VeteranEmployment.vue')));

const AssetHouse = markRaw(defineAsyncComponent(() => import('./function/AssetHouse.vue')));
const AssetEnterprise = markRaw(defineAsyncComponent(() => import('./function/AssetEnterprise.vue')));
const AssetVehicle = markRaw(defineAsyncComponent(() => import('./function/AssetVehicle.vue')));
const AssetFarm = markRaw(defineAsyncComponent(() => import('./function/AssetFarm.vue')));

const SpecialChild = markRaw(defineAsyncComponent(() => import('./function/SpecialChild.vue')));
const SpecialOld = markRaw(defineAsyncComponent(() => import('./function/SpecialOld.vue')));
const SpecialDisability = markRaw(defineAsyncComponent(() => import('./function/SpecialDisability.vue')));

const FeeWater = markRaw(defineAsyncComponent(() => import('./function/FeeWater.vue')));
const FeeLandContract = markRaw(defineAsyncComponent(() => import('./function/FeeLandContract.vue')));
const FeeLandIrrigation = markRaw(defineAsyncComponent(() => import('./function/FeeLandIrrigation.vue')));
const FeeSanitary = markRaw(defineAsyncComponent(() => import('./function/FeeSanitary.vue')));
const FeeHeating = markRaw(defineAsyncComponent(() => import('./function/FeeHeating.vue')));
const FeeMedical = markRaw(defineAsyncComponent(() => import('./function/FeeMedical.vue')));

const Tasks = markRaw(defineAsyncComponent(() => import('./function/TasksPage.vue')));
const Dashboard = markRaw(defineAsyncComponent(() => import('./function/DashboardPage.vue')));
const ApiExample = markRaw(defineAsyncComponent(() => import('./function/ApiExample.vue')));

const Family = markRaw(defineAsyncComponent(() => import('./function/FamilyManagement.vue')));
const Famer = markRaw(defineAsyncComponent(() => import('./function/FarmerManagement.vue')));
const Field = markRaw(defineAsyncComponent(() => import('./function/FieldManagement.vue')));
const HouseholdManagement = markRaw(defineAsyncComponent(() => import('./function/HouseholdManagement.vue')));
const InformationSearch = markRaw(defineAsyncComponent(() => import('./function/InformationSearch.vue')));

const componentInstances = {
  'HomePage': shallowRef(VillageHomePage),
  
 
  'PartyList': shallowRef(PartyList),
  'PartyActivity': shallowRef(PartyActivity),
  'PartyDues': shallowRef(PartyDues),

  'VeteranList': shallowRef(VeteranList),
  'VeteranEmployment': shallowRef(VeteranEmployment),

  'AssetHouse': shallowRef(AssetHouse),
  'AssetEnterprise': shallowRef(AssetEnterprise),
  'AssetVehicle': shallowRef(AssetVehicle),
  'AssetFarm': shallowRef(AssetFarm),

  'SpecialChild': shallowRef(SpecialChild),
  'SpecialOld': shallowRef(SpecialOld),
  'SpecialDisability': shallowRef(SpecialDisability),

  'FeeWater': shallowRef(FeeWater),
  'FeeLandContract': shallowRef(FeeLandContract),
  'FeeLandIrrigation': shallowRef(FeeLandIrrigation),
  'FeeSanitary': shallowRef(FeeSanitary),
  'FeeHeating': shallowRef(FeeHeating),
  'FeeMedical': shallowRef(FeeMedical),

  'Tasks': shallowRef(Tasks),
  'Dashboard': shallowRef(Dashboard),
  'ApiExample': shallowRef(ApiExample),
  'Family' : shallowRef(Family),
  'Famer' : shallowRef(Famer),
  'Field' : shallowRef(Field),
  'HouseholdManagement': shallowRef(HouseholdManagement),
  'InformationSearch': shallowRef(InformationSearch)
};

// 从用户信息绑定村庄名称
import { useUserStore } from '@/store/user';
import { useNotificationStore } from '@/store/notification';

const router = useRouter();
const userStore = useUserStore();
const notificationStore = useNotificationStore();

const villageName = ref(userStore.user?.village || '');
const villageInfo = ref({
  id: userStore.user?.villageId || 1001,
  name: userStore.user?.village || '示例村庄',
  code: userStore.user?.villageCode || 'V001',
  address: '示例地址',
  population: 1000,
  area: 500
});

// 当前用户信息（从store获取）
const currentUser = ref({
  name: userStore.user?.realName || '用户',
  avatar: '/avatar.png',
  role: userStore.user?.role || 'USER'
});

// 侧边栏状态
const sidebarCollapsed = ref(false);
const activeMenu = ref('home');
const activeSubMenu = ref('');

// 通知和用户菜单状态
const showNotifications = ref(false);
const showUserMenu = ref(false);

// 菜单项配置
const menuItems = ref([
  { key: 'home', label: '首页', icon: 'icon-home' },
  { key: 'household-management', label: '人口管理', icon: 'icon-idcard' },
  {
    key: '3F',
    label: '三农管理',
    icon: 'icon-appstore',
    children: [
      { key: 'family-management', label: '家庭信息管理', icon: 'icon-contacts' },
      { key: 'famer-management', label: '农民信息管理', icon: 'icon-user' },
      { key: 'field-management', label: '农田信息管理', icon: 'icon-environment' }
    ]
  },
  { 
    key: 'party', 
    label: '党员管理', 
    icon: 'icon-flag',
    children: [
      { key: 'party-list', label: '党员名册', icon: 'icon-solution' },
      { key: 'party-activity', label: '组织活动', icon: 'icon-calendar' },
      { key: 'party-dues', label: '党费管理', icon: 'icon-account-book' }
    ]
  },
  { 
    key: 'veterans', 
    label: '退役军人管理', 
    icon: 'icon-safety-certificate',
    children: [
      { key: 'veteran-list', label: '人员名册', icon: 'icon-idcard' },
      { key: 'veteran-employment', label: '就业帮扶', icon: 'icon-project' }
    ]
  },
  {
    key: 'special',
    label: '特殊人群',
    icon: 'icon-heart',
    children: [
      { key: 'special-child', label: '留守儿童', icon: 'icon-smile' },
      { key: 'special-old', label: '孤寡老人', icon: 'icon-user' },
      { key: 'special-disability', label: '残疾人士', icon: 'icon-medicine-box' }
    ]
  },
  { 
    key: 'assets', 
    label: '资产管理', 
    icon: 'icon-bank',
    children: [
      { key: 'asset-house', label: '房屋登记', icon: 'icon-home' },
      { key: 'asset-enterprise', label: '企业登记', icon: 'icon-shop' },
      { key: 'asset-vehicle', label: '车辆登记', icon: 'icon-car' },
      { key: 'asset-farm', label: '养殖登记', icon: 'icon-gift' }
    ]
  },
  { 
    key: 'fee-management', 
    label: '资费管理', 
    icon: 'icon-wallet',
    children: [
      { key: 'fee-water', label: '水费缴纳', icon: 'icon-cloud' },
      { key: 'fee-land-contract', label: '承包土地缴费', icon: 'icon-file-text' },
      { key: 'fee-land-irrigation', label: '灌溉土地缴费', icon: 'icon-thunderbolt' },
      { key: 'fee-sanitation', label: '卫生费缴费', icon: 'icon-safety' },
      { key: 'fee-heating', label: '取暖费缴费', icon: 'icon-fire' },
      { key: 'fee-medical', label: '医保缴费', icon: 'icon-medicine-box' }
    ]
  },
  { key: 'information-search', label: '信息检索', icon: 'icon-search' },
  { key: 'tasks', label: '待办事项', icon: 'icon-file-done' },
  { key: 'dashboard', label: '数据看板', icon: 'icon-dashboard' },
  { key: 'api-example', label: 'API接口示例', icon: 'icon-api' }
]);

// 通知数据（从 store 获取）
const notifications = computed(() => notificationStore.allNotifications);

// 未读通知数量（从 store 获取）
const unreadNotifications = computed(() => notificationStore.unreadCountValue);

// 初始化通知系统
onMounted(() => {
  notificationStore.init()
})

// 组件卸载时停止轮询
onUnmounted(() => {
  notificationStore.stopPolling()
})
  


// 当前显示的组件
const currentComponent = ref('HomePage');

// 当前组件实例
const currentComponentInstance = computed(() => {
  console.log('计算组件实例, currentComponent:', currentComponent.value);
  console.log('可用的组件实例:', Object.keys(componentInstances));
  const component = componentInstances[currentComponent.value];
  if (!component) {
    console.warn(`Component ${currentComponent.value} not found in componentInstances`);
    return null;
  }
  console.log('返回组件实例:', component);
  return component;
});

// 组件映射表
const componentMap = {
  'home': 'HomePage',
  'household-info': 'HouseholdInfo',
  'household-add': 'HouseholdAdd',
  'household-stats': 'HouseholdStats',
  'party-list': 'PartyList',
  'party-activity': 'PartyActivity',
  'party-dues': 'PartyDues',
  'veteran-list': 'VeteranList',
  'veteran-benefits': 'VeteranBenefits',
  'veteran-employment': 'VeteranEmployment',
  'asset-house': 'AssetHouse',
  'asset-enterprise': 'AssetEnterprise',
  'asset-vehicle': 'AssetVehicle',
  'asset-farm': 'AssetFarm',
  'special-child': 'SpecialChild',
  'special-old': 'SpecialOld',
  'special-disability': 'SpecialDisability',
  'fee-water': 'FeeWater',
  'fee-land-contract': 'FeeLandContract',
  'fee-land-irrigation': 'FeeLandIrrigation',
  'fee-sanitation': 'FeeSanitary',
  'fee-heating': 'FeeHeating',
  'fee-medical': 'FeeMedical',
  'tasks': 'Tasks',
  'dashboard': 'Dashboard',
  'family-management' : "Family",
  'famer-management' : "Famer",
  'field-management' : "Field",
  'household-management': 'HouseholdManagement',
  'information-search': 'InformationSearch'
};

// 方法
const toggleSidebar = () => {
  sidebarCollapsed.value = !sidebarCollapsed.value;
};

// 处理从 HomePage 组件发出的导航事件
const handleHomePageNavigate = (route) => {
  console.log('HomePage 导航请求:', route);
  navigateTo(route);
};

const navigateTo = (key) => {
  console.log('导航到:', key);
  
  // 处理特殊导航项
  if (key === 'profile') {
    // 跳转到个人信息页面
    showUserMenu.value = false;
    router.push('/profile');
    return;
  }
  
  if (key === 'settings') {
    // 系统设置（可以后续实现）
    showUserMenu.value = false;
    alert('系统设置功能开发中...');
    return;
  }
  
  // 检查是否是主菜单项
  const mainMenuItem = menuItems.value.find(item => item.key === key);
  if (mainMenuItem) {
    activeMenu.value = key;
    // 如果有子菜单，默认选中第一个子菜单
    if (mainMenuItem.children && mainMenuItem.children.length > 0) {
      activeSubMenu.value = mainMenuItem.children[0].key;
      // 加载第一个子菜单对应的组件
      const componentName = componentMap[mainMenuItem.children[0].key];
      console.log('子菜单组件名:', componentName, '组件实例:', componentInstances[componentName]);
      if (componentName && componentInstances[componentName]) {
        currentComponent.value = componentName;
      } else {
        console.warn(`Component ${componentName} not found for key ${mainMenuItem.children[0].key}`);
        currentComponent.value = 'HomePage'; // 默认回到首页
      }
    } else {
      activeSubMenu.value = '';
      // 加载主菜单对应的组件
      const componentName = componentMap[key];
      console.log('主菜单组件名:', componentName, '组件实例:', componentInstances[componentName]);
      if (componentName && componentInstances[componentName]) {
        currentComponent.value = componentName;
        console.log('设置 currentComponent 为:', componentName);
      } else {
        console.warn(`Component ${componentName} not found for key ${key}`);
        currentComponent.value = 'HomePage'; // 默认回到首页
      }
    }
  } else {
    // 查找是哪个主菜单下的子菜单
    for (const item of menuItems.value) {
      if (item.children) {
        const subItem = item.children.find(sub => sub.key === key);
        if (subItem) {
          activeMenu.value = item.key;
          activeSubMenu.value = key;
          // 加载子菜单对应的组件
          const componentName = componentMap[key];
          console.log('子菜单项组件名:', componentName, '组件实例:', componentInstances[componentName]);
          if (componentName && componentInstances[componentName]) {
            currentComponent.value = componentName;
          } else {
            console.warn(`Component ${componentName} not found for key ${key}`);
            currentComponent.value = 'HomePage'; // 默认回到首页
          }
          break;
        }
      }
    }
  }
  
  // 关闭用户菜单和通知面板
  showUserMenu.value = false;
  showNotifications.value = false;
  
  // 记录导航历史（可选）
  console.log(`导航到: ${key}, 加载组件: ${currentComponent.value}`);
};

const markAllAsRead = async () => {
  await notificationStore.markAllAsRead();
};

const viewAllNotifications = () => {
  console.log('查看全部通知');
  showNotifications.value = false;
};

// 处理通知点击
const handleNotificationClick = async (notification) => {
  // 如果未读，标记为已读
  if (!notification.read && notification.id) {
    await notificationStore.markAsRead(notification.id);
  }
  
  // 如果是任务通知，可以跳转到任务详情
  if (notification.type === 'task' && notification.relatedId) {
    // 切换到待办事项页面
    navigateTo('tasks');
    showNotifications.value = false;
  }
};

const logout = async () => {
  console.log('退出登录');
  showUserMenu.value = false;
  
  // 确认退出
  if (!confirm('确定要退出登录吗？')) {
    return;
  }
  
  try {
    // 调用登出API
    await userStore.logout();
    // 跳转到登录页
    router.push('/login');
  } catch (error) {
    console.error('登出失败:', error);
    // 即使登出失败，也清除本地状态并跳转到登录页
    try {
      await userStore.logout();
    } catch (e) {
      // 如果logout方法也失败，手动清除
      localStorage.removeItem('token');
      localStorage.removeItem('user');
    }
    router.push('/login');
  }
};


onMounted(() => {
  console.log('村级管理主页面加载完成');
  // 实际应用中这里可以调用API获取初始数据
  
  // 默认导航到首页
  navigateTo('home');
});
</script>

<style scoped>


/* 全局样式 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: "Microsoft YaHei", "Segoe UI", Tahoma, Geneva, Verdana, sans-serif;
  background-color: #f5f5f5;
  color: #333;
  line-height: 1.6;
}

/* 页面布局 */
.dashboard-page {
  display: flex;
  flex-direction: column;
  height: 100vh; /*  设置固定高度为视口高度 */
  overflow: hidden; /*  防止整个页面滚动 */
}

/* 顶部导航栏 */
.top-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
  height: 60px;
  background-color: #fff;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  position: relative;
  z-index: 100;
  flex-shrink: 0; /*  防止头部被压缩 */
}

.logo-container {
  display: flex;
  align-items: center;
  cursor: pointer;
  transition: opacity 0.3s;
}

.logo-container:hover {
  opacity: 0.8;
}

.logo-icon {
  width: 40px;
  height: 40px;
  margin-right: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #1a4f9c 0%, #2c6fc9 100%);
  border-radius: 8px;
  color: white;
  box-shadow: 0 2px 8px rgba(26, 79, 156, 0.3);
}

.logo-icon .iconfont {
  font-size: 24px;
}

.logo-svg {
  width: 24px;
  height: 24px;
  color: white;
}

.logo {
  width: 40px;
  height: 40px;
  margin-right: 10px;
}

.system-title {
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

.header-right {
  display: flex;
  align-items: center;
}

/* 通知样式 */
.notification {
  position: relative;
  margin-right: 20px;
  cursor: pointer;
}

.notification-icon {
  font-size: 20px;
  color: #333;
}

.notification-badge {
  position: absolute;
  top: -5px;
  right: -5px;
  background-color: #e74c3c;
  color: white;
  font-size: 12px;
  width: 18px;
  height: 18px;
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
}

.notification-panel {
  position: absolute;
  top: 40px;
  right: -10px;
  width: 300px;
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
  z-index: 1000;
}

.notification-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 15px;
  border-bottom: 1px solid #eee;
}

.notification-header h3 {
  font-size: 16px;
  margin: 0;
}

.read-all-btn {
  background: none;
  border: none;
  color: #3498db;
  cursor: pointer;
  font-size: 14px;
}

.notification-list {
  max-height: 300px;
  overflow-y: auto;
}

.notification-item {
  padding: 12px 15px;
  border-bottom: 1px solid #eee;
  cursor: pointer;
}

.notification-item:hover {
  background-color: #f9f9f9;
}

.notification-item.unread {
  background-color: #f0f7ff;
}

.notification-content {
  margin-bottom: 5px;
}

.notification-title {
  font-weight: 500;
  margin-bottom: 3px;
}

.notification-message {
  font-size: 14px;
  color: #666;
}

.notification-time {
  font-size: 12px;
  color: #999;
  text-align: right;
}

.empty-notification {
  padding: 20px;
  text-align: center;
  color: #999;
}

.notification-footer {
  padding: 10px 15px;
  text-align: center;
  border-top: 1px solid #eee;
}

.view-all-btn {
  background: none;
  border: none;
  color: #3498db;
  cursor: pointer;
  font-size: 14px;
}

/* 用户信息样式 */
.user-profile {
  display: flex;
  align-items: center;
  cursor: pointer;
  position: relative;
}

.avatar {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  overflow: hidden;
  margin-right: 10px;
}

.avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.username {
  font-size: 14px;
  margin-right: 5px;
}

.dropdown-icon {
  font-size: 12px;
  color: #999;
  transition: transform 0.3s;
}

.user-profile:hover .dropdown-icon {
  transform: rotate(180deg);
}

.user-menu {
  position: absolute;
  top: 45px;
  right: 0;
  width: 160px;
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
  z-index: 1000;
}

.menu-item {
  display: flex;
  align-items: center;
  padding: 12px 15px;
  cursor: pointer;
}

.menu-item:hover {
  background-color: #f5f5f5;
}

.menu-icon {
  margin-right: 10px;
  font-size: 16px;
  color: #666;
}

/* 主容器样式 */
.main-container {
  display: flex;
  flex: 1; /*  占据剩余空间 */
  overflow: hidden; /*  防止容器本身滚动 */
  height: calc(100vh - 60px); /*  设置高度为视口高度减去头部高度 */
}

/* 侧边栏样式 */
.sidebar {
  width: 220px;
  background-color: #2c64ae;
  color: white;
  transition: width 0.3s;
  position: relative;
  z-index: 90;
  flex-shrink: 0; /*  防止侧边栏被压缩 */
  overflow-y: auto; /*  允许侧边栏内容滚动 */
}

.sidebar.collapsed {
  width: 60px;
}

.sidebar-toggle {
  position: absolute;
  top: 10px;
  right: 10px;
  width: 24px;
  height: 24px;
  background-color: rgba(255, 255, 255, 0.1);
  border-radius: 4px;
  display: flex;
  justify-content: center;
  align-items: center;
  cursor: pointer;
}

.toggle-icon {
  color: rgba(255, 255, 255, 0.9);
  font-size: 16px;
}

.nav-menu {
  padding: 20px 0;
}

.nav-item {
  margin-bottom: 5px;
}

.nav-link {
  display: flex;
  align-items: center;
  padding: 12px 15px;
  cursor: pointer;
  transition: background-color 0.3s;
}

.nav-link:hover {
  background-color: rgba(255, 255, 255, 0.1);
}

.nav-item.active .nav-link {
  background-color: rgba(255, 255, 255, 0.2);
}

.nav-icon {
  margin-right: 10px;
  font-size: 18px;
  width: 20px;
  text-align: center;
  color: rgba(255, 255, 255, 0.9);
}

.sub-menu {
  padding-left: 20px;
  margin-top: 5px;
}

.sub-nav-item {
  display: flex;
  align-items: center;
  padding: 8px 15px;
  cursor: pointer;
  transition: background-color 0.3s;
  font-size: 14px;
}

.sub-nav-item:hover {
  background-color: rgba(255, 255, 255, 0.1);
}

.sub-nav-item.active {
  background-color: rgba(255, 255, 255, 0.15);
}

.sub-nav-icon {
  margin-right: 8px;
  font-size: 14px;
  width: 16px;
  text-align: center;
  color: rgba(255, 255, 255, 0.8);
}

/* 主内容区样式 */
.main-content {
  flex: 1;
  padding: 20px;
  overflow-y: auto; /*  确保内容区可以滚动 */
  overflow-x: hidden; /*  防止横向滚动 */
  height: 100%; /*  设置高度为100% */
  background-color: #f5f5f5; /*  添加背景色 */
}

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

.date-display {
  font-size: 14px;
  color: #666;
}

/* 村庄信息卡片样式 */
.village-info-card {
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
  margin-bottom: 20px;
  overflow: hidden;
}

.village-info-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px;
  border-bottom: 1px solid #eee;
  background-color: #f8f9fa;
}

.village-info-title {
  font-size: 16px;
  margin: 0;
  color: #2c3e50;
}

.village-info-actions {
  display: flex;
  gap: 10px;
}

.edit-btn {
  display: flex;
  align-items: center;
  gap: 5px;
  background: none;
  border: 1px solid #3498db;
  color: #3498db;
  padding: 5px 10px;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.edit-btn:hover {
  background-color: #3498db;
  color: white;
}

.village-info-body {
  padding: 15px;
}

.village-info-row {
  display: flex;
  flex-wrap: wrap;
  gap: 20px;
  margin-bottom: 15px;
}

.village-info-item {
  flex: 1;
  min-width: 200px;
}

.info-label {
  font-size: 14px;
  color: #666;
  margin-bottom: 5px;
}

.info-value {
  font-size: 16px;
  font-weight: 500;
}

.village-description {
  margin-top: 15px;
}

.description-label {
  font-size: 14px;
  color: #666;
  margin-bottom: 5px;
}

.description-content {
  font-size: 14px;
  line-height: 1.6;
  color: #333;
}

/* 统计信息看板样式 */
.stats-dashboard {
  margin-bottom: 20px;
}

.stats-row {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
}

.stats-card {
  flex: 1;
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
  overflow: hidden;
}

.stats-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px;
  border-bottom: 1px solid #eee;
}

.stats-title {
  font-size: 16px;
  margin: 0;
}

.refresh-btn {
  background: none;
  border: none;
  cursor: pointer;
  color: #999;
}

.refresh-btn:hover {
  color: #333;
}

.stats-body {
  padding: 15px;
}

.stats-value {
  font-size: 28px;
  font-weight: 600;
  margin-bottom: 15px;
  color: #333;
}

.stats-chart {
  margin-bottom: 15px;
}

.chart-container {
  height: 20px;
  background-color: #f5f5f5;
  border-radius: 10px;
  overflow: hidden;
  display: flex;
  margin-bottom: 10px;
}

.chart-bar {
  height: 100%;
  transition: width 0.5s;
}

.chart-legend {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.legend-item {
  display: flex;
  align-items: center;
  font-size: 12px;
}

.legend-color {
  width: 12px;
  height: 12px;
  border-radius: 2px;
  margin-right: 5px;
}

.pie-chart {
  width: 120px;
  height: 120px;
  border-radius: 50%;
  position: relative;
  margin: 0 auto 15px;
}

.pie-segment {
  position: absolute;
  width: 100%;
  height: 100%;
  border-radius: 50%;
  top: 0;
  left: 0;
}

.stats-comparison {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.comparison-item {
  display: flex;
  flex-direction: column;
  gap: 5px;
}

.comparison-label {
  font-size: 14px;
  font-weight: 500;
}

.comparison-value {
  font-size: 18px;
  font-weight: 600;
}

.comparison-percentage {
  font-size: 14px;
  color: #666;
}

.progress-bar {
  height: 8px;
  background-color: #f5f5f5;
  border-radius: 4px;
  overflow: hidden;
}

.progress {
  height: 100%;
  transition: width 0.5s;
}

.task-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.task-item {
  display: flex;
  align-items: center;
  padding: 10px;
  background-color: #f9f9f9;
  border-radius: 6px;
}

.task-status {
  padding: 3px 6px;
  border-radius: 4px;
  font-size: 12px;
  margin-right: 10px;
}

.task-status.pending {
  background-color: #f39c12;
  color: white;
}

.task-status.processing {
  background-color: #3498db;
  color: white;
}

.task-status.approved {
  background-color: #2ecc71;
  color: white;
}

.task-status.rejected {
  background-color: #e74c3c;
  color: white;
}

.task-content {
  flex: 1;
}

.task-title {
  font-size: 14px;
  font-weight: 500;
}

.task-meta {
  font-size: 12px;
  color: #666;
}

.task-urgency {
  font-size: 12px;
  padding: 2px 6px;
  border-radius: 4px;
}

.task-urgency.紧急 {
  background-color: #ffebee;
  color: #e74c3c;
}

.task-urgency.一般 {
  background-color: #e3f2fd;
  color: #3498db;
}

.stats-footer {
  padding: 10px 15px;
  border-top: 1px solid #eee;
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

.detail-btn {
  background: none;
  border: 1px solid #3498db;
  color: #3498db;
  padding: 5px 10px;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.detail-btn:hover {
  background-color: #3498db;
  color: white;
}

/* 经济发展卡片样式 */
.economy-card {
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
  margin-bottom: 20px;
  overflow: hidden;
}

.economy-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px;
  border-bottom: 1px solid #eee;
}

.economy-title {
  font-size: 16px;
  margin: 0;
}

.economy-period select {
  padding: 5px 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.economy-body {
  padding: 15px;
}

.economy-summary {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
}

.summary-item {
  flex: 1;
  text-align: center;
  padding: 15px;
  background-color: #f8f9fa;
  border-radius: 8px;
}

.summary-value {
  font-size: 24px;
  font-weight: 600;
  margin-bottom: 5px;
}

.summary-label {
  font-size: 14px;
  color: #666;
  margin-bottom: 5px;
}

.summary-trend {
  font-size: 14px;
  font-weight: 500;
}

.summary-trend.up {
  color: #2ecc71;
}

.summary-trend.down {
  color: #e74c3c;
}

.economy-chart {
  margin-top: 20px;
}

.chart-title {
  font-size: 16px;
  margin-bottom: 15px;
  font-weight: 500;
}

.income-chart {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.income-bar {
  display: flex;
  align-items: center;
  gap: 10px;
}

.income-label {
  width: 100px;
  font-size: 14px;
}

.income-progress {
  flex: 1;
  height: 20px;
  background-color: #f5f5f5;
  border-radius: 10px;
  overflow: hidden;
}

.income-fill {
  height: 100%;
  transition: width 0.5s;
}

.income-value {
  width: 80px;
  text-align: right;
  font-size: 14px;
  font-weight: 500;
}

.economy-footer {
  padding: 10px 15px;
  border-top: 1px solid #eee;
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

/* 快捷操作区样式 */
.quick-actions {
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
  padding: 20px;
}

.section-title {
  font-size: 18px;
  margin-bottom: 15px;
}

.action-grid {
  display: grid;
  grid-template-columns: repeat(6, 1fr);
  gap: 15px;
}

.action-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 15px;
  border-radius: 8px;
  cursor: pointer;
  transition: transform 0.3s, box-shadow 0.3s;
}

.action-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.action-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  margin-bottom: 10px;
  color: white;
  font-size: 24px;
}

.action-label {
  font-size: 14px;
  text-align: center;
}

/* 响应式样式 */
@media (max-width: 1200px) {
  .action-grid {
    grid-template-columns: repeat(3, 1fr);
  }
}

@media (max-width: 992px) {
  .stats-row {
    flex-direction: column;
  }
  
  .action-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .economy-summary {
    flex-direction: column;
    gap: 10px;
  }
}

@media (max-width: 768px) {
  .sidebar {
    position: fixed;
    height: 100%;
    transform: translateX(-100%);
    transition: transform 0.3s;
    z-index: 1000;
  }
  
  .sidebar.active {
    transform: translateX(0);
  }
  
  .sidebar.collapsed {
    transform: translateX(-100%);
  }
  
  .village-info-row {
    flex-direction: column;
    gap: 10px;
  }
  
  .action-grid {
    grid-template-columns: 1fr;
  }
}
</style>
