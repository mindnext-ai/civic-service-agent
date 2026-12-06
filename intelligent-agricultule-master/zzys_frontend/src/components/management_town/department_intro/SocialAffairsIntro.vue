<template>
  <DepartmentIntroBase
    header-color="#f39c12"
    :header-icon="Building"
    title="社会事务办公室"
    subtitle="维护社会稳定，促进文化发展"
    :responsibilities="responsibilities"
    :work-content="workContent"
    :contact-info="contactInfo"
  />
</template>

<script setup>
import { Building, Shield, Siren, Palette, Users, HandHelping } from 'lucide-vue-next'
import DepartmentIntroBase from './DepartmentIntroBase.vue'

const responsibilities = [
  '负责社会综合治理工作',
  '开展应急管理和防灾减灾',
  '推进文化旅游事业发展',
  '管理民政和社会福利事务',
  '协调处理社会矛盾纠纷',
  '组织开展文化活动'
]

const workContent = [
  {
    icon: Shield,
    title: '综合治理',
    description: '维护社会稳定，处理各类社会问题'
  },
  {
    icon: Siren,
    title: '应急管理',
    description: '建立应急预案，处置突发事件'
  },
  {
    icon: Palette,
    title: '文化旅游',
    description: '开展文化活动，推广旅游资源'
  },
  {
    icon: Users,
    title: '民政工作',
    description: '管理社会福利，关爱特殊群体'
  },
  {
    icon: HandHelping,
    title: '矛盾调解',
    description: '调解社会矛盾，维护社会和谐'
  }
]

const contactInfo = {
  phone: '0571-12345681',
  email: 'social.affairs@example.com',
  address: '浙江省杭州市XX镇社会事务办公室'
}
</script> 