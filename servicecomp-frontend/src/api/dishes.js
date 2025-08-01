import api from './http'

// 用户获取所有菜品
export const getAllDishes = async () => {
  const response = await api.get('/consumer/dishes')
  return response.data
}

// 用户获取单个菜品详情
export const getDishDetail = async (id) => {
  const response = await api.get(`/consumer/dishes/${id}`)
  return response.data
}

// 管理员获取所有菜品
export const adminGetAllDishes = async () => {
  const response = await api.get('/dish/all')
  return response.data
}

// 管理员添加菜品
export const adminAddDish = async (dishData) => {
  const response = await api.post('/admin/dish/add', dishData)
  return response.data
}

// 管理员删除菜品
export const adminDeleteDish = async (id) => {
  const response = await api.delete(`/dish/${id}`)
  return response.data
} 