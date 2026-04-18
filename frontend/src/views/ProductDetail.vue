<template>
  <div class="product-detail-page">
    <Header />
    
    <div class="detail-container" v-loading="loading">
      <div class="breadcrumb">
        <el-breadcrumb separator="/">
          <el-breadcrumb-item><router-link to="/home">首页</router-link></el-breadcrumb-item>
          <el-breadcrumb-item><router-link to="/shop">商品列表</router-link></el-breadcrumb-item>
          <el-breadcrumb-item>{{ cake?.name }}</el-breadcrumb-item>
        </el-breadcrumb>
      </div>

      <div class="product-detail" v-if="cake">
        <div class="product-gallery">
          <el-image
            :src="cake.img || defaultImage"
            :alt="cake.name"
            fit="contain"
            class="main-image"
            :preview-src-list="[cake.img || defaultImage]"
          />
        </div>

        <div class="product-info">
          <h1 class="product-name">{{ cake.name }}</h1>
          <div class="product-category">
            <el-tag type="warning">{{ cake.category }}</el-tag>
            <el-tag v-if="cake.banner === 'on'" type="danger">热门推荐</el-tag>
          </div>
          
          <div class="price-section">
            <span class="label">价格</span>
            <span class="price">¥{{ cake.price }}</span>
          </div>

          <div class="action-section">
            <div class="quantity-section">
              <span class="label">数量</span>
              <el-input-number v-model="quantity" :min="1" :max="99" />
            </div>

            <div class="action-buttons">
              <el-button type="primary" size="large" @click="handleAddToCart">
                <el-icon><ShoppingCart /></el-icon> 加入购物车
              </el-button>
              <el-button size="large" @click="handleBuyNow">
                立即购买
              </el-button>
            </div>
          </div>
        </div>
      </div>

      <div class="description-section" v-if="cake">
        <el-tabs v-model="activeTab">
          <el-tab-pane label="商品详情" name="detail">
            <div class="detail-content">
              <p>{{ cake.name }}</p>
              <p>价格：¥{{ cake.price }}</p>
              <p>分类：{{ cake.category }}</p>
              <p>状态：{{ cake.status === 'normal' ? '在售' : '下架' }}</p>
            </div>
          </el-tab-pane>
        </el-tabs>
      </div>
    </div>

    <Footer />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/store/userStore'
import * as cakeApi from '@/api/cake'
import * as cartApi from '@/api/cart'
import Header from '@/components/Header.vue'
import Footer from '@/components/Footer.vue'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()
const loading = ref(false)
const cake = ref(null)
const quantity = ref(1)
const activeTab = ref('detail')

const defaultImage = 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=delicious%20cake%20dessert%20sweet%20food&image_size=square'

const loadProduct = async () => {
  const id = route.params.id
  if (!id) {
    router.push('/shop')
    return
  }
  
  loading.value = true
  try {
    const res = await cakeApi.getCakeById(id)
    if (res.code === 200) {
      cake.value = res.data
    }
  } catch (e) {
    ElMessage.error('商品不存在')
    router.push('/shop')
  } finally {
    loading.value = false
  }
}

const handleAddToCart = async () => {
  if (!userStore.isLoggedIn) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }
  
  try {
    const res = await cartApi.addToCart(cake.value.id, quantity.value)
    if (res.code === 200) {
      ElMessage.success('加入购物车成功')
      userStore.updateCartCount(res.data.count)
    }
  } catch (e) {
    ElMessage.error('加入购物车失败')
  }
}

const handleBuyNow = async () => {
  if (!userStore.isLoggedIn) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }
  
  await handleAddToCart()
  router.push('/cart')
}

onMounted(() => {
  loadProduct()
})
</script>

<style scoped>
.product-detail-page {
  min-height: 100vh;
  background: #f5f5f5;
}

.detail-container {
  max-width: 1200px;
  margin: 30px auto;
  padding: 0 20px;
}

.breadcrumb {
  margin-bottom: 20px;
  padding: 15px;
  background: #fff;
  border-radius: 8px;
}

.product-detail {
  display: flex;
  gap: 40px;
  padding: 30px;
  background: #fff;
  border-radius: 8px;
}

.product-gallery {
  width: 400px;
  flex-shrink: 0;
}

.main-image {
  width: 400px;
  height: 400px;
  border-radius: 8px;
  border: 1px solid #eee;
}

.product-info {
  flex: 1;
}

.product-name {
  font-size: 24px;
  color: #333;
  margin: 0 0 15px 0;
}

.product-category {
  margin-bottom: 20px;
}

.product-category :deep(.el-tag) {
  margin-right: 10px;
}

.price-section {
  background: #fff5f5;
  padding: 20px;
  border-radius: 8px;
  margin-bottom: 30px;
}

.price-section .label {
  color: #666;
  margin-right: 20px;
}

.price-section .price {
  font-size: 32px;
  color: #ff6b6b;
  font-weight: bold;
}

.quantity-section {
  display: flex;
  align-items: center;
  margin-bottom: 30px;
}

.quantity-section .label {
  color: #666;
  margin-right: 20px;
}

.action-buttons {
  display: flex;
  gap: 15px;
}

.description-section {
  margin-top: 30px;
  background: #fff;
  border-radius: 8px;
  padding: 20px;
}

.detail-content {
  padding: 20px;
  line-height: 2;
  color: #666;
}
</style>
