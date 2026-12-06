<template>
  <div class="government-portal login-page">

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <div class="login-container">
          <div class="login-banner">
            <div class="banner-content">
              <h2 class="banner-title">下曲镇政务管理系统</h2>
              <p class="banner-desc">高效、便捷、智能的政务管理平台</p>
              <div class="banner-image">
                <img src="/image/government-illustration.png" alt="政务管理系统插图" />
              </div>
            </div>
          </div>
          <div class="login-form-container">
            <div class="login-header">
              <h2 class="login-title">用户登录</h2>
              <p class="login-subtitle">欢迎使用下曲镇政务管理系统</p>
            </div>
            <div class="login-tabs">
              <div 
                class="login-tab" 
                :class="{ active: loginType === 'account' }" 
                @click="loginType = 'account'"
              >
                账号密码登录
              </div>
              <div 
                class="login-tab" 
                :class="{ active: loginType === 'phone' }" 
                @click="loginType = 'phone'"
              >
                手机号登录
              </div>
            </div>
            
            <!-- 账号密码登录表单 -->
            <form class="login-form" v-if="loginType === 'account'" @submit.prevent="handleLogin">
              <div class="form-group">
                <label for="username">用户名</label>
                <div class="input-with-icon">
                  <i class="icon-user"></i>
                  <input 
                    type="text" 
                    id="username" 
                    v-model="accountForm.username" 
                    class="form-control" 
                    placeholder="请输入用户名"
                    required
                  />
                </div>
                <div class="form-error" v-if="accountErrors.username">{{ accountErrors.username }}</div>
              </div>
              <div class="form-group">
                <label for="password">密码</label>
                <div class="input-with-icon">
                  <i class="icon-lock"></i>
                  <input 
                    :type="showPassword ? 'text' : 'password'" 
                    id="password" 
                    v-model="accountForm.password" 
                    class="form-control" 
                    placeholder="请输入密码"
                    required
                  />
                  <button 
                    type="button" 
                    class="toggle-password" 
                    @click="showPassword = !showPassword"
                  >
                    <i :class="showPassword ? 'icon-eye-off' : 'icon-eye'"></i>
                  </button>
                </div>
                <div class="form-error" v-if="accountErrors.password">{{ accountErrors.password }}</div>
              </div>
              <div class="form-group captcha-group" v-if="needCaptcha">
                <label for="captcha">验证码</label>
                <div class="captcha-container">
                  <input 
                    type="text" 
                    id="captcha" 
                    v-model="accountForm.captcha" 
                    class="form-control" 
                    placeholder="请输入验证码"
                    required
                  />
                  <div class="captcha-image" @click="refreshCaptcha">
                    <!-- 实际项目中这里应该是后端生成的验证码图片 -->
                    <div class="mock-captcha">{{ mockCaptcha }}</div>
                  </div>
                </div>
                <div class="form-error" v-if="accountErrors.captcha">{{ accountErrors.captcha }}</div>
              </div>
              <div class="form-options">
                <div class="remember-me">
                  <input type="checkbox" id="remember" v-model="accountForm.remember" />
                  <label for="remember">记住我</label>
                </div>
                <a href="#" class="forgot-password" @click.prevent="showForgotPasswordModal">忘记密码？</a>
              </div>
              <button type="submit" class="btn-login" :disabled="isLoading">
                <span v-if="!isLoading">登录</span>
                <span v-else class="loading-spinner"></span>
              </button>
            </form>
            
            <!-- 手机号登录表单 -->
            <form class="login-form" v-if="loginType === 'phone'" @submit.prevent="handlePhoneLogin">
              <div class="form-group">
                <label for="phone">手机号</label>
                <div class="input-with-icon">
                  <i class="icon-phone"></i>
                  <input 
                    type="tel" 
                    id="phone" 
                    v-model="phoneForm.phone" 
                    class="form-control" 
                    placeholder="请输入手机号"
                    required
                  />
                </div>
                <div class="form-error" v-if="phoneErrors.phone">{{ phoneErrors.phone }}</div>
              </div>
              <div class="form-group">
                <label for="sms-code">验证码</label>
                <div class="input-with-button">
                  <input 
                    type="text" 
                    id="sms-code" 
                    v-model="phoneForm.code" 
                    class="form-control" 
                    placeholder="请输入短信验证码"
                    required
                  />
                  <button 
                    type="button" 
                    class="btn-send-code" 
                    :disabled="countdown > 0 || !isValidPhone"
                    @click="sendSmsCode"
                  >
                    {{ countdown > 0 ? `${countdown}秒后重新获取` : '获取验证码' }}
                  </button>
                </div>
                <div class="form-error" v-if="phoneErrors.code">{{ phoneErrors.code }}</div>
              </div>
              <div class="form-options">
                <div class="remember-me">
                  <input type="checkbox" id="remember-phone" v-model="phoneForm.remember" />
                  <label for="remember-phone">记住我</label>
                </div>
              </div>
              <button type="submit" class="btn-login" :disabled="isLoading">
                <span v-if="!isLoading">登录</span>
                <span v-else class="loading-spinner"></span>
              </button>
            </form>
            
            <div class="login-footer">
              <p>还没有账号？<a href="#" @click.prevent="showRegisterModal">申请注册</a></p>
              <p class="help-text">如遇登录问题，请联系系统管理员</p>
              <p class="help-text">电话：0351-12345678</p>
            </div>
          </div>
        </div>
      </div>
    </main>

    <!-- 页脚 -->
    <footer class="footer">
      <div class="container">
        <div class="footer-content">
          <p>版权所有 © 2023 下曲镇人民政府 | 网站备案号：晋ICP备12345678号</p>
          <p>地址：山西省某市某县下曲镇政府大楼 | 联系电话：0351-12345678</p>
        </div>
      </div>
    </footer>

    <!-- 忘记密码模态框 -->
    <div class="modal-overlay" v-if="showForgotPassword" @click="closeForgotPasswordModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3>找回密码</h3>
          <button class="close-btn" @click="closeForgotPasswordModal">×</button>
        </div>
        <div class="modal-body">
          <div class="form-group">
            <label>用户名</label>
            <input type="text" v-model="forgotForm.username" class="form-control" placeholder="请输入用户名">
          </div>
          <div class="form-group">
            <label>手机号</label>
            <input type="tel" v-model="forgotForm.phone" class="form-control" placeholder="请输入注册时的手机号">
          </div>
          <div class="form-group">
            <label>验证码</label>
            <div class="input-with-button">
              <input type="text" v-model="forgotForm.code" class="form-control" placeholder="请输入短信验证码">
              <button 
                type="button" 
                class="btn-send-code" 
                :disabled="forgotCountdown > 0 || !isValidForgotPhone"
                @click="sendForgotSmsCode"
              >
                {{ forgotCountdown > 0 ? `${forgotCountdown}秒后重新获取` : '获取验证码' }}
              </button>
            </div>
          </div>
          <div class="form-group">
            <label>新密码</label>
            <input type="password" v-model="forgotForm.newPassword" class="form-control" placeholder="请输入新密码">
          </div>
          <div class="form-group">
            <label>确认新密码</label>
            <input type="password" v-model="forgotForm.confirmPassword" class="form-control" placeholder="请再次输入新密码">
          </div>
        </div>
        <div class="modal-footer">
          <button class="cancel-btn" @click="closeForgotPasswordModal">取消</button>
          <button class="confirm-btn" @click="resetPassword" :disabled="!canResetPassword">重置密码</button>
        </div>
      </div>
    </div>

    <!-- 注册模态框 -->
    <div class="modal-overlay" v-if="showRegister" @click="closeRegisterModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3>申请注册</h3>
          <button class="close-btn" @click="closeRegisterModal">×</button>
        </div>
        <div class="modal-body">
          <div class="form-group">
            <label>用户名</label>
            <input type="text" v-model="registerForm.username" class="form-control" placeholder="请输入用户名">
          </div>
          <div class="form-group">
            <label>真实姓名</label>
            <input type="text" v-model="registerForm.realName" class="form-control" placeholder="请输入真实姓名">
          </div>
          <div class="form-group">
            <label>身份证号</label>
            <input type="text" v-model="registerForm.idCard" class="form-control" placeholder="请输入身份证号">
          </div>
          <div class="form-group">
            <label>手机号</label>
            <input type="tel" v-model="registerForm.phone" class="form-control" placeholder="请输入手机号">
          </div>
          <div class="form-group">
            <label>验证码</label>
            <div class="input-with-button">
              <input type="text" v-model="registerForm.code" class="form-control" placeholder="请输入短信验证码">
              <button 
                type="button" 
                class="btn-send-code" 
                :disabled="registerCountdown > 0 || !isValidRegisterPhone"
                @click="sendRegisterSmsCode"
              >
                {{ registerCountdown > 0 ? `${registerCountdown}秒后重新获取` : '获取验证码' }}
              </button>
            </div>
          </div>
          <div class="form-group">
            <label>密码</label>
            <input type="password" v-model="registerForm.password" class="form-control" placeholder="请输入密码">
          </div>
          <div class="form-group">
            <label>确认密码</label>
            <input type="password" v-model="registerForm.confirmPassword" class="form-control" placeholder="请再次输入密码">
          </div>
          <div class="form-group">
            <label>单位/部门</label>
            <select v-model="registerForm.department" class="form-control">
              <option value="">请选择单位/部门</option>
              <option value="党政办">党政办公室</option>
              <option value="经济发展办">经济发展办公室</option>
              <option value="社会事务办">社会事务办公室</option>
              <option value="综合执法办">综合执法办公室</option>
              <option value="便民服务办">便民服务办公室</option>
              <option value="便民服务站">便民服务站</option>
              <option value="综治中心">综治中心</option>
              <option value="党群服务中心">党群服务中心</option>
              <option value="其他">其他</option>
            </select>
          </div>
          <div class="form-group agreement-group">
            <input type="checkbox" id="agreement" v-model="registerForm.agreement">
            <label for="agreement">我已阅读并同意<a href="#" @click.stop>《用户注册协议》</a>和<a href="#" @click.stop>《隐私政策》</a></label>
          </div>
        </div>
        <div class="modal-footer">
          <button class="cancel-btn" @click="closeRegisterModal">取消</button>
          <button class="confirm-btn" @click="register" :disabled="!canRegister">提交申请</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted} from 'vue';
import router from '@/router';

// 登录类型
const loginType = ref('account');

// 账号密码登录表单
const accountForm = ref({
  username: '',
  password: '',
  captcha: '',
  remember: false
});

// 手机号登录表单
const phoneForm = ref({
  phone: '',
  code: '',
  remember: false
});

// 忘记密码表单
const forgotForm = ref({
  username: '',
  phone: '',
  code: '',
  newPassword: '',
  confirmPassword: ''
});

// 注册表单
const registerForm = ref({
  username: '',
  realName: '',
  idCard: '',
  phone: '',
  code: '',
  password: '',
  confirmPassword: '',
  department: '',
  agreement: false
});

// 表单错误信息
const accountErrors = ref({
  username: '',
  password: '',
  captcha: ''
});

const phoneErrors = ref({
  phone: '',
  code: ''
});

// 状态变量
const isLoading = ref(false);
const showPassword = ref(false);
const needCaptcha = ref(false);
const mockCaptcha = ref('');
const countdown = ref(0);
const forgotCountdown = ref(0);
const registerCountdown = ref(0);
const showForgotPassword = ref(false);
const showRegister = ref(false);
let countdownTimer = null;
let forgotCountdownTimer = null;
let registerCountdownTimer = null;

// 计算属性
const isValidPhone = computed(() => {
  const phoneRegex = /^1[3-9]\d{9}$/;
  return phoneRegex.test(phoneForm.value.phone);
});

const isValidForgotPhone = computed(() => {
  const phoneRegex = /^1[3-9]\d{9}$/;
  return phoneRegex.test(forgotForm.value.phone);
});

const isValidRegisterPhone = computed(() => {
  const phoneRegex = /^1[3-9]\d{9}$/;
  return phoneRegex.test(registerForm.value.phone);
});

const canResetPassword = computed(() => {
  return forgotForm.value.username && 
         forgotForm.value.phone && 
         forgotForm.value.code && 
         forgotForm.value.newPassword && 
         forgotForm.value.confirmPassword && 
         forgotForm.value.newPassword === forgotForm.value.confirmPassword;
});

const canRegister = computed(() => {
  return registerForm.value.username && 
         registerForm.value.realName && 
         registerForm.value.idCard && 
         registerForm.value.phone && 
         registerForm.value.code && 
         registerForm.value.password && 
         registerForm.value.confirmPassword && 
         registerForm.value.password === registerForm.value.confirmPassword && 
         registerForm.value.department && 
         registerForm.value.agreement;
});

const PERMISSION_ROUTES = {
  admin: '/admin',
  max_mangener: '/town/max-mangener',

  adminlaw_staff: '/town/administrative-law-office/staff',
  adminlaw_supervisor: '/town/administrative-law-office/supervisor',

  economic_staff: '/town/economic-development-office/staff',
  economic_supervisor: '/town/economic-development-office/supervisor',

  party_politics_staff: '/town/party-politics-office/staff',
  party_politics_supervisor: '/town/party-politics-office/supervisor',

  social_affairs_staff: '/town/social-affairs-office/staff',
  social_affairs_supervisor: '/town/social-affairs-office/supervisor',

  veteran_service_staff: '/town/veteran-service/staff',
  veteran_service_supervisor: '/town/veteran-service/supervisor',

  party_service_staff: '/town/party-building-service/staff',
  party_service_supervisor: '/town/party-building-service/supervisor',

  public_service_staff: '/town/public-service/staff',
  public_service_supervisor: '/town/public-service/supervisor'

};

// 模拟用户数据接口
const fetchUserData = (username, password) => {
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      // 测试数据 - 实际项目应从后端获取
      const users = [
        { username: 'admin', password: '123', role: 'admin'},
        { username: 'max_mangener', password: '123', role: 'max_mangener'},
        { username: 'adminlaw_staff', password: '123', role: 'adminlaw_staff'},
        { username: 'adminlaw_supervisor', password: '123', role: 'adminlaw_supervisor'},
        { username: 'economic_staff', password: '123', role: 'economic_staff'},
        { username: 'economic_supervisor', password: '123', role: 'economic_supervisor'},
        { username: 'party_politics_staff', password: '123', role: 'party_politics_staff'},
        { username: 'party_politics_supervisor', password: '123', role: 'party_politics_supervisor'},
        { username: 'social_affairs_staff', password: '123', role: 'social_affairs_staff'},
        { username: 'social_affairs_supervisor', password: '123', role: 'social_affairs_supervisor'},
        { username: 'veteran_service_staff', password: '123', role: 'veteran_service_staff'},
        { username: 'veteran_service_supervisor', password: '123', role: 'veteran_service_supervisor'},
        { username: 'party_service_staff', password: '123', role: 'party_service_staff'},
        { username: 'party_service_supervisor', password: '123', role: 'party_service_supervisor'},
        { username: 'public_service_staff', password: '123', role: 'public_service_staff'},
        { username: 'public_service_supervisor', password: '123', role: 'public_service_supervisor'}
        
      ];

      const user = users.find(u => u.username === username && u.password === password);
      user ? resolve(user) : reject(new Error('Invalid credentials'));
    }, 1500);
  });
};

// 修改后的登录逻辑
const handleLogin = async () => {
  
  try {
    isLoading.value = true;
    accountErrors.value.password = '';
    needCaptcha.value = false;

    // 调用登录接口获取用户数据
    const userData = await fetchUserData(
      accountForm.value.username,
      accountForm.value.password
    );

    // 保存用户信息到本地存储
    localStorage.setItem('currentUser', JSON.stringify({
      ...userData,
      token: 'mock-jwt-token-' + userData.role
    }));

    // 根据权限跳转对应页面
    const targetRoute = PERMISSION_ROUTES[userData.role] || '/403';
    router.push({
      path: targetRoute,
      query: { role: userData.role } // 携带角色信息用于页面权限校验
    });

  } catch (error) {
    console.error('Login failed:', error);
    accountErrors.value.password = '用户名或密码错误';
    needCaptcha.value = true;
    refreshCaptcha();
    isLoading.value = false;
  }
};

// 修改原代码中的setTimeout部分
setTimeout(() => {
  isLoading.value = false;
  
  if (accountForm.value.username && accountForm.value.password) {
    handleLogin();
  }
}, 1500);

const refreshCaptcha = () => {
  // 生成随机验证码
  const chars = '0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ';
  let captcha = '';
  for (let i = 0; i < 4; i++) {
    captcha += chars.charAt(Math.floor(Math.random() * chars.length));
  }
  mockCaptcha.value = captcha;
};

const sendSmsCode = () => {
  if (!isValidPhone.value) {
    phoneErrors.value.phone = '请输入正确的手机号';
    return;
  }
  
  // 开始倒计时
  countdown.value = 60;
  countdownTimer = setInterval(() => {
    countdown.value--;
    if (countdown.value <= 0) {
      clearInterval(countdownTimer);
    }
  }, 1000);
  
  // 模拟发送短信验证码
  console.log('发送验证码到手机:', phoneForm.value.phone);
  // 实际项目中应该调用API发送短信
};

const sendForgotSmsCode = () => {
  if (!isValidForgotPhone.value) {
    return;
  }
  
  // 开始倒计时
  forgotCountdown.value = 60;
  forgotCountdownTimer = setInterval(() => {
    forgotCountdown.value--;
    if (forgotCountdown.value <= 0) {
      clearInterval(forgotCountdownTimer);
    }
  }, 1000);
  
  // 模拟发送短信验证码
  console.log('发送验证码到手机:', forgotForm.value.phone);
  // 实际项目中应该调用API发送短信
};

const sendRegisterSmsCode = () => {
  if (!isValidRegisterPhone.value) {
    return;
  }
  
  // 开始倒计时
  registerCountdown.value = 60;
  registerCountdownTimer = setInterval(() => {
    registerCountdown.value--;
    if (registerCountdown.value <= 0) {
      clearInterval(registerCountdownTimer);
    }
  }, 1000);
  
  // 模拟发送短信验证码
  console.log('发送验证码到手机:', registerForm.value.phone);
  // 实际项目中应该调用API发送短信
};

const showForgotPasswordModal = () => {
  showForgotPassword.value = true;
  forgotForm.value = {
    username: '',
    phone: '',
    code: '',
    newPassword: '',
    confirmPassword: ''
  };
};

const closeForgotPasswordModal = () => {
  showForgotPassword.value = false;
};

const resetPassword = () => {
  if (!canResetPassword.value) return;
  
  // 模拟重置密码请求
  console.log('重置密码:', forgotForm.value);
  // 实际项目中应该调用API重置密码
  
  alert('密码重置成功，请使用新密码登录！');
  closeForgotPasswordModal();
};

const showRegisterModal = () => {
  showRegister.value = true;
  registerForm.value = {
    username: '',
    realName: '',
    idCard: '',
    phone: '',
    code: '',
    password: '',
    confirmPassword: '',
    department: '',
    agreement: false
  };
};

const closeRegisterModal = () => {
  showRegister.value = false;
};

const register = () => {
  if (!canRegister.value) return;
  
  // 模拟注册请求
  console.log('注册信息:', registerForm.value);
  // 实际项目中应该调用API提交注册申请
  
  alert('注册申请已提交，请等待管理员审核！');
  closeRegisterModal();
};

// 生命周期钩子
onMounted(() => {
  refreshCaptcha();
});

onUnmounted(() => {
  // 清除所有定时器
  if (countdownTimer) clearInterval(countdownTimer);
  if (forgotCountdownTimer) clearInterval(forgotCountdownTimer);
  if (registerCountdownTimer) clearInterval(registerCountdownTimer);
});
</script>

<style scoped>
/* 全局样式 */
.government-portal {
  font-family: "Microsoft YaHei", "SimSun", sans-serif;
  color: #333;
  line-height: 1.5;
  background-color: #f5f5f5;
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.container {
  width: 100%;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 15px;
}

/* 头部样式 */
.header {
  background-color: #fff;
  padding: 15px 0;
}

.header-container {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.logo-area {
  display: flex;
  align-items: center;
}

.emblem {
  width: 60px;
  height: 60px;
  margin-right: 15px;
}

.site-title {
  color: #d9251c;
  font-size: 28px;
  font-weight: bold;
  margin: 0;
}

.top-nav {
  display: flex;
  align-items: center;
}

.external-links {
  display: flex;
  list-style: none;
  padding: 0;
  margin: 0;
}

.external-links li {
  margin-left: 15px;
}

.external-links a {
  color: #666;
  text-decoration: none;
  font-size: 14px;
}

.external-links a:hover {
  color: #d9251c;
}

/* 主导航栏样式 */
.main-nav {
  background-color: #0e5bae;
  padding: 0;
}

.nav-links {
  display: flex;
  list-style: none;
  padding: 0;
  margin: 0;
}

.nav-links li {
  flex: 1;
  text-align: center;
}

.nav-links a {
  display: block;
  color: #fff;
  text-decoration: none;
  padding: 15px 0;
  font-size: 18px;
  font-weight: bold;
}

.nav-links a:hover {
  background-color: #0a4a8e;
}

/* 主要内容区域样式 */
.main-content {
  flex: 1;
  padding: 40px 0;
}

/* 登录页面样式 */
.login-container {
  display: flex;
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  overflow: hidden;
  min-height: 500px;
}

.login-banner {
  flex: 1;
  background-color: #1890ff;
  color: #fff;
  padding: 40px;
  display: flex;
  flex-direction: column;
  justify-content: center;
}

.banner-content {
  max-width: 400px;
}

.banner-title {
  font-size: 28px;
  margin: 0 0 15px 0;
  font-weight: bold;
}

.banner-desc {
  font-size: 16px;
  margin: 0 0 30px 0;
  opacity: 0.9;
}

.banner-image {
  margin-top: 20px;
  text-align: center;
}

.banner-image img {
  max-width: 100%;
  height: auto;
}

.login-form-container {
  flex: 1;
  padding: 40px;
  max-width: 450px;
}

.login-header {
  text-align: center;
  margin-bottom: 30px;
}

.login-title {
  font-size: 24px;
  margin: 0 0 10px 0;
  color: #333;
}

.login-subtitle {
  font-size: 14px;
  color: #666;
  margin: 0;
}

.login-tabs {
  display: flex;
  border-bottom: 1px solid #e8e8e8;
  margin-bottom: 20px;
}

.login-tab {
  flex: 1;
  text-align: center;
  padding: 10px 0;
  cursor: pointer;
  font-size: 14px;
  color: #666;
  transition: all 0.3s;
  border-bottom: 2px solid transparent;
}

.login-tab.active {
  color: #1890ff;
  border-bottom-color: #1890ff;
}

.login-form {
  margin-bottom: 20px;
}

.form-group {
  margin-bottom: 20px;
}

.form-group label {
  display: block;
  margin-bottom: 5px;
  font-size: 14px;
  color: #666;
}

.input-with-icon {
  position: relative;
}

.input-with-icon i {
  position: absolute;
  left: 10px;
  top: 50%;
  transform: translateY(-50%);
  color: #999;
}

.input-with-icon input {
  padding-left: 35px;
}

.toggle-password {
  position: absolute;
  right: 10px;
  top: 50%;
  transform: translateY(-50%);
  background: none;
  border: none;
  cursor: pointer;
  color: #999;
}

.form-control {
  width: 100%;
  height: 40px;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 0 15px;
  font-size: 14px;
  transition: all 0.3s;
}

.form-control:focus {
  border-color: #1890ff;
  outline: none;
  box-shadow: 0 0 0 2px rgba(24, 144, 255, 0.2);
}

.form-error {
  font-size: 12px;
  color: #f5222d;
  margin-top: 5px;
}

.captcha-group {
  margin-bottom: 15px;
}

.captcha-container {
  display: flex;
  gap: 10px;
}

.captcha-container input {
  flex: 1;
}

.captcha-image {
  width: 100px;
  height: 40px;
  border: 1px solid #ddd;
  border-radius: 4px;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  overflow: hidden;
}

.mock-captcha {
  font-family: 'Courier New', monospace;
  font-size: 18px;
  font-weight: bold;
  letter-spacing: 2px;
  color: #333;
  background: linear-gradient(45deg, #f2f2f2, #e6e6e6);
  width: 100%;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
}

.form-options {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.remember-me {
  display: flex;
  align-items: center;
}

.remember-me input {
  margin-right: 5px;
}

.forgot-password {
  font-size: 14px;
  color: #1890ff;
  text-decoration: none;
}

.btn-login {
  width: 100%;
  height: 40px;
  background-color: #1890ff;
  border: none;
  border-radius: 4px;
  color: #fff;
  font-size: 16px;
  cursor: pointer;
  transition: all 0.3s;
  display: flex;
  align-items: center;
  justify-content: center;
}

.btn-login:hover {
  background-color: #40a9ff;
}

.btn-login:disabled {
  opacity: 0.7;
  cursor: not-allowed;
}

.loading-spinner {
  width: 20px;
  height: 20px;
  border: 2px solid rgba(255, 255, 255, 0.3);
  border-radius: 50%;
  border-top-color: #fff;
  animation: spin 1s linear infinite;
}

@keyframes spin {
  to {
    transform: rotate(360deg);
  }
}

.input-with-button {
  display: flex;
  gap: 10px;
}

.input-with-button input {
  flex: 1;
}

.btn-send-code {
  width: 120px;
  height: 40px;
  background-color: #1890ff;
  border: none;
  border-radius: 4px;
  color: #fff;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s;
  white-space: nowrap;
}

.btn-send-code:hover {
  background-color: #40a9ff;
}

.btn-send-code:disabled {
  background-color: #f5f5f5;
  color: #999;
  cursor: not-allowed;
}

.other-login-methods {
  margin-top: 30px;
}

.divider {
  position: relative;
  text-align: center;
  margin-bottom: 20px;
}

.divider::before {
  content: '';
  position: absolute;
  top: 50%;
  left: 0;
  right: 0;
  height: 1px;
  background-color: #e8e8e8;
  z-index: 1;
}

.divider span {
  position: relative;
  z-index: 2;
  background-color: #fff;
  padding: 0 10px;
  font-size: 14px;
  color: #999;
}

.login-methods {
  display: flex;
  justify-content: center;
  gap: 20px;
}

.method-btn {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  border: 1px solid #ddd;
  background-color: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: all 0.3s;
  font-size: 20px;
  color: #666;
}

.method-btn:hover {
  border-color: #1890ff;
  color: #1890ff;
}

.login-footer {
  margin-top: 30px;
  text-align: center;
}

.login-footer p {
  margin: 5px 0;
  font-size: 14px;
  color: #666;
}

.login-footer a {
  color: #1890ff;
  text-decoration: none;
}

.help-text {
  font-size: 12px;
  color: #999;
}

/* 页脚样式 */
.footer {
  background-color: #f0f2f5;
  padding: 20px 0;
  margin-top: auto;
}

.footer-content {
  text-align: center;
  font-size: 12px;
  color: #666;
}

.footer-content p {
  margin: 5px 0;
}

/* 图标样式 */
.icon-user::before {
  content: "👤";
}

.icon-lock::before {
  content: "🔒";
}

.icon-eye::before {
  content: "👁";
}

.icon-eye-off::before {
  content: "🙈";
}

.icon-phone::before {
  content: "📱";
}

.icon-certificate::before {
  content: "🔐";
}

.icon-wechat::before {
  content: "💬";
}

.icon-alipay::before {
  content: "💰";
}

.icon-help::before {
  content: "?";
  display: inline-block;
  width: 16px;
  height: 16px;
  line-height: 16px;
  text-align: center;
  border-radius: 50%;
  background-color: #ccc;
  color: #fff;
  margin-right: 5px;
}

.icon-settings::before {
  content: "⚙";
  margin-right: 5px;
}

.icon-chevron-left::before {
  content: "<";
}

.icon-chevron-right::before {
  content: ">";
}

/* 模态框样式 */
.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 1000;
}

.modal-container {
  background-color: #fff;
  border-radius: 4px;
  width: 500px;
  max-width: 90%;
  max-height: 90vh;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
  display: flex;
  flex-direction: column;
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 20px;
  border-bottom: 1px solid #eee;
}

.modal-header h3 {
  margin: 0;
  font-size: 18px;
  color: #333;
}

.close-btn {
  background: none;
  border: none;
  font-size: 20px;
  cursor: pointer;
  color: #999;
}

.modal-body {
  padding: 20px;
  overflow-y: auto;
}

.modal-footer {
  padding: 15px 20px;
  border-top: 1px solid #eee;
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

.cancel-btn,
.confirm-btn {
  height: 36px;
  border-radius: 4px;
  padding: 0 15px;
  font-size: 14px;
  cursor: pointer;
}

.cancel-btn {
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  color: #666;
}

.confirm-btn {
  background-color: #1890ff;
  border: none;
  color: #fff;
}

.confirm-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.agreement-group {
  display: flex;
  align-items: flex-start;
}

.agreement-group input {
  margin-right: 5px;
  margin-top: 3px;
}

.agreement-group label {
  font-size: 14px;
  color: #666;
}

.agreement-group a {
  color: #1890ff;
  text-decoration: none;
}

/* 响应式设计 */
@media (max-width: 992px) {
  .login-container {
    flex-direction: column;
  }
  
  .login-banner {
    padding: 30px;
  }
  
  .login-form-container {
    max-width: none;
  }
}

@media (max-width: 768px) {
  .header-container {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .top-nav {
    margin-top: 10px;
    width: 100%;
  }
  
  .external-links {
    width: 100%;
    justify-content: space-between;
  }
  
  .nav-links {
    flex-wrap: wrap;
  }
  
  .nav-links li {
    flex: 0 0 50%;
  }
  
  .login-banner {
    display: none;
  }
  
  .login-form-container {
    padding: 20px;
  }
  
  .form-options {
    flex-direction: column;
    align-items: flex-start;
    gap: 10px;
  }
  
  .input-with-button {
    flex-direction: column;
    gap: 10px;
  }
  
  .btn-send-code {
    width: 100%;
  }
}
</style>