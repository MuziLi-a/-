import axios from 'axios'
import { ElMessage } from 'element-plus'

const REQUEST_TIMEOUT = 10000
const MAX_RETRIES = 3
const RETRYABLE_METHODS = ['get', 'head', 'options', 'put', 'delete']
const RETRYABLE_STATUS = [502, 503, 504]

const request = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL || '/api',
  timeout: REQUEST_TIMEOUT,
  headers: { 'Content-Type': 'application/json' }
})

function describeError(error) {
  if (error.response) {
    const payload = error.response.data
    if (payload && typeof payload === 'object' && payload.message && payload.code !== 0) {
      return payload.message
    }
    return `请求失败（HTTP ${error.response.status}）`
  }
  if (error.code === 'ECONNABORTED') {
    return '请求超时，请稍后重试'
  }
  return '网络异常，请检查网络连接'
}

request.interceptors.response.use(
  (response) => {
    const payload = response.data
    if (payload && typeof payload === 'object' && 'code' in payload) {
      if (payload.code === 0) {
        return payload.data
      }
      const message = payload.message || '请求失败'
      ElMessage.error(message)
      return Promise.reject(new Error(message))
    }
    return payload
  },
  async (error) => {
    const config = error.config
    const method = (config?.method || '').toLowerCase()
    const status = error.response?.status
    const canRetry = RETRYABLE_METHODS.includes(method) &&
      (!status || RETRYABLE_STATUS.includes(status))

    if (canRetry && config) {
      config.__retryCount = config.__retryCount || 0
      if (config.__retryCount < MAX_RETRIES) {
        config.__retryCount += 1
        await new Promise((resolve) => setTimeout(resolve, 300 * config.__retryCount))
        return request(config)
      }
    }

    if (status === 401) {
      // Hook a real login/refresh flow here when authentication is enabled.
    }

    const message = describeError(error)
    ElMessage.error(message)
    return Promise.reject(new Error(message))
  }
)

export default request
