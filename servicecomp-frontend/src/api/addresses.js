import api from './http'

// 获取用户地址列表
export const getUserAddresses = async (userId) => {
  const response = await api.get(`/consumer/addresses/${userId}`)
  return response.data
}

// 添加新地址
export const addAddress = async (addressData) => {
  const response = await api.post('/consumer/addresses', addressData)
  return response.data
}

// 删除地址
export const deleteAddress = async (id) => {
  const response = await api.delete(`/consumer/addresses/${id}`)
  return response.data
} 