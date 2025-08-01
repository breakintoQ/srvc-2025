// 模拟菜品数据
export const mockDishes = [
  {
    id: 1,
    title: '宫保鸡丁',
    price: 28.00,
    category: 'hot',
    description: '经典川菜，口感麻辣鲜香',
    status: 'active'
  },
  {
    id: 2,
    title: '鱼香肉丝',
    price: 26.00,
    category: 'hot',
    description: '酸甜可口，下饭神器',
    status: 'active'
  },
  {
    id: 3,
    title: '水煮鱼',
    price: 48.00,
    category: 'hot',
    description: '麻辣鲜香，鱼肉鲜嫩',
    status: 'active'
  },
  {
    id: 4,
    title: '凉拌黄瓜',
    price: 12.00,
    category: 'cold',
    description: '清爽可口，开胃小菜',
    status: 'active'
  },
  {
    id: 5,
    title: '米饭',
    price: 2.00,
    category: 'staple',
    description: '香喷喷的白米饭',
    status: 'active'
  }
]

// 模拟订单数据
export const mockOrders = [
  {
    id: 1,
    created_at: '2024-03-15T12:30:00',
    total_price: 73.00,
    status: 'pending',
    items: [
      {
        order_entry_id: 1,
        dish_title: '宫保鸡丁',
        quantity: 2,
        price: 28.00
      },
      {
        order_entry_id: 2,
        dish_title: '鱼香肉丝',
        quantity: 1,
        price: 17.00
      }
    ]
  },
  {
    id: 2,
    created_at: '2024-03-15T13:15:00',
    total_price: 48.00,
    status: 'processing',
    items: [
      {
        order_entry_id: 3,
        dish_title: '水煮鱼',
        quantity: 1,
        price: 48.00
      }
    ]
  },
  {
    id: 3,
    created_at: '2024-03-15T14:00:00',
    total_price: 62.00,
    status: 'completed',
    items: [
      {
        order_entry_id: 4,
        dish_title: '凉拌黄瓜',
        quantity: 1,
        price: 12.00
      },
      {
        order_entry_id: 5,
        dish_title: '米饭',
        quantity: 2,
        price: 2.00
      },
      {
        order_entry_id: 6,
        dish_title: '宫保鸡丁',
        quantity: 1,
        price: 28.00
      }
    ]
  }
]

// 模拟评价数据
export const mockReviews = [
  {
    id: 1,
    dish_title: '宫保鸡丁',
    rating: 5,
    comment: '非常好吃，鸡肉很嫩，花生很香，辣度适中',
    created_at: '2024-03-15T15:30:00',
    status: 'pending'
  },
  {
    id: 2,
    dish_title: '鱼香肉丝',
    rating: 4,
    comment: '味道不错，就是肉丝有点少',
    created_at: '2024-03-15T16:00:00',
    status: 'approved'
  },
  {
    id: 3,
    dish_title: '水煮鱼',
    rating: 5,
    comment: '鱼肉很新鲜，麻辣味很足，非常过瘾',
    created_at: '2024-03-15T16:30:00',
    status: 'pending'
  },
  {
    id: 4,
    dish_title: '凉拌黄瓜',
    rating: 3,
    comment: '一般般，黄瓜不够脆',
    created_at: '2024-03-15T17:00:00',
    status: 'rejected'
  }
]

// 模拟API响应延迟
export const mockDelay = (ms = 1000) => new Promise(resolve => setTimeout(resolve, ms))

// 模拟API响应
export const mockResponse = (data) => ({
  code: 200,
  message: 'success',
  data
})

// 模拟API错误响应
export const mockError = (message = '操作失败') => ({
  code: 500,
  message,
  data: null
}) 