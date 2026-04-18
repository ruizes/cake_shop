<template>
  <div class="dashboard-page">
    <h2 class="page-title">数据概览</h2>
    
    <el-row :gutter="20">
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background: #67c23a">
            <el-icon><Goods /></el-icon>
            </div>
            <div class="stat-info">
              <p class="stat-value">{{ stats.productCount }}</p>
              <p class="stat-label">商品总数</p>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background: #409EFF">
              <el-icon><List /></el-icon>
            </div>
            <div class="stat-info">
              <p class="stat-value">{{ stats.orderCount }}</p>
              <p class="stat-label">订单总数</p>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background: #e6a23c">
              <el-icon><User /></el-icon>
            </div>
            <div class="stat-info">
              <p class="stat-value">{{ stats.userCount }}</p>
              <p class="stat-label">用户总数</p>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background: #f56c6c">
              <el-icon><Money /></el-icon>
            </div>
            <div class="stat-info">
              <p class="stat-value">¥{{ stats.totalSale }}</p>
              <p class="stat-label">销售总额</p>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-card class="chart-card">
      <template #header>
        <span>本周销售统计</span>
      </template>
      <div class="chart-container">
        <el-descriptions :column="7" border>
          <el-descriptions-item v-for="(value, key) in weekSales" :key="key" :label="getDayName(key)">
            <span :class="{ 'high-value': value > 0">¥{{ value }}</span>
          </el-descriptions-item>
        </el-descriptions>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import * as manageApi from '@/api/manage'

const stats = reactive({
  productCount: 0,
  orderCount: 0,
  userCount: 0,
  totalSale: '0.00'
})

const weekSales = ref({})

const getDayName = (key) => {
  const days = { 1: '周一', 2: '周二', 3: '周三', 4: '周四', 5: '周五', 6: '周六', 7: '周日' }
  return days[key] || key
}

const loadData = async () => {
  try {
    const [productsRes, ordersRes, usersRes, salesRes] = await Promise.all([
      manageApi.getAllProducts(),
      manageApi.getAllOrders(),
      manageApi.getAllUsers(),
      manageApi.getWeekSaleStatistics()
    ])

    if (productsRes.code === 200) {
      stats.productCount = productsRes.data?.length || 0
    }
    if (ordersRes.code === 200) {
      stats.orderCount = ordersRes.data?.length || 0
    }
    if (usersRes.code === 200) {
      stats.userCount = usersRes.data?.length || 0
    }
    if (salesRes.code === 200) {
      weekSales.value = salesRes.data || {}
      
      let total = 0
      for (const key in salesRes.data) {
        total += salesRes.data[key]
      }
      stats.totalSale = total.toFixed(2)
    }
  } catch (e) {
    console.error('加载数据失败', e)
  }
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.page-title {
  font-size: 20px;
  color: #333;
  margin-bottom: 20px;
}

.stat-card {
  margin-bottom: 20px;
}

.stat-content {
  display: flex;
  align-items: center;
  gap: 20px;
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 24px;
}

.stat-value {
  font-size: 28px;
  font-weight: bold;
  color: #333;
  margin: 0;
}

.stat-label {
  font-size: 14px;
  color: #999;
  margin: 5px 0 0 0;
}

.chart-card {
  margin-top: 20px;
}

.high-value {
  color: #67c23a;
  font-weight: bold;
}
</style>
