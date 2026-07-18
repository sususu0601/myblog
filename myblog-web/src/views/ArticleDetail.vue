<template>
  <div v-if="article" style="max-width:800px">
    <h2>{{ article.title }}</h2>
    <div style="color:#999;margin-bottom:20px;font-size:14px">
      <span>分类：{{ catName }}</span>
      <span style="margin-left:20px">{{ formatTime(article.createTime) }}</span>
      <el-tag :type="article.status===1?'success':'info'" size="small" style="margin-left:10px">
        {{ article.status===1?"发布":"草稿" }}
      </el-tag>
    </div>
    <el-divider />
    <div style="white-space:pre-wrap;line-height:1.8;font-size:15px">{{ article.content }}</div>
    <div style="margin-top:30px">
      <el-button @click="$router.push('/admin/articles')">返回列表</el-button>
      <el-button type="primary" @click="$router.push('/admin/articles/edit/'+article.id)">编辑</el-button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from "vue"
import { useRoute } from "vue-router"
import { articleApi, categoryApi } from "@/api"

const route = useRoute()
const article = ref<any>(null)
const catName = ref("")

function formatTime(t: string) {
  return t ? t.substring(0, 16).replace("T", " ") : ""
}

onMounted(async () => {
  try {
    const r = await articleApi.getById(Number(route.params.id))
    article.value = r.data
    if (r.data.categoryId) {
      const c = await categoryApi.getById(r.data.categoryId)
      catName.value = c.data?.name || ""
    }
  } catch {}
})
</script>