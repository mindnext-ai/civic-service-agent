<template>
<div class="government-portal" :class="{ 'reader-mode-active': isReaderMode }">
    <!-- 头部区域 -->
    <header class="header">
    <div class="container header-container">
        <div class="logo-area">
        <img src="/image/government-emblem.png" alt="政府徽标" class="emblem" />
        <h1 class="site-title">下曲镇人民政府</h1>
        </div>
        <div class="top-nav">
        <ul class="external-links">
            <li><a href="#">中国政府网</a></li>
            <li><a href="#">省政府网</a></li>
            <li><a href="#">市政府网</a></li>
            <li><a href="#">无障碍浏览</a></li>
            <li><a href="#">登录</a></li>
            <li><a href="#">繁體版</a></li>
        </ul>

        <div class="search-controls">
            <div class="search-box">
            <input 
                type="text" 
                placeholder="请输入您要搜索的内容" 
                v-model="searchKeyword"
                @keyup.enter="handleSearch"
            />
            <button class="search-btn" @click="handleSearch">
                <i class="search-icon"></i>
            </button>
            </div>
            <button class="reader-mode" @click="toggleReaderMode">长者模式</button>
        </div>
        </div>
    </div>
    </header>

    <!-- 主导航栏 -->
    <nav class="main-nav">
    <div class="container">
        <ul class="nav-links">
        <li><a href="#" :class="{ active: currentPage === 'home' }" @click.prevent="changePage('home')">首页</a></li>
        <li><a href="#" :class="{ active: currentPage === 'government-affairs' }" @click.prevent="changePage('government-affairs')">政务公开</a></li>
        <li><a href="#" :class="{ active: currentPage === 'town-village' }" @click.prevent="changePage('town-village')">镇村情况</a></li>
        <li><a href="#" :class="{ active: currentPage === 'worker-farmer' }" @click.prevent="changePage('worker-farmer')">工农服务</a></li>
        <li><a href="#" :class="{ active: currentPage === 'comprehensive-management' || currentPage === 'town-management' || currentPage === 'party-office' }" @click.prevent="changePage('comprehensive-management')">综合管理</a></li>
        <li><a href="#" :class="{ active: currentPage === 'rural-revitalization' }" @click.prevent="changePage('rural-revitalization')">乡村振兴</a></li>
        </ul>
    </div>
    </nav>

    <!-- 根据当前页面显示不同的内容 -->
    <component 
        :is="currentComponent" 
        :search-keyword="searchKeyword" 
        @search="handleSearch"
        @navigate="handleNavigation"
    ></component>
</div>
</template>

<script setup>
import { ref, computed, markRaw } from 'vue';
import HomePage from '../views/HomePage.vue';
import GovernmentAffairs from '../views/GovernmentAffairs.vue';
import TownVillage from '../views/TownVillage.vue';
import WorkerFarmer from '../views/WorkerFarmer.vue';
import ComprehensiveManagement from '../views/ComprehensiveManagement.vue'; // 导入综合管理组件
import TownManagement from '../views/TownManagement.vue'; // 导入镇级管理组件
import PartyOffice from '../officepage/PartyOffice.vue'; // 导入党政综合办组件
import RuralRevitalization from '../views/RuralRevitalization.vue';
import LoginPage_Town from '../views/LoginPage_Town.vue';
import LoginPage_Village from '../views/LoginPage_Village.vue';

// 搜索相关状态
const searchKeyword = ref('');
const isReaderMode = ref(false);

// 当前页面
const currentPage = ref('home');

// 页面组件映射
const pageComponents = {
    'home': markRaw(HomePage),
    'government-affairs': markRaw(GovernmentAffairs),
    'town-village': markRaw(TownVillage),
    'worker-farmer': markRaw(WorkerFarmer),
    'comprehensive-management': markRaw(ComprehensiveManagement), // 综合管理组件
    'town-management': markRaw(TownManagement), // 镇级管理组件
    'party-office': markRaw(PartyOffice), // 党政综合办组件
    'rural-revitalization': markRaw(RuralRevitalization),
    'login-choose-town': markRaw(LoginPage_Town),
    'login-choose-village': markRaw(LoginPage_Village)
};

// 计算当前应该显示的组件
const currentComponent = computed(() => {
    return pageComponents[currentPage.value];
});

// 切换页面
const changePage = (page) => {
    currentPage.value = page;
    // 切换页面时清空搜索关键词
    searchKeyword.value = '';
    // 滚动到页面顶部
    window.scrollTo(0, 0);
};

// 搜索处理函数
const handleSearch = (keyword) => {
    // 如果传入了关键词参数，则使用传入的值
    if (typeof keyword === 'string') {
    searchKeyword.value = keyword;
    }
    // 这里可以实现全局搜索逻辑
    console.log('全局搜索:', searchKeyword.value);
};

// 长者模式切换函数
const toggleReaderMode = () => {
    isReaderMode.value = !isReaderMode.value;
};

// 处理子组件的导航事件
const handleNavigation = (page) => {
    console.log('收到导航请求:', page);
    changePage(page);
};
</script>

<style>
/* 全局样式 */
body {
margin: 0;
padding: 0;
font-family: "Microsoft YaHei", "SimSun", sans-serif;
color: #333;
line-height: 1.5;
}

.government-portal {
min-height: 100vh;
display: flex;
flex-direction: column;
}

.container {
width: 100%;
max-width: 1500px;
margin: 0 auto;
padding: 0 15px;
}

/* 头部样式 */
.header {
background-color: #fff;
border-bottom: 1px solid #eaeaea;
}

.header-container {
display: flex;
justify-content: space-between;
align-items: center;
}

.logo-area {
display: flex;
align-items: center;
}

.emblem {
width: 60px;
height: 60px;
margin-right: 15px;
}

.site-title {
color: #d9251c;
font-size: 28px;
font-weight: bold;
margin: 0;
}

.top-nav {
display: flex;
flex-direction: column;
align-items: flex-end;
}

.external-links {
display: flex;
list-style: none;
padding: 0;
margin: 0 0 10px 0;
}

.external-links li {
margin-left: 15px;
}

.external-links a {
color: #666;
text-decoration: none;
font-size: 14px;
}

.external-links a:hover {
color: #d9251c;
}

/* 搜索控件容器 */
.search-controls {
display: flex;
align-items: center;
gap: 10px;
}

.search-box {
display: flex;
}

.search-box input {
width: 250px;
height: 36px;
border: 1px solid #4a7eb8;
border-right: none;
padding: 0 10px;
border-radius: 4px 0 0 4px;
}

.search-btn {
width: 40px;
height: 36px;
background-color: #4a7eb8;
border: none;
border-radius: 0 4px 4px 0;
cursor: pointer;
display: flex;
justify-content: center;
align-items: center;
}

.search-icon {
display: inline-block;
width: 16px;
height: 16px;
background-color: transparent;
border: 2px solid #fff;
border-radius: 50%;
position: relative;
}

.search-icon::after {
content: "";
position: absolute;
width: 2px;
height: 8px;
background-color: #fff;
bottom: -6px;
right: -2px;
transform: rotate(45deg);
}

.reader-mode {
background-color: #4a7eb8;
color: #fff;
border: none;
padding: 8px 15px;
border-radius: 4px;
cursor: pointer;
font-size: 14px;
height: 36px;
}

/* 主导航栏样式 */
.main-nav {
background-color: #0e5bae;
padding: 0;
}

.nav-links {
display: flex;
list-style: none;
padding: 0;
margin: 0;
}

.nav-links li {
flex: 1;
text-align: center;
}

.nav-links a {
display: block;
color: #fff;
text-decoration: none;
padding: 15px 0;
font-size: 18px;
font-weight: bold;
}

.nav-links a:hover, .nav-links a.active {
background-color: #0a4a8e;
}

/* 长者模式样式 */
.reader-mode-active {
font-size: 120%;
}

.reader-mode-active .news-title,
.reader-mode-active .nav-links a {
font-size: 120%;
}

/* 响应式设计 */
@media (max-width: 992px) {
.header-container {
    flex-direction: column;
    align-items: flex-start;
}

.top-nav {
    width: 100%;
    margin-top: 15px;
    align-items: flex-start;
}

.external-links {
    width: 100%;
    justify-content: space-between;
    margin-bottom: 15px;
}

.external-links li {
    margin-left: 0;
}

.search-controls {
    width: 100%;
}

.search-box {
    flex: 1;
}

.search-box input {
    width: 100%;
}
}

@media (max-width: 768px) {
.nav-links {
    flex-direction: column;
}

.nav-links a {
    padding: 10px 0;
}

.search-controls {
    flex-direction: column;
    align-items: stretch;
    gap: 10px;
}

.reader-mode {
    width: 100%;
}
}
</style>