<template>
<div class="organization-page">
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
            <li><a href="#">登录</a></li>
        </ul>
        </div>
    </div>
    </header>

    <!-- 主导航栏 -->
    <nav class="main-nav">
    <div class="container">
        <ul class="nav-links">
        <li><a href="#">首页</a></li>
        <li><a href="#">政务公开</a></li>
        <li><a href="#">镇村情况</a></li>
        <li><a href="#">工农服务</a></li>
        <li><a href="#">综合管理</a></li>
        <li><a href="#">乡村振兴</a></li>
        </ul>
    </div>
    </nav>

    <!-- 面包屑导航 -->
    <div class="breadcrumb-container">
    <div class="container">
        <div class="breadcrumb">
        <a href="#">首页</a>
        <span class="separator">></span>
        <a href="#">镇级管理</a>
        <span class="separator">></span>
        <span class="current">党政综合办</span>
        </div>
    </div>
    </div>

    <!-- 主要内容区域 -->
    <main class="main-content">
    <div class="container">
        <div class="content-wrapper">
        <!-- 返回按钮 -->
        <div class="back-button">
            <a href="#" class="back-link">
            <i class="icon-arrow-left"></i> 返回
            </a>
        </div>

        <!-- 组织结构表格 -->
        <div class="organization-table-container">
            <table class="organization-table">
            <thead>
                <tr>
                <th class="org-column">组织机构</th>
                <th class="duty-column">岗位职责</th>
                <th class="dept-column">对应具有部门（单位）</th>
                <th class="internal-column">对应内设机构</th>
                </tr>
            </thead>
            <tbody>
                <!-- 第一行：主任和副主任照片 -->
                <tr>
                <td rowspan="6" class="photo-cell">
                    <div class="staff-photos">
                    <div class="staff-row">
                        <div class="staff-position">主任</div>
                        <div class="staff-photo">
                        <img src="/image/staff/director.jpg" alt="主任照片" />
                        </div>
                    </div>
                    <div class="staff-row deputy-directors">
                        <div class="staff-position">副主任</div>
                        <div class="staff-photo">
                        <img src="/image/staff/deputy1.jpg" alt="副主任照片" />
                        </div>
                        <div class="staff-photo">
                        <img src="/image/staff/deputy2.jpg" alt="副主任照片" />
                        </div>
                    </div>
                    <div class="staff-row members-row1">
                        <div class="staff-position">成员</div>
                        <div class="staff-photo">
                        <img src="/image/staff/member1.jpg" alt="成员照片" />
                        </div>
                        <div class="staff-photo">
                        <img src="/image/staff/member2.jpg" alt="成员照片" />
                        </div>
                        <div class="staff-photo">
                        <img src="/image/staff/member3.jpg" alt="成员照片" />
                        </div>
                        <div class="staff-photo">
                        <img src="/image/staff/member4.jpg" alt="成员照片" />
                        </div>
                    </div>
                    <div class="staff-row members-row2">
                        <div class="staff-position">成员</div>
                        <div class="staff-photo">
                        <img src="/image/staff/member5.jpg" alt="成员照片" />
                        </div>
                        <div class="staff-photo empty-photo"></div>
                        <div class="staff-photo empty-photo"></div>
                        <div class="staff-photo empty-photo"></div>
                    </div>
                    </div>
                </td>
                <td>负责人民武装部和国防动员工作具体事务。</td>
                <td>县人武部</td>
                <td>军事科</td>
                </tr>
                <tr>
                <td></td>
                <td>县发展和改革局</td>
                <td>国防动员股</td>
                </tr>
                <tr>
                <td>负责人大、政协具体事务。</td>
                <td>县人大常委会</td>
                <td>代表工作委员会</td>
                </tr>
                <tr>
                <td></td>
                <td>县政协</td>
                <td>办公室</td>
                </tr>
                <tr>
                <td></td>
                <td>县委办公室</td>
                <td>文书股（法规股）</td>
                </tr>
                <tr>
                <td></td>
                <td>县委办公室</td>
                <td>信息股</td>
                </tr>
                <tr>
                <td>负责乡镇委、政府机关公文收发、材料撰写和信息编报等日常工作。</td>
                <td>县人民政府办公室</td>
                <td>文书机要股</td>
                </tr>
                <tr>
                <td></td>
                <td>县人民政府办公室</td>
                <td>政研信息股</td>
                </tr>
                <tr>
                <td>负责保密、档案工作。</td>
                <td>县委办公室</td>
                <td>机要保密室</td>
                </tr>
                <tr>
                <td></td>
                <td>县档案馆</td>
                <td>收集征集股</td>
                </tr>
                <tr>
                <td>负责财务工作。</td>
                <td>县财政局</td>
                <td>预算股</td>
                </tr>
                <tr>
                <td></td>
                <td>县机关事务服务中心</td>
                <td>财务股</td>
                </tr>
                <tr>
                <td>负责固定资产管理和后勤服务。</td>
                <td>县机关事务服务中心</td>
                <td>行政股</td>
                </tr>
                <tr>
                <td></td>
                <td>县机关事务服务中心</td>
                <td>办公用房服务股</td>
                </tr>
                <tr>
                <td></td>
                <td>县财政局</td>
                <td>国资股</td>
                </tr>
            </tbody>
            </table>
        </div>
        </div>
    </div>
    </main>

    <!-- 页脚 -->
    <footer class="footer">
    <div class="container">
        <div class="footer-content">
        <p>版权所有 © 2025 下曲镇人民政府 | 地址：山西省文水县下曲镇 | 联系电话：0358-1234567</p>
        </div>
    </div>
    </footer>
</div>
</template>

<script setup>
// 组件逻辑可以在这里添加
</script>

<style scoped>
/* 全局样式 */
.organization-page {
font-family: "Microsoft YaHei", "SimSun", sans-serif;
color: #333;
line-height: 1.5;
background-color: #f5f5f5;
}

.container {
width: 100%;
max-width: 1200px;
margin: 0 auto;
padding: 0 15px;
}

/* 头部样式 */
.header {
background-color: #fff;
padding: 15px 0;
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
align-items: center;
}

.external-links {
display: flex;
list-style: none;
padding: 0;
margin: 0;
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

.nav-links a:hover {
background-color: #0a4a8e;
}

/* 面包屑导航 */
.breadcrumb-container {
background-color: #fff;
padding: 10px 0;
border-bottom: 1px solid #e0e0e0;
margin-bottom: 20px;
}

.breadcrumb {
font-size: 14px;
color: #666;
}

.breadcrumb a {
color: #666;
text-decoration: none;
}

.breadcrumb a:hover {
color: #0e5bae;
}

.breadcrumb .separator {
margin: 0 5px;
}

.breadcrumb .current {
color: #0e5bae;
}

/* 主要内容区域 */
.main-content {
padding: 20px 0 40px;
}

.content-wrapper {
background-color: #fff;
border-radius: 4px;
box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
padding: 20px;
}

/* 返回按钮 */
.back-button {
margin-bottom: 20px;
}

.back-link {
display: inline-flex;
align-items: center;
color: #0e5bae;
text-decoration: none;
font-size: 14px;
}

.icon-arrow-left::before {
content: "←";
margin-right: 5px;
}

/* 组织结构表格 */
.organization-table-container {
overflow-x: auto;
}

.organization-table {
width: 100%;
border-collapse: collapse;
border: 1px solid #ddd;
}

.organization-table th,
.organization-table td {
border: 1px solid #ddd;
padding: 10px;
text-align: center;
vertical-align: middle;
}

.organization-table th {
background-color: #f5f5f5;
font-weight: bold;
color: #0e5bae;
}

.org-column {
width: 25%;
}

.duty-column {
width: 30%;
}

.dept-column {
width: 20%;
}

.internal-column {
width: 25%;
}

/* 照片单元格 */
.photo-cell {
padding: 0;
vertical-align: top;
}

.staff-photos {
display: flex;
flex-direction: column;
gap: 0;
}

.staff-row {
display: flex;
flex-direction: column;
align-items: center;
padding: 10px;
border-bottom: 1px solid #ddd;
}

.staff-row:last-child {
border-bottom: none;
}

.staff-position {
font-weight: bold;
margin-bottom: 10px;
}

.deputy-directors {
display: flex;
flex-direction: row;
justify-content: center;
flex-wrap: wrap;
}

.deputy-directors .staff-position {
width: 100%;
text-align: center;
}

.members-row1, .members-row2 {
display: flex;
flex-direction: row;
justify-content: center;
flex-wrap: wrap;
}

.members-row1 .staff-position, .members-row2 .staff-position {
width: 100%;
text-align: center;
}

.staff-photo {
width: 80px;
height: 100px;
margin: 5px;
border: 1px solid #ddd;
overflow: hidden;
}

.staff-photo img {
width: 100%;
height: 100%;
object-fit: cover;
}

.empty-photo {
background-color: #f9f9f9;
}

/* 页脚 */
.footer {
background-color: #333;
color: #fff;
padding: 20px 0;
text-align: center;
font-size: 14px;
}

.footer-content p {
margin: 0;
}

/* 响应式设计 */
@media (max-width: 992px) {
.organization-table th,
.organization-table td {
    padding: 8px;
    font-size: 14px;
}

.staff-photo {
    width: 70px;
    height: 90px;
}
}

@media (max-width: 768px) {
.header-container {
    flex-direction: column;
    align-items: flex-start;
}

.top-nav {
    margin-top: 15px;
}

.nav-links {
    flex-direction: column;
}

.nav-links a {
    padding: 10px 0;
}

.organization-table {
    font-size: 12px;
}

.staff-photo {
    width: 60px;
    height: 80px;
}
}
</style>