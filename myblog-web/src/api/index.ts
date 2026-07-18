import axios from "axios"
import { getToken } from "@/utils/auth"

const api = axios.create({
  baseURL: "/api",
  timeout: 10000
})

api.interceptors.request.use(config => {
  const token = getToken()
  if (token) {
    config.headers.Authorization = "Bearer " + token
  }
  return config
})

export default api

export const authApi = {
  login: (username: string, password: string) => api.post("/login", { username, password })
}

export const articleApi = {
  list: () => api.get("/articles"),
  getById: (id: number) => api.get("/articles/" + id),
  create: (data: any) => api.post("/articles", data),
  update: (id: number, data: any) => api.put("/articles/" + id, data),
  delete: (id: number) => api.delete("/articles/" + id)
}

export const categoryApi = {
  list: () => api.get("/categories"),
  getById: (id: number) => api.get("/categories/" + id)
}