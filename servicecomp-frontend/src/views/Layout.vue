<template>
  <el-container class="layout-container">
    <el-aside width="200px">
      <el-menu :router="true" :default-active="route.path" class="el-menu-vertical">
        <template v-if="permissionLevel === 0">
          <el-menu-item index="/">
            <el-icon>
              <HomeFilled />
            </el-icon>
            <span>首页</span>
          </el-menu-item>
          <el-menu-item index="/dishes">
            <el-icon>
              <Food />
            </el-icon>
            <span>菜品浏览</span>
          </el-menu-item>
          <el-menu-item index="/orders">
            <el-icon>
              <List />
            </el-icon>
            <span>我的订单</span>
          </el-menu-item>
          <el-menu-item index="/addresses">
            <el-icon>
              <Location />
            </el-icon>
            <span>收货地址</span>
          </el-menu-item>
          <el-menu-item index="/recommendations">
            <el-icon>
              <Food />
            </el-icon>
            <span>推荐</span>
          </el-menu-item>
        </template>

        <template v-else>
          <el-menu-item index="/admin/dishes">
            <el-icon>
              <Food />
            </el-icon>
            <span>菜品管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/descriptions">
            <el-icon>
              <Edit />
            </el-icon>
            <span>菜品描述管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/orders">
            <el-icon>
              <List />
            </el-icon>
            <span>订单管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/reviews">
            <el-icon>
              <ChatDotRound />
            </el-icon>
            <span>评价管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/generate">
            <el-icon>
              <ChatDotRound />
            </el-icon>
            <span>智能chat管理</span>
          </el-menu-item>
        </template>
      </el-menu>
    </el-aside>

    <el-container>
      <el-header>
        <div class="header-content">
          <h2>{{ permissionLevel === 0 ? '网上订餐' : '管理员中心' }}</h2>
          <el-dropdown @command="handleCommand">
            <span class="user-dropdown">
              {{ "用户选项" }}
              <el-icon>
                <ArrowDown />
              </el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="logout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>

      <el-main>
        <router-view v-slot="{ Component }">
          <transition name="fade" mode="out-in">
            <component :is="Component" />
          </transition>
        </router-view>
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useAuthStore } from '../store/auth'
import { ElMessageBox } from 'element-plus'
import {
  HomeFilled,
  Food,
  List,
  Location,
  ChatDotRound,
  ArrowDown
} from '@element-plus/icons-vue'

const route = useRoute()
const router = useRouter()
const authStore = useAuthStore()

const permissionLevel = computed(() => authStore.permissionLevel)
const username = computed(() => localStorage.getItem('username') || '用户')

const handleCommand = async (command) => {
  if (command === 'logout') {
    try {
      await ElMessageBox.confirm('确定要退出登录吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
      authStore.logout()
      router.push('/login')
    } catch {
      // 用户取消操作
    }
  }
}
</script>

<style scoped>
.layout-container {
  height: 100vh;
}

.el-aside {
  background-color: #304156;
}

.el-menu {
  border-right: none;
}

.el-header {
  background-color: #fff;
  border-bottom: 1px solid #e6e6e6;
  padding: 0 20px;
}

.header-content {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.user-dropdown {
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 4px;
}

.el-main {
  background-color: #f0f2f5;
  padding: 20px;
}
</style> 