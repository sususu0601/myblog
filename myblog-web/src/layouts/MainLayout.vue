<template>
  <el-container style="min-height: 100vh">
    <el-header class="header">
      <div style="display:flex;align-items:center;justify-content:space-between;width:100%">
        <h2 class="title">MyBlog 管理后台</h2>
        <div v-if="auth.username" style="display:flex;align-items:center;gap:12px">
          <el-tag type="info" effect="plain" style="color:#fff;background:transparent;border-color:rgba(255,255,255,.3)">
            <el-icon style="margin-right:4px"><User /></el-icon>{{ auth.username }}
          </el-tag>
          <el-button size="small" plain @click="handleLogout" style="color:#fff;border-color:rgba(255,255,255,.5)">退出</el-button>
        </div>
        <el-button v-else size="small" plain @click="$router.push('/login')" style="color:#fff;border-color:rgba(255,255,255,.5)">登录</el-button>
      </div>
    </el-header>
    <el-container>
      <el-aside width="200px" class="sidebar">
        <el-menu :router="true" default-active="/" class="menu">
          <el-menu-item index="/admin">
            <el-icon><HomeFilled /></el-icon>
            <span>首页</span>
          </el-menu-item>
          <el-menu-item index="/admin/articles">
            <el-icon><Document /></el-icon>
            <span>文章列表</span>
          </el-menu-item>
          <el-menu-item index="/admin/articles/manage">
            <el-icon><Edit /></el-icon>
            <span>文章管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/categories">
            <el-icon><Collection /></el-icon>
            <span>分类管理</span>
          </el-menu-item>
        </el-menu>
      </el-aside>
      <el-main class="main-content">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup lang="ts">
import { useAuthStore } from "@/stores/auth"
import { useRouter } from "vue-router"
import { ElMessage } from "element-plus"

const auth = useAuthStore()
const router = useRouter()

function handleLogout() {
  auth.logout()
  ElMessage.success("已退出")
  router.push("/login")
}

import { HomeFilled, Document, Collection, Edit, User } from "@element-plus/icons-vue"
</script>

<style scoped>
.header {
  background: #409eff;
  color: white;
  display: flex;
  align-items: center;
  box-shadow: 0 2px 8px rgba(0,0,0,.1);
}
.title { margin: 0; font-size: 20px; letter-spacing: 2px; }
.sidebar { background: #f5f7fa; border-right: 1px solid #e4e7ed; }
.menu { border-right: none; }
.main-content { background: #f0f2f5; min-height: calc(100vh - 60px); }
</style>

