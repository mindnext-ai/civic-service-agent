<template>
  <div class="profile-container">
    <div class="page-header">
      <h2>个人资料</h2>
      <p class="subtitle">查看与修改您的账户信息</p>
    </div>

    <div class="section-card">
      <form class="form" @submit.prevent="handleSubmit">
        <div class="form-row">
          <label>姓名</label>
          <input v-model="form.realName" type="text" placeholder="请输入姓名" />
        </div>
        <div class="form-row">
          <label>手机号</label>
          <input v-model="form.phone" type="tel" placeholder="请输入手机号" />
        </div>
        <div class="form-row">
          <label>邮箱</label>
          <input v-model="form.email" type="email" placeholder="请输入邮箱" />
        </div>
        <div class="form-row">
          <label>用户名</label>
          <input :value="userStore.user?.username || '-'" type="text" disabled />
        </div>
        <div class="form-row">
          <label>角色</label>
          <input :value="getRoleName(userStore.user?.role) || '-'" type="text" disabled />
        </div>
        <div class="form-row" v-if="userStore.user?.villageId">
          <label>所属村庄</label>
          <input :value="villageName || `村庄ID: ${userStore.user?.villageId}`" type="text" disabled />
        </div>
        <div class="form-row" v-if="userStore.user?.departmentId">
          <label>所属部门</label>
          <input :value="departmentName || `部门ID: ${userStore.user?.departmentId}`" type="text" disabled />
        </div>

        <div class="actions">
          <button type="button" class="btn secondary" @click="resetForm">重置</button>
          <button type="submit" class="btn primary" :disabled="submitting">{{ submitting ? '保存中...' : '保存修改' }}</button>
        </div>
      </form>
    </div>
  </div>
  </template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useUserStore } from '@/store/user'
import { userAPI } from '@/api'
import { villageInfoAPI, sysDepartmentAPI } from '@/api/new-api'

const userStore = useUserStore()

const initial = computed(() => ({
  realName: userStore.user?.realName || '',
  phone: userStore.user?.phone || '',
  email: userStore.user?.email || ''
}))

const form = ref({ ...initial.value })
const submitting = ref(false)
const villageName = ref('')
const departmentName = ref('')
const loading = ref(false)

// 加载村庄信息
const loadVillageInfo = async () => {
  if (!userStore.user?.villageId) return
  try {
    loading.value = true
    const res = await villageInfoAPI.getVillageById(userStore.user.villageId)
    if (res && res.data) {
      villageName.value = res.data.villageName || res.data.name || ''
    }
  } catch (error) {
    console.error('获取村庄信息失败:', error)
  } finally {
    loading.value = false
  }
}

// 加载部门信息
const loadDepartmentInfo = async () => {
  if (!userStore.user?.departmentId) return
  try {
    loading.value = true
    const res = await sysDepartmentAPI.getDepartmentById(userStore.user.departmentId)
    if (res && res.data) {
      departmentName.value = res.data.name || res.data.departmentName || ''
    }
  } catch (error) {
    console.error('获取部门信息失败:', error)
  } finally {
    loading.value = false
  }
}

onMounted(async () => {
  await Promise.all([loadVillageInfo(), loadDepartmentInfo()])
})

const resetForm = () => {
  form.value = { ...initial.value }
}

// 获取角色名称
const getRoleName = (role) => {
  const roleMap = {
    'SUPER_ADMIN': '最高级管理员',
    'ADMIN': '次级管理员',
    'TOWN_ADMIN': '镇级部门管理员',
    'DEPARTMENT_MEMBER': '部门成员',
    'VILLAGE_ADMIN': '村级管理员'
  }
  return roleMap[role] || role || '-'
}

const handleSubmit = async () => {
  if (!userStore.user?.id) return
  submitting.value = true
  try {
    const res = await userAPI.updateUser(userStore.user.id, {
      realName: form.value.realName,
      phone: form.value.phone,
      email: form.value.email
    })
    if (res && (res.code === 200 || res.success)) {
      await userStore.getCurrentUser()
      alert('保存成功')
      // 重新加载村庄和部门信息
      await Promise.all([loadVillageInfo(), loadDepartmentInfo()])
    } else {
      alert(res?.message || '保存失败')
    }
  } catch (e) {
    alert(e?.message || '保存失败')
  } finally {
    submitting.value = false
  }
}
</script>

<style scoped>
.profile-container {
  max-width: 800px;
  margin: 0 auto;
  padding: 32px 24px;
  background: #f5f5f5;
  min-height: 100vh;
}

.page-header {
  margin-bottom: 24px;
  text-align: center;
}

.page-header h2 {
  font-size: 28px;
  font-weight: 600;
  color: #333;
  margin: 0 0 8px 0;
}

.subtitle {
  color: #666;
  margin-top: 6px;
  font-size: 14px;
}

.section-card {
  background: white;
  border-radius: 12px;
  padding: 32px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.form {
  display: grid;
  gap: 20px;
}

.form-row {
  display: grid;
  gap: 8px;
}

label {
  font-size: 14px;
  color: #444;
  font-weight: 500;
}

input {
  height: 42px;
  padding: 10px 14px;
  border: 1px solid #ddd;
  border-radius: 8px;
  outline: none;
  font-size: 14px;
  transition: all 0.3s;
  background: #fafafa;
}

input:focus {
  border-color: #1a4f9c;
  box-shadow: 0 0 0 3px rgba(26, 79, 156, 0.1);
  background: white;
}

input:disabled {
  background: #f5f5f5;
  color: #666;
  cursor: not-allowed;
}

.actions {
  display: flex;
  gap: 12px;
  justify-content: flex-end;
  margin-top: 24px;
  padding-top: 24px;
  border-top: 1px solid #eee;
}

.btn {
  padding: 10px 24px;
  border-radius: 8px;
  border: none;
  cursor: pointer;
  font-size: 14px;
  font-weight: 500;
  transition: all 0.3s;
  min-width: 100px;
}

.btn.primary {
  background: linear-gradient(135deg, #1a4f9c 0%, #2c6fc9 100%);
  color: #fff;
  box-shadow: 0 2px 8px rgba(26, 79, 156, 0.3);
}

.btn.primary:hover:not(:disabled) {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(26, 79, 156, 0.4);
}

.btn.primary:disabled {
  opacity: 0.6;
  cursor: not-allowed;
  transform: none;
}

.btn.secondary {
  background: #f5f5f5;
  color: #333;
  border: 1px solid #ddd;
}

.btn.secondary:hover {
  background: #eeeeee;
}
</style>


