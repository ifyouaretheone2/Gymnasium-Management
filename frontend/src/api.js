const BASE_URL = 'http://localhost:8081/api'

async function request(path, options = {}) {
  const response = await fetch(`${BASE_URL}${path}`, {
    headers: { 'Content-Type': 'application/json' },
    ...options
  })

  if (!response.ok) {
    throw new Error('请求失败')
  }
  return response.json()
}

export const api = {
  getDashboard: () => request('/dashboard'),
  getVenues: () => request('/venues'),
  getMembers: () => request('/members'),
  getBookings: () => request('/bookings'),
  addVenue: (payload) => request('/venues', { method: 'POST', body: JSON.stringify(payload) }),
  addMember: (payload) => request('/members', { method: 'POST', body: JSON.stringify(payload) }),
  addBooking: (payload) => request('/bookings', { method: 'POST', body: JSON.stringify(payload) })
}
