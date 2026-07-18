<template>
  <div class="ad" v-if="article">
    <img v-if="article.cover" :src="article.cover" class="dc" />
    <h1>{{ article.title }}</h1>
    <div class="dm"><el-tag size="small">{{ catName }}</el-tag><span style="color:#999;font-size:14px">{{ fmt(article.createTime) }}</span></div>
    <el-divider />
    <MdPreview :modelValue="article.content" />
  </div>
</template>
<script setup lang="ts">
import { ref, onMounted } from "vue"
import { useRoute } from "vue-router"
import { articleApi, categoryApi } from "@/api"
import { MdPreview } from "md-editor-v3"; import "md-editor-v3/lib/style.css"
const route = useRoute(); const article = ref<any>(null); const catName = ref("")
const fmt = (t:string) => t ? t.substring(0,16).replace("T"," ") : ""
onMounted(async () => {
  const r = await articleApi.getById(Number(route.params.id)); article.value = r.data
  if (r.data.categoryId) { const c = await categoryApi.getById(r.data.categoryId); catName.value = c.data?.name||"" }
})
</script>
<style scoped>
.ad{max-width:800px;margin:0 auto;background:#fff;padding:40px;border-radius:12px;box-shadow:0 1px 4px rgba(0,0,0,.06)}
.dc{width:100%;max-height:400px;object-fit:cover;border-radius:8px;margin-bottom:24px}
.dm{display:flex;align-items:center;gap:16px;margin-bottom:10px}
</style>