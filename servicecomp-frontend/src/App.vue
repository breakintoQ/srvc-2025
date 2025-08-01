<template>
  <div class="app-container">
    <router-view v-slot="{ Component }">
      <transition name="fade" mode="out-in">
        <component :is="Component" />
      </transition>
    </router-view>
  </div>
</template>

<script setup>
import { useRouter, useRoute } from 'vue-router'
import { useAuthStore } from './store/auth'
import { onMounted, watch } from 'vue'
import { ElMessage } from 'element-plus'

const router = useRouter()
const route = useRoute()
const authStore = useAuthStore()

// 检查用户权限
const checkAuth = () => {
  const userId = authStore.userId
  const permissionLevel = authStore.permissionLevel

  // 如果没有userId，重定向到登录页
  if (!userId) {
    if (route.path !== '/login' && route.path !== '/register') {
      ElMessage.warning('请先登录')
      router.push('/login')
    }
    return
  }

  // 根据权限级别处理路由访问
  const handlePermissionAccess = () => {
    const isAdminRoute = route.path.startsWith('/admin')
    const isUserRoute = route.path.startsWith('/user')

    if (isAdminRoute && permissionLevel !== 1) {
      ElMessage.error('无权访问管理员页面')
      router.push('/')
      return false
    }

    if (isUserRoute && permissionLevel === 0) {
      ElMessage.error('请先登录')
      router.push('/login')
      return false
    }

    return true
  }

  // 检查权限
  if (!handlePermissionAccess()) {
    return
  }
}

// 监听路由变化
watch(
  () => route.path,
  () => {
    checkAuth()
  }
)

// 组件挂载时检查权限
onMounted(() => {
  checkAuth()
})

// 监听userId变化
watch(
  () => authStore.userId,
  (newUserId) => {
    if (!newUserId && route.path !== '/login' && route.path !== '/register') {
      ElMessage.warning('请重新登录')
      router.push('/login')
    }
  }
)

// 监听权限级别变化
watch(
  () => authStore.permissionLevel,
  (newLevel) => {
    if (newLevel === 0 && route.path !== '/login' && route.path !== '/register') {
      ElMessage.warning('权限已变更，请重新登录')
      router.push('/login')
    }
  }
)
</script>

<style>
/* 重置样式 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

/* 基础样式 */
html, body {
  height: 100%;
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  font-size: 16px;
  line-height: 1.5;
  color: #2c3e50;
}

/* 应用容器 */
.app-container {
  height: 100%;
  width: 100%;
}

/* 路由过渡动画 */
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}

/* 响应式设计 */
@media screen and (max-width: 768px) {
  html {
    font-size: 14px;
  }
}

/* 滚动条美化 */
::-webkit-scrollbar {
  width: 8px;
  height: 8px;
}

::-webkit-scrollbar-track {
  background: #f1f1f1;
  border-radius: 4px;
}

::-webkit-scrollbar-thumb {
  background: #888;
  border-radius: 4px;
}

::-webkit-scrollbar-thumb:hover {
  background: #555;
}
</style>
