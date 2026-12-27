import request from '../utils/request'
import type { ApiResponse, AuthUser, LoginPayload, LoginResult } from '../types/auth'

/** 使用账号密码登录，返回后端签发的 JWT。 */
export async function login(payload: LoginPayload): Promise<LoginResult> {
  const response = await request.post<ApiResponse<LoginResult>>('/auth/login', payload)
  return response.data.data
}

/** 使用请求拦截器附加的 Bearer Token 查询当前用户。 */
export async function getCurrentUser(): Promise<AuthUser> {
  const response = await request.get<ApiResponse<AuthUser>>('/auth/me')
  return response.data.data
}

/** 通知后端注销或吊销当前 Token（如果后端提供此接口）。 */
export async function logout(): Promise<void> {
  await request.post<ApiResponse<null>>('/auth/logout')
}
