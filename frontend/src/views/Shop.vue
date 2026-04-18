<template>
  <div class="shop-page">
    <Header />
    
    <div class="shop-container">
      <div class="sidebar">
        <div class="filter-section">
          <h3>商品分类</h3>
          <el-radio-group v-model="selectedCategory" @change="handleCategoryChange">
            <el-radio-button label="">全部</el-radio-button>
            <el-radio-button
              v-for="category in categories"
              :key="category"
              :label="category"
            >
              {{ category }}
            </el-radio-button>
          </el-radio-group>
        </div>

        <div class="filter-section">
          <h3>价格排序</h3>
          <el-select v-model="sortBy" placeholder="请选择" @change="handleSort">
            <el-option label="默认排序" value="" />
            <el-option label="价格从低到高" value="priceAsc" />
            <el-option label="价格从高到低" value="priceDesc" />
          </el-select>
        </div>
      </div>

      <div class="main-content">
        <div class="search-bar">
          <el-input
            v-model="searchKeyword"
            placeholder="搜索商品..."
            style="width: 300px"
            @keyup.enter="handleSearch"
            clearable
          >
            <template #prefix>
              <el-icon><Search /></el-icon>
            </template>
          </el-input>
          <el-button type="primary" @click="handleSearch">
            <el-icon><Search /></el-icon> 搜索
          </el-button>
        </div>

        <div class="product-list" v-loading="loading">
          <el-empty v-if="filteredCakes.length === 0" description="暂无商品" />
          <el-card
            v-for="cake in filteredCakes"
            :key="cake.id"
            class="product-card"
            shadow="hover"
          >
            <div class="product-image" @click="goToDetail(cake.id)">
              <el-image
                :src="cake.img || defaultImage"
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
    </div>

    <Footer />
  </div>
</template>

<script setup>
import { ref, computed, onMounted, watch } from 'vue'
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
const allCakes = ref([])
const categories = ref([])
const selectedCategory = ref('')
const sortBy = ref('')
const searchKeyword = ref('')

const defaultImage = 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=delicious%20cake%20dessert%20sweet%20food&image_size=square'

const filteredCakes = computed(() => {
  let result = [...allCakes.value]
  
  if (selectedCategory.value) {
    result = result.filter(cake => cake.category === selectedCategory.value)
  }
  
  if (searchKeyword.value) {
    const keyword = searchKeyword.value.toLowerCase()
    result = result.filter(cake => 
      cake.name?.toLowerCase().includes(keyword)
    )
  }
  
  if (sortBy.value === 'priceAsc') {
    result.sort((a, b) => a.price - b.price)
  } else if (sortBy.value === 'priceDesc') {
    result.sort((a, b) => b.price - a.price)
  }
  
  return result
})

const loadData = async () => {
  loading.value = true
  try {
    const [cakesRes, categoriesRes] = await Promise.all([
      cakeApi.getAllCakes(),
      cakeApi.getCategories()
    ])
    
    if (cakesRes.code === 200) {
      allCakes.value = cakesRes.data || []
    }
    if (categoriesRes.code === 200) {
      categories.value = categoriesRes.data || []
    }
  } catch (e) {
    console.error('加载数据失败', e)
  } finally {
    loading.value = false
  }
}

const handleCategoryChange = () => {
  if (selectedCategory.value) {
    router.push(`/shop?category=${encodeURIComponent(selectedCategory.value)}`)
  } else {
    router.push('/shop')
  }
}

const handleSort = () => {}

const handleSearch = () => {
  if (searchKeyword.value) {
    router.push(`/shop?keyword=${encodeURIComponent(searchKeyword.value)}`)
  } else {
    router.push('/shop')
  }
}

const goToDetail = (id) => {
  router.push(`/product/${id}`)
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

watch(() => route.query, (query) => {
  if (query.category) {
    selectedCategory.value = decodeURIComponent(query.category)
  } else {
    selectedCategory.value = ''
  }
  if (query.keyword) {
    searchKeyword.value = decodeURIComponent(query.keyword)
  } else {
    searchKeyword.value = ''
  }
}, { immediate: true })

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.shop-page {
  min-height: 100vh;
  background: #f5f5f5;
}

.shop-container {
  max-width: 1200px;
  margin: 30px auto;
  padding: 0 20px;
  display: flex;
  gap: 30px;
}

.sidebar {
  width: 250px;
  flex-shrink: 0;
}

.filter-section {
  background: #fff;
  padding: 20px;
  border-radius: 8px;
  margin-bottom: 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
}

.filter-section h3 {
  margin: 0 0 15px 0;
  font-size: 16px;
  color: #333;
}

.main-content {
  flex: 1;
}

.search-bar {
  display: flex;
  gap: 15px;
  margin-bottom: 20px;
  padding: 20px;
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
}

.product-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(240px, 1fr));
  gap: 20px;
}

.product-card {
  cursor: pointer;
  transition: transform 0.3s;
}

.product-card:hover {
  transform: translateY(-5px);
}

.product-image {
  height: 180px;
  overflow: hidden;
}

.cake-image {
  width: 100%;
  height: 180px;
  object-fit: cover;
}

.product-info {
  padding: 15px;
}

.product-name {
  font-size: 15px;
  color: #333;
  margin-bottom: 8px;
  cursor: pointer;
}

.product-name:hover {
  color: #ff6b6b;
}

.product-category {
  font-size: 12px;
  color: #999;
  margin-bottom: 12px;
}

.product-bottom {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.price {
  font-size: 18px;
  color: #ff6b6b;
  font-weight: bold;
}
</style>
