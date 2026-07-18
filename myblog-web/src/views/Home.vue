<template>
  <div>
    <h2 style="margin-bottom: 20px">欢迎使用 MyBlog 管理后台</h2>
    <el-row :gutter="20">
      <el-col :span="8">
        <el-card shadow="hover">
          <template #header>
            <div style="display:flex;justify-content:space-between;align-items:center">
              <span>文章总数</span>
              <el-icon :size="24" color="#409eff"><Document /></el-icon>
            </div>
          </template>
          <h2 style="font-size:36px;margin:10px 0;color:#409eff">{{ stats.articles }}</h2>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card shadow="hover">
          <template #header>
            <div style="display:flex;justify-content:space-between;align-items:center">
              <span>分类总数</span>
              <el-icon :size="24" color="#67c23a"><Collection /></el-icon>
            </div>
          </template>
          <h2 style="font-size:36px;margin:10px 0;color:#67c23a">{{ stats.categories }}</h2>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card shadow="hover">
          <template #header>
            <div style="display:flex;justify-content:space-between;align-items:center">
              <span>API 状态</span>
              <el-icon :size="24" :color="apiStatus === 'ok' ? '#67c23a' : '#f56c6c'"><Connection /></el-icon>
            </div>
          </template>
          <h2 style="font-size:36px;margin:10px 0;color:green">{{ apiStatus === 'ok' ? '正常' : '异常' }}</h2>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from "vue"
import { articleApi, categoryApi } from "@/api"
import { Document, Collection, Connection } from "@element-plus/icons-vue"

const stats = ref({ articles: 0, categories: 0 })
const apiStatus = ref("loading")

onMounted(async () => {
  try {
    const [a, c] = await Promise.all([
      articleApi.list(),
      categoryApi.list()
    ])
    stats.value.articles = (a.data || []).length
    stats.value.categories = (c.data || []).length
    apiStatus.value = "ok"
  } catch {
    apiStatus.value = "error"
  }
})
</script>