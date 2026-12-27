const TOKEN_STORAGE_KEY = 'dashboard_access_token'

/** 读取当前标签页保存的 JWT。 */
export function getAccessToken(): string | null {
  return sessionStorage.getItem(TOKEN_STORAGE_KEY)
}

/** 保存 JWT；sessionStorage 在关闭标签页后自动清除。 */
export function saveAccessToken(token: string): void {
  sessionStorage.setItem(TOKEN_STORAGE_KEY, token)
}

/** 清除 JWT，完成前端退出登录。 */
export function removeAccessToken(): void {
  sessionStorage.removeItem(TOKEN_STORAGE_KEY)
}
