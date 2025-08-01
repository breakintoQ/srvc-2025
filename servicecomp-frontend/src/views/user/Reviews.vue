<template>
  <div class="reviews-container">
    <el-card class="box-card">
      <template #header>
        <div class="card-header">
          <span>待评价订单</span>
          <div class="header-operations">
            <el-input
              v-model="searchQuery"
              placeholder="搜索订单号"
              class="search-input"
              clearable
              @clear="handleSearch"
              @keyup.enter="handleSearch"
            >
              <template #prefix>
                <el-icon><Search /></el-icon>
              </template>
            </el-input>
          </div>
        </div>
      </template>

      <el-table :data="orderItems" style="width: 100%" v-loading="loading">
        <el-table-column prop="orderNo" label="订单号" width="180" />
        <el-table-column prop="createTime" label="下单时间" width="180">
          <template #default="scope">
            {{ formatDate(scope.row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column prop="dishName" label="菜品名称" />
        <el-table-column prop="quantity" label="数量" width="100" />
        <el-table-column prop="price" label="单价">
          <template #default="scope">
            ¥{{ scope.row.price.toFixed(2) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="120">
          <template #default="scope">
            <el-button
              size="small"
              type="primary"
              @click="handleReview(scope.row)"
            >
              评价
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination-container">
        <el-pagination
          v-model:current-page="currentPage"
          v-model:page-size="pageSize"
          :page-sizes="[10, 20, 50, 100]"
          :total="total"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </el-card>

    <!-- 评价表单对话框 -->
    <ReviewForm
      v-model:visible="showReviewForm"
      :order-entry-id="selectedOrderEntryId"
      @review-submitted="handleReviewSubmitted"
    />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { Search } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import ReviewForm from '@/components/ReviewForm.vue'

// 数据定义
const orderItems = ref([])
const loading = ref(false)
const searchQuery = ref('')
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
const showReviewForm = ref(false)
const selectedOrderEntryId = ref(null)

// 获取待评价订单项列表
const fetchOrderItems = async () => {
  loading.value = true
  try {
    const response = await fetch('/api/order-items/to-review', {
      method: 'GET',
      params: {
        page: currentPage.value,
        pageSize: pageSize.value,
        search: searchQuery.value
      }
    })
    if (!response.ok) {
      throw new Error('获取订单项失败')
    }
    const data = await response.json()
    orderItems.value = data.items
    total.value = data.total
  } catch (error) {
    ElMessage.error('获取订单项失败，请稍后重试')
  } finally {
    loading.value = false
  }
}

// 日期格式化
const formatDate = (date) => {
  return new Date(date).toLocaleString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit'
  })
}

// 处理评价
const handleReview = (orderItem) => {
  selectedOrderEntryId.value = orderItem.id
  showReviewForm.value = true
}

// 处理评价提交
const handleReviewSubmitted = () => {
  fetchOrderItems() // 刷新列表
  ElMessage.success('评价提交成功')
}

// 搜索处理
const handleSearch = () => {
  currentPage.value = 1
  fetchOrderItems()
}

// 分页处理
const handleSizeChange = (val) => {
  pageSize.value = val
  fetchOrderItems()
}

const handleCurrentChange = (val) => {
  currentPage.value = val
  fetchOrderItems()
}

// 初始化
onMounted(() => {
  fetchOrderItems()
})
</script>

<style scoped>
.reviews-container {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.header-operations {
  display: flex;
  gap: 16px;
}

.search-input {
  width: 200px;
}

.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style> 