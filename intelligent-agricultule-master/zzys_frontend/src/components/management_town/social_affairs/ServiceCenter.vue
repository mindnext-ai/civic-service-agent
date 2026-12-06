<template>
  <div class="service-center">
    <h2 class="text-2xl font-bold mb-6">社会事务服务中心</h2>
    
    <!-- 服务卡片网格 -->
    <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
      <!-- 社会救助 -->
      <div class="service-card" @click="navigateToService('social-assistance')">
        <div class="icon-wrapper bg-blue-100">
          <Heart class="w-8 h-8 text-blue-600" />
        </div>
        <h3 class="text-lg font-semibold mt-4">社会救助</h3>
        <p class="text-gray-600 mt-2">低保、临时救助、专项救助等服务</p>
      </div>

      <!-- 残疾人服务 -->
      <div class="service-card" @click="navigateToService('disability')">
        <div class="icon-wrapper bg-green-100">
          <Wheelchair class="w-8 h-8 text-green-600" />
        </div>
        <h3 class="text-lg font-semibold mt-4">残疾人服务</h3>
        <p class="text-gray-600 mt-2">残疾证办理、补贴发放、康复服务</p>
      </div>

      <!-- 儿童关爱 -->
      <div class="service-card" @click="navigateToService('child-care')">
        <div class="icon-wrapper bg-purple-100">
          <Baby class="w-8 h-8 text-purple-600" />
        </div>
        <h3 class="text-lg font-semibold mt-4">儿童关爱</h3>
        <p class="text-gray-600 mt-2">困境儿童帮扶、关爱活动</p>
      </div>

      <!-- 养老服务 -->
      <div class="service-card" @click="navigateToService('elderly-care')">
        <div class="icon-wrapper bg-orange-100">
          <Users class="w-8 h-8 text-orange-600" />
        </div>
        <h3 class="text-lg font-semibold mt-4">养老服务</h3>
        <p class="text-gray-600 mt-2">居家养老、机构养老、社区养老服务</p>
      </div>

      <!-- 扶贫帮扶 -->
      <div class="service-card" @click="navigateToService('poverty-support')">
        <div class="icon-wrapper bg-red-100">
          <HandHeart class="w-8 h-8 text-red-600" />
        </div>
        <h3 class="text-lg font-semibold mt-4">扶贫帮扶</h3>
        <p class="text-gray-600 mt-2">精准扶贫、就业帮扶、产业帮扶</p>
      </div>

      <!-- 便民服务 -->
      <div class="service-card" @click="navigateToService('public-service')">
        <div class="icon-wrapper bg-teal-100">
          <Building2 class="w-8 h-8 text-teal-600" />
        </div>
        <h3 class="text-lg font-semibold mt-4">便民服务</h3>
        <p class="text-gray-600 mt-2">证明开具、政策咨询、投诉建议</p>
      </div>
    </div>

    <!-- 服务统计 -->
    <div class="mt-12">
      <h3 class="text-xl font-semibold mb-4">服务统计</h3>
      <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-4">
        <div class="stat-card">
          <h4 class="text-gray-600">今日服务人次</h4>
          <p class="text-2xl font-bold text-blue-600">156</p>
        </div>
        <div class="stat-card">
          <h4 class="text-gray-600">本月累计服务</h4>
          <p class="text-2xl font-bold text-green-600">2,345</p>
        </div>
        <div class="stat-card">
          <h4 class="text-gray-600">待处理申请</h4>
          <p class="text-2xl font-bold text-orange-600">28</p>
        </div>
        <div class="stat-card">
          <h4 class="text-gray-600">服务满意度</h4>
          <p class="text-2xl font-bold text-purple-600">98%</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { Heart, Wheelchair, Baby, Users, HandHeart, Building2 } from 'lucide-vue-next'
import { useRouter } from 'vue-router'

const router = useRouter()

const navigateToService = (service) => {
  router.push(`/social-affairs/${service}`)
}
</script>

<style scoped>
.service-center {
  padding: 2rem;
}

.service-card {
  @apply bg-white rounded-lg p-6 shadow-md hover:shadow-lg transition-shadow cursor-pointer;
}

.icon-wrapper {
  @apply rounded-full p-4 inline-flex items-center justify-center;
}

.stat-card {
  @apply bg-white rounded-lg p-6 shadow-md;
}
</style> 