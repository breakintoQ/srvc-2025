import { createRouter, createWebHistory } from 'vue-router'
import { useAuthStore } from '../store/auth'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue'),
    meta: { requiresAuth: false }
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('../views/Register.vue'),
    meta: { requiresAuth: false }
  },
  {
    path: '/',
    component: () => import('../views/Layout.vue'),
    meta: { requiresAuth: true, permissionLevel: 0 },
    children: [
      {
        path: '',
        name: 'Home',
        component: () => import('../views/user/HomeView.vue'),
        meta: { permissionLevel: 0 }
      },
      {
        path: 'dishes',
        name: 'Dishes',
        component: () => import('../views/user/Dishes.vue'),
        meta: { permissionLevel: 0 }
      },
      {
        path: 'orders',
        name: 'Orders',
        component: () => import('../views/user/Orders.vue'),
        meta: { permissionLevel: 0 }
      },
      {
        path: 'addresses',
        name: 'Addresses',
        component: () => import('../views/user/Addresses.vue'),
        meta: { permissionLevel: 0 }
      },
      {
        path: 'reviews',
        name: 'Reviews',
        component: () => import('@/views/user/Reviews.vue'),
        meta: { permissionLevel: 0 }
      },
      {
        path: 'recommendations',
        name: 'Recommendations',
        component: () => import('../views/user/Recommend.vue'),
        meta: { permissionLevel: 0 }
      }
    ]
  },
  {
    path: '/admin',
    component: () => import('../views/Layout.vue'),
    meta: { requiresAuth: true, permissionLevel: 1 },
    children: [
      {
        path: 'dishes',
        name: 'AdminDishes',
        component: () => import('../views/admin/Dishes.vue'),
        meta: { permissionLevel: 1 }
      },
      {
        path: 'orders',
        name: 'AdminOrders',
        component: () => import('../views/admin/Orders.vue'),
        meta: { permissionLevel: 1 }
      },
      {
        path: 'reviews',
        name: 'AdminReviews',
        component: () => import('../views/admin/Reviews.vue'),
        meta: { permissionLevel: 1 }
      },
      {
        path: 'descriptions',
        name: 'AdminDescriptions',
        component: () => import('../views/admin/DishDescription.vue'),
        meta: { permissionLevel: 1 }
      },
      {
        path: 'generate',
        name: 'Generate',
        component: () => import('../views/user/Generate.vue'),
        meta: { permissionLevel: 1 }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const authStore = useAuthStore()
  const userId = authStore.userId
  const permissionLevel = authStore.permissionLevel

  if (to.path === '/login' || to.path === '/register') {
    next()
    return
  }

  if (!userId) {
    next('/login')
    return
  }

  // 重点：用 matched 找到第一个有 permissionLevel 的 meta
  const requiredLevel = to.matched
    .map(record => record.meta.permissionLevel)
    .find(level => level !== undefined)

  if (requiredLevel !== undefined && requiredLevel !== permissionLevel) {
    if (permissionLevel === 1) {
      next('/admin/dishes')
    } else {
      next('/dishes')
    }
    return
  }

  next()
})

export default router 