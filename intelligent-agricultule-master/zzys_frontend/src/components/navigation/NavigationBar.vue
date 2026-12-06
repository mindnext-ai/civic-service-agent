<template>
  <div class="navigation-container">
    
    <!-- 顶部标题栏 -->
    <div class="nav-header">
      <div class="logo-container" @click="goToHomepage">
        <div class="logo-placeholder"></div>
        <h1 class="platform-title">下曲镇 智慧基层办公辅助平台</h1>
      </div>
      <div class="header-controls">
        <div class="search-box">
          <input type="text" placeholder="搜索..." class="search-input">
          <Search class="search-icon" />
        </div>
        <div class="user-controls">
          <Bell class="notification-icon" />
          <div class="user-avatar">
            <UserCircle class="user-icon" />
          </div>
          <span class="username">{{ userStore.getUserInfo?.realName || '用户' }}</span>
          <div class="user-dropdown" @click="toggleUserMenu">
            <ChevronDown class="dropdown-icon" />
            <div v-if="showUserMenu" class="dropdown-menu">
              <div class="dropdown-item" @click="goToProfile">
                <UserCircle class="dropdown-icon-small" />
                个人资料
              </div>
              <div class="dropdown-item" @click="handleLogout">
                <LogOut class="dropdown-icon-small" />
                退出登录
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 主导航区域 -->
    <div class="nav-main">
      <!-- 侧边导航栏 -->
      <div class="sidebar" :class="{ 'sidebar-collapsed': isCollapsed }">
        <div class="sidebar-toggle" @click="toggleSidebar">
          <PanelLeftClose v-if="!isCollapsed" />
          <PanelLeftOpen v-else />
        </div>

        <!-- 首页导航项 -->
        <div class="nav-section">
          <div class="nav-item" :class="{ active: currentPage === 'home' }" @click="navigateToPage('home')">
            <HomeIcon class="nav-icon" />
            <span class="nav-text" v-show="!isCollapsed">首页</span>
          </div>
        </div>

        <!-- 镇情概况 -->
        <div class="nav-section">
          <div class="nav-item" :class="{ active: townOverviewPages.includes(currentPage) }" @click="toggleSection('townOverview')">
            <Info class="nav-icon" />
            <span class="nav-text" v-show="!isCollapsed">镇情概况</span>
            <ChevronDown v-if="!isCollapsed" class="arrow-icon" :class="{ 'rotated': expandedSections.includes('townOverview') }" />
          </div>
          <div class="sub-menu" v-if="expandedSections.includes('townOverview') && !isCollapsed">
            <div 
              v-for="(item, index) in townOverview" 
              :key="index" 
              class="sub-item" 
              :class="{ active: currentPage === item.page }"
              @click="navigateToPage(item.page)"
            >
              <span class="sub-text">{{ item.name }}</span>
            </div>
          </div>
        </div>

        <!-- 机构设置 -->
        <div class="nav-section">
          <div class="nav-item" :class="{ active: organizationPages.includes(currentPage) }" @click="toggleSection('organization')">
            <Building class="nav-icon" />
            <span class="nav-text" v-show="!isCollapsed">机构设置</span>
            <ChevronDown v-if="!isCollapsed" class="arrow-icon" :class="{ 'rotated': expandedSections.includes('organization') }" />
          </div>
          <div class="sub-menu" v-if="expandedSections.includes('organization') && !isCollapsed">
            <div 
              v-for="(item, index) in organizationStructure" 
              :key="index" 
              class="sub-item" 
              :class="{ active: currentPage === item.page }"
              @click="navigateToPage(item.page)"
            >
              <span class="sub-text">{{ item.name }}</span>
            </div>
          </div>
        </div>

        <!-- 五办一站两中心 -->
        <div class="nav-section">
          <div class="nav-item" :class="{ active: departmentPages.includes(currentPage) || isRouteActive('/admin/files') }" @click="toggleSection('departments')">
            <LayoutGrid class="nav-icon" />
            <span class="nav-text" v-show="!isCollapsed">五办一站两中心</span>
            <ChevronDown v-if="!isCollapsed" class="arrow-icon" :class="{ 'rotated': expandedSections.includes('departments') }" />
          </div>
          <div class="sub-menu" v-if="expandedSections.includes('departments') && !isCollapsed">
            <!-- 总览页面 -->
            <div 
              class="sub-item" 
              :class="{ active: currentPage === 'departments-overview' }"
              @click="navigateToPage('departments-overview')"
            >
              <LayoutGrid class="sub-icon" />
              <span class="sub-text">部门总览</span>
            </div>
            <!-- 各个部门 -->
            <div 
              v-for="(dept, index) in departments" 
              :key="index" 
              class="sub-item" 
              :class="{ active: currentPage === dept.page }"
              @click="navigateToPage(dept.page)"
            >
              <component :is="getDepartmentIcon(dept.name)" class="sub-icon" />
              <span class="sub-text">{{ dept.name }}</span>
            </div>
            <!-- 文件管理 -->
            <div 
              class="sub-item" 
              :class="{ active: isRouteActive('/admin/files') }"
              @click="goToFileManagement"
            >
              <Folder class="sub-icon" />
              <span class="sub-text">文件管理</span>
            </div>
          </div>
        </div>

        <!-- 超级管理员：用户与权限管理（系统管理） -->
        <div class="nav-section" v-if="isSuperAdmin">
          <div class="nav-item" :class="{ active: adminPages.includes(currentRoute) || currentRoute.startsWith('/admin') }" @click="toggleSection('admin')">
            <Users class="nav-icon" />
            <span class="nav-text" v-show="!isCollapsed">系统管理</span>
            <ChevronDown v-if="!isCollapsed" class="arrow-icon" :class="{ 'rotated': expandedSections.includes('admin') }" />
          </div>
          <div class="sub-menu" v-if="expandedSections.includes('admin') && !isCollapsed">
            <div 
              class="sub-item" 
              :class="{ active: isRouteActive('/admin/users') }"
              @click="goToUserManagement"
            >
              <Users class="sub-icon" />
              <span class="sub-text">用户管理</span>
            </div>
            <div 
              class="sub-item" 
              :class="{ active: isRouteActive('/admin/news') }"
              @click="goToNewsManagement"
            >
              <FileText class="sub-icon" />
              <span class="sub-text">新闻管理</span>
            </div>
          </div>
        </div>
      </div>

      <!-- 内容区域 -->
      <div class="content-area">
        <!-- 面包屑导航 -->
        <div class="breadcrumb">
          <div class="breadcrumb-wrapper">
            <div 
              v-for="(item, index) in getBreadcrumbPath()" 
              :key="index"
              class="breadcrumb-segment"
            >
              <div v-if="index === 0" class="breadcrumb-home" @click="navigateToPage('home')">
                <HomeIcon class="home-icon" />
                <span class="home-text">{{ item.title }}</span>
              </div>
              <template v-else>
                <ChevronRight class="breadcrumb-separator" />
                <span
                  class="breadcrumb-item"
                  :class="{ active: index === getBreadcrumbPath().length - 1 }"
                  @click="handleBreadcrumbClick(item, index)"
                >
                  {{ item.title }}
                </span>
              </template>
            </div>
          </div>
        </div>

        <!-- 动态加载内容组件或基于路由的页面 -->
        <router-view v-if="renderRouterView" />
        <component v-else :is="currentComponent" @update-breadcrumb="updateBreadcrumb" @navigate="handleNavigate" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, defineAsyncComponent, nextTick } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/store/user'
import { 
  Home as HomeIcon, Search, Bell, ChevronDown, UserCircle, PanelLeftClose, PanelLeftOpen, 
  Building, LayoutGrid, Info,
  Award, BookOpen, Briefcase, FileText, Users, Shield, Activity, ChevronRight, LogOut, Folder
} from 'lucide-vue-next'

// 异步导入各个页面组件

// 首页
const HomePage = defineAsyncComponent(() => import('../views/HomePage.vue'))

// 镇村概述
const DashboardPage = defineAsyncComponent(() => import('../views/DashboardPage.vue'))
const PopulationPage = defineAsyncComponent(() => import('../views/PopulationPage.vue'))
const LandPage = defineAsyncComponent(() => import('../views/LandPage.vue'))
const TransportPage = defineAsyncComponent(() => import('../views/TransportPage.vue'))
const ResourcesPage = defineAsyncComponent(() => import('../views/ResourcesPage.vue'))
const FeaturesPage = defineAsyncComponent(() => import('../views/FeaturesPage.vue'))
const HonorsPage = defineAsyncComponent(() => import('../views/HonorsPage.vue'))

// 机构设置
const LeadershipPage = defineAsyncComponent(() => import('../views/FourMajorBodiesPage.vue'))
const StaffPage = defineAsyncComponent(() => import('../views/OfficesAndCentersPage.vue'))

// 五办一战两中心
const DepartmentsOverviewPage = defineAsyncComponent(() => import('../../components/management_town/DepartmentOverview.vue'))
const PartyOfficePage = defineAsyncComponent(() => import('../../components/management_town/party_build/PartyBuildingFunctionsPage.vue'))
const GovernmentOfficePage = defineAsyncComponent(() => import('../../components/management_town/party_politics/PartyGovernmentOfficePage.vue'))
const EconomicOfficePage = defineAsyncComponent(() => import('../../components/management_town/economic_development/EconomicDevelopmentOfficePage.vue'))
const SocialOfficePage = defineAsyncComponent(() => import('../../components/management_town/social_affairs/SocialAffairsOfficePage.vue'))
const LawOfficePage = defineAsyncComponent(() => import('../../components/management_town/law_enforcement/LawEnforcementOfficePage.vue'))
const ServiceCenterPage = defineAsyncComponent(() => import('../../components/management_town/service_center/ServiceCenterPage.vue'))
const PartyServiceCenterPage = defineAsyncComponent(() => import('../../components/management_town/party_service/PartyGroupServicePage.vue'))
const VeteranServicePage = defineAsyncComponent(() => import('../../components/management_town/veteran_service/VeteranServiceCenterPage.vue'))
// 已移除数据可视化与党建大屏

// 路由和用户状态
const router = useRouter()
const userStore = useUserStore()
// 当访问基于路由的页面（如 /admin/**、/profile等）时，使用 router-view 渲染
const renderRouterView = computed(() => {
  const path = router.currentRoute.value.path || ''
  return path.startsWith('/admin') || 
         path === '/profile' || 
         path === '/login' || 
         path === '/search' || 
         path === '/answer' || 
         path === '/management-village' ||
         path.startsWith('/department-intro')
})

// 是否超级管理员
const isSuperAdmin = computed(() => {
  const role = userStore.user?.role
  return role === 'SUPER_ADMIN' || role === 'ADMIN'
})

// 路由激活判断（用于高亮）
const isRouteActive = (path) => {
  return router.currentRoute.value.path === path
}

// 侧边栏折叠状态
const isCollapsed = ref(false)
const toggleSidebar = () => { 
  isCollapsed.value = !isCollapsed.value
}

// 用户菜单状态
const showUserMenu = ref(false)
const toggleUserMenu = () => {
  showUserMenu.value = !showUserMenu.value
}

// 当前页面
const currentPage = ref('home')

// 展开的导航部分
const expandedSections = ref([])

// 镇情概况页面配置
const townOverview = [
  { name: '情况综述',page: 'dashboard'},
  { name: '人口', page: 'population' },
  { name: '土地', page: 'land' },
  { name: '交通', page: 'transport' },
  { name: '自然人文资源', page: 'resources' },
  { name: '特色', page: 'features' },
  { name: '获得荣誉', page: 'honors' }
]

// 机构设置页面配置
const organizationStructure = [
  { name: '四大班子及职责', page: 'leadership' },
  { name: '五办一站两中心人员', page: 'staff' }
]

// 部门页面配置
const departments = [
  { name: '党建办', page: 'party-office' },
  { name: '党政办', page: 'government-office' },
  { name: '经济发展办', page: 'economic-office' },
  { name: '社会事务办', page: 'social-office' },
  { name: '行政执法办', page: 'law-office' },
  { name: '便民服务中心', page: 'service-center' },
  { name: '党群服务中心', page: 'party-service-center' },
  { name: '退役军人事务站', page: 'veteran-service' }
]

// 页面分组
const townOverviewPages = computed(() => townOverview.map(item => item.page))
const organizationPages = computed(() => organizationStructure.map(item => item.page))
const departmentPages = computed(() => ['departments-overview', ...departments.map(dept => dept.page)])
const adminPages = computed(() => ['/admin/users', '/admin/roles', '/admin/permissions', '/admin/news'])

// 当前路由
const currentRoute = computed(() => router.currentRoute.value.path)

// 首页跳转
const goToHomepage = () => {
  navigateToPage('home')
}

// 页面导航
const navigateToPage = (page) => {
  // 如果当前在路由渲染模式（如系统管理页面），需要先退出路由模式
  if (renderRouterView.value) {
    // 从路由模式切换到组件模式
    router.push('/')
    nextTick(() => {
      currentPage.value = page
    })
  } else {
    if (page === currentPage.value) {
      // 如果是同一个页面，强制重新渲染
      currentPage.value = ''
      nextTick(() => {
        currentPage.value = page
      })
    } else {
      currentPage.value = page
    }
  }
  // 重置子页面状态
  additionalBreadcrumb.value = null
}

// 切换导航部分展开/收起
const toggleSection = (section) => {
  const index = expandedSections.value.indexOf(section)
  if (index > -1) {
    expandedSections.value.splice(index, 1)
  } else {
    expandedSections.value.push(section)
  }
}

// 获取部门图标
const getDepartmentIcon = (departmentName) => {
  const icons = {
    '党建办': Award,
    '党政办': FileText,
    '经济发展办': Activity,
    '社会事务办': Users,
    '行政执法办': Shield,
    '便民服务中心': Briefcase,
    '党群服务中心': BookOpen,
    '退役军人事务站': Award
  }
  return icons[departmentName] || FileText
}

// 处理面包屑点击
const handleBreadcrumbClick = (item, index) => {
  // 如果是最后一个项目，不做任何操作
  if (index === getBreadcrumbPath().length - 1) return

  // 如果点击的是首页，直接跳转到首页
  if (index === 0) {
    navigateToPage('home')
    return
  }

  // 根据面包屑层级处理导航
  if (index === 1) { // 第二层（主要分类）
    switch (item.title) {
      case '镇情概况':
        navigateToPage('dashboard')
        break
      case '机构设置':
        navigateToPage('leadership')
        break
      case '五办一站两中心':
        navigateToPage('departments-overview')
        break
      case '系统管理':
        // 系统管理页面使用路由跳转，默认跳转到用户管理
        router.push('/admin/users')
        break
      default:
        if (item.page) {
          navigateToPage(item.page)
        } else {
          navigateToPage('home')
        }
    }
  } else if (index === 2) { // 第三层（具体部门或页面）
    if (item.page) {
      navigateToPage(item.page)
    } else {
      // 对于没有page属性的项目，根据标题处理
      switch (item.title) {
        case '用户管理':
          router.push('/admin/users')
          break
        case '角色管理':
          router.push('/admin/roles')
          break
        case '权限管理':
          router.push('/admin/permissions')
          break
        case '新闻管理':
          router.push('/admin/news')
          break
        case '文件管理':
          router.push('/admin/files')
          break
        default:
          navigateToPage(currentPage.value)
      }
    }
  }
}

// 子页面面包屑信息
const additionalBreadcrumb = ref(null)

// 更新面包屑信息（由子组件调用）
const updateBreadcrumb = (breadcrumbInfo) => {
  if (Array.isArray(breadcrumbInfo)) {
    additionalBreadcrumb.value = breadcrumbInfo
  } else if (breadcrumbInfo) {
    additionalBreadcrumb.value = [breadcrumbInfo]
  } else {
    additionalBreadcrumb.value = null
  }
}

// 获取面包屑路径
const getBreadcrumbPath = () => {
  const paths = []
  const currentPath = router.currentRoute.value.path
  
  // 添加首页
  paths.push({ title: '首页', page: 'home' })
  
  // 处理路由页面（如 /admin/users）
  if (currentPath.startsWith('/admin')) {
    // 文件管理属于五办一站两中心，其他属于系统管理
    if (currentPath === '/admin/files') {
      paths.push({ title: '五办一站两中心', page: 'departments-overview' })
      paths.push({ title: '文件管理', page: null })
      return paths
    }
    // 其他admin路由属于系统管理
    paths.push({ title: '系统管理', page: null })
    if (currentPath === '/admin/users') {
      paths.push({ title: '用户管理', page: null })
    } else if (currentPath === '/admin/roles') {
      paths.push({ title: '角色管理', page: null })
    } else if (currentPath === '/admin/permissions') {
      paths.push({ title: '权限管理', page: null })
    } else if (currentPath === '/admin/news') {
      paths.push({ title: '新闻管理', page: null })
    }
    return paths
  }
  
  // 处理个人资料页面
  if (currentPath === '/profile') {
    paths.push({ title: '个人资料', page: null })
    return paths
  }
  
  // 处理其他路由页面
  if (currentPath === '/search') {
    paths.push({ title: '智能搜索', page: null })
    return paths
  }
  
  if (currentPath === '/answer') {
    paths.push({ title: '智慧政务助手', page: null })
    return paths
  }
  
  if (currentPath === '/management-village') {
    paths.push({ title: '村级管理', page: null })
    return paths
  }
  
  // 镇情概况页面
  if (townOverviewPages.value.includes(currentPage.value)) {
    paths.push({ title: '镇情概况', page: 'dashboard' })
    const item = townOverview.find(item => item.page === currentPage.value)
    if (item) {
      paths.push({ title: item.name, page: item.page })
    }
  }
  
  // 机构设置页面
  else if (organizationPages.value.includes(currentPage.value)) {
    paths.push({ title: '机构设置', page: 'leadership' })
    const item = organizationStructure.find(item => item.page === currentPage.value)
    if (item) {
      paths.push({ title: item.name, page: item.page })
    }
  }
  
  // 部门页面
  else if (departmentPages.value.includes(currentPage.value)) {
    paths.push({ title: '五办一站两中心', page: 'departments-overview' })
    if (currentPage.value === 'departments-overview') {
      paths.push({ title: '部门总览', page: 'departments-overview' })
    } else {
      const dept = departments.find(dept => dept.page === currentPage.value)
      if (dept) {
        paths.push({ title: dept.name, page: dept.page })
        
        // 如果有子页面信息，添加到面包屑
        if (additionalBreadcrumb.value) {
          additionalBreadcrumb.value.forEach(crumb => {
            paths.push({ title: crumb, page: null })
          })
        }
      }
    }
  }
  
  // 文件管理页面（在五办一站两中心下）
  if (currentPath === '/admin/files') {
    paths.push({ title: '五办一站两中心', page: 'departments-overview' })
    paths.push({ title: '文件管理', page: null })
    return paths
  }
  
  // 其他单独页面
  else if (currentPage.value !== 'home') {
    // 其他非分组页面（当前无）
  }
  
  return paths
}

// 根据当前页面动态确定要显示的组件
const currentComponent = computed(() => {
  const componentMap = {
    'home': HomePage,
    'dashboard': DashboardPage,
    'population': PopulationPage,
    'land': LandPage,
    'transport': TransportPage,
    'resources': ResourcesPage,
    'features': FeaturesPage,
    'honors': HonorsPage,
    'leadership': LeadershipPage,
    'staff': StaffPage,
    'departments-overview': DepartmentsOverviewPage,
    'party-office': PartyOfficePage,
    'government-office': GovernmentOfficePage,
    'economic-office': EconomicOfficePage,
    'social-office': SocialOfficePage,
    'law-office': LawOfficePage,
    'service-center': ServiceCenterPage,
    'party-service-center': PartyServiceCenterPage,
    'veteran-service': VeteranServicePage
  }
  return componentMap[currentPage.value] || HomePage
})

// 用户相关方法
const goToProfile = () => {
  showUserMenu.value = false
  router.push('/profile')
}

const handleLogout = async () => {
  showUserMenu.value = false
  try {
    await userStore.logout()
    router.push('/login')
  } catch (error) {
    console.error('登出失败:', error)
    // 即使登出失败，也清除本地状态并跳转到登录页
    router.push('/login')
  }
}

// 处理首页组件的导航事件
const handleNavigate = (page) => {
  console.log('收到导航事件:', page)
  switch (page) {
    case 'login-choose-town':
      // 镇级管理 - 跳转到镇级管理选择页面
      router.push('/login-choose-town')
      break
    case 'login-choose-village':
      // 村级管理 - 跳转到村级管理页面
      router.push('/management-village')
      break
    default:
      console.log('未知的导航页面:', page)
  }
}

// 点击其他地方关闭用户菜单
const handleClickOutside = (event) => {
  if (!event.target.closest('.user-dropdown')) {
    showUserMenu.value = false
  }
}

// 添加全局点击事件监听和路由监听
import { onMounted, onUnmounted, watch } from 'vue'
onMounted(() => {
  document.addEventListener('click', handleClickOutside)
})

onUnmounted(() => {
  document.removeEventListener('click', handleClickOutside)
})

// 监听路由变化，更新导航状态
watch(() => router.currentRoute.value.path, (newPath) => {
  console.log('路由变化:', newPath)
  // 如果当前是路由页面，重置内部状态并确保正确渲染
  if (newPath.startsWith('/admin') || 
      newPath === '/profile' || 
      newPath === '/login' || 
      newPath === '/search' || 
      newPath === '/answer' || 
      newPath === '/management-village' ||
      newPath.startsWith('/department-intro')) {
    currentPage.value = ''
    // 强制更新组件
    nextTick(() => {
      // 确保路由组件正确渲染
      console.log('路由页面渲染完成')
    })
  } else if (newPath === '/') {
    // 首页路由
    currentPage.value = 'home'
  }
}, { immediate: true })

// 跳转到用户管理
const goToUserManagement = () => {
  // 重置内部状态，确保使用路由渲染
  currentPage.value = ''
  // 确保系统管理部分展开
  if (!expandedSections.value.includes('admin')) {
    expandedSections.value.push('admin')
  }
  router.push('/admin/users')
}

// 跳转到新闻管理
const goToNewsManagement = () => {
  // 重置内部状态，确保使用路由渲染
  currentPage.value = ''
  // 确保系统管理部分展开
  if (!expandedSections.value.includes('admin')) {
    expandedSections.value.push('admin')
  }
  router.push('/admin/news')
}

// 跳转到文件管理
const goToFileManagement = () => {
  // 重置内部状态，确保使用路由渲染
  currentPage.value = ''
  // 确保五办一站两中心部分展开
  if (!expandedSections.value.includes('departments')) {
    expandedSections.value.push('departments')
  }
  router.push('/admin/files')
}
</script>

<style scoped>
/* 基础样式 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

.navigation-container {
  display: flex;
  flex-direction: column;
  width: 100%;
  height: 100vh;
  font-family: 'PingFang SC', 'Microsoft YaHei', sans-serif;
  color: #333;
  background-color: #f5f7fa;
}

/* 顶部标题栏 */
.nav-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
  height: 60px;
  background-color: #1565C0;
  color: white;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  z-index: 10;
}

.logo-container {
  display: flex;
  align-items: center;
  cursor: pointer;
}

.logo-placeholder {
  width: 40px;
  height: 40px;
  margin-right: 10px;
  background-color: rgba(255, 255, 255, 0.2);
  border-radius: 4px;
}

.platform-title {
  font-size: 20px;
  font-weight: bold;
}

.header-controls {
  display: flex;
  align-items: center;
}

.search-box {
  position: relative;
  margin-right: 20px;
}

.search-input {
  padding: 8px 12px 8px 35px;
  border-radius: 20px;
  border: none;
  background-color: rgba(255, 255, 255, 0.2);
  color: white;
  width: 200px;
  font-size: 14px;
  transition: all 0.3s;
}

.search-input::placeholder {
  color: rgba(255, 255, 255, 0.7);
}

.search-input:focus {
  outline: none;
  background-color: rgba(255, 255, 255, 0.3);
  width: 250px;
}

.search-icon {
  position: absolute;
  left: 10px;
  top: 50%;
  transform: translateY(-50%);
  width: 18px;
  height: 18px;
  color: rgba(255, 255, 255, 0.7);
}

.user-controls {
  display: flex;
  align-items: center;
}

.notification-icon {
  width: 20px;
  height: 20px;
  margin-right: 20px;
  color: rgba(255, 255, 255, 0.7);
  cursor: pointer;
}

.user-avatar {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  background-color: rgba(255, 255, 255, 0.2);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 10px;
}

.user-icon {
  width: 18px;
  height: 18px;
  color: rgba(255, 255, 255, 0.7);
}

.username {
  font-size: 14px;
  margin-right: 5px;
}

.dropdown-icon {
  width: 16px;
  height: 16px;
  color: rgba(255, 255, 255, 0.7);
  cursor: pointer;
}

.user-dropdown {
  position: relative;
  cursor: pointer;
}

.dropdown-menu {
  position: absolute;
  top: 100%;
  right: 0;
  background: white;
  border-radius: 8px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
  min-width: 160px;
  z-index: 1000;
  overflow: hidden;
  margin-top: 8px;
}

.dropdown-item {
  display: flex;
  align-items: center;
  padding: 12px 16px;
  color: #333;
  cursor: pointer;
  transition: background-color 0.2s;
  font-size: 14px;
}

.dropdown-item:hover {
  background-color: #f5f5f5;
}

.dropdown-icon-small {
  width: 16px;
  height: 16px;
  margin-right: 8px;
  color: #666;
}

/* 主导航区域 */
.nav-main {
  display: flex;
  flex: 1;
  overflow: hidden;
}

/* 侧边导航栏 */
.sidebar {
  width: 240px;
  background-color: #0D47A1;
  color: #E3F2FD;
  transition: width 0.3s;
  position: relative;
  overflow-y: auto;
  overflow-x: hidden;
}

.sidebar-collapsed {
  width: 60px;
}

.sidebar-toggle {
  position: absolute;
  top: 10px;
  right: 10px;
  width: 24px;
  height: 24px;
  border-radius: 50%;
  background-color: rgba(255, 255, 255, 0.1);
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  z-index: 2;
  color: rgba(255, 255, 255, 0.7);
}

.nav-section {
  margin-top: 20px;
}

.nav-item {
  display: flex;
  align-items: center;
  padding: 12px 20px;
  cursor: pointer;
  transition: all 0.2s;
  position: relative;
}

.nav-item:hover {
  background-color: rgba(255, 255, 255, 0.05);
  color: white;
}

.nav-item.active {
  background-color: rgba(33, 150, 243, 0.3);
  color: white;
  border-left: 3px solid #2196F3;
}

.nav-icon {
  width: 20px;
  height: 20px;
  margin-right: 15px;
  color: rgba(255, 255, 255, 0.7);
}

.nav-text {
  flex: 1;
  font-size: 14px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.arrow-icon {
  width: 16px;
  height: 16px;
  color: rgba(255, 255, 255, 0.7);
  transition: transform 0.2s;
}

.arrow-icon.rotated {
  transform: rotate(180deg);
}

.sub-menu {
  background-color: rgba(0, 0, 0, 0.2);
  overflow: hidden;
}

.sub-item {
  display: flex;
  align-items: center;
  padding: 10px 20px 10px 55px;
  cursor: pointer;
  transition: all 0.2s;
  font-size: 13px;
}

.sub-item:hover {
  background-color: rgba(255, 255, 255, 0.05);
  color: white;
}

.sub-item.active {
  background-color: rgba(33, 150, 243, 0.2);
  color: white;
}

.sub-icon {
  width: 16px;
  height: 16px;
  margin-right: 10px;
  color: rgba(255, 255, 255, 0.7);
}

.sub-text {
  flex: 1;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

/* 内容区域 */
.content-area {
  flex: 1;
  padding: 24px;
  overflow-y: auto;
  background-color: #f5f7fa;
  position: relative;
}

/* 面包屑导航 */
.breadcrumb {
  margin-bottom: 16px;
  padding: 6px 12px;
  background-color: white;
  border-radius: 6px;
  box-shadow: 0 1px 2px rgba(0, 0, 0, 0.05);
  overflow: hidden;
  width: 100%;
}

.breadcrumb-wrapper {
  display: flex;
  align-items: center;
  overflow-x: auto;
  scrollbar-width: none; /* Firefox */
  -ms-overflow-style: none; /* IE and Edge */
  white-space: nowrap;
}

.breadcrumb-wrapper::-webkit-scrollbar {
  display: none; /* Chrome, Safari, Opera */
}

.breadcrumb-segment {
  display: inline-flex;
  align-items: center;
  min-width: fit-content;
}

.breadcrumb-home {
  display: inline-flex;
  align-items: center;
  color: #1565C0;
  cursor: pointer;
  padding: 3px 6px;
  border-radius: 4px;
  transition: all 0.2s ease;
  font-size: 12px;
}

.breadcrumb-home:hover {
  background-color: rgba(21, 101, 192, 0.05);
}

.home-icon {
  width: 14px;
  height: 14px;
  margin-right: 4px;
}

.home-text {
  font-weight: 500;
}

.breadcrumb-separator {
  width: 14px;
  height: 14px;
  color: #CBD5E1;
  margin: 0 2px;
  flex-shrink: 0;
}

.breadcrumb-item {
  font-size: 12px;
  color: #64748B;
  cursor: pointer;
  padding: 3px 6px;
  border-radius: 4px;
  transition: all 0.2s ease;
  display: inline-block;
  max-width: 200px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.breadcrumb-item:not(.active):hover {
  color: #1565C0;
  background-color: rgba(21, 101, 192, 0.05);
}

.breadcrumb-item.active {
  color: #1565C0;
  font-weight: 500;
  cursor: default;
  background-color: rgba(21, 101, 192, 0.05);
}

/* 响应式设计 */
@media (max-width: 768px) {
  .nav-header {
    padding: 0 10px;
  }

  .platform-title {
    font-size: 16px;
  }

  .search-box {
    display: none;
  }

  .sidebar {
    width: 200px;
  }

  .content-area {
    padding: 10px;
  }
}

/* 添加子页面通用样式 */
:deep(.page-header) {
  background: linear-gradient(135deg, #1565C0 0%, #0D47A1 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(21, 101, 192, 0.15);
}

:deep(.section-card) {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  transition: transform 0.2s, box-shadow 0.2s;
}

:deep(.section-card:hover) {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

:deep(.card-content) {
  margin-top: 16px;
}

:deep(.card-content ul) {
  list-style: none;
  padding: 0;
  margin: 0;
}

:deep(.card-content li) {
  padding: 12px 0;
  border-bottom: 1px solid #eee;
  color: #666;
  transition: color 0.2s;
}

:deep(.card-content li:hover) {
  color: #1565C0;
}

:deep(.card-content li:last-child) {
  border-bottom: none;
}

:deep(h2) {
  font-size: 24px;
  font-weight: 600;
  margin: 0;
}

:deep(h3) {
  font-size: 18px;
  font-weight: 600;
  color: #333;
  margin: 0;
}
</style>