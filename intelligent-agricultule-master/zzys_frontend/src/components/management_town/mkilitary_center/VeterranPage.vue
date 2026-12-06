<template>
  <div class="flex flex-col min-h-screen bg-gray-50">
    <!-- Header -->
    <header class="bg-blue-900 text-white shadow-md">
      <div class="container mx-auto px-4 py-3">
        <div class="flex flex-col md:flex-row justify-between items-center">
          <div class="flex items-center space-x-3 mb-4 md:mb-0">
            <div class="w-12 h-12 flex items-center justify-center bg-white rounded-full">
              <img src="/placeholder.svg?height=48&width=48" alt="退役军人服务站标志" class="w-10 h-10" />
            </div>
            <h1 class="text-xl md:text-2xl font-bold">XX市退役军人服务站</h1>
          </div>
          
          <nav class="w-full md:w-auto">
            <div class="flex flex-wrap justify-center md:justify-end gap-4">
              <a v-for="(item, index) in navItems" :key="index" 
                 :class="['px-3 py-2 rounded-md hover:bg-blue-800 transition-colors', 
                          activeNav === index ? 'bg-blue-800 font-bold' : '']"
                 href="#" @click.prevent="activeNav = index">
                {{ item }}
              </a>
            </div>
          </nav>
        </div>
      </div>
    </header>

    <!-- Carousel -->
    <div class="relative bg-gray-100 overflow-hidden h-64 md:h-80">
      <div class="absolute inset-0 flex transition-transform duration-500 ease-in-out" 
           :style="{ transform: `translateX(-${activeSlide * 100}%)` }">
        <div v-for="(slide, index) in carouselSlides" :key="index" 
             class="min-w-full h-full relative">
          <img :src="slide.image" :alt="slide.title" class="w-full h-full object-cover" />
          <div class="absolute bottom-0 left-0 right-0 bg-black bg-opacity-50 text-white p-4">
            <h3 class="text-lg font-semibold">{{ slide.title }}</h3>
            <p class="text-sm">{{ slide.description }}</p>
          </div>
        </div>
      </div>
      
      <!-- Carousel Controls -->
      <div class="absolute bottom-4 left-0 right-0 flex justify-center space-x-2">
        <button v-for="(_, index) in carouselSlides" :key="index" 
                @click="activeSlide = index"
                :class="['w-3 h-3 rounded-full', activeSlide === index ? 'bg-blue-600' : 'bg-white']">
        </button>
      </div>
    </div>

    <!-- Main Content -->
    <main class="flex-grow container mx-auto px-4 py-8">
      <div v-if="activeNav === 0">
        <!-- Home Page -->
        <div class="grid grid-cols-1 md:grid-cols-3 gap-6">
          <!-- Main Sections -->
          <div class="md:col-span-2 space-y-6">
            <!-- Laws and Regulations -->
            <section class="bg-white rounded-lg shadow p-6">
              <div class="flex items-center justify-between mb-4">
                <h2 class="text-xl font-bold text-blue-900 flex items-center">
                  <FileText class="mr-2 h-5 w-5" />
                  法律法规
                </h2>
                <a href="#" class="text-sm text-gray-500 hover:text-blue-900">更多 &gt;</a>
              </div>
              <ul class="space-y-3">
                <li v-for="(policy, index) in policyItems" :key="index" class="border-b border-gray-100 pb-3 last:border-0">
                  <a href="#" class="flex justify-between hover:text-blue-900">
                    <span class="line-clamp-1">{{ policy.title }}</span>
                    <span class="text-gray-500 text-sm">{{ policy.date }}</span>
                  </a>
                </li>
              </ul>
            </section>

            <!-- Employment Guidance -->
            <section class="bg-white rounded-lg shadow p-6">
              <div class="flex items-center justify-between mb-4">
                <h2 class="text-xl font-bold text-blue-900 flex items-center">
                  <Briefcase class="mr-2 h-5 w-5" />
                  就业指导
                </h2>
                <a href="#" class="text-sm text-gray-500 hover:text-blue-900">更多 &gt;</a>
              </div>
              <ul class="space-y-3">
                <li v-for="(job, index) in jobItems" :key="index" class="border-b border-gray-100 pb-3 last:border-0">
                  <a href="#" class="block hover:text-blue-900">
                    <div class="flex justify-between">
                      <span class="font-medium">{{ job.title }}</span>
                      <span class="text-blue-600">{{ job.salary }}</span>
                    </div>
                    <div class="flex justify-between text-sm text-gray-500 mt-1">
                      <span>{{ job.company }}</span>
                      <span>{{ job.location }}</span>
                    </div>
                  </a>
                </li>
              </ul>
            </section>
          </div>

          <!-- Sidebar -->
          <div class="space-y-6">
            <!-- Service Guide -->
            <section class="bg-white rounded-lg shadow p-6">
              <h2 class="text-xl font-bold text-blue-900 flex items-center mb-4">
                <HelpCircle class="mr-2 h-5 w-5" />
                服务指南
              </h2>
              <ul class="space-y-2">
                <li v-for="(service, index) in serviceGuides" :key="index">
                  <a href="#" class="flex items-center p-2 hover:bg-gray-50 rounded-md hover:text-blue-900">
                    <component :is="service.icon" class="h-5 w-5 mr-2 text-blue-900" />
                    <span>{{ service.title }}</span>
                  </a>
                </li>
              </ul>
            </section>

            <!-- Announcements -->
            <section class="bg-white rounded-lg shadow p-6">
              <h2 class="text-xl font-bold text-blue-900 flex items-center mb-4">
                <Bell class="mr-2 h-5 w-5" />
                通知公告
              </h2>
              <ul class="space-y-3">
                <li v-for="(notice, index) in noticeItems" :key="index" class="border-b border-gray-100 pb-3 last:border-0">
                  <a href="#" class="block hover:text-blue-900 line-clamp-1">{{ notice.title }}</a>
                  <span class="text-gray-500 text-sm">{{ notice.date }}</span>
                </li>
              </ul>
            </section>

            <!-- Quick Links -->
            <section class="bg-white rounded-lg shadow p-6">
              <h2 class="text-xl font-bold text-blue-900 flex items-center mb-4">
                <Link class="mr-2 h-5 w-5" />
                快速通道
              </h2>
              <div class="grid grid-cols-2 gap-3">
                <a v-for="(link, index) in quickLinks" :key="index" 
                   href="#" 
                   class="flex flex-col items-center p-3 bg-gray-50 rounded-md hover:bg-blue-50 hover:text-blue-900 transition-colors">
                  <component :is="link.icon" class="h-6 w-6 mb-2 text-blue-900" />
                  <span class="text-sm text-center">{{ link.title }}</span>
                </a>
                <button 
                  @click="showSubmissionModal = true" 
                  class="flex flex-col items-center p-3 bg-gray-50 rounded-md hover:bg-blue-50 hover:text-blue-900 transition-colors">
                  <ClipboardEdit class="h-6 w-6 mb-2 text-blue-900" />
                  <span class="text-sm text-center">信息提交</span>
                </button>
                <button 
                  @click="showProcessModal = true" 
                  class="flex flex-col items-center p-3 bg-gray-50 rounded-md hover:bg-blue-50 hover:text-blue-900 transition-colors">
                  <GitBranch class="h-6 w-6 mb-2 text-blue-900" />
                  <span class="text-sm text-center">审批流程</span>
                </button>
              </div>
            </section>
          </div>
        </div>

        <!-- Education and Training -->
        <section class="mt-8">
          <h2 class="text-xl font-bold text-blue-900 mb-4 flex items-center">
            <GraduationCap class="mr-2 h-5 w-5" />
            教育培训
          </h2>
          <div class="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 gap-4">
            <div v-for="(course, index) in trainingCourses" :key="index" 
                 class="bg-white rounded-lg shadow overflow-hidden hover:shadow-md transition-shadow">
              <img :src="course.image" :alt="course.title" class="w-full h-40 object-cover" />
              <div class="p-4">
                <div class="flex justify-between items-start mb-2">
                  <h3 class="font-bold text-gray-800">{{ course.title }}</h3>
                  <span class="bg-blue-100 text-blue-800 text-xs px-2 py-1 rounded">{{ course.type }}</span>
                </div>
                <p class="text-sm text-gray-600 mb-3 line-clamp-2">{{ course.description }}</p>
                <div class="flex justify-between items-center">
                  <span class="text-sm text-gray-500">{{ course.date }}</span>
                  <a href="#" class="text-sm text-blue-900 hover:underline">立即报名</a>
                </div>
              </div>
            </div>
          </div>
        </section>

        <!-- Military Support -->
        <section class="mt-8">
          <h2 class="text-xl font-bold text-blue-900 mb-4 flex items-center">
            <Award class="mr-2 h-5 w-5" />
            拥军优属
          </h2>
          <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
            <!-- Activities -->
            <div class="bg-white rounded-lg shadow p-6">
              <h3 class="text-lg font-semibold mb-3 text-blue-900">活动预告</h3>
              <ul class="space-y-3">
                <li v-for="(activity, index) in militaryActivities" :key="index" class="border-b border-gray-100 pb-3 last:border-0">
                  <a href="#" class="block hover:text-blue-900">
                    <div class="font-medium line-clamp-1">{{ activity.title }}</div>
                    <div class="flex justify-between text-sm text-gray-500 mt-1">
                      <span>{{ activity.location }}</span>
                      <span>{{ activity.date }}</span>
                    </div>
                  </a>
                </li>
              </ul>
            </div>
            
            <!-- Honor Display -->
            <div class="bg-white rounded-lg shadow p-6">
              <h3 class="text-lg font-semibold mb-3 text-blue-900">荣誉展示</h3>
              <div class="space-y-4">
                <div v-for="(honor, index) in honorItems" :key="index" class="flex items-start space-x-3">
                  <img :src="honor.image" :alt="honor.title" class="w-16 h-16 object-cover rounded-md" />
                  <div>
                    <h4 class="font-medium">{{ honor.title }}</h4>
                    <p class="text-sm text-gray-600 line-clamp-2">{{ honor.description }}</p>
                    <a href="#" class="text-xs text-blue-900 hover:underline">查看详情</a>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </section>
      </div>

      <!-- Other content sections would be shown based on activeNav -->
      <div v-if="activeNav !== 0" class="bg-white rounded-lg shadow p-6">
        <h2 class="text-xl font-bold text-blue-900 mb-4">{{ navItems[activeNav] }}</h2>
        <p class="text-gray-700">此页面内容正在建设中...</p>
      </div>
    </main>

    <!-- Footer -->
    <footer class="bg-gray-800 text-white py-8">
      <div class="container mx-auto px-4">
        <div class="grid grid-cols-1 md:grid-cols-3 gap-8">
          <div>
            <h3 class="text-lg font-semibold mb-4">友情链接</h3>
            <ul class="space-y-2">
              <li v-for="(link, index) in friendlyLinks" :key="index">
                <a href="#" class="hover:text-blue-300">{{ link }}</a>
              </li>
            </ul>
          </div>
          <div>
            <h3 class="text-lg font-semibold mb-4">联系我们</h3>
            <ul class="space-y-2">
              <li class="flex items-start">
                <MapPin class="h-5 w-5 mr-2 mt-0.5 flex-shrink-0" />
                <span>XX市XX区XX路XX号退役军人服务站</span>
              </li>
              <li class="flex items-center">
                <Phone class="h-5 w-5 mr-2 flex-shrink-0" />
                <span>0123-4567890</span>
              </li>
              <li class="flex items-center">
                <Mail class="h-5 w-5 mr-2 flex-shrink-0" />
                <span>veterans@xxzf.gov.cn</span>
              </li>
            </ul>
          </div>
          <div>
            <h3 class="text-lg font-semibold mb-4">关注我们</h3>
            <div class="flex space-x-4 mb-4">
              <a href="#" class="bg-gray-700 hover:bg-blue-900 h-10 w-10 rounded-full flex items-center justify-center transition-colors">
                <MessageSquare class="h-5 w-5" />
              </a>
              <a href="#" class="bg-gray-700 hover:bg-blue-900 h-10 w-10 rounded-full flex items-center justify-center transition-colors">
                <Send class="h-5 w-5" />
              </a>
              <a href="#" class="bg-gray-700 hover:bg-blue-900 h-10 w-10 rounded-full flex items-center justify-center transition-colors">
                <Share2 class="h-5 w-5" />
              </a>
            </div>
            <p class="text-sm text-gray-400">
              © 2025 XX市退役军人服务站 版权所有<br />
              备案号：XXICP备12345678号
            </p>
          </div>
        </div>
      </div>
    </footer>
    <!-- Information Submission Modal -->
    <div v-if="showSubmissionModal" class="fixed inset-0 bg-black bg-opacity-50 z-50 flex items-center justify-center p-4">
      <div class="bg-white rounded-lg shadow-xl w-full max-w-2xl max-h-[90vh] overflow-y-auto">
        <div class="p-6 border-b border-gray-200">
          <div class="flex justify-between items-center">
            <h2 class="text-xl font-bold text-blue-900">信息提交</h2>
            <button @click="showSubmissionModal = false" class="text-gray-500 hover:text-gray-700">
              <X class="h-6 w-6" />
            </button>
          </div>
        </div>
        
        <div class="p-6">
          <div class="mb-6">
            <div class="flex items-center mb-4">
              <div class="w-8 h-8 rounded-full bg-blue-900 text-white flex items-center justify-center mr-3">
                <span>1</span>
              </div>
              <h3 class="text-lg font-semibold">选择申请类型</h3>
            </div>
            <div class="grid grid-cols-2 sm:grid-cols-3 gap-3 ml-11">
              <button 
                v-for="(type, index) in applicationTypes" 
                :key="index"
                @click="selectedApplicationType = type.id"
                :class="[
                  'p-3 border rounded-md flex flex-col items-center text-center transition-colors',
                  selectedApplicationType === type.id 
                    ? 'border-blue-900 bg-blue-50 text-blue-900' 
                    : 'border-gray-200 hover:border-blue-900 hover:bg-blue-50'
                ]"
              >
                <component :is="type.icon" class="h-8 w-8 mb-2" />
                <span>{{ type.name }}</span>
              </button>
            </div>
          </div>
          
          <div class="mb-6">
            <div class="flex items-center mb-4">
              <div class="w-8 h-8 rounded-full bg-blue-900 text-white flex items-center justify-center mr-3">
                <span>2</span>
              </div>
              <h3 class="text-lg font-semibold">填写个人信息</h3>
            </div>
            <div class="space-y-4 ml-11">
              <div class="grid grid-cols-1 sm:grid-cols-2 gap-4">
                <div>
                  <label for="name" class="block text-sm font-medium text-gray-700 mb-1">姓名</label>
                  <input 
                    type="text" 
                    id="name" 
                    v-model="formData.name" 
                    class="w-full px-3 py-2 border border-gray-300 rounded-md focus:outline-none focus:ring-2 focus:ring-blue-900 focus:border-blue-900"
                    placeholder="请输入姓名"
                  />
                </div>
                <div>
                  <label for="idNumber" class="block text-sm font-medium text-gray-700 mb-1">身份证号</label>
                  <input 
                    type="text" 
                    id="idNumber" 
                    v-model="formData.idNumber" 
                    class="w-full px-3 py-2 border border-gray-300 rounded-md focus:outline-none focus:ring-2 focus:ring-blue-900 focus:border-blue-900"
                    placeholder="请输入身份证号"
                  />
                </div>
              </div>
              
              <div class="grid grid-cols-1 sm:grid-cols-2 gap-4">
                <div>
                  <label for="phone" class="block text-sm font-medium text-gray-700 mb-1">联系电话</label>
                  <input 
                    type="tel" 
                    id="phone" 
                    v-model="formData.phone" 
                    class="w-full px-3 py-2 border border-gray-300 rounded-md focus:outline-none focus:ring-2 focus:ring-blue-900 focus:border-blue-900"
                    placeholder="请输入联系电话"
                  />
                </div>
                <div>
                  <label for="email" class="block text-sm font-medium text-gray-700 mb-1">电子邮箱</label>
                  <input 
                    type="email" 
                    id="email" 
                    v-model="formData.email" 
                    class="w-full px-3 py-2 border border-gray-300 rounded-md focus:outline-none focus:ring-2 focus:ring-blue-900 focus:border-blue-900"
                    placeholder="请输入电子邮箱"
                  />
                </div>
              </div>
              
              <div>
                <label for="address" class="block text-sm font-medium text-gray-700 mb-1">家庭住址</label>
                <input 
                  type="text" 
                  id="address" 
                  v-model="formData.address" 
                  class="w-full px-3 py-2 border border-gray-300 rounded-md focus:outline-none focus:ring-2 focus:ring-blue-900 focus:border-blue-900"
                  placeholder="请输入家庭住址"
                />
              </div>
              
              <div>
                <label for="serviceInfo" class="block text-sm font-medium text-gray-700 mb-1">服役信息</label>
                <textarea 
                  id="serviceInfo" 
                  v-model="formData.serviceInfo" 
                  rows="3"
                  class="w-full px-3 py-2 border border-gray-300 rounded-md focus:outline-none focus:ring-2 focus:ring-blue-900 focus:border-blue-900"
                  placeholder="请输入服役部队、时间、职务等信息"
                ></textarea>
              </div>
            </div>
          </div>
          
          <div class="mb-6">
            <div class="flex items-center mb-4">
              <div class="w-8 h-8 rounded-full bg-blue-900 text-white flex items-center justify-center mr-3">
                <span>3</span>
              </div>
              <h3 class="text-lg font-semibold">上传证明材料</h3>
            </div>
            <div class="space-y-4 ml-11">
              <div class="border-2 border-dashed border-gray-300 rounded-md p-6 text-center">
                <Upload class="h-12 w-12 mx-auto text-gray-400" />
                <p class="mt-2 text-sm text-gray-600">拖拽文件到此处或</p>
                <button class="mt-2 px-4 py-2 bg-blue-900 text-white rounded-md hover:bg-blue-800 transition-colors">
                  选择文件
                </button>
                <p class="mt-1 text-xs text-gray-500">支持JPG、PNG、PDF格式，单个文件不超过10MB</p>
              </div>
              
              <div v-if="uploadedFiles.length > 0" class="space-y-2">
                <div v-for="(file, index) in uploadedFiles" :key="index" class="flex items-center justify-between bg-gray-50 p-2 rounded-md">
                  <div class="flex items-center">
                    <FileText class="h-5 w-5 text-blue-900 mr-2" />
                    <span class="text-sm">{{ file.name }}</span>
                  </div>
                  <button @click="removeFile(index)" class="text-red-500 hover:text-red-700">
                    <Trash2 class="h-4 w-4" />
                  </button>
                </div>
              </div>
            </div>
          </div>
        </div>
        
        <div class="p-6 border-t border-gray-200 flex justify-between">
          <button @click="showSubmissionModal = false" class="px-4 py-2 border border-gray-300 rounded-md hover:bg-gray-50 transition-colors">
            取消
          </button>
          <button @click="submitApplication" class="px-4 py-2 bg-blue-900 text-white rounded-md hover:bg-blue-800 transition-colors">
            提交申请
          </button>
        </div>
      </div>
    </div>

    <!-- Application Process Modal -->
    <div v-if="showProcessModal" class="fixed inset-0 bg-black bg-opacity-50 z-50 flex items-center justify-center p-4">
      <div class="bg-white rounded-lg shadow-xl w-full max-w-3xl max-h-[90vh] overflow-y-auto">
        <div class="p-6 border-b border-gray-200">
          <div class="flex justify-between items-center">
            <h2 class="text-xl font-bold text-blue-900">申请审批流程</h2>
            <button @click="showProcessModal = false" class="text-gray-500 hover:text-gray-700">
              <X class="h-6 w-6" />
            </button>
          </div>
        </div>
        
        <div class="p-6">
          <div class="relative">
            <!-- Process Timeline -->
            <div class="absolute left-8 top-0 bottom-0 w-1 bg-gray-200"></div>
            
            <div v-for="(step, index) in approvalProcess" :key="index" class="relative mb-8 last:mb-0">
              <div class="flex">
                <div class="flex-shrink-0 w-16">
                  <div :class="[
                    'w-8 h-8 rounded-full flex items-center justify-center z-10 relative',
                    index <= currentProcessStep ? 'bg-blue-900 text-white' : 'bg-gray-200 text-gray-500'
                  ]">
                    <component :is="step.icon" class="h-4 w-4" />
                  </div>
                </div>
                <div class="flex-grow">
                  <h3 :class="[
                    'text-lg font-semibold mb-1',
                    index <= currentProcessStep ? 'text-blue-900' : 'text-gray-500'
                  ]">
                    {{ step.title }}
                  </h3>
                  <p class="text-gray-600 mb-2">{{ step.description }}</p>
                  
                  <div v-if="step.details" :class="[
                    'bg-gray-50 p-4 rounded-md',
                    index <= currentProcessStep ? 'opacity-100' : 'opacity-50'
                  ]">
                    <ul class="space-y-2">
                      <li v-for="(detail, detailIndex) in step.details" :key="detailIndex" class="flex items-start">
                        <CheckCircle class="h-5 w-5 text-green-500 mr-2 flex-shrink-0 mt-0.5" v-if="index < currentProcessStep" />
                        <Clock class="h-5 w-5 text-orange-500 mr-2 flex-shrink-0 mt-0.5" v-else-if="index === currentProcessStep" />
                        <Circle class="h-5 w-5 text-gray-300 mr-2 flex-shrink-0 mt-0.5" v-else />
                        <span>{{ detail }}</span>
                      </li>
                    </ul>
                  </div>
                  
                  <div v-if="index === currentProcessStep" class="mt-3 text-sm text-blue-900">
                    当前状态：处理中
                  </div>
                  <div v-else-if="index < currentProcessStep" class="mt-3 text-sm text-green-600">
                    已完成：{{ step.completedDate || '2025-05-15' }}
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
        
        <div class="p-6 border-t border-gray-200">
          <div class="bg-blue-50 p-4 rounded-md">
            <h3 class="font-semibold text-blue-900 mb-2 flex items-center">
              <InfoIcon class="h-5 w-5 mr-2" />
              申请状态查询
            </h3>
            <p class="text-sm text-gray-600 mb-3">
              您可以通过以下方式查询申请进度：
            </p>
            <ul class="space-y-2 text-sm">
              <li class="flex items-center">
                <CheckCircle class="h-4 w-4 text-green-500 mr-2" />
                <span>登录本网站个人账户查询</span>
              </li>
              <li class="flex items-center">
                <CheckCircle class="h-4 w-4 text-green-500 mr-2" />
                <span>拨打服务热线：0123-4567890</span>
              </li>
              <li class="flex items-center">
                <CheckCircle class="h-4 w-4 text-green-500 mr-2" />
                <span>到服务大厅现场查询（工作日9:00-17:00）</span>
              </li>
            </ul>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import { 
  FileText, Bell, Award, HelpCircle, Briefcase, GraduationCap, Link, 
  MapPin, Phone, Mail, MessageSquare, Send, Share2, FileQuestion, 
  Shield, Heart, Users, Calendar,Search, Download, Clipboard,
  Home, FileCheck,
  X, Upload, Trash2, CheckCircle, Clock, Circle, InfoIcon, 
  ClipboardEdit, GitBranch
} from 'lucide-vue-next';

// Navigation
const navItems = ['首页', '法律法规', '服务指南', '就业指导', '教育培训', '拥军优属', '联系我们'];
const activeNav = ref(0);

// Carousel
const activeSlide = ref(0);
const carouselSlides = [
  {
    image: '/placeholder.svg?height=400&width=800',
    title: '2025年退役军人专场招聘会',
    description: '提供500+就业岗位，现场咨询政策福利'
  },
  {
    image: '/placeholder.svg?height=400&width=800',
    title: '退役军人职业技能培训班开班',
    description: '免费提供电工、焊工、驾驶等多项技能培训'
  },
  {
    image: '/placeholder.svg?height=400&width=800',
    title: '八一建军节慰问活动',
    description: '走访慰问退役军人，送去党和政府的关怀'
  }
];

// Policy Items
const policyItems = [
  { title: '《退役军人保障法》全文及解读', date: '2025-05-10' },
  { title: '关于进一步加强退役军人就业创业工作的通知', date: '2025-05-05' },
  { title: '退役军人事务部关于退役军人教育培训的实施意见', date: '2025-04-28' },
  { title: '退役军人优待证申领办法（2025年修订版）', date: '2025-04-20' },
  { title: '关于提高部分退役军人和其他优抚对象抚恤补助标准的通知', date: '2025-04-15' }
];

// Job Items
const jobItems = [
  { 
    title: '安保主管', 
    company: 'XX安保公司', 
    location: 'XX市', 
    salary: '6000-8000元/月' 
  },
  { 
    title: '行政专员', 
    company: 'XX政府机关', 
    location: 'XX市', 
    salary: '5000-7000元/月' 
  },
  { 
    title: '驾驶员', 
    company: 'XX物流公司', 
    location: 'XX市', 
    salary: '6500-9000元/月' 
  },
  { 
    title: '技术工程师', 
    company: 'XX科技有限公司', 
    location: 'XX市', 
    salary: '8000-12000元/月' 
  }
];

// Service Guides
const serviceGuides = [
  { title: '信访服务', icon: FileQuestion },
  { title: '权益保障', icon: Shield },
  { title: '帮扶救助', icon: Heart },
  { title: '组织管理', icon: Users }
];

// Notice Items
const noticeItems = [
  { title: '关于开展2025年度退役军人家庭走访活动的通知', date: '2025-05-12' },
  { title: '退役军人优待证办理窗口临时调整公告', date: '2025-05-09' },
  { title: '关于组织退役军人参加职业技能培训的通知', date: '2025-05-06' }
];

// Quick Links
const quickLinks = [
  { title: '政策查询', icon: Search },
  { title: '表格下载', icon: Download },
  { title: '在线申请', icon: Clipboard },
  { title: '活动日历', icon: Calendar }
];

// Training Courses
const trainingCourses = [
  {
    title: '电工技能培训班',
    type: '职业技能',
    image: '/placeholder.svg?height=200&width=400',
    description: '专业电工培训，考取电工证，提升就业竞争力',
    date: '2025-06-01开班'
  },
  {
    title: '创业指导讲座',
    type: '创业培训',
    image: '/placeholder.svg?height=200&width=400',
    description: '邀请成功创业退役军人分享经验，解析创业政策',
    date: '2025-05-25开始'
  },
  {
    title: '计算机应用基础',
    type: '技能提升',
    image: '/placeholder.svg?height=200&width=400',
    description: '从零开始学习办公软件，提升职场竞争力',
    date: '2025-06-10开班'
  }
];

// Military Support Activities
const militaryActivities = [
  { 
    title: '八一建军节慰问活动', 
    location: 'XX市退役军人服务中心', 
    date: '2025-08-01' 
  },
  { 
    title: '退役军人健康义诊活动', 
    location: 'XX市人民医院', 
    date: '2025-06-15' 
  },
  { 
    title: '退役军人家庭联谊会', 
    location: 'XX市文化中心', 
    date: '2025-07-10' 
  },
  { 
    title: '优抚政策宣讲会', 
    location: 'XX市各社区', 
    date: '2025-06-01起' 
  }
];

// Honor Items
const honorItems = [
  {
    title: '优秀退役军人张军',
    image: '/placeholder.svg?height=100&width=100',
    description: '退役后创办企业，带动50名退役军人就业，获评市级优秀退役军人'
  },
  {
    title: '模范军属李华家庭',
    image: '/placeholder.svg?height=100&width=100',
    description: '支持家人参军入伍，积极参与社区志愿服务，获评模范军属'
  },
  {
    title: '拥军模范单位XX企业',
    image: '/placeholder.svg?height=100&width=100',
    description: '优先招聘退役军人，提供专项福利，获评市级拥军模范单位'
  }
];

// Friendly Links
const friendlyLinks = [
  '退役军人事务部',
  'XX省退役军人事务厅',
  'XX市人民政府',
  'XX市人力资源和社会保障局',
  'XX市民政局'
];

// Modal controls
const showSubmissionModal = ref(false);
const showProcessModal = ref(false);

// Application form data
const selectedApplicationType = ref('');
const formData = ref({
  name: '',
  idNumber: '',
  phone: '',
  email: '',
  address: '',
  serviceInfo: ''
});
const uploadedFiles = ref([
  { name: '退役证书.pdf', size: '2.3MB' },
  { name: '身份证正反面.jpg', size: '1.1MB' }
]);

// Application types
const applicationTypes = [
  { id: 'benefits', name: '优抚待遇', icon: Heart },
  { id: 'employment', name: '就业安置', icon: Briefcase },
  { id: 'training', name: '教育培训', icon: GraduationCap },
  { id: 'medical', name: '医疗救助', icon: Heart },
  { id: 'housing', name: '住房保障', icon: Home },
  { id: 'other', name: '其他服务', icon: FileQuestion }
];

// Approval process
const currentProcessStep = ref(2); // Current step in the process (0-based index)
const approvalProcess = [
  {
    title: '提交申请',
    description: '填写并提交申请表格和相关证明材料',
    icon: ClipboardEdit,
    completedDate: '2025-05-10',
    details: [
      '填写个人基本信息',
      '选择申请类型和服务项目',
      '上传相关证明材料',
      '提交申请表单'
    ]
  },
  {
    title: '初审',
    description: '服务站工作人员对申请材料进行初步审核',
    icon: Search,
    completedDate: '2025-05-12',
    details: [
      '核对申请人身份信息',
      '验证退役军人身份',
      '检查申请材料完整性',
      '确认申请类型是否符合条件'
    ]
  },
  {
    title: '部门审核',
    description: '相关业务部门进行专业审核和评估',
    icon: Users,
    details: [
      '评估申请人资格条件',
      '核实申请材料真实性',
      '根据政策规定进行评估',
      '提出审核意见和建议'
    ]
  },
  {
    title: '审批决定',
    description: '根据审核结果作出审批决定',
    icon: FileCheck,
    details: [
      '综合评估审核意见',
      '依据相关政策法规',
      '形成审批决定',
      '生成审批文件'
    ]
  },
  {
    title: '结果通知',
    description: '将审批结果通知申请人',
    icon: Bell,
    details: [
      '生成结果通知书',
      '通过短信或电话通知申请人',
      '邮寄纸质通知书（如需）',
      '在系统中更新申请状态'
    ]
  }
];

// Methods
const removeFile = (index) => {
  uploadedFiles.value.splice(index, 1);
};

const submitApplication = () => {
  // Here you would typically send the data to your backend
  alert('申请已提交，请等待审核！');
  showSubmissionModal.value = false;
};
</script>

<style scoped>
.line-clamp-1 {
  display: -webkit-box;
  /* -webkit-line-clamp: 1; */
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.line-clamp-2 {
  display: -webkit-box;
  /* -webkit-line-clamp: 2; */
  -webkit-box-orient: vertical;
  overflow: hidden;
}
</style>