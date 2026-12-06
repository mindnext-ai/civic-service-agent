<template>
  <DepartmentIntroBase
    header-color="#8e44ad"
    :header-icon="Scale"
    title="行政执法办公室"
    subtitle="维护法制秩序，保障公平正义"
    :responsibilities="responsibilities"
    :work-content="workContent"
    :contact-info="contactInfo"
  />
</template>

<script setup>
import { Scale, Gavel, FileCheck, Search, GraduationCap, FileSpreadsheet } from 'lucide-vue-next'
import DepartmentIntroBase from './DepartmentIntroBase.vue'

const responsibilities = [
  '执行行政执法工作',
  '开展法律文书审查',
  '进行行政检查和监督',
  '组织执法培训',
  '处理行政复议和诉讼',
  '开展法制宣传教育'
]

const workContent = [
  {
    icon: Gavel,
    title: '行政执法',
    description: '依法开展行政执法活动，维护法制秩序'
  },
  {
    icon: FileCheck,
    title: '法律审查',
    description: '审查行政执法文书，确保依法行政'
  },
  {
    icon: Search,
    title: '行政检查',
    description: '开展行政检查，监督违法行为'
  },
  {
    icon: GraduationCap,
    title: '执法培训',
    description: '组织执法人员培训，提高执法水平'
  },
  {
    icon: FileSpreadsheet,
    title: '案件处理',
    description: '处理行政案件，维护公平正义'
  }
]

const contactInfo = {
  phone: '0571-12345682',
  email: 'law.enforcement@example.com',
  address: '浙江省杭州市XX镇行政执法办公室'
}
</script> 