<template>
  <DepartmentIntroBase
    header-color="#27ae60"
    :header-icon="Shield"
    title="退役军人服务站"
    subtitle="服务退役军人，保障军人权益"
    :responsibilities="responsibilities"
    :work-content="workContent"
    :contact-info="contactInfo"
  />
</template>

<script setup>
import { Shield, ClipboardList, Heart, Briefcase, Award, FileText } from 'lucide-vue-next'
import DepartmentIntroBase from './DepartmentIntroBase.vue'

const responsibilities = [
  '退役军人信息采集和管理',
  '优抚对象认定和待遇发放',
  '退役军人就业创业服务',
  '退役军人权益维护',
  '军属优待服务',
  '拥军优属工作'
]

const workContent = [
  {
    icon: ClipboardList,
    title: '信息管理',
    description: '做好退役军人信息采集、档案管理工作'
  },
  {
    icon: Heart,
    title: '优抚服务',
    description: '落实优抚政策，保障优抚对象待遇'
  },
  {
    icon: Briefcase,
    title: '就业创业',
    description: '提供就业指导、培训和创业扶持'
  },
  {
    icon: Award,
    title: '权益维护',
    description: '维护退役军人合法权益，解决实际困难'
  },
  {
    icon: FileText,
    title: '政策咨询',
    description: '提供退役军人相关政策咨询和解读'
  }
]

const contactInfo = {
  phone: '0571-12345680',
  email: 'veteran.service@example.com',
  address: '浙江省杭州市XX镇退役军人服务站'
}
</script> 