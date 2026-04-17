import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import * as authApi from '@/api/auth'
import * as cartApi from '@/api/cart'

export const useUserStore = defineStore('user', () => {
  const token = ref(localStorage.getItem('token') || '')
  const userInfo = ref(JSON.parse(localStorage.getItem('userInfo') || 'null'))
  const cartCount = ref(0)

  const isLoggedIn = computed(() => !!token.value)
  const isAdmin = computed(() => userInfo.value?.userGroup === 'ROLE_ADMIN')

  async function login(username, password) {
    const res = await authApi.login(username, password)
    if (res.code === 200) {
      token.value = res.data.token
      userInfo.value = {
        username: res.data.username,
        userGroup: res.data.userGroup,
        name: res.data.name
      }
      localStorage.setItem('token', token.value)
      localStorage.setItem('userInfo', JSON.stringify(userInfo.value))
      await fetchCartCount()
    }
    return res
  }

  async function logout() {
    token.value = ''
    userInfo.value = null
    cartCount.value = 0
    localStorage.removeItem('token')
    localStorage.removeItem('userInfo')
  }

  async function fetchCartCount() {
    if (!isLoggedIn.value) return
    try {
      const res = await cartApi.getCartCount()
      if (res.code === 200) {
        cartCount.value = res.data.count || 0
      }
    } catch (e) {
      console.error('获取购物车数量失败', e)
    }
  }

  function updateCartCount(count) {
    cartCount.value = count
  }

  return {
    token,
    userInfo,
    cartCount,
    isLoggedIn,
    isAdmin,
    login,
    logout,
    fetchCartCount,
    updateCartCount
  }
})
