<template>
  <div class="orders-management">
    <div class="page-header">
      <h2>订单管理</h2>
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
          <el-option label="待处理" value="pending" />
          <el-option label="处理中" value="processing" />
          <el-option label="已完成" value="completed" />
          <el-option label="已取消" value="cancelled" />
        </el-select>
      </div>
    </div>

    <!-- 订单列表 -->
    <el-table :data="orders" style="width: 100%" v-loading="loading">
      <el-table-column prop="id" label="订单号" width="100" />
      <el-table-column prop="created_at" label="下单时间" width="180">
        <template #default="scope">
          {{ formatDate(scope.row.created_at) }}
        </template>
      </el-table-column>
      <el-table-column label="订单状态" width="100">
        <template #default="scope">
          <el-tag :type="scope.row.is_paid ? 'success' : 'warning'">
            {{ scope.row.is_paid ? '已支付' : '未支付' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="订单内容">
        <template #default="scope">
          <div v-for="item in scope.row.items" :key="item.order_entry_id">
            {{ item.dish_title }} x {{ item.quantity }}
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="total_price" label="总价" width="120">
        <template #default="scope">
          ¥{{ scope.row.total_price?.toFixed(2) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="120">
        <template #default="scope">
          <el-button type="primary" link @click="showOrderDetail(scope.row)">详情</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 订单详情对话框 -->
    <el-dialog
      v-model="orderDetailVisible"
      title="订单详情"
      width="600px"
    >
      <div v-if="currentOrder" class="order-detail">
        <div class="detail-item">
          <span class="label">订单号：</span>
          <span>{{ currentOrder.id }}</span>
        </div>
        <div class="detail-item">
          <span class="label">下单时间：</span>
          <span>{{ formatDate(currentOrder.created_at) }}</span>
        </div>
        <div class="detail-item">
          <span class="label">订单状态：</span>
          <el-tag :type="currentOrder.is_paid ? 'success' : 'warning'">
            {{ currentOrder.is_paid ? '已支付' : '未支付' }}
          </el-tag>
        </div>
        <div class="detail-item">
          <span class="label">总价：</span>
          <span>¥{{ currentOrder.total_price?.toFixed(2) }}</span>
        </div>
        <div class="detail-items">
          <h4>订单内容：</h4>
          <el-table :data="currentOrder.items" style="width: 100%">
            <el-table-column prop="dish_title" label="菜品" />
            <el-table-column prop="quantity" label="数量" width="100" />
            <el-table-column prop="price" label="单价" width="120">
              <template #default="scope">
                ¥{{ scope.row.price?.toFixed(2) }}
              </template>
            </el-table-column>
          </el-table>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { Search } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import { getUserOrders, updateOrderStatus } from '../../api/admin'

// 状态变量
const orders = ref([])
const loading = ref(false)
const searchQuery = ref('')
const statusFilter = ref('')
const orderDetailVisible = ref(false)
const currentOrder = ref(null)

// 获取订单列表
const fetchOrders = async () => {
  loading.value = true
  try {
    const data = await getUserOrders()
    orders.value = data
  } catch (error) {
    ElMessage.error('获取订单列表失败')
  } finally {
    loading.value = false
  }
}

// 过滤订单
const filteredOrders = computed(() => {
  let result = orders.value

  if (searchQuery.value) {
    result = result.filter(order => 
      order.id.toString().includes(searchQuery.value)
    )
  }

  if (statusFilter.value) {
    result = result.filter(order => 
      order.status === statusFilter.value
    )
  }

  return result
})

// 显示订单详情
const showOrderDetail = (order) => {
  currentOrder.value = order
  orderDetailVisible.value = true
}

// 更新订单状态
const handleUpdateStatus = async (order, newStatus) => {
  try {
    await updateOrderStatus(order.id, newStatus)
    ElMessage.success('状态更新成功')
    await fetchOrders()
  } catch (error) {
    ElMessage.error('状态更新失败')
  }
}

// 搜索处理
const handleSearch = () => {
  // 搜索逻辑已通过计算属性实现
}

// 格式化日期
const formatDate = (date) => {
  if (!date) return ''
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

onMounted(() => {
  fetchOrders()
})
</script>

<style scoped>
.orders-management {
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

.header-operations {
  display: flex;
  gap: 10px;
}

.search-input {
  width: 200px;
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
</style>
