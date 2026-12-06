<template>
  <div class="login-page">
    <div class="login-container">
      <div class="login-header">
        <h1>智政云枢</h1>
        <p>基层智慧政务平台</p>
      </div>
      
      <div class="login-form">
        <h2>用户登录</h2>
        <form @submit.prevent="handleLogin">
          <div class="form-group">
            <label for="username">用户名</label>
            <input
              id="username"
              v-model="loginForm.username"
              type="text"
              placeholder="请输入用户名"
              required
            />
          </div>
          
          <div class="form-group">
            <label for="password">密码</label>
            <input
              id="password"
              v-model="loginForm.password"
              type="password"
              placeholder="请输入密码"
              required
            />
          </div>
          
          <div class="form-group">
            <label for="remember">
              <input
                id="remember"
                v-model="loginForm.remember"
                type="checkbox"
              />
              记住我
            </label>
          </div>
          
          <button type="submit" :disabled="isLoading" class="login-button">
            {{ isLoading ? '登录中...' : '登录' }}
          </button>
        </form>
        
        <div class="login-tips">
          <p>如需创建账户，请联系管理员</p>
          <p><a href="#" @click.prevent="showChangePasswordDialog = true">修改密码</a></p>
        </div>
      </div>
    </div>

    <!-- 修改密码对话框 -->
    <div v-if="showChangePasswordDialog" class="modal-mask" @click.self="showChangePasswordDialog = false">
      <div class="modal">
        <div class="modal-header">修改密码</div>
        <div class="modal-body">
          <div class="form-group">
            <label for="change-username">用户名</label>
            <input
              id="change-username"
              v-model="changePasswordForm.username"
              type="text"
              placeholder="请输入用户名"
              required
            />
          </div>
          <div class="form-group">
            <label for="old-password">旧密码</label>
            <input
              id="old-password"
              v-model="changePasswordForm.oldPassword"
              type="password"
              placeholder="请输入旧密码"
              required
            />
          </div>
          <div class="form-group">
            <label for="new-password">新密码</label>
            <input
              id="new-password"
              v-model="changePasswordForm.newPassword"
              type="password"
              placeholder="请输入新密码（至少6位）"
              required
            />
          </div>
          <div class="form-group">
            <label for="confirm-password">确认新密码</label>
            <input
              id="confirm-password"
              v-model="changePasswordForm.confirmPassword"
              type="password"
              placeholder="请再次输入新密码"
              required
            />
          </div>
        </div>
        <div class="modal-footer">
          <button class="btn" @click="showChangePasswordDialog = false">取消</button>
          <button class="btn primary" @click="handleChangePassword" :disabled="isChangingPassword">
            {{ isChangingPassword ? '修改中...' : '确认修改' }}
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import { useUserStore } from '@/store/user';
import { userAPI } from '@/api/index';

const router = useRouter();
const userStore = useUserStore();

const loginForm = ref({
  username: '',
  password: '',
  remember: false
});

const isLoading = ref(false);
const showChangePasswordDialog = ref(false);
const isChangingPassword = ref(false);

const changePasswordForm = ref({
  username: '',
  oldPassword: '',
  newPassword: '',
  confirmPassword: ''
});

const handleLogin = async () => {
  isLoading.value = true;
  
  try {
    const result = await userStore.login(loginForm.value);
    
    if (result.success) {
      // 登录成功，根据用户权限跳转
      const user = userStore.getUserInfo;
      if (user && user.role) {
        // 根据角色跳转到不同页面
        if (user.role === 'VILLAGE_ADMIN') {
          // 村级管理员直接跳转到村级管理首页
          router.push('/management-village');
        } else if (user.role === 'SUPER_ADMIN') {
          // 超级管理员跳转到部门总览
          router.push('/');
        } else if (user.role === 'ADMIN') {
          // 部门管理员跳转到部门总览
          router.push('/');
        } else {
          // 普通用户跳转到部门总览
          router.push('/');
        }
      } else {
        router.push('/');
      }
    } else {
      alert(result.message);
    }
  } catch (error) {
    console.error('登录失败:', error);
    alert('登录失败，请稍后再试');
  } finally {
    isLoading.value = false;
  }
};

const handleChangePassword = async () => {
  // 验证表单
  if (!changePasswordForm.value.username) {
    alert('请输入用户名');
    return;
  }
  if (!changePasswordForm.value.oldPassword) {
    alert('请输入旧密码');
    return;
  }
  if (!changePasswordForm.value.newPassword) {
    alert('请输入新密码');
    return;
  }
  if (changePasswordForm.value.newPassword.length < 6) {
    alert('新密码长度至少6位');
    return;
  }
  if (changePasswordForm.value.newPassword !== changePasswordForm.value.confirmPassword) {
    alert('两次输入的新密码不一致');
    return;
  }

  isChangingPassword.value = true;
  
  try {
    // 先获取用户ID
    const userRes = await userAPI.getUsers({ 
      page: 0, 
      size: 1, 
      keyword: changePasswordForm.value.username 
    });
    
    if (!userRes.data || userRes.data.length === 0) {
      alert('用户不存在');
      return;
    }
    
    const user = userRes.data[0];
    if (user.username !== changePasswordForm.value.username) {
      alert('用户不存在');
      return;
    }
    
    // 调用修改密码接口
    await userAPI.changePassword(
      user.id,
      changePasswordForm.value.oldPassword,
      changePasswordForm.value.newPassword
    );
    
    alert('密码修改成功，请使用新密码登录');
    showChangePasswordDialog.value = false;
    // 清空表单
    changePasswordForm.value = {
      username: '',
      oldPassword: '',
      newPassword: '',
      confirmPassword: ''
    };
  } catch (error) {
    console.error('修改密码失败:', error);
    alert(error.response?.data?.message || error.message || '修改密码失败，请检查旧密码是否正确');
  } finally {
    isChangingPassword.value = false;
  }
};
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

.login-container {
  background: white;
  border-radius: 12px;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.2);
  overflow: hidden;
  width: 100%;
  max-width: 400px;
}

.login-header {
  background: linear-gradient(135deg, #1a4f9c 0%, #2c6fc9 100%);
  color: white;
  padding: 30px;
  text-align: center;
}

.login-header h1 {
  margin: 0 0 10px 0;
  font-size: 28px;
  font-weight: 600;
}

.login-header p {
  margin: 0;
  font-size: 14px;
  opacity: 0.9;
}

.login-form {
  padding: 30px;
}

.login-form h2 {
  margin: 0 0 30px 0;
  color: #2c3e50;
  text-align: center;
  font-size: 24px;
}

.form-group {
  margin-bottom: 20px;
}

.form-group label {
  display: block;
  margin-bottom: 8px;
  color: #555;
  font-weight: 500;
}

.form-group input[type="text"],
.form-group input[type="password"] {
  width: 100%;
  padding: 12px;
  border: 2px solid #e1e5e9;
  border-radius: 6px;
  font-size: 16px;
  transition: border-color 0.3s;
  box-sizing: border-box;
}

.form-group input[type="text"]:focus,
.form-group input[type="password"]:focus {
  outline: none;
  border-color: #1a4f9c;
}

.form-group input[type="checkbox"] {
  margin-right: 8px;
}

.login-button {
  width: 100%;
  padding: 12px;
  background: linear-gradient(135deg, #1a4f9c 0%, #2c6fc9 100%);
  color: white;
  border: none;
  border-radius: 6px;
  font-size: 16px;
  font-weight: 600;
  cursor: pointer;
  transition: transform 0.2s;
}

.login-button:hover:not(:disabled) {
  transform: translateY(-2px);
}

.login-button:disabled {
  opacity: 0.6;
  cursor: not-allowed;
  transform: none;
}

.login-tips {
  margin-top: 20px;
  padding: 15px;
  background: #f8f9fa;
  border-radius: 6px;
  font-size: 14px;
  color: #666;
}

.login-tips p {
  margin: 5px 0;
}

.login-tips p:first-child {
  font-weight: 600;
  color: #2c3e50;
}

.login-tips a {
  color: #1a4f9c;
  text-decoration: none;
  font-weight: 600;
}

.login-tips a:hover {
  text-decoration: underline;
}

/* 修改密码对话框样式 */
.modal-mask {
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

.modal {
  background: white;
  border-radius: 8px;
  width: 90%;
  max-width: 500px;
  max-height: 90vh;
  overflow-y: auto;
}

.modal-header {
  padding: 20px;
  border-bottom: 1px solid #e1e5e9;
  font-size: 20px;
  font-weight: 600;
  color: #2c3e50;
}

.modal-body {
  padding: 20px;
}

.modal-footer {
  padding: 20px;
  border-top: 1px solid #e1e5e9;
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

.btn {
  padding: 10px 20px;
  border: none;
  border-radius: 6px;
  cursor: pointer;
  font-size: 14px;
  transition: all 0.3s;
}

.btn.primary {
  background: linear-gradient(135deg, #1a4f9c 0%, #2c6fc9 100%);
  color: white;
}

.btn.primary:hover:not(:disabled) {
  transform: translateY(-2px);
}

.btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}
</style>
