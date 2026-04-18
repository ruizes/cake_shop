<template>
  <div class="home-page">
    <Header />
    
    <div class="banner-section">
      <el-carousel height="400px">
        <el-carousel-item v-for="(cake, index) in bannerCakes" :key="cake.id">
          <div class="banner-item">
            <div class="banner-content">
              <h2>{{ cake.name }}</h2>
              <p class="price">¥{{ cake.price }}</p>
              <el-button type="primary" size="large" @click="goToDetail(cake.id)">
                立即查看
              </el-button>
            </div>
            <img :src="cake.img || getDefaultImage(index)" :alt="cake.name" class="banner-image" />
          </div>
        </el-carousel-item>
      </el-carousel>
    </div>

    <div class="section">
      <div class="section-header">
        <h2>热门分类</h2>
      </div>
      <div class="category-list">
        <el-card
          v-for="category in categories"
          :key="category"
          class="category-card"
          shadow="hover"
          @click="filterByCategory(category)"
        >
          <div class="category-name">{{ category }}</div>
        </el-card>
      </div>
    </div>

    <div class="section">
      <div class="section-header">
        <h2>推荐商品</h2>
        <router-link to="/shop" class="see-more">查看更多</router-link>
      </div>
      <div class="product-list">
        <el-card
          v-for="cake in allCakes.slice(0, 8)"
          :key="cake.id"
          class="product-card"
          shadow="hover"
        >
          <div class="product-image" @click="goToDetail(cake.id)">
            <el-image
              :src="cake.img || 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=delicious%20cake%20dessert%20sweet%20food&image_size=square'"
              :alt="cake.name"
              fit="cover"
              class="cake-image"
            />
          </div>
          <div class="product-info">
            <h3 class="product-name" @click="goToDetail(cake.id)">{{ cake.name }}</h3>
            <p class="product-category">{{ cake.category }}</p>
            <div class="product-bottom">
              <span class="price">¥{{ cake.price }}</span>
              <el-button type="primary" size="small" @click="handleAddToCart(cake)">
                加入购物车
              </el-button>
            </div>
          </div>
        </el-card>
      </div>
    </div>

    <Footer />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/store/userStore'
import * as cakeApi from '@/api/cake'
import * as cartApi from '@/api/cart'
import Header from '@/components/Header.vue'
import Footer from '@/components/Footer.vue'

const router = useRouter()
const userStore = useUserStore()
const bannerCakes = ref([])
const allCakes = ref([])
const categories = ref([])

const getDefaultImage = (index) => {
  const images = [
    'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=chocolate%20layer%20cake%20with%20cream&image_size=landscape_16_9',
    'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=strawberry%20cheesecake%20fresh%20fruit&image_size=landscape_16_9',
    'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=matcha%20green%20tea%20cake%20dessert&image_size=landscape_16_9'
  ]
  return images[index % images.length]
}

const loadData = async () => {
  try {
    const [bannerRes, cakesRes, categoriesRes] = await Promise.all([
      cakeApi.getHomeBanners(),
      cakeApi.getAllCakes(),
      cakeApi.getCategories()
    ])
    
    if (bannerRes.code === 200) {
      bannerCakes.value = bannerRes.data || []
    }
    if (cakesRes.code === 200) {
      allCakes.value = cakesRes.data || []
    }
    if (categoriesRes.code === 200) {
      categories.value = categoriesRes.data || []
    }
  } catch (e) {
    console.error('加载数据失败', e)
  }
}

const goToDetail = (id) => {
  router.push(`/product/${id}`)
}

const filterByCategory = (category) => {
  router.push(`/shop?category=${encodeURIComponent(category)}`)
}

const handleAddToCart = async (cake) => {
  if (!userStore.isLoggedIn) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }
  
  try {
    const res = await cartApi.addToCart(cake.id, 1)
    if (res.code === 200) {
      ElMessage.success('加入购物车成功')
      userStore.updateCartCount(res.data.count)
    }
  } catch (e) {
    ElMessage.error('加入购物车失败')
  }
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.home-page {
  min-height: 100vh;
}

.banner-section {
  background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
}

.banner-item {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 100%;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 40px;
}

.banner-content {
  flex: 1;
  padding-right: 40px;
}

.banner-content h2 {
  font-size: 48px;
  color: #333;
  margin-bottom: 20px;
}

.banner-content .price {
  font-size: 36px;
  color: #ff6b6b;
  margin-bottom: 30px;
}

.banner-image {
  max-width: 500px;
  max-height: 350px;
  border-radius: 20px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.15);
}

.section {
  max-width: 1200px;
  margin: 60px auto;
  padding: 0 20px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
}

.section-header h2 {
  font-size: 28px;
  color: #333;
  position: relative;
}

.section-header h2::after {
  content: '';
  position: absolute;
  bottom: -10px;
  left: 0;
  width: 60px;
  height: 3px;
  background: #ff6b6b;
  border-radius: 2px;
}

.see-more {
  color: #ff6b6b;
  text-decoration: none;
  font-size: 14px;
}

.see-more:hover {
  text-decoration: underline;
}

.category-list {
  display: flex;
  gap: 20px;
  flex-wrap: wrap;
}

.category-card {
  min-width: 150px;
  cursor: pointer;
  transition: transform 0.3s;
}

.category-card:hover {
  transform: translateY(-5px);
}

.category-name {
  text-align: center;
  font-size: 16px;
  color: #666;
  padding: 20px;
}

.product-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 25px;
}

.product-card {
  cursor: pointer;
  transition: transform 0.3s;
}

.product-card:hover {
  transform: translateY(-8px);
}

.product-image {
  height: 200px;
  overflow: hidden;
}

.cake-image {
  width: 100%;
  height: 200px;
  object-fit: cover;
}

.product-info {
  padding: 15px;
}

.product-name {
  font-size: 16px;
  color: #333;
  margin-bottom: 8px;
  cursor: pointer;
}

.product-name:hover {
  color: #ff6b6b;
}

.product-category {
  font-size: 13px;
  color: #999;
  margin-bottom: 15px;
}

.product-bottom {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.price {
  font-size: 20px;
  color: #ff6b6b;
  font-weight: bold;
}
</style>
