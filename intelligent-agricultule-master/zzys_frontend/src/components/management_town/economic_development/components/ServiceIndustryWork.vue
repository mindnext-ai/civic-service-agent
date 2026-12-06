<template>
  <div class="service-industry-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h2 class="page-title">服务业（三产）</h2>
        <p class="page-subtitle">负责经营场所台账等工作</p>
      </div>
    </div>

    <!-- 功能内容 -->
    <div class="function-content">
      <!-- 经营场所台账 -->
      <div class="content-section">
        <div class="section-header">
          <h3 class="section-title">经营场所台账</h3>
          <div class="section-actions">
            <button class="btn-primary">场所统计</button>
            <button class="btn-secondary">台账管理</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">场所信息</h4>
            <div class="card-content">
              <div class="premises-types">
                <div class="premises-item">
                  <div class="premises-title">商业网点</div>
                  <div class="premises-desc">商铺、超市、餐饮店等</div>
                </div>
                <div class="premises-item">
                  <div class="premises-title">服务场所</div>
                  <div class="premises-desc">理发店、洗车店、维修店等</div>
                </div>
                <div class="premises-item">
                  <div class="premises-title">文化娱乐</div>
                  <div class="premises-desc">影院、KTV、健身房等</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">台账管理</h4>
            <div class="card-content">
              <ul class="account-list">
                <li>基本信息登记</li>
                <li>证照管理</li>
                <li>经营状况</li>
                <li>安全检查</li>
                <li>卫生监督</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">监管内容</h4>
            <div class="card-content">
              <div class="supervision-types">
                <div class="supervision-item">
                  <div class="supervision-title">日常巡查</div>
                  <div class="supervision-desc">经营秩序、环境卫生等</div>
                </div>
                <div class="supervision-item">
                  <div class="supervision-title">安全管理</div>
                  <div class="supervision-desc">消防安全、治安管理等</div>
                </div>
                <div class="supervision-item">
                  <div class="supervision-title">投诉处理</div>
                  <div class="supervision-desc">投诉登记、处理反馈等</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">统计分析</h4>
            <div class="card-content">
              <ul class="statistics-list">
                <li>场所分布</li>
                <li>行业分类</li>
                <li>经营规模</li>
                <li>从业人员</li>
                <li>营业收入</li>
              </ul>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { onMounted, defineEmits } from 'vue'

// 定义emit
const emit = defineEmits(['update-breadcrumb'])

// 在组件挂载时发送初始面包屑
onMounted(() => {
  emit('update-breadcrumb', '经营场所台账')
})
</script>

<style scoped>
.service-industry-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 20px;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #6c5ce7 0%, #4834d4 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(108, 92, 231, 0.15);
}

.page-title {
  font-size: 24px;
  font-weight: 600;
  margin-bottom: 6px;
}

.page-subtitle {
  font-size: 14px;
  opacity: 0.9;
}

/* 功能内容 */
.function-content {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  border: 1px solid #e9ecef;
  overflow: hidden;
}

.content-section {
  padding: 24px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
  padding-bottom: 16px;
  border-bottom: 1px solid #e9ecef;
}

.section-title {
  font-size: 20px;
  font-weight: 600;
  color: #343a40;
  margin: 0;
}

.section-actions {
  display: flex;
  gap: 12px;
}

.btn-primary {
  background: #6c5ce7;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.btn-primary:hover {
  background: #4834d4;
}

.btn-secondary {
  background: white;
  color: #6c5ce7;
  border: 1px solid #6c5ce7;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-secondary:hover {
  background: #6c5ce7;
  color: white;
}

/* 内容网格 */
.content-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.content-card {
  background: #f8f9fa;
  border-radius: 8px;
  border: 1px solid #e9ecef;
  overflow: hidden;
}

.card-title {
  background: #e9ecef;
  padding: 12px 16px;
  margin: 0;
  font-size: 16px;
  font-weight: 600;
  color: #343a40;
}

.card-content {
  padding: 16px;
}

/* 列表样式 */
.account-list,
.statistics-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.account-list li,
.statistics-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  position: relative;
  padding-left: 20px;
}

.account-list li:last-child,
.statistics-list li:last-child {
  border-bottom: none;
}

.account-list li::before,
.statistics-list li::before {
  content: "•";
  color: #6c5ce7;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 场所和监管类型 */
.premises-types,
.supervision-types {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.premises-item,
.supervision-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.premises-title,
.supervision-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.premises-desc,
.supervision-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .service-industry-page {
    padding: 15px;
  }
  
  .content-grid {
    grid-template-columns: 1fr;
  }
  
  .section-header {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .section-actions {
    margin-top: 12px;
  }
}
</style> 