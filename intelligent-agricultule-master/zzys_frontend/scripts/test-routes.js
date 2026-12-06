/**
 * 路由测试脚本
 * 用于测试所有路由是否能正常工作
 */

const routes = [
  // 基础路由
  { path: '/', name: '首页' },
  { path: '/login', name: '登录页' },
  { path: '/register', name: '注册页' },
  { path: '/profile', name: '个人资料' },
  
  // 功能路由
  { path: '/search', name: '智能搜索' },
  { path: '/answer', name: '智慧政务助手' },
  { path: '/management-village', name: '村级管理' },
  
  // 管理路由
  { path: '/admin/users', name: '用户管理' },
  { path: '/admin/roles', name: '角色管理' },
  { path: '/admin/permissions', name: '权限管理' },
  
  // 部门介绍路由
  { path: '/department-intro/public-service', name: '公共服务介绍' },
  { path: '/department-intro/party-service', name: '党群服务介绍' },
  { path: '/department-intro/veteran-service', name: '退役军人服务介绍' },
  { path: '/department-intro/social-affairs', name: '社会事务介绍' },
  { path: '/department-intro/law-enforcement', name: '行政执法介绍' },
  { path: '/department-intro/economic-development', name: '经济发展介绍' },
  
  // 镇级部门路由
  { path: '/town/economic-development/staff', name: '经济发展办-职工' },
  { path: '/town/economic-development/supervisor', name: '经济发展办-主管' }
];

console.log('=== 路由测试列表 ===');
console.log('总共', routes.length, '个路由需要测试');
console.log('');

routes.forEach((route, index) => {
  console.log(`${index + 1}. ${route.name}`);
  console.log(`   路径: ${route.path}`);
  console.log(`   测试URL: http://localhost:3000${route.path}`);
  console.log('');
});

console.log('=== 测试说明 ===');
console.log('1. 确保前端服务正在运行 (npm run serve)');
console.log('2. 确保后端服务正在运行 (Spring Boot)');
console.log('3. 确保已登录管理员账户 (admin/123456)');
console.log('4. 逐个访问上述URL，检查页面是否正常加载');
console.log('5. 特别关注 /admin/users 路由的切换功能');
console.log('');

console.log('=== 重点测试项目 ===');
console.log('1. /admin/users 页面是否能正常加载');
console.log('2. 从 /admin/users 切换到其他页面是否正常');
console.log('3. 从其他页面切换到 /admin/users 是否正常');
console.log('4. 导航栏高亮状态是否正确');
console.log('5. 面包屑导航是否正确显示');
console.log('');

console.log('=== 常见问题排查 ===');
console.log('1. 如果页面显示空白，检查浏览器控制台错误');
console.log('2. 如果路由跳转失败，检查路由守卫逻辑');
console.log('3. 如果权限不足，检查用户角色配置');
console.log('4. 如果组件加载失败，检查组件文件是否存在');