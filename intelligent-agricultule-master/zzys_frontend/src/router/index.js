import { createRouter, createWebHistory } from 'vue-router';
import { useUserStore } from '@/store/user';

const routes = [
  // 登录页面
  {
    path: '/login',
    name: 'login',
    component: () => import('../components/views/LoginPage.vue'),
    meta: {
      hideNav: true
    }
  },

    // 智慧政务助手
    {
        path: '/answer',
        name: 'answer_one',
        component: () => import('../components/views/TextAssistantPage.vue'),
        meta: {
          hideNav: true 
        }
      },

    // 数据查询页面 2.0
    {
      path: '/search',
      name: 'data-search',
      component: () => import('../components/smartsearch/ModelSearch.vue'),
      meta: {
        hideNav: true
      }
    },

    // 数据大屏
    {
      path: '/screen',
      name: 'data-screen',
      component: () => import('../components/views/DataScreen.vue'),
      meta: {
        hideNav: true
      }
    },

    // 文件版本管理
    {
      path: '/admin/file-versions',
      name: 'file-versions',
      component: () => import('../components/views/FileVersionPage.vue'),
      meta: {
        hideNav: false,
        roles: ['ADMIN', 'SUPER_ADMIN']
      }
    },

    // 村级管理路由
    {
      path: '/management-village',
      name: 'management-village',
      component: () => import('@/components/management_village/village_management_page.vue'),
      meta: {
        hideNav: true,
        roles: ['VILLAGE_ADMIN', 'ADMIN', 'SUPER_ADMIN']
      }
    },

    // 部门总览
    {
      path: '/',
      name: 'department-overview',
      component: () => import('@/components/management_town/DepartmentOverview.vue')
    },

  // 超级管理员：用户与角色管理
  {
    path: '/admin/users',
    name: 'user-management',
    component: () => import('@/components/management_town/common/UserManagement.vue'),
    meta: {
      hideNav: false,
      roles: ['ADMIN', 'SUPER_ADMIN']
    }
  },

  // 角色管理
  {
    path: '/admin/roles',
    name: 'role-management',
    component: () => import('@/components/management_town/common/RoleManagement.vue'),
    meta: {
      hideNav: false,
      roles: ['ADMIN', 'SUPER_ADMIN']
    }
  },

  // 权限管理
  {
    path: '/admin/permissions',
    name: 'permission-management',
    component: () => import('@/components/management_town/common/PermissionManagement.vue'),
    meta: {
      hideNav: false,
      roles: ['ADMIN', 'SUPER_ADMIN']
    }
  },

  // 新闻管理
  {
    path: '/admin/news',
    name: 'news-management',
    component: () => import('@/components/management_town/common/NewsManagement.vue'),
    meta: {
      hideNav: false,
      roles: ['ADMIN', 'SUPER_ADMIN']
    }
  },

  // 个人资料
  {
    path: '/profile',
    name: 'user-profile',
    component: () => import('@/components/views/UserProfile.vue')
  },

  // 统一文件管理
  {
    path: '/admin/files',
    name: 'unified-file-management',
    component: () => import('@/components/management_town/common/UnifiedFileManagement.vue'),
    meta: {
      hideNav: false
    }
  },

    // 部门介绍路由
    {
      path: '/department-intro/public-service',
      name: 'public-service-intro',
      component: () => import('@/components/management_town/department_intro/PublicServiceIntro.vue'),
      meta: {
        hideNav: true
      }
    },
    {
      path: '/department-intro/party-service',
      name: 'party-service-intro',
      component: () => import('@/components/management_town/department_intro/PartyServiceIntro.vue'),
      meta: {
        hideNav: true
      }
    },
    {
      path: '/department-intro/veteran-service',
      name: 'veteran-service-intro',
      component: () => import('@/components/management_town/department_intro/VeteranServiceIntro.vue'),
      meta: {
        hideNav: true
      }
    },
    {
      path: '/department-intro/social-affairs',
      name: 'social-affairs-intro',
      component: () => import('@/components/management_town/department_intro/SocialAffairsIntro.vue'),
      meta: {
        hideNav: true
      }
    },
    {
      path: '/department-intro/law-enforcement',
      name: 'law-enforcement-intro',
      component: () => import('@/components/management_town/department_intro/LawEnforcementIntro.vue'),
      meta: {
        hideNav: true
      }
    },
    {
      path: '/department-intro/economic-development',
      name: 'economic-development-intro',
      component: () => import('@/components/management_town/department_intro/EconomicDevelopmentIntro.vue'),
      meta: {
        hideNav: true
      }
    },

    // 部门：经济发展办公室
    // 权限：职工
    {
      path: '/town/economic-development/staff',
      name: 'town-economic-development-staff',
      component: () => import('@/components/management_town/economic_development/EconomicDevelopmentOfficePage.vue'),
      meta: {
        hideNav: true
      }
    },

    // 部门：经济发展办公室
    // 权限：主管
    {
      path: '/town/economic-development/supervisor',
      name: 'town-economic-development-supervisor',
      component: () => import('@/components/management_town/economic_development/EconomicDevelopmentOfficePage.vue'),
      meta: {
        hideNav: true
      }
    },


];

const router = createRouter({
  history: createWebHistory('/'),
  routes
});

// 路由守卫
router.beforeEach((to, from, next) => {
  const userStore = useUserStore();
  
  console.log('路由守卫检查:', to.path, 'from:', from.path);
  
  // 不需要登录的页面
  const publicPages = ['/login', '/answer', '/search'];
  const isPublicPage = publicPages.includes(to.path);
  
  // 如果访问的是公开页面，直接放行
  if (isPublicPage) {
    console.log('公开页面，直接放行');
    next();
    return;
  }
  
  // 检查用户是否已登录
  if (!userStore.isAuthenticated) {
    console.log('用户未登录，跳转到登录页');
    next('/login');
    return;
  }
  
  // 检查用户信息是否存在
  if (!userStore.user) {
    console.log('用户信息不存在，尝试获取');
    // 异步获取用户信息，但不阻塞路由
    userStore.getCurrentUser().then(() => {
      console.log('用户信息获取成功，继续路由');
      next();
    }).catch((error) => {
      console.error('获取用户信息失败:', error);
      next('/login');
    });
    return;
  }
  
  // 已登录，检查角色访问控制
  const requiredRoles = to.meta?.roles;
  const userRole = userStore.user?.role;
  
  console.log('用户角色:', userRole, '需要角色:', requiredRoles);

  // 村级管理员访问根路径时，自动重定向到村级管理首页
  if (to.path === '/' && userRole === 'VILLAGE_ADMIN') {
    // 检查用户是否有村庄绑定（可能是 village、villageId 或 villageCode）
    const hasVillage = !!(userStore.user?.village || userStore.user?.villageId || userStore.user?.villageCode);
    console.log('村级管理员访问根路径，村庄绑定状态:', hasVillage);
    
    // 无论是否有村庄绑定，都重定向到村级管理首页（可以在页面内选择村庄）
    console.log('村级管理员访问根路径，重定向到村级管理首页');
    next('/management-village');
    return;
  }

  // 访问村级管理时，需要有村级绑定或为管理员
  if (to.path === '/management-village') {
    // 检查用户是否有村庄绑定（可能是 village、villageId 或 villageCode）
    const hasVillage = !!(userStore.user?.village || userStore.user?.villageId || userStore.user?.villageCode);
    const isVillageEligible = ['VILLAGE_ADMIN', 'ADMIN', 'SUPER_ADMIN'].includes(userRole || '');
    
    console.log('村级管理访问检查:', {
      userRole,
      hasVillage,
      isVillageEligible,
      village: userStore.user?.village,
      villageId: userStore.user?.villageId,
      villageCode: userStore.user?.villageCode
    });
    
    // 如果是村级管理员，即使没有绑定村庄也允许访问（可以在页面内选择村庄）
    // 其他角色需要是管理员
    if (!isVillageEligible) {
      console.warn(`用户角色 ${userRole} 无权访问村级管理页面`);
      next('/');
      return;
    }
    
    // 如果是村级管理员但没有村庄绑定，仍然允许访问（可以在页面内选择）
    // 如果是管理员，直接允许访问
    console.log('允许访问村级管理页面');
  }

  // 检查角色访问控制（避免循环重定向）
  if (requiredRoles && !requiredRoles.includes(userRole)) {
    console.warn(`用户角色 ${userRole} 无权访问 ${to.path}，需要角色: ${requiredRoles.join(', ')}`);
    // 如果目标路径是根路径，直接允许访问（避免循环）
    if (to.path === '/') {
      next();
      return;
    }
    // 如果是村级管理员且有村庄绑定（检查 village、villageId 或 villageCode），跳转到村级管理页面；否则跳转到部门总览
    const hasVillage = !!(userStore.user?.village || userStore.user?.villageId || userStore.user?.villageCode);
    if (userRole === 'VILLAGE_ADMIN' && hasVillage) {
      next('/management-village');
    } else {
      next('/');
    }
    return;
  }

  console.log('路由守卫通过，允许访问');
  next();
});

export default router;