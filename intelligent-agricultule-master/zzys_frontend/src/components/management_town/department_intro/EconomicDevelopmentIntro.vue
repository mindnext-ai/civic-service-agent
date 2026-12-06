<template>
  <DepartmentIntroBase
    header-color="#2980b9"
    :header-icon="TrendingUp"
    title="经济发展办公室"
    subtitle="推动经济发展，促进产业升级"
    :responsibilities="responsibilities"
    :work-content="workContent"
    :contact-info="contactInfo"
  />
</template>

<script setup>
import { TrendingUp, LineChart, Building2, Briefcase, Target, FileText } from 'lucide-vue-next'
import DepartmentIntroBase from './DepartmentIntroBase.vue'

const responsibilities = [
  '制定经济发展规划',
  '管理重点项目建设',
  '开展招商引资工作',
  '推进产业转型升级',
  '促进企业创新发展',
  '优化营商环境'
]

const workContent = [
  {
    icon: LineChart,
    title: '发展规划',
    description: '制定经济发展规划，明确发展方向'
  },
  {
    icon: Building2,
    title: '项目管理',
    description: '跟踪重点项目建设，推进项目落地'
  },
  {
    icon: Briefcase,
    title: '招商引资',
    description: '引进优质项目，促进经济发展'
  },
  {
    icon: Target,
    title: '产业升级',
    description: '推动产业转型，优化产业结构'
  },
  {
    icon: FileText,
    title: '政策支持',
    description: '落实扶持政策，服务企业发展'
  }
]

const contactInfo = {
  phone: '0571-12345683',
  email: 'economic.dev@example.com',
  address: '浙江省杭州市XX镇经济发展办公室'
}
</script> 