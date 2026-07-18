import { createRouter, createWebHistory } from "vue-router"
import MainLayout from "@/layouts/MainLayout.vue"
import Home from "@/views/Home.vue"
import ArticleList from "@/views/ArticleList.vue"
import CategoryList from "@/views/CategoryList.vue"
import Login from "@/views/Login.vue"
import ArticleManage from "@/views/ArticleManage.vue"
import ArticleEdit from "@/views/ArticleEdit.vue"
import ArticleDetail from "@/views/ArticleDetail.vue"
import { isAuthenticated } from "@/utils/auth"

const routes = [
  {
    path: "/login",
    name: "Login",
    component: Login
  },
  {
    path: "/",
    component: MainLayout,
    children: [
      { path: "", name: "Home", component: Home },
      { path: "articles", name: "Articles", component: ArticleList },
      { path: "categories", name: "Categories", component: CategoryList },
      { path: "admin/articles", name: "ArticleManage", component: ArticleManage, meta: { requiresAuth: true } },
      { path: "admin/articles/create", name: "ArticleCreate", component: ArticleEdit, meta: { requiresAuth: true } },
      { path: "admin/articles/edit/:id", name: "ArticleEdit", component: ArticleEdit, meta: { requiresAuth: true } },
      { path: "admin/articles/:id", name: "ArticleDetail", component: ArticleDetail, meta: { requiresAuth: true } }
    ]
  }
]

router.beforeEach((to, from, next) => {
  if (to.meta.requiresAuth && !isAuthenticated()) {
    next({ name: "Login" })
  } else {
    next()
  }
})

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router