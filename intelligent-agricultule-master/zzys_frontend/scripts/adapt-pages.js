const fs = require('fs');
const path = require('path');

// 需要适配的部门页面
const departmentPages = [
  {
    path: 'src/components/management_town/party_group/PartyServiceCenter.vue',
    title: '党群服务中心',
    description: '负责党建工作、党员教育和志愿服务等工作'
  },
  {
    path: 'src/components/management_town/veteran_service/VeteranServiceCenter.vue',
    title: '退役军人服务站',
    description: '为退役军人提供各类服务和保障'
  },
  {
    path: 'src/components/management_town/social_affairs/SocialAffairsOffice.vue',
    title: '社会事务办公室',
    description: '负责社会综合治理、应急管理、文化旅游等工作'
  },
  {
    path: 'src/components/management_town/law_enforcement/LawEnforcementOffice.vue',
    title: '行政执法办公室',
    description: '负责行政执法、法律审查、行政检查等工作'
  },
  {
    path: 'src/components/management_town/economic_development/EconomicDevelopmentOfficePage.vue',
    title: '经济发展办公室',
    description: '负责经济发展规划、项目管理、招商引资等工作'
  }
];

// 页面适配模板
const pageTemplate = (title, description) => `<template>
  <div class="department-page">
    <!-- 页面标题区域 -->
    <div class="page-header">
      <div class="header-content">
        <h1>${title}</h1>
        <p>${description}</p>
      </div>
    </div>

    <!-- 页面内容区域 -->
    <div class="page-content">
      <!-- 这里放置原有的页面内容 -->
      <slot></slot>
    </div>
  </div>
</template>

<script setup>
// ${title}页面组件
</script>

<style scoped>
.department-page {
  /* 适配NavigationBar的content-area布局 */
  width: 100%;
  min-height: calc(100vh - 60px); /* 减去顶部导航栏高度 */
}

.page-header {
  background: linear-gradient(135deg, #1565C0 0%, #0D47A1 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(21, 101, 192, 0.15);
}

.header-content {
  text-align: center;
}

.page-header h1 {
  font-size: 28px;
  font-weight: 600;
  margin: 0 0 8px 0;
  color: white;
}

.page-header p {
  color: rgba(255, 255, 255, 0.9);
  font-size: 16px;
  margin: 0;
  line-height: 1.5;
}

.page-content {
  /* 页面内容区域样式 */
  width: 100%;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .page-header {
    padding: 16px;
  }
  
  .page-header h1 {
    font-size: 24px;
  }
  
  .page-header p {
    font-size: 14px;
  }
}
</style>`;

// 样式适配函数
const adaptPageStyles = (content) => {
  // 替换原有的页面容器样式
  content = content.replace(
    /\.\w+-center\s*\{[^}]*\}/g,
    `.department-page {
  /* 适配NavigationBar的content-area布局 */
  width: 100%;
  min-height: calc(100vh - 60px); /* 减去顶部导航栏高度 */
}`
  );

  // 替换页面标题样式
  content = content.replace(
    /\.page-header\s*\{[^}]*\}/g,
    `.page-header {
  background: linear-gradient(135deg, #1565C0 0%, #0D47A1 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(21, 101, 192, 0.15);
}`
  );

  // 添加header-content样式
  if (!content.includes('.header-content')) {
    content = content.replace(
      /\.page-header\s*\{[^}]*\}/,
      `.page-header {
  background: linear-gradient(135deg, #1565C0 0%, #0D47A1 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(21, 101, 192, 0.15);
}

.header-content {
  text-align: center;
}`
    );
  }

  return content;
};

// 适配页面
departmentPages.forEach(page => {
  const fullPath = path.join(__dirname, '..', page.path);
  
  if (fs.existsSync(fullPath)) {
    console.log(`适配页面: ${page.path}`);
    
    // 读取原文件内容
    let content = fs.readFileSync(fullPath, 'utf8');
    
    // 修改模板结构
    content = content.replace(
      /<template>[\s\S]*?<\/template>/,
      `<template>
  <div class="department-page">
    <!-- 页面标题区域 -->
    <div class="page-header">
      <div class="header-content">
        <h1>${page.title}</h1>
        <p>${page.description}</p>
      </div>
    </div>

    <!-- 页面内容区域 -->
    <div class="page-content">
      ${content.match(/<template>([\s\S]*?)<\/template>/)[1].replace(/<div class="[^"]*">/, '').replace(/<\/div>$/, '')}
    </div>
  </div>
</template>`
    );
    
    // 适配样式
    content = adaptPageStyles(content);
    
    // 写回文件
    fs.writeFileSync(fullPath, content);
    console.log(`✅ 已适配: ${page.path}`);
  } else {
    console.log(`❌ 文件不存在: ${page.path}`);
  }
});

console.log('\n页面适配完成！');
