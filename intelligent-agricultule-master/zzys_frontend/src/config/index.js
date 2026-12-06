// 应用配置
export const config = {
  // API配置
  api: {
    // 使用相对路径以走开发服务器代理，避免本地开发环境的CORS
    baseURL: '/api',
    timeout: 10000
  },
  
  // 应用信息
  app: {
    name: '智政云枢',
    version: '1.0.0',
    description: '基层智慧政务平台'
  }
}
