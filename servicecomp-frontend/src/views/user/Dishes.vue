<template>
  <div class="dishes-container">
    <!-- 菜品列表 -->
    <el-row :gutter="20">
      <el-col :span="6" v-for="dish in dishes" :key="dish.id">
        <el-card class="dish-card" :body-style="{ padding: '0px' }">
          <div class="dish-image">
            <el-image :src="dish.image_url ||  '/food.png'" fit="cover" />
          </div>
          <div class="dish-info">
            <h3>{{ dish.title }}</h3>
            <div class="dish-rating">
              <el-rate
                :model-value="averageRatings[dish.id] || 0"
                disabled
                show-score
                text-color="#ff9900"
              />
              <span class="rating-count">({{ (dishReviews[dish.id] || []).length }}条评价)</span>
            </div>
            <p class="price">¥{{ dish.daily_price }}</p>
            <p class="inventory">库存: {{ dish.inventory }}</p>
            <el-button type="primary" @click="showDishDetail(dish)">查看详情</el-button>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 菜品详情对话框 -->
    <el-dialog v-model="dialogVisible" title="菜品详情" width="50%">
      <div v-if="currentDish" class="dish-detail">
        <el-image :src="currentDish.image_url || '/food.png'" fit="cover" />
        <div class="detail-info">
          <h2>{{ currentDish.title }}</h2>
          <div class="detail-rating">
            <el-rate
              :model-value="averageRatings[currentDish.id] || 0"
              disabled
              show-score
              text-color="#ff9900"
            />
            <span class="rating-count">({{ (dishReviews[currentDish.id] || []).length }}条评价)</span>
          </div>
          <p class="price">¥{{ currentDish.daily_price }}</p>
          <p class="inventory">库存: {{ currentDish.inventory }}</p>
          <div class="quantity-selector">
            <el-input-number v-model="orderQuantity" :min="1" :max="currentDish.inventory" />
          </div>
          
          <!-- 评价列表 -->
          <div class="reviews-section">
            <h3>用户评价 ({{ (dishReviews[currentDish.id] || []).length }})</h3>
            <div v-if="(dishReviews[currentDish.id] || []).length > 0" class="reviews-list">
              <div v-for="review in (dishReviews[currentDish.id] || [])" :key="review.id" class="review-item">
                <div class="review-header">
                  <el-rate
                    :model-value="review.rating"
                    disabled
                    size="small"
                  />
                  <span class="review-time">{{ formatDate(review.created_at) }}</span>
                </div>
                <div class="review-content">{{ review.comment }}</div>
              </div>
            </div>
            <div v-else class="no-reviews">
              <p>暂无评价</p>
            </div>
          </div>
        </div>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="addToCart(currentDish)">加入购物车</el-button>
        </span>
      </template>
    </el-dialog>

    <!-- 购物车悬浮按钮 -->
    <div class="cart-button" @click="showCart">
      <el-badge :value="cartItemCount" :hidden="cartItemCount === 0">
        <el-button type="primary" circle>
          <el-icon><ShoppingCart /></el-icon>
        </el-button>
      </el-badge>
    </div>

    <!-- 购物车对话框 -->
    <el-dialog v-model="cartVisible" title="购物车" width="50%">
      <div v-if="cartItems.length > 0">
        <el-table :data="cartItems" style="width: 100%">
          <el-table-column prop="title" label="菜品名称" />
          <el-table-column prop="price" label="单价">
            <template #default="scope">
              ¥{{ scope.row.price }}
            </template>
          </el-table-column>
          <el-table-column prop="quantity" label="数量" width="150">
            <template #default="scope">
              <el-input-number 
                v-model="scope.row.quantity" 
                :min="1" 
                :max="scope.row.inventory"
                @change="updateCartItemQuantity(scope.row.id, scope.row.quantity)"
              />
            </template>
          </el-table-column>
          <el-table-column label="操作" width="100">
            <template #default="scope">
              <el-button type="danger" link @click="removeFromCart(scope.row.id)">
                删除
              </el-button>
            </template>
          </el-table-column>
        </el-table>
        <div class="cart-footer">
          <div class="total">总计: ¥{{ cartTotal }}</div>
          <el-button type="primary" @click="showCheckout">去结算</el-button>
        </div>
      </div>
      <div v-else class="empty-cart">购物车是空的</div>
    </el-dialog>

    <!-- 结算对话框 -->
    <el-dialog v-model="checkoutVisible" title="确认订单" width="50%">
      <div v-if="addresses.length > 0">
        <el-form label-width="100px">
          <el-form-item label="选择地址">
            <el-select v-model="selectedAddress" placeholder="请选择收货地址">
              <el-option
                v-for="address in addresses"
                :key="address.id"
                :label="`${address.recipient_name} - ${address.detailed_address}`"
                :value="address"
              />
            </el-select>
            <el-button type="primary" link @click="goToAddresses">
              管理地址
            </el-button>
          </el-form-item>
          <el-form-item label="订单明细">
            <el-table :data="cartItems" style="width: 100%">
              <el-table-column prop="title" label="菜品名称" />
              <el-table-column prop="price" label="单价">
                <template #default="scope">
                  ¥{{ scope.row.price }}
                </template>
              </el-table-column>
              <el-table-column prop="quantity" label="数量" width="100" />
            </el-table>
            <div class="order-total">总计: ¥{{ cartTotal }}</div>
          </el-form-item>
        </el-form>
      </div>
      <div v-else class="no-address">
        <p>您还没有添加收货地址</p>
        <el-button type="primary" @click="goToAddresses">去添加地址</el-button>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="checkoutVisible = false">取消</el-button>
          <el-button v-if="addresses.length > 0" type="primary" @click="handleSubmitOrder" :loading="submitting">
            提交订单
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, watch } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { ShoppingCart } from '@element-plus/icons-vue'
import { getAllDishes, getDishDetail } from '../../api/dishes'
import { getUserAddresses } from '../../api/addresses'
import { createOrder } from '../../api/orders'
import { useAuthStore } from '../../store/auth'
import { getDishReviews } from '../../api/reviews'

const router = useRouter()
const dishes = ref([])
const dialogVisible = ref(false)
const cartVisible = ref(false)
const checkoutVisible = ref(false)
const currentDish = ref(null)
const orderQuantity = ref(1)
const cartItems = ref([])
const addresses = ref([])
const selectedAddress = ref('')
const submitting = ref(false)
const authStore = useAuthStore()
const dishReviews = ref({})
const averageRatings = ref({})

// 计算购物车商品总数
const cartItemCount = computed(() => {
  return cartItems.value.reduce((total, item) => total + item.quantity, 0)
})

// 计算总价
const cartTotal = computed(() => {
  return cartItems.value.reduce((total, item) => total + item.price * item.quantity, 0)
})

// 从localStorage加载购物车数据
const loadCartFromStorage = () => {
  const savedCart = localStorage.getItem('cartItems')
  if (savedCart) {
    cartItems.value = JSON.parse(savedCart)
  }
}

// 保存购物车数据到localStorage
const saveCartToStorage = () => {
  localStorage.setItem('cartItems', JSON.stringify(cartItems.value))
}

// 监听购物车变化，自动保存
watch(cartItems, () => {
  saveCartToStorage()
}, { deep: true })

// 加载菜品列表
const loadDishes = async () => {
  try {
    const data = await getAllDishes()
    dishes.value = data
    // 为每个菜品加载评价数据
    await Promise.all(data.map(async (dish) => {
      try {
        const reviewData = await getDishReviews(dish.id)
        dishReviews.value[dish.id] = reviewData.reviews || []
        averageRatings.value[dish.id] = reviewData.average_ranking || 0
      } catch (error) {
        console.error(`获取菜品 ${dish.id} 的评价失败:`, error)
        dishReviews.value[dish.id] = []
        averageRatings.value[dish.id] = 0
      }
    }))
  } catch (error) {
    ElMessage.error('获取菜品列表失败')
  }
}

// 加载地址列表
const loadAddresses = async () => {
  try {
    const userId = authStore.userId
    const data = await getUserAddresses(userId)
    addresses.value = data
  } catch (error) {
    ElMessage.error('获取地址列表失败')
  }
}

// 显示菜品详情
const showDishDetail = async (dish) => {
  try {
    const detail = await getDishDetail(dish.id)
    currentDish.value = detail
    orderQuantity.value = 1 // 重置数量为1
    dialogVisible.value = true
  } catch (error) {
    console.error('获取菜品详情失败:', error)
    ElMessage.error('获取菜品详情失败')
  }
}

// 添加到购物车
const addToCart = (dish) => {
  const existingItem = cartItems.value.find(item => item.id === dish.id)
  if (existingItem) {
    // 如果商品已存在，增加用户选择的数量
    existingItem.quantity += orderQuantity.value
  } else {
    cartItems.value.push({
      id: dish.id,
      title: dish.title,
      price: dish.daily_price,
      quantity: orderQuantity.value,
      inventory: dish.inventory
    })
  }
  
  // 重置数量选择器
  orderQuantity.value = 1
  
  // 关闭对话框
  dialogVisible.value = false
  
  // 显示成功提示
  ElMessage({
    type: 'success',
    message: `已添加 ${orderQuantity.value} 份 ${dish.title} 到购物车`,
    duration: 2000
  })
}

// 从购物车移除
const removeFromCart = (id) => {
  const index = cartItems.value.findIndex(item => item.id === id)
  if (index !== -1) {
    cartItems.value.splice(index, 1)
  }
}

// 更新购物车商品数量
const updateCartItemQuantity = (id, quantity) => {
  if (quantity < 1) {
    cartItems.value.splice(cartItems.value.findIndex(item => item.id === id), 1)
  } else {
    cartItems.value.find(item => item.id === id).quantity = quantity
  }
}

// 清空购物车
const clearCart = () => {
  cartItems.value = []
  localStorage.removeItem('cartItems')
}

// 显示购物车
const showCart = () => {
  cartVisible.value = true
}

// 显示结算页面
const showCheckout = () => {
  if (cartItems.value.length === 0) {
    ElMessage.warning('购物车是空的')
    return
  }
  loadAddresses()
  checkoutVisible.value = true
  cartVisible.value = false
}

// 跳转到地址管理
const goToAddresses = () => {
  router.push('/addresses')
}

// 处理提交订单
const handleSubmitOrder = async () => {
  try {
    // 检查是否选择了地址
    if (!selectedAddress.value) {
      ElMessage.warning('请选择收货地址')
      return
    }

    // 检查购物车是否为空
    if (cartItems.value.length === 0) {
      ElMessage.warning('购物车为空')
      return
    }

    // 构建提交订单的数据格式
    const orderData = {
      customer_id: authStore.userId,
      address_id: selectedAddress.value.id,
      dishes: cartItems.value.map(item => ({
        dish_id: item.id,
        quantity: item.quantity
      }))
    }

    // 调用创建订单接口
    const response = await createOrder(orderData)
    
    // 清空购物车
    clearCart()
    cartVisible.value = false
    checkoutVisible.value = false
    
    ElMessage.success('订单提交成功')
    
    // 跳转到订单列表页面
    router.push('/orders')
  } catch (error) {
    ElMessage.error('订单提交失败')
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

onMounted(() => {
  loadDishes()
  loadCartFromStorage() // 加载保存的购物车数据
})
</script>

<style scoped>
.dishes-container {
  padding: 20px;
}

.dish-card {
  margin-bottom: 20px;
  transition: all 0.3s;
}

.dish-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 2px 12px 0 rgba(0,0,0,0.1);
}

.dish-image {
  height: 200px;
  overflow: hidden;
}

.dish-info {
  padding: 15px;
}

.dish-info h3 {
  margin: 0 0 10px 0;
  color: #303133;
}

.dish-rating {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 8px;
}

.rating-count {
  color: #909399;
  font-size: 14px;
}

.price {
  color: #f56c6c;
  font-size: 18px;
  font-weight: bold;
  margin: 10px 0;
}

.inventory {
  color: #909399;
  margin: 10px 0;
}

.dish-detail {
  display: flex;
  gap: 20px;
}

.detail-info {
  flex: 1;
}

.detail-rating {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 16px;
}

.quantity-selector {
  margin-top: 20px;
}

.reviews-section {
  margin-top: 30px;
  border-top: 1px solid #eee;
  padding-top: 20px;
}

.reviews-section h3 {
  margin-bottom: 16px;
  color: #303133;
}

.reviews-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.review-item {
  padding: 16px;
  background-color: #f5f7fa;
  border-radius: 8px;
}

.review-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}

.review-time {
  color: #909399;
  font-size: 14px;
}

.review-content {
  color: #606266;
  line-height: 1.6;
}

.no-reviews {
  text-align: center;
  color: #909399;
  padding: 20px;
}

.cart-button {
  position: fixed;
  right: 30px;
  bottom: 30px;
  z-index: 1000;
}

.cart-footer {
  margin-top: 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.total {
  font-size: 18px;
  font-weight: bold;
  color: #f56c6c;
}

.empty-cart {
  text-align: center;
  padding: 40px;
  color: #909399;
}

.no-address {
  text-align: center;
  padding: 40px;
}

.order-total {
  margin-top: 20px;
  text-align: right;
  font-size: 18px;
  font-weight: bold;
  color: #f56c6c;
}
</style> 