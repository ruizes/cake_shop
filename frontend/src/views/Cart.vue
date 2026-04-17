<template>
  <div class="cart-page">
    <Header />
    
    <div class="cart-container">
      <h2 class="page-title">我的购物车</h2>
      
      <el-empty v-if="cartList.length === 0" description="购物车是空的">
        <el-button type="primary" @click="router.push('/shop')">去逛逛</el-button>
      </el-empty>

      <div v-else>
        <el-table :data="cartList" style="width: 100%">
          <el-table-column label="商品信息">
            <template #default="scope">
              <div class="product-info">
                <el-image
                  :src="scope.row.img || defaultImage"
                  :alt="scope.row.name"
                  class="product-image"
                  fit="cover"
                />
                <div class="product-detail">
                  <p class="name" @click="goToDetail(scope.row.id)">{{ scope.row.name }}</p>
                  <p class="category">{{ scope.row.category }}</p>
                </div>
              </div>
            </template>
          </el-table-column>
          <el-table-column label="单价" prop="price" width="120">
            <template #default="scope">
              <span class="price">¥{{ scope.row.price }}</span>
            </template>
          </el-table-column>
          <el-table-column label="数量" width="180">
            <template #default="scope">
              <el-input-number
                v-model="scope.row.quantity"
                :min="1"
                :max="99"
                @change="handleQuantityChange(scope.row, $event)"
              />
            </template>
          </el-table-column>
          <el-table-column label="小计" width="120">
            <template #default="scope">
              <span class="subtotal">¥{{ scope.row.totalPrice }}</span>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="100">
            <template #default="scope">
              <el-button type="text" danger @click="handleRemove(scope.row)">
                删除
              </el-button>
            </template>
          </el-table-column>
        </el-table>

        <div class="cart-footer">
          <div class="summary">
            <span>共 <span class="count">{{ cartList.length }}</span> 件商品</span>
            <span>总计：<span class="total">¥{{ allPrice }}</span></span>
          </div>
          <el-button type="primary" size="large" @click="handleCheckout">
            结算
          </el-button>
        </div>
      </div>
    </div>

    <Footer />
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useUserStore } from '@/store/userStore'
import * as cartApi from '@/api/cart'
import * as orderApi from '@/api/order'
import Header from '@/components/Header.vue'
import Footer from '@/components/Footer.vue'

const router = useRouter()
const userStore = useUserStore()
const cartList = ref([])
const allPrice = ref(0)

const defaultImage = 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=delicious%20cake%20dessert%20sweet%20food&image_size=square'

const loadCart = async () => {
  try {
    const res = await cartApi.getCartDetail()
    if (res.code === 200) {
      cartList.value = res.data.cartList || []
      allPrice.value = res.data.allPrice || 0
    }
  } catch (e) {
    console.error('加载购物车失败', e)
  }
}

const goToDetail = (id) => {
  router.push(`/product/${id}`)
}

const handleQuantityChange = async (row, newVal) => {
  const operation = newVal > row.quantity ? 'increment' : 'decrement'
  try {
    const res = await cartApi.changeQuantity(row.id.toString(), operation)
    if (res.code === 200) {
      cartList.value = res.data.cartList || []
      allPrice.value = res.data.allPrice || 0
    }
  } catch (e) {
    ElMessage.error('更新数量失败')
  }
}

const handleRemove = async (row) => {
  try {
    await ElMessageBox.confirm('确定要删除该商品吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    const res = await cartApi.removeFromCart(row.id.toString())
    if (res.code === 200) {
      cartList.value = res.data.cartList || []
      allPrice.value = res.data.allPrice || 0
      userStore.updateCartCount(cartList.value.length)
      ElMessage.success('删除成功')
    }
  } catch (e) {
    if (e !== 'cancel') {
      ElMessage.error('删除失败')
    }
  }
}

const handleCheckout = async () => {
  try {
    const res = await orderApi.purchaseAll()
    if (res.code === 200) {
      ElMessage.success('订单创建成功')
      userStore.updateCartCount(0)
      router.push('/user/orders')
    }
  } catch (e) {
    ElMessage.error('结算失败')
  }
}

onMounted(() => {
  loadCart()
})
</script>

<style scoped>
.cart-page {
  min-height: 100vh;
  background: #f5f5f5;
}

.cart-container {
  max-width: 1200px;
  margin: 30px auto;
  padding: 0 20px;
}

.page-title {
  font-size: 24px;
  color: #333;
  margin-bottom: 20px;
}

.product-info {
  display: flex;
  gap: 15px;
  align-items: center;
}

.product-image {
  width: 80px;
  height: 80px;
  border-radius: 8px;
}

.product-detail {
  text-align: left;
}

.product-detail .name {
  font-size: 14px;
  color: #333;
  margin-bottom: 5px;
  cursor: pointer;
}

.product-detail .name:hover {
  color: #ff6b6b;
}

.product-detail .category {
  font-size: 12px;
  color: #999;
}

.price, .subtotal {
  color: #ff6b6b;
  font-weight: bold;
}

.cart-footer {
  display: flex;
  justify-content: flex-end;
  align-items: center;
  padding: 20px;
  margin-top: 20px;
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
}

.summary {
  margin-right: 30px;
  font-size: 16px;
  color: #666;
}

.summary .count,
.summary .total {
  color: #ff6b6b;
  font-weight: bold;
  font-size: 20px;
  margin: 0 5px;
}
</style>
