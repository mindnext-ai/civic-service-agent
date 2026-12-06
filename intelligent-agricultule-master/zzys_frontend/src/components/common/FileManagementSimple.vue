<template>
  <div class="file-management">
    <div class="section-header">
      <h3 class="section-title">文件管理</h3>
    </div>
    

    <!-- 文件搜索和列表 -->
    <div class="file-list-section">
      <div class="search-bar">
        <div class="search-input-wrapper">
          <span class="search-icon">🔍</span>
          <input 
            v-model="searchKeyword" 
            placeholder="搜索文件名..." 
            class="search-input"
          >
        </div>
        <button class="btn-primary" @click="loadFileList">
          刷新
        </button>
        <button class="btn-success" @click="showUploadDialog">
          📤 上传文件
        </button>
      </div>

      <div class="table-container">
        <table class="file-table">
          <thead>
            <tr>
              <th>文件名</th>
              <th>上传人</th>
              <th>上传时间</th>
              <th>权限</th>
              <th>操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-if="loading">
              <td colspan="5" class="loading-cell">加载中...</td>
            </tr>
            <tr v-else-if="filteredFileList.length === 0">
              <td colspan="5" class="empty-cell">暂无文件</td>
            </tr>
            <tr v-else v-for="file in filteredFileList" :key="file.id">
              <td>
                <div class="file-name">
                  <span class="file-icon">{{ getFileIcon(file.name) }}</span>
                  <span>{{ file.name }}</span>
                </div>
              </td>
              <td>{{ file.userName }}</td>
              <td>{{ formatDate(file.createTime) }}</td>
              <td>
                <span class="authority-tag" :class="getAuthorityClass(file.authority)">
                  {{ getAuthorityText(file.authority) }}
                </span>
              </td>
              <td>
                <button 
                  class="btn-small btn-primary" 
                  @click="previewFile(file)"
                  :disabled="!canPreview(file.name)"
                >
                  预览
                </button>
                <button 
                  class="btn-small btn-download" 
                  @click="downloadFile(file)"
                >
                  下载
                </button>
                <button 
                  class="btn-small btn-danger" 
                  @click="deleteFile(file)"
                >
                  删除
                </button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>

      <!-- 分页 -->
      <div class="pagination-wrapper">
        <div class="pagination">
          <button 
            class="page-btn" 
            @click="handleCurrentChange(currentPage - 1)"
            :disabled="currentPage <= 1"
          >
            上一页
          </button>
          <span class="page-info">
            第 {{ currentPage }} 页，共 {{ Math.ceil(totalFiles / pageSize) }} 页
          </span>
          <button 
            class="page-btn" 
            @click="handleCurrentChange(currentPage + 1)"
            :disabled="currentPage >= Math.ceil(totalFiles / pageSize)"
          >
            下一页
          </button>
        </div>
      </div>
    </div>

    <!-- 上传文件弹窗 -->
    <div v-if="uploadDialogVisible" class="upload-dialog-overlay" @click="closeUploadDialog">
      <div class="upload-dialog" @click.stop>
        <div class="dialog-header">
          <h3>文件上传</h3>
          <button class="close-btn" @click="closeUploadDialog">×</button>
        </div>
        
        <div class="upload-area" @click="triggerFileInput" @dragover.prevent @drop.prevent="handleDrop">
          <div class="upload-content">
            <div class="upload-icon">📁</div>
            <div class="upload-text">
              将文件拖到此处，或<em>点击上传</em>
            </div>
            <div class="upload-tip">
              支持上传 PPT、DOC、DOCX、PDF 等格式文件，单个文件不超过 50MB
            </div>
          </div>
        </div>
        
        <input 
          ref="fileInput" 
          type="file" 
          multiple 
          accept=".ppt,.pptx,.doc,.docx,.pdf"
          @change="handleFileSelect"
          style="display: none"
        >
        
        <div class="upload-actions">
          <button class="btn-primary" @click="submitUpload" :disabled="uploading">
            {{ uploading ? '上传中...' : '上传文件' }}
          </button>
          <button class="btn-secondary" @click="clearFiles">
            清空列表
          </button>
        </div>
      </div>
    </div>
  </div>

</template>

<script setup>
import { ref, computed, onMounted, defineProps } from 'vue'
import fileApi from '@/api/town-management/file'

// 定义props
const props = defineProps({
  // 部门权限标识
  authority: {
    type: String,
    required: true,
    default: 'all'
  },
  // 主题色
  themeColor: {
    type: String,
    default: '#3b5998'
  }
})

// 用户store (保留以备将来使用)
// const userStore = useUserStore()

// 文件管理相关状态
const fileInput = ref()
const selectedFiles = ref([])
const uploading = ref(false)
const loading = ref(false)
const searchKeyword = ref('')
const currentPage = ref(1)
const pageSize = ref(10)
const totalFiles = ref(0)
const fileListData = ref([])
const uploadDialogVisible = ref(false) // 控制上传弹窗显示状态

// 过滤后的文件列表
const filteredFileList = computed(() => {
  if (!searchKeyword.value) {
    return fileListData.value
  }
  return fileListData.value.filter(file => 
    file.name.toLowerCase().includes(searchKeyword.value.toLowerCase())
  )
})

// 文件上传相关方法
const triggerFileInput = () => {
  fileInput.value.click()
}

// 弹窗控制方法
const showUploadDialog = () => {
  uploadDialogVisible.value = true
}

const closeUploadDialog = () => {
  uploadDialogVisible.value = false
}

const handleFileSelect = (event) => {
  const files = Array.from(event.target.files)
  selectedFiles.value = files.filter(file => {
    const isValidType = fileApi.validateFileType(file)
    const isValidSize = fileApi.validateFileSize(file, 50)
    
    if (!isValidType) {
      alert('只能上传 PPT、DOC、DOCX、PDF 格式的文件!')
      return false
    }
    if (!isValidSize) {
      alert('文件大小不能超过 50MB!')
      return false
    }
    return true
  })
}

const handleDrop = (event) => {
  const files = Array.from(event.dataTransfer.files)
  selectedFiles.value = files.filter(file => {
    const isValidType = fileApi.validateFileType(file)
    const isValidSize = fileApi.validateFileSize(file, 50)
    
    if (!isValidType) {
      alert('只能上传 PPT、DOC、DOCX、PDF 格式的文件!')
      return false
    }
    if (!isValidSize) {
      alert('文件大小不能超过 50MB!')
      return false
    }
    return true
  })
}

const submitUpload = async () => {
  if (selectedFiles.value.length === 0) {
    alert('请选择要上传的文件!')
    return
  }
  
  uploading.value = true
  try {
    // 使用API层的uploadFile方法，支持批量上传
    const uploadPromises = selectedFiles.value.map(file => 
      fileApi.uploadFile(file, props.authority, (progressEvent) => {
        // 处理上传进度
        const percentCompleted = Math.round(
          (progressEvent.loaded * 100) / progressEvent.total
        )
        console.log(`文件 ${file.name} 上传进度: ${percentCompleted}%`)
      })
    )
    
    await Promise.all(uploadPromises)
    
    alert('文件上传成功!')
    selectedFiles.value = []
    loadFileList()
    closeUploadDialog() // 上传成功后关闭弹窗
  } catch (error) {
    alert('文件上传失败!')
    console.error('Upload error:', error)
  } finally {
    uploading.value = false
  }
}

const clearFiles = () => {
  selectedFiles.value = []
  fileInput.value.value = ''
}

// 文件列表相关方法
const loadFileList = async () => {
  loading.value = true
  try {
    const response = await fileApi.getFileList({
      authority: props.authority,
      search: searchKeyword.value,
      page: currentPage.value,
      size: pageSize.value
    })
    
    if (response.code === 200) {
      fileListData.value = response.data.list || response.data
      totalFiles.value = response.data.total || response.data.length
    } else {
      throw new Error(response.message || '获取文件列表失败')
    }
  } catch (error) {
    console.error('Load file list error:', error)
    alert('获取文件列表失败: ' + (error.message || '未知错误'))
    
    // 清空数据，显示空状态
    fileListData.value = []
    totalFiles.value = 0
  } finally {
    loading.value = false
  }
}


const handleCurrentChange = (val) => {
  currentPage.value = val
  loadFileList()
}

// 文件操作相关方法
const getFileIcon = (fileName) => {
  return fileApi.getFileIcon(fileName)
}

const getAuthorityClass = (authority) => {
  return fileApi.getAuthorityType(authority)
}

const getAuthorityText = (authority) => {
  return fileApi.getAuthorityText(authority)
}

const canPreview = (fileName) => {
  const extension = getFileExtension(fileName).toLowerCase()
  // 支持预览的文件类型：PDF、Office文档、图片
  return ['pdf', 'doc', 'docx', 'ppt', 'pptx', 'xls', 'xlsx', 'jpg', 'jpeg', 'png', 'gif', 'bmp', 'webp'].includes(extension)
}

const previewFile = async (file) => {
  try {
    // 检查文件类型
    const extension = getFileExtension(file.name).toLowerCase()
    
    if (extension === 'pdf') {
      // PDF文件预览 - 使用封装的请求对象获取带认证的预览URL
      await previewFileWithAuth(file)
    } else if (['doc', 'docx', 'ppt', 'pptx', 'xls', 'xlsx'].includes(extension)) {
      // Office文档预览 - 尝试转换为PDF预览
      await previewOfficeDocument(file)
    } else if (['jpg', 'jpeg', 'png', 'gif', 'bmp', 'webp'].includes(extension)) {
      // 图片文件预览 - 使用封装的请求对象获取带认证的预览URL
      await previewFileWithAuth(file)
    } else {
      // 其他文件类型，显示下载提示
      const previewWindow = window.open('', '_blank', 'width=1200,height=800,scrollbars=yes,resizable=yes')
      previewWindow.document.write(`
        <!DOCTYPE html>
        <html lang="zh-CN">
        <head>
          <meta charset="UTF-8">
          <meta name="viewport" content="width=device-width, initial-scale=1.0">
          <title>文件预览 - ${file.name}</title>
          <style>
            body { 
              margin: 0; 
              padding: 20px; 
              font-family: Arial, sans-serif; 
              background-color: #f5f5f5;
              display: flex;
              justify-content: center;
              align-items: center;
              height: 100vh;
            }
            .container {
              background: #fff;
              padding: 40px;
              border-radius: 8px;
              box-shadow: 0 2px 10px rgba(0,0,0,0.1);
              text-align: center;
              max-width: 500px;
            }
            .file-icon { 
              font-size: 64px; 
              margin-bottom: 20px; 
              color: #6c757d;
            }
            .file-name { 
              font-size: 18px; 
              margin-bottom: 10px; 
              color: #333; 
              word-break: break-all;
            }
            .file-type { 
              color: #666; 
              margin-bottom: 30px; 
              font-size: 14px;
            }
            .preview-note {
              color: #666;
              font-size: 14px;
              margin-bottom: 30px;
              padding: 15px;
              background-color: #f8f9fa;
              border-radius: 4px;
              text-align: left;
            }
            .download-btn {
              background-color: #007bff;
              color: white;
              padding: 12px 24px;
              border: none;
              border-radius: 4px;
              cursor: pointer;
              text-decoration: none;
              display: inline-block;
              font-size: 14px;
              transition: background-color 0.3s ease;
            }
            .download-btn:hover { 
              background-color: #0056b3; 
            }
          </style>
        </head>
        <body>
          <div class="container">
            <div class="file-icon">📄</div>
            <div class="file-name">${file.name}</div>
            <div class="file-type">${extension.toUpperCase()} 文件</div>
            <div class="preview-note">
              <p><strong>提示：</strong>此文件类型暂不支持在线预览。</p>
              <p>支持预览的文件类型：</p>
              <ul style="margin: 10px 0; padding-left: 20px;">
                <li>PDF 文档</li>
                <li>Office 文档（Word、PowerPoint、Excel）</li>
                <li>图片文件（JPG、PNG、GIF 等）</li>
              </ul>
            </div>
            <a href="/api/uploadFile/${file.id}/download" class="download-btn" download="${file.name}">
              下载文件
            </a>
          </div>
        </body>
        </html>
      `)
      previewWindow.document.close()
    }
  } catch (error) {
    console.error('预览失败:', error)
    alert('文件预览失败，请尝试下载文件查看')
  }
}

const downloadFile = async (file) => {
  try {
    // 调用后端下载接口
    await fileApi.downloadFile(file.id, file.name)
    alert('文件下载成功!')
  } catch (error) {
    alert('文件下载失败: ' + (error.message || '未知错误'))
    console.error('Download error:', error)
  }
}

// 使用封装的请求对象进行文件预览
const previewFileWithAuth = async (file) => {
  try {
    // 获取认证token
    const token = localStorage.getItem('token')
    if (!token) {
      showPreviewErrorPage(file, '请先登录后再预览文件', 'auth')
      return
    }

    // 构建带认证的预览URL - 使用preview接口获取文件流
    const previewUrl = `/api/uploadFile/${file.id}/preview`
    
    // 使用fetch获取文件流，携带认证信息
    const response = await fetch(previewUrl, {
      method: 'GET',
      headers: {
        'Authorization': `Bearer ${token}`,
        'X-Requested-With': 'XMLHttpRequest'
      }
    })

    if (!response.ok) {
      if (response.status === 403) {
        showPreviewErrorPage(file, '权限不足，无法预览此文件', 'permission')
      } else if (response.status === 404) {
        showPreviewErrorPage(file, '文件不存在或已被删除', 'notfound')
      } else {
        showPreviewErrorPage(file, '文件预览失败，请稍后重试', 'error')
      }
      return
    }

    // 获取文件内容
    const blob = await response.blob()
    
    // 检查文件大小
    if (blob.size === 0) {
      showPreviewErrorPage(file, '文件内容为空或损坏', 'empty')
      return
    }
    
    // 创建预览URL
    const objectUrl = URL.createObjectURL(blob)
    
    // 在新窗口中打开预览
    const previewWindow = window.open(objectUrl, '_blank', 'width=1200,height=800,scrollbars=yes,resizable=yes')
    
    // 检查窗口是否成功打开
    if (!previewWindow || previewWindow.closed || typeof previewWindow.closed === 'undefined') {
      showPreviewErrorPage(file, '浏览器阻止了弹窗，请允许弹窗后重试', 'popup')
      URL.revokeObjectURL(objectUrl)
      return
    }
    
    // 清理对象URL（延迟清理，确保窗口已打开）
    setTimeout(() => {
      URL.revokeObjectURL(objectUrl)
    }, 1000)

  } catch (error) {
    console.error('文件预览失败:', error)
    showPreviewErrorPage(file, '网络错误或服务器异常，请稍后重试', 'network')
  }
}

// 显示预览错误页面
const showPreviewErrorPage = (file, message) => {
  alert(message + '\n\n文件名：' + file.name + '\n\n建议：请尝试下载文件后查看')
}

// 旧的HTML错误页面函数已删除，使用简化的alert版本

const previewOfficeDocument = async (file) => {
  try {
    // 获取认证token
    const token = localStorage.getItem('token')
    if (!token) {
      alert('请先登录后再预览文件')
      return
    }

    // 尝试直接预览Office文档
    const previewUrl = `/api/uploadFile/${file.id}/preview`
    
    const response = await fetch(previewUrl, {
      method: 'GET',
      headers: {
        'Authorization': `Bearer ${token}`,
        'X-Requested-With': 'XMLHttpRequest'
      }
    })

    if (!response.ok) {
      throw new Error(`HTTP ${response.status}`)
    }

    // 检查响应内容类型
    const contentType = response.headers.get('content-type')
    
    if (contentType && contentType.includes('application/pdf')) {
      // 如果返回的是PDF，直接预览
      const blob = await response.blob()
      const objectUrl = URL.createObjectURL(blob)
      window.open(objectUrl, '_blank', 'width=1200,height=800,scrollbars=yes,resizable=yes')
      
      setTimeout(() => {
        URL.revokeObjectURL(objectUrl)
      }, 1000)
    } else {
      // 如果不是PDF，显示Office文档预览页面
      showOfficePreviewPage(file)
    }

  } catch (error) {
    console.error('Office文档预览失败:', error)
    showOfficePreviewPage(file)
  }
}

// 显示Office文档预览页面 - 简化版本
const showOfficePreviewPage = (file) => {
  alert('Office文档暂不支持在线预览\n\n文件名：' + file.name + '\n\n建议：请下载文件后使用Microsoft Office或WPS打开查看')
}

// 旧版本带HTML页面已删除


const deleteFile = async (file) => {
  if (!confirm(`确定要删除文件 "${file.name}" 吗？`)) {
    return
  }
  
  try {
    // 传递当前部门的authority参数
    const response = await fileApi.deleteFile(file.id, props.authority)
    if (response.code === 200) {
      alert('文件删除成功!')
      loadFileList()
    } else {
      throw new Error(response.message || '删除文件失败')
    }
  } catch (error) {
    alert('文件删除失败!')
    console.error('Delete error:', error)
  }
}

const formatDate = (dateString) => {
  return new Date(dateString).toLocaleString('zh-CN')
}

const getFileExtension = (fileName) => {
  const lastDotIndex = fileName.lastIndexOf('.')
  return lastDotIndex > 0 ? fileName.substring(lastDotIndex + 1) : ''
}

// 组件挂载时加载文件列表
onMounted(() => {
  loadFileList()
})
</script>

<style scoped>
.file-management {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  border: 1px solid #e9ecef;
  padding: 20px;
  margin-top: 24px;
}

.section-header {
  margin-bottom: 20px;
  position: relative;
  padding-left: 12px;
}

.section-header::before {
  content: "";
  position: absolute;
  left: 0;
  top: 50%;
  transform: translateY(-50%);
  width: 4px;
  height: 18px;
  background-color: v-bind(themeColor);
  border-radius: 2px;
}

.section-title {
  font-size: 18px;
  font-weight: 600;
  color: #343a40;
  margin: 0;
}

.upload-area {
  border: 2px dashed v-bind(themeColor);
  border-radius: 8px;
  padding: 40px;
  text-align: center;
  cursor: pointer;
  transition: all 0.3s ease;
  background-color: #f8f9fa;
}

.upload-area:hover {
  border-color: v-bind('themeColor + "cc"');
  background-color: #e9ecef;
}

.upload-content {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8px;
}

.upload-icon {
  font-size: 48px;
  margin-bottom: 8px;
}

.upload-text {
  font-size: 16px;
  color: #495057;
}

.upload-text em {
  color: v-bind(themeColor);
  font-style: normal;
}

.upload-tip {
  font-size: 12px;
  color: #6c757d;
}

.upload-actions {
  display: flex;
  gap: 12px;
  justify-content: center;
  margin-top: 16px;
}

.search-bar {
  display: flex;
  gap: 12px;
  margin-bottom: 16px;
  align-items: center;
}

.search-input-wrapper {
  position: relative;
  flex: 1;
  max-width: 300px;
}

.search-icon {
  position: absolute;
  left: 12px;
  top: 50%;
  transform: translateY(-50%);
  color: #6c757d;
}

.search-input {
  width: 100%;
  padding: 8px 12px 8px 36px;
  border: 1px solid #e9ecef;
  border-radius: 4px;
  font-size: 14px;
}

.search-input:focus {
  outline: none;
  border-color: v-bind(themeColor);
  box-shadow: 0 0 0 2px v-bind('themeColor + "1a"');
}

.table-container {
  overflow-x: auto;
  border-radius: 8px;
  border: 1px solid #e9ecef;
}

.file-table {
  width: 100%;
  border-collapse: collapse;
  background: white;
}

.file-table th {
  background-color: #f8f9fa;
  color: #495057;
  font-weight: 600;
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #e9ecef;
}

.file-table td {
  padding: 12px;
  border-bottom: 1px solid #e9ecef;
}

.file-table tr:hover {
  background-color: #f8f9fa;
}

.loading-cell, .empty-cell {
  text-align: center;
  color: #6c757d;
  font-style: italic;
}

.file-name {
  display: flex;
  align-items: center;
  gap: 8px;
}

.file-icon {
  color: v-bind(themeColor);
  font-size: 16px;
}

.authority-tag {
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
}

.authority-tag.success {
  background-color: #d4edda;
  color: #155724;
}

.authority-tag.info {
  background-color: #d1ecf1;
  color: #0c5460;
}

.btn-primary, .btn-secondary, .btn-small {
  padding: 8px 16px;
  border: none;
  border-radius: 4px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-small {
  padding: 4px 8px;
  font-size: 12px;
  margin-right: 4px;
}

.btn-primary {
  background-color: v-bind(themeColor);
  color: white;
}

.btn-primary:hover:not(:disabled) {
  background-color: v-bind('themeColor + "cc"');
}

.btn-primary:disabled {
  background-color: #6c757d;
  cursor: not-allowed;
}

.btn-secondary {
  background-color: white;
  color: v-bind(themeColor);
  border: 1px solid v-bind(themeColor);
}

.btn-secondary:hover {
  background-color: v-bind(themeColor);
  color: white;
}

.btn-danger {
  background-color: #dc3545;
  color: white;
}

.btn-danger:hover {
  background-color: #c82333;
}

.btn-success {
  background-color: v-bind(themeColor);
  color: white;
  border: none;
  padding: 10px 20px;
  border-radius: 6px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s ease;
  box-shadow: 0 2px 4px v-bind('themeColor + "33"');
  position: relative;
  overflow: hidden;
}

.btn-success:hover {
  background-color: v-bind('themeColor + "cc"');
  transform: translateY(-1px);
  box-shadow: 0 4px 8px v-bind('themeColor + "4d"');
}

.btn-success:active {
  transform: translateY(0);
  box-shadow: 0 2px 4px v-bind('themeColor + "33"');
}

.btn-success::before {
  content: '';
  position: absolute;
  top: 0;
  left: -100%;
  width: 100%;
  height: 100%;
  background: linear-gradient(90deg, transparent, rgba(255, 255, 255, 0.2), transparent);
  transition: left 0.5s;
}

.btn-success:hover::before {
  left: 100%;
}

.btn-download {
  background-color: #28a745;
  color: white;
}

.btn-download:hover {
  background-color: #218838;
}

.pagination-wrapper {
  display: flex;
  justify-content: center;
  margin-top: 20px;
}

.pagination {
  display: flex;
  align-items: center;
  gap: 12px;
}

.page-btn {
  padding: 8px 16px;
  border: 1px solid #e9ecef;
  background: white;
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.page-btn:hover:not(:disabled) {
  background-color: #f8f9fa;
  border-color: v-bind(themeColor);
}

.page-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.page-info {
  color: #6c757d;
  font-size: 14px;
}

/* 上传弹窗样式 */
.upload-dialog-overlay {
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

.upload-dialog {
  background: white;
  border-radius: 8px;
  padding: 24px;
  width: 90%;
  max-width: 600px;
  max-height: 80vh;
  overflow-y: auto;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.15);
}

.dialog-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 1px solid #e9ecef;
}

.dialog-header h3 {
  margin: 0;
  font-size: 18px;
  font-weight: 600;
  color: #343a40;
}

.close-btn {
  background: none;
  border: none;
  font-size: 24px;
  cursor: pointer;
  color: #6c757d;
  padding: 0;
  width: 30px;
  height: 30px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 4px;
  transition: all 0.3s ease;
}

.close-btn:hover {
  background-color: #f8f9fa;
  color: #343a40;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .upload-actions {
    flex-direction: column;
  }
  
  .search-bar {
    flex-direction: column;
    align-items: stretch;
  }
  
  .search-input-wrapper {
    max-width: none;
  }
  
  .file-table {
    font-size: 12px;
  }
  
  .file-table th,
  .file-table td {
    padding: 8px;
  }
  
  .btn-small {
    padding: 2px 6px;
    font-size: 11px;
  }
}

</style>
