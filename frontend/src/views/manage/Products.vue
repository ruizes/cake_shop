<template>
  <div class="products-page">
    <div class="page-header">
      <h2 class="page-title">商品管理</h2>
      <el-button type="primary" @click="handleAdd">
        <el-icon><Plus /></el-icon> 新增商品
      </el-button>
    </div>

    <el-table :data="products" style="width: 100%" v-loading="loading">
      <el-table-column prop="id" label="ID" width="100" />
      <el-table-column label="商品图片" width="100">
        <template #default="scope">
          <el-image
            :src="scope.row.img || defaultImage"
            :alt="scope.row.name"
            fit="cover"
            class="product-thumb"
          />
        </template>
      </el-table-column>
      <el-table-column prop="name" label="商品名称" />
      <el-table-column prop="category" label="分类" width="120" />
      <el-table-column prop="price" label="价格" width="100">
        <template #default="scope">
          <span style="color: #ff6b6b; font-weight: bold">¥{{ scope.row.price }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态" width="100">
        <template #default="scope">
          <el-tag :type="scope.row.status === 'normal' ? 'success' : 'danger'">
            {{ scope.row.status === 'normal' ? '上架' : '下架' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="热门推荐" width="100">
        <template #default="scope">
          <el-tag v-if="scope.row.banner === 'on'" type="warning">是</el-tag>
          <el-tag v-else type="info">否</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200">
        <template #default="scope">
          <el-button type="primary" size="small" @click="handleEdit(scope.row)">
            编辑
          </el-button>
          <el-button
            :type="scope.row.status === 'normal' ? 'warning' : 'success'"
            size="small"
            @click="handleToggleStatus(scope.row)"
          >
            {{ scope.row.status === 'normal' ? '下架' : '上架' }}
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="600px">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="商品名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入商品名称" />
        </el-form-item>
        <el-form-item label="分类" prop="category">
          <el-input v-model="form.category" placeholder="请输入分类" />
        </el-form-item>
        <el-form-item label="价格" prop="price">
          <el-input-number v-model="form.price" :min="0" :precision="2" style="width: 100%" />
        </el-form-item>
        <el-form-item label="图片地址">
          <el-input v-model="form.img" placeholder="请输入图片URL" />
        </el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="form.status">
            <el-radio label="normal">上架</el-radio>
            <el-radio label="disabled">下架</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="热门推荐">
          <el-switch v-model="isBanner" active-text="是" inactive-text="否" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSave" :loading="saving">
          保存
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import * as manageApi from '@/api/manage'

const loading = ref(false)
const saving = ref(false)
const products = ref([])
const dialogVisible = ref(false)
const formRef = ref(null)
const isEdit = ref(false)

const defaultImage = 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=delicious%20cake%20dessert%20sweet%20food&image_size=square'

const form = reactive({
  id: null,
  name: '',
  category: '',
  price: 0,
  img: '',
  status: 'normal',
  banner: 'off'
})

const isBanner = computed({
  get: () => form.banner === 'on',
  set: (val) => {
    form.banner = val ? 'on' : 'off'
  }
})

const rules = {
  name: [{ required: true, message: '请输入商品名称', trigger: 'blur' }],
  category: [{ required: true, message: '请输入分类', trigger: 'blur' }],
  price: [{ required: true, message: '请输入价格', trigger: 'blur' }]
}

const dialogTitle = computed(() => isEdit.value ? '编辑商品' : '新增商品')

const loadProducts = async () => {
  loading.value = true
  try {
    const res = await manageApi.getAllProducts()
    if (res.code === 200) {
      products.value = res.data || []
    }
  } catch (e) {
    ElMessage.error('加载商品列表失败')
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  isEdit.value = false
  form.id = null
  form.name = ''
  form.category = ''
  form.price = 0
  form.img = ''
  form.status = 'normal'
  form.banner = 'off'
  dialogVisible.value = true
}

const handleEdit = (row) => {
  isEdit.value = true
  form.id = row.id
  form.name = row.name
  form.category = row.category
  form.price = row.price
  form.img = row.img || ''
  form.status = row.status
  form.banner = row.banner
  dialogVisible.value = true
}

const handleToggleStatus = async (row) => {
  try {
    const res = await manageApi.toggleProductStatus(row.id)
    if (res.code === 200) {
      ElMessage.success('状态更新成功')
      loadProducts()
    }
  } catch (e) {
    ElMessage.error('状态更新失败')
  }
}

const handleSave = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return

  saving.value = true
  try {
    const data = { ...form }
    if (data.id) {
      data.id = data.id.toString()
    }
    const res = await manageApi.saveProduct(data)
    if (res.code === 200) {
      ElMessage.success('保存成功')
      dialogVisible.value = false
      loadProducts()
    }
  } catch (e) {
    ElMessage.error('保存失败')
  } finally {
    saving.value = false
  }
}

onMounted(() => {
  loadProducts()
})
</script>

<style scoped>
.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.page-title {
  font-size: 20px;
  color: #333;
  margin: 0;
}

.product-thumb {
  width: 60px;
  height: 60px;
  border-radius: 4px;
}
</style>
