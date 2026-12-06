# 镇级管理系统前端项目 (Town Management System Frontend)

## 项目概述
这是一个基于 Vue 3 开发的镇级管理系统前端项目，旨在提供全面的镇级行政管理功能。系统采用最新的 Vue 3 技术栈，结合响应式设计和组件化开发的理念，为用户提供流畅的交互体验。

## 技术栈
- **核心框架**: Vue 3 (组合式API)
- **路由管理**: Vue Router 4
- **UI组件**: Lucide Vue Next
- **开发工具**: Vue CLI
- **代码规范**: ESLint
- **构建工具**: Babel
- **CSS处理**: PostCSS

## 主要功能模块

### 1. 党群服务中心
- **党员管理**
  - 党员信息维护
  - 组织关系管理
  - 党费管理
- **组织建设**
  - 基层组织管理
  - 党建阵地建设
- **宣传教育**
  - 理论学习
  - 政策宣传
- **群众工作**
  - 活动管理
  - 意见反馈

### 2. 便民服务中心
- **低保服务**
- **扶贫支持**
- **临时救助**
- **老年人服务**
- **残疾人服务**
- **关怀补贴**
- **行政审批**
- **计划生育服务**

### 3. 退役军人服务站
- **工作管理**
- **文档管理**

### 4. 村级管理
- 村级事务管理
- 村级信息维护

### 5. 智能助手服务
- 文本辅助功能
- 智能问答服务

## 项目结构
```
zzys_frontend/
├── src/
│   ├── assets/                    # 静态资源
│   ├── components/                # 组件目录
│   │   ├── management_town/      # 镇级管理组件
│   │   │   ├── party_service/    # 党群服务
│   │   │   ├── public_service/   # 便民服务
│   │   │   └── veteran_service/  # 退役军人服务
│   │   ├── management_village/   # 村级管理组件
│   │   └── views/               # 页面视图组件
│   ├── router/                   # 路由配置
│   ├── store/                    # 状态管理
│   ├── utils/                    # 工具函数
│   ├── App.vue                   # 根组件
│   └── main.js                   # 入口文件
├── public/                       # 公共资源目录
├── babel.config.js               # Babel 配置
├── vue.config.js                 # Vue CLI 配置
└── package.json                  # 项目依赖配置
```

## 安装和运行

### 环境要求
- Node.js >= 12.x
- npm >= 6.x

### 安装步骤
1. 克隆项目
```bash
git clone [项目地址]
cd zzys_frontend
```

2. 安装依赖
```bash
npm install
```

3. 启动开发服务器
```bash
npm run serve
```

4. 构建生产版本
```bash
npm run build
```

## 开发指南

### 目录说明
- `src/components/management_town/`: 镇级管理相关组件
- `src/components/management_village/`: 村级管理相关组件
- `src/components/views/`: 页面视图组件
- `src/router/`: 路由配置文件
- `src/store/`: 状态管理相关代码
- `src/utils/`: 工具函数和通用方法
- `src/assets/`: 图片、样式等静态资源

### 开发规范
1. **组件命名**
   - 组件文件使用 PascalCase 命名
   - 组件名应该是描述性的，避免缩写

2. **代码风格**
   - 使用 2 空格缩进
   - 组件属性按字母顺序排列
   - 使用语义化的变量命名

3. **提交规范**
   - feat: 新功能
   - fix: 修复bug
   - docs: 文档更新
   - style: 代码格式
   - refactor: 重构
   - test: 测试
   - chore: 构建过程或辅助工具的变动

## 权限管理
系统实现了基于角色的访问控制：
- **主管权限**: 部门负责人，可以查看和管理所有功能
- **职工权限**: 普通工作人员，具有基本的操作权限

## 部署说明
1. 执行构建命令生成生产版本
```bash
npm run build
```

2. 将 `dist` 目录下的文件部署到服务器

## 注意事项
- 确保 Node.js 和 npm 版本符合要求
- 开发时请遵循项目既定的代码规范
- 提交代码前进行本地测试
- 注意保护敏感数据和用户隐私

## 更新日志
### v0.1.0
- 初始项目搭建
- 实现基础路由配置
- 完成核心功能模块开发
- 集成智能助手服务

## 贡献指南
1. Fork 项目
2. 创建特性分支
3. 提交更改
4. 推送到分支
5. 创建 Pull Request

## 许可证
[待定]

## 联系方式
[待补充]
