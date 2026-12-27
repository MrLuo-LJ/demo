import request from '../utils/request'
import type { ApiResponse } from '../types/auth'
import type { DashboardData } from '../types/dashboard'

/** 获取大屏指标数据；Axios 响应体外层为统一 ApiResponse。 */
export async function getDashboard(): Promise<DashboardData> {
  const response = await request.get<ApiResponse<DashboardData>>('/dashboard')
  return response.data.data
}
