import { defineStore } from 'pinia'
import { notificationAPI } from '@/api'

export const useNotificationStore = defineStore('notification', {
  state: () => ({
    notifications: [],
    unreadCount: 0,
    pollingInterval: null,
    eventSource: null,
    lastPollTime: null
  }),

  getters: {
    // 获取未读通知数量（从后端获取或本地计算）
    unreadCountValue: (state) => {
      return state.unreadCount > 0 ? state.unreadCount : state.notifications.filter(item => !item.read).length
    },
    
    // 获取所有通知
    allNotifications: (state) => state.notifications
  },

  actions: {
    // 从后端加载通知列表
    async loadNotifications() {
      try {
        const response = await notificationAPI.getMyNotifications()
        if (response && response.code === 200 && Array.isArray(response.data)) {
          // 转换后端数据格式为前端格式
          this.notifications = response.data.map(notif => ({
            id: notif.id,
            title: notif.title,
            message: notif.message,
            time: formatTimeFromDate(notif.createdTime),
            read: notif.isRead || false,
            type: notif.type || 'info',
            relatedId: notif.relatedId
          }))
        }
      } catch (error) {
        console.error('加载通知失败:', error)
      }
    },
    
    // 获取未读数量
    async loadUnreadCount() {
      try {
        const response = await notificationAPI.getUnreadCount()
        if (response && response.code === 200) {
          this.unreadCount = response.data || 0
        }
      } catch (error) {
        console.error('获取未读数量失败:', error)
      }
    },
    
    // 标记所有为已读
    async markAllAsRead() {
      try {
        const response = await notificationAPI.markAllAsRead()
        if (response && response.code === 200) {
          this.notifications.forEach(notification => {
            notification.read = true
          })
          this.unreadCount = 0
        }
      } catch (error) {
        console.error('标记已读失败:', error)
      }
    },
    
    // 标记单个通知为已读
    async markAsRead(notificationId) {
      try {
        const response = await notificationAPI.markAsRead(notificationId)
        if (response && response.code === 200) {
          const notification = this.notifications.find(n => n.id === notificationId)
          if (notification) {
            notification.read = true
          }
          if (this.unreadCount > 0) {
            this.unreadCount--
          }
        }
      } catch (error) {
        console.error('标记已读失败:', error)
      }
    },
    
    // 删除通知
    async deleteNotification(notificationId) {
      try {
        const response = await notificationAPI.deleteNotification(notificationId)
        if (response && response.code === 200) {
          const index = this.notifications.findIndex(n => n.id === notificationId)
          if (index > -1) {
            this.notifications.splice(index, 1)
            // 如果是未读通知，减少未读数量
            if (this.unreadCount > 0) {
              this.unreadCount--
            }
          }
        }
      } catch (error) {
        console.error('删除通知失败:', error)
      }
    },
    
    // 开始轮询通知（优先 SSE 实时，兜底 30s 轮询）
    startPolling() {
      if (this.pollingInterval) {
        clearInterval(this.pollingInterval)
      }
      this.loadNotifications()
      this.loadUnreadCount()

      // SSE 实时未读数
      try {
        const token = localStorage.getItem('token')
        if (token && window.EventSource) {
          if (this.eventSource) { this.eventSource.close() }
          const es = new EventSource('/api/notifications/stream?token=' + encodeURIComponent(token))
          es.onmessage = (e) => {
            try {
              const d = JSON.parse(e.data || '{}')
              if (typeof d.unread === 'number') {
                this.unreadCount = d.unread
                if (this.unreadCount > this.notifications.filter(n => !n.read).length) {
                  this.loadNotifications()
                }
              }
            } catch (err) { /* ignore */ }
          }
          es.onerror = () => { /* 断开则依赖轮询兜底 */ }
          this.eventSource = es
        }
      } catch (err) { /* ignore */ }

      this.pollingInterval = setInterval(() => {
        this.loadUnreadCount()
        if (this.unreadCount > this.notifications.filter(n => !n.read).length) {
          this.loadNotifications()
        }
      }, 30000)
    },
    
    // 停止轮询
    stopPolling() {
      if (this.pollingInterval) {
        clearInterval(this.pollingInterval)
        this.pollingInterval = null
      }
      if (this.eventSource) {
        this.eventSource.close()
        this.eventSource = null
      }
    },
    
    // 初始化：加载通知并开始轮询
    async init() {
      await this.loadNotifications()
      await this.loadUnreadCount()
      this.startPolling()
    }
  }
})

// 格式化时间（从Date对象）
function formatTime(date) {
  const now = new Date()
  const diff = now - date
  const seconds = Math.floor(diff / 1000)
  const minutes = Math.floor(seconds / 60)
  const hours = Math.floor(minutes / 60)
  const days = Math.floor(hours / 24)
  
  if (seconds < 60) {
    return '刚刚'
  } else if (minutes < 60) {
    return `${minutes}分钟前`
  } else if (hours < 24) {
    return `${hours}小时前`
  } else if (days === 1) {
    return '昨天'
  } else if (days < 7) {
    return `${days}天前`
  } else {
    return date.toLocaleDateString('zh-CN', {
      year: 'numeric',
      month: '2-digit',
      day: '2-digit'
    })
  }
}

// 格式化时间（从后端返回的日期字符串）
function formatTimeFromDate(dateString) {
  if (!dateString) return '未知'
  
  try {
    const date = new Date(dateString)
    return formatTime(date)
  } catch (e) {
    return dateString
  }
}
