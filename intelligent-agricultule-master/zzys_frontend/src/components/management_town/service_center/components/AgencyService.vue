<template>
  <div class="agency-service">
    <div class="page-header">
      <h1>代办服务</h1>
      <p>为群众提供便捷的政务代办服务</p>
    </div>

    <div class="service-grid">
      <div v-for="service in services" :key="service.id" class="service-card">
        <div class="card-icon">
          <component :is="service.icon" />
        </div>
        <div class="card-content">
          <h3>{{ service.title }}</h3>
          <p>{{ service.description }}</p>
          <button class="btn-primary" @click="handleServiceRequest(service)">
            申请服务
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { FileText, FileCheck, Clock, Users } from 'lucide-vue-next'

const services = [
  {
    id: 1,
    icon: FileText,
    title: '证照代办',
    description: '提供各类证件、执照的代办服务'
  },
  {
    id: 2,
    icon: FileCheck,
    title: '审批代办',
    description: '协助办理行政审批事项'
  },
  {
    id: 3,
    icon: Clock,
    title: '预约服务',
    description: '提供政务服务预约和咨询'
  },
  {
    id: 4,
    icon: Users,
    title: '特殊群体服务',
    description: '为老年人、残疾人等提供上门代办'
  }
]

const handleServiceRequest = (service) => {
  // 处理服务申请逻辑
  console.log('申请服务:', service.title)
}
</script>

<style scoped>
.agency-service {
  padding: 24px;
}

.page-header {
  margin-bottom: 32px;
  text-align: center;
}

.page-header h1 {
  font-size: 28px;
  color: #2c3e50;
  margin-bottom: 8px;
}

.page-header p {
  color: #7f8c8d;
  font-size: 16px;
}

.service-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 24px;
}

.service-card {
  background: white;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  display: flex;
  gap: 16px;
}

.card-icon {
  color: #3498db;
}

.card-content {
  flex: 1;
}

.card-content h3 {
  margin: 0 0 8px 0;
  color: #2c3e50;
  font-size: 18px;
}

.card-content p {
  margin: 0 0 16px 0;
  color: #7f8c8d;
  line-height: 1.5;
}

.btn-primary {
  background: #3498db;
  color: white;
  border: none;
  padding: 8px 16px;
  border-radius: 6px;
  cursor: pointer;
  font-size: 14px;
  transition: background 0.3s;
}

.btn-primary:hover {
  background: #2980b9;
}
</style> 