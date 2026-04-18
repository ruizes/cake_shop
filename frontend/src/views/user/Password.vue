<template>
  <div class="password-page">
    <h2 class="page-title">修改密码</h2>
    
    <el-form :model="passwordForm" :rules="rules" ref="formRef" label-width="120px" style="max-width: 500px">
      <el-form-item label="原密码" prop="oldPass">
        <el-input
          v-model="passwordForm.oldPass"
          type="password"
          placeholder="请输入原密码"
          show-password
        />
      </el-form-item>
      <el-form-item label="新密码" prop="newPass">
        <el-input
          v-model="passwordForm.newPass"
          type="password"
          placeholder="请输入新密码"
          show-password
        />
      </el-form-item>
      <el-form-item label="确认新密码" prop="confirmPass">
        <el-input
          v-model="passwordForm.confirmPass"
          type="password"
          placeholder="请再次输入新密码"
          show-password
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleSubmit" :loading="loading">
          确认修改
        </el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import * as userApi from '@/api/user'

const formRef = ref(null)
const loading = ref(false)

const validateConfirmPass = (rule, value, callback) => {
  if (value !== passwordForm.newPass) {
    callback(new Error('两次输入的密码不一致'))
  } else {
    callback()
  }
}

const passwordForm = reactive({
  oldPass: '',
  newPass: '',
  confirmPass: ''
})

const rules = {
  oldPass: [{ required: true, message: '请输入原密码', trigger: 'blur' }],
  newPass: [
    { required: true, message: '请输入新密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度为 6-20 个字符', trigger: 'blur' }
  ],
  confirmPass: [
    { required: true, message: '请再次输入新密码', trigger: 'blur' },
    { validator: validateConfirmPass, trigger: 'blur' }
  ]
}

const handleSubmit = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return

  loading.value = true
  try {
    const res = await userApi.changePassword(passwordForm.oldPass, passwordForm.newPass)
    if (res.code === 200) {
      ElMessage.success('密码修改成功')
      passwordForm.oldPass = ''
      passwordForm.newPass = ''
      passwordForm.confirmPass = ''
    }
  } catch (e) {
    ElMessage.error('密码修改失败，请检查原密码是否正确')
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.page-title {
  font-size: 20px;
  color: #333;
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid #eee;
}
</style>
