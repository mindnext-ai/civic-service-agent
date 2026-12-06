<template>
  <div class="government-portal">
    <!-- 头部区域 -->
    <header class="header">
      <div class="container header-container">
        <div class="logo-area">
          <img src="/image/government-emblem.png" alt="政府徽标" class="emblem" />
          <h1 class="site-title">下曲镇人民政府</h1>
        </div>
        <div class="top-nav">
          <ul class="external-links">
            <li><a href="#">中国政府网</a></li>
            <li><a href="#">省政府网</a></li>
            <li><a href="#">市政府网</a></li>
            <li><a href="#">登录</a></li>
          </ul>
        </div>
      </div>
    </header>

    <!-- 主导航栏 -->
    <nav class="main-nav">
      <div class="container">
        <ul class="nav-links">
          <li><a href="#">首页</a></li>
          <li><a href="#">政务公开</a></li>
          <li><a href="#">镇村情况</a></li>
          <li><a href="#">工农服务</a></li>
          <li><a href="#">综合管理</a></li>
          <li><a href="#">乡村振兴</a></li>
        </ul>
      </div>
    </nav>

    <!-- 面包屑导航 -->
    <div class="breadcrumb-container">
      <div class="container">
        <div class="breadcrumb">
          <span>首页</span>
          <span class="separator">></span>
          <span>数据收集</span>
          <span class="separator">></span>
          <span>数据检索</span>
        </div>
        <div class="page-actions">
          <button class="action-btn help-btn">
            <i class="icon-help"></i>
            帮助
          </button>
          <button class="action-btn settings-btn">
            <i class="icon-settings"></i>
            设置
          </button>
        </div>
      </div>
    </div>

    <!-- 主要内容区域 -->
    <main class="main-content">
      <div class="container">
        <div class="search-panel">
          <!-- 搜索类型切换 -->
          <div class="search-type-tabs">
            <button 
              class="tab-btn" 
              :class="{ active: searchType === 'fuzzy' }" 
              @click="switchSearchType('fuzzy')"
            >
              <i class="icon-search"></i> 快速搜索
            </button>
            <button 
              class="tab-btn" 
              :class="{ active: searchType === 'advanced' }" 
              @click="switchSearchType('advanced')"
            >
              <i class="icon-filter"></i> 高级筛选
            </button>
          </div>

          <!-- 模糊搜索表单 - 简化版本放在最上方 -->
          <div class="fuzzy-search" v-if="searchType === 'fuzzy'">
            <div class="filter-row">
              <div class="filter-item fuzzy-search-input">
                <input 
                  type="text" 
                  v-model="fuzzyKeyword" 
                  placeholder="请输入关键词进行模糊查询" 
                  class="filter-input" 
                  @keyup.enter="searchFuzzy"
                />
              </div>
              <div class="filter-item">
                <select v-model="fuzzyFilters.category" class="filter-select">
                  <option value="">所有类别</option>
                  <option v-for="category in tableCategories" :key="category.value" :value="category.value">
                    {{ category.label }}
                  </option>
                </select>
              </div>
              <div class="filter-actions">
                <button class="reset-btn" @click="resetFuzzySearch">
                  <i class="icon-reset"></i>
                  重置
                </button>
                <button class="search-btn" @click="searchFuzzy">
                  <i class="icon-search"></i>
                  搜索
                </button>
              </div>
            </div>
            <div class="fuzzy-search-fields" v-if="fuzzySearchFields.length > 0">
              <div class="field-label">匹配字段:</div>
              <div class="field-tags">
                <div 
                  v-for="field in fuzzySearchFields" 
                  :key="field.value" 
                  class="field-tag"
                  :class="{ selected: selectedFuzzyFields.includes(field.value) }"
                  @click="toggleFuzzyField(field.value)"
                >
                  {{ field.label }}
                </div>
              </div>
            </div>
          </div>

          <!-- 高级搜索筛选表单 -->
          <div class="search-filters" v-if="searchType === 'advanced'">
            <div class="filter-row">
              <div class="filter-item">
                <label>类别</label>
                <select v-model="advancedFilters.category" class="filter-select" @change="handleCategoryChange">
                  <option value="">请选择类别</option>
                  <option v-for="category in tableCategories" :key="category.value" :value="category.value">
                    {{ category.label }}
                  </option>
                </select>
              </div>
              <div class="filter-item">
                <label>村</label>
                <select v-model="advancedFilters.village" class="filter-select">
                  <option value="">请选择村</option>
                  <option v-for="village in villages" :key="village" :value="village">
                    {{ village }}
                  </option>
                </select>
              </div>
              <div class="filter-actions">
                <button class="custom-query-btn" @click="showCustomQueryModal" :disabled="!advancedFilters.category">
                  <i class="icon-plus"></i>
                  自定义查询
                </button>
                <button class="reset-btn" @click="resetAdvancedFilters">
                  <i class="icon-reset"></i>
                  重置
                </button>
                <button class="search-btn" @click="searchAdvanced">
                  <i class="icon-search"></i>
                  搜索
                </button>
              </div>
            </div>
          </div>

          <!-- 活动筛选标签 -->
          <div class="active-filters" v-if="customQueries.length > 0 && searchType === 'advanced'">
            <div class="filter-label">自定义查询条件:</div>
            <div class="filter-tags">
              <div v-for="(query, index) in customQueries" :key="index" class="filter-tag">
                {{ query.field }}: {{ query.value }}
                <span class="remove-tag" @click="removeCustomQuery(index)">×</span>
              </div>
            </div>
          </div>

          <!-- 视图和排序控制 -->
          <div class="view-controls" v-if="currentSearchResults.length > 0">
            <button class="view-btn" :class="{ active: viewMode === 'list' }" @click="viewMode = 'list'">
              <i class="icon-list"></i>
              列表视图
            </button>
            <button class="view-btn" :class="{ active: viewMode === 'sort' }" @click="viewMode = 'sort'">
              <i class="icon-sort"></i>
              排序
            </button>
          </div>

          <!-- 字段选择控制 - 可折叠 -->
          <div class="field-selection-container" v-if="currentCategory && currentSearchResults.length > 0">
            <div class="field-selection-header" @click="toggleFieldSelectionPanel">
              <div class="field-selection-title-area">
                <span class="field-selection-title">选择显示字段</span>
                <span class="selected-fields-count">(已选 {{ currentSelectedFields.length }} 项)</span>
              </div>
              <div class="field-selection-actions">
                <button class="field-selection-toggle" @click.stop="toggleAllFields">
                  {{ allFieldsSelected ? '取消全选' : '全选' }}
                </button>
                <i :class="['collapse-icon', showFieldSelection ? 'icon-collapse' : 'icon-expand']"></i>
              </div>
            </div>
            <div class="field-selection-content" v-show="showFieldSelection">
              <div v-for="field in currentAvailableFields" :key="field.value" class="field-checkbox">
                <input 
                  type="checkbox" 
                  :id="'field-' + field.value" 
                  :value="field.value" 
                  v-model="currentSelectedFields"
                  :disabled="field.required"
                />
                <label :for="'field-' + field.value">{{ field.label }}</label>
              </div>
            </div>
          </div>

          <!-- 无数据提示 -->
          <div class="no-data-message" v-if="noDataFound">
            <p>没有找到符合条件的数据</p>
            <button class="reset-search-btn" @click="resetAllSearch">重置搜索条件</button>
          </div>

          <!-- 数据表格 -->
          <div class="data-table" v-else-if="currentSearchResults.length > 0">
            <table>
              <thead>
                <tr>
                  <th v-for="column in visibleColumns" :key="column.value" 
                      :class="{ sortable: column.sortable, highlight: highlightedColumns.includes(column.value) }" 
                      @click="column.sortable ? sortTable(column.value) : null">
                    {{ column.label }}
                    <i v-if="column.sortable" :class="['sort-icon', sortField === column.value ? (sortDirection === 'asc' ? 'icon-sort-asc' : 'icon-sort-desc') : '']"></i>
                  </th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="(item, index) in paginatedData" :key="index">
                  <td v-for="column in visibleColumns" :key="column.value"
                      :class="{ highlight: isHighlightedCell(item, column.value) }">
                    <span v-if="column.type === 'boolean'">
                      {{ item[column.value] === 1 ? '是' : item[column.value] === 0 ? '否' : '' }}
                    </span>
                    <span v-else-if="column.type === 'date' && item[column.value]">
                      {{ formatDate(item[column.value]) }}
                    </span>
                    <span v-else>{{ formatValue(item[column.value]) }}</span>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>

          <!-- 分页控制 -->
          <div class="pagination" v-if="!noDataFound && currentSearchResults.length > 0">
            <div class="page-info">
              显示 {{ (pagination.currentPage - 1) * pagination.pageSize + 1 }} - 
              {{ Math.min(pagination.currentPage * pagination.pageSize, pagination.totalItems) }} 
              条，共 {{ pagination.totalItems }} 条
            </div>
            <div class="page-size">
              每页显示：
              <select v-model="pagination.pageSize" @change="handlePageSizeChange">
                <option value="10">10</option>
                <option value="20">20</option>
                <option value="50">50</option>
                <option value="100">100</option>
              </select>
              条
            </div>
            <div class="page-controls">
              <button class="page-btn first" :disabled="pagination.currentPage === 1" @click="goToPage(1)">
                <i class="icon-first-page"></i>
              </button>
              <button class="page-btn prev" :disabled="pagination.currentPage === 1" @click="goToPage(pagination.currentPage - 1)">
                <i class="icon-chevron-left"></i>
              </button>
              <button 
                v-for="page in displayedPages" 
                :key="page" 
                class="page-btn" 
                :class="{ active: pagination.currentPage === page }"
                @click="goToPage(page)"
              >
                {{ page }}
              </button>
              <button class="page-btn next" :disabled="pagination.currentPage === pagination.totalPages" @click="goToPage(pagination.currentPage + 1)">
                <i class="icon-chevron-right"></i>
              </button>
              <button class="page-btn last" :disabled="pagination.currentPage === pagination.totalPages" @click="goToPage(pagination.totalPages)">
                <i class="icon-last-page"></i>
              </button>
            </div>
          </div>
        </div>
      </div>
    </main>

    <!-- 自定义查询模态框 -->
    <div class="modal-overlay" v-if="showModal" @click="closeModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3>自定义查询</h3>
          <button class="close-btn" @click="closeModal">×</button>
        </div>
        <div class="modal-body">
          <div class="modal-row">
            <div class="modal-column">
              <label>字段</label>
              <select v-model="customQuery.field" class="modal-select">
                <option value="">请选择字段</option>
                <option v-for="field in currentAvailableFields" :key="field.value" :value="field.value">
                  {{ field.label }}
                </option>
              </select>
            </div>
            <div class="modal-column">
              <label>值</label>
              <input type="text" v-model="customQuery.value" placeholder="请输入查询值" class="modal-input" @keyup.enter="addCustomQuery" />
            </div>
          </div>
        </div>
        <div class="modal-footer">
          <button class="cancel-btn" @click="closeModal">取消</button>
          <button class="confirm-btn" @click="addCustomQuery" :disabled="!customQuery.field || !customQuery.value">确定</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted, watch } from 'vue';

// 搜索类型（模糊搜索或高级筛选）
const searchType = ref('fuzzy'); // 默认为模糊搜索，更加便捷

// 视图模式
const viewMode = ref('list');

// 表格类别数据
const tableCategories = ref([
  { value: 'people', label: '居民' },
  { value: 'houses', label: '房屋' },
  { value: 'cars', label: '车' },
  { value: 'land', label: '土地' }
]);

// 村庄数据
const villages = ref([
  "刘胡兰村", "保贤村", "保贤庄村", "贯家堡村", "邢家堡村", 
  "云周村", "南胡村", "王家堡村", "赵村", "城子村", 
  "大象村", "北贤村", "东堡村", "索家堡村", "上曲村", 
  "上段村", "水寨村", "伯鱼村", "段城村", "门世村", 
  "新堡村", "炮守堡村"
]);

// 各表字段数据
const tableFields = reactive({
  people: [
    { value: 'id', label: '主键ID', sortable: true, type: 'number', required: true },
    { value: 'huHao', label: '户号外键', sortable: true, type: 'string' },
    { value: 'xingMing', label: '姓名', sortable: true, type: 'string', required: true },
    { value: 'yuHuZhuGuanXi', label: '与户主关系', sortable: false, type: 'string' },
    { value: 'cengYongMing', label: '曾用名', sortable: false, type: 'string' },
    { value: 'xingBie', label: '性别', sortable: false, type: 'string' },
    { value: 'chuShengDi', label: '出生地', sortable: false, type: 'string' },
    { value: 'minZu', label: '民族', sortable: false, type: 'string' },
    { value: 'jiGuan', label: '籍贯', sortable: false, type: 'string' },
    { value: 'qiTaDiZhi', label: '本市县其他地址', sortable: false, type: 'string' },
    { value: 'zongJiaoXinYang', label: '宗教信仰', sortable: false, type: 'string' },
    { value: 'shenFenZheng', label: '身份证号码', sortable: true, type: 'string' },
    { value: 'shenGao', label: '身高', sortable: true, type: 'string' },
    { value: 'xueXing', label: '血型', sortable: false, type: 'string' },
    { value: 'wenHuaChengDu', label: '文化程度', sortable: false, type: 'string' },
    { value: 'hunYinType', label: '婚姻状况', sortable: false, type: 'string' },
    { value: 'bingLiZhuangKuang', label: '兵役状况', sortable: false, type: 'string' },
    { value: 'fuWuChuSuo', label: '服务场所', sortable: false, type: 'string' },
    { value: 'zhiYe', label: '职业', sortable: false, type: 'string' },
    { value: 'zhuZhi', label: '住址', sortable: false, type: 'string' },
    { value: 'qianBenDi', label: '何时何因迁入本址', sortable: false, type: 'string' },
    { value: 'qianBenZhi', label: '何时何因迁入本市（县）', sortable: false, type: 'string' },
    { value: 'geRenId', label: '户口本个人ID', sortable: true, type: 'string' },
    { value: 'isDangDaiBiao', label: '是否党员代表', sortable: false, type: 'boolean' },
    { value: 'isCunMinDaiBiao', label: '是否村民代表', sortable: false, type: 'boolean' },
    { value: 'isDaoDeMoFan', label: '是否道德模范', sortable: false, type: 'boolean' },
    { value: 'isHongShiZiHui', label: '是否红十字会成员', sortable: false, type: 'boolean' },
    { value: 'isCunMinYiShiHui', label: '是否村民议事会成员', sortable: false, type: 'boolean' },
    { value: 'isJingJiZuZhi', label: '是否经济组织成员', sortable: false, type: 'boolean' },
    { value: 'isGongHuiHuiYuan', label: '是否工会会员', sortable: false, type: 'boolean' },
    { value: 'isCaoGenZuZhi', label: '是否草根组织成员', sortable: false, type: 'boolean' },
    { value: 'isCunWei', label: '是否村委', sortable: false, type: 'boolean' },
    { value: 'isCunAnQuanYuan', label: '是否村安全员', sortable: false, type: 'boolean' },
    { value: 'isZhiAnYuan', label: '是否治安员', sortable: false, type: 'boolean' },
    { value: 'isBaoWeiYuan', label: '是否保卫员', sortable: false, type: 'boolean' },
    { value: 'isJiWeiWeiYuan', label: '是否纪委委员', sortable: false, type: 'boolean' },
    { value: 'isTuanShuJi', label: '是否团支书', sortable: false, type: 'boolean' },
    { value: 'isFuLianWeiYuan', label: '是否妇联委员', sortable: false, type: 'boolean' },
    { value: 'biLi', label: '养老报销比例', sortable: true, type: 'string' },
    { value: 'sheBaortQi', label: '社保缴纳日期', sortable: true, type: 'date' },
    { value: 'isJiaoNaSheBao', label: '是否缴纳社保', sortable: false, type: 'boolean' },
    { value: 'yiBaortQi', label: '医保缴纳日期', sortable: true, type: 'date' },
    { value: 'isJiaoNaYiBao', label: '是否缴纳医保', sortable: false, type: 'boolean' },
    { value: 'xinFangTime', label: '信访时间', sortable: true, type: 'date' },
    { value: 'xinFangInfo', label: '信访内容', sortable: false, type: 'string' },
    { value: 'anJianInfo', label: '其他民事案件信息', sortable: false, type: 'string' },
    { value: 'isXiDu', label: '是否吸毒', sortable: false, type: 'boolean' },
    { value: 'isDanQin', label: '是否单亲', sortable: false, type: 'boolean' },
    { value: 'num', label: '兄弟姐妹数量', sortable: true, type: 'number' },
    { value: 'isGuGua', label: '是否孤寡', sortable: false, type: 'boolean' },
    { value: 'yunJianQingKuang', label: '孕检情况', sortable: false, type: 'string' },
    { value: 'isFuNvShaiCha', label: '是否妇女筛查', sortable: false, type: 'boolean' },
    { value: 'jiuZaijiuJiType', label: '救灾救济种类', sortable: false, type: 'string' },
    { value: 'isXiangShou', label: '享受情况', sortable: false, type: 'boolean' },
    { value: 'guanLiDuiXiangType', label: '管理对象类型', sortable: false, type: 'string' },
    { value: 'kaiShiTime', label: '开始时间', sortable: true, type: 'date' },
    { value: 'jieShuTime', label: '结束时间', sortable: true, type: 'date' },
    { value: 'teShuQunTiType', label: '特殊群体类型', sortable: false, type: 'string' },
    { value: 'zhenXinInfo', label: '征信信息', sortable: false, type: 'string' },
    { value: 'shengDay', label: '出生日期', sortable: true, type: 'date' }
  ],
  houses: [
    { value: 'id', label: '主键ID', sortable: true, type: 'number', required: true },
    { value: 'address', label: '地址', sortable: true, type: 'string', required: true },
    { value: 'area', label: '面积', sortable: true, type: 'number' },
    { value: 'owner', label: '所有人', sortable: true, type: 'string' },
    { value: 'buildYear', label: '建造年份', sortable: true, type: 'number' }
  ],
  cars: [
    { value: 'id', label: '主键ID', sortable: true, type: 'number', required: true },
    { value: 'brand', label: '品牌', sortable: true, type: 'string', required: true },
    { value: 'model', label: '型号', sortable: true, type: 'string' },
    { value: 'plateNumber', label: '车牌号', sortable: true, type: 'string', required: true },
    { value: 'owner', label: '所有人', sortable: true, type: 'string' }
  ],
  land: [
    { value: 'id', label: '主键ID', sortable: true, type: 'number', required: true },
    { value: 'location', label: '位置', sortable: true, type: 'string', required: true },
    { value: 'area', label: '面积', sortable: true, type: 'number' },
    { value: 'type', label: '类型', sortable: true, type: 'string' },
    { value: 'owner', label: '所有人', sortable: true, type: 'string' }
  ]
});

// 默认字段配置
const defaultFields = {
  people: ['id', 'xingMing', 'xingBie', 'shenFenZheng', 'zhuZhi'],
  houses: ['id', 'address', 'area', 'owner'],
  cars: ['id', 'brand', 'plateNumber', 'owner'],
  land: ['id', 'location', 'area', 'owner']
};

// 高级筛选条件
const advancedFilters = reactive({
  category: '',
  village: ''
});

// 模糊搜索条件
const fuzzyFilters = reactive({
  category: '',
});

// 模糊搜索关键词
const fuzzyKeyword = ref('');

// 模糊搜索匹配的字段
const fuzzySearchFields = ref([]);
const selectedFuzzyFields = ref([]);
const highlightedColumns = ref([]);

// 自定义查询
const customQueries = ref([]);
const customQuery = reactive({
  field: '',
  value: ''
});

// 模态框显示状态
const showModal = ref(false);

// 字段选择面板显示状态
const showFieldSelection = ref(false);

// 无数据标志
const noDataFound = ref(false);

// 搜索结果数据
const fuzzySearchResults = ref([]);
const advancedSearchResults = ref([]);

// 字段选择 - 分别为两种搜索模式保存
const fuzzySelectedFields = ref([]);
const advancedSelectedFields = ref([]);

// 排序字段和方向
const sortField = ref('');
const sortDirection = ref('desc'); // 'asc' 或 'desc'

// 分页设置
const pagination = reactive({
  currentPage: 1,
  pageSize: 10,
  totalItems: 0,
  totalPages: 0
});

// 获取当前搜索类型的数据
const currentSearchResults = computed(() => {
  return searchType.value === 'fuzzy' ? fuzzySearchResults.value : advancedSearchResults.value;
});

// 获取当前类别
const currentCategory = computed(() => {
  return searchType.value === 'fuzzy' ? fuzzyFilters.category : advancedFilters.category;
});

// 获取当前可用字段
const currentAvailableFields = computed(() => {
  if (!currentCategory.value) return [];
  return tableFields[currentCategory.value] || [];
});

// 获取当前选择的字段
const currentSelectedFields = computed({
  get: () => {
    return searchType.value === 'fuzzy' ? fuzzySelectedFields.value : advancedSelectedFields.value;
  },
  set: (value) => {
    if (searchType.value === 'fuzzy') {
      fuzzySelectedFields.value = value;
    } else {
      advancedSelectedFields.value = value;
    }
  }
});

// 全选状态
const allFieldsSelected = computed(() => {
  if (currentAvailableFields.value.length === 0) return false;
  return currentSelectedFields.value.length === currentAvailableFields.value.length;
});

// 可见列（根据选择的字段动态变化）
const visibleColumns = computed(() => {
  if (!currentCategory.value) return [];
  
  // 如果没有选择字段，则显示默认字段
  if (currentSelectedFields.value.length === 0) {
    const defaultCategoryFields = defaultFields[currentCategory.value] || [];
    return currentAvailableFields.value.filter(field => 
      defaultCategoryFields.includes(field.value) || field.required
    );
  }
  
  // 否则显示选择的字段
  let columns = currentAvailableFields.value.filter(field => 
    currentSelectedFields.value.includes(field.value)
  );

  // 确保必填字段始终显示
  const requiredFields = currentAvailableFields.value
    .filter(field => field.required)
    .map(field => field.value);

  // 添加任何缺失的必填字段
  requiredFields.forEach(requiredField => {
    if (!columns.some(col => col.value === requiredField)) {
      const fieldDef = currentAvailableFields.value.find(f => f.value === requiredField);
      if (fieldDef) {
        columns.push(fieldDef);
      }
    }
  });

  return columns;
});

// 计算显示的页码
const displayedPages = computed(() => {
  const pages = [];
  const totalPages = pagination.totalPages;
  const currentPage = pagination.currentPage;
  
  // 更复杂的分页逻辑，显示当前页附近的页码
  let startPage = Math.max(1, currentPage - 2);
  let endPage = Math.min(totalPages, currentPage + 2);
  
  // 确保显示至少5个页码（如果有足够的页）
  if (endPage - startPage + 1 < 5) {
    if (startPage === 1) {
      endPage = Math.min(5, totalPages);
    } else if (endPage === totalPages) {
      startPage = Math.max(1, totalPages - 4);
    }
  }
  
  for (let i = startPage; i <= endPage; i++) {
    pages.push(i);
  }

  return pages;
});

// 分页数据
const paginatedData = computed(() => {
  const start = (pagination.currentPage - 1) * pagination.pageSize;
  const end = start + pagination.pageSize;

  // 应用排序
  let sortedData = [...currentSearchResults.value];
  if (sortField.value) {
    sortedData.sort((a, b) => {
      let aValue = a[sortField.value];
      let bValue = b[sortField.value];
      
      // 处理不同类型的排序
      if (typeof aValue === 'string' && typeof bValue === 'string') {
        return sortDirection.value === 'asc' 
          ? aValue.localeCompare(bValue) 
          : bValue.localeCompare(aValue);
      } else {
        return sortDirection.value === 'asc' 
          ? (aValue - bValue) 
          : (bValue - aValue);
      }
    });
  }

  // 返回当前页的数据
  return sortedData.slice(start, end);
});

// 增强日期格式化函数
const formatDate = (dateString) => {
  if (!dateString) return '';

  try {
    // 尝试直接解析
    let date = new Date(dateString);
    
    // 如果无效，尝试其他格式
    if (isNaN(date.getTime())) {
      // 尝试解析 yyyy-MM-dd 格式
      const parts = dateString.split('-');
      if (parts.length === 3) {
        date = new Date(parseInt(parts[0]), parseInt(parts[1]) - 1, parseInt(parts[2]));
      }
    }
    
    // 如果仍然无效，返回原始值
    if (isNaN(date.getTime())) return dateString;
    
    // 使用中文本地化格式
    return date.toLocaleDateString('zh-CN');
  } catch (error) {
    console.error('日期格式化错误:', error);
    return dateString;
  }
};

// 值格式化函数
const formatValue = (value) => {
  if (value === null || value === undefined) return '';
  return value;
};

// 切换搜索类型
const switchSearchType = (type) => {
  if (searchType.value === type) return;
  
  searchType.value = type;
  
  // 重置分页
  pagination.currentPage = 1;
  
  // 更新分页信息
  if (type === 'fuzzy') {
    pagination.totalItems = fuzzySearchResults.value.length;
  } else {
    pagination.totalItems = advancedSearchResults.value.length;
  }
  
  pagination.totalPages = Math.ceil(pagination.totalItems / pagination.pageSize);
  
  // 更新无数据标志
  noDataFound.value = currentSearchResults.value.length === 0;
};

// 检查单元格是否应该高亮显示
const isHighlightedCell = (item, columnKey) => {
  if (searchType.value !== 'fuzzy' || !fuzzyKeyword.value) return false;
  
  const value = item[columnKey];
  if (value === null || value === undefined) return false;
  
  const stringValue = String(value).toLowerCase();
  const keyword = fuzzyKeyword.value.toLowerCase();
  
  return stringValue.includes(keyword);
};

// 切换模糊搜索字段选择
const toggleFuzzyField = (fieldValue) => {
  const index = selectedFuzzyFields.value.indexOf(fieldValue);
  if (index === -1) {
    selectedFuzzyFields.value.push(fieldValue);
  } else {
    selectedFuzzyFields.value.splice(index, 1);
  }
  
  // 如果有选择的字段，则更新高亮列
  highlightedColumns.value = [...selectedFuzzyFields.value];
  
  // 如果没有选择的字段，则高亮所有匹配的列
  if (selectedFuzzyFields.value.length === 0) {
    highlightedColumns.value = fuzzySearchFields.value.map(field => field.value);
  }
  
  // 重新执行搜索
  if (fuzzyKeyword.value) {
    searchFuzzy();
  }
};

// 监听模糊搜索类别变化
watch(() => fuzzyFilters.category, (newCategory) => {
  if (newCategory) {
    // 设置默认选择的字段
    const requiredFields = tableFields[newCategory]
      .filter(field => field.required)
      .map(field => field.value);
    
    // 合并必填字段和默认字段
    const defaultCategoryFields = defaultFields[newCategory] || [];
    fuzzySelectedFields.value = [...new Set([...requiredFields, ...defaultCategoryFields])];
    
    // 如果有关键词，自动执行搜索
    if (fuzzyKeyword.value) {
      searchFuzzy();
    }
  } else {
    fuzzySelectedFields.value = [];
  }
});

// 监听高级搜索类别变化
watch(() => advancedFilters.category, (newCategory) => {
  if (newCategory) {
    // 设置默认选择的字段
    const requiredFields = tableFields[newCategory]
      .filter(field => field.required)
      .map(field => field.value);
    
    // 合并必填字段和默认字段
    const defaultCategoryFields = defaultFields[newCategory] || [];
    advancedSelectedFields.value = [...new Set([...requiredFields, ...defaultCategoryFields])];
    
    customQueries.value = []; // 切换类别时清空自定义查询
    showFieldSelection.value = false; // 默认折叠字段选择面板
  } else {
    advancedSelectedFields.value = [];
  }
});

// 处理高级搜索类别变化
const handleCategoryChange = () => {
  // 清空自定义查询
  customQueries.value = [];
  
  // 重置表格数据
  advancedSearchResults.value = [];
  
  // 如果当前是高级搜索模式，更新无数据标志
  if (searchType.value === 'advanced') {
    noDataFound.value = false;
  }
};

// 切换字段选择面板显示状态
const toggleFieldSelectionPanel = () => {
  showFieldSelection.value = !showFieldSelection.value;
};

// 全选/取消全选字段
const toggleAllFields = () => {
  if (allFieldsSelected.value) {
    // 取消全选，只保留默认字段
    const defaultCategoryFields = defaultFields[currentCategory.value] || [];
    const requiredFields = currentAvailableFields.value
      .filter(field => field.required)
      .map(field => field.value);
    
    currentSelectedFields.value = [...new Set([...requiredFields, ...defaultCategoryFields])];
  } else {
    // 全选
    currentSelectedFields.value = currentAvailableFields.value.map(field => field.value);
  }
};

// 创建实体对象
const createEntityObject = (category) => {
  switch (category) {
    case 'people':
      return {
        id: null,
        huHao: null,
        xingMing: null,
        yuHuZhuGuanXi: null,
        cengYongMing: null,
        xingBie: null,
        chuShengDi: null,
        minZu: null,
        jiGuan: null,
        shengDay: null,
        qiTaDiZhi: null,
        zongJiaoXinYang: null,
        shenFenZheng: null,
        shenGao: null,
        xueXing: null,
        wenHuaChengDu: null,
        hunYinType: null,
        bingLiZhuangKuang: null,
        fuWuChuSuo: null,
        zhiYe: null,
        zhuZhi: null,
        qianBenDi: null,
        qianBenZhi: null,
        geRenId: null,
        isDangDaiBiao: null,
        isCunMinDaiBiao: null,
        isDaoDeMoFan: null,
        isHongShiZiHui: null,
        isCunMinYiShiHui: null,
        isJingJiZuZhi: null,
        isGongHuiHuiYuan: null,
        isCaoGenZuZhi: null,
        isCunWei: null,
        isCunAnQuanYuan: null,
        isZhiAnYuan: null,
        isBaoWeiYuan: null,
        isJiWeiWeiYuan: null,
        isTuanShuJi: null,
        isFuLianWeiYuan: null,
        biLi: null,
        sheBaortQi: null,
        isJiaoNaSheBao: null,
        yiBaortQi: null,
        isJiaoNaYiBao: null,
        xinFangTime: null,
        xinFangInfo: null,
        anJianInfo: null,
        isXiDu: null,
        isDanQin: null,
        num: null,
        isGuGua: null,
        yunJianQingKuang: null,
        isFuNvShaiCha: null,
        jiuZaijiuJiType: null,
        isXiangShou: null,
        guanLiDuiXiangType: null,
        kaiShiTime: null,
        jieShuTime: null,
        teShuQunTiType: null,
        zhenXinInfo: null
      };
    case 'houses':
      return {
        id: null,
        address: null,
        area: null,
        owner: null,
        buildYear: null
      };
    case 'cars':
      return {
        id: null,
        brand: null,
        model: null,
        plateNumber: null,
        owner: null
      };
    case 'land':
      return {
        id: null,
        location: null,
        area: null,
        type: null,
        owner: null
      };
    default:
      return {};
  }
};

// 后端API调用 - 获取数据
const fetchData = async (params) => {
  try {
    let url, requestData;
    
    // 根据类别选择不同的API端点
    if (params.type === 'advanced') {
      const category = advancedFilters.category;
      
      switch (category) {
        case 'people':
          url = '/api/select/person';
          break;
        case 'houses':
          url = '/api/select/horse';
          break;
        case 'cars':
          url = '/api/select/car';
          break;
        case 'land':
          url = '/api/select/land';
          break;
        default:
          console.error('未知类别:', category);
          return;
      }
      
      // 创建实体对象
      const entityObject = createEntityObject(category);
      
      // 填充自定义查询条件
      customQueries.value.forEach(query => {
        entityObject[query.fieldValue] = query.value;
      });
      
      // 添加村庄筛选条件
      if (advancedFilters.village) {
        if (category === 'people') {
          entityObject.chuShengDi = advancedFilters.village;
        } else if (category === 'houses' || category === 'land') {
          entityObject.address = advancedFilters.village;
        }
      }
      
      requestData = entityObject;
    } else {
      // 模糊搜索
      url = '/api/select/all';
      requestData = {
        keyword: fuzzyKeyword.value,
        category: fuzzyFilters.category || 'people', // 默认搜索人
        fields: selectedFuzzyFields.value.length > 0 ? selectedFuzzyFields.value : undefined
      };
    }
    
    console.log('发送请求:', url, requestData);
    
    const response = await fetch(url, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(requestData)
    });
    
    if (!response.ok) {
      throw new Error(`HTTP error! status: ${response.status}`);
    }
    
    const data = await response.json();
    console.log('接收响应:', data);
    
    if (data && data.code === 1 && Array.isArray(data.data) && data.data.length > 0) {
      // 根据搜索类型更新对应的结果
      if (params.type === 'fuzzy') {
        fuzzySearchResults.value = data.data;
        
        // 分析匹配的字段
        if (fuzzyKeyword.value) {
          analyzeFuzzySearchResults(data.data);
        }
      } else {
        advancedSearchResults.value = data.data;
      }
      
      // 更新分页信息
      pagination.totalItems = data.data.length;
      pagination.totalPages = Math.ceil(pagination.totalItems / pagination.pageSize);
      pagination.currentPage = 1; // 重置到第一页
      
      // 更新无数据标志
      noDataFound.value = false;
    } else {
      // 根据搜索类型清空对应的结果
      if (params.type === 'fuzzy') {
        fuzzySearchResults.value = [];
        fuzzySearchFields.value = [];
        selectedFuzzyFields.value = [];
        highlightedColumns.value = [];
      } else {
        advancedSearchResults.value = [];
      }
      
      // 更新无数据标志
      noDataFound.value = true;
      
      // 重置分页信息
      pagination.totalItems = 0;
      pagination.totalPages = 0;
    }
  } catch (error) {
    console.error('获取数据失败:', error);
    
    // 根据搜索类型清空对应的结果
    if (params.type === 'fuzzy') {
      fuzzySearchResults.value = [];
      fuzzySearchFields.value = [];
      selectedFuzzyFields.value = [];
      highlightedColumns.value = [];
    } else {
      advancedSearchResults.value = [];
    }
    
    // 更新无数据标志
    noDataFound.value = true;
    
    // 重置分页信息
    pagination.totalItems = 0;
    pagination.totalPages = 0;
  }
};

// 分析模糊搜索结果，找出匹配的字段
const analyzeFuzzySearchResults = (data) => {
  if (!fuzzyKeyword.value || !data.length || !fuzzyFilters.category) return;
  
  const keyword = fuzzyKeyword.value.toLowerCase();
  const matchedFields = new Set();
  
  // 遍历所有数据项
  data.forEach(item => {
    // 遍历每个数据项的所有字段
    Object.entries(item).forEach(([key, value]) => {
      if (value === null || value === undefined) return;
      
      const stringValue = String(value).toLowerCase();
      if (stringValue.includes(keyword)) {
        matchedFields.add(key);
      }
    });
  });
  
  // 转换为字段对象数组
  const fields = Array.from(matchedFields)
    .map(fieldKey => {
      const fieldDef = tableFields[fuzzyFilters.category].find(f => f.value === fieldKey);
      return fieldDef || { value: fieldKey, label: fieldKey };
    })
    .sort((a, b) => a.label.localeCompare(b.label));
  
  fuzzySearchFields.value = fields;
  
  // 默认选中所有匹配的字段
  selectedFuzzyFields.value = fields.map(f => f.value);
  
  // 更新高亮列
  highlightedColumns.value = selectedFuzzyFields.value;
};

// 高级搜索
const searchAdvanced = () => {
  if (!advancedFilters.category) {
    alert('请先选择类别');
    return;
  }
  
  pagination.currentPage = 1; // 重置到第一页
  const params = {
    type: 'advanced',
    category: advancedFilters.category,
    customQueries: customQueries.value,
    page: pagination.currentPage,
    pageSize: pagination.pageSize,
    sortField: sortField.value,
    sortDirection: sortDirection.value
  };

  // 添加村庄过滤条件
  if (advancedFilters.village) {
    params.village = advancedFilters.village;
  }

  fetchData(params);
};

// 模糊搜索
const searchFuzzy = () => {
  if (!fuzzyKeyword.value) {
    alert('请输入关键词');
    return;
  }
  
  pagination.currentPage = 1; // 重置到第一页
  const params = {
    type: 'fuzzy',
    keyword: fuzzyKeyword.value,
    page: pagination.currentPage,
    pageSize: pagination.pageSize,
    fields: selectedFuzzyFields.value
  };
  
  fetchData(params);
};

// 重置模糊搜索
const resetFuzzySearch = () => {
  fuzzyKeyword.value = '';
  fuzzyFilters.category = '';
  fuzzySearchFields.value = [];
  selectedFuzzyFields.value = [];
  highlightedColumns.value = [];
  fuzzySearchResults.value = [];
  
  // 如果当前是模糊搜索模式，更新无数据标志
  if (searchType.value === 'fuzzy') {
    noDataFound.value = false;
  }
};

// 重置高级筛选条件
const resetAdvancedFilters = () => {
  advancedFilters.category = '';
  advancedFilters.village = '';
  customQueries.value = [];
  advancedSearchResults.value = [];
  
  // 如果当前是高级搜索模式，更新无数据标志
  if (searchType.value === 'advanced') {
    noDataFound.value = false;
  }
};

// 重置所有搜索条件
const resetAllSearch = () => {
  if (searchType.value === 'fuzzy') {
    resetFuzzySearch();
  } else {
    resetAdvancedFilters();
  }
};

// 表格排序
const sortTable = (field) => {
  if (sortField.value === field) {
    // 如果已经按此字段排序，则切换排序方向
    sortDirection.value = sortDirection.value === 'asc' ? 'desc' : 'asc';
  } else {
    // 否则，设置新的排序字段，默认降序
    sortField.value = field;
    sortDirection.value = 'desc';
  }
};

// 显示自定义查询模态框
const showCustomQueryModal = () => {
  if (!advancedFilters.category) {
    alert('请先选择类别');
    return;
  }
  showModal.value = true;
  customQuery.field = '';
  customQuery.value = '';
};

// 关闭模态框
const closeModal = () => {
  showModal.value = false;
};

// 添加自定义查询
const addCustomQuery = () => {
  if (customQuery.field && customQuery.value) {
    // 找到字段的标签
    const fieldLabel = currentAvailableFields.value.find(f => f.value === customQuery.field)?.label || customQuery.field;
    
    customQueries.value.push({
      field: fieldLabel,
      value: customQuery.value,
      fieldValue: customQuery.field // 保存实际字段值用于API请求
    });
    
    closeModal();
  }
};

// 移除自定义查询
const removeCustomQuery = (index) => {
  customQueries.value.splice(index, 1);
};

// 分页处理
const goToPage = (page) => {
  pagination.currentPage = page;
};

// 每页显示数量变化处理
const handlePageSizeChange = () => {
  pagination.currentPage = 1; // 重置到第一页
  pagination.totalPages = Math.ceil(pagination.totalItems / pagination.pageSize);
};

// 组件挂载时初始化
onMounted(() => {
  // 初始化时不自动搜索，等待用户选择类别
});
</script>

<style scoped>
/* 全局样式 */
.government-portal {
  font-family: "Microsoft YaHei", "SimSun", sans-serif;
  color: #333;
  line-height: 1.5;
  background-color: #f5f5f5;
}

.container {
  width: 100%;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 15px;
}

/* 头部样式 */
.header {
  background-color: #fff;
  padding: 15px 0;
}

.header-container {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.logo-area {
  display: flex;
  align-items: center;
}

.emblem {
  width: 60px;
  height: 60px;
  margin-right: 15px;
}

.site-title {
  color: #d9251c;
  font-size: 28px;
  font-weight: bold;
  margin: 0;
}

.top-nav {
  display: flex;
  align-items: center;
}

.external-links {
  display: flex;
  list-style: none;
  padding: 0;
  margin: 0;
}

.external-links li {
  margin-left: 15px;
}

.external-links a {
  color: #666;
  text-decoration: none;
  font-size: 14px;
}

.external-links a:hover {
  color: #d9251c;
}

/* 主导航栏样式 */
.main-nav {
  background-color: #0e5bae;
  padding: 0;
}

.nav-links {
  display: flex;
  list-style: none;
  padding: 0;
  margin: 0;
}

.nav-links li {
  flex: 1;
  text-align: center;
}

.nav-links a {
  display: block;
  color: #fff;
  text-decoration: none;
  padding: 15px 0;
  font-size: 18px;
  font-weight: bold;
}

.nav-links a:hover {
  background-color: #0a4a8e;
}

/* 面包屑导航 */
.breadcrumb-container {
  background-color: #fff;
  padding: 10px 0;
  border-bottom: 1px solid #e0e0e0;
}

.breadcrumb-container .container {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.breadcrumb {
  font-size: 14px;
  color: #666;
}

.breadcrumb .separator {
  margin: 0 5px;
}

.page-actions {
  display: flex;
  gap: 10px;
}

.action-btn {
  background: none;
  border: none;
  color: #666;
  cursor: pointer;
  display: flex;
  align-items: center;
  font-size: 14px;
}

.action-btn i {
  margin-right: 5px;
}

/* 图标样式 */
.icon-help::before {
  content: "?";
  display: inline-block;
  width: 16px;
  height: 16px;
  line-height: 16px;
  text-align: center;
  border-radius: 50%;
  background-color: #ccc;
  color: #fff;
  margin-right: 5px;
}

.icon-settings::before {
  content: "⚙";
  margin-right: 5px;
}

.icon-plus::before {
  content: "+";
  margin-right: 5px;
}

.icon-list::before {
  content: "≡";
  margin-right: 5px;
}

.icon-sort::before {
  content: "↕";
  margin-right: 5px;
}

.icon-reset::before {
  content: "↺";
  margin-right: 5px;
}

.icon-search::before {
  content: "🔍";
  margin-right: 5px;
  font-size: 12px;
}

.icon-filter::before {
  content: "⚙";
  margin-right: 5px;
}

.icon-chevron-left::before {
  content: "<";
}

.icon-chevron-right::before {
  content: ">";
}

.icon-first-page::before {
  content: "<<";
}

.icon-last-page::before {
  content: ">>";
}

.icon-sort-asc::before {
  content: "↑";
}

.icon-sort-desc::before {
  content: "↓";
}

.icon-collapse::before {
  content: "▲";
}

.icon-expand::before {
  content: "▼";
}

/* 主要内容区域样式 */
.main-content {
  padding: 20px 0;
}

.search-panel {
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  padding: 20px;
}

/* 搜索类型切换 */
.search-type-tabs {
  display: flex;
  margin-bottom: 20px;
  border-bottom: 1px solid #ddd;
}

.tab-btn {
  padding: 10px 20px;
  background: none;
  border: none;
  border-bottom: 3px solid transparent;
  cursor: pointer;
  font-size: 16px;
  color: #666;
  display: flex;
  align-items: center;
  transition: all 0.3s;
}

.tab-btn.active {
  color: #1890ff;
  border-bottom-color: #1890ff;
  font-weight: bold;
}

.tab-btn:hover {
  color: #1890ff;
}

/* 视图控制 */
.view-controls {
  display: flex;
  justify-content: flex-end;
  margin-bottom: 15px;
}

.view-btn {
  background: none;
  border: none;
  padding: 5px 10px;
  cursor: pointer;
  font-size: 14px;
  color: #666;
  display: flex;
  align-items: center;
}

.view-btn.active {
  color: #0e5bae;
  font-weight: bold;
}

/* 搜索筛选表单 */
.search-filters {
  margin-bottom: 15px;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 15px;
  background-color: #f9f9f9;
}

.fuzzy-search {
  margin-bottom: 20px;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 15px;
  background-color: #f9f9f9;
}

.fuzzy-search-input {
  flex: 1;
}

.fuzzy-search-fields {
  display: flex;
  align-items: center;
  margin-top: 10px;
  flex-wrap: wrap;
}

.field-label {
  font-size: 14px;
  color: #666;
  margin-right: 10px;
  margin-bottom: 5px;
}

.field-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.field-tag {
  background-color: #f0f0f0;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 4px 8px;
  font-size: 12px;
  color: #666;
  cursor: pointer;
  transition: all 0.2s;
}

.field-tag:hover {
  background-color: #e6f7ff;
  border-color: #91d5ff;
  color: #1890ff;
}

.field-tag.selected {
  background-color: #e6f7ff;
  border-color: #1890ff;
  color: #1890ff;
}

.filter-row {
  display: flex;
  flex-wrap: wrap;
  gap: 15px;
  align-items: flex-end;
}

.filter-item {
  flex: 1;
  min-width: 200px;
}

.filter-item label {
  display: block;
  margin-bottom: 5px;
  font-size: 14px;
  color: #666;
}

.filter-select,
.filter-input {
  width: 100%;
  height: 36px;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 0 10px;
  font-size: 14px;
}

.filter-input:focus,
.filter-select:focus {
  border-color: #1890ff;
  outline: none;
  box-shadow: 0 0 0 2px rgba(24, 144, 255, 0.2);
}

.filter-actions {
  display: flex;
  gap: 10px;
  align-items: flex-end;
}

.reset-btn,
.search-btn,
.custom-query-btn {
  height: 36px;
  border-radius: 4px;
  padding: 0 15px;
  font-size: 14px;
  cursor: pointer;
  display: flex;
  align-items: center;
  white-space: nowrap;
}

.reset-btn {
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  color: #666;
}

.search-btn {
  background-color: #1890ff;
  border: none;
  color: #fff;
}

.custom-query-btn {
  background-color: #fff;
  border: 1px solid #ddd;
  color: #666;
}

.custom-query-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

/* 字段选择样式 */
.field-selection-container {
  margin-bottom: 20px;
  border: 1px solid #ddd;
  border-radius: 4px;
}

.field-selection-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px;
  cursor: pointer;
  background-color: #f9f9f9;
  border-bottom: 1px solid #ddd;
}

.field-selection-title-area {
  display: flex;
  align-items: center;
}

.field-selection-title {
  font-size: 14px;
  font-weight: bold;
  color: #666;
  margin-right: 5px;
}

.selected-fields-count {
  font-size: 12px;
  color: #999;
}

.field-selection-actions {
  display: flex;
  align-items: center;
  gap: 10px;
}

.field-selection-toggle {
  background: none;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 5px 10px;
  font-size: 12px;
  color: #1890ff;
  cursor: pointer;
}

.field-selection-content {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 10px;
  padding: 15px;
  max-height: 300px;
  overflow-y: auto;
}

.field-checkbox {
  display: flex;
  align-items: center;
  font-size: 14px;
}

.field-checkbox input {
  margin-right: 5px;
}

/* 活动筛选标签 */
.active-filters {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
  flex-wrap: wrap;
}

.filter-label {
  font-size: 14px;
  color: #666;
  margin-right: 10px;
  margin-bottom: 5px;
}

.filter-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.filter-tag {
  background-color: #f0f5ff;
  border: 1px solid #d6e4ff;
  border-radius: 4px;
  padding: 5px 10px;
  font-size: 14px;
  color: #1890ff;
  display: flex;
  align-items: center;
}

.remove-tag {
  margin-left: 5px;
  cursor: pointer;
  font-weight: bold;
}

/* 无数据提示 */
.no-data-message {
  text-align: center;
  padding: 30px;
  color: #999;
  font-size: 16px;
  background-color: #f9f9f9;
  border-radius: 4px;
  margin: 20px 0;
}

.reset-search-btn {
  margin-top: 15px;
  padding: 8px 16px;
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  border-radius: 4px;
  color: #666;
  cursor: pointer;
}

.reset-search-btn:hover {
  background-color: #e6e6e6;
}

/* 数据表格 */
.data-table {
  margin-bottom: 20px;
  overflow-x: auto;
}

table {
  width: 100%;
  border-collapse: collapse;
}

th, td {
  padding: 12px 15px;
  text-align: left;
  border-bottom: 1px solid #eee;
}

th {
  background-color: #fafafa;
  font-weight: bold;
  color: #666;
}

th.highlight,
td.highlight {
  background-color: #e6f7ff;
}

.sortable {
  cursor: pointer;
  position: relative;
}

.sort-icon {
  margin-left: 5px;
}

/* 分页控制 */
.pagination {
  display: flex;
  justify-content: space-between;
  align-items: center;
  flex-wrap: wrap;
  gap: 10px;
}

.page-info {
  font-size: 14px;
  color: #666;
}

.page-size {
  font-size: 14px;
  color: #666;
  display: flex;
  align-items: center;
}

.page-size select {
  margin: 0 5px;
  height: 30px;
  border: 1px solid #ddd;
  border-radius: 4px;
}

.page-controls {
  display: flex;
  gap: 5px;
}

.page-btn {
  min-width: 32px;
  height: 32px;
  border: 1px solid #ddd;
  border-radius: 4px;
  background-color: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
}

.page-btn.active {
  background-color: #1890ff;
  color: #fff;
  border-color: #1890ff;
}

.page-btn:disabled {
  cursor: not-allowed;
  opacity: 0.5;
}

/* 模态框样式 */
.modal-overlay {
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

.modal-container {
  background-color: #fff;
  border-radius: 4px;
  width: 500px;
  max-width: 90%;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 20px;
  border-bottom: 1px solid #eee;
}

.modal-header h3 {
  margin: 0;
  font-size: 18px;
  color: #333;
}

.close-btn {
  background: none;
  border: none;
  font-size: 20px;
  cursor: pointer;
  color: #999;
}

.modal-body {
  padding: 20px;
}

.modal-row {
  display: flex;
  gap: 15px;
}

.modal-column {
  flex: 1;
}

.modal-column label {
  display: block;
  margin-bottom: 5px;
  font-size: 14px;
  color: #666;
}

.modal-select,
.modal-input {
  width: 100%;
  height: 36px;
  border: 1px solid #ddd;
  border-radius: 4px;
  padding: 0 10px;
  font-size: 14px;
}

.modal-footer {
  padding: 15px 20px;
  border-top: 1px solid #eee;
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

.cancel-btn,
.confirm-btn {
  height: 36px;
  border-radius: 4px;
  padding: 0 15px;
  font-size: 14px;
  cursor: pointer;
}

.cancel-btn {
  background-color: #f5f5f5;
  border: 1px solid #ddd;
  color: #666;
}

.confirm-btn {
  background-color: #1890ff;
  border: none;
  color: #fff;
}

.confirm-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

/* 响应式设计 */
@media (max-width: 992px) {
  .filter-row {
    flex-direction: column;
    gap: 10px;
  }

  .filter-item {
    width: 100%;
  }

  .filter-actions {
    width: 100%;
    justify-content: flex-end;
  }

  .pagination {
    flex-direction: column;
    gap: 10px;
    align-items: flex-start;
  }

  .modal-row {
    flex-direction: column;
  }
  
  .field-selection-content {
    grid-template-columns: repeat(auto-fill, minmax(150px, 1fr));
  }
}

/* 移动端适配增强 */
@media (max-width: 768px) {
  .header-container {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .top-nav {
    margin-top: 10px;
    width: 100%;
  }
  
  .external-links {
    width: 100%;
    justify-content: space-between;
  }
  
  .nav-links {
    flex-wrap: wrap;
  }
  
  .nav-links li {
    flex: 0 0 50%;
  }
  
  .breadcrumb-container .container {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .page-actions {
    margin-top: 10px;
  }
  
  .search-type-tabs {
    flex-direction: row;
    overflow-x: auto;
  }
  
  .tab-btn {
    flex: 1;
    text-align: center;
    justify-content: center;
  }
  
  .filter-actions {
    justify-content: space-between;
  }
  
  .page-controls {
    width: 100%;
    justify-content: center;
  }
  
  .page-info, .page-size {
    width: 100%;
    justify-content: center;
    text-align: center;
  }
}

/* 平板适配增强 */
@media (min-width: 769px) and (max-width: 1024px) {
  .container {
    padding: 0 10px;
  }
  
  .field-selection-content {
    grid-template-columns: repeat(auto-fill, minmax(180px, 1fr));
  }
  
  .pagination {
    flex-wrap: wrap;
    justify-content: center;
  }
  
  .page-info {
    width: 100%;
    text-align: center;
    margin-bottom: 10px;
  }
}

/* 高分辨率屏幕适配 */
@media (min-width: 1921px) {
  .container {
    max-width: 1600px;
  }
  
  .field-selection-content {
    grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  }
}

/* 打印样式 */
@media print {
  .header, .main-nav, .breadcrumb-container, 
  .search-type-tabs, .fuzzy-search, .search-filters,
  .view-controls, .field-selection-container, .pagination {
    display: none;
  }
  
  .data-table {
    overflow: visible;
  }
  
  .container {
    max-width: 100%;
    padding: 0;
  }
  
  .search-panel {
    box-shadow: none;
    padding: 0;
  }
}
</style>