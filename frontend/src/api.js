const BASE_URL = 'http://localhost:8081/api'

async function request(path, options = {}) {
  try {
    const controller = new AbortController()
    const timeoutId = setTimeout(() => controller.abort(), 10000)

    const response = await fetch(`${BASE_URL}${path}`, {
      headers: { 'Content-Type': 'application/json' },
      signal: controller.signal,
      ...options
    })

    clearTimeout(timeoutId)

    if (!response.ok) {
      const errorText = await response.text().catch(() => '')
      throw new Error(`HTTP ${response.status}: ${response.statusText}${errorText ? ` - ${errorText}` : ''}`)
    }
    
    return response.json()
  } catch (error) {
    if (error.name === 'AbortError') {
      throw new Error('请求超时，请检查网络连接')
    }
    if (error.message.includes('Failed to fetch') || error.message.includes('net::')) {
      throw new Error('无法连接到服务器，请确保后端服务已启动 (http://localhost:8081)')
    }
    throw error
  }
}

export const api = {
  getDashboard: async () => {
    try {
      return await request('/dashboard')
    } catch (error) {
      console.warn('[API] getDashboard 失败:', error.message)
      return { totalVenues: 0, totalMembers: 0, totalBookings: 0, activeBookings: 0 }
    }
  },
  
  getVenues: async () => {
    try {
      return await request('/venues')
    } catch (error) {
      console.warn('[API] getVenues 失败:', error.message)
      return []
    }
  },
  
  getMembers: async () => {
    try {
      return await request('/members')
    } catch (error) {
      console.warn('[API] getMembers 失败:', error.message)
      return []
    }
  },
  
  getBookings: async () => {
    try {
      return await request('/bookings')
    } catch (error) {
      console.warn('[API] getBookings 失败:', error.message)
      return []
    }
  },
  
  addVenue: async (payload) => {
    return await request('/venues', { 
      method: 'POST', 
      body: JSON.stringify(payload) 
    })
  },
  
  addMember: async (payload) => {
    return await request('/members', { 
      method: 'POST', 
      body: JSON.stringify(payload) 
    })
  },
  
  addBooking: async (payload) => {
    return await request('/bookings', { 
      method: 'POST', 
      body: JSON.stringify(payload) 
    })
  }
}
