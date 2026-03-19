export type ApiResponse<T> = {
  success: boolean
  message: string
  data: T
  timestamp: string
}

async function request<T>(path: string, options?: RequestInit): Promise<T> {
  const response = await fetch(path, {
    headers: {
      'Content-Type': 'application/json'
    },
    ...options
  })

  if (!response.ok) {
    throw new Error(`请求失败: ${response.status}`)
  }

  const payload = (await response.json()) as ApiResponse<T>
  if (!payload.success) {
    throw new Error(payload.message || '业务请求失败')
  }
  return payload.data
}

export async function getHealth() {
  return request<Record<string, unknown>>('/api/health')
}

export async function getUserProfile(userId = 1) {
  return request<Record<string, unknown>>(`/api/users/${userId}`)
}

export async function getReminders(userId = 1) {
  return request<Array<Record<string, unknown>>>(`/api/reminders?userId=${userId}`)
}

export async function getEmergencyEvents(userId = 1) {
  return request<Array<Record<string, unknown>>>(`/api/emergency/events?userId=${userId}`)
}

export async function getChatSummaries(userId = 1) {
  return request<Array<Record<string, unknown>>>(`/api/chat/summaries?userId=${userId}`)
}
