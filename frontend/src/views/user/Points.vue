<template>
  <div class="points-page">
    <h2 class="page-title">积分中心</h2>
    
    <div class="points-card">
      <div class="points-info">
        <div class="points-label">当前积分</div>
        <div class="points-value">{{ points }}</div>
      </div>
      <div class="points-tip">
        购物可获得积分，积分可以兑换美味蛋糕！<br/>
        消费金额的10%将作为积分累计
      </div>
    </div>

    <h3 class="section-title">可兑换蛋糕</h3>
    <el-empty v-if="exchangeCakes.length === 0" description="暂无可兑换的蛋糕" />
    <div v-else class="cake-list">
      <el-card 
        v-for="cake in exchangeCakes" 
        :key="cake.id" 
        class="cake-card"
        :body-style="{ padding: '0' }"
      >
        <div class="cake-image">
          <img :src="cake.img || '/images/pic.jpg'" :alt="cake.name" />
        </div>
        <div class="cake-content">
          <div class="cake-name">{{ cake.name }}</div>
          <div class="cake-price">价格：¥{{ cake.currentPrice || cake.price }}</div>
          <div class="cake-points">所需积分：{{ cake.pointsExchange }}</div>
          <el-button 
            v-if="points >= cake.pointsExchange" 
            type="primary" 
            size="small" 
            class="exchange-btn"
            @click="handleExchange(cake)"
          >
            立即兑换
          </el-button>
          <span v-else class="not-enough">积分不足</span>
        </div>
      </el-card>
    </div>

    <h3 class="section-title">积分流水</h3>
    <el-empty v-if="pointsRecords.length === 0" description="暂无积分流水记录" />
    <div v-else class="record-list">
      <el-table :data="pointsRecords" style="width: 100%">
        <el-table-column prop="createTime" label="时间" width="180">
          <template #default="{ row }">
            {{ formatDate(row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column prop="type" label="类型" width="100">
          <template #default="{ row }">
            <span :class="row.type === 'EARN' ? 'type-earn' : 'type-consume'">
              {{ row.type === 'EARN' ? '获得' : '消费' }}
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="points" label="积分" width="100">
          <template #default="{ row }">
            <span :class="row.type === 'EARN' ? 'points-earn' : 'points-consume'">
              {{ row.type === 'EARN' ? '+' : '' }}{{ row.points }}
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="description" label="说明" />
      </el-table>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import * as pointsApi from '@/api/points'

const points = ref(0)
const exchangeCakes = ref([])
const pointsRecords = ref([])

const formatDate = (date) => {
  if (!date) return ''
  const d = new Date(date)
  return d.toLocaleString('zh-CN')
}

const loadPointsInfo = async () => {
  try {
    const res = await pointsApi.getPointsInfo()
    if (res.code === 200) {
      points.value = res.data.points || 0
      exchangeCakes.value = res.data.exchangeCakes || []
      pointsRecords.value = res.data.pointsRecords || []
    }
  } catch (e) {
    console.error('加载积分信息失败', e)
  }
}

const handleExchange = async (cake) => {
  try {
    await ElMessageBox.confirm(
      `确定要用 ${cake.pointsExchange} 积分兑换 ${cake.name} 吗？`,
      '提示',
      {
        confirmButtonText: '确认兑换',
        cancelButtonText: '取消',
        type: 'info'
      }
    )
    
    const res = await pointsApi.exchangeCake(cake.id)
    if (res.code === 200) {
      ElMessage.success(res.data?.message || '兑换成功')
      loadPointsInfo()
    }
  } catch (e) {
    if (e !== 'cancel') {
      ElMessage.error(e.message || '兑换失败')
    }
  }
}

onMounted(() => {
  loadPointsInfo()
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

.points-card {
  background: linear-gradient(135deg, #ff6b6b, #ffa502);
  border-radius: 12px;
  padding: 30px;
  color: #fff;
  margin-bottom: 30px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.points-info {
  text-align: center;
}

.points-label {
  font-size: 14px;
  opacity: 0.9;
  margin-bottom: 10px;
}

.points-value {
  font-size: 48px;
  font-weight: bold;
}

.points-tip {
  font-size: 13px;
  opacity: 0.9;
  line-height: 1.8;
  text-align: right;
}

.section-title {
  font-size: 16px;
  color: #333;
  margin: 25px 0 15px;
  padding-bottom: 10px;
  border-bottom: 1px solid #eee;
}

.cake-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 20px;
}

.cake-card {
  cursor: pointer;
  transition: transform 0.3s, box-shadow 0.3s;
}

.cake-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0,0,0,0.1);
}

.cake-image {
  height: 160px;
  overflow: hidden;
  border-radius: 4px 4px 0 0;
}

.cake-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.cake-content {
  padding: 15px;
}

.cake-name {
  font-size: 15px;
  font-weight: bold;
  color: #333;
  margin-bottom: 8px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.cake-price {
  font-size: 13px;
  color: #666;
  margin-bottom: 5px;
}

.cake-points {
  font-size: 14px;
  color: #ff6b6b;
  font-weight: bold;
  margin-bottom: 10px;
}

.exchange-btn {
  width: 100%;
}

.not-enough {
  display: block;
  text-align: center;
  padding: 7px 0;
  color: #999;
  font-size: 13px;
  background: #f5f5f5;
  border-radius: 4px;
}

.record-list {
  margin-top: 15px;
}

.type-earn {
  color: #67c23a;
  font-weight: bold;
}

.type-consume {
  color: #f56c6c;
  font-weight: bold;
}

.points-earn {
  color: #67c23a;
  font-weight: bold;
}

.points-consume {
  color: #f56c6c;
  font-weight: bold;
}
</style>
