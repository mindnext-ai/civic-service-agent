<template>
  <div class="dialog-overlay" v-if="isVisible" @click="closeDialog">
    <div class="dialog-content" @click.stop>
      <div class="dialog-header" :style="{ background: headerColor }">
        <component :is="headerIcon" class="header-icon" />
        <div class="header-text">
          <h2>{{ title }}</h2>
          <p>{{ subtitle }}</p>
        </div>
        <button class="close-button" @click="closeDialog">
          <X />
        </button>
      </div>

      <div class="dialog-body">
        <div class="section">
          <h3>部门职责</h3>
          <ul class="responsibilities-list">
            <li v-for="(item, index) in responsibilities" :key="index">
              <CheckCircle2 class="list-icon" />
              <span>{{ item }}</span>
            </li>
          </ul>
        </div>

        <div class="section">
          <h3>工作内容</h3>
          <div class="work-grid">
            <div v-for="(item, index) in workContent" :key="index" class="work-item">
              <component :is="item.icon" class="work-icon" />
              <div class="work-text">
                <h4>{{ item.title }}</h4>
                <p>{{ item.description }}</p>
              </div>
            </div>
          </div>
        </div>

        <div class="section">
          <h3>联系方式</h3>
          <div class="contact-info">
            <div class="contact-item">
              <Phone class="contact-icon" />
              <span>{{ contactInfo.phone }}</span>
            </div>
            <div class="contact-item">
              <Mail class="contact-icon" />
              <span>{{ contactInfo.email }}</span>
            </div>
            <div class="contact-item">
              <MapPin class="contact-icon" />
              <span>{{ contactInfo.address }}</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { X, CheckCircle2, Phone, Mail, MapPin } from 'lucide-vue-next'

// defineProps({
//   isVisible: {
//     type: Boolean,
//     required: true
//   },
//   headerColor: {
//     type: String,
//     required: true
//   },
//   headerIcon: {
//     type: Object,
//     required: true
//   },
//   title: {
//     type: String,
//     required: true
//   },
//   subtitle: {
//     type: String,
//     required: true
//   },
//   responsibilities: {
//     type: Array,
//     required: true
//   },
//   workContent: {
//     type: Array,
//     required: true
//   },
//   contactInfo: {
//     type: Object,
//     required: true
//   }
// })

// const emit = defineEmits(['close'])

const closeDialog = () => {
  // emit('close')
}
</script>

<style scoped>
.dialog-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
}

.dialog-content {
  background: white;
  border-radius: 12px;
  width: 90%;
  max-width: 800px;
  max-height: 90vh;
  overflow: hidden;
  display: flex;
  flex-direction: column;
}

.dialog-header {
  padding: 24px;
  color: white;
  display: flex;
  align-items: center;
  position: relative;
}

.header-icon {
  width: 32px;
  height: 32px;
  margin-right: 16px;
}

.header-text {
  flex: 1;
}

.header-text h2 {
  margin: 0;
  font-size: 24px;
}

.header-text p {
  margin: 4px 0 0 0;
  opacity: 0.9;
  font-size: 14px;
}

.close-button {
  background: none;
  border: none;
  color: white;
  cursor: pointer;
  padding: 8px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: background 0.3s;
}

.close-button:hover {
  background: rgba(255, 255, 255, 0.1);
}

.dialog-body {
  padding: 24px;
  overflow-y: auto;
}

.section {
  margin-bottom: 32px;
}

.section h3 {
  color: #2c3e50;
  margin: 0 0 16px 0;
  font-size: 20px;
}

.responsibilities-list {
  list-style: none;
  padding: 0;
  margin: 0;
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 12px;
}

.responsibilities-list li {
  display: flex;
  align-items: center;
  color: #2c3e50;
}

.list-icon {
  width: 20px;
  height: 20px;
  margin-right: 8px;
  color: #2ecc71;
}

.work-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
}

.work-item {
  display: flex;
  align-items: flex-start;
  padding: 16px;
  border: 1px solid #e9ecef;
  border-radius: 8px;
}

.work-icon {
  width: 24px;
  height: 24px;
  margin-right: 12px;
  color: #3498db;
}

.work-text h4 {
  margin: 0 0 8px 0;
  color: #2c3e50;
  font-size: 16px;
}

.work-text p {
  margin: 0;
  color: #7f8c8d;
  line-height: 1.5;
  font-size: 14px;
}

.contact-info {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 16px;
}

.contact-item {
  display: flex;
  align-items: center;
  color: #2c3e50;
}

.contact-icon {
  width: 20px;
  height: 20px;
  margin-right: 12px;
  color: #3498db;
}
</style> 