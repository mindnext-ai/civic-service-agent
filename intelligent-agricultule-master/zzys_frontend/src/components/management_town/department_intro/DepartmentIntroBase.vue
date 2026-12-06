<template>
  <div class="department-intro">
    <div class="intro-header" :style="{ background: headerColor }">
      <component :is="headerIcon" class="header-icon" />
      <div class="header-content">
        <h1>{{ title }}</h1>
        <p>{{ subtitle }}</p>
      </div>
    </div>

    <div class="intro-content">
      <div class="content-section">
        <h2>部门职责</h2>
        <div class="responsibilities">
          <div v-for="(item, index) in responsibilities" :key="index" class="responsibility-item">
            <CheckCircle2 class="item-icon" />
            <span>{{ item }}</span>
          </div>
        </div>
      </div>

      <div class="content-section">
        <h2>工作内容</h2>
        <div class="work-content">
          <div v-for="(item, index) in workContent" :key="index" class="work-item">
            <component :is="item.icon" class="item-icon" />
            <div class="work-item-content">
              <h3>{{ item.title }}</h3>
              <p>{{ item.description }}</p>
            </div>
          </div>
        </div>
      </div>

      <div class="content-section">
        <h2>联系方式</h2>
        <div class="contact-info">
          <div class="contact-item">
            <Phone class="item-icon" />
            <span>{{ contactInfo.phone }}</span>
          </div>
          <div class="contact-item">
            <Mail class="item-icon" />
            <span>{{ contactInfo.email }}</span>
          </div>
          <div class="contact-item">
            <MapPin class="item-icon" />
            <span>{{ contactInfo.address }}</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { defineProps } from 'vue'
import { CheckCircle2, Phone, Mail, MapPin } from 'lucide-vue-next'

defineProps({
  headerColor: {
    type: String,
    default: '#0984e3'
  },
  headerIcon: {
    type: Object,
    required: true
  },
  title: {
    type: String,
    required: true
  },
  subtitle: {
    type: String,
    required: true
  },
  responsibilities: {
    type: Array,
    required: true
  },
  workContent: {
    type: Array,
    required: true
  },
  contactInfo: {
    type: Object,
    required: true
  }
})
</script>

<style scoped>
.department-intro {
  min-height: 100vh;
  background: #f8f9fa;
}

.intro-header {
  padding: 48px 24px;
  color: white;
  display: flex;
  align-items: center;
  gap: 24px;
}

.header-icon {
  width: 48px;
  height: 48px;
}

.header-content h1 {
  margin: 0 0 8px 0;
  font-size: 32px;
}

.header-content p {
  margin: 0;
  font-size: 16px;
  opacity: 0.9;
}

.intro-content {
  padding: 32px 24px;
  max-width: 1200px;
  margin: 0 auto;
}

.content-section {
  background: white;
  border-radius: 12px;
  padding: 24px;
  margin-bottom: 24px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.05);
}

.content-section h2 {
  color: #2d3436;
  margin: 0 0 20px 0;
  font-size: 24px;
}

.responsibilities {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 16px;
}

.responsibility-item {
  display: flex;
  align-items: center;
  gap: 12px;
  color: #2d3436;
}

.work-content {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 24px;
}

.work-item {
  display: flex;
  gap: 16px;
  padding: 16px;
  border: 1px solid #e9ecef;
  border-radius: 8px;
}

.item-icon {
  width: 24px;
  height: 24px;
  color: #0984e3;
}

.work-item-content h3 {
  margin: 0 0 8px 0;
  color: #2d3436;
  font-size: 18px;
}

.work-item-content p {
  margin: 0;
  color: #636e72;
  line-height: 1.5;
}

.contact-info {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 16px;
}

.contact-item {
  display: flex;
  align-items: center;
  gap: 12px;
  color: #2d3436;
}
</style> 