import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import router from '@/router'
import request from '@/utils/request'

export const useUserStore = defineStore('user', () => {
  const token = ref(localStorage.getItem('token') || '')
  const user = ref(JSON.parse(localStorage.getItem('user') || 'null'))
  const menus = ref(JSON.parse(localStorage.getItem('menus') || '[]'))
  const roles = ref([])

  const username = computed(() => user.value?.nickname || user.value?.username || '')

  async function login(loginForm) {
    const res = await request.post('/auth/login', loginForm)
    const data = res.data
    token.value = 'token_' + data.user.id
    user.value = data.user
    menus.value = data.menus || []
    roles.value = data.roles || []
    localStorage.setItem('token', token.value)
    localStorage.setItem('user', JSON.stringify(data.user))
    localStorage.setItem('menus', JSON.stringify(data.menus || []))
    return res
  }

  async function logout() {
    token.value = ''
    user.value = null
    menus.value = []
    roles.value = []
    localStorage.removeItem('token')
    localStorage.removeItem('user')
    localStorage.removeItem('menus')
    router.push('/login')
  }

  return {
    token,
    user,
    menus,
    roles,
    username,
    login,
    logout
  }
})
