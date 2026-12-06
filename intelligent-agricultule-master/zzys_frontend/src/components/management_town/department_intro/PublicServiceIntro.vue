<template>
  <DepartmentIntroBase
    header-color="#0984e3"
    :header-icon="Building2"
    title="便民服务中心"
    subtitle="为居民提供便捷、高效的公共服务"
    :responsibilities="responsibilities"
    :work-content="workContent"
    :contact-info="contactInfo"
  />
</template>

<script setup>
import { Building2, Heart, Users, FileText, ClipboardCheck, UserCheck } from 'lucide-vue-next'
import DepartmentIntroBase from './DepartmentIntroBase.vue'

const responsibilities = [
  '为居民提供各类社会福利服务',
  '办理低保、残疾人服务等业务',
  '提供养老服务和政策咨询',
  '协助办理行政审批事项',
  '提供计划生育服务和管理',
  '开展便民服务活动'
]

const workContent = [
  {
    icon: Heart,
    title: '低保救助',
    description: '为困难群众提供最低生活保障，确保基本生活需求'
  },
  {
    icon: Users,
    title: '残疾人服务',
    description: '提供残疾人补贴申请、康复服务等支持'
  },
  {
    icon: FileText,
    title: '养老服务',
    description: '提供养老补贴申请、养老机构推荐等服务'
  },
  {
    icon: ClipboardCheck,
    title: '行政审批',
    description: '协助办理各类行政审批事项，提供政策咨询'
  },
  {
    icon: UserCheck,
    title: '计划生育服务',
    description: '提供计划生育政策咨询、奖励扶助等服务'
  }
]

const contactInfo = {
  phone: '0571-12345678',
  email: 'public.service@example.com',
  address: '浙江省杭州市XX镇便民服务中心'
}
</script> 