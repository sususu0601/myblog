import { defineStore } from "pinia"
import { ref } from "vue"
import { getToken, setToken, removeToken, decodeToken } from "@/utils/auth"

export const useAuthStore = defineStore("auth", () => {
  const token = ref(getToken())
  const username = ref(localStorage.getItem("myblog_username") || "")
  const userId = ref(Number(localStorage.getItem("myblog_userId") || "0"))

  function login(newToken: string) {
    token.value = newToken
    setToken(newToken)
    const decoded = decodeToken(newToken)
    if (decoded) {
      username.value = decoded.sub || ""
      userId.value = decoded.userId || 0
      localStorage.setItem("myblog_username", username.value)
      localStorage.setItem("myblog_userId", String(userId.value))
    }
  }

  function logout() {
    token.value = null
    username.value = ""
    userId.value = 0
    removeToken()
    localStorage.removeItem("myblog_username")
    localStorage.removeItem("myblog_userId")
  }

  return { token, username, userId, login, logout }
})
