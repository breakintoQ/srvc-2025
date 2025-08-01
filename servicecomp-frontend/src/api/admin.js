import api from './http'
import { mockDishes, mockOrders, mockReviews, mockDelay, mockResponse, mockError } from '../mock/admin'

// 获取所有菜品
export const getAllDishes = async () => {
  const response = await api.get('/consumer/admin/dish/all')
  return response.data
}


// 按id获取菜品
export const getDishById = async (id) => {
  const response = await api.get(`/consumer/admin/dish/${id}`)
  return response.data
}

// 添加菜品
export const addDish = async (dishData) => {
  const response = await api.post('/consumer/admin/dish/add', dishData)
  return response.data
}

// 删除菜品
export const deleteDish = async (id) => {
  const response = await api.delete(`/consumer/admin/dish/${id}`)
  return response.data
}

// 更新菜品
export const updateDish = async (dishData) => {
  const response = await api.post(`/consumer/admin/dish`,dishData)
  return response.data
}


// 获取所有订单
export const getUserOrders = async () => {
  const response = await api.get(`/consumer/admin/order/all`)
  return response.data
}

// 更新订单状态
export const updateOrderStatus = async (orderId, status) => {
  await mockDelay()
  const order = mockOrders.find(o => o.id === orderId)
  if (!order) {
    return mockError('订单不存在')
  }
  order.status = status
  return mockResponse(order)
}

// 删除评价
export const deleteReview = async (id) => {
  const response = await api.delete(`/consumer/admin/review/${id}`)
  return response.data
}

// 获取评价详情
export const getReviewDetail = async (id) => {
  const response = await api.get(`/consumer/admin/comment/${id}`)
  return response.data
}

// 获取菜品的所有评价
export const getDishReviews = async (dishId) => {
  const response = await api.get(`/consumer/admin/comment/dish/${dishId}`)
  return response.data
} 

// 获取所有评价
export const getPendingReviews = async () => {
  const response = await api.get('/consumer/admin/comment/all')
  return response.data
}

// // 审核通过评价
// export const approveReview = async (id) => {
//   await mockDelay()
//   const review = mockReviews.find(r => r.id === id)
//   if (!review) {
//     return mockError('评价不存在')
//   }
//   review.status = 'approved'
//   return mockResponse(review)
// }

//获取所有菜品描述
export const getAllDishesInfo = async () => {
  const response = await api.get('/consumer/admin/descriptions')
  return response.data
}
//按id获取菜品描述
export const getDishInfoById = async (id) => {
  const response = await api.get(`/consumer/admin/descriptions/${id}`)
  return response.data
}
//修改菜品描述
export const updateDishInfo = async (data) => {
  const response = await api.put(`/consumer/admin/descriptions/${data.id}`, data)
  return response.data
}





