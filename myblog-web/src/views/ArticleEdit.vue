<template>
  <div>
    <h2>{{ isEdit ? "编辑文章" : "新增文章" }}</h2>
    <el-form :model="form" label-width="70px" style="max-width:800px">
      <el-form-item label="标题">
        <el-input v-model="form.title" placeholder="文章标题" />
      </el-form-item>
      <el-form-item label="摘要">
        <el-input v-model="form.summary" type="textarea" :rows="2" placeholder="文章摘要（可选）" />
      </el-form-item>
      <el-form-item label="分类">
        <el-select v-model="form.categoryId" placeholder="选择分类" clearable style="width:100%">
          <el-option v-for="c in categories" :key="c.id" :label="c.name" :value="c.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="状态">
        <el-radio-group v-model="form.status">
          <el-radio :value="1">发布</el-radio>
          <el-radio :value="0">草稿</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="内容">
        <el-input v-model="form.content" type="textarea" :rows="18" placeholder="Markdown 内容" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="save" :loading="saving">保存</el-button>
        <el-button @click="$router.back()">取消</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from "vue"
import { useRoute, useRouter } from "vue-router"
import { articleApi, categoryApi } from "@/api"
import { useAuthStore } from "@/stores/auth"
import { ElMessage } from "element-plus"

const route = useRoute()
const router = useRouter()
const auth = useAuthStore()
const categories = ref<any[]>([])
const saving = ref(false)
const isEdit = computed(() => !!route.params.id)

const form = reactive({ title: "", summary: "", content: "", categoryId: null as number | null, status: 1 })

onMounted(async () => {
  try {
    const r = await categoryApi.list()
    categories.value = r.data || []
  } catch {}
  if (isEdit.value) {
    try {
      const r = await articleApi.getById(Number(route.params.id))
      Object.assign(form, r.data)
    } catch { ElMessage.error("加载文章失败") }
  }
})

async function save() {
  if (!form.title || !form.content) {
    ElMessage.warning("标题和内容不能为空")
    return
  }
  saving.value = true
  try {
    if (isEdit.value) {
      await articleApi.update(Number(route.params.id), form)
      ElMessage.success("修改成功")
    } else {
      await articleApi.create({ ...form, userId: auth.userId || 1 })
      ElMessage.success("创建成功")
    }
    router.push("/admin/articles")
  } catch { ElMessage.error("操作失败") }
  finally { saving.value = false }
}
</script>