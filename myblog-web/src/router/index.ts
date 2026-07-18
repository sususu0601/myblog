import { createRouter, createWebHistory } from "vue-router"
import MainLayout from "@/layouts/MainLayout.vue"
import Home from "@/views/Home.vue"
import ArticleList from "@/views/ArticleList.vue"
import CategoryList from "@/views/CategoryList.vue"
import { isAuthenticated } from "@/utils/auth"
import BlogLayout from "@/layouts/BlogLayout.vue"
import BlogHome from "@/views/blog/Home.vue"
import BlogArticleDetail from "@/views/blog/ArticleDetail.vue"
import BlogCategory from "@/views/blog/Category.vue"
import BlogAbout from "@/views/blog/About.vue"


const routes = [
  {
    path: "/login",
    name: "Login",
    component: () => import("@/views/Login.vue")
  },
  {
    path: "/",
    component: MainLayout,
    children: [
      { path: "", name: "Home", component: Home },
      { path: "articles", name: "Articles", component: ArticleList },
      { path: "categories", name: "Categories", component: CategoryList },
      { path: "admin/articles", name: "ArticleManage", component: () => import("@/views/ArticleManage.vue"), meta: { requiresAuth: true } },
      { path: "admin/articles/create", name: "ArticleCreate", component: () => import("@/views/ArticleEdit.vue"), meta: { requiresAuth: true } },
      { path: "admin/articles/edit/:id", name: "ArticleEdit", component: () => import("@/views/ArticleEdit.vue"), meta: { requiresAuth: true } },
      { path: "admin/articles/:id", name: "ArticleDetail", component: () => import("@/views/ArticleDetail.vue"), meta: { requiresAuth: true } }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  if (to.meta.requiresAuth && !isAuthenticated()) {
    next({ name: "Login" })
  } else {
    next()
  }
})

export default router
