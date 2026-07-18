<template>
  <div>
    <div style="display:flex;justify-content:space-between;align-items:center;margin-bottom:20px">
      <h2 style="margin:0">文章管理</h2>
      <el-button type="primary" @click="$router.push('/admin/articles/create')">新增文章</el-button>
    </div>

    <el-table :data="articles" stripe v-loading="loading" style="width:100%">
      <el-table-column prop="id" label="ID" width="70" />
      <el-table-column prop="title" label="标题" min-width="200" />
      <el-table-column label="分类" width="100">
        <template #default="{ row }">{{ catName(row.categoryId) }}</template>
      </el-table-column>
      <el-table-column label="状态" width="80">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'info'" size="small">
            {{ row.status === 1 ? "发布" : "草稿" }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="时间" width="175" />
      <el-table-column label="操作" width="210" fixed="right">
        <template #default="{ row }">
          <el-button size="small" @click="$router.push('/admin/articles/'+row.id)">查看</el-button>
          <el-button size="small" @click="$router.push('/admin/articles/edit/'+row.id)">编辑</el-button>
          <el-popconfirm title="确认删除此文章?" @confirm="doDelete(row.id)">
            <template #reference>
              <el-button size="small" type="danger">删除</el-button>
            </template>
          </el-popconfirm>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from "vue"
import { articleApi, categoryApi } from "@/api"
import { ElMessage } from "element-plus"

const articles = ref<any[]>([])
const catMap = ref<Record<number,string>>({})
const loading = ref(false)

function catName(id: number | null) {
  return id ? catMap.value[id] || "未分类" : "未分类"
}

async function load() {
  loading.value = true
  try {
    const [a, c] = await Promise.all([articleApi.list(), categoryApi.list()])
    articles.value = a.data || []
    const m: Record<number,string> = {}
    ;(c.data || []).forEach((x: any) => { m[x.id] = x.name })
    catMap.value = m
  } catch { ElMessage.error("加载失败") }
  finally { loading.value = false }
}

async function doDelete(id: number) {
  try {
    await articleApi.delete(id)
    ElMessage.success("已删除")
    load()
  } catch { ElMessage.error("删除失败") }
}

onMounted(load)
</script>