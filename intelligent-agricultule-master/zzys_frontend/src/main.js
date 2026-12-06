import { createApp } from 'vue';
import App from './App.vue';
import router from '../src/router';
import pinia from './store';
import { useUserStore } from './store/user';

// Element Plus 组件手动引入
import {
  ElButton,
  ElUpload,
  ElTable,
  ElTableColumn,
  ElInput,
  ElPagination,
  ElTag,
  ElIcon
} from 'element-plus';
import 'element-plus/dist/index.css';
import './assets/responsive.css';

const app = createApp(App);
app.use(router);
app.use(pinia);

// 注册 Element Plus 组件
app.component('ElButton', ElButton);
app.component('ElUpload', ElUpload);
app.component('ElTable', ElTable);
app.component('ElTableColumn', ElTableColumn);
app.component('ElInput', ElInput);
app.component('ElPagination', ElPagination);
app.component('ElTag', ElTag);
app.component('ElIcon', ElIcon);

// 初始化用户状态：若已登录则拉取用户信息，确保导航可见性正确
const userStore = useUserStore();
if (userStore.token) {
  userStore.getCurrentUser().catch(() => {/* ignore */});
}

app.mount('#app');