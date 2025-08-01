import { defineStore } from 'pinia'
import { ref } from 'vue'
import { login, register } from '../api/auth'
import { useRouter } from 'vue-router'

export const useAuthStore = defineStore('auth', () => {
  const router = useRouter()
  const userId = ref(localStorage.getItem('userId') || '')
  const permissionLevel = ref(parseInt(localStorage.getItem('permissionLevel') || '0'))

  const setUserId = (id) => {
    userId.value = id
    localStorage.setItem('userId', id.toString())
  }

  const setPermissionLevel = (level) => {
    permissionLevel.value = level
    localStorage.setItem('permissionLevel', level.toString())
  }

  const loginUser = async (username, password) => {
    try {
      const response = await login(username, password)
      setUserId(response.user_id)
      setPermissionLevel(response.permission_level)
      
      // 根据权限级别跳转到不同页面
      if (response.permission_level === 2) {
        await router.push('/admin/dishes') // 管理员跳转到管理页面
      } else {
        await router.push('/') // 普通用户跳转到菜品页面
      }
      
      return true
    } catch (error) {
      console.error('Login failed:', error)
      return false
    }
  }

  const registerUser = async (username, password, nickname) => {
    try {
      await register(username, password, nickname)
      // 注册成功后跳转到登录页
      router.push('/login')
      return true
    } catch (error) {
      console.error('Registration failed:', error)
      return false
    }
  }

  const logout = () => {
    userId.value = ''
    permissionLevel.value = 0
    localStorage.removeItem('userId')
    localStorage.removeItem('permissionLevel')
    // 登出后跳转到登录页
    router.push('/login')
  }

  return {
    userId,
    permissionLevel,
    loginUser,
    registerUser,
    logout
  }
}) 