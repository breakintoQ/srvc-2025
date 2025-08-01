<template>
  <div class="home-container">
    <!-- 用户信息卡片 -->
    <el-card class="user-card">
      <template #header>
        <div class="card-header">
          <h2>欢迎回来</h2>
        </div>
      </template>
      <div class="user-info">
        <el-avatar :size="64" icon="UserFilled" />
        <div class="info-content">
          <h3>{{ userInfo.nickname || '用户' }}</h3>
          <p>用户ID: {{ userInfo.userId }}</p>
        </div>
      </div>
    </el-card>

    <!-- 功能导航卡片 -->
    <el-row :gutter="20" class="feature-cards">
      <el-col :span="8">
        <el-card class="feature-card" @click="$router.push('/dishes')">
          <el-icon :size="32"><Food /></el-icon>
          <h3>浏览菜品</h3>
          <p>查看所有可用菜品</p>
        </el-card>
      </el-col>
      
      <el-col :span="8">
        <el-card class="feature-card" @click="$router.push('/orders')">
          <el-icon :size="32"><List /></el-icon>
          <h3>我的订单</h3>
          <p>查看订单历史</p>
        </el-card>
      </el-col>
      
      <el-col :span="8">
        <el-card class="feature-card" @click="$router.push('/addresses')">
          <el-icon :size="32"><Location /></el-icon>
          <h3>地址管理</h3>
          <p>管理收货地址</p>
        </el-card>
      </el-col>
    </el-row>

    <!-- 智能推荐卡片 -->
    <el-card class="recommend-card" @click="$router.push('/recommendations')">
      <div class="recommend-content">
        <div class="recommend-info">
          <h2>智能推荐</h2>
          <p>告诉我您想要什么，我来为您推荐美食</p>
        </div>
        <el-icon :size="48"><Star /></el-icon>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useAuthStore } from '../../store/auth'
import { ElMessage } from 'element-plus'
import { Food, List, Location, Star } from '@element-plus/icons-vue'

const authStore = useAuthStore()

// 用户信息
const userInfo = ref({
  userId: authStore.userId,
  nickname: '用户' // 这里可以根据需要从后端获取用户昵称
})

// 格式化日期
const formatDate = (dateString) => {
  const date = new Date(dateString)
  return date.toLocaleString()
}

onMounted(() => {
  // 移除加载最近订单的调用
})
</script>

<style scoped>
.home-container {
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.user-card {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.card-header h2 {
  margin: 0;
  color: #303133;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 20px;
}

.info-content h3 {
  margin: 0 0 8px 0;
  color: #303133;
}

.info-content p {
  margin: 0;
  color: #909399;
}

.feature-cards {
  margin-bottom: 20px;
}

.feature-card {
  text-align: center;
  padding: 20px;
  cursor: pointer;
  transition: all 0.3s;
}

.feature-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 2px 12px 0 rgba(0,0,0,0.1);
}

.feature-card .el-icon {
  color: #409EFF;
  margin-bottom: 10px;
}

.feature-card h3 {
  margin: 10px 0;
  color: #303133;
}

.feature-card p {
  margin: 0;
  color: #909399;
}

.recommend-card {
  margin-bottom: 20px;
  cursor: pointer;
  transition: all 0.3s;
}

.recommend-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.recommend-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
}

.recommend-info h2 {
  margin: 0 0 10px 0;
  color: #303133;
  font-size: 24px;
}

.recommend-info p {
  margin: 0;
  color: #909399;
  font-size: 16px;
}

.recommend-content .el-icon {
  color: #409EFF;
}
</style> 