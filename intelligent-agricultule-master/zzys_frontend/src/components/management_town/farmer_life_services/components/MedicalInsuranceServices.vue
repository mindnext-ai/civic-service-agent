<template>
  <div class="medical-insurance-services">
    <!-- 服务列表 -->
    <div class="services-grid">
      <div
        v-for="service in medicalInsuranceServices"
        :key="service.id"
        class="service-item"
        @click="selectService(service)"
      >
        <div class="service-header">
          <h4>{{ service.serviceName }}</h4>
          <el-tag :type="service.onlineAvailable ? 'success' : 'info'">
            {{ service.onlineAvailable ? '在线办理' : '现场办理' }}
          </el-tag>
        </div>
        <p class="service-description">{{ service.description }}</p>
        <div class="service-info">
          <span class="processing-time">
            <el-icon><Clock /></el-icon>
            {{ service.processingTime }}
          </span>
          <span class="service-fee">
            <el-icon><Money /></el-icon>
            {{ service.serviceFee === 0 ? '免费' : '¥' + service.serviceFee }}
          </span>
        </div>
        <div class="service-actions">
          <el-button type="primary" size="small" @click.stop="applyService(service)">
            立即办理
          </el-button>
          <el-button size="small" @click.stop="viewDetails(service)">
            查看详情
          </el-button>
        </div>
      </div>
    </div>

    <!-- 服务申请对话框 -->
    <el-dialog
      v-model="showApplicationDialog"
      :title="selectedService?.serviceName + ' - 申请办理'"
      width="600px"
    >
      <el-form
        ref="applicationFormRef"
        :model="applicationForm"
        :rules="applicationRules"
        label-width="100px"
      >
        <el-form-item label="申请人姓名" prop="applicantName">
          <el-input v-model="applicationForm.applicantName" placeholder="请输入申请人姓名" />
        </el-form-item>
        <el-form-item label="联系电话" prop="applicantPhone">
          <el-input v-model="applicationForm.applicantPhone" placeholder="请输入联系电话" />
        </el-form-item>
        <el-form-item label="身份证号" prop="idCardNumber">
          <el-input v-model="applicationForm.idCardNumber" placeholder="请输入身份证号" />
        </el-form-item>
        <el-form-item label="申请说明" prop="applicationNote">
          <el-input
            v-model="applicationForm.applicationNote"
            type="textarea"
            :rows="3"
            placeholder="请输入申请说明"
          />
        </el-form-item>
        <el-form-item label="上传材料" prop="documents">
          <el-upload
            v-model:file-list="fileList"
            action="/api/files/upload"
            multiple
            :limit="5"
            :on-exceed="handleExceed"
          >
            <el-button type="primary">选择文件</el-button>
            <template #tip>
              <div class="el-upload__tip">
                支持jpg/png/pdf文件，单个文件不超过10MB
              </div>
            </template>
          </el-upload>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showApplicationDialog = false">取消</el-button>
        <el-button type="primary" @click="submitApplication">提交申请</el-button>
      </template>
    </el-dialog>

    <!-- 服务详情对话框 -->
    <el-dialog
      v-model="showDetailsDialog"
      :title="selectedService?.serviceName + ' - 服务详情'"
      width="800px"
    >
      <div v-if="selectedService" class="service-details">
        <el-descriptions :column="2" border>
          <el-descriptions-item label="服务名称">{{ selectedService.serviceName }}</el-descriptions-item>
          <el-descriptions-item label="服务类型">{{ getServiceTypeName(selectedService.serviceType) }}</el-descriptions-item>
          <el-descriptions-item label="办理时限">{{ selectedService.processingTime }}</el-descriptions-item>
          <el-descriptions-item label="服务费用">{{ selectedService.serviceFee === 0 ? '免费' : '¥' + selectedService.serviceFee }}</el-descriptions-item>
          <el-descriptions-item label="联系方式">{{ selectedService.contactPhone }}</el-descriptions-item>
          <el-descriptions-item label="联系部门">{{ selectedService.contactDepartment }}</el-descriptions-item>
        </el-descriptions>
        
        <div class="detail-section">
          <h4>服务描述</h4>
          <p>{{ selectedService.description }}</p>
        </div>
        
        <div class="detail-section">
          <h4>所需材料</h4>
          <p>{{ selectedService.requiredDocuments }}</p>
        </div>
        
        <div class="detail-section">
          <h4>办理流程</h4>
          <p>{{ selectedService.processingProcedures }}</p>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { Clock, Money } from '@element-plus/icons-vue'
import { farmerLifeApi } from '@/api/farmer-life'

export default {
  name: 'MedicalInsuranceServices',
  components: {
    Clock,
    Money
  },
  setup() {
    const medicalInsuranceServices = ref([])
    const showApplicationDialog = ref(false)
    const showDetailsDialog = ref(false)
    const selectedService = ref(null)
    const applicationFormRef = ref()
    const fileList = ref([])

    // 申请表单
    const applicationForm = reactive({
      applicantName: '',
      applicantPhone: '',
      idCardNumber: '',
      applicationNote: ''
    })

    // 表单验证规则
    const applicationRules = {
      applicantName: [
        { required: true, message: '请输入申请人姓名', trigger: 'blur' }
      ],
      applicantPhone: [
        { required: true, message: '请输入联系电话', trigger: 'blur' },
        { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
      ],
      idCardNumber: [
        { required: true, message: '请输入身份证号', trigger: 'blur' },
        { pattern: /^[1-9]\d{5}(18|19|20)\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\d{3}[0-9Xx]$/, message: '请输入正确的身份证号', trigger: 'blur' }
      ]
    }

    // 获取医保服务列表
    const getMedicalInsuranceServices = async () => {
      try {
        const response = await farmerLifeApi.getMedicalInsuranceServices()
        if (response.code === 200) {
          medicalInsuranceServices.value = response.data
        } else {
          ElMessage.error(response.message || '获取医保服务列表失败')
        }
      } catch (error) {
        console.error('获取医保服务列表失败:', error)
        ElMessage.error('获取医保服务列表失败')
      }
    }

    // 选择服务
    const selectService = (service) => {
      selectedService.value = service
    }

    // 申请服务
    const applyService = (service) => {
      selectedService.value = service
      resetApplicationForm()
      showApplicationDialog.value = true
    }

    // 查看详情
    const viewDetails = (service) => {
      selectedService.value = service
      showDetailsDialog.value = true
    }

    // 重置申请表单
    const resetApplicationForm = () => {
      Object.assign(applicationForm, {
        applicantName: '',
        applicantPhone: '',
        idCardNumber: '',
        applicationNote: ''
      })
      fileList.value = []
    }

    // 提交申请
    const submitApplication = async () => {
      try {
        await applicationFormRef.value.validate()
        
        const applicationData = {
          serviceId: selectedService.value.id,
          serviceName: selectedService.value.serviceName,
          serviceType: 'medical_insurance',
          applicantName: applicationForm.applicantName,
          applicantPhone: applicationForm.applicantPhone,
          applicationData: {
            idCardNumber: applicationForm.idCardNumber,
            applicationNote: applicationForm.applicationNote,
            documents: fileList.value.map(file => file.name)
          }
        }
        
        const response = await farmerLifeApi.submitServiceApplication(applicationData)
        if (response.code === 200) {
          ElMessage.success('申请提交成功，请等待审核')
          showApplicationDialog.value = false
          resetApplicationForm()
        } else {
          ElMessage.error(response.message || '申请提交失败')
        }
      } catch (error) {
        console.error('提交申请失败:', error)
        ElMessage.error('申请提交失败')
      }
    }

    // 文件上传超出限制
    const handleExceed = () => {
      ElMessage.warning('最多只能上传5个文件')
    }

    // 获取服务类型名称
    const getServiceTypeName = (type) => {
      const typeMap = {
        'enrollment': '参保登记',
        'payment': '缴费',
        'reimbursement': '报销',
        'query': '查询'
      }
      return typeMap[type] || type
    }

    onMounted(() => {
      getMedicalInsuranceServices()
    })

    return {
      medicalInsuranceServices,
      showApplicationDialog,
      showDetailsDialog,
      selectedService,
      applicationFormRef,
      fileList,
      applicationForm,
      applicationRules,
      getMedicalInsuranceServices,
      selectService,
      applyService,
      viewDetails,
      resetApplicationForm,
      submitApplication,
      handleExceed,
      getServiceTypeName
    }
  }
}
</script>

<style scoped>
.medical-insurance-services {
  padding: 20px;
}

.services-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 20px;
  margin-bottom: 20px;
}

.service-item {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  cursor: pointer;
  transition: all 0.3s ease;
}

.service-item:hover {
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.15);
  transform: translateY(-2px);
}

.service-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}

.service-header h4 {
  margin: 0;
  font-size: 16px;
  font-weight: 600;
  color: #333;
}

.service-description {
  margin: 0 0 15px 0;
  font-size: 14px;
  color: #666;
  line-height: 1.4;
}

.service-info {
  display: flex;
  justify-content: space-between;
  margin-bottom: 15px;
  font-size: 12px;
  color: #999;
}

.service-info span {
  display: flex;
  align-items: center;
  gap: 4px;
}

.service-actions {
  display: flex;
  gap: 10px;
}

.service-details {
  padding: 20px 0;
}

.detail-section {
  margin-top: 20px;
}

.detail-section h4 {
  margin: 0 0 10px 0;
  font-size: 16px;
  font-weight: 600;
  color: #333;
}

.detail-section p {
  margin: 0;
  font-size: 14px;
  color: #666;
  line-height: 1.6;
}
</style>
