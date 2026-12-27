import { defineStore } from 'pinia'
import { ref } from 'vue'
import { getCurrentUser } from '../api/auth'
import type { AuthUser } from '../types/auth'
import { getAccessToken, removeAccessToken, saveAccessToken } from '../utils/token'

const USER_STORAGE_KEY = 'dashboard_auth_user'

/** 从 sessionStorage 恢复展示用户；路由守卫仍会向后端重新校验 Token。 */
function readStoredUser(): AuthUser | null {
  const rawUser = sessionStorage.getItem(USER_STORAGE_KEY)
  if (!rawUser) return null
  try {
    const user = JSON.parse(rawUser) as AuthUser
    return user && typeof user.username === 'string' ? user : null
  } catch {
    sessionStorage.removeItem(USER_STORAGE_KEY)
    return null
  }
}

/** Pinia 认证 Store：集中管理 JWT、当前用户和会话恢复流程。 */
export const useAuthStore = defineStore('auth', () => {
  const currentUser = ref<AuthUser | null>(readStoredUser())
  const accessToken = ref<string | null>(getAccessToken())
  const authChecked = ref(false)
  let sessionCheck: Promise<AuthUser | null> | null = null

  /** 保存登录接口签发的 JWT。 */
  function setAccessToken(token: string): void {
    saveAccessToken(token)
    accessToken.value = token
    authChecked.value = false
  }

  /** 更新当前用户资料并持久化到当前标签页。 */
  function setCurrentUser(user: AuthUser): void {
    currentUser.value = user
    sessionStorage.setItem(USER_STORAGE_KEY, JSON.stringify(user))
    authChecked.value = true
  }

  /** 注销时清除内存状态和 sessionStorage 中的认证数据。 */
  function clearAuth(): void {
    currentUser.value = null
    accessToken.value = null
    authChecked.value = true
    removeAccessToken()
    sessionStorage.removeItem(USER_STORAGE_KEY)
  }

  /** 首次进入受保护页面时用 JWT 向服务端确认用户仍有效。 */
  async function ensureSession(): Promise<AuthUser | null> {
    if (authChecked.value) return currentUser.value
    if (!accessToken.value) {
      clearAuth()
      return null
    }
    if (sessionCheck) return sessionCheck

    sessionCheck = getCurrentUser()
      .then((user) => {
        setCurrentUser(user)
        return user
      })
      .catch(() => {
        clearAuth()
        return null
      })
      .finally(() => {
        authChecked.value = true
        sessionCheck = null
      })
    return sessionCheck
  }

  return { currentUser, accessToken, authChecked, setAccessToken, setCurrentUser, clearAuth, ensureSession }
})
