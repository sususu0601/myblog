export function getToken(): string | null {
  return localStorage.getItem("myblog_token")
}

export function setToken(token: string): void {
  localStorage.setItem("myblog_token", token)
}

export function removeToken(): void {
  localStorage.removeItem("myblog_token")
}

export function isAuthenticated(): boolean {
  return !!getToken()
}

export function decodeToken(token: string): any {
  try {
    const payload = token.split(".")[1]
    return JSON.parse(atob(payload))
  } catch {
    return null
  }
}
