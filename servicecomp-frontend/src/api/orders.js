import api from './http'

// 用户创建订单
export const createOrder = async (orderData) => {
  const response = await api.post('/consumer/orders', orderData)
  return response.data
}

// 用户获取订单列表
export const getUserOrders = async (userId) => {
  const response = await api.get(`/consumer/orders/user/${userId}`)
  return response.data
}

// 用户获取订单详情
export const getOrderDetail = async (id) => {
  const response = await api.get(`/consumer/orders/${id}`)
  return response.data
}

// 管理员更新订单状态
export const adminUpdateOrderStatus = async (orderId, status) => {
  const response = await api.post('/', { orderId, status })
  return response.data
} 