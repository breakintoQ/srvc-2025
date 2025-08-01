<template>
  <div class="reviews-management">
    <div class="page-header">
      <h2>评价管理</h2>
      <div class="view-switch">
        <el-radio-group v-model="currentView" @change="handleViewChange">
          <el-radio-button label="all">所有评价</el-radio-button>
          <el-radio-button label="dish">按菜品查看</el-radio-button>
        </el-radio-group>
      </div>
    </div>

    <!-- 按菜品查看评价 -->
    <template v-if="currentView === 'dish'">
      <div class="dishes-grid">
        <el-card 
          v-for="dish in dishes" 
          :key="dish.id" 
          class="dish-card"
          @click="handleDishClick(dish)"
        >
          <div class="dish-info">
            <h3>{{ dish.title }}</h3>
            <p class="price">¥{{ dish.daily_price?.toFixed(2) }}</p>
          </div>
        </el-card>
      </div>
    </template>

    <!-- 评价列表 -->
    <el-table 
      :data="reviews" 
      style="width: 100%" 
      v-loading="loading"
      @row-click="handleRowClick"
    >
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="order_entry_id" label="订单项ID" width="100" />
      <el-table-column prop="rating" label="评分" width="100">
        <template #default="scope">
          <el-rate
            v-model="scope.row.rating"
            disabled
            show-score
            text-color="#ff9900"
          />
        </template>
      </el-table-column>
      <el-table-column prop="comment" label="评价内容" />
      <el-table-column prop="created_at" label="创建时间" width="180">
        <template #default="scope">
          {{ new Date(scope.row.created_at).toLocaleString() }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="120">
        <template #default="scope">
          <el-button type="danger" link @click.stop="handleDelete(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 评价详情对话框 -->
    <el-dialog
      v-model="detailDialogVisible"
      title="评价详情"
      width="500px"
    >
      <div v-if="currentReview" class="review-detail">
        <div class="detail-item">
          <span class="label">评价ID：</span>
          <span>{{ currentReview.id }}</span>
        </div>
        <div class="detail-item">
          <span class="label">订单项ID：</span>
          <span>{{ currentReview.order_entry_id }}</span>
        </div>
        <div class="detail-item">
          <span class="label">评分：</span>
          <el-rate
            v-model="currentReview.rating"
            disabled
            show-score
            text-color="#ff9900"
          />
        </div>
        <div class="detail-item">
          <span class="label">评价内容：</span>
          <span>{{ currentReview.comment }}</span>
        </div>
        <div class="detail-item">
          <span class="label">创建时间：</span>
          <span>{{ new Date(currentReview.created_at).toLocaleString() }}</span>
        </div>
        <div class="detail-item">
          <span class="label">更新时间：</span>
          <span>{{ new Date(currentReview.updated_at).toLocaleString() }}</span>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getPendingReviews, deleteReview, getReviewDetail, getDishReviews, getAllDishes } from '../../api/admin'

// 状态变量
const reviews = ref([])
const dishes = ref([])
const loading = ref(false)
const detailDialogVisible = ref(false)
const currentReview = ref(null)
const currentView = ref('all')
const selectedDish = ref(null)

// 计算每个菜品的评价数量
const dishReviewCounts = computed(() => {
  const counts = {}
  reviews.value.forEach(review => {
    if (!counts[review.dish_title]) {
      counts[review.dish_title] = 0
    }
    counts[review.dish_title]++
  })
  return counts
})

// 获取评价列表
const fetchReviews = async () => {
  loading.value = true
  try {
    const response = await getPendingReviews()
    reviews.value = response
  } catch (error) {
    ElMessage.error('获取评价列表失败')
  } finally {
    loading.value = false
  }
}

// 获取菜品列表
const fetchDishes = async () => {
  loading.value = true
  try {
    const [dishesResponse, reviewsResponse] = await Promise.all([
      getAllDishes(),
      getPendingReviews()
    ])
    dishes.value = dishesResponse
    reviews.value = reviewsResponse
  } catch (error) {
    ElMessage.error('获取数据失败')
  } finally {
    loading.value = false
  }
}

// 获取菜品评价
const fetchDishReviews = async (dishId) => {
  loading.value = true
  try {
    const response = await getDishReviews(dishId)
    reviews.value = response
  } catch (error) {
    ElMessage.error('获取菜品评价失败')
  } finally {
    loading.value = false
  }
}

// 处理视图切换
const handleViewChange = (view) => {
  if (view === 'dish') {
    fetchDishes()
  } else {
    fetchReviews()
  }
}

// 处理菜品点击
const handleDishClick = async (dish) => {
  selectedDish.value = dish
  await fetchDishReviews(dish.id)
}

// 处理行点击
const handleRowClick = async (row) => {
  try {
    const response = await getReviewDetail(row.id)
    currentReview.value = response
    detailDialogVisible.value = true
  } catch (error) {
    ElMessage.error('获取评价详情失败')
  }
}

// 处理删除
const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm('确定要删除这条评价吗？', '提示', {
      type: 'warning'
    })
    await deleteReview(row.id)
    ElMessage.success('删除成功')
    if (selectedDish.value) {
      await fetchDishReviews(selectedDish.value.id)
    } else {
      await fetchReviews()
    }
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('删除失败')
    }
  }
}

onMounted(() => {
  fetchReviews()
})
</script>

<style scoped>
.reviews-management {
  padding: 20px;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.page-header h2 {
  margin: 0;
}

.view-switch {
  margin-left: 20px;
}

.dishes-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 20px;
  margin-bottom: 20px;
}

.dish-card {
  cursor: pointer;
  transition: all 0.3s;
}

.dish-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 2px 12px 0 rgba(0,0,0,0.1);
}

.dish-info {
  text-align: center;
}

.dish-info h3 {
  margin: 0 0 10px 0;
  font-size: 16px;
}

.dish-info .price {
  color: #f56c6c;
  font-size: 18px;
  margin: 5px 0;
}

.dish-info .reviews-count {
  color: #909399;
  font-size: 14px;
  margin: 5px 0;
}

.review-detail {
  padding: 20px;
}

.detail-item {
  margin-bottom: 15px;
  display: flex;
  align-items: center;
}

.detail-item .label {
  font-weight: bold;
  width: 100px;
  color: #606266;
}

.detail-item span:not(.label) {
  color: #303133;
}
</style> 