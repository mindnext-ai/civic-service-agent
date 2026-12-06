# 党群服务中心模块 (Party Service Center Module)

## 目录结构 (Directory Structure)
```
party_service/
├── components/           # 共享组件
│   ├── PartyMember/     # 党员管理组件
│   ├── Organization/    # 组织建设组件
│   ├── Propaganda/      # 宣传教育组件
│   └── MassWork/        # 群众工作组件
├── layouts/             # 布局组件
│   ├── StaffLayout.vue  # 职工布局
│   └── SupervisorLayout.vue # 主管布局
├── views/               # 页面视图
│   ├── staff/          # 职工视图
│   └── supervisor/     # 主管视图
└── utils/              # 工具函数
    ├── constants.js    # 常量定义
    └── helpers.js      # 辅助函数
```

## 功能模块 (Functional Modules)

### 1. 党员管理 (Party Member Management)
- 党员信息管理
- 组织关系转接
- 党费缴纳
- 党员状态跟踪

### 2. 组织建设 (Organization Building)
- 基层党组织管理
- 党建阵地建设
- 制度建设
- 考核评估

### 3. 宣传教育 (Propaganda and Education)
- 理论学习材料
- 政策宣传
- 思想引导
- 主题教育活动

### 4. 群众工作 (Mass Work)
- 活动管理
- 意见反馈
- 服务指南
- 工作统计

## 权限控制 (Access Control)
- 职工权限：基础操作和数据录入
- 主管权限：审批、统计和管理功能

## 开发规范 (Development Standards)
1. 使用Vue 3组合式API
2. 组件采用PascalCase命名
3. 文件结构清晰，职责单一
4. 完整的组件文档
5. TypeScript类型注解
6. 响应式设计 