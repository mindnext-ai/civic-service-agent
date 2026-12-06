<template>
  <div class="assistant-page">
    <header class="page-header">
      <div class="header-content">
        <div class="back-button" @click="goBack">
          <i class="fas fa-arrow-left"></i>
        </div>
        <div class="header-text">
          <h1>智慧政务助手</h1>
          <p>为您提供专业、高效的政务服务支持</p>
        </div>
      </div>
    </header>

    <div class="main-content">
      <div class="chat-container" ref="chatContainerRef">
        <div class="welcome-section" v-if="messages.length === 1">
          <div class="feature-cards">
            <div class="feature-card" @click="handleQuickAction('生成本月工作报表')">
              <i class="fas fa-file-alt"></i>
              <h3>政务报表</h3>
              <p>快速生成标准政务工作报表</p>
            </div>
            <div class="feature-card" @click="handleQuickAction('查询在职干部信息')">
              <i class="fas fa-user-tie"></i>
              <h3>人员查询</h3>
              <p>智能查询干部职工信息</p>
            </div>
            <div class="feature-card" @click="handleQuickAction('统计民生工作数据')">
              <i class="fas fa-chart-pie"></i>
              <h3>数据统计</h3>
              <p>分析民生服务工作数据</p>
            </div>
            <div class="feature-card" @click="handleQuickAction('查看最新政策文件')">
              <i class="fas fa-book"></i>
              <h3>政策文件</h3>
              <p>查询最新政策文件信息</p>
            </div>
          </div>
        </div>

        <div class="messages-wrapper">
          <div
            v-for="message in messages"
            :key="message.id"
            class="message-item"
            :class="[
              message.sender === 'user' ? 'user-message' : 'assistant-message',
              message.animate ? 'animate-in' : ''
            ]"
          >
            <div class="message-content" :class="message.type">
              <div class="message-header">
                <div class="avatar">
                  <img :src="message.sender === 'user' ? '/user-avatar.png' : '/gov-assistant-avatar.png'" :alt="message.sender">
                </div>
                <span class="sender-name">{{ message.sender === 'user' ? '您' : '政务助手' }}</span>
                <span class="message-time">{{ formatTimestamp(message.timestamp) }}</span>
              </div>

              <div class="message-body">
                <div v-if="message.type === 'text'" class="text-content">
                  {{ message.content }}
                </div>

                <div v-if="message.type === 'report'" class="report-content">
                  <div class="report-header">
                    <h4>{{ getReportTitle(message.content) }}</h4>
                    <div class="report-actions">
                      <button class="action-button" @click="downloadReport(message.content, 'pdf')">
                        <i class="fas fa-file-pdf"></i>
                        导出PDF
                      </button>
                      <button class="action-button" @click="downloadReport(message.content, 'word')">
                        <i class="fas fa-file-word"></i>
                        导出Word
                      </button>
                    </div>
                  </div>
                  <div class="report-body markdown-content" v-html="formatReport(message.content)"></div>
                </div>

                <div v-if="message.type === 'list'" class="list-content">
                  <div class="list-header">
                    <h4>人员信息</h4>
                    <div class="list-actions">
                      <button class="action-button" @click="exportToExcel(message.content)">
                        <i class="fas fa-file-excel"></i>
                        导出Excel
                      </button>
                      <button class="action-button" @click="printList(message.content)">
                        <i class="fas fa-print"></i>
                        打印
                      </button>
                    </div>
                  </div>
                  <div class="list-body">
                    <div class="list-stats">
                      <div class="stat-item">
                        <span class="stat-value">{{ message.content.length }}</span>
                        <span class="stat-label">总人数</span>
                      </div>
                      <div class="stat-item">
                        <span class="stat-value">{{ message.content.filter(p => p.status === '在职').length }}</span>
                        <span class="stat-label">在职人数</span>
                      </div>
                      <div class="stat-item">
                        <span class="stat-value">{{ message.content.filter(p => p.level === '科级').length }}</span>
                        <span class="stat-label">科级干部</span>
                      </div>
                    </div>
                    <div class="person-list">
                      <div v-for="person in message.content" :key="person.id" class="person-card">
                        <div class="person-info">
                          <div class="person-basic">
                            <div class="person-name">{{ person.name }}</div>
                            <span class="person-level">{{ person.level }}</span>
                          </div>
                          <div class="person-details">
                            <span class="department">{{ person.department }}</span>
                            <span class="role">{{ person.role }}</span>
                            <span class="status" :class="person.status">{{ person.status }}</span>
                          </div>
                          <div class="person-extra">
                            <div class="responsibility">
                              <strong>分管工作：</strong>{{ person.responsibilities.join('、') }}
                            </div>
                            <div class="contact">
                              <span><i class="fas fa-phone"></i>{{ person.phone }}</span>
                              <span><i class="fas fa-envelope"></i>{{ person.email }}</span>
                            </div>
                          </div>
                        </div>
                      </div>
                    </div>
                  </div>
                </div>

                <div v-if="message.type === 'policy'" class="policy-content">
                  <div class="policy-header">
                    <h4>{{ message.content.title }}</h4>
                    <div class="policy-meta">
                      <span><i class="fas fa-calendar"></i>{{ message.content.date }}</span>
                      <span><i class="fas fa-building"></i>{{ message.content.department }}</span>
                      <span><i class="fas fa-file-alt"></i>{{ message.content.number }}</span>
                    </div>
                  </div>
                  <div class="policy-body">
                    {{ message.content.content }}
                  </div>
                  <div class="policy-footer">
                    <button class="action-button" @click="downloadPolicy(message.content)">
                      <i class="fas fa-download"></i>
                      下载文件
                    </button>
                  </div>
                </div>

                <div v-if="message.type === 'thinking'" class="thinking-content">
                  <div class="typing-indicator">
                    <span></span>
                    <span></span>
                    <span></span>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <div class="input-section">
        <div class="suggestion-chips" v-if="suggestions.length > 0">
          <button 
            v-for="suggestion in suggestions" 
            :key="suggestion"
            class="suggestion-chip"
            @click="handleSuggestion(suggestion)"
          >
            {{ suggestion }}
          </button>
        </div>
        <div class="input-group">
          <button 
            class="voice-input-button" 
            @click="toggleVoiceInput"
            :class="{ 'recording': isRecording }"
            :title="isRecording ? '停止录音' : '开始语音输入'"
          >
            <i class="fas" :class="isRecording ? 'fa-stop' : 'fa-microphone'"></i>
          </button>
          <input
            type="text"
            v-model="userInput"
            class="message-input"
            placeholder="请输入您的问题，如'生成工作报表'或'查询干部信息'..."
            @keyup.enter="handleSendMessage"
            @input="handleInputChange"
            :disabled="isThinking"
          />
          <button 
            class="send-button" 
            @click="handleSendMessage" 
            :disabled="!userInput.trim() || isThinking"
          >
            <i class="fas fa-paper-plane"></i>
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, nextTick } from 'vue';
import { useRouter } from 'vue-router';
import { assistantAPI } from '@/api';

const router = useRouter();
const userInput = ref('');
const messages = ref([]);
const chatContainerRef = ref(null);
const isThinking = ref(false);
const isRecording = ref(false);
const suggestions = ref([]);

// 扩展人员数据结构（用于演示）
// const allPeople = [
//   { 
//     id: 1, 
//     name: '张三', 
//     department: '便民服务中心', 
//     role: '主任', 
//     level: '科级',
//     status: '在职', 
//     responsibilities: ['便民服务', '政务公开', '信访接待'],
//     phone: '0571-12345678',
//     email: 'zhangsan@gov.cn',
//     education: '本科',
//     politicalStatus: '中共党员',
//     entryDate: '2010-01-01'
//   },
//   { 
//     id: 2, 
//     name: '李四', 
//     department: '经济发展办', 
//     role: '副主任', 
//     level: '科级',
//     status: '在职', 
//     responsibilities: ['经济规划', '项目审批', '招商引资'],
//     phone: '0571-12345679',
//     email: 'lisi@gov.cn',
//     education: '研究生',
//     politicalStatus: '中共党员',
//     entryDate: '2012-06-01'
//   },
//   { 
//     id: 3, 
//     name: '王五', 
//     department: '党建办', 
//     role: '主任', 
//     level: '科级',
//     status: '在职', 
//     responsibilities: ['党建工作', '组织建设', '党风廉政'],
//     phone: '0571-12345670',
//     email: 'wangwu@gov.cn',
//     education: '本科',
//     politicalStatus: '中共党员',
//     entryDate: '2008-09-01'
//   }
// ];

// 建议问题列表
const questionSuggestions = [
  '生成本月工作报表',
  '查询在职干部信息',
  '统计民生工作数据',
  '查看最新政策文件',
  '查询便民服务事项',
  '生成党建工作总结'
];

const goBack = () => {
  router.back();
};

const scrollToBottom = () => {
  nextTick(() => {
    if (chatContainerRef.value) {
      chatContainerRef.value.scrollTop = chatContainerRef.value.scrollHeight;
    }
  });
};

const formatTimestamp = (timestamp) => {
  return new Date(timestamp).toLocaleTimeString([], { 
    hour: '2-digit', 
    minute: '2-digit',
    hour12: false 
  });
};

const getReportTitle = (content) => {
  const match = content.match(/^# (.*?)$/m);
  return match ? match[1] : '报告详情';
};

const handleQuickAction = (action) => {
  userInput.value = action;
  handleSendMessage();
};

const handleInputChange = () => {
  const input = userInput.value.toLowerCase();
  if (input) {
    suggestions.value = questionSuggestions.filter(q => 
      q.toLowerCase().includes(input) && q.toLowerCase() !== input
    ).slice(0, 3);
  } else {
    suggestions.value = [];
  }
};

const handleSuggestion = (suggestion) => {
  userInput.value = suggestion;
  handleSendMessage();
};

const toggleVoiceInput = () => {
  isRecording.value = !isRecording.value;
  // 这里可以添加语音输入的实现
};

const escapeHtml = (s) => String(s == null ? '' : s)
  .replace(/&/g, '&amp;')
  .replace(/</g, '&lt;')
  .replace(/>/g, '&gt;');

const formatReport = (content) => {
  return escapeHtml(content)
    .replace(/^# (.*?)$/gm, '<h1>$1</h1>')
    .replace(/^## (.*?)$/gm, '<h2>$1</h2>')
    .replace(/^### (.*?)$/gm, '<h3>$1</h3>')
    .replace(/\*\*(.*?)\*\*/g, '<strong>$1</strong>')
    .replace(/\n/g, '<br>');
};

const downloadReport = async (content, format) => {
  try {
    // 调用后端API生成文档
    const response = await assistantAPI.downloadDocument({
      content: content,
      title: '工作报告',
      format: format
    });
    
    if (response.code === 200) {
      const data = response.data;
      let blob;
      if (data.encoding === 'base64') {
        const bin = atob(data.document);
        const arr = new Uint8Array(bin.length);
        for (let i = 0; i < bin.length; i++) arr[i] = bin.charCodeAt(i);
        blob = new Blob([arr], { type: data.mimeType });
      } else {
        blob = new Blob([data.document], { type: data.mimeType });
      }
      const url = window.URL.createObjectURL(blob);
      const link = document.createElement('a');
      link.href = url;
      link.download = data.fileName;
      document.body.appendChild(link);
      link.click();
      document.body.removeChild(link);
      window.URL.revokeObjectURL(url);
    } else {
      alert('下载失败：' + response.message);
    }
  } catch (error) {
    console.error('下载报告失败:', error);
    alert('下载失败，请稍后再试');
  }
};

const exportToExcel = (data) => {
  try {
    // 创建CSV格式的数据
    const headers = ['姓名', '部门', '职务', '职级', '状态', '手机号', '邮箱', '分管工作'];
    const csvContent = [
      headers.join(','),
      ...data.map(person => [
        person.name,
        person.department,
        person.position,
        person.level,
        person.status,
        person.phone,
        person.email,
        person.responsibilities
      ].join(','))
    ].join('\n');
    
    // 创建下载链接
    const blob = new Blob(['\ufeff' + csvContent], { type: 'text/csv;charset=utf-8;' });
    const url = window.URL.createObjectURL(blob);
    const link = document.createElement('a');
    link.href = url;
    link.download = `人员信息_${new Date().toLocaleDateString()}.csv`;
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
    window.URL.revokeObjectURL(url);
  } catch (error) {
    console.error('导出Excel失败:', error);
    alert('导出失败，请稍后再试');
  }
};

const printList = (data) => {
  try {
    // 创建打印内容
    const printContent = `
      <html>
        <head>
          <title>人员信息表</title>
          <style>
            body { font-family: Arial, sans-serif; margin: 20px; }
            table { width: 100%; border-collapse: collapse; margin-top: 20px; }
            th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
            th { background-color: #f2f2f2; }
            .header { text-align: center; margin-bottom: 20px; }
          </style>
        </head>
        <body>
          <div class="header">
            <h2>人员信息表</h2>
            <p>打印时间：${new Date().toLocaleString()}</p>
          </div>
          <table>
            <thead>
              <tr>
                <th>姓名</th>
                <th>部门</th>
                <th>职务</th>
                <th>职级</th>
                <th>状态</th>
                <th>手机号</th>
                <th>邮箱</th>
                <th>分管工作</th>
              </tr>
            </thead>
            <tbody>
              ${data.map(person => `
                <tr>
                  <td>${person.name}</td>
                  <td>${person.department}</td>
                  <td>${person.position}</td>
                  <td>${person.level}</td>
                  <td>${person.status}</td>
                  <td>${person.phone}</td>
                  <td>${person.email}</td>
                  <td>${person.responsibilities}</td>
                </tr>
              `).join('')}
            </tbody>
          </table>
        </body>
      </html>
    `;
    
    // 打开新窗口进行打印
    const printWindow = window.open('', '_blank');
    printWindow.document.write(printContent);
    printWindow.document.close();
    printWindow.print();
  } catch (error) {
    console.error('打印失败:', error);
    alert('打印失败，请稍后再试');
  }
};

const downloadPolicy = (policy) => {
  try {
    // 创建政策文件内容
    const content = `
${policy.title}

文件编号：${policy.number}
发布日期：${policy.date}
发布部门：${policy.department}

${policy.content}
    `;
    
    // 创建下载链接
    const blob = new Blob(['\ufeff' + content], { type: 'text/plain;charset=utf-8;' });
    const url = window.URL.createObjectURL(blob);
    const link = document.createElement('a');
    link.href = url;
    link.download = `${policy.title}.txt`;
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
    window.URL.revokeObjectURL(url);
  } catch (error) {
    console.error('下载政策文件失败:', error);
    alert('下载失败，请稍后再试');
  }
};

const handleSendMessage = () => {
  const trimmedInput = userInput.value.trim();
  if (!trimmedInput || isThinking.value) return;

  messages.value.push({
    id: Date.now(),
    sender: 'user',
    type: 'text',
    content: trimmedInput,
    timestamp: new Date(),
    animate: true
  });
  userInput.value = '';
  suggestions.value = [];
  scrollToBottom();
  getAssistantResponse(trimmedInput);
};

const getAssistantResponse = async (query) => {
  isThinking.value = true;
  const thinkingMessageId = Date.now() + '_thinking';
  messages.value.push({
    id: thinkingMessageId,
    sender: 'assistant',
    type: 'thinking',
    content: '思考中...',
    timestamp: new Date(),
    animate: true
  });
  scrollToBottom();

  try {
    // 调用后端API
    const response = await assistantAPI.chat({ question: query });
    
    // 移除思考中的消息
    messages.value = messages.value.filter(msg => msg.id !== thinkingMessageId);
    
    if (response.code === 200) {
      const assistantResponse = {
        id: Date.now(),
        sender: 'assistant',
        type: response.data.type || 'text',
        content: response.data.content,
        timestamp: new Date(),
        animate: true
      };
      
      messages.value.push(assistantResponse);
      
      // 根据响应类型提供后续建议
      if (response.data.type === 'list') {
        suggestions.value = [
          `生成${response.data.content[0]?.department || '部门'}工作报告`,
          '查看相关政策文件',
          '导出人员信息表'
        ];
      } else if (response.data.type === 'report') {
        suggestions.value = [
          '导出报告文档',
          '查看相关人员名单',
          '查询相关政策文件'
        ];
      } else if (response.data.type === 'policy') {
        suggestions.value = [
          '查看配套文件',
          '生成工作报告',
          '查询相关人员'
        ];
      }
    } else {
      // API调用失败，显示错误信息
      const errorResponse = {
        id: Date.now(),
        sender: 'assistant',
        type: 'text',
        content: '抱歉，服务暂时不可用，请稍后再试。',
        timestamp: new Date(),
        animate: true
      };
      messages.value.push(errorResponse);
    }
  } catch (error) {
    console.error('调用助手API失败:', error);
    
    // 移除思考中的消息
    messages.value = messages.value.filter(msg => msg.id !== thinkingMessageId);
    
    // 显示错误信息
    const errorResponse = {
      id: Date.now(),
      sender: 'assistant',
      type: 'text',
      content: '抱歉，服务暂时不可用，请稍后再试。',
      timestamp: new Date(),
      animate: true
    };
    messages.value.push(errorResponse);
  } finally {
    isThinking.value = false;
    scrollToBottom();
  }
};

// 初始化函数
const initializeAssistant = async () => {
  try {
    // 从后端获取建议问题
    const response = await assistantAPI.getSuggestions();
    if (response.code === 200) {
      questionSuggestions.value = response.data;
    }
  } catch (error) {
    console.error('获取建议问题失败:', error);
  }
  
  // 添加初始欢迎消息
  messages.value.push({
    id: Date.now(),
    sender: 'assistant',
    type: 'text',
    content: '您好！我是智慧政务助手。我可以帮您：\n1. 生成各类政务工作报表\n2. 查询干部职工信息\n3. 统计民生服务数据\n4. 查阅政策文件资料\n\n请问有什么可以帮您？',
    timestamp: new Date(),
    animate: true
  });
};

// 页面加载时初始化
initializeAssistant();
</script>

<style scoped>
.assistant-page {
  height: 100vh;
  display: flex;
  flex-direction: column;
  background-color: #f5f7fa;
}

.page-header {
  background: linear-gradient(135deg, #1a4f9c 0%, #2c6fc9 100%);
  padding: 1rem;
  color: white;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

.header-content {
  max-width: 1200px;
  margin: 0 auto;
  display: flex;
  align-items: center;
  gap: 1rem;
}

.back-button {
  width: 36px;
  height: 36px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: rgba(255,255,255,0.2);
  border-radius: 50%;
  cursor: pointer;
  transition: background 0.3s;
}

.back-button:hover {
  background: rgba(255,255,255,0.3);
}

.header-text h1 {
  margin: 0;
  font-size: 1.5rem;
  font-weight: 600;
}

.header-text p {
  margin: 0.25rem 0 0;
  font-size: 0.875rem;
  opacity: 0.9;
}

.main-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  max-width: 1200px;
  margin: 0 auto;
  width: 100%;
  padding: 1rem;
  overflow: hidden;
}

.chat-container {
  flex: 1;
  overflow-y: auto;
  padding: 1rem;
  margin-bottom: 1rem;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.05);
}

.welcome-section {
  padding: 1rem;
}

.feature-cards {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(240px, 1fr));
  gap: 1rem;
  margin: 1rem 0;
}

.feature-card {
  background: white;
  padding: 1.5rem;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.05);
  cursor: pointer;
  transition: transform 0.3s, box-shadow 0.3s;
  border: 1px solid #e6e8eb;
  text-align: center;
}

.feature-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
}

.feature-card i {
  font-size: 2rem;
  color: #1a4f9c;
  margin-bottom: 1rem;
}

.feature-card h3 {
  margin: 0.5rem 0;
  color: #2c3e50;
  font-size: 1.125rem;
}

.feature-card p {
  margin: 0;
  color: #666;
  font-size: 0.875rem;
}

.message-item {
  margin-bottom: 1.5rem;
  opacity: 0;
  transform: translateY(20px);
}

.message-item.animate-in {
  animation: slideIn 0.3s forwards;
}

@keyframes slideIn {
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.message-content {
  max-width: 85%;
  margin-left: auto;
  margin-right: auto;
}

.user-message .message-content {
  margin-left: auto;
}

.assistant-message .message-content {
  margin-right: auto;
}

.message-header {
  display: flex;
  align-items: center;
  gap: 0.5rem;
  margin-bottom: 0.5rem;
}

.avatar {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  overflow: hidden;
  background: #f0f2f5;
}

.avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.sender-name {
  font-weight: 500;
  color: #2c3e50;
}

.message-time {
  font-size: 0.75rem;
  color: #666;
  margin-left: auto;
}

.message-body {
  background: white;
  padding: 1rem;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0,0,0,0.05);
  border: 1px solid #e6e8eb;
}

.user-message .message-body {
  background: #e8f0fe;
  border-color: #d0e1fd;
}

.text-content {
  white-space: pre-wrap;
  line-height: 1.5;
}

.report-content, .list-content, .policy-content {
  background: white;
  border-radius: 8px;
  overflow: hidden;
}

.report-header, .list-header, .policy-header {
  padding: 1rem;
  border-bottom: 1px solid #e6e8eb;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.report-header h4, .list-header h4, .policy-header h4 {
  margin: 0;
  color: #2c3e50;
  font-size: 1.125rem;
}

.report-actions, .list-actions {
  display: flex;
  gap: 0.5rem;
}

.action-button {
  display: inline-flex;
  align-items: center;
  gap: 0.5rem;
  padding: 0.5rem 1rem;
  border: none;
  border-radius: 4px;
  background: #f0f2f5;
  color: #2c3e50;
  font-size: 0.875rem;
  cursor: pointer;
  transition: background 0.3s;
}

.action-button:hover {
  background: #e6e8eb;
}

.action-button i {
  font-size: 1rem;
}

.report-body, .list-body, .policy-body {
  padding: 1rem;
}

.markdown-content {
  line-height: 1.6;
}

.markdown-content h1 {
  font-size: 1.5rem;
  margin: 1.5rem 0 1rem;
  color: #2c3e50;
}

.markdown-content h2 {
  font-size: 1.25rem;
  margin: 1.25rem 0 0.75rem;
  color: #2c3e50;
}

.markdown-content h3 {
  font-size: 1.125rem;
  margin: 1rem 0 0.5rem;
  color: #2c3e50;
}

.list-stats {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(120px, 1fr));
  gap: 1rem;
  margin-bottom: 1.5rem;
  background: #f8fafc;
  padding: 1rem;
  border-radius: 8px;
}

.stat-item {
  text-align: center;
}

.stat-value {
  display: block;
  font-size: 1.5rem;
  font-weight: 600;
  color: #1a4f9c;
}

.stat-label {
  font-size: 0.875rem;
  color: #666;
}

.person-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 1rem;
}

.person-card {
  background: white;
  border: 1px solid #e6e8eb;
  border-radius: 8px;
  padding: 1rem;
  transition: transform 0.3s, box-shadow 0.3s;
}

.person-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0,0,0,0.05);
}

.person-basic {
  display: flex;
  align-items: center;
  gap: 0.5rem;
  margin-bottom: 0.5rem;
}

.person-name {
  font-size: 1.125rem;
  font-weight: 500;
  color: #2c3e50;
}

.person-level {
  padding: 0.25rem 0.5rem;
  background: #e8f0fe;
  color: #1a4f9c;
  border-radius: 4px;
  font-size: 0.75rem;
}

.person-details {
  display: flex;
  flex-wrap: wrap;
  gap: 0.5rem;
  margin-bottom: 0.75rem;
}

.department, .role, .status {
  padding: 0.25rem 0.5rem;
  background: #f0f2f5;
  border-radius: 4px;
  font-size: 0.75rem;
  color: #666;
}

.status.在职 {
  background: #e6f4ea;
  color: #1e8e3e;
}

.person-extra {
  font-size: 0.875rem;
  color: #666;
}

.responsibility {
  margin-bottom: 0.5rem;
}

.contact {
  display: flex;
  gap: 1rem;
}

.contact span {
  display: flex;
  align-items: center;
  gap: 0.25rem;
}

.policy-meta {
  display: flex;
  gap: 1rem;
  margin-top: 0.5rem;
}

.policy-meta span {
  display: flex;
  align-items: center;
  gap: 0.25rem;
  font-size: 0.875rem;
  color: #666;
}

.policy-footer {
  margin-top: 1rem;
  padding-top: 1rem;
  border-top: 1px solid #e6e8eb;
}

.thinking-content {
  display: flex;
  justify-content: center;
  padding: 1rem;
}

.typing-indicator {
  display: flex;
  gap: 0.5rem;
}

.typing-indicator span {
  width: 8px;
  height: 8px;
  background: #1a4f9c;
  border-radius: 50%;
  animation: typing 1s infinite;
}

.typing-indicator span:nth-child(2) {
  animation-delay: 0.2s;
}

.typing-indicator span:nth-child(3) {
  animation-delay: 0.4s;
}

@keyframes typing {
  0%, 100% {
    transform: translateY(0);
  }
  50% {
    transform: translateY(-5px);
  }
}

.input-section {
  background: white;
  padding: 1rem;
  border-radius: 8px;
  box-shadow: 0 -2px 4px rgba(0,0,0,0.05);
}

.suggestion-chips {
  display: flex;
  gap: 0.5rem;
  margin-bottom: 1rem;
  flex-wrap: wrap;
}

.suggestion-chip {
  padding: 0.5rem 1rem;
  background: #f0f2f5;
  border: 1px solid #e6e8eb;
  border-radius: 20px;
  font-size: 0.875rem;
  color: #2c3e50;
  cursor: pointer;
  transition: all 0.3s;
}

.suggestion-chip:hover {
  background: #e8f0fe;
  border-color: #d0e1fd;
  color: #1a4f9c;
}

.input-group {
  display: flex;
  gap: 0.5rem;
  align-items: center;
}

.voice-input-button {
  width: 40px;
  height: 40px;
  border: none;
  border-radius: 50%;
  background: #f0f2f5;
  color: #666;
  cursor: pointer;
  transition: all 0.3s;
  display: flex;
  align-items: center;
  justify-content: center;
}

.voice-input-button:hover {
  background: #e8f0fe;
  color: #1a4f9c;
}

.voice-input-button.recording {
  background: #ff4d4f;
  color: white;
  animation: pulse 1.5s infinite;
}

@keyframes pulse {
  0% {
    box-shadow: 0 0 0 0 rgba(255, 77, 79, 0.4);
  }
  70% {
    box-shadow: 0 0 0 10px rgba(255, 77, 79, 0);
  }
  100% {
    box-shadow: 0 0 0 0 rgba(255, 77, 79, 0);
  }
}

.message-input {
  flex: 1;
  padding: 0.75rem 1rem;
  border: 1px solid #e6e8eb;
  border-radius: 20px;
  font-size: 1rem;
  outline: none;
  transition: border-color 0.3s;
}

.message-input:focus {
  border-color: #1a4f9c;
}

.message-input:disabled {
  background: #f5f7fa;
  cursor: not-allowed;
}

.send-button {
  width: 40px;
  height: 40px;
  border: none;
  border-radius: 50%;
  background: #1a4f9c;
  color: white;
  cursor: pointer;
  transition: all 0.3s;
  display: flex;
  align-items: center;
  justify-content: center;
}

.send-button:hover:not(:disabled) {
  background: #2c6fc9;
  transform: scale(1.05);
}

.send-button:disabled {
  background: #c0c4cc;
  cursor: not-allowed;
}

@media (max-width: 768px) {
  .page-header {
    padding: 0.75rem;
  }

  .header-text h1 {
    font-size: 1.25rem;
  }

  .main-content {
    padding: 0.5rem;
  }

  .feature-cards {
    grid-template-columns: 1fr;
  }

  .message-content {
    max-width: 95%;
  }

  .person-list {
    grid-template-columns: 1fr;
  }

  .report-actions, .list-actions {
    flex-direction: column;
  }

  .action-button {
    width: 100%;
    justify-content: center;
  }
}
</style>