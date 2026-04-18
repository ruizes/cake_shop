<template>
  <div class="orders-page">
    <h2 class="page-title">我的订单</h2>
    
    <el-tabs v-model="activeTab">
      <el-tab-pane label="待付款" name="toBePaid">
        <el-empty v-if="toBePaidOrders.length === 0" description="暂无待付款订单" />
        <div v-else class="order-list">
          <div v-for="order in toBePaidOrders" :key="order.id" class="order-card">
            <div class="order-header">
              <span class="order-no">订单号：{{ order.id }}</span>
              <span class="order-status">待付款</span>
            </div>
            <div class="order-body">
              <div class="order-info">
                <p>创建时间：{{ formatDate(order.createTime) }}</p>
              </div>
              <div class="order-actions">
                <el-button type="primary" size="small" @click="handlePay(order)">
                  立即支付
                </el-button>
                <el-button size="small" @click="handleCancel(order)">
                  取消订单
                </el-button>
              </div>
            </div>
          </div>
        </div>
      </el-tab-pane>

      <el-tab-pane label="已付款" name="paid">
        <el-empty v-if="paidOrders.length === 0" description="暂无已付款订单" />
        <div v-else class="order-list">
          <div v-for="order in paidOrders" :key="order.id" class="order-card">
            <div class="order-header">
              <span class="order-no">订单号：{{ order.id }}</span>
              <span class="order-status paid">已付款</span>
            </div>
            <div class="order-body">
              <div class="order-info">
                <p>创建时间：{{ formatDate(order.createTime) }}</p>
                <p>收货状态：{{ order.receiveStatus === 'NOT_RECEIVED' ? '未收货' : '已收货' }}</p>
              </div>
            </div>
          </div>
        </div>
      </el-tab-pane>
    </el-tabs>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import * as orderApi from '@/api/order'

const activeTab = ref('toBePaid')
const toBePaidOrders = ref([])
const paidOrders = ref([])

const formatDate = (date) => {
  if (!date) return ''
  const d = new Date(date)
  return d.toLocaleString('zh-CN')
}

const loadOrders = async () => {
  try {
    const res = await orderApi.getOrderInfos()
    if (res.code === 200) {
      toBePaidOrders.value = res.data.toBePaidOrders || []
      paidOrders.value = res.data.paidOrders || []
    }
  } catch (e) {
    console.error('加载订单失败', e)
  }
}

const handlePay = async (order) => {
  try {
    await ElMessageBox.confirm('确认支付该订单吗？', '提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'info'
    })
    
    const res = await orderApi.payOrder(order.id)
    if (res.code === 200) {
      ElMessage.success('支付成功')
      loadOrders()
    }
  } catch (e) {
    if (e !== 'cancel') {
      ElMessage.error('支付失败')
    }
  }
}

const handleCancel = async (order) => {
  try {
    await ElMessageBox.confirm('确定要取消该订单吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    const res = await orderApi.cancelOrder(order.id)
    if (res.code === 200) {
      ElMessage.success('订单已取消')
      loadOrders()
    }
  } catch (e) {
    if (e !== 'cancel') {
      ElMessage.error('取消失败')
    }
  }
}

onMounted(() => {
  loadOrders()
})
</script>

<style scoped>
.page-title {
  font-size: 20px;
  color: #333;
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid #eee;
}

.order-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.order-card {
  border: 1px solid #eee;
  border-radius: 8px;
  overflow: hidden;
}

.order-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 20px;
  background: #fafafa;
  border-bottom: 1px solid #eee;
}

.order-no {
  color: #666;
  font-size: 14px;
}

.order-status {
  color: #ff6b6b;
  font-weight: bold;
}

.order-status.paid {
  color: #67c23a;
}

.order-body {
  padding: 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.order-info p {
  margin: 5px 0;
  color: #666;
  font-size: 14px;
}
</style>
