<template>
  <div class="base-component">
    <slot />
  </div>
</template>

<script>
import { defineComponent } from 'vue'
import { useStore } from 'vuex'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'

/**
 * 基础组件类
 * 提供所有组件的通用功能
 */
export default defineComponent({
  name: 'BaseComponent',
  setup() {
    const store = useStore()
    const router = useRouter()

    /**
     * 显示成功消息
     */
    const showSuccess = (message) => {
      ElMessage.success(message)
    }

    /**
     * 显示错误消息
     */
    const showError = (message) => {
      ElMessage.error(message)
    }

    /**
     * 显示警告消息
     */
    const showWarning = (message) => {
      ElMessage.warning(message)
    }

    /**
     * 显示信息消息
     */
    const showInfo = (message) => {
      ElMessage.info(message)
    }

    /**
     * 显示确认对话框
     */
    const showConfirm = (message, title = '确认') => {
      return ElMessageBox.confirm(message, title, {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
    }

    /**
     * 显示提示对话框
     */
    const showPrompt = (message, title = '提示', inputType = 'text') => {
      return ElMessageBox.prompt(message, title, {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        inputType
      })
    }

    /**
     * 显示加载状态
     */
    const showLoading = (text = '加载中...') => {
      return ElLoading.service({
        lock: true,
        text,
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      })
    }

    /**
     * 获取当前用户信息
     */
    const getCurrentUser = () => {
      return store.getters['user/currentUser']
    }

    /**
     * 检查用户权限
     */
    const hasPermission = (permission) => {
      const user = getCurrentUser()
      if (!user) return false
      return user.permissions && user.permissions.includes(permission)
    }

    /**
     * 检查用户角色
     */
    const hasRole = (role) => {
      const user = getCurrentUser()
      if (!user) return false
      return user.role === role
    }

    /**
     * 跳转到指定页面
     */
    const navigateTo = (path) => {
      router.push(path)
    }

    /**
     * 返回上一页
     */
    const goBack = () => {
      router.go(-1)
    }

    /**
     * 刷新当前页面
     */
    const refresh = () => {
      router.go(0)
    }

    /**
     * 格式化文件大小
     */
    const formatFileSize = (bytes) => {
      if (bytes === 0) return '0 B'
      const k = 1024
      const sizes = ['B', 'KB', 'MB', 'GB']
      const i = Math.floor(Math.log(bytes) / Math.log(k))
      return parseFloat((bytes / Math.pow(k, i)).toFixed(2)) + ' ' + sizes[i]
    }

    /**
     * 格式化数字
     */
    const formatNumber = (num, decimals = 2) => {
      if (num === null || num === undefined) return '0'
      return Number(num).toFixed(decimals)
    }

    /**
     * 格式化百分比
     */
    const formatPercent = (num, decimals = 2) => {
      if (num === null || num === undefined) return '0%'
      return (Number(num) * 100).toFixed(decimals) + '%'
    }

    /**
     * 防抖函数
     */
    const debounce = (func, wait) => {
      let timeout
      return function executedFunction(...args) {
        const later = () => {
          clearTimeout(timeout)
          func(...args)
        }
        clearTimeout(timeout)
        timeout = setTimeout(later, wait)
      }
    }

    /**
     * 节流函数
     */
    const throttle = (func, limit) => {
      let inThrottle
      return function executedFunction(...args) {
        if (!inThrottle) {
          func.apply(this, args)
          inThrottle = true
          setTimeout(() => inThrottle = false, limit)
        }
      }
    }

    return {
      // 消息提示
      showSuccess,
      showError,
      showWarning,
      showInfo,
      showConfirm,
      showPrompt,
      showLoading,
      
      // 用户相关
      getCurrentUser,
      hasPermission,
      hasRole,
      
      // 路由相关
      navigateTo,
      goBack,
      refresh,
      
      // 工具函数
      formatFileSize,
      formatNumber,
      formatPercent,
      debounce,
      throttle
    }
  }
})
</script>

<style scoped>
.base-component {
  /* 基础组件样式 */
}
</style>










