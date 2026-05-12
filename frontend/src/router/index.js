import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/store/user'
import Layout from '@/layout/Index.vue'

const componentMap = {
  'Layout': Layout,
  'system/user/index': () => import('@/views/system/user/index.vue'),
  'system/role/index': () => import('@/views/system/role/index.vue'),
  'system/menu/index': () => import('@/views/system/menu/index.vue'),
  'asset/income/index': () => import('@/views/asset/income/index.vue'),
  'asset/expense/index': () => import('@/views/asset/expense/index.vue'),
  'asset/report/index': () => import('@/views/asset/report/index.vue')
}

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login.vue'),
    meta: { requiresAuth: false }
  },
  {
    path: '/',
    component: Layout,
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/Dashboard.vue'),
        meta: { title: '首页' }
      }
    ]
  },
  {
    path: '/system',
    component: Layout,
    redirect: '/system/user',
    children: [
      {
        path: 'user',
        name: 'User',
        component: () => import('@/views/system/user/index.vue'),
        meta: { title: '用户管理' }
      },
      {
        path: 'role',
        name: 'Role',
        component: () => import('@/views/system/role/index.vue'),
        meta: { title: '角色管理' }
      },
      {
        path: 'menu',
        name: 'Menu',
        component: () => import('@/views/system/menu/index.vue'),
        meta: { title: '菜单管理' }
      }
    ]
  },
  {
    path: '/asset',
    component: Layout,
    redirect: '/asset/income',
    children: [
      {
        path: 'income',
        name: 'Income',
        component: () => import('@/views/asset/income/index.vue'),
        meta: { title: '收入管理' }
      },
      {
        path: 'expense',
        name: 'Expense',
        component: () => import('@/views/asset/expense/index.vue'),
        meta: { title: '支出管理' }
      },
      {
        path: 'report',
        name: 'Report',
        component: () => import('@/views/asset/report/index.vue'),
        meta: { title: '资产管理' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const userStore = useUserStore()
  if (to.path === '/login') {
    next()
  } else {
    if (userStore.token) {
      next()
    } else {
      next('/login')
    }
  }
})

export default router
