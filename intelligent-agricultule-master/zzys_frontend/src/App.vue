<template>
  <div id="app">
    <NavigationBar v-if="!$route.meta.hideNav" />
    <router-view></router-view>
  </div>
</template>

<script setup>
import { onMounted } from 'vue'
// import { useRoute } from 'vue-router'
import NavigationBar from './components/navigation/NavigationBar.vue'

// const route = useRoute()

// 在应用启动时初始化一些全局设置
onMounted(() => {
  // 设置页面标题
  document.title = '下曲镇机关平台'
  
  // 设置页面图标（如果有的话）
  const link = document.querySelector("link[rel~='icon']") || document.createElement('link')
  link.rel = 'icon'
  link.href = '/favicon.ico'
  document.getElementsByTagName('head')[0].appendChild(link)
  
  // 初始化主题
  const savedTheme = localStorage.getItem('theme')
  if (savedTheme === 'dark') {
    document.documentElement.classList.add('dark-theme')
  }
})
</script>

<style>
/* 全局样式重置 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

html, body {
  height: 100%;
  font-family: 'PingFang SC', 'Microsoft YaHei', 'Helvetica Neue', Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
}

#app {
  height: 100vh;
  width: 100vw;
  overflow: hidden;
}

/* 滚动条样式 */
::-webkit-scrollbar {
  width: 6px;
  height: 6px;
}

::-webkit-scrollbar-track {
  background: #f1f1f1;
  border-radius: 3px;
}

::-webkit-scrollbar-thumb {
  background: #c1c1c1;
  border-radius: 3px;
}

::-webkit-scrollbar-thumb:hover {
  background: #a8a8a8;
}

/* 深色主题滚动条 */
.dark-theme ::-webkit-scrollbar-track {
  background: #2d2d2d;
}

.dark-theme ::-webkit-scrollbar-thumb {
  background: #555;
}

.dark-theme ::-webkit-scrollbar-thumb:hover {
  background: #777;
}

/* 深色主题全局样式 */
.dark-theme {
  color-scheme: dark;
}

.dark-theme body {
  background-color: #1a1a1a;
  color: #f5f5f5;
}

/* 选择文本样式 */
::selection {
  background-color: #1565C0;
  color: white;
}

.dark-theme ::selection {
  background-color: #64b5f6;
  color: #1a1a1a;
}

/* 焦点样式 */
*:focus {
  outline: none;
}

button:focus,
input:focus,
textarea:focus,
select:focus {
  outline: 2px solid #1565C0;
  outline-offset: 2px;
}

.dark-theme button:focus,
.dark-theme input:focus,
.dark-theme textarea:focus,
.dark-theme select:focus {
  outline-color: #64b5f6;
}

/* 链接样式 */
a {
  color: #1565C0;
  text-decoration: none;
  transition: color 0.2s;
}

a:hover {
  color: #0D47A1;
}

.dark-theme a {
  color: #64b5f6;
}

.dark-theme a:hover {
  color: #90caf9;
}

/* 按钮基础样式 */
button {
  cursor: pointer;
  border: none;
  background: none;
  font-family: inherit;
  font-size: inherit;
  transition: all 0.2s;
}

/* 输入框基础样式 */
input, textarea, select {
  font-family: inherit;
  font-size: inherit;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 8px 12px;
  transition: border-color 0.2s;
}

input:focus, textarea:focus, select:focus {
  border-color: #1565C0;
}

.dark-theme input,
.dark-theme textarea,
.dark-theme select {
  background-color: #2d2d2d;
  border-color: #444;
  color: #f5f5f5;
}

.dark-theme input:focus,
.dark-theme textarea:focus,
.dark-theme select:focus {
  border-color: #64b5f6;
}

/* 禁用元素样式 */
[disabled] {
  opacity: 0.6;
  cursor: not-allowed;
}

/* 加载动画 */
@keyframes spin {
  from {
    transform: rotate(0deg);
  }
  to {
    transform: rotate(360deg);
  }
}

.loading {
  animation: spin 1s linear infinite;
}

/* 淡入动画 */
@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(10px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.fade-in {
  animation: fadeIn 0.3s ease-out;
}

/* 滑入动画 */
@keyframes slideIn {
  from {
    transform: translateX(-100%);
  }
  to {
    transform: translateX(0);
  }
}

.slide-in {
  animation: slideIn 0.3s ease-out;
}

/* 缩放动画 */
@keyframes scaleIn {
  from {
    transform: scale(0.9);
    opacity: 0;
  }
  to {
    transform: scale(1);
    opacity: 1;
  }
}

.scale-in {
  animation: scaleIn 0.2s ease-out;
}

/* 工具类 */
.text-center {
  text-align: center;
}

.text-left {
  text-align: left;
}

.text-right {
  text-align: right;
}

.font-bold {
  font-weight: bold;
}

.font-normal {
  font-weight: normal;
}

.font-light {
  font-weight: 300;
}

.text-primary {
  color: #1565C0;
}

.dark-theme .text-primary {
  color: #64b5f6;
}

.text-secondary {
  color: #666;
}

.dark-theme .text-secondary {
  color: #bbb;
}

.text-success {
  color: #2e7d32;
}

.text-warning {
  color: #ff8f00;
}

.text-error {
  color: #d32f2f;
}

.bg-primary {
  background-color: #1565C0;
  color: white;
}

.bg-secondary {
  background-color: #f5f7fa;
}

.dark-theme .bg-secondary {
  background-color: #2d2d2d;
}

.hidden {
  display: none !important;
}

.visible {
  display: block !important;
}

.flex {
  display: flex;
}

.flex-center {
  display: flex;
  align-items: center;
  justify-content: center;
}

.flex-between {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.flex-column {
  flex-direction: column;
}

.flex-1 {
  flex: 1;
}

.gap-1 {
  gap: 4px;
}

.gap-2 {
  gap: 8px;
}

.gap-3 {
  gap: 12px;
}

.gap-4 {
  gap: 16px;
}

.gap-5 {
  gap: 20px;
}

.p-1 {
  padding: 4px;
}

.p-2 {
  padding: 8px;
}

.p-3 {
  padding: 12px;
}

.p-4 {
  padding: 16px;
}

.p-5 {
  padding: 20px;
}

.m-1 {
  margin: 4px;
}

.m-2 {
  margin: 8px;
}

.m-3 {
  margin: 12px;
}

.m-4 {
  margin: 16px;
}

.m-5 {
  margin: 20px;
}

.mt-1 {
  margin-top: 4px;
}

.mt-2 {
  margin-top: 8px;
}

.mt-3 {
  margin-top: 12px;
}

.mt-4 {
  margin-top: 16px;
}

.mt-5 {
  margin-top: 20px;
}

.mb-1 {
  margin-bottom: 4px;
}

.mb-2 {
  margin-bottom: 8px;
}

.mb-3 {
  margin-bottom: 12px;
}

.mb-4 {
  margin-bottom: 16px;
}

.mb-5 {
  margin-bottom: 20px;
}

.ml-1 {
  margin-left: 4px;
}

.ml-2 {
  margin-left: 8px;
}

.ml-3 {
  margin-left: 12px;
}

.ml-4 {
  margin-left: 16px;
}

.ml-5 {
  margin-left: 20px;
}

.mr-1 {
  margin-right: 4px;
}

.mr-2 {
  margin-right: 8px;
}

.mr-3 {
  margin-right: 12px;
}

.mr-4 {
  margin-right: 16px;
}

.mr-5 {
  margin-right: 20px;
}

.rounded {
  border-radius: 4px;
}

.rounded-lg {
  border-radius: 8px;
}

.rounded-full {
  border-radius: 50%;
}

.shadow {
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}

.shadow-lg {
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.15);
}

.dark-theme .shadow {
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.3);
}

.dark-theme .shadow-lg {
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.5);
}

/* 过渡效果 */
.transition {
  transition: all 0.2s ease;
}

.transition-fast {
  transition: all 0.1s ease;
}

.transition-slow {
  transition: all 0.3s ease;
}

/* 响应式工具类 */
@media (max-width: 768px) {
  .hidden-mobile {
    display: none !important;
  }
  
  .visible-mobile {
    display: block !important;
  }
}

@media (min-width: 769px) {
  .hidden-desktop {
    display: none !important;
  }
  
  .visible-desktop {
    display: block !important;
  }
}

/* 打印样式 */
@media print {
  .no-print {
    display: none !important;
  }
  
  .navigation-container .nav-header,
  .navigation-container .sidebar {
    display: none !important;
  }
  
  .navigation-container .content-area {
    padding: 0 !important;
  }
}

/* 高对比度模式 */
@media (prefers-contrast: high) {
  * {
    border-width: 2px !important;
  }
  
  .nav-item {
    border: 2px solid currentColor !important;
  }
}

/* 减少动画模式 */
@media (prefers-reduced-motion: reduce) {
  *,
  *::before,
  *::after {
    animation-duration: 0.01ms !important;
    animation-iteration-count: 1 !important;
    transition-duration: 0.01ms !important;
  }
}

/* 确保字体正确加载
@font-face {
  font-family: 'PingFang SC';
  font-display: swap;
} */

/* 优化性能 */
* {
  will-change: auto;
}

.nav-item,
.department-card,
.function-card,
.quick-access-item {
  will-change: transform;
}

/* 防止文本选择（某些交互元素） */
.nav-item,
.department-card,
.function-card,
.quick-access-item,
button {
  user-select: none;
  -webkit-user-select: none;
  -moz-user-select: none;
  -ms-user-select: none;
}

/* 允许文本选择（内容区域） */
.dept-description,
.responsibility-text,
.detail-text,
.news-title,
.placeholder-text {
  user-select: text;
  -webkit-user-select: text;
  -moz-user-select: text;
  -ms-user-select: text;
}
</style>
