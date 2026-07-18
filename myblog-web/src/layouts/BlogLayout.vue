<template>
  <div>
    <el-header class="bh">
      <div class="bi">
        <router-link to="/" class="bl">MyBlog</router-link>
        <el-menu mode="horizontal" :ellipsis="false" router style="border:none">
          <el-menu-item index="/">Home</el-menu-item>
          <el-menu-item index="/about">About</el-menu-item>
          <el-menu-item v-if="auth.username" index="/admin">Admin</el-menu-item>
          <el-menu-item v-else index="/login">Login</el-menu-item>
        </el-menu>
      </div>
    </el-header>
    <el-main class="bm"><router-view /></el-main>
  </div>
</template>
<script setup lang="ts">
import { useAuthStore } from "@/stores/auth"
const auth = useAuthStore()
</script>
<style>
.bh{background:#fff;box-shadow:0 2px 8px rgba(0,0,0,.06);position:sticky;top:0;z-index:100}
.bi{max-width:1200px;margin:0 auto;display:flex;align-items:center;justify-content:space-between}
.bl{font-size:22px;font-weight:700;color:#409eff;text-decoration:none}
.bm{max-width:1200px;margin:0 auto;padding:24px;min-height:calc(100vh-60px);background:#f5f5f5}
</style>