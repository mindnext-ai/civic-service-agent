import { defineStore } from 'pinia'
import { authAPI } from '@/api'

// 防御性解析本地存储的用户信息，避免 'undefined' 或损坏的 JSON 导致崩溃
function getInitialUserFromStorage() {
  const raw = localStorage.getItem('user')
  if (!raw || raw === 'undefined' || raw === 'null') {
    return null
  }
  try {
    return JSON.parse(raw)
  } catch (e) {
    // 数据损坏，清理并回退为 null
    try { localStorage.removeItem('user') } catch (_) { /* ignore storage removal failure */ }
    return null
  }
}

export const useUserStore = defineStore('user', {
  state: () => ({
    token: localStorage.getItem('token') || '',
    user: getInitialUserFromStorage(),
    isLoggedIn: !!localStorage.getItem('token')
  }),

  getters: {
    // 获取用户信息
    getUserInfo: (state) => state.user,
    
    // 检查是否已登录
    isAuthenticated: (state) => state.isLoggedIn,
    
    // 获取用户权限
    getUserPermissions: (state) => state.user?.permissions || []
  },

  actions: {
    // 用户登录
    async login(credentials) {
      try {
        const response = await authAPI.login(credentials)
        if (response.code === 200) {
          // 保存令牌
          this.token = response.data.token
          this.isLoggedIn = true

          // 先保存token，随后获取当前用户信息（包含角色与所属村）
          localStorage.setItem('token', this.token)

          try {
            const me = await authAPI.getCurrentUser()
            if (me.code === 200) {
              this.user = me.data
              localStorage.setItem('user', JSON.stringify(this.user))
            } else {
              // 回退：若无法获取用户信息，清理登录状态
              this.user = null
              this.isLoggedIn = false
              localStorage.removeItem('token')
              localStorage.removeItem('user')
              return { success: false, message: me.message || '获取用户信息失败' }
            }
          } catch (e) {
            this.user = null
            this.isLoggedIn = false
            localStorage.removeItem('token')
            localStorage.removeItem('user')
            return { success: false, message: e.message || '获取用户信息失败' }
          }

          return { success: true, message: response.message }
        } else {
          return { success: false, message: response.message }
        }
      } catch (error) {
        return { success: false, message: error.message || '登录失败' }
      }
    },

    // 用户登出
    async logout() {
      try {
        await authAPI.logout()
      } catch (error) {
        console.error('登出请求失败:', error)
      } finally {
        // 清除本地状态
        this.token = ''
        this.user = null
        this.isLoggedIn = false
        
        // 清除本地存储
        localStorage.removeItem('token')
        localStorage.removeItem('user')
      }
    },

    // 获取当前用户信息
    async getCurrentUser() {
      try {
        const response = await authAPI.getCurrentUser()
        if (response.code === 200) {
          this.user = response.data
          localStorage.setItem('user', JSON.stringify(this.user))
          return { success: true, data: response.data }
        } else {
          return { success: false, message: response.message }
        }
      } catch (error) {
        return { success: false, message: error.message || '获取用户信息失败' }
      }
    },

    // 检查token是否有效
    async checkToken() {
      if (!this.token) {
        return false
      }
      
      try {
        const response = await authAPI.getCurrentUser()
        return response.code === 200
      } catch (error) {
        // token无效，清除本地状态
        this.logout()
        return false
      }
    }
  }
})
