<template>
  <div class="resident-statistics">
    <el-row :gutter="20">
      <el-col :span="8">
        <el-card>
          <div slot="header">性别分布</div>
          <div id="genderChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card>
          <div slot="header">文化程度分布</div>
          <div id="educationChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card>
          <div slot="header">婚姻状况分布</div>
          <div id="maritalChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="12">
        <el-card>
          <div slot="header">年龄分布</div>
          <div id="ageChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <div slot="header">职业分布</div>
          <div id="occupationChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
    </el-row>

    <div class="statistics-summary">
      <el-card>
        <div slot="header">统计汇总</div>
        <el-row :gutter="20">
          <el-col :span="6">
            <div class="summary-item">
              <div class="summary-value">{{ statistics.totalCount || 0 }}</div>
              <div class="summary-label">总人数</div>
            </div>
          </el-col>
          <el-col :span="6">
            <div class="summary-item">
              <div class="summary-value">{{ statistics.maleCount || 0 }}</div>
              <div class="summary-label">男性</div>
            </div>
          </el-col>
          <el-col :span="6">
            <div class="summary-item">
              <div class="summary-value">{{ statistics.femaleCount || 0 }}</div>
              <div class="summary-label">女性</div>
            </div>
          </el-col>
          <el-col :span="6">
            <div class="summary-item">
              <div class="summary-value">{{ statistics.householdCount || 0 }}</div>
              <div class="summary-label">总户数</div>
            </div>
          </el-col>
        </el-row>
      </el-card>
    </div>
  </div>
</template>

<script>
import { getResidentStatistics, getGenderStatistics, getEducationLevelStatistics, getMaritalStatusStatistics } from '@/api/resident'

export default {
  name: 'ResidentStatistics',
  data() {
    return {
      statistics: {},
      genderData: [],
      educationData: [],
      maritalData: []
    }
  },
  mounted() {
    this.loadStatistics()
  },
  methods: {
    async loadStatistics() {
      try {
        // 加载基础统计信息
        const statsResponse = await getResidentStatistics()
        if (statsResponse.success) {
          this.statistics = statsResponse.data
        }

        // 加载性别统计
        const genderResponse = await getGenderStatistics()
        if (genderResponse.success) {
          this.genderData = genderResponse.data
          this.$nextTick(() => {
            this.renderGenderChart()
          })
        }

        // 加载文化程度统计
        const educationResponse = await getEducationLevelStatistics()
        if (educationResponse.success) {
          this.educationData = educationResponse.data
          this.$nextTick(() => {
            this.renderEducationChart()
          })
        }

        // 加载婚姻状况统计
        const maritalResponse = await getMaritalStatusStatistics()
        if (maritalResponse.success) {
          this.maritalData = maritalResponse.data
          this.$nextTick(() => {
            this.renderMaritalChart()
          })
        }

        // 模拟年龄分布数据
        this.renderAgeChart()
        this.renderOccupationChart()

      } catch (error) {
        console.error('加载统计数据失败:', error)
        this.$message.error('加载统计数据失败')
      }
    },

    renderGenderChart() {
      // 使用简单的HTML/CSS图表，实际项目中可以使用ECharts等图表库
      const chartContainer = document.getElementById('genderChart')
      if (chartContainer && this.genderData.length > 0) {
        chartContainer.innerHTML = this.createPieChart(this.genderData, '性别')
      }
    },

    renderEducationChart() {
      const chartContainer = document.getElementById('educationChart')
      if (chartContainer && this.educationData.length > 0) {
        chartContainer.innerHTML = this.createBarChart(this.educationData, '文化程度')
      }
    },

    renderMaritalChart() {
      const chartContainer = document.getElementById('maritalChart')
      if (chartContainer && this.maritalData.length > 0) {
        chartContainer.innerHTML = this.createPieChart(this.maritalData, '婚姻状况')
      }
    },

    renderAgeChart() {
      // 模拟年龄分布数据
      const ageData = [
        { name: '0-18岁', value: 120 },
        { name: '19-30岁', value: 180 },
        { name: '31-50岁', value: 220 },
        { name: '51-65岁', value: 150 },
        { name: '65岁以上', value: 80 }
      ]
      
      const chartContainer = document.getElementById('ageChart')
      if (chartContainer) {
        chartContainer.innerHTML = this.createBarChart(ageData, '年龄')
      }
    },

    renderOccupationChart() {
      // 模拟职业分布数据
      const occupationData = [
        { name: '农民', value: 300 },
        { name: '工人', value: 120 },
        { name: '教师', value: 80 },
        { name: '医生', value: 60 },
        { name: '其他', value: 190 }
      ]
      
      const chartContainer = document.getElementById('occupationChart')
      if (chartContainer) {
        chartContainer.innerHTML = this.createBarChart(occupationData, '职业')
      }
    },

    createPieChart(data, title) {
      const total = data.reduce((sum, item) => sum + item.value, 0)
      let html = `<div class="chart-title">${title}</div><div class="pie-chart">`
      
      data.forEach(item => {
        const percentage = ((item.value / total) * 100).toFixed(1)
        html += `
          <div class="pie-item">
            <div class="pie-label">${item.name}</div>
            <div class="pie-value">${item.value} (${percentage}%)</div>
          </div>
        `
      })
      
      html += '</div>'
      return html
    },

    createBarChart(data, title) {
      const maxValue = Math.max(...data.map(item => item.value))
      let html = `<div class="chart-title">${title}</div><div class="bar-chart">`
      
      data.forEach(item => {
        const percentage = (item.value / maxValue) * 100
        html += `
          <div class="bar-item">
            <div class="bar-label">${item.name}</div>
            <div class="bar-container">
              <div class="bar-fill" style="width: ${percentage}%"></div>
              <div class="bar-value">${item.value}</div>
            </div>
          </div>
        `
      })
      
      html += '</div>'
      return html
    }
  }
}
</script>

<style scoped>
.resident-statistics {
  padding: 20px;
}

.statistics-summary {
  margin-top: 20px;
}

.summary-item {
  text-align: center;
  padding: 20px;
}

.summary-value {
  font-size: 32px;
  font-weight: bold;
  color: #409EFF;
  margin-bottom: 8px;
}

.summary-label {
  font-size: 14px;
  color: #606266;
}

.chart-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 15px;
  text-align: center;
}

.pie-chart {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.pie-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 8px 0;
  border-bottom: 1px solid #f0f0f0;
}

.pie-label {
  font-size: 14px;
  color: #303133;
}

.pie-value {
  font-size: 14px;
  font-weight: bold;
  color: #409EFF;
}

.bar-chart {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.bar-item {
  display: flex;
  align-items: center;
  gap: 15px;
}

.bar-label {
  width: 80px;
  font-size: 14px;
  color: #303133;
  text-align: right;
}

.bar-container {
  flex: 1;
  position: relative;
  height: 30px;
  background-color: #f5f7fa;
  border-radius: 15px;
  overflow: hidden;
}

.bar-fill {
  height: 100%;
  background: linear-gradient(90deg, #409EFF, #67C23A);
  border-radius: 15px;
  transition: width 0.3s ease;
}

.bar-value {
  position: absolute;
  right: 10px;
  top: 50%;
  transform: translateY(-50%);
  font-size: 12px;
  font-weight: bold;
  color: #303133;
}
</style>
