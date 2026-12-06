<template>
  <DepartmentIntroBase
    header-color="#e74c3c"
    :header-icon="Users"
    title="党群服务中心"
    subtitle="加强党建引领，服务群众需求"
    :responsibilities="responsibilities"
    :work-content="workContent"
    :contact-info="contactInfo"
  />
</template>

<script setup>
import { Users, BookOpen, HandHeart, Calendar, UserPlus, Flag } from 'lucide-vue-next'
import DepartmentIntroBase from './DepartmentIntroBase.vue'

const responsibilities = [
  '开展党员教育培训工作',
  '组织党建活动和主题教育',
  '管理志愿服务工作',
  '开展群众文化活动',
  '提供党务政务咨询服务',
  '建设党群活动阵地'
]

const workContent = [
  {
    icon: BookOpen,
    title: '党员教育',
    description: '开展党员学习培训，提高党性修养'
  },
  {
    icon: HandHeart,
    title: '志愿服务',
    description: '组织开展各类志愿服务活动，服务群众需求'
  },
  {
    icon: Calendar,
    title: '主题活动',
    description: '策划组织各类主题党日活动和文化活动'
  },
  {
    icon: UserPlus,
    title: '党员发展',
    description: '做好入党积极分子培养和党员发展工作'
  },
  {
    icon: Flag,
    title: '阵地建设',
    description: '建设和管理党群活动场所，提供活动平台'
  }
]

const contactInfo = {
  phone: '0571-12345679',
  email: 'party.service@example.com',
  address: '浙江省杭州市XX镇党群服务中心'
}
</script> 