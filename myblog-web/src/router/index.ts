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
  { path: "/login", name: "Login", component: () => import("@/views/Login.vue") },
  {
    path: "/",
    component: BlogLayout,
    children: [
      { path: "", name: "BlogHome", component: BlogHome },
      { path: "article/:id", name: "BlogArticleDetail", component: BlogArticleDetail },
      { path: "category/:id", name: "BlogCategory", component: BlogCategory },
      { path: "about", name: "About", component: BlogAbout }
    ]
  },
  {
    path: "/admin",
    component: MainLayout,
    children: [
      { path: "", name: "AdminHome", component: Home, meta: { requiresAuth: true } },
      { path: "articles", name: "Articles", component: ArticleList, meta: { requiresAuth: false } },
      { path: "categories", name: "Categories", component: CategoryList, meta: { requiresAuth: false } },
      { path: "articles/manage", name: "ArticleManage", component: () => import("@/views/ArticleManage.vue"), meta: { requiresAuth: true } },
      { path: "articles/create", name: "ArticleCreate", component: () => import("@/views/ArticleEdit.vue"), meta: { requiresAuth: true } },
      { path: "articles/edit/:id", name: "ArticleEdit", component: () => import("@/views/ArticleEdit.vue"), meta: { requiresAuth: true } },
      { path: "articles/:id", name: "ArticleDetail", component: () => import("@/views/ArticleDetail.vue"), meta: { requiresAuth: false } }
    ]
  }
]

const router = createRouter({ history: createWebHistory(), routes })

router.beforeEach((to, from, next) => {
  if (to.meta.requiresAuth && !isAuthenticated()) {
    next({ name: "Login" })
  } else { next() }
})

export default router