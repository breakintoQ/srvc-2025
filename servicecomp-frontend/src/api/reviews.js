import api from './http'

// 提交评价
export const submitReview = async (reviewData) => {
  const response = await api.post('/consumer/reviews', reviewData)
  return response.data
}

// 获取菜品的评价列表
export const getDishReviews = async (id) => {
  const response = await api.get(`/consumer/dishes/${id}/reviews`)
  return response.data
} 