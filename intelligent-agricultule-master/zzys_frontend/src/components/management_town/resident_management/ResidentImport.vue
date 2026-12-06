<template>
  <div class="resident-import">
    <el-upload
      ref="upload"
      :action="uploadUrl"
      :headers="uploadHeaders"
      :before-upload="beforeUpload"
      :on-success="handleUploadSuccess"
      :on-error="handleUploadError"
      :file-list="fileList"
      :auto-upload="false"
      accept=".xlsx,.xls"
      drag
    >
      <i class="el-icon-upload"></i>
      <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
      <div class="el-upload__tip" slot="tip">只能上传xlsx/xls文件，且不超过10MB</div>
    </el-upload>

    <div class="import-actions">
      <el-button @click="handleCancel">取消</el-button>
      <el-button type="primary" @click="handleUpload" :loading="uploading">
        开始导入
      </el-button>
      <el-button type="success" @click="downloadTemplate">
        下载模板
      </el-button>
    </div>

    <div v-if="importResult" class="import-result">
      <el-alert
        :title="importResult.success ? '导入成功' : '导入失败'"
        :type="importResult.success ? 'success' : 'error'"
        :description="importResult.message"
        show-icon
        :closable="false"
      />
      
      <div v-if="importResult.details" class="import-details">
        <h4>导入详情：</h4>
        <ul>
          <li>成功导入：{{ importResult.details.successCount || 0 }} 条</li>
          <li>失败：{{ importResult.details.errorCount || 0 }} 条</li>
          <li>总计：{{ importResult.details.totalCount || 0 }} 条</li>
        </ul>
        
        <div v-if="importResult.details.errors && importResult.details.errors.length > 0">
          <h4>错误信息：</h4>
          <el-table :data="importResult.details.errors" size="small" max-height="200">
            <el-table-column prop="row" label="行号" width="80" />
            <el-table-column prop="field" label="字段" width="120" />
            <el-table-column prop="message" label="错误信息" />
          </el-table>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { batchImportResidents } from '@/api/resident'

export default {
  name: 'ResidentImport',
  data() {
    return {
      uploadUrl: '/api/files/upload',
      uploadHeaders: {
        'Authorization': `Bearer ${localStorage.getItem('token')}`
      },
      fileList: [],
      uploading: false,
      importResult: null
    }
  },
  methods: {
    beforeUpload(file) {
      const isExcel = file.type === 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' || 
                     file.type === 'application/vnd.ms-excel'
      const isLt10M = file.size / 1024 / 1024 < 10

      if (!isExcel) {
        this.$message.error('只能上传Excel文件!')
        return false
      }
      if (!isLt10M) {
        this.$message.error('文件大小不能超过10MB!')
        return false
      }
      return true
    },

    async handleUpload() {
      if (this.fileList.length === 0) {
        this.$message.warning('请先选择要上传的文件')
        return
      }

      this.uploading = true
      this.importResult = null

      try {
        // 模拟文件上传和解析
        const formData = new FormData()
        formData.append('file', this.fileList[0].raw)
        
        // 这里应该先上传文件，然后解析Excel，最后调用批量导入API
        // 为了演示，我们直接调用批量导入API
        const mockData = this.generateMockData()
        const response = await batchImportResidents(mockData)
        
        if (response.success) {
          this.importResult = {
            success: true,
            message: '居民信息导入成功',
            details: {
              successCount: mockData.length,
              errorCount: 0,
              totalCount: mockData.length,
              errors: []
            }
          }
          this.$emit('success')
        } else {
          this.importResult = {
            success: false,
            message: response.message || '导入失败'
          }
        }
      } catch (error) {
        console.error('导入失败:', error)
        this.importResult = {
          success: false,
          message: '导入失败：' + error.message
        }
      } finally {
        this.uploading = false
      }
    },

    handleUploadSuccess(response, file) {
      console.log('文件上传成功:', response)
    },

    handleUploadError(error, file) {
      console.error('文件上传失败:', error)
      this.$message.error('文件上传失败')
    },

    handleCancel() {
      this.$emit('cancel')
    },

    downloadTemplate() {
      // 创建Excel模板下载
      const templateData = [
        ['姓名', '性别', '出生日期', '身份证号', '民族', '籍贯', '出生地', '曾用名', '与户主关系', '文化程度', '婚姻状况', '职业', '身高', '血型', '宗教信仰', '兵役状况', '服务处所', '住址', '本市县其他地址', '何时何因迁入本址', '何时何因迁入本市（县）'],
        ['张三', '男', '1990-01-01', '142301199001010001', '汉族', '山西省文水县', '山西省文水县', '', '户主', '本科', '已婚', '农民', 175, 'A', '', '已服兵役', '下曲镇张庄村村委会', '下曲镇张庄村1号', '', '', ''],
        ['李四', '女', '1992-05-15', '142301199205150002', '汉族', '山西省文水县', '山西省文水县', '', '配偶', '高中', '已婚', '农民', 165, 'B', '', '未服兵役', '下曲镇张庄村村委会', '下曲镇张庄村1号', '', '', '']
      ]

      // 这里应该使用xlsx库生成Excel文件
      // 为了演示，我们创建一个CSV文件
      const csvContent = templateData.map(row => row.join(',')).join('\n')
      const blob = new Blob(['\ufeff' + csvContent], { type: 'text/csv;charset=utf-8;' })
      const link = document.createElement('a')
      link.href = URL.createObjectURL(blob)
      link.download = '居民信息导入模板.csv'
      link.click()
      
      this.$message.success('模板下载成功')
    },

    generateMockData() {
      // 生成模拟数据用于演示
      return [
        {
          name: '张小明',
          gender: '男',
          birthDate: '1995-03-10',
          idCardNumber: '142301199503100001',
          ethnicity: '汉族',
          nativePlace: '山西省文水县',
          birthPlace: '山西省文水县',
          relationshipToHead: '儿子',
          educationLevel: '本科',
          maritalStatus: '未婚',
          occupation: '工程师',
          height: 180,
          bloodType: 'A',
          address: '下曲镇张庄村1号'
        },
        {
          name: '李小红',
          gender: '女',
          birthDate: '1998-08-20',
          idCardNumber: '142301199808200002',
          ethnicity: '汉族',
          nativePlace: '山西省文水县',
          birthPlace: '山西省文水县',
          relationshipToHead: '女儿',
          educationLevel: '大专',
          maritalStatus: '未婚',
          occupation: '护士',
          height: 165,
          bloodType: 'O',
          address: '下曲镇李庄村2号'
        }
      ]
    }
  }
}
</script>

<style scoped>
.resident-import {
  padding: 20px;
}

.import-actions {
  margin-top: 20px;
  text-align: center;
}

.import-actions .el-button {
  margin: 0 10px;
}

.import-result {
  margin-top: 20px;
}

.import-details {
  margin-top: 15px;
  padding: 15px;
  background-color: #f5f7fa;
  border-radius: 4px;
}

.import-details h4 {
  margin: 0 0 10px 0;
  color: #303133;
}

.import-details ul {
  margin: 0;
  padding-left: 20px;
}

.import-details li {
  margin-bottom: 5px;
  color: #606266;
}
</style>
