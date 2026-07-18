<template>
  <div class="login-wrap">
    <el-card class="login-card" shadow="always">
      <h2 style="text-align:center;margin-bottom:24px">MyBlog 登录</h2>
      <el-form :model="form" label-width="0">
        <el-form-item>
          <el-input v-model="form.username" placeholder="用户名" size="large" :prefix-icon="User" />
        </el-form-item>
        <el-form-item>
          <el-input v-model="form.password" type="password" placeholder="密码" size="large" :prefix-icon="Lock" show-password />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleLogin" :loading="loading" style="width:100%" size="large">登 录</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from "vue"
import { useRouter } from "vue-router"
import { authApi } from "@/api"
import { useAuthStore } from "@/stores/auth"
import { ElMessage } from "element-plus"
import { User, Lock } from "@element-plus/icons-vue"

const router = useRouter()
const auth = useAuthStore()
const loading = ref(false)
const form = reactive({ username: "", password: "" })

async function handleLogin() {
  if (!form.username || !form.password) {
    ElMessage.warning("请输入用户名和密码")
    return
  }
  loading.value = true
  try {
    const res = await authApi.login(form.username, form.password)
    auth.login(res.data.token)
    ElMessage.success("登录成功")
    router.push("/")
  } catch {
    ElMessage.error("用户名或密码错误")
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-wrap { display:flex;justify-content:center;align-items:center;min-height:100vh;background:#f0f2f5 }
.login-card { width:420px }
</style>
