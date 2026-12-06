const fs = require('fs');
const path = require('path');

// 组件配置
const components = [
  // 退役军人服务组件
  { name: 'EmploymentService', title: '就业创业', desc: '提供就业信息、创业指导等服务', path: 'veteran_service/components' },
  { name: 'EducationService', title: '教育培训', desc: '提供技能培训、学历提升等服务', path: 'veteran_service/components' },
  { name: 'HealthcareService', title: '医疗保健', desc: '提供医疗救助、健康体检等服务', path: 'veteran_service/components' },
  { name: 'HousingService', title: '住房保障', desc: '提供住房补贴、安置等服务', path: 'veteran_service/components' },
  { name: 'IntegrationService', title: '社会融入', desc: '帮助退役军人融入社会', path: 'veteran_service/components' },
  
  // 党群服务中心组件
  { name: 'PartyMemberManagement', title: '党员管理', desc: '党员信息管理、组织关系维护', path: 'party_group/components' },
  { name: 'OrganizationManagement', title: '组织管理', desc: '党组织建设、组织生活管理', path: 'party_group/components' },
  { name: 'PropagandaManagement', title: '宣传教育', desc: '党的理论宣传、思想教育', path: 'party_group/components' },
  { name: 'MassWorkManagement', title: '群众工作', desc: '群众服务、党群关系维护', path: 'party_group/components' },
  
  // 社会事务办公室组件
  { name: 'GovernanceManagement', title: '综合治理', desc: '社会治安综合治理、矛盾纠纷调解', path: 'social_affairs/components' },
  { name: 'EmergencyManagement', title: '应急管理', desc: '突发事件应急响应、灾害预防', path: 'social_affairs/components' },
  { name: 'CultureManagement', title: '文化旅游', desc: '文化宣传、旅游推广、文物保护', path: 'social_affairs/components' },
  { name: 'OrganizationManagement', title: '社会组织', desc: '社会组织管理、志愿服务', path: 'social_affairs/components' },
  { name: 'ArchiveManagement', title: '档案管理', desc: '档案收集、整理、保管', path: 'social_affairs/components' },
  { name: 'PetitionManagement', title: '信访工作', desc: '信访接待、问题处理', path: 'social_affairs/components' },
  
  // 行政执法办公室组件
  { name: 'AdministrationManagement', title: '行政管理', desc: '行政执法、法律审查', path: 'law_enforcement/components' },
  { name: 'ReviewManagement', title: '法律审查', desc: '规范性文件审查、法律咨询', path: 'law_enforcement/components' },
  { name: 'InspectionManagement', title: '行政检查', desc: '执法检查、监督检查', path: 'law_enforcement/components' },
  { name: 'CaseManagement', title: '案件管理', desc: '执法案件处理、案件档案', path: 'law_enforcement/components' },
  { name: 'TeamManagement', title: '队伍建设', desc: '执法队伍建设、培训管理', path: 'law_enforcement/components' },
  { name: 'PropagandaManagement', title: '普法宣传', desc: '法律宣传、普法教育', path: 'law_enforcement/components' }
];

// 组件模板
const componentTemplate = (name, title, desc) => `<template>
  <div class="${name.toLowerCase().replace(/([A-Z])/g, '-$1').substring(1)}">
    <div class="page-header">
      <h1>${title}</h1>
      <p>${desc}</p>
    </div>

    <div class="service-content">
      <div class="service-card">
        <h3>主要功能</h3>
        <p>提供相关业务的主要功能和服务</p>
        <button class="btn-primary">进入功能</button>
      </div>

      <div class="service-card">
        <h3>业务办理</h3>
        <p>提供相关业务的办理和查询服务</p>
        <button class="btn-secondary">业务办理</button>
      </div>

      <div class="service-card">
        <h3>政策查询</h3>
        <p>提供相关政策法规的查询服务</p>
        <button class="btn-secondary">政策查询</button>
      </div>
    </div>
  </div>
</template>

<script setup>
// ${title}组件
</script>

<style scoped>
.${name.toLowerCase().replace(/([A-Z])/g, '-$1').substring(1)} {
  padding: 24px;
  background: #f8f9fa;
  min-height: 100vh;
}

.page-header {
  text-align: center;
  margin-bottom: 32px;
}

.page-header h1 {
  font-size: 32px;
  color: #2d3436;
  margin: 0 0 8px 0;
}

.page-header p {
  color: #636e72;
  font-size: 16px;
  margin: 0;
}

.service-content {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 24px;
  padding: 16px;
}

.service-card {
  background: white;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s ease;
}

.service-card:hover {
  transform: translateY(-4px);
}

.service-card h3 {
  font-size: 20px;
  color: #2d3436;
  margin: 0 0 12px 0;
}

.service-card p {
  color: #636e72;
  margin: 0 0 20px 0;
  line-height: 1.5;
}

.btn-primary,
.btn-secondary {
  padding: 10px 20px;
  border-radius: 6px;
  border: none;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-primary {
  background: #0984e3;
  color: white;
}

.btn-primary:hover {
  background: #0878d3;
}

.btn-secondary {
  background: white;
  color: #0984e3;
  border: 1px solid #0984e3;
}

.btn-secondary:hover {
  background: #f0f7ff;
}
</style>`;

// 生成组件文件
components.forEach(component => {
  const dirPath = path.join(__dirname, '..', 'src', 'components', 'management_town', component.path);
  const filePath = path.join(dirPath, `${component.name}.vue`);
  
  // 确保目录存在
  if (!fs.existsSync(dirPath)) {
    fs.mkdirSync(dirPath, { recursive: true });
  }
  
  // 检查文件是否已存在
  if (!fs.existsSync(filePath)) {
    const content = componentTemplate(component.name, component.title, component.desc);
    fs.writeFileSync(filePath, content);
    console.log(`Created: ${filePath}`);
  } else {
    console.log(`Skipped: ${filePath} (already exists)`);
  }
});

console.log('Component generation completed!');
