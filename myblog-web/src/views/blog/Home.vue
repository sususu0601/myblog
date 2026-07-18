<template>
  <div>
    <h1 style="text-align:center;margin:40px 0 30px;font-size:28px">MyBlog</h1>
    <div v-if="loading" style="text-align:center;padding:60px"><el-icon class="is-loading" :size="32"><Loading /></el-icon></div>
    <div v-else class="ag">
      <el-card v-for="a in articles" :key="a.id" shadow="hover" class="ac" @click="$router.push('/article/'+a.id)">
        <img v-if="a.cover" :src="a.cover" class="cc" />
        <div class="cb"><h3>{{ a.title }}</h3><p class="cs">{{ a.summary }}</p>
          <div class="cm"><el-tag size="small">{{ catName(a.categoryId) }}</el-tag><span style="color:#999;font-size:13px">{{ fmt(a.createTime) }}</span></div>
        </div>
      </el-card>
    </div>
  </div>
</template>
<script setup lang="ts">
import { ref, onMounted } from "vue"
import { articleApi, categoryApi } from "@/api"
import { Loading } from "@element-plus/icons-vue"
const articles = ref<any[]>([]); const catMap = ref<Record<number,string>>({}); const loading = ref(true)
const catName = (id:number|null) => id ? catMap.value[id]||"Uncategorized" : "Uncategorized"
const fmt = (t:string) => t ? t.substring(0,10) : ""
onMounted(async () => {
  try { const [a,c] = await Promise.all([articleApi.list(),categoryApi.list()]); articles.value = a.data||[]; const m:Record<number,string>={};(c.data||[]).forEach((x:any)=>{m[x.id]=x.name}); catMap.value=m } catch {} finally { loading.value=false }
})
</script>
<style scoped>
.ag{display:grid;grid-template-columns:repeat(auto-fill,minmax(320px,1fr));gap:20px}
.ac{cursor:pointer;transition:transform .2s,box-shadow .2s}
.ac:hover{transform:translateY(-4px);box-shadow:0 8px 25px rgba(0,0,0,.1)}
.cc{width:100%;height:180px;object-fit:cover;border-radius:4px 4px 0 0}
.cb{padding:16px}.cb h3{margin:0 0 8px;font-size:18px;color:#333}
.cs{color:#666;font-size:14px;margin:0 0 12px;display:-webkit-box;-webkit-line-clamp:2;-webkit-box-orient:vertical;overflow:hidden}
.cm{display:flex;justify-content:space-between;align-items:center}
</style>