<template>
  <div class="orders-container">
    <el-card class="box-card">
      <template #header>
        <div class="card-header">
          <span>我的订单</span>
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
            <el-select v-model="statusFilter" placeholder="订单状态" @change="handleSearch">
              <el-option label="全部" value="" />
              <el-option label="待付款" value="unpaid" />
              <el-option label="已付款" value="paid" />
            </el-select>
          </div>
        </div>
      </template>

      <div class="orders-list">
        <el-card 
          v-for="order in filteredOrders" 
          :key="order.id" 
          class="order-card"
          @click="showOrderDetail(order)"
        >
          <div class="order-header">
            <span class="order-number">订单号：{{ order.id }}</span>
            <el-tag :type="getStatusType(order.status)">{{ getStatusText(order.status) }}</el-tag>
          </div>
          <div class="order-info">
            <div class="order-time">下单时间：{{ formatDate(order.created_at) }}</div>
            <div class="order-items">
              <span v-for="(item, index) in order.dishes" :key="index">
                {{ item.title }} x {{ item.quantity }}
                <el-tag 
                  v-if="item.isReviewed" 
                  size="small" 
                  type="success"
                  class="reviewed-tag"
                >
                  已评价
                </el-tag>
                <el-button
                  v-else
                  size="small"
                  type="primary"
                  link
                  @click.stop="handleReview(item)"
                >
                  评价
                </el-button>
                {{ index < order.dishes.length - 1 ? '、' : '' }}
              </span>
            </div>
            <div class="order-total">总计：¥{{ (order.total_price || 0).toFixed(2) }}</div>
          </div>
        </el-card>
      </div>
    </el-card>

    <!-- 订单详情对话框 -->
    <el-dialog
      v-model="orderDetailVisible"
      title="订单详情"
      width="500px"
    >
      <div v-if="currentOrder" class="order-detail">
        <div class="detail-item">
          <span class="label">订单号：</span>
          <span>{{ currentOrder.id }}</span>
        </div>
        <div class="detail-item">
          <span class="label">订单状态：</span>
          <el-tag :type="currentOrder.is_paid ? 'success' : 'warning'">
            {{ currentOrder.is_paid ? '已支付' : '未支付' }}
          </el-tag>
        </div>
        <div class="detail-item">
          <span class="label">总价：</span>
          <span>¥{{ currentOrder.total_price?.toFixed(2) || '0.00' }}</span>
        </div>
        <div class="detail-items">
          <h4>订单内容：</h4>
          <el-table :data="currentOrder.items" style="width: 100%">
            <el-table-column prop="dish_title" label="菜品" />
            <el-table-column prop="quantity" label="数量" width="100" />
            <el-table-column prop="price" label="单价" width="120">
              <template #default="scope">
                ¥{{ scope.row.price?.toFixed(2) || '0.00' }}
              </template>
            </el-table-column>
            <el-table-column label="操作" width="120">
              <template #default="scope">
                <el-button
                  v-if="!scope.row.isReviewed"
                  type="primary"
                  link
                  @click="handleReview(scope.row)"
                >
                  评价
                </el-button>
                <el-tag v-else type="success" size="small">已评价</el-tag>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </div>
    </el-dialog>

    <!-- 评价表单对话框 -->
    <el-dialog
      v-model="reviewDialogVisible"
      title="评价菜品"
      width="400px"
    >
      <div v-if="selectedDish" class="review-form">
        <div class="dish-info">
          <h3>{{ selectedDish.dish_title }}</h3>
        </div>
        <el-form :model="reviewForm" label-width="80px" :rules="reviewRules" ref="reviewFormRef">
          <el-form-item label="评分" prop="rating">
            <el-rate 
              v-model="reviewForm.rating"
              :texts="['很差', '较差', '一般', '较好', '很好']"
              show-text
            />
          </el-form-item>
          <el-form-item label="评价" prop="comment">
            <el-input
              v-model="reviewForm.comment"
              type="textarea"
              :rows="3"
              placeholder="请输入您的评价"
            />
          </el-form-item>
        </el-form>
        <div class="dialog-footer">
          <el-button @click="reviewDialogVisible = false">取消</el-button>
          <el-button type="primary" @click="handleSubmitReview">提交评价</el-button>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { Search } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import { getUserOrders, getOrderDetail } from '../../api/orders'
import { submitReview as submitReviewApi } from '../../api/reviews'
import { useAuthStore } from '../../store/auth'

const orders = ref([])
const loading = ref(false)
const searchQuery = ref('')
const statusFilter = ref('')
const orderDetailVisible = ref(false)
const currentOrder = ref(null)
const reviewDialogVisible = ref(false)
const selectedDish = ref(null)
const reviewForm = ref({
  rating: 0,
  comment: ''
})
const authStore = useAuthStore()
const reviewFormRef = ref(null)
const reviewRules = {
  rating: [
    { required: true, message: '请选择评分', trigger: 'change' }
  ],
  comment: [
    { required: true, message: '请输入评价内容', trigger: 'blur' },
    { min: 5, max: 200, message: '评价内容长度在 5 到 200 个字符之间', trigger: 'blur' }
  ]
}

// 获取订单列表
const fetchOrders = async () => {
  loading.value = true
  try {
    const data = await getUserOrders(authStore.userId)
    orders.value = data
    console.log(orders.value)
  } catch (error) {
    ElMessage.error('获取订单列表失败')
  } finally {
    loading.value = false
  }
}

// 过滤订单
const filteredOrders = computed(() => {
  if (!searchQuery.value) return orders.value
  return orders.value.filter(order => 
    order.id.toString().includes(searchQuery.value)
  )
})

// 显示订单详情
const showOrderDetail = async (order) => {
  try {
    const detail = await getOrderDetail(order.id)
    currentOrder.value = detail
    orderDetailVisible.value = true
  } catch (error) {
    ElMessage.error('获取订单详情失败')
  }
}

// 处理评价
const handleReview = (dish) => {
  selectedDish.value = dish
  reviewForm.value = {
    rating: 0,
    comment: ''
  }
  reviewDialogVisible.value = true
}

// 提交评价
const handleSubmitReview = async () => {
  if (!reviewFormRef.value) return
  
  try {
    await reviewFormRef.value.validate()
    
    const requestData = {
      order_entry_id: selectedDish.value.order_entry_id,
      rating: reviewForm.value.rating,
      comment: reviewForm.value.comment
    }
    
    await submitReviewApi(requestData)
    ElMessage.success('评价提交成功')
    reviewDialogVisible.value = false
    await fetchOrders()
  } catch (error) {
    if (error === false) {
      ElMessage.warning('请完善评价信息')
      return
    }
    console.error('评价提交失败：', error)
    ElMessage.error('评价提交失败')
  }
}

// 格式化日期
const formatDate = (date) => {
  return new Date(date).toLocaleString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit'
  })
}

// 获取状态类型
const getStatusType = (status) => {
  const types = {
    'pending': 'warning',
    'processing': 'primary',
    'completed': 'success',
    'cancelled': 'info'
  }
  return types[status] || 'info'
}

// 获取状态文本
const getStatusText = (status) => {
  const texts = {
    'pending': '待处理',
    'processing': '处理中',
    'completed': '已完成',
    'cancelled': '已取消'
  }
  return texts[status] || status
}

// 搜索处理
const handleSearch = () => {
  // 搜索逻辑已通过计算属性实现
}

onMounted(() => {
  fetchOrders()
})
</script>

<style scoped>
.orders-container {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.search-input {
  width: 300px;
}

.orders-list {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.order-card {
  cursor: pointer;
  transition: all 0.3s;
}

.order-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 2px 12px 0 rgba(0,0,0,0.1);
}

.order-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}

.order-number {
  font-weight: bold;
}

.order-info {
  color: #666;
}

.order-time {
  margin-bottom: 8px;
}

.order-items {
  margin-bottom: 8px;
}

.order-total {
  font-weight: bold;
  color: #f56c6c;
}

.detail-header {
  margin-bottom: 20px;
}

.detail-item {
  margin-bottom: 10px;
}

.detail-item .label {
  font-weight: bold;
  margin-right: 10px;
}

.detail-items {
  margin-bottom: 20px;
}

.detail-items h4 {
  margin-bottom: 10px;
}

.detail-footer {
  text-align: right;
}

.total {
  font-size: 18px;
  font-weight: bold;
  color: #f56c6c;
}

.reviewed-tag {
  margin-left: 8px;
}

.order-item {
  display: flex;
  align-items: center;
  margin-bottom: 8px;
}

.dish-name {
  flex: 1;
  color: #303133;
}

.dish-quantity {
  color: #909399;
  margin: 0 12px;
}

.dish-price {
  color: #f56c6c;
  min-width: 80px;
  text-align: right;
}

.order-detail {
  padding: 20px;
}

.detail-item {
  margin-bottom: 15px;
  display: flex;
  align-items: center;
}

.detail-item .label {
  font-weight: bold;
  margin-right: 10px;
  min-width: 80px;
}

.detail-items {
  margin-top: 20px;
}

.detail-items h4 {
  margin-bottom: 10px;
  color: #303133;
}

.review-form {
  padding: 20px;
}

.dish-info {
  margin-bottom: 20px;
  text-align: center;
}

.dish-info h3 {
  margin: 0;
  color: #303133;
}

.dialog-footer {
  margin-top: 20px;
  text-align: right;
}
</style> 