<template>
  <div class="user-center">
    <Header />
    
    <div class="user-container">
      <el-aside width="200px" class="user-sidebar">
        <el-menu
          :default-active="activeMenu"
          class="user-menu"
          router
        >
          <el-menu-item index="/user/orders">
            <el-icon><Document /></el-icon>
            <span>我的订单</span>
          </el-menu-item>
          <el-menu-item index="/user/info">
            <el-icon><User /></el-icon>
            <span>个人信息</span>
          </el-menu-item>
          <el-menu-item index="/user/password">
            <el-icon><Lock /></el-icon>
            <span>修改密码</span>
          </el-menu-item>
          <el-menu-item index="/user/points">
            <el-icon><Coin /></el-icon>
            <span>积分中心</span>
          </el-menu-item>
        </el-menu>
      </el-aside>
      
      <el-main class="user-main">
        <router-view />
      </el-main>
    </div>

    <Footer />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import Header from '@/components/Header.vue'
import Footer from '@/components/Footer.vue'

const route = useRoute()
const activeMenu = ref('')

onMounted(() => {
  activeMenu.value = route.path
})
</script>

<style scoped>
.user-center {
  min-height: 100vh;
  background: #f5f5f5;
}

.user-container {
  max-width: 1200px;
  margin: 30px auto;
  padding: 0 20px;
  display: flex;
  gap: 20px;
}

.user-sidebar {
  flex-shrink: 0;
}

.user-menu {
  border-radius: 8px;
  border-right: none;
}

.user-main {
  flex: 1;
  background: #fff;
  border-radius: 8px;
  padding: 20px;
}
</style>
