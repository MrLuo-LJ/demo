import axios from 'axios'
import { getAccessToken } from './token'

/** Axios 实例：通过同源代理访问后端，并自动添加 JWT Bearer 请求头。 */
const request = axios.create({
  baseURL: '/api',
  timeout: 10000,
})

request.interceptors.request.use((config) => {
  const token = getAccessToken()
  if (token) config.headers.set('Authorization', `Bearer ${token}`)
  return config
})

export default request
