<template>
  <div class="checkout-page">
    <Header />
    
    <div class="checkout-container">
      <h2 class="page-title">结算</h2>
      
      <el-empty description="请先在购物车中添加商品后再结算" />
      
      <div style="text-align: center; margin-top: 20px;">
        <el-button type="primary" @click="router.push('/cart')">
          去购物车
        </el-button>
      </div>
    </div>

    <Footer />
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'
import Header from '@/components/Header.vue'
import Footer from '@/components/Footer.vue'

const router = useRouter()
</script>

<style scoped>
.checkout-page {
  min-height: 100vh;
  background: #f5f5f5;
}

.checkout-container {
  max-width: 1200px;
  margin: 30px auto;
  padding: 0 20px;
  background: #fff;
  border-radius: 8px;
  padding: 30px;
}

.page-title {
  font-size: 20px;
  color: #333;
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid #eee;
}
</style>
