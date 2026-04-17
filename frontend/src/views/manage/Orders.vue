<template>
  <div class="orders-page">
    <h2 class="page-title">订单管理</h2>

    <el-table :data="orders" style="width: 100%" v-loading="loading">
      <el-table-column prop="id" label="订单号" width="200" />
      <el-table-column prop="userId" label="用户ID" width="120" />
      <el-table-column prop="createUser" label="创建人" width="120" />
      <el-table-column prop="status" label="订单状态" width="120">
        <template #default="scope">
          <el-tag :type="getStatusType(scope.row.status)">
            {{ getStatusText(scope.row.status) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="receiveStatus" label="收货状态" width="120">
        <template #default="scope">
          <el-tag :type="scope.row.receiveStatus === 'NOT_RECEIVED' ? 'warning' : 'success'">
            {{ scope.row.receiveStatus === 'NOT_RECEIVED' ? '未收货' : '已收货' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="创建时间" width="180">
        <template #default="scope">
          {{ formatDate(scope.row.createTime) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200">
        <template #default="scope">
          <el-button
            v-if="scope.row.status === 'PAID' && scope.row.receiveStatus === 'NOT_RECEIVED'"
            type="primary"
            size="small"
            @click="handleDelivery(scope.row)"
          >
            发货
          </el-button>
          <el-button
            v-if="scope.row.status === 'TO_BE_PAID'"
            type="danger"
            size="small"
            @click="handleCancel(scope.row)"
          >
            取消订单
          </el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import * as manageApi from '@/api/manage'
import * as orderApi from '@/api/order'

const loading = ref(false)
const orders = ref([])

const formatDate = (date) => {
  if (!date) return ''
  const d = new Date(date)
  return d.toLocaleString('zh-CN')
}

const getStatusType = (status) => {
  const types = {
    'TO_BE_PAID': 'warning',
    'PAID': 'success',
    'CANCELED': 'info',
    'PAIDCANCELED': 'danger'
  }
  return types[status] || 'info'
}

const getStatusText = (status) => {
  const texts = {
    'TO_BE_PAID': '待付款',
    'PAID': '已付款',
    'CANCELED': '已取消',
    'PAIDCANCELED': '已退款'
  }
  return texts[status] || status
}

const loadOrders = async () => {
  loading.value = true
  try {
    const res = await manageApi.getAllOrders()
    if (res.code === 200) {
      orders.value = res.data || []
    }
  } catch (e) {
    ElMessage.error('加载订单列表失败')
  } finally {
    loading.value = false
  }
}

const handleDelivery = async (row) => {
  try {
    await ElMessageBox.confirm('确认发货吗？', '提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'info'
    })

    const res = await orderApi.deliveryOrder(row.id)
    if (res.code === 200) {
      ElMessage.success('发货成功')
      loadOrders()
    }
  } catch (e) {
    if (e !== 'cancel') {
      ElMessage.error('发货失败')
    }
  }
}

const handleCancel = async (row) => {
  try {
    await ElMessageBox.confirm('确定要取消该订单吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    const res = await orderApi.cancelOrder(row.id)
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
}
</style>
