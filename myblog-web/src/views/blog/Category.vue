<template>
  <div>
    <h2>Categories</h2>
    <div class="cg"><el-card v-for="c in categories" :key="c.id" shadow="hover" class="cc" @click="sel(c.id)"><h3>{{ c.name }}</h3><p v-if="c.description" style="color:#666;font-size:14px">{{ c.description }}</p></el-card></div>
    <div v-if="selectedId"><h3 style="margin-top:30px">{{ selectedName }}</h3><div class="al"><el-card v-for="a in articles" :key="a.id" shadow="hover" class="ac" @click="$router.push('/article/'+a.id)"><h4>{{ a.title }}</h4><p style="color:#999;font-size:13px">{{ fmt(a.createTime) }}</p></el-card><p v-if="articles.length===0" style="color:#999;text-align:center;padding:40px">No articles</p></div></div>
  </div>
</template>
<script setup lang="ts">
import { ref, onMounted } from "vue"
import { categoryApi } from "@/api"; import api from "@/api"
const categories = ref<any[]>([]); const articles = ref<any[]>([]); const selectedId = ref<number|null>(null); const selectedName = ref("")
const fmt = (t:string) => t ? t.substring(0,10) : ""
async function sel(id:number) { selectedId.value=id; const c=categories.value.find(x=>x.id===id); selectedName.value=c?.name||""; const r=await api.get("/categories/"+id+"/articles"); articles.value=r.data||[] }
onMounted(async () => { const r=await categoryApi.list(); categories.value=r.data||[]; if(categories.value.length>0) sel(categories.value[0].id) })
</script>
<style scoped>
.cg{display:grid;grid-template-columns:repeat(auto-fill,minmax(200px,1fr));gap:16px;margin-bottom:20px}
.cc{cursor:pointer;transition:transform .2s}.cc:hover{transform:translateY(-2px)}
.ac{cursor:pointer;margin-bottom:10px}.ac:hover{box-shadow:0 4px 12px rgba(0,0,0,.1)}
</style>