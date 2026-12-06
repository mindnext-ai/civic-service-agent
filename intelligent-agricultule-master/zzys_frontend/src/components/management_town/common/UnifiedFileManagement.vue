<template>
  <div class="unified-file-management">
    <div class="page-header">
      <h2 class="page-title">统一文件管理</h2>
      <p class="page-subtitle">管理所有部门的文件，根据您的权限查看和操作文件</p>
    </div>

    <!-- 文件搜索和操作栏 -->
    <div class="action-bar">
      <div class="search-input-wrapper">
        <span class="search-icon">🔍</span>
        <input
          v-model="searchKeyword"
          placeholder="搜索文件名..."
          class="search-input"
          @keyup.enter="handleSearch"
        >
        <button class="btn-search" @click="handleSearch">搜索</button>
        <button class="btn-reset" @click="resetSearch" v-if="searchKeyword">重置</button>
      </div>
      <div class="action-buttons">
        <button class="btn-primary" @click="loadFileList">
          <span>🔄</span> 刷新
        </button>
        <button class="btn-success" @click="showUploadDialog">
          <span>📤</span> 上传文件
        </button>
      </div>
    </div>

    <!-- 文件列表 -->
    <div class="file-list-section">
      <div class="table-container">
        <table class="file-table">
          <thead>
            <tr>
              <th>文件名</th>
              <th>上传人</th>
              <th>上传时间</th>
              <th>所属部门</th>
              <th>操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-if="loading">
              <td colspan="5" class="loading-cell">加载中...</td>
            </tr>
            <tr v-else-if="fileListData.length === 0">
              <td colspan="5" class="empty-cell">
                {{ searchKeyword ? '未找到匹配的文件' : '暂无文件' }}
              </td>
            </tr>
            <tr v-else v-for="file in fileListData" :key="file.id">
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
                  title="预览文件"
                >
                  预览
                </button>
                <button
                  class="btn-small btn-download"
                  @click="downloadFile(file)"
                  title="下载文件"
                >
                  下载
                </button>
                <button
                  class="btn-small btn-danger"
                  @click="deleteFile(file)"
                  :disabled="!canDelete(file)"
                  title="删除文件"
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
            第 {{ currentPage }} 页，共 {{ Math.ceil(totalFiles / pageSize) }} 页，共 {{ totalFiles }} 条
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

        <!-- 选择上传部门 -->
        <div class="upload-dept-select" v-if="userAccessibleDepartments.length > 1">
          <label>上传到部门：<span style="color: red;">*</span></label>
          <select v-model="uploadDepartment" class="dept-select" required>
            <option value="" disabled>请选择部门</option>
            <option
              v-for="dept in userAccessibleDepartments"
              :key="dept.value"
              :value="dept.value"
            >
              {{ dept.label }}
            </option>
          </select>
        </div>
        <div class="upload-dept-select" v-else-if="userAccessibleDepartments.length === 1">
          <label>上传到部门：</label>
          <span class="dept-display">{{ userAccessibleDepartments[0].label }}</span>
        </div>

        <div
          class="upload-area"
          @click="triggerFileInput"
          @dragover.prevent
          @drop.prevent="handleDrop"
        >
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
          <button class="btn-primary" @click="submitUpload" :disabled="uploading || selectedFiles.length === 0">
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
import { ref, computed, onMounted } from 'vue'
import { useUserStore } from '@/store/user'
import fileApi from '@/api/town-management/file'

// 用户store
const userStore = useUserStore()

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
const uploadDialogVisible = ref(false)
const uploadDepartment = ref(null) // 上传文件时选择的部门

// 所有部门列表（不包含all，all只是权限标识）
const allDepartments = [
  { value: 'party_build', label: '党建办' },
  { value: 'party_politics', label: '党政办' },
  { value: 'economic_development', label: '经济发展办' },
  { value: 'social_affairs', label: '社会事务办' },
  { value: 'law_enforcement', label: '行政执法办' },
  { value: 'convenience_service', label: '便民服务中心' },
  { value: 'party_service', label: '党群服务中心' },
  { value: 'veteran_service', label: '退役军人服务站' }
]

// 获取用户有权限的部门列表（用于上传时选择）
const userAccessibleDepartments = computed(() => {
  const user = userStore.user
  if (!user || !user.authoritys) {
    return []
  }

  const userAuthorities = user.authoritys.split(',').map(auth => auth.trim())
  const hasAllPermission = userAuthorities.includes('all')

  if (hasAllPermission) {
    // 拥有全部权限，返回所有部门
    return allDepartments
  }

  // 根据用户权限过滤部门
  return allDepartments.filter(dept => userAuthorities.includes(dept.value))
})

// 检查用户是否有权限访问指定部门
const hasPermission = (authority) => {
  const user = userStore.user
  if (!user || !user.authoritys) {
    return false
  }

  const userAuthorities = user.authoritys.split(',').map(auth => auth.trim())
  // all 权限可以访问所有部门
  if (userAuthorities.includes('all')) {
    return true
  }
  // 检查是否有该部门的权限
  return userAuthorities.includes(authority)
}

// 检查是否可以删除文件
const canDelete = (file) => {
  const user = userStore.user
  if (!user) return false

  // 只有管理员才能删除
  const allowedRoles = ['ADMIN', 'SUPER_ADMIN']
  if (!allowedRoles.includes(user.role)) {
    return false
  }

  // 检查是否有该部门的权限
  return hasPermission(file.authority)
}

// 加载文件列表（直接加载用户有权限的所有文件）
const loadFileList = async () => {
  loading.value = true
  try {
    // 直接查询所有用户有权限的文件（使用'all'，后端会根据用户权限过滤）
    const response = await fileApi.getFileList({
      authority: 'all', // 使用'all'表示查询所有有权限的文件
      search: searchKeyword.value,
      page: currentPage.value,
      size: pageSize.value
    })

    if (response.code === 200) {
      const data = response.data
      if (Array.isArray(data)) {
        fileListData.value = data
        totalFiles.value = data.length
      } else if (data.list) {
        fileListData.value = data.list
        totalFiles.value = data.total || data.list.length
      } else {
        fileListData.value = []
        totalFiles.value = 0
      }
    } else {
      throw new Error(response.message || '获取文件列表失败')
    }
  } catch (error) {
    console.error('Load file list error:', error)
    alert('获取文件列表失败: ' + (error.message || '未知错误'))
    fileListData.value = []
    totalFiles.value = 0
  } finally {
    loading.value = false
  }
}

// 搜索
const handleSearch = () => {
  currentPage.value = 1
  loadFileList()
}

// 重置搜索
const resetSearch = () => {
  searchKeyword.value = ''
  currentPage.value = 1
  loadFileList()
}

// 分页
const handleCurrentChange = (val) => {
  currentPage.value = val
  loadFileList()
}

// 文件上传相关方法
const triggerFileInput = () => {
  fileInput.value.click()
}

const showUploadDialog = () => {
  // 检查是否有可上传的部门
  if (userAccessibleDepartments.value.length === 0) {
    alert('您没有文件上传权限')
    return
  }

  uploadDialogVisible.value = true
  // 默认选择第一个可访问的部门（必须选择具体部门，不能是null或'all'）
  if (userAccessibleDepartments.value.length > 0) {
    uploadDepartment.value = userAccessibleDepartments.value[0].value
  } else {
    uploadDepartment.value = null
  }
}

const closeUploadDialog = () => {
  uploadDialogVisible.value = false
  selectedFiles.value = []
  uploadDepartment.value = null // 重置上传部门选择
  if (fileInput.value) {
    fileInput.value.value = ''
  }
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

  // 必须选择部门
  if (!uploadDepartment.value) {
    alert('请选择文件所属部门!')
    return
  }

  // 检查上传权限
  if (!hasPermission(uploadDepartment.value)) {
    alert('您没有权限上传到该部门')
    return
  }

  uploading.value = true
  try {
    const uploadPromises = selectedFiles.value.map(file =>
      fileApi.uploadFile(file, uploadDepartment.value, (progressEvent) => {
        const percentCompleted = Math.round(
          (progressEvent.loaded * 100) / progressEvent.total
        )
        console.log(`文件 ${file.name} 上传进度: ${percentCompleted}%`)
      })
    )

    await Promise.all(uploadPromises)

    alert('文件上传成功!')
    selectedFiles.value = []
    closeUploadDialog()
    loadFileList()
  } catch (error) {
    alert('文件上传失败: ' + (error.message || '未知错误'))
    console.error('Upload error:', error)
  } finally {
    uploading.value = false
  }
}

const clearFiles = () => {
  selectedFiles.value = []
  if (fileInput.value) {
    fileInput.value.value = ''
  }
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
  return fileApi.canPreview(fileName)
}

const previewFile = async (file) => {
  try {
    const extension = getFileExtension(file.name).toLowerCase()

    if (extension === 'pdf') {
      await previewFileWithAuth(file)
    } else if (['doc', 'docx', 'ppt', 'pptx', 'xls', 'xlsx'].includes(extension)) {
      await previewOfficeDocument(file)
    } else if (['jpg', 'jpeg', 'png', 'gif', 'bmp', 'webp'].includes(extension)) {
      await previewFileWithAuth(file)
    } else {
      alert('此文件类型暂不支持在线预览，请下载后查看')
    }
  } catch (error) {
    console.error('预览失败:', error)
    alert('文件预览失败，请尝试下载文件查看')
  }
}

const previewFileWithAuth = async (file) => {
  try {
    const token = localStorage.getItem('token')
    if (!token) {
      alert('请先登录后再预览文件')
      return
    }

    const previewUrl = `/api/uploadFile/${file.id}/preview`

    const response = await fetch(previewUrl, {
      method: 'GET',
      headers: {
        'Authorization': `Bearer ${token}`,
        'X-Requested-With': 'XMLHttpRequest'
      }
    })

    if (!response.ok) {
      if (response.status === 403) {
        alert('权限不足，无法预览此文件')
      } else if (response.status === 404) {
        alert('文件不存在或已被删除')
      } else {
        alert('文件预览失败，请稍后重试')
      }
      return
    }

    const blob = await response.blob()

    if (blob.size === 0) {
      alert('文件内容为空或损坏')
      return
    }

    const objectUrl = URL.createObjectURL(blob)
    const previewWindow = window.open(objectUrl, '_blank', 'width=1200,height=800,scrollbars=yes,resizable=yes')

    if (!previewWindow || previewWindow.closed || typeof previewWindow.closed === 'undefined') {
      alert('浏览器阻止了弹窗，请允许弹窗后重试')
      URL.revokeObjectURL(objectUrl)
      return
    }

    setTimeout(() => {
      URL.revokeObjectURL(objectUrl)
    }, 1000)
  } catch (error) {
    console.error('文件预览失败:', error)
    alert('网络错误或服务器异常，请稍后重试')
  }
}

const previewOfficeDocument = async (file) => {
  try {
    const token = localStorage.getItem('token')
    if (!token) {
      alert('请先登录后再预览文件')
      return
    }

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

    const contentType = response.headers.get('content-type')

    if (contentType && contentType.includes('application/pdf')) {
      const blob = await response.blob()
      const objectUrl = URL.createObjectURL(blob)
      window.open(objectUrl, '_blank', 'width=1200,height=800,scrollbars=yes,resizable=yes')

      setTimeout(() => {
        URL.revokeObjectURL(objectUrl)
      }, 1000)
    } else {
      alert('Office文档暂不支持在线预览\n\n建议：请下载文件后使用Microsoft Office或WPS打开查看')
    }
  } catch (error) {
    console.error('Office文档预览失败:', error)
    alert('Office文档暂不支持在线预览\n\n建议：请下载文件后使用Microsoft Office或WPS打开查看')
  }
}

const downloadFile = async (file) => {
  try {
    await fileApi.downloadFile(file.id, file.name)
    // 不显示成功提示，让浏览器自然处理下载
  } catch (error) {
    alert('文件下载失败: ' + (error.message || '未知错误'))
    console.error('Download error:', error)
  }
}

const deleteFile = async (file) => {
  if (!confirm(`确定要删除文件 "${file.name}" 吗？`)) {
    return
  }

  // 检查删除权限
  if (!canDelete(file)) {
    alert('您没有权限删除此文件')
    return
  }

  try {
    const response = await fileApi.deleteFile(file.id, file.authority)
    if (response.code === 200) {
      alert('文件删除成功!')
      loadFileList()
    } else {
      throw new Error(response.message || '删除文件失败')
    }
  } catch (error) {
    alert('文件删除失败: ' + (error.message || '未知错误'))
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

// 组件挂载时初始化
onMounted(() => {
  // 检查用户权限
  const user = userStore.user
  if (!user || !user.authoritys) {
    alert('您没有文件查看权限')
    return
  }
  // 直接加载所有有权限的文件
  loadFileList()
})
</script>

<style scoped>
.unified-file-management {
  padding: 20px;
  background-color: #f5f7fb;
  min-height: calc(100vh - 60px);
}

.page-header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 24px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 2px 10px rgba(102, 126, 234, 0.15);
}

.page-title {
  font-size: 24px;
  font-weight: 600;
  margin: 0 0 8px 0;
}

.page-subtitle {
  font-size: 14px;
  opacity: 0.9;
  margin: 0;
}

/* 部门筛选 */
.department-filter {
  background: white;
  padding: 16px;
  border-radius: 8px;
  margin-bottom: 20px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  border: 1px solid #e9ecef;
}

.filter-label {
  font-weight: 600;
  color: #495057;
  margin-bottom: 12px;
}

.department-tabs {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.dept-tab {
  padding: 8px 16px;
  border: 1px solid #dee2e6;
  border-radius: 4px;
  background: white;
  color: #495057;
  cursor: pointer;
  transition: all 0.3s ease;
  font-size: 14px;
}

.dept-tab:hover {
  border-color: #667eea;
  color: #667eea;
}

.dept-tab.active {
  background: #667eea;
  color: white;
  border-color: #667eea;
}

/* 操作栏 */
.action-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: white;
  padding: 16px;
  border-radius: 8px;
  margin-bottom: 20px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  border: 1px solid #e9ecef;
  flex-wrap: wrap;
  gap: 12px;
}

.search-input-wrapper {
  display: flex;
  align-items: center;
  flex: 1;
  min-width: 300px;
  gap: 8px;
}

.search-icon {
  color: #6c757d;
  font-size: 18px;
}

.search-input {
  flex: 1;
  padding: 8px 12px;
  border: 1px solid #e9ecef;
  border-radius: 4px;
  font-size: 14px;
}

.search-input:focus {
  outline: none;
  border-color: #667eea;
  box-shadow: 0 0 0 2px rgba(102, 126, 234, 0.1);
}

.btn-search,
.btn-reset {
  padding: 8px 16px;
  border: 1px solid #dee2e6;
  border-radius: 4px;
  background: white;
  color: #495057;
  cursor: pointer;
  transition: all 0.3s ease;
  font-size: 14px;
}

.btn-search:hover {
  background: #667eea;
  color: white;
  border-color: #667eea;
}

.btn-reset:hover {
  background: #6c757d;
  color: white;
  border-color: #6c757d;
}

.action-buttons {
  display: flex;
  gap: 8px;
}

.btn-primary,
.btn-success {
  padding: 8px 16px;
  border: none;
  border-radius: 4px;
  color: white;
  cursor: pointer;
  transition: all 0.3s ease;
  font-size: 14px;
  display: flex;
  align-items: center;
  gap: 6px;
}

.btn-primary {
  background: #667eea;
}

.btn-primary:hover {
  background: #5568d3;
}

.btn-success {
  background: #28a745;
}

.btn-success:hover {
  background: #218838;
}

/* 文件列表 */
.file-list-section {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  border: 1px solid #e9ecef;
  overflow: hidden;
}

.table-container {
  overflow-x: auto;
}

.file-table {
  width: 100%;
  border-collapse: collapse;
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

.loading-cell,
.empty-cell {
  text-align: center;
  color: #6c757d;
  font-style: italic;
  padding: 40px;
}

.file-name {
  display: flex;
  align-items: center;
  gap: 8px;
}

.file-icon {
  color: #667eea;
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

.btn-small {
  padding: 4px 8px;
  border: none;
  border-radius: 4px;
  font-size: 12px;
  cursor: pointer;
  margin-right: 4px;
  transition: all 0.3s ease;
}

.btn-small.btn-primary {
  background-color: #667eea;
  color: white;
}

.btn-small.btn-primary:hover:not(:disabled) {
  background-color: #5568d3;
}

.btn-small.btn-primary:disabled {
  background-color: #adb5bd;
  cursor: not-allowed;
}

.btn-small.btn-download {
  background-color: #28a745;
  color: white;
}

.btn-small.btn-download:hover {
  background-color: #218838;
}

.btn-small.btn-danger {
  background-color: #dc3545;
  color: white;
}

.btn-small.btn-danger:hover:not(:disabled) {
  background-color: #c82333;
}

.btn-small.btn-danger:disabled {
  background-color: #adb5bd;
  cursor: not-allowed;
}

/* 分页 */
.pagination-wrapper {
  display: flex;
  justify-content: center;
  padding: 20px;
  border-top: 1px solid #e9ecef;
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
  border-color: #667eea;
}

.page-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.page-info {
  color: #6c757d;
  font-size: 14px;
}

/* 上传弹窗 */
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

.upload-dept-select {
  margin-bottom: 16px;
  display: flex;
  align-items: center;
  gap: 12px;
}

.upload-dept-select label {
  font-weight: 500;
  color: #495057;
}

.dept-select {
  flex: 1;
  padding: 8px 12px;
  border: 1px solid #e9ecef;
  border-radius: 4px;
  font-size: 14px;
}

.dept-display {
  padding: 8px 12px;
  background: #f8f9fa;
  border-radius: 4px;
  color: #495057;
}

.upload-area {
  border: 2px dashed #667eea;
  border-radius: 8px;
  padding: 40px;
  text-align: center;
  cursor: pointer;
  transition: all 0.3s ease;
  background-color: #f8f9fa;
  margin-bottom: 16px;
}

.upload-area:hover {
  border-color: #5568d3;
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
  color: #667eea;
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
}

.btn-secondary {
  background-color: white;
  color: #667eea;
  border: 1px solid #667eea;
  padding: 8px 16px;
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.3s ease;
  font-size: 14px;
}

.btn-secondary:hover {
  background-color: #667eea;
  color: white;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .action-bar {
    flex-direction: column;
    align-items: stretch;
  }

  .search-input-wrapper {
    min-width: 100%;
  }

  .department-tabs {
    flex-direction: column;
  }

  .dept-tab {
    width: 100%;
  }

  .file-table {
    font-size: 12px;
  }

  .file-table th,
  .file-table td {
    padding: 8px;
  }
}
</style>

