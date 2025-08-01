import api from './http'

export const login = async (username, password) => {
  const response = await api.post('/biz-auth-new/login', { username, password })
  return response.data
}

export const register = async (username, password, nickname) => {
  const response = await api.post('/biz-auth-new/register', { username, password, nickname })
  return response.data
}

export const addAdministrator = async (username, password, nickname) => {
  const response = await api.post('/auth/administrator', { username, password, nickname })
  return response.data
} 