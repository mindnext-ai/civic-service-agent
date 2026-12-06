<template>
  <div class="news-management">
    <!-- 页面标题 -->
    <div class="page-header">
      <h1>新闻管理</h1>
    </div>

    <!-- 搜索和筛选区域 -->
    <div class="search-section">
      <div class="search-row">
        <div class="search-item">
          <div class="search-input-wrapper">
            <span class="search-icon">🔍</span>
            <input
              v-model="searchForm.keyword"
              type="text"
              placeholder="搜索新闻标题"
              class="search-input"
              @input="handleSearch"
            />
            <button 
              v-if="searchForm.keyword" 
              @click="searchForm.keyword = ''; handleSearch()" 
              class="clear-btn"
            >
              ×
            </button>
          </div>
        </div>
        
        <div class="search-item">
          <select 
            v-model="searchForm.category" 
            class="search-select"
            @change="handleSearch"
          >
            <option value="">选择分类</option>
            <option value="国务院">国务院</option>
            <option value="省政府">省政府</option>
            <option value="市政府">市政府</option>
            <option value="文水要闻">文水要闻</option>
            <option value="公示公告">公示公告</option>
          </select>
        </div>
        
        <div class="search-item">
          <button @click="resetSearch" class="reset-btn">重置</button>
        </div>
        
        <div class="search-item search-actions">
          <button @click="handleAddNews" class="add-btn">+ 添加新闻</button>
          <button @click="showCarouselManagement = true" class="carousel-btn">🖼️ 轮播图管理</button>
        </div>
      </div>
    </div>

    <!-- 新闻列表 -->
    <div class="news-table">
      <el-table
        v-loading="loading"
        :data="newsList"
        stripe
        style="width: 100%"
      >
        <el-table-column prop="title" label="标题" min-width="200" show-overflow-tooltip />
        <el-table-column prop="category" label="分类" width="120">
          <template #default="{ row }">
            <el-tag :type="getCategoryTagType(row.category)">
              {{ row.category }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="date" label="日期" width="120" />
        <el-table-column prop="viewCount" label="阅读量" width="100" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'warning'">
              {{ row.status === 1 ? '已发布' : '草稿' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="isTop" label="置顶" width="80">
          <template #default="{ row }">
            <el-tag v-if="row.isTop === 1" type="danger">置顶</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="160" />
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button size="small" @click="viewNews(row)">查看</el-button>
            <el-button size="small" type="primary" @click="editNews(row)">编辑</el-button>
            <el-button
              v-if="row.status === 0"
              size="small"
              type="success"
              @click="publishNews(row.id)"
            >
              发布
            </el-button>
            <el-button
              size="small"
              type="danger"
              @click="deleteNews(row.id)"
            >
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination">
        <el-pagination
          v-model:current-page="pagination.page"
          v-model:page-size="pagination.size"
          :page-sizes="[10, 20, 50, 100]"
          :total="pagination.total"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </div>

    <!-- 添加/编辑新闻对话框 -->
    <div v-if="showAddDialog" class="modal-overlay" @click="showAddDialog = false">
      <div class="modal-content" @click.stop>
        <div class="modal-header">
          <h3>{{ editingNews ? '编辑新闻' : '添加新闻' }}</h3>
          <button @click="showAddDialog = false" class="close-btn">&times;</button>
        </div>
        <div class="modal-body">
          <el-form
            ref="newsFormRef"
            :model="newsForm"
            :rules="newsFormRules"
            label-width="100px"
          >
            <el-form-item label="标题" prop="title">
              <el-input 
                v-model="newsForm.title" 
                placeholder="请输入新闻标题" 
                maxlength="200"
                show-word-limit
              />
              <div class="field-tip">新闻标题，最多200个字符</div>
            </el-form-item>
            
            <el-form-item label="分类" prop="category">
              <select v-model="newsForm.category" class="custom-select">
                <option value="">请选择分类</option>
                <option value="国务院">国务院</option>
                <option value="省政府">省政府</option>
                <option value="市政府">市政府</option>
                <option value="文水要闻">文水要闻</option>
                <option value="公示公告">公示公告</option>
              </select>
              <div class="field-tip">选择新闻所属的分类</div>
            </el-form-item>
            
            <el-form-item label="日期" prop="date">
              <input 
                v-model="newsForm.date" 
                type="date" 
                class="custom-input"
              />
              <div class="field-tip">新闻发布日期</div>
            </el-form-item>
            <el-form-item label="摘要">
              <el-input
                v-model="newsForm.summary"
                type="textarea"
                :rows="3"
                placeholder="请输入新闻摘要"
                maxlength="500"
                show-word-limit
              />
              <div class="field-tip">新闻摘要，用于列表展示，最多500个字符</div>
            </el-form-item>
            
            <el-form-item label="内容" prop="content">
              <el-input
                v-model="newsForm.content"
                type="textarea"
                :rows="8"
                placeholder="请输入新闻内容"
                maxlength="5000"
                show-word-limit
              />
              <div class="field-tip">新闻详细内容，最多5000个字符</div>
            </el-form-item>
            
            <el-form-item label="封面图片">
              <el-input 
                v-model="newsForm.coverImage" 
                placeholder="请输入封面图片URL" 
                maxlength="500"
              />
              <div class="field-tip">封面图片的完整URL地址，可选</div>
            </el-form-item>
            <el-form-item label="排序权重">
              <input 
                v-model.number="newsForm.sortWeight" 
                type="number" 
                min="0" 
                max="999" 
                class="custom-input"
                placeholder="0"
              />
              <div class="field-tip">数字越大排序越靠前，范围0-999</div>
            </el-form-item>
            
            <el-form-item label="置顶">
              <div class="switch-container">
                <label class="custom-switch">
                  <input 
                    v-model="newsForm.isTop" 
                    type="checkbox" 
                    :true-value="1" 
                    :false-value="0"
                  />
                  <span class="switch-slider"></span>
                </label>
                <span class="switch-label">{{ newsForm.isTop ? '是' : '否' }}</span>
              </div>
              <div class="field-tip">置顶新闻将显示在列表顶部</div>
            </el-form-item>
            
            <el-form-item label="状态">
              <div class="switch-container">
                <label class="custom-switch">
                  <input 
                    v-model="newsForm.status" 
                    type="checkbox" 
                    :true-value="1" 
                    :false-value="0"
                  />
                  <span class="switch-slider"></span>
                </label>
                <span class="switch-label">{{ newsForm.status ? '启用' : '禁用' }}</span>
              </div>
              <div class="field-tip">禁用状态下新闻不会在前端显示</div>
            </el-form-item>
          </el-form>
        </div>
        
        <div class="modal-footer">
          <el-button @click="showAddDialog = false">取消</el-button>
          <el-button type="primary" @click="saveNews">保存</el-button>
        </div>
      </div>
    </div>


    <!-- 查看新闻对话框 -->
    <div v-if="showViewDialog" class="modal-overlay" @click="showViewDialog = false">
      <div class="modal-content" @click.stop>
        <div class="modal-header">
          <h3>新闻详情</h3>
          <button @click="showViewDialog = false" class="close-btn">&times;</button>
        </div>
        <div class="modal-body">
          <div v-if="viewingNews" class="news-detail">
            <h2>{{ viewingNews.title }}</h2>
            <div class="news-meta">
              <el-tag :type="getCategoryTagType(viewingNews.category)">
                {{ viewingNews.category }}
              </el-tag>
              <span class="news-date">{{ viewingNews.date }}</span>
              <span class="news-views">阅读量: {{ viewingNews.viewCount }}</span>
            </div>
            <div v-if="viewingNews.summary" class="news-summary">
              <h4>摘要</h4>
              <p>{{ viewingNews.summary }}</p>
            </div>
            <div class="news-content">
              <h4>内容</h4>
              <p style="white-space: pre-wrap;">{{ viewingNews.content }}</p>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 轮播图管理对话框 -->
    <div v-if="showCarouselManagement" class="modal-overlay" @click="showCarouselManagement = false">
      <div class="modal-content carousel-modal" @click.stop>
        <div class="modal-header">
          <h3>轮播图管理</h3>
          <button @click="showCarouselManagement = false" class="close-btn">&times;</button>
        </div>
        <div class="modal-body">
          <div class="carousel-management">
            <!-- 添加轮播图 -->
            <div class="add-carousel-section">
              <h4>添加轮播图</h4>
              <div class="carousel-form">
                <div class="form-group">
                  <label>图片标题</label>
                  <input v-model="newCarouselImage.title" type="text" placeholder="请输入图片标题" class="form-input" />
                </div>
                <div class="form-group">
                  <label>图片URL</label>
                  <input v-model="newCarouselImage.src" type="text" placeholder="请输入图片URL" class="form-input" @blur="previewImage" />
                  <div v-if="imagePreview" class="image-preview">
                    <img :src="imagePreview" alt="预览图片" class="preview-thumb" />
                    <span class="preview-text">图片预览</span>
                  </div>
                </div>
                <div class="form-group">
                  <label>图片描述</label>
                  <input v-model="newCarouselImage.alt" type="text" placeholder="请输入图片描述" class="form-input" />
                </div>
                <button @click="addCarouselImage" class="add-carousel-btn">添加轮播图</button>
              </div>
            </div>

            <!-- 轮播图列表 -->
            <div class="carousel-list-section">
              <h4>当前轮播图</h4>
              <div class="carousel-list">
                <div v-for="(image, index) in carouselImages" :key="index" class="carousel-item">
                  <div class="carousel-preview">
                    <img :src="image.src" :alt="image.alt" class="preview-image" />
                    <div class="carousel-info">
                      <h5>{{ image.title }}</h5>
                      <p>{{ image.alt }}</p>
                    </div>
                  </div>
                  <div class="carousel-actions">
                    <button @click="editCarouselImage(index)" class="edit-btn">编辑</button>
                    <button @click="deleteCarouselImage(index)" class="delete-btn">删除</button>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { newsAPI } from '@/api/town-management/news'

// 响应式数据
const loading = ref(false)
const newsList = ref([])
const showAddDialog = ref(false)
const showViewDialog = ref(false)
const showCarouselManagement = ref(false)
const editingNews = ref(null)
const viewingNews = ref(null)
const newsFormRef = ref()

// 轮播图管理
const carouselImages = ref([])

const newCarouselImage = reactive({
  title: '',
  src: '',
  alt: ''
})

// 图片预览
const imagePreview = ref('')

// 搜索表单
const searchForm = reactive({
  keyword: '',
  category: '',
  status: ''
})

// 分页信息
const pagination = reactive({
  page: 1,
  size: 10,
  total: 0
})

// 新闻表单
const newsForm = reactive({
  id: null,
  title: '',
  category: '',
  date: new Date().toISOString().split('T')[0], // 默认今天
  summary: '',
  content: '',
  coverImage: '',
  sortWeight: 0,
  isTop: 0,
  status: 1
})

// 表单验证规则
const newsFormRules = {
  title: [
    { required: true, message: '请输入新闻标题', trigger: 'blur' }
  ],
  category: [
    { required: true, message: '请选择新闻分类', trigger: 'change' }
  ],
  date: [
    { required: true, message: '请选择新闻日期', trigger: 'change' }
  ],
  content: [
    { required: true, message: '请输入新闻内容', trigger: 'blur' }
  ]
}

// 获取分类标签类型
const getCategoryTagType = (category) => {
  const typeMap = {
    '国务院': 'danger',
    '省政府': 'warning',
    '市政府': 'info',
    '文水要闻': 'success',
    '公示公告': 'primary'
  }
  return typeMap[category] || 'info'
}

// 加载新闻列表
const loadNewsList = async () => {
  try {
    loading.value = true
    const params = {
      page: pagination.page,
      size: pagination.size,
      keyword: searchForm.keyword,
      category: searchForm.category,
      status: searchForm.status
    }
    
    console.log('加载新闻列表，参数:', params)
    const response = await newsAPI.getNewsList(params)
    console.log('新闻列表响应:', response)
    
    if (response.data) {
      newsList.value = response.data.records || response.data.list || []
      pagination.total = response.data.total || 0
      console.log('加载的新闻列表:', newsList.value)
    } else {
      newsList.value = []
      pagination.total = 0
    }
  } catch (error) {
    console.error('加载新闻列表失败:', error)
    ElMessage.error('加载新闻列表失败，请检查网络连接')
    newsList.value = []
    pagination.total = 0
  } finally {
    loading.value = false
  }
}

// 搜索处理
const handleSearch = () => {
  pagination.page = 1
  loadNewsList()
}

// 重置搜索
const resetSearch = () => {
  searchForm.keyword = ''
  searchForm.category = ''
  searchForm.status = ''
  pagination.page = 1
  loadNewsList()
}

// 分页处理
const handleSizeChange = (size) => {
  pagination.size = size
  pagination.page = 1
  loadNewsList()
}

const handleCurrentChange = (page) => {
  pagination.page = page
  loadNewsList()
}

// 查看新闻
const viewNews = (news) => {
  viewingNews.value = news
  showViewDialog.value = true
}

// 编辑新闻
const editNews = (news) => {
  console.log('编辑新闻:', news)
  editingNews.value = news
  
  // 填充表单数据
  Object.assign(newsForm, {
    id: news.id,
    title: news.title || '',
    category: news.category || '',
    date: news.date || '',
    summary: news.summary || '',
    content: news.content || '',
    coverImage: news.coverImage || '',
    sortWeight: news.sortWeight || 0,
    isTop: news.isTop || 0,
    status: news.status || 1
  })
  
  console.log('填充的表单数据:', newsForm)
  showAddDialog.value = true
}

// 发布新闻
const publishNews = async (id) => {
  try {
    await newsAPI.publishNews(id)
    ElMessage.success('发布成功')
    loadNewsList()
  } catch (error) {
    console.error('发布失败:', error)
    ElMessage.error('发布失败')
  }
}

// 删除新闻
const deleteNews = async (id) => {
  try {
    await ElMessageBox.confirm('确定要删除这条新闻吗？', '确认删除', {
      type: 'warning'
    })
    
    await newsAPI.deleteNews(id)
    ElMessage.success('删除成功')
    loadNewsList()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
      ElMessage.error('删除失败')
    }
  }
}

// 保存新闻
const saveNews = async () => {
  try {
    // 表单验证
    if (newsFormRef.value && newsFormRef.value.validate) {
      await newsFormRef.value.validate()
    }
    
    // 准备提交数据 - 确保字段名与后端实体类匹配
    const submitData = {
      title: newsForm.title?.trim() || '',
      category: newsForm.category?.trim() || '',
      date: newsForm.date || new Date().toISOString().split('T')[0],
      summary: newsForm.summary?.trim() || '',
      content: newsForm.content?.trim() || '',
      coverImage: newsForm.coverImage?.trim() || '',
      viewCount: 0, // 新增新闻默认为0
      sortWeight: newsForm.sortWeight || 0,
      isTop: newsForm.isTop || 0,
      status: newsForm.status || 1
    }
    
    // 验证必填字段
    if (!submitData.title) {
      ElMessage.error('新闻标题不能为空')
      return
    }
    if (!submitData.category) {
      ElMessage.error('新闻分类不能为空')
      return
    }
    
    console.log('提交数据:', submitData)
    
    if (editingNews.value) {
      // 更新新闻
      console.log('更新新闻，ID:', editingNews.value.id)
      const response = await newsAPI.updateNews(editingNews.value.id, submitData)
      console.log('更新响应:', response)
      ElMessage.success('更新成功')
    } else {
      // 创建新闻
      console.log('创建新闻')
      const response = await newsAPI.createNews(submitData)
      console.log('创建响应:', response)
      ElMessage.success('创建成功')
    }
    
    // 关闭对话框并刷新列表
    showAddDialog.value = false
    await loadNewsList()
  } catch (error) {
    console.error('保存失败:', error)
    console.error('错误详情:', {
      message: error.message,
      response: error.response,
      status: error.response?.status,
      data: error.response?.data,
      config: error.config
    })
    
    if (error.response) {
      const errorData = error.response.data
      if (errorData && typeof errorData === 'object') {
        // 如果是验证错误，显示具体字段错误
        if (errorData.message) {
          ElMessage.error(`保存失败: ${errorData.message}`)
        } else if (errorData.error) {
          ElMessage.error(`保存失败: ${errorData.error}`)
        } else {
          ElMessage.error(`保存失败: ${JSON.stringify(errorData)}`)
        }
      } else {
        ElMessage.error(`保存失败: ${error.response.status} ${error.response.statusText}`)
      }
    } else if (error.message) {
      ElMessage.error(`保存失败: ${error.message}`)
    } else {
      ElMessage.error('保存失败，请检查网络连接')
    }
  }
}

// 重置表单
const resetForm = () => {
  editingNews.value = null
  
  // 重置表单数据
  Object.assign(newsForm, {
    id: null,
    title: '',
    category: '',
    date: new Date().toISOString().split('T')[0], // 重置为今天
    summary: '',
    content: '',
    coverImage: '',
    sortWeight: 0,
    isTop: 0,
    status: 1
  })
  
  // 重置表单验证状态
  if (newsFormRef.value && newsFormRef.value.clearValidate) {
    newsFormRef.value.clearValidate()
  }
}

// 处理新增新闻
const handleAddNews = () => {
  resetForm() // 重置表单
  showAddDialog.value = true
}

// 轮播图管理方法
const addCarouselImage = async () => {
  if (!newCarouselImage.title || !newCarouselImage.src) {
    ElMessage.error('请填写图片标题和URL')
    return
  }
  
  if (!isValidImageUrl(newCarouselImage.src)) {
    ElMessage.error('请输入有效的图片URL')
    return
  }
  
  try {
    const response = await newsAPI.addCarouselImage(newCarouselImage)
    if (response.data) {
      carouselImages.value.push(response.data)
      ElMessage.success('轮播图添加成功')
      
      // 重置表单和预览
      Object.assign(newCarouselImage, {
        title: '',
        src: '',
        alt: ''
      })
      imagePreview.value = ''
    }
  } catch (error) {
    console.error('添加轮播图失败:', error)
    ElMessage.error('添加轮播图失败')
  }
}

const editCarouselImage = async (index) => {
  const image = carouselImages.value[index]
  
  // 先调用后端删除API
  try {
    if (image.id) {
      await newsAPI.deleteCarouselImage(image.id)
    }
    
    // 从本地数组中移除
    carouselImages.value.splice(index, 1)
    
    // 将数据填入表单
    Object.assign(newCarouselImage, {
      title: image.title,
      src: image.src,
      alt: image.alt
    })
    
    // 设置预览
    imagePreview.value = image.src
    
    ElMessage.success('轮播图已删除，请修改信息后重新添加')
  } catch (error) {
    console.error('删除轮播图失败:', error)
    ElMessage.error('删除轮播图失败，无法编辑')
  }
}

const deleteCarouselImage = async (index) => {
  try {
    const image = carouselImages.value[index]
    if (image.id) {
      await newsAPI.deleteCarouselImage(image.id)
    }
    
    carouselImages.value.splice(index, 1)
    ElMessage.success('轮播图删除成功')
  } catch (error) {
    console.error('删除轮播图失败:', error)
    ElMessage.error('删除轮播图失败')
  }
}

// 图片预览方法
const previewImage = () => {
  if (newCarouselImage.src && isValidImageUrl(newCarouselImage.src)) {
    imagePreview.value = newCarouselImage.src
  } else {
    imagePreview.value = ''
  }
}

// 验证图片URL
const isValidImageUrl = (url) => {
  const imageExtensions = /\.(jpg|jpeg|png|gif|bmp|webp)$/i
  return imageExtensions.test(url) || url.includes('data:image')
}

// 加载轮播图数据
const loadCarouselImages = async () => {
  try {
    const response = await newsAPI.getCarouselImages()
    if (response.data) {
      carouselImages.value = response.data
    }
  } catch (error) {
    console.error('加载轮播图失败:', error)
    // API失败时保持空数组
    carouselImages.value = []
  }
}

// 组件挂载时加载数据
onMounted(() => {
  loadNewsList()
  loadCarouselImages()
})
</script>

<style scoped>
.news-management {
  padding: 20px;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.page-header h1 {
  margin: 0;
  color: #303133;
}

.search-section {
  background: #f5f7fa;
  padding: 20px;
  border-radius: 4px;
  margin-bottom: 20px;
}

.search-row {
  display: flex;
  align-items: center;
  gap: 16px;
  flex-wrap: wrap;
}

.search-item {
  display: flex;
  align-items: center;
}

.search-input-wrapper {
  position: relative;
  display: flex;
  align-items: center;
  background: white;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  padding: 0 8px;
  min-width: 200px;
}

.search-icon {
  color: #909399;
  margin-right: 8px;
  font-size: 14px;
}

.search-input {
  flex: 1;
  border: none;
  outline: none;
  padding: 8px 0;
  font-size: 14px;
  color: #606266;
  background: transparent;
}

.search-input::placeholder {
  color: #c0c4cc;
}

.clear-btn {
  background: none;
  border: none;
  color: #909399;
  cursor: pointer;
  font-size: 16px;
  padding: 0;
  margin-left: 8px;
  width: 16px;
  height: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.clear-btn:hover {
  color: #606266;
}

.search-select {
  padding: 8px 12px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  background: white;
  color: #606266;
  font-size: 14px;
  min-width: 120px;
  cursor: pointer;
}

.search-select:focus {
  outline: none;
  border-color: #409eff;
  box-shadow: 0 0 0 2px rgba(64, 158, 255, 0.2);
}

.reset-btn {
  padding: 8px 16px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  background: white;
  color: #606266;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s;
}

.reset-btn:hover {
  color: #409eff;
  border-color: #409eff;
}

.add-btn {
  padding: 8px 16px;
  border: none;
  border-radius: 4px;
  background: #409eff;
  color: white;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s;
}

.add-btn:hover {
  background: #337ecc;
}

.search-actions {
  margin-left: auto;
}

.news-table {
  background: white;
  border-radius: 4px;
  overflow: hidden;
}

.pagination {
  padding: 20px;
  text-align: right;
}

.news-detail {
  padding: 20px 0;
}

.news-detail h2 {
  margin: 0 0 15px 0;
  color: #303133;
}

.news-meta {
  display: flex;
  align-items: center;
  gap: 15px;
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid #ebeef5;
}

.news-date,
.news-views {
  color: #909399;
  font-size: 14px;
}

.news-summary,
.news-content {
  margin-bottom: 20px;
}

.news-summary h4,
.news-content h4 {
  margin: 0 0 10px 0;
  color: #606266;
}

.news-summary p,
.news-content p {
  margin: 0;
  line-height: 1.6;
  color: #303133;
}

/* 原生模态框样式 */
.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 9999;
}

/* 轮播图管理弹窗使用更高的z-index */
.carousel-modal {
  z-index: 10000;
}

/* 确保Element Plus的MessageBox在轮播图管理弹窗之上 */
:deep(.el-message-box__wrapper) {
  z-index: 10001 !important;
}

.modal-content {
  background: white;
  border-radius: 8px;
  width: 80%;
  max-width: 800px;
  max-height: 90%;
  overflow-y: auto;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.3);
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
  border-bottom: 1px solid #ebeef5;
}

.modal-header h3 {
  margin: 0;
  color: #303133;
}

.close-btn {
  background: none;
  border: none;
  font-size: 24px;
  cursor: pointer;
  color: #909399;
}

.close-btn:hover {
  color: #303133;
}

.modal-body {
  padding: 20px;
}

.modal-footer {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  padding: 20px;
  border-top: 1px solid #ebeef5;
}

/* 自定义表单样式 */
.custom-input, .custom-select {
  width: 100%;
  padding: 8px 12px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  font-size: 14px;
  color: #606266;
  background-color: #fff;
  transition: border-color 0.2s cubic-bezier(0.645, 0.045, 0.355, 1);
}

.custom-input:focus, .custom-select:focus {
  outline: none;
  border-color: #409eff;
  box-shadow: 0 0 0 2px rgba(64, 158, 255, 0.2);
}

.custom-select {
  cursor: pointer;
}

/* 字段提示样式 */
.field-tip {
  font-size: 12px;
  color: #909399;
  margin-top: 4px;
  line-height: 1.4;
}

/* 开关样式 */
.switch-container {
  display: flex;
  align-items: center;
  gap: 8px;
}

.custom-switch {
  position: relative;
  display: inline-block;
  width: 40px;
  height: 20px;
}

.custom-switch input {
  opacity: 0;
  width: 0;
  height: 0;
}

.switch-slider {
  position: absolute;
  cursor: pointer;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: #dcdfe6;
  transition: 0.3s;
  border-radius: 20px;
}

.switch-slider:before {
  position: absolute;
  content: "";
  height: 16px;
  width: 16px;
  left: 2px;
  bottom: 2px;
  background-color: white;
  transition: 0.3s;
  border-radius: 50%;
}

.custom-switch input:checked + .switch-slider {
  background-color: #409eff;
}

.custom-switch input:checked + .switch-slider:before {
  transform: translateX(20px);
}

.switch-label {
  font-size: 14px;
  color: #606266;
  font-weight: 500;
}

/* 轮播图管理样式 */
.carousel-btn {
  padding: 8px 16px;
  border: none;
  border-radius: 4px;
  background: #67c23a;
  color: white;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s;
  margin-left: 10px;
}

.carousel-btn:hover {
  background: #529b2e;
}

.carousel-modal {
  max-width: 1000px;
  width: 90%;
}

.carousel-management {
  display: flex;
  gap: 30px;
}

.add-carousel-section {
  flex: 1;
  padding: 20px;
  background: #f8f9fa;
  border-radius: 8px;
}

.add-carousel-section h4 {
  margin: 0 0 20px 0;
  color: #303133;
  font-size: 16px;
}

.carousel-form {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 5px;
}

.form-group label {
  font-size: 14px;
  color: #606266;
  font-weight: 500;
}

.form-input {
  padding: 8px 12px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  font-size: 14px;
  color: #606266;
  background-color: #fff;
  transition: border-color 0.2s;
}

.form-input:focus {
  outline: none;
  border-color: #409eff;
  box-shadow: 0 0 0 2px rgba(64, 158, 255, 0.2);
}

.add-carousel-btn {
  padding: 10px 20px;
  border: none;
  border-radius: 4px;
  background: #409eff;
  color: white;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s;
  margin-top: 10px;
}

.add-carousel-btn:hover {
  background: #337ecc;
}

.carousel-list-section {
  flex: 1;
  padding: 20px;
  background: #f8f9fa;
  border-radius: 8px;
}

.carousel-list-section h4 {
  margin: 0 0 20px 0;
  color: #303133;
  font-size: 16px;
}

.carousel-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
  max-height: 400px;
  overflow-y: auto;
}

.carousel-item {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 15px;
  background: white;
  border-radius: 8px;
  border: 1px solid #ebeef5;
}

.carousel-preview {
  display: flex;
  align-items: center;
  gap: 15px;
  flex: 1;
}

.preview-image {
  width: 80px;
  height: 60px;
  object-fit: cover;
  border-radius: 4px;
  border: 1px solid #ebeef5;
}

.carousel-info h5 {
  margin: 0 0 5px 0;
  color: #303133;
  font-size: 14px;
}

.carousel-info p {
  margin: 0;
  color: #909399;
  font-size: 12px;
}

.carousel-actions {
  display: flex;
  gap: 8px;
}

.edit-btn {
  padding: 6px 12px;
  border: 1px solid #409eff;
  border-radius: 4px;
  background: white;
  color: #409eff;
  font-size: 12px;
  cursor: pointer;
  transition: all 0.2s;
}

.edit-btn:hover {
  background: #409eff;
  color: white;
}

.delete-btn {
  padding: 6px 12px;
  border: 1px solid #f56c6c;
  border-radius: 4px;
  background: white;
  color: #f56c6c;
  font-size: 12px;
  cursor: pointer;
  transition: all 0.2s;
}

.delete-btn:hover {
  background: #f56c6c;
  color: white;
}

/* 图片预览样式 */
.image-preview {
  margin-top: 8px;
  padding: 8px;
  background: #f8f9fa;
  border-radius: 4px;
  border: 1px solid #e9ecef;
  text-align: center;
}

.preview-thumb {
  width: 80px;
  height: 60px;
  object-fit: cover;
  border-radius: 4px;
  border: 1px solid #dee2e6;
}

.preview-text {
  display: block;
  font-size: 12px;
  color: #6c757d;
  margin-top: 4px;
}
</style>
