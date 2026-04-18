<template>
  <header class="header">
    <div class="header-container">
      <div class="logo">
        <router-link to="/home">
          <el-icon size="32" color="#ff6b6b"><Cake /></el-icon>
          <span class="logo-text">OneCake</span>
        </router-link>
      </div>
      
      <nav class="nav">
        <router-link to="/home" class="nav-item">首页</router-link>
        <router-link to="/shop" class="nav-item">商品列表</router-link>
        <el-input
          v-model="searchKeyword"
          placeholder="搜索蛋糕..."
          class="search-input"
          @keyup.enter="handleSearch"
          @clear="handleSearch"
          clearable
        >
          <template #prefix>
            <el-icon><Search /></el-icon>
          </template>
        </el-input>
      </nav>

      <div class="header-right">
        <router-link to="/cart" class="cart-link">
          <el-badge :value="userStore.cartCount" :hidden="!userStore.isLoggedIn">
            <el-icon size="20"><ShoppingCart /></el-icon>
          </el-badge>
          <span>购物车</span>
        </router-link>

        <div v-if="userStore.isLoggedIn" class="user-menu">
          <el-dropdown @command="handleCommand">
            <span class="user-name">
              <el-icon><User /></el-icon>
              {{ userStore.userInfo?.name || userStore.userInfo?.username }}
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="user">
                  <el-icon><User /></el-icon> 用户中心
                </el-dropdown-item>
                <el-dropdown-item v-if="userStore.isAdmin" command="manage">
                  <el-icon><Setting /></el-icon> 管理后台
                </el-dropdown-item>
                <el-dropdown-item divided command="logout">
                  <el-icon><SwitchButton /></el-icon> 退出登录
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
        <div v-else class="auth-links">
          <router-link to="/login">登录</router-link>
          <span class="divider">|</span>
          <router-link to="/register">注册</router-link>
        </div>
      </div>
    </div>
  </header>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/store/userStore'
import { ElMessageBox } from 'element-plus'

const userStore = useUserStore()
const router = useRouter()
const searchKeyword = ref('')

const handleSearch = () => {
  if (searchKeyword.value) {
    router.push(`/shop?keyword=${encodeURIComponent(searchKeyword.value)}`)
  } else {
    router.push('/shop')
  }
}

const handleCommand = (command) => {
  switch (command) {
    case 'user':
      router.push('/user')
      break
    case 'manage':
      router.push('/manage')
      break
    case 'logout':
      ElMessageBox.confirm('确定要退出登录吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        userStore.logout()
        router.push('/home')
      }).catch(() => {})
      break
  }
}

onMounted(() => {
  if (userStore.isLoggedIn) {
    userStore.fetchCartCount()
  }
})
</script>

<style scoped>
.header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  position: sticky;
  top: 0;
  z-index: 1000;
}

.header-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 15px 20px;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.logo a {
  display: flex;
  align-items: center;
  gap: 10px;
  text-decoration: none;
}

.logo-text {
  font-size: 24px;
  font-weight: bold;
  color: #fff;
}

.nav {
  display: flex;
  align-items: center;
  gap: 30px;
}

.nav-item {
  color: #fff;
  text-decoration: none;
  font-size: 16px;
  transition: all 0.3s;
}

.nav-item:hover {
  color: #ffd93d;
}

.search-input {
  width: 200px;
}

.search-input :deep(.el-input__inner) {
  border-radius: 20px;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 30px;
}

.cart-link {
  display: flex;
  align-items: center;
  gap: 5px;
  color: #fff;
  text-decoration: none;
  transition: all 0.3s;
}

.cart-link:hover {
  color: #ffd93d;
}

.user-menu {
  cursor: pointer;
}

.user-name {
  color: #fff;
  display: flex;
  align-items: center;
  gap: 5px;
}

.auth-links a {
  color: #fff;
  text-decoration: none;
  transition: all 0.3s;
}

.auth-links a:hover {
  color: #ffd93d;
}

.divider {
  color: rgba(255, 255, 255, 0.5);
  margin: 0 10px;
}
</style>
