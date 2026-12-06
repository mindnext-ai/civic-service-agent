<template>
  <div class="resident-form">
    <el-form
      ref="residentForm"
      :model="formData"
      :rules="rules"
      label-width="120px"
      :disabled="!isEdit && !isAdd"
    >
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="姓名" prop="name">
            <el-input v-model="formData.name" placeholder="请输入姓名" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="性别" prop="gender">
            <el-select v-model="formData.gender" placeholder="请选择性别" style="width: 100%">
              <el-option label="男" value="男" />
              <el-option label="女" value="女" />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="出生日期" prop="birthDate">
            <el-date-picker
              v-model="formData.birthDate"
              type="date"
              placeholder="请选择出生日期"
              format="yyyy-MM-dd"
              value-format="yyyy-MM-dd"
              style="width: 100%"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="身份证号" prop="idCardNumber">
            <el-input v-model="formData.idCardNumber" placeholder="请输入身份证号" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="民族" prop="ethnicity">
            <el-input v-model="formData.ethnicity" placeholder="请输入民族" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="籍贯" prop="nativePlace">
            <el-input v-model="formData.nativePlace" placeholder="请输入籍贯" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="出生地" prop="birthPlace">
            <el-input v-model="formData.birthPlace" placeholder="请输入出生地" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="曾用名" prop="formerName">
            <el-input v-model="formData.formerName" placeholder="请输入曾用名" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="与户主关系" prop="relationshipToHead">
            <el-select v-model="formData.relationshipToHead" placeholder="请选择与户主关系" style="width: 100%">
              <el-option label="户主" value="户主" />
              <el-option label="配偶" value="配偶" />
              <el-option label="儿子" value="儿子" />
              <el-option label="女儿" value="女儿" />
              <el-option label="父亲" value="父亲" />
              <el-option label="母亲" value="母亲" />
              <el-option label="兄弟" value="兄弟" />
              <el-option label="姐妹" value="姐妹" />
              <el-option label="其他" value="其他" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="文化程度" prop="educationLevel">
            <el-select v-model="formData.educationLevel" placeholder="请选择文化程度" style="width: 100%">
              <el-option label="小学" value="小学" />
              <el-option label="初中" value="初中" />
              <el-option label="高中" value="高中" />
              <el-option label="大专" value="大专" />
              <el-option label="本科" value="本科" />
              <el-option label="研究生" value="研究生" />
              <el-option label="博士" value="博士" />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="婚姻状况" prop="maritalStatus">
            <el-select v-model="formData.maritalStatus" placeholder="请选择婚姻状况" style="width: 100%">
              <el-option label="未婚" value="未婚" />
              <el-option label="已婚" value="已婚" />
              <el-option label="离婚" value="离婚" />
              <el-option label="丧偶" value="丧偶" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="职业" prop="occupation">
            <el-input v-model="formData.occupation" placeholder="请输入职业" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="身高" prop="height">
            <el-input-number
              v-model="formData.height"
              :min="0"
              :max="300"
              placeholder="请输入身高（厘米）"
              style="width: 100%"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="血型" prop="bloodType">
            <el-select v-model="formData.bloodType" placeholder="请选择血型" style="width: 100%">
              <el-option label="A型" value="A" />
              <el-option label="B型" value="B" />
              <el-option label="AB型" value="AB" />
              <el-option label="O型" value="O" />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="宗教信仰" prop="religion">
            <el-input v-model="formData.religion" placeholder="请输入宗教信仰" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="兵役状况" prop="militaryServiceStatus">
            <el-input v-model="formData.militaryServiceStatus" placeholder="请输入兵役状况" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-form-item label="服务处所" prop="workplace">
        <el-input v-model="formData.workplace" placeholder="请输入服务处所" />
      </el-form-item>

      <el-form-item label="住址" prop="address">
        <el-input v-model="formData.address" placeholder="请输入住址" />
      </el-form-item>

      <el-form-item label="本市县其他地址" prop="otherAddress">
        <el-input v-model="formData.otherAddress" placeholder="请输入本市县其他地址" />
      </el-form-item>

      <el-form-item label="何时何因迁入本址" prop="migrationToAddress">
        <el-input v-model="formData.migrationToAddress" placeholder="请输入何时何因迁入本址" />
      </el-form-item>

      <el-form-item label="何时何因迁入本市（县）" prop="migrationToCity">
        <el-input v-model="formData.migrationToCity" placeholder="请输入何时何因迁入本市（县）" />
      </el-form-item>
    </el-form>

    <div class="form-actions" v-if="isEdit || isAdd">
      <el-button @click="handleCancel">取消</el-button>
      <el-button type="primary" @click="handleSubmit" :loading="submitting">
        {{ isAdd ? '添加' : '更新' }}
      </el-button>
    </div>
  </div>
</template>

<script>
import { createResident, updateResident } from '@/api/resident'

export default {
  name: 'ResidentForm',
  props: {
    formData: {
      type: Object,
      default: () => ({})
    },
    isEdit: {
      type: Boolean,
      default: false
    }
  },
  data() {
    return {
      submitting: false,
      rules: {
        name: [
          { required: true, message: '请输入姓名', trigger: 'blur' }
        ],
        gender: [
          { required: true, message: '请选择性别', trigger: 'change' }
        ],
        birthDate: [
          { required: true, message: '请选择出生日期', trigger: 'change' }
        ],
        ethnicity: [
          { required: true, message: '请输入民族', trigger: 'blur' }
        ],
        nativePlace: [
          { required: true, message: '请输入籍贯', trigger: 'blur' }
        ],
        relationshipToHead: [
          { required: true, message: '请选择与户主关系', trigger: 'change' }
        ],
        idCardNumber: [
          { pattern: /^[1-9]\d{5}(18|19|20)\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\d{3}[0-9Xx]$/, message: '请输入正确的身份证号', trigger: 'blur' }
        ]
      }
    }
  },
  computed: {
    isAdd() {
      return !this.isEdit && !this.formData.id
    }
  },
  methods: {
    async handleSubmit() {
      try {
        await this.$refs.residentForm.validate()
        
        this.submitting = true
        
        let response
        if (this.isAdd) {
          response = await createResident(this.formData)
        } else {
          response = await updateResident(this.formData.id, this.formData)
        }
        
        if (response.success) {
          this.$message.success(this.isAdd ? '添加成功' : '更新成功')
          this.$emit('submit', response.data)
        } else {
          this.$message.error(response.message || '操作失败')
        }
      } catch (error) {
        console.error('提交失败:', error)
        this.$message.error('操作失败')
      } finally {
        this.submitting = false
      }
    },
    
    handleCancel() {
      this.$emit('cancel')
    }
  }
}
</script>

<style scoped>
.resident-form {
  padding: 20px;
}

.form-actions {
  text-align: right;
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid #EBEEF5;
}

.form-actions .el-button {
  margin-left: 10px;
}
</style>
