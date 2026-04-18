<template>
  <div class="users-page">
    <h2 class="page-title">用户管理</h2>

    <el-table :data="users" style="width: 100%" v-loading="loading">
      <el-table-column prop="id" label="ID" width="100" />
      <el-table-column prop="username" label="用户名" width="120" />
      <el-table-column prop="name" label="姓名" width="120" />
      <el-table-column prop="phone" label="手机号" width="150" />
      <el-table-column prop="email" label="邮箱" width="180" />
      <el-table-column prop="userGroup" label="角色" width="100">
        <template #default="scope">
          <el-tag :type="scope.row.userGroup === 'ROLE_ADMIN' ? 'danger' : 'primary'">
            {{ scope.row.userGroup === 'ROLE_ADMIN' ? '管理员' : '普通用户' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="address" label="地址" show-overflow-tooltip />
      <el-table-column label="操作" width="150">
        <template #default="scope">
          <el-button type="primary" size="small" @click="handleEdit(scope.row)">
            编辑
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" title="编辑用户" width="500px">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="用户名">
          <el-input v-model="form.username" disabled />
        </el-form-item>
        <el-form-item label="姓名" prop="name">
          <el-input v-model="form.name" placeholder="请输入姓名" />
        </el-form-item>
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="form.phone" placeholder="请输入手机号" />
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="form.email" placeholder="请输入邮箱" />
        </el-form-item>
        <el-form-item label="性别">
          <el-radio-group v-model="form.gender">
            <el-radio label="男">男</el-radio>
            <el-radio label="女">女</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="年龄">
          <el-input-number v-model="form.age" :min="1" :max="150" />
        </el-form-item>
        <el-form-item label="管理员">
          <el-switch
            v-model="isAdmin"
            active-text="是"
            inactive-text="否"
          />
        </el-form-item>
        <el-form-item label="地址">
          <el-input
            v-model="form.address"
            type="textarea"
            :rows="2"
            placeholder="请输入地址"
          />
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
const users = ref([])
const dialogVisible = ref(false)
const formRef = ref(null)

const form = reactive({
  id: null,
  username: '',
  name: '',
  phone: '',
  email: '',
  gender: '男',
  age: 18,
  address: '',
  userGroup: 'ROLE_USER'
})

const isAdmin = computed({
  get: () => form.userGroup === 'ROLE_ADMIN',
  set: (val) => {
    form.userGroup = val ? 'ROLE_ADMIN' : 'ROLE_USER'
  }
})

const rules = {
  name: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
  ],
  email: [
    { type: 'email', message: '请输入正确的邮箱地址', trigger: 'blur' }
  ]
}

const loadUsers = async () => {
  loading.value = true
  try {
    const res = await manageApi.getAllUsers()
    if (res.code === 200) {
      users.value = res.data || []
    }
  } catch (e) {
    ElMessage.error('加载用户列表失败')
  } finally {
    loading.value = false
  }
}

const handleEdit = (row) => {
  form.id = row.id
  form.username = row.username
  form.name = row.name || ''
  form.phone = row.phone || ''
  form.email = row.email || ''
  form.gender = row.gender || '男'
  form.age = row.age || 18
  form.address = row.address || ''
  form.userGroup = row.userGroup || 'ROLE_USER'
  dialogVisible.value = true
}

const handleSave = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return

  saving.value = true
  try {
    const data = {
      id: form.id,
      name: form.name,
      phone: form.phone,
      email: form.email,
      gender: form.gender,
      age: form.age,
      address: form.address,
      userGroup: form.userGroup
    }
    const res = await manageApi.updateUser(data)
    if (res.code === 200) {
      ElMessage.success('保存成功')
      dialogVisible.value = false
      loadUsers()
    }
  } catch (e) {
    ElMessage.error('保存失败')
  } finally {
    saving.value = false
  }
}

onMounted(() => {
  loadUsers()
})
</script>

<style scoped>
.page-title {
  font-size: 20px;
  color: #333;
  margin-bottom: 20px;
}
</style>
