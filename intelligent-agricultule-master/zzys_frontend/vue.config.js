const { defineConfig } = require('@vue/cli-service')

module.exports = defineConfig({
  // Only transpile specific dependencies; using an array avoids plugin type errors
  transpileDependencies: [],
  
  // 开发服务器配置
  devServer: {
    port: process.env.VUE_APP_PORT || 3000,
    host: '0.0.0.0',
    open: true,
    proxy: {
      '/api': {
        target: process.env.VUE_APP_API_BASE_URL || 'http://localhost:8080',
        changeOrigin: true,
        pathRewrite: {
          '^/api': '/api'
        }
      },
      '/agent': {
        target: process.env.VUE_APP_AGENT_URL || 'http://localhost:8000',
        changeOrigin: true,
        pathRewrite: {
          '^/agent': ''
        }
      }
    }
  },
  
  // 构建配置
  publicPath: process.env.NODE_ENV === 'production' ? '/' : '/',
  outputDir: 'dist',
  assetsDir: 'static',
  indexPath: 'index.html',
  
  // 生产环境配置
  productionSourceMap: false,
  css: {
    extract: process.env.NODE_ENV === 'production',
    sourceMap: false
  },
  
  // 链式配置
  chainWebpack: config => {
    // 优化构建
    if (process.env.NODE_ENV === 'production') {
      // 压缩图片
      config.module
        .rule('images')
        .test(/\.(gif|png|jpe?g|svg)$/i)
        .use('image-webpack-loader')
        .loader('image-webpack-loader')
        .options({
          mozjpeg: { progressive: true, quality: 65 },
          optipng: { enabled: false },
          pngquant: { quality: [0.65, 0.90], speed: 4 },
          gifsicle: { interlaced: false },
          webp: { quality: 75 }
        })
      
      // 代码分割
      config.optimization.splitChunks({
        chunks: 'all',
        cacheGroups: {
          vendor: {
            name: 'chunk-vendors',
            test: /[\\/]node_modules[\\/]/,
            priority: 10,
            chunks: 'initial'
          },
          common: {
            name: 'chunk-common',
            minChunks: 2,
            priority: 5,
            chunks: 'initial',
            reuseExistingChunk: true
          }
        }
      })
    }
    
    // 别名配置
    config.resolve.alias
      .set('@', require('path').resolve(__dirname, 'src'))
      .set('@components', require('path').resolve(__dirname, 'src/components'))
      .set('@utils', require('path').resolve(__dirname, 'src/utils'))
      .set('@config', require('path').resolve(__dirname, 'src/config'))
      .set('@services', require('path').resolve(__dirname, 'src/services'))

    // 生产构建去除 console.log/debug/info
    if (process.env.NODE_ENV === 'production' &&
        config.optimization.minimizers.has('terser')) {
      config.optimization.minimizer('terser').tap(args => {
        args[0].terserOptions = args[0].terserOptions || {}
        args[0].terserOptions.compress = args[0].terserOptions.compress || {}
        args[0].terserOptions.compress.drop_console = true
        args[0].terserOptions.compress.drop_debugger = true
        return args
      })
    }
  },
  
  // 插件配置
  pluginOptions: {
    // 自动导入组件
    'auto-import': {
      components: [
        'src/components/common',
        'src/components/management_town',
        'src/components/management_village'
      ]
    }
  },
  
  // 环境变量配置
  configureWebpack: {
    resolve: {
      fallback: {
        "path": require.resolve("path-browserify"),
        "os": require.resolve("os-browserify/browser"),
        "crypto": require.resolve("crypto-browserify")
      }
    }
  }
})