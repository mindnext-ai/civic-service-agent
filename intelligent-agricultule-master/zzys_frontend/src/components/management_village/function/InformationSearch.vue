<template>
  <div class="information-search">
    <div class="page-header">
      <h1 class="page-title">
        <i class="i-lucide-search text-primary text-2xl mr-2"></i>
        信息检索
      </h1>
      <p class="page-subtitle">以户籍管理表为主表，通过身份证号关联查询其他模块数据，支持任意字段组合和条件筛选</p>
    </div>

    <!-- 搜索区域 -->
    <div class="search-section">
      <div class="search-container">
        <!-- 搜索模式切换 -->
        <div class="search-mode-tabs">
          <button 
            class="tab-button" 
            :class="{ active: !showAdvanced }"
            @click="showAdvanced = false"
          >
            <i class="i-lucide-search mr-1"></i>快速搜索
          </button>
          <button 
            class="tab-button" 
            :class="{ active: showAdvanced }"
            @click="showAdvanced = true"
          >
            <i class="i-lucide-filter mr-1"></i>高级筛选
          </button>
        </div>

        <!-- 快速搜索 -->
        <div v-if="!showAdvanced" class="quick-search-box">
          <div class="search-input-wrapper">
            <input
              v-model="quickSearch"
              type="text"
              placeholder="请输入姓名、身份证号或联系电话进行快速搜索..."
              class="search-input"
              @keyup.enter="handleQuickSearch"
            />
            <button class="search-button" @click="handleQuickSearch" :disabled="loading">
              <i class="i-lucide-search mr-1"></i>{{ loading ? '搜索中...' : '搜索' }}
            </button>
          </div>
        </div>

        <!-- 高级筛选表单 -->
        <div v-if="showAdvanced" class="advanced-filter">
          <!-- 高级筛选操作按钮 -->
          <div class="advanced-filter-actions">
            <button class="btn-primary" @click="handleAdvancedSearch" :disabled="loading">
              <i class="i-lucide-search mr-1"></i>搜索
            </button>
            <button class="btn-secondary" @click="resetFilter">
              <i class="i-lucide-refresh-cw mr-1"></i>重置
            </button>
          </div>
          <!-- 关联模块选择 -->
          <div class="filter-section">
            <h3 class="section-title">关联模块（选择要筛选的模块）</h3>
            <div class="module-checkboxes">
              <label v-for="module in availableModules" :key="module.value" class="module-checkbox">
                <input
                  type="checkbox"
                  :value="module.value"
                  v-model="searchForm.includeModules"
                />
                <span>{{ module.label }}</span>
              </label>
            </div>
          </div>

          <!-- 主表筛选条件 -->
          <div class="filter-section">
            <h3 class="section-title">户籍信息筛选</h3>
            <div class="filter-grid">
            <div class="filter-item">
              <label>姓名</label>
              <input v-model="searchForm.name" type="text" placeholder="请输入姓名" />
            </div>
            <div class="filter-item">
              <label>身份证号</label>
              <input v-model="searchForm.idCard" type="text" placeholder="请输入身份证号" />
            </div>
            <div class="filter-item">
              <label>联系电话</label>
              <input v-model="searchForm.phone" type="text" placeholder="请输入联系电话" />
            </div>
            <div class="filter-item">
              <label>性别</label>
              <select v-model="searchForm.gender">
                <option value="">全部</option>
                <option value="男">男</option>
                <option value="女">女</option>
              </select>
            </div>
            <div class="filter-item">
              <label>年龄范围</label>
              <div class="age-range">
                <input v-model.number="searchForm.minAge" type="number" placeholder="最小" min="0" />
                <span>至</span>
                <input v-model.number="searchForm.maxAge" type="number" placeholder="最大" min="0" />
              </div>
            </div>
              <div class="filter-item">
                <label>民族</label>
                <input v-model="searchForm.nationality" type="text" placeholder="请输入民族" />
              </div>
            <div class="filter-item">
              <label>学历</label>
              <select v-model="searchForm.education">
                <option value="">全部</option>
                <option value="小学">小学</option>
                <option value="初中">初中</option>
                <option value="高中">高中</option>
                <option value="中专">中专</option>
                <option value="大专">大专</option>
                <option value="本科">本科</option>
                <option value="研究生及以上">研究生及以上</option>
              </select>
            </div>
            <div class="filter-item">
              <label>婚姻状况</label>
              <select v-model="searchForm.maritalStatus">
                <option value="">全部</option>
                <option value="未婚">未婚</option>
                <option value="已婚">已婚</option>
                <option value="离异">离异</option>
                <option value="丧偶">丧偶</option>
              </select>
            </div>
            <div class="filter-item">
              <label>政治面貌</label>
              <select v-model="searchForm.politicalStatus">
                <option value="">全部</option>
                <option value="群众">群众</option>
                <option value="团员">团员</option>
                <option value="党员">党员</option>
                <option value="民主党派">民主党派</option>
              </select>
            </div>
              <div class="filter-item">
                <label>职业</label>
                <input v-model="searchForm.occupation" type="text" placeholder="请输入职业" />
              </div>
            <div class="filter-item">
              <label>健康状况</label>
              <select v-model="searchForm.healthStatus">
                <option value="">全部</option>
                <option value="健康">健康</option>
                <option value="良好">良好</option>
                <option value="一般">一般</option>
                <option value="较差">较差</option>
                <option value="残疾">残疾</option>
              </select>
            </div>
              <div class="filter-item">
                <label>户籍性质</label>
                <select v-model="searchForm.householdType">
                  <option value="">全部</option>
                  <option value="农业户口">农业户口</option>
                  <option value="非农业户口">非农业户口</option>
                  <option value="居民户口">居民户口</option>
                </select>
          </div>
              <div class="filter-item">
                <label>收入水平</label>
                <select v-model="searchForm.incomeLevel">
                  <option value="">全部</option>
                  <option value="低收入">低收入</option>
                  <option value="中等收入">中等收入</option>
                  <option value="高收入">高收入</option>
                </select>
          </div>
              <div class="filter-item">
                <label>是否常住人口</label>
                <select v-model="searchForm.isResident">
                  <option :value="null">全部</option>
                  <option :value="1">是</option>
                  <option :value="0">否</option>
                </select>
        </div>
              <div class="filter-item">
                <label>是否流动人口</label>
                <select v-model="searchForm.isMigrant">
                  <option :value="null">全部</option>
                  <option :value="1">是</option>
                  <option :value="0">否</option>
                </select>
              </div>
              <div class="filter-item full-width">
                <label>地址（模糊查询）</label>
                <input v-model="searchForm.address" type="text" placeholder="请输入地址关键词" />
              </div>
      </div>
    </div>

          <!-- 农民筛选条件 -->
          <div v-if="searchForm.includeModules && searchForm.includeModules.includes('farmer')" class="filter-section">
            <h3 class="section-title">农民信息筛选</h3>
            <div class="filter-grid">
              <div class="filter-item">
                <label>农民状态</label>
                <select v-model="searchForm.farmerStatus">
                  <option :value="null">全部</option>
                  <option :value="1">在籍</option>
                  <option :value="2">外出务工</option>
                  <option :value="3">退出农业生产</option>
                </select>
              </div>
              <div class="filter-item">
                <label>职业角色</label>
                <input v-model="searchForm.jobRole" type="text" placeholder="请输入职业角色" />
              </div>
              <div class="filter-item">
                <label>农业技术职称</label>
                <input v-model="searchForm.professionalTitle" type="text" placeholder="请输入职称" />
              </div>
              <div class="filter-item">
                <label>特殊技能</label>
                <input v-model="searchForm.specialSkill" type="text" placeholder="请输入特殊技能" />
              </div>
              <div class="filter-item">
                <label>农民学历</label>
                <select v-model="searchForm.farmerEducation">
                  <option value="">全部</option>
                  <option value="小学">小学</option>
                  <option value="初中">初中</option>
                  <option value="高中">高中</option>
                  <option value="中专">中专</option>
                  <option value="大专">大专</option>
                  <option value="本科">本科</option>
                </select>
              </div>
            </div>
      </div>

          <!-- 党员筛选条件 -->
          <div v-if="searchForm.includeModules && searchForm.includeModules.includes('partyMember')" class="filter-section">
            <h3 class="section-title">党员信息筛选</h3>
            <div class="filter-grid">
              <div class="filter-item">
                <label>所属党支部</label>
                <input v-model="searchForm.partyBranch" type="text" placeholder="请输入党支部" />
            </div>
              <div class="filter-item">
                <label>党内职务</label>
                <select v-model="searchForm.partyPosition">
                  <option value="">全部</option>
                  <option value="普通党员">普通党员</option>
                  <option value="支部书记">支部书记</option>
                  <option value="组织委员">组织委员</option>
                  <option value="宣传委员">宣传委员</option>
                  <option value="纪检委员">纪检委员</option>
                </select>
          </div>
              <div class="filter-item">
                <label>党员状态</label>
                <select v-model="searchForm.partyStatus">
                  <option value="">全部</option>
                  <option value="active">正常</option>
                  <option value="transfer">转入/转出</option>
                  <option value="retired">退休</option>
                </select>
            </div>
              <div class="filter-item">
                <label>入党类型</label>
                <select v-model="searchForm.joinType">
                  <option value="">全部</option>
                  <option value="正式党员">正式党员</option>
                  <option value="预备党员">预备党员</option>
                </select>
            </div>
              <div class="filter-item">
                <label>党龄范围</label>
                <div class="age-range">
                  <input v-model.number="searchForm.minPartyAge" type="number" placeholder="最小" min="0" />
                  <span>至</span>
                  <input v-model.number="searchForm.maxPartyAge" type="number" placeholder="最大" min="0" />
            </div>
            </div>
              <div class="filter-item">
                <label>工作状态</label>
                <select v-model="searchForm.workStatus">
                  <option value="">全部</option>
                  <option value="在职">在职</option>
                  <option value="退休">退休</option>
                  <option value="待业">待业</option>
                </select>
          </div>
        </div>
          </div>

          <!-- 退役军人筛选条件 -->
          <div v-if="searchForm.includeModules && searchForm.includeModules.includes('veteran')" class="filter-section">
            <h3 class="section-title">退役军人信息筛选</h3>
            <div class="filter-grid">
              <div class="filter-item">
                <label>服役类型</label>
                <select v-model="searchForm.serviceType">
                  <option value="">全部</option>
                  <option value="义务兵">义务兵</option>
                  <option value="士官">士官</option>
                  <option value="军官">军官</option>
                </select>
              </div>
              <div class="filter-item">
                <label>安置方式</label>
                <select v-model="searchForm.settlementType">
                  <option value="">全部</option>
                  <option value="自主择业">自主择业</option>
                  <option value="政府安置">政府安置</option>
                  <option value="其他">其他</option>
                </select>
              </div>
              <div class="filter-item">
                <label>是否立功</label>
                <select v-model="searchForm.hasMerit">
                  <option :value="null">全部</option>
                  <option :value="true">是</option>
                  <option :value="false">否</option>
                </select>
              </div>
              <div class="filter-item">
                <label>军种</label>
                <select v-model="searchForm.militaryBranch">
                  <option value="">全部</option>
                  <option value="陆军">陆军</option>
                  <option value="海军">海军</option>
                  <option value="空军">空军</option>
                  <option value="火箭军">火箭军</option>
                  <option value="战略支援部队">战略支援部队</option>
                </select>
              </div>
              <div class="filter-item">
                <label>兵种</label>
                <input v-model="searchForm.militaryType" type="text" placeholder="请输入兵种" />
              </div>
              <div class="filter-item">
                <label>服役年限范围</label>
                <div class="age-range">
                  <input v-model.number="searchForm.minServiceYears" type="number" placeholder="最小" min="0" />
                  <span>至</span>
                  <input v-model.number="searchForm.maxServiceYears" type="number" placeholder="最大" min="0" />
                </div>
              </div>
              <div class="filter-item">
                <label>就业状态</label>
                <select v-model="searchForm.veteranEmploymentStatus">
                  <option value="">全部</option>
                  <option value="已就业">已就业</option>
                  <option value="待就业">待就业</option>
                  <option value="自主创业">自主创业</option>
                </select>
              </div>
            </div>
          </div>

          <!-- 残疾人士筛选条件 -->
          <div v-if="searchForm.includeModules && searchForm.includeModules.includes('disabledPerson')" class="filter-section">
            <h3 class="section-title">残疾人士信息筛选</h3>
            <div class="filter-grid">
              <div class="filter-item">
                <label>残疾类别</label>
                <select v-model="searchForm.disabilityType">
                  <option value="">全部</option>
                  <option value="视力残疾">视力残疾</option>
                  <option value="听力残疾">听力残疾</option>
                  <option value="言语残疾">言语残疾</option>
                  <option value="肢体残疾">肢体残疾</option>
                  <option value="智力残疾">智力残疾</option>
                  <option value="精神残疾">精神残疾</option>
                </select>
              </div>
              <div class="filter-item">
                <label>残疾等级</label>
                <select v-model="searchForm.disabilityLevel">
                  <option value="">全部</option>
                  <option value="一级">一级</option>
                  <option value="二级">二级</option>
                  <option value="三级">三级</option>
                  <option value="四级">四级</option>
                </select>
              </div>
              <div class="filter-item">
                <label>关注等级</label>
                <select v-model="searchForm.attentionLevel">
                  <option value="">全部</option>
                  <option value="高">高</option>
                  <option value="中">中</option>
                  <option value="低">低</option>
                </select>
              </div>
              <div class="filter-item">
                <label>自理能力</label>
                <select v-model="searchForm.selfCare">
                  <option value="">全部</option>
                  <option value="完全自理">完全自理</option>
                  <option value="部分自理">部分自理</option>
                  <option value="不能自理">不能自理</option>
                </select>
              </div>
              <div class="filter-item">
                <label>就业状况</label>
                <select v-model="searchForm.disabledEmploymentStatus">
                  <option value="">全部</option>
                  <option value="已就业">已就业</option>
                  <option value="待就业">待就业</option>
                  <option value="无就业能力">无就业能力</option>
                </select>
              </div>
              <div class="filter-item">
                <label>是否享受补贴</label>
                <select v-model="searchForm.hasSubsidy">
                  <option :value="null">全部</option>
                  <option :value="true">是</option>
                  <option :value="false">否</option>
                </select>
              </div>
            </div>
          </div>

          <!-- 孤寡老人筛选条件 -->
          <div v-if="searchForm.includeModules && searchForm.includeModules.includes('elderly')" class="filter-section">
            <h3 class="section-title">孤寡老人信息筛选</h3>
            <div class="filter-grid">
              <div class="filter-item">
                <label>自理能力</label>
                <select v-model="searchForm.elderlySelfCare">
                  <option value="">全部</option>
                  <option value="完全自理">完全自理</option>
                  <option value="部分自理">部分自理</option>
                  <option value="不能自理">不能自理</option>
                </select>
              </div>
              <div class="filter-item">
                <label>关注等级</label>
                <select v-model="searchForm.attentionLevelElderly">
                  <option value="">全部</option>
                  <option value="高">高</option>
                  <option value="中">中</option>
                  <option value="低">低</option>
                </select>
              </div>
              <div class="filter-item">
                <label>健康状况</label>
                <select v-model="searchForm.healthStatusElderly">
                  <option value="">全部</option>
                  <option value="健康">健康</option>
                  <option value="良好">良好</option>
                  <option value="一般">一般</option>
                  <option value="较差">较差</option>
                </select>
              </div>
              <div class="filter-item">
                <label>医疗保险</label>
                <select v-model="searchForm.medicalInsurance">
                  <option value="">全部</option>
                  <option value="城镇职工医保">城镇职工医保</option>
                  <option value="城乡居民医保">城乡居民医保</option>
                  <option value="新农合">新农合</option>
                  <option value="无">无</option>
                </select>
              </div>
              <div class="filter-item">
                <label>是否有慢性病</label>
                <select v-model="searchForm.hasChronicDiseases">
                  <option :value="null">全部</option>
                  <option :value="true">是</option>
                  <option :value="false">否</option>
                </select>
              </div>
            </div>
          </div>

          <!-- 留守儿童筛选条件 -->
          <div v-if="searchForm.includeModules && searchForm.includeModules.includes('leftBehindChild')" class="filter-section">
            <h3 class="section-title">留守儿童信息筛选</h3>
            <div class="filter-grid">
              <div class="filter-item">
                <label>学校名称</label>
                <input v-model="searchForm.schoolName" type="text" placeholder="请输入学校名称" />
              </div>
              <div class="filter-item">
                <label>年级</label>
                <input v-model="searchForm.grade" type="text" placeholder="请输入年级" />
              </div>
              <div class="filter-item">
                <label>关注等级</label>
                <select v-model="searchForm.attentionLevelChild">
                  <option value="">全部</option>
                  <option value="高">高</option>
                  <option value="中">中</option>
                  <option value="低">低</option>
                </select>
              </div>
              <div class="filter-item">
                <label>监护人关系</label>
                <select v-model="searchForm.guardianRelation">
                  <option value="">全部</option>
                  <option value="爷爷">爷爷</option>
                  <option value="奶奶">奶奶</option>
                  <option value="外公">外公</option>
                  <option value="外婆">外婆</option>
                  <option value="其他">其他</option>
                </select>
              </div>
              <div class="filter-item">
                <label>是否有父亲信息</label>
                <select v-model="searchForm.hasFather">
                  <option :value="null">全部</option>
                  <option :value="true">是</option>
                  <option :value="false">否</option>
                </select>
              </div>
              <div class="filter-item">
                <label>是否有母亲信息</label>
                <select v-model="searchForm.hasMother">
                  <option :value="null">全部</option>
                  <option :value="true">是</option>
                  <option :value="false">否</option>
                </select>
              </div>
            </div>
          </div>

          <!-- 家庭筛选条件 -->
          <div v-if="searchForm.includeModules && searchForm.includeModules.includes('family')" class="filter-section">
            <h3 class="section-title">家庭信息筛选</h3>
            <div class="filter-grid">
              <div class="filter-item">
                <label>户籍性质</label>
                <select v-model="searchForm.familyHouseholdType">
                  <option value="">全部</option>
                  <option value="农业户口">农业户口</option>
                  <option value="非农业户口">非农业户口</option>
                  <option value="居民户口">居民户口</option>
                </select>
              </div>
              <div class="filter-item">
                <label>贫困状况</label>
                <select v-model="searchForm.povertyStatus">
                  <option value="">全部</option>
                  <option value="非贫困">非贫困</option>
                  <option value="建档立卡">建档立卡</option>
                  <option value="低保户">低保户</option>
                  <option value="特困户">特困户</option>
                </select>
              </div>
              <div class="filter-item">
                <label>收入来源</label>
                <select v-model="searchForm.incomeSource">
                  <option value="">全部</option>
                  <option value="农业收入">农业收入</option>
                  <option value="务工收入">务工收入</option>
                  <option value="经营收入">经营收入</option>
                  <option value="其他">其他</option>
                </select>
              </div>
              <div class="filter-item">
                <label>家庭人口范围</label>
                <div class="age-range">
                  <input v-model.number="searchForm.minFamilyPopulation" type="number" placeholder="最小" min="0" />
                  <span>至</span>
                  <input v-model.number="searchForm.maxFamilyPopulation" type="number" placeholder="最大" min="0" />
                </div>
              </div>
              <div class="filter-item">
                <label>年收入范围（元）</label>
                <div class="age-range">
                  <input v-model.number="searchForm.minAnnualIncome" type="number" placeholder="最小" min="0" />
                  <span>至</span>
                  <input v-model.number="searchForm.maxAnnualIncome" type="number" placeholder="最大" min="0" />
                </div>
              </div>
              <div class="filter-item">
                <label>土地面积范围（亩）</label>
                <div class="age-range">
                  <input v-model.number="searchForm.minLandArea" type="number" placeholder="最小" min="0" step="0.01" />
                  <span>至</span>
                  <input v-model.number="searchForm.maxLandArea" type="number" placeholder="最大" min="0" step="0.01" />
                </div>
              </div>
            </div>
          </div>

        </div>
      </div>
    </div>

    <!-- 搜索结果 -->
    <div v-if="showResults" class="results-section">
      <div class="results-header">
        <div class="results-info">
          <h3 class="results-title">搜索结果</h3>
          <span class="results-count">共找到 {{ pagination.total }} 条结果</span>
        </div>
        <div class="results-actions">
          <button class="btn-action" @click="showFieldSelector = true" :disabled="results.length === 0">
            <i class="i-lucide-columns mr-1"></i>选择展示字段
          </button>
          <button class="btn-action" @click="handleExportExcel" :disabled="exporting || results.length === 0">
            <i class="i-lucide-download mr-1"></i>{{ exporting ? '导出中...' : '导出Excel' }}
          </button>
        </div>
      </div>

      <!-- 结果表格 -->
      <div v-if="results.length > 0" class="results-table-container">
        <table class="results-table">
          <thead>
            <tr>
              <th v-for="field in displayFields" :key="field.key" class="table-header">
                {{ field.label }}
              </th>
              <th class="table-header actions-header">操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="(item, index) in results" :key="index" class="table-row">
              <td v-for="field in displayFields" :key="field.key" class="table-cell">
                {{ formatFieldValue(item, field.key) }}
              </td>
              <td class="table-cell actions-cell">
                <button class="btn-link" @click="viewDetail(item)" title="查看详情">
                  <i class="i-lucide-eye"></i>详情
                </button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>

      <!-- 空状态 -->
      <div v-else class="empty-results">
        <i class="i-lucide-file-x text-6xl text-gray-300"></i>
        <p class="empty-text">未找到匹配的结果</p>
      </div>

      <!-- 分页 -->
      <div v-if="results.length > 0" class="pagination">
        <button
          class="page-btn"
          :disabled="pagination.current === 1 || loading"
          @click="changePage(pagination.current - 1)"
        >
          <i class="i-lucide-chevron-left"></i>上一页
        </button>
        <span class="page-info">
          第 {{ pagination.current }} / {{ pagination.pages }} 页，共 {{ pagination.total }} 条
        </span>
        <button
          class="page-btn"
          :disabled="pagination.current >= pagination.pages || loading"
          @click="changePage(pagination.current + 1)"
        >
          下一页<i class="i-lucide-chevron-right"></i>
        </button>
      </div>
    </div>

    <!-- 字段选择对话框 -->
    <div v-if="showFieldSelector" class="field-selector-modal" @click.self="showFieldSelector = false">
      <div class="field-selector-content">
        <div class="field-selector-header">
          <h3>选择要显示的字段</h3>
          <button class="close-btn" @click="showFieldSelector = false">
            <i class="i-lucide-x"></i>
          </button>
        </div>
        <div class="field-selector-body">
          <div class="field-selector-tip">
            <i class="i-lucide-info mr-1"></i>
            <span>默认显示字段：身份证号、姓名、性别、年龄、联系电话</span>
          </div>
          <div class="field-group" v-for="group in fieldGroups" :key="group.name">
            <h4 class="field-group-title">{{ group.label }}</h4>
            <div class="field-checkboxes">
              <label v-for="field in group.fields" :key="field.key" class="field-checkbox">
                <input
                  type="checkbox"
                  :value="field.key"
                  v-model="selectedFields"
                />
                <span>
                  {{ field.label }}
                  <span v-if="defaultFields.includes(field.key)" class="default-badge">默认</span>
                </span>
              </label>
            </div>
          </div>
        </div>
        <div class="field-selector-footer">
          <button class="btn-secondary" @click="selectAllFields">全选</button>
          <button class="btn-secondary" @click="clearAllFields">清空</button>
          <button class="btn-secondary" @click="resetToDefaultFields">重置为默认</button>
          <button class="btn-primary" @click="applyFieldSelection">确定</button>
        </div>
      </div>
    </div>

    <!-- 详情对话框 -->
    <div v-if="showDetail" class="detail-modal" @click.self="closeDetail">
      <div class="detail-content">
        <div class="detail-header">
          <h3>人员详细信息</h3>
          <button class="close-btn" @click="closeDetail">
            <i class="i-lucide-x"></i>
          </button>
        </div>
        <div class="detail-body">
          <div v-if="currentDetail" class="detail-sections">
            <!-- 户籍信息 -->
            <div class="detail-section">
              <h4 class="section-title">户籍信息</h4>
              <div class="info-grid">
                <div class="info-item" v-for="(value, key) in currentDetail.householdInfo" :key="key">
                  <span class="item-label">{{ getFieldLabel(key) }}：</span>
                  <span class="item-value">{{ formatDetailValue(value, key) }}</span>
                </div>
              </div>
            </div>

            <!-- 关联模块信息 -->
            <div v-if="currentDetail.farmerInfo" class="detail-section">
              <h4 class="section-title">农民信息</h4>
              <div class="info-grid">
                <div class="info-item" v-for="(value, key) in currentDetail.farmerInfo" :key="key">
                  <span class="item-label">{{ getFieldLabel(key) }}：</span>
                  <span class="item-value">{{ formatDetailValue(value, key) }}</span>
                </div>
              </div>
            </div>

            <div v-if="currentDetail.partyMemberInfo" class="detail-section">
              <h4 class="section-title">党员信息</h4>
              <div class="info-grid">
                <div class="info-item" v-for="(value, key) in currentDetail.partyMemberInfo" :key="key">
                  <span class="item-label">{{ getFieldLabel(key) }}：</span>
                  <span class="item-value">{{ formatDetailValue(value, key) }}</span>
                </div>
              </div>
            </div>

            <div v-if="currentDetail.veteranInfo" class="detail-section">
              <h4 class="section-title">退役军人信息</h4>
              <div class="info-grid">
                <div class="info-item" v-for="(value, key) in currentDetail.veteranInfo" :key="key">
                  <span class="item-label">{{ getFieldLabel(key) }}：</span>
                  <span class="item-value">{{ formatDetailValue(value, key) }}</span>
                </div>
              </div>
            </div>

            <div v-if="currentDetail.disabledPersonInfo" class="detail-section">
              <h4 class="section-title">残疾人士信息</h4>
              <div class="info-grid">
                <div class="info-item" v-for="(value, key) in currentDetail.disabledPersonInfo" :key="key">
                  <span class="item-label">{{ getFieldLabel(key) }}：</span>
                  <span class="item-value">{{ formatDetailValue(value, key) }}</span>
                </div>
              </div>
            </div>

            <div v-if="currentDetail.elderlyInfo" class="detail-section">
              <h4 class="section-title">孤寡老人信息</h4>
              <div class="info-grid">
                <div class="info-item" v-for="(value, key) in currentDetail.elderlyInfo" :key="key">
                  <span class="item-label">{{ getFieldLabel(key) }}：</span>
                  <span class="item-value">{{ formatDetailValue(value, key) }}</span>
                </div>
              </div>
            </div>

            <div v-if="currentDetail.leftBehindChildInfo" class="detail-section">
              <h4 class="section-title">留守儿童信息</h4>
              <div class="info-grid">
                <div class="info-item" v-for="(value, key) in currentDetail.leftBehindChildInfo" :key="key">
                  <span class="item-label">{{ getFieldLabel(key) }}：</span>
                  <span class="item-value">{{ formatDetailValue(value, key) }}</span>
                </div>
              </div>
            </div>

            <div v-if="currentDetail.familyInfo" class="detail-section">
              <h4 class="section-title">家庭信息（户主）</h4>
              <div class="info-grid">
                <div class="info-item" v-for="(value, key) in currentDetail.familyInfo" :key="key">
                  <span class="item-label">{{ getFieldLabel(key) }}：</span>
                  <span class="item-value">{{ formatDetailValue(value, key) }}</span>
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
import { ref, reactive, computed } from 'vue'
import { useUserStore } from '@/store/user'
import personSearchAPI from '@/api/village-management/personSearch'

const userStore = useUserStore()

// 搜索状态
const quickSearch = ref('')
const showAdvanced = ref(false)
const loading = ref(false)
const showResults = ref(false)
const showDetail = ref(false)
const showFieldSelector = ref(false)
const exporting = ref(false)
const results = ref([])
const currentDetail = ref(null)
const currentSearchParams = ref(null) // 保存当前搜索参数，用于分页

// 可用模块
const availableModules = [
  { value: 'farmer', label: '农民' },
  { value: 'partyMember', label: '党员' },
  { value: 'veteran', label: '退役军人' },
  { value: 'disabledPerson', label: '残疾人士' },
  { value: 'elderly', label: '孤寡老人' },
  { value: 'leftBehindChild', label: '留守儿童' },
  { value: 'family', label: '家庭' }
]

// 搜索表单
const searchForm = reactive({
  includeModules: [],
  // 主表筛选条件
  name: '',
  idCard: '',
  phone: '',
  gender: '',
  minAge: null,
  maxAge: null,
  nationality: '',
  education: '',
  maritalStatus: '',
  occupation: '',
  politicalStatus: '',
  healthStatus: '',
  householdType: '',
  incomeLevel: '',
  isResident: null,
  isMigrant: null,
  address: '',
  // 农民筛选条件
  farmerStatus: null,
  jobRole: '',
  professionalTitle: '',
  specialSkill: '',
  farmerEducation: '',
  // 党员筛选条件
  partyBranch: '',
  partyPosition: '',
  partyStatus: '',
  joinType: '',
  minPartyAge: null,
  maxPartyAge: null,
  workStatus: '',
  // 退役军人筛选条件
  serviceType: '',
  settlementType: '',
  hasMerit: null,
  militaryBranch: '',
  militaryType: '',
  minServiceYears: null,
  maxServiceYears: null,
  veteranEmploymentStatus: '',
  // 残疾人士筛选条件
  disabilityType: '',
  disabilityLevel: '',
  attentionLevel: '',
  selfCare: '',
  disabledEmploymentStatus: '',
  hasSubsidy: null,
  // 孤寡老人筛选条件
  elderlySelfCare: '',
  attentionLevelElderly: '',
  healthStatusElderly: '',
  medicalInsurance: '',
  hasChronicDiseases: null,
  // 留守儿童筛选条件
  schoolName: '',
  grade: '',
  attentionLevelChild: '',
  guardianRelation: '',
  hasFather: null,
  hasMother: null,
  // 家庭筛选条件
  familyHouseholdType: '',
  povertyStatus: '',
  incomeSource: '',
  minFamilyPopulation: null,
  maxFamilyPopulation: null,
  minAnnualIncome: null,
  maxAnnualIncome: null,
  minLandArea: null,
  maxLandArea: null
})

// 分页信息
const pagination = reactive({
  current: 1,
  size: 10,
  total: 0,
  pages: 0
})

// 字段定义
const fieldGroups = [
  {
    name: 'household',
    label: '户籍信息',
    fields: [
      { key: 'id_card', label: '身份证号' },
      { key: 'name', label: '姓名' },
      { key: 'gender', label: '性别' },
      { key: 'age', label: '年龄' },
      { key: 'birth_date', label: '出生日期' },
      { key: 'nationality', label: '民族' },
      { key: 'education', label: '学历' },
      { key: 'marital_status', label: '婚姻状况' },
      { key: 'political_status', label: '政治面貌' },
      { key: 'phone', label: '联系电话' },
      { key: 'address', label: '现居住地址' },
      { key: 'household_address', label: '户籍地址' },
      { key: 'household_type', label: '户籍性质' },
      { key: 'health_status', label: '健康状况' },
      { key: 'occupation', label: '职业' },
      { key: 'work_unit', label: '工作单位' },
      { key: 'income_level', label: '收入水平' },
      { key: 'is_resident', label: '是否常住人口' },
      { key: 'is_migrant', label: '是否流动人口' }
    ]
  },
  {
    name: 'farmer',
    label: '农民信息',
    fields: [
      { key: 'farmer_name', label: '农民姓名' },
      { key: 'farmer_status', label: '农民状态' },
      { key: 'job_role', label: '职业角色' },
      { key: 'professional_title', label: '农业技术职称' },
      { key: 'special_skill', label: '特殊技能' },
      { key: 'farmer_education', label: '农民学历' }
    ]
  },
  {
    name: 'partyMember',
    label: '党员信息',
    fields: [
      { key: 'party_member_name', label: '党员姓名' },
      { key: 'party_branch', label: '所属党支部' },
      { key: 'party_position', label: '党内职务' },
      { key: 'party_age', label: '党龄' },
      { key: 'join_type', label: '入党类型' },
      { key: 'work_status', label: '工作状态' },
      { key: 'party_group', label: '党小组' }
    ]
  },
  {
    name: 'veteran',
    label: '退役军人信息',
    fields: [
      { key: 'veteran_name', label: '退役军人姓名' },
      { key: 'service_type', label: '服役类型' },
      { key: 'settlement_type', label: '安置方式' },
      { key: 'has_merit', label: '是否立功' },
      { key: 'military_branch', label: '军种' },
      { key: 'military_type', label: '兵种' },
      { key: 'service_years', label: '服役年限' },
      { key: 'employment_status', label: '就业状态' }
    ]
  },
  {
    name: 'disabledPerson',
    label: '残疾人士信息',
    fields: [
      { key: 'disabled_name', label: '残疾人士姓名' },
      { key: 'disability_type', label: '残疾类别' },
      { key: 'disability_level', label: '残疾等级' },
      { key: 'disabled_attention_level', label: '关注等级' },
      { key: 'disabled_self_care', label: '自理能力' },
      { key: 'disabled_employment_status', label: '就业状况' },
      { key: 'disabled_subsidy_type', label: '补贴类型' }
    ]
  },
  {
    name: 'elderly',
    label: '孤寡老人信息',
    fields: [
      { key: 'elderly_name', label: '孤寡老人姓名' },
      { key: 'elderly_self_care', label: '自理能力' },
      { key: 'elderly_attention_level', label: '关注等级' },
      { key: 'elderly_health_status', label: '健康状况' },
      { key: 'medical_insurance', label: '医疗保险' },
      { key: 'chronic_diseases', label: '慢性病' }
    ]
  },
  {
    name: 'leftBehindChild',
    label: '留守儿童信息',
    fields: [
      { key: 'child_name', label: '留守儿童姓名' },
      { key: 'school_name', label: '学校名称' },
      { key: 'grade', label: '年级' },
      { key: 'child_attention_level', label: '关注等级' },
      { key: 'guardian_relation', label: '监护人关系' },
      { key: 'father_name', label: '父亲姓名' },
      { key: 'mother_name', label: '母亲姓名' }
    ]
  },
  {
    name: 'family',
    label: '家庭信息',
    fields: [
      { key: 'family_name', label: '家庭户主姓名' },
      { key: 'family_household_type', label: '户籍性质' },
      { key: 'poverty_status', label: '贫困状况' },
      { key: 'income_source', label: '收入来源' },
      { key: 'family_population', label: '家庭人口' },
      { key: 'annual_income', label: '年收入' },
      { key: 'land_total_area', label: '土地面积' }
    ]
  }
]

// 默认字段
const defaultFields = ['id_card', 'name', 'gender', 'age', 'phone']

// 选中的字段
const selectedFields = ref([...defaultFields])

// 显示的字段（计算属性）
const displayFields = computed(() => {
  const fields = []
  fieldGroups.forEach(group => {
    group.fields.forEach(field => {
      if (selectedFields.value.includes(field.key)) {
        fields.push(field)
      }
    })
  })
  return fields.length > 0 ? fields : fieldGroups[0].fields.slice(0, 5)
})

// 快速搜索
const handleQuickSearch = async () => {
  const searchParams = {
    page: 1,
    pageSize: pagination.size,
    villageId: userStore.user?.villageId
  }

  // 如果有快速搜索关键词，判断输入类型并添加到搜索参数
  if (quickSearch.value.trim()) {
    const keyword = quickSearch.value.trim()
    if (/^\d{17}[\dXx]$/.test(keyword)) {
      searchParams.idCard = keyword
    } else if (/^1[3-9]\d{9}$/.test(keyword)) {
      searchParams.phone = keyword
    } else {
      searchParams.name = keyword
    }
  }

  // 保存当前搜索参数
  currentSearchParams.value = { ...searchParams }
  await performSearch(searchParams)
}

// 高级搜索
const handleAdvancedSearch = async () => {
  const searchParams = {
    page: 1,
    pageSize: pagination.size,
    villageId: userStore.user?.villageId,
    ...searchForm
  }

  // 移除空值（但保留数组、数字0、布尔值false等有效值）
  Object.keys(searchParams).forEach(key => {
    const value = searchParams[key]
    // 删除空字符串、null、undefined
    if (value === '' || value === null || value === undefined) {
      delete searchParams[key]
    }
    // 删除空数组
    else if (Array.isArray(value) && value.length === 0) {
      delete searchParams[key]
    }
  })

  // 保存当前搜索参数
  currentSearchParams.value = { ...searchParams }
  console.log('搜索参数:', searchParams) // 调试用
  await performSearch(searchParams)
}

// 执行搜索
const performSearch = async (params) => {
  loading.value = true
  showResults.value = true

  try {
    console.log('发送搜索请求，参数:', JSON.stringify(params, null, 2)) // 调试用
    const response = await personSearchAPI.searchPersons(params)
    
    if (response && response.code === 200 && response.data) {
      // 处理返回的数据，如果是对象数组，直接使用；如果是嵌套结构，需要展开
      const dataList = response.data.list || []
      results.value = dataList.map(item => {
        // 如果数据是嵌套结构，需要展开
        if (item.householdInfo) {
          return {
            ...item.householdInfo,
            ...(item.farmerInfo || {}),
            ...(item.partyMemberInfo || {}),
            ...(item.veteranInfo || {}),
            ...(item.disabledPersonInfo || {}),
            ...(item.elderlyInfo || {}),
            ...(item.leftBehindChildInfo || {}),
            ...(item.familyInfo || {})
          }
        }
        return item
      })
      pagination.total = response.data.total || 0
      pagination.current = response.data.current || 1
      pagination.pages = response.data.pages || 0
    } else {
      alert(response?.message || '搜索失败')
      results.value = []
    }
  } catch (error) {
    console.error('搜索失败:', error)
    alert('搜索失败，请稍后重试')
    results.value = []
  } finally {
    loading.value = false
  }
}

// 重置筛选
const resetFilter = () => {
  Object.keys(searchForm).forEach(key => {
    if (Array.isArray(searchForm[key])) {
      searchForm[key] = []
    } else if (typeof searchForm[key] === 'number') {
      searchForm[key] = null
    } else {
      searchForm[key] = ''
    }
  })
}

// 查看详情
const viewDetail = async (item) => {
  const idCard = item.id_card || item.idCard
  if (!idCard) {
    alert('身份证号不存在')
    return
  }

  try {
    const response = await personSearchAPI.getPersonByIdCard(idCard)
    if (response && response.code === 200 && response.data) {
      currentDetail.value = response.data
      showDetail.value = true
    } else {
      alert(response?.message || '获取详情失败')
    }
  } catch (error) {
    console.error('获取详情失败:', error)
    alert('获取详情失败，请稍后重试')
  }
}

// 关闭详情
const closeDetail = () => {
  showDetail.value = false
  currentDetail.value = null
}

// 分页
const changePage = async (page) => {
  if (page < 1 || page > pagination.pages) return

  // 使用保存的搜索参数，只更新页码
  if (!currentSearchParams.value) {
    // 如果没有保存的搜索参数，使用默认参数
    currentSearchParams.value = {
      page: 1,
      pageSize: pagination.size,
      villageId: userStore.user?.villageId
    }
  }

  const searchParams = {
    ...currentSearchParams.value,
    page,
    pageSize: pagination.size
  }

  await performSearch(searchParams)
}

// 格式化字段值
// 值转换映射表（将后端枚举值转换为中文）
const getValueLabel = (key, value) => {
  if (!value || value === '') return null
  
  const valueStr = String(value).toUpperCase()
  
  // 根据字段名进行值转换
  const valueMaps = {
    // 收入来源
    income_source: {
      'AGRICULTURE': '农业',
      'ANIMAL_HUSBANDRY': '畜牧业',
      'BUSINESS': '经商',
      'WORK': '务工',
      'GOVERNMENT_SUBSIDY': '政府补贴',
      'PENSION': '养老金',
      'OTHER': '其他'
    },
    // 户籍性质
    household_type: {
      'AGRICULTURAL': '农业户口',
      'NON_AGRICULTURAL': '非农业户口',
      'RESIDENT': '居民户口',
      'AGRICULTURE': '农业户口' // 兼容
    },
    family_household_type: {
      'AGRICULTURAL': '农业户口',
      'NON_AGRICULTURAL': '非农业户口',
      'RESIDENT': '居民户口',
      'AGRICULTURE': '农业户口' // 兼容
    },
    // 贫困状况
    poverty_status: {
      'NON_POOR': '非贫困户',
      'POVERTY_ALLEVIATION': '脱贫户',
      'POOR': '监测户',
      'LOW_INCOME': '低收入户',
      'RELAPSE': '返贫户'
    },
    // 土地类型
    land_type: {
      'CROPLAND': '耕地',
      'FOREST_LAND': '林地',
      'GRASSLAND': '草地',
      'WATERS': '水域',
      'CONSTRUCTION_LAND': '建设用地',
      'UNUSED_LAND': '未利用地'
    },
    // 性别
    gender: {
      'MALE': '男',
      'FEMALE': '女',
      'M': '男',
      'F': '女'
    },
    // 是否字段（0/1）
    is_resident: {
      '0': '否',
      '1': '是',
      'false': '否',
      'true': '是'
    },
    is_migrant: {
      '0': '否',
      '1': '是',
      'false': '否',
      'true': '是'
    },
    is_householder: {
      '0': '否',
      '1': '是',
      'false': '否',
      'true': '是'
    },
    has_merit: {
      '0': '否',
      '1': '是',
      'false': '否',
      'true': '是'
    },
    has_subsidy: {
      '0': '否',
      '1': '是',
      'false': '否',
      'true': '是'
    },
    has_chronic_diseases: {
      '0': '否',
      '1': '是',
      'false': '否',
      'true': '是'
    },
    has_father: {
      '0': '否',
      '1': '是',
      'false': '否',
      'true': '是'
    },
    has_mother: {
      '0': '否',
      '1': '是',
      'false': '否',
      'true': '是'
    },
    // 婚姻状况
    marital_status: {
      'UNMARRIED': '未婚',
      'MARRIED': '已婚',
      'DIVORCED': '离异',
      'WIDOWED': '丧偶'
    },
    // 政治面貌
    political_status: {
      'MASSES': '群众',
      'LEAGUE_MEMBER': '团员',
      'PARTY_MEMBER': '党员',
      'DEMOCRATIC_PARTY': '民主党派'
    },
    // 健康状况
    health_status: {
      'HEALTHY': '健康',
      'GOOD': '良好',
      'NORMAL': '一般',
      'POOR': '较差',
      'DISABLED': '残疾'
    },
    // 收入水平
    income_level: {
      'LOW': '低收入',
      'MEDIUM': '中等收入',
      'HIGH': '高收入'
    },
    // 学历
    education: {
      'PRIMARY': '小学',
      'JUNIOR': '初中',
      'SENIOR': '高中',
      'TECHNICAL': '中专',
      'COLLEGE': '大专',
      'BACHELOR': '本科',
      'MASTER': '研究生及以上',
      'DOCTOR': '博士'
    },
    // 农民状态
    farmer_status: {
      '0': '正常',
      '1': '停用',
      'ACTIVE': '正常',
      'INACTIVE': '停用'
    },
    // 党员状态
    party_status: {
      'ACTIVE': '正常',
      'INACTIVE': '停用',
      'SUSPENDED': '暂停'
    },
    // 服役类型
    service_type: {
      'CONSCRIPT': '义务兵',
      'NCO': '士官',
      'OFFICER': '军官',
      'CIVILIAN': '文职干部'
    },
    // 安置方式
    settlement_type: {
      'SELF_EMPLOYMENT': '自主就业',
      'ARRANGED_WORK': '安排工作',
      'RETIREMENT': '退休',
      'SUPPORT': '供养'
    },
    // 残疾类别
    disability_type: {
      'PHYSICAL': '肢体残疾',
      'VISUAL': '视力残疾',
      'HEARING': '听力残疾',
      'SPEECH': '言语残疾',
      'INTELLECTUAL': '智力残疾',
      'MENTAL': '精神残疾',
      'MULTIPLE': '多重残疾'
    },
    // 残疾等级
    disability_level: {
      'LEVEL_1': '一级',
      'LEVEL_2': '二级',
      'LEVEL_3': '三级',
      'LEVEL_4': '四级'
    },
    // 自理能力
    self_care: {
      'FULL': '完全自理',
      'PARTIAL': '部分自理',
      'NONE': '不能自理'
    },
    disabled_self_care: {
      'FULL': '完全自理',
      'PARTIAL': '部分自理',
      'NONE': '不能自理'
    },
    elderly_self_care: {
      'FULL': '完全自理',
      'PARTIAL': '部分自理',
      'NONE': '不能自理'
    },
    // 就业状态
    employment_status: {
      'EMPLOYED': '已就业',
      'UNEMPLOYED': '未就业',
      'RETIRED': '已退休'
    },
    veteran_employment_status: {
      'EMPLOYED': '已就业',
      'UNEMPLOYED': '未就业',
      'RETIRED': '已退休'
    },
    disabled_employment_status: {
      'EMPLOYED': '已就业',
      'UNEMPLOYED': '未就业',
      'RETIRED': '已退休'
    }
  }
  
  // 查找对应的值映射
  const valueMap = valueMaps[key]
  if (valueMap && valueMap[valueStr]) {
    return valueMap[valueStr]
  }
  
  // 如果值已经是中文，直接返回
  if (/[\u4e00-\u9fa5]/.test(value)) {
    return value
  }
  
  return null
}

const formatFieldValue = (item, key) => {
  const value = item[key]
  
  // 处理空值
  if (value === null || value === undefined || value === '') {
    return '-'
  }
  
  // 处理布尔值
  if (typeof value === 'boolean') {
    return value ? '是' : '否'
  }
  
  // 处理数字
  if (typeof value === 'number') {
    return value.toString()
  }
  
  // 尝试转换枚举值
  const convertedValue = getValueLabel(key, value)
  if (convertedValue !== null) {
    return convertedValue
  }
  
  // 处理日期时间字符串
  if (typeof value === 'string' && /^\d{4}-\d{2}-\d{2}/.test(value)) {
    // 如果是日期时间格式，只显示日期部分
    return value.split('T')[0].split(' ')[0]
  }
  
  // 默认返回原值
  return value
}

// 详情对话框值格式化（与 formatFieldValue 相同，但可以扩展特殊处理）
const formatDetailValue = (value, key) => {
  return formatFieldValue({ [key]: value }, key)
}

// 字段选择相关
const selectAllFields = () => {
  selectedFields.value = []
  fieldGroups.forEach(group => {
    group.fields.forEach(field => {
      selectedFields.value.push(field.key)
    })
  })
}

const clearAllFields = () => {
  selectedFields.value = []
}

const resetToDefaultFields = () => {
  selectedFields.value = [...defaultFields]
}

const applyFieldSelection = () => {
  if (selectedFields.value.length === 0) {
    alert('请至少选择一个字段')
    return
  }
  showFieldSelector.value = false
}

// 导出Excel
const handleExportExcel = async () => {
  exporting.value = true

  try {
    const searchParams = {
      villageId: userStore.user?.villageId,
      ...searchForm,
      exportExcel: true,
      exportFields: selectedFields.value.length > 0 ? selectedFields.value : undefined
    }

    // 如果有快速搜索关键词，也加入（快速搜索优先级更高）
    if (quickSearch.value.trim()) {
      const keyword = quickSearch.value.trim()
      if (/^\d{17}[\dXx]$/.test(keyword)) {
        searchParams.idCard = keyword
      } else if (/^1[3-9]\d{9}$/.test(keyword)) {
        searchParams.phone = keyword
      } else {
        searchParams.name = keyword
      }
    }

    // 移除空值（但保留数组、数字0、布尔值false等有效值）
    Object.keys(searchParams).forEach(key => {
      const value = searchParams[key]
      // 删除空字符串、null、undefined
      if (value === '' || value === null || value === undefined) {
        delete searchParams[key]
      }
      // 删除空数组
      else if (Array.isArray(value) && value.length === 0) {
        delete searchParams[key]
      }
    })

    const response = await personSearchAPI.exportToExcel(searchParams)
    
    // 处理Blob响应
    const blob = new Blob([response], { 
      type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' 
    })
    const url = window.URL.createObjectURL(blob)
    const link = document.createElement('a')
    link.href = url
    link.download = `人员信息检索结果_${new Date().getTime()}.xlsx`
    document.body.appendChild(link)
    link.click()
    document.body.removeChild(link)
    window.URL.revokeObjectURL(url)
    
    alert('导出成功')
  } catch (error) {
    console.error('导出失败:', error)
    alert('导出失败，请稍后重试')
  } finally {
    exporting.value = false
  }
}

// 获取字段标签
const getFieldLabel = (key) => {
  // 先从 fieldGroups 中查找
  for (const group of fieldGroups) {
    const field = group.fields.find(f => f.key === key)
    if (field) {
      return field.label
    }
  }
  
  // 完整的字段标签映射（包括系统字段和业务字段）
  const fieldLabelMap = {
    // 主表字段
    name: '姓名',
    id_card: '身份证号',
    id_number: '身份证号',
    gender: '性别',
    age: '年龄',
    phone: '联系电话',
    address: '地址',
    household_address: '户籍地址',
    education: '学历',
    marital_status: '婚姻状况',
    political_status: '政治面貌',
    health_status: '健康状况',
    occupation: '职业',
    work_unit: '工作单位',
    birth_date: '出生日期',
    birthdate: '出生日期',
    nationality: '民族',
    household_type: '户籍性质',
    income_level: '收入水平',
    is_resident: '是否常住人口',
    is_migrant: '是否流动人口',
    family_id: '家庭ID',
    village_id: '村庄ID',
    remark: '备注',
    
    // 系统字段
    id: 'ID',
    created_time: '创建时间',
    created_by: '创建人',
    updated_time: '更新时间',
    updated_by: '更新人',
    is_deleted: '是否删除',
    deleted: '是否删除',
    version: '版本',
    
    // 农民信息字段
    farmer_name: '农民姓名',
    farmer_status: '农民状态',
    job_role: '职业角色',
    professional_title: '农业技术职称',
    special_skill: '特殊技能',
    farmer_education: '农民学历',
    
    // 党员信息字段
    party_member_name: '党员姓名',
    party_branch: '所属党支部',
    party_position: '党内职务',
    party_age: '党龄',
    join_type: '入党类型',
    work_status: '工作状态',
    party_group: '党小组',
    party_status: '党员状态',
    
    // 退役军人信息字段
    veteran_name: '退役军人姓名',
    service_type: '服役类型',
    settlement_type: '安置方式',
    has_merit: '是否立功',
    military_branch: '军种',
    military_type: '兵种',
    service_years: '服役年限',
    veteran_employment_status: '就业状态',
    
    // 残疾人士信息字段
    disabled_name: '残疾人士姓名',
    disability_type: '残疾类别',
    disability_level: '残疾等级',
    disabled_attention_level: '关注等级',
    disabled_self_care: '自理能力',
    disabled_employment_status: '就业状况',
    disabled_subsidy_type: '补贴类型',
    
    // 孤寡老人信息字段
    elderly_name: '孤寡老人姓名',
    elderly_self_care: '自理能力',
    elderly_attention_level: '关注等级',
    elderly_health_status: '健康状况',
    medical_insurance: '医疗保险',
    chronic_diseases: '慢性病',
    
    // 留守儿童信息字段
    child_name: '留守儿童姓名',
    school_name: '学校名称',
    grade: '年级',
    child_attention_level: '关注等级',
    guardian_relation: '监护人关系',
    father_name: '父亲姓名',
    mother_name: '母亲姓名',
    
    // 家庭信息字段
    family_name: '家庭户主姓名',
    family_household_type: '户籍性质',
    poverty_status: '贫困状况',
    income_source: '收入来源',
    family_population: '家庭人口',
    annual_income: '年收入',
    land_total_area: '土地面积',
    householder_id_card: '户主身份证号',
    family_phone: '家庭电话',
    family_address: '家庭住址',
    labor_force_count: '劳动力人数',
    farming_population: '务农人口',
    cooperative_id: '合作社ID',
    land_type: '土地类型',
    emergency_contact: '紧急联系人',
    village: '村庄'
  }
  
  // 如果找到映射，返回中文标签；否则返回原始key（但可以美化显示）
  if (fieldLabelMap[key]) {
    return fieldLabelMap[key]
  }
  
  // 如果找不到，尝试将下划线格式转换为中文（最后的后备方案）
  // 例如：updated_time -> 更新时间
  if (key.includes('_')) {
    const parts = key.split('_')
    const chineseParts = parts.map(part => {
      const partMap = {
        updated: '更新',
        created: '创建',
        time: '时间',
        by: '人',
        is: '是否',
        deleted: '删除',
        id: 'ID',
        status: '状态',
        type: '类型',
        name: '名称',
        address: '地址',
        phone: '电话',
        date: '日期'
      }
      return partMap[part] || part
    })
    return chineseParts.join('')
  }
  
  // 最后的后备：返回原始key
  return key
}
</script>

<style scoped>
.information-search {
  font-family: 'Segoe UI', 'PingFang SC', 'Microsoft YaHei', sans-serif;
  color: #333;
  background-color: #f5f7fb;
  min-height: 100vh;
  padding: 1.5rem;
}

.page-header {
  margin-bottom: 2rem;
}

.page-title {
  font-size: 1.5rem;
  font-weight: 600;
  color: #1976d2;
  margin: 0 0 0.5rem 0;
  display: flex;
  align-items: center;
}

.page-subtitle {
  color: #666;
  font-size: 0.875rem;
  margin: 0;
}

.search-section {
  background-color: white;
  border-radius: 8px;
  padding: 2rem;
  margin-bottom: 2rem;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
}

/* 搜索模式切换标签 */
.search-mode-tabs {
  display: flex;
  align-items: center;
  gap: 1rem;
  margin-bottom: 1.5rem;
  padding-bottom: 1rem;
  border-bottom: 2px solid #e0e0e0;
  flex-wrap: wrap;
}

.tab-button {
  padding: 0.75rem 1.5rem;
  border: none;
  border-radius: 8px 8px 0 0;
  font-size: 1rem;
  font-weight: 500;
  cursor: pointer;
  display: flex;
  align-items: center;
  transition: all 0.2s ease;
  background-color: #f5f5f5;
  color: #666;
  border-bottom: 3px solid transparent;
  margin-bottom: -1rem;
}

.tab-button:hover {
  background-color: #e0e0e0;
  color: #333;
}

.tab-button.active {
  background-color: white;
  color: #1976d2;
  border-bottom-color: #1976d2;
  font-weight: 600;
}

.tab-actions {
  margin-left: auto;
  display: flex;
  gap: 0.5rem;
}

/* 快速搜索 */
.quick-search-box {
  margin-top: 1.5rem;
}

.search-input-wrapper {
  display: flex;
  gap: 1rem;
  align-items: center;
}

.search-box {
  display: flex;
  gap: 1rem;
  margin-bottom: 1.5rem;
  flex-wrap: wrap;
}

.search-input {
  flex: 1;
  min-width: 300px;
  padding: 0.75rem 1rem;
  border: 2px solid #e0e0e0;
  border-radius: 8px;
  font-size: 1rem;
  transition: all 0.2s ease;
}

.search-input:focus {
  outline: none;
  border-color: #1976d2;
  box-shadow: 0 0 0 3px rgba(25, 118, 210, 0.1);
}

.search-button,
.advanced-button,
.export-button {
  padding: 0.75rem 1.5rem;
  border: none;
  border-radius: 8px;
  font-size: 1rem;
  font-weight: 500;
  cursor: pointer;
  display: flex;
  align-items: center;
  transition: all 0.2s ease;
  white-space: nowrap;
}

.search-button {
  background-color: #1976d2;
  color: white;
}

.search-button:hover:not(:disabled) {
  background-color: #1565c0;
  transform: translateY(-1px);
  box-shadow: 0 4px 8px rgba(25, 118, 210, 0.2);
}

.search-button:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.advanced-button {
  background-color: #f5f5f5;
  color: #333;
  border: 1px solid #e0e0e0;
}

.advanced-button:hover {
  background-color: #e0e0e0;
}

.export-button {
  background-color: #4caf50;
  color: white;
}

.export-button:hover:not(:disabled) {
  background-color: #45a049;
}

.export-button:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.advanced-filter {
  margin-top: 1.5rem;
}

.advanced-filter-actions {
  display: flex;
  gap: 1rem;
  margin-bottom: 1.5rem;
  padding-bottom: 1.5rem;
  border-bottom: 1px solid #e0e0e0;
}

.filter-section {
  margin-bottom: 2rem;
  padding-bottom: 1.5rem;
  border-bottom: 1px solid #f0f0f0;
}

.filter-section:last-child {
  border-bottom: none;
}

.section-title {
  font-size: 1rem;
  font-weight: 600;
  color: #1976d2;
  margin-bottom: 1rem;
}

.module-checkboxes {
  display: flex;
  flex-wrap: wrap;
  gap: 1rem;
}

.module-checkbox {
  display: flex;
  align-items: center;
  gap: 0.5rem;
  cursor: pointer;
  padding: 0.5rem 1rem;
  border: 1px solid #e0e0e0;
  border-radius: 4px;
  transition: all 0.2s ease;
}

.module-checkbox:hover {
  border-color: #1976d2;
  background-color: #f5f7fb;
}

.module-checkbox input[type="checkbox"] {
  cursor: pointer;
}

.filter-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 1rem;
}

.filter-item {
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
}

.filter-item.full-width {
  grid-column: 1 / -1;
}

.filter-item label {
  font-size: 0.875rem;
  font-weight: 500;
  color: #666;
}

.filter-item input,
.filter-item select {
  padding: 0.5rem;
  border: 1px solid #e0e0e0;
  border-radius: 4px;
  font-size: 0.875rem;
  transition: border-color 0.2s ease;
}

.filter-item input:focus,
.filter-item select:focus {
  outline: none;
  border-color: #1976d2;
}

.age-range {
  display: flex;
  align-items: center;
  gap: 0.5rem;
}

.age-range input {
  flex: 1;
}

.filter-actions {
  display: flex;
  gap: 1rem;
  margin-top: 1.5rem;
  padding-top: 1.5rem;
  border-top: 1px solid #e0e0e0;
}

/* 移除旧的样式，因为操作按钮已移到顶部 */

.btn-primary,
.btn-secondary {
  padding: 0.75rem 1.5rem;
  border: none;
  border-radius: 4px;
  font-size: 0.875rem;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease;
  display: flex;
  align-items: center;
}

.btn-primary {
  background-color: #1976d2;
  color: white;
}

.btn-primary:hover:not(:disabled) {
  background-color: #1565c0;
}

.btn-secondary {
  background-color: #f5f5f5;
  color: #333;
  border: 1px solid #e0e0e0;
}

.btn-secondary:hover {
  background-color: #e0e0e0;
}

.results-section {
  background-color: white;
  border-radius: 8px;
  padding: 2rem;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  border: 1px solid #e0e0e0;
  margin-top: 2rem;
  position: relative;
}

.results-section::before {
  content: '结果操作区域';
  display: block;
  font-size: 0.75rem;
  color: #999;
  margin-bottom: 1rem;
  font-weight: 500;
  text-transform: uppercase;
  letter-spacing: 0.5px;
}

.results-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 1.5rem;
  padding-bottom: 1rem;
  border-bottom: 2px solid #e0e0e0;
  flex-wrap: wrap;
  gap: 1rem;
}

.results-info {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 1rem;
}

.results-title {
  font-size: 1.125rem;
  font-weight: 600;
  color: #333;
  margin: 0;
}

.results-count {
  font-size: 0.875rem;
  color: #666;
}

.results-actions {
  display: flex;
  gap: 0.75rem;
}

.btn-action {
  padding: 0.625rem 1.25rem;
  border: 1px solid #1976d2;
  border-radius: 6px;
  background-color: #1976d2;
  color: white;
  cursor: pointer;
  transition: all 0.2s ease;
  display: flex;
  align-items: center;
  gap: 0.5rem;
  font-size: 0.875rem;
  font-weight: 500;
}

.btn-action:hover:not(:disabled) {
  background-color: #1565c0;
  border-color: #1565c0;
  transform: translateY(-1px);
  box-shadow: 0 2px 4px rgba(25, 118, 210, 0.3);
}

.btn-action:disabled {
  opacity: 0.5;
  cursor: not-allowed;
  transform: none;
  box-shadow: none;
}

.btn-icon {
  padding: 0.5rem 1rem;
  border: 1px solid #e0e0e0;
  border-radius: 4px;
  background-color: white;
  cursor: pointer;
  transition: all 0.2s ease;
  display: flex;
  align-items: center;
  gap: 0.5rem;
  font-size: 0.875rem;
}

.btn-icon:hover:not(:disabled) {
  border-color: #1976d2;
  color: #1976d2;
}

.btn-icon:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.results-table-container {
  overflow-x: auto;
  margin-bottom: 1.5rem;
}

.results-table {
  width: 100%;
  border-collapse: collapse;
  font-size: 0.875rem;
}

.table-header {
  background-color: #f5f7fb;
  padding: 0.75rem;
  text-align: left;
  font-weight: 600;
  color: #333;
  border-bottom: 2px solid #e0e0e0;
  white-space: nowrap;
}

.actions-header {
  text-align: center;
  width: 100px;
}

.table-row {
  border-bottom: 1px solid #f0f0f0;
  transition: background-color 0.2s ease;
}

.table-row:hover {
  background-color: #f9fafb;
}

.table-cell {
  padding: 0.75rem;
  color: #666;
  border-bottom: 1px solid #f0f0f0;
}

.actions-cell {
  text-align: center;
}

.btn-link {
  background: none;
  border: none;
  color: #1976d2;
  cursor: pointer;
  padding: 0.25rem 0.5rem;
  border-radius: 4px;
  transition: all 0.2s ease;
  display: inline-flex;
  align-items: center;
  gap: 0.25rem;
  font-size: 0.875rem;
}

.btn-link:hover {
  background-color: #e3f2fd;
}

.empty-results {
  text-align: center;
  padding: 4rem 2rem;
  color: #999;
}

.empty-text {
  font-size: 1rem;
  margin-top: 1rem;
}

.pagination {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 1rem;
  margin-top: 2rem;
  padding-top: 1.5rem;
  border-top: 1px solid #e0e0e0;
  flex-wrap: wrap;
}

.page-btn {
  padding: 0.5rem 1rem;
  border: 1px solid #e0e0e0;
  border-radius: 4px;
  background-color: white;
  cursor: pointer;
  transition: all 0.2s ease;
  display: flex;
  align-items: center;
  gap: 0.5rem;
}

.page-btn:hover:not(:disabled) {
  border-color: #1976d2;
  color: #1976d2;
}

.page-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.page-info {
  color: #666;
  font-size: 0.875rem;
}

/* 字段选择对话框 */
.field-selector-modal {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
}

.field-selector-content {
  background-color: white;
  border-radius: 8px;
  width: 90%;
  max-width: 800px;
  max-height: 90vh;
  display: flex;
  flex-direction: column;
}

.field-selector-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 1.5rem;
  border-bottom: 1px solid #e0e0e0;
}

.field-selector-header h3 {
  margin: 0;
  font-size: 1.25rem;
  font-weight: 600;
}

.field-selector-body {
  flex: 1;
  overflow-y: auto;
  padding: 1.5rem;
}

.field-group {
  margin-bottom: 2rem;
}

.field-group:last-child {
  margin-bottom: 0;
}

.field-group-title {
  font-size: 1rem;
  font-weight: 600;
  color: #1976d2;
  margin-bottom: 1rem;
  padding-bottom: 0.5rem;
  border-bottom: 1px solid #f0f0f0;
}

.field-checkboxes {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 0.75rem;
}

.field-selector-tip {
  background-color: #e3f2fd;
  border: 1px solid #90caf9;
  border-radius: 6px;
  padding: 0.75rem 1rem;
  margin-bottom: 1.5rem;
  display: flex;
  align-items: center;
  color: #1976d2;
  font-size: 0.875rem;
}

.field-selector-tip i {
  font-size: 1rem;
}

.field-checkbox {
  display: flex;
  align-items: center;
  gap: 0.5rem;
  cursor: pointer;
  padding: 0.5rem;
  border-radius: 4px;
  transition: background-color 0.2s ease;
  position: relative;
}

.field-checkbox:hover {
  background-color: #f5f7fb;
}

.field-checkbox input[type="checkbox"] {
  cursor: pointer;
}

.default-badge {
  display: inline-block;
  background-color: #1976d2;
  color: white;
  font-size: 0.75rem;
  padding: 0.125rem 0.5rem;
  border-radius: 12px;
  margin-left: 0.5rem;
  font-weight: 500;
}

.field-selector-footer {
  display: flex;
  justify-content: flex-end;
  gap: 1rem;
  padding: 1.5rem;
  border-top: 1px solid #e0e0e0;
}

/* 详情对话框 */
.detail-modal {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
}

.detail-content {
  background-color: white;
  border-radius: 8px;
  width: 90%;
  max-width: 1000px;
  max-height: 90vh;
  overflow: hidden;
  display: flex;
  flex-direction: column;
}

.detail-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 1.5rem;
  border-bottom: 1px solid #e0e0e0;
}

.detail-header h3 {
  margin: 0;
  font-size: 1.25rem;
  font-weight: 600;
}

.close-btn {
  background: none;
  border: none;
  font-size: 1.5rem;
  cursor: pointer;
  color: #666;
  padding: 0.25rem;
  display: flex;
  align-items: center;
  justify-content: center;
  width: 32px;
  height: 32px;
  border-radius: 4px;
  transition: all 0.2s ease;
}

.close-btn:hover {
  color: #333;
  background-color: #f5f5f5;
}

.detail-body {
  flex: 1;
  overflow-y: auto;
  padding: 1.5rem;
}

.detail-sections {
  display: flex;
  flex-direction: column;
  gap: 2rem;
}

.detail-section {
  border-bottom: 1px solid #e0e0e0;
  padding-bottom: 1.5rem;
}

.detail-section:last-child {
  border-bottom: none;
}

.section-title {
  font-size: 1rem;
  font-weight: 600;
  color: #1976d2;
  margin-bottom: 1rem;
}

.info-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 1rem;
}

.info-item {
  display: flex;
  gap: 0.5rem;
}

.item-label {
  color: #666;
  font-size: 0.875rem;
  min-width: 100px;
  font-weight: 500;
}

.item-value {
  color: #333;
  font-size: 0.875rem;
}

@media (max-width: 768px) {
  .filter-grid {
    grid-template-columns: 1fr;
  }

  .search-box {
    flex-direction: column;
  }

  .search-input {
    min-width: 100%;
  }

  .info-grid {
    grid-template-columns: 1fr;
  }

  .detail-content,
  .field-selector-content {
    width: 95%;
    max-height: 95vh;
  }

  .results-header {
    flex-direction: column;
    align-items: flex-start;
  }

  .field-checkboxes {
    grid-template-columns: 1fr;
  }
}
</style>

