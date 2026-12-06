<template>
  <div class="industry-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-content">
        <h2 class="page-title">工业（二产）</h2>
        <p class="page-subtitle">负责小微企业服务等工作</p>
      </div>
    </div>

    <!-- 功能内容 -->
    <div class="function-content">
      <!-- 小微企业服务 -->
      <div class="content-section">
        <div class="section-header">
          <h3 class="section-title">小微企业服务</h3>
          <div class="section-actions">
            <button class="btn-primary">企业统计</button>
            <button class="btn-secondary">服务记录</button>
          </div>
        </div>
        
        <div class="content-grid">
          <div class="content-card">
            <h4 class="card-title">企业信息</h4>
            <div class="card-content">
              <div class="enterprise-types">
                <div class="enterprise-item">
                  <div class="enterprise-title">企业基本信息</div>
                  <div class="enterprise-desc">企业名称、注册资本、经营范围等</div>
                </div>
                <div class="enterprise-item">
                  <div class="enterprise-title">生产经营情况</div>
                  <div class="enterprise-desc">产值、销售、纳税等情况</div>
                </div>
                <div class="enterprise-item">
                  <div class="enterprise-title">用工情况</div>
                  <div class="enterprise-desc">员工人数、工资待遇等</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">服务内容</h4>
            <div class="card-content">
              <ul class="service-list">
                <li>政策咨询</li>
                <li>融资对接</li>
                <li>技术支持</li>
                <li>人才培训</li>
                <li>市场开拓</li>
              </ul>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">扶持政策</h4>
            <div class="card-content">
              <div class="policy-types">
                <div class="policy-item">
                  <div class="policy-title">财税支持</div>
                  <div class="policy-desc">税收优惠、财政补贴等</div>
                </div>
                <div class="policy-item">
                  <div class="policy-title">金融支持</div>
                  <div class="policy-desc">贷款贴息、担保支持等</div>
                </div>
                <div class="policy-item">
                  <div class="policy-title">创新支持</div>
                  <div class="policy-desc">研发补助、技改支持等</div>
                </div>
              </div>
            </div>
          </div>

          <div class="content-card">
            <h4 class="card-title">问题处理</h4>
            <div class="card-content">
              <ul class="problem-list">
                <li>生产经营困难</li>
                <li>融资需求</li>
                <li>技术改造</li>
                <li>环保达标</li>
                <li>安全生产</li>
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
  emit('update-breadcrumb', '小微企业服务')
})
</script>

<style scoped>
.industry-page {
  width: 100%;
  background-color: #f8f9fa;
  min-height: 100vh;
  padding: 20px;
}

/* 页面标题 */
.page-header {
  background: linear-gradient(135deg, #0984e3 0%, #0652DD 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(9, 132, 227, 0.15);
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
  background: #0984e3;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.btn-primary:hover {
  background: #0652DD;
}

.btn-secondary {
  background: white;
  color: #0984e3;
  border: 1px solid #0984e3;
  border-radius: 4px;
  padding: 8px 16px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-secondary:hover {
  background: #0984e3;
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
.service-list,
.problem-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.service-list li,
.problem-list li {
  padding: 8px 0;
  border-bottom: 1px solid #e9ecef;
  position: relative;
  padding-left: 20px;
}

.service-list li:last-child,
.problem-list li:last-child {
  border-bottom: none;
}

.service-list li::before,
.problem-list li::before {
  content: "•";
  color: #0984e3;
  position: absolute;
  left: 0;
  top: 8px;
}

/* 企业和政策类型 */
.enterprise-types,
.policy-types {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.enterprise-item,
.policy-item {
  padding: 12px;
  background: white;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.enterprise-title,
.policy-title {
  font-size: 14px;
  font-weight: 600;
  color: #343a40;
  margin-bottom: 4px;
}

.enterprise-desc,
.policy-desc {
  font-size: 12px;
  color: #6c757d;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .industry-page {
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