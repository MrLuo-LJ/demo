/** 后端认证接口返回的当前用户信息。 */
export interface AuthUser {
  id: number | string
  username: string
  displayName?: string
  roles?: string[]
}

/** 后端统一 API 响应格式。 */
export interface ApiResponse<T> {
  code: number
  msg: string
  data: T
}

/** 登录接口提交的账号密码。 */
export interface LoginPayload {
  username: string
  password: string
}

/** 登录成功后后端返回的 JWT 与可选用户资料。 */
export interface LoginResult {
  token: string
  user?: AuthUser
  tokenType?: string
  expiresIn?: number
}
